package jp.tokyodisneyresort.portalapp.domain.data;

import L7.N;
import M7.c;
import M7.f;
import io.realm.AbstractC3465c0;
import io.realm.W;
import io.realm.Y3;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ShowReservationV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\bw\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0095\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0018\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010!\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010%\"\u0004\b/\u00100R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010-\u001a\u0004\b8\u0010%\"\u0004\b9\u00100R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\f\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010-\u001a\u0004\bA\u0010%\"\u0004\bB\u00100R\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010-\u001a\u0004\bD\u0010%\"\u0004\bE\u00100R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bL\u0010G\u001a\u0004\bM\u0010I\"\u0004\bN\u0010KR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bO\u0010-\u001a\u0004\bP\u0010%\"\u0004\bQ\u00100R\"\u0010\u0012\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bR\u00102\u001a\u0004\bS\u00104\"\u0004\bT\u00106R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b[\u0010-\u001a\u0004\b\\\u0010%\"\u0004\b]\u00100R\"\u0010\u0016\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b^\u0010G\u001a\u0004\b_\u0010I\"\u0004\b`\u0010KR$\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\ba\u0010G\u001a\u0004\bb\u0010I\"\u0004\bc\u0010KR\"\u0010\u0019\u001a\u00020\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010'\"\u0004\bg\u0010hR$\u0010\u001a\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bi\u0010G\u001a\u0004\bj\u0010I\"\u0004\bk\u0010KR$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bl\u0010-\u001a\u0004\bm\u0010%\"\u0004\bn\u00100R$\u0010\u001c\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR$\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010p\u001a\u0004\bv\u0010r\"\u0004\bw\u0010tR(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bx\u0010;\u001a\u0004\by\u0010=\"\u0004\bz\u0010?R(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b{\u0010;\u001a\u0004\b|\u0010=\"\u0004\b}\u0010?R%\u0010 \u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0013\n\u0004\b~\u0010-\u001a\u0004\b\u007f\u0010%\"\u0005\b\u0080\u0001\u00100R%\u0010!\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010-\u001a\u0005\b\u0082\u0001\u0010%\"\u0005\b\u0083\u0001\u00100R&\u0010\u0087\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010-\u001a\u0005\b\u0085\u0001\u0010%\"\u0005\b\u0086\u0001\u00100R(\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010-\u001a\u0005\b\u0089\u0001\u0010%\"\u0005\b\u008a\u0001\u00100R(\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010-\u001a\u0005\b\u008d\u0001\u0010%\"\u0005\b\u008e\u0001\u00100R&\u0010\u0093\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u00102\u001a\u0005\b\u0091\u0001\u00104\"\u0005\b\u0092\u0001\u00106R&\u0010\u0097\u0001\u001a\u00020\u00188V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010e\u001a\u0005\b\u0095\u0001\u0010'\"\u0005\b\u0096\u0001\u0010hR&\u0010\u009b\u0001\u001a\u00020\u00188V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010e\u001a\u0005\b\u0099\u0001\u0010'\"\u0005\b\u009a\u0001\u0010hR&\u0010\u009f\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010-\u001a\u0005\b\u009d\u0001\u0010%\"\u0005\b\u009e\u0001\u00100R,\u0010¦\u0001\u001a\u00030 \u00012\b\u0010¡\u0001\u001a\u00030 \u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001¨\u0006§\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ShowReservationV2;", "Lio/realm/c0;", "LM7/f;", "LM7/c;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "receiptNo", "reservationNo", "Ljava/util/Date;", "receiptDatetime", "changeReceiptDatetime", "reservationName", "allInclusive", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "showName", "useDate", "useDateTime", "", "seqNum", "entranceDateTime", "venue", "adultNum", "childNum", "childDetails", "seats", "seatImageUrl", "analyticsName", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/Entertainment;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ILjava/util/Date;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "Xn", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "i9", "setUrl", "d", "Lio/realm/W;", "Kn", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "S9", "setReceiptNo", "f", "Pn", "setReservationNo", "g", "Ljava/util/Date;", "Nn", "()Ljava/util/Date;", "setReceiptDatetime", "(Ljava/util/Date;)V", "h", "Hn", "setChangeReceiptDatetime", "i", "On", "setReservationName", "j", "za", "setAllInclusive", "k", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "Ln", "()Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "setEntertainment", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)V", "l", "Tn", "setShowName", "m", "Un", "setUseDate", "n", "Vn", "setUseDateTime", "o", "I", "Sn", "setSeqNum", "(I)V", "p", "Mn", "setEntranceDateTime", "q", "Wn", "setVenue", "r", "Ljava/lang/Integer;", "Fn", "()Ljava/lang/Integer;", "setAdultNum", "(Ljava/lang/Integer;)V", "s", "Jn", "setChildNum", "t", "In", "setChildDetails", "u", "Rn", "setSeats", "v", "Qn", "setSeatImageUrl", "w", "Gn", "setAnalyticsName", "x", "pl", "setMapId", "mapId", "y", "getLatitude", "setLatitude", "latitude", "z", "getLongitude", "setLongitude", "longitude", "A", "m5", "setInsideMap", "insideMap", "B", "Ce", "setIconRes", "iconRes", "C", "wd", "setSelectedIconRes", "selectedIconRes", "D", "getTitle", "setTitle", "title", "LL7/N;", "value", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ShowReservationV2 extends AbstractC3465c0 implements f, c, Y3 {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("owner")
    private boolean owner;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("url")
    private String url;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("displayDates")
    private W<RealmString> displayDates;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("receiptNo")
    private String receiptNo;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("reservationNo")
    private String reservationNo;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("receiptDatetime")
    private Date receiptDatetime;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("changeReceiptDatetime")
    private Date changeReceiptDatetime;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("reservationName")
    private String reservationName;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("allInclusive")
    private boolean allInclusive;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("entertainment")
    private Entertainment entertainment;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("showName")
    private String showName;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("useDate")
    private Date useDate;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("useDateTime")
    private Date useDateTime;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("seqNum")
    private int seqNum;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("entranceDateTime")
    private Date entranceDateTime;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("venue")
    private String venue;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("adultNum")
    private Integer adultNum;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("childNum")
    private Integer childNum;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("childDetails")
    private W<RealmString> childDetails;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("seats")
    private W<RealmString> seats;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("seatImageUrl")
    private String seatImageUrl;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private String longitude;

    /* JADX WARN: Multi-variable type inference failed */
    public ShowReservationV2() {
        this(null, false, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, null, null, null, null, null, null, 8388607, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public void A1(Integer num) {
        this.childNum = num;
    }

    public void B0(Date date) {
        this.changeReceiptDatetime = date;
    }

    @Override // M7.c
    public boolean Ba() {
        return c.a.a(this);
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public String getMapId() {
        return this.mapId;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: Ce */
    public int getIconRes() {
        return getAllInclusive() ? R$drawable.icon_vacation_package_04 : R$drawable.icon_showparade_01;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    public void D1(Integer num) {
        this.adultNum = num;
    }

    public void E0(boolean z10) {
        this.allInclusive = z10;
    }

    public void F0(String str) {
        this.reservationName = str;
    }

    public Integer Fn() {
        return getAdultNum();
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public Date getChangeReceiptDatetime() {
        return this.changeReceiptDatetime;
    }

    public String Gn() {
        return getAnalyticsName();
    }

    /* JADX INFO: renamed from: H1, reason: from getter */
    public Integer getChildNum() {
        return this.childNum;
    }

    public Date Hn() {
        return getChangeReceiptDatetime();
    }

    public void I(boolean z10) {
        this.owner = z10;
    }

    public W<RealmString> In() {
        return getChildDetails();
    }

    /* JADX INFO: renamed from: J1, reason: from getter */
    public Integer getAdultNum() {
        return this.adultNum;
    }

    public Integer Jn() {
        return getChildNum();
    }

    @Override // M7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        N parkType;
        Entertainment entertainmentLn = Ln();
        return (entertainmentLn == null || (parkType = entertainmentLn.getParkType()) == null) ? N.TDL : parkType;
    }

    public W<RealmString> Kn() {
        return getDisplayDates();
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    public Entertainment Ln() {
        return getEntertainment();
    }

    public Date Mn() {
        return getEntranceDateTime();
    }

    public void N(String str) {
        this.id = str;
    }

    /* JADX INFO: renamed from: Nd, reason: from getter */
    public String getSeatImageUrl() {
        return this.seatImageUrl;
    }

    public Date Nn() {
        return getReceiptDatetime();
    }

    /* JADX INFO: renamed from: O2, reason: from getter */
    public String getVenue() {
        return this.venue;
    }

    public String On() {
        return getReservationName();
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public String getReservationName() {
        return this.reservationName;
    }

    public String Pn() {
        return getReservationNo();
    }

    public void Q0(String str) {
        this.reservationNo = str;
    }

    public String Qn() {
        return getSeatImageUrl();
    }

    public W<RealmString> Rn() {
        return getSeats();
    }

    public void S3(String str) {
        this.venue = str;
    }

    @Override // M7.f
    /* JADX INFO: renamed from: S9 */
    public String getReceiptNo() {
        return getReceiptNo();
    }

    public int Sn() {
        return getSeqNum();
    }

    public String Tn() {
        return getShowName();
    }

    public Date Un() {
        return getUseDate();
    }

    public Date Vn() {
        return getUseDateTime();
    }

    public void W2(Entertainment entertainment) {
        this.entertainment = entertainment;
    }

    public String Wn() {
        return getVenue();
    }

    public void Xn(String str) {
        C4448t.f(str, "<set-?>");
        N(str);
    }

    public void Ym(Date date) {
        this.entranceDateTime = date;
    }

    public void Zg(String str) {
        this.seatImageUrl = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    public void a0(Date date) {
        this.useDate = date;
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public W getChildDetails() {
        return this.childDetails;
    }

    /* JADX INFO: renamed from: b4, reason: from getter */
    public W getSeats() {
        return this.seats;
    }

    /* JADX INFO: renamed from: ci, reason: from getter */
    public Date getEntranceDateTime() {
        return this.entranceDateTime;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public W getDisplayDates() {
        return this.displayDates;
    }

    /* JADX INFO: renamed from: d1, reason: from getter */
    public int getSeqNum() {
        return this.seqNum;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowReservationV2)) {
            return false;
        }
        ShowReservationV2 showReservationV2 = (ShowReservationV2) other;
        return C4448t.a(getId(), showReservationV2.getId()) && getOwner() == showReservationV2.getOwner() && C4448t.a(getUrl(), showReservationV2.getUrl()) && C4448t.a(Kn(), showReservationV2.Kn()) && C4448t.a(getReceiptNo(), showReservationV2.getReceiptNo()) && C4448t.a(Pn(), showReservationV2.Pn()) && C4448t.a(Nn(), showReservationV2.Nn()) && C4448t.a(Hn(), showReservationV2.Hn()) && C4448t.a(On(), showReservationV2.On()) && getAllInclusive() == showReservationV2.getAllInclusive() && C4448t.a(Ln(), showReservationV2.Ln()) && C4448t.a(Tn(), showReservationV2.Tn()) && C4448t.a(Un(), showReservationV2.Un()) && C4448t.a(Vn(), showReservationV2.Vn()) && Sn() == showReservationV2.Sn() && C4448t.a(Mn(), showReservationV2.Mn()) && C4448t.a(Wn(), showReservationV2.Wn()) && C4448t.a(Fn(), showReservationV2.Fn()) && C4448t.a(Jn(), showReservationV2.Jn()) && C4448t.a(In(), showReservationV2.In()) && C4448t.a(Rn(), showReservationV2.Rn()) && C4448t.a(Qn(), showReservationV2.Qn()) && C4448t.a(Gn(), showReservationV2.Gn());
    }

    public void g1(Date date) {
        this.useDateTime = date;
    }

    @Override // M7.e
    public String getId() {
        return getId();
    }

    @Override // M7.c
    public String getLatitude() {
        Entertainment entertainmentLn = Ln();
        if (entertainmentLn != null) {
            return entertainmentLn.getLatitude();
        }
        return null;
    }

    @Override // M7.c
    public String getLongitude() {
        Entertainment entertainmentLn = Ln();
        if (entertainmentLn != null) {
            return entertainmentLn.getLongitude();
        }
        return null;
    }

    @Override // M7.e
    public boolean getOwner() {
        return getOwner();
    }

    @Override // M7.c
    public String getTitle() {
        String name;
        Entertainment entertainmentLn = Ln();
        return (entertainmentLn == null || (name = entertainmentLn.getName()) == null) ? "" : name;
    }

    public void h(String str) {
        this.title = str;
    }

    public void h0(String str) {
        this.receiptNo = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + Kn().hashCode()) * 31) + getReceiptNo().hashCode()) * 31) + Pn().hashCode()) * 31) + Nn().hashCode()) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (On() == null ? 0 : On().hashCode())) * 31) + Boolean.hashCode(getAllInclusive())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (Tn() == null ? 0 : Tn().hashCode())) * 31) + Un().hashCode()) * 31) + (Vn() == null ? 0 : Vn().hashCode())) * 31) + Integer.hashCode(Sn())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (Wn() == null ? 0 : Wn().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + In().hashCode()) * 31) + Rn().hashCode()) * 31) + (Qn() != null ? Qn().hashCode() : 0)) * 31) + Gn().hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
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

    @Override // M7.e
    /* JADX INFO: renamed from: i9 */
    public String getUrl() {
        return getUrl();
    }

    public void k0(W w10) {
        this.displayDates = w10;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getLatitude() {
        return this.latitude;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: m5 */
    public boolean getInsideMap() {
        Entertainment entertainmentLn = Ln();
        if (entertainmentLn != null) {
            return entertainmentLn.getInsideMap();
        }
        return false;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getLongitude() {
        return this.longitude;
    }

    public void o(String str) {
        this.longitude = str;
    }

    public void o1(W w10) {
        this.childDetails = w10;
    }

    public void p(String str) {
        this.latitude = str;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: pl */
    public String getMapId() {
        return getId();
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    public void q1(int i10) {
        this.seqNum = i10;
    }

    /* JADX INFO: renamed from: q2, reason: from getter */
    public Entertainment getEntertainment() {
        return this.entertainment;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public boolean getAllInclusive() {
        return this.allInclusive;
    }

    public void t(boolean z10) {
        this.insideMap = z10;
    }

    /* JADX INFO: renamed from: t0, reason: from getter */
    public String getReservationNo() {
        return this.reservationNo;
    }

    /* JADX INFO: renamed from: t3, reason: from getter */
    public String getShowName() {
        return this.showName;
    }

    public String toString() {
        return "ShowReservationV2(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + Kn() + ", receiptNo=" + getReceiptNo() + ", reservationNo=" + Pn() + ", receiptDatetime=" + Nn() + ", changeReceiptDatetime=" + Hn() + ", reservationName=" + On() + ", allInclusive=" + getAllInclusive() + ", entertainment=" + Ln() + ", showName=" + Tn() + ", useDate=" + Un() + ", useDateTime=" + Vn() + ", seqNum=" + Sn() + ", entranceDateTime=" + Mn() + ", venue=" + Wn() + ", adultNum=" + Fn() + ", childNum=" + Jn() + ", childDetails=" + In() + ", seats=" + Rn() + ", seatImageUrl=" + Qn() + ", analyticsName=" + Gn() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public Date getReceiptDatetime() {
        return this.receiptDatetime;
    }

    public void v3(W w10) {
        this.seats = w10;
    }

    public void w0(Date date) {
        this.receiptDatetime = date;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: wd */
    public int getSelectedIconRes() {
        return getAllInclusive() ? R$drawable.icon_vacation_package_05 : R$drawable.icon_showparade_02;
    }

    public void x(int i10) {
        this.selectedIconRes = i10;
    }

    public void y(int i10) {
        this.iconRes = i10;
    }

    public void z(String str) {
        this.mapId = str;
    }

    @Override // M7.f
    /* JADX INFO: renamed from: za */
    public boolean getAllInclusive() {
        return getAllInclusive();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ShowReservationV2(String str, boolean z10, String str2, W w10, String str3, String str4, Date date, Date date2, String str5, boolean z11, Entertainment entertainment, String str6, Date date3, Date date4, int i10, Date date5, String str7, Integer num, Integer num2, W w11, W w12, String str8, String str9, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? false : z10, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? new W() : w10, (i11 & 16) != 0 ? "" : str3, (i11 & 32) != 0 ? "" : str4, (i11 & 64) != 0 ? new Date() : date, (i11 & 128) != 0 ? null : date2, (i11 & 256) != 0 ? null : str5, (i11 & 512) != 0 ? false : z11, (i11 & 1024) != 0 ? null : entertainment, (i11 & 2048) != 0 ? null : str6, (i11 & 4096) != 0 ? new Date() : date3, (i11 & 8192) != 0 ? null : date4, (i11 & 16384) != 0 ? 0 : i10, (i11 & 32768) != 0 ? null : date5, (i11 & 65536) != 0 ? null : str7, (i11 & 131072) != 0 ? null : num, (i11 & 262144) != 0 ? null : num2, (i11 & 524288) != 0 ? new W() : w11, (i11 & 1048576) != 0 ? new W() : w12, (i11 & 2097152) != 0 ? null : str8, (i11 & 4194304) != 0 ? "" : str9);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShowReservationV2(String id, boolean z10, String str, W<RealmString> displayDates, String receiptNo, String reservationNo, Date receiptDatetime, Date date, String str2, boolean z11, Entertainment entertainment, String str3, Date useDate, Date date2, int i10, Date date3, String str4, Integer num, Integer num2, W<RealmString> childDetails, W<RealmString> seats, String str5, String analyticsName) {
        C4448t.f(id, "id");
        C4448t.f(displayDates, "displayDates");
        C4448t.f(receiptNo, "receiptNo");
        C4448t.f(reservationNo, "reservationNo");
        C4448t.f(receiptDatetime, "receiptDatetime");
        C4448t.f(useDate, "useDate");
        C4448t.f(childDetails, "childDetails");
        C4448t.f(seats, "seats");
        C4448t.f(analyticsName, "analyticsName");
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
        W2(entertainment);
        i3(str3);
        a0(useDate);
        g1(date2);
        q1(i10);
        Ym(date3);
        S3(str4);
        D1(num);
        A1(num2);
        o1(childDetails);
        v3(seats);
        Zg(str5);
        q(analyticsName);
        z("");
        p("");
        o("");
        h("");
    }
}
