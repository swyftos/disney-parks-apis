package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.K2;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: OnlineCheckinAssignedMember.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b$\b\u0096\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010\u001cR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0019\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010\u001cR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010\u0010\"\u0004\b.\u0010\u001cR\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0019\u001a\u0004\b6\u0010\u0010\"\u0004\b7\u0010\u001c¨\u00068"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinAssignedMember;", "Lio/realm/c0;", "", "userUuid", "", "memberFixed", "lastName", "firstName", "pronunciationName", "avatarImage", "Ljava/util/Date;", "assignedAt", "countryCode", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "gn", "setUserUuid", "(Ljava/lang/String;)V", "b", "Z", "en", "()Z", "setMemberFixed", "(Z)V", "c", "dn", "setLastName", "d", "cn", "setFirstName", "e", "fn", "setPronunciationName", "f", "an", "setAvatarImage", "g", "Ljava/util/Date;", "Zm", "()Ljava/util/Date;", "setAssignedAt", "(Ljava/util/Date;)V", "h", "bn", "setCountryCode", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class OnlineCheckinAssignedMember extends AbstractC1490c0 implements K2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("userUuid")
    private String userUuid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("memberFixed")
    private boolean memberFixed;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("lastName")
    private String lastName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("firstName")
    private String firstName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("pronunciationName")
    private String pronunciationName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("avatarImage")
    private String avatarImage;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("assignedAt")
    private Date assignedAt;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("countryCode")
    private String countryCode;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinAssignedMember() {
        this(null, false, null, null, null, null, null, null, 255, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void B1(String str) {
        this.userUuid = str;
    }

    public void D1(String str) {
        this.countryCode = str;
    }

    /* JADX INFO: renamed from: E1, reason: from getter */
    public String getPronunciationName() {
        return this.pronunciationName;
    }

    public void I7(Date date) {
        this.assignedAt = date;
    }

    /* JADX INFO: renamed from: K1, reason: from getter */
    public String getUserUuid() {
        return this.userUuid;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public String getFirstName() {
        return this.firstName;
    }

    public void Y(String str) {
        this.firstName = str;
    }

    public Date Zm() {
        return getAssignedAt();
    }

    public String an() {
        return getAvatarImage();
    }

    public String bn() {
        return getCountryCode();
    }

    public String cn() {
        return getFirstName();
    }

    public void df(boolean z) {
        this.memberFixed = z;
    }

    /* JADX INFO: renamed from: dh, reason: from getter */
    public Date getAssignedAt() {
        return this.assignedAt;
    }

    public String dn() {
        return getLastName();
    }

    public boolean en() {
        return getMemberFixed();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinAssignedMember)) {
            return false;
        }
        OnlineCheckinAssignedMember onlineCheckinAssignedMember = (OnlineCheckinAssignedMember) other;
        return t.a(gn(), onlineCheckinAssignedMember.gn()) && en() == onlineCheckinAssignedMember.en() && t.a(dn(), onlineCheckinAssignedMember.dn()) && t.a(cn(), onlineCheckinAssignedMember.cn()) && t.a(fn(), onlineCheckinAssignedMember.fn()) && t.a(an(), onlineCheckinAssignedMember.an()) && t.a(Zm(), onlineCheckinAssignedMember.Zm()) && t.a(bn(), onlineCheckinAssignedMember.bn());
    }

    public String fn() {
        return getPronunciationName();
    }

    public String gn() {
        return getUserUuid();
    }

    public int hashCode() {
        return (((((((((((((gn().hashCode() * 31) + Boolean.hashCode(en())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + Zm().hashCode()) * 31) + (bn() != null ? bn().hashCode() : 0);
    }

    public void j0(String str) {
        this.lastName = str;
    }

    /* JADX INFO: renamed from: oa, reason: from getter */
    public boolean getMemberFixed() {
        return this.memberFixed;
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: r1, reason: from getter */
    public String getAvatarImage() {
        return this.avatarImage;
    }

    public void t1(String str) {
        this.avatarImage = str;
    }

    public String toString() {
        return "OnlineCheckinAssignedMember(userUuid=" + gn() + ", memberFixed=" + en() + ", lastName=" + dn() + ", firstName=" + cn() + ", pronunciationName=" + fn() + ", avatarImage=" + an() + ", assignedAt=" + Zm() + ", countryCode=" + bn() + ")";
    }

    public void u1(String str) {
        this.pronunciationName = str;
    }

    /* JADX INFO: renamed from: x1, reason: from getter */
    public String getCountryCode() {
        return this.countryCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ OnlineCheckinAssignedMember(String str, boolean z, String str2, String str3, String str4, String str5, Date date, String str6, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? new Date() : date, (i & 128) != 0 ? null : str6);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinAssignedMember(String str, boolean z, String str2, String str3, String str4, String str5, Date date, String str6) {
        t.f(str, "userUuid");
        t.f(date, "assignedAt");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        B1(str);
        df(z);
        j0(str2);
        Y(str3);
        u1(str4);
        t1(str5);
        I7(date);
        D1(str6);
    }
}
