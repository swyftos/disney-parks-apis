package com.disney.wdpro.sag.store_list_uplift.presentation;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list_uplift.MobileCheckoutStoreListUpLiftEventRecorder;
import com.disney.wdpro.sag.store_list_uplift.domain.LocationUpdatesProvider;
import com.disney.wdpro.sag.store_list_uplift.domain.usecase.StoreListUpliftUseCases;
import com.disney.wdpro.sag.store_list_uplift.domain.usecase.model.FacilityStoresResult;
import com.disney.wdpro.sag.store_list_uplift.domain.usecase.model.GetParticipantStoresModel;
import com.disney.wdpro.sag.store_list_uplift.domain.usecase.model.ParticipantType;
import com.disney.wdpro.sag.store_list_uplift.monitoring.StoreListUpliftAnalyticsHelper;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.CurrentStoreSectionModel;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreClickEvent;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreenModel;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.c0;
import zm0.d0;
import zm0.h0;
import zm0.j0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 P2\u00020\u0001:\u0002QPBA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0016¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0016¢\u0006\u0004\b$\u0010#J\r\u0010%\u001a\u00020\u0016¢\u0006\u0004\b%\u0010#J\r\u0010&\u001a\u00020\u0016¢\u0006\u0004\b&\u0010#J\r\u0010'\u001a\u00020\u0016¢\u0006\u0004\b'\u0010#J\r\u0010(\u001a\u00020\u0016¢\u0006\u0004\b(\u0010#J\r\u0010)\u001a\u00020\u0016¢\u0006\u0004\b)\u0010#J\u0015\u0010,\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020\u0016H\u0000¢\u0006\u0004\b.\u0010#J\u000f\u00101\u001a\u00020\u0016H\u0000¢\u0006\u0004\b0\u0010#J\u000f\u00103\u001a\u00020\u0016H\u0000¢\u0006\u0004\b2\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00107R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00108R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00109R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010:R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020<0?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020E0H8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006R"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/StoreListUpliftUseCases;", "useCases", "Lcom/disney/wdpro/sag/store_list_uplift/monitoring/StoreListUpliftAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;", "pastOrdersEventRecorder", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorder;", "storeListUpLiftEventRecorder", "Lyp/b;", "dispatcherProvider", "Lcom/disney/wdpro/sag/store_list_uplift/domain/LocationUpdatesProvider;", "locationUpdatesProvider", "<init>", "(Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/StoreListUpliftUseCases;Lcom/disney/wdpro/sag/store_list_uplift/monitoring/StoreListUpliftAnalyticsHelper;Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder;Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorder;Lyp/b;Lcom/disney/wdpro/sag/store_list_uplift/domain/LocationUpdatesProvider;)V", "", "exception", "Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorder$ErrorType;", "errorType", "", "handleLoadFailure", "(Ljava/lang/Throwable;Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorder$ErrorType;)V", "Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/FacilityStoresResult;", "result", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListScreenModel;", "buildScreenModel", "(Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/FacilityStoresResult;)Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListScreenModel;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreClickEvent;", "event", "onStoreSelected", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreClickEvent;)V", "launchTutorial", "()V", "handlePurchaseHistoryAnalytics", "recordPastOrdersSecondaryLoginBegin", "recordPastOrdersSecondaryLoginSuccess", "recordPastOrdersSecondaryLoginFailure", "recordPastOrdersSecondaryLoginCancel", "recordCloseBegin", "", "expanded", "onExpandCollapseToggled", "(Z)V", "loadStores$scan_and_go_lib_release", "loadStores", "onResume$scan_and_go_lib_release", "onResume", "onPause$scan_and_go_lib_release", "onPause", "Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/StoreListUpliftUseCases;", "Lcom/disney/wdpro/sag/store_list_uplift/monitoring/StoreListUpliftAnalyticsHelper;", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorder;", "Lyp/b;", "Lcom/disney/wdpro/sag/store_list_uplift/domain/LocationUpdatesProvider;", "Lzm0/d0;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUiState;", "_uiState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lzm0/c0;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel$StoreListUpliftEvent;", "_events", "Lzm0/c0;", "Lzm0/h0;", "events", "Lzm0/h0;", "getEvents", "()Lzm0/h0;", "Lkotlinx/coroutines/f2;", "locationCollectionJob", "Lkotlinx/coroutines/f2;", "Companion", "StoreListUpliftEvent", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class StoreListUpliftViewModel extends r1 {

    @NotNull
    private static final String ENTITY_TYPE_MMC = ";entityType=MerchandiseFacility";

    @NotNull
    private static final String TAG = "StoreListUpliftVM";

    @NotNull
    private final c0<StoreListUpliftEvent> _events;

    @NotNull
    private final d0<StoreListUiState> _uiState;

    @NotNull
    private final StoreListUpliftAnalyticsHelper analyticsHelper;

    @NotNull
    private final yp.b dispatcherProvider;

    @NotNull
    private final MobileCheckoutStoreListEventRecorder eventRecorder;

    @NotNull
    private final h0<StoreListUpliftEvent> events;

    @Nullable
    private f2 locationCollectionJob;

    @NotNull
    private final LocationUpdatesProvider locationUpdatesProvider;

    @NotNull
    private final MobileCheckoutPastOrdersEventRecorder pastOrdersEventRecorder;

    @NotNull
    private final MobileCheckoutStoreListUpLiftEventRecorder storeListUpLiftEventRecorder;

    @NotNull
    private final StateFlow<StoreListUiState> uiState;

    @NotNull
    private final StoreListUpliftUseCases useCases;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel$StoreListUpliftEvent;", "", "<init>", "()V", "NavigateToMyBag", "NavigateToTutorial", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel$StoreListUpliftEvent$NavigateToMyBag;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel$StoreListUpliftEvent$NavigateToTutorial;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class StoreListUpliftEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel$StoreListUpliftEvent$NavigateToMyBag;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel$StoreListUpliftEvent;", "storeId", "", "<init>", "(Ljava/lang/String;)V", "getStoreId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* data */ class NavigateToMyBag extends StoreListUpliftEvent {
            public static final int $stable = 0;

            @NotNull
            private final String storeId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToMyBag(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "storeId");
                this.storeId = str;
            }

            public static /* synthetic */ NavigateToMyBag copy$default(NavigateToMyBag navigateToMyBag, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = navigateToMyBag.storeId;
                }
                return navigateToMyBag.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getStoreId() {
                return this.storeId;
            }

            @NotNull
            public final NavigateToMyBag copy(@NotNull String storeId) {
                Intrinsics.checkNotNullParameter(storeId, "storeId");
                return new NavigateToMyBag(storeId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NavigateToMyBag) && Intrinsics.areEqual(this.storeId, ((NavigateToMyBag) other).storeId);
            }

            @NotNull
            public final String getStoreId() {
                return this.storeId;
            }

            public int hashCode() {
                return this.storeId.hashCode();
            }

            @NotNull
            public String toString() {
                return "NavigateToMyBag(storeId=" + this.storeId + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel$StoreListUpliftEvent$NavigateToTutorial;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel$StoreListUpliftEvent;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class NavigateToTutorial extends StoreListUpliftEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToTutorial INSTANCE = new NavigateToTutorial();

            private NavigateToTutorial() {
                super(null);
            }
        }

        public /* synthetic */ StoreListUpliftEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private StoreListUpliftEvent() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftViewModel$launchTutorial$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftViewModel$launchTutorial$1", f = "StoreListUpliftViewModel.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StoreListUpliftViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = StoreListUpliftViewModel.this._events;
                StoreListUpliftEvent.NavigateToTutorial navigateToTutorial = StoreListUpliftEvent.NavigateToTutorial.INSTANCE;
                this.label = 1;
                if (c0Var.emit(navigateToTutorial, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftViewModel$onStoreSelected$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftViewModel$onStoreSelected$1", f = "StoreListUpliftViewModel.kt", i = {0}, l = {74}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00801 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ StoreClickEvent $event;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00801(StoreClickEvent storeClickEvent, Continuation<? super C00801> continuation) {
            super(2, continuation);
            this.$event = storeClickEvent;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00801 c00801 = StoreListUpliftViewModel.this.new C00801(this.$event, continuation);
            c00801.L$0 = obj;
            return c00801;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StoreListUpliftViewModel.this.eventRecorder.selectStore(new MobileCheckoutStoreListEventRecorder.SelectStoreParams.Begin(null, null, this.$event.getStoreName(), this.$event.getStoreId(), 3, null));
                c0 c0Var = StoreListUpliftViewModel.this._events;
                StoreListUpliftEvent.NavigateToMyBag navigateToMyBag = new StoreListUpliftEvent.NavigateToMyBag(this.$event.getStoreId() + StoreListUpliftViewModel.ENTITY_TYPE_MMC);
                this.L$0 = p0Var;
                this.label = 1;
                if (c0Var.emit(navigateToMyBag, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            StoreListUpliftViewModel storeListUpliftViewModel = StoreListUpliftViewModel.this;
            StoreClickEvent storeClickEvent = this.$event;
            try {
                Result.Companion companion = Result.Companion;
                StoreListUiState storeListUiState = (StoreListUiState) storeListUpliftViewModel._uiState.getValue();
                if (storeListUiState instanceof StoreListUiState.Content) {
                    storeListUpliftViewModel.analyticsHelper.trackActionModuleClick(((StoreListUiState.Content) storeListUiState).getScreenModel(), storeClickEvent.getStoreId(), storeClickEvent.getStoreName(), storeClickEvent.isButtonClick());
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public StoreListUpliftViewModel(@NotNull StoreListUpliftUseCases storeListUpliftUseCases, @NotNull StoreListUpliftAnalyticsHelper storeListUpliftAnalyticsHelper, @NotNull MobileCheckoutPastOrdersEventRecorder mobileCheckoutPastOrdersEventRecorder, @NotNull MobileCheckoutStoreListEventRecorder mobileCheckoutStoreListEventRecorder, @NotNull MobileCheckoutStoreListUpLiftEventRecorder mobileCheckoutStoreListUpLiftEventRecorder, @NotNull yp.b bVar, @NotNull LocationUpdatesProvider locationUpdatesProvider) {
        Intrinsics.checkNotNullParameter(storeListUpliftUseCases, "useCases");
        Intrinsics.checkNotNullParameter(storeListUpliftAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(mobileCheckoutPastOrdersEventRecorder, "pastOrdersEventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutStoreListEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutStoreListUpLiftEventRecorder, "storeListUpLiftEventRecorder");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(locationUpdatesProvider, "locationUpdatesProvider");
        this.useCases = storeListUpliftUseCases;
        this.analyticsHelper = storeListUpliftAnalyticsHelper;
        this.pastOrdersEventRecorder = mobileCheckoutPastOrdersEventRecorder;
        this.eventRecorder = mobileCheckoutStoreListEventRecorder;
        this.storeListUpLiftEventRecorder = mobileCheckoutStoreListUpLiftEventRecorder;
        this.dispatcherProvider = bVar;
        this.locationUpdatesProvider = locationUpdatesProvider;
        d0<StoreListUiState> d0VarA = s0.a(StoreListUiState.Loading.INSTANCE);
        this._uiState = d0VarA;
        this.uiState = zm0.k.c(d0VarA);
        c0<StoreListUpliftEvent> c0VarB = j0.b(0, 0, (ym0.a) null, 6, (Object) null);
        this._events = c0VarB;
        this.events = zm0.k.b(c0VarB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final StoreListScreenModel buildScreenModel(FacilityStoresResult result) throws NoWhenBranchMatchedException {
        CurrentStoreSectionModel currentStoreSectionModelInvoke = this.useCases.getGetClosestFacilityLocation().invoke(result.getClosestStore());
        GetParticipantStoresModel getParticipantStoresModelInvoke = this.useCases.getGetParticipantStores().invoke(result.getParkLocations(), result.getClosestStore() != null ? ParticipantType.OTHER : ParticipantType.PARTICIPANT);
        return new StoreListScreenModel(this.useCases.getBuildStoreListToolbar().invoke(), getParticipantStoresModelInvoke.getExpandedCta(), getParticipantStoresModelInvoke.getCollapsedCta(), getParticipantStoresModelInvoke.getStoreSections(), currentStoreSectionModelInvoke, getParticipantStoresModelInvoke.getHeader(), this.useCases.getBuildNeedHelpSection().invoke());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLoadFailure(Throwable exception, MobileCheckoutStoreListUpLiftEventRecorder.ErrorType errorType) {
        this._uiState.setValue(new StoreListUiState.Error(this.useCases.getBuildFullScreenError().invoke()));
        this.storeListUpLiftEventRecorder.pageLoad(new MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Failure(null, null, errorType, z.a(exception), 3, null));
    }

    @NotNull
    public final h0<StoreListUpliftEvent> getEvents() {
        return this.events;
    }

    @NotNull
    public final StateFlow<StoreListUiState> getUiState() {
        return this.uiState;
    }

    public final void handlePurchaseHistoryAnalytics() {
        this.analyticsHelper.trackActionPurchaseHistory();
        this.eventRecorder.purchaseHistory(new MobileCheckoutStoreListEventRecorder.PurchaseHistoryParams.Begin(null, null, 3, null));
    }

    public final void launchTutorial() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void loadStores$scan_and_go_lib_release() {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new StoreListUpliftViewModel$loadStores$1(this, null), 2, (Object) null);
    }

    public final void onExpandCollapseToggled(boolean expanded) {
        this.analyticsHelper.trackActionStoreListExpandCollapse(expanded);
        StoreListUiState storeListUiState = (StoreListUiState) this._uiState.getValue();
        if (storeListUiState instanceof StoreListUiState.Content) {
            this.analyticsHelper.trackStateStoreListUplift(((StoreListUiState.Content) storeListUiState).getScreenModel(), expanded);
        }
    }

    public final void onPause$scan_and_go_lib_release() {
        f2 f2Var = this.locationCollectionJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.locationCollectionJob = null;
        this.locationUpdatesProvider.stopUpdates();
    }

    public final void onResume$scan_and_go_lib_release() {
        this.locationUpdatesProvider.startUpdates();
        this.locationCollectionJob = kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new StoreListUpliftViewModel$onResume$1(this, null), 2, (Object) null);
    }

    public final void onStoreSelected(@NotNull StoreClickEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (StringsKt.isBlank(event.getStoreId())) {
            return;
        }
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00801(event, null), 3, (Object) null);
    }

    public final void recordCloseBegin() {
        this.analyticsHelper.trackActionStoreListClose();
        this.eventRecorder.close(new MobileCheckoutStoreListEventRecorder.CloseParams.Begin(null, null, 3, null));
    }

    public final void recordPastOrdersSecondaryLoginBegin() {
        this.pastOrdersEventRecorder.displaySecondarySignIn(new MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Begin(null, null, null, 7, null));
    }

    public final void recordPastOrdersSecondaryLoginCancel() {
        this.pastOrdersEventRecorder.displaySecondarySignIn(new MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Failure(null, null, ScanAndGoConstantsKt.LOGIN_CANCELED_ERROR_DESCRIPTION, 3, null));
    }

    public final void recordPastOrdersSecondaryLoginFailure() {
        this.pastOrdersEventRecorder.displaySecondarySignIn(new MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Failure(null, null, null, 7, null));
    }

    public final void recordPastOrdersSecondaryLoginSuccess() {
        this.pastOrdersEventRecorder.displaySecondarySignIn(new MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Success(null, null, null, 7, null));
    }
}
