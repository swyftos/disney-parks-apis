package com.assaabloy.mobilekeys.api.ble.b.a.d;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.b.a.j;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import java.lang.reflect.Method;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class c extends d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static byte[] a;
    private static int b;
    private static int c;

    @NotNull
    private static final Log4KeysLogger d;
    private static int e;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private static short[] j;

    public static final class a {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static byte[] a;
        private static int b;
        private static short[] c;
        private static int d;
        private static int e;
        private static int h;
        private static int j;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r6, byte r7, short r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.c.a.$$c
                int r7 = r7 * 2
                int r7 = r7 + 1
                int r8 = r8 + 98
                int r6 = r6 * 3
                int r6 = 4 - r6
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2a
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r8
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r7) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L23:
                r4 = r0[r6]
                r5 = r0
                r0 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L2a:
                int r8 = -r8
                int r8 = r8 + r0
                int r6 = r6 + 1
                r0 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.c.a.$$e(int, byte, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            h = 0;
            j = 1;
            e = 710479037;
            d = 1280141312;
            b = -1287180884;
            a = new byte[]{-77, -67, 93, -78, -69, 76, -77, 96, -99, SeosApduFactory.INS_AMR, -78, 76, -66, 95, -79, 109, -99, 70, 120, -117, 117, SeosApduFactory.INS_AUTHENTICATE, 102, -120, 84, -89, 118, 92, -86, -116, 112, -128, 126, 125, -97, SeosApduFactory.INS_SELECT_AID, 69, -85, 119, 64, SeosApduFactory.INS_REMOVE, 82, 23, -100, -83, -84, -85, 88, -96, 91, 69, 74, 74, -89, -74, 93, -93, 78, SeosApduFactory.INS_AMR, -69, 72, -75, 90, 124, -128, -79, 77, 78, 74, -89, -74, 13, -128, -70, 91, -75, 73, 125, -117, 79, -65, -76, 69, -78, 116, -12, -78, 78, 12, -52, -52, 50, 52, -57, -52, 62, -60, SeosApduFactory.INS_GET_DATA, 55, -49, -49, 34, 51, -61, -6, 14, -54, 58, 49, SeosApduFactory.INS_RESPONSE, 55, -15, 113, 55, SeosApduFactory.INS_GET_DATA, -119, 1, 57, 48, -49, -116, -50, 33, -55, -56, 52, 55, 51, -34, -49, 116, -7, -56, 52, 55, 51, -34, -49, 116, -7, -61, 34, -52, 48, 4, -14, 54, -58, -51, 60, SeosApduFactory.INS_GET_DATA, 13, -115, SeosApduFactory.INS_GET_DATA, 55, 117, 44, 44, 44, 44, 44, 44, 44, 44};
        }

        private a() {
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] b(int r34, int r35) {
            /*
                Method dump skipped, instruction units count: 1719
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.c.a.b(int, int):java.lang.Object[]");
        }

        private static void f(byte b2, int i, int i2, short s, int i3, Object[] objArr) throws Throwable {
            int i4;
            long j2;
            int i5;
            int i10;
            int i11;
            int length;
            byte[] bArr;
            l lVar = new l();
            StringBuilder sb = new StringBuilder();
            try {
                int i12 = 1;
                Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(d)};
                int i13 = 0;
                int i14 = 1036609180;
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1141 - ((byte) KeyEvent.getModifierMetaStateMask()), 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), -1683136635, false, $$e(b3, b4, (byte) (b4 + 2)), new Class[]{cls, cls});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                boolean z = iIntValue == -1;
                if (z) {
                    int i15 = ($11 + 27) % 128;
                    $10 = i15;
                    byte[] bArr2 = a;
                    if (bArr2 != null) {
                        $11 = (i15 + 107) % 128;
                        int length2 = bArr2.length;
                        byte[] bArr3 = new byte[length2];
                        $11 = (i15 + 89) % 128;
                        int i16 = 0;
                        while (i16 < length2) {
                            int i17 = i14;
                            Object[] objArr3 = {Integer.valueOf(bArr2[i16])};
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE2 == null) {
                                int i18 = 1348 - (CdmaCellLocation.convertQuartSecToDecDegrees(i13) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i13) == 0.0d ? 0 : -1));
                                int iRed = 19 - Color.red(i13);
                                char cResolveOpacity = (char) (Drawable.resolveOpacity(i13, i13) + 40574);
                                byte b5 = (byte) i13;
                                byte b10 = b5;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i18, iRed, cResolveOpacity, 174696306, false, $$e(b5, b10, (byte) (b10 + 3)), new Class[]{cls});
                            }
                            bArr3[i16] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                            i16++;
                            i14 = i17;
                            i12 = i12;
                            i13 = i13;
                        }
                        bArr2 = bArr3;
                    }
                    int i19 = i14;
                    i4 = i12;
                    int i20 = i13;
                    j2 = -4629929882874451924L;
                    if (bArr2 != null) {
                        byte[] bArr4 = a;
                        Object[] objArr4 = new Object[2];
                        objArr4[i4] = Integer.valueOf(e);
                        objArr4[i20] = Integer.valueOf(i2);
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i19);
                        if (objE3 == null) {
                            byte b11 = (byte) i20;
                            byte b12 = b11;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1142, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 18, (char) (TypedValue.complexToFraction(i20, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i20, 0.0f, 0.0f) == 0.0f ? 0 : -1)), -1683136635, false, $$e(b11, b12, (byte) (b12 + 2)), new Class[]{cls, cls});
                        }
                        iIntValue = (byte) (((byte) (((long) bArr4[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) d) ^ (-4629929882874451924L))));
                    } else {
                        iIntValue = (short) (((short) (((long) c[i2 + ((int) (((long) e) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) d) ^ (-4629929882874451924L))));
                    }
                } else {
                    i4 = 1;
                    j2 = -4629929882874451924L;
                }
                if (iIntValue > 0) {
                    int i21 = ((i2 + iIntValue) - 2) + ((int) (((long) e) ^ j2));
                    if (z) {
                        $11 = ($10 + 21) % 128;
                        i5 = i4;
                    } else {
                        i5 = 0;
                    }
                    lVar.c = i21 + i5;
                    int i22 = b;
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = sb;
                    objArr5[2] = Integer.valueOf(i22);
                    objArr5[i4] = Integer.valueOf(i);
                    objArr5[0] = lVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                    if (objE4 == null) {
                        byte b13 = (byte) 0;
                        byte b14 = b13;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(ImageFormat.getBitsPerPixel(0) + 2159, ((byte) KeyEvent.getModifierMetaStateMask()) + SeosApduFactory.INS_CORE_ADMINISTRATION, (char) (9699 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), 936435359, false, $$e(b13, b14, b14), new Class[]{Object.class, cls, cls, Object.class});
                    }
                    ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                    lVar.a = lVar.b;
                    byte[] bArr5 = a;
                    if (bArr5 != null) {
                        int i23 = $10 + 1;
                        $11 = i23 % 128;
                        if (i23 % 2 == 0) {
                            length = bArr5.length;
                            bArr = new byte[length];
                        } else {
                            length = bArr5.length;
                            bArr = new byte[length];
                        }
                        for (int i24 = 0; i24 < length; i24++) {
                            bArr[i24] = (byte) (((long) bArr5[i24]) ^ j2);
                        }
                        bArr5 = bArr;
                    }
                    if (bArr5 != null) {
                        i10 = i4;
                        i11 = i10;
                    } else {
                        i10 = i4;
                        i11 = 0;
                    }
                    lVar.e = i10;
                    while (lVar.e < iIntValue) {
                        if (i11 != 0) {
                            byte[] bArr6 = a;
                            int i25 = lVar.c;
                            lVar.c = i25 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i25]) ^ j2)) + s)) ^ b2));
                        } else {
                            short[] sArr = c;
                            int i26 = lVar.c;
                            lVar.c = i26 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i26]) ^ j2)) + s)) ^ b2));
                        }
                        sb.append(lVar.b);
                        lVar.a = lVar.b;
                        lVar.e++;
                        $11 = ($10 + 11) % 128;
                    }
                }
                objArr[0] = sb.toString();
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void g(int r6, int r7, short r8, java.lang.Object[] r9) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.c.a.$$a
                int r8 = r8 * 2
                int r1 = r8 + 1
                int r7 = r7 * 2
                int r7 = r7 + 99
                int r6 = r6 + 4
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L15
                r7 = r6
                r4 = r8
                r3 = r2
                goto L2c
            L15:
                r3 = r2
            L16:
                int r6 = r6 + 1
                byte r4 = (byte) r7
                r1[r3] = r4
                if (r3 != r8) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L25:
                int r3 = r3 + 1
                r4 = r0[r6]
                r5 = r7
                r7 = r6
                r6 = r5
            L2c:
                int r4 = -r4
                int r6 = r6 + r4
                r5 = r7
                r7 = r6
                r6 = r5
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.c.a.g(int, int, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{99, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -46, -111};
            $$b = 214;
        }

        static void init$1() {
            $$c = new byte[]{107, 8, -89, -111};
            $$d = 12;
        }

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(short r7, short r8, int r9) {
        /*
            int r8 = r8 * 3
            int r8 = 3 - r8
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.c.$$c
            int r9 = r9 * 2
            int r9 = r9 + 1
            int r7 = r7 + 98
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2f
        L15:
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r2
        L19:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L26
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L26:
            int r7 = r7 + 1
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L2f:
            int r7 = -r7
            int r7 = r7 + r0
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.c.$$g(short, short, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        f = 0;
        i = 1;
        h = 0;
        g = 1;
        j();
        new a((byte) 0);
        byte b2 = $$a[24];
        byte b3 = b2;
        Object[] objArr = new Object[1];
        w(b2, b3, b3, objArr);
        try {
            Object[] objArr2 = {Class.forName((String) objArr[0])};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(703 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), 42 - (ViewConfiguration.getTapTimeout() >> 16), (char) (4770 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0)), -1006623861, false, "b", new Class[]{Class.class});
            }
            d = (Log4KeysLogger) ((Method) objE).invoke(null, objArr2);
            i = (f + 123) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void init$0() {
        $$a = new byte[]{52, 17, -59, 1, -18, -4, 57, -57, -24, -6, 12, -6, -7, -16, -9, -16, 69, -69, -8, 7, -13, -9, 1, -12, 0, SeosApduFactory.INS_FS_OPS, 0, 63, -57, -21, 1, 53, -58, -16, 1, 49, -58, 46, -57, 45, -60, 48, -59, 57, -67};
        $$b = 95;
    }

    static void init$1() {
        $$c = new byte[]{78, 118, -102, 0};
        $$f = 208;
    }

    static void j() {
        b = 1524573001;
        e = 1280141377;
        c = -351583213;
        a = new byte[]{-48, -14, 109, -118, -41, 45, 18, -120, 37, -38, -61, -44, SeosApduFactory.INS_PUT_DATA, 40, -60, 46, -47, 16, -99, -35, -47, -34, 15, 48, -58, -98, -46, 45, -36, -46, -46, SeosApduFactory.INS_GET_DATA, 40, 18, -24, -47, 46, 49, -104, SeosApduFactory.INS_PUT_DATA, -59, 37, -38, -63, -36, 39, -61, -35, 97, -104, SeosApduFactory.INS_PUT_DATA, SeosApduFactory.INS_GET_DATA, 41, -48, -42, -38, 39, 44};
    }

    /* JADX WARN: Code duplicated, block: B:44:0x01d5 A[PHI: r4
  0x01d5: PHI (r4v6 int) = (r4v5 int), (r4v22 int) binds: [B:43:0x01d3, B:40:0x01c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:52:0x020a A[Catch: all -> 0x02eb, TryCatch #0 {all -> 0x02eb, blocks: (B:3:0x000f, B:6:0x002b, B:7:0x0056, B:18:0x008b, B:20:0x009c, B:22:0x00e5, B:29:0x011f, B:31:0x0133, B:32:0x0169, B:50:0x01ed, B:52:0x020a, B:53:0x023d), top: B:82:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0252  */
    /* JADX WARN: Code duplicated, block: B:58:0x0259 A[LOOP:1: B:57:0x0257->B:58:0x0259, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0268  */
    /* JADX WARN: Code duplicated, block: B:62:0x026c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0286  */
    /* JADX WARN: Code duplicated, block: B:68:0x0294  */
    /* JADX WARN: Code duplicated, block: B:71:0x029b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x029d  */
    /* JADX WARN: Code duplicated, block: B:73:0x02b8  */
    private static void u(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        int i5;
        int i10;
        int i11;
        long j2;
        int i12;
        int i13;
        int i14;
        Object objE;
        byte[] bArr;
        int i15;
        int i16;
        int i17;
        int length;
        byte[] bArr2;
        int i18;
        int i19;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i20 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(e)};
            int i21 = 0;
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            int i22 = 3;
            if (objE2 == null) {
                int size = View.MeasureSpec.getSize(0) + 1142;
                int i23 = 19 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                byte b3 = $$c[3];
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(size, i23, cResolveSizeAndState, -1683136635, false, $$g((byte) 2, b3, b3), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr2)).intValue();
            boolean z = iIntValue == -1;
            if (z) {
                $11 = ($10 + 93) % 128;
                byte[] bArr3 = a;
                if (bArr3 != null) {
                    int length2 = bArr3.length;
                    byte[] bArr4 = new byte[length2];
                    int i24 = 0;
                    while (i24 < length2) {
                        int i25 = i21;
                        $11 = ($10 + 77) % 128;
                        Object[] objArr3 = {Integer.valueOf(bArr3[i24])};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE3 == null) {
                            int mirror = AndroidCharacter.getMirror('0') + 1300;
                            int edgeSlop = 19 - (ViewConfiguration.getEdgeSlop() >> 16);
                            char cRed = (char) (Color.red(i25) + 40574);
                            byte b4 = (byte) i22;
                            i19 = i22;
                            byte b5 = $$c[i19];
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(mirror, edgeSlop, cRed, 174696306, false, $$g(b4, b5, b5), new Class[]{cls});
                        } else {
                            i19 = i22;
                        }
                        bArr4[i24] = ((Byte) ((Method) objE3).invoke(null, objArr3)).byteValue();
                        i24++;
                        i21 = i25;
                        i20 = i20;
                        i22 = i19;
                    }
                    bArr3 = bArr4;
                }
                i5 = i20;
                i10 = i21;
                i11 = i22;
                j2 = -4629929882874451924L;
                if (bArr3 != null) {
                    $10 = ($11 + 91) % 128;
                    byte[] bArr5 = a;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(b);
                    objArr4[i10] = Integer.valueOf(i3);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE4 == null) {
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(i10) + 1142;
                        int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19;
                        char c2 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                        byte b10 = $$c[i11];
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState, minimumFlingVelocity, c2, -1683136635, false, $$g((byte) 2, b10, b10), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr5[((Integer) ((Method) objE4).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                } else {
                    iIntValue = (short) (((short) (((long) j[i3 + ((int) (((long) b) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                }
            } else {
                i5 = 1;
                i10 = 0;
                i11 = 3;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i26 = $10;
                int i27 = i26 + 63;
                $11 = i27 % 128;
                if (i27 % 2 == 0) {
                    i12 = ((i3 + iIntValue) - 2) % ((int) (((long) b) & j2));
                    if (z) {
                        i13 = i26 + 53;
                        $11 = i13 % 128;
                        if (i13 % 2 == 0) {
                            i14 = i5;
                        }
                    }
                    lVar.c = i12 + i14;
                    int i28 = c;
                    Object[] objArr5 = new Object[4];
                    objArr5[i11] = sb;
                    objArr5[2] = Integer.valueOf(i28);
                    objArr5[i5] = Integer.valueOf(i2);
                    objArr5[i10] = lVar;
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                    if (objE == null) {
                        int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2158;
                        int iNormalizeMetaState2 = 20 - KeyEvent.normalizeMetaState(i10);
                        char scrollDefaultDelay = (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 9700);
                        byte b11 = $$c[i11];
                        byte b12 = b11;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, iNormalizeMetaState2, scrollDefaultDelay, 936435359, false, $$g(b11, b12, b12), new Class[]{Object.class, cls, cls, Object.class});
                    }
                    ((StringBuilder) ((Method) objE).invoke(null, objArr5)).append(lVar.b);
                    lVar.a = lVar.b;
                    bArr = a;
                    if (bArr != null) {
                        length = bArr.length;
                        bArr2 = new byte[length];
                        for (i18 = i10; i18 < length; i18++) {
                            bArr2[i18] = (byte) (((long) bArr[i18]) ^ j2);
                        }
                        bArr = bArr2;
                    }
                    if (bArr != null) {
                        i15 = i5;
                        i16 = i15;
                    } else {
                        $10 = ($11 + 93) % 128;
                        i15 = i10;
                        i16 = i5;
                    }
                    lVar.e = i16;
                    $11 = ($10 + 31) % 128;
                    while (lVar.e < iIntValue) {
                        i17 = $10 + 99;
                        $11 = i17 % 128;
                        if (i17 % 2 == 0) {
                            int i29 = 84 / 0;
                            if (i15 != 0) {
                                byte[] bArr6 = a;
                                int i30 = lVar.c;
                                lVar.c = i30 - 1;
                                lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i30]) ^ j2)) + s)) ^ b2));
                            } else {
                                short[] sArr = j;
                                int i31 = lVar.c;
                                lVar.c = i31 - 1;
                                lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i31]) ^ j2)) + s)) ^ b2));
                            }
                        } else if (i15 != 0) {
                            byte[] bArr7 = a;
                            int i32 = lVar.c;
                            lVar.c = i32 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i32]) ^ j2)) + s)) ^ b2));
                        } else {
                            short[] sArr2 = j;
                            int i33 = lVar.c;
                            lVar.c = i33 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr2[i33]) ^ j2)) + s)) ^ b2));
                        }
                        sb.append(lVar.b);
                        lVar.a = lVar.b;
                        lVar.e++;
                    }
                } else {
                    i12 = ((i3 + iIntValue) - 2) + ((int) (((long) b) ^ j2));
                    if (z) {
                        i13 = i26 + 53;
                        $11 = i13 % 128;
                        if (i13 % 2 == 0) {
                            i14 = i5;
                        }
                    }
                    lVar.c = i12 + i14;
                    int i210 = c;
                    Object[] objArr6 = new Object[4];
                    objArr6[i11] = sb;
                    objArr6[2] = Integer.valueOf(i210);
                    objArr6[i5] = Integer.valueOf(i2);
                    objArr6[i10] = lVar;
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                    if (objE == null) {
                        int scrollBarFadeDuration2 = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2158;
                        int iNormalizeMetaState3 = 20 - KeyEvent.normalizeMetaState(i10);
                        char scrollDefaultDelay2 = (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 9700);
                        byte b13 = $$c[i11];
                        byte b14 = b13;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration2, iNormalizeMetaState3, scrollDefaultDelay2, 936435359, false, $$g(b13, b14, b14), new Class[]{Object.class, cls, cls, Object.class});
                    }
                    ((StringBuilder) ((Method) objE).invoke(null, objArr6)).append(lVar.b);
                    lVar.a = lVar.b;
                    bArr = a;
                    if (bArr != null) {
                        length = bArr.length;
                        bArr2 = new byte[length];
                        while (i18 < length) {
                            bArr2[i18] = (byte) (((long) bArr[i18]) ^ j2);
                        }
                        bArr = bArr2;
                    }
                    if (bArr != null) {
                        i15 = i5;
                        i16 = i15;
                    } else {
                        $10 = ($11 + 93) % 128;
                        i15 = i10;
                        i16 = i5;
                    }
                    lVar.e = i16;
                    $11 = ($10 + 31) % 128;
                    while (lVar.e < iIntValue) {
                        i17 = $10 + 99;
                        $11 = i17 % 128;
                        if (i17 % 2 == 0) {
                            int i211 = 84 / 0;
                            if (i15 != 0) {
                                byte[] bArr8 = a;
                                int i34 = lVar.c;
                                lVar.c = i34 - 1;
                                lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr8[i34]) ^ j2)) + s)) ^ b2));
                            } else {
                                short[] sArr3 = j;
                                int i35 = lVar.c;
                                lVar.c = i35 - 1;
                                lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr3[i35]) ^ j2)) + s)) ^ b2));
                            }
                        } else if (i15 != 0) {
                            byte[] bArr9 = a;
                            int i36 = lVar.c;
                            lVar.c = i36 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr9[i36]) ^ j2)) + s)) ^ b2));
                        } else {
                            short[] sArr4 = j;
                            int i37 = lVar.c;
                            lVar.c = i37 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr4[i37]) ^ j2)) + s)) ^ b2));
                        }
                        sb.append(lVar.b);
                        lVar.a = lVar.b;
                        lVar.e++;
                    }
                }
                i14 = i10;
                lVar.c = i12 + i14;
                int i212 = c;
                Object[] objArr7 = new Object[4];
                objArr7[i11] = sb;
                objArr7[2] = Integer.valueOf(i212);
                objArr7[i5] = Integer.valueOf(i2);
                objArr7[i10] = lVar;
                objE = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE == null) {
                    int scrollBarFadeDuration3 = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2158;
                    int iNormalizeMetaState4 = 20 - KeyEvent.normalizeMetaState(i10);
                    char scrollDefaultDelay3 = (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 9700);
                    byte b15 = $$c[i11];
                    byte b16 = b15;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration3, iNormalizeMetaState4, scrollDefaultDelay3, 936435359, false, $$g(b15, b16, b16), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE).invoke(null, objArr7)).append(lVar.b);
                lVar.a = lVar.b;
                bArr = a;
                if (bArr != null) {
                    length = bArr.length;
                    bArr2 = new byte[length];
                    while (i18 < length) {
                        bArr2[i18] = (byte) (((long) bArr[i18]) ^ j2);
                    }
                    bArr = bArr2;
                }
                if (bArr != null) {
                    i15 = i5;
                    i16 = i15;
                } else {
                    $10 = ($11 + 93) % 128;
                    i15 = i10;
                    i16 = i5;
                }
                lVar.e = i16;
                $11 = ($10 + 31) % 128;
                while (lVar.e < iIntValue) {
                    i17 = $10 + 99;
                    $11 = i17 % 128;
                    if (i17 % 2 == 0) {
                        int i213 = 84 / 0;
                        if (i15 != 0) {
                            byte[] bArr10 = a;
                            int i38 = lVar.c;
                            lVar.c = i38 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr10[i38]) ^ j2)) + s)) ^ b2));
                        } else {
                            short[] sArr5 = j;
                            int i39 = lVar.c;
                            lVar.c = i39 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr5[i39]) ^ j2)) + s)) ^ b2));
                        }
                    } else if (i15 != 0) {
                        byte[] bArr11 = a;
                        int i310 = lVar.c;
                        lVar.c = i310 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr11[i310]) ^ j2)) + s)) ^ b2));
                    } else {
                        short[] sArr6 = j;
                        int i311 = lVar.c;
                        lVar.c = i311 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr6[i311]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    lVar.e++;
                }
            }
            objArr[i10] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void w(int r7, short r8, int r9, java.lang.Object[] r10) {
        /*
            int r9 = r9 * 3
            int r9 = 3 - r9
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.c.$$a
            int r7 = r7 * 4
            int r7 = 42 - r7
            int r8 = r8 * 2
            int r8 = 99 - r8
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r0
            r5 = r2
            r0 = r9
            goto L33
        L17:
            r3 = r9
            r9 = r8
            r8 = r3
            r3 = r2
        L1b:
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L2a
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L2a:
            int r8 = r8 + 1
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r0
            r0 = r6
        L33:
            int r8 = -r8
            int r0 = r0 + r8
            int r8 = r0 + (-6)
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r3
            r3 = r5
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.c.w(int, short, int, java.lang.Object[]):void");
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d.d
    protected final void b(@NotNull com.assaabloy.mobilekeys.api.ble.b.a.d.d.e eVar) {
        h = (g + 105) % 128;
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        if (eVar.e()) {
            int i2 = g + 21;
            h = i2 % 128;
            if (i2 % 2 != 0) {
                n().a();
                throw null;
            }
            n().a();
        }
        g = (h + 83) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.e
    public final boolean d() {
        g = (h + 37) % 128;
        return true;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d.d
    protected final void g() throws Throwable {
        l().a(new com.assaabloy.mobilekeys.api.ble.b.a.d.d.a((byte) 4), f());
        g = (h + 29) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d.d
    protected final void i() throws Throwable {
        g = (h + 39) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        u((byte) (ViewConfiguration.getScrollDefaultDelay() >> 16), 1488573459 - ExpandableListView.getPackedPositionType(0L), (-378686309) - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (short) (9 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), Color.argb(0, 0, 0, 0) - 51, objArr);
        log4KeysLogger.info(((String) objArr[0]).intern());
        h = (g + 125) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d.d
    protected final void b(@NotNull j jVar, @NotNull byte[] bArr, @NotNull byte[] bArr2) {
        int i2 = g + 45;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(jVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bArr2, ResidentOffersDataFactory.EMPTY_STRING);
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            int i3 = (int) Runtime.getRuntime().totalMemory();
            int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
            d.b(new Random().nextInt(1048153547), startElapsedRealtime2, startElapsedRealtime, 622565030, -622565028, new Object[]{this}, i3);
            int i4 = 20 / 0;
        } else {
            Intrinsics.checkNotNullParameter(jVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bArr2, ResidentOffersDataFactory.EMPTY_STRING);
            Object[] objArr = {this};
            int startElapsedRealtime3 = (int) Process.getStartElapsedRealtime();
            int i5 = (int) Runtime.getRuntime().totalMemory();
            d.b(new Random().nextInt(1048153547), (int) Process.getStartElapsedRealtime(), startElapsedRealtime3, 622565030, -622565028, objArr, i5);
        }
        int i10 = g + 41;
        h = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }
}
