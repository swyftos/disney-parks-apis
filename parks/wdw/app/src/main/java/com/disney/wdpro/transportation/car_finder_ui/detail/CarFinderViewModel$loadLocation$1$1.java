package com.disney.wdpro.transportation.car_finder_ui.detail;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.CarFinderModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkListCopiesModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetParkModel;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorNewRelicUtils;
import com.disney.wdpro.transportation.car_finder_ui.util.Result;
import com.disney.wdpro.transportation.car_finder_ui.util.TransformationUtilsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX})
@DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$loadLocation$1$1", f = "CarFinderViewModel.kt", i = {LocationModel.PARK_INDEX, LocationModel.PARK_INDEX}, l = {428}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-with-CarFinderViewModel$loadLocation$1$1$1"}, s = {"L$1", "I$0"}, v = 1)
final class CarFinderViewModel$loadLocation$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocationModel $this_apply;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CarFinderViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CarFinderViewModel$loadLocation$1$1(CarFinderViewModel carFinderViewModel, LocationModel locationModel, Continuation<? super CarFinderViewModel$loadLocation$1$1> continuation) {
        super(2, continuation);
        this.this$0 = carFinderViewModel;
        this.$this_apply = locationModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CarFinderViewModel$loadLocation$1$1(this.this$0, this.$this_apply, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:33:0x00c9  */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        com.disney.wdpro.commons.livedata.b bVar;
        CarFinderViewModel carFinderViewModel;
        Object objOnLoadLocation;
        ParkListCopiesModel parkListCopiesModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.commons.livedata.b bVar2 = this.this$0.carFinderStatesMutableLiveData;
            CarFinderViewModel carFinderViewModel2 = this.this$0;
            LocationModel locationModel = this.$this_apply;
            GetParkModel getParkModel = carFinderViewModel2.getParkModel;
            String park = locationModel.getPark();
            this.L$0 = carFinderViewModel2;
            this.L$1 = bVar2;
            this.I$0 = 0;
            this.label = 1;
            Object objInvoke = getParkModel.invoke(park, (Continuation<? super Result<? extends ParkModel>>) this);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            bVar = bVar2;
            carFinderViewModel = carFinderViewModel2;
            obj = objInvoke;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (com.disney.wdpro.commons.livedata.b) this.L$1;
            CarFinderViewModel carFinderViewModel3 = (CarFinderViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            carFinderViewModel = carFinderViewModel3;
        }
        Result result = (Result) obj;
        if (result instanceof Result.Success) {
            ParkModel parkModel = (ParkModel) ((Result.Success) result).getData();
            CarFinderModel carFinderModel = carFinderViewModel.carFinderModel;
            carFinderViewModel.parkModel = TransformationUtilsKt.prependPleaseSelectRow(parkModel, (carFinderModel == null || (parkListCopiesModel = carFinderModel.getParkListCopiesModel()) == null) ? null : parkListCopiesModel.getPleaseSelectText());
            if (carFinderViewModel.carFinderModel != null) {
                LocationModel locationModel2 = carFinderViewModel.location;
                if (locationModel2 instanceof LocationModel.ThemePark) {
                    LocationModel.ThemePark themePark = (LocationModel.ThemePark) locationModel2;
                    objOnLoadLocation = CarFinderViewModel.onLoadLocation$default(carFinderViewModel, carFinderViewModel.parkModel, themePark.getLot(), null, themePark.getSection(), 4, null);
                } else if (locationModel2 instanceof LocationModel.WaterPark) {
                    objOnLoadLocation = CarFinderViewModel.onLoadLocation$default(carFinderViewModel, carFinderViewModel.parkModel, null, null, ((LocationModel.WaterPark) locationModel2).getSection(), 6, null);
                } else if (locationModel2 instanceof LocationModel.Garage) {
                    LocationModel.Garage garage = (LocationModel.Garage) locationModel2;
                    objOnLoadLocation = carFinderViewModel.onLoadLocation(carFinderViewModel.parkModel, garage.getGarage(), garage.getLevel(), garage.getSection());
                } else {
                    objOnLoadLocation = CarFinderViewModel.State.ManualError.INSTANCE;
                }
                if (objOnLoadLocation == null) {
                    objOnLoadLocation = CarFinderViewModel.State.ManualError.INSTANCE;
                }
            } else {
                objOnLoadLocation = CarFinderViewModel.State.ManualError.INSTANCE;
            }
            bVar.setValue(objOnLoadLocation);
        } else {
            if (!(result instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            carFinderViewModel.newRelicUtils.logError(CarLocatorNewRelicUtils.ErrorType.DATA_EXCEPTION, CarLocatorNewRelicUtils.ErrorCode.PROPERTIES, ((Result.Failure) result).getException());
            bVar.setValue(CarFinderViewModel.onLoadLocation$default(carFinderViewModel, null, null, null, null, 14, null));
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
