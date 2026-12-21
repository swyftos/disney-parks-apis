package jp.tokyodisneyresort.portalapp.domain.data;

import L7.N;
import M7.c;
import M7.f;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3609x2;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: GuideTourReservationV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\bn\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bí\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0018\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\"\"\u0004\b,\u0010-R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u0010*\u001a\u0004\b5\u0010\"\"\u0004\b6\u0010-R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\f\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b=\u0010*\u001a\u0004\b>\u0010\"\"\u0004\b?\u0010-R\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010*\u001a\u0004\bA\u0010\"\"\u0004\bB\u0010-R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010HR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bL\u0010*\u001a\u0004\bM\u0010\"\"\u0004\bN\u0010-R\"\u0010\u0012\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bO\u0010/\u001a\u0004\bP\u00101\"\u0004\bQ\u00103R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bX\u0010*\u001a\u0004\bY\u0010\"\"\u0004\bZ\u0010-R\"\u0010\u0016\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b[\u0010D\u001a\u0004\b\\\u0010F\"\u0004\b]\u0010HR$\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b^\u0010D\u001a\u0004\b_\u0010F\"\u0004\b`\u0010HR\"\u0010\u0019\u001a\u00020\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010$\"\u0004\bd\u0010eR$\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR$\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bl\u0010g\u001a\u0004\bm\u0010i\"\u0004\bn\u0010kR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bo\u00108\u001a\u0004\bp\u0010:\"\u0004\bq\u0010<R$\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\br\u0010g\u001a\u0004\bs\u0010i\"\u0004\bt\u0010kR\"\u0010\u001e\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010*\u001a\u0004\bv\u0010\"\"\u0004\bw\u0010-R\"\u0010{\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bx\u0010*\u001a\u0004\by\u0010\"\"\u0004\bz\u0010-R$\u0010\u007f\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b|\u0010*\u001a\u0004\b}\u0010\"\"\u0004\b~\u0010-R(\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010*\u001a\u0005\b\u0081\u0001\u0010\"\"\u0005\b\u0082\u0001\u0010-R&\u0010\u0087\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010/\u001a\u0005\b\u0085\u0001\u00101\"\u0005\b\u0086\u0001\u00103R&\u0010\u008b\u0001\u001a\u00020\u00188V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010b\u001a\u0005\b\u0089\u0001\u0010$\"\u0005\b\u008a\u0001\u0010eR&\u0010\u008f\u0001\u001a\u00020\u00188V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010b\u001a\u0005\b\u008d\u0001\u0010$\"\u0005\b\u008e\u0001\u0010eR&\u0010\u0093\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010*\u001a\u0005\b\u0091\u0001\u0010\"\"\u0005\b\u0092\u0001\u0010-R,\u0010\u009a\u0001\u001a\u00030\u0094\u00012\b\u0010\u0095\u0001\u001a\u00030\u0094\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009b\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/GuideTourReservationV2;", "Lio/realm/c0;", "LM7/f;", "LM7/c;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "receiptNo", "reservationNo", "Ljava/util/Date;", "receiptDatetime", "changeReceiptDatetime", "reservationName", "allInclusive", "Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;", "eventProgram", "productName", "useDate", "useDateTime", "", "seqNum", "adultNum", "childNum", "childDetails", "wheelChairNum", "analyticsName", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/EventProgram;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ILjava/lang/Integer;Ljava/lang/Integer;Lio/realm/W;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "i9", "setUrl", "d", "Lio/realm/W;", "Kn", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "S9", "setReceiptNo", "f", "Pn", "setReservationNo", "g", "Ljava/util/Date;", "Nn", "()Ljava/util/Date;", "setReceiptDatetime", "(Ljava/util/Date;)V", "h", "Hn", "setChangeReceiptDatetime", "i", "On", "setReservationName", "j", "za", "setAllInclusive", "k", "Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;", "Ln", "()Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;", "setEventProgram", "(Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;)V", "l", "Mn", "setProductName", "m", "Rn", "setUseDate", "n", "Sn", "setUseDateTime", "o", "I", "Qn", "setSeqNum", "(I)V", "p", "Ljava/lang/Integer;", "Fn", "()Ljava/lang/Integer;", "setAdultNum", "(Ljava/lang/Integer;)V", "q", "Jn", "setChildNum", "r", "In", "setChildDetails", "s", "Tn", "setWheelChairNum", "t", "Gn", "setAnalyticsName", "u", "pl", "setMapId", "mapId", "v", "getLatitude", "setLatitude", "latitude", "w", "getLongitude", "setLongitude", "longitude", "x", "m5", "setInsideMap", "insideMap", "y", "Ce", "setIconRes", "iconRes", "z", "wd", "setSelectedIconRes", "selectedIconRes", "A", "getTitle", "setTitle", "title", "LL7/N;", "value", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class GuideTourReservationV2 extends AbstractC3465c0 implements f, c, InterfaceC3609x2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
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
    @p177n6.c("eventProgram")
    private EventProgram eventProgram;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("productName")
    private String productName;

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
    @p177n6.c("adultNum")
    private Integer adultNum;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("childNum")
    private Integer childNum;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("childDetails")
    private W<RealmString> childDetails;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("wheelChairNum")
    private Integer wheelChairNum;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private int selectedIconRes;

    /* JADX WARN: Multi-variable type inference failed */
    public GuideTourReservationV2() {
        this(null, false, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, null, null, null, 1048575, null);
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
        return getAllInclusive() ? R$drawable.icon_vacation_package_04 : R$drawable.icon_guide_tour_01;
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

    /* JADX INFO: renamed from: H6, reason: from getter */
    public EventProgram getEventProgram() {
        return this.eventProgram;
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
        N nK6;
        EventProgram eventProgramLn = Ln();
        return (eventProgramLn == null || (nK6 = eventProgramLn.K6()) == null) ? N.TDL : nK6;
    }

    public W<RealmString> Kn() {
        return getDisplayDates();
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    public EventProgram Ln() {
        return getEventProgram();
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

    public int Qn() {
        return getSeqNum();
    }

    public void R2(Integer num) {
        this.wheelChairNum = num;
    }

    public Date Rn() {
        return getUseDate();
    }

    /* JADX INFO: renamed from: S2, reason: from getter */
    public String getProductName() {
        return this.productName;
    }

    @Override // M7.f
    /* JADX INFO: renamed from: S9 */
    public String getReceiptNo() {
        return getReceiptNo();
    }

    public Date Sn() {
        return getUseDateTime();
    }

    public Integer Tn() {
        return getWheelChairNum();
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

    /* JADX INFO: renamed from: d1, reason: from getter */
    public int getSeqNum() {
        return this.seqNum;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuideTourReservationV2)) {
            return false;
        }
        GuideTourReservationV2 guideTourReservationV2 = (GuideTourReservationV2) other;
        return C4448t.a(getId(), guideTourReservationV2.getId()) && getOwner() == guideTourReservationV2.getOwner() && C4448t.a(getUrl(), guideTourReservationV2.getUrl()) && C4448t.a(Kn(), guideTourReservationV2.Kn()) && C4448t.a(getReceiptNo(), guideTourReservationV2.getReceiptNo()) && C4448t.a(Pn(), guideTourReservationV2.Pn()) && C4448t.a(Nn(), guideTourReservationV2.Nn()) && C4448t.a(Hn(), guideTourReservationV2.Hn()) && C4448t.a(On(), guideTourReservationV2.On()) && getAllInclusive() == guideTourReservationV2.getAllInclusive() && C4448t.a(Ln(), guideTourReservationV2.Ln()) && C4448t.a(Mn(), guideTourReservationV2.Mn()) && C4448t.a(Rn(), guideTourReservationV2.Rn()) && C4448t.a(Sn(), guideTourReservationV2.Sn()) && Qn() == guideTourReservationV2.Qn() && C4448t.a(Fn(), guideTourReservationV2.Fn()) && C4448t.a(Jn(), guideTourReservationV2.Jn()) && C4448t.a(In(), guideTourReservationV2.In()) && C4448t.a(Tn(), guideTourReservationV2.Tn()) && C4448t.a(Gn(), guideTourReservationV2.Gn());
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
        MeetingPlace meetingPlaceFn;
        EventProgram eventProgramLn = Ln();
        if (eventProgramLn == null || (meetingPlaceFn = eventProgramLn.Fn()) == null) {
            return null;
        }
        return meetingPlaceFn.getLatitude();
    }

    @Override // M7.c
    public String getLongitude() {
        MeetingPlace meetingPlaceFn;
        EventProgram eventProgramLn = Ln();
        if (eventProgramLn == null || (meetingPlaceFn = eventProgramLn.Fn()) == null) {
            return null;
        }
        return meetingPlaceFn.getLongitude();
    }

    @Override // M7.e
    public boolean getOwner() {
        return getOwner();
    }

    @Override // M7.c
    public String getTitle() {
        MeetingPlace meetingPlaceFn;
        String name;
        EventProgram eventProgramLn = Ln();
        return (eventProgramLn == null || (meetingPlaceFn = eventProgramLn.Fn()) == null || (name = meetingPlaceFn.getName()) == null) ? "" : name;
    }

    public void h(String str) {
        this.title = str;
    }

    public void h0(String str) {
        this.receiptNo = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + Kn().hashCode()) * 31) + getReceiptNo().hashCode()) * 31) + Pn().hashCode()) * 31) + Nn().hashCode()) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (On() == null ? 0 : On().hashCode())) * 31) + Boolean.hashCode(getAllInclusive())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + Rn().hashCode()) * 31) + (Sn() == null ? 0 : Sn().hashCode())) * 31) + Integer.hashCode(Qn())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + In().hashCode()) * 31) + (Tn() != null ? Tn().hashCode() : 0)) * 31) + Gn().hashCode();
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

    public void k6(EventProgram eventProgram) {
        this.eventProgram = eventProgram;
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
        EventProgram eventProgramLn = Ln();
        if (eventProgramLn != null) {
            return eventProgramLn.m5();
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
        return "GuideTourReservationV2(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + Kn() + ", receiptNo=" + getReceiptNo() + ", reservationNo=" + Pn() + ", receiptDatetime=" + Nn() + ", changeReceiptDatetime=" + Hn() + ", reservationName=" + On() + ", allInclusive=" + getAllInclusive() + ", eventProgram=" + Ln() + ", productName=" + Mn() + ", useDate=" + Rn() + ", useDateTime=" + Sn() + ", seqNum=" + Qn() + ", adultNum=" + Fn() + ", childNum=" + Jn() + ", childDetails=" + In() + ", wheelChairNum=" + Tn() + ", analyticsName=" + Gn() + ")";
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
        return getAllInclusive() ? R$drawable.icon_vacation_package_05 : R$drawable.icon_guide_tour_02;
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
    public /* synthetic */ GuideTourReservationV2(String str, boolean z10, String str2, W w10, String str3, String str4, Date date, Date date2, String str5, boolean z11, EventProgram eventProgram, String str6, Date date3, Date date4, int i10, Integer num, Integer num2, W w11, Integer num3, String str7, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? false : z10, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? new W() : w10, (i11 & 16) != 0 ? "" : str3, (i11 & 32) != 0 ? "" : str4, (i11 & 64) != 0 ? new Date() : date, (i11 & 128) != 0 ? null : date2, (i11 & 256) != 0 ? null : str5, (i11 & 512) != 0 ? false : z11, (i11 & 1024) != 0 ? null : eventProgram, (i11 & 2048) != 0 ? null : str6, (i11 & 4096) != 0 ? new Date() : date3, (i11 & 8192) != 0 ? null : date4, (i11 & 16384) != 0 ? 0 : i10, (i11 & 32768) != 0 ? null : num, (i11 & 65536) != 0 ? null : num2, (i11 & 131072) != 0 ? new W() : w11, (i11 & 262144) != 0 ? null : num3, (i11 & 524288) != 0 ? "" : str7);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GuideTourReservationV2(String id, boolean z10, String str, W<RealmString> displayDates, String receiptNo, String reservationNo, Date receiptDatetime, Date date, String str2, boolean z11, EventProgram eventProgram, String str3, Date useDate, Date date2, int i10, Integer num, Integer num2, W<RealmString> childDetails, Integer num3, String analyticsName) {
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
        k6(eventProgram);
        I2(str3);
        a0(useDate);
        g1(date2);
        q1(i10);
        D1(num);
        A1(num2);
        o1(childDetails);
        R2(num3);
        q(analyticsName);
        z("");
        p("");
        o("");
        h("");
    }
}
