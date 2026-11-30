package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import android.app.Activity;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010\u0013\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiPickupScanFidelityLifecycle;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "windowController", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/PickupScanFidelityWindowController;", "activityProvider", "Lkotlin/Function0;", "Landroid/app/Activity;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/PickupScanFidelityWindowController;Lkotlin/jvm/functions/Function0;)V", "value", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "pickupSurfaceVisible", "getPickupSurfaceVisible", "()Z", "onPickupSurfaceShown", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onPickupSurfaceHidden", "onPause", "onResume", "onDestroyView", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WasabiPickupScanFidelityLifecycle {
    public static final int $stable = 8;

    @NotNull
    private final Function0<Activity> activityProvider;
    private boolean pickupSurfaceVisible;

    @NotNull
    private final PickupScanFidelityWindowController windowController;

    /* JADX WARN: Multi-variable type inference failed */
    public WasabiPickupScanFidelityLifecycle(@NotNull PickupScanFidelityWindowController pickupScanFidelityWindowController, @NotNull Function0<? extends Activity> function0) {
        Intrinsics.checkNotNullParameter(pickupScanFidelityWindowController, "windowController");
        Intrinsics.checkNotNullParameter(function0, "activityProvider");
        this.windowController = pickupScanFidelityWindowController;
        this.activityProvider = function0;
    }

    public final boolean getPickupSurfaceVisible() {
        return this.pickupSurfaceVisible;
    }

    public final void onDestroyView() {
        if (this.pickupSurfaceVisible) {
            this.windowController.restore((Activity) this.activityProvider.invoke());
            this.pickupSurfaceVisible = false;
        }
    }

    public final void onPause() {
        if (this.pickupSurfaceVisible) {
            this.windowController.restore((Activity) this.activityProvider.invoke());
        }
    }

    public final void onPickupSurfaceHidden() {
        if (this.pickupSurfaceVisible) {
            this.pickupSurfaceVisible = false;
            this.windowController.restore((Activity) this.activityProvider.invoke());
        }
    }

    public final void onPickupSurfaceShown() {
        this.pickupSurfaceVisible = true;
        this.windowController.apply((Activity) this.activityProvider.invoke());
    }

    public final void onResume() {
        if (this.pickupSurfaceVisible) {
            this.windowController.apply((Activity) this.activityProvider.invoke());
        }
    }
}
