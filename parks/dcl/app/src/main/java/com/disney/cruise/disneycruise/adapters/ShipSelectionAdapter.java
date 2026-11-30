package com.disney.cruise.disneycruise.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.model.ShipSelectionItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: ShipSelectionAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002 !B8\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR/\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u0006\""}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/ShipSelectionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lcom/disney/cruise/disneycruise/model/ShipSelectionItem;", "shipItems", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "shipItem", "", "wifiPanelCallback", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", Message.Thread.PARENT_ATTRIBUTE_NAME, "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemViewType", "(I)I", "getItemCount", "()I", "Ljava/util/List;", "getShipItems", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function1;", "HeaderViewHolder", "ShipViewHolder", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShipSelectionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final List<ShipSelectionItem> shipItems;
    private final Function1<ShipSelectionItem, Unit> wifiPanelCallback;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position == 0 ? 0 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShipSelectionAdapter(List<ShipSelectionItem> shipItems, Function1<? super ShipSelectionItem, Unit> wifiPanelCallback) {
        Intrinsics.checkNotNullParameter(shipItems, "shipItems");
        Intrinsics.checkNotNullParameter(wifiPanelCallback, "wifiPanelCallback");
        this.shipItems = shipItems;
        this.wifiPanelCallback = wifiPanelCallback;
    }

    /* JADX INFO: compiled from: ShipSelectionAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/ShipSelectionAdapter$HeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class HeaderViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    /* JADX INFO: compiled from: ShipSelectionAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/ShipSelectionAdapter$ShipViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "shipNameText", "Landroid/widget/TextView;", "getShipNameText", "()Landroid/widget/TextView;", "shipImage", "Landroid/widget/ImageView;", "getShipImage", "()Landroid/widget/ImageView;", "shipSelectionContainer", "Landroidx/cardview/widget/CardView;", "getShipSelectionContainer", "()Landroidx/cardview/widget/CardView;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ShipViewHolder extends RecyclerView.ViewHolder {
        private final ImageView shipImage;
        private final TextView shipNameText;
        private final CardView shipSelectionContainer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShipViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = this.itemView.findViewById(R$id.ship_item_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.shipNameText = (TextView) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R$id.ship_item_image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.shipImage = (ImageView) viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(R$id.ship_item_parent);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.shipSelectionContainer = (CardView) viewFindViewById3;
        }

        public final TextView getShipNameText() {
            return this.shipNameText;
        }

        public final ImageView getShipImage() {
            return this.shipImage;
        }

        public final CardView getShipSelectionContainer() {
            return this.shipSelectionContainer;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.ship_selection_header_item, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new HeaderViewHolder(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.ship_selection_item, parent, false);
        Intrinsics.checkNotNull(viewInflate2);
        return new ShipViewHolder(viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ShipViewHolder) {
            final ShipSelectionItem shipSelectionItem = this.shipItems.get(position);
            ShipViewHolder shipViewHolder = (ShipViewHolder) holder;
            shipViewHolder.getShipNameText().setText(shipSelectionItem.getShipName());
            Integer shipImageRes = shipSelectionItem.getShipImageRes();
            if (shipImageRes != null) {
                shipViewHolder.getShipImage().setImageResource(shipImageRes.intValue());
            }
            shipViewHolder.getShipSelectionContainer().setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.ShipSelectionAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShipSelectionAdapter.onBindViewHolder$lambda$1(this.f$0, shipSelectionItem, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1(ShipSelectionAdapter shipSelectionAdapter, ShipSelectionItem shipSelectionItem, View view) {
        shipSelectionAdapter.wifiPanelCallback.invoke(shipSelectionItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.shipItems.size();
    }
}
