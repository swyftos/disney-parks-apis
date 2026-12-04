package jp.tokyodisneyresort.portalapp.domain.data;

import O7.N;
import P7.c;
import P7.f;
import io.realm.AbstractC1490c0;
import io.realm.H3;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: RestaurantReservationV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\bs\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0089\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0018\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0018\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\t\u0012\b\b\u0002\u0010!\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010%\"\u0004\b/\u00100R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010-\u001a\u0004\b8\u0010%\"\u0004\b9\u00100R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\f\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010-\u001a\u0004\bA\u0010%\"\u0004\bB\u00100R\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010-\u001a\u0004\bD\u0010%\"\u0004\bE\u00100R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bL\u0010G\u001a\u0004\bM\u0010I\"\u0004\bN\u0010KR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bO\u0010-\u001a\u0004\bP\u0010%\"\u0004\bQ\u00100R\"\u0010\u0012\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bR\u00102\u001a\u0004\bS\u00104\"\u0004\bT\u00106R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b[\u0010-\u001a\u0004\b\\\u0010%\"\u0004\b]\u00100R\"\u0010\u0016\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b^\u0010G\u001a\u0004\b_\u0010I\"\u0004\b`\u0010KR$\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\ba\u0010G\u001a\u0004\bb\u0010I\"\u0004\bc\u0010KR\"\u0010\u0019\u001a\u00020\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010'\"\u0004\bg\u0010hR$\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR$\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bo\u0010j\u001a\u0004\bp\u0010l\"\u0004\bq\u0010nR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\br\u0010;\u001a\u0004\bs\u0010=\"\u0004\bt\u0010?R$\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010j\u001a\u0004\bv\u0010l\"\u0004\bw\u0010nR$\u0010\u001e\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bx\u0010j\u001a\u0004\by\u0010l\"\u0004\bz\u0010nR(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b{\u0010;\u001a\u0004\b|\u0010=\"\u0004\b}\u0010?R#\u0010!\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0013\n\u0004\b~\u0010-\u001a\u0004\b\u007f\u0010%\"\u0005\b\u0080\u0001\u00100R&\u0010\u0084\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010-\u001a\u0005\b\u0082\u0001\u0010%\"\u0005\b\u0083\u0001\u00100R(\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010-\u001a\u0005\b\u0086\u0001\u0010%\"\u0005\b\u0087\u0001\u00100R(\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010-\u001a\u0005\b\u008a\u0001\u0010%\"\u0005\b\u008b\u0001\u00100R&\u0010\u0090\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u00102\u001a\u0005\b\u008e\u0001\u00104\"\u0005\b\u008f\u0001\u00106R&\u0010\u0094\u0001\u001a\u00020\u00188V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010e\u001a\u0005\b\u0092\u0001\u0010'\"\u0005\b\u0093\u0001\u0010hR%\u0010\u0097\u0001\u001a\u00020\u00188V@\u0016X\u0096\u000e¢\u0006\u0014\n\u0005\b\u0095\u0001\u0010e\u001a\u0004\b\u0005\u0010'\"\u0005\b\u0096\u0001\u0010hR&\u0010\u009b\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010-\u001a\u0005\b\u0099\u0001\u0010%\"\u0005\b\u009a\u0001\u00100R,\u0010¢\u0001\u001a\u00030\u009c\u00012\b\u0010\u009d\u0001\u001a\u00030\u009c\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001¨\u0006£\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantReservationV2;", "Lio/realm/c0;", "LP7/f;", "LP7/c;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "receiptNo", "reservationNo", "Ljava/util/Date;", "receiptDatetime", "changeReceiptDatetime", "reservationName", "allInclusive", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurant", "productName", "useDate", "useDateTime", "", "seqNum", "adultNum", "childNum", "childDetails", "wheelChairNum", "stretcherNum", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantOption;", "options", "analyticsName", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/Restaurant;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ILjava/lang/Integer;Ljava/lang/Integer;Lio/realm/W;Ljava/lang/Integer;Ljava/lang/Integer;Lio/realm/W;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "qn", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "e9", "setUrl", "d", "Lio/realm/W;", "en", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "L9", "setReceiptNo", "f", "jn", "setReservationNo", "g", "Ljava/util/Date;", "hn", "()Ljava/util/Date;", "setReceiptDatetime", "(Ljava/util/Date;)V", "h", "bn", "setChangeReceiptDatetime", "i", "in", "setReservationName", "j", "ra", "setAllInclusive", "k", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "kn", "()Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "setRestaurant", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;)V", "l", "gn", "setProductName", "m", "nn", "setUseDate", "n", "on", "setUseDateTime", "o", "I", "ln", "setSeqNum", "(I)V", "p", "Ljava/lang/Integer;", "Zm", "()Ljava/lang/Integer;", "setAdultNum", "(Ljava/lang/Integer;)V", "q", "dn", "setChildNum", "r", "cn", "setChildDetails", "s", "pn", "setWheelChairNum", "t", "mn", "setStretcherNum", "u", "fn", "setOptions", "v", "an", "setAnalyticsName", "w", "Ok", "setMapId", "mapId", "x", "getLatitude", "setLatitude", "latitude", "y", "getLongitude", "setLongitude", "longitude", "z", "m5", "setInsideMap", "insideMap", "A", "ne", "setIconRes", "iconRes", "B", "setSelectedIconRes", "selectedIconRes", "C", "getTitle", "setTitle", "title", "LO7/N;", "value", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RestaurantReservationV2 extends AbstractC1490c0 implements f, c, H3 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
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
    @p050r6.c("restaurant")
    private Restaurant restaurant;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @p050r6.c("productName")
    private String productName;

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
    @p050r6.c("adultNum")
    private Integer adultNum;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @p050r6.c("childNum")
    private Integer childNum;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @p050r6.c("childDetails")
    private W<RealmString> childDetails;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @p050r6.c("wheelChairNum")
    private Integer wheelChairNum;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @p050r6.c("stretcherNum")
    private Integer stretcherNum;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @p050r6.c("options")
    private W<RestaurantOption> options;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @p050r6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean insideMap;

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantReservationV2() {
        this(null, false, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, null, null, null, null, null, 4194303, null);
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

    /* JADX INFO: renamed from: K5, reason: from getter */
    public W getOptions() {
        return this.options;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        N parkType;
        Restaurant restaurantKn = kn();
        return (restaurantKn == null || (parkType = restaurantKn.getParkType()) == null) ? N.TDL : parkType;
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

    public void W4(W w) {
        this.options = w;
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
        if (!(other instanceof RestaurantReservationV2)) {
            return false;
        }
        RestaurantReservationV2 restaurantReservationV2 = (RestaurantReservationV2) other;
        return t.a(getId(), restaurantReservationV2.getId()) && getOwner() == restaurantReservationV2.getOwner() && t.a(getUrl(), restaurantReservationV2.getUrl()) && t.a(en(), restaurantReservationV2.en()) && t.a(getReceiptNo(), restaurantReservationV2.getReceiptNo()) && t.a(jn(), restaurantReservationV2.jn()) && t.a(hn(), restaurantReservationV2.hn()) && t.a(bn(), restaurantReservationV2.bn()) && t.a(in(), restaurantReservationV2.in()) && getAllInclusive() == restaurantReservationV2.getAllInclusive() && t.a(kn(), restaurantReservationV2.kn()) && t.a(gn(), restaurantReservationV2.gn()) && t.a(nn(), restaurantReservationV2.nn()) && t.a(on(), restaurantReservationV2.on()) && ln() == restaurantReservationV2.ln() && t.a(Zm(), restaurantReservationV2.Zm()) && t.a(dn(), restaurantReservationV2.dn()) && t.a(cn(), restaurantReservationV2.cn()) && t.a(pn(), restaurantReservationV2.pn()) && t.a(mn(), restaurantReservationV2.mn()) && t.a(fn(), restaurantReservationV2.fn()) && t.a(an(), restaurantReservationV2.an());
    }

    public W<RestaurantOption> fn() {
        return getOptions();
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
        Restaurant restaurantKn = kn();
        if (restaurantKn != null) {
            return restaurantKn.getLatitude();
        }
        return null;
    }

    @Override // P7.c
    public String getLongitude() {
        Restaurant restaurantKn = kn();
        if (restaurantKn != null) {
            return restaurantKn.getLongitude();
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
        Restaurant restaurantKn = kn();
        return (restaurantKn == null || (name = restaurantKn.getName()) == null) ? "" : name;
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
        return (((((((((((((((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + en().hashCode()) * 31) + getReceiptNo().hashCode()) * 31) + jn().hashCode()) * 31) + hn().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (in() == null ? 0 : in().hashCode())) * 31) + Boolean.hashCode(getAllInclusive())) * 31) + (kn() == null ? 0 : kn().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + nn().hashCode()) * 31) + (on() == null ? 0 : on().hashCode())) * 31) + Integer.hashCode(ln())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + cn().hashCode()) * 31) + (pn() == null ? 0 : pn().hashCode())) * 31) + (mn() != null ? mn().hashCode() : 0)) * 31) + fn().hashCode()) * 31) + an().hashCode();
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
        Restaurant restaurantKn = kn();
        if (restaurantKn != null) {
            return restaurantKn.getInsideMap();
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

    public Integer pn() {
        return getWheelChairNum();
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    public void q1(int i) {
        this.seqNum = i;
    }

    public void qn(String str) {
        t.f(str, "<set-?>");
        N(str);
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
        return "RestaurantReservationV2(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + en() + ", receiptNo=" + getReceiptNo() + ", reservationNo=" + jn() + ", receiptDatetime=" + hn() + ", changeReceiptDatetime=" + bn() + ", reservationName=" + in() + ", allInclusive=" + getAllInclusive() + ", restaurant=" + kn() + ", productName=" + gn() + ", useDate=" + nn() + ", useDateTime=" + on() + ", seqNum=" + ln() + ", adultNum=" + Zm() + ", childNum=" + dn() + ", childDetails=" + cn() + ", wheelChairNum=" + pn() + ", stretcherNum=" + mn() + ", options=" + fn() + ", analyticsName=" + an() + ")";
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
    public /* synthetic */ RestaurantReservationV2(String str, boolean z, String str2, W w, String str3, String str4, Date date, Date date2, String str5, boolean z2, Restaurant restaurant, String str6, Date date3, Date date4, int i, Integer num, Integer num2, W w2, Integer num3, Integer num4, W w3, String str7, int i2, k kVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? new W() : w, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? new Date() : date, (i2 & 128) != 0 ? null : date2, (i2 & 256) != 0 ? null : str5, (i2 & 512) != 0 ? false : z2, (i2 & 1024) != 0 ? null : restaurant, (i2 & 2048) != 0 ? null : str6, (i2 & 4096) != 0 ? new Date() : date3, (i2 & 8192) != 0 ? null : date4, (i2 & 16384) != 0 ? 0 : i, (i2 & 32768) != 0 ? null : num, (i2 & 65536) != 0 ? null : num2, (i2 & 131072) != 0 ? new W() : w2, (i2 & 262144) != 0 ? null : num3, (i2 & 524288) != 0 ? null : num4, (i2 & 1048576) != 0 ? new W() : w3, (i2 & 2097152) != 0 ? "" : str7);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantReservationV2(String str, boolean z, String str2, W<RealmString> w, String str3, String str4, Date date, Date date2, String str5, boolean z2, Restaurant restaurant, String str6, Date date3, Date date4, int i, Integer num, Integer num2, W<RealmString> w2, Integer num3, Integer num4, W<RestaurantOption> w3, String str7) {
        t.f(str, "id");
        t.f(w, "displayDates");
        t.f(str3, "receiptNo");
        t.f(str4, "reservationNo");
        t.f(date, "receiptDatetime");
        t.f(date3, "useDate");
        t.f(w2, "childDetails");
        t.f(w3, "options");
        t.f(str7, "analyticsName");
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
        h4(restaurant);
        I2(str6);
        a0(date3);
        g1(date4);
        q1(i);
        C1(num);
        z1(num2);
        o1(w2);
        R2(num3);
        r3(num4);
        W4(w3);
        q(str7);
        z("");
        p("");
        o("");
        i("");
    }
}
