package com.assaabloy.seos.c.b;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.domain.AccessListObject;
import com.assaabloy.seos.access.domain.AkeKeysetObject;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.domain.WritableSeosObject;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class l implements z {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static /* synthetic */ boolean a;
    private static long c;
    private static char[] d;
    private static int e;
    private static int f;
    private static int g;
    private static int h;
    private static int j;
    private final a b;

    /* JADX INFO: renamed from: com.assaabloy.seos.c.b.l$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static long a;
        private static int b;
        private static int d;
        private static char[] e;

        private static String $$e(short s, int i, byte b2) {
            int i2 = b2 * 3;
            int i3 = (i * 2) + 4;
            int i4 = s + 110;
            byte[] bArr = $$c;
            byte[] bArr2 = new byte[i2 + 1];
            int i5 = -1;
            if (bArr == null) {
                i3++;
                i4 = i2 + i4;
            }
            while (true) {
                i5++;
                bArr2[i5] = (byte) i4;
                if (i5 == i2) {
                    return new String(bArr2, 0);
                }
                byte b3 = bArr[i3];
                i3++;
                i4 += b3;
            }
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            b = 1;
            e = new char[]{62626, 62004, 63893, 59258, 61128, 54359, 54065, 56002, 49256, 53197, 46423, 48164, 48010, 41320, 43241, 38426, 40208, 33925, 33391, 35308, 30546, 32310, 26001, 22452, 20783, 23189, 17497, 19911, 30558, 28713, 31125, 25464, 27859, 5725, 7977, 6288, 632, 3012, 13642, 15909, 10133, 239, 1657, 3544, 4919, 6789, 8218, 10108, 11919, 13349, 15232, 16666, 18537, 20423, 21797, 23716, 25175, 26990, 28874, 30306, 32148, 33546, 35443, 37316, 38744, 40629, 42014, 43888, 45764, 47197, 49077, 50473, 52327, 54216, 55640, 62629, 62006, 63888, 59247, 61140, 62700, 62015, 63877, 59243, 61064, 54359, 54075, 55941, 49279, 53133, 46421, 48188, 48004, 41314, 43184, 38480, 40246, 33928, 33396, 35327, 30544, 32303, 25991, 25360, 27390, 20508, 24379, 18051, 40695, 39027, 37785, 36138, 33924, 48666, 47462, 45261, 43562, 42373, 57117, 54906, 53708, 62706};
            a = 7205336646843822682L;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] d(android.content.Context r31, int r32, int r33, int r34) {
            /*
                Method dump skipped, instruction units count: 1439
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.l.AnonymousClass5.d(android.content.Context, int, int, int):java.lang.Object[]");
        }

        /* JADX WARN: Code duplicated, block: B:53:0x028d  */
        /* JADX WARN: Code duplicated, block: B:54:0x028e  */
        private static void f(int i, char c, int i2, Object[] objArr) throws Throwable {
            Throwable cause;
            int i3;
            int i4;
            com.e.b.o oVar = new com.e.b.o();
            long[] jArr = new long[i];
            int i5 = 0;
            oVar.a = 0;
            while (true) {
                int i10 = oVar.a;
                if (i10 >= i) {
                    break;
                }
                int i11 = $11 + 19;
                $10 = i11 % 128;
                int i12 = i11 % 2;
                Class cls = Long.TYPE;
                Class cls2 = Integer.TYPE;
                if (i12 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(e[i2 >>> i10])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                        if (objE == null) {
                            i3 = 60986;
                            byte b2 = (byte) i5;
                            i4 = 1318219869;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 1217, 19 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 1794125508, false, $$e(b2, b3, b3), new Class[]{cls2});
                        } else {
                            i3 = 60986;
                            i4 = 1318219869;
                        }
                        Long l = (Long) ((Method) objE).invoke(null, objArr2);
                        l.longValue();
                        long j = i10;
                        long j2 = a;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(c);
                        objArr3[2] = Long.valueOf(j2);
                        objArr3[1] = Long.valueOf(j);
                        objArr3[i5] = l;
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                        if (objE2 == null) {
                            int i13 = (ExpandableListView.getPackedPositionForGroup(i5) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i5) == 0L ? 0 : -1)) + 2099;
                            int i14 = (AudioTrack.getMaxVolume() > 0 ? 1 : (AudioTrack.getMaxVolume() == 0 ? 0 : -1)) + 18;
                            char cBlue = (char) (Color.blue(i5) + i3);
                            byte b4 = (byte) ($$d & 1);
                            byte b5 = (byte) (b4 - 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i13, i14, cBlue, -386512572, false, $$e(b4, b5, b5), new Class[]{cls, cls, cls, cls2});
                        }
                        jArr[i10] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                        Object[] objArr4 = new Object[2];
                        objArr4[1] = oVar;
                        objArr4[i5] = oVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                        if (objE3 == null) {
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), KeyEvent.normalizeMetaState(i5) + 17, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE3).invoke(null, objArr4);
                        i5 = i5;
                    } catch (Throwable th2) {
                        cause = th2.getCause();
                        if (cause != null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    int i15 = i5;
                    Object[] objArr5 = {Integer.valueOf(e[i2 + i10])};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    if (objE4 == null) {
                        byte b10 = (byte) i15;
                        byte b11 = b10;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(ImageFormat.getBitsPerPixel(i15) + 1218, (ViewConfiguration.getScrollBarSize() >> 8) + 19, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), 1794125508, false, $$e(b10, b11, b11), new Class[]{cls2});
                    }
                    Long l2 = (Long) ((Method) objE4).invoke(null, objArr5);
                    l2.longValue();
                    Object[] objArr6 = {l2, Long.valueOf(i10), Long.valueOf(a), Integer.valueOf(c)};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                    if (objE5 == null) {
                        int trimmedLength = 2099 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 19;
                        char cArgb = (char) (Color.argb(0, 0, 0, 0) + 60986);
                        byte b12 = (byte) ($$d & 1);
                        byte b13 = (byte) (b12 - 1);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength, absoluteGravity, cArgb, -386512572, false, $$e(b12, b13, b13), new Class[]{cls, cls, cls, cls2});
                    }
                    jArr[i10] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                    Object[] objArr7 = {oVar, oVar};
                    Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE6 == null) {
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 17 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 4680), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE6).invoke(null, objArr7);
                    i5 = 0;
                }
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            char[] cArr = new char[i];
            oVar.a = 0;
            while (true) {
                int i16 = oVar.a;
                if (i16 >= i) {
                    break;
                }
                cArr[i16] = (char) jArr[i16];
                Object[] objArr8 = {oVar, oVar};
                Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE7 == null) {
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(((byte) KeyEvent.getModifierMetaStateMask()) + 2387, 16 - ExpandableListView.getPackedPositionChild(0L), (char) (4679 - Color.green(0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE7).invoke(null, objArr8);
            }
            String str = new String(cArr);
            int i17 = $11 + 73;
            $10 = i17 % 128;
            if (i17 % 2 != 0) {
                throw null;
            }
            objArr[0] = str;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void g(short r6, byte r7, byte r8, java.lang.Object[] r9) {
            /*
                int r7 = r7 * 3
                int r0 = 1 - r7
                int r6 = r6 + 4
                int r8 = r8 + 98
                byte[] r1 = com.assaabloy.seos.c.b.l.AnonymousClass5.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                int r7 = 0 - r7
                if (r1 != 0) goto L16
                r8 = r6
                r3 = r1
                r4 = r2
                r1 = r7
                goto L2f
            L16:
                r3 = r2
            L17:
                int r6 = r6 + 1
                byte r4 = (byte) r8
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L28
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L28:
                r3 = r1[r6]
                r5 = r8
                r8 = r6
                r6 = r3
                r3 = r1
                r1 = r5
            L2f:
                int r6 = -r6
                int r6 = r6 + r1
                r1 = r8
                r8 = r6
                r6 = r1
                r1 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.l.AnonymousClass5.g(short, byte, byte, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{26, -22, -76, SeosApduFactory.INS_FS_OPS};
            $$b = 230;
        }

        static void init$1() {
            $$c = new byte[]{60, 109, -67, SeosApduFactory.INS_GET_DATA};
            $$d = 119;
        }
    }

    public static final class a {
        public final int c;
        public final List<C0110a> d;

        /* JADX INFO: renamed from: com.assaabloy.seos.c.b.l$a$a, reason: collision with other inner class name */
        public static final class C0110a {
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static int $10;
            private static int $11;
            private static int a;
            private static int b;
            private static int[] c;
            private static short[] f;
            private static byte[] g;
            private static int i;
            public final int d;
            public final boolean e;

            /* JADX WARN: Code duplicated, block: B:10:0x0026  */
            /* JADX WARN: Code duplicated, block: B:8:0x0020  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            private static java.lang.String $$c(short r5, short r6, int r7) {
                /*
                    int r5 = r5 * 2
                    int r0 = 1 - r5
                    int r7 = r7 + 4
                    byte[] r1 = com.assaabloy.seos.c.b.l.a.C0110a.$$a
                    int r6 = 101 - r6
                    byte[] r0 = new byte[r0]
                    r2 = 0
                    int r5 = 0 - r5
                    if (r1 != 0) goto L15
                    r4 = r5
                    r6 = r7
                    r3 = r2
                    goto L2a
                L15:
                    r3 = r7
                    r7 = r6
                    r6 = r3
                    r3 = r2
                L19:
                    byte r4 = (byte) r7
                    r0[r3] = r4
                    int r6 = r6 + 1
                    if (r3 != r5) goto L26
                    java.lang.String r5 = new java.lang.String
                    r5.<init>(r0, r2)
                    return r5
                L26:
                    r4 = r1[r6]
                    int r3 = r3 + 1
                L2a:
                    int r7 = r7 + r4
                    goto L19
                */
                throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.l.a.C0110a.$$c(short, short, int):java.lang.String");
            }

            static {
                init$0();
                $10 = 0;
                $11 = 1;
                c = new int[]{641378381, -874499967, 247625325, 141562654, 1636901373, -135869626, -209307456, -689206801, -1453066769, -1314567843, -1733404262, 1946741240, 317929458, 1942381140, -370519847, 1011794643, -497256833, 1344511547};
                a = -212251789;
                b = 1280141405;
                i = 1090791115;
                g = new byte[]{-46, 52, -42, 59, -28, -41, -42, -47, 34, -38, 1, 40, -62, 15, -23, -34, 63, -47, 13, 8, -112, -41, -42, -47, 34, -38, 1, 40, -61, 39, 33, -46, 42, -33, 33, 56, -60, -46, 42, -38, 36, 46, 61, -16, 35, -46, -44, 32, 63, -59, -46, 42, -38, 36, 46, 61, -16, 35, -46, 37, -44, 9, -56, -46, 42, -38, 36, 46, 61, -16, 35, -46, 46, -39, 33, -63, 45, 41, 9, -7, 35, -46, -33, -47, 45, 63, -33, 43, -46, 58, 9, SeosApduFactory.INS_REMOVE, -47, 110, -106, 42, 37, -35, 42, -45, 32, 25, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, -35, 63, -46, -42, 47, -47, -39, 46, 33, 14, -14, -35, 63, -61, 33, SeosApduFactory.INS_PUT_DATA, 37, -46, 39, -35, 43, 42, -39, 41, SeosApduFactory.INS_PUT_DATA, 14, 12, 44, -41, -15, -56, 61, -46, -41, 36, -63, 14, -13, 35, -46, 44, 44, 44, 44, 44, 44, 44, 44};
            }

            C0110a(int i2, boolean z) {
                this.d = i2;
                this.e = z;
            }

            /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
                java.util.NoSuchElementException
                	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
                	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
                	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
                	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
                	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
                */
            public static java.lang.Object[] d(android.content.Context r34, int r35, int r36) {
                /*
                    Method dump skipped, instruction units count: 1920
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.l.a.C0110a.d(android.content.Context, int, int):java.lang.Object[]");
            }

            private static void h(int[] iArr, int i2, Object[] objArr) throws Throwable {
                int i3;
                long j;
                com.e.b.n nVar = new com.e.b.n();
                char[] cArr = new char[4];
                int i4 = 2;
                char[] cArr2 = new char[iArr.length * 2];
                int[] iArr2 = c;
                Class cls = Integer.TYPE;
                int i5 = 0;
                if (iArr2 != null) {
                    $11 = ($10 + 15) % 128;
                    int length = iArr2.length;
                    i3 = 451735595;
                    int[] iArr3 = new int[length];
                    int i10 = 0;
                    j = 0;
                    while (i10 < length) {
                        $10 = ($11 + 9) % 128;
                        try {
                            Object[] objArr2 = {Integer.valueOf(iArr2[i10])};
                            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                            if (objE == null) {
                                byte b2 = (byte) i5;
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.makeMeasureSpec(i5, i5) + 2217, 21 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), -1131886286, false, $$c(b2, (byte) (b2 | 33), (byte) (-1)), new Class[]{cls});
                            }
                            iArr3[i10] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                            i10++;
                            $10 = ($11 + 107) % 128;
                            i4 = i4;
                            i5 = 0;
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    }
                    iArr2 = iArr3;
                } else {
                    i3 = 451735595;
                    j = 0;
                }
                int i11 = i4;
                int length2 = iArr2.length;
                int[] iArr4 = new int[length2];
                int[] iArr5 = c;
                if (iArr5 != null) {
                    int length3 = iArr5.length;
                    int[] iArr6 = new int[length3];
                    $10 = ($11 + 99) % 128;
                    int i12 = 0;
                    while (i12 < length3) {
                        $11 = ($10 + 31) % 128;
                        Object[] objArr3 = {Integer.valueOf(iArr5[i12])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                        if (objE2 == null) {
                            byte b3 = (byte) 0;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.getDefaultSize(0, 0) + 2217, (Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)) + 19, (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), -1131886286, false, $$c(b3, (byte) (b3 | 33), (byte) (-1)), new Class[]{cls});
                        }
                        iArr6[i12] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                        i12++;
                        cArr = cArr;
                        iArr5 = iArr5;
                        length3 = length3;
                    }
                    iArr5 = iArr6;
                }
                char[] cArr3 = cArr;
                char c2 = 0;
                System.arraycopy(iArr5, 0, iArr4, 0, length2);
                nVar.d = 0;
                while (true) {
                    int i13 = nVar.d;
                    if (i13 >= iArr.length) {
                        objArr[0] = new String(cArr2, 0, i2);
                        return;
                    }
                    int i14 = iArr[i13];
                    char c3 = (char) (i14 >> 16);
                    cArr3[c2] = c3;
                    char c4 = (char) i14;
                    cArr3[1] = c4;
                    int i15 = 16;
                    char c5 = (char) (iArr[i13 + 1] >> 16);
                    cArr3[i11] = c5;
                    char c10 = (char) iArr[i13 + 1];
                    cArr3[3] = c10;
                    nVar.e = (c3 << 16) + c4;
                    nVar.b = (c5 << 16) + c10;
                    com.e.b.n.a(iArr4);
                    int i16 = 0;
                    while (i16 < i15) {
                        int i17 = nVar.e ^ iArr4[i16];
                        nVar.e = i17;
                        int iD = com.e.b.n.d(i17);
                        Object[] objArr4 = new Object[4];
                        objArr4[3] = nVar;
                        objArr4[i11] = nVar;
                        objArr4[1] = Integer.valueOf(iD);
                        objArr4[0] = nVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                        if (objE3 == null) {
                            byte b4 = (byte) 0;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1200, TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18, (char) View.getDefaultSize(0, 0), -1545368315, false, $$c(b4, (byte) (b4 | 35), (byte) (-1)), new Class[]{Object.class, cls, Object.class, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        nVar.e = nVar.b;
                        nVar.b = iIntValue;
                        i16++;
                        i15 = i15;
                    }
                    int i18 = nVar.e;
                    int i19 = nVar.b;
                    nVar.e = i19;
                    nVar.b = i18;
                    int i20 = i18 ^ iArr4[i15];
                    nVar.b = i20;
                    int i21 = i19 ^ iArr4[17];
                    nVar.e = i21;
                    cArr3[0] = (char) (i21 >>> 16);
                    cArr3[1] = (char) i21;
                    cArr3[i11] = (char) (i20 >>> 16);
                    cArr3[3] = (char) i20;
                    com.e.b.n.a(iArr4);
                    int i22 = nVar.d;
                    cArr2[i22 * 2] = cArr3[0];
                    cArr2[(i22 * 2) + 1] = cArr3[1];
                    cArr2[(i22 * 2) + 2] = cArr3[i11];
                    cArr2[(i22 * 2) + 3] = cArr3[3];
                    int i23 = i11;
                    Object[] objArr5 = new Object[i23];
                    objArr5[1] = nVar;
                    objArr5[0] = nVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                    if (objE4 == null) {
                        byte b5 = (byte) 0;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1200, ExpandableListView.getPackedPositionChild(j) + 19, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), -898472669, false, $$c(b5, (byte) (b5 | 34), (byte) (-1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    i11 = i23;
                    c2 = 0;
                }
            }

            static void init$0() {
                $$a = new byte[]{60, 109, -67, SeosApduFactory.INS_GET_DATA};
                $$b = 233;
            }

            /* JADX WARN: Code duplicated, block: B:62:0x028e A[PHI: r1
  0x028e: PHI (r1v8 int) = (r1v7 int), (r1v32 int) binds: [B:61:0x028c, B:58:0x027c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:63:0x0291 A[PHI: r1
  0x0291: PHI (r1v29 int) = (r1v7 int), (r1v32 int) binds: [B:61:0x028c, B:58:0x027c] A[DONT_GENERATE, DONT_INLINE]] */
            private static void j(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
                int i5;
                long j;
                int i10;
                int i11;
                int i12;
                int i13;
                int i14;
                com.e.b.l lVar = new com.e.b.l();
                StringBuilder sb = new StringBuilder();
                int i15 = 2;
                try {
                    int i16 = 1;
                    Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(b)};
                    int i17 = 0;
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 + 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1142 - Gravity.getAbsoluteGravity(0, 0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), -1683136635, false, $$c(b3, b4, (byte) (-b4)), new Class[]{cls, cls});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    boolean z = iIntValue == -1;
                    if (z) {
                        byte[] bArr = g;
                        if (bArr != null) {
                            int length = bArr.length;
                            byte[] bArr2 = new byte[length];
                            int i18 = 0;
                            while (i18 < length) {
                                int i19 = $10 + 33;
                                $11 = i19 % 128;
                                if (i19 % i15 == 0) {
                                    Object[] objArr3 = {Integer.valueOf(bArr[i18])};
                                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                                    if (objE2 == null) {
                                        byte b5 = (byte) i17;
                                        byte b10 = b5;
                                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1348 - ExpandableListView.getPackedPositionType(0L), Color.rgb(i17, i17, i17) + 16777235, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 40574), 174696306, false, $$c(b5, b10, (byte) (b10 - 1)), new Class[]{cls});
                                    }
                                    bArr2[i18] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                                } else {
                                    i15 = i15;
                                    i16 = i16;
                                    Object[] objArr4 = {Integer.valueOf(bArr[i18])};
                                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                                    if (objE3 == null) {
                                        byte b11 = (byte) 0;
                                        byte b12 = b11;
                                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1349 - (Process.getElapsedCpuTime() > r10 ? 1 : (Process.getElapsedCpuTime() == r10 ? 0 : -1)), 18 - ExpandableListView.getPackedPositionChild(r10), (char) (40574 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), 174696306, false, $$c(b11, b12, (byte) (b12 - 1)), new Class[]{cls});
                                    }
                                    bArr2[i18] = ((Byte) ((Method) objE3).invoke(null, objArr4)).byteValue();
                                    i18++;
                                }
                                i16 = i16;
                                i15 = i15;
                                i17 = 0;
                            }
                            bArr = bArr2;
                        }
                        int i20 = i15;
                        i5 = i16;
                        j = -4629929882874451924L;
                        if (bArr != null) {
                            int i21 = $10 + 63;
                            $11 = i21 % 128;
                            if (i21 % 2 == 0) {
                                byte[] bArr3 = g;
                                Object[] objArr5 = new Object[i20];
                                objArr5[i5] = Integer.valueOf(a);
                                objArr5[0] = Integer.valueOf(i3);
                                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                                if (objE4 == null) {
                                    byte b13 = (byte) 0;
                                    byte b14 = (byte) (b13 + 1);
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(ImageFormat.getBitsPerPixel(0) + 1143, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19, (char) (ViewConfiguration.getScrollBarSize() >> 8), -1683136635, false, $$c(b13, b14, (byte) (-b14)), new Class[]{cls, cls});
                                }
                                i14 = ((byte) (((long) bArr3[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) % (-4629929882874451924L))) << ((int) (((long) b) / (-4629929882874451924L)));
                            } else {
                                byte[] bArr4 = g;
                                Object[] objArr6 = new Object[2];
                                objArr6[i5] = Integer.valueOf(a);
                                objArr6[0] = Integer.valueOf(i3);
                                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(r4);
                                if (objE5 == null) {
                                    byte b15 = (byte) 0;
                                    byte b16 = (byte) (b15 + 1);
                                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 19, (char) (1 - (Process.getElapsedCpuTime() > r10 ? 1 : (Process.getElapsedCpuTime() == r10 ? 0 : -1))), -1683136635, false, $$c(b15, b16, (byte) (-b16)), new Class[]{cls, cls});
                                }
                                i14 = ((byte) (((long) bArr4[((Integer) ((Method) objE5).invoke(null, objArr6)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) b) ^ (-4629929882874451924L)));
                            }
                            iIntValue = (byte) i14;
                        } else {
                            iIntValue = (short) (((short) (((long) f[i3 + ((int) (((long) a) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) b) ^ (-4629929882874451924L))));
                        }
                    } else {
                        i5 = 1;
                        j = -4629929882874451924L;
                    }
                    if (iIntValue > 0) {
                        int i22 = $10 + 95;
                        $11 = i22 % 128;
                        if (i22 % 2 == 0) {
                            i10 = ((i3 + iIntValue) << 4) + ((int) (((long) a) + j));
                            if (z) {
                                i11 = i5;
                            } else {
                                i11 = 0;
                            }
                        } else {
                            i10 = ((i3 + iIntValue) - 2) + ((int) (((long) a) ^ j));
                            if (z) {
                                i11 = i5;
                            } else {
                                i11 = 0;
                            }
                        }
                        lVar.c = i10 + i11;
                        int i23 = i;
                        Object[] objArr7 = new Object[4];
                        objArr7[3] = sb;
                        objArr7[2] = Integer.valueOf(i23);
                        objArr7[i5] = Integer.valueOf(i2);
                        objArr7[0] = lVar;
                        Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                        if (objE6 == null) {
                            byte b17 = (byte) 0;
                            byte b18 = (byte) (b17 + 3);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 2157, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 20, (char) (9700 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 936435359, false, $$c(b17, b18, (byte) (b18 - 4)), new Class[]{Object.class, cls, cls, Object.class});
                        }
                        ((StringBuilder) ((Method) objE6).invoke(null, objArr7)).append(lVar.b);
                        lVar.a = lVar.b;
                        byte[] bArr5 = g;
                        if (bArr5 != null) {
                            int length2 = bArr5.length;
                            byte[] bArr6 = new byte[length2];
                            for (int i24 = 0; i24 < length2; i24++) {
                                bArr6[i24] = (byte) (((long) bArr5[i24]) ^ j);
                            }
                            bArr5 = bArr6;
                        }
                        if (bArr5 != null) {
                            $10 = ($11 + 3) % 128;
                            i12 = i5;
                            i13 = i12;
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
                                byte[] bArr7 = g;
                                int i25 = lVar.c;
                                lVar.c = i25 - 1;
                                lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i25]) ^ j)) + s)) ^ b2));
                            } else {
                                short[] sArr = f;
                                int i26 = lVar.c;
                                lVar.c = i26 - 1;
                                lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i26]) ^ j)) + s)) ^ b2));
                            }
                            sb.append(lVar.b);
                            lVar.a = lVar.b;
                            i12 = lVar.e + 1;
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
        }

        /* synthetic */ a(List list, int i, byte b) {
            this(list, i);
        }

        private a(List<C0110a> list, int i) {
            this.d = Collections.unmodifiableList(list);
            this.c = i;
        }
    }

    public static final class e implements ac<l> {
        private static int b = 1;
        private static int e;

        private static /* synthetic */ Object a(Object[] objArr) {
            int i = b;
            int i2 = (((i & (-100)) | ((~i) & 99)) + ((i & 99) << 1)) % 128;
            e = i2;
            int i3 = ((i2 ^ 122) + ((i2 & 122) << 1)) - 1;
            b = i3 % 128;
            if (i3 % 2 != 0) {
                return Boolean.TRUE;
            }
            throw null;
        }

        private static /* synthetic */ Object b(Object[] objArr) {
            l lVar;
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[1];
            byte[] bArr = (byte[]) objArr[2];
            int i = e;
            int i2 = (i ^ 51) + ((i & 51) << 1);
            b = i2 % 128;
            if (i2 % 2 == 0) {
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                lVar = (l) e(1265702567, iMaxMemory, (int) Process.getStartUptimeMillis(), new Object[]{bVar, bArr}, -1265702563, Process.myTid(), Process.myPid());
                int i3 = 39 / 0;
            } else {
                int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
                lVar = (l) e(1265702567, iMaxMemory2, (int) Process.getStartUptimeMillis(), new Object[]{bVar, bArr}, -1265702563, Process.myTid(), Process.myPid());
            }
            int i4 = e;
            b = (((i4 | 67) << 1) - (i4 ^ 67)) % 128;
            return lVar;
        }

        private static /* synthetic */ Object c(Object[] objArr) {
            int i = b;
            int i2 = (i ^ 45) + ((i & 45) << 1);
            e = i2 % 128;
            if (i2 % 2 == 0) {
                return Boolean.TRUE;
            }
            throw null;
        }

        public static /* synthetic */ Object e(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i10) {
            int i11 = ~i;
            int i12 = ~i4;
            int i13 = (~(i11 | i12)) | (~(i12 | i2));
            int i14 = ~i2;
            int i15 = i13 | (~(i14 | i | i4));
            int i16 = i12 | i;
            int i17 = (~(i2 | i)) | (~i16);
            int i18 = i16 | i14;
            int i19 = i + i4 + i5 + ((-1468046718) * i10) + (327422179 * i3);
            int i20 = i19 * i19;
            int i21 = (677926197 * i) + 1810235392 + (1154460365 * i4) + (i15 * (-238267084)) + ((-238267084) * i17) + (238267084 * i18) + (916193280 * i5) + (1933049856 * i10) + (743702528 * i3) + (286654464 * i20);
            int i22 = (i * (-645773371)) + 280972133 + (i4 * (-645772067)) + (i15 * (-652)) + (i17 * (-652)) + (i18 * 652) + (i5 * (-645772719)) + (i10 * 1523302178) + (i3 * 1475409363) + (i20 * (-1007288320));
            int i23 = i21 + (i22 * i22 * (-492175360));
            if (i23 == 1) {
                return e(objArr);
            }
            if (i23 == 2) {
                return c(objArr);
            }
            if (i23 == 3) {
                return b(objArr);
            }
            if (i23 != 4) {
                return a(objArr);
            }
            byte b2 = 0;
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[0];
            byte[] bArr = (byte[]) objArr[1];
            e = (b + 7) % 128;
            if (bVar.b() == 63) {
                int i24 = e;
                int i25 = i24 & 113;
                int i26 = -(-((i24 ^ 113) | i25));
                b = (((i25 | i26) << 1) - (i26 ^ i25)) % 128;
                if (bVar.a() == -1) {
                    l lVar = new l(bArr, b2);
                    int i27 = b;
                    e = (((i27 | 45) << 1) - (i27 ^ 45)) % 128;
                    return lVar;
                }
            }
            throw com.assaabloy.seos.c.j.x.a(bVar.b(), bVar.a());
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            Object[] objArr = {this, bVar};
            return ((Boolean) e(-1322468981, new Random().nextInt(1542195369), (int) Thread.currentThread().getId(), objArr, 1322468982, (int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().totalMemory())).booleanValue();
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            Object[] objArr = {this, bVar, bArr};
            return (z) e(273671316, (int) Thread.currentThread().getId(), (int) Process.getStartUptimeMillis(), objArr, -273671313, Thread.activeCount(), (int) Runtime.getRuntime().totalMemory());
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b() {
            Object[] objArr = {this};
            return ((Boolean) e(-517577638, (int) Runtime.getRuntime().maxMemory(), (int) SystemClock.uptimeMillis(), objArr, 517577640, Process.myTid(), (int) Runtime.getRuntime().maxMemory())).booleanValue();
        }

        private static /* synthetic */ Object e(Object[] objArr) {
            e eVar = (e) objArr[0];
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[1];
            int i = e;
            int i2 = i & 57;
            int i3 = (i ^ 57) | i2;
            int i4 = (i2 ^ i3) + ((i3 & i2) << 1);
            b = i4 % 128;
            if (i4 % 2 == 0) {
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                bVar.d(((Boolean) e(-517577638, iMaxMemory, (int) SystemClock.uptimeMillis(), new Object[]{eVar}, 517577640, Process.myTid(), (int) Runtime.getRuntime().maxMemory())).booleanValue());
                throw null;
            }
            Object[] objArr2 = {eVar};
            if (bVar.d(((Boolean) e(-517577638, (int) Runtime.getRuntime().maxMemory(), (int) SystemClock.uptimeMillis(), objArr2, 517577640, Process.myTid(), (int) Runtime.getRuntime().maxMemory())).booleanValue()) && bVar.c() == -53) {
                int i5 = e;
                b = (((i5 & 120) + (i5 | 120)) - 1) % 128;
                return true;
            }
            int i10 = b;
            int i11 = ((i10 ^ 57) | (i10 & 57)) << 1;
            int i12 = -(((~i10) & 57) | (i10 & (-58)));
            int i13 = ((i11 | i12) << 1) - (i12 ^ i11);
            e = i13 % 128;
            if (i13 % 2 == 0) {
                return Boolean.FALSE;
            }
            throw null;
        }

        private static l e(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            Object[] objArr = {bVar, bArr};
            return (l) e(1265702567, (int) Runtime.getRuntime().maxMemory(), (int) Process.getStartUptimeMillis(), objArr, -1265702563, Process.myTid(), Process.myPid());
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean e() {
            Object[] objArr = {this};
            return ((Boolean) e(-460733321, (int) Runtime.getRuntime().freeMemory(), (int) Runtime.getRuntime().maxMemory(), objArr, 460733321, (int) Process.getStartElapsedRealtime(), (int) Runtime.getRuntime().freeMemory())).booleanValue();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, short r7, byte r8) {
        /*
            int r8 = r8 + 102
            int r6 = r6 * 3
            int r0 = r6 + 1
            int r7 = r7 * 4
            int r7 = 3 - r7
            byte[] r1 = com.assaabloy.seos.c.b.l.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r4 = r6
            r8 = r7
            r3 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r6) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L21:
            int r7 = r7 + 1
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L2a:
            int r4 = -r4
            int r7 = r7 + r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.l.$$c(byte, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        j = 1;
        f = 0;
        h = 1;
        b();
        int i = (j + 19) % 128;
        g = i;
        a = true;
        int i2 = i + 53;
        j = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* synthetic */ l(byte[] bArr, byte b) {
        this(bArr);
    }

    public static /* synthetic */ Object a(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i10) {
        int i11 = ~i;
        int i12 = ~i4;
        int i13 = ~i5;
        int i14 = (~(i11 | i12 | i13)) | (~(i4 | i5));
        int i15 = ~(i11 | i13);
        int i16 = i4 | i15;
        int i17 = (~(i5 | i)) | i15 | (~(i12 | i));
        int i18 = i + i4 + i10 + (296844165 * i3) + (1729652556 * i2);
        int i19 = i18 * i18;
        int i20 = ((i * 599922083) - 580124672) + (599922083 * i4) + (2088888926 * i14) + ((-117189444) * i16) + ((-2088888926) * i17) + ((-1606156288) * i10) + ((-279707648) * i3) + ((-265289728) * i2) + (2117271552 * i19);
        int i21 = (i * (-1181628991)) + 1322814002 + (i4 * (-1181628991)) + (i14 * (-118)) + (i16 * (-236)) + (i17 * 118) + (i10 * (-1181629109)) + (i3 * (-698251017)) + (i2 * 1773125444) + (i19 * 938541056);
        int i22 = i20 + (i21 * i21 * (-109772800));
        if (i22 != 1) {
            return i22 != 2 ? e(objArr) : d(objArr);
        }
        return b(objArr);
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        a aVar = (a) objArr[0];
        WritableSeosObject writableSeosObject = (WritableSeosObject) objArr[1];
        int i = f + 103;
        h = i % 128;
        int i2 = i % 2;
        byte[] bArrSeosData = writableSeosObject.seosData();
        if (i2 != 0) {
            Object[] objArr2 = {bArrSeosData, com.assaabloy.seos.c.j.p.e(aVar.d), Integer.valueOf(aVar.c)};
            int i3 = (int) Runtime.getRuntime().totalMemory();
            int iMyTid = Process.myTid();
            return (byte[]) a(-546456763, Process.myTid(), objArr2, Process.myPid(), 546456763, i3, iMyTid);
        }
        Object[] objArr3 = {bArrSeosData, com.assaabloy.seos.c.j.p.e(aVar.d), Integer.valueOf(aVar.c)};
        int i4 = (int) Runtime.getRuntime().totalMemory();
        int iMyTid2 = Process.myTid();
        throw null;
    }

    private static a c(final byte[] bArr) throws Throwable {
        ArrayList arrayList = new ArrayList();
        byte b = 0;
        final com.assaabloy.seos.c.j.d.c.a aVarC = com.assaabloy.seos.c.j.d.c.d(bArr, 0).e(new com.assaabloy.seos.c.j.s() { // from class: com.assaabloy.seos.c.b.i0
            @Override // com.assaabloy.seos.c.j.s
            public final boolean test(Object obj) {
                return l.d(bArr, (com.assaabloy.seos.c.j.d.c.a) obj);
            }
        }).c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.b.j0
            @Override // com.assaabloy.seos.c.j.q
            public final Object get() {
                return l.a();
            }
        });
        int i = aVarC.d;
        int i2 = -1;
        if (i == 92) {
            if (aVarC.a > 2) {
                int i3 = f + 105;
                h = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = new Object[1];
                    i(55 >> (PointF.length(1.0f, 1.0f) > 1.0f ? 1 : (PointF.length(1.0f, 1.0f) == 1.0f ? 0 : -1)), (char) (KeyEvent.getMaxKeyCode() * 115), ViewConfiguration.getLongPressTimeout() - 29, objArr);
                    throw com.assaabloy.seos.c.j.x.a(((String) objArr[0]).intern());
                }
                Object[] objArr2 = new Object[1];
                i((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 33, (char) (KeyEvent.getMaxKeyCode() >> 16), 30 - (ViewConfiguration.getLongPressTimeout() >> 16), objArr2);
                throw com.assaabloy.seos.c.j.x.a(((String) objArr2[0]).intern());
            }
            arrayList.add(new a.C0110a(com.assaabloy.seos.c.j.d.c.c(bArr, aVarC.b).e(new com.assaabloy.seos.c.j.s() { // from class: com.assaabloy.seos.c.b.k0
                @Override // com.assaabloy.seos.c.j.s
                public final boolean test(Object obj) {
                    return l.a(aVarC, (com.assaabloy.seos.c.j.d.c.C0115c) obj);
                }
            }).c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.b.l0
                @Override // com.assaabloy.seos.c.j.q
                public final Object get() {
                    return l.d();
                }
            }).a, false));
        } else {
            if (i != 77) {
                Object[] objArr3 = new Object[1];
                i(38 - View.MeasureSpec.getSize(0), (char) (59904 - Color.green(0)), 155 - KeyEvent.getDeadChar(0, 0), objArr3);
                throw com.assaabloy.seos.c.j.x.a(((String) objArr3[0]).intern());
            }
            int i4 = aVarC.b;
            final int i5 = aVarC.e;
            while (true) {
                com.assaabloy.seos.c.j.d.c.C0115c c0115cC = com.assaabloy.seos.c.j.d.c.c(bArr, i4).e(new com.assaabloy.seos.c.j.s() { // from class: com.assaabloy.seos.c.b.m0
                    @Override // com.assaabloy.seos.c.j.s
                    public final boolean test(Object obj) {
                        return l.c(bArr, (com.assaabloy.seos.c.j.d.c.C0115c) obj);
                    }
                }).c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.b.n0
                    @Override // com.assaabloy.seos.c.j.q
                    public final Object get() {
                        return l.e();
                    }
                });
                int i10 = c0115cC.d;
                int i11 = bArr[i10] & 255;
                boolean z = i10 < bArr.length - 1;
                com.assaabloy.seos.c.j.q qVar = new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.b.o0
                    @Override // com.assaabloy.seos.c.j.q
                    public final Object get() {
                        return l.c();
                    }
                };
                if (!c0115cC.c) {
                    if (i11 == 0 && z) {
                        Object[] objArr4 = new Object[1];
                        k(View.MeasureSpec.getMode(0) + 43, false, "\uffbf\u0003\u0000\u0013\u0000\uffbf\u0000\u0005\u0013\u0004\u0011\uffbf\u0005\u0014\u000b\u000b\uffbf\u000f\u0011\b\f\b\u0013\b\u0015\u0004\uffbf\u000b\u0004\r\u0006\u0013\u0007\uffbf\b\r\u0003\b\u0002\u0000\u0013\u000e\u0011\ufff3\u0011\u0000\b\u000b\b\r\u0006", 52 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), ExpandableListView.getPackedPositionType(0L) + 194, objArr4);
                        throw com.assaabloy.seos.c.j.x.a(((String) objArr4[0]).intern());
                    }
                    if (i11 == 0 || i11 == 128) {
                        h = (f + 79) % 128;
                    } else {
                        com.assaabloy.seos.c.j.d.c.e eVarC = com.assaabloy.seos.c.j.d.c.a(bArr, c0115cC.d).c(qVar);
                        if (eVarC.b != bArr.length) {
                            Object[] objArr5 = new Object[1];
                            i(40 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) ((Process.myTid() >> 22) + 3672), KeyEvent.normalizeMetaState(0) + 115, objArr5);
                            throw com.assaabloy.seos.c.j.x.a(((String) objArr5[0]).intern());
                        }
                        i2 = eVarC.d;
                    }
                    arrayList.add(new a.C0110a(c0115cC.a, false));
                    return new a(arrayList, i2, b);
                }
                if (i11 == 128) {
                    if (z) {
                        f = (h + 27) % 128;
                        Object[] objArr6 = new Object[1];
                        k((Process.myPid() >> 22) + 33, false, "\u0015ￃￓ\u001bￛￓￃ\u000f\b\u0011\n\u0017\u000bￃ\t\u0012\u0015ￃ\u0006\u0012\u0011\u0016\u0017\u0015\u0018\u0006\u0017\b\u0007ￃ\u0017\u0004\n\ufff7\u0015\u0004\f\u000f\f\u0011\nￃ\u0007\u0004\u0017\u0004ￃ\u0004\t\u0017\b", 50 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 189 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr6);
                        throw com.assaabloy.seos.c.j.x.a(((String) objArr6[0]).intern());
                    }
                    arrayList.add(new a.C0110a(c0115cC.a, false));
                    h = (f + 83) % 128;
                } else if (i11 != 0) {
                    com.assaabloy.seos.c.j.d.c.e eVarC2 = com.assaabloy.seos.c.j.d.c.a(bArr, c0115cC.d).e(new com.assaabloy.seos.c.j.s() { // from class: com.assaabloy.seos.c.b.p0
                        @Override // com.assaabloy.seos.c.j.s
                        public final boolean test(Object obj) {
                            return l.d(i5, (com.assaabloy.seos.c.j.d.c.e) obj);
                        }
                    }).c(qVar);
                    arrayList.add(new a.C0110a(c0115cC.a, false));
                    i4 = eVarC2.b;
                } else {
                    if (!z) {
                        Object[] objArr7 = new Object[1];
                        i((ViewConfiguration.getKeyRepeatDelay() >> 16) + 52, (char) (39891 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), (ViewConfiguration.getLongPressTimeout() >> 16) + 63, objArr7);
                        throw com.assaabloy.seos.c.j.x.a(((String) objArr7[0]).intern());
                    }
                    int i12 = c0115cC.d + 1;
                    arrayList.add(new a.C0110a(c0115cC.a, true));
                    i4 = i12;
                }
            }
        }
        return new a(arrayList, i2, b);
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        com.assaabloy.seos.c.d.a aVar = (com.assaabloy.seos.c.d.a) objArr[0];
        SeosTag seosTag = (SeosTag) objArr[1];
        final a aVar2 = (a) objArr[2];
        int i = h + 85;
        f = i % 128;
        int i2 = i % 2;
        com.assaabloy.seos.c.j.r<WritableSeosObject> dataForTag = aVar.getDataForTag(seosTag);
        if (i2 != 0) {
            dataForTag.c(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.b.q0
                @Override // com.assaabloy.seos.c.j.n
                public final Object apply(Object obj) {
                    return l.c(aVar2, (WritableSeosObject) obj);
                }
            });
            throw null;
        }
        Object objC = dataForTag.c(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.b.q0
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return l.c(aVar2, (WritableSeosObject) obj);
            }
        });
        int i3 = h + 119;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            return objC;
        }
        throw null;
    }

    private static /* synthetic */ Object e(Object[] objArr) throws Throwable {
        int i = 0;
        byte[] bArr = (byte[]) objArr[0];
        List list = (List) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        if (list.isEmpty()) {
            return iIntValue == -1 ? bArr : Arrays.copyOfRange(bArr, 0, Math.min(iIntValue, bArr.length));
        }
        int i2 = 0;
        com.assaabloy.seos.c.j.d.c.a aVarC = null;
        while (i < list.size()) {
            a.C0110a c0110a = (a.C0110a) list.get(i);
            com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.j.d.c.a> rVarB = b(bArr, i2, c0110a);
            if (!rVarB.b()) {
                break;
            }
            int i3 = h + 87;
            f = i3 % 128;
            if (i3 % 2 != 0) {
                rVarB.c();
                boolean z = c0110a.e;
                throw null;
            }
            aVarC = rVarB.c();
            if (c0110a.e) {
                int i4 = f + 35;
                h = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = aVarC.e;
                    throw null;
                }
                i2 = aVarC.e;
            } else {
                i2 = aVarC.b;
            }
            i++;
        }
        if (i < list.size()) {
            return com.assaabloy.seos.c.j.f.c;
        }
        if (!a && aVarC == null) {
            throw new AssertionError();
        }
        int iMin = Math.min(bArr.length, aVarC.e);
        if (iIntValue == -1) {
            int i10 = h + 49;
            f = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
        } else {
            iMin = Math.min(iIntValue + i2, iMin);
        }
        return Arrays.copyOfRange(bArr, i2, iMin);
    }

    static void init$0() {
        $$a = new byte[]{85, -66, 11, 93};
        $$b = 177;
    }

    private l(byte[] bArr) throws Throwable {
        a aVarC = c(bArr);
        this.b = aVarC;
        if (aVarC.d.isEmpty()) {
            Object[] objArr = new Object[1];
            i(KeyEvent.getDeadChar(0, 0) + 30, (char) (View.MeasureSpec.getSize(0) + 33425), (-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr);
            throw com.assaabloy.seos.c.j.x.a(((String) objArr[0]).intern());
        }
    }

    private static com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.j.d.c.a> b(byte[] bArr, int i, a.C0110a c0110a) throws Throwable {
        com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.j.d.c.a> rVarE;
        while (true) {
            com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.j.d.c.a> rVarD = com.assaabloy.seos.c.j.d.c.d(bArr, i);
            if (!rVarD.b()) {
                int i2 = h + 49;
                f = i2 % 128;
                if (i2 % 2 != 0) {
                    rVarE = com.assaabloy.seos.c.j.r.e();
                    int i3 = 11 / 0;
                } else {
                    rVarE = com.assaabloy.seos.c.j.r.e();
                }
                f = (h + 75) % 128;
                return rVarE;
            }
            com.assaabloy.seos.c.j.d.c.a aVarC = rVarD.c();
            if (aVarC.d == c0110a.d) {
                h = (f + 83) % 128;
                return com.assaabloy.seos.c.j.r.a(aVarC);
            }
            i = aVarC.e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:45:0x01b2  */
    private static void i(int i, char c2, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        com.e.b.o oVar = new com.e.b.o();
        long[] jArr = new long[i];
        oVar.a = 0;
        while (true) {
            int i4 = oVar.a;
            if (i4 >= i) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(d[i2 + i4])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    byte b = (byte) 0;
                    i3 = -171558535;
                    byte b2 = b;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1217 - Drawable.resolveOpacity(0, 0), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19, (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), 1794125508, false, $$c(b, b2, (byte) (b2 | 8)), new Class[]{cls});
                } else {
                    i3 = -171558535;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                Object[] objArr3 = {l, Long.valueOf(i4), Long.valueOf(c), Integer.valueOf(c2)};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int i5 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2098;
                    int tapTimeout = 19 - (ViewConfiguration.getTapTimeout() >> 16);
                    char cResolveSize = (char) (View.resolveSize(0, 0) + 60986);
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    String str$$c = $$c(b3, b4, (byte) (b4 | 9));
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i5, tapTimeout, cResolveSize, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {oVar, oVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2385 - ImageFormat.getBitsPerPixel(0), 16 - ImageFormat.getBitsPerPixel(0), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 4678), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
        char[] cArr = new char[i];
        oVar.a = 0;
        $11 = ($10 + 17) % 128;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i) {
                objArr[0] = new String(cArr);
                return;
            }
            int i11 = $11 + 83;
            $10 = i11 % 128;
            if (i11 % 2 != 0) {
                cArr[i10] = (char) jArr[i10];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(Color.alpha(0) + 2386, 17 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (4679 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                throw null;
            }
            cArr[i10] = (char) jArr[i10];
            Object[] objArr6 = {oVar, oVar};
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE5 == null) {
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), Color.alpha(0) + 17, (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:47:0x01b8  */
    private static void k(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        int i4;
        int i5 = $10 + 87;
        $11 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
        if (str != null) {
            charArray = str.toCharArray();
            $11 = ($10 + 85) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr2 = new char[i2];
        mVar.d = 0;
        while (true) {
            int i10 = mVar.d;
            if (i10 >= i2) {
                break;
            }
            $11 = ($10 + 23) % 128;
            char c2 = cArr[i10];
            mVar.e = c2;
            char c3 = (char) (i3 + c2);
            cArr2[i10] = c3;
            try {
                Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(e)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int iGreen = Color.green(0) + 1274;
                    int tapTimeout = 19 - (ViewConfiguration.getTapTimeout() >> 16);
                    char offsetBefore = (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    byte b = (byte) 0;
                    i4 = 224540892;
                    byte b2 = b;
                    String str$$c = $$c(b, b2, b2);
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iGreen, tapTimeout, offsetBefore, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    i4 = 224540892;
                }
                cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1162 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 19, (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 4786), -1425669691, false, $$c(b3, b4, (byte) (b4 + 2)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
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
        if (i > 0) {
            $11 = ($10 + 51) % 128;
            mVar.c = i;
            char[] cArr3 = new char[i2];
            System.arraycopy(cArr2, 0, cArr3, 0, i2);
            int i11 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i2 - i11, i11);
            int i12 = mVar.c;
            System.arraycopy(cArr3, i12, cArr2, 0, i2 - i12);
        }
        if (z) {
            char[] cArr4 = new char[i2];
            mVar.d = 0;
            while (true) {
                int i13 = mVar.d;
                if (i13 >= i2) {
                    break;
                }
                int i14 = $10 + 105;
                $11 = i14 % 128;
                if (i14 % 2 == 0) {
                    cArr4[i13] = cArr2[(i2 << i13) >>> 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - View.resolveSizeAndState(0, 0, 0), 19 - (ViewConfiguration.getTapTimeout() >> 16), (char) (4785 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), -1425669691, false, $$c(b5, b10, (byte) (b10 + 2)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr4[i13] = cArr2[(i2 - i13) - 1];
                    Object[] objArr5 = {mVar, mVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE4 == null) {
                        byte b11 = (byte) 0;
                        byte b12 = b11;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (Process.myPid() >> 22) + 19, (char) (Drawable.resolveOpacity(0, 0) + 4786), -1425669691, false, $$c(b11, b12, (byte) (b12 + 2)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0092  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:45:0x0109  */
    /* JADX WARN: Code duplicated, block: B:46:0x0118  */
    /* JADX WARN: Code duplicated, block: B:48:0x0124  */
    /* JADX WARN: Code duplicated, block: B:50:0x0130  */
    /* JADX WARN: Code duplicated, block: B:51:0x013a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0141  */
    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) throws Throwable {
        com.assaabloy.seos.c.j.r rVarE;
        boolean z;
        com.assaabloy.seos.c.j.r<byte[]> rVarD;
        int i;
        com.assaabloy.seos.c.j.r<AkeKeysetObject> rVarAkeKey;
        byte[] bArrA;
        SeosTag seosTag = new SeosTag(this.b.d.get(0).d);
        com.assaabloy.seos.c.d.a aVarI = gVar.i();
        if (gVar.b(aVarI)) {
            rVarE = (com.assaabloy.seos.c.j.r) o.a((int) Process.getStartUptimeMillis(), new Object[]{seosTag}, (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.elapsedRealtime(), 620825982, -620825981, (int) SystemClock.uptimeMillis());
        } else {
            rVarE = com.assaabloy.seos.c.j.r.e();
        }
        boolean zB = rVarE.b();
        boolean z2 = zB || aVarI.e(seosTag);
        if (zB || aVarI.a(seosTag) >= aVarI.a(AccessListObject.AccessType.GET.seosTag())) {
            z = true;
        } else {
            h = (f + 23) % 128;
            z = false;
        }
        if (!(aVarI instanceof com.assaabloy.seos.c.d.j)) {
            if (z2) {
                int i2 = f + 65;
                int i3 = i2 % 128;
                h = i3;
                if (i2 % 2 == 0) {
                    int i4 = 95 / 0;
                    if (z) {
                        f = (i3 + 9) % 128;
                        if (d.b(gVar, gVar.i(), seosTag, AccessListObject.AccessType.GET)) {
                            if (zB) {
                                bArrA = ((o.c) rVarE.c()).a(gVar, this.b);
                                if (bArrA.length == 0) {
                                    f = (h + 115) % 128;
                                    rVarD = com.assaabloy.seos.c.j.r.e();
                                } else {
                                    rVarD = com.assaabloy.seos.c.j.r.a(bArrA);
                                }
                            } else if (KeyNumber.isKeysetTag(seosTag)) {
                                rVarAkeKey = aVarI.akeKey(KeyNumber.fromSeosTag(seosTag));
                                if (rVarAkeKey.b()) {
                                    f = (h + 79) % 128;
                                    rVarD = a(gVar, aVarI, rVarAkeKey.c());
                                } else {
                                    rVarD = com.assaabloy.seos.c.j.r.e();
                                }
                            } else if (seosTag.tag() == com.assaabloy.seos.c.d.c.a.tag()) {
                                rVarD = com.assaabloy.seos.c.j.o.c(gVar, aVarI, seosTag, this.b);
                                h = (f + 117) % 128;
                            } else if (seosTag.tag() == com.assaabloy.seos.c.d.h.d.tag()) {
                                i = f + 111;
                                h = i % 128;
                                if (i % 2 == 0) {
                                    rVarD = com.assaabloy.seos.c.j.o.d(gVar, aVarI, seosTag, this.b);
                                    int i5 = 87 / 0;
                                } else {
                                    rVarD = com.assaabloy.seos.c.j.o.d(gVar, aVarI, seosTag, this.b);
                                }
                            } else {
                                rVarD = (com.assaabloy.seos.c.j.r) a(-489322849, new Random().nextInt(), new Object[]{aVarI, seosTag, this.b}, Process.myPid(), 489322851, (int) Runtime.getRuntime().maxMemory(), (int) Process.getStartElapsedRealtime());
                            }
                        }
                    }
                } else if (z) {
                    f = (i3 + 9) % 128;
                    if (d.b(gVar, gVar.i(), seosTag, AccessListObject.AccessType.GET)) {
                        if (zB) {
                            bArrA = ((o.c) rVarE.c()).a(gVar, this.b);
                            if (bArrA.length == 0) {
                                f = (h + 115) % 128;
                                rVarD = com.assaabloy.seos.c.j.r.e();
                            } else {
                                rVarD = com.assaabloy.seos.c.j.r.a(bArrA);
                            }
                        } else if (KeyNumber.isKeysetTag(seosTag)) {
                            rVarAkeKey = aVarI.akeKey(KeyNumber.fromSeosTag(seosTag));
                            if (rVarAkeKey.b()) {
                                f = (h + 79) % 128;
                                rVarD = a(gVar, aVarI, rVarAkeKey.c());
                            } else {
                                rVarD = com.assaabloy.seos.c.j.r.e();
                            }
                        } else if (seosTag.tag() == com.assaabloy.seos.c.d.c.a.tag()) {
                            rVarD = com.assaabloy.seos.c.j.o.c(gVar, aVarI, seosTag, this.b);
                            h = (f + 117) % 128;
                        } else if (seosTag.tag() == com.assaabloy.seos.c.d.h.d.tag()) {
                            i = f + 111;
                            h = i % 128;
                            if (i % 2 == 0) {
                                rVarD = com.assaabloy.seos.c.j.o.d(gVar, aVarI, seosTag, this.b);
                                int i10 = 87 / 0;
                            } else {
                                rVarD = com.assaabloy.seos.c.j.o.d(gVar, aVarI, seosTag, this.b);
                            }
                        } else {
                            rVarD = (com.assaabloy.seos.c.j.r) a(-489322849, new Random().nextInt(), new Object[]{aVarI, seosTag, this.b}, Process.myPid(), 489322851, (int) Runtime.getRuntime().maxMemory(), (int) Process.getStartElapsedRealtime());
                        }
                    }
                }
            }
            rVarD = com.assaabloy.seos.c.j.r.e();
        } else if (zB) {
            bArrA = ((o.c) rVarE.c()).a(gVar, this.b);
            if (bArrA.length == 0) {
                f = (h + 115) % 128;
                rVarD = com.assaabloy.seos.c.j.r.e();
            } else {
                rVarD = com.assaabloy.seos.c.j.r.a(bArrA);
            }
        } else if (KeyNumber.isKeysetTag(seosTag)) {
            rVarAkeKey = aVarI.akeKey(KeyNumber.fromSeosTag(seosTag));
            if (rVarAkeKey.b()) {
                f = (h + 79) % 128;
                rVarD = a(gVar, aVarI, rVarAkeKey.c());
            } else {
                rVarD = com.assaabloy.seos.c.j.r.e();
            }
        } else if (seosTag.tag() == com.assaabloy.seos.c.d.c.a.tag()) {
            rVarD = com.assaabloy.seos.c.j.o.c(gVar, aVarI, seosTag, this.b);
            h = (f + 117) % 128;
        } else if (seosTag.tag() == com.assaabloy.seos.c.d.h.d.tag()) {
            i = f + 111;
            h = i % 128;
            if (i % 2 == 0) {
                rVarD = com.assaabloy.seos.c.j.o.d(gVar, aVarI, seosTag, this.b);
                int i11 = 87 / 0;
            } else {
                rVarD = com.assaabloy.seos.c.j.o.d(gVar, aVarI, seosTag, this.b);
            }
        } else {
            rVarD = (com.assaabloy.seos.c.j.r) a(-489322849, new Random().nextInt(), new Object[]{aVarI, seosTag, this.b}, Process.myPid(), 489322851, (int) Runtime.getRuntime().maxMemory(), (int) Process.getStartElapsedRealtime());
        }
        if (!rVarD.b()) {
            return new com.assaabloy.seos.c.g.c();
        }
        List<a.C0110a> list = this.b.d;
        return new com.assaabloy.seos.c.g.c((byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), Integer.valueOf(list.get(list.size() - 1).d), rVarD.c()}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority()), StatusWord.NO_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean d(byte[] bArr, com.assaabloy.seos.c.j.d.c.a aVar) {
        int i = h;
        f = (i + 59) % 128;
        if (aVar.e != bArr.length) {
            return false;
        }
        f = (i + 57) % 128;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.assaabloy.seos.c.a d() throws Throwable {
        f = (h + 87) % 128;
        Object[] objArr = new Object[1];
        i(13 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 22583), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 215, objArr);
        com.assaabloy.seos.c.a aVarA = com.assaabloy.seos.c.j.x.a(((String) objArr[0]).intern());
        int i = h + 119;
        f = i % 128;
        if (i % 2 == 0) {
            return aVarA;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean d(int i, com.assaabloy.seos.c.j.d.c.e eVar) {
        int i2 = h + 57;
        int i3 = i2 % 128;
        f = i3;
        if (i2 % 2 != 0) {
            if (eVar.b / eVar.d != i) {
                return false;
            }
        } else if (eVar.b + eVar.d != i) {
            return false;
        }
        int i4 = i3 + 67;
        h = i4 % 128;
        if (i4 % 2 != 0) {
            return true;
        }
        throw null;
    }

    static void b() {
        d = new char[]{30236, 37934, 45652, 53279, 65151, 7274, 14931, 22775, 26297, 33929, 41609, 49376, 61151, 3267, 11057, 18730, 22278, 30001, 37730, 45396, 57180, 65021, 7095, 14754, 18382, 26025, 33784, 44562, 52242, 59956, 62615, 5809, 12418, 21210, 31980, 40701, 47327, 55848, 58420, 1564, 8285, 17008, 27714, 36372, 43429, 52145, 54685, 63463, 4592, 13272, 23967, 32568, 39177, 47895, 50533, 59192, 287, 11490, 20149, 26781, 35469, 38123, 46800, 28499, 36204, 43864, 51546, 59176, 1341, 8983, 16886, 32764, 40414, 48074, 55777, 63387, 5509, 12912, 20584, 20035, 27687, 35430, 43034, 50701, 58609, 732, 8394, 24236, 31979, 39574, 46960, 54642, 62290, 4362, 3881, 11541, 19217, 27131, 34784, 42450, 50126, 57782, 8092, 15750, 23164, 30766, 38417, 46124, 53879, 61514, 61005, 3298, 10954, 18642, 26300, 64207, 6394, 16092, 23755, 29371, 37037, 46727, 54393, 59939, 2132, 11844, 19518, 25118, 32844, 42992, 50656, 56287, 63933, 8127, 15826, 21399, 29030, 38736, 46403, 52026, 59700, 3868, 8940, 16618, 26268, 34005, 39607, 47260, 57032, 64625, 4711, 12377, 22083, 29757, 35350, 7828, 64674, 55946, 47252, 38632, 29884, 21214, 12324, 3633, 60429, 51742, 43110, 34311, 25664, 17328, 8622, 16278, 7584, 64499, 55749, 47053, 38252, 29478, 20787, 12127, 3384, 60265, 50819, 42115, 33445, 24793, 32493, 23756, 15069, 6184, 63035, 54273, 45592, 62607, 5813, 12427, 21149, 31995, 40692, 47249, 55844, 58402, 1564, 8216, 16993, 27655, 36441, 43432, 52146, 54677, 63471, 4583, 13255, 24026, 32552, 44221, 20105, 26801, 2722, 9429, 50907, 57578, 33300, 48152, 24122, 30826, 6737, 13425, 54884};
        c = 8328758894163072720L;
        e = -2108220215;
    }

    public static byte[] b(byte[] bArr, List<a.C0110a> list, int i) {
        Object[] objArr = {bArr, list, Integer.valueOf(i)};
        int i2 = (int) Runtime.getRuntime().totalMemory();
        int iMyTid = Process.myTid();
        return (byte[]) a(-546456763, Process.myTid(), objArr, Process.myPid(), 546456763, i2, iMyTid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.assaabloy.seos.c.a e() throws Throwable {
        Object obj;
        int i = h + 53;
        f = i % 128;
        if (i % 2 != 0) {
            Object[] objArr = new Object[1];
            k(73 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, (char) 14, 1, 1), false, "\u000e\u0005\u000b\u0000￬\u0013\u0012\b\u000b\uffbf\u0011\u0004\u0003\u0000\u0004\u0007\uffbf\u0003\u0004\u0003\r\u0004\u0013\u0017\u0004\uffbf\u0003\u0004\f\u0011", KeyEvent.getDeadChar(0, 0) * 15, ViewConfiguration.getJumpTapTimeout() + 20813, objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            k(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 6, true, "\u000e\u0005\u000b\u0000￬\u0013\u0012\b\u000b\uffbf\u0011\u0004\u0003\u0000\u0004\u0007\uffbf\u0003\u0004\u0003\r\u0004\u0013\u0017\u0004\uffbf\u0003\u0004\f\u0011", 30 - KeyEvent.getDeadChar(0, 0), (ViewConfiguration.getJumpTapTimeout() >> 16) + 194, objArr2);
            obj = objArr2[0];
        }
        return com.assaabloy.seos.c.j.x.a(((String) obj).intern());
    }

    private static com.assaabloy.seos.c.j.r<byte[]> a(com.assaabloy.seos.c.g gVar, com.assaabloy.seos.c.d.a aVar, AkeKeysetObject akeKeysetObject) {
        int i = h + 49;
        f = i % 128;
        if (i % 2 == 0) {
            if (akeKeysetObject.isX509()) {
                com.assaabloy.seos.c.j.r<WritableSeosObject> dataForTag = aVar.getDataForTag(akeKeysetObject.x509CertificateTag());
                if (dataForTag.b() && dataForTag.c().seosData().length != 0) {
                    com.assaabloy.seos.c.j.r<byte[]> rVarA = com.assaabloy.seos.c.j.r.a(k.d(b.d.a(dataForTag.c().seosData())));
                    h = (f + 95) % 128;
                    return rVarA;
                }
                Object[] objArr = {gVar.n(), k.c(aVar, akeKeysetObject.getKeyNumber())};
                int priority = Thread.currentThread().getPriority();
                int iMyPid = Process.myPid();
                return (com.assaabloy.seos.c.j.r) com.assaabloy.seos.c.c.e.c(-1046370390, objArr, Process.myUid(), Thread.currentThread().getPriority(), 1046370397, priority, iMyPid);
            }
            return com.assaabloy.seos.c.j.r.a(k.d(akeKeysetObject.certificate().publicPoint()));
        }
        akeKeysetObject.isX509();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(byte[] bArr, com.assaabloy.seos.c.j.d.c.C0115c c0115c) {
        int i = (f + 29) % 128;
        h = i;
        if (c0115c.d < bArr.length) {
            f = (i + 13) % 128;
            return true;
        }
        f = (i + 93) % 128;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.assaabloy.seos.c.a c() throws Throwable {
        h = (f + 29) % 128;
        Object[] objArr = new Object[1];
        i((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 22, (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 194, objArr);
        com.assaabloy.seos.c.a aVarA = com.assaabloy.seos.c.j.x.a(((String) objArr[0]).intern());
        int i = f + 107;
        h = i % 128;
        if (i % 2 == 0) {
            int i2 = 7 / 0;
        }
        return aVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] c(a aVar, WritableSeosObject writableSeosObject) {
        Object[] objArr = {aVar, writableSeosObject};
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        int id = (int) Thread.currentThread().getId();
        return (byte[]) a(1012292965, (int) SystemClock.elapsedRealtime(), objArr, new Random().nextInt(), -1012292964, startUptimeMillis, id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.assaabloy.seos.c.a a() throws Throwable {
        Object obj;
        int i = f + 31;
        h = i % 128;
        if (i % 2 == 0) {
            Object[] objArr = new Object[1];
            k((-16777206) % Color.rgb(1, 0, 0), false, "\n\u0013\u0016\u0011\t\bￄ\ufff8\ufff0\ufffa\ufff1\u0005\u0010", 43 / (ViewConfiguration.getTapTimeout() - 18), 30475 / (ViewConfiguration.getScrollBarSize() % 22), objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            k((-16777206) - Color.rgb(0, 0, 0), false, "\n\u0013\u0016\u0011\t\bￄ\ufff8\ufff0\ufffa\ufff1\u0005\u0010", 13 - (ViewConfiguration.getTapTimeout() >> 16), (ViewConfiguration.getScrollBarSize() >> 8) + 189, objArr2);
            obj = objArr2[0];
        }
        return com.assaabloy.seos.c.j.x.a(((String) obj).intern());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(com.assaabloy.seos.c.j.d.c.a aVar, com.assaabloy.seos.c.j.d.c.C0115c c0115c) {
        int i = f;
        h = (i + 113) % 128;
        if (c0115c.d == aVar.e) {
            h = (i + 15) % 128;
            return true;
        }
        h = (i + 33) % 128;
        return false;
    }

    public static com.assaabloy.seos.c.j.r<byte[]> a(com.assaabloy.seos.c.d.a aVar, SeosTag seosTag, a aVar2) {
        Object[] objArr = {aVar, seosTag, aVar2};
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        return (com.assaabloy.seos.c.j.r) a(-489322849, new Random().nextInt(), objArr, Process.myPid(), 489322851, iMaxMemory, startElapsedRealtime);
    }
}
