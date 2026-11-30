package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.decorators.VerticalMarginDecorator;
import com.disney.wdpro.ticketcommerce.ui.viewitems.SelectTicketTypeItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TicketTypeItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0017\u0018B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeDelegateAdapter$TicketTypeSelectionViewHolder;", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/SelectTicketTypeItem;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeDelegateAdapter$TicketTypeDelegateListener;", "listener", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeDelegateAdapter$TicketTypeDelegateListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeDelegateAdapter$TicketTypeSelectionViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeDelegateAdapter$TicketTypeSelectionViewHolder;Lcom/disney/wdpro/ticketcommerce/ui/viewitems/SelectTicketTypeItem;)V", "unselectAllTicketTypes", "()V", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeDelegateAdapter$TicketTypeDelegateListener;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeAdapter;", "ticketTypeAdapter", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeAdapter;", "TicketTypeSelectionViewHolder", "TicketTypeDelegateListener", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KTicketTypeDelegateAdapter implements com.disney.wdpro.commons.adapter.c<TicketTypeSelectionViewHolder, SelectTicketTypeItem> {

    @NotNull
    private final TicketTypeDelegateListener listener;
    private KTicketTypeAdapter ticketTypeAdapter;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeDelegateAdapter$TicketTypeDelegateListener;", "", "onTicketTypeSelected", "", "ticketTypeItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;", "position", "", "onLearnMoreClicked", "generalDynamicDescription", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TicketTypeDelegateListener {
        void onLearnMoreClicked(@NotNull GeneralDynamicDescription generalDynamicDescription);

        void onTicketTypeSelected(@NotNull TicketTypeItem ticketTypeItem, int position);
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeDelegateAdapter$TicketTypeSelectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeAdapter$TicketTypeAdapterListener;", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeDelegateAdapter;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/SelectTicketTypeItem;", "item", "", "setupOnScrollListener", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/SelectTicketTypeItem;)V", "restoreState", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;", "ticketTypeItem", "onTicketTypeSelected", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;)V", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;", "generalDynamicDescription", "onLearnMoreClicked", "(Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$v;", "onScrollListener", "Landroidx/recyclerview/widget/RecyclerView$v;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TicketTypeSelectionViewHolder extends RecyclerView.g0 implements KTicketTypeAdapter.TicketTypeAdapterListener {

        @NotNull
        private final LinearLayoutManager linearLayoutManager;

        @Nullable
        private RecyclerView.v onScrollListener;

        @NotNull
        private final RecyclerView recyclerView;
        final /* synthetic */ KTicketTypeDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TicketTypeSelectionViewHolder(@NotNull KTicketTypeDelegateAdapter kTicketTypeDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ticket_type_selection, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            this.this$0 = kTicketTypeDelegateAdapter;
            RecyclerView recyclerViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.recycler_view_ticket_type);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            RecyclerView recyclerView = recyclerViewFindViewById;
            this.recyclerView = recyclerView;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(((RecyclerView.g0) this).itemView.getContext(), 1, false);
            this.linearLayoutManager = linearLayoutManager;
            kTicketTypeDelegateAdapter.ticketTypeAdapter = new KTicketTypeAdapter(this);
            recyclerView.addItemDecoration(new VerticalMarginDecorator(((RecyclerView.g0) this).itemView.getContext().getResources().getDimensionPixelOffset(R.dimen.margin_xlarge)));
            recyclerView.setLayoutManager(linearLayoutManager);
            RecyclerView.h hVar = kTicketTypeDelegateAdapter.ticketTypeAdapter;
            if (hVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ticketTypeAdapter");
                hVar = null;
            }
            recyclerView.setAdapter(hVar);
        }

        @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketTypeAdapter.TicketTypeAdapterListener
        public void onLearnMoreClicked(@NotNull GeneralDynamicDescription generalDynamicDescription) {
            Intrinsics.checkNotNullParameter(generalDynamicDescription, "generalDynamicDescription");
            this.this$0.listener.onLearnMoreClicked(generalDynamicDescription);
        }

        @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketTypeAdapter.TicketTypeAdapterListener
        public void onTicketTypeSelected(@NotNull TicketTypeItem ticketTypeItem) {
            Intrinsics.checkNotNullParameter(ticketTypeItem, "ticketTypeItem");
            int adapterPosition = getAdapterPosition();
            if (adapterPosition != -1) {
                this.this$0.listener.onTicketTypeSelected(ticketTypeItem, adapterPosition);
            }
        }

        public final void restoreState(@NotNull SelectTicketTypeItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getRecyclerViewState() != null) {
                this.linearLayoutManager.onRestoreInstanceState(item.getRecyclerViewState());
            }
        }

        public final void setupOnScrollListener(@NotNull final SelectTicketTypeItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (this.onScrollListener == null) {
                RecyclerView.v vVar = new RecyclerView.v() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.KTicketTypeDelegateAdapter$TicketTypeSelectionViewHolder$setupOnScrollListener$1
                    public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        super.onScrollStateChanged(recyclerView, newState);
                        if (newState == 0) {
                            item.setRecyclerViewState(this.linearLayoutManager.onSaveInstanceState());
                        }
                    }
                };
                this.onScrollListener = vVar;
                RecyclerView recyclerView = this.recyclerView;
                Intrinsics.checkNotNull(vVar, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.OnScrollListener");
                recyclerView.addOnScrollListener(vVar);
            }
        }
    }

    public KTicketTypeDelegateAdapter(@NotNull TicketTypeDelegateListener ticketTypeDelegateListener) {
        Intrinsics.checkNotNullParameter(ticketTypeDelegateListener, "listener");
        this.listener = ticketTypeDelegateListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void unselectAllTicketTypes() {
        KTicketTypeAdapter kTicketTypeAdapter = this.ticketTypeAdapter;
        if (kTicketTypeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ticketTypeAdapter");
            kTicketTypeAdapter = null;
        }
        kTicketTypeAdapter.unselectAllTicketTypes();
    }

    @NotNull
    public TicketTypeSelectionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new TicketTypeSelectionViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull TicketTypeSelectionViewHolder holder, @NotNull SelectTicketTypeItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        KTicketTypeAdapter kTicketTypeAdapter = this.ticketTypeAdapter;
        KTicketTypeAdapter kTicketTypeAdapter2 = null;
        if (kTicketTypeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ticketTypeAdapter");
            kTicketTypeAdapter = null;
        }
        kTicketTypeAdapter.removeAll();
        KTicketTypeAdapter kTicketTypeAdapter3 = this.ticketTypeAdapter;
        if (kTicketTypeAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ticketTypeAdapter");
        } else {
            kTicketTypeAdapter2 = kTicketTypeAdapter3;
        }
        kTicketTypeAdapter2.addTicketTypes(item.getTicketTypeItemList());
        holder.setupOnScrollListener(item);
        holder.restoreState(item);
    }
}
