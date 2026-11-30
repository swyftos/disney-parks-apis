package com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.add_guest;

import android.content.Context;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.disney.wdpro.reservations_linking_ui.adapters.e;
import com.disney.wdpro.reservations_linking_ui.adapters.h;
import com.disney.wdpro.reservations_linking_ui.adapters.l;
import com.disney.wdpro.reservations_linking_ui.adapters.n;
import com.disney.wdpro.reservations_linking_ui.adapters.s;
import com.disney.wdpro.reservations_linking_ui.model.AddedFriendModel;
import com.google.common.base.k;
import com.google.common.collect.q1;
import java.util.List;
import vk.i;

/* JADX INFO: loaded from: classes32.dex */
public class b extends RecyclerView.h<RecyclerView.g0> implements e.e {
    private static final int ONE_FRIEND_ADDED_PLUS_HEADERS_COUNT = 3;
    private final m1<com.disney.wdpro.commons.adapter.c> delegateAdapters;
    private c listener;
    private final com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.a.b loadingItem;
    private final List<g> items = q1.i();
    private l headerGuestToBeAdded = n.a();
    private l headerDuplicatedGuestsList = h.a();
    private g backgroundColor = com.disney.wdpro.reservations_linking_ui.adapters.c.a();
    private g alertContainer = new g() { // from class: com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.add_guest.a
        public final int getViewType() {
            return b.b0();
        }
    };

    class a extends com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.a.b {
        a() {
        }

        @Override // com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.a.b
        public int getViewType() {
            return 10076;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.add_guest.b$b, reason: collision with other inner class name */
    class C0031b implements k<SuggestedFriend, com.disney.wdpro.reservations_linking_ui.model.a> {
        C0031b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.disney.wdpro.reservations_linking_ui.model.a apply(SuggestedFriend suggestedFriend) {
            return new com.disney.wdpro.reservations_linking_ui.model.a(suggestedFriend);
        }
    }

    public interface c {
        void addGuestAnyway();

        void doNotAddGuest();
    }

    public b(Context context, c cVar) {
        this.listener = cVar;
        m1<com.disney.wdpro.commons.adapter.c> m1Var = new m1<>(7);
        this.delegateAdapters = m1Var;
        m1Var.k(this.alertContainer.getViewType(), new com.disney.wdpro.reservations_linking_ui.adapters.c(androidx.core.content.a.getColor(context, vk.c.mdx_background), s60.g.reservations_guest_duplicated_alert));
        m1Var.k(this.backgroundColor.getViewType(), new com.disney.wdpro.reservations_linking_ui.adapters.c(androidx.core.content.a.getColor(context, vk.c.mdx_background)));
        m1Var.k(this.headerGuestToBeAdded.getViewType(), new s(context));
        m1Var.k(1, new n());
        m1Var.k(this.headerDuplicatedGuestsList.getViewType(), new s(context));
        m1Var.k(4, new h(context));
        m1Var.k(e.b().getViewType(), new e(this));
        m1Var.k(10076, new com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.a(false, i.item_loading_complete_screen));
        this.loadingItem = new a();
    }

    public static /* synthetic */ int b0() {
        return 10054;
    }

    private void c0() {
        this.items.add(this.alertContainer);
    }

    private void d0() {
        this.items.add(e.b());
        notifyItemInserted(this.items.size() - 1);
    }

    private void e0(List<SuggestedFriend> list) {
        int size = this.items.size();
        this.items.add(this.headerDuplicatedGuestsList);
        this.items.addAll(g0(list));
        notifyItemRangeInserted(size, list.size() + 1);
    }

    private void f0(AddedFriendModel addedFriendModel) {
        int size = this.items.size();
        this.items.add(this.backgroundColor);
        this.items.add(this.headerGuestToBeAdded);
        this.items.add(addedFriendModel);
        notifyItemRangeInserted(size, 3);
    }

    private List<com.disney.wdpro.reservations_linking_ui.model.a> g0(List<SuggestedFriend> list) {
        return q1.o(list, new C0031b());
    }

    public void a0() {
        this.listener.addGuestAnyway();
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int i) {
        return this.items.get(i).getViewType();
    }

    public void h0(AddedFriendModel addedFriendModel, List<SuggestedFriend> list) {
        int size = this.items.size();
        this.items.clear();
        notifyItemRangeRemoved(0, size);
        c0();
        f0(addedFriendModel);
        e0(list);
        d0();
    }

    public void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        g gVar = this.items.get(i);
        ((com.disney.wdpro.commons.adapter.c) this.delegateAdapters.e(gVar.getViewType())).onBindViewHolder(g0Var, gVar);
    }

    public RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return ((com.disney.wdpro.commons.adapter.c) this.delegateAdapters.e(i)).onCreateViewHolder(viewGroup);
    }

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
