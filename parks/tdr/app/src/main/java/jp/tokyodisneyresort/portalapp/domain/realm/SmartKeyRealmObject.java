package jp.tokyodisneyresort.portalapp.domain.realm;

import O7.EnumC0707f;
import O7.EnumC0729v;
import O7.G;
import io.realm.AbstractC1490c0;
import io.realm.J4;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: SmartKeyRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b^\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001B\u0097\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0016\u0012\b\b\u0002\u0010 \u001a\u00020\u0016\u0012\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0011¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010&\"\u0004\b0\u00101R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010.\u001a\u0004\b3\u0010&\"\u0004\b4\u00101R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b5\u0010.\u001a\u0004\b6\u0010&\"\u0004\b7\u00101R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b8\u0010.\u001a\u0004\b9\u0010&\"\u0004\b:\u00101R\"\u0010\u0007\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010.\u001a\u0004\b<\u0010&\"\u0004\b=\u00101R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010\n\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010?\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010\u000f\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bS\u0010?\u001a\u0004\bT\u0010A\"\u0004\bU\u0010CR\"\u0010\u0010\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bV\u0010?\u001a\u0004\bW\u0010A\"\u0004\bX\u0010CR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b_\u0010Z\u001a\u0004\b`\u0010\\\"\u0004\ba\u0010^R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bh\u0010.\u001a\u0004\bi\u0010&\"\u0004\bj\u00101R\"\u0010\u0019\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bk\u0010H\u001a\u0004\bl\u0010J\"\u0004\bm\u0010LR\"\u0010\u001a\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bn\u0010H\u001a\u0004\bo\u0010J\"\u0004\bp\u0010LR$\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bq\u0010H\u001a\u0004\br\u0010J\"\u0004\bs\u0010LR$\u0010\u001c\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bt\u0010H\u001a\u0004\bu\u0010J\"\u0004\bv\u0010LR\"\u0010\u001d\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bw\u0010.\u001a\u0004\bx\u0010&\"\u0004\by\u00101R\"\u0010\u001e\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010(\"\u0004\b}\u0010~R$\u0010\u001f\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010{\u001a\u0005\b\u0080\u0001\u0010(\"\u0005\b\u0081\u0001\u0010~R%\u0010 \u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010{\u001a\u0005\b\u0083\u0001\u0010(\"\u0005\b\u0084\u0001\u0010~R+\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010Z\u001a\u0005\b\u0086\u0001\u0010\\\"\u0005\b\u0087\u0001\u0010^R0\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u0088\u00012\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R0\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u008f\u00012\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u008f\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R0\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0095\u00012\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0095\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009b\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "Lio/realm/c0;", "", "id", "receiptNo", "hotelCodeValue", "buildingCodeValue", "keyStateValue", "", "owner", "assign", "Ljava/util/Date;", "downloadableNoticeDateTime", "", "keyId", "isLounge", "isUnlocked", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "guides", "Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "notices", "", "roomNumber", "guestNameKana", "checkInDatetime", "checkOutDatetime", "keyValidStartDatetime", "keyValidEndDatetime", "hotelMapUrl", "roomFloor", "hotelMapCoordinateX", "hotelMapCoordinateY", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRoute;", "hotelRoomGuideRoutes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/Date;Ljava/lang/Long;ZZLio/realm/W;Lio/realm/W;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;IIILio/realm/W;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "b", "L9", "setReceiptNo", "c", "in", "setHotelCodeValue", "d", "bn", "zn", "e", "pn", "Ln", "f", "Z", "getOwner", "()Z", "Qn", "(Z)V", "g", "Zm", "xn", "h", "Ljava/util/Date;", "en", "()Ljava/util/Date;", "Cn", "(Ljava/util/Date;)V", "i", "Ljava/lang/Long;", "nn", "()Ljava/lang/Long;", "Jn", "(Ljava/lang/Long;)V", "j", "vn", "On", "k", "wn", "Tn", "l", "Lio/realm/W;", "gn", "()Lio/realm/W;", "En", "(Lio/realm/W;)V", "m", "sn", "Pn", "n", "Ljava/lang/Integer;", "un", "()Ljava/lang/Integer;", "Sn", "(Ljava/lang/Integer;)V", "o", "fn", "Dn", "p", "cn", "An", "q", "dn", "Bn", "r", "rn", "Nn", "s", "qn", "Mn", "t", "ln", "Hn", "u", "I", "tn", "Rn", "(I)V", "v", "jn", "Fn", "w", "kn", "Gn", "x", "mn", "In", "LO7/G;", "value", "on", "()LO7/G;", "Kn", "(LO7/G;)V", "keyState", "LO7/v;", "hn", "()LO7/v;", "setHotelCode", "(LO7/v;)V", "hotelCode", "LO7/f;", "an", "()LO7/f;", "yn", "(LO7/f;)V", "buildingCode", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class SmartKeyRealmObject extends AbstractC1490c0 implements J4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String receiptNo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String hotelCodeValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String buildingCodeValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String keyStateValue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean owner;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean assign;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Date downloadableNoticeDateTime;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Long keyId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean isLounge;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean isUnlocked;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private W<OnlineCheckinGuide> guides;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private W<OnlineCheckInNoticeInfo> notices;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private Integer roomNumber;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private String guestNameKana;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Date checkInDatetime;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Date checkOutDatetime;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Date keyValidStartDatetime;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Date keyValidEndDatetime;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private String hotelMapUrl;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private int roomFloor;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private int hotelMapCoordinateX;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private int hotelMapCoordinateY;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private W<HotelRoomGuideRoute> hotelRoomGuideRoutes;

    /* JADX WARN: Multi-variable type inference failed */
    public SmartKeyRealmObject() {
        this(null, null, null, null, null, false, false, null, null, false, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, 16777215, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A8, reason: from getter */
    public boolean getIsLounge() {
        return this.isLounge;
    }

    public void Aa(Date date) {
        this.keyValidEndDatetime = date;
    }

    public void Ag(Date date) {
        this.checkOutDatetime = date;
    }

    public void Am(String str) {
        this.guestNameKana = str;
    }

    public void An(Date date) {
        t.f(date, "<set-?>");
        vc(date);
    }

    public void Bn(Date date) {
        t.f(date, "<set-?>");
        Ag(date);
    }

    public void Cn(Date date) {
        ph(date);
    }

    public void Dn(String str) {
        Am(str);
    }

    public void En(W<OnlineCheckinGuide> w) {
        t.f(w, "<set-?>");
        lg(w);
    }

    public void Fd(int i) {
        this.roomFloor = i;
    }

    public void Fn(int i) {
        l7(i);
    }

    public void G8(W w) {
        this.hotelRoomGuideRoutes = w;
    }

    /* JADX INFO: renamed from: Gb, reason: from getter */
    public Date getDownloadableNoticeDateTime() {
        return this.downloadableNoticeDateTime;
    }

    public void Gn(int i) {
        qa(i);
    }

    public void Hn(String str) {
        t.f(str, "<set-?>");
        Ml(str);
    }

    public void I(boolean z) {
        this.owner = z;
    }

    /* JADX INFO: renamed from: Ig, reason: from getter */
    public String getKeyStateValue() {
        return this.keyStateValue;
    }

    public void In(W<HotelRoomGuideRoute> w) {
        t.f(w, "<set-?>");
        G8(w);
    }

    public void Jm(boolean z) {
        this.assign = z;
    }

    public void Jn(Long l) {
        ye(l);
    }

    public void Kn(G g) {
        Ln(String.valueOf(g));
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    public String L9() {
        return getReceiptNo();
    }

    /* JADX INFO: renamed from: Ld, reason: from getter */
    public W getNotices() {
        return this.notices;
    }

    public void Ln(String str) {
        t.f(str, "<set-?>");
        h9(str);
    }

    public void Ml(String str) {
        this.hotelMapUrl = str;
    }

    public void Mn(Date date) {
        Aa(date);
    }

    public void N(String str) {
        this.id = str;
    }

    /* JADX INFO: renamed from: N8, reason: from getter */
    public Date getKeyValidEndDatetime() {
        return this.keyValidEndDatetime;
    }

    public void Nn(Date date) {
        om(date);
    }

    /* JADX INFO: renamed from: Ob, reason: from getter */
    public Integer getRoomNumber() {
        return this.roomNumber;
    }

    public void On(boolean z) {
        km(z);
    }

    /* JADX INFO: renamed from: P3, reason: from getter */
    public String getHotelCodeValue() {
        return this.hotelCodeValue;
    }

    public void Pn(W<OnlineCheckInNoticeInfo> w) {
        t.f(w, "<set-?>");
        si(w);
    }

    public void Qn(boolean z) {
        I(z);
    }

    /* JADX INFO: renamed from: R6, reason: from getter */
    public W getGuides() {
        return this.guides;
    }

    public void Rn(int i) {
        Fd(i);
    }

    public void Sn(Integer num) {
        ml(num);
    }

    /* JADX INFO: renamed from: T8, reason: from getter */
    public int getHotelMapCoordinateX() {
        return this.hotelMapCoordinateX;
    }

    public void Tn(boolean z) {
        ui(z);
    }

    public void Ui(String str) {
        this.buildingCodeValue = str;
    }

    /* JADX INFO: renamed from: Xd, reason: from getter */
    public String getGuestNameKana() {
        return this.guestNameKana;
    }

    public boolean Zm() {
        return getAssign();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: al, reason: from getter */
    public Date getCheckOutDatetime() {
        return this.checkOutDatetime;
    }

    public EnumC0707f an() {
        for (EnumC0707f enumC0707f : EnumC0707f.values()) {
            if (t.a(enumC0707f.getValue(), bn())) {
                return enumC0707f;
            }
        }
        return null;
    }

    public String bn() {
        return getBuildingCodeValue();
    }

    /* JADX INFO: renamed from: cm, reason: from getter */
    public Date getKeyValidStartDatetime() {
        return this.keyValidStartDatetime;
    }

    public Date cn() {
        return getCheckInDatetime();
    }

    public Date dn() {
        return getCheckOutDatetime();
    }

    /* JADX INFO: renamed from: ec, reason: from getter */
    public int getRoomFloor() {
        return this.roomFloor;
    }

    /* JADX INFO: renamed from: ee, reason: from getter */
    public String getHotelMapUrl() {
        return this.hotelMapUrl;
    }

    public Date en() {
        return getDownloadableNoticeDateTime();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartKeyRealmObject)) {
            return false;
        }
        SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) other;
        return t.a(getId(), smartKeyRealmObject.getId()) && t.a(L9(), smartKeyRealmObject.L9()) && t.a(in(), smartKeyRealmObject.in()) && t.a(bn(), smartKeyRealmObject.bn()) && t.a(pn(), smartKeyRealmObject.pn()) && getOwner() == smartKeyRealmObject.getOwner() && Zm() == smartKeyRealmObject.Zm() && t.a(en(), smartKeyRealmObject.en()) && t.a(nn(), smartKeyRealmObject.nn()) && vn() == smartKeyRealmObject.vn() && wn() == smartKeyRealmObject.wn() && t.a(gn(), smartKeyRealmObject.gn()) && t.a(sn(), smartKeyRealmObject.sn()) && t.a(un(), smartKeyRealmObject.un()) && t.a(fn(), smartKeyRealmObject.fn()) && t.a(cn(), smartKeyRealmObject.cn()) && t.a(dn(), smartKeyRealmObject.dn()) && t.a(rn(), smartKeyRealmObject.rn()) && t.a(qn(), smartKeyRealmObject.qn()) && t.a(ln(), smartKeyRealmObject.ln()) && tn() == smartKeyRealmObject.tn() && jn() == smartKeyRealmObject.jn() && kn() == smartKeyRealmObject.kn() && t.a(mn(), smartKeyRealmObject.mn());
    }

    public String fn() {
        return getGuestNameKana();
    }

    public String getId() {
        return getId();
    }

    public boolean getOwner() {
        return getOwner();
    }

    public W<OnlineCheckinGuide> gn() {
        return getGuides();
    }

    public void h0(String str) {
        this.receiptNo = str;
    }

    /* JADX INFO: renamed from: h8, reason: from getter */
    public Long getKeyId() {
        return this.keyId;
    }

    public void h9(String str) {
        this.keyStateValue = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((getId().hashCode() * 31) + L9().hashCode()) * 31) + in().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + pn().hashCode()) * 31) + Boolean.hashCode(getOwner())) * 31) + Boolean.hashCode(Zm())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (nn() == null ? 0 : nn().hashCode())) * 31) + Boolean.hashCode(vn())) * 31) + Boolean.hashCode(wn())) * 31) + gn().hashCode()) * 31) + sn().hashCode()) * 31) + (un() == null ? 0 : un().hashCode())) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + cn().hashCode()) * 31) + dn().hashCode()) * 31) + (rn() == null ? 0 : rn().hashCode())) * 31) + (qn() != null ? qn().hashCode() : 0)) * 31) + ln().hashCode()) * 31) + Integer.hashCode(tn())) * 31) + Integer.hashCode(jn())) * 31) + Integer.hashCode(kn())) * 31) + mn().hashCode();
    }

    public EnumC0729v hn() {
        for (EnumC0729v enumC0729v : EnumC0729v.values()) {
            if (t.a(enumC0729v.getValue(), in())) {
                return enumC0729v;
            }
        }
        return null;
    }

    public String in() {
        return getHotelCodeValue();
    }

    public int jn() {
        return getHotelMapCoordinateX();
    }

    public void km(boolean z) {
        this.isLounge = z;
    }

    public int kn() {
        return getHotelMapCoordinateY();
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    public void l7(int i) {
        this.hotelMapCoordinateX = i;
    }

    /* JADX INFO: renamed from: l9, reason: from getter */
    public boolean getAssign() {
        return this.assign;
    }

    public void lg(W w) {
        this.guides = w;
    }

    /* JADX INFO: renamed from: lk, reason: from getter */
    public int getHotelMapCoordinateY() {
        return this.hotelMapCoordinateY;
    }

    public String ln() {
        return getHotelMapUrl();
    }

    public void ml(Integer num) {
        this.roomNumber = num;
    }

    public W<HotelRoomGuideRoute> mn() {
        return getHotelRoomGuideRoutes();
    }

    public Long nn() {
        return getKeyId();
    }

    /* JADX INFO: renamed from: oj, reason: from getter */
    public boolean getIsUnlocked() {
        return this.isUnlocked;
    }

    public void om(Date date) {
        this.keyValidStartDatetime = date;
    }

    public G on() {
        for (G g : G.values()) {
            if (t.a(g.getValue(), pn())) {
                return g;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: p8, reason: from getter */
    public Date getCheckInDatetime() {
        return this.checkInDatetime;
    }

    public void ph(Date date) {
        this.downloadableNoticeDateTime = date;
    }

    public String pn() {
        return getKeyStateValue();
    }

    public void qa(int i) {
        this.hotelMapCoordinateY = i;
    }

    /* JADX INFO: renamed from: qm, reason: from getter */
    public W getHotelRoomGuideRoutes() {
        return this.hotelRoomGuideRoutes;
    }

    public Date qn() {
        return getKeyValidEndDatetime();
    }

    public Date rn() {
        return getKeyValidStartDatetime();
    }

    public void si(W w) {
        this.notices = w;
    }

    public W<OnlineCheckInNoticeInfo> sn() {
        return getNotices();
    }

    /* JADX INFO: renamed from: t9, reason: from getter */
    public String getBuildingCodeValue() {
        return this.buildingCodeValue;
    }

    public int tn() {
        return getRoomFloor();
    }

    public String toString() {
        return "SmartKeyRealmObject(id=" + getId() + ", receiptNo=" + L9() + ", hotelCodeValue=" + in() + ", buildingCodeValue=" + bn() + ", keyStateValue=" + pn() + ", owner=" + getOwner() + ", assign=" + Zm() + ", downloadableNoticeDateTime=" + en() + ", keyId=" + nn() + ", isLounge=" + vn() + ", isUnlocked=" + wn() + ", guides=" + gn() + ", notices=" + sn() + ", roomNumber=" + un() + ", guestNameKana=" + fn() + ", checkInDatetime=" + cn() + ", checkOutDatetime=" + dn() + ", keyValidStartDatetime=" + rn() + ", keyValidEndDatetime=" + qn() + ", hotelMapUrl=" + ln() + ", roomFloor=" + tn() + ", hotelMapCoordinateX=" + jn() + ", hotelMapCoordinateY=" + kn() + ", hotelRoomGuideRoutes=" + mn() + ")";
    }

    public void ui(boolean z) {
        this.isUnlocked = z;
    }

    public Integer un() {
        return getRoomNumber();
    }

    public void vc(Date date) {
        this.checkInDatetime = date;
    }

    public boolean vn() {
        return getIsLounge();
    }

    public boolean wn() {
        return getIsUnlocked();
    }

    public void xn(boolean z) {
        Jm(z);
    }

    public void ye(Long l) {
        this.keyId = l;
    }

    public void yn(EnumC0707f enumC0707f) {
        zn(String.valueOf(enumC0707f));
    }

    public void z3(String str) {
        this.hotelCodeValue = str;
    }

    public void zn(String str) {
        Ui(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ SmartKeyRealmObject(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, Date date, Long l, boolean z3, boolean z8, W w, W w2, Integer num, String str6, Date date2, Date date3, Date date4, Date date5, String str7, int i, int i2, int i3, W w3, int i4, k kVar) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "DAH" : str3, (i4 & 8) != 0 ? null : str4, (i4 & 16) != 0 ? "NONE" : str5, (i4 & 32) != 0 ? false : z, (i4 & 64) != 0 ? false : z2, (i4 & 128) != 0 ? null : date, (i4 & 256) != 0 ? null : l, (i4 & 512) != 0 ? false : z3, (i4 & 1024) != 0 ? false : z8, (i4 & 2048) != 0 ? new W() : w, (i4 & 4096) != 0 ? new W() : w2, (i4 & 8192) != 0 ? null : num, (i4 & 16384) != 0 ? null : str6, (i4 & 32768) != 0 ? new Date() : date2, (i4 & 65536) != 0 ? new Date() : date3, (i4 & 131072) != 0 ? null : date4, (i4 & 262144) != 0 ? null : date5, (i4 & 524288) == 0 ? str7 : "", (i4 & 1048576) != 0 ? 0 : i, (i4 & 2097152) != 0 ? -1 : i2, (i4 & 4194304) == 0 ? i3 : -1, (i4 & 8388608) != 0 ? new W() : w3);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SmartKeyRealmObject(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, Date date, Long l, boolean z3, boolean z8, W<OnlineCheckinGuide> w, W<OnlineCheckInNoticeInfo> w2, Integer num, String str6, Date date2, Date date3, Date date4, Date date5, String str7, int i, int i2, int i3, W<HotelRoomGuideRoute> w3) {
        t.f(str, "id");
        t.f(str2, "receiptNo");
        t.f(str3, "hotelCodeValue");
        t.f(str5, "keyStateValue");
        t.f(w, "guides");
        t.f(w2, "notices");
        t.f(date2, "checkInDatetime");
        t.f(date3, "checkOutDatetime");
        t.f(str7, "hotelMapUrl");
        t.f(w3, "hotelRoomGuideRoutes");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        N(str);
        h0(str2);
        z3(str3);
        Ui(str4);
        h9(str5);
        I(z);
        Jm(z2);
        ph(date);
        ye(l);
        km(z3);
        ui(z8);
        lg(w);
        si(w2);
        ml(num);
        Am(str6);
        vc(date2);
        Ag(date3);
        om(date4);
        Aa(date5);
        Ml(str7);
        Fd(i);
        l7(i2);
        qa(i3);
        G8(w3);
    }
}
