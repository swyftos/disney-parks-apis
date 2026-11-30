package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import android.app.Activity;
import android.view.Window;
import android.view.WindowManager;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0007R$\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u00020\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/DefaultPickupScanFidelityWindowController;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/PickupScanFidelityWindowController;", "<init>", "()V", "savedScreenBrightness", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getSavedScreenBrightness$opp_dine_ui_release$annotations", "getSavedScreenBrightness$opp_dine_ui_release", "()F", "setSavedScreenBrightness$opp_dine_ui_release", "(F)V", "secureFlagApplied", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getSecureFlagApplied$opp_dine_ui_release$annotations", "getSecureFlagApplied$opp_dine_ui_release", "()Z", "setSecureFlagApplied$opp_dine_ui_release", "(Z)V", "apply", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "activity", "Landroid/app/Activity;", "restore", "reset", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DefaultPickupScanFidelityWindowController implements PickupScanFidelityWindowController {
    private float savedScreenBrightness = -1.0f;
    private boolean secureFlagApplied;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final DefaultPickupScanFidelityWindowController instance = new DefaultPickupScanFidelityWindowController();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/DefaultPickupScanFidelityWindowController$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "instance", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/DefaultPickupScanFidelityWindowController;", "getInstance", "()Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/DefaultPickupScanFidelityWindowController;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DefaultPickupScanFidelityWindowController getInstance() {
            return DefaultPickupScanFidelityWindowController.instance;
        }

        private Companion() {
        }
    }

    public static /* synthetic */ void getSavedScreenBrightness$opp_dine_ui_release$annotations() {
    }

    public static /* synthetic */ void getSecureFlagApplied$opp_dine_ui_release$annotations() {
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.PickupScanFidelityWindowController
    public void apply(@NotNull Activity activity) {
        Window window;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.secureFlagApplied || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        this.savedScreenBrightness = attributes.screenBrightness;
        attributes.screenBrightness = 1.0f;
        window.setAttributes(attributes);
        window.addFlags(8192);
        this.secureFlagApplied = true;
    }

    /* JADX INFO: renamed from: getSavedScreenBrightness$opp_dine_ui_release, reason: from getter */
    public final float getSavedScreenBrightness() {
        return this.savedScreenBrightness;
    }

    /* JADX INFO: renamed from: getSecureFlagApplied$opp_dine_ui_release, reason: from getter */
    public final boolean getSecureFlagApplied() {
        return this.secureFlagApplied;
    }

    public final void reset() {
        this.savedScreenBrightness = -1.0f;
        this.secureFlagApplied = false;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.PickupScanFidelityWindowController
    public void restore(@NotNull Activity activity) {
        Window window;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!this.secureFlagApplied || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.screenBrightness = this.savedScreenBrightness;
        window.setAttributes(attributes);
        this.savedScreenBrightness = -1.0f;
        window.clearFlags(8192);
        this.secureFlagApplied = false;
    }

    public final void setSavedScreenBrightness$opp_dine_ui_release(float f) {
        this.savedScreenBrightness = f;
    }

    public final void setSecureFlagApplied$opp_dine_ui_release(boolean z) {
        this.secureFlagApplied = z;
    }
}
