package com.disney.wdpro.sag.store_list_uplift.presentation;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.monitoring.store_list_uplift.MobileCheckoutStoreListUpLiftEventRecorder;
import com.disney.wdpro.sag.store_list_uplift.domain.EmptyStoreListException;
import com.disney.wdpro.sag.store_list_uplift.domain.usecase.GetFacilityStoresUseCase;
import com.disney.wdpro.sag.store_list_uplift.domain.usecase.model.FacilityStoresResult;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreenModel;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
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
@DebugMetadata(c = "com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftViewModel$loadStores$1", f = "StoreListUpliftViewModel.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
final class StoreListUpliftViewModel$loadStores$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ StoreListUpliftViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoreListUpliftViewModel$loadStores$1(StoreListUpliftViewModel storeListUpliftViewModel, Continuation<? super StoreListUpliftViewModel$loadStores$1> continuation) {
        super(2, continuation);
        this.this$0 = storeListUpliftViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoreListUpliftViewModel$loadStores$1(this.this$0, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0._uiState.setValue(StoreListUiState.Loading.INSTANCE);
                this.this$0.storeListUpLiftEventRecorder.pageLoad(new MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Begin(null, null, 3, null));
                GetFacilityStoresUseCase getFacilityStores = this.this$0.useCases.getGetFacilityStores();
                this.label = 1;
                obj = getFacilityStores.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FacilityStoresResult facilityStoresResult = (FacilityStoresResult) obj;
            if (facilityStoresResult.isEmpty()) {
                this.this$0.handleLoadFailure(new EmptyStoreListException(), MobileCheckoutStoreListUpLiftEventRecorder.ErrorType.EmptyList);
                return Unit.INSTANCE;
            }
            StoreListScreenModel storeListScreenModelBuildScreenModel = this.this$0.buildScreenModel(facilityStoresResult);
            this.this$0._uiState.setValue(new StoreListUiState.Content(storeListScreenModelBuildScreenModel));
            this.this$0.analyticsHelper.trackStateStoreListUplift(storeListScreenModelBuildScreenModel, false);
            this.this$0.storeListUpLiftEventRecorder.pageLoad(new MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Success(null, null, facilityStoresResult.countParks(), facilityStoresResult.countStores(), 3, null));
            return Unit.INSTANCE;
        } catch (Exception e) {
            this.this$0.handleLoadFailure(e, MobileCheckoutStoreListUpLiftEventRecorder.ErrorType.Network);
        }
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
