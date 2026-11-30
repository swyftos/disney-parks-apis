package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableCopyParagraphView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemExpandableCopyBinding implements a {
    public final ExpandableCopyParagraphView expandableView;
    public final View fadeView;
    private final RelativeLayout rootView;

    private ItemExpandableCopyBinding(RelativeLayout relativeLayout, ExpandableCopyParagraphView expandableCopyParagraphView, View view) {
        this.rootView = relativeLayout;
        this.expandableView = expandableCopyParagraphView;
        this.fadeView = view;
    }

    public static ItemExpandableCopyBinding bind(View view) {
        View viewA;
        int i = R.id.expandable_view;
        ExpandableCopyParagraphView expandableCopyParagraphView = (ExpandableCopyParagraphView) b.a(view, i);
        if (expandableCopyParagraphView == null || (viewA = b.a(view, (i = R.id.fade_view))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ItemExpandableCopyBinding((RelativeLayout) view, expandableCopyParagraphView, viewA);
    }

    public static ItemExpandableCopyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemExpandableCopyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_expandable_copy, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
