package com.disney.wdpro.virtualqueue.core.interfaces;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.virtualqueue.core.fragments.DetailFragment;
import com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment;
import com.disney.wdpro.virtualqueue.core.fragments.SelectQueueFragment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActionsImpl;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;", "<init>", "()V", "triggerPeekView", "", "fragment", "Landroidx/fragment/app/Fragment;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PeekViewActionsImpl implements PeekViewActions {
    public static final int $stable = 0;

    @Inject
    public PeekViewActionsImpl() {
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActions
    public void triggerPeekView(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment instanceof MyQueuesFragment) {
            ((MyQueuesFragment) fragment).triggerPeekView();
            return;
        }
        if (fragment instanceof SelectQueueFragment) {
            ((SelectQueueFragment) fragment).triggerPeekView();
            return;
        }
        if (fragment instanceof DetailFragment) {
            ((DetailFragment) fragment).triggerPeekView();
            return;
        }
        throw new IllegalStateException("The fragment " + fragment.getClass().getName() + " is missing trigger method to handle peek view click callback, add trigger method in fragment and call it in PeekViewActionsImpl");
    }
}
