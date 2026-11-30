package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdluilib.view.imagestyletextlayout.ImageStyleTextLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceOptionPickerBinding implements a {
    public final LinearLayout container;
    public final TextView emptyOptionsLabel;
    public final RecyclerView recyclerView;
    private final LinearLayout rootView;
    public final ImageStyleTextLayout subtitle;
    public final TextView title;

    private CommerceOptionPickerBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, RecyclerView recyclerView, ImageStyleTextLayout imageStyleTextLayout, TextView textView2) {
        this.rootView = linearLayout;
        this.container = linearLayout2;
        this.emptyOptionsLabel = textView;
        this.recyclerView = recyclerView;
        this.subtitle = imageStyleTextLayout;
        this.title = textView2;
    }

    public static CommerceOptionPickerBinding bind(View view) {
        RecyclerView recyclerViewA;
        ImageStyleTextLayout imageStyleTextLayoutA;
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.emptyOptionsLabel;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (recyclerViewA = b.a(view, (i = R.id.recyclerView))) != null && (imageStyleTextLayoutA = b.a(view, (i = R.id.subtitle))) != null) {
            i = R.id.title;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new CommerceOptionPickerBinding(linearLayout, linearLayout, textView, recyclerViewA, imageStyleTextLayoutA, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceOptionPickerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceOptionPickerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_option_picker, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
