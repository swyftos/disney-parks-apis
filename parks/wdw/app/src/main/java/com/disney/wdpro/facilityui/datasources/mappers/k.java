package com.disney.wdpro.facilityui.datasources.mappers;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.commons.utils.u;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.support.dashboard.Action;
import gp.q;
import gp.x;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import so.FinderMapListItem;
import so.MapPinCTA;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b&\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJQ\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010!\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0004¢\u0006\u0004\b!\u0010\"J#\u0010$\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u001cH\u0004¢\u0006\u0004\b$\u0010%J#\u0010&\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u001cH\u0004¢\u0006\u0004\b&\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+¨\u0006,"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/mappers/k;", "", "Lcom/disney/wdpro/facilityui/fragments/finder/d;", "facilityDetailNavigationProvider", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/facilityui/business/v;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/finder/d;Lcom/disney/wdpro/commons/utils/l;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/facilityui/business/v;Lcom/disney/wdpro/facilityui/fragments/y0;)V", "Landroid/content/Context;", "context", "Lgp/x;", "finderItem", "Lgp/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "", "", "globalAnalytics", "", "locationSource", "Lso/l;", "generateDetailScreenNavigationEntry", "(Landroid/content/Context;Lgp/x;Lgp/q;Ljava/util/Map;I)Lso/l;", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimesEvent", "Lso/d;", "mutateItem", "", "getFastPassDetails", "(Landroid/content/Context;Lgp/x;Lcom/disney/wdpro/facilityui/event/i;Lso/d;)V", "waitTimes", "getWaitTimesStatus", "(Lgp/x;Lcom/disney/wdpro/facilityui/event/i;)Ljava/lang/String;", "getPartySize", "Lcom/disney/wdpro/facilityui/fragments/finder/d;", "Lcom/disney/wdpro/commons/utils/l;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/facilityui/business/v;", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapListItemMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapListItemMapper.kt\ncom/disney/wdpro/facilityui/datasources/mappers/MapListItemMapper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,180:1\n566#2:181\n551#2,6:182\n*S KotlinDebug\n*F\n+ 1 MapListItemMapper.kt\ncom/disney/wdpro/facilityui/datasources/mappers/MapListItemMapper\n*L\n64#1:181\n64#1:182,6\n*E\n"})
public abstract class k {

    @Nullable
    private final y0 facilityConfig;

    @NotNull
    private final com.disney.wdpro.facilityui.fragments.finder.d facilityDetailNavigationProvider;

    @Nullable
    private final v facilityStatusRule;

    @Nullable
    private final l glueTextUtil;

