package com.disney.wdpro.locationservices.location_regions.services.models.remote_config;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.ProductAvailabilityUseCase;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.locationservices.location_regions.services.enums.Source;
import com.disney.wdpro.locationservices.location_regions.services.models.common.BaseServiceModel;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003JW\u0010(\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010)\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\nHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfig;", "Lcom/disney/wdpro/locationservices/location_regions/services/models/common/BaseServiceModel;", "configurations", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigThreshold;", "device", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigDevice;", ProductAvailabilityUseCase.STATUS_ENABLE, C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "queue", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigQueue;", "source", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "expiryDateTime", "Ljava/util/Date;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigDevice;ZLjava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigQueue;Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;Ljava/util/Date;)V", "getConfigurations", "()Ljava/util/List;", "getDevice", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigDevice;", "getEnabled", "()Z", "getId", "()Ljava/lang/String;", "getQueue", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfigQueue;", "getSource", "()Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "getExpiryDateTime", "()Ljava/util/Date;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ClientConfig implements BaseServiceModel {
    private final List<ClientConfigThreshold> configurations;
    private final ClientConfigDevice device;
    private final boolean enabled;
    private final Date expiryDateTime;
    private final String id;
    private final ClientConfigQueue queue;
    private final Source source;

    public ClientConfig(List<ClientConfigThreshold> list, ClientConfigDevice clientConfigDevice, boolean z, String str, ClientConfigQueue clientConfigQueue, Source source, Date date) {
        Intrinsics.checkNotNullParameter(list, "configurations");
        Intrinsics.checkNotNullParameter(clientConfigDevice, "device");
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(clientConfigQueue, "queue");
        Intrinsics.checkNotNullParameter(source, "source");
        this.configurations = list;
        this.device = clientConfigDevice;
        this.enabled = z;
        this.id = str;
        this.queue = clientConfigQueue;
        this.source = source;
        this.expiryDateTime = date;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ClientConfig copy$default(ClientConfig clientConfig, List list, ClientConfigDevice clientConfigDevice, boolean z, String str, ClientConfigQueue clientConfigQueue, Source source, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            list = clientConfig.configurations;
        }
        if ((i & 2) != 0) {
            clientConfigDevice = clientConfig.device;
        }
        if ((i & 4) != 0) {
            z = clientConfig.enabled;
        }
        if ((i & 8) != 0) {
            str = clientConfig.id;
        }
        if ((i & 16) != 0) {
            clientConfigQueue = clientConfig.queue;
        }
        if ((i & 32) != 0) {
            source = clientConfig.source;
        }
        if ((i & 64) != 0) {
            date = clientConfig.expiryDateTime;
        }
        Source source2 = source;
        Date date2 = date;
        ClientConfigQueue clientConfigQueue2 = clientConfigQueue;
        boolean z2 = z;
        return clientConfig.copy(list, clientConfigDevice, z2, str, clientConfigQueue2, source2, date2);
    }

    public final List<ClientConfigThreshold> component1() {
        return this.configurations;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ClientConfigDevice getDevice() {
        return this.device;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ClientConfigQueue getQueue() {
        return this.queue;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Source getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Date getExpiryDateTime() {
        return this.expiryDateTime;
    }

    public final ClientConfig copy(List<ClientConfigThreshold> configurations, ClientConfigDevice device, boolean enabled, String id, ClientConfigQueue queue, Source source, Date expiryDateTime) {
        Intrinsics.checkNotNullParameter(configurations, "configurations");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(queue, "queue");
        Intrinsics.checkNotNullParameter(source, "source");
        return new ClientConfig(configurations, device, enabled, id, queue, source, expiryDateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientConfig)) {
            return false;
        }
        ClientConfig clientConfig = (ClientConfig) other;
        return Intrinsics.areEqual(this.configurations, clientConfig.configurations) && Intrinsics.areEqual(this.device, clientConfig.device) && this.enabled == clientConfig.enabled && Intrinsics.areEqual(this.id, clientConfig.id) && Intrinsics.areEqual(this.queue, clientConfig.queue) && this.source == clientConfig.source && Intrinsics.areEqual(this.expiryDateTime, clientConfig.expiryDateTime);
    }

    public final List<ClientConfigThreshold> getConfigurations() {
        return this.configurations;
    }

    public final ClientConfigDevice getDevice() {
        return this.device;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.models.common.BaseServiceModel
    public Date getExpiryDateTime() {
        return this.expiryDateTime;
    }

    public final String getId() {
        return this.id;
    }

    public final ClientConfigQueue getQueue() {
        return this.queue;
    }

    public final Source getSource() {
        return this.source;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.configurations.hashCode() * 31) + this.device.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.id.hashCode()) * 31) + this.queue.hashCode()) * 31) + this.source.hashCode()) * 31;
        Date date = this.expiryDateTime;
        return iHashCode + (date == null ? 0 : date.hashCode());
    }

    public String toString() {
        return "ClientConfig(configurations=" + this.configurations + ", device=" + this.device + ", enabled=" + this.enabled + ", id=" + this.id + ", queue=" + this.queue + ", source=" + this.source + ", expiryDateTime=" + this.expiryDateTime + ")";
    }

    public /* synthetic */ ClientConfig(List list, ClientConfigDevice clientConfigDevice, boolean z, String str, ClientConfigQueue clientConfigQueue, Source source, Date date, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, clientConfigDevice, z, str, clientConfigQueue, source, (i & 64) != 0 ? null : date);
    }
}
