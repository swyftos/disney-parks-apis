package com.disney.wdpro.transportation.car_finder_ui.data;

import com.disney.wdpro.locationservices.location_regions.domain.common.Result;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.DisneyLocationRegionsMonitorError;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H¦@¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH¦@¢\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&J\b\u0010\r\u001a\u00020\u000eH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/LocationRepository;", "", "getCountryCode", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;", "", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/DisneyLocationRegionsMonitorError;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocation", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Result;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel;", "startLocationTracking", "", "stopLocationTracking", "isLocationTracking", "", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public interface LocationRepository {
    @Nullable
    Object getCountryCode(@NotNull Continuation<? super Result<String, ? extends DisneyLocationRegionsMonitorError>> continuation);

    @Nullable
    Object getLocation(@NotNull Continuation<? super com.disney.wdpro.transportation.car_finder_ui.util.Result<? extends LocationModel>> continuation);

    boolean isLocationTracking();

    void startLocationTracking();

    void stopLocationTracking();
}
