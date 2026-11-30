package com.assaabloy.seos.c;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes13.dex */
public final class n {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    public static final n b;
    private static final /* synthetic */ n[] c;
    public static final n d;
    private static int e;
    private static int f;
    private static int i;
    private static int j;

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, short r7, byte r8) {
        /*
            int r8 = r8 * 2
            int r8 = r8 + 4
            byte[] r0 = com.assaabloy.seos.c.n.$$a
            int r7 = r7 * 2
            int r7 = r7 + 102
            int r6 = r6 * 2
            int r1 = 1 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L1a
            r7 = r6
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2e
        L1a:
            r3 = r2
        L1b:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L28:
            r3 = r0[r8]
            r5 = r0
            r0 = r8
            r8 = r3
            r3 = r5
        L2e:
            int r8 = -r8
            int r7 = r7 + r8
            int r8 = r0 + 1
            r0 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.n.$$c(byte, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        j = 1;
        e = 0;
        f = 1;
        d();
        Object[] objArr = new Object[1];
        g(Color.blue(0) + 5, true, "\ufff7\n\u0004\u0005\ufff9\n\ufff9", 7 - ExpandableListView.getPackedPositionType(0L), 201 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr);
        b = new n(((String) objArr[0]).intern(), 0);
        Object[] objArr2 = new Object[1];
        g(3 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), false, "\b\b\ufff8\u0004\u0003\t\ufff6\ufff8\t\u0001\ufffa", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 10, TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 203, objArr2);
        d = new n(((String) objArr2[0]).intern(), 1);
        c = e();
        int i2 = j + 37;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private n(String str, int i2) {
        super(str, i2);
    }

    static void d() {
        a = -2108220376;
    }

    private static /* synthetic */ n[] e() {
        n[] nVarArr;
        int i2 = f + 23;
        int i3 = i2 % 128;
        e = i3;
        if (i2 % 2 != 0) {
            nVarArr = new n[2];
            nVarArr[0] = b;
            nVarArr[0] = d;
        } else {
            nVarArr = new n[]{b, d};
        }
        f = (i3 + 85) % 128;
        return nVarArr;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0164  */
    /* JADX WARN: Code duplicated, block: B:39:0x0165  */
    private static void g(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        int i5;
        Throwable cause;
        char c2;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr = new char[i3];
        int i10 = 0;
        mVar.d = 0;
        while (true) {
            int i11 = mVar.d;
            if (i11 >= i3) {
                break;
            }
            char c3 = charArray[i11];
            mVar.e = c3;
            char c4 = (char) (i4 + c3);
            cArr[i11] = c4;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(a);
                objArr2[i10] = Integer.valueOf(c4);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i10) + 1275;
                    int i12 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19;
                    char capsMode = (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i10, i10);
                    c2 = 3;
                    byte b2 = $$a[3];
                    byte b3 = b2;
                    String str$$c = $$c(b2, b3, b3);
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i12, capsMode, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    c2 = 3;
                }
                cArr[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i10] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE2 == null) {
                    int i13 = i10;
                    int deadChar = KeyEvent.getDeadChar(i13, i13) + 1161;
                    int scrollDefaultDelay = 19 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    char longPressTimeout = (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 4786);
                    byte b4 = $$a[c2];
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, scrollDefaultDelay, longPressTimeout, -1425669691, false, $$c(b5, (byte) (b5 + 1), b4), new Class[]{Object.class, Object.class});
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
        if (i2 > 0) {
            $10 = ($11 + 105) % 128;
            mVar.c = i2;
            char[] cArr2 = new char[i3];
            i5 = 0;
            System.arraycopy(cArr, 0, cArr2, 0, i3);
            int i14 = mVar.c;
            System.arraycopy(cArr2, 0, cArr, i3 - i14, i14);
            int i15 = mVar.c;
            System.arraycopy(cArr2, i15, cArr, 0, i3 - i15);
        } else {
            i5 = 0;
        }
        if (z) {
            char[] cArr3 = new char[i3];
            mVar.d = i5;
            while (true) {
                int i16 = mVar.d;
                if (i16 >= i3) {
                    break;
                }
                cArr3[i16] = cArr[(i3 - i16) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1161;
                    int absoluteGravity = 19 - Gravity.getAbsoluteGravity(0, 0);
                    char jumpTapTimeout = (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 4786);
                    byte b10 = $$a[3];
                    byte b11 = b10;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, absoluteGravity, jumpTapTimeout, -1425669691, false, $$c(b11, (byte) (b11 + 1), b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr = cArr3;
        }
        String str2 = new String(cArr);
        $11 = ($10 + 35) % 128;
        objArr[0] = str2;
    }

    static void init$0() {
        $$a = new byte[]{78, 118, -102, 0};
        $$b = 105;
    }

    public static n valueOf(String str) {
        int i2 = e + 91;
        f = i2 % 128;
        int i3 = i2 % 2;
        n nVar = (n) Enum.valueOf(n.class, str);
        if (i3 == 0) {
            int i4 = 27 / 0;
        }
        f = (e + 33) % 128;
        return nVar;
    }

    public static n[] values() throws CloneNotSupportedException {
        int i2 = f + 39;
        e = i2 % 128;
        if (i2 % 2 == 0) {
            return (n[]) c.clone();
        }
        c.clone();
        throw null;
    }
}
