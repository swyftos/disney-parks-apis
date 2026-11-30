package com.disney.wdpro.sag.store_list_uplift.presentation;

import android.location.Location;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.store_list_uplift.domain.usecase.model.FacilityStoresResult;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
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

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
@DebugMetadata(c = "com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftViewModel$onResume$1", f = "StoreListUpliftViewModel.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
final class StoreListUpliftViewModel$onResume$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ StoreListUpliftViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoreListUpliftViewModel$onResume$1(StoreListUpliftViewModel storeListUpliftViewModel, Continuation<? super StoreListUpliftViewModel$onResume$1> continuation) {
        super(2, continuation);
        this.this$0 = storeListUpliftViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoreListUpliftViewModel$onResume$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zm0.i<Location> locationUpdates = this.this$0.locationUpdatesProvider.getLocationUpdates();
            final StoreListUpliftViewModel storeListUpliftViewModel = this.this$0;
            zm0.j jVar = new zm0.j() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftViewModel$onResume$1.1
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Location) obj2, (Continuation<? super Unit>) continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object emit(Location location, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                    FacilityStoresResult facilityStoresResultRecalculate = storeListUpliftViewModel.useCases.getGetFacilityStores().recalculate(location);
                    if (facilityStoresResultRecalculate != null && !facilityStoresResultRecalculate.isEmpty()) {
                        storeListUpliftViewModel._uiState.setValue(new StoreListUiState.Content(storeListUpliftViewModel.buildScreenModel(facilityStoresResultRecalculate)));
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (locationUpdates.collect(jVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
