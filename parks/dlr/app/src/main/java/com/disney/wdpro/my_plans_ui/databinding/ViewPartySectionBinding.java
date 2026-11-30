package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ViewPartySectionBinding implements a {
    private final LinearLayout rootView;
    public final RecyclerView rvItineraryParty;
    public final GlueTextView tvItineraryDetailPartySize;
    public final TextView tvMyPlansDetailUpdateParty;

    private ViewPartySectionBinding(LinearLayout linearLayout, RecyclerView recyclerView, GlueTextView glueTextView, TextView textView) {
        this.rootView = linearLayout;
        this.rvItineraryParty = recyclerView;
        this.tvItineraryDetailPartySize = glueTextView;
        this.tvMyPlansDetailUpdateParty = textView;
    }

    public static ViewPartySectionBinding bind(View view) {
        GlueTextView glueTextViewA;
        int i = R.id.rv_itinerary_party;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null && (glueTextViewA = b.a(view, (i = R.id.tv_itinerary_detail_party_size))) != null) {
            i = R.id.tv_my_plans_detail_update_party;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new ViewPartySectionBinding((LinearLayout) view, recyclerViewA, glueTextViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewPartySectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewPartySectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_party_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
