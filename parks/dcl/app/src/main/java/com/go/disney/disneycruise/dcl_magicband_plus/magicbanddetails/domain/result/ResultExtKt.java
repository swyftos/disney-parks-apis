package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.result;

import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResultExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0004¨\u0006\u0005"}, d2 = {"toMAResult", "Lcom/disney/wdpro/ma/support/core/result/Result;", "T", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "dcl-magicband-plus_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ResultExtKt {
    public static final <T> Result<T> toMAResult(HawkeyeResult<? extends T> hawkeyeResult) {
        Intrinsics.checkNotNullParameter(hawkeyeResult, "<this>");
        if (hawkeyeResult instanceof HawkeyeResult.Success) {
            return new Result.Success(((HawkeyeResult.Success) hawkeyeResult).getData());
        }
        if (hawkeyeResult instanceof HawkeyeResult.Failure) {
            return new Result.Failure(((HawkeyeResult.Failure) hawkeyeResult).getException());
        }
        throw new NoWhenBranchMatchedException();
    }
}
