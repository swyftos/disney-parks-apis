package jp.tokyodisneyresort.portalapp.domain.data;

import O7.N;
import P7.c;
import P7.f;
import io.realm.AbstractC1490c0;
import io.realm.U3;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: ShowReservationV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\bv\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0095\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0018\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010!\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010%\"\u0004\b/\u00100R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010-\u001a\u0004\b8\u0010%\"\u0004\b9\u00100R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\f\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010-\u001a\u0004\bA\u0010%\"\u0004\bB\u00100R\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010-\u001a\u0004\bD\u0010%\"\u0004\bE\u00100R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bL\u0010G\u001a\u0004\bM\u0010I\"\u0004\bN\u0010KR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bO\u0010-\u001a\u0004\bP\u0010%\"\u0004\bQ\u00100R\"\u0010\u0012\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bR\u00102\u001a\u0004\bS\u00104\"\u0004\bT\u00106R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b[\u0010-\u001a\u0004\b\\\u0010%\"\u0004\b]\u00100R\"\u0010\u0016\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b^\u0010G\u001a\u0004\b_\u0010I\"\u0004\b`\u0010KR$\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\ba\u0010G\u001a\u0004\bb\u0010I\"\u0004\bc\u0010KR\"\u0010\u0019\u001a\u00020\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010'\"\u0004\bg\u0010hR$\u0010\u001a\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bi\u0010G\u001a\u0004\bj\u0010I\"\u0004\bk\u0010KR$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bl\u0010-\u001a\u0004\bm\u0010%\"\u0004\bn\u00100R$\u0010\u001c\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR$\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010p\u001a\u0004\bv\u0010r\"\u0004\bw\u0010tR(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bx\u0010;\u001a\u0004\by\u0010=\"\u0004\bz\u0010?R(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b{\u0010;\u001a\u0004\b|\u0010=\"\u0004\b}\u0010?R%\u0010 \u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0013\n\u0004\b~\u0010-\u001a\u0004\b\u007f\u0010%\"\u0005\b\u0080\u0001\u00100R%\u0010!\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010-\u001a\u0005\b\u0082\u0001\u0010%\"\u0005\b\u0083\u0001\u00100R&\u0010\u0087\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010-\u001a\u0005\b\u0085\u0001\u0010%\"\u0005\b\u0086\u0001\u00100R(\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010-\u001a\u0005\b\u0089\u0001\u0010%\"\u0005\b\u008a\u0001\u00100R(\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010-\u001a\u0005\b\u008d\u0001\u0010%\"\u0005\b\u008e\u0001\u00100R&\u0010\u0093\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u00102\u001a\u0005\b\u0091\u0001\u00104\"\u0005\b\u0092\u0001\u00106R&\u0010\u0097\u0001\u001a\u00020\u00188V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010e\u001a\u0005\b\u0095\u0001\u0010'\"\u0005\b\u0096\u0001\u0010hR%\u0010\u009a\u0001\u001a\u00020\u00188V@\u0016X\u0096\u000e¢\u0006\u0014\n\u0005\b\u0098\u0001\u0010e\u001a\u0004\b\u0005\u0010'\"\u0005\b\u0099\u0001\u0010hR&\u0010\u009e\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010-\u001a\u0005\b\u009c\u0001\u0010%\"\u0005\b\u009d\u0001\u00100R,\u0010¥\u0001\u001a\u00030\u009f\u00012\b\u0010 \u0001\u001a\u00030\u009f\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001¨\u0006¦\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ShowReservationV2;", "Lio/realm/c0;", "LP7/f;", "LP7/c;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "receiptNo", "reservationNo", "Ljava/util/Date;", "receiptDatetime", "changeReceiptDatetime", "reservationName", "allInclusive", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "showName", "useDate", "useDateTime", "", "seqNum", "entranceDateTime", "venue", "adultNum", "childNum", "childDetails", "seats", "seatImageUrl", "analyticsName", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/Entertainment;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ILjava/util/Date;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "rn", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "e9", "setUrl", "d", "Lio/realm/W;", "en", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "L9", "setReceiptNo", "f", "jn", "setReservationNo", "g", "Ljava/util/Date;", "hn", "()Ljava/util/Date;", "setReceiptDatetime", "(Ljava/util/Date;)V", "h", "bn", "setChangeReceiptDatetime", "i", "in", "setReservationName", "j", "ra", "setAllInclusive", "k", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "setEntertainment", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)V", "l", "nn", "setShowName", "m", "on", "setUseDate", "n", "pn", "setUseDateTime", "o", "I", "mn", "setSeqNum", "(I)V", "p", "gn", "setEntranceDateTime", "q", "qn", "setVenue", "r", "Ljava/lang/Integer;", "Zm", "()Ljava/lang/Integer;", "setAdultNum", "(Ljava/lang/Integer;)V", "s", "dn", "setChildNum", "t", "cn", "setChildDetails", "u", "ln", "setSeats", "v", "kn", "setSeatImageUrl", "w", "an", "setAnalyticsName", "x", "Ok", "setMapId", "mapId", "y", "getLatitude", "setLatitude", "latitude", "z", "getLongitude", "setLongitude", "longitude", "A", "m5", "setInsideMap", "insideMap", "B", "ne", "setIconRes", "iconRes", "C", "setSelectedIconRes", "selectedIconRes", "D", "getTitle", "setTitle", "title", "LO7/N;", "value", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ShowReservationV2 extends AbstractC1490c0 implements f, c, U3 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @p050r6.c("owner")
    private boolean owner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @p050r6.c("url")
    private String url;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @p050r6.c("displayDates")
    private W<RealmString> displayDates;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @p050r6.c("receiptNo")
    private String receiptNo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @p050r6.c("reservationNo")
    private String reservationNo;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @p050r6.c("receiptDatetime")
    private Date receiptDatetime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @p050r6.c("changeReceiptDatetime")
    private Date changeReceiptDatetime;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @p050r6.c("reservationName")
    private String reservationName;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @p050r6.c("allInclusive")
    private boolean allInclusive;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @p050r6.c("entertainment")
    private Entertainment entertainment;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @p050r6.c("showName")
    private String showName;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @p050r6.c("useDate")
    private Date useDate;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @p050r6.c("useDateTime")
    private Date useDateTime;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @p050r6.c("seqNum")
    private int seqNum;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @p050r6.c("entranceDateTime")
    private Date entranceDateTime;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @p050r6.c("venue")
    private String venue;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @p050r6.c("adultNum")
    private Integer adultNum;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @p050r6.c("childNum")
    private Integer childNum;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @p050r6.c("childDetails")
    private W<RealmString> childDetails;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @p050r6.c("seats")
    private W<RealmString> seats;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @p050r6.c("seatImageUrl")
    private String seatImageUrl;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @p050r6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private String longitude;

    /* JADX WARN: Multi-variable type inference failed */
    public ShowReservationV2() {
        this(null, false, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, null, null, null, null, null, null, 8388607, null);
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

    /* JADX INFO: renamed from: C, reason: from getter */
    public String getMapId() {
        return this.mapId;
    }

    public void C1(Integer num) {
        this.adultNum = num;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    public void E0(boolean z) {
        this.allInclusive = z;
    }

    public void F0(String str) {
        this.reservationName = str;
    }

    /* JADX INFO: renamed from: F1, reason: from getter */
    public Integer getChildNum() {
        return this.childNum;
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public Date getChangeReceiptDatetime() {
        return this.changeReceiptDatetime;
    }

    public void Gg(String str) {
        this.seatImageUrl = str;
    }

    /* JADX INFO: renamed from: Gh, reason: from getter */
    public Date getEntranceDateTime() {
        return this.entranceDateTime;
    }

    /* JADX INFO: renamed from: H1, reason: from getter */
    public Integer getAdultNum() {
        return this.adultNum;
    }

    public void I(boolean z) {
        this.owner = z;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        N parkType;
        Entertainment entertainmentFn = fn();
        return (entertainmentFn == null || (parkType = entertainmentFn.getParkType()) == null) ? N.TDL : parkType;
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

    /* JADX INFO: renamed from: O2, reason: from getter */
    public String getVenue() {
        return this.venue;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: Ok */
    public String getMapId() {
        return getId();
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public String getReservationName() {
        return this.reservationName;
    }

    public void Q0(String str) {
        this.reservationNo = str;
    }

    public void S3(String str) {
        this.venue = str;
    }

    public void W2(Entertainment entertainment) {
        this.entertainment = entertainment;
    }

    public Integer Zm() {
        return getAdultNum();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    public void a0(Date date) {
        this.useDate = date;
    }

    public String an() {
        return getAnalyticsName();
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public W getChildDetails() {
        return this.childDetails;
    }

    /* JADX INFO: renamed from: b4, reason: from getter */
    public W getSeats() {
        return this.seats;
    }

    public Date bn() {
        return getChangeReceiptDatetime();
    }

    public W<RealmString> cn() {
        return getChildDetails();
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public W getDisplayDates() {
        return this.displayDates;
    }

    /* JADX INFO: renamed from: d1, reason: from getter */
    public int getSeqNum() {
        return this.seqNum;
    }

    public Integer dn() {
        return getChildNum();
    }

    @Override // P7.e
    /* JADX INFO: renamed from: e9 */
    public String getUrl() {
        return getUrl();
    }

    public W<RealmString> en() {
        return getDisplayDates();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowReservationV2)) {
            return false;
        }
        ShowReservationV2 showReservationV2 = (ShowReservationV2) other;
        return t.a(getId(), showReservationV2.getId()) && getOwner() == showReservationV2.getOwner() && t.a(getUrl(), showReservationV2.getUrl()) && t.a(en(), showReservationV2.en()) && t.a(getReceiptNo(), showReservationV2.getReceiptNo()) && t.a(jn(), showReservationV2.jn()) && t.a(hn(), showReservationV2.hn()) && t.a(bn(), showReservationV2.bn()) && t.a(in(), showReservationV2.in()) && getAllInclusive() == showReservationV2.getAllInclusive() && t.a(fn(), showReservationV2.fn()) && t.a(nn(), showReservationV2.nn()) && t.a(on(), showReservationV2.on()) && t.a(pn(), showReservationV2.pn()) && mn() == showReservationV2.mn() && t.a(gn(), showReservationV2.gn()) && t.a(qn(), showReservationV2.qn()) && t.a(Zm(), showReservationV2.Zm()) && t.a(dn(), showReservationV2.dn()) && t.a(cn(), showReservationV2.cn()) && t.a(ln(), showReservationV2.ln()) && t.a(kn(), showReservationV2.kn()) && t.a(an(), showReservationV2.an());
    }

    public Entertainment fn() {
        return getEntertainment();
    }

    public void g1(Date date) {
        this.useDateTime = date;
    }

    @Override // P7.e
    public String getId() {
        return getId();
    }

    @Override // P7.c
    public String getLatitude() {
        Entertainment entertainmentFn = fn();
        if (entertainmentFn != null) {
            return entertainmentFn.getLatitude();
        }
        return null;
    }

    @Override // P7.c
    public String getLongitude() {
        Entertainment entertainmentFn = fn();
        if (entertainmentFn != null) {
            return entertainmentFn.getLongitude();
        }
        return null;
    }

    @Override // P7.e
    public boolean getOwner() {
        return getOwner();
    }

    @Override // P7.c
    public String getTitle() {
        String name;
        Entertainment entertainmentFn = fn();
        return (entertainmentFn == null || (name = entertainmentFn.getName()) == null) ? "" : name;
    }

    public Date gn() {
        return getEntranceDateTime();
    }

    public void h0(String str) {
        this.receiptNo = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + en().hashCode()) * 31) + getReceiptNo().hashCode()) * 31) + jn().hashCode()) * 31) + hn().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (in() == null ? 0 : in().hashCode())) * 31) + Boolean.hashCode(getAllInclusive())) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (nn() == null ? 0 : nn().hashCode())) * 31) + on().hashCode()) * 31) + (pn() == null ? 0 : pn().hashCode())) * 31) + Integer.hashCode(mn())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + (qn() == null ? 0 : qn().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + cn().hashCode()) * 31) + ln().hashCode()) * 31) + (kn() != null ? kn().hashCode() : 0)) * 31) + an().hashCode();
    }

    public Date hn() {
        return getReceiptDatetime();
    }

    public void i(String str) {
        this.title = str;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public Date getUseDate() {
        return this.useDate;
    }

    /* JADX INFO: renamed from: i1, reason: from getter */
    public Date getUseDateTime() {
        return this.useDateTime;
    }

    public void i3(String str) {
        this.showName = str;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: id */
    public int getSelectedIconRes() {
        return getAllInclusive() ? R$drawable.icon_vacation_package_05 : R$drawable.icon_showparade_02;
    }

    public String in() {
        return getReservationName();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public String jn() {
        return getReservationNo();
    }

    public void k0(W w) {
        this.displayDates = w;
    }

    public String kn() {
        return getSeatImageUrl();
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    public W<RealmString> ln() {
        return getSeats();
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getLatitude() {
        return this.latitude;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: m5 */
    public boolean getInsideMap() {
        Entertainment entertainmentFn = fn();
        if (entertainmentFn != null) {
            return entertainmentFn.getInsideMap();
        }
        return false;
    }

    public int mn() {
        return getSeqNum();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getLongitude() {
        return this.longitude;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: ne */
    public int getIconRes() {
        return getAllInclusive() ? R$drawable.icon_vacation_package_04 : R$drawable.icon_showparade_01;
    }

    public String nn() {
        return getShowName();
    }

    public void o(String str) {
        this.longitude = str;
    }

    public void o1(W w) {
        this.childDetails = w;
    }

    public Date on() {
        return getUseDate();
    }

    public void p(String str) {
        this.latitude = str;
    }

    public Date pn() {
        return getUseDateTime();
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    public void q1(int i) {
        this.seqNum = i;
    }

    /* JADX INFO: renamed from: q2, reason: from getter */
    public Entertainment getEntertainment() {
        return this.entertainment;
    }

    public String qn() {
        return getVenue();
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    @Override // P7.f
    /* JADX INFO: renamed from: ra */
    public boolean getAllInclusive() {
        return getAllInclusive();
    }

    public void rn(String str) {
        t.f(str, "<set-?>");
        N(str);
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public boolean getAllInclusive() {
        return this.allInclusive;
    }

    public void t(boolean z) {
        this.insideMap = z;
    }

    /* JADX INFO: renamed from: t0, reason: from getter */
    public String getReservationNo() {
        return this.reservationNo;
    }

    /* JADX INFO: renamed from: t3, reason: from getter */
    public String getShowName() {
        return this.showName;
    }

    @Override // P7.c
    public boolean ta() {
        return c.a.a(this);
    }

    public String toString() {
        return "ShowReservationV2(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + en() + ", receiptNo=" + getReceiptNo() + ", reservationNo=" + jn() + ", receiptDatetime=" + hn() + ", changeReceiptDatetime=" + bn() + ", reservationName=" + in() + ", allInclusive=" + getAllInclusive() + ", entertainment=" + fn() + ", showName=" + nn() + ", useDate=" + on() + ", useDateTime=" + pn() + ", seqNum=" + mn() + ", entranceDateTime=" + gn() + ", venue=" + qn() + ", adultNum=" + Zm() + ", childNum=" + dn() + ", childDetails=" + cn() + ", seats=" + ln() + ", seatImageUrl=" + kn() + ", analyticsName=" + an() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    public void um(Date date) {
        this.entranceDateTime = date;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public Date getReceiptDatetime() {
        return this.receiptDatetime;
    }

    public void v3(W w) {
        this.seats = w;
    }

    public void w0(Date date) {
        this.receiptDatetime = date;
    }

    public void x(int i) {
        this.selectedIconRes = i;
    }

    public void y(int i) {
        this.iconRes = i;
    }

    public void z(String str) {
        this.mapId = str;
    }

    public void z1(Integer num) {
        this.childNum = num;
    }

    /* JADX INFO: renamed from: zd, reason: from getter */
    public String getSeatImageUrl() {
        return this.seatImageUrl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ShowReservationV2(String str, boolean z, String str2, W w, String str3, String str4, Date date, Date date2, String str5, boolean z2, Entertainment entertainment, String str6, Date date3, Date date4, int i, Date date5, String str7, Integer num, Integer num2, W w2, W w3, String str8, String str9, int i2, k kVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? new W() : w, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? new Date() : date, (i2 & 128) != 0 ? null : date2, (i2 & 256) != 0 ? null : str5, (i2 & 512) != 0 ? false : z2, (i2 & 1024) != 0 ? null : entertainment, (i2 & 2048) != 0 ? null : str6, (i2 & 4096) != 0 ? new Date() : date3, (i2 & 8192) != 0 ? null : date4, (i2 & 16384) != 0 ? 0 : i, (i2 & 32768) != 0 ? null : date5, (i2 & 65536) != 0 ? null : str7, (i2 & 131072) != 0 ? null : num, (i2 & 262144) != 0 ? null : num2, (i2 & 524288) != 0 ? new W() : w2, (i2 & 1048576) != 0 ? new W() : w3, (i2 & 2097152) != 0 ? null : str8, (i2 & 4194304) != 0 ? "" : str9);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShowReservationV2(String str, boolean z, String str2, W<RealmString> w, String str3, String str4, Date date, Date date2, String str5, boolean z2, Entertainment entertainment, String str6, Date date3, Date date4, int i, Date date5, String str7, Integer num, Integer num2, W<RealmString> w2, W<RealmString> w3, String str8, String str9) {
        t.f(str, "id");
        t.f(w, "displayDates");
        t.f(str3, "receiptNo");
        t.f(str4, "reservationNo");
        t.f(date, "receiptDatetime");
        t.f(date3, "useDate");
        t.f(w2, "childDetails");
        t.f(w3, "seats");
        t.f(str9, "analyticsName");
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
        W2(entertainment);
        i3(str6);
        a0(date3);
        g1(date4);
        q1(i);
        um(date5);
        S3(str7);
        C1(num);
        z1(num2);
        o1(w2);
        v3(w3);
        Gg(str8);
        q(str9);
        z("");
        p("");
        o("");
        i("");
    }
}
