package com.disney.wdpro.opp.dine.mvvm.promo.presentation.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.PromotionRecyclerModel;
import com.disney.wdpro.support.accessibility.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u000bJ#\u0010\r\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000bJ#\u0010\u0010\u001a\u00020\t2\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u000bR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA$PromotionsViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA;", "Lcom/disney/wdpro/opp/dine/ui/model/PromotionRecyclerModel;", "<init>", "()V", "holderPromotion", "itemPromotion", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setPromoCodeAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA$PromotionsViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/PromotionRecyclerModel;)V", "setButtonAccessibility", "setDetailLinkAccessibility", "holder", "item", "onBindViewHolderAccessibility", "Landroid/content/Context;", "contextPromotion", "Landroid/content/Context;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderPromotionViewAccessibilityDA implements com.disney.wdpro.commons.adapter.a<MobileOrderPromotionViewDA.PromotionsViewHolder, PromotionRecyclerModel> {
    public static final int $stable = 8;

    @Nullable
    private Context contextPromotion;

    private final void setButtonAccessibility(MobileOrderPromotionViewDA.PromotionsViewHolder holderPromotion, PromotionRecyclerModel itemPromotion) {
        holderPromotion.setContentDescriptionButton(new d(this.contextPromotion).m(itemPromotion.getApplyPromotionCta()).k(R.string.accessibility_button_suffix).p());
    }

    private final void setDetailLinkAccessibility(MobileOrderPromotionViewDA.PromotionsViewHolder holderPromotion, PromotionRecyclerModel itemPromotion) {
        holderPromotion.setContentDescriptionDetailLink(new d(this.contextPromotion).m(itemPromotion.getOfferDetailsLink()).k(R.string.accessibility_button_suffix).p());
    }

    private final void setPromoCodeAccessibility(MobileOrderPromotionViewDA.PromotionsViewHolder holderPromotion, PromotionRecyclerModel itemPromotion) {
        if (itemPromotion.getPromoCode() != null) {
            holderPromotion.setContentDescriptionPromoCode(new d(this.contextPromotion).k(R.string.opp_dine_promo_list_item_desc_txt_accessibility).o(itemPromotion.getPromoCode()).p());
        }
    }

    public void onBindViewHolderAccessibility(@NotNull MobileOrderPromotionViewDA.PromotionsViewHolder holder, @NotNull PromotionRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        this.contextPromotion = ((RecyclerView.g0) holder).itemView.getContext();
        setPromoCodeAccessibility(holder, item);
        setButtonAccessibility(holder, item);
        setDetailLinkAccessibility(holder, item);
    }
}
