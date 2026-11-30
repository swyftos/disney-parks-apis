package com.onetrust.otpublishers.headless.cmp.api;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startPCAPICall$1$1", f = "CoroutineUtil.kt", i = {0}, l = {181, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY, 213}, m = "invokeSuspend", n = {"startTimeInMil"}, s = {"J$0"})
public final class k extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    public long o;
    public int p;
    public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.api.b q;
    public final /* synthetic */ String r;
    public final /* synthetic */ OTPublishersHeadlessSDK s;
    public final /* synthetic */ Ref.BooleanRef t;
    public final /* synthetic */ OTCallback u;

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startPCAPICall$1$1$2", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        public final /* synthetic */ OTCallback o;
        public final /* synthetic */ OTResponse p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(OTCallback oTCallback, OTResponse oTResponse, Continuation<? super a> continuation) {
            super(2, continuation);
            this.o = oTCallback;
            this.p = oTResponse;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.o, this.p, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new a(this.o, this.p, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            OTCallback oTCallback = this.o;
            if (oTCallback == null) {
                return null;
            }
            oTCallback.onSuccess(this.p);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startPCAPICall$1$1$3", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String o;
        public final /* synthetic */ OTCallback p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, OTCallback oTCallback, Continuation<? super b> continuation) {
            super(2, continuation);
            this.o = str;
            this.p = oTCallback;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.o, this.p, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new b(this.o, this.p, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            OTResponse oTResponse = new OTResponse(OTResponseType.OT_ERROR, 17, this.o, "");
            OTCallback oTCallback = this.p;
            if (oTCallback == null) {
                return null;
            }
            oTCallback.onFailure(oTResponse);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(com.onetrust.otpublishers.headless.cmp.api.b bVar, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, Ref.BooleanRef booleanRef, OTCallback oTCallback, Continuation continuation) {
        super(2, continuation);
        this.q = bVar;
        this.r = str;
        this.s = oTPublishersHeadlessSDK;
        this.t = booleanRef;
        this.u = oTCallback;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new k(this.q, this.r, this.s, this.t, this.u, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a9, code lost:
    
        if (kotlinx.coroutines.i.g(r10, r2, r9) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00bd, code lost:
    
        if (kotlinx.coroutines.i.g(r1, r3, r9) == r0) goto L25;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        long jCurrentTimeMillis;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.p;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.o;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        jCurrentTimeMillis = System.currentTimeMillis();
        com.onetrust.otpublishers.headless.cmp.api.b bVar = this.q;
        String str = this.r;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.s;
        this.o = jCurrentTimeMillis;
        this.p = 1;
        obj = com.onetrust.otpublishers.headless.cmp.api.b.b(bVar, str, oTPublishersHeadlessSDK, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        String str2 = (String) obj;
        com.onetrust.otpublishers.headless.cmp.h.i(System.currentTimeMillis(), jCurrentTimeMillis, 13);
        OTLogger.c("OTCMP", "OT CMP network call end time = " + System.currentTimeMillis());
        com.onetrust.otpublishers.headless.cmp.api.b bVar2 = this.q;
        Ref.BooleanRef booleanRef = this.t;
        OTLogger.c("OTCMP", "Network call completed with response: " + str2);
        if (com.onetrust.otpublishers.headless.cmp.api.b.j(bVar2, str2)) {
            booleanRef.element = false;
        }
        OTResponse oTResponse = new OTResponse(OTResponseType.OT_SUCCESS, 1, "OT data fetch successful.", str2.toString());
        if (this.t.element) {
            p2 p2VarC = g1.c();
            a aVar = new a(this.u, oTResponse, null);
            this.p = 2;
        } else {
            p2 p2VarC2 = g1.c();
            b bVar3 = new b(str2, this.u, null);
            this.p = 3;
        }
    }
}
