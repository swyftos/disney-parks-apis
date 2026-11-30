package com.disney.wdpro.facilityui.adapters.parkhours;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.support.views.GlueTextView;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class a<T extends com.disney.wdpro.commons.adapter.g> implements com.disney.wdpro.commons.adapter.c<C0002a, T> {
    protected Context context;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.adapters.parkhours.a$a, reason: collision with other inner class name */
    public static class C0002a extends RecyclerView.g0 {
        protected GlueTextView messageSubtitle;
        protected GlueTextView messageTitle;

        C0002a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.item_park_hours_messages, viewGroup, false));
            this.messageTitle = ((RecyclerView.g0) this).itemView.findViewById(j2.park_hours_message_title);
            this.messageSubtitle = ((RecyclerView.g0) this).itemView.findViewById(j2.park_hours_message_subtitle);
        }
    }

    protected a(Context context) {
        this.context = context;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0002a onCreateViewHolder(ViewGroup viewGroup) {
        return new C0002a(viewGroup);
    }
}
