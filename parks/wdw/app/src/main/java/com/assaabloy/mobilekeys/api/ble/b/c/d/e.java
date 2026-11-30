package com.assaabloy.mobilekeys.api.ble.b.c.d;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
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
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.ble.BluetoothStateChangeReceiver;
import com.assaabloy.mobilekeys.api.ble.ReaderScanningParams;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import com.e.b.q;
import com.e.b.s;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class e implements BluetoothStateChangeReceiver.BluetoothStateChangedListener, com.assaabloy.mobilekeys.api.ble.b.c.d.b.d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger d;
    private static char k;
    private static int l;
    private static char m;
    private static char n;
    private static char o;
    private static int p;
    private static int r;
    private static int t;
    private Runnable a;
    protected final Context b;
    public final com.assaabloy.mobilekeys.api.ble.b.c.d.d c;
    public final com.assaabloy.mobilekeys.api.internal.e.h e;
    private Runnable f;
    private final g g;
    private final BluetoothStateChangeReceiver h;
    private boolean j = false;
    private boolean i = false;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.b.c.d.e$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static long b;
        private static int c;
        private static int d;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(byte r5, short r6, short r7) {
            /*
                int r6 = r6 + 4
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.c.d.e.AnonymousClass2.$$c
                int r7 = r7 + 107
                int r5 = r5 * 3
                int r1 = 1 - r5
                byte[] r1 = new byte[r1]
                r2 = 0
                int r5 = 0 - r5
                if (r0 != 0) goto L14
                r3 = r5
                r4 = r2
                goto L26
            L14:
                r3 = r2
            L15:
                int r6 = r6 + 1
                byte r4 = (byte) r7
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r5) goto L24
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L24:
                r3 = r0[r6]
            L26:
                int r3 = -r3
                int r7 = r7 + r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.e.AnonymousClass2.$$e(byte, short, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            c = 1;
            b = 1408531394405025952L;
        }

        private static void a(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            if (str != null) {
                int i2 = $10 + 53;
                $11 = i2 % 128;
                if (i2 % 2 == 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            q qVar = new q();
            char[] cArrA = q.a(b ^ (-8505602535158831873L), charArray, i);
            qVar.b = 4;
            while (true) {
                int i3 = qVar.b;
                if (i3 >= cArrA.length) {
                    objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                    return;
                }
                $11 = ($10 + 89) % 128;
                int i4 = i3 - 4;
                qVar.e = i4;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i3] ^ cArrA[i3 % 4]), Long.valueOf(i4), Long.valueOf(b)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                    if (objE == null) {
                        int offsetBefore = 1982 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        int i5 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 18;
                        char c2 = (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                        byte b2 = (byte) 0;
                        byte b3 = (byte) (b2 - 1);
                        String str$$e = $$e(b2, b3, (byte) (-b3));
                        Class cls = Long.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore, i5, c2, 1999382606, false, str$$e, new Class[]{cls, cls, cls});
                    }
                    cArrA[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2079 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 21, (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 56878), 1600006126, false, $$e(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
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
        public static java.lang.Object[] b(android.content.Context r33, int r34, int r35, int r36) {
            /*
                Method dump skipped, instruction units count: 1406
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.e.AnonymousClass2.b(android.content.Context, int, int, int):java.lang.Object[]");
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0027  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void f(byte r5, byte r6, short r7, java.lang.Object[] r8) {
            /*
                int r5 = r5 * 3
                int r0 = 1 - r5
                int r7 = r7 * 3
                int r7 = 3 - r7
                int r6 = r6 + 98
                byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.c.d.e.AnonymousClass2.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                int r5 = 0 - r5
                if (r1 != 0) goto L17
                r4 = r6
                r3 = r2
                r6 = r5
                goto L2b
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r6
                int r7 = r7 + 1
                r0[r3] = r4
                if (r3 != r5) goto L27
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                r8[r2] = r5
                return
            L27:
                r4 = r1[r7]
                int r3 = r3 + 1
            L2b:
                int r6 = r6 + r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.e.AnonymousClass2.f(byte, byte, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{26, 41, 81, SeosApduFactory.INS_RESPONSE};
            $$b = 247;
        }

        static void init$1() {
            $$c = new byte[]{40, 109, 44, -70};
            $$d = 180;
        }
    }

    final class b implements Runnable {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int b;
        private static int c;
        private static char[] d;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r7, byte r8, byte r9) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.c.d.e.b.$$a
                int r9 = r9 + 117
                int r8 = r8 * 3
                int r8 = r8 + 1
                int r7 = r7 * 3
                int r7 = r7 + 4
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L16
                r9 = r7
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2b
            L16:
                r3 = r2
            L17:
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                if (r4 != r8) goto L24
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L24:
                r3 = r0[r7]
                r6 = r9
                r9 = r7
                r7 = r3
                r3 = r0
                r0 = r6
            L2b:
                int r7 = -r7
                int r7 = r7 + r0
                int r9 = r9 + 1
                r0 = r9
                r9 = r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.e.b.$$c(short, byte, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            c = 0;
            b = 1;
            d = new char[]{31680, 31642, 31619, 31673, 31671, 31639, 31634, 31643, 31673, 31682, 31672, 31671, 31651, 31636, 31647, 31645, 31638, 31640, 31652, 31660, 31619, 31642, 31549, 31542, 31543, 31542, 31542, 31543, 31545, 31521, 31578, 31585, 31575, 31576, 31586, 31576, 31546, 31547, 31551, 31547, 31550, 31523, 31550, 31548, 31550, 31520, 31583, 31606, 31577, 31547, 31541, 31542, 31540, 31548, 31520, 31546, 31547, 31546, 31571, 31577, 31547, 31577, 31552, 31523, 31525, 31581, 31589, 31563, 31520, 31709, 31607, 31583, 31581, 31610, 31603, 31573, 31603, 31629, 31572, 31573, 31572, 31578, 31574, 31598, 31568, 31599, 31573, 31603, 31632, 31602, 31598, 31570, 31572, 31599, 31597, 31629, 31601, 31569, 31596, 31573, 31603, 31644, 31602, 31601, 31643, 31629, 31572, 31573, 31576, 31581, 31571, 31572, 31597};
        }

        private b() {
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:40:0x0108 A[Catch: all -> 0x01f5, TryCatch #0 {all -> 0x01f5, blocks: (B:17:0x0056, B:19:0x0069, B:21:0x009f, B:38:0x00f0, B:40:0x0108, B:41:0x0139, B:50:0x01a6, B:52:0x01b8, B:53:0x01e3, B:44:0x014c, B:46:0x0166, B:47:0x0192), top: B:80:0x0056 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0166 A[Catch: all -> 0x01f5, TryCatch #0 {all -> 0x01f5, blocks: (B:17:0x0056, B:19:0x0069, B:21:0x009f, B:38:0x00f0, B:40:0x0108, B:41:0x0139, B:50:0x01a6, B:52:0x01b8, B:53:0x01e3, B:44:0x014c, B:46:0x0166, B:47:0x0192), top: B:80:0x0056 }] */
        private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            int i;
            char c2;
            long j;
            Object objE;
            Object objE2;
            int length;
            char[] cArr;
            String str2 = str;
            int i2 = $10;
            $11 = (i2 + 63) % 128;
            int i3 = 2;
            int i4 = 0;
            Object bytes = str2;
            if (str2 != null) {
                int i5 = i2 + 73;
                $11 = i5 % 128;
                if (i5 % 2 == 0) {
                    int i10 = 94 / 0;
                    bytes = str2.getBytes("ISO-8859-1");
                } else {
                    bytes = str2.getBytes("ISO-8859-1");
                }
            }
            byte[] bArr = (byte[]) bytes;
            s sVar = new s();
            int i11 = iArr[0];
            int i12 = iArr[1];
            int i13 = iArr[2];
            int i14 = iArr[3];
            char[] cArr2 = d;
            Class cls = Integer.TYPE;
            if (cArr2 != null) {
                int i15 = $10 + 121;
                $11 = i15 % 128;
                if (i15 % 2 == 0) {
                    length = cArr2.length;
                    cArr = new char[length];
                } else {
                    length = cArr2.length;
                    cArr = new char[length];
                }
                int i16 = 0;
                while (i16 < length) {
                    try {
                        int i17 = i3;
                        Object[] objArr2 = {Integer.valueOf(cArr2[i16])};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE3 == null) {
                            byte b2 = (byte) i4;
                            byte b3 = b2;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getPressedStateDuration() >> 16) + 1934, (KeyEvent.getMaxKeyCode() >> 16) + 20, (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), -1365535612, false, $$c(b2, b3, (byte) (b3 + 3)), new Class[]{cls});
                        }
                        cArr[i16] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                        i16++;
                        i3 = i17;
                        bArr = bArr;
                        i4 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr2 = cArr;
            }
            byte[] bArr2 = bArr;
            int i18 = i3;
            char[] cArr3 = new char[i12];
            System.arraycopy(cArr2, i11, cArr3, 0, i12);
            if (bArr2 != null) {
                char[] cArr4 = new char[i12];
                sVar.e = 0;
                char c3 = 0;
                while (true) {
                    int i19 = sVar.e;
                    if (i19 >= i12) {
                        break;
                    }
                    int i20 = $10 + 107;
                    $11 = i20 % 128;
                    if (i20 % 2 != 0) {
                        c2 = 1;
                        if (bArr2[i19] == 1) {
                            char c4 = cArr3[i19];
                            j = 0;
                            Object[] objArr3 = new Object[i18];
                            objArr3[c2] = Integer.valueOf(c3);
                            objArr3[0] = Integer.valueOf(c4);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                            if (objE2 == null) {
                                byte b4 = (byte) 0;
                                byte b5 = b4;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1659 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 19 - View.getDefaultSize(0, 0), (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), 1956421081, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls, cls});
                            }
                            cArr4[i19] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        } else {
                            j = 0;
                            Object[] objArr4 = {Integer.valueOf(cArr3[i19]), Integer.valueOf(c3)};
                            objE = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                            if (objE == null) {
                                byte b10 = (byte) 0;
                                byte b11 = b10;
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1621, Color.alpha(0) + 18, (char) Drawable.resolveOpacity(0, 0), -1206098790, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                            }
                            cArr4[i19] = ((Character) ((Method) objE).invoke(null, objArr4)).charValue();
                        }
                    } else if (bArr2[i19] == 0) {
                        c2 = 1;
                        char c5 = cArr3[i19];
                        j = 0;
                        Object[] objArr5 = new Object[i18];
                        objArr5[c2] = Integer.valueOf(c3);
                        objArr5[0] = Integer.valueOf(c5);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE2 == null) {
                            byte b12 = (byte) 0;
                            byte b13 = b12;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1659 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 19 - View.getDefaultSize(0, 0), (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), 1956421081, false, $$c(b12, b13, (byte) (b13 + 1)), new Class[]{cls, cls});
                        }
                        cArr4[i19] = ((Character) ((Method) objE2).invoke(null, objArr5)).charValue();
                    } else {
                        j = 0;
                        Object[] objArr6 = {Integer.valueOf(cArr3[i19]), Integer.valueOf(c3)};
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE == null) {
                            byte b14 = (byte) 0;
                            byte b15 = b14;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1621, Color.alpha(0) + 18, (char) Drawable.resolveOpacity(0, 0), -1206098790, false, $$c(b14, b15, b15), new Class[]{cls, cls});
                        }
                        cArr4[i19] = ((Character) ((Method) objE).invoke(null, objArr6)).charValue();
                    }
                    c3 = cArr4[sVar.e];
                    Object[] objArr7 = {sVar, sVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(422 - (SystemClock.elapsedRealtimeNanos() > j ? 1 : (SystemClock.elapsedRealtimeNanos() == j ? 0 : -1)), 55 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (Process.myTid() >> 22), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr7);
                    $11 = ($10 + 111) % 128;
                    i18 = 2;
                }
                cArr3 = cArr4;
            }
            if (i14 > 0) {
                int i21 = $10 + 15;
                $11 = i21 % 128;
                if (i21 % 2 == 0) {
                    char[] cArr5 = new char[i12];
                    i = 0;
                    System.arraycopy(cArr3, 0, cArr5, 1, i12);
                    int i22 = i12 << i14;
                    System.arraycopy(cArr5, 0, cArr3, i22, i14);
                    System.arraycopy(cArr5, i14, cArr3, 0, i22);
                } else {
                    i = 0;
                    char[] cArr6 = new char[i12];
                    System.arraycopy(cArr3, 0, cArr6, 0, i12);
                    int i23 = i12 - i14;
                    System.arraycopy(cArr6, 0, cArr3, i23, i14);
                    System.arraycopy(cArr6, i14, cArr3, 0, i23);
                }
            } else {
                i = 0;
            }
            if (z) {
                char[] cArr7 = new char[i12];
                sVar.e = i;
                while (true) {
                    int i24 = sVar.e;
                    if (i24 >= i12) {
                        break;
                    }
                    cArr7[i24] = cArr3[(i12 - i24) - 1];
                    sVar.e = i24 + 1;
                }
                cArr3 = cArr7;
            }
            if (i13 > 0) {
                sVar.e = 0;
                while (true) {
                    int i25 = sVar.e;
                    if (i25 >= i12) {
                        break;
                    }
                    cArr3[i25] = (char) (cArr3[i25] - iArr[2]);
                    sVar.e = i25 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        static void init$0() {
            $$a = new byte[]{68, -28, -128, 79};
            $$b = 20;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            Log4KeysLogger log4KeysLoggerR;
            Object obj;
            if (e.this.s()) {
                b = (c + 69) % 128;
                Log4KeysLogger log4KeysLoggerR2 = e.r();
                Object[] objArr = new Object[1];
                f(true, "\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000", new int[]{0, 21, 0, 12}, objArr);
                log4KeysLoggerR2.debug(((String) objArr[0]).intern());
                e eVar = e.this;
                e.e(eVar, eVar.t());
            }
            Object[] objArr2 = {e.this};
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            if (((Boolean) e.a(objArr2, (int) Thread.currentThread().getId(), 1643965777, Process.myUid(), (int) Runtime.getRuntime().totalMemory(), iUptimeMillis, -1643965775)).booleanValue()) {
                e.d(e.this).e();
                return;
            }
            e eVar2 = e.this;
            if (BleSupportHelper.hasBlePermission(eVar2.b, eVar2.c.bluetoothMode())) {
                Log4KeysLogger log4KeysLoggerR3 = e.r();
                Object[] objArr3 = new Object[1];
                f(true, "\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001", new int[]{69, 44, 58, 0}, objArr3);
                log4KeysLoggerR3.trace(((String) objArr3[0]).intern());
                e.this.b(1000L);
                return;
            }
            int i = b + 55;
            c = i % 128;
            if (i % 2 != 0) {
                log4KeysLoggerR = e.r();
                Object[] objArr4 = new Object[1];
                f(false, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001", new int[]{21, 48, 96, 45}, objArr4);
                obj = objArr4[0];
            } else {
                log4KeysLoggerR = e.r();
                Object[] objArr5 = new Object[1];
                f(false, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001", new int[]{21, 48, 96, 45}, objArr5);
                obj = objArr5[0];
            }
            log4KeysLoggerR.warn(((String) obj).intern());
            e.this.b(ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT);
            int i2 = b + 65;
            c = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 73 / 0;
            }
        }

        /* synthetic */ b(e eVar, byte b2) {
            this();
        }
    }

    final class d implements Runnable {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int b;
        private static char[] c;
        private static int d;

        private static String $$c(short s, int i, short s2) {
            int i2 = s2 * 2;
            byte[] bArr = $$a;
            int i3 = 3 - (s * 3);
            int i4 = i + 117;
            byte[] bArr2 = new byte[i2 + 1];
            int i5 = -1;
            if (bArr == null) {
                i4 = (-i3) + i2;
                i3 = i3;
                bArr = bArr;
                i5 = -1;
            }
            while (true) {
                int i10 = i5 + 1;
                int i11 = i3 + 1;
                bArr2[i10] = (byte) i4;
                if (i10 == i2) {
                    return new String(bArr2, 0);
                }
                byte[] bArr3 = bArr;
                i4 = (-bArr[i11]) + i4;
                i3 = i11;
                bArr = bArr3;
                i5 = i10;
            }
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            d = 0;
            b = 1;
            c = new char[]{31684, 31642, 31640, 31636, 31666, 31674, 31617, 31671, 31673, 31619, 31617, 31647, 31672, 31681, 31671, 31672, 31682, 31673, 31643, 31634, 31639, 31658, 31651};
        }

        private d() {
        }

        private static void e(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            long j;
            int i;
            int length;
            char[] cArr;
            String str2 = str;
            $11 = ($10 + 19) % 128;
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            s sVar = new s();
            int i2 = 0;
            int i3 = iArr[0];
            int i4 = iArr[1];
            int i5 = iArr[2];
            int i10 = iArr[3];
            char[] cArr2 = c;
            Class cls = Integer.TYPE;
            if (cArr2 != null) {
                j = 0;
                int i11 = $10 + 41;
                $11 = i11 % 128;
                if (i11 % 2 == 0) {
                    length = cArr2.length;
                    cArr = new char[length];
                } else {
                    length = cArr2.length;
                    cArr = new char[length];
                }
                int i12 = 0;
                while (i12 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i12])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            int i13 = (ExpandableListView.getPackedPositionForGroup(i2) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i2) == 0L ? 0 : -1)) + 1934;
                            int maximumFlingVelocity = 20 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i2, i2));
                            byte b2 = (byte) i2;
                            byte b3 = (byte) (b2 + 3);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(i13, maximumFlingVelocity, cLastIndexOf, -1365535612, false, $$c(b2, b3, (byte) (b3 - 3)), new Class[]{cls});
                        }
                        cArr[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i12++;
                        bArr = bArr;
                        i2 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr2 = cArr;
            } else {
                j = 0;
            }
            byte[] bArr2 = bArr;
            char[] cArr3 = new char[i4];
            System.arraycopy(cArr2, i3, cArr3, 0, i4);
            if (bArr2 != null) {
                $11 = ($10 + 47) % 128;
                char[] cArr4 = new char[i4];
                sVar.e = 0;
                char c2 = 0;
                while (true) {
                    int i14 = sVar.e;
                    if (i14 >= i4) {
                        break;
                    }
                    if (bArr2[i14] == 1) {
                        $10 = ($11 + 109) % 128;
                        Object[] objArr3 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c2)};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = (byte) (b4 + 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((Process.myPid() >> 22) + 1659, View.MeasureSpec.makeMeasureSpec(0, 0) + 19, (char) (ViewConfiguration.getEdgeSlop() >> 16), 1956421081, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{cls, cls});
                        }
                        cArr4[i14] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c2)};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE3 == null) {
                            byte b10 = (byte) 0;
                            byte b11 = b10;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1621 - Color.alpha(0), 18 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), -1206098790, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                        }
                        cArr4[i14] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    }
                    c2 = cArr4[sVar.e];
                    Object[] objArr5 = {sVar, sVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 421, TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 55, (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > j ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j ? 0 : -1))), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    $10 = ($11 + 13) % 128;
                }
                cArr3 = cArr4;
            }
            if (i10 > 0) {
                char[] cArr5 = new char[i4];
                i = 0;
                System.arraycopy(cArr3, 0, cArr5, 0, i4);
                int i15 = i4 - i10;
                System.arraycopy(cArr5, 0, cArr3, i15, i10);
                System.arraycopy(cArr5, i10, cArr3, 0, i15);
            } else {
                i = 0;
            }
            if (z) {
                char[] cArr6 = new char[i4];
                sVar.e = i;
                while (true) {
                    int i16 = sVar.e;
                    if (i16 >= i4) {
                        break;
                    }
                    $11 = ($10 + 79) % 128;
                    cArr6[i16] = cArr3[(i4 - i16) - 1];
                    sVar.e = i16 + 1;
                }
                cArr3 = cArr6;
            }
            if (i5 > 0) {
                sVar.e = 0;
                $10 = ($11 + 119) % 128;
                while (true) {
                    int i17 = sVar.e;
                    if (i17 >= i4) {
                        break;
                    }
                    cArr3[i17] = (char) (cArr3[i17] - iArr[2]);
                    sVar.e = i17 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        static void init$0() {
            $$a = new byte[]{42, 38, 105, -54};
            $$b = 96;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            b = (d + 105) % 128;
            try {
                e.this.o();
            } catch (Exception e) {
                Log4KeysLogger log4KeysLoggerR = e.r();
                Object[] objArr = new Object[1];
                e(false, "\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001", new int[]{0, 23, 0, 21}, objArr);
                log4KeysLoggerR.error(((String) objArr[0]).intern(), (Throwable) e);
            }
            e.e(e.this, false);
            e.d(e.this).c();
            d = (b + 119) % 128;
        }

        /* synthetic */ d(e eVar, byte b2) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, int r6, byte r7) {
        /*
            int r7 = r7 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.c.d.e.$$a
            int r6 = r6 * 3
            int r1 = r6 + 1
            int r5 = r5 * 2
            int r5 = 114 - r5
            byte[] r1 = new byte[r1]
            r2 = -1
            if (r0 != 0) goto L15
            r3 = r2
            r2 = r0
            r0 = r7
            goto L30
        L15:
            r4 = r7
            r7 = r5
            r5 = r4
        L18:
            int r2 = r2 + 1
            byte r3 = (byte) r7
            r1[r2] = r3
            int r5 = r5 + 1
            if (r2 != r6) goto L28
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r1, r6)
            return r5
        L28:
            r3 = r0[r5]
            r4 = r7
            r7 = r5
            r5 = r3
            r3 = r2
            r2 = r0
            r0 = r4
        L30:
            int r5 = r5 + r0
            r0 = r7
            r7 = r5
            r5 = r0
            r0 = r2
            r2 = r3
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.e.$$c(short, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        p = 0;
        t = 1;
        l = 0;
        r = 1;
        w();
        Intrinsics.checkNotNullParameter(e.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {e.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 703, (ViewConfiguration.getScrollBarSize() >> 8) + 42, (char) (4770 - Color.red(0)), -1006623861, false, "b", new Class[]{Class.class});
            }
            d = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            int i = p + 33;
            t = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public e(Context context, com.assaabloy.mobilekeys.api.internal.e.h hVar, g gVar, com.assaabloy.mobilekeys.api.ble.b.c.d.d dVar) {
        byte b2 = 0;
        this.b = context;
        this.e = hVar;
        this.c = dVar;
        this.g = gVar;
        this.a = new b(this, b2);
        this.f = new d(this, b2);
        this.h = new BluetoothStateChangeReceiver(this, context);
    }

    public static /* synthetic */ Object a(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i10) {
        int i11 = ~((~i2) | i10);
        int i12 = ~i5;
        int i13 = i11 | (~(i12 | i10));
        int i14 = ~i10;
        int i15 = ~(i14 | i12);
        int i16 = ~(i14 | i2);
        int i17 = (~(i12 | i2)) | i15 | i16;
        int i18 = (~(i5 | i14)) | i16;
        int i19 = i2 + i10 + i3 + (1039959776 * i) + ((-2046201414) * i4);
        int i20 = i19 * i19;
        int i21 = ((357140864 * i2) - 8388608) + ((-1785926397) * i10) + ((-2146011519) * i13) + (i17 * 2146011519) + (2146011519 * i18) + ((-1788870656) * i3) + ((-201326592) * i) + ((-406847488) * i4) + (529399808 * i20);
        int i22 = ((i2 * 868240256) - 1765242424) + (i10 * 868238279) + (i13 * (-659)) + (i17 * 659) + (i18 * 659) + (i3 * 868239597) + (i * 817356128) + (i4 * 406493490) + (i20 * 645267456);
        int i23 = i21 + (i22 * i22 * 681705472);
        if (i23 == 1) {
            return e(objArr);
        }
        if (i23 == 2) {
            return a(objArr);
        }
        e eVar = (e) objArr[0];
        int i24 = (l + 63) % 128;
        r = i24;
        boolean z = eVar.j;
        l = (i24 + 23) % 128;
        return Boolean.valueOf(z);
    }

    static /* synthetic */ g d(e eVar) {
        int i = (l + 123) % 128;
        r = i;
        g gVar = eVar.g;
        int i2 = i + 41;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            return gVar;
        }
        throw null;
    }

    static /* synthetic */ boolean e(e eVar, boolean z) {
        int i = r + 47;
        int i2 = i % 128;
        l = i2;
        int i3 = i % 2;
        eVar.j = z;
        if (i3 != 0) {
            int i4 = 55 / 0;
        }
        int i5 = i2 + 37;
        r = i5 % 128;
        if (i5 % 2 == 0) {
            int i10 = 97 / 0;
        }
        return z;
    }

    static void init$0() {
        $$a = new byte[]{70, -45, 102, 25};
        $$b = 38;
    }

    static /* synthetic */ Log4KeysLogger r() {
        int i = l;
        Log4KeysLogger log4KeysLogger = d;
        r = (i + 111) % 128;
        return log4KeysLogger;
    }

    static void w() {
        o = (char) 5539;
        k = (char) 60145;
        n = (char) 22191;
        m = (char) 7492;
    }

    private static void z(String str, int i, Object[] objArr) throws Throwable {
        int i2 = $11 + 103;
        $10 = i2 % 128;
        int i3 = 2;
        if (i2 % 2 != 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        k kVar = new k();
        char[] cArr = new char[charArray.length];
        int i4 = 0;
        kVar.c = 0;
        char[] cArr2 = new char[2];
        while (true) {
            int i5 = kVar.c;
            if (i5 >= charArray.length) {
                objArr[0] = new String(cArr, 0, i);
                return;
            }
            int i10 = $10;
            $11 = (i10 + 99) % 128;
            cArr2[i4] = charArray[i5];
            char c = 1;
            cArr2[1] = charArray[i5 + 1];
            $11 = (i10 + 53) % 128;
            int i11 = 58224;
            int i12 = i4;
            while (i12 < 16) {
                char c2 = cArr2[c];
                char c3 = cArr2[i4];
                char c4 = c;
                int i13 = (c3 + i11) ^ ((c3 << 4) + ((char) (((long) n) ^ (-6802317001536085062L))));
                int i14 = c3 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(m);
                    objArr2[i3] = Integer.valueOf(i14);
                    objArr2[c4] = Integer.valueOf(i13);
                    objArr2[i4] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) i4;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 2000, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 18, (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 36921), -1173732311, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr2[c4] = cCharValue;
                    char c5 = cArr2[i4];
                    int i15 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) o) ^ (-6802317001536085062L))));
                    int i16 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(k);
                    objArr3[i3] = Integer.valueOf(i16);
                    objArr3[c4] = Integer.valueOf(i15);
                    objArr3[i4] = Integer.valueOf(c5);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int i17 = i4;
                        byte b4 = (byte) i17;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getPressedStateDuration() >> 16) + 2001, (-16777197) - Color.rgb(i17, i17, i17), (char) (36922 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), -1173732311, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{cls, cls, cls, cls});
                    }
                    cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i11 -= 40503;
                    i12++;
                    c = c4;
                    i3 = i3;
                    i4 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i18 = i3;
            char c10 = c;
            int i19 = kVar.c;
            cArr[i19] = cArr2[0];
            cArr[i19 + 1] = cArr2[c10];
            i3 = i18;
            Object[] objArr4 = new Object[i3];
            objArr4[c10] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - (ViewConfiguration.getFadingEdgeLength() >> 16), View.resolveSize(0, 0) + 16, (char) (52122 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i4 = 0;
        }
    }

    protected final void b(long j) {
        l = (r + 115) % 128;
        this.e.c(this.a, j);
        int i = l + 109;
        r = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public final void c() {
        l = (r + 45) % 128;
        this.e.d(this.a);
        this.e.a(this.f);
        int i = l + 65;
        r = i % 128;
        if (i % 2 == 0) {
            int i2 = 55 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.d
    public abstract void f();

    public final void g() {
        r = (l + 71) % 128;
        q();
        this.h.unRegister();
        o();
        l = (r + 93) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.d
    public abstract void h();

    public final boolean i() {
        int i = l;
        boolean z = this.i;
        int i2 = i + 45;
        r = i2 % 128;
        if (i2 % 2 != 0) {
            return z;
        }
        throw null;
    }

    protected final boolean l() {
        int i = l + 87;
        r = i % 128;
        int i2 = i % 2;
        Context context = this.b;
        if (i2 == 0) {
            BleSupportHelper.isBleEnabled(context);
            throw null;
        }
        boolean zIsBleEnabled = BleSupportHelper.isBleEnabled(context);
        int i3 = r + 97;
        l = i3 % 128;
        if (i3 % 2 == 0) {
            return zIsBleEnabled;
        }
        throw null;
    }

    public final BluetoothAdapter m() throws Throwable {
        l = (r + 19) % 128;
        Context context = this.b;
        Object[] objArr = new Object[1];
        z("\u834fa衖㭪泇혀ා⻋ⷬ辿", (ViewConfiguration.getJumpTapTimeout() >> 16) + 9, objArr);
        BluetoothAdapter adapter = ((BluetoothManager) context.getSystemService(((String) objArr[0]).intern())).getAdapter();
        int i = r + 45;
        l = i % 128;
        if (i % 2 == 0) {
            return adapter;
        }
        throw null;
    }

    public final void n() {
        l = (r + 113) % 128;
        p();
        this.h.unRegister();
        o();
        l = (r + 31) % 128;
    }

    protected abstract boolean o();

    @Override // com.assaabloy.mobilekeys.api.ble.BluetoothStateChangeReceiver.BluetoothStateChangedListener
    public void onBluetoothDisabled() throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i = r + 101;
        l = i % 128;
        if (i % 2 != 0) {
            log4KeysLogger = d;
            Object[] objArr = new Object[1];
            z("\udcba葝衖㭪泇혀ා⻋菑烞穔溘剩ῥ\u834fa쾤炬", 26 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr);
            obj = objArr[0];
        } else {
            log4KeysLogger = d;
            Object[] objArr2 = new Object[1];
            z("\udcba葝衖㭪泇혀ා⻋菑烞穔溘剩ῥ\u834fa쾤炬", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 17, objArr2);
            obj = objArr2[0];
        }
        log4KeysLogger.info(((String) obj).intern());
        this.g.i();
        c();
        r = (l + 87) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.BluetoothStateChangeReceiver.BluetoothStateChangedListener
    public void onBluetoothEnabled() throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i = l + 119;
        r = i % 128;
        if (i % 2 == 0) {
            log4KeysLogger = d;
            Object[] objArr = new Object[1];
            z("\udcba葝衖㭪泇혀ා⻋菑烞\n搈\ueccb孎ゲᬐ씈ᅿ", ((Process.getThreadPriority(0) << 80) >> 113) * 30, objArr);
            obj = objArr[0];
        } else {
            log4KeysLogger = d;
            Object[] objArr2 = new Object[1];
            z("\udcba葝衖㭪泇혀ා⻋菑烞\n搈\ueccb孎ゲᬐ씈ᅿ", ((Process.getThreadPriority(0) + 20) >> 6) + 17, objArr2);
            obj = objArr2[0];
        }
        log4KeysLogger.debug(((String) obj).intern());
        b(1000L);
        int i2 = r + 25;
        l = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 14 / 0;
        }
    }

    protected abstract void p();

    protected abstract void q();

    protected abstract boolean s();

    protected abstract boolean t();

    public final boolean d() {
        Object[] objArr = {this};
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        return ((Boolean) a(objArr, (int) Runtime.getRuntime().maxMemory(), -349115989, (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.elapsedRealtime(), startElapsedRealtime, 349115989)).booleanValue();
    }

    public final void e() {
        r = (l + 5) % 128;
        this.h.register();
        int i = r + 57;
        l = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i = l;
        int i2 = i + 83;
        r = i2 % 128;
        int i3 = i2 % 2;
        boolean z = eVar.j;
        if (i3 == 0) {
            throw null;
        }
        int i4 = i + 63;
        r = i4 % 128;
        if (i4 % 2 != 0) {
            return Boolean.valueOf(z);
        }
        throw null;
    }

    public final void b() {
        int iActiveCount = Thread.activeCount();
        a(new Object[]{this}, Thread.activeCount(), -180939974, (int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().maxMemory(), iActiveCount, 180939975);
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        e eVar = (e) objArr[0];
        l = (r + 103) % 128;
        eVar.b(1000L);
        int i = l + 51;
        r = i % 128;
        if (i % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0060, code lost:
    
        if ((r6 % 2) == 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0062, code lost:
    
        r6 = 29 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0065, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0066, code lost:
    
        r6 = com.assaabloy.mobilekeys.api.ble.b.c.d.e.d;
        r1 = new java.lang.Object[1];
        z("찶籨ￔ䱊ꥤ뽽\uee53ᓘ\uf4f5볼ꥤ뽽ヿ黑\uf891\uf0b6ﲳ\ue9f1혫\ue5e7ゲᬐ\ue699\ua8c6ݞ撎\u200b悰\ue113퐤쯜㳑\ue699\ua8c6ﰥ쯓ጶ앇笚㣼쾤炬", 42 - android.graphics.Color.argb(0, 0, 0, 0), r1);
        r6.warn(((java.lang.String) r1[0]).intern());
        com.assaabloy.mobilekeys.api.ble.b.c.d.e.r = (com.assaabloy.mobilekeys.api.ble.b.c.d.e.l + 75) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0089, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x002f, code lost:
    
        if (r6.i == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004f, code lost:
    
        if (r6.i == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0051, code lost:
    
        b(0);
        r6 = com.assaabloy.mobilekeys.api.ble.b.c.d.e.r + 93;
        com.assaabloy.mobilekeys.api.ble.b.c.d.e.l = r6 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() throws java.lang.Throwable {
        /*
            r6 = this;
            int r0 = com.assaabloy.mobilekeys.api.ble.b.c.d.e.l
            int r0 = r0 + 31
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.ble.b.c.d.e.r = r1
            int r0 = r0 % 2
            java.lang.String r1 = "⤹殺Ꞿ\u0f48끖ᄯ虌橮䱖⧞\ue77b䚥邰෴\u200b悰⬵\u0e67쎃确멇\udb49"
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L32
            com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger r0 = com.assaabloy.mobilekeys.api.ble.b.c.d.e.d
            r4 = 11
            int r5 = android.graphics.ImageFormat.getBitsPerPixel(r3)
            int r4 = r4 << r5
            java.lang.Object[] r5 = new java.lang.Object[r2]
            z(r1, r4, r5)
            r1 = r5[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            r0.debug(r1)
            r6.c()
            boolean r0 = r6.i
            if (r0 != 0) goto L66
            goto L51
        L32:
            com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger r0 = com.assaabloy.mobilekeys.api.ble.b.c.d.e.d
            int r4 = android.graphics.ImageFormat.getBitsPerPixel(r3)
            int r4 = 20 - r4
            java.lang.Object[] r5 = new java.lang.Object[r2]
            z(r1, r4, r5)
            r1 = r5[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            r0.debug(r1)
            r6.c()
            boolean r0 = r6.i
            if (r0 != 0) goto L66
        L51:
            r0 = 0
            r6.b(r0)
            int r6 = com.assaabloy.mobilekeys.api.ble.b.c.d.e.r
            int r6 = r6 + 93
            int r0 = r6 % 128
            com.assaabloy.mobilekeys.api.ble.b.c.d.e.l = r0
            int r6 = r6 % 2
            if (r6 == 0) goto L65
            r6 = 29
            int r6 = r6 / r3
        L65:
            return
        L66:
            com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger r6 = com.assaabloy.mobilekeys.api.ble.b.c.d.e.d
            int r0 = android.graphics.Color.argb(r3, r3, r3, r3)
            int r0 = 42 - r0
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.String r2 = "찶籨ￔ䱊ꥤ뽽\uee53ᓘ\uf4f5볼ꥤ뽽ヿ黑\uf891\uf0b6ﲳ\ue9f1혫\ue5e7ゲᬐ\ue699\ua8c6ݞ撎\u200b悰\ue113퐤쯜㳑\ue699\ua8c6ﰥ쯓ጶ앇笚㣼쾤炬"
            z(r2, r0, r1)
            r0 = r1[r3]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            r6.warn(r0)
            int r6 = com.assaabloy.mobilekeys.api.ble.b.c.d.e.l
            int r6 = r6 + 75
            int r6 = r6 % 128
            com.assaabloy.mobilekeys.api.ble.b.c.d.e.r = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.e.a():void");
    }

    public final void c(boolean z) {
        int i = l;
        this.i = z;
        int i2 = i + 53;
        r = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public final void e(i iVar) {
        int i = l + 107;
        r = i % 128;
        if (i % 2 != 0) {
            this.g.a(iVar);
        } else {
            this.g.a(iVar);
            throw null;
        }
    }

    static /* synthetic */ boolean a(e eVar) {
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        return ((Boolean) a(new Object[]{eVar}, (int) Thread.currentThread().getId(), 1643965777, Process.myUid(), (int) Runtime.getRuntime().totalMemory(), iUptimeMillis, -1643965775)).booleanValue();
    }
}
