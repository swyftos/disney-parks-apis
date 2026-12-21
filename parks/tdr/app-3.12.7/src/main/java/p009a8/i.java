package p009a8;

import L7.N;
import M7.a;
import M7.c;
import M7.f;
import io.realm.W;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: MobileOrderReserveInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\"\u0010$\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010#R$\u0010)\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0013\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010(R(\u00102\u001a\b\u0012\u0004\u0012\u00020+0*8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00106\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0013\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010(R\"\u0010:\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0013\u001a\u0004\b8\u0010\u0015\"\u0004\b9\u0010(R\"\u0010?\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010\u0017\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010>R\"\u0010C\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b@\u0010\u001b\u001a\u0004\bA\u0010\u001d\"\u0004\bB\u0010#R\"\u0010G\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010\u0013\u001a\u0004\bE\u0010\u0015\"\u0004\bF\u0010(R\"\u0010K\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bH\u0010\u0013\u001a\u0004\bI\u0010\u0015\"\u0004\bJ\u0010(R$\u0010O\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bL\u0010\u0013\u001a\u0004\bM\u0010\u0015\"\u0004\bN\u0010(R$\u0010S\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010\u0013\u001a\u0004\bQ\u0010\u0015\"\u0004\bR\u0010(R\"\u0010W\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bT\u0010\u001b\u001a\u0004\bU\u0010\u001d\"\u0004\bV\u0010#R\"\u0010_\u001a\u00020X8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010g\u001a\u00020`8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010k\u001a\u00020`8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bh\u0010b\u001a\u0004\bi\u0010d\"\u0004\bj\u0010fR\"\u0010o\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bl\u0010\u0013\u001a\u0004\bm\u0010\u0015\"\u0004\bn\u0010(¨\u0006p"}, d2 = {"La8/i;", "LM7/f;", "LM7/c;", "", "orderId", "Ljava/util/Date;", "startAt", "endAt", "", "isEnded", "LM7/a;", "facility", "detailUrl", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ZLM7/a;Ljava/lang/String;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;", "mobileOrderOrderInfo", "(Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;LM7/a;)V", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "b", "Ljava/util/Date;", "e", "()Ljava/util/Date;", "c", "Z", "f", "()Z", "LM7/a;", "()LM7/a;", "g", "getOwner", "setOwner", "(Z)V", "owner", "h", "i9", "setUrl", "(Ljava/lang/String;)V", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "i", "Lio/realm/W;", "getDisplayDates", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "displayDates", "j", "S9", "setReceiptNo", "receiptNo", "k", "getReservationNo", "setReservationNo", "reservationNo", "l", "getReceiptDatetime", "setReceiptDatetime", "(Ljava/util/Date;)V", "receiptDatetime", "m", "za", "setAllInclusive", "allInclusive", "n", "getId", "setId", "id", "o", "pl", "setMapId", "mapId", "p", "getLatitude", "setLatitude", "latitude", "q", "getLongitude", "setLongitude", "longitude", "r", "m5", "setInsideMap", "insideMap", "LL7/N;", "s", "LL7/N;", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "", "t", "I", "Ce", "()I", "setIconRes", "(I)V", "iconRes", "u", "wd", "setSelectedIconRes", "selectedIconRes", "v", "getTitle", "setTitle", "title", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i implements f, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String orderId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Date startAt;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Date endAt;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean isEnded;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final a facility;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String detailUrl;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean owner;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private String url;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private W<RealmString> displayDates;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private String receiptNo;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String reservationNo;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private Date receiptDatetime;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean allInclusive;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private N parkType;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private String title;

    public i(String orderId, Date startAt, Date endAt, boolean z10, a facility, String detailUrl) {
        C4448t.f(orderId, "orderId");
        C4448t.f(startAt, "startAt");
        C4448t.f(endAt, "endAt");
        C4448t.f(facility, "facility");
        C4448t.f(detailUrl, "detailUrl");
        this.orderId = orderId;
        this.startAt = startAt;
        this.endAt = endAt;
        this.isEnded = z10;
        this.facility = facility;
        this.detailUrl = detailUrl;
        this.displayDates = new W<>();
        this.receiptNo = "";
        this.reservationNo = "";
        this.receiptDatetime = new Date(0L);
        this.id = orderId;
        this.mapId = orderId + "MOBILEORDER";
        this.latitude = facility.getLatitude();
        this.longitude = facility.getLongitude();
        this.insideMap = facility.getInsideMap();
        this.parkType = facility.getParkType();
        this.iconRes = R$drawable.icon_eating_01;
        this.selectedIconRes = R$drawable.icon_eating_03;
        this.title = facility.getName();
    }

    @Override // M7.c
    public boolean Ba() {
        return c.a.a(this);
    }

    @Override // M7.c
    /* JADX INFO: renamed from: Ce, reason: from getter */
    public int getIconRes() {
        return this.iconRes;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: K6, reason: from getter */
    public N getParkType() {
        return this.parkType;
    }

    @Override // M7.f
    /* JADX INFO: renamed from: S9, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDetailUrl() {
        return this.detailUrl;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Date getEndAt() {
        return this.endAt;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final a getFacility() {
        return this.facility;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Date getStartAt() {
        return this.startAt;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsEnded() {
        return this.isEnded;
    }

    @Override // M7.e
    public String getId() {
        return this.id;
    }

    @Override // M7.c
    public String getLatitude() {
        return this.latitude;
    }

    @Override // M7.c
    public String getLongitude() {
        return this.longitude;
    }

    @Override // M7.e
    public boolean getOwner() {
        return this.owner;
    }

    @Override // M7.c
    public String getTitle() {
        return this.title;
    }

    @Override // M7.e
    /* JADX INFO: renamed from: i9, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: m5, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: pl, reason: from getter */
    public String getMapId() {
        return this.mapId;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: wd, reason: from getter */
    public int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    @Override // M7.f
    /* JADX INFO: renamed from: za, reason: from getter */
    public boolean getAllInclusive() {
        return this.allInclusive;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(MobileOrderOrderInfo mobileOrderOrderInfo, a facility) {
        this(mobileOrderOrderInfo.Gn(), mobileOrderOrderInfo.Hn(), mobileOrderOrderInfo.Fn(), mobileOrderOrderInfo.In(), facility, mobileOrderOrderInfo.i9());
        C4448t.f(mobileOrderOrderInfo, "mobileOrderOrderInfo");
        C4448t.f(facility, "facility");
    }
}
