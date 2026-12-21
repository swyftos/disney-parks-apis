package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.LastModifiedOnlineCheckInService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideLastModifiedOnlineCheckInServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class E implements p022b7.d<LastModifiedOnlineCheckInService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f37823a;

    public E(p139k7.b<Retrofit> bVar) {
        this.f37823a = bVar;
    }

    public static E a(p139k7.b<Retrofit> bVar) {
        return new E(bVar);
    }

    public static LastModifiedOnlineCheckInService c(Retrofit retrofit) {
        return (LastModifiedOnlineCheckInService) p022b7.g.e(C3664a.f38095a.D(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LastModifiedOnlineCheckInService get() {
        return c(this.f37823a.get());
    }
}
