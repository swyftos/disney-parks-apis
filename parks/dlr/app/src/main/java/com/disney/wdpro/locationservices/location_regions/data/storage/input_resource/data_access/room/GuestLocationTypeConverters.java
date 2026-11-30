package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.model.CoordinatesData;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GPSPointTypeData;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GuestIDTypeData;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.UserTypeData;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\fH\u0007J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u000fH\u0007J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0012H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GuestLocationTypeConverters;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "gson", "Lcom/google/gson/Gson;", "toGuestIDTypeData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GuestIDTypeData;", "value", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "fromGuestIDTypeData", "toCoordinatesData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/model/CoordinatesData;", "fromCoordinatesData", "toGPSPointTypeData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GPSPointTypeData;", "fromGPSPointTypeData", "toUserTypeData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/UserTypeData;", "fromUserTypeData", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nGuestLocationTypeConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestLocationTypeConverters.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GuestLocationTypeConverters\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"})
public final class GuestLocationTypeConverters {

    @NotNull
    private final Gson gson = new Gson();

    @Nullable
    public final String fromCoordinatesData(@Nullable CoordinatesData value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return gson == null ? gson.toJson(value) : GsonInstrumentation.toJson(gson, value);
    }

    @Nullable
    public final String fromGPSPointTypeData(@Nullable GPSPointTypeData value) {
        if (value != null) {
            return value.name();
        }
        return null;
    }

    @Nullable
    public final String fromGuestIDTypeData(@Nullable GuestIDTypeData value) {
        if (value != null) {
            return value.name();
        }
        return null;
    }

    @Nullable
    public final String fromUserTypeData(@Nullable UserTypeData value) {
        if (value != null) {
            return value.name();
        }
        return null;
    }

    @Nullable
    public final CoordinatesData toCoordinatesData(@Nullable String value) {
        if (value == null) {
            return null;
        }
        Gson gson = this.gson;
        return (CoordinatesData) (gson == null ? gson.fromJson(value, CoordinatesData.class) : GsonInstrumentation.fromJson(gson, value, CoordinatesData.class));
    }

    @Nullable
    public final GPSPointTypeData toGPSPointTypeData(@Nullable String value) {
        if (value != null) {
            return GPSPointTypeData.valueOf(value);
        }
        return null;
    }

    @Nullable
    public final GuestIDTypeData toGuestIDTypeData(@Nullable String value) {
        if (value != null) {
            return GuestIDTypeData.valueOf(value);
        }
        return null;
    }

    @Nullable
    public final UserTypeData toUserTypeData(@Nullable String value) {
        if (value != null) {
            return UserTypeData.valueOf(value);
        }
        return null;
    }
}
