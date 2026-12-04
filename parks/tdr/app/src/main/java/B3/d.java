package B3;

import java.io.File;

/* JADX INFO: compiled from: DiskLruCacheFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d implements B3.a.InterfaceC0001a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f243b;

    /* JADX INFO: compiled from: DiskLruCacheFactory.java */
    public interface a {
        File a();
    }

    public d(a aVar, long j5) {
        this.f242a = j5;
        this.f243b = aVar;
    }

    @Override // B3.a.InterfaceC0001a
    public B3.a build() {
        File fileA = this.f243b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return e.c(fileA, this.f242a);
        }
        return null;
    }
}
