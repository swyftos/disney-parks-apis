package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1461v;
import L7.N;
import M7.c;
import M7.e;
import io.realm.AbstractC3465c0;
import io.realm.L2;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: NehopsHotelReservation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\bb\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B¹\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010*R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u0010'\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u0010*R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\f\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010'\u001a\u0004\b;\u0010\u001f\"\u0004\b<\u0010*R\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b=\u0010'\u001a\u0004\b>\u0010\u001f\"\u0004\b?\u0010*R$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010'\u001a\u0004\bA\u0010\u001f\"\u0004\bB\u0010*R$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010'\u001a\u0004\bD\u0010\u001f\"\u0004\bE\u0010*R\"\u0010\u0011\u001a\u00020\u00108\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010\u0013\u001a\u00020\u00128\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010!\"\u0004\bO\u0010PR\"\u0010\u0014\u001a\u00020\u00128\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u0010M\u001a\u0004\bR\u0010!\"\u0004\bS\u0010PR\"\u0010\u0015\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010'\u001a\u0004\bU\u0010\u001f\"\u0004\bV\u0010*R\"\u0010\u0016\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010,\u001a\u0004\bX\u0010.\"\u0004\bY\u00100R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010'\u001a\u0004\bg\u0010\u001f\"\u0004\bh\u0010*R\"\u0010l\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bi\u0010'\u001a\u0004\bj\u0010\u001f\"\u0004\bk\u0010*R$\u0010p\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bm\u0010'\u001a\u0004\bn\u0010\u001f\"\u0004\bo\u0010*R$\u0010t\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bq\u0010'\u001a\u0004\br\u0010\u001f\"\u0004\bs\u0010*R\"\u0010x\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bu\u0010,\u001a\u0004\bv\u0010.\"\u0004\bw\u00100R\"\u0010|\u001a\u00020\u00128V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\by\u0010M\u001a\u0004\bz\u0010!\"\u0004\b{\u0010PR#\u0010\u0080\u0001\u001a\u00020\u00128V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b}\u0010M\u001a\u0004\b~\u0010!\"\u0004\b\u007f\u0010PR&\u0010\u0084\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010'\u001a\u0005\b\u0082\u0001\u0010\u001f\"\u0005\b\u0083\u0001\u0010*R,\u0010\u008b\u0001\u001a\u00030\u0085\u00012\b\u0010\u0086\u0001\u001a\u00030\u0085\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R0\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008c\u00012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u008c\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0092\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelReservation;", "Lio/realm/c0;", "LM7/e;", "LM7/c;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "nehopsAccountNo", "nehopsReservationNo", "agencyName", "hotelCodeValue", "Ljava/util/Date;", "useDate", "", "useGuestNum", "stayDays", "hotelName", "smartCheckinFlag", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "hotelSpot", "Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelRoom;", "hotelRoom", "analyticsName", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;IILjava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/HotelSpot;Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelRoom;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "Tn", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "i9", "setUrl", "d", "Lio/realm/W;", "Hn", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "Nn", "setNehopsAccountNo", "f", "On", "setNehopsReservationNo", "g", "Fn", "setAgencyName", "h", "Jn", "setHotelCodeValue", "i", "Ljava/util/Date;", "Rn", "()Ljava/util/Date;", "setUseDate", "(Ljava/util/Date;)V", "j", "I", "Sn", "setUseGuestNum", "(I)V", "k", "Qn", "setStayDays", "l", "Kn", "setHotelName", "m", "Pn", "setSmartCheckinFlag", "n", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "Mn", "()Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "setHotelSpot", "(Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;)V", "o", "Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelRoom;", "Ln", "()Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelRoom;", "setHotelRoom", "(Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelRoom;)V", "p", "Gn", "setAnalyticsName", "q", "pl", "setMapId", "mapId", "r", "getLatitude", "setLatitude", "latitude", "s", "getLongitude", "setLongitude", "longitude", "t", "m5", "setInsideMap", "insideMap", "u", "Ce", "setIconRes", "iconRes", "v", "wd", "setSelectedIconRes", "selectedIconRes", "w", "getTitle", "setTitle", "title", "LL7/N;", "value", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "LL7/v;", "In", "()LL7/v;", "setHotelCode", "(LL7/v;)V", "hotelCode", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class NehopsHotelReservation extends AbstractC3465c0 implements e, c, L2 {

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
    @p177n6.c("nehopsAccountNo")
    private String nehopsAccountNo;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("nehopsReservationNo")
    private String nehopsReservationNo;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("agencyName")
    private String agencyName;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("hotelCode")
    private String hotelCodeValue;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("useDate")
    private Date useDate;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("useGuestNum")
    private int useGuestNum;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("stayDays")
    private int stayDays;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("hotelName")
    private String hotelName;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("smartCheckinFlag")
    private boolean smartCheckinFlag;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("hotelSpot")
    private HotelSpot hotelSpot;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("hotelRoom")
    private NehopsHotelRoom hotelRoom;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private String title;

    /* JADX WARN: Multi-variable type inference failed */
    public NehopsHotelReservation() {
        this(null, false, null, null, null, null, null, null, null, 0, 0, null, false, null, null, null, 65535, null);
        if (this instanceof o) {
            ((o) this).jj();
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

    /* JADX INFO: renamed from: Ah, reason: from getter */
    public String getAgencyName() {
        return this.agencyName;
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
        return R$drawable.icon_hotel_01;
    }

    /* JADX INFO: renamed from: Ci, reason: from getter */
    public String getNehopsAccountNo() {
        return this.nehopsAccountNo;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    public String Fn() {
        return getAgencyName();
    }

    public String Gn() {
        return getAnalyticsName();
    }

    public W<RealmString> Hn() {
        return getDisplayDates();
    }

    public void I(boolean z10) {
        this.owner = z10;
    }

    public EnumC1461v In() {
        for (EnumC1461v enumC1461v : EnumC1461v.values()) {
            if (C4448t.a(enumC1461v.getValue(), Jn())) {
                return enumC1461v;
            }
        }
        return null;
    }

    public String Jn() {
        return getHotelCodeValue();
    }

    @Override // M7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        N parkType;
        HotelSpot hotelSpotMn = Mn();
        return (hotelSpotMn == null || (parkType = hotelSpotMn.getParkType()) == null) ? N.TDL : parkType;
    }

    public String Kn() {
        return getHotelName();
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    public NehopsHotelRoom Ln() {
        return getHotelRoom();
    }

    public void Mf(int i10) {
        this.stayDays = i10;
    }

    public HotelSpot Mn() {
        return getHotelSpot();
    }

    public void N(String str) {
        this.id = str;
    }

    /* JADX INFO: renamed from: N5, reason: from getter */
    public HotelSpot getHotelSpot() {
        return this.hotelSpot;
    }

    public String Nn() {
        return getNehopsAccountNo();
    }

    public void O4(HotelSpot hotelSpot) {
        this.hotelSpot = hotelSpot;
    }

    public String On() {
        return getNehopsReservationNo();
    }

    /* JADX INFO: renamed from: P3, reason: from getter */
    public String getHotelCodeValue() {
        return this.hotelCodeValue;
    }

    /* JADX INFO: renamed from: P5, reason: from getter */
    public String getHotelName() {
        return this.hotelName;
    }

    public boolean Pn() {
        return getSmartCheckinFlag();
    }

    public void Ql(int i10) {
        this.useGuestNum = i10;
    }

    public int Qn() {
        return getStayDays();
    }

    public Date Rn() {
        return getUseDate();
    }

    /* JADX INFO: renamed from: S4, reason: from getter */
    public NehopsHotelRoom getHotelRoom() {
        return this.hotelRoom;
    }

    public int Sn() {
        return getUseGuestNum();
    }

    public void Tn(String str) {
        C4448t.f(str, "<set-?>");
        N(str);
    }

    public void V4(boolean z10) {
        this.smartCheckinFlag = z10;
    }

    public void W8(String str) {
        this.nehopsReservationNo = str;
    }

    public void X5(String str) {
        this.hotelName = str;
    }

    public void Yg(String str) {
        this.agencyName = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    public void a0(Date date) {
        this.useDate = date;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public W getDisplayDates() {
        return this.displayDates;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NehopsHotelReservation)) {
            return false;
        }
        NehopsHotelReservation nehopsHotelReservation = (NehopsHotelReservation) other;
        return C4448t.a(getId(), nehopsHotelReservation.getId()) && getOwner() == nehopsHotelReservation.getOwner() && C4448t.a(getUrl(), nehopsHotelReservation.getUrl()) && C4448t.a(Hn(), nehopsHotelReservation.Hn()) && C4448t.a(Nn(), nehopsHotelReservation.Nn()) && C4448t.a(On(), nehopsHotelReservation.On()) && C4448t.a(Fn(), nehopsHotelReservation.Fn()) && C4448t.a(Jn(), nehopsHotelReservation.Jn()) && C4448t.a(Rn(), nehopsHotelReservation.Rn()) && Sn() == nehopsHotelReservation.Sn() && Qn() == nehopsHotelReservation.Qn() && C4448t.a(Kn(), nehopsHotelReservation.Kn()) && Pn() == nehopsHotelReservation.Pn() && C4448t.a(Mn(), nehopsHotelReservation.Mn()) && C4448t.a(Ln(), nehopsHotelReservation.Ln()) && C4448t.a(Gn(), nehopsHotelReservation.Gn());
    }

    @Override // M7.e
    public String getId() {
        return getId();
    }

    @Override // M7.c
    public String getLatitude() {
        HotelSpot hotelSpotMn = Mn();
        if (hotelSpotMn != null) {
            return hotelSpotMn.getLatitude();
        }
        return null;
    }

    @Override // M7.c
    public String getLongitude() {
        HotelSpot hotelSpotMn = Mn();
        if (hotelSpotMn != null) {
            return hotelSpotMn.getLongitude();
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
        HotelSpot hotelSpotMn = Mn();
        return (hotelSpotMn == null || (name = hotelSpotMn.getName()) == null) ? "" : name;
    }

    public void h(String str) {
        this.title = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + Hn().hashCode()) * 31) + Nn().hashCode()) * 31) + On().hashCode()) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + Rn().hashCode()) * 31) + Integer.hashCode(Sn())) * 31) + Integer.hashCode(Qn())) * 31) + Kn().hashCode()) * 31) + Boolean.hashCode(Pn())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (Gn() != null ? Gn().hashCode() : 0);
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

    public void j7(String str) {
        this.nehopsAccountNo = str;
    }

    public void k0(W w10) {
        this.displayDates = w10;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getLatitude() {
        return this.latitude;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: m5 */
    public boolean getInsideMap() {
        HotelSpot hotelSpotMn = Mn();
        if (hotelSpotMn != null) {
            return hotelSpotMn.getInsideMap();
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

    public void p(String str) {
        this.latitude = str;
    }

    /* JADX INFO: renamed from: pj, reason: from getter */
    public String getNehopsReservationNo() {
        return this.nehopsReservationNo;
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

    public void t(boolean z10) {
        this.insideMap = z10;
    }

    public String toString() {
        return "NehopsHotelReservation(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + Hn() + ", nehopsAccountNo=" + Nn() + ", nehopsReservationNo=" + On() + ", agencyName=" + Fn() + ", hotelCodeValue=" + Jn() + ", useDate=" + Rn() + ", useGuestNum=" + Sn() + ", stayDays=" + Qn() + ", hotelName=" + Kn() + ", smartCheckinFlag=" + Pn() + ", hotelSpot=" + Mn() + ", hotelRoom=" + Ln() + ", analyticsName=" + Gn() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: uk, reason: from getter */
    public int getUseGuestNum() {
        return this.useGuestNum;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: v5, reason: from getter */
    public int getStayDays() {
        return this.stayDays;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: wd */
    public int getSelectedIconRes() {
        return R$drawable.icon_hotel_02;
    }

    public void x(int i10) {
        this.selectedIconRes = i10;
    }

    public void xd(NehopsHotelRoom nehopsHotelRoom) {
        this.hotelRoom = nehopsHotelRoom;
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

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ NehopsHotelReservation(String str, boolean z10, String str2, W w10, String str3, String str4, String str5, String str6, Date date, int i10, int i11, String str7, boolean z11, HotelSpot hotelSpot, NehopsHotelRoom nehopsHotelRoom, String str8, int i12, C4440k c4440k) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? false : z10, (i12 & 4) != 0 ? null : str2, (i12 & 8) != 0 ? new W() : w10, (i12 & 16) != 0 ? "" : str3, (i12 & 32) != 0 ? "" : str4, (i12 & 64) != 0 ? null : str5, (i12 & 128) != 0 ? null : str6, (i12 & 256) != 0 ? new Date() : date, (i12 & 512) != 0 ? 0 : i10, (i12 & 1024) != 0 ? 0 : i11, (i12 & 2048) == 0 ? str7 : "", (i12 & 4096) == 0 ? z11 : false, (i12 & 8192) != 0 ? null : hotelSpot, (i12 & 16384) != 0 ? null : nehopsHotelRoom, (i12 & 32768) != 0 ? null : str8);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NehopsHotelReservation(String id, boolean z10, String str, W<RealmString> displayDates, String nehopsAccountNo, String nehopsReservationNo, String str2, String str3, Date useDate, int i10, int i11, String hotelName, boolean z11, HotelSpot hotelSpot, NehopsHotelRoom nehopsHotelRoom, String str4) {
        C4448t.f(id, "id");
        C4448t.f(displayDates, "displayDates");
        C4448t.f(nehopsAccountNo, "nehopsAccountNo");
        C4448t.f(nehopsReservationNo, "nehopsReservationNo");
        C4448t.f(useDate, "useDate");
        C4448t.f(hotelName, "hotelName");
        if (this instanceof o) {
            ((o) this).jj();
        }
        N(id);
        I(z10);
        u(str);
        k0(displayDates);
        j7(nehopsAccountNo);
        W8(nehopsReservationNo);
        Yg(str2);
        z3(str3);
        a0(useDate);
        Ql(i10);
        Mf(i11);
        X5(hotelName);
        V4(z11);
        O4(hotelSpot);
        xd(nehopsHotelRoom);
        q(str4);
        z("");
        p("");
        o("");
        h("");
    }
}
