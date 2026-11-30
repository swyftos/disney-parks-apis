package com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0\u0010HÆ\u0003J_\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u000bHÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00060"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigThresholdDTO;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "batteryLevelThreshold", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "id", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "desiredAccuracy", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigAccuracyDTO;", "inRegionMonitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;", "onAppForegroundLocationCheckFrequencyInSeconds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "outOfRegionMonitoringPolicy", "outOfRegionPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyPrecisionDTO;", "monitoringPolicies", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(DLjava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigAccuracyDTO;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;ILcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyPrecisionDTO;Ljava/util/List;)V", "getBatteryLevelThreshold", "()D", "getId", "()Ljava/lang/String;", "getDesiredAccuracy", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigAccuracyDTO;", "getInRegionMonitoringPolicy", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;", "getOnAppForegroundLocationCheckFrequencyInSeconds", "()I", "getOutOfRegionMonitoringPolicy", "getOutOfRegionPrecision", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyPrecisionDTO;", "getMonitoringPolicies", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ClientConfigThresholdDTO {
    private final double batteryLevelThreshold;

    @NotNull
    private final ClientConfigAccuracyDTO desiredAccuracy;

    @NotNull
    private final String id;

    @NotNull
    private final ClientMonitoringPolicyDTO inRegionMonitoringPolicy;

    @NotNull
    private final List<ClientMonitoringPolicyDTO> monitoringPolicies;
    private final int onAppForegroundLocationCheckFrequencyInSeconds;

    @NotNull
    private final ClientMonitoringPolicyDTO outOfRegionMonitoringPolicy;

    @NotNull
    private final ClientMonitoringPolicyPrecisionDTO outOfRegionPrecision;

    public ClientConfigThresholdDTO(double d, @NotNull String str, @NotNull ClientConfigAccuracyDTO clientConfigAccuracyDTO, @NotNull ClientMonitoringPolicyDTO clientMonitoringPolicyDTO, int i, @NotNull ClientMonitoringPolicyDTO clientMonitoringPolicyDTO2, @NotNull ClientMonitoringPolicyPrecisionDTO clientMonitoringPolicyPrecisionDTO, @NotNull List<ClientMonitoringPolicyDTO> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(clientConfigAccuracyDTO, "desiredAccuracy");
        Intrinsics.checkNotNullParameter(clientMonitoringPolicyDTO, "inRegionMonitoringPolicy");
        Intrinsics.checkNotNullParameter(clientMonitoringPolicyDTO2, "outOfRegionMonitoringPolicy");
        Intrinsics.checkNotNullParameter(clientMonitoringPolicyPrecisionDTO, "outOfRegionPrecision");
        Intrinsics.checkNotNullParameter(list, "monitoringPolicies");
        this.batteryLevelThreshold = d;
        this.id = str;
        this.desiredAccuracy = clientConfigAccuracyDTO;
        this.inRegionMonitoringPolicy = clientMonitoringPolicyDTO;
        this.onAppForegroundLocationCheckFrequencyInSeconds = i;
        this.outOfRegionMonitoringPolicy = clientMonitoringPolicyDTO2;
        this.outOfRegionPrecision = clientMonitoringPolicyPrecisionDTO;
        this.monitoringPolicies = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ClientConfigThresholdDTO copy$default(ClientConfigThresholdDTO clientConfigThresholdDTO, double d, String str, ClientConfigAccuracyDTO clientConfigAccuracyDTO, ClientMonitoringPolicyDTO clientMonitoringPolicyDTO, int i, ClientMonitoringPolicyDTO clientMonitoringPolicyDTO2, ClientMonitoringPolicyPrecisionDTO clientMonitoringPolicyPrecisionDTO, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d = clientConfigThresholdDTO.batteryLevelThreshold;
        }
        double d2 = d;
        if ((i2 & 2) != 0) {
            str = clientConfigThresholdDTO.id;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            clientConfigAccuracyDTO = clientConfigThresholdDTO.desiredAccuracy;
        }
        ClientConfigAccuracyDTO clientConfigAccuracyDTO2 = clientConfigAccuracyDTO;
        if ((i2 & 8) != 0) {
            clientMonitoringPolicyDTO = clientConfigThresholdDTO.inRegionMonitoringPolicy;
        }
        return clientConfigThresholdDTO.copy(d2, str2, clientConfigAccuracyDTO2, clientMonitoringPolicyDTO, (i2 & 16) != 0 ? clientConfigThresholdDTO.onAppForegroundLocationCheckFrequencyInSeconds : i, (i2 & 32) != 0 ? clientConfigThresholdDTO.outOfRegionMonitoringPolicy : clientMonitoringPolicyDTO2, (i2 & 64) != 0 ? clientConfigThresholdDTO.outOfRegionPrecision : clientMonitoringPolicyPrecisionDTO, (i2 & Barcode.ITF) != 0 ? clientConfigThresholdDTO.monitoringPolicies : list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getBatteryLevelThreshold() {
        return this.batteryLevelThreshold;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ClientConfigAccuracyDTO getDesiredAccuracy() {
        return this.desiredAccuracy;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ClientMonitoringPolicyDTO getInRegionMonitoringPolicy() {
        return this.inRegionMonitoringPolicy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getOnAppForegroundLocationCheckFrequencyInSeconds() {
        return this.onAppForegroundLocationCheckFrequencyInSeconds;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ClientMonitoringPolicyDTO getOutOfRegionMonitoringPolicy() {
        return this.outOfRegionMonitoringPolicy;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ClientMonitoringPolicyPrecisionDTO getOutOfRegionPrecision() {
        return this.outOfRegionPrecision;
    }

    @NotNull
    public final List<ClientMonitoringPolicyDTO> component8() {
        return this.monitoringPolicies;
    }

    @NotNull
    public final ClientConfigThresholdDTO copy(double batteryLevelThreshold, @NotNull String id, @NotNull ClientConfigAccuracyDTO desiredAccuracy, @NotNull ClientMonitoringPolicyDTO inRegionMonitoringPolicy, int onAppForegroundLocationCheckFrequencyInSeconds, @NotNull ClientMonitoringPolicyDTO outOfRegionMonitoringPolicy, @NotNull ClientMonitoringPolicyPrecisionDTO outOfRegionPrecision, @NotNull List<ClientMonitoringPolicyDTO> monitoringPolicies) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(desiredAccuracy, "desiredAccuracy");
        Intrinsics.checkNotNullParameter(inRegionMonitoringPolicy, "inRegionMonitoringPolicy");
        Intrinsics.checkNotNullParameter(outOfRegionMonitoringPolicy, "outOfRegionMonitoringPolicy");
        Intrinsics.checkNotNullParameter(outOfRegionPrecision, "outOfRegionPrecision");
        Intrinsics.checkNotNullParameter(monitoringPolicies, "monitoringPolicies");
        return new ClientConfigThresholdDTO(batteryLevelThreshold, id, desiredAccuracy, inRegionMonitoringPolicy, onAppForegroundLocationCheckFrequencyInSeconds, outOfRegionMonitoringPolicy, outOfRegionPrecision, monitoringPolicies);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientConfigThresholdDTO)) {
            return false;
        }
        ClientConfigThresholdDTO clientConfigThresholdDTO = (ClientConfigThresholdDTO) other;
        return Double.compare(this.batteryLevelThreshold, clientConfigThresholdDTO.batteryLevelThreshold) == 0 && Intrinsics.areEqual(this.id, clientConfigThresholdDTO.id) && this.desiredAccuracy == clientConfigThresholdDTO.desiredAccuracy && Intrinsics.areEqual(this.inRegionMonitoringPolicy, clientConfigThresholdDTO.inRegionMonitoringPolicy) && this.onAppForegroundLocationCheckFrequencyInSeconds == clientConfigThresholdDTO.onAppForegroundLocationCheckFrequencyInSeconds && Intrinsics.areEqual(this.outOfRegionMonitoringPolicy, clientConfigThresholdDTO.outOfRegionMonitoringPolicy) && this.outOfRegionPrecision == clientConfigThresholdDTO.outOfRegionPrecision && Intrinsics.areEqual(this.monitoringPolicies, clientConfigThresholdDTO.monitoringPolicies);
    }

    public final double getBatteryLevelThreshold() {
        return this.batteryLevelThreshold;
    }

    @NotNull
    public final ClientConfigAccuracyDTO getDesiredAccuracy() {
        return this.desiredAccuracy;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final ClientMonitoringPolicyDTO getInRegionMonitoringPolicy() {
        return this.inRegionMonitoringPolicy;
    }

    @NotNull
    public final List<ClientMonitoringPolicyDTO> getMonitoringPolicies() {
        return this.monitoringPolicies;
    }

    public final int getOnAppForegroundLocationCheckFrequencyInSeconds() {
        return this.onAppForegroundLocationCheckFrequencyInSeconds;
    }

    @NotNull
    public final ClientMonitoringPolicyDTO getOutOfRegionMonitoringPolicy() {
        return this.outOfRegionMonitoringPolicy;
    }

    @NotNull
    public final ClientMonitoringPolicyPrecisionDTO getOutOfRegionPrecision() {
        return this.outOfRegionPrecision;
    }

    public int hashCode() {
        return (((((((((((((Double.hashCode(this.batteryLevelThreshold) * 31) + this.id.hashCode()) * 31) + this.desiredAccuracy.hashCode()) * 31) + this.inRegionMonitoringPolicy.hashCode()) * 31) + Integer.hashCode(this.onAppForegroundLocationCheckFrequencyInSeconds)) * 31) + this.outOfRegionMonitoringPolicy.hashCode()) * 31) + this.outOfRegionPrecision.hashCode()) * 31) + this.monitoringPolicies.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClientConfigThresholdDTO(batteryLevelThreshold=" + this.batteryLevelThreshold + ", id=" + this.id + ", desiredAccuracy=" + this.desiredAccuracy + ", inRegionMonitoringPolicy=" + this.inRegionMonitoringPolicy + ", onAppForegroundLocationCheckFrequencyInSeconds=" + this.onAppForegroundLocationCheckFrequencyInSeconds + ", outOfRegionMonitoringPolicy=" + this.outOfRegionMonitoringPolicy + ", outOfRegionPrecision=" + this.outOfRegionPrecision + ", monitoringPolicies=" + this.monitoringPolicies + ")";
    }
}
