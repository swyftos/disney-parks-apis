package com.disney.wdpro.reservations_linking_ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes26.dex */
public class c implements com.disney.wdpro.commons.adapter.c<b, com.disney.wdpro.commons.adapter.g> {
    protected final int color;
    private int layoutResource;

    class a implements com.disney.wdpro.commons.adapter.g {
        a() {
        }

        public int getViewType() {
            return 2;
        }
    }

    public static class b extends RecyclerView.g0 {
        private final View container;
        private final TextView possibleDuplicateText;

        public b(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.container = ((RecyclerView.g0) this).itemView.findViewById(s60.e.background_color_container);
            this.possibleDuplicateText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(s60.e.possible_duplicate_text);
        }
    }

    public c(int i) {
        this.layoutResource = s60.g.background_color_layout;
        this.color = i;
    }

    public static com.disney.wdpro.commons.adapter.g a() {
        return new a();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, com.disney.wdpro.commons.adapter.g gVar) {
        bVar.container.setBackgroundColor(this.color);
        if (bVar.possibleDuplicateText != null) {
            bVar.possibleDuplicateText.setText(com.disney.wdpro.commons.utils.m.a(bVar.possibleDuplicateText.getContext().getString(s60.h.possible_duplicate)));
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup, this.layoutResource);
    }

    public c(int i, int i2) {
        this.color = i;
        this.layoutResource = i2;
    }
}
