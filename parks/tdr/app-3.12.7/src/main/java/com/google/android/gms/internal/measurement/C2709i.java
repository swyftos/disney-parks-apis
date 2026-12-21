package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2709i implements InterfaceC2769q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Double f27467a;

    public C2709i(Double d10) {
        if (d10 == null) {
            this.f27467a = Double.valueOf(Double.NaN);
        } else {
            this.f27467a = d10;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final String a() {
        if (Double.isNaN(this.f27467a.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(this.f27467a.doubleValue())) {
            return this.f27467a.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalStripTrailingZeros = BigDecimal.valueOf(this.f27467a.doubleValue()).stripTrailingZeros();
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimalStripTrailingZeros.scale() > 0 ? bigDecimalStripTrailingZeros.precision() : bigDecimalStripTrailingZeros.scale()) - 1);
        String str = decimalFormat.format(bigDecimalStripTrailingZeros);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i10 = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i10 >= 0 || i10 <= -7) && (i10 < 0 || i10 >= 21)) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimalStripTrailingZeros.toPlainString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Double b() {
        return this.f27467a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q d() {
        return new C2709i(this.f27467a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2709i) {
            return this.f27467a.equals(((C2709i) obj).f27467a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Boolean h() {
        boolean z10 = false;
        if (!Double.isNaN(this.f27467a.doubleValue()) && this.f27467a.doubleValue() != 0.0d) {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }

    public final int hashCode() {
        return this.f27467a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q j(String str, C1 c10, List list) {
        if ("toString".equals(str)) {
            return new C2796u(a());
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", a(), str));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Iterator n() {
        return null;
    }

    public final String toString() {
        return a();
    }
}
