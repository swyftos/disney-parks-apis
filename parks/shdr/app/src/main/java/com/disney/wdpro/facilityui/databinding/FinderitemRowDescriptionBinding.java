package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.views.CustomExpandableTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderitemRowDescriptionBinding implements ViewBinding {
    public final View bottomDividerLine;
    public final CustomExpandableTextView expandableTextView;
    public final LinearLayout finderDetailDescription;
    public final View guidelineView;
    private final LinearLayout rootView;

    private FinderitemRowDescriptionBinding(LinearLayout linearLayout, View view, CustomExpandableTextView customExpandableTextView, LinearLayout linearLayout2, View view2) {
        this.rootView = linearLayout;
        this.bottomDividerLine = view;
        this.expandableTextView = customExpandableTextView;
        this.finderDetailDescription = linearLayout2;
        this.guidelineView = view2;
    }

    public static FinderitemRowDescriptionBinding bind(View view) {
        int i = R.id.bottomDividerLine;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R.id.expandableTextView;
            CustomExpandableTextView customExpandableTextView = (CustomExpandableTextView) ViewBindings.findChildViewById(view, i);
            if (customExpandableTextView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = R.id.guidelineView;
                View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
                if (viewFindChildViewById2 != null) {
                    return new FinderitemRowDescriptionBinding(linearLayout, viewFindChildViewById, customExpandableTextView, linearLayout, viewFindChildViewById2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderitemRowDescriptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowDescriptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_description, viewGroup, false);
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
