package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class y extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final int a;
    private static long b;

    @NotNull
    private static final String c;

    @NotNull
    private static final String d;
    private static int e;
    private static char f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;

    public static final class d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static long b;
        private static int c;
        private static int[] d;
        private static char[] e;

        /* JADX WARN: Code duplicated, block: B:10:0x0021  */
        /* JADX WARN: Code duplicated, block: B:8:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0025). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r5, int r6, int r7) {
            /*
                int r5 = 111 - r5
                int r6 = r6 * 4
                int r0 = r6 + 1
                byte[] r1 = com.assaabloy.mobilekeys.api.internal.statistics.y.d.$$a
                int r7 = r7 * 3
                int r7 = 4 - r7
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L15
                r4 = r5
                r5 = r6
                r3 = r2
                goto L25
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r5
                r0[r3] = r4
                if (r3 != r6) goto L21
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                return r5
            L21:
                int r3 = r3 + 1
                r4 = r1[r7]
            L25:
                int r7 = r7 + 1
                int r5 = r5 + r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.y.d.$$c(byte, int, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            a = 0;
            c = 1;
            e = new char[]{11413, 55787, 50754, 52395, 63798, 59281, 60663, 39253, 34755, 35889, 62626, 453, 7799, 5257, 8460, 16290, 13527, 16693, 24544, 21508, 25277, 32719, 29766, 33509, 40711, 38389, 41472, 48964, 46589, 49679, 55430, 54579, 57927, 36252, 30958, 26456, 28089, 22574, 18067, 19946, 14405, 9930, 11572, 11868, 56118, 50335, 52810, 64501, 58688, 60991, 39810, 34069, 36592, 47182, 62626, 453, 7799, 5257, 8460, 16290, 13527, 16693, 24544, 21508, 25277, 32719, 29766, 33509, 40711, 38389, 41523, 48966, 46525, 49704, 55434, 54572, 57949, 63738, 62839, 926, 6177, 5470, 62647, 452, 7761, 5250, 8471, 16302, 13554, 16745, 24561, 21514, 25258, 8057, 59930, 62901, 65354, 51869, 54376, 57094, 43688, 46118, 49097, 35178, 37919, 40842, 26997, 29888, 32366, 18913, 21647, 24173, 10739, 13062, 16043, 2522, 4872, 7862, 59465, 62455, 65154, 51221, 54194, 56640, 43242, 45671, 48414};
            b = -8727526000743153237L;
            d = new int[]{-580567971, -1545596362, -430756574, 335239407, -431585514, 83884794, 1091567350, -88364980, -1982944969, 818983534, -842038121, 219852156, 324972681, 2001939000, -502817187, 1911410475, 916284773, 490176937};
        }

        private d() {
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] a(android.content.Context r28, int r29, int r30) {
            /*
                Method dump skipped, instruction units count: 1772
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.y.d.a(android.content.Context, int, int):java.lang.Object[]");
        }

        private static z.b d(int i) throws Throwable {
            a = (c + 1) % 128;
            if (i > y.b()) {
                int i2 = a + 83;
                c = i2 % 128;
                if (i2 % 2 != 0) {
                    return z.b.k;
                }
                z.b bVar = z.b.b;
                throw null;
            }
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            f((ViewConfiguration.getJumpTapTimeout() >> 16) + 10, (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 55301), 1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(i);
            return z.b.valueOf(sb.toString());
        }

        public static final /* synthetic */ z.b e(int i) throws Throwable {
            int i2 = a + 21;
            c = i2 % 128;
            int i3 = i2 % 2;
            z.b bVarD = d(i);
            if (i3 == 0) {
                int i4 = 27 / 0;
            }
            return bVarD;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0189  */
        /* JADX WARN: Code duplicated, block: B:37:0x018a  */
        private static void f(int i, char c2, int i2, Object[] objArr) throws Throwable {
            Throwable cause;
            int i3;
            com.e.b.o oVar = new com.e.b.o();
            long[] jArr = new long[i];
            int i4 = 0;
            oVar.a = 0;
            while (true) {
                int i5 = oVar.a;
                if (i5 >= i) {
                    break;
                }
                $10 = ($11 + 67) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(e[i2 + i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1217;
                        int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4) + 19;
                        i3 = -171558535;
                        char c3 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                        byte b2 = (byte) ($$b & 3);
                        byte b3 = (byte) (b2 - 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity, iIndexOf, c3, 1794125508, false, $$c(b2, b3, b3), new Class[]{cls});
                    } else {
                        i3 = -171558535;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j = i5;
                    long j2 = b;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c2);
                    objArr3[2] = Long.valueOf(j2);
                    objArr3[r9] = Long.valueOf(j);
                    objArr3[i4] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                    if (objE2 == null) {
                        int iRgb = (-16775117) - Color.rgb(i4, i4, i4);
                        int size = View.MeasureSpec.getSize(i4) + 19;
                        char jumpTapTimeout = (char) (60986 - (ViewConfiguration.getJumpTapTimeout() >> 16));
                        byte b4 = (byte) i4;
                        byte b5 = b4;
                        String str$$c = $$c(b4, b5, b5);
                        Class cls2 = Long.TYPE;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb, size, jumpTapTimeout, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[2];
                    objArr4[1] = oVar;
                    objArr4[i4] = oVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 2385, ((byte) KeyEvent.getModifierMetaStateMask()) + 18, (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    i4 = 0;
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
            while (true) {
                int i10 = oVar.a;
                if (i10 >= i) {
                    break;
                }
                $10 = ($11 + 57) % 128;
                cArr[i10] = (char) jArr[i10];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (ViewConfiguration.getWindowTouchSlop() >> 8), 17 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (4679 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            String str = new String(cArr);
            int i11 = $10 + 109;
            $11 = i11 % 128;
            if (i11 % 2 != 0) {
                objArr[0] = str;
            } else {
                int i12 = 36 / 0;
                objArr[0] = str;
            }
        }

        private static void g(int[] iArr, int i, Object[] objArr) throws Throwable {
            int i2;
            int length;
            int[] iArr2;
            com.e.b.n nVar = new com.e.b.n();
            char[] cArr = new char[4];
            int i3 = 2;
            char[] cArr2 = new char[iArr.length * 2];
            int[] iArr3 = d;
            int i4 = 43;
            Class cls = Integer.TYPE;
            int i5 = 16;
            int i10 = 0;
            if (iArr3 != null) {
                int length2 = iArr3.length;
                int[] iArr4 = new int[length2];
                int i11 = 0;
                i2 = 451735595;
                while (i11 < length2) {
                    try {
                        int i12 = i3;
                        Object[] objArr2 = {Integer.valueOf(iArr3[i11])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE == null) {
                            byte b2 = (byte) i4;
                            byte b3 = (byte) i10;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(2217 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i10) + 20, (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i10, i10)), -1131886286, false, $$c(b2, b3, b3), new Class[]{cls});
                        }
                        iArr4[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i11++;
                        i3 = i12;
                        i5 = i5;
                        i4 = 43;
                        i10 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                iArr3 = iArr4;
            } else {
                i2 = 451735595;
            }
            int i13 = i3;
            int i14 = i5;
            int length3 = iArr3.length;
            int[] iArr5 = new int[length3];
            int[] iArr6 = d;
            long j = 0;
            if (iArr6 != null) {
                int i15 = $11 + 91;
                $10 = i15 % 128;
                if (i15 % 2 != 0) {
                    length = iArr6.length;
                    iArr2 = new int[length];
                } else {
                    length = iArr6.length;
                    iArr2 = new int[length];
                }
                int i16 = 0;
                while (i16 < length) {
                    $11 = ($10 + 33) % 128;
                    Object[] objArr3 = {Integer.valueOf(iArr6[i16])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1)) + 2216, ExpandableListView.getPackedPositionGroup(j) + 20, (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), -1131886286, false, $$c((byte) 43, b4, b4), new Class[]{cls});
                    }
                    iArr2[i16] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i16++;
                    cArr = cArr;
                    j = j;
                    iArr6 = iArr6;
                }
                iArr6 = iArr2;
            }
            char[] cArr3 = cArr;
            long j2 = j;
            char c2 = 0;
            System.arraycopy(iArr6, 0, iArr5, 0, length3);
            nVar.d = 0;
            while (true) {
                int i17 = nVar.d;
                if (i17 >= iArr.length) {
                    objArr[0] = new String(cArr2, 0, i);
                    return;
                }
                int i18 = iArr[i17];
                char c3 = (char) (i18 >> 16);
                cArr3[c2] = c3;
                char c4 = (char) i18;
                char c5 = 1;
                cArr3[1] = c4;
                char c10 = (char) (iArr[i17 + 1] >> 16);
                cArr3[i13] = c10;
                char c11 = (char) iArr[i17 + 1];
                cArr3[3] = c11;
                nVar.e = (c3 << 16) + c4;
                nVar.b = (c10 << 16) + c11;
                com.e.b.n.a(iArr5);
                int i19 = 0;
                while (i19 < i14) {
                    int i20 = nVar.e ^ iArr5[i19];
                    nVar.e = i20;
                    int iD = com.e.b.n.d(i20);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = nVar;
                    objArr4[i13] = nVar;
                    objArr4[c5] = Integer.valueOf(iD);
                    objArr4[0] = nVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)) + 1199, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18, (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), -1545368315, false, $$c((byte) 45, b5, b5), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i19++;
                    c5 = c5;
                    i14 = 16;
                }
                char c12 = c5;
                int i21 = nVar.e;
                int i22 = nVar.b;
                nVar.e = i22;
                nVar.b = i21;
                i14 = 16;
                int i23 = i21 ^ iArr5[16];
                nVar.b = i23;
                int i24 = i22 ^ iArr5[17];
                nVar.e = i24;
                cArr3[0] = (char) (i24 >>> 16);
                cArr3[c12] = (char) i24;
                cArr3[i13] = (char) (i23 >>> 16);
                cArr3[3] = (char) i23;
                com.e.b.n.a(iArr5);
                int i25 = nVar.d;
                cArr2[i25 * 2] = cArr3[0];
                cArr2[(i25 * 2) + 1] = cArr3[c12];
                cArr2[(i25 * 2) + 2] = cArr3[i13];
                cArr2[(i25 * 2) + 3] = cArr3[3];
                int i26 = i13;
                Object[] objArr5 = new Object[i26];
                objArr5[c12] = nVar;
                objArr5[0] = nVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1200 - (SystemClock.elapsedRealtime() > j2 ? 1 : (SystemClock.elapsedRealtime() == j2 ? 0 : -1)), 19 - (SystemClock.elapsedRealtime() > j2 ? 1 : (SystemClock.elapsedRealtime() == j2 ? 0 : -1)), (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), -898472669, false, $$c((byte) 44, b10, b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                i13 = i26;
                c2 = 0;
            }
        }

        static void init$0() {
            $$a = new byte[]{87, 87, 8, -84};
            $$b = 197;
        }

        public /* synthetic */ d(byte b2) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x001f -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x001f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, short r7, byte r8) {
        /*
            int r8 = r8 + 112
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.y.$$a
            int r6 = r6 + 4
            int r7 = r7 * 2
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L13
            r4 = r8
            r3 = r2
            r8 = r6
            goto L28
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L1f
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L1f:
            int r6 = r6 + 1
            int r3 = r3 + 1
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L28:
            int r4 = -r4
            int r6 = r6 + r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.y.$$c(int, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        g = 1;
        i = 0;
        j = 1;
        d();
        new d((byte) 0);
        Object[] objArr = new Object[1];
        k(Color.alpha(0) - 979251353, "짼矫듛谎", "ꄥ䂠\uef6a儆柶簦盤꾅扮髥啶", (char) ExpandableListView.getPackedPositionGroup(0L), "柾ꇏ嫅ꖜ", objArr);
        c = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        k(View.resolveSize(0, 0), "짼矫듛谎", "潔鉜蒆菈뛭⌚", (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 11138), "쀕⟢舜\u242b", objArr2);
        d = ((String) objArr2[0]).intern();
        a = 2;
        int i2 = h + 27;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(int i2, int i3, @NotNull InternalErrorCode internalErrorCode) {
        super(d.e(i3), TuplesKt.to(c, Integer.valueOf(i2)), TuplesKt.to(d, internalErrorCode.name()));
        Intrinsics.checkNotNullParameter(internalErrorCode, ResidentOffersDataFactory.EMPTY_STRING);
    }

    public static final /* synthetic */ int b() {
        int i2 = j + 95;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            return a;
        }
        throw null;
    }

    static void d() {
        b = 3869321349721662587L;
        e = 739601799;
        f = (char) 28039;
    }

    static void init$0() {
        $$a = new byte[]{2, 1, -97, -52};
        $$b = 67;
    }

    private static void k(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3 = $11 + 103;
        $10 = i3 % 128;
        int i4 = 2;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (str3 != null) {
            charArray = str3.toCharArray();
            $10 = ($11 + 85) % 128;
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        com.e.b.h hVar = new com.e.b.h();
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int length2 = charArray3.length;
        char[] cArr3 = new char[length2];
        int i5 = 0;
        System.arraycopy(cArr, 0, cArr2, 0, length);
        System.arraycopy(charArray3, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c2);
        cArr3[2] = (char) (cArr3[2] + ((char) i2));
        int length3 = charArray2.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        $11 = ($10 + 45) % 128;
        while (hVar.d < length3) {
            $10 = ($11 + 5) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 839, ExpandableListView.getPackedPositionType(0L) + 16, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 59307), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    int tapTimeout = 1199 - (ViewConfiguration.getTapTimeout() >> 16);
                    int iIndexOf = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i5, i5);
                    char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                    byte b2 = $$a[1];
                    byte b3 = (byte) (-b2);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout, iIndexOf, packedPositionType, 1884845281, false, $$c(b3, (byte) (b3 + 1), b2), new Class[]{Object.class});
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
                    int keyRepeatTimeout = 2138 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int iMyTid = (Process.myTid() >> 22) + 20;
                    char c3 = (char) (TypedValue.complexToFraction(i5, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i5, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte b4 = (byte) (-$$a[1]);
                    byte b5 = (byte) (b4 + 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatTimeout, iMyTid, c3, -668933860, false, $$c(b4, b5, b5), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i11 = cArr2[iIntValue2] * 32718;
                int i12 = i4;
                Object[] objArr5 = new Object[i12];
                objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                objArr5[0] = Integer.valueOf(i11);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    int iResolveOpacity = 2040 - Drawable.resolveOpacity(0, 0);
                    int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 20;
                    char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                    byte b10 = (byte) (-$$a[1]);
                    byte b11 = (byte) (b10 + 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity, longPressTimeout, maxKeyCode, 1325999519, false, $$c(b10, b11, (byte) (b11 | 9)), new Class[]{cls, cls});
                }
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr2[iIntValue2] = c4;
                int i13 = hVar.d;
                cArr4[i13] = (char) (((((long) (c4 ^ charArray2[i13])) ^ (b ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) e) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) f) ^ (-5063132714524906105L)))));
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
        objArr[0] = new String(cArr4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public y(int i2, int i3) throws Throwable {
        z.b bVarE = d.e(i3);
        Pair pair = TuplesKt.to(c, Integer.valueOf(i2));
        String str = d;
        Object[] objArr = new Object[1];
        k(View.MeasureSpec.getMode(0) + 722628060, "짼矫듛谎", "녉", (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 24878), "\udcb0ቭ⸫\udb61", objArr);
        super(bVarE, pair, TuplesKt.to(str, ((String) objArr[0]).intern()));
    }
}
