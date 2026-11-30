package com.disney.wdpro.android.mdx.views.carousel_party_list;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.squareup.picasso.Picasso;
import java.util.List;
import vk.e;
import vk.g;
import vk.i;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public class a extends RecyclerView.h<C0013a> {
    protected final Context context;
    private final List<b> partyMembers;

    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.views.carousel_party_list.a$a, reason: collision with other inner class name */
    public class C0013a extends RecyclerView.g0 {
        private final ImageView avatar;
        private final TextView name;

        public C0013a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(a.this.c0(), viewGroup, false));
            this.name = (TextView) ((RecyclerView.g0) this).itemView.findViewById(g.sb_detail_party_manage_member_name);
            this.avatar = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(g.sb_detail_party_manage_member_avatar);
        }

        public void d(b bVar) {
            this.name.setText(bVar.b());
            Picasso.get().load(bVar.a()).placeholder(e.mdx_default_avatar).into(this.avatar);
        }
    }

    public a(Context context, List<b> list) {
        this.context = context;
        this.partyMembers = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int c0() {
        return i.sb_party_member_item;
    }

    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0013a c0013a, int i) {
        c0013a.d(this.partyMembers.get(i));
        c0013a.name.setContentDescription(this.partyMembers.get(i).b());
        com.disney.wdpro.support.util.b.k(c0013a.name, k.accessible_party_item, i + 1, this.partyMembers.size());
    }

    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public C0013a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C0013a(viewGroup);
    }

    public int getItemCount() {
        return this.partyMembers.size();
    }
}
