package p073f6;

/* JADX INFO: compiled from: SystemClock.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f33365a;

    private b() {
    }

    public static b b() {
        if (f33365a == null) {
            f33365a = new b();
        }
        return f33365a;
    }

    @Override // p073f6.a
    public long a() {
        return System.currentTimeMillis();
    }
}
