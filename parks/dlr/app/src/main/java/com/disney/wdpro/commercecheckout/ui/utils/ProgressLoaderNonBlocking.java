package com.disney.wdpro.commercecheckout.ui.utils;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ProgressLoaderNonBlocking extends LinearLayout {
    private final VistaRadialLoader loader;

    public ProgressLoaderNonBlocking(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.loader = LayoutInflater.from(context).inflate(R.layout.ticket_sales_progress_loader_non_blocking_view, (ViewGroup) this, true).findViewById(R.id.radial_vista_loader);
    }

    public VistaRadialLoader getRadialLoaderView() {
        return this.loader;
    }
}
