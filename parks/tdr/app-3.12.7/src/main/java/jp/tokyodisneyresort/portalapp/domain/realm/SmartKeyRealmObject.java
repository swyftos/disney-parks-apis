package jp.tokyodisneyresort.portalapp.domain.realm;

import L7.EnumC1439f;
import L7.EnumC1461v;
import L7.G;
import io.realm.AbstractC3465c0;
import io.realm.P4;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: SmartKeyRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b^\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001B\u0097\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0016\u0012\b\b\u0002\u0010 \u001a\u00020\u0016\u0012\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0011¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010&\"\u0004\b0\u00101R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010.\u001a\u0004\b3\u0010&\"\u0004\b4\u00101R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b5\u0010.\u001a\u0004\b6\u0010&\"\u0004\b7\u00101R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b8\u0010.\u001a\u0004\b9\u0010&\"\u0004\b:\u00101R\"\u0010\u0007\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010.\u001a\u0004\b<\u0010&\"\u0004\b=\u00101R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010\n\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010?\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010\u000f\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bS\u0010?\u001a\u0004\bT\u0010A\"\u0004\bU\u0010CR\"\u0010\u0010\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bV\u0010?\u001a\u0004\bW\u0010A\"\u0004\bX\u0010CR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b_\u0010Z\u001a\u0004\b`\u0010\\\"\u0004\ba\u0010^R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bh\u0010.\u001a\u0004\bi\u0010&\"\u0004\bj\u00101R\"\u0010\u0019\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bk\u0010H\u001a\u0004\bl\u0010J\"\u0004\bm\u0010LR\"\u0010\u001a\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bn\u0010H\u001a\u0004\bo\u0010J\"\u0004\bp\u0010LR$\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bq\u0010H\u001a\u0004\br\u0010J\"\u0004\bs\u0010LR$\u0010\u001c\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bt\u0010H\u001a\u0004\bu\u0010J\"\u0004\bv\u0010LR\"\u0010\u001d\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bw\u0010.\u001a\u0004\bx\u0010&\"\u0004\by\u00101R\"\u0010\u001e\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010(\"\u0004\b}\u0010~R$\u0010\u001f\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010{\u001a\u0005\b\u0080\u0001\u0010(\"\u0005\b\u0081\u0001\u0010~R%\u0010 \u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010{\u001a\u0005\b\u0083\u0001\u0010(\"\u0005\b\u0084\u0001\u0010~R+\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010Z\u001a\u0005\b\u0086\u0001\u0010\\\"\u0005\b\u0087\u0001\u0010^R0\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u0088\u00012\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R0\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u008f\u00012\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u008f\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R0\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0095\u00012\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0095\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009b\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "Lio/realm/c0;", "", "id", "receiptNo", "hotelCodeValue", "buildingCodeValue", "keyStateValue", "", "owner", "assign", "Ljava/util/Date;", "downloadableNoticeDateTime", "", "keyId", "isLounge", "isUnlocked", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "guides", "Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "notices", "", "roomNumber", "guestNameKana", "checkInDatetime", "checkOutDatetime", "keyValidStartDatetime", "keyValidEndDatetime", "hotelMapUrl", "roomFloor", "hotelMapCoordinateX", "hotelMapCoordinateY", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRoute;", "hotelRoomGuideRoutes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/Date;Ljava/lang/Long;ZZLio/realm/W;Lio/realm/W;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;IIILio/realm/W;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "b", "S9", "setReceiptNo", "c", "On", "setHotelCodeValue", "d", "Hn", "go", "e", "Vn", "so", "f", "Z", "getOwner", "()Z", "xo", "(Z)V", "g", "Fn", "eo", "h", "Ljava/util/Date;", "Kn", "()Ljava/util/Date;", "jo", "(Ljava/util/Date;)V", "i", "Ljava/lang/Long;", "Tn", "()Ljava/lang/Long;", "qo", "(Ljava/lang/Long;)V", "j", "bo", "vo", "k", "co", "Ao", "l", "Lio/realm/W;", "Mn", "()Lio/realm/W;", "lo", "(Lio/realm/W;)V", "m", "Yn", "wo", "n", "Ljava/lang/Integer;", "ao", "()Ljava/lang/Integer;", "zo", "(Ljava/lang/Integer;)V", "o", "Ln", "ko", "p", "In", "ho", "q", "Jn", "io", "r", "Xn", "uo", "s", "Wn", "to", "t", "Rn", "oo", "u", "I", "Zn", "yo", "(I)V", "v", "Pn", "mo", "w", "Qn", "no", "x", "Sn", "po", "LL7/G;", "value", "Un", "()LL7/G;", "ro", "(LL7/G;)V", "keyState", "LL7/v;", "Nn", "()LL7/v;", "setHotelCode", "(LL7/v;)V", "hotelCode", "LL7/f;", "Gn", "()LL7/f;", "fo", "(LL7/f;)V", "buildingCode", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class SmartKeyRealmObject extends AbstractC3465c0 implements P4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String receiptNo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String hotelCodeValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String buildingCodeValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String keyStateValue;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean owner;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean assign;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Date downloadableNoticeDateTime;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Long keyId;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isLounge;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isUnlocked;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private W<OnlineCheckinGuide> guides;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private W<OnlineCheckInNoticeInfo> notices;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private Integer roomNumber;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String guestNameKana;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Date checkInDatetime;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Date checkOutDatetime;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Date keyValidStartDatetime;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private Date keyValidEndDatetime;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private String hotelMapUrl;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int roomFloor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int hotelMapCoordinateX;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int hotelMapCoordinateY;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private W<HotelRoomGuideRoute> hotelRoomGuideRoutes;

    /* JADX WARN: Multi-variable type inference failed */
    public SmartKeyRealmObject() {
        this(null, null, null, null, null, false, false, null, null, false, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, 16777215, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void Ao(boolean z10) {
        Si(z10);
    }

    /* JADX INFO: renamed from: Cl, reason: from getter */
    public Date getCheckOutDatetime() {
        return this.checkOutDatetime;
    }

    public void Dg(W w10) {
        this.guides = w10;
    }

    /* JADX INFO: renamed from: E8, reason: from getter */
    public boolean getIsLounge() {
        return this.isLounge;
    }

    public boolean Fn() {
        return getAssign();
    }

    /* JADX INFO: renamed from: Gm, reason: from getter */
    public Date getKeyValidStartDatetime() {
        return this.keyValidStartDatetime;
    }

    public EnumC1439f Gn() {
        for (EnumC1439f enumC1439f : EnumC1439f.values()) {
            if (C4448t.a(enumC1439f.getValue(), Hn())) {
                return enumC1439f;
            }
        }
        return null;
    }

    public String Hn() {
        return getBuildingCodeValue();
    }

    public void I(boolean z10) {
        this.owner = z10;
    }

    public void Ic(Date date) {
        this.checkInDatetime = date;
    }

    public Date In() {
        return getCheckInDatetime();
    }

    public void Ja(Date date) {
        this.keyValidEndDatetime = date;
    }

    public Date Jn() {
        return getCheckOutDatetime();
    }

    public void K8(W w10) {
        this.hotelRoomGuideRoutes = w10;
    }

    public void Kh(Date date) {
        this.downloadableNoticeDateTime = date;
    }

    public Date Kn() {
        return getDownloadableNoticeDateTime();
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    /* JADX INFO: renamed from: Lk, reason: from getter */
    public int getHotelMapCoordinateY() {
        return this.hotelMapCoordinateY;
    }

    public String Ln() {
        return getGuestNameKana();
    }

    public W<OnlineCheckinGuide> Mn() {
        return getGuides();
    }

    public void N(String str) {
        this.id = str;
    }

    public void Ne(Long l10) {
        this.keyId = l10;
    }

    public EnumC1461v Nn() {
        for (EnumC1461v enumC1461v : EnumC1461v.values()) {
            if (C4448t.a(enumC1461v.getValue(), On())) {
                return enumC1461v;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Oj, reason: from getter */
    public boolean getIsUnlocked() {
        return this.isUnlocked;
    }

    public void Ol(Integer num) {
        this.roomNumber = num;
    }

    public void Om(boolean z10) {
        this.isLounge = z10;
    }

    public String On() {
        return getHotelCodeValue();
    }

    /* JADX INFO: renamed from: P3, reason: from getter */
    public String getHotelCodeValue() {
        return this.hotelCodeValue;
    }

    public int Pn() {
        return getHotelMapCoordinateX();
    }

    public void Qi(W w10) {
        this.notices = w10;
    }

    public int Qn() {
        return getHotelMapCoordinateY();
    }

    /* JADX INFO: renamed from: R6, reason: from getter */
    public W getGuides() {
        return this.guides;
    }

    /* JADX INFO: renamed from: R8, reason: from getter */
    public Date getKeyValidEndDatetime() {
        return this.keyValidEndDatetime;
    }

    /* JADX INFO: renamed from: Rb, reason: from getter */
    public Date getDownloadableNoticeDateTime() {
        return this.downloadableNoticeDateTime;
    }

    public String Rn() {
        return getHotelMapUrl();
    }

    public String S9() {
        return getReceiptNo();
    }

    public void Si(boolean z10) {
        this.isUnlocked = z10;
    }

    public void Sm(Date date) {
        this.keyValidStartDatetime = date;
    }

    public W<HotelRoomGuideRoute> Sn() {
        return getHotelRoomGuideRoutes();
    }

    public void Td(int i10) {
        this.roomFloor = i10;
    }

    public void Tg(Date date) {
        this.checkOutDatetime = date;
    }

    public Long Tn() {
        return getKeyId();
    }

    /* JADX INFO: renamed from: Um, reason: from getter */
    public W getHotelRoomGuideRoutes() {
        return this.hotelRoomGuideRoutes;
    }

    public G Un() {
        for (G g10 : G.values()) {
            if (C4448t.a(g10.getValue(), Vn())) {
                return g10;
            }
        }
        return null;
    }

    public String Vn() {
        return getKeyStateValue();
    }

    public Date Wn() {
        return getKeyValidEndDatetime();
    }

    /* JADX INFO: renamed from: X8, reason: from getter */
    public int getHotelMapCoordinateX() {
        return this.hotelMapCoordinateX;
    }

    public Date Xn() {
        return getKeyValidStartDatetime();
    }

    public W<OnlineCheckInNoticeInfo> Yn() {
        return getNotices();
    }

    /* JADX INFO: renamed from: Zb, reason: from getter */
    public Integer getRoomNumber() {
        return this.roomNumber;
    }

    /* JADX INFO: renamed from: Zd, reason: from getter */
    public W getNotices() {
        return this.notices;
    }

    public int Zn() {
        return getRoomFloor();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    public Integer ao() {
        return getRoomNumber();
    }

    /* JADX INFO: renamed from: bh, reason: from getter */
    public String getKeyStateValue() {
        return this.keyStateValue;
    }

    public boolean bo() {
        return getIsLounge();
    }

    public boolean co() {
        return getIsUnlocked();
    }

    public void en(String str) {
        this.guestNameKana = str;
    }

    public void eo(boolean z10) {
        pn(z10);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartKeyRealmObject)) {
            return false;
        }
        SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) other;
        return C4448t.a(getId(), smartKeyRealmObject.getId()) && C4448t.a(S9(), smartKeyRealmObject.S9()) && C4448t.a(On(), smartKeyRealmObject.On()) && C4448t.a(Hn(), smartKeyRealmObject.Hn()) && C4448t.a(Vn(), smartKeyRealmObject.Vn()) && getOwner() == smartKeyRealmObject.getOwner() && Fn() == smartKeyRealmObject.Fn() && C4448t.a(Kn(), smartKeyRealmObject.Kn()) && C4448t.a(Tn(), smartKeyRealmObject.Tn()) && bo() == smartKeyRealmObject.bo() && co() == smartKeyRealmObject.co() && C4448t.a(Mn(), smartKeyRealmObject.Mn()) && C4448t.a(Yn(), smartKeyRealmObject.Yn()) && C4448t.a(ao(), smartKeyRealmObject.ao()) && C4448t.a(Ln(), smartKeyRealmObject.Ln()) && C4448t.a(In(), smartKeyRealmObject.In()) && C4448t.a(Jn(), smartKeyRealmObject.Jn()) && C4448t.a(Xn(), smartKeyRealmObject.Xn()) && C4448t.a(Wn(), smartKeyRealmObject.Wn()) && C4448t.a(Rn(), smartKeyRealmObject.Rn()) && Zn() == smartKeyRealmObject.Zn() && Pn() == smartKeyRealmObject.Pn() && Qn() == smartKeyRealmObject.Qn() && C4448t.a(Sn(), smartKeyRealmObject.Sn());
    }

    public void fo(EnumC1439f enumC1439f) {
        go(String.valueOf(enumC1439f));
    }

    public String getId() {
        return getId();
    }

    public boolean getOwner() {
        return getOwner();
    }

    public void go(String str) {
        uj(str);
    }

    public void h0(String str) {
        this.receiptNo = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((getId().hashCode() * 31) + S9().hashCode()) * 31) + On().hashCode()) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + Vn().hashCode()) * 31) + Boolean.hashCode(getOwner())) * 31) + Boolean.hashCode(Fn())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (Tn() == null ? 0 : Tn().hashCode())) * 31) + Boolean.hashCode(bo())) * 31) + Boolean.hashCode(co())) * 31) + Mn().hashCode()) * 31) + Yn().hashCode()) * 31) + (ao() == null ? 0 : ao().hashCode())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + In().hashCode()) * 31) + Jn().hashCode()) * 31) + (Xn() == null ? 0 : Xn().hashCode())) * 31) + (Wn() != null ? Wn().hashCode() : 0)) * 31) + Rn().hashCode()) * 31) + Integer.hashCode(Zn())) * 31) + Integer.hashCode(Pn())) * 31) + Integer.hashCode(Qn())) * 31) + Sn().hashCode();
    }

    public void ho(Date date) {
        C4448t.f(date, "<set-?>");
        Ic(date);
    }

    public void io(Date date) {
        C4448t.f(date, "<set-?>");
        Tg(date);
    }

    public void jo(Date date) {
        Kh(date);
    }

    public void ko(String str) {
        en(str);
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    /* JADX INFO: renamed from: l8, reason: from getter */
    public Long getKeyId() {
        return this.keyId;
    }

    public void l9(String str) {
        this.keyStateValue = str;
    }

    /* JADX INFO: renamed from: le, reason: from getter */
    public String getGuestNameKana() {
        return this.guestNameKana;
    }

    public void lo(W<OnlineCheckinGuide> w10) {
        C4448t.f(w10, "<set-?>");
        Dg(w10);
    }

    public void m7(int i10) {
        this.hotelMapCoordinateX = i10;
    }

    public void mo(int i10) {
        m7(i10);
    }

    public void no(int i10) {
        ya(i10);
    }

    public void oo(String str) {
        C4448t.f(str, "<set-?>");
        pm(str);
    }

    /* JADX INFO: renamed from: p9, reason: from getter */
    public boolean getAssign() {
        return this.assign;
    }

    public void pm(String str) {
        this.hotelMapUrl = str;
    }

    public void pn(boolean z10) {
        this.assign = z10;
    }

    public void po(W<HotelRoomGuideRoute> w10) {
        C4448t.f(w10, "<set-?>");
        K8(w10);
    }

    /* JADX INFO: renamed from: qc, reason: from getter */
    public int getRoomFloor() {
        return this.roomFloor;
    }

    public void qo(Long l10) {
        Ne(l10);
    }

    public void ro(G g10) {
        so(String.valueOf(g10));
    }

    /* JADX INFO: renamed from: se, reason: from getter */
    public String getHotelMapUrl() {
        return this.hotelMapUrl;
    }

    public void so(String str) {
        C4448t.f(str, "<set-?>");
        l9(str);
    }

    /* JADX INFO: renamed from: t8, reason: from getter */
    public Date getCheckInDatetime() {
        return this.checkInDatetime;
    }

    public void to(Date date) {
        Ja(date);
    }

    public String toString() {
        return "SmartKeyRealmObject(id=" + getId() + ", receiptNo=" + S9() + ", hotelCodeValue=" + On() + ", buildingCodeValue=" + Hn() + ", keyStateValue=" + Vn() + ", owner=" + getOwner() + ", assign=" + Fn() + ", downloadableNoticeDateTime=" + Kn() + ", keyId=" + Tn() + ", isLounge=" + bo() + ", isUnlocked=" + co() + ", guides=" + Mn() + ", notices=" + Yn() + ", roomNumber=" + ao() + ", guestNameKana=" + Ln() + ", checkInDatetime=" + In() + ", checkOutDatetime=" + Jn() + ", keyValidStartDatetime=" + Xn() + ", keyValidEndDatetime=" + Wn() + ", hotelMapUrl=" + Rn() + ", roomFloor=" + Zn() + ", hotelMapCoordinateX=" + Pn() + ", hotelMapCoordinateY=" + Qn() + ", hotelRoomGuideRoutes=" + Sn() + ")";
    }

    public void uj(String str) {
        this.buildingCodeValue = str;
    }

    public void uo(Date date) {
        Sm(date);
    }

    public void vo(boolean z10) {
        Om(z10);
    }

    public void wo(W<OnlineCheckInNoticeInfo> w10) {
        C4448t.f(w10, "<set-?>");
        Qi(w10);
    }

    /* JADX INFO: renamed from: x9, reason: from getter */
    public String getBuildingCodeValue() {
        return this.buildingCodeValue;
    }

    public void xo(boolean z10) {
        I(z10);
    }

    public void ya(int i10) {
        this.hotelMapCoordinateY = i10;
    }

    public void yo(int i10) {
        Td(i10);
    }

    public void z3(String str) {
        this.hotelCodeValue = str;
    }

    public void zo(Integer num) {
        Ol(num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ SmartKeyRealmObject(String str, String str2, String str3, String str4, String str5, boolean z10, boolean z11, Date date, Long l10, boolean z12, boolean z13, W w10, W w11, Integer num, String str6, Date date2, Date date3, Date date4, Date date5, String str7, int i10, int i11, int i12, W w12, int i13, C4440k c4440k) {
        this((i13 & 1) != 0 ? "" : str, (i13 & 2) != 0 ? "" : str2, (i13 & 4) != 0 ? "DAH" : str3, (i13 & 8) != 0 ? null : str4, (i13 & 16) != 0 ? "NONE" : str5, (i13 & 32) != 0 ? false : z10, (i13 & 64) != 0 ? false : z11, (i13 & 128) != 0 ? null : date, (i13 & 256) != 0 ? null : l10, (i13 & 512) != 0 ? false : z12, (i13 & 1024) != 0 ? false : z13, (i13 & 2048) != 0 ? new W() : w10, (i13 & 4096) != 0 ? new W() : w11, (i13 & 8192) != 0 ? null : num, (i13 & 16384) != 0 ? null : str6, (i13 & 32768) != 0 ? new Date() : date2, (i13 & 65536) != 0 ? new Date() : date3, (i13 & 131072) != 0 ? null : date4, (i13 & 262144) != 0 ? null : date5, (i13 & 524288) == 0 ? str7 : "", (i13 & 1048576) != 0 ? 0 : i10, (i13 & 2097152) != 0 ? -1 : i11, (i13 & 4194304) == 0 ? i12 : -1, (i13 & 8388608) != 0 ? new W() : w12);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SmartKeyRealmObject(String id, String receiptNo, String hotelCodeValue, String str, String keyStateValue, boolean z10, boolean z11, Date date, Long l10, boolean z12, boolean z13, W<OnlineCheckinGuide> guides, W<OnlineCheckInNoticeInfo> notices, Integer num, String str2, Date checkInDatetime, Date checkOutDatetime, Date date2, Date date3, String hotelMapUrl, int i10, int i11, int i12, W<HotelRoomGuideRoute> hotelRoomGuideRoutes) {
        C4448t.f(id, "id");
        C4448t.f(receiptNo, "receiptNo");
        C4448t.f(hotelCodeValue, "hotelCodeValue");
        C4448t.f(keyStateValue, "keyStateValue");
        C4448t.f(guides, "guides");
        C4448t.f(notices, "notices");
        C4448t.f(checkInDatetime, "checkInDatetime");
        C4448t.f(checkOutDatetime, "checkOutDatetime");
        C4448t.f(hotelMapUrl, "hotelMapUrl");
        C4448t.f(hotelRoomGuideRoutes, "hotelRoomGuideRoutes");
        if (this instanceof o) {
            ((o) this).jj();
        }
        N(id);
        h0(receiptNo);
        z3(hotelCodeValue);
        uj(str);
        l9(keyStateValue);
        I(z10);
        pn(z11);
        Kh(date);
        Ne(l10);
        Om(z12);
        Si(z13);
        Dg(guides);
        Qi(notices);
        Ol(num);
        en(str2);
        Ic(checkInDatetime);
        Tg(checkOutDatetime);
        Sm(date2);
        Ja(date3);
        pm(hotelMapUrl);
        Td(i10);
        m7(i11);
        ya(i12);
        K8(hotelRoomGuideRoutes);
    }
}
