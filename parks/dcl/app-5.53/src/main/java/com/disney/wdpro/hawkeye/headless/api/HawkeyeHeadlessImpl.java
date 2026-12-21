package com.disney.wdpro.hawkeye.headless.api;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral;
import com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheralKt;
import com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeHandshakeInformationRepository;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTEventLogger;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogger;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLoggerImpl;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBatteryStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAssetUpdateConfig;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHubImpl;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeConnectionRetryStrategyType;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDeviceType;
import com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator;
import com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorCacheManager;
import com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorCacheManagerImpl;
import com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl;
import com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionRetryStrategy;
import com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithNoRetryStrategy;
import com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithRetriesStrategy;
import com.disney.wdpro.hawkeye.headless.api.repository.HawkeyeRoomHandshakeInformationRepository;
import com.disney.wdpro.hawkeye.headless.api.usecases.HawkeyeCompleteBondedDevicesWithDbStateUseCase;
import com.disney.wdpro.hawkeye.headless.api.usecases.HawkeyeFindDeviceTokensExpiringByUseCase;
import com.disney.wdpro.hawkeye.headless.api.usecases.HawkeyeRemoveInvalidDeviceStatesUseCase;
import com.disney.wdpro.hawkeye.headless.ble.Advertisement;
import com.disney.wdpro.hawkeye.headless.ble.BleCentralManager;
import com.disney.wdpro.hawkeye.headless.ble.BleCentralManagerImpl;
import com.disney.wdpro.hawkeye.headless.ble.BleScannerImpl;
import com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral;
import com.disney.wdpro.hawkeye.headless.ble.HawkeyeHeadlessPermissionsAndFeaturesChecker;
import com.disney.wdpro.hawkeye.headless.ble.HawkeyeHeadlessPermissionsAndFeaturesCheckerImpl;
import com.disney.wdpro.hawkeye.headless.ble.HawkeyePermissionsException;
import com.disney.wdpro.hawkeye.headless.ble.log.HawkeyeBleEventLogger;
import com.disney.wdpro.hawkeye.headless.ble.log.HawkeyeBleLogger;
import com.disney.wdpro.hawkeye.headless.ble.log.HawkeyeBleLoggerImpl;
import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStateDao;
import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStatesDatabase;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JA\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010 \u001a\u00020\u001f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001a¢\u0006\u0004\b \u0010!J1\u0010 \u001a\u00020\u001f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0006\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b \u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J!\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0(0\u00120'H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0(0\u0012H\u0097@ø\u0001\u0000¢\u0006\u0004\b+\u0010,J9\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0004\b.\u0010/J1\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00100\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0004\b.\u00101J!\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00122\u0006\u00100\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\b3\u00104J9\u00109\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00100\u001a\u00020\u00132\u0006\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020\n2\u0006\u00108\u001a\u000207H\u0096@ø\u0001\u0000¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u00122\u0006\u00100\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\b<\u00104J)\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00100\u001a\u00020\u00132\u0006\u0010>\u001a\u00020=H\u0096@ø\u0001\u0000¢\u0006\u0004\b?\u0010@J)\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00100\u001a\u00020\u00132\u0006\u0010>\u001a\u00020=H\u0096@ø\u0001\u0000¢\u0006\u0004\bA\u0010@J1\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00100\u001a\u00020\u00132\u0006\u00105\u001a\u00020\f2\u0006\u0010C\u001a\u00020BH\u0096@ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ)\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00100\u001a\u00020\u00132\u0006\u0010>\u001a\u00020=H\u0096@ø\u0001\u0000¢\u0006\u0004\bF\u0010@J)\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00100\u001a\u00020\u00132\u0006\u0010>\u001a\u00020=H\u0096@ø\u0001\u0000¢\u0006\u0004\bG\u0010@J)\u0010I\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00100\u001a\u00020\u00132\u0006\u0010H\u001a\u00020=H\u0096@ø\u0001\u0000¢\u0006\u0004\bI\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010W\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001c\u0010Z\u001a\n Y*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010]\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010c\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010f\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010g\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006h"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadlessImpl;", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStatesDatabase;", "deviceStateDb", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStatesDatabase;)V", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "device", "", "deviceAddress", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", "connectionTimeoutInMillis", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType;", "retryStrategyType", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "connectToDevice", "(Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;Ljava/lang/String;Lkotlinx/coroutines/CoroutineScope;JLcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timeoutInMillis", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionRetryStrategy;", "getConnectionRetryStrategy", "(JLcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType;)Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionRetryStrategy;", "", "Lcom/disney/wdpro/hawkeye/headless/ble/log/HawkeyeBleEventLogger;", "bleLoggers", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTEventLogger;", "agtLoggers", "", "initialize", "(Ljava/util/Set;Ljava/util/Set;)V", "bandConnectionKeepAliveTimeout", "(Ljava/util/Set;Ljava/util/Set;J)V", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeReadyToQueryStatus;", "getReadyToQueryStatus", "()Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeReadyToQueryStatus;", "Lkotlinx/coroutines/flow/Flow;", "", "findDevices", "()Lkotlinx/coroutines/flow/Flow;", "getPreviouslyBondedDevices", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retryStrategy", "connect", "(Lkotlinx/coroutines/CoroutineScope;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;JLcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hub", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;JLcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeConnectionRetryStrategyType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBatteryStatus;", "getDeviceBatteryStatus", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coroutineScope", "version", "", "firmwareFile", "updateFirmware", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "getDeviceStatus", "", "enabled", "setHapticFeedbackEnabled", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInParkExperiencesEnabled", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;", "assetUpdateConfig", "startAssetUpdate", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lkotlinx/coroutines/CoroutineScope;Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setGestureAccessibility", "setReducedBrightness", "enable", "enableLeds", "Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStatesDatabase;", "Lcom/disney/wdpro/hawkeye/headless/ble/log/HawkeyeBleLogger;", "bleLogger", "Lcom/disney/wdpro/hawkeye/headless/ble/log/HawkeyeBleLogger;", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "agtLogger", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "Lcom/disney/wdpro/hawkeye/headless/ble/BleCentralManager;", "centralManager", "Lcom/disney/wdpro/hawkeye/headless/ble/BleCentralManager;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorCacheManager;", "deviceOrchestratorCacheManager", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorCacheManager;", "apiScope", "Lkotlinx/coroutines/CoroutineScope;", "kotlin.jvm.PlatformType", "appContext", "Landroid/content/Context;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeFindDeviceTokensExpiringByUseCase;", "findDeviceTokensExpiringBy", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeFindDeviceTokensExpiringByUseCase;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeCompleteBondedDevicesWithDbStateUseCase;", "completeBondedDeviceInformation", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeCompleteBondedDevicesWithDbStateUseCase;", "Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyeHeadlessPermissionsAndFeaturesChecker;", "permissionsAndFeaturesChecker", "Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyeHeadlessPermissionsAndFeaturesChecker;", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInformationRepository;", "handshakeInfoRepository", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInformationRepository;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeHeadlessImpl implements HawkeyeHeadless {
    private HawkeyeAGTLogger agtLogger;
    private final CoroutineScope apiScope;
    private final Context appContext;
    private HawkeyeBleLogger bleLogger;
    private BleCentralManager centralManager;
    private final HawkeyeCompleteBondedDevicesWithDbStateUseCase completeBondedDeviceInformation;
    private HawkeyeDeviceOrchestratorCacheManager deviceOrchestratorCacheManager;
    private final HawkeyeDeviceStatesDatabase deviceStateDb;
    private final HawkeyeFindDeviceTokensExpiringByUseCase findDeviceTokensExpiringBy;
    private final HawkeyeHandshakeInformationRepository handshakeInfoRepository;
    private final HawkeyeHeadlessPermissionsAndFeaturesChecker permissionsAndFeaturesChecker;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connect$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 3, 3, 4}, l = {182, 186, 188, 193, 195, 203}, m = "connect", n = {"this", "scope", "device", "retryStrategy", "deviceAddress", "connectionTimeoutInMillis", "this", "scope", "retryStrategy", "cachedOrchestrator", "connectionTimeoutInMillis", "cachedOrchestrator", "cachedOrchestrator", "hub", "connectionResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$0", "L$1", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeHeadlessImpl.this.connect(null, null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connect$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 0, 1, 1, 1, 2, 3}, l = {225, 230, 233, 241}, m = "connect", n = {"this", "retryStrategy", "connectionTimeoutInMillis", "this", "orchestrator", "connectRetryStrategy", "orchestrator", "$this$onFailure$iv"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "L$0", "L$0"})
    static final class AnonymousClass2 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeHeadlessImpl.this.connect(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connectToDevice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 0, 0, 0, 0}, l = {272, 276}, m = "connectToDevice", n = {"this", "device", "scope", "retryStrategyType", "deviceCoroutineScope", "connectionTimeoutInMillis"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
    static final class C00371 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C00371(Continuation<? super C00371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeHeadlessImpl.this.connectToDevice(null, null, null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$enableLeds$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0}, l = {467, 469}, m = "enableLeds", n = {"enable"}, s = {"Z$0"})
    static final class C00391 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00391(Continuation<? super C00391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeHeadlessImpl.this.enableLeds(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$getDeviceBatteryStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {}, l = {316, 317}, m = "getDeviceBatteryStatus", n = {}, s = {})
    static final class C00411 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00411(Continuation<? super C00411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeHeadlessImpl.this.getDeviceBatteryStatus(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$getDeviceStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {}, l = {371, 371}, m = "getDeviceStatus", n = {}, s = {})
    static final class C00421 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00421(Continuation<? super C00421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeHeadlessImpl.this.getDeviceStatus(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$getPreviouslyBondedDevices$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0}, l = {155, 161}, m = "getPreviouslyBondedDevices", n = {"this"}, s = {"L$0"})
    static final class C00431 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00431(Continuation<? super C00431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeHeadlessImpl.this.getPreviouslyBondedDevices(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$setGestureAccessibility$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0}, l = {441, 443}, m = "setGestureAccessibility", n = {"enabled"}, s = {"Z$0"})
    static final class C00441 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00441(Continuation<? super C00441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeHeadlessImpl.this.setGestureAccessibility(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$setHapticFeedbackEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0}, l = {382, 383}, m = "setHapticFeedbackEnabled", n = {"enabled"}, s = {"Z$0"})
    static final class C00451 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00451(Continuation<? super C00451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeHeadlessImpl.this.setHapticFeedbackEnabled(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$setInParkExperiencesEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0}, l = {397, 398}, m = "setInParkExperiencesEnabled", n = {"enabled"}, s = {"Z$0"})
    static final class C00461 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00461(Continuation<? super C00461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeHeadlessImpl.this.setInParkExperiencesEnabled(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$setReducedBrightness$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0}, l = {453, 455}, m = "setReducedBrightness", n = {"enabled"}, s = {"Z$0"})
    static final class C00471 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00471(Continuation<? super C00471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeHeadlessImpl.this.setReducedBrightness(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$startAssetUpdate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0}, l = {412, 412}, m = "startAssetUpdate", n = {"coroutineScope", "assetUpdateConfig"}, s = {"L$0", "L$1"})
    static final class C00481 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00481(Continuation<? super C00481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeHeadlessImpl.this.startAssetUpdate(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$updateFirmware$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 0}, l = {344, 345}, m = "updateFirmware", n = {"coroutineScope", "version", "firmwareFile"}, s = {"L$0", "L$1", "L$2"})
    static final class C00491 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00491(Continuation<? super C00491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeHeadlessImpl.this.updateFirmware(null, null, null, null, this);
        }
    }

    public HawkeyeHeadlessImpl(Context context, HawkeyeDeviceStatesDatabase deviceStateDb) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceStateDb, "deviceStateDb");
        this.deviceStateDb = deviceStateDb;
        this.apiScope = CoroutineScopeKt.MainScope();
        Context appContext = context.getApplicationContext();
        this.appContext = appContext;
        HawkeyeDeviceStateDao deviceStateDao = deviceStateDb.getDeviceStateDao();
        HawkeyeRemoveInvalidDeviceStatesUseCase hawkeyeRemoveInvalidDeviceStatesUseCase = new HawkeyeRemoveInvalidDeviceStatesUseCase(deviceStateDao);
        this.handshakeInfoRepository = new HawkeyeRoomHandshakeInformationRepository(deviceStateDb.getDevieceHandshakeInformationDao());
        this.findDeviceTokensExpiringBy = new HawkeyeFindDeviceTokensExpiringByUseCase(deviceStateDao, hawkeyeRemoveInvalidDeviceStatesUseCase);
        this.completeBondedDeviceInformation = new HawkeyeCompleteBondedDevicesWithDbStateUseCase(deviceStateDao, hawkeyeRemoveInvalidDeviceStatesUseCase);
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        this.permissionsAndFeaturesChecker = new HawkeyeHeadlessPermissionsAndFeaturesCheckerImpl(appContext);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void initialize(Set<? extends HawkeyeBleEventLogger> bleLoggers, Set<? extends HawkeyeAGTEventLogger> agtLoggers) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(bleLoggers, "bleLoggers");
        Intrinsics.checkNotNullParameter(agtLoggers, "agtLoggers");
        initialize(bleLoggers, agtLoggers, 30000L);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void initialize(Set<? extends HawkeyeBleEventLogger> bleLoggers, Set<? extends HawkeyeAGTEventLogger> agtLoggers, long bandConnectionKeepAliveTimeout) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(bleLoggers, "bleLoggers");
        Intrinsics.checkNotNullParameter(agtLoggers, "agtLoggers");
        HawkeyeAGTLogger hawkeyeAGTLogger = null;
        this.bleLogger = new HawkeyeBleLoggerImpl(null, bleLoggers, 1, null);
        this.agtLogger = new HawkeyeAGTLoggerImpl(null, agtLoggers, 1, null);
        HawkeyeBleLogger hawkeyeBleLogger = this.bleLogger;
        if (hawkeyeBleLogger == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleLogger");
            hawkeyeBleLogger = null;
        }
        HawkeyeBleLogger hawkeyeBleLogger2 = this.bleLogger;
        if (hawkeyeBleLogger2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleLogger");
            hawkeyeBleLogger2 = null;
        }
        this.centralManager = new BleCentralManagerImpl(hawkeyeBleLogger, new BleScannerImpl(hawkeyeBleLogger2, this.permissionsAndFeaturesChecker), this.permissionsAndFeaturesChecker);
        HawkeyeAGTLogger hawkeyeAGTLogger2 = this.agtLogger;
        if (hawkeyeAGTLogger2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
        } else {
            hawkeyeAGTLogger = hawkeyeAGTLogger2;
        }
        this.deviceOrchestratorCacheManager = new HawkeyeDeviceOrchestratorCacheManagerImpl(hawkeyeAGTLogger, bandConnectionKeepAliveTimeout);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless
    public HawkeyeReadyToQueryStatus getReadyToQueryStatus() throws NoWhenBranchMatchedException {
        HawkeyeResult<Unit> hawkeyeResultCheckPermissionsAndFeaturesEnabled = this.permissionsAndFeaturesChecker.checkPermissionsAndFeaturesEnabled();
        if (hawkeyeResultCheckPermissionsAndFeaturesEnabled instanceof HawkeyeResult.Failure) {
            Exception exception = ((HawkeyeResult.Failure) hawkeyeResultCheckPermissionsAndFeaturesEnabled).getException();
            if (exception instanceof HawkeyePermissionsException) {
                return new HawkeyeReadyToQueryStatus.PermissionsNeeded((HawkeyePermissionsException) exception);
            }
            return new HawkeyeReadyToQueryStatus.Unknown(exception);
        }
        if (hawkeyeResultCheckPermissionsAndFeaturesEnabled instanceof HawkeyeResult.Success) {
            return HawkeyeReadyToQueryStatus.Ready.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$findDevices$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$findDevices$1", f = "HawkeyeHeadlessImpl.kt", i = {}, l = {128, 144}, m = "invokeSuspend", n = {}, s = {})
    static final class C00401 extends SuspendLambda implements Function2<FlowCollector<? super HawkeyeResult<? extends List<? extends HawkeyeDevice>>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C00401(Continuation<? super C00401> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00401 c00401 = HawkeyeHeadlessImpl.this.new C00401(continuation);
            c00401.L$0 = obj;
            return c00401;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super HawkeyeResult<? extends List<? extends HawkeyeDevice>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super HawkeyeResult<? extends List<HawkeyeDevice>>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super HawkeyeResult<? extends List<HawkeyeDevice>>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C00401) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
        
            if (r1.collect(r2, r11) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
        
            if (r12.emit(r1, r11) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws UninitializedPropertyAccessException {
            BleCentralManager bleCentralManager;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final FlowCollector flowCollector = (FlowCollector) this.L$0;
                BleCentralManager bleCentralManager2 = HawkeyeHeadlessImpl.this.centralManager;
                if (bleCentralManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("centralManager");
                    bleCentralManager = null;
                } else {
                    bleCentralManager = bleCentralManager2;
                }
                HawkeyeResult hawkeyeResultScan$default = BleCentralManager.DefaultImpls.scan$default(bleCentralManager, 0L, null, 3, null);
                if (hawkeyeResultScan$default instanceof HawkeyeResult.Success) {
                    Flow flowCatch = FlowKt.catch((Flow) ((HawkeyeResult.Success) hawkeyeResultScan$default).getData(), new C00011(flowCollector, null));
                    FlowCollector flowCollector2 = new FlowCollector() { // from class: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl.findDevices.1.2
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((List<Advertisement>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(List<Advertisement> list, Continuation<? super Unit> continuation) {
                            FlowCollector<HawkeyeResult<? extends List<HawkeyeDevice>>> flowCollector3 = flowCollector;
                            List<Advertisement> list2 = list;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                            for (Advertisement advertisement : list2) {
                                arrayList.add(new HawkeyeDevice(null, HawkeyeDeviceType.BAND, new HawkeyeDevice.Properties(null, null, null, new HawkeyeDevice.BatteryStatus(null, null, 3, null), 7, null), new HawkeyeDevice.HardwareInfo(advertisement.getName(), advertisement.getAddress(), Boxing.boxBoolean(advertisement.getIsBonded()), null, null, 24, null), new HawkeyeDevice.Versions(null, null, 3, null)));
                            }
                            Object objEmit = flowCollector3.emit(new HawkeyeResult.Success(arrayList), continuation);
                            return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                } else if (hawkeyeResultScan$default instanceof HawkeyeResult.Failure) {
                    this.label = 2;
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$findDevices$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/disney/wdpro/hawkeye/headless/ble/Advertisement;", "e", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$findDevices$1$1", f = "HawkeyeHeadlessImpl.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
        static final class C00011 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends Advertisement>>, Throwable, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<HawkeyeResult<? extends List<HawkeyeDevice>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C00011(FlowCollector<? super HawkeyeResult<? extends List<HawkeyeDevice>>> flowCollector, Continuation<? super C00011> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends Advertisement>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<Advertisement>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<Advertisement>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                C00011 c00011 = new C00011(this.$$this$flow, continuation);
                c00011.L$0 = th;
                return c00011.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Throwable th = (Throwable) this.L$0;
                    FlowCollector<HawkeyeResult<? extends List<HawkeyeDevice>>> flowCollector = this.$$this$flow;
                    HawkeyeResult.Failure failure = new HawkeyeResult.Failure(new Exception(th));
                    this.label = 1;
                    if (flowCollector.emit(failure, this) == coroutine_suspended) {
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
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless
    public Flow<HawkeyeResult<List<HawkeyeDevice>>> findDevices() {
        return FlowKt.flow(new C00401(null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
    
        if (r10 == r1) goto L37;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless
    @SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPreviouslyBondedDevices(Continuation<? super HawkeyeResult<? extends List<HawkeyeDevice>>> continuation) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
        C00431 c00431;
        if (continuation instanceof C00431) {
            c00431 = (C00431) continuation;
            int i = c00431.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00431.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00431 = new C00431(continuation);
            }
        } else {
            c00431 = new C00431(continuation);
        }
        Object bondedDevices = c00431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00431.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(bondedDevices);
            BleCentralManager bleCentralManager = this.centralManager;
            if (bleCentralManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("centralManager");
                bleCentralManager = null;
            }
            c00431.L$0 = this;
            c00431.label = 1;
            bondedDevices = bleCentralManager.getBondedDevices(c00431);
            if (bondedDevices != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = (HawkeyeHeadlessImpl) c00431.L$0;
            ResultKt.throwOnFailure(bondedDevices);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(bondedDevices);
        }
        return new HawkeyeResult.Success((List) bondedDevices);
        HawkeyeResult hawkeyeResult = (HawkeyeResult) bondedDevices;
        if (hawkeyeResult instanceof HawkeyeResult.Failure) {
            return hawkeyeResult;
        }
        if (!(hawkeyeResult instanceof HawkeyeResult.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        Iterable iterable = (Iterable) ((HawkeyeResult.Success) hawkeyeResult).getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
            if (bluetoothDevice.getName() != null) {
                String name = bluetoothDevice.getName();
                Intrinsics.checkNotNullExpressionValue(name, "it.name");
                if (StringsKt.contains$default(name, "MagicBand", false, 2, (Object) null)) {
                    arrayList.add(obj);
                }
            }
        }
        HawkeyeCompleteBondedDevicesWithDbStateUseCase hawkeyeCompleteBondedDevicesWithDbStateUseCase = this.completeBondedDeviceInformation;
        c00431.L$0 = null;
        c00431.label = 2;
        bondedDevices = hawkeyeCompleteBondedDevicesWithDbStateUseCase.invoke(arrayList, c00431);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:34:0x00df  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:40:0x011f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0130  */
    /* JADX WARN: Code duplicated, block: B:45:0x0134  */
    /* JADX WARN: Code duplicated, block: B:51:0x015f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0163  */
    /* JADX WARN: Code duplicated, block: B:57:0x0195  */
    /* JADX WARN: Code duplicated, block: B:60:0x019f  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x01be  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0151, code lost:
    
        if (r0.registerSubscriberForHub(r8, r10) == r2) goto L75;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object connect(CoroutineScope coroutineScope, HawkeyeDevice hawkeyeDevice, long j, HawkeyeConnectionRetryStrategyType hawkeyeConnectionRetryStrategyType, Continuation<? super HawkeyeResult<? extends MagicBandPlusHub>> continuation) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
        AnonymousClass1 anonymousClass1;
        CoroutineScope coroutineScope2;
        HawkeyeHeadlessImpl hawkeyeHeadlessImpl;
        String str;
        HawkeyeConnectionRetryStrategyType hawkeyeConnectionRetryStrategyType2;
        HawkeyeDevice hawkeyeDevice2;
        long j2;
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator;
        HawkeyeAGTLogger hawkeyeAGTLogger;
        Object objConnectToDevice;
        HawkeyeAGTLogger hawkeyeAGTLogger2;
        Object objIsDeviceConnected;
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator2;
        HawkeyeHeadlessImpl hawkeyeHeadlessImpl2;
        HawkeyeConnectionRetryStrategyType hawkeyeConnectionRetryStrategyType3;
        CoroutineScope coroutineScope3;
        long j3;
        String str2;
        HawkeyeAGTLogger hawkeyeAGTLogger3;
        MagicBandPlusHub hub;
        Object objConnect;
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator3;
        MagicBandPlusHub magicBandPlusHub;
        HawkeyeAGTLogger hawkeyeAGTLogger4;
        HawkeyeResult hawkeyeResult;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String deviceAddress = hawkeyeDevice.getHardwareInfo().getDeviceAddress();
                if (deviceAddress == null) {
                    return new HawkeyeResult.Failure(new HawkeyeConnectionException("MAC address was null!"));
                }
                HawkeyeDeviceOrchestratorCacheManager hawkeyeDeviceOrchestratorCacheManager = this.deviceOrchestratorCacheManager;
                if (hawkeyeDeviceOrchestratorCacheManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                    hawkeyeDeviceOrchestratorCacheManager = null;
                }
                anonymousClass2.L$0 = this;
                coroutineScope2 = coroutineScope;
                anonymousClass2.L$1 = coroutineScope2;
                anonymousClass2.L$2 = hawkeyeDevice;
                anonymousClass2.L$3 = hawkeyeConnectionRetryStrategyType;
                anonymousClass2.L$4 = deviceAddress;
                anonymousClass2.J$0 = j;
                anonymousClass2.label = 1;
                Object orchestratorByDeviceAddress = hawkeyeDeviceOrchestratorCacheManager.getOrchestratorByDeviceAddress(deviceAddress, anonymousClass2);
                if (orchestratorByDeviceAddress != coroutine_suspended) {
                    hawkeyeHeadlessImpl = this;
                    str = deviceAddress;
                    obj = orchestratorByDeviceAddress;
                    hawkeyeConnectionRetryStrategyType2 = hawkeyeConnectionRetryStrategyType;
                    hawkeyeDevice2 = hawkeyeDevice;
                    j2 = j;
                    hawkeyeDeviceOrchestrator = (HawkeyeDeviceOrchestrator) obj;
                    if (hawkeyeDeviceOrchestrator != null) {
                        hawkeyeAGTLogger2 = hawkeyeHeadlessImpl.agtLogger;
                        if (hawkeyeAGTLogger2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                            hawkeyeAGTLogger2 = null;
                        }
                        hawkeyeAGTLogger2.log(new HawkeyeAGTLogEvent.OrchestratorConnectionEvent("Found cached Orchestrator: " + hawkeyeDeviceOrchestrator.getHub().getId()));
                        anonymousClass2.L$0 = hawkeyeHeadlessImpl;
                        anonymousClass2.L$1 = coroutineScope2;
                        anonymousClass2.L$2 = hawkeyeConnectionRetryStrategyType2;
                        anonymousClass2.L$3 = hawkeyeDeviceOrchestrator;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.J$0 = j2;
                        anonymousClass2.label = 2;
                        objIsDeviceConnected = hawkeyeDeviceOrchestrator.isDeviceConnected(anonymousClass2);
                        if (objIsDeviceConnected != coroutine_suspended) {
                            obj = objIsDeviceConnected;
                            hawkeyeDeviceOrchestrator2 = hawkeyeDeviceOrchestrator;
                            HawkeyeConnectionRetryStrategyType hawkeyeConnectionRetryStrategyType4 = hawkeyeConnectionRetryStrategyType2;
                            hawkeyeHeadlessImpl2 = hawkeyeHeadlessImpl;
                            hawkeyeConnectionRetryStrategyType3 = hawkeyeConnectionRetryStrategyType4;
                            coroutineScope3 = coroutineScope2;
                            j3 = j2;
                            if (((Boolean) obj).booleanValue()) {
                                hawkeyeAGTLogger4 = hawkeyeHeadlessImpl2.agtLogger;
                                if (hawkeyeAGTLogger4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException(str2);
                                    hawkeyeAGTLogger4 = null;
                                }
                                hawkeyeAGTLogger4.log(new HawkeyeAGTLogEvent.OrchestratorConnectionEvent("Device was connected, registering subscriber and returning hub"));
                                anonymousClass2.L$0 = hawkeyeDeviceOrchestrator2;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.label = 3;
                                break;
                            } else {
                                hawkeyeAGTLogger3 = hawkeyeHeadlessImpl2.agtLogger;
                                if (hawkeyeAGTLogger3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException(str2);
                                    hawkeyeAGTLogger3 = null;
                                }
                                hawkeyeAGTLogger3.log(new HawkeyeAGTLogEvent.OrchestratorConnectionEvent("Device was not connected, connecting"));
                                hub = hawkeyeDeviceOrchestrator2.getHub();
                                MagicBandPlusHub hub2 = hawkeyeDeviceOrchestrator2.getHub();
                                anonymousClass2.L$0 = hawkeyeDeviceOrchestrator2;
                                anonymousClass2.L$1 = hub;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.label = 4;
                                objConnect = hawkeyeHeadlessImpl2.connect(hub2, j3, hawkeyeConnectionRetryStrategyType3, anonymousClass2);
                                if (objConnect != coroutine_suspended) {
                                    hawkeyeDeviceOrchestrator3 = hawkeyeDeviceOrchestrator2;
                                    magicBandPlusHub = hub;
                                    obj = objConnect;
                                    hawkeyeResult = (HawkeyeResult) obj;
                                    if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                                        anonymousClass2.L$0 = hawkeyeResult;
                                        anonymousClass2.L$1 = null;
                                        anonymousClass2.label = 5;
                                        if (hawkeyeDeviceOrchestrator3.disconnectDevice(anonymousClass2) != coroutine_suspended) {
                                            return hawkeyeResult;
                                        }
                                    } else {
                                        if (hawkeyeResult instanceof HawkeyeResult.Success) {
                                            return new HawkeyeResult.Success(magicBandPlusHub);
                                        }
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                            }
                        }
                    } else {
                        hawkeyeAGTLogger = hawkeyeHeadlessImpl.agtLogger;
                        if (hawkeyeAGTLogger == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str2);
                            hawkeyeAGTLogger = null;
                        }
                        hawkeyeAGTLogger.log(new HawkeyeAGTLogEvent.OrchestratorConnectionEvent("Orchestrator not found, trying to create one"));
                        anonymousClass2.L$0 = null;
                        anonymousClass2.L$1 = null;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.label = 6;
                        objConnectToDevice = hawkeyeHeadlessImpl.connectToDevice(hawkeyeDevice2, str, coroutineScope2, j2, hawkeyeConnectionRetryStrategyType2, anonymousClass2);
                        if (objConnectToDevice == coroutine_suspended) {
                            return objConnectToDevice;
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                long j4 = anonymousClass2.J$0;
                str = (String) anonymousClass2.L$4;
                HawkeyeConnectionRetryStrategyType hawkeyeConnectionRetryStrategyType5 = (HawkeyeConnectionRetryStrategyType) anonymousClass2.L$3;
                HawkeyeDevice hawkeyeDevice3 = (HawkeyeDevice) anonymousClass2.L$2;
                CoroutineScope coroutineScope4 = (CoroutineScope) anonymousClass2.L$1;
                HawkeyeHeadlessImpl hawkeyeHeadlessImpl3 = (HawkeyeHeadlessImpl) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                hawkeyeConnectionRetryStrategyType2 = hawkeyeConnectionRetryStrategyType5;
                hawkeyeHeadlessImpl = hawkeyeHeadlessImpl3;
                hawkeyeDevice2 = hawkeyeDevice3;
                j2 = j4;
                coroutineScope2 = coroutineScope4;
                hawkeyeDeviceOrchestrator = (HawkeyeDeviceOrchestrator) obj;
                if (hawkeyeDeviceOrchestrator != null) {
                    hawkeyeAGTLogger2 = hawkeyeHeadlessImpl.agtLogger;
                    if (hawkeyeAGTLogger2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                        hawkeyeAGTLogger2 = null;
                    }
                    hawkeyeAGTLogger2.log(new HawkeyeAGTLogEvent.OrchestratorConnectionEvent("Found cached Orchestrator: " + hawkeyeDeviceOrchestrator.getHub().getId()));
                    anonymousClass2.L$0 = hawkeyeHeadlessImpl;
                    anonymousClass2.L$1 = coroutineScope2;
                    anonymousClass2.L$2 = hawkeyeConnectionRetryStrategyType2;
                    anonymousClass2.L$3 = hawkeyeDeviceOrchestrator;
                    anonymousClass2.L$4 = null;
                    anonymousClass2.J$0 = j2;
                    anonymousClass2.label = 2;
                    objIsDeviceConnected = hawkeyeDeviceOrchestrator.isDeviceConnected(anonymousClass2);
                    if (objIsDeviceConnected != coroutine_suspended) {
                        obj = objIsDeviceConnected;
                        hawkeyeDeviceOrchestrator2 = hawkeyeDeviceOrchestrator;
                        HawkeyeConnectionRetryStrategyType hawkeyeConnectionRetryStrategyType6 = hawkeyeConnectionRetryStrategyType2;
                        hawkeyeHeadlessImpl2 = hawkeyeHeadlessImpl;
                        hawkeyeConnectionRetryStrategyType3 = hawkeyeConnectionRetryStrategyType6;
                        coroutineScope3 = coroutineScope2;
                        j3 = j2;
                        if (((Boolean) obj).booleanValue()) {
                            hawkeyeAGTLogger4 = hawkeyeHeadlessImpl2.agtLogger;
                            if (hawkeyeAGTLogger4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException(str2);
                                hawkeyeAGTLogger4 = null;
                            }
                            hawkeyeAGTLogger4.log(new HawkeyeAGTLogEvent.OrchestratorConnectionEvent("Device was connected, registering subscriber and returning hub"));
                            anonymousClass2.L$0 = hawkeyeDeviceOrchestrator2;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.label = 3;
                            break;
                        } else {
                            hawkeyeAGTLogger3 = hawkeyeHeadlessImpl2.agtLogger;
                            if (hawkeyeAGTLogger3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException(str2);
                                hawkeyeAGTLogger3 = null;
                            }
                            hawkeyeAGTLogger3.log(new HawkeyeAGTLogEvent.OrchestratorConnectionEvent("Device was not connected, connecting"));
                            hub = hawkeyeDeviceOrchestrator2.getHub();
                            MagicBandPlusHub hub3 = hawkeyeDeviceOrchestrator2.getHub();
                            anonymousClass2.L$0 = hawkeyeDeviceOrchestrator2;
                            anonymousClass2.L$1 = hub;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.label = 4;
                            objConnect = hawkeyeHeadlessImpl2.connect(hub3, j3, hawkeyeConnectionRetryStrategyType3, anonymousClass2);
                            if (objConnect != coroutine_suspended) {
                                hawkeyeDeviceOrchestrator3 = hawkeyeDeviceOrchestrator2;
                                magicBandPlusHub = hub;
                                obj = objConnect;
                                hawkeyeResult = (HawkeyeResult) obj;
                                if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                                    anonymousClass2.L$0 = hawkeyeResult;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.label = 5;
                                    if (hawkeyeDeviceOrchestrator3.disconnectDevice(anonymousClass2) != coroutine_suspended) {
                                        return hawkeyeResult;
                                    }
                                } else {
                                    if (hawkeyeResult instanceof HawkeyeResult.Success) {
                                        return new HawkeyeResult.Success(magicBandPlusHub);
                                    }
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                        }
                    }
                } else {
                    hawkeyeAGTLogger = hawkeyeHeadlessImpl.agtLogger;
                    if (hawkeyeAGTLogger == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str2);
                        hawkeyeAGTLogger = null;
                    }
                    hawkeyeAGTLogger.log(new HawkeyeAGTLogEvent.OrchestratorConnectionEvent("Orchestrator not found, trying to create one"));
                    anonymousClass2.L$0 = null;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.L$4 = null;
                    anonymousClass2.label = 6;
                    objConnectToDevice = hawkeyeHeadlessImpl.connectToDevice(hawkeyeDevice2, str, coroutineScope2, j2, hawkeyeConnectionRetryStrategyType2, anonymousClass2);
                    if (objConnectToDevice == coroutine_suspended) {
                        return objConnectToDevice;
                    }
                }
                return coroutine_suspended;
            case 2:
                j3 = anonymousClass2.J$0;
                hawkeyeDeviceOrchestrator2 = (HawkeyeDeviceOrchestrator) anonymousClass2.L$3;
                hawkeyeConnectionRetryStrategyType3 = (HawkeyeConnectionRetryStrategyType) anonymousClass2.L$2;
                coroutineScope3 = (CoroutineScope) anonymousClass2.L$1;
                hawkeyeHeadlessImpl2 = (HawkeyeHeadlessImpl) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                str2 = "agtLogger";
                if (((Boolean) obj).booleanValue()) {
                    hawkeyeAGTLogger4 = hawkeyeHeadlessImpl2.agtLogger;
                    if (hawkeyeAGTLogger4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str2);
                        hawkeyeAGTLogger4 = null;
                    }
                    hawkeyeAGTLogger4.log(new HawkeyeAGTLogEvent.OrchestratorConnectionEvent("Device was connected, registering subscriber and returning hub"));
                    anonymousClass2.L$0 = hawkeyeDeviceOrchestrator2;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.label = 3;
                    break;
                } else {
                    hawkeyeAGTLogger3 = hawkeyeHeadlessImpl2.agtLogger;
                    if (hawkeyeAGTLogger3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str2);
                        hawkeyeAGTLogger3 = null;
                    }
                    hawkeyeAGTLogger3.log(new HawkeyeAGTLogEvent.OrchestratorConnectionEvent("Device was not connected, connecting"));
                    hub = hawkeyeDeviceOrchestrator2.getHub();
                    MagicBandPlusHub hub4 = hawkeyeDeviceOrchestrator2.getHub();
                    anonymousClass2.L$0 = hawkeyeDeviceOrchestrator2;
                    anonymousClass2.L$1 = hub;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.label = 4;
                    objConnect = hawkeyeHeadlessImpl2.connect(hub4, j3, hawkeyeConnectionRetryStrategyType3, anonymousClass2);
                    if (objConnect != coroutine_suspended) {
                        hawkeyeDeviceOrchestrator3 = hawkeyeDeviceOrchestrator2;
                        magicBandPlusHub = hub;
                        obj = objConnect;
                        hawkeyeResult = (HawkeyeResult) obj;
                        if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                            anonymousClass2.L$0 = hawkeyeResult;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.label = 5;
                            if (hawkeyeDeviceOrchestrator3.disconnectDevice(anonymousClass2) != coroutine_suspended) {
                                return hawkeyeResult;
                            }
                        } else {
                            if (hawkeyeResult instanceof HawkeyeResult.Success) {
                                return new HawkeyeResult.Success(magicBandPlusHub);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                }
                return coroutine_suspended;
            case 3:
                hawkeyeDeviceOrchestrator2 = (HawkeyeDeviceOrchestrator) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                return new HawkeyeResult.Success(hawkeyeDeviceOrchestrator2.getHub());
            case 4:
                magicBandPlusHub = (MagicBandPlusHub) anonymousClass2.L$1;
                hawkeyeDeviceOrchestrator3 = (HawkeyeDeviceOrchestrator) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                hawkeyeResult = (HawkeyeResult) obj;
                if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                    anonymousClass2.L$0 = hawkeyeResult;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.label = 5;
                    if (hawkeyeDeviceOrchestrator3.disconnectDevice(anonymousClass2) != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return hawkeyeResult;
                }
                if (hawkeyeResult instanceof HawkeyeResult.Success) {
                    return new HawkeyeResult.Success(magicBandPlusHub);
                }
                throw new NoWhenBranchMatchedException();
            case 5:
                HawkeyeResult hawkeyeResult2 = (HawkeyeResult) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                return hawkeyeResult2;
            case 6:
                ResultKt.throwOnFailure(obj);
                return obj;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d6 A[PHI: r10 r14
  0x00d6: PHI (r10v6 com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator) = 
  (r10v5 com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator)
  (r10v7 com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator)
 binds: [B:36:0x00b3, B:44:0x00d3] A[DONT_GENERATE, DONT_INLINE]
  0x00d6: PHI (r14v13 com.disney.wdpro.hawkeye.headless.result.HawkeyeResult) = 
  (r14v11 com.disney.wdpro.hawkeye.headless.result.HawkeyeResult)
  (r14v15 com.disney.wdpro.hawkeye.headless.result.HawkeyeResult)
 binds: [B:36:0x00b3, B:44:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00da  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless
    public Object connect(MagicBandPlusHub magicBandPlusHub, long j, HawkeyeConnectionRetryStrategyType hawkeyeConnectionRetryStrategyType, Continuation<? super HawkeyeResult<Unit>> continuation) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
        AnonymousClass2 anonymousClass2;
        HawkeyeHeadlessImpl hawkeyeHeadlessImpl;
        ConnectionRetryStrategy connectionRetryStrategy;
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator;
        HawkeyeResult hawkeyeResult;
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator2;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            int i = anonymousClass2.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass2.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
        Object orchestratorByHubId = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 != 0) {
            if (i2 == 1) {
                j = anonymousClass2.J$0;
                hawkeyeConnectionRetryStrategyType = (HawkeyeConnectionRetryStrategyType) anonymousClass2.L$1;
                this = (HawkeyeHeadlessImpl) anonymousClass2.L$0;
                ResultKt.throwOnFailure(orchestratorByHubId);
            } else {
                if (i2 == 2) {
                    connectionRetryStrategy = (ConnectionRetryStrategy) anonymousClass2.L$2;
                    hawkeyeDeviceOrchestrator = (HawkeyeDeviceOrchestrator) anonymousClass2.L$1;
                    hawkeyeHeadlessImpl = (HawkeyeHeadlessImpl) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(orchestratorByHubId);
                    hawkeyeResult = (HawkeyeResult) orchestratorByHubId;
                    if (!(hawkeyeResult instanceof HawkeyeResult.Failure)) {
                        if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                            ((HawkeyeResult.Failure) hawkeyeResult).getException();
                            anonymousClass2.L$0 = hawkeyeResult;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.label = 4;
                            if (hawkeyeDeviceOrchestrator.disconnectDevice(anonymousClass2) == coroutine_suspended) {
                            }
                        }
                        return hawkeyeResult;
                    }
                    if (hawkeyeResult instanceof HawkeyeResult.Success) {
                        CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(connectionRetryStrategy, hawkeyeDeviceOrchestrator, hawkeyeHeadlessImpl, null);
                        anonymousClass2.L$0 = hawkeyeDeviceOrchestrator;
                        anonymousClass2.L$1 = null;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.label = 3;
                        orchestratorByHubId = BuildersKt.withContext(coroutineDispatcher, anonymousClass3, anonymousClass2);
                        if (orchestratorByHubId != coroutine_suspended) {
                            hawkeyeDeviceOrchestrator2 = hawkeyeDeviceOrchestrator;
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    return coroutine_suspended;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    HawkeyeResult hawkeyeResult2 = (HawkeyeResult) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(orchestratorByHubId);
                    return hawkeyeResult2;
                }
                hawkeyeDeviceOrchestrator2 = (HawkeyeDeviceOrchestrator) anonymousClass2.L$0;
                ResultKt.throwOnFailure(orchestratorByHubId);
            }
            hawkeyeResult = (HawkeyeResult) orchestratorByHubId;
            hawkeyeDeviceOrchestrator = hawkeyeDeviceOrchestrator2;
            if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                ((HawkeyeResult.Failure) hawkeyeResult).getException();
                anonymousClass2.L$0 = hawkeyeResult;
                anonymousClass2.L$1 = null;
                anonymousClass2.L$2 = null;
                anonymousClass2.label = 4;
                if (hawkeyeDeviceOrchestrator.disconnectDevice(anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return hawkeyeResult;
        }
        ResultKt.throwOnFailure(orchestratorByHubId);
        HawkeyeDeviceOrchestratorCacheManager hawkeyeDeviceOrchestratorCacheManager = this.deviceOrchestratorCacheManager;
        if (hawkeyeDeviceOrchestratorCacheManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            hawkeyeDeviceOrchestratorCacheManager = null;
        }
        UUID id = magicBandPlusHub.getId();
        anonymousClass2.L$0 = this;
        anonymousClass2.L$1 = hawkeyeConnectionRetryStrategyType;
        anonymousClass2.J$0 = j;
        anonymousClass2.label = 1;
        orchestratorByHubId = hawkeyeDeviceOrchestratorCacheManager.getOrchestratorByHubId(id, anonymousClass2);
        if (orchestratorByHubId != coroutine_suspended) {
        }
        return coroutine_suspended;
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator3 = (HawkeyeDeviceOrchestrator) orchestratorByHubId;
        if (hawkeyeDeviceOrchestrator3 == null) {
            return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
        }
        ConnectionRetryStrategy connectionRetryStrategy2 = this.getConnectionRetryStrategy(j, hawkeyeConnectionRetryStrategyType);
        anonymousClass2.L$0 = this;
        anonymousClass2.L$1 = hawkeyeDeviceOrchestrator3;
        anonymousClass2.L$2 = connectionRetryStrategy2;
        anonymousClass2.label = 2;
        Object objConnect = hawkeyeDeviceOrchestrator3.connect(anonymousClass2);
        if (objConnect != coroutine_suspended) {
            hawkeyeHeadlessImpl = this;
            connectionRetryStrategy = connectionRetryStrategy2;
            hawkeyeDeviceOrchestrator = hawkeyeDeviceOrchestrator3;
            orchestratorByHubId = objConnect;
            hawkeyeResult = (HawkeyeResult) orchestratorByHubId;
            if (!(hawkeyeResult instanceof HawkeyeResult.Failure)) {
                if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                    ((HawkeyeResult.Failure) hawkeyeResult).getException();
                    anonymousClass2.L$0 = hawkeyeResult;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.label = 4;
                    if (hawkeyeDeviceOrchestrator.disconnectDevice(anonymousClass2) == coroutine_suspended) {
                    }
                }
                return hawkeyeResult;
            }
            if (hawkeyeResult instanceof HawkeyeResult.Success) {
                CoroutineDispatcher coroutineDispatcher2 = Dispatchers.getDefault();
                AnonymousClass3 anonymousClass4 = new AnonymousClass3(connectionRetryStrategy, hawkeyeDeviceOrchestrator, hawkeyeHeadlessImpl, null);
                anonymousClass2.L$0 = hawkeyeDeviceOrchestrator;
                anonymousClass2.L$1 = null;
                anonymousClass2.L$2 = null;
                anonymousClass2.label = 3;
                orchestratorByHubId = BuildersKt.withContext(coroutineDispatcher2, anonymousClass4, anonymousClass2);
                if (orchestratorByHubId != coroutine_suspended) {
                    hawkeyeDeviceOrchestrator2 = hawkeyeDeviceOrchestrator;
                    hawkeyeResult = (HawkeyeResult) orchestratorByHubId;
                    hawkeyeDeviceOrchestrator = hawkeyeDeviceOrchestrator2;
                    if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                        ((HawkeyeResult.Failure) hawkeyeResult).getException();
                        anonymousClass2.L$0 = hawkeyeResult;
                        anonymousClass2.L$1 = null;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.label = 4;
                        if (hawkeyeDeviceOrchestrator.disconnectDevice(anonymousClass2) == coroutine_suspended) {
                        }
                    }
                    return hawkeyeResult;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connect$3, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connect$3", f = "HawkeyeHeadlessImpl.kt", i = {}, l = {235}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HawkeyeResult<? extends Unit>>, Object> {
        final /* synthetic */ ConnectionRetryStrategy $connectRetryStrategy;
        final /* synthetic */ HawkeyeDeviceOrchestrator $orchestrator;
        int label;
        final /* synthetic */ HawkeyeHeadlessImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ConnectionRetryStrategy connectionRetryStrategy, HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator, HawkeyeHeadlessImpl hawkeyeHeadlessImpl, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$connectRetryStrategy = connectionRetryStrategy;
            this.$orchestrator = hawkeyeDeviceOrchestrator;
            this.this$0 = hawkeyeHeadlessImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$connectRetryStrategy, this.$orchestrator, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super HawkeyeResult<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super HawkeyeResult<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super HawkeyeResult<Unit>> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            ConnectionRetryStrategy connectionRetryStrategy = this.$connectRetryStrategy;
            HawkeyeAGTPeripheral peripheral = this.$orchestrator.getPeripheral();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            Object objWaitForConnection = connectionRetryStrategy.waitForConnection(peripheral, anonymousClass1, this);
            return objWaitForConnection == coroutine_suspended ? coroutine_suspended : objWaitForConnection;
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connect$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;"}, k = 3, mv = {1, 7, 1}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connect$3$1", f = "HawkeyeHeadlessImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<HawkeyeAGTPeripheral, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ HawkeyeHeadlessImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(HawkeyeHeadlessImpl hawkeyeHeadlessImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = hawkeyeHeadlessImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(hawkeyeAGTPeripheral, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws UninitializedPropertyAccessException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    HawkeyeAGTPeripheral hawkeyeAGTPeripheral = (HawkeyeAGTPeripheral) this.L$0;
                    HawkeyeAGTLogger hawkeyeAGTLogger = this.this$0.agtLogger;
                    if (hawkeyeAGTLogger == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                        hawkeyeAGTLogger = null;
                    }
                    hawkeyeAGTLogger.log(new HawkeyeAGTLogEvent.DeviceReadyEvent("Device connected " + hawkeyeAGTPeripheral.getVid()));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d1, code lost:
    
        if (r0 == r2) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object connectToDevice(HawkeyeDevice hawkeyeDevice, String str, CoroutineScope coroutineScope, long j, HawkeyeConnectionRetryStrategyType hawkeyeConnectionRetryStrategyType, Continuation<? super HawkeyeResult<? extends MagicBandPlusHub>> continuation) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
        C00371 c00371;
        CoroutineScope coroutineScopeMainScope;
        HawkeyeConnectionRetryStrategyType hawkeyeConnectionRetryStrategyType2;
        long j2;
        CoroutineScope coroutineScope2;
        if (continuation instanceof C00371) {
            c00371 = (C00371) continuation;
            int i = c00371.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00371.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00371 = new C00371(continuation);
            }
        } else {
            c00371 = new C00371(continuation);
        }
        Object objConnect = c00371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00371.label;
        if (i2 != 0) {
            if (i2 == 1) {
                long j3 = c00371.J$0;
                coroutineScopeMainScope = (CoroutineScope) c00371.L$4;
                HawkeyeConnectionRetryStrategyType hawkeyeConnectionRetryStrategyType3 = (HawkeyeConnectionRetryStrategyType) c00371.L$3;
                CoroutineScope coroutineScope3 = (CoroutineScope) c00371.L$2;
                HawkeyeDevice hawkeyeDevice2 = (HawkeyeDevice) c00371.L$1;
                HawkeyeHeadlessImpl hawkeyeHeadlessImpl = (HawkeyeHeadlessImpl) c00371.L$0;
                ResultKt.throwOnFailure(objConnect);
                j2 = j3;
                hawkeyeDevice = hawkeyeDevice2;
                this = hawkeyeHeadlessImpl;
                hawkeyeConnectionRetryStrategyType2 = hawkeyeConnectionRetryStrategyType3;
                coroutineScope2 = coroutineScope3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objConnect);
            }
            return (HawkeyeResult) objConnect;
        }
        ResultKt.throwOnFailure(objConnect);
        coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        BleCentralManager bleCentralManager = this.centralManager;
        if (bleCentralManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("centralManager");
            bleCentralManager = null;
        }
        Context appContext = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        c00371.L$0 = this;
        c00371.L$1 = hawkeyeDevice;
        c00371.L$2 = coroutineScope;
        hawkeyeConnectionRetryStrategyType2 = hawkeyeConnectionRetryStrategyType;
        c00371.L$3 = hawkeyeConnectionRetryStrategyType2;
        c00371.L$4 = coroutineScopeMainScope;
        j2 = j;
        c00371.J$0 = j2;
        c00371.label = 1;
        objConnect = bleCentralManager.connect(appContext, str, coroutineScopeMainScope, c00371);
        if (objConnect != coroutine_suspended) {
            coroutineScope2 = coroutineScope;
        }
        return coroutine_suspended;
        HawkeyeResult hawkeyeResult = (HawkeyeResult) objConnect;
        if (hawkeyeResult instanceof HawkeyeResult.Success) {
            BluetoothPeripheral bluetoothPeripheral = (BluetoothPeripheral) ((HawkeyeResult.Success) hawkeyeResult).getData();
            HawkeyeAGTLogger hawkeyeAGTLogger = this.agtLogger;
            if (hawkeyeAGTLogger == null) {
                Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                hawkeyeAGTLogger = null;
            }
            HawkeyeAGTPeripheral aGTPeripheral = HawkeyeAGTPeripheralKt.toAGTPeripheral(bluetoothPeripheral, hawkeyeAGTLogger, coroutineScopeMainScope, this.handshakeInfoRepository);
            ConnectionRetryStrategy connectionRetryStrategy = this.getConnectionRetryStrategy(j2, hawkeyeConnectionRetryStrategyType2);
            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
            C00382 c00382 = new C00382(connectionRetryStrategy, aGTPeripheral, this, hawkeyeDevice, coroutineScopeMainScope, coroutineScope2, null);
            c00371.L$0 = null;
            c00371.L$1 = null;
            c00371.L$2 = null;
            c00371.L$3 = null;
            c00371.L$4 = null;
            c00371.label = 2;
            objConnect = BuildersKt.withContext(coroutineDispatcher, c00382, c00371);
        } else {
            if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                return hawkeyeResult;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connectToDevice$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHubImpl;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connectToDevice$2", f = "HawkeyeHeadlessImpl.kt", i = {1}, l = {277, 296}, m = "invokeSuspend", n = {"$this$onFailure$iv"}, s = {"L$0"})
    static final class C00382 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HawkeyeResult<? extends MagicBandPlusHubImpl>>, Object> {
        final /* synthetic */ ConnectionRetryStrategy $connectionRetryStrategy;
        final /* synthetic */ HawkeyeDevice $device;
        final /* synthetic */ CoroutineScope $deviceCoroutineScope;
        final /* synthetic */ HawkeyeAGTPeripheral $peripheral;
        final /* synthetic */ CoroutineScope $scope;
        Object L$0;
        int label;
        final /* synthetic */ HawkeyeHeadlessImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00382(ConnectionRetryStrategy connectionRetryStrategy, HawkeyeAGTPeripheral hawkeyeAGTPeripheral, HawkeyeHeadlessImpl hawkeyeHeadlessImpl, HawkeyeDevice hawkeyeDevice, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, Continuation<? super C00382> continuation) {
            super(2, continuation);
            this.$connectionRetryStrategy = connectionRetryStrategy;
            this.$peripheral = hawkeyeAGTPeripheral;
            this.this$0 = hawkeyeHeadlessImpl;
            this.$device = hawkeyeDevice;
            this.$deviceCoroutineScope = coroutineScope;
            this.$scope = coroutineScope2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00382(this.$connectionRetryStrategy, this.$peripheral, this.this$0, this.$device, this.$deviceCoroutineScope, this.$scope, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super HawkeyeResult<? extends MagicBandPlusHubImpl>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super HawkeyeResult<MagicBandPlusHubImpl>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super HawkeyeResult<MagicBandPlusHubImpl>> continuation) {
            return ((C00382) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConnectionRetryStrategy connectionRetryStrategy = this.$connectionRetryStrategy;
                HawkeyeAGTPeripheral hawkeyeAGTPeripheral = this.$peripheral;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$device, this.$deviceCoroutineScope, this.$scope, null);
                this.label = 1;
                obj = connectionRetryStrategy.waitForConnection(hawkeyeAGTPeripheral, anonymousClass1, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                HawkeyeResult hawkeyeResult = (HawkeyeResult) this.L$0;
                ResultKt.throwOnFailure(obj);
                return hawkeyeResult;
            }
            ResultKt.throwOnFailure(obj);
            HawkeyeResult hawkeyeResult2 = (HawkeyeResult) obj;
            HawkeyeAGTPeripheral hawkeyeAGTPeripheral2 = this.$peripheral;
            if (hawkeyeResult2 instanceof HawkeyeResult.Failure) {
                ((HawkeyeResult.Failure) hawkeyeResult2).getException();
                this.L$0 = hawkeyeResult2;
                this.label = 2;
                if (hawkeyeAGTPeripheral2.disconnect(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return hawkeyeResult2;
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connectToDevice$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: HawkeyeHeadlessImpl.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHubImpl;", "agtDevice", "Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;"}, k = 3, mv = {1, 7, 1}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connectToDevice$2$1", f = "HawkeyeHeadlessImpl.kt", i = {0, 1, 2}, l = {289, 291, 292}, m = "invokeSuspend", n = {"orchestrator", "orchestrator", "hub"}, s = {"L$0", "L$0", "L$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<HawkeyeAGTPeripheral, Continuation<? super MagicBandPlusHubImpl>, Object> {
            final /* synthetic */ HawkeyeDevice $device;
            final /* synthetic */ CoroutineScope $deviceCoroutineScope;
            final /* synthetic */ CoroutineScope $scope;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ HawkeyeHeadlessImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(HawkeyeHeadlessImpl hawkeyeHeadlessImpl, HawkeyeDevice hawkeyeDevice, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = hawkeyeHeadlessImpl;
                this.$device = hawkeyeDevice;
                this.$deviceCoroutineScope = coroutineScope;
                this.$scope = coroutineScope2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$device, this.$deviceCoroutineScope, this.$scope, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Continuation<? super MagicBandPlusHubImpl> continuation) {
                return ((AnonymousClass1) create(hawkeyeAGTPeripheral, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX WARN: Code duplicated, block: B:29:0x00ac  */
            /* JADX WARN: Code duplicated, block: B:30:0x00b2  */
            /* JADX WARN: Code duplicated, block: B:34:0x00c4 A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws UninitializedPropertyAccessException {
                HawkeyeAGTLogger hawkeyeAGTLogger;
                HawkeyeDeviceOrchestratorImpl hawkeyeDeviceOrchestratorImpl;
                MagicBandPlusHubImpl magicBandPlusHubImpl;
                HawkeyeDeviceOrchestratorCacheManager hawkeyeDeviceOrchestratorCacheManager;
                CoroutineScope coroutineScope;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                HawkeyeDeviceOrchestratorCacheManager hawkeyeDeviceOrchestratorCacheManager2 = null;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    HawkeyeAGTPeripheral hawkeyeAGTPeripheral = (HawkeyeAGTPeripheral) this.L$0;
                    HawkeyeAGTLogger hawkeyeAGTLogger2 = this.this$0.agtLogger;
                    if (hawkeyeAGTLogger2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                        hawkeyeAGTLogger2 = null;
                    }
                    hawkeyeAGTLogger2.log(new HawkeyeAGTLogEvent.DeviceReadyEvent("Device connected " + hawkeyeAGTPeripheral.getVid()));
                    HawkeyeDevice hawkeyeDevice = this.$device;
                    HawkeyeAGTLogger hawkeyeAGTLogger3 = this.this$0.agtLogger;
                    if (hawkeyeAGTLogger3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                        hawkeyeAGTLogger = null;
                    } else {
                        hawkeyeAGTLogger = hawkeyeAGTLogger3;
                    }
                    HawkeyeDeviceOrchestratorImpl hawkeyeDeviceOrchestratorImpl2 = new HawkeyeDeviceOrchestratorImpl(hawkeyeDevice, hawkeyeAGTPeripheral, hawkeyeAGTLogger, this.$deviceCoroutineScope, this.this$0.deviceStateDb.getDeviceStateDao());
                    CoroutineScope coroutineScope2 = this.$scope;
                    this.L$0 = hawkeyeDeviceOrchestratorImpl2;
                    this.label = 1;
                    if (hawkeyeDeviceOrchestratorImpl2.registerSubscriberForHub(coroutineScope2, this) != coroutine_suspended) {
                        hawkeyeDeviceOrchestratorImpl = hawkeyeDeviceOrchestratorImpl2;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    hawkeyeDeviceOrchestratorImpl = (HawkeyeDeviceOrchestratorImpl) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        MagicBandPlusHubImpl magicBandPlusHubImpl2 = (MagicBandPlusHubImpl) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        return magicBandPlusHubImpl2;
                    }
                    hawkeyeDeviceOrchestratorImpl = (HawkeyeDeviceOrchestratorImpl) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                magicBandPlusHubImpl = (MagicBandPlusHubImpl) obj;
                hawkeyeDeviceOrchestratorCacheManager = this.this$0.deviceOrchestratorCacheManager;
                if (hawkeyeDeviceOrchestratorCacheManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                } else {
                    hawkeyeDeviceOrchestratorCacheManager2 = hawkeyeDeviceOrchestratorCacheManager;
                }
                coroutineScope = this.this$0.apiScope;
                this.L$0 = magicBandPlusHubImpl;
                this.label = 3;
                if (hawkeyeDeviceOrchestratorCacheManager2.addOrchestratorToCache(hawkeyeDeviceOrchestratorImpl, coroutineScope, this) != coroutine_suspended) {
                    return coroutine_suspended;
                }
                return magicBandPlusHubImpl;
                CoroutineScope coroutineScope3 = this.$scope;
                this.L$0 = hawkeyeDeviceOrchestratorImpl;
                this.label = 2;
                obj = hawkeyeDeviceOrchestratorImpl.initializeObservers(coroutineScope3, this);
                if (obj != coroutine_suspended) {
                    magicBandPlusHubImpl = (MagicBandPlusHubImpl) obj;
                    hawkeyeDeviceOrchestratorCacheManager = this.this$0.deviceOrchestratorCacheManager;
                    if (hawkeyeDeviceOrchestratorCacheManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                    } else {
                        hawkeyeDeviceOrchestratorCacheManager2 = hawkeyeDeviceOrchestratorCacheManager;
                    }
                    coroutineScope = this.this$0.apiScope;
                    this.L$0 = magicBandPlusHubImpl;
                    this.label = 3;
                    if (hawkeyeDeviceOrchestratorCacheManager2.addOrchestratorToCache(hawkeyeDeviceOrchestratorImpl, coroutineScope, this) != coroutine_suspended) {
                        return magicBandPlusHubImpl;
                    }
                }
                return coroutine_suspended;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final ConnectionRetryStrategy getConnectionRetryStrategy(long timeoutInMillis, HawkeyeConnectionRetryStrategyType retryStrategyType) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
        HawkeyeAGTLogger hawkeyeAGTLogger;
        HawkeyeAGTLogger hawkeyeAGTLogger2 = null;
        if (Intrinsics.areEqual(retryStrategyType, HawkeyeConnectionRetryStrategyType.NoRetries.INSTANCE)) {
            HawkeyeAGTLogger hawkeyeAGTLogger3 = this.agtLogger;
            if (hawkeyeAGTLogger3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
            } else {
                hawkeyeAGTLogger2 = hawkeyeAGTLogger3;
            }
            return new ConnectionWithNoRetryStrategy(hawkeyeAGTLogger2, timeoutInMillis);
        }
        if (!(retryStrategyType instanceof HawkeyeConnectionRetryStrategyType.WithRetry)) {
            throw new NoWhenBranchMatchedException();
        }
        int times = ((HawkeyeConnectionRetryStrategyType.WithRetry) retryStrategyType).getTimes();
        HawkeyeAGTLogger hawkeyeAGTLogger4 = this.agtLogger;
        if (hawkeyeAGTLogger4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
            hawkeyeAGTLogger = null;
        } else {
            hawkeyeAGTLogger = hawkeyeAGTLogger4;
        }
        return new ConnectionWithRetriesStrategy(times, timeoutInMillis, hawkeyeAGTLogger, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if (r8 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getDeviceBatteryStatus(MagicBandPlusHub magicBandPlusHub, Continuation<? super HawkeyeResult<HawkeyePeripheralBatteryStatus>> continuation) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
        C00411 c00411;
        if (continuation instanceof C00411) {
            c00411 = (C00411) continuation;
            int i = c00411.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00411.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00411 = new C00411(continuation);
            }
        } else {
            c00411 = new C00411(continuation);
        }
        Object orchestratorByHubId = c00411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00411.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(orchestratorByHubId);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(orchestratorByHubId);
            }
            HawkeyeResult hawkeyeResult = (HawkeyeResult) orchestratorByHubId;
            if (hawkeyeResult instanceof HawkeyeResult.Success) {
                return new HawkeyeResult.Success(((HawkeyeResult.Success) hawkeyeResult).getData());
            }
            if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                return new HawkeyeResult.Failure(((HawkeyeResult.Failure) hawkeyeResult).getException());
            }
            throw new NoWhenBranchMatchedException();
        }
        ResultKt.throwOnFailure(orchestratorByHubId);
        HawkeyeDeviceOrchestratorCacheManager hawkeyeDeviceOrchestratorCacheManager = this.deviceOrchestratorCacheManager;
        if (hawkeyeDeviceOrchestratorCacheManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            hawkeyeDeviceOrchestratorCacheManager = null;
        }
        UUID id = magicBandPlusHub.getId();
        c00411.label = 1;
        orchestratorByHubId = hawkeyeDeviceOrchestratorCacheManager.getOrchestratorByHubId(id, c00411);
        if (orchestratorByHubId != coroutine_suspended) {
        }
        return coroutine_suspended;
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator = (HawkeyeDeviceOrchestrator) orchestratorByHubId;
        if (hawkeyeDeviceOrchestrator != null) {
            c00411.label = 2;
            orchestratorByHubId = hawkeyeDeviceOrchestrator.getBatteryStatus(c00411);
        } else {
            return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        if (r11 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object updateFirmware(MagicBandPlusHub magicBandPlusHub, CoroutineScope coroutineScope, String str, byte[] bArr, Continuation<? super HawkeyeResult<Unit>> continuation) throws UninitializedPropertyAccessException {
        C00491 c00491;
        if (continuation instanceof C00491) {
            c00491 = (C00491) continuation;
            int i = c00491.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00491.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00491 = new C00491(continuation);
            }
        } else {
            c00491 = new C00491(continuation);
        }
        Object orchestratorByHubId = c00491.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00491.label;
        if (i2 != 0) {
            if (i2 == 1) {
                bArr = (byte[]) c00491.L$2;
                str = (String) c00491.L$1;
                coroutineScope = (CoroutineScope) c00491.L$0;
                ResultKt.throwOnFailure(orchestratorByHubId);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(orchestratorByHubId);
            }
            HawkeyeResult hawkeyeResult = (HawkeyeResult) orchestratorByHubId;
            if (hawkeyeResult != null) {
                return hawkeyeResult;
            }
            return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
        }
        ResultKt.throwOnFailure(orchestratorByHubId);
        HawkeyeDeviceOrchestratorCacheManager hawkeyeDeviceOrchestratorCacheManager = this.deviceOrchestratorCacheManager;
        if (hawkeyeDeviceOrchestratorCacheManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            hawkeyeDeviceOrchestratorCacheManager = null;
        }
        UUID id = magicBandPlusHub.getId();
        c00491.L$0 = coroutineScope;
        c00491.L$1 = str;
        c00491.L$2 = bArr;
        c00491.label = 1;
        orchestratorByHubId = hawkeyeDeviceOrchestratorCacheManager.getOrchestratorByHubId(id, c00491);
        if (orchestratorByHubId != coroutine_suspended) {
        }
        return coroutine_suspended;
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator = (HawkeyeDeviceOrchestrator) orchestratorByHubId;
        if (hawkeyeDeviceOrchestrator != null) {
            c00491.L$0 = null;
            c00491.L$1 = null;
            c00491.L$2 = null;
            c00491.label = 2;
            orchestratorByHubId = hawkeyeDeviceOrchestrator.updateFirmware(coroutineScope, str, bArr, c00491);
        }
        return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if (r8 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getDeviceStatus(MagicBandPlusHub magicBandPlusHub, Continuation<? super HawkeyeResult<HawkeyePeripheralDeviceStatus>> continuation) throws UninitializedPropertyAccessException {
        C00421 c00421;
        if (continuation instanceof C00421) {
            c00421 = (C00421) continuation;
            int i = c00421.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00421.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00421 = new C00421(continuation);
            }
        } else {
            c00421 = new C00421(continuation);
        }
        Object orchestratorByHubId = c00421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00421.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(orchestratorByHubId);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(orchestratorByHubId);
            }
            HawkeyeResult hawkeyeResult = (HawkeyeResult) orchestratorByHubId;
            if (hawkeyeResult != null) {
                return hawkeyeResult;
            }
            return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
        }
        ResultKt.throwOnFailure(orchestratorByHubId);
        HawkeyeDeviceOrchestratorCacheManager hawkeyeDeviceOrchestratorCacheManager = this.deviceOrchestratorCacheManager;
        if (hawkeyeDeviceOrchestratorCacheManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            hawkeyeDeviceOrchestratorCacheManager = null;
        }
        UUID id = magicBandPlusHub.getId();
        c00421.label = 1;
        orchestratorByHubId = hawkeyeDeviceOrchestratorCacheManager.getOrchestratorByHubId(id, c00421);
        if (orchestratorByHubId != coroutine_suspended) {
        }
        return coroutine_suspended;
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator = (HawkeyeDeviceOrchestrator) orchestratorByHubId;
        if (hawkeyeDeviceOrchestrator != null) {
            c00421.label = 2;
            orchestratorByHubId = hawkeyeDeviceOrchestrator.getDeviceStatus(c00421);
        }
        return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r9 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object setHapticFeedbackEnabled(MagicBandPlusHub magicBandPlusHub, boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) throws UninitializedPropertyAccessException {
        C00451 c00451;
        if (continuation instanceof C00451) {
            c00451 = (C00451) continuation;
            int i = c00451.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00451.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00451 = new C00451(continuation);
            }
        } else {
            c00451 = new C00451(continuation);
        }
        Object orchestratorByHubId = c00451.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00451.label;
        if (i2 != 0) {
            if (i2 == 1) {
                z = c00451.Z$0;
                ResultKt.throwOnFailure(orchestratorByHubId);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(orchestratorByHubId);
            }
            HawkeyeResult hawkeyeResult = (HawkeyeResult) orchestratorByHubId;
            if (hawkeyeResult != null) {
                return hawkeyeResult;
            }
            return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
        }
        ResultKt.throwOnFailure(orchestratorByHubId);
        HawkeyeDeviceOrchestratorCacheManager hawkeyeDeviceOrchestratorCacheManager = this.deviceOrchestratorCacheManager;
        if (hawkeyeDeviceOrchestratorCacheManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            hawkeyeDeviceOrchestratorCacheManager = null;
        }
        UUID id = magicBandPlusHub.getId();
        c00451.Z$0 = z;
        c00451.label = 1;
        orchestratorByHubId = hawkeyeDeviceOrchestratorCacheManager.getOrchestratorByHubId(id, c00451);
        if (orchestratorByHubId != coroutine_suspended) {
        }
        return coroutine_suspended;
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator = (HawkeyeDeviceOrchestrator) orchestratorByHubId;
        if (hawkeyeDeviceOrchestrator != null) {
            c00451.label = 2;
            orchestratorByHubId = hawkeyeDeviceOrchestrator.setHapticFeedbackEnabled(z, c00451);
        }
        return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r9 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object setInParkExperiencesEnabled(MagicBandPlusHub magicBandPlusHub, boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) throws UninitializedPropertyAccessException {
        C00461 c00461;
        if (continuation instanceof C00461) {
            c00461 = (C00461) continuation;
            int i = c00461.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00461.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00461 = new C00461(continuation);
            }
        } else {
            c00461 = new C00461(continuation);
        }
        Object orchestratorByHubId = c00461.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00461.label;
        if (i2 != 0) {
            if (i2 == 1) {
                z = c00461.Z$0;
                ResultKt.throwOnFailure(orchestratorByHubId);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(orchestratorByHubId);
            }
            HawkeyeResult hawkeyeResult = (HawkeyeResult) orchestratorByHubId;
            if (hawkeyeResult != null) {
                return hawkeyeResult;
            }
            return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
        }
        ResultKt.throwOnFailure(orchestratorByHubId);
        HawkeyeDeviceOrchestratorCacheManager hawkeyeDeviceOrchestratorCacheManager = this.deviceOrchestratorCacheManager;
        if (hawkeyeDeviceOrchestratorCacheManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            hawkeyeDeviceOrchestratorCacheManager = null;
        }
        UUID id = magicBandPlusHub.getId();
        c00461.Z$0 = z;
        c00461.label = 1;
        orchestratorByHubId = hawkeyeDeviceOrchestratorCacheManager.getOrchestratorByHubId(id, c00461);
        if (orchestratorByHubId != coroutine_suspended) {
        }
        return coroutine_suspended;
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator = (HawkeyeDeviceOrchestrator) orchestratorByHubId;
        if (hawkeyeDeviceOrchestrator != null) {
            c00461.label = 2;
            orchestratorByHubId = hawkeyeDeviceOrchestrator.setInParkExperiencedEnabled(z, c00461);
        }
        return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006f, code lost:
    
        if (r10 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object startAssetUpdate(MagicBandPlusHub magicBandPlusHub, CoroutineScope coroutineScope, HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig, Continuation<? super HawkeyeResult<Unit>> continuation) throws UninitializedPropertyAccessException {
        C00481 c00481;
        if (continuation instanceof C00481) {
            c00481 = (C00481) continuation;
            int i = c00481.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00481.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00481 = new C00481(continuation);
            }
        } else {
            c00481 = new C00481(continuation);
        }
        Object orchestratorByHubId = c00481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00481.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(orchestratorByHubId);
            HawkeyeDeviceOrchestratorCacheManager hawkeyeDeviceOrchestratorCacheManager = this.deviceOrchestratorCacheManager;
            if (hawkeyeDeviceOrchestratorCacheManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                hawkeyeDeviceOrchestratorCacheManager = null;
            }
            UUID id = magicBandPlusHub.getId();
            c00481.L$0 = coroutineScope;
            c00481.L$1 = hawkeyeAGTAssetUpdateConfig;
            c00481.label = 1;
            orchestratorByHubId = hawkeyeDeviceOrchestratorCacheManager.getOrchestratorByHubId(id, c00481);
            if (orchestratorByHubId != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            hawkeyeAGTAssetUpdateConfig = (HawkeyeAGTAssetUpdateConfig) c00481.L$1;
            coroutineScope = (CoroutineScope) c00481.L$0;
            ResultKt.throwOnFailure(orchestratorByHubId);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(orchestratorByHubId);
        }
        HawkeyeResult hawkeyeResult = (HawkeyeResult) orchestratorByHubId;
        if (hawkeyeResult != null) {
            return hawkeyeResult;
        }
        return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator = (HawkeyeDeviceOrchestrator) orchestratorByHubId;
        if (hawkeyeDeviceOrchestrator != null) {
            c00481.L$0 = null;
            c00481.L$1 = null;
            c00481.label = 2;
            orchestratorByHubId = hawkeyeDeviceOrchestrator.startAssetOta(coroutineScope, hawkeyeAGTAssetUpdateConfig, c00481);
        }
        return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r9 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object setGestureAccessibility(MagicBandPlusHub magicBandPlusHub, boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) throws UninitializedPropertyAccessException {
        C00441 c00441;
        if (continuation instanceof C00441) {
            c00441 = (C00441) continuation;
            int i = c00441.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00441.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00441 = new C00441(continuation);
            }
        } else {
            c00441 = new C00441(continuation);
        }
        Object orchestratorByHubId = c00441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00441.label;
        if (i2 != 0) {
            if (i2 == 1) {
                z = c00441.Z$0;
                ResultKt.throwOnFailure(orchestratorByHubId);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(orchestratorByHubId);
            }
            HawkeyeResult hawkeyeResult = (HawkeyeResult) orchestratorByHubId;
            if (hawkeyeResult != null) {
                return hawkeyeResult;
            }
            return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
        }
        ResultKt.throwOnFailure(orchestratorByHubId);
        HawkeyeDeviceOrchestratorCacheManager hawkeyeDeviceOrchestratorCacheManager = this.deviceOrchestratorCacheManager;
        if (hawkeyeDeviceOrchestratorCacheManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            hawkeyeDeviceOrchestratorCacheManager = null;
        }
        UUID id = magicBandPlusHub.getId();
        c00441.Z$0 = z;
        c00441.label = 1;
        orchestratorByHubId = hawkeyeDeviceOrchestratorCacheManager.getOrchestratorByHubId(id, c00441);
        if (orchestratorByHubId != coroutine_suspended) {
        }
        return coroutine_suspended;
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator = (HawkeyeDeviceOrchestrator) orchestratorByHubId;
        if (hawkeyeDeviceOrchestrator != null) {
            c00441.label = 2;
            orchestratorByHubId = hawkeyeDeviceOrchestrator.setGestureAccessibility(z, c00441);
        }
        return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r9 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object setReducedBrightness(MagicBandPlusHub magicBandPlusHub, boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) throws UninitializedPropertyAccessException {
        C00471 c00471;
        if (continuation instanceof C00471) {
            c00471 = (C00471) continuation;
            int i = c00471.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00471.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00471 = new C00471(continuation);
            }
        } else {
            c00471 = new C00471(continuation);
        }
        Object orchestratorByHubId = c00471.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00471.label;
        if (i2 != 0) {
            if (i2 == 1) {
                z = c00471.Z$0;
                ResultKt.throwOnFailure(orchestratorByHubId);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(orchestratorByHubId);
            }
            HawkeyeResult hawkeyeResult = (HawkeyeResult) orchestratorByHubId;
            if (hawkeyeResult != null) {
                return hawkeyeResult;
            }
            return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
        }
        ResultKt.throwOnFailure(orchestratorByHubId);
        HawkeyeDeviceOrchestratorCacheManager hawkeyeDeviceOrchestratorCacheManager = this.deviceOrchestratorCacheManager;
        if (hawkeyeDeviceOrchestratorCacheManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            hawkeyeDeviceOrchestratorCacheManager = null;
        }
        UUID id = magicBandPlusHub.getId();
        c00471.Z$0 = z;
        c00471.label = 1;
        orchestratorByHubId = hawkeyeDeviceOrchestratorCacheManager.getOrchestratorByHubId(id, c00471);
        if (orchestratorByHubId != coroutine_suspended) {
        }
        return coroutine_suspended;
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator = (HawkeyeDeviceOrchestrator) orchestratorByHubId;
        if (hawkeyeDeviceOrchestrator != null) {
            c00471.label = 2;
            orchestratorByHubId = hawkeyeDeviceOrchestrator.setReducedBrightness(z, c00471);
        }
        return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
    
        if (r9 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object enableLeds(MagicBandPlusHub magicBandPlusHub, boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) throws UninitializedPropertyAccessException {
        C00391 c00391;
        if (continuation instanceof C00391) {
            c00391 = (C00391) continuation;
            int i = c00391.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00391.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00391 = new C00391(continuation);
            }
        } else {
            c00391 = new C00391(continuation);
        }
        Object orchestratorByHubId = c00391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00391.label;
        if (i2 != 0) {
            if (i2 == 1) {
                z = c00391.Z$0;
                ResultKt.throwOnFailure(orchestratorByHubId);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(orchestratorByHubId);
            }
            HawkeyeResult hawkeyeResult = (HawkeyeResult) orchestratorByHubId;
            if (hawkeyeResult != null) {
                return hawkeyeResult;
            }
            return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
        }
        ResultKt.throwOnFailure(orchestratorByHubId);
        HawkeyeDeviceOrchestratorCacheManager hawkeyeDeviceOrchestratorCacheManager = this.deviceOrchestratorCacheManager;
        if (hawkeyeDeviceOrchestratorCacheManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            hawkeyeDeviceOrchestratorCacheManager = null;
        }
        UUID id = magicBandPlusHub.getId();
        c00391.Z$0 = z;
        c00391.label = 1;
        orchestratorByHubId = hawkeyeDeviceOrchestratorCacheManager.getOrchestratorByHubId(id, c00391);
        if (orchestratorByHubId != coroutine_suspended) {
        }
        return coroutine_suspended;
        HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator = (HawkeyeDeviceOrchestrator) orchestratorByHubId;
        if (hawkeyeDeviceOrchestrator != null) {
            c00391.label = 2;
            orchestratorByHubId = hawkeyeDeviceOrchestrator.disableLeds(!z, c00391);
        }
        return new HawkeyeResult.Failure(new HawkeyeDeviceNotFoundException(null, 1, null));
    }
}
