package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.CallToActionView;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import com.disney.wdpro.family_and_friends_ui.ui.view.SuccessLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentPendingInvitationDetailBinding implements a {
    public final ButtonAddFriendByQrGuestDetailBinding addFriendByQrSection;
    public final GlueTextView btnDetailRemove;
    public final GlueTextView btnResendInvite;
    public final CallToActionView confirmationView;
    public final RelativeLayout containerCtaActions;
    public final LinearLayout containerPendingInviteActions;
    private final ScrollView rootView;
    public final SuccessLoader successLoader;
    public final GlueTextView tvNotCancelableDisclaimer;
    public final GlueTextView tvPendingInvitationDate;

    private FragmentPendingInvitationDetailBinding(ScrollView scrollView, ButtonAddFriendByQrGuestDetailBinding buttonAddFriendByQrGuestDetailBinding, GlueTextView glueTextView, GlueTextView glueTextView2, CallToActionView callToActionView, RelativeLayout relativeLayout, LinearLayout linearLayout, SuccessLoader successLoader, GlueTextView glueTextView3, GlueTextView glueTextView4) {
        this.rootView = scrollView;
        this.addFriendByQrSection = buttonAddFriendByQrGuestDetailBinding;
        this.btnDetailRemove = glueTextView;
        this.btnResendInvite = glueTextView2;
        this.confirmationView = callToActionView;
        this.containerCtaActions = relativeLayout;
        this.containerPendingInviteActions = linearLayout;
        this.successLoader = successLoader;
        this.tvNotCancelableDisclaimer = glueTextView3;
        this.tvPendingInvitationDate = glueTextView4;
    }

    public static FragmentPendingInvitationDetailBinding bind(View view) {
        int i = R.id.add_friend_by_qr_section;
        View viewA = b.a(view, i);
        if (viewA != null) {
            ButtonAddFriendByQrGuestDetailBinding buttonAddFriendByQrGuestDetailBindingBind = ButtonAddFriendByQrGuestDetailBinding.bind(viewA);
            i = R.id.btn_detail_remove;
            GlueTextView glueTextView = (GlueTextView) b.a(view, i);
            if (glueTextView != null) {
                i = R.id.btn_resend_invite;
                GlueTextView glueTextView2 = (GlueTextView) b.a(view, i);
                if (glueTextView2 != null) {
                    i = R.id.confirmation_view;
                    CallToActionView callToActionView = (CallToActionView) b.a(view, i);
                    if (callToActionView != null) {
                        i = R.id.container_cta_actions;
                        RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                        if (relativeLayout != null) {
                            i = R.id.container_pending_invite_actions;
                            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                            if (linearLayout != null) {
                                i = R.id.success_loader;
                                SuccessLoader successLoader = (SuccessLoader) b.a(view, i);
                                if (successLoader != null) {
                                    i = R.id.tv_not_cancelable_disclaimer;
                                    GlueTextView glueTextView3 = (GlueTextView) b.a(view, i);
                                    if (glueTextView3 != null) {
                                        i = R.id.tv_pending_invitation_date;
                                        GlueTextView glueTextView4 = (GlueTextView) b.a(view, i);
                                        if (glueTextView4 != null) {
                                            return new FragmentPendingInvitationDetailBinding((ScrollView) view, buttonAddFriendByQrGuestDetailBindingBind, glueTextView, glueTextView2, callToActionView, relativeLayout, linearLayout, successLoader, glueTextView3, glueTextView4);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentPendingInvitationDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPendingInvitationDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_pending_invitation_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
