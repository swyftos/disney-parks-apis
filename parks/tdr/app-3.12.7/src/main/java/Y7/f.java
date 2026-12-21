package Y7;

import android.content.Context;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationLoginService;
import jp.tokyodisneyresort.portalapp.domain.apis.DeviceRegisterService;
import jp.tokyodisneyresort.portalapp.domain.apis.GuestsService;
import jp.tokyodisneyresort.portalapp.domain.apis.LoginService;

/* JADX INFO: compiled from: LoginLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class f implements p022b7.d<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<GuestsService> f13679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<LoginService> f13680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<AuthorizationLoginService> f13681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p139k7.b<DeviceRegisterService> f13682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p139k7.b<Context> f13683e;

    public f(p139k7.b<GuestsService> bVar, p139k7.b<LoginService> bVar2, p139k7.b<AuthorizationLoginService> bVar3, p139k7.b<DeviceRegisterService> bVar4, p139k7.b<Context> bVar5) {
        this.f13679a = bVar;
        this.f13680b = bVar2;
        this.f13681c = bVar3;
        this.f13682d = bVar4;
        this.f13683e = bVar5;
    }

    public static f a(p139k7.b<GuestsService> bVar, p139k7.b<LoginService> bVar2, p139k7.b<AuthorizationLoginService> bVar3, p139k7.b<DeviceRegisterService> bVar4, p139k7.b<Context> bVar5) {
        return new f(bVar, bVar2, bVar3, bVar4, bVar5);
    }

    public static e c(GuestsService guestsService, LoginService loginService, AuthorizationLoginService authorizationLoginService, DeviceRegisterService deviceRegisterService, Context context) {
        return new e(guestsService, loginService, authorizationLoginService, deviceRegisterService, context);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c(this.f13679a.get(), this.f13680b.get(), this.f13681c.get(), this.f13682d.get(), this.f13683e.get());
    }
}
