package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.views.LoadFailedView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AddMyplanListLayoutBinding implements ViewBinding {
    public final MaterialButton addBtn;
    public final RecyclerView facilityRecyclerView;
    public final RecyclerView groupRecyclerView;
    public final LoadFailedView loadFailedLayout;
    private final ConstraintLayout rootView;
    public final AddMyplanTitleBarLayoutBinding titleBar;

    private AddMyplanListLayoutBinding(ConstraintLayout constraintLayout, MaterialButton materialButton, RecyclerView recyclerView, RecyclerView recyclerView2, LoadFailedView loadFailedView, AddMyplanTitleBarLayoutBinding addMyplanTitleBarLayoutBinding) {
        this.rootView = constraintLayout;
        this.addBtn = materialButton;
        this.facilityRecyclerView = recyclerView;
        this.groupRecyclerView = recyclerView2;
        this.loadFailedLayout = loadFailedView;
        this.titleBar = addMyplanTitleBarLayoutBinding;
    }

    public static AddMyplanListLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.add_btn;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view, i);
        if (materialButton != null) {
            i = R.id.facility_recycler_view;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R.id.group_recycler_view;
                RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView2 != null) {
                    i = R.id.load_failed_layout;
                    LoadFailedView loadFailedView = (LoadFailedView) ViewBindings.findChildViewById(view, i);
                    if (loadFailedView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
                        return new AddMyplanListLayoutBinding((ConstraintLayout) view, materialButton, recyclerView, recyclerView2, loadFailedView, AddMyplanTitleBarLayoutBinding.bind(viewFindChildViewById));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static AddMyplanListLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AddMyplanListLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.add_myplan_list_layout, viewGroup, false);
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
