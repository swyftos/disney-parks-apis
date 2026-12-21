package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenPriorityPassService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenPriorityPassServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3799p implements p022b7.d<CtokenPriorityPassService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38234a;

    public C3799p(p139k7.b<Retrofit> bVar) {
        this.f38234a = bVar;
    }

    public static C3799p a(p139k7.b<Retrofit> bVar) {
        return new C3799p(bVar);
    }

    public static CtokenPriorityPassService c(Retrofit retrofit) {
        return (CtokenPriorityPassService) p022b7.g.e(C3664a.f38095a.o(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenPriorityPassService get() {
        return c(this.f38234a.get());
    }
}
