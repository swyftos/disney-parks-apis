package com.disney.wdpro.hawkeye.headless.result;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeResult.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\"#\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00018F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"T", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "getData", "(Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;)Ljava/lang/Object;", "data", "hawkeye-headless-result_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeResultKt {
    public static final <T> T getData(HawkeyeResult<? extends T> hawkeyeResult) {
        Intrinsics.checkNotNullParameter(hawkeyeResult, "<this>");
        HawkeyeResult.Success success = hawkeyeResult instanceof HawkeyeResult.Success ? (HawkeyeResult.Success) hawkeyeResult : null;
        if (success != null) {
            return (T) success.getData();
        }
        return null;
    }
}
