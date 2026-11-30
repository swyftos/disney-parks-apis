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
public final class FinderitemRowImportantInfoBinding implements ViewBinding {
    public final View dividerLine;
    public final CustomExpandableTextView expandableTextView;
    private final LinearLayout rootView;
    public final View topDividerLine;

    private FinderitemRowImportantInfoBinding(LinearLayout linearLayout, View view, CustomExpandableTextView customExpandableTextView, View view2) {
        this.rootView = linearLayout;
        this.dividerLine = view;
        this.expandableTextView = customExpandableTextView;
        this.topDividerLine = view2;
    }

    public static FinderitemRowImportantInfoBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.dividerLine;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            i = R.id.expandableTextView;
            CustomExpandableTextView customExpandableTextView = (CustomExpandableTextView) ViewBindings.findChildViewById(view, i);
            if (customExpandableTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.topDividerLine))) != null) {
                return new FinderitemRowImportantInfoBinding((LinearLayout) view, viewFindChildViewById2, customExpandableTextView, viewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderitemRowImportantInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowImportantInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_important_info, viewGroup, false);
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
