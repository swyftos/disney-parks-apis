package com.disney.wdpro.fnb.commons.util;

import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {StringUtils.EMPTY, StringUtils.EMPTY, "decimals", "b", "(DI)D", StringUtils.EMPTY, "a", "(Ljava/lang/Double;)Ljava/lang/String;", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDoubleExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoubleExt.kt\ncom/disney/wdpro/fnb/commons/util/DoubleExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,24:1\n1#2:25\n*E\n"})
public final class o {
    @NotNull
    public static final String a(@Nullable Double d) {
        String str = new DecimalFormat("#,###0.00;-#,##0.00").format(d);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final double b(double d, int i) {
        double d2 = 1.0d;
        for (int i2 = 0; i2 < i; i2++) {
            d2 *= (double) 10;
        }
        return Math.rint(d * d2) / d2;
    }
}
