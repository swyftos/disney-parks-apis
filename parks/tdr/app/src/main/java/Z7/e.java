package Z7;

import D7.LoginRequestV4;
import D7.LogoutForm;
import D7.TokensRefreshForm;
import G7.GuestsResponse;
import G7.LoginResponseV4;
import G7.LogoutResponse;
import G7.TokensRefreshResponseV3;
import O7.UserProfile;
import io.realm.M;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationLoginService;
import jp.tokyodisneyresort.portalapp.domain.apis.DeviceRegisterService;
import jp.tokyodisneyresort.portalapp.domain.apis.GuestsService;
import jp.tokyodisneyresort.portalapp.domain.apis.LoginService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.RegisterDeviceResponse;
import jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject;
import jp.tokyodisneyresort.portalapp.firebase.DevLoginUtil;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import za.G;
import za.q;

/* JADX INFO: compiled from: LoginLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 (2\u00020\u0001:\u00012B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00182\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u001d\u0010&\u001a\u00020%2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0016¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0013¢\u0006\u0004\b(\u0010\u0015J\u0015\u0010*\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0013¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u0016¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u00020%¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006:"}, d2 = {"LZ7/e;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/GuestsService;", "guestsService", "Ljp/tokyodisneyresort/portalapp/domain/apis/LoginService;", "loginService", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationLoginService;", "authorizationLoginService", "Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceRegisterService;", "deviceRegisterService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/GuestsService;Ljp/tokyodisneyresort/portalapp/domain/apis/LoginService;Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationLoginService;Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceRegisterService;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RegisterDeviceResponse;", "g", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RegisterDeviceResponse;", "response", "Lza/G;", "l", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RegisterDeviceResponse;)V", "LZ7/g;", "h", "()LZ7/g;", "", "id", "Lza/q;", "LO7/L0;", "j", "(Ljava/lang/String;)Lza/q;", "swId", "disneyIdAccessToken", "i", "(Ljava/lang/String;Ljava/lang/String;)Lza/q;", "LG7/j;", "k", "()LG7/j;", "token", "refreshToken", "LG7/M;", "f", "(Ljava/lang/String;Ljava/lang/String;)LG7/M;", "e", "loginSession", "n", "(LZ7/g;)V", "accessToken", "p", "(Ljava/lang/String;)V", "tokensRefreshResponse", "r", "(LG7/M;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/GuestsService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/LoginService;", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationLoginService;", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceRegisterService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final GuestsService guestsService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LoginService loginService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AuthorizationLoginService authorizationLoginService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DeviceRegisterService deviceRegisterService;

    @p042o7.a
    public e(GuestsService guestsService, LoginService loginService, AuthorizationLoginService authorizationLoginService, DeviceRegisterService deviceRegisterService) {
        t.f(guestsService, "guestsService");
        t.f(loginService, "loginService");
        t.f(authorizationLoginService, "authorizationLoginService");
        t.f(deviceRegisterService, "deviceRegisterService");
        this.guestsService = guestsService;
        this.loginService = loginService;
        this.authorizationLoginService = authorizationLoginService;
        this.deviceRegisterService = deviceRegisterService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(M m, RegisterDeviceResponse registerDeviceResponse, M m2) {
        m.x1(RegisterDeviceResponse.class).w().a();
        m.r1(registerDeviceResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(M m, LoginSession gVar, M m2) {
        AuthRealmObject authRealmObject = (AuthRealmObject) m.x1(AuthRealmObject.class).x();
        if (authRealmObject == null) {
            authRealmObject = (AuthRealmObject) m.g1(AuthRealmObject.class);
        }
        authRealmObject.dn(gVar.getCognitoId());
        authRealmObject.gn(gVar.getToken());
        authRealmObject.fn(gVar.getRefreshToken());
        authRealmObject.en(gVar.getDisneyIdAccessToken());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(M m, String str, M m2) {
        AuthRealmObject authRealmObject = (AuthRealmObject) m.x1(AuthRealmObject.class).x();
        if (authRealmObject == null) {
            authRealmObject = (AuthRealmObject) m.g1(AuthRealmObject.class);
        }
        authRealmObject.en(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(M m, TokensRefreshResponseV3 tokensRefreshResponseV3, M m2) {
        AuthRealmObject authRealmObject = (AuthRealmObject) m.x1(AuthRealmObject.class).x();
        if (authRealmObject != null) {
            authRealmObject.gn(tokensRefreshResponseV3.getCtoken());
        }
    }

    public final LoginSession e() {
        M mC = z0.a.c();
        try {
            AuthRealmObject authRealmObject = (AuthRealmObject) mC.x1(AuthRealmObject.class).x();
            AuthRealmObject authRealmObject2 = authRealmObject != null ? (AuthRealmObject) mC.U0(authRealmObject) : null;
            Ia.b.a(mC, (Throwable) null);
            return LoginSession.INSTANCE.d(authRealmObject2);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final TokensRefreshResponseV3 f(String token, String refreshToken) throws ServerErrorException {
        t.f(token, "token");
        t.f(refreshToken, "refreshToken");
        TokensRefreshResponseV3 tokensRefreshResponseV3 = (TokensRefreshResponseV3) this.loginService.refreshToken(new TokensRefreshForm(token, refreshToken)).execute().body();
        if (tokensRefreshResponseV3 != null) {
            return tokensRefreshResponseV3;
        }
        throw new ServerErrorException();
    }

    public final RegisterDeviceResponse g() throws ServerErrorException {
        RegisterDeviceResponse registerDeviceResponse = (RegisterDeviceResponse) this.deviceRegisterService.getDeviceId().execute().body();
        if (registerDeviceResponse != null) {
            return registerDeviceResponse;
        }
        throw new ServerErrorException();
    }

    public final LoginSession h() throws ServerErrorException {
        GuestsResponse guestsResponse = (GuestsResponse) this.guestsService.getGuestCid().execute().body();
        if (guestsResponse != null) {
            return LoginSession.INSTANCE.a(guestsResponse);
        }
        throw new ServerErrorException();
    }

    public final q<LoginSession, UserProfile> i(String swId, String disneyIdAccessToken) throws ServerErrorException {
        t.f(swId, "swId");
        t.f(disneyIdAccessToken, "disneyIdAccessToken");
        LoginResponseV4 loginResponseV4 = (LoginResponseV4) this.authorizationLoginService.login(new LoginRequestV4(swId)).execute().body();
        if (loginResponseV4 != null) {
            return new q<>(LoginSession.INSTANCE.b(loginResponseV4, disneyIdAccessToken), loginResponseV4.getUserProfile());
        }
        throw new ServerErrorException();
    }

    public final q<LoginSession, UserProfile> j(String id) {
        t.f(id, "id");
        return i(DevLoginUtil.a.a(id), "00000000000000000000000000000000");
    }

    public final LogoutResponse k() throws ServerErrorException {
        LogoutResponse logoutResponse = (LogoutResponse) this.loginService.logout(new LogoutForm(e().getRefreshToken(), p065v7.f.a.j())).execute().body();
        if (logoutResponse != null) {
            return logoutResponse;
        }
        throw new ServerErrorException();
    }

    public final void l(final RegisterDeviceResponse response) {
        t.f(response, "response");
        com.google.firebase.crashlytics.a aVarA = com.google.firebase.crashlytics.a.a();
        String str = String.format("device %s", Arrays.copyOf(new Object[]{response.Zm()}, 1));
        t.e(str, "format(...)");
        aVarA.e(str);
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: Z7.c
                @Override // io.realm.M.a
                public final void a(M m) {
                    e.m(mC, response, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void n(final LoginSession loginSession) {
        t.f(loginSession, "loginSession");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: Z7.d
                @Override // io.realm.M.a
                public final void a(M m) {
                    e.o(mC, loginSession, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void p(final String accessToken) {
        t.f(accessToken, "accessToken");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: Z7.a
                @Override // io.realm.M.a
                public final void a(M m) {
                    e.q(mC, accessToken, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void r(final TokensRefreshResponseV3 tokensRefreshResponse) {
        t.f(tokensRefreshResponse, "tokensRefreshResponse");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: Z7.b
                @Override // io.realm.M.a
                public final void a(M m) {
                    e.s(mC, tokensRefreshResponse, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }
}
