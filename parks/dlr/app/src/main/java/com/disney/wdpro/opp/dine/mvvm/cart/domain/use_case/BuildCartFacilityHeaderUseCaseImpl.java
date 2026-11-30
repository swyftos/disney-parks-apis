package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import com.disney.wdpro.opp.dine.mvvm.commons.entity.FacilityData;
import com.disney.wdpro.opp.dine.mvvm.commons.use_case.BaseBuildFacilityHeaderUseCase;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildCartFacilityHeaderUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/commons/use_case/BaseBuildFacilityHeaderUseCase;", "repository", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "getFacilityData", "Lcom/disney/wdpro/opp/dine/mvvm/commons/entity/FacilityData;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BuildCartFacilityHeaderUseCaseImpl extends BaseBuildFacilityHeaderUseCase {
    public static final int $stable = 0;

    @NotNull
    private final MobileOrderCartRepository repository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public BuildCartFacilityHeaderUseCaseImpl(@NotNull MobileOrderCartRepository mobileOrderCartRepository, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        super(mobileOrderCopyProvider);
        Intrinsics.checkNotNullParameter(mobileOrderCartRepository, "repository");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.repository = mobileOrderCartRepository;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.commons.use_case.BaseBuildFacilityHeaderUseCase
    @NotNull
    public FacilityData getFacilityData() {
        return this.repository.getFacilityData();
    }
}
