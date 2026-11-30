package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.PinnedSectionListView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MenuListLayoutBinding implements ViewBinding {
    public final PinnedSectionListView menuList;
    private final LinearLayout rootView;

    private MenuListLayoutBinding(LinearLayout linearLayout, PinnedSectionListView pinnedSectionListView) {
        this.rootView = linearLayout;
        this.menuList = pinnedSectionListView;
    }

    public static MenuListLayoutBinding bind(View view) {
        int i = R.id.menu_list;
        PinnedSectionListView pinnedSectionListView = (PinnedSectionListView) ViewBindings.findChildViewById(view, i);
        if (pinnedSectionListView != null) {
            return new MenuListLayoutBinding((LinearLayout) view, pinnedSectionListView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MenuListLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MenuListLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.menu_list_layout, viewGroup, false);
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
