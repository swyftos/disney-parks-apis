package com.inmobile.auth.api;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, d2 = {"await", "Lokhttp3/Response;", "Lokhttp3/Call;", "(Lokhttp3/Call;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAFAServerApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AFAServerApi.kt\ncom/inmobile/auth/api/AFAServerApiKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,251:1\n314#2,11:252\n*S KotlinDebug\n*F\n+ 1 AFAServerApi.kt\ncom/inmobile/auth/api/AFAServerApiKt\n*L\n236#1:252,11\n*E\n"})
public final class AFAServerApiKt {

    /* JADX INFO: renamed from: ѻ047B047Bѻѻѻ047B, reason: contains not printable characters */
    public static int f499047B047B047B = 2;

    /* JADX INFO: renamed from: ѻ047Bѻѻѻѻ047B, reason: contains not printable characters */
    public static int f500047B047B = 0;

    /* JADX INFO: renamed from: ѻѻ047Bѻѻѻ047B, reason: contains not printable characters */
    public static int f501047B047B = 1;

    /* JADX INFO: renamed from: ѻѻѻѻѻѻ047B, reason: contains not printable characters */
    public static int f502047B = 11;

    public static final Object await(final Call call, Continuation<? super Response> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        call.enqueue(new Callback() { // from class: com.inmobile.auth.api.AFAServerApiKt$await$2$1

            /* JADX INFO: renamed from: ѻ047Bѻ047Bѻѻ047B, reason: contains not printable characters */
            public static int f503047B047B047B = 52;

            /* JADX INFO: renamed from: ѻ047Bѻѻ047Bѻ047B, reason: contains not printable characters */
            public static int f504047B047B047B = 1;

            /* JADX INFO: renamed from: ѻѻ047B047Bѻѻ047B, reason: contains not printable characters */
            public static int f505047B047B047B = 0;

            /* JADX INFO: renamed from: ѻѻѻѻ047Bѻ047B, reason: contains not printable characters */
            public static int f506047B047B = 2;

            /* JADX INFO: renamed from: ѻ047B047B047Bѻѻ047B, reason: contains not printable characters */
            public static int m604047B047B047B047B() {
                return 1;
            }

            /* JADX INFO: renamed from: ѻѻ047Bѻ047Bѻ047B, reason: contains not printable characters */
            public static int m605047B047B047B() {
                return 47;
            }

            public void onFailure(Call call2, IOException e) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                int i = f503047B047B047B;
                if (((f504047B047B047B + i) * i) % f506047B047B != 0) {
                    f503047B047B047B = 70;
                    f505047B047B047B = 61;
                }
                if (((i + m604047B047B047B047B()) * f503047B047B047B) % f506047B047B != f505047B047B047B) {
                    f503047B047B047B = 91;
                    f505047B047B047B = 12;
                }
                if (cancellableContinuationImpl.isCancelled()) {
                    return;
                }
                CancellableContinuation<Response> cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.Companion;
                cancellableContinuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
            }

            public void onResponse(Call call2, Response response) {
                Intrinsics.checkNotNullParameter(call2, "call");
                int i = f503047B047B047B;
                if (((f504047B047B047B + i) * i) % f506047B047B != f505047B047B047B) {
                    f503047B047B047B = 0;
                    f505047B047B047B = m605047B047B047B();
                }
                Intrinsics.checkNotNullParameter(response, "response");
                if (((f503047B047B047B + m604047B047B047B047B()) * f503047B047B047B) % f506047B047B != f505047B047B047B) {
                    f503047B047B047B = m605047B047B047B();
                    f505047B047B047B = 72;
                }
                cancellableContinuationImpl.resumeWith(Result.constructor-impl(response));
            }
        });
        cancellableContinuationImpl.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.inmobile.auth.api.AFAServerApiKt$await$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: ѻ047B047Bѻ047Bѻ047B, reason: contains not printable characters */
            public static int m606047B047B047B047B() {
                return 24;
            }

            /* JADX INFO: renamed from: ѻ047Bѻ047B047Bѻ047B, reason: contains not printable characters */
            public static int m607047B047B047B047B() {
                return 1;
            }

            /* JADX INFO: renamed from: ѻѻ047B047B047Bѻ047B, reason: contains not printable characters */
            public static int m608047B047B047B047B() {
                return 2;
            }

            /* JADX INFO: renamed from: ѻѻѻ047B047Bѻ047B, reason: contains not printable characters */
            public static int m609047B047B047B() {
                return 0;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                int iM606047B047B047B047B = m606047B047B047B047B();
                int iM607047B047B047B047B = (iM606047B047B047B047B * (m607047B047B047B047B() + iM606047B047B047B047B)) % m608047B047B047B047B();
                invoke((Throwable) obj);
                int iM606047B047B047B047B2 = ((m606047B047B047B047B() + m607047B047B047B047B()) * m606047B047B047B047B()) % m608047B047B047B047B();
                m609047B047B047B();
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                if (((m606047B047B047B047B() + m607047B047B047B047B()) * m606047B047B047B047B()) % m608047B047B047B047B() != m609047B047B047B()) {
                    int iM606047B047B047B047B = m606047B047B047B047B();
                    int iM607047B047B047B047B = (iM606047B047B047B047B * (m607047B047B047B047B() + iM606047B047B047B047B)) % m608047B047B047B047B();
                }
                call.cancel();
            }
        });
        if (((m603047B047B() + f501047B047B) * m603047B047B()) % f499047B047B047B != f500047B047B) {
            f502047B = m603047B047B();
            f500047B047B = m603047B047B();
        }
        Object result = cancellableContinuationImpl.getResult();
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = f502047B;
        if (((f501047B047B + i) * i) % f499047B047B047B != f500047B047B) {
            f502047B = m603047B047B();
            f500047B047B = m603047B047B();
        }
        if (result == coroutine_suspended) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: renamed from: ѻѻѻ047Bѻѻ047B, reason: contains not printable characters */
    public static int m603047B047B() {
        return 48;
    }
}
