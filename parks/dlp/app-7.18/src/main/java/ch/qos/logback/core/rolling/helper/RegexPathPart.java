package ch.qos.logback.core.rolling.helper;

import com.amazonaws.services.s3.model.InstructionFileId;
import java.io.File;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
class RegexPathPart extends PathPart {
    private Pattern pattern;

    RegexPathPart(String str) {
        super(str);
        this.pattern = Pattern.compile(str);
    }

    @Override // ch.qos.logback.core.rolling.helper.PathPart
    List listFiles(FileProvider fileProvider) {
        return listFiles(fileProvider, InstructionFileId.DOT);
    }

    @Override // ch.qos.logback.core.rolling.helper.PathPart
    boolean matches(File file) {
        return this.pattern.matcher(file.getName()).find();
    }
}
