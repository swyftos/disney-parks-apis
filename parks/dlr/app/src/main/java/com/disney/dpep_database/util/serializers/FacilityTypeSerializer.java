package com.disney.dpep_database.util.serializers;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.facility.model.Facility;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J&\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/dpep_database/util/serializers/FacilityTypeSerializer;", "Lcom/google/gson/JsonSerializer;", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "<init>", "()V", "serialize", "Lcom/google/gson/JsonElement;", PassesResourceConstants.UpgradesLandingConstants.HERO_IMAGE_URL_SRC, "typeOfSrc", "Ljava/lang/reflect/Type;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/google/gson/JsonSerializationContext;", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FacilityTypeSerializer implements JsonSerializer<Facility.FacilityDataType> {
    @NotNull
    public JsonElement serialize(@Nullable Facility.FacilityDataType src, @Nullable Type typeOfSrc, @Nullable JsonSerializationContext context) {
        return new JsonPrimitive(src != null ? src.getType() : null);
    }
}
