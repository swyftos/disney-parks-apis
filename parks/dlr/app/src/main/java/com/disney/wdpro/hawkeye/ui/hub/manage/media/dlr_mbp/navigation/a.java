package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.navigation;

import android.app.Activity;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalFragment;
import com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.HawkeyePhotoPassPopupModalActivity;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.HawkeyeSettingsModalActivity;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import cw.ActiveFeaturesParams;
import hw.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/a;", "Lhw/b;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lhw/a;", "activityForResultLauncher", "<init>", "(Lcom/disney/wdpro/aligator/c;Lhw/a;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination;", "destination", "", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/navigation/HawkeyeMbpNavigationDestination;)V", "Lcom/disney/wdpro/aligator/c;", "Lhw/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements b {
    public static final int $stable = 8;

    @NotNull
    private final hw.a activityForResultLauncher;

    @NotNull
    private final c navigator;

    public a(@NotNull c cVar, @NotNull hw.a aVar) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(aVar, "activityForResultLauncher");
        this.navigator = cVar;
        this.activityForResultLauncher = aVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // hw.b
    public void a(@NotNull HawkeyeMbpNavigationDestination destination) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (destination instanceof HawkeyeMbpNavigationDestination.SettingsScreen) {
            HawkeyeSettingsModalActivity.Companion companion = HawkeyeSettingsModalActivity.INSTANCE;
            Activity activityH = this.navigator.h();
            Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
            this.navigator.o(new IntentNavigationEntry.b(companion.a(activityH, ((HawkeyeMbpNavigationDestination.SettingsScreen) destination).getSettingsData())).w(d.STACK).o().q().m());
            return;
        }
        if (destination instanceof HawkeyeMbpNavigationDestination.UpdateScreen) {
            this.activityForResultLauncher.c(((HawkeyeMbpNavigationDestination.UpdateScreen) destination).getUpdateScreenConfig());
            return;
        }
        if (destination instanceof HawkeyeMbpNavigationDestination.PairScreen) {
            this.activityForResultLauncher.e(((HawkeyeMbpNavigationDestination.PairScreen) destination).getParams());
            return;
        }
        if (destination instanceof HawkeyeMbpNavigationDestination.DLRChangeThemeScreen) {
            HawkeyeMbpNavigationDestination.DLRChangeThemeScreen dLRChangeThemeScreen = (HawkeyeMbpNavigationDestination.DLRChangeThemeScreen) destination;
            this.activityForResultLauncher.M(new HawkeyeChangeThemeModalFragment.DLRChangeThemeModalFragmentParams(dLRChangeThemeScreen.getVid(), dLRChangeThemeScreen.getMbpDetailsInfo(), dLRChangeThemeScreen.getAnalyticsData()));
            return;
        }
        if (destination instanceof HawkeyeMbpNavigationDestination.DLRAssignAdmissionScreen) {
            HawkeyeMbpNavigationDestination.DLRAssignAdmissionScreen dLRAssignAdmissionScreen = (HawkeyeMbpNavigationDestination.DLRAssignAdmissionScreen) destination;
            this.activityForResultLauncher.d(new HawkeyeAssignAdmissionActivity.AssignAdmissionParams(dLRAssignAdmissionScreen.getSwid(), null, dLRAssignAdmissionScreen.getFlowType(), null, dLRAssignAdmissionScreen.getExternalNumber(), dLRAssignAdmissionScreen.getCurrentlyAssignedGuestAdmissionId(), false, 74, null));
        } else if (destination instanceof HawkeyeMbpNavigationDestination.DLRPhotoPassPopupScreen) {
            this.activityForResultLauncher.o(new HawkeyePhotoPassPopupModalActivity.PhotoPassPopUpParams(((HawkeyeMbpNavigationDestination.DLRPhotoPassPopupScreen) destination).getExternalNumber()));
        } else {
            if (!(destination instanceof HawkeyeMbpNavigationDestination.ActiveFeaturesScreen)) {
                throw new NoWhenBranchMatchedException();
            }
            HawkeyeMbpNavigationDestination.ActiveFeaturesScreen activeFeaturesScreen = (HawkeyeMbpNavigationDestination.ActiveFeaturesScreen) destination;
            this.activityForResultLauncher.a(new ActiveFeaturesParams(activeFeaturesScreen.getFeature(), activeFeaturesScreen.getVariant()));
        }
    }
}
