package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1571m2;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: FutureMultiAssignableMember.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0096\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u001bR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010\u001bR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010\u001bR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010\u001bR\"\u0010\n\u001a\u00020\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignableMember;", "Lio/realm/c0;", "", "userUuid", "lastName", "firstName", "pronunciationName", "avatarImage", "countryCode", "Ljava/util/Date;", "joinedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "fn", "setUserUuid", "(Ljava/lang/String;)V", "b", "dn", "setLastName", "c", "bn", "setFirstName", "d", "en", "setPronunciationName", "e", "Zm", "setAvatarImage", "f", "an", "setCountryCode", "g", "Ljava/util/Date;", "cn", "()Ljava/util/Date;", "setJoinedAt", "(Ljava/util/Date;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FutureMultiAssignableMember extends AbstractC1490c0 implements InterfaceC1571m2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("userUuid")
    private String userUuid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("lastName")
    private String lastName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("firstName")
    private String firstName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("pronunciationName")
    private String pronunciationName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("avatarImage")
    private String avatarImage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("countryCode")
    private String countryCode;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("joinedAt")
    private Date joinedAt;

    /* JADX WARN: Multi-variable type inference failed */
    public FutureMultiAssignableMember() {
        this(null, null, null, null, null, null, null, 127, null);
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

    public String Zm() {
        return getAvatarImage();
    }

    public String an() {
        return getCountryCode();
    }

    public String bn() {
        return getFirstName();
    }

    public Date cn() {
        return getJoinedAt();
    }

    public String dn() {
        return getLastName();
    }

    public String en() {
        return getPronunciationName();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FutureMultiAssignableMember)) {
            return false;
        }
        FutureMultiAssignableMember futureMultiAssignableMember = (FutureMultiAssignableMember) other;
        return t.a(fn(), futureMultiAssignableMember.fn()) && t.a(dn(), futureMultiAssignableMember.dn()) && t.a(bn(), futureMultiAssignableMember.bn()) && t.a(en(), futureMultiAssignableMember.en()) && t.a(Zm(), futureMultiAssignableMember.Zm()) && t.a(an(), futureMultiAssignableMember.an()) && t.a(cn(), futureMultiAssignableMember.cn());
    }

    public String fn() {
        return getUserUuid();
    }

    public int hashCode() {
        return (((((((((((fn().hashCode() * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (an() != null ? an().hashCode() : 0)) * 31) + cn().hashCode();
    }

    public void j0(String str) {
        this.lastName = str;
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

    /* JADX INFO: renamed from: t4, reason: from getter */
    public Date getJoinedAt() {
        return this.joinedAt;
    }

    public String toString() {
        return "FutureMultiAssignableMember(userUuid=" + fn() + ", lastName=" + dn() + ", firstName=" + bn() + ", pronunciationName=" + en() + ", avatarImage=" + Zm() + ", countryCode=" + an() + ", joinedAt=" + cn() + ")";
    }

    public void u1(String str) {
        this.pronunciationName = str;
    }

    public void w5(Date date) {
        this.joinedAt = date;
    }

    /* JADX INFO: renamed from: x1, reason: from getter */
    public String getCountryCode() {
        return this.countryCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FutureMultiAssignableMember(String str, String str2, String str3, String str4, String str5, String str6, Date date, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? new Date() : date);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FutureMultiAssignableMember(String str, String str2, String str3, String str4, String str5, String str6, Date date) {
        t.f(str, "userUuid");
        t.f(date, "joinedAt");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        B1(str);
        j0(str2);
        Y(str3);
        u1(str4);
        t1(str5);
        D1(str6);
        w5(date);
    }
}
