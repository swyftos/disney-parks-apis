package com.disney.wdpro.opp.dine.mvvm.offers.presentation.adapter;

import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.databinding.OppDineOfferDetailsItemBinding;
import com.disney.wdpro.opp.dine.ui.model.OfferDetailsItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.widget.OppBulletSpan;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0010\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/adapter/MobileOrderOfferDetailsItemDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/adapter/MobileOrderOfferDetailsItemDA$OfferItemViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/OfferDetailsItemRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/adapter/MobileOrderOfferDetailsItemDA$OfferItemViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/adapter/MobileOrderOfferDetailsItemDA$OfferItemViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/OfferDetailsItemRecyclerModel;)V", "Companion", "OfferItemViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderOfferDetailsItemDA implements c<OfferItemViewHolder, OfferDetailsItemRecyclerModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 5001;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/adapter/MobileOrderOfferDetailsItemDA$OfferItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineOfferDetailsItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/adapter/MobileOrderOfferDetailsItemDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineOfferDetailsItemBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/model/OfferDetailsItemRecyclerModel;", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/OfferDetailsItemRecyclerModel;)V", "Landroid/widget/TextView;", "offerItem", "Landroid/widget/TextView;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class OfferItemViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView offerItem;
        final /* synthetic */ MobileOrderOfferDetailsItemDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OfferItemViewHolder(@NotNull MobileOrderOfferDetailsItemDA mobileOrderOfferDetailsItemDA, OppDineOfferDetailsItemBinding oppDineOfferDetailsItemBinding) {
            super(oppDineOfferDetailsItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineOfferDetailsItemBinding, "binding");
            this.this$0 = mobileOrderOfferDetailsItemDA;
            TextView textView = oppDineOfferDetailsItemBinding.oppDineOfferItem;
            Intrinsics.checkNotNullExpressionValue(textView, "oppDineOfferItem");
            this.offerItem = textView;
        }

        public final void bind(@NotNull OfferDetailsItemRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            SpannableString spannableString = new SpannableString(item.getDetail());
            spannableString.setSpan(new OppBulletSpan(((RecyclerView.g0) this).itemView.getContext()), 0, item.getDetail().length(), 17);
            this.offerItem.setText(spannableString);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public OfferItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineOfferDetailsItemBinding oppDineOfferDetailsItemBindingInflate = OppDineOfferDetailsItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineOfferDetailsItemBindingInflate, "inflate(...)");
        return new OfferItemViewHolder(this, oppDineOfferDetailsItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull OfferItemViewHolder holder, @NotNull OfferDetailsItemRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
