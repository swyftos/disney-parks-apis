package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C0819m;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class E4 {
    final String a;
    final int b;
    Boolean c;
    Boolean d;
    Long e;
    Long f;

    E4(String str, int i) {
        this.a = str;
        this.b = i;
    }

    private static Boolean d(String str, int i, boolean z, String str2, List list, String str3, C1410s1 c1410s1) {
        if (i == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z && i != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i - 1) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, true != z ? 66 : 0).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (c1410s1 != null) {
                        c1410s1.w().b("Invalid regular expression in REGEXP audience filter. expression", str3);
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
            case 6:
                if (list == null) {
                    return null;
                }
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    @VisibleForTesting
    static Boolean e(BigDecimal bigDecimal, com.google.android.gms.internal.measurement.R0 r0, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        C0819m.l(r0);
        if (r0.C()) {
            if (r0.H() != 1) {
                if (r0.H() == 5) {
                    if (!r0.G() || !r0.F()) {
                        return null;
                    }
                } else if (!r0.D()) {
                    return null;
                }
                int iH = r0.H();
                if (r0.H() == 5) {
                    if (o4.N(r0.A()) && o4.N(r0.z())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(r0.A());
                            bigDecimal4 = new BigDecimal(r0.z());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!o4.N(r0.y())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(r0.y());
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
                int i = iH - 1;
                if (i == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i != 3) {
                    if (i == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    @VisibleForTesting
    static Boolean f(String str, com.google.android.gms.internal.measurement.Y0 y0, C1410s1 c1410s1) {
        List list;
        C0819m.l(y0);
        if (str == null || !y0.E() || y0.F() == 1) {
            return null;
        }
        if (y0.F() == 7) {
            if (y0.w() == 0) {
                return null;
            }
        } else if (!y0.D()) {
            return null;
        }
        int iF = y0.F();
        boolean zB = y0.B();
        String strZ = (zB || iF == 2 || iF == 7) ? y0.z() : y0.z().toUpperCase(Locale.ENGLISH);
        if (y0.w() == 0) {
            list = null;
        } else {
            List listA = y0.A();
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
        return d(str, iF, zB, strZ, list, iF == 2 ? strZ : null, c1410s1);
    }

    static Boolean g(double d, com.google.android.gms.internal.measurement.R0 r0) {
        try {
            return e(new BigDecimal(d), r0, Math.ulp(d));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean h(long j, com.google.android.gms.internal.measurement.R0 r0) {
        try {
            return e(new BigDecimal(j), r0, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean i(String str, com.google.android.gms.internal.measurement.R0 r0) {
        if (!o4.N(str)) {
            return null;
        }
        try {
            return e(new BigDecimal(str), r0, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @VisibleForTesting
    static Boolean j(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    abstract int a();

    abstract boolean b();

    abstract boolean c();
}
