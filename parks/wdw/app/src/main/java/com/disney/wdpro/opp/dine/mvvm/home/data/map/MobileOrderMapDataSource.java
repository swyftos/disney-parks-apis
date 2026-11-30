package com.disney.wdpro.opp.dine.mvvm.home.data.map;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.facilityui.datasources.z;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCase;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderLocation;
import gp.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import so.h;
import so.i;
import so.j;
import so.o;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B#\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/map/MobileOrderMapDataSource;", "Lcom/disney/wdpro/facilityui/datasources/z;", "Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCase;", "fetchHomeLocationsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/map/MobileOrderPinMapper;", "pinMapper", "Loq/b;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCase;Lcom/disney/wdpro/opp/dine/mvvm/home/data/map/MobileOrderPinMapper;Loq/b;)V", "Lso/b;", "categoryItem", "Lgp/q;", "facilityFilter", "Landroidx/lifecycle/m0;", "Lso/i;", "fetchData", "(Lso/b;Lgp/q;)Landroidx/lifecycle/m0;", "Lbp/a;", "mapBubbleCTAStyle", "()Lbp/a;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cleanUp", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/map/MobileOrderPinMapper;", "Loq/b;", "Lkotlinx/coroutines/a0;", "job", "Lkotlinx/coroutines/a0;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderMapDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMapDataSource.kt\ncom/disney/wdpro/opp/dine/mvvm/home/data/map/MobileOrderMapDataSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n1563#2:73\n1634#2,3:74\n*S KotlinDebug\n*F\n+ 1 MobileOrderMapDataSource.kt\ncom/disney/wdpro/opp/dine/mvvm/home/data/map/MobileOrderMapDataSource\n*L\n49#1:73\n49#1:74,3\n*E\n"})
public final class MobileOrderMapDataSource implements z, p0 {

    @NotNull
    public static final String MAP_TYPE = "MapOnly";

    @NotNull
    private final oq.b dispatcherProvider;

    @NotNull
    private final FetchHomeLocationsUseCase fetchHomeLocationsUseCase;

    @NotNull
    private final a0 job;

    @NotNull
    private final MobileOrderPinMapper pinMapper;
    public static final int $stable = 8;

    @Inject
    public MobileOrderMapDataSource(@NotNull FetchHomeLocationsUseCase fetchHomeLocationsUseCase, @NotNull MobileOrderPinMapper mobileOrderPinMapper, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull oq.b bVar) {
        Intrinsics.checkNotNullParameter(fetchHomeLocationsUseCase, "fetchHomeLocationsUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderPinMapper, "pinMapper");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.fetchHomeLocationsUseCase = fetchHomeLocationsUseCase;
        this.pinMapper = mobileOrderPinMapper;
        this.dispatcherProvider = bVar;
        this.job = i2.b((f2) null, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchData$lambda$0(androidx.lifecycle.p0 p0Var, MobileOrderMapDataSource mobileOrderMapDataSource, List list) {
        Intrinsics.checkNotNull(list);
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(MobileOrderPinMapper.transform$default(mobileOrderMapDataSource.pinMapper, (MobileOrderLocation) it.next(), null, null, null, 14, null));
        }
        List list3 = CollectionsKt.toList(arrayList);
        i iVar = (i) p0Var.getValue();
        p0Var.setValue(iVar != null ? i.b(iVar, list3, (j) null, (h) null, (so.a) null, 14, (Object) null) : null);
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ boolean cleanMapPinCacheBeforeUpdate() {
        return super.cleanMapPinCacheBeforeUpdate();
    }

    public final void cleanUp() {
        f2.a.b(this.job, (CancellationException) null, 1, (Object) null);
    }

    @NotNull
    public /* bridge */ /* synthetic */ m0 fetchCategories() {
        return super.fetchCategories();
    }

    @NotNull
    public m0<i> fetchData(@Nullable so.b categoryItem, @Nullable q facilityFilter) {
        final androidx.lifecycle.p0 p0Var = new androidx.lifecycle.p0();
        p0Var.setValue(new i((List) null, (j) null, (h) null, (so.a) null, 15, (DefaultConstructorMarker) null));
        r0 r0Var = new r0();
        List<MobileOrderLocation> mobileOrderLocations = this.fetchHomeLocationsUseCase.getMobileOrderLocations();
        if (r0Var.getValue() == null) {
            r0Var.setValue(new ArrayList());
        }
        List list = (List) r0Var.getValue();
        if (list != null) {
            list.addAll(mobileOrderLocations);
        }
        p0Var.addSource(r0Var, new MobileOrderMapDataSource$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.data.map.a
            public final Object invoke(Object obj) {
                return MobileOrderMapDataSource.fetchData$lambda$0(p0Var, this, (List) obj);
            }
        }));
        return p0Var;
    }

    @NotNull
    public /* bridge */ /* synthetic */ m0 fetchPersistentFilters(@NotNull so.b bVar) {
        return super.fetchPersistentFilters(bVar);
    }

    @NotNull
    public /* bridge */ /* synthetic */ m0 fetchSelectedFilterLocationsBounds(@NotNull List list) {
        return super.fetchSelectedFilterLocationsBounds(list);
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.dispatcherProvider.io().plus(this.job);
    }

    @NotNull
    public bp.a mapBubbleCTAStyle() {
        return bp.a.HYPERION;
    }

    public /* bridge */ /* synthetic */ void saveFilters(@NotNull List list, @NotNull List list2, @NotNull List list3) {
        super.saveFilters(list, list2, list3);
    }

    public /* bridge */ /* synthetic */ boolean shouldDisplayShowListButton() {
        return super.shouldDisplayShowListButton();
    }

    public /* bridge */ /* synthetic */ boolean shouldTrackAnalyticsState() {
        return super.shouldTrackAnalyticsState();
    }

    @NotNull
    public /* bridge */ /* synthetic */ m0 updateTravelTimeInfo(@NotNull o oVar) {
        return super.updateTravelTimeInfo(oVar);
    }
}
