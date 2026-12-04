package p097t2;

import S.j;
import p072o2.d;

/* JADX INFO: compiled from: LottieCompositionCache.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f19885b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j<String, d> f19886a = new j<>(20);

    g() {
    }

    public static g b() {
        return f19885b;
    }

    public d a(String str) {
        if (str == null) {
            return null;
        }
        return this.f19886a.d(str);
    }

    public void c(String str, d dVar) {
        if (str == null) {
            return;
        }
        this.f19886a.e(str, dVar);
    }
}
