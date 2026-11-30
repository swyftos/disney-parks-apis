package com.disney.wdpro.transportation.car_finder_ui.di;

import com.disney.wdpro.transportation.car_finder_ui.base.CarFinderBaseFragment;
import com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderActivity;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.manual.ManualFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/di/CarFinderComponent;", "", "inject", "", "carFinderBaseActivity", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderActivity;", "carFinderBaseFragment", "Lcom/disney/wdpro/transportation/car_finder_ui/base/CarFinderBaseFragment;", "manualFragment", "Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public interface CarFinderComponent {
    void inject(@NotNull CarFinderBaseFragment carFinderBaseFragment);

    void inject(@NotNull CarFinderActivity carFinderBaseActivity);

    void inject(@NotNull ManualFragment manualFragment);
}
