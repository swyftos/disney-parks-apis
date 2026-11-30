package com.disney.wdpro.locationservices.location_regions.geofence;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRepository;
import com.disney.wdpro.locationservices.location_core.geofence.model.DisneyGeofence;
import com.disney.wdpro.locationservices.location_core.geofence.on_boot.DisneyGeofenceBootCompletedReceiver;
import com.disney.wdpro.locationservices.location_regions.di.DisneyLocationRegionsComponentProvider;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0096@¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/geofence/DisneyLocationRegionsGeofenceBootCompletedReceiver;", "Lcom/disney/wdpro/locationservices/location_core/geofence/on_boot/DisneyGeofenceBootCompletedReceiver;", "<init>", "()V", "geofenceRepository", "Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyLocationGeofenceRepository;", "getGeofenceRepository", "()Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyLocationGeofenceRepository;", "setGeofenceRepository", "(Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyLocationGeofenceRepository;)V", "getGeofences", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_core/geofence/model/DisneyGeofence;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onReceive", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyLocationRegionsGeofenceBootCompletedReceiver extends DisneyGeofenceBootCompletedReceiver {

    @Inject
    public DisneyLocationGeofenceRepository geofenceRepository;

    @NotNull
    public final DisneyLocationGeofenceRepository getGeofenceRepository() {
        DisneyLocationGeofenceRepository disneyLocationGeofenceRepository = this.geofenceRepository;
        if (disneyLocationGeofenceRepository != null) {
            return disneyLocationGeofenceRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("geofenceRepository");
        return null;
    }

    @Override // com.disney.wdpro.locationservices.location_core.geofence.on_boot.DisneyGeofenceBootCompletedReceiver
    @Nullable
    public Object getGeofences(@NotNull Continuation<? super List<DisneyGeofence>> continuation) {
        return getGeofenceRepository().getGeofences(continuation);
    }

    @Override // com.disney.wdpro.locationservices.location_core.geofence.on_boot.DisneyGeofenceBootCompletedReceiver, android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.locationservices.location_regions.di.DisneyLocationRegionsComponentProvider");
        ((DisneyLocationRegionsComponentProvider) applicationContext).getDisneyLocationRegionsComponent().inject(this);
        super.onReceive(context, intent);
    }

    public final void setGeofenceRepository(@NotNull DisneyLocationGeofenceRepository disneyLocationGeofenceRepository) {
        Intrinsics.checkNotNullParameter(disneyLocationGeofenceRepository, "<set-?>");
        this.geofenceRepository = disneyLocationGeofenceRepository;
    }
}
