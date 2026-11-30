package com.disney.wdpro.locationservices.location_core.sync;

import android.location.Location;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationUpdateDelegate;", "Lcom/disney/wdpro/locationservices/location_core/sync/LocationRequestCommander;", "<init>", "()V", "locationRequestCommander", "setDelegate", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "handleLocation", "location", "Landroid/location/Location;", "source", "Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;", "(Landroid/location/Location;Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyLocationUpdateDelegate implements LocationRequestCommander {

    @NotNull
    public static final DisneyLocationUpdateDelegate INSTANCE = new DisneyLocationUpdateDelegate();

    @Nullable
    private static LocationRequestCommander locationRequestCommander;

    private DisneyLocationUpdateDelegate() {
    }

    @Override // com.disney.wdpro.locationservices.location_core.sync.LocationRequestCommander
    @Nullable
    public Object handleLocation(@Nullable Location location, @NotNull DisneyLocationSource disneyLocationSource, @NotNull Continuation<? super Unit> continuation) {
        Object objHandleLocation;
        LocationRequestCommander locationRequestCommander2 = locationRequestCommander;
        return (locationRequestCommander2 == null || (objHandleLocation = locationRequestCommander2.handleLocation(location, disneyLocationSource, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objHandleLocation;
    }

    public final void setDelegate(@NotNull LocationRequestCommander locationRequestCommander2) {
        Intrinsics.checkNotNullParameter(locationRequestCommander2, "locationRequestCommander");
        locationRequestCommander = locationRequestCommander2;
    }
}
