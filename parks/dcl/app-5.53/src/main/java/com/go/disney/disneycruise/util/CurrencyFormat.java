package com.go.disney.disneycruise.util;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class CurrencyFormat {
    public static final DecimalFormat US_FORMAT = new DecimalFormat("$#,##0.00;-$#,##0.00", new DecimalFormatSymbols(Locale.US));

    private CurrencyFormat() {
    }

    public static String format(BigDecimal bigDecimal) {
        return US_FORMAT.format(bigDecimal.doubleValue());
    }
}
