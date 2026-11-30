package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import android.app.Activity;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.f3;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.u;
import androidx.lifecycle.v1;
import androidx.lifecycle.z0;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.FoodPodPickupQrData;
import com.disney.wdpro.opp.dine.order.details.FoodPodVendedEventsDelegate;
import com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailCtaView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailStatusView;
import java.util.function.Consumer;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import zm0.h0;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J[\u0010)\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010\u001c2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00152\b\u0010+\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00152\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0015¢\u0006\u0004\b2\u0010\u0019J\r\u00103\u001a\u00020\u0013¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0015¢\u0006\u0004\b5\u0010\u0019J\u0015\u00108\u001a\u00020\u00152\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0015¢\u0006\u0004\b:\u0010\u0019J\u0015\u0010;\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b;\u0010<J5\u0010=\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020!2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013¢\u0006\u0004\b=\u0010>Ja\u0010A\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010\u001c2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u0013¢\u0006\u0004\bC\u00104J\r\u0010D\u001a\u00020\u0013¢\u0006\u0004\bD\u00104Ja\u0010E\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010\u001c2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013¢\u0006\u0004\bE\u0010BJa\u0010F\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010\u001c2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013¢\u0006\u0004\bF\u0010BJk\u0010I\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020\u001c2\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010\u001c2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u0015¢\u0006\u0004\bK\u0010\u0019J\r\u0010L\u001a\u00020\u0015¢\u0006\u0004\bL\u0010\u0019J\r\u0010M\u001a\u00020\u0015¢\u0006\u0004\bM\u0010\u0019J\r\u0010N\u001a\u00020\u0015¢\u0006\u0004\bN\u0010\u0019J\r\u0010O\u001a\u00020\u0015¢\u0006\u0004\bO\u0010\u0019J\r\u0010P\u001a\u00020\u0013¢\u0006\u0004\bP\u00104J\r\u0010Q\u001a\u00020\u0015¢\u0006\u0004\bQ\u0010\u0019J\r\u0010R\u001a\u00020\u0015¢\u0006\u0004\bR\u0010\u0019J\r\u0010S\u001a\u00020\u0015¢\u0006\u0004\bS\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010TR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010UR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010VR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010WR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010XR\u001b\u0010]\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020b0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010e\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010g\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006j²\u0006\f\u0010i\u001a\u00020b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodInlinePickupSection;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Landroidx/fragment/app/Fragment;", "fragment", "Landroidx/compose/ui/platform/ComposeView;", "composeHost", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView;", "statusView", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView;", "ctaView", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel;", "viewModelFactory", "Lcom/disney/wdpro/opp/dine/order/details/FoodPodVendedEventsDelegate;", "eventsDelegate", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/PickupScanFidelityWindowController;", "windowController", "<init>", "(Landroidx/fragment/app/Fragment;Landroidx/compose/ui/platform/ComposeView;Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView;Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView;Lcom/disney/wdpro/fnb/commons/k;Lcom/disney/wdpro/opp/dine/order/details/FoodPodVendedEventsDelegate;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/PickupScanFidelityWindowController;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "restoreStatusView", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "stopInlinePickupHost", "(Z)V", "showLoadingPanelForAutomaticRetry", "()V", "revealQrSurfaceAfterMaterialSuccess", "showInlineQrActiveLayout", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "orderVnId", "locationId", "facilityName", "instruction", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ORDER_STATE, WasabiAnalyticsHelper.KEY_PICKUP_TYPE, "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", WasabiAnalyticsHelper.KEY_ENTRY_POINT, "arrivalWindowActive", "orderCancellable", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodPickupArgs;", "buildArgs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;ZZ)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodPickupArgs;", "delegate", "setEventsDelegate", "(Lcom/disney/wdpro/opp/dine/order/details/FoodPodVendedEventsDelegate;)V", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodGeofenceGate;", "gate", "setGeofenceGate", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodGeofenceGate;)V", "markReturnGeofenceRequiredOnNextAppear", "consumeReturnGeofenceRequired", "()Z", "clearReturnGeofenceRequired", "Lcom/disney/wdpro/opp/dine/order/details/OrderDetailPresenter;", "presenter", "wireGeofenceGate", "(Lcom/disney/wdpro/opp/dine/order/details/OrderDetailPresenter;)V", "loadBarcode", "onAppear", "(I)V", "updateOrderContext", "(Ljava/lang/String;Ljava/lang/String;IZZ)V", "displayOrderNumber", "stateDescription", "beginBeingPreparedAutoFetch", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;ZZ)V", "isMaterialFailureActive", "isStandardOrderErrorActive", "showLoadingPanel", "show", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupQrData;", "initialData", "showWithInitialData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupQrData;Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;ZZ)V", "hide", "teardownForTerminalOrder", "hideLoadingPanelForStatusError", "hideLoadingPanelRestoreStatus", "restorePreQrAfterStandardError", "isVisible", "onPause", "onResume", "onDestroyView", "Landroidx/fragment/app/Fragment;", "Landroidx/compose/ui/platform/ComposeView;", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView;", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView;", "Lcom/disney/wdpro/opp/dine/order/details/FoodPodVendedEventsDelegate;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel;", "viewModel", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiPickupScanFidelityLifecycle;", "screenSecurity", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiPickupScanFidelityLifecycle;", "Ln1/b2;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsUiState;", "pickupComposeUiState", "Ln1/b2;", "visible", "Z", "lastOrderState", "Ljava/lang/Integer;", "uiState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWasabiFoodPodInlinePickupSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WasabiFoodPodInlinePickupSection.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodInlinePickupSection\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,450:1\n34#2,3:451\n37#2:455\n34#3:454\n1282#4,6:456\n1282#4,6:462\n85#5:468\n*S KotlinDebug\n*F\n+ 1 WasabiFoodPodInlinePickupSection.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodInlinePickupSection\n*L\n43#1:451,3\n43#1:455\n43#1:454\n64#1:456,6\n65#1:462,6\n61#1:468\n*E\n"})
public final class WasabiFoodPodInlinePickupSection {
    public static final int $stable = 8;

