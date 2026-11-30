package com.disney.wdpro.paymentsui.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DpayHighTrustError;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DpayHighTrustError extends Throwable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DpayHighTrustError(@NotNull Throwable th) {
        super(DpayHighTrustErrorKt.FORBIDDEN_HIGH_TRUST, th);
        Intrinsics.checkNotNullParameter(th, "throwable");
    }
}
