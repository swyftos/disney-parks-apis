package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ReceivedInvitationCardItemBinding implements a {
    public final ItemButtonBinding btnAcceptInvitation;
    public final ItemButtonBinding btnDeclineInvitation;
    public final RelativeLayout buttons;
    public final RelativeLayout cardView;
    public final View fadeView;
    public final ReceivedInvitationItemFriendBinding includeInvitationFriendItem;
    public final VistaRadialLoader progressReceivedInvitation;
    private final RelativeLayout rootView;

    private ReceivedInvitationCardItemBinding(RelativeLayout relativeLayout, ItemButtonBinding itemButtonBinding, ItemButtonBinding itemButtonBinding2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, View view, ReceivedInvitationItemFriendBinding receivedInvitationItemFriendBinding, VistaRadialLoader vistaRadialLoader) {
        this.rootView = relativeLayout;
        this.btnAcceptInvitation = itemButtonBinding;
        this.btnDeclineInvitation = itemButtonBinding2;
        this.buttons = relativeLayout2;
        this.cardView = relativeLayout3;
        this.fadeView = view;
        this.includeInvitationFriendItem = receivedInvitationItemFriendBinding;
        this.progressReceivedInvitation = vistaRadialLoader;
    }

    public static ReceivedInvitationCardItemBinding bind(View view) {
        View viewA;
        int i = R.id.btn_accept_invitation;
        View viewA2 = b.a(view, i);
        if (viewA2 != null) {
            ItemButtonBinding itemButtonBindingBind = ItemButtonBinding.bind(viewA2);
            i = R.id.btn_decline_invitation;
            View viewA3 = b.a(view, i);
            if (viewA3 != null) {
                ItemButtonBinding itemButtonBindingBind2 = ItemButtonBinding.bind(viewA3);
                i = R.id.buttons;
                RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                if (relativeLayout != null) {
                    RelativeLayout relativeLayout2 = (RelativeLayout) view;
                    i = R.id.fade_view;
                    View viewA4 = b.a(view, i);
                    if (viewA4 != null && (viewA = b.a(view, (i = R.id.include_invitation_friend_item))) != null) {
                        ReceivedInvitationItemFriendBinding receivedInvitationItemFriendBindingBind = ReceivedInvitationItemFriendBinding.bind(viewA);
                        i = R.id.progress_received_invitation;
                        VistaRadialLoader vistaRadialLoaderA = b.a(view, i);
                        if (vistaRadialLoaderA != null) {
                            return new ReceivedInvitationCardItemBinding(relativeLayout2, itemButtonBindingBind, itemButtonBindingBind2, relativeLayout, relativeLayout2, viewA4, receivedInvitationItemFriendBindingBind, vistaRadialLoaderA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ReceivedInvitationCardItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ReceivedInvitationCardItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.received_invitation_card_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
