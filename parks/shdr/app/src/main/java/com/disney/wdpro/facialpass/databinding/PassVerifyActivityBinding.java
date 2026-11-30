package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.support.views.NoScrollViewPager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PassVerifyActivityBinding implements ViewBinding {
    public final NoScrollViewPager facialVerifyViewPager;
    private final LinearLayout rootView;

    private PassVerifyActivityBinding(LinearLayout linearLayout, NoScrollViewPager noScrollViewPager) {
        this.rootView = linearLayout;
        this.facialVerifyViewPager = noScrollViewPager;
    }

    public static PassVerifyActivityBinding bind(View view) {
        int i = R.id.facialVerifyViewPager;
        NoScrollViewPager noScrollViewPager = (NoScrollViewPager) ViewBindings.findChildViewById(view, i);
        if (noScrollViewPager != null) {
            return new PassVerifyActivityBinding((LinearLayout) view, noScrollViewPager);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PassVerifyActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassVerifyActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_verify_activity, viewGroup, false);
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
