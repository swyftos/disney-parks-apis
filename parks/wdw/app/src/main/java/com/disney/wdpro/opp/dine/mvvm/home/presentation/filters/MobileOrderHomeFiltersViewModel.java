package com.disney.wdpro.opp.dine.mvvm.home.presentation.filters;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.fnb.commons.compose.ui.components.filters.m;
import com.disney.wdpro.fnb.commons.compose.ui.components.filters.n;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.MobileOrderHomeUseCases;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.core.ext.FilterExtensionsKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilter;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilterId;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.filtersheet.MobileOrderHomeFiltersSheetAnalyticsManager;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.k;
import po0.s0;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002CDB3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u0014J\r\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u0017J\u0015\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010\u0014J\u0015\u0010!\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001b¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0015¢\u0006\u0004\b#\u0010\u0017J\r\u0010$\u001a\u00020\u0015¢\u0006\u0004\b$\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020/028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010%R\u001a\u00109\u001a\u0002088\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010=\u001a\u0002088\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010:\u001a\u0004\b>\u0010<R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020+0?8F¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "filtersRepository", "Loq/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;", "useCases", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/filtersheet/MobileOrderHomeFiltersSheetAnalyticsManager;", "analyticsManager", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;Loq/b;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/filtersheet/MobileOrderHomeFiltersSheetAnalyticsManager;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/m;", "createGroupFilters", "()Ljava/util/List;", "Lkotlinx/coroutines/f2;", "updateFilterSheet", "()Lkotlinx/coroutines/f2;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackActionFilterReset", "()V", "trackActionApplyFilter", "fetchFilters", "applyFilters", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "filterToggle", "onToggleFilter", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;)Lkotlinx/coroutines/f2;", "resetFilters", "filter", "buildLocationValidatorContentOverride", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;)V", "checkIfNeedToReloadList", "trackActionFilterClose", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "Loq/b;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/filtersheet/MobileOrderHomeFiltersSheetAnalyticsManager;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$MobileOrderHomeFiltersEvent;", "homeFilterEventMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lpo0/d0;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$MobileOrderFiltersState;", "_filterScreenState", "Lpo0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "filterScreenState", "Lkotlinx/coroutines/flow/StateFlow;", "getFilterScreenState", "()Lkotlinx/coroutines/flow/StateFlow;", "filtersRepositoryCopy", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "applyFilterCtaText", "Ljava/lang/String;", "getApplyFilterCtaText$opp_dine_ui_release", "()Ljava/lang/String;", "resetFiltersCtaText", "getResetFiltersCtaText$opp_dine_ui_release", "Landroidx/lifecycle/m0;", "getHomeFiltersEvents", "()Landroidx/lifecycle/m0;", "homeFiltersEvents", "MobileOrderHomeFiltersEvent", "MobileOrderFiltersState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeFiltersViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeFiltersViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n1563#2:183\n1634#2,3:184\n1563#2:187\n1634#2,3:188\n1563#2:191\n1634#2,3:192\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeFiltersViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel\n*L\n85#1:183\n85#1:184,3\n92#1:187\n92#1:188,3\n99#1:191\n99#1:192,3\n*E\n"})
public final class MobileOrderHomeFiltersViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<MobileOrderFiltersState> _filterScreenState;

    @NotNull
    private final MobileOrderHomeFiltersSheetAnalyticsManager analyticsManager;

    @NotNull
    private final String applyFilterCtaText;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final oq.b dispatcherProvider;

    @NotNull
    private final StateFlow<MobileOrderFiltersState> filterScreenState;

    @NotNull
    private final MobileOrderFiltersRepository filtersRepository;

    @NotNull
    private MobileOrderFiltersRepository filtersRepositoryCopy;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderHomeFiltersEvent> homeFilterEventMutableLiveData;

    @NotNull
    private final String resetFiltersCtaText;

    @NotNull
    private final MobileOrderHomeUseCases useCases;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ>\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b \u0010\u000e¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$MobileOrderFiltersState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/m;", "filterGroups", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "titleFiltersApplied", "titleFiltersAppliedContentDescription", "closeButtonContentDescription", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$MobileOrderFiltersState;", "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "()I", "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getFilterGroups", "Ljava/lang/String;", "getTitleFiltersApplied", "getTitleFiltersAppliedContentDescription", "getCloseButtonContentDescription", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MobileOrderFiltersState {
        public static final int $stable = 8;

        @NotNull
        private final String closeButtonContentDescription;

        @NotNull
        private final List<m> filterGroups;

        @NotNull
        private final String titleFiltersApplied;

        @NotNull
        private final String titleFiltersAppliedContentDescription;

        public MobileOrderFiltersState() {
            this(null, null, null, null, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MobileOrderFiltersState copy$default(MobileOrderFiltersState mobileOrderFiltersState, List list, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                list = mobileOrderFiltersState.filterGroups;
            }
            if ((i & 2) != 0) {
                str = mobileOrderFiltersState.titleFiltersApplied;
            }
            if ((i & 4) != 0) {
                str2 = mobileOrderFiltersState.titleFiltersAppliedContentDescription;
            }
            if ((i & 8) != 0) {
                str3 = mobileOrderFiltersState.closeButtonContentDescription;
            }
            return mobileOrderFiltersState.copy(list, str, str2, str3);
        }

        @NotNull
        public final List<m> component1() {
            return this.filterGroups;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleFiltersApplied() {
            return this.titleFiltersApplied;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitleFiltersAppliedContentDescription() {
            return this.titleFiltersAppliedContentDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCloseButtonContentDescription() {
            return this.closeButtonContentDescription;
        }

        @NotNull
        public final MobileOrderFiltersState copy(@NotNull List<m> filterGroups, @NotNull String titleFiltersApplied, @NotNull String titleFiltersAppliedContentDescription, @NotNull String closeButtonContentDescription) {
            Intrinsics.checkNotNullParameter(filterGroups, "filterGroups");
            Intrinsics.checkNotNullParameter(titleFiltersApplied, "titleFiltersApplied");
            Intrinsics.checkNotNullParameter(titleFiltersAppliedContentDescription, "titleFiltersAppliedContentDescription");
            Intrinsics.checkNotNullParameter(closeButtonContentDescription, "closeButtonContentDescription");
            return new MobileOrderFiltersState(filterGroups, titleFiltersApplied, titleFiltersAppliedContentDescription, closeButtonContentDescription);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MobileOrderFiltersState)) {
                return false;
            }
            MobileOrderFiltersState mobileOrderFiltersState = (MobileOrderFiltersState) other;
            return Intrinsics.areEqual(this.filterGroups, mobileOrderFiltersState.filterGroups) && Intrinsics.areEqual(this.titleFiltersApplied, mobileOrderFiltersState.titleFiltersApplied) && Intrinsics.areEqual(this.titleFiltersAppliedContentDescription, mobileOrderFiltersState.titleFiltersAppliedContentDescription) && Intrinsics.areEqual(this.closeButtonContentDescription, mobileOrderFiltersState.closeButtonContentDescription);
        }

        @NotNull
        public final String getCloseButtonContentDescription() {
            return this.closeButtonContentDescription;
        }

        @NotNull
        public final List<m> getFilterGroups() {
            return this.filterGroups;
        }

        @NotNull
        public final String getTitleFiltersApplied() {
            return this.titleFiltersApplied;
        }

        @NotNull
        public final String getTitleFiltersAppliedContentDescription() {
            return this.titleFiltersAppliedContentDescription;
        }

        public int hashCode() {
            return (((((this.filterGroups.hashCode() * 31) + this.titleFiltersApplied.hashCode()) * 31) + this.titleFiltersAppliedContentDescription.hashCode()) * 31) + this.closeButtonContentDescription.hashCode();
        }

        @NotNull
        public String toString() {
            return "MobileOrderFiltersState(filterGroups=" + this.filterGroups + ", titleFiltersApplied=" + this.titleFiltersApplied + ", titleFiltersAppliedContentDescription=" + this.titleFiltersAppliedContentDescription + ", closeButtonContentDescription=" + this.closeButtonContentDescription + ")";
        }

        public MobileOrderFiltersState(@NotNull List<m> list, @NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(list, "filterGroups");
            Intrinsics.checkNotNullParameter(str, "titleFiltersApplied");
            Intrinsics.checkNotNullParameter(str2, "titleFiltersAppliedContentDescription");
            Intrinsics.checkNotNullParameter(str3, "closeButtonContentDescription");
            this.filterGroups = list;
            this.titleFiltersApplied = str;
            this.titleFiltersAppliedContentDescription = str2;
            this.closeButtonContentDescription = str3;
        }

        public /* synthetic */ MobileOrderFiltersState(List list, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str, (i & 4) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str2, (i & 8) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str3);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$MobileOrderHomeFiltersEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "LocationValidatorContent", "ReloadLocationsList", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$MobileOrderHomeFiltersEvent$LocationValidatorContent;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$MobileOrderHomeFiltersEvent$ReloadLocationsList;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderHomeFiltersEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$MobileOrderHomeFiltersEvent$LocationValidatorContent;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$MobileOrderHomeFiltersEvent;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "filter", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "content", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "header", "<init>", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;Ljava/util/List;Ljava/lang/String;)V", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "getFilter", "()Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "Ljava/util/List;", "getContent", "()Ljava/util/List;", "Ljava/lang/String;", "getHeader", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LocationValidatorContent extends MobileOrderHomeFiltersEvent {
            public static final int $stable = 8;

            @NotNull
            private final List<ContentModel> content;

            @NotNull
            private final n filter;

            @NotNull
            private final String header;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LocationValidatorContent(@NotNull n nVar, @NotNull List<ContentModel> list, @NotNull String str) {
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
            public final n getFilter() {
                return this.filter;
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$MobileOrderHomeFiltersEvent$ReloadLocationsList;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$MobileOrderHomeFiltersEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ReloadLocationsList extends MobileOrderHomeFiltersEvent {
            public static final int $stable = 0;

            @NotNull
            public static final ReloadLocationsList INSTANCE = new ReloadLocationsList();

            private ReloadLocationsList() {
                super(null);
            }
        }

        public /* synthetic */ MobileOrderHomeFiltersEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderHomeFiltersEvent() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersViewModel$fetchFilters$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersViewModel$fetchFilters$1", f = "MobileOrderHomeFiltersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderHomeFiltersViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderHomeFiltersViewModel mobileOrderHomeFiltersViewModel = MobileOrderHomeFiltersViewModel.this;
            mobileOrderHomeFiltersViewModel.filtersRepositoryCopy = mobileOrderHomeFiltersViewModel.filtersRepository.clone();
            MobileOrderHomeFiltersViewModel.this.updateFilterSheet();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersViewModel$onToggleFilter$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersViewModel$onToggleFilter$1", f = "MobileOrderHomeFiltersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00351 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ n $filterToggle;
        int label;
        final /* synthetic */ MobileOrderHomeFiltersViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00351(n nVar, MobileOrderHomeFiltersViewModel mobileOrderHomeFiltersViewModel, Continuation<? super C00351> continuation) {
            super(2, continuation);
            this.$filterToggle = nVar;
            this.this$0 = mobileOrderHomeFiltersViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00351(this.$filterToggle, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String strD = this.$filterToggle.d();
            if (strD != null) {
                this.this$0.filtersRepositoryCopy.toggleFilter(strD);
            }
            this.this$0.updateFilterSheet();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersViewModel$resetFilters$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersViewModel$resetFilters$1", f = "MobileOrderHomeFiltersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00361 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00361(Continuation<? super C00361> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderHomeFiltersViewModel.this.new C00361(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderHomeFiltersViewModel.this.trackActionFilterReset();
            MobileOrderHomeFiltersViewModel.this.filtersRepositoryCopy.reset();
            MobileOrderHomeFiltersViewModel.this.updateFilterSheet();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersViewModel$trackActionFilterClose$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersViewModel$trackActionFilterClose$1", f = "MobileOrderHomeFiltersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00371 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00371(Continuation<? super C00371> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderHomeFiltersViewModel.this.new C00371(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderHomeFiltersViewModel.this.analyticsManager.trackActionFilterClose();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersViewModel$updateFilterSheet$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersViewModel$updateFilterSheet$1", f = "MobileOrderHomeFiltersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMobileOrderHomeFiltersViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeFiltersViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$updateFilterSheet$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,182:1\n230#2,5:183\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeFiltersViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$updateFilterSheet$1\n*L\n110#1:183,5\n*E\n"})
    static final class C00381 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00381(Continuation<? super C00381> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderHomeFiltersViewModel.this.new C00381(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<m> listCreateGroupFilters = MobileOrderHomeFiltersViewModel.this.createGroupFilters();
            String strFilterSheetScreenTitle = MobileOrderHomeFiltersViewModel.this.copyProvider.filterSheetScreenTitle(MobileOrderHomeFiltersViewModel.this.filtersRepositoryCopy.countFiltersApplied());
            d0 d0Var = MobileOrderHomeFiltersViewModel.this._filterScreenState;
            MobileOrderHomeFiltersViewModel mobileOrderHomeFiltersViewModel = MobileOrderHomeFiltersViewModel.this;
            do {
                value = d0Var.getValue();
            } while (!d0Var.c(value, ((MobileOrderFiltersState) value).copy(listCreateGroupFilters, strFilterSheetScreenTitle, mobileOrderHomeFiltersViewModel.copyProvider.filterSheetScreenTitleAccessibility(strFilterSheetScreenTitle), mobileOrderHomeFiltersViewModel.copyProvider.getHomeListScreenAppBarIconContentDescription())));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MobileOrderHomeFiltersViewModel(@NotNull MobileOrderFiltersRepository mobileOrderFiltersRepository, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull oq.b bVar, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull MobileOrderHomeUseCases mobileOrderHomeUseCases, @NotNull MobileOrderHomeFiltersSheetAnalyticsManager mobileOrderHomeFiltersSheetAnalyticsManager) {
        Intrinsics.checkNotNullParameter(mobileOrderFiltersRepository, "filtersRepository");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(mobileOrderHomeUseCases, "useCases");
        Intrinsics.checkNotNullParameter(mobileOrderHomeFiltersSheetAnalyticsManager, "analyticsManager");
        this.filtersRepository = mobileOrderFiltersRepository;
        this.dispatcherProvider = bVar;
        this.copyProvider = mobileOrderCopyProvider;
        this.useCases = mobileOrderHomeUseCases;
        this.analyticsManager = mobileOrderHomeFiltersSheetAnalyticsManager;
        this.homeFilterEventMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
        d0<MobileOrderFiltersState> d0VarA = s0.a(new MobileOrderFiltersState(null, null, null, null, 15, null));
        this._filterScreenState = d0VarA;
        this.filterScreenState = k.c(d0VarA);
        this.filtersRepositoryCopy = mobileOrderFiltersRepository.clone();
        this.applyFilterCtaText = mobileOrderCopyProvider.getFilterSheetApplyCta();
        this.resetFiltersCtaText = mobileOrderCopyProvider.getFilterSheetResetCta();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<m> createGroupFilters() {
        List listEmptyList;
        List listEmptyList2;
        List listEmptyList3;
        Map<String, List<MobileOrderFilter>> filterSheet = this.filtersRepositoryCopy.getFilterSheet();
        MobileOrderFilterId mobileOrderFilterId = MobileOrderFilterId.POPULAR;
        List<MobileOrderFilter> list = filterSheet.get(mobileOrderFilterId.getId());
        List<MobileOrderFilter> list2 = filterSheet.get(MobileOrderFilterId.LOCATIONS.getId());
        List<MobileOrderFilter> list3 = filterSheet.get(MobileOrderFilterId.RESORTS.getId());
        String id = mobileOrderFilterId.getId();
        String filterSheetPopularFilters = this.copyProvider.getFilterSheetPopularFilters();
        if (list != null) {
            List<MobileOrderFilter> list4 = list;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it = list4.iterator();
            while (it.hasNext()) {
                listEmptyList.add(FilterExtensionsKt.toFilterToggleModel((MobileOrderFilter) it.next()));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        m mVar = new m(id, filterSheetPopularFilters, listEmptyList);
        String id2 = MobileOrderFilterId.LOCATIONS.getId();
        String filterSheetLocationsFilter = this.copyProvider.getFilterSheetLocationsFilter();
        if (list2 != null) {
            List<MobileOrderFilter> list5 = list2;
            listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it2 = list5.iterator();
            while (it2.hasNext()) {
                listEmptyList2.add(FilterExtensionsKt.toFilterToggleModel((MobileOrderFilter) it2.next()));
            }
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        m mVar2 = new m(id2, filterSheetLocationsFilter, listEmptyList2);
        String id3 = MobileOrderFilterId.RESORTS.getId();
        String filterSheetResortsFilter = this.copyProvider.getFilterSheetResortsFilter();
        if (list3 != null) {
            List<MobileOrderFilter> list6 = list3;
            listEmptyList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
            Iterator<T> it3 = list6.iterator();
            while (it3.hasNext()) {
                listEmptyList3.add(FilterExtensionsKt.toFilterToggleModel((MobileOrderFilter) it3.next()));
            }
        } else {
            listEmptyList3 = CollectionsKt.emptyList();
        }
        return CollectionsKt.listOf(new m[]{mVar, mVar2, new m(id3, filterSheetResortsFilter, listEmptyList3)});
    }

    private final void trackActionApplyFilter() {
        this.analyticsManager.trackActionFilterApply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackActionFilterReset() {
        this.analyticsManager.trackActionFilterReset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f2 updateFilterSheet() {
        return i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00381(null), 2, (Object) null);
    }

    public final void applyFilters() {
        this.filtersRepository.update(this.filtersRepositoryCopy.getFilterMap());
        trackActionApplyFilter();
    }

    public final void buildLocationValidatorContentOverride(@NotNull n filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.homeFilterEventMutableLiveData.setValue(new MobileOrderHomeFiltersEvent.LocationValidatorContent(filter, CollectionsKt.listOf(new ContentModel[]{new ContentModel(this.copyProvider.getNearbyLocationServicesDisabledTitlePage(), this.copyProvider.getNearbyLocationServicesDisabledHeader(), this.copyProvider.getNearbyLocationServicesDisabledSubHeader(), this.copyProvider.getNearbyLocationServicesDisabledPrimaryButton(), (String) null, sq.a.LOCATION_DISABLED, 16, (DefaultConstructorMarker) null), new ContentModel(this.copyProvider.getNearbyPreciseLocationDisabledHeader(), this.copyProvider.getNearbyPreciseLocationDisabledHeader(), this.copyProvider.getNearbyPreciseLocationDisabledSubHeader(), this.copyProvider.getNearbyPreciseLocationDisabledPrimaryButton(), (String) null, sq.a.PRECISE_LOCATION, 16, (DefaultConstructorMarker) null)}), this.copyProvider.getNearbyLocationServicesDisabledHeader()));
    }

    public final void checkIfNeedToReloadList() {
        if (this.useCases.getLocationServicesUseCase().checkIfLocationServicesChangedNoUpdate()) {
            this.homeFilterEventMutableLiveData.setValue(MobileOrderHomeFiltersEvent.ReloadLocationsList.INSTANCE);
        }
    }

    @NotNull
    public final f2 fetchFilters() {
        return i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new AnonymousClass1(null), 2, (Object) null);
    }

    @NotNull
    /* JADX INFO: renamed from: getApplyFilterCtaText$opp_dine_ui_release, reason: from getter */
    public final String getApplyFilterCtaText() {
        return this.applyFilterCtaText;
    }

    @NotNull
    public final StateFlow<MobileOrderFiltersState> getFilterScreenState() {
        return this.filterScreenState;
    }

    @NotNull
    public final m0<MobileOrderHomeFiltersEvent> getHomeFiltersEvents() {
        return this.homeFilterEventMutableLiveData;
    }

    @NotNull
    /* JADX INFO: renamed from: getResetFiltersCtaText$opp_dine_ui_release, reason: from getter */
    public final String getResetFiltersCtaText() {
        return this.resetFiltersCtaText;
    }

    @NotNull
    public final f2 onToggleFilter(@NotNull n filterToggle) {
        Intrinsics.checkNotNullParameter(filterToggle, "filterToggle");
        return i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00351(filterToggle, this, null), 2, (Object) null);
    }

    @NotNull
    public final f2 resetFilters() {
        return i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00361(null), 2, (Object) null);
    }

    public final void trackActionFilterClose() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00371(null), 2, (Object) null);
    }
}
