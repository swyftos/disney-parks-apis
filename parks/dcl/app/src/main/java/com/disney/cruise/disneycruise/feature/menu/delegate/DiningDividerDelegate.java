package com.disney.cruise.disneycruise.feature.menu.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: DiningDividerDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/delegate/DiningDividerDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/disney/cruise/disneycruise/feature/menu/delegate/DiningDividerDelegate$ViewHolder;", "", "<init>", "()V", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "marginPixels", "ViewHolder", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DiningDividerDelegate implements Delegate<ViewHolder, Integer> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Integer num) {
        onBindViewHolder((ViewHolder) viewHolder, num.intValue());
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, int marginPixels) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(marginPixels);
    }

    /* JADX INFO: compiled from: DiningDividerDelegate.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/delegate/DiningDividerDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/cruise/disneycruise/feature/menu/delegate/DiningDividerDelegate;Landroid/view/ViewGroup;)V", "horizontalView", "Landroid/view/View;", Bind.ELEMENT, "", "marginPixels", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private View horizontalView;
        final /* synthetic */ DiningDividerDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(DiningDividerDelegate diningDividerDelegate, ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.dining_view_divider, parent, false));
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.this$0 = diningDividerDelegate;
            View viewFindViewById = this.itemView.findViewById(R$id.horizontal_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.horizontalView = viewFindViewById;
        }

        public final void bind(int marginPixels) {
            ViewGroup.LayoutParams layoutParams = this.horizontalView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(marginPixels, 0, marginPixels, 0);
            this.horizontalView.setLayoutParams(marginLayoutParams);
        }
    }
}
