package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdluilib.view.noticebar.NoticeBar;
import com.disney.hkdluilib.view.selectquantity.SelectQuantityButton;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.material.appbar.AppBarLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceProductDetailFragmentBinding implements a {
    public final HyperionButton addToBasket;
    public final LinearLayout additionalInformationContainer;
    public final LinearLayout additionalInformationContentList;
    public final View additionalInformationDivider;
    public final TextView additionalInformationTitle;
    public final LinearLayout additionalInformationTitleContainer;
    public final ComposeView allergenCompose;
    public final View allergenDivider;
    public final AppBarLayout appBarLayout;
    public final HyperionButton buyNow;
    public final ComposeView composeDialog;
    public final TextView content;
    public final LinearLayout contentContainer;
    public final CoordinatorLayout coordinatorLayout;
    public final View emptyView;
    public final LinearLayout emptyViewContainer;
    public final LinearLayout headerContainer;
    public final View headerDivider;
    public final TextView headerSubtitle;
    public final ConstraintLayout headerSubtitleContainer;
    public final TextView headerSubtitleLabel;
    public final TextView headerTitle;
    public final ImageView iconAdditionalInformationArrow;
    public final LinearLayout importantNoteContainer;
    public final TextView importantNoteContent;
    public final View importantNoteDivider;
    public final TextView importantNoteTitle;
    public final TextView itemPrice;
    public final LinearLayout loCheckout;
    public final LinearLayout loLocation;
    public final NoticeBar noticeBar;
    public final LinearLayout noticeBarContainer;
    public final View optionDivider;
    public final ComposeView optionPickerCompose;
    public final LinearLayout poiInformationContainer;
    public final TextView poiInformationContent;
    public final View poiInformationDivider;
    public final TextView poiInformationRemark;
    public final TextView poiInformationTitle;
    public final RecyclerView recyclerViewOptionPicker;
    public final RecyclerView recyclerViewPoiInformation;
    private final ConstraintLayout rootView;
    public final RecyclerView rvImage;
    public final NestedScrollView scrollView;
    public final SelectQuantityButton selectQuantity;
    public final LinearLayout stickyBottomContainer;
    public final LinearLayout textIconListContainer;
    public final TextView timeBoundDPAContent;
    public final LinearLayout timeBoundDPASection;
    public final TextView timeBoundDPATitle;
    public final HKDLToolbar toolBar;
    public final HKDLToolbar toolBarError;
    public final TextView tvViewLocation;

    private CommerceProductDetailFragmentBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, LinearLayout linearLayout, LinearLayout linearLayout2, View view, TextView textView, LinearLayout linearLayout3, ComposeView composeView, View view2, AppBarLayout appBarLayout, HyperionButton hyperionButton2, ComposeView composeView2, TextView textView2, LinearLayout linearLayout4, CoordinatorLayout coordinatorLayout, View view3, LinearLayout linearLayout5, LinearLayout linearLayout6, View view4, TextView textView3, ConstraintLayout constraintLayout2, TextView textView4, TextView textView5, ImageView imageView, LinearLayout linearLayout7, TextView textView6, View view5, TextView textView7, TextView textView8, LinearLayout linearLayout8, LinearLayout linearLayout9, NoticeBar noticeBar, LinearLayout linearLayout10, View view6, ComposeView composeView3, LinearLayout linearLayout11, TextView textView9, View view7, TextView textView10, TextView textView11, RecyclerView recyclerView, RecyclerView recyclerView2, RecyclerView recyclerView3, NestedScrollView nestedScrollView, SelectQuantityButton selectQuantityButton, LinearLayout linearLayout12, LinearLayout linearLayout13, TextView textView12, LinearLayout linearLayout14, TextView textView13, HKDLToolbar hKDLToolbar, HKDLToolbar hKDLToolbar2, TextView textView14) {
        this.rootView = constraintLayout;
        this.addToBasket = hyperionButton;
        this.additionalInformationContainer = linearLayout;
        this.additionalInformationContentList = linearLayout2;
        this.additionalInformationDivider = view;
        this.additionalInformationTitle = textView;
        this.additionalInformationTitleContainer = linearLayout3;
        this.allergenCompose = composeView;
        this.allergenDivider = view2;
        this.appBarLayout = appBarLayout;
        this.buyNow = hyperionButton2;
        this.composeDialog = composeView2;
        this.content = textView2;
        this.contentContainer = linearLayout4;
        this.coordinatorLayout = coordinatorLayout;
        this.emptyView = view3;
        this.emptyViewContainer = linearLayout5;
        this.headerContainer = linearLayout6;
        this.headerDivider = view4;
        this.headerSubtitle = textView3;
        this.headerSubtitleContainer = constraintLayout2;
        this.headerSubtitleLabel = textView4;
        this.headerTitle = textView5;
        this.iconAdditionalInformationArrow = imageView;
        this.importantNoteContainer = linearLayout7;
        this.importantNoteContent = textView6;
        this.importantNoteDivider = view5;
        this.importantNoteTitle = textView7;
        this.itemPrice = textView8;
        this.loCheckout = linearLayout8;
        this.loLocation = linearLayout9;
        this.noticeBar = noticeBar;
        this.noticeBarContainer = linearLayout10;
        this.optionDivider = view6;
        this.optionPickerCompose = composeView3;
        this.poiInformationContainer = linearLayout11;
        this.poiInformationContent = textView9;
        this.poiInformationDivider = view7;
        this.poiInformationRemark = textView10;
        this.poiInformationTitle = textView11;
        this.recyclerViewOptionPicker = recyclerView;
        this.recyclerViewPoiInformation = recyclerView2;
        this.rvImage = recyclerView3;
        this.scrollView = nestedScrollView;
        this.selectQuantity = selectQuantityButton;
        this.stickyBottomContainer = linearLayout12;
        this.textIconListContainer = linearLayout13;
        this.timeBoundDPAContent = textView12;
        this.timeBoundDPASection = linearLayout14;
        this.timeBoundDPATitle = textView13;
        this.toolBar = hKDLToolbar;
        this.toolBarError = hKDLToolbar2;
        this.tvViewLocation = textView14;
    }

    public static CommerceProductDetailFragmentBinding bind(View view) {
        View viewA;
        ComposeView composeViewA;
        View viewA2;
        AppBarLayout appBarLayoutA;
        HyperionButton hyperionButtonA;
        ComposeView composeViewA2;
        CoordinatorLayout coordinatorLayoutA;
        View viewA3;
        View viewA4;
        ConstraintLayout constraintLayoutA;
        View viewA5;
        NoticeBar noticeBarA;
        View viewA6;
        ComposeView composeViewA3;
        View viewA7;
        RecyclerView recyclerViewA;
        RecyclerView recyclerViewA2;
        RecyclerView recyclerViewA3;
        NestedScrollView nestedScrollViewA;
        SelectQuantityButton selectQuantityButtonA;
        int i = R.id.addToBasket;
        HyperionButton hyperionButtonA2 = b.a(view, i);
        if (hyperionButtonA2 != null) {
            i = R.id.additionalInformationContainer;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.additionalInformationContentList;
                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                if (linearLayout2 != null && (viewA = b.a(view, (i = R.id.additionalInformationDivider))) != null) {
                    i = R.id.additionalInformationTitle;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.additionalInformationTitleContainer;
                        LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                        if (linearLayout3 != null && (composeViewA = b.a(view, (i = R.id.allergenCompose))) != null && (viewA2 = b.a(view, (i = R.id.allergenDivider))) != null && (appBarLayoutA = b.a(view, (i = R.id.appBarLayout))) != null && (hyperionButtonA = b.a(view, (i = R.id.buyNow))) != null && (composeViewA2 = b.a(view, (i = R.id.composeDialog))) != null) {
                            i = R.id.content;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.contentContainer;
                                LinearLayout linearLayout4 = (LinearLayout) b.a(view, i);
                                if (linearLayout4 != null && (coordinatorLayoutA = b.a(view, (i = R.id.coordinatorLayout))) != null && (viewA3 = b.a(view, (i = R.id.emptyView))) != null) {
                                    i = R.id.emptyViewContainer;
                                    LinearLayout linearLayout5 = (LinearLayout) b.a(view, i);
                                    if (linearLayout5 != null) {
                                        i = R.id.headerContainer;
                                        LinearLayout linearLayout6 = (LinearLayout) b.a(view, i);
                                        if (linearLayout6 != null && (viewA4 = b.a(view, (i = R.id.headerDivider))) != null) {
                                            i = R.id.headerSubtitle;
                                            TextView textView3 = (TextView) b.a(view, i);
                                            if (textView3 != null && (constraintLayoutA = b.a(view, (i = R.id.headerSubtitleContainer))) != null) {
                                                i = R.id.headerSubtitleLabel;
                                                TextView textView4 = (TextView) b.a(view, i);
                                                if (textView4 != null) {
                                                    i = R.id.headerTitle;
                                                    TextView textView5 = (TextView) b.a(view, i);
                                                    if (textView5 != null) {
                                                        i = R.id.iconAdditionalInformationArrow;
                                                        ImageView imageView = (ImageView) b.a(view, i);
                                                        if (imageView != null) {
                                                            i = R.id.importantNoteContainer;
                                                            LinearLayout linearLayout7 = (LinearLayout) b.a(view, i);
                                                            if (linearLayout7 != null) {
                                                                i = R.id.importantNoteContent;
                                                                TextView textView6 = (TextView) b.a(view, i);
                                                                if (textView6 != null && (viewA5 = b.a(view, (i = R.id.importantNoteDivider))) != null) {
                                                                    i = R.id.importantNoteTitle;
                                                                    TextView textView7 = (TextView) b.a(view, i);
                                                                    if (textView7 != null) {
                                                                        i = R.id.itemPrice;
                                                                        TextView textView8 = (TextView) b.a(view, i);
                                                                        if (textView8 != null) {
                                                                            i = R.id.loCheckout;
                                                                            LinearLayout linearLayout8 = (LinearLayout) b.a(view, i);
                                                                            if (linearLayout8 != null) {
                                                                                i = R.id.loLocation;
                                                                                LinearLayout linearLayout9 = (LinearLayout) b.a(view, i);
                                                                                if (linearLayout9 != null && (noticeBarA = b.a(view, (i = R.id.noticeBar))) != null) {
                                                                                    i = R.id.noticeBarContainer;
                                                                                    LinearLayout linearLayout10 = (LinearLayout) b.a(view, i);
                                                                                    if (linearLayout10 != null && (viewA6 = b.a(view, (i = R.id.optionDivider))) != null && (composeViewA3 = b.a(view, (i = R.id.optionPickerCompose))) != null) {
                                                                                        i = R.id.poiInformationContainer;
                                                                                        LinearLayout linearLayout11 = (LinearLayout) b.a(view, i);
                                                                                        if (linearLayout11 != null) {
                                                                                            i = R.id.poiInformationContent;
                                                                                            TextView textView9 = (TextView) b.a(view, i);
                                                                                            if (textView9 != null && (viewA7 = b.a(view, (i = R.id.poiInformationDivider))) != null) {
                                                                                                i = R.id.poiInformationRemark;
                                                                                                TextView textView10 = (TextView) b.a(view, i);
                                                                                                if (textView10 != null) {
                                                                                                    i = R.id.poiInformationTitle;
                                                                                                    TextView textView11 = (TextView) b.a(view, i);
                                                                                                    if (textView11 != null && (recyclerViewA = b.a(view, (i = R.id.recyclerViewOptionPicker))) != null && (recyclerViewA2 = b.a(view, (i = R.id.recyclerViewPoiInformation))) != null && (recyclerViewA3 = b.a(view, (i = R.id.rvImage))) != null && (nestedScrollViewA = b.a(view, (i = R.id.scrollView))) != null && (selectQuantityButtonA = b.a(view, (i = R.id.selectQuantity))) != null) {
                                                                                                        i = R.id.stickyBottomContainer;
                                                                                                        LinearLayout linearLayout12 = (LinearLayout) b.a(view, i);
                                                                                                        if (linearLayout12 != null) {
                                                                                                            i = R.id.textIconListContainer;
                                                                                                            LinearLayout linearLayout13 = (LinearLayout) b.a(view, i);
                                                                                                            if (linearLayout13 != null) {
                                                                                                                i = R.id.timeBoundDPAContent;
                                                                                                                TextView textView12 = (TextView) b.a(view, i);
                                                                                                                if (textView12 != null) {
                                                                                                                    i = R.id.timeBoundDPASection;
                                                                                                                    LinearLayout linearLayout14 = (LinearLayout) b.a(view, i);
                                                                                                                    if (linearLayout14 != null) {
                                                                                                                        i = R.id.timeBoundDPATitle;
                                                                                                                        TextView textView13 = (TextView) b.a(view, i);
                                                                                                                        if (textView13 != null) {
                                                                                                                            i = R.id.toolBar;
                                                                                                                            HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                                                                                                                            if (hKDLToolbar != null) {
                                                                                                                                i = R.id.toolBarError;
                                                                                                                                HKDLToolbar hKDLToolbar2 = (HKDLToolbar) b.a(view, i);
                                                                                                                                if (hKDLToolbar2 != null) {
                                                                                                                                    i = R.id.tvViewLocation;
                                                                                                                                    TextView textView14 = (TextView) b.a(view, i);
                                                                                                                                    if (textView14 != null) {
                                                                                                                                        return new CommerceProductDetailFragmentBinding((ConstraintLayout) view, hyperionButtonA2, linearLayout, linearLayout2, viewA, textView, linearLayout3, composeViewA, viewA2, appBarLayoutA, hyperionButtonA, composeViewA2, textView2, linearLayout4, coordinatorLayoutA, viewA3, linearLayout5, linearLayout6, viewA4, textView3, constraintLayoutA, textView4, textView5, imageView, linearLayout7, textView6, viewA5, textView7, textView8, linearLayout8, linearLayout9, noticeBarA, linearLayout10, viewA6, composeViewA3, linearLayout11, textView9, viewA7, textView10, textView11, recyclerViewA, recyclerViewA2, recyclerViewA3, nestedScrollViewA, selectQuantityButtonA, linearLayout12, linearLayout13, textView12, linearLayout14, textView13, hKDLToolbar, hKDLToolbar2, textView14);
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

    public static CommerceProductDetailFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceProductDetailFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_product_detail_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
