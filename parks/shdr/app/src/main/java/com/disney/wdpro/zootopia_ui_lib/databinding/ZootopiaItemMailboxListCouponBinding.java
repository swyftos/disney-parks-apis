package com.disney.wdpro.zootopia_ui_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.zootopia_ui_lib.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaItemMailboxListCouponBinding implements ViewBinding {
    public final ConstraintLayout clRootContainer;
    public final FrameLayout flSpeciesClawContainer;
    public final Guideline glBaseLineLeft;
    public final Guideline glBaseLineRight;
    public final Guideline glBaseLineRight2;
    public final ImageView ivSpeciesClaw;
    public final ZootopiaLayoutMailboxDeleteViewBinding layoutDelete;
    private final LinearLayout rootView;
    public final TextView tvDate;
    public final TextView tvDescription;
    public final TextView tvReadStatus;
    public final TextView tvTitle;

    private ZootopiaItemMailboxListCouponBinding(LinearLayout linearLayout, ConstraintLayout constraintLayout, FrameLayout frameLayout, Guideline guideline, Guideline guideline2, Guideline guideline3, ImageView imageView, ZootopiaLayoutMailboxDeleteViewBinding zootopiaLayoutMailboxDeleteViewBinding, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = linearLayout;
        this.clRootContainer = constraintLayout;
        this.flSpeciesClawContainer = frameLayout;
        this.glBaseLineLeft = guideline;
        this.glBaseLineRight = guideline2;
        this.glBaseLineRight2 = guideline3;
        this.ivSpeciesClaw = imageView;
        this.layoutDelete = zootopiaLayoutMailboxDeleteViewBinding;
        this.tvDate = textView;
        this.tvDescription = textView2;
        this.tvReadStatus = textView3;
        this.tvTitle = textView4;
    }

    public static ZootopiaItemMailboxListCouponBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.clRootContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.flSpeciesClawContainer;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.glBaseLineLeft;
                Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                if (guideline != null) {
                    i = R.id.glBaseLineRight;
                    Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                    if (guideline2 != null) {
                        i = R.id.glBaseLineRight2;
                        Guideline guideline3 = (Guideline) ViewBindings.findChildViewById(view, i);
                        if (guideline3 != null) {
                            i = R.id.ivSpeciesClaw;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.layoutDelete))) != null) {
                                ZootopiaLayoutMailboxDeleteViewBinding zootopiaLayoutMailboxDeleteViewBindingBind = ZootopiaLayoutMailboxDeleteViewBinding.bind(viewFindChildViewById);
                                i = R.id.tvDate;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.tvDescription;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.tvReadStatus;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            i = R.id.tvTitle;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                return new ZootopiaItemMailboxListCouponBinding((LinearLayout) view, constraintLayout, frameLayout, guideline, guideline2, guideline3, imageView, zootopiaLayoutMailboxDeleteViewBindingBind, textView, textView2, textView3, textView4);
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

    public static ZootopiaItemMailboxListCouponBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ZootopiaItemMailboxListCouponBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.zootopia_item_mailbox_list_coupon, viewGroup, false);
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
