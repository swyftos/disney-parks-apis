package com.disney.wdpro.android.mdx.fragments.add_guest;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.disney.wdpro.reservations_linking_ui.model.AddedFriendModel;
import com.disney.wdpro.support.dialog.Banner;
import com.google.common.base.s;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public abstract class a extends com.disney.wdpro.commons.f implements com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.add_guest.b.c {
    private static final String ERROR_BANNER_TAG = "BannerAlertDialog";
    protected static final String KEY_EXISTING_GUEST_DUPLICATED = "existingGuestDuplicated";
    protected static final String KEY_NEW_GUEST_DUPLICATED = "newGuestDuplicated";
    private static final String SUGGESTED_FRIEND = "SUGGESTED_FRIEND";
    protected l.e addAGuestActionsListener;
    protected com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.add_guest.b addDuplicatedGuestAdapter;
    protected l.f addGuestToolbarActions;
    private List<SuggestedFriend> existingFriends;

    @Inject
    com.disney.wdpro.android.mdx.business.e friendManager;
    protected AddedFriendModel friendModel;

    public void addGuestAnyway() {
        this.addGuestToolbarActions.y(true);
        this.addDuplicatedGuestAdapter.showLoading(getString(vk.k.add_guest_adding_this_guest));
        this.friendManager.createManagedFriend(this.friendModel.l());
    }

    public void doNotAddGuest() {
        this.addAGuestActionsListener.d();
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void h0(com.disney.wdpro.android.mdx.business.e.b bVar) {
        if (!bVar.isSuccess()) {
            this.addDuplicatedGuestAdapter.h0(this.friendModel, this.existingFriends);
            k0();
            return;
        }
        Friend friend = (Friend) bVar.getPayload();
        if (friend != null) {
            this.friendModel.i(friend.getGuid());
            j0();
        }
    }

    protected abstract void j0();

    protected void k0() {
        Banner.from(com.disney.wdpro.commons.utils.m.a(getString(vk.k.transactional_error_message)), ERROR_BANNER_TAG, requireActivity()).z().y();
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        s.z(getActivity() instanceof l.e, "Your activity must implements AddAGuestActions");
        s.z(getActivity() instanceof l.f, "Your activity must implements AddGuestToolbarActions");
        this.addAGuestActionsListener = requireActivity();
        l.f fVarRequireActivity = requireActivity();
        this.addGuestToolbarActions = fVarRequireActivity;
        fVarRequireActivity.setTitle(com.disney.wdpro.commons.utils.m.a(getString(vk.k.add_a_guest_title)));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireActivity());
        linearLayoutManager.setOrientation(1);
        RecyclerView recyclerViewFindViewById = getView().findViewById(vk.g.scrollable_child);
        if (this.addDuplicatedGuestAdapter == null) {
            this.addDuplicatedGuestAdapter = new com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.add_guest.b(requireActivity(), this);
        }
        recyclerViewFindViewById.setLayoutManager(linearLayoutManager);
        recyclerViewFindViewById.setAdapter(this.addDuplicatedGuestAdapter);
        this.addDuplicatedGuestAdapter.h0(this.friendModel, this.existingFriends);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.friendModel = arguments.getParcelable(KEY_NEW_GUEST_DUPLICATED);
            this.existingFriends = (List) arguments.getSerializable(KEY_EXISTING_GUEST_DUPLICATED);
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(vk.i.guest_duplicated_fragment, viewGroup, false);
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
