package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.T2;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PartyGroupMember.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b'\b\u0096\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u001dR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001a\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010\u001dR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001a\u001a\u0004\b+\u0010\u0011\"\u0004\b,\u0010\u001dR\"\u0010\n\u001a\u00020\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\f\u001a\u00020\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\r\u001a\u00020\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u00104\u001a\u0004\b:\u00106\"\u0004\b;\u00108¨\u0006<"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroupMember;", "Lio/realm/c0;", "", "userUuid", "lastName", "firstName", "pronunciationName", "avatarImage", "countryCode", "Ljava/util/Date;", "joinedAt", "", "operatesGroup", "assigned", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "hn", "setUserUuid", "(Ljava/lang/String;)V", "b", "en", "setLastName", "c", "cn", "setFirstName", "d", "gn", "setPronunciationName", "e", "an", "setAvatarImage", "f", "bn", "setCountryCode", "g", "Ljava/util/Date;", "dn", "()Ljava/util/Date;", "setJoinedAt", "(Ljava/util/Date;)V", "h", "Z", "fn", "()Z", "setOperatesGroup", "(Z)V", "i", "Zm", "setAssigned", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PartyGroupMember extends AbstractC1490c0 implements T2 {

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

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("operatesGroup")
    private boolean operatesGroup;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("assigned")
    private boolean assigned;

    /* JADX WARN: Multi-variable type inference failed */
    public PartyGroupMember() {
        this(null, null, null, null, null, null, null, false, false, 511, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void B1(String str) {
        this.userUuid = str;
    }

    /* JADX INFO: renamed from: Ch, reason: from getter */
    public boolean getOperatesGroup() {
        return this.operatesGroup;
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

    public void Ph(boolean z) {
        this.operatesGroup = z;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public String getFirstName() {
        return this.firstName;
    }

    public void Y(String str) {
        this.firstName = str;
    }

    public boolean Zm() {
        return getAssigned();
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

    /* JADX INFO: renamed from: d5, reason: from getter */
    public boolean getAssigned() {
        return this.assigned;
    }

    public Date dn() {
        return getJoinedAt();
    }

    public String en() {
        return getLastName();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartyGroupMember)) {
            return false;
        }
        PartyGroupMember partyGroupMember = (PartyGroupMember) other;
        return t.a(hn(), partyGroupMember.hn()) && t.a(en(), partyGroupMember.en()) && t.a(cn(), partyGroupMember.cn()) && t.a(gn(), partyGroupMember.gn()) && t.a(an(), partyGroupMember.an()) && t.a(bn(), partyGroupMember.bn()) && t.a(dn(), partyGroupMember.dn()) && fn() == partyGroupMember.fn() && Zm() == partyGroupMember.Zm();
    }

    public boolean fn() {
        return getOperatesGroup();
    }

    public String gn() {
        return getPronunciationName();
    }

    public int hashCode() {
        return (((((((((((((((hn().hashCode() * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (bn() != null ? bn().hashCode() : 0)) * 31) + dn().hashCode()) * 31) + Boolean.hashCode(fn())) * 31) + Boolean.hashCode(Zm());
    }

    public String hn() {
        return getUserUuid();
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
        return "PartyGroupMember(userUuid=" + hn() + ", lastName=" + en() + ", firstName=" + cn() + ", pronunciationName=" + gn() + ", avatarImage=" + an() + ", countryCode=" + bn() + ", joinedAt=" + dn() + ", operatesGroup=" + fn() + ", assigned=" + Zm() + ")";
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

    public void xm(boolean z) {
        this.assigned = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PartyGroupMember(String str, String str2, String str3, String str4, String str5, String str6, Date date, boolean z, boolean z2, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? new Date() : date, (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PartyGroupMember(String str, String str2, String str3, String str4, String str5, String str6, Date date, boolean z, boolean z2) {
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
        Ph(z);
        xm(z2);
    }
}
