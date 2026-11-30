package com.disney.wdpro.reservations_linking_ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.widget.q;
import com.google.common.base.s;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import u60.o;
import u60.p;

/* JADX INFO: loaded from: classes26.dex */
public class l extends com.disney.wdpro.commons.f implements com.disney.wdpro.reservations_linking_ui.resort.adapters.b.a {
    public static final String GUESTS_LIST = "guests";
    public static final String MATCHED_RESULTS = "matched_results";
    public static final String PARTY_SIZE = "party_size";
    public static final String PROFILE = "profile";
    private FrameLayout buttonContainer;
    private Button continueButton;
    private com.disney.wdpro.reservations_linking_ui.manager.a friendManager;
    private List<com.disney.wdpro.reservations_linking_ui.model.e> guests;
    private com.disney.wdpro.reservations_linking_ui.resort.adapters.b guestsAndFriendsMatcherAdapter;
    private c linkResortSetPartyFragmentListener;
    private RelativeLayout loadingLayout;
    private List<Friend> matchedGuests;
    private Map<com.disney.wdpro.reservations_linking_ui.model.e, Friend> matchedResults;
    private List<Friend> myFamilyAndFriendsList;
    private Profile profile;
    private RecyclerView recyclerView;
    private com.disney.wdpro.reservations_linking_ui.manager.d reservationsManager;
    private q snowballHeaderActions;
    private List<com.disney.wdpro.reservations_linking_ui.model.e> unmatchedGuests;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((com.disney.wdpro.commons.f) l.this).analyticsHelper.e("ViewReservationDetails", new Map.Entry[]{t1.m("Link.category", "ResortClaim")});
            l.this.linkResortSetPartyFragmentListener.G();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((com.disney.wdpro.commons.f) l.this).analyticsHelper.e("ConfirmGuests", new Map.Entry[]{t1.m("Link.category", "ResortClaim")});
            l.this.linkResortSetPartyFragmentListener.y0(l.this.matchedResults);
        }
    }

    public interface c {
        /* JADX INFO: renamed from: E0 */
        com.disney.wdpro.reservations_linking_ui.model.e getGuestToMatch();

        void F0();

        void G();

        void O(com.disney.wdpro.reservations_linking_ui.model.e eVar, List<Friend> list);

        /* JADX INFO: renamed from: R */
        Friend getFriendToBeMatched();

        /* JADX INFO: renamed from: l0 */
        boolean getPendingUpdate();

        void y0(Map<com.disney.wdpro.reservations_linking_ui.model.e, Friend> map);
    }

    public static l m0(List<com.disney.wdpro.reservations_linking_ui.model.e> list, Profile profile) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("guests", (Serializable) list);
        bundle.putSerializable(PROFILE, profile);
        l lVar = new l();
        lVar.setArguments(bundle);
        return lVar;
    }

    private void p0() {
        l0();
        com.disney.wdpro.reservations_linking_ui.resort.adapters.b bVar = new com.disney.wdpro.reservations_linking_ui.resort.adapters.b(getContext(), this.matchedResults, this.unmatchedGuests, this.matchedGuests, this);
        this.guestsAndFriendsMatcherAdapter = bVar;
        this.recyclerView.setAdapter(bVar);
        q0(this.unmatchedGuests.isEmpty());
    }

    private void q0(boolean z) {
        this.continueButton.setEnabled(z);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.m(this.continueButton.getText().toString());
        if (!z) {
            dVar.i(s60.h.resort_review_button_explanation);
        }
        this.continueButton.setContentDescription(dVar.toString());
    }

    @Override // com.disney.wdpro.reservations_linking_ui.resort.adapters.b.a
    public void T(com.disney.wdpro.reservations_linking_ui.model.e eVar) {
        this.linkResortSetPartyFragmentListener.O(eVar, this.matchedGuests);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void k0() {
        List<Friend> list = this.myFamilyAndFriendsList;
        if (list == null || this.matchedResults != null) {
            return;
        }
        this.matchedResults = this.reservationsManager.d(this.guests, list, new Friend(this.profile));
    }

    public void l0() {
        com.disney.wdpro.reservations_linking_ui.model.e guestToMatch = this.linkResortSetPartyFragmentListener.getGuestToMatch();
        Friend friendToBeMatched = this.linkResortSetPartyFragmentListener.getFriendToBeMatched();
        if (guestToMatch != null && friendToBeMatched != null) {
            this.matchedResults.put(guestToMatch, friendToBeMatched);
            this.linkResortSetPartyFragmentListener.F0();
        }
        for (Map.Entry<com.disney.wdpro.reservations_linking_ui.model.e, Friend> entry : this.matchedResults.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null) {
                this.unmatchedGuests.add(entry.getKey());
            } else {
                this.matchedGuests.add(entry.getValue());
            }
        }
    }

    @Subscribe
    public void o0(com.disney.wdpro.reservations_linking_ui.manager.a.d dVar) {
        this.loadingLayout.setVisibility(8);
        if (!dVar.isSuccess() || dVar.getPayload() == null) {
            Banner.showBanner(new Banner.b(com.disney.wdpro.commons.utils.m.a(getString(s60.h.resort_reservation_error_retrieving_friends)), getClass().getSimpleName(), getActivity()).g().C(com.disney.wdpro.commons.utils.m.a(getString(s60.h.common_we_are_sorry))), getFragmentManager(), getClass().getSimpleName());
            return;
        }
        this.myFamilyAndFriendsList = ((FriendEntries) dVar.getPayload()).getEntries();
        getActivity().H();
        this.unmatchedGuests = q1.i();
        this.matchedGuests = q1.i();
        this.buttonContainer.setVisibility(0);
        k0();
        p0();
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        this.snowballHeaderActions.setScreenTitle(com.disney.wdpro.commons.utils.m.a(getString(s60.h.resort_reservation_who_else_is_coming)));
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(MATCHED_RESULTS)) {
            this.matchedResults = (Map) arguments.getSerializable(MATCHED_RESULTS);
        }
        if (this.myFamilyAndFriendsList == null || this.linkResortSetPartyFragmentListener.getPendingUpdate()) {
            this.loadingLayout.setVisibility(0);
            this.friendManager.retrieveFriends();
        } else {
            this.unmatchedGuests = q1.i();
            this.matchedGuests = q1.i();
            this.buttonContainer.setVisibility(0);
            p0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        s.z(context instanceof c, context.toString() + " must implement LinkResortSetPartyFragmentListener");
        s.z(context instanceof f.b, context.toString() + " must implement FindAMatchFragmentListener");
        s.z(context instanceof q, context.toString() + " must implement SnowballHeaderActionsListener");
        this.linkResortSetPartyFragmentListener = (c) context;
        this.snowballHeaderActions = (q) context;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        o oVarF = ((p) getActivity().getApplication()).f();
        this.reservationsManager = oVarF.e();
        this.friendManager = oVarF.getFriendManager();
        Bundle arguments = getArguments();
        this.guests = (List) arguments.getSerializable("guests");
        this.profile = arguments.getSerializable(PROFILE);
        s.t(Boolean.valueOf(this.guests != null), "Guests list cannot be null");
        s.t(Boolean.valueOf(this.profile != null), "Profile cannot be null");
        ((com.disney.wdpro.commons.f) this).analyticsHelper.i("tools/claim/resort/selectparty", getClass().getSimpleName(), new Map.Entry[]{t1.m("Search.partysize", String.valueOf(this.guests.size()))});
        k0();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(s60.g.fragment_link_resort_set_party, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(s60.e.go_to_details);
        com.disney.wdpro.support.util.b.f(textView, s60.h.accessible_resort_reservation_view_details);
        textView.setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.resort_reservation_view_details)));
        textView.setOnClickListener(new a());
        TextView textView2 = (TextView) viewInflate.findViewById(s60.e.main_text);
        String string = getString(s60.h.resort_reservation_who_else_is_coming_phone);
        String str = String.format(com.disney.wdpro.commons.utils.m.a(getString(s60.h.resort_reservation_who_else_is_coming_main_text)), string);
        textView2.setText(str);
        textView2.setContentDescription(str);
        com.disney.wdpro.reservations_linking_ui.util.f.h(textView2, str, string, ((com.disney.wdpro.commons.f) this).analyticsHelper, getActivity(), "Call", t1.m("Link.category", "ResortClaim"));
        this.buttonContainer = (FrameLayout) viewInflate.findViewById(s60.e.container_btn_change_party_continue);
        Button button = (Button) viewInflate.findViewById(s60.e.btn_change_party_continue);
        this.continueButton = button;
        button.setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.change_party_cta)));
        this.continueButton.setOnClickListener(new b());
        q0(false);
        this.loadingLayout = (RelativeLayout) viewInflate.findViewById(s60.e.loading_change_party);
        this.recyclerView = viewInflate.findViewById(s60.e.scrollable_child);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        this.recyclerView.setLayoutManager(linearLayoutManager);
        return viewInflate;
    }

    public void onPause() {
        super.onPause();
        getArguments().putSerializable(MATCHED_RESULTS, (Serializable) this.matchedResults);
    }
}
