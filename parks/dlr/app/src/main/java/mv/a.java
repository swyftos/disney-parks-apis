package mv;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lmv/a;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lmv/b;", "activityForResultLauncher", "<init>", "(Lcom/disney/wdpro/aligator/c;Lmv/b;)V", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;", "destination", "", "a", "(Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;)V", "Lcom/disney/wdpro/aligator/c;", "Lmv/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements HawkeyeScreenNavigator {
    public static final int $stable = 8;

    @NotNull
    private final b activityForResultLauncher;

    @NotNull
    private final c navigator;

    @Inject
    public a(@NotNull c cVar, @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(bVar, "activityForResultLauncher");
        this.navigator = cVar;
        this.activityForResultLauncher = bVar;
    }

    @Override // com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator
    public void a(@NotNull HawkeyeScreenNavigator.a destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (destination instanceof HawkeyeScreenNavigator.a.AssignAdmissionDestination) {
            HawkeyeScreenNavigator.a.AssignAdmissionDestination assignAdmissionDestination = (HawkeyeScreenNavigator.a.AssignAdmissionDestination) destination;
            this.activityForResultLauncher.d(new HawkeyeAssignAdmissionActivity.AssignAdmissionParams(assignAdmissionDestination.getSwid(), assignAdmissionDestination.getProductId(), assignAdmissionDestination.getFlowType(), assignAdmissionDestination.getAssignableGuests(), assignAdmissionDestination.getExternalNumber(), assignAdmissionDestination.getCurrentlyAssignedGuestAdmissionId(), false, 64, null));
        } else if (destination instanceof HawkeyeScreenNavigator.a.DLRMbpDetailsScreenDestination) {
            HawkeyeScreenNavigator.a.DLRMbpDetailsScreenDestination dLRMbpDetailsScreenDestination = (HawkeyeScreenNavigator.a.DLRMbpDetailsScreenDestination) destination;
            this.navigator.o(HawkeyeMagicBandPlusFragmentCompose.INSTANCE.a(dLRMbpDetailsScreenDestination.getSwid(), dLRMbpDetailsScreenDestination.getSelectedMbpVid(), dLRMbpDetailsScreenDestination.a(), false));
        }
    }
}
