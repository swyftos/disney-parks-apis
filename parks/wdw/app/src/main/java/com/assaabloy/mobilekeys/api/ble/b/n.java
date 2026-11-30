package com.assaabloy.mobilekeys.api.ble.b;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Build;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.BleScanService;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.ble.BluetoothMode;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.util.AndroidComponentUtil;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public abstract class n extends Service {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;

    @NotNull
    public static final e Companion;

    @JvmField
    @NotNull
    public static final String EXPLICIT_INTENT_KEY;

    @JvmField
    @NotNull
    public static final String FOREGROUND_NOTIFICATION;
    private static final int FOREGROUND_NOTIFICATION_ID;
    private static char a;
    private static char[] b;
    private static int c;
    private static int d;
    private static long e;
    private static int f;
    private static int g;
    private static int j;

    @NotNull
    private static final Log4KeysLogger logger;

    @NotNull
    private static final AtomicBoolean running;

    @Nullable
    private com.assaabloy.mobilekeys.api.ble.b.d bluetoothManager;

    @NotNull
    private final Lazy crashTracker$delegate = LazyKt.lazy(d.a);

    @Nullable
    private Notification notification;

    @Nullable
    private com.assaabloy.mobilekeys.api.internal.e.c workThread;

    static final class a extends Lambda implements Function0<Unit> {
        a() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(com.assaabloy.mobilekeys.api.internal.e.c cVar) throws Throwable {
            Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
            cVar.a();
        }

        public final /* synthetic */ Object invoke() throws Throwable {
            final com.assaabloy.mobilekeys.api.internal.e.c cVarAccess$getWorkThread$p = n.access$getWorkThread$p(n.this);
            if (cVarAccess$getWorkThread$p != null) {
                cVarAccess$getWorkThread$p.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.i0
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        n.a.e(cVarAccess$getWorkThread$p);
                    }
                });
            }
            n.access$getRunning$cp().set(false);
            return Unit.INSTANCE;
        }
    }

    static final class d extends Lambda implements Function0<i> {
        public static final d a = new d();

        d() {
            super(0);
        }

        public final /* synthetic */ Object invoke() {
            return k.b();
        }
    }

    public static final class e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char[] a;
        private static int b;
        private static char c;
        private static char[] d;
        private static int e;

        static final class a extends Lambda implements Function0<Unit> {
            private /* synthetic */ Context d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context) {
                super(0);
                this.d = context;
            }

            public final /* synthetic */ Object invoke() {
                e eVar = n.Companion;
                n.internalStopScanning(this.d);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r7, short r8, int r9) {
            /*
                int r9 = r9 * 4
                int r9 = 1 - r9
                int r7 = r7 + 69
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.n.e.$$a
                int r8 = r8 + 4
                byte[] r1 = new byte[r9]
                r2 = 0
                if (r0 != 0) goto L13
                r7 = r8
                r3 = r9
                r4 = r2
                goto L28
            L13:
                r3 = r2
            L14:
                int r8 = r8 + 1
                int r4 = r3 + 1
                byte r5 = (byte) r7
                r1[r3] = r5
                if (r4 != r9) goto L23
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L23:
                r3 = r0[r8]
                r6 = r8
                r8 = r7
                r7 = r6
            L28:
                int r3 = -r3
                int r8 = r8 + r3
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.n.e.$$c(short, short, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            e = 0;
            b = 1;
            a = new char[]{31663, 31539, 31540, 31582, 31565, 31509, 31514, 31514, 31509, 31504, 31511, 31514, 31512, 31514, 31539, 31564, 31534, 31511, 31514, 31515, 31513, 31540, 31570, 31566, 31504, 31505, 31505, 31511, 31518, 31513, 31511, 31510, 31567, 31541, 31519, 31517, 31515, 31533, 31528, 31511, 31488, 31515, 31506, 31504, 31538, 31572, 31575, 31689, 31619, 31617, 31647, 31633, 31660, 31643, 31620, 31647, 31638, 31636, 31670, 31704, 31609, 31462, 31463, 31463, 31466, 31459, 31486, 31479, 31509, 31492, 31467, 31469, 31487, 31661, 31559, 31536, 31547, 31558, 31556, 31565, 31558, 31550, 31504, 31506, 31511, 31507, 31533, 31567, 31582, 31567, 31564, 31558, 31550, 31504, 31506, 31511, 31507, 31533, 31561, 31577, 31547, 31530, 31506, 31509, 31687, 31646, 31641, 31672, 31673, 31638, 31644, 31616, 31643, 31641, 31639, 31642, 31622, 31646, 31644, 31617, 31646, 31657, 31688, 31649, 31617, 31641, 31644, 31680, 31634, 31639, 31638, 31636, 31638, 31657, 31655, 31639, 31641, 31638, 31638, 31644, 31634, 31687, 31642, 31642, 31659, 31655, 31638, 31636, 31638, 31639, 31634, 31656, 31695, 31677, 31646, 31679, 31649, 31617, 31641, 31644, 31617, 31646, 31641, 31672, 31673, 31638, 31644, 31616, 31643, 31641, 31639, 31692, 31645, 31641, 31618, 31657, 31651, 31644, 31622, 31661, 31656, 31617, 31427, 31470, 31447, 31442, 31425, 31470, 31440, 31446, 31443, 31446, 31425, 31455, 31442, 31472, 31494, 31517, 31490, 31461, 31515, 31425, 31455, 31442, 31440, 31515, 31430, 31425, 31446, 31455, 31426, 31440, 31442, 31424, 31515, 31470};
            d = new char[]{62974, 62969, 62955, 62890, 62960, 62986, 62938, 62968, 62923, 62911, 62950, 62944, 62963, 62966, 62973, 62942, 62918, 62899, 62987, 62945, 62909, 62947, 62962, 62949, 62989, 62915, 62930, 62961, 62928, 62970, 62940, 62883, 62971, 62941, 62965, 62912, 62972, 62935, 62954, 62964, 62886, 62975, 62894, 62951, 62985, 62988, 62933, 62967, 62984};
            c = (char) 49166;
        }

        private e() {
        }

        @JvmStatic
        protected static void a(@NotNull Context context) throws Throwable {
            Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
            ReaderConnectionController readerConnectionControllerD = d();
            Intrinsics.checkNotNull(readerConnectionControllerD, ResidentOffersDataFactory.EMPTY_STRING);
            com.assaabloy.mobilekeys.api.internal.o oVar = (com.assaabloy.mobilekeys.api.internal.o) readerConnectionControllerD;
            if (oVar.isConnected()) {
                Log4KeysLogger log4KeysLoggerAccess$getLogger$cp = n.access$getLogger$cp();
                Object[] objArr = new Object[1];
                f(false, "\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001", new int[]{0, 47, 124, 0}, objArr);
                log4KeysLoggerAccess$getLogger$cp.debug(((String) objArr[0]).intern());
                oVar.a(new a(context));
            }
            if (!oVar.isConnected()) {
                int i = b + 27;
                e = i % 128;
                if (i % 2 == 0 ? n.access$getRunning$cp().compareAndSet(true, false) : n.access$getRunning$cp().compareAndSet(false, false)) {
                    Log4KeysLogger log4KeysLoggerAccess$getLogger$cp2 = n.access$getLogger$cp();
                    Object[] objArr2 = new Object[1];
                    f(false, "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001", new int[]{47, 13, 0, 0}, objArr2);
                    log4KeysLoggerAccess$getLogger$cp2.debug(((String) objArr2[0]).intern());
                    i iVarB = k.b();
                    Object[] objArr3 = new Object[1];
                    f(true, "\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001", new int[]{60, 13, 172, 0}, objArr3);
                    iVarB.e(((String) objArr3[0]).intern());
                    context.stopService(new Intent(context, (Class<?>) BleScanService.class));
                    AndroidComponentUtil.toggleComponent(context, BleScanService.class, false);
                    e = (b + 115) % 128;
                    return;
                }
            }
            Log4KeysLogger log4KeysLoggerAccess$getLogger$cp3 = n.access$getLogger$cp();
            Object[] objArr4 = new Object[1];
            g((byte) (View.resolveSizeAndState(0, 0, 0) + 85), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 20, "$\u001e-\u0013\u000f#-\u000f\b.#\u0016\u0012\n\f\u0014\u0016\u001e\u0006\u000b", objArr4);
            log4KeysLoggerAccess$getLogger$cp3.warn(((String) objArr4[0]).intern());
        }

        @NotNull
        protected static ReaderConnectionController d() {
            int i = b + 31;
            e = i % 128;
            if (i % 2 != 0) {
                Intrinsics.checkNotNullExpressionValue(MobileKeysApi.getInstance().getReaderConnectionController(), ResidentOffersDataFactory.EMPTY_STRING);
                throw null;
            }
            ReaderConnectionController readerConnectionController = MobileKeysApi.getInstance().getReaderConnectionController();
            Intrinsics.checkNotNullExpressionValue(readerConnectionController, ResidentOffersDataFactory.EMPTY_STRING);
            return readerConnectionController;
        }

        public static Object[] e(Context context, int i, int i2) {
            Object obj = null;
            int i3 = 0;
            if (context == null) {
                Object[] objArr = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i4 = ~i;
                int i5 = i2 + 886162014 + (((~((-559577102) | i4)) | (-168136344)) * (-983)) + (((~(i4 | (-168136344))) | 168134290) * 983);
                int i10 = i5 ^ (i5 << 13);
                int i11 = i10 ^ (i10 >>> 17);
                return objArr;
            }
            try {
                Object[] objArr2 = new Object[1];
                g((byte) (35 - (ViewConfiguration.getLongPressTimeout() >> 16)), 38 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), "\b\u001d\u0018\u0017\u0006\u0010\f\u0007\u0003\u000b\u000f!-$\u000f\u001b\b-\"\u0012\u0005%㗍㗍\u000f\r&! \u0018\u000f!\u0012\u0000\u001c\u0016\u001b$", objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
                Object[] objArr4 = new Object[1];
                g((byte) (7 - ((byte) KeyEvent.getModifierMetaStateMask())), ((Process.getThreadPriority(0) + 20) >> 6) + 31, "\u001d\"/\u0015\u0013*\u000f(!+\u0010&\u0014\"\u000b&\u0010%/\u0015\u0013*\u000f(!+\u0007\u001e,\u000e㗑", objArr4);
                try {
                    Object[] objArr5 = {((String) objArr4[0]).intern()};
                    Object[] objArr6 = new Object[1];
                    g((byte) (35 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING)), 38 - (ViewConfiguration.getFadingEdgeLength() >> 16), "\b\u001d\u0018\u0017\u0006\u0010\f\u0007\u0003\u000b\u000f!-$\u000f\u001b\b-\"\u0012\u0005%㗍㗍\u000f\r&! \u0018\u000f!\u0012\u0000\u001c\u0016\u001b$", objArr6);
                    objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                    Object[] objArr7 = new Object[1];
                    f(false, "\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000", new int[]{73, 31, 119, 0}, objArr7);
                    try {
                        Object[] objArr8 = {((String) objArr7[0]).intern()};
                        Object[] objArr9 = new Object[1];
                        g((byte) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 35), (Process.myPid() >> 22) + 38, "\b\u001d\u0018\u0017\u0006\u0010\f\u0007\u0003\u000b\u000f!-$\u000f\u001b\b-\"\u0012\u0005%㗍㗍\u000f\r&! \u0018\u000f!\u0012\u0000\u001c\u0016\u001b$", objArr9);
                        objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                        try {
                            Object[] objArr10 = new Object[1];
                            f(true, "\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001", new int[]{104, 23, 0, 11}, objArr10);
                            Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                            Object[] objArr11 = new Object[1];
                            g((byte) (14 - (ViewConfiguration.getJumpTapTimeout() >> 16)), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 16, ")\u000b.\u0016\u0019\u0001\b\u0015)\u000b\u0016\u001d\u000f\u0015)\u000b㗶", objArr11);
                            Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                            try {
                                Object[] objArr12 = new Object[1];
                                f(true, "\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001", new int[]{104, 23, 0, 11}, objArr12);
                                Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                Object[] objArr13 = new Object[1];
                                f(false, "\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000", new int[]{SignalFilter.MAX_RSSI, 14, 0, 10}, objArr13);
                                try {
                                    Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                    Object[] objArr15 = new Object[1];
                                    g((byte) (((Process.getThreadPriority(0) + 20) >> 6) + 54), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 34, "\u0015\u000f\u0005\u001a+$0\u0013\u0001'\u000f*\u0007\u00140\u000f\u001c\u0007\u0012\u001b\u0019\u0001\b\u0015)\u000b\u0016\u001d\u000f\u0015)\u000b㘞", objArr15);
                                    Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                    Object[] objArr16 = new Object[1];
                                    g((byte) (34 - ImageFormat.getBitsPerPixel(0)), 14 - (ViewConfiguration.getWindowTouchSlop() >> 8), ")\u000b.\u0016\u0019\u0001\b\u0015)\u000b\u0000\u0014\u001d)", objArr16);
                                    Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                    Object[] objArr17 = new Object[1];
                                    f(true, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001", new int[]{141, 30, 0, 0}, objArr17);
                                    Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                    Object[] objArr18 = new Object[1];
                                    g((byte) (124 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 11 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), "\b #\u0012\u001d\u0001\f\u0011\u0007\f", objArr18);
                                    Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                    int length = objArr19.length;
                                    int i12 = 0;
                                    while (i12 < length) {
                                        Object obj2 = objArr19[i12];
                                        Object[] objArr20 = new Object[1];
                                        g((byte) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 74), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 5, "\r\u000f&!㗭", objArr20);
                                        try {
                                            Object[] objArr21 = {((String) objArr20[i3]).intern()};
                                            Object[] objArr22 = new Object[1];
                                            g((byte) ((Process.myPid() >> 22) + 97), (ViewConfiguration.getWindowTouchSlop() >> 8) + 37, "\b\u001d\u0018\u0017\u0012\r\u000b\u0006\f\u0011$\u0001)\u0011\u0006\u000b\u000f/\u000e\"\f\u0014\u0001$\u001c\u001e\u0001\u00190\b+\u0019\u0001.(\u000f㙄", objArr22);
                                            Class<?> cls5 = Class.forName(((String) objArr22[i3]).intern());
                                            byte scrollBarSize = (byte) ((ViewConfiguration.getScrollBarSize() >> 8) + 36);
                                            int i13 = (ExpandableListView.getPackedPositionForChild(i3, i3) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i3, i3) == 0L ? 0 : -1)) + 12;
                                            int i14 = i3;
                                            Object[] objArr23 = new Object[1];
                                            g(scrollBarSize, i13, ")\u000b0\u0001\u0012\u0007\u0001\u001d\u0012\u0000㘣", objArr23);
                                            Object objInvoke3 = cls5.getMethod(((String) objArr23[i14]).intern(), String.class).invoke(obj, objArr21);
                                            try {
                                                Object[] objArr24 = new Object[1];
                                                g((byte) (23 - (ViewConfiguration.getLongPressTimeout() >> 16)), 27 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i14, i14), "\u0015\u000f\u0005\u001a+$0\u0013\u0001'\u000f*\u0007\u00140\u000f\u001c\u0007\u000e) $\u000f\u0015-\b\u0014\f", objArr24);
                                                Class<?> cls6 = Class.forName(((String) objArr24[i14]).intern());
                                                Object[] objArr25 = new Object[1];
                                                f(true, "\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001", new int[]{171, 11, i14, i14}, objArr25);
                                                try {
                                                    Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[i14]).intern(), null).invoke(obj2, null))};
                                                    Object[] objArr27 = new Object[1];
                                                    g((byte) (97 - View.MeasureSpec.makeMeasureSpec(0, 0)), 36 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), "\b\u001d\u0018\u0017\u0012\r\u000b\u0006\f\u0011$\u0001)\u0011\u0006\u000b\u000f/\u000e\"\f\u0014\u0001$\u001c\u001e\u0001\u00190\b+\u0019\u0001.(\u000f㙄", objArr27);
                                                    Class<?> cls7 = Class.forName(((String) objArr27[0]).intern());
                                                    Object[] objArr28 = new Object[1];
                                                    g((byte) (14 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), 19 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), ")\u000b\u0014\u0007\u000f\u001a0\b\"\u0007\u000f/\u001e\u001c \u0001\u001d\u0001㘎", objArr28);
                                                    Object objInvoke4 = cls7.getMethod(((String) objArr28[0]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                    for (int i15 = 0; i15 < 2; i15++) {
                                                        Object obj3 = objArr3[i15];
                                                        try {
                                                            Object[] objArr29 = new Object[1];
                                                            f(true, null, new int[]{182, 34, 189, 3}, objArr29);
                                                            Class<?> cls8 = Class.forName(((String) objArr29[0]).intern());
                                                            Object[] objArr30 = new Object[1];
                                                            g((byte) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 33), View.combineMeasuredStates(0, 0) + 23, ")\u000b*$\r\u0018\u0006\b\u0001.\f$㗋㗋\u001a\u0012\u001c\u000f\u0001 \u0016\u0017㘗", objArr30);
                                                            if (obj3.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                Object[] objArr31 = {new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                                                                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                                                                int i16 = 1058906708 + ((~(iFreeMemory | 106129971)) * 216);
                                                                int i17 = ~iFreeMemory;
                                                                int i18 = i2 + i16 + (((-554472513) | i17) * (-216)) + (((~(i17 | 106129971)) | 621583473) * 216) + 16;
                                                                int i19 = (i18 << 13) ^ i18;
                                                                int i20 = i19 ^ (i19 >>> 17);
                                                                ((int[]) objArr31[3])[0] = i20 ^ (i20 << 5);
                                                                return objArr31;
                                                            }
                                                        } catch (Throwable th2) {
                                                            Throwable cause = th2.getCause();
                                                            if (cause != null) {
                                                                throw cause;
                                                            }
                                                            throw th2;
                                                        }
                                                    }
                                                    i12++;
                                                    obj = null;
                                                    i3 = 0;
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
            Object[] objArr32 = {new int[]{i}, new int[]{i}, null, new int[1]};
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            int i21 = ~startElapsedRealtime;
            int i22 = i2 + (-786546588) + (((~(i21 | 959262456)) | (~(231549011 | i21)) | (-1038954236)) * 464) + (((-807405225) | startElapsedRealtime) * (-464)) + (((~(startElapsedRealtime | 959262456)) | (-1038954236)) * 464);
            int i23 = i22 ^ (i22 << 13);
            int i24 = i23 ^ (i23 >>> 17);
            ((int[]) objArr32[3])[0] = i24 ^ (i24 << 5);
            return objArr32;
        }

        private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            int i;
            String str2 = str;
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            com.e.b.s sVar = new com.e.b.s();
            int i2 = 0;
            int i3 = iArr[0];
            byte b2 = 1;
            int i4 = iArr[1];
            int i5 = iArr[2];
            int i10 = iArr[3];
            char[] cArr = a;
            Class cls = Integer.TYPE;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                $11 = ($10 + 77) % 128;
                int i11 = 0;
                while (i11 < length) {
                    byte b3 = b2;
                    $10 = ($11 + 9) % 128;
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i11])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            byte b4 = (byte) (-1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(1934 - (Process.myPid() >> 22), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 19, (char) View.combineMeasuredStates(i2, i2), -1365535612, false, $$c((byte) ($$b >>> 1), b4, (byte) (b4 + 1)), new Class[]{cls});
                        }
                        cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i11++;
                        $10 = ($11 + 39) % 128;
                        b2 = b3;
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
                cArr = cArr2;
            }
            byte[] bArr2 = bArr;
            byte b5 = b2;
            char[] cArr3 = new char[i4];
            System.arraycopy(cArr, i3, cArr3, 0, i4);
            if (bArr2 != null) {
                char[] cArr4 = new char[i4];
                sVar.e = 0;
                char c2 = 0;
                while (true) {
                    int i12 = sVar.e;
                    if (i12 >= i4) {
                        break;
                    }
                    byte b10 = b5;
                    if (bArr2[i12] == b10) {
                        char c3 = cArr3[i12];
                        Object[] objArr3 = new Object[2];
                        objArr3[b10] = Integer.valueOf(c2);
                        objArr3[0] = Integer.valueOf(c3);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE2 == null) {
                            byte b11 = (byte) (-1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 1659, ImageFormat.getBitsPerPixel(0) + 20, (char) ('0' - AndroidCharacter.getMirror('0')), 1956421081, false, $$c((byte) 49, b11, (byte) (b11 + 1)), new Class[]{cls, cls});
                        }
                        cArr4[i12] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr3[i12]), Integer.valueOf(c2)};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE3 == null) {
                            byte b12 = (byte) (-1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1621 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 17 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (AndroidCharacter.getMirror('0') - '0'), -1206098790, false, $$c((byte) 48, b12, (byte) (b12 + 1)), new Class[]{cls, cls});
                        }
                        cArr4[i12] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    }
                    c2 = cArr4[sVar.e];
                    Object[] objArr5 = {sVar, sVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 421, 55 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    b5 = 1;
                }
                cArr3 = cArr4;
            }
            if (i10 > 0) {
                $11 = ($10 + 35) % 128;
                char[] cArr5 = new char[i4];
                i = 0;
                System.arraycopy(cArr3, 0, cArr5, 0, i4);
                int i13 = i4 - i10;
                System.arraycopy(cArr5, 0, cArr3, i13, i10);
                System.arraycopy(cArr5, i10, cArr3, 0, i13);
            } else {
                i = 0;
            }
            if (z) {
                char[] cArr6 = new char[i4];
                while (true) {
                    sVar.e = i;
                    int i14 = sVar.e;
                    if (i14 >= i4) {
                        break;
                    }
                    $11 = ($10 + 77) % 128;
                    cArr6[i14] = cArr3[(i4 - i14) - 1];
                    i = i14 + 1;
                }
                cArr3 = cArr6;
            }
            if (i5 > 0) {
                sVar.e = 0;
                while (true) {
                    int i15 = sVar.e;
                    if (i15 >= i4) {
                        break;
                    }
                    cArr3[i15] = (char) (cArr3[i15] - iArr[2]);
                    sVar.e = i15 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        private static void g(byte b2, int i, String str, Object[] objArr) throws Throwable {
            char[] charArray;
            char c2;
            int i2;
            int i3 = ($11 + 33) % 128;
            $10 = i3;
            if (str != null) {
                int i4 = i3 + 73;
                $11 = i4 % 128;
                if (i4 % 2 == 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.f fVar = new com.e.b.f();
            char[] cArr2 = d;
            Class cls = Integer.TYPE;
            int i5 = 0;
            int i10 = 1;
            if (cArr2 != null) {
                $10 = ($11 + 95) % 128;
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                int i11 = 0;
                c2 = '\b';
                while (i11 < length) {
                    int i12 = $11 + 105;
                    $10 = i12 % 128;
                    if (i12 % 2 != 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(cArr2[i11])};
                            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
                            if (objE == null) {
                                byte b3 = (byte) i10;
                                byte b4 = (byte) (-b3);
                                objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTouchSlop() >> 8) + 2118, 20 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i5), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 15337), 1923600289, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{cls});
                            }
                            cArr3[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                            i11 >>>= 1;
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    } else {
                        Object[] objArr3 = {Integer.valueOf(cArr2[i11])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
                        if (objE2 == null) {
                            byte b5 = (byte) 1;
                            byte b10 = (byte) (-b5);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2118, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 21, (char) (Color.red(0) + 15338), 1923600289, false, $$c(b5, b10, (byte) (b10 + 1)), new Class[]{cls});
                        }
                        cArr3[i11] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i11++;
                    }
                    i5 = 0;
                    i10 = 1;
                }
                cArr2 = cArr3;
            } else {
                c2 = '\b';
            }
            Object[] objArr4 = {Integer.valueOf(c)};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
            if (objE3 == null) {
                byte b11 = (byte) 1;
                byte b12 = (byte) (-b11);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 20, (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 15338), 1923600289, false, $$c(b11, b12, (byte) (b12 + 1)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
            char[] cArr4 = new char[i];
            if (i % 2 != 0) {
                i2 = i - 1;
                cArr4[i2] = (char) (cArr[i2] - b2);
            } else {
                i2 = i;
            }
            if (i2 > 1) {
                $10 = ($11 + 17) % 128;
                fVar.a = 0;
                while (true) {
                    int i13 = fVar.a;
                    if (i13 >= i2) {
                        break;
                    }
                    char c3 = cArr[i13];
                    fVar.c = c3;
                    char c4 = cArr[i13 + 1];
                    fVar.d = c4;
                    if (c3 == c4) {
                        cArr4[i13] = (char) (c3 - b2);
                        cArr4[i13 + 1] = (char) (c4 - b2);
                        $10 = ($11 + 109) % 128;
                    } else {
                        Object[] objArr5 = new Object[13];
                        objArr5[12] = fVar;
                        objArr5[11] = Integer.valueOf(cCharValue);
                        objArr5[10] = fVar;
                        objArr5[9] = fVar;
                        objArr5[c2] = Integer.valueOf(cCharValue);
                        objArr5[7] = fVar;
                        objArr5[6] = fVar;
                        objArr5[5] = Integer.valueOf(cCharValue);
                        objArr5[4] = fVar;
                        objArr5[3] = fVar;
                        objArr5[r3] = Integer.valueOf(cCharValue);
                        objArr5[1] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                        if (objE4 == null) {
                            int i14 = 2387 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                            int packedPositionGroup = 17 - ExpandableListView.getPackedPositionGroup(0L);
                            char keyRepeatTimeout = (char) (4679 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                            Class cls2 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i14, packedPositionGroup, keyRepeatTimeout, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i15 = fVar.j;
                        if (iIntValue == i15) {
                            Object[] objArr6 = new Object[11];
                            objArr6[10] = fVar;
                            objArr6[9] = Integer.valueOf(cCharValue);
                            objArr6[c2] = fVar;
                            objArr6[7] = Integer.valueOf(cCharValue);
                            objArr6[6] = Integer.valueOf(cCharValue);
                            objArr6[5] = fVar;
                            objArr6[4] = fVar;
                            objArr6[3] = Integer.valueOf(cCharValue);
                            objArr6[2] = Integer.valueOf(cCharValue);
                            objArr6[1] = fVar;
                            objArr6[0] = fVar;
                            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                            if (objE5 == null) {
                                int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 1199;
                                int i16 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 17;
                                char offsetAfter = (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                byte b13 = (byte) 0;
                                byte b14 = (byte) (b13 - 1);
                                String str$$c = $$c(b13, b14, (byte) (b14 + 1));
                                Class cls3 = Integer.TYPE;
                                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, i16, offsetAfter, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE5).invoke(null, objArr6)).intValue();
                            int i17 = (fVar.e * cCharValue) + fVar.j;
                            int i18 = fVar.a;
                            cArr4[i18] = cArr2[iIntValue2];
                            cArr4[i18 + 1] = cArr2[i17];
                        } else {
                            int i19 = fVar.b;
                            int i20 = fVar.e;
                            if (i19 == i20) {
                                $11 = ($10 + 109) % 128;
                                int i21 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i21;
                                int i22 = ((i15 + cCharValue) - 1) % cCharValue;
                                fVar.j = i22;
                                int i23 = (i20 * cCharValue) + i22;
                                int i24 = fVar.a;
                                cArr4[i24] = cArr2[(i19 * cCharValue) + i21];
                                cArr4[i24 + 1] = cArr2[i23];
                            } else {
                                int i25 = (i19 * cCharValue) + i15;
                                int i26 = (i20 * cCharValue) + fVar.h;
                                int i27 = fVar.a;
                                cArr4[i27] = cArr2[i25];
                                cArr4[i27 + 1] = cArr2[i26];
                            }
                            fVar.a += 2;
                        }
                    }
                    fVar.a += 2;
                }
            }
            for (int i28 = 0; i28 < i; i28++) {
                cArr4[i28] = (char) (cArr4[i28] ^ 13722);
            }
            objArr[0] = new String(cArr4);
        }

        static void init$0() {
            $$a = new byte[]{104, -108, 33, 122};
            $$b = 102;
        }

        public /* synthetic */ e(byte b2) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r6, int r7, short r8) {
        /*
            int r7 = 121 - r7
            int r8 = r8 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.n.$$c
            int r6 = r6 * 2
            int r6 = r6 + 1
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L13
            r4 = r6
            r7 = r8
            r3 = r2
            goto L28
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            int r8 = r8 + 1
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r4 = r0[r8]
            r5 = r8
            r8 = r7
            r7 = r5
        L28:
            int r8 = r8 + r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.n.$$e(byte, int, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        j = 0;
        g = 1;
        c = 0;
        f = 1;
        b();
        Companion = new e((byte) 0);
        running = new AtomicBoolean(false);
        byte b2 = (byte) ($$a[24] + 1);
        byte b3 = b2;
        Object[] objArr = new Object[1];
        k(b2, b3, b3, objArr);
        try {
            Object[] objArr2 = {Class.forName((String) objArr[0])};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(704 - (KeyEvent.getMaxKeyCode() >> 16), 42 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (4769 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), -1006623861, false, "b", new Class[]{Class.class});
            }
            logger = (Log4KeysLogger) ((Method) objE).invoke(null, objArr2);
            Object[] objArr3 = new Object[1];
            i(false, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001", new int[]{229, 22, 0, 0}, objArr3);
            FOREGROUND_NOTIFICATION = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            i(false, "\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000", new int[]{251, 14, 0, 0}, objArr4);
            EXPLICIT_INTENT_KEY = ((String) objArr4[0]).intern();
            FOREGROUND_NOTIFICATION_ID = 432;
            g = (j + 89) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public static final /* synthetic */ Log4KeysLogger access$getLogger$cp() {
        int i = c;
        Log4KeysLogger log4KeysLogger = logger;
        f = (i + 25) % 128;
        return log4KeysLogger;
    }

    public static final /* synthetic */ AtomicBoolean access$getRunning$cp() {
        int i = c;
        AtomicBoolean atomicBoolean = running;
        f = (i + 53) % 128;
        return atomicBoolean;
    }

    public static final /* synthetic */ com.assaabloy.mobilekeys.api.internal.e.c access$getWorkThread$p(n nVar) {
        int i = c + 7;
        f = i % 128;
        int i2 = i % 2;
        com.assaabloy.mobilekeys.api.internal.e.c cVar = nVar.workThread;
        if (i2 == 0) {
            int i3 = 17 / 0;
        }
        return cVar;
    }

    static void b() {
        e = -5063132714524906105L;
        d = 739601799;
        a = (char) 39048;
        b = new char[]{31694, 31628, 31677, 31674, 31617, 31641, 31644, 31617, 31643, 31668, 31668, 31646, 31646, 31616, 31675, 31666, 31636, 31645, 31647, 31639, 31636, 31636, 31643, 31673, 31666, 31641, 31639, 31639, 31645, 31646, 31641, 31665, 31674, 31619, 31641, 31642, 31635, 31682, 31644, 31642, 31642, 31619, 31673, 31666, 31641, 31617, 31618, 31616, 31644, 31638, 31643, 31616, 31642, 31667, 31667, 31642, 31643, 31647, 31643, 31635, 31640, 31670, 31666, 31636, 31638, 31647, 31620, 31643, 31660, 31687, 31617, 31661, 31659, 31617, 31674, 31671, 31646, 31646, 31677, 31649, 31620, 31644, 31643, 31673, 31668, 31643, 31643, 31646, 31646, 31637, 31642, 31644, 31636, 31666, 31668, 31643, 31617, 31644, 31677, 31595, 31593, 31595, 31591, 31615, 31587, 31588, 31588, 31595, 31598, 31611, 31636, 31647, 31589, 31594, 31620, 31617, 31595, 31595, 31597, 31624, 31632, 31619, 31632, 31623, 31568, 31590, 31591, 31584, 31692, 31647, 31656, 31685, 31666, 31640, 31642, 31637, 31640, 31662, 31686, 31671, 31662, 31682, 31636, 31638, 31647, 31620, 31643, 31644, 31673, 31682, 31672, 31671, 31681, 31667, 31642, 31643, 31644, 31616, 31647, 31617, 31619, 31673, 31702, 31672, 31636, 31639, 31643, 31641, 31636, 31666, 31671, 31646, 31644, 31646, 31619, 31646, 31643, 31647, 31643, 31642, 31672, 31682, 31672, 31686, 31668, 31646, 31617, 31647, 31617, 31644, 31645, 31616, 31655, 31712, 31689, 31636, 31618, 31616, 31647, 31616, 31619, 31633, 31662, 31671, 31681, 31671, 31672, 31691, 31637, 31622, 31568, 31598, 31591, 31599, 31614, 31624, 31628, 31584, 31445, 31450, 31461, 31518, 31478, 31455, 31445, 31446, 31471, 31468, 31466, 31699, 31658, 31616, 31643, 31638, 31644, 31616, 31618, 31617, 31641, 31657, 31662, 31617, 31646, 31639, 31639, 31638, 31634, 31642, 31646, 31644, 31646, 31698, 31662, 31620, 31646, 31642, 31638, 31638, 31646, 31662, 31659, 31617, 31644, 31641, 31617};
    }

    private final i getCrashTracker() {
        int i = f + 111;
        c = i % 128;
        int i2 = i % 2;
        i iVar = (i) this.crashTracker$delegate.getValue();
        if (i2 == 0) {
            return iVar;
        }
        throw null;
    }

    private static void h(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        int i2 = $11 + 7;
        $10 = i2 % 128;
        int i3 = 2;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        char[] charArray2 = str3 != null ? str3.toCharArray() : str3;
        char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
        if (str != null) {
            int i4 = $10 + 51;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.h hVar = new com.e.b.h();
        int length = charArray2.length;
        char[] cArr2 = new char[length];
        int length2 = cArr.length;
        char[] cArr3 = new char[length2];
        int i5 = 0;
        System.arraycopy(charArray2, 0, cArr2, 0, length);
        System.arraycopy(cArr, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c2);
        cArr3[2] = (char) (cArr3[2] + ((char) i));
        int length3 = charArray3.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getJumpTapTimeout() >> 16) + 840, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 16, (char) (59309 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i5;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1200 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (ViewConfiguration.getScrollBarSize() >> 8) + 18, (char) KeyEvent.normalizeMetaState(i5), 1884845281, false, $$e(b2, (byte) (b2 | 8), (byte) (-1)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                int i10 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(i10);
                objArr4[i5] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int i11 = i5;
                    byte b3 = (byte) i11;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionChild(0L) + 2139, 19 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i11), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i11), -668933860, false, $$e(b3, (byte) (b3 | 9), (byte) (-1)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i12 = cArr2[iIntValue2] * 32718;
                char c3 = cArr3[iIntValue];
                int i13 = i3;
                Object[] objArr5 = new Object[i13];
                objArr5[1] = Integer.valueOf(c3);
                objArr5[0] = Integer.valueOf(i12);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 19 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (Process.myTid() >> 22), 1325999519, false, $$e(b4, b5, (byte) (b5 - 1)), new Class[]{cls, cls});
                }
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr2[iIntValue2] = c4;
                int i14 = hVar.d;
                cArr4[i14] = (char) (((((long) (c4 ^ charArray3[i14])) ^ (e ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) d) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) a) ^ (-5063132714524906105L)))));
                hVar.d = i14 + 1;
                length3 = length3;
                i3 = i13;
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

    private static void i(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i;
        int i2;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        com.e.b.s sVar = new com.e.b.s();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i10 = 2;
        int i11 = iArr[2];
        int i12 = iArr[3];
        char[] cArr = b;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i13 = 0;
            while (i13 < length) {
                $10 = ($11 + 43) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i13])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b2 = (byte) i3;
                        byte b3 = (byte) (b2 + 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i3, i3) + 1934, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i3) + 21, (char) (ViewConfiguration.getLongPressTimeout() >> 16), -1365535612, false, $$e(b2, b3, (byte) (-b3)), new Class[]{cls});
                    }
                    cArr2[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i13++;
                    bArr = bArr;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        byte[] bArr2 = bArr;
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr2 != null) {
            char[] cArr4 = new char[i5];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i14 = sVar.e;
                if (i14 >= i5) {
                    break;
                }
                if (bArr2[i14] == 1) {
                    int i15 = $10 + 89;
                    $11 = i15 % 128;
                    if (i15 % 2 == 0) {
                        char c3 = cArr3[i14];
                        Object[] objArr3 = new Object[i10];
                        objArr3[1] = Integer.valueOf(c2);
                        objArr3[0] = Integer.valueOf(c3);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = (byte) (b4 + 3);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1660 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 19 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 1956421081, false, $$e(b4, b5, (byte) (b5 - 4)), new Class[]{cls, cls});
                        }
                        cArr4[i14] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        int i16 = 87 / 0;
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c2)};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE3 == null) {
                            byte b10 = (byte) 0;
                            byte b11 = (byte) (b10 + 3);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1659 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19, (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), 1956421081, false, $$e(b10, b11, (byte) (b11 - 4)), new Class[]{cls, cls});
                        }
                        cArr4[i14] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    }
                } else {
                    Object[] objArr5 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c2)};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE4 == null) {
                        int iMyTid = (Process.myTid() >> 22) + 1621;
                        int bitsPerPixel = 17 - ImageFormat.getBitsPerPixel(0);
                        char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                        byte length2 = (byte) $$c.length;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid, bitsPerPixel, packedPositionType, -1206098790, false, $$e((byte) 0, length2, (byte) (length2 - 5)), new Class[]{cls, cls});
                    }
                    cArr4[i14] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr6 = {sVar, sVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(420 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 55, (char) (ViewConfiguration.getLongPressTimeout() >> 16), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
                i10 = 2;
            }
            cArr3 = cArr4;
        }
        if (i12 > 0) {
            $10 = ($11 + 87) % 128;
            char[] cArr5 = new char[i5];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i17 = i5 - i12;
            System.arraycopy(cArr5, 0, cArr3, i17, i12);
            System.arraycopy(cArr5, i12, cArr3, 0, i17);
        } else {
            i = 0;
        }
        if (z) {
            $10 = ($11 + 73) % 128;
            char[] cArr6 = new char[i5];
            sVar.e = i;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i5) {
                    break;
                }
                int i19 = $10 + 47;
                $11 = i19 % 128;
                if (i19 % 2 == 0) {
                    cArr6[i18] = cArr3[(i5 << i18) / 0];
                    i2 = i18 << 1;
                } else {
                    cArr6[i18] = cArr3[(i5 - i18) - 1];
                    i2 = i18 + 1;
                }
                sVar.e = i2;
            }
            cArr3 = cArr6;
        }
        if (i11 > 0) {
            sVar.e = 0;
            while (true) {
                int i20 = sVar.e;
                if (i20 >= i5) {
                    break;
                }
                cArr3[i20] = (char) (cArr3[i20] - iArr[2]);
                sVar.e = i20 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{123, 37, 23, 109, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 57, 15, -2, -50, 57, -47, 69, -69, 70};
        $$b = 229;
    }

    static void init$1() {
        $$c = new byte[]{44, -21, -35, 109};
        $$d = 121;
    }

    @JvmStatic
    public static final void internalStopScanning(@NotNull Context context) {
        int i = f + 25;
        c = i % 128;
        int i2 = i % 2;
        e.a(context);
        if (i2 != 0) {
            int i3 = 93 / 0;
        }
        c = (f + 57) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0029
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void k(int r5, byte r6, byte r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 2
            int r7 = 99 - r7
            int r6 = r6 * 4
            int r0 = 38 - r6
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.n.$$a
            int r5 = r5 * 4
            int r5 = 3 - r5
            byte[] r0 = new byte[r0]
            int r6 = 37 - r6
            r2 = 0
            if (r1 != 0) goto L19
            r4 = r7
            r3 = r2
            r7 = r6
            goto L2d
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r7
            int r5 = r5 + 1
            r0[r3] = r4
            if (r3 != r6) goto L29
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L29:
            int r3 = r3 + 1
            r4 = r1[r5]
        L2d:
            int r7 = r7 + r4
            int r7 = r7 + (-5)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.n.k(int, byte, byte, java.lang.Object[]):void");
    }

    private final void startAsForeground(Notification notification) {
        f = (c + 5) % 128;
        if (Build.VERSION.SDK_INT < 34) {
            startForeground(FOREGROUND_NOTIFICATION_ID, notification);
        } else {
            f = (c + 21) % 128;
            startForeground(FOREGROUND_NOTIFICATION_ID, notification, 16);
        }
    }

    private final void stopForegroundWithLog(String str, Intent intent) {
        f = (c + 85) % 128;
        logger.debug(str);
        getCrashTracker().e(str, intent);
        stopForeground(1);
        this.notification = null;
        c = (f + 33) % 128;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        f = (c + 63) % 128;
        super.attachBaseContext(context);
        f = (c + 45) % 128;
    }

    @NotNull
    public com.assaabloy.mobilekeys.api.ble.b.d createBluetoothManager$mobilekeys_android_sdk_release(@NotNull ScanConfiguration scanConfiguration, @NotNull com.assaabloy.mobilekeys.api.internal.e.c cVar) {
        Intrinsics.checkNotNullParameter(scanConfiguration, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.ble.b.d dVar = new com.assaabloy.mobilekeys.api.ble.b.d(applicationContext, scanConfiguration, cVar, getMobileKeysApi());
        f = (c + 65) % 128;
        return dVar;
    }

    @NotNull
    protected MobileKeys getMobileKeysApi() {
        f = (c + 73) % 128;
        MobileKeys mobileKeys = MobileKeysApi.getInstance().getMobileKeys();
        Intrinsics.checkNotNullExpressionValue(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        c = (f + 19) % 128;
        return mobileKeys;
    }

    @Nullable
    protected final Notification getNotification() {
        int i = (c + 45) % 128;
        f = i;
        Notification notification = this.notification;
        c = (i + 75) % 128;
        return notification;
    }

    @NotNull
    protected ScanConfiguration getScanConfiguration() {
        c = (f + 43) % 128;
        ScanConfiguration scanConfiguration = e.d().getScanConfiguration();
        Intrinsics.checkNotNullExpressionValue(scanConfiguration, ResidentOffersDataFactory.EMPTY_STRING);
        f = (c + 103) % 128;
        return scanConfiguration;
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@NotNull Intent intent) throws Throwable {
        f = (c + 77) % 128;
        Intrinsics.checkNotNullParameter(intent, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = logger;
        Object[] objArr = new Object[1];
        h((ViewConfiguration.getLongPressTimeout() >> 16) + 481405922, "\u0000\u0000\u0000\u0000", "ᒨ鉇秥\udfabᚑ끇ᨻ䒗䌊年だ䔅녜䅎솖䐤睂Ꭼ歓ḭ䶋幮ܠ\uf82e鄞瞩ꒃﻄ콓鈪讖鈘ￃ敢䑂쐛깁", (char) ((-16777216) - Color.rgb(0, 0, 0)), "\ue276놫ꨜ菛", objArr);
        log4KeysLogger.error(((String) objArr[0]).intern());
        f = (c + 87) % 128;
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        c = (f + 85) % 128;
        super.onCreate();
        i crashTracker = getCrashTracker();
        Object[] objArr = new Object[1];
        h(1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), "\u0000\u0000\u0000\u0000", "褑뎷愑謅咵ﭦ婫蠹", (char) (ViewConfiguration.getWindowTouchSlop() >> 8), "眅᳟\ua8de렼", objArr);
        i.e.e(crashTracker, ((String) objArr[0]).intern());
        Log4KeysLogger log4KeysLogger = logger;
        Object[] objArr2 = new Object[1];
        h((-1056148142) - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), "\u0000\u0000\u0000\u0000", "崓瘸훪ྩ₲ܡ㝌䰳홉ᔿ墀\ue051\u0a00藁℩", (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 15476), "剝\u0c75瓁\ud83c", objArr2);
        log4KeysLogger.info(((String) objArr2[0]).intern());
        int i = c + 63;
        f = i % 128;
        if (i % 2 == 0) {
            int i2 = 11 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0079, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x007a, code lost:
    
        com.assaabloy.mobilekeys.api.ble.b.n.f = (com.assaabloy.mobilekeys.api.ble.b.n.c + 7) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0082, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x003f, code lost:
    
        if (r0 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x006d, code lost:
    
        if (r0 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x006f, code lost:
    
        com.assaabloy.mobilekeys.api.ble.b.d.e(r0, null, false, new com.assaabloy.mobilekeys.api.ble.b.n.a(r11), 3);
     */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDestroy() {
        /*
            r11 = this;
            int r0 = com.assaabloy.mobilekeys.api.ble.b.n.f
            int r0 = r0 + 25
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.ble.b.n.c = r1
            int r0 = r0 % 2
            r1 = 40289(0x9d61, float:5.6457E-41)
            r2 = 1
            r3 = 0
            r4 = 0
            if (r0 == 0) goto L42
            super.onDestroy()
            com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger r0 = com.assaabloy.mobilekeys.api.ble.b.n.logger
            int r5 = android.view.View.combineMeasuredStates(r2, r4)
            r6 = 1073741824(0x40000000, float:2.0)
            float r3 = android.graphics.PointF.length(r6, r3)
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            int r1 = r1 >> r3
            char r8 = (char) r1
            java.lang.Object[] r10 = new java.lang.Object[r2]
            java.lang.String r6 = "\u0000\u0000\u0000\u0000"
            java.lang.String r7 = "웁堸釰嵾\udea4\udda4⏢싗҄泋멫\udfcc郟䒉\ue4af\u09bb夂䪋ۅ䓻ᅼ\ud946\uf814ꩶ㮲꽯팻狲"
            java.lang.String r9 = "ᴡ㶋憆➝"
            h(r5, r6, r7, r8, r9, r10)
            r1 = r10[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            r0.info(r1)
            com.assaabloy.mobilekeys.api.ble.b.d r0 = r11.bluetoothManager
            if (r0 == 0) goto L7a
            goto L6f
        L42:
            super.onDestroy()
            com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger r0 = com.assaabloy.mobilekeys.api.ble.b.n.logger
            int r5 = android.view.View.combineMeasuredStates(r4, r4)
            float r6 = android.graphics.PointF.length(r3, r3)
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            int r1 = r1 - r3
            char r8 = (char) r1
            java.lang.Object[] r10 = new java.lang.Object[r2]
            java.lang.String r6 = "\u0000\u0000\u0000\u0000"
            java.lang.String r7 = "웁堸釰嵾\udea4\udda4⏢싗҄泋멫\udfcc郟䒉\ue4af\u09bb夂䪋ۅ䓻ᅼ\ud946\uf814ꩶ㮲꽯팻狲"
            java.lang.String r9 = "ᴡ㶋憆➝"
            h(r5, r6, r7, r8, r9, r10)
            r1 = r10[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            r0.info(r1)
            com.assaabloy.mobilekeys.api.ble.b.d r0 = r11.bluetoothManager
            if (r0 == 0) goto L7a
        L6f:
            com.assaabloy.mobilekeys.api.ble.b.n$a r1 = new com.assaabloy.mobilekeys.api.ble.b.n$a
            r1.<init>()
            r11 = 3
            r2 = 0
            com.assaabloy.mobilekeys.api.ble.b.d.e(r0, r2, r4, r1, r11)
            return
        L7a:
            int r11 = com.assaabloy.mobilekeys.api.ble.b.n.c
            int r11 = r11 + 7
            int r11 = r11 % 128
            com.assaabloy.mobilekeys.api.ble.b.n.f = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.n.onDestroy():void");
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i, int i2) throws Throwable {
        int i3;
        c = (f + 123) % 128;
        Log4KeysLogger log4KeysLogger = logger;
        Object[] objArr = new Object[1];
        i(true, "\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001", new int[]{0, 37, 0, 0}, objArr);
        log4KeysLogger.info(((String) objArr[0]).intern(), intent);
        i crashTracker = getCrashTracker();
        Object[] objArr2 = new Object[1];
        h((-823464786) - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "\u0000\u0000\u0000\u0000", "ힰý㴊佲娕ꇤ\uf4c6", (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), "꺾\ueaec嫎씣", objArr2);
        crashTracker.e(((String) objArr2[0]).intern(), intent);
        if (intent != null) {
            f = (c + 59) % 128;
            Notification notification = (Notification) intent.getParcelableExtra(FOREGROUND_NOTIFICATION);
            if (notification != null) {
                Object[] objArr3 = new Object[1];
                h(View.MeasureSpec.makeMeasureSpec(0, 0), "\u0000\u0000\u0000\u0000", "翷㵖\uf644\u0c65\udba4巽쳽萄靭ی郞\ue990\uec90珊钼䕙\uf13a홂䑜Ꮻ礓짼蜅\udba0侗횥\ue74a旈\udc70⽓", (char) (47814 - ExpandableListView.getPackedPositionChild(0L)), "｝鋂잿冺", objArr3);
                log4KeysLogger.debug(((String) objArr3[0]).intern());
                this.notification = notification;
                i crashTracker2 = getCrashTracker();
                Object[] objArr4 = new Object[1];
                h(ViewConfiguration.getMaximumFlingVelocity() >> 16, "\u0000\u0000\u0000\u0000", "呷\u17ed邢楸殤呟㍀\u0fdc\ue3b2焕⦬瘅钋꼿⁄詯∄輽\ue827䪥冬䤳嵝宜聅㥳緶\ud913\uaaf8ꙁ", (char) (ExpandableListView.getPackedPositionType(0L) + 34782), "圖谡\ude6e\uf687", objArr4);
                crashTracker2.e(((String) objArr4[0]).intern(), intent);
                startAsForeground(notification);
                i3 = c + 105;
            } else if (intent.hasExtra(EXPLICIT_INTENT_KEY)) {
                if (this.notification != null) {
                    Object[] objArr5 = new Object[1];
                    i(true, "\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000", new int[]{37, 32, 0, 0}, objArr5);
                    log4KeysLogger.debug(((String) objArr5[0]).intern());
                }
                Object[] objArr6 = new Object[1];
                h(5828419 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "\u0000\u0000\u0000\u0000", "갟迲\ue3d3鲟\uf27a붦ㄏ", (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), "䎭壯爀姄", objArr6);
                stopForegroundWithLog(((String) objArr6[0]).intern(), intent);
            } else if (this.notification != null) {
                Object[] objArr7 = new Object[1];
                i(false, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001", new int[]{69, 29, 0, 2}, objArr7);
                log4KeysLogger.debug(((String) objArr7[0]).intern());
                i crashTracker3 = getCrashTracker();
                Object[] objArr8 = new Object[1];
                i(true, "\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001", new int[]{98, 30, 45, 0}, objArr8);
                crashTracker3.e(((String) objArr8[0]).intern(), intent);
                Notification notification2 = this.notification;
                Intrinsics.checkNotNull(notification2);
                startAsForeground(notification2);
            } else {
                Object[] objArr9 = new Object[1];
                h(553034184 - KeyEvent.normalizeMetaState(0), "\u0000\u0000\u0000\u0000", "ᕁ\uf25e䘿倥蕨떫ￂ횓㎵\udb3b싸\ue11e濽툍哛\ude9cᦅ狥\ue74e痭靧葧᷑憆逌䘯\u0cd9ꊭ\ueb2dᣵ颪", (char) (6052 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), "접\uf6a1ꐠ漗", objArr9);
                stopForegroundWithLog(((String) objArr9[0]).intern(), intent);
                i3 = c + 65;
            }
            f = i3 % 128;
        } else {
            Object[] objArr10 = new Object[1];
            h(Color.argb(0, 0, 0, 0) - 1348396608, "\u0000\u0000\u0000\u0000", "≼㶗뱞䋬즩뒒遷薳\ueab9３꿛篓䞹粞頯偣檱쌝굌㦿㰪뛦畯㠞ꞯ哯Ῠ", (char) ((ViewConfiguration.getTapTimeout() >> 16) + 6700), "삢ꄙⲯ\udf1a", objArr10);
            stopForegroundWithLog(((String) objArr10[0]).intern(), intent);
        }
        boolean zCompareAndSet = running.compareAndSet(false, true);
        if (!MobileKeysApi.getInstance().isInitialized()) {
            Object[] objArr11 = new Object[1];
            h(ViewConfiguration.getFadingEdgeLength() >> 16, "\u0000\u0000\u0000\u0000", "\uf440뚕훻됸⇨\ueb93謜跾嘜癑䈛嚿镽깆呆뀳쏲\uf89c┆럄鬥뾊挛捷톏梭풛嵪볣疘┻⍄逮⡑뻌镀岞\ue573♹붚\ue300\uf63cẴ旕ଟঽ麟㊔蒾搩✲玖뾮硋\uda61ŭ\u191f糼\ue376⨖锝䖌ﭩ葧䋍\u0c3a薽\uf796烨ｰ饫鏼攼ᔃ噉룛═䦦ꡧﮤ埸ꬎ諺짏㚎\udcc7蜦ꬉ\ue5c6닃ᔧ諸", (char) (View.resolveSizeAndState(0, 0, 0) + 17905), "\udd7a\ue6db\uf14d콅", objArr11);
            log4KeysLogger.warn(((String) objArr11[0]).intern());
            i crashTracker4 = getCrashTracker();
            Object[] objArr12 = new Object[1];
            i(true, "\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001", new int[]{128, 13, 0, 0}, objArr12);
            crashTracker4.e(((String) objArr12[0]).intern(), intent);
            stopSelf();
        } else if (!BleSupportHelper.hasBlePermission(this, getScanConfiguration().bluetoothMode())) {
            Object[] objArr13 = new Object[1];
            i(true, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000", new int[]{141, 52, 0, 0}, objArr13);
            log4KeysLogger.warn(((String) objArr13[0]).intern());
            i crashTracker5 = getCrashTracker();
            Object[] objArr14 = new Object[1];
            h(View.resolveSizeAndState(0, 0, 0) + 1187129075, "\u0000\u0000\u0000\u0000", "쏚ᵤ渃꒧苌\uef69栩婥湱⮕\ude51◫절虶溻웷\udcf8", (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 24489), "\uf346숦ꥆ\ue55f", objArr14);
            crashTracker5.e(((String) objArr14[0]).intern(), intent);
            stopSelf();
        } else if (!BleSupportHelper.supportsBle(this)) {
            f = (c + 15) % 128;
            Object[] objArr15 = new Object[1];
            h(ViewConfiguration.getDoubleTapTimeout() >> 16, "\u0000\u0000\u0000\u0000", "鳒纞덮\uefca뱔\uea6c毾辙\uffe7辰링㍩謦\uda78о뉗㖅箥납\udf0b\uf3e0ᕓ惨⮬䡣\uefab⤾䟤믍㋲\uf623䈕똢疔鿯畦龀蠕˔\ue5fe睯㝩\uf808⋚瑖틧", (char) Color.blue(0), "\ufddd॔똦돃", objArr15);
            log4KeysLogger.warn(((String) objArr15[0]).intern());
            i crashTracker6 = getCrashTracker();
            Object[] objArr16 = new Object[1];
            i(false, "\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001", new int[]{193, 14, 0, 8}, objArr16);
            crashTracker6.e(((String) objArr16[0]).intern(), intent);
            stopSelf();
        } else if (zCompareAndSet) {
            i crashTracker7 = getCrashTracker();
            Object[] objArr17 = new Object[1];
            i(true, "\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001", new int[]{207, 10, 52, 8}, objArr17);
            crashTracker7.e(((String) objArr17[0]).intern(), intent);
            Object[] objArr18 = new Object[1];
            h(63479520 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), "\u0000\u0000\u0000\u0000", "\udb74懯롳ų霳䒦扄퀍\uec95", (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "\ue0a8좞㜃뻊", objArr18);
            com.assaabloy.mobilekeys.api.internal.e.h hVar = (com.assaabloy.mobilekeys.api.internal.e.h) com.assaabloy.mobilekeys.api.internal.e.c.b(415056525, new Object[]{((String) objArr18[0]).intern()}, -415056525, Process.myTid(), (int) Process.getElapsedCpuTime(), Process.myTid(), Thread.currentThread().getPriority());
            Intrinsics.checkNotNull(hVar, ResidentOffersDataFactory.EMPTY_STRING);
            com.assaabloy.mobilekeys.api.internal.e.c cVar = (com.assaabloy.mobilekeys.api.internal.e.c) hVar;
            this.workThread = cVar;
            com.assaabloy.mobilekeys.api.ble.b.d dVarCreateBluetoothManager$mobilekeys_android_sdk_release = createBluetoothManager$mobilekeys_android_sdk_release(getScanConfiguration(), cVar);
            dVarCreateBluetoothManager$mobilekeys_android_sdk_release.a();
            BluetoothMode bluetoothMode = dVarCreateBluetoothManager$mobilekeys_android_sdk_release.e.bluetoothMode();
            Intrinsics.checkNotNullExpressionValue(bluetoothMode, ResidentOffersDataFactory.EMPTY_STRING);
            dVarCreateBluetoothManager$mobilekeys_android_sdk_release.b(bluetoothMode, true);
            this.bluetoothManager = dVarCreateBluetoothManager$mobilekeys_android_sdk_release;
        }
        i crashTracker8 = getCrashTracker();
        Object[] objArr19 = new Object[1];
        i(true, "\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001", new int[]{217, 12, 188, 0}, objArr19);
        crashTracker8.e(((String) objArr19[0]).intern(), intent);
        return 3;
    }

    protected final void setNotification(@Nullable Notification notification) {
        int i = c + 83;
        f = i % 128;
        int i2 = i % 2;
        this.notification = notification;
        if (i2 == 0) {
            throw null;
        }
    }
}
