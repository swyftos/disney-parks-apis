package V3;

import com.disney.id.android.InterfaceC1121f;

/* JADX INFO: compiled from: OneIDModule_ProvideLogGoUrlFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class w implements f7.d<qb.v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<InterfaceC1121f> f4694b;

    public w(C0718e c0718e, o7.b<InterfaceC1121f> bVar) {
        this.f4693a = c0718e;
        this.f4694b = bVar;
    }

    public static w a(C0718e c0718e, o7.b<InterfaceC1121f> bVar) {
        return new w(c0718e, bVar);
    }

    public static qb.v c(C0718e c0718e, InterfaceC1121f interfaceC1121f) {
        return (qb.v) f7.g.e(c0718e.r(interfaceC1121f));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qb.v get() {
        return c(this.f4693a, (InterfaceC1121f) this.f4694b.get());
    }
}
