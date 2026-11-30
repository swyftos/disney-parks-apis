package com.assaabloy.mobilekeys.api.internal.q;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
class t {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger a;
    private static int b;
    private static int c;
    private static int d;
    private static int e;
    private static int f;

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, byte r7, byte r8) {
        /*
            int r7 = r7 + 4
            int r6 = r6 * 4
            int r0 = 1 - r6
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.q.t.$$a
            int r8 = r8 * 2
            int r8 = r8 + 102
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L17
            r3 = r1
            r4 = r2
            r1 = r7
            goto L31
        L17:
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r2
        L1b:
            byte r4 = (byte) r7
            int r8 = r8 + 1
            r0[r3] = r4
            if (r3 != r6) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L28:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L31:
            int r8 = -r8
            int r7 = r7 + r8
            r8 = r1
            r1 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.t.$$c(short, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        f = 1;
        c = 0;
        e = 1;
        d();
        Intrinsics.checkNotNullParameter(t.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {t.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(704 - View.getDefaultSize(0, 0), 41 - ExpandableListView.getPackedPositionChild(0L), (char) (4771 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), -1006623861, false, "b", new Class[]{Class.class});
            }
            a = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            d = (f + 35) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private t() {
    }

    public static boolean c(b bVar, b bVar2, SharedPreferences sharedPreferences) throws Throwable {
        Log4KeysLogger log4KeysLogger = a;
        Object[] objArr = new Object[1];
        g(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 9, true, "\u000e\t\u0014\u0001\u0012\u0007\t￭\u001d\u001b\uffc0\u000f\u0014\uffc0\u001d\u001b\uffc0\r\u000f\u0012\u0006\uffc0\u0005\u0007\u0001\u0012\u000f\u0014\u0013\uffc0\u0007", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 31, 151 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), bVar.getClass().getSimpleName(), bVar2.getClass().getSimpleName());
        Object[] objArr2 = new Object[1];
        g(3 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), true, "\uffe7\u000f\u0001�\u000f�\u0005\b\uffdd\u0015\u0001", Color.rgb(0, 0, 0) + 16777227, View.getDefaultSize(0, 0) + 155, objArr2);
        String string = sharedPreferences.getString(((String) objArr2[0]).intern(), null);
        Object[] objArr3 = new Object[1];
        g(6 - View.getDefaultSize(0, 0), true, "\f\u0006\ufff8\uffff￼\ufff9\u0006\u0000\ufff8\u0007\u0006", Color.green(0) + 11, KeyEvent.getDeadChar(0, 0) + 164, objArr3);
        String string2 = sharedPreferences.getString(((String) objArr3[0]).intern(), null);
        e.c cVar = e.c.d;
        Object[] objArr4 = new Object[1];
        g(6 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), false, "\u0003￤\u0005\u0004\ufff9\ufffb\t￼\uffff\u0002\ufffb\t\u000f\t\n\ufffb", 16 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), 161 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr4);
        e eVarA = bVar2.a(bVar.e(new e(string2, cVar, sharedPreferences.getString(((String) objArr4[0]).intern(), null), cVar, string)), string);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Object[] objArr5 = new Object[1];
        g(View.MeasureSpec.getSize(0) + 6, true, "\f\u0006\ufff8\uffff￼\ufff9\u0006\u0000\ufff8\u0007\u0006", 10 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), View.combineMeasuredStates(0, 0) + 164, objArr5);
        editorEdit.putString(((String) objArr5[0]).intern(), eVarA.c(cVar));
        Object[] objArr6 = new Object[1];
        g(7 - (ViewConfiguration.getKeyRepeatDelay() >> 16), false, "\u0003￤\u0005\u0004\ufff9\ufffb\t￼\uffff\u0002\ufffb\t\u000f\t\n\ufffb", 16 - Color.alpha(0), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 162, objArr6);
        editorEdit.putString(((String) objArr6[0]).intern(), eVarA.a(cVar));
        Object[] objArr7 = new Object[1];
        g(3 - ImageFormat.getBitsPerPixel(0), true, "\uffe7\u000f\u0001�\u000f�\u0005\b\uffdd\u0015\u0001", 11 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 156 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr7);
        editorEdit.putString(((String) objArr7[0]).intern(), (String) e.b(-1351764305, new Object[]{eVarA}, (int) Runtime.getRuntime().freeMemory(), new Random().nextInt(), (int) Runtime.getRuntime().totalMemory(), Process.myUid(), 1351764305));
        Object[] objArr8 = new Object[1];
        g(1 - View.resolveSize(0, 0), true, "\r\u000f\ufffb￡�\u0004\uffff\u0006\u0006\ufff7\b", 11 - (ViewConfiguration.getJumpTapTimeout() >> 16), 161 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr8);
        String string3 = sharedPreferences.getString(((String) objArr8[0]).intern(), null);
        if (string3 != null) {
            Object[] objArr9 = new Object[1];
            g((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1, false, "\ufffb�\u000f\n\ufff9\b\b\u0001\u0006\uffff￣�\u0011￦\u0007\u0006", Color.argb(0, 0, 0, 0) + 16, 159 - (ViewConfiguration.getTapTimeout() >> 16), objArr9);
            String string4 = sharedPreferences.getString(((String) objArr9[0]).intern(), null);
            e.c cVar2 = e.c.a;
            e eVarD = bVar2.d(bVar.c(new e(string3, cVar2, string4, cVar2, string)), string);
            Object[] objArr10 = new Object[1];
            g((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), true, "\r\u000f\ufffb￡�\u0004\uffff\u0006\u0006\ufff7\b", Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 12, 162 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr10);
            editorEdit.putString(((String) objArr10[0]).intern(), (String) e.b(1436003024, new Object[]{eVarD}, (int) Process.getElapsedCpuTime(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority(), new Random().nextInt(), -1436003023));
            Object[] objArr11 = new Object[1];
            g(2 - (ViewConfiguration.getLongPressTimeout() >> 16), false, "\ufffb�\u000f\n\ufff9\b\b\u0001\u0006\uffff￣�\u0011￦\u0007\u0006", (Process.myTid() >> 22) + 16, 159 - View.resolveSizeAndState(0, 0, 0), objArr11);
            editorEdit.putString(((String) objArr11[0]).intern(), (String) e.b(1860699291, new Object[]{eVarD}, (int) Thread.currentThread().getId(), (int) Runtime.getRuntime().freeMemory(), (int) Thread.currentThread().getId(), new Random().nextInt(), -1860699287));
            c = (e + 71) % 128;
        }
        boolean zCommit = editorEdit.commit();
        bVar.c();
        return zCommit;
    }

    static void d() {
        b = -2108220257;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0191  */
    /* JADX WARN: Code duplicated, block: B:46:0x0192  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    private static void g(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        Object charArray;
        int i4;
        char[] cArr;
        Throwable cause;
        char c2;
        int i5 = $10 + 77;
        $11 = i5 % 128;
        int i10 = 0;
        if (i5 % 2 == 0) {
            int i11 = 78 / 0;
            if (str != null) {
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
        } else if (str != null) {
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr2 = (char[]) charArray;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr3 = new char[i2];
        mVar.d = 0;
        while (true) {
            int i12 = mVar.d;
            if (i12 >= i2) {
                break;
            }
            $10 = ($11 + 63) % 128;
            char c3 = cArr2[i12];
            mVar.e = c3;
            char c4 = (char) (i3 + c3);
            cArr3[i12] = c4;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(b);
                objArr2[i10] = Integer.valueOf(c4);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int iIndexOf = 1274 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i10, i10);
                    int defaultSize = View.getDefaultSize(i10, i10) + 19;
                    char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i10));
                    c2 = 3;
                    byte b2 = $$a[3];
                    byte b3 = (byte) (b2 - 1);
                    byte b4 = (byte) (-b2);
                    String str$$c = $$c(b3, b4, (byte) (b4 + 1));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, defaultSize, cIndexOf, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    c2 = 3;
                }
                cArr3[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i10] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE2 == null) {
                    int iGreen = Color.green(i10) + 1161;
                    int i13 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 18;
                    int i14 = i10;
                    char cResolveOpacity = (char) (4786 - Drawable.resolveOpacity(i14, i14));
                    byte b5 = $$a[c2];
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iGreen, i13, cResolveOpacity, -1425669691, false, $$c((byte) (b5 - 1), (byte) (-b5), b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i10 = 0;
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
        if (i > 0) {
            mVar.c = i;
            char[] cArr4 = new char[i2];
            System.arraycopy(cArr3, 0, cArr4, 0, i2);
            int i15 = mVar.c;
            System.arraycopy(cArr4, 0, cArr3, i2 - i15, i15);
            int i16 = mVar.c;
            System.arraycopy(cArr4, i16, cArr3, 0, i2 - i16);
        }
        if (z) {
            int i17 = $10 + 85;
            $11 = i17 % 128;
            if (i17 % 2 == 0) {
                cArr = new char[i2];
                i4 = 0;
            } else {
                i4 = 0;
                cArr = new char[i2];
            }
            mVar.d = i4;
            while (true) {
                int i18 = mVar.d;
                if (i18 >= i2) {
                    break;
                }
                cArr[i18] = cArr3[(i2 - i18) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    int mode = 1161 - View.MeasureSpec.getMode(0);
                    int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 19;
                    char cArgb = (char) (Color.argb(0, 0, 0, 0) + 4786);
                    byte b10 = $$a[3];
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(mode, packedPositionGroup, cArgb, -1425669691, false, $$c((byte) (b10 - 1), (byte) (-b10), b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr3 = cArr;
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{52, 17, -59, 1};
        $$b = 248;
    }
}
