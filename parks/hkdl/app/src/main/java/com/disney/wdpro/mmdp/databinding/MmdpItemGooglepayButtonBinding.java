package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.mmdp.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpItemGooglepayButtonBinding implements a {
    public final AddToGooglewalletButtonBinding googlePayButton;
    private final ConstraintLayout rootView;

    private MmdpItemGooglepayButtonBinding(ConstraintLayout constraintLayout, AddToGooglewalletButtonBinding addToGooglewalletButtonBinding) {
        this.rootView = constraintLayout;
        this.googlePayButton = addToGooglewalletButtonBinding;
    }

    public static MmdpItemGooglepayButtonBinding bind(View view) {
        int i = R.id.googlePayButton;
        View viewA = b.a(view, i);
        if (viewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new MmdpItemGooglepayButtonBinding((ConstraintLayout) view, AddToGooglewalletButtonBinding.bind(viewA));
    }

    public static MmdpItemGooglepayButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpItemGooglepayButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_item_googlepay_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
