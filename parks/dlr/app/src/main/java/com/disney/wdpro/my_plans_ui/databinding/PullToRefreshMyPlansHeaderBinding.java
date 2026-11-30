package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.widget.ProgressWheel;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class PullToRefreshMyPlansHeaderBinding implements a {
    public final ProgressWheel myPlansLoader;
    private final LinearLayout rootView;
    public final TextView textviewPtrMessage;

    private PullToRefreshMyPlansHeaderBinding(LinearLayout linearLayout, ProgressWheel progressWheel, TextView textView) {
        this.rootView = linearLayout;
        this.myPlansLoader = progressWheel;
        this.textviewPtrMessage = textView;
    }

    public static PullToRefreshMyPlansHeaderBinding bind(View view) {
        int i = R.id.my_plans_loader;
        ProgressWheel progressWheelA = b.a(view, i);
        if (progressWheelA != null) {
            i = R.id.textview_ptr_message;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new PullToRefreshMyPlansHeaderBinding((LinearLayout) view, progressWheelA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PullToRefreshMyPlansHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PullToRefreshMyPlansHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pull_to_refresh_my_plans_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
