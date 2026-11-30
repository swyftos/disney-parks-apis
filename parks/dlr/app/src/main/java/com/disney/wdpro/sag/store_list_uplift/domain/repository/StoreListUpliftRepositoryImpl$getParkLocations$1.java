package com.disney.wdpro.sag.store_list_uplift.domain.repository;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.manual_enter_barcode.ManualEnterCodeViewModel;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.sag.store_list_uplift.domain.repository.StoreListUpliftRepositoryImpl", f = "StoreListUpliftRepositoryImpl.kt", i = {}, l = {ManualEnterCodeViewModel.BARCODE_MAX_CHARS_LENGTH}, m = "getParkLocations-IoAF18A", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
final class StoreListUpliftRepositoryImpl$getParkLocations$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StoreListUpliftRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoreListUpliftRepositoryImpl$getParkLocations$1(StoreListUpliftRepositoryImpl storeListUpliftRepositoryImpl, Continuation<? super StoreListUpliftRepositoryImpl$getParkLocations$1> continuation) {
        super(continuation);
        this.this$0 = storeListUpliftRepositoryImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo301getParkLocationsIoAF18A = this.this$0.mo301getParkLocationsIoAF18A(this);
        return objMo301getParkLocationsIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo301getParkLocationsIoAF18A : Result.box-impl(objMo301getParkLocationsIoAF18A);
    }
}
