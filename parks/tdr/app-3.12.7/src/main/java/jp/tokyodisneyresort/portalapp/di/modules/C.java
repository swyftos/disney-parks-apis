package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.FutureMultiAssignService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideFutureMultiAssignServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C implements p022b7.d<FutureMultiAssignService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f37795a;

    public C(p139k7.b<Retrofit> bVar) {
        this.f37795a = bVar;
    }

    public static C a(p139k7.b<Retrofit> bVar) {
        return new C(bVar);
    }

    public static FutureMultiAssignService c(Retrofit retrofit) {
        return (FutureMultiAssignService) p022b7.g.e(C3664a.f38095a.B(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FutureMultiAssignService get() {
        return c(this.f37795a.get());
    }
}
