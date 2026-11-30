package com.assaabloy.mobilekeys.api.util;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.s;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public /* synthetic */ class ContextUtilKtKt$isInForeground$$inlined$systemService$1 extends FunctionReferenceImpl implements Function1<String, Object> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static char[] c;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, short r7, short r8) {
        /*
            int r8 = 120 - r8
            int r6 = r6 * 3
            int r6 = r6 + 4
            int r7 = r7 * 2
            int r0 = 1 - r7
            byte[] r1 = com.assaabloy.mobilekeys.api.util.ContextUtilKtKt$isInForeground$$inlined$systemService$1.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L18
            r3 = r1
            r4 = r2
            r1 = r8
            r8 = r6
            goto L2d
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L26:
            r3 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r1
            r1 = r5
        L2d:
            int r6 = -r6
            int r6 = r6 + r1
            int r8 = r8 + 1
            r1 = r8
            r8 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.util.ContextUtilKtKt$isInForeground$$inlined$systemService$1.$$c(short, short, short):java.lang.String");
    }

    static {
        init$0();
        c = new char[]{31628, 31502, 31472, 31474, 31479, 31475, 31501, 31504, 31535, 31472, 31477, 31480, 31475, 31472, 31480, 31512, 31551, 31488, 31477, 31480, 31475, 31477, 31485};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ContextUtilKtKt$isInForeground$$inlined$systemService$1(Object obj) throws Throwable {
        Object[] objArr = new Object[1];
        a(new int[]{0, 23, 151, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr);
        super(1, obj, Class.forName((String) objArr[0]), "getSystemService", "getSystemService(Ljava/lang/String;)Ljava/lang/Object;", 0);
    }

    private static void a(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
        int i;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i2 = 0;
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i10 = iArr[3];
        char[] cArr = c;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i11])};
                    Object objE = e.e(150973853);
                    if (objE == null) {
                        int iMakeMeasureSpec = 1934 - View.MeasureSpec.makeMeasureSpec(i2, i2);
                        int iBlue = Color.blue(i2) + 20;
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i2, i2));
                        byte b = (byte) i2;
                        byte b2 = b;
                        objE = e.a(iMakeMeasureSpec, iBlue, cLastIndexOf, -1365535612, false, $$c(b, b2, b2), new Class[]{cls});
                    }
                    cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i11++;
                    bArr = bArr;
                    i2 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        byte[] bArr2 = bArr;
        char[] cArr3 = new char[i4];
        System.arraycopy(cArr, i3, cArr3, 0, i4);
        if (bArr2 != null) {
            char[] cArr4 = new char[i4];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i12 = sVar.e;
                if (i12 >= i4) {
                    break;
                }
                if (bArr2[i12] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i12]), Integer.valueOf(c2)};
                    Object objE2 = e.e(-755456832);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objE2 = e.a((Process.myPid() >> 22) + 1659, 19 - Color.red(0), (char) Color.argb(0, 0, 0, 0), 1956421081, false, $$c(b3, b4, (byte) (b4 + 2)), new Class[]{cls, cls});
                    }
                    cArr4[i12] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i12]), Integer.valueOf(c2)};
                    Object objE3 = e.e(511204739);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        objE3 = e.a(1621 - Drawable.resolveOpacity(0, 0), ((Process.getThreadPriority(0) + 20) >> 6) + 18, (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), -1206098790, false, $$c(b5, b10, (byte) (b10 + 3)), new Class[]{cls, cls});
                    }
                    cArr4[i12] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = e.e(-258857249);
                if (objE4 == null) {
                    objE4 = e.a(Color.argb(0, 0, 0, 0) + 421, 55 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (KeyEvent.getMaxKeyCode() >> 16), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i10 > 0) {
            char[] cArr5 = new char[i4];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i4);
            int i13 = i4 - i10;
            System.arraycopy(cArr5, 0, cArr3, i13, i10);
            System.arraycopy(cArr5, i10, cArr3, 0, i13);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i4];
            sVar.e = i;
            while (true) {
                int i14 = sVar.e;
                if (i14 >= i4) {
                    break;
                }
                cArr6[i14] = cArr3[(i4 - i14) - 1];
                sVar.e = i14 + 1;
            }
            cArr3 = cArr6;
        }
        if (i5 > 0) {
            sVar.e = 0;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i4) {
                    break;
                }
                cArr3[i15] = (char) (cArr3[i15] - iArr[2]);
                sVar.e = i15 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{88, -35, 81, 42};
        $$b = 112;
    }

    public final Object invoke(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        return ((Context) ((CallableReference) this).receiver).getSystemService(str);
    }
}
