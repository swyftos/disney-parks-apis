package com.disney.wdpro.transportation.car_finder_ui.domain.usecase;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.util.Result;
import gp.v;
import gp.x;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import oo.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0096B¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetFacility;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/UseCase;", "", "Lgp/x;", "Loo/m;", "facilityRepository", "Lcom/disney/wdpro/facilityui/manager/m;", "facilityTypeContainer", "<init>", "(Loo/m;Lcom/disney/wdpro/facilityui/manager/m;)V", "params", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Result;", "invoke", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Loo/m;", "Lcom/disney/wdpro/facilityui/manager/m;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public class GetFacility extends UseCase<String, x> {

    @NotNull
    private final m facilityRepository;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.m facilityTypeContainer;

    @Inject
    public GetFacility(@NotNull m mVar, @NotNull com.disney.wdpro.facilityui.manager.m mVar2) {
        Intrinsics.checkNotNullParameter(mVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(mVar2, "facilityTypeContainer");
        this.facilityRepository = mVar;
        this.facilityTypeContainer = mVar2;
    }

    static /* synthetic */ Object invoke$suspendImpl(GetFacility getFacility, String str, Continuation<? super Result<? extends x>> continuation) {
        Facility facilityFindWithId = getFacility.facilityRepository.findWithId(str);
        return new Result.Success(new v(facilityFindWithId, getFacility.facilityTypeContainer.d(facilityFindWithId)));
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.domain.usecase.UseCase
    @Nullable
    public Object invoke(@NotNull String str, @NotNull Continuation<? super Result<? extends x>> continuation) {
        return invoke$suspendImpl(this, str, continuation);
    }
}
