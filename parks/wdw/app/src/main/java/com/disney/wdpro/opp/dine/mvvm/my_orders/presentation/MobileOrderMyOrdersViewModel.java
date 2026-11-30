package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.analytics.MyOrdersScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.ServerResponseException;
import com.disney.wdpro.opp.dine.data.services.order.mappers.OppVNOrderParsingValidations;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.entity.ProcessMyOrdersResult;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.MyOrdersUsesCases;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.VnManagerUseCase;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.MyOrdersViewModelWrapper;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrdersGroupByStatusRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.NewOrderButtonRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderListEmptyRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer;
import com.disney.wdpro.opp.dine.service.manager.VnWebSocketListener;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppOrderUtils;
import com.disney.wdpro.opp.dine.util.ResultExtKt;
import com.disney.wdpro.opp.dine.util.TrackTimeAction;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xq.c;
import xq.e;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002`aB;\b\u0007\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ#\u0010!\u001a\u00020\u00192\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u001fH\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020\u00192\b\u0010&\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b'\u0010%J\u001d\u0010)\u001a\u00020\u00192\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00192\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00192\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b3\u00102J\r\u00104\u001a\u00020\u0019¢\u0006\u0004\b4\u0010\u001bJ\u000f\u00105\u001a\u00020\u0019H\u0016¢\u0006\u0004\b5\u0010\u001bJ\u0017\u00108\u001a\u00020\u00192\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u001f¢\u0006\u0004\b:\u0010%J\u0017\u0010;\u001a\u00020\u00192\b\u0010&\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b;\u0010%J\u0017\u0010=\u001a\u00020\u00192\b\b\u0001\u0010<\u001a\u000206¢\u0006\u0004\b=\u00109J\r\u0010>\u001a\u00020\u0019¢\u0006\u0004\b>\u0010\u001bJ\u0019\u0010A\u001a\u00020@2\b\u0010?\u001a\u0004\u0018\u000106H\u0007¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0019H\u0016¢\u0006\u0004\bC\u0010\u001bJ\u0017\u0010D\u001a\u00020\u00192\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\bD\u00109R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010ER\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010FR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010GR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010HR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010IR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010JR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020L0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010T\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010YR\u0017\u0010]\u001a\b\u0012\u0004\u0012\u00020L0Z8F¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020P0Z8F¢\u0006\u0006\u001a\u0004\b^\u0010\\¨\u0006b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/disney/wdpro/opp/dine/service/manager/OrderPlatformInitializer$InitializationListener;", "Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository$InitializationCallback;", "Loq/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/opp/dine/analytics/MyOrdersScreenAnalyticsManager;", "analyticsManager", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/MyOrdersUsesCases;", "usesCases", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder;", "vnEventRecorder", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "<init>", "(Loq/b;Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/analytics/MyOrdersScreenAnalyticsManager;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/MyOrdersUsesCases;Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderListEmptyRecyclerModel;", "createEmptyRecyclerModel", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderListEmptyRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/NewOrderButtonRecyclerModel;", "createNewOrderButtonRecyclerModel", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/NewOrderButtonRecyclerModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "initializeVnSDK", "()V", "showErrorView", "Lkotlin/Result;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", WasabiAnalyticsHelper.KEY_RESULT, "onOrdersFetched", "(Ljava/lang/Object;)V", "updatedOppOrder", "checkOrdersListAndUpdateItem", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "oppOrder", "addNewOrderToScreen", "oppOrderList", "processOrderList", "(Ljava/util/List;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorBannerAlreadyShown", "init", "(Z)V", "Landroidx/lifecycle/e0;", "owner", "onResume", "(Landroidx/lifecycle/e0;)V", "onPause", "fetchMyOrders", "onPlatformInitialized", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorType", "onPlatformInitializationFailed", "(I)V", "onImHereButtonClicked", "onCardClicked", "errorRes", "showErrorBannerWithError", "navigateToFacilities", "errorCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getErrorMessageFor", "(Ljava/lang/Integer;)Ljava/lang/String;", "onSuccess", "onError", "Loq/b;", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "Lcom/disney/wdpro/opp/dine/analytics/MyOrdersScreenAnalyticsManager;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/MyOrdersUsesCases;", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersState;", "myOrdersStateMutable", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent;", "myOrdersEventMutable", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/service/manager/VnWebSocketListener;", "vnWebSocketListener", "Lcom/disney/wdpro/opp/dine/service/manager/VnWebSocketListener;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersViewModelWrapper;", "myOrdersViewModelWrapper", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersViewModelWrapper;", "Z", "Landroidx/lifecycle/m0;", "getMyOrdersState", "()Landroidx/lifecycle/m0;", "myOrdersState", "getMyOrdersEvent", "myOrdersEvent", "MobileOrderMyOrdersState", "MobileOrderMyOrdersEvent", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderMyOrdersViewModel extends r1 implements DefaultLifecycleObserver, OrderPlatformInitializer.InitializationListener, VnRepository.InitializationCallback {
    public static final int $stable = 8;

    @NotNull
    private final OppAnalyticsHelper analyticsHelper;

    @NotNull
    private final MyOrdersScreenAnalyticsManager analyticsManager;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final oq.b dispatcherProvider;
    private boolean errorBannerAlreadyShown;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderMyOrdersEvent> myOrdersEventMutable;

    @NotNull
    private final r0<MobileOrderMyOrdersState> myOrdersStateMutable;

    @NotNull
    private final MyOrdersViewModelWrapper myOrdersViewModelWrapper;

    @NotNull
    private final MyOrdersUsesCases usesCases;

    @NotNull
    private final MobileOrderVnEventRecorder vnEventRecorder;

    @NotNull
    private final VnWebSocketListener vnWebSocketListener;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "DisplayLoader", "DisplayErrorBanner", "UpdateOrderCard", "PerformReadyForPickUpVibration", "ShowOrderDetail", "NavigateToFacilities", "ShowErrorBannerWithError", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent$DisplayErrorBanner;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent$DisplayLoader;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent$NavigateToFacilities;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent$PerformReadyForPickUpVibration;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent$ShowErrorBannerWithError;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent$ShowOrderDetail;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent$UpdateOrderCard;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderMyOrdersEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent$DisplayLoader;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent;", "show", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Z)V", "getShow", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DisplayLoader extends MobileOrderMyOrdersEvent {
            public static final int $stable = 0;
            private final boolean show;

            public DisplayLoader(boolean z) {
                super(null);
                this.show = z;
            }

            public final boolean getShow() {
                return this.show;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent$NavigateToFacilities;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToFacilities extends MobileOrderMyOrdersEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToFacilities INSTANCE = new NavigateToFacilities();

            private NavigateToFacilities() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent$PerformReadyForPickUpVibration;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PerformReadyForPickUpVibration extends MobileOrderMyOrdersEvent {
            public static final int $stable = 0;

            @NotNull
            public static final PerformReadyForPickUpVibration INSTANCE = new PerformReadyForPickUpVibration();

            private PerformReadyForPickUpVibration() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent$ShowErrorBannerWithError;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent;", "resString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(I)V", "getResString", "()I", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowErrorBannerWithError extends MobileOrderMyOrdersEvent {
            public static final int $stable = 0;
            private final int resString;

            public ShowErrorBannerWithError(int i) {
                super(null);
                this.resString = i;
            }

            public final int getResString() {
                return this.resString;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent$ShowOrderDetail;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent;", "oppOrder", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "withTransition", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;Z)V", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getWithTransition", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowOrderDetail extends MobileOrderMyOrdersEvent {
            public static final int $stable = 8;

            @NotNull
            private final OppOrder oppOrder;
            private final boolean withTransition;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowOrderDetail(@NotNull OppOrder oppOrder, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(oppOrder, "oppOrder");
                this.oppOrder = oppOrder;
                this.withTransition = z;
            }

            @NotNull
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            public final boolean getWithTransition() {
                return this.withTransition;
            }

            public /* synthetic */ ShowOrderDetail(OppOrder oppOrder, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(oppOrder, (i & 2) != 0 ? false : z);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent$UpdateOrderCard;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent;", "oldRecyclerModel", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "newRecyclerModel", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;)V", "getOldRecyclerModel", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "getNewRecyclerModel", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class UpdateOrderCard extends MobileOrderMyOrdersEvent {
            public static final int $stable = 8;

            @NotNull
            private final MyOrderRecyclerModel newRecyclerModel;

            @NotNull
            private final MyOrderRecyclerModel oldRecyclerModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateOrderCard(@NotNull MyOrderRecyclerModel myOrderRecyclerModel, @NotNull MyOrderRecyclerModel myOrderRecyclerModel2) {
                super(null);
                Intrinsics.checkNotNullParameter(myOrderRecyclerModel, "oldRecyclerModel");
                Intrinsics.checkNotNullParameter(myOrderRecyclerModel2, "newRecyclerModel");
                this.oldRecyclerModel = myOrderRecyclerModel;
                this.newRecyclerModel = myOrderRecyclerModel2;
            }

            @NotNull
            public final MyOrderRecyclerModel getNewRecyclerModel() {
                return this.newRecyclerModel;
            }

            @NotNull
            public final MyOrderRecyclerModel getOldRecyclerModel() {
                return this.oldRecyclerModel;
            }
        }

        public /* synthetic */ MobileOrderMyOrdersEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderMyOrdersEvent() {
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B-\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent$DisplayErrorBanner;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent;", "title", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "message", "onRetry", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getOnRetry", "()Lkotlin/jvm/functions/Function0;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DisplayErrorBanner extends MobileOrderMyOrdersEvent {
            public static final int $stable = 0;

            @NotNull
            private final String message;

            @Nullable
            private final Function0<Unit> onRetry;

            @Nullable
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayErrorBanner(@Nullable String str, @NotNull String str2, @Nullable Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(str2, "message");
                this.title = str;
                this.message = str2;
                this.onRetry = function0;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final Function0<Unit> getOnRetry() {
                return this.onRetry;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }

            public /* synthetic */ DisplayErrorBanner(String str, String str2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, str2, (i & 4) != 0 ? null : function0);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Init", "ShowMyOrders", "ShowErrorView", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersState$Init;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersState$ShowErrorView;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersState$ShowMyOrders;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderMyOrdersState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersState$Init;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersState;", "header", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Init extends MobileOrderMyOrdersState {
            public static final int $stable = 0;

            @NotNull
            private final String header;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Init(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "header");
                this.header = str;
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersState$ShowErrorView;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersState;", "title", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowErrorView extends MobileOrderMyOrdersState {
            public static final int $stable = 0;

            @NotNull
            private final String message;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowErrorView(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "message");
                this.title = str;
                this.message = str2;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersState$ShowMyOrders;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersState;", "myOrdersViewModelWrapper", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersViewModelWrapper;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersViewModelWrapper;)V", "getMyOrdersViewModelWrapper", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersViewModelWrapper;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowMyOrders extends MobileOrderMyOrdersState {
            public static final int $stable = 8;

            @NotNull
            private final MyOrdersViewModelWrapper myOrdersViewModelWrapper;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowMyOrders(@NotNull MyOrdersViewModelWrapper myOrdersViewModelWrapper) {
                super(null);
                Intrinsics.checkNotNullParameter(myOrdersViewModelWrapper, "myOrdersViewModelWrapper");
                this.myOrdersViewModelWrapper = myOrdersViewModelWrapper;
            }

            @NotNull
            public final MyOrdersViewModelWrapper getMyOrdersViewModelWrapper() {
                return this.myOrdersViewModelWrapper;
            }
        }

        public /* synthetic */ MobileOrderMyOrdersState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderMyOrdersState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$fetchMyOrders$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$fetchMyOrders$1", f = "MobileOrderMyOrdersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderMyOrdersViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (MobileOrderMyOrdersViewModel.this.myOrdersViewModelWrapper.isEmpty()) {
                MobileOrderMyOrdersViewModel.this.myOrdersEventMutable.postValue(new MobileOrderMyOrdersEvent.DisplayLoader(true));
            }
            MobileOrderMyOrdersViewModel.this.initializeVnSDK();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$initializeVnSDK$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$initializeVnSDK$1", f = "MobileOrderMyOrdersViewModel.kt", i = {1}, l = {153, 154}, m = "invokeSuspend", n = {"jwt"}, s = {"L$0"}, v = 1)
    static final class C00481 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C00481(Continuation<? super C00481> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderMyOrdersViewModel.this.new C00481(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
        
            if (r1.initVnSDK(r8, r3, r7) == r0) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r0 = r7.L$0
                java.lang.String r0 = (java.lang.String) r0
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L16
                goto L85
            L16:
                r0 = move-exception
                r8 = r0
                r4 = r8
                goto L69
            L1a:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L22:
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L16
                goto L4c
            L26:
                kotlin.ResultKt.throwOnFailure(r8)
                com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel r8 = com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel.this     // Catch: java.lang.Throwable -> L16
                com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder r8 = com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel.access$getVnEventRecorder$p(r8)     // Catch: java.lang.Throwable -> L16
                com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder$VnInitialization$Begin r1 = new com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder$VnInitialization$Begin     // Catch: java.lang.Throwable -> L16
                r4 = 3
                r5 = 0
                r1.<init>(r5, r5, r4, r5)     // Catch: java.lang.Throwable -> L16
                r8.vnInitialization(r1)     // Catch: java.lang.Throwable -> L16
                com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel r8 = com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel.this     // Catch: java.lang.Throwable -> L16
                com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.MyOrdersUsesCases r8 = com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel.access$getUsesCases$p(r8)     // Catch: java.lang.Throwable -> L16
                com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.GetJwtUseCase r8 = r8.getJwtUseCase()     // Catch: java.lang.Throwable -> L16
                r7.label = r3     // Catch: java.lang.Throwable -> L16
                java.lang.Object r8 = r8.invoke(r7)     // Catch: java.lang.Throwable -> L16
                if (r8 != r0) goto L4c
                goto L68
            L4c:
                java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L16
                com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel r1 = com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel.this     // Catch: java.lang.Throwable -> L16
                com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.MyOrdersUsesCases r1 = com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel.access$getUsesCases$p(r1)     // Catch: java.lang.Throwable -> L16
                com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.VnManagerUseCase r1 = r1.getVnManagerUseCase()     // Catch: java.lang.Throwable -> L16
                com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel r3 = com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel.this     // Catch: java.lang.Throwable -> L16
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Throwable -> L16
                r7.L$0 = r4     // Catch: java.lang.Throwable -> L16
                r7.label = r2     // Catch: java.lang.Throwable -> L16
                java.lang.Object r7 = r1.initVnSDK(r8, r3, r7)     // Catch: java.lang.Throwable -> L16
                if (r7 != r0) goto L85
            L68:
                return r0
            L69:
                com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel r8 = com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel.this
                com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder r8 = com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel.access$getVnEventRecorder$p(r8)
                com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder$VnInitialization$Failure r0 = new com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder$VnInitialization$Failure
                r1 = -1
                java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                r5 = 3
                r6 = 0
                r1 = 0
                r2 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6)
                r8.vnInitialization(r0)
                com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel r7 = com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel.this
                com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel.access$showErrorView(r7)
            L85:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel.C00481.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$navigateToFacilities$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$navigateToFacilities$1", f = "MobileOrderMyOrdersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00491 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00491(Continuation<? super C00491> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderMyOrdersViewModel.this.new C00491(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderMyOrdersViewModel.this.analyticsManager.trackActionOrderFood();
            MobileOrderMyOrdersViewModel.this.analyticsHelper.startTimeTrackingAction(TrackTimeAction.createOder);
            MobileOrderMyOrdersViewModel.this.myOrdersEventMutable.postValue(MobileOrderMyOrdersEvent.NavigateToFacilities.INSTANCE);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$onCardClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$onCardClicked$1", f = "MobileOrderMyOrdersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00501 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OppOrder $oppOrder;
        int label;
        final /* synthetic */ MobileOrderMyOrdersViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00501(OppOrder oppOrder, MobileOrderMyOrdersViewModel mobileOrderMyOrdersViewModel, Continuation<? super C00501> continuation) {
            super(2, continuation);
            this.$oppOrder = oppOrder;
            this.this$0 = mobileOrderMyOrdersViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00501(this.$oppOrder, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OppOrder oppOrder = this.$oppOrder;
            if (oppOrder != null) {
                MobileOrderMyOrdersViewModel mobileOrderMyOrdersViewModel = this.this$0;
                mobileOrderMyOrdersViewModel.analyticsManager.trackActionOrderTile(oppOrder);
                mobileOrderMyOrdersViewModel.myOrdersEventMutable.postValue(new MobileOrderMyOrdersEvent.ShowOrderDetail(oppOrder, false));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$onImHereButtonClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$onImHereButtonClicked$1", f = "MobileOrderMyOrdersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00511 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OppOrder $oppOrder;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00511(OppOrder oppOrder, Continuation<? super C00511> continuation) {
            super(2, continuation);
            this.$oppOrder = oppOrder;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderMyOrdersViewModel.this.new C00511(this.$oppOrder, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderMyOrdersViewModel.this.analyticsManager.trackActionImHere(this.$oppOrder);
            MobileOrderMyOrdersViewModel.this.myOrdersEventMutable.postValue(new MobileOrderMyOrdersEvent.ShowOrderDetail(this.$oppOrder, true));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$onOrdersFetched$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C00521 extends FunctionReferenceImpl implements Function0<Unit> {
        C00521(Object obj) {
            super(0, obj, MobileOrderMyOrdersViewModel.class, "fetchMyOrders", "fetchMyOrders()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m247invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m247invoke() {
            ((MobileOrderMyOrdersViewModel) ((CallableReference) this).receiver).fetchMyOrders();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$onPause$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$onPause$1", f = "MobileOrderMyOrdersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00531 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00531(Continuation<? super C00531> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderMyOrdersViewModel.this.new C00531(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderMyOrdersViewModel.this.usesCases.getVnManagerUseCase().removeListener(MobileOrderMyOrdersViewModel.this.vnWebSocketListener);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$onPlatformInitializationFailed$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$onPlatformInitializationFailed$1", f = "MobileOrderMyOrdersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00541 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $errorType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00541(int i, Continuation<? super C00541> continuation) {
            super(2, continuation);
            this.$errorType = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderMyOrdersViewModel.this.new C00541(this.$errorType, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderMyOrdersViewModel.this.vnEventRecorder.vnInitialization(new MobileOrderVnEventRecorder.VnInitialization.Failure((c) null, (e) null, Boxing.boxInt(this.$errorType), (Throwable) null, 11, (DefaultConstructorMarker) null));
            MobileOrderMyOrdersViewModel.this.myOrdersEventMutable.postValue(new MobileOrderMyOrdersEvent.DisplayLoader(false));
            MobileOrderMyOrdersViewModel.this.showErrorView();
            MobileOrderMyOrdersViewModel.this.myOrdersEventMutable.postValue(new MobileOrderMyOrdersEvent.DisplayErrorBanner(MobileOrderMyOrdersViewModel.this.copyProvider.getOrderListErrorsBannerTitle(), MobileOrderMyOrdersViewModel.this.getErrorMessageFor(Boxing.boxInt(109)), null, 4, null));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$onPlatformInitialized$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$onPlatformInitialized$1", f = "MobileOrderMyOrdersViewModel.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00551 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00551(Continuation<? super C00551> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderMyOrdersViewModel.this.new C00551(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objMo243getOrdersIoAF18A;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderMyOrdersViewModel.this.vnEventRecorder.vnInitialization(new MobileOrderVnEventRecorder.VnInitialization.Success((c) null, (e) null, 3, (DefaultConstructorMarker) null));
                if (!MobileOrderMyOrdersViewModel.this.usesCases.getVnManagerUseCase().orderListLoading()) {
                    VnManagerUseCase vnManagerUseCase = MobileOrderMyOrdersViewModel.this.usesCases.getVnManagerUseCase();
                    this.label = 1;
                    objMo243getOrdersIoAF18A = vnManagerUseCase.mo243getOrdersIoAF18A(this);
                    if (objMo243getOrdersIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo243getOrdersIoAF18A = ((Result) obj).unbox-impl();
            MobileOrderMyOrdersViewModel.this.onOrdersFetched(objMo243getOrdersIoAF18A);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$onResume$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$onResume$1", f = "MobileOrderMyOrdersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00561 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00561(Continuation<? super C00561> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderMyOrdersViewModel.this.new C00561(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!MobileOrderMyOrdersViewModel.this.usesCases.getVnManagerUseCase().registerListener(MobileOrderMyOrdersViewModel.this.vnWebSocketListener)) {
                MobileOrderMyOrdersViewModel.this.vnEventRecorder.webSocket(new MobileOrderVnEventRecorder.WebSocket.Failure((c) null, (e) null, Boxing.boxBoolean(MobileOrderMyOrdersViewModel.this.usesCases.getVnManagerUseCase().isInitialized()), 3, (DefaultConstructorMarker) null));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$showErrorView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$showErrorView$1", f = "MobileOrderMyOrdersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00571 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00571(Continuation<? super C00571> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderMyOrdersViewModel.this.new C00571(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderMyOrdersViewModel.this.myOrdersStateMutable.postValue(new MobileOrderMyOrdersState.ShowErrorView(MobileOrderMyOrdersViewModel.this.copyProvider.getOrderListErrorsBannerTitle(), MobileOrderMyOrdersViewModel.this.copyProvider.getOrderListErrorsBannerMessage()));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MobileOrderMyOrdersViewModel(@Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull oq.b bVar, @NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull MyOrdersScreenAnalyticsManager myOrdersScreenAnalyticsManager, @NotNull MyOrdersUsesCases myOrdersUsesCases, @NotNull MobileOrderVnEventRecorder mobileOrderVnEventRecorder, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(myOrdersScreenAnalyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(myOrdersUsesCases, "usesCases");
        Intrinsics.checkNotNullParameter(mobileOrderVnEventRecorder, "vnEventRecorder");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.dispatcherProvider = bVar;
        this.analyticsHelper = oppAnalyticsHelper;
        this.analyticsManager = myOrdersScreenAnalyticsManager;
        this.usesCases = myOrdersUsesCases;
        this.vnEventRecorder = mobileOrderVnEventRecorder;
        this.copyProvider = mobileOrderCopyProvider;
        this.myOrdersStateMutable = new r0<>();
        this.myOrdersEventMutable = new com.disney.wdpro.commons.livedata.b<>();
        this.vnWebSocketListener = new VnWebSocketListener() { // from class: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersViewModel$vnWebSocketListener$1
            @Override // com.disney.wdpro.opp.dine.service.manager.VnWebSocketListener
            public void onOrderAdded(OppOrder newOppOrder) {
                if (newOppOrder != null) {
                    this.this$0.addNewOrderToScreen(newOppOrder);
                }
            }

            @Override // com.disney.wdpro.opp.dine.service.manager.VnWebSocketListener
            public void onOrderUpdated(OppOrder updatedOppOrder) {
                if (updatedOppOrder != null) {
                    this.this$0.checkOrdersListAndUpdateItem(updatedOppOrder);
                }
            }

            @Override // com.disney.wdpro.opp.dine.service.manager.VnWebSocketListener
            public void onOrdersListStatusChanged(int newStatus) {
                if (newStatus == 3) {
                    this.this$0.fetchMyOrders();
                }
            }
        };
        this.myOrdersViewModelWrapper = new MyOrdersViewModelWrapper(createEmptyRecyclerModel(), createNewOrderButtonRecyclerModel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addNewOrderToScreen(OppOrder oppOrder) {
        if (oppOrder == null || this.myOrdersViewModelWrapper.isEmpty() || this.myOrdersViewModelWrapper.getMyOrdersGroupByStatusRecyclerModel(0) == null) {
            return;
        }
        Optional<MyOrderRecyclerModel> optionalMapOppOrderToRecyclerModel = this.usesCases.getProcessOrdersUseCase().mapOppOrderToRecyclerModel(oppOrder);
        if (optionalMapOppOrderToRecyclerModel.isPresent()) {
            MyOrdersGroupByStatusRecyclerModel myOrdersGroupByStatusRecyclerModel = this.myOrdersViewModelWrapper.getMyOrdersGroupByStatusRecyclerModel(0);
            if (myOrdersGroupByStatusRecyclerModel != null) {
                MyOrderRecyclerModel myOrderRecyclerModel = optionalMapOppOrderToRecyclerModel.get();
                Intrinsics.checkNotNullExpressionValue(myOrderRecyclerModel, "get(...)");
                myOrdersGroupByStatusRecyclerModel.addMyOrderRecyclerModel(myOrderRecyclerModel);
            }
            this.myOrdersStateMutable.postValue(new MobileOrderMyOrdersState.ShowMyOrders(this.myOrdersViewModelWrapper));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkOrdersListAndUpdateItem(OppOrder updatedOppOrder) {
        Optional<MyOrderRecyclerModel> optionalMapOppOrderToRecyclerModel = this.usesCases.getProcessOrdersUseCase().mapOppOrderToRecyclerModel(updatedOppOrder);
        if (optionalMapOppOrderToRecyclerModel.isPresent()) {
            MyOrderRecyclerModel myOrderRecyclerModel = optionalMapOppOrderToRecyclerModel.get();
            Intrinsics.checkNotNullExpressionValue(myOrderRecyclerModel, "get(...)");
            MyOrderRecyclerModel myOrderRecyclerModel2 = myOrderRecyclerModel;
            int orderGroupType = OppOrderUtils.getOrderGroupType(updatedOppOrder.getOrderState());
            for (MyOrdersGroupByStatusRecyclerModel myOrdersGroupByStatusRecyclerModel : this.myOrdersViewModelWrapper.getGroups()) {
                String id = updatedOppOrder.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                MyOrderRecyclerModel myOrderRecyclerModel3 = myOrdersGroupByStatusRecyclerModel.getMyOrderRecyclerModel(id);
                if (myOrderRecyclerModel3 != null) {
                    OppOrder oppOrder = myOrderRecyclerModel3.getOppOrder();
                    if (myOrdersGroupByStatusRecyclerModel.getOrdersGroup() == orderGroupType) {
                        myOrderRecyclerModel2.setShowAnimation((oppOrder != null ? Integer.valueOf(oppOrder.getOrderState()) : null) != null && orderGroupType == 0 && updatedOppOrder.getOrderState() > oppOrder.getOrderState());
                        myOrdersGroupByStatusRecyclerModel.addMyOrderRecyclerModel(myOrderRecyclerModel2);
                        this.myOrdersEventMutable.postValue(new MobileOrderMyOrdersEvent.UpdateOrderCard(myOrderRecyclerModel3, myOrderRecyclerModel2));
                    } else {
                        myOrdersGroupByStatusRecyclerModel.removeMyOrderRecyclerModel(myOrderRecyclerModel3);
                        MyOrdersGroupByStatusRecyclerModel myOrdersGroupByStatusRecyclerModel2 = this.myOrdersViewModelWrapper.getMyOrdersGroupByStatusRecyclerModel(orderGroupType);
                        if (myOrdersGroupByStatusRecyclerModel2 != null) {
                            myOrdersGroupByStatusRecyclerModel2.addMyOrderRecyclerModel(myOrderRecyclerModel2);
                        }
                        this.myOrdersStateMutable.postValue(new MobileOrderMyOrdersState.ShowMyOrders(this.myOrdersViewModelWrapper));
                    }
                    if (updatedOppOrder.getOrderState() == 3) {
                        this.myOrdersEventMutable.postValue(MobileOrderMyOrdersEvent.PerformReadyForPickUpVibration.INSTANCE);
                        return;
                    }
                    return;
                }
            }
        }
    }

    private final OrderListEmptyRecyclerModel createEmptyRecyclerModel() {
        return new OrderListEmptyRecyclerModel(this.copyProvider.getOrderListEmptyIcon(), this.copyProvider.getOrderListEmptyTitle(), this.copyProvider.getOrderListEmptyCta());
    }

    private final NewOrderButtonRecyclerModel createNewOrderButtonRecyclerModel() {
        return new NewOrderButtonRecyclerModel(this.copyProvider.getOrderListEmptyCta());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeVnSDK() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00481(null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOrdersFetched(Object result) {
        boolean z = false;
        if (!Result.isSuccess-impl(result)) {
            if (this.myOrdersViewModelWrapper.isEmpty()) {
                showErrorView();
            }
            ServerResponseException serverResponseException = ResultExtKt.getServerResponseException(result);
            if (serverResponseException != null && ResultExtKt.getErrorCodeCategory(serverResponseException) == 201) {
                z = true;
            }
            com.disney.wdpro.commons.livedata.b<MobileOrderMyOrdersEvent> bVar = this.myOrdersEventMutable;
            String orderListErrorsBannerTitle = this.copyProvider.getOrderListErrorsBannerTitle();
            ServerResponseException serverResponseException2 = ResultExtKt.getServerResponseException(result);
            bVar.postValue(new MobileOrderMyOrdersEvent.DisplayErrorBanner(orderListErrorsBannerTitle, getErrorMessageFor(serverResponseException2 != null ? Integer.valueOf(ResultExtKt.getErrorCodeCategory(serverResponseException2)) : null), z ? null : new C00521(this)));
            return;
        }
        if (Result.isFailure-impl(result)) {
            result = null;
        }
        Pair pairProcessOppOrderListForMissingFields = OppVNOrderParsingValidations.processOppOrderListForMissingFields((List) result);
        List<OppOrder> list = (List) pairProcessOppOrderListForMissingFields.getSecond();
        Map map = (Map) pairProcessOppOrderListForMissingFields.getFirst();
        if (!map.isEmpty()) {
            this.vnEventRecorder.parseOrderList(new MobileOrderVnEventRecorder.ParseOrderList.Failure(c.Failure, e.ERROR, map, (Throwable) null, 8, (DefaultConstructorMarker) null));
        }
        if (list.isEmpty() && this.usesCases.getVnManagerUseCase().orderListLoading()) {
            return;
        }
        this.myOrdersEventMutable.postValue(new MobileOrderMyOrdersEvent.DisplayLoader(false));
        processOrderList(list);
    }

    private final void processOrderList(List<OppOrder> oppOrderList) {
        ProcessMyOrdersResult processMyOrdersResultInvoke = this.usesCases.getProcessOrdersUseCase().invoke(oppOrderList);
        MyOrdersGroupByStatusRecyclerModel groupUpcomingOrders = processMyOrdersResultInvoke.getGroupUpcomingOrders();
        MyOrdersGroupByStatusRecyclerModel groupPastOrders = processMyOrdersResultInvoke.getGroupPastOrders();
        List<String> activeOrdersAnalyticsLocations = processMyOrdersResultInvoke.getActiveOrdersAnalyticsLocations();
        this.myOrdersViewModelWrapper.addMyOrdersGroupByStatusRecyclerModel(groupUpcomingOrders);
        this.myOrdersViewModelWrapper.addMyOrdersGroupByStatusRecyclerModel(groupPastOrders);
        this.myOrdersStateMutable.postValue(new MobileOrderMyOrdersState.ShowMyOrders(this.myOrdersViewModelWrapper));
        this.analyticsManager.trackStateMyOrders(processMyOrdersResultInvoke.getSizeUpcomingOrders() + processMyOrdersResultInvoke.getSizePastOrders(), processMyOrdersResultInvoke.getSizeUpcomingOrders(), activeOrdersAnalyticsLocations);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorView() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00571(null), 2, (Object) null);
    }

    public final void fetchMyOrders() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 2, (Object) null);
    }

    @NotNull
    public final String getErrorMessageFor(@Nullable Integer errorCode) {
        if (errorCode != null && errorCode.intValue() == 101) {
            return this.copyProvider.getOrderListServicesError();
        }
        if (errorCode != null && errorCode.intValue() == 104) {
            return this.copyProvider.getOrderListInvalidParametersError();
        }
        if (errorCode != null && errorCode.intValue() == 108) {
            return this.copyProvider.getOrderListServicesUnavailableError();
        }
        return (errorCode != null && errorCode.intValue() == 201) ? this.copyProvider.getOrderListCartValErrOrdersDisabledError() : this.copyProvider.getOrderListGenericError();
    }

    @NotNull
    public final m0<MobileOrderMyOrdersEvent> getMyOrdersEvent() {
        return this.myOrdersEventMutable;
    }

    @NotNull
    public final m0<MobileOrderMyOrdersState> getMyOrdersState() {
        return this.myOrdersStateMutable;
    }

    public final void init(boolean errorBannerAlreadyShown) {
        this.errorBannerAlreadyShown = errorBannerAlreadyShown;
        this.myOrdersStateMutable.postValue(new MobileOrderMyOrdersState.Init(this.copyProvider.getOrderListHeader()));
    }

    public final void navigateToFacilities() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00491(null), 2, (Object) null);
    }

    public final void onCardClicked(@Nullable OppOrder oppOrder) {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00501(oppOrder, this, null), 2, (Object) null);
    }

    public /* bridge */ /* synthetic */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public /* bridge */ /* synthetic */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository.InitializationCallback
    public void onError(int errorType) {
        onPlatformInitializationFailed(errorType);
    }

    public final void onImHereButtonClicked(@NotNull OppOrder oppOrder) {
        Intrinsics.checkNotNullParameter(oppOrder, "oppOrder");
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00511(oppOrder, null), 2, (Object) null);
    }

    public void onPause(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPause(owner);
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00531(null), 2, (Object) null);
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer.InitializationListener
    public void onPlatformInitializationFailed(int errorType) {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00541(errorType, null), 2, (Object) null);
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer.InitializationListener
    public void onPlatformInitialized() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00551(null), 2, (Object) null);
    }

    public void onResume(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00561(null), 2, (Object) null);
        fetchMyOrders();
    }

    public /* bridge */ /* synthetic */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public /* bridge */ /* synthetic */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository.InitializationCallback
    public void onSuccess() {
        onPlatformInitialized();
    }

    public final void showErrorBannerWithError(int errorRes) {
        if (this.errorBannerAlreadyShown) {
            return;
        }
        this.myOrdersEventMutable.postValue(new MobileOrderMyOrdersEvent.ShowErrorBannerWithError(errorRes));
        this.errorBannerAlreadyShown = true;
    }
}
