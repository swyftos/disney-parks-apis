package com.disney.wdpro.transportation.car_finder_ui.navigation;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import gp.x;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0004¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/navigation/CarFinderNavigationListener;", "", "", "navigateToCarFinderHubFragment", "()V", "Lgp/x;", "finderItem", "navigateToGuestServicesPage", "(Lgp/x;)V", "stepBack", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public interface CarFinderNavigationListener {
    void navigateToCarFinderHubFragment();

    void navigateToGuestServicesPage(@Nullable x finderItem);

    void stepBack();
}
