package com.disney.wdpro.android.mdx.fragments.cag_mep;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.disney.wdpro.service.model.CastAsGuest;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.squareup.otto.Subscribe;
import com.squareup.picasso.Picasso;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public class a0 extends com.disney.wdpro.commons.f {
    private a actionListener;
    private com.disney.wdpro.android.mdx.business.a affiliationSession;
    private xl.a alertHelper;

    @Inject
    com.disney.wdpro.android.mdx.business.b avatarManager;
    private CastAsGuest castAsGuest;
    private Button fastPassButton;
    private ListView guestPassListView;
    private ImageView mPrimaryAvatarImage;
    private ImageView mSecondaryAvatarImage;
    private Button myProfileButton;
    private TextView primaryName;
    private TextView primaryXbandId;

    @Inject
    com.disney.wdpro.android.mdx.views.f.a progressDialogManager;
    private TextView secondaryName;
    private RelativeLayout secondaryPassLyt;
    private TextView secondaryXbandId;

    @Inject
    Vendomatic vendomatic;

    public interface a {
        com.disney.wdpro.android.mdx.business.a a();

        void b();
    }

    private View.OnClickListener j0() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.k0(view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(View view) {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("Affiliation_ReturntoProf", new Map.Entry[0]);
        this.actionListener.b();
    }

    public static a0 l0() {
        return new a0();
    }

    private void p0() {
        String imageAvatar = ((UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData()).getAvatar().getImageAvatar();
        if (com.google.common.base.y.b(imageAvatar)) {
            q0();
        } else {
            Picasso.get().load(imageAvatar).into(this.mPrimaryAvatarImage);
        }
    }

    private void q0() {
        Picasso.get().load(vk.e.mdx_default_avatar).into(this.mPrimaryAvatarImage);
    }

    public String getAnalyticsPageName() {
        return "tools/mainentrancepass/view";
    }

    @Subscribe
    public void m0(CastAsGuestManager.AssignCastEntitlementEvent assignCastEntitlementEvent) {
        this.alertHelper.a();
        if (assignCastEntitlementEvent.isSuccess()) {
            this.alertHelper.a();
        } else {
            this.alertHelper.g();
        }
    }

    @Subscribe
    public void o0(com.disney.wdpro.android.mdx.business.b.a aVar) {
        Avatar avatar;
        if (!aVar.isSuccess() || (avatar = (Avatar) aVar.getPayload()) == null || avatar.getImageAvatar() == null) {
            return;
        }
        Picasso.get().load(avatar.getImageAvatar()).noFade().into(this.mSecondaryAvatarImage);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(vk.i.fragment_mep_view_pass_detail, viewGroup, false);
        this.primaryName = (TextView) viewInflate.findViewById(vk.g.primary_name);
        this.primaryXbandId = (TextView) viewInflate.findViewById(vk.g.primary_entitlement_id);
        TextView textView = (TextView) viewInflate.findViewById(vk.g.secondary_name);
        this.secondaryName = textView;
        textView.setVisibility(0);
        this.secondaryXbandId = (TextView) viewInflate.findViewById(vk.g.secondary_entitlement_id);
        this.secondaryPassLyt = (RelativeLayout) viewInflate.findViewById(vk.g.secondary_pass_lyt);
        this.mPrimaryAvatarImage = (ImageView) viewInflate.findViewById(vk.g.avatar_image);
        ImageView imageView = (ImageView) viewInflate.findViewById(vk.g.secondary_avatar_image);
        this.mSecondaryAvatarImage = imageView;
        imageView.setVisibility(0);
        Button button = (Button) viewInflate.findViewById(vk.g.profile_button);
        this.myProfileButton = button;
        button.setText(com.disney.wdpro.commons.utils.m.a(getString(vk.k.return_to_profile)));
        this.myProfileButton.setOnClickListener(j0());
        this.guestPassListView = (ListView) viewInflate.findViewById(vk.g.guest_pass_list);
        viewInflate.findViewById(vk.g.informational_icon).setVisibility(8);
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        com.disney.wdpro.android.mdx.adapters.c cVar = new com.disney.wdpro.android.mdx.adapters.c(requireActivity(), vk.i.fragment_mep_confirmation_guest_pass_list);
        cVar.addAll(this.castAsGuest.getFilteredGuestPasses());
        this.guestPassListView.setAdapter((ListAdapter) cVar);
        if (this.castAsGuest.getWdproAvatarId() != null) {
            this.avatarManager.a(this.castAsGuest.getWdproAvatarId(), Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        requireActivity().setTitle(com.disney.wdpro.commons.utils.m.a(getString(vk.k.affiliation_type_main_entrance)));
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
        this.primaryXbandId.setText(com.disney.wdpro.commons.utils.m.e(getString(vk.k.mep_entitlement_id), new Object[]{this.castAsGuest.getPrimaryXbandId()}));
        this.primaryName.setText(com.google.common.base.l.k(APCommerceConstants.BLANK_SPACE).g(this.castAsGuest.getPrimaryFirstName(), this.castAsGuest.getPrimaryLastName(), new Object[0]).trim());
        if (TextUtils.isEmpty(this.castAsGuest.getSecondaryXbandId())) {
            this.secondaryPassLyt.setVisibility(8);
        } else {
            this.secondaryXbandId.setText(com.disney.wdpro.commons.utils.m.e(getString(vk.k.mep_entitlement_id), new Object[]{this.castAsGuest.getSecondaryXbandId()}));
        }
        p0();
    }
}
