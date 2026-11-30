package com.disney.wdpro.facilityui.datasources;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import androidx.lifecycle.p0;
import androidx.lifecycle.q1;
import androidx.lifecycle.s0;
import com.disney.wdpro.facility.flex.IconDTO;
import com.disney.wdpro.facility.flex.ImageDTO;
import com.disney.wdpro.facility.flex.ItemDTO;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.facility.model.extended_categories.ExtendedCategory;
import com.disney.wdpro.facility.model.extended_categories.Group;
import com.disney.wdpro.facility.model.extended_categories.GroupItem;
import com.disney.wdpro.facility.model.extended_categories.Settings;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.util.k0;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import so.CategoryItem;
import so.FinderData;
import so.HeaderListItem;
import so.HeaderModel;
import so.MapConfiguration;
import so.MapListData;
import so.SectionHeaderListItem;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0087\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0001\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J#\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b&\u0010'J#\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0(H\u0002¢\u0006\u0004\b,\u0010-J\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0(2\u0006\u0010.\u001a\u00020\"H\u0002¢\u0006\u0004\b/\u00100J%\u00104\u001a\u0004\u0018\u0001032\b\u00101\u001a\u0004\u0018\u00010\u000e2\b\u00102\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u000203H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u000203H\u0002¢\u0006\u0004\b8\u00107J3\u0010;\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e09j\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e`:2\u0006\u0010.\u001a\u00020\"H\u0002¢\u0006\u0004\b;\u0010<J'\u0010A\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010>\u001a\u00020=2\b\u0010@\u001a\u0004\u0018\u00010?H\u0014¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020D2\u0006\u0010C\u001a\u00020%H\u0014¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020G2\u0006\u0010C\u001a\u00020%H\u0014¢\u0006\u0004\bH\u0010IJ\u000f\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020JH\u0016¢\u0006\u0004\bM\u0010LR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010NR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010OR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010PR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010QR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010RR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010SR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010TR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010UR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010U¨\u0006V"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/e;", "Lcom/disney/wdpro/facilityui/datasources/o;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/datasources/fetchers/n;", "waitTimesFetcher", "Lcom/disney/wdpro/facilityui/datasources/fetchers/l;", "schedulesFetcher", "Lcom/disney/wdpro/facilityui/datasources/mappers/f;", "finderListItemMapper", "Lcom/disney/wdpro/facilityui/datasources/mappers/i;", "finderMapPinItemMapper", "Lcom/disney/wdpro/facilityui/datasources/mappers/c;", "characterMapper", "", "waitTimesSortOrderRegex", "Lcom/disney/wdpro/facilityui/maps/provider/m;", "travelTimeProvider", "Loo/k;", "extendedCategoriesRepository", "Lcom/disney/wdpro/facilityui/manager/p;", "facilityUIManager", "Lcom/squareup/otto/Bus;", "bus", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lkotlinx/coroutines/l0;", "backgroundDispatcher", "mainDispatcher", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/datasources/fetchers/n;Lcom/disney/wdpro/facilityui/datasources/fetchers/l;Lcom/disney/wdpro/facilityui/datasources/mappers/f;Lcom/disney/wdpro/facilityui/datasources/mappers/i;Lcom/disney/wdpro/facilityui/datasources/mappers/c;Ljava/lang/String;Lcom/disney/wdpro/facilityui/maps/provider/m;Loo/k;Lcom/disney/wdpro/facilityui/manager/p;Lcom/squareup/otto/Bus;Lcom/disney/wdpro/commons/utils/l;Lcom/disney/wdpro/commons/utils/a;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;)V", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/facility/model/extended_categories/ExtendedCategory;", "categoryResult", "Landroidx/lifecycle/p0;", "Lso/c;", "L", "(Lcom/disney/wdpro/dash/g;)Landroidx/lifecycle/p0;", "", "facilityListIds", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facilityui/manager/p$a;", "F", "(Ljava/util/List;)Landroidx/lifecycle/m0;", "extendedCategory", "I", "(Lcom/disney/wdpro/facility/model/extended_categories/ExtendedCategory;)Ljava/util/List;", "minAppVersion", "maxAppVersion", "Lso/a;", "E", "(Ljava/lang/String;Ljava/lang/String;)Lso/a;", "K", "()Lso/a;", "J", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "D", "(Lcom/disney/wdpro/facility/model/extended_categories/ExtendedCategory;)Ljava/util/HashMap;", "Lso/b;", "categoryItem", "Lgp/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "G", "(Lso/b;Lgp/q;)Landroidx/lifecycle/p0;", "finderData", "Lso/h;", "l", "(Lso/c;)Lso/h;", "Lso/j;", "m", "(Lso/c;)Lso/j;", "", "cleanMapPinCacheBeforeUpdate", "()Z", "shouldTrackAnalyticsState", "Landroid/content/Context;", "Lcom/disney/wdpro/facilityui/datasources/mappers/f;", "Loo/k;", "Lcom/disney/wdpro/facilityui/manager/p;", "Lcom/squareup/otto/Bus;", "Lcom/disney/wdpro/commons/utils/l;", "Lcom/disney/wdpro/commons/utils/a;", "Lkotlinx/coroutines/l0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCuratedMapDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CuratedMapDataSource.kt\ncom/disney/wdpro/facilityui/datasources/CuratedMapDataSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n1915#2:251\n1915#2:252\n1205#2,2:253\n1282#2,4:255\n1916#2:259\n1916#2:260\n1205#2,2:261\n1282#2,2:263\n1586#2:265\n1661#2,3:266\n1285#2:269\n1915#2:270\n1915#2,2:271\n1916#2:273\n777#2:275\n873#2,2:276\n1915#2,2:278\n1#3:274\n*S KotlinDebug\n*F\n+ 1 CuratedMapDataSource.kt\ncom/disney/wdpro/facilityui/datasources/CuratedMapDataSource\n*L\n147#1:251\n152#1:252\n153#1:253,2\n153#1:255,4\n152#1:259\n147#1:260\n191#1:261,2\n191#1:263,2\n192#1:265\n192#1:266,3\n191#1:269\n196#1:270\n197#1:271,2\n196#1:273\n116#1:275\n116#1:276,2\n118#1:278,2\n*E\n"})
public final class e extends o {

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final l0 backgroundDispatcher;

