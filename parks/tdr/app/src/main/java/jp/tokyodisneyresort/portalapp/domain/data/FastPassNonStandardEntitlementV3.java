package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0725q;
import O7.H0;
import P7.b;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1510f2;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: FastPassNonStandardEntitlementV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B¡\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010#R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010#R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010#R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010#R\"\u0010\b\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\u0018\"\u0004\b/\u0010#R\"\u0010\t\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010 \u001a\u0004\b1\u0010\u0018\"\u0004\b2\u0010#R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010 \u001a\u0004\b4\u0010\u0018\"\u0004\b5\u0010#R$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010 \u001a\u0004\b7\u0010\u0018\"\u0004\b8\u0010#R\"\u0010\r\u001a\u00020\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010\u001a\"\u0004\bB\u0010CR$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bD\u0010 \u001a\u0004\bE\u0010\u0018\"\u0004\bF\u0010#R\"\u0010\u0011\u001a\u00020\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010:\u001a\u0004\bH\u0010<\"\u0004\bI\u0010>R$\u0010\u0012\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010\u0014\u001a\u00020\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR(\u0010\\\u001a\u0004\u0018\u00010V2\b\u0010W\u001a\u0004\u0018\u00010V8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R(\u0010b\u001a\u0004\u0018\u00010]2\b\u0010W\u001a\u0004\u0018\u00010]8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010a¨\u0006c"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardEntitlementV3;", "Lio/realm/c0;", "LP7/b;", "", "ticketNo", "ticketName", "ticketAgeTypeValue", "ageDivName", "entitlementId", "fastPassUseStatusValue", "nickname", "qrCode", "", "canRedeem", "", "usesRemaining", "originalFacilityCode", "owner", "assigned", "Ljava/util/Date;", "issueDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;ZLjava/lang/Boolean;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "eh", "setTicketNo", "(Ljava/lang/String;)V", "b", "oe", "setTicketName", "c", "en", "setTicketAgeTypeValue", "d", "Xj", "setAgeDivName", "e", "rl", "setEntitlementId", "f", "bn", "setFastPassUseStatusValue", "g", "Gi", "setNickname", "h", "H9", "setQrCode", "i", "Z", "an", "()Z", "setCanRedeem", "(Z)V", "j", "I", "fn", "setUsesRemaining", "(I)V", "k", "dn", "setOriginalFacilityCode", "l", "getOwner", "setOwner", "m", "Ljava/lang/Boolean;", "Zm", "()Ljava/lang/Boolean;", "gn", "(Ljava/lang/Boolean;)V", "n", "Ljava/util/Date;", "cn", "()Ljava/util/Date;", "setIssueDate", "(Ljava/util/Date;)V", "LO7/H0;", "value", "pk", "()LO7/H0;", "setAgeDiv", "(LO7/H0;)V", "ageDiv", "LO7/q;", "P8", "()LO7/q;", "setUseStatus", "(LO7/q;)V", "useStatus", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FastPassNonStandardEntitlementV3 extends AbstractC1490c0 implements b, InterfaceC1510f2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("ticketName")
    private String ticketName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("ageDiv")
    private String ticketAgeTypeValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("ageDivName")
    private String ageDivName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("entitlementId")
    private String entitlementId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("useStatus")
    private String fastPassUseStatusValue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("nickname")
    private String nickname;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("qrCode")
    private String qrCode;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("canRedeem")
    private boolean canRedeem;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("usesRemaining")
    private int usesRemaining;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @c("originalFacilityCode")
    private String originalFacilityCode;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @c("owner")
    private boolean owner;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @c("assigned")
    private Boolean assigned;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @c("issueDate")
    private Date issueDate;

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardEntitlementV3() {
        this(null, null, null, null, null, null, null, null, false, 0, null, false, null, null, 16383, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void E6(String str) {
        this.originalFacilityCode = str;
    }

    @Override // P7.b
    /* JADX INFO: renamed from: Gi */
    public String getNickname() {
        return getNickname();
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    @Override // P7.b
    /* JADX INFO: renamed from: H9 */
    public String getQrCode() {
        return getQrCode();
    }

    /* JADX INFO: renamed from: Hj, reason: from getter */
    public int getUsesRemaining() {
        return this.usesRemaining;
    }

    public void I(boolean z) {
        this.owner = z;
    }

    public void I1(String str) {
        this.ticketName = str;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    public void L1(String str) {
        this.ageDivName = str;
    }

    /* JADX INFO: renamed from: M1, reason: from getter */
    public String getAgeDivName() {
        return this.ageDivName;
    }

    public void Ng(Date date) {
        this.issueDate = date;
    }

    public void O1(String str) {
        this.ticketAgeTypeValue = str;
    }

    /* JADX INFO: renamed from: O5, reason: from getter */
    public String getOriginalFacilityCode() {
        return this.originalFacilityCode;
    }

    @Override // P7.b
    /* JADX INFO: renamed from: P8 */
    public EnumC0725q getUseStatus() {
        for (EnumC0725q enumC0725q : EnumC0725q.values()) {
            if (t.a(enumC0725q.getValue(), bn())) {
                return enumC0725q;
            }
        }
        return null;
    }

    public void S1(String str) {
        this.nickname = str;
    }

    public void V1(String str) {
        this.entitlementId = str;
    }

    /* JADX INFO: renamed from: W5, reason: from getter */
    public boolean getCanRedeem() {
        return this.canRedeem;
    }

    @Override // P7.b
    /* JADX INFO: renamed from: Xj */
    public String getAgeDivName() {
        return getAgeDivName();
    }

    public void Y1(String str) {
        this.qrCode = str;
    }

    public Boolean Zm() {
        return getAssigned();
    }

    public boolean an() {
        return getCanRedeem();
    }

    public String bn() {
        return getFastPassUseStatusValue();
    }

    public Date cn() {
        return getIssueDate();
    }

    /* JADX INFO: renamed from: d5, reason: from getter */
    public Boolean getAssigned() {
        return this.assigned;
    }

    public String dn() {
        return getOriginalFacilityCode();
    }

    /* JADX INFO: renamed from: e2, reason: from getter */
    public String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: e3, reason: from getter */
    public String getFastPassUseStatusValue() {
        return this.fastPassUseStatusValue;
    }

    @Override // P7.b
    /* JADX INFO: renamed from: eh */
    public String getTicketNo() {
        return getTicketNo();
    }

    public void ek(int i) {
        this.usesRemaining = i;
    }

    public String en() {
        return getTicketAgeTypeValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassNonStandardEntitlementV3)) {
            return false;
        }
        FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = (FastPassNonStandardEntitlementV3) other;
        return t.a(getTicketNo(), fastPassNonStandardEntitlementV3.getTicketNo()) && t.a(getTicketName(), fastPassNonStandardEntitlementV3.getTicketName()) && t.a(en(), fastPassNonStandardEntitlementV3.en()) && t.a(getAgeDivName(), fastPassNonStandardEntitlementV3.getAgeDivName()) && t.a(getEntitlementId(), fastPassNonStandardEntitlementV3.getEntitlementId()) && t.a(bn(), fastPassNonStandardEntitlementV3.bn()) && t.a(getNickname(), fastPassNonStandardEntitlementV3.getNickname()) && t.a(getQrCode(), fastPassNonStandardEntitlementV3.getQrCode()) && an() == fastPassNonStandardEntitlementV3.an() && fn() == fastPassNonStandardEntitlementV3.fn() && t.a(dn(), fastPassNonStandardEntitlementV3.dn()) && getOwner() == fastPassNonStandardEntitlementV3.getOwner() && t.a(Zm(), fastPassNonStandardEntitlementV3.Zm()) && t.a(cn(), fastPassNonStandardEntitlementV3.cn());
    }

    public void f3(String str) {
        this.fastPassUseStatusValue = str;
    }

    public int fn() {
        return getUsesRemaining();
    }

    /* JADX INFO: renamed from: g2, reason: from getter */
    public String getQrCode() {
        return this.qrCode;
    }

    public boolean getOwner() {
        return getOwner();
    }

    public void gn(Boolean bool) {
        wa(bool);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((getTicketNo().hashCode() * 31) + (getTicketName() == null ? 0 : getTicketName().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (getAgeDivName() == null ? 0 : getAgeDivName().hashCode())) * 31) + getEntitlementId().hashCode()) * 31) + bn().hashCode()) * 31) + (getNickname() == null ? 0 : getNickname().hashCode())) * 31) + (getQrCode() == null ? 0 : getQrCode().hashCode())) * 31) + Boolean.hashCode(an())) * 31) + Integer.hashCode(fn())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + Boolean.hashCode(getOwner())) * 31) + (Zm() != null ? Zm().hashCode() : 0)) * 31) + cn().hashCode();
    }

    /* JADX INFO: renamed from: ia, reason: from getter */
    public Date getIssueDate() {
        return this.issueDate;
    }

    /* JADX INFO: renamed from: l2, reason: from getter */
    public String getTicketAgeTypeValue() {
        return this.ticketAgeTypeValue;
    }

    /* JADX INFO: renamed from: m2, reason: from getter */
    public String getEntitlementId() {
        return this.entitlementId;
    }

    public void o4(boolean z) {
        this.canRedeem = z;
    }

    @Override // P7.b
    /* JADX INFO: renamed from: oe */
    public String getTicketName() {
        return getTicketName();
    }

    @Override // P7.b
    /* JADX INFO: renamed from: pk */
    public H0 getAgeDiv() {
        for (H0 h0 : H0.values()) {
            if (t.a(h0.getValue(), en())) {
                return h0;
            }
        }
        return null;
    }

    @Override // P7.b
    /* JADX INFO: renamed from: rl */
    public String getEntitlementId() {
        return getEntitlementId();
    }

    public String toString() {
        return "FastPassNonStandardEntitlementV3(ticketNo=" + getTicketNo() + ", ticketName=" + getTicketName() + ", ticketAgeTypeValue=" + en() + ", ageDivName=" + getAgeDivName() + ", entitlementId=" + getEntitlementId() + ", fastPassUseStatusValue=" + bn() + ", nickname=" + getNickname() + ", qrCode=" + getQrCode() + ", canRedeem=" + an() + ", usesRemaining=" + fn() + ", originalFacilityCode=" + dn() + ", owner=" + getOwner() + ", assigned=" + Zm() + ", issueDate=" + cn() + ")";
    }

    /* JADX INFO: renamed from: v1, reason: from getter */
    public String getTicketName() {
        return this.ticketName;
    }

    public void wa(Boolean bool) {
        this.assigned = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FastPassNonStandardEntitlementV3(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, int i, String str9, boolean z2, Boolean bool, Date date, int i2, k kVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) == 0 ? str5 : "", (i2 & 32) != 0 ? "BOOKED" : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? null : str8, (i2 & 256) != 0 ? false : z, (i2 & 512) != 0 ? 0 : i, (i2 & 1024) != 0 ? null : str9, (i2 & 2048) == 0 ? z2 : false, (i2 & 4096) == 0 ? bool : null, (i2 & 8192) != 0 ? new Date() : date);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardEntitlementV3(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, int i, String str9, boolean z2, Boolean bool, Date date) {
        t.f(str, "ticketNo");
        t.f(str5, "entitlementId");
        t.f(str6, "fastPassUseStatusValue");
        t.f(date, "issueDate");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        H(str);
        I1(str2);
        O1(str3);
        L1(str4);
        V1(str5);
        f3(str6);
        S1(str7);
        Y1(str8);
        o4(z);
        ek(i);
        E6(str9);
        I(z2);
        wa(bool);
        Ng(date);
    }
}
