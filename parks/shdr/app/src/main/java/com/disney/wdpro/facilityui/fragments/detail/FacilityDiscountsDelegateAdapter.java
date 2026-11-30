package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facility.model.FacilityDiscount;
import com.disney.wdpro.facility.model.FacilityPolicy;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.analytics.FacilityUIAnalyticsTracker;
import com.disney.wdpro.facilityui.analytics.FinderItemTrackable;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.widget.ExpandableView;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.Iterables;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityDiscountsDelegateAdapter implements DelegateAdapter<ViewHolder, FinderDetailViewModel> {
    private static final String EXPANDABLE_VIEW_ANNUAL_PASS_TYPE = "ANNUAL_PASS";
    private final Context context;
    private final FacilityUIAnalyticsTracker facilityUIAnalyticsTracker;

    public class ViewHolder extends RecyclerView.ViewHolder {
        ExpandableView expandableView;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finderitem_row_accessibility_info, viewGroup, false));
            this.expandableView = (ExpandableView) this.itemView;
        }
    }

    @Inject
    public FacilityDiscountsDelegateAdapter(Context context, FacilityUIAnalyticsTracker facilityUIAnalyticsTracker) {
        this.context = context;
        this.facilityUIAnalyticsTracker = facilityUIAnalyticsTracker;
    }

    private void addFacilityDiscountViewFor(ViewGroup viewGroup, FacilityDiscount.FacilityDiscountPercentage facilityDiscountPercentage, String str, boolean z, LayoutInflater layoutInflater, Typeface typeface, Typeface typeface2) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_facility_discounts_list_item, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.finder_detail_facility_discount_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.finder_detail_facility_discount_description);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.finder_detail_facility_discount_percentage);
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

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder viewHolder, FinderDetailViewModel finderDetailViewModel) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        FinderDetailModel finderDetailModel = finderDetailViewModel.getFinderDetailModel();
        List<FacilityDiscount> facilityDiscounts = finderDetailModel.getFacilityDiscounts();
        List<FacilityPolicy> facilityPolicies = finderDetailModel.getFacilityPolicies();
        View viewInflate = layoutInflaterFrom.inflate(R.layout.finder_detail_facility_discounts_details, (ViewGroup) viewHolder.expandableView, false);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.finder_detail_facility_discounts_list);
        TextView textView = (TextView) viewInflate.findViewById(R.id.finder_detail_facility_discounts_policies);
        Typeface avenirBlackTypeface = DisneyFonts.getAvenirBlackTypeface(this.context);
        Typeface avenirHeavyTypeface = DisneyFonts.getAvenirHeavyTypeface(this.context);
        Typeface avenirRomanTypeface = DisneyFonts.getAvenirRomanTypeface(this.context);
        String str = "";
        for (FacilityDiscount facilityDiscount : facilityDiscounts) {
            for (FacilityDiscount.FacilityDiscountPercentage facilityDiscountPercentage : facilityDiscount.getDiscounts()) {
                boolean z = facilityDiscounts.size() > 0 && !TextUtils.equals(str, facilityDiscount.getTitle());
                String title = facilityDiscount.getTitle();
                addFacilityDiscountViewFor(linearLayout, facilityDiscountPercentage, title, z, layoutInflaterFrom, avenirBlackTypeface, avenirHeavyTypeface);
                str = title;
            }
        }
        if (!facilityPolicies.isEmpty()) {
            textView.setText(Joiner.on("\n\\u2022").skipNulls().join(Iterables.transform(facilityPolicies, new Function<FacilityPolicy, String>() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityDiscountsDelegateAdapter.1
                @Override // com.google.common.base.Function
                public String apply(FacilityPolicy facilityPolicy) {
                    return facilityPolicy.getText();
                }
            })));
        }
        textView.setTypeface(avenirRomanTypeface);
        viewHolder.expandableView.setTagString("ANNUAL_PASS");
        viewHolder.expandableView.setValues(this.context.getString(R.string.facet_category_annual_passholder_type), com.disney.wdpro.support.R.drawable.ic_det_arrow_down_blue, com.disney.wdpro.support.R.drawable.ic_det_arrow_up_blue, this.context.getResources().getColor(com.disney.wdpro.support.R.color.disney_blue), viewInflate);
        final FinderItem finderItem = finderDetailModel.getFinderItem();
        viewHolder.expandableView.setOnExpandableViewToggleListener(new ExpandableView.OnExpandableViewToggleListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityDiscountsDelegateAdapter.2
            @Override // com.disney.wdpro.support.widget.ExpandableView.OnExpandableViewToggleListener
            public void onExpandableViewToggled(ExpandableView expandableView, boolean z2) {
                FacilityDiscountsDelegateAdapter.this.facilityUIAnalyticsTracker.trackAction(z2 ? "AnnualPassholderDiscounts_Expand" : "AnnualPassholderDiscounts_Collapse", new FinderItemTrackable(finderItem));
            }
        });
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }
}
