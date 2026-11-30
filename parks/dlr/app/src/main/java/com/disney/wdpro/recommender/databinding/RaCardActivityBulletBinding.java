package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RaCardActivityBulletBinding implements a {
    private final LinearLayout rootView;
    public final TextView tvBullet;
    public final TextView tvBulletText;

    private RaCardActivityBulletBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.tvBullet = textView;
        this.tvBulletText = textView2;
    }

    public static RaCardActivityBulletBinding bind(View view) {
        int i = R.id.tv_bullet;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.tv_bullet_text;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new RaCardActivityBulletBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static RaCardActivityBulletBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RaCardActivityBulletBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ra_card_activity_bullet, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
