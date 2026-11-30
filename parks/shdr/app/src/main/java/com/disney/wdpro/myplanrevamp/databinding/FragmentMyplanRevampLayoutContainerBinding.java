package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.myplanrevamp.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentMyplanRevampLayoutContainerBinding implements ViewBinding {
    public final Button createPlanBtn;
    public final AppCompatTextView dateTv;
    public final AppCompatImageButton downArrowBtn;
    public final MaterialTextView itemNumberTv;
    public final LottieAnimationView joyDynamicIv;
    public final ImageView joyStaticIv;
    public final TextView joyTipTv;
    public final LinearLayout llBgContainer;
    public final AppCompatImageView moreBtn;
    public final LinearLayout myClickBtnLayout;
    public final MaterialTextView myCouponEntryTv;
    public final MaterialTextView myEntryPassTv;
    public final MaterialTextView planNameTv;
    public final MaterialTextView reminderTv;
    private final LinearLayout rootView;
    public final AppCompatImageView shareBtn;

    private FragmentMyplanRevampLayoutContainerBinding(LinearLayout linearLayout, Button button, AppCompatTextView appCompatTextView, AppCompatImageButton appCompatImageButton, MaterialTextView materialTextView, LottieAnimationView lottieAnimationView, ImageView imageView, TextView textView, LinearLayout linearLayout2, AppCompatImageView appCompatImageView, LinearLayout linearLayout3, MaterialTextView materialTextView2, MaterialTextView materialTextView3, MaterialTextView materialTextView4, MaterialTextView materialTextView5, AppCompatImageView appCompatImageView2) {
        this.rootView = linearLayout;
        this.createPlanBtn = button;
        this.dateTv = appCompatTextView;
        this.downArrowBtn = appCompatImageButton;
        this.itemNumberTv = materialTextView;
        this.joyDynamicIv = lottieAnimationView;
        this.joyStaticIv = imageView;
        this.joyTipTv = textView;
        this.llBgContainer = linearLayout2;
        this.moreBtn = appCompatImageView;
        this.myClickBtnLayout = linearLayout3;
        this.myCouponEntryTv = materialTextView2;
        this.myEntryPassTv = materialTextView3;
        this.planNameTv = materialTextView4;
        this.reminderTv = materialTextView5;
        this.shareBtn = appCompatImageView2;
    }

    public static FragmentMyplanRevampLayoutContainerBinding bind(View view) {
        int i = R.id.create_plan_btn;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.date_tv;
            AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
            if (appCompatTextView != null) {
                i = R.id.down_arrow_btn;
                AppCompatImageButton appCompatImageButton = (AppCompatImageButton) ViewBindings.findChildViewById(view, i);
                if (appCompatImageButton != null) {
                    i = R.id.item_number_tv;
                    MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView != null) {
                        i = R.id.joy_dynamic_iv;
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                        if (lottieAnimationView != null) {
                            i = R.id.joy_static_iv;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.joy_tip_tv;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    LinearLayout linearLayout = (LinearLayout) view;
                                    i = R.id.more_btn;
                                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                                    if (appCompatImageView != null) {
                                        i = R.id.my_click_btn_layout;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.my_coupon_entry_tv;
                                            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                            if (materialTextView2 != null) {
                                                i = R.id.my_entry_pass_tv;
                                                MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                if (materialTextView3 != null) {
                                                    i = R.id.plan_name_tv;
                                                    MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                    if (materialTextView4 != null) {
                                                        i = R.id.reminder_tv;
                                                        MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                        if (materialTextView5 != null) {
                                                            i = R.id.share_btn;
                                                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                                                            if (appCompatImageView2 != null) {
                                                                return new FragmentMyplanRevampLayoutContainerBinding(linearLayout, button, appCompatTextView, appCompatImageButton, materialTextView, lottieAnimationView, imageView, textView, linearLayout, appCompatImageView, linearLayout2, materialTextView2, materialTextView3, materialTextView4, materialTextView5, appCompatImageView2);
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

    public static FragmentMyplanRevampLayoutContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentMyplanRevampLayoutContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_myplan_revamp_layout_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
