package org.picocontainer.converters;

import java.io.File;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
class FileConverter implements Converter {
    FileConverter() {
    }

    @Override // org.picocontainer.converters.Converter
    public File convert(String str) {
        return new File(str);
    }
}
