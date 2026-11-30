package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import android.content.Context;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.geofence.model.CurrentPlace;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u001f\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0002\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/CurrentPlacePrefs;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/SharedPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/CurrentPlaceInfo;", "appContext", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/google/gson/Gson;)V", "save", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "currentPlace", "Lcom/disney/wdpro/locationservices/location_core/geofence/model/CurrentPlace;", "get", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class CurrentPlacePrefs extends SharedPrefs<CurrentPlaceInfo> {

    @NotNull
    private static final String CURRENT_PLACE_CODE_KEY = "CURRENT_PLACE_CODE";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CurrentPlacePrefs(@NotNull WeakReference<Context> weakReference, @NotNull Gson gson) {
        super(weakReference, gson, null, 4, null);
        Intrinsics.checkNotNullParameter(weakReference, "appContext");
        Intrinsics.checkNotNullParameter(gson, "gson");
    }

    @Nullable
    public final Object get(@NotNull Continuation<? super CurrentPlaceInfo> continuation) {
        return load(CURRENT_PLACE_CODE_KEY, null, CurrentPlaceInfo.class, continuation);
    }

    public final void save(@NotNull CurrentPlace currentPlace) {
        Intrinsics.checkNotNullParameter(currentPlace, "currentPlace");
        String json = GsonInstrumentation.toJson(new Gson(), currentPlace);
        Intrinsics.checkNotNull(json);
        save(CURRENT_PLACE_CODE_KEY, new CurrentPlaceInfo(json, System.currentTimeMillis()));
    }
}
