package com.disney.wdpro.eservices_ui.folio.detail.adapter.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.folio.databinding.FolioTransactionDateBinding;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.view.FolioSection;
import com.disney.wdpro.support.sticky_header.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u0018\u0012\u000e\u0012\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0011B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\r2\u0010\u0010\u000b\u001a\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0010\u001a\u00020\r2\u0010\u0010\u000b\u001a\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/DateHeaderAdapter;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/FolioSection;", "T", "Lcom/disney/wdpro/support/sticky_header/f;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/DateHeaderAdapter$SectionViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/DateHeaderAdapter$SectionViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/DateHeaderAdapter$SectionViewHolder;Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/FolioSection;)V", "onBindStickyHeaderViewHolder", "SectionViewHolder", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DateHeaderAdapter<T extends FolioSection> implements f<DateHeaderAdapter<T>.SectionViewHolder, T> {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/DateHeaderAdapter$SectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/folio/databinding/FolioTransactionDateBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/DateHeaderAdapter;Lcom/disney/wdpro/eservices_ui/folio/databinding/FolioTransactionDateBinding;)V", "Landroidx/appcompat/widget/AppCompatTextView;", "fulfillmentDate", "Landroidx/appcompat/widget/AppCompatTextView;", "getFulfillmentDate", "()Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/view/View;", "bottomShadow", "Landroid/view/View;", "getBottomShadow", "()Landroid/view/View;", "sectionParent", "getSectionParent", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SectionViewHolder extends RecyclerView.g0 {

        @NotNull
        private final View bottomShadow;

        @NotNull
        private final AppCompatTextView fulfillmentDate;

        @NotNull
        private final View sectionParent;
        final /* synthetic */ DateHeaderAdapter<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SectionViewHolder(@NotNull DateHeaderAdapter dateHeaderAdapter, FolioTransactionDateBinding folioTransactionDateBinding) {
            super(folioTransactionDateBinding.getRoot());
            Intrinsics.checkNotNullParameter(folioTransactionDateBinding, "binding");
            this.this$0 = dateHeaderAdapter;
            AppCompatTextView appCompatTextView = folioTransactionDateBinding.transactionDate;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "transactionDate");
            this.fulfillmentDate = appCompatTextView;
            ImageView imageView = folioTransactionDateBinding.myPlansStickyHeaderShadow;
            Intrinsics.checkNotNullExpressionValue(imageView, "myPlansStickyHeaderShadow");
            this.bottomShadow = imageView;
            ConstraintLayout constraintLayout = folioTransactionDateBinding.transactionSection;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "transactionSection");
            this.sectionParent = constraintLayout;
        }

        @NotNull
        public final View getBottomShadow() {
            return this.bottomShadow;
        }

        @NotNull
        public final AppCompatTextView getFulfillmentDate() {
            return this.fulfillmentDate;
        }

        @NotNull
        public final View getSectionParent() {
            return this.sectionParent;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindStickyHeaderViewHolder(@NotNull DateHeaderAdapter<T>.SectionViewHolder holder, T item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        onBindViewHolder((DateHeaderAdapter<T>.SectionViewHolder) holder, (FolioSection) item);
        holder.getBottomShadow().setVisibility(0);
    }

    @NotNull
    public DateHeaderAdapter<T>.SectionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FolioTransactionDateBinding folioTransactionDateBindingInflate = FolioTransactionDateBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(folioTransactionDateBindingInflate, "inflate(...)");
        return new SectionViewHolder(this, folioTransactionDateBindingInflate);
    }

    public void onBindViewHolder(@NotNull DateHeaderAdapter<T>.SectionViewHolder holder, T item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getFulfillmentDate().setText(item != null ? item.getSectionText() : null);
        holder.getFulfillmentDate().setContentDescription(item != null ? item.getDateHeaderContentDescription() : null);
        holder.getSectionParent().setContentDescription(item != null ? item.getAccessibilitySectionText() : null);
        holder.getBottomShadow().setVisibility(8);
    }
}
