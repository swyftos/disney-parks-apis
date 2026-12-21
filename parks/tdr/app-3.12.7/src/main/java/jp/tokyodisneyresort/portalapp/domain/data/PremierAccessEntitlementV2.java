package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1457q;
import L7.H0;
import M7.b;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3565p3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PremierAccessEntitlementV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002Bw\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010\u0012\"\u0004\b'\u0010\u001eR\"\u0010\b\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010\u001eR\"\u0010\t\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001b\u001a\u0004\b,\u0010\u0012\"\u0004\b-\u0010\u001eR$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001b\u001a\u0004\b/\u0010\u0012\"\u0004\b0\u0010\u001eR$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001b\u001a\u0004\b2\u0010\u0012\"\u0004\b3\u0010\u001eR\"\u0010\r\u001a\u00020\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010\u001b\u001a\u0004\b;\u0010\u0012\"\u0004\b<\u0010\u001eR(\u0010C\u001a\u0004\u0018\u00010=2\b\u0010>\u001a\u0004\u0018\u00010=8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR(\u0010I\u001a\u0004\u0018\u00010D2\b\u0010>\u001a\u0004\u0018\u00010D8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006J"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessEntitlementV2;", "Lio/realm/c0;", "LM7/b;", "", "ticketNo", "ticketName", "ticketAgeTypeValue", "ageDivName", "entitlementId", "fastPassUseStatusValue", "nickname", "qrCode", "", "canRedeem", "seatNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "zh", "setTicketNo", "(Ljava/lang/String;)V", "b", "De", "setTicketName", "c", "In", "setTicketAgeTypeValue", "d", "xk", "setAgeDivName", "e", "Ul", "setEntitlementId", "f", "Gn", "setFastPassUseStatusValue", "g", "ej", "setNickname", "h", "O9", "setQrCode", "i", "Z", "Fn", "()Z", "setCanRedeem", "(Z)V", "j", "Hn", "setSeatNumber", "LL7/H0;", "value", "Pk", "()LL7/H0;", "setAgeDiv", "(LL7/H0;)V", "ageDiv", "LL7/q;", "T8", "()LL7/q;", "setUseStatus", "(LL7/q;)V", "useStatus", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PremierAccessEntitlementV2 extends AbstractC3465c0 implements b, InterfaceC3565p3 {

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
    @c("seatNumber")
    private String seatNumber;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessEntitlementV2() {
        this(null, null, null, null, null, null, null, null, false, null, 1023, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    @Override // M7.b
    /* JADX INFO: renamed from: De */
    public String getTicketName() {
        return getTicketName();
    }

    public boolean Fn() {
        return getCanRedeem();
    }

    public String Gn() {
        return getFastPassUseStatusValue();
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    public String Hn() {
        return getSeatNumber();
    }

    public String In() {
        return getTicketAgeTypeValue();
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void K1(String str) {
        this.ticketName = str;
    }

    public void N1(String str) {
        this.ageDivName = str;
    }

    /* JADX INFO: renamed from: O1, reason: from getter */
    public String getAgeDivName() {
        return this.ageDivName;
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
            if (C4448t.a(h10.getValue(), In())) {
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
            if (C4448t.a(enumC1457q.getValue(), Gn())) {
                return enumC1457q;
            }
        }
        return null;
    }

    public void U1(String str) {
        this.nickname = str;
    }

    /* JADX INFO: renamed from: U8, reason: from getter */
    public String getSeatNumber() {
        return this.seatNumber;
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

    public void X9(String str) {
        this.seatNumber = str;
    }

    public void Z1(String str) {
        this.qrCode = str;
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
        if (!(other instanceof PremierAccessEntitlementV2)) {
            return false;
        }
        PremierAccessEntitlementV2 premierAccessEntitlementV2 = (PremierAccessEntitlementV2) other;
        return C4448t.a(getTicketNo(), premierAccessEntitlementV2.getTicketNo()) && C4448t.a(getTicketName(), premierAccessEntitlementV2.getTicketName()) && C4448t.a(In(), premierAccessEntitlementV2.In()) && C4448t.a(getAgeDivName(), premierAccessEntitlementV2.getAgeDivName()) && C4448t.a(getEntitlementId(), premierAccessEntitlementV2.getEntitlementId()) && C4448t.a(Gn(), premierAccessEntitlementV2.Gn()) && C4448t.a(getNickname(), premierAccessEntitlementV2.getNickname()) && C4448t.a(getQrCode(), premierAccessEntitlementV2.getQrCode()) && Fn() == premierAccessEntitlementV2.Fn() && C4448t.a(Hn(), premierAccessEntitlementV2.Hn());
    }

    /* JADX INFO: renamed from: f2, reason: from getter */
    public String getNickname() {
        return this.nickname;
    }

    public void f3(String str) {
        this.fastPassUseStatusValue = str;
    }

    /* JADX INFO: renamed from: h2, reason: from getter */
    public String getQrCode() {
        return this.qrCode;
    }

    public int hashCode() {
        return (((((((((((((((((getTicketNo().hashCode() * 31) + (getTicketName() == null ? 0 : getTicketName().hashCode())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (getAgeDivName() == null ? 0 : getAgeDivName().hashCode())) * 31) + getEntitlementId().hashCode()) * 31) + Gn().hashCode()) * 31) + (getNickname() == null ? 0 : getNickname().hashCode())) * 31) + (getQrCode() == null ? 0 : getQrCode().hashCode())) * 31) + Boolean.hashCode(Fn())) * 31) + (Hn() != null ? Hn().hashCode() : 0);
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

    public String toString() {
        return "PremierAccessEntitlementV2(ticketNo=" + getTicketNo() + ", ticketName=" + getTicketName() + ", ticketAgeTypeValue=" + In() + ", ageDivName=" + getAgeDivName() + ", entitlementId=" + getEntitlementId() + ", fastPassUseStatusValue=" + Gn() + ", nickname=" + getNickname() + ", qrCode=" + getQrCode() + ", canRedeem=" + Fn() + ", seatNumber=" + Hn() + ")";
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
    public /* synthetic */ PremierAccessEntitlementV2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z10, String str9, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "BOOKED" : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? false : z10, (i10 & 512) != 0 ? null : str9);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessEntitlementV2(String ticketNo, String str, String str2, String str3, String entitlementId, String fastPassUseStatusValue, String str4, String str5, boolean z10, String str6) {
        C4448t.f(ticketNo, "ticketNo");
        C4448t.f(entitlementId, "entitlementId");
        C4448t.f(fastPassUseStatusValue, "fastPassUseStatusValue");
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
        X9(str6);
    }
}
