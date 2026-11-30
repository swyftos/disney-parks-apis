package nd;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class b implements md.c {
    private final File a;
    private final md.b b;
    private final Map<String, String> c;

    public b(File file, md.b bVar, Map<String, String> map) {
        this.a = file;
        this.b = bVar;
        this.c = map;
    }

    @Override // md.c
    public InputStream getData() {
        try {
            return new FileInputStream(this.a);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // md.c
    public Map<String, String> getMetadata() {
        return this.c;
    }
}
