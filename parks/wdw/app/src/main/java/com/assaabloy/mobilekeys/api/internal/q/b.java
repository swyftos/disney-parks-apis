package com.assaabloy.mobilekeys.api.internal.q;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.statistics.z;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.security.InvalidKeyException;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.util.encoders.DecoderException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public abstract class b implements s {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int b;
    private static char[] c;
    private static int e;

    @NotNull
    private final Log4KeysLogger a;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, byte r7, byte r8) {
        /*
            int r6 = r6 + 4
            int r7 = r7 * 2
            int r0 = 1 - r7
            int r8 = 120 - r8
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.q.b.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L16
            r3 = r1
            r4 = r2
            r1 = r8
            r8 = r6
            goto L2d
        L16:
            r3 = r2
        L17:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L26:
            r3 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r1
            r1 = r5
        L2d:
            int r6 = r6 + r1
            r1 = r8
            r8 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.b.$$c(short, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        e = 0;
        b = 1;
        c = new char[]{31699, 31655, 31642, 31640, 31666, 31673, 31622, 31622, 31619, 31644, 31641, 31670, 31671, 31646, 31617, 31674, 31668, 31643, 31671, 31675, 31643, 31638, 31642, 31638, 31666, 31667, 31642, 31616, 31647, 31639, 31642, 31462, 31522, 31499, 31514, 31535, 31496, 31478, 31479, 31522, 31446, 31444, 31441, 31442, 31442, 31447, 31445, 31522, 31446, 31441, 31440, 31522, 31441, 31604, 31462, 31448, 31453, 31451, 31447, 31477, 31485, 31428, 31482, 31477, 31452, 31451, 31453, 31432, 31431, 31429, 31485, 31478, 31450, 31453, 31451, 31477, 31484, 31433, 31433, 31430, 31455, 31452};
    }

    public b() throws Throwable {
        try {
            Object[] objArr = {b.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.a = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(704 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 42 - (ViewConfiguration.getTouchSlop() >> 8), (char) ((Process.myTid() >> 22) + 4770), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private static void b(z zVar) {
        b = (e + 103) % 128;
        MobileKeys mobileKeys = MobileKeysApi.getInstance().getMobileKeys();
        com.assaabloy.mobilekeys.api.internal.j jVar = mobileKeys instanceof com.assaabloy.mobilekeys.api.internal.j ? (com.assaabloy.mobilekeys.api.internal.j) mobileKeys : null;
        if (jVar != null) {
            e = (b + 125) % 128;
            com.assaabloy.mobilekeys.api.internal.statistics.h hVarC = jVar.c();
            if (hVarC != null) {
                hVarC.c(zVar);
                e = (b + 19) % 128;
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{102, 79, -15, 122};
        $$b = 2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x013c A[PHI: r9
  0x013c: PHI (r9v4 char) = (r9v3 char), (r9v15 char) binds: [B:39:0x013a, B:36:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0158 A[Catch: all -> 0x024a, TryCatch #0 {all -> 0x024a, blocks: (B:12:0x0044, B:14:0x0052, B:16:0x0090, B:20:0x00af, B:22:0x00bd, B:23:0x00ee, B:47:0x019c, B:49:0x01b7, B:50:0x01ee, B:53:0x0202, B:55:0x0215, B:56:0x0240, B:41:0x0140, B:43:0x0158, B:44:0x0189), top: B:83:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0199  */
    /* JADX WARN: Code duplicated, block: B:49:0x01b7 A[Catch: all -> 0x024a, TryCatch #0 {all -> 0x024a, blocks: (B:12:0x0044, B:14:0x0052, B:16:0x0090, B:20:0x00af, B:22:0x00bd, B:23:0x00ee, B:47:0x019c, B:49:0x01b7, B:50:0x01ee, B:53:0x0202, B:55:0x0215, B:56:0x0240, B:41:0x0140, B:43:0x0158, B:44:0x0189), top: B:83:0x0044 }] */
    private static void p(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        long j;
        int i;
        char c2;
        Object objE;
        Object objE2;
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
        int i11 = iArr[3];
        char[] cArr = c;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            j = 0;
            char[] cArr2 = new char[length];
            int i12 = 0;
            while (i12 < length) {
                int i13 = i5;
                int i14 = $11 + 35;
                $10 = i14 % 128;
                if (i14 % 2 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE3 == null) {
                            int i15 = 1935 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                            int iIndexOf = 19 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                            char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                            byte b2 = (byte) ($$b - 3);
                            byte b3 = (byte) (b2 + 1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i15, iIndexOf, maxKeyCode, -1365535612, false, $$c(b2, b3, b3), new Class[]{cls});
                        }
                        cArr2[i12] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    bArr = bArr;
                    i2 = i2;
                    Object[] objArr3 = {Integer.valueOf(cArr[i12])};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE4 == null) {
                        int iAlpha = 1934 - Color.alpha(i2);
                        int bitsPerPixel = 19 - ImageFormat.getBitsPerPixel(i2);
                        char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
                        byte b4 = (byte) ($$b - 3);
                        byte b5 = (byte) (b4 + 1);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iAlpha, bitsPerPixel, cAxisFromString, -1365535612, false, $$c(b4, b5, b5), new Class[]{cls});
                    }
                    cArr2[i12] = ((Character) ((Method) objE4).invoke(null, objArr3)).charValue();
                    i12++;
                }
                i5 = i13;
                i2 = i2;
                bArr = bArr;
            }
            cArr = cArr2;
        } else {
            j = 0;
        }
        byte[] bArr2 = bArr;
        int i16 = i2;
        int i17 = i5;
        char[] cArr3 = new char[i4];
        System.arraycopy(cArr, i3, cArr3, i16, i4);
        if (bArr2 != null) {
            $10 = ($11 + 125) % 128;
            char[] cArr4 = new char[i4];
            sVar.e = i16;
            char c3 = 0;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i4) {
                    break;
                }
                int i19 = $10 + 125;
                $11 = i19 % 128;
                if (i19 % 2 == 0) {
                    c2 = 1;
                    if (bArr2[i18] == 1) {
                        char c4 = cArr3[i18];
                        Object[] objArr4 = new Object[i17];
                        objArr4[c2] = Integer.valueOf(c3);
                        objArr4[0] = Integer.valueOf(c4);
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE == null) {
                            int size = View.MeasureSpec.getSize(0) + 1659;
                            int iCombineMeasuredStates = 19 - View.combineMeasuredStates(0, 0);
                            char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                            int i20 = $$b;
                            byte b10 = (byte) (i20 - 3);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(size, iCombineMeasuredStates, keyRepeatTimeout, 1956421081, false, $$c(b10, (byte) (b10 + 1), (byte) i20), new Class[]{cls, cls});
                        }
                        cArr4[i18] = ((Character) ((Method) objE).invoke(null, objArr4)).charValue();
                    } else {
                        Object[] objArr5 = {Integer.valueOf(cArr3[i18]), Integer.valueOf(c3)};
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE2 == null) {
                            int i21 = (SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1)) + 1620;
                            int scrollDefaultDelay = 18 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                            char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                            byte b11 = (byte) ($$b - 3);
                            byte b12 = (byte) (b11 + 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i21, scrollDefaultDelay, maximumDrawingCacheSize, -1206098790, false, $$c(b11, b12, (byte) (b12 + 3)), new Class[]{cls, cls});
                        }
                        cArr4[i18] = ((Character) ((Method) objE2).invoke(null, objArr5)).charValue();
                    }
                } else {
                    c2 = 1;
                    if (bArr2[i18] == 1) {
                        char c5 = cArr3[i18];
                        Object[] objArr6 = new Object[i17];
                        objArr6[c2] = Integer.valueOf(c3);
                        objArr6[0] = Integer.valueOf(c5);
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE == null) {
                            int size2 = View.MeasureSpec.getSize(0) + 1659;
                            int iCombineMeasuredStates2 = 19 - View.combineMeasuredStates(0, 0);
                            char keyRepeatTimeout2 = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                            int i22 = $$b;
                            byte b13 = (byte) (i22 - 3);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(size2, iCombineMeasuredStates2, keyRepeatTimeout2, 1956421081, false, $$c(b13, (byte) (b13 + 1), (byte) i22), new Class[]{cls, cls});
                        }
                        cArr4[i18] = ((Character) ((Method) objE).invoke(null, objArr6)).charValue();
                    } else {
                        Object[] objArr7 = {Integer.valueOf(cArr3[i18]), Integer.valueOf(c3)};
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE2 == null) {
                            int i23 = (SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1)) + 1620;
                            int scrollDefaultDelay2 = 18 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                            char maximumDrawingCacheSize2 = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                            byte b14 = (byte) ($$b - 3);
                            byte b15 = (byte) (b14 + 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i23, scrollDefaultDelay2, maximumDrawingCacheSize2, -1206098790, false, $$c(b14, b15, (byte) (b15 + 3)), new Class[]{cls, cls});
                        }
                        cArr4[i18] = ((Character) ((Method) objE2).invoke(null, objArr7)).charValue();
                    }
                }
                c3 = cArr4[sVar.e];
                Object[] objArr8 = {sVar, sVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 421, (Process.myTid() >> 22) + 55, (char) (ViewConfiguration.getTapTimeout() >> 16), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr8);
                i17 = 2;
            }
            cArr3 = cArr4;
        }
        if (i11 > 0) {
            char[] cArr5 = new char[i4];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i4);
            int i24 = i4 - i11;
            System.arraycopy(cArr5, 0, cArr3, i24, i11);
            System.arraycopy(cArr5, i11, cArr3, 0, i24);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i4];
            while (true) {
                sVar.e = i;
                int i25 = sVar.e;
                if (i25 >= i4) {
                    break;
                }
                $10 = ($11 + 63) % 128;
                cArr6[i25] = cArr3[(i4 - i25) - 1];
                i = i25 + 1;
            }
            cArr3 = cArr6;
        }
        if (i10 > 0) {
            int i26 = $10 + 7;
            $11 = i26 % 128;
            if (i26 % 2 == 0) {
                sVar.e = 1;
            } else {
                sVar.e = 0;
            }
            while (true) {
                int i27 = sVar.e;
                if (i27 >= i4) {
                    break;
                }
                cArr3[i27] = (char) (cArr3[i27] - iArr[2]);
                sVar.e = i27 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    @NotNull
    public final e a(@NotNull byte[][] bArr, @Nullable String str) throws Throwable {
        int i = b + 123;
        e = i % 128;
        try {
            if (i % 2 != 0) {
                Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNullExpressionValue(d(com.assaabloy.mobilekeys.api.internal.util.b.c(bArr), str), ResidentOffersDataFactory.EMPTY_STRING);
                throw null;
            }
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            e eVarD = d(com.assaabloy.mobilekeys.api.internal.util.b.c(bArr), str);
            Intrinsics.checkNotNullExpressionValue(eVarD, ResidentOffersDataFactory.EMPTY_STRING);
            int i2 = e + 63;
            b = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 3 / 0;
            }
            return eVarD;
        } catch (ApiException e2) {
            Log4KeysLogger log4KeysLogger = this.a;
            Object[] objArr = new Object[1];
            p(true, null, new int[]{31, 22, 178, 3}, objArr);
            log4KeysLogger.error(((String) objArr[0]).intern(), (Throwable) e2);
            b(new com.assaabloy.mobilekeys.api.internal.statistics.m(com.assaabloy.mobilekeys.api.internal.statistics.m.b.e));
            throw e2;
        } catch (UnsupportedEncodingException e3) {
            Log4KeysLogger log4KeysLogger2 = this.a;
            Object[] objArr2 = new Object[1];
            p(true, null, new int[]{31, 22, 178, 3}, objArr2);
            log4KeysLogger2.error(((String) objArr2[0]).intern(), (Throwable) e3);
            b(new com.assaabloy.mobilekeys.api.internal.statistics.m(com.assaabloy.mobilekeys.api.internal.statistics.m.b.e));
            InternalErrorCode internalErrorCode = InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED;
            Object[] objArr3 = new Object[1];
            p(false, "\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000", new int[]{53, 29, 195, 0}, objArr3);
            throw new ApiException(internalErrorCode, e3, ((String) objArr3[0]).intern(), MobileKeysApiAdditionalErrorCode.ENCRYPT_FILESYSTEM_FAILED);
        }
    }

    @NotNull
    public final byte[] c(@NotNull e eVar) throws ApiException {
        e = (b + 63) % 128;
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            byte[] bArrD = d(eVar);
            Intrinsics.checkNotNullExpressionValue(bArrD, ResidentOffersDataFactory.EMPTY_STRING);
            int i = b + 87;
            e = i % 128;
            if (i % 2 != 0) {
                int i2 = 86 / 0;
            }
            return bArrD;
        } catch (ApiException e2) {
            if (e2.getCause() instanceof InvalidKeyException) {
                b(new com.assaabloy.mobilekeys.api.internal.statistics.d());
                b = (e + 77) % 128;
            }
            throw e2;
        }
    }

    @NotNull
    public final byte[][] e(@NotNull e eVar) throws Throwable {
        e = (b + 79) % 128;
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            byte[] bArrD = d(eVar);
            Intrinsics.checkNotNullExpressionValue(bArrD, ResidentOffersDataFactory.EMPTY_STRING);
            byte[][] bArrB = com.assaabloy.mobilekeys.api.internal.util.b.b(bArrD);
            int i = b + 15;
            e = i % 128;
            if (i % 2 == 0) {
                return bArrB;
            }
            throw null;
        } catch (ApiException e2) {
            b(new com.assaabloy.mobilekeys.api.internal.statistics.m(com.assaabloy.mobilekeys.api.internal.statistics.m.b.c));
            throw e2;
        } catch (UnsupportedEncodingException e3) {
            b(new com.assaabloy.mobilekeys.api.internal.statistics.m(com.assaabloy.mobilekeys.api.internal.statistics.m.b.c));
            Log4KeysLogger log4KeysLogger = this.a;
            Object[] objArr = new Object[1];
            p(false, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001", new int[]{0, 31, 0, 0}, objArr);
            log4KeysLogger.error(((String) objArr[0]).intern(), (Throwable) e3);
            throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e3, (MobileKeysApiAdditionalErrorCode) null);
        } catch (DecoderException e4) {
            b(new com.assaabloy.mobilekeys.api.internal.statistics.m(com.assaabloy.mobilekeys.api.internal.statistics.m.b.c));
            Log4KeysLogger log4KeysLogger2 = this.a;
            Object[] objArr2 = new Object[1];
            p(false, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001", new int[]{0, 31, 0, 0}, objArr2);
            log4KeysLogger2.error(((String) objArr2[0]).intern(), e4);
            throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e4, (MobileKeysApiAdditionalErrorCode) null);
        }
    }
}
