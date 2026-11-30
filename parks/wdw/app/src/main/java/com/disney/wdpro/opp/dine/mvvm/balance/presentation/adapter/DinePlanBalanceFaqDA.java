package com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.databinding.OppDinePlanBalanceFaqItemBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00172\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003\u0018\u0019\u0017B\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqDA$DinePlanBalanceFaqViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqRecyclerModel;", "Landroid/view/View$OnClickListener;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqDA$DinePlanBalanceFaqViewActions;", "dinePlanBalanceFaqViewActions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqDA$DinePlanBalanceFaqViewActions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqDA$DinePlanBalanceFaqViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqDA$DinePlanBalanceFaqViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqRecyclerModel;)V", "Landroid/view/View;", "view", "onClick", "(Landroid/view/View;)V", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqDA$DinePlanBalanceFaqViewActions;", "Companion", "DinePlanBalanceFaqViewHolder", "DinePlanBalanceFaqViewActions", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanBalanceFaqDA implements c<DinePlanBalanceFaqViewHolder, DinePlanBalanceFaqRecyclerModel>, View.OnClickListener {
    public static final int VIEW_TYPE = 2803;

    @Nullable
    private final DinePlanBalanceFaqViewActions dinePlanBalanceFaqViewActions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqDA$DinePlanBalanceFaqViewActions;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onFaqClick", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DinePlanBalanceFaqViewActions {
        void onFaqClick();
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqDA$DinePlanBalanceFaqViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDinePlanBalanceFaqItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqDA;Lcom/disney/wdpro/opp/dine/databinding/OppDinePlanBalanceFaqItemBinding;)V", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqRecyclerModel;", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "charSequence", "setAccessibilityFaq", "(Ljava/lang/CharSequence;)V", "Landroid/widget/TextView;", "faq", "Landroid/widget/TextView;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class DinePlanBalanceFaqViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView faq;
        final /* synthetic */ DinePlanBalanceFaqDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DinePlanBalanceFaqViewHolder(@NotNull DinePlanBalanceFaqDA dinePlanBalanceFaqDA, OppDinePlanBalanceFaqItemBinding oppDinePlanBalanceFaqItemBinding) {
            super(oppDinePlanBalanceFaqItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDinePlanBalanceFaqItemBinding, "binding");
            this.this$0 = dinePlanBalanceFaqDA;
            TextView textView = oppDinePlanBalanceFaqItemBinding.faqTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "faqTextView");
            this.faq = textView;
        }

        public final void bind(@NotNull DinePlanBalanceFaqRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.faq.setText(item.getFaqQuestionsBTA());
            this.faq.setContentDescription(item.getFaqQuestionsBTA());
            this.faq.setOnClickListener(this.this$0);
        }

        public final void setAccessibilityFaq(@Nullable CharSequence charSequence) {
            this.faq.setContentDescription(charSequence);
        }
    }

    public DinePlanBalanceFaqDA(@Nullable DinePlanBalanceFaqViewActions dinePlanBalanceFaqViewActions) {
        this.dinePlanBalanceFaqViewActions = dinePlanBalanceFaqViewActions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        DinePlanBalanceFaqViewActions dinePlanBalanceFaqViewActions = this.dinePlanBalanceFaqViewActions;
        if (dinePlanBalanceFaqViewActions != null) {
            dinePlanBalanceFaqViewActions.onFaqClick();
        }
    }

    @NotNull
    public DinePlanBalanceFaqViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDinePlanBalanceFaqItemBinding oppDinePlanBalanceFaqItemBindingInflate = OppDinePlanBalanceFaqItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDinePlanBalanceFaqItemBindingInflate, "inflate(...)");
        return new DinePlanBalanceFaqViewHolder(this, oppDinePlanBalanceFaqItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull DinePlanBalanceFaqViewHolder holder, @NotNull DinePlanBalanceFaqRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
