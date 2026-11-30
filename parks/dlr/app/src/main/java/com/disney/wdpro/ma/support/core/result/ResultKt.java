package com.disney.wdpro.ma.support.core.result;

import androidx.lifecycle.r0;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u001c\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a0\u0010\b\u001a\u00020\u0007\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\b¢\u0006\u0004\b\b\u0010\t\u001a1\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u0012\u0012\u0004\u0012\u00028\u00000\u0001j\b\u0012\u0004\u0012\u00028\u0000`\n2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a`\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0001j\b\u0012\u0004\u0012\u00028\u0000`\n\"\u0004\b\u0000\u0010\u0000*\u0012\u0012\u0004\u0012\u00028\u00000\u0001j\b\u0012\u0004\u0012\u00028\u0000`\n2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00070\u000fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a`\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0001j\b\u0012\u0004\u0012\u00028\u0000`\n\"\u0004\b\u0000\u0010\u0000*\u0012\u0012\u0004\u0012\u00028\u00000\u0001j\b\u0012\u0004\u0012\u00028\u0000`\n2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00070\u000fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0015\u001ad\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0001j\b\u0012\u0004\u0012\u00028\u0000`\n\"\u0004\b\u0000\u0010\u0000*\u0012\u0012\u0004\u0012\u00028\u00000\u0001j\b\u0012\u0004\u0012\u00028\u0000`\n2%\u0010\u0013\u001a!\u0012\u0017\u0012\u00150\u0019j\u0002`\u001a¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00070\u000fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0015\u001aR\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u001c*\b\u0012\u0004\u0012\u00028\u00000\u00012!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00010\u000fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u0015\u001a{\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00020\u0001\"\u0004\b\u0000\u0010\u001f\"\u0004\b\u0001\u0010 \"\u0004\b\u0002\u0010!*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00010\u000126\u0010\u001d\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b($\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(%\u0012\u0004\u0012\u00028\u00020#H\u0086\bø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a7\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*\"\b\b\u0000\u0010\u0000*\u00020(*\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000\u0001j\b\u0012\u0004\u0012\u00028\u0000`\n0)¢\u0006\u0004\b+\u0010,\u001a7\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u001c*\u00028\u00002\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00010-H\u0086\bø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a\u0011\u00103\u001a\u000202*\u000201¢\u0006\u0004\b3\u00104\u001a)\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\b\b\u0000\u0010\u0000*\u00020(*\n\u0012\u0006\u0012\u0004\u0018\u00018\u000005¢\u0006\u0004\b6\u00107\u001aL\u0010\u001e\u001a\u00028\u0001\"\b\b\u0000\u0010\u0000*\u00020(\"\u0004\b\u0001\u0010\u001c*\n\u0012\u0006\u0012\u0004\u0018\u00018\u0000052!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00010\u000f¢\u0006\u0004\b\u001e\u00108\"#\u0010;\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00018F¢\u0006\u0006\u001a\u0004\b9\u0010:*\u001c\u0010<\u001a\u0004\b\u0000\u0010\u0000\"\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0001*\u001c\u0010>\u001a\u0004\b\u0000\u0010\u0000\"\b\u0012\u0004\u0012\u00028\u00000=2\b\u0012\u0004\u0012\u00028\u00000=*\n\u0010@\"\u00020?2\u00020?\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006A"}, d2 = {"T", "Lcom/disney/wdpro/ma/support/core/result/Result;", "fallback", "successOr", "(Lcom/disney/wdpro/ma/support/core/result/Result;Ljava/lang/Object;)Ljava/lang/Object;", "Landroidx/lifecycle/r0;", "liveData", OppStringUtils.EMPTY_STRING, "updateOnSuccess", "(Lcom/disney/wdpro/ma/support/core/result/Result;Landroidx/lifecycle/r0;)V", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "getDataOrReportCrashAndNull", "(Lcom/disney/wdpro/ma/support/core/result/Result;Lcom/disney/wdpro/analytics/o;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "action", "onSuccess", "(Lcom/disney/wdpro/ma/support/core/result/Result;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/ma/support/core/result/Result;", OppStringUtils.EMPTY_STRING, "exception", "onFailure", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onError", "R", "transform", "map", "A", "B", "C", "resultB", "Lkotlin/Function2;", "a", "b", "combine", "(Lcom/disney/wdpro/ma/support/core/result/Result;Lcom/disney/wdpro/ma/support/core/result/Result;Lkotlin/jvm/functions/Function2;)Lcom/disney/wdpro/ma/support/core/result/Result;", OppStringUtils.EMPTY_STRING, OppStringUtils.EMPTY_STRING, OppStringUtils.EMPTY_STRING, "mapNotNullDataResults", "(Ljava/lang/Iterable;)Ljava/util/List;", "Lkotlin/Function0;", "block", "runCatching", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/support/core/result/Result;", OppStringUtils.EMPTY_STRING, OppStringUtils.EMPTY_STRING, "isSuccess2XX", "(I)Z", "Lcom/disney/wdpro/httpclient/f0;", "toResult", "(Lcom/disney/wdpro/httpclient/f0;)Lcom/disney/wdpro/ma/support/core/result/Result;", "(Lcom/disney/wdpro/httpclient/f0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "getData", "(Lcom/disney/wdpro/ma/support/core/result/Result;)Ljava/lang/Object;", "data", "MAResult", "Lcom/disney/wdpro/ma/support/core/result/Result$Success;", "MASuccess", "Lcom/disney/wdpro/ma/support/core/result/Result$Failure;", "MAFailure", "ma-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1617#2,9:169\n1869#2:178\n1870#2:180\n1626#2:181\n1#3:179\n*S KotlinDebug\n*F\n+ 1 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n123#1:169,9\n123#1:178\n123#1:180\n123#1:181\n123#1:179\n*E\n"})
public final class ResultKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final <A, B, C> Result<C> combine(@NotNull Result<? extends A> result, @NotNull Result<? extends B> result2, @NotNull Function2<? super A, ? super B, ? extends C> function2) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Intrinsics.checkNotNullParameter(result2, "resultB");
        Intrinsics.checkNotNullParameter(function2, "transform");
        if (result instanceof Result.Failure) {
            return new Result.Failure(((Result.Failure) result).getException());
        }
        if (!(result instanceof Result.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        if (result2 instanceof Result.Failure) {
            return new Result.Failure(((Result.Failure) result2).getException());
        }
        if (result2 instanceof Result.Success) {
            return new Result.Success(function2.invoke(((Result.Success) result).getData(), ((Result.Success) result2).getData()));
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    public static final <T> T getData(@NotNull Result<? extends T> result) {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Result.Success success = result instanceof Result.Success ? (Result.Success) result : null;
        if (success != null) {
            return (T) success.getData();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public static final <T> T getDataOrReportCrashAndNull(@NotNull Result<? extends T> result, @NotNull o oVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        if (result instanceof Result.Success) {
            return (T) ((Result.Success) result).getData();
        }
        if (!(result instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        oVar.recordHandledException(((Result.Failure) result).getException());
        return null;
    }

    public static final boolean isSuccess2XX(int i) {
        return 200 <= i && i < 300;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final <T, R> Result<R> map(@NotNull Result<? extends T> result, @NotNull Function1<? super T, ? extends R> function1) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Intrinsics.checkNotNullParameter(function1, "transform");
        if (result instanceof Result.Success) {
            return new Result.Success(function1.invoke(((Result.Success) result).getData()));
        }
        if (result instanceof Result.Failure) {
            return new Result.Failure(((Result.Failure) result).getException());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final <T> List<T> mapNotNullDataResults(@NotNull Iterable<? extends Result<? extends T>> iterable) throws NoWhenBranchMatchedException {
        Object data;
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Result<? extends T> result : iterable) {
            if (result instanceof Result.Success) {
                data = ((Result.Success) result).getData();
            } else {
                if (!(result instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                data = null;
            }
            if (data != null) {
                arrayList.add(data);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> Result<T> onError(@NotNull Result<? extends T> result, @NotNull Function1<? super Exception, Unit> function1) {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Intrinsics.checkNotNullParameter(function1, "action");
        if (result instanceof Result.Failure) {
            function1.invoke(((Result.Failure) result).getException());
        }
        return result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> Result<T> onFailure(@NotNull Result<? extends T> result, @NotNull Function1<? super Throwable, Unit> function1) {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Intrinsics.checkNotNullParameter(function1, "action");
        if (result instanceof Result.Failure) {
            function1.invoke(((Result.Failure) result).getException());
        }
        return result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> Result<T> onSuccess(@NotNull Result<? extends T> result, @NotNull Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Intrinsics.checkNotNullParameter(function1, "action");
        if (result instanceof Result.Success) {
            function1.invoke(((Result.Success) result).getData());
        }
        return result;
    }

    @NotNull
    public static final <T, R> Result<R> runCatching(T t, @NotNull Function0<? extends R> function0) {
        Intrinsics.checkNotNullParameter(function0, "block");
        try {
            return new Result.Success(function0.invoke());
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }

    public static final <T> T successOr(@NotNull Result<? extends T> result, T t) {
        T t2;
        Intrinsics.checkNotNullParameter(result, "<this>");
        Result.Success success = result instanceof Result.Success ? (Result.Success) result : null;
        return (success == null || (t2 = (T) success.getData()) == null) ? t : t2;
    }

    @NotNull
    public static final <T> Result<T> toResult(@NotNull f0<T> f0Var) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        Object objC = f0Var.c();
        if (objC != null) {
            return isSuccess2XX(f0Var.d()) ? new Result.Success(objC) : new Result.Failure(new NetworkStatusException(f0Var.d(), null, 2, null));
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public static final /* synthetic */ <T> void updateOnSuccess(Result<? extends T> result, r0<T> r0Var) {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Intrinsics.checkNotNullParameter(r0Var, "liveData");
        if (result instanceof Result.Success) {
            r0Var.setValue(((Result.Success) result).getData());
        }
    }

    public static final <T, R> R map(@NotNull f0<T> f0Var, @NotNull Function1<? super T, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        Intrinsics.checkNotNullParameter(function1, "transform");
        Object objC = f0Var.c();
        if (objC != null) {
            return (R) function1.invoke(objC);
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
