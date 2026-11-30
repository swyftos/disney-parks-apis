package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.FacilityDiscount;
import com.disney.wdpro.facility.model.FacilityPolicy;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.i2;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.support.widget.ExpandableView;
import java.util.List;
import javax.inject.Inject;
import yo.DiscountsItem;

/* JADX INFO: loaded from: classes3.dex */
public class x implements com.disney.wdpro.commons.adapter.c<a, DiscountsItem> {
    private static final String EXPANDABLE_VIEW_ANNUAL_PASS_TYPE = "ANNUAL_PASS";
    private final Context context;
    private final qo.c facilityUIAnalyticsTracker;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    public class a extends RecyclerView.g0 {
        ExpandableView expandableView;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(m2.finderitem_row_accessibility_info, viewGroup, false));
            this.expandableView = ((RecyclerView.g0) this).itemView;
        }
    }

    @Inject
    public x(Context context, qo.c cVar, com.disney.wdpro.commons.utils.l lVar) {
        this.context = context;
        this.facilityUIAnalyticsTracker = cVar;
        this.glueTextUtil = lVar;
    }

    private void b(ViewGroup viewGroup, FacilityDiscount.FacilityDiscountPercentage facilityDiscountPercentage, String str, boolean z, LayoutInflater layoutInflater, Typeface typeface, Typeface typeface2) {
        View viewInflate = layoutInflater.inflate(m2.finder_detail_facility_discounts_list_item, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(k2.finder_detail_facility_discount_title);
        TextView textView2 = (TextView) viewInflate.findViewById(k2.finder_detail_facility_discount_description);
        TextView textView3 = (TextView) viewInflate.findViewById(k2.finder_detail_facility_discount_percentage);
        if (z) {
            textView.setVisibility(0);
            textView.setText(str);
            textView.setTypeface(typeface2);
        }
        textView2.setText(facilityDiscountPercentage.getDiscountDescription());
        textView2.setTypeface(typeface);
        textView3.setText(facilityDiscountPercentage.getPercentage());
        textView3.setTypeface(typeface);
        viewGroup.addView(viewInflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(gp.x xVar, ExpandableView expandableView, boolean z) {
        this.facilityUIAnalyticsTracker.b(z ? "AnnualPassholderDiscounts_Expand" : "AnnualPassholderDiscounts_Collapse", new qo.g(xVar));
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, DiscountsItem discountsItem) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        com.disney.wdpro.facilityui.fragments.detail.p pVarM = discountsItem.getFinderDetailViewModel().m();
        List<FacilityDiscount> listC = pVarM.c();
        List<FacilityPolicy> listD = pVarM.d();
        View viewInflate = layoutInflaterFrom.inflate(m2.finder_detail_facility_discounts_details, (ViewGroup) aVar.expandableView, false);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(k2.finder_detail_facility_discounts_list);
        TextView textView = (TextView) viewInflate.findViewById(k2.finder_detail_facility_discounts_policies);
        Typeface typefaceG = com.disney.wdpro.support.font.a.g(this.context);
        Typeface typefaceD = com.disney.wdpro.support.font.a.d(this.context);
        Typeface typefaceE = com.disney.wdpro.support.font.a.e(this.context);
        String str = "";
        for (FacilityDiscount facilityDiscount : listC) {
            for (FacilityDiscount.FacilityDiscountPercentage facilityDiscountPercentage : facilityDiscount.getDiscounts()) {
                boolean z = (listC.isEmpty() || TextUtils.equals(str, facilityDiscount.getTitle())) ? false : true;
                String title = facilityDiscount.getTitle();
                b(linearLayout, facilityDiscountPercentage, title, z, layoutInflaterFrom, typefaceG, typefaceD);
                str = title;
            }
        }
        if (!listD.isEmpty()) {
            textView.setText(com.google.common.base.l.k("\n\\u2022").l().f(com.google.common.collect.k1.t(listD, new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.v
                public final Object apply(Object obj) {
                    return ((FacilityPolicy) obj).getText();
                }
            })));
        }
        textView.setTypeface(typefaceE);
        aVar.expandableView.setTagString(EXPANDABLE_VIEW_ANNUAL_PASS_TYPE);
        aVar.expandableView.p(this.glueTextUtil.c(this.context.getString(o2.cb_facet_category_annual_passholder_type)), i2.ic_det_arrow_down_blue, i2.ic_det_arrow_up_blue, androidx.core.content.a.getColor(this.context, g2.disney_blue), viewInflate, new i80.a(aVar.expandableView));
        final gp.x xVarG = pVarM.g();
        aVar.expandableView.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.w
            public final void a(ExpandableView expandableView, boolean z2) {
                this.a.c(xVarG, expandableView, z2);
            }
        });
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
