package com.github.penfeizhou.animation.loader;

import com.github.penfeizhou.animation.io.FileReader;
import com.github.penfeizhou.animation.io.Reader;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class FileLoader implements Loader {
    private final File mFile;

    public FileLoader(String str) {
        this.mFile = new File(str);
    }

    @Override // com.github.penfeizhou.animation.loader.Loader
    public synchronized Reader obtain() throws IOException {
        return new FileReader(this.mFile);
    }
}
