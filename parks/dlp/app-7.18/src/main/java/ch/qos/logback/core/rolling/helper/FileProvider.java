package ch.qos.logback.core.rolling.helper;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public interface FileProvider {
    boolean deleteFile(File file);

    boolean exists(File file);

    boolean isDirectory(File file);

    long length(File file);

    String[] list(File file, FilenameFilter filenameFilter);

    File[] listFiles(File file, FilenameFilter filenameFilter);
}
