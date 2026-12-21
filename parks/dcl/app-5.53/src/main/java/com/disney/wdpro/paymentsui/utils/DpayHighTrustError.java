package com.disney.wdpro.paymentsui.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DpayHighTrustError.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DpayHighTrustError;", "", "throwable", "(Ljava/lang/Throwable;)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DpayHighTrustError extends Throwable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DpayHighTrustError(Throwable throwable) {
        super("FORBIDDEN_HIGH_TRUST", throwable);
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }
}
