package A3;

import java.io.File;

/* JADX INFO: compiled from: DiskLruCacheFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d implements A3.a.InterfaceC0001a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f137b;

    /* JADX INFO: compiled from: DiskLruCacheFactory.java */
    public interface a {
        File a();
    }

    public d(a aVar, long j10) {
        this.f136a = j10;
        this.f137b = aVar;
    }

    @Override // A3.a.InterfaceC0001a
    public A3.a build() {
        File fileA = this.f137b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return e.c(fileA, this.f136a);
        }
        return null;
    }
}
