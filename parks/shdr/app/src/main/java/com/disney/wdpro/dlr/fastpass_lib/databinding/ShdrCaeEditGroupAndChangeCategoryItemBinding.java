package com.disney.wdpro.dlr.fastpass_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.view.SHDRCAECollapsedCardLayout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ShdrCaeEditGroupAndChangeCategoryItemBinding implements ViewBinding {
    public final View changeCategory;
    public final MaterialTextView changeCategoryText;
    public final SHDRCAECollapsedCardLayout collapsedCardLayout;
    public final MaterialTextView createPartyOf;
    public final View editGroup;
    public final MaterialTextView editGroupText;
    public final LinearLayoutCompat linearLayoutCompat3;
    private final ConstraintLayout rootView;
    public final View view3;

    private ShdrCaeEditGroupAndChangeCategoryItemBinding(ConstraintLayout constraintLayout, View view, MaterialTextView materialTextView, SHDRCAECollapsedCardLayout sHDRCAECollapsedCardLayout, MaterialTextView materialTextView2, View view2, MaterialTextView materialTextView3, LinearLayoutCompat linearLayoutCompat, View view3) {
        this.rootView = constraintLayout;
        this.changeCategory = view;
        this.changeCategoryText = materialTextView;
        this.collapsedCardLayout = sHDRCAECollapsedCardLayout;
        this.createPartyOf = materialTextView2;
        this.editGroup = view2;
        this.editGroupText = materialTextView3;
        this.linearLayoutCompat3 = linearLayoutCompat;
        this.view3 = view3;
    }

    public static ShdrCaeEditGroupAndChangeCategoryItemBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.changeCategory;
        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById3 != null) {
            i = R.id.changeCategoryText;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.collapsedCardLayout;
                SHDRCAECollapsedCardLayout sHDRCAECollapsedCardLayout = (SHDRCAECollapsedCardLayout) ViewBindings.findChildViewById(view, i);
                if (sHDRCAECollapsedCardLayout != null) {
                    i = R.id.createPartyOf;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.editGroup))) != null) {
                        i = R.id.editGroupText;
                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView3 != null) {
                            i = R.id.linearLayoutCompat3;
                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                            if (linearLayoutCompat != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.view3))) != null) {
                                return new ShdrCaeEditGroupAndChangeCategoryItemBinding((ConstraintLayout) view, viewFindChildViewById3, materialTextView, sHDRCAECollapsedCardLayout, materialTextView2, viewFindChildViewById, materialTextView3, linearLayoutCompat, viewFindChildViewById2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ShdrCaeEditGroupAndChangeCategoryItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShdrCaeEditGroupAndChangeCategoryItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.shdr_cae_edit_group_and_change_category_item, viewGroup, false);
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
