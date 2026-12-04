package V3;

import com.disney.id.android.InterfaceC1121f;
import com.disney.id.android.services.GCService;

/* JADX INFO: compiled from: OneIDModule_ProvideGCServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o implements f7.d<GCService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<qb.z> f4677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o7.b<InterfaceC1121f> f4678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o7.b<String> f4679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o7.b<Y3.a> f4680e;

    public o(C0718e c0718e, o7.b<qb.z> bVar, o7.b<InterfaceC1121f> bVar2, o7.b<String> bVar3, o7.b<Y3.a> bVar4) {
        this.f4676a = c0718e;
        this.f4677b = bVar;
        this.f4678c = bVar2;
        this.f4679d = bVar3;
        this.f4680e = bVar4;
    }

    public static o a(C0718e c0718e, o7.b<qb.z> bVar, o7.b<InterfaceC1121f> bVar2, o7.b<String> bVar3, o7.b<Y3.a> bVar4) {
        return new o(c0718e, bVar, bVar2, bVar3, bVar4);
    }

    public static GCService c(C0718e c0718e, qb.z zVar, InterfaceC1121f interfaceC1121f, String str, Y3.a aVar) {
        return (GCService) f7.g.e(c0718e.j(zVar, interfaceC1121f, str, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public GCService get() {
        return c(this.f4676a, (qb.z) this.f4677b.get(), (InterfaceC1121f) this.f4678c.get(), (String) this.f4679d.get(), (Y3.a) this.f4680e.get());
    }
}
