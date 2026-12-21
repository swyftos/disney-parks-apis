package Y7;

import D7.GuestsResponse;
import D7.LoginResponseV4;
import D7.LogoutResponse;
import jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: Y7.g, reason: from toString */
/* JADX INFO: compiled from: LoginSession.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001\u0014B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u001dR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001e\u0010\f\"\u0004\b!\u0010\u001dR$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001a\u0010\f\"\u0004\b\"\u0010\u001dR\u0011\u0010%\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"LY7/g;", "", "LY7/h;", "userType", "", "cognitoId", "token", "refreshToken", "disneyIdAccessToken", "<init>", "(LY7/h;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LY7/h;", "e", "()LY7/h;", "setUserType", "(LY7/h;)V", "b", "Ljava/lang/String;", "setCognitoId", "(Ljava/lang/String;)V", "c", "d", "setToken", "setRefreshToken", "setDisneyIdAccessToken", "f", "()Z", "isLoggedIn", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LoginSession {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private h userType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private String cognitoId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private String token;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private String refreshToken;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private String disneyIdAccessToken;

    /* JADX INFO: renamed from: Y7.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LoginSession.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"LY7/g$a;", "", "<init>", "()V", "", "cid", "LY7/g;", "e", "(Ljava/lang/String;)LY7/g;", "token", "refreshToken", "disneyIdAccessToken", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LY7/g;", "Ljp/tokyodisneyresort/portalapp/domain/realm/AuthRealmObject;", "authRealmObject", "d", "(Ljp/tokyodisneyresort/portalapp/domain/realm/AuthRealmObject;)LY7/g;", "LD7/h;", "guestsResponse", "a", "(LD7/h;)LY7/g;", "LD7/j;", "logoutResponse", "c", "(LD7/j;)LY7/g;", "LD7/i;", "loginResponse", "b", "(LD7/i;Ljava/lang/String;)LY7/g;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private final LoginSession e(String cid) {
            return new LoginSession(h.Guest, cid, "NOT_INITIALIZED_TOKEN", "NOT_INITIALIZED_REFRESH_TOKEN", null, 16, null);
        }

        private final LoginSession f(String cid, String token, String refreshToken, String disneyIdAccessToken) {
            h hVar = h.Login;
            if (cid.length() == 0) {
                cid = "NOT_INITIALIZED_ID";
            }
            String str = cid;
            if (token.length() == 0) {
                token = "NOT_INITIALIZED_TOKEN";
            }
            String str2 = token;
            if (refreshToken.length() == 0) {
                refreshToken = "NOT_INITIALIZED_REFRESH_TOKEN";
            }
            return new LoginSession(hVar, str, str2, refreshToken, disneyIdAccessToken);
        }

        public final LoginSession a(GuestsResponse guestsResponse) {
            C4448t.f(guestsResponse, "guestsResponse");
            return e(guestsResponse.getCid().length() > 0 ? guestsResponse.getCid() : "NOT_INITIALIZED_ID");
        }

        public final LoginSession b(LoginResponseV4 loginResponse, String disneyIdAccessToken) {
            C4448t.f(loginResponse, "loginResponse");
            C4448t.f(disneyIdAccessToken, "disneyIdAccessToken");
            return f(loginResponse.getCid(), loginResponse.getCtoken(), loginResponse.getRefreshToken(), disneyIdAccessToken);
        }

        public final LoginSession c(LogoutResponse logoutResponse) {
            C4448t.f(logoutResponse, "logoutResponse");
            return e(logoutResponse.getCid().length() > 0 ? logoutResponse.getCid() : "NOT_INITIALIZED_ID");
        }

        public final LoginSession d(AuthRealmObject authRealmObject) {
            if (authRealmObject == null || C4448t.a("NOT_INITIALIZED_ID", authRealmObject.Fn())) {
                return new LoginSession(null, null, null, null, null, 31, null);
            }
            return C4448t.a("NOT_INITIALIZED_TOKEN", authRealmObject.In()) ? e(authRealmObject.Fn()) : f(authRealmObject.Fn(), authRealmObject.In(), authRealmObject.Hn(), authRealmObject.Gn());
        }

        private Companion() {
        }
    }

    public LoginSession() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCognitoId() {
        return this.cognitoId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDisneyIdAccessToken() {
        return this.disneyIdAccessToken;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final h getUserType() {
        return this.userType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginSession)) {
            return false;
        }
        LoginSession loginSession = (LoginSession) other;
        return this.userType == loginSession.userType && C4448t.a(this.cognitoId, loginSession.cognitoId) && C4448t.a(this.token, loginSession.token) && C4448t.a(this.refreshToken, loginSession.refreshToken) && C4448t.a(this.disneyIdAccessToken, loginSession.disneyIdAccessToken);
    }

    public final boolean f() {
        return this.userType == h.Login;
    }

    public int hashCode() {
        int iHashCode = ((((((this.userType.hashCode() * 31) + this.cognitoId.hashCode()) * 31) + this.token.hashCode()) * 31) + this.refreshToken.hashCode()) * 31;
        String str = this.disneyIdAccessToken;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LoginSession(userType=" + this.userType + ", cognitoId=" + this.cognitoId + ", token=" + this.token + ", refreshToken=" + this.refreshToken + ", disneyIdAccessToken=" + this.disneyIdAccessToken + ")";
    }

    public LoginSession(h userType, String cognitoId, String token, String refreshToken, String str) {
        C4448t.f(userType, "userType");
        C4448t.f(cognitoId, "cognitoId");
        C4448t.f(token, "token");
        C4448t.f(refreshToken, "refreshToken");
        this.userType = userType;
        this.cognitoId = cognitoId;
        this.token = token;
        this.refreshToken = refreshToken;
        this.disneyIdAccessToken = str;
    }

    public /* synthetic */ LoginSession(h hVar, String str, String str2, String str3, String str4, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? h.NotInitialized : hVar, (i10 & 2) != 0 ? "NOT_INITIALIZED_ID" : str, (i10 & 4) != 0 ? "NOT_INITIALIZED_TOKEN" : str2, (i10 & 8) != 0 ? "NOT_INITIALIZED_REFRESH_TOKEN" : str3, (i10 & 16) != 0 ? null : str4);
    }
}