    @NotNull
    private final ComposeView composeHost;

    @NotNull
    private final OrderDetailCtaView ctaView;

    @Nullable
    private FoodPodVendedEventsDelegate eventsDelegate;

    @NotNull
    private final Fragment fragment;

    @Nullable
    private Integer lastOrderState;

    @NotNull
    private final b2<VendedOrderDetailsUiState> pickupComposeUiState;

    @NotNull
    private final WasabiPickupScanFidelityLifecycle screenSecurity;

    @NotNull
    private final OrderDetailStatusView statusView;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    private boolean visible;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection$2", f = "WasabiFoodPodInlinePickupSection.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection$2$1", f = "WasabiFoodPodInlinePickupSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ WasabiFoodPodInlinePickupSection this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection$2$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection$2$1$1", f = "WasabiFoodPodInlinePickupSection.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00021 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ WasabiFoodPodInlinePickupSection this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00021(WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection, Continuation<? super C00021> continuation) {
                    super(2, continuation);
                    this.this$0 = wasabiFoodPodInlinePickupSection;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00021(this.this$0, continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
                public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<VendedOrderDetailsUiState> uiState = this.this$0.getViewModel().getUiState();
                        final WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.this$0;
                        zm0.j jVar = new zm0.j() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection.2.1.1.1
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                                return emit((VendedOrderDetailsUiState) obj2, (Continuation<? super Unit>) continuation);
                            }

                            public final Object emit(VendedOrderDetailsUiState vendedOrderDetailsUiState, Continuation<? super Unit> continuation) {
                                wasabiFoodPodInlinePickupSection.pickupComposeUiState.setValue(vendedOrderDetailsUiState);
                                return Unit.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if (uiState.collect(jVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection$2$1$2, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection$2$1$2", f = "WasabiFoodPodInlinePickupSection.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00042 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ WasabiFoodPodInlinePickupSection this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00042(WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection, Continuation<? super C00042> continuation) {
                    super(2, continuation);
                    this.this$0 = wasabiFoodPodInlinePickupSection;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00042(this.this$0, continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
                public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        h0<VendedOrderDetailsEvent> events = this.this$0.getViewModel().getEvents();
                        final WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection = this.this$0;
                        zm0.j jVar = new zm0.j() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection.2.1.2.1
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                                return emit((VendedOrderDetailsEvent) obj2, (Continuation<? super Unit>) continuation);
                            }

                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public final Object emit(VendedOrderDetailsEvent vendedOrderDetailsEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                                if (vendedOrderDetailsEvent instanceof VendedOrderDetailsEvent.ErrorEncountered) {
                                    FoodPodVendedEventsDelegate foodPodVendedEventsDelegate = wasabiFoodPodInlinePickupSection.eventsDelegate;
                                    if (foodPodVendedEventsDelegate != null) {
                                        foodPodVendedEventsDelegate.onFoodPodStandardOrderError(((VendedOrderDetailsEvent.ErrorEncountered) vendedOrderDetailsEvent).getMessage());
                                    }
                                } else if (vendedOrderDetailsEvent instanceof VendedOrderDetailsEvent.InlineErrorDisplayed) {
                                    FoodPodVendedEventsDelegate foodPodVendedEventsDelegate2 = wasabiFoodPodInlinePickupSection.eventsDelegate;
                                    if (foodPodVendedEventsDelegate2 != null) {
                                        VendedOrderDetailsEvent.InlineErrorDisplayed inlineErrorDisplayed = (VendedOrderDetailsEvent.InlineErrorDisplayed) vendedOrderDetailsEvent;
                                        foodPodVendedEventsDelegate2.onFoodPodInlineError(inlineErrorDisplayed.getTitle(), inlineErrorDisplayed.getBody(), inlineErrorDisplayed.getShowCancelButton());
                                    }
                                } else if (Intrinsics.areEqual(vendedOrderDetailsEvent, VendedOrderDetailsEvent.QrReady.INSTANCE)) {
                                    VendedOrderDetailsUiState vendedOrderDetailsUiState = (VendedOrderDetailsUiState) wasabiFoodPodInlinePickupSection.getViewModel().getUiState().getValue();
                                    if (!wasabiFoodPodInlinePickupSection.visible && vendedOrderDetailsUiState.getQrPayload() != null) {
                                        wasabiFoodPodInlinePickupSection.revealQrSurfaceAfterMaterialSuccess();
                                    } else if (!vendedOrderDetailsUiState.isRefreshCycle()) {
                                        wasabiFoodPodInlinePickupSection.showInlineQrActiveLayout();
                                        FoodPodVendedEventsDelegate foodPodVendedEventsDelegate3 = wasabiFoodPodInlinePickupSection.eventsDelegate;
                                        if (foodPodVendedEventsDelegate3 != null) {
                                            foodPodVendedEventsDelegate3.onFoodPodQrReady();
                                        }
                                    }
                                } else if (Intrinsics.areEqual(vendedOrderDetailsEvent, VendedOrderDetailsEvent.CancelTapped.INSTANCE)) {
                                    FoodPodVendedEventsDelegate foodPodVendedEventsDelegate4 = wasabiFoodPodInlinePickupSection.eventsDelegate;
                                    if (foodPodVendedEventsDelegate4 != null) {
                                        foodPodVendedEventsDelegate4.onFoodPodCancelTapped();
                                    }
                                } else if (Intrinsics.areEqual(vendedOrderDetailsEvent, VendedOrderDetailsEvent.AutomaticRetryLoading.INSTANCE)) {
                                    wasabiFoodPodInlinePickupSection.showLoadingPanelForAutomaticRetry();
                                    FoodPodVendedEventsDelegate foodPodVendedEventsDelegate5 = wasabiFoodPodInlinePickupSection.eventsDelegate;
                                    if (foodPodVendedEventsDelegate5 != null) {
                                        foodPodVendedEventsDelegate5.onFoodPodAutomaticRetryLoading();
                                    }
                                } else if (vendedOrderDetailsEvent instanceof VendedOrderDetailsEvent.AutomaticRetryFailed) {
                                    FoodPodVendedEventsDelegate foodPodVendedEventsDelegate6 = wasabiFoodPodInlinePickupSection.eventsDelegate;
                                    if (foodPodVendedEventsDelegate6 != null) {
                                        VendedOrderDetailsEvent.AutomaticRetryFailed automaticRetryFailed = (VendedOrderDetailsEvent.AutomaticRetryFailed) vendedOrderDetailsEvent;
                                        foodPodVendedEventsDelegate6.onFoodPodInlineError(automaticRetryFailed.getTitle(), automaticRetryFailed.getBody(), automaticRetryFailed.getShowCancelButton());
                                    }
                                } else {
                                    if (!(vendedOrderDetailsEvent instanceof VendedOrderDetailsEvent.PickupFlowTerminated)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    FoodPodVendedEventsDelegate foodPodVendedEventsDelegate7 = wasabiFoodPodInlinePickupSection.eventsDelegate;
                                    if (foodPodVendedEventsDelegate7 != null) {
                                        foodPodVendedEventsDelegate7.onFoodPodPickupFlowTerminated(((VendedOrderDetailsEvent.PickupFlowTerminated) vendedOrderDetailsEvent).getOrderState());
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if (events.collect(jVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = wasabiFoodPodInlinePickupSection;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C00021(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C00042(this.this$0, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WasabiFoodPodInlinePickupSection.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                e0 viewLifecycleOwner = WasabiFoodPodInlinePickupSection.this.fragment.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                u.b bVar = u.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(WasabiFoodPodInlinePickupSection.this, null);
                this.label = 1;
                if (z0.b(viewLifecycleOwner, bVar, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WasabiFoodPodInlinePickupSection(@NotNull Fragment fragment, @NotNull ComposeView composeView, @NotNull OrderDetailStatusView orderDetailStatusView, @NotNull OrderDetailCtaView orderDetailCtaView, @NotNull com.disney.wdpro.fnb.commons.k<VendedOrderDetailsViewModel> kVar, @Nullable FoodPodVendedEventsDelegate foodPodVendedEventsDelegate) {
        this(fragment, composeView, orderDetailStatusView, orderDetailCtaView, kVar, foodPodVendedEventsDelegate, null, 64, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(composeView, "composeHost");
        Intrinsics.checkNotNullParameter(orderDetailStatusView, "statusView");
        Intrinsics.checkNotNullParameter(orderDetailCtaView, "ctaView");
        Intrinsics.checkNotNullParameter(kVar, "viewModelFactory");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1159954717, i, -1, "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection.<anonymous> (WasabiFoodPodInlinePickupSection.kt:60)");
            }
            VendedOrderDetailsUiState vendedOrderDetailsUiStateLambda$0$0 = lambda$0$0(wasabiFoodPodInlinePickupSection.pickupComposeUiState);
            VendedOrderDetailsViewModel viewModel = wasabiFoodPodInlinePickupSection.getViewModel();
            boolean zP = mVar.P(viewModel);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new WasabiFoodPodInlinePickupSection$1$1$1(viewModel);
                mVar.G(objN);
            }
            Function1 function1 = (KFunction) objN;
            VendedOrderDetailsViewModel viewModel2 = wasabiFoodPodInlinePickupSection.getViewModel();
            boolean zP2 = mVar.P(viewModel2);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new WasabiFoodPodInlinePickupSection$1$2$1(viewModel2);
                mVar.G(objN2);
            }
            FoodPodOrderDetailInlineQrComposeKt.FoodPodOrderDetailInlineQrPanel(vendedOrderDetailsUiStateLambda$0$0, function1, (KFunction) objN2, mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private final WasabiFoodPodPickupArgs buildArgs(String orderVnId, String locationId, String facilityName, String instruction, Integer orderState, String pickupType, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean arrivalWindowActive, boolean orderCancellable) {
        String string = this.fragment.getString(R.string.wasabi_food_pod_order_status_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new WasabiFoodPodPickupArgs(string, instruction, orderVnId, locationId, facilityName, orderState, pickupType, entryPoint, arrivalWindowActive, orderCancellable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VendedOrderDetailsViewModel getViewModel() {
        return (VendedOrderDetailsViewModel) this.viewModel.getValue();
    }

    private static final VendedOrderDetailsUiState lambda$0$0(b2<VendedOrderDetailsUiState> b2Var) {
        return (VendedOrderDetailsUiState) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void revealQrSurfaceAfterMaterialSuccess() {
        showInlineQrActiveLayout();
        FoodPodVendedEventsDelegate foodPodVendedEventsDelegate = this.eventsDelegate;
        if (foodPodVendedEventsDelegate != null) {
            foodPodVendedEventsDelegate.onFoodPodQrReady();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Activity screenSecurity$lambda$0(WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection) {
        r rVarRequireActivity = wasabiFoodPodInlinePickupSection.fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return rVarRequireActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showInlineQrActiveLayout() {
        this.visible = true;
        this.composeHost.setVisibility(0);
        this.statusView.setVisibility(8);
        this.ctaView.setVisibility(8);
        this.screenSecurity.onPickupSurfaceShown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoadingPanelForAutomaticRetry() {
        this.visible = true;
        this.statusView.setVisibility(8);
        this.ctaView.setVisibility(8);
        this.composeHost.setVisibility(0);
        this.screenSecurity.onPickupSurfaceShown();
    }

    private final void stopInlinePickupHost(boolean restoreStatusView) {
        getViewModel().onDisappear();
        if (this.visible) {
            this.visible = false;
            this.composeHost.setVisibility(8);
            if (restoreStatusView) {
                this.statusView.setVisibility(0);
            }
            this.screenSecurity.onPickupSurfaceHidden();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VendedOrderDetailsViewModel viewModel_delegate$lambda$0(WasabiFoodPodInlinePickupSection wasabiFoodPodInlinePickupSection, com.disney.wdpro.fnb.commons.k kVar) {
        return (VendedOrderDetailsViewModel) v1.d(wasabiFoodPodInlinePickupSection.fragment, kVar).a(VendedOrderDetailsViewModel.class);
    }

    public final void beginBeingPreparedAutoFetch(@NotNull String displayOrderNumber, @NotNull String orderVnId, @NotNull String locationId, @NotNull String facilityName, @NotNull String stateDescription, @Nullable Integer orderState, @Nullable String pickupType, @NotNull MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean arrivalWindowActive, boolean orderCancellable) {
        Intrinsics.checkNotNullParameter(displayOrderNumber, "displayOrderNumber");
        Intrinsics.checkNotNullParameter(orderVnId, "orderVnId");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(stateDescription, "stateDescription");
        Intrinsics.checkNotNullParameter(entryPoint, WasabiAnalyticsHelper.KEY_ENTRY_POINT);
        showLoadingPanel(displayOrderNumber, orderVnId, locationId, facilityName, stateDescription, orderState, pickupType, entryPoint, arrivalWindowActive, orderCancellable);
        loadBarcode();
    }

    public final void clearReturnGeofenceRequired() {
        getViewModel().clearReturnGeofenceRequired();
    }

    public final boolean consumeReturnGeofenceRequired() {
        return getViewModel().consumeReturnGeofenceRequired();
    }

    public final void hide() {
        stopInlinePickupHost(true);
    }

    public final void hideLoadingPanelForStatusError() {
        if (this.visible) {
            this.visible = false;
            this.composeHost.setVisibility(8);
            this.statusView.setVisibility(0);
            this.ctaView.setVisibility(0);
            this.screenSecurity.onPickupSurfaceHidden();
        }
    }

    public final void hideLoadingPanelRestoreStatus() {
        if (this.visible) {
            this.visible = false;
            getViewModel().onDisappear();
            getViewModel().resetToPreQrIdle();
            this.composeHost.setVisibility(8);
            this.statusView.setVisibility(0);
            this.ctaView.setVisibility(0);
            this.screenSecurity.onPickupSurfaceHidden();
        }
    }

    public final boolean isMaterialFailureActive() {
        return getViewModel().isMaterialFailureActive();
    }

    public final boolean isStandardOrderErrorActive() {
        return getViewModel().isStandardOrderErrorActive();
    }

    /* JADX INFO: renamed from: isVisible, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    public final void loadBarcode() {
        getViewModel().loadBarcode();
    }

    public final void markReturnGeofenceRequiredOnNextAppear() {
        getViewModel().markReturnGeofenceRequiredOnNextAppear();
    }

    public final void onAppear(int orderState) {
        this.lastOrderState = Integer.valueOf(orderState);
        getViewModel().onAppear(orderState);
    }

    public final void onDestroyView() {
        getViewModel().onDisappear();
        this.visible = false;
        this.screenSecurity.onDestroyView();
    }

    public final void onPause() {
        if (this.visible) {
            getViewModel().onDisappear();
        }
        this.screenSecurity.onPause();
    }

    public final void onResume() {
        this.screenSecurity.onResume();
        Integer num = this.lastOrderState;
        if (!this.visible || num == null) {
            return;
        }
        getViewModel().onAppear(num.intValue());
    }

    public final void restorePreQrAfterStandardError() {
        getViewModel().onDisappear();
        if (getViewModel().isStandardOrderErrorActive()) {
            if (this.visible) {
                this.visible = false;
                this.composeHost.setVisibility(8);
                this.screenSecurity.onPickupSurfaceHidden();
                return;
            }
            return;
        }
        if (this.visible) {
            hideLoadingPanelRestoreStatus();
            return;
        }
        getViewModel().resetToPreQrIdle();
        this.statusView.setVisibility(0);
        this.ctaView.setVisibility(0);
        this.screenSecurity.onPickupSurfaceHidden();
    }

    public final void setEventsDelegate(@Nullable FoodPodVendedEventsDelegate delegate) {
        this.eventsDelegate = delegate;
    }

    public final void setGeofenceGate(@Nullable WasabiFoodPodGeofenceGate gate) {
        getViewModel().setGeofenceGate(gate);
    }

    public final void show(@NotNull String displayOrderNumber, @NotNull String orderVnId, @NotNull String locationId, @NotNull String facilityName, @NotNull String stateDescription, @Nullable Integer orderState, @Nullable String pickupType, @NotNull MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean arrivalWindowActive, boolean orderCancellable) {
        Intrinsics.checkNotNullParameter(displayOrderNumber, "displayOrderNumber");
        Intrinsics.checkNotNullParameter(orderVnId, "orderVnId");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(stateDescription, "stateDescription");
        Intrinsics.checkNotNullParameter(entryPoint, WasabiAnalyticsHelper.KEY_ENTRY_POINT);
        showWithInitialData(displayOrderNumber, orderVnId, locationId, facilityName, stateDescription, null, orderState, pickupType, entryPoint, arrivalWindowActive, orderCancellable);
    }

    public final void showLoadingPanel(@NotNull String displayOrderNumber, @NotNull String orderVnId, @NotNull String locationId, @NotNull String facilityName, @NotNull String stateDescription, @Nullable Integer orderState, @Nullable String pickupType, @NotNull MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean arrivalWindowActive, boolean orderCancellable) {
        Intrinsics.checkNotNullParameter(displayOrderNumber, "displayOrderNumber");
        Intrinsics.checkNotNullParameter(orderVnId, "orderVnId");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(stateDescription, "stateDescription");
        Intrinsics.checkNotNullParameter(entryPoint, WasabiAnalyticsHelper.KEY_ENTRY_POINT);
        this.visible = true;
        getViewModel().initLoadingPanel(buildArgs(orderVnId, locationId, facilityName, stateDescription, orderState, pickupType, entryPoint, arrivalWindowActive, orderCancellable));
        this.statusView.setVisibility(8);
        this.ctaView.setVisibility(8);
        this.composeHost.setVisibility(0);
        this.screenSecurity.onPickupSurfaceShown();
    }

    public final void showWithInitialData(@NotNull String displayOrderNumber, @NotNull String orderVnId, @NotNull String locationId, @NotNull String facilityName, @NotNull String stateDescription, @Nullable FoodPodPickupQrData initialData, @Nullable Integer orderState, @Nullable String pickupType, @NotNull MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, boolean arrivalWindowActive, boolean orderCancellable) {
        Intrinsics.checkNotNullParameter(displayOrderNumber, "displayOrderNumber");
        Intrinsics.checkNotNullParameter(orderVnId, "orderVnId");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(stateDescription, "stateDescription");
        Intrinsics.checkNotNullParameter(entryPoint, WasabiAnalyticsHelper.KEY_ENTRY_POINT);
        if (this.visible && initialData == null) {
            return;
        }
        this.visible = true;
        WasabiFoodPodPickupArgs wasabiFoodPodPickupArgsBuildArgs = buildArgs(orderVnId, locationId, facilityName, stateDescription, orderState, pickupType, entryPoint, arrivalWindowActive, orderCancellable);
        if (initialData != null) {
            getViewModel().initWithInitialQrData(wasabiFoodPodPickupArgsBuildArgs, initialData);
            getViewModel().startQrRefreshLoop(true);
        } else {
            getViewModel().init(wasabiFoodPodPickupArgsBuildArgs);
            VendedOrderDetailsViewModel.startQrRefreshLoop$default(getViewModel(), false, 1, null);
        }
        this.statusView.setVisibility(8);
        this.ctaView.setVisibility(8);
        this.composeHost.setVisibility(0);
        this.screenSecurity.onPickupSurfaceShown();
        if (orderState != null) {
            getViewModel().onAppear(orderState.intValue());
        }
    }

    public final void teardownForTerminalOrder() {
        stopInlinePickupHost(false);
    }

    public final void updateOrderContext(@NotNull String orderVnId, @NotNull String locationId, int orderState, boolean arrivalWindowActive, boolean orderCancellable) {
        Intrinsics.checkNotNullParameter(orderVnId, "orderVnId");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        this.lastOrderState = Integer.valueOf(orderState);
        getViewModel().updateOrderContext(orderVnId, locationId, orderState, arrivalWindowActive, orderCancellable);
    }

    public final void wireGeofenceGate(@NotNull final OrderDetailPresenter presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        getViewModel().setGeofenceGate(new WasabiFoodPodGeofenceGate() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection.wireGeofenceGate.1
            @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodGeofenceGate
            public final Object validateGuestLocationForAutomaticRetry(Continuation<? super Boolean> continuation) {
                OrderDetailPresenter orderDetailPresenter = presenter;
                final p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
                pVar.C();
                orderDetailPresenter.validateGeofenceForAutomaticRetry(new Consumer() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodInlinePickupSection$wireGeofenceGate$1$1$1
                    @Override // java.util.function.Consumer
                    public final void accept(Boolean bool) {
                        if (pVar.isActive()) {
                            pVar.resumeWith(Result.constructor-impl(bool));
                        }
                    }
                });
                Object objU = pVar.u();
                if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return objU;
            }
        });
    }

    @JvmOverloads
    public WasabiFoodPodInlinePickupSection(@NotNull Fragment fragment, @NotNull ComposeView composeView, @NotNull OrderDetailStatusView orderDetailStatusView, @NotNull OrderDetailCtaView orderDetailCtaView, @NotNull final com.disney.wdpro.fnb.commons.k<VendedOrderDetailsViewModel> kVar, @Nullable FoodPodVendedEventsDelegate foodPodVendedEventsDelegate, @NotNull PickupScanFidelityWindowController pickupScanFidelityWindowController) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(composeView, "composeHost");
        Intrinsics.checkNotNullParameter(orderDetailStatusView, "statusView");
        Intrinsics.checkNotNullParameter(orderDetailCtaView, "ctaView");
        Intrinsics.checkNotNullParameter(kVar, "viewModelFactory");
        Intrinsics.checkNotNullParameter(pickupScanFidelityWindowController, "windowController");
        this.fragment = fragment;
        this.composeHost = composeView;
        this.statusView = orderDetailStatusView;
        this.ctaView = orderDetailCtaView;
        this.eventsDelegate = foodPodVendedEventsDelegate;
        this.viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.f
            public final Object invoke() {
                return WasabiFoodPodInlinePickupSection.viewModel_delegate$lambda$0(this.a, kVar);
            }
        });
        this.screenSecurity = new WasabiPickupScanFidelityLifecycle(pickupScanFidelityWindowController, new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.g
            public final Object invoke() {
                return WasabiFoodPodInlinePickupSection.screenSecurity$lambda$0(this.a);
            }
        });
        this.pickupComposeUiState = j4.i(new VendedOrderDetailsUiState(null, null, null, null, null, null, null, false, false, 0, 0.0d, null, false, null, null, null, false, false, false, 0, false, false, 4194303, null), (i4) null, 2, (Object) null);
        composeView.setViewCompositionStrategy(f3.d.b);
        composeView.setContent(v.c(-1159954717, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.h
            public final Object invoke(Object obj, Object obj2) {
                return WasabiFoodPodInlinePickupSection._init_$lambda$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }));
        e0 viewLifecycleOwner = fragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.i.d(f0.a(viewLifecycleOwner), (CoroutineContext) null, (r0) null, new AnonymousClass2(null), 3, (Object) null);
    }

    public /* synthetic */ WasabiFoodPodInlinePickupSection(Fragment fragment, ComposeView composeView, OrderDetailStatusView orderDetailStatusView, OrderDetailCtaView orderDetailCtaView, com.disney.wdpro.fnb.commons.k kVar, FoodPodVendedEventsDelegate foodPodVendedEventsDelegate, PickupScanFidelityWindowController pickupScanFidelityWindowController, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragment, composeView, orderDetailStatusView, orderDetailCtaView, kVar, foodPodVendedEventsDelegate, (i & 64) != 0 ? DefaultPickupScanFidelityWindowController.INSTANCE.getInstance() : pickupScanFidelityWindowController);
    }
}
