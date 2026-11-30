package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppMenuSubCategoryItemBinding implements a {
    public final TextView itemCarrotIcon;
    public final RelativeLayout itemContainer;
    public final TextView itemCount;
    public final TextView itemTitle;
    private final CardView rootView;

    private OppMenuSubCategoryItemBinding(CardView cardView, TextView textView, RelativeLayout relativeLayout, TextView textView2, TextView textView3) {
        this.rootView = cardView;
        this.itemCarrotIcon = textView;
        this.itemContainer = relativeLayout;
        this.itemCount = textView2;
        this.itemTitle = textView3;
    }

    public static OppMenuSubCategoryItemBinding bind(View view) {
        int i = R.id.item_carrot_icon;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.item_container;
            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
            if (relativeLayout != null) {
                i = R.id.item_count;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.item_title;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new OppMenuSubCategoryItemBinding((CardView) view, textView, relativeLayout, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppMenuSubCategoryItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppMenuSubCategoryItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_menu_sub_category_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
