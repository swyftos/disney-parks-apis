package com.disney.wdpro.eservices_ui.folio.detail.adapter.delegates;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.folio.databinding.FolioTransactionItemBinding;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.view.TransactionViewModel;
import com.disney.wdpro.eservices_ui.key.utils.KeyNewRelicUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/TransactionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/TransactionDelegateAdapter$TransactionViewHolder;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/TransactionViewModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/TransactionDelegateAdapter$TransactionViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/TransactionDelegateAdapter$TransactionViewHolder;Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/TransactionViewModel;)V", "TransactionViewHolder", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TransactionDelegateAdapter implements c<TransactionViewHolder, TransactionViewModel> {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0014\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u001a\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/TransactionDelegateAdapter$TransactionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/folio/databinding/FolioTransactionItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/TransactionDelegateAdapter;Lcom/disney/wdpro/eservices_ui/folio/databinding/FolioTransactionItemBinding;)V", "Landroid/view/View;", "parent", "Landroid/view/View;", "getParent", "()Landroid/view/View;", "contentParent", "getContentParent", "Landroidx/appcompat/widget/AppCompatTextView;", "description", "Landroidx/appcompat/widget/AppCompatTextView;", "getDescription", "()Landroidx/appcompat/widget/AppCompatTextView;", "amount", "getAmount", "time", "getTime", "transactionType", "getTransactionType", "transactionBy", "getTransactionBy", KeyNewRelicUtils.DK_ROOM_NUMBER_KEY, "getRoomNumber", "Landroid/widget/ImageView;", "divider", "Landroid/widget/ImageView;", "getDivider", "()Landroid/widget/ImageView;", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TransactionViewHolder extends RecyclerView.g0 {

        @NotNull
        private final AppCompatTextView amount;

        @NotNull
        private final View contentParent;

        @NotNull
        private final AppCompatTextView description;

        @NotNull
        private final ImageView divider;

        @NotNull
        private final View parent;

        @NotNull
        private final AppCompatTextView roomNumber;
        final /* synthetic */ TransactionDelegateAdapter this$0;

        @NotNull
        private final AppCompatTextView time;

        @NotNull
        private final AppCompatTextView transactionBy;

        @NotNull
        private final AppCompatTextView transactionType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TransactionViewHolder(@NotNull TransactionDelegateAdapter transactionDelegateAdapter, FolioTransactionItemBinding folioTransactionItemBinding) {
            super(folioTransactionItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(folioTransactionItemBinding, "binding");
            this.this$0 = transactionDelegateAdapter;
            ConstraintLayout constraintLayout = folioTransactionItemBinding.transactionSection;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "transactionSection");
            this.parent = constraintLayout;
            ConstraintLayout constraintLayout2 = folioTransactionItemBinding.transactionSectionContent;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "transactionSectionContent");
            this.contentParent = constraintLayout2;
            AppCompatTextView appCompatTextView = folioTransactionItemBinding.transactionDescription;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "transactionDescription");
            this.description = appCompatTextView;
            AppCompatTextView appCompatTextView2 = folioTransactionItemBinding.transactionAmount;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "transactionAmount");
            this.amount = appCompatTextView2;
            AppCompatTextView appCompatTextView3 = folioTransactionItemBinding.transactionDate;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView3, "transactionDate");
            this.time = appCompatTextView3;
            AppCompatTextView appCompatTextView4 = folioTransactionItemBinding.transactionType;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView4, "transactionType");
            this.transactionType = appCompatTextView4;
            AppCompatTextView appCompatTextView5 = folioTransactionItemBinding.transactionBy;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView5, "transactionBy");
            this.transactionBy = appCompatTextView5;
            AppCompatTextView appCompatTextView6 = folioTransactionItemBinding.transactionRoom;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView6, "transactionRoom");
            this.roomNumber = appCompatTextView6;
            ImageView imageView = folioTransactionItemBinding.itemDivider;
            Intrinsics.checkNotNullExpressionValue(imageView, "itemDivider");
            this.divider = imageView;
        }

        @NotNull
        public final AppCompatTextView getAmount() {
            return this.amount;
        }

        @NotNull
        public final View getContentParent() {
            return this.contentParent;
        }

        @NotNull
        public final AppCompatTextView getDescription() {
            return this.description;
        }

        @NotNull
        public final ImageView getDivider() {
            return this.divider;
        }

        @NotNull
        public final View getParent() {
            return this.parent;
        }

        @NotNull
        public final AppCompatTextView getRoomNumber() {
            return this.roomNumber;
        }

        @NotNull
        public final AppCompatTextView getTime() {
            return this.time;
        }

        @NotNull
        public final AppCompatTextView getTransactionBy() {
            return this.transactionBy;
        }

        @NotNull
        public final AppCompatTextView getTransactionType() {
            return this.transactionType;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public TransactionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FolioTransactionItemBinding folioTransactionItemBindingInflate = FolioTransactionItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(folioTransactionItemBindingInflate, "inflate(...)");
        return new TransactionViewHolder(this, folioTransactionItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull TransactionViewHolder holder, @NotNull TransactionViewModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getDescription().setText(item.getDescription());
        holder.getAmount().setText(item.getAmount());
        holder.getTime().setText(item.getTime());
        holder.getTransactionType().setText(item.getType());
        if (!TextUtils.isEmpty(item.getBy())) {
            holder.getTransactionBy().setText(item.getBy());
            holder.getTransactionBy().setVisibility(0);
        } else {
            holder.getTransactionBy().setVisibility(4);
        }
        if (!TextUtils.isEmpty(item.getRoomNumber())) {
            holder.getRoomNumber().setText(item.getRoomNumber());
            holder.getRoomNumber().setVisibility(0);
        } else {
            holder.getRoomNumber().setVisibility(8);
        }
        holder.getDivider().setVisibility(item.isLastItemOnSection() ? 4 : 0);
        holder.getParent().setContentDescription(item.getContentDescription());
        holder.getContentParent().setContentDescription(item.getTransactionContentDescription());
    }
}
