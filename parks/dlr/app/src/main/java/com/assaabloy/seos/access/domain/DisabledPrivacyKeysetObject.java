package com.assaabloy.seos.access.domain;

import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.e.b.n;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class DisabledPrivacyKeysetObject extends PlainPrivacyKeysetObject {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static int[] c;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(byte r7, byte r8, short r9) {
        /*
            int r9 = r9 * 4
            int r9 = r9 + 1
            byte[] r0 = com.assaabloy.seos.access.domain.DisabledPrivacyKeysetObject.$$c
            int r7 = 68 - r7
            int r8 = r8 + 4
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L14
            r7 = r9
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2a
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            int r8 = r8 + 1
            r1[r3] = r5
            if (r4 != r9) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            r3 = r0[r8]
            r6 = r0
            r0 = r8
            r8 = r3
            r3 = r6
        L2a:
            int r8 = -r8
            int r7 = r7 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.DisabledPrivacyKeysetObject.$$g(byte, byte, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        b = 0;
        a = 1;
        c = new int[]{371119471, -1000447655, 699586199, -1289733217, -1486189627, 1521615042, 899419755, 1704014075, 1201634059, 2116668639, 1760324720, 1217383128, 745915934, -201751773, 2083733991, -38800666, -9473169, -281809336};
    }

    public DisabledPrivacyKeysetObject(KeyNumber keyNumber, PrivacyKeysetFlags privacyKeysetFlags) {
        super(keyNumber, privacyKeysetFlags, new byte[16], new byte[16]);
        if (privacyKeysetFlags.isPrivacyEnabled()) {
            throw new IllegalArgumentException("Disabled privacy key used with keyFlags where privacy is not disabled");
        }
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] a(android.content.Context r33, int r34, int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 2256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.DisabledPrivacyKeysetObject.a(android.content.Context, int, int, int):java.lang.Object[]");
    }

    private static void h(int[] iArr, int i, Object[] objArr) throws Throwable {
        char[] cArr;
        int i2;
        int length;
        int[] iArr2;
        int i3;
        n nVar = new n();
        char[] cArr2 = new char[4];
        int i4 = 2;
        char[] cArr3 = new char[iArr.length * 2];
        int[] iArr3 = c;
        Class cls = Integer.TYPE;
        int i5 = 16;
        int i10 = 0;
        if (iArr3 != null) {
            int i11 = $10 + 75;
            $11 = i11 % 128;
            if (i11 % 2 == 0) {
                length = iArr3.length;
                iArr2 = new int[length];
                i3 = 1;
            } else {
                length = iArr3.length;
                iArr2 = new int[length];
                i3 = 0;
            }
            while (i3 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr3[i3])};
                    Object objE = e.e(451735595);
                    if (objE == null) {
                        byte b2 = (byte) i10;
                        byte b3 = (byte) (b2 - 1);
                        objE = e.a(2217 - ((Process.getThreadPriority(i10) + 20) >> 6), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 19, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), -1131886286, false, $$g(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                    }
                    iArr2[i3] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i3++;
                    i4 = i4;
                    i5 = i5;
                    i10 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            iArr3 = iArr2;
        }
        int i12 = i4;
        int i13 = i5;
        int i14 = 1;
        int length2 = iArr3.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = c;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i15 = 0;
            while (i15 < length3) {
                $10 = ($11 + 87) % 128;
                Object[] objArr3 = {Integer.valueOf(iArr5[i15])};
                Object objE2 = e.e(451735595);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = (byte) (b4 - 1);
                    objE2 = e.a((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 2217, ((byte) KeyEvent.getModifierMetaStateMask()) + SeosApduFactory.INS_CORE_ADMINISTRATION, (char) KeyEvent.getDeadChar(0, 0), -1131886286, false, $$g(b4, b5, (byte) (b5 + 1)), new Class[]{cls});
                }
                iArr6[i15] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i15++;
                cArr2 = cArr2;
            }
            cArr = cArr2;
            $11 = ($10 + 125) % 128;
            iArr5 = iArr6;
        } else {
            cArr = cArr2;
        }
        char c2 = 0;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i16 = nVar.d;
            if (i16 >= iArr.length) {
                String str = new String(cArr3, 0, i);
                $11 = ($10 + 3) % 128;
                objArr[0] = str;
                return;
            }
            int i17 = iArr[i16];
            char c3 = (char) (i17 >> 16);
            cArr[c2] = c3;
            char c4 = (char) i17;
            cArr[i14] = c4;
            char c5 = (char) (iArr[i16 + 1] >> 16);
            cArr[i12] = c5;
            char c10 = (char) iArr[i16 + 1];
            cArr[3] = c10;
            nVar.e = (c3 << 16) + c4;
            nVar.b = (c5 << 16) + c10;
            n.a(iArr4);
            int i18 = 0;
            while (i18 < i13) {
                int i19 = nVar.e ^ iArr4[i18];
                nVar.e = i19;
                int iD = n.d(i19);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[i12] = nVar;
                objArr4[i14] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = e.e(92779548);
                if (objE3 == null) {
                    int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 1199;
                    int i20 = 18 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    char size = (char) View.MeasureSpec.getSize(0);
                    byte b10 = (byte) ($$f & 11);
                    byte b11 = (byte) (b10 - 3);
                    objE3 = e.a(iResolveOpacity, i20, size, -1545368315, false, $$g(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i18++;
                i13 = 16;
            }
            int i21 = nVar.e;
            int i22 = nVar.b;
            nVar.e = i22;
            nVar.b = i21;
            i13 = 16;
            int i23 = i21 ^ iArr4[16];
            nVar.b = i23;
            int i24 = i22 ^ iArr4[17];
            nVar.e = i24;
            cArr[0] = (char) (i24 >>> 16);
            cArr[i14] = (char) i24;
            cArr[i12] = (char) (i23 >>> 16);
            cArr[3] = (char) i23;
            n.a(iArr4);
            int i25 = nVar.d;
            cArr3[i25 * 2] = cArr[0];
            cArr3[(i25 * 2) + 1] = cArr[i14];
            cArr3[(i25 * 2) + 2] = cArr[i12];
            cArr3[(i25 * 2) + 3] = cArr[3];
            int i26 = i12;
            Object[] objArr5 = new Object[i26];
            objArr5[i14] = nVar;
            objArr5[0] = nVar;
            Object objE4 = e.e(1813404730);
            if (objE4 == null) {
                i2 = i14;
                byte b12 = (byte) i2;
                byte b13 = (byte) (-b12);
                objE4 = e.a(1199 - KeyEvent.getDeadChar(0, 0), 18 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), -898472669, false, $$g(b12, b13, (byte) (b13 + 1)), new Class[]{Object.class, Object.class});
            } else {
                i2 = i14;
            }
            ((Method) objE4).invoke(null, objArr5);
            i12 = i26;
            i14 = i2;
            c2 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void i(short r5, short r6, short r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 2
            int r5 = 3 - r5
            int r6 = r6 + 98
            byte[] r0 = com.assaabloy.seos.access.domain.DisabledPrivacyKeysetObject.$$a
            int r7 = r7 * 2
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r6 = r5
            r3 = r7
            r4 = r2
            goto L2c
        L15:
            r3 = r6
            r6 = r5
            r5 = r3
            r3 = r2
        L19:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r6 = r6 + 1
            int r4 = r3 + 1
            if (r3 != r7) goto L2a
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L2a:
            r3 = r0[r6]
        L2c:
            int r3 = -r3
            int r5 = r5 + r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.DisabledPrivacyKeysetObject.i(short, short, short, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{70, 124, 70, 66};
        $$b = 179;
    }

    static void init$1() {
        $$c = new byte[]{69, 70, -33, -102};
        $$f = 214;
    }
}
