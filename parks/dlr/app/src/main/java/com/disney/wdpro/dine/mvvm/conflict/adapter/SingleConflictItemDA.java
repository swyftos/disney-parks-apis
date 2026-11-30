package com.disney.wdpro.dine.mvvm.conflict.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.model.ContextUtils;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.TextViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiConflictCardBinding;
import com.disney.wdpro.dine.util.DineViewUtils;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0014\u0015\u0016B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA$ActionsListener;", "getActionsListener", "()Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA$ActionsListener;", "Companion", "ViewHolder", "ActionsListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SingleConflictItemDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, SingleConflictItemRecyclerModel> {
    public static final int VIEW_TYPE = 202;

    @NotNull
    private final ActionsListener actionsListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA$ActionsListener;", "", "onSingleConflictItemClicked", "", "item", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onSingleConflictItemClicked(@NotNull SingleConflictItemRecyclerModel item);
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u0016\u001a\u00020\u0013H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiConflictCardBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA;Landroid/view/ViewGroup;)V", "context", "Landroid/content/Context;", "conflictRestaurantDinePackageNameText", "Landroid/widget/TextView;", "conflictRestaurantNameText", "conflictTimeText", "conflictPartySizeText", "defaultImage", "conflictImageView", "Landroid/widget/ImageView;", "conflictAddOnText", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemRecyclerModel;", "updateLayoutForNonDinePackage", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSingleConflictItemDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleConflictItemDA.kt\ncom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,101:1\n20#2:102\n*S KotlinDebug\n*F\n+ 1 SingleConflictItemDA.kt\ncom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA$ViewHolder\n*L\n37#1:102\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiConflictCardBinding> {

        @NotNull
        private final TextView conflictAddOnText;

        @NotNull
        private final ImageView conflictImageView;

        @NotNull
        private final TextView conflictPartySizeText;

        @NotNull
        private final TextView conflictRestaurantDinePackageNameText;

        @NotNull
        private final TextView conflictRestaurantNameText;

        @NotNull
        private final TextView conflictTimeText;

        @NotNull
        private final Context context;

        @NotNull
        private final TextView defaultImage;
        final /* synthetic */ SingleConflictItemDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull SingleConflictItemDA singleConflictItemDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = singleConflictItemDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiConflictCardBinding dineUiConflictCardBindingInflate = DineUiConflictCardBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiConflictCardBindingInflate, "create(...)");
            super(dineUiConflictCardBindingInflate);
            Context context = getBinding().getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.context = context;
            TextView textView = getBinding().conflictItemContainer.conflictRestaurantDinePackageNameText;
            Intrinsics.checkNotNullExpressionValue(textView, "conflictRestaurantDinePackageNameText");
            this.conflictRestaurantDinePackageNameText = textView;
            TextView textView2 = getBinding().conflictItemContainer.conflictRestaurantNameText;
            Intrinsics.checkNotNullExpressionValue(textView2, "conflictRestaurantNameText");
            this.conflictRestaurantNameText = textView2;
            TextView textView3 = getBinding().conflictItemContainer.conflictTimeText;
            Intrinsics.checkNotNullExpressionValue(textView3, "conflictTimeText");
            this.conflictTimeText = textView3;
            TextView textView4 = getBinding().conflictItemContainer.conflictPartySizeText;
            Intrinsics.checkNotNullExpressionValue(textView4, "conflictPartySizeText");
            this.conflictPartySizeText = textView4;
            TextView textView5 = getBinding().conflictItemContainer.defaultImage;
            Intrinsics.checkNotNullExpressionValue(textView5, "defaultImage");
            this.defaultImage = textView5;
            ImageView imageView = getBinding().conflictItemContainer.conflictImageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "conflictImageView");
            this.conflictImageView = imageView;
            TextView textView6 = getBinding().conflictItemContainer.conflictAddOnText;
            Intrinsics.checkNotNullExpressionValue(textView6, "conflictAddOnText");
            this.conflictAddOnText = textView6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(SingleConflictItemDA singleConflictItemDA, SingleConflictItemRecyclerModel singleConflictItemRecyclerModel, View view) {
            singleConflictItemDA.getActionsListener().onSingleConflictItemClicked(singleConflictItemRecyclerModel);
        }

        private final void updateLayoutForNonDinePackage() {
            ViewGroup.LayoutParams layoutParams = this.conflictRestaurantNameText.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            Context context = getBinding().getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(ContextUtils.getDimensionPixelSize(context, R.dimen.margin_normal));
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            cVar.p(getBinding().conflictItemContainer.getRoot());
            cVar.s(this.conflictRestaurantNameText.getId(), 3, 0, 3);
            cVar.s(this.conflictRestaurantNameText.getId(), 6, getBinding().conflictItemContainer.imageContainer.getId(), 7);
            cVar.s(this.conflictRestaurantNameText.getId(), 7, 0, 7);
            cVar.i(getBinding().conflictItemContainer.getRoot());
        }

        public final void bind(@NotNull final SingleConflictItemRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ConflictItemModel conflictItemModel = item.getConflictItemModel();
            TextViewExtensionsKt.setTextWithVisibility(this.conflictRestaurantDinePackageNameText, conflictItemModel.getDinePackageName());
            if (ViewExtensionsKt.isVisible(this.conflictRestaurantDinePackageNameText)) {
                this.conflictRestaurantNameText.setTextAppearance(R.style.sb_B2N);
            } else {
                updateLayoutForNonDinePackage();
            }
            this.conflictRestaurantNameText.setText(conflictItemModel.getFacilityName());
            TextViewExtensionsKt.setTextWithStyleSpans(this.conflictTimeText, TuplesKt.to(this.context.getString(R.string.dine_conflict_reservation_at), 0), TuplesKt.to(conflictItemModel.getTime(), 1));
            TextViewExtensionsKt.setTextWithStyleSpans(this.conflictPartySizeText, TuplesKt.to(this.context.getString(R.string.dine_ui_conflict_reservation_for_part1, conflictItemModel.getMealType()), 0), TuplesKt.to(getBinding().getRoot().getResources().getQuantityString(R.plurals.dine_ui_conflict_reservation_for_plurals, conflictItemModel.getPartySize(), Integer.valueOf(conflictItemModel.getPartySize())), 1));
            DineViewUtils.setImageToCard(this.context, this.conflictImageView, this.defaultImage, conflictItemModel.getFacilityImageUrl(), conflictItemModel.getDefaultIcon());
            CardView root = getBinding().getRoot();
            final SingleConflictItemDA singleConflictItemDA = this.this$0;
            root.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.conflict.adapter.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SingleConflictItemDA.ViewHolder.bind$lambda$0(singleConflictItemDA, item, view);
                }
            });
            TextView textView = this.conflictAddOnText;
            if (item.getConflictItemModel().getNumOfAddOns() <= 0) {
                ViewExtensionsKt.setAsGone(textView);
            } else {
                ViewExtensionsKt.setAsVisible(textView);
                TextViewExtensionsKt.setTextWithStyleSpans(textView, TuplesKt.to(String.valueOf(item.getConflictItemModel().getNumOfAddOns()), 1), TuplesKt.to(getBinding().getRoot().getResources().getQuantityString(R.plurals.dine_add_on_conflict_card_text, item.getConflictItemModel().getNumOfAddOns()), 0));
            }
        }
    }

    @Inject
    public SingleConflictItemDA(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    @NotNull
    public final ActionsListener getActionsListener() {
        return this.actionsListener;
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
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull SingleConflictItemRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
