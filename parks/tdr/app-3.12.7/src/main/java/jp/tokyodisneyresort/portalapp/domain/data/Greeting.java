package jp.tokyodisneyresort.portalapp.domain.data;

import L7.N;
import M7.a;
import M7.c;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3593u2;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: Greeting.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0003\b\u0089\u0001\n\u0002\u0018\u0002\n\u0002\b\n\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bé\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\b\b\u0002\u0010!\u001a\u00020\u0006\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010#\u001a\u00020\u0019\u0012\b\b\u0002\u0010$\u001a\u00020\u0019\u0012\b\b\u0002\u0010%\u001a\u00020\u0019\u0012\b\b\u0002\u0010&\u001a\u00020\u0019\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\u0006\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u000202HÖ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00107\u001a\u00020\u00192\b\u00106\u001a\u0004\u0018\u000105HÖ\u0003¢\u0006\u0004\b7\u00108R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u00101\"\u0004\bB\u0010CR\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bD\u0010@\u001a\u0004\bE\u00101\"\u0004\bF\u0010CR\"\u0010\t\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010:\u001a\u0004\bH\u0010<\"\u0004\bI\u0010>R\"\u0010\n\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bJ\u0010@\u001a\u0004\bK\u00101\"\u0004\bL\u0010CR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bY\u0010@\u001a\u0004\bZ\u00101\"\u0004\b[\u0010CR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\\\u0010@\u001a\u0004\b]\u00101\"\u0004\b^\u0010CR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b_\u0010T\u001a\u0004\b`\u0010V\"\u0004\ba\u0010XR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bb\u0010T\u001a\u0004\bc\u0010V\"\u0004\bd\u0010XR$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\be\u0010@\u001a\u0004\bf\u00101\"\u0004\bg\u0010CR$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bh\u0010@\u001a\u0004\bi\u00101\"\u0004\bj\u0010CR$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bk\u0010@\u001a\u0004\bl\u00101\"\u0004\bm\u0010CR\"\u0010\u001a\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bt\u0010T\u001a\u0004\bu\u0010V\"\u0004\bv\u0010XR$\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bw\u0010@\u001a\u0004\bx\u00101\"\u0004\by\u0010CR\"\u0010\u001e\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bz\u0010o\u001a\u0004\b{\u0010q\"\u0004\b|\u0010sR$\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b}\u0010@\u001a\u0004\b~\u00101\"\u0004\b\u007f\u0010CR+\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010T\u001a\u0005\b\u0081\u0001\u0010V\"\u0005\b\u0082\u0001\u0010XR%\u0010!\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010@\u001a\u0005\b\u0084\u0001\u00101\"\u0005\b\u0085\u0001\u0010CR*\u0010\"\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R%\u0010#\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010o\u001a\u0005\b\u008d\u0001\u0010q\"\u0005\b\u008e\u0001\u0010sR%\u0010$\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010o\u001a\u0005\b\u0090\u0001\u0010q\"\u0005\b\u0091\u0001\u0010sR%\u0010%\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010o\u001a\u0005\b\u0093\u0001\u0010q\"\u0005\b\u0094\u0001\u0010sR%\u0010&\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0095\u0001\u0010o\u001a\u0005\b\u0096\u0001\u0010q\"\u0005\b\u0097\u0001\u0010sR*\u0010(\u001a\u0004\u0018\u00010'8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R%\u0010)\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009e\u0001\u0010@\u001a\u0005\b\u009f\u0001\u00101\"\u0005\b \u0001\u0010CR*\u0010+\u001a\u0004\u0018\u00010*8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010-\u001a\u0004\u0018\u00010,8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R&\u0010°\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u00ad\u0001\u0010@\u001a\u0005\b®\u0001\u00101\"\u0005\b¯\u0001\u0010CR(\u0010¶\u0001\u001a\u0002028V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b±\u0001\u0010²\u0001\u001a\u0005\b³\u0001\u00104\"\u0006\b´\u0001\u0010µ\u0001R(\u0010º\u0001\u001a\u0002028V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b·\u0001\u0010²\u0001\u001a\u0005\b¸\u0001\u00104\"\u0006\b¹\u0001\u0010µ\u0001R&\u0010¾\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b»\u0001\u0010@\u001a\u0005\b¼\u0001\u00101\"\u0005\b½\u0001\u0010CR,\u0010Å\u0001\u001a\u00030¿\u00012\b\u0010À\u0001\u001a\u00030¿\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R(\u0010Æ\u0001\u001a\u0002028V@\u0016X\u0097\u000e¢\u0006\u0017\n\u0006\bÆ\u0001\u0010²\u0001\u001a\u0005\bÇ\u0001\u00104\"\u0006\bÈ\u0001\u0010µ\u0001¨\u0006É\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "Lio/realm/c0;", "LM7/a;", "LM7/c;", "", "id", "", "name", "nameKana", "weight", "parkTypeValue", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Announcement;", "announcements", "sponsor", "overview", "Ljp/tokyodisneyresort/portalapp/domain/data/Tag;", "tags", "Ljp/tokyodisneyresort/portalapp/domain/data/Accessibility;", "accessibilities", "locationCode", "latitude", "longitude", "", "insideMap", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "images", "thumbnail", "souvenirMedal", "note", "filters", "facilityCode", "photoMapFlg", "standbyPass", "premierAccess", "entryRequest", "dummyFacility", "Ljp/tokyodisneyresort/portalapp/domain/data/CharacterSpecify;", "characterSpecify", "analyticsName", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;", "condition", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingSchedule;", "schedule", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLio/realm/W;Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/Boolean;ZZZZLjp/tokyodisneyresort/portalapp/domain/data/CharacterSpecify;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;Ljp/tokyodisneyresort/portalapp/domain/data/GreetingSchedule;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "th", "setNameKana", "d", "U9", "setWeight", "e", "Ln", "setParkTypeValue", "f", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "g", "Lio/realm/W;", "Xg", "()Lio/realm/W;", "setAnnouncements", "(Lio/realm/W;)V", "h", "Cd", "setSponsor", "i", "Vb", "setOverview", "j", "Ta", "setTags", "k", "ab", "setAccessibilities", "l", "Kn", "setLocationCode", "m", "getLatitude", "setLatitude", "n", "getLongitude", "setLongitude", "o", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "p", "mn", "setImages", "q", "Hh", "setThumbnail", "r", "Pn", "setSouvenirMedal", "s", "ua", "setNote", "t", "getFilters", "setFilters", "u", "a4", "setFacilityCode", "v", "Ljava/lang/Boolean;", "Mn", "()Ljava/lang/Boolean;", "setPhotoMapFlg", "(Ljava/lang/Boolean;)V", "w", "Qn", "setStandbyPass", "x", "Nn", "setPremierAccess", "y", "In", "setEntryRequest", "z", "sb", "setDummyFacility", "A", "Ljp/tokyodisneyresort/portalapp/domain/data/CharacterSpecify;", "Gn", "()Ljp/tokyodisneyresort/portalapp/domain/data/CharacterSpecify;", "setCharacterSpecify", "(Ljp/tokyodisneyresort/portalapp/domain/data/CharacterSpecify;)V", "B", "Fn", "setAnalyticsName", "C", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;", "Hn", "()Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;", "Rn", "(Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;)V", "D", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingSchedule;", "On", "()Ljp/tokyodisneyresort/portalapp/domain/data/GreetingSchedule;", "Sn", "(Ljp/tokyodisneyresort/portalapp/domain/data/GreetingSchedule;)V", "E", "pl", "setMapId", "mapId", "F", "I", "Ce", "setIconRes", "(I)V", "iconRes", "G", "wd", "setSelectedIconRes", "selectedIconRes", "H", "getTitle", "setTitle", "title", "LL7/N;", "value", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "invalidIconRes", "Jn", "setInvalidIconRes", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class Greeting extends AbstractC3465c0 implements a, c, InterfaceC3593u2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("characterSpecify")
    private CharacterSpecify characterSpecify;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private GreetingConditionV5 condition;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private GreetingSchedule schedule;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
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

    /* JADX WARN: Multi-variable type inference failed */
    public Greeting() {
        this(0L, null, null, 0L, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, false, false, false, false, null, null, null, null, 1073741823, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: B6, reason: from getter */
    public GreetingSchedule getSchedule() {
        return this.schedule;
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
        return R$drawable.icon_character_greeting_01;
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

    public CharacterSpecify Gn() {
        return getCharacterSpecify();
    }

    /* JADX INFO: renamed from: H0, reason: from getter */
    public String getOverview() {
        return this.overview;
    }

    @Override // M7.a
    public String Hh() {
        return getThumbnail();
    }

    public GreetingConditionV5 Hn() {
        return getCondition();
    }

    public void I0(boolean z10) {
        this.premierAccess = z10;
    }

    /* JADX INFO: renamed from: I1, reason: from getter */
    public GreetingConditionV5 getCondition() {
        return this.condition;
    }

    public boolean In() {
        return getEntryRequest();
    }

    public void J0(String str) {
        this.overview = str;
    }

    public int Jn() {
        return R$drawable.icon_24_character_greeting_steel_gray;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[RETURN] */
    @Override // M7.a, M7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        for (N n10 : N.values()) {
            if (C4448t.a(n10.getValue(), Ln())) {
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
        return getLocationCode();
    }

    public void L0(W w10) {
        this.accessibilities = w10;
    }

    public String Ln() {
        return getParkTypeValue();
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public Area getArea() {
        return this.area;
    }

    public void M0(String str) {
        this.locationCode = str;
    }

    public Boolean Mn() {
        return getPhotoMapFlg();
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public W getAccessibilities() {
        return this.accessibilities;
    }

    public boolean Nn() {
        return getPremierAccess();
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public String getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: O0, reason: from getter */
    public Boolean getPhotoMapFlg() {
        return this.photoMapFlg;
    }

    public GreetingSchedule On() {
        return getSchedule();
    }

    public void P(Area area) {
        this.area = area;
    }

    public boolean Pn() {
        return getSouvenirMedal();
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public String getNameKana() {
        return this.nameKana;
    }

    public boolean Qn() {
        return getStandbyPass();
    }

    public void R(String str) {
        this.nameKana = str;
    }

    /* JADX INFO: renamed from: R0, reason: from getter */
    public W getAnnouncements() {
        return this.announcements;
    }

    public void Rn(GreetingConditionV5 greetingConditionV5) {
        Z6(greetingConditionV5);
    }

    public void S(String str) {
        this.thumbnail = str;
    }

    public void S0(boolean z10) {
        this.standbyPass = z10;
    }

    public void Sn(GreetingSchedule greetingSchedule) {
        vn(greetingSchedule);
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

    public void Z6(GreetingConditionV5 greetingConditionV5) {
        this.condition = greetingConditionV5;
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

    public void dh(CharacterSpecify characterSpecify) {
        this.characterSpecify = characterSpecify;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public void e0(String str) {
        this.note = str;
    }

    /* JADX INFO: renamed from: eh, reason: from getter */
    public CharacterSpecify getCharacterSpecify() {
        return this.characterSpecify;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Greeting)) {
            return false;
        }
        Greeting greeting = (Greeting) other;
        return getId() == greeting.getId() && C4448t.a(getName(), greeting.getName()) && C4448t.a(th(), greeting.th()) && U9() == greeting.U9() && C4448t.a(Ln(), greeting.Ln()) && C4448t.a(an(), greeting.an()) && C4448t.a(Xg(), greeting.Xg()) && C4448t.a(Cd(), greeting.Cd()) && C4448t.a(Vb(), greeting.Vb()) && C4448t.a(Ta(), greeting.Ta()) && C4448t.a(ab(), greeting.ab()) && C4448t.a(Kn(), greeting.Kn()) && C4448t.a(getLatitude(), greeting.getLatitude()) && C4448t.a(getLongitude(), greeting.getLongitude()) && getInsideMap() == greeting.getInsideMap() && C4448t.a(mn(), greeting.mn()) && C4448t.a(Hh(), greeting.Hh()) && Pn() == greeting.Pn() && C4448t.a(ua(), greeting.ua()) && C4448t.a(getFilters(), greeting.getFilters()) && C4448t.a(a4(), greeting.a4()) && C4448t.a(Mn(), greeting.Mn()) && Qn() == greeting.Qn() && Nn() == greeting.Nn() && In() == greeting.In() && sb() == greeting.sb() && C4448t.a(Gn(), greeting.Gn()) && C4448t.a(Fn(), greeting.Fn()) && C4448t.a(Hn(), greeting.Hn()) && C4448t.a(On(), greeting.On());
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
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + th().hashCode()) * 31) + Long.hashCode(U9())) * 31) + Ln().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + Xg().hashCode()) * 31) + (Cd() == null ? 0 : Cd().hashCode())) * 31) + (Vb() == null ? 0 : Vb().hashCode())) * 31) + Ta().hashCode()) * 31) + ab().hashCode()) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (getLatitude() == null ? 0 : getLatitude().hashCode())) * 31) + (getLongitude() == null ? 0 : getLongitude().hashCode())) * 31) + Boolean.hashCode(getInsideMap())) * 31) + mn().hashCode()) * 31) + (Hh() == null ? 0 : Hh().hashCode())) * 31) + Boolean.hashCode(Pn())) * 31) + (ua() == null ? 0 : ua().hashCode())) * 31) + getFilters().hashCode()) * 31) + a4().hashCode()) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + Boolean.hashCode(Qn())) * 31) + Boolean.hashCode(Nn())) * 31) + Boolean.hashCode(In())) * 31) + Boolean.hashCode(sb())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + Fn().hashCode()) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (On() != null ? On().hashCode() : 0);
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

    @Override // M7.c
    /* JADX INFO: renamed from: pl */
    public String getMapId() {
        return getId() + "Greeting";
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public boolean getSouvenirMedal() {
        return this.souvenirMedal;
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
        return "Greeting(id=" + getId() + ", name=" + getName() + ", nameKana=" + th() + ", weight=" + U9() + ", parkTypeValue=" + Ln() + ", area=" + an() + ", announcements=" + Xg() + ", sponsor=" + Cd() + ", overview=" + Vb() + ", tags=" + Ta() + ", accessibilities=" + ab() + ", locationCode=" + Kn() + ", latitude=" + getLatitude() + ", longitude=" + getLongitude() + ", insideMap=" + getInsideMap() + ", images=" + mn() + ", thumbnail=" + Hh() + ", souvenirMedal=" + Pn() + ", note=" + ua() + ", filters=" + getFilters() + ", facilityCode=" + a4() + ", photoMapFlg=" + Mn() + ", standbyPass=" + Qn() + ", premierAccess=" + Nn() + ", entryRequest=" + In() + ", dummyFacility=" + sb() + ", characterSpecify=" + Gn() + ", analyticsName=" + Fn() + ", condition=" + Hn() + ", schedule=" + On() + ")";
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

    public void vn(GreetingSchedule greetingSchedule) {
        this.schedule = greetingSchedule;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: wd */
    public int getSelectedIconRes() {
        return R$drawable.icon_character_greeting_02;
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
    public /* synthetic */ Greeting(long j10, String str, String str2, long j11, String str3, Area area, W w10, String str4, String str5, W w11, W w12, String str6, String str7, String str8, boolean z10, W w13, String str9, boolean z11, String str10, W w14, String str11, Boolean bool, boolean z12, boolean z13, boolean z14, boolean z15, CharacterSpecify characterSpecify, String str12, GreetingConditionV5 greetingConditionV5, GreetingSchedule greetingSchedule, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) == 0 ? j11 : 0L, (i10 & 16) != 0 ? "TDL" : str3, (i10 & 32) != 0 ? null : area, (i10 & 64) != 0 ? new W() : w10, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : str5, (i10 & 512) != 0 ? new W() : w11, (i10 & 1024) != 0 ? new W() : w12, (i10 & 2048) != 0 ? null : str6, (i10 & 4096) != 0 ? null : str7, (i10 & 8192) != 0 ? null : str8, (i10 & 16384) != 0 ? false : z10, (i10 & 32768) != 0 ? new W() : w13, (i10 & 65536) != 0 ? null : str9, (i10 & 131072) != 0 ? false : z11, (i10 & 262144) != 0 ? null : str10, (i10 & 524288) != 0 ? new W() : w14, (i10 & 1048576) != 0 ? "" : str11, (i10 & 2097152) != 0 ? null : bool, (i10 & 4194304) != 0 ? false : z12, (i10 & 8388608) != 0 ? false : z13, (i10 & 16777216) != 0 ? false : z14, (i10 & 33554432) == 0 ? z15 : false, (i10 & 67108864) != 0 ? null : characterSpecify, (i10 & 134217728) == 0 ? str12 : "", (i10 & 268435456) != 0 ? null : greetingConditionV5, (i10 & 536870912) != 0 ? null : greetingSchedule);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Greeting(long j10, String name, String nameKana, long j11, String parkTypeValue, Area area, W<Announcement> announcements, String str, String str2, W<Tag> tags, W<Accessibility> accessibilities, String str3, String str4, String str5, boolean z10, W<RealmString> images, String str6, boolean z11, String str7, W<RealmString> filters, String facilityCode, Boolean bool, boolean z12, boolean z13, boolean z14, boolean z15, CharacterSpecify characterSpecify, String analyticsName, GreetingConditionV5 greetingConditionV5, GreetingSchedule greetingSchedule) {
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
        dh(characterSpecify);
        q(analyticsName);
        Z6(greetingConditionV5);
        vn(greetingSchedule);
        z("");
        h("");
    }
}
