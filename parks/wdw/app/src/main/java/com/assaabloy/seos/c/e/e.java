package com.assaabloy.seos.c.e;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.security.crypto.MasterKey;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.c.d.b;
import com.assaabloy.seos.c.j.m;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public final class e implements a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] a;
    private static char c;
    private static int d;
    private static int e;

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0020
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r5, short r6, short r7) {
        /*
            int r7 = r7 * 3
            int r0 = r7 + 1
            byte[] r1 = com.assaabloy.seos.c.e.e.$$a
            int r6 = r6 * 2
            int r6 = 4 - r6
            int r5 = 70 - r5
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r4 = r7
            r3 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r7) goto L20
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L20:
            r4 = r1[r6]
            int r3 = r3 + 1
        L24:
            int r5 = r5 + r4
            int r6 = r6 + 1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.e.e.$$c(int, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        e = 0;
        d = 1;
        a = new char[]{62899, 62938, 62943, 62930, 62883, 62972, 62900, 62947, 62966, 62971, 62945, 62911, 62961, 62951, 62955, 62902, 62949, 62903, 62960, 62964, 62973, 62967, 62944, 62965, 62974, 62954, 62915, 62901, 62898, 62950, 62970, 62918, 62975, 62934, 62935, 62962};
        c = (char) 49167;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        if (r5 == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        com.assaabloy.seos.c.e.e.d = (r1 + 113) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
    
        return com.assaabloy.seos.c.j.m.b(65536);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        r0 = new java.lang.Object[1];
        f((byte) (63 - android.graphics.drawable.Drawable.resolveOpacity(0, 0)), 22 - android.text.TextUtils.lastIndexOf(com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING, '0'), " \u000f\u000e\u0007\u0015\u0016\t\u0014\u0001\u0003\u0018\u0006\u0017\u001e㘳㘳\u0001\u0011\u0006\u0012\u0006\u0002㗩", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0072, code lost:
    
        return com.assaabloy.seos.c.j.m.c(((java.lang.String) r0[0]).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (r3 != 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r3 != 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        r3 = com.assaabloy.seos.c.j.m.b(java.lang.Integer.valueOf(r3));
        com.assaabloy.seos.c.e.e.e = (com.assaabloy.seos.c.e.e.d + 19) % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.assaabloy.seos.c.j.m<java.lang.String, java.lang.Integer> a(byte[] r3, int r4, boolean r5) throws java.lang.Throwable {
        /*
            int r0 = com.assaabloy.seos.c.e.e.d
            int r0 = r0 + 109
            int r1 = r0 % 128
            com.assaabloy.seos.c.e.e.e = r1
            int r0 = r0 % 2
            r2 = 1
            if (r0 == 0) goto L1b
            r0 = r3[r4]
            r0 = r0 & 20021(0x4e35, float:2.8055E-41)
            int r0 = r0 / 112
            r3 = r3[r4]
            r3 = r3 & 5308(0x14bc, float:7.438E-42)
            r3 = r3 | r0
            if (r3 == 0) goto L3a
            goto L29
        L1b:
            r0 = r3[r4]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 8
            int r4 = r4 + r2
            r3 = r3[r4]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r3 = r3 | r0
            if (r3 == 0) goto L3a
        L29:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.assaabloy.seos.c.j.m r3 = com.assaabloy.seos.c.j.m.b(r3)
            int r4 = com.assaabloy.seos.c.e.e.d
            int r4 = r4 + 19
            int r4 = r4 % 128
            com.assaabloy.seos.c.e.e.e = r4
            return r3
        L3a:
            if (r5 == 0) goto L4d
            int r1 = r1 + 113
            int r1 = r1 % 128
            com.assaabloy.seos.c.e.e.d = r1
            r3 = 65536(0x10000, float:9.1835E-41)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.assaabloy.seos.c.j.m r3 = com.assaabloy.seos.c.j.m.b(r3)
            return r3
        L4d:
            r3 = 0
            int r4 = android.graphics.drawable.Drawable.resolveOpacity(r3, r3)
            int r4 = 63 - r4
            byte r4 = (byte) r4
            java.lang.String r5 = ""
            r0 = 48
            int r5 = android.text.TextUtils.lastIndexOf(r5, r0)
            int r5 = 22 - r5
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.String r1 = " \u000f\u000e\u0007\u0015\u0016\t\u0014\u0001\u0003\u0018\u0006\u0017\u001e㘳㘳\u0001\u0011\u0006\u0012\u0006\u0002㗩"
            f(r4, r5, r1, r0)
            r3 = r0[r3]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            com.assaabloy.seos.c.j.m r3 = com.assaabloy.seos.c.j.m.c(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.e.e.a(byte[], int, boolean):com.assaabloy.seos.c.j.m");
    }

    private static int b(byte b) {
        int i = e + 47;
        int i2 = i % 128;
        d = i2;
        if (i % 2 == 0) {
            throw null;
        }
        if (b != 0) {
            return b & 255;
        }
        e = (i2 + 63) % 128;
        return MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    private static void f(byte b, int i, String str, Object[] objArr) throws Throwable {
        Object charArray;
        int i2;
        char c2 = 5;
        int i3 = $10 + 5;
        $11 = i3 % 128;
        char c3 = 2;
        int i4 = 0;
        if (i3 % 2 == 0) {
            int i5 = 83 / 0;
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
        char[] cArr = (char[]) charArray;
        f fVar = new f();
        char[] cArr2 = a;
        Class cls = Integer.TYPE;
        int i10 = -725354824;
        int i11 = 1;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i12 = 0;
            while (i12 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i12])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                    if (objE == null) {
                        int iRed = Color.red(0) + 2118;
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 20;
                        char cMyTid = (char) ((Process.myTid() >> 22) + 15338);
                        byte b2 = (byte) ($$a[i11] - 1);
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iRed, iNormalizeMetaState, cMyTid, 1923600289, false, $$c(b2, b3, b3), new Class[]{cls});
                    }
                    cArr3[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i12++;
                    i10 = i10;
                    c2 = c2;
                    c3 = c3;
                    i11 = i11;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        char c4 = c2;
        char c5 = c3;
        int i13 = i10;
        int i14 = i11;
        Object[] objArr3 = {Integer.valueOf(c)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i13);
        if (objE2 == null) {
            int capsMode = 2118 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
            int jumpTapTimeout = 20 - (ViewConfiguration.getJumpTapTimeout() >> 16);
            char scrollDefaultDelay = (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 15338);
            byte b4 = (byte) ($$a[i14] - 1);
            byte b5 = b4;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode, jumpTapTimeout, scrollDefaultDelay, 1923600289, false, $$c(b4, b5, b5), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr4[i2] = (char) (cArr[i2] - b);
        } else {
            i2 = i;
        }
        if (i2 > i14) {
            $10 = ($11 + 93) % 128;
            fVar.a = 0;
            while (true) {
                int i15 = fVar.a;
                if (i15 >= i2) {
                    break;
                }
                char c10 = cArr[i15];
                fVar.c = c10;
                char c11 = cArr[i15 + 1];
                fVar.d = c11;
                if (c10 == c11) {
                    $10 = ($11 + 125) % 128;
                    cArr4[i15] = (char) (c10 - b);
                    cArr4[i15 + 1] = (char) (c11 - b);
                    i4 = i4;
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[8] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[c4] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[c5] = Integer.valueOf(cCharValue);
                    objArr4[1] = fVar;
                    objArr4[i4] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int i16 = 2387 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        int iRed2 = 17 - Color.red(i4);
                        char capsMode2 = (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i4, i4) + 4679);
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i16, iRed2, capsMode2, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i17 = fVar.j;
                    if (iIntValue == i17) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[8] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[c4] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c5] = Integer.valueOf(cCharValue);
                        objArr5[1] = fVar;
                        objArr5[i4] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 1200;
                            int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 19;
                            char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                            byte b10 = $$a[1];
                            byte b11 = (byte) (b10 - 1);
                            String str$$c = $$c(b10, b11, b11);
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild, modifierMetaStateMask, longPressTimeout, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i18 = (fVar.e * cCharValue) + fVar.j;
                        int i19 = fVar.a;
                        cArr4[i19] = cArr2[iIntValue2];
                        cArr4[i19 + 1] = cArr2[i18];
                    } else {
                        i4 = i4;
                        int i20 = fVar.b;
                        int i21 = fVar.e;
                        if (i20 == i21) {
                            $10 = ($11 + 117) % 128;
                            int i22 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i22;
                            int i23 = ((i17 + cCharValue) - 1) % cCharValue;
                            fVar.j = i23;
                            int i24 = (i21 * cCharValue) + i23;
                            int i25 = fVar.a;
                            cArr4[i25] = cArr2[(i20 * cCharValue) + i22];
                            cArr4[i25 + 1] = cArr2[i24];
                        } else {
                            int i26 = (i20 * cCharValue) + i17;
                            int i27 = (i21 * cCharValue) + fVar.h;
                            int i28 = fVar.a;
                            cArr4[i28] = cArr2[i26];
                            cArr4[i28 + 1] = cArr2[i27];
                        }
                        fVar.a += 2;
                        i4 = i4;
                    }
                }
                fVar.a += 2;
                i4 = i4;
            }
        }
        int i29 = i4;
        int i30 = i29;
        while (i30 < i) {
            cArr4[i30] = (char) (cArr4[i30] ^ 13722);
            i30++;
            $10 = ($11 + 87) % 128;
        }
        objArr[i29] = new String(cArr4);
    }

    static void init$0() {
        $$a = new byte[]{87, 1, 126, SeosApduFactory.INS_SELECT_ADF};
        $$b = 242;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.assaabloy.seos.c.e.a
    public final m<String, b> d(byte[] bArr) throws Throwable {
        boolean z;
        int iIntValue;
        int iIntValue2;
        int i;
        byte[] bArr2;
        Object[] objArr;
        int iB;
        byte[] bArr3;
        int i2 = (d + 97) % 128;
        e = i2;
        int length = bArr.length;
        if (length < 4) {
            int i3 = i2 + 67;
            d = i3 % 128;
            if (i3 % 2 == 0) {
                Object[] objArr2 = new Object[1];
                f((byte) ((ExpandableListView.getPackedPositionForGroup(1) > 1L ? 1 : (ExpandableListView.getPackedPositionForGroup(1) == 1L ? 0 : -1)) * 107), 21 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, ')'), "\u0002\u0013\u0017\u001c㙎㙎\u0000\u0018 \u0006\u0013\u000e\u0003\u0012\u001f\u0011\u001e\u0005 \u0012\u0001\u0004\u001c 㘡", objArr2);
                return m.c(((String) objArr2[0]).intern());
            }
            Object[] objArr3 = new Object[1];
            f((byte) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 82), 24 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), "\u0002\u0013\u0017\u001c㙎㙎\u0000\u0018 \u0006\u0013\u000e\u0003\u0012\u001f\u0011\u001e\u0005 \u0012\u0001\u0004\u001c 㘡", objArr3);
            return m.c(((String) objArr3[0]).intern());
        }
        if (length == 4) {
            bArr2 = com.assaabloy.seos.c.j.f.c;
            objArr = true;
            i = 0;
            z = false;
        } else {
            int i4 = length - 4;
            int i5 = 5;
            if (i4 == 3 && bArr[4] == 0) {
                m<String, Integer> mVarA = a(bArr, 5, true);
                if (!mVarA.c()) {
                    d = (e + 39) % 128;
                    return m.c(mVarA.b());
                }
                iB = mVarA.e().intValue();
                bArr3 = com.assaabloy.seos.c.j.f.c;
            } else if (i4 == 1) {
                iB = b(bArr[4]);
                bArr3 = com.assaabloy.seos.c.j.f.c;
            } else {
                byte b = bArr[4];
                z = b == 0;
                if (!z) {
                    iIntValue = b & 255;
                } else {
                    if (i4 < 4) {
                        Object[] objArr4 = new Object[1];
                        f((byte) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 105), 53 - ((Process.getThreadPriority(0) + 20) >> 6), " \u000f\u000e\u0007\u0015\u0016\t\u0014\u0001\u0003\u0018\u0006\u000e\u0014\b\t\u0013\f\t\u0014\u0006\u0005\u0011\u0018\f\u0001 \u0012\u0017\u001c㙥㙥\u0000\u0018 \u0006\u0013\u000e\u0003\u0012\u001f\u0011\u001e\u0005\"\u0011\u001e\u001f!\u001e\u000e\u001e㙨", objArr4);
                        return m.c(((String) objArr4[0]).intern());
                    }
                    m<String, Integer> mVarA2 = a(bArr, 5, false);
                    i5 = 7;
                    if (!mVarA2.c()) {
                        int i10 = e + 7;
                        d = i10 % 128;
                        if (i10 % 2 != 0) {
                            return m.c(mVarA2.b());
                        }
                        int i11 = 58 / 0;
                        return m.c(mVarA2.b());
                    }
                    iIntValue = mVarA2.e().intValue();
                }
                int i12 = iIntValue + i5;
                if (i12 > length) {
                    Object[] objArr5 = new Object[1];
                    f((byte) (89 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 22, "#\u001e\u0011\u001f\u0002\u001e\u000e\u001a\u0019\u0013\u0006\u0003 \u0012\u0017\u0000㙁㙁\u0006\u0014㙇", objArr5);
                    return m.c(((String) objArr5[0]).intern());
                }
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i5, i12);
                int i13 = length - i12;
                if (i13 == 0) {
                    bArr2 = bArrCopyOfRange;
                    objArr = true;
                    i = 0;
                } else {
                    if (i13 == 1 && !z) {
                        iIntValue2 = b(bArr[i12]);
                    } else {
                        if (i13 != 2 || !z) {
                            Object[] objArr6 = new Object[1];
                            f((byte) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 12), 25 - ExpandableListView.getPackedPositionChild(0L), "\u0002\u0013\u0011\"!\u001f\u0012\u0003\u0017\u001a\u001e\u0012\t\u000b\u0001\u0000\u0012\u0005\b\u000e\u0006\u0012\u001f\u0013\n\u0014", objArr6);
                            return m.c(((String) objArr6[0]).intern());
                        }
                        m<String, Integer> mVarA3 = a(bArr, i12, true);
                        if (!mVarA3.c()) {
                            int i14 = e + 29;
                            d = i14 % 128;
                            if (i14 % 2 != 0) {
                                return m.c(mVarA3.b());
                            }
                            m<String, b> mVarC = m.c(mVarA3.b());
                            int i15 = 92 / 0;
                            return mVarC;
                        }
                        iIntValue2 = mVarA3.e().intValue();
                    }
                    i = iIntValue2;
                    bArr2 = bArrCopyOfRange;
                    objArr = true;
                }
            }
            i = iB;
            bArr2 = bArr3;
            objArr = true;
            z = false;
        }
        return m.b(new com.assaabloy.seos.c.d.e(bArr[0], bArr[objArr == true ? 1 : 0], bArr[2], bArr[3], bArr2, i, bArr, z));
    }
}
