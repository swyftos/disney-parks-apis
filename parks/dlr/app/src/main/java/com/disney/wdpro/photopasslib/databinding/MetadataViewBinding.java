package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class MetadataViewBinding implements a {
    public final TextView capturedExpirationDate;
    public final TextView encounterName;
    public final RelativeLayout photoPassMetadataDetailContainer;
    public final ScrollView photoPassMetadataScrollview;
    private final ScrollView rootView;
    public final FrameLayout saveShareContainer;
    public final TextView venueName;

    private MetadataViewBinding(ScrollView scrollView, TextView textView, TextView textView2, RelativeLayout relativeLayout, ScrollView scrollView2, FrameLayout frameLayout, TextView textView3) {
        this.rootView = scrollView;
        this.capturedExpirationDate = textView;
        this.encounterName = textView2;
        this.photoPassMetadataDetailContainer = relativeLayout;
        this.photoPassMetadataScrollview = scrollView2;
        this.saveShareContainer = frameLayout;
        this.venueName = textView3;
    }

    public static MetadataViewBinding bind(View view) {
        int i = R.id.captured_expiration_date;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.encounter_name;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.photo_pass_metadata_detail_container;
                RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                if (relativeLayout != null) {
                    ScrollView scrollView = (ScrollView) view;
                    i = R.id.save_share_container;
                    FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                    if (frameLayout != null) {
                        i = R.id.venue_name;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            return new MetadataViewBinding(scrollView, textView, textView2, relativeLayout, scrollView, frameLayout, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MetadataViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MetadataViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.metadata_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
