package com.github.jknack.handlebars.internal;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class Files {
    private Files() {
    }

    public static String read(String str) throws IOException {
        return read(Files.class.getResourceAsStream(str));
    }

    public static String read(File file) throws IOException {
        return read(new FileInputStream(file));
    }

    public static String read(InputStream inputStream) throws IOException {
        return read(new InputStreamReader(inputStream, Charset.forName("UTF-8")));
    }

    public static String read(Reader reader) throws IOException {
        return read(new BufferedReader(reader));
    }

    public static String read(BufferedReader bufferedReader) throws IOException {
        Validate.notNull(bufferedReader, "The input is required.", new Object[0]);
        try {
            int i = bufferedReader.read();
            StringBuilder sb = new StringBuilder();
            while (i != -1) {
                sb.append((char) i);
                i = bufferedReader.read();
            }
            return sb.toString();
        } finally {
            bufferedReader.close();
        }
    }
}
