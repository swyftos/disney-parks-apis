package org.bson.types;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class Decimal128 extends Number implements Comparable<Decimal128> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigInteger f49781c = new BigInteger("10");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BigInteger f49782d = new BigInteger("1");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BigInteger f49783e = new BigInteger("0");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set<String> f49784f = new HashSet(Collections.singletonList("nan"));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<String> f49785g = new HashSet(Collections.singletonList("-nan"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Set<String> f49786h = new HashSet(Arrays.asList("inf", "+inf", "infinity", "+infinity"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Set<String> f49787i = new HashSet(Arrays.asList("-inf", "-infinity"));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Decimal128 f49788j = fromIEEE754BIDEncoding(8646911284551352320L, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Decimal128 f49789k = fromIEEE754BIDEncoding(-576460752303423488L, 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Decimal128 f49790l = fromIEEE754BIDEncoding(-288230376151711744L, 0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Decimal128 f49791m = fromIEEE754BIDEncoding(8935141660703064064L, 0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Decimal128 f49792n = fromIEEE754BIDEncoding(3476778912330022912L, 0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Decimal128 f49793o = fromIEEE754BIDEncoding(-5746593124524752896L, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f49794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f49795b;

    private Decimal128(long j10, long j11) {
        this.f49794a = j10;
        this.f49795b = j11;
    }

    private BigDecimal a() {
        int i10 = -i();
        if (r()) {
            return BigDecimal.valueOf(0L, i10);
        }
        return new BigDecimal(new BigInteger(o() ? -1 : 1, g()), i10);
    }

    public static Decimal128 fromIEEE754BIDEncoding(long j10, long j11) {
        return new Decimal128(j10, j11);
    }

    private byte[] g() {
        byte[] bArr = new byte[15];
        long j10 = 255;
        long j11 = 255;
        for (int i10 = 14; i10 >= 7; i10--) {
            bArr[i10] = (byte) ((this.f49795b & j11) >>> ((14 - i10) << 3));
            j11 <<= 8;
        }
        for (int i11 = 6; i11 >= 1; i11--) {
            bArr[i11] = (byte) ((this.f49794a & j10) >>> ((6 - i11) << 3));
            j10 <<= 8;
        }
        bArr[0] = (byte) ((this.f49794a & 281474976710656L) >>> 48);
        return bArr;
    }

    private int i() {
        long j10;
        char c10;
        if (r()) {
            j10 = this.f49794a & 2305807824841605120L;
            c10 = '/';
        } else {
            j10 = this.f49794a & 9223231299366420480L;
            c10 = '1';
        }
        return ((int) (j10 >>> c10)) - 6176;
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
        int i10 = -bigDecimalA.scale();
        int length = (string.length() - 1) + i10;
        if (i10 > 0 || length < -6) {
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
        } else if (i10 == 0) {
            sb2.append(string);
        } else {
            int length2 = (-i10) - string.length();
            if (length2 >= 0) {
                sb2.append('0');
                sb2.append('.');
                for (int i11 = 0; i11 < length2; i11++) {
                    sb2.append('0');
                }
                sb2.append((CharSequence) string, 0, string.length());
            } else {
                int i12 = -length2;
                sb2.append((CharSequence) string, 0, i12);
                sb2.append('.');
                sb2.append((CharSequence) string, i12, i12 - i10);
            }
        }
        return sb2.toString();
    }

    private boolean r() {
        return (this.f49794a & 6917529027641081856L) == 6917529027641081856L;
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
        return this.f49794a == decimal128.f49794a && this.f49795b == decimal128.f49795b;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) doubleValue();
    }

    public int hashCode() {
        long j10 = this.f49795b;
        int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
        long j11 = this.f49794a;
        return i10 + ((int) ((j11 >>> 32) ^ j11));
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) doubleValue();
    }

    public long j() {
        return this.f49794a;
    }

    public long k() {
        return this.f49795b;
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) doubleValue();
    }

    public boolean m() {
        return (this.f49794a & 8646911284551352320L) == 8646911284551352320L;
    }

    public boolean n() {
        return (this.f49794a & 8935141660703064064L) == 8935141660703064064L;
    }

    public boolean o() {
        return (this.f49794a & Long.MIN_VALUE) == Long.MIN_VALUE;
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
