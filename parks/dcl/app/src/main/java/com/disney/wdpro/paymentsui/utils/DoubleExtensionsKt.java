package com.disney.wdpro.paymentsui.utils;

import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: DoubleExtensions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "", "decimals", "round", "(DI)D", "", "isNotPositive", "(Ljava/lang/Double;)Z", "dpay-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class DoubleExtensionsKt {
    public static final double round(double d, int i) {
        double d2 = 1.0d;
        for (int i2 = 0; i2 < i; i2++) {
            d2 *= (double) 10;
        }
        return Math.rint(d * d2) / d2;
    }

    public static final boolean isNotPositive(Double d) {
        return d == null || Double.compare(d.doubleValue(), FolioConstants.AMOUNT_ZERO) <= 0;
    }
}
