package com.disney.wdpro.android.mdx.fragments.cag_mep;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.CastAsGuest;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.squareup.otto.Subscribe;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public class b extends com.disney.wdpro.commons.f {
    private c actionListener;
    private Button addMepButton;
    private xl.a alertHelper;

    @Inject
    CastAsGuestManager castAsGuestManager;
    private EditText lastName;

    @Inject
    com.disney.wdpro.android.mdx.business.j mdxProfileManager;

    @Inject
    ProfileManager profileManager;

    @Inject
    com.disney.wdpro.android.mdx.views.f.a progressDialogManager;
    private EditText visualId;

    class a implements TextWatcher {
        private static final int MAX_LENGTH = 12;

        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            b.this.visualId.setFilters(new InputFilter[]{new InputFilter.LengthFilter((charSequence.toString().contains(APCommerceConstants.DATE_SEPARATOR) || charSequence.toString().contains(APCommerceConstants.BLANK_SPACE)) ? 14 : 12)});
            b.this.u0();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.fragments.cag_mep.b$b, reason: collision with other inner class name */
    class C0006b implements TextWatcher {
        C0006b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            b.this.u0();
        }
    }

    public interface c {
        void C();

        void L(boolean z);

        void T(com.disney.wdpro.android.mdx.business.a aVar);

        void W();
    }

    private View.OnClickListener l0() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.p0(view);
            }
        };
    }

    public static b m0() {
        return new b();
    }

    private boolean o0() {
        com.disney.wdpro.android.mdx.business.n nVarA = new com.disney.wdpro.android.mdx.business.n(getContext()).a(this.visualId, com.disney.wdpro.android.mdx.business.m.e(vk.k.error_main_pass_id)).a(this.lastName, com.disney.wdpro.android.mdx.business.m.e(vk.k.error_name_last));
        return !com.google.common.base.y.b(this.visualId.getText().toString()) ? nVarA.a(this.visualId, com.disney.wdpro.android.mdx.business.m.d("(([0-9A-Za-z]{4})+[-\\s]|[0-9A-Za-z]{4}){3}", vk.k.valid_main_pass_id)).c() : nVarA.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(View view) {
        if (o0()) {
            this.alertHelper.h();
            this.castAsGuestManager.getCastEntitlementEvent(this.lastName.getText().toString(), this.visualId.getText().toString().replaceAll("[-\\s]", "").toUpperCase());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0() {
        this.addMepButton.setEnabled((TextUtils.isEmpty(this.visualId.getText()) || TextUtils.isEmpty(this.lastName.getText())) ? false : true);
    }

    public String getAnalyticsPageName() {
        return "tools/addaffiliation/linkpass";
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(vk.i.fragment_mep_link_pass, viewGroup, false);
        Button button = (Button) viewInflate.findViewById(vk.g.add_main_entrance_pass);
        this.addMepButton = button;
        button.setOnClickListener(l0());
        this.addMepButton.setText(com.disney.wdpro.commons.utils.m.a(getString(vk.k.common_submit)));
        EditText editText = (EditText) viewInflate.findViewById(vk.g.mep_visual_id);
        this.visualId = editText;
        editText.setHint(com.disney.wdpro.commons.utils.m.a(getString(vk.k.mep_visual_id_hint)));
        this.visualId.addTextChangedListener(new a());
        EditText editText2 = (EditText) viewInflate.findViewById(vk.g.mep_last_name);
        this.lastName = editText2;
        editText2.setHint(com.disney.wdpro.commons.utils.m.a(getString(vk.k.mep_last_name_hint)));
        this.lastName.addTextChangedListener(new C0006b());
        return viewInflate;
    }

    public void onStart() {
        super.onStart();
        this.alertHelper.h();
        this.profileManager.fetchAffiliations(((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid());
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        requireActivity().setTitle(com.disney.wdpro.commons.utils.m.a(getString(vk.k.add_mep)));
        this.actionListener = requireActivity();
        this.alertHelper = new xl.a(getFragmentManager(), getContext(), this.progressDialogManager, ((com.disney.wdpro.commons.f) this).analyticsHelper);
    }

    @Subscribe
    public void q0(CastAsGuestManager.ClaimableCastEntitlementEvent claimableCastEntitlementEvent) {
        this.alertHelper.a();
        if (!claimableCastEntitlementEvent.isSuccess()) {
            if (claimableCastEntitlementEvent.getPassNotFound()) {
                String strA = com.disney.wdpro.commons.utils.m.a(getString(vk.k.affiliation_type_main_entrance));
                String strA2 = com.disney.wdpro.commons.utils.m.a(getString(vk.k.mep_not_found));
                this.alertHelper.c(strA, strA2);
                this.alertHelper.d(com.disney.wdpro.android.mdx.views.c.p0(strA, strA2));
                return;
            }
            if (!claimableCastEntitlementEvent.isNameIdMismatch() && !claimableCastEntitlementEvent.isInvalidId()) {
                this.alertHelper.g();
                return;
            }
            String strA3 = com.disney.wdpro.commons.utils.m.a(getString(vk.k.affiliation_type_main_entrance));
            String strA4 = com.disney.wdpro.commons.utils.m.a(getString(vk.k.lname_id_mismatch));
            this.alertHelper.c(strA3, strA4);
            this.alertHelper.d(com.disney.wdpro.android.mdx.views.c.p0(strA3, strA4));
            return;
        }
        CastAsGuest castAsGuest = (CastAsGuest) claimableCastEntitlementEvent.getPayload();
        castAsGuest.setVisualId(this.visualId.getText().toString());
        castAsGuest.setMepLastName(this.lastName.getText().toString());
        this.actionListener.T(new com.disney.wdpro.android.mdx.business.a(castAsGuest));
        if (!castAsGuest.isAssignStatus() && castAsGuest.getGuestType() != null && castAsGuest.getGuestType().equals("cast")) {
            String strA5 = com.disney.wdpro.commons.utils.m.a(getString(vk.k.affiliation_type_main_entrance));
            String strA6 = com.disney.wdpro.commons.utils.m.a(getString(vk.k.mep_already_linked));
            this.alertHelper.c(strA5, strA6);
            this.alertHelper.d(com.disney.wdpro.android.mdx.views.c.p0(strA5, strA6));
            return;
        }
        if (!castAsGuest.isAssignStatus() && castAsGuest.getGuestType() != null && castAsGuest.getGuestType().equals("partner")) {
            String strA7 = com.disney.wdpro.commons.utils.m.a(getString(vk.k.secondary_pass));
            String strA8 = com.disney.wdpro.commons.utils.m.a(getString(vk.k.secondary_pass_assign_error));
            this.alertHelper.c(strA7, strA8);
            this.alertHelper.d(com.disney.wdpro.android.mdx.views.c.p0(strA7, strA8));
            return;
        }
        if (castAsGuest.isSpousePassStatus()) {
            ((com.disney.wdpro.commons.f) this).analyticsHelper.e("Affiliation_LinkSubmit", new Map.Entry[0]);
            this.actionListener.L(false);
        } else {
            ((com.disney.wdpro.commons.f) this).analyticsHelper.e("Affiliation_LinkSubmit", new Map.Entry[0]);
            this.actionListener.C();
        }
    }

    @Subscribe
    public void r0(com.disney.wdpro.android.mdx.business.j.a aVar) {
        if (aVar.isSuccess()) {
            this.castAsGuestManager.getGuestByPernr((String) aVar.getPayload());
        } else {
            this.alertHelper.a();
            this.alertHelper.g();
        }
    }

    @Subscribe
    public void s0(ProfileManager.FetchAffiliationEvent fetchAffiliationEvent) {
        if (!fetchAffiliationEvent.isSuccess()) {
            this.alertHelper.a();
            this.alertHelper.g();
            return;
        }
        Iterator it = ((Affiliations) fetchAffiliationEvent.getPayload()).getAffiliationsByType(Affiliations.Affiliation.AffiliationType.MAIN_ENTRANCE_PASS).iterator();
        if (!it.hasNext()) {
            this.alertHelper.a();
            return;
        }
        this.mdxProfileManager.j(((UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData()).getXid());
    }

    @Subscribe
    public void t0(CastAsGuestManager.AffiliationsByPernrEvent affiliationsByPernrEvent) {
        if (!affiliationsByPernrEvent.isSuccess()) {
            this.alertHelper.a();
            this.alertHelper.g();
        } else {
            this.actionListener.T(new com.disney.wdpro.android.mdx.business.a((CastAsGuest) affiliationsByPernrEvent.getPayload()));
            this.alertHelper.a();
            this.actionListener.W();
        }
    }
}
