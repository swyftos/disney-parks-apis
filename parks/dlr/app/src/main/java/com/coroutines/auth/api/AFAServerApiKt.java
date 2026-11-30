package com.coroutines.auth.api;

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
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, d2 = {"await", "Lokhttp3/Response;", "Lokhttp3/Call;", "(Lokhttp3/Call;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAFAServerApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AFAServerApi.kt\ncom/inmobile/auth/api/AFAServerApiKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,251:1\n314#2,11:252\n*S KotlinDebug\n*F\n+ 1 AFAServerApi.kt\ncom/inmobile/auth/api/AFAServerApiKt\n*L\n236#1:252,11\n*E\n"})
public final class AFAServerApiKt {

    /* JADX INFO: renamed from: ѻ047B047Bѻѻѻ047B, reason: contains not printable characters */
    public static int f509047B047B047B = 2;

    /* JADX INFO: renamed from: ѻ047Bѻѻѻѻ047B, reason: contains not printable characters */
    public static int f510047B047B = 0;

    /* JADX INFO: renamed from: ѻѻ047Bѻѻѻ047B, reason: contains not printable characters */
    public static int f511047B047B = 1;

    /* JADX INFO: renamed from: ѻѻѻѻѻѻ047B, reason: contains not printable characters */
    public static int f512047B = 11;

    @Nullable
    public static final Object await(@NotNull final Call call, @NotNull Continuation<? super Response> continuation) {
        final p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        call.enqueue(new Callback() { // from class: com.inmobile.auth.api.AFAServerApiKt$await$2$1

            /* JADX INFO: renamed from: ѻ047Bѻ047Bѻѻ047B, reason: contains not printable characters */
            public static int f513047B047B047B = 52;

            /* JADX INFO: renamed from: ѻ047Bѻѻ047Bѻ047B, reason: contains not printable characters */
            public static int f514047B047B047B = 1;

            /* JADX INFO: renamed from: ѻѻ047B047Bѻѻ047B, reason: contains not printable characters */
            public static int f515047B047B047B = 0;

            /* JADX INFO: renamed from: ѻѻѻѻ047Bѻ047B, reason: contains not printable characters */
            public static int f516047B047B = 2;

            /* JADX INFO: renamed from: ѻ047B047B047Bѻѻ047B, reason: contains not printable characters */
            public static int m913047B047B047B047B() {
                return 1;
            }

            /* JADX INFO: renamed from: ѻѻ047Bѻ047Bѻ047B, reason: contains not printable characters */
            public static int m914047B047B047B() {
                return 47;
            }

            public void onFailure(@NotNull Call call2, @NotNull IOException e) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                int i = f513047B047B047B;
                if (((f514047B047B047B + i) * i) % f516047B047B != 0) {
                    f513047B047B047B = 70;
                    f515047B047B047B = 61;
                }
                if (((i + m913047B047B047B047B()) * f513047B047B047B) % f516047B047B != f515047B047B047B) {
                    f513047B047B047B = 91;
                    f515047B047B047B = 12;
                }
                if (pVar.isCancelled()) {
                    return;
                }
                n<Response> nVar = pVar;
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
            }

            public void onResponse(@NotNull Call call2, @NotNull Response response) {
                Intrinsics.checkNotNullParameter(call2, "call");
                int i = f513047B047B047B;
                if (((f514047B047B047B + i) * i) % f516047B047B != f515047B047B047B) {
                    f513047B047B047B = 0;
                    f515047B047B047B = m914047B047B047B();
                }
                Intrinsics.checkNotNullParameter(response, "response");
                if (((f513047B047B047B + m913047B047B047B047B()) * f513047B047B047B) % f516047B047B != f515047B047B047B) {
                    f513047B047B047B = m914047B047B047B();
                    f515047B047B047B = 72;
                }
                pVar.resumeWith(Result.constructor-impl(response));
            }
        });
        pVar.v(new Function1<Throwable, Unit>() { // from class: com.inmobile.auth.api.AFAServerApiKt$await$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: ѻ047B047Bѻ047Bѻ047B, reason: contains not printable characters */
            public static int m915047B047B047B047B() {
                return 24;
            }

            /* JADX INFO: renamed from: ѻ047Bѻ047B047Bѻ047B, reason: contains not printable characters */
            public static int m916047B047B047B047B() {
                return 1;
            }

            /* JADX INFO: renamed from: ѻѻ047B047B047Bѻ047B, reason: contains not printable characters */
            public static int m917047B047B047B047B() {
                return 2;
            }

            /* JADX INFO: renamed from: ѻѻѻ047B047Bѻ047B, reason: contains not printable characters */
            public static int m918047B047B047B() {
                return 0;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                int iM915047B047B047B047B = m915047B047B047B047B();
                int iM916047B047B047B047B = (iM915047B047B047B047B * (m916047B047B047B047B() + iM915047B047B047B047B)) % m917047B047B047B047B();
                invoke((Throwable) obj);
                int iM915047B047B047B047B2 = ((m915047B047B047B047B() + m916047B047B047B047B()) * m915047B047B047B047B()) % m917047B047B047B047B();
                m918047B047B047B();
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable Throwable th) {
                if (((m915047B047B047B047B() + m916047B047B047B047B()) * m915047B047B047B047B()) % m917047B047B047B047B() != m918047B047B047B()) {
                    int iM915047B047B047B047B = m915047B047B047B047B();
                    int iM916047B047B047B047B = (iM915047B047B047B047B * (m916047B047B047B047B() + iM915047B047B047B047B)) % m917047B047B047B047B();
                }
                call.cancel();
            }
        });
        if (((m912047B047B() + f511047B047B) * m912047B047B()) % f509047B047B047B != f510047B047B) {
            f512047B = m912047B047B();
            f510047B047B = m912047B047B();
        }
        Object objU = pVar.u();
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = f512047B;
        if (((f511047B047B + i) * i) % f509047B047B047B != f510047B047B) {
            f512047B = m912047B047B();
            f510047B047B = m912047B047B();
        }
        if (objU == coroutine_suspended) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU;
    }

    /* JADX INFO: renamed from: ѻѻѻ047Bѻѻ047B, reason: contains not printable characters */
    public static int m912047B047B() {
        return 48;
    }
}
