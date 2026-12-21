package p171n;

import p183o.k;

/* JADX INFO: renamed from: n.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExposureStateImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C4590j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f48518a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f48519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48520c;

    C4590j1(k kVar, int i10) {
        this.f48519b = kVar;
        this.f48520c = i10;
    }

    public int a() {
        int i10;
        synchronized (this.f48518a) {
            i10 = this.f48520c;
        }
        return i10;
    }

    void b(int i10) {
        synchronized (this.f48518a) {
            this.f48520c = i10;
        }
    }
}
