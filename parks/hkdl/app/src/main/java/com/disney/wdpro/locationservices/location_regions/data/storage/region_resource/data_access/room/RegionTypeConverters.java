package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room;

import com.couchbase.lite.internal.core.C4Constants;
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

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\fH\u0007J\u001a\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\t2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0007J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0013H\u0007J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0016H\u0007J\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\u001a\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0019H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionTypeConverters;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "gson", "Lcom/google/gson/Gson;", "toGeoPolygonData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPolygonData;", "value", C4Constants.LogDomain.DEFAULT, "fromGeoPolygonData", "toGeoPointData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/GeoPointData;", "fromGeoPointData", "toRegionBeaconDataList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionBeaconData;", "fromRegionBeaconDataList", "toRegionLevelData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/RegionLevelData;", "fromRegionLevelData", "toMonitoringPolicyPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;", "fromMonitoringPolicyPrecision", "toCustomMonitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;", "fromCustomMonitoringPolicy", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nRegionTypeConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegionTypeConverters.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionTypeConverters\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
public final class RegionTypeConverters {
    private final Gson gson = new Gson();

    public final String fromCustomMonitoringPolicy(ClientConfigMonitoringPolicyData value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return gson == null ? gson.toJson(value) : GsonInstrumentation.toJson(gson, value);
    }

    public final String fromGeoPointData(GeoPointData value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return gson == null ? gson.toJson(value) : GsonInstrumentation.toJson(gson, value);
    }

    public final String fromGeoPolygonData(GeoPolygonData value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return gson == null ? gson.toJson(value) : GsonInstrumentation.toJson(gson, value);
    }

    public final String fromMonitoringPolicyPrecision(ClientMonitoringPolicyPrecisionData value) {
        if (value != null) {
            return value.name();
        }
        return null;
    }

    public final String fromRegionBeaconDataList(List<RegionBeaconData> value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return gson == null ? gson.toJson(value) : GsonInstrumentation.toJson(gson, value);
    }

    public final String fromRegionLevelData(RegionLevelData value) {
        if (value != null) {
            return value.name();
        }
        return null;
    }

    public final ClientConfigMonitoringPolicyData toCustomMonitoringPolicy(String value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return (ClientConfigMonitoringPolicyData) (gson == null ? gson.fromJson(value, ClientConfigMonitoringPolicyData.class) : GsonInstrumentation.fromJson(gson, value, ClientConfigMonitoringPolicyData.class));
    }

    public final GeoPointData toGeoPointData(String value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return (GeoPointData) (gson == null ? gson.fromJson(value, GeoPointData.class) : GsonInstrumentation.fromJson(gson, value, GeoPointData.class));
    }

    public final GeoPolygonData toGeoPolygonData(String value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return (GeoPolygonData) (gson == null ? gson.fromJson(value, GeoPolygonData.class) : GsonInstrumentation.fromJson(gson, value, GeoPolygonData.class));
    }

    public final ClientMonitoringPolicyPrecisionData toMonitoringPolicyPrecision(String value) {
        if (value != null) {
            return ClientMonitoringPolicyPrecisionData.valueOf(value);
        }
        return null;
    }

    public final List<RegionBeaconData> toRegionBeaconDataList(String value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        Object objFromJson = gson == null ? gson.fromJson(value, RegionBeaconData[].class) : GsonInstrumentation.fromJson(gson, value, RegionBeaconData[].class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return ArraysKt.toList((Object[]) objFromJson);
    }

    public final RegionLevelData toRegionLevelData(String value) {
        if (value != null) {
            return RegionLevelData.valueOf(value);
        }
        return null;
    }
}
