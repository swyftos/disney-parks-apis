package jp.tokyodisneyresort.portalapp.domain.data;

import O7.N;
import O7.x0;
import io.realm.AbstractC1490c0;
import io.realm.U1;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: EntryRequestOfferHistoryV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bR\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001B\u0095\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\f\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\"\"\u0004\b3\u00104R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b5\u00101\u001a\u0004\b6\u0010\"\"\u0004\b7\u00104R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b8\u00101\u001a\u0004\b9\u0010\"\"\u0004\b:\u00104R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b;\u00101\u001a\u0004\b<\u0010\"\"\u0004\b=\u00104R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b>\u00101\u001a\u0004\b?\u0010\"\"\u0004\b@\u00104R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bA\u00101\u001a\u0004\bB\u0010\"\"\u0004\bC\u00104R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bD\u00101\u001a\u0004\bE\u0010\"\"\u0004\bF\u00104R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bM\u0010H\u001a\u0004\bN\u0010J\"\u0004\bO\u0010LR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bV\u0010Q\u001a\u0004\bW\u0010S\"\u0004\bX\u0010UR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bY\u0010H\u001a\u0004\bZ\u0010J\"\u0004\b[\u0010LR(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\\\u0010H\u001a\u0004\b]\u0010J\"\u0004\b^\u0010LR(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b_\u0010H\u001a\u0004\b`\u0010J\"\u0004\ba\u0010LR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bb\u00101\u001a\u0004\bc\u0010\"\"\u0004\bd\u00104R$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\be\u00101\u001a\u0004\bf\u0010\"\"\u0004\bg\u00104R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR$\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bn\u0010i\u001a\u0004\bo\u0010k\"\u0004\bp\u0010mR$\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bq\u0010i\u001a\u0004\br\u0010k\"\u0004\bs\u0010mR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR)\u0010\u0080\u0001\u001a\u0004\u0018\u00010z2\b\u0010{\u001a\u0004\u0018\u00010z8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR/\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0081\u00012\t\u0010{\u001a\u0005\u0018\u00010\u0081\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0087\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryV2;", "Lio/realm/c0;", "", "showId", "", "parkTypeValue", "stageId", "stageNumber", "areaId", "offerId", "result", "seatBlockName", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "seats", "entitlementIds", "Ljava/util/Date;", "openAt", "curtainAt", "ticketNos", "encryptTicketNos", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryTicketInfo;", "ticketInfoList", "imageUrl", "showSeatTypeValue", "", "seatAmount", "ticketUseSeatAmount", "additionalSeatAmount", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;", "entryRequestFacility", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Lio/realm/W;Ljava/util/Date;Ljava/util/Date;Lio/realm/W;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "on", "()J", "Jn", "(J)V", "b", "Ljava/lang/String;", "in", "Dn", "(Ljava/lang/String;)V", "c", "qn", "Ln", "d", "rn", "Mn", "e", "an", "vn", "f", "gn", "An", "g", "jn", "En", "h", "ln", "Gn", "i", "Lio/realm/W;", "nn", "()Lio/realm/W;", "In", "(Lio/realm/W;)V", "j", "dn", "setEntitlementIds", "k", "Ljava/util/Date;", "hn", "()Ljava/util/Date;", "Bn", "(Ljava/util/Date;)V", "l", "bn", "wn", "m", "tn", "On", "n", "cn", "xn", "o", "sn", "Nn", "p", "fn", "zn", "q", "pn", "Kn", "r", "Ljava/lang/Integer;", "kn", "()Ljava/lang/Integer;", "Fn", "(Ljava/lang/Integer;)V", "s", "un", "setTicketUseSeatAmount", "t", "Zm", "setAdditionalSeatAmount", "u", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;", "en", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;", "yn", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;)V", "LO7/N;", "value", "K6", "()LO7/N;", "Cn", "(LO7/N;)V", "parkType", "LO7/x0;", "mn", "()LO7/x0;", "Hn", "(LO7/x0;)V", "seatType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestOfferHistoryV2 extends AbstractC1490c0 implements U1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("showId")
    private long showId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("stageId")
    private String stageId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("stageNumber")
    private String stageNumber;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("areaId")
    private String areaId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("offerId")
    private String offerId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("result")
    private String result;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("seatBlockName")
    private String seatBlockName;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("seats")
    private W<RealmString> seats;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("entitlementIds")
    private W<RealmString> entitlementIds;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @c("openAt")
    private Date openAt;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @c("curtainAt")
    private Date curtainAt;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @c("ticketNos")
    private W<RealmString> ticketNos;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @c("encryptTicketNos")
    private W<RealmString> encryptTicketNos;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @c("ticketInfoList")
    private W<EntryRequestOfferHistoryTicketInfo> ticketInfoList;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @c("seatType")
    private String showSeatTypeValue;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @c("seatAmount")
    private Integer seatAmount;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @c("ticketUseSeatAmount")
    private Integer ticketUseSeatAmount;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @c("additionalSeatAmount")
    private Integer additionalSeatAmount;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @c("entryRequestFacility")
    private EntryRequestFacilityMaster entryRequestFacility;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferHistoryV2() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    public void A9(EntryRequestFacilityMaster entryRequestFacilityMaster) {
        this.entryRequestFacility = entryRequestFacilityMaster;
    }

    /* JADX INFO: renamed from: Ac, reason: from getter */
    public W getTicketNos() {
        return this.ticketNos;
    }

    public void Al(W w) {
        this.entitlementIds = w;
    }

    public void An(String str) {
        X0(str);
    }

    public void Bn(Date date) {
        u5(date);
    }

    public void C3(String str) {
        this.seatBlockName = str;
    }

    public void Cn(N n) {
        Dn(n != null ? n.toString() : null);
    }

    public void Dn(String str) {
        l(str);
    }

    public void En(String str) {
        j3(str);
    }

    public void Fn(Integer num) {
        g3(num);
    }

    public void G3(Integer num) {
        this.additionalSeatAmount = num;
    }

    public void Gn(String str) {
        C3(str);
    }

    /* JADX INFO: renamed from: H3, reason: from getter */
    public String getSeatBlockName() {
        return this.seatBlockName;
    }

    /* JADX INFO: renamed from: H5, reason: from getter */
    public Date getCurtainAt() {
        return this.curtainAt;
    }

    public void Hn(x0 x0Var) {
        Kn(x0Var != null ? x0Var.toString() : null);
    }

    /* JADX INFO: renamed from: Ie, reason: from getter */
    public W getEntitlementIds() {
        return this.entitlementIds;
    }

    public void In(W<RealmString> w) {
        t.f(w, "<set-?>");
        v3(w);
    }

    /* JADX INFO: renamed from: J3, reason: from getter */
    public Integer getSeatAmount() {
        return this.seatAmount;
    }

    public void Jn(long j) {
        Y3(j);
    }

    public void K0(String str) {
        this.imageUrl = str;
    }

    public void K2(String str) {
        this.showSeatTypeValue = str;
    }

    public N K6() {
        for (N n : N.values()) {
            if (t.a(n.getValue(), in())) {
                return n;
            }
        }
        return null;
    }

    public void Kn(String str) {
        K2(str);
    }

    public void Ln(String str) {
        N4(str);
    }

    public void Mn(String str) {
        ci(str);
    }

    public void N4(String str) {
        this.stageId = str;
    }

    public void Nn(W<EntryRequestOfferHistoryTicketInfo> w) {
        t.f(w, "<set-?>");
        bd(w);
    }

    /* JADX INFO: renamed from: Oa, reason: from getter */
    public String getAreaId() {
        return this.areaId;
    }

    public void On(W<RealmString> w) {
        t.f(w, "<set-?>");
        rb(w);
    }

    /* JADX INFO: renamed from: T2, reason: from getter */
    public String getShowSeatTypeValue() {
        return this.showSeatTypeValue;
    }

    /* JADX INFO: renamed from: T3, reason: from getter */
    public Integer getTicketUseSeatAmount() {
        return this.ticketUseSeatAmount;
    }

    public void X0(String str) {
        this.offerId = str;
    }

    public void Y3(long j) {
        this.showId = j;
    }

    public void Y7(W w) {
        this.encryptTicketNos = w;
    }

    /* JADX INFO: renamed from: Yb, reason: from getter */
    public String getStageNumber() {
        return this.stageNumber;
    }

    public Integer Zm() {
        return getAdditionalSeatAmount();
    }

    public String an() {
        return getAreaId();
    }

    /* JADX INFO: renamed from: b4, reason: from getter */
    public W getSeats() {
        return this.seats;
    }

    public void bd(W w) {
        this.ticketInfoList = w;
    }

    public Date bn() {
        return getCurtainAt();
    }

    public void ci(String str) {
        this.stageNumber = str;
    }

    public void cj(String str) {
        this.areaId = str;
    }

    public W<RealmString> cn() {
        return getEncryptTicketNos();
    }

    /* JADX INFO: renamed from: d3, reason: from getter */
    public String getResult() {
        return this.result;
    }

    public W<RealmString> dn() {
        return getEntitlementIds();
    }

    /* JADX INFO: renamed from: e4, reason: from getter */
    public Integer getAdditionalSeatAmount() {
        return this.additionalSeatAmount;
    }

    public EntryRequestFacilityMaster en() {
        return getEntryRequestFacility();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestOfferHistoryV2)) {
            return false;
        }
        EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 = (EntryRequestOfferHistoryV2) other;
        return on() == entryRequestOfferHistoryV2.on() && t.a(in(), entryRequestOfferHistoryV2.in()) && t.a(qn(), entryRequestOfferHistoryV2.qn()) && t.a(rn(), entryRequestOfferHistoryV2.rn()) && t.a(an(), entryRequestOfferHistoryV2.an()) && t.a(gn(), entryRequestOfferHistoryV2.gn()) && t.a(jn(), entryRequestOfferHistoryV2.jn()) && t.a(ln(), entryRequestOfferHistoryV2.ln()) && t.a(nn(), entryRequestOfferHistoryV2.nn()) && t.a(dn(), entryRequestOfferHistoryV2.dn()) && t.a(hn(), entryRequestOfferHistoryV2.hn()) && t.a(bn(), entryRequestOfferHistoryV2.bn()) && t.a(tn(), entryRequestOfferHistoryV2.tn()) && t.a(cn(), entryRequestOfferHistoryV2.cn()) && t.a(sn(), entryRequestOfferHistoryV2.sn()) && t.a(fn(), entryRequestOfferHistoryV2.fn()) && t.a(pn(), entryRequestOfferHistoryV2.pn()) && t.a(kn(), entryRequestOfferHistoryV2.kn()) && t.a(un(), entryRequestOfferHistoryV2.un()) && t.a(Zm(), entryRequestOfferHistoryV2.Zm()) && t.a(en(), entryRequestOfferHistoryV2.en());
    }

    public String fn() {
        return getImageUrl();
    }

    public void g3(Integer num) {
        this.seatAmount = num;
    }

    /* JADX INFO: renamed from: gl, reason: from getter */
    public EntryRequestFacilityMaster getEntryRequestFacility() {
        return this.entryRequestFacility;
    }

    public String gn() {
        return getOfferId();
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((Long.hashCode(on()) * 31) + (in() == null ? 0 : in().hashCode())) * 31) + (qn() == null ? 0 : qn().hashCode())) * 31) + (rn() == null ? 0 : rn().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + (jn() == null ? 0 : jn().hashCode())) * 31) + (ln() == null ? 0 : ln().hashCode())) * 31) + nn().hashCode()) * 31) + dn().hashCode()) * 31) + (hn() == null ? 0 : hn().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + tn().hashCode()) * 31) + cn().hashCode()) * 31) + sn().hashCode()) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (pn() == null ? 0 : pn().hashCode())) * 31) + (kn() == null ? 0 : kn().hashCode())) * 31) + (un() == null ? 0 : un().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (en() != null ? en().hashCode() : 0);
    }

    /* JADX INFO: renamed from: hi, reason: from getter */
    public W getEncryptTicketNos() {
        return this.encryptTicketNos;
    }

    /* JADX INFO: renamed from: hj, reason: from getter */
    public W getTicketInfoList() {
        return this.ticketInfoList;
    }

    public Date hn() {
        return getOpenAt();
    }

    public void i6(Date date) {
        this.curtainAt = date;
    }

    public String in() {
        return getParkTypeValue();
    }

    public void j3(String str) {
        this.result = str;
    }

    public String jn() {
        return getResult();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    /* JADX INFO: renamed from: k4, reason: from getter */
    public Date getOpenAt() {
        return this.openAt;
    }

    public Integer kn() {
        return getSeatAmount();
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    public String ln() {
        return getSeatBlockName();
    }

    public x0 mn() {
        for (x0 x0Var : x0.values()) {
            if (t.a(x0Var.getValue(), pn())) {
                return x0Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n3, reason: from getter */
    public long getShowId() {
        return this.showId;
    }

    /* JADX INFO: renamed from: n4, reason: from getter */
    public String getStageId() {
        return this.stageId;
    }

    public W<RealmString> nn() {
        return getSeats();
    }

    public long on() {
        return getShowId();
    }

    /* JADX INFO: renamed from: p1, reason: from getter */
    public String getOfferId() {
        return this.offerId;
    }

    public String pn() {
        return getShowSeatTypeValue();
    }

    public String qn() {
        return getStageId();
    }

    public void rb(W w) {
        this.ticketNos = w;
    }

    public String rn() {
        return getStageNumber();
    }

    public W<EntryRequestOfferHistoryTicketInfo> sn() {
        return getTicketInfoList();
    }

    public W<RealmString> tn() {
        return getTicketNos();
    }

    public String toString() {
        return "EntryRequestOfferHistoryV2(showId=" + on() + ", parkTypeValue=" + in() + ", stageId=" + qn() + ", stageNumber=" + rn() + ", areaId=" + an() + ", offerId=" + gn() + ", result=" + jn() + ", seatBlockName=" + ln() + ", seats=" + nn() + ", entitlementIds=" + dn() + ", openAt=" + hn() + ", curtainAt=" + bn() + ", ticketNos=" + tn() + ", encryptTicketNos=" + cn() + ", ticketInfoList=" + sn() + ", imageUrl=" + fn() + ", showSeatTypeValue=" + pn() + ", seatAmount=" + kn() + ", ticketUseSeatAmount=" + un() + ", additionalSeatAmount=" + Zm() + ", entryRequestFacility=" + en() + ")";
    }

    public void u3(Integer num) {
        this.ticketUseSeatAmount = num;
    }

    public void u5(Date date) {
        this.openAt = date;
    }

    public Integer un() {
        return getTicketUseSeatAmount();
    }

    public void v3(W w) {
        this.seats = w;
    }

    public void vn(String str) {
        cj(str);
    }

    public void wn(Date date) {
        i6(date);
    }

    public void xn(W<RealmString> w) {
        t.f(w, "<set-?>");
        Y7(w);
    }

    public void yn(EntryRequestFacilityMaster entryRequestFacilityMaster) {
        A9(entryRequestFacilityMaster);
    }

    public void zn(String str) {
        K0(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestOfferHistoryV2(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, W w, W w2, Date date, Date date2, W w3, W w8, W w9, String str8, String str9, Integer num, Integer num2, Integer num3, EntryRequestFacilityMaster entryRequestFacilityMaster, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? new W() : w, (i & 512) != 0 ? new W() : w2, (i & 1024) != 0 ? null : date, (i & 2048) != 0 ? null : date2, (i & 4096) != 0 ? new W() : w3, (i & 8192) != 0 ? new W() : w8, (i & 16384) != 0 ? new W() : w9, (32768 & i) != 0 ? null : str8, (i & 65536) != 0 ? null : str9, (i & 131072) != 0 ? null : num, (i & 262144) != 0 ? null : num2, (i & 524288) != 0 ? null : num3, (i & 1048576) != 0 ? null : entryRequestFacilityMaster);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferHistoryV2(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, W<RealmString> w, W<RealmString> w2, Date date, Date date2, W<RealmString> w3, W<RealmString> w8, W<EntryRequestOfferHistoryTicketInfo> w9, String str8, String str9, Integer num, Integer num2, Integer num3, EntryRequestFacilityMaster entryRequestFacilityMaster) {
        t.f(w, "seats");
        t.f(w2, "entitlementIds");
        t.f(w3, "ticketNos");
        t.f(w8, "encryptTicketNos");
        t.f(w9, "ticketInfoList");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Y3(j);
        l(str);
        N4(str2);
        ci(str3);
        cj(str4);
        X0(str5);
        j3(str6);
        C3(str7);
        v3(w);
        Al(w2);
        u5(date);
        i6(date2);
        rb(w3);
        Y7(w8);
        bd(w9);
        K0(str8);
        K2(str9);
        g3(num);
        u3(num2);
        G3(num3);
        A9(entryRequestFacilityMaster);
    }
}
