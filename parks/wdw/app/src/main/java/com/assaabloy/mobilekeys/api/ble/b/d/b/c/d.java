package com.assaabloy.mobilekeys.api.ble.b.d.b.c;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattServer;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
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
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.SessionState;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e.h;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.o;
import com.e.b.s;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Semaphore;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public class d extends com.assaabloy.mobilekeys.api.ble.b.d.b.d implements com.assaabloy.mobilekeys.api.ble.b.d.c.b {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int $10;
    private static int $11;
    private static char[] f;
    private static long g;
    private static int i;
    private static int o;

    @Nullable
    private BluetoothGattServer a;

    @NotNull
    private final Log4KeysLogger b;

    @Nullable
    private c c;

    @Nullable
    private com.assaabloy.mobilekeys.api.ble.b.d.b.b d;

    @Nullable
    private UUID e;

    @Nullable
    private UUID h;

    @NotNull
    private SessionState j;

    static final class a extends Lambda implements Function1<String, Unit> {
        private /* synthetic */ BluetoothGattServer a;
        private /* synthetic */ BluetoothDevice b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(BluetoothGattServer bluetoothGattServer, BluetoothDevice bluetoothDevice) {
            super(1);
            this.a = bluetoothGattServer;
            this.b = bluetoothDevice;
        }

        public final /* synthetic */ Object invoke(Object obj) {
            String str = (String) obj;
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            d.c(d.this).warn(str);
            this.a.cancelConnection(this.b);
            return Unit.INSTANCE;
        }
    }

    static final class b extends Lambda implements Function1<byte[], Unit> {
        private /* synthetic */ BluetoothDevice a;
        private /* synthetic */ com.assaabloy.mobilekeys.api.ble.b.a.e e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.assaabloy.mobilekeys.api.ble.b.a.e eVar, BluetoothDevice bluetoothDevice) {
            super(1);
            this.e = eVar;
            this.a = bluetoothDevice;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(com.assaabloy.mobilekeys.api.ble.b.a.e eVar, byte[] bArr, d dVar, BluetoothDevice bluetoothDevice) throws Throwable {
            Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
            eVar.e(bArr);
            if (d.b(dVar) != SessionState.TRANSMIT) {
                String address = bluetoothDevice.getAddress();
                Intrinsics.checkNotNullExpressionValue(address, ResidentOffersDataFactory.EMPTY_STRING);
                d.b(dVar, eVar, address);
            }
        }

        public final /* synthetic */ Object invoke(Object obj) {
            final byte[] bArr = (byte[]) obj;
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            h hVarA = d.a(d.this);
            final com.assaabloy.mobilekeys.api.ble.b.a.e eVar = this.e;
            final d dVar = d.this;
            final BluetoothDevice bluetoothDevice = this.a;
            hVarA.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.d.b.c.a
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    d.b.d(eVar, bArr, dVar, bluetoothDevice);
                }
            });
            return Unit.INSTANCE;
        }
    }

    public static final class c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int b;
        private static long c;
        private static int g;
        private static char h;
        private static int i;

        @NotNull
        private final BluetoothDevice a;

        @NotNull
        private final com.assaabloy.mobilekeys.api.ble.b.a.e d;

        @NotNull
        private final com.assaabloy.mobilekeys.api.ble.b.c.e.c e;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r6, byte r7, byte r8) {
            /*
                int r7 = r7 + 4
                int r6 = r6 + 112
                int r8 = r8 * 2
                int r0 = 1 - r8
                byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.d.b.c.d.c.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                int r8 = 0 - r8
                r3 = -1
                if (r1 != 0) goto L16
                r4 = r3
                r3 = r1
                r1 = r7
                goto L30
            L16:
                r5 = r7
                r7 = r6
                r6 = r5
            L19:
                int r3 = r3 + 1
                byte r4 = (byte) r7
                r0[r3] = r4
                if (r3 != r8) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L26:
                int r6 = r6 + 1
                r4 = r1[r6]
                r5 = r7
                r7 = r6
                r6 = r4
                r4 = r3
                r3 = r1
                r1 = r5
            L30:
                int r6 = r6 + r1
                r1 = r7
                r7 = r6
                r6 = r1
                r1 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.c.d.c.$$c(int, byte, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            i = 0;
            g = 1;
            c = -5063132714524906105L;
            b = 739601799;
            h = (char) 36623;
        }

        public c(@NotNull com.assaabloy.mobilekeys.api.ble.b.c.e.c cVar, @NotNull BluetoothDevice bluetoothDevice, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.e eVar) {
            Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
            this.e = cVar;
            this.a = bluetoothDevice;
            this.d = eVar;
        }

        @NotNull
        private static c b(@NotNull com.assaabloy.mobilekeys.api.ble.b.c.e.c cVar, @NotNull BluetoothDevice bluetoothDevice, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.e eVar) {
            Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
            c cVar2 = new c(cVar, bluetoothDevice, eVar);
            int i2 = i + 71;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                return cVar2;
            }
            throw null;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0015  */
        /* JADX WARN: Code duplicated, block: B:9:0x0020  */
        private static void f(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            Object charArray;
            int i3 = $10 + 41;
            int i4 = i3 % 128;
            $11 = i4;
            int i5 = 2;
            int i10 = 0;
            if (i3 % 2 == 0) {
                int i11 = 26 / 0;
                if (str3 != null) {
                    $10 = (i4 + 99) % 128;
                    charArray = str3.toCharArray();
                } else {
                    charArray = str3;
                }
            } else if (str3 != null) {
                $10 = (i4 + 99) % 128;
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
            char[] cArr = (char[]) charArray;
            char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
            char[] charArray3 = str != null ? str.toCharArray() : str;
            com.e.b.h hVar = new com.e.b.h();
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int length2 = charArray3.length;
            char[] cArr3 = new char[length2];
            System.arraycopy(cArr, 0, cArr2, 0, length);
            System.arraycopy(charArray3, 0, cArr3, 0, length2);
            cArr2[0] = (char) (cArr2[0] ^ c2);
            cArr3[2] = (char) (cArr3[2] + ((char) i2));
            int length3 = charArray2.length;
            char[] cArr4 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(841 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 16 - View.MeasureSpec.getMode(i10), (char) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        int i12 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1198;
                        int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 18;
                        char deadChar = (char) KeyEvent.getDeadChar(i10, i10);
                        byte b2 = (byte) ($$b & 3);
                        byte b3 = (byte) (-b2);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i12, packedPositionType, deadChar, 1884845281, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i13 = cArr2[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = Integer.valueOf(cArr3[iIntValue]);
                    objArr4[1] = Integer.valueOf(i13);
                    objArr4[i10] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b4 = (byte) i10;
                        byte b5 = (byte) (b4 - 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2139 - (Process.getElapsedCpuTime() > r12 ? 1 : (Process.getElapsedCpuTime() == r12 ? 0 : -1)), 20 - Color.red(i10), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) - 1), -668933860, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i14 = cArr2[iIntValue2] * 32718;
                    Object[] objArr5 = new Object[i5];
                    objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                    objArr5[0] = Integer.valueOf(i14);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b10 = (byte) (-1);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionChild(r12) + 2041, AndroidCharacter.getMirror('0') - 28, (char) (ViewConfiguration.getJumpTapTimeout() >> 16), 1325999519, false, $$c((byte) ($$b - 4), b10, (byte) (b10 + 1)), new Class[]{cls, cls});
                    }
                    cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c3 = hVar.e;
                    cArr2[iIntValue2] = c3;
                    int i15 = hVar.d;
                    cArr4[i15] = (char) (((((long) (c3 ^ charArray2[i15])) ^ (c ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) b) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) h) ^ (-5063132714524906105L)))));
                    hVar.d = i15 + 1;
                    i5 = 2;
                    i10 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            String str4 = new String(cArr4);
            int i16 = $10 + 71;
            $11 = i16 % 128;
            if (i16 % 2 == 0) {
                throw null;
            }
            objArr[0] = str4;
        }

        static void init$0() {
            $$a = new byte[]{15, 18, 78, -115};
            $$b = 13;
        }

        @NotNull
        public final com.assaabloy.mobilekeys.api.ble.b.c.e.c a() {
            int i2 = i;
            int i3 = i2 + 47;
            g = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            com.assaabloy.mobilekeys.api.ble.b.c.e.c cVar = this.e;
            g = (i2 + 109) % 128;
            return cVar;
        }

        @NotNull
        public final com.assaabloy.mobilekeys.api.ble.b.a.e d() {
            int i2 = i + 9;
            int i3 = i2 % 128;
            g = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            com.assaabloy.mobilekeys.api.ble.b.a.e eVar = this.d;
            i = (i3 + 103) % 128;
            return eVar;
        }

        @NotNull
        public final BluetoothDevice e() {
            int i2 = g;
            int i3 = i2 + 5;
            i = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            BluetoothDevice bluetoothDevice = this.a;
            i = (i2 + 61) % 128;
            return bluetoothDevice;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                int i2 = i + 9;
                g = i2 % 128;
                if (i2 % 2 != 0) {
                    return true;
                }
                throw null;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (!Intrinsics.areEqual(this.e, cVar.e)) {
                g = (i + 41) % 128;
                return false;
            }
            if (!Intrinsics.areEqual(this.a, cVar.a) || !Intrinsics.areEqual(this.d, cVar.d)) {
                return false;
            }
            g = (i + 13) % 128;
            return true;
        }

        public final int hashCode() {
            int i2 = g + 65;
            i = i2 % 128;
            int iHashCode = i2 % 2 != 0 ? (((this.e.hashCode() - 29) / this.a.hashCode()) << 112) - this.d.hashCode() : (((this.e.hashCode() * 31) + this.a.hashCode()) * 31) + this.d.hashCode();
            int i3 = g + 97;
            i = i3 % 128;
            if (i3 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        @NotNull
        public final String toString() throws Throwable {
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            f(ExpandableListView.getPackedPositionGroup(0L), "\u0000\u0000\u0000\u0000", "딕\udce8訖밗ⵞΊꆳ槿\uf81eĻ棆袂哷㨻뿖\uf398ꤿ㘎棏\ue6e8\u0a0b贰쇌堟脝䞝\uf3f6\ude25ӭ臆\uecc9澾", (char) (8608 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), "ꔯ뤦龊ᘡ", objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(this.e);
            Object[] objArr2 = new Object[1];
            f(ViewConfiguration.getKeyRepeatDelay() >> 16, "\u0000\u0000\u0000\u0000", "ꢩ麢䜾濜輟\uf6b7ඁ\uf165뗱諾Ꙣ䉲ྨືﷰ⏆ﴘᘑ", (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 24788), "㚸뷞퐥敠", objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(this.a);
            Object[] objArr3 = new Object[1];
            f(ExpandableListView.getPackedPositionGroup(0L), "\u0000\u0000\u0000\u0000", "矗鱛\u2d69\uebef숦䔄Ἦ炬湄鸗", (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), "娒\ude32姎\uebef", objArr3);
            sb.append(((String) objArr3[0]).intern());
            sb.append(this.d);
            sb.append(')');
            String string = sb.toString();
            g = (i + 35) % 128;
            return string;
        }

        public static /* synthetic */ c e(c cVar, BluetoothDevice bluetoothDevice) {
            int i2 = g + 19;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                return b(cVar.e, bluetoothDevice, cVar.d);
            }
            b(cVar.e, bluetoothDevice, cVar.d);
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.b.d.b.c.d$d, reason: collision with other inner class name */
    static final class C0093d extends Lambda implements Function0<Unit> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static char c;
        private static char[] d;
        private static int e;

        private static String $$c(short s, short s2, byte b) {
            byte[] bArr = $$a;
            int i = s2 * 2;
            int i2 = b + 4;
            int i3 = s + 69;
            byte[] bArr2 = new byte[1 - i];
            int i4 = 0 - i;
            int i5 = -1;
            if (bArr == null) {
                i3 = i4 + (-i2);
                i2 = i2;
                bArr = bArr;
                i5 = -1;
            }
            while (true) {
                int i10 = i5 + 1;
                bArr2[i10] = (byte) i3;
                int i11 = i2 + 1;
                if (i10 == i4) {
                    return new String(bArr2, 0);
                }
                byte[] bArr3 = bArr;
                i3 += -bArr[i11];
                i2 = i11;
                bArr = bArr3;
                i5 = i10;
            }
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            a = 0;
            e = 1;
            d = new char[]{62970, 62938, 62944, 62967, 62963, 62934, 62899, 62940, 62945, 62974, 62951, 62973, 62964, 62984, 62948, 62968, 62985, 62961, 62919, 62972, 62962, 62960, 62975, 62966, 62965};
            c = (char) 49164;
        }

        C0093d() {
            super(0);
        }

        private void d() throws Throwable {
            a = (e + 43) % 128;
            Log4KeysLogger log4KeysLoggerC = d.c(d.this);
            Object[] objArr = new Object[1];
            f((byte) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 47), (ViewConfiguration.getScrollBarSize() >> 8) + 57, "\u0002\u000b\u000e\u0010\u0005\u0003\f\r\t\u0001\u0016\u0017\u0011\u0004\u0018\u0003\u000b\u0001\u0015\u0017\u0015\u0007\u000e\u000f\u0005\u0015㘤㘤\u0018\u0013\u0007\t\u0018\u0015\b\u0003\t\u0007\u000e\u000f\u0005\u000b\u0000\u0014\u0015\b\u0016\u0015\r\u0003\t\u0010\u0015\t\u0006\b㗼", objArr);
            log4KeysLoggerC.debug(((String) objArr[0]).intern());
            int i = a + 119;
            e = i % 128;
            if (i % 2 == 0) {
                int i2 = 24 / 0;
            }
        }

        private static void f(byte b, int i, String str, Object[] objArr) throws Throwable {
            char[] charArray;
            int i2;
            long j;
            if (str != null) {
                $11 = ($10 + 79) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            f fVar = new f();
            char[] cArr2 = d;
            Class cls = Integer.TYPE;
            int i3 = -725354824;
            int i4 = 0;
            int i5 = 1;
            if (cArr2 != null) {
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                int i10 = 0;
                while (i10 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i10])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                        if (objE == null) {
                            int iIndexOf = 2117 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                            int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4, i4) + 20;
                            char mode = (char) (View.MeasureSpec.getMode(i4) + 15338);
                            byte b2 = (byte) ($$b & 1);
                            byte b3 = (byte) (b2 - 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iIndexOf2, mode, 1923600289, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
                        }
                        cArr3[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i10++;
                        i3 = i3;
                        i5 = i5;
                        i4 = 0;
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
            int i11 = i3;
            int i12 = i5;
            Object[] objArr3 = {Integer.valueOf(c)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i11);
            long j2 = 0;
            if (objE2 == null) {
                int i13 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 2117;
                int i14 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 21;
                char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 15339);
                byte b4 = (byte) ($$b & 1);
                byte b5 = (byte) (b4 - 1);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i13, i14, bitsPerPixel, 1923600289, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
            char[] cArr4 = new char[i];
            if (i % 2 != 0) {
                i2 = i - 1;
                cArr4[i2] = (char) (cArr[i2] - b);
            } else {
                i2 = i;
            }
            char c2 = 2;
            if (i2 > i12) {
                $11 = ($10 + 33) % 128;
                fVar.a = 0;
                while (true) {
                    int i15 = fVar.a;
                    if (i15 >= i2) {
                        break;
                    }
                    char c3 = cArr[i15];
                    fVar.c = c3;
                    char c4 = cArr[i15 + 1];
                    fVar.d = c4;
                    if (c3 == c4) {
                        $11 = ($10 + 75) % 128;
                        cArr4[i15] = (char) (c3 - b);
                        cArr4[i15 + 1] = (char) (c4 - b);
                        j = j2;
                        c2 = c2;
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
                        objArr4[c2] = Integer.valueOf(cCharValue);
                        objArr4[1] = fVar;
                        j = j2;
                        objArr4[0] = fVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                        if (objE3 == null) {
                            int iIndexOf3 = 2386 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                            int i16 = (SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1)) + 16;
                            char c5 = (char) ((SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1)) + 4678);
                            Class cls2 = Integer.TYPE;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf3, i16, c5, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        int i17 = fVar.j;
                        if (iIntValue == i17) {
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = fVar;
                            objArr5[9] = Integer.valueOf(cCharValue);
                            objArr5[8] = fVar;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = fVar;
                            objArr5[4] = fVar;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[c2] = Integer.valueOf(cCharValue);
                            objArr5[1] = fVar;
                            objArr5[0] = fVar;
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                            if (objE4 == null) {
                                int windowTouchSlop = 1199 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                                int i18 = 19 - (SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1));
                                char cAlpha = (char) Color.alpha(0);
                                byte b10 = (byte) 0;
                                byte b11 = b10;
                                String str$$c = $$c(b10, b11, (byte) (b11 - 1));
                                Class cls3 = Integer.TYPE;
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop, i18, cAlpha, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                            int i19 = (fVar.e * cCharValue) + fVar.j;
                            int i20 = fVar.a;
                            cArr4[i20] = cArr2[iIntValue2];
                            cArr4[i20 + 1] = cArr2[i19];
                        } else {
                            c2 = c2;
                            int i21 = fVar.b;
                            int i22 = fVar.e;
                            if (i21 == i22) {
                                int i23 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i23;
                                int i24 = ((i17 + cCharValue) - 1) % cCharValue;
                                fVar.j = i24;
                                int i25 = (i22 * cCharValue) + i24;
                                int i26 = fVar.a;
                                cArr4[i26] = cArr2[(i21 * cCharValue) + i23];
                                cArr4[i26 + 1] = cArr2[i25];
                            } else {
                                int i27 = (i21 * cCharValue) + i17;
                                int i28 = (i22 * cCharValue) + fVar.h;
                                int i29 = fVar.a;
                                cArr4[i29] = cArr2[i27];
                                cArr4[i29 + 1] = cArr2[i28];
                            }
                            fVar.a += 2;
                            c2 = c2;
                            j2 = j;
                        }
                    }
                    fVar.a += 2;
                    c2 = c2;
                    j2 = j;
                }
            }
            int i30 = 0;
            while (i30 < i) {
                int i31 = $11 + 81;
                $10 = i31 % 128;
                if (i31 % 2 != 0) {
                    cArr4[i30] = (char) (cArr4[i30] ^ 20189);
                    i30 += 35;
                } else {
                    cArr4[i30] = (char) (cArr4[i30] ^ 13722);
                    i30++;
                }
            }
            objArr[0] = new String(cArr4);
        }

        static void init$0() {
            $$a = new byte[]{76, 106, -98, 40};
            $$b = 47;
        }

        public final /* synthetic */ Object invoke() throws Throwable {
            a = (e + 13) % 128;
            d();
            Unit unit = Unit.INSTANCE;
            a = (e + 87) % 128;
            return unit;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$f(byte r7, short r8, short r9) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.b.c.d.$$d
            int r8 = 111 - r8
            int r9 = r9 * 3
            int r9 = r9 + 4
            int r7 = r7 * 3
            int r7 = r7 + 1
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r9
            goto L29
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L29:
            int r9 = -r9
            int r8 = r8 + r9
            int r9 = r0 + 1
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.c.d.$$f(byte, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        o = 1;
        char[] cArr = new char[927];
        ByteBuffer.wrap("\u0003\u0011;\u0003sw«]ã\u008c\u001bìS\u0092\u008a/Âcú\u00152±j÷¢ÍÙ?\u0011ZId\u0081\u0095¹©ñò(o`\u0003\u0098|Ð°\b\u009d@ù\u007f7OÂwÔ?ºç\u0098¯LW$\u001f[ÆÕ\u008e\u0084¶¨~C&nî2\u0095ý]Á\u0005\u009cÍxõF½Ud¦\u009aâ¢ýê\u00912¼z|\u0082\u001fÊ\"\u0013\u0094[Ù \u0004\u0098NÐ\u001e\b>@ò¸\u0088ð±)Oa\tY'\u0091×É\u0094\u0001¼zX²yêy\"\u0094½z\u0085\u0001Í'\u0015V]Þ¥ÿíÍ4+|vDG\u008c¥Ô£\u001c\u0096ÈTðR¸*`\u001f(ÚÐ´\u0098\u0086A(\t\u00181'ùÙ¡\u0080iÛ\u0012QÚL\u0082\u0002JñrË:\u0087ã&«\u0003×íïè§\u0092\u007f»7oÏ\u0000\u0087,^Ô\u0016\u0082.ÿæ@¾\u0002vb\rÌÅù\u009d½UVmx%9üÑ´ºL\u0092\u0004\bÜC\u0094\u001a«Úcá;\u0089ó½\u008bdC\u0014\u001b1ÒÉê\u0086¢¨zA29Ê&\u0081ÊYç\u0011£)Má4¹=pÐ\bþÀ\u0083\u0098LPph\u0003/\u0082ç¥¿³w´\u000ffÇ\u000e\u009f$Væn\u008a&ºô\u0080Ì\u0085\u0084ä\\Ô\u0014\u0003ì.¤[}³5ÿ\r\u0092Å?\u009diUA.²æÝ¾Ðv;N\u001f\u0006\u0001ß¬\u0097\u0092oè',ÿ\u000f·~\u0088â-\"\u0015B]>\u0085YÍÊ5¦}\u0087¤iìjÔ\u001c\u001cþDá\u008c\u009e÷r?Ng\f¯â\u0097Óß\u0085\u0006{NW¶3þ÷&\u008dn©Q`\u0099IÁ?\t\u0010qÂ¹¨áÛ(\u0002\u0010\u0002X\u0017\u0080÷È©0\u009d{}£Së\rÓ³\u001bÊC\u0084\u008a\u007fòB:9böªÆ\u0092ûÕf\u001d[E9\u008d\u0012õ\u0084\u0094\u0085¬\u0081ää<Út\u0001\u008cmÄK\u001dûUïmÚ¥0ýi5MN²\u0086\u008eÞÆ\u00160.]fR¿ ÷Ð\u000fëG'\u009f\n×xè  \u009cx·T#l\u0004$\u0016ü\u0011´ÇL¯\u0004\u0089Ý{\u0095+\u00ad\u001be·=¼õ\u0084\u008eiFF\u001e\u000fÖîîÀ¦Ï\u007f`7KÏ?\u0087æ_\u0082ô\u0080Ì\u0085\u0084ÿ\\Ö\u0014\u0002ìm¤A}¹5ï\r\u0092Å-\u009doU\u000fô\u0080Ì\u0085\u0084ä\\Ô\u0014\u0003ì.¤[}³5ÿ\r\u0092Å:\u009doUA.¸æ\u0098¾Çv'NZ\u0006Uß§\u0097×oú' ÿ\u001a·r\u0088¡@\u008c\u0018°\u009f¬§¨ïÉ7ð\u007f#\u0087KÏp\u0016\u0092^Ãfí®\u001böE>cEÝ\u008d°Õý\u001d\u0017%<m*ô\u0097Ì\u0098\u0084ø\\Ý\u0014\u0003ì.¤A}³5«\rÖÅ0\u009dsUL.¹æ\u0093¾Êv6N\u0019\u0006Ußè\u0097\u0095oë'1ÿL·u\u0088\u00ad@É\u0018ÒÐÓ¨\u0013`h8@ñ\u008cÉå\u0081ÅY0\u0011@éO¢¡z\u00882ø\n7Â\u000b\u009aVSª+\u0084ã½»4s\u0001K\u007f\f²Ä\u008d\u009cùTÊgõ_÷\u0017\u008aÏ¤\u0087r\u007f\\7!îÁ¦\u008b\u009e£VN\u000e\u0014Æ(½Èu¯-²åHÝ{\u00950LÕ\u0004ëü\u0082´Rl}$\u001d\\Ãdç,\u0086ô¿¼lD\u0004\f?ÕÝ\u009d\u008c¥¢mX5\u0000W¡oË'²ÿ\u0096·IOl\u0007\u0005Þû\u0096ª®\u0095fr>4ö\b\u008dðE\u009f\u001d\u0091Õyí]¥\r|ª4ÛÌ³\u0084s\\\u000e\u0014:+ïãÅ»¼s\u0098\u000bGÃ;\u009b\u0013RÅô§Ì\u0083\u0084â\\Û\u0014\bì`¤[}¹5è\rÆÅ<\u009ddU\u000f.µæ\u009c¾Èv?NZ\u0006Sß\u00ad\u0097\u0094oû',ÿ\u001a·~\u0088¦@É\u0018öÐÐ¨\u0014`-8Pñ\u0086Éü\u0081ØY;\u0011bé\u000e9\u0098\u0001½I\u0084\u0091ºÙd!Yi!°Äø\u0092À«\bKP\u0014\u0098,ãÄ+îsó»@\u0083hË \u0012ÖZã¢\u008cê\u00122rz\u001fE\u0095ô°Ì\u009f\u0084ó\\Ë\u0014\u0004ì|¤\\}¾5î\rÖÅ\r\u009doUa.¹æ\u0089¾Ív5N\u0013\u0006Bß©\u0097\u0083o÷'*ÿ\u0002·hô±Ì\u008f\u0084ü\\×\u0014\u0013ìk¤q}¹5ý\rÛÅ:\u009deUf.¥æ¯¾Áv2N\u001e\u0006Xß\u009c\u0097\u0098oÌ' ÿ\u000f·~\u0088«@\u009f\u0018õÐ\u0085¨F`v8I\u001d#%\u001dmnµEý\u0081\u0005ùMã\u0094+ÜoäI,¨t÷¼ôÇ7\u000f=WS\u009f §\u008cïÊ6\u000e~\n\u0086^Î²\u0016\u009d^ìa9©\rñg\u0015\u0089-\u0082eö½\u0096õ\u001a\r'EK\u009c§ÔëìÏ$5|)´VÏ¾\u0007\u0097_Æ\u0097?¯\u0007ç\u0006>áv¼\u008eûÆ9\u001e\u0000Vfi¤¡\u008fùí1ÞI(\u0081eÙI\u0010\u009e(Ð`Ý¸#ðx\bBC®\u009bÕÓÑë/#\u001f{Y²¶Ê\u009a\u0002ðô\u0080Ì\u008b\u0084ÿ\\\u009f\u0014\u0013ì.¤B}®5â\rÆÅ<\u009d U_.·æ\u009e¾Ïv6N\u000e\u0006\u000fßè\u0097¹oñ'1ÿL·x\u0088\u00ad@\u0087\u0018þÐÚ¨\u0005`y8Qñ\u0087Éª\u0081ÞY*\u0011'é\\¢°z\u009b2Â\n!Â\r\u009aES½+\u0093ãù»ds\u0007Ku\fûÄÈ\u009cìTÃõjÍt\u0085\u0019]3\u0015óí\u009b¥½|B4P\f:ÄÇ\u009c\u0095T /\u0001ç&¿,wÝOâ\u0007¹ÞV\u0096\u007fn\u0016&\u0084þ·¶\u009b\u0089DD¯|\u00974îìÏ¤\u001e\\f\u0014{Í¥\u0085ô½Ëu,-jåV\u009e®ô³Ì\u008b\u0084ò\\Ó\u0014\u0002ìz¤g}¹5è\r×Å0\u009dvUJ.²æÇ¾\u0084ôãÌ\u008c\u0084ã\\×\u0014\nì4¤\u0015-\u008b\u0015¹]ß\u0085ðÍ85@}k¤\u0093ìßÔí\u001c\u0001DY\u008cF÷\u0084?\u008egö¯\u001a\u0097.ßz\u0006\u009cN©¶Âþ\f&8nIQ\u0091\u0099§+\u0006\u0013\u0003[b\u0083RË\u00853æ{\u0094¢.ê-ÒS\u001aºBò\u008a\u0089ñ>9\u001eaZ©¡\u0091ÜÙ×\u0000/H\u0012°sø¦ \u009eÍ¿õº½Ãeê--Õ_\u009dcD\u0080\fÕ4ùü\u000f¤Pl~\u0017¹ß°\u0087ôO\nw,?ræ\u0092®èVÈ\u001e\tÆs\u008eS±\u009cy¿!Ûéé\u00917YU\u0001+ÈºðÚ¸ü`G(VÐt\u009b\u0092C·\u000b´3\u001dû'£|j\u009b\u0012¬ÚÖã½Û\u008d\u0093÷Kè\u0003\u001cû|³Hj¨\"ý\u001aÅqÍIÍ\u0001¹Ù\u009a\u0091Mi-!Søü°¬\u0088\u009d@s\u00183Ð\u001b«õc\u009b;\u0081ótËP\u0083\u000bZë\u0012Õêâ¢#".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 927);
        f = cArr;
        g = -1027441613958624022L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull h hVar, @NotNull Context context, @NotNull com.assaabloy.mobilekeys.api.ble.b.d.b.a aVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.c.e.d dVar) throws Throwable {
        super(hVar, context, aVar, dVar);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {d.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.b = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getSize(0) + 704, 42 - View.getDefaultSize(0, 0), (char) ((Process.myPid() >> 22) + 4770), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            this.j = SessionState.CLOSED;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private boolean c(@NotNull String str, @NotNull byte[] bArr) throws Throwable {
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        BluetoothGattServer bluetoothGattServer = this.a;
        if (bluetoothGattServer == null) {
            Log4KeysLogger log4KeysLogger = this.b;
            Object[] objArr = new Object[1];
            q(47 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (57609 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 632 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr);
            log4KeysLogger.debug(((String) objArr[0]).intern());
            return false;
        }
        c cVar = this.c;
        if (cVar != null) {
            int i2 = o + 89;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.areEqual(cVar.a().address(), str);
                throw null;
            }
            if (Intrinsics.areEqual(cVar.a().address(), str) && cVar.a().b) {
                o = (i + 93) % 128;
                BluetoothGattCharacteristic characteristic = bluetoothGattServer.getService(this.e).getCharacteristic(this.h);
                BluetoothDevice bluetoothDeviceE = cVar.e();
                Intrinsics.checkNotNullExpressionValue(characteristic, ResidentOffersDataFactory.EMPTY_STRING);
                boolean zA = a(bluetoothGattServer, bluetoothDeviceE, characteristic, bArr);
                i = (o + 83) % 128;
                return zA;
            }
        }
        Log4KeysLogger log4KeysLogger2 = this.b;
        Object[] objArr2 = new Object[1];
        q((ViewConfiguration.getWindowTouchSlop() >> 8) + 54, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 679 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr2);
        log4KeysLogger2.debug(((String) objArr2[0]).intern(), str);
        return false;
    }

    public static /* synthetic */ Object d(int i2, Object[] objArr, int i3, int i4, int i5, int i10, int i11) {
        int i12 = ~i3;
        int i13 = ~(i12 | i10);
        int i14 = ~i4;
        int i15 = ~(i14 | i10);
        int i16 = i13 | i15;
        int i17 = ~i10;
        int i18 = ~(i17 | i3);
        int i19 = (~(i4 | i12)) | i18 | i15;
        int i20 = (~(i14 | i3)) | (~(i17 | i14)) | i18;
        int i21 = i10 + i3 + i11 + ((-954185507) * i2) + (2055044340 * i5);
        int i22 = i21 * i21;
        int i23 = ((1110557339 * i10) - 760807424) + ((-878567756) * i3) + ((-1537228134) * i16) + (i19 * 768614067) + (768614067 * i20) + ((-1647181824) * i11) + (1313472512 * i2) + (606601216 * i5) + ((-1232666624) * i22);
        int i24 = (i10 * 1290134917) + 267690129 + (i3 * 1290136780) + (i16 * (-1242)) + (i19 * 621) + (i20 * 621) + (i11 * 1290136159) + (i2 * 826674179) + (i5 * 1594648204) + (i22 * 572063744);
        int i25 = i23 + (i24 * i24 * 607715328);
        if (i25 != 1) {
            return i25 != 2 ? a(objArr) : b(objArr);
        }
        return e(objArr);
    }

    static void init$0() {
        $$d = new byte[]{59, 78, 0, -43};
        $$e = 50;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x017e  */
    /* JADX WARN: Code duplicated, block: B:37:0x017f  */
    private static void q(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        o oVar = new o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i2) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(f[i3 + i5])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1218;
                    int doubleTapTimeout = 19 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    i4 = -171558535;
                    char c3 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1);
                    byte b2 = $$d[2];
                    byte b3 = b2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, doubleTapTimeout, c3, 1794125508, false, $$f(b3, (byte) (b3 + 1), b2), new Class[]{cls});
                } else {
                    i4 = -171558535;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                Object[] objArr3 = {l, Long.valueOf(i5), Long.valueOf(g), Integer.valueOf(c2)};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 2100;
                    int trimmedLength = 19 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    char cRed = (char) (60986 - Color.red(0));
                    byte b4 = $$d[2];
                    byte b5 = b4;
                    String str$$f = $$f(b4, b5, b5);
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, trimmedLength, cRed, -386512572, false, str$$f, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {oVar, oVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 2385, 16 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
        char[] cArr = new char[i2];
        oVar.a = 0;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            $11 = ($10 + 103) % 128;
            cArr[i10] = (char) jArr[i10];
            Object[] objArr5 = {oVar, oVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE4 == null) {
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - Drawable.resolveOpacity(0, 0), Color.argb(0, 0, 0, 0) + 17, (char) (Color.red(0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            $10 = ($11 + 125) % 128;
        }
    }

    public final void a(@NotNull BluetoothDevice bluetoothDevice) throws Throwable {
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.b;
        Object[] objArr = new Object[1];
        q(32 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), ((byte) KeyEvent.getModifierMetaStateMask()) + 573, objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), bluetoothDevice.getAddress());
        Object[] objArr2 = new Object[1];
        q(28 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) ((-16717422) - Color.rgb(0, 0, 0)), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 604, objArr2);
        String strIntern = ((String) objArr2[0]).intern();
        c cVar = this.c;
        if (cVar == null) {
            Log4KeysLogger log4KeysLogger2 = this.b;
            StringBuilder sb = new StringBuilder();
            sb.append(strIntern);
            Object[] objArr3 = new Object[1];
            q(Gravity.getAbsoluteGravity(0, 0) + 33, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 41793), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 450, objArr3);
            sb.append(((String) objArr3[0]).intern());
            log4KeysLogger2.error(sb.toString());
            return;
        }
        o = (i + 39) % 128;
        if (Intrinsics.areEqual(bluetoothDevice.getAddress(), cVar.e().getAddress())) {
            d(cVar, bluetoothDevice);
            com.assaabloy.mobilekeys.api.ble.b.a.e eVarD = cVar.d();
            String address = bluetoothDevice.getAddress();
            Intrinsics.checkNotNullExpressionValue(address, ResidentOffersDataFactory.EMPTY_STRING);
            e(eVarD, address);
            int i2 = i + 5;
            o = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            return;
        }
        Log4KeysLogger log4KeysLogger3 = this.b;
        StringBuilder sb2 = new StringBuilder();
        Object[] objArr4 = new Object[1];
        q((ViewConfiguration.getTapTimeout() >> 16) + 38, (char) View.MeasureSpec.getSize(0), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 484, objArr4);
        sb2.append(((String) objArr4[0]).intern());
        sb2.append(bluetoothDevice.getAddress());
        Object[] objArr5 = new Object[1];
        q(ExpandableListView.getPackedPositionChild(0L) + 27, (char) (52599 - (ViewConfiguration.getPressedStateDuration() >> 16)), 520 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr5);
        sb2.append(((String) objArr5[0]).intern());
        sb2.append(cVar.e().getAddress());
        log4KeysLogger3.error(sb2.toString());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    public final void b(@NotNull BluetoothDevice bluetoothDevice) throws Throwable {
        String address;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.ble.b.c.e.c cVar = new com.assaabloy.mobilekeys.api.ble.b.c.e.c(bluetoothDevice.getAddress(), bluetoothDevice.getName());
        if (i().c(cVar)) {
            BluetoothGattServer bluetoothGattServer = this.a;
            if (bluetoothGattServer == null) {
                Log4KeysLogger log4KeysLogger = this.b;
                Object[] objArr = new Object[1];
                q((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 60, (char) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 9069), (ViewConfiguration.getJumpTapTimeout() >> 16) + 106, objArr);
                log4KeysLogger.warn(((String) objArr[0]).intern());
                return;
            }
            int i2 = (o + 7) % 128;
            i = i2;
            c cVar2 = this.c;
            if (cVar2 != null) {
                o = (i2 + 35) % 128;
                BluetoothDevice bluetoothDeviceE = cVar2.e();
                if (bluetoothDeviceE != null) {
                    address = bluetoothDeviceE.getAddress();
                } else {
                    address = null;
                }
            } else {
                address = null;
            }
            if (Intrinsics.areEqual(address, bluetoothDevice.getAddress())) {
                return;
            }
            int i3 = i + 95;
            o = i3 % 128;
            if (i3 % 2 == 0) {
                return;
            }
            bluetoothGattServer.connect(bluetoothDevice, false);
            a aVar = new a(bluetoothGattServer, bluetoothDevice);
            if (!i().a(bluetoothDevice.getAddress())) {
                StringBuilder sb = new StringBuilder();
                Object[] objArr2 = new Object[1];
                q(27 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) View.combineMeasuredStates(0, 0), Color.red(0) + 166, objArr2);
                sb.append(((String) objArr2[0]).intern());
                sb.append(bluetoothDevice.getAddress());
                Object[] objArr3 = new Object[1];
                q(Gravity.getAbsoluteGravity(0, 0) + 55, (char) (55745 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 192, objArr3);
                sb.append(((String) objArr3[0]).intern());
                sb.append(bluetoothDevice.getAddress());
                aVar.invoke(sb.toString());
                return;
            }
            c cVar3 = this.c;
            if (cVar3 != null) {
                StringBuilder sb2 = new StringBuilder();
                Object[] objArr4 = new Object[1];
                q(View.resolveSizeAndState(0, 0, 0) + 28, (char) (KeyEvent.normalizeMetaState(0) + 24583), 247 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr4);
                sb2.append(((String) objArr4[0]).intern());
                sb2.append(cVar3.e().getAddress());
                Object[] objArr5 = new Object[1];
                q(24 - Color.argb(0, 0, 0, 0), (char) (41166 - Gravity.getAbsoluteGravity(0, 0)), View.MeasureSpec.makeMeasureSpec(0, 0) + 275, objArr5);
                sb2.append(((String) objArr5[0]).intern());
                sb2.append(bluetoothDevice.getAddress());
                aVar.invoke(sb2.toString());
                return;
            }
            Log4KeysLogger log4KeysLogger2 = this.b;
            StringBuilder sb3 = new StringBuilder();
            Object[] objArr6 = new Object[1];
            q(((byte) KeyEvent.getModifierMetaStateMask()) + 14, (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 299 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr6);
            sb3.append(((String) objArr6[0]).intern());
            sb3.append(bluetoothDevice.getAddress());
            log4KeysLogger2.debug(sb3.toString());
            com.assaabloy.mobilekeys.api.ble.b.a.e eVarE = i().e(cVar);
            if (eVarE != null && eVarE.e(cVar)) {
                eVarE.e(new com.assaabloy.mobilekeys.common.c.c.e(new b(eVarE, bluetoothDevice), new C0093d()));
                this.c = new c(cVar, bluetoothDevice, eVarE);
                b(SessionState.CONNECTED);
            } else {
                StringBuilder sb4 = new StringBuilder();
                Object[] objArr7 = new Object[1];
                q(28 - (Process.myPid() >> 22), (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), 312 - Color.red(0), objArr7);
                sb4.append(((String) objArr7[0]).intern());
                sb4.append(cVar.address());
                aVar.invoke(sb4.toString());
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.d
    public boolean e() throws Throwable {
        com.assaabloy.mobilekeys.api.ble.b.c.e.d dVarH = h();
        int i2 = 0;
        Semaphore semaphore = new Semaphore(0);
        h hVarJ = j();
        Intrinsics.checkNotNullExpressionValue(hVarJ, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.ble.b.d.b.b bVar = new com.assaabloy.mobilekeys.api.ble.b.d.b.b(hVarJ, this, new e(semaphore));
        this.d = bVar;
        BluetoothGattServer bluetoothGattServerOpenGattServer = g().openGattServer(f(), bVar);
        char c2 = 16;
        if (bluetoothGattServerOpenGattServer == null) {
            Log4KeysLogger log4KeysLogger = this.b;
            Object[] objArr = new Object[1];
            q(26 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (63367 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), KeyEvent.getMaxKeyCode() >> 16, objArr);
            log4KeysLogger.error(((String) objArr[0]).intern());
            return false;
        }
        int i3 = i;
        int i4 = i3 + 31;
        o = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        o = (i3 + 95) % 128;
        this.a = bluetoothGattServerOpenGattServer;
        Log4KeysLogger log4KeysLogger2 = this.b;
        StringBuilder sb = new StringBuilder();
        char c3 = '0';
        Object[] objArr2 = new Object[1];
        q(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 21, (char) (47950 - Color.argb(0, 0, 0, 0)), 26 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr2);
        sb.append(((String) objArr2[0]).intern());
        String string = Long.toString(((long) bluetoothGattServerOpenGattServer.hashCode()) & 4294967295L, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, ResidentOffersDataFactory.EMPTY_STRING);
        sb.append(StringsKt.padStart(string, 8, '0'));
        log4KeysLogger2.debug(sb.toString());
        Iterator<Integer> it = dVarH.j().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            UUID uuidB = com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.b(dVarH.b(), iIntValue);
            UUID uuidE = com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.e(dVarH.i(), iIntValue);
            UUID uuidFromString = UUID.fromString(dVarH.a());
            Log4KeysLogger log4KeysLogger3 = this.b;
            StringBuilder sb2 = new StringBuilder();
            char c4 = c2;
            int i10 = i2;
            com.assaabloy.mobilekeys.api.ble.b.c.e.d dVar = dVarH;
            Object[] objArr3 = new Object[1];
            q(9 - View.resolveSizeAndState(i2, i2, i2), (char) (28274 - (Process.myPid() >> 22)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c3) + 47, objArr3);
            sb2.append(((String) objArr3[i10]).intern());
            sb2.append(uuidB);
            Object[] objArr4 = new Object[1];
            q(17 - (Process.myPid() >> 22), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 21735), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 55, objArr4);
            sb2.append(((String) objArr4[i10]).intern());
            sb2.append(uuidE);
            Object[] objArr5 = new Object[1];
            q(13 - View.combineMeasuredStates(i10, i10), (char) (18841 - (ExpandableListView.getPackedPositionForGroup(i10) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i10) == 0L ? 0 : -1))), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i10, i10) + 73, objArr5);
            sb2.append(((String) objArr5[i10]).intern());
            sb2.append(uuidFromString);
            log4KeysLogger3.debug(sb2.toString());
            bVar.b(bluetoothGattServerOpenGattServer);
            BluetoothGattDescriptor bluetoothGattDescriptor = new BluetoothGattDescriptor(uuidFromString, 17);
            bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
            BluetoothGattCharacteristic bluetoothGattCharacteristic = new BluetoothGattCharacteristic(uuidE, 20, 17);
            bluetoothGattCharacteristic.setWriteType(1);
            bluetoothGattCharacteristic.addDescriptor(bluetoothGattDescriptor);
            BluetoothGattService bluetoothGattService = new BluetoothGattService(uuidB, 0);
            bluetoothGattService.addCharacteristic(bluetoothGattCharacteristic);
            bluetoothGattServerOpenGattServer.addService(bluetoothGattService);
            semaphore.acquire();
            dVarH = dVar;
            c2 = c4;
            i2 = 0;
            c3 = '0';
        }
        i().e();
        return true;
    }

    public final void d(@NotNull BluetoothDevice bluetoothDevice) throws Throwable {
        i = (o + 11) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr = new Object[1];
        q((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 12, (char) (43108 - View.MeasureSpec.getMode(0)), 438 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr);
        String strIntern = ((String) objArr[0]).intern();
        c cVar = this.c;
        if (cVar == null) {
            Log4KeysLogger log4KeysLogger = this.b;
            StringBuilder sb = new StringBuilder();
            sb.append(strIntern);
            Object[] objArr2 = new Object[1];
            q(KeyEvent.normalizeMetaState(0) + 33, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 41795), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 450, objArr2);
            sb.append(((String) objArr2[0]).intern());
            log4KeysLogger.error(sb.toString());
            int i2 = i + 95;
            o = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            return;
        }
        i = (o + 57) % 128;
        if (Intrinsics.areEqual(bluetoothDevice.getAddress(), cVar.e().getAddress())) {
            i().e(cVar.a(), this.j);
            cVar.d().a();
            b(SessionState.DISCONNECTED);
            this.c = null;
            return;
        }
        Log4KeysLogger log4KeysLogger2 = this.b;
        StringBuilder sb2 = new StringBuilder();
        Object[] objArr3 = new Object[1];
        q((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 38, (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 483, objArr3);
        sb2.append(((String) objArr3[0]).intern());
        sb2.append(bluetoothDevice.getAddress());
        Object[] objArr4 = new Object[1];
        q(25 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (52599 - Color.alpha(0)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 521, objArr4);
        sb2.append(((String) objArr4[0]).intern());
        sb2.append(cVar.e().getAddress());
        log4KeysLogger2.error(sb2.toString());
    }

    public static final class e extends Lambda implements Function2<Integer, BluetoothGattService, Unit> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char[] c;
        private static long d;
        private static int e;
        private static int g;
        private static int j;
        private /* synthetic */ Semaphore b;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r7, short r8, short r9) {
            /*
                int r8 = r8 * 2
                int r8 = 3 - r8
                int r9 = r9 * 2
                int r9 = 1 - r9
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.b.c.d.e.$$a
                int r7 = r7 + 112
                byte[] r1 = new byte[r9]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r0
                r5 = r2
                r0 = r8
                goto L2b
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r7
                int r5 = r3 + 1
                r1[r3] = r4
                int r8 = r8 + 1
                if (r5 != r9) goto L25
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L25:
                r3 = r0[r8]
                r6 = r0
                r0 = r8
                r8 = r3
                r3 = r6
            L2b:
                int r8 = -r8
                int r7 = r7 + r8
                r8 = r0
                r0 = r3
                r3 = r5
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.c.d.e.$$c(short, short, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            j = 0;
            g = 1;
            d = -5063132714524906105L;
            e = 739601799;
            a = (char) 18091;
            c = new char[]{31682, 31643, 31616, 31644, 31638, 31666, 31682, 31652, 31635, 31643, 31646, 31673, 31693, 31670, 31695, 31655, 31641, 31643, 31616, 31644, 31638, 31672, 31687, 31664, 31673, 31652, 31675, 31672, 31669, 31695, 31655, 31683, 31646, 31643, 31635, 31652, 31682, 31666, 31638, 31644, 31616, 31643, 31641, 31655, 31695, 31669, 31672, 31687, 31672, 31638, 31644, 31616, 31643, 31641, 31655, 31695, 31670, 31693, 31695, 31652, 31673, 31664, 31486, 31426, 31443, 31445, 31424, 31443, 31445, 31471, 31452, 31471, 31483, 31443, 31445, 31471, 31449, 31441, 31471, 31685, 31639, 31634, 31656, 31634, 31644, 31638, 31638, 31641, 31639, 31655, 31657, 31638, 31636, 31689, 31643, 31638, 31636, 31639, 31639, 31655, 31657, 31638, 31636, 31638, 31639, 31634, 31656, 31695, 31677, 31646, 31679, 31649, 31617, 31641, 31644, 31617, 31646, 31641, 31672, 31673, 31638, 31644, 31616, 31643, 31641, 31639, 31683, 31643, 31642, 31642, 31659, 31655, 31638, 31636, 31638, 31639, 31634, 31656, 31634, 31644, 31724, 31684, 31682, 31681, 31667, 31689, 31619, 31646, 31639, 31639, 31638, 31634, 31642, 31644, 31653, 31651, 31634, 31643, 31617, 31616, 31621, 31617, 31637, 31643, 31643, 31671, 31648, 31644, 31636, 31644, 31619, 31645, 31646, 31622, 31651, 31672, 31636, 31643, 31619, 31649, 31688, 31652, 31682, 31636, 31640, 31639, 31642, 31619, 31616, 31659, 31662, 31644, 31638, 31678, 31572, 31577, 31573, 31599, 31602, 31601, 31570, 31575, 31578, 31573, 31570, 31578, 31610, 31608, 31575, 31606, 31625, 31591, 31569, 31571, 31568, 31571, 31581, 31580, 31572, 31596, 31568, 31686, 31638, 31640, 31644, 31638, 31640, 31643, 31645, 31633, 31664, 31680, 31682, 31670, 31638, 31643, 31636, 31639, 31638, 31643, 31636, 31635, 31644, 31638};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Semaphore semaphore) {
            super(2);
            this.b = semaphore;
        }

        private void e(@NotNull BluetoothGattService bluetoothGattService) {
            g = (j + 25) % 128;
            Intrinsics.checkNotNullParameter(bluetoothGattService, ResidentOffersDataFactory.EMPTY_STRING);
            this.b.release();
            j = (g + 91) % 128;
        }

        private static void f(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            String str4 = ResidentOffersDataFactory.EMPTY_STRING;
            if (str3 != null) {
                $10 = ($11 + 23) % 128;
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
            int i2 = 2;
            Object obj = null;
            if (str != null) {
                int i3 = $11 + 27;
                $10 = i3 % 128;
                if (i3 % 2 != 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray2 = str.toCharArray();
            } else {
                charArray2 = str;
            }
            char[] cArr2 = charArray2;
            com.e.b.h hVar = new com.e.b.h();
            int length = cArr.length;
            char[] cArr3 = new char[length];
            int length2 = cArr2.length;
            char[] cArr4 = new char[length2];
            int i4 = 0;
            System.arraycopy(cArr, 0, cArr3, 0, length);
            System.arraycopy(cArr2, 0, cArr4, 0, length2);
            cArr3[0] = (char) (cArr3[0] ^ c2);
            cArr4[2] = (char) (cArr4[2] + ((char) i));
            int length3 = charArray3.length;
            char[] cArr5 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                $10 = ($11 + 105) % 128;
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((-16776376) - Color.rgb(i4, i4, i4), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 16, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 59307), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        int iLastIndexOf = 1198 - TextUtils.lastIndexOf(str4, '0', i4);
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(i4) + 19;
                        char capsMode = (char) TextUtils.getCapsMode(str4, i4, i4);
                        byte b = $$a[1];
                        byte b2 = (byte) (b - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, bitsPerPixel, capsMode, 1884845281, false, $$c(b, b2, b2), new Class[]{Object.class});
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
                        int i10 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 2138;
                        int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 20;
                        char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                        byte b3 = (byte) ($$a[1] - 1);
                        byte b4 = b3;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i10, keyRepeatTimeout, modifierMetaStateMask, -668933860, false, $$c(b3, b4, b4), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i11 = cArr3[iIntValue2] * 32718;
                    char c3 = cArr4[iIntValue];
                    int i12 = i2;
                    Object[] objArr5 = new Object[i12];
                    objArr5[1] = Integer.valueOf(c3);
                    objArr5[i4] = Integer.valueOf(i11);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        int i13 = (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 2039;
                        int i14 = (CdmaCellLocation.convertQuartSecToDecDegrees(i4) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i4) == 0.0d ? 0 : -1)) + 20;
                        char size = (char) View.MeasureSpec.getSize(i4);
                        byte b5 = (byte) ($$a[1] - 1);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i13, i14, size, 1325999519, false, $$c((byte) 9, b5, b5), new Class[]{cls, cls});
                    }
                    obj = null;
                    cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c4 = hVar.e;
                    cArr3[iIntValue2] = c4;
                    int i15 = hVar.d;
                    cArr5[i15] = (char) (((((long) (c4 ^ charArray3[i15])) ^ (d ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) e) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) a) ^ (-5063132714524906105L)))));
                    hVar.d = i15 + 1;
                    i4 = i4;
                    i2 = i12;
                    str4 = str4;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            objArr[i4] = new String(cArr5);
        }

        private static void h(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            int i;
            long j2;
            int length;
            char[] cArr;
            int i2;
            String str2 = str;
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            s sVar = new s();
            int i3 = 0;
            int i4 = iArr[0];
            byte b = 1;
            int i5 = iArr[1];
            int i10 = iArr[2];
            int i11 = iArr[3];
            char[] cArr2 = c;
            Class cls = Integer.TYPE;
            if (cArr2 != null) {
                int i12 = $10 + 57;
                $11 = i12 % 128;
                if (i12 % 2 == 0) {
                    length = cArr2.length;
                    cArr = new char[length];
                    i2 = 1;
                } else {
                    length = cArr2.length;
                    cArr = new char[length];
                    i2 = 0;
                }
                while (i2 < length) {
                    try {
                        byte b2 = b;
                        Object[] objArr2 = {Integer.valueOf(cArr2[i2])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1934;
                            int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 20;
                            char absoluteGravity = (char) Gravity.getAbsoluteGravity(i3, i3);
                            byte b3 = (byte) ($$a[b2] - 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, minimumFlingVelocity, absoluteGravity, -1365535612, false, $$c((byte) 8, b3, b3), new Class[]{cls});
                        }
                        cArr[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i2++;
                        b = b2;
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
                cArr2 = cArr;
            }
            byte[] bArr2 = bArr;
            byte b4 = b;
            char[] cArr3 = new char[i5];
            System.arraycopy(cArr2, i4, cArr3, 0, i5);
            if (bArr2 != null) {
                char[] cArr4 = new char[i5];
                sVar.e = 0;
                char c2 = 0;
                while (true) {
                    int i13 = sVar.e;
                    if (i13 >= i5) {
                        break;
                    }
                    byte b5 = b4;
                    if (bArr2[i13] == b5) {
                        char c3 = cArr3[i13];
                        j2 = 0;
                        Object[] objArr3 = new Object[2];
                        objArr3[b5] = Integer.valueOf(c2);
                        objArr3[0] = Integer.valueOf(c3);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE2 == null) {
                            int packedPositionGroup = 1659 - ExpandableListView.getPackedPositionGroup(0L);
                            int defaultSize = 19 - View.getDefaultSize(0, 0);
                            char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                            byte[] bArr3 = $$a;
                            byte b10 = (byte) (bArr3[0] + 1);
                            byte b11 = (byte) (bArr3[1] - 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup, defaultSize, cIndexOf, 1956421081, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                        }
                        cArr4[i13] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        j2 = 0;
                        Object[] objArr4 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c2)};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE3 == null) {
                            int iResolveOpacity = 1621 - Drawable.resolveOpacity(0, 0);
                            int maximumDrawingCacheSize = 18 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                            char cRed = (char) Color.red(0);
                            byte b12 = $$a[0];
                            byte b13 = (byte) (b12 - 5);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity, maximumDrawingCacheSize, cRed, -1206098790, false, $$c(b12, b13, b13), new Class[]{cls, cls});
                        }
                        cArr4[i13] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    }
                    c2 = cArr4[sVar.e];
                    Object[] objArr5 = {sVar, sVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 422, 54 - ExpandableListView.getPackedPositionChild(j2), (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    b4 = 1;
                }
                $10 = ($11 + 105) % 128;
                cArr3 = cArr4;
            }
            if (i11 > 0) {
                $10 = ($11 + 103) % 128;
                char[] cArr5 = new char[i5];
                i = 0;
                System.arraycopy(cArr3, 0, cArr5, 0, i5);
                int i14 = i5 - i11;
                System.arraycopy(cArr5, 0, cArr3, i14, i11);
                System.arraycopy(cArr5, i11, cArr3, 0, i14);
            } else {
                i = 0;
            }
            if (z) {
                $11 = ($10 + 33) % 128;
                char[] cArr6 = new char[i5];
                sVar.e = i;
                while (true) {
                    int i15 = sVar.e;
                    if (i15 >= i5) {
                        break;
                    }
                    $11 = ($10 + 75) % 128;
                    cArr6[i15] = cArr3[(i5 - i15) - 1];
                    sVar.e = i15 + 1;
                }
                cArr3 = cArr6;
            }
            if (i10 > 0) {
                sVar.e = 0;
                $10 = ($11 + 33) % 128;
                while (true) {
                    int i16 = sVar.e;
                    if (i16 >= i5) {
                        break;
                    }
                    cArr3[i16] = (char) (cArr3[i16] - iArr[2]);
                    sVar.e = i16 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        static void init$0() {
            $$a = new byte[]{5, 1, -36, 24};
            $$b = 133;
        }

        public final /* synthetic */ Object invoke(Object obj, Object obj2) {
            j = (g + 39) % 128;
            e((BluetoothGattService) obj2);
            Unit unit = Unit.INSTANCE;
            g = (j + 117) % 128;
            return unit;
        }

        /* JADX WARN: Type inference failed for: r9v0 */
        /* JADX WARN: Type inference failed for: r9v3 */
        public static Object[] e(Context context, int i, int i2) {
            char c2;
            Object obj = null;
            int i3 = 0;
            if (context == null) {
                Object[] objArr = {new int[]{i}, new int[]{i}, null, new int[1]};
                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                int i4 = (-412272444) + (((~(152228167 | elapsedCpuTime)) | 575485277) * 672);
                int i5 = ~elapsedCpuTime;
                int i10 = i2 + i4 + (((~(elapsedCpuTime | 575485277)) | (~((-152228168) | i5))) * (-672)) + (((~((-575485278) | i5)) | 575480856) * 672);
                int i11 = i10 ^ (i10 << 13);
                int i12 = i11 ^ (i11 >>> 17);
                ((int[]) objArr[3])[0] = i12 ^ (i12 << 5);
                return objArr;
            }
            try {
                try {
                    Object[] objArr2 = new Object[1];
                    f(View.resolveSizeAndState(0, 0, 0), "\u0000\u0000\u0000\u0000", "\ueb17㭋禶뻖\udbb1籓넵㾦쌺럾됃\uf10f歒ࠦ㎾웞㥡糂諓궃괗慟芬\uf181춌堪璗\ueb09㕽퉮븺\ue4a9᷸ݷ捋黏\uf1bcߏ", (char) Gravity.getAbsoluteGravity(0, 0), "猐謋ᐬ\ue5db", objArr2);
                    Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
                    Object[] objArr4 = new Object[1];
                    h(false, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001", new int[]{0, 31, 0, 26}, objArr4);
                    try {
                        Object[] objArr5 = {((String) objArr4[0]).intern()};
                        c2 = 3;
                        try {
                            Object[] objArr6 = new Object[1];
                            f((-1) - ExpandableListView.getPackedPositionChild(0L), "\u0000\u0000\u0000\u0000", "\ueb17㭋禶뻖\udbb1籓넵㾦쌺럾됃\uf10f歒ࠦ㎾웞㥡糂諓궃괗慟芬\uf181춌堪璗\ueb09㕽퉮븺\ue4a9᷸ݷ捋黏\uf1bcߏ", (char) View.MeasureSpec.getMode(0), "猐謋ᐬ\ue5db", objArr6);
                            objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                            Object[] objArr7 = new Object[1];
                            h(true, "\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000", new int[]{31, 31, 0, 0}, objArr7);
                            try {
                                Object[] objArr8 = {((String) objArr7[0]).intern()};
                                Object[] objArr9 = new Object[1];
                                f(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1, "\u0000\u0000\u0000\u0000", "\ueb17㭋禶뻖\udbb1籓넵㾦쌺럾됃\uf10f歒ࠦ㎾웞㥡糂諓궃괗慟芬\uf181춌堪璗\ueb09㕽퉮븺\ue4a9᷸ݷ捋黏\uf1bcߏ", (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), "猐謋ᐬ\ue5db", objArr9);
                                objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                                try {
                                    Object[] objArr10 = new Object[1];
                                    f(View.getDefaultSize(0, 0) - 1874962324, "\u0000\u0000\u0000\u0000", "逸ῆ缹訅\uf1f5뿤䱈\uf4ce㠟꧞⽕尨蔌鑲ή\ue492棜䀫ឱ嘑覧\uf397傱", (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), "沿㹘Ґ蕜", objArr10);
                                    Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                                    Object[] objArr11 = new Object[1];
                                    h(true, null, new int[]{62, 17, 190, 4}, objArr11);
                                    Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                                    try {
                                        Object[] objArr12 = new Object[1];
                                        f(TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) - 1874962324, "\u0000\u0000\u0000\u0000", "逸ῆ缹訅\uf1f5뿤䱈\uf4ce㠟꧞⽕尨蔌鑲ή\ue492棜䀫ឱ嘑覧\uf397傱", (char) Color.argb(0, 0, 0, 0), "沿㹘Ґ蕜", objArr12);
                                        Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                        Object[] objArr13 = new Object[1];
                                        h(true, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000", new int[]{79, 14, 0, 7}, objArr13);
                                        try {
                                            Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                            Object[] objArr15 = new Object[1];
                                            h(true, "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001", new int[]{93, 33, 0, 0}, objArr15);
                                            Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                            Object[] objArr16 = new Object[1];
                                            h(true, "\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001", new int[]{126, 14, 0, 1}, objArr16);
                                            Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                            Object[] objArr17 = new Object[1];
                                            f(TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), "\u0000\u0000\u0000\u0000", "絰垞ጔ쟢昃湼岆ܶ룒흧봺ᮏ羣ᨣꜝ\uf4cd❋ꆰ竷䓮㥅虖駋蜗ᑷꦂ⦆㖿ꃸ㯮", (char) (12260 - KeyEvent.getDeadChar(0, 0)), "蜈㍆\ue41e츯", objArr17);
                                            Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                            int i13 = 16;
                                            Object[] objArr18 = new Object[1];
                                            f(ViewConfiguration.getPressedStateDuration() >> 16, "\u0000\u0000\u0000\u0000", "\u008b⨮⑮\uda03毣荮\uf12d꺃\uda96짮", (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), "烤헤ස몞", objArr18);
                                            Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                            int length = objArr19.length;
                                            int i14 = 0;
                                            while (i14 < length) {
                                                Object obj2 = objArr19[i14];
                                                Object[] objArr20 = new Object[1];
                                                h(true, "\u0001\u0001\u0001\u0001\u0000", new int[]{140, 5, i3, i3}, objArr20);
                                                try {
                                                    Object[] objArr21 = {((String) objArr20[i3]).intern()};
                                                    int[] iArr = {145, 37, i3, i13};
                                                    Object[] objArr22 = new Object[1];
                                                    h(i3, "\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000", iArr, objArr22);
                                                    Class<?> cls5 = Class.forName(((String) objArr22[i3]).intern());
                                                    Object[] objArr23 = new Object[1];
                                                    h(true, "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000", new int[]{182, 11, i3, i3}, objArr23);
                                                    Object objInvoke3 = cls5.getMethod(((String) objArr23[i3]).intern(), String.class).invoke(obj, objArr21);
                                                    try {
                                                        Object[] objArr24 = new Object[1];
                                                        h(false, "\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001", new int[]{193, 28, 57, 26}, objArr24);
                                                        Class<?> cls6 = Class.forName(((String) objArr24[0]).intern());
                                                        Object[] objArr25 = new Object[1];
                                                        f(978484742 - Color.argb(0, 0, 0, 0), "\u0000\u0000\u0000\u0000", "ޕ登Ὣ퓗仕강\uedd8\udc7e硵淀凡", (char) ExpandableListView.getPackedPositionType(0L), "ې剾\ud83aꆈ", objArr25);
                                                        try {
                                                            Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[0]).intern(), null).invoke(obj2, null))};
                                                            Object[] objArr27 = new Object[1];
                                                            h(false, "\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000", new int[]{145, 37, 0, 16}, objArr27);
                                                            Class<?> cls7 = Class.forName(((String) objArr27[0]).intern());
                                                            Object[] objArr28 = new Object[1];
                                                            f(((byte) KeyEvent.getModifierMetaStateMask()) + 1773882399, "\u0000\u0000\u0000\u0000", "ꔜ௫㌬糚\ue511ꚋ訔貊\ueabcᷧ紬絍\uea54苢\udd6e絶瞐涻ϔ", (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 13371), "Ấ뭌㭩뀴", objArr28);
                                                            Object objInvoke4 = cls7.getMethod(((String) objArr28[0]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                            for (int i15 = 0; i15 < 2; i15++) {
                                                                Object obj3 = objArr3[i15];
                                                                try {
                                                                    Object[] objArr29 = new Object[1];
                                                                    f(View.MeasureSpec.getSize(0), "\u0000\u0000\u0000\u0000", "䤞筻랒揊\uf32b쬑誫⥡\uefad㗆⽒ဦ㷹㳢ꔒ뒊咀⽢貕\ua6f9喓猟ࠨ\uf08c\ue94c얇హ☿闩棑\uf76b鶲\uded6\ue542", (char) (ImageFormat.getBitsPerPixel(0) + 1), "瓶饷떛嗀", objArr29);
                                                                    Class<?> cls8 = Class.forName(((String) objArr29[0]).intern());
                                                                    Object[] objArr30 = new Object[1];
                                                                    h(true, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", new int[]{221, 23, 0, 0}, objArr30);
                                                                    if (obj3.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                        Object[] objArr31 = {new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                                                                        int startUptimeMillis = (int) Process.getStartUptimeMillis();
                                                                        int i16 = ~startUptimeMillis;
                                                                        int i17 = 1726100596 + (((~((-1001029857) | i16)) | 731939008 | (~(273316411 | i16)) | (~((-4225564) | startUptimeMillis))) * (-84));
                                                                        int i18 = (~(startUptimeMillis | 273316411)) | 1001029856;
                                                                        int i19 = ~(i16 | (-273316412));
                                                                        int i20 = i2 + i17 + ((i18 | i19) * (-84)) + ((4225563 | i19) * 84) + 16;
                                                                        int i21 = (i20 << 13) ^ i20;
                                                                        int i22 = i21 ^ (i21 >>> 17);
                                                                        ((int[]) objArr31[c2])[0] = i22 ^ (i22 << 5);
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
                                                            i14++;
                                                            i13 = 16;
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
                }
            } catch (Throwable unused2) {
                c2 = 3;
            }
            Object[] objArr32 = new Object[4];
            objArr32[0] = new int[]{i};
            objArr32[1] = new int[]{i};
            objArr32[c2] = new int[1];
            objArr32[2] = null;
            int iNextInt = new Random().nextInt(691728487);
            int i23 = ~iNextInt;
            int i24 = i2 + 1960146020 + (((~(iNextInt | (-245237478))) | (~((-828377355) | i23)) | 100663909) * (-68)) + ((~((-144573569) | i23)) * (-68)) + (((~(245237477 | i23)) | (-972950923)) * 68);
            int i25 = i24 ^ (i24 << 13);
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr32[c2])[0] = i26 ^ (i26 << 5);
            return objArr32;
        }
    }

    public static final /* synthetic */ h a(d dVar) {
        int i2 = i + 125;
        o = i2 % 128;
        if (i2 % 2 == 0) {
            dVar.j();
            throw null;
        }
        h hVarJ = dVar.j();
        int i3 = i + 57;
        o = i3 % 128;
        if (i3 % 2 != 0) {
            return hVarJ;
        }
        throw null;
    }

    public static final /* synthetic */ Log4KeysLogger c(d dVar) {
        int i2 = (i + 15) % 128;
        o = i2;
        Log4KeysLogger log4KeysLogger = dVar.b;
        i = (i2 + 105) % 128;
        return log4KeysLogger;
    }

    public boolean a(@NotNull BluetoothGattServer bluetoothGattServer, @NotNull BluetoothDevice bluetoothDevice, @NotNull BluetoothGattCharacteristic bluetoothGattCharacteristic, @NotNull byte[] bArr) throws Throwable {
        i = (o + 19) % 128;
        Intrinsics.checkNotNullParameter(bluetoothGattServer, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothGattCharacteristic, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        bluetoothGattCharacteristic.setValue(bArr);
        boolean zNotifyCharacteristicChanged = bluetoothGattServer.notifyCharacteristicChanged(bluetoothDevice, bluetoothGattCharacteristic, false);
        Log4KeysLogger log4KeysLogger = this.b;
        Object[] objArr = new Object[1];
        q(26 - (ViewConfiguration.getTapTimeout() >> 16), (char) (Color.alpha(0) + 507), Gravity.getAbsoluteGravity(0, 0) + 733, objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), Boolean.valueOf(zNotifyCharacteristicChanged));
        i = (o + 75) % 128;
        return zNotifyCharacteristicChanged;
    }

    public final void d(@NotNull BluetoothDevice bluetoothDevice, @NotNull BluetoothGattDescriptor bluetoothGattDescriptor) throws Throwable {
        i = (o + 39) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothGattDescriptor, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr = new Object[1];
        q(25 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 546, objArr);
        String strIntern = ((String) objArr[0]).intern();
        c cVar = this.c;
        if (cVar != null) {
            int i2 = (i + 95) % 128;
            o = i2;
            i = (i2 + 99) % 128;
            if (!Intrinsics.areEqual(bluetoothDevice.getAddress(), cVar.e().getAddress())) {
                Log4KeysLogger log4KeysLogger = this.b;
                StringBuilder sb = new StringBuilder();
                Object[] objArr2 = new Object[1];
                q(38 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), 482 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr2);
                sb.append(((String) objArr2[0]).intern());
                sb.append(bluetoothDevice.getAddress());
                Object[] objArr3 = new Object[1];
                q((ViewConfiguration.getKeyRepeatDelay() >> 16) + 26, (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 52599), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 521, objArr3);
                sb.append(((String) objArr3[0]).intern());
                sb.append(cVar.e().getAddress());
                log4KeysLogger.error(sb.toString());
                return;
            }
            cVar.a().b = true;
            this.h = bluetoothGattDescriptor.getCharacteristic().getUuid();
            this.e = bluetoothGattDescriptor.getCharacteristic().getService().getUuid();
            b(SessionState.SUBSCRIBED);
            d(cVar, bluetoothDevice);
            return;
        }
        Log4KeysLogger log4KeysLogger2 = this.b;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strIntern);
        Object[] objArr4 = new Object[1];
        q((ViewConfiguration.getLongPressTimeout() >> 16) + 33, (char) (41794 - (ViewConfiguration.getScrollBarSize() >> 8)), 450 - Gravity.getAbsoluteGravity(0, 0), objArr4);
        sb2.append(((String) objArr4[0]).intern());
        log4KeysLogger2.error(sb2.toString());
    }

    private static /* synthetic */ Object a(Object[] objArr) throws Throwable {
        d dVar = (d) objArr[0];
        BluetoothDevice bluetoothDevice = (BluetoothDevice) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        i = (o + 23) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr2 = new Object[1];
        q((ViewConfiguration.getEdgeSlop() >> 16) + 10, (char) (5907 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 894 - View.MeasureSpec.getMode(0), objArr2);
        String strIntern = ((String) objArr2[0]).intern();
        c cVar = dVar.c;
        if (cVar != null) {
            int i2 = i + 15;
            o = i2 % 128;
            if (i2 % 2 != 0) {
                if (!Intrinsics.areEqual(bluetoothDevice.getAddress(), cVar.e().getAddress())) {
                    Log4KeysLogger log4KeysLogger = dVar.b;
                    StringBuilder sb = new StringBuilder();
                    Object[] objArr3 = new Object[1];
                    q(View.MeasureSpec.getSize(0) + 38, (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), (ViewConfiguration.getEdgeSlop() >> 16) + 483, objArr3);
                    sb.append(((String) objArr3[0]).intern());
                    sb.append(bluetoothDevice.getAddress());
                    Object[] objArr4 = new Object[1];
                    q(26 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 52600), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 521, objArr4);
                    sb.append(((String) objArr4[0]).intern());
                    sb.append(cVar.e().getAddress());
                    log4KeysLogger.error(sb.toString());
                    i = (o + 89) % 128;
                    return null;
                }
                dVar.d(cVar, bluetoothDevice);
                cVar.d().d(iIntValue);
                return null;
            }
            Intrinsics.areEqual(bluetoothDevice.getAddress(), cVar.e().getAddress());
            throw null;
        }
        Log4KeysLogger log4KeysLogger2 = dVar.b;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strIntern);
        Object[] objArr5 = new Object[1];
        q((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 32, (char) (41794 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), View.MeasureSpec.getSize(0) + 450, objArr5);
        sb2.append(((String) objArr5[0]).intern());
        log4KeysLogger2.error(sb2.toString());
        i = (o + 39) % 128;
        return null;
    }

    public static final /* synthetic */ SessionState b(d dVar) {
        int i2 = o;
        i = (i2 + 13) % 128;
        SessionState sessionState = dVar.j;
        i = (i2 + 67) % 128;
        return sessionState;
    }

    public static final /* synthetic */ void b(d dVar, com.assaabloy.mobilekeys.api.ble.b.a.e eVar, String str) throws Throwable {
        int i2 = i + 107;
        o = i2 % 128;
        int i3 = i2 % 2;
        dVar.e(eVar, str);
        if (i3 == 0) {
            int i4 = 3 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.d
    public boolean b() throws Throwable {
        int i2 = i + 111;
        int i3 = i2 % 128;
        o = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        BluetoothGattServer bluetoothGattServer = this.a;
        if (bluetoothGattServer != null) {
            Log4KeysLogger log4KeysLogger = this.b;
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            q(Color.argb(0, 0, 0, 0) + 21, (char) (15573 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 84, objArr);
            sb.append(((String) objArr[0]).intern());
            String string = Long.toString(((long) bluetoothGattServer.hashCode()) & 4294967295L, CharsKt.checkRadix(16));
            Intrinsics.checkNotNullExpressionValue(string, ResidentOffersDataFactory.EMPTY_STRING);
            sb.append(StringsKt.padStart(string, 8, '0'));
            log4KeysLogger.debug(sb.toString());
            bluetoothGattServer.close();
            this.a = null;
            this.d = null;
            this.e = null;
            this.h = null;
            i().g();
        } else {
            i = (i3 + 105) % 128;
        }
        int i4 = i + 1;
        o = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 95 / 0;
        }
        return true;
    }

    private static /* synthetic */ Object e(Object[] objArr) throws Throwable {
        Unit unit;
        d dVar = (d) objArr[0];
        SessionState sessionState = (SessionState) objArr[1];
        Intrinsics.checkNotNullParameter(sessionState, ResidentOffersDataFactory.EMPTY_STRING);
        BluetoothGattServer bluetoothGattServer = dVar.a;
        if (bluetoothGattServer != null) {
            int i2 = o;
            int i3 = i2 + 95;
            i = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            c cVar = dVar.c;
            if (cVar != null) {
                Log4KeysLogger log4KeysLogger = dVar.b;
                StringBuilder sb = new StringBuilder();
                Object[] objArr2 = new Object[1];
                q(19 - (KeyEvent.getMaxKeyCode() >> 16), (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 27435), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 340, objArr2);
                sb.append(((String) objArr2[0]).intern());
                sb.append(cVar.e().getAddress());
                log4KeysLogger.debug(sb.toString());
                bluetoothGattServer.cancelConnection(cVar.e());
                dVar.b(sessionState);
                dVar.d(cVar.e());
                dVar.c = null;
                unit = Unit.INSTANCE;
            } else {
                i = (i2 + 33) % 128;
                unit = null;
            }
        } else {
            unit = null;
        }
        if (unit == null) {
            i = (o + 17) % 128;
            Log4KeysLogger log4KeysLogger2 = dVar.b;
            Object[] objArr3 = new Object[1];
            q(54 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (Process.myTid() >> 22), 359 - View.MeasureSpec.getMode(0), objArr3);
            log4KeysLogger2.warn(((String) objArr3[0]).intern());
        }
        return null;
    }

    private final void d(c cVar, BluetoothDevice bluetoothDevice) {
        int i2 = i + 77;
        o = i2 % 128;
        if (i2 % 2 == 0) {
            this.c = c.e(cVar, bluetoothDevice);
            int i3 = 99 / 0;
        } else {
            this.c = c.e(cVar, bluetoothDevice);
        }
    }

    private static /* synthetic */ Object b(Object[] objArr) throws Throwable {
        d dVar = (d) objArr[0];
        BluetoothDevice bluetoothDevice = (BluetoothDevice) objArr[1];
        byte[] bArr = (byte[]) objArr[2];
        o = (i + 41) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr2 = new Object[1];
        q(14 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (45084 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0)), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 759, objArr2);
        String strIntern = ((String) objArr2[0]).intern();
        c cVar = dVar.c;
        if (cVar != null) {
            int i2 = o + 81;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 11 / 0;
            }
            if (!Intrinsics.areEqual(bluetoothDevice.getAddress(), cVar.e().getAddress())) {
                Log4KeysLogger log4KeysLogger = dVar.b;
                StringBuilder sb = new StringBuilder();
                Object[] objArr3 = new Object[1];
                q((ViewConfiguration.getJumpTapTimeout() >> 16) + 38, (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 483, objArr3);
                sb.append(((String) objArr3[0]).intern());
                sb.append(bluetoothDevice.getAddress());
                Object[] objArr4 = new Object[1];
                q(View.resolveSize(0, 0) + 26, (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 52599), 521 - ExpandableListView.getPackedPositionGroup(0L), objArr4);
                sb.append(((String) objArr4[0]).intern());
                sb.append(cVar.e().getAddress());
                log4KeysLogger.error(sb.toString());
                return null;
            }
            cVar.d().e();
            dVar.d(cVar, bluetoothDevice);
            Log4KeysLogger log4KeysLogger2 = dVar.b;
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr5 = new Object[1];
            q((ViewConfiguration.getTapTimeout() >> 16) + 16, (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 773, objArr5);
            sb2.append(((String) objArr5[0]).intern());
            sb2.append(HexUtils.toHex(bArr));
            Object[] objArr6 = new Object[1];
            q((ViewConfiguration.getEdgeSlop() >> 16) + 7, (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), 789 - Color.blue(0), objArr6);
            sb2.append(((String) objArr6[0]).intern());
            sb2.append(bluetoothDevice.getAddress());
            log4KeysLogger2.debug(sb2.toString());
            cVar.d().a(bArr);
            com.assaabloy.mobilekeys.api.ble.b.a.e eVarD = cVar.d();
            String address = bluetoothDevice.getAddress();
            Intrinsics.checkNotNullExpressionValue(address, ResidentOffersDataFactory.EMPTY_STRING);
            dVar.e(eVarD, address);
            return null;
        }
        Log4KeysLogger log4KeysLogger3 = dVar.b;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(strIntern);
        Object[] objArr7 = new Object[1];
        q((KeyEvent.getMaxKeyCode() >> 16) + 33, (char) (41794 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 449, objArr7);
        sb3.append(((String) objArr7[0]).intern());
        log4KeysLogger3.error(sb3.toString());
        return null;
    }

    public final void e(@NotNull BluetoothDevice bluetoothDevice) throws Throwable {
        i = (o + 93) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr = new Object[1];
        q(ExpandableListView.getPackedPositionChild(0L) + 28, (char) (55613 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING)), 844 - AndroidCharacter.getMirror('0'), objArr);
        String strIntern = ((String) objArr[0]).intern();
        c cVar = this.c;
        if (cVar != null) {
            if (!Intrinsics.areEqual(bluetoothDevice.getAddress(), cVar.e().getAddress())) {
                Log4KeysLogger log4KeysLogger = this.b;
                StringBuilder sb = new StringBuilder();
                Object[] objArr2 = new Object[1];
                q(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 38, (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), 483 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr2);
                sb.append(((String) objArr2[0]).intern());
                sb.append(bluetoothDevice.getAddress());
                Object[] objArr3 = new Object[1];
                q(View.resolveSizeAndState(0, 0, 0) + 26, (char) (ExpandableListView.getPackedPositionGroup(0L) + 52599), View.getDefaultSize(0, 0) + 521, objArr3);
                sb.append(((String) objArr3[0]).intern());
                sb.append(cVar.e().getAddress());
                log4KeysLogger.error(sb.toString());
                return;
            }
            cVar.a().b = false;
            d(cVar, bluetoothDevice);
            b(SessionState.UNSUBSCRIBED);
            o = (i + 57) % 128;
            return;
        }
        Log4KeysLogger log4KeysLogger2 = this.b;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strIntern);
        Object[] objArr4 = new Object[1];
        q(33 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (41793 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 450 - View.resolveSize(0, 0), objArr4);
        sb2.append(((String) objArr4[0]).intern());
        log4KeysLogger2.error(sb2.toString());
    }

    private final void b(SessionState sessionState) {
        o = (i + 33) % 128;
        this.j = sessionState;
        i().b(sessionState);
        int i2 = i + 87;
        o = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void e(com.assaabloy.mobilekeys.api.ble.b.a.e eVar, String str) throws Throwable {
        i = (o + 41) % 128;
        if (eVar.c()) {
            int i2 = i + 1;
            o = i2 % 128;
            if (i2 % 2 != 0) {
                byte[] bArrB = eVar.b();
                if (bArrB != null) {
                    int i3 = (o + 109) % 128;
                    i = i3;
                    int i4 = i3 + 49;
                    o = i4 % 128;
                    if (i4 % 2 == 0) {
                        b(SessionState.TRANSMIT);
                        c(str, bArrB);
                        int i5 = 79 / 0;
                        return;
                    } else {
                        b(SessionState.TRANSMIT);
                        c(str, bArrB);
                        return;
                    }
                }
                Log4KeysLogger log4KeysLogger = this.b;
                Object[] objArr = new Object[1];
                q(((byte) KeyEvent.getModifierMetaStateMask()) + 25, (char) (57222 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), (ViewConfiguration.getTouchSlop() >> 8) + 823, objArr);
                log4KeysLogger.warn(((String) objArr[0]).intern());
                return;
            }
            eVar.b();
            throw null;
        }
        b(SessionState.RECEIVE);
        Log4KeysLogger log4KeysLogger2 = this.b;
        Object[] objArr2 = new Object[1];
        q(46 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (14655 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), (Process.myTid() >> 22) + 847, objArr2);
        log4KeysLogger2.debug(((String) objArr2[0]).intern());
        int i10 = i + 31;
        o = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.b
    public final void b(@NotNull com.assaabloy.mobilekeys.api.ble.b.a.c cVar) throws Throwable {
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.b;
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        q(22 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (34118 - (ViewConfiguration.getJumpTapTimeout() >> 16)), Color.green(0) + 904, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(cVar.getMessage());
        log4KeysLogger.debug(sb.toString());
        i().e(this.j);
        int i2 = i + 33;
        o = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public final void e(@NotNull BluetoothDevice bluetoothDevice, int i2) {
        d(Thread.currentThread().getPriority(), new Object[]{this, bluetoothDevice, Integer.valueOf(i2)}, 1135125859, (int) SystemClock.elapsedRealtime(), (int) Process.getElapsedCpuTime(), -1135125859, (int) Process.getStartUptimeMillis());
    }

    public final void e(@NotNull BluetoothDevice bluetoothDevice, @NotNull byte[] bArr) {
        d((int) SystemClock.uptimeMillis(), new Object[]{this, bluetoothDevice, bArr}, -1075326855, (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime(), 1075326857, Process.myPid());
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.d
    public final void e(@NotNull SessionState sessionState) {
        d(new Random().nextInt(1490621756), new Object[]{this, sessionState}, -1421803853, new Random().nextInt(475378999), (int) Process.getStartElapsedRealtime(), 1421803854, new Random().nextInt());
    }
}
