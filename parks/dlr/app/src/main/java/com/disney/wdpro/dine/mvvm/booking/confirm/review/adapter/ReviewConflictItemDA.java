package com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.model.ContextUtils;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.TextViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiConfirmConflictItemBinding;
import com.disney.wdpro.dine.util.DineViewUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ReviewConflictItemDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ReviewConflictItemDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ReviewConflictItemDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ReviewConflictItemDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;)V", "Companion", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewConflictItemDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, ConflictItemRecyclerModel> {
    public static final int VIEW_TYPE = 400;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J\b\u0010\u0016\u001a\u00020\u0012H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ReviewConflictItemDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiConfirmConflictItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "defaultImage", "Landroid/widget/TextView;", "conflictImage", "Landroid/widget/ImageView;", "conflictCrossImage", "conflictMessage", "restaurantName", "conflictTimeText", "conflictPartySizeText", "conflictAddOnText", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;", "bind$dine_ui_release", "updateLayout", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReviewConflictItemDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewConflictItemDA.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ReviewConflictItemDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,91:1\n20#2:92\n*S KotlinDebug\n*F\n+ 1 ReviewConflictItemDA.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ReviewConflictItemDA$ViewHolder\n*L\n36#1:92\n*E\n"})
    public static final class ViewHolder extends LayoutViewHolder<DineUiConfirmConflictItemBinding> {

        @NotNull
        private final TextView conflictAddOnText;

        @NotNull
        private final ImageView conflictCrossImage;

        @NotNull
        private final ImageView conflictImage;

        @NotNull
        private final TextView conflictMessage;

        @NotNull
        private final TextView conflictPartySizeText;

        @NotNull
        private final TextView conflictTimeText;

        @NotNull
        private final TextView defaultImage;

        @NotNull
        private final TextView restaurantName;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiConfirmConflictItemBinding dineUiConfirmConflictItemBindingInflate = DineUiConfirmConflictItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiConfirmConflictItemBindingInflate, "create(...)");
            super(dineUiConfirmConflictItemBindingInflate);
            TextView textView = getBinding().conflictItem.defaultImage;
            Intrinsics.checkNotNullExpressionValue(textView, "defaultImage");
            this.defaultImage = textView;
            ImageView imageView = getBinding().conflictItem.conflictImageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "conflictImageView");
            this.conflictImage = imageView;
            ImageView imageView2 = getBinding().conflictItem.conflictCrossImage;
            Intrinsics.checkNotNullExpressionValue(imageView2, "conflictCrossImage");
            this.conflictCrossImage = imageView2;
            TextView textView2 = getBinding().conflictMessage;
            Intrinsics.checkNotNullExpressionValue(textView2, "conflictMessage");
            this.conflictMessage = textView2;
            TextView textView3 = getBinding().conflictItem.conflictRestaurantNameText;
            Intrinsics.checkNotNullExpressionValue(textView3, "conflictRestaurantNameText");
            this.restaurantName = textView3;
            TextView textView4 = getBinding().conflictItem.conflictTimeText;
            Intrinsics.checkNotNullExpressionValue(textView4, "conflictTimeText");
            this.conflictTimeText = textView4;
            TextView textView5 = getBinding().conflictItem.conflictPartySizeText;
            Intrinsics.checkNotNullExpressionValue(textView5, "conflictPartySizeText");
            this.conflictPartySizeText = textView5;
            TextView textView6 = getBinding().conflictItem.conflictAddOnText;
            Intrinsics.checkNotNullExpressionValue(textView6, "conflictAddOnText");
            this.conflictAddOnText = textView6;
        }

        private final void updateLayout() {
            ViewGroup.LayoutParams layoutParams = this.restaurantName.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            Context context = getBinding().getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(ContextUtils.getDimensionPixelSize(context, R.dimen.margin_normal));
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            cVar.p(getBinding().conflictItem.getRoot());
            cVar.s(this.restaurantName.getId(), 3, 0, 3);
            cVar.s(this.restaurantName.getId(), 6, getBinding().conflictItem.imageContainer.getId(), 7);
            cVar.s(this.restaurantName.getId(), 7, 0, 7);
            cVar.i(getBinding().conflictItem.getRoot());
        }

        public final void bind$dine_ui_release(@NotNull ConflictItemRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = getBinding().getRoot().getContext();
            updateLayout();
            ViewExtensionsKt.setAsVisible(this.conflictImage);
            ViewExtensionsKt.setAsVisible(this.conflictCrossImage);
            this.conflictMessage.setText(item.getMessage());
            this.restaurantName.setText(item.getFacilityName());
            TextViewExtensionsKt.setTextWithStyleSpans(this.conflictTimeText, TuplesKt.to(context.getString(R.string.dine_conflict_reservation_at), 0), TuplesKt.to(item.getFormattedStartDateTime(), 1));
            TextViewExtensionsKt.setTextWithStyleSpans(this.conflictPartySizeText, TuplesKt.to(context.getString(R.string.dine_ui_conflict_reservation_for_part1, item.getMealPeriodName()), 0), TuplesKt.to(getBinding().getRoot().getResources().getQuantityString(R.plurals.dine_ui_conflict_reservation_for_plurals, item.getPartySize(), Integer.valueOf(item.getPartySize())), 1));
            TextView textView = this.conflictAddOnText;
            if (item.getNumAddOns() > 0) {
                ViewExtensionsKt.setAsVisible(textView);
                TextViewExtensionsKt.setTextWithStyleSpans(textView, TuplesKt.to(String.valueOf(item.getNumAddOns()), 1), TuplesKt.to(textView.getResources().getQuantityString(R.plurals.dine_add_on_conflict_card_text, item.getNumAddOns()), 0));
            } else {
                ViewExtensionsKt.setAsGone(textView);
            }
            DineViewUtils.setImageToCard(context, this.conflictImage, this.defaultImage, item.getFacilityImageUrl(), item.getDefaultIcon());
        }
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ConflictItemRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dine_ui_release(item);
    }
}
