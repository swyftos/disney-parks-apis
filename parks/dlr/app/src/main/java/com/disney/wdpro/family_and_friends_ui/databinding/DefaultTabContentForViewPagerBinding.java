package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class DefaultTabContentForViewPagerBinding implements a {
    private final TextView rootView;
    public final TextView tabTitle;

    private DefaultTabContentForViewPagerBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.tabTitle = textView2;
    }

    public static DefaultTabContentForViewPagerBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new DefaultTabContentForViewPagerBinding(textView, textView);
    }

    public static DefaultTabContentForViewPagerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DefaultTabContentForViewPagerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.default_tab_content_for_view_pager, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
