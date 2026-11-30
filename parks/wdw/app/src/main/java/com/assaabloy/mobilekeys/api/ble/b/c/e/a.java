package com.assaabloy.mobilekeys.api.ble.b.c.e;

import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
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
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.ble.ReaderScanningParams;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e.h;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import com.e.b.q;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger a;
    private static long j;
    private static int k;
    private static int l;
    private static int m;
    private static int n;
    private static char o;
    private static int q;
    private final Runnable b;
    private final Runnable c;
    private final h d;
    private final Context e;
    private final com.assaabloy.mobilekeys.api.ble.b.c.e.e f;
    private final com.assaabloy.mobilekeys.api.ble.b.c.d.d g;
    private boolean h = false;
    private final d i;

    public final class b implements Runnable {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static byte[] a;
        private static int b;
        private static int c;
        private static int e;
        private static int f;
        private static int g;
        private static short[] i;
        private static long j;

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:8:0x001a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0020
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r6, short r7, byte r8) {
            /*
                int r6 = r6 * 4
                int r0 = r6 + 1
                int r8 = r8 + 4
                byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.c.e.a.b.$$c
                int r7 = r7 + 98
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L14
                r7 = r6
                r3 = r1
                r4 = r2
                r1 = r8
                goto L2b
            L14:
                r3 = r2
            L15:
                byte r4 = (byte) r7
                r0[r3] = r4
                if (r3 != r6) goto L20
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L20:
                int r3 = r3 + 1
                int r8 = r8 + 1
                r4 = r1[r8]
                r5 = r1
                r1 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L2b:
                int r8 = -r8
                int r7 = r7 + r8
                r8 = r1
                r1 = r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.e.a.b.$$e(int, short, byte):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            g = 0;
            f = 1;
            c = -1718240321;
            e = 1280141439;
            b = 221791803;
            a = new byte[]{46, 61, -63, 45, 127, -107, -43, 41, -38, 38, -39, 46, 33, -61, 62, 47, 109, -9, -43, 0, -32, 62, -124, 43, -46, 107, -28, -33, 126, -107, -43, 41, -47, SeosApduFactory.INS_PUT_DATA, 61, -45, -47, 41, -36, 127, -40, -107, 41, -45, 42, -38, 44, 38, -48, -41, 33, -39, 124, -9, -43, 0, -32, 62, 14, -128, 42, 37, -48, 42, -42, 47, 44, -35, 46, 41, 9, -45, -35, 61, -46, SeosApduFactory.INS_PUT_DATA, 44, -45, 0, -3, 33, -46, 44, -34, 63, -47, 13, -3, 38, 33, 46, 46, -61, -46, 57, -57, 42, 37, -33, 44, -47, 62, 24, -28, -43, 41, 42, 46, -61, -46, 105, -28, -34, 63, -47, 45, 25, -17, 43, SeosApduFactory.INS_PUT_DATA, -48, 33, -42, 16, -112, -42, 42, 104, -45, -43, 38, 45, -33, 37, 42, -42, 46, 46, -61, -46, 34, 27, -17, 43, SeosApduFactory.INS_PUT_DATA, -48, 33, -42, 16, -112, -42, 42, 104, -32, -40, -47, 46, 109, -45, 60, -44, -43, 41, 42, 46, -61, -46, 105, -28, -43, 41, 42, 46, -61, -46, 105, -28, -34, 63, -47, 45, 25, -17, 43, SeosApduFactory.INS_PUT_DATA, -48, 33, -42, 16, -112, -42, 42, 104, 44, 44, 44, 44, 44, 44};
            j = -3687390971441679415L;
        }

        private b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r16v0 */
        /* JADX WARN: Type inference failed for: r16v1 */
        /* JADX WARN: Type inference failed for: r16v10 */
        /* JADX WARN: Type inference failed for: r16v2 */
        /* JADX WARN: Type inference failed for: r16v4 */
        /* JADX WARN: Type inference failed for: r16v5 */
        /* JADX WARN: Type inference failed for: r16v6 */
        /* JADX WARN: Type inference failed for: r16v7 */
        /* JADX WARN: Type inference failed for: r16v9 */
        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] e(int r37, int r38) {
            /*
                Method dump skipped, instruction units count: 1498
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.e.a.b.e(int, int):java.lang.Object[]");
        }

        private static void h(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
            boolean z;
            int i5;
            long j2;
            int i10;
            int i11;
            int i12;
            l lVar = new l();
            StringBuilder sb = new StringBuilder();
            try {
                int i13 = 1;
                Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(e)};
                int i14 = 0;
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                float f2 = 0.0f;
                Class cls = Integer.TYPE;
                if (objE == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 + 2);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1141, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19, (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), -1683136635, false, $$e(b3, b4, (byte) (b4 - 3)), new Class[]{cls, cls});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                if (iIntValue == -1) {
                    $11 = ($10 + 97) % 128;
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    byte[] bArr = a;
                    if (bArr != null) {
                        $10 = ($11 + 117) % 128;
                        int length = bArr.length;
                        byte[] bArr2 = new byte[length];
                        int i15 = 0;
                        while (i15 < length) {
                            Object[] objArr3 = {Integer.valueOf(bArr[i15])};
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE2 == null) {
                                byte b5 = (byte) i14;
                                byte b10 = (byte) (b5 + 3);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.getDefaultSize(i14, i14) + 1348, (Process.myTid() >> 22) + 19, (char) (40574 - (ViewConfiguration.getPressedStateDuration() >> 16)), 174696306, false, $$e(b5, b10, (byte) (b10 - 4)), new Class[]{cls});
                            }
                            bArr2[i15] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                            i15++;
                            i13 = i13;
                            i14 = i14;
                        }
                        bArr = bArr2;
                    }
                    i5 = i13;
                    int i16 = i14;
                    j2 = -4629929882874451924L;
                    if (bArr != null) {
                        byte[] bArr3 = a;
                        Object[] objArr4 = new Object[2];
                        objArr4[i5] = Integer.valueOf(c);
                        objArr4[i16] = Integer.valueOf(i3);
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                        if (objE3 == null) {
                            byte b11 = (byte) i16;
                            byte b12 = (byte) (b11 + 2);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1142, 19 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i16), (char) ExpandableListView.getPackedPositionType(0L), -1683136635, false, $$e(b11, b12, (byte) (b12 - 3)), new Class[]{cls, cls});
                        }
                        iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                    } else {
                        iIntValue = (short) (((short) (((long) i[i3 + ((int) (((long) c) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                    }
                } else {
                    i5 = 1;
                    f2 = 0.0f;
                    j2 = -4629929882874451924L;
                }
                if (iIntValue > 0) {
                    int i17 = ((i3 + iIntValue) - 2) + ((int) (((long) c) ^ j2));
                    if (z) {
                        i10 = i5;
                    } else {
                        $11 = ($10 + 61) % 128;
                        i10 = 0;
                    }
                    lVar.c = i17 + i10;
                    int i18 = b;
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = sb;
                    objArr5[2] = Integer.valueOf(i18);
                    objArr5[i5] = Integer.valueOf(i2);
                    objArr5[0] = lVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                    if (objE4 == null) {
                        byte b13 = (byte) 0;
                        byte b14 = b13;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2159 - (AudioTrack.getMaxVolume() > f2 ? 1 : (AudioTrack.getMaxVolume() == f2 ? 0 : -1)), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 21, (char) (AndroidCharacter.getMirror('0') + 9652), 936435359, false, $$e(b13, b14, (byte) (b14 - 1)), new Class[]{Object.class, cls, cls, Object.class});
                    }
                    ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                    lVar.a = lVar.b;
                    byte[] bArr4 = a;
                    if (bArr4 != null) {
                        int length2 = bArr4.length;
                        byte[] bArr5 = new byte[length2];
                        int i19 = 0;
                        while (i19 < length2) {
                            int i20 = $10;
                            $11 = (i20 + 9) % 128;
                            bArr5[i19] = (byte) (((long) bArr4[i19]) ^ j2);
                            i19++;
                            $11 = (i20 + 75) % 128;
                        }
                        bArr4 = bArr5;
                    }
                    if (bArr4 != null) {
                        $10 = ($11 + 65) % 128;
                        i12 = i5;
                        i11 = i12;
                    } else {
                        i11 = i5;
                        i12 = 0;
                    }
                    while (true) {
                        lVar.e = i11;
                        if (lVar.e >= iIntValue) {
                            break;
                        }
                        $11 = ($10 + 45) % 128;
                        if (i12 != 0) {
                            byte[] bArr6 = a;
                            int i21 = lVar.c;
                            lVar.c = i21 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i21]) ^ j2)) + s)) ^ b2));
                        } else {
                            short[] sArr = i;
                            int i22 = lVar.c;
                            lVar.c = i22 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i22]) ^ j2)) + s)) ^ b2));
                        }
                        sb.append(lVar.b);
                        lVar.a = lVar.b;
                        i11 = lVar.e + 1;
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

        static void init$0() {
            $$a = new byte[]{102, -78, -63, -96};
            $$b = 177;
        }

        static void init$1() {
            $$c = new byte[]{70, -45, 102, 25};
            $$d = 53;
        }

        private static void k(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray;
            $11 = ($10 + 71) % 128;
            if (str != null) {
                charArray = str.toCharArray();
                $11 = ($10 + 75) % 128;
            } else {
                charArray = str;
            }
            q qVar = new q();
            char[] cArrA = q.a(j ^ (-8505602535158831873L), charArray, i2);
            qVar.b = 4;
            while (true) {
                int i3 = qVar.b;
                if (i3 >= cArrA.length) {
                    String str2 = new String(cArrA, 4, cArrA.length - 4);
                    $10 = ($11 + 49) % 128;
                    objArr[0] = str2;
                    return;
                }
                $10 = ($11 + 85) % 128;
                int i4 = i3 - 4;
                qVar.e = i4;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i3] ^ cArrA[i3 % 4]), Long.valueOf(i4), Long.valueOf(j)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                    if (objE == null) {
                        int i5 = 1983 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                        int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 19;
                        char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        byte b2 = (byte) 0;
                        String str$$e = $$e(b2, (byte) (b2 | 10), (byte) (-1));
                        Class cls = Long.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i5, maximumDrawingCacheSize, pressedStateDuration, 1999382606, false, str$$e, new Class[]{cls, cls, cls});
                    }
                    cArrA[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getFadingEdgeLength() >> 16) + 2079, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 21, (char) (View.combineMeasuredStates(0, 0) + 56878), 1600006126, false, $$e(b3, (byte) (b3 | 9), (byte) (-1)), new Class[]{Object.class, Object.class});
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

        /* JADX WARN: Code duplicated, block: B:10:0x002c  */
        /* JADX WARN: Code duplicated, block: B:8:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002c -> B:11:0x0032). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002c
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void l(short r6, byte r7, short r8, java.lang.Object[] r9) {
            /*
                int r7 = r7 * 4
                int r7 = r7 + 4
                int r8 = r8 * 4
                int r0 = 1 - r8
                byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.c.e.a.b.$$a
                int r6 = r6 * 3
                int r6 = r6 + 99
                byte[] r0 = new byte[r0]
                r2 = 0
                int r8 = 0 - r8
                if (r1 != 0) goto L19
                r3 = r1
                r4 = r2
                r1 = r7
                goto L32
            L19:
                r3 = r7
                r7 = r6
                r6 = r3
                r3 = r2
            L1d:
                byte r4 = (byte) r7
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r8) goto L2c
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L2c:
                r3 = r1[r6]
                r5 = r1
                r1 = r6
                r6 = r3
                r3 = r5
            L32:
                int r6 = -r6
                int r7 = r7 + r6
                int r6 = r1 + 1
                r1 = r3
                r3 = r4
                goto L1d
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.e.a.b.l(short, byte, short, java.lang.Object[]):void");
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            if (a.this.n()) {
                f = (g + 83) % 128;
                try {
                    Log4KeysLogger log4KeysLoggerM = a.m();
                    Object[] objArr = new Object[1];
                    h((byte) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 1098198485, 707210349 - View.MeasureSpec.makeMeasureSpec(0, 0), (short) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), View.MeasureSpec.getMode(0) - 60, objArr);
                    log4KeysLoggerM.debug(((String) objArr[0]).intern());
                    a aVar = a.this;
                    a.b(aVar, aVar.g());
                    int i2 = g + 43;
                    f = i2 % 128;
                    if (i2 % 2 == 0) {
                        int i3 = 98 / 0;
                        return;
                    }
                    return;
                } catch (IllegalStateException unused) {
                    a.b(a.this, false);
                    a aVar2 = a.this;
                    Object[] objArr2 = {aVar2, Long.valueOf(aVar2.k().e())};
                    a.c(Process.myUid(), (int) Runtime.getRuntime().maxMemory(), -437866808, (int) Process.getElapsedCpuTime(), 437866809, (int) SystemClock.uptimeMillis(), objArr2);
                    return;
                }
            }
            Object[] objArr3 = {a.this};
            if (BleSupportHelper.hasBlePermission((Context) a.c((int) Thread.currentThread().getId(), (int) SystemClock.uptimeMillis(), -80359019, (int) SystemClock.uptimeMillis(), 80359021, (int) SystemClock.uptimeMillis(), objArr3), a.d(a.this).bluetoothMode())) {
                Log4KeysLogger log4KeysLoggerM2 = a.m();
                Object[] objArr4 = new Object[1];
                k("佨伻ꑏ\uf30d\u0bba덠ꖷ뚰Ꮔ䝪꺝풭\uf6f8\ue3a9췿ূ妬黶慣\uaafb㱬㧭萞쿀鼤퐊\udb60挃或眬绫葤웡ቺ鶏㥟꧌컗セ媡ಓ榫埖￮\uef6dӇ\ueb02\u10cc뉇ꝓ\u0e71됿ᕥ䈯굉\ue90b鈴", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1, objArr4);
                log4KeysLoggerM2.trace(((String) objArr4[0]).intern());
                a aVar3 = a.this;
                Object[] objArr5 = {aVar3, Long.valueOf(aVar3.k().e())};
                a.c(Process.myUid(), (int) Runtime.getRuntime().maxMemory(), -437866808, (int) Process.getElapsedCpuTime(), 437866809, (int) SystemClock.uptimeMillis(), objArr5);
                return;
            }
            Log4KeysLogger log4KeysLoggerM3 = a.m();
            Object[] objArr6 = new Object[1];
            h((byte) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), (-1098198478) - (ViewConfiguration.getTouchSlop() >> 8), 707210372 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (short) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), KeyEvent.getDeadChar(0, 0) - 33, objArr6);
            log4KeysLoggerM3.warn(((String) objArr6[0]).intern());
            a aVar4 = a.this;
            aVar4.k();
            Object[] objArr7 = {aVar4, Long.valueOf(ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT)};
            a.c(Process.myUid(), (int) Runtime.getRuntime().maxMemory(), -437866808, (int) Process.getElapsedCpuTime(), 437866809, (int) SystemClock.uptimeMillis(), objArr7);
        }

        /* synthetic */ b(a aVar, byte b2) {
            this();
        }
    }

    final class e implements Runnable {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static char b;
        private static int c;
        private static long d;
        private static int g;

        private static String $$c(int i, byte b2, byte b3) {
            int i2 = 121 - i;
            int i3 = b2 * 2;
            int i4 = 4 - (b3 * 3);
            byte[] bArr = $$a;
            byte[] bArr2 = new byte[i3 + 1];
            int i5 = -1;
            if (bArr == null) {
                i4++;
                i2 = i3 + i4;
            }
            while (true) {
                i5++;
                bArr2[i5] = (byte) i2;
                if (i5 == i3) {
                    return new String(bArr2, 0);
                }
                byte b4 = bArr[i4];
                i4++;
                i2 += b4;
            }
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            a = 0;
            g = 1;
            d = -5063132714524906105L;
            c = 739601799;
            b = (char) 28231;
        }

        private e() {
        }

        private static void f(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
            if (str2 != null) {
                $11 = ($10 + 3) % 128;
                charArray = str2.toCharArray();
            } else {
                charArray = str2;
            }
            char[] cArr = charArray;
            int i2 = 2;
            Object obj = null;
            if (str != null) {
                int i3 = $10 + 21;
                $11 = i3 % 128;
                if (i3 % 2 == 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray2 = str.toCharArray();
            } else {
                charArray2 = str;
            }
            char[] cArr2 = charArray2;
            com.e.b.h hVar = new com.e.b.h();
            int length = charArray3.length;
            char[] cArr3 = new char[length];
            int length2 = cArr2.length;
            char[] cArr4 = new char[length2];
            int i4 = 0;
            System.arraycopy(charArray3, 0, cArr3, 0, length);
            System.arraycopy(cArr2, 0, cArr4, 0, length2);
            cArr3[0] = (char) (cArr3[0] ^ c2);
            cArr4[2] = (char) (cArr4[2] + ((char) i));
            int length3 = cArr.length;
            char[] cArr5 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFraction(i4, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i4, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 840, 15 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) (59309 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        byte b2 = (byte) i4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 18 - Color.blue(i4), (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i4), 1884845281, false, $$c((byte) 8, b2, b2), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                    int i5 = cArr3[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i2] = Integer.valueOf(cArr4[iIntValue]);
                    objArr4[1] = Integer.valueOf(i5);
                    objArr4[i4] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b3 = (byte) i4;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - (ViewConfiguration.getLongPressTimeout() >> 16), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) (TypedValue.complexToFloat(i4) > 0 ? 1 : (TypedValue.complexToFloat(i4) == 0 ? 0 : -1)), -668933860, false, $$c((byte) 9, b3, b3), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i10 = cArr3[iIntValue2] * 32718;
                    char c3 = cArr4[iIntValue];
                    Object[] objArr5 = new Object[i2];
                    objArr5[1] = Integer.valueOf(c3);
                    objArr5[0] = Integer.valueOf(i10);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 2041, 20 - View.MeasureSpec.getSize(0), (char) Color.blue(0), 1325999519, false, $$c(b4, b5, b5), new Class[]{cls, cls});
                    }
                    cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c4 = hVar.e;
                    cArr3[iIntValue2] = c4;
                    int i11 = hVar.d;
                    cArr5[i11] = (char) (((((long) (c4 ^ cArr[i11])) ^ (d ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) c) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) b) ^ (-5063132714524906105L)))));
                    hVar.d = i11 + 1;
                    length3 = length3;
                    i2 = 2;
                    obj = null;
                    i4 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            String str4 = new String(cArr5);
            int i12 = $10 + 7;
            $11 = i12 % 128;
            if (i12 % 2 == 0) {
                throw null;
            }
            objArr[0] = str4;
        }

        static void init$0() {
            $$a = new byte[]{88, -42, SeosApduFactory.INS_GET_DATA, 62};
            $$b = 211;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            g = (a + 19) % 128;
            try {
                a.this.j();
                g = (a + 21) % 128;
            } catch (Exception e) {
                Log4KeysLogger log4KeysLoggerM = a.m();
                Object[] objArr = new Object[1];
                f(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), "\u0000\u0000\u0000\u0000", "檶欬\udfc4\udacc阼ᛡ⠘ͮ찅짒\ue3c5\ueddf\ue436̀죳\u244f坫견춠疆\u2d6b佤ٽ\ue4b2\ue161癷祔⩰⸔굧ꃠ\uea23", (char) (ExpandableListView.getPackedPositionGroup(0L) + 13210), "悯悠騟⼳", objArr);
                log4KeysLoggerM.error(((String) objArr[0]).intern(), (Throwable) e);
            }
            a.b(a.this, false);
            g = (a + 79) % 128;
        }

        /* synthetic */ e(a aVar, byte b2) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, int r7, short r8) {
        /*
            int r8 = 121 - r8
            int r7 = r7 * 4
            int r7 = r7 + 1
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.c.e.a.$$a
            int r6 = r6 * 3
            int r6 = 3 - r6
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r5 = r2
            r8 = r7
            goto L27
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            int r6 = r6 + 1
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r6]
        L27:
            int r8 = r8 + r3
            r3 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.e.a.$$c(short, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        n = 0;
        q = 1;
        l = 0;
        m = 1;
        p();
        Intrinsics.checkNotNullParameter(a.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {a.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 704, 43 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (4770 - View.MeasureSpec.getMode(0)), -1006623861, false, "b", new Class[]{Class.class});
            }
            a = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            int i = q + 59;
            n = i % 128;
            if (i % 2 != 0) {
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

    public a(h hVar, Context context, d dVar, com.assaabloy.mobilekeys.api.ble.b.c.d.d dVar2, com.assaabloy.mobilekeys.api.ble.b.c.e.e eVar) {
        byte b2 = 0;
        this.d = hVar;
        this.e = context;
        this.i = dVar;
        this.f = eVar;
        this.g = dVar2;
        this.c = new b(this, b2);
        this.b = new e(this, b2);
    }

    static /* synthetic */ boolean b(a aVar, boolean z) {
        int i = m;
        l = (i + 99) % 128;
        aVar.h = z;
        int i2 = i + 75;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public static /* synthetic */ Object c(int i, int i2, int i3, int i4, int i5, int i10, Object[] objArr) throws Throwable {
        int i11 = ~((~i5) | i3 | i4);
        int i12 = ~((~i3) | i5);
        int i13 = ~i4;
        int i14 = i12 | (~(i13 | i5));
        int i15 = ~(i13 | i3);
        int i16 = i5 + i3 + i2 + ((-1568348280) * i) + (1617068012 * i10);
        int i17 = i16 * i16;
        int i18 = (((-430874860) * i5) - 739508224) + (1544986862 * i3) + (i11 * 987930861) + ((-987930861) * i14) + (987930861 * i15) + (557056000 * i2) + ((-1885339648) * i) + (1743781888 * i10) + (858456064 * i17);
        int i19 = (i5 * (-973781596)) + 539565670 + (i3 * (-973779706)) + (i11 * 945) + (i14 * (-945)) + (i15 * 945) + (i2 * (-973780651)) + (i * 424585256) + (i10 * 537576796) + (i17 * 1078394880);
        int i20 = i18 + (i19 * i19 * 192741376);
        if (i20 == 1) {
            return d(objArr);
        }
        if (i20 == 2) {
            a aVar = (a) objArr[0];
            int i21 = (m + 29) % 128;
            l = i21;
            Context context = aVar.e;
            m = (i21 + 103) % 128;
            return context;
        }
        a aVar2 = (a) objArr[0];
        l = (m + 41) % 128;
        Context context2 = aVar2.e;
        Object[] objArr2 = new Object[1];
        v(2121662945 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), "\u0000\u0000\u0000\u0000", "뻝䳃ʃ㻮㷈ឧ\udaaf엇✏", (char) ExpandableListView.getPackedPositionType(0L), "\ue222瘁顾ᜁ", objArr2);
        BluetoothManager bluetoothManager = (BluetoothManager) context2.getSystemService(((String) objArr2[0]).intern());
        m = (l + 101) % 128;
        return bluetoothManager;
    }

    static /* synthetic */ com.assaabloy.mobilekeys.api.ble.b.c.d.d d(a aVar) {
        int i = l;
        int i2 = i + 53;
        m = i2 % 128;
        int i3 = i2 % 2;
        com.assaabloy.mobilekeys.api.ble.b.c.d.d dVar = aVar.g;
        if (i3 == 0) {
            throw null;
        }
        int i4 = i + 85;
        m = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
        return dVar;
    }

    static void init$0() {
        $$a = new byte[]{59, 78, 0, -43};
        $$b = 178;
    }

    static /* synthetic */ Log4KeysLogger m() {
        int i = m + 83;
        l = i % 128;
        if (i % 2 == 0) {
            return a;
        }
        throw null;
    }

    static void p() {
        j = -5063132714524906105L;
        k = 739601799;
        o = (char) 39707;
    }

    private void q() {
        l = (m + 83) % 128;
        this.d.d(this.c);
        this.d.a(this.b);
        int i = m + 9;
        l = i % 128;
        if (i % 2 != 0) {
            int i2 = 65 / 0;
        }
    }

    private static void v(int i, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        int i2;
        if (str3 != null) {
            charArray = str3.toCharArray();
            $11 = ($10 + 17) % 128;
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        Object obj = null;
        int i3 = 2;
        if (str2 != null) {
            int i4 = $11 + 97;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                str2.toCharArray();
                throw null;
            }
            charArray2 = str2.toCharArray();
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        com.e.b.h hVar = new com.e.b.h();
        int length = cArr.length;
        char[] cArr3 = new char[length];
        int length2 = charArray3.length;
        char[] cArr4 = new char[length2];
        int i5 = 0;
        System.arraycopy(cArr, 0, cArr3, 0, length);
        System.arraycopy(charArray3, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = cArr2.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForChild(i5, i5) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i5, i5) == 0L ? 0 : -1)) + 841, ImageFormat.getBitsPerPixel(i5) + 17, (char) (Gravity.getAbsoluteGravity(i5, i5) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1199;
                    int packedPositionGroup = 18 - ExpandableListView.getPackedPositionGroup(0L);
                    char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    byte b2 = $$a[i3];
                    byte b3 = b2;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, packedPositionGroup, scrollBarFadeDuration, 1884845281, false, $$c(b2, b3, (byte) (b3 | 8)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                int i10 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i10);
                objArr4[i5] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int bitsPerPixel = 2137 - ImageFormat.getBitsPerPixel(i5);
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i5, i5) + 21;
                    char c2 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(i5) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i5) == 0.0d ? 0 : -1));
                    byte b4 = $$a[i3];
                    byte b5 = b4;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, iLastIndexOf, c2, -668933860, false, $$c(b4, b5, (byte) (b5 | 9)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i11 = cArr3[iIntValue2] * 32718;
                Object[] objArr5 = new Object[i3];
                objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                objArr5[i5] = Integer.valueOf(i11);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 2041;
                    int i12 = 21 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1));
                    char c3 = (char) (TypedValue.complexToFloat(i5) > 0.0f ? 1 : (TypedValue.complexToFloat(i5) == 0.0f ? 0 : -1));
                    i2 = 2;
                    byte b10 = $$a[2];
                    byte b11 = b10;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, i12, c3, 1325999519, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                } else {
                    i2 = 2;
                }
                obj = null;
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr3[iIntValue2] = c4;
                int i13 = hVar.d;
                cArr5[i13] = (char) (((((long) (c4 ^ cArr2[i13])) ^ (j ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) k) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) o) ^ (-5063132714524906105L)))));
                hVar.d = i13 + 1;
                length3 = length3;
                i3 = i2;
                i5 = i5;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[i5] = new String(cArr5);
    }

    public final synchronized boolean a() {
        int i = m;
        boolean z = this.h;
        int i2 = i + 11;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            return z;
        }
        int i3 = 1 / 0;
        return z;
    }

    public final void e() throws Throwable {
        int i = m + 115;
        l = i % 128;
        if (i % 2 != 0) {
            d();
            b();
            throw null;
        }
        d();
        b();
        m = (l + 35) % 128;
    }

    public final void f() {
        l = (m + 17) % 128;
        this.f.j();
        int i = l + 61;
        m = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    protected abstract boolean g();

    public final void h() {
        int i = m + 1;
        l = i % 128;
        if (i % 2 == 0) {
            this.f.f();
        } else {
            this.f.f();
            int i2 = 11 / 0;
        }
    }

    public final void i() {
        m = (l + 107) % 128;
        this.f.h();
        m = (l + 105) % 128;
    }

    protected abstract boolean j();

    protected final d k() {
        int i = l;
        int i2 = i + 115;
        m = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        d dVar = this.i;
        int i3 = i + 85;
        m = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 22 / 0;
        }
        return dVar;
    }

    public final Context l() {
        int i = m;
        Context context = this.e;
        l = (i + 39) % 128;
        return context;
    }

    protected abstract boolean n();

    public final void o() {
        int i = l + 89;
        m = i % 128;
        if (i % 2 != 0) {
            this.f.i();
        } else {
            this.f.i();
            throw null;
        }
    }

    static /* synthetic */ Context a(a aVar) {
        Object[] objArr = {aVar};
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        return (Context) c((int) Thread.currentThread().getId(), (int) SystemClock.uptimeMillis(), -80359019, iUptimeMillis, 80359021, (int) SystemClock.uptimeMillis(), objArr);
    }

    public final void b() throws Throwable {
        int i = m + 15;
        l = i % 128;
        if (i % 2 != 0) {
            Log4KeysLogger log4KeysLogger = a;
            Object[] objArr = new Object[1];
            v(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), "\u0000\u0000\u0000\u0000", "\uefbaﻜ闠᠀⮵閼", (char) (51942 - View.MeasureSpec.makeMeasureSpec(0, 1)), "⧬끘\ue66d䋊", objArr);
            log4KeysLogger.debug(((String) objArr[0]).intern());
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            c(Process.myUid(), iMaxMemory, -437866808, elapsedCpuTime, 437866809, (int) SystemClock.uptimeMillis(), new Object[]{this, 1L});
        } else {
            Log4KeysLogger log4KeysLogger2 = a;
            Object[] objArr2 = new Object[1];
            v(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), "\u0000\u0000\u0000\u0000", "\uefbaﻜ闠᠀⮵閼", (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 51942), "⧬끘\ue66d䋊", objArr2);
            log4KeysLogger2.debug(((String) objArr2[0]).intern());
            int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
            int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
            c(Process.myUid(), iMaxMemory2, -437866808, elapsedCpuTime2, 437866809, (int) SystemClock.uptimeMillis(), new Object[]{this, 0L});
        }
        m = (l + 99) % 128;
    }

    public final void d() throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i = m + 7;
        l = i % 128;
        if (i % 2 != 0) {
            log4KeysLogger = a;
            Object[] objArr = new Object[1];
            v((ViewConfiguration.getScrollBarSize() >> 46) - 483291977, "\u0000\u0000\u0000\u0000", "檁㏩亘ꮀ둡퐛ꑑ", (char) (ViewConfiguration.getMinimumFlingVelocity() % 111), "띇ㆌ뫣뎝", objArr);
            obj = objArr[0];
        } else {
            log4KeysLogger = a;
            Object[] objArr2 = new Object[1];
            v((-483291977) - (ViewConfiguration.getScrollBarSize() >> 8), "\u0000\u0000\u0000\u0000", "檁㏩亘ꮀ둡퐛ꑑ", (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), "띇ㆌ뫣뎝", objArr2);
            obj = objArr2[0];
        }
        log4KeysLogger.debug(((String) obj).intern());
        q();
    }

    public final void a(long j2) throws Throwable {
        Object[] objArr = {this, Long.valueOf(j2)};
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        c(Process.myUid(), (int) Runtime.getRuntime().maxMemory(), -437866808, elapsedCpuTime, 437866809, (int) SystemClock.uptimeMillis(), objArr);
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        a aVar = (a) objArr[0];
        long jLongValue = ((Number) objArr[1]).longValue();
        int i = l + 77;
        m = i % 128;
        if (i % 2 != 0) {
            aVar.d.c(aVar.c, jLongValue);
            return null;
        }
        aVar.d.c(aVar.c, jLongValue);
        throw null;
    }

    protected final BluetoothManager c() {
        Object[] objArr = {this};
        int priority = Thread.currentThread().getPriority();
        return (BluetoothManager) c((int) Thread.currentThread().getId(), (int) Process.getStartElapsedRealtime(), -1009653114, priority, 1009653114, (int) Thread.currentThread().getId(), objArr);
    }
}
