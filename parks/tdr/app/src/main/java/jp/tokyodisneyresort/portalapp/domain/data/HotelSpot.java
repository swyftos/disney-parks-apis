package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0732y;
import O7.N;
import P7.c;
import io.realm.A2;
import io.realm.AbstractC1490c0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import v8.b;

/* JADX INFO: compiled from: HotelSpot.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\by\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BÓ\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\b\b\u0002\u0010!\u001a\u00020\u0006\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010#\u001a\u00020\u0019\u0012\b\b\u0002\u0010$\u001a\u00020\u0019\u0012\b\b\u0002\u0010%\u001a\u00020\u0019\u0012\b\b\u0002\u0010&\u001a\u00020\u0019\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00102\u001a\u00020\u00192\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b2\u00103R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010,\"\u0004\b=\u0010>R\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010;\u001a\u0004\b@\u0010,\"\u0004\bA\u0010>R\"\u0010\t\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u00105\u001a\u0004\bC\u00107\"\u0004\bD\u00109R\"\u0010\n\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bE\u0010;\u001a\u0004\bF\u0010,\"\u0004\bG\u0010>R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010;\u001a\u0004\bU\u0010,\"\u0004\bV\u0010>R$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010;\u001a\u0004\bX\u0010,\"\u0004\bY\u0010>R(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bZ\u0010O\u001a\u0004\b[\u0010Q\"\u0004\b\\\u0010SR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u0010O\u001a\u0004\b^\u0010Q\"\u0004\b_\u0010SR$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u0010;\u001a\u0004\ba\u0010,\"\u0004\bb\u0010>R$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bc\u0010;\u001a\u0004\bd\u0010,\"\u0004\be\u0010>R$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010;\u001a\u0004\bg\u0010,\"\u0004\bh\u0010>R\"\u0010\u001a\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bo\u0010O\u001a\u0004\bp\u0010Q\"\u0004\bq\u0010SR$\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\br\u0010;\u001a\u0004\bs\u0010,\"\u0004\bt\u0010>R\"\u0010\u001e\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010j\u001a\u0004\bv\u0010l\"\u0004\bw\u0010nR$\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bx\u0010;\u001a\u0004\by\u0010,\"\u0004\bz\u0010>R(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b{\u0010O\u001a\u0004\b|\u0010Q\"\u0004\b}\u0010SR#\u0010!\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0013\n\u0004\b~\u0010;\u001a\u0004\b\u007f\u0010,\"\u0005\b\u0080\u0001\u0010>R*\u0010\"\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R%\u0010#\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010j\u001a\u0005\b\u0088\u0001\u0010l\"\u0005\b\u0089\u0001\u0010nR%\u0010$\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010j\u001a\u0005\b\u008b\u0001\u0010l\"\u0005\b\u008c\u0001\u0010nR%\u0010%\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010j\u001a\u0005\b\u008e\u0001\u0010l\"\u0005\b\u008f\u0001\u0010nR%\u0010&\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010j\u001a\u0005\b\u0091\u0001\u0010l\"\u0005\b\u0092\u0001\u0010nR'\u0010'\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010;\u001a\u0005\b\u0094\u0001\u0010,\"\u0005\b\u0095\u0001\u0010>R'\u0010(\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010;\u001a\u0005\b\u0097\u0001\u0010,\"\u0005\b\u0098\u0001\u0010>R&\u0010\u009c\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010;\u001a\u0005\b\u009a\u0001\u0010,\"\u0005\b\u009b\u0001\u0010>R(\u0010¢\u0001\u001a\u00020-8V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0005\b\u009f\u0001\u0010/\"\u0006\b \u0001\u0010¡\u0001R'\u0010¥\u0001\u001a\u00020-8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b£\u0001\u0010\u009e\u0001\u001a\u0004\b\u0005\u0010/\"\u0006\b¤\u0001\u0010¡\u0001R&\u0010©\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b¦\u0001\u0010;\u001a\u0005\b§\u0001\u0010,\"\u0005\b¨\u0001\u0010>R,\u0010°\u0001\u001a\u00030ª\u00012\b\u0010«\u0001\u001a\u00030ª\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R0\u0010¶\u0001\u001a\u0005\u0018\u00010±\u00012\n\u0010«\u0001\u001a\u0005\u0018\u00010±\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001¨\u0006·\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "Lio/realm/c0;", "LP7/a;", "LP7/c;", "", "id", "", "name", "nameKana", "weight", "parkTypeValue", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Announcement;", "announcements", "sponsor", "overview", "Ljp/tokyodisneyresort/portalapp/domain/data/Tag;", "tags", "Ljp/tokyodisneyresort/portalapp/domain/data/Accessibility;", "accessibilities", "locationCode", "latitude", "longitude", "", "insideMap", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "images", "thumbnail", "souvenirMedal", "note", "filters", "facilityCode", "photoMapFlg", "standbyPass", "premierAccess", "entryRequest", "dummyFacility", "hotelSpotTypeValue", "facilityLabelImageUrl", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLio/realm/W;Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/Boolean;ZZZZLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "Zg", "setNameKana", "d", "N9", "setWeight", "e", "en", "setParkTypeValue", "f", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "wm", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "g", "Lio/realm/W;", "Eg", "()Lio/realm/W;", "setAnnouncements", "(Lio/realm/W;)V", "h", "od", "setSponsor", "i", "Kb", "setOverview", "j", "Ja", "setTags", "k", "Qa", "setAccessibilities", "l", "dn", "setLocationCode", "m", "getLatitude", "setLatitude", "n", "getLongitude", "setLongitude", "o", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "p", "Hm", "setImages", "q", "mh", "setThumbnail", "r", "hn", "setSouvenirMedal", "s", "na", "setNote", "t", "getFilters", "setFilters", "u", "a4", "setFacilityCode", "v", "Ljava/lang/Boolean;", "fn", "()Ljava/lang/Boolean;", "setPhotoMapFlg", "(Ljava/lang/Boolean;)V", "w", "in", "setStandbyPass", "x", "gn", "setPremierAccess", "y", "Zm", "setEntryRequest", "z", "ib", "setDummyFacility", "A", "cn", "setHotelSpotTypeValue", "B", "an", "setFacilityLabelImageUrl", "C", "Ok", "setMapId", "mapId", "D", "I", "ne", "setIconRes", "(I)V", "iconRes", "E", "setSelectedIconRes", "selectedIconRes", "F", "getTitle", "setTitle", "title", "LO7/N;", "value", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "LO7/y;", "bn", "()LO7/y;", "setHotelSpotType", "(LO7/y;)V", "hotelSpotType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class HotelSpot extends AbstractC1490c0 implements P7.a, c, A2 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @p050r6.c("hotelSpotType")
    private String hotelSpotTypeValue;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @p050r6.c("facilityLabelImageUrl")
    private String facilityLabelImageUrl;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @p050r6.c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @p050r6.c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @p050r6.c("nameKana")
    private String nameKana;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @p050r6.c("weight")
    private long weight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @p050r6.c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @p050r6.c("area")
    private Area area;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @p050r6.c("announcements")
    private W<Announcement> announcements;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @p050r6.c("sponsor")
    private String sponsor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @p050r6.c("overview")
    private String overview;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @p050r6.c("tags")
    private W<Tag> tags;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @p050r6.c("accessibilities")
    private W<Accessibility> accessibilities;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @p050r6.c("locationCode")
    private String locationCode;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @p050r6.c("latitude")
    private String latitude;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @p050r6.c("longitude")
    private String longitude;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @p050r6.c("insideMap")
    private boolean insideMap;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @p050r6.c("images")
    private W<RealmString> images;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @p050r6.c("thumbnail")
    private String thumbnail;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @p050r6.c("souvenirMedal")
    private boolean souvenirMedal;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @p050r6.c("note")
    private String note;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @p050r6.c("filters")
    private W<RealmString> filters;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @p050r6.c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @p050r6.c("photoMapFlg")
    private Boolean photoMapFlg;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @p050r6.c("standbyPass")
    private boolean standbyPass;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @p050r6.c("premierAccess")
    private boolean premierAccess;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @p050r6.c("entryRequest")
    private boolean entryRequest;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @p050r6.c("dummyFacility")
    private boolean dummyFacility;

    /* JADX INFO: compiled from: HotelSpot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC0732y.values().length];
            try {
                iArr[EnumC0732y.DISNEY_AMBASSADOR_HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0732y.TOKYO_DISNEYLAND_HOTEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0732y.TOKYO_DISNEYSEA_HOTEL_MIRA_COSTA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0732y.TOKYO_DISNEY_RESORT_TOY_STORY_HOTEL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC0732y.TOKYO_DISNEYSEA_FANTASY_SPRINGS_HOTEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC0732y.SUNROUTE_PLAZA_TOKYO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC0732y.TOKYO_BAY_MAIHAMA_HOTEL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC0732y.TOKYO_BAY_MAIHAMA_HOTEL_CLUB_RESORT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC0732y.HILTON_TOKYO_BAY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC0732y.HOTEL_OKURA_TOKYO_BAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC0732y.SHERATON_GRANDE_TOKYO_BAY_HOTEL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotelSpot() {
        this(0L, null, null, 0L, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, false, false, false, false, null, null, 268435455, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public String getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: C0, reason: from getter */
    public W getTags() {
        return this.tags;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    public void D0(W w) {
        this.announcements = w;
    }

    @Override // P7.a
    public W<Announcement> Eg() {
        return getAnnouncements();
    }

    /* JADX INFO: renamed from: H0, reason: from getter */
    public String getOverview() {
        return this.overview;
    }

    @Override // P7.a
    public W<RealmString> Hm() {
        return getImages();
    }

    public void I0(boolean z) {
        this.premierAccess = z;
    }

    public void J0(String str) {
        this.overview = str;
    }

    @Override // P7.a
    public W<Tag> Ja() {
        return getTags();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[RETURN] */
    @Override // P7.a, P7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        for (N n : N.values()) {
            if (t.a(n.getValue(), en())) {
                if (n == null) {
                    return N.TDL;
                }
                return n;
            }
        }
        n = null;
        if (n == null) {
            return N.TDL;
        }
        return n;
    }

    @Override // P7.a
    public String Kb() {
        return getOverview();
    }

    public void L0(W w) {
        this.accessibilities = w;
    }

    /* JADX INFO: renamed from: Lh, reason: from getter */
    public String getHotelSpotTypeValue() {
        return this.hotelSpotTypeValue;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public Area getArea() {
        return this.area;
    }

    public void M0(String str) {
        this.locationCode = str;
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public W getAccessibilities() {
        return this.accessibilities;
    }

    @Override // P7.a
    public long N9() {
        return getWeight();
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public String getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: O0, reason: from getter */
    public Boolean getPhotoMapFlg() {
        return this.photoMapFlg;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: Ok */
    public String getMapId() {
        return getId() + "HotelSpot";
    }

    public void P(Area area) {
        this.area = area;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public String getNameKana() {
        return this.nameKana;
    }

    @Override // P7.a
    public W<Accessibility> Qa() {
        return getAccessibilities();
    }

    public void R(String str) {
        this.nameKana = str;
    }

    /* JADX INFO: renamed from: R0, reason: from getter */
    public W getAnnouncements() {
        return this.announcements;
    }

    public void R7(String str) {
        this.hotelSpotTypeValue = str;
    }

    public void S(String str) {
        this.thumbnail = str;
    }

    public void S0(boolean z) {
        this.standbyPass = z;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public boolean getEntryRequest() {
        return this.entryRequest;
    }

    public void T0(Boolean bool) {
        this.photoMapFlg = bool;
    }

    public void U(W w) {
        this.images = w;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public String getSponsor() {
        return this.sponsor;
    }

    public void X(String str) {
        this.sponsor = str;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public W getImages() {
        return this.images;
    }

    @Override // P7.a
    public String Zg() {
        return getNameKana();
    }

    public boolean Zm() {
        return getEntryRequest();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    @Override // P7.a
    public String a4() {
        return getFacilityCode();
    }

    public String an() {
        return getFacilityLabelImageUrl();
    }

    public void b(String str) {
        this.name = str;
    }

    public void b0(boolean z) {
        this.entryRequest = z;
    }

    public EnumC0732y bn() {
        for (EnumC0732y enumC0732y : EnumC0732y.values()) {
            if (t.a(enumC0732y.getValue(), cn())) {
                return enumC0732y;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public String cn() {
        return getHotelSpotTypeValue();
    }

    public void d(long j) {
        this.id = j;
    }

    public String dn() {
        return getLocationCode();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public void e0(String str) {
        this.note = str;
    }

    public String en() {
        return getParkTypeValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelSpot)) {
            return false;
        }
        HotelSpot hotelSpot = (HotelSpot) other;
        return getId() == hotelSpot.getId() && t.a(getName(), hotelSpot.getName()) && t.a(Zg(), hotelSpot.Zg()) && N9() == hotelSpot.N9() && t.a(en(), hotelSpot.en()) && t.a(wm(), hotelSpot.wm()) && t.a(Eg(), hotelSpot.Eg()) && t.a(od(), hotelSpot.od()) && t.a(Kb(), hotelSpot.Kb()) && t.a(Ja(), hotelSpot.Ja()) && t.a(Qa(), hotelSpot.Qa()) && t.a(dn(), hotelSpot.dn()) && t.a(getLatitude(), hotelSpot.getLatitude()) && t.a(getLongitude(), hotelSpot.getLongitude()) && getInsideMap() == hotelSpot.getInsideMap() && t.a(Hm(), hotelSpot.Hm()) && t.a(mh(), hotelSpot.mh()) && hn() == hotelSpot.hn() && t.a(na(), hotelSpot.na()) && t.a(getFilters(), hotelSpot.getFilters()) && t.a(a4(), hotelSpot.a4()) && t.a(fn(), hotelSpot.fn()) && in() == hotelSpot.in() && gn() == hotelSpot.gn() && Zm() == hotelSpot.Zm() && ib() == hotelSpot.ib() && t.a(cn(), hotelSpot.cn()) && t.a(an(), hotelSpot.an());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public boolean getPremierAccess() {
        return this.premierAccess;
    }

    public Boolean fn() {
        return getPhotoMapFlg();
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: g6, reason: from getter */
    public String getFacilityLabelImageUrl() {
        return this.facilityLabelImageUrl;
    }

    @Override // P7.a
    public W<RealmString> getFilters() {
        return getFilters();
    }

    @Override // P7.a
    public long getId() {
        return getId();
    }

    @Override // P7.a, P7.c
    public String getLatitude() {
        return getLatitude();
    }

    @Override // P7.a, P7.c
    public String getLongitude() {
        return getLongitude();
    }

    @Override // P7.a
    public String getName() {
        return getName();
    }

    @Override // P7.c
    public String getTitle() {
        return getName();
    }

    public boolean gn() {
        return getPremierAccess();
    }

    public void h(long j) {
        this.weight = j;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + Zg().hashCode()) * 31) + Long.hashCode(N9())) * 31) + en().hashCode()) * 31) + (wm() == null ? 0 : wm().hashCode())) * 31) + Eg().hashCode()) * 31) + (od() == null ? 0 : od().hashCode())) * 31) + (Kb() == null ? 0 : Kb().hashCode())) * 31) + Ja().hashCode()) * 31) + Qa().hashCode()) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (getLatitude() == null ? 0 : getLatitude().hashCode())) * 31) + (getLongitude() == null ? 0 : getLongitude().hashCode())) * 31) + Boolean.hashCode(getInsideMap())) * 31) + Hm().hashCode()) * 31) + (mh() == null ? 0 : mh().hashCode())) * 31) + Boolean.hashCode(hn())) * 31) + (na() == null ? 0 : na().hashCode())) * 31) + getFilters().hashCode()) * 31) + a4().hashCode()) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + Boolean.hashCode(in())) * 31) + Boolean.hashCode(gn())) * 31) + Boolean.hashCode(Zm())) * 31) + Boolean.hashCode(ib())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (an() != null ? an().hashCode() : 0);
    }

    public boolean hn() {
        return getSouvenirMedal();
    }

    public void i(String str) {
        this.title = str;
    }

    @Override // P7.a
    public boolean ib() {
        return getDummyFacility();
    }

    @Override // P7.c
    /* JADX INFO: renamed from: id */
    public int getSelectedIconRes() {
        return getSelectedIconRes();
    }

    public boolean in() {
        return getStandbyPass();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getLatitude() {
        return this.latitude;
    }

    public void m0(W w) {
        this.filters = w;
    }

    @Override // P7.a, P7.c
    /* JADX INFO: renamed from: m5 */
    public boolean getInsideMap() {
        return getInsideMap();
    }

    @Override // P7.a
    public String mh() {
        return getThumbnail();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public W getFilters() {
        return this.filters;
    }

    @Override // P7.a
    public String na() {
        return getNote();
    }

    @Override // P7.c
    /* JADX INFO: renamed from: ne */
    public int getIconRes() {
        EnumC0732y enumC0732yBn = bn();
        switch (enumC0732yBn == null ? -1 : a.a[enumC0732yBn.ordinal()]) {
            case 1:
                return R$drawable.mappin_hotel_ambassadorhotel;
            case 2:
                return R$drawable.mappin_hotel_tokyodisneylandhotel;
            case 3:
                return R$drawable.mappin_hotel_tokyodsineysea_hotelmirakosta;
            case 4:
                return R$drawable.mappin_hotel_mappin_hotel_tokyodisneyresort_toystoryhotel;
            case 5:
                return R$drawable.mappin_hotel_fantasy_springs;
            case 6:
                return R$drawable.mappin_hotel_tokyobay_maihama_first_resort;
            case 7:
                return b.a.w() ? R$drawable.mappin_hotel_maihamavirwhotel : R$drawable.mappin_hotel_tokyobaymaihama;
            case 8:
                return R$drawable.mappin_grand_tokyo_bay_maihama;
            case 9:
                return R$drawable.mappin_hotel_hiltontokyobay;
            case 10:
                return R$drawable.mappin_hotel_okuratokyobay;
            case 11:
                return R$drawable.mappin_hotel_sheratongrandetokyobayhotel;
            default:
                return 0;
        }
    }

    public void o(String str) {
        this.longitude = str;
    }

    /* JADX INFO: renamed from: o0, reason: from getter */
    public boolean getStandbyPass() {
        return this.standbyPass;
    }

    @Override // P7.a
    public String od() {
        return getSponsor();
    }

    public void p(String str) {
        this.latitude = str;
    }

    public void p6(String str) {
        this.facilityLabelImageUrl = str;
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public boolean getSouvenirMedal() {
        return this.souvenirMedal;
    }

    public void r0(boolean z) {
        this.souvenirMedal = z;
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
        return "HotelSpot(id=" + getId() + ", name=" + getName() + ", nameKana=" + Zg() + ", weight=" + N9() + ", parkTypeValue=" + en() + ", area=" + wm() + ", announcements=" + Eg() + ", sponsor=" + od() + ", overview=" + Kb() + ", tags=" + Ja() + ", accessibilities=" + Qa() + ", locationCode=" + dn() + ", latitude=" + getLatitude() + ", longitude=" + getLongitude() + ", insideMap=" + getInsideMap() + ", images=" + Hm() + ", thumbnail=" + mh() + ", souvenirMedal=" + hn() + ", note=" + na() + ", filters=" + getFilters() + ", facilityCode=" + a4() + ", photoMapFlg=" + fn() + ", standbyPass=" + in() + ", premierAccess=" + gn() + ", entryRequest=" + Zm() + ", dummyFacility=" + ib() + ", hotelSpotTypeValue=" + cn() + ", facilityLabelImageUrl=" + an() + ")";
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public String getLocationCode() {
        return this.locationCode;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public int getIconRes() {
        return this.iconRes;
    }

    @Override // P7.a
    public Area wm() {
        return getArea();
    }

    public void x(int i) {
        this.selectedIconRes = i;
    }

    /* JADX INFO: renamed from: x0, reason: from getter */
    public boolean getDummyFacility() {
        return this.dummyFacility;
    }

    public void y(int i) {
        this.iconRes = i;
    }

    public void y0(boolean z) {
        this.dummyFacility = z;
    }

    public void z(String str) {
        this.mapId = str;
    }

    public void z0(W w) {
        this.tags = w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ HotelSpot(long j, String str, String str2, long j2, String str3, Area area, W w, String str4, String str5, W w2, W w3, String str6, String str7, String str8, boolean z, W w8, String str9, boolean z2, String str10, W w9, String str11, Boolean bool, boolean z3, boolean z8, boolean z9, boolean z10, String str12, String str13, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) == 0 ? j2 : 0L, (i & 16) != 0 ? "TDL" : str3, (i & 32) != 0 ? null : area, (i & 64) != 0 ? new W() : w, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? new W() : w2, (i & 1024) != 0 ? new W() : w3, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : str7, (i & 8192) != 0 ? null : str8, (i & 16384) != 0 ? false : z, (i & 32768) != 0 ? new W() : w8, (i & 65536) != 0 ? null : str9, (i & 131072) != 0 ? false : z2, (i & 262144) != 0 ? null : str10, (i & 524288) != 0 ? new W() : w9, (i & 1048576) == 0 ? str11 : "", (i & 2097152) != 0 ? null : bool, (i & 4194304) != 0 ? false : z3, (i & 8388608) != 0 ? false : z8, (i & 16777216) != 0 ? false : z9, (i & 33554432) == 0 ? z10 : false, (i & 67108864) != 0 ? null : str12, (i & 134217728) != 0 ? null : str13);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotelSpot(long j, String str, String str2, long j2, String str3, Area area, W<Announcement> w, String str4, String str5, W<Tag> w2, W<Accessibility> w3, String str6, String str7, String str8, boolean z, W<RealmString> w8, String str9, boolean z2, String str10, W<RealmString> w9, String str11, Boolean bool, boolean z3, boolean z8, boolean z9, boolean z10, String str12, String str13) {
        t.f(str, "name");
        t.f(str2, "nameKana");
        t.f(str3, "parkTypeValue");
        t.f(w, "announcements");
        t.f(w2, "tags");
        t.f(w3, "accessibilities");
        t.f(w8, "images");
        t.f(w9, "filters");
        t.f(str11, "facilityCode");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        b(str);
        R(str2);
        h(j2);
        l(str3);
        P(area);
        D0(w);
        X(str4);
        J0(str5);
        z0(w2);
        L0(w3);
        M0(str6);
        p(str7);
        o(str8);
        t(z);
        U(w8);
        S(str9);
        r0(z2);
        e0(str10);
        m0(w9);
        g(str11);
        T0(bool);
        S0(z3);
        I0(z8);
        b0(z9);
        y0(z10);
        R7(str12);
        p6(str13);
        z("");
        i("");
    }
}
