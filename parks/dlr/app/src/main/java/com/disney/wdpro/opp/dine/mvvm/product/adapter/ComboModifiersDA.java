package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.ComboModifierRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ComboModifiersDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ComboModifiersDA implements com.disney.wdpro.commons.adapter.c<ProductModifierViewHolder, ComboModifierRecyclerModel> {
    public static final int VIEW_TYPE = 2050;

    @NotNull
    private final ProductModifierViewHolder.ActionsListener actionsListener;
    public static final int $stable = 8;

    public ComboModifiersDA(@NotNull ProductModifierViewHolder.ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ProductModifierViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ProductModifierViewHolder(parent, R.layout.opp_dine_combo_modifier_item, this.actionsListener);
    }

    public void onBindViewHolder(@NotNull ProductModifierViewHolder holder, @NotNull ComboModifierRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
