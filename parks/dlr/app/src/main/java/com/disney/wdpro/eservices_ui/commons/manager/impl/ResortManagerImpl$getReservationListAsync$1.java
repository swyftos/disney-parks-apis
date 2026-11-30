package com.disney.wdpro.eservices_ui.commons.manager.impl;

import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.manager.impl.ResortManagerImpl", f = "ResortManagerImpl.kt", i = {}, l = {96}, m = "getReservationListAsync-IoAF18A", n = {}, s = {}, v = 1)
final class ResortManagerImpl$getReservationListAsync$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ResortManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ResortManagerImpl$getReservationListAsync$1(ResortManagerImpl resortManagerImpl, Continuation<? super ResortManagerImpl$getReservationListAsync$1> continuation) {
        super(continuation);
        this.this$0 = resortManagerImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= BluetoothController.ERROR;
        Object objMo36getReservationListAsyncIoAF18A = this.this$0.mo36getReservationListAsyncIoAF18A(this);
        return objMo36getReservationListAsyncIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo36getReservationListAsyncIoAF18A : Result.box-impl(objMo36getReservationListAsyncIoAF18A);
    }
}
