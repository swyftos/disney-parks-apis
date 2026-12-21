package D7;

import L7.UserProfile;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: D7.i, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: LoginResponseV4.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u000b\"\u0004\b\u0018\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\u0016R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"LD7/i;", "", "", "cid", "ctoken", "refreshToken", "LL7/L0;", "userProfile", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LL7/L0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "setCid", "(Ljava/lang/String;)V", "b", "setCtoken", "c", "setRefreshToken", "d", "LL7/L0;", "()LL7/L0;", "setUserProfile", "(LL7/L0;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LoginResponseV4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("cid")
    private String cid;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("ctoken")
    private String ctoken;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("refreshToken")
    private String refreshToken;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("userProfile")
    private UserProfile userProfile;

    public LoginResponseV4() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCid() {
        return this.cid;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCtoken() {
        return this.ctoken;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final UserProfile getUserProfile() {
        return this.userProfile;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginResponseV4)) {
            return false;
        }
        LoginResponseV4 loginResponseV4 = (LoginResponseV4) other;
        return C4448t.a(this.cid, loginResponseV4.cid) && C4448t.a(this.ctoken, loginResponseV4.ctoken) && C4448t.a(this.refreshToken, loginResponseV4.refreshToken) && C4448t.a(this.userProfile, loginResponseV4.userProfile);
    }

    public int hashCode() {
        int iHashCode = ((((this.cid.hashCode() * 31) + this.ctoken.hashCode()) * 31) + this.refreshToken.hashCode()) * 31;
        UserProfile userProfile = this.userProfile;
        return iHashCode + (userProfile == null ? 0 : userProfile.hashCode());
    }

    public String toString() {
        return "LoginResponseV4(cid=" + this.cid + ", ctoken=" + this.ctoken + ", refreshToken=" + this.refreshToken + ", userProfile=" + this.userProfile + ")";
    }

    public LoginResponseV4(String cid, String ctoken, String refreshToken, UserProfile userProfile) {
        C4448t.f(cid, "cid");
        C4448t.f(ctoken, "ctoken");
        C4448t.f(refreshToken, "refreshToken");
        this.cid = cid;
        this.ctoken = ctoken;
        this.refreshToken = refreshToken;
        this.userProfile = userProfile;
    }

    public /* synthetic */ LoginResponseV4(String str, String str2, String str3, UserProfile userProfile, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? null : userProfile);
    }
}
