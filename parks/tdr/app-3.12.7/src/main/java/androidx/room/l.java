package androidx.room;

import java.io.File;

/* JADX INFO: compiled from: SQLiteCopyOpenHelperFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class l implements S1.c.InterfaceC0117c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f22027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final S1.c.InterfaceC0117c f22028c;

    l(String str, File file, S1.c.InterfaceC0117c interfaceC0117c) {
        this.f22026a = str;
        this.f22027b = file;
        this.f22028c = interfaceC0117c;
    }

    @Override // S1.c.InterfaceC0117c
    public S1.c a(S1.c.b bVar) {
        return new k(bVar.f11044a, this.f22026a, this.f22027b, bVar.f11046c.f11043a, this.f22028c.a(bVar));
    }
}
