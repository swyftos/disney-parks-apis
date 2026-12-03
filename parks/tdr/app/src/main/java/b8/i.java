package b8;

import O7.N;
import io.realm.W;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: MobileOrderReserveInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\"\u0010$\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010#R$\u0010)\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0013\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010(R(\u00102\u001a\b\u0012\u0004\u0012\u00020+0*8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00106\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0013\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010(R\"\u0010:\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0013\u001a\u0004\b8\u0010\u0015\"\u0004\b9\u0010(R\"\u0010?\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010\u0017\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010>R\"\u0010C\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b@\u0010\u001b\u001a\u0004\bA\u0010\u001d\"\u0004\bB\u0010#R\"\u0010G\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010\u0013\u001a\u0004\bE\u0010\u0015\"\u0004\bF\u0010(R\"\u0010K\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bH\u0010\u0013\u001a\u0004\bI\u0010\u0015\"\u0004\bJ\u0010(R$\u0010O\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bL\u0010\u0013\u001a\u0004\bM\u0010\u0015\"\u0004\bN\u0010(R$\u0010S\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010\u0013\u001a\u0004\bQ\u0010\u0015\"\u0004\bR\u0010(R\"\u0010W\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bT\u0010\u001b\u001a\u0004\bU\u0010\u001d\"\u0004\bV\u0010#R\"\u0010_\u001a\u00020X8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010g\u001a\u00020`8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010j\u001a\u00020`8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bh\u0010b\u001a\u0004\bG\u0010d\"\u0004\bi\u0010fR\"\u0010n\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bk\u0010\u0013\u001a\u0004\bl\u0010\u0015\"\u0004\bm\u0010(¨\u0006o"}, d2 = {"Lb8/i;", "LP7/f;", "LP7/c;", "", "orderId", "Ljava/util/Date;", "startAt", "endAt", "", "isEnded", "LP7/a;", "facility", "detailUrl", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ZLP7/a;Ljava/lang/String;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;", "mobileOrderOrderInfo", "(Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;LP7/a;)V", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "b", "Ljava/util/Date;", "e", "()Ljava/util/Date;", "c", "Z", "f", "()Z", "LP7/a;", "()LP7/a;", "g", "getOwner", "setOwner", "(Z)V", "owner", "h", "e9", "setUrl", "(Ljava/lang/String;)V", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "i", "Lio/realm/W;", "getDisplayDates", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "displayDates", "j", "L9", "setReceiptNo", "receiptNo", "k", "getReservationNo", "setReservationNo", "reservationNo", "l", "getReceiptDatetime", "setReceiptDatetime", "(Ljava/util/Date;)V", "receiptDatetime", "m", "ra", "setAllInclusive", "allInclusive", "n", "getId", "setId", "id", "o", "Ok", "setMapId", "mapId", "p", "getLatitude", "setLatitude", "latitude", "q", "getLongitude", "setLongitude", "longitude", "r", "m5", "setInsideMap", "insideMap", "LO7/N;", "s", "LO7/N;", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "", "t", "I", "ne", "()I", "setIconRes", "(I)V", "iconRes", "u", "setSelectedIconRes", "selectedIconRes", "v", "getTitle", "setTitle", "title", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i implements P7.f, P7.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String orderId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Date startAt;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Date endAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean isEnded;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final P7.a facility;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String detailUrl;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean owner;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private String url;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private W<RealmString> displayDates;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private String receiptNo;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private String reservationNo;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Date receiptDatetime;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean allInclusive;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private N parkType;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private String title;

    public i(String str, Date date, Date date2, boolean z, P7.a aVar, String str2) {
        t.f(str, "orderId");
        t.f(date, "startAt");
        t.f(date2, "endAt");
        t.f(aVar, "facility");
        t.f(str2, "detailUrl");
        this.orderId = str;
        this.startAt = date;
        this.endAt = date2;
        this.isEnded = z;
        this.facility = aVar;
        this.detailUrl = str2;
        this.displayDates = new W<>();
        this.receiptNo = "";
        this.reservationNo = "";
        this.receiptDatetime = new Date(0L);
        this.id = str;
        this.mapId = str + "MOBILEORDER";
        this.latitude = aVar.getLatitude();
        this.longitude = aVar.getLongitude();
        this.insideMap = aVar.getInsideMap();
        this.parkType = aVar.getParkType();
        this.iconRes = R$drawable.icon_eating_01;
        this.selectedIconRes = R$drawable.icon_eating_03;
        this.title = aVar.getName();
    }

    @Override // P7.c
    /* JADX INFO: renamed from: K6, reason: from getter */
    public N getParkType() {
        return this.parkType;
    }

    @Override // P7.f
    /* JADX INFO: renamed from: L9, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: Ok, reason: from getter */
    public String getMapId() {
        return this.mapId;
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
    public final P7.a getFacility() {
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

    @Override // P7.e
    /* JADX INFO: renamed from: e9, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsEnded() {
        return this.isEnded;
    }

    @Override // P7.e
    public String getId() {
        return this.id;
    }

    @Override // P7.c
    public String getLatitude() {
        return this.latitude;
    }

    @Override // P7.c
    public String getLongitude() {
        return this.longitude;
    }

    @Override // P7.e
    public boolean getOwner() {
        return this.owner;
    }

    @Override // P7.c
    public String getTitle() {
        return this.title;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: id, reason: from getter */
    public int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: m5, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: ne, reason: from getter */
    public int getIconRes() {
        return this.iconRes;
    }

    @Override // P7.f
    /* JADX INFO: renamed from: ra, reason: from getter */
    public boolean getAllInclusive() {
        return this.allInclusive;
    }

    @Override // P7.c
    public boolean ta() {
        return P7.c.a.a(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(MobileOrderOrderInfo mobileOrderOrderInfo, P7.a aVar) {
        this(mobileOrderOrderInfo.an(), mobileOrderOrderInfo.bn(), mobileOrderOrderInfo.Zm(), mobileOrderOrderInfo.cn(), aVar, mobileOrderOrderInfo.e9());
        t.f(mobileOrderOrderInfo, "mobileOrderOrderInfo");
        t.f(aVar, "facility");
    }
}
