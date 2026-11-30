package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.virtualqueue.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VqMyQueuesPartyGuestBinding implements a {
    public final ImageView guestIcon;
    public final TextView guestId;
    public final TextView guestName;
    public final TextView guestPeptasiaIcon;
    private final LinearLayout rootView;
    public final LinearLayout vqMyQueuesPartyGuestContainer;

    private VqMyQueuesPartyGuestBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.guestIcon = imageView;
        this.guestId = textView;
        this.guestName = textView2;
        this.guestPeptasiaIcon = textView3;
        this.vqMyQueuesPartyGuestContainer = linearLayout2;
    }

    public static VqMyQueuesPartyGuestBinding bind(View view) {
        int i = R.id.guestIcon;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.guestId;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.guestName;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.guestPeptasiaIcon;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        return new VqMyQueuesPartyGuestBinding(linearLayout, imageView, textView, textView2, textView3, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqMyQueuesPartyGuestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqMyQueuesPartyGuestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_my_queues_party_guest, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
