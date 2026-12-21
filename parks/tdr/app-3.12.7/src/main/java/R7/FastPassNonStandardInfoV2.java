package R7;

import L7.EnumC1448j0;
import L7.EnumC1451l;
import L7.EnumC1456p;
import L7.N;
import android.content.Context;
import io.realm.W;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.A;
import p311xa.d1;

/* JADX INFO: renamed from: R7.o, reason: from toString */
/* JADX INFO: compiled from: FastPassNonStandardInfoV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b \b\u0086\b\u0018\u0000 ¡\u00012\u00020\u0001:\u0001'B³\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010/\u001a\u0004\b+\u00100R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b2\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b3\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b5\u00106R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f8\u0006¢\u0006\f\n\u0004\b;\u00108\u001a\u0004\b'\u0010:R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010 R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b?\u0010=\u001a\u0004\b-\u0010 R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b7\u0010BR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bG\u0010=\u001a\u0004\b1\u0010 R\"\u0010L\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bH\u0010=\u001a\u0004\bI\u0010 \"\u0004\bJ\u0010KR\"\u0010S\u001a\u00020\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010W\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bT\u0010=\u001a\u0004\bU\u0010 \"\u0004\bV\u0010KR(\u0010`\u001a\b\u0012\u0004\u0012\u00020Y0X8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010d\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\ba\u0010=\u001a\u0004\bb\u0010 \"\u0004\bc\u0010KR\"\u0010h\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\be\u0010=\u001a\u0004\bf\u0010 \"\u0004\bg\u0010KR\"\u0010m\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bi\u0010(\u001a\u0004\bj\u0010*\"\u0004\bk\u0010lR\"\u0010q\u001a\u00020\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bn\u0010N\u001a\u0004\bo\u0010P\"\u0004\bp\u0010RR\"\u0010u\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\br\u0010=\u001a\u0004\bs\u0010 \"\u0004\bt\u0010KR$\u0010y\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bv\u0010=\u001a\u0004\bw\u0010 \"\u0004\bx\u0010KR$\u0010}\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bz\u0010=\u001a\u0004\b{\u0010 \"\u0004\b|\u0010KR$\u0010\u0081\u0001\u001a\u00020\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0013\n\u0004\b~\u0010N\u001a\u0004\b\u007f\u0010P\"\u0005\b\u0080\u0001\u0010RR*\u0010\u0089\u0001\u001a\u00030\u0082\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R&\u0010\u008d\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010=\u001a\u0005\b\u008b\u0001\u0010 \"\u0005\b\u008c\u0001\u0010KR\u001f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u008e\u0001\u00104\u001a\u0005\b\u008f\u0001\u00106R\u001d\u0010\u0093\u0001\u001a\u00020\u00148\u0016X\u0096D¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010N\u001a\u0005\b\u0092\u0001\u0010PR\u001f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\n8\u0016X\u0097\u0004¢\u0006\u000e\n\u0005\b\u0094\u0001\u00104\u001a\u0005\b\u0095\u0001\u00106R)\u0010\u009b\u0001\u001a\u00020\n2\u0007\u0010\u0097\u0001\u001a\u00020\n8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u0098\u0001\u0010\"\"\u0006\b\u0099\u0001\u0010\u009a\u0001R)\u0010\u009e\u0001\u001a\u00020\n2\u0007\u0010\u0097\u0001\u001a\u00020\n8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u009c\u0001\u0010\"\"\u0006\b\u009d\u0001\u0010\u009a\u0001R\u0016\u0010 \u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010P¨\u0006¢\u0001"}, d2 = {"LR7/o;", "LR7/c;", "Ljava/util/Date;", "startDateTime", "endDateTime", "operationalDate", "LL7/p;", "fastPassNonStandardType", "returnStartDate", "returnEndDate", "", "usesAllowed", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardEntitlementV3;", "entitlements", "LM7/a;", "availableFacilityList", "", "caution", "imageUrl", "", "isShowStartTime", "LL7/l;", "facilityCategory", "refundHtmlText", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;LL7/p;Ljava/util/Date;Ljava/util/Date;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LL7/l;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "d", "(Landroid/content/Context;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "S8", "()Ljava/util/Date;", "b", "ue", "c", "getOperationalDate", "LL7/p;", "()LL7/p;", "e", "g", "f", "Ljava/lang/Integer;", "getUsesAllowed", "()Ljava/lang/Integer;", "h", "Ljava/util/List;", "ff", "()Ljava/util/List;", "i", "j", "Ljava/lang/String;", "c4", "k", "l", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "m", "LL7/l;", "a6", "()LL7/l;", "n", "o", "getId", "setId", "(Ljava/lang/String;)V", "id", "p", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "owner", "q", "i9", "setUrl", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "r", "Lio/realm/W;", "getDisplayDates", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "displayDates", "s", "S9", "setReceiptNo", "receiptNo", "t", "getReservationNo", "setReservationNo", "reservationNo", "u", "getReceiptDatetime", "setReceiptDatetime", "(Ljava/util/Date;)V", "receiptDatetime", "v", "za", "setAllInclusive", "allInclusive", "w", "pl", "setMapId", "mapId", "x", "getLatitude", "setLatitude", "latitude", "y", "getLongitude", "setLongitude", "longitude", "z", "m5", "setInsideMap", "insideMap", "LL7/N;", "A", "LL7/N;", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "B", "getTitle", "setTitle", "title", "C", "bb", "contentNotificationTime", "D", "sc", "isShowNextTime", "E", "um", "ticketIconImageRes", "value", "Ce", "setIconRes", "(I)V", "iconRes", "wd", "setSelectedIconRes", "selectedIconRes", "Yl", "canMultiAssign", "F", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FastPassNonStandardInfoV2 implements c {

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private N parkType;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final Integer contentNotificationTime;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final boolean isShowNextTime;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final Integer ticketIconImageRes;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date startDateTime;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date endDateTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date operationalDate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final EnumC1456p fastPassNonStandardType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date returnStartDate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date returnEndDate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer usesAllowed;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<FastPassNonStandardEntitlementV3> entitlements;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<M7.a> availableFacilityList;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final String caution;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final String imageUrl;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean isShowStartTime;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final EnumC1451l facilityCategory;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final String refundHtmlText;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean owner;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private String url;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private W<RealmString> displayDates;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private String receiptNo;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private String reservationNo;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private Date receiptDatetime;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean allInclusive;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: R7.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastPassNonStandardInfoV2.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LR7/o$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "fastPassNonStandard", "", "LM7/a;", "availableFacilityList", "LR7/o;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;Ljava/util/List;)LR7/o;", "facility", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;LM7/a;)LR7/o;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final FastPassNonStandardInfoV2 a(FastPassNonStandardV3 fastPassNonStandard, List<? extends M7.a> availableFacilityList) {
            C4448t.f(fastPassNonStandard, "fastPassNonStandard");
            C4448t.f(availableFacilityList, "availableFacilityList");
            EnumC1456p enumC1456pOn = fastPassNonStandard.On();
            Date dateS8 = fastPassNonStandard.S8();
            Date dateUe = fastPassNonStandard.ue();
            Date dateNn = fastPassNonStandard.Nn();
            Date dateNn2 = fastPassNonStandard.Nn();
            Date dateMn = fastPassNonStandard.Mn();
            int iPn = fastPassNonStandard.Pn();
            return new FastPassNonStandardInfoV2(dateS8, dateUe, dateNn, enumC1456pOn, dateNn2, dateMn, Integer.valueOf(iPn), C4423q.c1(fastPassNonStandard.In()), availableFacilityList, fastPassNonStandard.c4(), fastPassNonStandard.Kn(), fastPassNonStandard.Qn(), null, fastPassNonStandard.Ln(), 4096, null);
        }

        public final FastPassNonStandardInfoV2 b(FastPassNonStandardV3 fastPassNonStandard, M7.a facility) {
            C4448t.f(fastPassNonStandard, "fastPassNonStandard");
            C4448t.f(facility, "facility");
            EnumC1456p enumC1456pOn = fastPassNonStandard.On();
            Date dateS8 = fastPassNonStandard.S8();
            Date dateUe = fastPassNonStandard.ue();
            Date dateNn = fastPassNonStandard.Nn();
            Date dateNn2 = fastPassNonStandard.Nn();
            Date dateMn = fastPassNonStandard.Mn();
            int iPn = fastPassNonStandard.Pn();
            return new FastPassNonStandardInfoV2(dateS8, dateUe, dateNn, enumC1456pOn, dateNn2, dateMn, Integer.valueOf(iPn), C4423q.c1(fastPassNonStandard.In()), C4423q.e(facility), fastPassNonStandard.c4(), fastPassNonStandard.Kn(), fastPassNonStandard.Qn(), null, fastPassNonStandard.Ln(), 4096, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: R7.o$b */
    /* JADX INFO: compiled from: FastPassNonStandardInfoV2.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10633a;

        static {
            int[] iArr = new int[EnumC1456p.values().length];
            try {
                iArr[EnumC1456p.DAS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1456p.RDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1456p.LRT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1456p.ENTRY_REQUEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_STANDBY_PASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_FASTPASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_PRIORITY_PASS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f10633a = iArr;
        }
    }

    public FastPassNonStandardInfoV2() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    @Override // R7.c
    /* JADX INFO: renamed from: B4 */
    public Integer getShowRunningTime() {
        return c.a.d(this);
    }

    @Override // M7.c
    public boolean Ba() {
        return c.a.a(this);
    }

    @Override // M7.c
    /* JADX INFO: renamed from: Ce */
    public int getIconRes() {
        return R$drawable.icon_attraction_01;
    }

    @Override // R7.c
    /* JADX INFO: renamed from: E4 */
    public String getShowPlaceName() {
        return c.a.c(this);
    }

    @Override // R7.c
    /* JADX INFO: renamed from: Ha */
    public int getUseTimeTitle() {
        return c.a.e(this);
    }

    @Override // M7.c
    /* JADX INFO: renamed from: K6, reason: from getter */
    public N getParkType() {
        return this.parkType;
    }

    @Override // R7.c
    /* JADX INFO: renamed from: S8, reason: from getter */
    public Date getStartDateTime() {
        return this.startDateTime;
    }

    @Override // M7.f
    /* JADX INFO: renamed from: S9, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    @Override // R7.c
    /* JADX INFO: renamed from: Yl */
    public boolean getCanMultiAssign() {
        EnumC1456p enumC1456p = this.fastPassNonStandardType;
        return enumC1456p == EnumC1456p.FUTURE_FASTPASS || enumC1456p == EnumC1456p.FUTURE_PREMIER_ACCESS || enumC1456p == EnumC1456p.FUTURE_PREMIER_ACCESS_AND_REFUND;
    }

    public final List<M7.a> a() {
        return this.availableFacilityList;
    }

    @Override // R7.c
    /* JADX INFO: renamed from: a6, reason: from getter */
    public EnumC1451l getFacilityCategory() {
        return this.facilityCategory;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EnumC1456p getFastPassNonStandardType() {
        return this.fastPassNonStandardType;
    }

    @Override // R7.c
    /* JADX INFO: renamed from: bb, reason: from getter */
    public Integer getContentNotificationTime() {
        return this.contentNotificationTime;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Override // R7.c
    /* JADX INFO: renamed from: c4, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public String d(Context context) {
        C4448t.f(context, "context");
        EnumC1456p enumC1456p = this.fastPassNonStandardType;
        switch (enumC1456p == null ? -1 : b.f10633a[enumC1456p.ordinal()]) {
            case 1:
                String string = context.getString(R$string.label_next_fastpass_das_notification_message);
                C4448t.e(string, "getString(...)");
                return string;
            case 2:
                String string2 = context.getString(R$string.label_next_fastpass_rds_notification_message);
                C4448t.e(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = context.getString(R$string.label_next_fastpass_lrt_notification_message);
                C4448t.e(string3, "getString(...)");
                return string3;
            case 4:
            case 5:
                String string4 = context.getString(R$string.label_next_standby_pass_non_standard_notification_message);
                C4448t.e(string4, "getString(...)");
                return string4;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                String string5 = context.getString(R$string.label_next_priority_pass_notification_message_attraction);
                C4448t.e(string5, "getString(...)");
                return string5;
            default:
                String string6 = context.getString(R$string.label_next_standby_pass_non_standard_notification_message);
                C4448t.e(string6, "getString(...)");
                return string6;
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getRefundHtmlText() {
        return this.refundHtmlText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassNonStandardInfoV2)) {
            return false;
        }
        FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) other;
        return C4448t.a(this.startDateTime, fastPassNonStandardInfoV2.startDateTime) && C4448t.a(this.endDateTime, fastPassNonStandardInfoV2.endDateTime) && C4448t.a(this.operationalDate, fastPassNonStandardInfoV2.operationalDate) && this.fastPassNonStandardType == fastPassNonStandardInfoV2.fastPassNonStandardType && C4448t.a(this.returnStartDate, fastPassNonStandardInfoV2.returnStartDate) && C4448t.a(this.returnEndDate, fastPassNonStandardInfoV2.returnEndDate) && C4448t.a(this.usesAllowed, fastPassNonStandardInfoV2.usesAllowed) && C4448t.a(this.entitlements, fastPassNonStandardInfoV2.entitlements) && C4448t.a(this.availableFacilityList, fastPassNonStandardInfoV2.availableFacilityList) && C4448t.a(this.caution, fastPassNonStandardInfoV2.caution) && C4448t.a(this.imageUrl, fastPassNonStandardInfoV2.imageUrl) && C4448t.a(this.isShowStartTime, fastPassNonStandardInfoV2.isShowStartTime) && this.facilityCategory == fastPassNonStandardInfoV2.facilityCategory && C4448t.a(this.refundHtmlText, fastPassNonStandardInfoV2.refundHtmlText);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Date getReturnEndDate() {
        return this.returnEndDate;
    }

    @Override // R7.c
    public List<FastPassNonStandardEntitlementV3> ff() {
        return this.entitlements;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Date getReturnStartDate() {
        return this.returnStartDate;
    }

    @Override // M7.e
    public String getId() {
        return this.id;
    }

    @Override // M7.c
    public String getLatitude() {
        return this.latitude;
    }

    @Override // M7.c
    public String getLongitude() {
        return this.longitude;
    }

    @Override // M7.e
    public boolean getOwner() {
        return this.owner;
    }

    @Override // M7.c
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
        EnumC1456p enumC1456p = this.fastPassNonStandardType;
        int iHashCode3 = (iHashCode2 + (enumC1456p == null ? 0 : enumC1456p.hashCode())) * 31;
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
        EnumC1451l enumC1451l = this.facilityCategory;
        int iHashCode10 = (iHashCode9 + (enumC1451l == null ? 0 : enumC1451l.hashCode())) * 31;
        String str3 = this.refundHtmlText;
        return iHashCode10 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // M7.e
    /* JADX INFO: renamed from: i9, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: m5, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: pl, reason: from getter */
    public String getMapId() {
        return this.mapId;
    }

    @Override // R7.c
    /* JADX INFO: renamed from: sc, reason: from getter */
    public boolean getIsShowNextTime() {
        return this.isShowNextTime;
    }

    public String toString() {
        return "FastPassNonStandardInfoV2(startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", operationalDate=" + this.operationalDate + ", fastPassNonStandardType=" + this.fastPassNonStandardType + ", returnStartDate=" + this.returnStartDate + ", returnEndDate=" + this.returnEndDate + ", usesAllowed=" + this.usesAllowed + ", entitlements=" + this.entitlements + ", availableFacilityList=" + this.availableFacilityList + ", caution=" + this.caution + ", imageUrl=" + this.imageUrl + ", isShowStartTime=" + this.isShowStartTime + ", facilityCategory=" + this.facilityCategory + ", refundHtmlText=" + this.refundHtmlText + ")";
    }

    @Override // R7.c
    /* JADX INFO: renamed from: ue, reason: from getter */
    public Date getEndDateTime() {
        return this.endDateTime;
    }

    @Override // R7.c
    /* JADX INFO: renamed from: um, reason: from getter */
    public Integer getTicketIconImageRes() {
        return this.ticketIconImageRes;
    }

    @Override // R7.c
    /* JADX INFO: renamed from: vf */
    public EnumC1448j0 getSeatType() {
        return c.a.b(this);
    }

    @Override // M7.c
    /* JADX INFO: renamed from: wd */
    public int getSelectedIconRes() {
        return R$drawable.icon_attraction_02;
    }

    @Override // M7.f
    /* JADX INFO: renamed from: za, reason: from getter */
    public boolean getAllInclusive() {
        return this.allInclusive;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardInfoV2(Date startDateTime, Date endDateTime, Date date, EnumC1456p enumC1456p, Date date2, Date date3, Integer num, List<? extends FastPassNonStandardEntitlementV3> entitlements, List<? extends M7.a> availableFacilityList, String str, String str2, Boolean bool, EnumC1451l enumC1451l, String str3) {
        String name;
        N parkType;
        C4448t.f(startDateTime, "startDateTime");
        C4448t.f(endDateTime, "endDateTime");
        C4448t.f(entitlements, "entitlements");
        C4448t.f(availableFacilityList, "availableFacilityList");
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.operationalDate = date;
        this.fastPassNonStandardType = enumC1456p;
        this.returnStartDate = date2;
        this.returnEndDate = date3;
        this.usesAllowed = num;
        this.entitlements = entitlements;
        this.availableFacilityList = availableFacilityList;
        this.caution = str;
        this.imageUrl = str2;
        this.isShowStartTime = bool;
        this.facilityCategory = enumC1451l;
        this.refundHtmlText = str3;
        String str4 = "";
        this.id = "";
        this.displayDates = new W<>();
        this.receiptNo = "";
        this.reservationNo = "";
        this.receiptDatetime = new Date(0L);
        FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = (FastPassNonStandardEntitlementV3) C4423q.o0(ff(), 0);
        this.mapId = (fastPassNonStandardEntitlementV3 != null ? fastPassNonStandardEntitlementV3.getEntitlementId() : null) + "FASTPASS_NONSTANDARD";
        M7.a aVar = (M7.a) C4423q.o0(availableFacilityList, 0);
        this.latitude = aVar != null ? aVar.getLatitude() : null;
        M7.a aVar2 = (M7.a) C4423q.o0(availableFacilityList, 0);
        this.longitude = aVar2 != null ? aVar2.getLongitude() : null;
        M7.a aVar3 = (M7.a) C4423q.o0(availableFacilityList, 0);
        this.insideMap = aVar3 != null ? aVar3.getInsideMap() : false;
        M7.a aVar4 = (M7.a) C4423q.o0(availableFacilityList, 0);
        this.parkType = (aVar4 == null || (parkType = aVar4.getParkType()) == null) ? N.TDL : parkType;
        M7.a aVar5 = (M7.a) C4423q.o0(availableFacilityList, 0);
        if (aVar5 != null && (name = aVar5.getName()) != null) {
            str4 = name;
        }
        this.title = str4;
        this.contentNotificationTime = A.z(this) ? Integer.valueOf(d1.NON_STANDARD.getTime()) : null;
    }

    public /* synthetic */ FastPassNonStandardInfoV2(Date date, Date date2, Date date3, EnumC1456p enumC1456p, Date date4, Date date5, Integer num, List list, List list2, String str, String str2, Boolean bool, EnumC1451l enumC1451l, String str3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new Date() : date, (i10 & 2) != 0 ? new Date() : date2, (i10 & 4) != 0 ? null : date3, (i10 & 8) != 0 ? null : enumC1456p, (i10 & 16) != 0 ? null : date4, (i10 & 32) != 0 ? null : date5, (i10 & 64) != 0 ? null : num, (i10 & 128) != 0 ? C4423q.k() : list, (i10 & 256) != 0 ? C4423q.k() : list2, (i10 & 512) != 0 ? null : str, (i10 & 1024) != 0 ? null : str2, (i10 & 2048) != 0 ? null : bool, (i10 & 4096) != 0 ? null : enumC1451l, (i10 & 8192) != 0 ? null : str3);
    }
}
