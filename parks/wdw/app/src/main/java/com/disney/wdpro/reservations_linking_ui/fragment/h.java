package com.disney.wdpro.reservations_linking_ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.support.dialog.Banner;
import com.google.common.base.s;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.common.collect.w2;
import com.google.common.collect.y0;
import com.squareup.otto.Subscribe;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes26.dex */
public class h extends m {
    private static final String BANNER_ALERT_DIALOG = "Banner_dialog";
    private static final String KEY_DINNING_VIEW_MODEL = "detail_view_model";
    private static final String KEY_UPDATED_PARTY = "updated_party";
    private Button btnConfirm;
    private c dineReservationDetailsListener;
    private com.disney.wdpro.reservations_linking_ui.model.f diningReservationDetails;
    private View loader;
    private View managePartyButton;

    class a implements View.OnClickListener {
        final /* synthetic */ String val$lastName;
        final /* synthetic */ Profile val$profile;

        a(String str, Profile profile) {
            this.val$lastName = str;
            this.val$profile = profile;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((com.disney.wdpro.commons.f) h.this).analyticsHelper.e("DineClaimConfirm", new Map.Entry[0]);
            h hVar = h.this;
            com.disney.wdpro.reservations_linking_ui.manager.d dVar = hVar.reservationsManager;
            String strC = hVar.diningReservationDetails.c();
            String str = this.val$lastName;
            String xid = this.val$profile.getXid();
            String strP = h.this.diningReservationDetails.p();
            h hVar2 = h.this;
            dVar.h(strC, str, xid, strP, hVar2.z0(hVar2.detailViewModel.g()));
            h.this.v0(true);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.dineReservationDetailsListener.M(h.this.detailViewModel);
            h.this.x0();
        }
    }

    public interface c extends m.a {
        void M(com.disney.wdpro.reservations_linking_ui.model.c cVar);
    }

