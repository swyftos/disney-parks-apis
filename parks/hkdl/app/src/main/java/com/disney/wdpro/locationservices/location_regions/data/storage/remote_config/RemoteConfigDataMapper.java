package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.model.SourceData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigAccuracyData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigDeviceData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigMonitoringPolicyData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigQueueData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigThresholdData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientMonitoringPolicyPrecisionData;
import com.disney.wdpro.locationservices.location_regions.services.enums.Source;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfig;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfigAccuracy;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfigDevice;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfigQueue;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfigThreshold;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientMonitoringPolicy;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientMonitoringPolicyPrecision;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u0003H\u0016J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00130\t2\u0006\u0010$\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00160\t2\u0006\u0010%\u001a\u00020\nH\u0002J\u0010\u0010\u0014\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0011H\u0002J\u0010\u0010\u0017\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0018H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010$\u001a\u00020\u0003H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010$\u001a\u00020\u0003H\u0002J\u0010\u0010,\u001a\u00020-2\u0006\u0010$\u001a\u00020\u0003H\u0002¨\u0006."}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigDataMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataMapper;", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfig;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigData;", "<init>", "()V", "mapToData", "obj", "getConfigurationsData", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigThresholdData;", "clientConfig", "getLocationAccuracy", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigAccuracyData;", "accuracy", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigAccuracy;", "getMonitoringPolicies", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;", "clientConfigThreshold", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigThreshold;", "getMonitoringPolicy", "clientMonitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicy;", "getMonitoringPolicyPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;", "policyPrecision", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicyPrecision;", "getClientConfigDeviceData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigDeviceData;", "getClientConfigQueueData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigQueueData;", "getSourceData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/model/SourceData;", "mapFrom", MethodChannelParams.DATA, "getConfigurations", "clientConfigData", "clientConfigThresholdData", "clientConfigMonitoringPolicyData", "policyPrecisionData", "getClientConfigDevice", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigDevice;", "getClientConfigQueue", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigQueue;", "getSource", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRemoteConfigDataMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteConfigDataMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigDataMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,228:1\n1563#2:229\n1634#2,3:230\n1563#2:233\n1634#2,3:234\n1563#2:237\n1634#2,3:238\n1563#2:241\n1634#2,3:242\n*S KotlinDebug\n*F\n+ 1 RemoteConfigDataMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigDataMapper\n*L\n42#1:229\n42#1:230,3\n65#1:233\n65#1:234,3\n141#1:237\n141#1:238,3\n164#1:241\n164#1:242,3\n*E\n"})
public final class RemoteConfigDataMapper implements DataMapper<ClientConfig, ClientConfigData> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;

        static {
            int[] iArr = new int[ClientConfigAccuracy.values().length];
            try {
                iArr[ClientConfigAccuracy.HIGH_ACCURACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ClientConfigAccuracy.NORMAL_ACCURACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ClientConfigAccuracy.LOW_ACCURACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ClientMonitoringPolicyPrecision.values().length];
            try {
                iArr2[ClientMonitoringPolicyPrecision.CUSTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ClientMonitoringPolicyPrecision.HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ClientMonitoringPolicyPrecision.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ClientMonitoringPolicyPrecision.LOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ClientMonitoringPolicyPrecision.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Source.values().length];
            try {
                iArr3[Source.DLR_PARK_APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[Source.WDW_PARK_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[Source.HKDL_PARK_APP.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[Source.ROVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[Source.PLAY_APP.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[Source.LRR.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[Source.CAST_APP.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[Source.OPSHEET.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[ClientConfigAccuracyData.values().length];
            try {
                iArr4[ClientConfigAccuracyData.HIGH_ACCURACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[ClientConfigAccuracyData.NORMAL_ACCURACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[ClientConfigAccuracyData.LOW_ACCURACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[ClientMonitoringPolicyPrecisionData.values().length];
            try {
                iArr5[ClientMonitoringPolicyPrecisionData.CUSTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr5[ClientMonitoringPolicyPrecisionData.HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr5[ClientMonitoringPolicyPrecisionData.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[ClientMonitoringPolicyPrecisionData.LOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr5[ClientMonitoringPolicyPrecisionData.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[SourceData.values().length];
            try {
                iArr6[SourceData.DLR_PARK_APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr6[SourceData.WDW_PARK_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr6[SourceData.HKDL_PARK_APP.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr6[SourceData.ROVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr6[SourceData.PLAY_APP.ordinal()] = 5;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr6[SourceData.LRR.ordinal()] = 6;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr6[SourceData.CAST_APP.ordinal()] = 7;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr6[SourceData.OPSHEET.ordinal()] = 8;
            } catch (NoSuchFieldError unused32) {
            }
            $EnumSwitchMapping$5 = iArr6;
        }
    }

    private final ClientConfigDevice getClientConfigDevice(ClientConfigData clientConfigData) {
        ClientConfigDeviceData device = clientConfigData.getDevice();
        return new ClientConfigDevice(device.getManufacturer(), device.getModel(), device.getOs(), device.getPlatform(), device.getVersion());
    }

    private final ClientConfigDeviceData getClientConfigDeviceData(ClientConfig clientConfig) {
        ClientConfigDevice device = clientConfig.getDevice();
        return new ClientConfigDeviceData(device.getManufacturer(), device.getModel(), device.getOs(), device.getPlatform(), device.getVersion());
    }

    private final ClientConfigQueue getClientConfigQueue(ClientConfigData clientConfigData) {
        ClientConfigQueueData queue = clientConfigData.getQueue();
        return new ClientConfigQueue(queue.getFlushIntervalInSeconds(), queue.getFlushSize(), queue.getMaxAgeInSeconds(), queue.getMaxSize());
    }

    private final ClientConfigQueueData getClientConfigQueueData(ClientConfig clientConfig) {
        ClientConfigQueue queue = clientConfig.getQueue();
        return new ClientConfigQueueData(queue.getFlushIntervalInSeconds(), queue.getFlushSize(), queue.getMaxAgeInSeconds(), queue.getMaxSize());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<ClientConfigThreshold> getConfigurations(ClientConfigData clientConfigData) throws NoWhenBranchMatchedException {
        List<ClientConfigThresholdData> configurations = clientConfigData.getConfigurations();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(configurations, 10));
        for (ClientConfigThresholdData clientConfigThresholdData : configurations) {
            double batteryLevelThreshold = clientConfigThresholdData.getBatteryLevelThreshold();
            String id = clientConfigThresholdData.getId();
            ClientConfigAccuracy locationAccuracy = getLocationAccuracy(clientConfigThresholdData.getDesiredAccuracy());
            ClientMonitoringPolicy monitoringPolicy = getMonitoringPolicy(clientConfigThresholdData.getInRegionMonitoringPolicy());
            int onAppForegroundLocationCheckFrequencyInSeconds = clientConfigThresholdData.getOnAppForegroundLocationCheckFrequencyInSeconds();
            ClientMonitoringPolicy monitoringPolicy2 = getMonitoringPolicy(clientConfigThresholdData.getOutOfRegionMonitoringPolicy());
            ClientMonitoringPolicyPrecisionData outOfRegionPrecision = clientConfigThresholdData.getOutOfRegionPrecision();
            if (outOfRegionPrecision == null) {
                outOfRegionPrecision = ClientMonitoringPolicyPrecisionData.LOW;
            }
            arrayList.add(new ClientConfigThreshold(batteryLevelThreshold, id, locationAccuracy, monitoringPolicy, onAppForegroundLocationCheckFrequencyInSeconds, monitoringPolicy2, getMonitoringPolicyPrecision(outOfRegionPrecision), getMonitoringPolicies(clientConfigThresholdData)));
        }
        return arrayList;
    }

    private final List<ClientConfigThresholdData> getConfigurationsData(ClientConfig clientConfig) {
        List<ClientConfigThreshold> configurations = clientConfig.getConfigurations();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(configurations, 10));
        for (ClientConfigThreshold clientConfigThreshold : configurations) {
            arrayList.add(new ClientConfigThresholdData(clientConfigThreshold.getBatteryLevelThreshold(), clientConfigThreshold.getId(), getLocationAccuracy(clientConfigThreshold.getDesiredAccuracy()), getMonitoringPolicy(clientConfigThreshold.getInRegionMonitoringPolicy()), clientConfigThreshold.getOnAppForegroundLocationCheckFrequencyInSeconds(), getMonitoringPolicy(clientConfigThreshold.getOutOfRegionMonitoringPolicy()), getMonitoringPolicyPrecision(clientConfigThreshold.getOutOfRegionPrecision()), getMonitoringPolicies(clientConfigThreshold)));
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ClientConfigAccuracyData getLocationAccuracy(ClientConfigAccuracy accuracy) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[accuracy.ordinal()];
        if (i == 1) {
            return ClientConfigAccuracyData.HIGH_ACCURACY;
        }
        if (i == 2) {
            return ClientConfigAccuracyData.NORMAL_ACCURACY;
        }
        if (i == 3) {
            return ClientConfigAccuracyData.LOW_ACCURACY;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<ClientConfigMonitoringPolicyData> getMonitoringPolicies(ClientConfigThreshold clientConfigThreshold) throws NoWhenBranchMatchedException {
        List<ClientMonitoringPolicy> monitoringPolicies = clientConfigThreshold.getMonitoringPolicies();
        if (monitoringPolicies == null) {
            return CollectionsKt.emptyList();
        }
        List<ClientMonitoringPolicy> list = monitoringPolicies;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ClientMonitoringPolicy clientMonitoringPolicy : list) {
            ClientMonitoringPolicyPrecisionData monitoringPolicyPrecision = getMonitoringPolicyPrecision(clientMonitoringPolicy.getPolicyPrecision());
            Integer locationMovementMonitoringRadiusInMeters = clientMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
            arrayList.add(new ClientConfigMonitoringPolicyData(monitoringPolicyPrecision, locationMovementMonitoringRadiusInMeters != null ? locationMovementMonitoringRadiusInMeters.intValue() : -1, clientMonitoringPolicy.getLocationPollingDistanceFilterInMeters(), clientMonitoringPolicy.getLocationPollingFrequencyInSeconds()));
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ClientConfigMonitoringPolicyData getMonitoringPolicy(ClientMonitoringPolicy clientMonitoringPolicy) throws NoWhenBranchMatchedException {
        ClientMonitoringPolicyPrecisionData monitoringPolicyPrecision = getMonitoringPolicyPrecision(clientMonitoringPolicy.getPolicyPrecision());
        Integer locationMovementMonitoringRadiusInMeters = clientMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
        return new ClientConfigMonitoringPolicyData(monitoringPolicyPrecision, locationMovementMonitoringRadiusInMeters != null ? locationMovementMonitoringRadiusInMeters.intValue() : -1, clientMonitoringPolicy.getLocationPollingDistanceFilterInMeters(), clientMonitoringPolicy.getLocationPollingFrequencyInSeconds());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ClientMonitoringPolicyPrecisionData getMonitoringPolicyPrecision(ClientMonitoringPolicyPrecision policyPrecision) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$1[policyPrecision.ordinal()];
        if (i == 1) {
            return ClientMonitoringPolicyPrecisionData.CUSTOM;
        }
        if (i == 2) {
            return ClientMonitoringPolicyPrecisionData.HIGH;
        }
        if (i == 3) {
            return ClientMonitoringPolicyPrecisionData.MEDIUM;
        }
        if (i == 4) {
            return ClientMonitoringPolicyPrecisionData.LOW;
        }
        if (i == 5) {
            return ClientMonitoringPolicyPrecisionData.NONE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Source getSource(ClientConfigData clientConfigData) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$5[clientConfigData.getSource().ordinal()]) {
            case 1:
                return Source.DLR_PARK_APP;
            case 2:
                return Source.WDW_PARK_APP;
            case 3:
                return Source.HKDL_PARK_APP;
            case 4:
                return Source.ROVER;
            case 5:
                return Source.PLAY_APP;
            case 6:
                return Source.LRR;
            case 7:
                return Source.CAST_APP;
            case 8:
                return Source.OPSHEET;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final SourceData getSourceData(ClientConfig clientConfig) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$2[clientConfig.getSource().ordinal()]) {
            case 1:
                return SourceData.DLR_PARK_APP;
            case 2:
                return SourceData.WDW_PARK_APP;
            case 3:
                return SourceData.HKDL_PARK_APP;
            case 4:
                return SourceData.ROVER;
            case 5:
                return SourceData.PLAY_APP;
            case 6:
                return SourceData.LRR;
            case 7:
                return SourceData.CAST_APP;
            case 8:
                return SourceData.OPSHEET;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper
    public ClientConfig mapFrom(ClientConfigData data) {
        Intrinsics.checkNotNullParameter(data, MethodChannelParams.DATA);
        return new ClientConfig(getConfigurations(data), getClientConfigDevice(data), data.getEnabled(), data.getId(), getClientConfigQueue(data), getSource(data), data.getExpiryDateTime());
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper
    public ClientConfigData mapToData(ClientConfig obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return new ClientConfigData(getConfigurationsData(obj), getClientConfigDeviceData(obj), obj.getEnabled(), obj.getId(), getClientConfigQueueData(obj), getSourceData(obj), obj.getExpiryDateTime());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ClientConfigAccuracy getLocationAccuracy(ClientConfigAccuracyData accuracy) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$3[accuracy.ordinal()];
        if (i == 1) {
            return ClientConfigAccuracy.HIGH_ACCURACY;
        }
        if (i == 2) {
            return ClientConfigAccuracy.NORMAL_ACCURACY;
        }
        if (i == 3) {
            return ClientConfigAccuracy.LOW_ACCURACY;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final ClientMonitoringPolicy getMonitoringPolicy(ClientConfigMonitoringPolicyData clientConfigMonitoringPolicyData) {
        return new ClientMonitoringPolicy(getMonitoringPolicyPrecision(clientConfigMonitoringPolicyData.getPolicyPrecision()), Integer.valueOf(clientConfigMonitoringPolicyData.getLocationMovementMonitoringRadiusInMeters()), clientConfigMonitoringPolicyData.getLocationPollingDistanceFilterInMeters(), clientConfigMonitoringPolicyData.getLocationPollingFrequencyInSeconds());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ClientMonitoringPolicyPrecision getMonitoringPolicyPrecision(ClientMonitoringPolicyPrecisionData policyPrecisionData) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$4[policyPrecisionData.ordinal()];
        if (i == 1) {
            return ClientMonitoringPolicyPrecision.CUSTOM;
        }
        if (i == 2) {
            return ClientMonitoringPolicyPrecision.HIGH;
        }
        if (i == 3) {
            return ClientMonitoringPolicyPrecision.MEDIUM;
        }
        if (i == 4) {
            return ClientMonitoringPolicyPrecision.LOW;
        }
        if (i == 5) {
            return ClientMonitoringPolicyPrecision.NONE;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final List<ClientMonitoringPolicy> getMonitoringPolicies(ClientConfigThresholdData clientConfigThresholdData) {
        List<ClientConfigMonitoringPolicyData> monitoringPolicies = clientConfigThresholdData.getMonitoringPolicies();
        if (monitoringPolicies != null) {
            List<ClientConfigMonitoringPolicyData> list = monitoringPolicies;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ClientConfigMonitoringPolicyData clientConfigMonitoringPolicyData : list) {
                arrayList.add(new ClientMonitoringPolicy(getMonitoringPolicyPrecision(clientConfigMonitoringPolicyData.getPolicyPrecision()), Integer.valueOf(clientConfigMonitoringPolicyData.getLocationMovementMonitoringRadiusInMeters()), clientConfigMonitoringPolicyData.getLocationPollingDistanceFilterInMeters(), clientConfigMonitoringPolicyData.getLocationPollingFrequencyInSeconds()));
            }
            return arrayList;
        }
        return CollectionsKt.emptyList();
    }
}
