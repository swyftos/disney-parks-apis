package com.disney.wdpro.ma.support.core.result;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Deprecated(message = "Use inlined runCatchingWith instead")
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J;\u0010\t\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0007j\b\u0012\u0004\u0012\u00028\u0000`\b\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/core/result/MAResultExtensions;", OppStringUtils.EMPTY_STRING, "R", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lkotlin/Function0;", "block", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "runCatchingWith", "(Lcom/disney/wdpro/analytics/o;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/support/core/result/Result;", "ma-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAResultExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static <R> Result<R> runCatchingWith(@NotNull MAResultExtensions mAResultExtensions, @NotNull o oVar, @NotNull Function0<? extends R> function0) {
            Intrinsics.checkNotNullParameter(oVar, "crashHelper");
            Intrinsics.checkNotNullParameter(function0, "block");
            return MAResultExtensions.super.runCatchingWith(oVar, function0);
        }
    }

    @NotNull
    default <R> Result<R> runCatchingWith(@NotNull o crashHelper, @NotNull Function0<? extends R> block) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return new Result.Success(block.invoke());
        } catch (Exception e) {
            crashHelper.recordHandledException(e);
            return new Result.Failure(e);
        }
    }
}
