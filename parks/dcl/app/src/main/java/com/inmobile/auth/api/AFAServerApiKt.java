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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, d2 = {"await", "Lokhttp3/Response;", "Lokhttp3/Call;", "(Lokhttp3/Call;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAFAServerApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AFAServerApi.kt\ncom/inmobile/auth/api/AFAServerApiKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,251:1\n314#2,11:252\n*S KotlinDebug\n*F\n+ 1 AFAServerApi.kt\ncom/inmobile/auth/api/AFAServerApiKt\n*L\n236#1:252,11\n*E\n"})
public final class AFAServerApiKt {

    /* JADX INFO: renamed from: ѻ047B047Bѻѻѻ047B, reason: contains not printable characters */
    public static int f540047B047B047B = 2;

    /* JADX INFO: renamed from: ѻ047Bѻѻѻѻ047B, reason: contains not printable characters */
    public static int f541047B047B = 0;

    /* JADX INFO: renamed from: ѻѻ047Bѻѻѻ047B, reason: contains not printable characters */
    public static int f542047B047B = 1;

    /* JADX INFO: renamed from: ѻѻѻѻѻѻ047B, reason: contains not printable characters */
    public static int f543047B = 11;

    public static final Object await(final Call call, Continuation<? super Response> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        call.enqueue(new Callback() { // from class: com.inmobile.auth.api.AFAServerApiKt$await$2$1

            /* JADX INFO: renamed from: ѻ047Bѻ047Bѻѻ047B, reason: contains not printable characters */
            public static int f544047B047B047B = 52;

            /* JADX INFO: renamed from: ѻ047Bѻѻ047Bѻ047B, reason: contains not printable characters */
            public static int f545047B047B047B = 1;

            /* JADX INFO: renamed from: ѻѻ047B047Bѻѻ047B, reason: contains not printable characters */
            public static int f546047B047B047B = 0;

            /* JADX INFO: renamed from: ѻѻѻѻ047Bѻ047B, reason: contains not printable characters */
            public static int f547047B047B = 2;

            /* JADX INFO: renamed from: ѻ047B047B047Bѻѻ047B, reason: contains not printable characters */
            public static int m5429047B047B047B047B() {
                return 1;
            }

            /* JADX INFO: renamed from: ѻѻ047Bѻ047Bѻ047B, reason: contains not printable characters */
            public static int m5430047B047B047B() {
                return 47;
            }

            @Override // okhttp3.Callback
            public void onFailure(Call call2, IOException e) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                int i = f544047B047B047B;
                if (((f545047B047B047B + i) * i) % f547047B047B != 0) {
                    f544047B047B047B = 70;
                    f546047B047B047B = 61;
                }
                if (((i + m5429047B047B047B047B()) * f544047B047B047B) % f547047B047B != f546047B047B047B) {
                    f544047B047B047B = 91;
                    f546047B047B047B = 12;
                }
                if (cancellableContinuationImpl.isCancelled()) {
                    return;
                }
                CancellableContinuation<Response> cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m7411constructorimpl(ResultKt.createFailure(e)));
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call2, Response response) {
                Intrinsics.checkNotNullParameter(call2, "call");
                int i = f544047B047B047B;
                if (((f545047B047B047B + i) * i) % f547047B047B != f546047B047B047B) {
                    f544047B047B047B = 0;
                    f546047B047B047B = m5430047B047B047B();
                }
                Intrinsics.checkNotNullParameter(response, "response");
                if (((f544047B047B047B + m5429047B047B047B047B()) * f544047B047B047B) % f547047B047B != f546047B047B047B) {
                    f544047B047B047B = m5430047B047B047B();
                    f546047B047B047B = 72;
                }
                cancellableContinuationImpl.resumeWith(Result.m7411constructorimpl(response));
            }
        });
        cancellableContinuationImpl.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.inmobile.auth.api.AFAServerApiKt$await$2$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: ѻ047B047Bѻ047Bѻ047B, reason: contains not printable characters */
            public static int m5431047B047B047B047B() {
                return 24;
            }

            /* JADX INFO: renamed from: ѻ047Bѻ047B047Bѻ047B, reason: contains not printable characters */
            public static int m5432047B047B047B047B() {
                return 1;
            }

            /* JADX INFO: renamed from: ѻѻ047B047B047Bѻ047B, reason: contains not printable characters */
            public static int m5433047B047B047B047B() {
                return 2;
            }

            /* JADX INFO: renamed from: ѻѻѻ047B047Bѻ047B, reason: contains not printable characters */
            public static int m5434047B047B047B() {
                return 0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                int iM5431047B047B047B047B = m5431047B047B047B047B();
                int iM5432047B047B047B047B = (iM5431047B047B047B047B * (m5432047B047B047B047B() + iM5431047B047B047B047B)) % m5433047B047B047B047B();
                invoke2(th);
                int iM5431047B047B047B047B2 = ((m5431047B047B047B047B() + m5432047B047B047B047B()) * m5431047B047B047B047B()) % m5433047B047B047B047B();
                m5434047B047B047B();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                if (((m5431047B047B047B047B() + m5432047B047B047B047B()) * m5431047B047B047B047B()) % m5433047B047B047B047B() != m5434047B047B047B()) {
                    int iM5431047B047B047B047B = m5431047B047B047B047B();
                    int iM5432047B047B047B047B = (iM5431047B047B047B047B * (m5432047B047B047B047B() + iM5431047B047B047B047B)) % m5433047B047B047B047B();
                }
                call.cancel();
            }
        });
        if (((m5428047B047B() + f542047B047B) * m5428047B047B()) % f540047B047B047B != f541047B047B) {
            f543047B = m5428047B047B();
            f541047B047B = m5428047B047B();
        }
        Object result = cancellableContinuationImpl.getResult();
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = f543047B;
        if (((f542047B047B + i) * i) % f540047B047B047B != f541047B047B) {
            f543047B = m5428047B047B();
            f541047B047B = m5428047B047B();
        }
        if (result == coroutine_suspended) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: renamed from: ѻѻѻ047Bѻѻ047B, reason: contains not printable characters */
    public static int m5428047B047B() {
        return 48;
    }
}
