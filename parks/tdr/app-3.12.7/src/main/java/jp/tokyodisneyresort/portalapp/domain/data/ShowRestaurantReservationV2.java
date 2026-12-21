package jp.tokyodisneyresort.portalapp.domain.data;

import L7.N;
import M7.c;
import M7.f;
import io.realm.AbstractC3465c0;
import io.realm.W;
import io.realm.Z3;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ShowRestaurantReservationV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\bz\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0091\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001a\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010&\"\u0004\b0\u00101R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b8\u0010.\u001a\u0004\b9\u0010&\"\u0004\b:\u00101R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\f\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bA\u0010.\u001a\u0004\bB\u0010&\"\u0004\bC\u00101R\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bD\u0010.\u001a\u0004\bE\u0010&\"\u0004\bF\u00101R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bM\u0010H\u001a\u0004\bN\u0010J\"\u0004\bO\u0010LR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bP\u0010.\u001a\u0004\bQ\u0010&\"\u0004\bR\u00101R\"\u0010\u0012\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bS\u00103\u001a\u0004\bT\u00105\"\u0004\bU\u00107R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bb\u0010.\u001a\u0004\bc\u0010&\"\u0004\bd\u00101R\"\u0010\u0018\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\be\u0010H\u001a\u0004\bf\u0010J\"\u0004\bg\u0010LR$\u0010\u0019\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bh\u0010H\u001a\u0004\bi\u0010J\"\u0004\bj\u0010LR\"\u0010\u001b\u001a\u00020\u001a8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010(\"\u0004\bn\u0010oR$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bp\u0010.\u001a\u0004\bq\u0010&\"\u0004\br\u00101R$\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR$\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\by\u0010t\u001a\u0004\bz\u0010v\"\u0004\b{\u0010xR(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b|\u0010<\u001a\u0004\b}\u0010>\"\u0004\b~\u0010@R&\u0010 \u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0097\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010t\u001a\u0005\b\u0080\u0001\u0010v\"\u0005\b\u0081\u0001\u0010xR'\u0010!\u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010t\u001a\u0005\b\u0083\u0001\u0010v\"\u0005\b\u0084\u0001\u0010xR%\u0010\"\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010.\u001a\u0005\b\u0086\u0001\u0010&\"\u0005\b\u0087\u0001\u00101R&\u0010\u008b\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010.\u001a\u0005\b\u0089\u0001\u0010&\"\u0005\b\u008a\u0001\u00101R(\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010.\u001a\u0005\b\u008d\u0001\u0010&\"\u0005\b\u008e\u0001\u00101R(\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010.\u001a\u0005\b\u0091\u0001\u0010&\"\u0005\b\u0092\u0001\u00101R&\u0010\u0097\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u00103\u001a\u0005\b\u0095\u0001\u00105\"\u0005\b\u0096\u0001\u00107R&\u0010\u009b\u0001\u001a\u00020\u001a8V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010l\u001a\u0005\b\u0099\u0001\u0010(\"\u0005\b\u009a\u0001\u0010oR&\u0010\u009f\u0001\u001a\u00020\u001a8V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010l\u001a\u0005\b\u009d\u0001\u0010(\"\u0005\b\u009e\u0001\u0010oR&\u0010£\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b \u0001\u0010.\u001a\u0005\b¡\u0001\u0010&\"\u0005\b¢\u0001\u00101R,\u0010ª\u0001\u001a\u00030¤\u00012\b\u0010¥\u0001\u001a\u00030¤\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001¨\u0006«\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ShowRestaurantReservationV2;", "Lio/realm/c0;", "LM7/f;", "LM7/c;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "receiptNo", "reservationNo", "Ljava/util/Date;", "receiptDatetime", "changeReceiptDatetime", "reservationName", "allInclusive", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurant", "productName", "useDate", "useDateTime", "", "seqNum", "venue", "adultNum", "childNum", "childDetails", "wheelChairNum", "stretcherNum", "analyticsName", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/Entertainment;Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lio/realm/W;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "Xn", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "i9", "setUrl", "d", "Lio/realm/W;", "Kn", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "S9", "setReceiptNo", "f", "Pn", "setReservationNo", "g", "Ljava/util/Date;", "Nn", "()Ljava/util/Date;", "setReceiptDatetime", "(Ljava/util/Date;)V", "h", "Hn", "setChangeReceiptDatetime", "i", "On", "setReservationName", "j", "za", "setAllInclusive", "k", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "Ln", "()Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "setEntertainment", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)V", "l", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "Qn", "()Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "setRestaurant", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;)V", "m", "Mn", "setProductName", "n", "Tn", "setUseDate", "o", "Un", "setUseDateTime", "p", "I", "Rn", "setSeqNum", "(I)V", "q", "Vn", "setVenue", "r", "Ljava/lang/Integer;", "Fn", "()Ljava/lang/Integer;", "setAdultNum", "(Ljava/lang/Integer;)V", "s", "Jn", "setChildNum", "t", "In", "setChildDetails", "u", "Wn", "setWheelChairNum", "v", "Sn", "setStretcherNum", "w", "Gn", "setAnalyticsName", "x", "pl", "setMapId", "mapId", "y", "getLatitude", "setLatitude", "latitude", "z", "getLongitude", "setLongitude", "longitude", "A", "m5", "setInsideMap", "insideMap", "B", "Ce", "setIconRes", "iconRes", "C", "wd", "setSelectedIconRes", "selectedIconRes", "D", "getTitle", "setTitle", "title", "LL7/N;", "value", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ShowRestaurantReservationV2 extends AbstractC3465c0 implements f, c, Z3 {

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
    @p177n6.c("restaurant")
    private Restaurant restaurant;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("productName")
    private String productName;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("useDate")
    private Date useDate;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("useDateTime")
    private Date useDateTime;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("seqNum")
    private int seqNum;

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
    @p177n6.c("wheelChairNum")
    private Integer wheelChairNum;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("stretcherNum")
    private Integer stretcherNum;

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
    public ShowRestaurantReservationV2() {
        this(null, false, null, null, null, null, null, null, null, false, null, null, null, null, null, 0, null, null, null, null, null, null, null, 8388607, null);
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
        return getAllInclusive() ? R$drawable.icon_vacation_package_04 : R$drawable.icon_eating_01;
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

    public void I2(String str) {
        this.productName = str;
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

    public String Mn() {
        return getProductName();
    }

    public void N(String str) {
        this.id = str;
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

    public Restaurant Qn() {
        return getRestaurant();
    }

    public void R2(Integer num) {
        this.wheelChairNum = num;
    }

    public int Rn() {
        return getSeqNum();
    }

    /* JADX INFO: renamed from: S2, reason: from getter */
    public String getProductName() {
        return this.productName;
    }

    public void S3(String str) {
        this.venue = str;
    }

    @Override // M7.f
    /* JADX INFO: renamed from: S9 */
    public String getReceiptNo() {
        return getReceiptNo();
    }

    public Integer Sn() {
        return getStretcherNum();
    }

    public Date Tn() {
        return getUseDate();
    }

    public Date Un() {
        return getUseDateTime();
    }

    public String Vn() {
        return getVenue();
    }

    public void W2(Entertainment entertainment) {
        this.entertainment = entertainment;
    }

    public Integer Wn() {
        return getWheelChairNum();
    }

    public void Xn(String str) {
        C4448t.f(str, "<set-?>");
        N(str);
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

    /* JADX INFO: renamed from: b5, reason: from getter */
    public Restaurant getRestaurant() {
        return this.restaurant;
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
        if (!(other instanceof ShowRestaurantReservationV2)) {
            return false;
        }
        ShowRestaurantReservationV2 showRestaurantReservationV2 = (ShowRestaurantReservationV2) other;
        return C4448t.a(getId(), showRestaurantReservationV2.getId()) && getOwner() == showRestaurantReservationV2.getOwner() && C4448t.a(getUrl(), showRestaurantReservationV2.getUrl()) && C4448t.a(Kn(), showRestaurantReservationV2.Kn()) && C4448t.a(getReceiptNo(), showRestaurantReservationV2.getReceiptNo()) && C4448t.a(Pn(), showRestaurantReservationV2.Pn()) && C4448t.a(Nn(), showRestaurantReservationV2.Nn()) && C4448t.a(Hn(), showRestaurantReservationV2.Hn()) && C4448t.a(On(), showRestaurantReservationV2.On()) && getAllInclusive() == showRestaurantReservationV2.getAllInclusive() && C4448t.a(Ln(), showRestaurantReservationV2.Ln()) && C4448t.a(Qn(), showRestaurantReservationV2.Qn()) && C4448t.a(Mn(), showRestaurantReservationV2.Mn()) && C4448t.a(Tn(), showRestaurantReservationV2.Tn()) && C4448t.a(Un(), showRestaurantReservationV2.Un()) && Rn() == showRestaurantReservationV2.Rn() && C4448t.a(Vn(), showRestaurantReservationV2.Vn()) && C4448t.a(Fn(), showRestaurantReservationV2.Fn()) && C4448t.a(Jn(), showRestaurantReservationV2.Jn()) && C4448t.a(In(), showRestaurantReservationV2.In()) && C4448t.a(Wn(), showRestaurantReservationV2.Wn()) && C4448t.a(Sn(), showRestaurantReservationV2.Sn()) && C4448t.a(Gn(), showRestaurantReservationV2.Gn());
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

    public void h4(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + Kn().hashCode()) * 31) + getReceiptNo().hashCode()) * 31) + Pn().hashCode()) * 31) + Nn().hashCode()) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (On() == null ? 0 : On().hashCode())) * 31) + Boolean.hashCode(getAllInclusive())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (Qn() == null ? 0 : Qn().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + Tn().hashCode()) * 31) + (Un() == null ? 0 : Un().hashCode())) * 31) + Integer.hashCode(Rn())) * 31) + (Vn() == null ? 0 : Vn().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + In().hashCode()) * 31) + (Wn() == null ? 0 : Wn().hashCode())) * 31) + (Sn() != null ? Sn().hashCode() : 0)) * 31) + Gn().hashCode();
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

    /* JADX INFO: renamed from: o3, reason: from getter */
    public Integer getStretcherNum() {
        return this.stretcherNum;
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

    public void r3(Integer num) {
        this.stretcherNum = num;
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

    public String toString() {
        return "ShowRestaurantReservationV2(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + Kn() + ", receiptNo=" + getReceiptNo() + ", reservationNo=" + Pn() + ", receiptDatetime=" + Nn() + ", changeReceiptDatetime=" + Hn() + ", reservationName=" + On() + ", allInclusive=" + getAllInclusive() + ", entertainment=" + Ln() + ", restaurant=" + Qn() + ", productName=" + Mn() + ", useDate=" + Tn() + ", useDateTime=" + Un() + ", seqNum=" + Rn() + ", venue=" + Vn() + ", adultNum=" + Fn() + ", childNum=" + Jn() + ", childDetails=" + In() + ", wheelChairNum=" + Wn() + ", stretcherNum=" + Sn() + ", analyticsName=" + Gn() + ")";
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

    @Override // M7.c
    /* JADX INFO: renamed from: wd */
    public int getSelectedIconRes() {
        return getAllInclusive() ? R$drawable.icon_vacation_package_05 : R$drawable.icon_eating_03;
    }

    public void x(int i10) {
        this.selectedIconRes = i10;
    }

    public void y(int i10) {
        this.iconRes = i10;
    }

    /* JADX INFO: renamed from: y2, reason: from getter */
    public Integer getWheelChairNum() {
        return this.wheelChairNum;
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
    public /* synthetic */ ShowRestaurantReservationV2(String str, boolean z10, String str2, W w10, String str3, String str4, Date date, Date date2, String str5, boolean z11, Entertainment entertainment, Restaurant restaurant, String str6, Date date3, Date date4, int i10, String str7, Integer num, Integer num2, W w11, Integer num3, Integer num4, String str8, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? false : z10, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? new W() : w10, (i11 & 16) != 0 ? "" : str3, (i11 & 32) != 0 ? "" : str4, (i11 & 64) != 0 ? new Date() : date, (i11 & 128) != 0 ? null : date2, (i11 & 256) != 0 ? null : str5, (i11 & 512) != 0 ? false : z11, (i11 & 1024) != 0 ? null : entertainment, (i11 & 2048) != 0 ? null : restaurant, (i11 & 4096) != 0 ? null : str6, (i11 & 8192) != 0 ? new Date() : date3, (i11 & 16384) != 0 ? null : date4, (i11 & 32768) != 0 ? 0 : i10, (i11 & 65536) != 0 ? null : str7, (i11 & 131072) != 0 ? null : num, (i11 & 262144) != 0 ? null : num2, (i11 & 524288) != 0 ? new W() : w11, (i11 & 1048576) != 0 ? null : num3, (i11 & 2097152) != 0 ? null : num4, (i11 & 4194304) != 0 ? "" : str8);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShowRestaurantReservationV2(String id, boolean z10, String str, W<RealmString> displayDates, String receiptNo, String reservationNo, Date receiptDatetime, Date date, String str2, boolean z11, Entertainment entertainment, Restaurant restaurant, String str3, Date useDate, Date date2, int i10, String str4, Integer num, Integer num2, W<RealmString> childDetails, Integer num3, Integer num4, String analyticsName) {
        C4448t.f(id, "id");
        C4448t.f(displayDates, "displayDates");
        C4448t.f(receiptNo, "receiptNo");
        C4448t.f(reservationNo, "reservationNo");
        C4448t.f(receiptDatetime, "receiptDatetime");
        C4448t.f(useDate, "useDate");
        C4448t.f(childDetails, "childDetails");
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
        h4(restaurant);
        I2(str3);
        a0(useDate);
        g1(date2);
        q1(i10);
        S3(str4);
        D1(num);
        A1(num2);
        o1(childDetails);
        R2(num3);
        r3(num4);
        q(analyticsName);
        z("");
        p("");
        o("");
        h("");
    }
}
