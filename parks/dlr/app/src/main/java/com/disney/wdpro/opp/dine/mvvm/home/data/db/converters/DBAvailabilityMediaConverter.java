package com.disney.wdpro.opp.dine.mvvm.home.data.db.converters;

import com.disney.wdpro.fnb.commons.shared.a;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBAvailabilityMedia;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/converters/DBAvailabilityMediaConverter;", "Lcom/disney/wdpro/fnb/commons/shared/a;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityMedia;", "media", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fromDBAvailabilityMediaToString", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityMedia;)Ljava/lang/String;", "joinedMedia", "toDBAvailabilityMediaFromString", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityMedia;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class DBAvailabilityMediaConverter extends a {
    public static final int $stable = a.$stable;

    @NotNull
    public final String fromDBAvailabilityMediaToString(@Nullable DBAvailabilityMedia media) {
        Gson gson = getGson();
        String json = gson == null ? gson.toJson(media) : GsonInstrumentation.toJson(gson, media);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @Nullable
    public final DBAvailabilityMedia toDBAvailabilityMediaFromString(@NotNull String joinedMedia) {
        Intrinsics.checkNotNullParameter(joinedMedia, "joinedMedia");
        Gson gson = getGson();
        return (DBAvailabilityMedia) (gson == null ? gson.fromJson(joinedMedia, DBAvailabilityMedia.class) : GsonInstrumentation.fromJson(gson, joinedMedia, DBAvailabilityMedia.class));
    }
}
