package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.O2;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: OnlineCheckinAssignedMember.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b$\b\u0096\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010\u001cR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0019\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010\u001cR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010\u0010\"\u0004\b.\u0010\u001cR\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0019\u001a\u0004\b6\u0010\u0010\"\u0004\b7\u0010\u001c¨\u00068"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinAssignedMember;", "Lio/realm/c0;", "", "userUuid", "", "memberFixed", "lastName", "firstName", "pronunciationName", "avatarImage", "Ljava/util/Date;", "assignedAt", "countryCode", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Mn", "setUserUuid", "(Ljava/lang/String;)V", "b", "Z", "Kn", "()Z", "setMemberFixed", "(Z)V", "c", "Jn", "setLastName", "d", "In", "setFirstName", "e", "Ln", "setPronunciationName", "f", "Gn", "setAvatarImage", "g", "Ljava/util/Date;", "Fn", "()Ljava/util/Date;", "setAssignedAt", "(Ljava/util/Date;)V", "h", "Hn", "setCountryCode", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class OnlineCheckinAssignedMember extends AbstractC3465c0 implements O2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("userUuid")
    private String userUuid;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("memberFixed")
    private boolean memberFixed;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("lastName")
    private String lastName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("firstName")
    private String firstName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("pronunciationName")
    private String pronunciationName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("avatarImage")
    private String avatarImage;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("assignedAt")
    private Date assignedAt;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("countryCode")
    private String countryCode;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinAssignedMember() {
        this(null, false, null, null, null, null, null, null, 255, null);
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

    public Date Fn() {
        return getAssignedAt();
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

    public String Jn() {
        return getLastName();
    }

    public void K7(Date date) {
        this.assignedAt = date;
    }

    public boolean Kn() {
        return getMemberFixed();
    }

    public String Ln() {
        return getPronunciationName();
    }

    /* JADX INFO: renamed from: M1, reason: from getter */
    public String getUserUuid() {
        return this.userUuid;
    }

    public String Mn() {
        return getUserUuid();
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public String getFirstName() {
        return this.firstName;
    }

    public void Y(String str) {
        this.firstName = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinAssignedMember)) {
            return false;
        }
        OnlineCheckinAssignedMember onlineCheckinAssignedMember = (OnlineCheckinAssignedMember) other;
        return C4448t.a(Mn(), onlineCheckinAssignedMember.Mn()) && Kn() == onlineCheckinAssignedMember.Kn() && C4448t.a(Jn(), onlineCheckinAssignedMember.Jn()) && C4448t.a(In(), onlineCheckinAssignedMember.In()) && C4448t.a(Ln(), onlineCheckinAssignedMember.Ln()) && C4448t.a(Gn(), onlineCheckinAssignedMember.Gn()) && C4448t.a(Fn(), onlineCheckinAssignedMember.Fn()) && C4448t.a(Hn(), onlineCheckinAssignedMember.Hn());
    }

    public int hashCode() {
        return (((((((((((((Mn().hashCode() * 31) + Boolean.hashCode(Kn())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + Fn().hashCode()) * 31) + (Hn() != null ? Hn().hashCode() : 0);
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

    public void tf(boolean z10) {
        this.memberFixed = z10;
    }

    public String toString() {
        return "OnlineCheckinAssignedMember(userUuid=" + Mn() + ", memberFixed=" + Kn() + ", lastName=" + Jn() + ", firstName=" + In() + ", pronunciationName=" + Ln() + ", avatarImage=" + Gn() + ", assignedAt=" + Fn() + ", countryCode=" + Hn() + ")";
    }

    public void u1(String str) {
        this.pronunciationName = str;
    }

    /* JADX INFO: renamed from: wa, reason: from getter */
    public boolean getMemberFixed() {
        return this.memberFixed;
    }

    /* JADX INFO: renamed from: y1, reason: from getter */
    public String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: yh, reason: from getter */
    public Date getAssignedAt() {
        return this.assignedAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ OnlineCheckinAssignedMember(String str, boolean z10, String str2, String str3, String str4, String str5, Date date, String str6, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? new Date() : date, (i10 & 128) != 0 ? null : str6);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinAssignedMember(String userUuid, boolean z10, String str, String str2, String str3, String str4, Date assignedAt, String str5) {
        C4448t.f(userUuid, "userUuid");
        C4448t.f(assignedAt, "assignedAt");
        if (this instanceof o) {
            ((o) this).jj();
        }
        C1(userUuid);
        tf(z10);
        j0(str);
        Y(str2);
        u1(str3);
        t1(str4);
        K7(assignedAt);
        E1(str5);
    }
}
