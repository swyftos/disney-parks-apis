package androidx.room;

import java.io.File;

/* JADX INFO: compiled from: SQLiteCopyOpenHelperFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class l implements T1.c.InterfaceC0047c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f12675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T1.c.InterfaceC0047c f12676c;

    l(String str, File file, T1.c.InterfaceC0047c interfaceC0047c) {
        this.f12674a = str;
        this.f12675b = file;
        this.f12676c = interfaceC0047c;
    }

    @Override // T1.c.InterfaceC0047c
    public T1.c a(T1.c.b bVar) {
        return new k(bVar.f4289a, this.f12674a, this.f12675b, bVar.f4291c.f4288a, this.f12676c.a(bVar));
    }
}
