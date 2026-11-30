package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.databinding.OppDineMenuSpecialEventLayoutBinding;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.SpecialEventHourRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSpecialEventHourDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSpecialEventHourDA$MenuSpecialEventHourViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSpecialEventHourDA$MenuSpecialEventHourViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSpecialEventHourDA$MenuSpecialEventHourViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;)V", "Companion", "MenuSpecialEventHourViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuSpecialEventHourDA implements com.disney.wdpro.commons.adapter.c<MenuSpecialEventHourViewHolder, SpecialEventHourRecyclerModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 900;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSpecialEventHourDA$MenuSpecialEventHourViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuSpecialEventLayoutBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSpecialEventHourDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuSpecialEventLayoutBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuSpecialEventLayoutBinding;", "getBinding", "()Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuSpecialEventLayoutBinding;", "Landroid/widget/TextView;", "copyHeader", "Landroid/widget/TextView;", "getCopyHeader", "()Landroid/widget/TextView;", "copySummary", "getCopySummary", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MenuSpecialEventHourViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OppDineMenuSpecialEventLayoutBinding binding;

        @NotNull
        private final TextView copyHeader;

        @NotNull
        private final TextView copySummary;
        final /* synthetic */ MenuSpecialEventHourDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuSpecialEventHourViewHolder(@NotNull MenuSpecialEventHourDA menuSpecialEventHourDA, OppDineMenuSpecialEventLayoutBinding oppDineMenuSpecialEventLayoutBinding) {
            super(oppDineMenuSpecialEventLayoutBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineMenuSpecialEventLayoutBinding, "binding");
            this.this$0 = menuSpecialEventHourDA;
            this.binding = oppDineMenuSpecialEventLayoutBinding;
            TextView textView = oppDineMenuSpecialEventLayoutBinding.specialEventCopyHeader;
            Intrinsics.checkNotNullExpressionValue(textView, "specialEventCopyHeader");
            this.copyHeader = textView;
            TextView textView2 = oppDineMenuSpecialEventLayoutBinding.specialEventCopySummary;
            Intrinsics.checkNotNullExpressionValue(textView2, "specialEventCopySummary");
            this.copySummary = textView2;
        }

        public final void bind(@NotNull SpecialEventHourRecyclerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.copyHeader.setText(model.getCopyHeader());
            this.copySummary.setText(model.getCopySummary());
        }

        @NotNull
        public final OppDineMenuSpecialEventLayoutBinding getBinding() {
            return this.binding;
        }

        @NotNull
        public final TextView getCopyHeader() {
            return this.copyHeader;
        }

        @NotNull
        public final TextView getCopySummary() {
            return this.copySummary;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MenuSpecialEventHourViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineMenuSpecialEventLayoutBinding oppDineMenuSpecialEventLayoutBindingInflate = OppDineMenuSpecialEventLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineMenuSpecialEventLayoutBindingInflate, "inflate(...)");
        return new MenuSpecialEventHourViewHolder(this, oppDineMenuSpecialEventLayoutBindingInflate);
    }

    public void onBindViewHolder(@NotNull MenuSpecialEventHourViewHolder holder, @NotNull SpecialEventHourRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
