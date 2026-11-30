package iy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class j implements s9.a {
    public final TextView itemSummary;
    public final ConstraintLayout itemSummaryContainer;
    public final TextView packagingSelection;
    private final ConstraintLayout rootView;

    private j(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, TextView textView2) {
        this.rootView = constraintLayout;
        this.itemSummary = textView;
        this.itemSummaryContainer = constraintLayout2;
        this.packagingSelection = textView2;
    }

    public static j a(View view) {
        int i = rx.f.itemSummary;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i2 = rx.f.packagingSelection;
            TextView textView2 = (TextView) s9.b.a(view, i2);
            if (textView2 != null) {
                return new j(constraintLayout, textView, constraintLayout, textView2);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static j c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(rx.h.opp_dine_order_detail_item_summary, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
