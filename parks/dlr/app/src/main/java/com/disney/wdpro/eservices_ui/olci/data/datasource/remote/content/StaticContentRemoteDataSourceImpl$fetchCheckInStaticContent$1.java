package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.content;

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
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.datasource.remote.content.StaticContentRemoteDataSourceImpl", f = "StaticContentRemoteDataSourceImpl.kt", i = {0}, l = {19}, m = "fetchCheckInStaticContent-gIAlu-s", n = {"facilityId"}, s = {"L$0"}, v = 1)
final class StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StaticContentRemoteDataSourceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1(StaticContentRemoteDataSourceImpl staticContentRemoteDataSourceImpl, Continuation<? super StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1> continuation) {
        super(continuation);
        this.this$0 = staticContentRemoteDataSourceImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= BluetoothController.ERROR;
        Object objMo154fetchCheckInStaticContentgIAlus = this.this$0.mo154fetchCheckInStaticContentgIAlus(null, this);
        return objMo154fetchCheckInStaticContentgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo154fetchCheckInStaticContentgIAlus : Result.box-impl(objMo154fetchCheckInStaticContentgIAlus);
    }
}
