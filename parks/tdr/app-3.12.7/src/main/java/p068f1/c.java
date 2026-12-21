package p068f1;

import M0.v;

/* JADX INFO: compiled from: AviMainHeaderChunk.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33249d;

    private c(int i10, int i11, int i12, int i13) {
        this.f33246a = i10;
        this.f33247b = i11;
        this.f33248c = i12;
        this.f33249d = i13;
    }

    public static c b(v vVar) {
        int iU = vVar.u();
        vVar.V(8);
        int iU2 = vVar.u();
        int iU3 = vVar.u();
        vVar.V(4);
        int iU4 = vVar.u();
        vVar.V(12);
        return new c(iU, iU2, iU3, iU4);
    }

    public boolean a() {
        return (this.f33247b & 16) == 16;
    }

    @Override // p068f1.a
    public int getType() {
        return 1751742049;
    }
}
