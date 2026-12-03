package t8;

import jp.tokyodisneyresort.portalapp.domain.apis.UserService;

/* JADX INFO: compiled from: UserInformationLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class g implements p015f7.d<f> {
    private final p042o7.b<UserService> a;

    public g(p042o7.b<UserService> bVar) {
        this.a = bVar;
    }

    public static g a(p042o7.b<UserService> bVar) {
        return new g(bVar);
    }

    public static f c(UserService userService) {
        return new f(userService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c(this.a.get());
    }
}
