package com.disney.wdpro.opp.dine.mvvm.product.presentation;

import android.os.Bundle;
import androidx.lifecycle.e0;
import com.disney.wdpro.opp.dine.analytics.ItemDetailsScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.monitoring.menu_item.MobileOrderMenuItemEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.product.adapter.SingleRequiredModifiersDA;
import com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailUseCases;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductState;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J$\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020'H\u0016J\n\u0010(\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010)\u001a\u00020!H\u0014R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006+"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBeverageProductViewModel;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel;", "analyticsHelper", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "itemDetailsScreenAnalyticsManager", "Lcom/disney/wdpro/opp/dine/analytics/ItemDetailsScreenAnalyticsManager;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "oppSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "eventRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder;", "productDetailUseCases", "Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailUseCases;", "productState", "Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductState;", "<init>", "(Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/analytics/ItemDetailsScreenAnalyticsManager;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder;Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailUseCases;Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductState;)V", "selectedRequiredFlavor", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getSelectedRequiredFlavor$annotations", "()V", "getSelectedRequiredFlavor", "()Ljava/lang/String;", "setSelectedRequiredFlavor", "(Ljava/lang/String;)V", "onSaveInstanceState", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "session", "Landroid/os/Bundle;", "onRestore", "onSingleRequiredModifierSelected", "position", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "modifier", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;", "selectedModifierItem", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierItemRecyclerModel;", "hideProductSubtitle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getCustomizationLabel", "getRequiredModifierAdapterViewType", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderBeverageProductViewModel extends MobileOrderBaseProductViewModel {

    @NotNull
    private static final String STATE_PRODUCT_SELECTED_FLAVOR = "STATE_PRODUCT_SELECTED_FLAVOR";

    @NotNull
    private final ProductState productState;

    @Nullable
    private String selectedRequiredFlavor;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MobileOrderBeverageProductViewModel(@NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull ItemDetailsScreenAnalyticsManager itemDetailsScreenAnalyticsManager, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull OppSession oppSession, @NotNull MobileOrderMenuItemEventRecorder mobileOrderMenuItemEventRecorder, @NotNull MobileOrderProductDetailUseCases mobileOrderProductDetailUseCases, @NotNull ProductState productState) {
        super(oppAnalyticsHelper, itemDetailsScreenAnalyticsManager, mobileOrderCopyProvider, oppSession, mobileOrderMenuItemEventRecorder, mobileOrderProductDetailUseCases, productState);
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(itemDetailsScreenAnalyticsManager, "itemDetailsScreenAnalyticsManager");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(mobileOrderMenuItemEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(mobileOrderProductDetailUseCases, "productDetailUseCases");
        Intrinsics.checkNotNullParameter(productState, "productState");
        this.productState = productState;
    }

    public static /* synthetic */ void getSelectedRequiredFlavor$annotations() {
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderBaseProductViewModel
    @Nullable
    public String getCustomizationLabel() {
        String beverageProductDescription = getCopyProvider().getBeverageProductDescription();
        if (this.productState.isCustomized()) {
            return getCopyProvider().getProductDetailCustomizedLabel();
        }
        if (fb.m.b(this.selectedRequiredFlavor)) {
            return null;
        }
        return beverageProductDescription;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderBaseProductViewModel
    protected int getRequiredModifierAdapterViewType() {
        return SingleRequiredModifiersDA.VIEW_TYPE;
    }

    @Nullable
    public final String getSelectedRequiredFlavor() {
        return this.selectedRequiredFlavor;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderBaseProductViewModel
    public boolean hideProductSubtitle() {
        return !this.productState.isCustomized();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderBaseProductViewModel
    public /* bridge */ /* synthetic */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderBaseProductViewModel
    public /* bridge */ /* synthetic */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderBaseProductViewModel
    public void onRestore(@NotNull Bundle session) {
        Intrinsics.checkNotNullParameter(session, "session");
        super.onRestore(session);
        if (session.containsKey(STATE_PRODUCT_SELECTED_FLAVOR)) {
            this.selectedRequiredFlavor = session.getString(STATE_PRODUCT_SELECTED_FLAVOR);
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderBaseProductViewModel
    public void onSaveInstanceState(@NotNull Bundle session) {
        Intrinsics.checkNotNullParameter(session, "session");
        super.onSaveInstanceState(session);
        if (fb.m.b(this.selectedRequiredFlavor)) {
            session.putString(STATE_PRODUCT_SELECTED_FLAVOR, this.selectedRequiredFlavor);
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderBaseProductViewModel
    public void onSingleRequiredModifierSelected(int position, @Nullable ProductModifierRecyclerModel modifier, @Nullable ProductModifierItemRecyclerModel selectedModifierItem) {
        super.onSingleRequiredModifierSelected(position, modifier, selectedModifierItem);
        this.selectedRequiredFlavor = selectedModifierItem != null ? selectedModifierItem.getName() : null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderBaseProductViewModel
    public /* bridge */ /* synthetic */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderBaseProductViewModel
    public /* bridge */ /* synthetic */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }

    public final void setSelectedRequiredFlavor(@Nullable String str) {
        this.selectedRequiredFlavor = str;
    }
}
