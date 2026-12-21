package p257t8;

import jp.tokyodisneyresort.portalapp.domain.apis.UserService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: UserInformationLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class g implements d<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<UserService> f54459a;

    public g(b<UserService> bVar) {
        this.f54459a = bVar;
    }

    public static g a(b<UserService> bVar) {
        return new g(bVar);
    }

    public static f c(UserService userService) {
        return new f(userService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c(this.f54459a.get());
    }
}
