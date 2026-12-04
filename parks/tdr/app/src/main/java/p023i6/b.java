package p023i6;

/* JADX INFO: compiled from: SystemClock.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class b implements a {
    private static b a;

    private b() {
    }

    public static b b() {
        if (a == null) {
            a = new b();
        }
        return a;
    }

    @Override // p023i6.a
    public long a() {
        return System.currentTimeMillis();
    }
}
