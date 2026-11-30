package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceShowtimeSelectionBinding implements a {
    public final ImageView imageView;
    public final RecyclerView recyclerView;
    private final LinearLayout rootView;
    public final TextView tvDurations;
    public final TextView tvLocation;
    public final TextView tvNoAvailable;
    public final TextView tvReminder;
    public final TextView tvShow;
    public final TextView tvShowtime;

    private CommerceShowtimeSelectionBinding(LinearLayout linearLayout, ImageView imageView, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = linearLayout;
        this.imageView = imageView;
        this.recyclerView = recyclerView;
        this.tvDurations = textView;
        this.tvLocation = textView2;
        this.tvNoAvailable = textView3;
        this.tvReminder = textView4;
        this.tvShow = textView5;
        this.tvShowtime = textView6;
    }

    public static CommerceShowtimeSelectionBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.imageView;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null && (recyclerViewA = b.a(view, (i = R.id.recyclerView))) != null) {
            i = R.id.tvDurations;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.tvLocation;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.tvNoAvailable;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.tvReminder;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            i = R.id.tvShow;
                            TextView textView5 = (TextView) b.a(view, i);
                            if (textView5 != null) {
                                i = R.id.tvShowtime;
                                TextView textView6 = (TextView) b.a(view, i);
                                if (textView6 != null) {
                                    return new CommerceShowtimeSelectionBinding((LinearLayout) view, imageView, recyclerViewA, textView, textView2, textView3, textView4, textView5, textView6);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceShowtimeSelectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceShowtimeSelectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_showtime_selection, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
