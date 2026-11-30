package gd;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class b implements fd.c {
    private final File a;
    private final fd.b b;
    private final Map<String, String> c;

    public b(File file, fd.b bVar, Map<String, String> map) {
        this.a = file;
        this.b = bVar;
        this.c = map;
    }

    @Override // fd.c
    public InputStream getData() {
        try {
            return new FileInputStream(this.a);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // fd.c
    public Map<String, String> getMetadata() {
        return this.c;
    }
}
