package i8;

import O7.EnumC0716j0;
import O7.EnumC0719l;
import O7.N;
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
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import ya.b1;

/* JADX INFO: compiled from: PriorityPassInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u0000 \u008a\u00012\u00020\u0001:\u0001\u0018Bm\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0018\u0010 R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b\u001c\u0010$R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\"\u00106\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010\"\u001a\u0004\b3\u0010$\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010B\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b?\u0010\"\u001a\u0004\b@\u0010$\"\u0004\bA\u00105R(\u0010K\u001a\b\u0012\u0004\u0012\u00020D0C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010O\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bL\u0010\"\u001a\u0004\bM\u0010$\"\u0004\bN\u00105R\"\u0010S\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010\"\u001a\u0004\bQ\u0010$\"\u0004\bR\u00105R\"\u0010X\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bT\u0010\u0019\u001a\u0004\bU\u0010\u001b\"\u0004\bV\u0010WR\"\u0010\\\u001a\u0002078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bY\u00109\u001a\u0004\bZ\u0010;\"\u0004\b[\u0010=R\"\u0010`\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b]\u0010\"\u001a\u0004\b^\u0010$\"\u0004\b_\u00105R$\u0010d\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\ba\u0010\"\u001a\u0004\bb\u0010$\"\u0004\bc\u00105R$\u0010h\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\be\u0010\"\u001a\u0004\bf\u0010$\"\u0004\bg\u00105R\"\u0010l\u001a\u0002078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bi\u00109\u001a\u0004\bj\u0010;\"\u0004\bk\u0010=R\"\u0010t\u001a\u00020m8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\"\u0010x\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bu\u0010\"\u001a\u0004\bv\u0010$\"\u0004\bw\u00105R\u001c\u0010{\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\by\u0010/\u001a\u0004\bz\u00101R\u001a\u0010~\u001a\u0002078\u0016X\u0096D¢\u0006\f\n\u0004\b|\u00109\u001a\u0004\b}\u0010;R\u001c\u0010\u0081\u0001\u001a\u0002078\u0016X\u0096D¢\u0006\r\n\u0004\b\u007f\u00109\u001a\u0005\b\u0080\u0001\u0010;R*\u0010\u0087\u0001\u001a\u00020\u00102\u0007\u0010\u0082\u0001\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R)\u0010\u0089\u0001\u001a\u00020\u00102\u0007\u0010\u0082\u0001\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b6\u0010\u0084\u0001\"\u0006\b\u0088\u0001\u0010\u0086\u0001¨\u0006\u008b\u0001"}, d2 = {"Li8/c;", "LU7/c;", "Ljava/util/Date;", "startDateTime", "endDateTime", "operationalDate", "LP7/a;", "facility", "", "caution", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "entitlements", "imageUrl", "LO7/l;", "facilityCategory", "", "ticketIconImageRes", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;LP7/a;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;LO7/l;Ljava/lang/Integer;)V", "Landroid/content/Context;", "context", "c", "(Landroid/content/Context;)Ljava/lang/String;", "a", "Ljava/util/Date;", "O8", "()Ljava/util/Date;", "b", "ge", "d", "LP7/a;", "()LP7/a;", "e", "Ljava/lang/String;", "c4", "()Ljava/lang/String;", "f", "Ljava/util/List;", "Pe", "()Ljava/util/List;", "g", "h", "LO7/l;", "a6", "()LO7/l;", "i", "Ljava/lang/Integer;", "Rl", "()Ljava/lang/Integer;", "j", "getId", "setId", "(Ljava/lang/String;)V", "id", "", "k", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "owner", "l", "e9", "setUrl", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "m", "Lio/realm/W;", "getDisplayDates", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "displayDates", "n", "L9", "setReceiptNo", "receiptNo", "o", "getReservationNo", "setReservationNo", "reservationNo", "p", "getReceiptDatetime", "setReceiptDatetime", "(Ljava/util/Date;)V", "receiptDatetime", "q", "ra", "setAllInclusive", "allInclusive", "r", "Ok", "setMapId", "mapId", "s", "getLatitude", "setLatitude", "latitude", "t", "getLongitude", "setLongitude", "longitude", "u", "m5", "setInsideMap", "insideMap", "LO7/N;", "v", "LO7/N;", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "w", "getTitle", "setTitle", "title", "x", "Ra", "contentNotificationTime", "y", "gc", "isShowNextTime", "z", "vl", "canMultiAssign", "value", "ne", "()I", "setIconRes", "(I)V", "iconRes", "setSelectedIconRes", "selectedIconRes", "A", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c implements U7.c {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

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
    private final List<FastPassStandardEntitlementV2> entitlements;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String imageUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final EnumC0719l facilityCategory;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Integer ticketIconImageRes;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean owner;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private String url;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private W<RealmString> displayDates;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private String receiptNo;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private String reservationNo;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Date receiptDatetime;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean allInclusive;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private N parkType;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final Integer contentNotificationTime;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final boolean isShowNextTime;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final boolean canMultiAssign;

    /* JADX INFO: renamed from: i8.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PriorityPassInfo.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Li8/c$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "fastPassStandard", "LP7/a;", "facility", "Li8/c;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;LP7/a;)Li8/c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final c a(FastPassStandardV2 fastPassStandard, P7.a facility) {
            t.f(fastPassStandard, "fastPassStandard");
            if (facility == null) {
                return null;
            }
            if (!t.a(fastPassStandard.a4(), facility.a4())) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            Date dateO8 = fastPassStandard.O8();
            Date dateGe = fastPassStandard.ge();
            Date dateDn = fastPassStandard.dn();
            List listC1 = q.c1(fastPassStandard.bn());
            String strCn = fastPassStandard.cn();
            String strC4 = fastPassStandard.c4();
            FastPassAvailableFacility fastPassAvailableFacilityZm = fastPassStandard.Zm();
            return new c(dateO8, dateGe, dateDn, facility, strC4, listC1, strCn, fastPassAvailableFacilityZm != null ? fastPassAvailableFacilityZm.a6() : null, null, 256, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PriorityPassInfo.kt */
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
                iArr[EnumC0719l.SHOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0719l.RESTAURANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(Date date, Date date2, Date date3, P7.a aVar, String str, List<? extends FastPassStandardEntitlementV2> list, String str2, EnumC0719l enumC0719l, Integer num) {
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
        this.id = "";
        this.displayDates = new W<>();
        this.receiptNo = "";
        this.reservationNo = "";
        this.receiptDatetime = new Date(0L);
        FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 = (FastPassStandardEntitlementV2) q.o0(Pe(), 0);
        Integer numValueOf = null;
        this.mapId = (fastPassStandardEntitlementV2 != null ? fastPassStandardEntitlementV2.getEntitlementId() : null) + "FASTPASS";
        this.latitude = aVar.getLatitude();
        this.longitude = aVar.getLongitude();
        this.insideMap = aVar.getInsideMap();
        this.parkType = aVar.getParkType();
        this.title = aVar.getName();
        EnumC0719l facilityCategory = getFacilityCategory();
        int i = facilityCategory == null ? -1 : b.a[facilityCategory.ordinal()];
        if (i == 1) {
            numValueOf = Integer.valueOf(b1.b.b());
        } else if (i == 2) {
            numValueOf = Integer.valueOf(b1.c.b());
        } else if (i == 3) {
            numValueOf = Integer.valueOf(b1.e.b());
        } else if (i == 4) {
            numValueOf = Integer.valueOf(b1.d.b());
        }
        this.contentNotificationTime = numValueOf;
        this.isShowNextTime = true;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: B4 */
    public Integer getShowRunningTime() {
        return U7.c.a.d(this);
    }

    @Override // U7.c
    /* JADX INFO: renamed from: E4 */
    public String getShowPlaceName() {
        return U7.c.a.c(this);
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
    public List<FastPassStandardEntitlementV2> Pe() {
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
    public final P7.a getFacility() {
        return this.facility;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: a6, reason: from getter */
    public EnumC0719l getFacilityCategory() {
        return this.facilityCategory;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public String c(Context context) {
        t.f(context, "context");
        String string = context.getString(R$string.label_next_priority_pass_notification_message_attraction);
        t.e(string, "getString(...)");
        return string;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: c4, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public Date getOperationalDate() {
        return this.operationalDate;
    }

    @Override // P7.e
    /* JADX INFO: renamed from: e9, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    @Override // U7.c
    /* JADX INFO: renamed from: ff */
    public EnumC0716j0 getSeatType() {
        return U7.c.a.b(this);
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
            return R$drawable.icon_shopping_04;
        }
        if (i == 4) {
            return R$drawable.icon_eating_03;
        }
        throw new IllegalStateException("Unknown PremierAccess facilityCategory: " + this);
    }

    @Override // P7.c
    /* JADX INFO: renamed from: m5, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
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
            return R$drawable.icon_shopping_01;
        }
        if (i == 4) {
            return R$drawable.icon_eating_01;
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
    /* JADX INFO: renamed from: ya */
    public int getUseTimeTitle() {
        return U7.c.a.e(this);
    }

    public /* synthetic */ c(Date date, Date date2, Date date3, P7.a aVar, String str, List list, String str2, EnumC0719l enumC0719l, Integer num, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? new Date() : date, (i & 2) != 0 ? new Date() : date2, (i & 4) != 0 ? new Date() : date3, aVar, (i & 16) != 0 ? null : str, (i & 32) != 0 ? q.k() : list, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? null : enumC0719l, (i & 256) != 0 ? null : num);
    }
}
