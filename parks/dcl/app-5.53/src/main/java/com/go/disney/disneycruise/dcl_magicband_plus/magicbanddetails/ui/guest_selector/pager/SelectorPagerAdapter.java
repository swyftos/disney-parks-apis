package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.pager;

import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.R$dimen;
import com.go.disney.disneycruise.dcl_magicband_plus.R$id;
import com.go.disney.disneycruise.dcl_magicband_plus.R$layout;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector.SelectorPagerItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectorPagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\b\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J\u001c\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\u001c\u0010\u0010\u001a\u00020\t2\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000bH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/pager/SelectorPagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/pager/SelectorPagerAdapter$ItemViewHolder;", "<init>", "()V", "selectorPagerItems", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/SelectorPagerItem;", "setItems", "", "getItemCount", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "ItemViewHolder", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class SelectorPagerAdapter extends RecyclerView.Adapter<ItemViewHolder> {
    private List<SelectorPagerItem> selectorPagerItems = CollectionsKt.emptyList();

    public final void setItems(List<SelectorPagerItem> selectorPagerItems) {
        Intrinsics.checkNotNullParameter(selectorPagerItems, "selectorPagerItems");
        this.selectorPagerItems = selectorPagerItems;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.selectorPagerItems.size();
    }

    public ItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ItemViewHolder(this, parent);
    }

    public void onBindViewHolder(ItemViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.selectorPagerItems.get(position));
    }

    /* JADX INFO: compiled from: SelectorPagerAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0007H\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/pager/SelectorPagerAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/pager/SelectorPagerAdapter;Landroid/view/ViewGroup;)V", "shapeDrawable", "Landroid/graphics/drawable/ShapeDrawable;", "createRoundedBoardersRectangle", "bind", "", "selectorPagerItem", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/SelectorPagerItem;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ItemViewHolder extends RecyclerView.ViewHolder {
        private final ShapeDrawable shapeDrawable;
        final /* synthetic */ SelectorPagerAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(SelectorPagerAdapter selectorPagerAdapter, ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, R$layout.item_manage_screen, false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = selectorPagerAdapter;
            ShapeDrawable shapeDrawableCreateRoundedBoardersRectangle = createRoundedBoardersRectangle();
            this.shapeDrawable = shapeDrawableCreateRoundedBoardersRectangle;
            ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.itemColorStripView).setBackground(shapeDrawableCreateRoundedBoardersRectangle);
        }

        private final ShapeDrawable createRoundedBoardersRectangle() {
            float dimension = ((RecyclerView.ViewHolder) this).itemView.getResources().getDimension(R$dimen.hawkeye_card_corner_radius);
            return new ShapeDrawable(new RoundRectShape(new float[]{dimension, dimension, dimension, dimension, dimension, dimension, dimension, dimension}, null, null));
        }

        public final void bind(SelectorPagerItem selectorPagerItem) {
            Intrinsics.checkNotNullParameter(selectorPagerItem, "selectorPagerItem");
            View view = ((RecyclerView.ViewHolder) this).itemView;
            this.shapeDrawable.getPaint().setColor(-1);
            ((TextView) view.findViewById(R$id.itemTextView)).setText(selectorPagerItem.getText().getText());
        }
    }
}
