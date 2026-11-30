package com.disney.wdpro.opp.dine.mvvm.promo.presentation.adapter;

import androidx.collection.m1;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.arrival_window.adapter.ArrivalWindowErrorStateDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.LoaderDA;
import com.disney.wdpro.opp.dine.ui.model.PromotionsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionsAdapter;", "Lcom/disney/wdpro/commons/adapter/b;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA$ActionsListener;)V", "Lcom/disney/wdpro/opp/dine/ui/model/PromotionsViewModel;", "promotionsViewModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setPromotionsDetails", "(Lcom/disney/wdpro/opp/dine/ui/model/PromotionsViewModel;)V", "showLoader", "()V", "Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateModel;", "errorStateModel", "showErrorScreen", "(Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderPromotionsAdapter extends com.disney.wdpro.commons.adapter.b {
    public static final int $stable = 8;

    public MobileOrderPromotionsAdapter(@NotNull MobileOrderPromotionViewDA.ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((e) this).delegateAdapters = m1Var;
        m1Var.k(MobileOrderPromotionViewDA.VIEW_TYPE, new MobileOrderPromotionViewDA(actionsListener));
        ((e) this).delegateAdapters.k(2040, new LoaderDA());
        ((e) this).delegateAdapters.k(10002, new ArrivalWindowErrorStateDA());
        m1 m1Var2 = new m1(0, 1, (DefaultConstructorMarker) null);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = m1Var2;
        m1Var2.k(MobileOrderPromotionViewDA.VIEW_TYPE, new MobileOrderPromotionViewAccessibilityDA());
    }

    public final void setPromotionsDetails(@Nullable PromotionsViewModel promotionsViewModel) {
        if (promotionsViewModel == null) {
            return;
        }
        ((e) this).items.clear();
        if (promotionsViewModel.getPromotionRecyclerModelList().size() != 0) {
            List list = ((e) this).items;
            List promotionRecyclerModelList = promotionsViewModel.getPromotionRecyclerModelList();
            Intrinsics.checkNotNullExpressionValue(promotionRecyclerModelList, "getPromotionRecyclerModelList(...)");
            list.addAll(promotionRecyclerModelList);
        }
        notifyDataSetChanged();
    }

    public final void showErrorScreen(@Nullable ArrivalWindowErrorStateDA.ArrivalWindowErrorStateModel errorStateModel) {
        ((e) this).items.clear();
        ((e) this).items.add(errorStateModel);
        notifyDataSetChanged();
    }

    public final void showLoader() {
        ((e) this).items.clear();
        ((e) this).items.add(LoaderDA.ITEM);
        notifyDataSetChanged();
    }
}
