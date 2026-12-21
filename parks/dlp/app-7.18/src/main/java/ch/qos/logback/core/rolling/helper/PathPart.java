package ch.qos.logback.core.rolling.helper;

import java.io.File;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
abstract class PathPart {
    String part;

    PathPart(String str) {
        this.part = str;
    }

    abstract List listFiles(FileProvider fileProvider);

    List listFiles(FileProvider fileProvider, String str) {
        File[] fileArrListFiles = fileProvider.listFiles(new File(str).getAbsoluteFile(), null);
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        return Arrays.asList(fileArrListFiles);
    }

    abstract boolean matches(File file);
}
