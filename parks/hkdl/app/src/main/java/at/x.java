package at;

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
import com.disney.wdpro.support.widget.ExpandableView;
import ft.DiscountsItem;
import java.util.List;
import javax.inject.Inject;
import ls.f2;
import ls.h2;
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class x implements com.disney.wdpro.commons.adapter.c<a, DiscountsItem> {
    private final Context context;
    private final ps.c facilityUIAnalyticsTracker;
    private final bp.l glueTextUtil;

    public class a extends RecyclerView.f0 {
        ExpandableView expandableView;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_accessibility_info, viewGroup, false));
            this.expandableView = ((RecyclerView.f0) this).itemView;
        }
    }

    @Inject
    public x(Context context, ps.c cVar, bp.l lVar) {
        this.context = context;
        this.facilityUIAnalyticsTracker = cVar;
        this.glueTextUtil = lVar;
    }

    private void d(ViewGroup viewGroup, FacilityDiscount.FacilityDiscountPercentage facilityDiscountPercentage, String str, boolean z, LayoutInflater layoutInflater, Typeface typeface, Typeface typeface2) {
        View viewInflate = layoutInflater.inflate(l2.finder_detail_facility_discounts_list_item, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(j2.finder_detail_facility_discount_title);
        TextView textView2 = (TextView) viewInflate.findViewById(j2.finder_detail_facility_discount_description);
        TextView textView3 = (TextView) viewInflate.findViewById(j2.finder_detail_facility_discount_percentage);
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
    public /* synthetic */ void e(au.x xVar, ExpandableView expandableView, boolean z) {
        this.facilityUIAnalyticsTracker.b(z ? "AnnualPassholderDiscounts_Expand" : "AnnualPassholderDiscounts_Collapse", new ps.f(xVar));
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, DiscountsItem discountsItem) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        zs.m mVarM = discountsItem.getFinderDetailViewModel().m();
        List<FacilityDiscount> listC = mVarM.c();
        List<FacilityPolicy> listD = mVarM.d();
        View viewInflate = layoutInflaterFrom.inflate(l2.finder_detail_facility_discounts_details, (ViewGroup) aVar.expandableView, false);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(j2.finder_detail_facility_discounts_list);
        TextView textView = (TextView) viewInflate.findViewById(j2.finder_detail_facility_discounts_policies);
        Typeface typefaceE = com.disney.wdpro.support.font.a.e(this.context);
        Typeface typefaceC = com.disney.wdpro.support.font.a.c(this.context);
        Typeface typefaceD = com.disney.wdpro.support.font.a.d(this.context);
        String str = "";
        for (FacilityDiscount facilityDiscount : listC) {
            for (FacilityDiscount.FacilityDiscountPercentage facilityDiscountPercentage : facilityDiscount.getDiscounts()) {
                boolean z = (listC.isEmpty() || TextUtils.equals(str, facilityDiscount.getTitle())) ? false : true;
                String title = facilityDiscount.getTitle();
                d(linearLayout, facilityDiscountPercentage, title, z, layoutInflaterFrom, typefaceE, typefaceC);
                str = title;
            }
        }
        if (!listD.isEmpty()) {
            textView.setText(com.google.common.base.i.i("\n\\u2022").j().e(com.google.common.collect.r0.r(listD, new com.google.common.base.h() { // from class: at.v
                public final Object apply(Object obj) {
                    return ((FacilityPolicy) obj).getText();
                }
            })));
        }
        textView.setTypeface(typefaceD);
        aVar.expandableView.setTagString("ANNUAL_PASS");
        aVar.expandableView.j(this.glueTextUtil.c(this.context.getString(n2.cb_facet_category_annual_passholder_type)), h2.ic_det_arrow_down_blue, h2.ic_det_arrow_up_blue, androidx.core.content.a.getColor(this.context, f2.disney_blue), viewInflate, new l70.a(aVar.expandableView));
        final au.x xVarG = mVarM.g();
        aVar.expandableView.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: at.w
            public final void a(ExpandableView expandableView, boolean z2) {
                this.a.e(xVarG, expandableView, z2);
            }
        });
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
