package yg;

import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d implements yg.a.InterfaceC0312a {
    private final long a;
    private final a b;

    public interface a {
        File a();
    }

    public d(a aVar, long j) {
        this.a = j;
        this.b = aVar;
    }

    @Override // yg.a.InterfaceC0312a
    public yg.a build() {
        File fileA = this.b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return e.c(fileA, this.a);
        }
        return null;
    }
}
