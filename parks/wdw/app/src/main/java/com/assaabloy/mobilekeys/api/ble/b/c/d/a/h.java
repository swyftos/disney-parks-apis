package com.assaabloy.mobilekeys.api.ble.b.c.d.a;

import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public final class h {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long b;
    private static int d;
    private static int e;

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, int r7, byte r8) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 1
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.c.d.a.h.$$a
            int r6 = r6 * 2
            int r6 = r6 + 4
            int r7 = r7 * 57
            int r7 = r7 + 65
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r7
            r3 = r2
            r7 = r6
            goto L2d
        L17:
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r2
        L1b:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L28:
            r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r5
        L2d:
            int r4 = -r4
            int r6 = r6 + 1
            int r7 = r7 + r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.a.h.$$c(int, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        e = 1;
        b = 8646337527090516567L;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0157  */
    /* JADX WARN: Code duplicated, block: B:37:0x0158  */
    private static void a(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        float f;
        int i2;
        int i3 = $10;
        $11 = (i3 + 115) % 128;
        if (str != null) {
            int i4 = i3 + 73;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                charArray = str.toCharArray();
                int i5 = 92 / 0;
            } else {
                charArray = str.toCharArray();
            }
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        $11 = ($10 + 43) % 128;
        while (true) {
            int i10 = jVar.d;
            if (i10 >= cArr.length) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[i10]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    f = 0.0f;
                    byte b2 = (byte) 0;
                    i2 = -1500649909;
                    byte b3 = (byte) (b2 + 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1236, 18 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) ('0' - AndroidCharacter.getMirror('0')), 699471353, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    f = 0.0f;
                    i2 = -1500649909;
                }
                jArr[i10] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (b ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 20 - (AudioTrack.getMaxVolume() > f ? 1 : (AudioTrack.getMaxVolume() == f ? 0 : -1)), (char) (8783 - ImageFormat.getBitsPerPixel(0)), 15327058, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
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
        char[] cArr2 = new char[length];
        jVar.d = 0;
        while (true) {
            int i11 = jVar.d;
            if (i11 >= cArr.length) {
                objArr[0] = new String(cArr2);
                return;
            }
            cArr2[i11] = (char) jArr[i11];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                byte b10 = (byte) 0;
                byte b11 = b10;
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (KeyEvent.getMaxKeyCode() >> 16) + 19, (char) (8784 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), 15327058, false, $$c(b10, b11, b11), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
    }

    public static b d(byte[] bArr, int i, int i2) throws Throwable {
        int i3;
        if (i2 <= 0) {
            e = (d + 87) % 128;
            return null;
        }
        int i4 = i + 1;
        byte b2 = bArr[i];
        if ((b2 & 128) != 0) {
            i3 = b2 & 127;
            if (i3 == 127) {
                StringBuilder sb = new StringBuilder();
                Object[] objArr = new Object[1];
                a("旋涅甦糘䑊俦垐彽⚾⹒ㇿ㤡Čࢮ၈ᯀ\ue332", 2154 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr);
                sb.append(((String) objArr[0]).intern());
                sb.append((int) b2);
                throw new j(sb.toString());
            }
        } else {
            i3 = (b2 & (-16)) >>> 4;
            int iMin = b2 & 15;
            if (iMin != 15) {
                int i5 = e + 105;
                int i10 = i5 % 128;
                d = i10;
                if (i5 % 2 == 0 ? i3 == 1 : i3 == 1) {
                    int i11 = i10 + 63;
                    e = i11 % 128;
                    iMin = Math.min(iMin, i11 % 2 == 0 ? i2 / 0 : i2 - 1);
                }
                return new b(i3, i4, iMin, i2 - 1);
            }
        }
        if (i2 < 2) {
            return null;
        }
        int i12 = i + 2;
        int iMin2 = bArr[i4] & 255;
        if (iMin2 != 255) {
            if (i3 == 1) {
                iMin2 = Math.min(iMin2, i2 - 2);
                d = (e + 79) % 128;
            }
            return new b(i3, i12, iMin2, i2 - 2);
        }
        StringBuilder sb2 = new StringBuilder();
        Object[] objArr2 = new Object[1];
        a("旋\ue963糪쁎埒\udb20⺼뉋ƞ铤ᡠ濆\uf37a䚤쨾妄괆ゕ螬\u0b7d黗\ue24d熭앻", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 35984, objArr2);
        sb2.append(((String) objArr2[0]).intern());
        sb2.append(iMin2);
        throw new j(sb2.toString());
    }

    static void init$0() {
        $$a = new byte[]{24, -42, 58, -116};
        $$b = 126;
    }
}
