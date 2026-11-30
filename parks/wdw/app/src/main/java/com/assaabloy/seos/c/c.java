package com.assaabloy.seos.c;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.crypto.EccKeyPair;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.crypto.KeyDerivationResult;
import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.KeyPermission;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class c {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int k;
    private static boolean l;
    private static long m;
    private static boolean n;
    private static char[] o;
    private static int p;
    private static int t;
    private com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.o> i;
    private com.assaabloy.seos.c.j.r<KeyNumber> b = com.assaabloy.seos.c.j.r.e();
    private boolean d = false;
    private boolean e = false;
    private com.assaabloy.seos.c.j.r<e> a = com.assaabloy.seos.c.j.r.e();
    private com.assaabloy.seos.c.j.r<byte[]> c = com.assaabloy.seos.c.j.r.e();
    private com.assaabloy.seos.c.j.r<byte[]> f = com.assaabloy.seos.c.j.r.e();
    private com.assaabloy.seos.c.j.r<EccKeyPair> h = com.assaabloy.seos.c.j.r.e();
    private com.assaabloy.seos.c.j.r<com.assaabloy.seos.access.internal.b.o> g = com.assaabloy.seos.c.j.r.e();
    private b j = b.c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    static final class b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        public static final b a;
        public static final b b;
        public static final b c;
        public static final b d;
        public static final b e;
        private static final /* synthetic */ b[] f;
        private static char g;
        private static int i;
        private static char[] j;
        private static int l;
        private static int m;
        private static int n;
        final boolean h;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, byte r7, byte r8) {
            /*
                int r7 = r7 * 2
                int r7 = 4 - r7
                int r6 = r6 * 2
                int r6 = 1 - r6
                byte[] r0 = com.assaabloy.seos.c.c.b.$$a
                int r8 = r8 + 69
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r6
                r5 = r2
                goto L24
            L14:
                r3 = r2
            L15:
                byte r4 = (byte) r8
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r6) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                r3 = r0[r7]
            L24:
                int r7 = r7 + 1
                int r8 = r8 + r3
                r3 = r5
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.c.b.$$c(short, byte, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            n = 0;
            m = 1;
            i = 0;
            l = 1;
            c();
            Object[] objArr = new Object[1];
            k((byte) (107 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1))), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 5, "\u0003\u0014\u0002\u000f", objArr);
            c = new b(((String) objArr[0]).intern(), 0, true);
            Object[] objArr2 = new Object[1];
            k((byte) (52 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0)), (ViewConfiguration.getTapTimeout() >> 16) + 27, "\u0002\u0016\u0002\u000f\u0000\u000b\u0011\r\u000e\u0000\n\f\u000f\u0002\u0013\u0004\u000f\u000e\f\u0013\u000b\u0011\f\u0013\u0016\n㗟", objArr2);
            e = new b(((String) objArr2[0]).intern(), 1, false);
            Object[] objArr3 = new Object[1];
            k((byte) (KeyEvent.getDeadChar(0, 0) + 21), Color.argb(0, 0, 0, 0) + 27, "\f\u0013\u0000\u0006\u0014\u0004\r\u000f\n\u0016\u0004\u0015\u0005\u000b\u0011\u0004\r\u000b\u0007\u0012\u000b\u0011\f\u0013\u0016\n㗀", objArr3);
            d = new b(((String) objArr3[0]).intern(), 2, true);
            Object[] objArr4 = new Object[1];
            k((byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 81), (ViewConfiguration.getWindowTouchSlop() >> 8) + 18, "\u0002\u0010\u0007\u0010\u0006\u0015\u0016\u0011\r\u0005\u0016\u0011\u0013\u000b\u000f\u0016\u000e\u0007", objArr4);
            b = new b(((String) objArr4[0]).intern(), 3, false);
            Object[] objArr5 = new Object[1];
            k((byte) (View.combineMeasuredStates(0, 0) + 115), Color.rgb(0, 0, 0) + 16777234, "\u0002\u0010\u0007\u0010\u0006\u0015\u0016\u0011\r\u0005\u0016\u0011\u0013\u000b\u000f\u0016\u000b\u0016", objArr5);
            a = new b(((String) objArr5[0]).intern(), 4, true);
            f = b();
            n = (m + 7) % 128;
        }

        private b(String str, int i2, boolean z) {
            super(str, i2);
            this.h = z;
        }

        private static /* synthetic */ b[] b() {
            int i2 = i;
            b[] bVarArr = {c, e, d, b, a};
            int i3 = i2 + 61;
            l = i3 % 128;
            if (i3 % 2 != 0) {
                return bVarArr;
            }
            throw null;
        }

        static void c() {
            j = new char[]{62941, 62913, 62922, 62933, 62918, 62942, 62917, 62935, 62936, 62882, 62930, 62939, 62924, 62931, 62919, 62929, 62912, 62934, 62943, 62928, 62915, 62881, 62932, 62940, 62938};
            g = (char) 49164;
        }

        static void init$0() {
            $$a = new byte[]{123, 88, -28, 122};
            $$b = 154;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x011f  */
        /* JADX WARN: Code duplicated, block: B:40:0x0135  */
        /* JADX WARN: Code duplicated, block: B:43:0x0183 A[Catch: all -> 0x02df, TryCatch #0 {all -> 0x02df, blocks: (B:11:0x0025, B:13:0x0033, B:15:0x0069, B:19:0x0082, B:21:0x0092, B:22:0x00c2, B:41:0x0137, B:43:0x0183, B:44:0x01c5, B:47:0x01d5, B:49:0x020c, B:51:0x0251), top: B:71:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x01d5 A[Catch: all -> 0x02df, TRY_ENTER, TryCatch #0 {all -> 0x02df, blocks: (B:11:0x0025, B:13:0x0033, B:15:0x0069, B:19:0x0082, B:21:0x0092, B:22:0x00c2, B:41:0x0137, B:43:0x0183, B:44:0x01c5, B:47:0x01d5, B:49:0x020c, B:51:0x0251), top: B:71:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x020c A[Catch: all -> 0x02df, TryCatch #0 {all -> 0x02df, blocks: (B:11:0x0025, B:13:0x0033, B:15:0x0069, B:19:0x0082, B:21:0x0092, B:22:0x00c2, B:41:0x0137, B:43:0x0183, B:44:0x01c5, B:47:0x01d5, B:49:0x020c, B:51:0x0251), top: B:71:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x024f  */
        /* JADX WARN: Code duplicated, block: B:53:0x026f  */
        /* JADX WARN: Code duplicated, block: B:55:0x0277  */
        /* JADX WARN: Code duplicated, block: B:56:0x0293  */
        private static void k(byte b2, int i2, String str, Object[] objArr) throws Throwable {
            int i3;
            long j2;
            Object objE;
            int iIntValue;
            int i4;
            int i5;
            int i10;
            Object objE2;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.f fVar = new com.e.b.f();
            char[] cArr = j;
            Class cls = Integer.TYPE;
            int i11 = -725354824;
            int i12 = 0;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i13 = 0;
                while (i13 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i13])};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i11);
                        if (objE3 == null) {
                            byte b3 = (byte) i12;
                            byte b4 = b3;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i12) + 2119, 20 - Color.green(i12), (char) (15338 - (CdmaCellLocation.convertQuartSecToDecDegrees(i12) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i12) == 0.0d ? 0 : -1))), 1923600289, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{cls});
                        }
                        cArr2[i13] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                        i13++;
                        i11 = i11;
                        i12 = 0;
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
            int i14 = i11;
            Object[] objArr3 = {Integer.valueOf(g)};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(i14);
            long j3 = 0;
            if (objE4 == null) {
                byte b5 = (byte) 0;
                byte b10 = b5;
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 2117, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 20, (char) (15339 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 1923600289, false, $$c(b5, b10, (byte) (b10 + 1)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE4).invoke(null, objArr3)).charValue();
            char[] cArr3 = new char[i2];
            if (i2 % 2 != 0) {
                $10 = ($11 + 117) % 128;
                i3 = i2 - 1;
                cArr3[i3] = (char) (charArray[i3] - b2);
            } else {
                i3 = i2;
            }
            int i15 = 2;
            if (i3 > 1) {
                int i16 = $11 + 43;
                $10 = i16 % 128;
                int i17 = i16 % 2;
                fVar.a = 0;
                while (true) {
                    int i18 = fVar.a;
                    if (i18 >= i3) {
                        break;
                    }
                    int i19 = $11 + 55;
                    $10 = i19 % 128;
                    if (i19 % i15 != 0) {
                        char c2 = charArray[i18];
                        fVar.c = c2;
                        char c3 = charArray[0];
                        fVar.d = c3;
                        if (c2 == c3) {
                            cArr3[i18] = (char) (fVar.c - b2);
                            cArr3[i18 + 1] = (char) (fVar.d - b2);
                            j2 = j3;
                            i15 = i15;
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
                            objArr4[i15] = Integer.valueOf(cCharValue);
                            objArr4[1] = fVar;
                            j2 = j3;
                            objArr4[0] = fVar;
                            objE = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                            if (objE == null) {
                                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 2386;
                                int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 17;
                                char c4 = (char) (4680 - (ViewConfiguration.getGlobalActionKeyTimeout() > j2 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j2 ? 0 : -1)));
                                Class cls2 = Integer.TYPE;
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, iNormalizeMetaState, c4, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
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
                                objArr5[i15] = Integer.valueOf(cCharValue);
                                objArr5[1] = fVar;
                                objArr5[0] = fVar;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                                if (objE2 == null) {
                                    int i20 = (ViewConfiguration.getZoomControlsTimeout() > j2 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j2 ? 0 : -1)) + 1198;
                                    int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 18;
                                    char cArgb = (char) Color.argb(0, 0, 0, 0);
                                    byte b11 = (byte) 0;
                                    byte b12 = b11;
                                    String str$$c = $$c(b11, b12, b12);
                                    Class cls3 = Integer.TYPE;
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i20, maximumDrawingCacheSize, cArgb, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                                }
                                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr5)).intValue();
                                int i21 = (fVar.e * cCharValue) + fVar.j;
                                int i22 = fVar.a;
                                cArr3[i22] = cArr[iIntValue2];
                                cArr3[i22 + 1] = cArr[i21];
                            } else {
                                i15 = i15;
                                i5 = fVar.b;
                                i10 = fVar.e;
                                if (i5 == i10) {
                                    int i23 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                    fVar.h = i23;
                                    int i24 = ((i4 + cCharValue) - 1) % cCharValue;
                                    fVar.j = i24;
                                    int i25 = (i10 * cCharValue) + i24;
                                    int i26 = fVar.a;
                                    cArr3[i26] = cArr[(i5 * cCharValue) + i23];
                                    cArr3[i26 + 1] = cArr[i25];
                                } else {
                                    int i27 = (i5 * cCharValue) + i4;
                                    int i28 = (i10 * cCharValue) + fVar.h;
                                    int i29 = fVar.a;
                                    cArr3[i29] = cArr[i27];
                                    cArr3[i29 + 1] = cArr[i28];
                                }
                            }
                        }
                    } else {
                        char c5 = charArray[i18];
                        fVar.c = c5;
                        char c10 = charArray[i18 + 1];
                        fVar.d = c10;
                        if (c5 == c10) {
                            cArr3[i18] = (char) (fVar.c - b2);
                            cArr3[i18 + 1] = (char) (fVar.d - b2);
                            j2 = j3;
                            i15 = i15;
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
                            objArr6[i15] = Integer.valueOf(cCharValue);
                            objArr6[1] = fVar;
                            j2 = j3;
                            objArr6[0] = fVar;
                            objE = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                            if (objE == null) {
                                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0) + 2386;
                                int iNormalizeMetaState2 = KeyEvent.normalizeMetaState(0) + 17;
                                char c11 = (char) (4680 - (ViewConfiguration.getGlobalActionKeyTimeout() > j2 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j2 ? 0 : -1)));
                                Class cls4 = Integer.TYPE;
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec2, iNormalizeMetaState2, c11, -875006275, false, "H", new Class[]{Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class});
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
                                objArr7[i15] = Integer.valueOf(cCharValue);
                                objArr7[1] = fVar;
                                objArr7[0] = fVar;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                                if (objE2 == null) {
                                    int i210 = (ViewConfiguration.getZoomControlsTimeout() > j2 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j2 ? 0 : -1)) + 1198;
                                    int maximumDrawingCacheSize2 = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 18;
                                    char cArgb2 = (char) Color.argb(0, 0, 0, 0);
                                    byte b13 = (byte) 0;
                                    byte b14 = b13;
                                    String str$$c2 = $$c(b13, b14, b14);
                                    Class cls5 = Integer.TYPE;
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i210, maximumDrawingCacheSize2, cArgb2, -1162113200, false, str$$c2, new Class[]{Object.class, Object.class, cls5, cls5, Object.class, Object.class, cls5, cls5, Object.class, cls5, Object.class});
                                }
                                int iIntValue3 = ((Integer) ((Method) objE2).invoke(null, objArr7)).intValue();
                                int i211 = (fVar.e * cCharValue) + fVar.j;
                                int i212 = fVar.a;
                                cArr3[i212] = cArr[iIntValue3];
                                cArr3[i212 + 1] = cArr[i211];
                            } else {
                                i15 = i15;
                                i5 = fVar.b;
                                i10 = fVar.e;
                                if (i5 == i10) {
                                    int i213 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                    fVar.h = i213;
                                    int i214 = ((i4 + cCharValue) - 1) % cCharValue;
                                    fVar.j = i214;
                                    int i215 = (i10 * cCharValue) + i214;
                                    int i216 = fVar.a;
                                    cArr3[i216] = cArr[(i5 * cCharValue) + i213];
                                    cArr3[i216 + 1] = cArr[i215];
                                } else {
                                    int i217 = (i5 * cCharValue) + i4;
                                    int i218 = (i10 * cCharValue) + fVar.h;
                                    int i219 = fVar.a;
                                    cArr3[i219] = cArr[i217];
                                    cArr3[i219 + 1] = cArr[i218];
                                }
                            }
                        }
                    }
                    fVar.a += 2;
                    i15 = i15;
                    j3 = j2;
                }
            }
            int i30 = 0;
            while (i30 < i2) {
                int i31 = $10 + 63;
                $11 = i31 % 128;
                if (i31 % 2 == 0) {
                    cArr3[i30] = (char) (cArr3[i30] ^ 22905);
                    i30 += 41;
                } else {
                    cArr3[i30] = (char) (cArr3[i30] ^ 13722);
                    i30++;
                }
            }
            objArr[0] = new String(cArr3);
        }

        public static b valueOf(String str) {
            l = (i + 59) % 128;
            b bVar = (b) Enum.valueOf(b.class, str);
            int i2 = l + 113;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 72 / 0;
            }
            return bVar;
        }

        public static b[] values() throws CloneNotSupportedException {
            int i2 = i + 31;
            l = i2 % 128;
            if (i2 % 2 != 0) {
                return (b[]) f.clone();
            }
            f.clone();
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, int r6, short r7) {
        /*
            int r5 = r5 * 3
            int r0 = r5 + 1
            byte[] r1 = com.assaabloy.seos.c.c.$$a
            int r7 = r7 * 19
            int r7 = r7 + 65
            int r6 = r6 * 2
            int r6 = 3 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r7
            r4 = r2
            r7 = r5
            goto L29
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L25:
            int r6 = r6 + 1
            r3 = r1[r6]
        L29:
            int r7 = r7 + r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.c.$$c(byte, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        p = 0;
        t = 1;
        m = -8124539464960363181L;
        o = new char[]{10275, 10257, 10259, 10241, 10268, 10478, 10265, 10243, 10285, 10263, 10261, 10264, 10271, 10284, 10260, 10242, 10290, 10270, 10266, 10291, 10300, 10277, 10302, 10274, 10303, 10295, 10445, 10297, 10240, 10258, 10262};
        k = 359803022;
        l = true;
        n = true;
    }

    public static /* synthetic */ Object b(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i10) {
        int i11 = ~i4;
        int i12 = ~i;
        int i13 = ~(i11 | i12);
        int i14 = ~i3;
        int i15 = i13 | (~(i14 | i));
        int i16 = i12 | i4;
        int i17 = ~(i16 | i3);
        int i18 = (~(i | i11)) | (~(i12 | i14)) | (~i16);
        int i19 = i4 + i3 + i5 + (1650861130 * i10) + ((-924421097) * i2);
        int i20 = i19 * i19;
        int i21 = (i4 * (-405912681)) + 1474035712 + ((-405912681) * i3) + (i15 * (-1619411862)) + (1619411862 * i17) + ((-1619411862) * i18) + ((-2025324544) * i5) + (986710016 * i10) + ((-948436992) * i2) + ((-1864630272) * i20);
        int i22 = ((i4 * (-959335331)) - 587927435) + (i3 * (-959335331)) + (i15 * 462) + (i17 * (-462)) + (i18 * 462) + (i5 * (-959334869)) + (i10 * 22983790) + (i2 * 637852125) + (i20 * (-1124859904));
        int i23 = i21 + (i22 * i22 * (-1807482880));
        if (i23 == 1) {
            return e(objArr);
        }
        if (i23 == 2) {
            return d(objArr);
        }
        if (i23 == 3) {
            return b(objArr);
        }
        if (i23 == 4) {
            return c(objArr);
        }
        if (i23 != 5) {
            return a(objArr);
        }
        c cVar = (c) objArr[0];
        p = (t + 57) % 128;
        Object objE = cVar.g.e(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.q
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return c.d((com.assaabloy.seos.access.internal.b.o) obj);
            }
        });
        t = (p + 53) % 128;
        return objE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0181 A[PHI: r3 r22 r23
  0x0181: PHI (r3v6 com.assaabloy.seos.c.c) = (r3v5 com.assaabloy.seos.c.c), (r3v7 com.assaabloy.seos.c.c) binds: [B:19:0x017f, B:16:0x013b] A[DONT_GENERATE, DONT_INLINE]
  0x0181: PHI (r22v3 boolean) = (r22v2 boolean), (r22v4 boolean) binds: [B:19:0x017f, B:16:0x013b] A[DONT_GENERATE, DONT_INLINE]
  0x0181: PHI (r23v5 byte[]) = (r23v4 byte[]), (r23v6 byte[]) binds: [B:19:0x017f, B:16:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:27:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:28:0x01df  */
    /* JADX WARN: Code duplicated, block: B:31:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:34:0x0216  */
    /* JADX WARN: Code duplicated, block: B:36:0x021b  */
    private static /* synthetic */ Object c(Object[] objArr) throws Throwable {
        boolean z;
        byte[] bArr;
        c cVar;
        boolean z2;
        byte[] bArrE;
        byte[] bArrE2;
        byte[] bArr2;
        com.assaabloy.seos.c.j.r<e> rVarE;
        int i;
        boolean z3;
        int iFreeMemory;
        c cVar2 = (c) objArr[0];
        com.assaabloy.seos.c.c.a aVar = (com.assaabloy.seos.c.c.a) objArr[1];
        com.assaabloy.seos.c.d.d dVar = (com.assaabloy.seos.c.d.d) objArr[2];
        com.assaabloy.seos.c.d.d dVar2 = (com.assaabloy.seos.c.d.d) objArr[3];
        e eVar = (e) objArr[4];
        boolean zBooleanValue = ((Boolean) objArr[5]).booleanValue();
        boolean zBooleanValue2 = ((Boolean) objArr[6]).booleanValue();
        byte[] bArr3 = (byte[]) objArr[7];
        byte[] bArr4 = (byte[]) objArr[8];
        byte[] bArr5 = (byte[]) objArr[9];
        byte[] bArr6 = (byte[]) objArr[10];
        if (cVar2.j != b.e) {
            int i2 = p + 123;
            t = i2 % 128;
            if (i2 % 2 == 0) {
                b(Thread.currentThread().getPriority(), (int) SystemClock.elapsedRealtime(), 743588117, -743588115, new Object[]{cVar2}, (int) Runtime.getRuntime().totalMemory(), (int) Process.getElapsedCpuTime());
                Object[] objArr2 = new Object[1];
                q("䋁띠ꧮꉪ铸襨菸\uf433\ueeff\ue368헬칏샇㕏\u2fd8⁂\u1ad5པǄ穚沚愑寶䱪䛮묿궭\ua634颷贸螪\uf83e\uf282\ue745\ud997툆쒞㤁㎛␆Ẋ፝א羶瀫", 62851 - View.combineMeasuredStates(0, 0), objArr2);
                throw com.assaabloy.seos.c.j.x.c(((String) objArr2[0]).intern());
            }
            b(Thread.currentThread().getPriority(), (int) SystemClock.elapsedRealtime(), 743588117, -743588115, new Object[]{cVar2}, (int) Runtime.getRuntime().totalMemory(), (int) Process.getElapsedCpuTime());
            Object[] objArr3 = new Object[1];
            q("䋁띠ꧮꉪ铸襨菸\uf433\ueeff\ue368헬칏샇㕏\u2fd8⁂\u1ad5པǄ穚沚愑寶䱪䛮묿궭\ua634颷贸螪\uf83e\uf282\ue745\ud997툆쒞㤁㎛␆Ẋ፝א羶瀫", 62851 - View.combineMeasuredStates(0, 0), objArr3);
            throw com.assaabloy.seos.c.j.x.c(((String) objArr3[0]).intern());
        }
        if (com.assaabloy.seos.c.j.j.b(bArr5, cVar2.c.c()) && zBooleanValue2) {
            int i3 = t + 11;
            p = i3 % 128;
            if (i3 % 2 == 0) {
                z = false;
                bArr = bArr6;
                cVar = cVar2;
                KeyNumber keyNumberC = cVar.b.c();
                int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
                if (keyNumberC == ((KeyPermission) e.d((int) Thread.currentThread().getId(), new Object[]{eVar}, -1415338325, (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime(), 1415338326, iFreeMemory2)).keyNumber()) {
                    z3 = cVar.d;
                    iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                    if (z3 == ((KeyPermission) e.d((int) Thread.currentThread().getId(), new Object[]{eVar}, -1415338325, (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime(), 1415338326, iFreeMemory)).isGlobalKey()) {
                        z2 = true;
                    }
                }
                bArrE = com.assaabloy.seos.c.j.l.e(16);
                bArrE2 = com.assaabloy.seos.c.j.l.e(16);
                if (z2) {
                    t = (p + 69) % 128;
                    rVarE = com.assaabloy.seos.c.j.r.a(eVar);
                    bArr2 = bArr;
                } else {
                    bArr2 = bArrE2;
                    bArr4 = bArrE;
                    rVarE = com.assaabloy.seos.c.j.r.e();
                }
                if (!z2) {
                    t = (p + 67) % 128;
                    dVar = dVar2;
                }
                cVar.d(com.assaabloy.seos.c.a.d.c(aVar, dVar, EncryptionAlgorithm.AES_128, HashAlgorithm.SHA_256, new com.assaabloy.seos.c.a.a(bArr3, cVar.c.c(), bArr4, bArr2), zBooleanValue), rVarE);
                i = t + 121;
                p = i % 128;
                if (i % 2 == 0) {
                    return Boolean.valueOf(z2);
                }
                throw null;
            }
            KeyNumber keyNumberC2 = cVar2.b.c();
            int iFreeMemory3 = (int) Runtime.getRuntime().freeMemory();
            cVar = cVar2;
            z = false;
            bArr = bArr6;
            int i4 = 94 / 0;
            if (keyNumberC2 == ((KeyPermission) e.d((int) Thread.currentThread().getId(), new Object[]{eVar}, -1415338325, (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime(), 1415338326, iFreeMemory3)).keyNumber()) {
                z3 = cVar.d;
                iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                if (z3 == ((KeyPermission) e.d((int) Thread.currentThread().getId(), new Object[]{eVar}, -1415338325, (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime(), 1415338326, iFreeMemory)).isGlobalKey()) {
                    z2 = true;
                }
            }
            bArrE = com.assaabloy.seos.c.j.l.e(16);
            bArrE2 = com.assaabloy.seos.c.j.l.e(16);
            if (z2) {
                t = (p + 69) % 128;
                rVarE = com.assaabloy.seos.c.j.r.a(eVar);
                bArr2 = bArr;
            } else {
                bArr2 = bArrE2;
                bArr4 = bArrE;
                rVarE = com.assaabloy.seos.c.j.r.e();
            }
            if (!z2) {
                t = (p + 67) % 128;
                dVar = dVar2;
            }
            cVar.d(com.assaabloy.seos.c.a.d.c(aVar, dVar, EncryptionAlgorithm.AES_128, HashAlgorithm.SHA_256, new com.assaabloy.seos.c.a.a(bArr3, cVar.c.c(), bArr4, bArr2), zBooleanValue), rVarE);
            i = t + 121;
            p = i % 128;
            if (i % 2 == 0) {
                return Boolean.valueOf(z2);
            }
            throw null;
        }
        z = false;
        bArr = bArr6;
        cVar = cVar2;
        z2 = z;
        bArrE = com.assaabloy.seos.c.j.l.e(16);
        bArrE2 = com.assaabloy.seos.c.j.l.e(16);
        if (z2) {
            t = (p + 69) % 128;
            rVarE = com.assaabloy.seos.c.j.r.a(eVar);
            bArr2 = bArr;
        } else {
            bArr2 = bArrE2;
            bArr4 = bArrE;
            rVarE = com.assaabloy.seos.c.j.r.e();
        }
        if (!z2) {
            t = (p + 67) % 128;
            dVar = dVar2;
        }
        cVar.d(com.assaabloy.seos.c.a.d.c(aVar, dVar, EncryptionAlgorithm.AES_128, HashAlgorithm.SHA_256, new com.assaabloy.seos.c.a.a(bArr3, cVar.c.c(), bArr4, bArr2), zBooleanValue), rVarE);
        i = t + 121;
        p = i % 128;
        if (i % 2 == 0) {
            return Boolean.valueOf(z2);
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{70, 124, 70, 66};
        $$b = 241;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException k() throws Throwable {
        Object[] objArr = new Object[1];
        q("䋄ࣜ훟鲑檚ゞﺹ䒌ኋ\ud873ꙵ汇㨒耷丱ᐔ\ue206ꠖ矦㷨诏冝ι\ue5ba뎟禄읥赠孖⅐\uef20땷̄줜霌披⣻\uf6d8볈ધ킻麏撄㉪\uf871䙄ీ\uda2eꀹ渷㑈舒䧹ួ\uddc2ꯐ熺㿱薃厜\u196f\ue765굈筒섲輬", 18959 - KeyEvent.normalizeMetaState(0), objArr);
        IllegalStateException illegalStateException = new IllegalStateException(((String) objArr[0]).intern());
        int i = t + 111;
        p = i % 128;
        if (i % 2 != 0) {
            int i2 = 86 / 0;
        }
        return illegalStateException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a l() throws Throwable {
        t = (p + 17) % 128;
        Object[] objArr = new Object[1];
        r(null, 127 - Color.argb(0, 0, 0, 0), null, "\u0082\u0090\u0082\u0093\u0092\u0087\u008d\u0083\u0086\u0090\u008d\u008c\u0086\u0088\u008b\u0086\u008c\u008d\u008b\u0090\u0089\u0083\u008b\u0090\u008c\u0082\u009f\u0090\u0084\u0089\u0086\u0090\u0084\u008e\u0086\u009e\u0082\u009d\u008b\u0082\u0083\u0082\u0085\u0086\u0082\u008a\u0089\u0088\u0088\u0082\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081", objArr);
        a aVarD = com.assaabloy.seos.c.j.x.d(((String) objArr[0]).intern());
        int i = p + 27;
        t = i % 128;
        if (i % 2 != 0) {
            return aVarD;
        }
        throw null;
    }

    private com.assaabloy.seos.access.internal.b.o m() throws Throwable {
        p = (t + 73) % 128;
        com.assaabloy.seos.c.j.r<com.assaabloy.seos.access.internal.b.o> rVar = this.g;
        if (rVar.b()) {
            com.assaabloy.seos.access.internal.b.o oVarC = rVar.c();
            t = (p + 121) % 128;
            return oVarC;
        }
        int i = p + 73;
        t = i % 128;
        if (i % 2 == 0) {
            Object[] objArr = new Object[1];
            r(null, 96 >>> (AudioTrack.getMinVolume() > 1.0f ? 1 : (AudioTrack.getMinVolume() == 1.0f ? 0 : -1)), null, "\u0082\u0090\u0082\u0093\u0092\u0087\u008d\u0083\u0086\u0090\u008d\u008c\u0086\u0088\u008b\u0086\u008c\u008d\u008b\u0090\u0089\u0083\u008b\u0090\u008c\u0082\u009f\u0090\u0084\u0089\u0086\u0090\u0084\u008e\u0086\u009e\u0082\u009d\u008b\u0082\u0083\u0082\u0085\u0086\u0082\u008a\u0089\u0088\u0088\u0082\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081", objArr);
            throw com.assaabloy.seos.c.j.x.d(((String) objArr[0]).intern());
        }
        Object[] objArr2 = new Object[1];
        r(null, 127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), null, "\u0082\u0090\u0082\u0093\u0092\u0087\u008d\u0083\u0086\u0090\u008d\u008c\u0086\u0088\u008b\u0086\u008c\u008d\u008b\u0090\u0089\u0083\u008b\u0090\u008c\u0082\u009f\u0090\u0084\u0089\u0086\u0090\u0084\u008e\u0086\u009e\u0082\u009d\u008b\u0082\u0083\u0082\u0085\u0086\u0082\u008a\u0089\u0088\u0088\u0082\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081", objArr2);
        throw com.assaabloy.seos.c.j.x.d(((String) objArr2[0]).intern());
    }

    private void n() {
        int i = t + 91;
        p = i % 128;
        int i2 = i % 2;
        this.c = com.assaabloy.seos.c.j.r.e();
        this.b = com.assaabloy.seos.c.j.r.e();
        this.d = false;
        this.f = com.assaabloy.seos.c.j.r.e();
        this.h = com.assaabloy.seos.c.j.r.e();
        this.j = b.c;
        t = (p + 1) % 128;
    }

    public final com.assaabloy.seos.c.j.r<e> d() {
        int i = t + 3;
        p = i % 128;
        int i2 = i % 2;
        com.assaabloy.seos.c.j.r<e> rVar = this.a;
        if (i2 != 0) {
            int i3 = 39 / 0;
        }
        return rVar;
    }

    public final void e(byte[] bArr) throws Throwable {
        if (this.j == b.b) {
            this.f = com.assaabloy.seos.c.j.r.a(bArr);
            this.j = b.a;
            int i = t + 109;
            p = i % 128;
            if (i % 2 != 0) {
                int i2 = 67 / 0;
                return;
            }
            return;
        }
        p = (t + 97) % 128;
        int priority = Thread.currentThread().getPriority();
        b(priority, (int) SystemClock.elapsedRealtime(), 743588117, -743588115, new Object[]{this}, (int) Runtime.getRuntime().totalMemory(), (int) Process.getElapsedCpuTime());
        Object[] objArr = new Object[1];
        q("䋔꿞颊蕔\uf600\ue0c4춍㸍⬯ᗨڡ猹尭件뮤ꑽ酶菿\ueca9\ud973쨯㓮⇖ኜ罒桓嫄䞛끃鴙迁\uf886\ue55f홻살ⷣḻ୷痺暨卭밦껭鯏蒟\uf15b\ue250쳂㦟⩟ᜄǎ犗当䡸몵\ua7ef逺", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 60733, objArr);
        throw com.assaabloy.seos.c.j.x.c(((String) objArr[0]).intern());
    }

    public final void f() {
        int priority = Thread.currentThread().getPriority();
        b(priority, (int) SystemClock.elapsedRealtime(), 743588117, -743588115, new Object[]{this}, (int) Runtime.getRuntime().totalMemory(), (int) Process.getElapsedCpuTime());
    }

    public final com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.o> g() {
        int i = t;
        com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.o> rVar = this.i;
        int i2 = i + 63;
        p = i2 % 128;
        if (i2 % 2 == 0) {
            return rVar;
        }
        throw null;
    }

    public final boolean h() {
        int i = (t + 55) % 128;
        p = i;
        boolean z = this.e;
        int i2 = i + 125;
        t = i2 % 128;
        if (i2 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final boolean i() {
        t = (p + 23) % 128;
        boolean zB = this.g.b();
        int i = p + 69;
        t = i % 128;
        if (i % 2 == 0) {
            int i2 = 7 / 0;
        }
        return zB;
    }

    public final void j() {
        int i = t + 113;
        p = i % 128;
        if (i % 2 == 0) {
            m().e();
        } else {
            m().e();
            int i2 = 2 / 0;
        }
    }

    public final boolean o() {
        t = (p + 91) % 128;
        if (this.j != b.c) {
            t = (p + 59) % 128;
            return true;
        }
        p = (t + 83) % 128;
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:51:0x01f7  */
    private static void q(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        long j;
        int i2 = ($11 + 47) % 128;
        $10 = i2;
        if (str != null) {
            int i3 = i2 + 53;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        int i4 = 0;
        jVar.d = 0;
        while (true) {
            int i5 = jVar.d;
            if (i5 >= cArr.length) {
                break;
            }
            int i10 = $10 + 65;
            $11 = i10 % 128;
            int i11 = i10 % 2;
            Class cls = Integer.TYPE;
            if (i11 == 0) {
                char c = cArr[i5];
                try {
                    Object[] objArr2 = new Object[3];
                    objArr2[2] = jVar;
                    objArr2[1] = jVar;
                    objArr2[i4] = Integer.valueOf(c);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                    if (objE == null) {
                        int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1236;
                        int i12 = 20 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        j = -7096014240360990763L;
                        char bitsPerPixel = (char) ((-1) - ImageFormat.getBitsPerPixel(i4));
                        byte b2 = (byte) i4;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, i12, bitsPerPixel, 699471353, false, $$c(b2, b3, (byte) (b3 + 3)), new Class[]{cls, Object.class, Object.class});
                    } else {
                        j = -7096014240360990763L;
                    }
                    jArr[i5] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() | (m ^ j);
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = jVar;
                    objArr3[i4] = jVar;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                    if (objE2 == null) {
                        int i13 = i4;
                        byte b4 = (byte) i13;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 977, 19 - KeyEvent.getDeadChar(i13, i13), (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 8784), 15327058, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
            } else {
                Object[] objArr4 = {Integer.valueOf(cArr[i5]), jVar, jVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE3 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Color.red(0) + 1236, TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 699471353, false, $$c(b10, b11, (byte) (b11 + 3)), new Class[]{cls, Object.class, Object.class});
                }
                jArr[i5] = ((Long) ((Method) objE3).invoke(null, objArr4)).longValue() ^ (m ^ (-7096014240360990763L));
                Object[] objArr5 = {jVar, jVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE4 == null) {
                    byte b12 = (byte) 0;
                    byte b13 = b12;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 977, ExpandableListView.getPackedPositionChild(0L) + 20, (char) (8785 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), 15327058, false, $$c(b12, b13, b13), new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            $11 = ($10 + 47) % 128;
            i4 = 0;
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr2 = new char[length];
        jVar.d = 0;
        while (true) {
            int i14 = jVar.d;
            if (i14 >= cArr.length) {
                objArr[0] = new String(cArr2);
                return;
            }
            cArr2[i14] = (char) jArr[i14];
            Object[] objArr6 = {jVar, jVar};
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE5 == null) {
                byte b14 = (byte) 0;
                byte b15 = b14;
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(976 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 19 - Color.blue(0), (char) (8784 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 15327058, false, $$c(b14, b15, b15), new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    private static void r(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
        String str3 = str2;
        int i2 = $11;
        int i3 = i2 + 93;
        $10 = i3 % 128;
        Object bytes = str3;
        if (i3 % 2 != 0) {
            int i4 = 72 / 0;
            if (str3 != null) {
                bytes = str3;
                $10 = (i2 + 79) % 128;
                bytes = str3.getBytes("ISO-8859-1");
            }
        } else if (str3 != null) {
            bytes = str3;
            $10 = (i2 + 79) % 128;
            bytes = str3.getBytes("ISO-8859-1");
        }
        bytes = str3;
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr = o;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 282, 46 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i5++;
                    $11 = ($10 + 119) % 128;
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
        Object[] objArr3 = {Integer.valueOf(k)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1677 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 20, (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 8384), 716742762, false, $$c(b2, b3, (byte) (b3 + 2)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (n) {
            $10 = ($11 + 25) % 128;
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr3 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i10 = iVar.a;
                int i11 = iVar.d;
                if (i10 >= i11) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                cArr3[i10] = (char) (cArr[bArr[(i11 - 1) - i10] + i] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(236 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 46 - View.resolveSize(0, 0), (char) (41137 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else if (l) {
            int i12 = $11 + 117;
            $10 = i12 % 128;
            int i13 = i12 % 2;
            int length3 = charArray.length;
            iVar.d = length3;
            char[] cArr4 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i14 = iVar.a;
                int i15 = iVar.d;
                if (i14 >= i15) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i14] = (char) (cArr[charArray[(i15 - 1) - i14] - i] - iIntValue);
                Object[] objArr5 = {iVar, iVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 237, 47 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (41137 - (ViewConfiguration.getEdgeSlop() >> 16)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                $10 = ($11 + 9) % 128;
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr5 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i16 = iVar.a;
                int i17 = iVar.d;
                if (i16 >= i17) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i16] = (char) (cArr[iArr[(i17 - 1) - i16] - i] - iIntValue);
                    iVar.a = i16 + 1;
                }
            }
        }
    }

    public final void a(KeyNumber keyNumber, boolean z, EccKeyPair eccKeyPair, byte[] bArr) {
        p = (t + 57) % 128;
        int priority = Thread.currentThread().getPriority();
        int i = (int) Runtime.getRuntime().totalMemory();
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        b(priority, (int) SystemClock.elapsedRealtime(), 743588117, -743588115, new Object[]{this}, i, elapsedCpuTime);
        this.b = com.assaabloy.seos.c.j.r.a(keyNumber);
        this.d = z;
        this.h = com.assaabloy.seos.c.j.r.a(eccKeyPair);
        this.f = com.assaabloy.seos.c.j.r.a(bArr);
        this.g = com.assaabloy.seos.c.j.r.e();
        this.j = b.d;
        t = (p + 113) % 128;
    }

    public final void d(e eVar, SymmetricKey symmetricKey, SymmetricKey symmetricKey2, com.assaabloy.seos.c.j.r<SymmetricKey> rVar, com.assaabloy.seos.c.j.r<SymmetricKey> rVar2, byte[] bArr) throws Throwable {
        int i = p;
        t = (i + 87) % 128;
        if (this.j.h) {
            d(new SessionEstablishmentResult(EncryptionAlgorithm.AES_128, new KeyDerivationResult(symmetricKey, symmetricKey2, rVar.d(), rVar2.d()), bArr).sessionCrypto(), com.assaabloy.seos.c.j.r.a(eVar));
            int i2 = t + 79;
            p = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 50 / 0;
                return;
            }
            return;
        }
        int i4 = i + 11;
        t = i4 % 128;
        if (i4 % 2 == 0) {
            int priority = Thread.currentThread().getPriority();
            b(priority, (int) SystemClock.elapsedRealtime(), 743588117, -743588115, new Object[]{this}, (int) Runtime.getRuntime().totalMemory(), (int) Process.getElapsedCpuTime());
            Object[] objArr = new Object[1];
            q("䋇\uf3b4‱囍蜄㖲樾風줢羮걆\ue2d4፞䇊\uf677⓿唶诮㡰椉龗찆ʐ댭\ue1bbᘳ䓬\uf532⯓塇軀㽎淓ꉫ킴ţ럧\ue498ᔕ䮚\uf81d⺆弮趬쉪炳ꅊퟔр뫆\ueb4b᧨乡ﲫ\u2d73戍邛섇瞟", 45433 >>> (KeyEvent.getMaxKeyCode() % 124), objArr);
            throw com.assaabloy.seos.c.j.x.c(((String) objArr[0]).intern());
        }
        int priority2 = Thread.currentThread().getPriority();
        b(priority2, (int) SystemClock.elapsedRealtime(), 743588117, -743588115, new Object[]{this}, (int) Runtime.getRuntime().totalMemory(), (int) Process.getElapsedCpuTime());
        Object[] objArr2 = new Object[1];
        q("䋇\uf3b4‱囍蜄㖲樾風줢羮걆\ue2d4፞䇊\uf677⓿唶诮㡰椉龗찆ʐ댭\ue1bbᘳ䓬\uf532⯓塇軀㽎淓ꉫ킴ţ럧\ue498ᔕ䮚\uf81d⺆弮趬쉪炳ꅊퟔр뫆\ueb4b᧨乡ﲫ\u2d73戍邛섇瞟", 45433 - (KeyEvent.getMaxKeyCode() >> 16), objArr2);
        throw com.assaabloy.seos.c.j.x.c(((String) objArr2[0]).intern());
    }

    public final void b(KeyNumber keyNumber, boolean z, byte[] bArr) {
        t = (p + 47) % 128;
        int priority = Thread.currentThread().getPriority();
        int i = (int) Runtime.getRuntime().totalMemory();
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        b(priority, (int) SystemClock.elapsedRealtime(), 743588117, -743588115, new Object[]{this}, i, elapsedCpuTime);
        this.b = com.assaabloy.seos.c.j.r.a(keyNumber);
        this.d = z;
        this.c = com.assaabloy.seos.c.j.r.a(bArr);
        this.j = b.e;
        p = (t + 87) % 128;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        com.assaabloy.seos.access.internal.b.o oVar = (com.assaabloy.seos.access.internal.b.o) objArr[0];
        int i = p + 1;
        t = i % 128;
        int i2 = i % 2;
        com.assaabloy.seos.c.j.r rVarE = com.assaabloy.seos.c.j.r.e(oVar.a().kekKeyPair());
        if (i2 == 0) {
            int i3 = 70 / 0;
        }
        int i4 = p + 91;
        t = i4 % 128;
        if (i4 % 2 != 0) {
            return rVarE;
        }
        throw null;
    }

    public final byte[] e(com.assaabloy.seos.c.d.b bVar, byte[] bArr) throws Throwable {
        com.assaabloy.seos.access.internal.b.o oVarC = this.g.c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.k
            @Override // com.assaabloy.seos.c.j.q
            public final Object get() {
                return c.l();
            }
        });
        this.e = true;
        try {
            com.assaabloy.seos.access.internal.b.f fVarA = com.assaabloy.seos.access.internal.b.f.a(bArr);
            HashSet hashSet = new HashSet();
            Iterator it = Collections.unmodifiableList(fVarA.b).iterator();
            while (it.hasNext()) {
                if (!hashSet.add(((com.assaabloy.seos.access.internal.b.j) it.next()).a)) {
                    t = (p + 103) % 128;
                    Object[] objArr = new Object[1];
                    r(null, (Process.myTid() >> 22) + SignalFilter.MAX_RSSI, null, "\u0088\u0090\u0083\u0082\u008f\u008e\u008d\u0086\u008a\u008c\u008b\u008a\u0089\u0088\u0088\u0082\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0088\u0086\u0082\u0090\u0089\u0083\u008b\u0093\u0092\u0084\u0091", objArr);
                    throw com.assaabloy.seos.c.j.x.h(((String) objArr[0]).intern());
                }
            }
            com.assaabloy.seos.access.internal.b.j jVarB = fVarA.b(com.assaabloy.seos.access.internal.b.f.b.MAC);
            com.assaabloy.seos.access.internal.b.j jVarB2 = fVarA.b(com.assaabloy.seos.access.internal.b.f.b.CRYPTOGRAM);
            if (jVarB == null) {
                Object[] objArr2 = new Object[1];
                q("䋋櫔ዣ㪟\ue2be誸늓娣ɰ⩂퉌勺ꈒ䨃珩ᯨ쏓\uebab鎤", (ViewConfiguration.getFadingEdgeLength() >> 16) + 10259, objArr2);
                throw com.assaabloy.seos.c.j.x.i(((String) objArr2[0]).intern());
            }
            if (jVarB2 != null) {
                if (com.assaabloy.seos.c.j.j.b(ArrayUtils.copy(jVarB.b), oVarC.d(bVar.p(), Arrays.copyOf(bArr, bArr.length - jVarB.e().length)))) {
                    try {
                        return oVarC.d(ArrayUtils.copy(jVarB2.b));
                    } catch (SeosException e) {
                        throw com.assaabloy.seos.c.j.x.h(e.getMessage());
                    }
                }
                p = (t + 81) % 128;
                Object[] objArr3 = new Object[1];
                q("䋅ञ픅ꄎ活㤻蔨內ᵳ\ue968땣Ļ쵿饤敷㆒ﶗ䦕ᖻ\ue1bb", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19448, objArr3);
                throw com.assaabloy.seos.c.j.x.h(((String) objArr3[0]).intern());
            }
            p = (t + 37) % 128;
            Object[] objArr4 = new Object[1];
            r(null, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 126, null, "\u0090\u008c\u0082\u0088\u0082\u0085\u0092\u0086\u0090\u008d\u008c\u0086\u008a\u0089\u0090\u0086\u009c\u009b\u0095\u009a\u0099\u0098\u0097\u0096\u0095\u0094", objArr4);
            throw com.assaabloy.seos.c.j.x.i(((String) objArr4[0]).intern());
        } catch (Exception unused) {
            Object[] objArr5 = new Object[1];
            r(null, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 126, null, "\u0090\u0083\u0082\u0085\u0085\u008d\u0083\u008c\u008b\u0086\u0088\u0090\u0083\u0082\u008f\u008e\u008d\u0086\u008a\u008c\u008b\u008a\u0089\u0088\u0088\u0082\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081", objArr5);
            throw com.assaabloy.seos.c.j.x.h(((String) objArr5[0]).intern());
        }
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        c cVar = (c) objArr[0];
        int i = t + 23;
        int i2 = i % 128;
        p = i2;
        int i3 = i % 2;
        com.assaabloy.seos.c.j.r<EccKeyPair> rVar = cVar.h;
        if (i3 != 0) {
            int i4 = 77 / 0;
        }
        t = (i2 + 27) % 128;
        return rVar;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        c cVar = (c) objArr[0];
        KeyNumber keyNumber = (KeyNumber) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        EccKeyPair eccKeyPair = (EccKeyPair) objArr[3];
        t = (p + 35) % 128;
        int priority = Thread.currentThread().getPriority();
        int i = (int) Runtime.getRuntime().totalMemory();
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        b(priority, (int) SystemClock.elapsedRealtime(), 743588117, -743588115, new Object[]{cVar}, i, elapsedCpuTime);
        cVar.b = com.assaabloy.seos.c.j.r.a(keyNumber);
        cVar.d = zBooleanValue;
        cVar.h = com.assaabloy.seos.c.j.r.a(eccKeyPair);
        cVar.g = com.assaabloy.seos.c.j.r.e();
        cVar.j = b.b;
        int i2 = t + 89;
        p = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final com.assaabloy.seos.c.j.r<byte[]> a() {
        int i = (p + 21) % 128;
        t = i;
        com.assaabloy.seos.c.j.r<byte[]> rVar = this.f;
        int i2 = i + 105;
        p = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 32 / 0;
        }
        return rVar;
    }

    public final byte[] a(byte[] bArr, StatusWord statusWord) throws Throwable {
        com.assaabloy.seos.access.internal.b.j[] jVarArr;
        com.assaabloy.seos.access.internal.b.o oVarC = this.g.c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.r
            @Override // com.assaabloy.seos.c.j.q
            public final Object get() {
                return c.k();
            }
        });
        com.assaabloy.seos.access.internal.b.j jVarE = com.assaabloy.seos.access.internal.b.j.e(com.assaabloy.seos.access.internal.b.f.b.STATUS_WORD, statusWord.toBytes());
        if (bArr.length == 0) {
            int i = p;
            int i2 = i + 41;
            t = i2 % 128;
            if (i2 % 2 == 0) {
                jVarArr = new com.assaabloy.seos.access.internal.b.j[0];
                jVarArr[1] = jVarE;
            } else {
                jVarArr = new com.assaabloy.seos.access.internal.b.j[]{jVarE};
            }
            t = (i + 125) % 128;
        } else {
            jVarArr = new com.assaabloy.seos.access.internal.b.j[]{com.assaabloy.seos.access.internal.b.j.e(com.assaabloy.seos.access.internal.b.f.b.CRYPTOGRAM, oVarC.b(bArr)), jVarE};
        }
        com.assaabloy.seos.access.internal.b.f fVar = new com.assaabloy.seos.access.internal.b.f(jVarArr);
        fVar.b.add(com.assaabloy.seos.access.internal.b.j.e(com.assaabloy.seos.access.internal.b.f.b.MAC, oVarC.a(fVar.d())));
        return fVar.d();
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        c cVar = (c) objArr[0];
        cVar.a = com.assaabloy.seos.c.j.r.e();
        com.assaabloy.seos.c.j.r<com.assaabloy.seos.access.internal.b.o> rVar = cVar.g;
        if (rVar.b()) {
            int i = p + 77;
            t = i % 128;
            if (i % 2 != 0) {
                KeyDerivationResult keyDerivationResultDerivationResult = rVar.c().a().derivationResult();
                keyDerivationResultDerivationResult.encryptionKey().destroy();
                keyDerivationResultDerivationResult.macKey().destroy();
                if (keyDerivationResultDerivationResult.kekEncryptionKey() != null) {
                    keyDerivationResultDerivationResult.kekEncryptionKey().destroy();
                    keyDerivationResultDerivationResult.kekMacKey().destroy();
                    t = (p + 11) % 128;
                }
            } else {
                KeyDerivationResult keyDerivationResultDerivationResult2 = rVar.c().a().derivationResult();
                keyDerivationResultDerivationResult2.encryptionKey().destroy();
                keyDerivationResultDerivationResult2.macKey().destroy();
                keyDerivationResultDerivationResult2.kekEncryptionKey();
                throw null;
            }
        }
        cVar.g = com.assaabloy.seos.c.j.r.e();
        cVar.e = false;
        cVar.n();
        return null;
    }

    public final boolean b() {
        p = (t + 57) % 128;
        boolean zBooleanValue = ((Boolean) this.a.c(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.p
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return c.e((e) obj);
            }
        }).c(Boolean.FALSE)).booleanValue();
        t = (p + 95) % 128;
        return zBooleanValue;
    }

    public final byte[] b(byte[] bArr) {
        int i = t + 59;
        p = i % 128;
        int i2 = i % 2;
        byte[] bArrG = m().g(bArr);
        if (i2 != 0) {
            int i3 = 67 / 0;
        }
        t = (p + 105) % 128;
        return bArrG;
    }

    public final boolean c(KeyNumber keyNumber) {
        int i = p + 61;
        t = i % 128;
        int i2 = i % 2;
        Object[] objArr = {this.b, keyNumber};
        int iMyPid = Process.myPid();
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        long j = Runtime.getRuntime().totalMemory();
        if (i2 != 0) {
            return ((Boolean) com.assaabloy.seos.c.j.r.c((int) j, -1193765318, (int) SystemClock.elapsedRealtime(), objArr, 1193765320, iUptimeMillis, iMyPid)).booleanValue();
        }
        ((Boolean) com.assaabloy.seos.c.j.r.c((int) j, -1193765318, (int) SystemClock.elapsedRealtime(), objArr, 1193765320, iUptimeMillis, iMyPid)).booleanValue();
        throw null;
    }

    public final byte[] c(byte[] bArr) {
        int i = p + 5;
        t = i % 128;
        int i2 = i % 2;
        byte[] bArrC = m().c(bArr);
        if (i2 == 0) {
            int i3 = 81 / 0;
        }
        p = (t + 43) % 128;
        return bArrC;
    }

    public final void a(com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.o> rVar) {
        int i = t + 101;
        int i2 = i % 128;
        p = i2;
        if (i % 2 == 0) {
            this.i = rVar;
            t = (i2 + 117) % 128;
        } else {
            this.i = rVar;
            throw null;
        }
    }

    public final com.assaabloy.seos.c.j.r<EccKeyPair> c() {
        Object[] objArr = {this};
        return (com.assaabloy.seos.c.j.r) b((int) Thread.currentThread().getId(), Thread.currentThread().getPriority(), -487398491, 487398491, objArr, Process.myUid(), (int) Runtime.getRuntime().freeMemory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean e(e eVar) {
        p = (t + 105) % 128;
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        Boolean boolValueOf = Boolean.valueOf(((KeyPermission) e.d((int) Thread.currentThread().getId(), new Object[]{eVar}, -1415338325, (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime(), 1415338326, iFreeMemory)).isGlobalKey());
        int i = p + 121;
        t = i % 128;
        if (i % 2 != 0) {
            return boolValueOf;
        }
        throw null;
    }

    public final com.assaabloy.seos.c.j.r<SymmetricKeyPair> e() {
        Object[] objArr = {this};
        return (com.assaabloy.seos.c.j.r) b(new Random().nextInt(), Process.myTid(), 1855996733, -1855996728, objArr, (int) Runtime.getRuntime().maxMemory(), (int) SystemClock.elapsedRealtime());
    }

    private void d(com.assaabloy.seos.access.internal.b.o oVar, com.assaabloy.seos.c.j.r<e> rVar) {
        int i = p + 9;
        t = i % 128;
        if (i % 2 != 0) {
            this.g = com.assaabloy.seos.c.j.r.a(oVar);
            this.a = rVar;
            n();
            p = (t + 37) % 128;
            return;
        }
        this.g = com.assaabloy.seos.c.j.r.a(oVar);
        this.a = rVar;
        n();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.assaabloy.seos.c.j.r d(com.assaabloy.seos.access.internal.b.o oVar) {
        Object[] objArr = {oVar};
        return (com.assaabloy.seos.c.j.r) b((int) Process.getElapsedCpuTime(), new Random().nextInt(), -1440520165, 1440520166, objArr, Process.myTid(), (int) Thread.currentThread().getId());
    }

    public final boolean d(com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.d.d dVar, com.assaabloy.seos.c.d.d dVar2, e eVar, boolean z, boolean z2, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        Object[] objArr = {this, aVar, dVar, dVar2, eVar, Boolean.valueOf(z), Boolean.valueOf(z2), bArr, bArr2, bArr3, bArr4};
        return ((Boolean) b(Process.myPid(), Thread.activeCount(), -1186312282, 1186312286, objArr, (int) Runtime.getRuntime().maxMemory(), (int) Process.getStartElapsedRealtime())).booleanValue();
    }

    public final void d(KeyNumber keyNumber, boolean z, EccKeyPair eccKeyPair) {
        Object[] objArr = {this, keyNumber, Boolean.valueOf(z), eccKeyPair};
        b(Thread.activeCount(), (int) Process.getElapsedCpuTime(), -1527782557, 1527782560, objArr, (int) Process.getElapsedCpuTime(), (int) SystemClock.uptimeMillis());
    }
}
