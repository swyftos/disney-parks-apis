package com.disney.wdpro.ma.support.connectivity.repository;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.connectivity.ConnectivityStatusNotifier;
import com.disney.wdpro.ma.support.connectivity.errors.NoConnectionException;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J>\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b2\"\u0010\t\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nH\u0086@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/connectivity/repository/ConnectivityAwareRepository;", MMEConstants.EMPTY, "connectionStatusNotifier", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier;", "<init>", "(Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier;)V", "executeServiceCall", "Lcom/disney/wdpro/ma/support/core/result/Result;", "T", "serviceCall", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-connectivity_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public abstract class ConnectivityAwareRepository {
    private final ConnectivityStatusNotifier connectionStatusNotifier;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.connectivity.repository.ConnectivityAwareRepository$executeServiceCall$1, reason: invalid class name */
    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.support.connectivity.repository.ConnectivityAwareRepository", f = "ConnectivityAwareRepository.kt", i = {InMobileRootLogCallback.f2004420442, 1}, l = {13, 14}, m = "executeServiceCall", n = {"serviceCall", "serviceCall"}, s = {"L$0", "L$0"}, v = 1)
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConnectivityAwareRepository.this.executeServiceCall(null, this);
        }
    }

    public ConnectivityAwareRepository(ConnectivityStatusNotifier connectivityStatusNotifier) {
        Intrinsics.checkNotNullParameter(connectivityStatusNotifier, "connectionStatusNotifier");
        this.connectionStatusNotifier = connectivityStatusNotifier;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <T> Object executeServiceCall(Function1<? super Continuation<? super Result<? extends T>>, ? extends Object> function1, Continuation<? super Result<? extends T>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object currentConnectivityStatus = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(currentConnectivityStatus);
            ConnectivityStatusNotifier connectivityStatusNotifier = this.connectionStatusNotifier;
            anonymousClass1.L$0 = function1;
            anonymousClass1.label = 1;
            currentConnectivityStatus = connectivityStatusNotifier.getCurrentConnectivityStatus(anonymousClass1);
            if (currentConnectivityStatus != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(currentConnectivityStatus);
            return currentConnectivityStatus;
        }
        function1 = (Function1) anonymousClass1.L$0;
        ResultKt.throwOnFailure(currentConnectivityStatus);
        if (!(((ConnectivityStatusNotifier.ConnectivityStatus) currentConnectivityStatus) instanceof ConnectivityStatusNotifier.ConnectivityStatus.InternetConnectionAvailable)) {
            return new Result.Failure(new NoConnectionException());
        }
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(function1);
        anonymousClass1.label = 2;
        Object objInvoke = function1.invoke(anonymousClass1);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }
}
