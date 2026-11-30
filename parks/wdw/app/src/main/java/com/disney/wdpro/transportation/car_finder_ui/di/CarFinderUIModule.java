package com.disney.wdpro.transportation.car_finder_ui.di;

import com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderActivity;
import com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderHubFragment;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.manual.ManualFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/di/CarFinderUIModule;", "", "<init>", "()V", "contributeCarFinderActivity", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderActivity;", "contributeCarFinderHubFragment", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderHubFragment;", "contributeManualFragment", "Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public abstract class CarFinderUIModule {
    @NotNull
    public abstract CarFinderActivity contributeCarFinderActivity();

    @NotNull
    public abstract CarFinderHubFragment contributeCarFinderHubFragment();

    @NotNull
    public abstract ManualFragment contributeManualFragment();
}
