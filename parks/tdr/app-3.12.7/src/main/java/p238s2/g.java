package p238s2;

import S.j;
import p173n2.d;

/* JADX INFO: compiled from: LottieCompositionCache.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f51326b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j<String, d> f51327a = new j<>(20);

    g() {
    }

    public static g b() {
        return f51326b;
    }

    public d a(String str) {
        if (str == null) {
            return null;
        }
        return this.f51327a.d(str);
    }

    public void c(String str, d dVar) {
        if (str == null) {
            return;
        }
        this.f51327a.e(str, dVar);
    }
}
