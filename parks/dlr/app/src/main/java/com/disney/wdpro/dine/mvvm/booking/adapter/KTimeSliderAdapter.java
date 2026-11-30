package com.disney.wdpro.dine.mvvm.booking.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.databinding.ViewDineUiReservationModifyTimeBinding;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001f B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0016¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter$TimeViewHolder;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter$OnTimeSelectedListener;", "onTimeSelectedListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter$OnTimeSelectedListener;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter$TimeViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter$TimeViewHolder;I)V", "", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderItem;", "newItems", "setItems", "(Ljava/util/List;)V", "getItemCount", "()I", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter$OnTimeSelectedListener;", "items", "Ljava/util/List;", "getItems$dine_ui_release", "()Ljava/util/List;", "setItems$dine_ui_release", "TimeViewHolder", "OnTimeSelectedListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KTimeSliderAdapter extends RecyclerView.h<TimeViewHolder> {

    @NotNull
    private List<KTimeSliderItem> items = CollectionsKt.emptyList();

    @Nullable
    private final OnTimeSelectedListener onTimeSelectedListener;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter$OnTimeSelectedListener;", "", "onTimeSelected", "", "adapterPosition", "", "timeItem", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderItem;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnTimeSelectedListener {
        void onTimeSelected(int adapterPosition, @NotNull KTimeSliderItem timeItem);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter$TimeViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/ViewDineUiReservationModifyTimeBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter;Landroid/view/ViewGroup;)V", "bind", "", "timeItem", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderItem;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nKTimeSliderAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KTimeSliderAdapter.kt\ncom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter$TimeViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n20#2:53\n1586#3:54\n1661#3,3:55\n*S KotlinDebug\n*F\n+ 1 KTimeSliderAdapter.kt\ncom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter$TimeViewHolder\n*L\n17#1:53\n25#1:54\n25#1:55,3\n*E\n"})
    public final class TimeViewHolder extends LayoutViewHolder<ViewDineUiReservationModifyTimeBinding> {
        final /* synthetic */ KTimeSliderAdapter this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public TimeViewHolder(@NotNull KTimeSliderAdapter kTimeSliderAdapter, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = kTimeSliderAdapter;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            ViewDineUiReservationModifyTimeBinding viewDineUiReservationModifyTimeBindingInflate = ViewDineUiReservationModifyTimeBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewDineUiReservationModifyTimeBindingInflate, "create(...)");
            super(viewDineUiReservationModifyTimeBindingInflate);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(KTimeSliderAdapter kTimeSliderAdapter, TimeViewHolder timeViewHolder, KTimeSliderItem kTimeSliderItem, View view) {
            OnTimeSelectedListener onTimeSelectedListener = kTimeSliderAdapter.onTimeSelectedListener;
            if (onTimeSelectedListener != null) {
                onTimeSelectedListener.onTimeSelected(timeViewHolder.getAdapterPosition(), kTimeSliderItem);
            }
            List<KTimeSliderItem> items$dine_ui_release = kTimeSliderAdapter.getItems$dine_ui_release();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items$dine_ui_release, 10));
            Iterator<T> it = items$dine_ui_release.iterator();
            while (it.hasNext()) {
                ((KTimeSliderItem) it.next()).setSelected(false);
                arrayList.add(Unit.INSTANCE);
            }
            kTimeSliderItem.setSelected(true);
            kTimeSliderAdapter.notifyItemRangeChanged(0, kTimeSliderAdapter.getItems$dine_ui_release().size());
        }

        public final void bind$dine_ui_release(@NotNull final KTimeSliderItem timeItem) {
            Intrinsics.checkNotNullParameter(timeItem, "timeItem");
            Button root = getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setText(timeItem.getTimeLabel());
            root.setSelected(timeItem.getIsSelected());
            final KTimeSliderAdapter kTimeSliderAdapter = this.this$0;
            root.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KTimeSliderAdapter.TimeViewHolder.bind$lambda$0(kTimeSliderAdapter, this, timeItem, view);
                }
            });
        }
    }

    public KTimeSliderAdapter(@Nullable OnTimeSelectedListener onTimeSelectedListener) {
        this.onTimeSelectedListener = onTimeSelectedListener;
    }

    public int getItemCount() {
        return this.items.size();
    }

    @NotNull
    public final List<KTimeSliderItem> getItems$dine_ui_release() {
        return this.items;
    }

    public final void setItems(@NotNull List<KTimeSliderItem> newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        this.items = newItems;
        notifyDataSetChanged();
    }

    public final void setItems$dine_ui_release(@NotNull List<KTimeSliderItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public void onBindViewHolder(@NotNull TimeViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind$dine_ui_release(this.items.get(position));
    }

    @NotNull
    public TimeViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new TimeViewHolder(this, parent);
    }
}
