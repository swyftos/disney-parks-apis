package com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.mapper;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigAccuracyDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDeviceDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigQueueDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigThresholdDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyPrecisionDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.model.SourceData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigAccuracyData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigDeviceData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigMonitoringPolicyData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigQueueData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigThresholdData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientMonitoringPolicyPrecisionData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¨\u0006!"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/mapper/RemoteConfigDTOMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/Mapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigData;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;", "<init>", "()V", "map", "input", "getConfigurationsDTO", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigThresholdDTO;", "clientConfig", "getLocationAccuracy", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigAccuracyDTO;", "accuracy", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigAccuracyData;", "getMonitoringPolicies", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;", "clientConfigThreshold", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigThresholdData;", "getMonitoringPolicy", "monitoringPolicyData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;", "getMonitoringPolicyPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyPrecisionDTO;", "policyPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;", "getClientConfigDeviceDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDeviceDTO;", "getClientConfigQueueDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigQueueDTO;", "getSourceDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteConfigDTOMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteConfigDTOMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/mapper/RemoteConfigDTOMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n1563#2:120\n1634#2,3:121\n1563#2:124\n1634#2,3:125\n*S KotlinDebug\n*F\n+ 1 RemoteConfigDTOMapper.kt\ncom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/mapper/RemoteConfigDTOMapper\n*L\n36#1:120\n36#1:121,3\n59#1:124\n59#1:125,3\n*E\n"})
public final class RemoteConfigDTOMapper implements Mapper<ClientConfigData, ClientConfigDTO> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[ClientConfigAccuracyData.values().length];
            try {
                iArr[ClientConfigAccuracyData.HIGH_ACCURACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ClientConfigAccuracyData.NORMAL_ACCURACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ClientConfigAccuracyData.LOW_ACCURACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ClientMonitoringPolicyPrecisionData.values().length];
            try {
                iArr2[ClientMonitoringPolicyPrecisionData.CUSTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ClientMonitoringPolicyPrecisionData.HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ClientMonitoringPolicyPrecisionData.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ClientMonitoringPolicyPrecisionData.LOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ClientMonitoringPolicyPrecisionData.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[SourceData.values().length];
            try {
                iArr3[SourceData.DLR_PARK_APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[SourceData.WDW_PARK_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[SourceData.HKDL_PARK_APP.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[SourceData.ROVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[SourceData.PLAY_APP.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[SourceData.LRR.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[SourceData.CAST_APP.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[SourceData.OPSHEET.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @Inject
    public RemoteConfigDTOMapper() {
    }

    private final ClientConfigDeviceDTO getClientConfigDeviceDTO(ClientConfigData clientConfig) {
        ClientConfigDeviceData device = clientConfig.getDevice();
        return new ClientConfigDeviceDTO(device.getManufacturer(), device.getModel(), device.getOs(), device.getPlatform(), device.getVersion());
    }

    private final ClientConfigQueueDTO getClientConfigQueueDTO(ClientConfigData clientConfig) {
        ClientConfigQueueData queue = clientConfig.getQueue();
        return new ClientConfigQueueDTO(queue.getFlushIntervalInSeconds(), queue.getFlushSize(), queue.getMaxAgeInSeconds(), queue.getMaxSize());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<ClientConfigThresholdDTO> getConfigurationsDTO(ClientConfigData clientConfig) throws NoWhenBranchMatchedException {
        List<ClientConfigThresholdData> configurations = clientConfig.getConfigurations();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(configurations, 10));
        for (ClientConfigThresholdData clientConfigThresholdData : configurations) {
            double batteryLevelThreshold = clientConfigThresholdData.getBatteryLevelThreshold();
            String id = clientConfigThresholdData.getId();
            ClientConfigAccuracyDTO locationAccuracy = getLocationAccuracy(clientConfigThresholdData.getDesiredAccuracy());
            ClientMonitoringPolicyDTO monitoringPolicy = getMonitoringPolicy(clientConfigThresholdData.getInRegionMonitoringPolicy());
            int onAppForegroundLocationCheckFrequencyInSeconds = clientConfigThresholdData.getOnAppForegroundLocationCheckFrequencyInSeconds();
            ClientMonitoringPolicyDTO monitoringPolicy2 = getMonitoringPolicy(clientConfigThresholdData.getOutOfRegionMonitoringPolicy());
            ClientMonitoringPolicyPrecisionData outOfRegionPrecision = clientConfigThresholdData.getOutOfRegionPrecision();
            if (outOfRegionPrecision == null) {
                outOfRegionPrecision = ClientMonitoringPolicyPrecisionData.LOW;
            }
            arrayList.add(new ClientConfigThresholdDTO(batteryLevelThreshold, id, locationAccuracy, monitoringPolicy, onAppForegroundLocationCheckFrequencyInSeconds, monitoringPolicy2, getMonitoringPolicyPrecision(outOfRegionPrecision), getMonitoringPolicies(clientConfigThresholdData)));
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ClientConfigAccuracyDTO getLocationAccuracy(ClientConfigAccuracyData accuracy) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[accuracy.ordinal()];
        if (i == 1) {
            return ClientConfigAccuracyDTO.HIGH_ACCURACY;
        }
        if (i == 2) {
            return ClientConfigAccuracyDTO.NORMAL_ACCURACY;
        }
        if (i == 3) {
            return ClientConfigAccuracyDTO.LOW_ACCURACY;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final List<ClientMonitoringPolicyDTO> getMonitoringPolicies(ClientConfigThresholdData clientConfigThreshold) {
        List<ClientConfigMonitoringPolicyData> monitoringPolicies = clientConfigThreshold.getMonitoringPolicies();
        if (monitoringPolicies == null) {
            return CollectionsKt.emptyList();
        }
        List<ClientConfigMonitoringPolicyData> list = monitoringPolicies;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(getMonitoringPolicy((ClientConfigMonitoringPolicyData) it.next()));
        }
        return arrayList;
    }

    private final ClientMonitoringPolicyDTO getMonitoringPolicy(ClientConfigMonitoringPolicyData monitoringPolicyData) {
        return new ClientMonitoringPolicyDTO(getMonitoringPolicyPrecision(monitoringPolicyData.getPolicyPrecision()), monitoringPolicyData.getLocationMovementMonitoringRadiusInMeters(), monitoringPolicyData.getLocationPollingDistanceFilterInMeters(), monitoringPolicyData.getLocationPollingFrequencyInSeconds());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ClientMonitoringPolicyPrecisionDTO getMonitoringPolicyPrecision(ClientMonitoringPolicyPrecisionData policyPrecision) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$1[policyPrecision.ordinal()];
        if (i == 1) {
            return ClientMonitoringPolicyPrecisionDTO.CUSTOM;
        }
        if (i == 2) {
            return ClientMonitoringPolicyPrecisionDTO.HIGH;
        }
        if (i == 3) {
            return ClientMonitoringPolicyPrecisionDTO.MEDIUM;
        }
        if (i == 4) {
            return ClientMonitoringPolicyPrecisionDTO.LOW;
        }
        if (i == 5) {
            return ClientMonitoringPolicyPrecisionDTO.NONE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final SourceDTO getSourceDTO(ClientConfigData clientConfig) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$2[clientConfig.getSource().ordinal()]) {
            case 1:
                return SourceDTO.DLR_PARK_APP;
            case 2:
                return SourceDTO.WDW_PARK_APP;
            case 3:
                return SourceDTO.HKDL_PARK_APP;
            case 4:
                return SourceDTO.ROVER;
            case 5:
                return SourceDTO.PLAY_APP;
            case 6:
                return SourceDTO.LRR;
            case 7:
                return SourceDTO.CAST_APP;
            case 8:
                return SourceDTO.OPSHEET;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper
    @NotNull
    public ClientConfigDTO map(@NotNull ClientConfigData input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new ClientConfigDTO(getConfigurationsDTO(input), getClientConfigDeviceDTO(input), input.getEnabled(), input.getId(), getClientConfigQueueDTO(input), getSourceDTO(input));
    }
}
