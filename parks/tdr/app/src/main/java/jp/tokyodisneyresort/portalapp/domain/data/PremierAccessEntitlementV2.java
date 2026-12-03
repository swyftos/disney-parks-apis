package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0725q;
import O7.H0;
import P7.b;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1566l3;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PremierAccessEntitlementV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002Bw\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010\u0012\"\u0004\b'\u0010\u001eR\"\u0010\b\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010\u001eR\"\u0010\t\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001b\u001a\u0004\b,\u0010\u0012\"\u0004\b-\u0010\u001eR$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001b\u001a\u0004\b/\u0010\u0012\"\u0004\b0\u0010\u001eR$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001b\u001a\u0004\b2\u0010\u0012\"\u0004\b3\u0010\u001eR\"\u0010\r\u001a\u00020\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010\u001b\u001a\u0004\b;\u0010\u0012\"\u0004\b<\u0010\u001eR(\u0010C\u001a\u0004\u0018\u00010=2\b\u0010>\u001a\u0004\u0018\u00010=8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR(\u0010I\u001a\u0004\u0018\u00010D2\b\u0010>\u001a\u0004\u0018\u00010D8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006J"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessEntitlementV2;", "Lio/realm/c0;", "LP7/b;", "", "ticketNo", "ticketName", "ticketAgeTypeValue", "ageDivName", "entitlementId", "fastPassUseStatusValue", "nickname", "qrCode", "", "canRedeem", "seatNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "eh", "setTicketNo", "(Ljava/lang/String;)V", "b", "oe", "setTicketName", "c", "cn", "setTicketAgeTypeValue", "d", "Xj", "setAgeDivName", "e", "rl", "setEntitlementId", "f", "an", "setFastPassUseStatusValue", "g", "Gi", "setNickname", "h", "H9", "setQrCode", "i", "Z", "Zm", "()Z", "setCanRedeem", "(Z)V", "j", "bn", "setSeatNumber", "LO7/H0;", "value", "pk", "()LO7/H0;", "setAgeDiv", "(LO7/H0;)V", "ageDiv", "LO7/q;", "P8", "()LO7/q;", "setUseStatus", "(LO7/q;)V", "useStatus", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PremierAccessEntitlementV2 extends AbstractC1490c0 implements b, InterfaceC1566l3 {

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
    @c("seatNumber")
    private String seatNumber;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessEntitlementV2() {
        this(null, null, null, null, null, null, null, null, false, null, 1023, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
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

    public void I1(String str) {
        this.ticketName = str;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void L1(String str) {
        this.ageDivName = str;
    }

    /* JADX INFO: renamed from: M1, reason: from getter */
    public String getAgeDivName() {
        return this.ageDivName;
    }

    public void O1(String str) {
        this.ticketAgeTypeValue = str;
    }

    @Override // P7.b
    /* JADX INFO: renamed from: P8 */
    public EnumC0725q getUseStatus() {
        for (EnumC0725q enumC0725q : EnumC0725q.values()) {
            if (t.a(enumC0725q.getValue(), an())) {
                return enumC0725q;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Q8, reason: from getter */
    public String getSeatNumber() {
        return this.seatNumber;
    }

    public void Q9(String str) {
        this.seatNumber = str;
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

    public boolean Zm() {
        return getCanRedeem();
    }

    public String an() {
        return getFastPassUseStatusValue();
    }

    public String bn() {
        return getSeatNumber();
    }

    public String cn() {
        return getTicketAgeTypeValue();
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

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessEntitlementV2)) {
            return false;
        }
        PremierAccessEntitlementV2 premierAccessEntitlementV2 = (PremierAccessEntitlementV2) other;
        return t.a(getTicketNo(), premierAccessEntitlementV2.getTicketNo()) && t.a(getTicketName(), premierAccessEntitlementV2.getTicketName()) && t.a(cn(), premierAccessEntitlementV2.cn()) && t.a(getAgeDivName(), premierAccessEntitlementV2.getAgeDivName()) && t.a(getEntitlementId(), premierAccessEntitlementV2.getEntitlementId()) && t.a(an(), premierAccessEntitlementV2.an()) && t.a(getNickname(), premierAccessEntitlementV2.getNickname()) && t.a(getQrCode(), premierAccessEntitlementV2.getQrCode()) && Zm() == premierAccessEntitlementV2.Zm() && t.a(bn(), premierAccessEntitlementV2.bn());
    }

    public void f3(String str) {
        this.fastPassUseStatusValue = str;
    }

    /* JADX INFO: renamed from: g2, reason: from getter */
    public String getQrCode() {
        return this.qrCode;
    }

    public int hashCode() {
        return (((((((((((((((((getTicketNo().hashCode() * 31) + (getTicketName() == null ? 0 : getTicketName().hashCode())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (getAgeDivName() == null ? 0 : getAgeDivName().hashCode())) * 31) + getEntitlementId().hashCode()) * 31) + an().hashCode()) * 31) + (getNickname() == null ? 0 : getNickname().hashCode())) * 31) + (getQrCode() == null ? 0 : getQrCode().hashCode())) * 31) + Boolean.hashCode(Zm())) * 31) + (bn() != null ? bn().hashCode() : 0);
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
            if (t.a(h0.getValue(), cn())) {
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
        return "PremierAccessEntitlementV2(ticketNo=" + getTicketNo() + ", ticketName=" + getTicketName() + ", ticketAgeTypeValue=" + cn() + ", ageDivName=" + getAgeDivName() + ", entitlementId=" + getEntitlementId() + ", fastPassUseStatusValue=" + an() + ", nickname=" + getNickname() + ", qrCode=" + getQrCode() + ", canRedeem=" + Zm() + ", seatNumber=" + bn() + ")";
    }

    /* JADX INFO: renamed from: v1, reason: from getter */
    public String getTicketName() {
        return this.ticketName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PremierAccessEntitlementV2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, String str9, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "BOOKED" : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? false : z, (i & 512) != 0 ? null : str9);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessEntitlementV2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, String str9) {
        t.f(str, "ticketNo");
        t.f(str5, "entitlementId");
        t.f(str6, "fastPassUseStatusValue");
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
        Q9(str9);
    }
}