    @Nullable
    private final LiveConfigurations liveConfigurations;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"com/disney/wdpro/facilityui/datasources/mappers/k$a", "Lcom/disney/wdpro/facilityui/event/i$b;", "", "", "g", "()Ljava/util/Map;", "f", "()Ljava/lang/String;", "", "d", "()V", "a", "e", "c", "b", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements com.disney.wdpro.facilityui.event.i.b {
        final /* synthetic */ Context $context;
        final /* synthetic */ x $finderItem;
        final /* synthetic */ FinderMapListItem $mutateItem;
        final /* synthetic */ com.disney.wdpro.facilityui.event.i $waitTimesEvent;

        a(Context context, FinderMapListItem finderMapListItem, com.disney.wdpro.facilityui.event.i iVar, x xVar) {
            this.$context = context;
            this.$mutateItem = finderMapListItem;
            this.$waitTimesEvent = iVar;
            this.$finderItem = xVar;
        }

        @Override // com.disney.wdpro.facilityui.event.i.b
        public void a() {
            String strC;
            String strF = f();
            l lVar = k.this.glueTextUtil;
            if (lVar != null) {
                String string = this.$context.getString(o2.cb_finder_list_fastpass_conditional_available);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                strC = lVar.c(string);
            } else {
                strC = null;
            }
            if (strC != null) {
                FinderMapListItem finderMapListItem = this.$mutateItem;
                Map<String, String> mapG = g();
                String strA = mapG != null ? u.a(mapG, FinderConfigurationModel.SUBJECT_TO_AVAILABILITY_LIST_KEY, strC) : null;
                finderMapListItem.u(strF);
                finderMapListItem.v(strA);
            }
        }

        @Override // com.disney.wdpro.facilityui.event.i.b
        public void b() {
        }

        @Override // com.disney.wdpro.facilityui.event.i.b
        public void c() {
        }

        @Override // com.disney.wdpro.facilityui.event.i.b
        public void d() {
            String strC;
            String strF = f();
            l lVar = k.this.glueTextUtil;
            if (lVar != null) {
                String string = this.$context.getString(o2.cb_finder_list_fastpass_not_available);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                strC = lVar.c(string);
            } else {
                strC = null;
            }
            if (strC != null) {
                FinderMapListItem finderMapListItem = this.$mutateItem;
                Map<String, String> mapG = g();
                String strA = mapG != null ? u.a(mapG, FinderConfigurationModel.FASTPASS_SERVICE_UNAVAILABLE_KEY, strC) : null;
                finderMapListItem.u(strF);
                finderMapListItem.v(strA);
            }
        }

        @Override // com.disney.wdpro.facilityui.event.i.b
        public void e() {
            String strF = f();
            Map<String, String> mapG = g();
            String strA = mapG != null ? u.a(mapG, FinderConfigurationModel.HOURS_SEPARATOR_KEY, " - ") : null;
            com.disney.wdpro.facilityui.event.i iVar = this.$waitTimesEvent;
            Intrinsics.checkNotNull(iVar);
            CharSequence charSequenceF = iVar.f(this.$context, this.$finderItem, strA);
            this.$mutateItem.u(strF);
            this.$mutateItem.v(charSequenceF);
        }

        public final String f() {
            if (g() != null) {
                Map<String, String> mapG = g();
                if ((mapG != null ? mapG.get("icon") : null) != null) {
                    Map<String, String> mapG2 = g();
                    Intrinsics.checkNotNull(mapG2);
                    String str = mapG2.get("icon");
                    Intrinsics.checkNotNull(str);
                    char[] chars = Character.toChars(Integer.parseInt(str, CharsKt.checkRadix(16)));
                    Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
                    return new String(chars);
                }
            }
            String string = this.$context.getString(o2.icon_old_fastpass);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        public final Map<String, String> g() {
            FinderConfigurationModel finderConfiguration;
            FinderConfigurationModel.FinderStrings strings;
            LiveConfigurations liveConfigurations = k.this.liveConfigurations;
            if (liveConfigurations == null || (finderConfiguration = liveConfigurations.getFinderConfiguration()) == null || (strings = finderConfiguration.getStrings()) == null) {
                return null;
            }
            return strings.getListStrings();
        }
    }

    public k(@NotNull com.disney.wdpro.facilityui.fragments.finder.d dVar, @Nullable l lVar, @Nullable LiveConfigurations liveConfigurations, @Nullable v vVar, @Nullable y0 y0Var) {
        Intrinsics.checkNotNullParameter(dVar, "facilityDetailNavigationProvider");
        this.facilityDetailNavigationProvider = dVar;
        this.glueTextUtil = lVar;
        this.liveConfigurations = liveConfigurations;
        this.facilityStatusRule = vVar;
        this.facilityConfig = y0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MapPinCTA generateDetailScreenNavigationEntry$default(k kVar, Context context, x xVar, q qVar, Map map, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateDetailScreenNavigationEntry");
        }
        if ((i2 & 2) != 0) {
            xVar = null;
        }
        if ((i2 & 8) != 0) {
            map = null;
        }
        if ((i2 & 16) != 0) {
            i = 3;
        }
        return kVar.generateDetailScreenNavigationEntry(context, xVar, qVar, map, i);
    }

    @Nullable
    protected final MapPinCTA generateDetailScreenNavigationEntry(@NotNull Context context, @Nullable x finderItem, @Nullable q facilityFilter, @Nullable Map<String, String> globalAnalytics, int locationSource) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map mapPlus = null;
        if (finderItem == null || facilityFilter == null) {
            return null;
        }
        IntentNavigationEntry intentNavigationEntryC = com.disney.wdpro.facilityui.fragments.finder.d.c(this.facilityDetailNavigationProvider, context, finderItem, false, facilityFilter, locationSource, finderItem.getName(), false, null, null, null, 960, null);
        if (globalAnalytics != null) {
            Map mapPlus2 = MapsKt.plus(new LinkedHashMap(), qo.e.INSTANCE.a(finderItem, locationSource == 0 ? "Map" : "List"));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : globalAnalytics.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            mapPlus = MapsKt.plus(mapPlus2, linkedHashMap);
        }
        return new MapPinCTA("", null, null, null, new Action.NavigationCall(intentNavigationEntryC), null, mapPlus, null, 174, null);
    }

