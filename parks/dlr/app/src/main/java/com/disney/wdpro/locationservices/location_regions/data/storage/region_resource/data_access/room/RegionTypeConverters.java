package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.GeoPointData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.GeoPolygonData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.RegionBeaconData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.RegionLevelData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigMonitoringPolicyData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientMonitoringPolicyPrecisionData;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\fH\u0007J\u001a\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\t2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0007J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0013H\u0007J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0016H\u0007J\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\u001a\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0019H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionTypeConverters;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "gson", "Lcom/google/gson/Gson;", "toGeoPolygonData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPolygonData;", "value", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "fromGeoPolygonData", "toGeoPointData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPointData;", "fromGeoPointData", "toRegionBeaconDataList", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionBeaconData;", "fromRegionBeaconDataList", "toRegionLevelData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionLevelData;", "fromRegionLevelData", "toMonitoringPolicyPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;", "fromMonitoringPolicyPrecision", "toCustomMonitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;", "fromCustomMonitoringPolicy", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nRegionTypeConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegionTypeConverters.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionTypeConverters\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
public final class RegionTypeConverters {

    @NotNull
    private final Gson gson = new Gson();

    @Nullable
    public final String fromCustomMonitoringPolicy(@Nullable ClientConfigMonitoringPolicyData value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return gson == null ? gson.toJson(value) : GsonInstrumentation.toJson(gson, value);
    }

    @Nullable
    public final String fromGeoPointData(@Nullable GeoPointData value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return gson == null ? gson.toJson(value) : GsonInstrumentation.toJson(gson, value);
    }

    @Nullable
    public final String fromGeoPolygonData(@Nullable GeoPolygonData value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return gson == null ? gson.toJson(value) : GsonInstrumentation.toJson(gson, value);
    }

    @Nullable
    public final String fromMonitoringPolicyPrecision(@Nullable ClientMonitoringPolicyPrecisionData value) {
        if (value != null) {
            return value.name();
        }
        return null;
    }

    @Nullable
    public final String fromRegionBeaconDataList(@Nullable List<RegionBeaconData> value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return gson == null ? gson.toJson(value) : GsonInstrumentation.toJson(gson, value);
    }

    @Nullable
    public final String fromRegionLevelData(@Nullable RegionLevelData value) {
        if (value != null) {
            return value.name();
        }
        return null;
    }

    @Nullable
    public final ClientConfigMonitoringPolicyData toCustomMonitoringPolicy(@Nullable String value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return (ClientConfigMonitoringPolicyData) (gson == null ? gson.fromJson(value, ClientConfigMonitoringPolicyData.class) : GsonInstrumentation.fromJson(gson, value, ClientConfigMonitoringPolicyData.class));
    }

    @Nullable
    public final GeoPointData toGeoPointData(@Nullable String value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return (GeoPointData) (gson == null ? gson.fromJson(value, GeoPointData.class) : GsonInstrumentation.fromJson(gson, value, GeoPointData.class));
    }

    @Nullable
    public final GeoPolygonData toGeoPolygonData(@Nullable String value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return (GeoPolygonData) (gson == null ? gson.fromJson(value, GeoPolygonData.class) : GsonInstrumentation.fromJson(gson, value, GeoPolygonData.class));
    }

    @Nullable
    public final ClientMonitoringPolicyPrecisionData toMonitoringPolicyPrecision(@Nullable String value) {
        if (value != null) {
            return ClientMonitoringPolicyPrecisionData.valueOf(value);
        }
        return null;
    }

    @Nullable
    public final List<RegionBeaconData> toRegionBeaconDataList(@Nullable String value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        Object objFromJson = gson == null ? gson.fromJson(value, RegionBeaconData[].class) : GsonInstrumentation.fromJson(gson, value, RegionBeaconData[].class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return ArraysKt.toList((Object[]) objFromJson);
    }

    @Nullable
    public final RegionLevelData toRegionLevelData(@Nullable String value) {
        if (value != null) {
            return RegionLevelData.valueOf(value);
        }
        return null;
    }
}
