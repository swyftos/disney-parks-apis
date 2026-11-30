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

/* JADX INFO: loaded from: classes3.dex */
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

    @Nullable
    public static final Object await(@NotNull final Call call, @NotNull Continuation<? super Response> continuation) {
        final p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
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
            public static int m1015047B047B047B047B() {
                return 1;
            }

            /* JADX INFO: renamed from: ѻѻ047Bѻ047Bѻ047B, reason: contains not printable characters */
            public static int m1016047B047B047B() {
                return 47;
            }

            public void onFailure(@NotNull Call call2, @NotNull IOException e) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                int i = f544047B047B047B;
                if (((f545047B047B047B + i) * i) % f547047B047B != 0) {
                    f544047B047B047B = 70;
                    f546047B047B047B = 61;
                }
                if (((i + m1015047B047B047B047B()) * f544047B047B047B) % f547047B047B != f546047B047B047B) {
                    f544047B047B047B = 91;
                    f546047B047B047B = 12;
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
                int i = f544047B047B047B;
                if (((f545047B047B047B + i) * i) % f547047B047B != f546047B047B047B) {
                    f544047B047B047B = 0;
                    f546047B047B047B = m1016047B047B047B();
                }
                Intrinsics.checkNotNullParameter(response, "response");
                if (((f544047B047B047B + m1015047B047B047B047B()) * f544047B047B047B) % f547047B047B != f546047B047B047B) {
                    f544047B047B047B = m1016047B047B047B();
                    f546047B047B047B = 72;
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
            public static int m1017047B047B047B047B() {
                return 24;
            }

            /* JADX INFO: renamed from: ѻ047Bѻ047B047Bѻ047B, reason: contains not printable characters */
            public static int m1018047B047B047B047B() {
                return 1;
            }

            /* JADX INFO: renamed from: ѻѻ047B047B047Bѻ047B, reason: contains not printable characters */
            public static int m1019047B047B047B047B() {
                return 2;
            }

            /* JADX INFO: renamed from: ѻѻѻ047B047Bѻ047B, reason: contains not printable characters */
            public static int m1020047B047B047B() {
                return 0;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                int iM1017047B047B047B047B = m1017047B047B047B047B();
                int iM1018047B047B047B047B = (iM1017047B047B047B047B * (m1018047B047B047B047B() + iM1017047B047B047B047B)) % m1019047B047B047B047B();
                invoke((Throwable) obj);
                int iM1017047B047B047B047B2 = ((m1017047B047B047B047B() + m1018047B047B047B047B()) * m1017047B047B047B047B()) % m1019047B047B047B047B();
                m1020047B047B047B();
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable Throwable th) {
                if (((m1017047B047B047B047B() + m1018047B047B047B047B()) * m1017047B047B047B047B()) % m1019047B047B047B047B() != m1020047B047B047B()) {
                    int iM1017047B047B047B047B = m1017047B047B047B047B();
                    int iM1018047B047B047B047B = (iM1017047B047B047B047B * (m1018047B047B047B047B() + iM1017047B047B047B047B)) % m1019047B047B047B047B();
                }
                call.cancel();
            }
        });
        if (((m1014047B047B() + f542047B047B) * m1014047B047B()) % f540047B047B047B != f541047B047B) {
            f543047B = m1014047B047B();
            f541047B047B = m1014047B047B();
        }
        Object objU = pVar.u();
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = f543047B;
        if (((f542047B047B + i) * i) % f540047B047B047B != f541047B047B) {
            f543047B = m1014047B047B();
            f541047B047B = m1014047B047B();
        }
        if (objU == coroutine_suspended) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU;
    }

    /* JADX INFO: renamed from: ѻѻѻ047Bѻѻ047B, reason: contains not printable characters */
    public static int m1014047B047B() {
        return 48;
    }
}
