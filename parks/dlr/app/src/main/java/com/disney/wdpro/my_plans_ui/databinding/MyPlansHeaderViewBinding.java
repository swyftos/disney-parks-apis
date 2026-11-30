package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import androidx.appcompat.widget.Toolbar;
import com.disney.wdpro.my_plans_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansHeaderViewBinding implements a {
    private final LinearLayout rootView;
    public final View snowballHeaderHr;
    public final RelativeLayout snowballHeaderRightContainer;
    public final TextSwitcher snowballHeaderScreenName;
    public final Toolbar snowballToolbar;

    private MyPlansHeaderViewBinding(LinearLayout linearLayout, View view, RelativeLayout relativeLayout, TextSwitcher textSwitcher, Toolbar toolbar) {
        this.rootView = linearLayout;
        this.snowballHeaderHr = view;
        this.snowballHeaderRightContainer = relativeLayout;
        this.snowballHeaderScreenName = textSwitcher;
        this.snowballToolbar = toolbar;
    }

    public static MyPlansHeaderViewBinding bind(View view) {
        Toolbar toolbarA;
        int i = R.id.snowball_header_hr;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.snowball_header_right_container;
            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
            if (relativeLayout != null) {
                i = R.id.snowball_header_screen_name;
                TextSwitcher textSwitcher = (TextSwitcher) b.a(view, i);
                if (textSwitcher != null && (toolbarA = b.a(view, (i = R.id.snowball_toolbar))) != null) {
                    return new MyPlansHeaderViewBinding((LinearLayout) view, viewA, relativeLayout, textSwitcher, toolbarA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MyPlansHeaderViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyPlansHeaderViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.my_plans_header_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
