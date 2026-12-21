package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings;

import android.text.SpannableString;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.R;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBatteryStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBleTokenStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeConnectionRetryStrategyType;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MASwitchWithLoaderDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.ui.views.MASwitchWithLoader;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.dcl_magicband_plus.R$string;
import com.go.disney.disneycruise.dcl_magicband_plus.R$style;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.ResourceProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.MBPlusSettingType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.eventmodule.HawkeyeReporterProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMediaType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector.HawkeyeHubGuest;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.management_settings.HawkeyeMbpPhysicalDevice;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpPhysicalDeviceUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.error.HawkeyeErrorTypes;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler.VirtualQueueJobServiceHelper;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 h2\u00020\u0001:\u0002ihB9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0016JW\u0010%\u001a\u00020\u00122F\u0010$\u001aB\b\u0001\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110 ¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\"\u0012\u0006\u0012\u0004\u0018\u00010#0\u001bH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020)2\u0006\u0010,\u001a\u00020'H\u0002¢\u0006\u0004\b-\u0010+J-\u00103\u001a\u00020)2\u0006\u0010.\u001a\u00020'2\u0006\u00100\u001a\u00020/2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001201H\u0002¢\u0006\u0004\b3\u00104J-\u00105\u001a\u00020)2\u0006\u0010.\u001a\u00020'2\u0006\u00100\u001a\u00020/2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001201H\u0002¢\u0006\u0004\b5\u00104J-\u00106\u001a\u00020)2\u0006\u0010.\u001a\u00020'2\u0006\u00100\u001a\u00020/2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001201H\u0002¢\u0006\u0004\b6\u00104J5\u00108\u001a\u00020)2\u0006\u0010.\u001a\u00020'2\u0006\u00107\u001a\u00020'2\u0006\u00100\u001a\u00020/2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001201H\u0002¢\u0006\u0004\b8\u00109J5\u0010:\u001a\u00020)2\u0006\u0010.\u001a\u00020'2\u0006\u00107\u001a\u00020'2\u0006\u00100\u001a\u00020/2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001201H\u0002¢\u0006\u0004\b:\u00109J\u0010\u0010;\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00122\u0006\u0010=\u001a\u00020 H\u0002¢\u0006\u0004\b>\u0010?J\u001d\u0010C\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u00102\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0012¢\u0006\u0004\bE\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010F\u001a\u0004\bG\u0010HR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010IR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010JR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010KR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010LR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010MR\u001c\u0010P\u001a\b\u0012\u0004\u0012\u00020O0N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020O0R8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020)0W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010^R\u0018\u0010_\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010b\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010cR\u0016\u0010e\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010cR\u0016\u0010f\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010cR\u0016\u0010g\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010c¨\u0006j"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "hawkeyeHeadless", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeGetMbpPhysicalDeviceUseCase;", "physicalDeviceUseCase", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "containerConfig", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/ResourceProvider;", "mResourceProvider", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider;", "hawkeyeReporterProvider", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "analytics", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeGetMbpPhysicalDeviceUseCase;Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/ResourceProvider;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;", "band", "", "displaySettingsModal", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;)V", "bandLightOnClick", "()V", "reduceBrightnessOnClick", "vibrationOnClick", "motionOnClick", "experienceOnClick", "Lkotlin/Function3;", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "Lkotlin/ParameterName;", AppMeasurementSdk.ConditionalUserProperty.NAME, "hub", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "status", "Lkotlin/coroutines/Continuation;", "", "task", "updateSetting", "(Lkotlin/jvm/functions/Function3;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getSectionTitle", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "explanation", "getExplanationSection", "text", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "switchState", "Lkotlin/Function0;", "onClick", "getBandLightSwitch", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getReducedBrightnessSwitch", "getVibrationSwitch", "description", "getMotionSwitch", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getExperienceSwitch", "updateViewItemsWithUpdatedStatus", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceStatus", "updateViewItems", "(Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;)V", "hawkeyeMagicBandPlus", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;", "guest", "initialization", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;)V", "saveButtonClick", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "getHawkeyeHeadless", "()Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeGetMbpPhysicalDeviceUseCase;", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/ResourceProvider;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel$SettingsModalScreenState;", "_screenState", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "screenState", "Landroidx/lifecycle/LiveData;", "getScreenState", "()Landroidx/lifecycle/LiveData;", "", "viewItems", "Ljava/util/List;", "getViewItems", "()Ljava/util/List;", "magicBandPlusHub", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;", "magicBandPlusDeviceStatus", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "", "ledsEnabledLocal", "Z", "hapticsEnabledLocal", "ledBrightnessReducedLocal", "motionEnabledLocal", "experienceEnabledLocal", "Companion", "SettingsModalScreenState", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HawkeyeSettingsModalViewModel extends ViewModel {
    private static final String TAG = HawkeyeSettingsModalViewModel.class.getSimpleName();
    private MutableLiveData<SettingsModalScreenState> _screenState;
    private final ManagementOptionsAnalytics analytics;
    private final MAContainerConfig containerConfig;
    private boolean experienceEnabledLocal;
    private HawkeyeHubGuest guest;
    private boolean hapticsEnabledLocal;
    private final HawkeyeHeadless hawkeyeHeadless;
    private final HawkeyeReporterProvider hawkeyeReporterProvider;
    private boolean ledBrightnessReducedLocal;
    private boolean ledsEnabledLocal;
    private final ResourceProvider mResourceProvider;
    private HawkeyePeripheralDeviceStatus magicBandPlusDeviceStatus;
    private MagicBandPlusHub magicBandPlusHub;
    private boolean motionEnabledLocal;
    private HawkeyeGetMbpPhysicalDeviceUseCase physicalDeviceUseCase;
    private final LiveData<SettingsModalScreenState> screenState;
    private final List<MADiffUtilAdapterItem> viewItems;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$updateViewItemsWithUpdatedStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel", f = "HawkeyeSettingsModalViewModel.kt", i = {0, 0}, l = {348}, m = "updateViewItemsWithUpdatedStatus", n = {"this", "updatedStatus"}, s = {"L$0", "L$1"})
    static final class C05641 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05641(Continuation<? super C05641> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeSettingsModalViewModel.this.updateViewItemsWithUpdatedStatus(this);
        }
    }

    public final HawkeyeHeadless getHawkeyeHeadless() {
        return this.hawkeyeHeadless;
    }

    @Inject
    public HawkeyeSettingsModalViewModel(HawkeyeHeadless hawkeyeHeadless, HawkeyeGetMbpPhysicalDeviceUseCase hawkeyeGetMbpPhysicalDeviceUseCase, MAContainerConfig mAContainerConfig, ResourceProvider resourceProvider, HawkeyeReporterProvider hawkeyeReporterProvider, ManagementOptionsAnalytics managementOptionsAnalytics) {
        Intrinsics.checkNotNullParameter(hawkeyeHeadless, "hawkeyeHeadless");
        Intrinsics.checkNotNullParameter(hawkeyeGetMbpPhysicalDeviceUseCase, "physicalDeviceUseCase");
        Intrinsics.checkNotNullParameter(mAContainerConfig, "containerConfig");
        Intrinsics.checkNotNullParameter(resourceProvider, "mResourceProvider");
        Intrinsics.checkNotNullParameter(hawkeyeReporterProvider, "hawkeyeReporterProvider");
        Intrinsics.checkNotNullParameter(managementOptionsAnalytics, "analytics");
        this.hawkeyeHeadless = hawkeyeHeadless;
        this.physicalDeviceUseCase = hawkeyeGetMbpPhysicalDeviceUseCase;
        this.containerConfig = mAContainerConfig;
        this.mResourceProvider = resourceProvider;
        this.hawkeyeReporterProvider = hawkeyeReporterProvider;
        this.analytics = managementOptionsAnalytics;
        MutableLiveData<SettingsModalScreenState> mutableLiveData = new MutableLiveData<>();
        this._screenState = mutableLiveData;
        this.screenState = mutableLiveData;
        this.viewItems = new ArrayList();
    }

    /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel$SettingsModalScreenState;", "", "<init>", "()V", "ScreenContentToDisplay", "SettingsModalError", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel$SettingsModalScreenState$ScreenContentToDisplay;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel$SettingsModalScreenState$SettingsModalError;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static abstract class SettingsModalScreenState {
        public /* synthetic */ SettingsModalScreenState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private SettingsModalScreenState() {
        }

        /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel$SettingsModalScreenState$ScreenContentToDisplay;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel$SettingsModalScreenState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ctaText", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "viewItems", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCtaText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/util/List;", "getViewItems", "()Ljava/util/List;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class ScreenContentToDisplay extends SettingsModalScreenState {
            private final TextWithAccessibility ctaText;
            private final List<MADiffUtilAdapterItem> viewItems;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenContentToDisplay)) {
                    return false;
                }
                ScreenContentToDisplay screenContentToDisplay = (ScreenContentToDisplay) other;
                return Intrinsics.areEqual(this.ctaText, screenContentToDisplay.ctaText) && Intrinsics.areEqual(this.viewItems, screenContentToDisplay.viewItems);
            }

            public int hashCode() {
                return (this.ctaText.hashCode() * 31) + this.viewItems.hashCode();
            }

            public String toString() {
                return "ScreenContentToDisplay(ctaText=" + this.ctaText + ", viewItems=" + this.viewItems + ")";
            }

            public final List<MADiffUtilAdapterItem> getViewItems() {
                return this.viewItems;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentToDisplay(TextWithAccessibility textWithAccessibility, List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "ctaText");
                Intrinsics.checkNotNullParameter(list, "viewItems");
                this.ctaText = textWithAccessibility;
                this.viewItems = list;
            }
        }

        /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel$SettingsModalScreenState$SettingsModalError;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel$SettingsModalScreenState;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/error/HawkeyeErrorTypes;", AnalyticsConstants.WEB_FLOW_ERROR, "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/error/HawkeyeErrorTypes;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/error/HawkeyeErrorTypes;", "getError", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/error/HawkeyeErrorTypes;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class SettingsModalError extends SettingsModalScreenState {
            private final HawkeyeErrorTypes error;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SettingsModalError) && Intrinsics.areEqual(this.error, ((SettingsModalError) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "SettingsModalError(error=" + this.error + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SettingsModalError(HawkeyeErrorTypes hawkeyeErrorTypes) {
                super(null);
                Intrinsics.checkNotNullParameter(hawkeyeErrorTypes, AnalyticsConstants.WEB_FLOW_ERROR);
                this.error = hawkeyeErrorTypes;
            }
        }
    }

    public final LiveData<SettingsModalScreenState> getScreenState() {
        return this.screenState;
    }

    public final void initialization(HawkeyeMediaType.HawkeyeMagicBandPlus hawkeyeMagicBandPlus, HawkeyeHubGuest guest) {
        Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlus, "hawkeyeMagicBandPlus");
        Intrinsics.checkNotNullParameter(guest, "guest");
        this.guest = guest;
        displaySettingsModal(hawkeyeMagicBandPlus);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$displaySettingsModal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$displaySettingsModal$1", f = "HawkeyeSettingsModalViewModel.kt", i = {1, 2, 2}, l = {76, 83, VirtualQueueJobServiceHelper.DEFAULT_DELAY}, m = "invokeSuspend", n = {"$this$onSuccess$iv", "$this$onSuccess$iv", "$this$onSuccess$iv"}, s = {"L$0", "L$0", "L$2"})
    @Instrumented
    @SourceDebugExtension({"SMAP\nHawkeyeSettingsModalViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel$displaySettingsModal$1\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n*L\n1#1,397:1\n62#2:398\n63#2:405\n71#2,2:406\n29#3:399\n29#3,2:400\n30#3:402\n38#3,2:403\n*S KotlinDebug\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel$displaySettingsModal$1\n*L\n76#1:398\n76#1:405\n110#1:406,2\n84#1:399\n90#1:400,2\n84#1:402\n105#1:403,2\n*E\n"})
    static final class C05581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ HawkeyeMediaType.HawkeyeMagicBandPlus $band;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05581(HawkeyeMediaType.HawkeyeMagicBandPlus hawkeyeMagicBandPlus, Continuation<? super C05581> continuation) {
            super(2, continuation);
            this.$band = hawkeyeMagicBandPlus;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HawkeyeSettingsModalViewModel.this.new C05581(this.$band, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:31:0x0201 A[PHI: r0 r1 r2
  0x0201: PHI (r0v18 com.disney.wdpro.hawkeye.headless.result.HawkeyeResult) = 
  (r0v14 com.disney.wdpro.hawkeye.headless.result.HawkeyeResult)
  (r0v24 com.disney.wdpro.hawkeye.headless.result.HawkeyeResult)
  (r0v24 com.disney.wdpro.hawkeye.headless.result.HawkeyeResult)
 binds: [B:24:0x00ee, B:29:0x014c, B:30:0x014e] A[DONT_GENERATE, DONT_INLINE]
  0x0201: PHI (r1v6 com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel) = 
  (r1v3 com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel)
  (r1v8 com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel)
  (r1v8 com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel)
 binds: [B:24:0x00ee, B:29:0x014c, B:30:0x014e] A[DONT_GENERATE, DONT_INLINE]
  0x0201: PHI (r2v8 com.disney.wdpro.ma.support.core.result.Result) = 
  (r2v6 com.disney.wdpro.ma.support.core.result.Result)
  (r2v12 com.disney.wdpro.ma.support.core.result.Result)
  (r2v12 com.disney.wdpro.ma.support.core.result.Result)
 binds: [B:24:0x00ee, B:29:0x014c, B:30:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:33:0x0206  */
        /* JADX WARN: Code duplicated, block: B:36:0x0240  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0145, code lost:
        
            if (r3 == r9) goto L27;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:25:0x00f0, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:33:0x0206, please report this as an issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objInvoke;
            Result result;
            Object objConnect$default;
            Result result2;
            HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel;
            HawkeyeResult hawkeyeResult;
            Object deviceStatus;
            HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HawkeyeGetMbpPhysicalDeviceUseCase hawkeyeGetMbpPhysicalDeviceUseCase = HawkeyeSettingsModalViewModel.this.physicalDeviceUseCase;
                HawkeyeMediaType.HawkeyeMagicBandPlus hawkeyeMagicBandPlus = this.$band;
                this.label = 1;
                objInvoke = hawkeyeGetMbpPhysicalDeviceUseCase.invoke(hawkeyeMagicBandPlus, this);
                if (objInvoke != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objInvoke = obj;
            } else {
                if (i == 2) {
                    HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel3 = (HawkeyeSettingsModalViewModel) this.L$1;
                    Result result3 = (Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    result2 = result3;
                    hawkeyeSettingsModalViewModel = hawkeyeSettingsModalViewModel3;
                    objConnect$default = obj;
                    hawkeyeResult = (HawkeyeResult) objConnect$default;
                    if (hawkeyeResult instanceof HawkeyeResult.Success) {
                        MagicBandPlusHub magicBandPlusHub = (MagicBandPlusHub) ((HawkeyeResult.Success) hawkeyeResult).getData();
                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Setting Hub connection status :: " + magicBandPlusHub.getConnectionStatus() + " vid::" + magicBandPlusHub.getVid() + " Bond State::  " + magicBandPlusHub.getBondState() + " ");
                        hawkeyeSettingsModalViewModel.magicBandPlusHub = magicBandPlusHub;
                        HawkeyeHeadless hawkeyeHeadless = hawkeyeSettingsModalViewModel.getHawkeyeHeadless();
                        this.L$0 = result2;
                        this.L$1 = hawkeyeSettingsModalViewModel;
                        this.L$2 = hawkeyeResult;
                        this.label = 3;
                        deviceStatus = hawkeyeHeadless.getDeviceStatus(magicBandPlusHub, this);
                    } else {
                        result = result2;
                        if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                            Exception exception = ((HawkeyeResult.Failure) hawkeyeResult).getException();
                            String str = HawkeyeSettingsModalViewModel.TAG;
                            exception.printStackTrace();
                            LogInstrumentation.e(str, "Connect Fail:: " + Unit.INSTANCE);
                            hawkeyeSettingsModalViewModel._screenState.setValue(new SettingsModalScreenState.SettingsModalError(new HawkeyeErrorTypes.General(true)));
                        }
                    }
                    hawkeyeSettingsModalViewModel2 = HawkeyeSettingsModalViewModel.this;
                    if (result instanceof Result.Failure) {
                        ((Result.Failure) result).getException();
                        hawkeyeSettingsModalViewModel2._screenState.setValue(new SettingsModalScreenState.SettingsModalError(new HawkeyeErrorTypes.General(true)));
                    }
                    return Unit.INSTANCE;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hawkeyeResult = (HawkeyeResult) this.L$2;
                hawkeyeSettingsModalViewModel = (HawkeyeSettingsModalViewModel) this.L$1;
                result2 = (Result) this.L$0;
                ResultKt.throwOnFailure(obj);
                deviceStatus = obj;
            }
            HawkeyeResult.Success success = (HawkeyeResult) deviceStatus;
            if (success instanceof HawkeyeResult.Success) {
                HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) success.getData();
                hawkeyeSettingsModalViewModel.magicBandPlusDeviceStatus = hawkeyePeripheralDeviceStatus;
                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Device Toggle Status After Connect :: " + hawkeyePeripheralDeviceStatus.getTogglesStatus() + "}");
                hawkeyeSettingsModalViewModel.ledsEnabledLocal = hawkeyePeripheralDeviceStatus.getTogglesStatus().getLedsEnabled();
                hawkeyeSettingsModalViewModel.hapticsEnabledLocal = hawkeyePeripheralDeviceStatus.getTogglesStatus().getHapticsEnabled();
                hawkeyeSettingsModalViewModel.ledBrightnessReducedLocal = hawkeyePeripheralDeviceStatus.getTogglesStatus().getLedBrightnessReduced();
                hawkeyeSettingsModalViewModel.motionEnabledLocal = hawkeyePeripheralDeviceStatus.getTogglesStatus().getGestureAccessibilityEnabled();
                hawkeyeSettingsModalViewModel.experienceEnabledLocal = hawkeyePeripheralDeviceStatus.getTogglesStatus().getInParkExperienceEnabled();
                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "ledsEnabledLocal :: " + hawkeyeSettingsModalViewModel.ledsEnabledLocal + ", hapticsEnabledLocal :: " + hawkeyeSettingsModalViewModel.hapticsEnabledLocal + ", ledBrightnessReducedLocal :: " + hawkeyeSettingsModalViewModel.ledBrightnessReducedLocal + ", motionEnabledLocal :: " + hawkeyeSettingsModalViewModel.motionEnabledLocal + ", experienceEnabledLocal :: " + hawkeyeSettingsModalViewModel.experienceEnabledLocal);
                hawkeyeSettingsModalViewModel.updateViewItems(hawkeyePeripheralDeviceStatus);
            }
            result = result2;
            if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                Exception exception2 = ((HawkeyeResult.Failure) hawkeyeResult).getException();
                String str2 = HawkeyeSettingsModalViewModel.TAG;
                exception2.printStackTrace();
                LogInstrumentation.e(str2, "Connect Fail:: " + Unit.INSTANCE);
                hawkeyeSettingsModalViewModel._screenState.setValue(new SettingsModalScreenState.SettingsModalError(new HawkeyeErrorTypes.General(true)));
            }
            hawkeyeSettingsModalViewModel2 = HawkeyeSettingsModalViewModel.this;
            if (result instanceof Result.Failure) {
                ((Result.Failure) result).getException();
                hawkeyeSettingsModalViewModel2._screenState.setValue(new SettingsModalScreenState.SettingsModalError(new HawkeyeErrorTypes.General(true)));
            }
            return Unit.INSTANCE;
            result = (Result) objInvoke;
            HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
            if (result instanceof Result.Success) {
                HawkeyeMbpPhysicalDevice hawkeyeMbpPhysicalDevice = (HawkeyeMbpPhysicalDevice) ((Result.Success) result).getData();
                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "original Band:: " + hawkeyeMbpPhysicalDevice.getMagicBandPlus());
                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "SDK Band:: " + hawkeyeMbpPhysicalDevice.getPhysicalDevice());
                long millis = TimeUnit.SECONDS.toMillis(75L);
                HawkeyeDevice physicalDevice = hawkeyeMbpPhysicalDevice.getPhysicalDevice();
                if (physicalDevice != null) {
                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Setting Headless:: " + hawkeyeSettingsModalViewModel4.getHawkeyeHeadless().hashCode());
                    HawkeyeHeadless hawkeyeHeadless2 = hawkeyeSettingsModalViewModel4.getHawkeyeHeadless();
                    CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(hawkeyeSettingsModalViewModel4);
                    this.L$0 = result;
                    this.L$1 = hawkeyeSettingsModalViewModel4;
                    this.label = 2;
                    objConnect$default = HawkeyeHeadless.DefaultImpls.connect$default(hawkeyeHeadless2, viewModelScope, physicalDevice, millis, (HawkeyeConnectionRetryStrategyType) null, this, 8, (Object) null);
                    if (objConnect$default != coroutine_suspended) {
                        result2 = result;
                        hawkeyeSettingsModalViewModel = hawkeyeSettingsModalViewModel4;
                        hawkeyeResult = (HawkeyeResult) objConnect$default;
                        if (hawkeyeResult instanceof HawkeyeResult.Success) {
                            MagicBandPlusHub magicBandPlusHub2 = (MagicBandPlusHub) ((HawkeyeResult.Success) hawkeyeResult).getData();
                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Setting Hub connection status :: " + magicBandPlusHub2.getConnectionStatus() + " vid::" + magicBandPlusHub2.getVid() + " Bond State::  " + magicBandPlusHub2.getBondState() + " ");
                            hawkeyeSettingsModalViewModel.magicBandPlusHub = magicBandPlusHub2;
                            HawkeyeHeadless hawkeyeHeadless3 = hawkeyeSettingsModalViewModel.getHawkeyeHeadless();
                            this.L$0 = result2;
                            this.L$1 = hawkeyeSettingsModalViewModel;
                            this.L$2 = hawkeyeResult;
                            this.label = 3;
                            deviceStatus = hawkeyeHeadless3.getDeviceStatus(magicBandPlusHub2, this);
                        } else {
                            result = result2;
                            if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                                Exception exception3 = ((HawkeyeResult.Failure) hawkeyeResult).getException();
                                String str3 = HawkeyeSettingsModalViewModel.TAG;
                                exception3.printStackTrace();
                                LogInstrumentation.e(str3, "Connect Fail:: " + Unit.INSTANCE);
                                hawkeyeSettingsModalViewModel._screenState.setValue(new SettingsModalScreenState.SettingsModalError(new HawkeyeErrorTypes.General(true)));
                            }
                        }
                    }
                    return coroutine_suspended;
                }
            }
            hawkeyeSettingsModalViewModel2 = HawkeyeSettingsModalViewModel.this;
            if (result instanceof Result.Failure) {
                ((Result.Failure) result).getException();
                hawkeyeSettingsModalViewModel2._screenState.setValue(new SettingsModalScreenState.SettingsModalError(new HawkeyeErrorTypes.General(true)));
            }
            return Unit.INSTANCE;
        }
    }

    private final void displaySettingsModal(HawkeyeMediaType.HawkeyeMagicBandPlus band) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C05581(band, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$saveButtonClick$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "hub", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "status", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$saveButtonClick$1", f = "HawkeyeSettingsModalViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4}, l = {120, 128, 137, 146, 155}, m = "invokeSuspend", n = {"hub", "status", "currentStatusLed", "hub", "status", "currentStatusLed", "currentStatusBrightness", "hub", "status", "currentStatusLed", "currentStatusBrightness", "currentStatusHaptic", "hub", "status", "currentStatusLed", "currentStatusBrightness", "currentStatusHaptic", "hub", "currentStatusLed", "currentStatusBrightness", "currentStatusHaptic"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "Z$1", "L$0", "L$1", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "Z$0", "Z$1", "Z$2", "L$0", "Z$0", "Z$1", "Z$2"})
    @Instrumented
    @SourceDebugExtension({"SMAP\nHawkeyeSettingsModalViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel$saveButtonClick$1\n+ 2 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n*L\n1#1,397:1\n38#2,2:398\n29#2,2:400\n38#2,2:402\n29#2,2:404\n38#2,2:406\n29#2,2:408\n38#2,2:410\n29#2,2:412\n38#2,2:414\n29#2,2:416\n*S KotlinDebug\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalViewModel$saveButtonClick$1\n*L\n120#1:398,2\n121#1:400,2\n128#1:402,2\n130#1:404,2\n137#1:406,2\n139#1:408,2\n146#1:410,2\n148#1:412,2\n155#1:414,2\n157#1:416,2\n*E\n"})
    static final class C05621 extends SuspendLambda implements Function3<MagicBandPlusHub, HawkeyePeripheralDeviceStatus, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        boolean Z$0;
        boolean Z$1;
        boolean Z$2;
        int label;

        C05621(Continuation<? super C05621> continuation) {
            super(3, continuation);
        }

        public final Object invoke(MagicBandPlusHub magicBandPlusHub, HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus, Continuation<? super Unit> continuation) {
            C05621 c05621 = HawkeyeSettingsModalViewModel.this.new C05621(continuation);
            c05621.L$0 = magicBandPlusHub;
            c05621.L$1 = hawkeyePeripheralDeviceStatus;
            return c05621.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:34:0x0108  */
        /* JADX WARN: Code duplicated, block: B:37:0x0112  */
        /* JADX WARN: Code duplicated, block: B:40:0x0125  */
        /* JADX WARN: Code duplicated, block: B:42:0x0149  */
        /* JADX WARN: Code duplicated, block: B:45:0x015a  */
        /* JADX WARN: Code duplicated, block: B:48:0x0174  */
        /* JADX WARN: Code duplicated, block: B:51:0x017d  */
        /* JADX WARN: Code duplicated, block: B:54:0x0190  */
        /* JADX WARN: Code duplicated, block: B:56:0x01b4 A[PHI: r1 r5 r6 r8 r14
  0x01b4: PHI (r1v9 boolean) = (r1v7 boolean), (r1v10 boolean) binds: [B:44:0x0158, B:55:0x01b3] A[DONT_GENERATE, DONT_INLINE]
  0x01b4: PHI (r5v6 boolean) = (r5v4 boolean), (r5v8 boolean) binds: [B:44:0x0158, B:55:0x01b3] A[DONT_GENERATE, DONT_INLINE]
  0x01b4: PHI (r6v8 com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus) = 
  (r6v6 com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus)
  (r6v10 com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus)
 binds: [B:44:0x0158, B:55:0x01b3] A[DONT_GENERATE, DONT_INLINE]
  0x01b4: PHI (r8v6 com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub) = 
  (r8v4 com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub)
  (r8v9 com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub)
 binds: [B:44:0x0158, B:55:0x01b3] A[DONT_GENERATE, DONT_INLINE]
  0x01b4: PHI (r14v25 boolean) = (r14v15 boolean), (r14v29 boolean) binds: [B:44:0x0158, B:55:0x01b3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:58:0x01c7  */
        /* JADX WARN: Code duplicated, block: B:61:0x01e0  */
        /* JADX WARN: Code duplicated, block: B:64:0x01e9  */
        /* JADX WARN: Code duplicated, block: B:67:0x01fc  */
        /* JADX WARN: Code duplicated, block: B:69:0x021f A[PHI: r1 r4 r5 r6 r14
  0x021f: PHI (r1v11 boolean) = (r1v9 boolean), (r1v13 boolean) binds: [B:57:0x01c5, B:68:0x021e] A[DONT_GENERATE, DONT_INLINE]
  0x021f: PHI (r4v5 boolean) = (r4v3 boolean), (r4v6 boolean) binds: [B:57:0x01c5, B:68:0x021e] A[DONT_GENERATE, DONT_INLINE]
  0x021f: PHI (r5v9 com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus) = 
  (r5v7 com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus)
  (r5v12 com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus)
 binds: [B:57:0x01c5, B:68:0x021e] A[DONT_GENERATE, DONT_INLINE]
  0x021f: PHI (r6v11 com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub) = 
  (r6v9 com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub)
  (r6v16 com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub)
 binds: [B:57:0x01c5, B:68:0x021e] A[DONT_GENERATE, DONT_INLINE]
  0x021f: PHI (r14v35 boolean) = (r14v25 boolean), (r14v39 boolean) binds: [B:57:0x01c5, B:68:0x021e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:71:0x0230  */
        /* JADX WARN: Code duplicated, block: B:74:0x024a  */
        /* JADX WARN: Code duplicated, block: B:77:0x0254  */
        /* JADX WARN: Code duplicated, block: B:80:0x0267  */
        /* JADX WARN: Code duplicated, block: B:82:0x028d  */
        public final Object invokeSuspend(Object obj) {
            MagicBandPlusHub magicBandPlusHub;
            boolean ledsEnabled;
            HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus;
            boolean ledBrightnessReduced;
            boolean z;
            Object reducedBrightness;
            boolean z2;
            boolean hapticsEnabled;
            Object hapticFeedbackEnabled;
            boolean z3;
            HawkeyeResult.Failure failure;
            HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel;
            boolean z4;
            HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus2;
            MagicBandPlusHub magicBandPlusHub2;
            boolean gestureAccessibilityEnabled;
            Object gestureAccessibility;
            boolean z5;
            HawkeyeResult.Failure failure2;
            HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel2;
            MagicBandPlusHub magicBandPlusHub3;
            boolean inParkExperienceEnabled;
            boolean z6;
            boolean z7;
            Object inParkExperiencesEnabled;
            boolean z8;
            boolean z9;
            boolean z10;
            HawkeyeResult.Failure failure3;
            HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel3;
            HawkeyeResult.Failure failure4;
            HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ledsEnabled = this.Z$0;
                    hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) this.L$1;
                    magicBandPlusHub = (MagicBandPlusHub) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i == 2) {
                        z2 = this.Z$1;
                        z = this.Z$0;
                        hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) this.L$1;
                        magicBandPlusHub = (MagicBandPlusHub) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        failure = (HawkeyeResult) obj;
                        if (failure instanceof HawkeyeResult.Failure) {
                            failure.getException();
                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                        }
                        hawkeyeSettingsModalViewModel = HawkeyeSettingsModalViewModel.this;
                        if (failure instanceof HawkeyeResult.Success) {
                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Brightness reduced Success");
                            hawkeyeSettingsModalViewModel.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub.getVid(), MBPlusSettingType.SETTING_TYPE_BRIGHTNESS.getValue());
                        }
                        ledBrightnessReduced = z2;
                        hapticsEnabled = hawkeyePeripheralDeviceStatus.getTogglesStatus().getHapticsEnabled();
                        if (HawkeyeSettingsModalViewModel.this.hapticsEnabledLocal != hapticsEnabled) {
                            HawkeyeHeadless hawkeyeHeadless = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                            this.L$0 = magicBandPlusHub;
                            this.L$1 = hawkeyePeripheralDeviceStatus;
                            this.Z$0 = z;
                            this.Z$1 = ledBrightnessReduced;
                            this.Z$2 = hapticsEnabled;
                            this.label = 3;
                            hapticFeedbackEnabled = hawkeyeHeadless.setHapticFeedbackEnabled(magicBandPlusHub, hapticsEnabled, this);
                            if (hapticFeedbackEnabled != coroutine_suspended) {
                                z3 = ledBrightnessReduced;
                                obj = hapticFeedbackEnabled;
                                failure2 = (HawkeyeResult) obj;
                                if (failure2 instanceof HawkeyeResult.Failure) {
                                    failure2.getException();
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                }
                                hawkeyeSettingsModalViewModel2 = HawkeyeSettingsModalViewModel.this;
                                if (failure2 instanceof HawkeyeResult.Success) {
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "vibration  Success");
                                    hawkeyeSettingsModalViewModel2.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub.getVid(), MBPlusSettingType.SETTING_TYPE_VIBRATION.getValue());
                                }
                                ledBrightnessReduced = z3;
                                z4 = z;
                                hawkeyePeripheralDeviceStatus2 = hawkeyePeripheralDeviceStatus;
                                magicBandPlusHub2 = magicBandPlusHub;
                                gestureAccessibilityEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getGestureAccessibilityEnabled();
                                if (HawkeyeSettingsModalViewModel.this.motionEnabledLocal == gestureAccessibilityEnabled) {
                                    magicBandPlusHub3 = magicBandPlusHub2;
                                    inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                                    if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                        HawkeyeHeadless hawkeyeHeadless2 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                        this.L$0 = magicBandPlusHub3;
                                        this.L$1 = null;
                                        this.Z$0 = z4;
                                        this.Z$1 = ledBrightnessReduced;
                                        this.Z$2 = hapticsEnabled;
                                        this.label = 5;
                                        inParkExperiencesEnabled = hawkeyeHeadless2.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                        if (inParkExperiencesEnabled != coroutine_suspended) {
                                            z8 = hapticsEnabled;
                                            z9 = ledBrightnessReduced;
                                            obj = inParkExperiencesEnabled;
                                            z10 = z4;
                                        }
                                    } else {
                                        z6 = ledBrightnessReduced;
                                        z7 = hapticsEnabled;
                                    }
                                    HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                                    HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                                    return Unit.INSTANCE;
                                }
                                HawkeyeHeadless hawkeyeHeadless3 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                this.L$0 = magicBandPlusHub2;
                                this.L$1 = hawkeyePeripheralDeviceStatus2;
                                this.Z$0 = z4;
                                this.Z$1 = ledBrightnessReduced;
                                this.Z$2 = hapticsEnabled;
                                this.label = 4;
                                gestureAccessibility = hawkeyeHeadless3.setGestureAccessibility(magicBandPlusHub2, gestureAccessibilityEnabled, this);
                                if (gestureAccessibility != coroutine_suspended) {
                                    z5 = ledBrightnessReduced;
                                    obj = gestureAccessibility;
                                    failure3 = (HawkeyeResult) obj;
                                    if (failure3 instanceof HawkeyeResult.Failure) {
                                        failure3.getException();
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                    }
                                    hawkeyeSettingsModalViewModel3 = HawkeyeSettingsModalViewModel.this;
                                    if (failure3 instanceof HawkeyeResult.Success) {
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Motion Success");
                                        hawkeyeSettingsModalViewModel3.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub2.getVid(), MBPlusSettingType.SETTING_TYPE_GESTURE.getValue());
                                    }
                                    ledBrightnessReduced = z5;
                                    magicBandPlusHub3 = magicBandPlusHub2;
                                    inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                                    if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                        HawkeyeHeadless hawkeyeHeadless4 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                        this.L$0 = magicBandPlusHub3;
                                        this.L$1 = null;
                                        this.Z$0 = z4;
                                        this.Z$1 = ledBrightnessReduced;
                                        this.Z$2 = hapticsEnabled;
                                        this.label = 5;
                                        inParkExperiencesEnabled = hawkeyeHeadless4.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                        if (inParkExperiencesEnabled != coroutine_suspended) {
                                            z8 = hapticsEnabled;
                                            z9 = ledBrightnessReduced;
                                            obj = inParkExperiencesEnabled;
                                            z10 = z4;
                                        }
                                    } else {
                                        z6 = ledBrightnessReduced;
                                        z7 = hapticsEnabled;
                                    }
                                    HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                                    HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                                    return Unit.INSTANCE;
                                }
                            }
                        } else {
                            z4 = z;
                            hawkeyePeripheralDeviceStatus2 = hawkeyePeripheralDeviceStatus;
                            magicBandPlusHub2 = magicBandPlusHub;
                            gestureAccessibilityEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getGestureAccessibilityEnabled();
                            if (HawkeyeSettingsModalViewModel.this.motionEnabledLocal == gestureAccessibilityEnabled) {
                                magicBandPlusHub3 = magicBandPlusHub2;
                                inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                                if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                    HawkeyeHeadless hawkeyeHeadless5 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                    this.L$0 = magicBandPlusHub3;
                                    this.L$1 = null;
                                    this.Z$0 = z4;
                                    this.Z$1 = ledBrightnessReduced;
                                    this.Z$2 = hapticsEnabled;
                                    this.label = 5;
                                    inParkExperiencesEnabled = hawkeyeHeadless5.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                    if (inParkExperiencesEnabled != coroutine_suspended) {
                                        z8 = hapticsEnabled;
                                        z9 = ledBrightnessReduced;
                                        obj = inParkExperiencesEnabled;
                                        z10 = z4;
                                    }
                                } else {
                                    z6 = ledBrightnessReduced;
                                    z7 = hapticsEnabled;
                                }
                                HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                                HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                                return Unit.INSTANCE;
                            }
                            HawkeyeHeadless hawkeyeHeadless6 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                            this.L$0 = magicBandPlusHub2;
                            this.L$1 = hawkeyePeripheralDeviceStatus2;
                            this.Z$0 = z4;
                            this.Z$1 = ledBrightnessReduced;
                            this.Z$2 = hapticsEnabled;
                            this.label = 4;
                            gestureAccessibility = hawkeyeHeadless6.setGestureAccessibility(magicBandPlusHub2, gestureAccessibilityEnabled, this);
                            if (gestureAccessibility != coroutine_suspended) {
                                z5 = ledBrightnessReduced;
                                obj = gestureAccessibility;
                                failure3 = (HawkeyeResult) obj;
                                if (failure3 instanceof HawkeyeResult.Failure) {
                                    failure3.getException();
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                }
                                hawkeyeSettingsModalViewModel3 = HawkeyeSettingsModalViewModel.this;
                                if (failure3 instanceof HawkeyeResult.Success) {
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Motion Success");
                                    hawkeyeSettingsModalViewModel3.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub2.getVid(), MBPlusSettingType.SETTING_TYPE_GESTURE.getValue());
                                }
                                ledBrightnessReduced = z5;
                                magicBandPlusHub3 = magicBandPlusHub2;
                                inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                                if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                    HawkeyeHeadless hawkeyeHeadless7 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                    this.L$0 = magicBandPlusHub3;
                                    this.L$1 = null;
                                    this.Z$0 = z4;
                                    this.Z$1 = ledBrightnessReduced;
                                    this.Z$2 = hapticsEnabled;
                                    this.label = 5;
                                    inParkExperiencesEnabled = hawkeyeHeadless7.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                    if (inParkExperiencesEnabled != coroutine_suspended) {
                                        z8 = hapticsEnabled;
                                        z9 = ledBrightnessReduced;
                                        obj = inParkExperiencesEnabled;
                                        z10 = z4;
                                    }
                                } else {
                                    z6 = ledBrightnessReduced;
                                    z7 = hapticsEnabled;
                                }
                                HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                                HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                                return Unit.INSTANCE;
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i == 3) {
                        hapticsEnabled = this.Z$2;
                        z3 = this.Z$1;
                        z = this.Z$0;
                        hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) this.L$1;
                        magicBandPlusHub = (MagicBandPlusHub) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        failure2 = (HawkeyeResult) obj;
                        if (failure2 instanceof HawkeyeResult.Failure) {
                            failure2.getException();
                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                        }
                        hawkeyeSettingsModalViewModel2 = HawkeyeSettingsModalViewModel.this;
                        if (failure2 instanceof HawkeyeResult.Success) {
                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "vibration  Success");
                            hawkeyeSettingsModalViewModel2.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub.getVid(), MBPlusSettingType.SETTING_TYPE_VIBRATION.getValue());
                        }
                        ledBrightnessReduced = z3;
                        z4 = z;
                        hawkeyePeripheralDeviceStatus2 = hawkeyePeripheralDeviceStatus;
                        magicBandPlusHub2 = magicBandPlusHub;
                        gestureAccessibilityEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getGestureAccessibilityEnabled();
                        if (HawkeyeSettingsModalViewModel.this.motionEnabledLocal == gestureAccessibilityEnabled) {
                            magicBandPlusHub3 = magicBandPlusHub2;
                            inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                            if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                HawkeyeHeadless hawkeyeHeadless8 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                this.L$0 = magicBandPlusHub3;
                                this.L$1 = null;
                                this.Z$0 = z4;
                                this.Z$1 = ledBrightnessReduced;
                                this.Z$2 = hapticsEnabled;
                                this.label = 5;
                                inParkExperiencesEnabled = hawkeyeHeadless8.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                if (inParkExperiencesEnabled != coroutine_suspended) {
                                    z8 = hapticsEnabled;
                                    z9 = ledBrightnessReduced;
                                    obj = inParkExperiencesEnabled;
                                    z10 = z4;
                                }
                            } else {
                                z6 = ledBrightnessReduced;
                                z7 = hapticsEnabled;
                            }
                            HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                            HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                            return Unit.INSTANCE;
                        }
                        HawkeyeHeadless hawkeyeHeadless9 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                        this.L$0 = magicBandPlusHub2;
                        this.L$1 = hawkeyePeripheralDeviceStatus2;
                        this.Z$0 = z4;
                        this.Z$1 = ledBrightnessReduced;
                        this.Z$2 = hapticsEnabled;
                        this.label = 4;
                        gestureAccessibility = hawkeyeHeadless9.setGestureAccessibility(magicBandPlusHub2, gestureAccessibilityEnabled, this);
                        if (gestureAccessibility != coroutine_suspended) {
                            z5 = ledBrightnessReduced;
                            obj = gestureAccessibility;
                            failure3 = (HawkeyeResult) obj;
                            if (failure3 instanceof HawkeyeResult.Failure) {
                                failure3.getException();
                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                            }
                            hawkeyeSettingsModalViewModel3 = HawkeyeSettingsModalViewModel.this;
                            if (failure3 instanceof HawkeyeResult.Success) {
                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Motion Success");
                                hawkeyeSettingsModalViewModel3.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub2.getVid(), MBPlusSettingType.SETTING_TYPE_GESTURE.getValue());
                            }
                            ledBrightnessReduced = z5;
                            magicBandPlusHub3 = magicBandPlusHub2;
                            inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                            if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                HawkeyeHeadless hawkeyeHeadless10 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                this.L$0 = magicBandPlusHub3;
                                this.L$1 = null;
                                this.Z$0 = z4;
                                this.Z$1 = ledBrightnessReduced;
                                this.Z$2 = hapticsEnabled;
                                this.label = 5;
                                inParkExperiencesEnabled = hawkeyeHeadless10.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                if (inParkExperiencesEnabled != coroutine_suspended) {
                                    z8 = hapticsEnabled;
                                    z9 = ledBrightnessReduced;
                                    obj = inParkExperiencesEnabled;
                                    z10 = z4;
                                }
                            } else {
                                z6 = ledBrightnessReduced;
                                z7 = hapticsEnabled;
                            }
                            HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                            HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    }
                    if (i == 4) {
                        hapticsEnabled = this.Z$2;
                        z5 = this.Z$1;
                        z4 = this.Z$0;
                        hawkeyePeripheralDeviceStatus2 = (HawkeyePeripheralDeviceStatus) this.L$1;
                        magicBandPlusHub2 = (MagicBandPlusHub) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        failure3 = (HawkeyeResult) obj;
                        if (failure3 instanceof HawkeyeResult.Failure) {
                            failure3.getException();
                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                        }
                        hawkeyeSettingsModalViewModel3 = HawkeyeSettingsModalViewModel.this;
                        if (failure3 instanceof HawkeyeResult.Success) {
                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Motion Success");
                            hawkeyeSettingsModalViewModel3.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub2.getVid(), MBPlusSettingType.SETTING_TYPE_GESTURE.getValue());
                        }
                        ledBrightnessReduced = z5;
                        magicBandPlusHub3 = magicBandPlusHub2;
                        inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                        if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                            HawkeyeHeadless hawkeyeHeadless11 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                            this.L$0 = magicBandPlusHub3;
                            this.L$1 = null;
                            this.Z$0 = z4;
                            this.Z$1 = ledBrightnessReduced;
                            this.Z$2 = hapticsEnabled;
                            this.label = 5;
                            inParkExperiencesEnabled = hawkeyeHeadless11.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                            if (inParkExperiencesEnabled != coroutine_suspended) {
                                z8 = hapticsEnabled;
                                z9 = ledBrightnessReduced;
                                obj = inParkExperiencesEnabled;
                                z10 = z4;
                            }
                            return coroutine_suspended;
                        }
                        z6 = ledBrightnessReduced;
                        z7 = hapticsEnabled;
                        HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                        HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                        return Unit.INSTANCE;
                    }
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z8 = this.Z$2;
                    z9 = this.Z$1;
                    z10 = this.Z$0;
                    magicBandPlusHub3 = (MagicBandPlusHub) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                failure4 = (HawkeyeResult) obj;
                if (failure4 instanceof HawkeyeResult.Failure) {
                    failure4.getException();
                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                }
                hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                if (failure4 instanceof HawkeyeResult.Success) {
                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                    hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                }
                z7 = z8;
                z6 = z9;
                z4 = z10;
                HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            magicBandPlusHub = (MagicBandPlusHub) this.L$0;
            HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus3 = (HawkeyePeripheralDeviceStatus) this.L$1;
            ledsEnabled = hawkeyePeripheralDeviceStatus3.getTogglesStatus().getLedsEnabled();
            if (HawkeyeSettingsModalViewModel.this.ledsEnabledLocal != ledsEnabled) {
                HawkeyeHeadless hawkeyeHeadless12 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                this.L$0 = magicBandPlusHub;
                this.L$1 = hawkeyePeripheralDeviceStatus3;
                this.Z$0 = ledsEnabled;
                this.label = 1;
                Object objEnableLeds = hawkeyeHeadless12.enableLeds(magicBandPlusHub, ledsEnabled, this);
                if (objEnableLeds != coroutine_suspended) {
                    hawkeyePeripheralDeviceStatus = hawkeyePeripheralDeviceStatus3;
                    obj = objEnableLeds;
                }
            } else {
                hawkeyePeripheralDeviceStatus = hawkeyePeripheralDeviceStatus3;
                ledBrightnessReduced = hawkeyePeripheralDeviceStatus.getTogglesStatus().getLedBrightnessReduced();
                if (HawkeyeSettingsModalViewModel.this.ledBrightnessReducedLocal != ledBrightnessReduced) {
                    HawkeyeHeadless hawkeyeHeadless13 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                    this.L$0 = magicBandPlusHub;
                    this.L$1 = hawkeyePeripheralDeviceStatus;
                    this.Z$0 = ledsEnabled;
                    this.Z$1 = ledBrightnessReduced;
                    this.label = 2;
                    reducedBrightness = hawkeyeHeadless13.setReducedBrightness(magicBandPlusHub, ledBrightnessReduced, this);
                    if (reducedBrightness != coroutine_suspended) {
                        boolean z11 = ledsEnabled;
                        z2 = ledBrightnessReduced;
                        obj = reducedBrightness;
                        z = z11;
                        failure = (HawkeyeResult) obj;
                        if (failure instanceof HawkeyeResult.Failure) {
                            failure.getException();
                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                        }
                        hawkeyeSettingsModalViewModel = HawkeyeSettingsModalViewModel.this;
                        if (failure instanceof HawkeyeResult.Success) {
                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Brightness reduced Success");
                            hawkeyeSettingsModalViewModel.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub.getVid(), MBPlusSettingType.SETTING_TYPE_BRIGHTNESS.getValue());
                        }
                        ledBrightnessReduced = z2;
                        hapticsEnabled = hawkeyePeripheralDeviceStatus.getTogglesStatus().getHapticsEnabled();
                        if (HawkeyeSettingsModalViewModel.this.hapticsEnabledLocal != hapticsEnabled) {
                            HawkeyeHeadless hawkeyeHeadless14 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                            this.L$0 = magicBandPlusHub;
                            this.L$1 = hawkeyePeripheralDeviceStatus;
                            this.Z$0 = z;
                            this.Z$1 = ledBrightnessReduced;
                            this.Z$2 = hapticsEnabled;
                            this.label = 3;
                            hapticFeedbackEnabled = hawkeyeHeadless14.setHapticFeedbackEnabled(magicBandPlusHub, hapticsEnabled, this);
                            if (hapticFeedbackEnabled != coroutine_suspended) {
                                z3 = ledBrightnessReduced;
                                obj = hapticFeedbackEnabled;
                                failure2 = (HawkeyeResult) obj;
                                if (failure2 instanceof HawkeyeResult.Failure) {
                                    failure2.getException();
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                }
                                hawkeyeSettingsModalViewModel2 = HawkeyeSettingsModalViewModel.this;
                                if (failure2 instanceof HawkeyeResult.Success) {
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "vibration  Success");
                                    hawkeyeSettingsModalViewModel2.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub.getVid(), MBPlusSettingType.SETTING_TYPE_VIBRATION.getValue());
                                }
                                ledBrightnessReduced = z3;
                                z4 = z;
                                hawkeyePeripheralDeviceStatus2 = hawkeyePeripheralDeviceStatus;
                                magicBandPlusHub2 = magicBandPlusHub;
                                gestureAccessibilityEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getGestureAccessibilityEnabled();
                                if (HawkeyeSettingsModalViewModel.this.motionEnabledLocal == gestureAccessibilityEnabled) {
                                    magicBandPlusHub3 = magicBandPlusHub2;
                                    inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                                    if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                        HawkeyeHeadless hawkeyeHeadless15 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                        this.L$0 = magicBandPlusHub3;
                                        this.L$1 = null;
                                        this.Z$0 = z4;
                                        this.Z$1 = ledBrightnessReduced;
                                        this.Z$2 = hapticsEnabled;
                                        this.label = 5;
                                        inParkExperiencesEnabled = hawkeyeHeadless15.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                        if (inParkExperiencesEnabled != coroutine_suspended) {
                                            z8 = hapticsEnabled;
                                            z9 = ledBrightnessReduced;
                                            obj = inParkExperiencesEnabled;
                                            z10 = z4;
                                            failure4 = (HawkeyeResult) obj;
                                            if (failure4 instanceof HawkeyeResult.Failure) {
                                                failure4.getException();
                                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                            }
                                            hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                            if (failure4 instanceof HawkeyeResult.Success) {
                                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                                hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                            }
                                            z7 = z8;
                                            z6 = z9;
                                            z4 = z10;
                                        }
                                    } else {
                                        z6 = ledBrightnessReduced;
                                        z7 = hapticsEnabled;
                                    }
                                    HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                                    HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                                    return Unit.INSTANCE;
                                }
                                HawkeyeHeadless hawkeyeHeadless16 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                this.L$0 = magicBandPlusHub2;
                                this.L$1 = hawkeyePeripheralDeviceStatus2;
                                this.Z$0 = z4;
                                this.Z$1 = ledBrightnessReduced;
                                this.Z$2 = hapticsEnabled;
                                this.label = 4;
                                gestureAccessibility = hawkeyeHeadless16.setGestureAccessibility(magicBandPlusHub2, gestureAccessibilityEnabled, this);
                                if (gestureAccessibility != coroutine_suspended) {
                                    z5 = ledBrightnessReduced;
                                    obj = gestureAccessibility;
                                    failure3 = (HawkeyeResult) obj;
                                    if (failure3 instanceof HawkeyeResult.Failure) {
                                        failure3.getException();
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                    }
                                    hawkeyeSettingsModalViewModel3 = HawkeyeSettingsModalViewModel.this;
                                    if (failure3 instanceof HawkeyeResult.Success) {
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Motion Success");
                                        hawkeyeSettingsModalViewModel3.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub2.getVid(), MBPlusSettingType.SETTING_TYPE_GESTURE.getValue());
                                    }
                                    ledBrightnessReduced = z5;
                                    magicBandPlusHub3 = magicBandPlusHub2;
                                    inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                                    if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                        HawkeyeHeadless hawkeyeHeadless17 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                        this.L$0 = magicBandPlusHub3;
                                        this.L$1 = null;
                                        this.Z$0 = z4;
                                        this.Z$1 = ledBrightnessReduced;
                                        this.Z$2 = hapticsEnabled;
                                        this.label = 5;
                                        inParkExperiencesEnabled = hawkeyeHeadless17.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                        if (inParkExperiencesEnabled != coroutine_suspended) {
                                            z8 = hapticsEnabled;
                                            z9 = ledBrightnessReduced;
                                            obj = inParkExperiencesEnabled;
                                            z10 = z4;
                                            failure4 = (HawkeyeResult) obj;
                                            if (failure4 instanceof HawkeyeResult.Failure) {
                                                failure4.getException();
                                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                            }
                                            hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                            if (failure4 instanceof HawkeyeResult.Success) {
                                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                                hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                            }
                                            z7 = z8;
                                            z6 = z9;
                                            z4 = z10;
                                        }
                                    } else {
                                        z6 = ledBrightnessReduced;
                                        z7 = hapticsEnabled;
                                    }
                                    HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                                    HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                                    return Unit.INSTANCE;
                                }
                            }
                        } else {
                            z4 = z;
                            hawkeyePeripheralDeviceStatus2 = hawkeyePeripheralDeviceStatus;
                            magicBandPlusHub2 = magicBandPlusHub;
                            gestureAccessibilityEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getGestureAccessibilityEnabled();
                            if (HawkeyeSettingsModalViewModel.this.motionEnabledLocal == gestureAccessibilityEnabled) {
                                magicBandPlusHub3 = magicBandPlusHub2;
                                inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                                if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                    HawkeyeHeadless hawkeyeHeadless18 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                    this.L$0 = magicBandPlusHub3;
                                    this.L$1 = null;
                                    this.Z$0 = z4;
                                    this.Z$1 = ledBrightnessReduced;
                                    this.Z$2 = hapticsEnabled;
                                    this.label = 5;
                                    inParkExperiencesEnabled = hawkeyeHeadless18.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                    if (inParkExperiencesEnabled != coroutine_suspended) {
                                        z8 = hapticsEnabled;
                                        z9 = ledBrightnessReduced;
                                        obj = inParkExperiencesEnabled;
                                        z10 = z4;
                                        failure4 = (HawkeyeResult) obj;
                                        if (failure4 instanceof HawkeyeResult.Failure) {
                                            failure4.getException();
                                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                        }
                                        hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                        if (failure4 instanceof HawkeyeResult.Success) {
                                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                            hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                        }
                                        z7 = z8;
                                        z6 = z9;
                                        z4 = z10;
                                    }
                                } else {
                                    z6 = ledBrightnessReduced;
                                    z7 = hapticsEnabled;
                                }
                                HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                                HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                                return Unit.INSTANCE;
                            }
                            HawkeyeHeadless hawkeyeHeadless19 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                            this.L$0 = magicBandPlusHub2;
                            this.L$1 = hawkeyePeripheralDeviceStatus2;
                            this.Z$0 = z4;
                            this.Z$1 = ledBrightnessReduced;
                            this.Z$2 = hapticsEnabled;
                            this.label = 4;
                            gestureAccessibility = hawkeyeHeadless19.setGestureAccessibility(magicBandPlusHub2, gestureAccessibilityEnabled, this);
                            if (gestureAccessibility != coroutine_suspended) {
                                z5 = ledBrightnessReduced;
                                obj = gestureAccessibility;
                                failure3 = (HawkeyeResult) obj;
                                if (failure3 instanceof HawkeyeResult.Failure) {
                                    failure3.getException();
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                }
                                hawkeyeSettingsModalViewModel3 = HawkeyeSettingsModalViewModel.this;
                                if (failure3 instanceof HawkeyeResult.Success) {
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Motion Success");
                                    hawkeyeSettingsModalViewModel3.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub2.getVid(), MBPlusSettingType.SETTING_TYPE_GESTURE.getValue());
                                }
                                ledBrightnessReduced = z5;
                                magicBandPlusHub3 = magicBandPlusHub2;
                                inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                                if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                    HawkeyeHeadless hawkeyeHeadless110 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                    this.L$0 = magicBandPlusHub3;
                                    this.L$1 = null;
                                    this.Z$0 = z4;
                                    this.Z$1 = ledBrightnessReduced;
                                    this.Z$2 = hapticsEnabled;
                                    this.label = 5;
                                    inParkExperiencesEnabled = hawkeyeHeadless110.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                    if (inParkExperiencesEnabled != coroutine_suspended) {
                                        z8 = hapticsEnabled;
                                        z9 = ledBrightnessReduced;
                                        obj = inParkExperiencesEnabled;
                                        z10 = z4;
                                        failure4 = (HawkeyeResult) obj;
                                        if (failure4 instanceof HawkeyeResult.Failure) {
                                            failure4.getException();
                                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                        }
                                        hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                        if (failure4 instanceof HawkeyeResult.Success) {
                                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                            hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                        }
                                        z7 = z8;
                                        z6 = z9;
                                        z4 = z10;
                                    }
                                } else {
                                    z6 = ledBrightnessReduced;
                                    z7 = hapticsEnabled;
                                }
                                HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                                HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                                return Unit.INSTANCE;
                            }
                        }
                    }
                } else {
                    z = ledsEnabled;
                    hapticsEnabled = hawkeyePeripheralDeviceStatus.getTogglesStatus().getHapticsEnabled();
                    if (HawkeyeSettingsModalViewModel.this.hapticsEnabledLocal != hapticsEnabled) {
                        HawkeyeHeadless hawkeyeHeadless111 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                        this.L$0 = magicBandPlusHub;
                        this.L$1 = hawkeyePeripheralDeviceStatus;
                        this.Z$0 = z;
                        this.Z$1 = ledBrightnessReduced;
                        this.Z$2 = hapticsEnabled;
                        this.label = 3;
                        hapticFeedbackEnabled = hawkeyeHeadless111.setHapticFeedbackEnabled(magicBandPlusHub, hapticsEnabled, this);
                        if (hapticFeedbackEnabled != coroutine_suspended) {
                            z3 = ledBrightnessReduced;
                            obj = hapticFeedbackEnabled;
                            failure2 = (HawkeyeResult) obj;
                            if (failure2 instanceof HawkeyeResult.Failure) {
                                failure2.getException();
                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                            }
                            hawkeyeSettingsModalViewModel2 = HawkeyeSettingsModalViewModel.this;
                            if (failure2 instanceof HawkeyeResult.Success) {
                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "vibration  Success");
                                hawkeyeSettingsModalViewModel2.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub.getVid(), MBPlusSettingType.SETTING_TYPE_VIBRATION.getValue());
                            }
                            ledBrightnessReduced = z3;
                            z4 = z;
                            hawkeyePeripheralDeviceStatus2 = hawkeyePeripheralDeviceStatus;
                            magicBandPlusHub2 = magicBandPlusHub;
                            gestureAccessibilityEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getGestureAccessibilityEnabled();
                            if (HawkeyeSettingsModalViewModel.this.motionEnabledLocal == gestureAccessibilityEnabled) {
                                magicBandPlusHub3 = magicBandPlusHub2;
                                inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                                if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                    HawkeyeHeadless hawkeyeHeadless112 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                    this.L$0 = magicBandPlusHub3;
                                    this.L$1 = null;
                                    this.Z$0 = z4;
                                    this.Z$1 = ledBrightnessReduced;
                                    this.Z$2 = hapticsEnabled;
                                    this.label = 5;
                                    inParkExperiencesEnabled = hawkeyeHeadless112.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                    if (inParkExperiencesEnabled != coroutine_suspended) {
                                        z8 = hapticsEnabled;
                                        z9 = ledBrightnessReduced;
                                        obj = inParkExperiencesEnabled;
                                        z10 = z4;
                                        failure4 = (HawkeyeResult) obj;
                                        if (failure4 instanceof HawkeyeResult.Failure) {
                                            failure4.getException();
                                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                        }
                                        hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                        if (failure4 instanceof HawkeyeResult.Success) {
                                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                            hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                        }
                                        z7 = z8;
                                        z6 = z9;
                                        z4 = z10;
                                    }
                                } else {
                                    z6 = ledBrightnessReduced;
                                    z7 = hapticsEnabled;
                                }
                                HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                                HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                                return Unit.INSTANCE;
                            }
                            HawkeyeHeadless hawkeyeHeadless113 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                            this.L$0 = magicBandPlusHub2;
                            this.L$1 = hawkeyePeripheralDeviceStatus2;
                            this.Z$0 = z4;
                            this.Z$1 = ledBrightnessReduced;
                            this.Z$2 = hapticsEnabled;
                            this.label = 4;
                            gestureAccessibility = hawkeyeHeadless113.setGestureAccessibility(magicBandPlusHub2, gestureAccessibilityEnabled, this);
                            if (gestureAccessibility != coroutine_suspended) {
                                z5 = ledBrightnessReduced;
                                obj = gestureAccessibility;
                                failure3 = (HawkeyeResult) obj;
                                if (failure3 instanceof HawkeyeResult.Failure) {
                                    failure3.getException();
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                }
                                hawkeyeSettingsModalViewModel3 = HawkeyeSettingsModalViewModel.this;
                                if (failure3 instanceof HawkeyeResult.Success) {
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Motion Success");
                                    hawkeyeSettingsModalViewModel3.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub2.getVid(), MBPlusSettingType.SETTING_TYPE_GESTURE.getValue());
                                }
                                ledBrightnessReduced = z5;
                                magicBandPlusHub3 = magicBandPlusHub2;
                                inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                                if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                    HawkeyeHeadless hawkeyeHeadless114 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                    this.L$0 = magicBandPlusHub3;
                                    this.L$1 = null;
                                    this.Z$0 = z4;
                                    this.Z$1 = ledBrightnessReduced;
                                    this.Z$2 = hapticsEnabled;
                                    this.label = 5;
                                    inParkExperiencesEnabled = hawkeyeHeadless114.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                    if (inParkExperiencesEnabled != coroutine_suspended) {
                                        z8 = hapticsEnabled;
                                        z9 = ledBrightnessReduced;
                                        obj = inParkExperiencesEnabled;
                                        z10 = z4;
                                        failure4 = (HawkeyeResult) obj;
                                        if (failure4 instanceof HawkeyeResult.Failure) {
                                            failure4.getException();
                                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                        }
                                        hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                        if (failure4 instanceof HawkeyeResult.Success) {
                                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                            hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                        }
                                        z7 = z8;
                                        z6 = z9;
                                        z4 = z10;
                                    }
                                } else {
                                    z6 = ledBrightnessReduced;
                                    z7 = hapticsEnabled;
                                }
                                HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                                HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                                return Unit.INSTANCE;
                            }
                        }
                    } else {
                        z4 = z;
                        hawkeyePeripheralDeviceStatus2 = hawkeyePeripheralDeviceStatus;
                        magicBandPlusHub2 = magicBandPlusHub;
                        gestureAccessibilityEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getGestureAccessibilityEnabled();
                        if (HawkeyeSettingsModalViewModel.this.motionEnabledLocal == gestureAccessibilityEnabled) {
                            magicBandPlusHub3 = magicBandPlusHub2;
                            inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                            if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                HawkeyeHeadless hawkeyeHeadless115 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                this.L$0 = magicBandPlusHub3;
                                this.L$1 = null;
                                this.Z$0 = z4;
                                this.Z$1 = ledBrightnessReduced;
                                this.Z$2 = hapticsEnabled;
                                this.label = 5;
                                inParkExperiencesEnabled = hawkeyeHeadless115.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                if (inParkExperiencesEnabled != coroutine_suspended) {
                                    z8 = hapticsEnabled;
                                    z9 = ledBrightnessReduced;
                                    obj = inParkExperiencesEnabled;
                                    z10 = z4;
                                    failure4 = (HawkeyeResult) obj;
                                    if (failure4 instanceof HawkeyeResult.Failure) {
                                        failure4.getException();
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                    }
                                    hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                    if (failure4 instanceof HawkeyeResult.Success) {
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                        hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                    }
                                    z7 = z8;
                                    z6 = z9;
                                    z4 = z10;
                                }
                            } else {
                                z6 = ledBrightnessReduced;
                                z7 = hapticsEnabled;
                            }
                            HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                            HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                            return Unit.INSTANCE;
                        }
                        HawkeyeHeadless hawkeyeHeadless116 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                        this.L$0 = magicBandPlusHub2;
                        this.L$1 = hawkeyePeripheralDeviceStatus2;
                        this.Z$0 = z4;
                        this.Z$1 = ledBrightnessReduced;
                        this.Z$2 = hapticsEnabled;
                        this.label = 4;
                        gestureAccessibility = hawkeyeHeadless116.setGestureAccessibility(magicBandPlusHub2, gestureAccessibilityEnabled, this);
                        if (gestureAccessibility != coroutine_suspended) {
                            z5 = ledBrightnessReduced;
                            obj = gestureAccessibility;
                            failure3 = (HawkeyeResult) obj;
                            if (failure3 instanceof HawkeyeResult.Failure) {
                                failure3.getException();
                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                            }
                            hawkeyeSettingsModalViewModel3 = HawkeyeSettingsModalViewModel.this;
                            if (failure3 instanceof HawkeyeResult.Success) {
                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Motion Success");
                                hawkeyeSettingsModalViewModel3.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub2.getVid(), MBPlusSettingType.SETTING_TYPE_GESTURE.getValue());
                            }
                            ledBrightnessReduced = z5;
                            magicBandPlusHub3 = magicBandPlusHub2;
                            inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                            if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                HawkeyeHeadless hawkeyeHeadless117 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                this.L$0 = magicBandPlusHub3;
                                this.L$1 = null;
                                this.Z$0 = z4;
                                this.Z$1 = ledBrightnessReduced;
                                this.Z$2 = hapticsEnabled;
                                this.label = 5;
                                inParkExperiencesEnabled = hawkeyeHeadless117.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                if (inParkExperiencesEnabled != coroutine_suspended) {
                                    z8 = hapticsEnabled;
                                    z9 = ledBrightnessReduced;
                                    obj = inParkExperiencesEnabled;
                                    z10 = z4;
                                    failure4 = (HawkeyeResult) obj;
                                    if (failure4 instanceof HawkeyeResult.Failure) {
                                        failure4.getException();
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                    }
                                    hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                    if (failure4 instanceof HawkeyeResult.Success) {
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                        hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                    }
                                    z7 = z8;
                                    z6 = z9;
                                    z4 = z10;
                                }
                            } else {
                                z6 = ledBrightnessReduced;
                                z7 = hapticsEnabled;
                            }
                            HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                            HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                            return Unit.INSTANCE;
                        }
                    }
                }
            }
            return coroutine_suspended;
            HawkeyeResult.Failure failure5 = (HawkeyeResult) obj;
            if (failure5 instanceof HawkeyeResult.Failure) {
                failure5.getException();
            }
            HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel5 = HawkeyeSettingsModalViewModel.this;
            if (failure5 instanceof HawkeyeResult.Success) {
                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "LED Enable Success");
                hawkeyeSettingsModalViewModel5.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub.getVid(), MBPlusSettingType.SETTING_TYPE_LED.getValue());
            }
            ledBrightnessReduced = hawkeyePeripheralDeviceStatus.getTogglesStatus().getLedBrightnessReduced();
            if (HawkeyeSettingsModalViewModel.this.ledBrightnessReducedLocal != ledBrightnessReduced) {
                HawkeyeHeadless hawkeyeHeadless118 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                this.L$0 = magicBandPlusHub;
                this.L$1 = hawkeyePeripheralDeviceStatus;
                this.Z$0 = ledsEnabled;
                this.Z$1 = ledBrightnessReduced;
                this.label = 2;
                reducedBrightness = hawkeyeHeadless118.setReducedBrightness(magicBandPlusHub, ledBrightnessReduced, this);
                if (reducedBrightness != coroutine_suspended) {
                    boolean z12 = ledsEnabled;
                    z2 = ledBrightnessReduced;
                    obj = reducedBrightness;
                    z = z12;
                    failure = (HawkeyeResult) obj;
                    if (failure instanceof HawkeyeResult.Failure) {
                        failure.getException();
                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                    }
                    hawkeyeSettingsModalViewModel = HawkeyeSettingsModalViewModel.this;
                    if (failure instanceof HawkeyeResult.Success) {
                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Brightness reduced Success");
                        hawkeyeSettingsModalViewModel.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub.getVid(), MBPlusSettingType.SETTING_TYPE_BRIGHTNESS.getValue());
                    }
                    ledBrightnessReduced = z2;
                    hapticsEnabled = hawkeyePeripheralDeviceStatus.getTogglesStatus().getHapticsEnabled();
                    if (HawkeyeSettingsModalViewModel.this.hapticsEnabledLocal != hapticsEnabled) {
                        HawkeyeHeadless hawkeyeHeadless119 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                        this.L$0 = magicBandPlusHub;
                        this.L$1 = hawkeyePeripheralDeviceStatus;
                        this.Z$0 = z;
                        this.Z$1 = ledBrightnessReduced;
                        this.Z$2 = hapticsEnabled;
                        this.label = 3;
                        hapticFeedbackEnabled = hawkeyeHeadless119.setHapticFeedbackEnabled(magicBandPlusHub, hapticsEnabled, this);
                        if (hapticFeedbackEnabled != coroutine_suspended) {
                            z3 = ledBrightnessReduced;
                            obj = hapticFeedbackEnabled;
                            failure2 = (HawkeyeResult) obj;
                            if (failure2 instanceof HawkeyeResult.Failure) {
                                failure2.getException();
                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                            }
                            hawkeyeSettingsModalViewModel2 = HawkeyeSettingsModalViewModel.this;
                            if (failure2 instanceof HawkeyeResult.Success) {
                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "vibration  Success");
                                hawkeyeSettingsModalViewModel2.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub.getVid(), MBPlusSettingType.SETTING_TYPE_VIBRATION.getValue());
                            }
                            ledBrightnessReduced = z3;
                            z4 = z;
                            hawkeyePeripheralDeviceStatus2 = hawkeyePeripheralDeviceStatus;
                            magicBandPlusHub2 = magicBandPlusHub;
                            gestureAccessibilityEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getGestureAccessibilityEnabled();
                            if (HawkeyeSettingsModalViewModel.this.motionEnabledLocal == gestureAccessibilityEnabled) {
                                magicBandPlusHub3 = magicBandPlusHub2;
                                inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                                if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                    HawkeyeHeadless hawkeyeHeadless1110 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                    this.L$0 = magicBandPlusHub3;
                                    this.L$1 = null;
                                    this.Z$0 = z4;
                                    this.Z$1 = ledBrightnessReduced;
                                    this.Z$2 = hapticsEnabled;
                                    this.label = 5;
                                    inParkExperiencesEnabled = hawkeyeHeadless1110.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                    if (inParkExperiencesEnabled != coroutine_suspended) {
                                        z8 = hapticsEnabled;
                                        z9 = ledBrightnessReduced;
                                        obj = inParkExperiencesEnabled;
                                        z10 = z4;
                                        failure4 = (HawkeyeResult) obj;
                                        if (failure4 instanceof HawkeyeResult.Failure) {
                                            failure4.getException();
                                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                        }
                                        hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                        if (failure4 instanceof HawkeyeResult.Success) {
                                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                            hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                        }
                                        z7 = z8;
                                        z6 = z9;
                                        z4 = z10;
                                    }
                                } else {
                                    z6 = ledBrightnessReduced;
                                    z7 = hapticsEnabled;
                                }
                                HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                                HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                                return Unit.INSTANCE;
                            }
                            HawkeyeHeadless hawkeyeHeadless1111 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                            this.L$0 = magicBandPlusHub2;
                            this.L$1 = hawkeyePeripheralDeviceStatus2;
                            this.Z$0 = z4;
                            this.Z$1 = ledBrightnessReduced;
                            this.Z$2 = hapticsEnabled;
                            this.label = 4;
                            gestureAccessibility = hawkeyeHeadless1111.setGestureAccessibility(magicBandPlusHub2, gestureAccessibilityEnabled, this);
                            if (gestureAccessibility != coroutine_suspended) {
                                z5 = ledBrightnessReduced;
                                obj = gestureAccessibility;
                                failure3 = (HawkeyeResult) obj;
                                if (failure3 instanceof HawkeyeResult.Failure) {
                                    failure3.getException();
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                }
                                hawkeyeSettingsModalViewModel3 = HawkeyeSettingsModalViewModel.this;
                                if (failure3 instanceof HawkeyeResult.Success) {
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Motion Success");
                                    hawkeyeSettingsModalViewModel3.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub2.getVid(), MBPlusSettingType.SETTING_TYPE_GESTURE.getValue());
                                }
                                ledBrightnessReduced = z5;
                                magicBandPlusHub3 = magicBandPlusHub2;
                                inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                                if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                    HawkeyeHeadless hawkeyeHeadless1112 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                    this.L$0 = magicBandPlusHub3;
                                    this.L$1 = null;
                                    this.Z$0 = z4;
                                    this.Z$1 = ledBrightnessReduced;
                                    this.Z$2 = hapticsEnabled;
                                    this.label = 5;
                                    inParkExperiencesEnabled = hawkeyeHeadless1112.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                    if (inParkExperiencesEnabled != coroutine_suspended) {
                                        z8 = hapticsEnabled;
                                        z9 = ledBrightnessReduced;
                                        obj = inParkExperiencesEnabled;
                                        z10 = z4;
                                        failure4 = (HawkeyeResult) obj;
                                        if (failure4 instanceof HawkeyeResult.Failure) {
                                            failure4.getException();
                                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                        }
                                        hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                        if (failure4 instanceof HawkeyeResult.Success) {
                                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                            hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                        }
                                        z7 = z8;
                                        z6 = z9;
                                        z4 = z10;
                                    }
                                } else {
                                    z6 = ledBrightnessReduced;
                                    z7 = hapticsEnabled;
                                }
                                HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                                HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                                return Unit.INSTANCE;
                            }
                        }
                    } else {
                        z4 = z;
                        hawkeyePeripheralDeviceStatus2 = hawkeyePeripheralDeviceStatus;
                        magicBandPlusHub2 = magicBandPlusHub;
                        gestureAccessibilityEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getGestureAccessibilityEnabled();
                        if (HawkeyeSettingsModalViewModel.this.motionEnabledLocal == gestureAccessibilityEnabled) {
                            magicBandPlusHub3 = magicBandPlusHub2;
                            inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                            if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                HawkeyeHeadless hawkeyeHeadless1113 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                this.L$0 = magicBandPlusHub3;
                                this.L$1 = null;
                                this.Z$0 = z4;
                                this.Z$1 = ledBrightnessReduced;
                                this.Z$2 = hapticsEnabled;
                                this.label = 5;
                                inParkExperiencesEnabled = hawkeyeHeadless1113.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                if (inParkExperiencesEnabled != coroutine_suspended) {
                                    z8 = hapticsEnabled;
                                    z9 = ledBrightnessReduced;
                                    obj = inParkExperiencesEnabled;
                                    z10 = z4;
                                    failure4 = (HawkeyeResult) obj;
                                    if (failure4 instanceof HawkeyeResult.Failure) {
                                        failure4.getException();
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                    }
                                    hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                    if (failure4 instanceof HawkeyeResult.Success) {
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                        hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                    }
                                    z7 = z8;
                                    z6 = z9;
                                    z4 = z10;
                                }
                            } else {
                                z6 = ledBrightnessReduced;
                                z7 = hapticsEnabled;
                            }
                            HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                            HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                            return Unit.INSTANCE;
                        }
                        HawkeyeHeadless hawkeyeHeadless1114 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                        this.L$0 = magicBandPlusHub2;
                        this.L$1 = hawkeyePeripheralDeviceStatus2;
                        this.Z$0 = z4;
                        this.Z$1 = ledBrightnessReduced;
                        this.Z$2 = hapticsEnabled;
                        this.label = 4;
                        gestureAccessibility = hawkeyeHeadless1114.setGestureAccessibility(magicBandPlusHub2, gestureAccessibilityEnabled, this);
                        if (gestureAccessibility != coroutine_suspended) {
                            z5 = ledBrightnessReduced;
                            obj = gestureAccessibility;
                            failure3 = (HawkeyeResult) obj;
                            if (failure3 instanceof HawkeyeResult.Failure) {
                                failure3.getException();
                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                            }
                            hawkeyeSettingsModalViewModel3 = HawkeyeSettingsModalViewModel.this;
                            if (failure3 instanceof HawkeyeResult.Success) {
                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Motion Success");
                                hawkeyeSettingsModalViewModel3.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub2.getVid(), MBPlusSettingType.SETTING_TYPE_GESTURE.getValue());
                            }
                            ledBrightnessReduced = z5;
                            magicBandPlusHub3 = magicBandPlusHub2;
                            inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                            if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                HawkeyeHeadless hawkeyeHeadless1115 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                this.L$0 = magicBandPlusHub3;
                                this.L$1 = null;
                                this.Z$0 = z4;
                                this.Z$1 = ledBrightnessReduced;
                                this.Z$2 = hapticsEnabled;
                                this.label = 5;
                                inParkExperiencesEnabled = hawkeyeHeadless1115.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                if (inParkExperiencesEnabled != coroutine_suspended) {
                                    z8 = hapticsEnabled;
                                    z9 = ledBrightnessReduced;
                                    obj = inParkExperiencesEnabled;
                                    z10 = z4;
                                    failure4 = (HawkeyeResult) obj;
                                    if (failure4 instanceof HawkeyeResult.Failure) {
                                        failure4.getException();
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                    }
                                    hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                    if (failure4 instanceof HawkeyeResult.Success) {
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                        hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                    }
                                    z7 = z8;
                                    z6 = z9;
                                    z4 = z10;
                                }
                            } else {
                                z6 = ledBrightnessReduced;
                                z7 = hapticsEnabled;
                            }
                            HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                            HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                            return Unit.INSTANCE;
                        }
                    }
                }
            } else {
                z = ledsEnabled;
                hapticsEnabled = hawkeyePeripheralDeviceStatus.getTogglesStatus().getHapticsEnabled();
                if (HawkeyeSettingsModalViewModel.this.hapticsEnabledLocal != hapticsEnabled) {
                    HawkeyeHeadless hawkeyeHeadless1116 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                    this.L$0 = magicBandPlusHub;
                    this.L$1 = hawkeyePeripheralDeviceStatus;
                    this.Z$0 = z;
                    this.Z$1 = ledBrightnessReduced;
                    this.Z$2 = hapticsEnabled;
                    this.label = 3;
                    hapticFeedbackEnabled = hawkeyeHeadless1116.setHapticFeedbackEnabled(magicBandPlusHub, hapticsEnabled, this);
                    if (hapticFeedbackEnabled != coroutine_suspended) {
                        z3 = ledBrightnessReduced;
                        obj = hapticFeedbackEnabled;
                        failure2 = (HawkeyeResult) obj;
                        if (failure2 instanceof HawkeyeResult.Failure) {
                            failure2.getException();
                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                        }
                        hawkeyeSettingsModalViewModel2 = HawkeyeSettingsModalViewModel.this;
                        if (failure2 instanceof HawkeyeResult.Success) {
                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "vibration  Success");
                            hawkeyeSettingsModalViewModel2.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub.getVid(), MBPlusSettingType.SETTING_TYPE_VIBRATION.getValue());
                        }
                        ledBrightnessReduced = z3;
                        z4 = z;
                        hawkeyePeripheralDeviceStatus2 = hawkeyePeripheralDeviceStatus;
                        magicBandPlusHub2 = magicBandPlusHub;
                        gestureAccessibilityEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getGestureAccessibilityEnabled();
                        if (HawkeyeSettingsModalViewModel.this.motionEnabledLocal == gestureAccessibilityEnabled) {
                            magicBandPlusHub3 = magicBandPlusHub2;
                            inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                            if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                HawkeyeHeadless hawkeyeHeadless1117 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                this.L$0 = magicBandPlusHub3;
                                this.L$1 = null;
                                this.Z$0 = z4;
                                this.Z$1 = ledBrightnessReduced;
                                this.Z$2 = hapticsEnabled;
                                this.label = 5;
                                inParkExperiencesEnabled = hawkeyeHeadless1117.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                if (inParkExperiencesEnabled != coroutine_suspended) {
                                    z8 = hapticsEnabled;
                                    z9 = ledBrightnessReduced;
                                    obj = inParkExperiencesEnabled;
                                    z10 = z4;
                                    failure4 = (HawkeyeResult) obj;
                                    if (failure4 instanceof HawkeyeResult.Failure) {
                                        failure4.getException();
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                    }
                                    hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                    if (failure4 instanceof HawkeyeResult.Success) {
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                        hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                    }
                                    z7 = z8;
                                    z6 = z9;
                                    z4 = z10;
                                }
                            } else {
                                z6 = ledBrightnessReduced;
                                z7 = hapticsEnabled;
                            }
                            HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                            HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                            return Unit.INSTANCE;
                        }
                        HawkeyeHeadless hawkeyeHeadless1118 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                        this.L$0 = magicBandPlusHub2;
                        this.L$1 = hawkeyePeripheralDeviceStatus2;
                        this.Z$0 = z4;
                        this.Z$1 = ledBrightnessReduced;
                        this.Z$2 = hapticsEnabled;
                        this.label = 4;
                        gestureAccessibility = hawkeyeHeadless1118.setGestureAccessibility(magicBandPlusHub2, gestureAccessibilityEnabled, this);
                        if (gestureAccessibility != coroutine_suspended) {
                            z5 = ledBrightnessReduced;
                            obj = gestureAccessibility;
                            failure3 = (HawkeyeResult) obj;
                            if (failure3 instanceof HawkeyeResult.Failure) {
                                failure3.getException();
                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                            }
                            hawkeyeSettingsModalViewModel3 = HawkeyeSettingsModalViewModel.this;
                            if (failure3 instanceof HawkeyeResult.Success) {
                                LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Motion Success");
                                hawkeyeSettingsModalViewModel3.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub2.getVid(), MBPlusSettingType.SETTING_TYPE_GESTURE.getValue());
                            }
                            ledBrightnessReduced = z5;
                            magicBandPlusHub3 = magicBandPlusHub2;
                            inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                            if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                                HawkeyeHeadless hawkeyeHeadless1119 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                                this.L$0 = magicBandPlusHub3;
                                this.L$1 = null;
                                this.Z$0 = z4;
                                this.Z$1 = ledBrightnessReduced;
                                this.Z$2 = hapticsEnabled;
                                this.label = 5;
                                inParkExperiencesEnabled = hawkeyeHeadless1119.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                                if (inParkExperiencesEnabled != coroutine_suspended) {
                                    z8 = hapticsEnabled;
                                    z9 = ledBrightnessReduced;
                                    obj = inParkExperiencesEnabled;
                                    z10 = z4;
                                    failure4 = (HawkeyeResult) obj;
                                    if (failure4 instanceof HawkeyeResult.Failure) {
                                        failure4.getException();
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                    }
                                    hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                    if (failure4 instanceof HawkeyeResult.Success) {
                                        LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                        hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                    }
                                    z7 = z8;
                                    z6 = z9;
                                    z4 = z10;
                                }
                            } else {
                                z6 = ledBrightnessReduced;
                                z7 = hapticsEnabled;
                            }
                            HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                            HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                            return Unit.INSTANCE;
                        }
                    }
                } else {
                    z4 = z;
                    hawkeyePeripheralDeviceStatus2 = hawkeyePeripheralDeviceStatus;
                    magicBandPlusHub2 = magicBandPlusHub;
                    gestureAccessibilityEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getGestureAccessibilityEnabled();
                    if (HawkeyeSettingsModalViewModel.this.motionEnabledLocal == gestureAccessibilityEnabled) {
                        magicBandPlusHub3 = magicBandPlusHub2;
                        inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                        if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                            HawkeyeHeadless hawkeyeHeadless11110 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                            this.L$0 = magicBandPlusHub3;
                            this.L$1 = null;
                            this.Z$0 = z4;
                            this.Z$1 = ledBrightnessReduced;
                            this.Z$2 = hapticsEnabled;
                            this.label = 5;
                            inParkExperiencesEnabled = hawkeyeHeadless11110.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                            if (inParkExperiencesEnabled != coroutine_suspended) {
                                z8 = hapticsEnabled;
                                z9 = ledBrightnessReduced;
                                obj = inParkExperiencesEnabled;
                                z10 = z4;
                                failure4 = (HawkeyeResult) obj;
                                if (failure4 instanceof HawkeyeResult.Failure) {
                                    failure4.getException();
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                }
                                hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                if (failure4 instanceof HawkeyeResult.Success) {
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                    hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                }
                                z7 = z8;
                                z6 = z9;
                                z4 = z10;
                            }
                        } else {
                            z6 = ledBrightnessReduced;
                            z7 = hapticsEnabled;
                        }
                        HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                        HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                        return Unit.INSTANCE;
                    }
                    HawkeyeHeadless hawkeyeHeadless11111 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                    this.L$0 = magicBandPlusHub2;
                    this.L$1 = hawkeyePeripheralDeviceStatus2;
                    this.Z$0 = z4;
                    this.Z$1 = ledBrightnessReduced;
                    this.Z$2 = hapticsEnabled;
                    this.label = 4;
                    gestureAccessibility = hawkeyeHeadless11111.setGestureAccessibility(magicBandPlusHub2, gestureAccessibilityEnabled, this);
                    if (gestureAccessibility != coroutine_suspended) {
                        z5 = ledBrightnessReduced;
                        obj = gestureAccessibility;
                        failure3 = (HawkeyeResult) obj;
                        if (failure3 instanceof HawkeyeResult.Failure) {
                            failure3.getException();
                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                        }
                        hawkeyeSettingsModalViewModel3 = HawkeyeSettingsModalViewModel.this;
                        if (failure3 instanceof HawkeyeResult.Success) {
                            LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Motion Success");
                            hawkeyeSettingsModalViewModel3.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub2.getVid(), MBPlusSettingType.SETTING_TYPE_GESTURE.getValue());
                        }
                        ledBrightnessReduced = z5;
                        magicBandPlusHub3 = magicBandPlusHub2;
                        inParkExperienceEnabled = hawkeyePeripheralDeviceStatus2.getTogglesStatus().getInParkExperienceEnabled();
                        if (HawkeyeSettingsModalViewModel.this.experienceEnabledLocal != inParkExperienceEnabled) {
                            HawkeyeHeadless hawkeyeHeadless11112 = HawkeyeSettingsModalViewModel.this.getHawkeyeHeadless();
                            this.L$0 = magicBandPlusHub3;
                            this.L$1 = null;
                            this.Z$0 = z4;
                            this.Z$1 = ledBrightnessReduced;
                            this.Z$2 = hapticsEnabled;
                            this.label = 5;
                            inParkExperiencesEnabled = hawkeyeHeadless11112.setInParkExperiencesEnabled(magicBandPlusHub3, inParkExperienceEnabled, this);
                            if (inParkExperiencesEnabled != coroutine_suspended) {
                                z8 = hapticsEnabled;
                                z9 = ledBrightnessReduced;
                                obj = inParkExperiencesEnabled;
                                z10 = z4;
                                failure4 = (HawkeyeResult) obj;
                                if (failure4 instanceof HawkeyeResult.Failure) {
                                    failure4.getException();
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Connection Lost");
                                }
                                hawkeyeSettingsModalViewModel4 = HawkeyeSettingsModalViewModel.this;
                                if (failure4 instanceof HawkeyeResult.Success) {
                                    LogInstrumentation.e(HawkeyeSettingsModalViewModel.TAG, "Experience Success");
                                    hawkeyeSettingsModalViewModel4.hawkeyeReporterProvider.reportSettingsUpdate(magicBandPlusHub3.getVid(), MBPlusSettingType.SETTING_TYPE_EXPERIENCE.getValue());
                                }
                                z7 = z8;
                                z6 = z9;
                                z4 = z10;
                            }
                        } else {
                            z6 = ledBrightnessReduced;
                            z7 = hapticsEnabled;
                        }
                        HawkeyeSettingsModalViewModel.this.hawkeyeReporterProvider.reportSettingSave(magicBandPlusHub3.getVid(), !z4, z6, z7, HawkeyeSettingsModalViewModel.this.magicBandPlusDeviceStatus);
                        HawkeyeSettingsModalViewModel.this.analytics.trackSettingsModalStateMagicBandAction(z4, z6, z7);
                        return Unit.INSTANCE;
                    }
                }
            }
            return coroutine_suspended;
        }
    }

    public final void saveButtonClick() {
        updateSetting(new C05621(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$bandLightOnClick$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "status", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$bandLightOnClick$1", f = "HawkeyeSettingsModalViewModel.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<MagicBandPlusHub, HawkeyePeripheralDeviceStatus, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        public final Object invoke(MagicBandPlusHub magicBandPlusHub, HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = HawkeyeSettingsModalViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = hawkeyePeripheralDeviceStatus;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) this.L$0;
                boolean ledsEnabled = hawkeyePeripheralDeviceStatus.getTogglesStatus().getLedsEnabled();
                HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel = HawkeyeSettingsModalViewModel.this;
                HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus2 = hawkeyeSettingsModalViewModel.magicBandPlusDeviceStatus;
                hawkeyeSettingsModalViewModel.magicBandPlusDeviceStatus = hawkeyePeripheralDeviceStatus2 != null ? HawkeyePeripheralDeviceStatus.copy$default(hawkeyePeripheralDeviceStatus2, (String) null, (HawkeyePeripheralBatteryStatus) null, (HawkeyePeripheralDeviceStatus.DeviceVersions) null, (HawkeyePeripheralBleTokenStatus) null, HawkeyePeripheralDeviceStatus.DeviceTogglesStatus.copy$default(hawkeyePeripheralDeviceStatus.getTogglesStatus(), false, false, false, false, !ledsEnabled, false, 47, (Object) null), 15, (Object) null) : null;
                HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel2 = HawkeyeSettingsModalViewModel.this;
                this.label = 1;
                if (hawkeyeSettingsModalViewModel2.updateViewItemsWithUpdatedStatus(this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void bandLightOnClick() {
        updateSetting(new AnonymousClass1(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$reduceBrightnessOnClick$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "status", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$reduceBrightnessOnClick$1", f = "HawkeyeSettingsModalViewModel.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
    static final class C05611 extends SuspendLambda implements Function3<MagicBandPlusHub, HawkeyePeripheralDeviceStatus, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C05611(Continuation<? super C05611> continuation) {
            super(3, continuation);
        }

        public final Object invoke(MagicBandPlusHub magicBandPlusHub, HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus, Continuation<? super Unit> continuation) {
            C05611 c05611 = HawkeyeSettingsModalViewModel.this.new C05611(continuation);
            c05611.L$0 = hawkeyePeripheralDeviceStatus;
            return c05611.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) this.L$0;
                boolean ledBrightnessReduced = hawkeyePeripheralDeviceStatus.getTogglesStatus().getLedBrightnessReduced();
                HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel = HawkeyeSettingsModalViewModel.this;
                HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus2 = hawkeyeSettingsModalViewModel.magicBandPlusDeviceStatus;
                hawkeyeSettingsModalViewModel.magicBandPlusDeviceStatus = hawkeyePeripheralDeviceStatus2 != null ? HawkeyePeripheralDeviceStatus.copy$default(hawkeyePeripheralDeviceStatus2, (String) null, (HawkeyePeripheralBatteryStatus) null, (HawkeyePeripheralDeviceStatus.DeviceVersions) null, (HawkeyePeripheralBleTokenStatus) null, HawkeyePeripheralDeviceStatus.DeviceTogglesStatus.copy$default(hawkeyePeripheralDeviceStatus.getTogglesStatus(), false, false, false, false, false, !ledBrightnessReduced, 31, (Object) null), 15, (Object) null) : null;
                HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel2 = HawkeyeSettingsModalViewModel.this;
                this.label = 1;
                if (hawkeyeSettingsModalViewModel2.updateViewItemsWithUpdatedStatus(this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void reduceBrightnessOnClick() {
        updateSetting(new C05611(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$vibrationOnClick$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "status", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$vibrationOnClick$1", f = "HawkeyeSettingsModalViewModel.kt", i = {}, l = {200}, m = "invokeSuspend", n = {}, s = {})
    static final class C05651 extends SuspendLambda implements Function3<MagicBandPlusHub, HawkeyePeripheralDeviceStatus, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C05651(Continuation<? super C05651> continuation) {
            super(3, continuation);
        }

        public final Object invoke(MagicBandPlusHub magicBandPlusHub, HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus, Continuation<? super Unit> continuation) {
            C05651 c05651 = HawkeyeSettingsModalViewModel.this.new C05651(continuation);
            c05651.L$0 = hawkeyePeripheralDeviceStatus;
            return c05651.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) this.L$0;
                boolean hapticsEnabled = hawkeyePeripheralDeviceStatus.getTogglesStatus().getHapticsEnabled();
                HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel = HawkeyeSettingsModalViewModel.this;
                HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus2 = hawkeyeSettingsModalViewModel.magicBandPlusDeviceStatus;
                hawkeyeSettingsModalViewModel.magicBandPlusDeviceStatus = hawkeyePeripheralDeviceStatus2 != null ? HawkeyePeripheralDeviceStatus.copy$default(hawkeyePeripheralDeviceStatus2, (String) null, (HawkeyePeripheralBatteryStatus) null, (HawkeyePeripheralDeviceStatus.DeviceVersions) null, (HawkeyePeripheralBleTokenStatus) null, HawkeyePeripheralDeviceStatus.DeviceTogglesStatus.copy$default(hawkeyePeripheralDeviceStatus.getTogglesStatus(), !hapticsEnabled, false, false, false, false, false, 62, (Object) null), 15, (Object) null) : null;
                HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel2 = HawkeyeSettingsModalViewModel.this;
                this.label = 1;
                if (hawkeyeSettingsModalViewModel2.updateViewItemsWithUpdatedStatus(this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void vibrationOnClick() {
        updateSetting(new C05651(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$motionOnClick$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "status", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$motionOnClick$1", f = "HawkeyeSettingsModalViewModel.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
    static final class C05601 extends SuspendLambda implements Function3<MagicBandPlusHub, HawkeyePeripheralDeviceStatus, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C05601(Continuation<? super C05601> continuation) {
            super(3, continuation);
        }

        public final Object invoke(MagicBandPlusHub magicBandPlusHub, HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus, Continuation<? super Unit> continuation) {
            C05601 c05601 = HawkeyeSettingsModalViewModel.this.new C05601(continuation);
            c05601.L$0 = hawkeyePeripheralDeviceStatus;
            return c05601.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) this.L$0;
                boolean gestureAccessibilityEnabled = hawkeyePeripheralDeviceStatus.getTogglesStatus().getGestureAccessibilityEnabled();
                HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel = HawkeyeSettingsModalViewModel.this;
                HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus2 = hawkeyeSettingsModalViewModel.magicBandPlusDeviceStatus;
                hawkeyeSettingsModalViewModel.magicBandPlusDeviceStatus = hawkeyePeripheralDeviceStatus2 != null ? HawkeyePeripheralDeviceStatus.copy$default(hawkeyePeripheralDeviceStatus2, (String) null, (HawkeyePeripheralBatteryStatus) null, (HawkeyePeripheralDeviceStatus.DeviceVersions) null, (HawkeyePeripheralBleTokenStatus) null, HawkeyePeripheralDeviceStatus.DeviceTogglesStatus.copy$default(hawkeyePeripheralDeviceStatus.getTogglesStatus(), false, false, false, !gestureAccessibilityEnabled, false, false, 55, (Object) null), 15, (Object) null) : null;
                HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel2 = HawkeyeSettingsModalViewModel.this;
                this.label = 1;
                if (hawkeyeSettingsModalViewModel2.updateViewItemsWithUpdatedStatus(this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void motionOnClick() {
        updateSetting(new C05601(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$experienceOnClick$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "status", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$experienceOnClick$1", f = "HawkeyeSettingsModalViewModel.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
    static final class C05591 extends SuspendLambda implements Function3<MagicBandPlusHub, HawkeyePeripheralDeviceStatus, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C05591(Continuation<? super C05591> continuation) {
            super(3, continuation);
        }

        public final Object invoke(MagicBandPlusHub magicBandPlusHub, HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus, Continuation<? super Unit> continuation) {
            C05591 c05591 = HawkeyeSettingsModalViewModel.this.new C05591(continuation);
            c05591.L$0 = hawkeyePeripheralDeviceStatus;
            return c05591.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) this.L$0;
                boolean inParkExperienceEnabled = hawkeyePeripheralDeviceStatus.getTogglesStatus().getInParkExperienceEnabled();
                HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel = HawkeyeSettingsModalViewModel.this;
                HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus2 = hawkeyeSettingsModalViewModel.magicBandPlusDeviceStatus;
                hawkeyeSettingsModalViewModel.magicBandPlusDeviceStatus = hawkeyePeripheralDeviceStatus2 != null ? HawkeyePeripheralDeviceStatus.copy$default(hawkeyePeripheralDeviceStatus2, (String) null, (HawkeyePeripheralBatteryStatus) null, (HawkeyePeripheralDeviceStatus.DeviceVersions) null, (HawkeyePeripheralBleTokenStatus) null, HawkeyePeripheralDeviceStatus.DeviceTogglesStatus.copy$default(hawkeyePeripheralDeviceStatus.getTogglesStatus(), false, false, !inParkExperienceEnabled, false, false, false, 59, (Object) null), 15, (Object) null) : null;
                HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel2 = HawkeyeSettingsModalViewModel.this;
                this.label = 1;
                if (hawkeyeSettingsModalViewModel2.updateViewItemsWithUpdatedStatus(this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void experienceOnClick() {
        updateSetting(new C05591(null));
    }

    private final void updateSetting(Function3<? super MagicBandPlusHub, ? super HawkeyePeripheralDeviceStatus, ? super Continuation<? super Unit>, ? extends Object> task) {
        HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus;
        MagicBandPlusHub magicBandPlusHub = this.magicBandPlusHub;
        if (magicBandPlusHub == null || (hawkeyePeripheralDeviceStatus = this.magicBandPlusDeviceStatus) == null) {
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new HawkeyeSettingsModalViewModel$updateSetting$1$1$1(task, magicBandPlusHub, hawkeyePeripheralDeviceStatus, null), 3, (Object) null);
    }

    private final MADiffUtilAdapterItem getSectionTitle(TextWithAccessibility title) {
        String text = title.getText();
        Float fValueOf = Float.valueOf(16.0f);
        int i = R$style.HawkeyeSettingsModalTitleText;
        int i2 = R.dimen.margin_normal;
        return new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text, fValueOf, i, 4, new ViewMargins(i2, i2, i2, i2), (MADisplayMessageDelegateAdapter.MessageType) null, title.getAccessibilityText(), (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, (MAAccessibleViewType) null, 1952, (DefaultConstructorMarker) null);
    }

    private final MADiffUtilAdapterItem getExplanationSection(TextWithAccessibility explanation) {
        return new MADisplayMessageDelegateAdapter.DisplayMessageViewType(explanation.getText(), (Float) null, R$style.HawkeyeSettingsModalExplanationText, 0, (ViewMargins) null, (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionRes(com.disney.wdpro.ma.view_commons.R.dimen.ma_5dp), (MAAccessibleViewType) null, 1530, (DefaultConstructorMarker) null);
    }

    private final MADiffUtilAdapterItem getBandLightSwitch(TextWithAccessibility text, MASwitchWithLoader.MASwitchState switchState, Function0<Unit> onClick) {
        return new MASwitchWithLoaderDelegateAdapter.Model(onClick, switchState, this.containerConfig, new MATextStyleConfig(text, Integer.valueOf(R$style.HawkeyeSettingsModalSwitchText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), (MASwitchWithLoaderDelegateAdapter.MASwitchMessageConfig) null, (String) null, 48, (DefaultConstructorMarker) null);
    }

    private final MADiffUtilAdapterItem getReducedBrightnessSwitch(TextWithAccessibility text, MASwitchWithLoader.MASwitchState switchState, Function0<Unit> onClick) {
        return new MASwitchWithLoaderDelegateAdapter.Model(onClick, switchState, this.containerConfig, new MATextStyleConfig(text, Integer.valueOf(R$style.HawkeyeSettingsModalSwitchText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), (MASwitchWithLoaderDelegateAdapter.MASwitchMessageConfig) null, (String) null, 48, (DefaultConstructorMarker) null);
    }

    private final MADiffUtilAdapterItem getVibrationSwitch(TextWithAccessibility text, MASwitchWithLoader.MASwitchState switchState, Function0<Unit> onClick) {
        return new MASwitchWithLoaderDelegateAdapter.Model(onClick, switchState, this.containerConfig, new MATextStyleConfig(text, Integer.valueOf(R$style.HawkeyeSettingsModalSwitchText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), (MASwitchWithLoaderDelegateAdapter.MASwitchMessageConfig) null, (String) null, 48, (DefaultConstructorMarker) null);
    }

    private final MADiffUtilAdapterItem getMotionSwitch(TextWithAccessibility text, TextWithAccessibility description, MASwitchWithLoader.MASwitchState switchState, Function0<Unit> onClick) {
        return new MASwitchWithLoaderDelegateAdapter.Model(onClick, switchState, this.containerConfig, new MATextStyleConfig(text, Integer.valueOf(R$style.HawkeyeSettingsModalSwitchText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MASwitchWithLoaderDelegateAdapter.MASwitchMessageConfig(new MATextStyleConfig(description, Integer.valueOf(R$style.HawkeyeSettingsModalExplanationText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), (MADimensionSpec) null, 2, (DefaultConstructorMarker) null), (String) null, 32, (DefaultConstructorMarker) null);
    }

    private final MADiffUtilAdapterItem getExperienceSwitch(TextWithAccessibility text, TextWithAccessibility description, MASwitchWithLoader.MASwitchState switchState, Function0<Unit> onClick) {
        return new MASwitchWithLoaderDelegateAdapter.Model(onClick, switchState, this.containerConfig, new MATextStyleConfig(text, Integer.valueOf(R$style.HawkeyeSettingsModalSwitchText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MASwitchWithLoaderDelegateAdapter.MASwitchMessageConfig(new MATextStyleConfig(description, Integer.valueOf(R$style.HawkeyeSettingsModalExplanationText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), (MADimensionSpec) null, 2, (DefaultConstructorMarker) null), (String) null, 32, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object updateViewItemsWithUpdatedStatus(Continuation<? super Unit> continuation) {
        C05641 c05641;
        HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus;
        if (continuation instanceof C05641) {
            c05641 = (C05641) continuation;
            int i = c05641.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05641.label = i - Integer.MIN_VALUE;
            } else {
                c05641 = new C05641(continuation);
            }
        } else {
            c05641 = new C05641(continuation);
        }
        Object obj = c05641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05641.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            hawkeyePeripheralDeviceStatus = this.magicBandPlusDeviceStatus;
            if (hawkeyePeripheralDeviceStatus != null) {
                c05641.L$0 = this;
                c05641.L$1 = hawkeyePeripheralDeviceStatus;
                c05641.label = 1;
                if (DelayKt.delay(500L, c05641) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus2 = (HawkeyePeripheralDeviceStatus) c05641.L$1;
        HawkeyeSettingsModalViewModel hawkeyeSettingsModalViewModel = (HawkeyeSettingsModalViewModel) c05641.L$0;
        ResultKt.throwOnFailure(obj);
        hawkeyePeripheralDeviceStatus = hawkeyePeripheralDeviceStatus2;
        this = hawkeyeSettingsModalViewModel;
        this.updateViewItems(hawkeyePeripheralDeviceStatus);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateViewItems(HawkeyePeripheralDeviceStatus deviceStatus) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        this.viewItems.clear();
        List<MADiffUtilAdapterItem> list = this.viewItems;
        String string6 = this.mResourceProvider.getString(R$string.magicband_settings_modal_title, new Object[0]);
        ResourceProvider resourceProvider = this.mResourceProvider;
        list.add(getSectionTitle(new TextWithAccessibility(string6, resourceProvider.getString(R$string.magicband_settings_modal_title_accessibility, resourceProvider.getString(R$string.magicband_settings_modal_title, new Object[0])))));
        this.viewItems.add(getExplanationSection(new TextWithAccessibility(this.mResourceProvider.getString(R$string.magicband_settings_modal_description, new Object[0]), (String) null, 2, (DefaultConstructorMarker) null)));
        List<MADiffUtilAdapterItem> list2 = this.viewItems;
        String string7 = this.mResourceProvider.getString(R$string.magicband_settings_modal_band_light_title, new Object[0]);
        if (deviceStatus.getTogglesStatus().getLedsEnabled()) {
            ResourceProvider resourceProvider2 = this.mResourceProvider;
            string = resourceProvider2.getString(R$string.magicband_settings_modal_toggle_accessibility, resourceProvider2.getString(R$string.magicband_settings_modal_band_light_title, new Object[0]), this.mResourceProvider.getString(R$string.magicband_settings_analytics_On, new Object[0]));
        } else {
            ResourceProvider resourceProvider3 = this.mResourceProvider;
            string = resourceProvider3.getString(R$string.magicband_settings_modal_toggle_accessibility, resourceProvider3.getString(R$string.magicband_settings_modal_band_light_title, new Object[0]), this.mResourceProvider.getString(R$string.magicband_settings_analytics_Off, new Object[0]));
        }
        list2.add(getBandLightSwitch(new TextWithAccessibility(string7, string), new MASwitchWithLoader.MASwitchState.Enabled(deviceStatus.getTogglesStatus().getLedsEnabled()), new C05631(this)));
        List<MADiffUtilAdapterItem> list3 = this.viewItems;
        String string8 = this.mResourceProvider.getString(R$string.magicband_settings_modal_reduce_brightness, new Object[0]);
        if (deviceStatus.getTogglesStatus().getLedBrightnessReduced()) {
            ResourceProvider resourceProvider4 = this.mResourceProvider;
            string2 = resourceProvider4.getString(R$string.magicband_settings_modal_toggle_accessibility, resourceProvider4.getString(R$string.magicband_settings_modal_reduce_brightness, new Object[0]), this.mResourceProvider.getString(R$string.magicband_settings_analytics_On, new Object[0]));
        } else {
            ResourceProvider resourceProvider5 = this.mResourceProvider;
            string2 = resourceProvider5.getString(R$string.magicband_settings_modal_toggle_accessibility, resourceProvider5.getString(R$string.magicband_settings_modal_reduce_brightness, new Object[0]), this.mResourceProvider.getString(R$string.magicband_settings_analytics_Off, new Object[0]));
        }
        list3.add(getReducedBrightnessSwitch(new TextWithAccessibility(string8, string2), new MASwitchWithLoader.MASwitchState.Enabled(deviceStatus.getTogglesStatus().getLedBrightnessReduced()), new AnonymousClass2(this)));
        List<MADiffUtilAdapterItem> list4 = this.viewItems;
        String string9 = this.mResourceProvider.getString(R$string.magicband_settings_modal_vibrations, new Object[0]);
        if (deviceStatus.getTogglesStatus().getHapticsEnabled()) {
            ResourceProvider resourceProvider6 = this.mResourceProvider;
            string3 = resourceProvider6.getString(R$string.magicband_settings_modal_toggle_accessibility, resourceProvider6.getString(R$string.magicband_settings_modal_vibrations, new Object[0]), this.mResourceProvider.getString(R$string.magicband_settings_analytics_On, new Object[0]));
        } else {
            ResourceProvider resourceProvider7 = this.mResourceProvider;
            string3 = resourceProvider7.getString(R$string.magicband_settings_modal_toggle_accessibility, resourceProvider7.getString(R$string.magicband_settings_modal_vibrations, new Object[0]), this.mResourceProvider.getString(R$string.magicband_settings_analytics_Off, new Object[0]));
        }
        list4.add(getVibrationSwitch(new TextWithAccessibility(string9, string3), new MASwitchWithLoader.MASwitchState.Enabled(deviceStatus.getTogglesStatus().getHapticsEnabled()), new AnonymousClass3(this)));
        List<MADiffUtilAdapterItem> list5 = this.viewItems;
        String string10 = this.mResourceProvider.getString(R$string.magicband_settings_modal_motion, new Object[0]);
        if (deviceStatus.getTogglesStatus().getGestureAccessibilityEnabled()) {
            ResourceProvider resourceProvider8 = this.mResourceProvider;
            string4 = resourceProvider8.getString(R$string.magicband_settings_modal_toggle_accessibility, resourceProvider8.getString(R$string.magicband_settings_modal_motion, new Object[0]), this.mResourceProvider.getString(R$string.magicband_settings_analytics_On, new Object[0]));
        } else {
            ResourceProvider resourceProvider9 = this.mResourceProvider;
            string4 = resourceProvider9.getString(R$string.magicband_settings_modal_toggle_accessibility, resourceProvider9.getString(R$string.magicband_settings_modal_motion, new Object[0]), this.mResourceProvider.getString(R$string.magicband_settings_analytics_Off, new Object[0]));
        }
        list5.add(getMotionSwitch(new TextWithAccessibility(string10, string4), new TextWithAccessibility(this.mResourceProvider.getString(R$string.magicband_settings_modal_motion_description, new Object[0]), (String) null, 2, (DefaultConstructorMarker) null), new MASwitchWithLoader.MASwitchState.Enabled(deviceStatus.getTogglesStatus().getGestureAccessibilityEnabled()), new AnonymousClass4(this)));
        List<MADiffUtilAdapterItem> list6 = this.viewItems;
        String string11 = this.mResourceProvider.getString(R$string.magicband_settings_modal_experience, new Object[0]);
        if (deviceStatus.getTogglesStatus().getInParkExperienceEnabled()) {
            ResourceProvider resourceProvider10 = this.mResourceProvider;
            string5 = resourceProvider10.getString(R$string.magicband_settings_modal_toggle_accessibility, resourceProvider10.getString(R$string.magicband_settings_modal_experience, new Object[0]), this.mResourceProvider.getString(R$string.magicband_settings_analytics_On, new Object[0]));
        } else {
            ResourceProvider resourceProvider11 = this.mResourceProvider;
            string5 = resourceProvider11.getString(R$string.magicband_settings_modal_toggle_accessibility, resourceProvider11.getString(R$string.magicband_settings_modal_experience, new Object[0]), this.mResourceProvider.getString(R$string.magicband_settings_analytics_Off, new Object[0]));
        }
        list6.add(getExperienceSwitch(new TextWithAccessibility(string11, string5), new TextWithAccessibility(this.mResourceProvider.getString(R$string.magicband_settings_modal_experience_description, new Object[0]), (String) null, 2, (DefaultConstructorMarker) null), new MASwitchWithLoader.MASwitchState.Enabled(deviceStatus.getTogglesStatus().getInParkExperienceEnabled()), new AnonymousClass5(this)));
        this._screenState.setValue(new SettingsModalScreenState.ScreenContentToDisplay(new TextWithAccessibility(this.mResourceProvider.getString(R$string.magicband_settings_modal_save_button, new Object[0]), this.mResourceProvider.getString(R$string.magicband_settings_modal_save_button_accessibility, new Object[0])), this.viewItems));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$updateViewItems$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    /* synthetic */ class C05631 extends FunctionReferenceImpl implements Function0<Unit> {
        C05631(Object obj) {
            super(0, obj, HawkeyeSettingsModalViewModel.class, "bandLightOnClick", "bandLightOnClick()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m1025invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1025invoke() {
            ((HawkeyeSettingsModalViewModel) ((CallableReference) this).receiver).bandLightOnClick();
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$updateViewItems$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass2(Object obj) {
            super(0, obj, HawkeyeSettingsModalViewModel.class, "reduceBrightnessOnClick", "reduceBrightnessOnClick()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m1026invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1026invoke() {
            ((HawkeyeSettingsModalViewModel) ((CallableReference) this).receiver).reduceBrightnessOnClick();
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$updateViewItems$3, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass3(Object obj) {
            super(0, obj, HawkeyeSettingsModalViewModel.class, "vibrationOnClick", "vibrationOnClick()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m1027invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1027invoke() {
            ((HawkeyeSettingsModalViewModel) ((CallableReference) this).receiver).vibrationOnClick();
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$updateViewItems$4, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass4(Object obj) {
            super(0, obj, HawkeyeSettingsModalViewModel.class, "motionOnClick", "motionOnClick()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m1028invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1028invoke() {
            ((HawkeyeSettingsModalViewModel) ((CallableReference) this).receiver).motionOnClick();
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalViewModel$updateViewItems$5, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeSettingsModalViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass5(Object obj) {
            super(0, obj, HawkeyeSettingsModalViewModel.class, "experienceOnClick", "experienceOnClick()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m1029invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1029invoke() {
            ((HawkeyeSettingsModalViewModel) ((CallableReference) this).receiver).experienceOnClick();
        }
    }
}
