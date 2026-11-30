package com.disney.wdpro.reservations_linking_ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.squareup.picasso.Picasso;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes26.dex */
@Singleton
public class o extends RecyclerView.h<a> {
    private final Context context;
    private List<com.disney.wdpro.reservations_linking_ui.model.j> partyMembers;

    public class a extends RecyclerView.g0 {
        private final ImageView avatar;
        private final Context context;
        private final TextView name;

        public a(Context context, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(s60.g.party_member_item, viewGroup, false));
            this.name = (TextView) ((RecyclerView.g0) this).itemView.findViewById(s60.e.detail_party_manage_member_name);
            this.avatar = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(s60.e.detail_party_manage_member_avatar);
            this.context = context;
        }

        public void c(com.disney.wdpro.reservations_linking_ui.model.j jVar, int i) {
            this.name.setText(jVar.b());
            Picasso.get().load(jVar.a()).placeholder(s60.d.default_avatar).into(this.avatar);
            ((RecyclerView.g0) this).itemView.setContentDescription(jVar.b());
            com.disney.wdpro.support.util.b.k(((RecyclerView.g0) this).itemView, s60.h.accessible_party_item, i + 1, o.this.getItemCount());
        }
    }

    @Inject
    public o(Context context) {
        this.context = context;
    }

    public void b0(List<com.disney.wdpro.reservations_linking_ui.model.j> list) {
        this.partyMembers = list;
    }

    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        aVar.c(this.partyMembers.get(i), i);
    }

    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(this.context, viewGroup);
    }

    public int getItemCount() {
        List<com.disney.wdpro.reservations_linking_ui.model.j> list = this.partyMembers;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
}
