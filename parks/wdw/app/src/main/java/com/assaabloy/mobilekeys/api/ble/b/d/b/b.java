package com.assaabloy.mobilekeys.api.ble.b.d.b;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattServer;
import android.bluetooth.BluetoothGattService;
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
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e.h;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.i;
import com.e.b.l;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class b extends com.assaabloy.mobilekeys.api.ble.b.d.b.e {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int $10;
    private static int $11;
    private static int f;
    private static byte[] g;
    private static int h;
    private static int i;
    private static short[] j;
    private static boolean k;
    private static boolean l;
    private static int m;
    private static int n;
    private static char[] o;
    private static int q;

    @Nullable
    private BluetoothGattServer a;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.d.b.c.d b;

    @NotNull
    private final WeakReference<h> c;

    @Nullable
    private final Function2<Integer, BluetoothGattService, Unit> d;

    @NotNull
    private final Log4KeysLogger e;

    public static final class a extends com.assaabloy.mobilekeys.api.ble.b.d.c.c {
        private /* synthetic */ byte[] a;
        private /* synthetic */ BluetoothDevice e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(BluetoothDevice bluetoothDevice, byte[] bArr, com.assaabloy.mobilekeys.api.ble.b.d.b.c.d dVar) {
            super(dVar);
            this.e = bluetoothDevice;
            this.a = bArr;
        }

        @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.c
        public final void c() {
            Object[] objArr = {b.this};
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            com.assaabloy.mobilekeys.api.ble.b.d.b.c.d.d((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.mobilekeys.api.ble.b.d.b.c.d) b.b((int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().totalMemory(), objArr, -781577620, 781577620, iMaxMemory, Process.myPid()), this.e, this.a}, -1075326855, (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime(), 1075326857, Process.myPid());
        }
    }

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.b.d.b.b$b, reason: collision with other inner class name */
    public static final class C0092b extends com.assaabloy.mobilekeys.api.ble.b.d.c.c {
        private /* synthetic */ b a;
        private /* synthetic */ int c;
        private /* synthetic */ BluetoothDevice d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0092b(int i, b bVar, BluetoothDevice bluetoothDevice, com.assaabloy.mobilekeys.api.ble.b.d.b.c.d dVar) {
            super(dVar);
            this.c = i;
            this.a = bVar;
            this.d = bluetoothDevice;
        }

        @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.c
        public final void c() throws Throwable {
            int i = this.c;
            if (i == 0) {
                Object[] objArr = {this.a};
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                ((com.assaabloy.mobilekeys.api.ble.b.d.b.c.d) b.b((int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().totalMemory(), objArr, -781577620, 781577620, iMaxMemory, Process.myPid())).d(this.d);
                return;
            }
            if (i != 2) {
                return;
            }
            Object[] objArr2 = {this.a};
            int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
            ((com.assaabloy.mobilekeys.api.ble.b.d.b.c.d) b.b((int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().totalMemory(), objArr2, -781577620, 781577620, iMaxMemory2, Process.myPid())).b(this.d);
        }
    }

    public static final class c extends com.assaabloy.mobilekeys.api.ble.b.d.c.c {
        private /* synthetic */ BluetoothDevice d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(BluetoothDevice bluetoothDevice, com.assaabloy.mobilekeys.api.ble.b.d.b.c.d dVar) {
            super(dVar);
            this.d = bluetoothDevice;
        }

        @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.c
        public final void c() throws Throwable {
            Object[] objArr = {b.this};
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            ((com.assaabloy.mobilekeys.api.ble.b.d.b.c.d) b.b((int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().totalMemory(), objArr, -781577620, 781577620, iMaxMemory, Process.myPid())).e(this.d);
        }
    }

    public static final class d extends com.assaabloy.mobilekeys.api.ble.b.d.c.c {
        private /* synthetic */ BluetoothDevice b;
        private /* synthetic */ BluetoothGattDescriptor e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(BluetoothDevice bluetoothDevice, BluetoothGattDescriptor bluetoothGattDescriptor, com.assaabloy.mobilekeys.api.ble.b.d.b.c.d dVar) {
            super(dVar);
            this.b = bluetoothDevice;
            this.e = bluetoothGattDescriptor;
        }

        @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.c
        public final void c() throws Throwable {
            Object[] objArr = {b.this};
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            ((com.assaabloy.mobilekeys.api.ble.b.d.b.c.d) b.b((int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().totalMemory(), objArr, -781577620, 781577620, iMaxMemory, Process.myPid())).d(this.b, this.e);
            Object[] objArr2 = {b.this};
            int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
            ((com.assaabloy.mobilekeys.api.ble.b.d.b.c.d) b.b((int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().totalMemory(), objArr2, -781577620, 781577620, iMaxMemory2, Process.myPid())).a(this.b);
        }
    }

    public static final class e extends com.assaabloy.mobilekeys.api.ble.b.d.c.c {
        private static final byte[] $$f = null;
        private static final int $$g = 0;
        private static int $10;
        private static int $11;
        private static long a;
        private static int e;
        private static int f;
        private static char[] g;
        private static char h;
        private static int i;
        private static char j;
        private /* synthetic */ BluetoothDevice c;
        private /* synthetic */ int d;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$h(byte r7, byte r8, int r9) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.b.b.e.$$f
                int r9 = r9 + 4
                int r8 = 121 - r8
                int r7 = r7 * 2
                int r7 = r7 + 1
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L13
                r3 = r7
                r8 = r9
                r4 = r2
                goto L28
            L13:
                r3 = r2
            L14:
                int r9 = r9 + 1
                int r4 = r3 + 1
                byte r5 = (byte) r8
                r1[r3] = r5
                if (r4 != r7) goto L23
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L23:
                r3 = r0[r9]
                r6 = r9
                r9 = r8
                r8 = r6
            L28:
                int r9 = r9 + r3
                r3 = r9
                r9 = r8
                r8 = r3
                r3 = r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.b.e.$$h(byte, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            i = 0;
            f = 1;
            a = 6520635837303590867L;
            e = 739601799;
            h = (char) 28039;
            g = new char[]{62961, 62963, 62923, 62989, 62911, 62988, 62883, 62938, 62949, 62970, 62940, 62965, 62969, 62930, 62950, 62987, 62890, 62954, 62973, 62918, 62984, 62974, 62944, 62966, 62935, 62964, 62912, 62941, 62971, 62951, 62960, 62915, 62899, 62955, 62975, 62986, 62886, 62945, 62967, 62962, 62972, 62947, 62909, 62928, 62968, 62933, 62942, 62894, 62985};
            j = (char) 49166;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i2, BluetoothDevice bluetoothDevice, com.assaabloy.mobilekeys.api.ble.b.d.b.c.d dVar) {
            super(dVar);
            this.d = i2;
            this.c = bluetoothDevice;
        }

        public static Object[] d(Context context, int i2, int i3) {
            char c;
            int i4;
            int i5 = 4;
            Class<?>[] clsArr = null;
            if (context == null) {
                Object[] objArr = {new int[]{i2}, new int[]{i2}, null, new int[1]};
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i10 = i3 + 1221762900 + (((~((~iElapsedRealtime) | (-1014689593))) | (-286976148)) * (-235)) + (((~((-1014689593) | iElapsedRealtime)) | (-286976148)) * (-470)) + (((~(iElapsedRealtime | (-270198801))) | (-1031466940)) * 235);
                int i11 = i10 ^ (i10 << 13);
                int i12 = i11 ^ (i11 >>> 17);
                ((int[]) objArr[3])[0] = i12 ^ (i12 << 5);
                return objArr;
            }
            try {
                try {
                    Object[] objArr2 = new Object[1];
                    n((byte) (59 - Gravity.getAbsoluteGravity(0, 0)), (ViewConfiguration.getPressedStateDuration() >> 16) + 38, "\u000b(\u000b$\u001c/\u0017\u0018\u001c\u0010,\u0010\u001f\u000f.#\u000f\u001c#\u0000\u001d(㗥㗥,\u0000)\u0001\u0003\",\u0010\u0010 \r%) ", objArr2);
                    Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
                    Object[] objArr4 = new Object[1];
                    n((byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 63), (ViewConfiguration.getJumpTapTimeout() >> 16) + 31, "0\u00160\f\u0011'&)\n%\u001f\u0019\u0015\u0002\u0012\u0015\u0003\u000b0\f\u0011'&)\n%\u0001.\u0005\u001a㘈", objArr4);
                    try {
                        Object[] objArr5 = {((String) objArr4[0]).intern()};
                        c = 3;
                        try {
                            Object[] objArr6 = new Object[1];
                            n((byte) (59 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 37, "\u000b(\u000b$\u001c/\u0017\u0018\u001c\u0010,\u0010\u001f\u000f.#\u000f\u001c#\u0000\u001d(㗥㗥,\u0000)\u0001\u0003\",\u0010\u0010 \r%) ", objArr6);
                            objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                            Object[] objArr7 = new Object[1];
                            n((byte) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 51), 30 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), ",0\u001a!\u0003\u000b0\f\u0011'&)\n%\u0001.\u001a0\u000b\u0014'&%\f'\u001f\u0019\u0018\u0007\u0015㘱", objArr7);
                            try {
                                Object[] objArr8 = {((String) objArr7[0]).intern()};
                                Object[] objArr9 = new Object[1];
                                n((byte) (59 - View.combineMeasuredStates(0, 0)), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 38, "\u000b(\u000b$\u001c/\u0017\u0018\u001c\u0010,\u0010\u001f\u000f.#\u000f\u001c#\u0000\u001d(㗥㗥,\u0000)\u0001\u0003\",\u0010\u0010 \r%) ", objArr9);
                                objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                                try {
                                    Object[] objArr10 = new Object[1];
                                    n((byte) (78 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), 22 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), ".\u0019'&%\f#-!%\u000f \u0019\u0010\u001c+/$\u000f \u001a\u001e㘽", objArr10);
                                    Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                                    Object[] objArr11 = new Object[1];
                                    n((byte) (ExpandableListView.getPackedPositionChild(0L) + 105), 17 - (ViewConfiguration.getTouchSlop() >> 8), "\u001a\u0018\u001e % .%\u001a\u0018\u0004.\u0019.\u001a\u0018㙐", objArr11);
                                    Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                                    try {
                                        Object[] objArr12 = new Object[1];
                                        n((byte) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 79), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 22, ".\u0019'&%\f#-!%\u000f \u0019\u0010\u001c+/$\u000f \u001a\u001e㘽", objArr12);
                                        Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                        Object[] objArr13 = new Object[1];
                                        n((byte) (Color.red(0) + 87), 14 - (ViewConfiguration.getWindowTouchSlop() >> 8), "\u001a\u0018\u001e % .%\u001a\u0018\u0019)\u0016\u0018", objArr13);
                                        try {
                                            Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                            Object[] objArr15 = new Object[1];
                                            m(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 289924383, "\ue254\u243c퀠\ue3c1", "燞៸龎\uebf1㌏\u1afb\uf1ad竃ࡘﾩ陪휇癏ᕁꖎ懭∴迖殻\ue288鷓\udec0璘殁呄㴭鰟꞉슐ợᅈఴ\udd18", (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), "ᾴ䟥광륷", objArr15);
                                            Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                            Object[] objArr16 = new Object[1];
                                            n((byte) (41 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), 15 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), "\u001a\u0018\u001e % .%\u001a\u0018\u000b\u000e\f'", objArr16);
                                            Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                            Object[] objArr17 = new Object[1];
                                            m(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), "\ue254\u243c퀠\ue3c1", "\udb47是ᜋ臆ﲳ펫ွ煦祥⎰䒀鉾뻝\uf24e䑽맳\ueb8c慱㝜霔⤘⿸糤䌺ೱ쿉‧욤軙૭", (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 26193), "৷ｏ冁쑦", objArr17);
                                            Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                            Object[] objArr18 = new Object[1];
                                            n((byte) (10 - View.getDefaultSize(0, 0)), View.getDefaultSize(0, 0) + 10, "\u0017\b \u0019$ \u0010#\u0018\u0017", objArr18);
                                            Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                            int length = objArr19.length;
                                            int i13 = 0;
                                            while (i13 < length) {
                                                Object obj = objArr19[i13];
                                                Object[] objArr20 = new Object[1];
                                                n((byte) (126 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 5 - View.MeasureSpec.makeMeasureSpec(0, 0), "\u0000,)\u0001㘠", objArr20);
                                                try {
                                                    Object[] objArr21 = {((String) objArr20[0]).intern()};
                                                    Object[] objArr22 = new Object[1];
                                                    n((byte) (110 - KeyEvent.normalizeMetaState(0)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 36, "\u000b(\u000b$+\u0015\u001e%\u0010#\b\u001e\u000e-%\u001e$\u001e+,\u001e,\u001e\b\f\n %\u001e\u0016.&\u001f\u001e)&㙑", objArr22);
                                                    Class<?> cls5 = Class.forName(((String) objArr22[0]).intern());
                                                    Object[] objArr23 = new Object[1];
                                                    m(442098096 - KeyEvent.normalizeMetaState(0), "\ue254\u243c퀠\ue3c1", "ἰ讕ᖋ⊄̙\uf8b7锣鄀\udf70།ꑜ", (char) ((Process.getThreadPriority(0) + 20) >> 6), "냧姡鴚閧", objArr23);
                                                    Object objInvoke3 = cls5.getMethod(((String) objArr23[0]).intern(), String.class).invoke(clsArr, objArr21);
                                                    try {
                                                        Object[] objArr24 = new Object[1];
                                                        m(ViewConfiguration.getScrollBarSize() >> 8, "\ue254\u243c퀠\ue3c1", "ⶁ늝ꕿꡈ蜬￣⇀\uf5e9벂굑᷍珠劇틮᫈똍㖘픔ꄷ✸᳑ੰ閍㓰᭷㭪躒杰", (char) (View.resolveSizeAndState(0, 0, 0) + 62971), "俋\ue822ףּ曵", objArr24);
                                                        Class<?> cls6 = Class.forName(((String) objArr24[0]).intern());
                                                        Object[] objArr25 = new Object[1];
                                                        m((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1121065963, "\ue254\u243c퀠\ue3c1", "ᒨ놾ਛ彄鵪﹕\uebd5㓗̒뻟᱅", (char) View.MeasureSpec.makeMeasureSpec(0, 0), "\ueb19툛䭂\ue825", objArr25);
                                                        try {
                                                            Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[0]).intern(), clsArr).invoke(obj, clsArr))};
                                                            Object[] objArr27 = new Object[1];
                                                            n((byte) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 110), View.MeasureSpec.makeMeasureSpec(0, 0) + 37, "\u000b(\u000b$+\u0015\u001e%\u0010#\b\u001e\u000e-%\u001e$\u001e+,\u001e,\u001e\b\f\n %\u001e\u0016.&\u001f\u001e)&㙑", objArr27);
                                                            Class<?> cls7 = Class.forName(((String) objArr27[0]).intern());
                                                            Object[] objArr28 = new Object[1];
                                                            n((byte) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 61), 18 - ImageFormat.getBitsPerPixel(0), "\u001a\u0018\u0010\u0019&(\u001e\u0016,\u0016$\u001e\n\f\u0010%$ 㘼", objArr28);
                                                            Object objInvoke4 = cls7.getMethod(((String) objArr28[0]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                            for (int i14 = 0; i14 < 2; i14++) {
                                                                Object obj2 = objArr3[i14];
                                                                try {
                                                                    Object[] objArr29 = new Object[1];
                                                                    m(Color.blue(0), "\ue254\u243c퀠\ue3c1", "籇㏋ៜ쒲祽屶鞅\ue2e0\u244c椦坌뺩﷽\u2fe9ˢ퇦\u0c3b\uf4a7˾ݹ\udca3\uef4b캞꾐蟄౩櫋㵁瀍\udb66ꉣ鼥㩏㪉", (char) View.MeasureSpec.makeMeasureSpec(0, 0), "馑陑毅엖", objArr29);
                                                                    Class<?> cls8 = Class.forName(((String) objArr29[0]).intern());
                                                                    Object[] objArr30 = new Object[1];
                                                                    m((-1983601702) - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "\ue254\u243c퀠\ue3c1", "틋䱹懎ࠪ⺤矢洟ퟏ鹹\udb3e㠩\udc29\uedf8淙\uf388訝㇍䄏䉲\uef8c윎\u0e6d즇", (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), "\uda90쒣ﾉ栏", objArr30);
                                                                    if (obj2.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                        Object[] objArr31 = {new int[]{i2}, new int[]{i2 ^ 1}, null, new int[1]};
                                                                        int i15 = ~((~((int) Runtime.getRuntime().maxMemory())) | 179237304);
                                                                        int i16 = i3 + (((168747280 | i15) * (-374)) - 213614956) + ((i15 | 10490024) * 374) + 16;
                                                                        int i17 = (i16 << 13) ^ i16;
                                                                        int i18 = i17 ^ (i17 >>> 17);
                                                                        ((int[]) objArr31[c])[0] = i18 ^ (i18 << 5);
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
                                                            i13++;
                                                            i5 = 4;
                                                            clsArr = null;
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
                                            i4 = i5;
                                            Object[] objArr32 = new Object[i4];
                                            objArr32[0] = new int[]{i2};
                                            objArr32[1] = new int[]{i2};
                                            objArr32[c] = new int[1];
                                            objArr32[2] = null;
                                            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                                            int i19 = i3 + 474790404 + (((~(520579202 | startElapsedRealtime)) | (-526384803) | (~(207134242 | startElapsedRealtime))) * (-744)) + (((~startElapsedRealtime) | 201328642) * 744) + ((startElapsedRealtime | 526384802) * 744);
                                            int i20 = i19 ^ (i19 << 13);
                                            int i21 = i20 ^ (i20 >>> 17);
                                            ((int[]) objArr32[c])[0] = i21 ^ (i21 << 5);
                                            return objArr32;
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
                            th = th10;
                            Throwable cause9 = th.getCause();
                            if (cause9 != null) {
                                throw cause9;
                            }
                            throw th;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                    }
                } catch (Throwable unused) {
                    c = 3;
                    i4 = 4;
                }
            } catch (Throwable unused2) {
                i4 = 4;
                Object[] objArr33 = new Object[i4];
                objArr33[0] = new int[]{i2};
                objArr33[1] = new int[]{i2};
                objArr33[c] = new int[1];
                objArr33[2] = null;
                int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
                int i110 = i3 + 474790404 + (((~(520579202 | startElapsedRealtime2)) | (-526384803) | (~(207134242 | startElapsedRealtime2))) * (-744)) + (((~startElapsedRealtime2) | 201328642) * 744) + ((startElapsedRealtime2 | 526384802) * 744);
                int i22 = i110 ^ (i110 << 13);
                int i23 = i22 ^ (i22 >>> 17);
                ((int[]) objArr33[c])[0] = i23 ^ (i23 << 5);
                return objArr33;
            }
        }

        static void init$0() {
            $$f = new byte[]{32, 60, 4, SeosApduFactory.INS_FS_OPS};
            $$g = 247;
        }

        private static void m(int i2, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            int i3 = $11 + 113;
            $10 = i3 % 128;
            int i4 = 2;
            Object obj = null;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (str3 != null) {
                charArray = str3.toCharArray();
                $10 = ($11 + 51) % 128;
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
            cArr2[0] = (char) (cArr2[0] ^ c);
            cArr3[2] = (char) (cArr3[2] + ((char) i2));
            int length3 = charArray2.length;
            char[] cArr4 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionChild(0L) + 841, 16 - Color.blue(i5), (char) (59308 - (TypedValue.complexToFloat(i5) > 0.0f ? 1 : (TypedValue.complexToFloat(i5) == 0.0f ? 0 : -1))), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        byte b = (byte) i5;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(((Process.getThreadPriority(i5) + 20) >> 6) + 1199, MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) Gravity.getAbsoluteGravity(i5, i5), 1884845281, false, $$h(b, (byte) (b | 8), (byte) (-1)), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i10 = cArr2[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i4] = Integer.valueOf(cArr3[iIntValue]);
                    objArr4[1] = Integer.valueOf(i10);
                    objArr4[i5] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        int i11 = i5;
                        byte b2 = (byte) i11;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2138, (Process.myTid() >> 22) + 20, (char) (TypedValue.complexToFraction(i11, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i11, 0.0f, 0.0f) == 0.0f ? 0 : -1)), -668933860, false, $$h(b2, (byte) (b2 | 9), (byte) (-1)), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i12 = cArr2[iIntValue2] * 32718;
                    char c2 = cArr3[iIntValue];
                    int i13 = i4;
                    Object[] objArr5 = new Object[i13];
                    objArr5[1] = Integer.valueOf(c2);
                    objArr5[0] = Integer.valueOf(i12);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2041 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 20, (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), 1325999519, false, $$h(b3, b4, (byte) (b4 - 1)), new Class[]{cls, cls});
                    }
                    cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c3 = hVar.e;
                    cArr2[iIntValue2] = c3;
                    int i14 = hVar.d;
                    cArr4[i14] = (char) (((((long) (c3 ^ charArray2[i14])) ^ (a ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) e) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) h) ^ (-5063132714524906105L)))));
                    hVar.d = i14 + 1;
                    length3 = length3;
                    i4 = i13;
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

        /* JADX WARN: Code duplicated, block: B:42:0x012c  */
        /* JADX WARN: Code duplicated, block: B:43:0x0143  */
        /* JADX WARN: Code duplicated, block: B:46:0x018d A[Catch: all -> 0x02eb, TryCatch #0 {all -> 0x02eb, blocks: (B:11:0x0028, B:13:0x0036, B:15:0x0073, B:19:0x0091, B:21:0x009f, B:22:0x00ca, B:44:0x0145, B:46:0x018d, B:48:0x01dd, B:51:0x01f0, B:53:0x0228, B:54:0x0269), top: B:71:0x0028 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x01d9  */
        /* JADX WARN: Code duplicated, block: B:51:0x01f0 A[Catch: all -> 0x02eb, TRY_ENTER, TryCatch #0 {all -> 0x02eb, blocks: (B:11:0x0028, B:13:0x0036, B:15:0x0073, B:19:0x0091, B:21:0x009f, B:22:0x00ca, B:44:0x0145, B:46:0x018d, B:48:0x01dd, B:51:0x01f0, B:53:0x0228, B:54:0x0269), top: B:71:0x0028 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x0228 A[Catch: all -> 0x02eb, TryCatch #0 {all -> 0x02eb, blocks: (B:11:0x0028, B:13:0x0036, B:15:0x0073, B:19:0x0091, B:21:0x009f, B:22:0x00ca, B:44:0x0145, B:46:0x018d, B:48:0x01dd, B:51:0x01f0, B:53:0x0228, B:54:0x0269), top: B:71:0x0028 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x0289  */
        /* JADX WARN: Code duplicated, block: B:58:0x0290  */
        /* JADX WARN: Code duplicated, block: B:59:0x02af  */
        private static void n(byte b, int i2, String str, Object[] objArr) throws Throwable {
            int i3;
            Object objE;
            int iIntValue;
            int i4;
            int i5;
            int i10;
            Object objE2;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.f fVar = new com.e.b.f();
            char[] cArr = g;
            Class cls = Integer.TYPE;
            int i11 = -725354824;
            int i12 = 6;
            int i13 = 0;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i14 = 0;
                while (i14 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i14])};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i11);
                        if (objE3 == null) {
                            byte b2 = (byte) i13;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(((Process.getThreadPriority(i13) + 20) >> i12) + 2118, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i13, i13) + 21, (char) (15338 - (ViewConfiguration.getJumpTapTimeout() >> 16)), 1923600289, false, $$h(b2, (byte) (b2 | 51), (byte) (-1)), new Class[]{cls});
                        }
                        cArr2[i14] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                        i14++;
                        i11 = i11;
                        i12 = i12;
                        i13 = 0;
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
            int i15 = i11;
            int i16 = i12;
            Object[] objArr3 = {Integer.valueOf(j)};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(i15);
            if (objE4 == null) {
                byte b3 = (byte) 0;
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a((Process.myPid() >> 22) + 2118, TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 20, (char) (15338 - View.resolveSize(0, 0)), 1923600289, false, $$h(b3, (byte) (b3 | 51), (byte) (-1)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE4).invoke(null, objArr3)).charValue();
            char[] cArr3 = new char[i2];
            int i17 = 2;
            if (i2 % 2 != 0) {
                int i18 = $11 + 79;
                $10 = i18 % 128;
                if (i18 % 2 != 0) {
                    i3 = i2 + 23;
                    cArr3[i3] = (char) (charArray[i3] - b);
                } else {
                    i3 = i2 - 1;
                    cArr3[i3] = (char) (charArray[i3] - b);
                }
            } else {
                i3 = i2;
            }
            char c = 1;
            if (i3 > 1) {
                fVar.a = 0;
                while (true) {
                    int i19 = fVar.a;
                    if (i19 >= i3) {
                        break;
                    }
                    int i20 = $11 + 97;
                    $10 = i20 % 128;
                    if (i20 % i17 != 0) {
                        char c2 = charArray[i19];
                        fVar.c = c2;
                        char c3 = charArray[0];
                        fVar.d = c3;
                        if (c2 == c3) {
                            cArr3[i19] = (char) (fVar.c - b);
                            cArr3[i19 + 1] = (char) (fVar.d - b);
                            i17 = i17;
                            c = c;
                        } else {
                            Object[] objArr4 = new Object[13];
                            objArr4[12] = fVar;
                            objArr4[11] = Integer.valueOf(cCharValue);
                            objArr4[10] = fVar;
                            objArr4[9] = fVar;
                            objArr4[8] = Integer.valueOf(cCharValue);
                            objArr4[7] = fVar;
                            objArr4[i16] = fVar;
                            objArr4[5] = Integer.valueOf(cCharValue);
                            objArr4[4] = fVar;
                            objArr4[3] = fVar;
                            objArr4[i17] = Integer.valueOf(cCharValue);
                            objArr4[c] = fVar;
                            objArr4[0] = fVar;
                            objE = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                            if (objE == null) {
                                int modifierMetaStateMask = 2385 - ((byte) KeyEvent.getModifierMetaStateMask());
                                int i21 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 16;
                                char windowTouchSlop = (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 4679);
                                Class cls2 = Integer.TYPE;
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, i21, windowTouchSlop, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                            }
                            iIntValue = ((Integer) ((Method) objE).invoke(null, objArr4)).intValue();
                            i4 = fVar.j;
                            if (iIntValue == i4) {
                                Object[] objArr5 = new Object[11];
                                objArr5[10] = fVar;
                                objArr5[9] = Integer.valueOf(cCharValue);
                                objArr5[8] = fVar;
                                objArr5[7] = Integer.valueOf(cCharValue);
                                objArr5[i16] = Integer.valueOf(cCharValue);
                                objArr5[5] = fVar;
                                objArr5[4] = fVar;
                                objArr5[3] = Integer.valueOf(cCharValue);
                                objArr5[i17] = Integer.valueOf(cCharValue);
                                objArr5[c] = fVar;
                                objArr5[0] = fVar;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                                if (objE2 == null) {
                                    int i22 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1198;
                                    int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18;
                                    char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                                    byte b4 = (byte) 0;
                                    String str$$h = $$h(b4, (byte) (b4 | 52), (byte) (-1));
                                    Class cls3 = Integer.TYPE;
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i22, capsMode, cResolveSizeAndState, -1162113200, false, str$$h, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                                }
                                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr5)).intValue();
                                int i23 = (fVar.e * cCharValue) + fVar.j;
                                int i24 = fVar.a;
                                cArr3[i24] = cArr[iIntValue2];
                                cArr3[i24 + 1] = cArr[i23];
                            } else {
                                i5 = fVar.b;
                                i10 = fVar.e;
                                if (i5 == i10) {
                                    int i25 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                    fVar.h = i25;
                                    int i26 = ((i4 + cCharValue) - 1) % cCharValue;
                                    fVar.j = i26;
                                    int i27 = (i10 * cCharValue) + i26;
                                    int i28 = fVar.a;
                                    cArr3[i28] = cArr[(i5 * cCharValue) + i25];
                                    cArr3[i28 + 1] = cArr[i27];
                                } else {
                                    int i29 = (i5 * cCharValue) + i4;
                                    int i30 = (i10 * cCharValue) + fVar.h;
                                    int i31 = fVar.a;
                                    cArr3[i31] = cArr[i29];
                                    cArr3[i31 + 1] = cArr[i30];
                                    $11 = ($10 + 7) % 128;
                                }
                            }
                        }
                    } else {
                        char c4 = charArray[i19];
                        fVar.c = c4;
                        char c5 = charArray[i19 + 1];
                        fVar.d = c5;
                        if (c4 == c5) {
                            cArr3[i19] = (char) (fVar.c - b);
                            cArr3[i19 + 1] = (char) (fVar.d - b);
                            i17 = i17;
                            c = c;
                        } else {
                            Object[] objArr6 = new Object[13];
                            objArr6[12] = fVar;
                            objArr6[11] = Integer.valueOf(cCharValue);
                            objArr6[10] = fVar;
                            objArr6[9] = fVar;
                            objArr6[8] = Integer.valueOf(cCharValue);
                            objArr6[7] = fVar;
                            objArr6[i16] = fVar;
                            objArr6[5] = Integer.valueOf(cCharValue);
                            objArr6[4] = fVar;
                            objArr6[3] = fVar;
                            objArr6[i17] = Integer.valueOf(cCharValue);
                            objArr6[c] = fVar;
                            objArr6[0] = fVar;
                            objE = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                            if (objE == null) {
                                int modifierMetaStateMask2 = 2385 - ((byte) KeyEvent.getModifierMetaStateMask());
                                int i210 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 16;
                                char windowTouchSlop2 = (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 4679);
                                Class cls4 = Integer.TYPE;
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask2, i210, windowTouchSlop2, -875006275, false, "H", new Class[]{Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class});
                            }
                            iIntValue = ((Integer) ((Method) objE).invoke(null, objArr6)).intValue();
                            i4 = fVar.j;
                            if (iIntValue == i4) {
                                Object[] objArr7 = new Object[11];
                                objArr7[10] = fVar;
                                objArr7[9] = Integer.valueOf(cCharValue);
                                objArr7[8] = fVar;
                                objArr7[7] = Integer.valueOf(cCharValue);
                                objArr7[i16] = Integer.valueOf(cCharValue);
                                objArr7[5] = fVar;
                                objArr7[4] = fVar;
                                objArr7[3] = Integer.valueOf(cCharValue);
                                objArr7[i17] = Integer.valueOf(cCharValue);
                                objArr7[c] = fVar;
                                objArr7[0] = fVar;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                                if (objE2 == null) {
                                    int i211 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1198;
                                    int capsMode2 = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18;
                                    char cResolveSizeAndState2 = (char) View.resolveSizeAndState(0, 0, 0);
                                    byte b5 = (byte) 0;
                                    String str$$h2 = $$h(b5, (byte) (b5 | 52), (byte) (-1));
                                    Class cls5 = Integer.TYPE;
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i211, capsMode2, cResolveSizeAndState2, -1162113200, false, str$$h2, new Class[]{Object.class, Object.class, cls5, cls5, Object.class, Object.class, cls5, cls5, Object.class, cls5, Object.class});
                                }
                                int iIntValue3 = ((Integer) ((Method) objE2).invoke(null, objArr7)).intValue();
                                int i212 = (fVar.e * cCharValue) + fVar.j;
                                int i213 = fVar.a;
                                cArr3[i213] = cArr[iIntValue3];
                                cArr3[i213 + 1] = cArr[i212];
                            } else {
                                i5 = fVar.b;
                                i10 = fVar.e;
                                if (i5 == i10) {
                                    int i214 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                    fVar.h = i214;
                                    int i215 = ((i4 + cCharValue) - 1) % cCharValue;
                                    fVar.j = i215;
                                    int i216 = (i10 * cCharValue) + i215;
                                    int i217 = fVar.a;
                                    cArr3[i217] = cArr[(i5 * cCharValue) + i214];
                                    cArr3[i217 + 1] = cArr[i216];
                                } else {
                                    int i218 = (i5 * cCharValue) + i4;
                                    int i32 = (i10 * cCharValue) + fVar.h;
                                    int i33 = fVar.a;
                                    cArr3[i33] = cArr[i218];
                                    cArr3[i33 + 1] = cArr[i32];
                                    $11 = ($10 + 7) % 128;
                                }
                            }
                        }
                    }
                    fVar.a += 2;
                    i17 = i17;
                    c = c;
                }
            }
            for (int i34 = 0; i34 < i2; i34++) {
                cArr3[i34] = (char) (cArr3[i34] ^ 13722);
            }
            objArr[0] = new String(cArr3);
        }

        @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.c
        public final void c() throws Throwable {
            Log4KeysLogger log4KeysLoggerB = b.b(b.this);
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            m((-305507822) - (Process.myPid() >> 22), "\ue254\u243c퀠\ue3c1", "\u181b걣䍵\ue581㨡ꑈ콆湙\u0a58䊅ḕ얤킲傩䬴䧽Ί蕘쏎庺ㆽ", (char) View.getDefaultSize(0, 0), "ዩ쩒ﳭ\udb0c", objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(this.d);
            log4KeysLoggerB.debug(sb.toString());
            Object[] objArr2 = {b.this};
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            com.assaabloy.mobilekeys.api.ble.b.d.b.c.d.d(Thread.currentThread().getPriority(), new Object[]{(com.assaabloy.mobilekeys.api.ble.b.d.b.c.d) b.b((int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().totalMemory(), objArr2, -781577620, 781577620, iMaxMemory, Process.myPid()), this.c, Integer.valueOf(this.d)}, 1135125859, (int) SystemClock.elapsedRealtime(), (int) Process.getElapsedCpuTime(), -1135125859, (int) Process.getStartUptimeMillis());
            f = (i + 121) % 128;
        }
    }

    public static final class f extends com.assaabloy.mobilekeys.api.ble.b.d.c.c {
        private static final byte[] $$f = null;
        private static final int $$g = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char[] c;
        private static int g;
        private static int h;
        private /* synthetic */ int b;
        private /* synthetic */ BluetoothDevice d;
        private /* synthetic */ b e;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$h(short r7, byte r8, int r9) {
            /*
                int r8 = r8 * 4
                int r8 = r8 + 1
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.b.b.f.$$f
                int r7 = r7 + 4
                int r9 = r9 + 69
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L14
                r9 = r7
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2b
            L14:
                r3 = r2
            L15:
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                if (r4 != r8) goto L22
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L22:
                int r7 = r7 + 1
                r3 = r0[r7]
                r6 = r9
                r9 = r7
                r7 = r3
                r3 = r0
                r0 = r6
            L2b:
                int r7 = r7 + r0
                r0 = r9
                r9 = r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.b.f.$$h(short, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            g = 0;
            h = 1;
            c = new char[]{62909, 62950, 62962, 62970, 62952, 62896, 62899, 62910, 62965, 62889, 62967, 62972, 62911, 62908, 62897, 62944, 62912, 62933, 62958, 62898, 62966, 62951, 62975, 62960, 62973};
            a = (char) 49164;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i, b bVar, BluetoothDevice bluetoothDevice, com.assaabloy.mobilekeys.api.ble.b.d.b.c.d dVar) {
            super(dVar);
            this.b = i;
            this.e = bVar;
            this.d = bluetoothDevice;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0017  */
        /* JADX WARN: Code duplicated, block: B:9:0x0024  */
        private static void f(byte b, int i, String str, Object[] objArr) throws Throwable {
            Object charArray;
            int i2;
            int length;
            char[] cArr;
            int i3;
            int i4 = $11 + 21;
            $10 = i4 % 128;
            char c2 = 2;
            int i5 = 0;
            if (i4 % 2 != 0) {
                int i10 = 38 / 0;
                if (str != null) {
                    charArray = str.toCharArray();
                    $10 = ($11 + 83) % 128;
                } else {
                    charArray = str;
                }
            } else if (str != null) {
                charArray = str.toCharArray();
                $10 = ($11 + 83) % 128;
            } else {
                charArray = str;
            }
            char[] cArr2 = (char[]) charArray;
            com.e.b.f fVar = new com.e.b.f();
            char[] cArr3 = c;
            Class cls = Integer.TYPE;
            char c3 = '0';
            int i11 = -725354824;
            int i12 = -1;
            if (cArr3 != null) {
                int i13 = $11 + 39;
                $10 = i13 % 128;
                if (i13 % 2 != 0) {
                    length = cArr3.length;
                    cArr = new char[length];
                    i3 = 1;
                } else {
                    length = cArr3.length;
                    cArr = new char[length];
                    i3 = 0;
                }
                while (i3 < length) {
                    try {
                        char c4 = c2;
                        Object[] objArr2 = {Integer.valueOf(cArr3[i3])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i11);
                        if (objE == null) {
                            byte b2 = (byte) i12;
                            byte b3 = (byte) (b2 + 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 2118, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c3, i5) + 21, (char) (15338 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), 1923600289, false, $$h(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                        }
                        cArr[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i3++;
                        i11 = i11;
                        c2 = c4;
                        i5 = 0;
                        c3 = '0';
                        i12 = -1;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr3 = cArr;
            }
            char c5 = c2;
            int i14 = i11;
            Object[] objArr3 = {Integer.valueOf(a)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i14);
            if (objE2 == null) {
                byte b4 = (byte) (-1);
                byte b5 = (byte) (b4 + 1);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), 20 - Color.blue(0), (char) (15337 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), 1923600289, false, $$h(b4, b5, (byte) (b5 + 1)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
            char[] cArr4 = new char[i];
            if (i % 2 != 0) {
                i2 = i - 1;
                cArr4[i2] = (char) (cArr2[i2] - b);
            } else {
                i2 = i;
            }
            if (i2 > 1) {
                int i15 = $11 + 25;
                $10 = i15 % 128;
                int i16 = i15 % 2 == 0 ? 0 : 1;
                while (true) {
                    fVar.a = i16;
                    int i17 = fVar.a;
                    if (i17 >= i2) {
                        break;
                    }
                    $11 = ($10 + 71) % 128;
                    char c10 = cArr2[i17];
                    fVar.c = c10;
                    char c11 = cArr2[i17 + 1];
                    fVar.d = c11;
                    if (c10 == c11) {
                        cArr4[i17] = (char) (c10 - b);
                        cArr4[i17 + 1] = (char) (c11 - b);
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
                        objArr4[c5] = Integer.valueOf(cCharValue);
                        objArr4[1] = fVar;
                        objArr4[0] = fVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                        if (objE3 == null) {
                            int iRed = 2386 - Color.red(0);
                            int doubleTapTimeout = 17 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                            char fadingEdgeLength = (char) (4679 - (ViewConfiguration.getFadingEdgeLength() >> 16));
                            Class cls2 = Integer.TYPE;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iRed, doubleTapTimeout, fadingEdgeLength, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        int i18 = fVar.j;
                        if (iIntValue == i18) {
                            $10 = ($11 + 67) % 128;
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = fVar;
                            objArr5[9] = Integer.valueOf(cCharValue);
                            objArr5[8] = fVar;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = fVar;
                            objArr5[4] = fVar;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[c5] = Integer.valueOf(cCharValue);
                            objArr5[1] = fVar;
                            objArr5[0] = fVar;
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                            if (objE4 == null) {
                                int offsetAfter = 1199 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 18;
                                char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                                byte b10 = (byte) (-1);
                                byte b11 = (byte) (b10 + 1);
                                String str$$h = $$h(b10, b11, b11);
                                Class cls3 = Integer.TYPE;
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, maxKeyCode, packedPositionType, -1162113200, false, str$$h, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                            int i19 = (fVar.e * cCharValue) + fVar.j;
                            int i20 = fVar.a;
                            cArr4[i20] = cArr3[iIntValue2];
                            cArr4[i20 + 1] = cArr3[i19];
                        } else {
                            int i21 = fVar.b;
                            int i22 = fVar.e;
                            if (i21 == i22) {
                                int i23 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i23;
                                int i24 = ((i18 + cCharValue) - 1) % cCharValue;
                                fVar.j = i24;
                                int i25 = (i22 * cCharValue) + i24;
                                int i26 = fVar.a;
                                cArr4[i26] = cArr3[(i21 * cCharValue) + i23];
                                cArr4[i26 + 1] = cArr3[i25];
                            } else {
                                int i27 = (i21 * cCharValue) + i18;
                                int i28 = (i22 * cCharValue) + fVar.h;
                                int i29 = fVar.a;
                                cArr4[i29] = cArr3[i27];
                                cArr4[i29 + 1] = cArr3[i28];
                            }
                            i16 = fVar.a + 2;
                        }
                    }
                    i16 = fVar.a + 2;
                }
            }
            for (int i30 = 0; i30 < i; i30++) {
                cArr4[i30] = (char) (cArr4[i30] ^ 13722);
            }
            objArr[0] = new String(cArr4);
        }

        static void init$0() {
            $$f = new byte[]{91, 89, 91, -81};
            $$g = 212;
        }

        @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.c
        public final void c() throws Throwable {
            if (this.b != 0) {
                Log4KeysLogger log4KeysLoggerB = b.b(this.e);
                Object[] objArr = new Object[1];
                f((byte) (Color.rgb(0, 0, 0) + 16777250), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 38, "\u0016\u0007\u0002\u0017\u0000\u000f\u000b\u0001\u0010\u000b\u0014\u0000\u0014\u000e\t\u0015\u0010\u0001\b\r\b\u0003\u0001\u0016\u0001\r\u0014\u0004\u000b\u0015\u0016\u0001\u0001\u0006\u0013\u0005\t\u0001㘉", objArr);
                log4KeysLoggerB.debug(((String) objArr[0]).intern(), Integer.valueOf(this.b));
                g = (h + 7) % 128;
                return;
            }
            int i = h + 35;
            g = i % 128;
            if (i % 2 == 0) {
                Object[] objArr2 = {this.e};
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                ((com.assaabloy.mobilekeys.api.ble.b.d.b.c.d) b.b((int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().totalMemory(), objArr2, -781577620, 781577620, iMaxMemory, Process.myPid())).a(this.d);
                return;
            }
            Object[] objArr3 = {this.e};
            int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
            ((com.assaabloy.mobilekeys.api.ble.b.d.b.c.d) b.b((int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().totalMemory(), objArr3, -781577620, 781577620, iMaxMemory2, Process.myPid())).a(this.d);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$f(int r6, short r7, byte r8) {
        /*
            int r8 = r8 * 2
            int r8 = 1 - r8
            int r7 = r7 * 4
            int r7 = r7 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.b.b.$$d
            int r6 = 103 - r6
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L16
            r6 = r8
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2b
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2b:
            int r7 = -r7
            int r6 = r6 + r7
            int r7 = r0 + 1
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.b.$$f(int, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        n = 0;
        q = 1;
        f = -748874910;
        i = 1280141332;
        h = -739755410;
        g = new byte[]{-57, 15, 40, 110, 16, 111, 30, 124, 23, 27, 108, 22, 30, 110, 18, -89, -62, 20, -67, -44, 19, 27, 28, 98, 18, -83, -44, 108, 26, 24, 96, 1, 98, 6, 115, -61, 13, 46, 108, 22, 109, 28, 98, SeosApduFactory.INS_CORE_ADMINISTRATION, 25, 18, 20, 28, 108, 16, SeosApduFactory.INS_SELECT_ADF, -62, SeosApduFactory.INS_CORE_ADMINISTRATION, 20, 107, -83, -38, 17, 25, 2, 96, 16, 83, -38, 18, 24, 30, 102, 7, 96, 4, 17, 108, 120};
        o = new char[]{10324, 10314, 10673, 10315, 10318, 10312, 10247, 10677, 10676, 10679, 10672};
        m = 359802919;
        k = true;
        l = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull h hVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.d.b.c.d dVar, @Nullable Function2<? super Integer, ? super BluetoothGattService, Unit> function2) throws Throwable {
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.b = dVar;
        this.d = function2;
        try {
            Object[] objArr = {b.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.e = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(Color.alpha(0) + 704, (Process.myPid() >> 22) + 42, (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 4770), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            this.c = new WeakReference<>(hVar);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        b bVar = (b) objArr[0];
        BluetoothDevice bluetoothDevice = (BluetoothDevice) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        q = (n + 3) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        h hVar = bVar.c.get();
        if (hVar != null) {
            hVar.c(bVar.new e(iIntValue, bluetoothDevice, bVar.b));
            return null;
        }
        int i2 = q + 79;
        n = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 29 / 0;
        }
        return null;
    }

    public static /* synthetic */ Object b(int i2, int i3, Object[] objArr, int i4, int i5, int i10, int i11) {
        int i12 = ~i5;
        int i13 = ~((~i10) | i12);
        int i14 = (~i4) | (~(i12 | i10));
        int i15 = i10 | i4 | i12;
        int i16 = i4 + i5 + i2 + (1635157569 * i11) + ((-1141649966) * i3);
        int i17 = i16 * i16;
        int i18 = (((-1186836012) * i4) - 711983104) + (488484398 * i5) + (i13 * 1309823443) + (1309823443 * i14) + ((-1309823443) * i15) + (1798307840 * i2) + (1462763520 * i11) + (1566572544 * i3) + (1631846400 * i17);
        int i19 = (i4 * 1521345644) + 2088555610 + (i5 * 1521346098) + (i13 * (-227)) + (i14 * (-227)) + (i15 * 227) + (i2 * 1521345871) + (i11 * (-1382509809)) + (i3 * 37969358) + (i17 * (-671350784));
        return i18 + ((i19 * i19) * (-1069809664)) != 1 ? e(objArr) : a(objArr);
    }

    public static final /* synthetic */ com.assaabloy.mobilekeys.api.ble.b.d.b.c.d d(b bVar) {
        Object[] objArr = {bVar};
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        return (com.assaabloy.mobilekeys.api.ble.b.d.b.c.d) b((int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().totalMemory(), objArr, -781577620, 781577620, iMaxMemory, Process.myPid());
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        b bVar = (b) objArr[0];
        int i2 = q + 55;
        n = i2 % 128;
        int i3 = i2 % 2;
        com.assaabloy.mobilekeys.api.ble.b.d.b.c.d dVar = bVar.b;
        if (i3 == 0) {
            return dVar;
        }
        throw null;
    }

    static void init$0() {
        $$d = new byte[]{121, SeosApduFactory.INS_SELECT_ADF, -123, -2};
        $$e = 122;
    }

    private static void s(byte b, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        int i5;
        long j2;
        int i10;
        int i11;
        int i12;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(i)};
            int i14 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            int i15 = 3;
            if (objE == null) {
                byte b2 = (byte) 3;
                byte b3 = (byte) (b2 - 3);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(1142 - (ViewConfiguration.getFadingEdgeLength() >> 16), 19 - View.combineMeasuredStates(0, 0), (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), -1683136635, false, $$f(b2, b3, b3), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            int i16 = iIntValue == -1 ? 1 : 0;
            if (i16 != 0) {
                byte[] bArr = g;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i17 = 0;
                    j2 = -4629929882874451924L;
                    while (i17 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i17])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            int longPressTimeout = 1348 - (ViewConfiguration.getLongPressTimeout() >> 16);
                            int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19;
                            i12 = i15;
                            char minimumFlingVelocity = (char) (40574 - (ViewConfiguration.getMinimumFlingVelocity() >> 16));
                            byte b4 = (byte) (-$$d[i12]);
                            byte b5 = (byte) (b4 - 2);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, scrollDefaultDelay, minimumFlingVelocity, 174696306, false, $$f(b4, b5, b5), new Class[]{cls});
                        } else {
                            i12 = i15;
                        }
                        bArr2[i17] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i17++;
                        i13 = i13;
                        i15 = i12;
                        i14 = i14;
                    }
                    bArr = bArr2;
                } else {
                    j2 = -4629929882874451924L;
                }
                i5 = i13;
                int i18 = i14;
                int i19 = i15;
                if (bArr != null) {
                    $10 = ($11 + 91) % 128;
                    byte[] bArr3 = g;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(f);
                    objArr4[i18] = Integer.valueOf(i3);
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE3 == null) {
                        byte b10 = (byte) i19;
                        byte b11 = (byte) (b10 - 3);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 19 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) View.combineMeasuredStates(i18, i18), -1683136635, false, $$f(b10, b11, b11), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) i) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) j[i3 + ((int) (((long) f) ^ j2))]) ^ j2)) + ((int) (((long) i) ^ j2)));
                }
            } else {
                i5 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i3 + iIntValue) - 2) + ((int) (((long) f) ^ j2)) + i16;
                int i20 = h;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i20);
                objArr5[i5] = Integer.valueOf(i2);
                objArr5[0] = lVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE4 == null) {
                    byte b12 = (byte) 5;
                    byte b13 = (byte) (b12 - 5);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2158 - (ViewConfiguration.getLongPressTimeout() >> 16), (KeyEvent.getMaxKeyCode() >> 16) + 20, (char) ((Process.myTid() >> 22) + 9700), 936435359, false, $$f(b12, b13, b13), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = g;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i21 = 0; i21 < length2; i21++) {
                        $11 = ($10 + 25) % 128;
                        bArr5[i21] = (byte) (((long) bArr4[i21]) ^ j2);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    $10 = ($11 + 87) % 128;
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
                    int i22 = $11 + 125;
                    int i23 = i22 % 128;
                    $10 = i23;
                    if (i22 % 2 != 0) {
                        throw null;
                    }
                    if (i11 != 0) {
                        $11 = (i23 + 7) % 128;
                        byte[] bArr6 = g;
                        int i24 = lVar.c;
                        lVar.c = i24 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i24]) ^ j2)) + s)) ^ b));
                    } else {
                        short[] sArr = j;
                        int i25 = lVar.c;
                        lVar.c = i25 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i25]) ^ j2)) + s)) ^ b));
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

    private static void t(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        int i3;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        i iVar = new i();
        char[] cArr = o;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            for (int i4 = 0; i4 < length; i4++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i4])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 282, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 46, (char) View.getDefaultSize(0, 0), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr2[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(m)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b = (byte) 0;
            byte b2 = b;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1678 - (ViewConfiguration.getEdgeSlop() >> 16), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 20, (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 8384), 716742762, false, $$f(b, b2, b2), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        int i5 = 451187971;
        if (l) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr3 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i10 = iVar.a;
                int i11 = iVar.d;
                if (i10 >= i11) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                cArr3[i10] = (char) (cArr[bArr[(i11 - 1) - i10] + i2] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(236 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 47, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 41138), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i5 = i5;
            }
        } else {
            if (k) {
                int length3 = charArray.length;
                iVar.d = length3;
                char[] cArr4 = new char[length3];
                iVar.a = 0;
                $10 = ($11 + 67) % 128;
                while (true) {
                    int i12 = iVar.a;
                    int i13 = iVar.d;
                    if (i12 >= i13) {
                        break;
                    }
                    $11 = ($10 + 113) % 128;
                    cArr4[i12] = (char) (cArr[charArray[(i13 - 1) - i12] - i2] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(236 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), '^' - AndroidCharacter.getMirror('0'), (char) (41137 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
                String str4 = new String(cArr4);
                int i14 = $11 + 3;
                $10 = i14 % 128;
                if (i14 % 2 != 0) {
                    throw null;
                }
                objArr[0] = str4;
                return;
            }
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr5 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i15 = iVar.a;
                int i16 = iVar.d;
                if (i15 >= i16) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                int i17 = $11 + 37;
                $10 = i17 % 128;
                if (i17 % 2 != 0) {
                    cArr5[i15] = (char) (cArr[iArr[(i16 % 1) >>> i15] >> i2] - iIntValue);
                    i3 = i15 >> 1;
                } else {
                    cArr5[i15] = (char) (cArr[iArr[(i16 - 1) - i15] - i2] - iIntValue);
                    i3 = i15 + 1;
                }
                iVar.a = i3;
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.e, android.bluetooth.BluetoothGattServerCallback
    public final void onCharacteristicWriteRequest(@NotNull BluetoothDevice bluetoothDevice, int i2, @NotNull BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z, boolean z2, int i3, @NotNull byte[] bArr) throws Throwable {
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothGattCharacteristic, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        super.onCharacteristicWriteRequest(bluetoothDevice, i2, bluetoothGattCharacteristic, z, z2, i3, bArr);
        h hVar = this.c.get();
        if (hVar != null) {
            hVar.c(new a(bluetoothDevice, bArr, this.b));
        }
        if (z2) {
            q = (n + 57) % 128;
            a(bluetoothDevice, i2, bArr);
        }
        int i4 = q + 49;
        n = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.e, android.bluetooth.BluetoothGattServerCallback
    public final void onConnectionStateChange(@NotNull BluetoothDevice bluetoothDevice, int i2, int i3) throws Throwable {
        int i4 = n + 39;
        q = i4 % 128;
        if (i4 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
            super.onConnectionStateChange(bluetoothDevice, i2, i3);
            this.c.get();
            throw null;
        }
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        super.onConnectionStateChange(bluetoothDevice, i2, i3);
        h hVar = this.c.get();
        if (hVar != null) {
            hVar.c(new C0092b(i3, this, bluetoothDevice, this.b));
            return;
        }
        int i5 = n + 19;
        q = i5 % 128;
        if (i5 % 2 == 0) {
            int i10 = 71 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.e, android.bluetooth.BluetoothGattServerCallback
    public final void onDescriptorWriteRequest(@NotNull BluetoothDevice bluetoothDevice, int i2, @NotNull BluetoothGattDescriptor bluetoothGattDescriptor, boolean z, boolean z2, int i3, @NotNull byte[] bArr) throws Throwable {
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothGattDescriptor, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        super.onDescriptorWriteRequest(bluetoothDevice, i2, bluetoothGattDescriptor, z, z2, i3, bArr);
        if (Arrays.equals(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE, bArr)) {
            Log4KeysLogger log4KeysLogger = this.e;
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            s((byte) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), View.resolveSize(0, 0) + 1616555537, 1626309811 + ((byte) KeyEvent.getModifierMetaStateMask()), (short) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) - 60), (-57) - ExpandableListView.getPackedPositionGroup(0L), objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(bluetoothDevice);
            log4KeysLogger.debug(sb.toString());
            h hVar = this.c.get();
            if (hVar != null) {
                hVar.c(new d(bluetoothDevice, bluetoothGattDescriptor, this.b));
            }
        } else if (Arrays.equals(BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE, bArr)) {
            Log4KeysLogger log4KeysLogger2 = this.e;
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr2 = new Object[1];
            s((byte) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), Gravity.getAbsoluteGravity(0, 0) + 1616555539, 1626309845 - Color.blue(0), (short) (ExpandableListView.getPackedPositionGroup(0L) - 59), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) - 56, objArr2);
            sb2.append(((String) objArr2[0]).intern());
            sb2.append(bluetoothDevice);
            log4KeysLogger2.debug(sb2.toString());
            h hVar2 = this.c.get();
            if (hVar2 != null) {
                hVar2.c(new c(bluetoothDevice, this.b));
                q = (n + 63) % 128;
            }
        }
        if (z2) {
            q = (n + 97) % 128;
            bluetoothGattDescriptor.setValue(bArr);
            a(bluetoothDevice, i2, bArr);
            q = (n + 89) % 128;
        }
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onMtuChanged(@NotNull BluetoothDevice bluetoothDevice, int i2) {
        Object[] objArr = {this, bluetoothDevice, Integer.valueOf(i2)};
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        b((int) SystemClock.elapsedRealtime(), (int) Runtime.getRuntime().freeMemory(), objArr, -1838469866, 1838469867, startUptimeMillis, Process.myPid());
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.e, android.bluetooth.BluetoothGattServerCallback
    public final void onNotificationSent(@NotNull BluetoothDevice bluetoothDevice, int i2) throws Throwable {
        q = (n + 39) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        super.onNotificationSent(bluetoothDevice, i2);
        h hVar = this.c.get();
        if (hVar != null) {
            hVar.c(new f(i2, this, bluetoothDevice, this.b));
            q = (n + 87) % 128;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.e, android.bluetooth.BluetoothGattServerCallback
    public final void onServiceAdded(int i2, @NotNull BluetoothGattService bluetoothGattService) throws Throwable {
        n = (q + 85) % 128;
        Intrinsics.checkNotNullParameter(bluetoothGattService, ResidentOffersDataFactory.EMPTY_STRING);
        super.onServiceAdded(i2, bluetoothGattService);
        Function2<Integer, BluetoothGattService, Unit> function2 = this.d;
        if (function2 != null) {
            int i3 = q + 63;
            n = i3 % 128;
            if (i3 % 2 == 0) {
                function2.invoke(Integer.valueOf(i2), bluetoothGattService);
            } else {
                function2.invoke(Integer.valueOf(i2), bluetoothGattService);
                throw null;
            }
        }
    }

    public static final /* synthetic */ Log4KeysLogger b(b bVar) {
        int i2 = q + 45;
        n = i2 % 128;
        int i3 = i2 % 2;
        Log4KeysLogger log4KeysLogger = bVar.e;
        if (i3 == 0) {
            return log4KeysLogger;
        }
        throw null;
    }

    public final void b(@NotNull BluetoothGattServer bluetoothGattServer) {
        q = (n + 123) % 128;
        Intrinsics.checkNotNullParameter(bluetoothGattServer, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = bluetoothGattServer;
        n = (q + 85) % 128;
    }

    private final void a(BluetoothDevice bluetoothDevice, int i2, byte[] bArr) throws Throwable {
        int i3;
        int i4;
        q = (n + 95) % 128;
        Log4KeysLogger log4KeysLogger = this.e;
        Object[] objArr = new Object[1];
        t(null, 127 - View.resolveSize(0, 0), null, "\u0082\u0089\u0083\u008b\u008a\u0089\u0082\u0088\u0087\u0086\u0083\u0085\u0084\u0083\u0082\u0081", objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        BluetoothGattServer bluetoothGattServer = this.a;
        if (bluetoothGattServer != null) {
            int i5 = q + 25;
            n = i5 % 128;
            if (i5 % 2 != 0) {
                i3 = 0;
                i4 = 1;
            } else {
                i3 = 0;
                i4 = 0;
            }
            bluetoothGattServer.sendResponse(bluetoothDevice, i2, i3, i4, bArr);
        }
    }
}
