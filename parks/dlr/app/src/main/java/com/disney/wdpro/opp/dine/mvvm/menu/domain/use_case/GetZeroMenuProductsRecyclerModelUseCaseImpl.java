package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuCategory;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.ZeroMenuProductsRecyclerModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetZeroMenuProductsRecyclerModelUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetZeroMenuProductsRecyclerModelUseCase;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "invoke", "Lcom/disney/wdpro/opp/dine/ui/model/ZeroMenuProductsRecyclerModel;", "menuCategory", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuCategory;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetZeroMenuProductsRecyclerModelUseCaseImpl implements GetZeroMenuProductsRecyclerModelUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @Inject
    public GetZeroMenuProductsRecyclerModelUseCaseImpl(@NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.copyProvider = mobileOrderCopyProvider;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.GetZeroMenuProductsRecyclerModelUseCase
    @NotNull
    public ZeroMenuProductsRecyclerModel invoke(@NotNull MenuCategory menuCategory) {
        Intrinsics.checkNotNullParameter(menuCategory, "menuCategory");
        String messageTitle = menuCategory.getMessageTitle();
        String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        if (messageTitle == null) {
            messageTitle = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String messageBody = menuCategory.getMessageBody();
        if (messageBody != null) {
            str = messageBody;
        }
        String messageAction = menuCategory.getMessageAction();
        if (messageAction == null) {
            messageAction = this.copyProvider.getMenuSubmenuMessageAction();
        }
        return new ZeroMenuProductsRecyclerModel(messageTitle, str, messageAction);
    }
}
