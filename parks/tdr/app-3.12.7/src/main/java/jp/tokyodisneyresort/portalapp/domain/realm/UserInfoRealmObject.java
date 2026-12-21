package jp.tokyodisneyresort.portalapp.domain.realm;

import io.realm.AbstractC3465c0;
import io.realm.Q4;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.e1;

/* JADX INFO: compiled from: UserInfoRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0096\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\rR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\rR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010\rR.\u0010-\u001a\u0004\u0018\u00010\u00022\b\u0010)\u001a\u0004\u0018\u00010\u00028V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001a\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010\r¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "Lio/realm/c0;", "", "firstName", "", "avatarId", "avatarUrl", "avatarAnimationUrl", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "planeFirstName", "Lza/G;", "Pn", "(Ljava/lang/String;)V", "In", "()Ljava/lang/String;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Jn", "On", "b", "J", "Gn", "()J", "Mn", "(J)V", "c", "Hn", "Nn", "d", "Fn", "Ln", "value", "e", "Kn", "Qn", "swid", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class UserInfoRealmObject extends AbstractC3465c0 implements Q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String firstName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long avatarId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String avatarUrl;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String avatarAnimationUrl;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String swid;

    /* JADX WARN: Multi-variable type inference failed */
    public UserInfoRealmObject() {
        this(null, 0L, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Bd, reason: from getter */
    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String Fn() {
        return getAvatarAnimationUrl();
    }

    public long Gn() {
        return getAvatarId();
    }

    public String Hn() {
        return getAvatarUrl();
    }

    public String In() {
        return e1.b(Jn());
    }

    public String Jn() {
        return getFirstName();
    }

    public String Kn() {
        String swid = getSwid();
        if (swid != null) {
            return e1.b(swid);
        }
        return null;
    }

    public void Ln(String str) {
        ek(str);
    }

    public void Mn(long j10) {
        q9(j10);
    }

    public void Nn(String str) {
        C4448t.f(str, "<set-?>");
        o7(str);
    }

    public void On(String str) {
        C4448t.f(str, "<set-?>");
        Y(str);
    }

    public void Pn(String planeFirstName) {
        C4448t.f(planeFirstName, "planeFirstName");
        On(e1.c(planeFirstName));
    }

    public void Qn(String str) {
        h5(str != null ? e1.c(str) : null);
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public String getFirstName() {
        return this.firstName;
    }

    public void Y(String str) {
        this.firstName = str;
    }

    public void ek(String str) {
        this.avatarAnimationUrl = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfoRealmObject)) {
            return false;
        }
        UserInfoRealmObject userInfoRealmObject = (UserInfoRealmObject) other;
        return C4448t.a(Jn(), userInfoRealmObject.Jn()) && Gn() == userInfoRealmObject.Gn() && C4448t.a(Hn(), userInfoRealmObject.Hn()) && C4448t.a(Fn(), userInfoRealmObject.Fn());
    }

    public void h5(String str) {
        this.swid = str;
    }

    public int hashCode() {
        return (((((Jn().hashCode() * 31) + Long.hashCode(Gn())) * 31) + Hn().hashCode()) * 31) + (Fn() == null ? 0 : Fn().hashCode());
    }

    /* JADX INFO: renamed from: kf, reason: from getter */
    public String getAvatarAnimationUrl() {
        return this.avatarAnimationUrl;
    }

    /* JADX INFO: renamed from: n6, reason: from getter */
    public String getSwid() {
        return this.swid;
    }

    public void o7(String str) {
        this.avatarUrl = str;
    }

    /* JADX INFO: renamed from: pf, reason: from getter */
    public long getAvatarId() {
        return this.avatarId;
    }

    public void q9(long j10) {
        this.avatarId = j10;
    }

    public String toString() {
        return "UserInfoRealmObject(firstName=" + Jn() + ", avatarId=" + Gn() + ", avatarUrl=" + Hn() + ", avatarAnimationUrl=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ UserInfoRealmObject(String str, long j10, String str2, String str3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? -1L : j10, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? null : str3);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserInfoRealmObject(String firstName, long j10, String avatarUrl, String str) {
        C4448t.f(firstName, "firstName");
        C4448t.f(avatarUrl, "avatarUrl");
        if (this instanceof o) {
            ((o) this).jj();
        }
        Y(firstName);
        q9(j10);
        o7(avatarUrl);
        ek(str);
    }
}
