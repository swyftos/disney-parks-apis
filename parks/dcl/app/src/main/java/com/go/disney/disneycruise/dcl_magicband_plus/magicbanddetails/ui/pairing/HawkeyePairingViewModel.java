package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeReadyToQueryStatus;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResultKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.dcl_magicband_plus.R$string;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.eventmodule.HawkeyeReporterProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeFindDeviceForVidUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.DecideFirmwareUpdateTypeKt;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeAssetUpdateState;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeAssetUpdateStateMachine;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeAssetUpdateStateMachineImpl;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMbpAssetUpdateConfig;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeUpdateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.model.MagicBandUpdateMediaInformationResponse;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 R2\u00020\u0001:\u0003STRB9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010\u0012J\u001d\u0010)\u001a\u00020\u00102\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b)\u0010*J5\u00102\u001a\u00020\u00102\u0006\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020!2\u0006\u0010-\u001a\u00020!2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0010¢\u0006\u0004\b4\u0010\u0012J\r\u00105\u001a\u00020\u0010¢\u0006\u0004\b5\u0010\u0012J\r\u00106\u001a\u00020\u0010¢\u0006\u0004\b6\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00109R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020?0B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001e0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010AR(\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001e0B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010D\u001a\u0004\bI\u0010F\"\u0004\bJ\u0010KR\u0016\u0010,\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010LR\u0016\u0010+\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010LR\u0016\u0010-\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010LR\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u0010MR\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006U"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "hawkeyeHeadless", "Lcom/disney/wdpro/analytics/CrashHelper;", "crashHelper", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeFindDeviceForVidUseCase;", "findDeviceForVid", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeUploadNewMbpThemeToBandUseCase;", "uploadNewMbpThemeAssets", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider;", "hawkeyeReporterProvider", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "analytics", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;Lcom/disney/wdpro/analytics/CrashHelper;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeFindDeviceForVidUseCase;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeUploadNewMbpThemeToBandUseCase;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;)V", "", "pairDevice", "()V", "", "scanOrConnectTimeoutMillis", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "findMagicBandPlus", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mbpDevice", "pairAndConnectToMbp", "(Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "mbpHub", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;", "decideUpdateType", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "message", "onPairingUnsuccessful", "(Ljava/lang/String;)V", "onPairingScanTimedOut", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "deviceStatusResult", "reportPairingSuccess", "(Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;)V", "guestId", "deviceVid", "displayDeviceVid", "", "showCelebrationScreen", "Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;", "magicBandVersionDetails", "initialize", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;)V", "skipPairingClicked", "onBackPressed", "retryScanAndPair", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeFindDeviceForVidUseCase;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeAssetUpdateStateMachine;", "assetUpdateStateMachine", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeAssetUpdateStateMachine;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState;", "_uiStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "uiStateLiveData", "Landroidx/lifecycle/LiveData;", "getUiStateLiveData", "()Landroidx/lifecycle/LiveData;", "_updateTypeLiveData", "updateTypeLiveData", "getUpdateTypeLiveData", "setUpdateTypeLiveData", "(Landroidx/lifecycle/LiveData;)V", "Ljava/lang/String;", "Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;", "Z", "Lkotlinx/coroutines/Job;", "pairingJob", "Lkotlinx/coroutines/Job;", "Companion", "UiState", "HawkeyeDeviceNotFoundDuringScanException", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyePairingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePairingViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n*L\n1#1,333:1\n1#2:334\n29#3,2:335\n*S KotlinDebug\n*F\n+ 1 HawkeyePairingViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel\n*L\n305#1:335,2\n*E\n"})
public final class HawkeyePairingViewModel extends ViewModel {
    private final MutableLiveData<UiState> _uiStateLiveData;
    private final MutableLiveData<HawkeyeUpdateType> _updateTypeLiveData;
    private final ManagementOptionsAnalytics analytics;
    private final HawkeyeAssetUpdateStateMachine assetUpdateStateMachine;
    private String deviceVid;
    private String displayDeviceVid;
    private final HawkeyeFindDeviceForVidUseCase findDeviceForVid;
    private String guestId;
    private final HawkeyeHeadless hawkeyeHeadless;
    private final HawkeyeReporterProvider hawkeyeReporterProvider;
    private MagicBandUpdateMediaInformationResponse magicBandVersionDetails;
    private Job pairingJob;
    private boolean showCelebrationScreen;
    private final LiveData<UiState> uiStateLiveData;
    private LiveData<HawkeyeUpdateType> updateTypeLiveData;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$decideUpdateType$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel", f = "HawkeyePairingViewModel.kt", i = {0}, l = {279}, m = "decideUpdateType", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyePairingViewModel.this.decideUpdateType(null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$pairAndConnectToMbp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel", f = "HawkeyePairingViewModel.kt", i = {0, 1, 1, 2, 2, 2}, l = {216, 221, 222, 259}, m = "pairAndConnectToMbp", n = {"this", "this", "mbpHub", "this", "mbpHub", "getDeviceStatusResult"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C13861 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13861(Continuation<? super C13861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyePairingViewModel.this.pairAndConnectToMbp(null, 0L, this);
        }
    }

