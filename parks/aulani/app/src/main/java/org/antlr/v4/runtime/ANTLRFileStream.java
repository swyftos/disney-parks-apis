package org.antlr.v4.runtime;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class ANTLRFileStream extends ANTLRInputStream {
    protected String fileName;

    public ANTLRFileStream(String str) throws IOException {
        this(str, null);
    }

    public ANTLRFileStream(String str, String str2) throws IOException {
        this.fileName = str;
        load(str, str2);
    }

    public void load(String str, String str2) throws IOException {
        InputStreamReader inputStreamReader;
        if (str == null) {
            return;
        }
        int length = (int) new File(str).length();
        FileInputStream fileInputStream = new FileInputStream(str);
        if (str2 != null) {
            inputStreamReader = new InputStreamReader(fileInputStream, str2);
        } else {
            inputStreamReader = new InputStreamReader(fileInputStream);
        }
        try {
            this.data = new char[length];
            this.n = inputStreamReader.read(this.data);
            if (this.n < this.data.length) {
                this.data = Arrays.copyOf(this.data, this.n);
            }
        } finally {
            inputStreamReader.close();
        }
    }

    @Override // org.antlr.v4.runtime.ANTLRInputStream, org.antlr.v4.runtime.IntStream
    public String getSourceName() {
        return this.fileName;
    }
}
