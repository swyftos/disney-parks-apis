package com.assaabloy.mobilekeys.api.internal;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class l<T extends Service> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int b;
    private static char[] c;
    private static int d;
    private int a = 99;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r7, byte r8, byte r9) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 4
            int r9 = r9 * 2
            int r9 = r9 + 1
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.l.$$a
            int r7 = r7 + 117
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r8
            goto L29
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r9) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r8]
            r6 = r0
            r0 = r8
            r8 = r3
            r3 = r6
        L29:
            int r7 = r7 + r8
            int r8 = r0 + 1
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.$$c(byte, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        b = 1;
        c = new char[]{31680, 31638, 31638, 31641, 31647};
    }

    private void d(T t, Notification notification) throws Throwable {
        int i;
        Intent intent = new Intent(t.getApplicationContext(), t.getClass());
        intent.setPackage(t.getPackageName());
        intent.setFlags(268435456);
        if (notification != null) {
            b = (d + 5) % 128;
            intent.putExtra(com.assaabloy.mobilekeys.api.ble.b.n.FOREGROUND_NOTIFICATION, notification);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            b = (d + 21) % 128;
            i = 1107296256;
        } else {
            i = 1073741824;
        }
        PendingIntent foregroundService = notification != null ? PendingIntent.getForegroundService(t, this.a, intent, i) : PendingIntent.getService(t, this.a, intent, i);
        Object[] objArr = new Object[1];
        e(false, "\u0001\u0001\u0001\u0001\u0001", new int[]{0, 5, 0, 0}, objArr);
        ((AlarmManager) t.getSystemService(((String) objArr[0]).intern())).set(2, SystemClock.elapsedRealtime() + 60000, foregroundService);
    }

    private static void e(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        long j;
        int i;
        int length;
        char[] cArr;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        com.e.b.s sVar = new com.e.b.s();
        int i2 = 0;
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = 2;
        int i10 = iArr[2];
        int i11 = 3;
        int i12 = iArr[3];
        char[] cArr2 = c;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            j = 0;
            int i13 = $11 + 47;
            $10 = i13 % 128;
            if (i13 % 2 != 0) {
                length = cArr2.length;
                cArr = new char[length];
            } else {
                length = cArr2.length;
                cArr = new char[length];
            }
            int i14 = 0;
            while (i14 < length) {
                int i15 = $11 + 83;
                int i16 = i2;
                $10 = i15 % 128;
                if (i15 % 2 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i14])};
                        Object objE = e.e(150973853);
                        if (objE == null) {
                            byte b2 = (byte) i11;
                            byte b3 = (byte) (b2 - 3);
                            objE = e.a(KeyEvent.normalizeMetaState(i16) + 1934, 20 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), -1365535612, false, $$c(b2, b3, b3), new Class[]{cls});
                        }
                        cArr[i14] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i14--;
                        i2 = i16;
                        bArr = bArr;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    byte[] bArr2 = bArr;
                    Object[] objArr3 = {Integer.valueOf(cArr2[i14])};
                    Object objE2 = e.e(150973853);
                    if (objE2 == null) {
                        byte b4 = (byte) 3;
                        byte b5 = (byte) (b4 - 3);
                        objE2 = e.a(1934 - Gravity.getAbsoluteGravity(i16, i16), 20 - Drawable.resolveOpacity(i16, i16), (char) ((-1) - (ExpandableListView.getPackedPositionForChild(i16, i16) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i16, i16) == 0L ? 0 : -1))), -1365535612, false, $$c(b4, b5, b5), new Class[]{cls});
                    }
                    cArr[i14] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i14++;
                    bArr = bArr2;
                    i2 = 0;
                }
                i11 = 3;
            }
            cArr2 = cArr;
        } else {
            j = 0;
        }
        byte[] bArr3 = bArr;
        char[] cArr3 = new char[i4];
        System.arraycopy(cArr2, i3, cArr3, 0, i4);
        if (bArr3 != null) {
            char[] cArr4 = new char[i4];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i17 = sVar.e;
                if (i17 >= i4) {
                    break;
                }
                if (bArr3[i17] == 1) {
                    char c3 = cArr3[i17];
                    Object[] objArr4 = new Object[i5];
                    objArr4[1] = Integer.valueOf(c2);
                    objArr4[0] = Integer.valueOf(c3);
                    Object objE3 = e.e(-755456832);
                    if (objE3 == null) {
                        byte b10 = (byte) 1;
                        byte b11 = (byte) (b10 - 1);
                        objE3 = e.a(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 1659, 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) ExpandableListView.getPackedPositionGroup(j), 1956421081, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                    }
                    cArr4[i17] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                } else {
                    Object[] objArr5 = {Integer.valueOf(cArr3[i17]), Integer.valueOf(c2)};
                    Object objE4 = e.e(511204739);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = e.a(TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1621, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19, (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), -1206098790, false, $$c(b12, b13, b13), new Class[]{cls, cls});
                    }
                    cArr4[i17] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr6 = {sVar, sVar};
                Object objE5 = e.e(-258857249);
                if (objE5 == null) {
                    objE5 = e.a(KeyEvent.normalizeMetaState(0) + 421, (ViewConfiguration.getWindowTouchSlop() >> 8) + 55, (char) ExpandableListView.getPackedPositionGroup(j), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
                i5 = 2;
            }
            cArr3 = cArr4;
        }
        if (i12 > 0) {
            char[] cArr5 = new char[i4];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i4);
            int i18 = i4 - i12;
            System.arraycopy(cArr5, 0, cArr3, i18, i12);
            System.arraycopy(cArr5, i12, cArr3, 0, i18);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i4];
            sVar.e = i;
            while (true) {
                int i19 = sVar.e;
                if (i19 >= i4) {
                    break;
                }
                cArr6[i19] = cArr3[(i4 - i19) - 1];
                sVar.e = i19 + 1;
            }
            cArr3 = cArr6;
        }
        if (i10 > 0) {
            sVar.e = 0;
            while (true) {
                int i20 = sVar.e;
                if (i20 >= i4) {
                    break;
                }
                cArr3[i20] = (char) (cArr3[i20] - iArr[2]);
                sVar.e = i20 + 1;
                $10 = ($11 + 67) % 128;
            }
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{88, -42, SeosApduFactory.INS_GET_DATA, 62};
        $$b = 202;
    }

    public final void b(T t, Notification notification) {
        int i = d + 17;
        b = i % 128;
        if (i % 2 != 0) {
            d(t, notification);
        } else {
            d(t, notification);
            int i2 = 99 / 0;
        }
    }

    public final void c(T t, Notification notification) {
        int i = d + 57;
        b = i % 128;
        if (i % 2 == 0) {
            d(t, notification);
            throw null;
        }
        d(t, notification);
        int i2 = b + 95;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }
}
