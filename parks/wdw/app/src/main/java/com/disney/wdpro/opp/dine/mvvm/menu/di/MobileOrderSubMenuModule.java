package com.disney.wdpro.opp.dine.mvvm.menu.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.GetSubMenuProductModelWrapperUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.GetZeroMenuProductsRecyclerModelUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MobileOrderSubMenuUseCases;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/di/MobileOrderSubMenuModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "provideSubMenuUseCases", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MobileOrderSubMenuUseCases;", "getSubMenuProductModelWrapperUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetSubMenuProductModelWrapperUseCaseImpl;", "getZeroMenuProductsRecyclerModelUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetZeroMenuProductsRecyclerModelUseCaseImpl;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderSubMenuModule {
    public static final int $stable = 0;

    @NotNull
    public final MobileOrderSubMenuUseCases provideSubMenuUseCases(@NotNull GetSubMenuProductModelWrapperUseCaseImpl getSubMenuProductModelWrapperUseCase, @NotNull GetZeroMenuProductsRecyclerModelUseCaseImpl getZeroMenuProductsRecyclerModelUseCase) {
        Intrinsics.checkNotNullParameter(getSubMenuProductModelWrapperUseCase, "getSubMenuProductModelWrapperUseCase");
        Intrinsics.checkNotNullParameter(getZeroMenuProductsRecyclerModelUseCase, "getZeroMenuProductsRecyclerModelUseCase");
        return new MobileOrderSubMenuUseCases(getSubMenuProductModelWrapperUseCase, getZeroMenuProductsRecyclerModelUseCase);
    }
}
