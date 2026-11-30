package com.disney.wdpro.dinecheckin.walkup.search.detail;

import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.dinecheckin.analytics.WalkUpAnalyticsHelper;
import com.disney.wdpro.dinecheckin.common.DefaultDispatcherProvider;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import com.disney.wdpro.dinecheckin.walkup.search.detail.model.WalkUpRestaurantDetailState;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.google.common.base.p;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B3\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001e0&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/detail/WalkUpRestaurantDetailViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;", "walkUpAnalyticsHelper", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;", "dineReservationDataProvider", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;)V", "", "initializedState", "()V", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "searchResult", "startFlow", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "item", "onJoinWalkUpListClicked", "Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dinecheckin/walkup/search/detail/model/WalkUpRestaurantDetailState;", "state", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "", "", WalkUpAnalyticsHelper.WALK_UP_AFFILIATIONS, "Ljava/util/List;", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "Landroidx/lifecycle/m0;", "getStateLiveData", "()Landroidx/lifecycle/m0;", "stateLiveData", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpRestaurantDetailViewModel extends r1 implements d0 {
    public static final int $stable = 8;

    @Nullable
    private List<String> affiliations;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @NotNull
    private final DineReservationDataProvider dineReservationDataProvider;

    @NotNull
    private final DispatcherProvider dispatcherProvider;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @Nullable
    private WalkUpSearchResultDA.Model searchResult;

    @NotNull
    private final SingleLiveEventMediator<WalkUpRestaurantDetailState> state;

    @NotNull
    private final WalkUpAnalyticsHelper walkUpAnalyticsHelper;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.search.detail.WalkUpRestaurantDetailViewModel$startFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.search.detail.WalkUpRestaurantDetailViewModel$startFlow$1", f = "WalkUpRestaurantDetailViewModel.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ WalkUpSearchResultDA.Model $searchResult;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WalkUpSearchResultDA.Model model, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$searchResult = model;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WalkUpRestaurantDetailViewModel.this.new AnonymousClass1(this.$searchResult, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            WalkUpRestaurantDetailViewModel walkUpRestaurantDetailViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WalkUpRestaurantDetailViewModel.this.searchResult = this.$searchResult;
                WalkUpRestaurantDetailViewModel walkUpRestaurantDetailViewModel2 = WalkUpRestaurantDetailViewModel.this;
                DineReservationDataProvider dineReservationDataProvider = walkUpRestaurantDetailViewModel2.dineReservationDataProvider;
                this.L$0 = walkUpRestaurantDetailViewModel2;
                this.label = 1;
                Object objRetrieveProfileAffiliations = dineReservationDataProvider.retrieveProfileAffiliations(this);
                if (objRetrieveProfileAffiliations == coroutine_suspended) {
                    return coroutine_suspended;
                }
                walkUpRestaurantDetailViewModel = walkUpRestaurantDetailViewModel2;
                obj = objRetrieveProfileAffiliations;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                walkUpRestaurantDetailViewModel = (WalkUpRestaurantDetailViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            walkUpRestaurantDetailViewModel.affiliations = (List) obj;
            WalkUpRestaurantDetailViewModel.this.initializedState();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public WalkUpRestaurantDetailViewModel(@NotNull WalkUpAnalyticsHelper walkUpAnalyticsHelper, @NotNull LiveConfigurations liveConfigurations, @NotNull DineReservationDataProvider dineReservationDataProvider, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider, @NotNull DispatcherProvider dispatcherProvider) {
        Intrinsics.checkNotNullParameter(walkUpAnalyticsHelper, "walkUpAnalyticsHelper");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(dineReservationDataProvider, "dineReservationDataProvider");
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
        this.walkUpAnalyticsHelper = walkUpAnalyticsHelper;
        this.liveConfigurations = liveConfigurations;
        this.dineReservationDataProvider = dineReservationDataProvider;
        this.copyProvider = dineCheckInCopyProvider;
        this.dispatcherProvider = dispatcherProvider;
        this.state = new SingleLiveEventMediator<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializedState() {
        p partySize;
        p waitMinutes;
        WalkUpSearchResultDA.Model model = this.searchResult;
        if (model != null) {
            SingleLiveEventMediator<WalkUpRestaurantDetailState> singleLiveEventMediator = this.state;
            WaitTimeStatus waitTimeStatus = model.getWaitTimeStatus();
            String basedOnPartySize = null;
            String strValueOf = String.valueOf((waitTimeStatus == null || (waitMinutes = waitTimeStatus.getWaitMinutes()) == null) ? null : (Integer) waitMinutes.c());
            LiveConfigurations liveConfigurations = this.liveConfigurations;
            ExperienceInfo.Strings.KeyBuilder finderDetailMinEstWait = new ExperienceInfo.Strings.KeyBuilder().getFinderDetailMinEstWait();
            Intrinsics.checkNotNullExpressionValue(finderDetailMinEstWait, "getFinderDetailMinEstWait(...)");
            String finderStringByKey = liveConfigurations.getFinderStringByKey(finderDetailMinEstWait);
            WaitTimeStatus waitTimeStatus2 = model.getWaitTimeStatus();
            if (waitTimeStatus2 != null && (partySize = waitTimeStatus2.getPartySize()) != null) {
                DineCheckInCopyProvider dineCheckInCopyProvider = this.copyProvider;
                Object objC = partySize.c();
                Intrinsics.checkNotNullExpressionValue(objC, "get(...)");
                basedOnPartySize = dineCheckInCopyProvider.formatBasedOnPartySize(((Number) objC).intValue());
            }
            singleLiveEventMediator.postValue(new WalkUpRestaurantDetailState.Initialized(model, strValueOf, finderStringByKey, basedOnPartySize, this.copyProvider.getWalkUpReservationTooFarMessage(), this.copyProvider.getWalkUpReservationTooFarMessageAccessibility(), this.copyProvider.getWalkUpReservationUnavailableMessage(), this.copyProvider.getWalkUpReservationUnavailableMessageAccessibility()));
            this.walkUpAnalyticsHelper.trackStateFinderDetail(model.getFinderItem());
        }
    }

    @NotNull
    public final m0<WalkUpRestaurantDetailState> getStateLiveData() {
        return this.state;
    }

    public final void onJoinWalkUpListClicked(@NotNull WalkUpSearchResultDA.Model item) {
        p waitMinutes;
        Intrinsics.checkNotNullParameter(item, "item");
        WalkUpAnalyticsHelper walkUpAnalyticsHelper = this.walkUpAnalyticsHelper;
        x finderItem = item.getFinderItem();
        WaitTimeStatus waitTimeStatus = item.getWaitTimeStatus();
        walkUpAnalyticsHelper.trackActionJoinWalkUpList(finderItem, (waitTimeStatus == null || (waitMinutes = waitTimeStatus.getWaitMinutes()) == null) ? null : (Integer) waitMinutes.c(), this.affiliations);
        this.state.setValue(new WalkUpRestaurantDetailState.JoinWalkUpListSelected(item));
    }

    public final void startFlow(@Nullable WalkUpSearchResultDA.Model searchResult) {
        i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new AnonymousClass1(searchResult, null), 2, (Object) null);
    }

    public /* synthetic */ WalkUpRestaurantDetailViewModel(WalkUpAnalyticsHelper walkUpAnalyticsHelper, LiveConfigurations liveConfigurations, DineReservationDataProvider dineReservationDataProvider, DineCheckInCopyProvider dineCheckInCopyProvider, DispatcherProvider dispatcherProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(walkUpAnalyticsHelper, liveConfigurations, dineReservationDataProvider, dineCheckInCopyProvider, (i & 16) != 0 ? new DefaultDispatcherProvider() : dispatcherProvider);
    }
}
