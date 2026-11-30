package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.view.TextFieldView;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdluilib.view.imagestyletextlayout.ImageStyleTextLayout;
import com.disney.hkdluilib.view.labelcontent.LabelContentListView;
import com.disney.hkdluilib.view.noticebar.NoticeBar;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceCheckoutBinding implements a {
    public final LabelContentListView amountCalColumn;
    public final View amountCalColumnDivider;
    public final ComposeView applyOffer;
    public final RecyclerView availableItemRecyclerView;
    public final HyperionButton checkoutButton;
    public final LinearLayout checkoutInfoContainer;
    public final HyperionButton cleaAllButton;
    public final View contactDivider;
    public final LinearLayout contactInfoContainer;
    public final ImageView contactInfoIcon;
    public final TextView contactInfoLabel;
    public final TextView contactInfoSubtitle;
    public final TextView contactInfoTitle;
    public final LinearLayout contactInfoTitleContainer;
    public final TextView contactInfoTnc;
    public final ConstraintLayout container;
    public final TextFieldView email;
    public final TextView emptyItemListText;
    public final View emptyView;
    public final NoticeBar errorNoticeBar;
    public final TextFieldView firstName;
    public final TextView itemCount;
    public final LinearLayout itemCountContainer;
    public final ImageView itemCountIcon;
    public final TextFieldView lastName;
    public final View linkTableDivider;
    public final ComposeView linkTableSection;
    public final NestedScrollView nsv;
    public final ComposeView paymentMethod;
    public final LinearLayout paymentMethodContainer;
    public final View paymentMethodDivider;
    public final ImageStyleTextLayout paymentMethodError;
    public final ComposeView paymentMethodTitleContainer;
    public final ComposeView preferencesCompose;
    public final View preferencesDivider;
    public final ComposeView recommendedList;
    private final ConstraintLayout rootView;
    public final ComposeView serveMethod;
    public final View serveMethodDivider;
    public final LinearLayout stickyBottomContainer;
    public final TextView subtitle;
    public final LinearLayout tncContainer;
    public final HKDLToolbar toolbar;
    public final TextView totalSum;
    public final LinearLayout totalSumContainer;
    public final TextView totalSumLabel;
    public final NoticeBar unavailableItemNoticeBar;
    public final RecyclerView unavailableItemRecyclerView;
    public final NoticeBar updatedItemNoticeBar;
    public final RecyclerView updatedItemRecyclerView;
    public final ComposeView waitTimeBanner;

    private CommerceCheckoutBinding(ConstraintLayout constraintLayout, LabelContentListView labelContentListView, View view, ComposeView composeView, RecyclerView recyclerView, HyperionButton hyperionButton, LinearLayout linearLayout, HyperionButton hyperionButton2, View view2, LinearLayout linearLayout2, ImageView imageView, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout3, TextView textView4, ConstraintLayout constraintLayout2, TextFieldView textFieldView, TextView textView5, View view3, NoticeBar noticeBar, TextFieldView textFieldView2, TextView textView6, LinearLayout linearLayout4, ImageView imageView2, TextFieldView textFieldView3, View view4, ComposeView composeView2, NestedScrollView nestedScrollView, ComposeView composeView3, LinearLayout linearLayout5, View view5, ImageStyleTextLayout imageStyleTextLayout, ComposeView composeView4, ComposeView composeView5, View view6, ComposeView composeView6, ComposeView composeView7, View view7, LinearLayout linearLayout6, TextView textView7, LinearLayout linearLayout7, HKDLToolbar hKDLToolbar, TextView textView8, LinearLayout linearLayout8, TextView textView9, NoticeBar noticeBar2, RecyclerView recyclerView2, NoticeBar noticeBar3, RecyclerView recyclerView3, ComposeView composeView8) {
        this.rootView = constraintLayout;
        this.amountCalColumn = labelContentListView;
        this.amountCalColumnDivider = view;
        this.applyOffer = composeView;
        this.availableItemRecyclerView = recyclerView;
        this.checkoutButton = hyperionButton;
        this.checkoutInfoContainer = linearLayout;
        this.cleaAllButton = hyperionButton2;
        this.contactDivider = view2;
        this.contactInfoContainer = linearLayout2;
        this.contactInfoIcon = imageView;
        this.contactInfoLabel = textView;
        this.contactInfoSubtitle = textView2;
        this.contactInfoTitle = textView3;
        this.contactInfoTitleContainer = linearLayout3;
        this.contactInfoTnc = textView4;
        this.container = constraintLayout2;
        this.email = textFieldView;
        this.emptyItemListText = textView5;
        this.emptyView = view3;
        this.errorNoticeBar = noticeBar;
        this.firstName = textFieldView2;
        this.itemCount = textView6;
        this.itemCountContainer = linearLayout4;
        this.itemCountIcon = imageView2;
        this.lastName = textFieldView3;
        this.linkTableDivider = view4;
        this.linkTableSection = composeView2;
        this.nsv = nestedScrollView;
        this.paymentMethod = composeView3;
        this.paymentMethodContainer = linearLayout5;
        this.paymentMethodDivider = view5;
        this.paymentMethodError = imageStyleTextLayout;
        this.paymentMethodTitleContainer = composeView4;
        this.preferencesCompose = composeView5;
        this.preferencesDivider = view6;
        this.recommendedList = composeView6;
        this.serveMethod = composeView7;
        this.serveMethodDivider = view7;
        this.stickyBottomContainer = linearLayout6;
        this.subtitle = textView7;
        this.tncContainer = linearLayout7;
        this.toolbar = hKDLToolbar;
        this.totalSum = textView8;
        this.totalSumContainer = linearLayout8;
        this.totalSumLabel = textView9;
        this.unavailableItemNoticeBar = noticeBar2;
        this.unavailableItemRecyclerView = recyclerView2;
        this.updatedItemNoticeBar = noticeBar3;
        this.updatedItemRecyclerView = recyclerView3;
        this.waitTimeBanner = composeView8;
    }

    public static CommerceCheckoutBinding bind(View view) {
        View viewA;
        ComposeView composeViewA;
        RecyclerView recyclerViewA;
        HyperionButton hyperionButtonA;
        HyperionButton hyperionButtonA2;
        View viewA2;
        View viewA3;
        NoticeBar noticeBarA;
        View viewA4;
        ComposeView composeViewA2;
        NestedScrollView nestedScrollViewA;
        ComposeView composeViewA3;
        View viewA5;
        ImageStyleTextLayout imageStyleTextLayoutA;
        ComposeView composeViewA4;
        ComposeView composeViewA5;
        View viewA6;
        ComposeView composeViewA6;
        ComposeView composeViewA7;
        View viewA7;
        NoticeBar noticeBarA2;
        RecyclerView recyclerViewA2;
        NoticeBar noticeBarA3;
        RecyclerView recyclerViewA3;
        ComposeView composeViewA8;
        int i = R.id.amountCalColumn;
        LabelContentListView labelContentListViewA = b.a(view, i);
        if (labelContentListViewA != null && (viewA = b.a(view, (i = R.id.amountCalColumnDivider))) != null && (composeViewA = b.a(view, (i = R.id.applyOffer))) != null && (recyclerViewA = b.a(view, (i = R.id.availableItemRecyclerView))) != null && (hyperionButtonA = b.a(view, (i = R.id.checkoutButton))) != null) {
            i = R.id.checkoutInfoContainer;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (hyperionButtonA2 = b.a(view, (i = R.id.cleaAllButton))) != null && (viewA2 = b.a(view, (i = R.id.contactDivider))) != null) {
                i = R.id.contactInfoContainer;
                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                if (linearLayout2 != null) {
                    i = R.id.contactInfoIcon;
                    ImageView imageView = (ImageView) b.a(view, i);
                    if (imageView != null) {
                        i = R.id.contactInfoLabel;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            i = R.id.contactInfoSubtitle;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.contactInfoTitle;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    i = R.id.contactInfoTitleContainer;
                                    LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                    if (linearLayout3 != null) {
                                        i = R.id.contactInfoTnc;
                                        TextView textView4 = (TextView) b.a(view, i);
                                        if (textView4 != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                            i = R.id.email;
                                            TextFieldView textFieldView = (TextFieldView) b.a(view, i);
                                            if (textFieldView != null) {
                                                i = R.id.emptyItemListText;
                                                TextView textView5 = (TextView) b.a(view, i);
                                                if (textView5 != null && (viewA3 = b.a(view, (i = R.id.emptyView))) != null && (noticeBarA = b.a(view, (i = R.id.errorNoticeBar))) != null) {
                                                    i = R.id.firstName;
                                                    TextFieldView textFieldView2 = (TextFieldView) b.a(view, i);
                                                    if (textFieldView2 != null) {
                                                        i = R.id.itemCount;
                                                        TextView textView6 = (TextView) b.a(view, i);
                                                        if (textView6 != null) {
                                                            i = R.id.itemCountContainer;
                                                            LinearLayout linearLayout4 = (LinearLayout) b.a(view, i);
                                                            if (linearLayout4 != null) {
                                                                i = R.id.itemCountIcon;
                                                                ImageView imageView2 = (ImageView) b.a(view, i);
                                                                if (imageView2 != null) {
                                                                    i = R.id.lastName;
                                                                    TextFieldView textFieldView3 = (TextFieldView) b.a(view, i);
                                                                    if (textFieldView3 != null && (viewA4 = b.a(view, (i = R.id.linkTableDivider))) != null && (composeViewA2 = b.a(view, (i = R.id.linkTableSection))) != null && (nestedScrollViewA = b.a(view, (i = R.id.nsv))) != null && (composeViewA3 = b.a(view, (i = R.id.payment_method))) != null) {
                                                                        i = R.id.paymentMethodContainer;
                                                                        LinearLayout linearLayout5 = (LinearLayout) b.a(view, i);
                                                                        if (linearLayout5 != null && (viewA5 = b.a(view, (i = R.id.paymentMethodDivider))) != null && (imageStyleTextLayoutA = b.a(view, (i = R.id.paymentMethodError))) != null && (composeViewA4 = b.a(view, (i = R.id.paymentMethodTitleContainer))) != null && (composeViewA5 = b.a(view, (i = R.id.preferencesCompose))) != null && (viewA6 = b.a(view, (i = R.id.preferencesDivider))) != null && (composeViewA6 = b.a(view, (i = R.id.recommendedList))) != null && (composeViewA7 = b.a(view, (i = R.id.serveMethod))) != null && (viewA7 = b.a(view, (i = R.id.serveMethodDivider))) != null) {
                                                                            i = R.id.stickyBottomContainer;
                                                                            LinearLayout linearLayout6 = (LinearLayout) b.a(view, i);
                                                                            if (linearLayout6 != null) {
                                                                                i = R.id.subtitle;
                                                                                TextView textView7 = (TextView) b.a(view, i);
                                                                                if (textView7 != null) {
                                                                                    i = R.id.tncContainer;
                                                                                    LinearLayout linearLayout7 = (LinearLayout) b.a(view, i);
                                                                                    if (linearLayout7 != null) {
                                                                                        i = R.id.toolbar;
                                                                                        HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                                                                                        if (hKDLToolbar != null) {
                                                                                            i = R.id.totalSum;
                                                                                            TextView textView8 = (TextView) b.a(view, i);
                                                                                            if (textView8 != null) {
                                                                                                i = R.id.totalSumContainer;
                                                                                                LinearLayout linearLayout8 = (LinearLayout) b.a(view, i);
                                                                                                if (linearLayout8 != null) {
                                                                                                    i = R.id.totalSumLabel;
                                                                                                    TextView textView9 = (TextView) b.a(view, i);
                                                                                                    if (textView9 != null && (noticeBarA2 = b.a(view, (i = R.id.unavailableItemNoticeBar))) != null && (recyclerViewA2 = b.a(view, (i = R.id.unavailableItemRecyclerView))) != null && (noticeBarA3 = b.a(view, (i = R.id.updatedItemNoticeBar))) != null && (recyclerViewA3 = b.a(view, (i = R.id.updatedItemRecyclerView))) != null && (composeViewA8 = b.a(view, (i = R.id.waitTimeBanner))) != null) {
                                                                                                        return new CommerceCheckoutBinding(constraintLayout, labelContentListViewA, viewA, composeViewA, recyclerViewA, hyperionButtonA, linearLayout, hyperionButtonA2, viewA2, linearLayout2, imageView, textView, textView2, textView3, linearLayout3, textView4, constraintLayout, textFieldView, textView5, viewA3, noticeBarA, textFieldView2, textView6, linearLayout4, imageView2, textFieldView3, viewA4, composeViewA2, nestedScrollViewA, composeViewA3, linearLayout5, viewA5, imageStyleTextLayoutA, composeViewA4, composeViewA5, viewA6, composeViewA6, composeViewA7, viewA7, linearLayout6, textView7, linearLayout7, hKDLToolbar, textView8, linearLayout8, textView9, noticeBarA2, recyclerViewA2, noticeBarA3, recyclerViewA3, composeViewA8);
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

    public static CommerceCheckoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceCheckoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_checkout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
