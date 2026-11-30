package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_core.battery.BatteryInfo;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigRequestParams;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ActiveClientConfigThresholdDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigThresholdDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyPrecisionDTO;
import com.disney.wdpro.locationservices.location_regions.domain.common.Result;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.remote_config.GetRemoteConfigUseCase;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEvent;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 #2\u00020\u0001:\u0001#B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\n\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\rH\u0016J\u0016\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0015\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0012\u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0015\u001a\u00020\u001dH\u0016J\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManagerImpl;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;", "getRemoteConfigUseCase", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/remote_config/GetRemoteConfigUseCase;", "disneyLocationEventLogger", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "deviceInfo", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo;", "activeConfigThresholdManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/ActiveConfigThresholdManager;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/remote_config/GetRemoteConfigUseCase;Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/ActiveConfigThresholdManager;)V", "activeRemoteConfig", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;", "getActiveRemoteConfig", "initialize", C4Constants.LogDomain.DEFAULT, "sourceDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setRemoteConfig", "clientConfig", "refreshRemoteConfig", "getActiveConfigThreshold", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ActiveClientConfigThresholdDTO;", "batteryInfo", "Lcom/disney/wdpro/locationservices/location_core/battery/BatteryInfo;", "getMonitoringPolicyForPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigThresholdDTO;", "precision", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyPrecisionDTO;", "getOutOfRegionPolicy", "getRemoteConfigRequestParams", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/RemoteConfigRequestParams;", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRemoteConfigManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteConfigManagerImpl.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,89:1\n295#2,2:90\n*S KotlinDebug\n*F\n+ 1 RemoteConfigManagerImpl.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManagerImpl\n*L\n65#1:90,2\n*E\n"})
public final class RemoteConfigManagerImpl implements RemoteConfigManager {
    private static final ClientMonitoringPolicyDTO DO_NOT_MONITOR_POLICY = new ClientMonitoringPolicyDTO(ClientMonitoringPolicyPrecisionDTO.NONE, -1, -1, -1);
    private final ActiveConfigThresholdManager activeConfigThresholdManager;
    private ClientConfigDTO activeRemoteConfig;
    private final DeviceInfo deviceInfo;
    private final DisneyLocationEventLogger disneyLocationEventLogger;
    private final GetRemoteConfigUseCase getRemoteConfigUseCase;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManagerImpl$initialize$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManagerImpl", f = "RemoteConfigManagerImpl.kt", i = {0}, l = {C4Constants.LiteCoreError.DELTA_BASE_UNKNOWN}, m = "initialize", n = {"sourceDTO"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteConfigManagerImpl.this.initialize(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManagerImpl$refreshRemoteConfig$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManagerImpl", f = "RemoteConfigManagerImpl.kt", i = {0}, l = {44}, m = "refreshRemoteConfig", n = {"sourceDTO"}, s = {"L$0"}, v = 1)
    static final class C03571 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C03571(Continuation<? super C03571> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteConfigManagerImpl.this.refreshRemoteConfig(null, this);
        }
    }

    @Inject
    public RemoteConfigManagerImpl(GetRemoteConfigUseCase getRemoteConfigUseCase, DisneyLocationEventLogger disneyLocationEventLogger, DeviceInfo deviceInfo, ActiveConfigThresholdManager activeConfigThresholdManager) {
        Intrinsics.checkNotNullParameter(getRemoteConfigUseCase, "getRemoteConfigUseCase");
        Intrinsics.checkNotNullParameter(disneyLocationEventLogger, "disneyLocationEventLogger");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(activeConfigThresholdManager, "activeConfigThresholdManager");
        this.getRemoteConfigUseCase = getRemoteConfigUseCase;
        this.disneyLocationEventLogger = disneyLocationEventLogger;
        this.deviceInfo = deviceInfo;
        this.activeConfigThresholdManager = activeConfigThresholdManager;
    }

    private final RemoteConfigRequestParams getRemoteConfigRequestParams(SourceDTO sourceDTO) {
        String manufacturer = this.deviceInfo.getManufacturer();
        Intrinsics.checkNotNullExpressionValue(manufacturer, "<get-manufacturer>(...)");
        String model = this.deviceInfo.getModel();
        Intrinsics.checkNotNullExpressionValue(model, "<get-model>(...)");
        return new RemoteConfigRequestParams(manufacturer, model, this.deviceInfo.getOS(), this.deviceInfo.getPlatform(), sourceDTO, this.deviceInfo.getVersion());
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager
    public ActiveClientConfigThresholdDTO getActiveConfigThreshold(BatteryInfo batteryInfo) {
        Intrinsics.checkNotNullParameter(batteryInfo, "batteryInfo");
        return this.activeConfigThresholdManager.getActiveConfigThreshold(batteryInfo, this.activeRemoteConfig);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager
    public ClientConfigDTO getActiveRemoteConfig() {
        return this.activeRemoteConfig;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager
    public ClientMonitoringPolicyDTO getMonitoringPolicyForPrecision(ClientConfigThresholdDTO clientConfig, ClientMonitoringPolicyPrecisionDTO precision) {
        Object next;
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        Intrinsics.checkNotNullParameter(precision, "precision");
        if (precision == ClientMonitoringPolicyPrecisionDTO.NONE) {
            return DO_NOT_MONITOR_POLICY;
        }
        Iterator<T> it = clientConfig.getMonitoringPolicies().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((ClientMonitoringPolicyDTO) next).getPolicyPrecision() == precision) {
                return (ClientMonitoringPolicyDTO) next;
            }
        }
        next = null;
        return (ClientMonitoringPolicyDTO) next;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager
    public ClientMonitoringPolicyDTO getOutOfRegionPolicy(ClientConfigThresholdDTO clientConfig) {
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        return getMonitoringPolicyForPrecision(clientConfig, clientConfig.getOutOfRegionPrecision());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager
    public Object initialize(SourceDTO sourceDTO, Continuation<? super Unit> continuation) {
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
        Object remoteConfigCache = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(remoteConfigCache);
            GetRemoteConfigUseCase getRemoteConfigUseCase = this.getRemoteConfigUseCase;
            RemoteConfigRequestParams remoteConfigRequestParams = getRemoteConfigRequestParams(sourceDTO);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(sourceDTO);
            anonymousClass1.L$1 = this;
            anonymousClass1.label = 1;
            remoteConfigCache = getRemoteConfigUseCase.getRemoteConfigCache(remoteConfigRequestParams, anonymousClass1);
            if (remoteConfigCache == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (RemoteConfigManagerImpl) anonymousClass1.L$1;
            ResultKt.throwOnFailure(remoteConfigCache);
        }
        this.activeRemoteConfig = (ClientConfigDTO) remoteConfigCache;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager
    public Object refreshRemoteConfig(SourceDTO sourceDTO, Continuation<? super Unit> continuation) {
        C03571 c03571;
        if (continuation instanceof C03571) {
            c03571 = (C03571) continuation;
            int i = c03571.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03571.label = i - Integer.MIN_VALUE;
            } else {
                c03571 = new C03571(continuation);
            }
        } else {
            c03571 = new C03571(continuation);
        }
        Object objInvoke = c03571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03571.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            GetRemoteConfigUseCase getRemoteConfigUseCase = this.getRemoteConfigUseCase;
            RemoteConfigRequestParams remoteConfigRequestParams = getRemoteConfigRequestParams(sourceDTO);
            c03571.L$0 = SpillingKt.nullOutSpilledVariable(sourceDTO);
            c03571.label = 1;
            objInvoke = getRemoteConfigUseCase.invoke(remoteConfigRequestParams, c03571);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        Result result = (Result) objInvoke;
        if (result instanceof Result.Success) {
            setRemoteConfig((ClientConfigDTO) ((Result.Success) result).getData());
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager
    public void setRemoteConfig(ClientConfigDTO clientConfig) {
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        if (Intrinsics.areEqual(clientConfig, this.activeRemoteConfig)) {
            return;
        }
        this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnConfigurationChange(clientConfig));
        this.activeRemoteConfig = clientConfig;
    }
}
