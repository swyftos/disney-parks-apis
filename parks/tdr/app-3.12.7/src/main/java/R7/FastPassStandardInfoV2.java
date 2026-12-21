package R7;

import L7.EnumC1448j0;
import L7.EnumC1451l;
import L7.N;
import android.content.Context;
import io.realm.W;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.d1;

/* JADX INFO: renamed from: R7.q, reason: from toString */
/* JADX INFO: compiled from: FastPassStandardInfoV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\b\u0018\u0000 \u0091\u00012\u00020\u0001:\u0001!Bm\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b'\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b!\u0010)R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0019R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b1\u0010+\u001a\u0004\b%\u0010\u0019R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\"\u0010>\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b:\u0010+\u001a\u0004\b;\u0010\u0019\"\u0004\b<\u0010=R\"\u0010E\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010I\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bF\u0010+\u001a\u0004\bG\u0010\u0019\"\u0004\bH\u0010=R(\u0010R\u001a\b\u0012\u0004\u0012\u00020K0J8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010V\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bS\u0010+\u001a\u0004\bT\u0010\u0019\"\u0004\bU\u0010=R\"\u0010Z\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bW\u0010+\u001a\u0004\bX\u0010\u0019\"\u0004\bY\u0010=R\"\u0010_\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b[\u0010\"\u001a\u0004\b\\\u0010$\"\u0004\b]\u0010^R\"\u0010c\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b`\u0010@\u001a\u0004\ba\u0010B\"\u0004\bb\u0010DR\"\u0010g\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bd\u0010+\u001a\u0004\be\u0010\u0019\"\u0004\bf\u0010=R$\u0010k\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bh\u0010+\u001a\u0004\bi\u0010\u0019\"\u0004\bj\u0010=R$\u0010o\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bl\u0010+\u001a\u0004\bm\u0010\u0019\"\u0004\bn\u0010=R\"\u0010s\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bp\u0010@\u001a\u0004\bq\u0010B\"\u0004\br\u0010DR\"\u0010{\u001a\u00020t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\"\u0010\u007f\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b|\u0010+\u001a\u0004\b}\u0010\u0019\"\u0004\b~\u0010=R\u001f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0080\u0001\u00107\u001a\u0005\b\u0081\u0001\u00109R\u001d\u0010\u0085\u0001\u001a\u00020\u001e8\u0016X\u0096D¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010@\u001a\u0005\b\u0084\u0001\u0010BR\u001d\u0010\u0088\u0001\u001a\u00020\u001e8\u0016X\u0096D¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010@\u001a\u0005\b\u0087\u0001\u0010BR)\u0010\u008d\u0001\u001a\u00020\u00102\u0007\u0010\u0089\u0001\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u008a\u0001\u0010\u001b\"\u0006\b\u008b\u0001\u0010\u008c\u0001R)\u0010\u0090\u0001\u001a\u00020\u00102\u0007\u0010\u0089\u0001\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u008e\u0001\u0010\u001b\"\u0006\b\u008f\u0001\u0010\u008c\u0001¨\u0006\u0092\u0001"}, d2 = {"LR7/q;", "LR7/c;", "Ljava/util/Date;", "startDateTime", "endDateTime", "operationalDate", "LM7/a;", "facility", "", "caution", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "entitlements", "imageUrl", "LL7/l;", "facilityCategory", "", "ticketIconImageRes", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;LM7/a;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;LL7/l;Ljava/lang/Integer;)V", "Landroid/content/Context;", "context", "c", "(Landroid/content/Context;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "S8", "()Ljava/util/Date;", "b", "ue", "d", "LM7/a;", "()LM7/a;", "e", "Ljava/lang/String;", "c4", "f", "Ljava/util/List;", "ff", "()Ljava/util/List;", "g", "h", "LL7/l;", "a6", "()LL7/l;", "i", "Ljava/lang/Integer;", "um", "()Ljava/lang/Integer;", "j", "getId", "setId", "(Ljava/lang/String;)V", "id", "k", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "owner", "l", "i9", "setUrl", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "m", "Lio/realm/W;", "getDisplayDates", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "displayDates", "n", "S9", "setReceiptNo", "receiptNo", "o", "getReservationNo", "setReservationNo", "reservationNo", "p", "getReceiptDatetime", "setReceiptDatetime", "(Ljava/util/Date;)V", "receiptDatetime", "q", "za", "setAllInclusive", "allInclusive", "r", "pl", "setMapId", "mapId", "s", "getLatitude", "setLatitude", "latitude", "t", "getLongitude", "setLongitude", "longitude", "u", "m5", "setInsideMap", "insideMap", "LL7/N;", "v", "LL7/N;", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "w", "getTitle", "setTitle", "title", "x", "bb", "contentNotificationTime", "y", "sc", "isShowNextTime", "z", "Yl", "canMultiAssign", "value", "Ce", "setIconRes", "(I)V", "iconRes", "wd", "setSelectedIconRes", "selectedIconRes", "A", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FastPassStandardInfoV2 implements c {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date startDateTime;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date endDateTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date operationalDate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final M7.a facility;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String caution;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<FastPassStandardEntitlementV2> entitlements;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String imageUrl;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final EnumC1451l facilityCategory;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer ticketIconImageRes;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean owner;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private String url;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private W<RealmString> displayDates;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private String receiptNo;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String reservationNo;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Date receiptDatetime;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean allInclusive;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private N parkType;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final Integer contentNotificationTime;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final boolean isShowNextTime;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final boolean canMultiAssign;

    /* JADX INFO: renamed from: R7.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastPassStandardInfoV2.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LR7/q$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "fastPassStandard", "LM7/a;", "facility", "LR7/q;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;LM7/a;)LR7/q;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final FastPassStandardInfoV2 a(FastPassStandardV2 fastPassStandard, M7.a facility) {
            C4448t.f(fastPassStandard, "fastPassStandard");
            if (facility == null) {
                return null;
            }
            if (!C4448t.a(fastPassStandard.a4(), facility.a4())) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            Date dateS8 = fastPassStandard.S8();
            Date dateUe = fastPassStandard.ue();
            Date dateJn = fastPassStandard.Jn();
            List listC1 = C4423q.c1(fastPassStandard.Hn());
            String strIn = fastPassStandard.In();
            String strC4 = fastPassStandard.c4();
            FastPassAvailableFacility fastPassAvailableFacilityFn = fastPassStandard.Fn();
            return new FastPassStandardInfoV2(dateS8, dateUe, dateJn, facility, strC4, listC1, strIn, fastPassAvailableFacilityFn != null ? fastPassAvailableFacilityFn.a6() : null, null, 256, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: R7.q$b */
    /* JADX INFO: compiled from: FastPassStandardInfoV2.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10673a;

        static {
            int[] iArr = new int[EnumC1451l.values().length];
            try {
                iArr[EnumC1451l.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1451l.GREETING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1451l.SHOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1451l.RESTAURANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f10673a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassStandardInfoV2(Date startDateTime, Date endDateTime, Date operationalDate, M7.a facility, String str, List<? extends FastPassStandardEntitlementV2> entitlements, String str2, EnumC1451l enumC1451l, Integer num) {
        C4448t.f(startDateTime, "startDateTime");
        C4448t.f(endDateTime, "endDateTime");
        C4448t.f(operationalDate, "operationalDate");
        C4448t.f(facility, "facility");
        C4448t.f(entitlements, "entitlements");
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.operationalDate = operationalDate;
        this.facility = facility;
        this.caution = str;
        this.entitlements = entitlements;
        this.imageUrl = str2;
        this.facilityCategory = enumC1451l;
        this.ticketIconImageRes = num;
        this.id = "";
        this.displayDates = new W<>();
        this.receiptNo = "";
        this.reservationNo = "";
        this.receiptDatetime = new Date(0L);
        FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 = (FastPassStandardEntitlementV2) C4423q.o0(ff(), 0);
        Integer numValueOf = null;
        this.mapId = (fastPassStandardEntitlementV2 != null ? fastPassStandardEntitlementV2.getEntitlementId() : null) + "FASTPASS";
        this.latitude = facility.getLatitude();
        this.longitude = facility.getLongitude();
        this.insideMap = facility.getInsideMap();
        this.parkType = facility.getParkType();
        this.title = facility.getName();
        EnumC1451l facilityCategory = getFacilityCategory();
        int i10 = facilityCategory == null ? -1 : b.f10673a[facilityCategory.ordinal()];
        if (i10 == 1) {
            numValueOf = Integer.valueOf(d1.ATTRACTION.getTime());
        } else if (i10 == 2) {
            numValueOf = Integer.valueOf(d1.GREETING.getTime());
        } else if (i10 == 3) {
            numValueOf = Integer.valueOf(d1.SHOP.getTime());
        } else if (i10 == 4) {
            numValueOf = Integer.valueOf(d1.RESTAURANT.getTime());
        }
        this.contentNotificationTime = numValueOf;
        this.isShowNextTime = true;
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
        EnumC1451l facilityCategory = getFacilityCategory();
        int i10 = facilityCategory == null ? -1 : b.f10673a[facilityCategory.ordinal()];
        if (i10 == 1) {
            return R$drawable.icon_attraction_01;
        }
        if (i10 == 2) {
            return R$drawable.icon_character_greeting_01;
        }
        if (i10 == 3) {
            return R$drawable.icon_shopping_01;
        }
        if (i10 == 4) {
            return R$drawable.icon_eating_01;
        }
        throw new IllegalStateException("Unknown PremierAccess facilityCategory: " + this);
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
    /* JADX INFO: renamed from: Yl, reason: from getter */
    public boolean getCanMultiAssign() {
        return this.canMultiAssign;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final M7.a getFacility() {
        return this.facility;
    }

    @Override // R7.c
    /* JADX INFO: renamed from: a6, reason: from getter */
    public EnumC1451l getFacilityCategory() {
        return this.facilityCategory;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Override // R7.c
    /* JADX INFO: renamed from: bb, reason: from getter */
    public Integer getContentNotificationTime() {
        return this.contentNotificationTime;
    }

    public String c(Context context) {
        int i10;
        C4448t.f(context, "context");
        EnumC1451l facilityCategory = getFacilityCategory();
        int i11 = facilityCategory == null ? -1 : b.f10673a[facilityCategory.ordinal()];
        if (i11 == 1) {
            i10 = R$string.label_next_standby_pass_notification_message_attraction;
        } else if (i11 == 2) {
            i10 = R$string.label_next_standby_pass_notification_message_greeting;
        } else if (i11 == 3) {
            i10 = R$string.label_next_standby_pass_notification_message_shop;
        } else {
            if (i11 != 4) {
                throw new IllegalStateException("Unknown FastPassStandard Facility: " + this);
            }
            i10 = R$string.label_next_standby_pass_notification_message_restaurant;
        }
        String string = context.getString(i10);
        C4448t.e(string, "getString(...)");
        return string;
    }

    @Override // R7.c
    /* JADX INFO: renamed from: c4, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public Date getOperationalDate() {
        return this.operationalDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassStandardInfoV2)) {
            return false;
        }
        FastPassStandardInfoV2 fastPassStandardInfoV2 = (FastPassStandardInfoV2) other;
        return C4448t.a(this.startDateTime, fastPassStandardInfoV2.startDateTime) && C4448t.a(this.endDateTime, fastPassStandardInfoV2.endDateTime) && C4448t.a(this.operationalDate, fastPassStandardInfoV2.operationalDate) && C4448t.a(this.facility, fastPassStandardInfoV2.facility) && C4448t.a(this.caution, fastPassStandardInfoV2.caution) && C4448t.a(this.entitlements, fastPassStandardInfoV2.entitlements) && C4448t.a(this.imageUrl, fastPassStandardInfoV2.imageUrl) && this.facilityCategory == fastPassStandardInfoV2.facilityCategory && C4448t.a(this.ticketIconImageRes, fastPassStandardInfoV2.ticketIconImageRes);
    }

    @Override // R7.c
    public List<FastPassStandardEntitlementV2> ff() {
        return this.entitlements;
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

    public int hashCode() {
        int iHashCode = ((((((this.startDateTime.hashCode() * 31) + this.endDateTime.hashCode()) * 31) + this.operationalDate.hashCode()) * 31) + this.facility.hashCode()) * 31;
        String str = this.caution;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.entitlements.hashCode()) * 31;
        String str2 = this.imageUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        EnumC1451l enumC1451l = this.facilityCategory;
        int iHashCode4 = (iHashCode3 + (enumC1451l == null ? 0 : enumC1451l.hashCode())) * 31;
        Integer num = this.ticketIconImageRes;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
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
        return "FastPassStandardInfoV2(startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", operationalDate=" + this.operationalDate + ", facility=" + this.facility + ", caution=" + this.caution + ", entitlements=" + this.entitlements + ", imageUrl=" + this.imageUrl + ", facilityCategory=" + this.facilityCategory + ", ticketIconImageRes=" + this.ticketIconImageRes + ")";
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
        EnumC1451l facilityCategory = getFacilityCategory();
        int i10 = facilityCategory == null ? -1 : b.f10673a[facilityCategory.ordinal()];
        if (i10 == 1) {
            return R$drawable.icon_attraction_02;
        }
        if (i10 == 2) {
            return R$drawable.icon_character_greeting_02;
        }
        if (i10 == 3) {
            return R$drawable.icon_shopping_04;
        }
        if (i10 == 4) {
            return R$drawable.icon_eating_03;
        }
        throw new IllegalStateException("Unknown PremierAccess facilityCategory: " + this);
    }

    @Override // M7.f
    /* JADX INFO: renamed from: za, reason: from getter */
    public boolean getAllInclusive() {
        return this.allInclusive;
    }

    public /* synthetic */ FastPassStandardInfoV2(Date date, Date date2, Date date3, M7.a aVar, String str, List list, String str2, EnumC1451l enumC1451l, Integer num, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new Date() : date, (i10 & 2) != 0 ? new Date() : date2, (i10 & 4) != 0 ? new Date() : date3, aVar, (i10 & 16) != 0 ? null : str, (i10 & 32) != 0 ? C4423q.k() : list, (i10 & 64) != 0 ? null : str2, (i10 & 128) != 0 ? null : enumC1451l, (i10 & 256) != 0 ? null : num);
    }
}
