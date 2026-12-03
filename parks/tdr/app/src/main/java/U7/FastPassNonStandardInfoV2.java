package U7;

import O7.EnumC0716j0;
import O7.EnumC0719l;
import O7.EnumC0724p;
import O7.N;
import android.content.Context;
import io.realm.W;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import ya.b1;

/* JADX INFO: renamed from: U7.o, reason: from toString */
/* JADX INFO: compiled from: FastPassNonStandardInfoV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0086\b\u0018\u0000  \u00012\u00020\u0001:\u0001'B³\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010/\u001a\u0004\b+\u00100R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b2\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b3\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b5\u00106R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f8\u0006¢\u0006\f\n\u0004\b;\u00108\u001a\u0004\b'\u0010:R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010 R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b?\u0010=\u001a\u0004\b-\u0010 R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b7\u0010BR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bG\u0010=\u001a\u0004\b1\u0010 R\"\u0010L\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bH\u0010=\u001a\u0004\bI\u0010 \"\u0004\bJ\u0010KR\"\u0010S\u001a\u00020\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010W\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bT\u0010=\u001a\u0004\bU\u0010 \"\u0004\bV\u0010KR(\u0010`\u001a\b\u0012\u0004\u0012\u00020Y0X8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010d\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\ba\u0010=\u001a\u0004\bb\u0010 \"\u0004\bc\u0010KR\"\u0010h\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\be\u0010=\u001a\u0004\bf\u0010 \"\u0004\bg\u0010KR\"\u0010m\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bi\u0010(\u001a\u0004\bj\u0010*\"\u0004\bk\u0010lR\"\u0010q\u001a\u00020\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bn\u0010N\u001a\u0004\bo\u0010P\"\u0004\bp\u0010RR\"\u0010u\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\br\u0010=\u001a\u0004\bs\u0010 \"\u0004\bt\u0010KR$\u0010y\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bv\u0010=\u001a\u0004\bw\u0010 \"\u0004\bx\u0010KR$\u0010}\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bz\u0010=\u001a\u0004\b{\u0010 \"\u0004\b|\u0010KR$\u0010\u0081\u0001\u001a\u00020\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0013\n\u0004\b~\u0010N\u001a\u0004\b\u007f\u0010P\"\u0005\b\u0080\u0001\u0010RR*\u0010\u0089\u0001\u001a\u00030\u0082\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R&\u0010\u008d\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010=\u001a\u0005\b\u008b\u0001\u0010 \"\u0005\b\u008c\u0001\u0010KR\u001f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u008e\u0001\u00104\u001a\u0005\b\u008f\u0001\u00106R\u001d\u0010\u0093\u0001\u001a\u00020\u00148\u0016X\u0096D¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010N\u001a\u0005\b\u0092\u0001\u0010PR\u001f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\n8\u0016X\u0097\u0004¢\u0006\u000e\n\u0005\b\u0094\u0001\u00104\u001a\u0005\b\u0095\u0001\u00106R)\u0010\u009b\u0001\u001a\u00020\n2\u0007\u0010\u0097\u0001\u001a\u00020\n8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u0098\u0001\u0010\"\"\u0006\b\u0099\u0001\u0010\u009a\u0001R(\u0010\u009d\u0001\u001a\u00020\n2\u0007\u0010\u0097\u0001\u001a\u00020\n8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0004\bL\u0010\"\"\u0006\b\u009c\u0001\u0010\u009a\u0001R\u0016\u0010\u009f\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010P¨\u0006¡\u0001"}, d2 = {"LU7/o;", "LU7/c;", "Ljava/util/Date;", "startDateTime", "endDateTime", "operationalDate", "LO7/p;", "fastPassNonStandardType", "returnStartDate", "returnEndDate", "", "usesAllowed", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardEntitlementV3;", "entitlements", "LP7/a;", "availableFacilityList", "", "caution", "imageUrl", "", "isShowStartTime", "LO7/l;", "facilityCategory", "refundHtmlText", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;LO7/p;Ljava/util/Date;Ljava/util/Date;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LO7/l;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "d", "(Landroid/content/Context;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "O8", "()Ljava/util/Date;", "b", "ge", "c", "getOperationalDate", "LO7/p;", "()LO7/p;", "e", "g", "f", "Ljava/lang/Integer;", "getUsesAllowed", "()Ljava/lang/Integer;", "h", "Ljava/util/List;", "Pe", "()Ljava/util/List;", "i", "j", "Ljava/lang/String;", "c4", "k", "l", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "m", "LO7/l;", "a6", "()LO7/l;", "n", "o", "getId", "setId", "(Ljava/lang/String;)V", "id", "p", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "owner", "q", "e9", "setUrl", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "r", "Lio/realm/W;", "getDisplayDates", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "displayDates", "s", "L9", "setReceiptNo", "receiptNo", "t", "getReservationNo", "setReservationNo", "reservationNo", "u", "getReceiptDatetime", "setReceiptDatetime", "(Ljava/util/Date;)V", "receiptDatetime", "v", "ra", "setAllInclusive", "allInclusive", "w", "Ok", "setMapId", "mapId", "x", "getLatitude", "setLatitude", "latitude", "y", "getLongitude", "setLongitude", "longitude", "z", "m5", "setInsideMap", "insideMap", "LO7/N;", "A", "LO7/N;", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "B", "getTitle", "setTitle", "title", "C", "Ra", "contentNotificationTime", "D", "gc", "isShowNextTime", "E", "Rl", "ticketIconImageRes", "value", "ne", "setIconRes", "(I)V", "iconRes", "setSelectedIconRes", "selectedIconRes", "vl", "canMultiAssign", "F", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FastPassNonStandardInfoV2 implements c {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private N parkType;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final Integer contentNotificationTime;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final boolean isShowNextTime;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final Integer ticketIconImageRes;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Date startDateTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Date endDateTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Date operationalDate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final EnumC0724p fastPassNonStandardType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final Date returnStartDate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final Date returnEndDate;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final Integer usesAllowed;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final List<FastPassNonStandardEntitlementV3> entitlements;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final List<P7.a> availableFacilityList;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final String caution;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final String imageUrl;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final Boolean isShowStartTime;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final EnumC0719l facilityCategory;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final String refundHtmlText;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean owner;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private String url;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private W<RealmString> displayDates;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private String receiptNo;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private String reservationNo;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private Date receiptDatetime;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private boolean allInclusive;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: U7.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastPassNonStandardInfoV2.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LU7/o$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "fastPassNonStandard", "", "LP7/a;", "availableFacilityList", "LU7/o;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;Ljava/util/List;)LU7/o;", "facility", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;LP7/a;)LU7/o;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final FastPassNonStandardInfoV2 a(FastPassNonStandardV3 fastPassNonStandard, List<? extends P7.a> availableFacilityList) {
            kotlin.jvm.internal.t.f(fastPassNonStandard, "fastPassNonStandard");
            kotlin.jvm.internal.t.f(availableFacilityList, "availableFacilityList");
            EnumC0724p enumC0724pIn = fastPassNonStandard.in();
            Date dateO8 = fastPassNonStandard.O8();
            Date dateGe = fastPassNonStandard.ge();
            Date dateHn = fastPassNonStandard.hn();
            Date dateHn2 = fastPassNonStandard.hn();
            Date dateGn = fastPassNonStandard.gn();
            int iJn = fastPassNonStandard.jn();
            return new FastPassNonStandardInfoV2(dateO8, dateGe, dateHn, enumC0724pIn, dateHn2, dateGn, Integer.valueOf(iJn), kotlin.collections.q.c1(fastPassNonStandard.cn()), availableFacilityList, fastPassNonStandard.c4(), fastPassNonStandard.en(), fastPassNonStandard.kn(), null, fastPassNonStandard.fn(), 4096, null);
        }

        public final FastPassNonStandardInfoV2 b(FastPassNonStandardV3 fastPassNonStandard, P7.a facility) {
            kotlin.jvm.internal.t.f(fastPassNonStandard, "fastPassNonStandard");
            kotlin.jvm.internal.t.f(facility, "facility");
            EnumC0724p enumC0724pIn = fastPassNonStandard.in();
            Date dateO8 = fastPassNonStandard.O8();
            Date dateGe = fastPassNonStandard.ge();
            Date dateHn = fastPassNonStandard.hn();
            Date dateHn2 = fastPassNonStandard.hn();
            Date dateGn = fastPassNonStandard.gn();
            int iJn = fastPassNonStandard.jn();
            return new FastPassNonStandardInfoV2(dateO8, dateGe, dateHn, enumC0724pIn, dateHn2, dateGn, Integer.valueOf(iJn), kotlin.collections.q.c1(fastPassNonStandard.cn()), kotlin.collections.q.e(facility), fastPassNonStandard.c4(), fastPassNonStandard.en(), fastPassNonStandard.kn(), null, fastPassNonStandard.fn(), 4096, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: U7.o$b */
    /* JADX INFO: compiled from: FastPassNonStandardInfoV2.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC0724p.values().length];
            try {
                iArr[EnumC0724p.DAS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0724p.RDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0724p.LRT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0724p.ENTRY_REQUEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC0724p.RECOVERY_STANDBY_PASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC0724p.RECOVERY_FASTPASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC0724p.RECOVERY_PRIORITY_PASS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public FastPassNonStandardInfoV2() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    @Override // U7.c
    /* JADX INFO: renamed from: B4 */
    public Integer getShowRunningTime() {
        return c.a.d(this);
    }

    @Override // U7.c
    /* JADX INFO: renamed from: E4 */
    public String getShowPlaceName() {
        return c.a.c(this);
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
    public List<FastPassNonStandardEntitlementV3> Pe() {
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

    public final List<P7.a> a() {
        return this.availableFacilityList;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: a6, reason: from getter */
    public EnumC0719l getFacilityCategory() {
        return this.facilityCategory;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EnumC0724p getFastPassNonStandardType() {
        return this.fastPassNonStandardType;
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
        kotlin.jvm.internal.t.f(context, "context");
        EnumC0724p enumC0724p = this.fastPassNonStandardType;
        switch (enumC0724p == null ? -1 : b.a[enumC0724p.ordinal()]) {
            case 1:
                String string = context.getString(R$string.label_next_fastpass_das_notification_message);
                kotlin.jvm.internal.t.e(string, "getString(...)");
                return string;
            case 2:
                String string2 = context.getString(R$string.label_next_fastpass_rds_notification_message);
                kotlin.jvm.internal.t.e(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = context.getString(R$string.label_next_fastpass_lrt_notification_message);
                kotlin.jvm.internal.t.e(string3, "getString(...)");
                return string3;
            case 4:
            case 5:
                String string4 = context.getString(R$string.label_next_standby_pass_non_standard_notification_message);
                kotlin.jvm.internal.t.e(string4, "getString(...)");
                return string4;
            case 6:
            case 7:
                String string5 = context.getString(R$string.label_next_priority_pass_notification_message_attraction);
                kotlin.jvm.internal.t.e(string5, "getString(...)");
                return string5;
            default:
                String string6 = context.getString(R$string.label_next_standby_pass_non_standard_notification_message);
                kotlin.jvm.internal.t.e(string6, "getString(...)");
                return string6;
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getRefundHtmlText() {
        return this.refundHtmlText;
    }

    @Override // P7.e
    /* JADX INFO: renamed from: e9, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassNonStandardInfoV2)) {
            return false;
        }
        FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) other;
        return kotlin.jvm.internal.t.a(this.startDateTime, fastPassNonStandardInfoV2.startDateTime) && kotlin.jvm.internal.t.a(this.endDateTime, fastPassNonStandardInfoV2.endDateTime) && kotlin.jvm.internal.t.a(this.operationalDate, fastPassNonStandardInfoV2.operationalDate) && this.fastPassNonStandardType == fastPassNonStandardInfoV2.fastPassNonStandardType && kotlin.jvm.internal.t.a(this.returnStartDate, fastPassNonStandardInfoV2.returnStartDate) && kotlin.jvm.internal.t.a(this.returnEndDate, fastPassNonStandardInfoV2.returnEndDate) && kotlin.jvm.internal.t.a(this.usesAllowed, fastPassNonStandardInfoV2.usesAllowed) && kotlin.jvm.internal.t.a(this.entitlements, fastPassNonStandardInfoV2.entitlements) && kotlin.jvm.internal.t.a(this.availableFacilityList, fastPassNonStandardInfoV2.availableFacilityList) && kotlin.jvm.internal.t.a(this.caution, fastPassNonStandardInfoV2.caution) && kotlin.jvm.internal.t.a(this.imageUrl, fastPassNonStandardInfoV2.imageUrl) && kotlin.jvm.internal.t.a(this.isShowStartTime, fastPassNonStandardInfoV2.isShowStartTime) && this.facilityCategory == fastPassNonStandardInfoV2.facilityCategory && kotlin.jvm.internal.t.a(this.refundHtmlText, fastPassNonStandardInfoV2.refundHtmlText);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Date getReturnEndDate() {
        return this.returnEndDate;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: ff */
    public EnumC0716j0 getSeatType() {
        return c.a.b(this);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Date getReturnStartDate() {
        return this.returnStartDate;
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
    public final Boolean getIsShowStartTime() {
        return this.isShowStartTime;
    }

    public int hashCode() {
        int iHashCode = ((this.startDateTime.hashCode() * 31) + this.endDateTime.hashCode()) * 31;
        Date date = this.operationalDate;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        EnumC0724p enumC0724p = this.fastPassNonStandardType;
        int iHashCode3 = (iHashCode2 + (enumC0724p == null ? 0 : enumC0724p.hashCode())) * 31;
        Date date2 = this.returnStartDate;
        int iHashCode4 = (iHashCode3 + (date2 == null ? 0 : date2.hashCode())) * 31;
        Date date3 = this.returnEndDate;
        int iHashCode5 = (iHashCode4 + (date3 == null ? 0 : date3.hashCode())) * 31;
        Integer num = this.usesAllowed;
        int iHashCode6 = (((((iHashCode5 + (num == null ? 0 : num.hashCode())) * 31) + this.entitlements.hashCode()) * 31) + this.availableFacilityList.hashCode()) * 31;
        String str = this.caution;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageUrl;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isShowStartTime;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        EnumC0719l enumC0719l = this.facilityCategory;
        int iHashCode10 = (iHashCode9 + (enumC0719l == null ? 0 : enumC0719l.hashCode())) * 31;
        String str3 = this.refundHtmlText;
        return iHashCode10 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // P7.c
    /* JADX INFO: renamed from: id */
    public int getSelectedIconRes() {
        return R$drawable.icon_attraction_02;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: m5, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: ne */
    public int getIconRes() {
        return R$drawable.icon_attraction_01;
    }

    @Override // P7.f
    /* JADX INFO: renamed from: ra, reason: from getter */
    public boolean getAllInclusive() {
        return this.allInclusive;
    }

    @Override // P7.c
    public boolean ta() {
        return c.a.a(this);
    }

    public String toString() {
        return "FastPassNonStandardInfoV2(startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", operationalDate=" + this.operationalDate + ", fastPassNonStandardType=" + this.fastPassNonStandardType + ", returnStartDate=" + this.returnStartDate + ", returnEndDate=" + this.returnEndDate + ", usesAllowed=" + this.usesAllowed + ", entitlements=" + this.entitlements + ", availableFacilityList=" + this.availableFacilityList + ", caution=" + this.caution + ", imageUrl=" + this.imageUrl + ", isShowStartTime=" + this.isShowStartTime + ", facilityCategory=" + this.facilityCategory + ", refundHtmlText=" + this.refundHtmlText + ")";
    }

    @Override // U7.c
    /* JADX INFO: renamed from: vl */
    public boolean getCanMultiAssign() {
        EnumC0724p enumC0724p = this.fastPassNonStandardType;
        return enumC0724p == EnumC0724p.FUTURE_FASTPASS || enumC0724p == EnumC0724p.FUTURE_PREMIER_ACCESS || enumC0724p == EnumC0724p.FUTURE_PREMIER_ACCESS_AND_REFUND;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: ya */
    public int getUseTimeTitle() {
        return c.a.e(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardInfoV2(Date date, Date date2, Date date3, EnumC0724p enumC0724p, Date date4, Date date5, Integer num, List<? extends FastPassNonStandardEntitlementV3> list, List<? extends P7.a> list2, String str, String str2, Boolean bool, EnumC0719l enumC0719l, String str3) {
        String name;
        N parkType;
        kotlin.jvm.internal.t.f(date, "startDateTime");
        kotlin.jvm.internal.t.f(date2, "endDateTime");
        kotlin.jvm.internal.t.f(list, "entitlements");
        kotlin.jvm.internal.t.f(list2, "availableFacilityList");
        this.startDateTime = date;
        this.endDateTime = date2;
        this.operationalDate = date3;
        this.fastPassNonStandardType = enumC0724p;
        this.returnStartDate = date4;
        this.returnEndDate = date5;
        this.usesAllowed = num;
        this.entitlements = list;
        this.availableFacilityList = list2;
        this.caution = str;
        this.imageUrl = str2;
        this.isShowStartTime = bool;
        this.facilityCategory = enumC0719l;
        this.refundHtmlText = str3;
        String str4 = "";
        this.id = "";
        this.displayDates = new W<>();
        this.receiptNo = "";
        this.reservationNo = "";
        this.receiptDatetime = new Date(0L);
        FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = (FastPassNonStandardEntitlementV3) kotlin.collections.q.o0(Pe(), 0);
        this.mapId = (fastPassNonStandardEntitlementV3 != null ? fastPassNonStandardEntitlementV3.getEntitlementId() : null) + "FASTPASS_NONSTANDARD";
        P7.a aVar = (P7.a) kotlin.collections.q.o0(list2, 0);
        this.latitude = aVar != null ? aVar.getLatitude() : null;
        P7.a aVar2 = (P7.a) kotlin.collections.q.o0(list2, 0);
        this.longitude = aVar2 != null ? aVar2.getLongitude() : null;
        P7.a aVar3 = (P7.a) kotlin.collections.q.o0(list2, 0);
        this.insideMap = aVar3 != null ? aVar3.getInsideMap() : false;
        P7.a aVar4 = (P7.a) kotlin.collections.q.o0(list2, 0);
        this.parkType = (aVar4 == null || (parkType = aVar4.getParkType()) == null) ? N.TDL : parkType;
        P7.a aVar5 = (P7.a) kotlin.collections.q.o0(list2, 0);
        if (aVar5 != null && (name = aVar5.getName()) != null) {
            str4 = name;
        }
        this.title = str4;
        this.contentNotificationTime = ya.z.z(this) ? Integer.valueOf(b1.f.b()) : null;
    }

    public /* synthetic */ FastPassNonStandardInfoV2(Date date, Date date2, Date date3, EnumC0724p enumC0724p, Date date4, Date date5, Integer num, List list, List list2, String str, String str2, Boolean bool, EnumC0719l enumC0719l, String str3, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? new Date() : date, (i & 2) != 0 ? new Date() : date2, (i & 4) != 0 ? null : date3, (i & 8) != 0 ? null : enumC0724p, (i & 16) != 0 ? null : date4, (i & 32) != 0 ? null : date5, (i & 64) != 0 ? null : num, (i & 128) != 0 ? kotlin.collections.q.k() : list, (i & 256) != 0 ? kotlin.collections.q.k() : list2, (i & 512) != 0 ? null : str, (i & 1024) != 0 ? null : str2, (i & 2048) != 0 ? null : bool, (i & 4096) != 0 ? null : enumC0719l, (i & 8192) != 0 ? null : str3);
    }
}
