package com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003J\t\u0010\"\u001a\u00020\u000eHÆ\u0003JK\u0010#\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\nHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006)"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "configurations", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigThresholdDTO;", "device", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDeviceDTO;", "enabled", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "id", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "queue", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigQueueDTO;", "source", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDeviceDTO;ZLjava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigQueueDTO;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;)V", "getConfigurations", "()Ljava/util/List;", "getDevice", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDeviceDTO;", "getEnabled", "()Z", "getId", "()Ljava/lang/String;", "getQueue", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigQueueDTO;", "getSource", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ClientConfigDTO {

    @NotNull
    private final List<ClientConfigThresholdDTO> configurations;

    @NotNull
    private final ClientConfigDeviceDTO device;
    private final boolean enabled;

    @NotNull
    private final String id;

    @NotNull
    private final ClientConfigQueueDTO queue;

    @NotNull
    private final SourceDTO source;

    public ClientConfigDTO(@NotNull List<ClientConfigThresholdDTO> list, @NotNull ClientConfigDeviceDTO clientConfigDeviceDTO, boolean z, @NotNull String str, @NotNull ClientConfigQueueDTO clientConfigQueueDTO, @NotNull SourceDTO sourceDTO) {
        Intrinsics.checkNotNullParameter(list, "configurations");
        Intrinsics.checkNotNullParameter(clientConfigDeviceDTO, "device");
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(clientConfigQueueDTO, "queue");
        Intrinsics.checkNotNullParameter(sourceDTO, "source");
        this.configurations = list;
        this.device = clientConfigDeviceDTO;
        this.enabled = z;
        this.id = str;
        this.queue = clientConfigQueueDTO;
        this.source = sourceDTO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ClientConfigDTO copy$default(ClientConfigDTO clientConfigDTO, List list, ClientConfigDeviceDTO clientConfigDeviceDTO, boolean z, String str, ClientConfigQueueDTO clientConfigQueueDTO, SourceDTO sourceDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            list = clientConfigDTO.configurations;
        }
        if ((i & 2) != 0) {
            clientConfigDeviceDTO = clientConfigDTO.device;
        }
        if ((i & 4) != 0) {
            z = clientConfigDTO.enabled;
        }
        if ((i & 8) != 0) {
            str = clientConfigDTO.id;
        }
        if ((i & 16) != 0) {
            clientConfigQueueDTO = clientConfigDTO.queue;
        }
        if ((i & 32) != 0) {
            sourceDTO = clientConfigDTO.source;
        }
        ClientConfigQueueDTO clientConfigQueueDTO2 = clientConfigQueueDTO;
        SourceDTO sourceDTO2 = sourceDTO;
        return clientConfigDTO.copy(list, clientConfigDeviceDTO, z, str, clientConfigQueueDTO2, sourceDTO2);
    }

    @NotNull
    public final List<ClientConfigThresholdDTO> component1() {
        return this.configurations;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ClientConfigDeviceDTO getDevice() {
        return this.device;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ClientConfigQueueDTO getQueue() {
        return this.queue;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SourceDTO getSource() {
        return this.source;
    }

    @NotNull
    public final ClientConfigDTO copy(@NotNull List<ClientConfigThresholdDTO> configurations, @NotNull ClientConfigDeviceDTO device, boolean enabled, @NotNull String id, @NotNull ClientConfigQueueDTO queue, @NotNull SourceDTO source) {
        Intrinsics.checkNotNullParameter(configurations, "configurations");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(queue, "queue");
        Intrinsics.checkNotNullParameter(source, "source");
        return new ClientConfigDTO(configurations, device, enabled, id, queue, source);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientConfigDTO)) {
            return false;
        }
        ClientConfigDTO clientConfigDTO = (ClientConfigDTO) other;
        return Intrinsics.areEqual(this.configurations, clientConfigDTO.configurations) && Intrinsics.areEqual(this.device, clientConfigDTO.device) && this.enabled == clientConfigDTO.enabled && Intrinsics.areEqual(this.id, clientConfigDTO.id) && Intrinsics.areEqual(this.queue, clientConfigDTO.queue) && this.source == clientConfigDTO.source;
    }

    @NotNull
    public final List<ClientConfigThresholdDTO> getConfigurations() {
        return this.configurations;
    }

    @NotNull
    public final ClientConfigDeviceDTO getDevice() {
        return this.device;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final ClientConfigQueueDTO getQueue() {
        return this.queue;
    }

    @NotNull
    public final SourceDTO getSource() {
        return this.source;
    }

    public int hashCode() {
        return (((((((((this.configurations.hashCode() * 31) + this.device.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.id.hashCode()) * 31) + this.queue.hashCode()) * 31) + this.source.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClientConfigDTO(configurations=" + this.configurations + ", device=" + this.device + ", enabled=" + this.enabled + ", id=" + this.id + ", queue=" + this.queue + ", source=" + this.source + ")";
    }
}
