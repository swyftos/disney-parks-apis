package jp.tokyodisneyresort.portalapp.domain.data;

import M7.f;
import io.realm.AbstractC3465c0;
import io.realm.W;
import io.realm.internal.o;
import io.realm.w4;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: TicketReservationV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\bQ\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002Bå\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\b\b\u0002\u0010\u001a\u001a\u00020\r\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010 \"\u0004\b*\u0010+R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b2\u0010(\u001a\u0004\b3\u0010 \"\u0004\b4\u0010+R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010\u000b\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b;\u0010(\u001a\u0004\b<\u0010 \"\u0004\b=\u0010+R\"\u0010\f\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b>\u0010(\u001a\u0004\b?\u0010 \"\u0004\b@\u0010+R\"\u0010\u000e\u001a\u00020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010B\u001a\u0004\bH\u0010D\"\u0004\bI\u0010FR$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bJ\u0010(\u001a\u0004\bK\u0010 \"\u0004\bL\u0010+R\"\u0010\u0011\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bM\u0010-\u001a\u0004\bN\u0010/\"\u0004\bO\u00101R\"\u0010\u0012\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bP\u0010(\u001a\u0004\bQ\u0010 \"\u0004\bR\u0010+R\"\u0010\u0013\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bS\u0010(\u001a\u0004\bT\u0010 \"\u0004\bU\u0010+R\"\u0010\u0014\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bV\u0010(\u001a\u0004\bW\u0010 \"\u0004\bX\u0010+R$\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bY\u0010(\u001a\u0004\bZ\u0010 \"\u0004\b[\u0010+R$\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bb\u0010(\u001a\u0004\bc\u0010 \"\u0004\bd\u0010+R$\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\be\u0010]\u001a\u0004\bf\u0010_\"\u0004\bg\u0010aR\"\u0010\u0019\u001a\u00020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bh\u0010B\u001a\u0004\bi\u0010D\"\u0004\bj\u0010FR\"\u0010\u001a\u001a\u00020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bk\u0010B\u001a\u0004\bl\u0010D\"\u0004\bm\u0010FR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010s¨\u0006t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/TicketReservationV2;", "Lio/realm/c0;", "LM7/f;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "receiptNo", "reservationNo", "Ljava/util/Date;", "receiptDatetime", "changeReceiptDatetime", "reservationName", "allInclusive", "ticketNo", "encryptTicketNo", "verificationValue", "ticketName", "openTicket", "ticketReservationPrintStatusValue", "used", "useValidStartDate", "expirationDate", "", "validTermDay", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "Sn", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "i9", "setUrl", "d", "Lio/realm/W;", "Gn", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "S9", "setReceiptNo", "f", "Mn", "setReservationNo", "g", "Ljava/util/Date;", "Kn", "()Ljava/util/Date;", "setReceiptDatetime", "(Ljava/util/Date;)V", "h", "Fn", "setChangeReceiptDatetime", "i", "Ln", "setReservationName", "j", "za", "setAllInclusive", "k", "zh", "setTicketNo", "l", "Hn", "setEncryptTicketNo", "m", "Rn", "setVerificationValue", "n", "De", "setTicketName", "o", "Ljava/lang/Boolean;", "Jn", "()Ljava/lang/Boolean;", "setOpenTicket", "(Ljava/lang/Boolean;)V", "p", "Nn", "setTicketReservationPrintStatusValue", "q", "Pn", "setUsed", "r", "On", "setUseValidStartDate", "s", "In", "setExpirationDate", "t", "Ljava/lang/Integer;", "Qn", "()Ljava/lang/Integer;", "setValidTermDay", "(Ljava/lang/Integer;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class TicketReservationV2 extends AbstractC3465c0 implements f, w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("owner")
    private boolean owner;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("url")
    private String url;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("displayDates")
    private W<RealmString> displayDates;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("receiptNo")
    private String receiptNo;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("reservationNo")
    private String reservationNo;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("receiptDatetime")
    private Date receiptDatetime;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("changeReceiptDatetime")
    private Date changeReceiptDatetime;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("reservationName")
    private String reservationName;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("allInclusive")
    private boolean allInclusive;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @c("verificationValue")
    private String verificationValue;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @c("ticketName")
    private String ticketName;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @c("openTicket")
    private Boolean openTicket;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @c("printStatus")
    private String ticketReservationPrintStatusValue;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @c("used")
    private Boolean used;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @c("useValidStartDate")
    private Date useValidStartDate;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @c("expirationDate")
    private Date expirationDate;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @c("validTermDay")
    private Integer validTermDay;

    /* JADX WARN: Multi-variable type inference failed */
    public TicketReservationV2() {
        this(null, false, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, 1048575, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public void A8(Boolean bool) {
        this.used = bool;
    }

    public void B0(Date date) {
        this.changeReceiptDatetime = date;
    }

    /* JADX INFO: renamed from: Cm, reason: from getter */
    public Boolean getOpenTicket() {
        return this.openTicket;
    }

    public String De() {
        return getTicketName();
    }

    public void E0(boolean z10) {
        this.allInclusive = z10;
    }

    /* JADX INFO: renamed from: E5, reason: from getter */
    public Integer getValidTermDay() {
        return this.validTermDay;
    }

    public void F0(String str) {
        this.reservationName = str;
    }

    public Date Fn() {
        return getChangeReceiptDatetime();
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public Date getChangeReceiptDatetime() {
        return this.changeReceiptDatetime;
    }

    public W<RealmString> Gn() {
        return getDisplayDates();
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    public String Hn() {
        return getEncryptTicketNo();
    }

    public void I(boolean z10) {
        this.owner = z10;
    }

    public void I4(String str) {
        this.verificationValue = str;
    }

    public Date In() {
        return getExpirationDate();
    }

    public void J6(Date date) {
        this.useValidStartDate = date;
    }

    public Boolean Jn() {
        return getOpenTicket();
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void K1(String str) {
        this.ticketName = str;
    }

    public Date Kn() {
        return getReceiptDatetime();
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    public String Ln() {
        return getReservationName();
    }

    public String Mn() {
        return getReservationNo();
    }

    public void N(String str) {
        this.id = str;
    }

    /* JADX INFO: renamed from: N3, reason: from getter */
    public Date getExpirationDate() {
        return this.expirationDate;
    }

    public String Nn() {
        return getTicketReservationPrintStatusValue();
    }

    public void O3(Date date) {
        this.expirationDate = date;
    }

    public Date On() {
        return getUseValidStartDate();
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public String getReservationName() {
        return this.reservationName;
    }

    public Boolean Pn() {
        return getUsed();
    }

    public void Q0(String str) {
        this.reservationNo = str;
    }

    public Integer Qn() {
        return getValidTermDay();
    }

    public String Rn() {
        return getVerificationValue();
    }

    @Override // M7.f
    /* JADX INFO: renamed from: S9 */
    public String getReceiptNo() {
        return getReceiptNo();
    }

    public void Sn(String str) {
        C4448t.f(str, "<set-?>");
        N(str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    public void c1(String str) {
        this.encryptTicketNo = str;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public W getDisplayDates() {
        return this.displayDates;
    }

    public void e8(String str) {
        this.ticketReservationPrintStatusValue = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketReservationV2)) {
            return false;
        }
        TicketReservationV2 ticketReservationV2 = (TicketReservationV2) other;
        return C4448t.a(getId(), ticketReservationV2.getId()) && getOwner() == ticketReservationV2.getOwner() && C4448t.a(getUrl(), ticketReservationV2.getUrl()) && C4448t.a(Gn(), ticketReservationV2.Gn()) && C4448t.a(getReceiptNo(), ticketReservationV2.getReceiptNo()) && C4448t.a(Mn(), ticketReservationV2.Mn()) && C4448t.a(Kn(), ticketReservationV2.Kn()) && C4448t.a(Fn(), ticketReservationV2.Fn()) && C4448t.a(Ln(), ticketReservationV2.Ln()) && getAllInclusive() == ticketReservationV2.getAllInclusive() && C4448t.a(zh(), ticketReservationV2.zh()) && C4448t.a(Hn(), ticketReservationV2.Hn()) && C4448t.a(Rn(), ticketReservationV2.Rn()) && C4448t.a(De(), ticketReservationV2.De()) && C4448t.a(Jn(), ticketReservationV2.Jn()) && C4448t.a(Nn(), ticketReservationV2.Nn()) && C4448t.a(Pn(), ticketReservationV2.Pn()) && C4448t.a(On(), ticketReservationV2.On()) && C4448t.a(In(), ticketReservationV2.In()) && C4448t.a(Qn(), ticketReservationV2.Qn());
    }

    @Override // M7.e
    public String getId() {
        return getId();
    }

    @Override // M7.e
    public boolean getOwner() {
        return getOwner();
    }

    public void h0(String str) {
        this.receiptNo = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + Gn().hashCode()) * 31) + getReceiptNo().hashCode()) * 31) + Mn().hashCode()) * 31) + Kn().hashCode()) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + Boolean.hashCode(getAllInclusive())) * 31) + zh().hashCode()) * 31) + Hn().hashCode()) * 31) + Rn().hashCode()) * 31) + (De() == null ? 0 : De().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (Nn() == null ? 0 : Nn().hashCode())) * 31) + (Pn() == null ? 0 : Pn().hashCode())) * 31) + On().hashCode()) * 31) + In().hashCode()) * 31) + (Qn() != null ? Qn().hashCode() : 0);
    }

    @Override // M7.e
    /* JADX INFO: renamed from: i9 */
    public String getUrl() {
        return getUrl();
    }

    public void k0(W w10) {
        this.displayDates = w10;
    }

    public void kh(Boolean bool) {
        this.openTicket = bool;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    /* JADX INFO: renamed from: l1, reason: from getter */
    public String getEncryptTicketNo() {
        return this.encryptTicketNo;
    }

    /* JADX INFO: renamed from: ni, reason: from getter */
    public String getTicketReservationPrintStatusValue() {
        return this.ticketReservationPrintStatusValue;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public boolean getAllInclusive() {
        return this.allInclusive;
    }

    /* JADX INFO: renamed from: t0, reason: from getter */
    public String getReservationNo() {
        return this.reservationNo;
    }

    public void t5(Integer num) {
        this.validTermDay = num;
    }

    /* JADX INFO: renamed from: tl, reason: from getter */
    public Boolean getUsed() {
        return this.used;
    }

    public String toString() {
        return "TicketReservationV2(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + Gn() + ", receiptNo=" + getReceiptNo() + ", reservationNo=" + Mn() + ", receiptDatetime=" + Kn() + ", changeReceiptDatetime=" + Fn() + ", reservationName=" + Ln() + ", allInclusive=" + getAllInclusive() + ", ticketNo=" + zh() + ", encryptTicketNo=" + Hn() + ", verificationValue=" + Rn() + ", ticketName=" + De() + ", openTicket=" + Jn() + ", ticketReservationPrintStatusValue=" + Nn() + ", used=" + Pn() + ", useValidStartDate=" + On() + ", expirationDate=" + In() + ", validTermDay=" + Qn() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: u4, reason: from getter */
    public String getVerificationValue() {
        return this.verificationValue;
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public Date getReceiptDatetime() {
        return this.receiptDatetime;
    }

    /* JADX INFO: renamed from: v1, reason: from getter */
    public String getTicketName() {
        return this.ticketName;
    }

    public void w0(Date date) {
        this.receiptDatetime = date;
    }

    /* JADX INFO: renamed from: w4, reason: from getter */
    public Date getUseValidStartDate() {
        return this.useValidStartDate;
    }

    @Override // M7.f
    /* JADX INFO: renamed from: za */
    public boolean getAllInclusive() {
        return getAllInclusive();
    }

    public String zh() {
        return getTicketNo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ TicketReservationV2(String str, boolean z10, String str2, W w10, String str3, String str4, Date date, Date date2, String str5, boolean z11, String str6, String str7, String str8, String str9, Boolean bool, String str10, Boolean bool2, Date date3, Date date4, Integer num, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? new W() : w10, (i10 & 16) != 0 ? "" : str3, (i10 & 32) != 0 ? "" : str4, (i10 & 64) != 0 ? new Date() : date, (i10 & 128) != 0 ? null : date2, (i10 & 256) != 0 ? null : str5, (i10 & 512) == 0 ? z11 : false, (i10 & 1024) != 0 ? "" : str6, (i10 & 2048) != 0 ? "" : str7, (i10 & 4096) == 0 ? str8 : "", (i10 & 8192) != 0 ? null : str9, (i10 & 16384) != 0 ? null : bool, (i10 & 32768) != 0 ? null : str10, (i10 & 65536) != 0 ? null : bool2, (i10 & 131072) != 0 ? new Date() : date3, (i10 & 262144) != 0 ? new Date() : date4, (i10 & 524288) != 0 ? null : num);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TicketReservationV2(String id, boolean z10, String str, W<RealmString> displayDates, String receiptNo, String reservationNo, Date receiptDatetime, Date date, String str2, boolean z11, String ticketNo, String encryptTicketNo, String verificationValue, String str3, Boolean bool, String str4, Boolean bool2, Date useValidStartDate, Date expirationDate, Integer num) {
        C4448t.f(id, "id");
        C4448t.f(displayDates, "displayDates");
        C4448t.f(receiptNo, "receiptNo");
        C4448t.f(reservationNo, "reservationNo");
        C4448t.f(receiptDatetime, "receiptDatetime");
        C4448t.f(ticketNo, "ticketNo");
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        C4448t.f(verificationValue, "verificationValue");
        C4448t.f(useValidStartDate, "useValidStartDate");
        C4448t.f(expirationDate, "expirationDate");
        if (this instanceof o) {
            ((o) this).jj();
        }
        N(id);
        I(z10);
        u(str);
        k0(displayDates);
        h0(receiptNo);
        Q0(reservationNo);
        w0(receiptDatetime);
        B0(date);
        F0(str2);
        E0(z11);
        H(ticketNo);
        c1(encryptTicketNo);
        I4(verificationValue);
        K1(str3);
        kh(bool);
        e8(str4);
        A8(bool2);
        J6(useValidStartDate);
        O3(expirationDate);
        t5(num);
    }
}
