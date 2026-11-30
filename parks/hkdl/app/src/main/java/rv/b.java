package rv;

import com.braze.models.outgoing.BrazeProperties;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0004\u0010\f\t\u0018B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\t\u001a\u0004\u0018\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\f\u001a\u0004\u0018\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lrv/b;", "", "Lc10/c;", "brazeHelper", "<init>", "(Lc10/c;)V", "", "", "data", "a", "(Ljava/util/Map;)Ljava/lang/String;", "strEntityType", "b", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "eventName", "", "c", "(Ljava/lang/String;Ljava/util/Map;)V", "Lc10/c;", "Lrv/b$a;", "Lrv/b$b;", "eventMapper", "Ljava/util/Map;", "Companion", "d", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBrazeCustomEvents.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrazeCustomEvents.kt\ncom/disney/wdpro/hkdl/braze/BrazeCustomEvents\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
public final class b {
    private final c10.c brazeHelper;
    private final Map<a, EnumC0125b> eventMapper;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lrv/b$a;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getRawValue", "()Ljava/lang/String;", "BUY_DPA", "GET_STANDBY_PASS", "DINING", "MODULE_CLICK", "FINDER_DROP_DOWN_SELECT", "AR_EXPERIENCE", "QUEUE_STATUS_TAP", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        BUY_DPA("BuyDisneyPremierAccess"),
        GET_STANDBY_PASS("GetStandbyPass"),
        DINING("Dining"),
        MODULE_CLICK("ModuleClick"),
        FINDER_DROP_DOWN_SELECT("FinderDropDownSelect"),
        AR_EXPERIENCE("GlobalNavMenu:ARcamera"),
        QUEUE_STATUS_TAP("QueueStatus");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String rawValue;

        a(String str) {
            this.rawValue = str;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public final String getRawValue() {
            return this.rawValue;
        }
    }

