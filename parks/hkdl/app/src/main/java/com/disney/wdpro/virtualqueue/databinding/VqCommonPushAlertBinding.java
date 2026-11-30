package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqCommonPushAlertBinding implements a {
    public final Button alertCta;
    public final TextView alertDetail;
    public final TextView alertIcon;
    private final ConstraintLayout rootView;
    public final ConstraintLayout vqPushAlertContainer;

    private VqCommonPushAlertBinding(ConstraintLayout constraintLayout, Button button, TextView textView, TextView textView2, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.alertCta = button;
        this.alertDetail = textView;
        this.alertIcon = textView2;
        this.vqPushAlertContainer = constraintLayout2;
    }

    public static VqCommonPushAlertBinding bind(View view) {
        int i = R.id.alertCta;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.alertDetail;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.alertIcon;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    return new VqCommonPushAlertBinding(constraintLayout, button, textView, textView2, constraintLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqCommonPushAlertBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqCommonPushAlertBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_common_push_alert, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
