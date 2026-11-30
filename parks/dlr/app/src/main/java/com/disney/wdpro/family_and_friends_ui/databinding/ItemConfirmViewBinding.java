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
public final class ItemConfirmViewBinding implements a {
    public final GlueTextView confirmButtonNo;
    public final GlueTextView confirmButtonYes;
    public final LinearLayout confirmViewContainer;
    public final GlueTextView confirmViewTitleText;
    public final LinearLayout linearLayoutButtonsContainer;
    private final LinearLayout rootView;

    private ItemConfirmViewBinding(LinearLayout linearLayout, GlueTextView glueTextView, GlueTextView glueTextView2, LinearLayout linearLayout2, GlueTextView glueTextView3, LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.confirmButtonNo = glueTextView;
        this.confirmButtonYes = glueTextView2;
        this.confirmViewContainer = linearLayout2;
        this.confirmViewTitleText = glueTextView3;
        this.linearLayoutButtonsContainer = linearLayout3;
    }

    public static ItemConfirmViewBinding bind(View view) {
        int i = R.id.confirm_button_no;
        GlueTextView glueTextView = (GlueTextView) b.a(view, i);
        if (glueTextView != null) {
            i = R.id.confirm_button_yes;
            GlueTextView glueTextView2 = (GlueTextView) b.a(view, i);
            if (glueTextView2 != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = R.id.confirm_view_title_text;
                GlueTextView glueTextView3 = (GlueTextView) b.a(view, i);
                if (glueTextView3 != null) {
                    i = R.id.linear_layout_buttons_container;
                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                    if (linearLayout2 != null) {
                        return new ItemConfirmViewBinding(linearLayout, glueTextView, glueTextView2, linearLayout, glueTextView3, linearLayout2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemConfirmViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemConfirmViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_confirm_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
