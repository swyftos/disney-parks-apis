package Ua;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.KotlinNothingValueException;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: UStrings.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010\u001b\u001a\u0004\u0018\u00010\n*\u00020\u0000H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001d\u001a\u0004\u0018\u00010\n*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"", "Lza/x;", "a", "(Ljava/lang/String;)B", "Lza/E;", "j", "(Ljava/lang/String;)S", "Lza/z;", "d", "(Ljava/lang/String;)I", "Lza/B;", "g", "(Ljava/lang/String;)J", "b", "(Ljava/lang/String;)Lza/x;", "", "radix", "c", "(Ljava/lang/String;I)Lza/x;", "k", "(Ljava/lang/String;)Lza/E;", "l", "(Ljava/lang/String;I)Lza/E;", "e", "(Ljava/lang/String;)Lza/z;", "f", "(Ljava/lang/String;I)Lza/z;", "h", "(Ljava/lang/String;)Lza/B;", "i", "(Ljava/lang/String;I)Lza/B;", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class J {
    public static final byte a(String str) {
        C1346t.f(str, "<this>");
        p079za.x xVarB = b(str);
        if (xVarB != null) {
            return xVarB.getData();
        }
        C.o(str);
        throw new KotlinNothingValueException();
    }

    public static final p079za.x b(String str) {
        C1346t.f(str, "<this>");
        return c(str, 10);
    }

    public static final p079za.x c(String str, int i) {
        C1346t.f(str, "<this>");
        p079za.z zVarF = f(str, i);
        if (zVarF == null) {
            return null;
        }
        int data = zVarF.getData();
        if (Integer.compareUnsigned(data, p079za.z.b(255)) > 0) {
            return null;
        }
        return p079za.x.a(p079za.x.b((byte) data));
    }

    public static final int d(String str) {
        C1346t.f(str, "<this>");
        p079za.z zVarE = e(str);
        if (zVarE != null) {
            return zVarE.getData();
        }
        C.o(str);
        throw new KotlinNothingValueException();
    }

    public static final p079za.z e(String str) {
        C1346t.f(str, "<this>");
        return f(str, 10);
    }

    public static final p079za.z f(String str, int i) {
        int i2;
        C1346t.f(str, "<this>");
        C0460b.a(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        if (C1346t.h(cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i2 = 0;
        }
        int iB = p079za.z.b(i);
        int iDivideUnsigned = 119304647;
        while (i2 < length) {
            int iB2 = C0460b.b(str.charAt(i2), i);
            if (iB2 < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i3, iDivideUnsigned) > 0) {
                if (iDivideUnsigned == 119304647) {
                    iDivideUnsigned = Integer.divideUnsigned(-1, iB);
                    if (Integer.compareUnsigned(i3, iDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            int iB3 = p079za.z.b(i3 * iB);
            int iB4 = p079za.z.b(p079za.z.b(iB2) + iB3);
            if (Integer.compareUnsigned(iB4, iB3) < 0) {
                return null;
            }
            i2++;
            i3 = iB4;
        }
        return p079za.z.a(i3);
    }

    public static final long g(String str) {
        C1346t.f(str, "<this>");
        p079za.B bH = h(str);
        if (bH != null) {
            return bH.getData();
        }
        C.o(str);
        throw new KotlinNothingValueException();
    }

    public static final p079za.B h(String str) {
        C1346t.f(str, "<this>");
        return i(str, 10);
    }

    public static final p079za.B i(String str, int i) {
        C1346t.f(str, "<this>");
        C0460b.a(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (C1346t.h(cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long jB = p079za.B.b(i);
        long j = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i2 < length) {
            int iB = C0460b.b(str.charAt(i2), i);
            if (iB < 0) {
                return null;
            }
            if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                if (jDivideUnsigned == 512409557603043100L) {
                    jDivideUnsigned = Long.divideUnsigned(-1L, jB);
                    if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            long jB2 = p079za.B.b(j * jB);
            long jB3 = p079za.B.b(p079za.B.b(((long) p079za.z.b(iB)) & 4294967295L) + jB2);
            if (Long.compareUnsigned(jB3, jB2) < 0) {
                return null;
            }
            i2++;
            j = jB3;
        }
        return p079za.B.a(j);
    }

    public static final short j(String str) {
        C1346t.f(str, "<this>");
        p079za.E eK = k(str);
        if (eK != null) {
            return eK.getData();
        }
        C.o(str);
        throw new KotlinNothingValueException();
    }

    public static final p079za.E k(String str) {
        C1346t.f(str, "<this>");
        return l(str, 10);
    }

    public static final p079za.E l(String str, int i) {
        C1346t.f(str, "<this>");
        p079za.z zVarF = f(str, i);
        if (zVarF == null) {
            return null;
        }
        int data = zVarF.getData();
        if (Integer.compareUnsigned(data, p079za.z.b(65535)) > 0) {
            return null;
        }
        return p079za.E.a(p079za.E.b((short) data));
    }
}
