package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierComboMealRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierComboTitleDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierComboTitleDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel;", "<init>", "()V", OppStringUtils.EMPTY_STRING, "getLayoutId", "()I", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierComboTitleDA$ViewHolder;", "holder", "item", OppStringUtils.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierComboTitleDA$ViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel;)V", "Companion", "ViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseCartModifierComboTitleDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, ReceiptModifierComboMealRecyclerModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 2013;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierComboTitleDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierComboTitleDA;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel;", "item", OppStringUtils.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel;)V", OppStringUtils.EMPTY_STRING, "text", "setTitleContentDescription", "(Ljava/lang/CharSequence;)V", OppStringUtils.EMPTY_STRING, "titleFirstFormat", "Ljava/lang/String;", "getTitleFirstFormat", "()Ljava/lang/String;", "titleRegularFormat", "getTitleRegularFormat", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {
        final /* synthetic */ BaseCartModifierComboTitleDA this$0;

        @NotNull
        private final String titleFirstFormat;

        @NotNull
        private final String titleRegularFormat;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull BaseCartModifierComboTitleDA baseCartModifierComboTitleDA, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(baseCartModifierComboTitleDA.getLayoutId(), viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = baseCartModifierComboTitleDA;
            String string = viewGroup.getContext().getString(R.string.opp_dine_plan_combo_meal_title_first_description_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.titleFirstFormat = string;
            String string2 = viewGroup.getContext().getString(R.string.opp_dine_plan_combo_meal_title_description_format);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.titleRegularFormat = string2;
        }

        public final void bind(@NotNull ReceiptModifierComboMealRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ((TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.oppDineReceiptModifierComboTitle)).setText(item.getTitle());
        }

        @NotNull
        public final String getTitleFirstFormat() {
            return this.titleFirstFormat;
        }

        @NotNull
        public final String getTitleRegularFormat() {
            return this.titleRegularFormat;
        }

        public final void setTitleContentDescription(@NotNull CharSequence text) {
            Intrinsics.checkNotNullParameter(text, "text");
            ((RecyclerView.g0) this).itemView.findViewById(R.id.oppDineReceiptModifierComboTitleContainer).setContentDescription(text);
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

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ReceiptModifierComboMealRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
