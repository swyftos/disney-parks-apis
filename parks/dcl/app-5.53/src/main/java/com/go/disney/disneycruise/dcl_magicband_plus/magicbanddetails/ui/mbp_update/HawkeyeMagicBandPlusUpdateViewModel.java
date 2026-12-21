package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.hawkeye.headless.agt.HandshakeStage;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBatteryStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeConnectionRetryStrategyType;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.disney.wdpro.hawkeye.headless.ble.gatt.BleGattConnectionState;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResultKt;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.HawkeyeContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeConfiguration$HawkeyeMediaTypeConfiguration;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContent;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeSoftwareUpdateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.eventmodule.HawkeyeReporterProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase.GetFirmwareImageUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase.HawkeyeConnectToRetryUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.result.ResultExtKt;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeFindDeviceForVidUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.content.HawkeyeMbpFirmwareUpdateScreenStateContentFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeBatteryLevelInfo;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeFourStepLoaderStep;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeMbpUpdateScreenState;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeReadingBatteryException;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeThreeStepLoaderStep;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeUpdateScreenStateConfig;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeUpdateTypeWithLoaderStep;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.InitialProblemType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 x2\u00020\u0001:\u0001xBe\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u00109\u001a\u00020:2\u0006\u0010'\u001a\u00020(J\u0010\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020=H\u0002J\b\u0010>\u001a\u00020:H\u0002J\b\u0010?\u001a\u00020@H\u0002J\u0016\u0010A\u001a\u00020:2\u0006\u0010B\u001a\u00020CH\u0082@¢\u0006\u0002\u0010DJ\u0012\u0010E\u001a\u00020:2\b\b\u0002\u0010F\u001a\u00020GH\u0002J\u0016\u0010H\u001a\u00020:2\u0006\u0010I\u001a\u00020JH\u0082@¢\u0006\u0002\u0010KJ\u001a\u0010L\u001a\u0004\u0018\u00010M2\u0006\u0010N\u001a\u00020G2\u0006\u0010I\u001a\u00020JH\u0002J\u0016\u0010O\u001a\u00020:2\u0006\u0010P\u001a\u00020QH\u0082@¢\u0006\u0002\u0010RJ\u001a\u0010S\u001a\u0004\u0018\u00010M2\u0006\u0010N\u001a\u00020G2\u0006\u0010T\u001a\u00020QH\u0002J$\u0010U\u001a\u00020:2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010W2\b\b\u0002\u0010<\u001a\u00020XH\u0082@¢\u0006\u0002\u0010YJ1\u0010Z\u001a\u00020:2!\u0010[\u001a\u001d\u0012\u0013\u0012\u00110]¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(`\u0012\u0004\u0012\u00020:0\\H\u0082@¢\u0006\u0002\u0010aJ\u000e\u0010b\u001a\u00020WH\u0082@¢\u0006\u0002\u0010cJ*\u0010e\u001a\u00020:2\b\b\u0002\u0010N\u001a\u00020G2\u0006\u0010<\u001a\u00020X2\u000e\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010M0gH\u0002J3\u0010h\u001a\u00020:2\u0006\u0010<\u001a\u00020X2\u001c\u0010i\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0j\u0012\u0006\u0012\u0004\u0018\u00010k0\\H\u0002¢\u0006\u0002\u0010lJ\u0010\u0010m\u001a\u00020:2\u0006\u0010<\u001a\u00020XH\u0002J\b\u0010n\u001a\u00020:H\u0002J\u000e\u0010o\u001a\u00020:H\u0082@¢\u0006\u0002\u0010cJ\u0016\u0010p\u001a\u00020:2\u0006\u0010q\u001a\u00020MH\u0082@¢\u0006\u0002\u0010rJ\b\u0010s\u001a\u00020:H\u0002J\b\u0010t\u001a\u00020:H\u0002J\b\u0010u\u001a\u00020:H\u0002J\b\u0010v\u001a\u00020wH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001a¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006y"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMagicBandPlusUpdateViewModel;", "Landroidx/lifecycle/ViewModel;", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "headless", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "firmwareImageUseCase", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/GetFirmwareImageUseCase;", "connectWithRetry", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/HawkeyeConnectToRetryUseCase;", "uploadNewMbpThemeAssets", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeUploadNewMbpThemeToBandUseCase;", "findDeviceForVid", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeFindDeviceForVidUseCase;", "mbpConfigurationRepository", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/HawkeyeContentRepository;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeConfiguration$HawkeyeMediaTypeConfiguration$MagicBandPlus;", "screenContentRepository", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent;", "hawkeyeReporterProvider", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider;", "analytics", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "<init>", "(Lcom/disney/wdpro/analytics/CrashHelper;Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/GetFirmwareImageUseCase;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/HawkeyeConnectToRetryUseCase;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeUploadNewMbpThemeToBandUseCase;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeFindDeviceForVidUseCase;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/HawkeyeContentRepository;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/HawkeyeContentRepository;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;)V", "_screenState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;", "screenState", "Landroidx/lifecycle/LiveData;", "getScreenState", "()Landroidx/lifecycle/LiveData;", "_updateStepState", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeFourStepLoaderStep;", "updateStepState", "getUpdateStepState", "()Landroidx/lifecycle/MutableLiveData;", "mbpHub", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "updateConfiguration", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateScreenParams;", "screenContent", "magicBandPlusConfig", "updateScreenContentFactory", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/content/HawkeyeMbpFirmwareUpdateScreenStateContentFactory;", "firmwareUpdateStateMachine", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareUpdateStateMachine;", "assetUpdateStateMachine", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeAssetUpdateStateMachine;", "firmwareAndAssetUpdateStateMachine", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareAndAssetUpdateStateMachine;", "updateJob", "Lkotlinx/coroutines/Job;", "takingTooLongJob", "reconnectionTimeout", "wholeProcessTimeoutJob", "reconnectionJob", "initialize", "", "subscribeToStateMachine", "updateType", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;", "onInstallClicked", "getUpdateInformation", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider$HawkeyeOTAUpdateReportingInformation;", "emitScreenContentStateForAssetUpdateState", "assetUpdateState", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeAssetUpdateState;", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeAssetUpdateState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitAssetUpdateInProgress", "isTakingTooLong", "", "emitScreenContentStateForFirmwareUpdateState", "firmwareUpdateState", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareUpdateState;", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareUpdateState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFirmwareUpdateFourStepLoaderStep", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;", "showTakingTooLong", "emitScreenContentStateForFirmwareAndAssetUpdate", "firmwareAndAssetUpdateState", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareAndAssetUpdateState;", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareAndAssetUpdateState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLoaderStepForAssetAndFirmwareUpdateState", "state", "emitUpdateNotStarted", "initialProblemType", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/InitialProblemType;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeSoftwareUpdateType;", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/InitialProblemType;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeSoftwareUpdateType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkCurrentBatteryLevel", "onBatteryLevelObtained", "Lkotlin/Function1;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeBatteryLevelInfo;", "Lkotlin/ParameterName;", AppMeasurementSdk.ConditionalUserProperty.NAME, "batteryLevelInfo", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkForConnectionFailure", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "previousLoaderStep", "emitFourStepLoaderUpdateStartedScreenContentState", "fourStepUpdateTypeLoaderProvider", "Lkotlin/Function0;", "startTakingTooLongCountdown", "onTakingTooLong", "Lkotlin/coroutines/Continuation;", "", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeSoftwareUpdateType;Lkotlin/jvm/functions/Function1;)V", "startWholeProcessTimeout", "resetJobs", "emitTroubleshootGuide", "emitUpdateCompleteScreenContentState", "updateTypeWithLoaderStep", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findBandAction", "emitFindingTheMagicBandState", "troubleshootGuideLink", "getGeneralError", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$GeneralErrorState;", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusUpdateViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusUpdateViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMagicBandPlusUpdateViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,747:1\n1#2:748\n*E\n"})
public final class HawkeyeMagicBandPlusUpdateViewModel extends ViewModel {
    private MutableLiveData<HawkeyeMbpUpdateScreenState> _screenState;
    private MutableLiveData<HawkeyeFourStepLoaderStep> _updateStepState;
    private final ManagementOptionsAnalytics analytics;
    private final HawkeyeAssetUpdateStateMachine assetUpdateStateMachine;
    private final CrashHelper crashHelper;
    private final HawkeyeFindDeviceForVidUseCase findDeviceForVid;
    private final HawkeyeFirmwareAndAssetUpdateStateMachine firmwareAndAssetUpdateStateMachine;
    private final HawkeyeFirmwareUpdateStateMachine firmwareUpdateStateMachine;
    private final HawkeyeReporterProvider hawkeyeReporterProvider;
    private final HawkeyeHeadless headless;
    private HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus magicBandPlusConfig;
    private final HawkeyeContentRepository<HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus> mbpConfigurationRepository;
    private MagicBandPlusHub mbpHub;
    private HawkeyeUpdateTypeWithLoaderStep previousLoaderStep;
    private Job reconnectionJob;
    private Job reconnectionTimeout;
    private HawkeyeMbpUpdateContent screenContent;
    private final HawkeyeContentRepository<HawkeyeMbpUpdateContent> screenContentRepository;
    private final LiveData<HawkeyeMbpUpdateScreenState> screenState;
    private Job takingTooLongJob;
    private HawkeyeUpdateScreenParams updateConfiguration;
    private Job updateJob;
    private HawkeyeMbpFirmwareUpdateScreenStateContentFactory updateScreenContentFactory;
    private final MutableLiveData<HawkeyeFourStepLoaderStep> updateStepState;
    private Job wholeProcessTimeoutJob;

    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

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
            try {
                iArr[HawkeyeAssetUpdateState.FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[HawkeyeFirmwareUpdateState.values().length];
            try {
                iArr2[HawkeyeFirmwareUpdateState.NOT_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[HawkeyeFirmwareUpdateState.IMAGE_DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[HawkeyeFirmwareUpdateState.UPLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[HawkeyeFirmwareUpdateState.APPLYING.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[HawkeyeFirmwareUpdateState.RECONNECTING.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[HawkeyeFirmwareUpdateState.SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[HawkeyeFirmwareUpdateState.FAILURE.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[HawkeyeFirmwareUpdateState.DOWNLOAD_FAILURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[HawkeyeFirmwareUpdateState.RECONNECTION_FAILURE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[HawkeyeFirmwareAndAssetUpdateState.values().length];
            try {
                iArr3[HawkeyeFirmwareAndAssetUpdateState.NOT_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[HawkeyeFirmwareAndAssetUpdateState.DOWNLOADING_FIRMWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[HawkeyeFirmwareAndAssetUpdateState.INSTALLING_ASSETS.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[HawkeyeFirmwareAndAssetUpdateState.UPLOADING_FIRMWARE.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[HawkeyeFirmwareAndAssetUpdateState.APPLYING_FIRMWARE.ordinal()] = 5;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[HawkeyeFirmwareAndAssetUpdateState.RECONNECTING.ordinal()] = 6;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[HawkeyeFirmwareAndAssetUpdateState.SUCCESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[HawkeyeFirmwareAndAssetUpdateState.FAILURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[HawkeyeFirmwareAndAssetUpdateState.DOWNLOAD_FAILURE.ordinal()] = 9;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[HawkeyeFirmwareAndAssetUpdateState.RECONNECTION_FAILURE.ordinal()] = 10;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$checkCurrentBatteryLevel$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {0, 0, 0}, l = {542}, m = "checkCurrentBatteryLevel", n = {"this", "onBatteryLevelObtained", "batteryThreshold"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeMagicBandPlusUpdateViewModel.this.checkCurrentBatteryLevel(null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$checkForConnectionFailure$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {0}, l = {558, 559}, m = "checkForConnectionFailure", n = {"this"}, s = {"L$0"})
    static final class C05721 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05721(Continuation<? super C05721> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeMagicBandPlusUpdateViewModel.this.checkForConnectionFailure(this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitScreenContentStateForAssetUpdateState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {1, 2, 3}, l = {251, 259, 266, 272}, m = "emitScreenContentStateForAssetUpdateState", n = {"this", "this", "this"}, s = {"L$0", "L$0", "L$0"})
    static final class C05741 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C05741(Continuation<? super C05741> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeMagicBandPlusUpdateViewModel.this.emitScreenContentStateForAssetUpdateState(null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitScreenContentStateForFirmwareAndAssetUpdate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {1, 2, 3}, l = {397, 419, 427, 427, 431, 434}, m = "emitScreenContentStateForFirmwareAndAssetUpdate", n = {"this", "this", "this"}, s = {"L$0", "L$0", "L$0"})
    static final class C05751 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05751(Continuation<? super C05751> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeMagicBandPlusUpdateViewModel.this.emitScreenContentStateForFirmwareAndAssetUpdate(null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitScreenContentStateForFirmwareUpdateState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {1, 2, 3, 4, 5}, l = {308, 331, 340, 339, 346, 353}, m = "emitScreenContentStateForFirmwareUpdateState", n = {"this", "this", "this", "this", "this"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0"})
    static final class C05761 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05761(Continuation<? super C05761> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeMagicBandPlusUpdateViewModel.this.emitScreenContentStateForFirmwareUpdateState(null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitTroubleshootGuide$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {659, 659}, m = "emitTroubleshootGuide", n = {}, s = {})
    static final class C05781 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05781(Continuation<? super C05781> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeMagicBandPlusUpdateViewModel.this.emitTroubleshootGuide(this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitUpdateCompleteScreenContentState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {0, 0}, l = {668}, m = "emitUpdateCompleteScreenContentState", n = {"this", "updateTypeWithLoaderStep"}, s = {"L$0", "L$1"})
    static final class C05791 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C05791(Continuation<? super C05791> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeMagicBandPlusUpdateViewModel.this.emitUpdateCompleteScreenContentState(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void troubleshootGuideLink() {
    }

    @Inject
    public HawkeyeMagicBandPlusUpdateViewModel(CrashHelper crashHelper, HawkeyeHeadless hawkeyeHeadless, GetFirmwareImageUseCase getFirmwareImageUseCase, HawkeyeConnectToRetryUseCase hawkeyeConnectToRetryUseCase, HawkeyeUploadNewMbpThemeToBandUseCase hawkeyeUploadNewMbpThemeToBandUseCase, HawkeyeFindDeviceForVidUseCase hawkeyeFindDeviceForVidUseCase, HawkeyeContentRepository<HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus> hawkeyeContentRepository, HawkeyeContentRepository<HawkeyeMbpUpdateContent> hawkeyeContentRepository2, HawkeyeReporterProvider hawkeyeReporterProvider, ManagementOptionsAnalytics managementOptionsAnalytics) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(hawkeyeHeadless, "headless");
        Intrinsics.checkNotNullParameter(getFirmwareImageUseCase, "firmwareImageUseCase");
        Intrinsics.checkNotNullParameter(hawkeyeConnectToRetryUseCase, "connectWithRetry");
        Intrinsics.checkNotNullParameter(hawkeyeUploadNewMbpThemeToBandUseCase, "uploadNewMbpThemeAssets");
        Intrinsics.checkNotNullParameter(hawkeyeFindDeviceForVidUseCase, "findDeviceForVid");
        Intrinsics.checkNotNullParameter(hawkeyeContentRepository, "mbpConfigurationRepository");
        Intrinsics.checkNotNullParameter(hawkeyeContentRepository2, "screenContentRepository");
        Intrinsics.checkNotNullParameter(hawkeyeReporterProvider, "hawkeyeReporterProvider");
        Intrinsics.checkNotNullParameter(managementOptionsAnalytics, "analytics");
        this.crashHelper = crashHelper;
        this.headless = hawkeyeHeadless;
        this.findDeviceForVid = hawkeyeFindDeviceForVidUseCase;
        this.mbpConfigurationRepository = hawkeyeContentRepository;
        this.screenContentRepository = hawkeyeContentRepository2;
        this.hawkeyeReporterProvider = hawkeyeReporterProvider;
        this.analytics = managementOptionsAnalytics;
        MutableLiveData<HawkeyeMbpUpdateScreenState> mutableLiveData = new MutableLiveData<>();
        this._screenState = mutableLiveData;
        this.screenState = mutableLiveData;
        MutableLiveData<HawkeyeFourStepLoaderStep> mutableLiveData2 = new MutableLiveData<>();
        this._updateStepState = mutableLiveData2;
        this.updateStepState = mutableLiveData2;
        this.firmwareUpdateStateMachine = new HawkeyeFirmwareUpdateStateMachineImpl(hawkeyeHeadless, getFirmwareImageUseCase, hawkeyeConnectToRetryUseCase);
        this.assetUpdateStateMachine = new HawkeyeAssetUpdateStateMachineImpl(hawkeyeUploadNewMbpThemeToBandUseCase, crashHelper);
        this.firmwareAndAssetUpdateStateMachine = new HawkeyeFirmwareAndAssetUpdateStateMachineImpl(hawkeyeUploadNewMbpThemeToBandUseCase, getFirmwareImageUseCase, hawkeyeHeadless, crashHelper, hawkeyeConnectToRetryUseCase);
    }

    public final LiveData<HawkeyeMbpUpdateScreenState> getScreenState() {
        return this.screenState;
    }

    public final MutableLiveData<HawkeyeFourStepLoaderStep> getUpdateStepState() {
        return this.updateStepState;
    }

    public final void initialize(HawkeyeUpdateScreenParams updateConfiguration) {
        Intrinsics.checkNotNullParameter(updateConfiguration, "updateConfiguration");
        this.updateConfiguration = updateConfiguration;
        this.screenContent = (HawkeyeMbpUpdateContent) ResultKt.getDataOrReportCrashAndNull(this.screenContentRepository.getContent(updateConfiguration.getAssets(), updateConfiguration.getConfiguration()), this.crashHelper);
        this.magicBandPlusConfig = (HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus) ResultKt.getDataOrReportCrashAndNull(this.mbpConfigurationRepository.getContent(updateConfiguration.getAssets(), updateConfiguration.getConfiguration()), this.crashHelper);
        this.updateScreenContentFactory = new HawkeyeMbpFirmwareUpdateScreenStateContentFactory(this.screenContentRepository, this.crashHelper, updateConfiguration.getAssets(), updateConfiguration.getConfiguration());
        this._screenState.setValue(new HawkeyeMbpUpdateScreenState.Loading(new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null)));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C05811(updateConfiguration, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$initialize$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {0}, l = {126, 129}, m = "invokeSuspend", n = {"$this$viewModelScope"}, s = {"L$0"})
    @Instrumented
    static final class C05811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ HawkeyeUpdateScreenParams $updateConfiguration;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05811(HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams, Continuation<? super C05811> continuation) {
            super(2, continuation);
            this.$updateConfiguration = hawkeyeUpdateScreenParams;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05811 c05811 = HawkeyeMagicBandPlusUpdateViewModel.this.new C05811(this.$updateConfiguration, continuation);
            c05811.L$0 = obj;
            return c05811;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:24:0x0093  */
        /* JADX WARN: Code duplicated, block: B:25:0x00dd  */
        /* JADX WARN: Instruction removed from duplicated block: B:24:0x0093, please report this as an issue */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            CoroutineScope coroutineScope;
            HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel;
            HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams;
            Result.Success mAResult;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                HawkeyeHeadless hawkeyeHeadless = HawkeyeMagicBandPlusUpdateViewModel.this.headless;
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = hawkeyeHeadless.getPreviouslyBondedDevices(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                kotlin.ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hawkeyeUpdateScreenParams = (HawkeyeUpdateScreenParams) this.L$1;
                hawkeyeMagicBandPlusUpdateViewModel = (HawkeyeMagicBandPlusUpdateViewModel) this.L$0;
                kotlin.ResultKt.throwOnFailure(obj);
            }
            mAResult = ResultExtKt.toMAResult((HawkeyeResult) obj);
            if (mAResult instanceof Result.Success) {
                hawkeyeMagicBandPlusUpdateViewModel._screenState.setValue(hawkeyeMagicBandPlusUpdateViewModel.getGeneralError());
            } else {
                Result.Success success = mAResult;
                hawkeyeMagicBandPlusUpdateViewModel.mbpHub = (MagicBandPlusHub) success.getData();
                hawkeyeMagicBandPlusUpdateViewModel.subscribeToStateMachine(hawkeyeUpdateScreenParams.getUpdateType());
                LogInstrumentation.d("HawkeyeMagicBandPlusUpdateViewModel", "connect:: Success::" + mAResult + " Data:: " + success.getData());
                hawkeyeMagicBandPlusUpdateViewModel._screenState.setValue(new HawkeyeMbpUpdateScreenState.ConnectionSuccessState(new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null)));
            }
            return Unit.INSTANCE;
            CoroutineScope coroutineScope2 = coroutineScope;
            Result.Success mAResult2 = ResultExtKt.toMAResult((HawkeyeResult) obj);
            if (mAResult2 instanceof Result.Success) {
                HawkeyeDevice hawkeyeDeviceInvoke = HawkeyeMagicBandPlusUpdateViewModel.this.findDeviceForVid.invoke(this.$updateConfiguration.getVid(), (List) mAResult2.getData());
                if (hawkeyeDeviceInvoke != null) {
                    HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel2 = HawkeyeMagicBandPlusUpdateViewModel.this;
                    HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams2 = this.$updateConfiguration;
                    HawkeyeHeadless hawkeyeHeadless2 = hawkeyeMagicBandPlusUpdateViewModel2.headless;
                    this.L$0 = hawkeyeMagicBandPlusUpdateViewModel2;
                    this.L$1 = hawkeyeUpdateScreenParams2;
                    this.label = 2;
                    Object objConnect$default = HawkeyeHeadless.DefaultImpls.connect$default(hawkeyeHeadless2, coroutineScope2, hawkeyeDeviceInvoke, 10000L, (HawkeyeConnectionRetryStrategyType) null, this, 8, (Object) null);
                    if (objConnect$default != coroutine_suspended) {
                        obj = objConnect$default;
                        hawkeyeMagicBandPlusUpdateViewModel = hawkeyeMagicBandPlusUpdateViewModel2;
                        hawkeyeUpdateScreenParams = hawkeyeUpdateScreenParams2;
                        mAResult = ResultExtKt.toMAResult((HawkeyeResult) obj);
                        if (mAResult instanceof Result.Success) {
                            hawkeyeMagicBandPlusUpdateViewModel._screenState.setValue(hawkeyeMagicBandPlusUpdateViewModel.getGeneralError());
                        } else {
                            Result.Success success2 = mAResult;
                            hawkeyeMagicBandPlusUpdateViewModel.mbpHub = (MagicBandPlusHub) success2.getData();
                            hawkeyeMagicBandPlusUpdateViewModel.subscribeToStateMachine(hawkeyeUpdateScreenParams.getUpdateType());
                            LogInstrumentation.d("HawkeyeMagicBandPlusUpdateViewModel", "connect:: Success::" + mAResult + " Data:: " + success2.getData());
                            hawkeyeMagicBandPlusUpdateViewModel._screenState.setValue(new HawkeyeMbpUpdateScreenState.ConnectionSuccessState(new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null)));
                        }
                    }
                    return coroutine_suspended;
                }
            } else if (mAResult2 instanceof Result.Failure) {
                HawkeyeMagicBandPlusUpdateViewModel.this._screenState.setValue(HawkeyeMagicBandPlusUpdateViewModel.this.getGeneralError());
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void subscribeToStateMachine(HawkeyeUpdateType updateType) {
        if (updateType instanceof HawkeyeUpdateType.AssetUpdate) {
            FlowKt.launchIn(FlowKt.onEach(this.assetUpdateStateMachine.getCurrentState(), new C05831(this)), ViewModelKt.getViewModelScope(this));
            return;
        }
        if (updateType instanceof HawkeyeUpdateType.FirmwareUpdate) {
            FlowKt.launchIn(FlowKt.onEach(this.firmwareUpdateStateMachine.getCurrentState(), new AnonymousClass2(this)), ViewModelKt.getViewModelScope(this));
        } else if (updateType instanceof HawkeyeUpdateType.AssetAndFirmwareUpdate) {
            FlowKt.launchIn(FlowKt.onEach(this.firmwareAndAssetUpdateStateMachine.getCurrentStateFlow(), new C05843(this)), ViewModelKt.getViewModelScope(this));
        } else {
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$subscribeToStateMachine$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    /* synthetic */ class C05831 extends FunctionReferenceImpl implements Function2<HawkeyeAssetUpdateState, Continuation<? super Unit>, Object>, SuspendFunction {
        C05831(Object obj) {
            super(2, obj, HawkeyeMagicBandPlusUpdateViewModel.class, "emitScreenContentStateForAssetUpdateState", "emitScreenContentStateForAssetUpdateState(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeAssetUpdateState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(HawkeyeAssetUpdateState hawkeyeAssetUpdateState, Continuation<? super Unit> continuation) {
            return ((HawkeyeMagicBandPlusUpdateViewModel) ((CallableReference) this).receiver).emitScreenContentStateForAssetUpdateState(hawkeyeAssetUpdateState, continuation);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$subscribeToStateMachine$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<HawkeyeFirmwareUpdateState, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, HawkeyeMagicBandPlusUpdateViewModel.class, "emitScreenContentStateForFirmwareUpdateState", "emitScreenContentStateForFirmwareUpdateState(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareUpdateState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(HawkeyeFirmwareUpdateState hawkeyeFirmwareUpdateState, Continuation<? super Unit> continuation) {
            return ((HawkeyeMagicBandPlusUpdateViewModel) ((CallableReference) this).receiver).emitScreenContentStateForFirmwareUpdateState(hawkeyeFirmwareUpdateState, continuation);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$subscribeToStateMachine$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    /* synthetic */ class C05843 extends FunctionReferenceImpl implements Function2<HawkeyeFirmwareAndAssetUpdateState, Continuation<? super Unit>, Object>, SuspendFunction {
        C05843(Object obj) {
            super(2, obj, HawkeyeMagicBandPlusUpdateViewModel.class, "emitScreenContentStateForFirmwareAndAssetUpdate", "emitScreenContentStateForFirmwareAndAssetUpdate(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareAndAssetUpdateState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(HawkeyeFirmwareAndAssetUpdateState hawkeyeFirmwareAndAssetUpdateState, Continuation<? super Unit> continuation) {
            return ((HawkeyeMagicBandPlusUpdateViewModel) ((CallableReference) this).receiver).emitScreenContentStateForFirmwareAndAssetUpdate(hawkeyeFirmwareAndAssetUpdateState, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInstallClicked() {
        if (this.updateConfiguration == null) {
            this.crashHelper.recordHandledException(new IllegalStateException("Installation button was clicked before initializing the view model"));
        } else {
            this.analytics.trackDownloadAndInstallAction();
            this.updateJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C05821(null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$onInstallClicked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$onInstallClicked$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {190, 197, 204, 214}, m = "invokeSuspend", n = {}, s = {})
    static final class C05821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C05821(Continuation<? super C05821> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HawkeyeMagicBandPlusUpdateViewModel.this.new C05821(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00cb, code lost:
        
            if (r1.start(r2, r0, r14) == r6) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0118, code lost:
        
            if (r0.start(r2, r7, r4, r1, r14) == r6) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x015b, code lost:
        
            if (r3.start(r1, (com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeUpdateType.AssetAndFirmwareUpdate) r0, r0, r14) == r6) goto L54;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object deviceStatus;
            HawkeyeReporterProvider hawkeyeReporterProvider;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                HawkeyeReporterProvider hawkeyeReporterProvider2 = HawkeyeMagicBandPlusUpdateViewModel.this.hawkeyeReporterProvider;
                HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams = HawkeyeMagicBandPlusUpdateViewModel.this.updateConfiguration;
                if (hawkeyeUpdateScreenParams == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                    hawkeyeUpdateScreenParams = null;
                }
                String vid = hawkeyeUpdateScreenParams.getVid();
                HawkeyeHeadless hawkeyeHeadless = HawkeyeMagicBandPlusUpdateViewModel.this.headless;
                MagicBandPlusHub magicBandPlusHub = HawkeyeMagicBandPlusUpdateViewModel.this.mbpHub;
                if (magicBandPlusHub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                    magicBandPlusHub = null;
                }
                this.L$0 = hawkeyeReporterProvider2;
                this.L$1 = vid;
                this.label = 1;
                deviceStatus = hawkeyeHeadless.getDeviceStatus(magicBandPlusHub, this);
                if (deviceStatus != coroutine_suspended) {
                    hawkeyeReporterProvider = hawkeyeReporterProvider2;
                    str = vid;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                str = (String) this.L$1;
                HawkeyeReporterProvider hawkeyeReporterProvider3 = (HawkeyeReporterProvider) this.L$0;
                kotlin.ResultKt.throwOnFailure(obj);
                hawkeyeReporterProvider = hawkeyeReporterProvider3;
                deviceStatus = obj;
            } else {
                if (i != 2 && i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            hawkeyeReporterProvider.reportOTAStart(str, (HawkeyePeripheralDeviceStatus) HawkeyeResultKt.getData((HawkeyeResult) deviceStatus), HawkeyeMagicBandPlusUpdateViewModel.this.getUpdateInformation());
            HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams2 = HawkeyeMagicBandPlusUpdateViewModel.this.updateConfiguration;
            if (hawkeyeUpdateScreenParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                hawkeyeUpdateScreenParams2 = null;
            }
            HawkeyeUpdateType updateType = hawkeyeUpdateScreenParams2.getUpdateType();
            if (updateType instanceof HawkeyeUpdateType.AssetUpdate) {
                HawkeyeMagicBandPlusUpdateViewModel.this.analytics.trackAssetUpdateMagicBandState();
                HawkeyeMagicBandPlusUpdateViewModel.this.analytics.trackDownloadUpdate33Action();
                HawkeyeAssetUpdateStateMachine hawkeyeAssetUpdateStateMachine = HawkeyeMagicBandPlusUpdateViewModel.this.assetUpdateStateMachine;
                MagicBandPlusHub magicBandPlusHub2 = HawkeyeMagicBandPlusUpdateViewModel.this.mbpHub;
                if (magicBandPlusHub2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                    magicBandPlusHub2 = null;
                }
                HawkeyeMbpAssetUpdateConfig config = ((HawkeyeUpdateType.AssetUpdate) updateType).getConfig();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
            } else {
                if (updateType instanceof HawkeyeUpdateType.FirmwareUpdate) {
                    HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus magicBandPlus = HawkeyeMagicBandPlusUpdateViewModel.this.magicBandPlusConfig;
                    if (magicBandPlus != null) {
                        HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel = HawkeyeMagicBandPlusUpdateViewModel.this;
                        hawkeyeMagicBandPlusUpdateViewModel.analytics.trackFirmwareUpdateMagicBandState();
                        HawkeyeFirmwareUpdateStateMachine hawkeyeFirmwareUpdateStateMachine = hawkeyeMagicBandPlusUpdateViewModel.firmwareUpdateStateMachine;
                        MagicBandPlusHub magicBandPlusHub3 = hawkeyeMagicBandPlusUpdateViewModel.mbpHub;
                        if (magicBandPlusHub3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                            magicBandPlusHub3 = null;
                        }
                        HawkeyeUpdateType.FirmwareUpdate firmwareUpdate = (HawkeyeUpdateType.FirmwareUpdate) updateType;
                        String firmwareVersion = firmwareUpdate.getConfig().getFirmwareVersion();
                        String firmwareFileUrl = firmwareUpdate.getConfig().getFirmwareFileUrl();
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 3;
                    } else {
                        HawkeyeMagicBandPlusUpdateViewModel.this.crashHelper.recordHandledException(new NullPointerException("the MB+ config was null"));
                    }
                    return Unit.INSTANCE;
                }
                if (updateType instanceof HawkeyeUpdateType.AssetAndFirmwareUpdate) {
                    HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus magicBandPlus2 = HawkeyeMagicBandPlusUpdateViewModel.this.magicBandPlusConfig;
                    if (magicBandPlus2 != null) {
                        HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel2 = HawkeyeMagicBandPlusUpdateViewModel.this;
                        hawkeyeMagicBandPlusUpdateViewModel2.analytics.trackFirmwareUpdateMagicBandState();
                        HawkeyeFirmwareAndAssetUpdateStateMachine hawkeyeFirmwareAndAssetUpdateStateMachine = hawkeyeMagicBandPlusUpdateViewModel2.firmwareAndAssetUpdateStateMachine;
                        MagicBandPlusHub magicBandPlusHub4 = hawkeyeMagicBandPlusUpdateViewModel2.mbpHub;
                        if (magicBandPlusHub4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                            magicBandPlusHub4 = null;
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 4;
                    } else {
                        HawkeyeMagicBandPlusUpdateViewModel.this.crashHelper.recordHandledException(new NullPointerException("the MB+ config was null"));
                    }
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HawkeyeReporterProvider.HawkeyeOTAUpdateReportingInformation getUpdateInformation() {
        HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams = this.updateConfiguration;
        if (hawkeyeUpdateScreenParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
            hawkeyeUpdateScreenParams = null;
        }
        HawkeyeUpdateType updateType = hawkeyeUpdateScreenParams.getUpdateType();
        if (updateType instanceof HawkeyeUpdateType.AssetAndFirmwareUpdate) {
            HawkeyeUpdateType.AssetAndFirmwareUpdate assetAndFirmwareUpdate = (HawkeyeUpdateType.AssetAndFirmwareUpdate) updateType;
            return new HawkeyeReporterProvider.HawkeyeOTAUpdateReportingInformation(assetAndFirmwareUpdate.getAssetConfig().getNewAssetVersion(), assetAndFirmwareUpdate.getFirmwareConfig().getFirmwareVersion(), HawkeyeReporterProvider.HawkeyeOTAUpdateReportingInformation.UpdateType.FIRMWARE_ASSET);
        }
        if (updateType instanceof HawkeyeUpdateType.AssetUpdate) {
            return new HawkeyeReporterProvider.HawkeyeOTAUpdateReportingInformation(((HawkeyeUpdateType.AssetUpdate) updateType).getConfig().getNewAssetVersion(), null, HawkeyeReporterProvider.HawkeyeOTAUpdateReportingInformation.UpdateType.ASSET);
        }
        if (updateType instanceof HawkeyeUpdateType.FirmwareUpdate) {
            return new HawkeyeReporterProvider.HawkeyeOTAUpdateReportingInformation(((HawkeyeUpdateType.FirmwareUpdate) updateType).getConfig().getFirmwareVersion(), null, HawkeyeReporterProvider.HawkeyeOTAUpdateReportingInformation.UpdateType.FIRMWARE);
        }
        return new HawkeyeReporterProvider.HawkeyeOTAUpdateReportingInformation(null, null, HawkeyeReporterProvider.HawkeyeOTAUpdateReportingInformation.UpdateType.NONE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        if (emitUpdateNotStarted(r9, r10, r4) == r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a0, code lost:
    
        if (emitUpdateCompleteScreenContentState(r9, r4) == r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00fd, code lost:
    
        if (emitUpdateNotStarted$default(r8, null, r3, r4, 1, null) == r0) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emitScreenContentStateForAssetUpdateState(HawkeyeAssetUpdateState hawkeyeAssetUpdateState, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C05741 c05741;
        HawkeyeReporterProvider hawkeyeReporterProvider;
        HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel;
        String str;
        if (continuation instanceof C05741) {
            c05741 = (C05741) continuation;
            int i = c05741.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05741.label = i - Integer.MIN_VALUE;
            } else {
                c05741 = new C05741(continuation);
            }
        } else {
            c05741 = new C05741(continuation);
        }
        C05741 c05742 = c05741;
        Object obj = c05742.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05742.label;
        if (i2 == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            int i3 = WhenMappings.$EnumSwitchMapping$0[hawkeyeAssetUpdateState.ordinal()];
            if (i3 == 1) {
                HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType = HawkeyeSoftwareUpdateType.ASSET;
                c05742.label = 1;
            } else if (i3 == 2) {
                this.analytics.trackDownloadUpdate67Action();
                hawkeyeReporterProvider = this.hawkeyeReporterProvider;
                HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams = this.updateConfiguration;
                if (hawkeyeUpdateScreenParams == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                    hawkeyeUpdateScreenParams = null;
                }
                String vid = hawkeyeUpdateScreenParams.getVid();
                HawkeyeHeadless hawkeyeHeadless = this.headless;
                MagicBandPlusHub magicBandPlusHub = this.mbpHub;
                if (magicBandPlusHub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                    magicBandPlusHub = null;
                }
                c05742.L$0 = this;
                c05742.L$1 = hawkeyeReporterProvider;
                c05742.L$2 = vid;
                c05742.label = 2;
                Object deviceStatus = hawkeyeHeadless.getDeviceStatus(magicBandPlusHub, c05742);
                if (deviceStatus != coroutine_suspended) {
                    hawkeyeMagicBandPlusUpdateViewModel = this;
                    str = vid;
                    obj = deviceStatus;
                    hawkeyeReporterProvider.reportOTAStart(str, (HawkeyePeripheralDeviceStatus) HawkeyeResultKt.getData((HawkeyeResult) obj), hawkeyeMagicBandPlusUpdateViewModel.getUpdateInformation());
                    emitAssetUpdateInProgress$default(hawkeyeMagicBandPlusUpdateViewModel, false, 1, null);
                }
            } else if (i3 == 3) {
                this.analytics.trackDownloadAssetUpdate100Action();
                HawkeyeUpdateTypeWithLoaderStep.AssetUpdate assetUpdate = new HawkeyeUpdateTypeWithLoaderStep.AssetUpdate(HawkeyeThreeStepLoaderStep.COMPLETE);
                c05742.L$0 = this;
                c05742.label = 3;
            } else {
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                InitialProblemType initialProblemType = InitialProblemType.GENERAL;
                HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType2 = HawkeyeSoftwareUpdateType.ASSET;
                c05742.L$0 = this;
                c05742.label = 4;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            kotlin.ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        if (i2 == 2) {
            str = (String) c05742.L$2;
            hawkeyeReporterProvider = (HawkeyeReporterProvider) c05742.L$1;
            hawkeyeMagicBandPlusUpdateViewModel = (HawkeyeMagicBandPlusUpdateViewModel) c05742.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
            hawkeyeReporterProvider.reportOTAStart(str, (HawkeyePeripheralDeviceStatus) HawkeyeResultKt.getData((HawkeyeResult) obj), hawkeyeMagicBandPlusUpdateViewModel.getUpdateInformation());
            emitAssetUpdateInProgress$default(hawkeyeMagicBandPlusUpdateViewModel, false, 1, null);
        } else if (i2 == 3) {
            this = (HawkeyeMagicBandPlusUpdateViewModel) c05742.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
            this.resetJobs();
        } else {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (HawkeyeMagicBandPlusUpdateViewModel) c05742.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
            this.resetJobs();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void emitAssetUpdateInProgress$default(HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel, boolean z, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 1) != 0) {
            z = false;
        }
        hawkeyeMagicBandPlusUpdateViewModel.emitAssetUpdateInProgress(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void emitAssetUpdateInProgress(boolean isTakingTooLong) throws NoWhenBranchMatchedException {
        Object generalError;
        HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams = this.updateConfiguration;
        if (hawkeyeUpdateScreenParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
            hawkeyeUpdateScreenParams = null;
        }
        HawkeyeUpdateScreenStateConfig.Started started = new HawkeyeUpdateScreenStateConfig.Started(hawkeyeUpdateScreenParams.getDisplayId(), isTakingTooLong, new HawkeyeUpdateTypeWithLoaderStep.AssetUpdate(HawkeyeThreeStepLoaderStep.INSTALLING));
        MutableLiveData<HawkeyeMbpUpdateScreenState> mutableLiveData = this._screenState;
        HawkeyeMbpFirmwareUpdateScreenStateContentFactory hawkeyeMbpFirmwareUpdateScreenStateContentFactory = this.updateScreenContentFactory;
        if (hawkeyeMbpFirmwareUpdateScreenStateContentFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateScreenContentFactory");
            hawkeyeMbpFirmwareUpdateScreenStateContentFactory = null;
        }
        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType = HawkeyeSoftwareUpdateType.ASSET;
        Result.Success screenContentFor = hawkeyeMbpFirmwareUpdateScreenStateContentFactory.getScreenContentFor(started, hawkeyeSoftwareUpdateType);
        if (screenContentFor instanceof Result.Success) {
            startTakingTooLongCountdown(hawkeyeSoftwareUpdateType, new C05731(null));
            startWholeProcessTimeout(hawkeyeSoftwareUpdateType);
            generalError = (HawkeyeMbpUpdateScreenState) screenContentFor.getData();
        } else {
            if (!(screenContentFor instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) screenContentFor).getException());
            generalError = getGeneralError();
        }
        mutableLiveData.setValue(generalError);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitAssetUpdateInProgress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitAssetUpdateInProgress$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C05731 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        C05731(Continuation<? super C05731> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HawkeyeMagicBandPlusUpdateViewModel.this.new C05731(continuation);
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                HawkeyeMagicBandPlusUpdateViewModel.this.emitAssetUpdateInProgress(true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
    
        if (emitTroubleshootGuide(r4) == r0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0094, code lost:
    
        if (emitUpdateNotStarted(r10, r11, r4) == r0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00de, code lost:
    
        if (emitUpdateCompleteScreenContentState(r10, r4) == r0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x011c, code lost:
    
        if (emitUpdateNotStarted$default(r9, null, r3, r4, 1, null) == r0) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emitScreenContentStateForFirmwareUpdateState(final HawkeyeFirmwareUpdateState hawkeyeFirmwareUpdateState, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C05761 c05761;
        HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel;
        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType;
        HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel2;
        if (continuation instanceof C05761) {
            c05761 = (C05761) continuation;
            int i = c05761.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05761.label = i - Integer.MIN_VALUE;
            } else {
                c05761 = new C05761(continuation);
            }
        } else {
            c05761 = new C05761(continuation);
        }
        C05761 c05762 = c05761;
        Object objCheckForConnectionFailure = c05762.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c05762.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
                switch (WhenMappings.$EnumSwitchMapping$1[hawkeyeFirmwareUpdateState.ordinal()]) {
                    case 1:
                        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType2 = HawkeyeSoftwareUpdateType.FIRMWARE;
                        c05762.label = 1;
                        break;
                    case 2:
                    case 3:
                    case 4:
                        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType3 = HawkeyeSoftwareUpdateType.FIRMWARE;
                        emitFourStepLoaderUpdateStartedScreenContentState$default(this, false, hawkeyeSoftwareUpdateType3, new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return HawkeyeMagicBandPlusUpdateViewModel.emitScreenContentStateForFirmwareUpdateState$lambda$0(this.f$0, hawkeyeFirmwareUpdateState);
                            }
                        }, 1, null);
                        startTakingTooLongCountdown(hawkeyeSoftwareUpdateType3, new C05773(null));
                        startWholeProcessTimeout(hawkeyeSoftwareUpdateType3);
                        return Unit.INSTANCE;
                    case 5:
                        Boxing.boxInt(DLog.d("*** Band is reconnecting", new Object[0]));
                        return Unit.INSTANCE;
                    case 6:
                        this.analytics.trackDownloadUpdate100Action();
                        MutableLiveData<HawkeyeFourStepLoaderStep> mutableLiveData = this._updateStepState;
                        HawkeyeFourStepLoaderStep hawkeyeFourStepLoaderStep = HawkeyeFourStepLoaderStep.COMPLETE;
                        mutableLiveData.setValue(hawkeyeFourStepLoaderStep);
                        HawkeyeUpdateTypeWithLoaderStep.FirmwareUpdate firmwareUpdate = new HawkeyeUpdateTypeWithLoaderStep.FirmwareUpdate(hawkeyeFourStepLoaderStep);
                        c05762.L$0 = this;
                        c05762.label = 2;
                        break;
                    case 7:
                        c05762.L$0 = this;
                        c05762.L$1 = this;
                        c05762.label = 3;
                        objCheckForConnectionFailure = checkForConnectionFailure(c05762);
                        if (objCheckForConnectionFailure != coroutine_suspended) {
                            hawkeyeMagicBandPlusUpdateViewModel = this;
                            hawkeyeSoftwareUpdateType = HawkeyeSoftwareUpdateType.FIRMWARE;
                            c05762.L$0 = hawkeyeMagicBandPlusUpdateViewModel;
                            c05762.L$1 = null;
                            c05762.label = 4;
                            if (this.emitUpdateNotStarted((InitialProblemType) objCheckForConnectionFailure, hawkeyeSoftwareUpdateType, c05762) != coroutine_suspended) {
                                hawkeyeMagicBandPlusUpdateViewModel2 = hawkeyeMagicBandPlusUpdateViewModel;
                                hawkeyeMagicBandPlusUpdateViewModel2.resetJobs();
                                return Unit.INSTANCE;
                            }
                        }
                        return coroutine_suspended;
                    case 8:
                        InitialProblemType initialProblemType = InitialProblemType.DOWNLOAD_ERROR;
                        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType4 = HawkeyeSoftwareUpdateType.FIRMWARE;
                        c05762.L$0 = this;
                        c05762.label = 5;
                        break;
                    case 9:
                        c05762.L$0 = this;
                        c05762.label = 6;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                break;
            case 1:
                kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
                return Unit.INSTANCE;
            case 2:
                this = (HawkeyeMagicBandPlusUpdateViewModel) c05762.L$0;
                kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
                this.resetJobs();
                return Unit.INSTANCE;
            case 3:
                this = (HawkeyeMagicBandPlusUpdateViewModel) c05762.L$1;
                hawkeyeMagicBandPlusUpdateViewModel = (HawkeyeMagicBandPlusUpdateViewModel) c05762.L$0;
                kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
                hawkeyeSoftwareUpdateType = HawkeyeSoftwareUpdateType.FIRMWARE;
                c05762.L$0 = hawkeyeMagicBandPlusUpdateViewModel;
                c05762.L$1 = null;
                c05762.label = 4;
                if (this.emitUpdateNotStarted((InitialProblemType) objCheckForConnectionFailure, hawkeyeSoftwareUpdateType, c05762) != coroutine_suspended) {
                    hawkeyeMagicBandPlusUpdateViewModel2 = hawkeyeMagicBandPlusUpdateViewModel;
                    hawkeyeMagicBandPlusUpdateViewModel2.resetJobs();
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            case 4:
                hawkeyeMagicBandPlusUpdateViewModel2 = (HawkeyeMagicBandPlusUpdateViewModel) c05762.L$0;
                kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
                hawkeyeMagicBandPlusUpdateViewModel2.resetJobs();
                return Unit.INSTANCE;
            case 5:
                this = (HawkeyeMagicBandPlusUpdateViewModel) c05762.L$0;
                kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
                this.resetJobs();
                return Unit.INSTANCE;
            case 6:
                this = (HawkeyeMagicBandPlusUpdateViewModel) c05762.L$0;
                kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
                this.resetJobs();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyeUpdateTypeWithLoaderStep emitScreenContentStateForFirmwareUpdateState$lambda$0(HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel, HawkeyeFirmwareUpdateState hawkeyeFirmwareUpdateState) {
        return hawkeyeMagicBandPlusUpdateViewModel.getFirmwareUpdateFourStepLoaderStep(false, hawkeyeFirmwareUpdateState);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitScreenContentStateForFirmwareUpdateState$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitScreenContentStateForFirmwareUpdateState$3", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C05773 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        C05773(Continuation<? super C05773> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HawkeyeMagicBandPlusUpdateViewModel.this.new C05773(continuation);
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.throwOnFailure(obj);
            final HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel = HawkeyeMagicBandPlusUpdateViewModel.this;
            hawkeyeMagicBandPlusUpdateViewModel.emitFourStepLoaderUpdateStartedScreenContentState(true, HawkeyeSoftwareUpdateType.FIRMWARE, new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitScreenContentStateForFirmwareUpdateState$3$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return HawkeyeMagicBandPlusUpdateViewModel.C05773.invokeSuspend$lambda$0(hawkeyeMagicBandPlusUpdateViewModel);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final HawkeyeUpdateTypeWithLoaderStep invokeSuspend$lambda$0(HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel) {
            return hawkeyeMagicBandPlusUpdateViewModel.getFirmwareUpdateFourStepLoaderStep(true, (HawkeyeFirmwareUpdateState) hawkeyeMagicBandPlusUpdateViewModel.firmwareUpdateStateMachine.getCurrentState().getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HawkeyeUpdateTypeWithLoaderStep getFirmwareUpdateFourStepLoaderStep(boolean showTakingTooLong, HawkeyeFirmwareUpdateState firmwareUpdateState) {
        HawkeyeFourStepLoaderStep hawkeyeFourStepLoaderStep;
        int i = WhenMappings.$EnumSwitchMapping$1[firmwareUpdateState.ordinal()];
        if (i == 2) {
            if (!showTakingTooLong) {
                this.analytics.trackDownloadUpdate25Action();
            }
            MutableLiveData<HawkeyeFourStepLoaderStep> mutableLiveData = this._updateStepState;
            hawkeyeFourStepLoaderStep = HawkeyeFourStepLoaderStep.DOWNLOADING;
            mutableLiveData.setValue(hawkeyeFourStepLoaderStep);
        } else if (i == 3) {
            if (!showTakingTooLong) {
                this.analytics.trackDownloadUpdate50Action();
            }
            MutableLiveData<HawkeyeFourStepLoaderStep> mutableLiveData2 = this._updateStepState;
            hawkeyeFourStepLoaderStep = HawkeyeFourStepLoaderStep.INSTALLING;
            mutableLiveData2.setValue(hawkeyeFourStepLoaderStep);
        } else if (i == 4 || i == 5) {
            if (!showTakingTooLong && firmwareUpdateState == HawkeyeFirmwareUpdateState.APPLYING) {
                this.analytics.trackDownloadUpdate75Action();
            }
            MutableLiveData<HawkeyeFourStepLoaderStep> mutableLiveData3 = this._updateStepState;
            hawkeyeFourStepLoaderStep = HawkeyeFourStepLoaderStep.APPLYING_AND_RESTARTING;
            mutableLiveData3.setValue(hawkeyeFourStepLoaderStep);
        } else {
            this._screenState.setValue(getGeneralError());
            hawkeyeFourStepLoaderStep = null;
        }
        if (hawkeyeFourStepLoaderStep != null) {
            return new HawkeyeUpdateTypeWithLoaderStep.FirmwareUpdate(hawkeyeFourStepLoaderStep);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (emitTroubleshootGuide(r4) == r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0086, code lost:
    
        if (emitUpdateNotStarted(r10, r11, r4) == r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cd, code lost:
    
        if (emitUpdateCompleteScreenContentState(r10, r4) == r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00fe, code lost:
    
        if (emitUpdateNotStarted$default(r9, null, r3, r4, 1, null) == r0) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emitScreenContentStateForFirmwareAndAssetUpdate(final HawkeyeFirmwareAndAssetUpdateState hawkeyeFirmwareAndAssetUpdateState, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C05751 c05751;
        HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel;
        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType;
        HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel2;
        if (continuation instanceof C05751) {
            c05751 = (C05751) continuation;
            int i = c05751.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05751.label = i - Integer.MIN_VALUE;
            } else {
                c05751 = new C05751(continuation);
            }
        } else {
            c05751 = new C05751(continuation);
        }
        C05751 c05752 = c05751;
        Object objCheckForConnectionFailure = c05752.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c05752.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
                switch (WhenMappings.$EnumSwitchMapping$2[hawkeyeFirmwareAndAssetUpdateState.ordinal()]) {
                    case 1:
                        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType2 = HawkeyeSoftwareUpdateType.ASSET_AND_FIRMWARE;
                        c05752.label = 1;
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType3 = HawkeyeSoftwareUpdateType.ASSET_AND_FIRMWARE;
                        emitFourStepLoaderUpdateStartedScreenContentState$default(this, false, hawkeyeSoftwareUpdateType3, new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$$ExternalSyntheticLambda3
                            public final Object invoke() {
                                return HawkeyeMagicBandPlusUpdateViewModel.emitScreenContentStateForFirmwareAndAssetUpdate$lambda$2(this.f$0, hawkeyeFirmwareAndAssetUpdateState);
                            }
                        }, 1, null);
                        startTakingTooLongCountdown(hawkeyeSoftwareUpdateType3, new AnonymousClass3(null));
                        startWholeProcessTimeout(hawkeyeSoftwareUpdateType3);
                        return Unit.INSTANCE;
                    case 7:
                        this.analytics.trackDownloadUpdate100Action();
                        MutableLiveData<HawkeyeFourStepLoaderStep> mutableLiveData = this._updateStepState;
                        HawkeyeFourStepLoaderStep hawkeyeFourStepLoaderStep = HawkeyeFourStepLoaderStep.COMPLETE;
                        mutableLiveData.setValue(hawkeyeFourStepLoaderStep);
                        HawkeyeUpdateTypeWithLoaderStep.AssetAndFirmwareUpdate assetAndFirmwareUpdate = new HawkeyeUpdateTypeWithLoaderStep.AssetAndFirmwareUpdate(hawkeyeFourStepLoaderStep);
                        c05752.L$0 = this;
                        c05752.label = 2;
                        break;
                    case 8:
                        c05752.L$0 = this;
                        c05752.L$1 = this;
                        c05752.label = 3;
                        objCheckForConnectionFailure = checkForConnectionFailure(c05752);
                        if (objCheckForConnectionFailure != coroutine_suspended) {
                            hawkeyeMagicBandPlusUpdateViewModel = this;
                            hawkeyeSoftwareUpdateType = HawkeyeSoftwareUpdateType.ASSET_AND_FIRMWARE;
                            c05752.L$0 = hawkeyeMagicBandPlusUpdateViewModel;
                            c05752.L$1 = null;
                            c05752.label = 4;
                            if (this.emitUpdateNotStarted((InitialProblemType) objCheckForConnectionFailure, hawkeyeSoftwareUpdateType, c05752) != coroutine_suspended) {
                                hawkeyeMagicBandPlusUpdateViewModel2 = hawkeyeMagicBandPlusUpdateViewModel;
                                hawkeyeMagicBandPlusUpdateViewModel2.resetJobs();
                                return Unit.INSTANCE;
                            }
                        }
                        return coroutine_suspended;
                    case 9:
                        InitialProblemType initialProblemType = InitialProblemType.DOWNLOAD_ERROR;
                        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType4 = HawkeyeSoftwareUpdateType.ASSET_AND_FIRMWARE;
                        c05752.label = 5;
                        break;
                    case 10:
                        c05752.label = 6;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                break;
            case 1:
                kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
                return Unit.INSTANCE;
            case 2:
                this = (HawkeyeMagicBandPlusUpdateViewModel) c05752.L$0;
                kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
                this.resetJobs();
                return Unit.INSTANCE;
            case 3:
                this = (HawkeyeMagicBandPlusUpdateViewModel) c05752.L$1;
                hawkeyeMagicBandPlusUpdateViewModel = (HawkeyeMagicBandPlusUpdateViewModel) c05752.L$0;
                kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
                hawkeyeSoftwareUpdateType = HawkeyeSoftwareUpdateType.ASSET_AND_FIRMWARE;
                c05752.L$0 = hawkeyeMagicBandPlusUpdateViewModel;
                c05752.L$1 = null;
                c05752.label = 4;
                if (this.emitUpdateNotStarted((InitialProblemType) objCheckForConnectionFailure, hawkeyeSoftwareUpdateType, c05752) != coroutine_suspended) {
                    hawkeyeMagicBandPlusUpdateViewModel2 = hawkeyeMagicBandPlusUpdateViewModel;
                    hawkeyeMagicBandPlusUpdateViewModel2.resetJobs();
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            case 4:
                hawkeyeMagicBandPlusUpdateViewModel2 = (HawkeyeMagicBandPlusUpdateViewModel) c05752.L$0;
                kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
                hawkeyeMagicBandPlusUpdateViewModel2.resetJobs();
                return Unit.INSTANCE;
            case 5:
                kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
                return Unit.INSTANCE;
            case 6:
                kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyeUpdateTypeWithLoaderStep emitScreenContentStateForFirmwareAndAssetUpdate$lambda$2(HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel, HawkeyeFirmwareAndAssetUpdateState hawkeyeFirmwareAndAssetUpdateState) {
        return hawkeyeMagicBandPlusUpdateViewModel.getLoaderStepForAssetAndFirmwareUpdateState(false, hawkeyeFirmwareAndAssetUpdateState);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitScreenContentStateForFirmwareAndAssetUpdate$3, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitScreenContentStateForFirmwareAndAssetUpdate$3", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HawkeyeMagicBandPlusUpdateViewModel.this.new AnonymousClass3(continuation);
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.throwOnFailure(obj);
            final HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel = HawkeyeMagicBandPlusUpdateViewModel.this;
            hawkeyeMagicBandPlusUpdateViewModel.emitFourStepLoaderUpdateStartedScreenContentState(true, HawkeyeSoftwareUpdateType.ASSET_AND_FIRMWARE, new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitScreenContentStateForFirmwareAndAssetUpdate$3$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return HawkeyeMagicBandPlusUpdateViewModel.AnonymousClass3.invokeSuspend$lambda$0(hawkeyeMagicBandPlusUpdateViewModel);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final HawkeyeUpdateTypeWithLoaderStep invokeSuspend$lambda$0(HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel) {
            return hawkeyeMagicBandPlusUpdateViewModel.getLoaderStepForAssetAndFirmwareUpdateState(true, (HawkeyeFirmwareAndAssetUpdateState) hawkeyeMagicBandPlusUpdateViewModel.firmwareAndAssetUpdateStateMachine.getCurrentStateFlow().getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HawkeyeUpdateTypeWithLoaderStep getLoaderStepForAssetAndFirmwareUpdateState(boolean showTakingTooLong, HawkeyeFirmwareAndAssetUpdateState state) {
        HawkeyeFourStepLoaderStep hawkeyeFourStepLoaderStep;
        switch (WhenMappings.$EnumSwitchMapping$2[state.ordinal()]) {
            case 2:
                if (!showTakingTooLong) {
                    this.analytics.trackDownloadUpdate25Action();
                }
                MutableLiveData<HawkeyeFourStepLoaderStep> mutableLiveData = this._updateStepState;
                hawkeyeFourStepLoaderStep = HawkeyeFourStepLoaderStep.DOWNLOADING;
                mutableLiveData.setValue(hawkeyeFourStepLoaderStep);
                break;
            case 3:
            case 4:
                if (!showTakingTooLong && state == HawkeyeFirmwareAndAssetUpdateState.UPLOADING_FIRMWARE) {
                    this.analytics.trackDownloadUpdate50Action();
                }
                MutableLiveData<HawkeyeFourStepLoaderStep> mutableLiveData2 = this._updateStepState;
                hawkeyeFourStepLoaderStep = HawkeyeFourStepLoaderStep.INSTALLING;
                mutableLiveData2.setValue(hawkeyeFourStepLoaderStep);
                break;
            case 5:
            case 6:
                if (!showTakingTooLong && state == HawkeyeFirmwareAndAssetUpdateState.APPLYING_FIRMWARE) {
                    this.analytics.trackDownloadUpdate75Action();
                }
                MutableLiveData<HawkeyeFourStepLoaderStep> mutableLiveData3 = this._updateStepState;
                hawkeyeFourStepLoaderStep = HawkeyeFourStepLoaderStep.APPLYING_AND_RESTARTING;
                mutableLiveData3.setValue(hawkeyeFourStepLoaderStep);
                break;
            case 7:
                if (!showTakingTooLong) {
                    this.analytics.trackDownloadUpdate100Action();
                }
                MutableLiveData<HawkeyeFourStepLoaderStep> mutableLiveData4 = this._updateStepState;
                hawkeyeFourStepLoaderStep = HawkeyeFourStepLoaderStep.COMPLETE;
                mutableLiveData4.setValue(hawkeyeFourStepLoaderStep);
                break;
            default:
                this._screenState.setValue(getGeneralError());
                hawkeyeFourStepLoaderStep = null;
                break;
        }
        if (hawkeyeFourStepLoaderStep != null) {
            return new HawkeyeUpdateTypeWithLoaderStep.AssetAndFirmwareUpdate(hawkeyeFourStepLoaderStep);
        }
        return null;
    }

    static /* synthetic */ Object emitUpdateNotStarted$default(HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel, InitialProblemType initialProblemType, HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            initialProblemType = null;
        }
        if ((i & 2) != 0) {
            hawkeyeSoftwareUpdateType = HawkeyeSoftwareUpdateType.FIRMWARE;
        }
        return hawkeyeMagicBandPlusUpdateViewModel.emitUpdateNotStarted(initialProblemType, hawkeyeSoftwareUpdateType, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Object emitUpdateNotStarted(final InitialProblemType initialProblemType, final HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        Object objCheckCurrentBatteryLevel = checkCurrentBatteryLevel(new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return HawkeyeMagicBandPlusUpdateViewModel.emitUpdateNotStarted$lambda$4(initialProblemType, this, hawkeyeSoftwareUpdateType, (HawkeyeBatteryLevelInfo) obj);
            }
        }, continuation);
        return objCheckCurrentBatteryLevel == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCheckCurrentBatteryLevel : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit emitUpdateNotStarted$lambda$4(InitialProblemType initialProblemType, HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel, HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType, HawkeyeBatteryLevelInfo hawkeyeBatteryLevelInfo) throws NoWhenBranchMatchedException {
        Object generalError;
        Intrinsics.checkNotNullParameter(hawkeyeBatteryLevelInfo, "batteryLevelInfo");
        InitialProblemType initialProblemType2 = InitialProblemType.CONNECTION_ERROR;
        HawkeyeMbpFirmwareUpdateScreenStateContentFactory hawkeyeMbpFirmwareUpdateScreenStateContentFactory = null;
        if (initialProblemType == initialProblemType2) {
            HawkeyeReporterProvider hawkeyeReporterProvider = hawkeyeMagicBandPlusUpdateViewModel.hawkeyeReporterProvider;
            String strName = initialProblemType.name();
            HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams = hawkeyeMagicBandPlusUpdateViewModel.updateConfiguration;
            if (hawkeyeUpdateScreenParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                hawkeyeUpdateScreenParams = null;
            }
            hawkeyeReporterProvider.reportOTAFail(strName, hawkeyeUpdateScreenParams.getVid(), null, hawkeyeMagicBandPlusUpdateViewModel.getUpdateInformation());
        } else if (hawkeyeBatteryLevelInfo == HawkeyeBatteryLevelInfo.UNKNOWN) {
            HawkeyeReporterProvider hawkeyeReporterProvider2 = hawkeyeMagicBandPlusUpdateViewModel.hawkeyeReporterProvider;
            HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams2 = hawkeyeMagicBandPlusUpdateViewModel.updateConfiguration;
            if (hawkeyeUpdateScreenParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                hawkeyeUpdateScreenParams2 = null;
            }
            hawkeyeReporterProvider2.reportOTAFail("CONNECTION_ERROR", hawkeyeUpdateScreenParams2.getVid(), null, hawkeyeMagicBandPlusUpdateViewModel.getUpdateInformation());
            initialProblemType = initialProblemType2;
        } else if (hawkeyeBatteryLevelInfo == HawkeyeBatteryLevelInfo.BATTERY_LOW) {
            hawkeyeMagicBandPlusUpdateViewModel.analytics.trackBatteryLowUpdateMagicBandsAction();
            HawkeyeReporterProvider hawkeyeReporterProvider3 = hawkeyeMagicBandPlusUpdateViewModel.hawkeyeReporterProvider;
            HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams3 = hawkeyeMagicBandPlusUpdateViewModel.updateConfiguration;
            if (hawkeyeUpdateScreenParams3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                hawkeyeUpdateScreenParams3 = null;
            }
            hawkeyeReporterProvider3.reportOTAFail("BATTERY_LOW", hawkeyeUpdateScreenParams3.getVid(), null, hawkeyeMagicBandPlusUpdateViewModel.getUpdateInformation());
            initialProblemType = InitialProblemType.BATTERY_LOW;
        } else if (hawkeyeBatteryLevelInfo != HawkeyeBatteryLevelInfo.ENOUGH_BATTERY || initialProblemType == null) {
            initialProblemType = null;
        } else {
            HawkeyeReporterProvider hawkeyeReporterProvider4 = hawkeyeMagicBandPlusUpdateViewModel.hawkeyeReporterProvider;
            String strName2 = initialProblemType.name();
            HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams4 = hawkeyeMagicBandPlusUpdateViewModel.updateConfiguration;
            if (hawkeyeUpdateScreenParams4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                hawkeyeUpdateScreenParams4 = null;
            }
            hawkeyeReporterProvider4.reportOTAFail(strName2, hawkeyeUpdateScreenParams4.getVid(), null, hawkeyeMagicBandPlusUpdateViewModel.getUpdateInformation());
        }
        HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams5 = hawkeyeMagicBandPlusUpdateViewModel.updateConfiguration;
        if (hawkeyeUpdateScreenParams5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
            hawkeyeUpdateScreenParams5 = null;
        }
        HawkeyeUpdateScreenStateConfig.NotStarted notStarted = new HawkeyeUpdateScreenStateConfig.NotStarted(hawkeyeUpdateScreenParams5.getDisplayId(), initialProblemType, new HawkeyeMagicBandPlusUpdateViewModel$emitUpdateNotStarted$2$state$1(hawkeyeMagicBandPlusUpdateViewModel));
        MutableLiveData<HawkeyeMbpUpdateScreenState> mutableLiveData = hawkeyeMagicBandPlusUpdateViewModel._screenState;
        HawkeyeMbpFirmwareUpdateScreenStateContentFactory hawkeyeMbpFirmwareUpdateScreenStateContentFactory2 = hawkeyeMagicBandPlusUpdateViewModel.updateScreenContentFactory;
        if (hawkeyeMbpFirmwareUpdateScreenStateContentFactory2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateScreenContentFactory");
        } else {
            hawkeyeMbpFirmwareUpdateScreenStateContentFactory = hawkeyeMbpFirmwareUpdateScreenStateContentFactory2;
        }
        Result.Success screenContentFor = hawkeyeMbpFirmwareUpdateScreenStateContentFactory.getScreenContentFor(notStarted, hawkeyeSoftwareUpdateType);
        if (screenContentFor instanceof Result.Success) {
            generalError = (HawkeyeMbpUpdateScreenState) screenContentFor.getData();
        } else {
            if (!(screenContentFor instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            generalError = hawkeyeMagicBandPlusUpdateViewModel.getGeneralError();
        }
        mutableLiveData.setValue(generalError);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object checkCurrentBatteryLevel(Function1<? super HawkeyeBatteryLevelInfo, Unit> function1, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel;
        Integer num;
        HawkeyeBatteryLevelInfo hawkeyeBatteryLevelInfo;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus magicBandPlus = this.magicBandPlusConfig;
            MagicBandPlusHub magicBandPlusHub = null;
            Integer numBoxInt = magicBandPlus != null ? Boxing.boxInt(magicBandPlus.getLowBatteryLevelThreshold()) : null;
            if (numBoxInt == null) {
                CrashHelper crashHelper = this.crashHelper;
                MagicBandPlusHub magicBandPlusHub2 = this.mbpHub;
                if (magicBandPlusHub2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                } else {
                    magicBandPlusHub = magicBandPlusHub2;
                }
                crashHelper.recordHandledException(new HawkeyeReadingBatteryException(magicBandPlusHub.getVid()));
                this._screenState.setValue(getGeneralError());
                return Unit.INSTANCE;
            }
            HawkeyeHeadless hawkeyeHeadless = this.headless;
            MagicBandPlusHub magicBandPlusHub3 = this.mbpHub;
            if (magicBandPlusHub3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
            } else {
                magicBandPlusHub = magicBandPlusHub3;
            }
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = function1;
            anonymousClass1.L$2 = numBoxInt;
            anonymousClass1.label = 1;
            Object deviceBatteryStatus = hawkeyeHeadless.getDeviceBatteryStatus(magicBandPlusHub, anonymousClass1);
            if (deviceBatteryStatus == coroutine_suspended) {
                return coroutine_suspended;
            }
            hawkeyeMagicBandPlusUpdateViewModel = this;
            num = numBoxInt;
            obj = deviceBatteryStatus;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num = (Integer) anonymousClass1.L$2;
            function1 = (Function1) anonymousClass1.L$1;
            hawkeyeMagicBandPlusUpdateViewModel = (HawkeyeMagicBandPlusUpdateViewModel) anonymousClass1.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
        }
        Result.Success mAResult = ResultExtKt.toMAResult((HawkeyeResult) obj);
        if (mAResult instanceof Result.Success) {
            if (((HawkeyePeripheralBatteryStatus) mAResult.getData()).getChargePercentage() < num.intValue()) {
                hawkeyeBatteryLevelInfo = HawkeyeBatteryLevelInfo.BATTERY_LOW;
            } else {
                hawkeyeBatteryLevelInfo = HawkeyeBatteryLevelInfo.ENOUGH_BATTERY;
            }
            function1.invoke(hawkeyeBatteryLevelInfo);
        } else {
            if (!(mAResult instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            hawkeyeMagicBandPlusUpdateViewModel.crashHelper.recordHandledException(((Result.Failure) mAResult).getException());
            function1.invoke(HawkeyeBatteryLevelInfo.UNKNOWN);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if (r8 == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkForConnectionFailure(Continuation<? super InitialProblemType> continuation) {
        C05721 c05721;
        if (continuation instanceof C05721) {
            c05721 = (C05721) continuation;
            int i = c05721.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05721.label = i - Integer.MIN_VALUE;
            } else {
                c05721 = new C05721(continuation);
            }
        } else {
            c05721 = new C05721(continuation);
        }
        Object objFirstOrNull = c05721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05721.label;
        if (i2 == 0) {
            kotlin.ResultKt.throwOnFailure(objFirstOrNull);
            MagicBandPlusHub magicBandPlusHub = this.mbpHub;
            if (magicBandPlusHub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                magicBandPlusHub = null;
            }
            SharedFlow connectionStatus = magicBandPlusHub.getConnectionStatus();
            c05721.L$0 = this;
            c05721.label = 1;
            objFirstOrNull = FlowKt.firstOrNull(connectionStatus, c05721);
            if (objFirstOrNull != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = (HawkeyeMagicBandPlusUpdateViewModel) c05721.L$0;
            kotlin.ResultKt.throwOnFailure(objFirstOrNull);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.throwOnFailure(objFirstOrNull);
        }
        if (objFirstOrNull == HandshakeStage.READY) {
            return InitialProblemType.GENERAL;
        }
        return InitialProblemType.CONNECTION_ERROR;
        if (Intrinsics.areEqual(objFirstOrNull, BleGattConnectionState.Connected.INSTANCE)) {
            MagicBandPlusHub magicBandPlusHub2 = this.mbpHub;
            if (magicBandPlusHub2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                magicBandPlusHub2 = null;
            }
            SharedFlow handshakeStage = magicBandPlusHub2.getHandshakeStage();
            c05721.L$0 = null;
            c05721.label = 2;
            objFirstOrNull = FlowKt.firstOrNull(handshakeStage, c05721);
        }
        return InitialProblemType.CONNECTION_ERROR;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void emitFourStepLoaderUpdateStartedScreenContentState$default(HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel, boolean z, HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType, Function0 function0, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 1) != 0) {
            z = false;
        }
        hawkeyeMagicBandPlusUpdateViewModel.emitFourStepLoaderUpdateStartedScreenContentState(z, hawkeyeSoftwareUpdateType, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void emitFourStepLoaderUpdateStartedScreenContentState(boolean showTakingTooLong, HawkeyeSoftwareUpdateType updateType, Function0<? extends HawkeyeUpdateTypeWithLoaderStep> fourStepUpdateTypeLoaderProvider) throws NoWhenBranchMatchedException {
        Object generalError;
        if (showTakingTooLong) {
            this.analytics.trackUpdateTakingLongerMagicBandsAction();
        }
        HawkeyeUpdateTypeWithLoaderStep hawkeyeUpdateTypeWithLoaderStep = (HawkeyeUpdateTypeWithLoaderStep) fourStepUpdateTypeLoaderProvider.invoke();
        if (hawkeyeUpdateTypeWithLoaderStep == null || Intrinsics.areEqual(this.previousLoaderStep, hawkeyeUpdateTypeWithLoaderStep)) {
            return;
        }
        HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams = this.updateConfiguration;
        HawkeyeMbpFirmwareUpdateScreenStateContentFactory hawkeyeMbpFirmwareUpdateScreenStateContentFactory = null;
        if (hawkeyeUpdateScreenParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
            hawkeyeUpdateScreenParams = null;
        }
        HawkeyeUpdateScreenStateConfig.Started started = new HawkeyeUpdateScreenStateConfig.Started(hawkeyeUpdateScreenParams.getDisplayId(), showTakingTooLong, hawkeyeUpdateTypeWithLoaderStep);
        MutableLiveData<HawkeyeMbpUpdateScreenState> mutableLiveData = this._screenState;
        HawkeyeMbpFirmwareUpdateScreenStateContentFactory hawkeyeMbpFirmwareUpdateScreenStateContentFactory2 = this.updateScreenContentFactory;
        if (hawkeyeMbpFirmwareUpdateScreenStateContentFactory2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateScreenContentFactory");
        } else {
            hawkeyeMbpFirmwareUpdateScreenStateContentFactory = hawkeyeMbpFirmwareUpdateScreenStateContentFactory2;
        }
        Result.Success screenContentFor = hawkeyeMbpFirmwareUpdateScreenStateContentFactory.getScreenContentFor(started, updateType);
        if (screenContentFor instanceof Result.Success) {
            generalError = (HawkeyeMbpUpdateScreenState) screenContentFor.getData();
        } else {
            if (!(screenContentFor instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) screenContentFor).getException());
            generalError = getGeneralError();
        }
        mutableLiveData.setValue(generalError);
    }

    private final void startTakingTooLongCountdown(HawkeyeSoftwareUpdateType updateType, Function1<? super Continuation<? super Unit>, ? extends Object> onTakingTooLong) {
        HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent;
        HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfigurations configurations;
        Map<HawkeyeSoftwareUpdateType, Integer> takingLongerWarningTimeInSeconds;
        if (this.takingTooLongJob != null || (hawkeyeMbpUpdateContent = this.screenContent) == null || (configurations = hawkeyeMbpUpdateContent.getConfigurations()) == null || (takingLongerWarningTimeInSeconds = configurations.getTakingLongerWarningTimeInSeconds()) == null) {
            return;
        }
        this.takingTooLongJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new HawkeyeMagicBandPlusUpdateViewModel$startTakingTooLongCountdown$1$1(takingLongerWarningTimeInSeconds, updateType, onTakingTooLong, null), 3, (Object) null);
    }

    private final void startWholeProcessTimeout(HawkeyeSoftwareUpdateType updateType) {
        HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent;
        HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfigurations configurations;
        Map<HawkeyeSoftwareUpdateType, Integer> wholeProcessTimeoutSeconds;
        Integer num;
        if (this.wholeProcessTimeoutJob != null || (hawkeyeMbpUpdateContent = this.screenContent) == null || (configurations = hawkeyeMbpUpdateContent.getConfigurations()) == null || (wholeProcessTimeoutSeconds = configurations.getWholeProcessTimeoutSeconds()) == null || (num = wholeProcessTimeoutSeconds.get(updateType)) == null) {
            return;
        }
        this.wholeProcessTimeoutJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new HawkeyeMagicBandPlusUpdateViewModel$startWholeProcessTimeout$1$1(num.intValue(), this, null), 3, (Object) null);
    }

    private final void resetJobs() {
        Job job = this.takingTooLongJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.takingTooLongJob = null;
        Job job2 = this.wholeProcessTimeoutJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.wholeProcessTimeoutJob = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b8, code lost:
    
        if (emitUpdateNotStarted$default(r1, (com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.InitialProblemType) r9, null, r4, 2, null) == r0) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emitTroubleshootGuide(Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C05781 c05781;
        if (continuation instanceof C05781) {
            c05781 = (C05781) continuation;
            int i = c05781.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05781.label = i - Integer.MIN_VALUE;
            } else {
                c05781 = new C05781(continuation);
            }
        } else {
            c05781 = new C05781(continuation);
        }
        C05781 c05782 = c05781;
        Object objCheckForConnectionFailure = c05782.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05782.label;
        if (i2 == 0) {
            kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
            HawkeyeReporterProvider hawkeyeReporterProvider = this.hawkeyeReporterProvider;
            HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams = this.updateConfiguration;
            if (hawkeyeUpdateScreenParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                hawkeyeUpdateScreenParams = null;
            }
            hawkeyeReporterProvider.reportOTAFail("Failed to reconnect to the band after Firmware OTA", hawkeyeUpdateScreenParams.getVid(), null, getUpdateInformation());
            HawkeyeMbpFirmwareUpdateScreenStateContentFactory hawkeyeMbpFirmwareUpdateScreenStateContentFactory = this.updateScreenContentFactory;
            if (hawkeyeMbpFirmwareUpdateScreenStateContentFactory == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateScreenContentFactory");
                hawkeyeMbpFirmwareUpdateScreenStateContentFactory = null;
            }
            Result.Success screenContentFor$default = HawkeyeMbpFirmwareUpdateScreenStateContentFactory.getScreenContentFor$default(hawkeyeMbpFirmwareUpdateScreenStateContentFactory, new HawkeyeUpdateScreenStateConfig.Troubleshooting(new HawkeyeMagicBandPlusUpdateViewModel$emitTroubleshootGuide$contentResult$1(this), new HawkeyeMagicBandPlusUpdateViewModel$emitTroubleshootGuide$contentResult$2(this)), null, 2, null);
            if (screenContentFor$default instanceof Result.Success) {
                this._screenState.setValue((HawkeyeMbpUpdateScreenState) screenContentFor$default.getData());
                return Unit.INSTANCE;
            }
            if (!(screenContentFor$default instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) screenContentFor$default).getException());
            c05782.L$0 = this;
            c05782.label = 1;
            objCheckForConnectionFailure = checkForConnectionFailure(c05782);
            if (objCheckForConnectionFailure != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = (HawkeyeMagicBandPlusUpdateViewModel) c05782.L$0;
            kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.throwOnFailure(objCheckForConnectionFailure);
        }
        return Unit.INSTANCE;
        HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel = this;
        c05782.L$0 = null;
        c05782.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object emitUpdateCompleteScreenContentState(HawkeyeUpdateTypeWithLoaderStep hawkeyeUpdateTypeWithLoaderStep, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C05791 c05791;
        HawkeyeUpdateTypeWithLoaderStep hawkeyeUpdateTypeWithLoaderStep2;
        HawkeyeReporterProvider hawkeyeReporterProvider;
        HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel;
        String str;
        Object generalError;
        if (continuation instanceof C05791) {
            c05791 = (C05791) continuation;
            int i = c05791.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05791.label = i - Integer.MIN_VALUE;
            } else {
                c05791 = new C05791(continuation);
            }
        } else {
            c05791 = new C05791(continuation);
        }
        Object obj = c05791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05791.label;
        if (i2 == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            DLog.d("*** The update was successful", new Object[0]);
            HawkeyeReporterProvider hawkeyeReporterProvider2 = this.hawkeyeReporterProvider;
            HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams = this.updateConfiguration;
            if (hawkeyeUpdateScreenParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                hawkeyeUpdateScreenParams = null;
            }
            String vid = hawkeyeUpdateScreenParams.getVid();
            HawkeyeHeadless hawkeyeHeadless = this.headless;
            MagicBandPlusHub magicBandPlusHub = this.mbpHub;
            if (magicBandPlusHub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                magicBandPlusHub = null;
            }
            c05791.L$0 = this;
            c05791.L$1 = hawkeyeUpdateTypeWithLoaderStep;
            c05791.L$2 = hawkeyeReporterProvider2;
            c05791.L$3 = vid;
            c05791.label = 1;
            Object deviceStatus = hawkeyeHeadless.getDeviceStatus(magicBandPlusHub, c05791);
            if (deviceStatus == coroutine_suspended) {
                return coroutine_suspended;
            }
            hawkeyeUpdateTypeWithLoaderStep2 = hawkeyeUpdateTypeWithLoaderStep;
            hawkeyeReporterProvider = hawkeyeReporterProvider2;
            obj = deviceStatus;
            hawkeyeMagicBandPlusUpdateViewModel = this;
            str = vid;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c05791.L$3;
            hawkeyeReporterProvider = (HawkeyeReporterProvider) c05791.L$2;
            hawkeyeUpdateTypeWithLoaderStep2 = (HawkeyeUpdateTypeWithLoaderStep) c05791.L$1;
            hawkeyeMagicBandPlusUpdateViewModel = (HawkeyeMagicBandPlusUpdateViewModel) c05791.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
        }
        hawkeyeReporterProvider.reportOTASuccess(str, (HawkeyePeripheralDeviceStatus) HawkeyeResultKt.getData((HawkeyeResult) obj), hawkeyeMagicBandPlusUpdateViewModel.getUpdateInformation());
        HawkeyeMbpFirmwareUpdateScreenStateContentFactory hawkeyeMbpFirmwareUpdateScreenStateContentFactory = hawkeyeMagicBandPlusUpdateViewModel.updateScreenContentFactory;
        if (hawkeyeMbpFirmwareUpdateScreenStateContentFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateScreenContentFactory");
            hawkeyeMbpFirmwareUpdateScreenStateContentFactory = null;
        }
        Result.Success screenContentFor$default = HawkeyeMbpFirmwareUpdateScreenStateContentFactory.getScreenContentFor$default(hawkeyeMbpFirmwareUpdateScreenStateContentFactory, new HawkeyeUpdateScreenStateConfig.Complete(hawkeyeUpdateTypeWithLoaderStep2, new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$$ExternalSyntheticLambda2
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }), null, 2, null);
        MutableLiveData<HawkeyeMbpUpdateScreenState> mutableLiveData = hawkeyeMagicBandPlusUpdateViewModel._screenState;
        if (screenContentFor$default instanceof Result.Success) {
            generalError = (HawkeyeMbpUpdateScreenState) screenContentFor$default.getData();
        } else {
            if (!(screenContentFor$default instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            hawkeyeMagicBandPlusUpdateViewModel.crashHelper.recordHandledException(((Result.Failure) screenContentFor$default).getException());
            generalError = hawkeyeMagicBandPlusUpdateViewModel.getGeneralError();
        }
        mutableLiveData.setValue(generalError);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {0}, l = {688}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class C05801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C05801(Continuation<? super C05801> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05801 c05801 = HawkeyeMagicBandPlusUpdateViewModel.this.new C05801(continuation);
            c05801.L$0 = obj;
            return c05801;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                HawkeyeMagicBandPlusUpdateViewModel.this.emitFindingTheMagicBandState();
                HawkeyeHeadless hawkeyeHeadless = HawkeyeMagicBandPlusUpdateViewModel.this.headless;
                MagicBandPlusHub magicBandPlusHub = HawkeyeMagicBandPlusUpdateViewModel.this.mbpHub;
                if (magicBandPlusHub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                    magicBandPlusHub = null;
                }
                this.L$0 = coroutineScope2;
                this.label = 1;
                if (HawkeyeHeadless.DefaultImpls.connect$default(hawkeyeHeadless, magicBandPlusHub, 0L, (HawkeyeConnectionRetryStrategyType) null, this, 6, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                kotlin.ResultKt.throwOnFailure(obj);
                coroutineScope = coroutineScope3;
            }
            HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel = HawkeyeMagicBandPlusUpdateViewModel.this;
            hawkeyeMagicBandPlusUpdateViewModel.reconnectionTimeout = BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00171(hawkeyeMagicBandPlusUpdateViewModel, null), 3, (Object) null);
            HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel2 = HawkeyeMagicBandPlusUpdateViewModel.this;
            MagicBandPlusHub magicBandPlusHub2 = hawkeyeMagicBandPlusUpdateViewModel2.mbpHub;
            if (magicBandPlusHub2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                magicBandPlusHub2 = null;
            }
            hawkeyeMagicBandPlusUpdateViewModel2.reconnectionJob = FlowKt.launchIn(FlowKt.onCompletion(FlowKt.takeWhile(magicBandPlusHub2.getHandshakeStage(), new AnonymousClass2(null)), new AnonymousClass3(HawkeyeMagicBandPlusUpdateViewModel.this, null)), CoroutineScopeKt.plus(ViewModelKt.getViewModelScope(HawkeyeMagicBandPlusUpdateViewModel.this), Dispatchers.getIO()));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {693, 695}, m = "invokeSuspend", n = {}, s = {})
        static final class C00171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ HawkeyeMagicBandPlusUpdateViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00171(HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel, Continuation<? super C00171> continuation) {
                super(2, continuation);
                this.this$0 = hawkeyeMagicBandPlusUpdateViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00171(this.this$0, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
            
                if (r7.emitTroubleshootGuide(r6) == r0) goto L22;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus magicBandPlus = this.this$0.magicBandPlusConfig;
                    long millis = TimeUnit.SECONDS.toMillis(magicBandPlus != null ? magicBandPlus.getBandConnectionTimeoutInSeconds() : 75L);
                    this.label = 1;
                    if (DelayKt.delay(millis, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    kotlin.ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                Job job = this.this$0.reconnectionJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel = this.this$0;
                this.label = 2;
            }
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1$2", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<HandshakeStage, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            public final Object invoke(HandshakeStage handshakeStage, Continuation<? super Boolean> continuation) {
                return create(handshakeStage, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(((HandshakeStage) this.L$0) != HandshakeStage.READY);
            }
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1$3", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {701}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super HandshakeStage>, Throwable, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ HawkeyeMagicBandPlusUpdateViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel, Continuation<? super AnonymousClass3> continuation) {
                super(3, continuation);
                this.this$0 = hawkeyeMagicBandPlusUpdateViewModel;
            }

            public final Object invoke(FlowCollector<? super HandshakeStage> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return new AnonymousClass3(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    Job job = this.this$0.reconnectionTimeout;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    C00181 c00181 = new C00181(this.this$0, null);
                    this.label = 1;
                    if (BuildersKt.withContext(main, c00181, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1$3$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1$3$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {704}, m = "invokeSuspend", n = {}, s = {})
            static final class C00181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ HawkeyeMagicBandPlusUpdateViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00181(HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel, Continuation<? super C00181> continuation) {
                    super(2, continuation);
                    this.this$0 = hawkeyeMagicBandPlusUpdateViewModel;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00181(this.this$0, continuation);
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        this.this$0.analytics.trackDownloadUpdate100Action();
                        MutableLiveData mutableLiveData = this.this$0._updateStepState;
                        HawkeyeFourStepLoaderStep hawkeyeFourStepLoaderStep = HawkeyeFourStepLoaderStep.COMPLETE;
                        mutableLiveData.setValue(hawkeyeFourStepLoaderStep);
                        HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel = this.this$0;
                        HawkeyeUpdateTypeWithLoaderStep.FirmwareUpdate firmwareUpdate = new HawkeyeUpdateTypeWithLoaderStep.FirmwareUpdate(hawkeyeFourStepLoaderStep);
                        this.label = 1;
                        if (hawkeyeMagicBandPlusUpdateViewModel.emitUpdateCompleteScreenContentState(firmwareUpdate, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void findBandAction() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C05801(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void emitFindingTheMagicBandState() throws NoWhenBranchMatchedException {
        Object generalError;
        MutableLiveData<HawkeyeMbpUpdateScreenState> mutableLiveData = this._screenState;
        HawkeyeMbpFirmwareUpdateScreenStateContentFactory hawkeyeMbpFirmwareUpdateScreenStateContentFactory = this.updateScreenContentFactory;
        if (hawkeyeMbpFirmwareUpdateScreenStateContentFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateScreenContentFactory");
            hawkeyeMbpFirmwareUpdateScreenStateContentFactory = null;
        }
        Result.Success screenContentFor$default = HawkeyeMbpFirmwareUpdateScreenStateContentFactory.getScreenContentFor$default(hawkeyeMbpFirmwareUpdateScreenStateContentFactory, HawkeyeUpdateScreenStateConfig.FindingBand.INSTANCE, null, 2, null);
        if (screenContentFor$default instanceof Result.Success) {
            generalError = (HawkeyeMbpUpdateScreenState) screenContentFor$default.getData();
        } else {
            if (!(screenContentFor$default instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) screenContentFor$default).getException());
            generalError = getGeneralError();
        }
        mutableLiveData.setValue(generalError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HawkeyeMbpUpdateScreenState.GeneralErrorState getGeneralError() {
        return new HawkeyeMbpUpdateScreenState.GeneralErrorState(new TextWithAccessibility("DisneyBand+ Update", (String) null, 2, (DefaultConstructorMarker) null), new MABannerConfig("Something went wrong", (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 14, (DefaultConstructorMarker) null));
    }
}
