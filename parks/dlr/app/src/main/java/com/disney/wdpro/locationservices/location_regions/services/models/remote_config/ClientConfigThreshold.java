package com.disney.wdpro.locationservices.location_regions.services.models.remote_config;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010HÆ\u0003Ja\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u000bHÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00060"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigThreshold;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "batteryLevelThreshold", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "id", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "desiredAccuracy", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigAccuracy;", "inRegionMonitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicy;", "onAppForegroundLocationCheckFrequencyInSeconds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "outOfRegionMonitoringPolicy", "outOfRegionPrecision", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicyPrecision;", "monitoringPolicies", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(DLjava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigAccuracy;Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicy;ILcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicy;Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicyPrecision;Ljava/util/List;)V", "getBatteryLevelThreshold", "()D", "getId", "()Ljava/lang/String;", "getDesiredAccuracy", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigAccuracy;", "getInRegionMonitoringPolicy", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicy;", "getOnAppForegroundLocationCheckFrequencyInSeconds", "()I", "getOutOfRegionMonitoringPolicy", "getOutOfRegionPrecision", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicyPrecision;", "getMonitoringPolicies", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ClientConfigThreshold {
    private final double batteryLevelThreshold;

    @NotNull
    private final ClientConfigAccuracy desiredAccuracy;

    @NotNull
    private final String id;

    @NotNull
    private final ClientMonitoringPolicy inRegionMonitoringPolicy;

    @Nullable
    private final List<ClientMonitoringPolicy> monitoringPolicies;
    private final int onAppForegroundLocationCheckFrequencyInSeconds;

    @NotNull
    private final ClientMonitoringPolicy outOfRegionMonitoringPolicy;

    @NotNull
    private final ClientMonitoringPolicyPrecision outOfRegionPrecision;

    public ClientConfigThreshold(double d, @NotNull String str, @NotNull ClientConfigAccuracy clientConfigAccuracy, @NotNull ClientMonitoringPolicy clientMonitoringPolicy, int i, @NotNull ClientMonitoringPolicy clientMonitoringPolicy2, @NotNull ClientMonitoringPolicyPrecision clientMonitoringPolicyPrecision, @Nullable List<ClientMonitoringPolicy> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(clientConfigAccuracy, "desiredAccuracy");
        Intrinsics.checkNotNullParameter(clientMonitoringPolicy, "inRegionMonitoringPolicy");
        Intrinsics.checkNotNullParameter(clientMonitoringPolicy2, "outOfRegionMonitoringPolicy");
        Intrinsics.checkNotNullParameter(clientMonitoringPolicyPrecision, "outOfRegionPrecision");
        this.batteryLevelThreshold = d;
        this.id = str;
        this.desiredAccuracy = clientConfigAccuracy;
        this.inRegionMonitoringPolicy = clientMonitoringPolicy;
        this.onAppForegroundLocationCheckFrequencyInSeconds = i;
        this.outOfRegionMonitoringPolicy = clientMonitoringPolicy2;
        this.outOfRegionPrecision = clientMonitoringPolicyPrecision;
        this.monitoringPolicies = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ClientConfigThreshold copy$default(ClientConfigThreshold clientConfigThreshold, double d, String str, ClientConfigAccuracy clientConfigAccuracy, ClientMonitoringPolicy clientMonitoringPolicy, int i, ClientMonitoringPolicy clientMonitoringPolicy2, ClientMonitoringPolicyPrecision clientMonitoringPolicyPrecision, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d = clientConfigThreshold.batteryLevelThreshold;
        }
        double d2 = d;
        if ((i2 & 2) != 0) {
            str = clientConfigThreshold.id;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            clientConfigAccuracy = clientConfigThreshold.desiredAccuracy;
        }
        ClientConfigAccuracy clientConfigAccuracy2 = clientConfigAccuracy;
        if ((i2 & 8) != 0) {
            clientMonitoringPolicy = clientConfigThreshold.inRegionMonitoringPolicy;
        }
        return clientConfigThreshold.copy(d2, str2, clientConfigAccuracy2, clientMonitoringPolicy, (i2 & 16) != 0 ? clientConfigThreshold.onAppForegroundLocationCheckFrequencyInSeconds : i, (i2 & 32) != 0 ? clientConfigThreshold.outOfRegionMonitoringPolicy : clientMonitoringPolicy2, (i2 & 64) != 0 ? clientConfigThreshold.outOfRegionPrecision : clientMonitoringPolicyPrecision, (i2 & Barcode.ITF) != 0 ? clientConfigThreshold.monitoringPolicies : list);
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
    public final ClientConfigAccuracy getDesiredAccuracy() {
        return this.desiredAccuracy;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ClientMonitoringPolicy getInRegionMonitoringPolicy() {
        return this.inRegionMonitoringPolicy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getOnAppForegroundLocationCheckFrequencyInSeconds() {
        return this.onAppForegroundLocationCheckFrequencyInSeconds;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ClientMonitoringPolicy getOutOfRegionMonitoringPolicy() {
        return this.outOfRegionMonitoringPolicy;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ClientMonitoringPolicyPrecision getOutOfRegionPrecision() {
        return this.outOfRegionPrecision;
    }

    @Nullable
    public final List<ClientMonitoringPolicy> component8() {
        return this.monitoringPolicies;
    }

    @NotNull
    public final ClientConfigThreshold copy(double batteryLevelThreshold, @NotNull String id, @NotNull ClientConfigAccuracy desiredAccuracy, @NotNull ClientMonitoringPolicy inRegionMonitoringPolicy, int onAppForegroundLocationCheckFrequencyInSeconds, @NotNull ClientMonitoringPolicy outOfRegionMonitoringPolicy, @NotNull ClientMonitoringPolicyPrecision outOfRegionPrecision, @Nullable List<ClientMonitoringPolicy> monitoringPolicies) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(desiredAccuracy, "desiredAccuracy");
        Intrinsics.checkNotNullParameter(inRegionMonitoringPolicy, "inRegionMonitoringPolicy");
        Intrinsics.checkNotNullParameter(outOfRegionMonitoringPolicy, "outOfRegionMonitoringPolicy");
        Intrinsics.checkNotNullParameter(outOfRegionPrecision, "outOfRegionPrecision");
        return new ClientConfigThreshold(batteryLevelThreshold, id, desiredAccuracy, inRegionMonitoringPolicy, onAppForegroundLocationCheckFrequencyInSeconds, outOfRegionMonitoringPolicy, outOfRegionPrecision, monitoringPolicies);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientConfigThreshold)) {
            return false;
        }
        ClientConfigThreshold clientConfigThreshold = (ClientConfigThreshold) other;
        return Double.compare(this.batteryLevelThreshold, clientConfigThreshold.batteryLevelThreshold) == 0 && Intrinsics.areEqual(this.id, clientConfigThreshold.id) && this.desiredAccuracy == clientConfigThreshold.desiredAccuracy && Intrinsics.areEqual(this.inRegionMonitoringPolicy, clientConfigThreshold.inRegionMonitoringPolicy) && this.onAppForegroundLocationCheckFrequencyInSeconds == clientConfigThreshold.onAppForegroundLocationCheckFrequencyInSeconds && Intrinsics.areEqual(this.outOfRegionMonitoringPolicy, clientConfigThreshold.outOfRegionMonitoringPolicy) && this.outOfRegionPrecision == clientConfigThreshold.outOfRegionPrecision && Intrinsics.areEqual(this.monitoringPolicies, clientConfigThreshold.monitoringPolicies);
    }

    public final double getBatteryLevelThreshold() {
        return this.batteryLevelThreshold;
    }

    @NotNull
    public final ClientConfigAccuracy getDesiredAccuracy() {
        return this.desiredAccuracy;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final ClientMonitoringPolicy getInRegionMonitoringPolicy() {
        return this.inRegionMonitoringPolicy;
    }

    @Nullable
    public final List<ClientMonitoringPolicy> getMonitoringPolicies() {
        return this.monitoringPolicies;
    }

    public final int getOnAppForegroundLocationCheckFrequencyInSeconds() {
        return this.onAppForegroundLocationCheckFrequencyInSeconds;
    }

    @NotNull
    public final ClientMonitoringPolicy getOutOfRegionMonitoringPolicy() {
        return this.outOfRegionMonitoringPolicy;
    }

    @NotNull
    public final ClientMonitoringPolicyPrecision getOutOfRegionPrecision() {
        return this.outOfRegionPrecision;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Double.hashCode(this.batteryLevelThreshold) * 31) + this.id.hashCode()) * 31) + this.desiredAccuracy.hashCode()) * 31) + this.inRegionMonitoringPolicy.hashCode()) * 31) + Integer.hashCode(this.onAppForegroundLocationCheckFrequencyInSeconds)) * 31) + this.outOfRegionMonitoringPolicy.hashCode()) * 31) + this.outOfRegionPrecision.hashCode()) * 31;
        List<ClientMonitoringPolicy> list = this.monitoringPolicies;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "ClientConfigThreshold(batteryLevelThreshold=" + this.batteryLevelThreshold + ", id=" + this.id + ", desiredAccuracy=" + this.desiredAccuracy + ", inRegionMonitoringPolicy=" + this.inRegionMonitoringPolicy + ", onAppForegroundLocationCheckFrequencyInSeconds=" + this.onAppForegroundLocationCheckFrequencyInSeconds + ", outOfRegionMonitoringPolicy=" + this.outOfRegionMonitoringPolicy + ", outOfRegionPrecision=" + this.outOfRegionPrecision + ", monitoringPolicies=" + this.monitoringPolicies + ")";
    }
}
