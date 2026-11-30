package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqMyQueuesPtrHeaderBinding implements a {
    public final TextView loadingMessage;
    public final VistaRadialLoader ptrLoader;
    private final LinearLayout rootView;

    private VqMyQueuesPtrHeaderBinding(LinearLayout linearLayout, TextView textView, VistaRadialLoader vistaRadialLoader) {
        this.rootView = linearLayout;
        this.loadingMessage = textView;
        this.ptrLoader = vistaRadialLoader;
    }

    public static VqMyQueuesPtrHeaderBinding bind(View view) {
        int i = R.id.loadingMessage;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.ptrLoader;
            VistaRadialLoader vistaRadialLoader = (VistaRadialLoader) b.a(view, i);
            if (vistaRadialLoader != null) {
                return new VqMyQueuesPtrHeaderBinding((LinearLayout) view, textView, vistaRadialLoader);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqMyQueuesPtrHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqMyQueuesPtrHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_my_queues_ptr_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
