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
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.CastAsGuest;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.service.model.cag.AssignCastEntitlement;
import com.squareup.otto.Subscribe;
import com.squareup.picasso.Picasso;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public class f extends com.disney.wdpro.commons.f implements bn.a {
    private a actionListener;
    private com.disney.wdpro.android.mdx.business.a affiliationSession;
    private xl.a alertHelper;
    private CastAsGuest castAsGuest;

    @Inject
    CastAsGuestManager castAsGuestManager;
    private TextView confirmMepDescription;
    private TextView guestPassDescription;
    private ListView guestPassListView;
    private TextView guestPassTitle;
    private ImageView mAvatarImage;
    private Button myProfileButton;
    private TextView primaryEntitlementId;
    private TextView primaryName;

    @Inject
    com.disney.wdpro.android.mdx.views.f.a progressDialogManager;
    private Button saveButton;

    @Inject
    Vendomatic vendomatic;

    public interface a {
        com.disney.wdpro.android.mdx.business.a a();

        void b();
    }

    private View.OnClickListener k0() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.o0(view);
            }
        };
    }

    private View.OnClickListener l0() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.p0(view);
            }
        };
    }

    private void m0() {
        requireActivity().setTitle(com.disney.wdpro.commons.utils.m.a(getString(vk.k.title_congratulations)));
        this.guestPassTitle.setText(com.disney.wdpro.commons.utils.m.a(getString(vk.k.guest_pass_title_linked)));
        this.guestPassDescription.setText(com.disney.wdpro.commons.utils.m.a(getString(vk.k.guest_pass_description_linked)));
        this.confirmMepDescription.setText(com.disney.wdpro.commons.utils.m.a(getString(vk.k.guest_pass_linked_description)));
        this.saveButton.setVisibility(8);
        this.myProfileButton.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(View view) {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("Affiliation_ReturntoProf", new Map.Entry[0]);
        this.actionListener.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(View view) {
        this.alertHelper.h();
        AssignCastEntitlement assignCastEntitlement = new AssignCastEntitlement();
        assignCastEntitlement.setVisualId(this.castAsGuest.getVisualId());
        assignCastEntitlement.setPernr(this.castAsGuest.getPernr());
        assignCastEntitlement.setAtsGuest(String.format("ats-guest/%s", this.castAsGuest.getAtsGuestId()));
        assignCastEntitlement.setActiveGuest(String.format("guest/id;swid=%s/profile", ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid()));
        this.castAsGuestManager.assignCastEntitlement(assignCastEntitlement);
    }

    public static f q0() {
        return new f();
    }

    private void s0() {
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData();
        this.primaryName.setText(com.google.common.base.l.k(APCommerceConstants.BLANK_SPACE).g(userMinimumProfile.getFirstName(), userMinimumProfile.getLastName(), new Object[0]).trim());
        Avatar avatar = userMinimumProfile.getAvatar();
        Picasso.get().load(avatar != null ? avatar.getImageAvatar() : null).placeholder(vk.e.mdx_default_avatar).into(this.mAvatarImage);
    }

    public String getAnalyticsPageName() {
        return "tools/profile/aboutme/edit/mep/add";
    }

    public boolean onBackPressed() {
        this.actionListener.b();
        return true;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(vk.i.fragment_mep_primary_confirmation_pass_detail, viewGroup, false);
        this.primaryName = (TextView) viewInflate.findViewById(vk.g.primary_name);
        this.primaryEntitlementId = (TextView) viewInflate.findViewById(vk.g.primary_entitlement_id);
        this.mAvatarImage = (ImageView) viewInflate.findViewById(vk.g.avatar_image);
        this.guestPassTitle = (TextView) viewInflate.findViewById(vk.g.guest_pass_title);
        this.guestPassDescription = (TextView) viewInflate.findViewById(vk.g.guest_pass_description);
        this.confirmMepDescription = (TextView) viewInflate.findViewById(vk.g.mep_description);
        Button button = (Button) viewInflate.findViewById(vk.g.save_button);
        this.saveButton = button;
        button.setText(com.disney.wdpro.commons.utils.m.a(getString(vk.k.save)));
        Button button2 = (Button) viewInflate.findViewById(vk.g.profile_button);
        this.myProfileButton = button2;
        button2.setText(com.disney.wdpro.commons.utils.m.a(getString(vk.k.return_to_profile)));
        this.saveButton.setOnClickListener(l0());
        this.myProfileButton.setOnClickListener(k0());
        this.guestPassListView = (ListView) viewInflate.findViewById(vk.g.guest_pass_list);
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
        this.alertHelper = new xl.a(getFragmentManager(), getContext(), this.progressDialogManager, ((com.disney.wdpro.commons.f) this).analyticsHelper);
        a aVarRequireActivity = requireActivity();
        this.actionListener = aVarRequireActivity;
        com.disney.wdpro.android.mdx.business.a aVarA = aVarRequireActivity.a();
        this.affiliationSession = aVarA;
        this.castAsGuest = aVarA.b();
        requireActivity().setTitle(com.disney.wdpro.commons.utils.m.a(getString(vk.k.confirm_mep_title)));
        this.primaryEntitlementId.setText(com.disney.wdpro.commons.utils.m.e(getString(vk.k.mep_entitlement_id), new Object[]{this.castAsGuest.getVisualId()}));
        s0();
    }

    @Subscribe
    public void r0(CastAsGuestManager.AssignCastEntitlementEvent assignCastEntitlementEvent) {
        this.alertHelper.a();
        if (!assignCastEntitlementEvent.isSuccess()) {
            this.alertHelper.g();
        } else {
            ((com.disney.wdpro.commons.f) this).analyticsHelper.e("Affiliation_Save", new Map.Entry[0]);
            m0();
        }
    }
}
