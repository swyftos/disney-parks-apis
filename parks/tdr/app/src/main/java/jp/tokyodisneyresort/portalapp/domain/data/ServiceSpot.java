package jp.tokyodisneyresort.portalapp.domain.data;

import O7.H;
import O7.N;
import O7.u0;
import P7.c;
import io.realm.AbstractC1490c0;
import io.realm.N3;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: ServiceSpot.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0003\b\u0089\u0001\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bÿ\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\b\b\u0002\u0010!\u001a\u00020\u0006\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010#\u001a\u00020\u0019\u0012\b\b\u0002\u0010$\u001a\u00020\u0019\u0012\b\b\u0002\u0010%\u001a\u00020\u0019\u0012\b\b\u0002\u0010&\u001a\u00020\u0019\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010)\u001a\u00020\u0019\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\b\b\u0002\u0010.\u001a\u00020\u0006¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00104\u001a\u000203HÖ\u0001¢\u0006\u0004\b4\u00105J\u001a\u00108\u001a\u00020\u00192\b\u00107\u001a\u0004\u0018\u000106HÖ\u0003¢\u0006\u0004\b8\u00109R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u00102\"\u0004\bC\u0010DR\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bE\u0010A\u001a\u0004\bF\u00102\"\u0004\bG\u0010DR\"\u0010\t\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010;\u001a\u0004\bI\u0010=\"\u0004\bJ\u0010?R\"\u0010\n\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u0010A\u001a\u0004\bL\u00102\"\u0004\bM\u0010DR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bZ\u0010A\u001a\u0004\b[\u00102\"\u0004\b\\\u0010DR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u0010A\u001a\u0004\b^\u00102\"\u0004\b_\u0010DR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u0010U\u001a\u0004\ba\u0010W\"\u0004\bb\u0010YR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bc\u0010U\u001a\u0004\bd\u0010W\"\u0004\be\u0010YR$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010A\u001a\u0004\bg\u00102\"\u0004\bh\u0010DR$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bi\u0010A\u001a\u0004\bj\u00102\"\u0004\bk\u0010DR$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bl\u0010A\u001a\u0004\bm\u00102\"\u0004\bn\u0010DR\"\u0010\u001a\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010U\u001a\u0004\bv\u0010W\"\u0004\bw\u0010YR$\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bx\u0010A\u001a\u0004\by\u00102\"\u0004\bz\u0010DR\"\u0010\u001e\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b{\u0010p\u001a\u0004\b|\u0010r\"\u0004\b}\u0010tR%\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0013\n\u0004\b~\u0010A\u001a\u0004\b\u007f\u00102\"\u0005\b\u0080\u0001\u0010DR+\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010U\u001a\u0005\b\u0082\u0001\u0010W\"\u0005\b\u0083\u0001\u0010YR%\u0010!\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010A\u001a\u0005\b\u0085\u0001\u00102\"\u0005\b\u0086\u0001\u0010DR*\u0010\"\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R%\u0010#\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010p\u001a\u0005\b\u008e\u0001\u0010r\"\u0005\b\u008f\u0001\u0010tR%\u0010$\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010p\u001a\u0005\b\u0091\u0001\u0010r\"\u0005\b\u0092\u0001\u0010tR%\u0010%\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010p\u001a\u0005\b\u0094\u0001\u0010r\"\u0005\b\u0095\u0001\u0010tR%\u0010&\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010p\u001a\u0005\b\u0097\u0001\u0010r\"\u0005\b\u0098\u0001\u0010tR'\u0010'\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010A\u001a\u0005\b\u009a\u0001\u00102\"\u0005\b\u009b\u0001\u0010DR'\u0010(\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010A\u001a\u0005\b\u009d\u0001\u00102\"\u0005\b\u009e\u0001\u0010DR%\u0010)\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010p\u001a\u0005\b \u0001\u0010r\"\u0005\b¡\u0001\u0010tR*\u0010+\u001a\u0004\u0018\u00010*8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R*\u0010-\u001a\u0004\u0018\u00010,8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R%\u0010.\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b®\u0001\u0010A\u001a\u0005\b¯\u0001\u00102\"\u0005\b°\u0001\u0010DR&\u0010´\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010A\u001a\u0005\b²\u0001\u00102\"\u0005\b³\u0001\u0010DR(\u0010º\u0001\u001a\u0002038V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0005\b·\u0001\u00105\"\u0006\b¸\u0001\u0010¹\u0001R'\u0010¼\u0001\u001a\u0002038V@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b¶\u0001\u0010¶\u0001\u001a\u0004\b\u0005\u00105\"\u0006\b»\u0001\u0010¹\u0001R%\u0010¿\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0014\n\u0004\b;\u0010A\u001a\u0005\b½\u0001\u00102\"\u0005\b¾\u0001\u0010DR0\u0010Æ\u0001\u001a\u0005\u0018\u00010À\u00012\n\u0010Á\u0001\u001a\u0005\u0018\u00010À\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R,\u0010Ì\u0001\u001a\u00030Ç\u00012\b\u0010Á\u0001\u001a\u00030Ç\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001¨\u0006Í\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "Lio/realm/c0;", "LP7/a;", "LP7/c;", "", "id", "", "name", "nameKana", "weight", "parkTypeValue", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Announcement;", "announcements", "sponsor", "overview", "Ljp/tokyodisneyresort/portalapp/domain/data/Tag;", "tags", "Ljp/tokyodisneyresort/portalapp/domain/data/Accessibility;", "accessibilities", "locationCode", "latitude", "longitude", "", "insideMap", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "images", "thumbnail", "souvenirMedal", "note", "filters", "facilityCode", "photoMapFlg", "standbyPass", "premierAccess", "entryRequest", "dummyFacility", "onlineReservationTypeValue", "facilityCodeForReservation", "reservation", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpotType;", "serviceSpotType", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "parkOutArea", "analyticsName", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLio/realm/W;Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/Boolean;ZZZZLjava/lang/String;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/ServiceSpotType;Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "Zg", "setNameKana", "d", "N9", "setWeight", "e", "gn", "setParkTypeValue", "f", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "wm", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "g", "Lio/realm/W;", "Eg", "()Lio/realm/W;", "setAnnouncements", "(Lio/realm/W;)V", "h", "od", "setSponsor", "i", "Kb", "setOverview", "j", "Ja", "setTags", "k", "Qa", "setAccessibilities", "l", "cn", "setLocationCode", "m", "getLatitude", "setLatitude", "n", "getLongitude", "setLongitude", "o", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "p", "Hm", "setImages", "q", "mh", "setThumbnail", "r", "ln", "setSouvenirMedal", "s", "na", "setNote", "t", "getFilters", "setFilters", "u", "a4", "setFacilityCode", "v", "Ljava/lang/Boolean;", "hn", "()Ljava/lang/Boolean;", "setPhotoMapFlg", "(Ljava/lang/Boolean;)V", "w", "mn", "setStandbyPass", "x", "in", "setPremierAccess", "y", "an", "setEntryRequest", "z", "ib", "setDummyFacility", "A", "en", "setOnlineReservationTypeValue", "B", "bn", "setFacilityCodeForReservation", "C", "jn", "setReservation", "D", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpotType;", "kn", "()Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpotType;", "setServiceSpotType", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpotType;)V", "E", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "setParkOutArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;)V", "F", "Zm", "setAnalyticsName", "G", "Ok", "setMapId", "mapId", "H", "I", "ne", "setIconRes", "(I)V", "iconRes", "setSelectedIconRes", "selectedIconRes", "getTitle", "setTitle", "title", "LO7/H;", "value", "dn", "()LO7/H;", "setOnlineReservation", "(LO7/H;)V", "onlineReservation", "LO7/N;", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ServiceSpot extends AbstractC1490c0 implements P7.a, c, N3 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @p050r6.c("onlineReservation")
    private String onlineReservationTypeValue;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @p050r6.c("facilityCodeForReservation")
    private String facilityCodeForReservation;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @p050r6.c("reservation")
    private boolean reservation;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @p050r6.c("serviceSpotType")
    private ServiceSpotType serviceSpotType;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @p050r6.c("parkOutArea")
    private ParkOutArea parkOutArea;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @p050r6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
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

    /* JADX INFO: compiled from: ServiceSpot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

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
            a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ServiceSpot() {
        this(0L, null, null, 0L, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, false, false, false, false, null, null, false, null, null, null, -1, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void B2(String str) {
        this.onlineReservationTypeValue = str;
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

    /* JADX INFO: renamed from: De, reason: from getter */
    public ServiceSpotType getServiceSpotType() {
        return this.serviceSpotType;
    }

    public void Ef(ServiceSpotType serviceSpotType) {
        this.serviceSpotType = serviceSpotType;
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

    public void J2(String str) {
        this.facilityCodeForReservation = str;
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
            if (t.a(n.getValue(), gn())) {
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

    public void N2(boolean z) {
        this.reservation = z;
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
        return getId() + "ServiceSpot";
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

    public String Zm() {
        return getAnalyticsName();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    @Override // P7.a
    public String a4() {
        return getFacilityCode();
    }

    public boolean an() {
        return getEntryRequest();
    }

    public void b(String str) {
        this.name = str;
    }

    public void b0(boolean z) {
        this.entryRequest = z;
    }

    public String bn() {
        return getFacilityCodeForReservation();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public String cn() {
        return getLocationCode();
    }

    public void d(long j) {
        this.id = j;
    }

    public H dn() {
        for (H h : H.values()) {
            if (t.a(h.getValue(), en())) {
                return h;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public void e0(String str) {
        this.note = str;
    }

    public String en() {
        return getOnlineReservationTypeValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceSpot)) {
            return false;
        }
        ServiceSpot serviceSpot = (ServiceSpot) other;
        return getId() == serviceSpot.getId() && t.a(getName(), serviceSpot.getName()) && t.a(Zg(), serviceSpot.Zg()) && N9() == serviceSpot.N9() && t.a(gn(), serviceSpot.gn()) && t.a(wm(), serviceSpot.wm()) && t.a(Eg(), serviceSpot.Eg()) && t.a(od(), serviceSpot.od()) && t.a(Kb(), serviceSpot.Kb()) && t.a(Ja(), serviceSpot.Ja()) && t.a(Qa(), serviceSpot.Qa()) && t.a(cn(), serviceSpot.cn()) && t.a(getLatitude(), serviceSpot.getLatitude()) && t.a(getLongitude(), serviceSpot.getLongitude()) && getInsideMap() == serviceSpot.getInsideMap() && t.a(Hm(), serviceSpot.Hm()) && t.a(mh(), serviceSpot.mh()) && ln() == serviceSpot.ln() && t.a(na(), serviceSpot.na()) && t.a(getFilters(), serviceSpot.getFilters()) && t.a(a4(), serviceSpot.a4()) && t.a(hn(), serviceSpot.hn()) && mn() == serviceSpot.mn() && in() == serviceSpot.in() && an() == serviceSpot.an() && ib() == serviceSpot.ib() && t.a(en(), serviceSpot.en()) && t.a(bn(), serviceSpot.bn()) && jn() == serviceSpot.jn() && t.a(kn(), serviceSpot.kn()) && t.a(fn(), serviceSpot.fn()) && t.a(Zm(), serviceSpot.Zm());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public boolean getPremierAccess() {
        return this.premierAccess;
    }

    public ParkOutArea fn() {
        return getParkOutArea();
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public String getNote() {
        return this.note;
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

    public String gn() {
        return getParkTypeValue();
    }

    public void h(long j) {
        this.weight = j;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + Zg().hashCode()) * 31) + Long.hashCode(N9())) * 31) + gn().hashCode()) * 31) + (wm() == null ? 0 : wm().hashCode())) * 31) + Eg().hashCode()) * 31) + (od() == null ? 0 : od().hashCode())) * 31) + (Kb() == null ? 0 : Kb().hashCode())) * 31) + Ja().hashCode()) * 31) + Qa().hashCode()) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (getLatitude() == null ? 0 : getLatitude().hashCode())) * 31) + (getLongitude() == null ? 0 : getLongitude().hashCode())) * 31) + Boolean.hashCode(getInsideMap())) * 31) + Hm().hashCode()) * 31) + (mh() == null ? 0 : mh().hashCode())) * 31) + Boolean.hashCode(ln())) * 31) + (na() == null ? 0 : na().hashCode())) * 31) + getFilters().hashCode()) * 31) + a4().hashCode()) * 31) + (hn() == null ? 0 : hn().hashCode())) * 31) + Boolean.hashCode(mn())) * 31) + Boolean.hashCode(in())) * 31) + Boolean.hashCode(an())) * 31) + Boolean.hashCode(ib())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + Boolean.hashCode(jn())) * 31) + (kn() == null ? 0 : kn().hashCode())) * 31) + (fn() != null ? fn().hashCode() : 0)) * 31) + Zm().hashCode();
    }

    public Boolean hn() {
        return getPhotoMapFlg();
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
        ServiceSpotType serviceSpotTypeKn = kn();
        u0 u0VarAn = serviceSpotTypeKn != null ? serviceSpotTypeKn.an() : null;
        switch (u0VarAn == null ? -1 : a.a[u0VarAn.ordinal()]) {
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
            case 6:
                return R$drawable.icon_coin_lockers_02;
            case 7:
                return R$drawable.icon_first_aid_room_02;
            case 8:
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

    public boolean in() {
        return getPremierAccess();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public boolean jn() {
        return getReservation();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public ServiceSpotType kn() {
        return getServiceSpotType();
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    public boolean ln() {
        return getSouvenirMedal();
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

    public boolean mn() {
        return getStandbyPass();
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

    @Override // P7.a
    public String na() {
        return getNote();
    }

    @Override // P7.c
    /* JADX INFO: renamed from: ne */
    public int getIconRes() {
        ServiceSpotType serviceSpotTypeKn = kn();
        u0 u0VarAn = serviceSpotTypeKn != null ? serviceSpotTypeKn.an() : null;
        switch (u0VarAn == null ? -1 : a.a[u0VarAn.ordinal()]) {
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
            case 6:
                return R$drawable.icon_coin_lockers_01;
            case 7:
                return R$drawable.icon_first_aid_room_01;
            case 8:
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
        return "ServiceSpot(id=" + getId() + ", name=" + getName() + ", nameKana=" + Zg() + ", weight=" + N9() + ", parkTypeValue=" + gn() + ", area=" + wm() + ", announcements=" + Eg() + ", sponsor=" + od() + ", overview=" + Kb() + ", tags=" + Ja() + ", accessibilities=" + Qa() + ", locationCode=" + cn() + ", latitude=" + getLatitude() + ", longitude=" + getLongitude() + ", insideMap=" + getInsideMap() + ", images=" + Hm() + ", thumbnail=" + mh() + ", souvenirMedal=" + ln() + ", note=" + na() + ", filters=" + getFilters() + ", facilityCode=" + a4() + ", photoMapFlg=" + hn() + ", standbyPass=" + mn() + ", premierAccess=" + in() + ", entryRequest=" + an() + ", dummyFacility=" + ib() + ", onlineReservationTypeValue=" + en() + ", facilityCodeForReservation=" + bn() + ", reservation=" + jn() + ", serviceSpotType=" + kn() + ", parkOutArea=" + fn() + ", analyticsName=" + Zm() + ")";
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public String getLocationCode() {
        return this.locationCode;
    }

    /* JADX INFO: renamed from: u2, reason: from getter */
    public String getOnlineReservationTypeValue() {
        return this.onlineReservationTypeValue;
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

    /* JADX INFO: renamed from: x3, reason: from getter */
    public ParkOutArea getParkOutArea() {
        return this.parkOutArea;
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

    /* JADX INFO: renamed from: z2, reason: from getter */
    public String getFacilityCodeForReservation() {
        return this.facilityCodeForReservation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ServiceSpot(long j, String str, String str2, long j2, String str3, Area area, W w, String str4, String str5, W w2, W w3, String str6, String str7, String str8, boolean z, W w8, String str9, boolean z2, String str10, W w9, String str11, Boolean bool, boolean z3, boolean z8, boolean z9, boolean z10, String str12, String str13, boolean z11, ServiceSpotType serviceSpotType, ParkOutArea parkOutArea, String str14, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) == 0 ? j2 : 0L, (i & 16) != 0 ? "TDL" : str3, (i & 32) != 0 ? null : area, (i & 64) != 0 ? new W() : w, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? new W() : w2, (i & 1024) != 0 ? new W() : w3, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : str7, (i & 8192) != 0 ? null : str8, (i & 16384) != 0 ? false : z, (i & 32768) != 0 ? new W() : w8, (i & 65536) != 0 ? null : str9, (i & 131072) != 0 ? false : z2, (i & 262144) != 0 ? null : str10, (i & 524288) != 0 ? new W() : w9, (i & 1048576) != 0 ? "" : str11, (i & 2097152) != 0 ? null : bool, (i & 4194304) != 0 ? false : z3, (i & 8388608) != 0 ? false : z8, (i & 16777216) != 0 ? false : z9, (i & 33554432) != 0 ? false : z10, (i & 67108864) != 0 ? null : str12, (i & 134217728) != 0 ? null : str13, (i & 268435456) == 0 ? z11 : false, (i & 536870912) != 0 ? null : serviceSpotType, (i & 1073741824) != 0 ? null : parkOutArea, (i & Integer.MIN_VALUE) != 0 ? "" : str14);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ServiceSpot(long j, String str, String str2, long j2, String str3, Area area, W<Announcement> w, String str4, String str5, W<Tag> w2, W<Accessibility> w3, String str6, String str7, String str8, boolean z, W<RealmString> w8, String str9, boolean z2, String str10, W<RealmString> w9, String str11, Boolean bool, boolean z3, boolean z8, boolean z9, boolean z10, String str12, String str13, boolean z11, ServiceSpotType serviceSpotType, ParkOutArea parkOutArea, String str14) {
        t.f(str, "name");
        t.f(str2, "nameKana");
        t.f(str3, "parkTypeValue");
        t.f(w, "announcements");
        t.f(w2, "tags");
        t.f(w3, "accessibilities");
        t.f(w8, "images");
        t.f(w9, "filters");
        t.f(str11, "facilityCode");
        t.f(str14, "analyticsName");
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
        B2(str12);
        J2(str13);
        N2(z11);
        Ef(serviceSpotType);
        q3(parkOutArea);
        q(str14);
        z("");
        i("");
    }
}
