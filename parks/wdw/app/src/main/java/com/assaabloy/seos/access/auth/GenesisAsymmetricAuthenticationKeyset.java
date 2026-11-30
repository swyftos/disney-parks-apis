package com.assaabloy.seos.access.auth;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.crypto.EccKeyPair;
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EccPublicKey;
import com.assaabloy.seos.access.domain.AkeCertificate;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.k;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class GenesisAsymmetricAuthenticationKeyset extends AsymmetricAuthenticationKeysetImpl {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 0;
    private static final byte AKE_GENESIS_KEYREF = -1;
    private static char a;
    private static char b;
    private static char c;
    private static char[] d;
    private static char e;
    private static char g;

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, short r7, int r8) {
        /*
            int r8 = r8 + 69
            int r6 = r6 + 4
            byte[] r0 = com.assaabloy.seos.access.auth.GenesisAsymmetricAuthenticationKeyset.$$a
            int r7 = r7 * 2
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2c
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L21:
            int r6 = r6 + 1
            int r3 = r3 + 1
            r4 = r0[r6]
            r5 = r0
            r0 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r8 = -r8
            int r8 = r8 + r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.auth.GenesisAsymmetricAuthenticationKeyset.$$c(short, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        b = (char) 39796;
        e = (char) 49142;
        c = (char) 26862;
        a = (char) 20394;
        d = new char[]{62974, 62975, 62944, 62933, 62935, 62989, 62911, 62990, 62987, 62991, 62973, 62945, 62886, 62912, 62951, 62985, 62941, 62972, 62915, 62938, 62969, 62942, 62964, 62883, 62961, 62965, 62890, 62968, 62970, 62930, 62947, 62984, 62918, 62894, 62988, 62986, 62960, 62928, 62923, 62949, 62899, 62950, 62954, 62962, 62940, 62963, 62967, 62909, 62966};
        g = (char) 49166;
    }

    public GenesisAsymmetricAuthenticationKeyset(boolean z, AkeCertificate akeCertificate, EccPublicKey eccPublicKey, EccKeyPair eccKeyPair, EccKeyPair eccKeyPair2) {
        super(AKE_GENESIS_KEYREF, z, akeCertificate, eccPublicKey, eccKeyPair, eccKeyPair2);
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] a(android.content.Context r33, int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 2756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.auth.GenesisAsymmetricAuthenticationKeyset.a(android.content.Context, int, int):java.lang.Object[]");
    }

    private static void f(String str, int i, Object[] objArr) throws Throwable {
        int i2 = $11 + 39;
        $10 = i2 % 128;
        int i3 = 2;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        k kVar = new k();
        char[] cArr = new char[charArray.length];
        int i4 = 0;
        kVar.c = 0;
        char[] cArr2 = new char[2];
        $10 = ($11 + 27) % 128;
        while (true) {
            int i5 = kVar.c;
            if (i5 >= charArray.length) {
                objArr[0] = new String(cArr, 0, i);
                return;
            }
            cArr2[i4] = charArray[i5];
            char c2 = 1;
            cArr2[1] = charArray[i5 + 1];
            int i10 = 58224;
            int i11 = i4;
            while (i11 < 16) {
                $11 = ($10 + 47) % 128;
                char c3 = cArr2[c2];
                char c4 = cArr2[i4];
                char c5 = c2;
                int i12 = i4;
                char[] cArr3 = cArr2;
                int i13 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) c) ^ (-6802317001536085062L))));
                int i14 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(a);
                    objArr2[i3] = Integer.valueOf(i14);
                    objArr2[c5] = Integer.valueOf(i13);
                    objArr2[i12] = Integer.valueOf(c3);
                    Object objE = e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) (-1);
                        objE = e.a(2001 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) (36921 - Color.blue(i12)), -1173732311, false, $$c(b2, (byte) (b2 + 1), (byte) (-$$a[3])), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(obj, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[i12];
                    k kVar2 = kVar;
                    int i15 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                    int i16 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(e);
                    objArr3[i3] = Integer.valueOf(i16);
                    objArr3[c5] = Integer.valueOf(i15);
                    objArr3[i12] = Integer.valueOf(c10);
                    Object objE2 = e.e(477003056);
                    if (objE2 == null) {
                        byte b3 = (byte) (-1);
                        objE2 = e.a(2001 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 19 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (36921 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), -1173732311, false, $$c(b3, (byte) (b3 + 1), (byte) (-$$a[3])), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[i12] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i10 -= 40503;
                    i11++;
                    c2 = c5;
                    i4 = i12;
                    cArr2 = cArr3;
                    kVar = kVar2;
                    i3 = i3;
                    obj = null;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i17 = i3;
            k kVar3 = kVar;
            int i18 = i4;
            char[] cArr4 = cArr2;
            char c11 = c2;
            int i19 = kVar3.c;
            cArr[i19] = cArr4[i18];
            cArr[i19 + 1] = cArr4[c11];
            Object[] objArr4 = new Object[i17];
            objArr4[c11] = kVar3;
            objArr4[i18] = kVar3;
            Object objE3 = e.e(-295223994);
            if (objE3 == null) {
                objE3 = e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i18) + 873, 15 - (ExpandableListView.getPackedPositionForChild(i18, i18) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i18, i18) == 0L ? 0 : -1)), (char) (52121 - (ExpandableListView.getPackedPositionForGroup(i18) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i18) == 0L ? 0 : -1))), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            kVar = kVar3;
            i3 = i17;
            cArr2 = cArr4;
            obj = null;
            i4 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x012f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0145  */
    /* JADX WARN: Code duplicated, block: B:46:0x0193 A[Catch: all -> 0x0306, TryCatch #0 {all -> 0x0306, blocks: (B:11:0x0028, B:13:0x0036, B:15:0x006f, B:19:0x008c, B:21:0x009c, B:22:0x00c7, B:44:0x0147, B:46:0x0193, B:48:0x01dc, B:51:0x01ee, B:53:0x0226, B:54:0x026a), top: B:74:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x01da  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ee A[Catch: all -> 0x0306, TRY_ENTER, TryCatch #0 {all -> 0x0306, blocks: (B:11:0x0028, B:13:0x0036, B:15:0x006f, B:19:0x008c, B:21:0x009c, B:22:0x00c7, B:44:0x0147, B:46:0x0193, B:48:0x01dc, B:51:0x01ee, B:53:0x0226, B:54:0x026a), top: B:74:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0226 A[Catch: all -> 0x0306, TryCatch #0 {all -> 0x0306, blocks: (B:11:0x0028, B:13:0x0036, B:15:0x006f, B:19:0x008c, B:21:0x009c, B:22:0x00c7, B:44:0x0147, B:46:0x0193, B:48:0x01dc, B:51:0x01ee, B:53:0x0226, B:54:0x026a), top: B:74:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0288  */
    /* JADX WARN: Code duplicated, block: B:58:0x028e  */
    /* JADX WARN: Code duplicated, block: B:59:0x02aa  */
    private static void h(String str, byte b2, int i, Object[] objArr) throws Throwable {
        int i2;
        int i3;
        long j;
        Object objE;
        int iIntValue;
        int i4;
        int i5;
        int i10;
        Object objE2;
        char[] charArray = str != null ? str.toCharArray() : str;
        f fVar = new f();
        char[] cArr = d;
        Class cls = Integer.TYPE;
        int i11 = -725354824;
        int i12 = -1;
        int i13 = 0;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i14 = 0;
            while (i14 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i14])};
                    Object objE3 = e.e(i11);
                    if (objE3 == null) {
                        int iAxisFromString = 2117 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        int i15 = 20 - (TypedValue.complexToFraction(i13, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i13, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        char cMakeMeasureSpec = (char) (View.MeasureSpec.makeMeasureSpec(i13, i13) + 15338);
                        byte b3 = (byte) i12;
                        byte b4 = (byte) (b3 + 1);
                        objE3 = e.a(iAxisFromString, i15, cMakeMeasureSpec, 1923600289, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{cls});
                    }
                    cArr2[i14] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                    i14++;
                    i11 = i11;
                    i13 = i13;
                    i12 = -1;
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
        int i16 = i11;
        int i17 = i13;
        Object[] objArr3 = {Integer.valueOf(g)};
        Object objE4 = e.e(i16);
        long j2 = 0;
        if (objE4 == null) {
            byte b5 = (byte) (-1);
            byte b10 = (byte) (b5 + 1);
            objE4 = e.a(2117 - ImageFormat.getBitsPerPixel(i17), 20 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (ExpandableListView.getPackedPositionChild(0L) + 15339), 1923600289, false, $$c(b5, b10, (byte) (b10 + 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE4).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i];
        if (i % 2 != 0) {
            int i18 = $11;
            $10 = (i18 + 53) % 128;
            i2 = i - 1;
            cArr3[i2] = (char) (charArray[i2] - b2);
            $10 = (i18 + 97) % 128;
        } else {
            i2 = i;
        }
        int i19 = 2;
        if (i2 > 1) {
            int i20 = $10 + 69;
            $11 = i20 % 128;
            if (i20 % 2 == 0) {
                fVar.a = 1;
            } else {
                fVar.a = i17;
            }
            while (true) {
                int i21 = fVar.a;
                if (i21 >= i2) {
                    break;
                }
                int i22 = $10 + 1;
                $11 = i22 % 128;
                if (i22 % i19 == 0) {
                    char c2 = charArray[i21];
                    fVar.c = c2;
                    char c3 = charArray[i21 / 0];
                    fVar.d = c3;
                    if (c2 == c3) {
                        cArr3[i21] = (char) (fVar.c - b2);
                        cArr3[i21 + 1] = (char) (fVar.d - b2);
                        i3 = i19;
                        j = j2;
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
                        objArr4[i19] = Integer.valueOf(cCharValue);
                        objArr4[1] = fVar;
                        i3 = i19;
                        objArr4[0] = fVar;
                        objE = e.e(1841057700);
                        if (objE == null) {
                            j = j2;
                            int iArgb = 2386 - Color.argb(0, 0, 0, 0);
                            int touchSlop = 17 - (ViewConfiguration.getTouchSlop() >> 8);
                            char c4 = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1)) + 4678);
                            Class cls2 = Integer.TYPE;
                            objE = e.a(iArgb, touchSlop, c4, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        } else {
                            j = j2;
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
                            objArr5[i3] = Integer.valueOf(cCharValue);
                            objArr5[1] = fVar;
                            objArr5[0] = fVar;
                            objE2 = e.e(484423241);
                            if (objE2 == null) {
                                int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 1199;
                                int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 18;
                                char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                                byte b11 = (byte) (-1);
                                byte b12 = (byte) (b11 + 1);
                                String str$$c = $$c(b11, b12, b12);
                                Class cls3 = Integer.TYPE;
                                objE2 = e.a(fadingEdgeLength, tapTimeout, edgeSlop, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr5)).intValue();
                            int i23 = (fVar.e * cCharValue) + fVar.j;
                            int i24 = fVar.a;
                            cArr3[i24] = cArr[iIntValue2];
                            cArr3[i24 + 1] = cArr[i23];
                        } else {
                            i5 = fVar.b;
                            i10 = fVar.e;
                            if (i5 == i10) {
                                int i25 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i25;
                                int i26 = ((i4 + cCharValue) - 1) % cCharValue;
                                fVar.j = i26;
                                int i27 = (i10 * cCharValue) + i26;
                                int i28 = fVar.a;
                                cArr3[i28] = cArr[(i5 * cCharValue) + i25];
                                cArr3[i28 + 1] = cArr[i27];
                            } else {
                                int i29 = (i5 * cCharValue) + i4;
                                int i30 = (i10 * cCharValue) + fVar.h;
                                int i31 = fVar.a;
                                cArr3[i31] = cArr[i29];
                                cArr3[i31 + 1] = cArr[i30];
                                $11 = ($10 + 31) % 128;
                            }
                        }
                    }
                } else {
                    char c5 = charArray[i21];
                    fVar.c = c5;
                    char c10 = charArray[i21 + 1];
                    fVar.d = c10;
                    if (c5 == c10) {
                        cArr3[i21] = (char) (fVar.c - b2);
                        cArr3[i21 + 1] = (char) (fVar.d - b2);
                        i3 = i19;
                        j = j2;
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
                        objArr6[i19] = Integer.valueOf(cCharValue);
                        objArr6[1] = fVar;
                        i3 = i19;
                        objArr6[0] = fVar;
                        objE = e.e(1841057700);
                        if (objE == null) {
                            j = j2;
                            int iArgb2 = 2386 - Color.argb(0, 0, 0, 0);
                            int touchSlop2 = 17 - (ViewConfiguration.getTouchSlop() >> 8);
                            char c11 = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1)) + 4678);
                            Class cls4 = Integer.TYPE;
                            objE = e.a(iArgb2, touchSlop2, c11, -875006275, false, "H", new Class[]{Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class});
                        } else {
                            j = j2;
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
                            objArr7[i3] = Integer.valueOf(cCharValue);
                            objArr7[1] = fVar;
                            objArr7[0] = fVar;
                            objE2 = e.e(484423241);
                            if (objE2 == null) {
                                int fadingEdgeLength2 = (ViewConfiguration.getFadingEdgeLength() >> 16) + 1199;
                                int tapTimeout2 = (ViewConfiguration.getTapTimeout() >> 16) + 18;
                                char edgeSlop2 = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                                byte b13 = (byte) (-1);
                                byte b14 = (byte) (b13 + 1);
                                String str$$c2 = $$c(b13, b14, b14);
                                Class cls5 = Integer.TYPE;
                                objE2 = e.a(fadingEdgeLength2, tapTimeout2, edgeSlop2, -1162113200, false, str$$c2, new Class[]{Object.class, Object.class, cls5, cls5, Object.class, Object.class, cls5, cls5, Object.class, cls5, Object.class});
                            }
                            int iIntValue3 = ((Integer) ((Method) objE2).invoke(null, objArr7)).intValue();
                            int i210 = (fVar.e * cCharValue) + fVar.j;
                            int i211 = fVar.a;
                            cArr3[i211] = cArr[iIntValue3];
                            cArr3[i211 + 1] = cArr[i210];
                        } else {
                            i5 = fVar.b;
                            i10 = fVar.e;
                            if (i5 == i10) {
                                int i212 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i212;
                                int i213 = ((i4 + cCharValue) - 1) % cCharValue;
                                fVar.j = i213;
                                int i214 = (i10 * cCharValue) + i213;
                                int i215 = fVar.a;
                                cArr3[i215] = cArr[(i5 * cCharValue) + i212];
                                cArr3[i215 + 1] = cArr[i214];
                            } else {
                                int i216 = (i5 * cCharValue) + i4;
                                int i32 = (i10 * cCharValue) + fVar.h;
                                int i33 = fVar.a;
                                cArr3[i33] = cArr[i216];
                                cArr3[i33 + 1] = cArr[i32];
                                $11 = ($10 + 31) % 128;
                            }
                        }
                    }
                }
                fVar.a += 2;
                $11 = ($10 + 21) % 128;
                i19 = i3;
                j2 = j;
            }
        }
        int i34 = 0;
        while (i34 < i) {
            int i35 = $10 + 95;
            $11 = i35 % 128;
            if (i35 % 2 == 0) {
                cArr3[i34] = (char) (cArr3[i34] ^ 10952);
                i34 += 118;
            } else {
                cArr3[i34] = (char) (cArr3[i34] ^ 13722);
                i34++;
            }
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{94, 7, -74, -45};
        $$b = 23;
    }

    public GenesisAsymmetricAuthenticationKeyset(boolean z, EccPrivateKey eccPrivateKey, EccPublicKey eccPublicKey, EccKeyPair eccKeyPair, EccKeyPair eccKeyPair2) {
        super(AKE_GENESIS_KEYREF, z, eccPrivateKey, eccPublicKey, eccKeyPair, eccKeyPair2);
    }
}
