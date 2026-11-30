package com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.android.mdx.contentprovider.model.constants.MDXFacilityType;
import com.disney.wdpro.android.mdx.models.DetailViewModel;
import com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem;
import com.disney.wdpro.android.mdx.models.my_plan.NonBookableItem;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.opp.dine.activity.OppDineActivity;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.j;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.common.base.s;
import com.google.common.base.t;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.squareup.otto.Subscribe;
import gp.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public class f extends com.disney.wdpro.android.mdx.fragments.g {
    private static final int ACCESSIBILITY_FOCUS_DELAY = 1300;
    private static final String FRIEND_LIST_UPDATED = "Updated_Party_Members";
    private static final String ITINERARY_ITEM = "item_id";
    private View detailButtonsContainer;
    private ItineraryItem nonBookableItem;
    private View removePlanContainer;
    private View removePlanLoader;
    private View removePlanTitle;

    @Inject
    protected Vendomatic vendomatic;

    public class a extends j {
        public a() {
        }

        public NavigationEntry getNavigationEntry() {
            if (((com.disney.wdpro.android.mdx.fragments.g) f.this).detailViewModel != null) {
                f fVar = f.this;
                ((com.disney.wdpro.commons.f) fVar).analyticsHelper.b("RemoveFromPlansBack", fVar.y0(true, false));
            }
            com.disney.wdpro.android.mdx.utils.snowball.a.i(f.this.detailButtonsContainer, ((com.disney.wdpro.android.mdx.fragments.g) f.this).ctaSection, f.this.removePlanContainer);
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
            if (((com.disney.wdpro.android.mdx.fragments.g) f.this).detailViewModel != null) {
                f fVar = f.this;
                ((com.disney.wdpro.commons.f) fVar).analyticsHelper.b("RemoveFromPlansCancel", fVar.y0(true, false));
            }
            f.this.removePlanContainer.setVisibility(8);
            f.this.C1(true);
            f.this.B1();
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
        private final com.disney.wdpro.analytics.k analyticsHelper;
        private final Context context;
        private final x finderItem;

        public c(x xVar, Context context, com.disney.wdpro.analytics.k kVar) {
            this.finderItem = xVar;
            this.context = context;
            this.analyticsHelper = kVar;
        }

        public String getIdentifier() {
            return "orderfood";
        }

        public NavigationEntry getNavigationEntry() {
            this.analyticsHelper.e("OrderFood", new Map.Entry[]{t1.m(AnalyticsContextDataConstants.LINK_CATEGORY, "Finder"), t1.m(AnalyticsContextDataConstants.PAGE_DETAIL_NAME, this.finderItem.getName()), t1.m("onesourceid", this.finderItem.getId().split(";")[0]), t1.m("entity.type", "Dining"), t1.m("view.type", "Detail")});
            return OppDineActivity.createIntentNavigationToMenuList(this.context, this.finderItem, new com.disney.wdpro.support.anim.f(), FinderDetailsActivity.class);
        }

        public int iconStringResource() {
            return k.icon_mobile_order_food;
        }

        public int textResource() {
            return k.begin_order;
        }
    }

    public class d extends j {
        public d() {
        }

        public NavigationEntry getNavigationEntry() {
            if (((com.disney.wdpro.android.mdx.fragments.g) f.this).detailViewModel != null) {
                f fVar = f.this;
                ((com.disney.wdpro.commons.f) fVar).analyticsHelper.b("RemoveFromPlans", fVar.y0(true, true));
            }
            com.disney.wdpro.android.mdx.utils.snowball.a.j(f.this.detailButtonsContainer, ((com.disney.wdpro.android.mdx.fragments.g) f.this).ctaSection, f.this.removePlanContainer);
            com.disney.wdpro.support.util.b.u(f.this.getContext()).A(f.this.removePlanTitle, 1300);
            return null;
        }

        public int iconStringResource() {
            return k.icon_close_button;
        }

        public int textResource() {
            return k.non_bookable_cancel_cta;
        }
    }

    public class e extends j {
        public e() {
        }

        public String getIdentifier() {
            return "findonmap";
        }

        public NavigationEntry getNavigationEntry() {
            if (((com.disney.wdpro.android.mdx.fragments.g) f.this).detailViewModel != null) {
                f fVar = f.this;
                ((com.disney.wdpro.commons.f) fVar).analyticsHelper.b("RemoveFromPlans", fVar.y0(true, false));
            }
            f.this.showMap();
            return null;
        }

        public int iconStringResource() {
            return k.icon_maps;
        }

        public int textResource() {
            return k.sb_cta_find_on_map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B1() {
        if (v1()) {
            this.myPlansManager.o(this.nonBookableItem);
            return;
        }
        if (this.nonBookableItem.getGuests() == null) {
            showErrorBannerMessage();
            C1(false);
        } else {
            List<Friend> guests = this.nonBookableItem.getGuests();
            guests.remove((Friend) g0.q(guests).k(Friend.getFilterByIdPredicate(q1.l(new String[]{((UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData()).getXid()}))).o().h());
            this.myPlansManager.l(this.nonBookableItem, (List) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C1(boolean z) {
        if (z) {
            this.removePlanLoader.setVisibility(0);
            this.removePlanContainer.setVisibility(8);
        } else {
            this.removePlanLoader.setVisibility(8);
            this.removePlanContainer.setVisibility(0);
            com.disney.wdpro.android.mdx.utils.snowball.a.i(this.detailButtonsContainer, this.ctaSection, this.removePlanContainer);
        }
    }

    public static /* synthetic */ boolean V0(List list, Profile profile) {
        return !list.contains(profile.getXid());
    }

    private DetailViewModel q1(com.disney.wdpro.android.mdx.business.my_plan.e.a aVar) {
        int size;
        DetailViewModel.Builder builder = new DetailViewModel.Builder();
        builder.setName(this.nonBookableItem.getName()).setStartDateTime(this.nonBookableItem.getStartDateTime()).setLocation(this.nonBookableItem.getLocation()).setNonBookableItem(this.nonBookableItem);
        if (aVar.b() != null) {
            builder.setFacility(aVar.b()).setSmallThumbUrl(aVar.b().getSmallImageUrl()).setLandName(aVar.b().getAncestorLand());
        }
        if (this.nonBookableItem.getStartDateTime() != null) {
            builder.addCardExtraDetailItems(new DetailViewModel.ExtraDetailItem(k.non_bookable_detail_screen_start_at, this.time.D().format(this.nonBookableItem.getStartDateTime())));
        }
        if (getArguments().containsKey(FRIEND_LIST_UPDATED)) {
            ArrayList<String> stringArrayList = getArguments().getStringArrayList(FRIEND_LIST_UPDATED);
            List<Profile> listT1 = t1(aVar, stringArrayList);
            size = listT1.size();
            builder.setPartyMembers(listT1).setFriendAndFamilyList(s1(aVar.c(), stringArrayList));
            requireActivity().setResult(600);
        } else {
            builder.setPartyMembers(aVar.d()).setFriendAndFamilyList(aVar.c());
            size = aVar.d() != null ? aVar.d().size() : 0;
        }
        if (size > 0) {
            builder.addCardExtraDetailItems(new DetailViewModel.ExtraDetailItem(k.non_bookable_detail_screen_plan_for_label, m.e(getString(k.non_bookable_detail_screen_plan_for_value), new Object[]{Integer.valueOf(size)})));
        }
        List<gp.a> listX0 = x0(aVar.a(), gp.j.a.ACCESSIBILITY_HEARING_VISUAL, gp.j.a.ACCESSIBILITY_MOBILITIES, gp.j.a.ACCESSIBILITY_SERVICE_ANIMALS);
        List<gp.a> listZ0 = z0(aVar.a(), getString(k.interests_facet));
        HashMap map = new HashMap();
        map.put(m.a(getString(k.sb_detail_party_accessibility_title)), listX0);
        map.put(m.a(getString(k.sb_detail_party_interests_title)), listZ0);
        builder.setAccessibilityDetailList(map);
        v0(aVar.a(), builder);
        p0(k.non_bookable_entertainment_type, t0(gp.j.a.ENTERTAINMENT_TYPE, aVar.a(), true), builder);
        p0(k.non_bookable_age, t0(gp.j.a.AGE, aVar.a(), false), builder);
        return builder.build();
    }

    private c r1(x xVar) {
        return new c(xVar, getContext(), ((com.disney.wdpro.commons.f) this).analyticsHelper);
    }

    private List<Profile> s1(List<Profile> list, final List<String> list2) {
        return g0.q(list).k(new t() { // from class: com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail.e
            public final boolean apply(Object obj) {
                return f.V0(list2, (Profile) obj);
            }
        }).u();
    }

    private List<Profile> t1(com.disney.wdpro.android.mdx.business.my_plan.e.a aVar, final List<String> list) {
        ArrayList arrayListI = q1.i();
        arrayListI.addAll(g0.q(aVar.d()).k(new t() { // from class: com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail.c
            public final boolean apply(Object obj) {
                return list.contains(((Profile) obj).getXid());
            }
        }).u());
        arrayListI.addAll(g0.q(aVar.c()).k(new t() { // from class: com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail.d
            public final boolean apply(Object obj) {
                return list.contains(((Profile) obj).getXid());
            }
        }).u());
        return arrayListI;
    }

    private void u1(boolean z, int i) {
        if (z) {
            this.detailActions.m0(i, this.nonBookableItem.getId());
            ((com.disney.wdpro.commons.f) this).analyticsHelper.d("tools/myplans/nonbookabledetails/cancel/confirmation", getClass().getSimpleName(), y0(false, false));
        } else {
            C1(false);
            showErrorBannerMessage();
        }
    }

    private boolean v1() {
        ItineraryItem itineraryItem;
        return ((com.disney.wdpro.commons.f) this).authenticationManager.isUserAuthenticated() && (itineraryItem = this.nonBookableItem) != null && itineraryItem.belongsTo(((UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData()).getXid());
    }

    public static f w1(NonBookableItem nonBookableItem) {
        f fVar = new f();
        Bundle bundle = new Bundle();
        bundle.putSerializable(ITINERARY_ITEM, nonBookableItem);
        fVar.setArguments(bundle);
        return fVar;
    }

    public static f x1(NonBookableItem nonBookableItem, List<String> list) {
        f fVarW1 = w1(nonBookableItem);
        fVarW1.getArguments().putStringArrayList(FRIEND_LIST_UPDATED, q1.j(list));
        return fVarW1;
    }

    @Subscribe
    public void A1(com.disney.wdpro.android.mdx.business.my_plan.e.b bVar) {
        this.loaderDetailInfo.setVisibility(8);
        if (!bVar.isSuccess()) {
            showErrorBannerMessage();
            return;
        }
        this.detailContent.setVisibility(0);
        DetailViewModel detailViewModelQ1 = q1((com.disney.wdpro.android.mdx.business.my_plan.e.a) bVar.getPayload());
        S0(detailViewModelQ1, true);
        ArrayList arrayListL = q1.l(new j[]{new d()});
        if (!D0(gp.j.a.HIDE_MAP, ((com.disney.wdpro.android.mdx.business.my_plan.e.a) bVar.getPayload()).a()) && detailViewModelQ1.getFacility() != null && detailViewModelQ1.getFacility().hasCoordinates()) {
            arrayListL.add(new e());
        }
        if (detailViewModelQ1.getFacility() != null && MDXFacilityType.DINING_MOBILE_ORDER.equals(detailViewModelQ1.getFacility().getFacilityType()) && this.vendomatic.isMobileOrderFeatureEnabled()) {
            arrayListL.add(0, r1(detailViewModelQ1.getFacility()));
        }
        Q0(arrayListL);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d("tools/myplans/nonbookabledetails", getClass().getSimpleName(), y0(false, true));
    }

    @Override // com.disney.wdpro.android.mdx.fragments.g
    protected void U0() {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b("ChangeParty", y0(true, false));
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.android.mdx.fragments.g
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.myPlansManager.k(this.nonBookableItem, false);
        this.detailActions.setTitle(null);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        s.e(arguments.containsKey(ITINERARY_ITEM), "Not ItineraryItem found, please send the ItineraryItem by using the NonBookableDetailFragment.newInstance(nonBookableItem)");
        this.nonBookableItem = (ItineraryItem) arguments.getSerializable(ITINERARY_ITEM);
    }

    @Override // com.disney.wdpro.android.mdx.fragments.g
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.detailContent.setVisibility(8);
        this.removePlanLoader = viewOnCreateView.findViewById(vk.g.sb_cancel_loader_container);
        this.detailButtonsContainer = viewOnCreateView.findViewById(vk.g.detail_cta_buttons);
        this.removePlanContainer = viewOnCreateView.findViewById(vk.g.remove_confirm_container);
        this.removePlanTitle = viewOnCreateView.findViewById(vk.g.cta_remove_plan_title);
        SnowballHeader snowballHeaderFindViewById = viewOnCreateView.findViewById(vk.g.detailHeader);
        snowballHeaderFindViewById.setVisibility(0);
        snowballHeaderFindViewById.setHeaderTitle(m.a(getResources().getString(k.event_reminder)));
        R0(q1.l(new j[]{new a(), new b()}), (CTASection) viewOnCreateView.findViewById(vk.g.cta_remove_plan_buttons));
        return viewOnCreateView;
    }

    @Override // com.disney.wdpro.android.mdx.fragments.g
    protected boolean w0() {
        return true;
    }

    @Subscribe
    public void y1(com.disney.wdpro.android.mdx.business.my_plan.e.c cVar) {
        u1(cVar.isSuccess(), 601);
    }

    @Subscribe
    public void z1(com.disney.wdpro.android.mdx.business.my_plan.e.d dVar) {
        u1(dVar.isSuccess(), 600);
    }
}