    /* JADX INFO: renamed from: rv.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lrv/b$b;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getRawValue", "()Ljava/lang/String;", "ACTION_SHEET_DPA", "ACTION_SHEET_STANDBY_PASS", "ACTION_SHEET_RESERVE_DINING", "DASHBOARD_TODAYS_SHOWTIME", "FEATURE_MENU_AP_EXPERIENCE", "MODULE_CLICK", "FINDER_DROP_DOWN_SELECT", "VIEWED_MAP", "QUEUE_STATUS_TAP", "MAP_PIN_QUEUE_STATUS", "ENTITY_DETAIL_QUEUE_STATUS", "LUISA_HUB_CTA", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EnumC0125b {
        ACTION_SHEET_DPA("TAPPED_PLUS_MENU_BUY_DPA"),
        ACTION_SHEET_STANDBY_PASS("TAPPED_PLUS_MENU_GET_DSP"),
        ACTION_SHEET_RESERVE_DINING("TAPPED_PLUS_MENU_RESERVE_DINING"),
        DASHBOARD_TODAYS_SHOWTIME("TAPPED_HOME_TODAY_SHOWTIMES"),
        FEATURE_MENU_AP_EXPERIENCE("TAPPED_FEATURE_MENU_AR_EXPERIENCE"),
        MODULE_CLICK("GENERIC_EVENT_MODULE_CLICK"),
        FINDER_DROP_DOWN_SELECT("GENERIC_FINDER_DROP_DOWN_SELECT"),
        VIEWED_MAP("VIEWED_MAP_"),
        QUEUE_STATUS_TAP("GENERIC_QUEUE_STATUS_TAP"),
        MAP_PIN_QUEUE_STATUS("TAPPED_MAP_PIN_QUEUE_STATUS"),
        ENTITY_DETAIL_QUEUE_STATUS("TAPPED_ENTITY_DETAIL_QUEUE_STATUS"),
        LUISA_HUB_CTA("TAPPED_LUISA");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String rawValue;

        EnumC0125b(String str) {
            this.rawValue = str;
        }

        public static EnumEntries<EnumC0125b> getEntries() {
            return $ENTRIES;
        }

        public final String getRawValue() {
            return this.rawValue;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lrv/b$d;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getRawValue", "()Ljava/lang/String;", "TODAYS_SHOWTIME", "LUISA_HUB_CTA_CONTEXTUAL", "DETAIL_PAGE", "FINDER_PAGE", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum d {
        TODAYS_SHOWTIME("com.disney.dashboard.module.todayInfo"),
        LUISA_HUB_CTA_CONTEXTUAL("com.disney.template.contextual"),
        DETAIL_PAGE("content/finder/detail"),
        FINDER_PAGE("content/finder");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String rawValue;

        d(String str) {
            this.rawValue = str;
        }

        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }

        public final String getRawValue() {
            return this.rawValue;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EnumC0125b.values().length];
            try {
                iArr[EnumC0125b.ACTION_SHEET_DPA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0125b.ACTION_SHEET_STANDBY_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0125b.ACTION_SHEET_RESERVE_DINING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0125b.QUEUE_STATUS_TAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC0125b.FINDER_DROP_DOWN_SELECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC0125b.MODULE_CLICK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[d.values().length];
            try {
                iArr2[d.TODAYS_SHOWTIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[d.LUISA_HUB_CTA_CONTEXTUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public b(c10.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "brazeHelper");
        this.brazeHelper = cVar;
        this.eventMapper = MapsKt.mapOf(new Pair[]{TuplesKt.to(a.BUY_DPA, EnumC0125b.ACTION_SHEET_DPA), TuplesKt.to(a.GET_STANDBY_PASS, EnumC0125b.ACTION_SHEET_STANDBY_PASS), TuplesKt.to(a.DINING, EnumC0125b.ACTION_SHEET_RESERVE_DINING), TuplesKt.to(a.MODULE_CLICK, EnumC0125b.MODULE_CLICK), TuplesKt.to(a.FINDER_DROP_DOWN_SELECT, EnumC0125b.FINDER_DROP_DOWN_SELECT), TuplesKt.to(a.AR_EXPERIENCE, EnumC0125b.FEATURE_MENU_AP_EXPERIENCE), TuplesKt.to(a.QUEUE_STATUS_TAP, EnumC0125b.QUEUE_STATUS_TAP)});
    }

    private final String a(Map<String, ? extends Object> data) {
        d dVar;
        d dVar2;
        Object obj = data.get("contentid");
        String str = obj instanceof String ? (String) obj : null;
        d[] dVarArrValues = d.values();
        int length = dVarArrValues.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                dVar = null;
                break;
            }
            dVar = dVarArrValues[i2];
            if (Intrinsics.areEqual(dVar.getRawValue(), str)) {
                break;
            }
            i2++;
        }
        if ((dVar == null ? -1 : e.$EnumSwitchMapping$1[dVar.ordinal()]) == 1) {
            return EnumC0125b.DASHBOARD_TODAYS_SHOWTIME.getRawValue();
        }
        Object obj2 = data.get("templateType");
        if (obj2 != null) {
            d[] dVarArrValues2 = d.values();
            int length2 = dVarArrValues2.length;
            while (true) {
                if (i >= length2) {
                    dVar2 = null;
                    break;
                }
                dVar2 = dVarArrValues2[i];
                if (Intrinsics.areEqual(dVar2.getRawValue(), obj2)) {
                    break;
                }
                i++;
            }
            if ((dVar2 != null ? e.$EnumSwitchMapping$1[dVar2.ordinal()] : -1) == 2) {
                return EnumC0125b.LUISA_HUB_CTA.getRawValue();
            }
        }
        return null;
    }

    private final String b(Map<String, ? extends Object> data, String strEntityType) {
        Object obj = data.get("previous.page");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = data.get("previous.action");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (Intrinsics.areEqual(strEntityType, "DINING")) {
            if (Intrinsics.areEqual(str, d.DETAIL_PAGE.getRawValue()) && (Intrinsics.areEqual(str2, "Choose_DINING") || Intrinsics.areEqual(str2, "QueueStatus"))) {
                return EnumC0125b.ENTITY_DETAIL_QUEUE_STATUS.getRawValue();
            }
        } else if (Intrinsics.areEqual(str, d.DETAIL_PAGE.getRawValue()) && Intrinsics.areEqual(str2, "List_OpenDetail")) {
            return EnumC0125b.ENTITY_DETAIL_QUEUE_STATUS.getRawValue();
        }
        if (Intrinsics.areEqual(str2, "ExpandPin")) {
            return EnumC0125b.MAP_PIN_QUEUE_STATUS.getRawValue();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b4  */
    public final void c(String eventName, Map<String, ? extends Object> data) {
        a aVar;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        a[] aVarArrValues = a.values();
        int length = aVarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                aVar = null;
                break;
            }
            aVar = aVarArrValues[i];
            if (Intrinsics.areEqual(aVar.getRawValue(), eventName)) {
                break;
            } else {
                i++;
            }
        }
        EnumC0125b enumC0125b = aVar != null ? this.eventMapper.get(aVar) : null;
        if (enumC0125b != null) {
            String rawValue = enumC0125b.getRawValue();
            switch (e.$EnumSwitchMapping$0[enumC0125b.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    Object obj = data.get("previous.action");
                    if (!Intrinsics.areEqual(obj instanceof String ? (String) obj : null, "Plus")) {
                        rawValue = "";
                    }
                    break;
                case 4:
                    Object obj2 = data.get("entity.type");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj2;
                    if ((!Intrinsics.areEqual(str, "HOTELS") && !Intrinsics.areEqual(str, "DINING")) || (rawValue = b(data, str)) == null) {
                        rawValue = "";
                    }
                    break;
                case 5:
                    Object obj3 = data.get("entity.type");
                    String str2 = obj3 instanceof String ? (String) obj3 : null;
                    if (str2 != null) {
                        rawValue = EnumC0125b.VIEWED_MAP.getRawValue() + str2;
                    }
                    break;
                case 6:
                    String strA = a(data);
                    if (strA == null) {
                        rawValue = "";
                    } else {
                        if (Intrinsics.areEqual(strA, EnumC0125b.LUISA_HUB_CTA.getRawValue())) {
                            Object obj4 = data.get("link.type");
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                            String strReplace$default = StringsKt.replace$default(StringsKt.replace$default((String) obj4, " ", "", false, 4, (Object) null), ":", "", false, 4, (Object) null);
                            strA = ((Object) strA) + "_" + data.get("link.category") + "_" + data.get("contentid") + "_" + strReplace$default;
                        }
                        rawValue = strA;
                    }
                    break;
            }
            if (rawValue == null || rawValue.length() == 0) {
                return;
            }
            this.brazeHelper.a(rawValue, (BrazeProperties) null);
        }
    }
}
