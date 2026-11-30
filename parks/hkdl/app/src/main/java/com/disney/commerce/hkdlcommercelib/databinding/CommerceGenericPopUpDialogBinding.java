package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceGenericPopUpDialogBinding implements a {
    public final HyperionButton bottomButton;
    public final LinearLayout buttonContainer;
    public final HyperionButton confirmButton;
    public final ConstraintLayout container;
    public final HyperionButton leftButton;
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final TextView title;

    private CommerceGenericPopUpDialogBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, LinearLayout linearLayout, HyperionButton hyperionButton2, ConstraintLayout constraintLayout2, HyperionButton hyperionButton3, RecyclerView recyclerView, TextView textView) {
        this.rootView = constraintLayout;
        this.bottomButton = hyperionButton;
        this.buttonContainer = linearLayout;
        this.confirmButton = hyperionButton2;
        this.container = constraintLayout2;
        this.leftButton = hyperionButton3;
        this.recyclerView = recyclerView;
        this.title = textView;
    }

    public static CommerceGenericPopUpDialogBinding bind(View view) {
        HyperionButton hyperionButtonA;
        RecyclerView recyclerViewA;
        int i = R.id.bottomButton;
        HyperionButton hyperionButtonA2 = b.a(view, i);
        if (hyperionButtonA2 != null) {
            i = R.id.buttonContainer;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (hyperionButtonA = b.a(view, (i = R.id.confirmButton))) != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.leftButton;
                HyperionButton hyperionButtonA3 = b.a(view, i);
                if (hyperionButtonA3 != null && (recyclerViewA = b.a(view, (i = R.id.recyclerView))) != null) {
                    i = R.id.title;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        return new CommerceGenericPopUpDialogBinding(constraintLayout, hyperionButtonA2, linearLayout, hyperionButtonA, constraintLayout, hyperionButtonA3, recyclerViewA, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceGenericPopUpDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceGenericPopUpDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_generic_pop_up_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
