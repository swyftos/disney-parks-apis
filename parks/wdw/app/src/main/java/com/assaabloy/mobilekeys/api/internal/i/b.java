package com.assaabloy.mobilekeys.api.internal.i;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.internal.q;
import com.assaabloy.mobilekeys.api.network.NetworkParameters;
import com.assaabloy.mobilekeys.api.network.NetworkReaderController;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.l;
import com.e.b.o;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class b implements NetworkReaderController {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] a;
    private static int b;
    private static long c;
    private static int f;
    private static byte[] g;
    private static short[] h;
    private static int i;
    private static int j;
    private static int k;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.a.e d;

    @NotNull
    private final NetworkParameters e;

    public static final class a extends Lambda implements Function0<Unit> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char[] b;
        private static int c;
        private static char e;
        private static int g;
        private /* synthetic */ Uri a;

        private static String $$e(byte b2, short s, int i) {
            int i2 = b2 * 2;
            int i3 = 3 - (s * 3);
            byte[] bArr = $$c;
            int i4 = i + 69;
            byte[] bArr2 = new byte[1 - i2];
            int i5 = 0 - i2;
            int i10 = -1;
            if (bArr == null) {
                i4 = i3 + i5;
                i3 = i3;
                bArr = bArr;
                i10 = -1;
            }
            while (true) {
                int i11 = i10 + 1;
                bArr2[i11] = (byte) i4;
                if (i11 == i5) {
                    return new String(bArr2, 0);
                }
                int i12 = i3 + 1;
                byte[] bArr3 = bArr;
                i4 = bArr[i12] + i4;
                i3 = i12;
                bArr = bArr3;
                i10 = i11;
            }
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            c = 0;
            g = 1;
            b = new char[]{62967, 62954, 62935, 62961, 62989, 62947, 62970, 62972, 62990, 62948, 62991, 62976, 62882, 62973, 62908, 62945, 62986, 62968, 62966, 62988, 62977, 62944, 62975, 62964, 62984, 62987, 62951, 62909, 62965, 62960, 62924, 62985, 62933, 62928, 62950, 62962};
            e = (char) 49167;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Uri uri) {
            super(0);
            this.a = uri;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] c(int r25, int r26) {
            /*
                Method dump skipped, instruction units count: 1347
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.i.b.a.c(int, int):java.lang.Object[]");
        }

        private void e() {
            c = (g + 19) % 128;
            b.this.openNetworkReaderSynchronous(this.a);
            int i = g + 93;
            c = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }

        private static void f(byte b2, int i, String str, Object[] objArr) throws Throwable {
            char[] charArray;
            int i2;
            char c2 = 2;
            if (str != null) {
                int i3 = $10 + 33;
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
            f fVar = new f();
            char[] cArr2 = b;
            Class cls = Integer.TYPE;
            float f = 0.0f;
            int i4 = -725354824;
            char c3 = '\b';
            int i5 = 0;
            if (cArr2 != null) {
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                int i10 = 0;
                while (i10 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i10])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                        if (objE == null) {
                            byte b3 = (byte) i5;
                            byte b4 = b3;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > f ? 1 : (AudioTrack.getMaxVolume() == f ? 0 : -1)) + 2117, Gravity.getAbsoluteGravity(i5, i5) + 20, (char) (15338 - (ViewConfiguration.getScrollBarSize() >> 8)), 1923600289, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{cls});
                        }
                        cArr3[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i10++;
                        f = f;
                        c2 = c2;
                        i4 = i4;
                        c3 = c3;
                        i5 = 0;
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
            float f2 = f;
            int i11 = i4;
            char c5 = c3;
            Object[] objArr3 = {Integer.valueOf(e)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i11);
            if (objE2 == null) {
                byte b5 = (byte) 0;
                byte b10 = b5;
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - View.resolveSizeAndState(0, 0, 0), 20 - View.resolveSize(0, 0), (char) (15338 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), 1923600289, false, $$e(b5, b10, (byte) (b10 + 1)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
            char[] cArr4 = new char[i];
            if (i % 2 != 0) {
                int i12 = $11 + 53;
                $10 = i12 % 128;
                if (i12 % 2 != 0) {
                    i2 = i + 120;
                    cArr4[i2] = (char) (cArr[i2] << b2);
                } else {
                    i2 = i - 1;
                    cArr4[i2] = (char) (cArr[i2] - b2);
                }
            } else {
                i2 = i;
            }
            char c10 = 1;
            if (i2 > 1) {
                fVar.a = 0;
                while (true) {
                    int i13 = fVar.a;
                    if (i13 >= i2) {
                        break;
                    }
                    char c11 = cArr[i13];
                    fVar.c = c11;
                    char c12 = cArr[i13 + 1];
                    fVar.d = c12;
                    if (c11 == c12) {
                        cArr4[i13] = (char) (c11 - b2);
                        cArr4[i13 + 1] = (char) (c12 - b2);
                        $10 = ($11 + 5) % 128;
                        c10 = c10;
                    } else {
                        Object[] objArr4 = new Object[13];
                        objArr4[12] = fVar;
                        objArr4[11] = Integer.valueOf(cCharValue);
                        objArr4[10] = fVar;
                        objArr4[9] = fVar;
                        objArr4[c5] = Integer.valueOf(cCharValue);
                        objArr4[7] = fVar;
                        objArr4[6] = fVar;
                        objArr4[5] = Integer.valueOf(cCharValue);
                        objArr4[4] = fVar;
                        objArr4[3] = fVar;
                        objArr4[c4] = Integer.valueOf(cCharValue);
                        objArr4[c10] = fVar;
                        objArr4[0] = fVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                        if (objE3 == null) {
                            int scrollDefaultDelay = 2386 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                            int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 17;
                            char pressedStateDuration = (char) (4679 - (ViewConfiguration.getPressedStateDuration() >> 16));
                            Class cls2 = Integer.TYPE;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, jumpTapTimeout, pressedStateDuration, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        int i14 = fVar.j;
                        if (iIntValue == i14) {
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = fVar;
                            objArr5[9] = Integer.valueOf(cCharValue);
                            objArr5[c5] = fVar;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = fVar;
                            objArr5[4] = fVar;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[c4] = Integer.valueOf(cCharValue);
                            objArr5[c10] = fVar;
                            objArr5[0] = fVar;
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                            if (objE4 == null) {
                                int i15 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1198;
                                int i16 = (AudioTrack.getMaxVolume() > f2 ? 1 : (AudioTrack.getMaxVolume() == f2 ? 0 : -1)) + 17;
                                char cGreen = (char) Color.green(0);
                                byte b11 = (byte) 0;
                                byte b12 = b11;
                                String str$$e = $$e(b11, b12, b12);
                                Class cls3 = Integer.TYPE;
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i15, i16, cGreen, -1162113200, false, str$$e, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                            int i17 = (fVar.e * cCharValue) + fVar.j;
                            int i18 = fVar.a;
                            cArr4[i18] = cArr2[iIntValue2];
                            cArr4[i18 + 1] = cArr2[i17];
                        } else {
                            int i19 = fVar.b;
                            int i20 = fVar.e;
                            if (i19 == i20) {
                                int i21 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i21;
                                int i22 = ((i14 + cCharValue) - 1) % cCharValue;
                                fVar.j = i22;
                                int i23 = (i20 * cCharValue) + i22;
                                int i24 = fVar.a;
                                cArr4[i24] = cArr2[(i19 * cCharValue) + i21];
                                cArr4[i24 + 1] = cArr2[i23];
                            } else {
                                int i25 = (i19 * cCharValue) + i14;
                                int i26 = (i20 * cCharValue) + fVar.h;
                                int i27 = fVar.a;
                                cArr4[i27] = cArr2[i25];
                                cArr4[i27 + 1] = cArr2[i26];
                            }
                        }
                    }
                    fVar.a += 2;
                    c10 = c10;
                }
            }
            for (int i28 = 0; i28 < i; i28++) {
                $11 = ($10 + 71) % 128;
                cArr4[i28] = (char) (cArr4[i28] ^ 13722);
            }
            objArr[0] = new String(cArr4);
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
        private static void h(short r6, byte r7, short r8, java.lang.Object[] r9) {
            /*
                int r8 = r8 * 2
                int r0 = r8 + 1
                int r7 = r7 * 4
                int r7 = 99 - r7
                int r6 = r6 + 4
                byte[] r1 = com.assaabloy.mobilekeys.api.internal.i.b.a.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L15
                r4 = r7
                r3 = r2
                r7 = r6
                goto L2c
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r7
                r0[r3] = r4
                int r6 = r6 + 1
                if (r3 != r8) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L25:
                r4 = r1[r6]
                int r3 = r3 + 1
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
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.i.b.a.h(short, byte, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{94, -8, 63, 64};
            $$b = 41;
        }

        static void init$1() {
            $$c = new byte[]{121, SeosApduFactory.INS_SELECT_ADF, -123, -2};
            $$d = 165;
        }

        public final /* synthetic */ Object invoke() {
            g = (c + 103) % 128;
            e();
            Unit unit = Unit.INSTANCE;
            c = (g + 95) % 128;
            return unit;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, short r7, byte r8) {
        /*
            int r6 = r6 * 4
            int r6 = r6 + 4
            int r7 = r7 * 3
            int r0 = 1 - r7
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.i.b.$$a
            int r8 = 111 - r8
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            r3 = -1
            if (r1 != 0) goto L17
            r8 = r6
            r4 = r7
            goto L29
        L17:
            r5 = r8
            r8 = r6
            r6 = r5
        L1a:
            int r3 = r3 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L27:
            r4 = r1[r8]
        L29:
            int r6 = r6 + r4
            int r8 = r8 + 1
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.i.b.$$c(int, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        k = 1;
        a = new char[]{62633, 27001, 52995, 11571, 33751, 57770, 18322, 42075, 6776, 30725, 56895, 15555, 37619, 61605, 21783, 52087, 10502, 36668, 60877, 17324, 41383, 1537, 25633, 55902, 14437, 40696, 64712, 21226, 46855, 5468, 35611, 59695, 20429, 44443, 956, 24642, 50798, 9224, 14133, 43747, 3325, 61094, 16500, 8789, 33830, 26596, 55751, 48033, 7640, 65371, 20823, 13067, 38649, 2244, 60138, 19634, 11821, 32886, 25092, 50661, 42966, 6580, 64407, 23921, 16228, 37164, 29887, 55020, 18575, 30132, 59409, 19988, 44085, 695, 24831, 50920, 9547, 39745, 63776, 24331, 48625, 5082, 29068, 54305, 19041, 43017, 3649, 27856, 49880, 8335, 34674, 58698, 23347, 47387, 8116, 32141, 54155, 13921, 37965, 2618, 1787, 39714, 15710, 57181, 29073, 5048, 46549, 22016, 59427, 35402, 11356, 52884, 24757, 742, 55027, 19239, 60736, 3953, 41361, 50108, 26068, 34369, 14377, 23118, 64626, 7823, 45235, 53987, 30492, 59753, 2898, 44404, 53210, 24963, 33775, 9222, 17963, 63582, 6781, 48276, 57061, 28901, 38144, 14130, 5862, 35623, 11588, 53098, 24984, 934, 42434, 17946, 63528, 39509, 19818, 53447, 30385, 38035, 14951, 62633, 27001, 52995, 11571, 33665, 57847, 18308, 42077, 6766, 30722, 56868, 15582, 37630, 61682, 21850, 52083, 10497, 36668, 60811, 17345, 41402, 1606, 25701, 55815, 14381, 40649, 64670, 21179, 46915, 5481, 35631, 59687, 20416, 44428, 954, 24640, 50806, 62626, 26998, 53009, 11552, 33728, 57837, 18309, 42000, 6776, 30751, 56867, 15582, 37602, 61618, 21837, 52024, 10499, 36645, 60811, 17361, 41398, 1619, 25727, 55823, 14399, 40661, 64655, 21183, 62647, 26999, 53047, 11563, 33755, 57825, 18336, 42060, 6761, 30737, 56884, 3895, 37614, 13458, 54930, 30793, 6773, 48152, 24520, 57835, 33687, 9606, 50956, 26916, 2943, 44794, 12535, 53897, 29877, 5717, 47224, 23100, 64966, 40942};
        c = -3375551016889587432L;
        b = -1426043496;
        f = 1280141387;
        j = 572465891;
        g = new byte[]{-100, -25, -50, -20, -7, -30, -41, -56, SeosApduFactory.INS_SELECT_ADF, -7, -12, -20, -7, -30, -9, 40, -75, SeosApduFactory.INS_FS_OPS, -27, -32, -15, -23, -16, -122, -118, -69, -77, -96, -118, -127, -83, -69, -77, -93, -115, -73, -122, 89, -124, -69, -106, 93, 78, 70, 123, 93, 84, 96, 78, 70, 118, 64, 74, 89, -86, 9, 77, -118, 50, 70, SeosApduFactory.INS_AMR, 121, 70, 79, 92, -75, 2, 115, 114, 77, 94, 118, 93, -117, SeosApduFactory.INS_CORE_ADMINISTRATION, 4, 121, 56, 2, 26, 10, 20, 30, 109, 32, 19, 2, -120, 42, -43, 61, -35, 41, 37, 5, -11, 63, 46, -128, -2, -40, -13, -9, -56, -14, -6, -49, -62, 47, -109, -2, -40, -4, -62, -12, -58, -13, -105, -127, -29, -106, -102, -109, -107, -99, -110, -27, -14, -22, -23, -101, -75, -54, 90, -110, -27, -110, -35, 93, SeosApduFactory.INS_REMOVE, -21, -97, -107, -30, -106, -126, 45, SeosApduFactory.INS_SELECT_ADF, -117, -3, -97};
    }

    public b(@NotNull NetworkParameters networkParameters, @NotNull com.assaabloy.mobilekeys.api.internal.a.e eVar) {
        Intrinsics.checkNotNullParameter(networkParameters, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.e = networkParameters;
        this.d = eVar;
    }

    public static Object[] e(Context context, int i2, int i3) {
        char c2;
        Object obj = null;
        int i4 = 0;
        if (context == null) {
            Object[] objArr = {new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
            int i5 = i3 + (-1913544736) + (((~((-273379571) | i2)) | (-454333875)) * (-964)) + (((~((~i2) | (-273379571))) | 4939840) * (-964));
            int i10 = i5 ^ (i5 << 13);
            int i11 = i10 ^ (i10 >>> 17);
            return objArr;
        }
        try {
            Object[] objArr2 = new Object[1];
            l(37 - ExpandableListView.getPackedPositionChild(0L), (char) View.resolveSize(0, 0), ViewConfiguration.getMaximumDrawingCacheSize() >> 24, objArr2);
            Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
            c2 = 3;
            try {
                Object[] objArr4 = new Object[1];
                l(31 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (Color.rgb(0, 0, 0) + 16827317), 38 - (Process.myPid() >> 22), objArr4);
                try {
                    Object[] objArr5 = {((String) objArr4[0]).intern()};
                    Object[] objArr6 = new Object[1];
                    l((ViewConfiguration.getPressedStateDuration() >> 16) + 38, (char) View.resolveSizeAndState(0, 0, 0), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1, objArr6);
                    objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                    Object[] objArr7 = new Object[1];
                    l(View.MeasureSpec.getMode(0) + 31, (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 33075), ImageFormat.getBitsPerPixel(0) + 70, objArr7);
                    try {
                        Object[] objArr8 = {((String) objArr7[0]).intern()};
                        Object[] objArr9 = new Object[1];
                        l((Process.myTid() >> 22) + 38, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), Process.myPid() >> 22, objArr9);
                        objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                        try {
                            float f2 = 0.0f;
                            Object[] objArr10 = new Object[1];
                            m((byte) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), (-1850886766) - Drawable.resolveOpacity(0, 0), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 414374477, (short) (50 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (-104) - Gravity.getAbsoluteGravity(0, 0), objArr10);
                            Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                            Object[] objArr11 = new Object[1];
                            m((byte) (ViewConfiguration.getScrollBarFadeDuration() >> 16), ImageFormat.getBitsPerPixel(0) - 1850886759, 414374499 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (short) (103 - Color.alpha(0)), (-104) - ExpandableListView.getPackedPositionGroup(0L), objArr11);
                            Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                            try {
                                Object[] objArr12 = new Object[1];
                                m((byte) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (-1850886766) - Color.alpha(0), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 414374476, (short) (49 - (ViewConfiguration.getScrollBarSize() >> 8)), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) - 103, objArr12);
                                Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                Object[] objArr13 = new Object[1];
                                l(15 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (Color.rgb(0, 0, 0) + 16839263), 99 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr13);
                                try {
                                    Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                    Object[] objArr15 = new Object[1];
                                    m((byte) (Process.myPid() >> 22), (-1850886766) - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 414374516, (short) (Color.blue(0) - 100), (-103) - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr15);
                                    Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                    Object[] objArr16 = new Object[1];
                                    m((byte) View.resolveSize(0, 0), Drawable.resolveOpacity(0, 0) - 1850886760, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 414374548, (short) ((-48) - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING)), (-103) - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr16);
                                    Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                    Object[] objArr17 = new Object[1];
                                    l(29 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 8785), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 114, objArr17);
                                    Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                    Object[] objArr18 = new Object[1];
                                    l(10 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (ExpandableListView.getPackedPositionChild(0L) + 57943), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 144, objArr18);
                                    Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                    int length = objArr19.length;
                                    int i12 = 0;
                                    while (i12 < length) {
                                        Object obj2 = objArr19[i12];
                                        float f3 = f2;
                                        Object[] objArr20 = new Object[1];
                                        l(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 5, (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 47600), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i4, i4) + 155, objArr20);
                                        try {
                                            Object[] objArr21 = {((String) objArr20[i4]).intern()};
                                            Object[] objArr22 = new Object[1];
                                            l(37 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 159 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr22);
                                            Class<?> cls5 = Class.forName(((String) objArr22[i4]).intern());
                                            Object[] objArr23 = new Object[1];
                                            m((byte) (AudioTrack.getMinVolume() > f3 ? 1 : (AudioTrack.getMinVolume() == f3 ? 0 : -1)), (ViewConfiguration.getTouchSlop() >> 8) - 1850886760, 414374564 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (short) ((TypedValue.complexToFloat(i4) > f3 ? 1 : (TypedValue.complexToFloat(i4) == f3 ? 0 : -1)) - 4), (-103) - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), objArr23);
                                            Object objInvoke3 = cls5.getMethod(((String) objArr23[i4]).intern(), String.class).invoke(obj, objArr21);
                                            try {
                                                int i13 = i4;
                                                Object[] objArr24 = new Object[1];
                                                l(Gravity.getAbsoluteGravity(i4, i4) + 28, (char) (ViewConfiguration.getEdgeSlop() >> 16), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 195, objArr24);
                                                Class<?> cls6 = Class.forName(((String) objArr24[i13]).intern());
                                                Object[] objArr25 = new Object[1];
                                                l(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 11, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), 224 - ExpandableListView.getPackedPositionGroup(0L), objArr25);
                                                try {
                                                    Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[i13]).intern(), null).invoke(obj2, null))};
                                                    Object[] objArr27 = new Object[1];
                                                    l(37 - ExpandableListView.getPackedPositionType(0L), (char) KeyEvent.normalizeMetaState(i13), 159 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr27);
                                                    Class<?> cls7 = Class.forName(((String) objArr27[i13]).intern());
                                                    Object[] objArr28 = new Object[1];
                                                    m((byte) (Process.myTid() >> 22), (-1850886760) - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getPressedStateDuration() >> 16) + 414374574, (short) (31 - (ViewConfiguration.getPressedStateDuration() >> 16)), TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) - 104, objArr28);
                                                    Object objInvoke4 = cls7.getMethod(((String) objArr28[i13]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                    int i14 = i13;
                                                    while (i14 < 2) {
                                                        Object obj3 = objArr3[i14];
                                                        try {
                                                            Object[] objArr29 = new Object[1];
                                                            m((byte) (ViewConfiguration.getKeyRepeatTimeout() >> 16), (-1850886757) - (ViewConfiguration.getJumpTapTimeout() >> 16), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 414374592, (short) (View.MeasureSpec.getSize(i13) + 68), (-104) - (AudioTrack.getMinVolume() > f3 ? 1 : (AudioTrack.getMinVolume() == f3 ? 0 : -1)), objArr29);
                                                            Class<?> cls8 = Class.forName(((String) objArr29[i13]).intern());
                                                            int i15 = i13;
                                                            Object[] objArr30 = new Object[1];
                                                            l(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i15, i15) + 24, (char) (ExpandableListView.getPackedPositionChild(0L) + 64404), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 235, objArr30);
                                                            if (obj3.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                Object[] objArr31 = {new int[]{i2}, new int[]{i2 ^ 1}, null, new int[1]};
                                                                int iActiveCount = Thread.activeCount();
                                                                int i16 = ~iActiveCount;
                                                                int i17 = i3 + 2071379606 + (((~(i16 | (-82592543))) | 810305987) * (-1042)) + (((-82592543) | iActiveCount) * 521) + (((~(iActiveCount | (-810305988))) | 805308609 | (~(i16 | (-77595165)))) * 521) + 16;
                                                                int i18 = (i17 << 13) ^ i17;
                                                                int i19 = i18 ^ (i18 >>> 17);
                                                                ((int[]) objArr31[3])[0] = i19 ^ (i19 << 5);
                                                                return objArr31;
                                                            }
                                                            i14++;
                                                            i13 = 0;
                                                        } catch (Throwable th2) {
                                                            Throwable cause = th2.getCause();
                                                            if (cause != null) {
                                                                throw cause;
                                                            }
                                                            throw th2;
                                                        }
                                                    }
                                                    i12++;
                                                    f2 = f3;
                                                    obj = null;
                                                    i4 = 0;
                                                } catch (Throwable th3) {
                                                    Throwable cause2 = th3.getCause();
                                                    if (cause2 != null) {
                                                        throw cause2;
                                                    }
                                                    throw th3;
                                                }
                                            } catch (Throwable th4) {
                                                Throwable cause3 = th4.getCause();
                                                if (cause3 != null) {
                                                    throw cause3;
                                                }
                                                throw th4;
                                            }
                                        } catch (Throwable th5) {
                                            Throwable cause4 = th5.getCause();
                                            if (cause4 != null) {
                                                throw cause4;
                                            }
                                            throw th5;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    Throwable cause5 = th6.getCause();
                                    if (cause5 != null) {
                                        throw cause5;
                                    }
                                    throw th6;
                                }
                            } catch (Throwable th7) {
                                Throwable cause6 = th7.getCause();
                                if (cause6 != null) {
                                    throw cause6;
                                }
                                throw th7;
                            }
                        } catch (Throwable th8) {
                            Throwable cause7 = th8.getCause();
                            if (cause7 != null) {
                                throw cause7;
                            }
                            throw th8;
                        }
                    } catch (Throwable th9) {
                        Throwable cause8 = th9.getCause();
                        if (cause8 != null) {
                            throw cause8;
                        }
                        throw th9;
                    }
                } catch (Throwable th10) {
                    Throwable cause9 = th10.getCause();
                    if (cause9 != null) {
                        throw cause9;
                    }
                    throw th10;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            c2 = 3;
        }
        Object[] objArr32 = new Object[4];
        objArr32[0] = new int[]{i2};
        objArr32[1] = new int[]{i2};
        objArr32[c2] = new int[1];
        objArr32[2] = null;
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        int i20 = ~elapsedCpuTime;
        int i21 = i3 + 295076880 + (((~((-882438935) | i20)) | (~(154725489 | i20))) * (-867)) + (((~((-882438935) | elapsedCpuTime)) | 880808710 | (~(154725489 | elapsedCpuTime))) * (-1734)) + (((~(elapsedCpuTime | 1035534199)) | (~(i20 | (-880808711))) | (~((-1630225) | elapsedCpuTime))) * 867);
        int i22 = i21 ^ (i21 << 13);
        int i23 = i22 ^ (i22 >>> 17);
        ((int[]) objArr32[c2])[0] = i23 ^ (i23 << 5);
        return objArr32;
    }

    static void init$0() {
        $$a = new byte[]{34, -4, 47, 77};
        $$b = 56;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x018c  */
    /* JADX WARN: Code duplicated, block: B:37:0x018d  */
    private static void l(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        char c3;
        o oVar = new o();
        long[] jArr = new long[i2];
        int i5 = 0;
        oVar.a = 0;
        $11 = ($10 + 117) % 128;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i2) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(a[i3 + i10])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    i4 = -171558535;
                    c3 = 1;
                    byte b2 = (byte) i5;
                    byte b3 = b2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForGroup(i5) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i5) == 0L ? 0 : -1)) + 1217, 'C' - AndroidCharacter.getMirror('0'), (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 1794125508, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                } else {
                    i4 = -171558535;
                    c3 = 1;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j2 = i10;
                long j3 = c;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c2);
                objArr3[2] = Long.valueOf(j3);
                objArr3[c3] = Long.valueOf(j2);
                objArr3[i5] = l;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int iResolveOpacity = 2099 - Drawable.resolveOpacity(i5, i5);
                    int bitsPerPixel = 18 - ImageFormat.getBitsPerPixel(i5);
                    char c4 = (char) ((SystemClock.currentThreadTimeMillis() > (-1) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1) ? 0 : -1)) + 60985);
                    byte b4 = (byte) i5;
                    byte b5 = b4;
                    String str$$c = $$c(b4, b5, b5);
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity, bitsPerPixel, c4, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i10] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[c3] = oVar;
                objArr4[i5] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 17, (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                $11 = ($10 + 49) % 128;
                i5 = i5;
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
        oVar.a = i5;
        while (true) {
            int i11 = oVar.a;
            if (i11 >= i2) {
                String str = new String(cArr);
                $10 = ($11 + 91) % 128;
                objArr[0] = str;
                return;
            } else {
                $10 = ($11 + 125) % 128;
                cArr[i11] = (char) jArr[i11];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(Color.rgb(0, 0, 0) + 16779602, View.MeasureSpec.getMode(0) + 17, (char) (4679 - (ViewConfiguration.getEdgeSlop() >> 16)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x01c5 A[PHI: r3
  0x01c5: PHI (r3v10 int) = (r3v9 int), (r3v49 int) binds: [B:46:0x01c3, B:43:0x01b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x01c8 A[PHI: r3
  0x01c8: PHI (r3v46 int) = (r3v9 int), (r3v49 int) binds: [B:46:0x01c3, B:43:0x01b3] A[DONT_GENERATE, DONT_INLINE]] */
    private static void m(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        boolean z;
        int i5;
        long j2;
        int i10;
        int i11;
        int i12;
        int length;
        byte[] bArr;
        int length2;
        byte[] bArr2;
        int i13;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i14 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(f)};
            int i15 = 0;
            int i16 = 1036609180;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 0;
                byte b4 = b3;
                objE = com.assaabloy.mobilekeys.api.internal.e.a(View.getDefaultSize(0, 0) + 1142, 18 - ExpandableListView.getPackedPositionChild(0L), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), -1683136635, false, $$c(b3, b4, (byte) (b4 | 11)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $11 = ($10 + 27) % 128;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int i17 = $10;
                $11 = (i17 + 47) % 128;
                byte[] bArr3 = g;
                if (bArr3 != null) {
                    int i18 = i17 + 7;
                    $11 = i18 % 128;
                    if (i18 % 2 == 0) {
                        length2 = bArr3.length;
                        bArr2 = new byte[length2];
                        i13 = 1;
                    } else {
                        length2 = bArr3.length;
                        bArr2 = new byte[length2];
                        i13 = 0;
                    }
                    while (i13 < length2) {
                        Object[] objArr3 = {Integer.valueOf(bArr3[i13])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            int deadChar = KeyEvent.getDeadChar(i15, i15) + 1348;
                            int trimmedLength = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                            char defaultSize = (char) (View.getDefaultSize(i15, i15) + 40574);
                            byte b5 = (byte) i15;
                            byte b10 = b5;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, trimmedLength, defaultSize, 174696306, false, $$c(b5, b10, (byte) (b10 | 10)), new Class[]{cls});
                        }
                        bArr2[i13] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i13++;
                        i14 = i14;
                        i15 = i15;
                    }
                    bArr3 = bArr2;
                } else {
                    i16 = 1036609180;
                }
                i5 = i14;
                int i19 = i15;
                j2 = -4629929882874451924L;
                if (bArr3 != null) {
                    byte[] bArr4 = g;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(b);
                    objArr4[i19] = Integer.valueOf(i3);
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i16);
                    if (objE3 == null) {
                        byte b11 = (byte) i19;
                        byte b12 = b11;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getMode(i19) + 1142, Color.alpha(i19) + 19, (char) (Process.myPid() >> 22), -1683136635, false, $$c(b11, b12, (byte) (b12 | 11)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr4[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) f) ^ (-4629929882874451924L))));
                } else {
                    iIntValue = (short) (((short) (((long) h[i3 + ((int) (((long) b) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) f) ^ (-4629929882874451924L))));
                }
            } else {
                i5 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i20 = $11 + 49;
                $10 = i20 % 128;
                if (i20 % 2 != 0) {
                    i10 = ((i3 - iIntValue) % 3) >>> ((int) (((long) b) - j2));
                    if (z) {
                        i11 = i5;
                    } else {
                        i11 = 0;
                    }
                } else {
                    i10 = ((i3 + iIntValue) - 2) + ((int) (((long) b) ^ j2));
                    if (z) {
                        i11 = i5;
                    } else {
                        i11 = 0;
                    }
                }
                lVar.c = i10 + i11;
                int i21 = j;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i21);
                objArr5[i5] = Integer.valueOf(i2);
                objArr5[0] = lVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE4 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = b13;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((-16775058) - Color.rgb(0, 0, 0), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 21, (char) (View.getDefaultSize(0, 0) + 9700), 936435359, false, $$c(b13, b14, (byte) (b14 | 13)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr5 = g;
                if (bArr5 != null) {
                    int i22 = $10 + 123;
                    $11 = i22 % 128;
                    if (i22 % 2 == 0) {
                        length = bArr5.length;
                        bArr = new byte[length];
                    } else {
                        length = bArr5.length;
                        bArr = new byte[length];
                    }
                    for (int i23 = 0; i23 < length; i23++) {
                        bArr[i23] = (byte) (((long) bArr5[i23]) ^ j2);
                    }
                    bArr5 = bArr;
                }
                if (bArr5 != null) {
                    int i24 = $11 + 29;
                    $10 = i24 % 128;
                    i12 = i24 % 2 != 0 ? 0 : i5;
                } else {
                    i12 = 0;
                }
                int i25 = i5;
                while (true) {
                    lVar.e = i25;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    int i26 = $10 + 45;
                    $11 = i26 % 128;
                    if (i26 % 2 == 0) {
                        throw null;
                    }
                    if (i12 != 0) {
                        byte[] bArr6 = g;
                        int i27 = lVar.c;
                        lVar.c = i27 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i27]) ^ j2)) + s)) ^ b2));
                    } else {
                        short[] sArr = h;
                        int i28 = lVar.c;
                        lVar.c = i28 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i28]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i25 = lVar.e + 1;
                }
            }
            String string = sb.toString();
            int i29 = $11 + 83;
            $10 = i29 % 128;
            if (i29 % 2 != 0) {
                throw null;
            }
            objArr[0] = string;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.network.NetworkReaderController
    @NotNull
    public final NetworkParameters networkConfiguration() {
        int i2 = (k + 119) % 128;
        i = i2;
        NetworkParameters networkParameters = this.e;
        int i3 = i2 + 85;
        k = i3 % 128;
        if (i3 % 2 != 0) {
            return networkParameters;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.network.NetworkReaderController
    public final void openNetworkReader(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, ResidentOffersDataFactory.EMPTY_STRING);
        a aVar = new a(uri);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        AsyncTaskInstrumentation.execute(new com.assaabloy.mobilekeys.common.c.e.a(aVar), new Unit[0]);
        k = (i + 79) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.network.NetworkReaderController
    public final boolean openNetworkReaderSynchronous(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, ResidentOffersDataFactory.EMPTY_STRING);
        MobileKeys mobileKeys = MobileKeysApi.getInstance().getMobileKeys();
        Intrinsics.checkNotNullExpressionValue(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        StringBuilder sb = new StringBuilder();
        sb.append(uri.getHost());
        sb.append(uri.getPath());
        sb.append(':');
        sb.append(uri.getPort());
        boolean zB = q.b(mobileKeys, new e(sb.toString(), this.d), new c(this.e, uri), com.assaabloy.mobilekeys.api.internal.b.c);
        k = (i + 119) % 128;
        return zB;
    }
}
