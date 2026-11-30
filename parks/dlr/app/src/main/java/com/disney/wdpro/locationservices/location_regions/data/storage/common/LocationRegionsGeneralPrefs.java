package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import android.content.Context;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u001f\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationRegionsGeneralPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/SharedPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/GeneralPreferences;", "appContext", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/google/gson/Gson;)V", "get", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "generalPreferences", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationRegionsGeneralPrefs extends SharedPrefs<GeneralPreferences> {

    @NotNull
    private static final String GENERAL_PREFERENCES = "GENERAL_PREFERENCES";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public LocationRegionsGeneralPrefs(@NotNull WeakReference<Context> weakReference, @NotNull Gson gson) {
        super(weakReference, gson, null, 4, null);
        Intrinsics.checkNotNullParameter(weakReference, "appContext");
        Intrinsics.checkNotNullParameter(gson, "gson");
    }

    @Nullable
    public final Object get(@NotNull Continuation<? super GeneralPreferences> continuation) {
        return load(GENERAL_PREFERENCES, null, GeneralPreferences.class, continuation);
    }

    public final void save(@NotNull GeneralPreferences generalPreferences) {
        Intrinsics.checkNotNullParameter(generalPreferences, "generalPreferences");
        save(GENERAL_PREFERENCES, generalPreferences);
    }
}
