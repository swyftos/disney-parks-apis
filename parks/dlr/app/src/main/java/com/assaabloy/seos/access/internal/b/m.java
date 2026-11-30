package com.assaabloy.seos.access.internal.b;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class m implements o {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static long e;
    private static int g;
    private static int h;
    private static char i;
    private static int j;
    private final SymmetricKey a;
    private final byte[] b;
    private final SymmetricKey c;
    private final boolean d = true;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r5, int r6, int r7) {
        /*
            int r6 = r6 + 4
            byte[] r0 = com.assaabloy.seos.access.internal.b.m.$$c
            int r5 = r5 * 3
            int r1 = r5 + 1
            int r7 = r7 + 112
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L13
            r4 = r5
            r7 = r6
            r3 = r2
            goto L28
        L13:
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r5) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            int r7 = r7 + 1
            int r3 = r3 + 1
            r4 = r0[r7]
        L28:
            int r4 = -r4
            int r6 = r6 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.internal.b.m.$$e(short, int, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        g = 0;
        j = 1;
        e = -5063132714524906105L;
        h = -2098025578;
        i = (char) 28039;
    }

    m(SymmetricKey symmetricKey, SymmetricKey symmetricKey2, byte[] bArr) {
        this.c = symmetricKey;
        this.a = symmetricKey2;
        this.b = ArrayUtils.copy(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v33 */
    /* JADX WARN: Type inference failed for: r19v34 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] a(int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 2638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.internal.b.m.a(int, int):java.lang.Object[]");
    }

    static void init$0() {
        $$a = new byte[]{17, -77, 27, -122};
        $$b = 29;
    }

    static void init$1() {
        $$c = new byte[]{47, 108, 6, -120};
        $$d = 253;
    }

    private static void k(String str, char c, String str2, int i2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3 = $11 + 23;
        $10 = i3 % 128;
        int i4 = 2;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        char[] charArray2 = str3 != null ? str3.toCharArray() : str3;
        char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
        if (str != null) {
            charArray = str.toCharArray();
            $11 = ($10 + 73) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.h hVar = new com.e.b.h();
        int length = charArray2.length;
        char[] cArr2 = new char[length];
        int length2 = charArray3.length;
        char[] cArr3 = new char[length2];
        int i5 = 0;
        System.arraycopy(charArray2, 0, cArr2, 0, length);
        System.arraycopy(charArray3, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c);
        cArr3[2] = (char) (cArr3[2] + ((char) i2));
        int length3 = cArr.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(841 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 15 - (ExpandableListView.getPackedPositionForChild(i5, i5) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i5, i5) == 0L ? 0 : -1)), (char) (59309 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b = (byte) i5;
                    byte b2 = (byte) (b - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - Color.alpha(i5), (TypedValue.complexToFraction(i5, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i5, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18, (char) Color.green(i5), 1884845281, false, $$e(b, b2, (byte) (-b2)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                int i10 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i4] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(i10);
                objArr4[i5] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 2138;
                    int longPressTimeout = 20 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(i5);
                    byte b3 = (byte) i5;
                    byte b4 = (byte) (b3 - 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration, longPressTimeout, cNormalizeMetaState, -668933860, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i11 = cArr2[iIntValue2] * 32718;
                int i12 = i4;
                Object[] objArr5 = new Object[i12];
                objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                objArr5[i5] = Integer.valueOf(i11);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b5 = (byte) i5;
                    byte b10 = (byte) (b5 - 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - (ViewConfiguration.getFadingEdgeLength() >> 16), 21 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) ExpandableListView.getPackedPositionGroup(0L), 1325999519, false, $$e(b5, b10, (byte) (b10 & 9)), new Class[]{cls, cls});
                }
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c2 = hVar.e;
                cArr2[iIntValue2] = c2;
                int i13 = hVar.d;
                cArr4[i13] = (char) (((((long) (c2 ^ cArr[i13])) ^ (e ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) h) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) i) ^ (-5063132714524906105L)))));
                hVar.d = i13 + 1;
                i4 = i12;
                obj = null;
                i5 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        String str4 = new String(cArr4);
        $11 = ($10 + 85) % 128;
        objArr[0] = str4;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void l(short r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 2
            int r7 = r7 + 99
            byte[] r0 = com.assaabloy.seos.access.internal.b.m.$$a
            int r8 = r8 * 4
            int r8 = 1 - r8
            int r6 = r6 * 3
            int r6 = r6 + 4
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r7
            r7 = r8
            r4 = r2
            goto L29
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            r3 = r0[r6]
        L29:
            int r7 = r7 + r3
            int r6 = r6 + 1
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.internal.b.m.l(short, int, byte, java.lang.Object[]):void");
    }

    @Override // com.assaabloy.seos.access.internal.b.o
    public final byte[] b(byte[] bArr) {
        int i2 = j + 91;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            return this.c.encrypt(bArr, this.b, this.d);
        }
        this.c.encrypt(bArr, this.b, this.d);
        throw null;
    }

    @Override // com.assaabloy.seos.access.internal.b.o
    public final byte[] d(byte[] bArr) {
        int i2 = j + 95;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            return this.c.decrypt(bArr, this.b, this.d);
        }
        this.c.decrypt(bArr, this.b, this.d);
        throw null;
    }

    final byte[] e(byte[] bArr) {
        j = (g + 91) % 128;
        byte[] bArrCmac = this.a.cmac(bArr);
        j = (g + 55) % 128;
        return bArrCmac;
    }

    final SymmetricKey b() {
        int i2 = (g + 9) % 128;
        j = i2;
        SymmetricKey symmetricKey = this.c;
        int i3 = i2 + 117;
        g = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 75 / 0;
        }
        return symmetricKey;
    }

    final SymmetricKey d() {
        int i2 = j;
        int i3 = i2 + 91;
        g = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        SymmetricKey symmetricKey = this.a;
        g = (i2 + 99) % 128;
        return symmetricKey;
    }
}
