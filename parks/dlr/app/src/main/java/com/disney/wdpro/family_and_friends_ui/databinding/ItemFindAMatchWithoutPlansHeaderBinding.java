package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemFindAMatchWithoutPlansHeaderBinding implements a {
    public final GlueTextView headerText;
    private final LinearLayout rootView;

    private ItemFindAMatchWithoutPlansHeaderBinding(LinearLayout linearLayout, GlueTextView glueTextView) {
        this.rootView = linearLayout;
        this.headerText = glueTextView;
    }

    public static ItemFindAMatchWithoutPlansHeaderBinding bind(View view) {
        int i = R.id.header_text;
        GlueTextView glueTextView = (GlueTextView) b.a(view, i);
        if (glueTextView != null) {
            return new ItemFindAMatchWithoutPlansHeaderBinding((LinearLayout) view, glueTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemFindAMatchWithoutPlansHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemFindAMatchWithoutPlansHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_find_a_match_without_plans_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
