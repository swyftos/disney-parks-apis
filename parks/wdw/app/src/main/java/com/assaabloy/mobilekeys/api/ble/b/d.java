package com.assaabloy.mobilekeys.api.ble.b;

import android.content.Context;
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
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.ble.BluetoothMode;
import com.assaabloy.mobilekeys.api.ble.OpeningResult;
import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Semaphore;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class d implements ReaderConnectionListener, com.assaabloy.mobilekeys.api.ble.b.c.d.b.d, s.d {

    @NotNull
    private final Context a;

    @NotNull
    private final MobileKeys b;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.e.c c;
    private com.assaabloy.mobilekeys.api.ble.b.b d;

    @NotNull
    final ScanConfiguration e;

    @NotNull
    private final ReaderConnectionListener g;
    private e h;

    @NotNull
    private C0091d i;

    static final class a extends Lambda implements Function0<Unit> {
        private /* synthetic */ d a;
        private /* synthetic */ int c;
        private /* synthetic */ Function0<Unit> d;
        private /* synthetic */ Semaphore e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Semaphore semaphore, int i, d dVar, Function0<Unit> function0) {
            super(0);
            this.e = semaphore;
            this.c = i;
            this.a = dVar;
            this.d = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(Function0 function0) {
            function0.invoke();
        }

        public final /* synthetic */ Object invoke() throws Throwable {
            this.e.acquire(this.c);
            com.assaabloy.mobilekeys.api.internal.e.c cVar = this.a.c;
            final Function0<Unit> function0 = this.d;
            cVar.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.b0
                @Override // java.lang.Runnable
                public final void run() {
                    d.a.e(function0);
                }
            });
            return Unit.INSTANCE;
        }
    }

    public static final class b extends Lambda implements Function0<Unit> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static long d;
        private static int e;
        private /* synthetic */ Semaphore b;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(short r7, short r8, short r9) {
            /*
                int r9 = r9 * 57
                int r9 = 122 - r9
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.b.$$c
                int r8 = r8 * 4
                int r8 = r8 + 1
                int r7 = r7 * 2
                int r7 = r7 + 4
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L17
                r3 = r9
                r4 = r2
                r9 = r7
                goto L2a
            L17:
                r3 = r2
            L18:
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                if (r4 != r8) goto L25
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L25:
                r3 = r0[r7]
                r6 = r9
                r9 = r7
                r7 = r6
            L2a:
                int r7 = r7 + r3
                int r9 = r9 + 1
                r3 = r9
                r9 = r7
                r7 = r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.$$e(short, short, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            a = 0;
            e = 1;
            d = 1240974870918881487L;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Semaphore semaphore) {
            super(0);
            this.b = semaphore;
        }

        private void a() {
            e = (a + 31) % 128;
            this.b.release();
            int i = e + 69;
            a = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }

        /* JADX WARN: Code duplicated, block: B:55:0x0241  */
        /* JADX WARN: Code duplicated, block: B:56:0x0242  */
        private static void c(String str, int i, Object[] objArr) throws Throwable {
            Throwable cause;
            int i2 = $11 + 121;
            $10 = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.j jVar = new com.e.b.j();
            jVar.c = i;
            int length = charArray.length;
            long[] jArr = new long[length];
            int i3 = 0;
            jVar.d = 0;
            while (true) {
                int i4 = jVar.d;
                if (i4 >= charArray.length) {
                    break;
                }
                int i5 = $10 + 17;
                $11 = i5 % 128;
                int i10 = i5 % 2;
                Class cls = Integer.TYPE;
                if (i10 == 0) {
                    char c = charArray[i4];
                    try {
                        Object[] objArr2 = new Object[3];
                        objArr2[2] = jVar;
                        objArr2[1] = jVar;
                        objArr2[i3] = Integer.valueOf(c);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                        if (objE == null) {
                            byte b = (byte) i3;
                            byte b2 = b;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.alpha(i3) + 1236, 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (ViewConfiguration.getScrollBarSize() >> 8), 699471353, false, $$e(b, b2, b2), new Class[]{cls, Object.class, Object.class});
                        }
                        jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() - (d % (-7096014240360990763L));
                        Object[] objArr3 = new Object[2];
                        objArr3[1] = jVar;
                        objArr3[i3] = jVar;
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                        if (objE2 == null) {
                            byte b3 = (byte) i3;
                            byte b4 = b3;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(975 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 20 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (8784 - (KeyEvent.getMaxKeyCode() >> 16)), 15327058, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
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
                    Object[] objArr4 = {Integer.valueOf(charArray[i4]), jVar, jVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionChild(0L) + 1237, 19 - View.resolveSizeAndState(0, 0, 0), (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 699471353, false, $$e(b5, b10, b10), new Class[]{cls, Object.class, Object.class});
                    }
                    jArr[i4] = ((Long) ((Method) objE3).invoke(null, objArr4)).longValue() ^ (d ^ (-7096014240360990763L));
                    Object[] objArr5 = {jVar, jVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                    if (objE4 == null) {
                        byte b11 = (byte) 0;
                        byte b12 = b11;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getPressedStateDuration() >> 16) + 976, AndroidCharacter.getMirror('0') - 29, (char) (ExpandableListView.getPackedPositionChild(0L) + 8785), 15327058, false, $$e(b11, b12, (byte) (b12 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
                i3 = 0;
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            char[] cArr = new char[length];
            jVar.d = 0;
            $10 = ($11 + 31) % 128;
            while (true) {
                int i11 = jVar.d;
                if (i11 >= charArray.length) {
                    objArr[0] = new String(cArr);
                    return;
                }
                int i12 = $10 + 85;
                $11 = i12 % 128;
                if (i12 % 2 == 0) {
                    cArr[i11] = (char) jArr[i11];
                    Object[] objArr6 = {jVar, jVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                    if (objE5 == null) {
                        byte b13 = (byte) 0;
                        byte b14 = b13;
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 977, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 18, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 8785), 15327058, false, $$e(b13, b14, (byte) (b14 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                    throw null;
                }
                cArr[i11] = (char) jArr[i11];
                Object[] objArr7 = {jVar, jVar};
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE6 == null) {
                    byte b15 = (byte) 0;
                    byte b16 = b15;
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSize(0, 0) + 976, ExpandableListView.getPackedPositionChild(0L) + 20, (char) (8784 - Color.red(0)), 15327058, false, $$e(b15, b16, (byte) (b16 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void f(byte r5, short r6, short r7, java.lang.Object[] r8) {
            /*
                int r5 = r5 + 4
                int r6 = r6 * 2
                int r0 = r6 + 1
                int r7 = 100 - r7
                byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.d.b.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L12
                r3 = r6
                r4 = r2
                goto L26
            L12:
                r3 = r2
            L13:
                byte r4 = (byte) r7
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r6) goto L22
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                r8[r2] = r5
                return
            L22:
                int r5 = r5 + 1
                r3 = r1[r5]
            L26:
                int r3 = -r3
                int r7 = r7 + r3
                r3 = r4
                goto L13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.f(byte, short, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{16, -5, SeosApduFactory.INS_FS_OPS, -44};
            $$b = 157;
        }

        static void init$1() {
            $$c = new byte[]{16, -75, -60, -113};
            $$d = 249;
        }

        public final /* synthetic */ Object invoke() {
            a = (e + 105) % 128;
            a();
            Unit unit = Unit.INSTANCE;
            int i = a + 17;
            e = i % 128;
            if (i % 2 != 0) {
                return unit;
            }
            throw null;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] a(android.content.Context r31, int r32, int r33, int r34) {
            /*
                Method dump skipped, instruction units count: 1374
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.a(android.content.Context, int, int, int):java.lang.Object[]");
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char b;
        private static char c;
        private static char d;
        private static boolean f;
        private static char[] g;
        private static boolean h;
        private static int i;
        private static int j;
        private static int o;
        private /* synthetic */ Semaphore e;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r5, short r6, short r7) {
            /*
                int r5 = r5 * 4
                int r5 = r5 + 4
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.c.$$a
                int r7 = r7 * 3
                int r1 = 1 - r7
                int r6 = r6 * 11
                int r6 = r6 + 103
                byte[] r1 = new byte[r1]
                r2 = 0
                int r7 = 0 - r7
                if (r0 != 0) goto L19
                r4 = r6
                r6 = r7
                r3 = r2
                goto L29
            L19:
                r3 = r2
            L1a:
                byte r4 = (byte) r6
                r1[r3] = r4
                if (r3 != r7) goto L25
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L25:
                r4 = r0[r5]
                int r3 = r3 + 1
            L29:
                int r5 = r5 + 1
                int r6 = r6 + r4
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.c.$$c(int, short, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            i = 0;
            o = 1;
            d = (char) 6393;
            a = (char) 33982;
            b = (char) 45722;
            c = (char) 39816;
            g = new char[]{10735, 10706, 10733, 10711, 10740, 10715, 10718, 10717, 10710, 10746, 10729, 10712, 10709, 10707, 10708, 10705, 10719, 10743, 10689, 10751};
            j = 359802954;
            f = true;
            h = true;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Semaphore semaphore) {
            super(0);
            this.e = semaphore;
        }

        public static void a(long j2, long j3) throws Throwable {
            long j4 = j2 ^ (j3 << 32);
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1284592905);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(184 - AndroidCharacter.getMirror('0'), 46 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (57292 - View.resolveSizeAndState(0, 0, 0)), 353014766, false, "e", null);
            }
            ((Field) objE).get(null);
            Class cls = (Class) com.assaabloy.mobilekeys.api.internal.e.d(View.resolveSizeAndState(0, 0, 0) + 182, View.getDefaultSize(0, 0) + 54, (char) Color.blue(0));
            Object[] objArr = new Object[1];
            k("揁뽫꿪㍐谳\udaf0", 5 - ((Process.getThreadPriority(0) + 20) >> 6), objArr);
            String strIntern = ((String) objArr[0]).intern();
            o = (i + 15) % 128;
            try {
                Object[] objArr2 = new Object[1];
                l(null, 127 - (ViewConfiguration.getScrollBarSize() >> 8), null, "\u008c\u0083\u0087\u0083\u008d\u008b\u008c\u008b\u008a\u0089\u0089\u0088\u0085\u0087\u0086\u0085\u0084\u0081\u0083\u0082\u0081", objArr2);
                Method method = Intrinsics.class.getMethod(((String) objArr2[0]).intern(), Object.class, String.class);
                method.setAccessible(true);
                method.invoke(null, cls, strIntern);
                Object[] objArr3 = new Object[1];
                l(null, 127 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), null, "\u0083\u008d\u008b\u0085\u0087\u0083\u008e", objArr3);
                Method method2 = Class.class.getMethod(((String) objArr3[0]).intern(), null);
                method2.setAccessible(true);
                Object objInvoke = method2.invoke(cls, null);
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1556751084);
                if (objE2 == null) {
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(704 - View.MeasureSpec.getSize(0), 43 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (4771 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), -89252875, false, "d", null);
                }
                Object obj = ((Field) objE2).get(null);
                Object[] objArr4 = {objInvoke};
                Object[] objArr5 = new Object[1];
                l(null, ImageFormat.getBitsPerPixel(0) + 128, null, "\u0093\u0083\u0092\u0091\u008f\u0090\u008b\u0087\u008f\u0086\u0081", objArr5);
                Method method3 = HashMap.class.getMethod(((String) objArr5[0]).intern(), Object.class);
                method3.setAccessible(true);
                if (!((Boolean) method3.invoke(obj, objArr4)).booleanValue()) {
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1556751084);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(704 - View.MeasureSpec.getSize(0), 42 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (ExpandableListView.getPackedPositionChild(0L) + 4771), -89252875, false, "d", null);
                    }
                    Map map = (Map) ((Field) objE3).get(null);
                    Object[] objArr6 = new Object[1];
                    k("뫎Š쩴\ue91d", Gravity.getAbsoluteGravity(0, 0) + 4, objArr6);
                    Object[] objArr7 = {objInvoke, ((String) objArr6[0]).intern()};
                    Object[] objArr8 = new Object[1];
                    k("ꧼ竊⾹펨㫁퓷鵇霂푪ᑷ눍Ìఋ威싩雴轼倹\uf823㈄싦⟬\uda0d堘䙃볜ⷉ꾞", 27 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr8);
                    Method method4 = Intrinsics.class.getMethod(((String) objArr8[0]).intern(), Object.class, String.class);
                    method4.setAccessible(true);
                    method4.invoke(null, objArr7);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1557674605);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(704 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), KeyEvent.getDeadChar(0, 0) + 42, (char) (4770 - (ViewConfiguration.getTouchSlop() >> 8)), -88341644, false, "e", null);
                    }
                    ((Field) objE4).get(null);
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1553980521);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(704 - (ViewConfiguration.getWindowTouchSlop() >> 8), 42 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (4770 - (ViewConfiguration.getWindowTouchSlop() >> 8)), -84155024, false, "a", null);
                    }
                    try {
                        Object[] objArr9 = {cls, ((Field) objE5).get(null)};
                        Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1371415677);
                        if (objE6 == null) {
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(747 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 43 - Color.green(0), (char) (1364 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), -136700572, false, null, new Class[]{Class.class, com.assaabloy.mobilekeys.common.c.a.e.class});
                        }
                        Object[] objArr10 = {objInvoke, ((Constructor) objE6).newInstance(objArr9)};
                        Object[] objArr11 = new Object[1];
                        k("駶擿⼫\ue6ac", 2 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr11);
                        Method method5 = Map.class.getMethod(((String) objArr11[0]).intern(), Object.class, Object.class);
                        method5.setAccessible(true);
                        method5.invoke(map, objArr10);
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1556751084);
                if (objE7 == null) {
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(704 - (ViewConfiguration.getKeyRepeatDelay() >> 16), View.MeasureSpec.getMode(0) + 42, (char) (4770 - View.resolveSizeAndState(0, 0, 0)), -89252875, false, "d", null);
                }
                Object obj2 = ((Field) objE7).get(null);
                Object[] objArr12 = new Object[1];
                k("㏵먬⼫\ue6ac", 2 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr12);
                Method method6 = HashMap.class.getMethod(((String) objArr12[0]).intern(), Object.class);
                method6.setAccessible(true);
                Object objInvoke2 = method6.invoke(obj2, objInvoke);
                Object[] objArr13 = new Object[1];
                l(null, 127 - (ViewConfiguration.getEdgeSlop() >> 16), null, "\u0089\u0089\u0088\u0085\u0087\u0086\u0085\u0084\u0081\u0083\u0082\u0081", objArr13);
                Method method7 = Intrinsics.class.getMethod(((String) objArr13[0]).intern(), Object.class);
                method7.setAccessible(true);
                method7.invoke(null, objInvoke2);
                Log4KeysLogger log4KeysLogger = (Log4KeysLogger) objInvoke2;
                Constructor declaredConstructor = StringBuilder.class.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                Object objNewInstance = declaredConstructor.newInstance(null);
                Object[] objArr14 = new Object[1];
                k("\uf858㾹Ꞑ꼞熠谎덑ﾖ柚쒹娳䷁蔦\udc44", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 13, objArr14);
                Object[] objArr15 = {((String) objArr14[0]).intern()};
                Object[] objArr16 = new Object[1];
                k("鿲\udd39츱╘ꫝ瘡", Color.red(0) + 6, objArr16);
                Method method8 = StringBuilder.class.getMethod(((String) objArr16[0]).intern(), String.class);
                method8.setAccessible(true);
                Object objInvoke3 = method8.invoke(objNewInstance, objArr15);
                Object[] objArr17 = {Long.valueOf(j4)};
                Object[] objArr18 = new Object[1];
                k("鿲\udd39츱╘ꫝ瘡", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 6, objArr18);
                Method method9 = StringBuilder.class.getMethod(((String) objArr18[0]).intern(), Long.TYPE);
                method9.setAccessible(true);
                Object objInvoke4 = method9.invoke(objInvoke3, objArr17);
                Object[] objArr19 = new Object[1];
                l(null, 127 - Drawable.resolveOpacity(0, 0), null, "\u008e\u008f\u0090\u008c\u0087\u0094\u0086\u0087", objArr19);
                Method method10 = StringBuilder.class.getMethod(((String) objArr19[0]).intern(), null);
                method10.setAccessible(true);
                Object[] objArr20 = {method10.invoke(objInvoke4, null)};
                Object[] objArr21 = new Object[1];
                k("㥺뻙㝃㊷숃⩴", (ViewConfiguration.getScrollBarSize() >> 8) + 5, objArr21);
                Method method11 = Log4KeysLogger.class.getMethod(((String) objArr21[0]).intern(), String.class);
                method11.setAccessible(true);
                method11.invoke(log4KeysLogger, objArr20);
                com.assaabloy.mobilekeys.api.internal.b.j.class.getField("b").setBoolean(null, true);
                int i2 = i + 5;
                o = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 == null) {
                    throw th3;
                }
                throw cause2;
            }
        }

        private void e() {
            int i2 = i + 51;
            o = i2 % 128;
            int i3 = i2 % 2;
            this.e.release();
            if (i3 == 0) {
                throw null;
            }
            i = (o + 35) % 128;
        }

        static void init$0() {
            $$a = new byte[]{60, -2, 33, -93};
            $$b = 101;
        }

        private static void k(String str, int i2, Object[] objArr) throws Throwable {
            $11 = ($10 + 9) % 128;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.k kVar = new com.e.b.k();
            char[] cArr = new char[charArray.length];
            int i3 = 0;
            kVar.c = 0;
            int i4 = 2;
            char[] cArr2 = new char[2];
            $10 = ($11 + 99) % 128;
            while (true) {
                int i5 = kVar.c;
                if (i5 >= charArray.length) {
                    objArr[0] = new String(cArr, 0, i2);
                    return;
                }
                $11 = ($10 + 109) % 128;
                cArr2[i3] = charArray[i5];
                char c2 = 1;
                cArr2[1] = charArray[i5 + 1];
                int i10 = 58224;
                int i11 = i3;
                while (i11 < 16) {
                    char c3 = cArr2[c2];
                    char c4 = cArr2[i3];
                    char c5 = c2;
                    int i12 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                    int i13 = c4 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(c);
                        objArr2[i4] = Integer.valueOf(i13);
                        objArr2[c5] = Integer.valueOf(i12);
                        objArr2[i3] = Integer.valueOf(c3);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            int iLastIndexOf = 2000 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 20;
                            char offsetAfter = (char) (36921 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i3));
                            byte b2 = (byte) i3;
                            byte b3 = (byte) (b2 + 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, packedPositionChild, offsetAfter, -1173732311, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr2[c5] = cCharValue;
                        char c10 = cArr2[i3];
                        int i14 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) d) ^ (-6802317001536085062L))));
                        int i15 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(a);
                        objArr3[i4] = Integer.valueOf(i15);
                        objArr3[c5] = Integer.valueOf(i14);
                        objArr3[i3] = Integer.valueOf(c10);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        if (objE2 == null) {
                            byte b4 = (byte) i3;
                            byte b5 = (byte) (b4 + 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2001 - (ViewConfiguration.getKeyRepeatDelay() >> 16), KeyEvent.normalizeMetaState(i3) + 19, (char) (ImageFormat.getBitsPerPixel(i3) + 36922), -1173732311, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{cls, cls, cls, cls});
                        }
                        cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i10 -= 40503;
                        i11++;
                        c2 = c5;
                        i4 = i4;
                        i3 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i16 = i4;
                char c11 = c2;
                int i17 = kVar.c;
                cArr[i17] = cArr2[0];
                cArr[i17 + 1] = cArr2[c11];
                Object[] objArr4 = new Object[i16];
                objArr4[c11] = kVar;
                objArr4[0] = kVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(872 - ImageFormat.getBitsPerPixel(0), Color.blue(0) + 16, (char) (52121 - KeyEvent.getDeadChar(0, 0)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i4 = i16;
                i3 = 0;
            }
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0019  */
        private static void l(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
            char[] charArray;
            String str3 = str2;
            int i3 = $11 + 43;
            $10 = i3 % 128;
            Object bytes = str3;
            if (i3 % 2 != 0) {
                int i4 = 99 / 0;
                if (str3 != null) {
                    bytes = str3;
                    bytes = str3.getBytes("ISO-8859-1");
                }
            } else if (str3 != null) {
                bytes = str3;
                bytes = str3.getBytes("ISO-8859-1");
            }
            bytes = str3;
            byte[] bArr = (byte[]) bytes;
            if (str != null) {
                int i5 = $10 + 125;
                $11 = i5 % 128;
                if (i5 % 2 == 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.i iVar = new com.e.b.i();
            char[] cArr2 = g;
            Class cls = Integer.TYPE;
            long j2 = 0;
            if (cArr2 != null) {
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                int i10 = 0;
                while (i10 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i10])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                        if (objE == null) {
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(282 - ExpandableListView.getPackedPositionGroup(j2), 46 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > j2 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == j2 ? 0 : -1))), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr3[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i10++;
                        j2 = j2;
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
            long j3 = j2;
            Object[] objArr3 = {Integer.valueOf(j)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
            if (objE2 == null) {
                byte b2 = (byte) 0;
                byte b3 = b2;
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getDoubleTapTimeout() >> 16) + 1678, 20 - View.MeasureSpec.getMode(0), (char) ((SystemClock.uptimeMillis() > j3 ? 1 : (SystemClock.uptimeMillis() == j3 ? 0 : -1)) + 8383), 716742762, false, $$c(b2, b3, b3), new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
            if (h) {
                int length2 = bArr.length;
                iVar.d = length2;
                char[] cArr4 = new char[length2];
                iVar.a = 0;
                while (true) {
                    int i11 = iVar.a;
                    int i12 = iVar.d;
                    if (i11 >= i12) {
                        objArr[0] = new String(cArr4);
                        return;
                    }
                    cArr4[i11] = (char) (cArr2[bArr[(i12 - 1) - i11] + i2] - iIntValue);
                    Object[] objArr4 = {iVar, iVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(236 - View.resolveSize(0, 0), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 46, (char) (41136 - ImageFormat.getBitsPerPixel(0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
            } else if (f) {
                int length3 = cArr.length;
                iVar.d = length3;
                char[] cArr5 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i13 = iVar.a;
                    int i14 = iVar.d;
                    if (i13 >= i14) {
                        objArr[0] = new String(cArr5);
                        return;
                    }
                    cArr5[i13] = (char) (cArr2[cArr[(i14 - 1) - i13] - i2] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 236, 46 - Drawable.resolveOpacity(0, 0), (char) (41137 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            } else {
                int length4 = iArr.length;
                iVar.d = length4;
                char[] cArr6 = new char[length4];
                iVar.a = 0;
                while (true) {
                    int i15 = iVar.a;
                    int i16 = iVar.d;
                    if (i15 >= i16) {
                        objArr[0] = new String(cArr6);
                        return;
                    } else {
                        cArr6[i15] = (char) (cArr2[iArr[(i16 - 1) - i15] - i2] - iIntValue);
                        iVar.a = i15 + 1;
                    }
                }
            }
        }

        public final /* synthetic */ Object invoke() {
            o = (i + 109) % 128;
            e();
            Unit unit = Unit.INSTANCE;
            int i2 = o + 57;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                return unit;
            }
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.b.d$d, reason: collision with other inner class name */
    public static final class C0091d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int c;
        private static int d;
        private static int e;

        @Nullable
        private v b;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r6, int r7, byte r8) {
            /*
                int r8 = r8 * 2
                int r8 = 104 - r8
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.C0091d.$$a
                int r6 = r6 * 2
                int r6 = 3 - r6
                int r7 = r7 * 4
                int r1 = r7 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L18
                r8 = r6
                r3 = r0
                r4 = r2
                r0 = r7
                goto L30
            L18:
                r3 = r2
            L19:
                byte r4 = (byte) r8
                r1[r3] = r4
                if (r3 != r7) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                int r6 = r6 + 1
                int r3 = r3 + 1
                r4 = r0[r6]
                r5 = r8
                r8 = r6
                r6 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L30:
                int r6 = r6 + r0
                r0 = r8
                r8 = r6
                r6 = r0
                r0 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.C0091d.$$c(int, int, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            e = 0;
            c = 1;
            d = -2108220270;
        }

        private C0091d(byte b) {
            this.b = null;
        }

        /* JADX WARN: Code duplicated, block: B:49:0x01a6  */
        /* JADX WARN: Code duplicated, block: B:50:0x01a7  */
        private static void f(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
            char[] charArray;
            Throwable cause;
            int i4 = 0;
            if (str != null) {
                int i5 = $10 + 59;
                $11 = i5 % 128;
                if (i5 % 2 == 0) {
                    charArray = str.toCharArray();
                    int i10 = 91 / 0;
                } else {
                    charArray = str.toCharArray();
                }
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.m mVar = new com.e.b.m();
            char[] cArr2 = new char[i2];
            mVar.d = 0;
            while (true) {
                int i11 = mVar.d;
                if (i11 >= i2) {
                    break;
                }
                char c2 = cArr[i11];
                mVar.e = c2;
                char c3 = (char) (i3 + c2);
                cArr2[i11] = c3;
                try {
                    Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(d)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int offsetAfter = 1274 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        int scrollBarSize = 19 - (ViewConfiguration.getScrollBarSize() >> 8);
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'));
                        byte b = (byte) 0;
                        byte b2 = b;
                        String str$$c = $$c(b, b2, (byte) (b2 + 1));
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, scrollBarSize, cLastIndexOf, 852698796, false, str$$c, new Class[]{cls, cls});
                    }
                    cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {mVar, mVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - View.combineMeasuredStates(0, 0), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 4785), -1425669691, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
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
                mVar.c = i;
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i12 = mVar.c;
                System.arraycopy(cArr3, 0, cArr2, i2 - i12, i12);
                int i13 = mVar.c;
                System.arraycopy(cArr3, i13, cArr2, 0, i2 - i13);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                mVar.d = 0;
                while (true) {
                    int i14 = mVar.d;
                    if (i14 >= i2) {
                        break;
                    }
                    int i15 = $10 + 125;
                    $11 = i15 % 128;
                    if (i15 % 2 == 0) {
                        cArr4[i14] = cArr2[i2 + i14];
                        Object[] objArr4 = new Object[2];
                        objArr4[1] = mVar;
                        objArr4[i4] = mVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                        if (objE3 == null) {
                            byte b5 = (byte) i4;
                            byte b10 = b5;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 19 - View.resolveSizeAndState(i4, i4, i4), (char) (4786 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4, i4)), -1425669691, false, $$c(b5, b10, b10), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE3).invoke(null, objArr4);
                    } else {
                        int i16 = i4;
                        cArr4[i14] = cArr2[(i2 - i14) - 1];
                        Object[] objArr5 = new Object[2];
                        objArr5[1] = mVar;
                        objArr5[i16] = mVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                        if (objE4 == null) {
                            byte b11 = (byte) i16;
                            byte b12 = b11;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i16, i16) + 1162, ExpandableListView.getPackedPositionChild(0L) + 20, (char) (4786 - Color.blue(i16)), -1425669691, false, $$c(b11, b12, b12), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE4).invoke(null, objArr5);
                    }
                    i4 = 0;
                }
                cArr2 = cArr4;
            }
            objArr[0] = new String(cArr2);
        }

        static void init$0() {
            $$a = new byte[]{97, 67, 11, -59};
            $$b = 183;
        }

        @Nullable
        public final v a() {
            int i = c + 93;
            e = i % 128;
            if (i % 2 == 0) {
                return this.b;
            }
            throw null;
        }

        public final void b(@Nullable v vVar) {
            int i = e + 29;
            c = i % 128;
            int i2 = i % 2;
            this.b = vVar;
            if (i2 == 0) {
                int i3 = 33 / 0;
            }
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                c = (e + 65) % 128;
                return true;
            }
            if (obj instanceof C0091d) {
                if (Intrinsics.areEqual(this.b, ((C0091d) obj).b)) {
                    return true;
                }
                c = (e + 61) % 128;
                return false;
            }
            int i = e + 65;
            c = i % 128;
            if (i % 2 != 0) {
                return false;
            }
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
        
            r3 = r3.b.hashCode();
            r0 = com.assaabloy.mobilekeys.api.ble.b.d.C0091d.c + 77;
            com.assaabloy.mobilekeys.api.ble.b.d.C0091d.e = r0 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
        
            if ((r0 % 2) != 0) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
        
            return r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
        
            if (r3.b == null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        
            if (r3.b == null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
        
            return 0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int hashCode() {
            /*
                r3 = this;
                int r0 = com.assaabloy.mobilekeys.api.ble.b.d.C0091d.e
                int r0 = r0 + 111
                int r1 = r0 % 128
                com.assaabloy.mobilekeys.api.ble.b.d.C0091d.c = r1
                int r0 = r0 % 2
                r1 = 0
                if (r0 != 0) goto L15
                com.assaabloy.mobilekeys.api.ble.b.v r0 = r3.b
                r2 = 60
                int r2 = r2 / r1
                if (r0 != 0) goto L1a
                goto L19
            L15:
                com.assaabloy.mobilekeys.api.ble.b.v r0 = r3.b
                if (r0 != 0) goto L1a
            L19:
                return r1
            L1a:
                com.assaabloy.mobilekeys.api.ble.b.v r3 = r3.b
                int r3 = r3.hashCode()
                int r0 = com.assaabloy.mobilekeys.api.ble.b.d.C0091d.c
                int r0 = r0 + 77
                int r1 = r0 % 128
                com.assaabloy.mobilekeys.api.ble.b.d.C0091d.e = r1
                int r0 = r0 % 2
                if (r0 != 0) goto L2d
                return r3
            L2d:
                r3 = 0
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.C0091d.hashCode():int");
        }

        @NotNull
        public final String toString() throws Throwable {
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            f(23 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), true, "\n\u000f\u0004\t\n\bￃ\u0001\u0000￭\r\n\u000f\u0004\t\n￨\u000f\u0007\u0010\u000e\u0000￭\uffd8\r", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 25, ((Process.getThreadPriority(0) + 20) >> 6) + 159, objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(this.b);
            sb.append(')');
            String string = sb.toString();
            int i = e + 5;
            c = i % 128;
            if (i % 2 != 0) {
                return string;
            }
            throw null;
        }

        public /* synthetic */ C0091d(char c2) {
            this((byte) 0);
        }

        public C0091d() {
            this((char) 0);
        }
    }

    public d(@NotNull Context context, @NotNull ScanConfiguration scanConfiguration, @NotNull com.assaabloy.mobilekeys.api.internal.e.c cVar, @NotNull MobileKeys mobileKeys) {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(scanConfiguration, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = context;
        this.e = scanConfiguration;
        this.c = cVar;
        this.b = mobileKeys;
        ReaderConnectionController readerConnectionController = MobileKeysApi.getInstance().getReaderConnectionController();
        Intrinsics.checkNotNull(readerConnectionController, ResidentOffersDataFactory.EMPTY_STRING);
        this.g = (ReaderConnectionListener) readerConnectionController;
        this.i = new C0091d((char) 0);
    }

    @NotNull
    private e b(@NotNull com.assaabloy.mobilekeys.api.internal.e.c cVar, @NotNull MobileKeys mobileKeys) {
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        return new e(cVar, this, new com.assaabloy.mobilekeys.api.ble.b.c.d.a(), new com.assaabloy.mobilekeys.api.ble.b.d.d.c(), new com.assaabloy.mobilekeys.api.ble.b.a.a(), new com.assaabloy.mobilekeys.api.internal.n.e(mobileKeys, com.assaabloy.mobilekeys.api.internal.b.a), this, this.i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(d dVar) throws Throwable {
        e eVar;
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        if (!BleSupportHelper.isBleEnabled(dVar.a) || (eVar = dVar.h) == null) {
            return;
        }
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            eVar = null;
        }
        if (eVar.b()) {
            BluetoothMode bluetoothMode = BluetoothMode.PERIPHERAL;
            dVar.b(bluetoothMode);
            dVar.b(bluetoothMode, false);
        }
    }

    public static /* synthetic */ void e(d dVar, BluetoothMode bluetoothMode, boolean z, Function0 function0, int i) throws Throwable {
        BluetoothMode bluetoothMode2;
        int i2;
        if ((i & 1) != 0) {
            bluetoothMode2 = dVar.e.bluetoothMode();
            Intrinsics.checkNotNullExpressionValue(bluetoothMode2, ResidentOffersDataFactory.EMPTY_STRING);
        } else {
            bluetoothMode2 = bluetoothMode;
        }
        boolean z2 = (i & 2) != 0 ? true : z;
        com.assaabloy.mobilekeys.api.ble.b.b bVar = null;
        Function0 function1 = (i & 4) != 0 ? null : function0;
        Intrinsics.checkNotNullParameter(bluetoothMode2, ResidentOffersDataFactory.EMPTY_STRING);
        if (z2) {
            ScanConfiguration scanConfiguration = dVar.e;
            if (scanConfiguration instanceof w) {
                ((w) scanConfiguration).e = null;
            }
        }
        List listListOf = CollectionsKt.listOf(new Boolean[]{Boolean.valueOf(bluetoothMode2.peripheral), Boolean.valueOf(bluetoothMode2.central)});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it = listListOf.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (((Boolean) it.next()).booleanValue() && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        Semaphore semaphore = new Semaphore(i2);
        if (bluetoothMode2.central && dVar.h != null) {
            semaphore.acquire();
            e eVar = dVar.h;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                eVar = null;
            }
            e.b(-1914734286, new Object[]{eVar, new c(semaphore)}, Thread.currentThread().getPriority(), Thread.activeCount(), Process.myPid(), 1914734289, Process.myTid());
        }
        if (bluetoothMode2.peripheral && dVar.d != null) {
            semaphore.acquire();
            com.assaabloy.mobilekeys.api.ble.b.b bVar2 = dVar.d;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            } else {
                bVar = bVar2;
            }
            bVar.d(new b(semaphore));
        }
        if (function1 != null) {
            a aVar = new a(semaphore, i2, dVar, function1);
            Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
            AsyncTaskInstrumentation.execute(new com.assaabloy.mobilekeys.common.c.e.a(aVar), new Unit[0]);
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.d
    public final void f() {
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.d
    public final void h() {
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.d
    public final void j() throws Throwable {
        if (this.e.bluetoothMode() == BluetoothMode.DUAL) {
            com.assaabloy.mobilekeys.api.ble.b.b bVar = this.d;
            com.assaabloy.mobilekeys.api.ble.b.b bVar2 = null;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                bVar = null;
            }
            if (!bVar.c()) {
                com.assaabloy.mobilekeys.api.ble.b.b bVar3 = this.d;
                if (bVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                    bVar3 = null;
                }
                bVar3.d(this.a, this.e);
            }
            com.assaabloy.mobilekeys.api.ble.b.b bVar4 = this.d;
            if (bVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                bVar4 = null;
            }
            if (((Boolean) com.assaabloy.mobilekeys.api.ble.b.b.e(219872490, (int) Process.getStartElapsedRealtime(), (int) Process.getElapsedCpuTime(), -219872487, new Object[]{bVar4}, (int) Runtime.getRuntime().maxMemory(), Process.myUid())).booleanValue()) {
                return;
            }
            com.assaabloy.mobilekeys.api.ble.b.b bVar5 = this.d;
            if (bVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            } else {
                bVar2 = bVar5;
            }
            bVar2.d();
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.d
    public final void k() throws Throwable {
        if (this.e.bluetoothMode() == BluetoothMode.DUAL) {
            com.assaabloy.mobilekeys.api.ble.b.b bVar = this.d;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                bVar = null;
            }
            com.assaabloy.mobilekeys.api.ble.b.b.c(bVar);
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public final void onReaderConnectionClosed(@Nullable Reader reader, @Nullable OpeningResult openingResult) {
        this.g.onReaderConnectionClosed(reader, openingResult);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public final void onReaderConnectionFailed(@Nullable Reader reader, @Nullable OpeningType openingType, @Nullable OpeningStatus openingStatus) {
        this.g.onReaderConnectionFailed(reader, openingType, openingStatus);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public final void onReaderConnectionOpened(@Nullable Reader reader, @Nullable OpeningType openingType) {
        this.g.onReaderConnectionOpened(reader, openingType);
    }

    private void a(@NotNull BluetoothMode bluetoothMode) {
        Intrinsics.checkNotNullParameter(bluetoothMode, ResidentOffersDataFactory.EMPTY_STRING);
        if (bluetoothMode.central) {
            this.h = b(this.c, this.b);
        }
        if (bluetoothMode.peripheral) {
            this.d = d(this.c, this.b);
        }
    }

    @NotNull
    private com.assaabloy.mobilekeys.api.ble.b.b d(@NotNull com.assaabloy.mobilekeys.api.internal.e.c cVar, @NotNull MobileKeys mobileKeys) {
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        return new com.assaabloy.mobilekeys.api.ble.b.b(cVar, new com.assaabloy.mobilekeys.api.ble.b.d.b.c(), new com.assaabloy.mobilekeys.api.ble.b.a.a(), new com.assaabloy.mobilekeys.api.internal.n.e(mobileKeys, com.assaabloy.mobilekeys.api.internal.b.a), this, this.i);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.s.d
    public final void a(@NotNull BluetoothMode bluetoothMode, @NotNull BluetoothMode bluetoothMode2) throws Throwable {
        Intrinsics.checkNotNullParameter(bluetoothMode, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothMode2, ResidentOffersDataFactory.EMPTY_STRING);
        if (bluetoothMode == bluetoothMode2) {
            return;
        }
        BluetoothMode bluetoothMode3 = BluetoothMode.CENTRAL;
        if (bluetoothMode == bluetoothMode3 && bluetoothMode2 == BluetoothMode.DUAL) {
            a(BluetoothMode.PERIPHERAL);
            this.c.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.a0
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    d.c(this.a);
                }
            });
        } else {
            if (bluetoothMode == BluetoothMode.DUAL && bluetoothMode2 == bluetoothMode3) {
                e(this, BluetoothMode.PERIPHERAL, false, null, 4);
                return;
            }
            e(this, bluetoothMode, false, null, 6);
            a();
            BluetoothMode bluetoothMode4 = this.e.bluetoothMode();
            Intrinsics.checkNotNullExpressionValue(bluetoothMode4, ResidentOffersDataFactory.EMPTY_STRING);
            b(bluetoothMode4, true);
        }
    }

    private void b(@NotNull BluetoothMode bluetoothMode) throws Throwable {
        com.assaabloy.mobilekeys.api.ble.b.b bVar;
        e eVar;
        Intrinsics.checkNotNullParameter(bluetoothMode, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.ble.b.b bVar2 = null;
        if (bluetoothMode.central && (eVar = this.h) != null) {
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                eVar = null;
            }
            eVar.d(this.a, this.e);
        }
        if (bluetoothMode.peripheral && bluetoothMode == BluetoothMode.PERIPHERAL && (bVar = this.d) != null) {
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            } else {
                bVar2 = bVar;
            }
            bVar2.d(this.a, this.e);
        }
    }

    public final void b(@NotNull BluetoothMode bluetoothMode, boolean z) throws Throwable {
        Intrinsics.checkNotNullParameter(bluetoothMode, ResidentOffersDataFactory.EMPTY_STRING);
        if (z) {
            ScanConfiguration scanConfiguration = this.e;
            if (scanConfiguration instanceof w) {
                Intrinsics.checkNotNullParameter(this, ResidentOffersDataFactory.EMPTY_STRING);
                ((w) scanConfiguration).e = this;
            }
        }
        com.assaabloy.mobilekeys.api.ble.b.b bVar = null;
        e eVar = null;
        if (bluetoothMode.central) {
            e eVar2 = this.h;
            if (eVar2 != null) {
                if (eVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                } else {
                    eVar = eVar2;
                }
                eVar.a();
                return;
            }
            return;
        }
        com.assaabloy.mobilekeys.api.ble.b.b bVar2 = this.d;
        if (bVar2 != null) {
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            } else {
                bVar = bVar2;
            }
            bVar.d();
        }
    }

    public final void a() throws Throwable {
        BluetoothMode bluetoothMode = this.e.bluetoothMode();
        Intrinsics.checkNotNullExpressionValue(bluetoothMode, ResidentOffersDataFactory.EMPTY_STRING);
        a(bluetoothMode);
        BluetoothMode bluetoothMode2 = this.e.bluetoothMode();
        Intrinsics.checkNotNullExpressionValue(bluetoothMode2, ResidentOffersDataFactory.EMPTY_STRING);
        b(bluetoothMode2);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.s.d
    public final void e() throws Throwable {
        com.assaabloy.mobilekeys.api.ble.b.b bVar;
        e eVar;
        com.assaabloy.mobilekeys.api.ble.b.b bVar2 = null;
        if (this.e.bluetoothMode().central && (eVar = this.h) != null) {
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                eVar = null;
            }
            e.b(-441102395, new Object[]{eVar}, Process.myTid(), Process.myPid(), (int) Thread.currentThread().getId(), 441102400, new Random().nextInt());
        }
        if (!this.e.bluetoothMode().peripheral || (bVar = this.d) == null) {
            return;
        }
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
        } else {
            bVar2 = bVar;
        }
        bVar2.a();
    }
}
