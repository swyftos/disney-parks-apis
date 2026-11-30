package com.disney.wdpro.dlr.fastpass_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ShdrReviewAndConfirmFragmentBinding implements ViewBinding {
    public final MaterialTextView argumentsTV;
    public final MaterialTextView bottomNoticeText;
    public final LinearLayoutCompat confirm;
    public final MaterialButton confirmText;
    public final MaterialTextView date;
    public final ShapeableImageView experienceImage;
    public final LinearLayoutCompat experienceInfoLayout;
    public final MaterialTextView experienceName;
    public final MaterialTextView experienceTags;
    public final MaterialTextView guestsNumber;
    public final Guideline guideline2;
    public final Guideline guideline3;
    public final MaterialTextView noticeText;
    public final MaterialTextView partyTitleText;
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final NestedScrollView scrollView;
    public final MaterialTextView timeWindow;
    public final LinearLayoutCompat timeWindowAndGuestsNumber;

    private ShdrReviewAndConfirmFragmentBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, MaterialTextView materialTextView2, LinearLayoutCompat linearLayoutCompat, MaterialButton materialButton, MaterialTextView materialTextView3, ShapeableImageView shapeableImageView, LinearLayoutCompat linearLayoutCompat2, MaterialTextView materialTextView4, MaterialTextView materialTextView5, MaterialTextView materialTextView6, Guideline guideline, Guideline guideline2, MaterialTextView materialTextView7, MaterialTextView materialTextView8, RecyclerView recyclerView, NestedScrollView nestedScrollView, MaterialTextView materialTextView9, LinearLayoutCompat linearLayoutCompat3) {
        this.rootView = constraintLayout;
        this.argumentsTV = materialTextView;
        this.bottomNoticeText = materialTextView2;
        this.confirm = linearLayoutCompat;
        this.confirmText = materialButton;
        this.date = materialTextView3;
        this.experienceImage = shapeableImageView;
        this.experienceInfoLayout = linearLayoutCompat2;
        this.experienceName = materialTextView4;
        this.experienceTags = materialTextView5;
        this.guestsNumber = materialTextView6;
        this.guideline2 = guideline;
        this.guideline3 = guideline2;
        this.noticeText = materialTextView7;
        this.partyTitleText = materialTextView8;
        this.recyclerView = recyclerView;
        this.scrollView = nestedScrollView;
        this.timeWindow = materialTextView9;
        this.timeWindowAndGuestsNumber = linearLayoutCompat3;
    }

    public static ShdrReviewAndConfirmFragmentBinding bind(View view) {
        int i = R.id.argumentsTV;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            i = R.id.bottomNoticeText;
            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView2 != null) {
                i = R.id.confirm;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                if (linearLayoutCompat != null) {
                    i = R.id.confirmText;
                    MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view, i);
                    if (materialButton != null) {
                        i = R.id.date;
                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView3 != null) {
                            i = R.id.experienceImage;
                            ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
                            if (shapeableImageView != null) {
                                i = R.id.experienceInfoLayout;
                                LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                                if (linearLayoutCompat2 != null) {
                                    i = R.id.experienceName;
                                    MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView4 != null) {
                                        i = R.id.experienceTags;
                                        MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                        if (materialTextView5 != null) {
                                            i = R.id.guestsNumber;
                                            MaterialTextView materialTextView6 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                            if (materialTextView6 != null) {
                                                i = R.id.guideline2;
                                                Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                                                if (guideline != null) {
                                                    i = R.id.guideline3;
                                                    Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                                                    if (guideline2 != null) {
                                                        i = R.id.noticeText;
                                                        MaterialTextView materialTextView7 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                        if (materialTextView7 != null) {
                                                            i = R.id.partyTitleText;
                                                            MaterialTextView materialTextView8 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                            if (materialTextView8 != null) {
                                                                i = R.id.recyclerView;
                                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                                if (recyclerView != null) {
                                                                    i = R.id.scrollView;
                                                                    NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                                                                    if (nestedScrollView != null) {
                                                                        i = R.id.timeWindow;
                                                                        MaterialTextView materialTextView9 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                                        if (materialTextView9 != null) {
                                                                            i = R.id.timeWindowAndGuestsNumber;
                                                                            LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                                                                            if (linearLayoutCompat3 != null) {
                                                                                return new ShdrReviewAndConfirmFragmentBinding((ConstraintLayout) view, materialTextView, materialTextView2, linearLayoutCompat, materialButton, materialTextView3, shapeableImageView, linearLayoutCompat2, materialTextView4, materialTextView5, materialTextView6, guideline, guideline2, materialTextView7, materialTextView8, recyclerView, nestedScrollView, materialTextView9, linearLayoutCompat3);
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

    public static ShdrReviewAndConfirmFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShdrReviewAndConfirmFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.shdr_review_and_confirm_fragment, viewGroup, false);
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
