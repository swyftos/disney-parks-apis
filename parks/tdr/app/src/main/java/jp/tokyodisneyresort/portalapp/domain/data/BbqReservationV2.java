package jp.tokyodisneyresort.portalapp.domain.data;

import O7.N;
import P7.c;
import P7.f;
import io.realm.AbstractC1490c0;
import io.realm.B1;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: BbqReservationV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\bm\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bé\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\"\"\u0004\b,\u0010-R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u0010*\u001a\u0004\b5\u0010\"\"\u0004\b6\u0010-R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\f\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b=\u0010*\u001a\u0004\b>\u0010\"\"\u0004\b?\u0010-R\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010*\u001a\u0004\bA\u0010\"\"\u0004\bB\u0010-R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010HR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bL\u0010*\u001a\u0004\bM\u0010\"\"\u0004\bN\u0010-R\"\u0010\u0012\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bO\u0010/\u001a\u0004\bP\u00101\"\u0004\bQ\u00103R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bX\u0010*\u001a\u0004\bY\u0010\"\"\u0004\bZ\u0010-R\"\u0010\u0016\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b[\u0010D\u001a\u0004\b\\\u0010F\"\u0004\b]\u0010HR$\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b^\u0010D\u001a\u0004\b_\u0010F\"\u0004\b`\u0010HR\"\u0010\u0019\u001a\u00020\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010$\"\u0004\bd\u0010eR$\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010*\u001a\u0004\bg\u0010\"\"\u0004\bh\u0010-R$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bi\u0010*\u001a\u0004\bj\u0010\"\"\u0004\bk\u0010-R$\u0010\u001c\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR$\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\br\u0010m\u001a\u0004\bs\u0010o\"\u0004\bt\u0010qR\"\u0010\u001e\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010*\u001a\u0004\bv\u0010\"\"\u0004\bw\u0010-R\"\u0010{\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bx\u0010*\u001a\u0004\by\u0010\"\"\u0004\bz\u0010-R$\u0010\u007f\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b|\u0010*\u001a\u0004\b}\u0010\"\"\u0004\b~\u0010-R(\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010*\u001a\u0005\b\u0081\u0001\u0010\"\"\u0005\b\u0082\u0001\u0010-R&\u0010\u0087\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010/\u001a\u0005\b\u0085\u0001\u00101\"\u0005\b\u0086\u0001\u00103R&\u0010\u008b\u0001\u001a\u00020\u00188V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010b\u001a\u0005\b\u0089\u0001\u0010$\"\u0005\b\u008a\u0001\u0010eR%\u0010\u008e\u0001\u001a\u00020\u00188V@\u0016X\u0096\u000e¢\u0006\u0014\n\u0005\b\u008c\u0001\u0010b\u001a\u0004\b\u0005\u0010$\"\u0005\b\u008d\u0001\u0010eR&\u0010\u0092\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010*\u001a\u0005\b\u0090\u0001\u0010\"\"\u0005\b\u0091\u0001\u0010-R,\u0010\u0099\u0001\u001a\u00030\u0093\u00012\b\u0010\u0094\u0001\u001a\u00030\u0093\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001¨\u0006\u009a\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/BbqReservationV2;", "Lio/realm/c0;", "LP7/f;", "LP7/c;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "receiptNo", "reservationNo", "Ljava/util/Date;", "receiptDatetime", "changeReceiptDatetime", "reservationName", "allInclusive", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "shop", "productName", "useDate", "useDateTime", "", "seqNum", "userName", "userAge", "wheelChairNum", "stretcherNum", "analyticsName", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/Shop;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "on", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "e9", "setUrl", "d", "Lio/realm/W;", "bn", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "L9", "setReceiptNo", "f", "fn", "setReservationNo", "g", "Ljava/util/Date;", "dn", "()Ljava/util/Date;", "setReceiptDatetime", "(Ljava/util/Date;)V", "h", "an", "setChangeReceiptDatetime", "i", "en", "setReservationName", "j", "ra", "setAllInclusive", "k", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "hn", "()Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "setShop", "(Ljp/tokyodisneyresort/portalapp/domain/data/Shop;)V", "l", "cn", "setProductName", "m", "jn", "setUseDate", "n", "kn", "setUseDateTime", "o", "I", "gn", "setSeqNum", "(I)V", "p", "mn", "setUserName", "q", "ln", "setUserAge", "r", "Ljava/lang/Integer;", "nn", "()Ljava/lang/Integer;", "setWheelChairNum", "(Ljava/lang/Integer;)V", "s", "in", "setStretcherNum", "t", "Zm", "setAnalyticsName", "u", "Ok", "setMapId", "mapId", "v", "getLatitude", "setLatitude", "latitude", "w", "getLongitude", "setLongitude", "longitude", "x", "m5", "setInsideMap", "insideMap", "y", "ne", "setIconRes", "iconRes", "z", "setSelectedIconRes", "selectedIconRes", "A", "getTitle", "setTitle", "title", "LO7/N;", "value", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class BbqReservationV2 extends AbstractC1490c0 implements f, c, B1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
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
    @p050r6.c("shop")
    private Shop shop;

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
    @p050r6.c("userName")
    private String userName;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @p050r6.c("userAge")
    private String userAge;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @p050r6.c("wheelChairNum")
    private Integer wheelChairNum;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @p050r6.c("stretcherNum")
    private Integer stretcherNum;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @p050r6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private int selectedIconRes;

    /* JADX WARN: Multi-variable type inference failed */
    public BbqReservationV2() {
        this(null, false, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, null, null, null, 1048575, null);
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

    /* JADX INFO: renamed from: D, reason: from getter */
    public int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    /* JADX INFO: renamed from: Dk, reason: from getter */
    public Shop getShop() {
        return this.shop;
    }

    public void E0(boolean z) {
        this.allInclusive = z;
    }

    public void F0(String str) {
        this.reservationName = str;
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public Date getChangeReceiptDatetime() {
        return this.changeReceiptDatetime;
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
        Shop shopHn = hn();
        return (shopHn == null || (parkType = shopHn.getParkType()) == null) ? N.TDL : parkType;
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

    public String Zm() {
        return getAnalyticsName();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    public void a0(Date date) {
        this.useDate = date;
    }

    public void ab(String str) {
        this.userAge = str;
    }

    /* JADX INFO: renamed from: af, reason: from getter */
    public String getUserAge() {
        return this.userAge;
    }

    public Date an() {
        return getChangeReceiptDatetime();
    }

    public W<RealmString> bn() {
        return getDisplayDates();
    }

    /* JADX INFO: renamed from: cl, reason: from getter */
    public String getUserName() {
        return this.userName;
    }

    public String cn() {
        return getProductName();
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public W getDisplayDates() {
        return this.displayDates;
    }

    /* JADX INFO: renamed from: d1, reason: from getter */
    public int getSeqNum() {
        return this.seqNum;
    }

    public Date dn() {
        return getReceiptDatetime();
    }

    @Override // P7.e
    /* JADX INFO: renamed from: e9 */
    public String getUrl() {
        return getUrl();
    }

    public String en() {
        return getReservationName();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BbqReservationV2)) {
            return false;
        }
        BbqReservationV2 bbqReservationV2 = (BbqReservationV2) other;
        return t.a(getId(), bbqReservationV2.getId()) && getOwner() == bbqReservationV2.getOwner() && t.a(getUrl(), bbqReservationV2.getUrl()) && t.a(bn(), bbqReservationV2.bn()) && t.a(getReceiptNo(), bbqReservationV2.getReceiptNo()) && t.a(fn(), bbqReservationV2.fn()) && t.a(dn(), bbqReservationV2.dn()) && t.a(an(), bbqReservationV2.an()) && t.a(en(), bbqReservationV2.en()) && getAllInclusive() == bbqReservationV2.getAllInclusive() && t.a(hn(), bbqReservationV2.hn()) && t.a(cn(), bbqReservationV2.cn()) && t.a(jn(), bbqReservationV2.jn()) && t.a(kn(), bbqReservationV2.kn()) && gn() == bbqReservationV2.gn() && t.a(mn(), bbqReservationV2.mn()) && t.a(ln(), bbqReservationV2.ln()) && t.a(nn(), bbqReservationV2.nn()) && t.a(in(), bbqReservationV2.in()) && t.a(Zm(), bbqReservationV2.Zm());
    }

    public String fn() {
        return getReservationNo();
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
        Shop shopHn = hn();
        if (shopHn != null) {
            return shopHn.getLatitude();
        }
        return null;
    }

    @Override // P7.c
    public String getLongitude() {
        Shop shopHn = hn();
        if (shopHn != null) {
            return shopHn.getLongitude();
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
        Shop shopHn = hn();
        return (shopHn == null || (name = shopHn.getName()) == null) ? "" : name;
    }

    public int gn() {
        return getSeqNum();
    }

    public void h0(String str) {
        this.receiptNo = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + bn().hashCode()) * 31) + getReceiptNo().hashCode()) * 31) + fn().hashCode()) * 31) + dn().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + Boolean.hashCode(getAllInclusive())) * 31) + (hn() == null ? 0 : hn().hashCode())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + jn().hashCode()) * 31) + (kn() == null ? 0 : kn().hashCode())) * 31) + Integer.hashCode(gn())) * 31) + (mn() == null ? 0 : mn().hashCode())) * 31) + (ln() == null ? 0 : ln().hashCode())) * 31) + (nn() == null ? 0 : nn().hashCode())) * 31) + (in() != null ? in().hashCode() : 0)) * 31) + Zm().hashCode();
    }

    public Shop hn() {
        return getShop();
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
        return getAllInclusive() ? R$drawable.icon_vacation_package_05 : R$drawable.icon_bbq_02;
    }

    public Integer in() {
        return getStretcherNum();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public Date jn() {
        return getUseDate();
    }

    public void k0(W w) {
        this.displayDates = w;
    }

    public Date kn() {
        return getUseDateTime();
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    public String ln() {
        return getUserAge();
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getLatitude() {
        return this.latitude;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: m5 */
    public boolean getInsideMap() {
        Shop shopHn = hn();
        if (shopHn != null) {
            return shopHn.getInsideMap();
        }
        return false;
    }

    public String mn() {
        return getUserName();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getLongitude() {
        return this.longitude;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: ne */
    public int getIconRes() {
        return getAllInclusive() ? R$drawable.icon_vacation_package_04 : R$drawable.icon_bbq_03;
    }

    public Integer nn() {
        return getWheelChairNum();
    }

    public void o(String str) {
        this.longitude = str;
    }

    /* JADX INFO: renamed from: o3, reason: from getter */
    public Integer getStretcherNum() {
        return this.stretcherNum;
    }

    public void o8(String str) {
        this.userName = str;
    }

    public void on(String str) {
        t.f(str, "<set-?>");
        N(str);
    }

    public void p(String str) {
        this.latitude = str;
    }

    public void pm(Shop shop) {
        this.shop = shop;
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    public void q1(int i) {
        this.seqNum = i;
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
        return "BbqReservationV2(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + bn() + ", receiptNo=" + getReceiptNo() + ", reservationNo=" + fn() + ", receiptDatetime=" + dn() + ", changeReceiptDatetime=" + an() + ", reservationName=" + en() + ", allInclusive=" + getAllInclusive() + ", shop=" + hn() + ", productName=" + cn() + ", useDate=" + jn() + ", useDateTime=" + kn() + ", seqNum=" + gn() + ", userName=" + mn() + ", userAge=" + ln() + ", wheelChairNum=" + nn() + ", stretcherNum=" + in() + ", analyticsName=" + Zm() + ")";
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

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ BbqReservationV2(String str, boolean z, String str2, W w, String str3, String str4, Date date, Date date2, String str5, boolean z2, Shop shop, String str6, Date date3, Date date4, int i, String str7, String str8, Integer num, Integer num2, String str9, int i2, k kVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? new W() : w, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? new Date() : date, (i2 & 128) != 0 ? null : date2, (i2 & 256) != 0 ? null : str5, (i2 & 512) != 0 ? false : z2, (i2 & 1024) != 0 ? null : shop, (i2 & 2048) != 0 ? null : str6, (i2 & 4096) != 0 ? new Date() : date3, (i2 & 8192) != 0 ? null : date4, (i2 & 16384) != 0 ? 0 : i, (i2 & 32768) != 0 ? null : str7, (i2 & 65536) != 0 ? null : str8, (i2 & 131072) != 0 ? null : num, (i2 & 262144) != 0 ? null : num2, (i2 & 524288) != 0 ? "" : str9);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BbqReservationV2(String str, boolean z, String str2, W<RealmString> w, String str3, String str4, Date date, Date date2, String str5, boolean z2, Shop shop, String str6, Date date3, Date date4, int i, String str7, String str8, Integer num, Integer num2, String str9) {
        t.f(str, "id");
        t.f(w, "displayDates");
        t.f(str3, "receiptNo");
        t.f(str4, "reservationNo");
        t.f(date, "receiptDatetime");
        t.f(date3, "useDate");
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
        pm(shop);
        I2(str6);
        a0(date3);
        g1(date4);
        q1(i);
        o8(str7);
        ab(str8);
        R2(num);
        r3(num2);
        q(str9);
        z("");
        p("");
        o("");
        i("");
    }
}
