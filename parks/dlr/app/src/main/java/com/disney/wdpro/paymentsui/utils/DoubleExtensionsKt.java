package com.disney.wdpro.paymentsui.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0006*\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0006*\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"round", "", "decimals", "", "toDoubleAndShift", "isNotPositive", "", "(Ljava/lang/Double;)Z", "isMoreThanZero", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDoubleExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoubleExtensions.kt\ncom/disney/wdpro/paymentsui/utils/DoubleExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final class DoubleExtensionsKt {
    public static final boolean isMoreThanZero(@Nullable Double d) {
        return d == null || Double.compare(d.doubleValue(), 0.0d) > 0;
    }

    public static final boolean isNotPositive(@Nullable Double d) {
        return d == null || Double.compare(d.doubleValue(), 0.0d) <= 0;
    }

    public static final double round(double d, int i) {
        double d2 = 1.0d;
        for (int i2 = 0; i2 < i; i2++) {
            d2 *= (double) 10;
        }
        return Math.rint(d * d2) / d2;
    }

    public static final double toDoubleAndShift(int i) {
        return round(((double) i) / ((double) 100), 2);
    }
}
