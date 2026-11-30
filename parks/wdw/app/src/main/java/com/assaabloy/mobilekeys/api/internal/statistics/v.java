package com.assaabloy.mobilekeys.api.internal.statistics;

import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class v extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] a;

    @NotNull
    private static final String b;

    @NotNull
    private static final String c;
    private static int d;
    private static int e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r7, byte r8, int r9) {
        /*
            int r9 = r9 * 3
            int r9 = 1 - r9
            int r8 = r8 * 3
            int r8 = 4 - r8
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.v.$$a
            int r7 = r7 + 117
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L15
            r7 = r8
            r3 = r9
            r4 = r2
            goto L2b
        L15:
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r2
        L19:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L26
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L26:
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r6
        L2b:
            int r8 = r8 + 1
            int r3 = -r3
            int r7 = r7 + r3
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.v.$$c(int, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        e = 0;
        d = 1;
        c();
        new a((byte) 0);
        Object[] objArr = new Object[1];
        f(true, "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000", new int[]{1, 11, 0, 0}, objArr);
        c = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        f(false, "\u0001\u0001\u0001\u0001\u0001\u0000", new int[]{12, 6, 164, 0}, objArr2);
        b = ((String) objArr2[0]).intern();
        d = (e + 49) % 128;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(int i, @NotNull InternalErrorCode internalErrorCode) {
        super(z.b.o, TuplesKt.to(c, Integer.valueOf(i)), TuplesKt.to(b, internalErrorCode.name()));
        Intrinsics.checkNotNullParameter(internalErrorCode, ResidentOffersDataFactory.EMPTY_STRING);
    }

    static void c() {
        a = new char[]{31696, 31689, 31620, 31620, 31642, 31642, 31619, 31673, 31688, 31650, 31652, 31678, 31627, 31479, 31486, 31486, 31464, 31464};
    }

    private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        long j;
        int i;
        byte b2;
        char[] cArr;
        char c2;
        int i2;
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
        char[] cArr2 = a;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int length = cArr2.length;
            j = 0;
            char[] cArr3 = new char[length];
            int i13 = 0;
            while (i13 < length) {
                try {
                    int i14 = i10;
                    Object[] objArr2 = {Integer.valueOf(cArr2[i13])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        int i15 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1933;
                        int threadPriority = 20 - ((Process.getThreadPriority(i3) + 20) >> 6);
                        i2 = i3;
                        char mode = (char) View.MeasureSpec.getMode(i2);
                        byte b3 = (byte) ($$b & 3);
                        byte b4 = (byte) (b3 - 3);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i15, threadPriority, mode, -1365535612, false, $$c(b3, b4, b4), new Class[]{cls});
                    } else {
                        i2 = i3;
                    }
                    cArr3[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i13++;
                    $10 = ($11 + 11) % 128;
                    i10 = i14;
                    i3 = i2;
                    bArr = bArr;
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
            j = 0;
        }
        byte[] bArr2 = bArr;
        int i16 = i10;
        char[] cArr4 = new char[i5];
        System.arraycopy(cArr2, i4, cArr4, i3, i5);
        if (bArr2 != null) {
            int i17 = $10 + 119;
            $11 = i17 % 128;
            if (i17 % 2 == 0) {
                cArr = new char[i5];
                b2 = 1;
                sVar.e = 1;
                c2 = 1;
            } else {
                b2 = 1;
                cArr = new char[i5];
                sVar.e = 0;
                c2 = 0;
            }
            char c3 = c2;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i5) {
                    break;
                }
                if (bArr2[i18] == b2) {
                    $10 = ($11 + 115) % 128;
                    char c4 = cArr4[i18];
                    Object[] objArr3 = new Object[i16];
                    objArr3[1] = Integer.valueOf(c3);
                    objArr3[0] = Integer.valueOf(c4);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        int i19 = 1660 - (SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1));
                        int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                        char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(j));
                        byte b5 = (byte) ($$b & 1);
                        byte b10 = (byte) (b5 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i19, offsetBefore, packedPositionChild, 1956421081, false, $$c(b5, b10, b10), new Class[]{cls, cls});
                    }
                    cArr[i18] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr4[i18]), Integer.valueOf(c3)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b11 = (byte) 0;
                        byte b12 = b11;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1621 - (Process.myPid() >> 22), 17 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), -1206098790, false, $$c(b11, b12, b12), new Class[]{cls, cls});
                    }
                    cArr[i18] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c3 = cArr[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(422 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), Gravity.getAbsoluteGravity(0, 0) + 55, (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                b2 = 1;
                i16 = 2;
            }
            cArr4 = cArr;
        }
        if (i12 > 0) {
            $10 = ($11 + 103) % 128;
            char[] cArr5 = new char[i5];
            i = 0;
            System.arraycopy(cArr4, 0, cArr5, 0, i5);
            int i20 = i5 - i12;
            System.arraycopy(cArr5, 0, cArr4, i20, i12);
            System.arraycopy(cArr5, i12, cArr4, 0, i20);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            sVar.e = i;
            while (true) {
                int i21 = sVar.e;
                if (i21 >= i5) {
                    break;
                }
                $10 = ($11 + 59) % 128;
                cArr6[i21] = cArr4[(i5 - i21) - 1];
                sVar.e = i21 + 1;
            }
            cArr4 = cArr6;
        }
        if (i11 > 0) {
            sVar.e = 0;
            while (true) {
                int i22 = sVar.e;
                if (i22 >= i5) {
                    break;
                }
                cArr4[i22] = (char) (cArr4[i22] - iArr[2]);
                sVar.e = i22 + 1;
            }
        }
        objArr[0] = new String(cArr4);
    }

    static void init$0() {
        $$a = new byte[]{94, 48, -70, SeosApduFactory.INS_SELECT_ADF};
        $$b = 79;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v(int i) throws Throwable {
        z.b bVar = z.b.o;
        Pair pair = TuplesKt.to(c, Integer.valueOf(i));
        String str = b;
        Object[] objArr = new Object[1];
        f(false, "\u0000", new int[]{0, 1, 16, 0}, objArr);
        super(bVar, pair, TuplesKt.to(str, ((String) objArr[0]).intern()));
    }
}
