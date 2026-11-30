package com.disney.wdpro.opp.dine.mvvm.product.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import com.disney.wdpro.opp.dine.monitoring.menu_item.MobileOrderMenuItemEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.menu_item.MobileOrderMenuItemEventRecorderImpl;
import com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailUseCases;
import com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase;
import com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zp.c;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/di/MobileOrderProductModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorderImpl;", "impl", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder;", "provideMobileOrderMenuItemEventRecorder", "(Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorderImpl;)Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder;", "Lcom/disney/wdpro/opp/dine/analytics/ParkContextServiceImpl;", "Lzp/c;", "provideParkContextService", "(Lcom/disney/wdpro/opp/dine/analytics/ParkContextServiceImpl;)Lzp/c;", "Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailsRecyclerViewHandlerUseCase;", "provideMobileOrderProductDetailsRecyclerViewHandlerUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl;)Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailsRecyclerViewHandlerUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductState;", "provideProductState", "()Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductState;", "recyclerViewHandlerUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailUseCases;", "provideProductDetailUseCases", "(Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailsRecyclerViewHandlerUseCase;)Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailUseCases;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderProductModule {
    public static final int $stable = 0;

    @NotNull
    public final MobileOrderMenuItemEventRecorder provideMobileOrderMenuItemEventRecorder(@NotNull MobileOrderMenuItemEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderProductDetailsRecyclerViewHandlerUseCase provideMobileOrderProductDetailsRecyclerViewHandlerUseCase(@NotNull MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final c provideParkContextService(@NotNull ParkContextServiceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderProductDetailUseCases provideProductDetailUseCases(@NotNull MobileOrderProductDetailsRecyclerViewHandlerUseCase recyclerViewHandlerUseCase) {
        Intrinsics.checkNotNullParameter(recyclerViewHandlerUseCase, "recyclerViewHandlerUseCase");
        return new MobileOrderProductDetailUseCases(recyclerViewHandlerUseCase);
    }

    @NotNull
    public final ProductState provideProductState() {
        return new ProductState(null, false, false, false, null, 0, 0, null, null, null, false, null, false, null, 16383, null);
    }
}
