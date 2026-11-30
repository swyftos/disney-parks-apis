package com.assaabloy.mobilekeys.api.internal.statistics;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
final class ab {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int c;
    private static int d;
    private static int g;
    private static int i;
    private final SharedPreferences b;
    private final String e;

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002c -> B:11:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, short r7, short r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.ab.$$a
            int r7 = r7 * 3
            int r7 = 3 - r7
            int r8 = r8 * 2
            int r1 = 1 - r8
            int r6 = r6 * 2
            int r6 = r6 + 102
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L19
            r3 = r0
            r4 = r2
            r0 = r7
            goto L33
        L19:
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r2
        L1d:
            int r6 = r6 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L2c
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L2c:
            r3 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r3
            r3 = r0
            r0 = r5
        L33:
            int r6 = -r6
            int r6 = r6 + r0
            r0 = r7
            r7 = r6
            r6 = r0
            r0 = r3
            r3 = r4
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.ab.$$c(int, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        g = 1;
        c = 0;
        d = 1;
        c();
        Drawable.resolveOpacity(0, 0);
        AudioTrack.getMinVolume();
        KeyEvent.getMaxKeyCode();
        i = (g + 105) % 128;
    }

    ab(String str, SharedPreferences sharedPreferences) {
        this.e = str;
        this.b = sharedPreferences;
    }

    private String c(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.e);
        sb.append('|');
        sb.append(i2);
        String string = sb.toString();
        int i3 = d + 121;
        c = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 45 / 0;
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x017c  */
    /* JADX WARN: Code duplicated, block: B:39:0x017d  */
    private static void f(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        int i5;
        Throwable cause;
        int i10;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr = new char[i3];
        int i11 = 0;
        mVar.d = 0;
        while (true) {
            int i12 = mVar.d;
            if (i12 >= i3) {
                break;
            }
            char c2 = charArray[i12];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr[i12] = c3;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(a);
                objArr2[i11] = Integer.valueOf(c3);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1274;
                    int i13 = 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    i10 = 224540892;
                    char c4 = (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1);
                    byte b = (byte) i11;
                    byte b2 = b;
                    String str$$c = $$c(b, b2, b2);
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i13, c4, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    i10 = 224540892;
                }
                cArr[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i11] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                if (objE2 == null) {
                    int i14 = (SystemClock.currentThreadTimeMillis() > (-1) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1) ? 0 : -1)) + 1160;
                    int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 19;
                    char maximumFlingVelocity = (char) (4786 - (ViewConfiguration.getMaximumFlingVelocity() >> 16));
                    byte b3 = (byte) ($$b & 3);
                    byte b4 = (byte) (b3 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i14, touchSlop, maximumFlingVelocity, -1425669691, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i11 = i11;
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
        int i15 = i11;
        if (i2 > 0) {
            $10 = ($11 + 51) % 128;
            mVar.c = i2;
            char[] cArr2 = new char[i3];
            i5 = i15;
            System.arraycopy(cArr, i5, cArr2, i5, i3);
            int i16 = mVar.c;
            System.arraycopy(cArr2, i5, cArr, i3 - i16, i16);
            int i17 = mVar.c;
            System.arraycopy(cArr2, i17, cArr, i5, i3 - i17);
        } else {
            i5 = i15;
        }
        if (z) {
            char[] cArr3 = new char[i3];
            mVar.d = i5;
            $11 = ($10 + 19) % 128;
            while (true) {
                int i18 = mVar.d;
                if (i18 >= i3) {
                    break;
                }
                cArr3[i18] = cArr[(i3 - i18) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    int i19 = 1162 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    int iRed = Color.red(0) + 19;
                    char defaultSize = (char) (4786 - View.getDefaultSize(0, 0));
                    byte b5 = (byte) ($$b & 3);
                    byte b10 = (byte) (b5 - 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i19, iRed, defaultSize, -1425669691, false, $$c(b5, b10, b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    static void init$0() {
        $$a = new byte[]{37, 18, -90, 120};
        $$b = 197;
    }

    final boolean a(int i2) throws Throwable {
        d = (c + 117) % 128;
        SharedPreferences sharedPreferences = this.b;
        Object[] objArr = new Object[1];
        f(View.MeasureSpec.makeMeasureSpec(0, 0) + 9, false, "\u0006\b\t\u0004\uffe7\b\ufff5\b\ufff9\u0007\b\ufff5", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 11, 205 - View.resolveSizeAndState(0, 0, 0), objArr);
        String string = sharedPreferences.getString(((String) objArr[0]).intern(), ResidentOffersDataFactory.EMPTY_STRING);
        String strC = c(i2);
        if (string.equals(strC)) {
            return false;
        }
        c = (d + 113) % 128;
        SharedPreferences.Editor editorEdit = this.b.edit();
        Object[] objArr2 = new Object[1];
        f(9 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), false, "\u0006\b\t\u0004\uffe7\b\ufff5\b\ufff9\u0007\b\ufff5", 12 - Color.argb(0, 0, 0, 0), ExpandableListView.getPackedPositionGroup(0L) + 205, objArr2);
        editorEdit.putString(((String) objArr2[0]).intern(), strC).commit();
        return true;
    }

    static void c() {
        a = -2108220215;
    }
}
