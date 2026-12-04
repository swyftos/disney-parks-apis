package Z7;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationLoginService;
import jp.tokyodisneyresort.portalapp.domain.apis.DeviceRegisterService;
import jp.tokyodisneyresort.portalapp.domain.apis.GuestsService;
import jp.tokyodisneyresort.portalapp.domain.apis.LoginService;

/* JADX INFO: compiled from: LoginLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class f implements p015f7.d<e> {
    private final p042o7.b<GuestsService> a;
    private final p042o7.b<LoginService> b;
    private final p042o7.b<AuthorizationLoginService> c;
    private final p042o7.b<DeviceRegisterService> d;

    public f(p042o7.b<GuestsService> bVar, p042o7.b<LoginService> bVar2, p042o7.b<AuthorizationLoginService> bVar3, p042o7.b<DeviceRegisterService> bVar4) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = bVar4;
    }

    public static f a(p042o7.b<GuestsService> bVar, p042o7.b<LoginService> bVar2, p042o7.b<AuthorizationLoginService> bVar3, p042o7.b<DeviceRegisterService> bVar4) {
        return new f(bVar, bVar2, bVar3, bVar4);
    }

    public static e c(GuestsService guestsService, LoginService loginService, AuthorizationLoginService authorizationLoginService, DeviceRegisterService deviceRegisterService) {
        return new e(guestsService, loginService, authorizationLoginService, deviceRegisterService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
