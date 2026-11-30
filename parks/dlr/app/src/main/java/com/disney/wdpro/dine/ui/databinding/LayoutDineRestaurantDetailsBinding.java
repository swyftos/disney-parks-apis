package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.linkhelper.RichTextView;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.widget.ExpandableView;
import com.disney.wdpro.support.widget.ProgressWheel;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LayoutDineRestaurantDetailsBinding implements a {
    public final AppBarLayout ablDineRestaurantDetails;
    public final LayoutDineTwoLineContainerBinding containerCuisineType;
    public final LayoutDineTwoLineContainerBinding containerExperienceType;
    public final LinearLayout containerMealPeriodSchedule;
    public final ProgressWheel containerMealPeriodScheduleProgress;
    public final LayoutDineTwoLineContainerBinding containerReservationOfferings;
    public final SnowballHeader detailHeader;
    public final NestedScrollView detailsScrollView;
    public final ExpandableView dineDetailAccessibilityView;
    public final ExpandableView dineDetailAnnualPassholderView;
    public final FrameLayout fragmentContainerWalkUpDetails;
    public final FrameLayout frameLayoutTimeView;
    public final TextView imgDetailIcon;
    public final ImageView imgRestaurantDetail;
    public final LinearLayout llTimeView;
    public final CTASection restaurantDetailCtaButtons;
    public final CoordinatorLayout restaurantDetailsCoordinator;
    public final RelativeLayout rlRestaurantDetailTitleSection;
    private final FrameLayout rootView;
    public final ProgressWheel timeViewLoader;
    public final TextView tvDinePackagePrixFixeMeal;
    public final TextView tvDineRestaurantLocationLand;
    public final TextView tvDineRestaurantLocationPark;
    public final TextView tvDineRestaurantNameForPackage;
    public final TextView tvDineSearchResultRestaurantOrPackageName;
    public final TextView tvDineSearchResultTaxAndGratuityFooter;
    public final RichTextView tvRestaurantDescription;
    public final View viewSectionDivider;

    private LayoutDineRestaurantDetailsBinding(FrameLayout frameLayout, AppBarLayout appBarLayout, LayoutDineTwoLineContainerBinding layoutDineTwoLineContainerBinding, LayoutDineTwoLineContainerBinding layoutDineTwoLineContainerBinding2, LinearLayout linearLayout, ProgressWheel progressWheel, LayoutDineTwoLineContainerBinding layoutDineTwoLineContainerBinding3, SnowballHeader snowballHeader, NestedScrollView nestedScrollView, ExpandableView expandableView, ExpandableView expandableView2, FrameLayout frameLayout2, FrameLayout frameLayout3, TextView textView, ImageView imageView, LinearLayout linearLayout2, CTASection cTASection, CoordinatorLayout coordinatorLayout, RelativeLayout relativeLayout, ProgressWheel progressWheel2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, RichTextView richTextView, View view) {
        this.rootView = frameLayout;
        this.ablDineRestaurantDetails = appBarLayout;
        this.containerCuisineType = layoutDineTwoLineContainerBinding;
        this.containerExperienceType = layoutDineTwoLineContainerBinding2;
        this.containerMealPeriodSchedule = linearLayout;
        this.containerMealPeriodScheduleProgress = progressWheel;
        this.containerReservationOfferings = layoutDineTwoLineContainerBinding3;
        this.detailHeader = snowballHeader;
        this.detailsScrollView = nestedScrollView;
        this.dineDetailAccessibilityView = expandableView;
        this.dineDetailAnnualPassholderView = expandableView2;
        this.fragmentContainerWalkUpDetails = frameLayout2;
        this.frameLayoutTimeView = frameLayout3;
        this.imgDetailIcon = textView;
        this.imgRestaurantDetail = imageView;
        this.llTimeView = linearLayout2;
        this.restaurantDetailCtaButtons = cTASection;
        this.restaurantDetailsCoordinator = coordinatorLayout;
        this.rlRestaurantDetailTitleSection = relativeLayout;
        this.timeViewLoader = progressWheel2;
        this.tvDinePackagePrixFixeMeal = textView2;
        this.tvDineRestaurantLocationLand = textView3;
        this.tvDineRestaurantLocationPark = textView4;
        this.tvDineRestaurantNameForPackage = textView5;
        this.tvDineSearchResultRestaurantOrPackageName = textView6;
        this.tvDineSearchResultTaxAndGratuityFooter = textView7;
        this.tvRestaurantDescription = richTextView;
        this.viewSectionDivider = view;
    }

    public static LayoutDineRestaurantDetailsBinding bind(View view) {
        View viewA;
        ProgressWheel progressWheelA;
        View viewA2;
        NestedScrollView nestedScrollViewA;
        ExpandableView expandableViewA;
        ExpandableView expandableViewA2;
        CTASection cTASectionA;
        CoordinatorLayout coordinatorLayoutA;
        ProgressWheel progressWheelA2;
        View viewA3;
        int i = R.id.abl_dine_restaurant_details;
        AppBarLayout appBarLayoutA = b.a(view, i);
        if (appBarLayoutA != null && (viewA = b.a(view, (i = R.id.container_cuisine_type))) != null) {
            LayoutDineTwoLineContainerBinding layoutDineTwoLineContainerBindingBind = LayoutDineTwoLineContainerBinding.bind(viewA);
            i = R.id.container_experience_type;
            View viewA4 = b.a(view, i);
            if (viewA4 != null) {
                LayoutDineTwoLineContainerBinding layoutDineTwoLineContainerBindingBind2 = LayoutDineTwoLineContainerBinding.bind(viewA4);
                i = R.id.container_meal_period_schedule;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null && (progressWheelA = b.a(view, (i = R.id.container_meal_period_schedule_progress))) != null && (viewA2 = b.a(view, (i = R.id.container_reservation_offerings))) != null) {
                    LayoutDineTwoLineContainerBinding layoutDineTwoLineContainerBindingBind3 = LayoutDineTwoLineContainerBinding.bind(viewA2);
                    i = R.id.detailHeader;
                    SnowballHeader snowballHeaderA = b.a(view, i);
                    if (snowballHeaderA != null && (nestedScrollViewA = b.a(view, (i = R.id.details_scroll_view))) != null && (expandableViewA = b.a(view, (i = R.id.dine_detail_accessibility_view))) != null && (expandableViewA2 = b.a(view, (i = R.id.dine_detail_annual_passholder_view))) != null) {
                        i = R.id.fragment_container_walk_up_details;
                        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                        if (frameLayout != null) {
                            i = R.id.frame_layout_time_view;
                            FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                            if (frameLayout2 != null) {
                                i = R.id.img_detail_icon;
                                TextView textView = (TextView) b.a(view, i);
                                if (textView != null) {
                                    i = R.id.img_restaurant_detail;
                                    ImageView imageView = (ImageView) b.a(view, i);
                                    if (imageView != null) {
                                        i = R.id.ll_time_view;
                                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                        if (linearLayout2 != null && (cTASectionA = b.a(view, (i = R.id.restaurant_detail_cta_buttons))) != null && (coordinatorLayoutA = b.a(view, (i = R.id.restaurantDetailsCoordinator))) != null) {
                                            i = R.id.rl_restaurant_detail_title_section;
                                            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                                            if (relativeLayout != null && (progressWheelA2 = b.a(view, (i = R.id.time_view_loader))) != null) {
                                                i = R.id.tv_dine_package_prix_fixe_meal;
                                                TextView textView2 = (TextView) b.a(view, i);
                                                if (textView2 != null) {
                                                    i = R.id.tv_dine_restaurant_location_land;
                                                    TextView textView3 = (TextView) b.a(view, i);
                                                    if (textView3 != null) {
                                                        i = R.id.tv_dine_restaurant_location_park;
                                                        TextView textView4 = (TextView) b.a(view, i);
                                                        if (textView4 != null) {
                                                            i = R.id.tv_dine_restaurant_name_for_package;
                                                            TextView textView5 = (TextView) b.a(view, i);
                                                            if (textView5 != null) {
                                                                i = R.id.tv_dine_search_result_restaurant_or_package_name;
                                                                TextView textView6 = (TextView) b.a(view, i);
                                                                if (textView6 != null) {
                                                                    i = R.id.tv_dine_search_result_tax_and_gratuity_footer;
                                                                    TextView textView7 = (TextView) b.a(view, i);
                                                                    if (textView7 != null) {
                                                                        i = R.id.tv_restaurant_description;
                                                                        RichTextView richTextView = (RichTextView) b.a(view, i);
                                                                        if (richTextView != null && (viewA3 = b.a(view, (i = R.id.viewSectionDivider))) != null) {
                                                                            return new LayoutDineRestaurantDetailsBinding((FrameLayout) view, appBarLayoutA, layoutDineTwoLineContainerBindingBind, layoutDineTwoLineContainerBindingBind2, linearLayout, progressWheelA, layoutDineTwoLineContainerBindingBind3, snowballHeaderA, nestedScrollViewA, expandableViewA, expandableViewA2, frameLayout, frameLayout2, textView, imageView, linearLayout2, cTASectionA, coordinatorLayoutA, relativeLayout, progressWheelA2, textView2, textView3, textView4, textView5, textView6, textView7, richTextView, viewA3);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutDineRestaurantDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutDineRestaurantDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_dine_restaurant_details, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
