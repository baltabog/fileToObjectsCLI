package com.baltabog.cli;


import com.baltabog.cli.backbone.dto.DtoInterface;
import com.baltabog.cli.backbone.reader.DtoReaderFromFile;
import com.baltabog.cli.backbone.service.ServiceInterface;
import org.reflections.Reflections;
import picocli.CommandLine;

import java.io.IOException;
import java.lang.reflect.Modifier;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import java.util.logging.Logger;

@CommandLine.Command(name = "fileToObjects",
        mixinStandardHelpOptions = true,
        version = "Data Reader 1.0",
        description = "Reads JSON and CSV files from a directory, map data to DTOs, and prints data unified")
@SuppressWarnings("rawtypes")
public class DataProcessorCLI implements Callable<Integer> {

    private static final Logger LOGGER = Logger.getLogger("DataProcessorCLI");

    private static final List<? extends ServiceInterface> SERVICE_IMPLEMENTATIONS = getInstancesOf(ServiceInterface.class);
    private static final List<? extends DtoReaderFromFile> READER_IMPLEMENTATIONS = getInstancesOf(DtoReaderFromFile.class);

    @CommandLine.Parameters(index = "0", description = "The path to dir which contain all .json and .csv files")
    private String masterDirectory;

    @Override
    public Integer call(){
        Path masterDirPath = Path.of(masterDirectory);
        if (!masterDirPath.toFile().isDirectory()) {
            LOGGER.log(Level.SEVERE, "%s - directory not found".formatted(masterDirectory));
            return 1;
        }

        SERVICE_IMPLEMENTATIONS.stream()
                .sorted(Comparator.comparing(ServiceInterface::getOrder))
                .forEach(service -> {
                    List<? extends DtoReaderFromFile> readers = findReadersForDto(service.getDtoClass());
                    for (DtoReaderFromFile<?> reader: readers) {
                        try {
                            List<? extends DtoInterface> fromFile = reader.getDtoListFromFile(masterDirectory);
                            fromFile.forEach(service::process);
                        } catch (IOException e) {
                            LOGGER.log(Level.SEVERE, e.getMessage());
                        }
                    }
                });

        return 0;
    }

    private static List<? extends DtoReaderFromFile> findReadersForDto(Class<?> dtoClass) {
        return READER_IMPLEMENTATIONS.stream()
                .filter(reader -> Objects.nonNull(reader) &&
                        Objects.nonNull(reader.getDtoClass()) && Objects.equals(reader.getDtoClass(), dtoClass))
                .toList();
    }

    private static <D> List<? extends D> getInstancesOf(Class<D> baseClass) {
        Reflections reflections = new Reflections("com.baltabog.cli.module");

        return reflections.getSubTypesOf(baseClass)
                .stream()
                .filter(clazz -> !Modifier.isAbstract(clazz.getModifiers()))
                .map( clazz -> {
                    try {
                        return clazz.getDeclaredConstructor().newInstance();
                    } catch (Exception e) {
                        LOGGER.log(Level.SEVERE, clazz + " can not be initialized");
                        return null;
                    }
                })
                .toList();
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new DataProcessorCLI()).execute(args);
        System.exit(exitCode);
    }
}
