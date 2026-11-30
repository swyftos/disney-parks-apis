package com.assaabloy.mobilekeys.api.ble.b.d.d;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.DownloadManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.SearchManager;
import android.app.UiModeManager;
import android.app.job.JobScheduler;
import android.app.usage.NetworkStatsManager;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaRouter;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.os.Vibrator;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.BluetoothStateChangeReceiver;
import com.assaabloy.mobilekeys.api.ble.SessionState;
import com.assaabloy.mobilekeys.api.ble.util.GattErrors;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e.h;
import com.assaabloy.mobilekeys.common.c.e.i;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.k;
import com.e.b.l;
import com.e.b.m;
import com.e.b.n;
import com.e.b.o;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public abstract class b implements com.assaabloy.mobilekeys.api.ble.b.d.c.e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final UUID p;
    private static final int s;
    private static char[] t;
    private static int u;
    private static long v;
    private static int w;
    private static int x;
    private static int y;

    @NotNull
    private final Context a;

    @NotNull
    private final h b;

    @NotNull
    private final Map<UUID, UUID> c;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.d.d.a d;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.a.d e;

    @Nullable
    private BluetoothGatt f;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.a.d.a g;

    @Nullable
    private com.assaabloy.mobilekeys.api.ble.b.c.d.b h;

    @Nullable
    private com.assaabloy.mobilekeys.api.ble.b.a.e i;

    @NotNull
    private final Log4KeysLogger j;
    private int k;

    @Nullable
    private UUID l;

    @Nullable
    private BluetoothGattCharacteristic m;

    @Nullable
    private BluetoothGattCallback n;

    @Nullable
    private BluetoothStateChangeReceiver o;
    private boolean q;

    @NotNull
    private SessionState r;

    static final class a extends Lambda implements Function0<Unit> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int[] b;
        private static int d;
        private static int e;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r5, int r6, byte r7) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.d.b.a.$$a
                int r6 = r6 * 3
                int r6 = r6 + 1
                int r5 = r5 * 4
                int r5 = 4 - r5
                int r7 = r7 + 66
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L14
                r4 = r6
                r3 = r2
                goto L24
            L14:
                r3 = r2
            L15:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r6) goto L22
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L22:
                r4 = r0[r5]
            L24:
                int r5 = r5 + 1
                int r7 = r7 + r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.b.a.$$c(byte, int, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            d = 0;
            e = 1;
            b = new int[]{1522240032, 1601231261, -2083894705, 1314814931, 2820396, -634884654, 1000652173, 424158099, -1869064674, -2073194898, -567568790, -549313311, -1391034748, 2018173416, -1046640371, -152304321, 1219392051, -900909799};
        }

        a() {
            super(0);
        }

        private void b() throws Throwable {
            Log4KeysLogger log4KeysLogger;
            Object obj;
            int i = d + 75;
            e = i % 128;
            if (i % 2 == 0) {
                Object[] objArr = {b.this};
                int iMyTid = Process.myTid();
                log4KeysLogger = (Log4KeysLogger) b.a(-1300193007, (int) Process.getStartElapsedRealtime(), Process.myPid(), 1300193012, (int) SystemClock.elapsedRealtime(), objArr, iMyTid);
                Object[] objArr2 = new Object[1];
                c(new int[]{220684506, 1827289576, -99165057, 312167484, 620655338, 1683413228, 1518483490, 2140398207, 2142233039, 729365514, 1365654315, 2014111091, 1791140807, -1205634756, 985031712, -448797590, 867239267, 1161488391, 860015834, -2084135589, -738686818, -1704359248, 2104581964, -1977179416, -618296914, -820244870, 1168497594, -48816339, -11461046, 1669379115}, (Process.myTid() << 113) * 111, objArr2);
                obj = objArr2[0];
            } else {
                Object[] objArr3 = {b.this};
                int iMyTid2 = Process.myTid();
                log4KeysLogger = (Log4KeysLogger) b.a(-1300193007, (int) Process.getStartElapsedRealtime(), Process.myPid(), 1300193012, (int) SystemClock.elapsedRealtime(), objArr3, iMyTid2);
                Object[] objArr4 = new Object[1];
                c(new int[]{220684506, 1827289576, -99165057, 312167484, 620655338, 1683413228, 1518483490, 2140398207, 2142233039, 729365514, 1365654315, 2014111091, 1791140807, -1205634756, 985031712, -448797590, 867239267, 1161488391, 860015834, -2084135589, -738686818, -1704359248, 2104581964, -1977179416, -618296914, -820244870, 1168497594, -48816339, -11461046, 1669379115}, 57 - (Process.myTid() >> 22), objArr4);
                obj = objArr4[0];
            }
            log4KeysLogger.debug(((String) obj).intern());
            int i2 = d + 123;
            e = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 27 / 0;
            }
        }

        private static void c(int[] iArr, int i, Object[] objArr) throws Throwable {
            long j;
            int length;
            int[] iArr2;
            int i2;
            int length2;
            int[] iArr3;
            int i3;
            n nVar = new n();
            char[] cArr = new char[4];
            int i4 = 2;
            char[] cArr2 = new char[iArr.length * 2];
            int[] iArr4 = b;
            Class cls = Integer.TYPE;
            int i5 = 16;
            int i10 = 0;
            if (iArr4 != null) {
                int i11 = $11 + 101;
                j = 0;
                $10 = i11 % 128;
                if (i11 % 2 != 0) {
                    length2 = iArr4.length;
                    iArr3 = new int[length2];
                    i3 = 1;
                } else {
                    length2 = iArr4.length;
                    iArr3 = new int[length2];
                    i3 = 0;
                }
                while (i3 < length2) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr4[i3])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE == null) {
                            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 2217;
                            int i12 = (ExpandableListView.getPackedPositionForGroup(i10) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i10) == 0L ? 0 : -1)) + 20;
                            char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                            byte b2 = $$a[i10];
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, i12, scrollBarFadeDuration, -1131886286, false, $$c(b2, b3, (byte) (b3 + 2)), new Class[]{cls});
                        }
                        iArr3[i3] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i3++;
                        $11 = ($10 + 113) % 128;
                        i4 = i4;
                        i5 = i5;
                        i10 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                iArr4 = iArr3;
            } else {
                j = 0;
            }
            int i13 = i4;
            int i14 = i5;
            int length3 = iArr4.length;
            int[] iArr5 = new int[length3];
            int[] iArr6 = b;
            float f = 0.0f;
            if (iArr6 != null) {
                int i15 = $10 + 5;
                $11 = i15 % 128;
                if (i15 % 2 == 0) {
                    length = iArr6.length;
                    iArr2 = new int[length];
                    i2 = 1;
                } else {
                    length = iArr6.length;
                    iArr2 = new int[length];
                    i2 = 0;
                }
                while (i2 < length) {
                    $11 = ($10 + 11) % 128;
                    Object[] objArr3 = {Integer.valueOf(iArr6[i2])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE2 == null) {
                        int deadChar = KeyEvent.getDeadChar(0, 0) + 2217;
                        int i16 = 20 - (TypedValue.complexToFraction(0, f, f) > f ? 1 : (TypedValue.complexToFraction(0, f, f) == f ? 0 : -1));
                        char c = (char) (1 - (AudioTrack.getMaxVolume() > f ? 1 : (AudioTrack.getMaxVolume() == f ? 0 : -1)));
                        byte b4 = $$a[0];
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, i16, c, -1131886286, false, $$c(b4, b5, (byte) (b5 + 2)), new Class[]{cls});
                    }
                    iArr2[i2] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i2++;
                    f = f;
                    cArr = cArr;
                }
                iArr6 = iArr2;
            }
            char[] cArr3 = cArr;
            float f2 = f;
            System.arraycopy(iArr6, 0, iArr5, 0, length3);
            nVar.d = 0;
            while (true) {
                int i17 = nVar.d;
                if (i17 >= iArr.length) {
                    objArr[0] = new String(cArr2, 0, i);
                    return;
                }
                $11 = ($10 + 89) % 128;
                int i18 = iArr[i17];
                char c2 = (char) (i18 >> 16);
                cArr3[0] = c2;
                char c3 = (char) i18;
                cArr3[1] = c3;
                char c4 = (char) (iArr[i17 + 1] >> 16);
                cArr3[i13] = c4;
                char c5 = (char) iArr[i17 + 1];
                cArr3[3] = c5;
                nVar.e = (c2 << 16) + c3;
                nVar.b = (c4 << 16) + c5;
                n.a(iArr5);
                int i19 = 0;
                while (i19 < i14) {
                    int i20 = nVar.e ^ iArr5[i19];
                    nVar.e = i20;
                    int iD = n.d(i20);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = nVar;
                    objArr4[i13] = nVar;
                    objArr4[1] = Integer.valueOf(iD);
                    objArr4[0] = nVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE3 == null) {
                        int iRed = Color.red(0) + 1199;
                        int i21 = 19 - (ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1));
                        char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        byte b10 = $$a[0];
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iRed, i21, cKeyCodeFromString, -1545368315, false, $$c(b10, b11, b11), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i19++;
                    i14 = 16;
                }
                int i22 = nVar.e;
                int i23 = nVar.b;
                nVar.e = i23;
                nVar.b = i22;
                int i24 = i22 ^ iArr5[16];
                nVar.b = i24;
                int i25 = i23 ^ iArr5[17];
                nVar.e = i25;
                cArr3[0] = (char) (i25 >>> 16);
                cArr3[1] = (char) i25;
                cArr3[i13] = (char) (i24 >>> 16);
                cArr3[3] = (char) i24;
                n.a(iArr5);
                int i26 = nVar.d;
                cArr2[i26 * 2] = cArr3[0];
                cArr2[(i26 * 2) + 1] = cArr3[1];
                cArr2[(i26 * 2) + 2] = cArr3[i13];
                cArr2[(i26 * 2) + 3] = cArr3[3];
                int i27 = i13;
                Object[] objArr5 = new Object[i27];
                objArr5[1] = nVar;
                objArr5[0] = nVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                if (objE4 == null) {
                    int trimmedLength = 1199 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    int packedPositionType = ExpandableListView.getPackedPositionType(j) + 18;
                    i14 = 16;
                    char longPressTimeout2 = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                    byte b12 = $$a[0];
                    byte b13 = b12;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength, packedPositionType, longPressTimeout2, -898472669, false, $$c(b12, b13, (byte) (b13 + 1)), new Class[]{Object.class, Object.class});
                } else {
                    i14 = 16;
                }
                ((Method) objE4).invoke(null, objArr5);
                i13 = i27;
            }
        }

        static void init$0() {
            $$a = new byte[]{0, -12, -24, SeosApduFactory.INS_PUT_DATA};
            $$b = 104;
        }

        public final /* synthetic */ Object invoke() throws Throwable {
            int i = d + 105;
            e = i % 128;
            int i2 = i % 2;
            b();
            Unit unit = Unit.INSTANCE;
            if (i2 == 0) {
                throw null;
            }
            int i3 = d + 119;
            e = i3 % 128;
            if (i3 % 2 != 0) {
                return unit;
            }
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.b.d.d.b$b, reason: collision with other inner class name */
    public static final class C0094b {
        private C0094b() {
        }

        public /* synthetic */ C0094b(byte b) {
            this();
        }
    }

    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<String, Object> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char b;
        private static char c;
        private static char d;
        private static char[] e;
        private static byte[] f;
        private static int g;
        private static char h;
        private static int i;
        private static int j;
        private static int k;
        private static short[] m;
        private static int n;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(byte r5, int r6, int r7) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.d.b.c.$$c
                int r7 = r7 * 3
                int r1 = 1 - r7
                int r6 = 114 - r6
                int r5 = r5 * 4
                int r5 = r5 + 4
                byte[] r1 = new byte[r1]
                r2 = 0
                int r7 = 0 - r7
                if (r0 != 0) goto L17
                r4 = r5
                r6 = r7
                r3 = r2
                goto L27
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r6
                r1[r3] = r4
                if (r3 != r7) goto L23
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L23:
                r4 = r0[r5]
                int r3 = r3 + 1
            L27:
                int r5 = r5 + 1
                int r6 = r6 + r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.b.c.$$e(byte, int, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            k = 0;
            n = 1;
            a();
            e = new char[]{49166, 62960, 62951, 62967, 49167, 49165, 49160, 62947, 62964, 62908, 62912, 49164, 62935, 62962, 62961, 49152, 62968, 62974, 62975, 62924, 62965, 62972, 62948, 62944, 62954, 49153, 62949, 62933, 62973, 62970, 62966, 62945, 49162, 49163, 62950, 62928};
            c = (char) 49167;
            a = (char) 6749;
            d = (char) 27981;
            b = (char) 14231;
            h = (char) 11456;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public c(Object obj) throws Throwable {
            Object[] objArr = new Object[1];
            l((ViewConfiguration.getEdgeSlop() >> 16) + 2123086521, (short) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getKeyRepeatDelay() >> 16) - 1395499089, (byte) (KeyEvent.getDeadChar(0, 0) - 52), (-71) - View.combineMeasuredStates(0, 0), objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            o((byte) (118 - KeyEvent.normalizeMetaState(0)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 16, "\u0006 \u0004\b\u001d\u0012\u0000 \u0010\u000b\u001f \u001b\u0018\u0000\u001f", objArr2);
            String strIntern = ((String) objArr2[0]).intern();
            Object[] objArr3 = new Object[1];
            p("\ue23d矽꽕ꄟ펎畃攘乊헐䗼\ue4f8淆嵻筞ᶘꌼ⃢䋵꾜㛫⪝淔厖뇀홺⭛隤ᦡᰤ앞콤ࠕᏕ\ude2b㐨ᳳ\ue03a鑆\ue8b4\uf63c㕂⽀㪪馘Ꮥ\ude2b렷䦳밚蟎괈Ƃ콉ᦥ", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 54, objArr3);
            super(1, obj, cls, strIntern, ((String) objArr3[0]).intern(), 0);
        }

        static void a() {
            j = -851890837;
            g = 1280141426;
            i = 526436510;
            f = new byte[]{28, -13, 17, SeosApduFactory.INS_FS_OPS, 31, -52, -11, 90, SeosApduFactory.INS_FS_OPS, -23, 17, SeosApduFactory.INS_FS_OPS, 31, -20, -43, 42, 27, 26, 29, -18, 22, SeosApduFactory.INS_REMOVE, 44};
        }

        private Object b(@NotNull String str) {
            int i2 = k + 7;
            n = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
                return ((Context) ((CallableReference) this).receiver).getSystemService(str);
            }
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            Object systemService = ((Context) ((CallableReference) this).receiver).getSystemService(str);
            int i3 = 51 / 0;
            return systemService;
        }

        static void init$0() {
            $$a = new byte[]{40, 109, 44, -70};
            $$b = 208;
        }

        static void init$1() {
            $$c = new byte[]{60, -2, 33, -93};
            $$d = 229;
        }

        private static void l(int i2, short s, int i3, byte b2, int i4, Object[] objArr) throws Throwable {
            int i5;
            long j2;
            long j3;
            int i10;
            int i11;
            l lVar = new l();
            StringBuilder sb = new StringBuilder();
            try {
                int i12 = 1;
                Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(g)};
                int i13 = 0;
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    byte b3 = (byte) 0;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1142, (ViewConfiguration.getScrollBarSize() >> 8) + 19, (char) Color.argb(0, 0, 0, 0), -1683136635, false, $$e(b3, (byte) (b3 | 14), b3), new Class[]{cls, cls});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                int i14 = iIntValue == -1 ? 1 : 0;
                if (i14 != 0) {
                    byte[] bArr = f;
                    if (bArr != null) {
                        int length = bArr.length;
                        j2 = 0;
                        byte[] bArr2 = new byte[length];
                        int i15 = 0;
                        while (i15 < length) {
                            Object[] objArr3 = {Integer.valueOf(bArr[i15])};
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE2 == null) {
                                byte b4 = (byte) i13;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Color.red(i13) + 1348, AndroidCharacter.getMirror('0') - 29, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i13, i13) + 40575), 174696306, false, $$e(b4, (byte) (b4 | 13), b4), new Class[]{cls});
                            }
                            bArr2[i15] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                            i15++;
                            i12 = i12;
                            i13 = i13;
                        }
                        bArr = bArr2;
                    } else {
                        j2 = 0;
                    }
                    i5 = i12;
                    int i16 = i13;
                    j3 = -4629929882874451924L;
                    if (bArr != null) {
                        byte[] bArr3 = f;
                        Object[] objArr4 = new Object[2];
                        objArr4[i5] = Integer.valueOf(j);
                        objArr4[i16] = Integer.valueOf(i2);
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                        if (objE3 == null) {
                            byte b5 = (byte) i16;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1143 - (Process.getElapsedCpuTime() > j2 ? 1 : (Process.getElapsedCpuTime() == j2 ? 0 : -1)), Drawable.resolveOpacity(i16, i16) + 19, (char) ExpandableListView.getPackedPositionType(j2), -1683136635, false, $$e(b5, (byte) (b5 | 14), b5), new Class[]{cls, cls});
                        }
                        iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) g) ^ (-4629929882874451924L))));
                    } else {
                        iIntValue = (short) (((short) (((long) m[i2 + ((int) (((long) j) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) g) ^ (-4629929882874451924L))));
                    }
                } else {
                    i5 = 1;
                    j2 = 0;
                    j3 = -4629929882874451924L;
                }
                if (iIntValue > 0) {
                    lVar.c = ((i2 + iIntValue) - 2) + ((int) (((long) j) ^ j3)) + i14;
                    int i17 = i;
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = sb;
                    objArr5[2] = Integer.valueOf(i17);
                    objArr5[i5] = Integer.valueOf(i3);
                    objArr5[0] = lVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                    if (objE4 == null) {
                        byte b10 = (byte) 0;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2158 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 20, (char) (9701 - (ViewConfiguration.getZoomControlsTimeout() > j2 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j2 ? 0 : -1))), 936435359, false, $$e(b10, (byte) (b10 | 16), b10), new Class[]{Object.class, cls, cls, Object.class});
                    }
                    ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                    lVar.a = lVar.b;
                    byte[] bArr4 = f;
                    if (bArr4 != null) {
                        int length2 = bArr4.length;
                        byte[] bArr5 = new byte[length2];
                        for (int i18 = 0; i18 < length2; i18++) {
                            bArr5[i18] = (byte) (((long) bArr4[i18]) ^ j3);
                        }
                        bArr4 = bArr5;
                    }
                    if (bArr4 != null) {
                        i11 = i5;
                        i10 = i11;
                    } else {
                        i10 = i5;
                        i11 = 0;
                    }
                    while (true) {
                        lVar.e = i10;
                        if (lVar.e >= iIntValue) {
                            break;
                        }
                        if (i11 != 0) {
                            byte[] bArr6 = f;
                            int i19 = lVar.c;
                            lVar.c = i19 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i19]) ^ j3)) + s)) ^ b2));
                        } else {
                            short[] sArr = m;
                            int i20 = lVar.c;
                            lVar.c = i20 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i20]) ^ j3)) + s)) ^ b2));
                        }
                        sb.append(lVar.b);
                        lVar.a = lVar.b;
                        i10 = lVar.e + 1;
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

        private static void o(byte b2, int i2, String str, Object[] objArr) throws Throwable {
            char[] charArray;
            int i3;
            char c2;
            int i4 = $10;
            $11 = (i4 + 77) % 128;
            char c3 = 5;
            char c4 = 2;
            if (str != null) {
                int i5 = i4 + 5;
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
            f fVar = new f();
            char[] cArr2 = e;
            Class cls = Integer.TYPE;
            int i10 = -725354824;
            if (cArr2 != null) {
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                int i11 = 0;
                while (i11 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i11])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                        if (objE == null) {
                            byte b3 = (byte) 0;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.green(0) + 2118, Color.blue(0) + 20, (char) (15337 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), 1923600289, false, $$e(b3, (byte) (b3 | 44), b3), new Class[]{cls});
                        }
                        cArr3[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i11++;
                        i10 = i10;
                        c3 = c3;
                        c4 = c4;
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
            char c5 = c3;
            char c10 = c4;
            int i12 = i10;
            Object[] objArr3 = {Integer.valueOf(c)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i12);
            if (objE2 == null) {
                byte b4 = (byte) 0;
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - View.MeasureSpec.getMode(0), 19 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 15337), 1923600289, false, $$e(b4, (byte) (b4 | 44), b4), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
            char[] cArr4 = new char[i2];
            if (i2 % 2 != 0) {
                i3 = i2 - 1;
                cArr4[i3] = (char) (cArr[i3] - b2);
                $10 = ($11 + 121) % 128;
            } else {
                i3 = i2;
            }
            char c11 = 1;
            if (i3 > 1) {
                fVar.a = 0;
                while (true) {
                    int i13 = fVar.a;
                    if (i13 >= i3) {
                        break;
                    }
                    char c12 = cArr[i13];
                    fVar.c = c12;
                    char c13 = cArr[i13 + 1];
                    fVar.d = c13;
                    if (c12 == c13) {
                        $10 = ($11 + 27) % 128;
                        cArr4[i13] = (char) (c12 - b2);
                        cArr4[i13 + 1] = (char) (c13 - b2);
                        c2 = c11;
                    } else {
                        Object[] objArr4 = new Object[13];
                        objArr4[12] = fVar;
                        objArr4[11] = Integer.valueOf(cCharValue);
                        objArr4[10] = fVar;
                        objArr4[9] = fVar;
                        objArr4[8] = Integer.valueOf(cCharValue);
                        objArr4[7] = fVar;
                        objArr4[6] = fVar;
                        objArr4[c5] = Integer.valueOf(cCharValue);
                        objArr4[4] = fVar;
                        objArr4[3] = fVar;
                        objArr4[c10] = Integer.valueOf(cCharValue);
                        objArr4[c11] = fVar;
                        objArr4[0] = fVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                        c2 = c11;
                        if (objE3 == null) {
                            int maxKeyCode = 2386 - (KeyEvent.getMaxKeyCode() >> 16);
                            int iNormalizeMetaState = 17 - KeyEvent.normalizeMetaState(0);
                            char cIndexOf = (char) (4678 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'));
                            Class cls2 = Integer.TYPE;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, iNormalizeMetaState, cIndexOf, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        int i14 = fVar.j;
                        if (iIntValue == i14) {
                            $11 = ($10 + 57) % 128;
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = fVar;
                            objArr5[9] = Integer.valueOf(cCharValue);
                            objArr5[8] = fVar;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[c5] = fVar;
                            objArr5[4] = fVar;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[c10] = Integer.valueOf(cCharValue);
                            objArr5[c2] = fVar;
                            objArr5[0] = fVar;
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                            if (objE4 == null) {
                                int absoluteGravity = 1199 - Gravity.getAbsoluteGravity(0, 0);
                                int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                                char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                byte b5 = (byte) 0;
                                String str$$e = $$e(b5, (byte) (b5 | 45), b5);
                                Class cls3 = Integer.TYPE;
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, iIndexOf, cLastIndexOf, -1162113200, false, str$$e, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                            int i15 = (fVar.e * cCharValue) + fVar.j;
                            int i16 = fVar.a;
                            cArr4[i16] = cArr2[iIntValue2];
                            cArr4[i16 + 1] = cArr2[i15];
                        } else {
                            int i17 = fVar.b;
                            int i18 = fVar.e;
                            if (i17 == i18) {
                                int i19 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i19;
                                int i20 = ((i14 + cCharValue) - 1) % cCharValue;
                                fVar.j = i20;
                                int i21 = (i18 * cCharValue) + i20;
                                int i22 = fVar.a;
                                cArr4[i22] = cArr2[(i17 * cCharValue) + i19];
                                cArr4[i22 + 1] = cArr2[i21];
                            } else {
                                int i23 = (i17 * cCharValue) + i14;
                                int i24 = (i18 * cCharValue) + fVar.h;
                                int i25 = fVar.a;
                                cArr4[i25] = cArr2[i23];
                                cArr4[i25 + 1] = cArr2[i24];
                                $11 = ($10 + 47) % 128;
                            }
                        }
                    }
                    fVar.a += 2;
                    c11 = c2;
                }
            }
            for (int i26 = 0; i26 < i2; i26++) {
                cArr4[i26] = (char) (cArr4[i26] ^ 13722);
            }
            objArr[0] = new String(cArr4);
        }

        private static void p(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray;
            int i3 = $10 + 61;
            $11 = i3 % 128;
            int i4 = 2;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (str != null) {
                charArray = str.toCharArray();
                $11 = ($10 + 99) % 128;
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            k kVar = new k();
            char[] cArr2 = new char[cArr.length];
            int i5 = 0;
            kVar.c = 0;
            char[] cArr3 = new char[2];
            while (true) {
                int i10 = kVar.c;
                if (i10 >= cArr.length) {
                    objArr[0] = new String(cArr2, 0, i2);
                    return;
                }
                int i11 = $10 + 107;
                $11 = i11 % 128;
                int i12 = 58224;
                char c2 = 1;
                if (i11 % i4 == 0) {
                    cArr3[i5] = cArr[i10];
                    cArr3[1] = cArr[i10 >>> 1];
                } else {
                    cArr3[i5] = cArr[i10];
                    cArr3[1] = cArr[i10 + 1];
                }
                int i13 = i5;
                while (i13 < 16) {
                    $10 = ($11 + 121) % 128;
                    char c3 = cArr3[c2];
                    char c4 = cArr3[i5];
                    char c5 = c2;
                    int i14 = (c4 + i12) ^ ((c4 << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                    int i15 = c4 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(h);
                        objArr2[i4] = Integer.valueOf(i15);
                        objArr2[c5] = Integer.valueOf(i14);
                        objArr2[i5] = Integer.valueOf(c3);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b2 = (byte) i5;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarSize() >> 8) + 2001, (ViewConfiguration.getWindowTouchSlop() >> 8) + 19, (char) (36921 - KeyEvent.getDeadChar(i5, i5)), -1173732311, false, $$e(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr3[c5] = cCharValue;
                        char c10 = cArr3[i5];
                        int i16 = (cCharValue + i12) ^ ((cCharValue << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                        int i17 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(d);
                        objArr3[i4] = Integer.valueOf(i17);
                        objArr3[c5] = Integer.valueOf(i16);
                        objArr3[i5] = Integer.valueOf(c10);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        if (objE2 == null) {
                            byte b4 = (byte) i5;
                            byte b5 = b4;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2001 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (ViewConfiguration.getJumpTapTimeout() >> 16) + 19, (char) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 36921), -1173732311, false, $$e(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                        }
                        cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i12 -= 40503;
                        i13++;
                        c2 = c5;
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
                int i18 = i4;
                char c11 = c2;
                int i19 = kVar.c;
                cArr2[i19] = cArr3[0];
                cArr2[i19 + 1] = cArr3[c11];
                i4 = i18;
                Object[] objArr4 = new Object[i4];
                objArr4[c11] = kVar;
                objArr4[0] = kVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSizeAndState(0, 0, 0) + 873, Gravity.getAbsoluteGravity(0, 0) + 16, (char) (52121 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                $10 = ($11 + 35) % 128;
                i5 = 0;
            }
        }

        private static void q(int i2, short s, byte b2, Object[] objArr) {
            int i3 = 99 - (i2 * 4);
            byte[] bArr = $$a;
            int i4 = 3 - (s * 2);
            int i5 = b2 * 4;
            byte[] bArr2 = new byte[i5 + 1];
            int i10 = -1;
            if (bArr == null) {
                i3 = i5 + (-i4);
                i4 = i4;
                bArr = bArr;
                i10 = -1;
            }
            while (true) {
                int i11 = i10 + 1;
                int i12 = i4 + 1;
                bArr2[i11] = (byte) i3;
                if (i11 == i5) {
                    objArr[0] = new String(bArr2, 0);
                    return;
                }
                byte[] bArr3 = bArr;
                i3 += -bArr[i12];
                i4 = i12;
                bArr = bArr3;
                i10 = i11;
            }
        }

        public final /* synthetic */ Object invoke(Object obj) {
            int i2 = n + 55;
            k = i2 % 128;
            int i3 = i2 % 2;
            Object objB = b((String) obj);
            if (i3 != 0) {
                int i4 = 54 / 0;
            }
            return objB;
        }

        /* JADX WARN: Code duplicated, block: B:46:0x03ad  */
        /* JADX WARN: Code duplicated, block: B:47:0x03af A[Catch: Exception -> 0x03ad, TRY_LEAVE, TryCatch #0 {Exception -> 0x03ad, blocks: (B:44:0x0381, B:47:0x03af, B:49:0x03d8, B:51:0x03e0, B:52:0x03e6, B:48:0x03b9), top: B:78:0x0381, inners: #8 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x040b  */
        /* JADX WARN: Code duplicated, block: B:57:0x040d A[Catch: Exception -> 0x040b, TRY_LEAVE, TryCatch #2 {Exception -> 0x040b, blocks: (B:54:0x03e9, B:57:0x040d, B:59:0x0433, B:61:0x043b, B:62:0x0441, B:58:0x0417), top: B:80:0x03e9, inners: #6 }] */
        /* JADX WARN: Code duplicated, block: B:80:0x03e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public static Object[] a(int i2, int i3) throws Throwable {
            Object[] objArr;
            Object[] objArr2;
            String str;
            boolean zEquals;
            boolean zEquals2;
            File file;
            FileReader fileReader;
            BufferedReader bufferedReader;
            File file2;
            FileReader fileReader2;
            BufferedReader bufferedReader2;
            long j2 = 0;
            try {
                Object[] objArr3 = new Object[1];
                o((byte) (14 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 19 - KeyEvent.getDeadChar(0, 0), "#\u001d\u0012\u0000\u0010 㘋㘋\u001f !\u0017㘂㘂\u001f\u0000\u0000 㘌", objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                o((byte) (34 - (ViewConfiguration.getFadingEdgeLength() >> 16)), View.MeasureSpec.getMode(0) + 18, "\u0013\u0010\u001a\u0005\u0018\u001d\t\u001a\u0013!\u0012\u0000\u0010 㘟㘟\u001f ", objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                int i4 = 0;
                while (true) {
                    if (i4 >= 2) {
                        j2 = 0;
                        objArr = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[1]};
                        int i5 = ~(((int) Runtime.getRuntime().freeMemory()) | 167895120);
                        int i10 = i3 + (((167886848 | i5) * (-196)) - 727824028) + ((i5 | 8272) * 196);
                        int i11 = (i10 << 13) ^ i10;
                        int i12 = i11 ^ (i11 >>> 17);
                        ((int[]) objArr[3])[0] = i12 ^ (i12 << 5);
                        break;
                    }
                    String str2 = strArr[i4];
                    Object[] objArr5 = new Object[1];
                    p("홺⭛雪飌겠健縅朙ܘ⮼˺\uf556\uda32爢㷉\ue14e", 17 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr5);
                    Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                    if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                        objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 1}, null, new int[1]};
                        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                        int i13 = ~elapsedCpuTime;
                        j2 = 0;
                        int i14 = i3 + (-601251924) + (((~((-97673373) | elapsedCpuTime)) | (~((-630040073) | i13))) * (-370)) + (((~(elapsedCpuTime | (-630040073))) | (~((-97673373) | i13)) | (-635430557)) * (-370)) + 1113895206;
                        int i15 = (i14 << 13) ^ i14;
                        int i16 = i15 ^ (i15 >>> 17);
                        ((int[]) objArr[3])[0] = i16 ^ (i16 << 5);
                        break;
                    }
                    try {
                        i4++;
                    } catch (Exception unused) {
                    }
                    objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 2}, null, new int[1]};
                    int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                    int i17 = 483620660 + ((~(iFreeMemory | 15319805)) * 216);
                    int i18 = ~iFreeMemory;
                    int i19 = i3 + i17 + (((-706085123) | i18) * (-216)) + (((~(i18 | 15319805)) | 712393639) * 216) + 16;
                    int i20 = (i19 << 13) ^ i19;
                    int i21 = i20 ^ (i20 >>> 17);
                    ((int[]) objArr[3])[0] = i21 ^ (i21 << 5);
                }
            } catch (Exception unused2) {
            }
            if (i2 != ((int[]) objArr[1])[0]) {
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1915;
                    int i22 = (ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)) + 19;
                    char edgeSlop = (char) (51163 - (ViewConfiguration.getEdgeSlop() >> 16));
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    Object[] objArr6 = new Object[1];
                    q(b2, b3, b3, objArr6);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, i22, edgeSlop, -895790441, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j3 = -337915468;
                long j4 = 590;
                long j5 = -1;
                long j10 = jLongValue ^ j5;
                long j11 = i2;
                long j12 = j11 ^ j5;
                long j13 = ((j10 | j12) ^ j5) | ((j10 | j3) ^ j5) | ((j12 | j3) ^ j5);
                long j14 = j3 ^ j5;
                long j15 = (((long) (-589)) * j3) + (((long) 591) * jLongValue) + ((j13 | (((j14 | jLongValue) | j11) ^ j5)) * j4) + (((long) (-1180)) * j13) + (j4 * (((j12 | jLongValue) ^ j5) | ((j14 | j12) ^ j5))) + ((long) 687114291);
                int i23 = (int) (j15 >> 32);
                int i24 = ~i2;
                if (((i23 & (614773610 + (((~((-1177691024) | i24)) | 1073873284 | (~(i24 | 259535387))) * 464) + (((-103817740) | i2) * (-464)) + (((~(259535387 | i2)) | 1073873284) * 464))) | (((int) j15) & (((1320243365 + (((~(147693418 | i2)) | (-1289600896)) * 1504)) + ((~((-1141907478) | i2)) * (-1504))) - 227972688))) == 1) {
                    objArr2 = new Object[]{new int[]{i2}, new int[]{i2 ^ 10}, null, new int[]{i ^ (i << 5)}};
                    int i25 = i3 + (((~(i2 | 587587113)) * 420) - 1594679224) + (((~(587587113 | i24)) | 2089) * 420) + 16;
                    int i26 = (i25 << 13) ^ i25;
                    int i27 = i26 ^ (i26 >>> 17);
                } else {
                    objArr2 = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[1]};
                    int iActiveCount = Thread.activeCount();
                    int i28 = i3 + ((((~(252054684 | iActiveCount)) | (-895492062)) * 262) - 372405114) + (((~((~iActiveCount) | 252054684)) | (-895492062)) * 262);
                    int i29 = (i28 << 13) ^ i28;
                    int i30 = i29 ^ (i29 >>> 17);
                    ((int[]) objArr2[3])[0] = i30 ^ (i30 << 5);
                }
                if (i2 != ((int[]) objArr2[1])[0]) {
                    return objArr2;
                }
                try {
                    try {
                        Object[] objArr7 = new Object[1];
                        p("㽁\udd3d펎畃䅄㛓\ue4f8淆켟ᐈ홖\ud8dc\ue17d쯡㐘䮂隤ᦡཱུ䭱祱㗞拍玑隤ᦡ\uf795쯶ⷠ缈犑\ue85f\uaafb涵ཱུ䭱祱㗞\ue4f8淆", 40 - Gravity.getAbsoluteGravity(0, 0), objArr7);
                        File file3 = new File(((String) objArr7[0]).intern());
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                String line = bufferedReader3.readLine();
                                Object[] objArr8 = new Object[1];
                                o((byte) (59 - (ViewConfiguration.getGlobalActionKeyTimeout() > j2 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j2 ? 0 : -1))), 3 - View.MeasureSpec.getMode(0), "\u001b\u0016㘤", objArr8);
                                if (line.equals(((String) objArr8[0]).intern())) {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                } else {
                                    k = (n + 109) % 128;
                                    fileReader3.close();
                                    bufferedReader3.close();
                                    str = line;
                                }
                                Object[] objArr9 = new Object[1];
                                o((byte) (Color.green(0) + 1), 31 - (ViewConfiguration.getWindowTouchSlop() >> 8), "\n\b!\u0013\u0003\u0007\u0012\u001d\u0015\u000b\f\"\"\u0019\u0000\u0018\b\u0015\u0001 \u0013\u0007\u001f\u0012\"\u0018\u000e\u000f\u0018\u0000㗿", objArr9);
                                file2 = new File(((String) objArr9[0]).intern());
                                if (file2.canRead()) {
                                    fileReader2 = new FileReader(file2);
                                    bufferedReader2 = new BufferedReader(fileReader2);
                                    try {
                                        String line2 = bufferedReader2.readLine();
                                        Object[] objArr10 = new Object[1];
                                        p("䰲晿", 1 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr10);
                                        zEquals = line2.equals(((String) objArr10[0]).intern());
                                        fileReader2.close();
                                        bufferedReader2.close();
                                    } catch (Throwable th2) {
                                        fileReader2.close();
                                        bufferedReader2.close();
                                        throw th2;
                                    }
                                } else {
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    try {
                                        Object[] objArr11 = new Object[1];
                                        p("㽁\udd3d펎畃䅄㛓\ue4f8淆켟ᐈ홖\ud8dc\ue17d쯡㐘䮂隤ᦡཱུ䭱祱㗞拍玑隤ᦡཱུ䭱祱㗞拍玑俢ꉈ崅\uf2a4", 36 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr11);
                                        file = new File(((String) objArr11[0]).intern());
                                        if (file.canRead()) {
                                            fileReader = new FileReader(file);
                                            bufferedReader = new BufferedReader(fileReader);
                                            try {
                                                String line3 = bufferedReader.readLine();
                                                Object[] objArr12 = new Object[1];
                                                p("䰲晿", -Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr12);
                                                zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                                fileReader.close();
                                                bufferedReader.close();
                                            } catch (Throwable th3) {
                                                fileReader.close();
                                                bufferedReader.close();
                                                throw th3;
                                            }
                                        } else {
                                            zEquals2 = false;
                                        }
                                    } catch (Exception unused3) {
                                    }
                                    if (zEquals2 && str != null) {
                                        Object[] objArr13 = {new int[]{i2}, new int[]{i2 ^ 20}, str, new int[1]};
                                        int iNextInt = new Random().nextInt(456275407);
                                        int i31 = ~iNextInt;
                                        int i32 = (~((-77279294) | i31)) | 75501605;
                                        int i33 = ~(iNextInt | 652211839);
                                        int i34 = i3 + (((i32 | i33) * (-252)) - 1720718576) + ((i33 | (~(i31 | (-1777689)))) * 252) + 16;
                                        int i35 = i34 ^ (i34 << 13);
                                        int i36 = i35 ^ (i35 >>> 17);
                                        ((int[]) objArr13[3])[0] = i36 ^ (i36 << 5);
                                        return objArr13;
                                    }
                                }
                                Object[] objArr14 = {new int[]{i2}, new int[]{i2}, null, new int[1]};
                                int iActiveCount2 = Thread.activeCount();
                                int i37 = ~iActiveCount2;
                                int i38 = i3 + 1592871077 + (((~((-1067289764) | i37)) | (-339576319)) * (-602)) + (((~(iActiveCount2 | (-1067289764))) | 729810945 | (~((-2097501) | i37))) * (-301)) + ((~(i37 | (-339576319))) * 301);
                                int i39 = i38 ^ (i38 << 13);
                                int i40 = i39 ^ (i39 >>> 17);
                                ((int[]) objArr14[3])[0] = i40 ^ (i40 << 5);
                                return objArr14;
                            } catch (Throwable th4) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th4;
                            }
                        }
                        n = (k + 75) % 128;
                    } catch (Exception unused4) {
                    }
                    Object[] objArr15 = new Object[1];
                    o((byte) (Color.green(0) + 1), 31 - (ViewConfiguration.getWindowTouchSlop() >> 8), "\n\b!\u0013\u0003\u0007\u0012\u001d\u0015\u000b\f\"\"\u0019\u0000\u0018\b\u0015\u0001 \u0013\u0007\u001f\u0012\"\u0018\u000e\u000f\u0018\u0000㗿", objArr15);
                    file2 = new File(((String) objArr15[0]).intern());
                    if (file2.canRead()) {
                        zEquals = false;
                    } else {
                        fileReader2 = new FileReader(file2);
                        bufferedReader2 = new BufferedReader(fileReader2);
                        String line4 = bufferedReader2.readLine();
                        Object[] objArr16 = new Object[1];
                        p("䰲晿", 1 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr16);
                        zEquals = line4.equals(((String) objArr16[0]).intern());
                        fileReader2.close();
                        bufferedReader2.close();
                    }
                } catch (Exception unused5) {
                }
                str = null;
                if (zEquals) {
                    Object[] objArr17 = new Object[1];
                    p("㽁\udd3d펎畃䅄㛓\ue4f8淆켟ᐈ홖\ud8dc\ue17d쯡㐘䮂隤ᦡཱུ䭱祱㗞拍玑隤ᦡཱུ䭱祱㗞拍玑俢ꉈ崅\uf2a4", 36 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr17);
                    file = new File(((String) objArr17[0]).intern());
                    if (file.canRead()) {
                        zEquals2 = false;
                    } else {
                        fileReader = new FileReader(file);
                        bufferedReader = new BufferedReader(fileReader);
                        String line5 = bufferedReader.readLine();
                        Object[] objArr18 = new Object[1];
                        p("䰲晿", -Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr18);
                        zEquals2 = line5.equals(((String) objArr18[0]).intern());
                        fileReader.close();
                        bufferedReader.close();
                    }
                    if (zEquals2) {
                        Object[] objArr19 = {new int[]{i2}, new int[]{i2 ^ 20}, str, new int[1]};
                        int iNextInt2 = new Random().nextInt(456275407);
                        int i310 = ~iNextInt2;
                        int i311 = (~((-77279294) | i310)) | 75501605;
                        int i312 = ~(iNextInt2 | 652211839);
                        int i313 = i3 + (((i311 | i312) * (-252)) - 1720718576) + ((i312 | (~(i310 | (-1777689)))) * 252) + 16;
                        int i314 = i313 ^ (i313 << 13);
                        int i315 = i314 ^ (i314 >>> 17);
                        ((int[]) objArr19[3])[0] = i315 ^ (i315 << 5);
                        return objArr19;
                    }
                }
                Object[] objArr110 = {new int[]{i2}, new int[]{i2}, null, new int[1]};
                int iActiveCount3 = Thread.activeCount();
                int i316 = ~iActiveCount3;
                int i317 = i3 + 1592871077 + (((~((-1067289764) | i316)) | (-339576319)) * (-602)) + (((~(iActiveCount3 | (-1067289764))) | 729810945 | (~((-2097501) | i316))) * (-301)) + ((~(i316 | (-339576319))) * 301);
                int i318 = i317 ^ (i317 << 13);
                int i41 = i318 ^ (i318 >>> 17);
                ((int[]) objArr110[3])[0] = i41 ^ (i41 << 5);
                return objArr110;
            } catch (Throwable th5) {
                Throwable cause = th5.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th5;
            }
        }
    }

    static final class d extends Lambda implements Function1<byte[], Unit> {
        private /* synthetic */ BluetoothGatt b;
        private /* synthetic */ com.assaabloy.mobilekeys.api.ble.b.a.e e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(BluetoothGatt bluetoothGatt, com.assaabloy.mobilekeys.api.ble.b.a.e eVar) {
            super(1);
            this.b = bluetoothGatt;
            this.e = eVar;
        }

        public final /* synthetic */ Object invoke(Object obj) {
            byte[] bArr = (byte[]) obj;
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            b.c(b.this).c(new com.assaabloy.mobilekeys.api.ble.b.d.c.d(this.b, b.this, this.e, bArr) { // from class: com.assaabloy.mobilekeys.api.ble.b.d.d.b.d.2
                private static final byte[] $$a = null;
                private static final int $$b = 0;
                private static final byte[] $$c = null;
                private static final int $$f = 0;
                private static int $10;
                private static int $11;
                private static char a;
                private static char c;
                private static int f;
                private static char g;
                private static char i;
                private static int j;
                private /* synthetic */ byte[] b;
                private /* synthetic */ b d;
                private /* synthetic */ com.assaabloy.mobilekeys.api.ble.b.a.e e;

                /* JADX WARN: Code duplicated, block: B:10:0x0025  */
                /* JADX WARN: Code duplicated, block: B:8:0x001f  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                private static java.lang.String $$g(byte r6, short r7, byte r8) {
                    /*
                        int r6 = r6 * 4
                        int r6 = 114 - r6
                        int r7 = r7 * 3
                        int r7 = r7 + 4
                        int r8 = r8 * 4
                        int r8 = 1 - r8
                        byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.d.b.d.AnonymousClass2.$$c
                        byte[] r1 = new byte[r8]
                        r2 = 0
                        if (r0 != 0) goto L17
                        r6 = r7
                        r4 = r8
                        r3 = r2
                        goto L2a
                    L17:
                        r3 = r2
                    L18:
                        byte r4 = (byte) r6
                        r1[r3] = r4
                        int r3 = r3 + 1
                        if (r3 != r8) goto L25
                        java.lang.String r6 = new java.lang.String
                        r6.<init>(r1, r2)
                        return r6
                    L25:
                        r4 = r0[r7]
                        r5 = r7
                        r7 = r6
                        r6 = r5
                    L2a:
                        int r7 = r7 + r4
                        int r6 = r6 + 1
                        r5 = r7
                        r7 = r6
                        r6 = r5
                        goto L18
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.b.d.AnonymousClass2.$$g(byte, short, byte):java.lang.String");
                }

                static {
                    init$1();
                    $10 = 0;
                    $11 = 1;
                    init$0();
                    j = 0;
                    f = 1;
                    a = (char) 32132;
                    c = (char) 38472;
                    i = (char) 64700;
                    g = (char) 20159;
                }

                {
                    this.d = bVar;
                    this.e = eVar;
                    this.b = bArr;
                }

                /* JADX WARN: Code duplicated, block: B:33:0x0269  */
                /* JADX WARN: Code duplicated, block: B:35:0x026f  */
                /* JADX WARN: Code duplicated, block: B:44:0x02e3  */
                /* JADX WARN: Code duplicated, block: B:50:0x030e A[Catch: all -> 0x0347, TryCatch #2 {all -> 0x0347, blocks: (B:48:0x0301, B:50:0x030e, B:53:0x034c), top: B:99:0x0301, outer: #4 }] */
                /* JADX WARN: Code duplicated, block: B:58:0x0402  */
                /* JADX WARN: Code duplicated, block: B:59:0x040d  */
                /* JADX WARN: Code duplicated, block: B:67:0x043d A[Catch: all -> 0x0474, TryCatch #1 {all -> 0x0474, blocks: (B:65:0x0430, B:67:0x043d, B:70:0x0476), top: B:97:0x0430, outer: #4 }] */
                public static Object[] d(Context context, int i2, int i3, int i4) throws Throwable {
                    Object[] objArr;
                    char c2;
                    boolean zEquals;
                    Object objE;
                    Object objE2;
                    int i5;
                    int i10;
                    int startUptimeMillis;
                    int i11;
                    if (context == null) {
                        Object[] objArr2 = {new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                        int i12 = ~i2;
                        int i13 = i4 + 98278488 + ((i2 | 34424994) * 988) + (((~(42815395 | i12)) | 676507648) * (-1976)) + (((~(i2 | (-684898050))) | 34424994 | (~(684898049 | i12))) * 988);
                        int i14 = i13 ^ (i13 << 13);
                        int i15 = i14 ^ (i14 >>> 17);
                        return objArr2;
                    }
                    j = (f + 121) % 128;
                    try {
                        Object[] objArr3 = new Object[1];
                        h("吶婎뷘\udbac腤㶽㟧鷏몠䟉锯\u0001﮲퐕ꦥ荍䗞㶡锯\u0001ꐬ嵇蔅\uedb3", KeyEvent.getDeadChar(0, 0) + 23, objArr3);
                        Class<?> cls = Class.forName(((String) objArr3[0]).intern());
                        Object[] objArr4 = new Object[1];
                        h("䊲ᕊ財铯琉ꁶ\uf8baଡ㤎⤔ꂺ龚\ue978啺쬑샯춞镓", 18 - View.getDefaultSize(0, 0), objArr4);
                        Object objInvoke = cls.getMethod(((String) objArr4[0]).intern(), null).invoke(context, null);
                        Object[] objArr5 = new Object[1];
                        h("吶婎뷘\udbac腤㶽㟧鷏몠䟉锯\u0001﮲퐕ꦥ荍ψ垾\ue3dd㐏琉ꁶ\uf8baଡ㤎⤔ꂺ龚\ue978啺쬑샯춞镓", (ViewConfiguration.getEdgeSlop() >> 16) + 34, objArr5);
                        Class<?> cls2 = Class.forName(((String) objArr5[0]).intern());
                        Object[] objArr6 = new Object[1];
                        h("搻쉅悳因➄脯", 5 - (ViewConfiguration.getTapTimeout() >> 16), objArr6);
                        if ((cls2.getField(((String) objArr6[0]).intern()).getInt(objInvoke) & 2) != 0) {
                            f = (j + 25) % 128;
                            objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 1}, null, new int[]{i ^ (i << 5)}};
                            int i16 = ~i2;
                            int i17 = i4 + (-977757692) + (((~(i16 | 5647721)) | (~((-722065724) | i16)) | 722063378) * 464) + ((i2 | (-2346)) * (-464)) + (((~(i2 | 5647721)) | 722063378) * 464) + 16;
                            int i18 = (i17 << 13) ^ i17;
                            int i19 = i18 ^ (i18 >>> 17);
                        } else {
                            objArr = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[1]};
                            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                            int i20 = i4 + (-858930262) + (((~((~iMaxMemory) | 25796793)) | (-702539260)) * 529) + (((~(iMaxMemory | 25796793)) | (-701916652)) * 529);
                            int i21 = (i20 << 13) ^ i20;
                            int i22 = i21 ^ (i21 >>> 17);
                            ((int[]) objArr[3])[0] = i22 ^ (i22 << 5);
                        }
                        if (((int[]) objArr[1])[0] != i2) {
                            j = (f + 33) % 128;
                            return objArr;
                        }
                        try {
                            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1423865670);
                            if (objE3 == null) {
                                int i23 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1795;
                                int minimumFlingVelocity = 20 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                                char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                                byte b = (byte) 0;
                                byte b2 = b;
                                Object[] objArr7 = new Object[1];
                                k(b, b2, (byte) (b2 + 1), objArr7);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i23, minimumFlingVelocity, cCombineMeasuredStates, -222671265, false, (String) objArr7[0], new Class[0]);
                            }
                            Set set = (Set) ((Method) objE3).invoke(null, null);
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1759989526);
                            if (objE4 == null) {
                                int i24 = 1796 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                                int i25 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 21;
                                char cRed = (char) Color.red(0);
                                byte b3 = (byte) 0;
                                byte b4 = b3;
                                Object[] objArr8 = new Object[1];
                                k(b3, b4, b4, objArr8);
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i24, i25, cRed, 830245363, false, (String) objArr8[0], null);
                            }
                            if (!set.contains(((Field) objE4).get(null))) {
                                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1758142484);
                                if (objE5 == null) {
                                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1796;
                                    int i26 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 20;
                                    char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                    byte b5 = (byte) 0;
                                    byte b10 = b5;
                                    Object[] objArr9 = new Object[1];
                                    k(b5, b10, (byte) (b10 + 2), objArr9);
                                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i26, maximumDrawingCacheSize, 827385589, false, (String) objArr9[0], null);
                                }
                                if (set.contains(((Field) objE5).get(null))) {
                                    if (Build.VERSION.SDK_INT == 30) {
                                        Object[] objArr10 = {new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                                        int i27 = ~i2;
                                        int i28 = i4 + 295076880 + (((~((-724641872) | i27)) | (~((-3071574) | i27))) * (-867)) + (((~((-724641872) | i2)) | 2099269 | (~((-3071574) | i2))) * (-1734)) + (((~(i2 | (-972305))) | (~(i27 | (-2099270))) | (~((-722542603) | i2))) * 867);
                                        int i29 = i28 ^ (i28 << 13);
                                        int i30 = i29 ^ (i29 >>> 17);
                                        return objArr10;
                                    }
                                }
                            } else if (Build.VERSION.SDK_INT == 30) {
                                Object[] objArr11 = {new int[]{i2}, new int[]{i2}, null, new int[]{i30 ^ (i30 << 5)}};
                                int i210 = ~i2;
                                int i211 = i4 + 295076880 + (((~((-724641872) | i210)) | (~((-3071574) | i210))) * (-867)) + (((~((-724641872) | i2)) | 2099269 | (~((-3071574) | i2))) * (-1734)) + (((~(i2 | (-972305))) | (~(i210 | (-2099270))) | (~((-722542603) | i2))) * 867);
                                int i212 = i211 ^ (i211 << 13);
                                int i31 = i212 ^ (i212 >>> 17);
                                return objArr11;
                            }
                            if ((i3 & 32) == 0) {
                                int i32 = j + 35;
                                f = i32 % 128;
                                try {
                                    if (i32 % 2 == 0) {
                                        if (Build.VERSION.SDK_INT > 59) {
                                            Object[] objArr12 = new Object[1];
                                            h("噞闎눁馅滄뽤\u0a92蓕盢\ud7fd蓦鯸鏾稀ᇧ\u0c57秂웗嫅僄蔁犟䆆껊罛姹멵臘", 28 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr12);
                                            try {
                                                Object[] objArr13 = {((String) objArr12[0]).intern()};
                                                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                                                if (objE2 == null) {
                                                    int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2099;
                                                    int i33 = (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 18;
                                                    char scrollBarFadeDuration2 = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 60986);
                                                    byte b11 = (byte) 0;
                                                    byte b12 = b11;
                                                    Object[] objArr14 = new Object[1];
                                                    k(b11, b12, (byte) (b12 + 1), objArr14);
                                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, i33, scrollBarFadeDuration2, -2008793813, false, (String) objArr14[0], new Class[]{String.class});
                                                }
                                                long jLongValue = ((Long) ((Method) objE2).invoke(null, objArr13)).longValue();
                                                long j2 = 812063731;
                                                long j3 = 983;
                                                long j4 = -1;
                                                long j5 = jLongValue ^ j4;
                                                long j10 = j2 ^ j4;
                                                long priority = ((long) Thread.currentThread().getPriority()) ^ j4;
                                                long j11 = (((long) (-1965)) * j2) + (((long) 984) * jLongValue) + ((j2 | j5) * j3) + (((long) (-983)) * (j10 | ((j5 | priority) ^ j4))) + (j3 * (((j10 | jLongValue) ^ j4) | ((j10 | priority) ^ j4))) + ((long) 96470717);
                                                int iNextInt = new Random().nextInt(568999156);
                                                int i34 = ~iNextInt;
                                                i5 = ((int) (j11 >> 32)) & ((-835200710) + (((-1140981761) | iNextInt) * (-676)) + (((~(157824247 | i34)) | 1140981760) * 676) + (((~(iNextInt | 1298806007)) | (~(i34 | (-1279402164))) | 138420403) * 676));
                                                i10 = (int) j11;
                                                startUptimeMillis = (int) Process.getStartUptimeMillis();
                                                i11 = ~startUptimeMillis;
                                                if ((i5 | (i10 & (1877696409 + (((~(i11 | 1604962317)) | (-1605102158) | (~((-1252638729) | startUptimeMillis))) * 717) + (((~(startUptimeMillis | 1604962317)) | (~(i11 | (-1252638729))) | (-1605102158)) * 717)))) == 1) {
                                                    f = (j + 121) % 128;
                                                    zEquals = true;
                                                } else {
                                                    zEquals = false;
                                                }
                                            } catch (Throwable th2) {
                                                Throwable cause = th2.getCause();
                                                if (cause != null) {
                                                    throw cause;
                                                }
                                                throw th2;
                                            }
                                        } else {
                                            Object[] objArr15 = new Object[1];
                                            h("惑㑬\u18fdड秂웗嫅僄蔁犟䆆껊걚㮳", 12 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr15);
                                            try {
                                                Object[] objArr16 = {((String) objArr15[0]).intern()};
                                                objE = com.assaabloy.mobilekeys.api.internal.e.e(-1308941490);
                                                if (objE == null) {
                                                    int iArgb = Color.argb(0, 0, 0, 0) + 976;
                                                    int i35 = 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1));
                                                    char pressedStateDuration = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 8784);
                                                    byte b13 = (byte) 0;
                                                    byte b14 = b13;
                                                    Object[] objArr17 = new Object[1];
                                                    k(b13, b14, b14, objArr17);
                                                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, i35, pressedStateDuration, 396302935, false, (String) objArr17[0], new Class[]{String.class});
                                                }
                                                Object objInvoke2 = ((Method) objE).invoke(null, objArr16);
                                                Object[] objArr18 = new Object[1];
                                                h("喒娸", ExpandableListView.getPackedPositionGroup(r10) + 1, objArr18);
                                                zEquals = objInvoke2.equals(((String) objArr18[0]).intern());
                                            } catch (Throwable th3) {
                                                Throwable cause2 = th3.getCause();
                                                if (cause2 != null) {
                                                    throw cause2;
                                                }
                                                throw th3;
                                            }
                                        }
                                    } else if (Build.VERSION.SDK_INT > 33) {
                                        Object[] objArr19 = new Object[1];
                                        h("噞闎눁馅滄뽤\u0a92蓕盢\ud7fd蓦鯸鏾稀ᇧ\u0c57秂웗嫅僄蔁犟䆆껊罛姹멵臘", 28 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr19);
                                        Object[] objArr110 = {((String) objArr19[0]).intern()};
                                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                                        if (objE2 == null) {
                                            int scrollBarFadeDuration3 = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2099;
                                            int i36 = (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 18;
                                            char scrollBarFadeDuration4 = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 60986);
                                            byte b15 = (byte) 0;
                                            byte b16 = b15;
                                            Object[] objArr111 = new Object[1];
                                            k(b15, b16, (byte) (b16 + 1), objArr111);
                                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration3, i36, scrollBarFadeDuration4, -2008793813, false, (String) objArr111[0], new Class[]{String.class});
                                        }
                                        long jLongValue2 = ((Long) ((Method) objE2).invoke(null, objArr110)).longValue();
                                        long j12 = 812063731;
                                        long j13 = 983;
                                        long j14 = -1;
                                        long j15 = jLongValue2 ^ j14;
                                        long j16 = j12 ^ j14;
                                        long priority2 = ((long) Thread.currentThread().getPriority()) ^ j14;
                                        long j17 = (((long) (-1965)) * j12) + (((long) 984) * jLongValue2) + ((j12 | j15) * j13) + (((long) (-983)) * (j16 | ((j15 | priority2) ^ j14))) + (j13 * (((j16 | jLongValue2) ^ j14) | ((j16 | priority2) ^ j14))) + ((long) 96470717);
                                        int iNextInt2 = new Random().nextInt(568999156);
                                        int i37 = ~iNextInt2;
                                        i5 = ((int) (j17 >> 32)) & ((-835200710) + (((-1140981761) | iNextInt2) * (-676)) + (((~(157824247 | i37)) | 1140981760) * 676) + (((~(iNextInt2 | 1298806007)) | (~(i37 | (-1279402164))) | 138420403) * 676));
                                        i10 = (int) j17;
                                        startUptimeMillis = (int) Process.getStartUptimeMillis();
                                        i11 = ~startUptimeMillis;
                                        if ((i5 | (i10 & (1877696409 + (((~(i11 | 1604962317)) | (-1605102158) | (~((-1252638729) | startUptimeMillis))) * 717) + (((~(startUptimeMillis | 1604962317)) | (~(i11 | (-1252638729))) | (-1605102158)) * 717)))) == 1) {
                                            f = (j + 121) % 128;
                                            zEquals = true;
                                        } else {
                                            zEquals = false;
                                        }
                                    } else {
                                        Object[] objArr112 = new Object[1];
                                        h("惑㑬\u18fdड秂웗嫅僄蔁犟䆆껊걚㮳", 12 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr112);
                                        Object[] objArr113 = {((String) objArr112[0]).intern()};
                                        objE = com.assaabloy.mobilekeys.api.internal.e.e(-1308941490);
                                        if (objE == null) {
                                            int iArgb2 = Color.argb(0, 0, 0, 0) + 976;
                                            int i38 = 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1));
                                            char pressedStateDuration2 = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 8784);
                                            byte b17 = (byte) 0;
                                            byte b18 = b17;
                                            Object[] objArr114 = new Object[1];
                                            k(b17, b18, b18, objArr114);
                                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iArgb2, i38, pressedStateDuration2, 396302935, false, (String) objArr114[0], new Class[]{String.class});
                                        }
                                        Object objInvoke3 = ((Method) objE).invoke(null, objArr113);
                                        Object[] objArr115 = new Object[1];
                                        h("喒娸", ExpandableListView.getPackedPositionGroup(r10) + 1, objArr115);
                                        zEquals = objInvoke3.equals(((String) objArr115[0]).intern());
                                    }
                                } catch (Exception unused) {
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    f = (j + 91) % 128;
                                    Object[] objArr20 = {new int[]{i2}, new int[]{i2 ^ 10}, null, new int[]{i ^ (i << 5)}};
                                    int i39 = ~i2;
                                    int i40 = i4 + ((((-27574076) + (((~(i39 | (-5324869))) | (~((-705602817) | i39))) * (-184))) + (((8392880 | (~((-713995697) | i39))) | (~((-13717749) | i39))) * 184)) - 789002384);
                                    int i41 = i40 ^ (i40 << 13);
                                    int i42 = i41 ^ (i41 >>> 17);
                                    return objArr20;
                                }
                                c2 = 0;
                            } else {
                                c2 = 0;
                            }
                            Object[] objArr21 = new Object[4];
                            int[] iArr = new int[1];
                            objArr21[c2] = iArr;
                            int[] iArr2 = new int[1];
                            objArr21[1] = iArr2;
                            objArr21[r3] = new int[1];
                            iArr[c2] = i2;
                            iArr2[c2] = i2;
                            objArr21[r4] = null;
                            int iUptimeMillis = (int) SystemClock.uptimeMillis();
                            int i43 = ~iUptimeMillis;
                            int i44 = i4 + 1001558056 + (((~((-517518186) | i43)) | 210195259) * 519) + (((~(i43 | (-307798081))) | (~(517993339 | iUptimeMillis))) * (-519)) + (((~(iUptimeMillis | 210195259)) | 517518185) * 519);
                            int i45 = i44 ^ (i44 << 13);
                            int i46 = i45 ^ (i45 >>> 17);
                            ((int[]) objArr21[r3])[0] = i46 ^ (i46 << 5);
                            return objArr21;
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

                private static void h(String str, int i2, Object[] objArr) throws Throwable {
                    char[] charArray = str != null ? str.toCharArray() : str;
                    k kVar = new k();
                    char[] cArr = new char[charArray.length];
                    int i3 = 0;
                    kVar.c = 0;
                    int i4 = 2;
                    char[] cArr2 = new char[2];
                    $11 = ($10 + 71) % 128;
                    while (true) {
                        int i5 = kVar.c;
                        if (i5 >= charArray.length) {
                            objArr[0] = new String(cArr, 0, i2);
                            return;
                        }
                        int i10 = $10 + 77;
                        $11 = i10 % 128;
                        int i11 = 58224;
                        char c2 = 1;
                        if (i10 % i4 == 0) {
                            cArr2[1] = charArray[i5];
                            cArr2[i3] = charArray[i5 >>> 1];
                        } else {
                            cArr2[i3] = charArray[i5];
                            cArr2[1] = charArray[i5 + 1];
                        }
                        int i12 = i3;
                        while (i12 < 16) {
                            char c3 = cArr2[c2];
                            char c4 = cArr2[i3];
                            char c5 = c2;
                            int i13 = (c4 + i11) ^ ((c4 << 4) + ((char) (((long) i) ^ (-6802317001536085062L))));
                            int i14 = c4 >>> 5;
                            try {
                                Object[] objArr2 = new Object[4];
                                objArr2[3] = Integer.valueOf(g);
                                objArr2[i4] = Integer.valueOf(i14);
                                objArr2[c5] = Integer.valueOf(i13);
                                objArr2[i3] = Integer.valueOf(c3);
                                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                                Class cls = Integer.TYPE;
                                if (objE == null) {
                                    byte b = (byte) i3;
                                    byte b2 = b;
                                    objE = com.assaabloy.mobilekeys.api.internal.e.a(2001 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 19 - KeyEvent.normalizeMetaState(i3), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 36920), -1173732311, false, $$g(b, b2, b2), new Class[]{cls, cls, cls, cls});
                                }
                                char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                                cArr2[c5] = cCharValue;
                                char c10 = cArr2[i3];
                                int i15 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                                int i16 = cCharValue >>> 5;
                                Object[] objArr3 = new Object[4];
                                objArr3[3] = Integer.valueOf(c);
                                objArr3[i4] = Integer.valueOf(i16);
                                objArr3[c5] = Integer.valueOf(i15);
                                objArr3[i3] = Integer.valueOf(c10);
                                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                                if (objE2 == null) {
                                    int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 2001;
                                    int mode = View.MeasureSpec.getMode(i3) + 19;
                                    int i17 = i3;
                                    char offsetBefore = (char) (36921 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i17));
                                    byte b3 = (byte) i17;
                                    byte b4 = b3;
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength, mode, offsetBefore, -1173732311, false, $$g(b3, b4, b4), new Class[]{cls, cls, cls, cls});
                                }
                                cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                                i11 -= 40503;
                                i12++;
                                $10 = ($11 + 13) % 128;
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
                        int i18 = i4;
                        char c11 = c2;
                        int i19 = kVar.c;
                        cArr[i19] = cArr2[0];
                        cArr[i19 + 1] = cArr2[c11];
                        Object[] objArr4 = new Object[i18];
                        objArr4[c11] = kVar;
                        objArr4[0] = kVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                        if (objE3 == null) {
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 873, (ViewConfiguration.getFadingEdgeLength() >> 16) + 16, (char) (52121 - ExpandableListView.getPackedPositionType(0L)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE3).invoke(null, objArr4);
                        i4 = i18;
                        i3 = 0;
                    }
                }

                static void init$0() {
                    $$a = new byte[]{9, 36, 11, -12};
                    $$b = 33;
                }

                static void init$1() {
                    $$c = new byte[]{34, -4, 47, 77};
                    $$f = 204;
                }

                private static void k(int i2, int i3, short s, Object[] objArr) {
                    int i4 = s + 98;
                    int i5 = i3 * 4;
                    int i10 = (i2 * 3) + 4;
                    byte[] bArr2 = $$a;
                    byte[] bArr3 = new byte[i5 + 1];
                    int i11 = -1;
                    if (bArr2 == null) {
                        i4 = i10 + (-i4);
                        i10++;
                    }
                    while (true) {
                        i11++;
                        bArr3[i11] = (byte) i4;
                        if (i11 == i5) {
                            objArr[0] = new String(bArr3, 0);
                            return;
                        }
                        int i12 = i4;
                        int i13 = i10 + 1;
                        i4 = i12 + (-bArr2[i10]);
                        i10 = i13;
                    }
                }

                @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.d
                public final void a(@NotNull BluetoothGatt bluetoothGatt) throws Throwable {
                    Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
                    this.e.e(this.b);
                    if (this.d.d() != SessionState.TRANSMIT) {
                        f = (j + 9) % 128;
                        b.b(this.d, bluetoothGatt);
                        j = (f + 87) % 128;
                    }
                }
            });
            return Unit.INSTANCE;
        }
    }

    public static final class e implements BluetoothStateChangeReceiver.BluetoothStateChangedListener {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int b;
        private static int d;
        private /* synthetic */ BluetoothGatt e;

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:8:0x0022  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x0032). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r6, byte r7, int r8) {
            /*
                int r8 = r8 * 2
                int r8 = 104 - r8
                int r7 = r7 * 2
                int r0 = 1 - r7
                int r6 = r6 * 2
                int r6 = 3 - r6
                byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.d.d.b.e.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                int r7 = 0 - r7
                if (r1 != 0) goto L1a
                r8 = r6
                r3 = r1
                r4 = r2
                r1 = r7
                goto L32
            L1a:
                r3 = r2
            L1b:
                int r6 = r6 + 1
                byte r4 = (byte) r8
                r0[r3] = r4
                if (r3 != r7) goto L28
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L28:
                int r3 = r3 + 1
                r4 = r1[r6]
                r5 = r8
                r8 = r6
                r6 = r4
                r4 = r3
                r3 = r1
                r1 = r5
            L32:
                int r6 = r6 + r1
                r1 = r8
                r8 = r6
                r6 = r1
                r1 = r3
                r3 = r4
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.b.e.$$c(byte, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            a = 0;
            d = 1;
            b = -2108220228;
        }

        e(BluetoothGatt bluetoothGatt) {
            this.e = bluetoothGatt;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x014f  */
        /* JADX WARN: Code duplicated, block: B:38:0x0150  */
        private static void f(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
            Throwable cause;
            int i4;
            char[] charArray = str != null ? str.toCharArray() : str;
            m mVar = new m();
            char[] cArr = new char[i2];
            mVar.d = 0;
            while (true) {
                int i5 = mVar.d;
                if (i5 >= i2) {
                    break;
                }
                char c = charArray[i5];
                mVar.e = c;
                char c2 = (char) (i3 + c);
                cArr[i5] = c2;
                try {
                    Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(b)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int absoluteGravity = 1274 - Gravity.getAbsoluteGravity(0, 0);
                        int scrollBarSize = 19 - (ViewConfiguration.getScrollBarSize() >> 8);
                        char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                        byte b2 = (byte) 0;
                        i4 = 224540892;
                        byte b3 = b2;
                        String str$$c = $$c(b2, b3, (byte) (b3 + 1));
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, scrollBarSize, windowTouchSlop, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        i4 = 224540892;
                    }
                    cArr[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {mVar, mVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTapTimeout() >> 16) + 1161, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18, (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 4786), -1425669691, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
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
                $11 = ($10 + 123) % 128;
                mVar.c = i;
                char[] cArr2 = new char[i2];
                System.arraycopy(cArr, 0, cArr2, 0, i2);
                int i10 = mVar.c;
                System.arraycopy(cArr2, 0, cArr, i2 - i10, i10);
                int i11 = mVar.c;
                System.arraycopy(cArr2, i11, cArr, 0, i2 - i11);
            }
            if (z) {
                char[] cArr3 = new char[i2];
                mVar.d = 0;
                while (true) {
                    int i12 = mVar.d;
                    if (i12 >= i2) {
                        break;
                    }
                    $11 = ($10 + 81) % 128;
                    cArr3[i12] = cArr[(i2 - i12) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - (ViewConfiguration.getFadingEdgeLength() >> 16), KeyEvent.getDeadChar(0, 0) + 19, (char) (4786 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), -1425669691, false, $$c(b10, b11, b11), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                cArr = cArr3;
            }
            String str2 = new String(cArr);
            int i13 = $10 + 81;
            $11 = i13 % 128;
            if (i13 % 2 == 0) {
                throw null;
            }
            objArr[0] = str2;
        }

        static void init$0() {
            $$a = new byte[]{15, 18, 78, -115};
            $$b = 190;
        }

        @Override // com.assaabloy.mobilekeys.api.ble.BluetoothStateChangeReceiver.BluetoothStateChangedListener
        public final void onBluetoothDisabled() throws Throwable {
            b bVar = b.this;
            BluetoothGatt bluetoothGatt = this.e;
            Object[] objArr = new Object[1];
            f((ViewConfiguration.getTouchSlop() >> 8) + 14, false, "\u0015\u0005\u0011\u0010\u0010\u0007\u0005\u0016\u000b\u0010\t\uffd0\uffd0\uffd0￤\u000e\u0017\u0007\u0016\u0011\u0011\u0016\nￂ\u0019\u0003\u0015ￂ\u0006\u000b\u0015\u0003\u0004\u000e\u0007\u0006ￎￂ\u0006\u000b", 40 - (ViewConfiguration.getLongPressTimeout() >> 16), 115 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr);
            bVar.a(bluetoothGatt, new com.assaabloy.mobilekeys.api.ble.b.a.c(((String) objArr[0]).intern()));
            d = (a + 71) % 128;
        }

        @Override // com.assaabloy.mobilekeys.api.ble.BluetoothStateChangeReceiver.BluetoothStateChangedListener
        public final void onBluetoothEnabled() {
            a = (d + 45) % 128;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, short r7, int r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.d.b.$$a
            int r7 = r7 * 3
            int r1 = r7 + 1
            int r6 = r6 + 110
            int r8 = r8 * 2
            int r8 = 3 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r6 = r7
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2d
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            int r3 = r3 + 1
            int r8 = r8 + 1
            r4 = r0[r8]
            r5 = r0
            r0 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2d:
            int r8 = -r8
            int r6 = r6 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.b.$$c(short, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        x = 0;
        w = 1;
        y = 0;
        u = 1;
        f();
        new C0094b((byte) 0);
        Object[] objArr = new Object[1];
        z(35 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (char) Gravity.getAbsoluteGravity(0, 0), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 2178, objArr);
        p = UUID.fromString(((String) objArr[0]).intern());
        s = 3;
        int i = x + 89;
        w = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public b(@NotNull Context context, @NotNull h hVar, @NotNull Map<UUID, UUID> map, @NotNull com.assaabloy.mobilekeys.api.ble.b.d.d.a aVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.d dVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.d.a aVar2) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(map, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar2, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = context;
        this.b = hVar;
        this.c = map;
        this.d = aVar;
        this.e = dVar;
        this.g = aVar2;
        try {
            Object[] objArr = {b.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.j = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 704, 42 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (4770 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            this.k = s;
            this.r = SessionState.CLOSED;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public static final /* synthetic */ void b(b bVar, BluetoothGatt bluetoothGatt) throws Throwable {
        int i = u + 13;
        y = i % 128;
        int i2 = i % 2;
        bVar.i(bluetoothGatt);
        if (i2 != 0) {
            int i3 = 85 / 0;
        }
        u = (y + 75) % 128;
    }

    public static final /* synthetic */ h c(b bVar) {
        int i = (u + 119) % 128;
        y = i;
        h hVar = bVar.b;
        int i2 = i + 109;
        u = i2 % 128;
        if (i2 % 2 != 0) {
            return hVar;
        }
        throw null;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        b bVar = (b) objArr[0];
        int i = y + 121;
        int i2 = i % 128;
        u = i2;
        int i3 = i % 2;
        Log4KeysLogger log4KeysLogger = bVar.j;
        if (i3 == 0) {
            throw null;
        }
        int i4 = i2 + 23;
        y = i4 % 128;
        if (i4 % 2 == 0) {
            return log4KeysLogger;
        }
        throw null;
    }

    static void f() {
        char[] cArr = new char[2213];
        ByteBuffer.wrap("\u0017ëm\u008eãUy#þÿtºÊKOÑÅ¢[fÑ7V\u0092¬A\"\u001a§«=±³\f\bÝ\u008eÛ\u0004E\u009a?\u001fê\u0095Në\u0003`ìæ |oñÏw´Í^C?Øã^\u0003Ô\u0000)Ï¯¯%v»-0Ë¶C\f+\u0081î\u0007µ\u009dG\u0012Çh\u0097îndwù\u0082\u007fLõ\u000fJîÀ¥FzÛ\u008bQ\u0098×m-*¢µ8\u0007¾:3Ø\u0089¥\u000fx\u0084Ñ\u001a\u0086\u0090U\u0016 k½áÿô\u008b\u008eî\u00005\u009aC\u001d\u009f\u0097Ú)+¬±&Â¸\u00062WµòO!ÁzDÑÞ\u0097ô\u0080\u008eà\u00005\u009aI\u001d\u0096\u0097Ü)\u007f¬¾&Ì¸\u00012\u001bµõO6ÁnD\u009eÞÒPpë»m»ç\u0015yVü\u009cv.\b~\u0083\u0095\u0005Ê\u009f\u001f\u0012ç\u0094è.\"ô\u0080\u008eà\u00005\u009aI\u001d\u0096\u0097Ü)\u007f¬¾&Ì¸\u00012\u001bµõO6ÁnD\u009eÞÒPpë»m»ç\u0015yVü\u0095v.\bt\u0083\u0097\u0005Ê\u009f\u001f\u007fü\u0005¶\u008bw\u0011\u000b\u0096«\u001c°¢\u0012'Ü\u00adû3y¹6>\u0093ÄGJKÏ³U®Û\u0019`Øæ\u0091lkò\"wéýT\u0083O\bø\u008e¸\u0014m\u0099Ñ\u001f\u008e¥D+'°æ6T¼\u0019ÀBº84ã®\u0085)L£\u0007\u001dº\u0098!\u0012\u0001\u008cÖ\u0006Í\u00815{ìõºp^ê\u000ed»ßwY(ÓÒM\u0091È\tBÿ<´·A1Y«Ù&y  \u001aû\u0094\u0098\u000f\u0001\u0089ü\u0003ªþ-x\u001fòÊlÉç\u001faíÛ\u0080V\\Ð\u0019J¾Åj¿=9Õ³¦.4¨í\"¹]C'\"©ì3\u0080´X>\u0015\u0080¡\u0005v\u008f\u0004\u0011ß\u009b\u0096\u001c-æðhûíHw\u0012ù³B\u007fô\u0093\u008eý\u00004\u009aE\u001d\u0092\u0097Ý)g¬®&\u0083¸\u001c2ZµáO6ô\u0094\u008eî\u00005\u009aS\u001d\u009a\u0097Ñ)l¬÷&×¸\u00002\u001bµäO?ÁpD\u0098ÞÒP#ë\u00admîç\u0013y\u0013ü\u008bv#\br\u0083\u0091\u0005Ê\u009f[\u0012®\u0094à.\u007f E;\u0098½c7MÊ·LÒÆ\u0016XKÓäU8ïWb\u0087äü~fñ§\u008bëô\u0080\u008eã\u00004\u009aT\u001d\u0096\u0097\u009f)l¬¶&×¸\u001b2\u001bµäO2ÁsD\u0087ÞÒPgëïmìç\u000eyGü\u0097vk\bD\u0083\u0086\u0005Ü\u009f\b\u0012®\u0094ü.1 x;\u0083½\"7{Ê¾L\u009dÆSô\u0080\u008eã\u00004\u009aT\u001d\u009a\u0097Ñ)l¬÷&Ä¸\u000e2Oµóã\u009e\u0099ô\u00175\u008dI\nÉ\u0080Ì>b»í1÷¯:%u¢½X*ÖiS\u009eÉÞGpü»zæð]nZë\u008ca?\u001fn\u0094\u009c\u0012\u0095\u0088\u0015\u0005µ\u0083ì97·T,Íª0 fÝá[ÜÑ\u0007O\u0005ÄðB.øMu\u009có×ixæé\u009cí\u001a\u0010\u0090C\rý\u008b:\u0001w¾\u00984Û²E/¢¥ù#\u0018ÙAV\u0084cò\u0019\u009f\u0097\u0004\r;\u008aä\u0000¡¾\u0006;É±¿/d¥!\"\u008aØEV\u0013ÓàI¡Ç\u001f|\u0090ú\u0085pnî-kéáX\u009f\t\u0014þ\u0092¼\ba\u0085\u0098\u0003\u009b¹H71¬æ*\u001c \u0004]ÖÛ¡QeÏ.D\u0093Â\bx(õÿsäé\u000ffÞ\u001c\u0089\u009a`\u0010-ì \u0096Ë\u0018\u0017\u0082n\u0005³\u008fþ1\u000e´\u0086>é j*i\u00adÐW\u001fÙN\\«Æ²HRó\u0085u\u009eÿ!a~ä»n\u001c\u0010S\u009b¥\u001dþ\u0087;\n\u0090\u008cß6\t¸z#»¥\u0005/\u0006ÒÞTäÞ$@{ËÉM\u001f÷cz¤üêf\u0018éÖù{\u0083\u001c\rÁ\u0097®\u0010i\u009a'$\u0084¡I+*µý?³¸\bBÁÌ\u0087I0Ó;]\u008aæ]`\u0014êùtäñ${Æ\u0005\u008d\u008et\b!\u0092å\u001f\u0006\u0099H#ß\u00ad\u00ad=sG9ÉøS\u0084Ô$^+à\u0093eNï:qýû¯|\u0004\u0086Í\b\u0087\u008dr\u0017`\u0099\u0097\"P¤\r.þ°£5m¿ØÁÀJgÌ,VíÛD]\u0001ç\u0088iºòotÆþØ\u0003n\u0085<\u000fñ\u0091\u00ad\u001a\b\u009cÏ&»«l-$··8EB\u001cÄèNàÓ\u001bUÌß\u0084`uê6l¨ñH{\býõ\u0007¶\u0088,\u0012Ä\u0094\u008c\u0019M£|%á®W0\fºÅ<¦AaËhM\u0093ÖNX1â¶dìé9sÃõ\u0086~s\u00802\n\u009d\u008fV\u0011\u000b\u009a\u0081àËn\nôvsÖùÙGaÂ¼HÈÖ\u000f\\]Ûö!?¯u*\u0080°\u0092>e\u0085¢\u0003ÿ\u0089\f\u0017Q\u0092\u009f\u0018*f2í\u0095kÞñ\u001f|¶úó@vÎ\u000eU\u0090Ó3Y~¤þ\"Ì¨\u00196\u001a½í;=\u0081H\f\u0084\u008aÛ\u0010a\u009f¢åóc\u0001é\\t¦ò#xmÇÂMÆË\bV«ÜáZ\u0003 D/\u008aµl36¾\u0093\u0004É\u0082\u001c\t©\u0097ø\u001d7\u009bLæ\u0091l\u0094Ó4©S'\u008e½ý: °n\u000e\u009f\u008b\u0005\u0001e\u009f´\u0015â\u0092\u0013h\u0094æßc>ùwwÒÌ[JTÀ®^§Û?Q\u0090/\u0083¤,\"fô\u0096\u008eá\u00000\u009aI\u001d\u009c\u0097È)e¬÷&ä¸.2oµÓOsÁ|D\u0084ÞÙPmëªmøç\u0013yZü\u0090v%\b7\u0083\u0090\u0005Û\u009f\u001a\u0012³\u0094ö.e \u000bô\u0097\u008eý\u00002\u009aB\u001d\u0097\u0097\u009f)\u007f¬¸&\u0083¸\u001d2^µóO!ÁfDËÞÔPlë¡mõç\u0002yPü\u008bvk\b`\u0083\u008a\u0005Û\u009f\u0013\u0012¨\u0094æ.+ \u000b;\u0096½c7MÊ·LÒÆ\u0016XKÓäU8ïWb\u0087äü~fñ§\u008bë\rK\u0087X\u001añ\u009co\u0016x©\u0088#Þ¥\u00128¾²ù4\nÎLA\u009aÛ3]zÐ°jÅìWg³ùýs4õA\u0088\u009a\u0002Ó\u0084n\u001fù\u0091\u0083+&\u00ad\\ éº<<m·\u0082IÙÃdFáô\u008d\u008eà\u0000{\u009aD\u001d\u009c\u0097Ñ)e¬²&À¸\u001b2^µãOsÁ{D\u008eÞÁPjë¬mþçIy\u0013ü¶v,\by\u0083\u008c\u0005Ý\u009f\u0012\u0012©\u0094ô.qô\u0091\u008eê\u0000/\u009aU\u001d\u008a\u0097Ö)e¬°&\u0083¸\f2TµéO=ÁzD\u0088ÞÃPjë mõçGyQü\u009av(\bv\u0083\u0096\u0005Ü\u009f\u001e\u0012ç\u0094ü.9 \u000b;\u0092½17}Ê´LÕÆIX\u001fÓðU*ô\u008f\u008eî\u0000(\u009aS\u001dÓ\u0097Ü)c¬¶&Í¸\f2^µ§O1ÁzD\u008dÞØPqëªm»ç\u0010yVüßv,\b~\u0083\u0095\u0005Ê\u009f[\u0012²\u0094ã.q \u000b;£½17vÊûLÐÆ\u0012XVÓÿU>ïMb\u0088ä\u009b~5ñã\u008b¯\r\u0006\u0087D\u001a£\u009c-\u0016~©\u0081#Ü¥\r8®²·4\u0014ÎJAÛÛ5]vÐ¼jÄì\u0019g\u00adùês8õS\u0088Ý\u0002\u0091\u0084%\tIs2ýæg\u0087àNjPÔ³QpÛ\u0005EÌÏ\u0091Hh²ï<¼¹A#\u001d\u00ad¼\u0016i\u0090:\u001aÏ\u0084Ü\u0001V\u008bëõª~\fø\u0012bÑïki3Óþ]\u008aÆ]@ïÊ´7}±\u0007;Òô\u0085\u008eî\u00002\u009aK\u001d\u0096\u0097Û)+¬£&Ì¸O2XµèO=ÁqD\u008eÞÔPwëïmïç\by\u0013ü\u009bv.\ba\u0083\u008a\u0005Ì\u009f\u001e\u0012ç\u0094ò.9 _;\u0092½17/Ê LÚÆSX^ÓÿU#ïFb\u0082äË~sñ ô\u0085\u008eî\u00002\u009aK\u001d\u0096\u0097Û)+¬£&Ì¸O2XµèO=ÁqD\u008eÞÔPwëïmúç\u0001yGü\u009av9\b7ôã\u008eî\u0000/\u009aS\u001d\u0096\u0097Ò){¬£&Ð\u0019»cÚí\u0014wxð zõÄRA\u0099Ë¿U ßbXÉ¢\u0019,J©´3î½Lô\u0090\u008eû\u0000:\u009aU\u001d\u0087\u0097\u009f)o¬¾&Ð¸\f2TµñO6ÁmDËÞÄPfë½míç\u000eyPü\u009av8\b7\u0083\u0085\u0005Î\u009f\u0012\u0012«\u0094ö.;ô¬\u008eá\u0000\b\u009aB\u001d\u0081\u0097É)b¬´&Æ¸\u001c2\u007fµîO Á|D\u0084ÞÁPfë½mþç\u0003y\u0013ü\u0088v*\bd\u0083Ã\u0005Ì\u009f\u001a\u0012«\u0094ÿ.: O;×½47fÊ¯LÏÆSXLÓîU%ïUb\u0086äØ~bñ \u008b¿\r\t\u0087R\u001aê\u009c!\u0016|©Ç#Ý¥\n8§²û4MÎ\u000fAµÛ(]gÐ·jÂì\u0019g¤ù¯s,õB\u0088Ó\u0002Ü\u0084j\u001f¹\u0091\u0083+\u000b\u00adT §º;<z·\u0099IÒÃ#F¼ØôRGÔUo\u009eá\"{{þÃpÉ\n\u001a\u008d´\u0007ç\u0099qÒ3¨R&\u009c¼ð;(±}\u000fÚ\u008a\u0011\u00007\u009e¨\u0014ê\u0093Ai\u0091çÂb<øfvÄÍ[KIÁ²_îÚ'P\u009a.Ç¥y#;¹\u00894\u0012²N\b\u0087\u0086¿\u001d%\u009b\u0096\u0011Èì\u001b\u0097\u0006í|c¿ùÇ~\fôJJøÏ2E\u0015Û\u009dQÄÖb,¦¢æ'\u000b½D3ç\u0088<\u000ei\u0084Ñ\u001aÄ\u009f\u000f\u0015©käà\u0007f\u0019ü\u008eq>÷kM§ÃØX\u0002Þ¡Tð©\"/_¥Å;Þ°|6²\u008c\u0095\u0001\u001a\u0087A\u001dþ\u00926èln\u0099ä\u008fy5ÿ\u0090uêÊ\u001f@JÆ\u009b[4ÑoW\u0092\u00ad\u0097ô¬\u008eá\u0000\b\u009aB\u001d\u0081\u0097É)b¬´&Æ¸\u001c2\u007fµîO Á|D\u0084ÞÁPfë½mþç\u0003y\u001büÖvq\b7\u0083\u0098\u0005Òm»\u0017Û\u0099\u0015\u0003p\u0084¬\u000e¤°^5\u0083¿ì!t«f,ÕÖ\u0006X@ÝðGâÉWr\u0080ôÉ~:àqeäï\u0013\u0091D\u001a¹\u009cæ\u0006!\u008b\u009f\rÜ·\u00019b¢¥$\u000b®@S\u0089Õÿ_hÁwJÙÌ\u0002v{û±} çOh\u008d\u0012Ö\u0094&\u001ee\u0083Û\u0005\u0011\u008f\u00000µºû<d¡\u009e+Ã\u00ad,W4Ø¡B\nÄII\u008dóüu-þ\u009a`Øê\u0005ô\u0080\u008eà\u0000.\u009aK\u001d\u0097\u0097\u009f)e¬¸&×¸O2]µîO=Á{DËÞÙPlë»mòç\u0001yJüßv(\b\u007f\u0083\u0082\u0005Ý\u009f\u001a\u0012¤\u0094ç.: Y;\u009e½07{Ê²LÄÆSöU\u008c2\u0002é\u0098\u0096\u001fL\u0095\u0005+¶®c$Pºß0\u0080·5MòÃ\u00adF[Ü\u0010Rµéno!åÇ{\u0094þEtû\nä\u0081^\u0007\u0013\u009dÜ\u0010}\u0096&,å¢\u009b9E¿ä5µÈgN\u001aÄÓZÌÑ>Wëí\u0082`\u001c|H\u0006!\u0088î\u0012\u008f\u0095F\u001f\r¡°$+®\u001b0Öº\u0094=8ÇýIªÌGV\u001fØ°caågoÝñ\u0080tQþ·\u0080¨\u000bW\u008d\u0012\u0017Õ\u009az\u001c,¦÷(\u0092³Y5ö¿ BsÄ\u0012NÌÐÙ[w´ZÎ3@üÚ\u009d]X×Qi¶ìlf\u000eøÂr\u0090õ:\u000fî\u0081ñ\u0004\u001a\u009eYô\u0096\u008eá\u0000:\u009aE\u001d\u009f\u0097Ú)+¬£&Ì¸O2LµõO:ÁkD\u008eÞ\u0097Pwë m»ç\u0003yVü\u008cv(\be\u0083\u008a\u0005ß\u009f\u000f\u0012¨\u0094á.\u007f \u0003;\u0084½67mÊ¨LÄÆ\u0001XVÓéU2ï\u0003b\u009bäÔ~'ñ°\u008b÷\r\n\u0087E\u001aâ\u009c,\u0016o©\u0082#Á¥\u00168¸²ã4\nÎLAÛÛ2]cÐ»jÊì\u0003g¦ù¯s5õH\u0088\u0087\u0002Ö\u0084m\u001f¾\u0091À+\u000e\u00adO îº<<q·\u0098I\u009eÃ9Fïô\u008e\u008eÛ\u0000\u000e\u009a\u0007\u001d\u0086\u0097Ï)o¬¶&×¸\n2\u001bµõO6ÁnD\u009eÞÒPpë»mþç\u0003y\u0013ü\u0099v9\bx\u0083\u008e\u0005\u008f\u009f\u000b\u0012¢\u0094á.6 [;\u009f½&7}ÊºLË:@@7ÎèT\u0089ÓUY\fç¾buè\u0010vÝüÍ{2\u0081í\u000f¨\u008aO\u0010\u0000\u009e¶%m£()Ã·\u008c2Z¸éÆ¨MVËYQÎÜyZ$àçn\u009aõDsñùù\u0004!\u0082Q\bÓ\u0096\u0088\u001d1\u009bô!\u0090¬\u0003*Môï\u008e¯\u00002\u009a@\u001d\u009d\u0097Ð)y¬¾&Í¸\b2\u001aô\u008d\u008eà\u0000{\u009aD\u001d\u009c\u0097Ò)f¬¢&Í¸\u00062XµæO'ÁvD\u0084ÞÙP#ë¿méç\byUü\u0096v'\br\u0083Ã\u0005Î\u009f\u0018\u0012³\u0094ú.) Ná+\u009bL\u0015\u0091\u008fþ\b9\u0082w<Ô¹\u00193z\u00ad\u00ad'ã XZ\u0091Ô×Q`ËrEÇþ\u0010xYòªláéxcÀ\u001dÊ\u0096)\u0010h\u008a¥\u0007\t\u0081\u0002;Ôµû.!\u009d çÍiVóit±þü@HÅ\u009fOíÑ6[\u007fÜÅ&\u0010¨\u0012-§·ù9Z\u0082\u008b\u0004À\u008e/\u00100\u0095ò\u001f/a]ê líö${\u008f\u0086ßü¿riè\u0015oÙå\u008e[=ÞëT\u009dÊD@\rÇ·=b³\u00106Æ¬\u0087\":\u0099ù\u001f¨\u0095]\u000bL\u008eÉ\u0004gzhñËw\u0091íM`ìæ¥\\nÒ\u0013I\u0088ÏzE?¸ö>Ø´B*\u0005¡¬'|\u009d\\\u0010À\u0096\u0085\f;\u0083çù¥\u007f@ô³\u008eà\u0000,\u009aB\u001d\u0081ô´\u008eæ\u00005\u009aC\u001d\u009c\u0097È·¸ÍùC5Ù_^\u0091ÔÜjCï©eÚû\u001eq@öñ\f0\u0082m\u0007\u008eô¢\u008eì\u0000/\u009aN\u001d\u0085\u0097Ö)\u007f¬®ô¢\u008eã\u0000:\u009aU\u001d\u009e\u0088¿òò|=æ\\a\u0087ëÄUzÐ¤ZÅÄ\u0014NFÉûô¨\u008eê\u0000\"\u009a@\u001d\u0086\u0097Þ)y¬³ô¯\u008eà\u00008\u009aF\u001d\u0087\u0097Ö)d¬¹ô°\u008eê\u0000:\u009aU\u001d\u0090\u0097×ôµ\u008eæ\u00009\u009aU\u001d\u0092\u0097Ë)d¬¥ô \u008eà\u00005\u009aI\u001d\u0096\u0097Ü)\u007f¬¾&Õ¸\u00062Oµþô´\u008eæ\u0000=\u009aNô¢\u008eú\u0000?\u009aN\u001d\u009cô®\u008eê\u0000?\u009aN\u001d\u0092\u0097à)y¬¸&Ö¸\u001b2^µõ¹\u0097ÃÃM\u0010×mP²ôª\u008eá\u0000+\u009aR\u001d\u0087\u0097à)f¬²&×¸\u00072Tµãô¶\u008eæ\u00006\u009aH\u001d\u0097\u0097Úô§\u008eà\u0000,\u009aI\u001d\u009f\u0097Ð)j¬³Ò\u0097¨Õ&\u0018¼t;±±æ\u000fR\u008a\u0095\u0000ýf¤\u001cë\u0092*\bV\u008f\u0093\u0005È»w>¿´Ç*\u0004 _'åÝ3Shô©\u008eà\u00009\u009aT\u001d\u0090\u0097×)n¬³&Ö¸\u00032^µõÜÁ¦\u009c(A²45õ¿¡\u0001\u0012\u0084Ï\u000e¬\u0090F\u001a>\u009d\u0084gGé\u001alþö³x\u001cÃÉE\u0099ÏxQ*Ôç^b \u0012«ð-«·{:Ø¼\u0086\u0006LN\u009c4Ûº\u001e e§¶-ï\u0093N\u0016\u0095\u0094ðî§`jú\u0016}\u008e÷\u0081I7ÌäF\u0090Ø]R\u0012Õú/l¡'$\u0096¾\u00890?\u008bá\r²\u0087\u001a\u0019\u001a\u009cÍ\u00166h$ãÑe\u009cÿ\u000brôô»NnÀ\u001a[\u008aÝjW+ªö,\u009f¦\u000e8\u0003³¸5n\u008f\f\u0002Ý\u0084\u008f\u001e>\u0091 ë mZç\u001fz»üfv)ÉÕC\u009aÅJX¸Ò\u0088TR®\u0007!Ã»n=!°í\n\u0082\u008cB\u0007Ó\u0099³\u0013h\u0095\u001bèÉb\u0087ä$ô \u008eç\u0000:\u009aI\u001d\u0094\u0097Ú)X¬£&Â¸\u001b2^µ§O~Á!DËÞÄPwë®mïç\u0002y\u000eø\u0096\u0082Ö\fL\u0096;\u0011ý\u009b\u0095%\u0006 Ï*®´s>\u007fôó\u008e¿\u0000k\u009a\u0017\u001dÁ\u0097\u0086);¬å&\u008e¸_2\u000bµ·OcÁ2DÚÞ\u0087P3ëÿm¶ç_y\u0003üÏv{\b:\u0083Ó\u0005\u009f\u009fC\u0012÷\u0094¦.9 \u0012;\u0095½p7;Ê½LÅ".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2213);
        t = cArr;
        v = -5455410778976055665L;
    }

    private final void i(BluetoothGatt bluetoothGatt) throws Throwable {
        int i = u + 115;
        y = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        com.assaabloy.mobilekeys.api.ble.b.a.e eVar = this.i;
        if (eVar == null) {
            Log4KeysLogger log4KeysLogger = this.j;
            Object[] objArr = new Object[1];
            z(28 - (ViewConfiguration.getTouchSlop() >> 8), (char) (26924 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), (ViewConfiguration.getTapTimeout() >> 16) + 1781, objArr);
            log4KeysLogger.warn(((String) objArr[0]).intern());
            return;
        }
        if (eVar.c()) {
            u = (y + 113) % 128;
            byte[] bArrB = eVar.b();
            Intrinsics.checkNotNull(bArrB);
            b(bluetoothGatt, bArrB);
            return;
        }
        Object[] objArr2 = {this, SessionState.RECEIVE};
        int priority = Thread.currentThread().getPriority();
        a(370984934, Process.myPid(), Process.myPid(), -370984933, (int) Process.getStartElapsedRealtime(), objArr2, priority);
        Log4KeysLogger log4KeysLogger2 = this.j;
        Object[] objArr3 = new Object[1];
        z((ViewConfiguration.getDoubleTapTimeout() >> 16) + 47, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 29279), Color.green(0) + 1809, objArr3);
        log4KeysLogger2.debug(((String) objArr3[0]).intern());
    }

    static void init$0() {
        $$a = new byte[]{31, 35, 35, -21};
        $$b = 117;
    }

    private final UUID o() {
        int i = y + 77;
        u = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNull(this.c.get(this.l));
            throw null;
        }
        UUID uuid = this.c.get(this.l);
        Intrinsics.checkNotNull(uuid);
        UUID uuid2 = uuid;
        u = (y + 11) % 128;
        return uuid2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x017f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0180  */
    private static void z(int i, char c2, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        char c3;
        o oVar = new o();
        long[] jArr = new long[i];
        oVar.a = 0;
        while (true) {
            int i4 = oVar.a;
            if (i4 >= i) {
                break;
            }
            $11 = ($10 + 61) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(t[i2 + i4])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    i3 = -171558535;
                    byte b = (byte) 0;
                    byte b2 = b;
                    c3 = 1;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1218 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (ViewConfiguration.getFadingEdgeLength() >> 16) + 19, (char) ((Process.getThreadPriority(0) + 20) >> 6), 1794125508, false, $$c(b, b2, b2), new Class[]{cls});
                } else {
                    i3 = -171558535;
                    c3 = 1;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j = i4;
                long j2 = v;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c2);
                objArr3[2] = Long.valueOf(j2);
                objArr3[c3] = Long.valueOf(j);
                objArr3[0] = l;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int packedPositionType = 2099 - ExpandableListView.getPackedPositionType(0L);
                    int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 19;
                    char cAxisFromString = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 60987);
                    byte b3 = (byte) ($$b & 3);
                    byte b4 = (byte) (b3 - 1);
                    String str$$c = $$c(b3, b4, b4);
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, fadingEdgeLength, cAxisFromString, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[c3] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(AndroidCharacter.getMirror('0') + 2338, 17 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (View.resolveSize(0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
        $10 = ($11 + 117) % 128;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i) {
                objArr[0] = new String(cArr);
                return;
            }
            cArr[i5] = (char) jArr[i5];
            Object[] objArr5 = {oVar, oVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE4 == null) {
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(Color.alpha(0) + 2386, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 17, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 4678), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
        }
    }

    @Nullable
    protected abstract BluetoothGatt a(@NotNull BluetoothDevice bluetoothDevice, @NotNull BluetoothGattCallback bluetoothGattCallback);

    protected abstract void a(int i);

    protected abstract void a(@NotNull BluetoothGatt bluetoothGatt, int i);

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.e
    public final void a(@NotNull BluetoothGatt bluetoothGatt, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.c cVar) throws Throwable {
        Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        if (bluetoothGatt != this.f) {
            Log4KeysLogger log4KeysLogger = this.j;
            Object[] objArr = new Object[1];
            z(70 - (ViewConfiguration.getTapTimeout() >> 16), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 58208), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr);
            log4KeysLogger.warn(((String) objArr[0]).intern());
            int i = y + 103;
            u = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
            return;
        }
        u = (y + 51) % 128;
        Log4KeysLogger log4KeysLogger2 = this.j;
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        z(16 - (Process.myPid() >> 22), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), 70 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(cVar.getMessage());
        log4KeysLogger2.debug(sb.toString());
        com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar = this.h;
        g();
        this.d.b(bVar, this.r);
        if (cVar.b) {
            j();
            u = (y + 27) % 128;
        }
    }

    protected abstract boolean a(@NotNull BluetoothGatt bluetoothGatt);

    @NotNull
    public final SessionState d() {
        int i = y;
        int i2 = i + 57;
        u = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        SessionState sessionState = this.r;
        int i3 = i + 73;
        u = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 31 / 0;
        }
        return sessionState;
    }

    public final void g() throws Throwable {
        int i = u;
        y = (i + 89) % 128;
        BluetoothGatt bluetoothGatt = this.f;
        if (bluetoothGatt == null) {
            Log4KeysLogger log4KeysLogger = this.j;
            Object[] objArr = new Object[1];
            z((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 51, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 13525), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 177, objArr);
            log4KeysLogger.warn(((String) objArr[0]).intern());
            u = (y + 75) % 128;
            return;
        }
        y = (i + 117) % 128;
        try {
            Thread.sleep(100L);
            Log4KeysLogger log4KeysLogger2 = this.j;
            Object[] objArr2 = new Object[1];
            z(18 - ExpandableListView.getPackedPositionType(0L), (char) (43460 - KeyEvent.normalizeMetaState(0)), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 229, objArr2);
            log4KeysLogger2.debug(((String) objArr2[0]).intern());
            Object[] objArr3 = {this, SessionState.DISCONNECTING};
            int priority = Thread.currentThread().getPriority();
            a(370984934, Process.myPid(), Process.myPid(), -370984933, (int) Process.getStartElapsedRealtime(), objArr3, priority);
            bluetoothGatt.disconnect();
            int i2 = y + 29;
            u = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        } catch (InterruptedException unused) {
        } catch (RuntimeException e2) {
            Log4KeysLogger log4KeysLogger3 = this.j;
            Object[] objArr4 = new Object[1];
            z((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 13, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 246, objArr4);
            log4KeysLogger3.warn(((String) objArr4[0]).intern(), (Throwable) e2);
        }
    }

    public final boolean h() {
        y = (u + 23) % 128;
        if (this.r.isFinal()) {
            return false;
        }
        u = (y + 65) % 128;
        return true;
    }

    public final boolean j() throws Throwable {
        BluetoothGatt bluetoothGatt = this.f;
        if (bluetoothGatt == null) {
            Log4KeysLogger log4KeysLogger = this.j;
            Object[] objArr = new Object[1];
            z(45 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), ImageFormat.getBitsPerPixel(0) + 260, objArr);
            log4KeysLogger.warn(((String) objArr[0]).intern());
            return false;
        }
        try {
            Log4KeysLogger log4KeysLogger2 = this.j;
            StringBuilder sb = new StringBuilder();
            Object[] objArr2 = new Object[1];
            z((ViewConfiguration.getScrollDefaultDelay() >> 16) + 37, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 305, objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(this.r.name());
            sb.append('.');
            log4KeysLogger2.debug(sb.toString());
            if (this.r != SessionState.HANDOVER) {
                Log4KeysLogger log4KeysLogger3 = this.j;
                Object[] objArr3 = new Object[1];
                z(12 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) Color.alpha(0), 342 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr3);
                log4KeysLogger3.debug(((String) objArr3[0]).intern());
                bluetoothGatt.close();
                Object[] objArr4 = {this, SessionState.CLOSED};
                int priority = Thread.currentThread().getPriority();
                a(370984934, Process.myPid(), Process.myPid(), -370984933, (int) Process.getStartElapsedRealtime(), objArr4, priority);
            } else {
                Log4KeysLogger log4KeysLogger4 = this.j;
                Object[] objArr5 = new Object[1];
                z((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 59, (char) (5914 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), 355 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr5);
                log4KeysLogger4.debug(((String) objArr5[0]).intern());
            }
            this.f = null;
            this.n = null;
            BluetoothStateChangeReceiver bluetoothStateChangeReceiver = this.o;
            if (bluetoothStateChangeReceiver != null) {
                y = (u + 105) % 128;
                bluetoothStateChangeReceiver.unRegister();
            }
            this.o = null;
            this.h = null;
            if (this.i != null) {
                u = (y + 79) % 128;
            }
            return true;
        } catch (RuntimeException e2) {
            Log4KeysLogger log4KeysLogger5 = this.j;
            Object[] objArr6 = new Object[1];
            z(14 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), 246 - (ViewConfiguration.getEdgeSlop() >> 16), objArr6);
            log4KeysLogger5.warn(((String) objArr6[0]).intern(), (Throwable) e2);
            this.f = null;
            this.n = null;
            BluetoothStateChangeReceiver bluetoothStateChangeReceiver2 = this.o;
            if (bluetoothStateChangeReceiver2 != null) {
                bluetoothStateChangeReceiver2.unRegister();
            }
            this.o = null;
            this.h = null;
            if (this.i != null) {
            }
            return false;
        } finally {
            this.f = null;
            this.n = null;
            BluetoothStateChangeReceiver bluetoothStateChangeReceiver3 = this.o;
            if (bluetoothStateChangeReceiver3 != null) {
                bluetoothStateChangeReceiver3.unRegister();
            }
            this.o = null;
            this.h = null;
            com.assaabloy.mobilekeys.api.ble.b.a.e eVar = this.i;
            if (eVar != null) {
                y = (u + 113) % 128;
                eVar.a();
            }
            this.i = null;
            this.k = s;
            this.q = false;
        }
    }

    private final void e(BluetoothGatt bluetoothGatt) throws Throwable {
        int i = y + 23;
        u = i % 128;
        if (i % 2 == 0) {
            Object[] objArr = {this, SessionState.CONNECTED};
            int priority = Thread.currentThread().getPriority();
            a(370984934, Process.myPid(), Process.myPid(), -370984933, (int) Process.getStartElapsedRealtime(), objArr, priority);
            com.assaabloy.mobilekeys.api.ble.b.a.d.a aVar = com.assaabloy.mobilekeys.api.ble.b.a.d.a.b;
            throw null;
        }
        Object[] objArr2 = {this, SessionState.CONNECTED};
        int priority2 = Thread.currentThread().getPriority();
        a(370984934, Process.myPid(), Process.myPid(), -370984933, (int) Process.getStartElapsedRealtime(), objArr2, priority2);
        if (this.g == com.assaabloy.mobilekeys.api.ble.b.a.d.a.c) {
            a(bluetoothGatt, this.e.getConnectionPriority());
            u = (y + 65) % 128;
        }
        this.d.b(this.h, this.k);
        c(bluetoothGatt);
    }

    @NotNull
    protected final Context b() {
        int i = y;
        Context context = this.a;
        u = (i + 121) % 128;
        return context;
    }

    @NotNull
    protected final com.assaabloy.mobilekeys.api.ble.b.a.d c() {
        int i = u;
        com.assaabloy.mobilekeys.api.ble.b.a.d dVar = this.e;
        y = (i + 65) % 128;
        return dVar;
    }

    public final void d(@NotNull BluetoothGatt bluetoothGatt, int i) throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        y = (u + 95) % 128;
        Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
        a(i);
        if (this.r != SessionState.REQUESTING_MTU_UPDATE) {
            int i2 = y + 53;
            u = i2 % 128;
            if (i2 % 2 == 0) {
                log4KeysLogger = this.j;
                Object[] objArr = new Object[1];
                z(121 % (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) (Process.myPid() >> 30), 19762 - View.getDefaultSize(0, 1), objArr);
                obj = objArr[0];
            } else {
                log4KeysLogger = this.j;
                Object[] objArr2 = new Object[1];
                z((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 36, (char) (Process.myPid() >> 22), View.getDefaultSize(0, 0) + 1628, objArr2);
                obj = objArr2[0];
            }
            log4KeysLogger.warn(((String) obj).intern());
        } else {
            Object[] objArr3 = {this, SessionState.MTU_UPDATED};
            int priority = Thread.currentThread().getPriority();
            a(370984934, Process.myPid(), Process.myPid(), -370984933, (int) Process.getStartElapsedRealtime(), objArr3, priority);
            j(bluetoothGatt);
        }
        this.q = true;
    }

    private final void b(BluetoothGatt bluetoothGatt, byte[] bArr) throws Throwable {
        y = (u + 23) % 128;
        Object[] objArr = {this, SessionState.TRANSMIT};
        int priority = Thread.currentThread().getPriority();
        a(370984934, Process.myPid(), Process.myPid(), -370984933, (int) Process.getStartElapsedRealtime(), objArr, priority);
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.m;
        if (bluetoothGattCharacteristic != null) {
            y = (u + 95) % 128;
            if (Build.VERSION.SDK_INT >= 33) {
                u = (y + 19) % 128;
                if (bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic, bArr, 1) != 0) {
                    StringBuilder sb = new StringBuilder();
                    Object[] objArr2 = new Object[1];
                    z((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 45, (char) (6181 - View.resolveSizeAndState(0, 0, 0)), ExpandableListView.getPackedPositionType(0L) + 461, objArr2);
                    sb.append(((String) objArr2[0]).intern());
                    sb.append(HexUtils.toHex(bArr));
                    throw new com.assaabloy.mobilekeys.api.ble.b.a.c(sb.toString(), true);
                }
            } else {
                bluetoothGattCharacteristic.setValue(bArr);
                if (!bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic)) {
                    StringBuilder sb2 = new StringBuilder();
                    Object[] objArr3 = new Object[1];
                    z((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 44, (char) (6180 - ((byte) KeyEvent.getModifierMetaStateMask())), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 461, objArr3);
                    sb2.append(((String) objArr3[0]).intern());
                    sb2.append(HexUtils.toHex(bArr));
                    throw new com.assaabloy.mobilekeys.api.ble.b.a.c(sb2.toString(), true);
                }
            }
            Log4KeysLogger log4KeysLogger = this.j;
            Object[] objArr4 = new Object[1];
            z((ViewConfiguration.getEdgeSlop() >> 16) + 31, (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 3579), 507 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr4);
            log4KeysLogger.debug(((String) objArr4[0]).intern(), HexUtils.toHex(bArr));
            return;
        }
        Object[] objArr5 = new Object[1];
        z(48 - View.resolveSizeAndState(0, 0, 0), (char) (Color.argb(0, 0, 0, 0) + 38783), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 412, objArr5);
        throw new com.assaabloy.mobilekeys.api.ble.b.a.c(((String) objArr5[0]).intern(), true);
    }

    public final boolean c(@NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.e eVar, @Nullable BluetoothGattCallback bluetoothGattCallback) throws Throwable {
        u = (y + 33) % 128;
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.j;
        Object[] objArr = new Object[1];
        z(30 - Color.red(0), (char) (Process.myTid() >> 22), 86 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), bVar.address());
        this.i = eVar;
        if (!eVar.e(bVar)) {
            Log4KeysLogger log4KeysLogger2 = this.j;
            Object[] objArr2 = new Object[1];
            z(View.MeasureSpec.makeMeasureSpec(0, 0) + 27, (char) (Process.myTid() >> 22), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 117, objArr2);
            log4KeysLogger2.warn(((String) objArr2[0]).intern());
            return false;
        }
        a(370984934, Process.myPid(), Process.myPid(), -370984933, (int) Process.getStartElapsedRealtime(), new Object[]{this, SessionState.CONNECTING}, Thread.currentThread().getPriority());
        Context context = this.a;
        String strAddress = bVar.address();
        Intrinsics.checkNotNullExpressionValue(strAddress, ResidentOffersDataFactory.EMPTY_STRING);
        BluetoothDevice bluetoothDevice = (BluetoothDevice) a(-878874575, Process.myUid(), (int) Runtime.getRuntime().totalMemory(), 878874575, (int) Process.getElapsedCpuTime(), new Object[]{context, strAddress}, (int) Runtime.getRuntime().freeMemory());
        com.assaabloy.mobilekeys.api.ble.b.d.d.e eVarC = c(bluetoothGattCallback);
        this.n = eVarC;
        this.k--;
        BluetoothGatt bluetoothGattA = a(bluetoothDevice, eVarC);
        if (bluetoothGattA != null) {
            u = (y + 63) % 128;
            this.f = bluetoothGattA;
            BluetoothStateChangeReceiver bluetoothStateChangeReceiver = new BluetoothStateChangeReceiver(new e(bluetoothGattA), this.a);
            bluetoothStateChangeReceiver.register();
            this.o = bluetoothStateChangeReceiver;
            eVar.e(new com.assaabloy.mobilekeys.common.c.c.e(new d(bluetoothGattA, eVar), new a()));
            this.h = bVar;
            if (this.g == com.assaabloy.mobilekeys.api.ble.b.a.d.a.b) {
                a(bluetoothGattA, this.e.getConnectionPriority());
            }
            return true;
        }
        Log4KeysLogger log4KeysLogger3 = this.j;
        Object[] objArr3 = new Object[1];
        z(TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 34, (char) (35704 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 143, objArr3);
        log4KeysLogger3.warn(((String) objArr3[0]).intern());
        return false;
    }

    private final UUID i() {
        int i = y + 91;
        u = i % 128;
        int i2 = i % 2;
        UUID uuid = this.l;
        Intrinsics.checkNotNull(uuid);
        if (i2 == 0) {
            throw null;
        }
        y = (u + 61) % 128;
        return uuid;
    }

    public final void d(@NotNull BluetoothGatt bluetoothGatt, @NotNull byte[] bArr) throws Throwable {
        u = (y + 31) % 128;
        Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        if (!g(bluetoothGatt)) {
            Log4KeysLogger log4KeysLogger = this.j;
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            z(43 - ExpandableListView.getPackedPositionGroup(0L), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 52951), (ViewConfiguration.getJumpTapTimeout() >> 16) + 1664, objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(HexUtils.toHex(bArr));
            Object[] objArr2 = new Object[1];
            z(12 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) ExpandableListView.getPackedPositionGroup(0L), 1707 - View.MeasureSpec.getMode(0), objArr2);
            sb.append(((String) objArr2[0]).intern());
            log4KeysLogger.warn(sb.toString());
            int i = y + 103;
            u = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
            return;
        }
        com.assaabloy.mobilekeys.api.ble.b.a.e eVar = this.i;
        if (eVar != null) {
            y = (u + 35) % 128;
            eVar.e();
            Log4KeysLogger log4KeysLogger2 = this.j;
            Object[] objArr3 = new Object[1];
            z(31 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 5546), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1750, objArr3);
            log4KeysLogger2.debug(((String) objArr3[0]).intern(), HexUtils.toHex(bArr));
            eVar.a(bArr);
            i(bluetoothGatt);
            return;
        }
        Log4KeysLogger log4KeysLogger3 = this.j;
        Object[] objArr4 = new Object[1];
        z(31 - Drawable.resolveOpacity(0, 0), (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (ViewConfiguration.getScrollBarSize() >> 8) + 1718, objArr4);
        log4KeysLogger3.warn(((String) objArr4[0]).intern());
    }

    public final void e(@NotNull BluetoothGatt bluetoothGatt, int i) throws Throwable {
        int i2 = y + 111;
        u = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
            if (!h()) {
                int i3 = u + 83;
                y = i3 % 128;
                if (i3 % 2 != 0) {
                    Log4KeysLogger log4KeysLogger = this.j;
                    Object[] objArr = new Object[1];
                    z(122 << (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (26451 >>> ExpandableListView.getPackedPositionGroup(1L)), 13100 >>> (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr);
                    log4KeysLogger.warn(((String) objArr[0]).intern());
                    return;
                }
                Log4KeysLogger log4KeysLogger2 = this.j;
                Object[] objArr2 = new Object[1];
                z((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 57, (char) (ExpandableListView.getPackedPositionGroup(0L) + 25494), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1260, objArr2);
                log4KeysLogger2.warn(((String) objArr2[0]).intern());
                return;
            }
            Log4KeysLogger log4KeysLogger3 = this.j;
            Object[] objArr3 = new Object[1];
            z(Color.red(0) + 26, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), KeyEvent.normalizeMetaState(0) + 1319, objArr3);
            log4KeysLogger3.debug(((String) objArr3[0]).intern(), GattErrors.gattStatusToMessage(i));
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i4 = (int) Runtime.getRuntime().totalMemory();
            a(326567917, (int) Thread.currentThread().getId(), Process.myUid(), -326567914, i4, new Object[]{this, bluetoothGatt}, iMaxMemory);
            Object[] objArr4 = {this, SessionState.DISCOVERED};
            int priority = Thread.currentThread().getPriority();
            a(370984934, Process.myPid(), Process.myPid(), -370984933, (int) Process.getStartElapsedRealtime(), objArr4, priority);
            if (this.q || !a(bluetoothGatt)) {
                y = (u + 13) % 128;
                j(bluetoothGatt);
                return;
            }
            return;
        }
        Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
        h();
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0765  */
    public static /* synthetic */ Object a(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i10) throws Throwable {
        Object next;
        Object objInvoke;
        Object obj;
        int i11 = ~i;
        int i12 = ~i10;
        int i13 = ~(i11 | i12);
        int i14 = ~i4;
        int i15 = i13 | (~(i14 | i10));
        int i16 = (~(i10 | i11)) | (~(i12 | i14));
        int i17 = ~(i | i4);
        int i18 = i16 | i17;
        int i19 = i17 | i15;
        int i20 = i + i4 + i5 + ((-1585779005) * i2) + (640148872 * i3);
        int i21 = i20 * i20;
        int i22 = (i * (-1291220770)) + 263398195 + (i4 * (-1291220770)) + (i15 * (-1802)) + (i18 * (-901)) + (i19 * 901) + ((-1291221671) * i5) + ((-1079815989) * i2) + (669414472 * i3) + (i21 * 145489920);
        int i23 = (i * 308833806) + 153878528 + (308833806 * i4) + ((-448846874) * i15) + ((-224423437) * i18) + (224423437 * i19) + (84410368 * i5) + (1159200768 * i2) + ((-734003200) * i3) + (2089549824 * i21) + (i22 * i22 * (-1699479552));
        if (i23 == 1) {
            b bVar = (b) objArr[0];
            SessionState sessionState = (SessionState) objArr[1];
            Intrinsics.checkNotNullParameter(sessionState, ResidentOffersDataFactory.EMPTY_STRING);
            Log4KeysLogger log4KeysLogger = bVar.j;
            StringBuilder sb = new StringBuilder();
            Object[] objArr2 = new Object[1];
            z(20 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), (ViewConfiguration.getScrollBarSize() >> 8) + 2145, objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(bVar.r.name());
            Object[] objArr3 = new Object[1];
            z(11 - Color.blue(0), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 3194), 2166 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr3);
            sb.append(((String) objArr3[0]).intern());
            sb.append(sessionState.name());
            log4KeysLogger.debug(sb.toString());
            bVar.r = sessionState;
            bVar.d.b(sessionState);
            u = (y + 9) % 128;
            return null;
        }
        if (i23 == 2) {
            b bVar2 = (b) objArr[0];
            int iIntValue = ((Number) objArr[1]).intValue();
            int i24 = (u + 115) % 128;
            y = i24;
            if (iIntValue != 0) {
                u = (i24 + 71) % 128;
                com.assaabloy.mobilekeys.api.ble.b.a.e eVar = bVar2.i;
                if (eVar == null || !eVar.h()) {
                    bVar2.d.b(bVar2.h, bVar2.r);
                } else {
                    bVar2.d.d(bVar2.h, bVar2.r);
                }
            } else {
                bVar2.d.d(bVar2.h, bVar2.r);
            }
            a(370984934, Process.myPid(), Process.myPid(), -370984933, (int) Process.getStartElapsedRealtime(), new Object[]{bVar2, SessionState.DISCONNECTED}, Thread.currentThread().getPriority());
            bVar2.j();
            return null;
        }
        if (i23 == 3) {
            b bVar3 = (b) objArr[0];
            BluetoothGatt bluetoothGatt = (BluetoothGatt) objArr[1];
            u = (y + 93) % 128;
            Iterator<T> it = bVar3.c.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                y = (u + 21) % 128;
                next = it.next();
                if (bluetoothGatt.getService((UUID) next) != null) {
                    int i25 = (u + 31) % 128;
                    y = i25;
                    u = (i25 + 37) % 128;
                    break;
                }
                y = (u + 103) % 128;
            }
            if (next != null) {
                bVar3.l = (UUID) next;
                return null;
            }
            Log4KeysLogger log4KeysLogger2 = bVar3.j;
            Object[] objArr4 = new Object[1];
            z((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 93, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1131, objArr4);
            log4KeysLogger2.error(((String) objArr4[0]).intern());
            Object[] objArr5 = new Object[1];
            z(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 35, (char) (9909 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), 1225 - ImageFormat.getBitsPerPixel(0), objArr5);
            throw new com.assaabloy.mobilekeys.api.ble.b.a.c(((String) objArr5[0]).intern());
        }
        if (i23 == 4) {
            return a(objArr);
        }
        if (i23 != 5) {
            Context context = (Context) objArr[0];
            String str = (String) objArr[1];
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, ResidentOffersDataFactory.EMPTY_STRING);
            c cVar = new c(applicationContext);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(BluetoothManager.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(PowerManager.class))) {
                Object[] objArr6 = new Object[1];
                z(5 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), (Process.myPid() >> 22) + 1856, objArr6);
                objInvoke = cVar.invoke(((String) objArr6[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(WindowManager.class))) {
                Object[] objArr7 = new Object[1];
                z(5 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), 1861 - (Process.myTid() >> 22), objArr7);
                objInvoke = cVar.invoke(((String) objArr7[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(LayoutInflater.class))) {
                u = (y + 37) % 128;
                Object[] objArr8 = new Object[1];
                z(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 15, (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 17175), 1867 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr8);
                objInvoke = cVar.invoke(((String) objArr8[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ActivityManager.class))) {
                Object[] objArr9 = new Object[1];
                z(8 - Color.alpha(0), (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), 1883 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr9);
                objInvoke = cVar.invoke(((String) objArr9[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(AlarmManager.class))) {
                int i26 = u + 71;
                y = i26 % 128;
                if (i26 % 2 != 0) {
                    Object[] objArr10 = new Object[1];
                    z(AndroidCharacter.getMirror('x') * '\\', (char) View.combineMeasuredStates(1, 0), 5091 - (ViewConfiguration.getFadingEdgeLength() >>> 85), objArr10);
                    obj = objArr10[0];
                    objInvoke = cVar.invoke(((String) obj).intern());
                } else {
                    Object[] objArr11 = new Object[1];
                    z('5' - AndroidCharacter.getMirror('0'), (char) View.combineMeasuredStates(0, 0), (ViewConfiguration.getFadingEdgeLength() >> 16) + 1890, objArr11);
                    objInvoke = cVar.invoke(((String) objArr11[0]).intern());
                }
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(NotificationManager.class))) {
                Object[] objArr12 = new Object[1];
                z(12 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (31762 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), 1894 - ExpandableListView.getPackedPositionChild(0L), objArr12);
                objInvoke = cVar.invoke(((String) objArr12[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(KeyguardManager.class))) {
                u = (y + 117) % 128;
                Object[] objArr13 = new Object[1];
                z((ViewConfiguration.getKeyRepeatDelay() >> 16) + 8, (char) (ViewConfiguration.getEdgeSlop() >> 16), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1907, objArr13);
                objInvoke = cVar.invoke(((String) objArr13[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(LocationManager.class))) {
                int i27 = y + 3;
                u = i27 % 128;
                if (i27 % 2 == 0) {
                    Object[] objArr14 = new Object[1];
                    z(51 >> TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 3996 << TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, (char) 4), objArr14);
                    obj = objArr14[0];
                    objInvoke = cVar.invoke(((String) obj).intern());
                } else {
                    Object[] objArr15 = new Object[1];
                    z(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 8, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1916, objArr15);
                    objInvoke = cVar.invoke(((String) objArr15[0]).intern());
                }
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(SearchManager.class))) {
                Object[] objArr16 = new Object[1];
                z(7 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 1923 - (Process.myTid() >> 22), objArr16);
                objInvoke = cVar.invoke(((String) objArr16[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Vibrator.class))) {
                u = (y + 51) % 128;
                Object[] objArr17 = new Object[1];
                z((KeyEvent.getMaxKeyCode() >> 16) + 8, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), KeyEvent.getDeadChar(0, 0) + 1929, objArr17);
                objInvoke = cVar.invoke(((String) objArr17[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ConnectivityManager.class))) {
                y = (u + 1) % 128;
                Object[] objArr18 = new Object[1];
                z(12 - Color.blue(0), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), 1937 - (ViewConfiguration.getTouchSlop() >> 8), objArr18);
                objInvoke = cVar.invoke(((String) objArr18[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(WifiManager.class))) {
                Object[] objArr19 = new Object[1];
                z((-16777212) - Color.rgb(0, 0, 0), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 1949 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), objArr19);
                objInvoke = cVar.invoke(((String) objArr19[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(AudioManager.class))) {
                Object[] objArr20 = new Object[1];
                z(5 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (ImageFormat.getBitsPerPixel(0) + 1), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1953, objArr20);
                objInvoke = cVar.invoke(((String) objArr20[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(MediaRouter.class))) {
                u = (y + 5) % 128;
                Object[] objArr21 = new Object[1];
                z(Color.argb(0, 0, 0, 0) + 12, (char) (ViewConfiguration.getWindowTouchSlop() >> 8), 1958 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr21);
                objInvoke = cVar.invoke(((String) objArr21[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(TelephonyManager.class))) {
                Object[] objArr22 = new Object[1];
                z(6 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 19747), MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1971, objArr22);
                objInvoke = cVar.invoke(((String) objArr22[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(InputMethodManager.class))) {
                Object[] objArr23 = new Object[1];
                z(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 12, (char) View.MeasureSpec.makeMeasureSpec(0, 0), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1974, objArr23);
                objInvoke = cVar.invoke(((String) objArr23[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UiModeManager.class))) {
                Object[] objArr24 = new Object[1];
                z(6 - View.combineMeasuredStates(0, 0), (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), AndroidCharacter.getMirror('0') + 1939, objArr24);
                objInvoke = cVar.invoke(((String) objArr24[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(DownloadManager.class))) {
                u = (y + 35) % 128;
                Object[] objArr25 = new Object[1];
                z(View.resolveSizeAndState(0, 0, 0) + 8, (char) Color.argb(0, 0, 0, 0), (ViewConfiguration.getLongPressTimeout() >> 16) + 1993, objArr25);
                objInvoke = cVar.invoke(((String) objArr25[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(BluetoothManager.class))) {
                int i28 = u + 117;
                y = i28 % 128;
                if (i28 % 2 != 0) {
                    Object[] objArr26 = new Object[1];
                    z(6 >>> (ViewConfiguration.getEdgeSlop() >>> 67), (char) (16448 << (ViewConfiguration.getTapTimeout() - 92)), 25679 - ((byte) KeyEvent.getModifierMetaStateMask()), objArr26);
                    obj = objArr26[0];
                    objInvoke = cVar.invoke(((String) obj).intern());
                } else {
                    Object[] objArr27 = new Object[1];
                    z(9 - (ViewConfiguration.getEdgeSlop() >> 16), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 9782), 2000 - ((byte) KeyEvent.getModifierMetaStateMask()), objArr27);
                    objInvoke = cVar.invoke(((String) objArr27[0]).intern());
                }
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(BatteryManager.class))) {
                Object[] objArr28 = new Object[1];
                z(15 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) (37381 - ExpandableListView.getPackedPositionType(0L)), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 2011, objArr28);
                objInvoke = cVar.invoke(((String) objArr28[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JobScheduler.class))) {
                Object[] objArr29 = new Object[1];
                z(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 13, (char) View.MeasureSpec.makeMeasureSpec(0, 0), Color.rgb(0, 0, 0) + 16779240, objArr29);
                objInvoke = cVar.invoke(((String) objArr29[0]).intern());
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(SubscriptionManager.class))) {
                Object[] objArr30 = new Object[1];
                z((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 29, (char) (10358 - View.combineMeasuredStates(0, 0)), 2036 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), objArr30);
                objInvoke = cVar.invoke(((String) objArr30[0]).intern());
            } else {
                if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(NetworkStatsManager.class))) {
                    String simpleName = Reflection.getOrCreateKotlinClass(BluetoothManager.class).getSimpleName();
                    Intrinsics.checkNotNull(simpleName);
                    throw new i(simpleName);
                }
                int i29 = u + 55;
                y = i29 % 128;
                if (i29 % 2 != 0) {
                    Object[] objArr31 = new Object[1];
                    z(View.resolveSize(1, 0) + 41, (char) ((-16729551) >>> Color.rgb(1, 1, 1)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 4163, objArr31);
                    obj = objArr31[0];
                    objInvoke = cVar.invoke(((String) obj).intern());
                } else {
                    Object[] objArr32 = new Object[1];
                    z(View.resolveSize(0, 0) + 8, (char) ((-16729551) - Color.rgb(0, 0, 0)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 2066, objArr32);
                    objInvoke = cVar.invoke(((String) objArr32[0]).intern());
                }
            }
            if (objInvoke == null) {
                Object[] objArr33 = new Object[1];
                z(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 72, (char) (View.resolveSize(0, 0) + 24669), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 2073, objArr33);
                throw new NullPointerException(((String) objArr33[0]).intern());
            }
            BluetoothDevice remoteDevice = ((BluetoothManager) objInvoke).getAdapter().getRemoteDevice(str);
            Intrinsics.checkNotNullExpressionValue(remoteDevice, ResidentOffersDataFactory.EMPTY_STRING);
            return remoteDevice;
        }
        return e(objArr);
    }

    private final boolean g(BluetoothGatt bluetoothGatt) {
        u = (y + 37) % 128;
        String address = bluetoothGatt.getDevice().getAddress();
        com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar = this.h;
        boolean zAreEqual = Intrinsics.areEqual(address, bVar != null ? bVar.address() : null);
        u = (y + 45) % 128;
        return zAreEqual;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        if (r14.k > 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        if (r14.k > 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        r2 = r14.j;
        r12 = new java.lang.Object[1];
        z((android.graphics.PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (android.graphics.PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 40, (char) (android.view.ViewConfiguration.getScrollBarSize() >> 8), android.widget.ExpandableListView.getPackedPositionType(0) + 859, r12);
        r2.warn(((java.lang.String) r12[0]).intern(), com.assaabloy.mobilekeys.api.ble.util.GattErrors.gattConnectionStatusToMessage(r15));
        r1.a();
        r0.disconnect();
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0074, code lost:
    
        if (r14.k != 1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0076, code lost:
    
        r15 = r14.j;
        r8 = new java.lang.Object[1];
        z(71 - (android.view.ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) (android.widget.ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), 899 - android.graphics.Color.blue(0), r8);
        r15.warn(((java.lang.String) r8[0]).intern());
        java.lang.Thread.sleep(200);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a2, code lost:
    
        com.assaabloy.mobilekeys.api.ble.b.d.d.b.u = (com.assaabloy.mobilekeys.api.ble.b.d.d.b.y + 23) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ab, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ac, code lost:
    
        r0 = r14.j;
        r5 = new java.lang.Object[1];
        z((android.view.ViewConfiguration.getScrollDefaultDelay() >> 16) + 37, (char) (64975 - (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16) + 970, r5);
        r0.error(((java.lang.String) r5[0]).intern(), (java.lang.Throwable) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e0, code lost:
    
        r15 = r14.j;
        r7 = new java.lang.Object[1];
        z(44 - android.text.TextUtils.indexOf((java.lang.CharSequence) com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) android.graphics.Color.green(0), 1007 - android.graphics.Color.alpha(0), r7);
        r0 = ((java.lang.String) r7[0]).intern();
        r1 = com.assaabloy.mobilekeys.api.ble.b.d.d.b.s;
        r15.error(r0, java.lang.Integer.valueOf(r1));
        r12 = new java.lang.Object[]{r14, com.assaabloy.mobilekeys.api.ble.SessionState.DISCONNECTED};
        r13 = java.lang.Thread.currentThread().getPriority();
        a(370984934, android.os.Process.myPid(), android.os.Process.myPid(), -370984933, (int) android.os.Process.getStartElapsedRealtime(), r12, r13);
        r14.k = r1;
        r15 = new java.lang.StringBuilder();
        r7 = new java.lang.Object[1];
        z(24 - android.text.TextUtils.getCapsMode(com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (android.view.ViewConfiguration.getTapTimeout() >> 16), android.text.TextUtils.indexOf((java.lang.CharSequence) com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1053, r7);
        r15.append(((java.lang.String) r7[0]).intern());
        r15.append(r1);
        r3 = new java.lang.Object[1];
        z(9 - (android.view.ViewConfiguration.getPressedStateDuration() >> 16), (char) android.view.View.getDefaultSize(0, 0), android.text.TextUtils.indexOf(com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING, com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1076, r3);
        r15.append(((java.lang.String) r3[0]).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0186, code lost:
    
        throw new com.assaabloy.mobilekeys.api.ble.b.a.c(r15.toString(), true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void b(int r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.b.b(int):void");
    }

    public final void e(@NotNull SessionState sessionState) throws Throwable {
        int priority = Thread.currentThread().getPriority();
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        a(370984934, Process.myPid(), Process.myPid(), -370984933, startElapsedRealtime, new Object[]{this, sessionState}, priority);
    }

    private final com.assaabloy.mobilekeys.api.ble.b.d.d.e c(BluetoothGattCallback bluetoothGattCallback) {
        com.assaabloy.mobilekeys.api.ble.b.d.d.d dVar = new com.assaabloy.mobilekeys.api.ble.b.d.d.d(this.b, this, bluetoothGattCallback);
        int i = y + 39;
        u = i % 128;
        if (i % 2 != 0) {
            return dVar;
        }
        throw null;
    }

    public final void d(@NotNull BluetoothGatt bluetoothGatt) throws Throwable {
        int i = y + 121;
        u = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
            i(bluetoothGatt);
            int i2 = y + 25;
            u = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            return;
        }
        Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
        i(bluetoothGatt);
        throw null;
    }

    @Nullable
    protected final com.assaabloy.mobilekeys.api.ble.b.a.e e() {
        Object[] objArr = {this};
        int priority = Thread.currentThread().getPriority();
        return (com.assaabloy.mobilekeys.api.ble.b.a.e) a(800067826, new Random().nextInt(), (int) Process.getStartUptimeMillis(), -800067822, Process.myTid(), objArr, priority);
    }

    public final void c(@NotNull BluetoothGatt bluetoothGatt, int i, int i2) throws Throwable {
        u = (y + 63) % 128;
        Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
        if (!g(bluetoothGatt)) {
            u = (y + 77) % 128;
            Log4KeysLogger log4KeysLogger = this.j;
            Object[] objArr = new Object[1];
            z(83 - Color.blue(0), (char) (51704 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), 537 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr);
            log4KeysLogger.warn(((String) objArr[0]).intern());
            return;
        }
        if (!h()) {
            Log4KeysLogger log4KeysLogger2 = this.j;
            Object[] objArr2 = new Object[1];
            z((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 69, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 28165), 620 - Color.argb(0, 0, 0, 0), objArr2);
            log4KeysLogger2.warn(((String) objArr2[0]).intern());
            return;
        }
        Log4KeysLogger log4KeysLogger3 = this.j;
        Object[] objArr3 = new Object[1];
        z((ViewConfiguration.getScrollBarSize() >> 8) + 26, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 10164), 690 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr3);
        log4KeysLogger3.debug(((String) objArr3[0]).intern(), this.r.toString(), GattErrors.connectionStateToString(i2));
        if (i2 == 2) {
            int i3 = y;
            u = (i3 + 13) % 128;
            if (i == 0) {
                int i4 = i3 + 37;
                u = i4 % 128;
                if (i4 % 2 != 0) {
                    e(bluetoothGatt);
                    return;
                } else {
                    e(bluetoothGatt);
                    throw null;
                }
            }
        }
        if (i2 == 0 && this.r.canReconnect()) {
            int i5 = u + 93;
            y = i5 % 128;
            if (i5 % 2 == 0) {
                b(i);
                return;
            } else {
                b(i);
                throw null;
            }
        }
        if (i2 == 0) {
            Object[] objArr4 = {this, Integer.valueOf(i)};
            int iMyUid = Process.myUid();
            a(70538756, (int) Runtime.getRuntime().freeMemory(), new Random().nextInt(238622665), -70538754, (int) SystemClock.elapsedRealtime(), objArr4, iMyUid);
            return;
        }
        Log4KeysLogger log4KeysLogger4 = this.j;
        StringBuilder sb = new StringBuilder();
        Object[] objArr5 = new Object[1];
        z(Color.rgb(0, 0, 0) + 16777247, (char) Color.green(0), 716 - Color.green(0), objArr5);
        sb.append(((String) objArr5[0]).intern());
        sb.append(i2);
        log4KeysLogger4.warn(sb.toString());
    }

    private final void d(int i) throws Throwable {
        Object[] objArr = {this, Integer.valueOf(i)};
        int iMyUid = Process.myUid();
        a(70538756, (int) Runtime.getRuntime().freeMemory(), new Random().nextInt(238622665), -70538754, (int) SystemClock.elapsedRealtime(), objArr, iMyUid);
    }

    private final void b(BluetoothGatt bluetoothGatt) throws Throwable {
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int i = (int) Runtime.getRuntime().totalMemory();
        a(326567917, (int) Thread.currentThread().getId(), Process.myUid(), -326567914, i, new Object[]{this, bluetoothGatt}, iMaxMemory);
    }

    private final void j(BluetoothGatt bluetoothGatt) throws Throwable {
        UUID uuidO = o();
        BluetoothGattService service = bluetoothGatt.getService(i());
        if (service == null) {
            Object[] objArr = new Object[1];
            z(67 - Color.red(0), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 39227), 1345 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr);
            throw new com.assaabloy.mobilekeys.api.ble.b.a.c(((String) objArr[0]).intern(), true);
        }
        y = (u + 123) % 128;
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(uuidO);
        if (characteristic != null) {
            this.m = characteristic;
            characteristic.setWriteType(1);
            Log4KeysLogger log4KeysLogger = this.j;
            StringBuilder sb = new StringBuilder();
            Object[] objArr2 = new Object[1];
            z(41 - ImageFormat.getBitsPerPixel(0), (char) (Drawable.resolveOpacity(0, 0) + 723), 1449 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(uuidO);
            log4KeysLogger.debug(sb.toString());
            bluetoothGatt.setCharacteristicNotification(characteristic, true);
            UUID uuid = p;
            BluetoothGattDescriptor descriptor = characteristic.getDescriptor(uuid);
            Log4KeysLogger log4KeysLogger2 = this.j;
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr3 = new Object[1];
            z(39 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35036), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1491, objArr3);
            sb2.append(((String) objArr3[0]).intern());
            sb2.append(descriptor.getCharacteristic().getUuid());
            log4KeysLogger2.debug(sb2.toString());
            if (Build.VERSION.SDK_INT >= 33) {
                int iWriteDescriptor = bluetoothGatt.writeDescriptor(descriptor, BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                Log4KeysLogger log4KeysLogger3 = this.j;
                StringBuilder sb3 = new StringBuilder();
                Object[] objArr4 = new Object[1];
                z(15 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 16590), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1529, objArr4);
                sb3.append(((String) objArr4[0]).intern());
                sb3.append(iWriteDescriptor);
                log4KeysLogger3.debug(sb3.toString());
                if (iWriteDescriptor == 0) {
                    u = (y + 53) % 128;
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    Object[] objArr5 = new Object[1];
                    z(82 - View.combineMeasuredStates(0, 0), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 1547 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), objArr5);
                    sb4.append(((String) objArr5[0]).intern());
                    sb4.append(uuid);
                    throw new com.assaabloy.mobilekeys.api.ble.b.a.c(sb4.toString());
                }
            } else {
                descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(descriptor);
                Log4KeysLogger log4KeysLogger4 = this.j;
                StringBuilder sb5 = new StringBuilder();
                Object[] objArr6 = new Object[1];
                z(16 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (ExpandableListView.getPackedPositionType(0L) + 16590), 1530 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr6);
                sb5.append(((String) objArr6[0]).intern());
                sb5.append(zWriteDescriptor);
                log4KeysLogger4.debug(sb5.toString());
                if (!zWriteDescriptor) {
                    StringBuilder sb6 = new StringBuilder();
                    Object[] objArr7 = new Object[1];
                    z(AndroidCharacter.getMirror('0') + '\"', (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1), MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1547, objArr7);
                    sb6.append(((String) objArr7[0]).intern());
                    sb6.append(uuid);
                    throw new com.assaabloy.mobilekeys.api.ble.b.a.c(sb6.toString());
                }
            }
            Object[] objArr8 = {this, SessionState.SUBSCRIBING};
            int priority = Thread.currentThread().getPriority();
            a(370984934, Process.myPid(), Process.myPid(), -370984933, (int) Process.getStartElapsedRealtime(), objArr8, priority);
            return;
        }
        StringBuilder sb7 = new StringBuilder();
        Object[] objArr9 = new Object[1];
        z(37 - Color.red(0), (char) View.MeasureSpec.getMode(0), 1412 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr9);
        sb7.append(((String) objArr9[0]).intern());
        sb7.append(uuidO);
        throw new com.assaabloy.mobilekeys.api.ble.b.a.c(sb7.toString(), true);
    }

    private final void c(BluetoothGatt bluetoothGatt) throws Throwable {
        y = (u + 7) % 128;
        Log4KeysLogger log4KeysLogger = this.j;
        Object[] objArr = new Object[1];
        z(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 18, (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 60732), (ViewConfiguration.getEdgeSlop() >> 16) + 1085, objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        if (bluetoothGatt.discoverServices()) {
            Object[] objArr2 = {this, SessionState.DISCOVERING};
            int priority = Thread.currentThread().getPriority();
            a(370984934, Process.myPid(), Process.myPid(), -370984933, (int) Process.getStartElapsedRealtime(), objArr2, priority);
            int i = y + 121;
            u = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
            return;
        }
        Object[] objArr3 = new Object[1];
        z('N' - AndroidCharacter.getMirror('0'), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), 1102 - ((Process.getThreadPriority(0) + 20) >> 6), objArr3);
        throw new com.assaabloy.mobilekeys.api.ble.b.a.c(((String) objArr3[0]).intern(), true);
    }

    public final void c(@NotNull Function1<? super BluetoothGatt, Unit> function1) {
        int i = y + 109;
        u = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, ResidentOffersDataFactory.EMPTY_STRING);
            function1.invoke(this.f);
        } else {
            Intrinsics.checkNotNullParameter(function1, ResidentOffersDataFactory.EMPTY_STRING);
            function1.invoke(this.f);
            throw null;
        }
    }

    private static BluetoothDevice c(Context context, String str) {
        Object[] objArr = {context, str};
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        return (BluetoothDevice) a(-878874575, Process.myUid(), (int) Runtime.getRuntime().totalMemory(), 878874575, (int) Process.getElapsedCpuTime(), objArr, iFreeMemory);
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        b bVar = (b) objArr[0];
        int i = u + 21;
        int i2 = i % 128;
        y = i2;
        int i3 = i % 2;
        com.assaabloy.mobilekeys.api.ble.b.a.e eVar = bVar.i;
        if (i3 != 0) {
            throw null;
        }
        int i4 = i2 + 11;
        u = i4 % 128;
        if (i4 % 2 != 0) {
            return eVar;
        }
        throw null;
    }

    @Nullable
    public final com.assaabloy.mobilekeys.api.ble.b.c.d.b a() {
        int i = (y + 43) % 128;
        u = i;
        com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar = this.h;
        y = (i + 47) % 128;
        return bVar;
    }

    public static final /* synthetic */ Log4KeysLogger a(b bVar) {
        int iMyTid = Process.myTid();
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return (Log4KeysLogger) a(-1300193007, (int) Process.getStartElapsedRealtime(), Process.myPid(), 1300193012, iElapsedRealtime, new Object[]{bVar}, iMyTid);
    }
}
