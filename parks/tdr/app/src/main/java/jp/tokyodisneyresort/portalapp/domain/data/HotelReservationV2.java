package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0729v;
import O7.N;
import P7.c;
import P7.f;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1618v2;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: HotelReservationV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\bs\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bù\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010$\"\u0004\b.\u0010/R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010,\u001a\u0004\b7\u0010$\"\u0004\b8\u0010/R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\f\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010,\u001a\u0004\b@\u0010$\"\u0004\bA\u0010/R\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010,\u001a\u0004\bC\u0010$\"\u0004\bD\u0010/R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u0010F\u001a\u0004\bL\u0010H\"\u0004\bM\u0010JR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010,\u001a\u0004\bO\u0010$\"\u0004\bP\u0010/R\"\u0010\u0012\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u00101\u001a\u0004\bR\u00103\"\u0004\bS\u00105R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010\u0015\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bZ\u0010F\u001a\u0004\b[\u0010H\"\u0004\b\\\u0010JR$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bc\u0010^\u001a\u0004\bd\u0010`\"\u0004\be\u0010bR(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010:\u001a\u0004\bg\u0010<\"\u0004\bh\u0010>R$\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bi\u0010,\u001a\u0004\bj\u0010$\"\u0004\bk\u0010/R$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bl\u0010,\u001a\u0004\bm\u0010$\"\u0004\bn\u0010/R\"\u0010\u001c\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bo\u00101\u001a\u0004\bp\u00103\"\u0004\bq\u00105R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\br\u0010^\u001a\u0004\bs\u0010`\"\u0004\bt\u0010bR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\"\u0010 \u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b{\u0010,\u001a\u0004\b|\u0010$\"\u0004\b}\u0010/R$\u0010\u0081\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0013\n\u0004\b~\u0010,\u001a\u0004\b\u007f\u0010$\"\u0005\b\u0080\u0001\u0010/R(\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010,\u001a\u0005\b\u0083\u0001\u0010$\"\u0005\b\u0084\u0001\u0010/R(\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010,\u001a\u0005\b\u0087\u0001\u0010$\"\u0005\b\u0088\u0001\u0010/R&\u0010\u008d\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u00101\u001a\u0005\b\u008b\u0001\u00103\"\u0005\b\u008c\u0001\u00105R(\u0010\u0093\u0001\u001a\u00020\u00168V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0005\b\u0090\u0001\u0010&\"\u0006\b\u0091\u0001\u0010\u0092\u0001R'\u0010\u0096\u0001\u001a\u00020\u00168V@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u0094\u0001\u0010\u008f\u0001\u001a\u0004\b\u0005\u0010&\"\u0006\b\u0095\u0001\u0010\u0092\u0001R&\u0010\u009a\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010,\u001a\u0005\b\u0098\u0001\u0010$\"\u0005\b\u0099\u0001\u0010/R,\u0010¡\u0001\u001a\u00030\u009b\u00012\b\u0010\u009c\u0001\u001a\u00030\u009b\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R0\u0010§\u0001\u001a\u0005\u0018\u00010¢\u00012\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010¢\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001¨\u0006¨\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/HotelReservationV2;", "Lio/realm/c0;", "LP7/f;", "LP7/c;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "receiptNo", "reservationNo", "Ljava/util/Date;", "receiptDatetime", "changeReceiptDatetime", "reservationName", "allInclusive", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "hotelSpot", "useDate", "", "adultNum", "childNum", "childDetails", "hotelCodeValue", "hotelName", "smartCheckinFlag", "stayDays", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoom;", "hotelRoom", "analyticsName", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/HotelSpot;Ljava/util/Date;Ljava/lang/Integer;Ljava/lang/Integer;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoom;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "qn", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "e9", "setUrl", "d", "Lio/realm/W;", "en", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "L9", "setReceiptNo", "f", "mn", "setReservationNo", "g", "Ljava/util/Date;", "kn", "()Ljava/util/Date;", "setReceiptDatetime", "(Ljava/util/Date;)V", "h", "bn", "setChangeReceiptDatetime", "i", "ln", "setReservationName", "j", "ra", "setAllInclusive", "k", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "jn", "()Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "setHotelSpot", "(Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;)V", "l", "pn", "setUseDate", "m", "Ljava/lang/Integer;", "Zm", "()Ljava/lang/Integer;", "setAdultNum", "(Ljava/lang/Integer;)V", "n", "dn", "setChildNum", "o", "cn", "setChildDetails", "p", "gn", "setHotelCodeValue", "q", "hn", "setHotelName", "r", "nn", "setSmartCheckinFlag", "s", "on", "setStayDays", "t", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoom;", "in", "()Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoom;", "setHotelRoom", "(Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoom;)V", "u", "an", "setAnalyticsName", "v", "Ok", "setMapId", "mapId", "w", "getLatitude", "setLatitude", "latitude", "x", "getLongitude", "setLongitude", "longitude", "y", "m5", "setInsideMap", "insideMap", "z", "I", "ne", "setIconRes", "(I)V", "iconRes", "A", "setSelectedIconRes", "selectedIconRes", "B", "getTitle", "setTitle", "title", "LO7/N;", "value", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "LO7/v;", "fn", "()LO7/v;", "setHotelCode", "(LO7/v;)V", "hotelCode", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class HotelReservationV2 extends AbstractC1490c0 implements f, c, InterfaceC1618v2 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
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
    @p050r6.c("hotelSpot")
    private HotelSpot hotelSpot;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @p050r6.c("useDate")
    private Date useDate;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @p050r6.c("adultNum")
    private Integer adultNum;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @p050r6.c("childNum")
    private Integer childNum;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @p050r6.c("childDetails")
    private W<RealmString> childDetails;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @p050r6.c("hotelCode")
    private String hotelCodeValue;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @p050r6.c("hotelName")
    private String hotelName;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @p050r6.c("smartCheckinFlag")
    private boolean smartCheckinFlag;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @p050r6.c("stayDays")
    private Integer stayDays;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @p050r6.c("hotelRoom")
    private HotelRoom hotelRoom;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @p050r6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private int iconRes;

    /* JADX WARN: Multi-variable type inference failed */
    public HotelReservationV2() {
        this(null, false, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, null, null, null, 2097151, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: A6, reason: from getter */
    public boolean getSmartCheckinFlag() {
        return this.smartCheckinFlag;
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

    @Override // P7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        N parkType;
        HotelSpot hotelSpotJn = jn();
        return (hotelSpotJn == null || (parkType = hotelSpotJn.getParkType()) == null) ? N.TDL : parkType;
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

    public void Li(Integer num) {
        this.stayDays = num;
    }

    public void N(String str) {
        this.id = str;
    }

    /* JADX INFO: renamed from: N5, reason: from getter */
    public HotelSpot getHotelSpot() {
        return this.hotelSpot;
    }

    public void O4(HotelSpot hotelSpot) {
        this.hotelSpot = hotelSpot;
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

    /* JADX INFO: renamed from: P3, reason: from getter */
    public String getHotelCodeValue() {
        return this.hotelCodeValue;
    }

    /* JADX INFO: renamed from: P5, reason: from getter */
    public String getHotelName() {
        return this.hotelName;
    }

    public void Q0(String str) {
        this.reservationNo = str;
    }

    /* JADX INFO: renamed from: S4, reason: from getter */
    public HotelRoom getHotelRoom() {
        return this.hotelRoom;
    }

    public void V4(boolean z) {
        this.smartCheckinFlag = z;
    }

    public void X5(String str) {
        this.hotelName = str;
    }

    public void Ye(HotelRoom hotelRoom) {
        this.hotelRoom = hotelRoom;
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
        if (!(other instanceof HotelReservationV2)) {
            return false;
        }
        HotelReservationV2 hotelReservationV2 = (HotelReservationV2) other;
        return t.a(getId(), hotelReservationV2.getId()) && getOwner() == hotelReservationV2.getOwner() && t.a(getUrl(), hotelReservationV2.getUrl()) && t.a(en(), hotelReservationV2.en()) && t.a(getReceiptNo(), hotelReservationV2.getReceiptNo()) && t.a(mn(), hotelReservationV2.mn()) && t.a(kn(), hotelReservationV2.kn()) && t.a(bn(), hotelReservationV2.bn()) && t.a(ln(), hotelReservationV2.ln()) && getAllInclusive() == hotelReservationV2.getAllInclusive() && t.a(jn(), hotelReservationV2.jn()) && t.a(pn(), hotelReservationV2.pn()) && t.a(Zm(), hotelReservationV2.Zm()) && t.a(dn(), hotelReservationV2.dn()) && t.a(cn(), hotelReservationV2.cn()) && t.a(gn(), hotelReservationV2.gn()) && t.a(hn(), hotelReservationV2.hn()) && nn() == hotelReservationV2.nn() && t.a(on(), hotelReservationV2.on()) && t.a(in(), hotelReservationV2.in()) && t.a(an(), hotelReservationV2.an());
    }

    public EnumC0729v fn() {
        for (EnumC0729v enumC0729v : EnumC0729v.values()) {
            if (t.a(enumC0729v.getValue(), gn())) {
                return enumC0729v;
            }
        }
        return null;
    }

    @Override // P7.e
    public String getId() {
        return getId();
    }

    @Override // P7.c
    public String getLatitude() {
        HotelSpot hotelSpotJn = jn();
        if (hotelSpotJn != null) {
            return hotelSpotJn.getLatitude();
        }
        return null;
    }

    @Override // P7.c
    public String getLongitude() {
        HotelSpot hotelSpotJn = jn();
        if (hotelSpotJn != null) {
            return hotelSpotJn.getLongitude();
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
        HotelSpot hotelSpotJn = jn();
        return (hotelSpotJn == null || (name = hotelSpotJn.getName()) == null) ? "" : name;
    }

    public String gn() {
        return getHotelCodeValue();
    }

    public void h0(String str) {
        this.receiptNo = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + en().hashCode()) * 31) + getReceiptNo().hashCode()) * 31) + mn().hashCode()) * 31) + kn().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (ln() == null ? 0 : ln().hashCode())) * 31) + Boolean.hashCode(getAllInclusive())) * 31) + (jn() == null ? 0 : jn().hashCode())) * 31) + pn().hashCode()) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + cn().hashCode()) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + (hn() == null ? 0 : hn().hashCode())) * 31) + Boolean.hashCode(nn())) * 31) + (on() == null ? 0 : on().hashCode())) * 31) + (in() != null ? in().hashCode() : 0)) * 31) + an().hashCode();
    }

    public String hn() {
        return getHotelName();
    }

    public void i(String str) {
        this.title = str;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public Date getUseDate() {
        return this.useDate;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: id */
    public int getSelectedIconRes() {
        return getAllInclusive() ? R$drawable.icon_vacation_package_05 : R$drawable.icon_hotel_02;
    }

    public HotelRoom in() {
        return getHotelRoom();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public HotelSpot jn() {
        return getHotelSpot();
    }

    public void k0(W w) {
        this.displayDates = w;
    }

    public Date kn() {
        return getReceiptDatetime();
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    public String ln() {
        return getReservationName();
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getLatitude() {
        return this.latitude;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: m5 */
    public boolean getInsideMap() {
        HotelSpot hotelSpotJn = jn();
        if (hotelSpotJn != null) {
            return hotelSpotJn.getInsideMap();
        }
        return false;
    }

    public String mn() {
        return getReservationNo();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getLongitude() {
        return this.longitude;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: ne */
    public int getIconRes() {
        return getAllInclusive() ? R$drawable.icon_vacation_package_04 : R$drawable.icon_hotel_01;
    }

    public boolean nn() {
        return getSmartCheckinFlag();
    }

    public void o(String str) {
        this.longitude = str;
    }

    public void o1(W w) {
        this.childDetails = w;
    }

    public Integer on() {
        return getStayDays();
    }

    public void p(String str) {
        this.latitude = str;
    }

    public Date pn() {
        return getUseDate();
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    public void qn(String str) {
        t.f(str, "<set-?>");
        N(str);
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
        return "HotelReservationV2(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + en() + ", receiptNo=" + getReceiptNo() + ", reservationNo=" + mn() + ", receiptDatetime=" + kn() + ", changeReceiptDatetime=" + bn() + ", reservationName=" + ln() + ", allInclusive=" + getAllInclusive() + ", hotelSpot=" + jn() + ", useDate=" + pn() + ", adultNum=" + Zm() + ", childNum=" + dn() + ", childDetails=" + cn() + ", hotelCodeValue=" + gn() + ", hotelName=" + hn() + ", smartCheckinFlag=" + nn() + ", stayDays=" + on() + ", hotelRoom=" + in() + ", analyticsName=" + an() + ")";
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

    public void z3(String str) {
        this.hotelCodeValue = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ HotelReservationV2(String str, boolean z, String str2, W w, String str3, String str4, Date date, Date date2, String str5, boolean z2, HotelSpot hotelSpot, Date date3, Integer num, Integer num2, W w2, String str6, String str7, boolean z3, Integer num3, HotelRoom hotelRoom, String str8, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? new W() : w, (i & 16) != 0 ? "" : str3, (i & 32) != 0 ? "" : str4, (i & 64) != 0 ? new Date() : date, (i & 128) != 0 ? null : date2, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? false : z2, (i & 1024) != 0 ? null : hotelSpot, (i & 2048) != 0 ? new Date() : date3, (i & 4096) != 0 ? null : num, (i & 8192) != 0 ? null : num2, (i & 16384) != 0 ? new W() : w2, (i & 32768) != 0 ? null : str6, (i & 65536) != 0 ? null : str7, (i & 131072) != 0 ? false : z3, (i & 262144) != 0 ? null : num3, (i & 524288) != 0 ? null : hotelRoom, (i & 1048576) != 0 ? "" : str8);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotelReservationV2(String str, boolean z, String str2, W<RealmString> w, String str3, String str4, Date date, Date date2, String str5, boolean z2, HotelSpot hotelSpot, Date date3, Integer num, Integer num2, W<RealmString> w2, String str6, String str7, boolean z3, Integer num3, HotelRoom hotelRoom, String str8) {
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
        O4(hotelSpot);
        a0(date3);
        C1(num);
        z1(num2);
        o1(w2);
        z3(str6);
        X5(str7);
        V4(z3);
        Li(num3);
        Ye(hotelRoom);
        q(str8);
        z("");
        p("");
        o("");
        i("");
    }
}
