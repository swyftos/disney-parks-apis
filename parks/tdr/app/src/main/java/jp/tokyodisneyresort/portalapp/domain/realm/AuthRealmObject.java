package jp.tokyodisneyresort.portalapp.domain.realm;

import io.realm.A4;
import io.realm.AbstractC1490c0;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: AuthRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0096\b\u0018\u0000 !2\u00020\u0001:\u0001\u0013B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u0017¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/AuthRealmObject;", "Lio/realm/c0;", "", "cognitoId", "token", "refreshToken", "disneyIdAccessToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Zm", "dn", "(Ljava/lang/String;)V", "b", "cn", "gn", "c", "bn", "fn", "d", "an", "en", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class AuthRealmObject extends AbstractC1490c0 implements A4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private String cognitoId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String token;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String refreshToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String disneyIdAccessToken;

    /* JADX WARN: Multi-variable type inference failed */
    public AuthRealmObject() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Dj(String str) {
        this.token = str;
    }

    public void L7(String str) {
        this.refreshToken = str;
    }

    /* JADX INFO: renamed from: Lf, reason: from getter */
    public String getCognitoId() {
        return this.cognitoId;
    }

    public void Mk(String str) {
        this.cognitoId = str;
    }

    public String Zm() {
        return getCognitoId();
    }

    public String an() {
        return getDisneyIdAccessToken();
    }

    public String bn() {
        return getRefreshToken();
    }

    public String cn() {
        return getToken();
    }

    /* JADX INFO: renamed from: d8, reason: from getter */
    public String getToken() {
        return this.token;
    }

    public void dn(String str) {
        t.f(str, "<set-?>");
        Mk(str);
    }

    public void en(String str) {
        w7(str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthRealmObject)) {
            return false;
        }
        AuthRealmObject authRealmObject = (AuthRealmObject) other;
        return t.a(Zm(), authRealmObject.Zm()) && t.a(cn(), authRealmObject.cn()) && t.a(bn(), authRealmObject.bn()) && t.a(an(), authRealmObject.an());
    }

    public void fn(String str) {
        t.f(str, "<set-?>");
        L7(str);
    }

    public void gn(String str) {
        t.f(str, "<set-?>");
        Dj(str);
    }

    public int hashCode() {
        return (((((Zm().hashCode() * 31) + cn().hashCode()) * 31) + bn().hashCode()) * 31) + (an() == null ? 0 : an().hashCode());
    }

    /* JADX INFO: renamed from: pd, reason: from getter */
    public String getDisneyIdAccessToken() {
        return this.disneyIdAccessToken;
    }

    /* JADX INFO: renamed from: sb, reason: from getter */
    public String getRefreshToken() {
        return this.refreshToken;
    }

    public String toString() {
        return "AuthRealmObject(cognitoId=" + Zm() + ", token=" + cn() + ", refreshToken=" + bn() + ", disneyIdAccessToken=" + an() + ")";
    }

    public void w7(String str) {
        this.disneyIdAccessToken = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AuthRealmObject(String str, String str2, String str3, String str4, int i, k kVar) {
        this((i & 1) != 0 ? "NOT_INITIALIZED_ID" : str, (i & 2) != 0 ? "NOT_INITIALIZED_TOKEN" : str2, (i & 4) != 0 ? "NOT_INITIALIZED_REFRESH_TOKEN" : str3, (i & 8) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AuthRealmObject(String str, String str2, String str3, String str4) {
        t.f(str, "cognitoId");
        t.f(str2, "token");
        t.f(str3, "refreshToken");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Mk(str);
        Dj(str2);
        L7(str3);
        w7(str4);
    }
}
