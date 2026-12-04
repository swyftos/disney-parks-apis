package h8;

import O7.EnumC0716j0;
import O7.EnumC0719l;
import O7.N;
import android.content.Context;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$raw;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: PremierAccessInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b+\u0018\u0000 µ\u00012\u00020\u0001:\u0001%Bý\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010-\u001a\u0004\b)\u0010.R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010/\u001a\u0004\b0\u00101R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b6\u0010/\u001a\u0004\b+\u00101R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010&\u001a\u0004\bD\u0010(R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bE\u0010&\u001a\u0004\bF\u0010(R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bF\u0010&\u001a\u0004\bG\u0010(R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bH\u0010<\u001a\u0004\bC\u0010>R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bI\u0010<\u001a\u0004\bH\u0010>R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bJ\u0010<\u001a\u0004\b%\u0010>R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bK\u0010/\u001a\u0004\b?\u00101R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bL\u0010/\u001a\u0004\b2\u00101R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bM\u0010/\u001a\u0004\b6\u00101R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bN\u0010/\u001a\u0004\b7\u00101R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bO\u0010/\u001a\u0004\b;\u00101R\"\u0010T\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010/\u001a\u0004\bQ\u00101\"\u0004\bR\u0010SR\"\u0010\\\u001a\u00020U8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010`\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b]\u0010/\u001a\u0004\b^\u00101\"\u0004\b_\u0010SR(\u0010i\u001a\b\u0012\u0004\u0012\u00020b0a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010m\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bj\u0010/\u001a\u0004\bk\u00101\"\u0004\bl\u0010SR\"\u0010q\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bn\u0010/\u001a\u0004\bo\u00101\"\u0004\bp\u0010SR\"\u0010v\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\br\u0010&\u001a\u0004\bs\u0010(\"\u0004\bt\u0010uR\"\u0010z\u001a\u00020U8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bw\u0010W\u001a\u0004\bx\u0010Y\"\u0004\by\u0010[R\"\u0010~\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b{\u0010/\u001a\u0004\b|\u00101\"\u0004\b}\u0010SR'\u0010\u0082\u0001\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010/\u001a\u0005\b\u0080\u0001\u00101\"\u0005\b\u0081\u0001\u0010SR(\u0010\u0086\u0001\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010/\u001a\u0005\b\u0084\u0001\u00101\"\u0005\b\u0085\u0001\u0010SR&\u0010\u008a\u0001\u001a\u00020U8\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010W\u001a\u0005\b\u0088\u0001\u0010Y\"\u0005\b\u0089\u0001\u0010[R*\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R&\u0010\u0096\u0001\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010/\u001a\u0005\b\u0094\u0001\u00101\"\u0005\b\u0095\u0001\u0010SR\u001d\u0010\u0099\u0001\u001a\u00020U8\u0016X\u0096D¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010W\u001a\u0005\b\u0098\u0001\u0010YR)\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0005\b\u009a\u0001\u0010<\u001a\u0005\b\u009b\u0001\u0010>\"\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001d\u0010¡\u0001\u001a\u00020U8\u0016X\u0096D¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010W\u001a\u0005\b \u0001\u0010YR\u001f\u0010¤\u0001\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b¢\u0001\u0010/\u001a\u0005\b£\u0001\u00101R\u001f\u0010§\u0001\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b¥\u0001\u0010<\u001a\u0005\b¦\u0001\u0010>R\u001f\u0010«\u0001\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¨\u0001\u0010\u0093\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R\"\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b¬\u0001\u00103\u001a\u0004\bE\u00105R*\u0010²\u0001\u001a\u00020\u00102\u0007\u0010®\u0001\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¯\u0001\u0010ª\u0001\"\u0006\b°\u0001\u0010±\u0001R)\u0010´\u0001\u001a\u00020\u00102\u0007\u0010®\u0001\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bT\u0010ª\u0001\"\u0006\b³\u0001\u0010±\u0001¨\u0006¶\u0001"}, d2 = {"Lh8/f;", "LU7/c;", "Ljava/util/Date;", "startDateTime", "endDateTime", "operationalDate", "LP7/a;", "facility", "", "caution", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessEntitlementV2;", "entitlements", "imageUrl", "LO7/l;", "facilityCategory", "", "ticketIconImageRes", "LO7/j0;", "seatType", "operatingFirstStartAt", "showStartDateTime", "showEndDateTime", "seatAmount", "ticketUseSeatAmount", "additionalSeatAmount", "premierAccessAreaName", "premierAccessAreaAllImageUrl", "premierAccessAreaDetailImageUrl", "premierAccessAreaLatitude", "premierAccessAreaLongitude", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;LP7/a;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;LO7/l;Ljava/lang/Integer;LO7/j0;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "d", "(Landroid/content/Context;)Ljava/lang/String;", "a", "Ljava/util/Date;", "O8", "()Ljava/util/Date;", "b", "ge", "c", "e", "LP7/a;", "()LP7/a;", "Ljava/lang/String;", "c4", "()Ljava/lang/String;", "f", "Ljava/util/List;", "Pe", "()Ljava/util/List;", "g", "h", "LO7/l;", "a6", "()LO7/l;", "i", "Ljava/lang/Integer;", "Rl", "()Ljava/lang/Integer;", "j", "LO7/j0;", "ff", "()LO7/j0;", "k", "getOperatingFirstStartAt", "l", "m", "getShowEndDateTime", "n", "o", "p", "q", "r", "s", "t", "u", "v", "getId", "setId", "(Ljava/lang/String;)V", "id", "", "w", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "owner", "x", "e9", "setUrl", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "y", "Lio/realm/W;", "getDisplayDates", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "displayDates", "z", "L9", "setReceiptNo", "receiptNo", "A", "getReservationNo", "setReservationNo", "reservationNo", "B", "getReceiptDatetime", "setReceiptDatetime", "(Ljava/util/Date;)V", "receiptDatetime", "C", "ra", "setAllInclusive", "allInclusive", "D", "Ok", "setMapId", "mapId", "E", "getLatitude", "setLatitude", "latitude", "F", "getLongitude", "setLongitude", "longitude", "G", "m5", "setInsideMap", "insideMap", "LO7/N;", "H", "LO7/N;", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "I", "getTitle", "setTitle", "title", "J", "gc", "isShowNextTime", "K", "Ra", "setContentNotificationTime", "(Ljava/lang/Integer;)V", "contentNotificationTime", "L", "vl", "canMultiAssign", "M", "E4", "showPlaceName", "N", "B4", "showRunningTime", "O", "ya", "()I", "useTimeTitle", "P", "seatNumberList", "value", "ne", "setIconRes", "(I)V", "iconRes", "setSelectedIconRes", "selectedIconRes", "Q", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f implements U7.c {

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private String reservationNo;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private Date receiptDatetime;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean allInclusive;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private N parkType;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final boolean isShowNextTime;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private Integer contentNotificationTime;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final boolean canMultiAssign;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final String showPlaceName;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final Integer showRunningTime;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final int useTimeTitle;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final List<String> seatNumberList;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Date startDateTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Date endDateTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Date operationalDate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final P7.a facility;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String caution;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List<PremierAccessEntitlementV2> entitlements;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String imageUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final EnumC0719l facilityCategory;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Integer ticketIconImageRes;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final EnumC0716j0 seatType;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Date operatingFirstStartAt;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Date showStartDateTime;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Date showEndDateTime;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Integer seatAmount;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Integer ticketUseSeatAmount;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Integer additionalSeatAmount;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final String premierAccessAreaName;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final String premierAccessAreaAllImageUrl;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final String premierAccessAreaDetailImageUrl;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final String premierAccessAreaLatitude;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final String premierAccessAreaLongitude;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private boolean owner;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private String url;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private W<RealmString> displayDates;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private String receiptNo;

    /* JADX INFO: renamed from: h8.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PremierAccessInfo.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lh8/f$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "premierAccessContent", "LP7/a;", "facility", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "Lh8/f;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;LP7/a;Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)Lh8/f;", "", "ATTRACTION_NOTIFICATION_TIME_FIVE_MINUTE", "I", "GREETING_NOTIFICATION_TIME_FIVE_MINUTE", "ENTERTAINMENT_NOTIFICATION_TIME_FIVE_MINUTE", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
            this();
        }

        public static /* synthetic */ f b(Companion companion, PremierAccessContentV3 premierAccessContentV3, P7.a aVar, Entertainment entertainment, int i, Object obj) {
            if ((i & 4) != 0) {
                entertainment = null;
            }
            return companion.a(premierAccessContentV3, aVar, entertainment);
        }

        public final f a(PremierAccessContentV3 premierAccessContent, P7.a facility, Entertainment entertainment) {
            EntertainmentConditionV7 entertainmentConditionV7An;
            W<EntertainmentOperatingV7> wCn;
            EntertainmentOperatingV7 entertainmentOperatingV7;
            t.f(premierAccessContent, "premierAccessContent");
            Date dateIn = null;
            if (facility == null) {
                return null;
            }
            PremierAccessAvailableFacility premierAccessAvailableFacilityAn = premierAccessContent.an();
            if (!t.a(premierAccessAvailableFacilityAn != null ? premierAccessAvailableFacilityAn.a4() : null, facility.a4())) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            Date dateO8 = premierAccessContent.O8();
            Date dateGe = premierAccessContent.ge();
            Date dateEn = premierAccessContent.en();
            List listC1 = q.c1(premierAccessContent.cn());
            String strDn = premierAccessContent.dn();
            String strC4 = premierAccessContent.c4();
            PremierAccessAvailableFacility premierAccessAvailableFacilityAn2 = premierAccessContent.an();
            EnumC0719l enumC0719lA6 = premierAccessAvailableFacilityAn2 != null ? premierAccessAvailableFacilityAn2.a6() : null;
            EnumC0716j0 enumC0716j0Ff = premierAccessContent.ff();
            if (entertainment != null && (entertainmentConditionV7An = entertainment.an()) != null && (wCn = entertainmentConditionV7An.cn()) != null && (entertainmentOperatingV7 = (EntertainmentOperatingV7) q.n0(wCn)) != null) {
                dateIn = entertainmentOperatingV7.in();
            }
            return new f(dateO8, dateGe, dateEn, facility, strC4, listC1, strDn, enumC0719lA6, null, enumC0716j0Ff, dateIn, premierAccessContent.nn(), premierAccessContent.ge(), premierAccessContent.ln(), premierAccessContent.on(), premierAccessContent.Zm(), premierAccessContent.jn(), premierAccessContent.fn(), premierAccessContent.gn(), premierAccessContent.hn(), premierAccessContent.in(), 256, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PremierAccessInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC0719l.values().length];
            try {
                iArr[EnumC0719l.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0719l.GREETING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0719l.ENTERTAINMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0116  */
    /* JADX WARN: Multi-variable type inference failed */
    public f(Date date, Date date2, Date date3, P7.a aVar, String str, List<? extends PremierAccessEntitlementV2> list, String str2, EnumC0719l enumC0719l, Integer num, EnumC0716j0 enumC0716j0, Date date4, Date date5, Date date6, Integer num2, Integer num3, Integer num4, String str3, String str4, String str5, String str6, String str7) {
        String strE4;
        t.f(date, "startDateTime");
        t.f(date2, "endDateTime");
        t.f(date3, "operationalDate");
        t.f(aVar, "facility");
        t.f(list, "entitlements");
        this.startDateTime = date;
        this.endDateTime = date2;
        this.operationalDate = date3;
        this.facility = aVar;
        this.caution = str;
        this.entitlements = list;
        this.imageUrl = str2;
        this.facilityCategory = enumC0719l;
        this.ticketIconImageRes = num;
        this.seatType = enumC0716j0;
        this.operatingFirstStartAt = date4;
        this.showStartDateTime = date5;
        this.showEndDateTime = date6;
        this.seatAmount = num2;
        this.ticketUseSeatAmount = num3;
        this.additionalSeatAmount = num4;
        this.premierAccessAreaName = str3;
        this.premierAccessAreaAllImageUrl = str4;
        this.premierAccessAreaDetailImageUrl = str5;
        this.premierAccessAreaLatitude = str6;
        this.premierAccessAreaLongitude = str7;
        this.id = "";
        this.displayDates = new W<>();
        this.receiptNo = "";
        this.reservationNo = "";
        this.receiptDatetime = new Date(0L);
        PremierAccessEntitlementV2 premierAccessEntitlementV2 = (PremierAccessEntitlementV2) q.o0(Pe(), 0);
        Integer numB4 = null;
        this.mapId = (premierAccessEntitlementV2 != null ? premierAccessEntitlementV2.getEntitlementId() : null) + "FASTPASS";
        this.latitude = (str6 == null || str7 == null) ? aVar.getLatitude() : str6;
        this.longitude = (str6 == null || str7 == null) ? aVar.getLongitude() : str7;
        this.insideMap = aVar.getInsideMap();
        N parkType = aVar.getParkType();
        this.parkType = parkType == null ? N.TDL : parkType;
        this.title = aVar.getName();
        this.isShowNextTime = true;
        EnumC0719l facilityCategory = getFacilityCategory();
        int i = facilityCategory == null ? -1 : b.a[facilityCategory.ordinal()];
        Integer num5 = (i == 1 || i == 2 || i == 3) ? 5 : null;
        this.contentNotificationTime = num5;
        EnumC0719l facilityCategory2 = getFacilityCategory();
        if ((facilityCategory2 == null ? -1 : b.a[facilityCategory2.ordinal()]) != 3) {
            strE4 = null;
        } else {
            AttractionV2 attractionV2 = aVar instanceof AttractionV2 ? (AttractionV2) aVar : null;
            if (attractionV2 != null) {
                strE4 = attractionV2.E4();
            } else {
                strE4 = null;
            }
        }
        this.showPlaceName = strE4;
        EnumC0719l facilityCategory3 = getFacilityCategory();
        if ((facilityCategory3 == null ? -1 : b.a[facilityCategory3.ordinal()]) == 3) {
            AttractionV2 attractionV3 = aVar instanceof AttractionV2 ? (AttractionV2) aVar : null;
            if (attractionV3 != null) {
                numB4 = attractionV3.B4();
            }
        }
        this.showRunningTime = numB4;
        EnumC0719l facilityCategory4 = getFacilityCategory();
        this.useTimeTitle = (facilityCategory4 != null ? b.a[facilityCategory4.ordinal()] : -1) == 3 ? R$string.label_fastpass_detail_show_use_time_title : R$string.label_fastpass_use_time_title;
        List<PremierAccessEntitlementV2> listPe = Pe();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listPe.iterator();
        while (it.hasNext()) {
            String strBn = ((PremierAccessEntitlementV2) it.next()).bn();
            if (strBn != null) {
                arrayList.add(strBn);
            }
        }
        this.seatNumberList = arrayList;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: B4, reason: from getter */
    public Integer getShowRunningTime() {
        return this.showRunningTime;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: E4, reason: from getter */
    public String getShowPlaceName() {
        return this.showPlaceName;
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

    @Override // U7.c
    /* JADX INFO: renamed from: O8, reason: from getter */
    public Date getStartDateTime() {
        return this.startDateTime;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: Ok, reason: from getter */
    public String getMapId() {
        return this.mapId;
    }

    @Override // U7.c
    public List<PremierAccessEntitlementV2> Pe() {
        return this.entitlements;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: Ra, reason: from getter */
    public Integer getContentNotificationTime() {
        return this.contentNotificationTime;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: Rl, reason: from getter */
    public Integer getTicketIconImageRes() {
        return this.ticketIconImageRes;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getAdditionalSeatAmount() {
        return this.additionalSeatAmount;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: a6, reason: from getter */
    public EnumC0719l getFacilityCategory() {
        return this.facilityCategory;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final P7.a getFacility() {
        return this.facility;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: c4, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public String d(Context context) {
        int i;
        t.f(context, "context");
        EnumC0719l facilityCategory = getFacilityCategory();
        int i2 = facilityCategory == null ? -1 : b.a[facilityCategory.ordinal()];
        if (i2 == 1) {
            i = R$string.label_next_premier_access_notification_message_attraction;
        } else if (i2 != 2) {
            if (i2 != 3) {
                throw new IllegalStateException("Unknown PremierAccess Facility: " + this);
            }
            i = R$string.label_next_premier_access_notification_message_attraction;
        } else {
            i = R$string.label_next_premier_access_notification_message_greeting;
        }
        String string = context.getString(i, getContentNotificationTime());
        t.e(string, "getString(...)");
        return string;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public Date getOperationalDate() {
        return this.operationalDate;
    }

    @Override // P7.e
    /* JADX INFO: renamed from: e9, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPremierAccessAreaAllImageUrl() {
        return this.premierAccessAreaAllImageUrl;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: ff, reason: from getter */
    public EnumC0716j0 getSeatType() {
        return this.seatType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getPremierAccessAreaDetailImageUrl() {
        return this.premierAccessAreaDetailImageUrl;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: gc, reason: from getter */
    public boolean getIsShowNextTime() {
        return this.isShowNextTime;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: ge, reason: from getter */
    public Date getEndDateTime() {
        return this.endDateTime;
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

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPremierAccessAreaLatitude() {
        return this.premierAccessAreaLatitude;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getPremierAccessAreaLongitude() {
        return this.premierAccessAreaLongitude;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: id */
    public int getSelectedIconRes() {
        EnumC0719l facilityCategory = getFacilityCategory();
        int i = facilityCategory == null ? -1 : b.a[facilityCategory.ordinal()];
        if (i == 1) {
            return R$drawable.icon_attraction_02;
        }
        if (i == 2) {
            return R$drawable.icon_character_greeting_02;
        }
        if (i == 3) {
            return R$drawable.icon_showparade_02;
        }
        throw new IllegalStateException("Unknown PremierAccess facilityCategory: " + this);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getPremierAccessAreaName() {
        return this.premierAccessAreaName;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Integer getSeatAmount() {
        return this.seatAmount;
    }

    public List<String> l() {
        return this.seatNumberList;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Date getShowStartDateTime() {
        return this.showStartDateTime;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: m5, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Integer getTicketUseSeatAmount() {
        return this.ticketUseSeatAmount;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: ne */
    public int getIconRes() {
        EnumC0719l facilityCategory = getFacilityCategory();
        int i = facilityCategory == null ? -1 : b.a[facilityCategory.ordinal()];
        if (i == 1) {
            return R$drawable.icon_attraction_01;
        }
        if (i == 2) {
            return R$drawable.icon_character_greeting_01;
        }
        if (i == 3) {
            return R$drawable.icon_showparade_01;
        }
        throw new IllegalStateException("Unknown PremierAccess facilityCategory: " + this);
    }

    @Override // P7.f
    /* JADX INFO: renamed from: ra, reason: from getter */
    public boolean getAllInclusive() {
        return this.allInclusive;
    }

    @Override // P7.c
    public boolean ta() {
        return U7.c.a.a(this);
    }

    @Override // U7.c
    /* JADX INFO: renamed from: vl, reason: from getter */
    public boolean getCanMultiAssign() {
        return this.canMultiAssign;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: ya, reason: from getter */
    public int getUseTimeTitle() {
        return this.useTimeTitle;
    }

    public /* synthetic */ f(Date date, Date date2, Date date3, P7.a aVar, String str, List list, String str2, EnumC0719l enumC0719l, Integer num, EnumC0716j0 enumC0716j0, Date date4, Date date5, Date date6, Integer num2, Integer num3, Integer num4, String str3, String str4, String str5, String str6, String str7, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? new Date() : date, (i & 2) != 0 ? new Date() : date2, (i & 4) != 0 ? new Date() : date3, aVar, (i & 16) != 0 ? null : str, (i & 32) != 0 ? q.k() : list, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? null : enumC0719l, (i & 256) != 0 ? Integer.valueOf(R$raw.dpa_logo_icon_anm) : num, (i & 512) != 0 ? null : enumC0716j0, (i & 1024) != 0 ? null : date4, (i & 2048) != 0 ? null : date5, (i & 4096) != 0 ? null : date6, (i & 8192) != 0 ? null : num2, (i & 16384) != 0 ? null : num3, (32768 & i) != 0 ? null : num4, (65536 & i) != 0 ? null : str3, (131072 & i) != 0 ? null : str4, (262144 & i) != 0 ? null : str5, (524288 & i) != 0 ? null : str6, (i & 1048576) != 0 ? null : str7);
    }
}
