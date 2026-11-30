package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ErrorContent;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInException;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.service.model.resort.ResortItem;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl$fetchRemoteData$2", f = "CheckInRepositoryImpl.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {156, 161}, m = "invokeSuspend", n = {"$this$coroutineScope", "deferredStaticContent", "deferredRoomCheckIn", "$this$coroutineScope", "deferredStaticContent", "deferredRoomCheckIn", "staticContentResult"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
final class CheckInRepositoryImpl$fetchRemoteData$2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $localeAsString;
    final /* synthetic */ String $reservationNumber;
    final /* synthetic */ ResortItem $resortItem;
    final /* synthetic */ String $sourceCheckIn;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ CheckInRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInRepositoryImpl$fetchRemoteData$2(CheckInRepositoryImpl checkInRepositoryImpl, ResortItem resortItem, String str, String str2, String str3, Continuation<? super CheckInRepositoryImpl$fetchRemoteData$2> continuation) {
        super(2, continuation);
        this.this$0 = checkInRepositoryImpl;
        this.$resortItem = resortItem;
        this.$reservationNumber = str;
        this.$sourceCheckIn = str2;
        this.$localeAsString = str3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CheckInRepositoryImpl$fetchRemoteData$2 checkInRepositoryImpl$fetchRemoteData$2 = new CheckInRepositoryImpl$fetchRemoteData$2(this.this$0, this.$resortItem, this.$reservationNumber, this.$sourceCheckIn, this.$localeAsString, continuation);
        checkInRepositoryImpl$fetchRemoteData$2.L$0 = obj;
        return checkInRepositoryImpl$fetchRemoteData$2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.j0 */
    /* JADX WARN: Code duplicated, block: B:19:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:25:0x00cd  */
    public final Object invokeSuspend(Object obj) throws j0, CheckInException {
        w0 w0VarB;
        w0 w0VarB2;
        Object objAwait;
        Object objAwait2;
        Object obj2;
        CheckInStaticContent checkInStaticContent;
        ErrorContent errorContent;
        p0 p0Var = (p0) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            w0VarB = i.b(p0Var, (CoroutineContext) null, (r0) null, new CheckInRepositoryImpl$fetchRemoteData$2$deferredStaticContent$1(this.this$0, this.$resortItem, null), 3, (Object) null);
            w0VarB2 = i.b(p0Var, (CoroutineContext) null, (r0) null, new CheckInRepositoryImpl$fetchRemoteData$2$deferredRoomCheckIn$1(this.this$0, this.$reservationNumber, this.$resortItem, this.$sourceCheckIn, this.$localeAsString, null), 3, (Object) null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.L$1 = SpillingKt.nullOutSpilledVariable(w0VarB);
            this.L$2 = w0VarB2;
            this.label = 1;
            objAwait = w0VarB.await(this);
            if (objAwait != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            w0VarB2 = (w0) this.L$2;
            w0 w0Var = (w0) this.L$1;
            ResultKt.throwOnFailure(obj);
            w0VarB = w0Var;
            objAwait = obj;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.L$3;
            ResultKt.throwOnFailure(obj);
            objAwait2 = obj;
        }
        Object obj3 = ((Result) objAwait2).unbox-impl();
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        checkInStaticContent = (CheckInStaticContent) obj2;
        CheckInRepositoryImpl checkInRepositoryImpl = this.this$0;
        ResortItem resortItem = this.$resortItem;
        if (checkInStaticContent != null) {
            errorContent = checkInStaticContent.getErrorContent();
        } else {
            errorContent = null;
        }
        checkInRepositoryImpl.verifyRoomCheckInDetails(resortItem, errorContent, checkInStaticContent != null ? checkInStaticContent.getCheckedInContent() : null, obj3);
        return Unit.INSTANCE;
        Object obj4 = ((Result) objAwait).unbox-impl();
        this.this$0.verifyStaticContent(obj4, this.$resortItem);
        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
        this.L$1 = SpillingKt.nullOutSpilledVariable(w0VarB);
        this.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB2);
        this.L$3 = obj4;
        this.label = 2;
        objAwait2 = w0VarB2.await(this);
        if (objAwait2 != coroutine_suspended) {
            obj2 = obj4;
            Object obj5 = ((Result) objAwait2).unbox-impl();
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            checkInStaticContent = (CheckInStaticContent) obj2;
            CheckInRepositoryImpl checkInRepositoryImpl2 = this.this$0;
            ResortItem resortItem2 = this.$resortItem;
            if (checkInStaticContent != null) {
                errorContent = checkInStaticContent.getErrorContent();
            } else {
                errorContent = null;
            }
            checkInRepositoryImpl2.verifyRoomCheckInDetails(resortItem2, errorContent, checkInStaticContent != null ? checkInStaticContent.getCheckedInContent() : null, obj5);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
