package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemImportantInformationSectionBinding implements a {
    public final View leftMargin;
    public final CardView parentLayout;
    private final CardView rootView;
    public final TextView textviewDescription;
    public final TextView textviewTitle;
    public final TextView viewCalendarCta;

    private ItemImportantInformationSectionBinding(CardView cardView, View view, CardView cardView2, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = cardView;
        this.leftMargin = view;
        this.parentLayout = cardView2;
        this.textviewDescription = textView;
        this.textviewTitle = textView2;
        this.viewCalendarCta = textView3;
    }

    public static ItemImportantInformationSectionBinding bind(View view) {
        int i = R.id.left_margin;
        View viewA = b.a(view, i);
        if (viewA != null) {
            CardView cardView = (CardView) view;
            i = R.id.textview_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.textview_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.view_calendar_cta;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new ItemImportantInformationSectionBinding(cardView, viewA, cardView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemImportantInformationSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemImportantInformationSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_important_information_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
