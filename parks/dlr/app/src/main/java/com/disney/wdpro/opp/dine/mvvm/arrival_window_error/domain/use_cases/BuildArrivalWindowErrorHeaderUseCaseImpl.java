package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.o;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository;
import com.disney.wdpro.opp.dine.mvvm.commons.entity.FacilityData;
import com.disney.wdpro.opp.dine.mvvm.commons.use_case.BaseBuildFacilityHeaderUseCase;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/BuildArrivalWindowErrorHeaderUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/commons/use_case/BaseBuildFacilityHeaderUseCase;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepository;", "repository", "<init>", "(Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepository;)V", "Lcom/disney/wdpro/opp/dine/mvvm/commons/entity/FacilityData;", "getFacilityData", "()Lcom/disney/wdpro/opp/dine/mvvm/commons/entity/FacilityData;", "facilityData", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/o;", "getAccessibilityModel", "(Lcom/disney/wdpro/opp/dine/mvvm/commons/entity/FacilityData;)Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/o;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepository;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BuildArrivalWindowErrorHeaderUseCaseImpl extends BaseBuildFacilityHeaderUseCase {
    public static final int $stable = 0;

    @NotNull
    private final MobileOrderArrivalWindowErrorRepository repository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public BuildArrivalWindowErrorHeaderUseCaseImpl(@NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull MobileOrderArrivalWindowErrorRepository mobileOrderArrivalWindowErrorRepository) {
        super(mobileOrderCopyProvider);
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(mobileOrderArrivalWindowErrorRepository, "repository");
        this.repository = mobileOrderArrivalWindowErrorRepository;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.commons.use_case.BaseBuildFacilityHeaderUseCase
    @NotNull
    public o getAccessibilityModel(@NotNull FacilityData facilityData) {
        Intrinsics.checkNotNullParameter(facilityData, "facilityData");
        MobileOrderCopyProvider copyProvider = getCopyProvider();
        String name = facilityData.getName();
        if (name == null) {
            name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        return new o(copyProvider.recommendArrivalWindowAccessibilityLocationName(name), (String) null, (String) null, 6, (DefaultConstructorMarker) null);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.commons.use_case.BaseBuildFacilityHeaderUseCase
    @NotNull
    public FacilityData getFacilityData() {
        return this.repository.getFacilityData();
    }
}
