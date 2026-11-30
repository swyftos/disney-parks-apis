package com.disney.wdpro.opp.dine.mvvm.promo.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails;
import com.disney.wdpro.opp.dine.databinding.OppDinePromoListItemLayoutBinding;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.PromotionRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA$PromotionsViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/PromotionRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA$PromotionsViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA$PromotionsViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/PromotionRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA$ActionsListener;", "Companion", "ActionsListener", "PromotionsViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderPromotionViewDA implements c<PromotionsViewHolder, PromotionRecyclerModel> {
    public static final int VIEW_TYPE = 6000;

    @Nullable
    private final ActionsListener actionsListener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA$ActionsListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onPromoSelected", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "promoDetails", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;", "onViewPromoDetailsClicked", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onPromoSelected(@NotNull PromoDetails promoDetails);

        void onViewPromoDetailsClicked(@NotNull PromoDetails promoDetails);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA$PromotionsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDinePromoListItemLayoutBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA;Lcom/disney/wdpro/opp/dine/databinding/OppDinePromoListItemLayoutBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/model/PromotionRecyclerModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/PromotionRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "contentDescription", "setContentDescriptionPromoCode", "(Ljava/lang/CharSequence;)V", "setContentDescriptionDetailLink", "setContentDescriptionButton", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "descriptionTextView", "promoCodeTextView", "promoDetailLink", "promoButton", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;", "promoDetails", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMobileOrderPromotionViewDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderPromotionViewDA.kt\ncom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA$PromotionsViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
    public final class PromotionsViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView descriptionTextView;

        @NotNull
        private final TextView promoButton;

        @NotNull
        private final TextView promoCodeTextView;

        @NotNull
        private final TextView promoDetailLink;
        private PromoDetails promoDetails;
        final /* synthetic */ MobileOrderPromotionViewDA this$0;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PromotionsViewHolder(@NotNull final MobileOrderPromotionViewDA mobileOrderPromotionViewDA, OppDinePromoListItemLayoutBinding oppDinePromoListItemLayoutBinding) {
            super(oppDinePromoListItemLayoutBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDinePromoListItemLayoutBinding, "binding");
            this.this$0 = mobileOrderPromotionViewDA;
            TextView textView = oppDinePromoListItemLayoutBinding.promoTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "promoTitle");
            this.titleTextView = textView;
            TextView textView2 = oppDinePromoListItemLayoutBinding.promoDescription;
            Intrinsics.checkNotNullExpressionValue(textView2, "promoDescription");
            this.descriptionTextView = textView2;
            TextView textView3 = oppDinePromoListItemLayoutBinding.promoCodeDescription;
            Intrinsics.checkNotNullExpressionValue(textView3, "promoCodeDescription");
            this.promoCodeTextView = textView3;
            TextView textView4 = oppDinePromoListItemLayoutBinding.promoDetailsLink;
            Intrinsics.checkNotNullExpressionValue(textView4, "promoDetailsLink");
            this.promoDetailLink = textView4;
            TextView textView5 = oppDinePromoListItemLayoutBinding.applyPromoBtn;
            Intrinsics.checkNotNullExpressionValue(textView5, "applyPromoBtn");
            this.promoButton = textView5;
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.promo.presentation.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MobileOrderPromotionViewDA.PromotionsViewHolder._init_$lambda$0(this.a, mobileOrderPromotionViewDA, view);
                }
            });
            textView5.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.promo.presentation.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MobileOrderPromotionViewDA.PromotionsViewHolder._init_$lambda$1(this.a, mobileOrderPromotionViewDA, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(PromotionsViewHolder promotionsViewHolder, MobileOrderPromotionViewDA mobileOrderPromotionViewDA, View view) {
            PromoDetails promoDetails = promotionsViewHolder.promoDetails;
            if (promoDetails == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promoDetails");
                promoDetails = null;
            }
            ActionsListener actionsListener = mobileOrderPromotionViewDA.actionsListener;
            if (actionsListener != null) {
                actionsListener.onViewPromoDetailsClicked(promoDetails);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(PromotionsViewHolder promotionsViewHolder, MobileOrderPromotionViewDA mobileOrderPromotionViewDA, View view) {
            PromoDetails promoDetails = promotionsViewHolder.promoDetails;
            if (promoDetails == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promoDetails");
                promoDetails = null;
            }
            ActionsListener actionsListener = mobileOrderPromotionViewDA.actionsListener;
            if (actionsListener != null) {
                actionsListener.onPromoSelected(promoDetails);
            }
        }

        public final void bind(@NotNull PromotionRecyclerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            PromoDetails promoDetails = model.getPromoDetails();
            Intrinsics.checkNotNullExpressionValue(promoDetails, "getPromoDetails(...)");
            this.promoDetails = promoDetails;
            this.titleTextView.setText(model.getTitle());
            this.descriptionTextView.setText(model.getDescription());
            this.promoCodeTextView.setText(model.getPromoCodeLabel());
            this.promoDetailLink.setText(model.getOfferDetailsLink());
            this.promoButton.setText(model.getApplyPromotionCta());
        }

        public final void setContentDescriptionButton(@Nullable CharSequence contentDescription) {
            this.promoButton.setContentDescription(contentDescription);
        }

        public final void setContentDescriptionDetailLink(@Nullable CharSequence contentDescription) {
            this.promoDetailLink.setContentDescription(contentDescription);
        }

        public final void setContentDescriptionPromoCode(@Nullable CharSequence contentDescription) {
            this.promoCodeTextView.setContentDescription(contentDescription);
        }
    }

    public MobileOrderPromotionViewDA(@Nullable ActionsListener actionsListener) {
        this.actionsListener = actionsListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public PromotionsViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDinePromoListItemLayoutBinding oppDinePromoListItemLayoutBindingInflate = OppDinePromoListItemLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDinePromoListItemLayoutBindingInflate, "inflate(...)");
        return new PromotionsViewHolder(this, oppDinePromoListItemLayoutBindingInflate);
    }

    public void onBindViewHolder(@NotNull PromotionsViewHolder holder, @NotNull PromotionRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
