package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.ui.delegates.KNoSelectedItemAccessibilityDelegate;
import com.disney.wdpro.ticketcommerce.ui.model.ParkAdapterOptions;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TicketTypeWithParksItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u0012\u0012\b\u0012\u00060\u0003R\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0012\b\u0012\u00060\u0003R\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0005:\u0002\u001b\u001cB\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u00142\n\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0018\u00010\u0003R\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeWithParksViewDelegateAdapter;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/BaseCommerceRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeWithParksViewDelegateAdapter$TicketTypeViewHolder;", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeWithParksViewDelegateAdapter$TicketTypeParkSelectionDelegateListener;", "listener", "Lcom/disney/wdpro/ticketcommerce/ui/util/provider/TicketCommerceResourceProvider;", "ticketCommerceResourceProvider", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeWithParksViewDelegateAdapter$TicketTypeParkSelectionDelegateListener;Lcom/disney/wdpro/ticketcommerce/ui/util/provider/TicketCommerceResourceProvider;Lcom/disney/wdpro/commons/x;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeWithParksViewDelegateAdapter$TicketTypeViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeWithParksViewDelegateAdapter$TicketTypeViewHolder;Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;)V", "onBindViewHolderAccessibility", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeWithParksViewDelegateAdapter$TicketTypeParkSelectionDelegateListener;", "Lcom/disney/wdpro/ticketcommerce/ui/util/provider/TicketCommerceResourceProvider;", "Lcom/disney/wdpro/commons/x;", "TicketTypeViewHolder", "TicketTypeParkSelectionDelegateListener", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KTicketTypeWithParksViewDelegateAdapter extends BaseCommerceRecyclerViewAdapter implements com.disney.wdpro.commons.adapter.c<TicketTypeViewHolder, TicketTypeWithParksItem>, com.disney.wdpro.commons.adapter.a<TicketTypeViewHolder, TicketTypeWithParksItem> {

    @NotNull
    private final TicketTypeParkSelectionDelegateListener listener;

    @NotNull
    private final TicketCommerceResourceProvider ticketCommerceResourceProvider;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeWithParksViewDelegateAdapter$TicketTypeParkSelectionDelegateListener;", "", "onParkSelected", "", "parkItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TicketTypeParkSelectionDelegateListener {
        void onParkSelected(@Nullable ParkItem parkItem);
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeWithParksViewDelegateAdapter$TicketTypeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/ParkAdapter$ParkAdapterListener;", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeWithParksViewDelegateAdapter;Landroid/view/ViewGroup;)V", "", "bind", "()V", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;", "parkItem", "onParkSelected", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;)V", "Landroid/widget/TextView;", CouchbaseResourceConstants.TICKET_TYPE_TITLE, "Landroid/widget/TextView;", "getTicketTypeTitle", "()Landroid/widget/TextView;", "setTicketTypeTitle", "(Landroid/widget/TextView;)V", "ticketTypeDescription", "getTicketTypeDescription", "setTicketTypeDescription", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lcom/disney/wdpro/ticketcommerce/ui/model/ParkAdapterOptions;", "parkAdapterOptions", "Lcom/disney/wdpro/ticketcommerce/ui/model/ParkAdapterOptions;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/ParkAdapter;", "parkAdapter", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/ParkAdapter;", "getParkAdapter", "()Lcom/disney/wdpro/ticketcommerce/ui/adapters/ParkAdapter;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TicketTypeViewHolder extends RecyclerView.g0 implements ParkAdapter.ParkAdapterListener {

        @NotNull
        private final LinearLayoutManager linearLayoutManager;

        @NotNull
        private final ParkAdapter parkAdapter;

        @NotNull
        private final ParkAdapterOptions parkAdapterOptions;

        @NotNull
        private final RecyclerView recyclerView;
        final /* synthetic */ KTicketTypeWithParksViewDelegateAdapter this$0;

        @Nullable
        private TextView ticketTypeDescription;

        @Nullable
        private TextView ticketTypeTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TicketTypeViewHolder(@NotNull KTicketTypeWithParksViewDelegateAdapter kTicketTypeWithParksViewDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ticket_type_with_parks, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            this.this$0 = kTicketTypeWithParksViewDelegateAdapter;
            RecyclerView recyclerViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.recycler_view_park_selection);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            RecyclerView recyclerView = recyclerViewFindViewById;
            this.recyclerView = recyclerView;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(((RecyclerView.g0) this).itemView.getContext(), 1, false);
            this.linearLayoutManager = linearLayoutManager;
            ParkAdapterOptions parkAdapterOptions = new ParkAdapterOptions(false, true, true);
            this.parkAdapterOptions = parkAdapterOptions;
            ParkAdapter parkAdapter = new ParkAdapter(this, kTicketTypeWithParksViewDelegateAdapter.ticketCommerceResourceProvider, parkAdapterOptions, kTicketTypeWithParksViewDelegateAdapter.time);
            this.parkAdapter = parkAdapter;
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(parkAdapter);
        }

        public final void bind() {
            this.ticketTypeTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_ticket_type_title_text);
            this.ticketTypeDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_ticket_type_description_text);
        }

        @NotNull
        public final ParkAdapter getParkAdapter() {
            return this.parkAdapter;
        }

        @Nullable
        public final TextView getTicketTypeDescription() {
            return this.ticketTypeDescription;
        }

        @Nullable
        public final TextView getTicketTypeTitle() {
            return this.ticketTypeTitle;
        }

        @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ParkAdapter.ParkAdapterListener
        public void onParkSelected(@Nullable ParkItem parkItem) {
            this.this$0.listener.onParkSelected(parkItem);
        }

        public final void setTicketTypeDescription(@Nullable TextView textView) {
            this.ticketTypeDescription = textView;
        }

        public final void setTicketTypeTitle(@Nullable TextView textView) {
            this.ticketTypeTitle = textView;
        }
    }

    public KTicketTypeWithParksViewDelegateAdapter(@NotNull TicketTypeParkSelectionDelegateListener ticketTypeParkSelectionDelegateListener, @NotNull TicketCommerceResourceProvider ticketCommerceResourceProvider, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(ticketTypeParkSelectionDelegateListener, "listener");
        Intrinsics.checkNotNullParameter(ticketCommerceResourceProvider, "ticketCommerceResourceProvider");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.listener = ticketTypeParkSelectionDelegateListener;
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.time = xVar;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(@Nullable TicketTypeViewHolder holder, @Nullable TicketTypeWithParksItem item) {
    }

    @NotNull
    public TicketTypeViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new TicketTypeViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull TicketTypeViewHolder holder, @NotNull TicketTypeWithParksItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind();
        ((RecyclerView.g0) holder).itemView.setSelected(item.getIsSelected());
        TextView ticketTypeTitle = holder.getTicketTypeTitle();
        if (ticketTypeTitle != null) {
            ticketTypeTitle.setText(item.getTitle());
        }
        TextView ticketTypeDescription = holder.getTicketTypeDescription();
        if (ticketTypeDescription != null) {
            ticketTypeDescription.setText(item.getDescription());
        }
        holder.getParkAdapter().removeAll();
        holder.getParkAdapter().addParks(item.getParkItemList());
        ((RecyclerView.g0) holder).itemView.setAccessibilityDelegate(new KNoSelectedItemAccessibilityDelegate());
        TextView ticketTypeTitle2 = holder.getTicketTypeTitle();
        if (ticketTypeTitle2 != null) {
            ticketTypeTitle2.setAccessibilityDelegate(new KNoSelectedItemAccessibilityDelegate());
        }
        TextView ticketTypeDescription2 = holder.getTicketTypeDescription();
        if (ticketTypeDescription2 != null) {
            ticketTypeDescription2.setAccessibilityDelegate(new KNoSelectedItemAccessibilityDelegate());
        }
    }
}
