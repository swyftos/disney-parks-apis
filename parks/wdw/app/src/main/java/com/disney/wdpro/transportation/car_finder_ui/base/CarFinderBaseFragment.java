package com.disney.wdpro.transportation.car_finder_ui.base;

import android.content.Context;
import com.disney.wdpro.commons.viewmodels.b;
import com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel;
import com.disney.wdpro.transportation.car_finder_ui.di.CarFinderComponent;
import com.disney.wdpro.transportation.car_finder_ui.di.CarFinderComponentProvider;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.navigation.CarFinderNavigationListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/base/CarFinderBaseFragment;", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "injectThis", "Lcom/disney/wdpro/transportation/car_finder_ui/di/CarFinderComponent;", "carFinderComponent", "Lcom/disney/wdpro/transportation/car_finder_ui/di/CarFinderComponent;", "getCarFinderComponent", "()Lcom/disney/wdpro/transportation/car_finder_ui/di/CarFinderComponent;", "setCarFinderComponent", "(Lcom/disney/wdpro/transportation/car_finder_ui/di/CarFinderComponent;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/navigation/CarFinderNavigationListener;", "carFinderNavigationListener", "Lcom/disney/wdpro/transportation/car_finder_ui/navigation/CarFinderNavigationListener;", "getCarFinderNavigationListener", "()Lcom/disney/wdpro/transportation/car_finder_ui/navigation/CarFinderNavigationListener;", "setCarFinderNavigationListener", "(Lcom/disney/wdpro/transportation/car_finder_ui/navigation/CarFinderNavigationListener;)V", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public abstract class CarFinderBaseFragment extends b<CarFinderViewModel> {
    public CarFinderComponent carFinderComponent;

    @Nullable
    private CarFinderNavigationListener carFinderNavigationListener;

    @NotNull
    public final CarFinderComponent getCarFinderComponent() {
        CarFinderComponent carFinderComponent = this.carFinderComponent;
        if (carFinderComponent != null) {
            return carFinderComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("carFinderComponent");
        return null;
    }

    @Nullable
    protected final CarFinderNavigationListener getCarFinderNavigationListener() {
        return this.carFinderNavigationListener;
    }

    public void injectThis() {
        Object applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.transportation.car_finder_ui.di.CarFinderComponentProvider");
        setCarFinderComponent(((CarFinderComponentProvider) applicationContext).getCarFinderComponent());
        getCarFinderComponent().inject(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.carFinderNavigationListener = (CarFinderNavigationListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context + " must implement CarFinderNavigationListener");
        }
    }

    public final void setCarFinderComponent(@NotNull CarFinderComponent carFinderComponent) {
        Intrinsics.checkNotNullParameter(carFinderComponent, "<set-?>");
        this.carFinderComponent = carFinderComponent;
    }

    protected final void setCarFinderNavigationListener(@Nullable CarFinderNavigationListener carFinderNavigationListener) {
        this.carFinderNavigationListener = carFinderNavigationListener;
    }
}
