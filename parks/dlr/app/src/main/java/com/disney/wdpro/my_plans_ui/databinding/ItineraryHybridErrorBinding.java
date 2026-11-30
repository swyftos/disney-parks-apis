package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ItineraryHybridErrorBinding implements a {
    public final GlueTextView hybridErrorBody;
    public final GlueTextView hybridErrorTitle;
    private final LinearLayout rootView;

    private ItineraryHybridErrorBinding(LinearLayout linearLayout, GlueTextView glueTextView, GlueTextView glueTextView2) {
        this.rootView = linearLayout;
        this.hybridErrorBody = glueTextView;
        this.hybridErrorTitle = glueTextView2;
    }

    public static ItineraryHybridErrorBinding bind(View view) {
        GlueTextView glueTextViewA;
        int i = R.id.hybrid_error_body;
        GlueTextView glueTextViewA2 = b.a(view, i);
        if (glueTextViewA2 == null || (glueTextViewA = b.a(view, (i = R.id.hybrid_error_title))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ItineraryHybridErrorBinding((LinearLayout) view, glueTextViewA2, glueTextViewA);
    }

    public static ItineraryHybridErrorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryHybridErrorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_hybrid_error, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
