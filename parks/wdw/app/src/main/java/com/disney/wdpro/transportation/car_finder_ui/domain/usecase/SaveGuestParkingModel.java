package com.disney.wdpro.transportation.car_finder_ui.domain.usecase;

import com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepository;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.util.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u0002H\u0096B¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/SaveGuestParkingModel;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/SingleUseCase;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "carFinderRepository", "Lcom/disney/wdpro/transportation/car_finder_ui/data/CarFinderRepository;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/data/CarFinderRepository;)V", "invoke", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Result;", "", "params", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public class SaveGuestParkingModel extends SingleUseCase<GuestParkingModel> {

    @NotNull
    private final CarFinderRepository carFinderRepository;

    @Inject
    public SaveGuestParkingModel(@NotNull CarFinderRepository carFinderRepository) {
        Intrinsics.checkNotNullParameter(carFinderRepository, "carFinderRepository");
        this.carFinderRepository = carFinderRepository;
    }

    static /* synthetic */ Object invoke$suspendImpl(SaveGuestParkingModel saveGuestParkingModel, GuestParkingModel guestParkingModel, Continuation<? super Result<Unit>> continuation) {
        return saveGuestParkingModel.carFinderRepository.saveGuestParkingModel(guestParkingModel, continuation);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public Object invoke2(@NotNull GuestParkingModel guestParkingModel, @NotNull Continuation<? super Result<Unit>> continuation) {
        return invoke$suspendImpl(this, guestParkingModel, continuation);
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.domain.usecase.SingleUseCase
    public /* bridge */ /* synthetic */ Object invoke(GuestParkingModel guestParkingModel, Continuation continuation) {
        return invoke2(guestParkingModel, (Continuation<? super Result<Unit>>) continuation);
    }
}
