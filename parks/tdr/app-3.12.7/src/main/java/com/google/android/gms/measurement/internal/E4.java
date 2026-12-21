package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class E4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f29554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f29555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Boolean f29556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Boolean f29557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Long f29558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Long f29559f;

    E4(String str, int i10) {
        this.f29554a = str;
        this.f29555b = i10;
    }

    private static Boolean d(String str, int i10, boolean z10, String str2, List list, String str3, C3199s1 c3199s1) {
        if (i10 == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z10 && i10 != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i10 - 1) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, true != z10 ? 66 : 0).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (c3199s1 != null) {
                        c3199s1.w().b("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(str2));
            case 3:
                return Boolean.valueOf(str.endsWith(str2));
            case 4:
                return Boolean.valueOf(str.contains(str2));
            case 5:
                return Boolean.valueOf(str.equals(str2));
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                if (list == null) {
                    return null;
                }
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    @VisibleForTesting
    static Boolean e(BigDecimal bigDecimal, com.google.android.gms.internal.measurement.R0 r10, double d10) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        C2608m.l(r10);
        if (r10.C()) {
            if (r10.H() != 1) {
                if (r10.H() == 5) {
                    if (!r10.G() || !r10.F()) {
                        return null;
                    }
                } else if (!r10.D()) {
                    return null;
                }
                int iH = r10.H();
                if (r10.H() == 5) {
                    if (o4.N(r10.A()) && o4.N(r10.z())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(r10.A());
                            bigDecimal4 = new BigDecimal(r10.z());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!o4.N(r10.y())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(r10.y());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (iH == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i10 = iH - 1;
                if (i10 == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i10 == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i10 != 3) {
                    if (i10 == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d10 != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d10).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d10).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    @VisibleForTesting
    static Boolean f(String str, com.google.android.gms.internal.measurement.Y0 y10, C3199s1 c3199s1) {
        List list;
        C2608m.l(y10);
        if (str == null || !y10.E() || y10.F() == 1) {
            return null;
        }
        if (y10.F() == 7) {
            if (y10.w() == 0) {
                return null;
            }
        } else if (!y10.D()) {
            return null;
        }
        int iF = y10.F();
        boolean zB = y10.B();
        String strZ = (zB || iF == 2 || iF == 7) ? y10.z() : y10.z().toUpperCase(Locale.ENGLISH);
        if (y10.w() == 0) {
            list = null;
        } else {
            List listA = y10.A();
            if (!zB) {
                ArrayList arrayList = new ArrayList(listA.size());
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listA = Collections.unmodifiableList(arrayList);
            }
            list = listA;
        }
        return d(str, iF, zB, strZ, list, iF == 2 ? strZ : null, c3199s1);
    }

    static Boolean g(double d10, com.google.android.gms.internal.measurement.R0 r10) {
        try {
            return e(new BigDecimal(d10), r10, Math.ulp(d10));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean h(long j10, com.google.android.gms.internal.measurement.R0 r10) {
        try {
            return e(new BigDecimal(j10), r10, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean i(String str, com.google.android.gms.internal.measurement.R0 r10) {
        if (!o4.N(str)) {
            return null;
        }
        try {
            return e(new BigDecimal(str), r10, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @VisibleForTesting
    static Boolean j(Boolean bool, boolean z10) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z10);
    }

    abstract int a();

    abstract boolean b();

    abstract boolean c();
}
