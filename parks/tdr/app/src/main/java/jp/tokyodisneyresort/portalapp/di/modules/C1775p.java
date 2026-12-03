package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenPriorityPassService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenPriorityPassServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1775p implements p015f7.d<CtokenPriorityPassService> {
    private final p042o7.b<Retrofit> a;

    public C1775p(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1775p a(p042o7.b<Retrofit> bVar) {
        return new C1775p(bVar);
    }

    public static CtokenPriorityPassService c(Retrofit retrofit) {
        return (CtokenPriorityPassService) p015f7.g.e(C1640a.a.o(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenPriorityPassService get() {
        return c(this.a.get());
    }
}
