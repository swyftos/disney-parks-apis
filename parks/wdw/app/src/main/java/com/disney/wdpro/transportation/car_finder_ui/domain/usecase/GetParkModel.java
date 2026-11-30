package com.disney.wdpro.transportation.car_finder_ui.domain.usecase;

import com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepository;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkModel;
import com.disney.wdpro.transportation.car_finder_ui.util.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\n\u001a\u00020\u0002H\u0096B¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetParkModel;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/UseCase;", "", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "carFinderRepository", "Lcom/disney/wdpro/transportation/car_finder_ui/data/CarFinderRepository;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/data/CarFinderRepository;)V", "invoke", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Result;", "params", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public class GetParkModel extends UseCase<String, ParkModel> {

    @NotNull
    private final CarFinderRepository carFinderRepository;

    @Inject
    public GetParkModel(@NotNull CarFinderRepository carFinderRepository) {
        Intrinsics.checkNotNullParameter(carFinderRepository, "carFinderRepository");
        this.carFinderRepository = carFinderRepository;
    }

    static /* synthetic */ Object invoke$suspendImpl(GetParkModel getParkModel, String str, Continuation<? super Result<? extends ParkModel>> continuation) {
        return getParkModel.carFinderRepository.getParkModel(str, continuation);
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.domain.usecase.UseCase
    @Nullable
    public Object invoke(@NotNull String str, @NotNull Continuation<? super Result<? extends ParkModel>> continuation) {
        return invoke$suspendImpl(this, str, continuation);
    }
}
