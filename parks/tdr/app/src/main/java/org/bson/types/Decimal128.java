package org.bson.types;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class Decimal128 extends Number implements Comparable<Decimal128> {
    private static final BigInteger c = new BigInteger("10");
    private static final BigInteger d = new BigInteger("1");
    private static final BigInteger e = new BigInteger("0");
    private static final Set<String> f = new HashSet(Collections.singletonList("nan"));
    private static final Set<String> g = new HashSet(Collections.singletonList("-nan"));
    private static final Set<String> h = new HashSet(Arrays.asList("inf", "+inf", "infinity", "+infinity"));
    private static final Set<String> i = new HashSet(Arrays.asList("-inf", "-infinity"));
    public static final Decimal128 j = fromIEEE754BIDEncoding(8646911284551352320L, 0);
    public static final Decimal128 k = fromIEEE754BIDEncoding(-576460752303423488L, 0);
    public static final Decimal128 l = fromIEEE754BIDEncoding(-288230376151711744L, 0);
    public static final Decimal128 m = fromIEEE754BIDEncoding(8935141660703064064L, 0);
    public static final Decimal128 n = fromIEEE754BIDEncoding(3476778912330022912L, 0);
    public static final Decimal128 o = fromIEEE754BIDEncoding(-5746593124524752896L, 0);
    private final long a;
    private final long b;

    private Decimal128(long j2, long j3) {
        this.a = j2;
        this.b = j3;
    }

    private BigDecimal a() {
        int i2 = -i();
        if (r()) {
            return BigDecimal.valueOf(0L, i2);
        }
        return new BigDecimal(new BigInteger(o() ? -1 : 1, g()), i2);
    }

    public static Decimal128 fromIEEE754BIDEncoding(long j2, long j3) {
        return new Decimal128(j2, j3);
    }

    private byte[] g() {
        byte[] bArr = new byte[15];
        long j2 = 255;
        long j3 = 255;
        for (int i2 = 14; i2 >= 7; i2--) {
            bArr[i2] = (byte) ((this.b & j3) >>> ((14 - i2) << 3));
            j3 <<= 8;
        }
        for (int i3 = 6; i3 >= 1; i3--) {
            bArr[i3] = (byte) ((this.a & j2) >>> ((6 - i3) << 3));
            j2 <<= 8;
        }
        bArr[0] = (byte) ((this.a & 281474976710656L) >>> 48);
        return bArr;
    }

    private int i() {
        long j2;
        char c2;
        if (r()) {
            j2 = this.a & 2305807824841605120L;
            c2 = '/';
        } else {
            j2 = this.a & 9223231299366420480L;
            c2 = '1';
        }
        return ((int) (j2 >>> c2)) - 6176;
    }

    private boolean l(BigDecimal bigDecimal) {
        return o() && bigDecimal.signum() == 0;
    }

    private boolean p(BigDecimal bigDecimal) {
        return (n() || m() || bigDecimal.compareTo(BigDecimal.ZERO) != 0) ? false : true;
    }

    private String q() {
        StringBuilder sb2 = new StringBuilder();
        BigDecimal bigDecimalA = a();
        String string = bigDecimalA.unscaledValue().abs().toString();
        if (o()) {
            sb2.append('-');
        }
        int i2 = -bigDecimalA.scale();
        int length = (string.length() - 1) + i2;
        if (i2 > 0 || length < -6) {
            sb2.append(string.charAt(0));
            if (string.length() > 1) {
                sb2.append('.');
                sb2.append((CharSequence) string, 1, string.length());
            }
            sb2.append('E');
            if (length > 0) {
                sb2.append('+');
            }
            sb2.append(length);
        } else if (i2 == 0) {
            sb2.append(string);
        } else {
            int length2 = (-i2) - string.length();
            if (length2 >= 0) {
                sb2.append('0');
                sb2.append('.');
                for (int i3 = 0; i3 < length2; i3++) {
                    sb2.append('0');
                }
                sb2.append((CharSequence) string, 0, string.length());
            } else {
                int i4 = -length2;
                sb2.append((CharSequence) string, 0, i4);
                sb2.append('.');
                sb2.append((CharSequence) string, i4, i4 - i2);
            }
        }
        return sb2.toString();
    }

    private boolean r() {
        return (this.a & 6917529027641081856L) == 6917529027641081856L;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(Decimal128 decimal128) {
        if (n()) {
            return !decimal128.n() ? 1 : 0;
        }
        if (m()) {
            if (o()) {
                return (decimal128.m() && decimal128.o()) ? 0 : -1;
            }
            if (decimal128.n()) {
                return -1;
            }
            return (!decimal128.m() || decimal128.o()) ? 1 : 0;
        }
        BigDecimal bigDecimalA = a();
        BigDecimal bigDecimalA2 = decimal128.a();
        if (p(bigDecimalA) && decimal128.p(bigDecimalA2)) {
            if (l(bigDecimalA)) {
                return decimal128.l(bigDecimalA2) ? 0 : -1;
            }
            if (decimal128.l(bigDecimalA2)) {
                return 1;
            }
        }
        if (decimal128.n()) {
            return -1;
        }
        if (decimal128.m()) {
            return decimal128.o() ? 1 : -1;
        }
        return bigDecimalA.compareTo(bigDecimalA2);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        if (n()) {
            return Double.NaN;
        }
        if (m()) {
            return o() ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
        }
        BigDecimal bigDecimalA = a();
        if (l(bigDecimalA)) {
            return -0.0d;
        }
        return bigDecimalA.doubleValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Decimal128.class != obj.getClass()) {
            return false;
        }
        Decimal128 decimal128 = (Decimal128) obj;
        return this.a == decimal128.a && this.b == decimal128.b;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) doubleValue();
    }

    public int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.a;
        return i2 + ((int) ((j3 >>> 32) ^ j3));
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) doubleValue();
    }

    public long j() {
        return this.a;
    }

    public long k() {
        return this.b;
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) doubleValue();
    }

    public boolean m() {
        return (this.a & 8646911284551352320L) == 8646911284551352320L;
    }

    public boolean n() {
        return (this.a & 8935141660703064064L) == 8935141660703064064L;
    }

    public boolean o() {
        return (this.a & Long.MIN_VALUE) == Long.MIN_VALUE;
    }

    public String toString() {
        if (n()) {
            return "NaN";
        }
        if (m()) {
            return o() ? "-Infinity" : "Infinity";
        }
        return q();
    }
}
