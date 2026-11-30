package com.assaabloy.seos.access.util;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.params.KeyParameter;

/* JADX INFO: loaded from: classes13.dex */
public class HotpMac {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10 = 0;
    private static int $11 = 0;
    private static final int HMAC_LENGTH = 20;
    private static final int LONG_BYTE_ARRAY_LENGTH = 8;
    private static char a;
    private static char b;
    private static char c;
    private static int d;
    private static char e;
    private static int g;
    private long counter;
    private final HMac hMac;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r6, int r7, byte r8) {
        /*
            int r7 = r7 * 2
            int r7 = 3 - r7
            int r6 = r6 * 3
            int r0 = r6 + 1
            byte[] r1 = com.assaabloy.seos.access.util.HotpMac.$$c
            int r8 = r8 * 2
            int r8 = 114 - r8
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L18
            r8 = r7
            r3 = r1
            r4 = r2
            r1 = r6
            goto L30
        L18:
            r3 = r2
        L19:
            int r7 = r7 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L26:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L30:
            int r7 = -r7
            int r7 = r7 + r1
            r1 = r8
            r8 = r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.util.HotpMac.$$e(byte, int, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        d = 0;
        g = 1;
        b = (char) 61203;
        c = (char) 18958;
        a = (char) 58466;
        e = (char) 19155;
    }

    public HotpMac(byte[] bArr, long j) {
        this.counter = j;
        HMac hMac = new HMac(new SHA1Digest());
        this.hMac = hMac;
        hMac.init(new KeyParameter(bArr));
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] b(int r30, int r31) {
        /*
            Method dump skipped, instruction units count: 2245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.util.HotpMac.b(int, int):java.lang.Object[]");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    private static void f(String str, int i, Object[] objArr) throws Throwable {
        Object charArray;
        int i2;
        int i3;
        int i4 = $10 + 45;
        int i5 = i4 % 128;
        $11 = i5;
        int i10 = 2;
        int i11 = 1;
        int i12 = 0;
        if (i4 % 2 == 0) {
            int i13 = 65 / 0;
            if (str != null) {
                $10 = (i5 + 25) % 128;
                charArray = str.toCharArray();
                $11 = ($10 + 1) % 128;
            } else {
                charArray = str;
            }
        } else if (str != null) {
            $10 = (i5 + 25) % 128;
            charArray = str.toCharArray();
            $11 = ($10 + 1) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = (char[]) charArray;
        k kVar = new k();
        char[] cArr2 = new char[cArr.length];
        kVar.c = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i14 = kVar.c;
            if (i14 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            int i15 = $11 + 117;
            $10 = i15 % 128;
            int i16 = 58224;
            if (i15 % i10 != 0) {
                cArr3[i12] = cArr[i14];
                cArr3[i12] = cArr[i14];
                i2 = i11;
            } else {
                cArr3[i12] = cArr[i14];
                cArr3[i11] = cArr[i14 + 1];
                i2 = i12;
            }
            while (i2 < 16) {
                char c2 = cArr3[i11];
                char c3 = cArr3[i12];
                int i17 = i11;
                int i18 = (c3 + i16) ^ ((c3 << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                int i19 = c3 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(e);
                    objArr2[i10] = Integer.valueOf(i19);
                    objArr2[i17] = Integer.valueOf(i18);
                    objArr2[i12] = Integer.valueOf(c2);
                    Object objE = e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        int maxKeyCode = 2001 - (KeyEvent.getMaxKeyCode() >> 16);
                        int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i12) + 19;
                        i3 = 36921;
                        char offsetAfter = (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i12) + 36921);
                        byte b2 = (byte) i12;
                        byte b3 = b2;
                        objE = e.a(maxKeyCode, offsetBefore, offsetAfter, -1173732311, false, $$e(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                    } else {
                        i3 = 36921;
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[i17] = cCharValue;
                    char c4 = cArr3[i12];
                    int i20 = (cCharValue + i16) ^ ((cCharValue << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                    int i21 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c);
                    objArr3[i10] = Integer.valueOf(i21);
                    objArr3[i17] = Integer.valueOf(i20);
                    objArr3[i12] = Integer.valueOf(c4);
                    Object objE2 = e.e(477003056);
                    if (objE2 == null) {
                        int i22 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2000;
                        int packedPositionChild = 18 - ExpandableListView.getPackedPositionChild(0L);
                        int i23 = i12;
                        char offsetBefore2 = (char) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i23) + i3);
                        byte b4 = (byte) i23;
                        byte b5 = b4;
                        objE2 = e.a(i22, packedPositionChild, offsetBefore2, -1173732311, false, $$e(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i16 -= 40503;
                    i2++;
                    i11 = i17;
                    i10 = i10;
                    i12 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i24 = i10;
            int i25 = i11;
            int i26 = kVar.c;
            cArr2[i26] = cArr3[0];
            cArr2[i26 + 1] = cArr3[i25];
            i10 = i24;
            Object[] objArr4 = new Object[i10];
            objArr4[i25] = kVar;
            objArr4[0] = kVar;
            Object objE3 = e.e(-295223994);
            if (objE3 == null) {
                objE3 = e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 873, View.getDefaultSize(0, 0) + 16, (char) (52122 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i11 = i25;
            i12 = 0;
        }
    }

    private static void h(short s, byte b2, byte b3, Object[] objArr) {
        int i = 4 - (b3 * 2);
        byte[] bArr = $$a;
        int i2 = (b2 * 2) + 99;
        int i3 = s * 4;
        byte[] bArr2 = new byte[1 - i3];
        int i4 = 0 - i3;
        int i5 = -1;
        if (bArr == null) {
            i++;
            i2 = i + (-i4);
        }
        while (true) {
            int i10 = i;
            int i11 = i2;
            i5++;
            bArr2[i5] = (byte) i11;
            if (i5 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i = i10 + 1;
                i2 = i11 + (-bArr[i10]);
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{94, 48, -70, SeosApduFactory.INS_SELECT_ADF};
        $$b = 213;
    }

    static void init$1() {
        $$c = new byte[]{80, -38, -61, -81};
        $$d = 124;
    }

    public byte[] calculateNextHmac() {
        d = (g + 31) % 128;
        byte[] bArr = new byte[20];
        this.hMac.reset();
        this.hMac.update(ByteBuffer.allocate(8).putLong(this.counter).array(), 0, 8);
        this.hMac.doFinal(bArr, 0);
        this.counter++;
        g = (d + 5) % 128;
        return bArr;
    }
}
