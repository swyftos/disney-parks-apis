package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.views.LoadFailedView;
import com.disney.wdpro.support.widget.TextFlowLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TemplateDetailLayoutBinding implements ViewBinding {
    public final AppCompatImageView backIcon;
    public final View backView;
    public final ImageView bannerIv;
    public final MaterialButton bottomButton;
    public final LinearLayoutCompat bottomButtonLl;
    public final FrameLayout contentFl;
    public final LinearLayout contentLl;
    public final MaterialTextView descriptionTv;
    public final MaterialTextView disclaimerTv;
    public final TemplateDetailTodoListLayoutBinding firstDayTodoListLayout;
    public final LinearLayout linkCtaLayout;
    public final MaterialTextView linkCtaTv;
    public final LoadFailedView loadFailedLayout;
    public final NestedScrollView nestedScrollView;
    public final MaterialTextView priceCurrencyTv;
    public final MaterialTextView priceLabelTv;
    public final MaterialTextView priceTv;
    public final FrameLayout recommendBannerBg;
    public final MaterialTextView recommendItemDescriptionTv;
    public final ImageView recommendItemIv;
    public final MaterialTextView recommendItemTitleTv;
    private final ConstraintLayout rootView;
    public final TemplateDetailTodoListLayoutBinding secondDayTodoListLayout;
    public final LinearLayout secondaryCtaLayout;
    public final Button secondaryCtaTv;
    public final TextFlowLayout textFlowLayout;
    public final ConstraintLayout titleBar;
    public final MaterialTextView titleText;
    public final MaterialTextView titleTv;
    public final AppCompatImageView toolbarBackIcon;

    private TemplateDetailLayoutBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, View view, ImageView imageView, MaterialButton materialButton, LinearLayoutCompat linearLayoutCompat, FrameLayout frameLayout, LinearLayout linearLayout, MaterialTextView materialTextView, MaterialTextView materialTextView2, TemplateDetailTodoListLayoutBinding templateDetailTodoListLayoutBinding, LinearLayout linearLayout2, MaterialTextView materialTextView3, LoadFailedView loadFailedView, NestedScrollView nestedScrollView, MaterialTextView materialTextView4, MaterialTextView materialTextView5, MaterialTextView materialTextView6, FrameLayout frameLayout2, MaterialTextView materialTextView7, ImageView imageView2, MaterialTextView materialTextView8, TemplateDetailTodoListLayoutBinding templateDetailTodoListLayoutBinding2, LinearLayout linearLayout3, Button button, TextFlowLayout textFlowLayout, ConstraintLayout constraintLayout2, MaterialTextView materialTextView9, MaterialTextView materialTextView10, AppCompatImageView appCompatImageView2) {
        this.rootView = constraintLayout;
        this.backIcon = appCompatImageView;
        this.backView = view;
        this.bannerIv = imageView;
        this.bottomButton = materialButton;
        this.bottomButtonLl = linearLayoutCompat;
        this.contentFl = frameLayout;
        this.contentLl = linearLayout;
        this.descriptionTv = materialTextView;
        this.disclaimerTv = materialTextView2;
        this.firstDayTodoListLayout = templateDetailTodoListLayoutBinding;
        this.linkCtaLayout = linearLayout2;
        this.linkCtaTv = materialTextView3;
        this.loadFailedLayout = loadFailedView;
        this.nestedScrollView = nestedScrollView;
        this.priceCurrencyTv = materialTextView4;
        this.priceLabelTv = materialTextView5;
        this.priceTv = materialTextView6;
        this.recommendBannerBg = frameLayout2;
        this.recommendItemDescriptionTv = materialTextView7;
        this.recommendItemIv = imageView2;
        this.recommendItemTitleTv = materialTextView8;
        this.secondDayTodoListLayout = templateDetailTodoListLayoutBinding2;
        this.secondaryCtaLayout = linearLayout3;
        this.secondaryCtaTv = button;
        this.textFlowLayout = textFlowLayout;
        this.titleBar = constraintLayout2;
        this.titleText = materialTextView9;
        this.titleTv = materialTextView10;
        this.toolbarBackIcon = appCompatImageView2;
    }

    public static TemplateDetailLayoutBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i = R.id.back_icon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.back_view))) != null) {
            i = R.id.banner_iv;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.bottom_button;
                MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view, i);
                if (materialButton != null) {
                    i = R.id.bottom_button_ll;
                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                    if (linearLayoutCompat != null) {
                        i = R.id.content_fl;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout != null) {
                            i = R.id.content_ll;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R.id.description_tv;
                                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView != null) {
                                    i = R.id.disclaimer_tv;
                                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView2 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.first_day_todo_list_layout))) != null) {
                                        TemplateDetailTodoListLayoutBinding templateDetailTodoListLayoutBindingBind = TemplateDetailTodoListLayoutBinding.bind(viewFindChildViewById2);
                                        i = R.id.link_cta_layout;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.link_cta_tv;
                                            MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                            if (materialTextView3 != null) {
                                                i = R.id.load_failed_layout;
                                                LoadFailedView loadFailedView = (LoadFailedView) ViewBindings.findChildViewById(view, i);
                                                if (loadFailedView != null) {
                                                    i = R.id.nestedScrollView;
                                                    NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                                                    if (nestedScrollView != null) {
                                                        i = R.id.price_currency_tv;
                                                        MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                        if (materialTextView4 != null) {
                                                            i = R.id.price_label_tv;
                                                            MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                            if (materialTextView5 != null) {
                                                                i = R.id.price_tv;
                                                                MaterialTextView materialTextView6 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                                if (materialTextView6 != null) {
                                                                    i = R.id.recommend_banner_bg;
                                                                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (frameLayout2 != null) {
                                                                        i = R.id.recommend_item_description_tv;
                                                                        MaterialTextView materialTextView7 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                                        if (materialTextView7 != null) {
                                                                            i = R.id.recommend_item_iv;
                                                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                            if (imageView2 != null) {
                                                                                i = R.id.recommend_item_title_tv;
                                                                                MaterialTextView materialTextView8 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                                                if (materialTextView8 != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.second_day_todo_list_layout))) != null) {
                                                                                    TemplateDetailTodoListLayoutBinding templateDetailTodoListLayoutBindingBind2 = TemplateDetailTodoListLayoutBinding.bind(viewFindChildViewById3);
                                                                                    i = R.id.secondary_cta_layout;
                                                                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                    if (linearLayout3 != null) {
                                                                                        i = R.id.secondary_cta_tv;
                                                                                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                                                                                        if (button != null) {
                                                                                            i = R.id.text_flow_layout;
                                                                                            TextFlowLayout textFlowLayout = (TextFlowLayout) ViewBindings.findChildViewById(view, i);
                                                                                            if (textFlowLayout != null) {
                                                                                                i = R.id.title_bar;
                                                                                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                if (constraintLayout != null) {
                                                                                                    i = R.id.title_text;
                                                                                                    MaterialTextView materialTextView9 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (materialTextView9 != null) {
                                                                                                        i = R.id.title_tv;
                                                                                                        MaterialTextView materialTextView10 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (materialTextView10 != null) {
                                                                                                            i = R.id.toolbar_back_icon;
                                                                                                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                                                                                                            if (appCompatImageView2 != null) {
                                                                                                                return new TemplateDetailLayoutBinding((ConstraintLayout) view, appCompatImageView, viewFindChildViewById, imageView, materialButton, linearLayoutCompat, frameLayout, linearLayout, materialTextView, materialTextView2, templateDetailTodoListLayoutBindingBind, linearLayout2, materialTextView3, loadFailedView, nestedScrollView, materialTextView4, materialTextView5, materialTextView6, frameLayout2, materialTextView7, imageView2, materialTextView8, templateDetailTodoListLayoutBindingBind2, linearLayout3, button, textFlowLayout, constraintLayout, materialTextView9, materialTextView10, appCompatImageView2);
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

    public static TemplateDetailLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TemplateDetailLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.template_detail_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
