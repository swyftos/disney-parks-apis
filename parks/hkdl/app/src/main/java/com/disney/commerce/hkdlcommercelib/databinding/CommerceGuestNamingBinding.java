package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceGuestNamingBinding implements a {
    public final CommerceBottomButtonsBinding bottomButtons;
    private final LinearLayout rootView;
    public final RecyclerView rvInput;
    public final HKDLToolbar toolBar;
    public final TextView tvLabel;

    private CommerceGuestNamingBinding(LinearLayout linearLayout, CommerceBottomButtonsBinding commerceBottomButtonsBinding, RecyclerView recyclerView, HKDLToolbar hKDLToolbar, TextView textView) {
        this.rootView = linearLayout;
        this.bottomButtons = commerceBottomButtonsBinding;
        this.rvInput = recyclerView;
        this.toolBar = hKDLToolbar;
        this.tvLabel = textView;
    }

    public static CommerceGuestNamingBinding bind(View view) {
        int i = R.id.bottomButtons;
        View viewA = b.a(view, i);
        if (viewA != null) {
            CommerceBottomButtonsBinding commerceBottomButtonsBindingBind = CommerceBottomButtonsBinding.bind(viewA);
            i = R.id.rvInput;
            RecyclerView recyclerViewA = b.a(view, i);
            if (recyclerViewA != null) {
                i = R.id.toolBar;
                HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                if (hKDLToolbar != null) {
                    i = R.id.tvLabel;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        return new CommerceGuestNamingBinding((LinearLayout) view, commerceBottomButtonsBindingBind, recyclerViewA, hKDLToolbar, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceGuestNamingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceGuestNamingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_guest_naming, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
