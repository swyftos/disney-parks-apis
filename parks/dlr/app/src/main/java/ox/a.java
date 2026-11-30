package ox;

import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.ui.hub.manage.HawkeyeManageScreenFragment;
import com.disney.wdpro.hawkeye.ui.hub.media_menu.HawkeyeMediaTypeMenuBottomSheet;
import com.disney.wdpro.hawkeye.ui.hub.party.HawkeyePartyScreenFragment;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lox/a;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Lcom/disney/wdpro/aligator/c;Landroidx/fragment/app/FragmentManager;)V", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;", "destination", "", "a", "(Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;)V", "Lcom/disney/wdpro/aligator/c;", "Landroidx/fragment/app/FragmentManager;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements HawkeyeScreenNavigator {
    public static final int $stable = 8;

    @NotNull
    private final FragmentManager fragmentManager;

    @NotNull
    private final c navigator;

    @Inject
    public a(@NotNull c cVar, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.navigator = cVar;
        this.fragmentManager = fragmentManager;
    }

    @Override // com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator
    public void a(@NotNull HawkeyeScreenNavigator.a destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (!(destination instanceof HawkeyeScreenNavigator.a.ManageScreenDestination)) {
            if (destination instanceof HawkeyeScreenNavigator.a.MediaTypeMenuDestination) {
                HawkeyeScreenNavigator.a.MediaTypeMenuDestination mediaTypeMenuDestination = (HawkeyeScreenNavigator.a.MediaTypeMenuDestination) destination;
                HawkeyeMediaTypeMenuBottomSheet.INSTANCE.a(new HawkeyeMediaTypeMenuBottomSheet.MediaTypeMenuArgs(mediaTypeMenuDestination.getSelectedGuest(), mediaTypeMenuDestination.getAnalyticsData())).show(this.fragmentManager, HawkeyeMediaTypeMenuBottomSheet.TAG);
                return;
            } else {
                if (destination instanceof HawkeyeScreenNavigator.a.PartyScreenDestination) {
                    this.navigator.o(HawkeyePartyScreenFragment.INSTANCE.a(((HawkeyeScreenNavigator.a.PartyScreenDestination) destination).a()));
                    return;
                }
                return;
            }
        }
        HawkeyeScreenNavigator.a.ManageScreenDestination manageScreenDestination = (HawkeyeScreenNavigator.a.ManageScreenDestination) destination;
        String selectedGuestId = manageScreenDestination.getSelectedGuestId();
        List<HawkeyeHubGuest> listA = manageScreenDestination.a();
        pu.b selectedProduct = manageScreenDestination.getSelectedProduct();
        String publicId = manageScreenDestination.getPublicId();
        if (publicId == null) {
            publicId = "";
        }
        HawkeyeManageScreenFragment.NavigationArgs navigationArgs = new HawkeyeManageScreenFragment.NavigationArgs(selectedGuestId, listA, selectedProduct, publicId);
        c cVar = this.navigator;
        HawkeyeManageScreenFragment.Companion aVar = HawkeyeManageScreenFragment.INSTANCE;
        HawkeyeScreenNavigator.NavigationModifier modifier = manageScreenDestination.getModifier();
        cVar.o(aVar.a(navigationArgs, modifier != null ? modifier.getNavigationNoPush() : false));
    }
}
