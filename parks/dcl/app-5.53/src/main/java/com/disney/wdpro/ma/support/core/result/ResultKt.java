package com.disney.wdpro.ma.support.core.result;

import com.disney.wdpro.analytics.CrashHelper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Result.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a1\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u0012\u0012\u0004\u0012\u00028\u00000\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\"#\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00018F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b*\n\u0010\u000e\"\u00020\r2\u00020\r*\u001c\u0010\u000f\u001a\u0004\b\u0000\u0010\u0000\"\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0001*\u001c\u0010\u0011\u001a\u0004\b\u0000\u0010\u0000\"\b\u0012\u0004\u0012\u00028\u00000\u00102\b\u0012\u0004\u0012\u00028\u00000\u0010¨\u0006\u0012"}, d2 = {"T", "Lcom/disney/wdpro/ma/support/core/result/Result;", "fallback", "successOr", "(Lcom/disney/wdpro/ma/support/core/result/Result;Ljava/lang/Object;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "Lcom/disney/wdpro/analytics/CrashHelper;", "crashHelper", "getDataOrReportCrashAndNull", "(Lcom/disney/wdpro/ma/support/core/result/Result;Lcom/disney/wdpro/analytics/CrashHelper;)Ljava/lang/Object;", "getData", "(Lcom/disney/wdpro/ma/support/core/result/Result;)Ljava/lang/Object;", "data", "Lcom/disney/wdpro/ma/support/core/result/Result$Failure;", "MAFailure", "MAResult", "Lcom/disney/wdpro/ma/support/core/result/Result$Success;", "MASuccess", "ma-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1603#2,9:169\n1855#2:178\n1856#2:180\n1612#2:181\n1#3:179\n*S KotlinDebug\n*F\n+ 1 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n123#1:169,9\n123#1:178\n123#1:180\n123#1:181\n123#1:179\n*E\n"})
public final class ResultKt {
    public static final <T> T successOr(Result<? extends T> result, T t) {
        T t2;
        Intrinsics.checkNotNullParameter(result, "<this>");
        Result.Success success = result instanceof Result.Success ? (Result.Success) result : null;
        return (success == null || (t2 = (T) success.getData()) == null) ? t : t2;
    }

    public static final <T> T getData(Result<? extends T> result) {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Result.Success success = result instanceof Result.Success ? (Result.Success) result : null;
        if (success != null) {
            return (T) success.getData();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final <T> T getDataOrReportCrashAndNull(Result<? extends T> result, CrashHelper crashHelper) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        if (result instanceof Result.Success) {
            return (T) ((Result.Success) result).getData();
        }
        if (result instanceof Result.Failure) {
            crashHelper.recordHandledException(((Result.Failure) result).getException());
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
