package bl0;

import android.util.Pair;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Locale;

/* JADX INFO: loaded from: classes29.dex */
public class c {
    public static int a = 8927;
    public static int b = 6071;
    static String c;
    static String d;
    static String e;

    /* JADX INFO: Incorrect field signature: Lshort; */
    static String f;
    static String g;
    static Gih h;
    static String i;
    static String j;
    static String k;
    static String l;
    static String m;

    static {
        f(false);
    }

    private static a.b<String, Integer, Long> a(float[] fArr) {
        Pair<Float, Float> pairE = e(fArr);
        float fFloatValue = ((Float) pairE.first).floatValue();
        float fFloatValue2 = ((Float) pairE.second).floatValue();
        String strA = e.a(a.c(fArr, fFloatValue, fFloatValue2, 60, 65));
        int length = strA.length();
        long jA = b.a(strA);
        float fG = g(fFloatValue);
        float fG2 = g(fFloatValue2);
        return new a.b<>(String.format(Locale.US, h, Float.valueOf(fG), Float.valueOf(fG2), Long.valueOf(jA), strA), Integer.valueOf(length), Long.valueOf(((long) Math.round((fG * 100.0f) + (fG2 * 100.0f))) + jA));
    }

    private static a.b<String, Integer, Long> b(float[] fArr, float f2) {
        d.b(fArr);
        a.e(fArr, f2);
        float f3 = fArr[0];
        float[] fArr2 = new float[fArr.length - 1];
        System.arraycopy(fArr, 1, fArr2, 0, fArr.length - 1);
        Pair<Float, Float> pairE = e(fArr2);
        float fFloatValue = ((Float) pairE.first).floatValue();
        float fFloatValue2 = ((Float) pairE.second).floatValue();
        String strA = e.a(a.c(fArr2, fFloatValue, fFloatValue2, 60, 65));
        int length = strA.length();
        long jA = b.a(strA);
        float fG = g(fFloatValue);
        float fG2 = g(fFloatValue2);
        float fG3 = g(f3);
        return new a.b<>(String.format(Locale.US, m, Float.valueOf(fG), Float.valueOf(fG2), Float.valueOf(fG3), Long.valueOf(jA), strA), Integer.valueOf(length), Long.valueOf(((long) Math.round((fG * 100.0f) + (fG2 * 100.0f) + (fG3 * 100.0f))) + jA));
    }

    public static Pair<String, Long> c(float[] fArr) {
        return d(fArr, 0.6f);
    }

    public static Pair<String, Long> d(float[] fArr, float f2) {
        String str;
        long jLongValue;
        String str2 = Utils.Str.EMPTY_STRING;
        String str3 = g;
        long j2 = 0;
        try {
            float[] fArr2 = new float[fArr.length];
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            a.b<String, Integer, Long> bVarA = a(fArr);
            int iIntValue = ((Integer) bVarA.b).intValue();
            a.b<String, Integer, Long> bVarB = b(fArr2, f2);
            if (iIntValue - ((Integer) bVarB.b).intValue() < 20) {
                str = (String) bVarA.a;
                try {
                    jLongValue = ((Long) bVarA.c).longValue();
                } catch (Exception e2) {
                    e = e2;
                    str2 = str;
                    String message = e.getMessage();
                    a.a.d(c, e + message, new Throwable[0]);
                    str3 = str3 + i + message;
                    str = str2;
                    jLongValue = 0;
                }
            } else {
                String str4 = (String) bVarB.a;
                try {
                    jLongValue = ((Long) bVarB.c).longValue();
                    str = str4;
                } catch (Exception e3) {
                    str2 = str4;
                    e = e3;
                    String message2 = e.getMessage();
                    a.a.d(c, e + message2, new Throwable[0]);
                    str3 = str3 + i + message2;
                    str = str2;
                    jLongValue = 0;
                }
            }
        } catch (Exception e4) {
            e = e4;
        }
        if (str.isEmpty()) {
            a.a.d(c, str3, new Throwable[0]);
            str = f + str3;
        } else {
            j2 = jLongValue;
        }
        return new Pair<>(str, Long.valueOf(j2));
    }

    private static Pair<Float, Float> e(float[] fArr) {
        int i2;
        int i3 = 0;
        float f2 = fArr[0];
        int length = fArr.length;
        float f3 = f2;
        while (i3 < length) {
            float f4 = fArr[i3];
            if (f4 < f2) {
                if ((b ^ 6071) != 0) {
                    while (true) {
                        int i4 = b;
                        int i5 = i4 + 39;
                        if (i5 == 88) {
                            b = (i4 ^ 1136) + i4;
                            if (a <= 8926) {
                                while (true) {
                                    i2 = a;
                                    int i6 = i2 + 52;
                                    if (i6 != 86) {
                                        if (i6 == 97) {
                                            a = ((i2 ^ 1786) + i2) % 90;
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                                while (true) {
                                    a = (a % 41) + i2;
                                }
                            }
                        } else if (i5 == 133) {
                            b = ((i4 * n36.LENSSTUDIO_ONBOARDING_PAGE_VIEW_FIELD_NUMBER) + i4) >> 82;
                            break;
                        }
                    }
                }
                f2 = f4;
            } else if (f4 > f3) {
                if ((a ^ 8927) != 0) {
                    while (a + 65 != 92) {
                    }
                    while (true) {
                        a = (a ^ 1335) * 6231;
                    }
                } else {
                    f3 = f4;
                }
            }
            i3++;
            if ((a ^ 8927) != 0) {
                while (true) {
                    int i7 = a;
                    int i8 = i7 + 78;
                    if (i8 == 54) {
                        a = (i7 ^ 1542) + i7;
                    } else if (i8 != 232) {
                        if (i8 == 286) {
                            a = ((i7 >> 51) % n36.DEVICE_TOKEN_EVENT_FIELD_NUMBER) * 47;
                        } else if (i8 != 364) {
                        }
                        while (true) {
                            a = (a >> 12) + i7;
                        }
                    } else {
                        a = (i7 % 53) * 330;
                    }
                }
            }
        }
        return new Pair<>(Float.valueOf(f2), Float.valueOf(f3));
    }

    public static /* synthetic */ void f(boolean z) {
        if (z) {
            f(false);
        }
        c = a.d("\\ghKDOFNvf{");
        d = a.d("1(<mXO\u0001");
        e = a.d("^eubOH\tCq(XEv\u0004QPHS@]HUW]\u0015\u0018");
        f = a.d("(?");
        g = a.d("Qj\u007faX^LIk(ocLWNP\u0007TDZZ");
        h = a.d("*?9 \u0018J\u0012\u000f1:z=\u0007@\u001a\u0007T");
        i = a.d("\"$");
        j = a.d("1(<cCB\u0001");
        k = a.d("\\a\u007faNIM\u0010?KscD\f");
        l = a.d("1(<cKT\u0001");
        m = a.d(")?9 \u0018J\u0012\u000f1:z=\u0007\n\u0013D\u001c\u0015A\u0015\u001eO");
    }

    private static float g(float f2) {
        return Math.round(f2 * 100.0f) / 100.0f;
    }
}
