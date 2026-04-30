package ru.emyxar.yookassastarter;

import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class JsonUtils {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static <T> T fromJsonFile(String path, Class<T> clazz){
        try (InputStream is = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream(path)){

            if (is == null) {
                throw new RuntimeException("Файл не найден в classpath: " + path);
            }

            return mapper.readValue(is, clazz);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка чтения JSON из файла: " + path, e);
        }
    }
}
