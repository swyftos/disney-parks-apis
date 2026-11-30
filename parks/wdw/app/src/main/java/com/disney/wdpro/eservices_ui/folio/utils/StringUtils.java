package com.disney.wdpro.eservices_ui.folio.utils;

import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/utils/StringUtils;", "", "<init>", "()V", "CURRENCY_SYMBOL", "", "ADD_ZEROS", "", "REMOVE_ZEROS", "NEGATIVE", "currencyFormat", "value", "", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StringUtils {
    private static final int ADD_ZEROS = 100;

    @NotNull
    private static final String CURRENCY_SYMBOL = "$";

    @NotNull
    public static final StringUtils INSTANCE = new StringUtils();
    private static final int NEGATIVE = -1;
    private static final int REMOVE_ZEROS = 100;

    private StringUtils() {
    }

    @JvmStatic
    @NotNull
    public static final String currencyFormat(double value) {
        if (value < 0.0d) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            double d = 100;
            String str = String.format(Locale.US, "-$%,.2f", Arrays.copyOf(new Object[]{Double.valueOf(Math.floor((value * d) * ((double) (-1))) / d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        double d2 = 100;
        String str2 = String.format(Locale.US, "$%,.2f", Arrays.copyOf(new Object[]{Double.valueOf(Math.floor(value * d2) / d2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }
}
