package com.onetrust.otpublishers.headless.cmp.api;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startPCAPICall$1$1", f = "CoroutineUtil.kt", i = {0}, l = {214, 248, 253}, m = "invokeSuspend", n = {"startTimeInMil"}, s = {"J$0"})
public final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public long a;
    public int b;
    public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.api.a c;
    public final /* synthetic */ String d;
    public final /* synthetic */ OTPublishersHeadlessSDK e;
    public final /* synthetic */ Ref.BooleanRef f;
    public final /* synthetic */ OTCallback g;

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startPCAPICall$1$1$2", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ OTCallback a;
        public final /* synthetic */ OTResponse b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(OTCallback oTCallback, OTResponse oTResponse, Continuation<? super a> continuation) {
            super(2, continuation);
            this.a = oTCallback;
            this.b = oTResponse;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.a, this.b, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new a(this.a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            OTCallback oTCallback = this.a;
            if (oTCallback == null) {
                return null;
            }
            oTCallback.onSuccess(this.b);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startPCAPICall$1$1$3", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String a;
        public final /* synthetic */ OTCallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, OTCallback oTCallback, Continuation<? super b> continuation) {
            super(2, continuation);
            this.a = str;
            this.b = oTCallback;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.a, this.b, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new b(this.a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            OTResponse oTResponse = new OTResponse(OTResponseType.OT_ERROR, 17, this.a, "");
            OTCallback oTCallback = this.b;
            if (oTCallback == null) {
                return null;
            }
            oTCallback.onFailure(oTResponse);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(com.onetrust.otpublishers.headless.cmp.api.a aVar, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, Ref.BooleanRef booleanRef, OTCallback oTCallback, Continuation continuation) {
        super(2, continuation);
        this.c = aVar;
        this.d = str;
        this.e = oTPublishersHeadlessSDK;
        this.f = booleanRef;
        this.g = oTCallback;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new j(this.c, this.d, this.e, this.f, this.g, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c7, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r10, r2, r9) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00db, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r1, r3, r9) == r0) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.b;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.a;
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
        com.onetrust.otpublishers.headless.cmp.api.a aVar = this.c;
        String str = this.d;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
        this.a = jCurrentTimeMillis;
        this.b = 1;
        obj = com.onetrust.otpublishers.headless.cmp.api.a.a(aVar, str, oTPublishersHeadlessSDK, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        String str2 = (String) obj;
        com.onetrust.otpublishers.headless.cmp.h.a(System.currentTimeMillis(), jCurrentTimeMillis, 13);
        OTLogger.a("OTCMP", "OT CMP network call end time = " + System.currentTimeMillis());
        com.onetrust.otpublishers.headless.cmp.api.a aVar2 = this.c;
        Ref.BooleanRef booleanRef = this.f;
        OTLogger.a("OTCMP", "Network call completed with response: " + str2);
        if (com.onetrust.otpublishers.headless.cmp.api.a.a(aVar2, str2)) {
            booleanRef.element = false;
        }
        OTResponse oTResponse = new OTResponse(OTResponseType.OT_SUCCESS, 1, "OT data fetch successful.", str2.toString());
        if (this.f.element) {
            new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.c.a, ".OT_CMP_DEFAULT_USER").b().edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false).apply();
            MainCoroutineDispatcher main = Dispatchers.getMain();
            a aVar3 = new a(this.g, oTResponse, null);
            this.b = 2;
        } else {
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            b bVar = new b(str2, this.g, null);
            this.b = 3;
        }
    }
}
