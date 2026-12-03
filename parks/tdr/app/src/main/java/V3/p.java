package V3;

import com.disney.id.android.InterfaceC1121f;

/* JADX INFO: compiled from: OneIDModule_ProvideGCURLFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class p implements f7.d<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<InterfaceC1121f> f4682b;

    public p(C0718e c0718e, o7.b<InterfaceC1121f> bVar) {
        this.f4681a = c0718e;
        this.f4682b = bVar;
    }

    public static p a(C0718e c0718e, o7.b<InterfaceC1121f> bVar) {
        return new p(c0718e, bVar);
    }

    public static String c(C0718e c0718e, InterfaceC1121f interfaceC1121f) {
        return (String) f7.g.e(c0718e.k(interfaceC1121f));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.f4681a, (InterfaceC1121f) this.f4682b.get());
    }
}
