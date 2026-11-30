package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.domain.CheckInException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl", f = "CheckInRepositoryImpl.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {137, 142, 170}, m = "fetchRemoteData-yxL6bBk", n = {"reservationNumber", "sourceCheckIn", "localeAsString", "pageKey", "reservationNumber", "sourceCheckIn", "localeAsString", "pageKey", "resortItem", "reservationNumber", "sourceCheckIn", "localeAsString", "pageKey", "resortItem"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
final class CheckInRepositoryImpl$fetchRemoteData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CheckInRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInRepositoryImpl$fetchRemoteData$1(CheckInRepositoryImpl checkInRepositoryImpl, Continuation<? super CheckInRepositoryImpl$fetchRemoteData$1> continuation) {
        super(continuation);
        this.this$0 = checkInRepositoryImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws CheckInException {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM70fetchRemoteDatayxL6bBk = this.this$0.m70fetchRemoteDatayxL6bBk(null, null, null, null, this);
        return objM70fetchRemoteDatayxL6bBk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM70fetchRemoteDatayxL6bBk : Result.box-impl(objM70fetchRemoteDatayxL6bBk);
    }
}
