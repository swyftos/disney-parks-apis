package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityPolicy;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.analytics.FacilityUIAnalyticsTracker;
import com.disney.wdpro.facilityui.analytics.FinderItemTrackable;
import com.disney.wdpro.facilityui.model.AccessibilityCategory;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.widget.ExpandableView;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityAccessibilityInfoDelegateAdapter implements DelegateAdapter<AccessibilityInfoViewHolder, FinderDetailViewModel> {
    public static final String EXPANDABLE_VIEW_GUEST_POLICY_TYPE = "GUEST_PASS";
    private final FacilityUIAnalyticsTracker analyticsTracker;
    private Typeface avenirBlackTypeface;
    private final Context context;

    public class AccessibilityInfoViewHolder extends RecyclerView.ViewHolder {
        LinearLayout accessibilityContainer;
        View accessibilityHeader;
        View collapsedView;
        ExpandableView expandableView;
        LinearLayout guestPoliciesContainer;
        View guestPoliciesHeader;
        LinearLayout interestsContainer;
        View interestsHeader;
        LinearLayout thrillLevelWarningContainer;
        TextView txtWarningMessage;

        public AccessibilityInfoViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finderitem_row_accessibility_info, viewGroup, false));
            this.expandableView = (ExpandableView) this.itemView;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finder_detail_guest_policies_details, (ViewGroup) this.expandableView, false);
            this.collapsedView = viewInflate;
            this.accessibilityContainer = (LinearLayout) viewInflate.findViewById(R.id.finder_detail_guest_policies_accessibility_container);
            this.interestsContainer = (LinearLayout) this.collapsedView.findViewById(R.id.finder_detail_guest_policies_interests);
            LinearLayout linearLayout = (LinearLayout) this.collapsedView.findViewById(R.id.finder_detail_health_warning_container);
            this.thrillLevelWarningContainer = linearLayout;
            this.txtWarningMessage = (TextView) linearLayout.findViewById(R.id.finder_detail_health_warning_text);
            this.interestsHeader = this.collapsedView.findViewById(R.id.finder_detail_guest_policies_interests_header);
            this.accessibilityHeader = this.collapsedView.findViewById(R.id.finder_detail_guest_policies_accessibility_header);
            this.guestPoliciesContainer = (LinearLayout) this.collapsedView.findViewById(R.id.finder_detail_guest_policies_container);
            this.guestPoliciesHeader = this.collapsedView.findViewById(R.id.finder_detail_guest_policies_header);
        }
    }

    @Inject
    public FacilityAccessibilityInfoDelegateAdapter(Context context, FacilityUIAnalyticsTracker facilityUIAnalyticsTracker) {
        this.context = context;
        this.analyticsTracker = facilityUIAnalyticsTracker;
    }

    private void addAccessibilityItemViewFor(ViewGroup viewGroup, AccessibilityCategory accessibilityCategory, LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_guest_policies_accessibility_list_item, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.finder_detail_bullet_text);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.finder_detail_guest_policies_icon);
        textView.setText(accessibilityCategory.getDisplayString());
        textView2.setText(accessibilityCategory.getIconResourceId());
        textView2.setTextColor(ContextCompat.getColor(this.context, com.disney.wdpro.support.R.color.shdr_mulan_gray));
        textView2.setTypeface(ResourcesCompat.getFont(this.context, com.disney.wdpro.support.R.font.peptasia));
        viewGroup.addView(viewInflate);
    }

    private void addGuestPolicyItemViewFor(ViewGroup viewGroup, FacilityPolicy facilityPolicy, LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_expandable_list_item, viewGroup, false);
        ((TextView) viewInflate.findViewById(R.id.finder_detail_bullet_text)).setText(facilityPolicy.getText());
        viewGroup.addView(viewInflate);
    }

    private void addInterestItemViewFor(ViewGroup viewGroup, FacilityFacet facilityFacet, LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_expandable_list_item, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.finder_detail_bullet);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.finder_detail_bullet_text);
        textView2.setText(facilityFacet.getValue());
        textView2.setTypeface(this.avenirBlackTypeface);
        textView.setTypeface(this.avenirBlackTypeface);
        viewGroup.addView(viewInflate);
    }

    private void setGuestPoliciesView(AccessibilityInfoViewHolder accessibilityInfoViewHolder, List<AccessibilityCategory> list, List<FacilityFacet> list2, List<FacilityPolicy> list3, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        this.avenirBlackTypeface = DisneyFonts.getAvenirBlackTypeface(this.context);
        if (list.isEmpty()) {
            accessibilityInfoViewHolder.accessibilityHeader.setVisibility(8);
            accessibilityInfoViewHolder.accessibilityContainer.setVisibility(8);
        } else {
            accessibilityInfoViewHolder.accessibilityContainer.removeAllViews();
            Iterator<AccessibilityCategory> it = list.iterator();
            while (it.hasNext()) {
                addAccessibilityItemViewFor(accessibilityInfoViewHolder.accessibilityContainer, it.next(), layoutInflaterFrom);
            }
        }
        if (list2 == null || list2.isEmpty()) {
            accessibilityInfoViewHolder.interestsHeader.setVisibility(8);
            accessibilityInfoViewHolder.interestsContainer.setVisibility(8);
        } else {
            accessibilityInfoViewHolder.interestsContainer.removeAllViews();
            Iterator<FacilityFacet> it2 = list2.iterator();
            while (it2.hasNext()) {
                addInterestItemViewFor(accessibilityInfoViewHolder.interestsContainer, it2.next(), layoutInflaterFrom);
            }
        }
        if (list3 == null || list3.isEmpty()) {
            accessibilityInfoViewHolder.guestPoliciesHeader.setVisibility(8);
            accessibilityInfoViewHolder.guestPoliciesContainer.setVisibility(8);
        } else {
            accessibilityInfoViewHolder.guestPoliciesContainer.removeAllViews();
            Iterator<FacilityPolicy> it3 = list3.iterator();
            while (it3.hasNext()) {
                addGuestPolicyItemViewFor(accessibilityInfoViewHolder.guestPoliciesContainer, it3.next(), layoutInflaterFrom);
            }
        }
        if (i != -1) {
            accessibilityInfoViewHolder.thrillLevelWarningContainer.setVisibility(0);
            TextView textView = accessibilityInfoViewHolder.txtWarningMessage;
            if (textView != null) {
                textView.setText(i);
            }
        }
        accessibilityInfoViewHolder.expandableView.setTagString(EXPANDABLE_VIEW_GUEST_POLICY_TYPE);
        accessibilityInfoViewHolder.expandableView.showExpandableDivider(true);
        accessibilityInfoViewHolder.expandableView.setValues(this.context.getString(R.string.finder_detail_guest_policy), R.drawable.finder_detail_icon_expand, R.drawable.shdr_mulan_arrow_up_icon, 0, accessibilityInfoViewHolder.collapsedView);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(AccessibilityInfoViewHolder accessibilityInfoViewHolder, FinderDetailViewModel finderDetailViewModel) {
        setGuestPoliciesView(accessibilityInfoViewHolder, finderDetailViewModel.getAccessibilityCategories(), finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.INTERESTS), finderDetailViewModel.getFinderDetailModel().getFacilityPolicies(), finderDetailViewModel.getPhysicalConsiderationsDescription());
        final FinderItem finderItem = finderDetailViewModel.getFinderItem();
        accessibilityInfoViewHolder.expandableView.setOnExpandableViewToggleListener(new ExpandableView.OnExpandableViewToggleListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityAccessibilityInfoDelegateAdapter.1
            @Override // com.disney.wdpro.support.widget.ExpandableView.OnExpandableViewToggleListener
            public void onExpandableViewToggled(ExpandableView expandableView, boolean z) {
                FacilityAccessibilityInfoDelegateAdapter.this.analyticsTracker.trackAction(z ? "GuestPoliciesAndAccess_Expand" : "GuestPoliciesAndAccess_Collapse", new FinderItemTrackable(finderItem));
            }
        });
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public AccessibilityInfoViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new AccessibilityInfoViewHolder(viewGroup);
    }
}
