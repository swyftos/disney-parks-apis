package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.CallToActionView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentOwnedGuestBinding implements a {
    public final ButtonAddFriendByQrGuestDetailBinding addFriendByQrSection;
    public final CallToActionView confirmationView;
    public final ItemRowGuestDetailBinding detailRowItem;
    public final FrameLayout detailRowItemContainer;
    public final View hoverViewBottom;
    public final View hoverViewTop;
    public final VistaRadialLoader loader;
    public final FrameLayout ownedGuestRemoveButtonContainer;
    private final ScrollView rootView;
    public final ButtonInviteToConnectBinding sendInvitationSection;
    public final ButtonsLinkingAndEmailGuestDetailBinding sharePlanningSection;
    public final SectionTxpInviteToSignInBinding txpInviteSection;

    private FragmentOwnedGuestBinding(ScrollView scrollView, ButtonAddFriendByQrGuestDetailBinding buttonAddFriendByQrGuestDetailBinding, CallToActionView callToActionView, ItemRowGuestDetailBinding itemRowGuestDetailBinding, FrameLayout frameLayout, View view, View view2, VistaRadialLoader vistaRadialLoader, FrameLayout frameLayout2, ButtonInviteToConnectBinding buttonInviteToConnectBinding, ButtonsLinkingAndEmailGuestDetailBinding buttonsLinkingAndEmailGuestDetailBinding, SectionTxpInviteToSignInBinding sectionTxpInviteToSignInBinding) {
        this.rootView = scrollView;
        this.addFriendByQrSection = buttonAddFriendByQrGuestDetailBinding;
        this.confirmationView = callToActionView;
        this.detailRowItem = itemRowGuestDetailBinding;
        this.detailRowItemContainer = frameLayout;
        this.hoverViewBottom = view;
        this.hoverViewTop = view2;
        this.loader = vistaRadialLoader;
        this.ownedGuestRemoveButtonContainer = frameLayout2;
        this.sendInvitationSection = buttonInviteToConnectBinding;
        this.sharePlanningSection = buttonsLinkingAndEmailGuestDetailBinding;
        this.txpInviteSection = sectionTxpInviteToSignInBinding;
    }

    public static FragmentOwnedGuestBinding bind(View view) {
        View viewA;
        View viewA2;
        View viewA3;
        VistaRadialLoader vistaRadialLoaderA;
        View viewA4;
        int i = R.id.add_friend_by_qr_section;
        View viewA5 = b.a(view, i);
        if (viewA5 != null) {
            ButtonAddFriendByQrGuestDetailBinding buttonAddFriendByQrGuestDetailBindingBind = ButtonAddFriendByQrGuestDetailBinding.bind(viewA5);
            i = R.id.confirmation_view;
            CallToActionView callToActionView = (CallToActionView) b.a(view, i);
            if (callToActionView != null && (viewA = b.a(view, (i = R.id.detail_row_item))) != null) {
                ItemRowGuestDetailBinding itemRowGuestDetailBindingBind = ItemRowGuestDetailBinding.bind(viewA);
                i = R.id.detail_row_item_container;
                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                if (frameLayout != null && (viewA2 = b.a(view, (i = R.id.hover_view_bottom))) != null && (viewA3 = b.a(view, (i = R.id.hover_view_top))) != null && (vistaRadialLoaderA = b.a(view, (i = R.id.loader))) != null) {
                    i = R.id.owned_guest_remove_button_container;
                    FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                    if (frameLayout2 != null && (viewA4 = b.a(view, (i = R.id.send_invitation_section))) != null) {
                        ButtonInviteToConnectBinding buttonInviteToConnectBindingBind = ButtonInviteToConnectBinding.bind(viewA4);
                        i = R.id.share_planning_section;
                        View viewA6 = b.a(view, i);
                        if (viewA6 != null) {
                            ButtonsLinkingAndEmailGuestDetailBinding buttonsLinkingAndEmailGuestDetailBindingBind = ButtonsLinkingAndEmailGuestDetailBinding.bind(viewA6);
                            i = R.id.txp_invite_section;
                            View viewA7 = b.a(view, i);
                            if (viewA7 != null) {
                                return new FragmentOwnedGuestBinding((ScrollView) view, buttonAddFriendByQrGuestDetailBindingBind, callToActionView, itemRowGuestDetailBindingBind, frameLayout, viewA2, viewA3, vistaRadialLoaderA, frameLayout2, buttonInviteToConnectBindingBind, buttonsLinkingAndEmailGuestDetailBindingBind, SectionTxpInviteToSignInBinding.bind(viewA7));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentOwnedGuestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOwnedGuestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_owned_guest, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
