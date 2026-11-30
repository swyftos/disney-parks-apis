package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.ticketcommerce.R;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes28.dex */
public class VistaLoaderAdapter<T extends com.disney.wdpro.commons.adapter.g> implements com.disney.wdpro.commons.adapter.c<VistaLoaderAdapterViewHolder, T> {
    private final String className;
    private final int layoutId;
    private final String title;
    VistaLoaderAdapterViewHolder viewHolder;

    public static class VistaLoaderAdapterViewHolder extends RecyclerView.g0 {
        final VistaRadialLoader vistaRadialLoader;

        public VistaLoaderAdapterViewHolder(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.vistaRadialLoader = ((RecyclerView.g0) this).itemView.findViewById(R.id.vista_radial_spinner);
        }
    }

    public VistaLoaderAdapter(int i, String str, String str2) {
        this.layoutId = i;
        this.title = str;
        this.className = str2;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void stopVistaSpinner() {
        VistaLoaderAdapterViewHolder vistaLoaderAdapterViewHolder = this.viewHolder;
        if (vistaLoaderAdapterViewHolder != null) {
            vistaLoaderAdapterViewHolder.vistaRadialLoader.stop();
        }
    }

    public VistaLoaderAdapterViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new VistaLoaderAdapterViewHolder(viewGroup, this.layoutId);
    }

    public void onBindViewHolder(VistaLoaderAdapterViewHolder vistaLoaderAdapterViewHolder, T t) {
        this.viewHolder = vistaLoaderAdapterViewHolder;
        try {
            vistaLoaderAdapterViewHolder.vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(this.title, (String) null, (Integer) null), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null), new com.disney.wdpro.support.radial_spinner.a("Loader", this.className, com.disney.wdpro.analytics.t.c.COMMERCE, com.disney.wdpro.analytics.t.b.PARTIAL, Collections.EMPTY_MAP));
            vistaLoaderAdapterViewHolder.vistaRadialLoader.u();
        } catch (NullPointerException e) {
            e.getMessage();
        }
    }
}
