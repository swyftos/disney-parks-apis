package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemLinkWithIconAndDescriptionBinding implements a {
    private final RelativeLayout rootView;
    public final TextView textviewDescription;
    public final TextView textviewIcon;
    public final TextView textviewLink;
    public final RelativeLayout viewBlockoutDatesLayout;

    private ItemLinkWithIconAndDescriptionBinding(RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.textviewDescription = textView;
        this.textviewIcon = textView2;
        this.textviewLink = textView3;
        this.viewBlockoutDatesLayout = relativeLayout2;
    }

    public static ItemLinkWithIconAndDescriptionBinding bind(View view) {
        int i = R.id.textview_description;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.textview_icon;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.textview_link;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    RelativeLayout relativeLayout = (RelativeLayout) view;
                    return new ItemLinkWithIconAndDescriptionBinding(relativeLayout, textView, textView2, textView3, relativeLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemLinkWithIconAndDescriptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemLinkWithIconAndDescriptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_link_with_icon_and_description, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
