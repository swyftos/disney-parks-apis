package com.assaabloy.mobilekeys.api.internal.g;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.internal.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class j {

    @NotNull
    private static final SparseArray<String> a;
    private static int b = 1;

    @NotNull
    public static final j c;
    private static int d = 0;
    private static int e = 0;
    private static int h = 1;

    public static final class a extends SparseArray<String> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char[] a;
        private static int b;
        private static boolean c;
        private static boolean d;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r6, int r7, byte r8) {
            /*
                int r6 = r6 * 4
                int r6 = r6 + 1
                int r7 = r7 * 2
                int r7 = r7 + 103
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.g.j.a.$$a
                int r8 = r8 * 4
                int r8 = 3 - r8
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L16
                r3 = r6
                r4 = r2
                goto L28
            L16:
                r3 = r2
            L17:
                int r8 = r8 + 1
                int r4 = r3 + 1
                byte r5 = (byte) r7
                r1[r3] = r5
                if (r4 != r6) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L26:
                r3 = r0[r8]
            L28:
                int r7 = r7 + r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.g.j.a.$$c(int, int, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            a = new char[]{10441, 10459, 10462, 10440, 10458};
            b = 359803031;
            c = true;
            d = true;
        }

        a() throws Throwable {
            super(5);
            Object[] objArr = new Object[1];
            e(null, 127 - (KeyEvent.getMaxKeyCode() >> 16), null, "\u0081", objArr);
            append(0, ((String) objArr[0]).intern());
            Object[] objArr2 = new Object[1];
            e(null, TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + SignalFilter.MAX_RSSI, null, "\u0082", objArr2);
            append(1, ((String) objArr2[0]).intern());
            Object[] objArr3 = new Object[1];
            e(null, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + SignalFilter.MAX_RSSI, null, "\u0083", objArr3);
            append(2, ((String) objArr3[0]).intern());
            Object[] objArr4 = new Object[1];
            e(null, (ViewConfiguration.getScrollBarSize() >> 8) + SignalFilter.MAX_RSSI, null, "\u0084", objArr4);
            append(3, ((String) objArr4[0]).intern());
            Object[] objArr5 = new Object[1];
            e(null, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + SignalFilter.MAX_RSSI, null, "\u0085", objArr5);
            append(4, ((String) objArr5[0]).intern());
        }

        private static void e(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
            String str3 = str2;
            Object bytes = str3;
            if (str3 != null) {
                bytes = str3.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.i iVar = new com.e.b.i();
            char[] cArr = a;
            Class cls = Integer.TYPE;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                $10 = ($11 + 69) % 128;
                for (int i2 = 0; i2 < length; i2++) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i2])};
                        Object objE = e.e(-1324525669);
                        if (objE == null) {
                            objE = e.a(283 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 46, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr2[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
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
            Object[] objArr3 = {Integer.valueOf(b)};
            Object objE2 = e.e(-1931699853);
            if (objE2 == null) {
                byte b2 = (byte) 0;
                byte b3 = b2;
                objE2 = e.a((ViewConfiguration.getKeyRepeatDelay() >> 16) + 1678, 21 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (Color.blue(0) + 8384), 716742762, false, $$c(b2, b3, b3), new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
            if (d) {
                int length2 = bArr.length;
                iVar.d = length2;
                char[] cArr3 = new char[length2];
                iVar.a = 0;
                while (true) {
                    int i3 = iVar.a;
                    int i4 = iVar.d;
                    if (i3 >= i4) {
                        objArr[0] = new String(cArr3);
                        return;
                    }
                    cArr3[i3] = (char) (cArr[bArr[(i4 - 1) - i3] + i] - iIntValue);
                    Object[] objArr4 = {iVar, iVar};
                    Object objE3 = e.e(451187971);
                    if (objE3 == null) {
                        objE3 = e.a(236 - View.MeasureSpec.getSize(0), (KeyEvent.getMaxKeyCode() >> 16) + 46, (char) ((Process.myTid() >> 22) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
            } else if (c) {
                int length3 = charArray.length;
                iVar.d = length3;
                char[] cArr4 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i5 = iVar.a;
                    int i10 = iVar.d;
                    if (i5 >= i10) {
                        objArr[0] = new String(cArr4);
                        return;
                    }
                    $10 = ($11 + 71) % 128;
                    cArr4[i5] = (char) (cArr[charArray[(i10 - 1) - i5] - i] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = e.e(451187971);
                    if (objE4 == null) {
                        objE4 = e.a(235 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), View.combineMeasuredStates(0, 0) + 46, (char) (41137 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            } else {
                int length4 = iArr.length;
                iVar.d = length4;
                char[] cArr5 = new char[length4];
                iVar.a = 0;
                while (true) {
                    int i11 = iVar.a;
                    int i12 = iVar.d;
                    if (i11 >= i12) {
                        objArr[0] = new String(cArr5);
                        return;
                    } else {
                        $10 = ($11 + 23) % 128;
                        cArr5[i11] = (char) (cArr[iArr[(i12 - 1) - i11] - i] - iIntValue);
                        iVar.a = i11 + 1;
                    }
                }
            }
        }

        static void init$0() {
            $$a = new byte[]{120, 68, 45, -61};
            $$b = 242;
        }
    }

    static {
        e();
        ViewConfiguration.getScrollDefaultDelay();
        PointF.length(0.0f, 0.0f);
        ViewConfiguration.getWindowTouchSlop();
        c = new j();
        a = new a();
        int i = e + 123;
        h = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private j() {
    }

    @NotNull
    public static SparseArray<String> c() {
        int i = d + 115;
        b = i % 128;
        if (i % 2 != 0) {
            return a;
        }
        int i2 = 97 / 0;
        return a;
    }

    static void e() {
    }
}