    public static h s0(com.disney.wdpro.reservations_linking_ui.model.f fVar) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(KEY_DINNING_VIEW_MODEL, fVar);
        h hVar = new h();
        hVar.setArguments(bundle);
        return hVar;
    }

    public static h t0(com.disney.wdpro.reservations_linking_ui.model.f fVar, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(KEY_DINNING_VIEW_MODEL, fVar);
        bundle.putBoolean(KEY_UPDATED_PARTY, z);
        h hVar = new h();
        hVar.setArguments(bundle);
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0(boolean z) {
        if (z) {
            com.disney.wdpro.reservations_linking_ui.util.k.a(this.btnConfirm);
            this.loader.setVisibility(0);
        } else {
            com.disney.wdpro.reservations_linking_ui.util.k.d(this.btnConfirm);
            this.loader.setVisibility(8);
        }
    }

    private void w0(int i, int i2) {
        Banner.b bVar = new Banner.b(com.disney.wdpro.commons.utils.m.a(getString(i2)), BANNER_ALERT_DIALOG, getActivity());
        bVar.g().C(com.disney.wdpro.commons.utils.m.a(getString(i)));
        Banner.showBanner(bVar, getFragmentManager(), BANNER_ALERT_DIALOG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0() {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("DineClaimUpdateParty", new Map.Entry[0]);
    }

    private void y0() {
        String strValueOf = String.valueOf(this.detailViewModel.g().size());
        com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) this).analyticsHelper;
        String simpleName = getClass().getSimpleName();
        Map.Entry entryM = t1.m("&&products", "Dine;" + this.diningReservationDetails.a().split(";")[0] + ";" + strValueOf + ";0.00");
        Map.Entry entryM2 = t1.m("store", "Dining");
        Map.Entry entryM3 = t1.m("booking.partysize", strValueOf);
        x xVar = this.time;
        kVar.i("tools/dining/claim/confirmation", simpleName, new Map.Entry[]{entryM, entryM2, entryM3, t1.m("booking.window", String.valueOf(xVar.f(xVar.w(), this.detailViewModel.i()))), t1.m("booking.date", this.time.h(this.detailViewModel.i(), "yyyy/MM/dd")), t1.m("booking.time", this.time.D().format(this.detailViewModel.i())), t1.m("page.detailname", this.detailViewModel.getName()), t1.m("onesourceid", this.diningReservationDetails.a().split(";")[0]), t1.m("dinenew.complete", String.valueOf(1))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Friend> z0(List<Profile> list) {
        List<Friend> listN = com.disney.wdpro.reservations_linking_ui.util.f.n(list);
        listN.addAll(com.disney.wdpro.reservations_linking_ui.util.f.c(this.diningReservationDetails.j().a() - list.size(), list.size()));
        return listN;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.m
    protected int getLayoutId() {
        return s60.g.fragment_link_dining_detail;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.m
    protected List<com.disney.wdpro.reservations_linking_ui.model.j> j0() {
        int iA;
        ArrayList arrayListJ = q1.j(super.j0());
        int size = arrayListJ.size();
        if (this.diningReservationDetails.j() != null && (iA = this.diningReservationDetails.j().a() - size) > 0) {
            for (int i = 0; i < iA; i++) {
                arrayListJ.add(new com.disney.wdpro.reservations_linking_ui.model.j(String.format(com.disney.wdpro.commons.utils.m.a(getString(s60.h.dine_reservation_guest_fake)), Integer.valueOf(i + size + 1)), null));
            }
        }
        return arrayListJ;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.m
    public void k0() {
        super.k0();
        this.managePartyButton.setOnClickListener(new b());
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        s.e(getArguments() != null, "The arguments cant be null and must contain KEY_DINNING_VIEW_MODEL, KEY_PROFILE and KEY_LAST_NAME");
        s.e(getArguments().containsKey(KEY_DINNING_VIEW_MODEL), "The arguments cant be null and must contain KEY_DINNING_VIEW_MODEL, KEY_PROFILE and KEY_LAST_NAME");
        com.disney.wdpro.reservations_linking_ui.model.f fVar = (com.disney.wdpro.reservations_linking_ui.model.f) getArguments().getSerializable(KEY_DINNING_VIEW_MODEL);
        this.diningReservationDetails = fVar;
        s.t(fVar.k(), "The arguments cant be null and must contain KEY_DINNING_VIEW_MODEL, KEY_PROFILE and KEY_LAST_NAME");
        s.t(this.diningReservationDetails.l(), "The arguments cant be null and must contain KEY_DINNING_VIEW_MODEL, KEY_PROFILE and KEY_LAST_NAME");
        Profile profileK = this.diningReservationDetails.k();
        String strL = this.diningReservationDetails.l();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("h:mm a", this.disneyLocale.b());
        simpleDateFormat.setTimeZone(this.time.F());
        com.disney.wdpro.reservations_linking_ui.model.c.C0014c c0014c = new com.disney.wdpro.reservations_linking_ui.model.c.C0014c();
        c0014c.o(this.diningReservationDetails.b()).r(this.diningReservationDetails.n()).q(this.diningReservationDetails.o()).n(this.diningReservationDetails.i()).m(this.diningReservationDetails.h()).i(new com.disney.wdpro.reservations_linking_ui.model.c.d(s60.h.dine_reservation_confirmation_item, simpleDateFormat.format(this.diningReservationDetails.n()))).i(new com.disney.wdpro.reservations_linking_ui.model.c.d(s60.h.dine_reservation_lunch_for_item, String.format(com.disney.wdpro.commons.utils.m.a(getString(this.diningReservationDetails.j().a() == 1 ? s60.h.party_num_guest_label : s60.h.party_num_guests_label)), Integer.valueOf(this.diningReservationDetails.j().a()))));
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.i(s60.h.accessibility_confirmation_number).o(this.diningReservationDetails.c());
        c0014c.i(new com.disney.wdpro.reservations_linking_ui.model.c.d(s60.h.dine_reservation_confirmation_number, this.diningReservationDetails.c(), dVar.toString()));
        if (getArguments().containsKey(KEY_UPDATED_PARTY)) {
            HashSet hashSetH = w2.h(this.diningReservationDetails.m());
            y0.a aVarO = y0.o();
            aVarO.i(profileK);
            aVarO.k(com.disney.wdpro.reservations_linking_ui.util.f.e(this.diningReservationDetails.g(), hashSetH));
            c0014c.p(aVarO.m()).l(com.disney.wdpro.reservations_linking_ui.util.f.f(this.diningReservationDetails.g(), hashSetH));
        } else {
            c0014c.p(q1.l(new Profile[]{profileK})).l(this.diningReservationDetails.g());
        }
        this.loader = getView().findViewById(s60.e.loading_bottom);
        this.managePartyButton = getView().findViewById(s60.e.detail_party_manage_button);
        View viewFindViewById = getView().findViewById(s60.e.detail_party_manage_header);
        TextView textView = (TextView) getView().findViewById(s60.e.detail_party_manage_header_count);
        this.btnConfirm = (Button) getView().findViewById(s60.e.btn_detail_view);
        l0(c0014c.k(), true, true);
        int iA = this.diningReservationDetails.j().a();
        textView.setText(getString(s60.h.detail_party_size, new Object[]{Integer.valueOf(iA)}));
        com.disney.wdpro.support.util.b.h(this.managePartyButton, com.disney.wdpro.commons.utils.m.a(getString(s60.h.dine_change_party_cta)));
        ((TextView) this.managePartyButton).setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.dine_change_party_cta)));
        ((TextView) getView().findViewById(s60.e.detail_party_manage_title)).setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.dine_party_title)));
        com.disney.wdpro.support.accessibility.d dVar2 = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar2.i(s60.h.dine_party_title).m(String.format(com.disney.wdpro.commons.utils.m.a(getString(iA == 1 ? s60.h.party_num_guest_label : s60.h.party_num_guests_label)), Integer.valueOf(iA)));
        viewFindViewById.setContentDescription(dVar2.toString());
        this.btnConfirm.setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.dine_reservation_confirm_cta)));
        this.btnConfirm.setVisibility(0);
        this.btnConfirm.setOnClickListener(new a(strL, profileK));
        this.dineReservationDetailsListener.c(com.disney.wdpro.commons.utils.m.a(getString(s60.h.link_dine_reservation_title)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        s.z(context instanceof c, context.toString() + " must implement DineReservationDetailsListener");
        this.dineReservationDetailsListener = (c) context;
    }

    @Subscribe
    public void u0(com.disney.wdpro.reservations_linking_ui.manager.d.e eVar) {
        if (eVar.isSuccess()) {
            y0();
            this.dineReservationDetailsListener.j0(null);
        } else {
            w0(s60.h.error_reservation_services_title, s60.h.error_reservation_services_text);
            v0(false);
        }
    }
}
