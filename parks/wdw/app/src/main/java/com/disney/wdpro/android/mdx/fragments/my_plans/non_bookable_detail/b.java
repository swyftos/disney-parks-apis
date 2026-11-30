package com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.android.mdx.application.MdxApplication;
import com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.PartyMemberModel;
import com.disney.wdpro.android.mdx.fragments.add_guest.AddAGuestActivity;
import com.disney.wdpro.android.mdx.models.DetailViewModel;
import com.disney.wdpro.android.mdx.views.anim.h;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.support.dialog.Banner;
import com.google.common.base.s;
import com.squareup.otto.Subscribe;
import java.util.List;
import vk.i;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public class b extends com.disney.wdpro.commons.f implements com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.d.a {
    private static final String ERROR_GENERAL_TAG = ", please ensure that your are using ChangePartyFragment.newInstance";
    protected static final String KEY_NON_BOOKABLE = "Key_Non_Bookable";
    protected a actions;
    private FrameLayout btnChangeParty;
    protected DetailViewModel detailModel;
    protected com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail.adapters.b friendSelectorAdapter;
    protected boolean hasNewAddedGuest;
    private View loader;
    private MdxApplication mdxApplication;
    private com.disney.wdpro.android.mdx.business.my_plan.e myPlansManager;
    private RecyclerView recyclerView;
    private zl.c stickyHeadersItemDecoration;

    public interface a {
        void A0(RecyclerView recyclerView, int i);

        void h(Fragment fragment);

        void n(List<String> list, boolean z);

        void setTitle(CharSequence charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        this.loader.setVisibility(0);
        k0(this.btnChangeParty, false);
        o0();
    }

    public static b m0(DetailViewModel detailViewModel) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(KEY_NON_BOOKABLE, detailViewModel);
        b bVar = new b();
        bVar.setArguments(bundle);
        return bVar;
    }

    private void showErrorBannerMessage() {
        Banner.b bVar = new Banner.b(m.a(getString(k.common_error_message)), getClass().getSimpleName(), requireActivity());
        bVar.g().w(Banner.a.MESSAGE);
        Banner.showBanner(bVar, getFragmentManager(), getClass().getSimpleName());
    }

    public void b() {
        this.actions.h(this);
    }

    public void c() {
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void j(boolean z) {
        k0(this.btnChangeParty, !this.friendSelectorAdapter.s0().isEmpty());
    }

    protected com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail.adapters.b j0(h hVar, LinearLayoutManager linearLayoutManager) {
        return new com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail.adapters.b(requireActivity(), this, hVar, linearLayoutManager);
    }

    protected void k0(View view, boolean z) {
        if (z && !view.isShown()) {
            com.disney.wdpro.android.mdx.utils.snowball.a.b(view, this.btnChangeParty.getHeight(), null, getResources().getInteger(vk.h.anim_speed_xxxfast));
        } else {
            if (z || !view.isShown()) {
                return;
            }
            com.disney.wdpro.android.mdx.utils.snowball.a.a(view, 0, null, getResources().getInteger(vk.h.anim_speed_xxxfast));
        }
    }

    protected boolean l0() {
        return true;
    }

    protected void o0() {
        this.myPlansManager.l(this.detailModel.getNonBookableItem(), this.friendSelectorAdapter.E0());
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        s.z(getArguments() != null, "Arguments can't be null , please ensure that your are using ChangePartyFragment.newInstance");
        s.z(getArguments().containsKey(KEY_NON_BOOKABLE), "Arguments must contains KEY_NON_BOOKABLE , please ensure that your are using ChangePartyFragment.newInstance");
        s.z(getActivity() instanceof a, "The parent activity must implements ChangePartyActions");
        a aVarRequireActivity = requireActivity();
        this.actions = aVarRequireActivity;
        aVarRequireActivity.setTitle(m.a(getString(k.change_party_snowball_title)));
        MdxApplication applicationContext = requireActivity().getApplicationContext();
        this.mdxApplication = applicationContext;
        this.myPlansManager = applicationContext.s().a();
        this.detailModel = (DetailViewModel) getArguments().getSerializable(KEY_NON_BOOKABLE);
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData();
        this.friendSelectorAdapter.G0(PartyMemberModel.c(this.detailModel.getPartyMembers(), userMinimumProfile.getXid(), l0()), PartyMemberModel.c(this.detailModel.filterFamilyAndFriends(), userMinimumProfile.getXid(), l0()));
        this.stickyHeadersItemDecoration.setTopView(requireActivity().findViewById(vk.g.toolbar_container));
        this.actions.A0(this.recyclerView, 2);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        if (i != 1000 || i2 != -1 || (extras = intent.getExtras()) == null || extras.getSerializable(AddAGuestActivity.EXTRA_FRIEND) == null) {
            return;
        }
        this.hasNewAddedGuest = true;
        p0((Profile) extras.getSerializable(AddAGuestActivity.EXTRA_FRIEND));
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(i.fragment_change_party, viewGroup, false);
        this.btnChangeParty = (FrameLayout) viewInflate.findViewById(vk.g.container_btn_change_party_continue);
        this.recyclerView = viewInflate.findViewById(vk.g.scrollable_child);
        this.loader = viewInflate.findViewById(vk.g.loading_change_party);
        h hVarD = com.disney.wdpro.android.mdx.utils.snowball.a.d(getResources());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireActivity());
        linearLayoutManager.setOrientation(1);
        com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail.adapters.b bVarJ0 = j0(hVarD, linearLayoutManager);
        this.friendSelectorAdapter = bVarJ0;
        this.stickyHeadersItemDecoration = new zl.c(bVarJ0);
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.recyclerView.setItemAnimator(this.friendSelectorAdapter.m0());
        this.recyclerView.setAdapter(this.friendSelectorAdapter);
        this.recyclerView.addItemDecoration(this.stickyHeadersItemDecoration);
        Button button = (Button) viewInflate.findViewById(vk.g.btn_change_party_continue);
        button.setText(m.a(getString(k.change_party_cta)));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$0(view);
            }
        });
        return viewInflate;
    }

    protected void p0(Profile profile) {
        this.friendSelectorAdapter.D0(PartyMemberModel.r(profile, ((UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData()).getXid(), l0()));
        this.recyclerView.smoothScrollToPosition(0);
    }

    @Subscribe
    public void q0(com.disney.wdpro.android.mdx.business.my_plan.e.d dVar) {
        this.loader.setVisibility(8);
        k0(this.btnChangeParty, true);
        if (dVar.isSuccess()) {
            this.actions.n(this.friendSelectorAdapter.E0(), this.hasNewAddedGuest);
        } else {
            showErrorBannerMessage();
        }
    }
}