    protected final void getFastPassDetails(@NotNull Context context, @NotNull x finderItem, @Nullable com.disney.wdpro.facilityui.event.i waitTimesEvent, @NotNull FinderMapListItem mutateItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(mutateItem, "mutateItem");
        a aVar = new a(context, mutateItem, waitTimesEvent, finderItem);
        if (waitTimesEvent != null) {
            waitTimesEvent.c(finderItem, this.facilityConfig, aVar);
        }
    }

    @Nullable
    protected final String getPartySize(@NotNull x finderItem, @Nullable com.disney.wdpro.facilityui.event.i waitTimes) {
        Map<String, List<Facility.FacilityDataType>> availabilityTypesMap;
        Map<String, String> mapStrings;
        FinderConfigurationModel finderConfiguration;
        FinderConfigurationModel.FinderStrings strings;
        FinderConfigurationModel finderConfiguration2;
        FinderConfigurationModel.FinderConfig config;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        String waitTimesStatus = getWaitTimesStatus(finderItem, waitTimes);
        try {
            LiveConfigurations liveConfigurations = this.liveConfigurations;
            availabilityTypesMap = (liveConfigurations == null || (finderConfiguration2 = liveConfigurations.getFinderConfiguration()) == null || (config = finderConfiguration2.getConfig()) == null) ? null : config.getAvailabilityTypesMap();
            try {
                LiveConfigurations liveConfigurations2 = this.liveConfigurations;
                mapStrings = (liveConfigurations2 == null || (finderConfiguration = liveConfigurations2.getFinderConfiguration()) == null || (strings = finderConfiguration.getStrings()) == null) ? null : strings.getMapStrings();
            } catch (NullPointerException unused) {
            }
        } catch (NullPointerException unused2) {
            availabilityTypesMap = null;
        }
        if (TextUtils.isEmpty(waitTimesStatus) || mapStrings == null || availabilityTypesMap == null || !finderItem.isFacilityTypeContains(availabilityTypesMap.get(FinderConfigurationModel.BASE_PARTY_KEY))) {
            return null;
        }
        return mapStrings.get(FinderConfigurationModel.BASE_PARTY_KEY);
    }

    @Nullable
    protected final String getWaitTimesStatus(@NotNull x finderItem, @Nullable com.disney.wdpro.facilityui.event.i waitTimes) {
        v vVar;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (waitTimes == null || (vVar = this.facilityStatusRule) == null || !vVar.h(finderItem, waitTimes)) {
            return null;
        }
        return waitTimes.k(finderItem);
    }

    public /* synthetic */ k(com.disney.wdpro.facilityui.fragments.finder.d dVar, l lVar, LiveConfigurations liveConfigurations, v vVar, y0 y0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, (i & 2) != 0 ? null : lVar, (i & 4) != 0 ? null : liveConfigurations, (i & 8) != 0 ? null : vVar, (i & 16) != 0 ? null : y0Var);
    }
}
