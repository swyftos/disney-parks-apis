package com.disney.wdpro.opp.dine.mvvm.offers.presentation.adapter;

import androidx.collection.m1;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartDividerDA;
import com.disney.wdpro.opp.dine.ui.model.OfferDetailsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/adapter/MobileOrderOfferDetailsViewAdapter;", "Lcom/disney/wdpro/commons/adapter/b;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/ui/model/OfferDetailsViewModel;", "offerDetailsViewModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setOfferDetails", "(Lcom/disney/wdpro/opp/dine/ui/model/OfferDetailsViewModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderOfferDetailsViewAdapter extends b {
    public static final int $stable = 8;

    public MobileOrderOfferDetailsViewAdapter() {
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((e) this).delegateAdapters = m1Var;
        m1Var.k(MobileOrderOfferDetailsNameDA.VIEW_TYPE, new MobileOrderOfferDetailsNameDA());
        ((e) this).delegateAdapters.k(MobileOrderOfferDetailsItemDA.VIEW_TYPE, new MobileOrderOfferDetailsItemDA());
        ((e) this).delegateAdapters.k(MobileOrderOfferDetailsDisclaimerDA.VIEW_TYPE, new MobileOrderOfferDetailsDisclaimerDA());
        ((e) this).delegateAdapters.k(2019, new DinePlanCartDividerDA(R.layout.opp_dine_offer_details_divider));
    }

    public final void setOfferDetails(@Nullable OfferDetailsViewModel offerDetailsViewModel) {
        if (offerDetailsViewModel == null) {
            return;
        }
        ((e) this).items.clear();
        ((e) this).items.add(offerDetailsViewModel.getTitleRecyclerModel());
        List itemRecyclerModelList = offerDetailsViewModel.getItemRecyclerModelList();
        if (itemRecyclerModelList != null && !itemRecyclerModelList.isEmpty()) {
            ((e) this).items.addAll(itemRecyclerModelList);
        }
        if (offerDetailsViewModel.hasDisclaimer()) {
            ((e) this).items.add(DinePlanCartDividerDA.ITEM);
            ((e) this).items.add(offerDetailsViewModel.getDisclaimerRecyclerModel());
        }
        notifyDataSetChanged();
    }
}
