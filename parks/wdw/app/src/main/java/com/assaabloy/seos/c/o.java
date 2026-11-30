package com.assaabloy.seos.c;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes13.dex */
public final class o {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final /* synthetic */ o[] a;
    public static final o b;
    private static int c;
    public static final o d;
    public static final o e;
    private static int f;
    private static int g;
    private static int h;
    private static int i;

    private static String $$c(short s, byte b2, int i2) {
        int i3 = 104 - (s * 2);
        int i4 = i2 * 3;
        int i5 = b2 + 4;
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[1 - i4];
        int i10 = 0 - i4;
        int i11 = -1;
        if (bArr == null) {
            i3 = (-i3) + i10;
            i5 = i5;
            bArr = bArr;
            i11 = -1;
        }
        while (true) {
            int i12 = i11 + 1;
            int i13 = i5 + 1;
            bArr2[i12] = (byte) i3;
            if (i12 == i10) {
                return new String(bArr2, 0);
            }
            i3 = (-bArr[i13]) + i3;
            i5 = i13;
            bArr = bArr;
            i11 = i12;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        h = 1;
        i = 0;
        f = 1;
        b();
        Object[] objArr = new Object[1];
        j(-((byte) KeyEvent.getModifierMetaStateMask()), false, "\u0006\u0000�\u0007\b\ufff9\u0002\ufff9", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 8, 112 - View.getDefaultSize(0, 0), objArr);
        e = new o(((String) objArr[0]).intern(), 0);
        Object[] objArr2 = new Object[1];
        j((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 10, false, "\ufffb\u0000\t￼\ufffa\u000b\u0000\u0006\u0005\ufff8\u0003\ufff9\u0000", (-16777203) - Color.rgb(0, 0, 0), Color.argb(0, 0, 0, 0) + 109, objArr2);
        d = new o(((String) objArr2[0]).intern(), 1);
        Object[] objArr3 = new Object[1];
        j(((byte) KeyEvent.getModifierMetaStateMask()) + 7, false, "\ufffa\u0003\u0006\n￼\ufffb", 6 - (ViewConfiguration.getTouchSlop() >> 8), ExpandableListView.getPackedPositionChild(0L) + 110, objArr3);
        b = new o(((String) objArr3[0]).intern(), 2);
        a = d();
        int i2 = g + 103;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private o(String str, int i2) {
        super(str, i2);
    }

    static void b() {
        c = -2108220276;
    }

    private static /* synthetic */ o[] d() {
        int i2 = i + 77;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return new o[]{e, d, b};
        }
        o[] oVarArr = new o[5];
        oVarArr[0] = e;
        oVarArr[1] = d;
        oVarArr[4] = b;
        return oVarArr;
    }

    static void init$0() {
        $$a = new byte[]{42, 38, 105, -54};
        $$b = 106;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x016f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0170  */
    private static void j(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        char[] charArray;
        int i5;
        Throwable cause;
        if (str != null) {
            int i10 = $10 + 107;
            $11 = i10 % 128;
            if (i10 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr2 = new char[i3];
        int i11 = 0;
        mVar.d = 0;
        while (true) {
            int i12 = mVar.d;
            if (i12 >= i3) {
                break;
            }
            char c2 = cArr[i12];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr2[i12] = c3;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(c);
                objArr2[i11] = Integer.valueOf(c3);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int i13 = 1275 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                    int iIndexOf = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i11);
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    byte b2 = (byte) 1;
                    byte b3 = (byte) (-b2);
                    String str$$c = $$c(b2, b3, (byte) (b3 + 1));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i13, iIndexOf, touchSlop, 852698796, false, str$$c, new Class[]{cls, cls});
                }
                cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i11] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE2 == null) {
                    int i14 = i11;
                    byte b4 = (byte) i14;
                    byte b5 = (byte) (b4 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i14, i14) + 1162, 19 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (Color.blue(i14) + 4786), -1425669691, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i11 = 0;
            } catch (Throwable th2) {
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        if (i2 > 0) {
            mVar.c = i2;
            char[] cArr3 = new char[i3];
            i5 = 0;
            System.arraycopy(cArr2, 0, cArr3, 0, i3);
            int i15 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i3 - i15, i15);
            int i16 = mVar.c;
            System.arraycopy(cArr3, i16, cArr2, 0, i3 - i16);
        } else {
            i5 = 0;
        }
        if (z) {
            char[] cArr4 = new char[i3];
            mVar.d = i5;
            while (true) {
                int i17 = mVar.d;
                if (i17 >= i3) {
                    break;
                }
                cArr4[i17] = cArr2[(i3 - i17) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = (byte) (b10 - 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1162, 18 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (char) (4786 - (ViewConfiguration.getTapTimeout() >> 16)), -1425669691, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                $11 = ($10 + 111) % 128;
            }
            cArr2 = cArr4;
        }
        String str2 = new String(cArr2);
        $10 = ($11 + 31) % 128;
        objArr[0] = str2;
    }

    public static o valueOf(String str) {
        int i2 = i + 115;
        f = i2 % 128;
        int i3 = i2 % 2;
        o oVar = (o) Enum.valueOf(o.class, str);
        if (i3 == 0) {
            int i4 = 24 / 0;
        }
        return oVar;
    }

    public static o[] values() {
        i = (f + 69) % 128;
        o[] oVarArr = (o[]) a.clone();
        i = (f + 13) % 128;
        return oVarArr;
    }
}
