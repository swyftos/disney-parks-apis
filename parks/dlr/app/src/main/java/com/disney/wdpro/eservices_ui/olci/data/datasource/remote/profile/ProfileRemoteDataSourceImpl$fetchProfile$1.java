package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile;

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
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile.ProfileRemoteDataSourceImpl", f = "ProfileRemoteDataSourceImpl.kt", i = {}, l = {15}, m = "fetchProfile-IoAF18A", n = {}, s = {}, v = 1)
final class ProfileRemoteDataSourceImpl$fetchProfile$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProfileRemoteDataSourceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProfileRemoteDataSourceImpl$fetchProfile$1(ProfileRemoteDataSourceImpl profileRemoteDataSourceImpl, Continuation<? super ProfileRemoteDataSourceImpl$fetchProfile$1> continuation) {
        super(continuation);
        this.this$0 = profileRemoteDataSourceImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= BluetoothController.ERROR;
        Object objMo160fetchProfileIoAF18A = this.this$0.mo160fetchProfileIoAF18A(this);
        return objMo160fetchProfileIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo160fetchProfileIoAF18A : Result.box-impl(objMo160fetchProfileIoAF18A);
    }
}
