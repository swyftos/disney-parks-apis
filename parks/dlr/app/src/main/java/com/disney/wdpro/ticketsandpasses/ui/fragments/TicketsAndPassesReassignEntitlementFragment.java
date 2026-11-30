package com.disney.wdpro.ticketsandpasses.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.n0;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AssignTicketFragment;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.service.model.TicketTransferResponse;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.squareup.otto.Subscribe;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class TicketsAndPassesReassignEntitlementFragment extends TicketsAndPassesViewBaseFragment implements AssignTicketFragment.AssignTicketFragmentConfirmListener {
    private static final String KEY_ENTITLEMENT = "Entitlement";
    AssignTicketFragment assignTicketFragment;
    private CouchbaseResourceManager couchbaseResourceManager;
    private Entitlement entitlement;
    private KLinkManager linkManager;
    private final ErrorBannerFragment.d onErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesReassignEntitlementFragment.1
        public void onErrorBannerDismiss(String str) {
        }

        public void onErrorBannerRetry(String str) {
        }
    };
    private OnReassignCompleteListener reassignCompleteListener;
    private View rootView;

    /* JADX INFO: renamed from: com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesReassignEntitlementFragment$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$TicketTransferResponse$TransferFailureReason;

        static {
            int[] iArr = new int[TicketTransferResponse.TransferFailureReason.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$TicketTransferResponse$TransferFailureReason = iArr;
            try {
                iArr[TicketTransferResponse.TransferFailureReason.GUEST_BLOCKED_FOR_TRANSFER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$TicketTransferResponse$TransferFailureReason[TicketTransferResponse.TransferFailureReason.BLOCKED_FOR_TRANSFER_DUE_TO_FP_BOOKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$TicketTransferResponse$TransferFailureReason[TicketTransferResponse.TransferFailureReason.RECIPIENT_TOO_MANY_TICKERATED_TICKETS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$TicketTransferResponse$TransferFailureReason[TicketTransferResponse.TransferFailureReason.RECIPIENT_NOT_IN_FF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$TicketTransferResponse$TransferFailureReason[TicketTransferResponse.TransferFailureReason.RECIPIENT_SAME_AS_OWNER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$TicketTransferResponse$TransferFailureReason[TicketTransferResponse.TransferFailureReason.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public interface OnReassignCompleteListener {
        void onReassignComplete();
    }

    public static TicketsAndPassesReassignEntitlementFragment newInstance(Entitlement entitlement) {
        TicketsAndPassesReassignEntitlementFragment ticketsAndPassesReassignEntitlementFragment = new TicketsAndPassesReassignEntitlementFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(KEY_ENTITLEMENT, entitlement);
        ticketsAndPassesReassignEntitlementFragment.setArguments(bundle);
        return ticketsAndPassesReassignEntitlementFragment;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewBaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onConfirmClick(UIFriend uIFriend) {
        String userSwid = getUserSwid();
        if (userSwid == null || uIFriend == null) {
            return;
        }
        showProgress(this.couchbaseResourceManager.getReassignEntitlementString("linkingProgressLabel"));
        try {
            this.linkManager.reassignEntitlement(userSwid, this.entitlement.getEntitlementId(), uIFriend.getXid(), this.entitlement.getAssignedGuestXid());
            Map mapR = ((f) this).analyticsHelper.r();
            mapR.put("link.category", "TktsandPass");
            ((f) this).analyticsHelper.b("Confirm", mapR);
        } catch (ClassCastException unused) {
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewBaseFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            this.reassignCompleteListener = getActivity();
            this.linkManager = getActivity().provideLinkManager();
            this.couchbaseResourceManager = getActivity().provideCouchbaseResourceManager();
        } catch (ClassCastException unused) {
            throw new ClassCastException(getActivity().toString() + " must implement AssignTicketFragmentAddGuestListener");
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.entitlement = getArguments().getParcelable(KEY_ENTITLEMENT);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_tickets_and_passes_reassign_entitlement, viewGroup, false);
        this.rootView = viewInflate;
        if (this.couchbaseResourceManager != null) {
            ((TextView) viewInflate.findViewById(R.id.txt_reassign_ticket_copy)).setText(this.couchbaseResourceManager.getReassignEntitlementString("reassignDescription"));
        }
        this.assignTicketFragment = AssignTicketFragment.newInstance();
        n0 n0VarR = getChildFragmentManager().r();
        n0VarR.b(R.id.assign_ticket_fragment, this.assignTicketFragment);
        n0VarR.i("AssignTicketFragment");
        n0VarR.k();
        return this.rootView;
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
        this.reassignCompleteListener = null;
    }

    public void onFriendsLoaded(int i) {
        Map mapR = ((f) this).analyticsHelper.r();
        mapR.put("fnf.total", String.valueOf(i));
        ((f) this).analyticsHelper.d("tools/tktsandpasses/reassigntkt", TicketsAndPassesReassignEntitlementFragment.class.getSimpleName(), mapR);
    }

    @Subscribe
    public void onTicketTransferEvent(KLinkManager.TicketTransferEvent ticketTransferEvent) {
        hideProgress();
        if (ticketTransferEvent.isSuccess()) {
            this.reassignCompleteListener.onReassignComplete();
            return;
        }
        this.assignTicketFragment.updateConfirmLoader(false);
        int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$TicketTransferResponse$TransferFailureReason[(ticketTransferEvent.getTransferFailureReason() != null ? ticketTransferEvent.getTransferFailureReason() : TicketTransferResponse.TransferFailureReason.OTHER).ordinal()];
        if (i == 1) {
            showErrorBanner(this.couchbaseResourceManager.getReassignEntitlementString("guestBlockedForTransfer"), this.onErrorBannerListener, null);
            return;
        }
        if (i == 2) {
            showErrorBanner(this.couchbaseResourceManager.getReassignEntitlementString("blockedForTransferDueToFpBooking"), this.onErrorBannerListener, null);
            return;
        }
        if (i == 3) {
            showErrorBanner(this.couchbaseResourceManager.getReassignEntitlementString("recipientTooManyTickeratedTickets"), this.onErrorBannerListener, null);
        } else if (i == 4 || i == 5) {
            showErrorBanner(this.couchbaseResourceManager.getReassignEntitlementString("recipientSameAsOwner"), this.onErrorBannerListener, null);
        } else {
            showErrorBanner(this.couchbaseResourceManager.getReassignEntitlementString("otherError"), this.onErrorBannerListener, null);
        }
    }
}
