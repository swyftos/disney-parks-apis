package com.disney.wdpro.opp.dine.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.databinding.OppDineSimpleMessageBinding;
import com.disney.wdpro.opp.dine.ui.model.SimpleMessageRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0010\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/adapter/SimpleMessageDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/ui/adapter/SimpleMessageDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/SimpleMessageRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/ui/adapter/SimpleMessageDA$ViewHolder;", "holder", "item", OppStringUtils.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/ui/adapter/SimpleMessageDA$ViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/SimpleMessageRecyclerModel;)V", "Companion", "ViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SimpleMessageDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, SimpleMessageRecyclerModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 800;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/adapter/SimpleMessageDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineSimpleMessageBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/adapter/SimpleMessageDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineSimpleMessageBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/model/SimpleMessageRecyclerModel;", "item", OppStringUtils.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/SimpleMessageRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/databinding/OppDineSimpleMessageBinding;", "getBinding", "()Lcom/disney/wdpro/opp/dine/databinding/OppDineSimpleMessageBinding;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OppDineSimpleMessageBinding binding;
        final /* synthetic */ SimpleMessageDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull SimpleMessageDA simpleMessageDA, OppDineSimpleMessageBinding oppDineSimpleMessageBinding) {
            super(oppDineSimpleMessageBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineSimpleMessageBinding, "binding");
            this.this$0 = simpleMessageDA;
            this.binding = oppDineSimpleMessageBinding;
        }

        public final void bind(@NotNull SimpleMessageRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.simpleMessageText.setText(item.getMessage());
        }

        @NotNull
        public final OppDineSimpleMessageBinding getBinding() {
            return this.binding;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineSimpleMessageBinding oppDineSimpleMessageBindingInflate = OppDineSimpleMessageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineSimpleMessageBindingInflate, "inflate(...)");
        return new ViewHolder(this, oppDineSimpleMessageBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull SimpleMessageRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
