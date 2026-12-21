package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.X2;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PartyGroupMember.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b'\b\u0096\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u001dR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001a\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010\u001dR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001a\u001a\u0004\b+\u0010\u0011\"\u0004\b,\u0010\u001dR\"\u0010\n\u001a\u00020\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\f\u001a\u00020\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\r\u001a\u00020\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u00104\u001a\u0004\b:\u00106\"\u0004\b;\u00108¨\u0006<"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroupMember;", "Lio/realm/c0;", "", "userUuid", "lastName", "firstName", "pronunciationName", "avatarImage", "countryCode", "Ljava/util/Date;", "joinedAt", "", "operatesGroup", "assigned", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Nn", "setUserUuid", "(Ljava/lang/String;)V", "b", "Kn", "setLastName", "c", "In", "setFirstName", "d", "Mn", "setPronunciationName", "e", "Gn", "setAvatarImage", "f", "Hn", "setCountryCode", "g", "Ljava/util/Date;", "Jn", "()Ljava/util/Date;", "setJoinedAt", "(Ljava/util/Date;)V", "h", "Z", "Ln", "()Z", "setOperatesGroup", "(Z)V", "i", "Fn", "setAssigned", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PartyGroupMember extends AbstractC3465c0 implements X2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("userUuid")
    private String userUuid;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("lastName")
    private String lastName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("firstName")
    private String firstName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("pronunciationName")
    private String pronunciationName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("avatarImage")
    private String avatarImage;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("countryCode")
    private String countryCode;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("joinedAt")
    private Date joinedAt;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("operatesGroup")
    private boolean operatesGroup;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("assigned")
    private boolean assigned;

    /* JADX WARN: Multi-variable type inference failed */
    public PartyGroupMember() {
        this(null, null, null, null, null, null, null, false, false, 511, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void C1(String str) {
        this.userUuid = str;
    }

    public void E1(String str) {
        this.countryCode = str;
    }

    public boolean Fn() {
        return getAssigned();
    }

    /* JADX INFO: renamed from: G1, reason: from getter */
    public String getPronunciationName() {
        return this.pronunciationName;
    }

    public String Gn() {
        return getAvatarImage();
    }

    public String Hn() {
        return getCountryCode();
    }

    public String In() {
        return getFirstName();
    }

    public Date Jn() {
        return getJoinedAt();
    }

    public String Kn() {
        return getLastName();
    }

    public boolean Ln() {
        return getOperatesGroup();
    }

    /* JADX INFO: renamed from: M1, reason: from getter */
    public String getUserUuid() {
        return this.userUuid;
    }

    public String Mn() {
        return getPronunciationName();
    }

    public String Nn() {
        return getUserUuid();
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public String getFirstName() {
        return this.firstName;
    }

    public void Y(String str) {
        this.firstName = str;
    }

    /* JADX INFO: renamed from: Yh, reason: from getter */
    public boolean getOperatesGroup() {
        return this.operatesGroup;
    }

    public void bn(boolean z10) {
        this.assigned = z10;
    }

    /* JADX INFO: renamed from: d5, reason: from getter */
    public boolean getAssigned() {
        return this.assigned;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartyGroupMember)) {
            return false;
        }
        PartyGroupMember partyGroupMember = (PartyGroupMember) other;
        return C4448t.a(Nn(), partyGroupMember.Nn()) && C4448t.a(Kn(), partyGroupMember.Kn()) && C4448t.a(In(), partyGroupMember.In()) && C4448t.a(Mn(), partyGroupMember.Mn()) && C4448t.a(Gn(), partyGroupMember.Gn()) && C4448t.a(Hn(), partyGroupMember.Hn()) && C4448t.a(Jn(), partyGroupMember.Jn()) && Ln() == partyGroupMember.Ln() && Fn() == partyGroupMember.Fn();
    }

    public int hashCode() {
        return (((((((((((((((Nn().hashCode() * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Hn() != null ? Hn().hashCode() : 0)) * 31) + Jn().hashCode()) * 31) + Boolean.hashCode(Ln())) * 31) + Boolean.hashCode(Fn());
    }

    public void j0(String str) {
        this.lastName = str;
    }

    public void li(boolean z10) {
        this.operatesGroup = z10;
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
        return "PartyGroupMember(userUuid=" + Nn() + ", lastName=" + Kn() + ", firstName=" + In() + ", pronunciationName=" + Mn() + ", avatarImage=" + Gn() + ", countryCode=" + Hn() + ", joinedAt=" + Jn() + ", operatesGroup=" + Ln() + ", assigned=" + Fn() + ")";
    }

    public void u1(String str) {
        this.pronunciationName = str;
    }

    public void w5(Date date) {
        this.joinedAt = date;
    }

    /* JADX INFO: renamed from: y1, reason: from getter */
    public String getCountryCode() {
        return this.countryCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PartyGroupMember(String str, String str2, String str3, String str4, String str5, String str6, Date date, boolean z10, boolean z11, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? new Date() : date, (i10 & 128) != 0 ? false : z10, (i10 & 256) != 0 ? false : z11);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PartyGroupMember(String userUuid, String str, String str2, String str3, String str4, String str5, Date joinedAt, boolean z10, boolean z11) {
        C4448t.f(userUuid, "userUuid");
        C4448t.f(joinedAt, "joinedAt");
        if (this instanceof o) {
            ((o) this).jj();
        }
        C1(userUuid);
        j0(str);
        Y(str2);
        u1(str3);
        t1(str4);
        E1(str5);
        w5(joinedAt);
        li(z10);
        bn(z11);
    }
}
