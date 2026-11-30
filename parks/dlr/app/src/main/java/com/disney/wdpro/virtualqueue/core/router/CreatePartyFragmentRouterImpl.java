package com.disney.wdpro.virtualqueue.core.router;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.fragments.CreatePartyFragment;
import com.disney.wdpro.virtualqueue.core.fragments.TripsCreatePartyFragment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouterImpl;", "Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "tripsFeatureFlag", "Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;", "<init>", "(Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;)V", "getCreatePartyFragment", "Landroidx/fragment/app/Fragment;", "data", "Landroid/os/Bundle;", "isAnonymous", "", VirtualQueueConstants.SUPPRESS_HOW_TO_ENTER, VirtualQueueConstants.SELECT_GUEST_IN_PARTY, "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CreatePartyFragmentRouterImpl implements CreatePartyFragmentRouter {

    @NotNull
    private static final String TAG = "CreatePartyRouter";

    @NotNull
    private final VQTripsFeatureFlag tripsFeatureFlag;
    public static final int $stable = 8;

    @Inject
    public CreatePartyFragmentRouterImpl(@NotNull VQTripsFeatureFlag vQTripsFeatureFlag) {
        Intrinsics.checkNotNullParameter(vQTripsFeatureFlag, "tripsFeatureFlag");
        this.tripsFeatureFlag = vQTripsFeatureFlag;
    }

    @Override // com.disney.wdpro.virtualqueue.core.router.CreatePartyFragmentRouter
    @NotNull
    public Fragment getCreatePartyFragment(@Nullable Bundle data, boolean isAnonymous, boolean suppressHowToEnter, boolean selectGuestInParty) {
        return this.tripsFeatureFlag.isTripsCreatePartyEnabled() ? TripsCreatePartyFragment.INSTANCE.newInstance(data, isAnonymous, suppressHowToEnter, selectGuestInParty) : CreatePartyFragment.INSTANCE.newInstance(data, isAnonymous, suppressHowToEnter, selectGuestInParty);
    }
}
