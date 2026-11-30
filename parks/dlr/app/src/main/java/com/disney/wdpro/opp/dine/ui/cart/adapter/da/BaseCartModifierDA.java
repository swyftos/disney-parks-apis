package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierRecyclerModel;", "<init>", "()V", OppStringUtils.EMPTY_STRING, "getLayoutId", "()I", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierDA$ViewHolder;", "holder", "item", OppStringUtils.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierDA$ViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierRecyclerModel;)V", "Companion", "ViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseCartModifierDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, ReceiptModifierRecyclerModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 2012;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierDA;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierRecyclerModel;", "recyclerModel", OppStringUtils.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierRecyclerModel;)V", "Landroid/widget/TextView;", "modifierTitle", "Landroid/widget/TextView;", "detailTextView", "Landroid/view/View;", "noModifierLineView", "Landroid/view/View;", OppStringUtils.EMPTY_STRING, "leftMarginModifierSize", "I", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView detailTextView;
        private final int leftMarginModifierSize;

        @NotNull
        private final TextView modifierTitle;

        @NotNull
        private final View noModifierLineView;
        final /* synthetic */ BaseCartModifierDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull BaseCartModifierDA baseCartModifierDA, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(baseCartModifierDA.getLayoutId(), viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = baseCartModifierDA;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_receipt_modifier_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.modifierTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_receipt_detail_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.detailTextView = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_receipt_no_price_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.noModifierLineView = viewFindViewById3;
            this.leftMarginModifierSize = ((RecyclerView.g0) this).itemView.getResources().getDimensionPixelSize(R.dimen.margin_normal);
        }

        public final void bind(@NotNull ReceiptModifierRecyclerModel recyclerModel) {
            Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            ((RecyclerView.g0) this).itemView.setTag(recyclerModel.getId());
            this.modifierTitle.setText(recyclerModel.getLabel(context));
            if (recyclerModel.isComboMeal()) {
                ViewGroup.LayoutParams layoutParams = this.modifierTitle.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.setMargins(this.leftMarginModifierSize, layoutParams2.topMargin, layoutParams2.rightMargin, layoutParams2.bottomMargin);
                this.modifierTitle.setLayoutParams(layoutParams2);
            }
            String priceOrDetail = recyclerModel.getPriceOrDetail(context);
            if (TextUtils.isEmpty(priceOrDetail)) {
                this.detailTextView.setVisibility(8);
                this.noModifierLineView.setVisibility(0);
            } else {
                this.detailTextView.setText(priceOrDetail);
                this.noModifierLineView.setVisibility(8);
                this.detailTextView.setVisibility(0);
            }
        }
    }

    public abstract int getLayoutId();

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ReceiptModifierRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
