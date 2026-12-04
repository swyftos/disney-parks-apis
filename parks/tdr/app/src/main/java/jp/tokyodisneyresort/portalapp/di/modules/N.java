package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.RadioNodeService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideRadioNodeServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class N implements p015f7.d<RadioNodeService> {
    private final p042o7.b<Retrofit> a;

    public N(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static N a(p042o7.b<Retrofit> bVar) {
        return new N(bVar);
    }

    public static RadioNodeService c(Retrofit retrofit) {
        return (RadioNodeService) p015f7.g.e(C1640a.a.M(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RadioNodeService get() {
        return c(this.a.get());
    }
}
