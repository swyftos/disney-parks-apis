package com.disney.wdpro.facilityui.adapters.parkhours;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.l2;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class b implements com.disney.wdpro.commons.adapter.c<C0003b, com.disney.wdpro.commons.adapter.g> {
    private final Context context;

    public static class a implements com.disney.wdpro.commons.adapter.g {
        public int getViewType() {
            return 15508;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.adapters.parkhours.b$b, reason: collision with other inner class name */
    public class C0003b extends RecyclerView.g0 {
        C0003b(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.item_park_hours_disclaimer, viewGroup, false));
            ((RecyclerView.g0) this).itemView.setPadding(b.this.context.getResources().getDimensionPixelSize(g2.park_hours_margin_left), ((RecyclerView.g0) this).itemView.getPaddingTop(), ((RecyclerView.g0) this).itemView.getPaddingRight(), ((RecyclerView.g0) this).itemView.getPaddingBottom());
        }
    }

    @Inject
    public b(Context context) {
        this.context = context;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0003b c0003b, com.disney.wdpro.commons.adapter.g gVar) {
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0003b onCreateViewHolder(ViewGroup viewGroup) {
        return new C0003b(viewGroup);
    }
}
