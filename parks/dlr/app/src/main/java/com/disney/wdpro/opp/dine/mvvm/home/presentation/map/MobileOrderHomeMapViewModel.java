package com.disney.wdpro.opp.dine.mvvm.home.presentation.map;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderListSectionResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.QuickFilterToggleModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.QuickFilterToggleModelKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.QuickFiltersModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCase;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.GetQuickFiltersUseCase;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.IsGuestOnPropertyUseCase;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.MobileOrderHomeUseCases;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.map.MobileOrderHomeMapAnalyticsManager;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0087\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u00013\b\u0007\u0018\u00002\u00020\u0001:\u0002CDB+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011¢\u0006\u0004\b\u001f\u0010\u0014J\u0015\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u000e¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000e¢\u0006\u0004\b*\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000207068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001d\u0010;\u001a\b\u0012\u0004\u0012\u0002070:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u0002000?8F¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;", "useCases", "Lyp/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/map/MobileOrderHomeMapAnalyticsManager;", "analyticsManager", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;Lyp/b;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/map/MobileOrderHomeMapAnalyticsManager;)V", "Lrp/e;", "errorScreenModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "updateErrorScreen", "(Lrp/e;)V", "Lkotlin/Function0;", "afterLoadData", "updateUI", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlinx/coroutines/f2;", "recenterMapToGuestLocation", "()Lkotlinx/coroutines/f2;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "idFilter", "trackActionFilterClick", "(Ljava/lang/String;)V", "afterFilterApplied", "onToggleQuickFilter", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "loadData", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "filter", "buildLocationValidatorContentOverride", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;)V", "checkIfNeedToReloadList", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "expanded", "trackViewHideFilterAction", "(Z)V", "trackActionShowList", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;", "Lyp/b;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/map/MobileOrderHomeMapAnalyticsManager;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapEvent;", "homeMapEventMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "com/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$cardsActionListener$1", "cardsActionListener", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$cardsActionListener$1;", "Lzm0/d0;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapState;", "_mapScreenState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "mapScreenState", "Lkotlinx/coroutines/flow/StateFlow;", "getMapScreenState", "()Lkotlinx/coroutines/flow/StateFlow;", "Landroidx/lifecycle/m0;", "getHomeMapEvents", "()Landroidx/lifecycle/m0;", "homeMapEvents", "MobileOrderHomeMapEvent", "MobileOrderHomeMapState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeMapViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeMapViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,213:1\n230#2,5:214\n230#2,3:219\n233#2,2:226\n1563#3:222\n1634#3,3:223\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeMapViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel\n*L\n84#1:214,5\n122#1:219,3\n122#1:226,2\n129#1:222\n129#1:223,3\n*E\n"})
public final class MobileOrderHomeMapViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<MobileOrderHomeMapState> _mapScreenState;

    @NotNull
    private final MobileOrderHomeMapAnalyticsManager analyticsManager;

    @NotNull
    private final MobileOrderHomeMapViewModel$cardsActionListener$1 cardsActionListener;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final yp.b dispatcherProvider;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderHomeMapEvent> homeMapEventMutableLiveData;

    @NotNull
    private final StateFlow<MobileOrderHomeMapState> mapScreenState;

    @NotNull
    private final MobileOrderHomeUseCases useCases;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "LocationValidatorContent", "ReloadLocationsList", "RecenterMap", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapEvent$LocationValidatorContent;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapEvent$RecenterMap;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapEvent$ReloadLocationsList;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderHomeMapEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapEvent$LocationValidatorContent;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapEvent;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "filter", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "content", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "header", "<init>", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;Ljava/util/List;Ljava/lang/String;)V", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "getFilter", "()Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "Ljava/util/List;", "getContent", "()Ljava/util/List;", "Ljava/lang/String;", "getHeader", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LocationValidatorContent extends MobileOrderHomeMapEvent {
            public static final int $stable = 8;

            @NotNull
            private final List<ContentModel> content;

            @NotNull
            private final com.disney.wdpro.fnb.commons.compose.ui.components.filters.n filter;

            @NotNull
            private final String header;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LocationValidatorContent(@NotNull com.disney.wdpro.fnb.commons.compose.ui.components.filters.n nVar, @NotNull List<ContentModel> list, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(nVar, "filter");
                Intrinsics.checkNotNullParameter(list, "content");
                Intrinsics.checkNotNullParameter(str, "header");
                this.filter = nVar;
                this.content = list;
                this.header = str;
            }

            @NotNull
            public final List<ContentModel> getContent() {
                return this.content;
            }

            @NotNull
            public final com.disney.wdpro.fnb.commons.compose.ui.components.filters.n getFilter() {
                return this.filter;
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapEvent$RecenterMap;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class RecenterMap extends MobileOrderHomeMapEvent {
            public static final int $stable = 0;

            @NotNull
            public static final RecenterMap INSTANCE = new RecenterMap();

            private RecenterMap() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapEvent$ReloadLocationsList;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ReloadLocationsList extends MobileOrderHomeMapEvent {
            public static final int $stable = 0;

            @NotNull
            public static final ReloadLocationsList INSTANCE = new ReloadLocationsList();

            private ReloadLocationsList() {
                super(null);
            }
        }

        public /* synthetic */ MobileOrderHomeMapEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderHomeMapEvent() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0016J\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0016J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0016J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0016J\u0086\u0001\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u0016J\u0010\u0010(\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b(\u0010\u0018J\u001a\u0010*\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b2\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b3\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b4\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b5\u0010\u0016R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b7\u0010 R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00108\u001a\u0004\b9\u0010\"R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010,\u001a\u0004\b:\u0010\u0016R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b;\u0010\u0016¨\u0006<"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "screenTitle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "appBarNavigationIcon", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "loading", "viewFiltersText", "hideFiltersText", "showListText", "quickFiltersText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "quickFilterOptions", "Lrp/e;", "errorScreenModel", "screenTitleContentDescription", "appBarIconContentDescription", "<init>", "(Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lrp/e;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Z", "component4", "component5", "component6", "component7", "component8", "()Ljava/util/List;", "component9", "()Lrp/e;", "component10", "component11", "copy", "(Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lrp/e;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapState;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getScreenTitle", "I", "getAppBarNavigationIcon", "Z", "getLoading", "getViewFiltersText", "getHideFiltersText", "getShowListText", "getQuickFiltersText", "Ljava/util/List;", "getQuickFilterOptions", "Lrp/e;", "getErrorScreenModel", "getScreenTitleContentDescription", "getAppBarIconContentDescription", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MobileOrderHomeMapState {
        public static final int $stable = 8;

        @NotNull
        private final String appBarIconContentDescription;
        private final int appBarNavigationIcon;

        @Nullable
        private final rp.e errorScreenModel;

        @NotNull
        private final String hideFiltersText;
        private final boolean loading;

        @NotNull
        private final List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> quickFilterOptions;

        @NotNull
        private final String quickFiltersText;

        @NotNull
        private final String screenTitle;

        @NotNull
        private final String screenTitleContentDescription;

        @NotNull
        private final String showListText;

        @NotNull
        private final String viewFiltersText;

        public MobileOrderHomeMapState() {
            this(null, 0, false, null, null, null, null, null, null, null, null, 2047, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MobileOrderHomeMapState copy$default(MobileOrderHomeMapState mobileOrderHomeMapState, String str, int i, boolean z, String str2, String str3, String str4, String str5, List list, rp.e eVar, String str6, String str7, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = mobileOrderHomeMapState.screenTitle;
            }
            if ((i2 & 2) != 0) {
                i = mobileOrderHomeMapState.appBarNavigationIcon;
            }
            if ((i2 & 4) != 0) {
                z = mobileOrderHomeMapState.loading;
            }
            if ((i2 & 8) != 0) {
                str2 = mobileOrderHomeMapState.viewFiltersText;
            }
            if ((i2 & 16) != 0) {
                str3 = mobileOrderHomeMapState.hideFiltersText;
            }
            if ((i2 & 32) != 0) {
                str4 = mobileOrderHomeMapState.showListText;
            }
            if ((i2 & 64) != 0) {
                str5 = mobileOrderHomeMapState.quickFiltersText;
            }
            if ((i2 & 128) != 0) {
                list = mobileOrderHomeMapState.quickFilterOptions;
            }
            if ((i2 & 256) != 0) {
                eVar = mobileOrderHomeMapState.errorScreenModel;
            }
            if ((i2 & 512) != 0) {
                str6 = mobileOrderHomeMapState.screenTitleContentDescription;
            }
            if ((i2 & 1024) != 0) {
                str7 = mobileOrderHomeMapState.appBarIconContentDescription;
            }
            String str8 = str6;
            String str9 = str7;
            List list2 = list;
            rp.e eVar2 = eVar;
            String str10 = str4;
            String str11 = str5;
            String str12 = str3;
            boolean z2 = z;
            return mobileOrderHomeMapState.copy(str, i, z2, str2, str12, str10, str11, list2, eVar2, str8, str9);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getScreenTitleContentDescription() {
            return this.screenTitleContentDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getAppBarIconContentDescription() {
            return this.appBarIconContentDescription;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAppBarNavigationIcon() {
            return this.appBarNavigationIcon;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getViewFiltersText() {
            return this.viewFiltersText;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getHideFiltersText() {
            return this.hideFiltersText;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getShowListText() {
            return this.showListText;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getQuickFiltersText() {
            return this.quickFiltersText;
        }

        @NotNull
        public final List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> component8() {
            return this.quickFilterOptions;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final rp.e getErrorScreenModel() {
            return this.errorScreenModel;
        }

        @NotNull
        public final MobileOrderHomeMapState copy(@NotNull String screenTitle, int appBarNavigationIcon, boolean loading, @NotNull String viewFiltersText, @NotNull String hideFiltersText, @NotNull String showListText, @NotNull String quickFiltersText, @NotNull List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> quickFilterOptions, @Nullable rp.e errorScreenModel, @NotNull String screenTitleContentDescription, @NotNull String appBarIconContentDescription) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            Intrinsics.checkNotNullParameter(viewFiltersText, "viewFiltersText");
            Intrinsics.checkNotNullParameter(hideFiltersText, "hideFiltersText");
            Intrinsics.checkNotNullParameter(showListText, "showListText");
            Intrinsics.checkNotNullParameter(quickFiltersText, "quickFiltersText");
            Intrinsics.checkNotNullParameter(quickFilterOptions, "quickFilterOptions");
            Intrinsics.checkNotNullParameter(screenTitleContentDescription, "screenTitleContentDescription");
            Intrinsics.checkNotNullParameter(appBarIconContentDescription, "appBarIconContentDescription");
            return new MobileOrderHomeMapState(screenTitle, appBarNavigationIcon, loading, viewFiltersText, hideFiltersText, showListText, quickFiltersText, quickFilterOptions, errorScreenModel, screenTitleContentDescription, appBarIconContentDescription);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MobileOrderHomeMapState)) {
                return false;
            }
            MobileOrderHomeMapState mobileOrderHomeMapState = (MobileOrderHomeMapState) other;
            return Intrinsics.areEqual(this.screenTitle, mobileOrderHomeMapState.screenTitle) && this.appBarNavigationIcon == mobileOrderHomeMapState.appBarNavigationIcon && this.loading == mobileOrderHomeMapState.loading && Intrinsics.areEqual(this.viewFiltersText, mobileOrderHomeMapState.viewFiltersText) && Intrinsics.areEqual(this.hideFiltersText, mobileOrderHomeMapState.hideFiltersText) && Intrinsics.areEqual(this.showListText, mobileOrderHomeMapState.showListText) && Intrinsics.areEqual(this.quickFiltersText, mobileOrderHomeMapState.quickFiltersText) && Intrinsics.areEqual(this.quickFilterOptions, mobileOrderHomeMapState.quickFilterOptions) && Intrinsics.areEqual(this.errorScreenModel, mobileOrderHomeMapState.errorScreenModel) && Intrinsics.areEqual(this.screenTitleContentDescription, mobileOrderHomeMapState.screenTitleContentDescription) && Intrinsics.areEqual(this.appBarIconContentDescription, mobileOrderHomeMapState.appBarIconContentDescription);
        }

        @NotNull
        public final String getAppBarIconContentDescription() {
            return this.appBarIconContentDescription;
        }

        public final int getAppBarNavigationIcon() {
            return this.appBarNavigationIcon;
        }

        @Nullable
        public final rp.e getErrorScreenModel() {
            return this.errorScreenModel;
        }

        @NotNull
        public final String getHideFiltersText() {
            return this.hideFiltersText;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        @NotNull
        public final List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> getQuickFilterOptions() {
            return this.quickFilterOptions;
        }

        @NotNull
        public final String getQuickFiltersText() {
            return this.quickFiltersText;
        }

        @NotNull
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        public final String getScreenTitleContentDescription() {
            return this.screenTitleContentDescription;
        }

        @NotNull
        public final String getShowListText() {
            return this.showListText;
        }

        @NotNull
        public final String getViewFiltersText() {
            return this.viewFiltersText;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.screenTitle.hashCode() * 31) + Integer.hashCode(this.appBarNavigationIcon)) * 31) + Boolean.hashCode(this.loading)) * 31) + this.viewFiltersText.hashCode()) * 31) + this.hideFiltersText.hashCode()) * 31) + this.showListText.hashCode()) * 31) + this.quickFiltersText.hashCode()) * 31) + this.quickFilterOptions.hashCode()) * 31;
            rp.e eVar = this.errorScreenModel;
            return ((((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31) + this.screenTitleContentDescription.hashCode()) * 31) + this.appBarIconContentDescription.hashCode();
        }

        @NotNull
        public String toString() {
            return "MobileOrderHomeMapState(screenTitle=" + this.screenTitle + ", appBarNavigationIcon=" + this.appBarNavigationIcon + ", loading=" + this.loading + ", viewFiltersText=" + this.viewFiltersText + ", hideFiltersText=" + this.hideFiltersText + ", showListText=" + this.showListText + ", quickFiltersText=" + this.quickFiltersText + ", quickFilterOptions=" + this.quickFilterOptions + ", errorScreenModel=" + this.errorScreenModel + ", screenTitleContentDescription=" + this.screenTitleContentDescription + ", appBarIconContentDescription=" + this.appBarIconContentDescription + ")";
        }

        public MobileOrderHomeMapState(@NotNull String str, int i, boolean z, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> list, @Nullable rp.e eVar, @NotNull String str6, @NotNull String str7) {
            Intrinsics.checkNotNullParameter(str, "screenTitle");
            Intrinsics.checkNotNullParameter(str2, "viewFiltersText");
            Intrinsics.checkNotNullParameter(str3, "hideFiltersText");
            Intrinsics.checkNotNullParameter(str4, "showListText");
            Intrinsics.checkNotNullParameter(str5, "quickFiltersText");
            Intrinsics.checkNotNullParameter(list, "quickFilterOptions");
            Intrinsics.checkNotNullParameter(str6, "screenTitleContentDescription");
            Intrinsics.checkNotNullParameter(str7, "appBarIconContentDescription");
            this.screenTitle = str;
            this.appBarNavigationIcon = i;
            this.loading = z;
            this.viewFiltersText = str2;
            this.hideFiltersText = str3;
            this.showListText = str4;
            this.quickFiltersText = str5;
            this.quickFilterOptions = list;
            this.errorScreenModel = eVar;
            this.screenTitleContentDescription = str6;
            this.appBarIconContentDescription = str7;
        }

        public /* synthetic */ MobileOrderHomeMapState(String str, int i, boolean z, String str2, String str3, String str4, String str5, List list, rp.e eVar, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str, (i2 & 2) != 0 ? 58125 : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str2, (i2 & 16) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str3, (i2 & 32) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str4, (i2 & 64) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str5, (i2 & 128) != 0 ? CollectionsKt.emptyList() : list, (i2 & 256) != 0 ? null : eVar, (i2 & 512) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str6, (i2 & 1024) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str7);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapViewModel$loadData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapViewModel$loadData$1", f = "MobileOrderHomeMapViewModel.kt", i = {2, OppVnInitErrorType.VN_CORE_MODULE_ERROR}, l = {107, 109, 110, 113}, m = "invokeSuspend", n = {"listSectionsResponse", "listSectionsResponse"}, s = {"L$0", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nMobileOrderHomeMapViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeMapViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$loadData$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,213:1\n230#2,5:214\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeMapViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$loadData$1\n*L\n101#1:214,5\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $afterLoadData;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapViewModel$loadData$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapViewModel$loadData$1$3", f = "MobileOrderHomeMapViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function0<Unit> $afterLoadData;
            int label;
            final /* synthetic */ MobileOrderHomeMapViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(MobileOrderHomeMapViewModel mobileOrderHomeMapViewModel, Function0<Unit> function0, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = mobileOrderHomeMapViewModel;
                this.$afterLoadData = function0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, this.$afterLoadData, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.updateUI(this.$afterLoadData);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$afterLoadData = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderHomeMapViewModel.this.new AnonymousClass1(this.$afterLoadData, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00bb A[PHI: r0
  0x00bb: PHI (r0v13 com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderListSectionResponse) = 
  (r0v12 com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderListSectionResponse)
  (r0v20 com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderListSectionResponse)
 binds: [B:24:0x00b8, B:11:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:28:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:29:0x00c7  */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00e6, code lost:
        
            if (kotlinx.coroutines.i.g(r1, r2, r26) == r6) goto L31;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object list$default;
            MobileOrderListSectionResponse mobileOrderListSectionResponse;
            FetchHomeLocationsUseCase fetchListLocationsUseCase;
            rp.e errorScreenModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var = MobileOrderHomeMapViewModel.this._mapScreenState;
                do {
                    value = d0Var.getValue();
                } while (!d0Var.b(value, MobileOrderHomeMapState.copy$default((MobileOrderHomeMapState) value, null, 0, true, null, null, null, null, null, null, null, null, 1787, null)));
                FetchHomeLocationsUseCase fetchListLocationsUseCase2 = MobileOrderHomeMapViewModel.this.useCases.getFetchListLocationsUseCase();
                MobileOrderHomeMapViewModel$cardsActionListener$1 mobileOrderHomeMapViewModel$cardsActionListener$1 = MobileOrderHomeMapViewModel.this.cardsActionListener;
                this.label = 1;
                if (FetchHomeLocationsUseCase.getList$default(fetchListLocationsUseCase2, mobileOrderHomeMapViewModel$cardsActionListener$1, false, this, 2, null) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    list$default = obj;
                    mobileOrderListSectionResponse = (MobileOrderListSectionResponse) list$default;
                    fetchListLocationsUseCase = MobileOrderHomeMapViewModel.this.useCases.getFetchListLocationsUseCase();
                    this.L$0 = mobileOrderListSectionResponse;
                    this.label = 3;
                    if (FetchHomeLocationsUseCase.applyNearbyFilterIfEnabled$default(fetchListLocationsUseCase, null, this, 1, null) != coroutine_suspended) {
                        errorScreenModel = mobileOrderListSectionResponse.getErrorScreenModel();
                        if (errorScreenModel != null) {
                            MobileOrderHomeMapViewModel.this.updateErrorScreen(errorScreenModel);
                        } else {
                            l0 l0VarMain = MobileOrderHomeMapViewModel.this.dispatcherProvider.main();
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(MobileOrderHomeMapViewModel.this, this.$afterLoadData, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(mobileOrderListSectionResponse);
                            this.label = 4;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    mobileOrderListSectionResponse = (MobileOrderListSectionResponse) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    errorScreenModel = mobileOrderListSectionResponse.getErrorScreenModel();
                    if (errorScreenModel != null) {
                        MobileOrderHomeMapViewModel.this.updateErrorScreen(errorScreenModel);
                    } else {
                        l0 l0VarMain2 = MobileOrderHomeMapViewModel.this.dispatcherProvider.main();
                        AnonymousClass3 anonymousClass4 = new AnonymousClass3(MobileOrderHomeMapViewModel.this, this.$afterLoadData, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(mobileOrderListSectionResponse);
                        this.label = 4;
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            }
            return Unit.INSTANCE;
            FetchHomeLocationsUseCase fetchListLocationsUseCase3 = MobileOrderHomeMapViewModel.this.useCases.getFetchListLocationsUseCase();
            MobileOrderHomeMapViewModel$cardsActionListener$1 mobileOrderHomeMapViewModel$cardsActionListener$2 = MobileOrderHomeMapViewModel.this.cardsActionListener;
            this.label = 2;
            list$default = FetchHomeLocationsUseCase.getList$default(fetchListLocationsUseCase3, mobileOrderHomeMapViewModel$cardsActionListener$2, false, this, 2, null);
            if (list$default != coroutine_suspended) {
                mobileOrderListSectionResponse = (MobileOrderListSectionResponse) list$default;
                fetchListLocationsUseCase = MobileOrderHomeMapViewModel.this.useCases.getFetchListLocationsUseCase();
                this.L$0 = mobileOrderListSectionResponse;
                this.label = 3;
                if (FetchHomeLocationsUseCase.applyNearbyFilterIfEnabled$default(fetchListLocationsUseCase, null, this, 1, null) != coroutine_suspended) {
                    errorScreenModel = mobileOrderListSectionResponse.getErrorScreenModel();
                    if (errorScreenModel != null) {
                        MobileOrderHomeMapViewModel.this.updateErrorScreen(errorScreenModel);
                    } else {
                        l0 l0VarMain3 = MobileOrderHomeMapViewModel.this.dispatcherProvider.main();
                        AnonymousClass3 anonymousClass5 = new AnonymousClass3(MobileOrderHomeMapViewModel.this, this.$afterLoadData, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(mobileOrderListSectionResponse);
                        this.label = 4;
                    }
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapViewModel$onToggleQuickFilter$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapViewModel$onToggleQuickFilter$1", f = "MobileOrderHomeMapViewModel.kt", i = {1, 2}, l = {72, 73, 76}, m = "invokeSuspend", n = {"listSectionsResponse", "listSectionsResponse"}, s = {"L$0", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nMobileOrderHomeMapViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeMapViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$onToggleQuickFilter$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,213:1\n230#2,5:214\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeMapViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$onToggleQuickFilter$1\n*L\n64#1:214,5\n*E\n"})
    static final class C00421 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $afterFilterApplied;
        final /* synthetic */ String $idFilter;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapViewModel$onToggleQuickFilter$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapViewModel$onToggleQuickFilter$1$3", f = "MobileOrderHomeMapViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function0<Unit> $afterFilterApplied;
            int label;
            final /* synthetic */ MobileOrderHomeMapViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(MobileOrderHomeMapViewModel mobileOrderHomeMapViewModel, Function0<Unit> function0, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = mobileOrderHomeMapViewModel;
                this.$afterFilterApplied = function0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, this.$afterFilterApplied, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.recenterMapToGuestLocation();
                this.this$0.updateUI(this.$afterFilterApplied);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00421(String str, Function0<Unit> function0, Continuation<? super C00421> continuation) {
            super(2, continuation);
            this.$idFilter = str;
            this.$afterFilterApplied = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderHomeMapViewModel.this.new C00421(this.$idFilter, this.$afterFilterApplied, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:24:0x00b9  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00d8, code lost:
        
            if (kotlinx.coroutines.i.g(r1, r2, r25) == r6) goto L26;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object list$default;
            MobileOrderListSectionResponse mobileOrderListSectionResponse;
            rp.e errorScreenModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var = MobileOrderHomeMapViewModel.this._mapScreenState;
                do {
                    value = d0Var.getValue();
                } while (!d0Var.b(value, MobileOrderHomeMapState.copy$default((MobileOrderHomeMapState) value, null, 0, true, null, null, null, null, null, null, null, null, 1787, null)));
                MobileOrderHomeMapViewModel.this.useCases.getToggleFilterUseCase().invoke(this.$idFilter);
                MobileOrderHomeMapViewModel.this.trackActionFilterClick(this.$idFilter);
                FetchHomeLocationsUseCase fetchListLocationsUseCase = MobileOrderHomeMapViewModel.this.useCases.getFetchListLocationsUseCase();
                MobileOrderHomeMapViewModel$cardsActionListener$1 mobileOrderHomeMapViewModel$cardsActionListener$1 = MobileOrderHomeMapViewModel.this.cardsActionListener;
                this.label = 1;
                list$default = FetchHomeLocationsUseCase.getList$default(fetchListLocationsUseCase, mobileOrderHomeMapViewModel$cardsActionListener$1, false, this, 2, null);
                if (list$default != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                list$default = obj;
            } else if (i == 2) {
                mobileOrderListSectionResponse = (MobileOrderListSectionResponse) this.L$0;
                ResultKt.throwOnFailure(obj);
                errorScreenModel = mobileOrderListSectionResponse.getErrorScreenModel();
                if (errorScreenModel != null) {
                    MobileOrderHomeMapViewModel.this.updateErrorScreen(errorScreenModel);
                } else {
                    l0 l0VarMain = MobileOrderHomeMapViewModel.this.dispatcherProvider.main();
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(MobileOrderHomeMapViewModel.this, this.$afterFilterApplied, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(mobileOrderListSectionResponse);
                    this.label = 3;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            mobileOrderListSectionResponse = (MobileOrderListSectionResponse) list$default;
            FetchHomeLocationsUseCase fetchListLocationsUseCase2 = MobileOrderHomeMapViewModel.this.useCases.getFetchListLocationsUseCase();
            this.L$0 = mobileOrderListSectionResponse;
            this.label = 2;
            if (FetchHomeLocationsUseCase.applyNearbyFilterIfEnabled$default(fetchListLocationsUseCase2, null, this, 1, null) != coroutine_suspended) {
                errorScreenModel = mobileOrderListSectionResponse.getErrorScreenModel();
                if (errorScreenModel != null) {
                    MobileOrderHomeMapViewModel.this.updateErrorScreen(errorScreenModel);
                } else {
                    l0 l0VarMain2 = MobileOrderHomeMapViewModel.this.dispatcherProvider.main();
                    AnonymousClass3 anonymousClass4 = new AnonymousClass3(MobileOrderHomeMapViewModel.this, this.$afterFilterApplied, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(mobileOrderListSectionResponse);
                    this.label = 3;
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapViewModel$recenterMapToGuestLocation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapViewModel$recenterMapToGuestLocation$1", f = "MobileOrderHomeMapViewModel.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00431 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00431(Continuation<? super C00431> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderHomeMapViewModel.this.new C00431(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IsGuestOnPropertyUseCase isGuestOnPropertyUseCase = MobileOrderHomeMapViewModel.this.useCases.isGuestOnPropertyUseCase();
                this.label = 1;
                obj = isGuestOnPropertyUseCase.getOnPropertyResult(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((IsGuestOnPropertyUseCase.OnPropertyResult) obj).isOnProperty()) {
                MobileOrderHomeMapViewModel.this.homeMapEventMutableLiveData.postValue(MobileOrderHomeMapEvent.RecenterMap.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapViewModel$updateUI$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapViewModel$updateUI$2", f = "MobileOrderHomeMapViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $afterLoadData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$afterLoadData = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$afterLoadData, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$afterLoadData.invoke();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapViewModel$cardsActionListener$1] */
    @Inject
    public MobileOrderHomeMapViewModel(@NotNull MobileOrderHomeUseCases mobileOrderHomeUseCases, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull yp.b bVar, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull MobileOrderHomeMapAnalyticsManager mobileOrderHomeMapAnalyticsManager) {
        Intrinsics.checkNotNullParameter(mobileOrderHomeUseCases, "useCases");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(mobileOrderHomeMapAnalyticsManager, "analyticsManager");
        this.useCases = mobileOrderHomeUseCases;
        this.dispatcherProvider = bVar;
        this.copyProvider = mobileOrderCopyProvider;
        this.analyticsManager = mobileOrderHomeMapAnalyticsManager;
        this.homeMapEventMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
        this.cardsActionListener = new FetchHomeLocationsUseCaseImpl.LocationCardActionListener() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapViewModel$cardsActionListener$1
            @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FetchHomeLocationsUseCaseImpl.LocationCardActionListener
            public void onGetDirectionsCtaClicked(String facilityId) {
                Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            }
        };
        d0<MobileOrderHomeMapState> d0VarA = s0.a(new MobileOrderHomeMapState(mobileOrderCopyProvider.getHomeScreenTitle(), mobileOrderCopyProvider.getHomeMapScreenAppBarIcon(), false, null, null, null, null, null, null, mobileOrderCopyProvider.getHomeListScreenTitleContentDescription(), mobileOrderCopyProvider.getHomeMapScreenAppBarIconContentDescription(), 508, null));
        this._mapScreenState = d0VarA;
        this.mapScreenState = zm0.k.c(d0VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f2 recenterMapToGuestLocation() {
        return kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00431(null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackActionFilterClick(String idFilter) {
        this.analyticsManager.trackActionFilterClick(idFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateErrorScreen(rp.e errorScreenModel) {
        Object value;
        d0<MobileOrderHomeMapState> d0Var = this._mapScreenState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, MobileOrderHomeMapState.copy$default((MobileOrderHomeMapState) value, null, 0, false, null, null, null, null, null, rp.e.b(errorScreenModel, 0, 0L, 0L, 0L, (String) null, 0L, 0L, this.copyProvider.getErrorGettingAvailabilityServiceCopyMap(), 0L, 0L, this.copyProvider.getErrorGettingAvailabilityServiceCtaMap(), false, new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.o
            public final Object invoke() {
                return MobileOrderHomeMapViewModel.updateErrorScreen$lambda$0$0(this.a);
            }
        }, 2927, (Object) null), null, null, 1787, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateErrorScreen$lambda$0$0(MobileOrderHomeMapViewModel mobileOrderHomeMapViewModel) {
        mobileOrderHomeMapViewModel.homeMapEventMutableLiveData.postValue(MobileOrderHomeMapEvent.ReloadLocationsList.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void updateUI(Function0<Unit> afterLoadData) throws NoWhenBranchMatchedException {
        Object value;
        MobileOrderHomeMapState mobileOrderHomeMapState;
        String viewFiltersText;
        String hideFiltersText;
        String showListText;
        String quickFiltersText;
        ArrayList arrayList;
        QuickFiltersModel quickFiltersModelInvoke = this.useCases.getGetQuickFiltersUseCase().invoke(GetQuickFiltersUseCase.QuickFiltersScreen.MAP);
        d0<MobileOrderHomeMapState> d0Var = this._mapScreenState;
        do {
            value = d0Var.getValue();
            mobileOrderHomeMapState = (MobileOrderHomeMapState) value;
            viewFiltersText = quickFiltersModelInvoke.getViewFiltersText();
            hideFiltersText = quickFiltersModelInvoke.getHideFiltersText();
            showListText = quickFiltersModelInvoke.getShowListText();
            quickFiltersText = quickFiltersModelInvoke.getQuickFiltersText();
            List<QuickFilterToggleModel> quickFiltersOptions = quickFiltersModelInvoke.getQuickFiltersOptions();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(quickFiltersOptions, 10));
            Iterator<T> it = quickFiltersOptions.iterator();
            while (it.hasNext()) {
                arrayList.add(QuickFilterToggleModelKt.toComposeModel((QuickFilterToggleModel) it.next()));
            }
        } while (!d0Var.b(value, MobileOrderHomeMapState.copy$default(mobileOrderHomeMapState, null, 0, false, viewFiltersText, hideFiltersText, showListText, quickFiltersText, arrayList, null, null, null, 1795, null)));
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.main(), (r0) null, new AnonymousClass2(afterLoadData, null), 2, (Object) null);
    }

    public final void buildLocationValidatorContentOverride(@NotNull com.disney.wdpro.fnb.commons.compose.ui.components.filters.n filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.homeMapEventMutableLiveData.postValue(new MobileOrderHomeMapEvent.LocationValidatorContent(filter, CollectionsKt.listOf(new ContentModel[]{new ContentModel(this.copyProvider.getNearbyLocationServicesDisabledTitlePage(), this.copyProvider.getNearbyLocationServicesDisabledHeader(), this.copyProvider.getNearbyLocationServicesDisabledSubHeader(), this.copyProvider.getNearbyLocationServicesDisabledPrimaryButton(), (String) null, cq.a.LOCATION_DISABLED, 16, (DefaultConstructorMarker) null), new ContentModel(this.copyProvider.getNearbyPreciseLocationDisabledHeader(), this.copyProvider.getNearbyPreciseLocationDisabledHeader(), this.copyProvider.getNearbyPreciseLocationDisabledSubHeader(), this.copyProvider.getNearbyPreciseLocationDisabledPrimaryButton(), (String) null, cq.a.PRECISE_LOCATION, 16, (DefaultConstructorMarker) null)}), this.copyProvider.getNearbyLocationServicesDisabledHeader()));
    }

    public final void checkIfNeedToReloadList() {
        if (((MobileOrderHomeMapState) this._mapScreenState.getValue()).getLoading() || !this.useCases.getLocationServicesUseCase().checkIfLocationServicesChangedNoUpdate() || (this.homeMapEventMutableLiveData.getValue() instanceof MobileOrderHomeMapEvent.LocationValidatorContent)) {
            return;
        }
        this.homeMapEventMutableLiveData.postValue(MobileOrderHomeMapEvent.ReloadLocationsList.INSTANCE);
    }

    @NotNull
    public final m0<MobileOrderHomeMapEvent> getHomeMapEvents() {
        return this.homeMapEventMutableLiveData;
    }

    @NotNull
    public final StateFlow<MobileOrderHomeMapState> getMapScreenState() {
        return this.mapScreenState;
    }

    public final void loadData(@NotNull Function0<Unit> afterLoadData) {
        Intrinsics.checkNotNullParameter(afterLoadData, "afterLoadData");
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new AnonymousClass1(afterLoadData, null), 2, (Object) null);
    }

    public final void onToggleQuickFilter(@NotNull String idFilter, @NotNull Function0<Unit> afterFilterApplied) {
        Intrinsics.checkNotNullParameter(idFilter, "idFilter");
        Intrinsics.checkNotNullParameter(afterFilterApplied, "afterFilterApplied");
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00421(idFilter, afterFilterApplied, null), 2, (Object) null);
    }

    public final void trackActionShowList() {
        this.analyticsManager.trackActionShowList();
    }

    public final void trackViewHideFilterAction(boolean expanded) {
        this.analyticsManager.trackActionViewHideFilters(expanded);
    }
}
