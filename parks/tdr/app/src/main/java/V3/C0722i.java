package V3;

import com.disney.id.android.services.BundlerService;

/* JADX INFO: renamed from: V3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDModule_ProvideBundlerServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0722i implements f7.d<BundlerService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<qb.z> f4667b;

    public C0722i(C0718e c0718e, o7.b<qb.z> bVar) {
        this.f4666a = c0718e;
        this.f4667b = bVar;
    }

    public static C0722i a(C0718e c0718e, o7.b<qb.z> bVar) {
        return new C0722i(c0718e, bVar);
    }

    public static BundlerService c(C0718e c0718e, qb.z zVar) {
        return (BundlerService) f7.g.e(c0718e.d(zVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BundlerService get() {
        return c(this.f4666a, (qb.z) this.f4667b.get());
    }
}
