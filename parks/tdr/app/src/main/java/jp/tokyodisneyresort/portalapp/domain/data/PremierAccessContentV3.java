package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0716j0;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1560k3;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PremierAccessContentV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\bI\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002Bé\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u0005\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010'\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u001f\"\u0004\b2\u00103R\"\u0010\b\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u0010'\u001a\u0004\b5\u0010)\"\u0004\b6\u0010+R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010'\u001a\u0004\b8\u0010)\"\u0004\b9\u0010+R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010'\u001a\u0004\b;\u0010)\"\u0004\b<\u0010+R$\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b=\u00100\u001a\u0004\b>\u0010\u001f\"\u0004\b?\u00103R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bF\u0010A\u001a\u0004\bG\u0010C\"\u0004\bH\u0010ER$\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bI\u0010A\u001a\u0004\bJ\u0010C\"\u0004\bK\u0010ER(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bX\u00100\u001a\u0004\bY\u0010\u001f\"\u0004\bZ\u00103R$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b[\u00100\u001a\u0004\b\\\u0010\u001f\"\u0004\b]\u00103R$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b^\u00100\u001a\u0004\b_\u0010\u001f\"\u0004\b`\u00103R$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\ba\u00100\u001a\u0004\bb\u0010\u001f\"\u0004\bc\u00103R$\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bd\u00100\u001a\u0004\be\u0010\u001f\"\u0004\bf\u00103R$\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bg\u00100\u001a\u0004\bh\u0010\u001f\"\u0004\bi\u00103R$\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bj\u00100\u001a\u0004\bk\u0010\u001f\"\u0004\bl\u00103R(\u0010s\u001a\u0004\u0018\u00010m2\b\u0010n\u001a\u0004\u0018\u00010m8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bo\u0010p\"\u0004\bq\u0010r¨\u0006t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "Lio/realm/c0;", "", "Ljava/util/Date;", "startDateTime", "endDateTime", "", "bookingId", "operationalDate", "showStartDateTime", "showEndDateTime", "premierAccessShowSeatTypeValue", "", "seatAmount", "ticketUseSeatAmount", "additionalSeatAmount", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessEntitlementV2;", "entitlements", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessAvailableFacility;", "availableFacility", "caution", "imageUrl", "premierAccessAreaName", "premierAccessAreaAllImageUrl", "premierAccessAreaDetailImageUrl", "premierAccessAreaLatitude", "premierAccessAreaLongitude", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lio/realm/W;Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessAvailableFacility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "O8", "()Ljava/util/Date;", "setStartDateTime", "(Ljava/util/Date;)V", "b", "ge", "setEndDateTime", "c", "Ljava/lang/String;", "bn", "setBookingId", "(Ljava/lang/String;)V", "d", "en", "setOperationalDate", "e", "nn", "setShowStartDateTime", "f", "mn", "setShowEndDateTime", "g", "kn", "setPremierAccessShowSeatTypeValue", "h", "Ljava/lang/Integer;", "ln", "()Ljava/lang/Integer;", "setSeatAmount", "(Ljava/lang/Integer;)V", "i", "on", "setTicketUseSeatAmount", "j", "Zm", "setAdditionalSeatAmount", "k", "Lio/realm/W;", "cn", "()Lio/realm/W;", "setEntitlements", "(Lio/realm/W;)V", "l", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessAvailableFacility;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessAvailableFacility;", "setAvailableFacility", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessAvailableFacility;)V", "m", "c4", "setCaution", "n", "dn", "setImageUrl", "o", "jn", "setPremierAccessAreaName", "p", "fn", "setPremierAccessAreaAllImageUrl", "q", "gn", "setPremierAccessAreaDetailImageUrl", "r", "hn", "setPremierAccessAreaLatitude", "s", "in", "setPremierAccessAreaLongitude", "LO7/j0;", "value", "ff", "()LO7/j0;", "setSeatType", "(LO7/j0;)V", "seatType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PremierAccessContentV3 extends AbstractC1490c0 implements InterfaceC1560k3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("startDateTime")
    private Date startDateTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("endDateTime")
    private Date endDateTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("bookingId")
    private String bookingId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("operationalDate")
    private Date operationalDate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("showStartDateTime")
    private Date showStartDateTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("showEndDateTime")
    private Date showEndDateTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("seatType")
    private String premierAccessShowSeatTypeValue;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("seatAmount")
    private Integer seatAmount;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("ticketUseSeatAmount")
    private Integer ticketUseSeatAmount;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("additionalSeatAmount")
    private Integer additionalSeatAmount;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @c("entitlements")
    private W<PremierAccessEntitlementV2> entitlements;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @c("availableFacility")
    private PremierAccessAvailableFacility availableFacility;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @c("premierAccessAreaName")
    private String premierAccessAreaName;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @c("premierAccessAreaAllImageUrl")
    private String premierAccessAreaAllImageUrl;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @c("premierAccessAreaDetailImageUrl")
    private String premierAccessAreaDetailImageUrl;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @c("premierAccessAreaLatitude")
    private String premierAccessAreaLatitude;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @c("premierAccessAreaLongitude")
    private String premierAccessAreaLongitude;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessContentV3() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: Bd, reason: from getter */
    public String getPremierAccessAreaDetailImageUrl() {
        return this.premierAccessAreaDetailImageUrl;
    }

    /* JADX INFO: renamed from: Cl, reason: from getter */
    public Date getShowStartDateTime() {
        return this.showStartDateTime;
    }

    public void Dh(PremierAccessAvailableFacility premierAccessAvailableFacility) {
        this.availableFacility = premierAccessAvailableFacility;
    }

    /* JADX INFO: renamed from: Em, reason: from getter */
    public String getPremierAccessAreaLatitude() {
        return this.premierAccessAreaLatitude;
    }

    public void G(String str) {
        this.caution = str;
    }

    public void G3(Integer num) {
        this.additionalSeatAmount = num;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    /* JADX INFO: renamed from: J3, reason: from getter */
    public Integer getSeatAmount() {
        return this.seatAmount;
    }

    public void K0(String str) {
        this.imageUrl = str;
    }

    /* JADX INFO: renamed from: K4, reason: from getter */
    public Date getOperationalDate() {
        return this.operationalDate;
    }

    /* JADX INFO: renamed from: Ka, reason: from getter */
    public Date getShowEndDateTime() {
        return this.showEndDateTime;
    }

    public void Ma(Date date) {
        this.showEndDateTime = date;
    }

    public Date O8() {
        return getStartDateTime();
    }

    public void O9(String str) {
        this.premierAccessAreaLongitude = str;
    }

    public void R3(W w) {
        this.entitlements = w;
    }

    public void Rb(String str) {
        this.premierAccessShowSeatTypeValue = str;
    }

    /* JADX INFO: renamed from: T3, reason: from getter */
    public Integer getTicketUseSeatAmount() {
        return this.ticketUseSeatAmount;
    }

    /* JADX INFO: renamed from: U9, reason: from getter */
    public String getPremierAccessAreaName() {
        return this.premierAccessAreaName;
    }

    /* JADX INFO: renamed from: Ub, reason: from getter */
    public String getPremierAccessAreaAllImageUrl() {
        return this.premierAccessAreaAllImageUrl;
    }

    public void V8(Date date) {
        this.showStartDateTime = date;
    }

    public void Y2(Date date) {
        this.endDateTime = date;
    }

    public void Yc(String str) {
        this.premierAccessAreaAllImageUrl = str;
    }

    /* JADX INFO: renamed from: Z2, reason: from getter */
    public String getBookingId() {
        return this.bookingId;
    }

    public void Zb(String str) {
        this.premierAccessAreaDetailImageUrl = str;
    }

    public Integer Zm() {
        return getAdditionalSeatAmount();
    }

    /* JADX INFO: renamed from: a3, reason: from getter */
    public W getEntitlements() {
        return this.entitlements;
    }

    public PremierAccessAvailableFacility an() {
        return getAvailableFacility();
    }

    public String bn() {
        return getBookingId();
    }

    public void c3(String str) {
        this.bookingId = str;
    }

    public String c4() {
        return getCaution();
    }

    public W<PremierAccessEntitlementV2> cn() {
        return getEntitlements();
    }

    public String dn() {
        return getImageUrl();
    }

    /* JADX INFO: renamed from: e4, reason: from getter */
    public Integer getAdditionalSeatAmount() {
        return this.additionalSeatAmount;
    }

    public Date en() {
        return getOperationalDate();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessContentV3)) {
            return false;
        }
        PremierAccessContentV3 premierAccessContentV3 = (PremierAccessContentV3) other;
        return t.a(O8(), premierAccessContentV3.O8()) && t.a(ge(), premierAccessContentV3.ge()) && t.a(bn(), premierAccessContentV3.bn()) && t.a(en(), premierAccessContentV3.en()) && t.a(nn(), premierAccessContentV3.nn()) && t.a(mn(), premierAccessContentV3.mn()) && t.a(kn(), premierAccessContentV3.kn()) && t.a(ln(), premierAccessContentV3.ln()) && t.a(on(), premierAccessContentV3.on()) && t.a(Zm(), premierAccessContentV3.Zm()) && t.a(cn(), premierAccessContentV3.cn()) && t.a(an(), premierAccessContentV3.an()) && t.a(c4(), premierAccessContentV3.c4()) && t.a(dn(), premierAccessContentV3.dn()) && t.a(jn(), premierAccessContentV3.jn()) && t.a(fn(), premierAccessContentV3.fn()) && t.a(gn(), premierAccessContentV3.gn()) && t.a(hn(), premierAccessContentV3.hn()) && t.a(in(), premierAccessContentV3.in());
    }

    /* JADX INFO: renamed from: f4, reason: from getter */
    public Date getStartDateTime() {
        return this.startDateTime;
    }

    public EnumC0716j0 ff() {
        for (EnumC0716j0 enumC0716j0 : EnumC0716j0.values()) {
            if (t.a(enumC0716j0.getValue(), kn())) {
                return enumC0716j0;
            }
        }
        return null;
    }

    public void fl(String str) {
        this.premierAccessAreaLatitude = str;
    }

    public String fn() {
        return getPremierAccessAreaAllImageUrl();
    }

    public void g3(Integer num) {
        this.seatAmount = num;
    }

    public void g4(Date date) {
        this.startDateTime = date;
    }

    public Date ge() {
        return getEndDateTime();
    }

    public String gn() {
        return getPremierAccessAreaDetailImageUrl();
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((O8().hashCode() * 31) + ge().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + en().hashCode()) * 31) + (nn() == null ? 0 : nn().hashCode())) * 31) + (mn() == null ? 0 : mn().hashCode())) * 31) + (kn() == null ? 0 : kn().hashCode())) * 31) + (ln() == null ? 0 : ln().hashCode())) * 31) + (on() == null ? 0 : on().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + cn().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (jn() == null ? 0 : jn().hashCode())) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + (hn() == null ? 0 : hn().hashCode())) * 31) + (in() != null ? in().hashCode() : 0);
    }

    public String hn() {
        return getPremierAccessAreaLatitude();
    }

    public String in() {
        return getPremierAccessAreaLongitude();
    }

    public String jn() {
        return getPremierAccessAreaName();
    }

    /* JADX INFO: renamed from: ke, reason: from getter */
    public String getPremierAccessShowSeatTypeValue() {
        return this.premierAccessShowSeatTypeValue;
    }

    public String kn() {
        return getPremierAccessShowSeatTypeValue();
    }

    public void l4(Date date) {
        this.operationalDate = date;
    }

    public Integer ln() {
        return getSeatAmount();
    }

    public Date mn() {
        return getShowEndDateTime();
    }

    public Date nn() {
        return getShowStartDateTime();
    }

    /* JADX INFO: renamed from: o6, reason: from getter */
    public PremierAccessAvailableFacility getAvailableFacility() {
        return this.availableFacility;
    }

    public void o9(String str) {
        this.premierAccessAreaName = str;
    }

    public Integer on() {
        return getTicketUseSeatAmount();
    }

    /* JADX INFO: renamed from: sc, reason: from getter */
    public String getPremierAccessAreaLongitude() {
        return this.premierAccessAreaLongitude;
    }

    public String toString() {
        return "PremierAccessContentV3(startDateTime=" + O8() + ", endDateTime=" + ge() + ", bookingId=" + bn() + ", operationalDate=" + en() + ", showStartDateTime=" + nn() + ", showEndDateTime=" + mn() + ", premierAccessShowSeatTypeValue=" + kn() + ", seatAmount=" + ln() + ", ticketUseSeatAmount=" + on() + ", additionalSeatAmount=" + Zm() + ", entitlements=" + cn() + ", availableFacility=" + an() + ", caution=" + c4() + ", imageUrl=" + dn() + ", premierAccessAreaName=" + jn() + ", premierAccessAreaAllImageUrl=" + fn() + ", premierAccessAreaDetailImageUrl=" + gn() + ", premierAccessAreaLatitude=" + hn() + ", premierAccessAreaLongitude=" + in() + ")";
    }

    public void u3(Integer num) {
        this.ticketUseSeatAmount = num;
    }

    /* JADX INFO: renamed from: y3, reason: from getter */
    public Date getEndDateTime() {
        return this.endDateTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PremierAccessContentV3(Date date, Date date2, String str, Date date3, Date date4, Date date5, String str2, Integer num, Integer num2, Integer num3, W w, PremierAccessAvailableFacility premierAccessAvailableFacility, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, k kVar) {
        this((i & 1) != 0 ? new Date() : date, (i & 2) != 0 ? new Date() : date2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? new Date() : date3, (i & 16) != 0 ? null : date4, (i & 32) != 0 ? null : date5, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? null : num, (i & 256) != 0 ? null : num2, (i & 512) != 0 ? null : num3, (i & 1024) != 0 ? new W() : w, (i & 2048) != 0 ? null : premierAccessAvailableFacility, (i & 4096) != 0 ? null : str3, (i & 8192) != 0 ? null : str4, (i & 16384) != 0 ? null : str5, (i & 32768) != 0 ? null : str6, (i & 65536) != 0 ? null : str7, (i & 131072) != 0 ? null : str8, (i & 262144) != 0 ? null : str9);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessContentV3(Date date, Date date2, String str, Date date3, Date date4, Date date5, String str2, Integer num, Integer num2, Integer num3, W<PremierAccessEntitlementV2> w, PremierAccessAvailableFacility premierAccessAvailableFacility, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        t.f(date, "startDateTime");
        t.f(date2, "endDateTime");
        t.f(date3, "operationalDate");
        t.f(w, "entitlements");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        g4(date);
        Y2(date2);
        c3(str);
        l4(date3);
        V8(date4);
        Ma(date5);
        Rb(str2);
        g3(num);
        u3(num2);
        G3(num3);
        R3(w);
        Dh(premierAccessAvailableFacility);
        G(str3);
        K0(str4);
        o9(str5);
        Yc(str6);
        Zb(str7);
        fl(str8);
        O9(str9);
    }
}
