package com.disney.wdpro.opp.dine.common;

import kotlin.Metadata;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0006\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toPriceInt", OppStringUtils.EMPTY_STRING, OppStringUtils.EMPTY_STRING, "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OppPriceUtilsKt {
    public static final int toPriceInt(double d) {
        return MathKt.roundToInt(d * ((double) 100));
    }
}
