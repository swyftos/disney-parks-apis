package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class CommonLoadingBinding implements a {
    public final Loader createPartyLoader;
    public final ConstraintLayout createPartyLoadingHolder;
    private final RelativeLayout rootView;
    public final RelativeLayout txtMyQueuesEmptyContainer;

    private CommonLoadingBinding(RelativeLayout relativeLayout, Loader loader, ConstraintLayout constraintLayout, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.createPartyLoader = loader;
        this.createPartyLoadingHolder = constraintLayout;
        this.txtMyQueuesEmptyContainer = relativeLayout2;
    }

    public static CommonLoadingBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        int i = R.id.create_party_loader;
        Loader loaderA = b.a(view, i);
        if (loaderA == null || (constraintLayoutA = b.a(view, (i = R.id.create_party_loading_holder))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        RelativeLayout relativeLayout = (RelativeLayout) view;
        return new CommonLoadingBinding(relativeLayout, loaderA, constraintLayoutA, relativeLayout);
    }

    public static CommonLoadingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommonLoadingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.common_loading, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
