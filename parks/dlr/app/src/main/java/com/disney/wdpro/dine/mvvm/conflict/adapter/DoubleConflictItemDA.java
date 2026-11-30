package com.disney.wdpro.dine.mvvm.conflict.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.model.ContextUtils;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.TextViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.ConflictItemBinding;
import com.disney.wdpro.dine.ui.databinding.DineUiDoubleConflictCardBinding;
import com.disney.wdpro.dine.util.DineViewUtils;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0012\u0013\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA$ActionsListener;", "Companion", "ViewHolder", "ActionsListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DoubleConflictItemDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, DoubleConflictItemRecyclerModel> {
    public static final int VIEW_TYPE = 203;

    @NotNull
    private final ActionsListener actionsListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA$ActionsListener;", "", "onDoubleConflictItemSelected", "", "item", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onDoubleConflictItemSelected(@NotNull ConflictItemModel item);
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ \u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\bH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiDoubleConflictCardBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA;Landroid/view/ViewGroup;)V", "firstConflictItemContainer", "Lcom/disney/wdpro/dine/ui/databinding/ConflictItemBinding;", "secondConflictItemContainer", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemRecyclerModel;", "bindConflictItemModel", "container", "conflictItemModel", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;", "isClickable", "", "updateLayoutForNonDinePackage", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDoubleConflictItemDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoubleConflictItemDA.kt\ncom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,98:1\n20#2:99\n*S KotlinDebug\n*F\n+ 1 DoubleConflictItemDA.kt\ncom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA$ViewHolder\n*L\n31#1:99\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiDoubleConflictCardBinding> {

        @NotNull
        private final ConflictItemBinding firstConflictItemContainer;

        @NotNull
        private final ConflictItemBinding secondConflictItemContainer;
        final /* synthetic */ DoubleConflictItemDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull DoubleConflictItemDA doubleConflictItemDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = doubleConflictItemDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiDoubleConflictCardBinding dineUiDoubleConflictCardBindingInflate = DineUiDoubleConflictCardBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiDoubleConflictCardBindingInflate, "create(...)");
            super(dineUiDoubleConflictCardBindingInflate);
            ConflictItemBinding conflictItemBinding = getBinding().firstConflictItemContainer;
            Intrinsics.checkNotNullExpressionValue(conflictItemBinding, "firstConflictItemContainer");
            this.firstConflictItemContainer = conflictItemBinding;
            ConflictItemBinding conflictItemBinding2 = getBinding().secondConflictItemContainer;
            Intrinsics.checkNotNullExpressionValue(conflictItemBinding2, "secondConflictItemContainer");
            this.secondConflictItemContainer = conflictItemBinding2;
        }

        private final void bindConflictItemModel(ConflictItemBinding container, final ConflictItemModel conflictItemModel, boolean isClickable) {
            final DoubleConflictItemDA doubleConflictItemDA = this.this$0;
            TextView textView = container.conflictRestaurantDinePackageNameText;
            Intrinsics.checkNotNullExpressionValue(textView, "conflictRestaurantDinePackageNameText");
            TextViewExtensionsKt.setTextWithVisibility(textView, conflictItemModel.getDinePackageName());
            TextView textView2 = container.conflictRestaurantDinePackageNameText;
            Intrinsics.checkNotNullExpressionValue(textView2, "conflictRestaurantDinePackageNameText");
            if (ViewExtensionsKt.isVisible(textView2)) {
                container.conflictRestaurantNameText.setTextAppearance(R.style.sb_B2N);
            } else {
                updateLayoutForNonDinePackage(container);
            }
            container.conflictRestaurantNameText.setText(conflictItemModel.getFacilityName());
            TextView textView3 = container.conflictTimeText;
            Intrinsics.checkNotNullExpressionValue(textView3, "conflictTimeText");
            TextViewExtensionsKt.setTextWithStyleSpans(textView3, TuplesKt.to(container.conflictTimeText.getContext().getString(R.string.dine_conflict_reservation_at), 0), TuplesKt.to(conflictItemModel.getTime(), 1));
            TextView textView4 = container.conflictPartySizeText;
            Intrinsics.checkNotNullExpressionValue(textView4, "conflictPartySizeText");
            TextViewExtensionsKt.setTextWithStyleSpans(textView4, TuplesKt.to(container.conflictPartySizeText.getContext().getString(R.string.dine_ui_conflict_reservation_for_part1, conflictItemModel.getMealType()), 0), TuplesKt.to(container.conflictPartySizeText.getResources().getQuantityString(R.plurals.dine_ui_conflict_reservation_for_plurals, conflictItemModel.getPartySize(), Integer.valueOf(conflictItemModel.getPartySize())), 1));
            TextView textView5 = container.conflictAddOnText;
            if (conflictItemModel.getNumOfAddOns() > 0) {
                Intrinsics.checkNotNull(textView5);
                ViewExtensionsKt.setAsVisible(textView5);
                TextViewExtensionsKt.setTextWithStyleSpans(textView5, TuplesKt.to(String.valueOf(conflictItemModel.getNumOfAddOns()), 1), TuplesKt.to(textView5.getResources().getQuantityString(R.plurals.dine_add_on_conflict_card_text, conflictItemModel.getNumOfAddOns()), 0));
            } else {
                Intrinsics.checkNotNull(textView5);
                ViewExtensionsKt.setAsGone(textView5);
            }
            DineViewUtils.setImageToCard(container.getRoot().getContext(), container.conflictImageView, container.defaultImage, conflictItemModel.getFacilityImageUrl(), conflictItemModel.getDefaultIcon());
            if (isClickable) {
                container.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.conflict.adapter.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DoubleConflictItemDA.ViewHolder.bindConflictItemModel$lambda$0$1(doubleConflictItemDA, conflictItemModel, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindConflictItemModel$lambda$0$1(DoubleConflictItemDA doubleConflictItemDA, ConflictItemModel conflictItemModel, View view) {
            doubleConflictItemDA.actionsListener.onDoubleConflictItemSelected(conflictItemModel);
        }

        private final void updateLayoutForNonDinePackage(ConflictItemBinding container) {
            ViewGroup.LayoutParams layoutParams = container.conflictRestaurantNameText.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            Context context = getBinding().getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(ContextUtils.getDimensionPixelSize(context, R.dimen.margin_normal));
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            cVar.p(container.getRoot());
            cVar.s(container.conflictRestaurantNameText.getId(), 3, 0, 3);
            cVar.s(container.conflictRestaurantNameText.getId(), 6, container.imageContainer.getId(), 7);
            cVar.s(container.conflictRestaurantNameText.getId(), 7, 0, 7);
            cVar.i(container.getRoot());
        }

        public final void bind(@NotNull DoubleConflictItemRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            bindConflictItemModel(this.firstConflictItemContainer, item.getFirstConflictItemModel(), item.getIsClickable());
            bindConflictItemModel(this.secondConflictItemContainer, item.getSecondConflictItemModel(), item.getIsClickable());
        }
    }

    @Inject
    public DoubleConflictItemDA(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull DoubleConflictItemRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
