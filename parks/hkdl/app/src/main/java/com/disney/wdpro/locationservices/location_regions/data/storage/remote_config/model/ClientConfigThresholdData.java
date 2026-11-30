package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010HÆ\u0003Jc\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u000bHÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00060"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigThresholdData;", C4Constants.LogDomain.DEFAULT, "batteryLevelThreshold", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "desiredAccuracy", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigAccuracyData;", "inRegionMonitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;", "onAppForegroundLocationCheckFrequencyInSeconds", C4Constants.LogDomain.DEFAULT, "outOfRegionMonitoringPolicy", "outOfRegionPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;", "monitoringPolicies", C4Constants.LogDomain.DEFAULT, "<init>", "(DLjava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigAccuracyData;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;ILcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;Ljava/util/List;)V", "getBatteryLevelThreshold", "()D", "getId", "()Ljava/lang/String;", "getDesiredAccuracy", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigAccuracyData;", "getInRegionMonitoringPolicy", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;", "getOnAppForegroundLocationCheckFrequencyInSeconds", "()I", "getOutOfRegionMonitoringPolicy", "getOutOfRegionPrecision", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;", "getMonitoringPolicies", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ClientConfigThresholdData {
    private final double batteryLevelThreshold;
    private final ClientConfigAccuracyData desiredAccuracy;
    private final String id;
    private final ClientConfigMonitoringPolicyData inRegionMonitoringPolicy;
    private final List<ClientConfigMonitoringPolicyData> monitoringPolicies;
    private final int onAppForegroundLocationCheckFrequencyInSeconds;
    private final ClientConfigMonitoringPolicyData outOfRegionMonitoringPolicy;
    private final ClientMonitoringPolicyPrecisionData outOfRegionPrecision;

    public ClientConfigThresholdData(double d, String str, ClientConfigAccuracyData clientConfigAccuracyData, ClientConfigMonitoringPolicyData clientConfigMonitoringPolicyData, int i, ClientConfigMonitoringPolicyData clientConfigMonitoringPolicyData2, ClientMonitoringPolicyPrecisionData clientMonitoringPolicyPrecisionData, List<ClientConfigMonitoringPolicyData> list) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(clientConfigAccuracyData, "desiredAccuracy");
        Intrinsics.checkNotNullParameter(clientConfigMonitoringPolicyData, "inRegionMonitoringPolicy");
        Intrinsics.checkNotNullParameter(clientConfigMonitoringPolicyData2, "outOfRegionMonitoringPolicy");
        this.batteryLevelThreshold = d;
        this.id = str;
        this.desiredAccuracy = clientConfigAccuracyData;
        this.inRegionMonitoringPolicy = clientConfigMonitoringPolicyData;
        this.onAppForegroundLocationCheckFrequencyInSeconds = i;
        this.outOfRegionMonitoringPolicy = clientConfigMonitoringPolicyData2;
        this.outOfRegionPrecision = clientMonitoringPolicyPrecisionData;
        this.monitoringPolicies = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ClientConfigThresholdData copy$default(ClientConfigThresholdData clientConfigThresholdData, double d, String str, ClientConfigAccuracyData clientConfigAccuracyData, ClientConfigMonitoringPolicyData clientConfigMonitoringPolicyData, int i, ClientConfigMonitoringPolicyData clientConfigMonitoringPolicyData2, ClientMonitoringPolicyPrecisionData clientMonitoringPolicyPrecisionData, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d = clientConfigThresholdData.batteryLevelThreshold;
        }
        double d2 = d;
        if ((i2 & 2) != 0) {
            str = clientConfigThresholdData.id;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            clientConfigAccuracyData = clientConfigThresholdData.desiredAccuracy;
        }
        ClientConfigAccuracyData clientConfigAccuracyData2 = clientConfigAccuracyData;
        if ((i2 & 8) != 0) {
            clientConfigMonitoringPolicyData = clientConfigThresholdData.inRegionMonitoringPolicy;
        }
        return clientConfigThresholdData.copy(d2, str2, clientConfigAccuracyData2, clientConfigMonitoringPolicyData, (i2 & 16) != 0 ? clientConfigThresholdData.onAppForegroundLocationCheckFrequencyInSeconds : i, (i2 & 32) != 0 ? clientConfigThresholdData.outOfRegionMonitoringPolicy : clientConfigMonitoringPolicyData2, (i2 & 64) != 0 ? clientConfigThresholdData.outOfRegionPrecision : clientMonitoringPolicyPrecisionData, (i2 & 128) != 0 ? clientConfigThresholdData.monitoringPolicies : list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getBatteryLevelThreshold() {
        return this.batteryLevelThreshold;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ClientConfigAccuracyData getDesiredAccuracy() {
        return this.desiredAccuracy;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ClientConfigMonitoringPolicyData getInRegionMonitoringPolicy() {
        return this.inRegionMonitoringPolicy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getOnAppForegroundLocationCheckFrequencyInSeconds() {
        return this.onAppForegroundLocationCheckFrequencyInSeconds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ClientConfigMonitoringPolicyData getOutOfRegionMonitoringPolicy() {
        return this.outOfRegionMonitoringPolicy;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ClientMonitoringPolicyPrecisionData getOutOfRegionPrecision() {
        return this.outOfRegionPrecision;
    }

    public final List<ClientConfigMonitoringPolicyData> component8() {
        return this.monitoringPolicies;
    }

    public final ClientConfigThresholdData copy(double batteryLevelThreshold, String id, ClientConfigAccuracyData desiredAccuracy, ClientConfigMonitoringPolicyData inRegionMonitoringPolicy, int onAppForegroundLocationCheckFrequencyInSeconds, ClientConfigMonitoringPolicyData outOfRegionMonitoringPolicy, ClientMonitoringPolicyPrecisionData outOfRegionPrecision, List<ClientConfigMonitoringPolicyData> monitoringPolicies) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(desiredAccuracy, "desiredAccuracy");
        Intrinsics.checkNotNullParameter(inRegionMonitoringPolicy, "inRegionMonitoringPolicy");
        Intrinsics.checkNotNullParameter(outOfRegionMonitoringPolicy, "outOfRegionMonitoringPolicy");
        return new ClientConfigThresholdData(batteryLevelThreshold, id, desiredAccuracy, inRegionMonitoringPolicy, onAppForegroundLocationCheckFrequencyInSeconds, outOfRegionMonitoringPolicy, outOfRegionPrecision, monitoringPolicies);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientConfigThresholdData)) {
            return false;
        }
        ClientConfigThresholdData clientConfigThresholdData = (ClientConfigThresholdData) other;
        return Double.compare(this.batteryLevelThreshold, clientConfigThresholdData.batteryLevelThreshold) == 0 && Intrinsics.areEqual(this.id, clientConfigThresholdData.id) && this.desiredAccuracy == clientConfigThresholdData.desiredAccuracy && Intrinsics.areEqual(this.inRegionMonitoringPolicy, clientConfigThresholdData.inRegionMonitoringPolicy) && this.onAppForegroundLocationCheckFrequencyInSeconds == clientConfigThresholdData.onAppForegroundLocationCheckFrequencyInSeconds && Intrinsics.areEqual(this.outOfRegionMonitoringPolicy, clientConfigThresholdData.outOfRegionMonitoringPolicy) && this.outOfRegionPrecision == clientConfigThresholdData.outOfRegionPrecision && Intrinsics.areEqual(this.monitoringPolicies, clientConfigThresholdData.monitoringPolicies);
    }

    public final double getBatteryLevelThreshold() {
        return this.batteryLevelThreshold;
    }

    public final ClientConfigAccuracyData getDesiredAccuracy() {
        return this.desiredAccuracy;
    }

    public final String getId() {
        return this.id;
    }

    public final ClientConfigMonitoringPolicyData getInRegionMonitoringPolicy() {
        return this.inRegionMonitoringPolicy;
    }

    public final List<ClientConfigMonitoringPolicyData> getMonitoringPolicies() {
        return this.monitoringPolicies;
    }

    public final int getOnAppForegroundLocationCheckFrequencyInSeconds() {
        return this.onAppForegroundLocationCheckFrequencyInSeconds;
    }

    public final ClientConfigMonitoringPolicyData getOutOfRegionMonitoringPolicy() {
        return this.outOfRegionMonitoringPolicy;
    }

    public final ClientMonitoringPolicyPrecisionData getOutOfRegionPrecision() {
        return this.outOfRegionPrecision;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Double.hashCode(this.batteryLevelThreshold) * 31) + this.id.hashCode()) * 31) + this.desiredAccuracy.hashCode()) * 31) + this.inRegionMonitoringPolicy.hashCode()) * 31) + Integer.hashCode(this.onAppForegroundLocationCheckFrequencyInSeconds)) * 31) + this.outOfRegionMonitoringPolicy.hashCode()) * 31;
        ClientMonitoringPolicyPrecisionData clientMonitoringPolicyPrecisionData = this.outOfRegionPrecision;
        int iHashCode2 = (iHashCode + (clientMonitoringPolicyPrecisionData == null ? 0 : clientMonitoringPolicyPrecisionData.hashCode())) * 31;
        List<ClientConfigMonitoringPolicyData> list = this.monitoringPolicies;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ClientConfigThresholdData(batteryLevelThreshold=" + this.batteryLevelThreshold + ", id=" + this.id + ", desiredAccuracy=" + this.desiredAccuracy + ", inRegionMonitoringPolicy=" + this.inRegionMonitoringPolicy + ", onAppForegroundLocationCheckFrequencyInSeconds=" + this.onAppForegroundLocationCheckFrequencyInSeconds + ", outOfRegionMonitoringPolicy=" + this.outOfRegionMonitoringPolicy + ", outOfRegionPrecision=" + this.outOfRegionPrecision + ", monitoringPolicies=" + this.monitoringPolicies + ")";
    }
}
