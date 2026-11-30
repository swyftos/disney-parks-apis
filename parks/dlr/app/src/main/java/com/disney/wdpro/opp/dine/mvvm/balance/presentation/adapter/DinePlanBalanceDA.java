package com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.databinding.OppDinePlanBalanceItemBinding;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.model.copies.DinePlanBalanceItemModelCopy;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.support.font.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceDA$DinePlanBalanceViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceRecyclerModel;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceDA$DinePlanBalanceViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceDA$DinePlanBalanceViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceRecyclerModel;)V", "Landroid/graphics/Typeface;", "blackTypeface", "Landroid/graphics/Typeface;", "Companion", "DinePlanBalanceViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanBalanceDA implements c<DinePlanBalanceViewHolder, DinePlanBalanceRecyclerModel> {
    public static final int VIEW_TYPE = 2800;

    @NotNull
    private final Typeface blackTypeface;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceDA$DinePlanBalanceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDinePlanBalanceItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceDA;Lcom/disney/wdpro/opp/dine/databinding/OppDinePlanBalanceItemBinding;)V", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceRecyclerModel;", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceRecyclerModel;)V", "Landroid/widget/ImageView;", "iconImageView", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "balanceTextView", "issuedTextView", "redeemedTextView", "availableTextView", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class DinePlanBalanceViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView availableTextView;

        @NotNull
        private final TextView balanceTextView;

        @NotNull
        private final ImageView iconImageView;

        @NotNull
        private final TextView issuedTextView;

        @NotNull
        private final TextView redeemedTextView;
        final /* synthetic */ DinePlanBalanceDA this$0;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DinePlanBalanceViewHolder(@NotNull DinePlanBalanceDA dinePlanBalanceDA, OppDinePlanBalanceItemBinding oppDinePlanBalanceItemBinding) {
            super(oppDinePlanBalanceItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDinePlanBalanceItemBinding, "binding");
            this.this$0 = dinePlanBalanceDA;
            ImageView imageView = oppDinePlanBalanceItemBinding.iconImageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "iconImageView");
            this.iconImageView = imageView;
            TextView textView = oppDinePlanBalanceItemBinding.titleText;
            Intrinsics.checkNotNullExpressionValue(textView, "titleText");
            this.titleTextView = textView;
            TextView textView2 = oppDinePlanBalanceItemBinding.balanceText;
            Intrinsics.checkNotNullExpressionValue(textView2, "balanceText");
            this.balanceTextView = textView2;
            TextView textView3 = oppDinePlanBalanceItemBinding.availableText;
            Intrinsics.checkNotNullExpressionValue(textView3, "availableText");
            this.availableTextView = textView3;
            textView2.setTypeface(dinePlanBalanceDA.blackTypeface);
            TextView textView4 = oppDinePlanBalanceItemBinding.issuedText;
            Intrinsics.checkNotNullExpressionValue(textView4, "issuedText");
            this.issuedTextView = textView4;
            TextView textView5 = oppDinePlanBalanceItemBinding.redeemedText;
            Intrinsics.checkNotNullExpressionValue(textView5, "redeemedText");
            this.redeemedTextView = textView5;
        }

        public final void bind(@NotNull DinePlanBalanceRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.iconImageView.setImageResource(item.getIconDrawableRes());
            this.titleTextView.setText(item.getTitle());
            this.balanceTextView.setText(String.valueOf(item.getBalance()));
            this.issuedTextView.setText(item.getIssueCopy());
            this.redeemedTextView.setText(item.getRedeemedCopy());
            TextView textView = this.availableTextView;
            DinePlanBalanceItemModelCopy dinePlanBalanceItemModelCopy = item.getDinePlanBalanceItemModelCopy();
            textView.setText(dinePlanBalanceItemModelCopy != null ? dinePlanBalanceItemModelCopy.getAvailable() : null);
        }
    }

    public DinePlanBalanceDA(@Nullable Context context) {
        Typeface typefaceG = a.g(context);
        Intrinsics.checkNotNullExpressionValue(typefaceG, "getTWDCFontRomanTypeface(...)");
        this.blackTypeface = typefaceG;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public DinePlanBalanceViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDinePlanBalanceItemBinding oppDinePlanBalanceItemBindingInflate = OppDinePlanBalanceItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDinePlanBalanceItemBindingInflate, "inflate(...)");
        return new DinePlanBalanceViewHolder(this, oppDinePlanBalanceItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull DinePlanBalanceViewHolder holder, @NotNull DinePlanBalanceRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
