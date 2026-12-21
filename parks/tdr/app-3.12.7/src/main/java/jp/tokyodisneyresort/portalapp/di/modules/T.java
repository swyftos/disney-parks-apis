package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryRequestService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideShowEntryRequestServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class T implements p022b7.d<CtokenShowEntryRequestService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38000a;

    public T(p139k7.b<Retrofit> bVar) {
        this.f38000a = bVar;
    }

    public static T a(p139k7.b<Retrofit> bVar) {
        return new T(bVar);
    }

    public static CtokenShowEntryRequestService c(Retrofit retrofit) {
        return (CtokenShowEntryRequestService) p022b7.g.e(C3664a.f38095a.R(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenShowEntryRequestService get() {
        return c(this.f38000a.get());
    }
}
