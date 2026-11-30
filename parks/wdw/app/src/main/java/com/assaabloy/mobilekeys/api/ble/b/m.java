package com.assaabloy.mobilekeys.api.ble.b;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes13.dex */
public final class m {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    public static final m a;
    public static final m b;
    public static final m c;
    private static final /* synthetic */ m[] d;
    public static final m e;
    private static char[] f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;

    private static String $$c(short s, byte b2, int i2) {
        byte[] bArr = $$a;
        int i3 = 120 - b2;
        int i4 = i2 * 2;
        int i5 = 4 - (s * 2);
        byte[] bArr2 = new byte[i4 + 1];
        int i10 = -1;
        if (bArr == null) {
            i3 = i5 + (-i4);
            i5++;
        }
        while (true) {
            i10++;
            bArr2[i10] = (byte) i3;
            if (i10 == i4) {
                return new String(bArr2, 0);
            }
            int i11 = i3;
            int i12 = i5 + 1;
            i3 = i11 + (-bArr[i5]);
            i5 = i12;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        j = 1;
        i = 0;
        h = 1;
        d();
        Object[] objArr = new Object[1];
        k(false, "\u0000\u0001\u0001\u0001", new int[]{0, 4, 72, 2}, objArr);
        a = new m(((String) objArr[0]).intern(), 0);
        Object[] objArr2 = new Object[1];
        k(false, "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000", new int[]{4, 8, 0, 1}, objArr2);
        c = new m(((String) objArr2[0]).intern(), 1);
        Object[] objArr3 = new Object[1];
        k(true, "\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{12, 12, 0, 0}, objArr3);
        b = new m(((String) objArr3[0]).intern(), 2);
        Object[] objArr4 = new Object[1];
        k(true, "\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0000", new int[]{24, 25, 131, 15}, objArr4);
        e = new m(((String) objArr4[0]).intern(), 3);
        d = b();
        int i2 = g + 41;
        j = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 58 / 0;
        }
    }

    private m(String str, int i2) {
        super(str, i2);
    }

    private static final /* synthetic */ m[] b() {
        int i2 = h;
        m[] mVarArr = {a, c, b, e};
        int i3 = i2 + 65;
        i = i3 % 128;
        if (i3 % 2 == 0) {
            return mVarArr;
        }
        throw null;
    }

    static void d() {
        f = new char[]{31675, 31585, 31585, 31590, 31698, 31674, 31679, 31674, 31673, 31654, 31648, 31671, 31701, 31678, 31648, 31651, 31653, 31676, 31673, 31654, 31654, 31673, 31674, 31679, 31634, 31542, 31525, 31528, 31521, 31523, 31526, 31528, 31551, 31548, 31529, 31529, 31548, 31549, 31522, 31549, 31547, 31546, 31523, 31528, 31546, 31541, 31540, 31546, 31551};
    }

    static void init$0() {
        $$a = new byte[]{24, -42, 58, -116};
        $$b = 190;
    }

    private static void k(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        long j2;
        int i2;
        char[] cArr;
        char c2;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        com.e.b.s sVar = new com.e.b.s();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i10 = 2;
        int i11 = iArr[2];
        int i12 = iArr[3];
        char[] cArr2 = f;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int length = cArr2.length;
            j2 = 0;
            char[] cArr3 = new char[length];
            int i13 = 0;
            while (i13 < length) {
                try {
                    int i14 = i10;
                    Object[] objArr2 = {Integer.valueOf(cArr2[i13])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b2 = (byte) i3;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1933 - (ExpandableListView.getPackedPositionForChild(i3, i3) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i3, i3) == 0L ? 0 : -1)), 20 - KeyEvent.normalizeMetaState(i3), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), -1365535612, false, $$c(b2, b3, b3), new Class[]{cls});
                    }
                    cArr3[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i13++;
                    i10 = i14;
                    bArr = bArr;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        } else {
            j2 = 0;
        }
        byte[] bArr2 = bArr;
        int i15 = i10;
        char[] cArr4 = new char[i5];
        System.arraycopy(cArr2, i4, cArr4, 0, i5);
        if (bArr2 != null) {
            int i16 = $11 + 29;
            $10 = i16 % 128;
            if (i16 % 2 != 0) {
                cArr = new char[i5];
                sVar.e = 0;
                c2 = 1;
            } else {
                cArr = new char[i5];
                sVar.e = 0;
                c2 = 0;
            }
            while (true) {
                int i17 = sVar.e;
                if (i17 >= i5) {
                    break;
                }
                if (bArr2[i17] == 1) {
                    char c3 = cArr4[i17];
                    Object[] objArr3 = new Object[i15];
                    objArr3[1] = Integer.valueOf(c2);
                    objArr3[0] = Integer.valueOf(c3);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 + 2);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1659 - KeyEvent.getDeadChar(0, 0), 18 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) ((-16777216) - Color.rgb(0, 0, 0)), 1956421081, false, $$c(b4, b5, (byte) (b5 - 2)), new Class[]{cls, cls});
                    }
                    cArr[i17] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr4[i17]), Integer.valueOf(c2)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = (byte) (b10 + 3);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1621 - (ViewConfiguration.getTouchSlop() >> 8), 18 - Drawable.resolveOpacity(0, 0), (char) ExpandableListView.getPackedPositionGroup(j2), -1206098790, false, $$c(b10, b11, (byte) (b11 - 3)), new Class[]{cls, cls});
                    }
                    cArr[i17] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - (ViewConfiguration.getTapTimeout() >> 16), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 55, (char) (ViewConfiguration.getPressedStateDuration() >> 16), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                i15 = 2;
            }
            cArr4 = cArr;
        }
        if (i12 > 0) {
            char[] cArr5 = new char[i5];
            i2 = 0;
            System.arraycopy(cArr4, 0, cArr5, 0, i5);
            int i18 = i5 - i12;
            System.arraycopy(cArr5, 0, cArr4, i18, i12);
            System.arraycopy(cArr5, i12, cArr4, 0, i18);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            sVar.e = i2;
            while (true) {
                int i19 = sVar.e;
                if (i19 >= i5) {
                    break;
                }
                cArr6[i19] = cArr4[(i5 - i19) - 1];
                sVar.e = i19 + 1;
            }
            cArr4 = cArr6;
        }
        if (i11 > 0) {
            sVar.e = 0;
            while (true) {
                int i20 = sVar.e;
                if (i20 >= i5) {
                    break;
                }
                int i21 = $10;
                int i22 = i21 + 75;
                $11 = i22 % 128;
                if (i22 % 2 == 0) {
                    cArr4[i20] = (char) (cArr4[i20] % iArr[3]);
                    sVar.e = i20 % 0;
                } else {
                    cArr4[i20] = (char) (cArr4[i20] - iArr[2]);
                    sVar.e = i20 + 1;
                }
                $11 = (i21 + 15) % 128;
            }
        }
        objArr[0] = new String(cArr4);
    }

    public static m valueOf(String str) {
        i = (h + 55) % 128;
        m mVar = (m) Enum.valueOf(m.class, str);
        int i2 = i + 61;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 77 / 0;
        }
        return mVar;
    }

    public static m[] values() {
        int i2 = i + 5;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        m[] mVarArr = (m[]) d.clone();
        h = (i + 7) % 128;
        return mVarArr;
    }
}
