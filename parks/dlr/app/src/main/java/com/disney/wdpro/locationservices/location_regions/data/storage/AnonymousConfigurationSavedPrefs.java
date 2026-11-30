package com.disney.wdpro.locationservices.location_regions.data.storage;

import android.content.Context;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsAnonymousConfiguration;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.SharedPrefs;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002J\b\u0010\f\u001a\u0004\u0018\u00010\u0002¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/AnonymousConfigurationSavedPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/SharedPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsAnonymousConfiguration;", "context", "Landroid/content/Context;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Landroid/content/Context;Lcom/google/gson/Gson;)V", "save", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "anonymousConfig", "get", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnonymousConfigurationSavedPrefs extends SharedPrefs<LocationRegionsAnonymousConfiguration> {

    @NotNull
    private static final String ANONYMOUS_APP_ID_KEY = "ANONYMOUS_APP_ID";

    @NotNull
    private static final String ANONYMOUS_TRACKING_KEY = "ANONYMOUS_TRACKING";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public AnonymousConfigurationSavedPrefs(@NotNull Context context, @NotNull Gson gson) {
        super(new WeakReference(context), gson, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gson, "gson");
    }

    @Nullable
    public final LocationRegionsAnonymousConfiguration get() {
        boolean z = getPrefsReader().getBoolean(ANONYMOUS_TRACKING_KEY, false);
        String string = getPrefsReader().getString(ANONYMOUS_APP_ID_KEY, null);
        if (string == null || string.length() <= 0) {
            return z ? LocationRegionsAnonymousConfiguration.AnonymousTrackingOnly.INSTANCE : LocationRegionsAnonymousConfiguration.Disabled.INSTANCE;
        }
        return new LocationRegionsAnonymousConfiguration.AnonymousUploadingEnabled(string);
    }

    public final void save(@NotNull LocationRegionsAnonymousConfiguration anonymousConfig) {
        Intrinsics.checkNotNullParameter(anonymousConfig, "anonymousConfig");
        getPrefsEditor().putBoolean(ANONYMOUS_TRACKING_KEY, anonymousConfig.getUseAnonymousTracking()).apply();
        getPrefsEditor().putString(ANONYMOUS_APP_ID_KEY, anonymousConfig.getAnonymousAppId()).apply();
    }
}
