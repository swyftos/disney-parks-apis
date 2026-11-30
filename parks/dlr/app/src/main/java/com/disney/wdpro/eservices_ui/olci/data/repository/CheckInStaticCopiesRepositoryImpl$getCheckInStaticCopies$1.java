package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.disney.wdpro.eservices_ui.key.mvp.model.ResortKeyModel;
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
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.CheckInStaticCopiesRepositoryImpl", f = "CheckInStaticCopiesRepositoryImpl.kt", i = {}, l = {ResortKeyModel.STATE_PRE_CHECKIN}, m = "getCheckInStaticCopies-IoAF18A", n = {}, s = {}, v = 1)
final class CheckInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CheckInStaticCopiesRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1(CheckInStaticCopiesRepositoryImpl checkInStaticCopiesRepositoryImpl, Continuation<? super CheckInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1> continuation) {
        super(continuation);
        this.this$0 = checkInStaticCopiesRepositoryImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= BluetoothController.ERROR;
        Object objMo173getCheckInStaticCopiesIoAF18A = this.this$0.mo173getCheckInStaticCopiesIoAF18A(this);
        return objMo173getCheckInStaticCopiesIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo173getCheckInStaticCopiesIoAF18A : Result.box-impl(objMo173getCheckInStaticCopiesIoAF18A);
    }
}
