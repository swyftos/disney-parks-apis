package jp.tokyodisneyresort.portalapp.domain.realm;

import io.realm.AbstractC1490c0;
import io.realm.K4;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import ya.c1;

/* JADX INFO: compiled from: UserInfoRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0096\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\rR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\rR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010\rR.\u0010-\u001a\u0004\u0018\u00010\u00022\b\u0010)\u001a\u0004\u0018\u00010\u00028V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001a\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010\r¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "Lio/realm/c0;", "", "firstName", "", "avatarId", "avatarUrl", "avatarAnimationUrl", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "planeFirstName", "Lza/G;", "jn", "(Ljava/lang/String;)V", "cn", "()Ljava/lang/String;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "dn", "in", "b", "J", "an", "()J", "gn", "(J)V", "c", "bn", "hn", "d", "Zm", "fn", "value", "e", "en", "kn", "swid", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class UserInfoRealmObject extends AbstractC1490c0 implements K4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private String firstName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long avatarId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String avatarUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String avatarAnimationUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String swid;

    /* JADX WARN: Multi-variable type inference failed */
    public UserInfoRealmObject() {
        this(null, 0L, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Ej(String str) {
        this.avatarAnimationUrl = str;
    }

    /* JADX INFO: renamed from: Ue, reason: from getter */
    public String getAvatarAnimationUrl() {
        return this.avatarAnimationUrl;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public String getFirstName() {
        return this.firstName;
    }

    public void Y(String str) {
        this.firstName = str;
    }

    /* JADX INFO: renamed from: Ze, reason: from getter */
    public long getAvatarId() {
        return this.avatarId;
    }

    public String Zm() {
        return getAvatarAnimationUrl();
    }

    public long an() {
        return getAvatarId();
    }

    public String bn() {
        return getAvatarUrl();
    }

    public String cn() {
        return c1.b(dn());
    }

    public String dn() {
        return getFirstName();
    }

    public String en() {
        String swid = getSwid();
        if (swid != null) {
            return c1.b(swid);
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfoRealmObject)) {
            return false;
        }
        UserInfoRealmObject userInfoRealmObject = (UserInfoRealmObject) other;
        return t.a(dn(), userInfoRealmObject.dn()) && an() == userInfoRealmObject.an() && t.a(bn(), userInfoRealmObject.bn()) && t.a(Zm(), userInfoRealmObject.Zm());
    }

    public void fn(String str) {
        Ej(str);
    }

    public void gn(long j) {
        m9(j);
    }

    public void h5(String str) {
        this.swid = str;
    }

    public int hashCode() {
        return (((((dn().hashCode() * 31) + Long.hashCode(an())) * 31) + bn().hashCode()) * 31) + (Zm() == null ? 0 : Zm().hashCode());
    }

    public void hn(String str) {
        t.f(str, "<set-?>");
        n7(str);
    }

    public void in(String str) {
        t.f(str, "<set-?>");
        Y(str);
    }

    public void jn(String planeFirstName) {
        t.f(planeFirstName, "planeFirstName");
        in(c1.c(planeFirstName));
    }

    public void kn(String str) {
        h5(str != null ? c1.c(str) : null);
    }

    public void m9(long j) {
        this.avatarId = j;
    }

    /* JADX INFO: renamed from: n6, reason: from getter */
    public String getSwid() {
        return this.swid;
    }

    public void n7(String str) {
        this.avatarUrl = str;
    }

    /* JADX INFO: renamed from: nd, reason: from getter */
    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String toString() {
        return "UserInfoRealmObject(firstName=" + dn() + ", avatarId=" + an() + ", avatarUrl=" + bn() + ", avatarAnimationUrl=" + Zm() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ UserInfoRealmObject(String str, long j, String str2, String str3, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? -1L : j, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? null : str3);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserInfoRealmObject(String str, long j, String str2, String str3) {
        t.f(str, "firstName");
        t.f(str2, "avatarUrl");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Y(str);
        m9(j);
        n7(str2);
        Ej(str3);
    }
}
