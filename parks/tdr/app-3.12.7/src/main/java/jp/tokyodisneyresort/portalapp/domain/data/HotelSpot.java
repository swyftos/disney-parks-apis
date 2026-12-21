package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1464y;
import L7.N;
import M7.c;
import io.realm.AbstractC3465c0;
import io.realm.D2;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: HotelSpot.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\bz\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BÓ\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\b\b\u0002\u0010!\u001a\u00020\u0006\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010#\u001a\u00020\u0019\u0012\b\b\u0002\u0010$\u001a\u00020\u0019\u0012\b\b\u0002\u0010%\u001a\u00020\u0019\u0012\b\b\u0002\u0010&\u001a\u00020\u0019\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00102\u001a\u00020\u00192\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b2\u00103R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010,\"\u0004\b=\u0010>R\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010;\u001a\u0004\b@\u0010,\"\u0004\bA\u0010>R\"\u0010\t\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u00105\u001a\u0004\bC\u00107\"\u0004\bD\u00109R\"\u0010\n\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bE\u0010;\u001a\u0004\bF\u0010,\"\u0004\bG\u0010>R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010;\u001a\u0004\bU\u0010,\"\u0004\bV\u0010>R$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010;\u001a\u0004\bX\u0010,\"\u0004\bY\u0010>R(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bZ\u0010O\u001a\u0004\b[\u0010Q\"\u0004\b\\\u0010SR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u0010O\u001a\u0004\b^\u0010Q\"\u0004\b_\u0010SR$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u0010;\u001a\u0004\ba\u0010,\"\u0004\bb\u0010>R$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bc\u0010;\u001a\u0004\bd\u0010,\"\u0004\be\u0010>R$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010;\u001a\u0004\bg\u0010,\"\u0004\bh\u0010>R\"\u0010\u001a\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bo\u0010O\u001a\u0004\bp\u0010Q\"\u0004\bq\u0010SR$\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\br\u0010;\u001a\u0004\bs\u0010,\"\u0004\bt\u0010>R\"\u0010\u001e\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010j\u001a\u0004\bv\u0010l\"\u0004\bw\u0010nR$\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bx\u0010;\u001a\u0004\by\u0010,\"\u0004\bz\u0010>R(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b{\u0010O\u001a\u0004\b|\u0010Q\"\u0004\b}\u0010SR#\u0010!\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0013\n\u0004\b~\u0010;\u001a\u0004\b\u007f\u0010,\"\u0005\b\u0080\u0001\u0010>R*\u0010\"\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R%\u0010#\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010j\u001a\u0005\b\u0088\u0001\u0010l\"\u0005\b\u0089\u0001\u0010nR%\u0010$\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010j\u001a\u0005\b\u008b\u0001\u0010l\"\u0005\b\u008c\u0001\u0010nR%\u0010%\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010j\u001a\u0005\b\u008e\u0001\u0010l\"\u0005\b\u008f\u0001\u0010nR%\u0010&\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010j\u001a\u0005\b\u0091\u0001\u0010l\"\u0005\b\u0092\u0001\u0010nR'\u0010'\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010;\u001a\u0005\b\u0094\u0001\u0010,\"\u0005\b\u0095\u0001\u0010>R'\u0010(\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010;\u001a\u0005\b\u0097\u0001\u0010,\"\u0005\b\u0098\u0001\u0010>R&\u0010\u009c\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010;\u001a\u0005\b\u009a\u0001\u0010,\"\u0005\b\u009b\u0001\u0010>R(\u0010¢\u0001\u001a\u00020-8V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0005\b\u009f\u0001\u0010/\"\u0006\b \u0001\u0010¡\u0001R(\u0010¦\u0001\u001a\u00020-8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b£\u0001\u0010\u009e\u0001\u001a\u0005\b¤\u0001\u0010/\"\u0006\b¥\u0001\u0010¡\u0001R&\u0010ª\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b§\u0001\u0010;\u001a\u0005\b¨\u0001\u0010,\"\u0005\b©\u0001\u0010>R,\u0010±\u0001\u001a\u00030«\u00012\b\u0010¬\u0001\u001a\u00030«\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R0\u0010·\u0001\u001a\u0005\u0018\u00010²\u00012\n\u0010¬\u0001\u001a\u0005\u0018\u00010²\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001¨\u0006¸\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "Lio/realm/c0;", "LM7/a;", "LM7/c;", "", "id", "", "name", "nameKana", "weight", "parkTypeValue", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Announcement;", "announcements", "sponsor", "overview", "Ljp/tokyodisneyresort/portalapp/domain/data/Tag;", "tags", "Ljp/tokyodisneyresort/portalapp/domain/data/Accessibility;", "accessibilities", "locationCode", "latitude", "longitude", "", "insideMap", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "images", "thumbnail", "souvenirMedal", "note", "filters", "facilityCode", "photoMapFlg", "standbyPass", "premierAccess", "entryRequest", "dummyFacility", "hotelSpotTypeValue", "facilityLabelImageUrl", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLio/realm/W;Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/Boolean;ZZZZLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "th", "setNameKana", "d", "U9", "setWeight", "e", "Kn", "setParkTypeValue", "f", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "g", "Lio/realm/W;", "Xg", "()Lio/realm/W;", "setAnnouncements", "(Lio/realm/W;)V", "h", "Cd", "setSponsor", "i", "Vb", "setOverview", "j", "Ta", "setTags", "k", "ab", "setAccessibilities", "l", "Jn", "setLocationCode", "m", "getLatitude", "setLatitude", "n", "getLongitude", "setLongitude", "o", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "p", "mn", "setImages", "q", "Hh", "setThumbnail", "r", "Nn", "setSouvenirMedal", "s", "ua", "setNote", "t", "getFilters", "setFilters", "u", "a4", "setFacilityCode", "v", "Ljava/lang/Boolean;", "Ln", "()Ljava/lang/Boolean;", "setPhotoMapFlg", "(Ljava/lang/Boolean;)V", "w", "On", "setStandbyPass", "x", "Mn", "setPremierAccess", "y", "Fn", "setEntryRequest", "z", "sb", "setDummyFacility", "A", "In", "setHotelSpotTypeValue", "B", "Gn", "setFacilityLabelImageUrl", "C", "pl", "setMapId", "mapId", "D", "I", "Ce", "setIconRes", "(I)V", "iconRes", "E", "wd", "setSelectedIconRes", "selectedIconRes", "F", "getTitle", "setTitle", "title", "LL7/N;", "value", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "LL7/y;", "Hn", "()LL7/y;", "setHotelSpotType", "(LL7/y;)V", "hotelSpotType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class HotelSpot extends AbstractC3465c0 implements M7.a, c, D2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("hotelSpotType")
    private String hotelSpotTypeValue;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("facilityLabelImageUrl")
    private String facilityLabelImageUrl;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("nameKana")
    private String nameKana;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("weight")
    private long weight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("area")
    private Area area;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("announcements")
    private W<Announcement> announcements;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("sponsor")
    private String sponsor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("overview")
    private String overview;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("tags")
    private W<Tag> tags;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("accessibilities")
    private W<Accessibility> accessibilities;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("locationCode")
    private String locationCode;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("latitude")
    private String latitude;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("longitude")
    private String longitude;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("insideMap")
    private boolean insideMap;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("images")
    private W<RealmString> images;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("thumbnail")
    private String thumbnail;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("souvenirMedal")
    private boolean souvenirMedal;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("note")
    private String note;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("filters")
    private W<RealmString> filters;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("photoMapFlg")
    private Boolean photoMapFlg;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("standbyPass")
    private boolean standbyPass;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("premierAccess")
    private boolean premierAccess;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("entryRequest")
    private boolean entryRequest;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("dummyFacility")
    private boolean dummyFacility;

    /* JADX INFO: compiled from: HotelSpot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39180a;

        static {
            int[] iArr = new int[EnumC1464y.values().length];
            try {
                iArr[EnumC1464y.DISNEY_AMBASSADOR_HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1464y.TOKYO_DISNEYLAND_HOTEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1464y.TOKYO_DISNEYSEA_HOTEL_MIRA_COSTA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1464y.TOKYO_DISNEY_RESORT_TOY_STORY_HOTEL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1464y.TOKYO_DISNEYSEA_FANTASY_SPRINGS_HOTEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1464y.SUNROUTE_PLAZA_TOKYO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC1464y.TOKYO_BAY_MAIHAMA_HOTEL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC1464y.TOKYO_BAY_MAIHAMA_HOTEL_CLUB_RESORT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC1464y.HILTON_TOKYO_BAY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC1464y.HOTEL_OKURA_TOKYO_BAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC1464y.SHERATON_GRANDE_TOKYO_BAY_HOTEL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f39180a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotelSpot() {
        this(0L, null, null, 0L, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, false, false, false, false, null, null, 268435455, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    @Override // M7.c
    public boolean Ba() {
        return c.a.a(this);
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public String getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: C0, reason: from getter */
    public W getTags() {
        return this.tags;
    }

    @Override // M7.a
    public String Cd() {
        return getSponsor();
    }

    @Override // M7.c
    /* JADX INFO: renamed from: Ce */
    public int getIconRes() {
        EnumC1464y enumC1464yHn = Hn();
        switch (enumC1464yHn == null ? -1 : a.f39180a[enumC1464yHn.ordinal()]) {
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
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return R$drawable.mappin_hotel_tokyobay_maihama_first_resort;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return R$drawable.mappin_hotel_maihamavirwhotel;
            case e.BYTES_FIELD_NUMBER /* 8 */:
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

    /* JADX INFO: renamed from: D, reason: from getter */
    public int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    public void D0(W w10) {
        this.announcements = w10;
    }

    public boolean Fn() {
        return getEntryRequest();
    }

    public String Gn() {
        return getFacilityLabelImageUrl();
    }

    /* JADX INFO: renamed from: H0, reason: from getter */
    public String getOverview() {
        return this.overview;
    }

    @Override // M7.a
    public String Hh() {
        return getThumbnail();
    }

    public EnumC1464y Hn() {
        for (EnumC1464y enumC1464y : EnumC1464y.values()) {
            if (C4448t.a(enumC1464y.getValue(), In())) {
                return enumC1464y;
            }
        }
        return null;
    }

    public void I0(boolean z10) {
        this.premierAccess = z10;
    }

    public String In() {
        return getHotelSpotTypeValue();
    }

    public void J0(String str) {
        this.overview = str;
    }

    public String Jn() {
        return getLocationCode();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[RETURN] */
    @Override // M7.a, M7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        for (N n10 : N.values()) {
            if (C4448t.a(n10.getValue(), Kn())) {
                if (n10 == null) {
                    return N.TDL;
                }
                return n10;
            }
        }
        n10 = null;
        if (n10 == null) {
            return N.TDL;
        }
        return n10;
    }

    public String Kn() {
        return getParkTypeValue();
    }

    public void L0(W w10) {
        this.accessibilities = w10;
    }

    public Boolean Ln() {
        return getPhotoMapFlg();
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public Area getArea() {
        return this.area;
    }

    public void M0(String str) {
        this.locationCode = str;
    }

    public boolean Mn() {
        return getPremierAccess();
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public W getAccessibilities() {
        return this.accessibilities;
    }

    public boolean Nn() {
        return getSouvenirMedal();
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public String getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: O0, reason: from getter */
    public Boolean getPhotoMapFlg() {
        return this.photoMapFlg;
    }

    public boolean On() {
        return getStandbyPass();
    }

    public void P(Area area) {
        this.area = area;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public String getNameKana() {
        return this.nameKana;
    }

    public void R(String str) {
        this.nameKana = str;
    }

    /* JADX INFO: renamed from: R0, reason: from getter */
    public W getAnnouncements() {
        return this.announcements;
    }

    public void S(String str) {
        this.thumbnail = str;
    }

    public void S0(boolean z10) {
        this.standbyPass = z10;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public boolean getEntryRequest() {
        return this.entryRequest;
    }

    public void T0(Boolean bool) {
        this.photoMapFlg = bool;
    }

    @Override // M7.a
    public W<Tag> Ta() {
        return getTags();
    }

    public void U(W w10) {
        this.images = w10;
    }

    public void U7(String str) {
        this.hotelSpotTypeValue = str;
    }

    @Override // M7.a
    public long U9() {
        return getWeight();
    }

    @Override // M7.a
    public String Vb() {
        return getOverview();
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public String getSponsor() {
        return this.sponsor;
    }

    public void X(String str) {
        this.sponsor = str;
    }

    @Override // M7.a
    public W<Announcement> Xg() {
        return getAnnouncements();
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public W getImages() {
        return this.images;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    @Override // M7.a
    public String a4() {
        return getFacilityCode();
    }

    @Override // M7.a
    public W<Accessibility> ab() {
        return getAccessibilities();
    }

    @Override // M7.a
    public Area an() {
        return getArea();
    }

    public void b(String str) {
        this.name = str;
    }

    public void b0(boolean z10) {
        this.entryRequest = z10;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public void d(long j10) {
        this.id = j10;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public void e0(String str) {
        this.note = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelSpot)) {
            return false;
        }
        HotelSpot hotelSpot = (HotelSpot) other;
        return getId() == hotelSpot.getId() && C4448t.a(getName(), hotelSpot.getName()) && C4448t.a(th(), hotelSpot.th()) && U9() == hotelSpot.U9() && C4448t.a(Kn(), hotelSpot.Kn()) && C4448t.a(an(), hotelSpot.an()) && C4448t.a(Xg(), hotelSpot.Xg()) && C4448t.a(Cd(), hotelSpot.Cd()) && C4448t.a(Vb(), hotelSpot.Vb()) && C4448t.a(Ta(), hotelSpot.Ta()) && C4448t.a(ab(), hotelSpot.ab()) && C4448t.a(Jn(), hotelSpot.Jn()) && C4448t.a(getLatitude(), hotelSpot.getLatitude()) && C4448t.a(getLongitude(), hotelSpot.getLongitude()) && getInsideMap() == hotelSpot.getInsideMap() && C4448t.a(mn(), hotelSpot.mn()) && C4448t.a(Hh(), hotelSpot.Hh()) && Nn() == hotelSpot.Nn() && C4448t.a(ua(), hotelSpot.ua()) && C4448t.a(getFilters(), hotelSpot.getFilters()) && C4448t.a(a4(), hotelSpot.a4()) && C4448t.a(Ln(), hotelSpot.Ln()) && On() == hotelSpot.On() && Mn() == hotelSpot.Mn() && Fn() == hotelSpot.Fn() && sb() == hotelSpot.sb() && C4448t.a(In(), hotelSpot.In()) && C4448t.a(Gn(), hotelSpot.Gn());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public boolean getPremierAccess() {
        return this.premierAccess;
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

    @Override // M7.a
    public W<RealmString> getFilters() {
        return getFilters();
    }

    @Override // M7.a
    public long getId() {
        return getId();
    }

    @Override // M7.a, M7.c
    public String getLatitude() {
        return getLatitude();
    }

    @Override // M7.a, M7.c
    public String getLongitude() {
        return getLongitude();
    }

    @Override // M7.a
    public String getName() {
        return getName();
    }

    @Override // M7.c
    public String getTitle() {
        return getName();
    }

    public void h(String str) {
        this.title = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + th().hashCode()) * 31) + Long.hashCode(U9())) * 31) + Kn().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + Xg().hashCode()) * 31) + (Cd() == null ? 0 : Cd().hashCode())) * 31) + (Vb() == null ? 0 : Vb().hashCode())) * 31) + Ta().hashCode()) * 31) + ab().hashCode()) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (getLatitude() == null ? 0 : getLatitude().hashCode())) * 31) + (getLongitude() == null ? 0 : getLongitude().hashCode())) * 31) + Boolean.hashCode(getInsideMap())) * 31) + mn().hashCode()) * 31) + (Hh() == null ? 0 : Hh().hashCode())) * 31) + Boolean.hashCode(Nn())) * 31) + (ua() == null ? 0 : ua().hashCode())) * 31) + getFilters().hashCode()) * 31) + a4().hashCode()) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + Boolean.hashCode(On())) * 31) + Boolean.hashCode(Mn())) * 31) + Boolean.hashCode(Fn())) * 31) + Boolean.hashCode(sb())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Gn() != null ? Gn().hashCode() : 0);
    }

    /* JADX INFO: renamed from: hi, reason: from getter */
    public String getHotelSpotTypeValue() {
        return this.hotelSpotTypeValue;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public void j(long j10) {
        this.weight = j10;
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

    public void m0(W w10) {
        this.filters = w10;
    }

    @Override // M7.a, M7.c
    /* JADX INFO: renamed from: m5 */
    public boolean getInsideMap() {
        return getInsideMap();
    }

    @Override // M7.a
    public W<RealmString> mn() {
        return getImages();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public W getFilters() {
        return this.filters;
    }

    public void o(String str) {
        this.longitude = str;
    }

    /* JADX INFO: renamed from: o0, reason: from getter */
    public boolean getStandbyPass() {
        return this.standbyPass;
    }

    public void p(String str) {
        this.latitude = str;
    }

    public void p6(String str) {
        this.facilityLabelImageUrl = str;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: pl */
    public String getMapId() {
        return getId() + "HotelSpot";
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public boolean getSouvenirMedal() {
        return this.souvenirMedal;
    }

    public void r0(boolean z10) {
        this.souvenirMedal = z10;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    @Override // M7.a
    public boolean sb() {
        return getDummyFacility();
    }

    public void t(boolean z10) {
        this.insideMap = z10;
    }

    @Override // M7.a
    public String th() {
        return getNameKana();
    }

    public String toString() {
        return "HotelSpot(id=" + getId() + ", name=" + getName() + ", nameKana=" + th() + ", weight=" + U9() + ", parkTypeValue=" + Kn() + ", area=" + an() + ", announcements=" + Xg() + ", sponsor=" + Cd() + ", overview=" + Vb() + ", tags=" + Ta() + ", accessibilities=" + ab() + ", locationCode=" + Jn() + ", latitude=" + getLatitude() + ", longitude=" + getLongitude() + ", insideMap=" + getInsideMap() + ", images=" + mn() + ", thumbnail=" + Hh() + ", souvenirMedal=" + Nn() + ", note=" + ua() + ", filters=" + getFilters() + ", facilityCode=" + a4() + ", photoMapFlg=" + Ln() + ", standbyPass=" + On() + ", premierAccess=" + Mn() + ", entryRequest=" + Fn() + ", dummyFacility=" + sb() + ", hotelSpotTypeValue=" + In() + ", facilityLabelImageUrl=" + Gn() + ")";
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public String getLocationCode() {
        return this.locationCode;
    }

    @Override // M7.a
    public String ua() {
        return getNote();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public int getIconRes() {
        return this.iconRes;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: wd */
    public int getSelectedIconRes() {
        return getSelectedIconRes();
    }

    public void x(int i10) {
        this.selectedIconRes = i10;
    }

    /* JADX INFO: renamed from: x0, reason: from getter */
    public boolean getDummyFacility() {
        return this.dummyFacility;
    }

    public void y(int i10) {
        this.iconRes = i10;
    }

    public void y0(boolean z10) {
        this.dummyFacility = z10;
    }

    public void z(String str) {
        this.mapId = str;
    }

    public void z0(W w10) {
        this.tags = w10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ HotelSpot(long j10, String str, String str2, long j11, String str3, Area area, W w10, String str4, String str5, W w11, W w12, String str6, String str7, String str8, boolean z10, W w13, String str9, boolean z11, String str10, W w14, String str11, Boolean bool, boolean z12, boolean z13, boolean z14, boolean z15, String str12, String str13, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) == 0 ? j11 : 0L, (i10 & 16) != 0 ? "TDL" : str3, (i10 & 32) != 0 ? null : area, (i10 & 64) != 0 ? new W() : w10, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : str5, (i10 & 512) != 0 ? new W() : w11, (i10 & 1024) != 0 ? new W() : w12, (i10 & 2048) != 0 ? null : str6, (i10 & 4096) != 0 ? null : str7, (i10 & 8192) != 0 ? null : str8, (i10 & 16384) != 0 ? false : z10, (i10 & 32768) != 0 ? new W() : w13, (i10 & 65536) != 0 ? null : str9, (i10 & 131072) != 0 ? false : z11, (i10 & 262144) != 0 ? null : str10, (i10 & 524288) != 0 ? new W() : w14, (i10 & 1048576) == 0 ? str11 : "", (i10 & 2097152) != 0 ? null : bool, (i10 & 4194304) != 0 ? false : z12, (i10 & 8388608) != 0 ? false : z13, (i10 & 16777216) != 0 ? false : z14, (i10 & 33554432) == 0 ? z15 : false, (i10 & 67108864) != 0 ? null : str12, (i10 & 134217728) != 0 ? null : str13);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotelSpot(long j10, String name, String nameKana, long j11, String parkTypeValue, Area area, W<Announcement> announcements, String str, String str2, W<Tag> tags, W<Accessibility> accessibilities, String str3, String str4, String str5, boolean z10, W<RealmString> images, String str6, boolean z11, String str7, W<RealmString> filters, String facilityCode, Boolean bool, boolean z12, boolean z13, boolean z14, boolean z15, String str8, String str9) {
        C4448t.f(name, "name");
        C4448t.f(nameKana, "nameKana");
        C4448t.f(parkTypeValue, "parkTypeValue");
        C4448t.f(announcements, "announcements");
        C4448t.f(tags, "tags");
        C4448t.f(accessibilities, "accessibilities");
        C4448t.f(images, "images");
        C4448t.f(filters, "filters");
        C4448t.f(facilityCode, "facilityCode");
        if (this instanceof o) {
            ((o) this).jj();
        }
        d(j10);
        b(name);
        R(nameKana);
        j(j11);
        l(parkTypeValue);
        P(area);
        D0(announcements);
        X(str);
        J0(str2);
        z0(tags);
        L0(accessibilities);
        M0(str3);
        p(str4);
        o(str5);
        t(z10);
        U(images);
        S(str6);
        r0(z11);
        e0(str7);
        m0(filters);
        g(facilityCode);
        T0(bool);
        S0(z12);
        I0(z13);
        b0(z14);
        y0(z15);
        U7(str8);
        p6(str9);
        z("");
        h("");
    }
}
