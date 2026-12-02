package jp.tokyodisneyresort.portalapp.domain.data;

import O7.N;
import P7.c;
import P7.f;
import io.realm.AbstractC1490c0;
import io.realm.V3;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: ShowRestaurantReservationV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\by\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0091\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001a\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010&\"\u0004\b0\u00101R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b8\u0010.\u001a\u0004\b9\u0010&\"\u0004\b:\u00101R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\f\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bA\u0010.\u001a\u0004\bB\u0010&\"\u0004\bC\u00101R\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bD\u0010.\u001a\u0004\bE\u0010&\"\u0004\bF\u00101R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bM\u0010H\u001a\u0004\bN\u0010J\"\u0004\bO\u0010LR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bP\u0010.\u001a\u0004\bQ\u0010&\"\u0004\bR\u00101R\"\u0010\u0012\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bS\u00103\u001a\u0004\bT\u00105\"\u0004\bU\u00107R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bb\u0010.\u001a\u0004\bc\u0010&\"\u0004\bd\u00101R\"\u0010\u0018\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\be\u0010H\u001a\u0004\bf\u0010J\"\u0004\bg\u0010LR$\u0010\u0019\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bh\u0010H\u001a\u0004\bi\u0010J\"\u0004\bj\u0010LR\"\u0010\u001b\u001a\u00020\u001a8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010(\"\u0004\bn\u0010oR$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bp\u0010.\u001a\u0004\bq\u0010&\"\u0004\br\u00101R$\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR$\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\by\u0010t\u001a\u0004\bz\u0010v\"\u0004\b{\u0010xR(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b|\u0010<\u001a\u0004\b}\u0010>\"\u0004\b~\u0010@R&\u0010 \u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0097\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010t\u001a\u0005\b\u0080\u0001\u0010v\"\u0005\b\u0081\u0001\u0010xR'\u0010!\u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010t\u001a\u0005\b\u0083\u0001\u0010v\"\u0005\b\u0084\u0001\u0010xR%\u0010\"\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010.\u001a\u0005\b\u0086\u0001\u0010&\"\u0005\b\u0087\u0001\u00101R&\u0010\u008b\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010.\u001a\u0005\b\u0089\u0001\u0010&\"\u0005\b\u008a\u0001\u00101R(\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010.\u001a\u0005\b\u008d\u0001\u0010&\"\u0005\b\u008e\u0001\u00101R(\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010.\u001a\u0005\b\u0091\u0001\u0010&\"\u0005\b\u0092\u0001\u00101R&\u0010\u0097\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u00103\u001a\u0005\b\u0095\u0001\u00105\"\u0005\b\u0096\u0001\u00107R&\u0010\u009b\u0001\u001a\u00020\u001a8V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010l\u001a\u0005\b\u0099\u0001\u0010(\"\u0005\b\u009a\u0001\u0010oR%\u0010\u009e\u0001\u001a\u00020\u001a8V@\u0016X\u0096\u000e¢\u0006\u0014\n\u0005\b\u009c\u0001\u0010l\u001a\u0004\b\u0005\u0010(\"\u0005\b\u009d\u0001\u0010oR&\u0010¢\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010.\u001a\u0005\b \u0001\u0010&\"\u0005\b¡\u0001\u00101R,\u0010©\u0001\u001a\u00030£\u00012\b\u0010¤\u0001\u001a\u00030£\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001¨\u0006ª\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ShowRestaurantReservationV2;", "Lio/realm/c0;", "LP7/f;", "LP7/c;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "receiptNo", "reservationNo", "Ljava/util/Date;", "receiptDatetime", "changeReceiptDatetime", "reservationName", "allInclusive", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurant", "productName", "useDate", "useDateTime", "", "seqNum", "venue", "adultNum", "childNum", "childDetails", "wheelChairNum", "stretcherNum", "analyticsName", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/Entertainment;Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lio/realm/W;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "rn", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "e9", "setUrl", "d", "Lio/realm/W;", "en", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "L9", "setReceiptNo", "f", "jn", "setReservationNo", "g", "Ljava/util/Date;", "hn", "()Ljava/util/Date;", "setReceiptDatetime", "(Ljava/util/Date;)V", "h", "bn", "setChangeReceiptDatetime", "i", "in", "setReservationName", "j", "ra", "setAllInclusive", "k", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "setEntertainment", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)V", "l", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "kn", "()Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "setRestaurant", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;)V", "m", "gn", "setProductName", "n", "nn", "setUseDate", "o", "on", "setUseDateTime", "p", "I", "ln", "setSeqNum", "(I)V", "q", "pn", "setVenue", "r", "Ljava/lang/Integer;", "Zm", "()Ljava/lang/Integer;", "setAdultNum", "(Ljava/lang/Integer;)V", "s", "dn", "setChildNum", "t", "cn", "setChildDetails", "u", "qn", "setWheelChairNum", "v", "mn", "setStretcherNum", "w", "an", "setAnalyticsName", "x", "Ok", "setMapId", "mapId", "y", "getLatitude", "setLatitude", "latitude", "z", "getLongitude", "setLongitude", "longitude", "A", "m5", "setInsideMap", "insideMap", "B", "ne", "setIconRes", "iconRes", "C", "setSelectedIconRes", "selectedIconRes", "D", "getTitle", "setTitle", "title", "LO7/N;", "value", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ShowRestaurantReservationV2 extends AbstractC1490c0 implements f, c, V3 {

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
    @p050r6.c("restaurant")
    private Restaurant restaurant;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @p050r6.c("productName")
    private String productName;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @p050r6.c("useDate")
    private Date useDate;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @p050r6.c("useDateTime")
    private Date useDateTime;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @p050r6.c("seqNum")
    private int seqNum;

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
    @p050r6.c("wheelChairNum")
    private Integer wheelChairNum;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @p050r6.c("stretcherNum")
    private Integer stretcherNum;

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
    public ShowRestaurantReservationV2() {
        this(null, false, null, null, null, null, null, null, null, false, null, null, null, null, null, 0, null, null, null, null, null, null, null, 8388607, null);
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

    /* JADX INFO: renamed from: H1, reason: from getter */
    public Integer getAdultNum() {
        return this.adultNum;
    }

    public void I(boolean z) {
        this.owner = z;
    }

    public void I2(String str) {
        this.productName = str;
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

    public void R2(Integer num) {
        this.wheelChairNum = num;
    }

    /* JADX INFO: renamed from: S2, reason: from getter */
    public String getProductName() {
        return this.productName;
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

    /* JADX INFO: renamed from: b5, reason: from getter */
    public Restaurant getRestaurant() {
        return this.restaurant;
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
        if (!(other instanceof ShowRestaurantReservationV2)) {
            return false;
        }
        ShowRestaurantReservationV2 showRestaurantReservationV2 = (ShowRestaurantReservationV2) other;
        return t.a(getId(), showRestaurantReservationV2.getId()) && getOwner() == showRestaurantReservationV2.getOwner() && t.a(getUrl(), showRestaurantReservationV2.getUrl()) && t.a(en(), showRestaurantReservationV2.en()) && t.a(getReceiptNo(), showRestaurantReservationV2.getReceiptNo()) && t.a(jn(), showRestaurantReservationV2.jn()) && t.a(hn(), showRestaurantReservationV2.hn()) && t.a(bn(), showRestaurantReservationV2.bn()) && t.a(in(), showRestaurantReservationV2.in()) && getAllInclusive() == showRestaurantReservationV2.getAllInclusive() && t.a(fn(), showRestaurantReservationV2.fn()) && t.a(kn(), showRestaurantReservationV2.kn()) && t.a(gn(), showRestaurantReservationV2.gn()) && t.a(nn(), showRestaurantReservationV2.nn()) && t.a(on(), showRestaurantReservationV2.on()) && ln() == showRestaurantReservationV2.ln() && t.a(pn(), showRestaurantReservationV2.pn()) && t.a(Zm(), showRestaurantReservationV2.Zm()) && t.a(dn(), showRestaurantReservationV2.dn()) && t.a(cn(), showRestaurantReservationV2.cn()) && t.a(qn(), showRestaurantReservationV2.qn()) && t.a(mn(), showRestaurantReservationV2.mn()) && t.a(an(), showRestaurantReservationV2.an());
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

    public String gn() {
        return getProductName();
    }

    public void h0(String str) {
        this.receiptNo = str;
    }

    public void h4(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + en().hashCode()) * 31) + getReceiptNo().hashCode()) * 31) + jn().hashCode()) * 31) + hn().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (in() == null ? 0 : in().hashCode())) * 31) + Boolean.hashCode(getAllInclusive())) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (kn() == null ? 0 : kn().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + nn().hashCode()) * 31) + (on() == null ? 0 : on().hashCode())) * 31) + Integer.hashCode(ln())) * 31) + (pn() == null ? 0 : pn().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + cn().hashCode()) * 31) + (qn() == null ? 0 : qn().hashCode())) * 31) + (mn() != null ? mn().hashCode() : 0)) * 31) + an().hashCode();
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

    @Override // P7.c
    /* JADX INFO: renamed from: id */
    public int getSelectedIconRes() {
        return getAllInclusive() ? R$drawable.icon_vacation_package_05 : R$drawable.icon_eating_03;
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

    public Restaurant kn() {
        return getRestaurant();
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    public int ln() {
        return getSeqNum();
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

    public Integer mn() {
        return getStretcherNum();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getLongitude() {
        return this.longitude;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: ne */
    public int getIconRes() {
        return getAllInclusive() ? R$drawable.icon_vacation_package_04 : R$drawable.icon_eating_01;
    }

    public Date nn() {
        return getUseDate();
    }

    public void o(String str) {
        this.longitude = str;
    }

    public void o1(W w) {
        this.childDetails = w;
    }

    /* JADX INFO: renamed from: o3, reason: from getter */
    public Integer getStretcherNum() {
        return this.stretcherNum;
    }

    public Date on() {
        return getUseDateTime();
    }

    public void p(String str) {
        this.latitude = str;
    }

    public String pn() {
        return getVenue();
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

    public Integer qn() {
        return getWheelChairNum();
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    public void r3(Integer num) {
        this.stretcherNum = num;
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

    @Override // P7.c
    public boolean ta() {
        return c.a.a(this);
    }

    public String toString() {
        return "ShowRestaurantReservationV2(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + en() + ", receiptNo=" + getReceiptNo() + ", reservationNo=" + jn() + ", receiptDatetime=" + hn() + ", changeReceiptDatetime=" + bn() + ", reservationName=" + in() + ", allInclusive=" + getAllInclusive() + ", entertainment=" + fn() + ", restaurant=" + kn() + ", productName=" + gn() + ", useDate=" + nn() + ", useDateTime=" + on() + ", seqNum=" + ln() + ", venue=" + pn() + ", adultNum=" + Zm() + ", childNum=" + dn() + ", childDetails=" + cn() + ", wheelChairNum=" + qn() + ", stretcherNum=" + mn() + ", analyticsName=" + an() + ")";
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

    public void w0(Date date) {
        this.receiptDatetime = date;
    }

    public void x(int i) {
        this.selectedIconRes = i;
    }

    public void y(int i) {
        this.iconRes = i;
    }

    /* JADX INFO: renamed from: y2, reason: from getter */
    public Integer getWheelChairNum() {
        return this.wheelChairNum;
    }

    public void z(String str) {
        this.mapId = str;
    }

    public void z1(Integer num) {
        this.childNum = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ShowRestaurantReservationV2(String str, boolean z, String str2, W w, String str3, String str4, Date date, Date date2, String str5, boolean z2, Entertainment entertainment, Restaurant restaurant, String str6, Date date3, Date date4, int i, String str7, Integer num, Integer num2, W w2, Integer num3, Integer num4, String str8, int i2, k kVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? new W() : w, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? new Date() : date, (i2 & 128) != 0 ? null : date2, (i2 & 256) != 0 ? null : str5, (i2 & 512) != 0 ? false : z2, (i2 & 1024) != 0 ? null : entertainment, (i2 & 2048) != 0 ? null : restaurant, (i2 & 4096) != 0 ? null : str6, (i2 & 8192) != 0 ? new Date() : date3, (i2 & 16384) != 0 ? null : date4, (i2 & 32768) != 0 ? 0 : i, (i2 & 65536) != 0 ? null : str7, (i2 & 131072) != 0 ? null : num, (i2 & 262144) != 0 ? null : num2, (i2 & 524288) != 0 ? new W() : w2, (i2 & 1048576) != 0 ? null : num3, (i2 & 2097152) != 0 ? null : num4, (i2 & 4194304) != 0 ? "" : str8);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShowRestaurantReservationV2(String str, boolean z, String str2, W<RealmString> w, String str3, String str4, Date date, Date date2, String str5, boolean z2, Entertainment entertainment, Restaurant restaurant, String str6, Date date3, Date date4, int i, String str7, Integer num, Integer num2, W<RealmString> w2, Integer num3, Integer num4, String str8) {
        t.f(str, "id");
        t.f(w, "displayDates");
        t.f(str3, "receiptNo");
        t.f(str4, "reservationNo");
        t.f(date, "receiptDatetime");
        t.f(date3, "useDate");
        t.f(w2, "childDetails");
        t.f(str8, "analyticsName");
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
        h4(restaurant);
        I2(str6);
        a0(date3);
        g1(date4);
        q1(i);
        S3(str7);
        C1(num);
        z1(num2);
        o1(w2);
        R2(num3);
        r3(num4);
        q(str8);
        z("");
        p("");
        o("");
        i("");
    }
}
