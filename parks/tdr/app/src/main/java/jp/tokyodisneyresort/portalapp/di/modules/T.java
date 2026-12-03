package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryRequestService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideShowEntryRequestServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class T implements p015f7.d<CtokenShowEntryRequestService> {
    private final p042o7.b<Retrofit> a;

    public T(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static T a(p042o7.b<Retrofit> bVar) {
        return new T(bVar);
    }

    public static CtokenShowEntryRequestService c(Retrofit retrofit) {
        return (CtokenShowEntryRequestService) p015f7.g.e(C1640a.a.R(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenShowEntryRequestService get() {
        return c(this.a.get());
    }
}
