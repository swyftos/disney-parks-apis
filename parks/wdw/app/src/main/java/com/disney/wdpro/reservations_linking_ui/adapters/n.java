package com.disney.wdpro.reservations_linking_ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.reservations_linking_ui.model.AddedFriendModel;

/* JADX INFO: loaded from: classes26.dex */
public class n implements com.disney.wdpro.commons.adapter.c<b, AddedFriendModel> {

    class a implements l {
        a() {
        }

        @Override // com.disney.wdpro.reservations_linking_ui.adapters.l
        public int getDescriptionResourceId() {
            return -1;
        }

        @Override // com.disney.wdpro.reservations_linking_ui.adapters.l
        public int getTitleResourceId() {
            return s60.h.guest_to_be_added_duplicated;
        }

        public int getViewType() {
            return 6;
        }
    }

    public static class b extends RecyclerView.g0 {
        private final TextView newGuestFullName;

        public b(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.newGuestFullName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(s60.e.guest_removed_full_name);
        }
    }

    public static l a() {
        return new a();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, AddedFriendModel addedFriendModel) {
        bVar.newGuestFullName.setText(com.disney.wdpro.reservations_linking_ui.util.f.b(addedFriendModel.b(), addedFriendModel.d()));
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup, s60.g.duplicated_guest_item);
    }
}
