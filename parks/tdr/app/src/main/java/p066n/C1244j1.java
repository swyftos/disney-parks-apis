package p066n;

import p070o.k;

/* JADX INFO: renamed from: n.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExposureStateImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C1244j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f18770a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f18771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18772c;

    C1244j1(k kVar, int i5) {
        this.f18771b = kVar;
        this.f18772c = i5;
    }

    public int a() {
        int i5;
        synchronized (this.f18770a) {
            i5 = this.f18772c;
        }
        return i5;
    }

    void b(int i5) {
        synchronized (this.f18770a) {
            this.f18772c = i5;
        }
    }
}
