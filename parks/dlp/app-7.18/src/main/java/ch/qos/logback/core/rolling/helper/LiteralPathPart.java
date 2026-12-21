package ch.qos.logback.core.rolling.helper;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
class LiteralPathPart extends PathPart {
    LiteralPathPart(String str) {
        super(str);
    }

    @Override // ch.qos.logback.core.rolling.helper.PathPart
    List listFiles(FileProvider fileProvider) {
        return listFiles(fileProvider, this.part);
    }

    @Override // ch.qos.logback.core.rolling.helper.PathPart
    boolean matches(File file) {
        return file.getName().equals(this.part);
    }
}
