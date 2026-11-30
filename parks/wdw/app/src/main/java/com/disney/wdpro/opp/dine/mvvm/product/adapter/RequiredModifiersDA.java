package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.RequiredModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.widget.ExpandableFlowLayout;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00152\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0016\u0017\u0015B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierActionsListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "moreOptionsStringFormat", "Ljava/lang/String;", "Companion", "RequiredModifierViewHolder", "RequiredModifierActionsListener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RequiredModifiersDA implements com.disney.wdpro.commons.adapter.c<RequiredModifierViewHolder, RequiredModifierRecyclerModel> {
    public static final int VIEW_TYPE = 2014;

    @Nullable
    private final RequiredModifierActionsListener actionsListener;

    @Nullable
    private String moreOptionsStringFormat;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierActionsListener;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;", "onViewMoreOptionsClicked", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "position", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "modifier", "Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface RequiredModifierActionsListener extends ProductModifierViewHolder.ActionsListener {
        void onViewMoreOptionsClicked(int position, @Nullable RequiredModifierRecyclerModel modifier);
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder;", "parent", "Landroid/view/ViewGroup;", "layoutRes", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "listener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierActionsListener;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA;Landroid/view/ViewGroup;ILcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierActionsListener;)V", "showMoreOptionsContainer", "Landroid/view/View;", "showMoreOptionsTextView", "Landroid/widget/TextView;", "iconShowMoreOptions", "bind", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "item", "Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;", "moreOptionsText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getMoreOptionsText", "()Ljava/lang/String;", "setShowMoreOptionsContainerContentDescription", "contentDescription", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "moreOptionsExpanded", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setTitleContentDescription", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class RequiredModifierViewHolder extends ProductModifierViewHolder {

        @NotNull
        private final TextView iconShowMoreOptions;

        @NotNull
        private final View showMoreOptionsContainer;

        @NotNull
        private final TextView showMoreOptionsTextView;
        final /* synthetic */ RequiredModifiersDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequiredModifierViewHolder(@NotNull RequiredModifiersDA requiredModifiersDA, ViewGroup viewGroup, @Nullable int i, RequiredModifierActionsListener requiredModifierActionsListener) {
            super(viewGroup, i, requiredModifierActionsListener);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = requiredModifiersDA;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.show_more_options);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.showMoreOptionsContainer = viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.show_more_options_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.showMoreOptionsTextView = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.icon_show_more_options);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.iconShowMoreOptions = (TextView) viewFindViewById3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(RequiredModifiersDA requiredModifiersDA, RequiredModifierRecyclerModel requiredModifierRecyclerModel, RequiredModifierViewHolder requiredModifierViewHolder, View view) {
            if (requiredModifiersDA.actionsListener == null || requiredModifierRecyclerModel.isExpanded()) {
                return;
            }
            ExpandableFlowLayout expandableFlowLayout = requiredModifierViewHolder.containerModifiersExpandable;
            if (expandableFlowLayout != null) {
                expandableFlowLayout.toggle(false);
            }
            requiredModifiersDA.actionsListener.onViewMoreOptionsClicked(requiredModifierViewHolder.getAdapterPosition(), requiredModifierRecyclerModel);
        }

        public final void bind(@NotNull final RequiredModifierRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            super.bind((ProductModifierRecyclerModel) item);
            if (item.isShowAllItems()) {
                ViewExtKt.i(this.showMoreOptionsContainer);
                ExpandableFlowLayout expandableFlowLayout = this.containerModifiersExpandable;
                if (expandableFlowLayout == null || expandableFlowLayout == null) {
                    return;
                }
                ViewExtKt.i(expandableFlowLayout);
                return;
            }
            if (item.isExpanded()) {
                this.showMoreOptionsTextView.setText(item.getNestedLabel());
                this.showMoreOptionsContainer.setOnClickListener(null);
            } else {
                String str = this.this$0.moreOptionsStringFormat;
                if (str != null) {
                    TextView textView = this.showMoreOptionsTextView;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str2 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{item.getNestedLabel(), Integer.valueOf(item.getModifierMap().size() - item.getNoOfProductsToShow())}, 2));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    textView.setText(str2);
                }
                View view = this.showMoreOptionsContainer;
                final RequiredModifiersDA requiredModifiersDA = this.this$0;
                view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.adapter.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        RequiredModifiersDA.RequiredModifierViewHolder.bind$lambda$1(requiredModifiersDA, item, this, view2);
                    }
                });
            }
            ViewExtKt.j(this.showMoreOptionsContainer);
            this.iconShowMoreOptions.setVisibility(item.isExpanded() ? 8 : 0);
            this.showMoreOptionsTextView.setTextAppearance(item.isExpanded() ? R.style.opp_dine_modifiers_show_more_options_expanded : R.style.sb_B1B);
        }

        @NotNull
        public final String getMoreOptionsText() {
            return this.showMoreOptionsTextView.getText().toString();
        }

        public final void setShowMoreOptionsContainerContentDescription(@Nullable CharSequence contentDescription, boolean moreOptionsExpanded) {
            this.showMoreOptionsContainer.setContentDescription(contentDescription);
            this.showMoreOptionsContainer.setFocusable(!moreOptionsExpanded);
            this.showMoreOptionsContainer.setImportantForAccessibility(moreOptionsExpanded ? 2 : 1);
        }

        public final void setTitleContentDescription(@Nullable CharSequence contentDescription) {
            getTextTitle().setContentDescription(contentDescription);
        }
    }

    public RequiredModifiersDA(@Nullable RequiredModifierActionsListener requiredModifierActionsListener) {
        this.actionsListener = requiredModifierActionsListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public RequiredModifierViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.moreOptionsStringFormat = parent.getContext().getString(R.string.opp_dine_product_more_options_text);
        return new RequiredModifierViewHolder(this, parent, R.layout.opp_dine_required_modifier_item, this.actionsListener);
    }

    public void onBindViewHolder(@NotNull RequiredModifierViewHolder holder, @NotNull RequiredModifierRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
