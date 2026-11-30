package com.disney.wdpro.ma.support.ma_loader.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.ma_loader.R;
import com.disney.wdpro.support.widget.ProgressWheel;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaLayoutLoaderViewClassicBinding implements a {
    public final TextView elapsedLoaderDescription;
    public final ConstraintLayout loaderContainer;
    public final TextView loaderDescription;
    public final Flow loaderFlow;
    public final TextSwitcher loaderTextSwitcher;
    public final ProgressWheel loaderView;
    private final ConstraintLayout rootView;

    private MaLayoutLoaderViewClassicBinding(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, TextView textView2, Flow flow, TextSwitcher textSwitcher, ProgressWheel progressWheel) {
        this.rootView = constraintLayout;
        this.elapsedLoaderDescription = textView;
        this.loaderContainer = constraintLayout2;
        this.loaderDescription = textView2;
        this.loaderFlow = flow;
        this.loaderTextSwitcher = textSwitcher;
        this.loaderView = progressWheel;
    }

    public static MaLayoutLoaderViewClassicBinding bind(View view) {
        Flow flowA;
        ProgressWheel progressWheelA;
        int i = R.id.elapsedLoaderDescription;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.loaderDescription;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null && (flowA = b.a(view, (i = R.id.loaderFlow))) != null) {
                i = R.id.loaderTextSwitcher;
                TextSwitcher textSwitcher = (TextSwitcher) b.a(view, i);
                if (textSwitcher != null && (progressWheelA = b.a(view, (i = R.id.loaderView))) != null) {
                    return new MaLayoutLoaderViewClassicBinding(constraintLayout, textView, constraintLayout, textView2, flowA, textSwitcher, progressWheelA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaLayoutLoaderViewClassicBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaLayoutLoaderViewClassicBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_layout_loader_view_classic, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
