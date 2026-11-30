package com.disney.wdpro.android.mdx.fragments;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.android.mdx.models.DetailViewModel;
import com.disney.wdpro.android.mdx.views.ScrollViewMdx;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.views.CTASection;
import com.google.common.collect.a1;
import com.google.common.collect.i3;
import com.google.common.collect.q1;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
@Instrumented
public abstract class g extends com.disney.wdpro.commons.f {
    private static final int ANIM_ROTATION_SPEED = 700;
    private static final String BLANK_EMPTY_SPACE = " ";
    private static final float FINAL_ROTATION = 90.0f;
    private static final float INITIAL_ROTATION = 0.0f;
    private static final String LONG_DAY = "EEE,";
    private static final String MONTH_DAY_YEAR = "MMM d, yyyy";
    protected View accessibilityExpandableContainer;
    protected ScrollViewMdx containerScrollView;
    protected CTASection ctaSection;
    private com.disney.wdpro.support.widget.l defaultFacilityRoundedAvatar;
    protected b detailActions;
    protected View detailContent;
    protected DetailViewModel detailViewModel;

    @Inject
    protected com.disney.wdpro.facilityui.manager.k facetCategoryConfig;
    protected ImageView imageAttraction;
    protected LinearLayout loaderDetailInfo;

    @Inject
    protected com.disney.wdpro.android.mdx.business.my_plan.e myPlansManager;
    protected com.disney.wdpro.aligator.c navigator;
    private View partyManageButton;

