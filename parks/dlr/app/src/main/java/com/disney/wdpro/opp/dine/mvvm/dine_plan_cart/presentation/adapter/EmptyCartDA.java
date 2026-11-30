package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.databinding.OppDineEmptyCartLayoutBinding;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCartEmptyRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA$EmptyCartViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartEmptyRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA$EmptyCartViewActions;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA$EmptyCartViewActions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA$EmptyCartViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA$EmptyCartViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartEmptyRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA$EmptyCartViewActions;", "Companion", "EmptyCartViewActions", "EmptyCartViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EmptyCartDA implements com.disney.wdpro.commons.adapter.c<EmptyCartViewHolder, DinePlanCartEmptyRecyclerModel> {
    public static final int VIEW_TYPE = 2009;

    @Nullable
    private final EmptyCartViewActions actions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA$EmptyCartViewActions;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onClickViewMenu", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EmptyCartViewActions {
        void onClickViewMenu();
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA$EmptyCartViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineEmptyCartLayoutBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineEmptyCartLayoutBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartEmptyRecyclerModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartEmptyRecyclerModel;)V", "Landroid/view/View;", "getHeader", "()Landroid/view/View;", "getSubHeader", "getViewMenuButton", "Landroid/widget/TextView;", "header", "Landroid/widget/TextView;", "subHeader", "viewMenuButton", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class EmptyCartViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView header;

        @NotNull
        private final TextView subHeader;
        final /* synthetic */ EmptyCartDA this$0;

        @NotNull
        private final TextView viewMenuButton;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmptyCartViewHolder(@NotNull final EmptyCartDA emptyCartDA, OppDineEmptyCartLayoutBinding oppDineEmptyCartLayoutBinding) {
            super(oppDineEmptyCartLayoutBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineEmptyCartLayoutBinding, "binding");
            this.this$0 = emptyCartDA;
            TextView textView = oppDineEmptyCartLayoutBinding.textEmptyCartHeader;
            Intrinsics.checkNotNullExpressionValue(textView, "textEmptyCartHeader");
            this.header = textView;
            TextView textView2 = oppDineEmptyCartLayoutBinding.textEmptyCartSubHeader;
            Intrinsics.checkNotNullExpressionValue(textView2, "textEmptyCartSubHeader");
            this.subHeader = textView2;
            TextView textView3 = oppDineEmptyCartLayoutBinding.oppDineEmptyCartViewMenuBtn;
            Intrinsics.checkNotNullExpressionValue(textView3, "oppDineEmptyCartViewMenuBtn");
            this.viewMenuButton = textView3;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EmptyCartDA.EmptyCartViewHolder._init_$lambda$0(emptyCartDA, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(EmptyCartDA emptyCartDA, View view) {
            EmptyCartViewActions emptyCartViewActions = emptyCartDA.actions;
            if (emptyCartViewActions != null) {
                emptyCartViewActions.onClickViewMenu();
            }
        }

        public final void bind(@NotNull DinePlanCartEmptyRecyclerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.header.setText(model.getTitle());
            this.subHeader.setText(model.getMessage());
            this.viewMenuButton.setText(model.getCta());
        }

        @NotNull
        public final View getHeader() {
            return this.header;
        }

        @NotNull
        public final View getSubHeader() {
            return this.subHeader;
        }

        @NotNull
        public final View getViewMenuButton() {
            return this.viewMenuButton;
        }
    }

    public EmptyCartDA(@Nullable EmptyCartViewActions emptyCartViewActions) {
        this.actions = emptyCartViewActions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public EmptyCartViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineEmptyCartLayoutBinding oppDineEmptyCartLayoutBindingInflate = OppDineEmptyCartLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineEmptyCartLayoutBindingInflate, "inflate(...)");
        return new EmptyCartViewHolder(this, oppDineEmptyCartLayoutBindingInflate);
    }

    public void onBindViewHolder(@NotNull EmptyCartViewHolder holder, @NotNull DinePlanCartEmptyRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
