package com.assaabloy.mobilekeys.api.internal.r;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
final class o {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static boolean a;
    private static int b;
    private static int c;
    private static char[] d;
    private static boolean e;
    private static int g;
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
    private static java.lang.String $$c(int r5, byte r6, int r7) {
        /*
            int r6 = r6 * 4
            int r6 = 4 - r6
            int r5 = r5 * 3
            int r0 = r5 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.r.o.$$a
            int r7 = r7 * 3
            int r7 = 103 - r7
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r5) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L22:
            r4 = r1[r6]
            int r3 = r3 + 1
        L26:
            int r6 = r6 + 1
            int r7 = r7 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.o.$$c(int, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        j = 1;
        b = 0;
        g = 1;
        c();
        Color.red(0);
        i = (j + 91) % 128;
    }

    static String b(String str, String str2) throws Throwable {
        b = (g + 31) % 128;
        Object[] objArr = new Object[1];
        f(null, 127 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), null, "\u0082\u0084\u0089\u008a\u008b\u0084\u0087\u0088\u008b\u0087\u0083\u0082\u0081\u0083\u008a\u0085\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081\u0082\u0081", objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        f(null, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + SignalFilter.MAX_RSSI, null, "\u008d\u008c", objArr2);
        String str3 = String.format(strIntern, str, ((String) objArr2[0]).intern(), str2);
        g = (b + 13) % 128;
        return str3;
    }

    static String c(String str) throws Throwable {
        g = (b + 105) % 128;
        Object[] objArr = new Object[1];
        f(null, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + SignalFilter.MAX_RSSI, null, "\u0087\u0091\u008a\u0084\u0082\u0083\u0085\u0088\u0089\u008a\u0090\u008a\u0089\u008c\u0085\u0089\u0083\u0082\u0081\u0082\u0081", objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        f(null, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + SignalFilter.MAX_RSSI, null, "\u008d\u008c", objArr2);
        String str2 = String.format(strIntern, str, ((String) objArr2[0]).intern());
        int i2 = b + 15;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            return str2;
        }
        throw null;
    }

    static String d(String str, String str2, String str3) throws Throwable {
        b = (g + 19) % 128;
        String string = ResidentOffersDataFactory.EMPTY_STRING;
        Object[] objArr = new Object[1];
        f(null, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 128, null, "\u0082\u0081\u0086\u0085\u0090\u008f\u008f\u0088\u008e\u0083\u0082\u0081\u0083\u008a\u0085\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081\u0082\u0081", objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        f(null, 127 - KeyEvent.normalizeMetaState(0), null, "\u008d\u008c", objArr2);
        String strIntern2 = ((String) objArr2[0]).intern();
        if (str3 != null) {
            StringBuilder sb = new StringBuilder();
            Object[] objArr3 = new Object[1];
            f(null, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 128, null, "\u0083", objArr3);
            sb.append(((String) objArr3[0]).intern());
            sb.append(str3);
            string = sb.toString();
        } else {
            b = (g + 49) % 128;
        }
        return String.format(strIntern, str, strIntern2, str2, string);
    }

    static String e(String str, String str2) throws Throwable {
        g = (b + 101) % 128;
        Object[] objArr = new Object[1];
        f(null, View.MeasureSpec.getMode(0) + SignalFilter.MAX_RSSI, null, "\u0086\u0085\u0090\u008f\u008f\u0088\u008e\u0083\u0082\u0081\u0083\u008a\u0085\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081\u0082\u0081", objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        f(null, (Process.myPid() >> 22) + SignalFilter.MAX_RSSI, null, "\u008d\u008c", objArr2);
        String str3 = String.format(strIntern, str, ((String) objArr2[0]).intern(), str2);
        b = (g + 5) % 128;
        return str3;
    }

    private static void f(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        int length;
        char[] cArr;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        int i3 = 2;
        if (str != null) {
            int i4 = $11 + 111;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr2 = charArray;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr3 = d;
        Class cls = Integer.TYPE;
        if (cArr3 != null) {
            int i5 = $11 + 67;
            $10 = i5 % 128;
            if (i5 % 2 != 0) {
                length = cArr3.length;
                cArr = new char[length];
            } else {
                length = cArr3.length;
                cArr = new char[length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                $11 = ($10 + 77) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(282 - (ViewConfiguration.getPressedStateDuration() >> 16), 46 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr;
        }
        Object[] objArr3 = {Integer.valueOf(c)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.combineMeasuredStates(0, 0) + 1678, 21 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 8384), 716742762, false, $$c(b2, b3, b3), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (e) {
            int i11 = $11 + 87;
            $10 = i11 % 128;
            int i12 = i11 % 2;
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr4 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i13 = iVar.a;
                int i14 = iVar.d;
                if (i13 >= i14) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i13] = (char) (cArr3[bArr[(i14 - 1) - i13] + i2] - iIntValue);
                Object[] objArr4 = new Object[i3];
                objArr4[1] = iVar;
                objArr4[0] = iVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(236 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), 45 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) (41136 - ImageFormat.getBitsPerPixel(0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i3 = 2;
            }
        } else if (a) {
            int length3 = cArr2.length;
            iVar.d = length3;
            char[] cArr5 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i15 = iVar.a;
                int i16 = iVar.d;
                if (i15 >= i16) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                $11 = ($10 + 113) % 128;
                cArr5[i15] = (char) (cArr3[cArr2[(i16 - 1) - i15] - i2] - iIntValue);
                Object[] objArr5 = {iVar, iVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(235 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 46, (char) (41138 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr6 = new char[length4];
            iVar.a = 0;
            $10 = ($11 + 97) % 128;
            while (true) {
                int i17 = iVar.a;
                int i18 = iVar.d;
                if (i17 >= i18) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    cArr6[i17] = (char) (cArr3[iArr[(i18 - 1) - i17] - i2] - iIntValue);
                    iVar.a = i17 + 1;
                }
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{94, 48, -70, SeosApduFactory.INS_SELECT_ADF};
        $$b = 6;
    }

    static String c(String str, String str2) throws Throwable {
        b = (g + 115) % 128;
        Object[] objArr = new Object[1];
        f(null, KeyEvent.getDeadChar(0, 0) + SignalFilter.MAX_RSSI, null, "\u0082\u0081\u0083\u008a\u0085\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081\u0082\u0081", objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        f(null, KeyEvent.normalizeMetaState(0) + SignalFilter.MAX_RSSI, null, "\u008d\u008c", objArr2);
        String str3 = String.format(strIntern, str, ((String) objArr2[0]).intern(), str2);
        int i2 = b + 123;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 16 / 0;
        }
        return str3;
    }

    static String d(String str, String str2) throws Throwable {
        String string;
        b = (g + 79) % 128;
        Object[] objArr = new Object[1];
        f(null, 127 - Color.green(0), null, "\u0082\u0081\u0086\u0085\u0090\u008f\u008f\u0088\u008e\u0083\u0087\u0091\u008a\u0084\u0082\u0083\u0085\u0088\u0089\u008a\u0090\u008a\u0089\u008c\u0085\u0089\u0083\u0082\u0081\u0082\u0081", objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        f(null, 127 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), null, "\u008d\u008c", objArr2);
        String strIntern2 = ((String) objArr2[0]).intern();
        if (str2 != null) {
            StringBuilder sb = new StringBuilder();
            Object[] objArr3 = new Object[1];
            f(null, 127 - View.resolveSize(0, 0), null, "\u0083", objArr3);
            sb.append(((String) objArr3[0]).intern());
            sb.append(str2);
            string = sb.toString();
        } else {
            string = ResidentOffersDataFactory.EMPTY_STRING;
        }
        String str3 = String.format(strIntern, str, strIntern2, string);
        g = (b + 7) % 128;
        return str3;
    }

    static void c() {
        d = new char[]{10472, 10266, 10454, 10280, 10263, 10281, 10261, 10262, 10284, 10265, 10267, 10271, 10459, 10282, 10256, 10276, 10264};
        c = 359803013;
        a = true;
        e = true;
    }
}