    @Inject
    protected com.disney.wdpro.commons.x time;

    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            g.this.containerScrollView.fullScroll(RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public interface b {
        void E(gp.x xVar);

        void k0(DetailViewModel detailViewModel);

        void m0(int i, String str);

        void setTitle(CharSequence charSequence);
    }

    private String B0(Date date) {
        if (this.time.L(date.getTime())) {
            return com.disney.wdpro.commons.utils.m.a(getString(vk.k.date_today));
        }
        return E0(date) ? com.disney.wdpro.commons.utils.m.a(getString(vk.k.date_tomorrow)) : this.time.h(date, LONG_DAY);
    }

    private void C0() {
        this.partyManageButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.K0(view);
            }
        });
        RecyclerView recyclerViewFindViewById = getView().findViewById(vk.g.sb_detail_party_manage_carousel);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        recyclerViewFindViewById.addItemDecoration(new com.disney.wdpro.reservations_linking_ui.view.b((int) getResources().getDimension(vk.d.margin_normal)));
        if (com.disney.wdpro.commons.utils.d.a(this.detailViewModel.getPartyMembers())) {
            showErrorBannerMessage();
            return;
        }
        recyclerViewFindViewById.setAdapter(new com.disney.wdpro.android.mdx.views.carousel_party_list.a(getContext(), A0()));
        int size = this.detailViewModel.getPartyMembers().size();
        TextView textView = (TextView) getView().findViewById(vk.g.sb_detail_party_manage_header_count);
        textView.setText(getString(vk.k.non_bookable_party_size, new Object[]{Integer.valueOf(size)}));
        com.disney.wdpro.support.util.b.e(textView, vk.j.accessible_detail_party_size, size);
    }

    private boolean E0(Date date) {
        Calendar calendarI = this.time.i();
        calendarI.add(5, 1);
        return this.time.J(date.getTime(), calendarI.getTime().getTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ gp.a F0(FacilityFacet facilityFacet) {
        gp.a aVarH = this.facetCategoryConfig.h(facilityFacet.getFacetId());
        if (aVarH != null) {
            aVarH.setDisplayString(facilityFacet.getValue());
        }
        return aVarH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ gp.a G0(FacilityFacet facilityFacet) {
        gp.a aVarH = this.facetCategoryConfig.h(facilityFacet.getFacetId());
        if (aVarH != null) {
            aVarH.setDisplayString(facilityFacet.getValue());
        }
        return aVarH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K0(View view) {
        this.detailActions.k0(this.detailViewModel);
        U0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0(com.disney.wdpro.support.views.j jVar) {
        this.navigator.o(jVar.getNavigationEntry());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M0(View view, View view2, View view3) {
        if (view.getVisibility() == 0) {
            q0(view, view2);
        } else {
            O0(view, view2);
        }
    }

    private void O0(View view, View view2) {
        view.setVisibility(0);
        com.disney.wdpro.support.util.e.r(view, requireActivity());
        com.disney.wdpro.support.util.e.p(view2, INITIAL_ROTATION, FINAL_ROTATION, 700, new a());
    }

    private void P0(DetailViewModel detailViewModel) {
        g gVar;
        a1<String, List<gp.a>> accessibilityDetailList = detailViewModel.getAccessibilityDetailList();
        if (accessibilityDetailList != null) {
            String strA = com.disney.wdpro.commons.utils.m.a(getString(vk.k.sb_detail_party_accessibility_title));
            gVar = this;
            gVar.r0(strA, (List) accessibilityDetailList.get(strA), null, vk.g.sb_detail_party_accessibility_info_container, vk.i.finder_detail_guest_policies_accessibility_list_item);
            String strA2 = com.disney.wdpro.commons.utils.m.a(gVar.getString(vk.k.sb_detail_party_interests_title));
            gVar.r0(strA2, (List) accessibilityDetailList.get(strA2), "·", vk.g.sb_detail_party_accessibility_interest_info_container, vk.i.finder_detail_guest_policies_accessibility_list_item);
        } else {
            gVar = this;
        }
        if (detailViewModel.hasHealthConcerns()) {
            gVar.getView().findViewById(vk.g.sb_detail_party_accessibility_warning_title).setVisibility(0);
            TextView textView = (TextView) gVar.getView().findViewById(vk.g.sb_detail_party_accessibility_warning_description);
            textView.setVisibility(0);
            textView.setText(gVar.getContext() != null ? com.disney.wdpro.commons.utils.m.a(gVar.getContext().getString(detailViewModel.getPhysicalConsiderationDescriptionId())) : "");
        }
    }

    public static /* synthetic */ com.disney.wdpro.android.mdx.views.carousel_party_list.b h0(Profile profile) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(profile.getFirstName())) {
            sb.append(profile.getFirstName());
        }
        if (!TextUtils.isEmpty(profile.getMiddleName())) {
            sb.append(" ");
            sb.append(profile.getMiddleName());
        }
        if (!TextUtils.isEmpty(profile.getLastName())) {
            sb.append(" ");
            sb.append(profile.getLastName());
        }
        return new com.disney.wdpro.android.mdx.views.carousel_party_list.b(sb.toString(), profile.getAvatar() != null ? profile.getAvatar().getImageAvatar() : null);
    }

    private void q0(View view, View view2) {
        com.disney.wdpro.support.util.e.s(view, requireActivity(), 700);
        com.disney.wdpro.support.util.e.o(view2, FINAL_ROTATION, INITIAL_ROTATION, 700);
    }

    private void r0(String str, List<gp.a> list, String str2, int i, int i2) {
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        LinearLayout linearLayout = (LinearLayout) getView().findViewById(i);
        TextView textViewU0 = u0(str);
        linearLayout.addView(textViewU0);
        textViewU0.setTextAppearance(vk.l.TWDCFont_Light_B2_D_Bold);
        for (gp.a aVar : list) {
            View viewInflate = layoutInflater.inflate(i2, (ViewGroup) linearLayout, false);
            TextView textView = (TextView) viewInflate.findViewById(vk.g.finder_detail_guest_policies_icon);
            TextView textView2 = (TextView) viewInflate.findViewById(vk.g.finder_detail_bullet_text);
            if (str2 != null) {
                textView.setText(str2);
            } else {
                textView.setText(aVar.getIconResourceId());
            }
            textView.setTextColor(androidx.core.content.a.getColor(getContext(), vk.c.text_dark_blue));
            textView.setTypeface(l4.h.h(getContext(), vk.f.peptasia), vk.l.Peptasia_DetailHeader);
            textView2.setText(aVar.getDisplayString());
            linearLayout.addView(viewInflate);
        }
    }

    private View s0(DetailViewModel.ExtraDetailItem extraDetailItem, int i) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(vk.g.sb_detail_field_title);
        TextView textView2 = (TextView) viewInflate.findViewById(vk.g.sb_detail_field_value);
        textView.setText(com.disney.wdpro.commons.utils.m.a(getString(extraDetailItem.getTitle())));
        textView2.setText(extraDetailItem.getValue());
        return viewInflate;
    }

    protected List<com.disney.wdpro.android.mdx.views.carousel_party_list.b> A0() {
        return !com.disney.wdpro.commons.utils.d.a(this.detailViewModel.getPartyMembers()) ? com.google.common.collect.g0.q(this.detailViewModel.getPartyMembers()).y(new com.google.common.base.k() { // from class: com.disney.wdpro.android.mdx.fragments.f
            public final Object apply(Object obj) {
                return g.h0((Profile) obj);
            }
        }).u() : q1.i();
    }

    protected boolean D0(gp.j.a aVar, List<FacilityFacet> list) {
        String strJ = this.facetCategoryConfig.j(aVar);
        if (!list.isEmpty() && !com.google.common.base.y.b(strJ)) {
            Iterator<FacilityFacet> it = list.iterator();
            while (it.hasNext()) {
                if (strJ.equals(it.next().getFacetId())) {
                    return true;
                }
            }
        }
        return false;
    }

    protected void Q0(List<com.disney.wdpro.support.views.j> list) {
        R0(list, this.ctaSection);
    }

    protected void R0(List<com.disney.wdpro.support.views.j> list, CTASection cTASection) {
        if (com.disney.wdpro.commons.utils.d.a(list)) {
            cTASection.setVisibility(8);
        } else {
            cTASection.setVisibility(0);
        }
        cTASection.setUpCTAs(list);
        cTASection.setCtaListener(new CTASection.c() { // from class: com.disney.wdpro.android.mdx.fragments.d
            public final void onCallToActionClicked(com.disney.wdpro.support.views.j jVar) {
                this.a.L0(jVar);
            }
        });
    }

    protected void S0(DetailViewModel detailViewModel, boolean z) {
        this.detailViewModel = detailViewModel;
        View view = getView();
        if (detailViewModel.getStartDateTime() != null) {
            TextView textView = (TextView) view.findViewById(vk.g.detail_date_header_day);
            TextView textView2 = (TextView) view.findViewById(vk.g.detail_date_header_date);
            textView.setText(B0(detailViewModel.getStartDateTime()));
            textView2.setText(" " + this.time.b(MONTH_DAY_YEAR).format(detailViewModel.getStartDateTime()));
            getView().findViewById(vk.g.detail_date_header_container).setContentDescription(this.time.o().format(detailViewModel.getStartDateTime()));
        }
        TextView textView3 = (TextView) view.findViewById(vk.g.sb_attraction_park);
        TextView textView4 = (TextView) view.findViewById(vk.g.sb_itinerary_name);
        TextView textView5 = (TextView) view.findViewById(vk.g.sb_attraction_land);
        textView3.setText(detailViewModel.getLocation());
        textView4.setText(detailViewModel.getName());
        if (!com.google.common.base.y.b(detailViewModel.getLandName())) {
            textView5.setVisibility(0);
            textView5.setText(detailViewModel.getLandName());
        }
        if (!com.google.common.base.y.b(detailViewModel.getDescription())) {
            TextView textView6 = (TextView) view.findViewById(vk.g.txt_entity_description);
            textView6.setVisibility(0);
            textView6.setText(detailViewModel.getDescription());
        }
        Drawable lVar = new com.disney.wdpro.support.widget.l(BitmapFactoryInstrumentation.decodeResource(getResources(), vk.e.ic_avatar_default_square));
        this.defaultFacilityRoundedAvatar = lVar;
        this.imageAttraction.setImageDrawable(lVar);
        Picasso.get().load(detailViewModel.getSmallThumbUrl()).transform(com.disney.wdpro.android.mdx.utils.snowball.a.c()).placeholder(this.defaultFacilityRoundedAvatar).into(this.imageAttraction);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(vk.g.detail_card_attributes_container);
        linearLayout.removeAllViews();
        if (detailViewModel.getCardExtraDetailItems() != null) {
            i3 i3VarJ = detailViewModel.getCardExtraDetailItems().j();
            while (i3VarJ.hasNext()) {
                DetailViewModel.ExtraDetailItem extraDetailItem = (DetailViewModel.ExtraDetailItem) i3VarJ.next();
                if (extraDetailItem.getIsSeparator()) {
                    linearLayout.addView(LayoutInflater.from(getContext()).inflate(vk.i.link_resort_reservation_details_line_separator, (ViewGroup) this.containerScrollView, false));
                } else if (!TextUtils.isEmpty(extraDetailItem.getValue())) {
                    linearLayout.addView(s0(extraDetailItem, vk.i.sb_item_card_items_extras));
                }
            }
        }
        if (detailViewModel.getExtraDetailItems() != null) {
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(vk.g.detail_card_facets_container);
            linearLayout2.removeAllViews();
            i3 i3VarJ2 = detailViewModel.getExtraDetailItems().j();
            while (i3VarJ2.hasNext()) {
                linearLayout2.addView(s0((DetailViewModel.ExtraDetailItem) i3VarJ2.next(), vk.i.sb_detail_extra_item));
            }
        }
        if (z) {
            C0();
        }
        P0(detailViewModel);
        final View viewFindViewById = getView().findViewById(vk.g.sb_detail_party_accessibility_container);
        final View viewFindViewById2 = getView().findViewById(vk.g.sb_detail_party_acc_arrow);
        View viewFindViewById3 = getView().findViewById(vk.g.sb_detail_party_accessibility_btn);
        if (viewFindViewById3 != null) {
            com.disney.wdpro.support.util.b.h(viewFindViewById3, com.disney.wdpro.commons.utils.m.a(getString(vk.k.sb_detail_party_accessibility)));
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.a.M0(viewFindViewById, viewFindViewById2, view2);
                }
            });
        }
    }

    protected void T0(int i) {
        ((TextView) getView().findViewById(vk.g.txt_not_a_reservation)).setText(com.disney.wdpro.commons.utils.m.a(getString(i)));
    }

    protected abstract void U0();

    protected int getLayoutId() {
        return vk.i.fragment_my_plans_detail_screen;
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        com.google.common.base.s.z(getActivity() instanceof b, "The parent activity should implement DetailActions");
        this.navigator = new com.disney.wdpro.aligator.c(requireActivity(), bundle);
        this.detailActions = requireActivity();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(getLayoutId(), viewGroup, false);
        this.detailContent = viewInflate.findViewById(vk.g.containerDetails);
        this.imageAttraction = (ImageView) viewInflate.findViewById(vk.g.itinerary_main_image);
        ((Button) viewInflate.findViewById(vk.g.btn_detail_view)).setText(com.disney.wdpro.commons.utils.m.a(getString(vk.k.dine_reservation_cta_save)));
        this.accessibilityExpandableContainer = viewInflate.findViewById(vk.g.container_accessibility_expandable);
        this.loaderDetailInfo = (LinearLayout) viewInflate.findViewById(vk.g.loading_detail_info);
        this.ctaSection = viewInflate.findViewById(vk.g.cta_detail_buttons);
        this.containerScrollView = (ScrollViewMdx) viewInflate.findViewById(vk.g.sb_non_bookable_detail_scrollview);
        this.partyManageButton = viewInflate.findViewById(vk.g.sb_detail_party_manage_button);
        View viewFindViewById = viewInflate.findViewById(vk.g.not_reservation_message);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(w0() ? 0 : 8);
        }
        com.disney.wdpro.support.util.b.h(this.partyManageButton, com.disney.wdpro.commons.utils.m.a(getString(vk.k.non_bookable_change_party_cta)));
        return viewInflate;
    }

    protected void p0(int i, String str, DetailViewModel.Builder builder) {
        if (str != null) {
            builder.addExtraDetailItems(new DetailViewModel.ExtraDetailItem(i, str));
        }
    }

    protected void showErrorBannerMessage() {
        this.loaderDetailInfo.setVisibility(8);
        Banner.b bVar = new Banner.b(com.disney.wdpro.commons.utils.m.a(getString(vk.k.common_error_message)), getClass().getSimpleName(), requireActivity());
        bVar.g().w(Banner.a.MESSAGE);
        Banner.showBanner(bVar, getFragmentManager(), getClass().getSimpleName());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showMap() {
        this.detailActions.E(this.detailViewModel.getFacility());
    }

    protected String t0(gp.j.a aVar, List<FacilityFacet> list, boolean z) {
        List listFilterByCategory = FacilityFacet.filterByCategory(list, this.facetCategoryConfig.j(aVar));
        if (com.disney.wdpro.commons.utils.d.a(listFilterByCategory)) {
            return null;
        }
        return DetailViewModel.facetsToString(listFilterByCategory, z);
    }

    public TextView u0(String str) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, getResources().getDimensionPixelSize(vk.d.margin_small), 0, getResources().getDimensionPixelSize(vk.d.margin_xxsmall));
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    protected void v0(List<FacilityFacet> list, DetailViewModel.Builder builder) {
        List listFilterByCategory = FacilityFacet.filterByCategory(list, this.facetCategoryConfig.j(gp.j.a.ACCESSIBILITY_PHYSICAL_CON));
        if (com.disney.wdpro.commons.utils.d.a(listFilterByCategory)) {
            return;
        }
        if (!FacilityFacet.filterById(listFilterByCategory, this.facetCategoryConfig.j(gp.j.a.HEALTH_CONCERNS)).isEmpty()) {
            builder.setHealthConcerns(true);
            builder.setPhysicalConsiderationDescription(vk.k.physical_considerations_health_advisory);
        } else {
            if (FacilityFacet.filterById(listFilterByCategory, this.facetCategoryConfig.j(gp.j.a.EXPECTANT_MOTHERS)).isEmpty()) {
                return;
            }
            builder.setHealthConcerns(true);
            builder.setPhysicalConsiderationDescription(vk.k.physical_considerations_expecting_mother);
        }
    }

    protected abstract boolean w0();

    protected List<gp.a> x0(List<FacilityFacet> list, gp.j.a... aVarArr) {
        ArrayList arrayListI = q1.i();
        for (gp.j.a aVar : aVarArr) {
            arrayListI.addAll(FacilityFacet.filterByCategory(list, this.facetCategoryConfig.j(aVar)));
        }
        return com.google.common.collect.g0.q(arrayListI).y(new com.google.common.base.k() { // from class: com.disney.wdpro.android.mdx.fragments.c
            public final Object apply(Object obj) {
                return this.a.F0((FacilityFacet) obj);
            }
        }).k(com.google.common.base.u.j()).u();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map<String, String> y0(boolean z, boolean z2) {
        HashMap map = new HashMap();
        if (this.detailViewModel.getFacility() != null) {
            gp.x facility = this.detailViewModel.getFacility();
            map.put("onesourceid", facility.getId().split(";")[0]);
            map.put(AnalyticsContextDataConstants.PAGE_DETAIL_NAME, facility.getName());
            map.put("entity.type", getString(facility.getFacilityType().getTitle()));
            map.put("view.type", "Detail");
            if (z) {
                map.put(AnalyticsContextDataConstants.LINK_CATEGORY, "MyPlans");
            }
            if (z2) {
                map.put(AnalyticsContextDataConstants.PARTY_SIZE, this.detailViewModel.getPartyMembers() != null ? String.valueOf(this.detailViewModel.getPartyMembers().size()) : APCommerceConstants.STD_GST);
            }
        }
        return map;
    }

    protected List<gp.a> z0(List<FacilityFacet> list, String str) {
        ArrayList arrayListI = q1.i();
        arrayListI.addAll(FacilityFacet.filterByCategory(list, str));
        return com.google.common.collect.g0.q(arrayListI).y(new com.google.common.base.k() { // from class: com.disney.wdpro.android.mdx.fragments.a
            public final Object apply(Object obj) {
                return this.a.G0((FacilityFacet) obj);
            }
        }).k(com.google.common.base.u.j()).u();
    }
}
