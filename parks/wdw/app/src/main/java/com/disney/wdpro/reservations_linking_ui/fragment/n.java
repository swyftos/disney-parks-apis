package com.disney.wdpro.reservations_linking_ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.friendsservices.utils.TextUtils;
import com.disney.wdpro.support.dialog.Banner;
import com.google.common.base.s;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import u60.p;

/* JADX INFO: loaded from: classes26.dex */
public class n extends m implements t60.a.InterfaceC0022a {
    private static final int ARRIVAL_DATETIME_LENGTH = 10;
    public static final String DETAILS = "com.disney.wdpro.reservations_linking_ui.fragment.details";
    private static final String KEY_IS_REVIEW_AND_CONFIRM_ACTION = "com.disney.wdpro.reservations_linking_ui.fragment.isReviewAndConfirmAction";
    public static final String KEY_PROFILE = "com.disney.wdpro.reservations_linking_ui.fragment.profile";
    public static final String LAST_NAME = "com.disney.wdpro.reservations_linking_ui.fragment.lastname";
    public static final String MATCHED_RESULTS = "com.disney.wdpro.reservations_linking_ui.fragment.matchedresults";
    private Map<String, String> analyticsContext;
    private Button confirmButton;
    private Facility facility;
    private boolean isReviewAndConfirmAction;
    private String lastName;
    private RelativeLayout loadingLayout;
    private View managePartyButton;
    private Map<com.disney.wdpro.reservations_linking_ui.model.e, Friend> matchedResults;
    private Profile profile;
    private com.disney.wdpro.reservations_linking_ui.model.i reservationDetails;
    private m.a reservationDetailsListener;
    private s60.l session;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            n.this.x0();
            n.this.loadingLayout.setVisibility(0);
            n.this.r0();
        }
    }

    private static void p0(com.disney.wdpro.reservations_linking_ui.model.i iVar, Profile profile) {
        s.t(iVar, "MyResortReservationDetails cannot be null.");
        s.t(iVar.c(), "ReservationNumber cannot be null.");
        s.t(profile, "Profile cannot be null.");
    }

    private com.disney.wdpro.reservations_linking_ui.model.c q0() {
        com.disney.wdpro.reservations_linking_ui.model.c.C0014c c0014c = new com.disney.wdpro.reservations_linking_ui.model.c.C0014c();
        c0014c.o(this.reservationDetails.b()).n(this.facility.getAncestorResortArea()).q(this.facility.getDetailImageUrl());
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        com.disney.wdpro.support.accessibility.d dVar2 = new com.disney.wdpro.support.accessibility.d(getContext());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEEE, MMMM dd, yyyy", this.disneyLocale.b());
        simpleDateFormat.setTimeZone(this.time.F());
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("EEE, MMM d, yyyy", this.disneyLocale.b());
        simpleDateFormat2.setTimeZone(this.time.F());
        try {
            dVar.i(s60.h.resort_check_in).f(simpleDateFormat.format(this.time.G().parse(this.reservationDetails.h())));
            dVar2.i(s60.h.resort_check_out).f(simpleDateFormat.format(this.time.G().parse(this.reservationDetails.k())));
            c0014c.i(new com.disney.wdpro.reservations_linking_ui.model.c.d(s60.h.resort_check_in, simpleDateFormat2.format(this.time.G().parse(this.reservationDetails.h())), dVar.toString())).r(this.time.G().parse(this.reservationDetails.h())).i(new com.disney.wdpro.reservations_linking_ui.model.c.d(s60.h.resort_check_out, simpleDateFormat2.format(this.time.G().parse(this.reservationDetails.k())), dVar2.toString())).j();
        } catch (ParseException unused) {
        }
        c0014c.i(new com.disney.wdpro.reservations_linking_ui.model.c.d(s60.h.resort_room_type, this.reservationDetails.g().get(0).h())).j();
        com.disney.wdpro.support.accessibility.d dVar3 = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar3.i(s60.h.accessibility_confirmation_number).o(this.reservationDetails.c());
        c0014c.i(new com.disney.wdpro.reservations_linking_ui.model.c.d(s60.h.resort_confirmation_number, this.reservationDetails.c(), dVar3.toString()));
        c0014c.i(new com.disney.wdpro.reservations_linking_ui.model.c.d(s60.h.resort_reserved_by, this.reservationDetails.j()));
        if (this.isReviewAndConfirmAction) {
            c0014c.p(com.disney.wdpro.reservations_linking_ui.util.f.m(q1.j(this.matchedResults.values())));
        }
        return c0014c.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0() {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d("tools/claim/resort/friendsandfamily/manualmatch/noremainingunmatched", n.class.getSimpleName(), this.analyticsContext);
        HashMap mapT = t1.t();
        for (Map.Entry<com.disney.wdpro.reservations_linking_ui.model.e, Friend> entry : this.matchedResults.entrySet()) {
            if (!TextUtils.isEmpty(entry.getValue().getXid()) && !TextUtils.isEmpty(entry.getKey().b())) {
                mapT.put(entry.getKey().b(), entry.getValue().getXid());
            }
        }
        this.reservationsManager.c(this.reservationDetails.c(), com.disney.wdpro.reservations_linking_ui.util.f.i(this.reservationDetails.a()), this.reservationDetails.h().substring(0, ARRIVAL_DATETIME_LENGTH), this.lastName, mapT);
    }

    public static n s0(com.disney.wdpro.reservations_linking_ui.model.i iVar, String str, Profile profile) {
        p0(iVar, profile);
        n nVar = new n();
        Bundle bundle = new Bundle();
        bundle.putSerializable(DETAILS, iVar);
        bundle.putString(LAST_NAME, str);
        bundle.putSerializable(KEY_PROFILE, profile);
        bundle.putBoolean(KEY_IS_REVIEW_AND_CONFIRM_ACTION, false);
        nVar.setArguments(bundle);
        return nVar;
    }

    public static n t0(com.disney.wdpro.reservations_linking_ui.model.i iVar, String str, Profile profile, Map<com.disney.wdpro.reservations_linking_ui.model.e, Friend> map) {
        p0(iVar, profile);
        s.t(map, "matchedResults cannot be null.");
        n nVar = new n();
        Bundle bundle = new Bundle();
        bundle.putSerializable(DETAILS, iVar);
        bundle.putSerializable(MATCHED_RESULTS, (Serializable) map);
        bundle.putString(LAST_NAME, str);
        bundle.putSerializable(KEY_PROFILE, profile);
        bundle.putBoolean(KEY_IS_REVIEW_AND_CONFIRM_ACTION, true);
        nVar.setArguments(bundle);
        return nVar;
    }

    private void w0(int i, int i2) {
        Banner.from(com.disney.wdpro.commons.utils.m.a(getString(i2)), getClass().getSimpleName(), getActivity()).g().C(getString(i)).y();
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.m
    public int getLayoutId() {
        return s60.g.fragment_resort_reservation_detail;
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        this.analyticsContext = ((com.disney.wdpro.commons.f) this).analyticsHelper.r();
        this.reservationsManager.b(this.reservationDetails.a());
        if (this.isReviewAndConfirmAction) {
            this.reservationDetailsListener.c(com.disney.wdpro.commons.utils.m.a(getString(s60.h.resort_reservation_review_reservation)));
        } else {
            this.reservationDetailsListener.c(com.disney.wdpro.commons.utils.m.a(getString(s60.h.resort_reservation_details_title)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        s.z(context instanceof m.a, context.toString() + " must implement ReservationDetailsListener");
        this.reservationDetailsListener = (m.a) context;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.m
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.session = ((p) getActivity().getApplication()).f().c();
        Bundle arguments = getArguments();
        this.reservationDetails = (com.disney.wdpro.reservations_linking_ui.model.i) arguments.getSerializable(DETAILS);
        this.lastName = arguments.getString(LAST_NAME);
        this.profile = arguments.getSerializable(KEY_PROFILE);
        boolean z = arguments.getBoolean(KEY_IS_REVIEW_AND_CONFIRM_ACTION);
        this.isReviewAndConfirmAction = z;
        if (z) {
            this.matchedResults = (Map) arguments.getSerializable(MATCHED_RESULTS);
        }
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.m
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.loadingLayout = (RelativeLayout) viewOnCreateView.findViewById(s60.e.loading_bottom);
        this.confirmButton = (Button) viewOnCreateView.findViewById(s60.e.btn_detail_view);
        this.loadingLayout.setBackgroundColor(getResources().getColor(s60.b.background_transparent_gray));
        View viewFindViewById = viewOnCreateView.findViewById(s60.e.detail_party_manage_button);
        this.managePartyButton = viewFindViewById;
        viewFindViewById.setVisibility(8);
        com.disney.wdpro.support.util.b.h(this.managePartyButton, com.disney.wdpro.commons.utils.m.a(getString(s60.h.change_party_cta)));
        if (!this.isReviewAndConfirmAction) {
            viewOnCreateView.findViewById(s60.e.party_list_container).setVisibility(8);
            return viewOnCreateView;
        }
        viewOnCreateView.findViewById(s60.e.party_list_container).setVisibility(0);
        viewOnCreateView.findViewById(s60.e.line_party_list_separator).setVisibility(0);
        this.confirmButton.setVisibility(0);
        this.confirmButton.setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.reservation_cta_save)));
        this.confirmButton.setOnClickListener(new a());
        return viewOnCreateView;
    }

    @Override // t60.a.InterfaceC0022a
    public void t() {
        if (this.isReviewAndConfirmAction) {
            return;
        }
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("DismissDetails", new Map.Entry[]{t1.m("Link.category", "ResortClaim")});
    }

    @Subscribe
    public void u0(com.disney.wdpro.reservations_linking_ui.manager.d.g gVar) {
        if (!gVar.isSuccess()) {
            getView().findViewById(s60.e.card_info_container).setVisibility(8);
            this.confirmButton.setEnabled(false);
            w0(s60.h.common_error_title, s60.h.common_error_message);
        } else {
            this.facility = (Facility) gVar.getPayload();
            l0(q0(), this.isReviewAndConfirmAction, false);
            if (this.isReviewAndConfirmAction) {
                y0("tools/claim/resort/reviewandconfirm", getClass().getSimpleName());
            } else {
                z0();
            }
        }
    }

    @Subscribe
    public void v0(com.disney.wdpro.reservations_linking_ui.manager.d.f fVar) {
        this.loadingLayout.setVisibility(8);
        if (!fVar.isSuccess()) {
            ((com.disney.wdpro.commons.f) this).analyticsHelper.d("tools/claim/resort/error/verifyreservation", n.class.getSimpleName(), this.analyticsContext);
            w0(s60.h.common_error_title, s60.h.common_error_message);
        } else {
            y0("tools/claim/resort/confirmation", getClass().getSimpleName());
            this.session.a(-1);
            this.reservationDetailsListener.j0(this.reservationDetails.c());
        }
    }

    public void x0() {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("ConfirmClaim", new Map.Entry[]{t1.m("Link.category", "ResortClaim")});
    }

    public void y0(String str, String str2) {
        com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) this).analyticsHelper;
        Map.Entry entryM = t1.m("&&products", "res;" + this.reservationDetails.a().split(";")[0] + ";" + String.valueOf(this.matchedResults.size()) + ";0.00");
        Map.Entry entryM2 = t1.m("Party.size", String.valueOf(this.matchedResults.size()));
        Map.Entry entryM3 = t1.m("Page.detailname", this.detailViewModel.getName());
        Map.Entry entryM4 = t1.m("Onesourceid", this.reservationDetails.a().split(";")[0]);
        x xVar = this.time;
        kVar.i(str, str2, new Map.Entry[]{entryM, entryM2, entryM3, entryM4, t1.m("search.window", String.valueOf(xVar.f(xVar.w(), this.detailViewModel.i()))), t1.m("search.date", this.time.h(this.detailViewModel.i(), "yyyy/MM/dd")), t1.m("Confirmation.number", this.reservationDetails.c()), t1.m("Hotelres", String.valueOf(1))});
    }

    public void z0() {
        com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) this).analyticsHelper;
        String simpleName = getClass().getSimpleName();
        Map.Entry entryM = t1.m("&&products", "res;" + this.reservationDetails.a().split(";")[0] + ";" + String.valueOf(this.reservationDetails.l().size()) + ";0.00");
        Map.Entry entryM2 = t1.m("Search.partysize", String.valueOf(this.reservationDetails.l().size()));
        x xVar = this.time;
        kVar.i("tools/resort/claim/detail", simpleName, new Map.Entry[]{entryM, entryM2, t1.m("search.window", String.valueOf(xVar.f(xVar.w(), this.detailViewModel.i()))), t1.m("search.date", this.time.h(this.detailViewModel.i(), "yyyy/MM/dd")), t1.m("Page.detailname", this.detailViewModel.getName()), t1.m("Onesourceid", this.reservationDetails.a().split(";")[0])});
    }
}
