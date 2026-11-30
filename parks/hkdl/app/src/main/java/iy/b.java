package iy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements s9.a {
    public final a newOrderButtonLayout;
    private final ConstraintLayout rootView;

    private b(ConstraintLayout constraintLayout, a aVar) {
        this.rootView = constraintLayout;
        this.newOrderButtonLayout = aVar;
    }

    public static b a(View view) {
        int i = rx.f.new_order_button_layout;
        View viewA = s9.b.a(view, i);
        if (viewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new b((ConstraintLayout) view, a.a(viewA));
    }

    public static b c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(rx.h.mobile_order_my_orders_new_order_item, viewGroup, false);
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
