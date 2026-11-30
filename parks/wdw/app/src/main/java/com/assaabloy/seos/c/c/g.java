package com.assaabloy.seos.c.c;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.domain.WritableSeosObject;
import com.assaabloy.seos.c.j.r;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import com.e.b.o;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class g {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long f;
    private static int[] g;
    private static int h;
    private static int i;
    private static char[] j;
    final Map<com.assaabloy.seos.c.d.a, List<com.assaabloy.seos.c.j.m<WritableSeosObject, SeosTag>>> a = new LinkedHashMap();
    private Set<WritableSeosObject> e = new HashSet();
    final Map<com.assaabloy.seos.c.d.a, Oid.State> c = new LinkedHashMap();
    final List<com.assaabloy.seos.c.j.m<com.assaabloy.seos.c.d.a, Oid>> d = new ArrayList();
    r<e> b = r.e();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static final /* synthetic */ b[] a;
        public static final b b;
        public static final b c;
        public static final b d;
        public static final b e;
        private static char[] f;
        private static char g;
        private static int h;
        private static int i;
        private static int j;
        private static int m;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r5, short r6, byte r7) {
            /*
                int r6 = r6 * 2
                int r6 = 4 - r6
                int r5 = 70 - r5
                int r7 = r7 * 4
                int r0 = r7 + 1
                byte[] r1 = com.assaabloy.seos.c.c.g.b.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L15
                r5 = r6
                r4 = r7
                r3 = r2
                goto L28
            L15:
                r3 = r6
                r6 = r5
                r5 = r3
                r3 = r2
            L19:
                byte r4 = (byte) r6
                r0[r3] = r4
                if (r3 != r7) goto L24
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                return r5
            L24:
                int r3 = r3 + 1
                r4 = r1[r5]
            L28:
                int r6 = r6 + r4
                int r5 = r5 + 1
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.c.g.b.$$c(int, short, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            i = 0;
            m = 1;
            h = 0;
            j = 1;
            d();
            Object[] objArr = new Object[1];
            k((byte) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 34), Color.red(0) + 15, "\t\f㗼㗼\f\u000b\f\b\n\u0001\u0003\t\r\f㘁", objArr);
            c = new b(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            k((byte) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 69), 17 - (ViewConfiguration.getPressedStateDuration() >> 16), "\t\f㘞㘞\f\u000b\f\b\u000f\u000b\u0005\b\u0003\u0002\b\u000f㘤", objArr2);
            d = new b(((String) objArr2[0]).intern(), 1);
            Object[] objArr3 = new Object[1];
            k((byte) (11 - (ViewConfiguration.getWindowTouchSlop() >> 8)), (ViewConfiguration.getTapTimeout() >> 16) + 13, "\u0002\u0005\u0000\u0007\u000f\u000b\u0004\b\u0007\u000b\u000f\t㗩", objArr3);
            e = new b(((String) objArr3[0]).intern(), 2);
            Object[] objArr4 = new Object[1];
            k((byte) (29 - (KeyEvent.getMaxKeyCode() >> 16)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 7, "\u000b\u0006\u0007\f㗥㗥\u0006\u000f", objArr4);
            b = new b(((String) objArr4[0]).intern(), 3);
            a = e();
            m = (i + 31) % 128;
        }

        private b(String str, int i2) {
            super(str, i2);
        }

        static void d() {
            f = new char[]{62919, 62930, 62939, 62933, 62924, 62937, 62935, 62940, 62912, 62928, 62938, 62941, 62932, 62918, 62913, 62934};
            g = (char) 49165;
        }

        private static /* synthetic */ b[] e() {
            int i2 = (h + 17) % 128;
            j = i2;
            b[] bVarArr = {c, d, e, b};
            int i3 = i2 + 11;
            h = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 99 / 0;
            }
            return bVarArr;
        }

        static void init$0() {
            $$a = new byte[]{72, -13, -17, -104};
            $$b = 74;
        }

        private static void k(byte b2, int i2, String str, Object[] objArr) throws Throwable {
            char[] charArray;
            int i3;
            double d2;
            int i4 = ($11 + 107) % 128;
            $10 = i4;
            char c2 = 2;
            int i5 = 0;
            if (str != null) {
                int i10 = i4 + 37;
                $11 = i10 % 128;
                if (i10 % 2 == 0) {
                    charArray = str.toCharArray();
                    int i11 = 35 / 0;
                } else {
                    charArray = str.toCharArray();
                }
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.f fVar = new com.e.b.f();
            char[] cArr2 = f;
            Class cls = Integer.TYPE;
            char c3 = '0';
            int i12 = -725354824;
            if (cArr2 != null) {
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                int i13 = 0;
                while (i13 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i13])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i12);
                        if (objE == null) {
                            int trimmedLength = 2118 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                            int iResolveOpacity = Drawable.resolveOpacity(i5, i5) + 20;
                            char cIndexOf = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c3) + 15339);
                            byte b3 = (byte) i5;
                            byte b4 = b3;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength, iResolveOpacity, cIndexOf, 1923600289, false, $$c(b3, b4, b4), new Class[]{cls});
                        }
                        cArr3[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i13++;
                        $10 = ($11 + 115) % 128;
                        i12 = i12;
                        c2 = c2;
                        i5 = 0;
                        c3 = '0';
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
            int i14 = i12;
            Object[] objArr3 = {Integer.valueOf(g)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i14);
            double d3 = 0.0d;
            if (objE2 == null) {
                byte b5 = (byte) 0;
                byte b10 = b5;
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2119 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 20, (char) (15338 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1))), 1923600289, false, $$c(b5, b10, b10), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
            char[] cArr4 = new char[i2];
            if (i2 % 2 != 0) {
                i3 = i2 - 1;
                cArr4[i3] = (char) (cArr[i3] - b2);
            } else {
                i3 = i2;
            }
            int i15 = 1;
            if (i3 > 1) {
                $11 = ($10 + 67) % 128;
                fVar.a = 0;
                while (true) {
                    int i16 = fVar.a;
                    if (i16 >= i3) {
                        break;
                    }
                    char c5 = cArr[i16];
                    fVar.c = c5;
                    char c10 = cArr[i16 + 1];
                    fVar.d = c10;
                    if (c5 == c10) {
                        cArr4[i16] = (char) (c5 - b2);
                        cArr4[i16 + 1] = (char) (c10 - b2);
                        $11 = ($10 + 87) % 128;
                        d2 = d3;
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
                        objArr4[c4] = Integer.valueOf(cCharValue);
                        objArr4[i15] = fVar;
                        d2 = d3;
                        objArr4[0] = fVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                        if (objE3 == null) {
                            int i17 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > d2 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == d2 ? 0 : -1)) + 2386;
                            int iRgb = (-16777199) - Color.rgb(0, 0, 0);
                            char threadPriority = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 4679);
                            Class cls2 = Integer.TYPE;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i17, iRgb, threadPriority, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        int i18 = fVar.j;
                        if (iIntValue == i18) {
                            $11 = ($10 + 97) % 128;
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = fVar;
                            objArr5[9] = Integer.valueOf(cCharValue);
                            objArr5[8] = fVar;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = fVar;
                            objArr5[4] = fVar;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[c4] = Integer.valueOf(cCharValue);
                            objArr5[i15] = fVar;
                            objArr5[0] = fVar;
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                            if (objE4 == null) {
                                int i19 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1198;
                                int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 19;
                                char c11 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                                byte b11 = (byte) i15;
                                byte b12 = (byte) (b11 - 1);
                                String str$$c = $$c(b11, b12, b12);
                                Class cls3 = Integer.TYPE;
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i19, iIndexOf, c11, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                            int i20 = (fVar.e * cCharValue) + fVar.j;
                            int i21 = fVar.a;
                            cArr4[i21] = cArr2[iIntValue2];
                            cArr4[i21 + 1] = cArr2[i20];
                        } else {
                            i15 = i15;
                            int i22 = fVar.b;
                            int i23 = fVar.e;
                            if (i22 == i23) {
                                int i24 = $10;
                                $11 = (i24 + 59) % 128;
                                int i25 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i25;
                                int i26 = ((i18 + cCharValue) - 1) % cCharValue;
                                fVar.j = i26;
                                int i27 = (i23 * cCharValue) + i26;
                                int i28 = fVar.a;
                                cArr4[i28] = cArr2[(i22 * cCharValue) + i25];
                                cArr4[i28 + 1] = cArr2[i27];
                                $11 = (i24 + 121) % 128;
                            } else {
                                int i29 = (i22 * cCharValue) + i18;
                                int i30 = (i23 * cCharValue) + fVar.h;
                                int i31 = fVar.a;
                                cArr4[i31] = cArr2[i29];
                                cArr4[i31 + 1] = cArr2[i30];
                            }
                        }
                    }
                    fVar.a += 2;
                    i15 = i15;
                    d3 = d2;
                }
            }
            for (int i32 = 0; i32 < i2; i32++) {
                $11 = ($10 + 51) % 128;
                cArr4[i32] = (char) (cArr4[i32] ^ 13722);
            }
            objArr[0] = new String(cArr4);
        }

        public static b valueOf(String str) {
            h = (j + 3) % 128;
            b bVar = (b) Enum.valueOf(b.class, str);
            j = (h + 57) % 128;
            return bVar;
        }

        public static b[] values() {
            j = (h + 11) % 128;
            b[] bVarArr = (b[]) a.clone();
            int i2 = j + 41;
            h = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 76 / 0;
            }
            return bVarArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r7, byte r8, byte r9) {
        /*
            int r9 = r9 * 2
            int r9 = 3 - r9
            int r8 = r8 * 2
            int r8 = r8 + 1
            byte[] r0 = com.assaabloy.seos.c.c.g.$$a
            int r7 = r7 + 66
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L16
            r7 = r8
            r3 = r0
            r4 = r2
            r0 = r9
            goto L2c
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            int r9 = r9 + 1
            r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L2c:
            int r7 = r7 + r9
            r9 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.c.g.$$c(byte, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        i = 1;
        g = new int[]{1108317866, -675053485, 916463333, 938717051, -465922078, 1467144516, 1673428807, 746251845, -938644903, -1101998864, -1880039787, 1250146218, 389774884, 1656882298, -1507931473, -588890002, -493890885, -177624663};
        j = new char[]{62592, 42935, 21130, 3372, 47173, 21637, 2029, 45626, 28026, 6573, 46247, 26617, 4638, 52563, 31130, 5314, 51023, 29270, 12010, 55756, 29733, 10085, 53837, 36506, 14810, 54285, 34571, 13214, 61094, 39172, 13404, 62592, 42948, 21218, 3390, 47111, 21678, 1954, 45588, 28029, 6573, 46325, 26578, 4626, 52565, 31171, 5350, 50989, 29220, 11926, 55779, 29743, 10099, 53840, 36508, 14807, 54345, 34659, 13240, 61177, 39204, 13416, 62626, 42903, 21203, 3359, 47172, 21640, 2043, 45691, 28016, 6566, 46313, 26569, 4638, 52575, 31131, 5259, 50976, 29302, 11961, 55801, 29742, 10105, 53835, 62628, 42908, 21187, 3389, 47178, 21634, 2036, 45620, 28020, 6572, 46286, 26579, 4637, 52574, 62626, 42903, 21203, 3359, 47172, 21640, 2043, 45691, 28016, 6566, 46313, 26569, 4638, 52575, 31131, 5259, 50963, 29300, 12025, 55773, 29738, 10082, 53844, 36500, 14804, 54284, 34670, 13235, 61181, 39230, 16359, 27847, 39303, 50772, 29469, 40898, 52413, 31088, 42529, 53997, 62619, 42967, 21122, 3421, 47122, 62628, 42908, 21187, 3364, 47173, 21650, 2027, 45620, 28029, 6570, 46306, 12937, 25016, 38113, 52012, 32293, 37554, 49626, 29718, 43846, 57243, 29390, 41449, 54306, 2879, 49068, 53984, 305, 46157, 59609, 8181, 45662, 57617, 5158, 18582, 65526, 4667, 16755, 62868, 10461, 24344, 62028, 9860, 21975, 35068, 30241, 9497, 53318, 36795, 15067, 54790, 34160, 12469, 61429, 39736, 13914, 58637, 37070, 20356, 64314, 38482, 17807, 61682, 44081, 23393, 63166, 42469, 20694};
        f = 90313517673981945L;
    }

    public static /* synthetic */ Object c(int i2, int i3, int i4, Object[] objArr, int i5, int i10, int i11) {
        int i12 = (~(i4 | i11)) | i2;
        int i13 = (~((~i11) | i4)) | i2;
        int i14 = (~i2) | i4;
        int i15 = i2 + i4 + i10 + (440753341 * i5) + ((-634449194) * i3);
        int i16 = i15 * i15;
        int i17 = ((-907101825) * i2) + 1075183616 + ((-1421434046) * i4) + (i12 * (-1603099839)) + ((-1603099839) * i13) + (1603099839 * i14) + (181665792 * i10) + (780402688 * i5) + ((-180879360) * i3) + (353763328 * i16);
        int i18 = (i2 * 892202253) + 1676176333 + (i4 * 892200102) + (i12 * (-717)) + (i13 * (-717)) + (i14 * 717) + (i10 * 892200819) + (i5 * (-770690073)) + (i3 * 448958498) + (i16 * 1390542848);
        if (i17 + (i18 * i18 * (-1042677760)) != 1) {
            g gVar = (g) objArr[0];
            com.assaabloy.seos.c.d.a aVar = (com.assaabloy.seos.c.d.a) objArr[1];
            h = (i + 115) % 128;
            if (!d(aVar)) {
                return null;
            }
            gVar.d.add(com.assaabloy.seos.c.j.m.c(aVar));
            h = (i + 53) % 128;
            return null;
        }
        Map map = (Map) objArr[0];
        com.assaabloy.seos.c.d.a aVar2 = (com.assaabloy.seos.c.d.a) objArr[1];
        Object obj = objArr[2];
        h = (i + 117) % 128;
        List arrayList = (List) map.get(aVar2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(aVar2, arrayList);
            i = (h + 39) % 128;
        }
        arrayList.add(obj);
        return null;
    }

    static void init$0() {
        $$a = new byte[]{117, -116, -123, 47};
        $$b = 157;
    }

    private static void k(int[] iArr, int i2, Object[] objArr) throws Throwable {
        int i3;
        int i4;
        int i5;
        char[] cArr;
        long j2;
        n nVar = new n();
        char[] cArr2 = new char[4];
        int i10 = 2;
        char[] cArr3 = new char[iArr.length * 2];
        int[] iArr2 = g;
        int i11 = 451735595;
        Class cls = Integer.TYPE;
        int i12 = 16;
        int i13 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i14 = 0;
            while (i14 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i14])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i11);
                    if (objE == null) {
                        int bitsPerPixel = 2216 - ImageFormat.getBitsPerPixel(i13);
                        int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 20;
                        char cAlpha = (char) Color.alpha(i13);
                        byte b2 = (byte) i10;
                        byte b3 = (byte) (b2 - 2);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, doubleTapTimeout, cAlpha, -1131886286, false, $$c(b2, b3, b3), new Class[]{cls});
                    }
                    iArr3[i14] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i14++;
                    i11 = i11;
                    i12 = i12;
                    i13 = i13;
                    i10 = 2;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            i3 = i11;
            i4 = i12;
            i5 = i13;
            $11 = ($10 + 89) % 128;
            iArr2 = iArr3;
        } else {
            i3 = 451735595;
            i4 = 16;
            i5 = 0;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = g;
        long j3 = 0;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i15 = i5;
            while (i15 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i15])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE2 == null) {
                    byte b4 = (byte) 2;
                    byte b5 = (byte) (b4 - 2);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2218 - (ViewConfiguration.getZoomControlsTimeout() > j3 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j3 ? 0 : -1)), Color.alpha(i5) + 20, (char) (AndroidCharacter.getMirror('0') - '0'), -1131886286, false, $$c(b4, b5, b5), new Class[]{cls});
                }
                iArr6[i15] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i15++;
                j3 = j3;
                cArr2 = cArr2;
            }
            cArr = cArr2;
            j2 = j3;
            $11 = ($10 + 85) % 128;
            iArr5 = iArr6;
        } else {
            cArr = cArr2;
            j2 = 0;
        }
        int i16 = i5;
        System.arraycopy(iArr5, i16, iArr4, i16, length2);
        nVar.d = i16;
        while (true) {
            int i17 = nVar.d;
            if (i17 >= iArr.length) {
                objArr[0] = new String(cArr3, 0, i2);
                return;
            }
            int i18 = iArr[i17];
            char c = (char) (i18 >> 16);
            cArr[i16] = c;
            char c2 = (char) i18;
            cArr[1] = c2;
            char c3 = (char) (iArr[i17 + 1] >> 16);
            cArr[2] = c3;
            char c4 = (char) iArr[i17 + 1];
            cArr[3] = c4;
            nVar.e = (c << 16) + c2;
            nVar.b = (c3 << 16) + c4;
            n.a(iArr4);
            int i19 = 0;
            while (i19 < i4) {
                int i20 = nVar.e ^ iArr4[i19];
                nVar.e = i20;
                Object[] objArr4 = {nVar, Integer.valueOf(n.d(i20)), nVar, nVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18, (char) (1 - (Process.getElapsedCpuTime() > j2 ? 1 : (Process.getElapsedCpuTime() == j2 ? 0 : -1))), -1545368315, false, $$c(b10, b11, b11), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i19++;
                i4 = 16;
            }
            int i21 = nVar.e;
            int i22 = nVar.b;
            nVar.e = i22;
            nVar.b = i21;
            i4 = 16;
            int i23 = i21 ^ iArr4[16];
            nVar.b = i23;
            int i24 = i22 ^ iArr4[17];
            nVar.e = i24;
            cArr[0] = (char) (i24 >>> 16);
            cArr[1] = (char) i24;
            cArr[2] = (char) (i23 >>> 16);
            cArr[3] = (char) i23;
            n.a(iArr4);
            int i25 = nVar.d;
            cArr3[i25 * 2] = cArr[0];
            cArr3[(i25 * 2) + 1] = cArr[1];
            cArr3[(i25 * 2) + 2] = cArr[2];
            cArr3[(i25 * 2) + 3] = cArr[3];
            Object[] objArr5 = {nVar, nVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 1199;
                int iGreen = 18 - Color.green(0);
                char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                byte b12 = (byte) (3 & $$b);
                byte b13 = (byte) (b12 - 1);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSizeAndState, iGreen, touchSlop, -898472669, false, $$c(b12, b13, b13), new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            i16 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x01c6  */
    private static void l(int i2, char c, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        char c2;
        int i4;
        o oVar = new o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i2) {
                break;
            }
            $10 = ($11 + 47) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(j[i3 + i5])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    c2 = 1;
                    byte b2 = (byte) 0;
                    i4 = 2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1216, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 18, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 1794125508, false, $$c((byte) 44, b2, b2), new Class[]{cls});
                } else {
                    c2 = 1;
                    i4 = 2;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j2 = i5;
                long j3 = f;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c);
                objArr3[i4] = Long.valueOf(j3);
                objArr3[c2] = Long.valueOf(j2);
                objArr3[0] = l;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int keyRepeatTimeout = 2099 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 19;
                    char c3 = (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 60986);
                    byte b3 = (byte) 0;
                    String str$$c = $$c((byte) 45, b3, b3);
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatTimeout, jumpTapTimeout, c3, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[i4];
                objArr4[c2] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSize(0, 0) + 2386, Gravity.getAbsoluteGravity(0, 0) + 17, (char) (View.combineMeasuredStates(0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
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
            int i10 = oVar.a;
            if (i10 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            int i11 = $10 + 29;
            $11 = i11 % 128;
            if (i11 % 2 == 0) {
                cArr[i10] = (char) jArr[i10];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2385, 17 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                throw null;
            }
            cArr[i10] = (char) jArr[i10];
            Object[] objArr6 = {oVar, oVar};
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE5 == null) {
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(View.combineMeasuredStates(0, 0) + 2386, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 16, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 4678), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
        }
    }

    public final void a(com.assaabloy.seos.c.d.a aVar, WritableSeosObject writableSeosObject) {
        h = (i + 63) % 128;
        if (d(aVar)) {
            Object[] objArr = {this.a, aVar, com.assaabloy.seos.c.j.m.c(writableSeosObject)};
            int id = (int) Thread.currentThread().getId();
            int iNextInt = new Random().nextInt(1221050231);
            c(1164892031, (int) Runtime.getRuntime().freeMemory(), -1164892030, objArr, Process.myPid(), iNextInt, id);
            h = (i + 43) % 128;
        }
    }

    public final void b(com.assaabloy.seos.c.d.a aVar, SeosTag seosTag) {
        i = (h + 1) % 128;
        if (!d(aVar)) {
            h = (i + 71) % 128;
            return;
        }
        Object[] objArr = {this.a, aVar, com.assaabloy.seos.c.j.m.b(seosTag)};
        int id = (int) Thread.currentThread().getId();
        int iNextInt = new Random().nextInt(1221050231);
        c(1164892031, (int) Runtime.getRuntime().freeMemory(), -1164892030, objArr, Process.myPid(), iNextInt, id);
    }

    public final void d(com.assaabloy.seos.c.d.a aVar, Oid.State state) {
        h = (i + 7) % 128;
        if (d(aVar)) {
            this.c.put(aVar, state);
        } else {
            h = (i + 39) % 128;
        }
    }

    public final boolean e(WritableSeosObject writableSeosObject) {
        int i2 = h + 3;
        i = i2 % 128;
        int i3 = i2 % 2;
        boolean zContains = this.e.contains(writableSeosObject);
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        int i5 = h + 105;
        i = i5 % 128;
        if (i5 % 2 != 0) {
            return zContains;
        }
        throw null;
    }

    public final void e(e eVar) {
        int i2 = i + 3;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            this.b = r.a(eVar);
        } else {
            this.b = r.a(eVar);
            int i3 = 72 / 0;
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
    public static java.lang.Object[] b(android.content.Context r27, int r28, int r29) {
        /*
            Method dump skipped, instruction units count: 1716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.c.g.b(android.content.Context, int, int):java.lang.Object[]");
    }

    private static boolean d(com.assaabloy.seos.c.d.a aVar) {
        if (aVar instanceof com.assaabloy.seos.c.d.j) {
            return false;
        }
        int i2 = i;
        h = (i2 + 23) % 128;
        if (aVar instanceof com.assaabloy.seos.c.l) {
            return false;
        }
        h = (i2 + 121) % 128;
        return true;
    }

    public final void a(Oid oid) {
        int i2 = h + 59;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            this.d.add(com.assaabloy.seos.c.j.m.b(oid));
            int i3 = 0 / 0;
        } else {
            this.d.add(com.assaabloy.seos.c.j.m.b(oid));
        }
        i = (h + 113) % 128;
    }

    public final boolean e(Oid oid) {
        i = (h + 119) % 128;
        if (!c(this.a, oid)) {
            h = (i + 17) % 128;
            if (!c(this.c, oid)) {
                return false;
            }
        }
        i = (h + 103) % 128;
        return true;
    }

    private static <T> void a(Map<com.assaabloy.seos.c.d.a, List<T>> map, com.assaabloy.seos.c.d.a aVar, T t) {
        int id = (int) Thread.currentThread().getId();
        int iNextInt = new Random().nextInt(1221050231);
        c(1164892031, (int) Runtime.getRuntime().freeMemory(), -1164892030, new Object[]{map, aVar, t}, Process.myPid(), iNextInt, id);
    }

    public final void a(com.assaabloy.seos.c.d.a aVar) {
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int iMyPid = Process.myPid();
        c(1954294219, new Random().nextInt(1948554080), -1954294219, new Object[]{this, aVar}, (int) Process.getStartElapsedRealtime(), iMyPid, iMaxMemory);
    }

    public final void c(com.assaabloy.seos.c.d.a aVar, WritableSeosObject writableSeosObject) {
        int i2 = i + 43;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            d(aVar);
            throw null;
        }
        if (d(aVar)) {
            a(aVar, writableSeosObject);
            this.e.add(writableSeosObject);
            int i3 = h + 21;
            i = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 14 / 0;
            }
        }
    }

    public final boolean c() {
        int i2 = h + 31;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            if (!this.a.isEmpty()) {
                return true;
            }
            int i3 = i + 99;
            h = i3 % 128;
            if (i3 % 2 == 0) {
                if (!this.c.isEmpty() || !this.d.isEmpty()) {
                    return true;
                }
                int i4 = i + 5;
                h = i4 % 128;
                if (i4 % 2 == 0) {
                    return this.b.b();
                }
                this.b.b();
                throw null;
            }
            this.c.isEmpty();
            throw null;
        }
        this.a.isEmpty();
        throw null;
    }

    private static boolean c(Map<com.assaabloy.seos.c.d.a, ?> map, Oid oid) {
        Iterator<Map.Entry<com.assaabloy.seos.c.d.a, ?>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (Arrays.equals(it.next().getKey().oid().seosData(), oid.seosData())) {
                i = (h + 101) % 128;
                return true;
            }
            h = (i + 57) % 128;
        }
        return false;
    }
}
