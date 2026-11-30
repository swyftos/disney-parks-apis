package com.assaabloy.mobilekeys.api.internal.q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.domain.AccessAdf;
import com.assaabloy.seos.access.domain.AuthenticationKeysetFlags;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.PrivacyKeysetFlags;
import com.assaabloy.seos.access.domain.WritableSeosObject;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class k implements com.assaabloy.mobilekeys.api.internal.q.e.d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;

    @NotNull
    private static final String b;

    @NotNull
    public static final a c;
    private static final com.assaabloy.seos.c.c.a e;
    private static char[] f;
    private static int[] g;

    @NotNull
    private static final com.assaabloy.mobilekeys.api.internal.statistics.f h;
    private static int i;
    private static long j;
    private static int l;
    private static int m;
    private static int o;

    @NotNull
    private final Context a;

    @NotNull
    private final Log4KeysLogger d;

    public static final class a {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char[] a;
        private static int b;
        private static int c;
        private static int d;
        private static char e;
        private static int f;
        private static int g;
        private static short[] h;
        private static byte[] i;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r5, byte r6, int r7) {
            /*
                int r6 = 101 - r6
                int r5 = r5 * 2
                int r5 = 3 - r5
                int r7 = r7 * 3
                int r0 = 1 - r7
                byte[] r1 = com.assaabloy.mobilekeys.api.internal.q.k.a.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                int r7 = 0 - r7
                if (r1 != 0) goto L17
                r4 = r6
                r6 = r7
                r3 = r2
                goto L29
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r6
                r0[r3] = r4
                int r5 = r5 + 1
                if (r3 != r7) goto L25
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                return r5
            L25:
                int r3 = r3 + 1
                r4 = r1[r5]
            L29:
                int r6 = r6 + r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.k.a.$$c(int, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            g = 0;
            f = 1;
            a = new char[]{62910, 62901, 62951, 62944, 62909, 62974, 62955, 62960, 62945, 62966, 62896, 62968, 62903, 62973, 62912, 62899, 62898, 62964, 62962, 62954, 62975, 62965, 62897, 62900, 62972};
            e = (char) 49164;
            d = 1444140973;
            c = 1280141380;
            b = -2120257591;
            i = new byte[]{-25, -21, 25, -24, -5, 17, SeosApduFactory.INS_CORE_ADMINISTRATION, 25, -5, 19, 31, 82, -85, 91, -84, -96, 66, SeosApduFactory.INS_PUT_DATA, 117, -110, -99, 101, 79, SeosApduFactory.INS_AUTHENTICATE, -107, 101, 74, -74, 98, 108, -108, 44, 44, 44};
        }

        private a() {
        }

        public static final /* synthetic */ g a(Context context) throws Throwable {
            int i2 = g + 105;
            f = i2 % 128;
            if (i2 % 2 == 0) {
                e(context);
                throw null;
            }
            g gVarE = e(context);
            int i3 = f + 93;
            g = i3 % 128;
            if (i3 % 2 == 0) {
                return gVarE;
            }
            throw null;
        }

        private static int c(byte[] bArr, int i2) throws Throwable {
            int i3 = f + 35;
            g = i3 % 128;
            int iA = com.assaabloy.seos.c.j.j.a(bArr, i2, i3 % 2 != 0 ? i2 / 2 : i2 + 2);
            int i4 = f + 71;
            g = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 95 / 0;
            }
            return iA;
        }

        private static com.assaabloy.seos.c.c.e d(byte[] bArr, List<? extends com.assaabloy.seos.c.d.a> list) throws Throwable {
            int iC = c(bArr, 4);
            com.assaabloy.seos.c.c.e eVar = new com.assaabloy.seos.c.c.e(c(c(bArr, 8), list), c(c(bArr, 6), list), iC, MapsKt.emptyMap());
            g = (f + 41) % 128;
            return eVar;
        }

        public static /* synthetic */ Object e(Object[] objArr, int i2, int i3, int i4, int i5, int i10, int i11) {
            int i12 = ~(i11 | i3);
            int i13 = (~i5) | (~i3);
            int i14 = (~i13) | i11;
            int i15 = (~(i3 | i5)) | (~((~i11) | i5)) | (~(i13 | i11));
            int i16 = i5 + i11 + i2 + ((-101282902) * i10) + ((-829309908) * i4);
            int i17 = i16 * i16;
            int i18 = ((i5 * 42798203) - 224002048) + (42798203 * i11) + ((-1233194106) * i12) + (1828579084 * i14) + (1233194106 * i15) + ((-1190395904) * i2) + (1710751744 * i10) + ((-1643118592) * i4) + ((-1134166016) * i17);
            int i19 = (i5 * 1745018779) + 1790267665 + (i11 * 1745018779) + (i12 * (-58)) + (i14 * (-116)) + (i15 * 58) + (i2 * 1745018721) + (i10 * (-1587019414)) + (i4 * (-1871011668)) + (i17 * 1017511936);
            return i18 + ((i19 * i19) * (-1139146752)) != 1 ? e(objArr) : a(objArr);
        }

        static void init$0() {
            $$a = new byte[]{75, SeosApduFactory.INS_REMOVE, 82, -20};
            $$b = 16;
        }

        private static void j(byte b2, int i2, String str, Object[] objArr) throws Throwable {
            int i3;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.f fVar = new com.e.b.f();
            char[] cArr = a;
            char c2 = '0';
            Class cls = Integer.TYPE;
            int i4 = 9;
            int i5 = 2;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i10 = 0;
                while (i10 < length) {
                    int i11 = $10 + i4;
                    $11 = i11 % 128;
                    if (i11 % i5 == 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(cArr[i10])};
                            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
                            if (objE == null) {
                                byte b3 = (byte) 0;
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(2117 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c2), AndroidCharacter.getMirror(c2) - 28, (char) (15338 - Color.blue(0)), 1923600289, false, $$c(b3, (byte) (b3 | 31), b3), new Class[]{cls});
                            }
                            cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                            i10 <<= 1;
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    } else {
                        i4 = i4;
                        i5 = i5;
                        Object[] objArr3 = {Integer.valueOf(cArr[i10])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 2118, Color.alpha(0) + 20, (char) (Color.rgb(0, 0, 0) + 16792554), 1923600289, false, $$c(b4, (byte) (b4 | 31), b4), new Class[]{cls});
                        }
                        cArr2[i10] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i10++;
                    }
                    i4 = i4;
                    i5 = i5;
                    c2 = '0';
                }
                cArr = cArr2;
            }
            int i12 = i4;
            int i13 = i5;
            Object[] objArr4 = {Integer.valueOf(e)};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
            char c3 = '\b';
            if (objE3 == null) {
                byte b5 = (byte) 0;
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - Color.blue(0), 19 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (15338 - (ViewConfiguration.getScrollBarSize() >> 8)), 1923600289, false, $$c(b5, (byte) (b5 | 31), b5), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
            char[] cArr3 = new char[i2];
            if (i2 % 2 != 0) {
                $11 = ($10 + 77) % 128;
                i3 = i2 - 1;
                cArr3[i3] = (char) (charArray[i3] - b2);
            } else {
                i3 = i2;
            }
            char c4 = 1;
            if (i3 > 1) {
                fVar.a = 0;
                while (true) {
                    int i14 = fVar.a;
                    if (i14 >= i3) {
                        break;
                    }
                    char c5 = charArray[i14];
                    fVar.c = c5;
                    char c10 = charArray[i14 + 1];
                    fVar.d = c10;
                    if (c5 == c10) {
                        cArr3[i14] = (char) (c5 - b2);
                        cArr3[i14 + 1] = (char) (c10 - b2);
                        c3 = c3;
                        c4 = c4;
                    } else {
                        Object[] objArr5 = new Object[13];
                        objArr5[12] = fVar;
                        objArr5[11] = Integer.valueOf(cCharValue);
                        objArr5[10] = fVar;
                        objArr5[i12] = fVar;
                        objArr5[c3] = Integer.valueOf(cCharValue);
                        objArr5[7] = fVar;
                        objArr5[6] = fVar;
                        objArr5[5] = Integer.valueOf(cCharValue);
                        objArr5[4] = fVar;
                        objArr5[3] = fVar;
                        objArr5[i13] = Integer.valueOf(cCharValue);
                        objArr5[c4] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                        if (objE4 == null) {
                            int capsMode = 2386 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                            int iIndexOf = 16 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                            char keyRepeatTimeout = (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 4679);
                            Class cls2 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode, iIndexOf, keyRepeatTimeout, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i15 = fVar.j;
                        if (iIntValue == i15) {
                            $10 = ($11 + 19) % 128;
                            Object[] objArr6 = new Object[11];
                            objArr6[10] = fVar;
                            objArr6[i12] = Integer.valueOf(cCharValue);
                            objArr6[c3] = fVar;
                            objArr6[7] = Integer.valueOf(cCharValue);
                            objArr6[6] = Integer.valueOf(cCharValue);
                            objArr6[5] = fVar;
                            objArr6[4] = fVar;
                            objArr6[3] = Integer.valueOf(cCharValue);
                            objArr6[i13] = Integer.valueOf(cCharValue);
                            objArr6[c4] = fVar;
                            objArr6[0] = fVar;
                            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                            if (objE5 == null) {
                                int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1199;
                                int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 18;
                                char cArgb = (char) Color.argb(0, 0, 0, 0);
                                byte b10 = (byte) 0;
                                String str$$c = $$c(b10, (byte) (b10 | 32), b10);
                                Class cls3 = Integer.TYPE;
                                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay, iKeyCodeFromString, cArgb, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE5).invoke(null, objArr6)).intValue();
                            int i16 = (fVar.e * cCharValue) + fVar.j;
                            int i17 = fVar.a;
                            cArr3[i17] = cArr[iIntValue2];
                            cArr3[i17 + 1] = cArr[i16];
                        } else {
                            int i18 = fVar.b;
                            int i19 = fVar.e;
                            if (i18 == i19) {
                                int i20 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i20;
                                int i21 = ((i15 + cCharValue) - 1) % cCharValue;
                                fVar.j = i21;
                                int i22 = (i19 * cCharValue) + i21;
                                int i23 = fVar.a;
                                cArr3[i23] = cArr[(i18 * cCharValue) + i20];
                                cArr3[i23 + 1] = cArr[i22];
                            } else {
                                int i24 = (i18 * cCharValue) + i15;
                                int i25 = (i19 * cCharValue) + fVar.h;
                                int i26 = fVar.a;
                                cArr3[i26] = cArr[i24];
                                cArr3[i26 + 1] = cArr[i25];
                            }
                        }
                    }
                    fVar.a += 2;
                    $10 = ($11 + 25) % 128;
                    c3 = c3;
                    c4 = c4;
                }
            }
            for (int i27 = 0; i27 < i2; i27++) {
                cArr3[i27] = (char) (cArr3[i27] ^ 13722);
            }
            objArr[0] = new String(cArr3);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0077  */
        /* JADX WARN: Code duplicated, block: B:56:0x0234 A[PHI: r3
  0x0234: PHI (r3v11 int) = (r3v10 int), (r3v57 int) binds: [B:55:0x0232, B:52:0x0224] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:57:0x0237 A[PHI: r3
  0x0237: PHI (r3v54 int) = (r3v10 int), (r3v57 int) binds: [B:55:0x0232, B:52:0x0224] A[DONT_GENERATE, DONT_INLINE]] */
        private static void k(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
            boolean z;
            int i5;
            float f2;
            long j;
            int i10;
            int i11;
            int i12;
            int i13;
            byte b3;
            long j2;
            com.e.b.l lVar = new com.e.b.l();
            StringBuilder sb = new StringBuilder();
            int i14 = 2;
            try {
                int i15 = 1;
                Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(c)};
                int i16 = 0;
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    byte b4 = (byte) 0;
                    byte b5 = (byte) (b4 + 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1141 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 19 - Color.red(0), (char) View.MeasureSpec.makeMeasureSpec(0, 0), -1683136635, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{cls, cls});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                if (iIntValue == -1) {
                    int i17 = $10 + 67;
                    $11 = i17 % 128;
                    if (i17 % 2 == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    byte[] bArr = i;
                    if (bArr != null) {
                        int length = bArr.length;
                        f2 = 0.0f;
                        byte[] bArr2 = new byte[length];
                        int i18 = 0;
                        j = -4629929882874451924L;
                        while (i18 < length) {
                            Object[] objArr3 = {Integer.valueOf(bArr[i18])};
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE2 == null) {
                                byte b10 = (byte) i16;
                                byte b11 = b10;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1348 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), View.MeasureSpec.makeMeasureSpec(i16, i16) + 19, (char) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 40574), 174696306, false, $$c(b10, b11, b11), new Class[]{cls});
                            }
                            bArr2[i18] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                            i18++;
                            i15 = i15;
                            i14 = i14;
                            i16 = i16;
                        }
                        bArr = bArr2;
                    } else {
                        f2 = 0.0f;
                        j = -4629929882874451924L;
                    }
                    int i19 = i14;
                    i5 = i15;
                    int i20 = i16;
                    if (bArr != null) {
                        int i21 = $10 + 53;
                        $11 = i21 % 128;
                        if (i21 % 2 == 0) {
                            byte[] bArr3 = i;
                            Object[] objArr4 = new Object[i19];
                            objArr4[i5] = Integer.valueOf(d);
                            objArr4[i20] = Integer.valueOf(i3);
                            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                            if (objE3 == null) {
                                byte b12 = (byte) i20;
                                byte b13 = (byte) (b12 + 1);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i20, i20), 18 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (AudioTrack.getMinVolume() > f2 ? 1 : (AudioTrack.getMinVolume() == f2 ? 0 : -1)), -1683136635, false, $$c(b12, b13, (byte) (b13 - 1)), new Class[]{cls, cls});
                            }
                            b3 = (byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) - j);
                            j2 = ((long) c) + j;
                        } else {
                            byte[] bArr4 = i;
                            Object[] objArr5 = new Object[2];
                            objArr5[i5] = Integer.valueOf(d);
                            objArr5[0] = Integer.valueOf(i3);
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(r3);
                            if (objE4 == null) {
                                byte b14 = (byte) 0;
                                byte b15 = (byte) (b14 + 1);
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - ExpandableListView.getPackedPositionType(0L), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 20, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), -1683136635, false, $$c(b14, b15, (byte) (b15 - 1)), new Class[]{cls, cls});
                            }
                            b3 = (byte) (((long) bArr4[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ j);
                            j2 = ((long) c) ^ j;
                        }
                        iIntValue = (byte) (b3 + ((int) j2));
                    } else {
                        iIntValue = (short) (((short) (((long) h[i3 + ((int) (((long) d) ^ j))]) ^ j)) + ((int) (((long) c) ^ j)));
                    }
                } else {
                    i5 = 1;
                    f2 = 0.0f;
                    j = -4629929882874451924L;
                }
                if (iIntValue > 0) {
                    int i22 = $10 + 101;
                    $11 = i22 % 128;
                    if (i22 % 2 == 0) {
                        i10 = ((i3 << iIntValue) + 2) - ((int) (((long) d) * j));
                        if (z) {
                            i11 = i5;
                        } else {
                            i11 = 0;
                        }
                    } else {
                        i10 = ((i3 + iIntValue) - 2) + ((int) (((long) d) ^ j));
                        if (z) {
                            i11 = i5;
                        } else {
                            i11 = 0;
                        }
                    }
                    lVar.c = i10 + i11;
                    int i23 = b;
                    Object[] objArr6 = new Object[4];
                    objArr6[3] = sb;
                    objArr6[2] = Integer.valueOf(i23);
                    objArr6[i5] = Integer.valueOf(i2);
                    objArr6[0] = lVar;
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                    if (objE5 == null) {
                        byte b16 = (byte) 0;
                        byte b17 = (byte) (b16 + 3);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(2157 - ((byte) KeyEvent.getModifierMetaStateMask()), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 20, (char) ((ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1)) + 9699), 936435359, false, $$c(b16, b17, (byte) (b17 - 3)), new Class[]{Object.class, cls, cls, Object.class});
                    }
                    ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                    lVar.a = lVar.b;
                    byte[] bArr5 = i;
                    if (bArr5 != null) {
                        int length2 = bArr5.length;
                        byte[] bArr6 = new byte[length2];
                        for (int i24 = 0; i24 < length2; i24++) {
                            bArr6[i24] = (byte) (((long) bArr5[i24]) ^ j);
                        }
                        bArr5 = bArr6;
                    }
                    if (bArr5 != null) {
                        $11 = ($10 + 75) % 128;
                        i13 = i5;
                        i12 = i13;
                    } else {
                        i12 = i5;
                        i13 = 0;
                    }
                    while (true) {
                        lVar.e = i12;
                        if (lVar.e >= iIntValue) {
                            break;
                        }
                        if (i13 != 0) {
                            $10 = ($11 + 37) % 128;
                            byte[] bArr7 = i;
                            int i25 = lVar.c;
                            lVar.c = i25 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i25]) ^ j)) + s)) ^ b2));
                        } else {
                            short[] sArr = h;
                            int i26 = lVar.c;
                            lVar.c = i26 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i26]) ^ j)) + s)) ^ b2));
                        }
                        sb.append(lVar.b);
                        lVar.a = lVar.b;
                        i12 = lVar.e + 1;
                    }
                }
                String string = sb.toString();
                int i27 = $11 + 23;
                $10 = i27 % 128;
                if (i27 % 2 == 0) {
                    objArr[0] = string;
                } else {
                    int i28 = 74 / 0;
                    objArr[0] = string;
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }

        public /* synthetic */ a(byte b2) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00f8  */
        private static /* synthetic */ Object a(Object[] objArr) throws Throwable {
            List listEmptyList;
            com.assaabloy.seos.c.c.e eVarD;
            byte[][] bArr = (byte[][]) objArr[0];
            q qVar = (q) objArr[1];
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            byte[] bArr2 = null;
            if (bArr.length == 0) {
                f = (g + 71) % 128;
                listEmptyList = CollectionsKt.emptyList();
            } else {
                Object[] objArrCopyOfRange = ArraysKt.copyOfRange(bArr, 1, bArr.length);
                ArrayList arrayList = new ArrayList(objArrCopyOfRange.length);
                for (Object obj : objArrCopyOfRange) {
                    com.assaabloy.seos.c.j.m mVar = (com.assaabloy.seos.c.j.m) com.assaabloy.seos.c.h.a.c((int) Runtime.getRuntime().freeMemory(), (int) Runtime.getRuntime().freeMemory(), new Object[]{com.assaabloy.seos.c.h.a.e, (byte[]) obj, k.c(), com.assaabloy.seos.c.c.i.b}, (int) Runtime.getRuntime().freeMemory(), new Random().nextInt(232289259), 953669768, -953669768);
                    if (!mVar.c()) {
                        int i2 = g + 17;
                        f = i2 % 128;
                        if (i2 % 2 == 0) {
                            int i3 = 47 / 0;
                        }
                        return null;
                    }
                    Object objE = mVar.e();
                    Intrinsics.checkNotNullExpressionValue(objE, ResidentOffersDataFactory.EMPTY_STRING);
                    arrayList.add((com.assaabloy.seos.c.d.a) e(new Object[]{qVar, (com.assaabloy.seos.c.d.a) objE}, (int) Process.getStartElapsedRealtime(), new Random().nextInt(), Process.myUid(), 1754794524, (int) Runtime.getRuntime().freeMemory(), -1754794524));
                }
                listEmptyList = arrayList;
            }
            byte[] bArr3 = (byte[]) ArraysKt.getOrNull(bArr, 0);
            if (bArr3 != null) {
                int i4 = g;
                int i5 = (i4 + 111) % 128;
                f = i5;
                if (bArr3.length == 0) {
                    f = (i4 + 113) % 128;
                } else {
                    int i10 = i5 + 87;
                    g = i10 % 128;
                    if (i10 % 2 != 0) {
                        int i11 = 57 / 0;
                    }
                    bArr2 = bArr3;
                }
                if (bArr2 != null) {
                    a aVar = k.c;
                    eVarD = d(bArr2, (List<? extends com.assaabloy.seos.c.d.a>) listEmptyList);
                } else {
                    eVarD = com.assaabloy.seos.c.c.c.b;
                }
            } else {
                eVarD = com.assaabloy.seos.c.c.c.b;
            }
            return new com.assaabloy.seos.c.c.c.a(listEmptyList, eVarD);
        }

        private static final com.assaabloy.seos.c.j.r<Oid> c(int i2, List<? extends com.assaabloy.seos.c.d.a> list) {
            com.assaabloy.seos.c.d.a aVar;
            Oid oid;
            int i3 = g + 59;
            f = i3 % 128;
            if (i3 % 2 != 0 ? (aVar = (com.assaabloy.seos.c.d.a) CollectionsKt.getOrNull(list, i2 - 1)) == null : (aVar = (com.assaabloy.seos.c.d.a) CollectionsKt.getOrNull(list, i2)) == null) {
                oid = null;
            } else {
                int i4 = f + 125;
                g = i4 % 128;
                int i5 = i4 % 2;
                oid = aVar.oid();
                if (i5 != 0) {
                    int i10 = 16 / 0;
                }
            }
            com.assaabloy.seos.c.j.r<Oid> rVarE = com.assaabloy.seos.c.j.r.e(oid);
            Intrinsics.checkNotNullExpressionValue(rVarE, ResidentOffersDataFactory.EMPTY_STRING);
            return rVarE;
        }

        private static g e(Context context) throws Throwable {
            f = (g + 45) % 128;
            Object[] objArr = new Object[1];
            j((byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 125), 11 - (KeyEvent.getMaxKeyCode() >> 16), "\u0004\u0017\u0016\u0001\u0001\u0004\u0005\u0004\b\u000e㙷", objArr);
            d dVarD = p.d(context, ((String) objArr[0]).intern(), k.d());
            Intrinsics.checkNotNullExpressionValue(dVarD, ResidentOffersDataFactory.EMPTY_STRING);
            g = (f + 87) % 128;
            return dVarD;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x00e1 A[PHI: r7
  0x00e1: PHI (r7v33 java.util.List) = (r7v32 java.util.List), (r7v58 java.util.List) binds: [B:18:0x00df, B:14:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:22:0x0119 A[LOOP:2: B:20:0x0113->B:22:0x0119, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:41:0x031d  */
        /* JADX WARN: Multi-variable type inference failed */
        private static /* synthetic */ Object e(Object[] objArr) throws Throwable {
            int i2;
            List list;
            com.assaabloy.seos.c.j.r rVar;
            com.assaabloy.seos.c.j.r rVar2;
            int i3;
            ArrayList arrayList;
            Iterator<T> it;
            q qVar = (q) objArr[0];
            int i4 = 1;
            Collection<WritableSeosObject> collectionValues = ((com.assaabloy.seos.c.d.a) objArr[1]).getSeosObjects().values();
            int i5 = 10;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
            Iterator it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                WritableSeosObject dVar = (WritableSeosObject) it2.next();
                if (dVar instanceof com.assaabloy.seos.c.d.l) {
                    int i10 = g;
                    int i11 = i10 + 91;
                    f = i11 % 128;
                    if (i11 % 2 != 0) {
                        if (dVar instanceof com.assaabloy.seos.c.d.d) {
                            int i12 = i10 + 113;
                            f = i12 % 128;
                            if (i12 % 2 == 0) {
                                list = (List) com.assaabloy.seos.c.d.d.e(-1315192530, 1315192532, (int) Runtime.getRuntime().freeMemory(), Thread.activeCount(), new Random().nextInt(), new Object[]{(com.assaabloy.seos.c.d.d) dVar}, (int) SystemClock.uptimeMillis());
                                com.assaabloy.seos.c.j.r rVarE = com.assaabloy.seos.c.j.r.e();
                                Intrinsics.checkNotNullExpressionValue(rVarE, ResidentOffersDataFactory.EMPTY_STRING);
                                com.assaabloy.seos.c.j.r rVarE2 = com.assaabloy.seos.c.j.r.e();
                                Intrinsics.checkNotNullExpressionValue(rVarE2, ResidentOffersDataFactory.EMPTY_STRING);
                                if (list.size() == 3) {
                                    byte[][] bArr = new byte[2][];
                                    Object obj = list.get(0);
                                    Intrinsics.checkNotNullExpressionValue(obj, ResidentOffersDataFactory.EMPTY_STRING);
                                    bArr[0] = obj;
                                    Object obj2 = list.get(i4);
                                    Intrinsics.checkNotNullExpressionValue(obj2, ResidentOffersDataFactory.EMPTY_STRING);
                                    bArr[i4] = obj2;
                                    byte[] bArrA = qVar.a(com.assaabloy.mobilekeys.common.c.e.c.c(bArr));
                                    Intrinsics.checkNotNullExpressionValue(bArrA, ResidentOffersDataFactory.EMPTY_STRING);
                                    List<byte[]> listB = com.assaabloy.mobilekeys.common.c.e.c.b(bArrA);
                                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, i5));
                                    it = listB.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(qVar.b((byte[]) it.next()));
                                    }
                                    com.assaabloy.seos.c.j.r rVarA = com.assaabloy.seos.c.j.r.a(arrayList.get(0));
                                    Intrinsics.checkNotNullExpressionValue(rVarA, ResidentOffersDataFactory.EMPTY_STRING);
                                    com.assaabloy.seos.c.j.r rVarA2 = com.assaabloy.seos.c.j.r.a(arrayList.get(i4));
                                    Intrinsics.checkNotNullExpressionValue(rVarA2, ResidentOffersDataFactory.EMPTY_STRING);
                                    rVar = rVarA;
                                    i3 = 2;
                                    rVar2 = rVarA2;
                                } else {
                                    rVar = rVarE;
                                    rVar2 = rVarE2;
                                    i3 = i4;
                                }
                            } else {
                                list = (List) com.assaabloy.seos.c.d.d.e(-1315192530, 1315192532, (int) Runtime.getRuntime().freeMemory(), Thread.activeCount(), new Random().nextInt(), new Object[]{(com.assaabloy.seos.c.d.d) dVar}, (int) SystemClock.uptimeMillis());
                                com.assaabloy.seos.c.j.r rVarE3 = com.assaabloy.seos.c.j.r.e();
                                Intrinsics.checkNotNullExpressionValue(rVarE3, ResidentOffersDataFactory.EMPTY_STRING);
                                com.assaabloy.seos.c.j.r rVarE4 = com.assaabloy.seos.c.j.r.e();
                                Intrinsics.checkNotNullExpressionValue(rVarE4, ResidentOffersDataFactory.EMPTY_STRING);
                                if (list.size() == 4) {
                                    byte[][] bArr2 = new byte[2][];
                                    Object obj3 = list.get(0);
                                    Intrinsics.checkNotNullExpressionValue(obj3, ResidentOffersDataFactory.EMPTY_STRING);
                                    bArr2[0] = obj3;
                                    Object obj4 = list.get(i4);
                                    Intrinsics.checkNotNullExpressionValue(obj4, ResidentOffersDataFactory.EMPTY_STRING);
                                    bArr2[i4] = obj4;
                                    byte[] bArrA2 = qVar.a(com.assaabloy.mobilekeys.common.c.e.c.c(bArr2));
                                    Intrinsics.checkNotNullExpressionValue(bArrA2, ResidentOffersDataFactory.EMPTY_STRING);
                                    List<byte[]> listB2 = com.assaabloy.mobilekeys.common.c.e.c.b(bArrA2);
                                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB2, i5));
                                    it = listB2.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(qVar.b((byte[]) it.next()));
                                    }
                                    com.assaabloy.seos.c.j.r rVarA3 = com.assaabloy.seos.c.j.r.a(arrayList.get(0));
                                    Intrinsics.checkNotNullExpressionValue(rVarA3, ResidentOffersDataFactory.EMPTY_STRING);
                                    com.assaabloy.seos.c.j.r rVarA4 = com.assaabloy.seos.c.j.r.a(arrayList.get(i4));
                                    Intrinsics.checkNotNullExpressionValue(rVarA4, ResidentOffersDataFactory.EMPTY_STRING);
                                    rVar = rVarA3;
                                    i3 = 2;
                                    rVar2 = rVarA4;
                                } else {
                                    rVar = rVarE3;
                                    rVar2 = rVarE4;
                                    i3 = 0;
                                }
                            }
                            byte[][] bArr3 = new byte[2][];
                            Object obj5 = list.get(i3);
                            Intrinsics.checkNotNullExpressionValue(obj5, ResidentOffersDataFactory.EMPTY_STRING);
                            bArr3[0] = obj5;
                            Object obj6 = list.get(i3 + i4);
                            Intrinsics.checkNotNullExpressionValue(obj6, ResidentOffersDataFactory.EMPTY_STRING);
                            bArr3[i4] = obj6;
                            byte[] bArrA3 = qVar.a(com.assaabloy.mobilekeys.common.c.e.c.c(bArr3));
                            Intrinsics.checkNotNullExpressionValue(bArrA3, ResidentOffersDataFactory.EMPTY_STRING);
                            List<byte[]> listB3 = com.assaabloy.mobilekeys.common.c.e.c.b(bArrA3);
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB3, i5));
                            Iterator<T> it3 = listB3.iterator();
                            while (it3.hasNext()) {
                                int i13 = f + 11;
                                g = i13 % 128;
                                if (i13 % 2 == 0) {
                                    arrayList3.add(qVar.b((byte[]) it3.next()));
                                } else {
                                    arrayList3.add(qVar.b((byte[]) it3.next()));
                                    throw null;
                                }
                            }
                            com.assaabloy.seos.c.d.d dVar2 = (com.assaabloy.seos.c.d.d) dVar;
                            i2 = i4;
                            dVar = new com.assaabloy.seos.c.d.d(dVar2.getKeyNumber(), (AuthenticationKeysetFlags) dVar2.getKeyFlags(), dVar2.e().algorithm(), (byte[]) arrayList3.get(0), (byte[]) arrayList3.get(i4), rVar, rVar2, (byte[]) com.assaabloy.seos.c.d.d.e(-1250550532, 1250550532, new Random().nextInt(829207779), (int) Runtime.getRuntime().totalMemory(), new Random().nextInt(), new Object[]{dVar2}, (int) Runtime.getRuntime().totalMemory()), k.c(), com.assaabloy.seos.c.c.i.b);
                        } else if (dVar instanceof com.assaabloy.seos.c.d.g) {
                            com.assaabloy.seos.c.d.g gVar = (com.assaabloy.seos.c.d.g) dVar;
                            List list2 = (List) com.assaabloy.seos.c.d.g.c(new Object[]{gVar}, (int) Thread.currentThread().getId(), -940732541, 940732541, Process.myTid(), (int) Thread.currentThread().getId(), Thread.activeCount());
                            Intrinsics.checkNotNullExpressionValue(list2, ResidentOffersDataFactory.EMPTY_STRING);
                            byte[][] bArr4 = (byte[][]) list2.toArray(new byte[0][]);
                            byte[] bArrA4 = qVar.a(com.assaabloy.mobilekeys.common.c.e.c.c((byte[][]) Arrays.copyOf(bArr4, bArr4.length)));
                            int length = bArrA4.length;
                            Intrinsics.checkNotNullExpressionValue(bArrA4, ResidentOffersDataFactory.EMPTY_STRING);
                            List<byte[]> listB4 = com.assaabloy.mobilekeys.common.c.e.c.b(bArrA4);
                            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB4, i5));
                            Iterator<T> it4 = listB4.iterator();
                            while (it4.hasNext()) {
                                arrayList4.add(qVar.b((byte[]) it4.next()));
                            }
                            i2 = 1;
                            com.assaabloy.seos.c.d.g gVar2 = new com.assaabloy.seos.c.d.g(gVar.getKeyNumber(), (PrivacyKeysetFlags) gVar.getKeyFlags(), ((SymmetricKey) com.assaabloy.seos.c.d.g.c(new Object[]{gVar}, (int) SystemClock.uptimeMillis(), -150879249, 150879250, (int) Process.getElapsedCpuTime(), (int) Process.getElapsedCpuTime(), Process.myTid())).algorithm(), (byte[]) arrayList4.get(0), (byte[]) arrayList4.get(1), (byte[]) com.assaabloy.seos.c.d.g.c(new Object[]{gVar}, Process.myUid(), -624550688, 624550692, Process.myPid(), (int) Thread.currentThread().getId(), (int) Process.getStartUptimeMillis()), k.c(), com.assaabloy.seos.c.c.i.b);
                            g = (f + 31) % 128;
                            dVar = gVar2;
                        } else {
                            i2 = i4;
                        }
                    } else {
                        throw null;
                    }
                } else {
                    i2 = i4;
                }
                arrayList2.add(dVar);
                i4 = i2;
                it2 = it2;
                i5 = 10;
            }
            AccessAdf accessAdf = new AccessAdf(arrayList2);
            f = (g + 61) % 128;
            return accessAdf;
        }

        @NotNull
        public static File d(@NotNull Context context) throws Throwable {
            Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
            String str = context.getApplicationInfo().dataDir;
            Object[] objArr = new Object[1];
            k((byte) (KeyEvent.normalizeMetaState(0) - 58), Gravity.getAbsoluteGravity(0, 0) + 841873550, (-442417025) + (ViewConfiguration.getWindowTouchSlop() >> 8), (short) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) - 92, objArr);
            File file = new File(str, ((String) objArr[0]).intern());
            g = (f + 55) % 128;
            return file;
        }

        private static com.assaabloy.seos.c.d.a d(q qVar, com.assaabloy.seos.c.d.a aVar) {
            Object[] objArr = {qVar, aVar};
            int iNextInt = new Random().nextInt();
            return (com.assaabloy.seos.c.d.a) e(objArr, (int) Process.getStartElapsedRealtime(), iNextInt, Process.myUid(), 1754794524, (int) Runtime.getRuntime().freeMemory(), -1754794524);
        }

        @SuppressLint({"ApplySharedPref"})
        public static void a(@NotNull SharedPreferences sharedPreferences, @NotNull r.e eVar) throws Throwable {
            f = (g + 55) % 128;
            Intrinsics.checkNotNullParameter(sharedPreferences, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Object[] objArr = new Object[1];
            j((byte) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 50), View.getDefaultSize(0, 0) + 10, "\u000e\u0006\u0018\u0013\u0004\u0016\r\u0017\u0013\u0007", objArr);
            SharedPreferences.Editor editorPutString = editorEdit.putString(((String) objArr[0]).intern(), eVar.name());
            Object[] objArr2 = new Object[1];
            k((byte) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + SignalFilter.MIN_RSSI), 841873553 - View.resolveSize(0, 0), (-442417014) - Gravity.getAbsoluteGravity(0, 0), (short) (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getKeyRepeatTimeout() >> 16) - 97, objArr2);
            String strIntern = ((String) objArr2[0]).intern();
            Object[] objArr3 = new Object[1];
            k((byte) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 74), 841873550 - (ViewConfiguration.getFadingEdgeLength() >> 16), ExpandableListView.getPackedPositionType(0L) - 442417008, (short) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (-89) - KeyEvent.getDeadChar(0, 0), objArr3);
            editorPutString.putString(strIntern, ((String) objArr3[0]).intern()).commit();
            int i2 = f + 39;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        }

        @Nullable
        public static com.assaabloy.seos.c.c.c.a a(@NotNull byte[][] bArr, @Nullable q qVar) {
            Object[] objArr = {bArr, qVar};
            int iNextInt = new Random().nextInt(761345398);
            return (com.assaabloy.seos.c.c.c.a) e(objArr, (int) Thread.currentThread().getId(), iNextInt, new Random().nextInt(842984334), 1960623530, (int) Thread.currentThread().getId(), -1960623529);
        }

        public static boolean e(@NotNull Context context, @NotNull String str, @NotNull String str2) throws Throwable {
            Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(str2, ResidentOffersDataFactory.EMPTY_STRING);
            File fileD = d(context);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            Object[] objArr = new Object[1];
            j((byte) (117 - (ViewConfiguration.getLongPressTimeout() >> 16)), 4 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), "\u0001\t\n\u0000", objArr);
            sb.append(((String) objArr[0]).intern());
            File file = new File(fileD, sb.toString());
            boolean zExists = FilesKt.copyTo$default(file, FilesKt.resolveSibling(file, str2), true, 0, 4, (Object) null).exists();
            g = (f + 55) % 128;
            return zExists;
        }
    }

    public static final class e extends q {
        private static int d = 0;
        private static int e = 1;
        private /* synthetic */ f a;

        e(f fVar) {
            this.a = fVar;
        }

        @Override // com.assaabloy.mobilekeys.api.internal.q.q
        protected final byte[] a() {
            int i = d;
            int i2 = (i ^ 71) + ((i & 71) << 1);
            e = i2 % 128;
            int i3 = i2 % 2;
            byte[] bArrA = this.a.a();
            if (i3 == 0) {
                int i4 = 29 / 0;
            }
            int i5 = e;
            int i10 = (i5 ^ 91) + ((i5 & 91) << 1);
            d = i10 % 128;
            if (i10 % 2 == 0) {
                return bArrA;
            }
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r7, short r8, int r9) {
        /*
            int r9 = r9 * 2
            int r9 = 1 - r9
            int r7 = r7 * 3
            int r7 = 3 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.k.$$a
            int r8 = r8 + 66
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L16
            r8 = r7
            r3 = r0
            r5 = r2
            r0 = r9
            goto L2d
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r9) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            int r7 = r7 + 1
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L2d:
            int r7 = -r7
            int r7 = r7 + r0
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r3
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.k.$$c(byte, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        m = 0;
        o = 1;
        i = 0;
        l = 1;
        a();
        c = new a((byte) 0);
        ViewConfiguration.getFadingEdgeLength();
        Object[] objArr = new Object[1];
        n(new int[]{1368649249, 410883488, -145178956, -1376433217, -342879026, -803465063, 410066032, -1873657305}, 15 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr);
        b = ((String) objArr[0]).intern();
        e = com.assaabloy.seos.c.c.a.e;
        h = new com.assaabloy.mobilekeys.api.internal.statistics.f();
        int i2 = m + 39;
        o = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public k(@NotNull Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = context;
        try {
            Object[] objArr = {k.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.d = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(704 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 42 - (KeyEvent.getMaxKeyCode() >> 16), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 4770), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void a() {
        f = new char[]{62640, 12049, 17375, 26496, 39450, 48641, 53960, 63173, 10574, 19720, 25026, 59935, 12721, 23905, 31021, 34036, 41143, 52329, 6985, 49403, 44089, 34941, 30120, 20967, 15666, 6512, 50850, 41703, 36414, 27253, 22429, 13269, 14193, 60648, 32801, 42105, 22953, 32249, 4411, 13689, 60083, 36537, 41514, 17996, 31680, 8139, 13071, 55128, 36044, 41186, 17427, 30804, 7563, 12701, 54600, 35494, 44786, 16936, 26158, 7093, 16377, 54073, 63359, 44204, 16613, 25618, 6226, 15758, 53701, 2015, 56446, 45232, 38127, 26997, 19822, 8615, 1450, 55841, 48743, 37549, 30365, 19208, 12120, 918};
        j = 4694556218339045246L;
        g = new int[]{-2102505798, -938485345, 838216718, -1606151361, -252489129, -2092576122, 2065661959, -1325965758, 798882248, -693806746, -1211138754, -326016477, 372946408, 881005091, -1861036707, -601974231, -310936184, -1095420384};
    }

    public static final /* synthetic */ com.assaabloy.seos.c.c.a c() {
        int i2 = i + 77;
        l = i2 % 128;
        if (i2 % 2 != 0) {
            return e;
        }
        throw null;
    }

    public static final /* synthetic */ com.assaabloy.mobilekeys.api.internal.statistics.f d() {
        int i2 = (i + 7) % 128;
        l = i2;
        com.assaabloy.mobilekeys.api.internal.statistics.f fVar = h;
        i = (i2 + 87) % 128;
        return fVar;
    }

    private final File e() {
        File file = new File(a.d(this.a), b);
        int i2 = i + 83;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 85 / 0;
        }
        return file;
    }

    private final boolean h() {
        int i2 = i + 37;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            e().exists();
            throw null;
        }
        File fileE = e();
        if (!fileE.exists()) {
            return true;
        }
        int i3 = l + 7;
        i = i3 % 128;
        if (i3 % 2 == 0) {
            return fileE.delete();
        }
        int i4 = 15 / 0;
        return fileE.delete();
    }

    private final boolean i() throws Throwable {
        File fileE = e();
        if (!fileE.exists()) {
            int i2 = l + 9;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 68 / 0;
            }
            return true;
        }
        l = (i + 63) % 128;
        Object[] objArr = new Object[1];
        k(16 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 62319), 68 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr);
        boolean zRenameTo = fileE.renameTo(FilesKt.resolveSibling(fileE, ((String) objArr[0]).intern()));
        int i4 = l + 25;
        i = i4 % 128;
        if (i4 % 2 == 0) {
            return zRenameTo;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{76, 106, -98, 40};
        $$b = 81;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x017f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0180  */
    private static void k(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        char c3;
        long j2;
        com.e.b.o oVar = new com.e.b.o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i2) {
                break;
            }
            $11 = ($10 + 45) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(f[i3 + i5])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    i4 = -171558535;
                    c3 = 1;
                    byte b2 = (byte) 0;
                    j2 = 0;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1218, (ViewConfiguration.getLongPressTimeout() >> 16) + 19, (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), 1794125508, false, $$c(b2, (byte) (b2 | 44), b2), new Class[]{cls});
                } else {
                    i4 = -171558535;
                    c3 = 1;
                    j2 = 0;
                }
                Long l2 = (Long) ((Method) objE).invoke(null, objArr2);
                l2.longValue();
                long j3 = i5;
                long j4 = j;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c2);
                objArr3[2] = Long.valueOf(j4);
                objArr3[c3] = Long.valueOf(j3);
                objArr3[0] = l2;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int i10 = (SystemClock.elapsedRealtime() > j2 ? 1 : (SystemClock.elapsedRealtime() == j2 ? 0 : -1)) + 2098;
                    int modifierMetaStateMask = 18 - ((byte) KeyEvent.getModifierMetaStateMask());
                    char c4 = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > j2 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j2 ? 0 : -1)) + 60985);
                    byte b3 = (byte) 0;
                    String str$$c = $$c(b3, (byte) (b3 | 45), b3);
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i10, modifierMetaStateMask, c4, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[c3] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.getDeadChar(0, 0) + 2386, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 17, (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                $10 = ($11 + 9) % 128;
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
        char[] cArr = new char[i2];
        oVar.a = 0;
        while (true) {
            int i11 = oVar.a;
            if (i11 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            cArr[i11] = (char) jArr[i11];
            Object[] objArr5 = {oVar, oVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE4 == null) {
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a((Process.myTid() >> 22) + 2386, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 17, (char) (4679 - ExpandableListView.getPackedPositionType(0L)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
        }
    }

    private static void n(int[] iArr, int i2, Object[] objArr) throws Throwable {
        int i3;
        long j2;
        int length;
        int[] iArr2;
        com.e.b.n nVar = new com.e.b.n();
        char[] cArr = new char[4];
        int i4 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = g;
        Class cls = Integer.TYPE;
        float f2 = 0.0f;
        int i5 = 0;
        if (iArr3 != null) {
            j2 = 0;
            $11 = ($10 + 57) % 128;
            int length2 = iArr3.length;
            int[] iArr4 = new int[length2];
            int i10 = 0;
            i3 = 451735595;
            while (i10 < length2) {
                int i11 = i4;
                int i12 = $11 + 49;
                $10 = i12 % 128;
                if (i12 % 2 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr3[i10])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE == null) {
                            byte b2 = (byte) i5;
                            byte b3 = (byte) (b2 + 2);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMinVolume() > f2 ? 1 : (AudioTrack.getMinVolume() == f2 ? 0 : -1)) + 2217, (TypedValue.complexToFraction(i5, f2, f2) > f2 ? 1 : (TypedValue.complexToFraction(i5, f2, f2) == f2 ? 0 : -1)) + 20, (char) ExpandableListView.getPackedPositionGroup(0L), -1131886286, false, $$c(b2, b3, (byte) (b3 - 2)), new Class[]{cls});
                        }
                        iArr4[i10] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i10 >>>= 1;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(iArr3[i10])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 + 2);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2217 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 20 - (KeyEvent.getMaxKeyCode() >> 16), (char) (AndroidCharacter.getMirror('0') - '0'), -1131886286, false, $$c(b4, b5, (byte) (b5 - 2)), new Class[]{cls});
                    }
                    iArr4[i10] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i10++;
                }
                i4 = i11;
                f2 = 0.0f;
                i5 = 0;
            }
            iArr3 = iArr4;
        } else {
            i3 = 451735595;
            j2 = 0;
        }
        int i13 = i4;
        int i14 = 16;
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3];
        int[] iArr6 = g;
        byte b10 = 1;
        if (iArr6 != null) {
            int i15 = $10 + 27;
            $11 = i15 % 128;
            if (i15 % 2 == 0) {
                length = iArr6.length;
                iArr2 = new int[length];
            } else {
                length = iArr6.length;
                iArr2 = new int[length];
            }
            int i16 = 0;
            while (i16 < length) {
                Object[] objArr4 = {Integer.valueOf(iArr6[i16])};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE3 == null) {
                    int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 2217;
                    int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 20;
                    char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + b10);
                    byte b11 = (byte) 0;
                    byte b12 = (byte) (b11 + 2);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout, maxKeyCode, modifierMetaStateMask, -1131886286, false, $$c(b11, b12, (byte) (b12 - 2)), new Class[]{cls});
                }
                iArr2[i16] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                i16++;
                b10 = b10;
                cArr = cArr;
            }
            iArr6 = iArr2;
        }
        char[] cArr3 = cArr;
        byte b13 = b10;
        char c2 = 0;
        System.arraycopy(iArr6, 0, iArr5, 0, length3);
        nVar.d = 0;
        while (true) {
            int i17 = nVar.d;
            if (i17 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            int i18 = iArr[i17];
            char c3 = (char) (i18 >> 16);
            cArr3[c2] = c3;
            char c4 = (char) i18;
            cArr3[b13] = c4;
            char c5 = (char) (iArr[i17 + 1] >> 16);
            cArr3[i13] = c5;
            char c10 = (char) iArr[i17 + 1];
            cArr3[3] = c10;
            nVar.e = (c3 << 16) + c4;
            nVar.b = (c5 << 16) + c10;
            com.e.b.n.a(iArr5);
            int i19 = 0;
            while (i19 < i14) {
                int i20 = nVar.e ^ iArr5[i19];
                nVar.e = i20;
                int iD = com.e.b.n.d(i20);
                Object[] objArr5 = new Object[4];
                objArr5[3] = nVar;
                objArr5[i13] = nVar;
                objArr5[b13] = Integer.valueOf(iD);
                objArr5[0] = nVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE4 == null) {
                    byte b14 = (byte) 0;
                    byte b15 = b14;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18, (char) (ViewConfiguration.getJumpTapTimeout() >> 16), -1545368315, false, $$c(b14, b15, b15), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i19++;
                i14 = 16;
            }
            int i21 = nVar.e;
            int i22 = nVar.b;
            nVar.e = i22;
            nVar.b = i21;
            int i23 = i21 ^ iArr5[16];
            nVar.b = i23;
            int i24 = i22 ^ iArr5[17];
            nVar.e = i24;
            cArr3[0] = (char) (i24 >>> 16);
            cArr3[b13] = (char) i24;
            cArr3[i13] = (char) (i23 >>> 16);
            cArr3[3] = (char) i23;
            com.e.b.n.a(iArr5);
            int i25 = nVar.d;
            cArr2[i25 * 2] = cArr3[0];
            cArr2[(i25 * 2) + 1] = cArr3[b13];
            cArr2[(i25 * 2) + 2] = cArr3[i13];
            cArr2[(i25 * 2) + 3] = cArr3[3];
            int i26 = i13;
            Object[] objArr6 = new Object[i26];
            objArr6[b13] = nVar;
            objArr6[0] = nVar;
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE5 == null) {
                i14 = 16;
                byte b16 = (byte) 0;
                byte b17 = (byte) (b16 + 1);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)), 18 - (KeyEvent.getMaxKeyCode() >> 16), (char) ((Process.getThreadPriority(0) + 20) >> 6), -898472669, false, $$c(b16, b17, (byte) (b17 - 1)), new Class[]{Object.class, Object.class});
            } else {
                i14 = 16;
            }
            ((Method) objE5).invoke(null, objArr6);
            i13 = i26;
            c2 = 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.e.d
    @SuppressLint({"ApplySharedPref"})
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d b() throws Throwable {
        if (!i()) {
            com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d enumC0104d = com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
            int i2 = l + 117;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                return enumC0104d;
            }
            throw null;
        }
        Context context = this.a;
        Object[] objArr = new Object[1];
        k((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 10, (char) (ViewConfiguration.getLongPressTimeout() >> 16), AndroidCharacter.getMirror('0') - '0', objArr);
        SharedPreferences sharedPreferencesC = c(context, ((String) objArr[0]).intern());
        Object[] objArr2 = new Object[1];
        k((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 6, (char) (7850 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0)), View.MeasureSpec.getSize(0) + 11, objArr2);
        if (!sharedPreferencesC.contains(((String) objArr2[0]).intern())) {
            l = (i + 31) % 128;
            Object[] objArr3 = new Object[1];
            k((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 14, (char) (61420 - View.MeasureSpec.getSize(0)), 18 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr3);
            if (sharedPreferencesC.contains(((String) objArr3[0]).intern())) {
                g gVarA = a.a(this.a);
                Log4KeysLogger log4KeysLogger = this.d;
                Object[] objArr4 = new Object[1];
                k(Color.rgb(0, 0, 0) + 16777253, (char) ((Process.myPid() >> 22) + 50175), 32 - (ViewConfiguration.getTapTimeout() >> 16), objArr4);
                log4KeysLogger.warn(((String) objArr4[0]).intern());
                f fVarB = gVarA.b();
                Intrinsics.checkNotNullExpressionValue(fVarB, ResidentOffersDataFactory.EMPTY_STRING);
                if (d(fVarB, sharedPreferencesC)) {
                    h();
                    return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.d;
                }
                i();
                com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d enumC0104d2 = com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
                int i3 = i + 81;
                l = i3 % 128;
                if (i3 % 2 != 0) {
                    return enumC0104d2;
                }
                throw null;
            }
        }
        return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.c;
    }

    private static SharedPreferences c(Context context, String str) throws Throwable {
        int i2 = i + 93;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(p.a(context, str, h), ResidentOffersDataFactory.EMPTY_STRING);
            throw null;
        }
        SharedPreferences sharedPreferencesA = p.a(context, str, h);
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesA, ResidentOffersDataFactory.EMPTY_STRING);
        return sharedPreferencesA;
    }

    @SuppressLint({"ApplySharedPref"})
    private final boolean d(f fVar, SharedPreferences sharedPreferences) throws Throwable {
        Object eVar = fVar.b() ? new e(fVar) : new o(this.a, sharedPreferences);
        byte[][] bArrD = fVar.d();
        Intrinsics.checkNotNullExpressionValue(bArrD, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.seos.c.c.c.a aVar = (com.assaabloy.seos.c.c.c.a) a.e(new Object[]{bArrD, eVar}, (int) Thread.currentThread().getId(), new Random().nextInt(761345398), new Random().nextInt(842984334), 1960623530, (int) Thread.currentThread().getId(), -1960623529);
        if (aVar == null) {
            i = (l + 123) % 128;
            return false;
        }
        r.e eVar2 = r.e.d;
        Context context = this.a;
        Object[] objArr = new Object[1];
        k(Color.red(0) + 11, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr);
        if (!a.e(context, ((String) objArr[0]).intern(), b)) {
            l = (i + 7) % 128;
            return false;
        }
        Context context2 = this.a;
        Object[] objArr2 = new Object[1];
        k(11 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), ExpandableListView.getPackedPositionType(0L), objArr2);
        boolean zD = com.assaabloy.seos.c.c.b.d(aVar, m.d(), new m.a(context2, ((String) objArr2[0]).intern(), eVar2, h));
        a.a(sharedPreferences, eVar2);
        l = (i + 43) % 128;
        return zD;
    }
}
