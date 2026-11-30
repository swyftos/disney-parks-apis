package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItineraryDayviewPtrHeaderBinding implements a {
    public final LinearLayout ptrAnimationView;
    public final VistaRadialLoader ptrLoader;
    public final TextView ptrLoadingMessage;
    private final LinearLayoutCompat rootView;

    private ItineraryDayviewPtrHeaderBinding(LinearLayoutCompat linearLayoutCompat, LinearLayout linearLayout, VistaRadialLoader vistaRadialLoader, TextView textView) {
        this.rootView = linearLayoutCompat;
        this.ptrAnimationView = linearLayout;
        this.ptrLoader = vistaRadialLoader;
        this.ptrLoadingMessage = textView;
    }

    public static ItineraryDayviewPtrHeaderBinding bind(View view) {
        VistaRadialLoader vistaRadialLoaderA;
        int i = R.id.ptr_animation_view;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null && (vistaRadialLoaderA = b.a(view, (i = R.id.ptr_loader))) != null) {
            i = R.id.ptr_loading_message;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new ItineraryDayviewPtrHeaderBinding((LinearLayoutCompat) view, linearLayout, vistaRadialLoaderA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItineraryDayviewPtrHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryDayviewPtrHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_dayview_ptr_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
