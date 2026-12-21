package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1448j0;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3559o3;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PremierAccessContentV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\bI\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002Bé\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u0005\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010'\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u001f\"\u0004\b2\u00103R\"\u0010\b\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u0010'\u001a\u0004\b5\u0010)\"\u0004\b6\u0010+R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010'\u001a\u0004\b8\u0010)\"\u0004\b9\u0010+R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010'\u001a\u0004\b;\u0010)\"\u0004\b<\u0010+R$\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b=\u00100\u001a\u0004\b>\u0010\u001f\"\u0004\b?\u00103R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bF\u0010A\u001a\u0004\bG\u0010C\"\u0004\bH\u0010ER$\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bI\u0010A\u001a\u0004\bJ\u0010C\"\u0004\bK\u0010ER(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bX\u00100\u001a\u0004\bY\u0010\u001f\"\u0004\bZ\u00103R$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b[\u00100\u001a\u0004\b\\\u0010\u001f\"\u0004\b]\u00103R$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b^\u00100\u001a\u0004\b_\u0010\u001f\"\u0004\b`\u00103R$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\ba\u00100\u001a\u0004\bb\u0010\u001f\"\u0004\bc\u00103R$\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bd\u00100\u001a\u0004\be\u0010\u001f\"\u0004\bf\u00103R$\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bg\u00100\u001a\u0004\bh\u0010\u001f\"\u0004\bi\u00103R$\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bj\u00100\u001a\u0004\bk\u0010\u001f\"\u0004\bl\u00103R(\u0010s\u001a\u0004\u0018\u00010m2\b\u0010n\u001a\u0004\u0018\u00010m8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bo\u0010p\"\u0004\bq\u0010r¨\u0006t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "Lio/realm/c0;", "", "Ljava/util/Date;", "startDateTime", "endDateTime", "", "bookingId", "operationalDate", "showStartDateTime", "showEndDateTime", "premierAccessShowSeatTypeValue", "", "seatAmount", "ticketUseSeatAmount", "additionalSeatAmount", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessEntitlementV2;", "entitlements", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessAvailableFacility;", "availableFacility", "caution", "imageUrl", "premierAccessAreaName", "premierAccessAreaAllImageUrl", "premierAccessAreaDetailImageUrl", "premierAccessAreaLatitude", "premierAccessAreaLongitude", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lio/realm/W;Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessAvailableFacility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "S8", "()Ljava/util/Date;", "setStartDateTime", "(Ljava/util/Date;)V", "b", "ue", "setEndDateTime", "c", "Ljava/lang/String;", "Hn", "setBookingId", "(Ljava/lang/String;)V", "d", "Kn", "setOperationalDate", "e", "Tn", "setShowStartDateTime", "f", "Sn", "setShowEndDateTime", "g", "Qn", "setPremierAccessShowSeatTypeValue", "h", "Ljava/lang/Integer;", "Rn", "()Ljava/lang/Integer;", "setSeatAmount", "(Ljava/lang/Integer;)V", "i", "Un", "setTicketUseSeatAmount", "j", "Fn", "setAdditionalSeatAmount", "k", "Lio/realm/W;", "In", "()Lio/realm/W;", "setEntitlements", "(Lio/realm/W;)V", "l", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessAvailableFacility;", "Gn", "()Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessAvailableFacility;", "setAvailableFacility", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessAvailableFacility;)V", "m", "c4", "setCaution", "n", "Jn", "setImageUrl", "o", "Pn", "setPremierAccessAreaName", "p", "Ln", "setPremierAccessAreaAllImageUrl", "q", "Mn", "setPremierAccessAreaDetailImageUrl", "r", "Nn", "setPremierAccessAreaLatitude", "s", "On", "setPremierAccessAreaLongitude", "LL7/j0;", "value", "vf", "()LL7/j0;", "setSeatType", "(LL7/j0;)V", "seatType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PremierAccessContentV3 extends AbstractC3465c0 implements InterfaceC3559o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("startDateTime")
    private Date startDateTime;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("endDateTime")
    private Date endDateTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("bookingId")
    private String bookingId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("operationalDate")
    private Date operationalDate;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("showStartDateTime")
    private Date showStartDateTime;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("showEndDateTime")
    private Date showEndDateTime;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("seatType")
    private String premierAccessShowSeatTypeValue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("seatAmount")
    private Integer seatAmount;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("ticketUseSeatAmount")
    private Integer ticketUseSeatAmount;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("additionalSeatAmount")
    private Integer additionalSeatAmount;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @c("entitlements")
    private W<PremierAccessEntitlementV2> entitlements;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @c("availableFacility")
    private PremierAccessAvailableFacility availableFacility;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @c("premierAccessAreaName")
    private String premierAccessAreaName;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @c("premierAccessAreaAllImageUrl")
    private String premierAccessAreaAllImageUrl;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @c("premierAccessAreaDetailImageUrl")
    private String premierAccessAreaDetailImageUrl;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @c("premierAccessAreaLatitude")
    private String premierAccessAreaLatitude;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @c("premierAccessAreaLongitude")
    private String premierAccessAreaLongitude;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessContentV3() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: Ec, reason: from getter */
    public String getPremierAccessAreaLongitude() {
        return this.premierAccessAreaLongitude;
    }

    public Integer Fn() {
        return getAdditionalSeatAmount();
    }

    public void G(String str) {
        this.caution = str;
    }

    public void G3(Integer num) {
        this.additionalSeatAmount = num;
    }

    public PremierAccessAvailableFacility Gn() {
        return getAvailableFacility();
    }

    public void Hl(String str) {
        this.premierAccessAreaLatitude = str;
    }

    public String Hn() {
        return getBookingId();
    }

    public W<PremierAccessEntitlementV2> In() {
        return getEntitlements();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    /* JADX INFO: renamed from: J3, reason: from getter */
    public Integer getSeatAmount() {
        return this.seatAmount;
    }

    public String Jn() {
        return getImageUrl();
    }

    public void K0(String str) {
        this.imageUrl = str;
    }

    /* JADX INFO: renamed from: K4, reason: from getter */
    public Date getOperationalDate() {
        return this.operationalDate;
    }

    public Date Kn() {
        return getOperationalDate();
    }

    public String Ln() {
        return getPremierAccessAreaAllImageUrl();
    }

    public String Mn() {
        return getPremierAccessAreaDetailImageUrl();
    }

    public String Nn() {
        return getPremierAccessAreaLatitude();
    }

    public String On() {
        return getPremierAccessAreaLongitude();
    }

    /* JADX INFO: renamed from: Pd, reason: from getter */
    public String getPremierAccessAreaDetailImageUrl() {
        return this.premierAccessAreaDetailImageUrl;
    }

    public String Pn() {
        return getPremierAccessAreaName();
    }

    public String Qn() {
        return getPremierAccessShowSeatTypeValue();
    }

    public void R3(W w10) {
        this.entitlements = w10;
    }

    public Integer Rn() {
        return getSeatAmount();
    }

    public Date S8() {
        return getStartDateTime();
    }

    public Date Sn() {
        return getShowEndDateTime();
    }

    /* JADX INFO: renamed from: T3, reason: from getter */
    public Integer getTicketUseSeatAmount() {
        return this.ticketUseSeatAmount;
    }

    public Date Tn() {
        return getShowStartDateTime();
    }

    /* JADX INFO: renamed from: Ua, reason: from getter */
    public Date getShowEndDateTime() {
        return this.showEndDateTime;
    }

    public Integer Un() {
        return getTicketUseSeatAmount();
    }

    public void V9(String str) {
        this.premierAccessAreaLongitude = str;
    }

    public void Wa(Date date) {
        this.showEndDateTime = date;
    }

    public void Y2(Date date) {
        this.endDateTime = date;
    }

    /* JADX INFO: renamed from: Z2, reason: from getter */
    public String getBookingId() {
        return this.bookingId;
    }

    public void Z8(Date date) {
        this.showStartDateTime = date;
    }

    public void Zh(PremierAccessAvailableFacility premierAccessAvailableFacility) {
        this.availableFacility = premierAccessAvailableFacility;
    }

    /* JADX INFO: renamed from: a3, reason: from getter */
    public W getEntitlements() {
        return this.entitlements;
    }

    /* JADX INFO: renamed from: ba, reason: from getter */
    public String getPremierAccessAreaName() {
        return this.premierAccessAreaName;
    }

    public void c3(String str) {
        this.bookingId = str;
    }

    public String c4() {
        return getCaution();
    }

    public void cc(String str) {
        this.premierAccessShowSeatTypeValue = str;
    }

    /* JADX INFO: renamed from: e4, reason: from getter */
    public Integer getAdditionalSeatAmount() {
        return this.additionalSeatAmount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessContentV3)) {
            return false;
        }
        PremierAccessContentV3 premierAccessContentV3 = (PremierAccessContentV3) other;
        return C4448t.a(S8(), premierAccessContentV3.S8()) && C4448t.a(ue(), premierAccessContentV3.ue()) && C4448t.a(Hn(), premierAccessContentV3.Hn()) && C4448t.a(Kn(), premierAccessContentV3.Kn()) && C4448t.a(Tn(), premierAccessContentV3.Tn()) && C4448t.a(Sn(), premierAccessContentV3.Sn()) && C4448t.a(Qn(), premierAccessContentV3.Qn()) && C4448t.a(Rn(), premierAccessContentV3.Rn()) && C4448t.a(Un(), premierAccessContentV3.Un()) && C4448t.a(Fn(), premierAccessContentV3.Fn()) && C4448t.a(In(), premierAccessContentV3.In()) && C4448t.a(Gn(), premierAccessContentV3.Gn()) && C4448t.a(c4(), premierAccessContentV3.c4()) && C4448t.a(Jn(), premierAccessContentV3.Jn()) && C4448t.a(Pn(), premierAccessContentV3.Pn()) && C4448t.a(Ln(), premierAccessContentV3.Ln()) && C4448t.a(Mn(), premierAccessContentV3.Mn()) && C4448t.a(Nn(), premierAccessContentV3.Nn()) && C4448t.a(On(), premierAccessContentV3.On());
    }

    /* JADX INFO: renamed from: f4, reason: from getter */
    public Date getStartDateTime() {
        return this.startDateTime;
    }

    /* JADX INFO: renamed from: fc, reason: from getter */
    public String getPremierAccessAreaAllImageUrl() {
        return this.premierAccessAreaAllImageUrl;
    }

    /* JADX INFO: renamed from: fm, reason: from getter */
    public Date getShowStartDateTime() {
        return this.showStartDateTime;
    }

    public void g3(Integer num) {
        this.seatAmount = num;
    }

    public void g4(Date date) {
        this.startDateTime = date;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((S8().hashCode() * 31) + ue().hashCode()) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + Kn().hashCode()) * 31) + (Tn() == null ? 0 : Tn().hashCode())) * 31) + (Sn() == null ? 0 : Sn().hashCode())) * 31) + (Qn() == null ? 0 : Qn().hashCode())) * 31) + (Rn() == null ? 0 : Rn().hashCode())) * 31) + (Un() == null ? 0 : Un().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + In().hashCode()) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (Pn() == null ? 0 : Pn().hashCode())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (Nn() == null ? 0 : Nn().hashCode())) * 31) + (On() != null ? On().hashCode() : 0);
    }

    /* JADX INFO: renamed from: in, reason: from getter */
    public String getPremierAccessAreaLatitude() {
        return this.premierAccessAreaLatitude;
    }

    public void l4(Date date) {
        this.operationalDate = date;
    }

    public void lc(String str) {
        this.premierAccessAreaDetailImageUrl = str;
    }

    public void ld(String str) {
        this.premierAccessAreaAllImageUrl = str;
    }

    /* JADX INFO: renamed from: o6, reason: from getter */
    public PremierAccessAvailableFacility getAvailableFacility() {
        return this.availableFacility;
    }

    public void s9(String str) {
        this.premierAccessAreaName = str;
    }

    public String toString() {
        return "PremierAccessContentV3(startDateTime=" + S8() + ", endDateTime=" + ue() + ", bookingId=" + Hn() + ", operationalDate=" + Kn() + ", showStartDateTime=" + Tn() + ", showEndDateTime=" + Sn() + ", premierAccessShowSeatTypeValue=" + Qn() + ", seatAmount=" + Rn() + ", ticketUseSeatAmount=" + Un() + ", additionalSeatAmount=" + Fn() + ", entitlements=" + In() + ", availableFacility=" + Gn() + ", caution=" + c4() + ", imageUrl=" + Jn() + ", premierAccessAreaName=" + Pn() + ", premierAccessAreaAllImageUrl=" + Ln() + ", premierAccessAreaDetailImageUrl=" + Mn() + ", premierAccessAreaLatitude=" + Nn() + ", premierAccessAreaLongitude=" + On() + ")";
    }

    public void u3(Integer num) {
        this.ticketUseSeatAmount = num;
    }

    public Date ue() {
        return getEndDateTime();
    }

    public EnumC1448j0 vf() {
        for (EnumC1448j0 enumC1448j0 : EnumC1448j0.values()) {
            if (C4448t.a(enumC1448j0.getValue(), Qn())) {
                return enumC1448j0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: y3, reason: from getter */
    public Date getEndDateTime() {
        return this.endDateTime;
    }

    /* JADX INFO: renamed from: ye, reason: from getter */
    public String getPremierAccessShowSeatTypeValue() {
        return this.premierAccessShowSeatTypeValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PremierAccessContentV3(Date date, Date date2, String str, Date date3, Date date4, Date date5, String str2, Integer num, Integer num2, Integer num3, W w10, PremierAccessAvailableFacility premierAccessAvailableFacility, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new Date() : date, (i10 & 2) != 0 ? new Date() : date2, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? new Date() : date3, (i10 & 16) != 0 ? null : date4, (i10 & 32) != 0 ? null : date5, (i10 & 64) != 0 ? null : str2, (i10 & 128) != 0 ? null : num, (i10 & 256) != 0 ? null : num2, (i10 & 512) != 0 ? null : num3, (i10 & 1024) != 0 ? new W() : w10, (i10 & 2048) != 0 ? null : premierAccessAvailableFacility, (i10 & 4096) != 0 ? null : str3, (i10 & 8192) != 0 ? null : str4, (i10 & 16384) != 0 ? null : str5, (i10 & 32768) != 0 ? null : str6, (i10 & 65536) != 0 ? null : str7, (i10 & 131072) != 0 ? null : str8, (i10 & 262144) != 0 ? null : str9);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessContentV3(Date startDateTime, Date endDateTime, String str, Date operationalDate, Date date, Date date2, String str2, Integer num, Integer num2, Integer num3, W<PremierAccessEntitlementV2> entitlements, PremierAccessAvailableFacility premierAccessAvailableFacility, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        C4448t.f(startDateTime, "startDateTime");
        C4448t.f(endDateTime, "endDateTime");
        C4448t.f(operationalDate, "operationalDate");
        C4448t.f(entitlements, "entitlements");
        if (this instanceof o) {
            ((o) this).jj();
        }
        g4(startDateTime);
        Y2(endDateTime);
        c3(str);
        l4(operationalDate);
        Z8(date);
        Wa(date2);
        cc(str2);
        g3(num);
        u3(num2);
        G3(num3);
        R3(entitlements);
        Zh(premierAccessAvailableFacility);
        G(str3);
        K0(str4);
        s9(str5);
        ld(str6);
        lc(str7);
        Hl(str8);
        V9(str9);
    }
}
