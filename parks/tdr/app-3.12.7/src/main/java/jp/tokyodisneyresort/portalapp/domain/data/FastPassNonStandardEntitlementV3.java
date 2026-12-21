package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1457q;
import L7.H0;
import M7.b;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3491g2;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: FastPassNonStandardEntitlementV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B¡\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010#R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010#R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010#R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010#R\"\u0010\b\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\u0018\"\u0004\b/\u0010#R\"\u0010\t\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010 \u001a\u0004\b1\u0010\u0018\"\u0004\b2\u0010#R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010 \u001a\u0004\b4\u0010\u0018\"\u0004\b5\u0010#R$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010 \u001a\u0004\b7\u0010\u0018\"\u0004\b8\u0010#R\"\u0010\r\u001a\u00020\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010\u001a\"\u0004\bB\u0010CR$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bD\u0010 \u001a\u0004\bE\u0010\u0018\"\u0004\bF\u0010#R\"\u0010\u0011\u001a\u00020\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010:\u001a\u0004\bH\u0010<\"\u0004\bI\u0010>R$\u0010\u0012\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010\u0014\u001a\u00020\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR(\u0010\\\u001a\u0004\u0018\u00010V2\b\u0010W\u001a\u0004\u0018\u00010V8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R(\u0010b\u001a\u0004\u0018\u00010]2\b\u0010W\u001a\u0004\u0018\u00010]8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010a¨\u0006c"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardEntitlementV3;", "Lio/realm/c0;", "LM7/b;", "", "ticketNo", "ticketName", "ticketAgeTypeValue", "ageDivName", "entitlementId", "fastPassUseStatusValue", "nickname", "qrCode", "", "canRedeem", "", "usesRemaining", "originalFacilityCode", "owner", "assigned", "Ljava/util/Date;", "issueDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;ZLjava/lang/Boolean;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "zh", "setTicketNo", "(Ljava/lang/String;)V", "b", "De", "setTicketName", "c", "Kn", "setTicketAgeTypeValue", "d", "xk", "setAgeDivName", "e", "Ul", "setEntitlementId", "f", "Hn", "setFastPassUseStatusValue", "g", "ej", "setNickname", "h", "O9", "setQrCode", "i", "Z", "Gn", "()Z", "setCanRedeem", "(Z)V", "j", "I", "Ln", "setUsesRemaining", "(I)V", "k", "Jn", "setOriginalFacilityCode", "l", "getOwner", "setOwner", "m", "Ljava/lang/Boolean;", "Fn", "()Ljava/lang/Boolean;", "Mn", "(Ljava/lang/Boolean;)V", "n", "Ljava/util/Date;", "In", "()Ljava/util/Date;", "setIssueDate", "(Ljava/util/Date;)V", "LL7/H0;", "value", "Pk", "()LL7/H0;", "setAgeDiv", "(LL7/H0;)V", "ageDiv", "LL7/q;", "T8", "()LL7/q;", "setUseStatus", "(LL7/q;)V", "useStatus", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FastPassNonStandardEntitlementV3 extends AbstractC3465c0 implements b, InterfaceC3491g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("ticketName")
    private String ticketName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("ageDiv")
    private String ticketAgeTypeValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("ageDivName")
    private String ageDivName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("entitlementId")
    private String entitlementId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("useStatus")
    private String fastPassUseStatusValue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("nickname")
    private String nickname;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("qrCode")
    private String qrCode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("canRedeem")
    private boolean canRedeem;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("usesRemaining")
    private int usesRemaining;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @c("originalFacilityCode")
    private String originalFacilityCode;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @c("owner")
    private boolean owner;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @c("assigned")
    private Boolean assigned;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @c("issueDate")
    private Date issueDate;

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardEntitlementV3() {
        this(null, null, null, null, null, null, null, null, false, 0, null, false, null, null, 16383, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    @Override // M7.b
    /* JADX INFO: renamed from: De */
    public String getTicketName() {
        return getTicketName();
    }

    public void E6(String str) {
        this.originalFacilityCode = str;
    }

    public void Ek(int i10) {
        this.usesRemaining = i10;
    }

    public void Fa(Boolean bool) {
        this.assigned = bool;
    }

    public Boolean Fn() {
        return getAssigned();
    }

    public boolean Gn() {
        return getCanRedeem();
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    public String Hn() {
        return getFastPassUseStatusValue();
    }

    public void I(boolean z10) {
        this.owner = z10;
    }

    public Date In() {
        return getIssueDate();
    }

    public String Jn() {
        return getOriginalFacilityCode();
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void K1(String str) {
        this.ticketName = str;
    }

    public String Kn() {
        return getTicketAgeTypeValue();
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    public int Ln() {
        return getUsesRemaining();
    }

    public void Mn(Boolean bool) {
        Fa(bool);
    }

    public void N1(String str) {
        this.ageDivName = str;
    }

    /* JADX INFO: renamed from: O1, reason: from getter */
    public String getAgeDivName() {
        return this.ageDivName;
    }

    /* JADX INFO: renamed from: O5, reason: from getter */
    public String getOriginalFacilityCode() {
        return this.originalFacilityCode;
    }

    @Override // M7.b
    /* JADX INFO: renamed from: O9 */
    public String getQrCode() {
        return getQrCode();
    }

    @Override // M7.b
    /* JADX INFO: renamed from: Pk */
    public H0 getAgeDiv() {
        for (H0 h10 : H0.values()) {
            if (C4448t.a(h10.getValue(), Kn())) {
                return h10;
            }
        }
        return null;
    }

    public void Q1(String str) {
        this.ticketAgeTypeValue = str;
    }

    @Override // M7.b
    /* JADX INFO: renamed from: T8 */
    public EnumC1457q getUseStatus() {
        for (EnumC1457q enumC1457q : EnumC1457q.values()) {
            if (C4448t.a(enumC1457q.getValue(), Hn())) {
                return enumC1457q;
            }
        }
        return null;
    }

    public void U1(String str) {
        this.nickname = str;
    }

    @Override // M7.b
    /* JADX INFO: renamed from: Ul */
    public String getEntitlementId() {
        return getEntitlementId();
    }

    /* JADX INFO: renamed from: W5, reason: from getter */
    public boolean getCanRedeem() {
        return this.canRedeem;
    }

    public void X1(String str) {
        this.entitlementId = str;
    }

    public void Z1(String str) {
        this.qrCode = str;
    }

    /* JADX INFO: renamed from: d5, reason: from getter */
    public Boolean getAssigned() {
        return this.assigned;
    }

    /* JADX INFO: renamed from: e3, reason: from getter */
    public String getFastPassUseStatusValue() {
        return this.fastPassUseStatusValue;
    }

    @Override // M7.b
    /* JADX INFO: renamed from: ej */
    public String getNickname() {
        return getNickname();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassNonStandardEntitlementV3)) {
            return false;
        }
        FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = (FastPassNonStandardEntitlementV3) other;
        return C4448t.a(getTicketNo(), fastPassNonStandardEntitlementV3.getTicketNo()) && C4448t.a(getTicketName(), fastPassNonStandardEntitlementV3.getTicketName()) && C4448t.a(Kn(), fastPassNonStandardEntitlementV3.Kn()) && C4448t.a(getAgeDivName(), fastPassNonStandardEntitlementV3.getAgeDivName()) && C4448t.a(getEntitlementId(), fastPassNonStandardEntitlementV3.getEntitlementId()) && C4448t.a(Hn(), fastPassNonStandardEntitlementV3.Hn()) && C4448t.a(getNickname(), fastPassNonStandardEntitlementV3.getNickname()) && C4448t.a(getQrCode(), fastPassNonStandardEntitlementV3.getQrCode()) && Gn() == fastPassNonStandardEntitlementV3.Gn() && Ln() == fastPassNonStandardEntitlementV3.Ln() && C4448t.a(Jn(), fastPassNonStandardEntitlementV3.Jn()) && getOwner() == fastPassNonStandardEntitlementV3.getOwner() && C4448t.a(Fn(), fastPassNonStandardEntitlementV3.Fn()) && C4448t.a(In(), fastPassNonStandardEntitlementV3.In());
    }

    /* JADX INFO: renamed from: f2, reason: from getter */
    public String getNickname() {
        return this.nickname;
    }

    public void f3(String str) {
        this.fastPassUseStatusValue = str;
    }

    public boolean getOwner() {
        return getOwner();
    }

    public void gh(Date date) {
        this.issueDate = date;
    }

    /* JADX INFO: renamed from: h2, reason: from getter */
    public String getQrCode() {
        return this.qrCode;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((getTicketNo().hashCode() * 31) + (getTicketName() == null ? 0 : getTicketName().hashCode())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (getAgeDivName() == null ? 0 : getAgeDivName().hashCode())) * 31) + getEntitlementId().hashCode()) * 31) + Hn().hashCode()) * 31) + (getNickname() == null ? 0 : getNickname().hashCode())) * 31) + (getQrCode() == null ? 0 : getQrCode().hashCode())) * 31) + Boolean.hashCode(Gn())) * 31) + Integer.hashCode(Ln())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + Boolean.hashCode(getOwner())) * 31) + (Fn() != null ? Fn().hashCode() : 0)) * 31) + In().hashCode();
    }

    /* JADX INFO: renamed from: hk, reason: from getter */
    public int getUsesRemaining() {
        return this.usesRemaining;
    }

    /* JADX INFO: renamed from: l2, reason: from getter */
    public String getTicketAgeTypeValue() {
        return this.ticketAgeTypeValue;
    }

    /* JADX INFO: renamed from: m2, reason: from getter */
    public String getEntitlementId() {
        return this.entitlementId;
    }

    public void o4(boolean z10) {
        this.canRedeem = z10;
    }

    /* JADX INFO: renamed from: pa, reason: from getter */
    public Date getIssueDate() {
        return this.issueDate;
    }

    public String toString() {
        return "FastPassNonStandardEntitlementV3(ticketNo=" + getTicketNo() + ", ticketName=" + getTicketName() + ", ticketAgeTypeValue=" + Kn() + ", ageDivName=" + getAgeDivName() + ", entitlementId=" + getEntitlementId() + ", fastPassUseStatusValue=" + Hn() + ", nickname=" + getNickname() + ", qrCode=" + getQrCode() + ", canRedeem=" + Gn() + ", usesRemaining=" + Ln() + ", originalFacilityCode=" + Jn() + ", owner=" + getOwner() + ", assigned=" + Fn() + ", issueDate=" + In() + ")";
    }

    /* JADX INFO: renamed from: v1, reason: from getter */
    public String getTicketName() {
        return this.ticketName;
    }

    @Override // M7.b
    /* JADX INFO: renamed from: xk */
    public String getAgeDivName() {
        return getAgeDivName();
    }

    @Override // M7.b
    /* JADX INFO: renamed from: zh */
    public String getTicketNo() {
        return getTicketNo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FastPassNonStandardEntitlementV3(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z10, int i10, String str9, boolean z11, Boolean bool, Date date, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) == 0 ? str5 : "", (i11 & 32) != 0 ? "BOOKED" : str6, (i11 & 64) != 0 ? null : str7, (i11 & 128) != 0 ? null : str8, (i11 & 256) != 0 ? false : z10, (i11 & 512) != 0 ? 0 : i10, (i11 & 1024) != 0 ? null : str9, (i11 & 2048) == 0 ? z11 : false, (i11 & 4096) == 0 ? bool : null, (i11 & 8192) != 0 ? new Date() : date);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardEntitlementV3(String ticketNo, String str, String str2, String str3, String entitlementId, String fastPassUseStatusValue, String str4, String str5, boolean z10, int i10, String str6, boolean z11, Boolean bool, Date issueDate) {
        C4448t.f(ticketNo, "ticketNo");
        C4448t.f(entitlementId, "entitlementId");
        C4448t.f(fastPassUseStatusValue, "fastPassUseStatusValue");
        C4448t.f(issueDate, "issueDate");
        if (this instanceof o) {
            ((o) this).jj();
        }
        H(ticketNo);
        K1(str);
        Q1(str2);
        N1(str3);
        X1(entitlementId);
        f3(fastPassUseStatusValue);
        U1(str4);
        Z1(str5);
        o4(z10);
        Ek(i10);
        E6(str6);
        I(z11);
        Fa(bool);
        gh(issueDate);
    }
}
