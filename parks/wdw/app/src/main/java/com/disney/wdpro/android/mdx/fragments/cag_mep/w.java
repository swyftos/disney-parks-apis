package com.disney.wdpro.android.mdx.fragments.cag_mep;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.CastAsGuest;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.squareup.otto.Subscribe;
import com.squareup.picasso.Picasso;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public class w extends com.disney.wdpro.commons.f implements bn.a {
    public static final String CAG_STORE_TITLE = "Cast As Guest";
    public static final String SELECTED_FRIEND = "SelectedFriend";
    public static final String TICKET_NUMBER = "1";
    private a actionListener;
    private com.disney.wdpro.android.mdx.business.a affiliationSession;
    private xl.a alertHelper;
    private CastAsGuest castAsGuest;
    private ListView guestPassListView;
    private ImageView infoButton;
    private Button inviteToPlanAndShare;
    private ImageView mPrimaryAvatarImage;
    private Button myProfileButton;
    private TextView primaryEntitlementId;
    private TextView primaryName;

    @Inject
    com.disney.wdpro.android.mdx.views.f.a progressDialogManager;
    private TextView secondaryEntitlementId;
    private TextView secondaryName;
    private Friend selectedFriend;

    public interface a {
        void C0(Friend friend);

        com.disney.wdpro.android.mdx.business.a a();

        void b();

        void f();
    }

    private View.OnClickListener l0() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.o0(view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        this.actionListener.f();
    }

    private View.OnClickListener m0() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.p0(view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(View view) {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("Affiliation_ReturntoProf", new Map.Entry[0]);
        this.actionListener.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(View view) {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("Affiliation_InviteShare", new Map.Entry[0]);
        this.actionListener.C0(this.selectedFriend);
    }

    public static w q0(Friend friend) {
        w wVar = new w();
        Bundle bundle = new Bundle();
        bundle.putSerializable(SELECTED_FRIEND, friend);
        wVar.setArguments(bundle);
        return wVar;
    }

    private void s0() {
        Friend friend = this.selectedFriend;
        if (friend == null || !friend.isManaged()) {
            this.inviteToPlanAndShare.setVisibility(8);
            return;
        }
        this.inviteToPlanAndShare.setVisibility(0);
        this.inviteToPlanAndShare.setText(String.format(getString(vk.k.family_and_friends_invite_to_plan_and_share_name), this.selectedFriend.getFirstName()));
    }

    private void t0() {
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData();
        this.primaryName.setText(com.google.common.base.l.k(APCommerceConstants.BLANK_SPACE).g(userMinimumProfile.getFirstName(), userMinimumProfile.getLastName(), new Object[0]).trim());
        Avatar avatar = userMinimumProfile.getAvatar();
        Picasso.get().load(avatar != null ? avatar.getImageAvatar() : null).placeholder(vk.e.mdx_default_avatar).into(this.mPrimaryAvatarImage);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public boolean onBackPressed() {
        this.actionListener.b();
        return true;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(vk.i.fragment_mep_secondary_congratulation_pass_detail, viewGroup, false);
        this.primaryName = (TextView) viewInflate.findViewById(vk.g.primary_name);
        this.primaryEntitlementId = (TextView) viewInflate.findViewById(vk.g.primary_entitlement_id);
        this.secondaryName = (TextView) viewInflate.findViewById(vk.g.secondary_name);
        this.secondaryEntitlementId = (TextView) viewInflate.findViewById(vk.g.secondary_entitlement_id);
        this.mPrimaryAvatarImage = (ImageView) viewInflate.findViewById(vk.g.avatar_image);
        this.inviteToPlanAndShare = (Button) viewInflate.findViewById(vk.g.btn_invite_to_plan_and_share);
        Button button = (Button) viewInflate.findViewById(vk.g.profile_button);
        this.myProfileButton = button;
        button.setText(com.disney.wdpro.commons.utils.m.a(getString(vk.k.return_to_profile)));
        this.inviteToPlanAndShare.setOnClickListener(m0());
        this.myProfileButton.setOnClickListener(l0());
        this.guestPassListView = (ListView) viewInflate.findViewById(vk.g.guest_pass_list);
        ImageView imageView = (ImageView) viewInflate.findViewById(vk.g.info_button);
        this.infoButton = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$0(view);
            }
        });
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.selectedFriend = arguments.getSerializable(SELECTED_FRIEND);
        }
        s0();
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        List filteredGuestPasses = this.castAsGuest.getFilteredGuestPasses();
        if (com.disney.wdpro.commons.utils.d.a(filteredGuestPasses)) {
            return;
        }
        com.disney.wdpro.android.mdx.adapters.c cVar = new com.disney.wdpro.android.mdx.adapters.c(requireActivity(), vk.i.fragment_mep_confirmation_guest_pass_list);
        cVar.addAll(filteredGuestPasses);
        this.guestPassListView.setAdapter((ListAdapter) cVar);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        requireActivity().setTitle(com.disney.wdpro.commons.utils.m.a(getString(vk.k.title_congratulations)));
        this.alertHelper = new xl.a(getFragmentManager(), getContext(), this.progressDialogManager, ((com.disney.wdpro.commons.f) this).analyticsHelper);
        a aVarRequireActivity = requireActivity();
        this.actionListener = aVarRequireActivity;
        com.disney.wdpro.android.mdx.business.a aVarA = aVarRequireActivity.a();
        this.affiliationSession = aVarA;
        CastAsGuest castAsGuestB = aVarA.b();
        this.castAsGuest = castAsGuestB;
        if (castAsGuestB.getSecondaryFirstName() != null && this.castAsGuest.getSecondaryLastName() != null) {
            this.secondaryName.setText(com.google.common.base.l.k(APCommerceConstants.BLANK_SPACE).g(this.castAsGuest.getSecondaryFirstName(), this.castAsGuest.getSecondaryLastName(), new Object[0]).trim());
        }
        this.primaryEntitlementId.setText(com.disney.wdpro.commons.utils.m.e(getString(vk.k.mep_entitlement_id), new Object[]{this.castAsGuest.getVisualId()}));
        this.secondaryEntitlementId.setText(com.disney.wdpro.commons.utils.m.e(getString(vk.k.mep_entitlement_id), new Object[]{this.castAsGuest.getSpouseVisualId()}));
        t0();
        Map mapR = ((com.disney.wdpro.commons.f) this).analyticsHelper.r();
        mapR.put("products", this.affiliationSession.a());
        mapR.put("store", CAG_STORE_TITLE);
        mapR.put("claim.ticket.claim", TICKET_NUMBER);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d("tools/addaffiliation/congratulations", w.class.getSimpleName(), mapR);
    }

    @Subscribe
    public void r0(CastAsGuestManager.AssignCastEntitlementEvent assignCastEntitlementEvent) {
        this.alertHelper.a();
        if (assignCastEntitlementEvent.isSuccess()) {
            this.alertHelper.a();
        } else {
            this.alertHelper.g();
        }
    }
}
