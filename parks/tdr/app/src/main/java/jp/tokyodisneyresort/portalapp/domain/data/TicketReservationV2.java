package jp.tokyodisneyresort.portalapp.domain.data;

import P7.f;
import io.realm.AbstractC1490c0;
import io.realm.W;
import io.realm.internal.o;
import io.realm.r4;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: TicketReservationV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\bQ\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002Bå\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\b\b\u0002\u0010\u001a\u001a\u00020\r\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010 \"\u0004\b*\u0010+R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b2\u0010(\u001a\u0004\b3\u0010 \"\u0004\b4\u0010+R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010\u000b\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b;\u0010(\u001a\u0004\b<\u0010 \"\u0004\b=\u0010+R\"\u0010\f\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b>\u0010(\u001a\u0004\b?\u0010 \"\u0004\b@\u0010+R\"\u0010\u000e\u001a\u00020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010B\u001a\u0004\bH\u0010D\"\u0004\bI\u0010FR$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bJ\u0010(\u001a\u0004\bK\u0010 \"\u0004\bL\u0010+R\"\u0010\u0011\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bM\u0010-\u001a\u0004\bN\u0010/\"\u0004\bO\u00101R\"\u0010\u0012\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bP\u0010(\u001a\u0004\bQ\u0010 \"\u0004\bR\u0010+R\"\u0010\u0013\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bS\u0010(\u001a\u0004\bT\u0010 \"\u0004\bU\u0010+R\"\u0010\u0014\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bV\u0010(\u001a\u0004\bW\u0010 \"\u0004\bX\u0010+R$\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bY\u0010(\u001a\u0004\bZ\u0010 \"\u0004\b[\u0010+R$\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bb\u0010(\u001a\u0004\bc\u0010 \"\u0004\bd\u0010+R$\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\be\u0010]\u001a\u0004\bf\u0010_\"\u0004\bg\u0010aR\"\u0010\u0019\u001a\u00020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bh\u0010B\u001a\u0004\bi\u0010D\"\u0004\bj\u0010FR\"\u0010\u001a\u001a\u00020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bk\u0010B\u001a\u0004\bl\u0010D\"\u0004\bm\u0010FR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010s¨\u0006t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/TicketReservationV2;", "Lio/realm/c0;", "LP7/f;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "receiptNo", "reservationNo", "Ljava/util/Date;", "receiptDatetime", "changeReceiptDatetime", "reservationName", "allInclusive", "ticketNo", "encryptTicketNo", "verificationValue", "ticketName", "openTicket", "ticketReservationPrintStatusValue", "used", "useValidStartDate", "expirationDate", "", "validTermDay", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "mn", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "e9", "setUrl", "d", "Lio/realm/W;", "an", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "L9", "setReceiptNo", "f", "gn", "setReservationNo", "g", "Ljava/util/Date;", "en", "()Ljava/util/Date;", "setReceiptDatetime", "(Ljava/util/Date;)V", "h", "Zm", "setChangeReceiptDatetime", "i", "fn", "setReservationName", "j", "ra", "setAllInclusive", "k", "eh", "setTicketNo", "l", "bn", "setEncryptTicketNo", "m", "ln", "setVerificationValue", "n", "oe", "setTicketName", "o", "Ljava/lang/Boolean;", "dn", "()Ljava/lang/Boolean;", "setOpenTicket", "(Ljava/lang/Boolean;)V", "p", "hn", "setTicketReservationPrintStatusValue", "q", "jn", "setUsed", "r", "in", "setUseValidStartDate", "s", "cn", "setExpirationDate", "t", "Ljava/lang/Integer;", "kn", "()Ljava/lang/Integer;", "setValidTermDay", "(Ljava/lang/Integer;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class TicketReservationV2 extends AbstractC1490c0 implements f, r4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("owner")
    private boolean owner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("url")
    private String url;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("displayDates")
    private W<RealmString> displayDates;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("receiptNo")
    private String receiptNo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("reservationNo")
    private String reservationNo;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("receiptDatetime")
    private Date receiptDatetime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("changeReceiptDatetime")
    private Date changeReceiptDatetime;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("reservationName")
    private String reservationName;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("allInclusive")
    private boolean allInclusive;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @c("verificationValue")
    private String verificationValue;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @c("ticketName")
    private String ticketName;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @c("openTicket")
    private Boolean openTicket;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @c("printStatus")
    private String ticketReservationPrintStatusValue;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @c("used")
    private Boolean used;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @c("useValidStartDate")
    private Date useValidStartDate;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @c("expirationDate")
    private Date expirationDate;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @c("validTermDay")
    private Integer validTermDay;

    /* JADX WARN: Multi-variable type inference failed */
    public TicketReservationV2() {
        this(null, false, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, 1048575, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public void B0(Date date) {
        this.changeReceiptDatetime = date;
    }

    public void E0(boolean z) {
        this.allInclusive = z;
    }

    /* JADX INFO: renamed from: E5, reason: from getter */
    public Integer getValidTermDay() {
        return this.validTermDay;
    }

    public void F0(String str) {
        this.reservationName = str;
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public Date getChangeReceiptDatetime() {
        return this.changeReceiptDatetime;
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    public void I(boolean z) {
        this.owner = z;
    }

    public void I1(String str) {
        this.ticketName = str;
    }

    public void I4(String str) {
        this.verificationValue = str;
    }

    public void J6(Date date) {
        this.useValidStartDate = date;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    @Override // P7.f
    /* JADX INFO: renamed from: L9 */
    public String getReceiptNo() {
        return getReceiptNo();
    }

    public void N(String str) {
        this.id = str;
    }

    /* JADX INFO: renamed from: N3, reason: from getter */
    public Date getExpirationDate() {
        return this.expirationDate;
    }

    public void O3(Date date) {
        this.expirationDate = date;
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public String getReservationName() {
        return this.reservationName;
    }

    public void Q0(String str) {
        this.reservationNo = str;
    }

    public void Rg(Boolean bool) {
        this.openTicket = bool;
    }

    /* JADX INFO: renamed from: Rh, reason: from getter */
    public String getTicketReservationPrintStatusValue() {
        return this.ticketReservationPrintStatusValue;
    }

    /* JADX INFO: renamed from: Rk, reason: from getter */
    public Boolean getUsed() {
        return this.used;
    }

    /* JADX INFO: renamed from: Zl, reason: from getter */
    public Boolean getOpenTicket() {
        return this.openTicket;
    }

    public Date Zm() {
        return getChangeReceiptDatetime();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    public void a8(String str) {
        this.ticketReservationPrintStatusValue = str;
    }

    public W<RealmString> an() {
        return getDisplayDates();
    }

    public String bn() {
        return getEncryptTicketNo();
    }

    public void c1(String str) {
        this.encryptTicketNo = str;
    }

    public Date cn() {
        return getExpirationDate();
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public W getDisplayDates() {
        return this.displayDates;
    }

    public Boolean dn() {
        return getOpenTicket();
    }

    @Override // P7.e
    /* JADX INFO: renamed from: e9 */
    public String getUrl() {
        return getUrl();
    }

    public String eh() {
        return getTicketNo();
    }

    public Date en() {
        return getReceiptDatetime();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketReservationV2)) {
            return false;
        }
        TicketReservationV2 ticketReservationV2 = (TicketReservationV2) other;
        return t.a(getId(), ticketReservationV2.getId()) && getOwner() == ticketReservationV2.getOwner() && t.a(getUrl(), ticketReservationV2.getUrl()) && t.a(an(), ticketReservationV2.an()) && t.a(getReceiptNo(), ticketReservationV2.getReceiptNo()) && t.a(gn(), ticketReservationV2.gn()) && t.a(en(), ticketReservationV2.en()) && t.a(Zm(), ticketReservationV2.Zm()) && t.a(fn(), ticketReservationV2.fn()) && getAllInclusive() == ticketReservationV2.getAllInclusive() && t.a(eh(), ticketReservationV2.eh()) && t.a(bn(), ticketReservationV2.bn()) && t.a(ln(), ticketReservationV2.ln()) && t.a(oe(), ticketReservationV2.oe()) && t.a(dn(), ticketReservationV2.dn()) && t.a(hn(), ticketReservationV2.hn()) && t.a(jn(), ticketReservationV2.jn()) && t.a(in(), ticketReservationV2.in()) && t.a(cn(), ticketReservationV2.cn()) && t.a(kn(), ticketReservationV2.kn());
    }

    public String fn() {
        return getReservationName();
    }

    @Override // P7.e
    public String getId() {
        return getId();
    }

    @Override // P7.e
    public boolean getOwner() {
        return getOwner();
    }

    public String gn() {
        return getReservationNo();
    }

    public void h0(String str) {
        this.receiptNo = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + an().hashCode()) * 31) + getReceiptNo().hashCode()) * 31) + gn().hashCode()) * 31) + en().hashCode()) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + Boolean.hashCode(getAllInclusive())) * 31) + eh().hashCode()) * 31) + bn().hashCode()) * 31) + ln().hashCode()) * 31) + (oe() == null ? 0 : oe().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (hn() == null ? 0 : hn().hashCode())) * 31) + (jn() == null ? 0 : jn().hashCode())) * 31) + in().hashCode()) * 31) + cn().hashCode()) * 31) + (kn() != null ? kn().hashCode() : 0);
    }

    public String hn() {
        return getTicketReservationPrintStatusValue();
    }

    public Date in() {
        return getUseValidStartDate();
    }

    public Boolean jn() {
        return getUsed();
    }

    public void k0(W w) {
        this.displayDates = w;
    }

    public Integer kn() {
        return getValidTermDay();
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    /* JADX INFO: renamed from: l1, reason: from getter */
    public String getEncryptTicketNo() {
        return this.encryptTicketNo;
    }

    public String ln() {
        return getVerificationValue();
    }

    public void mn(String str) {
        t.f(str, "<set-?>");
        N(str);
    }

    public String oe() {
        return getTicketName();
    }

    @Override // P7.f
    /* JADX INFO: renamed from: ra */
    public boolean getAllInclusive() {
        return getAllInclusive();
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

    public String toString() {
        return "TicketReservationV2(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + an() + ", receiptNo=" + getReceiptNo() + ", reservationNo=" + gn() + ", receiptDatetime=" + en() + ", changeReceiptDatetime=" + Zm() + ", reservationName=" + fn() + ", allInclusive=" + getAllInclusive() + ", ticketNo=" + eh() + ", encryptTicketNo=" + bn() + ", verificationValue=" + ln() + ", ticketName=" + oe() + ", openTicket=" + dn() + ", ticketReservationPrintStatusValue=" + hn() + ", used=" + jn() + ", useValidStartDate=" + in() + ", expirationDate=" + cn() + ", validTermDay=" + kn() + ")";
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

    public void w8(Boolean bool) {
        this.used = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ TicketReservationV2(String str, boolean z, String str2, W w, String str3, String str4, Date date, Date date2, String str5, boolean z2, String str6, String str7, String str8, String str9, Boolean bool, String str10, Boolean bool2, Date date3, Date date4, Integer num, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? new W() : w, (i & 16) != 0 ? "" : str3, (i & 32) != 0 ? "" : str4, (i & 64) != 0 ? new Date() : date, (i & 128) != 0 ? null : date2, (i & 256) != 0 ? null : str5, (i & 512) == 0 ? z2 : false, (i & 1024) != 0 ? "" : str6, (i & 2048) != 0 ? "" : str7, (i & 4096) == 0 ? str8 : "", (i & 8192) != 0 ? null : str9, (i & 16384) != 0 ? null : bool, (i & 32768) != 0 ? null : str10, (i & 65536) != 0 ? null : bool2, (i & 131072) != 0 ? new Date() : date3, (i & 262144) != 0 ? new Date() : date4, (i & 524288) != 0 ? null : num);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TicketReservationV2(String str, boolean z, String str2, W<RealmString> w, String str3, String str4, Date date, Date date2, String str5, boolean z2, String str6, String str7, String str8, String str9, Boolean bool, String str10, Boolean bool2, Date date3, Date date4, Integer num) {
        t.f(str, "id");
        t.f(w, "displayDates");
        t.f(str3, "receiptNo");
        t.f(str4, "reservationNo");
        t.f(date, "receiptDatetime");
        t.f(str6, "ticketNo");
        t.f(str7, "encryptTicketNo");
        t.f(str8, "verificationValue");
        t.f(date3, "useValidStartDate");
        t.f(date4, "expirationDate");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        N(str);
        I(z);
        u(str2);
        k0(w);
        h0(str3);
        Q0(str4);
        w0(date);
        B0(date2);
        F0(str5);
        E0(z2);
        H(str6);
        c1(str7);
        I4(str8);
        I1(str9);
        Rg(bool);
        a8(str10);
        w8(bool2);
        J6(date3);
        O3(date4);
        t5(num);
    }
}
