package com.disney.wdpro.secommerce.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.support.radial_spinner.LoaderReportModel;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoaderModel;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoaderTextModel;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.h;
import java.util.Collections;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class VistaLoaderAdapter<T extends g> implements c<VistaLoaderAdapterViewHolder, T> {
    private final String className;
    private final int layoutId;
    private final String title;
    VistaLoaderAdapterViewHolder viewHolder;

    public static class VistaLoaderAdapterViewHolder extends RecyclerView.g0 {
        final VistaRadialLoader vistaRadialLoader;

        public VistaLoaderAdapterViewHolder(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.vistaRadialLoader = (VistaRadialLoader) ((RecyclerView.g0) this).itemView.findViewById(R.id.se_vista_radial_spinner);
        }
    }

    public VistaLoaderAdapter(int i, String str, String str2) {
        this.layoutId = i;
        this.title = str;
        this.className = str2;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void stopVistaSpinner() throws NoWhenBranchMatchedException {
        VistaLoaderAdapterViewHolder vistaLoaderAdapterViewHolder = this.viewHolder;
        if (vistaLoaderAdapterViewHolder != null) {
            vistaLoaderAdapterViewHolder.vistaRadialLoader.stop();
        }
    }

    public VistaLoaderAdapterViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new VistaLoaderAdapterViewHolder(viewGroup, this.layoutId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(VistaLoaderAdapterViewHolder vistaLoaderAdapterViewHolder, T t) throws NoWhenBranchMatchedException {
        this.viewHolder = vistaLoaderAdapterViewHolder;
        try {
            vistaLoaderAdapterViewHolder.vistaRadialLoader.i(new VistaRadialLoaderModel(VistaRadialLoaderModel.DEFAULT_LOTTIE_PATH, new VistaRadialLoaderTextModel(this.title, null, null), h.LARGE, f.STACKED, d.LOTTIE, null, null), new LoaderReportModel("Loader", this.className, t.c.COMMERCE, t.b.PARTIAL, Collections.EMPTY_MAP));
            vistaLoaderAdapterViewHolder.vistaRadialLoader.u();
        } catch (NullPointerException e) {
            e.getMessage();
        }
    }
}
