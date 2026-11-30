package com.disney.wdpro.eservices_ui.dine_plans.history.adapters.delegate;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.dine_plans.databinding.DiningPlanHistoryDateBinding;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DinePlansHistorySection;
import com.disney.wdpro.support.sticky_header.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u0018\u0012\u000e\u0012\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0011B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\r2\u0010\u0010\u000b\u001a\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0010\u001a\u00020\r2\u0010\u0010\u000b\u001a\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/DateHeaderAdapter;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection;", "T", "Lcom/disney/wdpro/support/sticky_header/f;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/DateHeaderAdapter$SectionViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/DateHeaderAdapter$SectionViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/DateHeaderAdapter$SectionViewHolder;Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection;)V", "onBindStickyHeaderViewHolder", "SectionViewHolder", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DateHeaderAdapter<T extends DinePlansHistorySection> implements f<DateHeaderAdapter<T>.SectionViewHolder, T> {

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/DateHeaderAdapter$SectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/dine_plans/databinding/DiningPlanHistoryDateBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/delegate/DateHeaderAdapter;Lcom/disney/wdpro/eservices_ui/dine_plans/databinding/DiningPlanHistoryDateBinding;)V", "item", "", "bind", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection;)V", "Landroidx/appcompat/widget/AppCompatTextView;", "fulfillmentDate", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/widget/ImageView;", "bottomShadow", "Landroid/widget/ImageView;", "getBottomShadow", "()Landroid/widget/ImageView;", "Landroid/widget/LinearLayout;", "sectionParent", "Landroid/widget/LinearLayout;", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SectionViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ImageView bottomShadow;

        @NotNull
        private final AppCompatTextView fulfillmentDate;

        @NotNull
        private final LinearLayout sectionParent;
        final /* synthetic */ DateHeaderAdapter<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SectionViewHolder(@NotNull DateHeaderAdapter dateHeaderAdapter, DiningPlanHistoryDateBinding diningPlanHistoryDateBinding) {
            super(diningPlanHistoryDateBinding.getRoot());
            Intrinsics.checkNotNullParameter(diningPlanHistoryDateBinding, "binding");
            this.this$0 = dateHeaderAdapter;
            AppCompatTextView appCompatTextView = diningPlanHistoryDateBinding.transactionDate;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "transactionDate");
            this.fulfillmentDate = appCompatTextView;
            ImageView imageView = diningPlanHistoryDateBinding.myPlansStickyHeaderShadow;
            Intrinsics.checkNotNullExpressionValue(imageView, "myPlansStickyHeaderShadow");
            this.bottomShadow = imageView;
            LinearLayout linearLayout = diningPlanHistoryDateBinding.transactionSection;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "transactionSection");
            this.sectionParent = linearLayout;
        }

        public final void bind(T item) {
            this.fulfillmentDate.setText(item != null ? item.getSectionText() : null);
            this.fulfillmentDate.setContentDescription(item != null ? item.getDateHeaderContentDescription() : null);
            this.sectionParent.setContentDescription(item != null ? item.getAccessibilitySectionText() : null);
            this.bottomShadow.setVisibility(8);
        }

        @NotNull
        public final ImageView getBottomShadow() {
            return this.bottomShadow;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindStickyHeaderViewHolder(@NotNull DateHeaderAdapter<T>.SectionViewHolder holder, T item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        onBindViewHolder((DateHeaderAdapter<T>.SectionViewHolder) holder, (DinePlansHistorySection) item);
        holder.getBottomShadow().setVisibility(0);
    }

    @NotNull
    public DateHeaderAdapter<T>.SectionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DiningPlanHistoryDateBinding diningPlanHistoryDateBindingInflate = DiningPlanHistoryDateBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(diningPlanHistoryDateBindingInflate, "inflate(...)");
        return new SectionViewHolder(this, diningPlanHistoryDateBindingInflate);
    }

    public void onBindViewHolder(@NotNull DateHeaderAdapter<T>.SectionViewHolder holder, T item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(item);
    }
}
