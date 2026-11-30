package com.assaabloy.seos.c;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.UUID;

/* JADX INFO: loaded from: classes13.dex */
public final class f extends IllegalStateException {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int e;

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, int r7, short r8) {
        /*
            byte[] r0 = com.assaabloy.seos.c.f.$$a
            int r8 = r8 * 2
            int r8 = 1 - r8
            int r6 = r6 * 4
            int r6 = 3 - r6
            int r7 = r7 * 2
            int r7 = 104 - r7
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r7 = r6
            r4 = r8
            r3 = r2
            goto L2c
        L17:
            r3 = r2
        L18:
            int r6 = r6 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L27:
            r4 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r5
        L2c:
            int r4 = -r4
            int r6 = r6 + r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.f.$$c(int, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        e = -2108220237;
    }

    public f(j jVar) throws Throwable {
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        a(5 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), false, "\u0003\u0010\u0006\u000e\u0007ￂ\ufff5\u0007\u0015\u0015\u000b\u0011\u0010ￂ\n", 15 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), View.combineMeasuredStates(0, 0) + 121, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(((UUID) j.a(-325173404, (int) Process.getElapsedCpuTime(), Process.myUid(), (int) Runtime.getRuntime().freeMemory(), Thread.currentThread().getPriority(), 325173404, new Object[]{jVar})).toString());
        Object[] objArr2 = new Object[1];
        a(19 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), true, "\u0007\b\u0016\u0012\u000f\u0006ￒ\u0007\f\u000f\u0004\u0019ￃ\u0017\u0012\u0011ￃ\u0016\fￃ", TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 20, (KeyEvent.getMaxKeyCode() >> 16) + 120, objArr2);
        sb.append(((String) objArr2[0]).intern());
        super(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0167  */
    /* JADX WARN: Code duplicated, block: B:38:0x0168  */
    private static void a(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        int i4;
        $11 = ($10 + 7) % 128;
        if (str != null) {
            charArray = str.toCharArray();
            $10 = ($11 + 57) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr2 = new char[i2];
        mVar.d = 0;
        while (true) {
            int i5 = mVar.d;
            if (i5 >= i2) {
                break;
            }
            char c = cArr[i5];
            mVar.e = c;
            char c2 = (char) (i3 + c);
            cArr2[i5] = c2;
            try {
                Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(e)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 1274;
                    int i10 = 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    char cRed = (char) Color.red(0);
                    byte b = (byte) 0;
                    i4 = 224540892;
                    byte b2 = (byte) (b + 1);
                    String str$$c = $$c(b, b2, (byte) (b2 - 1));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration, i10, cRed, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    i4 = 224540892;
                }
                cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1161, View.getDefaultSize(0, 0) + 19, (char) (4787 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), -1425669691, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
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
        if (i > 0) {
            mVar.c = i;
            char[] cArr3 = new char[i2];
            System.arraycopy(cArr2, 0, cArr3, 0, i2);
            int i11 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i2 - i11, i11);
            int i12 = mVar.c;
            System.arraycopy(cArr3, i12, cArr2, 0, i2 - i12);
        }
        if (z) {
            $11 = ($10 + 85) % 128;
            char[] cArr4 = new char[i2];
            mVar.d = 0;
            while (true) {
                int i13 = mVar.d;
                if (i13 >= i2) {
                    break;
                }
                cArr4[i13] = cArr2[(i2 - i13) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1162, 20 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (Color.argb(0, 0, 0, 0) + 4786), -1425669691, false, $$c(b5, b10, b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr2 = cArr4;
        }
        String str2 = new String(cArr2);
        $11 = ($10 + 51) % 128;
        objArr[0] = str2;
    }

    static void init$0() {
        $$a = new byte[]{118, -75, 17, 63};
        $$b = 155;
    }
}
