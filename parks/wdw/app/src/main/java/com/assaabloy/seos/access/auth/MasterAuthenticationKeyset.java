package com.assaabloy.seos.access.auth;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.crypto.KeyDerivationResult;
import com.assaabloy.seos.access.crypto.SeosMasterKeyDeriver;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.Diversifier;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.i;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public final class MasterAuthenticationKeyset implements SymmetricAuthenticationKeyset {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static boolean a;
    private static int b;
    private static char[] c;
    private static boolean d;
    private static char[] e;
    private static char g;
    private static int i;
    private static int j;
    private Diversifier diversifier;
    private final boolean global;
    private final SymmetricKey key;
    private final KeyNumber keyRef;
    private Oid oid;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, int r7, int r8) {
        /*
            int r8 = r8 + 4
            int r6 = 103 - r6
            byte[] r0 = com.assaabloy.seos.access.auth.MasterAuthenticationKeyset.$$a
            int r7 = r7 * 2
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L16
            r6 = r7
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2c
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            int r8 = r8 + 1
            r3 = r0[r8]
            r5 = r0
            r0 = r8
            r8 = r3
            r3 = r5
        L2c:
            int r6 = r6 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.auth.MasterAuthenticationKeyset.$$c(short, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        i = 1;
        c = new char[]{10690, 10715, 10702, 10700, 10630, 10697, 10719, 10713, 10703, 10698, 10691, 10696, 10547, 10716, 10639, 10628, 10732, 10724, 10694, 10692, 10688, 10745, 10726, 10743, 10747, 10712, 10693, 10644, 10744, 10714, 10717, 10624, 10725, 10735, 10729, 10689, 10727, 10695, 10723, 10718, 10739};
        b = 359803316;
        a = true;
        d = true;
        e = new char[]{62961, 62962, 62975, 62967, 62912, 62972, 62964, 62933, 62974, 62969, 62909, 62929, 62945, 62915, 62950, 62973, 62947, 62985, 62968, 62951, 62966, 62963, 62886, 62970, 62965, 62930, 62944, 62923, 62960, 62938, 62890, 62949, 62883, 62928, 62984, 62954};
        g = (char) 49167;
    }

    private MasterAuthenticationKeyset(KeyNumber keyNumber, boolean z, SymmetricKey symmetricKey, Oid oid, Diversifier diversifier) {
        this.keyRef = keyNumber;
        this.global = z;
        this.key = symmetricKey;
        this.oid = oid;
        this.diversifier = diversifier;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] b(android.content.Context r30, int r31, int r32) {
        /*
            Method dump skipped, instruction units count: 2624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.auth.MasterAuthenticationKeyset.b(android.content.Context, int, int):java.lang.Object[]");
    }

    private static void f(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        char[] cArr;
        float f;
        String str3 = str2;
        int i3 = 2;
        Object bytes = str3;
        if (str3 != null) {
            int i4 = $10 + 111;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                str3.getBytes("ISO-8859-1");
                throw null;
            }
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        i iVar = new i();
        char[] cArr2 = c;
        Class cls = Integer.TYPE;
        float f2 = 0.0f;
        if (cArr2 != null) {
            $10 = ($11 + 43) % 128;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i5])};
                    Object objE = e.e(-1324525669);
                    if (objE == null) {
                        f = f2;
                        objE = e.a(282 - (ViewConfiguration.getScrollDefaultDelay() >> 16), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 47, (char) (PointF.length(f2, f2) > f ? 1 : (PointF.length(f2, f2) == f ? 0 : -1)), 392785538, false, "i", new Class[]{cls});
                    } else {
                        f = f2;
                    }
                    cArr3[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i5++;
                    f2 = f;
                    i3 = i3;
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
        int i10 = i3;
        float f3 = f2;
        Object[] objArr3 = {Integer.valueOf(b)};
        Object objE2 = e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objE2 = e.a((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1678, 21 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (8384 - View.getDefaultSize(0, 0)), 716742762, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (d) {
            int i11 = $10 + 69;
            $11 = i11 % 128;
            if (i11 % 2 == 0) {
                int length2 = bArr.length;
                iVar.d = length2;
                cArr = new char[length2];
                iVar.a = 1;
            } else {
                int length3 = bArr.length;
                iVar.d = length3;
                cArr = new char[length3];
                iVar.a = 0;
            }
            while (true) {
                int i12 = iVar.a;
                int i13 = iVar.d;
                if (i12 >= i13) {
                    objArr[0] = new String(cArr);
                    return;
                }
                cArr[i12] = (char) (cArr2[bArr[(i13 - 1) - i12] + i2] - iIntValue);
                Object[] objArr4 = new Object[i10];
                objArr4[1] = iVar;
                objArr4[0] = iVar;
                Object objE3 = e.e(451187971);
                if (objE3 == null) {
                    objE3 = e.a((-16776980) - Color.rgb(0, 0, 0), 47 - (ViewConfiguration.getScrollFriction() > f3 ? 1 : (ViewConfiguration.getScrollFriction() == f3 ? 0 : -1)), (char) ((-16736079) - Color.rgb(0, 0, 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i10 = 2;
            }
        } else if (a) {
            $10 = ($11 + 49) % 128;
            int length4 = charArray.length;
            iVar.d = length4;
            char[] cArr4 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i14 = iVar.a;
                int i15 = iVar.d;
                if (i14 >= i15) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                int i16 = $10 + 17;
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    cArr4[i14] = (char) (cArr2[charArray[i15 + i14] >> i2] << iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = e.e(451187971);
                    if (objE4 == null) {
                        objE4 = e.a((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 235, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 47, (char) (KeyEvent.getDeadChar(0, 0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                } else {
                    cArr4[i14] = (char) (cArr2[charArray[(i15 - 1) - i14] - i2] - iIntValue);
                    Object[] objArr6 = {iVar, iVar};
                    Object objE5 = e.e(451187971);
                    if (objE5 == null) {
                        objE5 = e.a(235 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 47, (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                }
            }
        } else {
            int length5 = iArr.length;
            iVar.d = length5;
            char[] cArr5 = new char[length5];
            iVar.a = 0;
            while (true) {
                int i17 = iVar.a;
                int i18 = iVar.d;
                if (i17 >= i18) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i17] = (char) (cArr2[iArr[(i18 - 1) - i17] - i2] - iIntValue);
                    iVar.a = i17 + 1;
                }
            }
        }
    }

    public static MasterAuthenticationKeyset globalMaster(KeyNumber keyNumber, SymmetricKey symmetricKey, Oid oid, Diversifier diversifier) {
        MasterAuthenticationKeyset masterAuthenticationKeyset = new MasterAuthenticationKeyset(keyNumber, true, symmetricKey, oid, diversifier);
        i = (j + 93) % 128;
        return masterAuthenticationKeyset;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0121  */
    /* JADX WARN: Code duplicated, block: B:40:0x0137  */
    /* JADX WARN: Code duplicated, block: B:43:0x0183 A[Catch: all -> 0x02db, TryCatch #0 {all -> 0x02db, blocks: (B:11:0x002b, B:13:0x0039, B:15:0x0071, B:19:0x0091, B:21:0x009f, B:22:0x00cf, B:41:0x0139, B:43:0x0183, B:45:0x01d2, B:48:0x01e4, B:50:0x021a, B:52:0x0262), top: B:69:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:44:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e4 A[Catch: all -> 0x02db, TRY_ENTER, TryCatch #0 {all -> 0x02db, blocks: (B:11:0x002b, B:13:0x0039, B:15:0x0071, B:19:0x0091, B:21:0x009f, B:22:0x00cf, B:41:0x0139, B:43:0x0183, B:45:0x01d2, B:48:0x01e4, B:50:0x021a, B:52:0x0262), top: B:69:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:50:0x021a A[Catch: all -> 0x02db, TryCatch #0 {all -> 0x02db, blocks: (B:11:0x002b, B:13:0x0039, B:15:0x0071, B:19:0x0091, B:21:0x009f, B:22:0x00cf, B:41:0x0139, B:43:0x0183, B:45:0x01d2, B:48:0x01e4, B:50:0x021a, B:52:0x0262), top: B:69:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0260  */
    /* JADX WARN: Code duplicated, block: B:54:0x0281  */
    /* JADX WARN: Code duplicated, block: B:56:0x0289  */
    /* JADX WARN: Code duplicated, block: B:57:0x02a8  */
    private static void h(String str, byte b2, int i2, Object[] objArr) throws Throwable {
        int i3;
        Object objE;
        int iIntValue;
        int i4;
        int i5;
        int i10;
        Object objE2;
        char[] charArray = str != null ? str.toCharArray() : str;
        f fVar = new f();
        char[] cArr = e;
        Class cls = Integer.TYPE;
        int i11 = 33;
        char c2 = '0';
        int i12 = -725354824;
        int i13 = 0;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i14 = 0;
            while (i14 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i14])};
                    Object objE3 = e.e(i12);
                    if (objE3 == null) {
                        byte b3 = (byte) i11;
                        byte b4 = (byte) i13;
                        objE3 = e.a((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2118, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c2, i13, i13) + 21, (char) (15338 - Color.alpha(i13)), 1923600289, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{cls});
                    }
                    cArr2[i14] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                    i14++;
                    i12 = i12;
                    i13 = i13;
                    i11 = 33;
                    c2 = '0';
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        int i15 = i12;
        int i16 = i13;
        Object[] objArr3 = {Integer.valueOf(g)};
        Object objE4 = e.e(i15);
        if (objE4 == null) {
            byte b5 = (byte) i16;
            objE4 = e.a(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 2118, (CdmaCellLocation.convertQuartSecToDecDegrees(i16) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i16) == 0.0d ? 0 : -1)) + 20, (char) (View.MeasureSpec.getMode(i16) + 15338), 1923600289, false, $$c((byte) 33, b5, (byte) (b5 - 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE4).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i2];
        if (i2 % 2 != 0) {
            i3 = i2 - 1;
            cArr3[i3] = (char) (charArray[i3] - b2);
        } else {
            i3 = i2;
        }
        char c3 = 1;
        if (i3 > 1) {
            fVar.a = 0;
            $10 = ($11 + 69) % 128;
            while (true) {
                int i17 = fVar.a;
                if (i17 >= i3) {
                    break;
                }
                int i18 = $10 + 113;
                $11 = i18 % 128;
                if (i18 % 2 == 0) {
                    char c4 = charArray[i17];
                    fVar.c = c4;
                    char c5 = charArray[i17];
                    fVar.d = c5;
                    if (c4 == c5) {
                        cArr3[i17] = (char) (fVar.c - b2);
                        cArr3[i17 + 1] = (char) (fVar.d - b2);
                        c3 = c3;
                    } else {
                        Object[] objArr4 = new Object[13];
                        objArr4[12] = fVar;
                        objArr4[11] = Integer.valueOf(cCharValue);
                        objArr4[10] = fVar;
                        objArr4[9] = fVar;
                        objArr4[8] = Integer.valueOf(cCharValue);
                        objArr4[7] = fVar;
                        objArr4[6] = fVar;
                        objArr4[5] = Integer.valueOf(cCharValue);
                        objArr4[4] = fVar;
                        objArr4[3] = fVar;
                        objArr4[2] = Integer.valueOf(cCharValue);
                        objArr4[c3] = fVar;
                        objArr4[0] = fVar;
                        objE = e.e(1841057700);
                        if (objE == null) {
                            int keyRepeatDelay = 2386 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                            int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 18;
                            char maximumDrawingCacheSize = (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 4679);
                            Class cls2 = Integer.TYPE;
                            objE = e.a(keyRepeatDelay, iIndexOf, maximumDrawingCacheSize, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        iIntValue = ((Integer) ((Method) objE).invoke(null, objArr4)).intValue();
                        i4 = fVar.j;
                        if (iIntValue == i4) {
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = fVar;
                            objArr5[9] = Integer.valueOf(cCharValue);
                            objArr5[8] = fVar;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = fVar;
                            objArr5[4] = fVar;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[2] = Integer.valueOf(cCharValue);
                            objArr5[c3] = fVar;
                            objArr5[0] = fVar;
                            objE2 = e.e(484423241);
                            if (objE2 == null) {
                                int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1200;
                                int i19 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 19;
                                char capsMode = (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                byte b10 = (byte) 0;
                                String str$$c = $$c((byte) 34, b10, (byte) (b10 - 1));
                                Class cls3 = Integer.TYPE;
                                objE2 = e.a(iAxisFromString, i19, capsMode, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr5)).intValue();
                            int i20 = (fVar.e * cCharValue) + fVar.j;
                            int i21 = fVar.a;
                            cArr3[i21] = cArr[iIntValue2];
                            cArr3[i21 + 1] = cArr[i20];
                        } else {
                            i5 = fVar.b;
                            i10 = fVar.e;
                            if (i5 == i10) {
                                int i22 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i22;
                                int i23 = ((i4 + cCharValue) - 1) % cCharValue;
                                fVar.j = i23;
                                int i24 = (i10 * cCharValue) + i23;
                                int i25 = fVar.a;
                                cArr3[i25] = cArr[(i5 * cCharValue) + i22];
                                cArr3[i25 + 1] = cArr[i24];
                            } else {
                                int i26 = (i5 * cCharValue) + i4;
                                int i27 = (i10 * cCharValue) + fVar.h;
                                int i28 = fVar.a;
                                cArr3[i28] = cArr[i26];
                                cArr3[i28 + 1] = cArr[i27];
                            }
                        }
                    }
                } else {
                    char c10 = charArray[i17];
                    fVar.c = c10;
                    char c11 = charArray[i17 + 1];
                    fVar.d = c11;
                    if (c10 == c11) {
                        cArr3[i17] = (char) (fVar.c - b2);
                        cArr3[i17 + 1] = (char) (fVar.d - b2);
                        c3 = c3;
                    } else {
                        Object[] objArr6 = new Object[13];
                        objArr6[12] = fVar;
                        objArr6[11] = Integer.valueOf(cCharValue);
                        objArr6[10] = fVar;
                        objArr6[9] = fVar;
                        objArr6[8] = Integer.valueOf(cCharValue);
                        objArr6[7] = fVar;
                        objArr6[6] = fVar;
                        objArr6[5] = Integer.valueOf(cCharValue);
                        objArr6[4] = fVar;
                        objArr6[3] = fVar;
                        objArr6[2] = Integer.valueOf(cCharValue);
                        objArr6[c3] = fVar;
                        objArr6[0] = fVar;
                        objE = e.e(1841057700);
                        if (objE == null) {
                            int keyRepeatDelay2 = 2386 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                            int iIndexOf2 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 18;
                            char maximumDrawingCacheSize2 = (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 4679);
                            Class cls4 = Integer.TYPE;
                            objE = e.a(keyRepeatDelay2, iIndexOf2, maximumDrawingCacheSize2, -875006275, false, "H", new Class[]{Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class});
                        }
                        iIntValue = ((Integer) ((Method) objE).invoke(null, objArr6)).intValue();
                        i4 = fVar.j;
                        if (iIntValue == i4) {
                            Object[] objArr7 = new Object[11];
                            objArr7[10] = fVar;
                            objArr7[9] = Integer.valueOf(cCharValue);
                            objArr7[8] = fVar;
                            objArr7[7] = Integer.valueOf(cCharValue);
                            objArr7[6] = Integer.valueOf(cCharValue);
                            objArr7[5] = fVar;
                            objArr7[4] = fVar;
                            objArr7[3] = Integer.valueOf(cCharValue);
                            objArr7[2] = Integer.valueOf(cCharValue);
                            objArr7[c3] = fVar;
                            objArr7[0] = fVar;
                            objE2 = e.e(484423241);
                            if (objE2 == null) {
                                int iAxisFromString2 = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1200;
                                int i110 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 19;
                                char capsMode2 = (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                byte b11 = (byte) 0;
                                String str$$c2 = $$c((byte) 34, b11, (byte) (b11 - 1));
                                Class cls5 = Integer.TYPE;
                                objE2 = e.a(iAxisFromString2, i110, capsMode2, -1162113200, false, str$$c2, new Class[]{Object.class, Object.class, cls5, cls5, Object.class, Object.class, cls5, cls5, Object.class, cls5, Object.class});
                            }
                            int iIntValue3 = ((Integer) ((Method) objE2).invoke(null, objArr7)).intValue();
                            int i29 = (fVar.e * cCharValue) + fVar.j;
                            int i210 = fVar.a;
                            cArr3[i210] = cArr[iIntValue3];
                            cArr3[i210 + 1] = cArr[i29];
                        } else {
                            i5 = fVar.b;
                            i10 = fVar.e;
                            if (i5 == i10) {
                                int i211 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i211;
                                int i212 = ((i4 + cCharValue) - 1) % cCharValue;
                                fVar.j = i212;
                                int i213 = (i10 * cCharValue) + i212;
                                int i214 = fVar.a;
                                cArr3[i214] = cArr[(i5 * cCharValue) + i211];
                                cArr3[i214 + 1] = cArr[i213];
                            } else {
                                int i215 = (i5 * cCharValue) + i4;
                                int i216 = (i10 * cCharValue) + fVar.h;
                                int i217 = fVar.a;
                                cArr3[i217] = cArr[i215];
                                cArr3[i217 + 1] = cArr[i216];
                            }
                        }
                    }
                }
                fVar.a += 2;
                c3 = c3;
            }
        }
        for (int i30 = 0; i30 < i2; i30++) {
            cArr3[i30] = (char) (cArr3[i30] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{89, -82, -32, -71};
        $$b = 94;
    }

    public static MasterAuthenticationKeyset localMaster(KeyNumber keyNumber, SymmetricKey symmetricKey) {
        MasterAuthenticationKeyset masterAuthenticationKeyset = new MasterAuthenticationKeyset(keyNumber, false, symmetricKey, null, null);
        j = (i + 5) % 128;
        return masterAuthenticationKeyset;
    }

    @Override // com.assaabloy.seos.access.auth.SymmetricAuthenticationKeyset
    public final SymmetricKeyPair authenticationKeys(SelectionResult selectionResult) {
        j = (i + 7) % 128;
        if (this.oid == null) {
            this.oid = selectionResult.selectedAdf();
            j = (i + 39) % 128;
        }
        if (this.diversifier == null) {
            this.diversifier = selectionResult.diversifier();
        }
        KeyDerivationResult keyDerivationResultDeriveFromMasterKey = new SeosMasterKeyDeriver(this.keyRef, this.oid, this.diversifier, selectionResult.encryptionAlgorithm(), selectionResult.hashAlgorithm()).deriveFromMasterKey(this.key, false);
        SymmetricKeyPair symmetricKeyPair = new SymmetricKeyPair(keyDerivationResultDeriveFromMasterKey.encryptionKey(), keyDerivationResultDeriveFromMasterKey.macKey());
        int i2 = j + 35;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            return symmetricKeyPair;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.auth.AuthenticationKeyset
    public final boolean isGlobalKeyReference() {
        int i2 = j + 71;
        i = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.global;
        if (i3 == 0) {
            int i4 = 37 / 0;
        }
        return z;
    }

    @Override // com.assaabloy.seos.access.auth.AuthenticationKeyset
    public final byte keyReference() {
        int i2 = i + 9;
        j = i2 % 128;
        if (i2 % 2 == 0) {
            return this.keyRef.keyReference(this.global);
        }
        this.keyRef.keyReference(this.global);
        throw null;
    }
}
