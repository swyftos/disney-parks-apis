package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.retriever;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.battery.BatteryInfo;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigThresholdDTO;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/retriever/ClientConfigThresholdDTORetriever;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "getClientConfigThresholdDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigThresholdDTO;", "batteryInfo", "Lcom/disney/wdpro/locationservices/location_core/battery/BatteryInfo;", "currentConfig", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;", "getCorrectedBatteryLevel", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClientConfigThresholdDTORetriever.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClientConfigThresholdDTORetriever.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/retriever/ClientConfigThresholdDTORetriever\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,21:1\n295#2,2:22\n*S KotlinDebug\n*F\n+ 1 ClientConfigThresholdDTORetriever.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/retriever/ClientConfigThresholdDTORetriever\n*L\n13#1:22,2\n*E\n"})
public final class ClientConfigThresholdDTORetriever {
    @Inject
    public ClientConfigThresholdDTORetriever() {
    }

    private final float getCorrectedBatteryLevel(BatteryInfo batteryInfo) {
        float batteryLevel = batteryInfo.getBatteryLevel();
        if (batteryLevel < BitmapDescriptorFactory.HUE_RED) {
            return 1.0f;
        }
        return batteryLevel;
    }

    @NotNull
    public final ClientConfigThresholdDTO getClientConfigThresholdDTO(@NotNull BatteryInfo batteryInfo, @NotNull ClientConfigDTO currentConfig) {
        Object next;
        Intrinsics.checkNotNullParameter(batteryInfo, "batteryInfo");
        Intrinsics.checkNotNullParameter(currentConfig, "currentConfig");
        float correctedBatteryLevel = getCorrectedBatteryLevel(batteryInfo);
        Iterator<T> it = currentConfig.getConfigurations().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (correctedBatteryLevel <= ((ClientConfigThresholdDTO) next).getBatteryLevelThreshold());
        ClientConfigThresholdDTO clientConfigThresholdDTO = (ClientConfigThresholdDTO) next;
        return clientConfigThresholdDTO == null ? (ClientConfigThresholdDTO) CollectionsKt.first(currentConfig.getConfigurations()) : clientConfigThresholdDTO;
    }
}
