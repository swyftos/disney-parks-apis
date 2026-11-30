package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u0011B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\r2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u00020\r2\f\u0010\u000b\u001a\b\u0018\u00010\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/delegates/NonUrgentInfoDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/NonUrgentInfoDelegateAdapter$NonUrgentInfoViewHolder;", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TextItem;", "Lcom/disney/wdpro/commons/adapter/a;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ticketcommerce/ui/delegates/NonUrgentInfoDelegateAdapter$NonUrgentInfoViewHolder;", "holder", "textItem", "", "onBindViewHolder", "(Lcom/disney/wdpro/ticketcommerce/ui/delegates/NonUrgentInfoDelegateAdapter$NonUrgentInfoViewHolder;Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TextItem;)V", "onBindViewHolderAccessibility", "NonUrgentInfoViewHolder", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NonUrgentInfoDelegateAdapter implements com.disney.wdpro.commons.adapter.c<NonUrgentInfoViewHolder, TextItem>, com.disney.wdpro.commons.adapter.a<NonUrgentInfoViewHolder, TextItem> {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/delegates/NonUrgentInfoDelegateAdapter$NonUrgentInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/delegates/NonUrgentInfoDelegateAdapter;Landroid/view/ViewGroup;)V", "", "bind", "()V", "Landroid/widget/TextView;", "nonUrgentInfoText", "Landroid/widget/TextView;", "getNonUrgentInfoText", "()Landroid/widget/TextView;", "setNonUrgentInfoText", "(Landroid/widget/TextView;)V", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class NonUrgentInfoViewHolder extends RecyclerView.g0 {

        @Nullable
        private TextView nonUrgentInfoText;
        final /* synthetic */ NonUrgentInfoDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NonUrgentInfoViewHolder(@NotNull NonUrgentInfoDelegateAdapter nonUrgentInfoDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_non_urgent_information, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = nonUrgentInfoDelegateAdapter;
        }

        public final void bind() {
            this.nonUrgentInfoText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.txt_not_urgent_info);
        }

        @Nullable
        public final TextView getNonUrgentInfoText() {
            return this.nonUrgentInfoText;
        }

        public final void setNonUrgentInfoText(@Nullable TextView textView) {
            this.nonUrgentInfoText = textView;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(@Nullable NonUrgentInfoViewHolder holder, @NotNull TextItem textItem) {
        TextView nonUrgentInfoText;
        Intrinsics.checkNotNullParameter(textItem, "textItem");
        if (holder == null || (nonUrgentInfoText = holder.getNonUrgentInfoText()) == null) {
            return;
        }
        nonUrgentInfoText.setText(textItem.getText());
    }

    @NotNull
    public NonUrgentInfoViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new NonUrgentInfoViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull NonUrgentInfoViewHolder holder, @NotNull TextItem textItem) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(textItem, "textItem");
        holder.bind();
        TextView nonUrgentInfoText = holder.getNonUrgentInfoText();
        if (nonUrgentInfoText != null) {
            nonUrgentInfoText.setText(textItem.getText());
        }
    }
}
