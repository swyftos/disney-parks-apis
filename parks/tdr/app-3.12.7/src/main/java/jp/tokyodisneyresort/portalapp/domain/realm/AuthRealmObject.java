package jp.tokyodisneyresort.portalapp.domain.realm;

import io.realm.AbstractC3465c0;
import io.realm.G4;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: AuthRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0096\b\u0018\u0000 !2\u00020\u0001:\u0001\u0013B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u0017¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/AuthRealmObject;", "Lio/realm/c0;", "", "cognitoId", "token", "refreshToken", "disneyIdAccessToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Fn", "Jn", "(Ljava/lang/String;)V", "b", "In", "Mn", "c", "Hn", "Ln", "d", "Gn", "Kn", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class AuthRealmObject extends AbstractC3465c0 implements G4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String cognitoId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String token;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String refreshToken;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String disneyIdAccessToken;

    /* JADX WARN: Multi-variable type inference failed */
    public AuthRealmObject() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Cb, reason: from getter */
    public String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: Dd, reason: from getter */
    public String getDisneyIdAccessToken() {
        return this.disneyIdAccessToken;
    }

    public String Fn() {
        return getCognitoId();
    }

    public String Gn() {
        return getDisneyIdAccessToken();
    }

    public String Hn() {
        return getRefreshToken();
    }

    public String In() {
        return getToken();
    }

    public void Jn(String str) {
        C4448t.f(str, "<set-?>");
        nl(str);
    }

    public void Kn(String str) {
        x7(str);
    }

    public void Ln(String str) {
        C4448t.f(str, "<set-?>");
        N7(str);
    }

    public void Mn(String str) {
        C4448t.f(str, "<set-?>");
        dk(str);
    }

    public void N7(String str) {
        this.refreshToken = str;
    }

    /* JADX INFO: renamed from: cg, reason: from getter */
    public String getCognitoId() {
        return this.cognitoId;
    }

    public void dk(String str) {
        this.token = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthRealmObject)) {
            return false;
        }
        AuthRealmObject authRealmObject = (AuthRealmObject) other;
        return C4448t.a(Fn(), authRealmObject.Fn()) && C4448t.a(In(), authRealmObject.In()) && C4448t.a(Hn(), authRealmObject.Hn()) && C4448t.a(Gn(), authRealmObject.Gn());
    }

    /* JADX INFO: renamed from: h8, reason: from getter */
    public String getToken() {
        return this.token;
    }

    public int hashCode() {
        return (((((Fn().hashCode() * 31) + In().hashCode()) * 31) + Hn().hashCode()) * 31) + (Gn() == null ? 0 : Gn().hashCode());
    }

    public void nl(String str) {
        this.cognitoId = str;
    }

    public String toString() {
        return "AuthRealmObject(cognitoId=" + Fn() + ", token=" + In() + ", refreshToken=" + Hn() + ", disneyIdAccessToken=" + Gn() + ")";
    }

    public void x7(String str) {
        this.disneyIdAccessToken = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AuthRealmObject(String str, String str2, String str3, String str4, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "NOT_INITIALIZED_ID" : str, (i10 & 2) != 0 ? "NOT_INITIALIZED_TOKEN" : str2, (i10 & 4) != 0 ? "NOT_INITIALIZED_REFRESH_TOKEN" : str3, (i10 & 8) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AuthRealmObject(String cognitoId, String token, String refreshToken, String str) {
        C4448t.f(cognitoId, "cognitoId");
        C4448t.f(token, "token");
        C4448t.f(refreshToken, "refreshToken");
        if (this instanceof o) {
            ((o) this).jj();
        }
        nl(cognitoId);
        dk(token);
        N7(refreshToken);
        x7(str);
    }
}
