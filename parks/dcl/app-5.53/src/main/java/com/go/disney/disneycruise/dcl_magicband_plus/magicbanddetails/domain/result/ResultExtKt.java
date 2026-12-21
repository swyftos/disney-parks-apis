package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.result;

import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResultExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0004¨\u0006\u0005"}, d2 = {"toMAResult", "Lcom/disney/wdpro/ma/support/core/result/Result;", "T", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "dcl-magicband-plus_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ResultExtKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final <T> Result<T> toMAResult(HawkeyeResult<? extends T> hawkeyeResult) throws NoWhenBranchMatchedException {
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
