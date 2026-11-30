package com.disney.wdpro.facilityui.datasources;

import android.content.Context;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import co.CategoryItem;
import co.HeaderModel;
import co.MapConfiguration;
import co.MapDataResult;
import co.MapPinModel;
import com.disney.wdpro.facility.flex.CtaDTO;
import com.disney.wdpro.facility.flex.DynamicAnalyticsDTO;
import com.disney.wdpro.facility.flex.IconDTO;
import com.disney.wdpro.facility.flex.ImageDTO;
import com.disney.wdpro.facility.flex.ItemDTO;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0014\u0010!\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/a;", "Lcom/disney/wdpro/facilityui/datasources/z;", "Lcom/disney/wdpro/facilityui/manager/n;", "facilityUIManager", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lkotlinx/coroutines/l0;", "backgroundDispatcher", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/datasources/mappers/i;", "finderMapPinMapper", "<init>", "(Lcom/disney/wdpro/facilityui/manager/n;Lcom/disney/wdpro/commons/utils/l;Lkotlinx/coroutines/l0;Landroid/content/Context;Lcom/disney/wdpro/facilityui/datasources/mappers/i;)V", "Lcom/disney/wdpro/facility/flex/ItemDTO;", "f", "()Lcom/disney/wdpro/facility/flex/ItemDTO;", "Lco/b;", "categoryItem", "Lro/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "Landroidx/lifecycle/m0;", "Lco/i;", "fetchData", "(Lco/b;Lro/q;)Landroidx/lifecycle/m0;", "", "shouldDisplayShowListButton", "()Z", "Lcom/disney/wdpro/facilityui/manager/n;", "Lcom/disney/wdpro/commons/utils/l;", "Lkotlinx/coroutines/l0;", "Landroid/content/Context;", "Lcom/disney/wdpro/facilityui/datasources/mappers/i;", "pinConfiguration", "Lcom/disney/wdpro/facility/flex/ItemDTO;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements z {

    @NotNull
    private final l0 backgroundDispatcher;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.n facilityUIManager;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.mappers.i finderMapPinMapper;

    @NotNull
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    @NotNull
    private final ItemDTO pinConfiguration;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.datasources.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/n0;", "Lco/i;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.AudioToursMapDataSource$fetchData$1", f = "AudioToursDataSource.kt", i = {0, 0, 0}, l = {56}, m = "invokeSuspend", n = {"$this$liveData", "mapData", "result"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nAudioToursDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioToursDataSource.kt\ncom/disney/wdpro/facilityui/datasources/AudioToursMapDataSource$fetchData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,74:1\n1586#2:75\n1661#2,3:76\n*S KotlinDebug\n*F\n+ 1 AudioToursDataSource.kt\ncom/disney/wdpro/facilityui/datasources/AudioToursMapDataSource$fetchData$1\n*L\n43#1:75\n43#1:76,3\n*E\n"})
    static final class C0004a extends SuspendLambda implements Function2<n0<MapDataResult>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C0004a(Continuation<? super C0004a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<MapDataResult> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0004a c0004a = a.this.new C0004a(continuation);
            c0004a.L$0 = obj;
            return c0004a;
        }

        public final Object invokeSuspend(Object obj) throws ExecutionException, InterruptedException {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<ro.x> list = a.this.facilityUIManager.b(Facility.FacilityDataType.AUDIO_TOUR).get();
                Intrinsics.checkNotNullExpressionValue(list, "get(...)");
                List<ro.x> list2 = list;
                a aVar = a.this;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (ro.x xVar : list2) {
                    com.disney.wdpro.facilityui.datasources.mappers.i iVar = aVar.finderMapPinMapper;
                    Intrinsics.checkNotNull(xVar);
                    arrayList.add(iVar.i(xVar, new com.disney.wdpro.facilityui.event.i(new com.disney.wdpro.dash.h()), null, aVar.pinConfiguration, null, null));
                }
                com.disney.wdpro.commons.utils.l lVar = a.this.glueTextUtil;
                String string = a.this.context.getResources().getString(n2.cb_finder_audio_tours_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String strC = lVar.c(string);
                MapDataResult mapDataResult = new MapDataResult(arrayList, null, new MapConfiguration(new HeaderModel(new Text(strC, strC, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null), null, null, 6, null), null, false, null, null, 30, null), null, 10, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.L$2 = SpillingKt.nullOutSpilledVariable(mapDataResult);
                this.label = 1;
                if (n0Var.emit(mapDataResult, this) == coroutine_suspended) {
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

    @Inject
    public a(@NotNull com.disney.wdpro.facilityui.manager.n nVar, @NotNull com.disney.wdpro.commons.utils.l lVar, @Named("ioDispatcher") @NotNull l0 l0Var, @NotNull Context context, @NotNull com.disney.wdpro.facilityui.datasources.mappers.i iVar) {
        Intrinsics.checkNotNullParameter(nVar, "facilityUIManager");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        Intrinsics.checkNotNullParameter(l0Var, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iVar, "finderMapPinMapper");
        this.facilityUIManager = nVar;
        this.glueTextUtil = lVar;
        this.backgroundDispatcher = l0Var;
        this.context = context;
        this.finderMapPinMapper = iVar;
        this.pinConfiguration = f();
    }

    private final ItemDTO f() {
        return new ItemDTO((String) null, (DynamicAnalyticsDTO) null, (String) null, (String) null, (String) null, (CtaDTO) null, (TextDTO) null, (ImageDTO) null, new IconDTO((String) null, this.context.getString(n2.icon_translation_devices), (String) null), (String) null, (ImageDTO) null, (String) null, (CtaDTO) null, (Boolean) null, (TextDTO) null, (String) null, (TextDTO) null, (String) null);
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    public /* bridge */ boolean cleanMapPinCacheBeforeUpdate() {
        return super.cleanMapPinCacheBeforeUpdate();
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public /* bridge */ m0<List<CategoryItem>> fetchCategories() {
        return super.fetchCategories();
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public m0<MapDataResult> fetchData(@Nullable CategoryItem categoryItem, @Nullable ro.q facilityFilter) {
        return androidx.lifecycle.i.c(this.backgroundDispatcher, 0L, new C0004a(null), 2, (Object) null);
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public /* bridge */ m0<FilterState> fetchPersistentFilters(@NotNull CategoryItem categoryItem) {
        return super.fetchPersistentFilters(categoryItem);
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public /* bridge */ m0<List<com.disney.wdpro.commons.utils.q>> fetchSelectedFilterLocationsBounds(@NotNull List<String> list) {
        return super.fetchSelectedFilterLocationsBounds(list);
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public /* bridge */ mo.a mapBubbleCTAStyle() {
        return super.mapBubbleCTAStyle();
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    public /* bridge */ void saveFilters(@NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3) {
        super.saveFilters(list, list2, list3);
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    public boolean shouldDisplayShowListButton() {
        return false;
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    public /* bridge */ boolean shouldTrackAnalyticsState() {
        return super.shouldTrackAnalyticsState();
    }

    @Override // com.disney.wdpro.facilityui.datasources.z
    @NotNull
    public /* bridge */ m0<d0> updateTravelTimeInfo(@NotNull MapPinModel mapPinModel) {
        return super.updateTravelTimeInfo(mapPinModel);
    }
}
