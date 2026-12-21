package p190o6;

import java.math.BigDecimal;

/* JADX INFO: compiled from: LazilyParsedNumber.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class f extends Number {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f49487a;

    public f(String str) {
        this.f49487a = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f49487a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        String str = this.f49487a;
        String str2 = ((f) obj).f49487a;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f49487a);
    }

    public int hashCode() {
        return this.f49487a.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f49487a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f49487a);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f49487a).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f49487a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f49487a).longValue();
        }
    }

    public String toString() {
        return this.f49487a;
    }
}
