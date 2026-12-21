package com.newrelic.agent.android.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.stream.Stream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class Streams {
    public static final int DEFAULT_BUFFER_SIZE = 65536;

    private Streams() {
    }

    public static int copy(InputStream inputStream, OutputStream outputStream) throws IOException {
        return copy(inputStream, outputStream, 65536, false);
    }

    public static int copy(InputStream inputStream, OutputStream outputStream, boolean z) throws IOException {
        return copy(inputStream, outputStream, 65536, z);
    }

    public static int copy(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        return copy(inputStream, outputStream, i, false);
    }

    public static int copy(InputStream inputStream, OutputStream outputStream, int i, boolean z) throws IOException {
        try {
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (true) {
                int i3 = inputStream.read(bArr);
                if (-1 == i3) {
                    break;
                }
                outputStream.write(bArr, 0, i3);
                i2 += i3;
            }
            if (z) {
                inputStream.close();
                outputStream.close();
            }
            return i2;
        } catch (Throwable th) {
            if (z) {
                inputStream.close();
                outputStream.close();
            }
            throw th;
        }
    }

    public static byte[] slurpBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            copy(inputStream, byteArrayOutputStream);
            byteArrayOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String slurpString(InputStream inputStream) throws IOException {
        return slurpString(inputStream, StandardCharsets.UTF_8.name());
    }

    public static String slurpString(InputStream inputStream, String str) throws IOException {
        try {
            byte[] bArrSlurpBytes = slurpBytes(inputStream);
            if (str == null || str.isEmpty()) {
                str = StandardCharsets.UTF_8.name();
            }
            return new String(bArrSlurpBytes, str);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        } finally {
            inputStream.close();
        }
    }

    public static String slurpString(File file, String str) throws IOException {
        return slurpString(new FileInputStream(file), str);
    }

    public static String[] readAllLines(File file) throws IOException {
        BufferedReader bufferedReaderNewBufferedFileReader = newBufferedFileReader(file);
        try {
            String[] strArr = (String[]) bufferedReaderNewBufferedFileReader.lines().map(new Function() { // from class: com.newrelic.agent.android.util.Streams$$ExternalSyntheticLambda0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((String) obj).toString();
                }
            }).toArray(new IntFunction() { // from class: com.newrelic.agent.android.util.Streams$$ExternalSyntheticLambda1
                @Override // java.util.function.IntFunction
                public final Object apply(int i) {
                    return Streams.$r8$lambda$a6BkKFOt7nx8yW15vu2FasQPhag(i);
                }
            });
            bufferedReaderNewBufferedFileReader.close();
            return strArr;
        } catch (Throwable th) {
            if (bufferedReaderNewBufferedFileReader != null) {
                try {
                    bufferedReaderNewBufferedFileReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static /* synthetic */ String[] $r8$lambda$a6BkKFOt7nx8yW15vu2FasQPhag(int i) {
        return new String[i];
    }

    public static Stream<String> lines(File file) throws IOException {
        return new BufferedReader(new FileReader(file)).lines();
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x000f: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:8:0x000f */
    public static byte[] readAllBytes(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArrSlurpBytes = slurpBytes(fileInputStream);
                    fileInputStream.close();
                    return bArrSlurpBytes;
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    fileInputStream.close();
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream3 = fileInputStream2;
                fileInputStream3.close();
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream3.close();
            throw th;
        }
    }

    public static BufferedReader newBufferedFileReader(File file) throws IOException {
        return new BufferedReader(new FileReader(file));
    }

    public static BufferedWriter newBufferedFileWriter(File file) throws IOException {
        return new BufferedWriter(new FileWriter(file));
    }

    public static /* synthetic */ boolean $r8$lambda$pd_MszLHGW7OpprBy8Sy7ZcJr6Y(File file) {
        return true;
    }

    public static Stream<File> list(File file) throws IllegalArgumentException {
        return list(file, new FileFilter() { // from class: com.newrelic.agent.android.util.Streams$$ExternalSyntheticLambda2
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return Streams.$r8$lambda$pd_MszLHGW7OpprBy8Sy7ZcJr6Y(file2);
            }
        });
    }

    public static Stream<File> list(File file, FileFilter fileFilter) throws IllegalArgumentException {
        if (file == null) {
            throw new IllegalArgumentException("Invalid file argument: file is null");
        }
        if (!file.exists()) {
            throw new IllegalArgumentException("Invalid file argument: file does not exist");
        }
        if (!file.isDirectory()) {
            throw new IllegalArgumentException("Invalid file argument: file is not a directory");
        }
        if (fileFilter == null) {
            fileFilter = new FileFilter() { // from class: com.newrelic.agent.android.util.Streams$$ExternalSyntheticLambda3
                @Override // java.io.FileFilter
                public final boolean accept(File file2) {
                    return Streams.$r8$lambda$2SUX5OKpB8OhEtmMGG9N5RmSJ0c(file2);
                }
            };
        }
        return Arrays.stream(file.listFiles(fileFilter));
    }

    public static /* synthetic */ boolean $r8$lambda$2SUX5OKpB8OhEtmMGG9N5RmSJ0c(File file) {
        return false;
    }
}
