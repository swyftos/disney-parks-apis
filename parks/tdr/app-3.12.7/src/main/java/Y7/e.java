package Y7;

import A7.LoginRequestV4;
import A7.LogoutForm;
import A7.TokensRefreshForm;
import D7.GuestsResponse;
import D7.LoginResponseV4;
import D7.LogoutResponse;
import D7.TokensRefreshResponseV3;
import L7.UserProfile;
import android.content.Context;
import io.realm.M;
import java.io.IOException;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationLoginService;
import jp.tokyodisneyresort.portalapp.domain.apis.DeviceRegisterService;
import jp.tokyodisneyresort.portalapp.domain.apis.GuestsService;
import jp.tokyodisneyresort.portalapp.domain.apis.LoginService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.RegisterDeviceResponse;
import jp.tokyodisneyresort.portalapp.domain.login.DevLoginUtil;
import jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject;
import jp.tokyodisneyresort.portalapp.utils.B0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: LoginLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 (2\u00020\u0001:\u00014B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u001d\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u0018¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0015¢\u0006\u0004\b*\u0010\u0017J\u0015\u0010,\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u0015¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u0018¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00122\u0006\u00101\u001a\u00020'¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010<¨\u0006="}, d2 = {"LY7/e;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/GuestsService;", "guestsService", "Ljp/tokyodisneyresort/portalapp/domain/apis/LoginService;", "loginService", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationLoginService;", "authorizationLoginService", "Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceRegisterService;", "deviceRegisterService", "Landroid/content/Context;", "context", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/GuestsService;Ljp/tokyodisneyresort/portalapp/domain/apis/LoginService;Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationLoginService;Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceRegisterService;Landroid/content/Context;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RegisterDeviceResponse;", "g", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RegisterDeviceResponse;", "response", "Lza/G;", "l", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/RegisterDeviceResponse;)V", "LY7/g;", "h", "()LY7/g;", "", "id", "Lza/q;", "LL7/L0;", "j", "(Ljava/lang/String;)Lza/q;", "swId", "disneyIdAccessToken", "i", "(Ljava/lang/String;Ljava/lang/String;)Lza/q;", "LD7/j;", "k", "()LD7/j;", "token", "refreshToken", "LD7/M;", "f", "(Ljava/lang/String;Ljava/lang/String;)LD7/M;", "e", "loginSession", "n", "(LY7/g;)V", "accessToken", "p", "(Ljava/lang/String;)V", "tokensRefreshResponse", "r", "(LD7/M;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/GuestsService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/LoginService;", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationLoginService;", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceRegisterService;", "Landroid/content/Context;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final GuestsService guestsService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LoginService loginService;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final AuthorizationLoginService authorizationLoginService;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final DeviceRegisterService deviceRegisterService;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    @p139k7.a
    public e(GuestsService guestsService, LoginService loginService, AuthorizationLoginService authorizationLoginService, DeviceRegisterService deviceRegisterService, Context context) {
        C4448t.f(guestsService, "guestsService");
        C4448t.f(loginService, "loginService");
        C4448t.f(authorizationLoginService, "authorizationLoginService");
        C4448t.f(deviceRegisterService, "deviceRegisterService");
        C4448t.f(context, "context");
        this.guestsService = guestsService;
        this.loginService = loginService;
        this.authorizationLoginService = authorizationLoginService;
        this.deviceRegisterService = deviceRegisterService;
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(M m10, RegisterDeviceResponse registerDeviceResponse, M m11) {
        m10.x1(RegisterDeviceResponse.class).w().a();
        m10.r1(registerDeviceResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(M m10, LoginSession loginSession, M m11) {
        AuthRealmObject authRealmObject = (AuthRealmObject) m10.x1(AuthRealmObject.class).x();
        if (authRealmObject == null) {
            authRealmObject = (AuthRealmObject) m10.g1(AuthRealmObject.class);
        }
        authRealmObject.Jn(loginSession.getCognitoId());
        authRealmObject.Mn(loginSession.getToken());
        authRealmObject.Ln(loginSession.getRefreshToken());
        authRealmObject.Kn(loginSession.getDisneyIdAccessToken());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(M m10, String str, M m11) {
        AuthRealmObject authRealmObject = (AuthRealmObject) m10.x1(AuthRealmObject.class).x();
        if (authRealmObject == null) {
            authRealmObject = (AuthRealmObject) m10.g1(AuthRealmObject.class);
        }
        authRealmObject.Kn(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(M m10, TokensRefreshResponseV3 tokensRefreshResponseV3, M m11) {
        AuthRealmObject authRealmObject = (AuthRealmObject) m10.x1(AuthRealmObject.class).x();
        if (authRealmObject != null) {
            authRealmObject.Mn(tokensRefreshResponseV3.getCtoken());
        }
    }

    public final LoginSession e() throws IOException {
        M mC = B0.f46809a.c();
        try {
            AuthRealmObject authRealmObject = (AuthRealmObject) mC.x1(AuthRealmObject.class).x();
            AuthRealmObject authRealmObject2 = authRealmObject != null ? (AuthRealmObject) mC.N0(authRealmObject) : null;
            Ia.b.a(mC, null);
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
        C4448t.f(token, "token");
        C4448t.f(refreshToken, "refreshToken");
        TokensRefreshResponseV3 tokensRefreshResponseV3Body = this.loginService.refreshToken(new TokensRefreshForm(token, refreshToken)).execute().body();
        if (tokensRefreshResponseV3Body != null) {
            return tokensRefreshResponseV3Body;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final RegisterDeviceResponse g() {
        RegisterDeviceResponse registerDeviceResponseBody = this.deviceRegisterService.getDeviceId().execute().body();
        if (registerDeviceResponseBody != null) {
            return registerDeviceResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final LoginSession h() {
        GuestsResponse guestsResponseBody = this.guestsService.getGuestCid().execute().body();
        if (guestsResponseBody != null) {
            return LoginSession.INSTANCE.a(guestsResponseBody);
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final q<LoginSession, UserProfile> i(String swId, String disneyIdAccessToken) {
        C4448t.f(swId, "swId");
        C4448t.f(disneyIdAccessToken, "disneyIdAccessToken");
        LoginResponseV4 loginResponseV4Body = this.authorizationLoginService.login(new LoginRequestV4(swId)).execute().body();
        if (loginResponseV4Body != null) {
            return new q<>(LoginSession.INSTANCE.b(loginResponseV4Body, disneyIdAccessToken), loginResponseV4Body.getUserProfile());
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final q<LoginSession, UserProfile> j(String id) {
        C4448t.f(id, "id");
        return i(DevLoginUtil.f40013a.a(this.context, id), "00000000000000000000000000000000");
    }

    public final LogoutResponse k() {
        LogoutResponse logoutResponseBody = this.loginService.logout(new LogoutForm(e().getRefreshToken(), p230r7.g.f51057a.j())).execute().body();
        if (logoutResponseBody != null) {
            return logoutResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void l(final RegisterDeviceResponse response) {
        C4448t.f(response, "response");
        com.google.firebase.crashlytics.a aVarA = com.google.firebase.crashlytics.a.a();
        String str = String.format("device %s", Arrays.copyOf(new Object[]{response.Fn()}, 1));
        C4448t.e(str, "format(...)");
        aVarA.e(str);
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: Y7.c
                @Override // io.realm.M.a
                public final void a(M m10) {
                    e.m(mC, response, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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
        C4448t.f(loginSession, "loginSession");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: Y7.d
                @Override // io.realm.M.a
                public final void a(M m10) {
                    e.o(mC, loginSession, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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
        C4448t.f(accessToken, "accessToken");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: Y7.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    e.q(mC, accessToken, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void r(final TokensRefreshResponseV3 tokensRefreshResponse) throws IOException {
        C4448t.f(tokensRefreshResponse, "tokensRefreshResponse");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: Y7.b
                @Override // io.realm.M.a
                public final void a(M m10) {
                    e.s(mC, tokensRefreshResponse, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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
