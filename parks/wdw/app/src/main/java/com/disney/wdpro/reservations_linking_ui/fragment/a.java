package com.disney.wdpro.reservations_linking_ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.disney.wdpro.reservations_linking_ui.model.AddedFriendModel;
import com.disney.wdpro.support.dialog.Banner;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.t;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public class a extends com.disney.wdpro.commons.f implements com.disney.wdpro.reservations_linking_ui.adapters.b.d {
    private static final String ERROR_BANNER_TAG = "BannerAlertDialog";
    protected static final String KEY_EXISTING_GUEST_DUPLICATED = "existingGuestDuplicated";
    protected static final String KEY_NEW_GUEST_DUPLICATED = "newGuestDuplicated";
    private static final String SUGGESTED_FRIEND = "SUGGESTED_FRIEND";
    protected b.n addAGuestActionsListener;
    protected com.disney.wdpro.reservations_linking_ui.adapters.b addDuplicatedGuestAdapter;
    protected b.o addGuestToolbarActions;
    private List<SuggestedFriend> existingFriends;
    private com.disney.wdpro.reservations_linking_ui.manager.a friendManager;
    protected AddedFriendModel friendModel;

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.fragment.a$a, reason: collision with other inner class name */
    class C0010a implements t<Friend> {
        C0010a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(Friend friend) {
            return a.this.friendModel.c().equals(friend.getGuid());
        }
    }

    public static a h0(AddedFriendModel addedFriendModel, List<SuggestedFriend> list) {
        a aVar = new a();
        Bundle bundle = new Bundle();
        bundle.putParcelable(KEY_NEW_GUEST_DUPLICATED, addedFriendModel);
        bundle.putSerializable(KEY_EXISTING_GUEST_DUPLICATED, q1.j(list));
        aVar.setArguments(bundle);
        return aVar;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.b.d
    public void addGuestAnyway() {
        this.addGuestToolbarActions.I(true);
        this.addDuplicatedGuestAdapter.showLoading(com.disney.wdpro.commons.utils.m.a(getString(s60.h.add_guest_adding_this_guest)));
        this.friendManager.createManagedFriend(this.friendModel.l());
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.b.d
    public void doNotAddGuest() {
        this.addAGuestActionsListener.d();
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Subscribe
    public void j0(com.disney.wdpro.reservations_linking_ui.manager.a.C0012a c0012a) {
        if (!c0012a.isSuccess()) {
            this.addDuplicatedGuestAdapter.g0(this.friendModel, this.existingFriends);
            l0();
            return;
        }
        Friend friend = (Friend) c0012a.getPayload();
        if (friend != null) {
            this.friendModel.i(friend.getGuid());
            ((com.disney.wdpro.reservations_linking_ui.manager.a) this.friendManager.noCache()).retrieveFriends();
        }
    }

    @Subscribe
    public void k0(com.disney.wdpro.reservations_linking_ui.manager.a.d dVar) {
        p pVarA = p.a();
        if (dVar.isSuccess()) {
            pVarA = g0.q(((FriendEntries) dVar.getPayload()).getEntries()).p(new C0010a());
        }
        if (pVarA.d()) {
            this.addAGuestActionsListener.m((Profile) pVarA.c());
        } else {
            l0();
        }
    }

    protected void l0() {
        Banner.b bVar = new Banner.b(com.disney.wdpro.commons.utils.m.a(getString(s60.h.transactional_error_message)), ERROR_BANNER_TAG, getActivity());
        bVar.s();
        bVar.y();
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        s.z(getActivity() instanceof b.n, "Your activity must implements AddAGuestActions");
        s.z(getActivity() instanceof b.o, "Your activity must implements AddGuestToolbarActions");
        this.addAGuestActionsListener = getActivity();
        b.o activity = getActivity();
        this.addGuestToolbarActions = activity;
        activity.setTitle(com.disney.wdpro.commons.utils.m.a(getString(s60.h.add_guest)));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        RecyclerView recyclerViewFindViewById = getView().findViewById(s60.e.scrollable_child);
        if (this.addDuplicatedGuestAdapter == null) {
            this.addDuplicatedGuestAdapter = new com.disney.wdpro.reservations_linking_ui.adapters.b(getActivity(), this);
        }
        recyclerViewFindViewById.setLayoutManager(linearLayoutManager);
        recyclerViewFindViewById.setAdapter(this.addDuplicatedGuestAdapter);
        this.addDuplicatedGuestAdapter.g0(this.friendModel, this.existingFriends);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.friendManager = ((u60.p) getActivity().getApplication()).f().getFriendManager();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.friendModel = (AddedFriendModel) arguments.getParcelable(KEY_NEW_GUEST_DUPLICATED);
            this.existingFriends = (List) arguments.getSerializable(KEY_EXISTING_GUEST_DUPLICATED);
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(s60.g.guest_duplicated_fragment, viewGroup, false);
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        AddedFriendModel addedFriendModel = this.friendModel;
        if (addedFriendModel != null) {
            bundle.putParcelable(KEY_NEW_GUEST_DUPLICATED, addedFriendModel);
        }
        List<SuggestedFriend> list = this.existingFriends;
        if (list != null) {
            bundle.putSerializable(SUGGESTED_FRIEND, (Serializable) list);
        }
    }
}
