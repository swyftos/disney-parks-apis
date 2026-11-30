package bh;

import java.io.File;

/* JADX INFO: loaded from: classes13.dex */
public class d implements bh.a.InterfaceC0069a {
    private final long a;
    private final a b;

    public interface a {
        File a();
    }

    public d(a aVar, long j) {
        this.a = j;
        this.b = aVar;
    }

    @Override // bh.a.InterfaceC0069a
    public bh.a build() {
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
