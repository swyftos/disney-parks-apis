package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.databinding.OppDineRequiredBeverageModifierItemBinding;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.RequiredModifierRecyclerModel;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA$BeverageModifierViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA$BeverageModifierViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA$BeverageModifierViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA$ActionsListener;", "Companion", "ActionsListener", "BeverageModifierViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SingleRequiredModifiersDA implements com.disney.wdpro.commons.adapter.c<BeverageModifierViewHolder, RequiredModifierRecyclerModel> {
    public static final int VIEW_TYPE = 2017;

    @NotNull
    private final ActionsListener actionsListener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA$ActionsListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onButtonClick", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "position", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "modifier", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;", "selectedModifierItem", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierItemRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onButtonClick(int position, @Nullable ProductModifierRecyclerModel modifier, @Nullable ProductModifierItemRecyclerModel selectedModifierItem);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA$BeverageModifierViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineRequiredBeverageModifierItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineRequiredBeverageModifierItemBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;)V", "Landroid/view/ViewGroup;", "getRadioGroup", "()Landroid/view/ViewGroup;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineRequiredBeverageModifierItemBinding;", "getBinding", "()Lcom/disney/wdpro/opp/dine/databinding/OppDineRequiredBeverageModifierItemBinding;", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "Landroid/widget/RadioGroup;", "radioGroup", "Landroid/widget/RadioGroup;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class BeverageModifierViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OppDineRequiredBeverageModifierItemBinding binding;

        @NotNull
        private final RadioGroup radioGroup;
        final /* synthetic */ SingleRequiredModifiersDA this$0;

        @JvmField
        @NotNull
        public final TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BeverageModifierViewHolder(@NotNull SingleRequiredModifiersDA singleRequiredModifiersDA, OppDineRequiredBeverageModifierItemBinding oppDineRequiredBeverageModifierItemBinding) {
            super(oppDineRequiredBeverageModifierItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineRequiredBeverageModifierItemBinding, "binding");
            this.this$0 = singleRequiredModifiersDA;
            this.binding = oppDineRequiredBeverageModifierItemBinding;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.text_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.title = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.container_modifiers);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.radioGroup = (RadioGroup) viewFindViewById2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(SingleRequiredModifiersDA singleRequiredModifiersDA, BeverageModifierViewHolder beverageModifierViewHolder, RequiredModifierRecyclerModel requiredModifierRecyclerModel, ProductModifierItemRecyclerModel productModifierItemRecyclerModel, View view) {
            singleRequiredModifiersDA.actionsListener.onButtonClick(beverageModifierViewHolder.getAdapterPosition(), requiredModifierRecyclerModel, productModifierItemRecyclerModel);
        }

        public final void bind(@NotNull final RequiredModifierRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.title.setText(item.getTitle());
            Map modifierMap = item.getModifierMap();
            if (modifierMap == null || modifierMap.isEmpty() || this.radioGroup.getChildCount() > 0) {
                return;
            }
            int i = -1;
            int i2 = 0;
            for (final ProductModifierItemRecyclerModel productModifierItemRecyclerModel : modifierMap.values()) {
                int i3 = i2 + 1;
                View viewInflate = LayoutInflater.from(this.radioGroup.getContext()).inflate(R.layout.opp_dine_required_beverage_modifier_checkbox, (ViewGroup) this.radioGroup, false);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.RadioButton");
                RadioButton radioButton = (RadioButton) viewInflate;
                radioButton.setText(productModifierItemRecyclerModel.getName());
                radioButton.setTypeface(com.disney.wdpro.support.font.a.g(this.radioGroup.getContext()));
                if (Intrinsics.areEqual(productModifierItemRecyclerModel.getId(), item.getSelectedModifierId())) {
                    i = i2;
                }
                final SingleRequiredModifiersDA singleRequiredModifiersDA = this.this$0;
                radioButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.adapter.k
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SingleRequiredModifiersDA.BeverageModifierViewHolder.bind$lambda$0(singleRequiredModifiersDA, this, item, productModifierItemRecyclerModel, view);
                    }
                });
                this.radioGroup.addView(radioButton);
                i2 = i3;
            }
            if (i >= 0) {
                RadioGroup radioGroup = this.radioGroup;
                radioGroup.check(radioGroup.getChildAt(i).getId());
            }
        }

        @NotNull
        public final OppDineRequiredBeverageModifierItemBinding getBinding() {
            return this.binding;
        }

        @NotNull
        public final ViewGroup getRadioGroup() {
            return this.radioGroup;
        }
    }

    public SingleRequiredModifiersDA(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public BeverageModifierViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineRequiredBeverageModifierItemBinding oppDineRequiredBeverageModifierItemBindingInflate = OppDineRequiredBeverageModifierItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineRequiredBeverageModifierItemBindingInflate, "inflate(...)");
        return new BeverageModifierViewHolder(this, oppDineRequiredBeverageModifierItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull BeverageModifierViewHolder holder, @NotNull RequiredModifierRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
