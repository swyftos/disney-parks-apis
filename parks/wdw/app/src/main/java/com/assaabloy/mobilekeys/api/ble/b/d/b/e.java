package com.assaabloy.mobilekeys.api.ble.b.d.b;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattServerCallback;
import android.bluetooth.BluetoothGattService;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.ble.util.GattErrors;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import com.e.b.i;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public class e extends BluetoothGattServerCallback {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] a;
    private static boolean b;
    private static int c;
    private static boolean e;
    private static char f;
    private static int g;
    private static long h;
    private static int i;
    private static int j;

    @NotNull
    private final Log4KeysLogger d;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r7, short r8, byte r9) {
        /*
            int r8 = r8 * 3
            int r8 = 1 - r8
            int r9 = 121 - r9
            int r7 = r7 * 2
            int r7 = 4 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.b.e.$$a
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r0
            r4 = r2
            r0 = r9
            r9 = r7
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
            int r9 = r9 + 1
            int r7 = r7 + r0
            r0 = r9
            r9 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.e.$$c(short, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        g = 1;
        a = new char[]{10252, 10253, 10272, 10246, 10240, 10359, 10250, 10256, 10242, 10251, 10244, 10435, 10360, 10366, 10352, 10297, 10358, 10279, 10353, 10355, 10257, 10247, 10354, 10443, 10442, 10255, 10356, 10357, 10302, 10447, 10282, 10245, 10274, 10278, 10363, 10260};
        c = 359803107;
        b = true;
        e = true;
        h = 6803626298886469364L;
        i = 739601799;
        f = (char) 28039;
    }

    public e() throws Throwable {
        try {
            Object[] objArr = {e.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.d = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(703 - ExpandableListView.getPackedPositionChild(0L), 42 - ExpandableListView.getPackedPositionType(0L), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 4769), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void init$0() {
        $$a = new byte[]{10, -106, 126, 55};
        $$b = 199;
    }

    private static void p(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        int length;
        char[] cArr;
        int i3;
        String str3 = str2;
        $10 = ($11 + 79) % 128;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        i iVar = new i();
        char[] cArr2 = a;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int i4 = $11 + 57;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                length = cArr2.length;
                cArr = new char[length];
                i3 = 1;
            } else {
                length = cArr2.length;
                cArr = new char[length];
                i3 = 0;
            }
            while (i3 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i3])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 283, MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 47, (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i3++;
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
        Object[] objArr3 = {Integer.valueOf(c)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1678 - (KeyEvent.getMaxKeyCode() >> 16), (Process.myTid() >> 22) + 20, (char) (View.resolveSize(0, 0) + 8384), 716742762, false, $$c(b2, b3, (byte) (b3 | 18)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (e) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr3 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i5 = iVar.a;
                int i10 = iVar.d;
                if (i5 >= i10) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                $10 = ($11 + 83) % 128;
                cArr3[i5] = (char) (cArr2[bArr[(i10 - 1) - i5] + i2] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Drawable.resolveOpacity(0, 0) + 236, ImageFormat.getBitsPerPixel(0) + 47, (char) (41138 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else {
            if (b) {
                int length3 = charArray.length;
                iVar.d = length3;
                char[] cArr4 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i11 = iVar.a;
                    int i12 = iVar.d;
                    if (i11 >= i12) {
                        break;
                    }
                    $11 = ($10 + 31) % 128;
                    cArr4[i11] = (char) (cArr2[charArray[(i12 - 1) - i11] - i2] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 235, 45 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (41137 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
                String str4 = new String(cArr4);
                int i13 = $11 + 97;
                $10 = i13 % 128;
                if (i13 % 2 != 0) {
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
                int i14 = iVar.a;
                int i15 = iVar.d;
                if (i14 >= i15) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    $11 = ($10 + 45) % 128;
                    cArr5[i14] = (char) (cArr2[iArr[(i15 - 1) - i14] - i2] - iIntValue);
                    iVar.a = i14 + 1;
                }
            }
        }
    }

    private static void r(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3 = ($10 + 65) % 128;
        $11 = i3;
        if (str3 != null) {
            $10 = (i3 + 87) % 128;
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        h hVar = new h();
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int length2 = charArray3.length;
        char[] cArr3 = new char[length2];
        int i4 = 0;
        System.arraycopy(cArr, 0, cArr2, 0, length);
        System.arraycopy(charArray3, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c2);
        int i5 = 2;
        cArr3[2] = (char) (cArr3[2] + ((char) i2));
        int length3 = charArray2.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollDefaultDelay() >> 16) + 840, 17 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 59307), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i4;
                    byte b3 = b2;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Color.rgb(i4, i4, i4) + 16778415, 18 - (ExpandableListView.getPackedPositionForGroup(i4) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i4) == 0L ? 0 : -1)), (char) (Process.myPid() >> 22), 1884845281, false, $$c(b2, b3, (byte) (b3 | 8)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i10 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i5] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(i10);
                objArr4[i4] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b4 = (byte) i4;
                    byte b5 = b4;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.normalizeMetaState(i4) + 2138, ((byte) KeyEvent.getModifierMetaStateMask()) + SeosApduFactory.INS_CORE_ADMINISTRATION, (char) (ViewConfiguration.getLongPressTimeout() >> 16), -668933860, false, $$c(b4, b5, (byte) (b5 | 9)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i11 = cArr2[iIntValue2] * 32718;
                int i12 = i5;
                Object[] objArr5 = new Object[i12];
                objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                objArr5[i4] = Integer.valueOf(i11);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    int i13 = i4;
                    byte b10 = (byte) i13;
                    byte b11 = b10;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i13), 20 - Color.blue(i13), (char) ExpandableListView.getPackedPositionType(0L), 1325999519, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                }
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c3 = hVar.e;
                cArr2[iIntValue2] = c3;
                int i14 = hVar.d;
                cArr4[i14] = (char) (((((long) (c3 ^ charArray2[i14])) ^ (h ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) i) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) f) ^ (-5063132714524906105L)))));
                hVar.d = i14 + 1;
                i5 = i12;
                i4 = 0;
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

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onCharacteristicReadRequest(@NotNull BluetoothDevice bluetoothDevice, int i2, int i3, @NotNull BluetoothGattCharacteristic bluetoothGattCharacteristic) throws Throwable {
        g = (j + 111) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothGattCharacteristic, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.d;
        Object[] objArr = new Object[1];
        p(null, 126 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), null, "\u008e\u008d\u008c\u009d\u008c\u0085\u0087\u0086\u008f\u0087\u0093\u0084\u0086\u0085\u0089\u0093\u0089\u008a\u0085\u008c\u009e\u008e\u008d\u008c\u009d\u008c\u0086\u0084\u008f  \u0081\u008c\u009e\u008e\u008d\u008c\u009d\u008c\u0096\u009f\u0086\u008f\u0084\u0091\u0097\u0084\u0093\u008c\u009e\u008e\u008d\u008c\u009d\u008c\u0084\u0085\u0087\u009c\u0084\u0096\u008c\u0090\u008a\u0086\u0087\u009b\u008c\u0096\u0084\u009a\u009a\u0089\u0085\u008c\u0099\u0098\u0086\u008f\u0084\u0091\u0097\u0084\u0095\u0096\u0089\u0084\u0095\u0085\u0087\u0086\u008f\u0087\u0093\u0084\u0086\u0085\u0089\u0093\u0089\u008a\u0083\u0082\u0081", objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothDevice, Integer.valueOf(i2), Integer.valueOf(i3), bluetoothGattCharacteristic);
        int i4 = g + 27;
        j = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onCharacteristicWriteRequest(@NotNull BluetoothDevice bluetoothDevice, int i2, @NotNull BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z, boolean z2, int i3, @NotNull byte[] bArr) throws Throwable {
        g = (j + 57) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothGattCharacteristic, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.d;
        Object[] objArr = new Object[1];
        r(View.resolveSizeAndState(0, 0, 0), "孳疷疍\ue7d7", "ⴈ谮흽왾弾싵❘Ⲙ틏ꊻ瓸시⾉┝鮥呏놁⸛鴈\uda22㠘玥骣悘\u31ed柙훧漷胵Ṁ屚鞘\ue66b쩲촓뭮鱻z먾\ue07aᒖ趷꤇횋耷ᙣꛉ䄄鞲Ŕ䊊뙴쉦붦ᔤ뙖胎瑎䚩欂讀瘦钔\ue7c0\u001fῃ亣Ღ呧뒜懼䄽诊𢡄ڸᲢ鵭队⼻讱Ꚉ㞩倜瓁㺦ߩⅴ薘얆팝싳퉁佔剌氨랻娛萦敺㲇譊둊㇎踴〟\ue0b6\ue681墇쓝埄\ufb3d墒䧫踘࢟\ue93fᢣ蔻Ɒ캰㯳兝ꛝꞙ阠䉱\uf45d讲쾊娟濍呹ﰎ䛦\udf18钿鍼旐㎪媁龂籈௭\uef31ꨂᆆ椯ퟰꮶ\uecb6⢉啥飊䗇䣉ǖ䚂䀤", (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 17729), "⧙\ue50e䅾䍅", objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothDevice, Integer.valueOf(i2), bluetoothGattCharacteristic, Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i3), HexUtils.toHex(bArr));
        j = (g + 109) % 128;
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onConnectionStateChange(@NotNull BluetoothDevice bluetoothDevice, int i2, int i3) throws Throwable {
        j = (g + 47) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.d;
        Object[] objArr = new Object[1];
        p(null, 127 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), null, "\u008e\u008d\u008c\u0090\u008f\u0091\u0086\u0089\u0086\u008f\u008c\u008e\u008d\u008c\u0090\u0084\u0086\u0089\u0086\u008f\u008c\u008e\u008d\u008c\u0084\u008b\u0082\u0089\u008a\u0083\u0084\u0086\u0089\u0086\u0088\u0082\u0081\u0087\u0086\u0085\u0084\u0082\u0082\u0081\u0083\u0082\u0081", objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothDevice.getAddress(), GattErrors.connectionStateToString(i3), GattErrors.gattConnectionStatusToMessage(i2));
        j = (g + 53) % 128;
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onDescriptorReadRequest(@NotNull BluetoothDevice bluetoothDevice, int i2, int i3, @NotNull BluetoothGattDescriptor bluetoothGattDescriptor) throws Throwable {
        g = (j + 81) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothGattDescriptor, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.d;
        Object[] objArr = new Object[1];
        p(null, AndroidCharacter.getMirror('0') + 'O', null, "\u008e\u008d\u008c\u009d\u008c\u0093\u0081\u0086\u0094\u0087\u0093\u0085\u008f\u0084\u0096\u008c\u009e\u008e\u008d\u008c\u009d\u008c\u0086\u0084\u008f  \u0081\u008c\u009e\u008e\u008d\u008c\u009d\u008c\u0096\u009f\u0086\u008f\u0084\u0091\u0097\u0084\u0093\u008c\u009e\u008e\u008d\u008c\u009d\u008c\u0084\u0085\u0087\u009c\u0084\u0096\u008c\u0090\u008a\u0086\u0087\u009b\u008c\u0096\u0084\u009a\u009a\u0089\u0085\u008c\u0099\u0098\u0086\u008f\u0084\u0091\u0097\u0084\u0095\u0096\u0089\u0084\u0095\u0093\u0081\u0086\u0094\u0087\u0093\u0085\u008f\u0084\u0092\u0082\u0081", objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothDevice, Integer.valueOf(i2), Integer.valueOf(i3), bluetoothGattDescriptor);
        int i4 = j + 59;
        g = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onDescriptorWriteRequest(@NotNull BluetoothDevice bluetoothDevice, int i2, @NotNull BluetoothGattDescriptor bluetoothGattDescriptor, boolean z, boolean z2, int i3, @NotNull byte[] bArr) throws Throwable {
        g = (j + 123) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothGattDescriptor, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.d;
        Object[] objArr = new Object[1];
        r((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "孳疷疍\ue7d7", "눴⁔ꕰ䎊鐶鉫\u205f㛃췚\ud7aaﰗ즅\ud86c▏ꪂꯘ讁텖烷\uf840椢㜏\ue8be㣯뇍ೲ뿔ꚝ旆鿉\uffd1\u171b㐙ᨺ皷菦嬙멐炍䩐ܿ튶ﵤἑャ\ud936쟔꠰ꏽ⪣烥挏ꖺ┯หႬ\ued19\ud8f1쟋⡫羾튚ꬲ旴箒䱃碦淋䔟灀체洕㓊\ue62e箓\uf1f5嵂㙏ᓀʶ\ueaf6䰓ླ醔\uf6a3ⷓ薯\udef0⁘፬迧챿驌쬑舊屄⥇㫿㬘鐈䥔ﴃ쎠\uf4e7斲\udf3c鑖懲杂\udcec哂鮩\udcbb垳寗ሿ㕜䶓㯂\uf618銨⚰俦勞ꊾ뢍㽮馁ᢸ쇜଼윜꠪알穷笠懁ퟕƞ槾쿇䯤ꋋ㊩誡ꃆ䉃㓽呋䮥", (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), "嵗尮䯷鲼", objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothDevice, Integer.valueOf(i2), bluetoothGattDescriptor, Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i3), bArr);
        int i4 = g + 69;
        j = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onExecuteWrite(@NotNull BluetoothDevice bluetoothDevice, int i2, boolean z) throws Throwable {
        j = (g + 17) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.d;
        Object[] objArr = new Object[1];
        p(null, TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + SignalFilter.MAX_RSSI, null, "\u008e\u008d\u008c\u009d\u008c\u0084\u0086\u0091\u0085\u0084£\u0084\u008c\u009e\u008e\u008d\u008c\u009d\u008c\u0096\u009f\u0086\u008f\u0084\u0091\u0097\u0084\u0093\u008c\u009e\u008e\u008d\u008c\u009d\u008c\u0084\u0085\u0087\u009c\u0084\u0096\u008c\u0090\u008a\u0086\u0087\u009b\u008c\u0096\u0084\u009a\u009a\u0089\u0085\u008c\u0099\u0098\u0084\u0086\u0087\u0093¤\u0084\u0086\u0091\u0085\u0084£¢\u0082\u0081", objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothDevice, Integer.valueOf(i2), Boolean.valueOf(z));
        g = (j + 93) % 128;
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onNotificationSent(@NotNull BluetoothDevice bluetoothDevice, int i2) throws Throwable {
        g = (j + 57) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.d;
        Object[] objArr = new Object[1];
        r(Color.alpha(0), "孳疷疍\ue7d7", "㷥쒊쯏붼姝瞛\uec9a\ue02f̹堰㡔钿饾Ȿ 쁫諳鍾\uf18b캚兇㩥㑋㥸ꦏꘪ\uf2be\u0bc3拑燑놂ﻢ㪦ᢩ⚀幚盽㌃䂭 㫨抬쮦\uf315Ꝅ\uf211䁺ⓞ찿\ue693쀇講䁀লﮖ匮멜ꢹ", (char) ((Process.myTid() >> 22) + 29117), "ڃ鿳붠ᩱ", objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothDevice, GattErrors.gattStatusToMessage(i2));
        g = (j + 61) % 128;
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onServiceAdded(int i2, @NotNull BluetoothGattService bluetoothGattService) throws Throwable {
        g = (j + 75) % 128;
        Intrinsics.checkNotNullParameter(bluetoothGattService, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.d;
        Object[] objArr = new Object[1];
        p(null, 128 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), null, "\u008e\u008d\u008c\u008f\u0091\u0086\u0089\u0086\u008f\u008c\u009e\u008e\u008d\u008c\u0096\u0084\u0096\u0096¡\u0084\u0085\u0087\u009c\u0093\u0084\u0088\u0082\u0081", objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), GattErrors.gattStatusToMessage(i2), bluetoothGattService);
        int i3 = j + 123;
        g = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 16 / 0;
        }
    }
}
