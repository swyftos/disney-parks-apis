package jp.tokyodisneyresort.portalapp.domain.data;

import L7.N;
import L7.x0;
import io.realm.AbstractC3465c0;
import io.realm.V1;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: EntryRequestOfferHistoryV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bR\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001B\u0095\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\f\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\"\"\u0004\b3\u00104R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b5\u00101\u001a\u0004\b6\u0010\"\"\u0004\b7\u00104R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b8\u00101\u001a\u0004\b9\u0010\"\"\u0004\b:\u00104R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b;\u00101\u001a\u0004\b<\u0010\"\"\u0004\b=\u00104R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b>\u00101\u001a\u0004\b?\u0010\"\"\u0004\b@\u00104R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bA\u00101\u001a\u0004\bB\u0010\"\"\u0004\bC\u00104R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bD\u00101\u001a\u0004\bE\u0010\"\"\u0004\bF\u00104R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bM\u0010H\u001a\u0004\bN\u0010J\"\u0004\bO\u0010LR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bV\u0010Q\u001a\u0004\bW\u0010S\"\u0004\bX\u0010UR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bY\u0010H\u001a\u0004\bZ\u0010J\"\u0004\b[\u0010LR(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\\\u0010H\u001a\u0004\b]\u0010J\"\u0004\b^\u0010LR(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b_\u0010H\u001a\u0004\b`\u0010J\"\u0004\ba\u0010LR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bb\u00101\u001a\u0004\bc\u0010\"\"\u0004\bd\u00104R$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\be\u00101\u001a\u0004\bf\u0010\"\"\u0004\bg\u00104R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR$\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bn\u0010i\u001a\u0004\bo\u0010k\"\u0004\bp\u0010mR$\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bq\u0010i\u001a\u0004\br\u0010k\"\u0004\bs\u0010mR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR)\u0010\u0080\u0001\u001a\u0004\u0018\u00010z2\b\u0010{\u001a\u0004\u0018\u00010z8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR/\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0081\u00012\t\u0010{\u001a\u0005\u0018\u00010\u0081\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0087\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryV2;", "Lio/realm/c0;", "", "showId", "", "parkTypeValue", "stageId", "stageNumber", "areaId", "offerId", "result", "seatBlockName", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "seats", "entitlementIds", "Ljava/util/Date;", "openAt", "curtainAt", "ticketNos", "encryptTicketNos", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryTicketInfo;", "ticketInfoList", "imageUrl", "showSeatTypeValue", "", "seatAmount", "ticketUseSeatAmount", "additionalSeatAmount", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;", "entryRequestFacility", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Lio/realm/W;Ljava/util/Date;Ljava/util/Date;Lio/realm/W;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "Un", "()J", "qo", "(J)V", "b", "Ljava/lang/String;", "On", "ko", "(Ljava/lang/String;)V", "c", "Wn", "so", "d", "Xn", "to", "e", "Gn", "bo", "f", "Mn", "ho", "g", "Pn", "lo", "h", "Rn", "no", "i", "Lio/realm/W;", "Tn", "()Lio/realm/W;", "po", "(Lio/realm/W;)V", "j", "Jn", "setEntitlementIds", "k", "Ljava/util/Date;", "Nn", "()Ljava/util/Date;", "io", "(Ljava/util/Date;)V", "l", "Hn", "co", "m", "Zn", "vo", "n", "In", "eo", "o", "Yn", "uo", "p", "Ln", "go", "q", "Vn", "ro", "r", "Ljava/lang/Integer;", "Qn", "()Ljava/lang/Integer;", "mo", "(Ljava/lang/Integer;)V", "s", "ao", "setTicketUseSeatAmount", "t", "Fn", "setAdditionalSeatAmount", "u", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;", "Kn", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;", "fo", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;)V", "LL7/N;", "value", "K6", "()LL7/N;", "jo", "(LL7/N;)V", "parkType", "LL7/x0;", "Sn", "()LL7/x0;", "oo", "(LL7/x0;)V", "seatType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestOfferHistoryV2 extends AbstractC3465c0 implements V1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("showId")
    private long showId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("stageId")
    private String stageId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("stageNumber")
    private String stageNumber;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("areaId")
    private String areaId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("offerId")
    private String offerId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("result")
    private String result;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("seatBlockName")
    private String seatBlockName;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("seats")
    private W<RealmString> seats;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("entitlementIds")
    private W<RealmString> entitlementIds;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @c("openAt")
    private Date openAt;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @c("curtainAt")
    private Date curtainAt;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @c("ticketNos")
    private W<RealmString> ticketNos;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @c("encryptTicketNos")
    private W<RealmString> encryptTicketNos;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @c("ticketInfoList")
    private W<EntryRequestOfferHistoryTicketInfo> ticketInfoList;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @c("seatType")
    private String showSeatTypeValue;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @c("seatAmount")
    private Integer seatAmount;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @c("ticketUseSeatAmount")
    private Integer ticketUseSeatAmount;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @c("additionalSeatAmount")
    private Integer additionalSeatAmount;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @c("entryRequestFacility")
    private EntryRequestFacilityMaster entryRequestFacility;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferHistoryV2() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    public void Bb(W w10) {
        this.ticketNos = w10;
    }

    public void C3(String str) {
        this.seatBlockName = str;
    }

    public void Cj(String str) {
        this.areaId = str;
    }

    /* JADX INFO: renamed from: Ei, reason: from getter */
    public W getEncryptTicketNos() {
        return this.encryptTicketNos;
    }

    public Integer Fn() {
        return getAdditionalSeatAmount();
    }

    public void G3(Integer num) {
        this.additionalSeatAmount = num;
    }

    public String Gn() {
        return getAreaId();
    }

    /* JADX INFO: renamed from: H3, reason: from getter */
    public String getSeatBlockName() {
        return this.seatBlockName;
    }

    /* JADX INFO: renamed from: H5, reason: from getter */
    public Date getCurtainAt() {
        return this.curtainAt;
    }

    public void H9(EntryRequestFacilityMaster entryRequestFacilityMaster) {
        this.entryRequestFacility = entryRequestFacilityMaster;
    }

    /* JADX INFO: renamed from: Hj, reason: from getter */
    public W getTicketInfoList() {
        return this.ticketInfoList;
    }

    public Date Hn() {
        return getCurtainAt();
    }

    /* JADX INFO: renamed from: Il, reason: from getter */
    public EntryRequestFacilityMaster getEntryRequestFacility() {
        return this.entryRequestFacility;
    }

    public W<RealmString> In() {
        return getEncryptTicketNos();
    }

    /* JADX INFO: renamed from: J3, reason: from getter */
    public Integer getSeatAmount() {
        return this.seatAmount;
    }

    public W<RealmString> Jn() {
        return getEntitlementIds();
    }

    public void K0(String str) {
        this.imageUrl = str;
    }

    public void K2(String str) {
        this.showSeatTypeValue = str;
    }

    public N K6() {
        for (N n10 : N.values()) {
            if (C4448t.a(n10.getValue(), On())) {
                return n10;
            }
        }
        return null;
    }

    public EntryRequestFacilityMaster Kn() {
        return getEntryRequestFacility();
    }

    public String Ln() {
        return getImageUrl();
    }

    public String Mn() {
        return getOfferId();
    }

    public void N4(String str) {
        this.stageId = str;
    }

    /* JADX INFO: renamed from: Nc, reason: from getter */
    public W getTicketNos() {
        return this.ticketNos;
    }

    public Date Nn() {
        return getOpenAt();
    }

    public String On() {
        return getParkTypeValue();
    }

    public String Pn() {
        return getResult();
    }

    public Integer Qn() {
        return getSeatAmount();
    }

    public String Rn() {
        return getSeatBlockName();
    }

    public x0 Sn() {
        for (x0 x0Var : x0.values()) {
            if (C4448t.a(x0Var.getValue(), Vn())) {
                return x0Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: T2, reason: from getter */
    public String getShowSeatTypeValue() {
        return this.showSeatTypeValue;
    }

    /* JADX INFO: renamed from: T3, reason: from getter */
    public Integer getTicketUseSeatAmount() {
        return this.ticketUseSeatAmount;
    }

    public W<RealmString> Tn() {
        return getSeats();
    }

    public long Un() {
        return getShowId();
    }

    public String Vn() {
        return getShowSeatTypeValue();
    }

    public String Wn() {
        return getStageId();
    }

    public void X0(String str) {
        this.offerId = str;
    }

    public String Xn() {
        return getStageNumber();
    }

    public void Y3(long j10) {
        this.showId = j10;
    }

    /* JADX INFO: renamed from: Ya, reason: from getter */
    public String getAreaId() {
        return this.areaId;
    }

    /* JADX INFO: renamed from: Ye, reason: from getter */
    public W getEntitlementIds() {
        return this.entitlementIds;
    }

    public W<EntryRequestOfferHistoryTicketInfo> Yn() {
        return getTicketInfoList();
    }

    public W<RealmString> Zn() {
        return getTicketNos();
    }

    public Integer ao() {
        return getTicketUseSeatAmount();
    }

    /* JADX INFO: renamed from: b4, reason: from getter */
    public W getSeats() {
        return this.seats;
    }

    public void b8(W w10) {
        this.encryptTicketNos = w10;
    }

    public void bo(String str) {
        Cj(str);
    }

    public void co(Date date) {
        i6(date);
    }

    /* JADX INFO: renamed from: d3, reason: from getter */
    public String getResult() {
        return this.result;
    }

    public void dm(W w10) {
        this.entitlementIds = w10;
    }

    /* JADX INFO: renamed from: e4, reason: from getter */
    public Integer getAdditionalSeatAmount() {
        return this.additionalSeatAmount;
    }

    public void eo(W<RealmString> w10) {
        C4448t.f(w10, "<set-?>");
        b8(w10);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestOfferHistoryV2)) {
            return false;
        }
        EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 = (EntryRequestOfferHistoryV2) other;
        return Un() == entryRequestOfferHistoryV2.Un() && C4448t.a(On(), entryRequestOfferHistoryV2.On()) && C4448t.a(Wn(), entryRequestOfferHistoryV2.Wn()) && C4448t.a(Xn(), entryRequestOfferHistoryV2.Xn()) && C4448t.a(Gn(), entryRequestOfferHistoryV2.Gn()) && C4448t.a(Mn(), entryRequestOfferHistoryV2.Mn()) && C4448t.a(Pn(), entryRequestOfferHistoryV2.Pn()) && C4448t.a(Rn(), entryRequestOfferHistoryV2.Rn()) && C4448t.a(Tn(), entryRequestOfferHistoryV2.Tn()) && C4448t.a(Jn(), entryRequestOfferHistoryV2.Jn()) && C4448t.a(Nn(), entryRequestOfferHistoryV2.Nn()) && C4448t.a(Hn(), entryRequestOfferHistoryV2.Hn()) && C4448t.a(Zn(), entryRequestOfferHistoryV2.Zn()) && C4448t.a(In(), entryRequestOfferHistoryV2.In()) && C4448t.a(Yn(), entryRequestOfferHistoryV2.Yn()) && C4448t.a(Ln(), entryRequestOfferHistoryV2.Ln()) && C4448t.a(Vn(), entryRequestOfferHistoryV2.Vn()) && C4448t.a(Qn(), entryRequestOfferHistoryV2.Qn()) && C4448t.a(ao(), entryRequestOfferHistoryV2.ao()) && C4448t.a(Fn(), entryRequestOfferHistoryV2.Fn()) && C4448t.a(Kn(), entryRequestOfferHistoryV2.Kn());
    }

    public void fo(EntryRequestFacilityMaster entryRequestFacilityMaster) {
        H9(entryRequestFacilityMaster);
    }

    public void g3(Integer num) {
        this.seatAmount = num;
    }

    public void go(String str) {
        K0(str);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((Long.hashCode(Un()) * 31) + (On() == null ? 0 : On().hashCode())) * 31) + (Wn() == null ? 0 : Wn().hashCode())) * 31) + (Xn() == null ? 0 : Xn().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (Pn() == null ? 0 : Pn().hashCode())) * 31) + (Rn() == null ? 0 : Rn().hashCode())) * 31) + Tn().hashCode()) * 31) + Jn().hashCode()) * 31) + (Nn() == null ? 0 : Nn().hashCode())) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + Zn().hashCode()) * 31) + In().hashCode()) * 31) + Yn().hashCode()) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (Vn() == null ? 0 : Vn().hashCode())) * 31) + (Qn() == null ? 0 : Qn().hashCode())) * 31) + (ao() == null ? 0 : ao().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Kn() != null ? Kn().hashCode() : 0);
    }

    public void ho(String str) {
        X0(str);
    }

    public void i6(Date date) {
        this.curtainAt = date;
    }

    public void io(Date date) {
        u5(date);
    }

    public void j3(String str) {
        this.result = str;
    }

    /* JADX INFO: renamed from: jc, reason: from getter */
    public String getStageNumber() {
        return this.stageNumber;
    }

    public void jo(N n10) {
        ko(n10 != null ? n10.toString() : null);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    /* JADX INFO: renamed from: k4, reason: from getter */
    public Date getOpenAt() {
        return this.openAt;
    }

    public void ko(String str) {
        l(str);
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    public void lo(String str) {
        j3(str);
    }

    public void mo(Integer num) {
        g3(num);
    }

    /* JADX INFO: renamed from: n3, reason: from getter */
    public long getShowId() {
        return this.showId;
    }

    /* JADX INFO: renamed from: n4, reason: from getter */
    public String getStageId() {
        return this.stageId;
    }

    public void no(String str) {
        C3(str);
    }

    public void od(W w10) {
        this.ticketInfoList = w10;
    }

    public void oo(x0 x0Var) {
        ro(x0Var != null ? x0Var.toString() : null);
    }

    /* JADX INFO: renamed from: p1, reason: from getter */
    public String getOfferId() {
        return this.offerId;
    }

    public void po(W<RealmString> w10) {
        C4448t.f(w10, "<set-?>");
        v3(w10);
    }

    public void qo(long j10) {
        Y3(j10);
    }

    public void ro(String str) {
        K2(str);
    }

    public void so(String str) {
        N4(str);
    }

    public void to(String str) {
        yi(str);
    }

    public String toString() {
        return "EntryRequestOfferHistoryV2(showId=" + Un() + ", parkTypeValue=" + On() + ", stageId=" + Wn() + ", stageNumber=" + Xn() + ", areaId=" + Gn() + ", offerId=" + Mn() + ", result=" + Pn() + ", seatBlockName=" + Rn() + ", seats=" + Tn() + ", entitlementIds=" + Jn() + ", openAt=" + Nn() + ", curtainAt=" + Hn() + ", ticketNos=" + Zn() + ", encryptTicketNos=" + In() + ", ticketInfoList=" + Yn() + ", imageUrl=" + Ln() + ", showSeatTypeValue=" + Vn() + ", seatAmount=" + Qn() + ", ticketUseSeatAmount=" + ao() + ", additionalSeatAmount=" + Fn() + ", entryRequestFacility=" + Kn() + ")";
    }

    public void u3(Integer num) {
        this.ticketUseSeatAmount = num;
    }

    public void u5(Date date) {
        this.openAt = date;
    }

    public void uo(W<EntryRequestOfferHistoryTicketInfo> w10) {
        C4448t.f(w10, "<set-?>");
        od(w10);
    }

    public void v3(W w10) {
        this.seats = w10;
    }

    public void vo(W<RealmString> w10) {
        C4448t.f(w10, "<set-?>");
        Bb(w10);
    }

    public void yi(String str) {
        this.stageNumber = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestOfferHistoryV2(long j10, String str, String str2, String str3, String str4, String str5, String str6, String str7, W w10, W w11, Date date, Date date2, W w12, W w13, W w14, String str8, String str9, Integer num, Integer num2, Integer num3, EntryRequestFacilityMaster entryRequestFacilityMaster, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? new W() : w10, (i10 & 512) != 0 ? new W() : w11, (i10 & 1024) != 0 ? null : date, (i10 & 2048) != 0 ? null : date2, (i10 & 4096) != 0 ? new W() : w12, (i10 & 8192) != 0 ? new W() : w13, (i10 & 16384) != 0 ? new W() : w14, (32768 & i10) != 0 ? null : str8, (i10 & 65536) != 0 ? null : str9, (i10 & 131072) != 0 ? null : num, (i10 & 262144) != 0 ? null : num2, (i10 & 524288) != 0 ? null : num3, (i10 & 1048576) != 0 ? null : entryRequestFacilityMaster);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferHistoryV2(long j10, String str, String str2, String str3, String str4, String str5, String str6, String str7, W<RealmString> seats, W<RealmString> entitlementIds, Date date, Date date2, W<RealmString> ticketNos, W<RealmString> encryptTicketNos, W<EntryRequestOfferHistoryTicketInfo> ticketInfoList, String str8, String str9, Integer num, Integer num2, Integer num3, EntryRequestFacilityMaster entryRequestFacilityMaster) {
        C4448t.f(seats, "seats");
        C4448t.f(entitlementIds, "entitlementIds");
        C4448t.f(ticketNos, "ticketNos");
        C4448t.f(encryptTicketNos, "encryptTicketNos");
        C4448t.f(ticketInfoList, "ticketInfoList");
        if (this instanceof o) {
            ((o) this).jj();
        }
        Y3(j10);
        l(str);
        N4(str2);
        yi(str3);
        Cj(str4);
        X0(str5);
        j3(str6);
        C3(str7);
        v3(seats);
        dm(entitlementIds);
        u5(date);
        i6(date2);
        Bb(ticketNos);
        b8(encryptTicketNos);
        od(ticketInfoList);
        K0(str8);
        K2(str9);
        g3(num);
        u3(num2);
        G3(num3);
        H9(entryRequestFacilityMaster);
    }
}
