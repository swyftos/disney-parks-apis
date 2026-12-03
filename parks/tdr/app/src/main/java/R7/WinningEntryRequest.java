package R7;

import O7.N;
import io.realm.W;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: renamed from: R7.h, reason: from toString */
/* JADX INFO: compiled from: WinningEntryRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bE\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002Bå\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0015\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010!R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b-\u0010!R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u0010!R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b0\u00104\"\u0004\b5\u00106R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010.\u001a\u0004\b8\u0010!\"\u0004\b9\u0010:R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010<\u001a\u0004\b1\u0010>\"\u0004\bB\u0010@R$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010.\u001a\u0004\bD\u0010!\"\u0004\bE\u0010:R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bA\u0010#\"\u0004\bH\u0010IR\"\u0010\u0012\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010G\u001a\u0004\bK\u0010#\"\u0004\bL\u0010IR\"\u0010\u0013\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010G\u001a\u0004\b)\u0010#\"\u0004\bM\u0010IR$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010.\u001a\u0004\bF\u0010!\"\u0004\bN\u0010:R(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010O\u001a\u0004\bJ\u0010P\"\u0004\bQ\u0010RR$\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010.\u001a\u0004\bC\u0010!\"\u0004\bT\u0010:R$\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010.\u001a\u0004\bU\u0010!\"\u0004\bV\u0010:R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010O\u001a\u0004\bS\u0010P\"\u0004\bW\u0010RR$\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010.\u001a\u0004\b;\u0010!\"\u0004\bX\u0010:R$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010Y\u001a\u0004\b7\u0010Z\"\u0004\b[\u0010\\R\"\u0010`\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b]\u0010.\u001a\u0004\b^\u0010!\"\u0004\b_\u0010:R\"\u0010g\u001a\u00020&8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010k\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bh\u0010.\u001a\u0004\bi\u0010!\"\u0004\bj\u0010:R(\u0010t\u001a\b\u0012\u0004\u0012\u00020m0l8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\"\u0010x\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bu\u0010.\u001a\u0004\bv\u0010!\"\u0004\bw\u0010:R\"\u0010|\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\by\u0010.\u001a\u0004\bz\u0010!\"\u0004\b{\u0010:R#\u0010\u0080\u0001\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b}\u0010<\u001a\u0004\b~\u0010>\"\u0004\b\u007f\u0010@R&\u0010\u0084\u0001\u001a\u00020&8\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010b\u001a\u0005\b\u0082\u0001\u0010d\"\u0005\b\u0083\u0001\u0010fR&\u0010\u0088\u0001\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010.\u001a\u0005\b\u0086\u0001\u0010!\"\u0005\b\u0087\u0001\u0010:R(\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010.\u001a\u0005\b\u008a\u0001\u0010!\"\u0005\b\u008b\u0001\u0010:R(\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010.\u001a\u0005\b\u008e\u0001\u0010!\"\u0005\b\u008f\u0001\u0010:R&\u0010\u0094\u0001\u001a\u00020&8\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010b\u001a\u0005\b\u0092\u0001\u0010d\"\u0005\b\u0093\u0001\u0010fR*\u0010\u009c\u0001\u001a\u00030\u0095\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R&\u0010 \u0001\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010.\u001a\u0005\b\u009e\u0001\u0010!\"\u0005\b\u009f\u0001\u0010:R&\u0010¡\u0001\u001a\u00020\u00108V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b¡\u0001\u0010G\u001a\u0005\b¢\u0001\u0010#\"\u0005\b£\u0001\u0010IR%\u0010¤\u0001\u001a\u00020\u00108V@\u0016X\u0096\u000e¢\u0006\u0014\n\u0005\b¤\u0001\u0010G\u001a\u0004\b`\u0010#\"\u0005\b¥\u0001\u0010I¨\u0006¦\u0001"}, d2 = {"LR7/h;", "LP7/f;", "LP7/c;", "", "showId", "", "stageId", "areaId", "entryGroupId", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "showName", "Ljava/util/Date;", "useDateTime", "entranceDateTime", "venue", "", "seatAmount", "ticketUseSeatAmount", "additionalSeatAmount", "seatNumberTitle", "", "seats", "seatImageUrl", "winningNote", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryTicketInfo;", "ticketInfoList", "imageUrl", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;", "entryRequestFacilityMaster", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;IIILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "l", "()J", "b", "Ljava/lang/String;", "n", "c", "d", "e", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "()Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "setEntertainment", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)V", "f", "m", "setShowName", "(Ljava/lang/String;)V", "g", "Ljava/util/Date;", "q", "()Ljava/util/Date;", "setUseDateTime", "(Ljava/util/Date;)V", "h", "setEntranceDateTime", "i", "r", "setVenue", "j", "I", "setSeatAmount", "(I)V", "k", "p", "setTicketUseSeatAmount", "setAdditionalSeatAmount", "setSeatNumberTitle", "Ljava/util/List;", "()Ljava/util/List;", "setSeats", "(Ljava/util/List;)V", "o", "setSeatImageUrl", "s", "setWinningNote", "setTicketInfoList", "setImageUrl", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;", "setEntryRequestFacilityMaster", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;)V", "t", "getId", "setId", "id", "u", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "owner", "v", "e9", "setUrl", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "w", "Lio/realm/W;", "getDisplayDates", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "displayDates", "x", "L9", "setReceiptNo", "receiptNo", "y", "getReservationNo", "setReservationNo", "reservationNo", "z", "getReceiptDatetime", "setReceiptDatetime", "receiptDatetime", "A", "ra", "setAllInclusive", "allInclusive", "B", "Ok", "setMapId", "mapId", "C", "getLatitude", "setLatitude", "latitude", "D", "getLongitude", "setLongitude", "longitude", "E", "m5", "setInsideMap", "insideMap", "LO7/N;", "F", "LO7/N;", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "G", "getTitle", "setTitle", "title", "iconRes", "ne", "setIconRes", "selectedIconRes", "setSelectedIconRes", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WinningEntryRequest implements P7.f, P7.c {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean allInclusive;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private N parkType;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long showId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String stageId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String areaId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String entryGroupId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private Entertainment entertainment;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private String showName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private Date useDateTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private Date entranceDateTime;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private String venue;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private int seatAmount;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private int ticketUseSeatAmount;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private int additionalSeatAmount;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private String seatNumberTitle;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private List<String> seats;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private String seatImageUrl;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private String winningNote;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    private List<? extends EntryRequestOfferHistoryTicketInfo> ticketInfoList;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    private String imageUrl;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    private EntryRequestFacilityMaster entryRequestFacilityMaster;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private boolean owner;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private String url;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private W<RealmString> displayDates;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private String receiptNo;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private String reservationNo;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private Date receiptDatetime;

    public WinningEntryRequest() {
        this(0L, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, null, null, 524287, null);
    }

    @Override // P7.c
    /* JADX INFO: renamed from: K6, reason: from getter */
    public N getParkType() {
        return this.parkType;
    }

    @Override // P7.f
    /* JADX INFO: renamed from: L9, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: Ok, reason: from getter */
    public String getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getAdditionalSeatAmount() {
        return this.additionalSeatAmount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAreaId() {
        return this.areaId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Entertainment getEntertainment() {
        return this.entertainment;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Date getEntranceDateTime() {
        return this.entranceDateTime;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getEntryGroupId() {
        return this.entryGroupId;
    }

    @Override // P7.e
    /* JADX INFO: renamed from: e9, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WinningEntryRequest)) {
            return false;
        }
        WinningEntryRequest winningEntryRequest = (WinningEntryRequest) other;
        return this.showId == winningEntryRequest.showId && t.a(this.stageId, winningEntryRequest.stageId) && t.a(this.areaId, winningEntryRequest.areaId) && t.a(this.entryGroupId, winningEntryRequest.entryGroupId) && t.a(this.entertainment, winningEntryRequest.entertainment) && t.a(this.showName, winningEntryRequest.showName) && t.a(this.useDateTime, winningEntryRequest.useDateTime) && t.a(this.entranceDateTime, winningEntryRequest.entranceDateTime) && t.a(this.venue, winningEntryRequest.venue) && this.seatAmount == winningEntryRequest.seatAmount && this.ticketUseSeatAmount == winningEntryRequest.ticketUseSeatAmount && this.additionalSeatAmount == winningEntryRequest.additionalSeatAmount && t.a(this.seatNumberTitle, winningEntryRequest.seatNumberTitle) && t.a(this.seats, winningEntryRequest.seats) && t.a(this.seatImageUrl, winningEntryRequest.seatImageUrl) && t.a(this.winningNote, winningEntryRequest.winningNote) && t.a(this.ticketInfoList, winningEntryRequest.ticketInfoList) && t.a(this.imageUrl, winningEntryRequest.imageUrl) && t.a(this.entryRequestFacilityMaster, winningEntryRequest.entryRequestFacilityMaster);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final EntryRequestFacilityMaster getEntryRequestFacilityMaster() {
        return this.entryRequestFacilityMaster;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Override // P7.e
    public String getId() {
        return this.id;
    }

    @Override // P7.c
    public String getLatitude() {
        return this.latitude;
    }

    @Override // P7.c
    public String getLongitude() {
        return this.longitude;
    }

    @Override // P7.e
    public boolean getOwner() {
        return this.owner;
    }

    @Override // P7.c
    public String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getSeatAmount() {
        return this.seatAmount;
    }

    public int hashCode() {
        int iHashCode = ((((((Long.hashCode(this.showId) * 31) + this.stageId.hashCode()) * 31) + this.areaId.hashCode()) * 31) + this.entryGroupId.hashCode()) * 31;
        Entertainment entertainment = this.entertainment;
        int iHashCode2 = (iHashCode + (entertainment == null ? 0 : entertainment.hashCode())) * 31;
        String str = this.showName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Date date = this.useDateTime;
        int iHashCode4 = (iHashCode3 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.entranceDateTime;
        int iHashCode5 = (iHashCode4 + (date2 == null ? 0 : date2.hashCode())) * 31;
        String str2 = this.venue;
        int iHashCode6 = (((((((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.seatAmount)) * 31) + Integer.hashCode(this.ticketUseSeatAmount)) * 31) + Integer.hashCode(this.additionalSeatAmount)) * 31;
        String str3 = this.seatNumberTitle;
        int iHashCode7 = (((iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.seats.hashCode()) * 31;
        String str4 = this.seatImageUrl;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.winningNote;
        int iHashCode9 = (((iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.ticketInfoList.hashCode()) * 31;
        String str6 = this.imageUrl;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        EntryRequestFacilityMaster entryRequestFacilityMaster = this.entryRequestFacilityMaster;
        return iHashCode10 + (entryRequestFacilityMaster != null ? entryRequestFacilityMaster.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getSeatImageUrl() {
        return this.seatImageUrl;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: id */
    public int getSelectedIconRes() {
        return getAllInclusive() ? R$drawable.icon_vacation_package_05 : R$drawable.icon_showparade_02;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getSeatNumberTitle() {
        return this.seatNumberTitle;
    }

    public final List<String> k() {
        return this.seats;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getShowId() {
        return this.showId;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getShowName() {
        return this.showName;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: m5, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getStageId() {
        return this.stageId;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: ne */
    public int getIconRes() {
        return getAllInclusive() ? R$drawable.icon_vacation_package_04 : R$drawable.icon_showparade_01;
    }

    public final List<EntryRequestOfferHistoryTicketInfo> o() {
        return this.ticketInfoList;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getTicketUseSeatAmount() {
        return this.ticketUseSeatAmount;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Date getUseDateTime() {
        return this.useDateTime;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getVenue() {
        return this.venue;
    }

    @Override // P7.f
    /* JADX INFO: renamed from: ra, reason: from getter */
    public boolean getAllInclusive() {
        return this.allInclusive;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getWinningNote() {
        return this.winningNote;
    }

    @Override // P7.c
    public boolean ta() {
        return P7.c.a.a(this);
    }

    public String toString() {
        return "WinningEntryRequest(showId=" + this.showId + ", stageId=" + this.stageId + ", areaId=" + this.areaId + ", entryGroupId=" + this.entryGroupId + ", entertainment=" + this.entertainment + ", showName=" + this.showName + ", useDateTime=" + this.useDateTime + ", entranceDateTime=" + this.entranceDateTime + ", venue=" + this.venue + ", seatAmount=" + this.seatAmount + ", ticketUseSeatAmount=" + this.ticketUseSeatAmount + ", additionalSeatAmount=" + this.additionalSeatAmount + ", seatNumberTitle=" + this.seatNumberTitle + ", seats=" + this.seats + ", seatImageUrl=" + this.seatImageUrl + ", winningNote=" + this.winningNote + ", ticketInfoList=" + this.ticketInfoList + ", imageUrl=" + this.imageUrl + ", entryRequestFacilityMaster=" + this.entryRequestFacilityMaster + ")";
    }

    public WinningEntryRequest(long j, String str, String str2, String str3, Entertainment entertainment, String str4, Date date, Date date2, String str5, int i, int i2, int i3, String str6, List<String> list, String str7, String str8, List<? extends EntryRequestOfferHistoryTicketInfo> list2, String str9, EntryRequestFacilityMaster entryRequestFacilityMaster) {
        String name;
        N parkType;
        t.f(str, "stageId");
        t.f(str2, "areaId");
        t.f(str3, "entryGroupId");
        t.f(list, "seats");
        t.f(list2, "ticketInfoList");
        this.showId = j;
        this.stageId = str;
        this.areaId = str2;
        this.entryGroupId = str3;
        this.entertainment = entertainment;
        this.showName = str4;
        this.useDateTime = date;
        this.entranceDateTime = date2;
        this.venue = str5;
        this.seatAmount = i;
        this.ticketUseSeatAmount = i2;
        this.additionalSeatAmount = i3;
        this.seatNumberTitle = str6;
        this.seats = list;
        this.seatImageUrl = str7;
        this.winningNote = str8;
        this.ticketInfoList = list2;
        this.imageUrl = str9;
        this.entryRequestFacilityMaster = entryRequestFacilityMaster;
        String str10 = "";
        this.id = "";
        this.displayDates = new W<>();
        this.receiptNo = "";
        this.reservationNo = "";
        this.receiptDatetime = new Date(0L);
        this.mapId = str3 + "WinningEntryRequest";
        Entertainment entertainment2 = this.entertainment;
        this.latitude = entertainment2 != null ? entertainment2.getLatitude() : null;
        Entertainment entertainment3 = this.entertainment;
        this.longitude = entertainment3 != null ? entertainment3.getLongitude() : null;
        Entertainment entertainment4 = this.entertainment;
        this.insideMap = entertainment4 != null ? entertainment4.getInsideMap() : false;
        Entertainment entertainment5 = this.entertainment;
        this.parkType = (entertainment5 == null || (parkType = entertainment5.getParkType()) == null) ? N.TDL : parkType;
        Entertainment entertainment6 = this.entertainment;
        if (entertainment6 != null && (name = entertainment6.getName()) != null) {
            str10 = name;
        }
        this.title = str10;
    }

    public /* synthetic */ WinningEntryRequest(long j, String str, String str2, String str3, Entertainment entertainment, String str4, Date date, Date date2, String str5, int i, int i2, int i3, String str6, List list, String str7, String str8, List list2, String str9, EntryRequestFacilityMaster entryRequestFacilityMaster, int i4, k kVar) {
        this((i4 & 1) != 0 ? 0L : j, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? "" : str2, (i4 & 8) == 0 ? str3 : "", (i4 & 16) != 0 ? null : entertainment, (i4 & 32) != 0 ? null : str4, (i4 & 64) != 0 ? null : date, (i4 & 128) != 0 ? null : date2, (i4 & 256) != 0 ? null : str5, (i4 & 512) != 0 ? 0 : i, (i4 & 1024) != 0 ? 0 : i2, (i4 & 2048) == 0 ? i3 : 0, (i4 & 4096) != 0 ? null : str6, (i4 & 8192) != 0 ? q.k() : list, (i4 & 16384) != 0 ? null : str7, (32768 & i4) != 0 ? null : str8, (i4 & 65536) != 0 ? q.k() : list2, (i4 & 131072) != 0 ? null : str9, (i4 & 262144) != 0 ? null : entryRequestFacilityMaster);
    }
}
