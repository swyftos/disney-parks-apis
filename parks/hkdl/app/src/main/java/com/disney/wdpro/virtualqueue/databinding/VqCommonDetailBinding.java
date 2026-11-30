package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqCommonDetailBinding implements a {
    private final LinearLayout rootView;
    public final TextView vqConflictDetailText;
    public final TextView vqConflictHeaderText;
    public final View vqConflictHeaderTopLine;

    private VqCommonDetailBinding(LinearLayout linearLayout, TextView textView, TextView textView2, View view) {
        this.rootView = linearLayout;
        this.vqConflictDetailText = textView;
        this.vqConflictHeaderText = textView2;
        this.vqConflictHeaderTopLine = view;
    }

    public static VqCommonDetailBinding bind(View view) {
        View viewA;
        int i = R.id.vq_conflict_detail_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.vq_conflict_header_text;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null && (viewA = b.a(view, (i = R.id.vq_conflict_header_top_line))) != null) {
                return new VqCommonDetailBinding((LinearLayout) view, textView, textView2, viewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqCommonDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqCommonDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_common_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