    @NotNull
    private final Bus bus;

    @NotNull
    private final Context context;

    @NotNull
    private final oo.k extendedCategoriesRepository;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.p facilityUIManager;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.mappers.f finderListItemMapper;

    @NotNull
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    @NotNull
    private final l0 mainDispatcher;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/n0;", "Lcom/disney/wdpro/facilityui/manager/p$a;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.CuratedMapDataSource$fetchFacilities$1", f = "CuratedMapDataSource.kt", i = {0, 0}, l = {186}, m = "invokeSuspend", n = {"$this$liveData", "facilitiesListEventSubscriber"}, s = {"L$0", "L$1"}, v = 1)
    static final class a extends SuspendLambda implements Function2<n0<com.disney.wdpro.facilityui.manager.p.a>, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $facilityListIds;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List<String> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$facilityListIds = list;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<com.disney.wdpro.facilityui.manager.p.a> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = e.this.new a(this.$facilityListIds, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.facilityui.util.l lVar = new com.disney.wdpro.facilityui.util.l(e.this.bus);
                e.this.facilityUIManager.f(this.$facilityListIds);
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(lVar);
                this.label = 1;
                if (n0Var.a(lVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public e(@NotNull Context context, @NotNull com.disney.wdpro.facilityui.datasources.fetchers.n nVar, @NotNull com.disney.wdpro.facilityui.datasources.fetchers.l lVar, @NotNull com.disney.wdpro.facilityui.datasources.mappers.f fVar, @NotNull com.disney.wdpro.facilityui.datasources.mappers.i iVar, @NotNull com.disney.wdpro.facilityui.datasources.mappers.c cVar, @Named("WaitTimesSortingRegex") @NotNull String str, @NotNull com.disney.wdpro.facilityui.maps.provider.m mVar, @NotNull oo.k kVar, @NotNull com.disney.wdpro.facilityui.manager.p pVar, @NotNull Bus bus, @NotNull com.disney.wdpro.commons.utils.l lVar2, @NotNull com.disney.wdpro.commons.utils.a aVar, @Named("ioDispatcher") @NotNull l0 l0Var, @Named("mainDispatcher") @NotNull l0 l0Var2) {
        super(context, nVar, lVar, fVar, iVar, cVar, str, mVar, l0Var, l0Var2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nVar, "waitTimesFetcher");
        Intrinsics.checkNotNullParameter(lVar, "schedulesFetcher");
        Intrinsics.checkNotNullParameter(fVar, "finderListItemMapper");
        Intrinsics.checkNotNullParameter(iVar, "finderMapPinItemMapper");
        Intrinsics.checkNotNullParameter(cVar, "characterMapper");
        Intrinsics.checkNotNullParameter(str, "waitTimesSortOrderRegex");
        Intrinsics.checkNotNullParameter(mVar, "travelTimeProvider");
        Intrinsics.checkNotNullParameter(kVar, "extendedCategoriesRepository");
        Intrinsics.checkNotNullParameter(pVar, "facilityUIManager");
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(lVar2, "glueTextUtil");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(l0Var, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, "mainDispatcher");
        this.context = context;
        this.finderListItemMapper = fVar;
        this.extendedCategoriesRepository = kVar;
        this.facilityUIManager = pVar;
        this.bus = bus;
        this.glueTextUtil = lVar2;
        this.appVersionUtils = aVar;
        this.backgroundDispatcher = l0Var;
        this.mainDispatcher = l0Var2;
    }

    private final HashMap<String, String> D(ExtendedCategory extendedCategory) {
        String componentName;
        ImageDTO headerImage;
        Map<String, String> analytics;
        HashMap<String, String> map = new HashMap<>();
        com.disney.wdpro.facility.model.extended_categories.Context context = extendedCategory.getContext();
        if (context != null && (analytics = context.getAnalytics()) != null) {
            map.putAll(analytics);
        }
        com.disney.wdpro.facility.model.extended_categories.Context context2 = extendedCategory.getContext();
        if (context2 == null || (headerImage = context2.getHeaderImage()) == null || (componentName = headerImage.getComponentName()) == null) {
            componentName = "default-map";
        }
        map.put("assetID", componentName);
        return map;
    }

    private final so.a E(String minAppVersion, String maxAppVersion) {
        if (minAppVersion == null || StringsKt.isBlank(minAppVersion)) {
            return J();
        }
        if (!this.appVersionUtils.b(minAppVersion, false)) {
            return K();
        }
        if (maxAppVersion == null || StringsKt.isBlank(maxAppVersion) || this.appVersionUtils.c(minAppVersion, maxAppVersion)) {
            return null;
        }
        return J();
    }

    private final m0<com.disney.wdpro.facilityui.manager.p.a> F(List<String> facilityListIds) {
        return androidx.lifecycle.i.c((CoroutineContext) null, 0L, new a(facilityListIds, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 H(e eVar, com.disney.wdpro.dash.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "queryResult");
        return eVar.L(gVar);
    }

    private final List<String> I(ExtendedCategory extendedCategory) {
        Collection<List> collectionValues;
        List list;
        List<Group> groups = extendedCategory.getGroups();
        LinkedHashMap linkedHashMap = null;
        if (groups != null) {
            List<Group> list2 = groups;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
            for (Group group : list2) {
                String text = group.getText();
                List<GroupItem> groupItems = group.getGroupItems();
                if (groupItems != null) {
                    List<GroupItem> list3 = groupItems;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((GroupItem) it.next()).getId());
                    }
                    list = CollectionsKt.toList(arrayList);
                } else {
                    list = null;
                }
                Pair pair = TuplesKt.to(text, list);
                linkedHashMap2.put(pair.getFirst(), pair.getSecond());
            }
            linkedHashMap = linkedHashMap2;
        }
        ArrayList arrayList2 = new ArrayList();
        if (linkedHashMap != null && (collectionValues = linkedHashMap.values()) != null) {
            for (List<String> list4 : collectionValues) {
                if (list4 != null) {
                    for (String str : list4) {
                        if (str != null) {
                            arrayList2.add(str);
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    private final so.a J() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        String string = this.context.getString(o2.cb_feature_unavailable_key);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new so.a.C0198a(lVar.c(string), false, 2, null);
    }

    private final so.a K() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        String string = this.context.getString(o2.cb_min_app_version_key);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new so.a.b(lVar.c(string), false, 2, null);
    }

    private final p0<FinderData> L(com.disney.wdpro.dash.g<ExtendedCategory> categoryResult) {
        final ExtendedCategory extendedCategory;
        final p0<FinderData> p0Var = new p0<>();
        if (categoryResult.y0() && (extendedCategory = (ExtendedCategory) CollectionsKt.firstOrNull(categoryResult)) != null) {
            final List<String> listI = I(extendedCategory);
            p0Var.addSource(F(listI), new b(new Function1() { // from class: com.disney.wdpro.facilityui.datasources.d
                public final Object invoke(Object obj) {
                    return e.M(this.a, p0Var, extendedCategory, listI, (com.disney.wdpro.facilityui.manager.p.a) obj);
                }
            }));
        }
        return p0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(e eVar, p0 p0Var, ExtendedCategory extendedCategory, List list, com.disney.wdpro.facilityui.manager.p.a aVar) {
        List<gp.x> listC = eVar.facilityUIManager.C((List) aVar.getPayload());
        Intrinsics.checkNotNull(listC);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (list.contains(((gp.x) obj).getId())) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(((gp.x) it.next()).getType());
        }
        gp.q qVarH = new gp.q.a().h();
        List list2 = CollectionsKt.toList(hashSet);
        com.disney.wdpro.facility.model.extended_categories.Context context = extendedCategory.getContext();
        p0Var.setValue(new FinderData(null, qVarH, list2, arrayList, arrayList, null, null, null, extendedCategory, context != null ? eVar.E(context.getMinAppVersion(), context.getMaxAppVersion()) : null, eVar.D(extendedCategory), 225, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.facilityui.datasources.o
    @NotNull
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public p0<FinderData> t(@NotNull CategoryItem categoryItem, @Nullable gp.q facilityFilter) {
        Intrinsics.checkNotNullParameter(categoryItem, "categoryItem");
        com.disney.wdpro.dash.g<ExtendedCategory> gVarA = this.extendedCategoriesRepository.a(categoryItem.getId());
        Intrinsics.checkNotNullExpressionValue(gVarA, "getExtendedCategory(...)");
        p0<FinderData> p0VarI = q1.i(k0.a(gVarA), new Function1() { // from class: com.disney.wdpro.facilityui.datasources.c
            public final Object invoke(Object obj) {
                return e.H(this.a, (com.disney.wdpro.dash.g) obj);
            }
        });
        Intrinsics.checkNotNull(p0VarI, "null cannot be cast to non-null type androidx.lifecycle.MediatorLiveData<com.disney.wdpro.facilityui.datasources.dtos.FinderData>");
        return p0VarI;
    }

    @Override // com.disney.wdpro.facilityui.datasources.o, com.disney.wdpro.facilityui.datasources.z
    public boolean cleanMapPinCacheBeforeUpdate() {
        return true;
    }

    @Override // com.disney.wdpro.facilityui.datasources.o
    @NotNull
    protected MapConfiguration l(@NotNull FinderData finderData) {
        HeaderModel headerModel;
        ImageDefinition imageDefinition;
        Text text;
        Text text2;
        IconDTO icon;
        Intrinsics.checkNotNullParameter(finderData, "finderData");
        ExtendedCategory extendedCategory = finderData.getExtendedCategory();
        if (extendedCategory == null) {
            return new MapConfiguration(null, null, false, null, null, 31, null);
        }
        com.disney.wdpro.facility.model.extended_categories.Context context = extendedCategory.getContext();
        if (context != null) {
            ImageDTO headerImage = context.getHeaderImage();
            if (headerImage != null) {
                String src = headerImage.getSrc();
                String accessibility = headerImage.getAccessibility();
                ItemDTO placeholder = headerImage.getPlaceholder();
                String hexCharacter = (placeholder == null || (icon = placeholder.getIcon()) == null) ? null : icon.getHexCharacter();
                ItemDTO placeholder2 = headerImage.getPlaceholder();
                imageDefinition = new ImageDefinition(src, (ImageType) null, hexCharacter, (Integer) null, placeholder2 != null ? placeholder2.getIconColor() : null, (String) null, (Integer) null, accessibility, (String) null, 0, (Bitmap) null, (String) null, 3946, (DefaultConstructorMarker) null);
            } else {
                imageDefinition = null;
            }
            TextDTO title = context.getTitle();
            if (title != null) {
                String text3 = title.getText();
                if (text3 == null) {
                    text3 = "";
                }
                text = new Text(text3, title.getAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
            } else {
                text = null;
            }
            TextDTO subtitle = context.getSubtitle();
            if (subtitle != null) {
                String text4 = subtitle.getText();
                text2 = new Text(text4 == null ? "" : text4, subtitle.getAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
            } else {
                text2 = null;
            }
            headerModel = new HeaderModel(text, text2, imageDefinition);
        } else {
            headerModel = null;
        }
        Settings settings = extendedCategory.getSettings();
        Boolean boolValueOf = settings != null ? Boolean.valueOf(settings.getFitPins()) : null;
        Settings settings2 = extendedCategory.getSettings();
        return new MapConfiguration(headerModel, boolValueOf, settings2 != null ? settings2.getListToggle() : true, finderData.j(), null, 16, null);
    }

    @Override // com.disney.wdpro.facilityui.datasources.o
    @NotNull
    protected MapListData m(@NotNull FinderData finderData) {
        LinkedHashMap linkedHashMap;
        TextDTO listCountHeader;
        Intrinsics.checkNotNullParameter(finderData, "finderData");
        ExtendedCategory extendedCategory = finderData.getExtendedCategory();
        if (extendedCategory == null) {
            return new MapListData(null, null, 3, null);
        }
        ArrayList arrayList = new ArrayList();
        com.disney.wdpro.facility.model.extended_categories.Context context = extendedCategory.getContext();
        if (context != null && (listCountHeader = context.getListCountHeader()) != null) {
            String text = listCountHeader.getText();
            if (text == null) {
                text = "";
            }
            arrayList.add(new HeaderListItem(new Text(text, listCountHeader.getAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null)));
        }
        List<Group> groups = extendedCategory.getGroups();
        if (groups != null) {
            for (Group group : groups) {
                List<GroupItem> groupItems = group.getGroupItems();
                if (groupItems != null) {
                    if (!groupItems.isEmpty()) {
                        String text2 = group.getText();
                        if (text2 == null) {
                            text2 = "";
                        }
                        arrayList.add(new SectionHeaderListItem(new Text(text2, group.getAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null)));
                    }
                    for (GroupItem groupItem : groupItems) {
                        List<gp.x> listF = finderData.f();
                        if (listF != null) {
                            List<gp.x> list = listF;
                            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
                            for (gp.x xVar : list) {
                                Pair pair = TuplesKt.to(xVar.getId(), xVar);
                                linkedHashMap.put(pair.getFirst(), pair.getSecond());
                            }
                        } else {
                            linkedHashMap = null;
                        }
                        if (linkedHashMap != null && linkedHashMap.containsKey(groupItem.getId())) {
                            com.disney.wdpro.facilityui.datasources.mappers.f fVar = this.finderListItemMapper;
                            Object obj = linkedHashMap.get(groupItem.getId());
                            Intrinsics.checkNotNull(obj);
                            arrayList.add(fVar.b((gp.x) obj, finderData.getWaitTimesEvent(), finderData.getSchedulesEvent(), finderData.getFacilityFilter(), finderData.j()));
                        }
                    }
                }
            }
        }
        return new MapListData(arrayList, null, 2, null);
    }

    @Override // com.disney.wdpro.facilityui.datasources.o, com.disney.wdpro.facilityui.datasources.z
    public boolean shouldTrackAnalyticsState() {
        return true;
    }
}
