package com.coroutines.auth.api;

import com.coroutines.InMobileRootLogCallback;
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

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, d2 = {"await", "Lokhttp3/Response;", "Lokhttp3/Call;", "(Lokhttp3/Call;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = InMobileRootLogCallback.f210442, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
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
        final p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.D();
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
            public static int m577047B047B047B047B() {
                return 1;
            }

            /* JADX INFO: renamed from: ѻѻ047Bѻ047Bѻ047B, reason: contains not printable characters */
            public static int m578047B047B047B() {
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
                if (((i + m577047B047B047B047B()) * f503047B047B047B) % f506047B047B != f505047B047B047B) {
                    f503047B047B047B = 91;
                    f505047B047B047B = 12;
                }
                if (pVar.isCancelled()) {
                    return;
                }
                n<Response> nVar = pVar;
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
            }

            public void onResponse(Call call2, Response response) {
                Intrinsics.checkNotNullParameter(call2, "call");
                int i = f503047B047B047B;
                if (((f504047B047B047B + i) * i) % f506047B047B != f505047B047B047B) {
                    f503047B047B047B = 0;
                    f505047B047B047B = m578047B047B047B();
                }
                Intrinsics.checkNotNullParameter(response, "response");
                if (((f503047B047B047B + m577047B047B047B047B()) * f503047B047B047B) % f506047B047B != f505047B047B047B) {
                    f503047B047B047B = m578047B047B047B();
                    f505047B047B047B = 72;
                }
                pVar.resumeWith(Result.constructor-impl(response));
            }
        });
        pVar.u(new Function1<Throwable, Unit>() { // from class: com.inmobile.auth.api.AFAServerApiKt$await$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: ѻ047B047Bѻ047Bѻ047B, reason: contains not printable characters */
            public static int m579047B047B047B047B() {
                return 24;
            }

            /* JADX INFO: renamed from: ѻ047Bѻ047B047Bѻ047B, reason: contains not printable characters */
            public static int m580047B047B047B047B() {
                return 1;
            }

            /* JADX INFO: renamed from: ѻѻ047B047B047Bѻ047B, reason: contains not printable characters */
            public static int m581047B047B047B047B() {
                return 2;
            }

            /* JADX INFO: renamed from: ѻѻѻ047B047Bѻ047B, reason: contains not printable characters */
            public static int m582047B047B047B() {
                return 0;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                int iM579047B047B047B047B = m579047B047B047B047B();
                int iM580047B047B047B047B = (iM579047B047B047B047B * (m580047B047B047B047B() + iM579047B047B047B047B)) % m581047B047B047B047B();
                invoke((Throwable) obj);
                int iM579047B047B047B047B2 = ((m579047B047B047B047B() + m580047B047B047B047B()) * m579047B047B047B047B()) % m581047B047B047B047B();
                m582047B047B047B();
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                if (((m579047B047B047B047B() + m580047B047B047B047B()) * m579047B047B047B047B()) % m581047B047B047B047B() != m582047B047B047B()) {
                    int iM579047B047B047B047B = m579047B047B047B047B();
                    int iM580047B047B047B047B = (iM579047B047B047B047B * (m580047B047B047B047B() + iM579047B047B047B047B)) % m581047B047B047B047B();
                }
                call.cancel();
            }
        });
        if (((m576047B047B() + f501047B047B) * m576047B047B()) % f499047B047B047B != f500047B047B) {
            f502047B = m576047B047B();
            f500047B047B = m576047B047B();
        }
        Object objV = pVar.v();
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = f502047B;
        if (((f501047B047B + i) * i) % f499047B047B047B != f500047B047B) {
            f502047B = m576047B047B();
            f500047B047B = m576047B047B();
        }
        if (objV == coroutine_suspended) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objV;
    }

    /* JADX INFO: renamed from: ѻѻѻ047Bѻѻ047B, reason: contains not printable characters */
    public static int m576047B047B() {
        return 48;
    }
}
