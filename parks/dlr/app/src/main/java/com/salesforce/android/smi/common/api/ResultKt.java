package com.salesforce.android.smi.common.api;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aC\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\"#\u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"T", "R", "Lcom/salesforce/android/smi/common/api/Result;", "Lkotlin/Function1;", "block", "map", "(Lcom/salesforce/android/smi/common/api/Result;Lkotlin/jvm/functions/Function1;)Lcom/salesforce/android/smi/common/api/Result;", "getData", "(Lcom/salesforce/android/smi/common/api/Result;)Ljava/lang/Object;", "data", "common_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ResultKt {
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
    @NotNull
    public static final <T, R> Result<R> map(@NotNull Result<? extends T> result, @NotNull Function1<? super T, ? extends Result<? extends R>> function1) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        Result.Loading loading = Result.Loading.INSTANCE;
        if (Intrinsics.areEqual(result, loading)) {
            return loading;
        }
        Result.Empty empty = Result.Empty.INSTANCE;
        if (Intrinsics.areEqual(result, empty)) {
            return empty;
        }
        if (result instanceof Result.Error) {
            return new Result.Error(((Result.Error) result).getException());
        }
        if (result instanceof Result.Success) {
            return (Result) function1.invoke(((Result.Success) result).getData());
        }
        throw new NoWhenBranchMatchedException();
    }
}
