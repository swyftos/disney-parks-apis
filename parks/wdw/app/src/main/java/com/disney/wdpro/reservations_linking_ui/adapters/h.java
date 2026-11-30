package com.disney.wdpro.reservations_linking_ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: classes26.dex */
public class h implements com.disney.wdpro.commons.adapter.c<b, com.disney.wdpro.reservations_linking_ui.model.a> {
    private final Context context;

    class a implements l {
        a() {
        }

        @Override // com.disney.wdpro.reservations_linking_ui.adapters.l
        public int getDescriptionResourceId() {
            return -1;
        }

        @Override // com.disney.wdpro.reservations_linking_ui.adapters.l
        public int getTitleResourceId() {
            return s60.h.guest_to_be_added_duplicated_list_friends;
        }

        public int getViewType() {
            return 5;
        }
    }

    public static class b extends RecyclerView.g0 {
        private final ImageView guestDuplicatedAvatar;
        private final TextView guestDuplicatedFullName;

        public b(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.guestDuplicatedFullName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(s60.e.guest_removed_full_name);
            this.guestDuplicatedAvatar = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(s60.e.guest_removed_avatar);
        }
    }

    public h(Context context) {
        this.context = context;
    }

    public static l a() {
        return new a();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, com.disney.wdpro.reservations_linking_ui.model.a aVar) {
        bVar.guestDuplicatedFullName.setText(aVar.a().getFullName());
        Picasso.get().load(aVar.a().getAvatarUrl()).placeholder(s60.d.default_avatar).into(bVar.guestDuplicatedAvatar);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup, s60.g.duplicated_guest_item);
    }
}
