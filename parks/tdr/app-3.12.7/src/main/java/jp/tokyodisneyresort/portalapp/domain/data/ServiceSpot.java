package jp.tokyodisneyresort.portalapp.domain.data;

import L7.H;
import L7.N;
import L7.u0;
import M7.c;
import io.realm.AbstractC3465c0;
import io.realm.R3;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: ServiceSpot.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0003\b\u008a\u0001\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bÿ\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\b\b\u0002\u0010!\u001a\u00020\u0006\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010#\u001a\u00020\u0019\u0012\b\b\u0002\u0010$\u001a\u00020\u0019\u0012\b\b\u0002\u0010%\u001a\u00020\u0019\u0012\b\b\u0002\u0010&\u001a\u00020\u0019\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010)\u001a\u00020\u0019\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\b\b\u0002\u0010.\u001a\u00020\u0006¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00104\u001a\u000203HÖ\u0001¢\u0006\u0004\b4\u00105J\u001a\u00108\u001a\u00020\u00192\b\u00107\u001a\u0004\u0018\u000106HÖ\u0003¢\u0006\u0004\b8\u00109R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u00102\"\u0004\bC\u0010DR\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bE\u0010A\u001a\u0004\bF\u00102\"\u0004\bG\u0010DR\"\u0010\t\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010;\u001a\u0004\bI\u0010=\"\u0004\bJ\u0010?R\"\u0010\n\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u0010A\u001a\u0004\bL\u00102\"\u0004\bM\u0010DR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bZ\u0010A\u001a\u0004\b[\u00102\"\u0004\b\\\u0010DR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u0010A\u001a\u0004\b^\u00102\"\u0004\b_\u0010DR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u0010U\u001a\u0004\ba\u0010W\"\u0004\bb\u0010YR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bc\u0010U\u001a\u0004\bd\u0010W\"\u0004\be\u0010YR$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010A\u001a\u0004\bg\u00102\"\u0004\bh\u0010DR$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bi\u0010A\u001a\u0004\bj\u00102\"\u0004\bk\u0010DR$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bl\u0010A\u001a\u0004\bm\u00102\"\u0004\bn\u0010DR\"\u0010\u001a\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010U\u001a\u0004\bv\u0010W\"\u0004\bw\u0010YR$\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bx\u0010A\u001a\u0004\by\u00102\"\u0004\bz\u0010DR\"\u0010\u001e\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b{\u0010p\u001a\u0004\b|\u0010r\"\u0004\b}\u0010tR%\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0013\n\u0004\b~\u0010A\u001a\u0004\b\u007f\u00102\"\u0005\b\u0080\u0001\u0010DR+\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010U\u001a\u0005\b\u0082\u0001\u0010W\"\u0005\b\u0083\u0001\u0010YR%\u0010!\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010A\u001a\u0005\b\u0085\u0001\u00102\"\u0005\b\u0086\u0001\u0010DR*\u0010\"\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R%\u0010#\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010p\u001a\u0005\b\u008e\u0001\u0010r\"\u0005\b\u008f\u0001\u0010tR%\u0010$\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010p\u001a\u0005\b\u0091\u0001\u0010r\"\u0005\b\u0092\u0001\u0010tR%\u0010%\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010p\u001a\u0005\b\u0094\u0001\u0010r\"\u0005\b\u0095\u0001\u0010tR%\u0010&\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010p\u001a\u0005\b\u0097\u0001\u0010r\"\u0005\b\u0098\u0001\u0010tR'\u0010'\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010A\u001a\u0005\b\u009a\u0001\u00102\"\u0005\b\u009b\u0001\u0010DR'\u0010(\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010A\u001a\u0005\b\u009d\u0001\u00102\"\u0005\b\u009e\u0001\u0010DR%\u0010)\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010p\u001a\u0005\b \u0001\u0010r\"\u0005\b¡\u0001\u0010tR*\u0010+\u001a\u0004\u0018\u00010*8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R*\u0010-\u001a\u0004\u0018\u00010,8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R%\u0010.\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b®\u0001\u0010A\u001a\u0005\b¯\u0001\u00102\"\u0005\b°\u0001\u0010DR&\u0010´\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010A\u001a\u0005\b²\u0001\u00102\"\u0005\b³\u0001\u0010DR(\u0010º\u0001\u001a\u0002038V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0005\b·\u0001\u00105\"\u0006\b¸\u0001\u0010¹\u0001R(\u0010½\u0001\u001a\u0002038V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b¶\u0001\u0010¶\u0001\u001a\u0005\b»\u0001\u00105\"\u0006\b¼\u0001\u0010¹\u0001R%\u0010À\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0014\n\u0004\b;\u0010A\u001a\u0005\b¾\u0001\u00102\"\u0005\b¿\u0001\u0010DR0\u0010Ç\u0001\u001a\u0005\u0018\u00010Á\u00012\n\u0010Â\u0001\u001a\u0005\u0018\u00010Á\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R,\u0010Í\u0001\u001a\u00030È\u00012\b\u0010Â\u0001\u001a\u00030È\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001¨\u0006Î\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "Lio/realm/c0;", "LM7/a;", "LM7/c;", "", "id", "", "name", "nameKana", "weight", "parkTypeValue", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Announcement;", "announcements", "sponsor", "overview", "Ljp/tokyodisneyresort/portalapp/domain/data/Tag;", "tags", "Ljp/tokyodisneyresort/portalapp/domain/data/Accessibility;", "accessibilities", "locationCode", "latitude", "longitude", "", "insideMap", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "images", "thumbnail", "souvenirMedal", "note", "filters", "facilityCode", "photoMapFlg", "standbyPass", "premierAccess", "entryRequest", "dummyFacility", "onlineReservationTypeValue", "facilityCodeForReservation", "reservation", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpotType;", "serviceSpotType", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "parkOutArea", "analyticsName", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLio/realm/W;Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/Boolean;ZZZZLjava/lang/String;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/ServiceSpotType;Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "th", "setNameKana", "d", "U9", "setWeight", "e", "Mn", "setParkTypeValue", "f", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "g", "Lio/realm/W;", "Xg", "()Lio/realm/W;", "setAnnouncements", "(Lio/realm/W;)V", "h", "Cd", "setSponsor", "i", "Vb", "setOverview", "j", "Ta", "setTags", "k", "ab", "setAccessibilities", "l", "In", "setLocationCode", "m", "getLatitude", "setLatitude", "n", "getLongitude", "setLongitude", "o", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "p", "mn", "setImages", "q", "Hh", "setThumbnail", "r", "Rn", "setSouvenirMedal", "s", "ua", "setNote", "t", "getFilters", "setFilters", "u", "a4", "setFacilityCode", "v", "Ljava/lang/Boolean;", "Nn", "()Ljava/lang/Boolean;", "setPhotoMapFlg", "(Ljava/lang/Boolean;)V", "w", "Sn", "setStandbyPass", "x", "On", "setPremierAccess", "y", "Gn", "setEntryRequest", "z", "sb", "setDummyFacility", "A", "Kn", "setOnlineReservationTypeValue", "B", "Hn", "setFacilityCodeForReservation", "C", "Pn", "setReservation", "D", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpotType;", "Qn", "()Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpotType;", "setServiceSpotType", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpotType;)V", "E", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "Ln", "()Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "setParkOutArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;)V", "F", "Fn", "setAnalyticsName", "G", "pl", "setMapId", "mapId", "H", "I", "Ce", "setIconRes", "(I)V", "iconRes", "wd", "setSelectedIconRes", "selectedIconRes", "getTitle", "setTitle", "title", "LL7/H;", "value", "Jn", "()LL7/H;", "setOnlineReservation", "(LL7/H;)V", "onlineReservation", "LL7/N;", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ServiceSpot extends AbstractC3465c0 implements M7.a, c, R3 {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("onlineReservation")
    private String onlineReservationTypeValue;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("facilityCodeForReservation")
    private String facilityCodeForReservation;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("reservation")
    private boolean reservation;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("serviceSpotType")
    private ServiceSpotType serviceSpotType;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("parkOutArea")
    private ParkOutArea parkOutArea;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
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

    /* JADX INFO: compiled from: ServiceSpot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39677a;

        static {
            int[] iArr = new int[u0.values().length];
            try {
                iArr[u0.RESTROOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u0.HAND_WASHING_AREA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[u0.GUEST_RELATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[u0.BABY_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[u0.MAILBOX.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[u0.COIN_LOCKER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[u0.FIRST_AID.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[u0.PET_CLUB.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[u0.DRINK_VENDING_MACHINE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[u0.STROLLER_AND_WHEELCHAIR_RENTAL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[u0.LOST_CHILDREN_CENTER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[u0.BANKING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[u0.HOME_DELIVERY_CENTER.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[u0.AED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[u0.ENTRANCE_AND_TICKET_BOOTH.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[u0.SMOKING_AREA.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[u0.GROUP_SALES_WINDOW.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[u0.PHOTO_SPOT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[u0.PHOTO_POINT_OF_DUFFY.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[u0.PARKING_LOT.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[u0.GROUP_PHOTO_SPOT.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[u0.VIDEO_SPOT.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[u0.PICNIC_AREA.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[u0.PUBLIC_PHONE.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[u0.INFORMATION.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[u0.INFORMATION_BOARD.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[u0.EAST_GATE_RECEPTION.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[u0.ENTRY_REQUEST_VENUE.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[u0.BUS_TERMINAL.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[u0.HAPPIEST_MICKEY_SPOT.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[u0.BABY_CARE_ROOM.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[u0.NURSING_ROOM.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[u0.DRESSING_ROOM.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[u0.WI_FI.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[u0.MOBILE_BATTERY_RENTAL_SERVICE.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            f39677a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ServiceSpot() {
        this(0L, null, null, 0L, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, false, false, false, false, null, null, false, null, null, null, -1, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void B2(String str) {
        this.onlineReservationTypeValue = str;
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
        ServiceSpotType serviceSpotTypeQn = Qn();
        u0 u0VarGn = serviceSpotTypeQn != null ? serviceSpotTypeQn.Gn() : null;
        switch (u0VarGn == null ? -1 : a.f39677a[u0VarGn.ordinal()]) {
            case 1:
                return R$drawable.icon_restroom_01;
            case 2:
                return R$drawable.icon_hand_washing_01;
            case 3:
                return R$drawable.icon_guest_relation_01;
            case 4:
                return R$drawable.icon_baby_center_01;
            case 5:
                return R$drawable.icon_mailbox_01;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return R$drawable.icon_coin_lockers_01;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return R$drawable.icon_first_aid_room_01;
            case e.BYTES_FIELD_NUMBER /* 8 */:
                return R$drawable.icon_pet_club_01;
            case 9:
                return R$drawable.icon_automat_01;
            case 10:
                return R$drawable.icon_baby_car_01;
            case 11:
                return R$drawable.icon_lost_child_center_01;
            case 12:
                return R$drawable.icon_card_banking_01;
            case 13:
                return R$drawable.icon_delivery_center_01;
            case 14:
                return R$drawable.icon_aed_01;
            case 15:
                return R$drawable.icon_ticket_booth_01;
            case 16:
                return R$drawable.icon_smoking_area_01;
            case 17:
                return R$drawable.icon_group_receptionist_01;
            case 18:
                return R$drawable.icon_photo_spot_01;
            case 19:
                return R$drawable.icon_duffy_photo_point_01;
            case 20:
                return R$drawable.icon_guest_parking_01;
            case 21:
                return R$drawable.icon_photo_garden_01;
            case 22:
                return R$drawable.icon_video_spot_01;
            case 23:
                return R$drawable.icon_picnic_area_01;
            case 24:
                return R$drawable.icon_public_phone_01;
            case 25:
                return R$drawable.icon_info_01;
            case 26:
                return R$drawable.icon_info_board_01;
            case 27:
                return R$drawable.icon_east_gate_reception_01;
            case 28:
                return R$drawable.icon_48_er_nativeblue;
            case 29:
                return R$drawable.icon_bus_01;
            case 30:
                return R$drawable.icon_happiest_01;
            case 31:
                return R$drawable.icon_baby_care_room_01;
            case 32:
                return R$drawable.icon_breast_feeding_room_01;
            case 33:
                return R$drawable.icon_hanger_01;
            case 34:
                return R$drawable.icon_wifi_01;
            case 35:
                return R$drawable.ic_icons_48_battery_nativeblue;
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

    public String Fn() {
        return getAnalyticsName();
    }

    public boolean Gn() {
        return getEntryRequest();
    }

    /* JADX INFO: renamed from: H0, reason: from getter */
    public String getOverview() {
        return this.overview;
    }

    @Override // M7.a
    public String Hh() {
        return getThumbnail();
    }

    public String Hn() {
        return getFacilityCodeForReservation();
    }

    public void I0(boolean z10) {
        this.premierAccess = z10;
    }

    public String In() {
        return getLocationCode();
    }

    public void J0(String str) {
        this.overview = str;
    }

    public void J2(String str) {
        this.facilityCodeForReservation = str;
    }

    public H Jn() {
        for (H h10 : H.values()) {
            if (C4448t.a(h10.getValue(), Kn())) {
                return h10;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[RETURN] */
    @Override // M7.a, M7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        for (N n10 : N.values()) {
            if (C4448t.a(n10.getValue(), Mn())) {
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
        return getOnlineReservationTypeValue();
    }

    public void L0(W w10) {
        this.accessibilities = w10;
    }

    public ParkOutArea Ln() {
        return getParkOutArea();
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public Area getArea() {
        return this.area;
    }

    public void M0(String str) {
        this.locationCode = str;
    }

    public String Mn() {
        return getParkTypeValue();
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public W getAccessibilities() {
        return this.accessibilities;
    }

    public void N2(boolean z10) {
        this.reservation = z10;
    }

    public Boolean Nn() {
        return getPhotoMapFlg();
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
        return getPremierAccess();
    }

    public void P(Area area) {
        this.area = area;
    }

    public boolean Pn() {
        return getReservation();
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public String getNameKana() {
        return this.nameKana;
    }

    public ServiceSpotType Qn() {
        return getServiceSpotType();
    }

    public void R(String str) {
        this.nameKana = str;
    }

    /* JADX INFO: renamed from: R0, reason: from getter */
    public W getAnnouncements() {
        return this.announcements;
    }

    public boolean Rn() {
        return getSouvenirMedal();
    }

    public void S(String str) {
        this.thumbnail = str;
    }

    public void S0(boolean z10) {
        this.standbyPass = z10;
    }

    public boolean Sn() {
        return getStandbyPass();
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

    /* JADX INFO: renamed from: Te, reason: from getter */
    public ServiceSpotType getServiceSpotType() {
        return this.serviceSpotType;
    }

    public void U(W w10) {
        this.images = w10;
    }

    @Override // M7.a
    public long U9() {
        return getWeight();
    }

    @Override // M7.a
    public String Vb() {
        return getOverview();
    }

    public void Vf(ServiceSpotType serviceSpotType) {
        this.serviceSpotType = serviceSpotType;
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
        if (!(other instanceof ServiceSpot)) {
            return false;
        }
        ServiceSpot serviceSpot = (ServiceSpot) other;
        return getId() == serviceSpot.getId() && C4448t.a(getName(), serviceSpot.getName()) && C4448t.a(th(), serviceSpot.th()) && U9() == serviceSpot.U9() && C4448t.a(Mn(), serviceSpot.Mn()) && C4448t.a(an(), serviceSpot.an()) && C4448t.a(Xg(), serviceSpot.Xg()) && C4448t.a(Cd(), serviceSpot.Cd()) && C4448t.a(Vb(), serviceSpot.Vb()) && C4448t.a(Ta(), serviceSpot.Ta()) && C4448t.a(ab(), serviceSpot.ab()) && C4448t.a(In(), serviceSpot.In()) && C4448t.a(getLatitude(), serviceSpot.getLatitude()) && C4448t.a(getLongitude(), serviceSpot.getLongitude()) && getInsideMap() == serviceSpot.getInsideMap() && C4448t.a(mn(), serviceSpot.mn()) && C4448t.a(Hh(), serviceSpot.Hh()) && Rn() == serviceSpot.Rn() && C4448t.a(ua(), serviceSpot.ua()) && C4448t.a(getFilters(), serviceSpot.getFilters()) && C4448t.a(a4(), serviceSpot.a4()) && C4448t.a(Nn(), serviceSpot.Nn()) && Sn() == serviceSpot.Sn() && On() == serviceSpot.On() && Gn() == serviceSpot.Gn() && sb() == serviceSpot.sb() && C4448t.a(Kn(), serviceSpot.Kn()) && C4448t.a(Hn(), serviceSpot.Hn()) && Pn() == serviceSpot.Pn() && C4448t.a(Qn(), serviceSpot.Qn()) && C4448t.a(Ln(), serviceSpot.Ln()) && C4448t.a(Fn(), serviceSpot.Fn());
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
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + th().hashCode()) * 31) + Long.hashCode(U9())) * 31) + Mn().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + Xg().hashCode()) * 31) + (Cd() == null ? 0 : Cd().hashCode())) * 31) + (Vb() == null ? 0 : Vb().hashCode())) * 31) + Ta().hashCode()) * 31) + ab().hashCode()) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (getLatitude() == null ? 0 : getLatitude().hashCode())) * 31) + (getLongitude() == null ? 0 : getLongitude().hashCode())) * 31) + Boolean.hashCode(getInsideMap())) * 31) + mn().hashCode()) * 31) + (Hh() == null ? 0 : Hh().hashCode())) * 31) + Boolean.hashCode(Rn())) * 31) + (ua() == null ? 0 : ua().hashCode())) * 31) + getFilters().hashCode()) * 31) + a4().hashCode()) * 31) + (Nn() == null ? 0 : Nn().hashCode())) * 31) + Boolean.hashCode(Sn())) * 31) + Boolean.hashCode(On())) * 31) + Boolean.hashCode(Gn())) * 31) + Boolean.hashCode(sb())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + Boolean.hashCode(Pn())) * 31) + (Qn() == null ? 0 : Qn().hashCode())) * 31) + (Ln() != null ? Ln().hashCode() : 0)) * 31) + Fn().hashCode();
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

    /* JADX INFO: renamed from: n2, reason: from getter */
    public boolean getReservation() {
        return this.reservation;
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

    @Override // M7.c
    /* JADX INFO: renamed from: pl */
    public String getMapId() {
        return getId() + "ServiceSpot";
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public boolean getSouvenirMedal() {
        return this.souvenirMedal;
    }

    public void q3(ParkOutArea parkOutArea) {
        this.parkOutArea = parkOutArea;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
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
        return "ServiceSpot(id=" + getId() + ", name=" + getName() + ", nameKana=" + th() + ", weight=" + U9() + ", parkTypeValue=" + Mn() + ", area=" + an() + ", announcements=" + Xg() + ", sponsor=" + Cd() + ", overview=" + Vb() + ", tags=" + Ta() + ", accessibilities=" + ab() + ", locationCode=" + In() + ", latitude=" + getLatitude() + ", longitude=" + getLongitude() + ", insideMap=" + getInsideMap() + ", images=" + mn() + ", thumbnail=" + Hh() + ", souvenirMedal=" + Rn() + ", note=" + ua() + ", filters=" + getFilters() + ", facilityCode=" + a4() + ", photoMapFlg=" + Nn() + ", standbyPass=" + Sn() + ", premierAccess=" + On() + ", entryRequest=" + Gn() + ", dummyFacility=" + sb() + ", onlineReservationTypeValue=" + Kn() + ", facilityCodeForReservation=" + Hn() + ", reservation=" + Pn() + ", serviceSpotType=" + Qn() + ", parkOutArea=" + Ln() + ", analyticsName=" + Fn() + ")";
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public String getLocationCode() {
        return this.locationCode;
    }

    /* JADX INFO: renamed from: u2, reason: from getter */
    public String getOnlineReservationTypeValue() {
        return this.onlineReservationTypeValue;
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
        ServiceSpotType serviceSpotTypeQn = Qn();
        u0 u0VarGn = serviceSpotTypeQn != null ? serviceSpotTypeQn.Gn() : null;
        switch (u0VarGn == null ? -1 : a.f39677a[u0VarGn.ordinal()]) {
            case 1:
                return R$drawable.icon_restroom_02;
            case 2:
                return R$drawable.icon_hand_washing_02;
            case 3:
                return R$drawable.icon_guest_relation_02;
            case 4:
                return R$drawable.icon_baby_center_02;
            case 5:
                return R$drawable.icon_mailbox_02;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return R$drawable.icon_coin_lockers_02;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return R$drawable.icon_first_aid_room_02;
            case e.BYTES_FIELD_NUMBER /* 8 */:
                return R$drawable.icon_pet_club_02;
            case 9:
                return R$drawable.icon_automat_02;
            case 10:
                return R$drawable.icon_baby_car_02;
            case 11:
                return R$drawable.icon_lost_child_center_02;
            case 12:
                return R$drawable.icon_card_banking_02;
            case 13:
                return R$drawable.icon_delivery_center_02;
            case 14:
                return R$drawable.icon_aed_02;
            case 15:
                return R$drawable.icon_ticket_booth_02;
            case 16:
                return R$drawable.icon_smoking_area_02;
            case 17:
                return R$drawable.icon_group_receptionist_02;
            case 18:
                return R$drawable.icon_photo_spot_02;
            case 19:
                return R$drawable.icon_duffy_photo_point_02;
            case 20:
                return R$drawable.icon_guest_parking_02;
            case 21:
                return R$drawable.icon_photo_garden_02;
            case 22:
                return R$drawable.icon_video_spot_02;
            case 23:
                return R$drawable.icon_picnic_area_02;
            case 24:
                return R$drawable.icon_public_phone_02;
            case 25:
                return R$drawable.icon_info_02;
            case 26:
                return R$drawable.icon_info_board_02;
            case 27:
                return R$drawable.icon_east_gate_reception_02;
            case 28:
                return R$drawable.icon_48_er_white;
            case 29:
                return R$drawable.icon_bus_02;
            case 30:
                return R$drawable.icon_happiest_02;
            case 31:
                return R$drawable.icon_baby_care_room_02;
            case 32:
                return R$drawable.icon_breast_feeding_room_02;
            case 33:
                return R$drawable.icon_hanger_02;
            case 34:
                return R$drawable.icon_wifi_02;
            case 35:
                return R$drawable.ic_icons_48_battery_white;
            default:
                return 0;
        }
    }

    public void x(int i10) {
        this.selectedIconRes = i10;
    }

    /* JADX INFO: renamed from: x0, reason: from getter */
    public boolean getDummyFacility() {
        return this.dummyFacility;
    }

    /* JADX INFO: renamed from: x3, reason: from getter */
    public ParkOutArea getParkOutArea() {
        return this.parkOutArea;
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

    /* JADX INFO: renamed from: z2, reason: from getter */
    public String getFacilityCodeForReservation() {
        return this.facilityCodeForReservation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ServiceSpot(long j10, String str, String str2, long j11, String str3, Area area, W w10, String str4, String str5, W w11, W w12, String str6, String str7, String str8, boolean z10, W w13, String str9, boolean z11, String str10, W w14, String str11, Boolean bool, boolean z12, boolean z13, boolean z14, boolean z15, String str12, String str13, boolean z16, ServiceSpotType serviceSpotType, ParkOutArea parkOutArea, String str14, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) == 0 ? j11 : 0L, (i10 & 16) != 0 ? "TDL" : str3, (i10 & 32) != 0 ? null : area, (i10 & 64) != 0 ? new W() : w10, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : str5, (i10 & 512) != 0 ? new W() : w11, (i10 & 1024) != 0 ? new W() : w12, (i10 & 2048) != 0 ? null : str6, (i10 & 4096) != 0 ? null : str7, (i10 & 8192) != 0 ? null : str8, (i10 & 16384) != 0 ? false : z10, (i10 & 32768) != 0 ? new W() : w13, (i10 & 65536) != 0 ? null : str9, (i10 & 131072) != 0 ? false : z11, (i10 & 262144) != 0 ? null : str10, (i10 & 524288) != 0 ? new W() : w14, (i10 & 1048576) != 0 ? "" : str11, (i10 & 2097152) != 0 ? null : bool, (i10 & 4194304) != 0 ? false : z12, (i10 & 8388608) != 0 ? false : z13, (i10 & 16777216) != 0 ? false : z14, (i10 & 33554432) != 0 ? false : z15, (i10 & 67108864) != 0 ? null : str12, (i10 & 134217728) != 0 ? null : str13, (i10 & 268435456) == 0 ? z16 : false, (i10 & 536870912) != 0 ? null : serviceSpotType, (i10 & 1073741824) != 0 ? null : parkOutArea, (i10 & Integer.MIN_VALUE) != 0 ? "" : str14);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ServiceSpot(long j10, String name, String nameKana, long j11, String parkTypeValue, Area area, W<Announcement> announcements, String str, String str2, W<Tag> tags, W<Accessibility> accessibilities, String str3, String str4, String str5, boolean z10, W<RealmString> images, String str6, boolean z11, String str7, W<RealmString> filters, String facilityCode, Boolean bool, boolean z12, boolean z13, boolean z14, boolean z15, String str8, String str9, boolean z16, ServiceSpotType serviceSpotType, ParkOutArea parkOutArea, String analyticsName) {
        C4448t.f(name, "name");
        C4448t.f(nameKana, "nameKana");
        C4448t.f(parkTypeValue, "parkTypeValue");
        C4448t.f(announcements, "announcements");
        C4448t.f(tags, "tags");
        C4448t.f(accessibilities, "accessibilities");
        C4448t.f(images, "images");
        C4448t.f(filters, "filters");
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(analyticsName, "analyticsName");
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
        B2(str8);
        J2(str9);
        N2(z16);
        Vf(serviceSpotType);
        q3(parkOutArea);
        q(analyticsName);
        z("");
        h("");
    }
}
