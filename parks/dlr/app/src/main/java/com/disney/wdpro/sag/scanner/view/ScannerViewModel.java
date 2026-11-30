package com.disney.wdpro.sag.scanner.view;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.s1;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics;
import com.disney.wdpro.sag.common.domain.usecase.GetItemBySkuUseCases;
import com.disney.wdpro.sag.common.ext.SessionExtKt;
import com.disney.wdpro.sag.common.viewmodel.GetItemBySkuAccessibilityModel;
import com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder;
import com.disney.wdpro.sag.price_checker.PriceCheckerSession;
import com.disney.wdpro.sag.price_checker.analytics.PriceCheckerAnalyticsHelper;
import com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClient;
import com.disney.wdpro.sag.scanner.model.ScannerContentModel;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0017\u0018\u0000 \u0080\u00012\u00020\u00012\u00020\u0002:\n\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0080\u0001Bq\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010!J\u0019\u0010&\u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b,\u0010+J!\u0010/\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020(2\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u001f2\n\b\u0002\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u001f¢\u0006\u0004\b5\u0010!J\u0017\u00108\u001a\u0002072\b\b\u0002\u00106\u001a\u00020(¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u001f¢\u0006\u0004\b:\u0010!J\u0015\u0010;\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b;\u0010+J\u001f\u0010<\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020(2\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b<\u00100J\u0015\u0010=\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b=\u0010+J\r\u0010>\u001a\u00020\u001f¢\u0006\u0004\b>\u0010!J\r\u0010?\u001a\u00020\u001f¢\u0006\u0004\b?\u0010!J\r\u0010@\u001a\u00020\u001f¢\u0006\u0004\b@\u0010!J\u0017\u0010A\u001a\u00020\u001f2\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bG\u0010FJE\u0010N\u001a\u0002072\u0006\u0010I\u001a\u00020H2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010$¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u001fH\u0016¢\u0006\u0004\bT\u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010UR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010VR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010WR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010XR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010YR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010ZR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010[R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\\R\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020^0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020b0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010e\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\"\u0010g\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010f\u001a\u0004\bh\u0010i\"\u0004\bj\u0010+R(\u00102\u001a\u0002018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b2\u0010k\u0012\u0004\bp\u0010!\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR$\u0010s\u001a\u00020q2\u0006\u0010r\u001a\u00020q8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u0017\u0010z\u001a\b\u0012\u0004\u0012\u00020^0w8F¢\u0006\u0006\u001a\u0004\bx\u0010yR\u0017\u0010|\u001a\b\u0012\u0004\u0012\u00020b0w8F¢\u0006\u0006\u001a\u0004\b{\u0010yR\u0014\u0010\u007f\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~¨\u0006\u0085\u0001"}, d2 = {"Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "session", "Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;", "shoppingBagRepository", "Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClient;", "priceCheckerApiClient", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "copyProvider", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;", "priceCheckerSession", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "scanAndGoAnalyticsHelper", "Lcom/disney/wdpro/sag/price_checker/analytics/PriceCheckerAnalyticsHelper;", "priceCheckerAnalyticsHelper", "Lyp/b;", "dispatcherProvider", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;", "bagEventRecorder", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;", "scannerEventRecorder", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder;", "priceCheckScannerEventRecorder", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "eventRecorderResourceWrapper", "Lcom/disney/wdpro/sag/common/domain/usecase/GetItemBySkuUseCases;", "useCases", "<init>", "(Lcom/disney/wdpro/sag/ScanAndGoSession;Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClient;Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;Lcom/disney/wdpro/sag/price_checker/analytics/PriceCheckerAnalyticsHelper;Lyp/b;Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;Lcom/disney/wdpro/sag/common/domain/usecase/GetItemBySkuUseCases;)V", "", "setUI", "()V", "recordInitializationBegin", "recordInitializationSuccess", "", "errorDescription", "recordInitializationFailure", "(Ljava/lang/String;)V", "", "enabled", "recordToggleFlashLightBegin", "(Z)V", "recordToggleFlashLightSuccess", "", "throwable", "recordToggleFlashLightFailure", "(ZLjava/lang/Throwable;)V", "", "cooldownMillis", "start", "(Ljava/lang/Long;)V", "pauseScanMode", "delayed", "Lkotlinx/coroutines/f2;", "resumeScanMode", "(Z)Lkotlinx/coroutines/f2;", "toggleFlashState", "onFlashLightBegin", "onFlashLightError", "onFlashLightSuccess", "onScannerCameraError", "onScannerCameraViewBegin", "onScannerCameraViewSuccess", "onScannerCameraViewError", "(Ljava/lang/Throwable;)V", "Landroidx/lifecycle/e0;", "owner", "onPause", "(Landroidx/lifecycle/e0;)V", "onResume", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$AnalyticsStatesAndActions;", "analytic", "barcode", "flashLightState", "userAlertTitle", "userAlertMessage", "handleAnalytics", "(Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$AnalyticsStatesAndActions;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/sag/data/model/BagItem;", "bagItem", "recordAnalyticsAddedToCartSuccess", "(Lcom/disney/wdpro/sag/data/model/BagItem;)V", "recordGoToShoppingBag", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "Lcom/disney/wdpro/sag/price_checker/analytics/PriceCheckerAnalyticsHelper;", "Lyp/b;", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerEvents;", "mutableScannerEventsLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerStates;", "mutableScreenStateLiveData", "Landroidx/lifecycle/r0;", "flashEnabled", "Z", "hasSurface", "getHasSurface", "()Z", "setHasSurface", "J", "getCooldownMillis", "()J", "setCooldownMillis", "(J)V", "getCooldownMillis$annotations", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerMode;", ServicesConstants.VALUE, "scanMode", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerMode;", "getScanMode", "()Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerMode;", "Landroidx/lifecycle/m0;", "getScannerEventsLiveData", "()Landroidx/lifecycle/m0;", "scannerEventsLiveData", "getScreenStateLiveData", "screenStateLiveData", "getEventRecorderSection", "()Ljava/lang/String;", "eventRecorderSection", "Companion", "AnalyticsStatesAndActions", "ScannerMode", "ScannerStates", "ScannerEvents", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public class ScannerViewModel extends GetItemBySkuParentViewModel implements DefaultLifecycleObserver {
    private static final long DEFAULT_COOLDOWN_IN_MILLIS = 3000;
    private long cooldownMillis;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @NotNull
    private final yp.b dispatcherProvider;

    @NotNull
    private final MobileCheckoutEventRecorderResourceWrapper eventRecorderResourceWrapper;
    private boolean flashEnabled;
    private boolean hasSurface;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<ScannerEvents> mutableScannerEventsLiveData;

    @NotNull
    private final r0<ScannerStates> mutableScreenStateLiveData;

    @NotNull
    private final MobileCheckoutPriceCheckScannerEventRecorder priceCheckScannerEventRecorder;

    @NotNull
    private final PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper;

    @NotNull
    private final PriceCheckerSession priceCheckerSession;

    @NotNull
    private final ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper;

    @NotNull
    private ScannerMode scanMode;

    @NotNull
    private final MobileCheckoutScannerEventRecorder scannerEventRecorder;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$AnalyticsStatesAndActions;", "", "<init>", "(Ljava/lang/String;I)V", "EXIT_SCANNER", "FLASHLIGHT_STATE", "SCANNER_STATE", "OPEN_MANUAL_SEARCH", "SCANNED_SUCCESSFUL", "SCANNED_ERROR", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum AnalyticsStatesAndActions {
        EXIT_SCANNER,
        FLASHLIGHT_STATE,
        SCANNER_STATE,
        OPEN_MANUAL_SEARCH,
        SCANNED_SUCCESSFUL,
        SCANNED_ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<AnalyticsStatesAndActions> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerEvents;", "", "<init>", "()V", "FlashLightError", "ScannerCameraError", "ToggleFlashLight", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerEvents$FlashLightError;", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerEvents$ScannerCameraError;", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerEvents$ToggleFlashLight;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class ScannerEvents {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerEvents$FlashLightError;", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerEvents;", "title", "", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDetail", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class FlashLightError extends ScannerEvents {
            public static final int $stable = 0;

            @NotNull
            private final String detail;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FlashLightError(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "detail");
                this.title = str;
                this.detail = str2;
            }

            @NotNull
            public final String getDetail() {
                return this.detail;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerEvents$ScannerCameraError;", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerEvents;", "title", "", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDetail", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ScannerCameraError extends ScannerEvents {
            public static final int $stable = 0;

            @NotNull
            private final String detail;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScannerCameraError(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "detail");
                this.title = str;
                this.detail = str2;
            }

            @NotNull
            public final String getDetail() {
                return this.detail;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerEvents$ToggleFlashLight;", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerEvents;", "enabled", "", "<init>", "(Z)V", "getEnabled", "()Z", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ToggleFlashLight extends ScannerEvents {
            public static final int $stable = 0;
            private final boolean enabled;

            public ToggleFlashLight(boolean z) {
                super(null);
                this.enabled = z;
            }

            public final boolean getEnabled() {
                return this.enabled;
            }
        }

        public /* synthetic */ ScannerEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ScannerEvents() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerMode;", "", "<init>", "(Ljava/lang/String;I)V", "ScanMode", "SuspendedScanMode", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum ScannerMode {
        ScanMode,
        SuspendedScanMode;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ScannerMode> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerStates;", "", "<init>", "()V", "SetUI", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerStates$SetUI;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class ScannerStates {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerStates$SetUI;", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerStates;", "contentModel", "Lcom/disney/wdpro/sag/scanner/model/ScannerContentModel;", "accessibilityModel", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuAccessibilityModel;", "<init>", "(Lcom/disney/wdpro/sag/scanner/model/ScannerContentModel;Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuAccessibilityModel;)V", "getContentModel", "()Lcom/disney/wdpro/sag/scanner/model/ScannerContentModel;", "getAccessibilityModel", "()Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuAccessibilityModel;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class SetUI extends ScannerStates {
            public static final int $stable = 0;

            @NotNull
            private final GetItemBySkuAccessibilityModel accessibilityModel;

            @NotNull
            private final ScannerContentModel contentModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SetUI(@NotNull ScannerContentModel scannerContentModel, @NotNull GetItemBySkuAccessibilityModel getItemBySkuAccessibilityModel) {
                super(null);
                Intrinsics.checkNotNullParameter(scannerContentModel, "contentModel");
                Intrinsics.checkNotNullParameter(getItemBySkuAccessibilityModel, "accessibilityModel");
                this.contentModel = scannerContentModel;
                this.accessibilityModel = getItemBySkuAccessibilityModel;
            }

            @NotNull
            public final GetItemBySkuAccessibilityModel getAccessibilityModel() {
                return this.accessibilityModel;
            }

            @NotNull
            public final ScannerContentModel getContentModel() {
                return this.contentModel;
            }
        }

        public /* synthetic */ ScannerStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ScannerStates() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.scanner.view.ScannerViewModel$handleAnalytics$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.scanner.view.ScannerViewModel$handleAnalytics$1", f = "ScannerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnalyticsStatesAndActions $analytic;
        final /* synthetic */ String $barcode;
        final /* synthetic */ Boolean $flashLightState;
        final /* synthetic */ String $userAlertMessage;
        final /* synthetic */ String $userAlertTitle;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.sag.scanner.view.ScannerViewModel$handleAnalytics$1$WhenMappings */
        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AnalyticsStatesAndActions.values().length];
                try {
                    iArr[AnalyticsStatesAndActions.SCANNED_SUCCESSFUL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.OPEN_MANUAL_SEARCH.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.EXIT_SCANNER.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.SCANNER_STATE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.FLASHLIGHT_STATE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.SCANNED_ERROR.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AnalyticsStatesAndActions analyticsStatesAndActions, String str, Boolean bool, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$analytic = analyticsStatesAndActions;
            this.$barcode = str;
            this.$flashLightState = bool;
            this.$userAlertTitle = str2;
            this.$userAlertMessage = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScannerViewModel.this.new AnonymousClass1(this.$analytic, this.$barcode, this.$flashLightState, this.$userAlertTitle, this.$userAlertMessage, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MMCPriceCheckBaseAnalytics mMCPriceCheckBaseAnalytics = ScannerViewModel.this.isPriceChecker$scan_and_go_lib_release() ? ScannerViewModel.this.priceCheckerAnalyticsHelper : ScannerViewModel.this.scanAndGoAnalyticsHelper;
            Facility facility = ScannerViewModel.this.isPriceChecker$scan_and_go_lib_release() ? ScannerViewModel.this.priceCheckerSession.getFacility() : ScannerViewModel.this.getSession().getFacility();
            Integer numBoxInt = ScannerViewModel.this.isPriceChecker$scan_and_go_lib_release() ? null : Boxing.boxInt(ScannerViewModel.this.getSession().getShoppingBag().totalQuantityOfItems());
            if (facility != null) {
                AnalyticsStatesAndActions analyticsStatesAndActions = this.$analytic;
                String str = this.$barcode;
                Boolean bool = this.$flashLightState;
                String str2 = this.$userAlertTitle;
                String str3 = this.$userAlertMessage;
                switch (WhenMappings.$EnumSwitchMapping$0[analyticsStatesAndActions.ordinal()]) {
                    case MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX /* 1 */:
                        String id = facility.getId();
                        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                        String name = facility.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        mMCPriceCheckBaseAnalytics.trackActionScan(id, name, str, true);
                        break;
                    case ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS /* 2 */:
                        String id2 = facility.getId();
                        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                        String name2 = facility.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        mMCPriceCheckBaseAnalytics.trackActionOpenManualSearch(id2, name2);
                        break;
                    case 3:
                        String id3 = facility.getId();
                        Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                        String name3 = facility.getName();
                        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                        mMCPriceCheckBaseAnalytics.trackActionExitScanner(id3, name3);
                        break;
                    case 4:
                        String id4 = facility.getId();
                        Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
                        String name4 = facility.getName();
                        Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                        mMCPriceCheckBaseAnalytics.trackStateScan(id4, name4, numBoxInt);
                        break;
                    case ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS /* 5 */:
                        String id5 = facility.getId();
                        Intrinsics.checkNotNullExpressionValue(id5, "getId(...)");
                        String name5 = facility.getName();
                        Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
                        mMCPriceCheckBaseAnalytics.trackActionFlashlightToggle(id5, name5, bool);
                        break;
                    case 6:
                        String id6 = facility.getId();
                        Intrinsics.checkNotNullExpressionValue(id6, "getId(...)");
                        String name6 = facility.getName();
                        Intrinsics.checkNotNullExpressionValue(name6, "getName(...)");
                        MMCPriceCheckBaseAnalytics.trackActionScan$default(mMCPriceCheckBaseAnalytics, id6, name6, str, false, 8, null);
                        if (str2 != null && str3 != null) {
                            String id7 = facility.getId();
                            Intrinsics.checkNotNullExpressionValue(id7, "getId(...)");
                            String name7 = facility.getName();
                            Intrinsics.checkNotNullExpressionValue(name7, "getName(...)");
                            if (str == null) {
                                str = "";
                            }
                            mMCPriceCheckBaseAnalytics.trackEnterBarcodeUserAlert(id7, name7, str2, str3, str);
                        }
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.scanner.view.ScannerViewModel$resumeScanMode$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.scanner.view.ScannerViewModel$resumeScanMode$1", f = "ScannerViewModel.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00791 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $delayed;
        int label;
        final /* synthetic */ ScannerViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00791(boolean z, ScannerViewModel scannerViewModel, Continuation<? super C00791> continuation) {
            super(2, continuation);
            this.$delayed = z;
            this.this$0 = scannerViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00791(this.$delayed, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$delayed) {
                    long cooldownMillis = this.this$0.getCooldownMillis();
                    this.label = 1;
                    if (z0.b(cooldownMillis, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.scanMode = ScannerMode.ScanMode;
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ScannerViewModel(@NotNull ScanAndGoSession scanAndGoSession, @NotNull ShoppingBagRepository shoppingBagRepository, @NotNull PriceCheckerApiClient priceCheckerApiClient, @NotNull ScanAndGoCopyProvider scanAndGoCopyProvider, @NotNull PriceCheckerSession priceCheckerSession, @NotNull ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, @NotNull PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper, @NotNull yp.b bVar, @NotNull MobileCheckoutShoppingBagEventRecorder mobileCheckoutShoppingBagEventRecorder, @NotNull MobileCheckoutScannerEventRecorder mobileCheckoutScannerEventRecorder, @NotNull MobileCheckoutPriceCheckScannerEventRecorder mobileCheckoutPriceCheckScannerEventRecorder, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper, @NotNull GetItemBySkuUseCases getItemBySkuUseCases) {
        super(scanAndGoSession, shoppingBagRepository, priceCheckerApiClient, scanAndGoCopyProvider, priceCheckerSession, scanAndGoAnalyticsHelper, priceCheckerAnalyticsHelper, mobileCheckoutShoppingBagEventRecorder, mobileCheckoutScannerEventRecorder, mobileCheckoutPriceCheckScannerEventRecorder, mobileCheckoutEventRecorderResourceWrapper, getItemBySkuUseCases);
        Intrinsics.checkNotNullParameter(scanAndGoSession, "session");
        Intrinsics.checkNotNullParameter(shoppingBagRepository, "shoppingBagRepository");
        Intrinsics.checkNotNullParameter(priceCheckerApiClient, "priceCheckerApiClient");
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(priceCheckerSession, "priceCheckerSession");
        Intrinsics.checkNotNullParameter(scanAndGoAnalyticsHelper, "scanAndGoAnalyticsHelper");
        Intrinsics.checkNotNullParameter(priceCheckerAnalyticsHelper, "priceCheckerAnalyticsHelper");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(mobileCheckoutShoppingBagEventRecorder, "bagEventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutScannerEventRecorder, "scannerEventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutPriceCheckScannerEventRecorder, "priceCheckScannerEventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "eventRecorderResourceWrapper");
        Intrinsics.checkNotNullParameter(getItemBySkuUseCases, "useCases");
        this.copyProvider = scanAndGoCopyProvider;
        this.priceCheckerSession = priceCheckerSession;
        this.scanAndGoAnalyticsHelper = scanAndGoAnalyticsHelper;
        this.priceCheckerAnalyticsHelper = priceCheckerAnalyticsHelper;
        this.dispatcherProvider = bVar;
        this.scannerEventRecorder = mobileCheckoutScannerEventRecorder;
        this.priceCheckScannerEventRecorder = mobileCheckoutPriceCheckScannerEventRecorder;
        this.eventRecorderResourceWrapper = mobileCheckoutEventRecorderResourceWrapper;
        this.mutableScannerEventsLiveData = new com.disney.wdpro.commons.livedata.b<>();
        this.mutableScreenStateLiveData = new r0<>();
        this.cooldownMillis = 3000L;
        this.scanMode = ScannerMode.ScanMode;
    }

    public static /* synthetic */ void getCooldownMillis$annotations() {
    }

    public static /* synthetic */ f2 handleAnalytics$default(ScannerViewModel scannerViewModel, AnalyticsStatesAndActions analyticsStatesAndActions, String str, Boolean bool, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleAnalytics");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        return scannerViewModel.handleAnalytics(analyticsStatesAndActions, str, bool, str2, str3);
    }

    private final void recordInitializationBegin() {
        if (isPriceChecker$scan_and_go_lib_release()) {
            this.priceCheckScannerEventRecorder.initialization(new MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Begin(null, null, this.priceCheckerSession.getFacilityId(), this.eventRecorderResourceWrapper.priceCheckerInitializationBeginDescription(this.priceCheckerSession.getFacilityName()), 3, null));
            return;
        }
        MobileCheckoutScannerEventRecorder mobileCheckoutScannerEventRecorder = this.scannerEventRecorder;
        String facilityId = SessionExtKt.getFacilityId(getSession());
        MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper = this.eventRecorderResourceWrapper;
        Facility facility = getSession().getFacility();
        mobileCheckoutScannerEventRecorder.initialization(new MobileCheckoutScannerEventRecorder.InitializationParams.Begin(null, null, facilityId, mobileCheckoutEventRecorderResourceWrapper.scannerInitializationBeginDescription(facility != null ? facility.getName() : null), 3, null));
    }

    private final void recordInitializationFailure(String errorDescription) {
        if (isPriceChecker$scan_and_go_lib_release()) {
            this.priceCheckScannerEventRecorder.initialization(new MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Failure(null, null, this.priceCheckerSession.getFacilityId(), null, errorDescription, this.eventRecorderResourceWrapper.priceCheckerInitializationFailureDescription(this.priceCheckerSession.getFacilityName()), 11, null));
            return;
        }
        MobileCheckoutScannerEventRecorder mobileCheckoutScannerEventRecorder = this.scannerEventRecorder;
        String facilityId = SessionExtKt.getFacilityId(getSession());
        MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper = this.eventRecorderResourceWrapper;
        Facility facility = getSession().getFacility();
        mobileCheckoutScannerEventRecorder.initialization(new MobileCheckoutScannerEventRecorder.InitializationParams.Failure(null, null, facilityId, null, errorDescription, mobileCheckoutEventRecorderResourceWrapper.scannerInitializationFailureDescription(facility != null ? facility.getName() : null), 11, null));
    }

    private final void recordInitializationSuccess() {
        if (isPriceChecker$scan_and_go_lib_release()) {
            this.priceCheckScannerEventRecorder.initialization(new MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Success(null, null, this.priceCheckerSession.getFacilityId(), this.eventRecorderResourceWrapper.priceCheckerInitializationSuccessDescription(this.priceCheckerSession.getFacilityName()), 3, null));
            return;
        }
        MobileCheckoutScannerEventRecorder mobileCheckoutScannerEventRecorder = this.scannerEventRecorder;
        String facilityId = SessionExtKt.getFacilityId(getSession());
        MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper = this.eventRecorderResourceWrapper;
        Facility facility = getSession().getFacility();
        mobileCheckoutScannerEventRecorder.initialization(new MobileCheckoutScannerEventRecorder.InitializationParams.Success(null, null, facilityId, mobileCheckoutEventRecorderResourceWrapper.scannerInitializationSuccessDescription(facility != null ? facility.getName() : null), 3, null));
    }

    private final void recordToggleFlashLightBegin(boolean enabled) {
        if (isPriceChecker$scan_and_go_lib_release()) {
            this.priceCheckScannerEventRecorder.toggleFlashLight(new MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Begin(null, null, this.priceCheckerSession.getFacilityId(), enabled, this.eventRecorderResourceWrapper.priceCheckerToggleFlashLightBeginDescription(enabled), 3, null));
        } else {
            this.scannerEventRecorder.toggleFlashLight(new MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Begin(null, null, SessionExtKt.getFacilityId(getSession()), enabled, this.eventRecorderResourceWrapper.scannerToggleFlashLightBeginDescription(enabled), 3, null));
        }
    }

    private final void recordToggleFlashLightFailure(boolean enabled, Throwable throwable) {
        if (isPriceChecker$scan_and_go_lib_release()) {
            this.priceCheckScannerEventRecorder.toggleFlashLight(new MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Failure(null, null, this.priceCheckerSession.getFacilityId(), null, enabled, z.a(throwable), this.eventRecorderResourceWrapper.priceCheckerToggleFlashLightFailureDescription(enabled), 11, null));
        } else {
            this.scannerEventRecorder.toggleFlashLight(new MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Failure(null, null, SessionExtKt.getFacilityId(getSession()), null, enabled, z.a(throwable), this.eventRecorderResourceWrapper.scannerToggleFlashLightFailureDescription(enabled), 11, null));
        }
    }

    private final void recordToggleFlashLightSuccess(boolean enabled) {
        if (isPriceChecker$scan_and_go_lib_release()) {
            this.priceCheckScannerEventRecorder.toggleFlashLight(new MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Success(null, null, this.priceCheckerSession.getFacilityId(), enabled, this.eventRecorderResourceWrapper.priceCheckerToggleFlashLightSuccessDescription(enabled), 3, null));
        } else {
            this.scannerEventRecorder.toggleFlashLight(new MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Success(null, null, SessionExtKt.getFacilityId(getSession()), enabled, this.eventRecorderResourceWrapper.scannerToggleFlashLightSuccessDescription(enabled), 3, null));
        }
    }

    public static /* synthetic */ f2 resumeScanMode$default(ScannerViewModel scannerViewModel, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeScanMode");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        return scannerViewModel.resumeScanMode(z);
    }

    private final void setUI() {
        String accessibilityBubbleBag = null;
        ScannerContentModel scannerContentModel = new ScannerContentModel(this.copyProvider.titleScanner(isPriceChecker$scan_and_go_lib_release()), this.copyProvider.typeBarcodeManually(isPriceChecker$scan_and_go_lib_release()), isPriceChecker$scan_and_go_lib_release(), isPriceChecker$scan_and_go_lib_release() ? null : Integer.valueOf(getSession().getShoppingBag().totalQuantityOfItems()));
        r0<ScannerStates> r0Var = this.mutableScreenStateLiveData;
        String accessibilityBubbleBagIconRole = this.copyProvider.getAccessibilityBubbleBagIconRole();
        Integer bubbleNumberOfItems = scannerContentModel.getBubbleNumberOfItems();
        if (bubbleNumberOfItems != null) {
            accessibilityBubbleBag = this.copyProvider.getAccessibilityBubbleBag(bubbleNumberOfItems.intValue());
        }
        r0Var.postValue(new ScannerStates.SetUI(scannerContentModel, new GetItemBySkuAccessibilityModel(accessibilityBubbleBagIconRole, accessibilityBubbleBag)));
    }

    public static /* synthetic */ void start$default(ScannerViewModel scannerViewModel, Long l, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
        }
        if ((i & 1) != 0) {
            l = null;
        }
        scannerViewModel.start(l);
    }

    public final long getCooldownMillis() {
        return this.cooldownMillis;
    }

    @Override // com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel
    @NotNull
    public String getEventRecorderSection() {
        return isPriceChecker$scan_and_go_lib_release() ? nq.a.PriceCheckScanner.getSection() : nq.a.Scanner.getSection();
    }

    public final boolean getHasSurface() {
        return this.hasSurface;
    }

    @NotNull
    public final ScannerMode getScanMode() {
        return this.scanMode;
    }

    @NotNull
    public final m0<ScannerEvents> getScannerEventsLiveData() {
        return this.mutableScannerEventsLiveData;
    }

    @NotNull
    public final m0<ScannerStates> getScreenStateLiveData() {
        return this.mutableScreenStateLiveData;
    }

    @NotNull
    public final f2 handleAnalytics(@NotNull AnalyticsStatesAndActions analytic, @Nullable String barcode, @Nullable Boolean flashLightState, @Nullable String userAlertTitle, @Nullable String userAlertMessage) {
        Intrinsics.checkNotNullParameter(analytic, "analytic");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(analytic, barcode, flashLightState, userAlertTitle, userAlertMessage, null), 3, (Object) null);
    }

    public /* bridge */ /* synthetic */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public /* bridge */ /* synthetic */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    public final void onFlashLightBegin(boolean enabled) {
        recordToggleFlashLightBegin(enabled);
    }

    public final void onFlashLightError(boolean enabled, @Nullable Throwable throwable) {
        this.mutableScannerEventsLiveData.postValue(new ScannerEvents.FlashLightError(this.copyProvider.getFlashLightTitleError(), this.copyProvider.getFlashLightDetailError()));
        recordToggleFlashLightFailure(enabled, throwable);
    }

    public final void onFlashLightSuccess(boolean enabled) {
        recordToggleFlashLightSuccess(enabled);
    }

    public void onPause(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.flashEnabled) {
            toggleFlashState();
        }
        super.onPause(owner);
        pauseScanMode();
    }

    public void onResume(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
        resumeScanMode$default(this, false, 1, null);
    }

    public final void onScannerCameraError() {
        this.mutableScannerEventsLiveData.postValue(new ScannerEvents.ScannerCameraError(this.copyProvider.getScannerCameraTitleError(), this.copyProvider.getScannerCameraDetailError()));
    }

    public final void onScannerCameraViewBegin() {
        recordInitializationBegin();
    }

    public final void onScannerCameraViewError(@Nullable Throwable throwable) {
        this.mutableScannerEventsLiveData.postValue(new ScannerEvents.ScannerCameraError(this.copyProvider.getScannerCameraTitleError(), this.copyProvider.getScannerCameraDetailError()));
        recordInitializationFailure(z.a(throwable));
    }

    public final void onScannerCameraViewSuccess() {
        recordInitializationSuccess();
    }

    public /* bridge */ /* synthetic */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public /* bridge */ /* synthetic */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }

    public final void pauseScanMode() {
        this.scanMode = ScannerMode.SuspendedScanMode;
    }

    @Override // com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel
    public void recordAnalyticsAddedToCartSuccess(@NotNull BagItem bagItem) {
        Intrinsics.checkNotNullParameter(bagItem, "bagItem");
        this.scanAndGoAnalyticsHelper.trackActionScannerAddCartSuccess(getSession().getFacility(), bagItem);
    }

    @Override // com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel
    public void recordGoToShoppingBag() {
        super.recordGoToShoppingBag();
        if (isPriceChecker$scan_and_go_lib_release()) {
            return;
        }
        this.scanAndGoAnalyticsHelper.trackActionViewCartScanner(getSession().getFacility(), getSession().getShoppingBag().totalQuantityOfItems());
    }

    @NotNull
    public final f2 resumeScanMode(boolean delayed) {
        return kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00791(delayed, this, null), 2, (Object) null);
    }

    public final void setCooldownMillis(long j) {
        this.cooldownMillis = j;
    }

    public final void setHasSurface(boolean z) {
        this.hasSurface = z;
    }

    public final void start(@Nullable Long cooldownMillis) {
        setUI();
        if (cooldownMillis != null) {
            this.cooldownMillis = cooldownMillis.longValue();
        }
        handleAnalytics$default(this, AnalyticsStatesAndActions.SCANNER_STATE, null, null, null, null, 30, null);
        this.hasSurface = false;
        checkForValidations();
    }

    public final void toggleFlashState() {
        this.flashEnabled = !this.flashEnabled;
        this.mutableScannerEventsLiveData.postValue(new ScannerEvents.ToggleFlashLight(this.flashEnabled));
        handleAnalytics$default(this, AnalyticsStatesAndActions.FLASHLIGHT_STATE, null, Boolean.valueOf(this.flashEnabled), null, null, 26, null);
    }
}
