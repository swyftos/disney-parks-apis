package com.disney.wdpro.virtualqueue.core.router;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "", "getCreatePartyFragment", "Landroidx/fragment/app/Fragment;", "data", "Landroid/os/Bundle;", "isAnonymous", "", VirtualQueueConstants.SUPPRESS_HOW_TO_ENTER, VirtualQueueConstants.SELECT_GUEST_IN_PARTY, "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CreatePartyFragmentRouter {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Fragment getCreatePartyFragment$default(CreatePartyFragmentRouter createPartyFragmentRouter, Bundle bundle, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCreatePartyFragment");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            z3 = true;
        }
        return createPartyFragmentRouter.getCreatePartyFragment(bundle, z, z2, z3);
    }

    @NotNull
    Fragment getCreatePartyFragment(@Nullable Bundle data, boolean isAnonymous, boolean suppressHowToEnter, boolean selectGuestInParty);
}
