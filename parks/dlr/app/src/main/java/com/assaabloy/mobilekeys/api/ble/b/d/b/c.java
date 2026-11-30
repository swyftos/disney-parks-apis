package com.assaabloy.mobilekeys.api.ble.b.d.b;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.e.h;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.e.b.m;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class c {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static byte[] a;
    private static int b;
    private static short[] c;
    private static int d;
    private static int e;
    private static int h;
    private static int i;
    private static int j;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, byte r6, short r7) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.b.c.$$a
            int r7 = r7 * 4
            int r1 = 1 - r7
            int r6 = r6 + 98
            int r5 = r5 * 3
            int r5 = r5 + 4
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L16
            r4 = r7
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            int r3 = r3 + 1
            r4 = r0[r5]
        L26:
            int r6 = r6 + r4
            int r5 = r5 + 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.c.$$c(short, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        h = 1;
        b = -272814067;
        d = 1280141330;
        e = 1940535465;
        a = new byte[]{-60, 100, 94, 104, 105, 90, 106, 88, 13, 15, 111, 84, -78, 5, 81, 111, 84, -110, 37, -87, 91, 80, 123, 28, -102, 106, 100, 88, 82, 125, 81, 93, 42, -103, 120, 68, 122, 88, -51, -47, 112, -34, 2, 7, -97, -40, -39, -34, 109, -43, 14, 103, -52, 104, 116, 43, -40, -39, -34, 109, -43, 14, 103, -51, 0, 58, -35, 123, -39, -4, 43, -9, -52, -38, 33, -7, 41, -5, -3, -14, 7, -16, 33, -49, -6, -87, -31, -84, -6, -13, 87, -87, -31, 81, -9, -3, -50, -99, -66, -86, 61, 101, -31, -10, -82, -31, -88, -5, -110, -75, SeosApduFactory.INS_SELECT_AID, SeosApduFactory.INS_SELECT_ADF, -86, -7, 81, -6, -21, 42, 84, -48, 97, -31, -94, -69, -86, 89, SeosApduFactory.INS_FS_OPS, -103, SeosApduFactory.INS_AUTHENTICATE, 67, -1, SeosApduFactory.INS_AUTHENTICATE, -7, -83, 15, 90, 86, 31, 89, 81, 30, 9, 126, 122, -83, 15, -85, 9, 83, 5, 90, -11, -105, 29, -109, -110, 1, -111, 3, -50, -52, -20, 7, 41, 48, -3, 10, 7, -108, 57, -50, 43, -101, 10};
        i = -2108220174;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] b(android.content.Context r28, int r29, int r30) {
        /*
            Method dump skipped, instruction units count: 1767
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.c.b(android.content.Context, int, int):java.lang.Object[]");
    }

    public static d e(h hVar, Context context, a aVar, com.assaabloy.mobilekeys.api.ble.b.c.e.d dVar) {
        int i2 = h + 101;
        j = i2 % 128;
        if (i2 % 2 == 0 ? Build.VERSION.SDK_INT >= 33 : Build.VERSION.SDK_INT >= 95) {
            return new com.assaabloy.mobilekeys.api.ble.b.d.b.d.c(hVar, context, aVar, dVar);
        }
        com.assaabloy.mobilekeys.api.ble.b.d.b.c.d dVar2 = new com.assaabloy.mobilekeys.api.ble.b.d.b.c.d(hVar, context, aVar, dVar);
        j = (h + 29) % 128;
        return dVar2;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v0 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    private static void f(byte r33, int r34, int r35, short r36, int r37, java.lang.Object[] r38) {
        /*
            Method dump skipped, instruction units count: 834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.c.f(byte, int, int, short, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0164  */
    /* JADX WARN: Code duplicated, block: B:39:0x0165  */
    private static void g(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        Throwable cause;
        int i5;
        int i10 = $11 + 111;
        $10 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        m mVar = new m();
        char[] cArr = new char[i3];
        mVar.d = 0;
        while (true) {
            int i11 = mVar.d;
            if (i11 >= i3) {
                break;
            }
            char c2 = charArray[i11];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr[i11] = c3;
            try {
                Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(i)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int longPressTimeout = 1274 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    int i12 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 18;
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    i5 = 224540892;
                    byte length = (byte) $$a.length;
                    String str$$c = $$c((byte) 0, length, (byte) (length - 4));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, i12, touchSlop, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    i5 = 224540892;
                }
                cArr[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                if (objE2 == null) {
                    byte b2 = (byte) 0;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1162 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 19 - Color.red(0), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 4785), -1425669691, false, $$c(b2, (byte) (b2 | 6), b2), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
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
            $11 = ($10 + 21) % 128;
            mVar.c = i2;
            char[] cArr2 = new char[i3];
            System.arraycopy(cArr, 0, cArr2, 0, i3);
            int i13 = mVar.c;
            System.arraycopy(cArr2, 0, cArr, i3 - i13, i13);
            int i14 = mVar.c;
            System.arraycopy(cArr2, i14, cArr, 0, i3 - i14);
        }
        if (z) {
            $11 = ($10 + 17) % 128;
            char[] cArr3 = new char[i3];
            mVar.d = 0;
            while (true) {
                int i15 = mVar.d;
                if (i15 >= i3) {
                    break;
                }
                cArr3[i15] = cArr[(i3 - i15) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b3 = (byte) 0;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSize(0, 0) + 1161, TextUtils.lastIndexOf("", '0') + 20, (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 4786), -1425669691, false, $$c(b3, (byte) (b3 | 6), b3), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr = cArr3;
        }
        String str2 = new String(cArr);
        $11 = ($10 + 85) % 128;
        objArr[0] = str2;
    }

    static void init$0() {
        $$a = new byte[]{121, SeosApduFactory.INS_SELECT_ADF, -123, -2};
        $$b = 230;
    }
}
