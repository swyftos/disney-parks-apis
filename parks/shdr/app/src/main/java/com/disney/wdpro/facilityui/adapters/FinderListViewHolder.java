package com.disney.wdpro.facilityui.adapters;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.views.FinderListLocationLayout;
import com.disney.wdpro.facilityui.views.TodayPlanTagView;
import com.h6ah4i.android.widget.advrecyclerview.utils.AbstractExpandableItemViewHolder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FinderListViewHolder extends AbstractExpandableItemViewHolder {
    public LinearLayout collectLayout;
    public TextView collectTip;
    public LottieAnimationView collectView;
    public LinearLayout couponLayout;
    public TextView defaultImage;
    public ImageView defaultImageView;
    public LinearLayout describeContainer;
    public TextView describeFacilityType;
    public TextView describeLabel;
    public TextView distance;
    public View divider;
    public View dividerView;
    public LinearLayout dpaLayout;
    public FinderItem finderItem;
    public LinearLayout finderItemLinearLayout;
    public Button getDirectionsButton;
    public ImageView image;
    public CardView itemCardView;
    public TextView location;
    public LinearLayout middleContent;
    public TextView navigationDistance;
    public View navigationDividerView;
    public TextView navigationLocation;
    public TextView navigationTxt;
    public FinderListLocationLayout normalFacetLayout;
    public Button orderFoodButton;
    public TodayPlanTagView planTagView;
    public LinearLayout showTimesLayout;
    public TextView status;
    public RelativeLayout statusLayout;
    public TextView statusString;
    public TextView timeSlot;
    public TextView title;
    private ViewHolderType viewHolderType;
    public TextView waitTime;
    public LinearLayout waitTimeLayout;

    public enum ViewHolderType {
        LIST,
        MAP
    }

    public FinderListViewHolder(View view) {
        super(view);
        this.viewHolderType = ViewHolderType.LIST;
        this.finderItemLinearLayout = (LinearLayout) view.findViewById(R.id.finderItemLinearLayout);
        this.itemCardView = (CardView) view.findViewById(R.id.itemCardView);
        this.image = (ImageView) view.findViewById(R.id.image);
        this.defaultImageView = (ImageView) view.findViewById(R.id.default_image_view);
        this.defaultImage = (TextView) view.findViewById(R.id.default_image);
        this.title = (TextView) view.findViewById(R.id.txt_title);
        this.location = (TextView) view.findViewById(R.id.txt_location);
        this.waitTimeLayout = (LinearLayout) view.findViewById(R.id.wait_time_layout);
        this.waitTime = (TextView) view.findViewById(R.id.txt_wait_time);
        this.status = (TextView) view.findViewById(R.id.txt_status);
        this.describeContainer = (LinearLayout) view.findViewById(R.id.describe_container);
        this.describeFacilityType = (TextView) view.findViewById(R.id.pin_img_facility_type);
        this.describeLabel = (TextView) view.findViewById(R.id.txt_describe_label);
        this.distance = (TextView) view.findViewById(R.id.txt_distance);
        this.dividerView = view.findViewById(R.id.divider_view);
        this.divider = view.findViewById(R.id.list_divider);
        this.getDirectionsButton = (Button) view.findViewById(R.id.btn_get_directions);
        this.orderFoodButton = (Button) view.findViewById(R.id.btn_order_food);
        this.normalFacetLayout = (FinderListLocationLayout) view.findViewById(R.id.normal_facet_layout);
        this.dpaLayout = (LinearLayout) view.findViewById(R.id.dpa_tag);
        this.couponLayout = (LinearLayout) view.findViewById(R.id.coupon_tag);
        this.timeSlot = (TextView) view.findViewById(R.id.txt_time_slot);
        this.statusString = (TextView) view.findViewById(R.id.status_copy);
        this.showTimesLayout = (LinearLayout) view.findViewById(R.id.show_time_layout);
        this.statusLayout = (RelativeLayout) view.findViewById(R.id.status_layout);
        this.collectLayout = (LinearLayout) view.findViewById(R.id.collect_layout);
        this.collectView = (LottieAnimationView) view.findViewById(R.id.collect_view);
        this.collectTip = (TextView) view.findViewById(R.id.collect_tip);
        this.navigationDistance = (TextView) view.findViewById(R.id.navigation_distance);
        this.navigationDividerView = view.findViewById(R.id.navigation_divider_view);
        this.navigationLocation = (TextView) view.findViewById(R.id.navigation_location);
        this.navigationTxt = (TextView) view.findViewById(R.id.navigation_txt);
        this.middleContent = (LinearLayout) view.findViewById(R.id.middleContent);
        this.planTagView = (TodayPlanTagView) view.findViewById(R.id.plan_tag_view);
    }

    public ViewHolderType getViewHolderType() {
        return this.viewHolderType;
    }

    public void setViewHolderType(ViewHolderType viewHolderType) {
        this.viewHolderType = viewHolderType;
    }
}
