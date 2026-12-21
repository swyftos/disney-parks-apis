package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1461v;
import L7.N;
import M7.c;
import M7.f;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3614y2;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: HotelReservationV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\bt\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bù\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010$\"\u0004\b.\u0010/R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010,\u001a\u0004\b7\u0010$\"\u0004\b8\u0010/R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\f\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010,\u001a\u0004\b@\u0010$\"\u0004\bA\u0010/R\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010,\u001a\u0004\bC\u0010$\"\u0004\bD\u0010/R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u0010F\u001a\u0004\bL\u0010H\"\u0004\bM\u0010JR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010,\u001a\u0004\bO\u0010$\"\u0004\bP\u0010/R\"\u0010\u0012\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u00101\u001a\u0004\bR\u00103\"\u0004\bS\u00105R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010\u0015\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bZ\u0010F\u001a\u0004\b[\u0010H\"\u0004\b\\\u0010JR$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bc\u0010^\u001a\u0004\bd\u0010`\"\u0004\be\u0010bR(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010:\u001a\u0004\bg\u0010<\"\u0004\bh\u0010>R$\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bi\u0010,\u001a\u0004\bj\u0010$\"\u0004\bk\u0010/R$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bl\u0010,\u001a\u0004\bm\u0010$\"\u0004\bn\u0010/R\"\u0010\u001c\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bo\u00101\u001a\u0004\bp\u00103\"\u0004\bq\u00105R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\br\u0010^\u001a\u0004\bs\u0010`\"\u0004\bt\u0010bR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\"\u0010 \u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b{\u0010,\u001a\u0004\b|\u0010$\"\u0004\b}\u0010/R$\u0010\u0081\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0013\n\u0004\b~\u0010,\u001a\u0004\b\u007f\u0010$\"\u0005\b\u0080\u0001\u0010/R(\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010,\u001a\u0005\b\u0083\u0001\u0010$\"\u0005\b\u0084\u0001\u0010/R(\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010,\u001a\u0005\b\u0087\u0001\u0010$\"\u0005\b\u0088\u0001\u0010/R&\u0010\u008d\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u00101\u001a\u0005\b\u008b\u0001\u00103\"\u0005\b\u008c\u0001\u00105R(\u0010\u0093\u0001\u001a\u00020\u00168V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0005\b\u0090\u0001\u0010&\"\u0006\b\u0091\u0001\u0010\u0092\u0001R(\u0010\u0097\u0001\u001a\u00020\u00168V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u0094\u0001\u0010\u008f\u0001\u001a\u0005\b\u0095\u0001\u0010&\"\u0006\b\u0096\u0001\u0010\u0092\u0001R&\u0010\u009b\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010,\u001a\u0005\b\u0099\u0001\u0010$\"\u0005\b\u009a\u0001\u0010/R,\u0010¢\u0001\u001a\u00030\u009c\u00012\b\u0010\u009d\u0001\u001a\u00030\u009c\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R0\u0010¨\u0001\u001a\u0005\u0018\u00010£\u00012\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010£\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001¨\u0006©\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/HotelReservationV2;", "Lio/realm/c0;", "LM7/f;", "LM7/c;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "receiptNo", "reservationNo", "Ljava/util/Date;", "receiptDatetime", "changeReceiptDatetime", "reservationName", "allInclusive", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "hotelSpot", "useDate", "", "adultNum", "childNum", "childDetails", "hotelCodeValue", "hotelName", "smartCheckinFlag", "stayDays", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoom;", "hotelRoom", "analyticsName", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/HotelSpot;Ljava/util/Date;Ljava/lang/Integer;Ljava/lang/Integer;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoom;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "Wn", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "i9", "setUrl", "d", "Lio/realm/W;", "Kn", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "S9", "setReceiptNo", "f", "Sn", "setReservationNo", "g", "Ljava/util/Date;", "Qn", "()Ljava/util/Date;", "setReceiptDatetime", "(Ljava/util/Date;)V", "h", "Hn", "setChangeReceiptDatetime", "i", "Rn", "setReservationName", "j", "za", "setAllInclusive", "k", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "Pn", "()Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "setHotelSpot", "(Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;)V", "l", "Vn", "setUseDate", "m", "Ljava/lang/Integer;", "Fn", "()Ljava/lang/Integer;", "setAdultNum", "(Ljava/lang/Integer;)V", "n", "Jn", "setChildNum", "o", "In", "setChildDetails", "p", "Mn", "setHotelCodeValue", "q", "Nn", "setHotelName", "r", "Tn", "setSmartCheckinFlag", "s", "Un", "setStayDays", "t", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoom;", "On", "()Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoom;", "setHotelRoom", "(Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoom;)V", "u", "Gn", "setAnalyticsName", "v", "pl", "setMapId", "mapId", "w", "getLatitude", "setLatitude", "latitude", "x", "getLongitude", "setLongitude", "longitude", "y", "m5", "setInsideMap", "insideMap", "z", "I", "Ce", "setIconRes", "(I)V", "iconRes", "A", "wd", "setSelectedIconRes", "selectedIconRes", "B", "getTitle", "setTitle", "title", "LL7/N;", "value", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "LL7/v;", "Ln", "()LL7/v;", "setHotelCode", "(LL7/v;)V", "hotelCode", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class HotelReservationV2 extends AbstractC3465c0 implements f, c, InterfaceC3614y2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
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
    @p177n6.c("hotelSpot")
    private HotelSpot hotelSpot;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("useDate")
    private Date useDate;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("adultNum")
    private Integer adultNum;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("childNum")
    private Integer childNum;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("childDetails")
    private W<RealmString> childDetails;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("hotelCode")
    private String hotelCodeValue;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("hotelName")
    private String hotelName;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("smartCheckinFlag")
    private boolean smartCheckinFlag;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("stayDays")
    private Integer stayDays;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("hotelRoom")
    private HotelRoom hotelRoom;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private int iconRes;

    /* JADX WARN: Multi-variable type inference failed */
    public HotelReservationV2() {
        this(null, false, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, null, null, null, 2097151, null);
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

    /* JADX INFO: renamed from: A6, reason: from getter */
    public boolean getSmartCheckinFlag() {
        return this.smartCheckinFlag;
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
        return getAllInclusive() ? R$drawable.icon_vacation_package_04 : R$drawable.icon_hotel_01;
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
        HotelSpot hotelSpotPn = Pn();
        return (hotelSpotPn == null || (parkType = hotelSpotPn.getParkType()) == null) ? N.TDL : parkType;
    }

    public W<RealmString> Kn() {
        return getDisplayDates();
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    public EnumC1461v Ln() {
        for (EnumC1461v enumC1461v : EnumC1461v.values()) {
            if (C4448t.a(enumC1461v.getValue(), Mn())) {
                return enumC1461v;
            }
        }
        return null;
    }

    public String Mn() {
        return getHotelCodeValue();
    }

    public void N(String str) {
        this.id = str;
    }

    /* JADX INFO: renamed from: N5, reason: from getter */
    public HotelSpot getHotelSpot() {
        return this.hotelSpot;
    }

    public String Nn() {
        return getHotelName();
    }

    public void O4(HotelSpot hotelSpot) {
        this.hotelSpot = hotelSpot;
    }

    public HotelRoom On() {
        return getHotelRoom();
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public String getReservationName() {
        return this.reservationName;
    }

    /* JADX INFO: renamed from: P3, reason: from getter */
    public String getHotelCodeValue() {
        return this.hotelCodeValue;
    }

    /* JADX INFO: renamed from: P5, reason: from getter */
    public String getHotelName() {
        return this.hotelName;
    }

    public HotelSpot Pn() {
        return getHotelSpot();
    }

    public void Q0(String str) {
        this.reservationNo = str;
    }

    public Date Qn() {
        return getReceiptDatetime();
    }

    public String Rn() {
        return getReservationName();
    }

    /* JADX INFO: renamed from: S4, reason: from getter */
    public HotelRoom getHotelRoom() {
        return this.hotelRoom;
    }

    @Override // M7.f
    /* JADX INFO: renamed from: S9 */
    public String getReceiptNo() {
        return getReceiptNo();
    }

    public String Sn() {
        return getReservationNo();
    }

    public boolean Tn() {
        return getSmartCheckinFlag();
    }

    public Integer Un() {
        return getStayDays();
    }

    public void V4(boolean z10) {
        this.smartCheckinFlag = z10;
    }

    public Date Vn() {
        return getUseDate();
    }

    public void Wn(String str) {
        C4448t.f(str, "<set-?>");
        N(str);
    }

    public void X5(String str) {
        this.hotelName = str;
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

    /* JADX INFO: renamed from: d0, reason: from getter */
    public W getDisplayDates() {
        return this.displayDates;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelReservationV2)) {
            return false;
        }
        HotelReservationV2 hotelReservationV2 = (HotelReservationV2) other;
        return C4448t.a(getId(), hotelReservationV2.getId()) && getOwner() == hotelReservationV2.getOwner() && C4448t.a(getUrl(), hotelReservationV2.getUrl()) && C4448t.a(Kn(), hotelReservationV2.Kn()) && C4448t.a(getReceiptNo(), hotelReservationV2.getReceiptNo()) && C4448t.a(Sn(), hotelReservationV2.Sn()) && C4448t.a(Qn(), hotelReservationV2.Qn()) && C4448t.a(Hn(), hotelReservationV2.Hn()) && C4448t.a(Rn(), hotelReservationV2.Rn()) && getAllInclusive() == hotelReservationV2.getAllInclusive() && C4448t.a(Pn(), hotelReservationV2.Pn()) && C4448t.a(Vn(), hotelReservationV2.Vn()) && C4448t.a(Fn(), hotelReservationV2.Fn()) && C4448t.a(Jn(), hotelReservationV2.Jn()) && C4448t.a(In(), hotelReservationV2.In()) && C4448t.a(Mn(), hotelReservationV2.Mn()) && C4448t.a(Nn(), hotelReservationV2.Nn()) && Tn() == hotelReservationV2.Tn() && C4448t.a(Un(), hotelReservationV2.Un()) && C4448t.a(On(), hotelReservationV2.On()) && C4448t.a(Gn(), hotelReservationV2.Gn());
    }

    @Override // M7.e
    public String getId() {
        return getId();
    }

    @Override // M7.c
    public String getLatitude() {
        HotelSpot hotelSpotPn = Pn();
        if (hotelSpotPn != null) {
            return hotelSpotPn.getLatitude();
        }
        return null;
    }

    @Override // M7.c
    public String getLongitude() {
        HotelSpot hotelSpotPn = Pn();
        if (hotelSpotPn != null) {
            return hotelSpotPn.getLongitude();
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
        HotelSpot hotelSpotPn = Pn();
        return (hotelSpotPn == null || (name = hotelSpotPn.getName()) == null) ? "" : name;
    }

    public void h(String str) {
        this.title = str;
    }

    public void h0(String str) {
        this.receiptNo = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + Kn().hashCode()) * 31) + getReceiptNo().hashCode()) * 31) + Sn().hashCode()) * 31) + Qn().hashCode()) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (Rn() == null ? 0 : Rn().hashCode())) * 31) + Boolean.hashCode(getAllInclusive())) * 31) + (Pn() == null ? 0 : Pn().hashCode())) * 31) + Vn().hashCode()) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + In().hashCode()) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (Nn() == null ? 0 : Nn().hashCode())) * 31) + Boolean.hashCode(Tn())) * 31) + (Un() == null ? 0 : Un().hashCode())) * 31) + (On() != null ? On().hashCode() : 0)) * 31) + Gn().hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public Date getUseDate() {
        return this.useDate;
    }

    @Override // M7.e
    /* JADX INFO: renamed from: i9 */
    public String getUrl() {
        return getUrl();
    }

    public void k0(W w10) {
        this.displayDates = w10;
    }

    public void kj(Integer num) {
        this.stayDays = num;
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
        HotelSpot hotelSpotPn = Pn();
        if (hotelSpotPn != null) {
            return hotelSpotPn.getInsideMap();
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

    public void of(HotelRoom hotelRoom) {
        this.hotelRoom = hotelRoom;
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

    public String toString() {
        return "HotelReservationV2(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + Kn() + ", receiptNo=" + getReceiptNo() + ", reservationNo=" + Sn() + ", receiptDatetime=" + Qn() + ", changeReceiptDatetime=" + Hn() + ", reservationName=" + Rn() + ", allInclusive=" + getAllInclusive() + ", hotelSpot=" + Pn() + ", useDate=" + Vn() + ", adultNum=" + Fn() + ", childNum=" + Jn() + ", childDetails=" + In() + ", hotelCodeValue=" + Mn() + ", hotelName=" + Nn() + ", smartCheckinFlag=" + Tn() + ", stayDays=" + Un() + ", hotelRoom=" + On() + ", analyticsName=" + Gn() + ")";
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

    /* JADX INFO: renamed from: v5, reason: from getter */
    public Integer getStayDays() {
        return this.stayDays;
    }

    public void w0(Date date) {
        this.receiptDatetime = date;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: wd */
    public int getSelectedIconRes() {
        return getAllInclusive() ? R$drawable.icon_vacation_package_05 : R$drawable.icon_hotel_02;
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

    public void z3(String str) {
        this.hotelCodeValue = str;
    }

    @Override // M7.f
    /* JADX INFO: renamed from: za */
    public boolean getAllInclusive() {
        return getAllInclusive();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ HotelReservationV2(String str, boolean z10, String str2, W w10, String str3, String str4, Date date, Date date2, String str5, boolean z11, HotelSpot hotelSpot, Date date3, Integer num, Integer num2, W w11, String str6, String str7, boolean z12, Integer num3, HotelRoom hotelRoom, String str8, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? new W() : w10, (i10 & 16) != 0 ? "" : str3, (i10 & 32) != 0 ? "" : str4, (i10 & 64) != 0 ? new Date() : date, (i10 & 128) != 0 ? null : date2, (i10 & 256) != 0 ? null : str5, (i10 & 512) != 0 ? false : z11, (i10 & 1024) != 0 ? null : hotelSpot, (i10 & 2048) != 0 ? new Date() : date3, (i10 & 4096) != 0 ? null : num, (i10 & 8192) != 0 ? null : num2, (i10 & 16384) != 0 ? new W() : w11, (i10 & 32768) != 0 ? null : str6, (i10 & 65536) != 0 ? null : str7, (i10 & 131072) != 0 ? false : z12, (i10 & 262144) != 0 ? null : num3, (i10 & 524288) != 0 ? null : hotelRoom, (i10 & 1048576) != 0 ? "" : str8);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotelReservationV2(String id, boolean z10, String str, W<RealmString> displayDates, String receiptNo, String reservationNo, Date receiptDatetime, Date date, String str2, boolean z11, HotelSpot hotelSpot, Date useDate, Integer num, Integer num2, W<RealmString> childDetails, String str3, String str4, boolean z12, Integer num3, HotelRoom hotelRoom, String analyticsName) {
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
        O4(hotelSpot);
        a0(useDate);
        D1(num);
        A1(num2);
        o1(childDetails);
        z3(str3);
        X5(str4);
        V4(z12);
        kj(num3);
        of(hotelRoom);
        q(analyticsName);
        z("");
        p("");
        o("");
        h("");
    }
}
