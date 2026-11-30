package com.disney.wdpro.reservations_linking_ui.adapters;

import android.content.Context;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.disney.wdpro.reservations_linking_ui.model.AddedFriendModel;
import com.google.common.collect.q1;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public class b extends RecyclerView.h<RecyclerView.g0> implements e.InterfaceC0009e {
    private final m1<com.disney.wdpro.commons.adapter.c> delegateAdapters;
    private d listener;
    private final m.b loadingItem;
    private final List<com.disney.wdpro.commons.adapter.g> items = q1.i();
    private l headerGuestToBeAdded = n.a();
    private l headerDuplicatedGuestsList = h.a();
    private com.disney.wdpro.commons.adapter.g backgroundColor = com.disney.wdpro.reservations_linking_ui.adapters.c.a();
    private com.disney.wdpro.commons.adapter.g alertContainer = new a();

    class a implements com.disney.wdpro.commons.adapter.g {
        a() {
        }

        public int getViewType() {
            return 8;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.adapters.b$b, reason: collision with other inner class name */
    class C0007b extends m.b {
        C0007b() {
        }

        @Override // com.disney.wdpro.reservations_linking_ui.adapters.m.b
        public int getViewType() {
            return 7;
        }
    }

    class c implements com.google.common.base.k<SuggestedFriend, com.disney.wdpro.reservations_linking_ui.model.a> {
        c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.disney.wdpro.reservations_linking_ui.model.a apply(SuggestedFriend suggestedFriend) {
            return new com.disney.wdpro.reservations_linking_ui.model.a(suggestedFriend);
        }
    }

    public interface d {
        void addGuestAnyway();

        void doNotAddGuest();
    }

    public b(Context context, d dVar) {
        this.listener = dVar;
        m1<com.disney.wdpro.commons.adapter.c> m1Var = new m1<>(8);
        this.delegateAdapters = m1Var;
        m1Var.k(this.alertContainer.getViewType(), new com.disney.wdpro.reservations_linking_ui.adapters.c(context.getResources().getColor(s60.b.white_background), s60.g.reservations_guest_duplicated_alert));
        m1Var.k(this.backgroundColor.getViewType(), new com.disney.wdpro.reservations_linking_ui.adapters.c(context.getResources().getColor(s60.b.white_background)));
        m1Var.k(this.headerGuestToBeAdded.getViewType(), new s(context));
        m1Var.k(1, new n());
        m1Var.k(this.headerDuplicatedGuestsList.getViewType(), new s(context));
        m1Var.k(4, new h(context));
        m1Var.k(e.b().getViewType(), new e(this));
        m1Var.k(7, new m(false, s60.g.reservations_linking_item_loading_complete_screen));
        this.loadingItem = new C0007b();
    }

    private void b0() {
        this.items.add(this.alertContainer);
    }

    private void c0() {
        this.items.add(e.b());
        notifyItemInserted(this.items.size() - 1);
    }

    private void d0(List<SuggestedFriend> list) {
        int size = this.items.size();
        this.items.add(this.headerDuplicatedGuestsList);
        this.items.addAll(f0(list));
        notifyItemRangeInserted(size, list.size() + 1);
    }

    private void e0(AddedFriendModel addedFriendModel) {
        int size = this.items.size();
        this.items.add(this.backgroundColor);
        this.items.add(this.headerGuestToBeAdded);
        this.items.add(addedFriendModel);
        notifyItemRangeInserted(size, size + 2);
    }

    private List<com.disney.wdpro.reservations_linking_ui.model.a> f0(List<SuggestedFriend> list) {
        return q1.o(list, new c());
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.e.InterfaceC0009e
    public void a0() {
        this.listener.addGuestAnyway();
    }

    public void g0(AddedFriendModel addedFriendModel, List<SuggestedFriend> list) {
        int size = this.items.size();
        this.items.clear();
        notifyItemRangeRemoved(0, size);
        b0();
        e0(addedFriendModel);
        d0(list);
        c0();
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int i) {
        return this.items.get(i).getViewType();
    }

    public void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        com.disney.wdpro.commons.adapter.g gVar = this.items.get(i);
        ((com.disney.wdpro.commons.adapter.c) this.delegateAdapters.e(gVar.getViewType())).onBindViewHolder(g0Var, gVar);
    }

    public RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return ((com.disney.wdpro.commons.adapter.c) this.delegateAdapters.e(i)).onCreateViewHolder(viewGroup);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.e.InterfaceC0009e
    public void p() {
        this.listener.doNotAddGuest();
    }

    public void showLoading(String str) {
        this.loadingItem.a(str);
        if (this.items.contains(this.loadingItem)) {
            notifyItemChanged(this.items.indexOf(this.loadingItem));
            return;
        }
        int size = this.items.size();
        this.items.clear();
        notifyItemRangeRemoved(0, size);
        this.items.add(this.loadingItem);
        notifyItemChanged(this.items.indexOf(this.loadingItem));
    }
}