    private final void reportPairingSuccess(HawkeyeResult<HawkeyePeripheralDeviceStatus> deviceStatusResult) {
        if (deviceStatusResult instanceof HawkeyeResult.Success) {
            HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) ((HawkeyeResult.Success) deviceStatusResult).getData();
            HawkeyeReporterProvider hawkeyeReporterProvider = this.hawkeyeReporterProvider;
            String str = this.deviceVid;
            String str2 = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                str = null;
            }
            String str3 = this.guestId;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guestId");
            } else {
                str2 = str3;
            }
            hawkeyeReporterProvider.reportPairingSuccess(str, str2, hawkeyePeripheralDeviceStatus.getBatteryStatus().getChargePercentage(), hawkeyePeripheralDeviceStatus.getVersions());
        }
    }

    @Inject
    public HawkeyePairingViewModel(HawkeyeHeadless hawkeyeHeadless, CrashHelper crashHelper, HawkeyeFindDeviceForVidUseCase findDeviceForVid, HawkeyeUploadNewMbpThemeToBandUseCase uploadNewMbpThemeAssets, HawkeyeReporterProvider hawkeyeReporterProvider, ManagementOptionsAnalytics analytics) {
        Intrinsics.checkNotNullParameter(hawkeyeHeadless, "hawkeyeHeadless");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(findDeviceForVid, "findDeviceForVid");
        Intrinsics.checkNotNullParameter(uploadNewMbpThemeAssets, "uploadNewMbpThemeAssets");
        Intrinsics.checkNotNullParameter(hawkeyeReporterProvider, "hawkeyeReporterProvider");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.hawkeyeHeadless = hawkeyeHeadless;
        this.findDeviceForVid = findDeviceForVid;
        this.hawkeyeReporterProvider = hawkeyeReporterProvider;
        this.analytics = analytics;
        this.assetUpdateStateMachine = new HawkeyeAssetUpdateStateMachineImpl(uploadNewMbpThemeAssets, crashHelper);
        MutableLiveData<UiState> mutableLiveData = new MutableLiveData<>();
        this._uiStateLiveData = mutableLiveData;
        this.uiStateLiveData = mutableLiveData;
        MutableLiveData<HawkeyeUpdateType> mutableLiveData2 = new MutableLiveData<>(HawkeyeUpdateType.NoUpdate.INSTANCE);
        this._updateTypeLiveData = mutableLiveData2;
        this.updateTypeLiveData = mutableLiveData2;
    }

    /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState;", "", "<init>", "()V", "PairingUnsuccessful", "BluetoothScanningTimedOut", AnalyticsConstants.PAIRING_IN_PROGRESS_MAGIC_BANDS_ACTION, "PairingCompleted", "SkipPairing", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState$BluetoothScanningTimedOut;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState$PairingCompleted;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState$PairingInProgress;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState$PairingUnsuccessful;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState$SkipPairing;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class UiState {
        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState$PairingUnsuccessful;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class PairingUnsuccessful extends UiState {
            public static final PairingUnsuccessful INSTANCE = new PairingUnsuccessful();

            private PairingUnsuccessful() {
                super(null);
            }
        }

        private UiState() {
        }

        /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState$BluetoothScanningTimedOut;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class BluetoothScanningTimedOut extends UiState {
            public static final BluetoothScanningTimedOut INSTANCE = new BluetoothScanningTimedOut();

            private BluetoothScanningTimedOut() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState$PairingInProgress;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "skipCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSkipCta", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class PairingInProgress extends UiState {
            private final TextWithAccessibility skipCta;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PairingInProgress) && Intrinsics.areEqual(this.skipCta, ((PairingInProgress) other).skipCta);
            }

            public int hashCode() {
                return this.skipCta.hashCode();
            }

            public String toString() {
                return "PairingInProgress(skipCta=" + this.skipCta + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PairingInProgress(TextWithAccessibility skipCta) {
                super(null);
                Intrinsics.checkNotNullParameter(skipCta, "skipCta");
                this.skipCta = skipCta;
            }
        }

        /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState$PairingCompleted;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "skipCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSkipCta", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class PairingCompleted extends UiState {
            private final TextWithAccessibility skipCta;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PairingCompleted) && Intrinsics.areEqual(this.skipCta, ((PairingCompleted) other).skipCta);
            }

            public int hashCode() {
                return this.skipCta.hashCode();
            }

            public String toString() {
                return "PairingCompleted(skipCta=" + this.skipCta + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PairingCompleted(TextWithAccessibility skipCta) {
                super(null);
                Intrinsics.checkNotNullParameter(skipCta, "skipCta");
                this.skipCta = skipCta;
            }
        }

        /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState$SkipPairing;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class SkipPairing extends UiState {
            public static final SkipPairing INSTANCE = new SkipPairing();

            private SkipPairing() {
                super(null);
            }
        }
    }

    /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$HawkeyeDeviceNotFoundDuringScanException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class HawkeyeDeviceNotFoundDuringScanException extends Exception {
        public HawkeyeDeviceNotFoundDuringScanException() {
            super("Required device not found during scan");
        }
    }

    public final LiveData<UiState> getUiStateLiveData() {
        return this.uiStateLiveData;
    }

    public final LiveData<HawkeyeUpdateType> getUpdateTypeLiveData() {
        return this.updateTypeLiveData;
    }

    public final void initialize(String guestId, String deviceVid, String displayDeviceVid, boolean showCelebrationScreen, MagicBandUpdateMediaInformationResponse magicBandVersionDetails) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(deviceVid, "deviceVid");
        Intrinsics.checkNotNullParameter(displayDeviceVid, "displayDeviceVid");
        Intrinsics.checkNotNullParameter(magicBandVersionDetails, "magicBandVersionDetails");
        this.deviceVid = deviceVid;
        this.guestId = guestId;
        this.displayDeviceVid = displayDeviceVid;
        this.showCelebrationScreen = showCelebrationScreen;
        this.magicBandVersionDetails = magicBandVersionDetails;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C13851(null), 3, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$initialize$1", f = "HawkeyePairingViewModel.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
    @Instrumented
    static final class C13851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C13851(Continuation<? super C13851> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HawkeyePairingViewModel.this.new C13851(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13851) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(50L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HawkeyeReadyToQueryStatus readyToQueryStatus = HawkeyePairingViewModel.this.hawkeyeHeadless.getReadyToQueryStatus();
            if (Intrinsics.areEqual(readyToQueryStatus, HawkeyeReadyToQueryStatus.Ready.INSTANCE)) {
                HawkeyePairingViewModel.this.pairDevice();
                Unit unit = Unit.INSTANCE;
            } else if (readyToQueryStatus instanceof HawkeyeReadyToQueryStatus.PermissionsNeeded) {
                Boxing.boxInt(LogInstrumentation.e("TAG :", "PermissionsNeeded :: " + ((HawkeyeReadyToQueryStatus.PermissionsNeeded) readyToQueryStatus).getException()));
            } else {
                if (!(readyToQueryStatus instanceof HawkeyeReadyToQueryStatus.Unknown)) {
                    throw new NoWhenBranchMatchedException();
                }
                HawkeyeReadyToQueryStatus.Unknown unknown = (HawkeyeReadyToQueryStatus.Unknown) readyToQueryStatus;
                DLog.d("Exception while querying Api Status " + unknown.getException(), new Object[0]);
                Boxing.boxInt(LogInstrumentation.e("TAG :", "Unknown::  " + unknown.getException()));
            }
            return Unit.INSTANCE;
        }
    }

    public final void skipPairingClicked() {
        Job job;
        Job job2 = this.pairingJob;
        if (job2 != null && job2.isActive() && (job = this.pairingJob) != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this._uiStateLiveData.setValue(UiState.SkipPairing.INSTANCE);
        HawkeyeReporterProvider hawkeyeReporterProvider = this.hawkeyeReporterProvider;
        String str = this.deviceVid;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
            str = null;
        }
        String str2 = this.guestId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestId");
            str2 = null;
        }
        hawkeyeReporterProvider.reportPairingFail(str, str2, null, true);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$pairDevice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$pairDevice$1", f = "HawkeyePairingViewModel.kt", i = {0}, l = {149, 161}, m = "invokeSuspend", n = {"scanOrConnectTimeoutMillis"}, s = {"J$0"})
    @Instrumented
    static final class C13871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        long J$0;
        int label;

        C13871(Continuation<? super C13871> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HawkeyePairingViewModel.this.new C13871(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:37:0x00c4, code lost:
        
            if (r1.pairAndConnectToMbp(r10, r3, r9) == r0) goto L38;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = null;
                if (HawkeyePairingViewModel.this.showCelebrationScreen) {
                    HawkeyeReporterProvider hawkeyeReporterProvider = HawkeyePairingViewModel.this.hawkeyeReporterProvider;
                    String str2 = HawkeyePairingViewModel.this.deviceVid;
                    if (str2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                        str2 = null;
                    }
                    String str3 = HawkeyePairingViewModel.this.guestId;
                    if (str3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("guestId");
                    } else {
                        str = str3;
                    }
                    hawkeyeReporterProvider.reportPairingBegin(str2, str);
                } else {
                    HawkeyeReporterProvider hawkeyeReporterProvider2 = HawkeyePairingViewModel.this.hawkeyeReporterProvider;
                    String str4 = HawkeyePairingViewModel.this.deviceVid;
                    if (str4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                        str4 = null;
                    }
                    String str5 = HawkeyePairingViewModel.this.guestId;
                    if (str5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("guestId");
                    } else {
                        str = str5;
                    }
                    hawkeyeReporterProvider2.reportRePairingBegin(str4, str);
                }
                long millis = TimeUnit.SECONDS.toMillis(75L);
                HawkeyePairingViewModel hawkeyePairingViewModel = HawkeyePairingViewModel.this;
                this.J$0 = millis;
                this.label = 1;
                obj = hawkeyePairingViewModel.findMagicBandPlus(millis, this);
                if (obj != coroutine_suspended) {
                    j = millis;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                j = this.J$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Result result = (Result) obj;
            if (result == null) {
                HawkeyePairingViewModel.this.onPairingScanTimedOut();
            } else if (result instanceof Result.Success) {
                HawkeyeDevice hawkeyeDevice = (HawkeyeDevice) ((Result.Success) result).getData();
                HawkeyePairingViewModel.this._uiStateLiveData.setValue(new UiState.PairingInProgress(new TextWithAccessibility(String.valueOf(R$string.magicband_pairing_skip_button_label), String.valueOf(R$string.magicband_pairing_skip_button_accessibility_text))));
                HawkeyePairingViewModel hawkeyePairingViewModel2 = HawkeyePairingViewModel.this;
                this.label = 2;
            } else {
                if (!(result instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Failure failure = (Result.Failure) result;
                LogInstrumentation.e("TAG findMagicBandPlus:Device Not Found::", String.valueOf(failure.getException().getMessage()));
                HawkeyePairingViewModel.this.onPairingUnsuccessful(failure.getException().getMessage());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pairDevice() {
        this.pairingJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C13871(null), 3, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$findMagicBandPlus$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$findMagicBandPlus$2", f = "HawkeyePairingViewModel.kt", i = {}, l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nHawkeyePairingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePairingViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$findMagicBandPlus$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,333:1\n49#2:334\n51#2:338\n46#3:335\n51#3:337\n105#4:336\n*S KotlinDebug\n*F\n+ 1 HawkeyePairingViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$findMagicBandPlus$2\n*L\n181#1:334\n181#1:338\n181#1:335\n181#1:337\n181#1:336\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends HawkeyeDevice>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HawkeyePairingViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends HawkeyeDevice>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<HawkeyeDevice>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<HawkeyeDevice>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            final Flow<HawkeyeResult<List<HawkeyeDevice>>> flowFindDevices = HawkeyePairingViewModel.this.hawkeyeHeadless.findDevices();
            final HawkeyePairingViewModel hawkeyePairingViewModel = HawkeyePairingViewModel.this;
            Flow<Result<? extends HawkeyeDevice>> flow = new Flow<Result<? extends HawkeyeDevice>>() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$findMagicBandPlus$2$invokeSuspend$$inlined$map$1

                /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$findMagicBandPlus$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 HawkeyePairingViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$findMagicBandPlus$2\n*L\n1#1,49:1\n50#2:50\n182#3,22:51\n*E\n"})
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;
                    final /* synthetic */ HawkeyePairingViewModel this$0;

                    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$findMagicBandPlus$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$findMagicBandPlus$2$invokeSuspend$$inlined$map$1$2", f = "HawkeyePairingViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector, HawkeyePairingViewModel hawkeyePairingViewModel) {
                        this.$this_unsafeFlow = flowCollector;
                        this.this$0 = hawkeyePairingViewModel;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        String str;
                        String str2;
                        Result success;
                        String str3;
                        String str4;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i = anonymousClass1.label;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            HawkeyeResult hawkeyeResult = (HawkeyeResult) obj;
                            if (hawkeyeResult instanceof HawkeyeResult.Success) {
                                HawkeyeFindDeviceForVidUseCase hawkeyeFindDeviceForVidUseCase = this.this$0.findDeviceForVid;
                                String str5 = this.this$0.deviceVid;
                                if (str5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                                    str5 = null;
                                }
                                HawkeyeDevice hawkeyeDeviceInvoke = hawkeyeFindDeviceForVidUseCase.invoke(str5, (List) ((HawkeyeResult.Success) hawkeyeResult).getData());
                                if (hawkeyeDeviceInvoke != null) {
                                    success = new Result.Success(hawkeyeDeviceInvoke);
                                } else {
                                    Result.Failure failure = new Result.Failure(new HawkeyePairingViewModel.HawkeyeDeviceNotFoundDuringScanException());
                                    HawkeyeReporterProvider hawkeyeReporterProvider = this.this$0.hawkeyeReporterProvider;
                                    String str6 = this.this$0.deviceVid;
                                    if (str6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                                        str3 = null;
                                    } else {
                                        str3 = str6;
                                    }
                                    String str7 = this.this$0.guestId;
                                    if (str7 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("guestId");
                                        str4 = null;
                                    } else {
                                        str4 = str7;
                                    }
                                    HawkeyeReporterProvider.reportPairingFail$default(hawkeyeReporterProvider, str3, str4, failure.getException().getMessage(), false, 8, null);
                                    success = failure;
                                }
                            } else {
                                if (!(hawkeyeResult instanceof HawkeyeResult.Failure)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                HawkeyeResult.Failure failure2 = (HawkeyeResult.Failure) hawkeyeResult;
                                Result failure3 = new Result.Failure(failure2.getException());
                                HawkeyeReporterProvider hawkeyeReporterProvider2 = this.this$0.hawkeyeReporterProvider;
                                String str8 = this.this$0.deviceVid;
                                if (str8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                                    str = null;
                                } else {
                                    str = str8;
                                }
                                String str9 = this.this$0.guestId;
                                if (str9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("guestId");
                                    str2 = null;
                                } else {
                                    str2 = str9;
                                }
                                HawkeyeReporterProvider.reportPairingFail$default(hawkeyeReporterProvider2, str, str2, failure2.getException().getMessage(), false, 8, null);
                                success = failure3;
                            }
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(success, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super Result<? extends HawkeyeDevice>> flowCollector, Continuation continuation) {
                    Object objCollect = flowFindDevices.collect(new AnonymousClass2(flowCollector, hawkeyePairingViewModel), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
            this.label = 1;
            Object objFirstOrNull = FlowKt.firstOrNull(flow, this);
            return objFirstOrNull == coroutine_suspended ? coroutine_suspended : objFirstOrNull;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object findMagicBandPlus(long j, Continuation<? super Result<HawkeyeDevice>> continuation) {
        return TimeoutKt.withTimeoutOrNull(j, new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00fe A[PHI: r0 r2 r3 r14
  0x00fe: PHI (r0v17 java.lang.Object) = (r0v16 java.lang.Object), (r0v1 java.lang.Object) binds: [B:31:0x00fb, B:18:0x003f] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r2v13 com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub) = 
  (r2v12 com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub)
  (r2v20 com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub)
 binds: [B:31:0x00fb, B:18:0x003f] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r3v7 com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel) = 
  (r3v6 com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel)
  (r3v12 com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel)
 binds: [B:31:0x00fb, B:18:0x003f] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r14v6 com.disney.wdpro.hawkeye.headless.result.HawkeyeResult<com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus>) = 
  (r14v4 com.disney.wdpro.hawkeye.headless.result.HawkeyeResult<com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus>)
  (r14v19 com.disney.wdpro.hawkeye.headless.result.HawkeyeResult<com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus>)
 binds: [B:31:0x00fb, B:18:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0102  */
    /* JADX WARN: Code duplicated, block: B:38:0x010e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0131  */
    /* JADX WARN: Code duplicated, block: B:44:0x0138  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0163, code lost:
    
        if (r0.start(r2, r14, r8) == r1) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object pairAndConnectToMbp(HawkeyeDevice hawkeyeDevice, long j, Continuation<? super Unit> continuation) {
        C13861 c13861;
        MagicBandPlusHub magicBandPlusHub;
        HawkeyePairingViewModel hawkeyePairingViewModel;
        HawkeyeResult<HawkeyePeripheralDeviceStatus> hawkeyeResult;
        HawkeyeUpdateType hawkeyeUpdateType;
        boolean z;
        HawkeyeMbpAssetUpdateConfig assetConfig;
        if (continuation instanceof C13861) {
            c13861 = (C13861) continuation;
            int i = c13861.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c13861.label = i - Integer.MIN_VALUE;
            } else {
                c13861 = new C13861(continuation);
            }
        } else {
            c13861 = new C13861(continuation);
        }
        C13861 c13862 = c13861;
        Object objConnect$default = c13862.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c13862.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objConnect$default);
            DLog.d("Pairing: Attempting to connect to device: " + hawkeyeDevice.getHardwareInfo().getDeviceName(), new Object[0]);
            HawkeyeHeadless hawkeyeHeadless = this.hawkeyeHeadless;
            CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
            c13862.L$0 = this;
            c13862.label = 1;
            objConnect$default = HawkeyeHeadless.DefaultImpls.connect$default(hawkeyeHeadless, viewModelScope, hawkeyeDevice, j, null, c13862, 8, null);
            if (objConnect$default != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = (HawkeyePairingViewModel) c13862.L$0;
            ResultKt.throwOnFailure(objConnect$default);
        } else {
            if (i2 == 2) {
                MagicBandPlusHub magicBandPlusHub2 = (MagicBandPlusHub) c13862.L$1;
                HawkeyePairingViewModel hawkeyePairingViewModel2 = (HawkeyePairingViewModel) c13862.L$0;
                ResultKt.throwOnFailure(objConnect$default);
                hawkeyePairingViewModel = hawkeyePairingViewModel2;
                magicBandPlusHub = magicBandPlusHub2;
                hawkeyeResult = (HawkeyeResult) objConnect$default;
                c13862.L$0 = hawkeyePairingViewModel;
                c13862.L$1 = magicBandPlusHub;
                c13862.L$2 = hawkeyeResult;
                c13862.label = 3;
                objConnect$default = hawkeyePairingViewModel.decideUpdateType(magicBandPlusHub, c13862);
                if (objConnect$default != coroutine_suspended) {
                    hawkeyeUpdateType = (HawkeyeUpdateType) objConnect$default;
                    if (hawkeyeUpdateType != null) {
                        hawkeyePairingViewModel._updateTypeLiveData.setValue(hawkeyeUpdateType);
                    }
                    hawkeyePairingViewModel.reportPairingSuccess(hawkeyeResult);
                    z = hawkeyeUpdateType instanceof HawkeyeUpdateType.AutoAssetUpdate;
                    if (z) {
                    }
                    if (z) {
                        assetConfig = ((HawkeyeUpdateType.AutoAssetUpdate) hawkeyeUpdateType).getConfig();
                    } else {
                        assetConfig = ((HawkeyeUpdateType.FirmwareAndAutoAssetUpdate) hawkeyeUpdateType).getAssetConfig();
                    }
                    FlowKt.launchIn(FlowKt.onEach(hawkeyePairingViewModel.assetUpdateStateMachine.getCurrentState(), hawkeyePairingViewModel.new AnonymousClass3(magicBandPlusHub, null)), ViewModelKt.getViewModelScope(hawkeyePairingViewModel));
                    HawkeyeAssetUpdateStateMachine hawkeyeAssetUpdateStateMachine = hawkeyePairingViewModel.assetUpdateStateMachine;
                    c13862.L$0 = null;
                    c13862.L$1 = null;
                    c13862.L$2 = null;
                    c13862.label = 4;
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                hawkeyeResult = (HawkeyeResult) c13862.L$2;
                magicBandPlusHub = (MagicBandPlusHub) c13862.L$1;
                hawkeyePairingViewModel = (HawkeyePairingViewModel) c13862.L$0;
                ResultKt.throwOnFailure(objConnect$default);
                hawkeyeUpdateType = (HawkeyeUpdateType) objConnect$default;
                if (hawkeyeUpdateType != null) {
                    hawkeyePairingViewModel._updateTypeLiveData.setValue(hawkeyeUpdateType);
                }
                hawkeyePairingViewModel.reportPairingSuccess(hawkeyeResult);
                z = hawkeyeUpdateType instanceof HawkeyeUpdateType.AutoAssetUpdate;
                if (z && !(hawkeyeUpdateType instanceof HawkeyeUpdateType.FirmwareAndAutoAssetUpdate)) {
                    hawkeyePairingViewModel._uiStateLiveData.setValue(new UiState.PairingCompleted(new TextWithAccessibility(String.valueOf(R$string.magicband_pairing_skip_button_label), String.valueOf(R$string.magicband_pairing_skip_button_accessibility_text))));
                    return Unit.INSTANCE;
                }
                if (z) {
                    assetConfig = ((HawkeyeUpdateType.AutoAssetUpdate) hawkeyeUpdateType).getConfig();
                } else {
                    assetConfig = ((HawkeyeUpdateType.FirmwareAndAutoAssetUpdate) hawkeyeUpdateType).getAssetConfig();
                }
                FlowKt.launchIn(FlowKt.onEach(hawkeyePairingViewModel.assetUpdateStateMachine.getCurrentState(), hawkeyePairingViewModel.new AnonymousClass3(magicBandPlusHub, null)), ViewModelKt.getViewModelScope(hawkeyePairingViewModel));
                HawkeyeAssetUpdateStateMachine hawkeyeAssetUpdateStateMachine2 = hawkeyePairingViewModel.assetUpdateStateMachine;
                c13862.L$0 = null;
                c13862.L$1 = null;
                c13862.L$2 = null;
                c13862.label = 4;
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objConnect$default);
            }
        }
        return Unit.INSTANCE;
        HawkeyeResult hawkeyeResult2 = (HawkeyeResult) objConnect$default;
        if (hawkeyeResult2 instanceof HawkeyeResult.Success) {
            this.analytics.trackBluetoothPairMagicBandsAction();
            MagicBandPlusHub magicBandPlusHub3 = (MagicBandPlusHub) ((HawkeyeResult.Success) hawkeyeResult2).getData();
            LogInstrumentation.e("TAG", "Pairing hub:: " + magicBandPlusHub3 + " :Device:: " + magicBandPlusHub3.getMagicBandPlus());
            HawkeyeHeadless hawkeyeHeadless2 = this.hawkeyeHeadless;
            c13862.L$0 = this;
            c13862.L$1 = magicBandPlusHub3;
            c13862.label = 2;
            Object deviceStatus = hawkeyeHeadless2.getDeviceStatus(magicBandPlusHub3, c13862);
            if (deviceStatus != coroutine_suspended) {
                magicBandPlusHub = magicBandPlusHub3;
                objConnect$default = deviceStatus;
                hawkeyePairingViewModel = this;
                hawkeyeResult = (HawkeyeResult) objConnect$default;
                c13862.L$0 = hawkeyePairingViewModel;
                c13862.L$1 = magicBandPlusHub;
                c13862.L$2 = hawkeyeResult;
                c13862.label = 3;
                objConnect$default = hawkeyePairingViewModel.decideUpdateType(magicBandPlusHub, c13862);
                if (objConnect$default != coroutine_suspended) {
                    hawkeyeUpdateType = (HawkeyeUpdateType) objConnect$default;
                    if (hawkeyeUpdateType != null) {
                        hawkeyePairingViewModel._updateTypeLiveData.setValue(hawkeyeUpdateType);
                    }
                    hawkeyePairingViewModel.reportPairingSuccess(hawkeyeResult);
                    z = hawkeyeUpdateType instanceof HawkeyeUpdateType.AutoAssetUpdate;
                    if (z) {
                    }
                    if (z) {
                        assetConfig = ((HawkeyeUpdateType.AutoAssetUpdate) hawkeyeUpdateType).getConfig();
                    } else {
                        assetConfig = ((HawkeyeUpdateType.FirmwareAndAutoAssetUpdate) hawkeyeUpdateType).getAssetConfig();
                    }
                    FlowKt.launchIn(FlowKt.onEach(hawkeyePairingViewModel.assetUpdateStateMachine.getCurrentState(), hawkeyePairingViewModel.new AnonymousClass3(magicBandPlusHub, null)), ViewModelKt.getViewModelScope(hawkeyePairingViewModel));
                    HawkeyeAssetUpdateStateMachine hawkeyeAssetUpdateStateMachine3 = hawkeyePairingViewModel.assetUpdateStateMachine;
                    c13862.L$0 = null;
                    c13862.L$1 = null;
                    c13862.L$2 = null;
                    c13862.label = 4;
                }
            }
            return coroutine_suspended;
        }
        if (!(hawkeyeResult2 instanceof HawkeyeResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        this.analytics.trackBluetoothCancelMagicBandsAction();
        this.skipPairingClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$pairAndConnectToMbp$3, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeAssetUpdateState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$pairAndConnectToMbp$3", f = "HawkeyePairingViewModel.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
    @Instrumented
    static final class AnonymousClass3 extends SuspendLambda implements Function2<HawkeyeAssetUpdateState, Continuation<? super Unit>, Object> {
        final /* synthetic */ MagicBandPlusHub $mbpHub;
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$pairAndConnectToMbp$3$WhenMappings */
        /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[HawkeyeAssetUpdateState.values().length];
                try {
                    iArr[HawkeyeAssetUpdateState.NOT_STARTED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[HawkeyeAssetUpdateState.UPLOADING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[HawkeyeAssetUpdateState.SUCCESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(MagicBandPlusHub magicBandPlusHub, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$mbpHub = magicBandPlusHub;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = HawkeyePairingViewModel.this.new AnonymousClass3(this.$mbpHub, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(HawkeyeAssetUpdateState hawkeyeAssetUpdateState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(hawkeyeAssetUpdateState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableLiveData mutableLiveData;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HawkeyeAssetUpdateState hawkeyeAssetUpdateState = (HawkeyeAssetUpdateState) this.L$0;
                LogInstrumentation.d("HPVM", "AutoUpdateAsset: " + hawkeyeAssetUpdateState);
                int i2 = WhenMappings.$EnumSwitchMapping$0[hawkeyeAssetUpdateState.ordinal()];
                if (i2 != 1 && i2 != 2) {
                    if (i2 == 3) {
                        LogInstrumentation.d("HPVM", "AutoUpdateAsset: " + hawkeyeAssetUpdateState);
                        MutableLiveData mutableLiveData2 = HawkeyePairingViewModel.this._updateTypeLiveData;
                        HawkeyePairingViewModel hawkeyePairingViewModel = HawkeyePairingViewModel.this;
                        MagicBandPlusHub magicBandPlusHub = this.$mbpHub;
                        this.L$0 = mutableLiveData2;
                        this.label = 1;
                        Object objDecideUpdateType = hawkeyePairingViewModel.decideUpdateType(magicBandPlusHub, this);
                        if (objDecideUpdateType == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableLiveData = mutableLiveData2;
                        obj = objDecideUpdateType;
                    } else {
                        HawkeyePairingViewModel.this._uiStateLiveData.setValue(new UiState.PairingCompleted(new TextWithAccessibility(String.valueOf(R$string.magicband_pairing_skip_button_label), String.valueOf(R$string.magicband_pairing_skip_button_accessibility_text))));
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData = (MutableLiveData) this.L$0;
            ResultKt.throwOnFailure(obj);
            mutableLiveData.setValue(obj);
            HawkeyePairingViewModel.this._uiStateLiveData.setValue(new UiState.PairingCompleted(new TextWithAccessibility(String.valueOf(R$string.magicband_pairing_skip_button_label), String.valueOf(R$string.magicband_pairing_skip_button_accessibility_text))));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object decideUpdateType(MagicBandPlusHub magicBandPlusHub, Continuation<? super HawkeyeUpdateType> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object deviceStatus = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(deviceStatus);
            HawkeyeHeadless hawkeyeHeadless = this.hawkeyeHeadless;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            deviceStatus = hawkeyeHeadless.getDeviceStatus(magicBandPlusHub, anonymousClass1);
            if (deviceStatus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (HawkeyePairingViewModel) anonymousClass1.L$0;
            ResultKt.throwOnFailure(deviceStatus);
        }
        HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) HawkeyeResultKt.getData((HawkeyeResult) deviceStatus);
        MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse = null;
        if (hawkeyePeripheralDeviceStatus == null) {
            return null;
        }
        HawkeyePeripheralDeviceStatus.DeviceVersions versions = hawkeyePeripheralDeviceStatus.getVersions();
        MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse2 = this.magicBandVersionDetails;
        if (magicBandUpdateMediaInformationResponse2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magicBandVersionDetails");
        } else {
            magicBandUpdateMediaInformationResponse = magicBandUpdateMediaInformationResponse2;
        }
        return DecideFirmwareUpdateTypeKt.decideFirmwareUpdateType(versions, magicBandUpdateMediaInformationResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPairingUnsuccessful(String message) {
        String str;
        String str2;
        this._uiStateLiveData.setValue(UiState.PairingUnsuccessful.INSTANCE);
        HawkeyeReporterProvider hawkeyeReporterProvider = this.hawkeyeReporterProvider;
        String str3 = this.deviceVid;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
            str = null;
        } else {
            str = str3;
        }
        String str4 = this.guestId;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestId");
            str2 = null;
        } else {
            str2 = str4;
        }
        HawkeyeReporterProvider.reportPairingFail$default(hawkeyeReporterProvider, str, str2, message, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPairingScanTimedOut() {
        String str;
        String str2;
        this._uiStateLiveData.setValue(UiState.BluetoothScanningTimedOut.INSTANCE);
        HawkeyeReporterProvider hawkeyeReporterProvider = this.hawkeyeReporterProvider;
        String str3 = this.deviceVid;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
            str = null;
        } else {
            str = str3;
        }
        String str4 = this.guestId;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestId");
            str2 = null;
        } else {
            str2 = str4;
        }
        HawkeyeReporterProvider.reportPairingFail$default(hawkeyeReporterProvider, str, str2, "BluetoothScanningTimedOut", false, 8, null);
    }

    public final void onBackPressed() {
        Job job;
        Job job2 = this.pairingJob;
        if (job2 == null || !job2.isActive() || (job = this.pairingJob) == null) {
            return;
        }
        Job.DefaultImpls.cancel$default(job, null, 1, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$retryScanAndPair$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyePairingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingViewModel$retryScanAndPair$1", f = "HawkeyePairingViewModel.kt", i = {}, l = {324}, m = "invokeSuspend", n = {}, s = {})
    static final class C13881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C13881(Continuation<? super C13881> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HawkeyePairingViewModel.this.new C13881(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(10L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HawkeyePairingViewModel.this.pairDevice();
            return Unit.INSTANCE;
        }
    }

    public final void retryScanAndPair() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C13881(null), 3, null);
    }
}
