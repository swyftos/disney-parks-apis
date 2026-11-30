package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.ConflictFragment;
import com.disney.wdpro.virtualqueue.core.fragments.CreatePartyFragment;
import com.disney.wdpro.virtualqueue.core.fragments.HowToVisitFragment;
import com.disney.wdpro.virtualqueue.core.fragments.HubLandingFragment;
import com.disney.wdpro.virtualqueue.core.fragments.LeaveQueueFragment;
import com.disney.wdpro.virtualqueue.core.fragments.PeekViewModalFragment;
import com.disney.wdpro.virtualqueue.core.fragments.RedeemFragment;
import com.disney.wdpro.virtualqueue.core.fragments.ReviewDetailsFragment;
import com.disney.wdpro.virtualqueue.core.fragments.SelectQueueFragment;
import com.disney.wdpro.virtualqueue.core.fragments.TripsCreatePartyFragment;
import com.disney.wdpro.virtualqueue.core.fragments.VirtualQueueConfirmationFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'J\b\u0010\u0012\u001a\u00020\u0013H'J\b\u0010\u0014\u001a\u00020\u0015H'J\b\u0010\u0016\u001a\u00020\u0017H'J\b\u0010\u0018\u001a\u00020\u0019H'¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/di/module/VirtualQueueStackActivityModule;", "", "<init>", "()V", "contributeSelectQueueFragment", "Lcom/disney/wdpro/virtualqueue/core/fragments/SelectQueueFragment;", "contributeReviewDetailsFragment", "Lcom/disney/wdpro/virtualqueue/core/fragments/ReviewDetailsFragment;", "contributeRedeemFragment", "Lcom/disney/wdpro/virtualqueue/core/fragments/RedeemFragment;", "contributeLeaveQueueFragment", "Lcom/disney/wdpro/virtualqueue/core/fragments/LeaveQueueFragment;", "contributePeekViewModalFragment", "Lcom/disney/wdpro/virtualqueue/core/fragments/PeekViewModalFragment;", "contributeConfirmationFragment", "Lcom/disney/wdpro/virtualqueue/core/fragments/VirtualQueueConfirmationFragment;", "contributeCreatePartyFragment", "Lcom/disney/wdpro/virtualqueue/core/fragments/CreatePartyFragment;", "contributeHowToVisitFragment", "Lcom/disney/wdpro/virtualqueue/core/fragments/HowToVisitFragment;", "contributeConflictFragment", "Lcom/disney/wdpro/virtualqueue/core/fragments/ConflictFragment;", "contributeHubLandingFragment", "Lcom/disney/wdpro/virtualqueue/core/fragments/HubLandingFragment;", "contributeTripsCreatePartyFragment", "Lcom/disney/wdpro/virtualqueue/core/fragments/TripsCreatePartyFragment;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class VirtualQueueStackActivityModule {
    public static final int $stable = 0;

    @NotNull
    public abstract VirtualQueueConfirmationFragment contributeConfirmationFragment();

    @NotNull
    public abstract ConflictFragment contributeConflictFragment();

    @NotNull
    public abstract CreatePartyFragment contributeCreatePartyFragment();

    @NotNull
    public abstract HowToVisitFragment contributeHowToVisitFragment();

    @NotNull
    public abstract HubLandingFragment contributeHubLandingFragment();

    @NotNull
    public abstract LeaveQueueFragment contributeLeaveQueueFragment();

    @NotNull
    public abstract PeekViewModalFragment contributePeekViewModalFragment();

    @NotNull
    public abstract RedeemFragment contributeRedeemFragment();

    @NotNull
    public abstract ReviewDetailsFragment contributeReviewDetailsFragment();

    @NotNull
    public abstract SelectQueueFragment contributeSelectQueueFragment();

    @NotNull
    public abstract TripsCreatePartyFragment contributeTripsCreatePartyFragment();
}
