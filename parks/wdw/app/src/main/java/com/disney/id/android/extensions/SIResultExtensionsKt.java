package com.disney.id.android.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.model.SIResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a>\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00030\u00012\u0014\b\u0004\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00020\u0005H\u0080\bø\u0001\u0000\u001aT\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00030\u00012(\u0010\u0004\u001a$\b\u0001\u0012\u0004\u0012\u0002H\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0080@¢\u0006\u0002\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"map", "Lcom/disney/id/android/model/SIResult;", "R", "T", "mapper", "Lkotlin/Function1;", "flatMap", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", C4Constants.LogDomain.DEFAULT, "(Lcom/disney/id/android/model/SIResult;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SIResultExtensionsKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public static final <T, R> Object flatMap(@NotNull SIResult<? extends T> sIResult, @NotNull Function2<? super T, ? super Continuation<? super SIResult<? extends R>>, ? extends Object> function2, @NotNull Continuation<? super SIResult<? extends R>> continuation) throws NoWhenBranchMatchedException {
        if (sIResult instanceof SIResult.Success) {
            return function2.invoke(((SIResult.Success) sIResult).getValue(), continuation);
        }
        if (sIResult instanceof SIResult.Failure) {
            return sIResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T, R> SIResult<R> map(@NotNull SIResult<? extends T> sIResult, @NotNull Function1<? super T, ? extends R> function1) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(sIResult, "<this>");
        Intrinsics.checkNotNullParameter(function1, "mapper");
        if (sIResult instanceof SIResult.Success) {
            return new SIResult.Success(function1.invoke(((SIResult.Success) sIResult).getValue()));
        }
        if (sIResult instanceof SIResult.Failure) {
            return sIResult;
        }
        throw new NoWhenBranchMatchedException();
    }
}
