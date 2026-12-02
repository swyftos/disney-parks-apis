package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0729v;
import O7.N;
import P7.c;
import P7.e;
import io.realm.AbstractC1490c0;
import io.realm.H2;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: NehopsHotelReservation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\ba\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B¹\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010*R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u0010'\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u0010*R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\f\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010'\u001a\u0004\b;\u0010\u001f\"\u0004\b<\u0010*R\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b=\u0010'\u001a\u0004\b>\u0010\u001f\"\u0004\b?\u0010*R$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010'\u001a\u0004\bA\u0010\u001f\"\u0004\bB\u0010*R$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010'\u001a\u0004\bD\u0010\u001f\"\u0004\bE\u0010*R\"\u0010\u0011\u001a\u00020\u00108\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010\u0013\u001a\u00020\u00128\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010!\"\u0004\bO\u0010PR\"\u0010\u0014\u001a\u00020\u00128\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u0010M\u001a\u0004\bR\u0010!\"\u0004\bS\u0010PR\"\u0010\u0015\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010'\u001a\u0004\bU\u0010\u001f\"\u0004\bV\u0010*R\"\u0010\u0016\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010,\u001a\u0004\bX\u0010.\"\u0004\bY\u00100R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010'\u001a\u0004\bg\u0010\u001f\"\u0004\bh\u0010*R\"\u0010l\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bi\u0010'\u001a\u0004\bj\u0010\u001f\"\u0004\bk\u0010*R$\u0010p\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bm\u0010'\u001a\u0004\bn\u0010\u001f\"\u0004\bo\u0010*R$\u0010t\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bq\u0010'\u001a\u0004\br\u0010\u001f\"\u0004\bs\u0010*R\"\u0010x\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bu\u0010,\u001a\u0004\bv\u0010.\"\u0004\bw\u00100R\"\u0010|\u001a\u00020\u00128V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\by\u0010M\u001a\u0004\bz\u0010!\"\u0004\b{\u0010PR\"\u0010\u007f\u001a\u00020\u00128V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b}\u0010M\u001a\u0004\b\u0005\u0010!\"\u0004\b~\u0010PR&\u0010\u0083\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010'\u001a\u0005\b\u0081\u0001\u0010\u001f\"\u0005\b\u0082\u0001\u0010*R,\u0010\u008a\u0001\u001a\u00030\u0084\u00012\b\u0010\u0085\u0001\u001a\u00030\u0084\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R0\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008b\u00012\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u008b\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001¨\u0006\u0091\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelReservation;", "Lio/realm/c0;", "LP7/e;", "LP7/c;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "nehopsAccountNo", "nehopsReservationNo", "agencyName", "hotelCodeValue", "Ljava/util/Date;", "useDate", "", "useGuestNum", "stayDays", "hotelName", "smartCheckinFlag", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "hotelSpot", "Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelRoom;", "hotelRoom", "analyticsName", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;IILjava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/HotelSpot;Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelRoom;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "nn", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "e9", "setUrl", "d", "Lio/realm/W;", "bn", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "hn", "setNehopsAccountNo", "f", "in", "setNehopsReservationNo", "g", "Zm", "setAgencyName", "h", "dn", "setHotelCodeValue", "i", "Ljava/util/Date;", "ln", "()Ljava/util/Date;", "setUseDate", "(Ljava/util/Date;)V", "j", "I", "mn", "setUseGuestNum", "(I)V", "k", "kn", "setStayDays", "l", "en", "setHotelName", "m", "jn", "setSmartCheckinFlag", "n", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "gn", "()Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "setHotelSpot", "(Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;)V", "o", "Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelRoom;", "fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelRoom;", "setHotelRoom", "(Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelRoom;)V", "p", "an", "setAnalyticsName", "q", "Ok", "setMapId", "mapId", "r", "getLatitude", "setLatitude", "latitude", "s", "getLongitude", "setLongitude", "longitude", "t", "m5", "setInsideMap", "insideMap", "u", "ne", "setIconRes", "iconRes", "v", "setSelectedIconRes", "selectedIconRes", "w", "getTitle", "setTitle", "title", "LO7/N;", "value", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "LO7/v;", "cn", "()LO7/v;", "setHotelCode", "(LO7/v;)V", "hotelCode", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class NehopsHotelReservation extends AbstractC1490c0 implements e, c, H2 {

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
    @p050r6.c("nehopsAccountNo")
    private String nehopsAccountNo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @p050r6.c("nehopsReservationNo")
    private String nehopsReservationNo;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @p050r6.c("agencyName")
    private String agencyName;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @p050r6.c("hotelCode")
    private String hotelCodeValue;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @p050r6.c("useDate")
    private Date useDate;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @p050r6.c("useGuestNum")
    private int useGuestNum;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @p050r6.c("stayDays")
    private int stayDays;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @p050r6.c("hotelName")
    private String hotelName;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @p050r6.c("smartCheckinFlag")
    private boolean smartCheckinFlag;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @p050r6.c("hotelSpot")
    private HotelSpot hotelSpot;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @p050r6.c("hotelRoom")
    private NehopsHotelRoom hotelRoom;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @p050r6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private String title;

    /* JADX WARN: Multi-variable type inference failed */
    public NehopsHotelReservation() {
        this(null, false, null, null, null, null, null, null, null, 0, 0, null, false, null, null, null, 65535, null);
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

    /* JADX INFO: renamed from: C, reason: from getter */
    public String getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    public void Fg(String str) {
        this.agencyName = str;
    }

    public void I(boolean z) {
        this.owner = z;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        N parkType;
        HotelSpot hotelSpotGn = gn();
        return (hotelSpotGn == null || (parkType = hotelSpotGn.getParkType()) == null) ? N.TDL : parkType;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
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

    /* JADX INFO: renamed from: P3, reason: from getter */
    public String getHotelCodeValue() {
        return this.hotelCodeValue;
    }

    /* JADX INFO: renamed from: P5, reason: from getter */
    public String getHotelName() {
        return this.hotelName;
    }

    /* JADX INFO: renamed from: Qi, reason: from getter */
    public String getNehopsReservationNo() {
        return this.nehopsReservationNo;
    }

    /* JADX INFO: renamed from: S4, reason: from getter */
    public NehopsHotelRoom getHotelRoom() {
        return this.hotelRoom;
    }

    public void S8(String str) {
        this.nehopsReservationNo = str;
    }

    /* JADX INFO: renamed from: Uj, reason: from getter */
    public int getUseGuestNum() {
        return this.useGuestNum;
    }

    public void V4(boolean z) {
        this.smartCheckinFlag = z;
    }

    public void X5(String str) {
        this.hotelName = str;
    }

    public String Zm() {
        return getAgencyName();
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

    public W<RealmString> bn() {
        return getDisplayDates();
    }

    public EnumC0729v cn() {
        for (EnumC0729v enumC0729v : EnumC0729v.values()) {
            if (t.a(enumC0729v.getValue(), dn())) {
                return enumC0729v;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public W getDisplayDates() {
        return this.displayDates;
    }

    public String dn() {
        return getHotelCodeValue();
    }

    @Override // P7.e
    /* JADX INFO: renamed from: e9 */
    public String getUrl() {
        return getUrl();
    }

    public String en() {
        return getHotelName();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NehopsHotelReservation)) {
            return false;
        }
        NehopsHotelReservation nehopsHotelReservation = (NehopsHotelReservation) other;
        return t.a(getId(), nehopsHotelReservation.getId()) && getOwner() == nehopsHotelReservation.getOwner() && t.a(getUrl(), nehopsHotelReservation.getUrl()) && t.a(bn(), nehopsHotelReservation.bn()) && t.a(hn(), nehopsHotelReservation.hn()) && t.a(in(), nehopsHotelReservation.in()) && t.a(Zm(), nehopsHotelReservation.Zm()) && t.a(dn(), nehopsHotelReservation.dn()) && t.a(ln(), nehopsHotelReservation.ln()) && mn() == nehopsHotelReservation.mn() && kn() == nehopsHotelReservation.kn() && t.a(en(), nehopsHotelReservation.en()) && jn() == nehopsHotelReservation.jn() && t.a(gn(), nehopsHotelReservation.gn()) && t.a(fn(), nehopsHotelReservation.fn()) && t.a(an(), nehopsHotelReservation.an());
    }

    /* JADX INFO: renamed from: fh, reason: from getter */
    public String getAgencyName() {
        return this.agencyName;
    }

    public NehopsHotelRoom fn() {
        return getHotelRoom();
    }

    @Override // P7.e
    public String getId() {
        return getId();
    }

    @Override // P7.c
    public String getLatitude() {
        HotelSpot hotelSpotGn = gn();
        if (hotelSpotGn != null) {
            return hotelSpotGn.getLatitude();
        }
        return null;
    }

    @Override // P7.c
    public String getLongitude() {
        HotelSpot hotelSpotGn = gn();
        if (hotelSpotGn != null) {
            return hotelSpotGn.getLongitude();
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
        HotelSpot hotelSpotGn = gn();
        return (hotelSpotGn == null || (name = hotelSpotGn.getName()) == null) ? "" : name;
    }

    /* JADX INFO: renamed from: gi, reason: from getter */
    public String getNehopsAccountNo() {
        return this.nehopsAccountNo;
    }

    public HotelSpot gn() {
        return getHotelSpot();
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + bn().hashCode()) * 31) + hn().hashCode()) * 31) + in().hashCode()) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + ln().hashCode()) * 31) + Integer.hashCode(mn())) * 31) + Integer.hashCode(kn())) * 31) + en().hashCode()) * 31) + Boolean.hashCode(jn())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (an() != null ? an().hashCode() : 0);
    }

    public String hn() {
        return getNehopsAccountNo();
    }

    public void i(String str) {
        this.title = str;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public Date getUseDate() {
        return this.useDate;
    }

    public void i7(String str) {
        this.nehopsAccountNo = str;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: id */
    public int getSelectedIconRes() {
        return R$drawable.icon_hotel_02;
    }

    public String in() {
        return getNehopsReservationNo();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public void jd(NehopsHotelRoom nehopsHotelRoom) {
        this.hotelRoom = nehopsHotelRoom;
    }

    public boolean jn() {
        return getSmartCheckinFlag();
    }

    public void k0(W w) {
        this.displayDates = w;
    }

    public int kn() {
        return getStayDays();
    }

    public Date ln() {
        return getUseDate();
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getLatitude() {
        return this.latitude;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: m5 */
    public boolean getInsideMap() {
        HotelSpot hotelSpotGn = gn();
        if (hotelSpotGn != null) {
            return hotelSpotGn.getInsideMap();
        }
        return false;
    }

    public int mn() {
        return getUseGuestNum();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getLongitude() {
        return this.longitude;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: ne */
    public int getIconRes() {
        return R$drawable.icon_hotel_01;
    }

    public void nn(String str) {
        t.f(str, "<set-?>");
        N(str);
    }

    public void o(String str) {
        this.longitude = str;
    }

    public void ol(int i) {
        this.useGuestNum = i;
    }

    public void p(String str) {
        this.latitude = str;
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

    public void t(boolean z) {
        this.insideMap = z;
    }

    @Override // P7.c
    public boolean ta() {
        return c.a.a(this);
    }

    public String toString() {
        return "NehopsHotelReservation(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + bn() + ", nehopsAccountNo=" + hn() + ", nehopsReservationNo=" + in() + ", agencyName=" + Zm() + ", hotelCodeValue=" + dn() + ", useDate=" + ln() + ", useGuestNum=" + mn() + ", stayDays=" + kn() + ", hotelName=" + en() + ", smartCheckinFlag=" + jn() + ", hotelSpot=" + gn() + ", hotelRoom=" + fn() + ", analyticsName=" + an() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: v5, reason: from getter */
    public int getStayDays() {
        return this.stayDays;
    }

    public void vf(int i) {
        this.stayDays = i;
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

    public void z3(String str) {
        this.hotelCodeValue = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ NehopsHotelReservation(String str, boolean z, String str2, W w, String str3, String str4, String str5, String str6, Date date, int i, int i2, String str7, boolean z2, HotelSpot hotelSpot, NehopsHotelRoom nehopsHotelRoom, String str8, int i3, k kVar) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? new W() : w, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? "" : str4, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? null : str6, (i3 & 256) != 0 ? new Date() : date, (i3 & 512) != 0 ? 0 : i, (i3 & 1024) != 0 ? 0 : i2, (i3 & 2048) == 0 ? str7 : "", (i3 & 4096) == 0 ? z2 : false, (i3 & 8192) != 0 ? null : hotelSpot, (i3 & 16384) != 0 ? null : nehopsHotelRoom, (i3 & 32768) != 0 ? null : str8);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NehopsHotelReservation(String str, boolean z, String str2, W<RealmString> w, String str3, String str4, String str5, String str6, Date date, int i, int i2, String str7, boolean z2, HotelSpot hotelSpot, NehopsHotelRoom nehopsHotelRoom, String str8) {
        t.f(str, "id");
        t.f(w, "displayDates");
        t.f(str3, "nehopsAccountNo");
        t.f(str4, "nehopsReservationNo");
        t.f(date, "useDate");
        t.f(str7, "hotelName");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        N(str);
        I(z);
        u(str2);
        k0(w);
        i7(str3);
        S8(str4);
        Fg(str5);
        z3(str6);
        a0(date);
        ol(i);
        vf(i2);
        X5(str7);
        V4(z2);
        O4(hotelSpot);
        jd(nehopsHotelRoom);
        q(str8);
        z("");
        p("");
        o("");
        i("");
    }
}
