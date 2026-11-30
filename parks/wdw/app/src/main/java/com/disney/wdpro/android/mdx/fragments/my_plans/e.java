package com.disney.wdpro.android.mdx.fragments.my_plans;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.android.mdx.fragments.g;
import com.disney.wdpro.android.mdx.models.DetailViewModel;
import com.disney.wdpro.android.mdx.models.my_plan.GuestEnteredItem;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCachePlanParams;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.j;
import com.google.common.base.s;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import com.squareup.otto.Subscribe;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executors;
import javax.inject.Inject;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public class e extends g {
    private static final String NOTE_PLAN_ID = "planId";
    private View detailButtonsContainer;
    private GuestEnteredItem guestEnteredItem;

    @Inject
    ItineraryCacheApiClient itineraryCacheApiClient;
    private int partySize;
    private String planId;
    private View removePlanContainer;
    private View removePlanLoader;

    public class a extends j {
        public a() {
        }

        public NavigationEntry getNavigationEntry() {
            com.disney.wdpro.android.mdx.utils.snowball.a.i(e.this.detailButtonsContainer, ((g) e.this).ctaSection, e.this.removePlanContainer);
            e.this.u1("DeleteNoteGoBack");
            return null;
        }

        public int iconStringResource() {
            return k.icon_return_arrow;
        }

        public int textResource() {
            return k.non_bookable_cancel_cta_no;
        }
    }

    public class b extends j {
        public b() {
        }

        public NavigationEntry getNavigationEntry() {
            e.this.removePlanContainer.setVisibility(8);
            e.this.t1(true);
            e.this.r1();
            e.this.u1("DeleteNoteConfirm");
            return null;
        }

        public int iconStringResource() {
            return k.icon_checkmark;
        }

        public int textResource() {
            return k.non_bookable_cancel_cta_yes;
        }
    }

    public class c extends j {
        public c() {
        }

        public NavigationEntry getNavigationEntry() {
            com.disney.wdpro.android.mdx.utils.snowball.a.j(e.this.detailButtonsContainer, ((g) e.this).ctaSection, e.this.removePlanContainer);
            e.this.u1("DeleteNote");
            return null;
        }

        public int iconStringResource() {
            return k.icon_close_button;
        }

        public int textResource() {
            return k.detail_note_delete;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface d {
        void a(GuestEnteredItem guestEnteredItem);
    }

    private DetailViewModel f1(com.disney.wdpro.android.mdx.business.my_plan.e.a aVar) {
        DetailViewModel.Builder builder = new DetailViewModel.Builder();
        builder.setName(this.guestEnteredItem.getName()).setDescription(this.guestEnteredItem.getDescription()).setPartyMembers(aVar.d()).setFriendAndFamilyList(aVar.c()).setStartDateTime(this.guestEnteredItem.getStartDateTime()).setLocation(this.guestEnteredItem.getLocation()).setNonBookableItem(this.guestEnteredItem);
        if (aVar.d() != null) {
            this.partySize = aVar.d().size();
        }
        if (this.guestEnteredItem.getStartDateTime() != null) {
            builder.addCardExtraDetailItems(new DetailViewModel.ExtraDetailItem(k.detail_note_time, this.time.D().format(this.guestEnteredItem.getStartDateTime())));
        }
        return builder.build();
    }

    private GuestEnteredItem g1(String str) {
        try {
            return (GuestEnteredItem) wl.a.d().apply(this.itineraryCacheApiClient.retrieveItineraryItemById(new ItineraryCachePlanParams.Builder(str, ItineraryType.PERSONAL_SCHEDULE_ITINERARY_TYPE).withServiceCallSource(ItineraryServiceCallSource.DASHBOARD).withDestinationCode(DestinationCode.WDW).build()));
        } catch (Throwable unused) {
            return null;
        }
    }

    private void i1(boolean z, int i) {
        if (z) {
            this.detailActions.m0(i, this.guestEnteredItem.getId());
        } else {
            t1(false);
            showErrorBannerMessage();
        }
    }

    private boolean j1() {
        GuestEnteredItem guestEnteredItem;
        return ((com.disney.wdpro.commons.f) this).authenticationManager.isUserAuthenticated() && (guestEnteredItem = this.guestEnteredItem) != null && guestEnteredItem.belongsTo(((UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData()).getXid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l1(GuestEnteredItem guestEnteredItem) {
        if (isAdded()) {
            if (guestEnteredItem == null) {
                showLoading(false);
                showErrorBannerMessage();
            } else {
                this.guestEnteredItem = guestEnteredItem;
                this.myPlansManager.k(guestEnteredItem, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m1(String str, final d dVar) {
        final GuestEnteredItem guestEnteredItemG1 = g1(str);
        if (getActivity() != null) {
            getActivity().runOnUiThread(new Runnable() { // from class: com.disney.wdpro.android.mdx.fragments.my_plans.d
                @Override // java.lang.Runnable
                public final void run() {
                    dVar.a(guestEnteredItemG1);
                }
            });
        }
    }

    public static e n1(String str) {
        e eVar = new e();
        Bundle bundle = new Bundle();
        bundle.putString(NOTE_PLAN_ID, str);
        eVar.setArguments(bundle);
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r1() {
        if (j1()) {
            this.myPlansManager.o(this.guestEnteredItem);
            return;
        }
        if (this.guestEnteredItem.getGuests() == null) {
            showErrorBannerMessage();
            t1(false);
        } else {
            List<Friend> guests = this.guestEnteredItem.getGuests();
            guests.remove((Friend) g0.q(guests).k(Friend.getFilterByIdPredicate(q1.l(new String[]{((UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData()).getXid()}))).o().h());
            this.myPlansManager.l(this.guestEnteredItem, (List) null);
        }
    }

    private void s1(final String str, final d dVar) {
        Executors.newSingleThreadExecutor().submit(new Runnable() { // from class: com.disney.wdpro.android.mdx.fragments.my_plans.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.m1(str, dVar);
            }
        });
    }

    private void showLoading(boolean z) {
        LinearLayout linearLayout = this.loaderDetailInfo;
        if (linearLayout != null) {
            linearLayout.setVisibility(z ? 0 : 8);
        }
        View view = this.detailContent;
        if (view != null) {
            view.setVisibility(z ? 8 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t1(boolean z) {
        if (z) {
            this.removePlanLoader.setVisibility(0);
            this.removePlanContainer.setVisibility(8);
        } else {
            this.removePlanLoader.setVisibility(8);
            this.removePlanContainer.setVisibility(0);
            com.disney.wdpro.android.mdx.utils.snowball.a.i(this.detailButtonsContainer, this.ctaSection, this.removePlanContainer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u1(String str) {
        HashMap map = new HashMap();
        map.put(AnalyticsContextDataConstants.LINK_CATEGORY, "MyPlans");
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b(str, map);
    }

    private void v1() {
        HashMap map = new HashMap();
        map.put(AnalyticsContextDataConstants.PARTY_SIZE, String.valueOf(this.partySize));
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d("tools/myplans/note/detail", getClass().getSimpleName(), map);
    }

    @Override // com.disney.wdpro.android.mdx.fragments.g
    protected void U0() {
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Subscribe
    public void o1(com.disney.wdpro.android.mdx.business.my_plan.e.c cVar) {
        i1(cVar.isSuccess(), 603);
    }

    @Override // com.disney.wdpro.android.mdx.fragments.g
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        showLoading(true);
        s1(this.planId, new d() { // from class: com.disney.wdpro.android.mdx.fragments.my_plans.b
            @Override // com.disney.wdpro.android.mdx.fragments.my_plans.e.d
            public final void a(GuestEnteredItem guestEnteredItem) {
                this.a.l1(guestEnteredItem);
            }
        });
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        s.e(arguments != null && arguments.containsKey(NOTE_PLAN_ID), "No NotePlanId found, please send the ItineraryItem by using the NoteDetailFragment.newInstance(planId)");
        this.planId = arguments.getString(NOTE_PLAN_ID);
    }

    @Override // com.disney.wdpro.android.mdx.fragments.g
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        viewOnCreateView.findViewById(vk.g.sb_detail_party_manage_button).setVisibility(8);
        this.detailContent.setVisibility(8);
        this.removePlanLoader = viewOnCreateView.findViewById(vk.g.sb_cancel_loader_container);
        this.detailButtonsContainer = viewOnCreateView.findViewById(vk.g.detail_cta_buttons);
        this.removePlanContainer = viewOnCreateView.findViewById(vk.g.remove_confirm_container);
        this.imageAttraction.setVisibility(8);
        this.accessibilityExpandableContainer.setVisibility(8);
        Q0(q1.l(new j[]{new c()}));
        R0(q1.l(new j[]{new a(), new b()}), (CTASection) viewOnCreateView.findViewById(vk.g.cta_remove_plan_buttons));
        return viewOnCreateView;
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
        u1("Dismiss");
    }

    @Subscribe
    public void p1(com.disney.wdpro.android.mdx.business.my_plan.e.d dVar) {
        i1(dVar.isSuccess(), 602);
    }

    @Subscribe
    public void q1(com.disney.wdpro.android.mdx.business.my_plan.e.b bVar) {
        this.loaderDetailInfo.setVisibility(8);
        if (!bVar.isSuccess()) {
            showErrorBannerMessage();
            return;
        }
        this.detailContent.setVisibility(0);
        T0(k.label_no_reservation);
        S0(f1((com.disney.wdpro.android.mdx.business.my_plan.e.a) bVar.getPayload()), true);
        v1();
    }

    @Override // com.disney.wdpro.android.mdx.fragments.g
    protected boolean w0() {
        return true;
    }
}
