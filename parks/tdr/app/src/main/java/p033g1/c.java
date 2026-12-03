package p033g1;

import N0.v;

/* JADX INFO: compiled from: AviMainHeaderChunk.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17367d;

    private c(int i5, int i6, int i7, int i8) {
        this.f17364a = i5;
        this.f17365b = i6;
        this.f17366c = i7;
        this.f17367d = i8;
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
        return (this.f17365b & 16) == 16;
    }

    @Override // p033g1.a
    public int getType() {
        return 1751742049;
    }
}
