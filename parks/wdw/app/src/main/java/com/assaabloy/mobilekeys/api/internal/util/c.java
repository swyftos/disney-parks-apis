package com.assaabloy.mobilekeys.api.internal.util;

import android.graphics.Color;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.util.SeosConstants;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.j;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public final class c {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final byte[] a;
    private static long b;
    private static int c;
    private static int d;
    private static int e;
    private static int i;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, int r7, byte r8) {
        /*
            int r6 = r6 * 4
            int r6 = 1 - r6
            int r8 = r8 * 57
            int r8 = 122 - r8
            int r7 = r7 * 2
            int r7 = r7 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.util.c.$$a
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r8
            r3 = r2
            r8 = r7
            goto L2a
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L2a:
            int r4 = -r4
            int r7 = r7 + r4
            int r8 = r8 + 1
            r5 = r8
            r8 = r7
            r7 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.util.c.$$c(short, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        i = 1;
        c = 0;
        e = 1;
        b();
        Object[] objArr = new Object[1];
        f("矀驦갟븴샭튂\ue4bb\uf754ᤍ⬾㷗侌冥摜癳頩꫁볶캯텅", 60887 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr);
        a = HexUtils.toBytes(((String) objArr[0]).intern());
        d = (i + 63) % 128;
    }

    private static boolean a(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = a;
        if (length > bArr2.length) {
            e = (c + 9) % 128;
            if (Arrays.equals(bArr2, Arrays.copyOf(bArr, bArr2.length))) {
                int i2 = c + 51;
                e = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 80 / 0;
                }
                return true;
            }
        }
        return false;
    }

    public static ApduResult b(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(111);
        byteArrayOutputStream.write(bArr.length + 2);
        byteArrayOutputStream.write(132);
        byteArrayOutputStream.write(bArr.length);
        byteArrayOutputStream.write(bArr, 0, bArr.length);
        byteArrayOutputStream.write(StatusWord.NO_ERROR.toBytes(), 0, 2);
        ApduResult apduResult = new ApduResult(byteArrayOutputStream.toByteArray());
        int i2 = e + 41;
        c = i2 % 128;
        if (i2 % 2 == 0) {
            return apduResult;
        }
        throw null;
    }

    public static boolean c(byte[] bArr) {
        e = (c + 99) % 128;
        if (Arrays.equals(SeosConstants.getSeosAppletAid(), bArr)) {
            return true;
        }
        e = (c + 119) % 128;
        if (a(bArr)) {
            return true;
        }
        c = (e + 5) % 128;
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0138  */
    /* JADX WARN: Code duplicated, block: B:33:0x0139  */
    private static void f(String str, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        char[] charArray = str != null ? str.toCharArray() : str;
        j jVar = new j();
        jVar.c = i2;
        int length = charArray.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        while (true) {
            int i4 = jVar.d;
            if (i4 >= charArray.length) {
                break;
            }
            $11 = ($10 + 37) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(charArray[i4]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    byte b2 = (byte) 0;
                    i3 = -1500649909;
                    byte b3 = b2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1236 - Color.blue(0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 19, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 699471353, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i3 = -1500649909;
                }
                jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (b ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19, (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 8784), 15327058, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                $11 = ($10 + 105) % 128;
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
        char[] cArr = new char[length];
        jVar.d = 0;
        while (true) {
            int i5 = jVar.d;
            if (i5 >= charArray.length) {
                objArr[0] = new String(cArr);
                return;
            }
            cArr[i5] = (char) jArr[i5];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                byte b10 = (byte) 0;
                byte b11 = b10;
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), Color.green(0) + 19, (char) ((ViewConfiguration.getTouchSlop() >> 8) + 8784), 15327058, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
    }

    static void init$0() {
        $$a = new byte[]{88, 25, -75, 98};
        $$b = 246;
    }

    static void b() {
        b = 4709492245823553620L;
    }
}
