package com.disney.wdpro.opp.dine.mvvm.product.presentation;

import androidx.lifecycle.e0;
import com.disney.wdpro.opp.dine.analytics.ItemDetailsScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.monitoring.menu_item.MobileOrderMenuItemEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.product.adapter.RequiredModifiersDA;
import com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailUseCases;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductState;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderProductViewModel;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel;", "analyticsHelper", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "itemDetailsScreenAnalyticsManager", "Lcom/disney/wdpro/opp/dine/analytics/ItemDetailsScreenAnalyticsManager;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "oppSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "eventRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder;", "productDetailUseCases", "Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailUseCases;", "productState", "Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductState;", "<init>", "(Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/analytics/ItemDetailsScreenAnalyticsManager;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder;Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailUseCases;Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductState;)V", "getRequiredModifierAdapterViewType", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hideProductSubtitle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getCustomizationLabel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderProductViewModel extends MobileOrderBaseProductViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ProductState productState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MobileOrderProductViewModel(@NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull ItemDetailsScreenAnalyticsManager itemDetailsScreenAnalyticsManager, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull OppSession oppSession, @NotNull MobileOrderMenuItemEventRecorder mobileOrderMenuItemEventRecorder, @NotNull MobileOrderProductDetailUseCases mobileOrderProductDetailUseCases, @NotNull ProductState productState) {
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

    @Override // com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderBaseProductViewModel
    @Nullable
    public String getCustomizationLabel() {
        if (this.productState.isCustomized()) {
            return getCopyProvider().getProductDetailCustomizedLabel();
        }
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderBaseProductViewModel
    protected int getRequiredModifierAdapterViewType() {
        return RequiredModifiersDA.VIEW_TYPE;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderBaseProductViewModel
    public boolean hideProductSubtitle() {
        return false;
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
    public /* bridge */ /* synthetic */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderBaseProductViewModel
    public /* bridge */ /* synthetic */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }
}
