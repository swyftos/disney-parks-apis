package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.views.RoundedCornerImageView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CellMyplanPremierItemBinding implements ViewBinding {
    public final RoundedCornerImageView cardBgIv;
    public final ConstraintLayout cardContentCl;
    public final CardView cardView;
    public final MaterialTextView descriptionTv;
    public final MaterialTextView entitlementCountTv;
    public final ImageView entitlementTagIv;
    public final LinearLayout entitlementTagLl;
    public final AppCompatTextView indexTv;
    public final LinearLayout labelLl;
    public final CellMyplanListParkhourItemBinding openParkLl;
    public final ImageView productIconIv;
    public final Guideline rightGuideLine;
    private final ConstraintLayout rootView;
    public final FrameLayout startLineView;
    public final View strokeBgView;
    public final MaterialTextView titleTv;

    private CellMyplanPremierItemBinding(ConstraintLayout constraintLayout, RoundedCornerImageView roundedCornerImageView, ConstraintLayout constraintLayout2, CardView cardView, MaterialTextView materialTextView, MaterialTextView materialTextView2, ImageView imageView, LinearLayout linearLayout, AppCompatTextView appCompatTextView, LinearLayout linearLayout2, CellMyplanListParkhourItemBinding cellMyplanListParkhourItemBinding, ImageView imageView2, Guideline guideline, FrameLayout frameLayout, View view, MaterialTextView materialTextView3) {
        this.rootView = constraintLayout;
        this.cardBgIv = roundedCornerImageView;
        this.cardContentCl = constraintLayout2;
        this.cardView = cardView;
        this.descriptionTv = materialTextView;
        this.entitlementCountTv = materialTextView2;
        this.entitlementTagIv = imageView;
        this.entitlementTagLl = linearLayout;
        this.indexTv = appCompatTextView;
        this.labelLl = linearLayout2;
        this.openParkLl = cellMyplanListParkhourItemBinding;
        this.productIconIv = imageView2;
        this.rightGuideLine = guideline;
        this.startLineView = frameLayout;
        this.strokeBgView = view;
        this.titleTv = materialTextView3;
    }

    public static CellMyplanPremierItemBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.card_bg_iv;
        RoundedCornerImageView roundedCornerImageView = (RoundedCornerImageView) ViewBindings.findChildViewById(view, i);
        if (roundedCornerImageView != null) {
            i = R.id.card_content_cl;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.card_view;
                CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                if (cardView != null) {
                    i = R.id.description_tv;
                    MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView != null) {
                        i = R.id.entitlement_count_tv;
                        MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView2 != null) {
                            i = R.id.entitlement_tag_iv;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.entitlement_tag_ll;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.index_tv;
                                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                    if (appCompatTextView != null) {
                                        i = R.id.label_ll;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.open_park_ll))) != null) {
                                            CellMyplanListParkhourItemBinding cellMyplanListParkhourItemBindingBind = CellMyplanListParkhourItemBinding.bind(viewFindChildViewById);
                                            i = R.id.product_icon_iv;
                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView2 != null) {
                                                i = R.id.right_guide_line;
                                                Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                                                if (guideline != null) {
                                                    i = R.id.start_line_view;
                                                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                    if (frameLayout != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.stroke_bg_view))) != null) {
                                                        i = R.id.title_tv;
                                                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                        if (materialTextView3 != null) {
                                                            return new CellMyplanPremierItemBinding((ConstraintLayout) view, roundedCornerImageView, constraintLayout, cardView, materialTextView, materialTextView2, imageView, linearLayout, appCompatTextView, linearLayout2, cellMyplanListParkhourItemBindingBind, imageView2, guideline, frameLayout, viewFindChildViewById2, materialTextView3);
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

    public static CellMyplanPremierItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CellMyplanPremierItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cell_myplan_premier_item, viewGroup, false);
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
