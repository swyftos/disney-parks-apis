package com.assaabloy.mobilekeys.api.ble.b;

import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.ble.AttemptBlePredicate;
import com.assaabloy.mobilekeys.api.ble.BleHandover;
import com.assaabloy.mobilekeys.api.ble.BluetoothMode;
import com.assaabloy.mobilekeys.api.ble.OpeningTrigger;
import com.assaabloy.mobilekeys.api.ble.OpeningTriggerMediator;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.assaabloy.mobilekeys.api.ble.ReaderScanningParams;
import com.assaabloy.mobilekeys.api.ble.RssiSensitivity;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.ble.ScanMode;
import com.assaabloy.mobilekeys.api.ble.util.UuidPair;
import com.assaabloy.mobilekeys.api.util.InputValidator;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: loaded from: classes13.dex */
public final class w extends s implements ScanConfiguration {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final UUID a;
    private static final UUID b;
    private static char[] p;
    private static char q;
    private static int r;
    private static int s;
    private static int t;
    private static int v;
    private final boolean c;
    private final OpeningTriggerMediator d;
    private ReaderConnectionParams f;
    private Map<Integer, UuidPair> g;
    private final AttemptBlePredicate h;
    private ScanMode i;
    private RssiSensitivity j;
    private ReaderScanningParams k;
    private BluetoothMode l;
    private boolean m;
    private SparseArray<byte[]> n;
    private BleHandover o;

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, int r7, byte r8) {
        /*
            int r7 = r7 * 2
            int r0 = r7 + 1
            int r6 = 70 - r6
            int r8 = r8 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.w.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L13
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2a
        L13:
            r3 = r2
        L14:
            int r8 = r8 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L21:
            r4 = r1[r8]
            int r3 = r3 + 1
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r8 = -r8
            int r6 = r6 + r8
            r8 = r1
            r1 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.w.$$c(short, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        t = 0;
        v = 1;
        s = 0;
        r = 1;
        b();
        Object[] objArr = new Object[1];
        u((byte) (KeyEvent.getDeadChar(0, 0) + 7), Color.red(0) + 36, "㖱㖱㖱㖱#\u0018㖱㖱\u0007\u0010㖱㖱\u0010\u0007\u0001\u000f㖱㖱\u000b\u001c㖱㖱\u0010\u0007㖱㖱\u0000\u0015\u0013\u0018㖱㖱㖱㖱㖱㖱", objArr);
        b = UUID.fromString(((String) objArr[0]).intern());
        Object[] objArr2 = new Object[1];
        u((byte) (((byte) KeyEvent.getModifierMetaStateMask()) + 9), 36 - View.resolveSize(0, 0), "㖲㖲㖲㖲㗣㗣㖲㖲\u0007\u0010㖲㖲\u0010\u0007\u0001\u000f㖲㖲\u000b\u001c㖲㖲\u0010\u0007㖲㖲\u0000\u0015\u0013\u0018㖲㖲㖲㖲㖲㖲", objArr2);
        a = UUID.fromString(((String) objArr2[0]).intern());
        int i = t + 71;
        v = i % 128;
        if (i % 2 == 0) {
            int i2 = 3 / 0;
        }
    }

    public w(List<Integer> list, RssiSensitivity rssiSensitivity, ScanMode scanMode, List<OpeningTrigger> list2, ReaderConnectionParams readerConnectionParams, ReaderScanningParams readerScanningParams, BluetoothMode bluetoothMode, boolean z, boolean z2, AttemptBlePredicate attemptBlePredicate, SparseArray<byte[]> sparseArray, BleHandover bleHandover) throws Throwable {
        Object[] objArr = new Object[1];
        u((byte) (10 - View.MeasureSpec.getSize(0)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 24, "\u001a 㗴㗴\u001d\u0011\u000e\"\u0006\u0002\u0002#\u0010\u0018\u000f\u0006\u0005\u0011\u001b\n\b!\b\u0017", objArr);
        InputValidator.validateNotNull(list2, ((String) objArr[0]).intern());
        Object[] objArr2 = new Object[1];
        u((byte) (16 - (ViewConfiguration.getJumpTapTimeout() >> 16)), 15 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), "\b\u0017\u0016\u001a\"!\u000e\u0012\"\u0016\u0019\n\"\u0016㗳", objArr2);
        InputValidator.validateNotNull(rssiSensitivity, ((String) objArr2[0]).intern());
        Object[] objArr3 = new Object[1];
        u((byte) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 64), Color.alpha(0) + 8, "\u0015\u0016\f\r\u0011\u0014\u000e\u0002", objArr3);
        InputValidator.validateNotNull(scanMode, ((String) objArr3[0]).intern());
        d(list);
        this.j = rssiSensitivity;
        this.i = scanMode;
        OpeningTriggerMediator openingTriggerMediator = new OpeningTriggerMediator();
        this.d = openingTriggerMediator;
        openingTriggerMediator.addAll(list2);
        this.f = readerConnectionParams;
        this.k = readerScanningParams;
        this.l = bluetoothMode;
        this.c = z;
        this.m = z2;
        this.h = attemptBlePredicate;
        this.n = sparseArray;
        this.o = bleHandover;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        w wVar = (w) objArr[0];
        int i = r + 29;
        int i2 = i % 128;
        s = i2;
        int i3 = i % 2;
        RssiSensitivity rssiSensitivity = wVar.j;
        if (i3 != 0) {
            throw null;
        }
        int i4 = i2 + 107;
        r = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
        return rssiSensitivity;
    }

    public static /* synthetic */ Object b(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) throws Throwable {
        int i11 = ~(i5 | i2);
        int i12 = (~i4) | (~i2);
        int i13 = (~i12) | i5;
        int i14 = (~(i2 | i4)) | (~((~i5) | i4)) | (~(i12 | i5));
        int i15 = i4 + i5 + i3 + ((-101282902) * i) + ((-829309908) * i10);
        int i16 = i15 * i15;
        int i17 = ((i4 * 42798203) - 224002048) + (42798203 * i5) + ((-1233194106) * i11) + (1828579084 * i13) + (1233194106 * i14) + ((-1190395904) * i3) + (1710751744 * i) + ((-1643118592) * i10) + ((-1134166016) * i16);
        int i18 = (i4 * 1745018779) + 1790267665 + (i5 * 1745018779) + (i11 * (-58)) + (i13 * (-116)) + (i14 * 58) + (i3 * 1745018721) + (i * (-1587019414)) + (i10 * (-1871011668)) + (i16 * 1017511936);
        int i19 = i17 + (i18 * i18 * (-1139146752));
        if (i19 == 1) {
            return e(objArr);
        }
        if (i19 != 2) {
            if (i19 == 3) {
                return a(objArr);
            }
            w wVar = (w) objArr[0];
            int i20 = r;
            s = (i20 + 63) % 128;
            BluetoothMode bluetoothMode = wVar.l;
            s = (i20 + 101) % 128;
            return bluetoothMode;
        }
        w wVar2 = (w) objArr[0];
        int[] iArr = (int[]) objArr[1];
        ArrayList arrayList = new ArrayList();
        r = (s + 55) % 128;
        for (int i21 : iArr) {
            s = (r + 3) % 128;
            arrayList.add(Integer.valueOf(i21));
        }
        wVar2.d(arrayList);
        s.d dVar = wVar2.e;
        if (dVar != null) {
            dVar.e();
        }
        return null;
    }

    private void d(List<Integer> list) throws Throwable {
        r = (s + 109) % 128;
        Object[] objArr = new Object[1];
        u((byte) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 5), 16 - (KeyEvent.getMaxKeyCode() >> 16), "#\u0013\u0016\u0014\"!\u0006\b\u001b\u0016\"\u0014\u0014\u000b\u0002\u001a", objArr);
        InputValidator.validateNotNull(list, ((String) objArr[0]).intern());
        Object[] objArr2 = new Object[1];
        u((byte) (ImageFormat.getBitsPerPixel(0) + 6), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 16, "#\u0013\u0016\u0014\"!\u0006\b\u001b\u0016\"\u0014\u0014\u000b\u0002\u001a", objArr2);
        InputValidator.validateNotEmpty(list, ((String) objArr2[0]).intern());
        for (Integer num : list) {
            if (num.intValue() <= 0 || num.intValue() > 16777215) {
                StringBuilder sb = new StringBuilder();
                Object[] objArr3 = new Object[1];
                u((byte) (-((byte) KeyEvent.getModifierMetaStateMask())), 27 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), "\u0018\u000f\u000b\r\"\u0019\t\u000e#\u0013\u0016\u0014\u000e\u0015#\b\n\u0019\u0014!\u0015\u001b\u0014\u000b\u001e\u001a㖻", objArr3);
                sb.append(((String) objArr3[0]).intern());
                sb.append(num);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        this.g = new HashMap();
        for (Integer num2 : list) {
            this.g.put(num2, e(b, a, num2.intValue()));
        }
        int i = r + 23;
        s = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        w wVar = (w) objArr[0];
        int i = r;
        s = (i + 89) % 128;
        ReaderScanningParams readerScanningParams = wVar.k;
        int i2 = i + 105;
        s = i2 % 128;
        if (i2 % 2 == 0) {
            return readerScanningParams;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{24, -42, 58, -116};
        $$b = 6;
    }

    private static void u(byte b2, int i, String str, Object[] objArr) throws Throwable {
        int i2;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr = p;
        Class cls = Integer.TYPE;
        int i3 = -725354824;
        int i4 = 0;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            $10 = ($11 + 21) % 128;
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE == null) {
                        byte b3 = (byte) i4;
                        byte b4 = b3;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2118 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 21 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (15338 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), 1923600289, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{cls});
                    }
                    cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i5++;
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
            cArr = cArr2;
        }
        int i10 = i3;
        Object[] objArr3 = {Integer.valueOf(q)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
        if (objE2 == null) {
            byte b5 = (byte) 0;
            byte b10 = b5;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - Drawable.resolveOpacity(0, 0), 20 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (15338 - (ViewConfiguration.getFadingEdgeLength() >> 16)), 1923600289, false, $$c(b5, b10, (byte) (b10 - 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr3[i2] = (char) (charArray[i2] - b2);
        } else {
            i2 = i;
        }
        char c = 2;
        char c2 = 1;
        if (i2 > 1) {
            fVar.a = 0;
            while (true) {
                int i11 = fVar.a;
                if (i11 >= i2) {
                    break;
                }
                char c3 = charArray[i11];
                fVar.c = c3;
                char c4 = charArray[i11 + 1];
                fVar.d = c4;
                if (c3 == c4) {
                    cArr3[i11] = (char) (c3 - b2);
                    cArr3[i11 + 1] = (char) (c4 - b2);
                    c = c;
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
                    objArr4[c] = Integer.valueOf(cCharValue);
                    objArr4[c2] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int iMyTid = 2386 - (Process.myTid() >> 22);
                        int mirror = 'A' - AndroidCharacter.getMirror('0');
                        char cIndexOf = (char) (4679 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0));
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid, mirror, cIndexOf, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i12 = fVar.j;
                    if (iIntValue == i12) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[8] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c] = Integer.valueOf(cCharValue);
                        objArr5[c2] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1199;
                            int iMyPid = 18 - (Process.myPid() >> 22);
                            char mirror2 = (char) (AndroidCharacter.getMirror('0') - '0');
                            byte b11 = (byte) ($$b - 5);
                            byte b12 = (byte) (b11 - 1);
                            String str$$c = $$c(b11, b12, (byte) (b12 - 1));
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, iMyPid, mirror2, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i13 = (fVar.e * cCharValue) + fVar.j;
                        int i14 = fVar.a;
                        cArr3[i14] = cArr[iIntValue2];
                        cArr3[i14 + 1] = cArr[i13];
                        $10 = ($11 + 45) % 128;
                    } else {
                        int i15 = fVar.b;
                        int i16 = fVar.e;
                        if (i15 == i16) {
                            int i17 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i17;
                            int i18 = ((i12 + cCharValue) - 1) % cCharValue;
                            fVar.j = i18;
                            int i19 = (i16 * cCharValue) + i18;
                            int i20 = fVar.a;
                            cArr3[i20] = cArr[(i15 * cCharValue) + i17];
                            cArr3[i20 + 1] = cArr[i19];
                        } else {
                            int i21 = (i15 * cCharValue) + i12;
                            int i22 = (i16 * cCharValue) + fVar.h;
                            int i23 = fVar.a;
                            cArr3[i23] = cArr[i21];
                            cArr3[i23 + 1] = cArr[i22];
                        }
                    }
                }
                fVar.a += 2;
                c = c;
                c2 = c2;
            }
        }
        int i24 = 0;
        while (i24 < i) {
            int i25 = $10 + 33;
            $11 = i25 % 128;
            if (i25 % 2 == 0) {
                cArr3[i24] = (char) (cArr3[i24] ^ 30427);
                i24 += 32;
            } else {
                cArr3[i24] = (char) (cArr3[i24] ^ 13722);
                i24++;
            }
        }
        objArr[0] = new String(cArr3);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration
    public final boolean allowBackgroundScanning() {
        int i = r;
        int i2 = i + 39;
        s = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.c;
        int i3 = i + 121;
        s = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 21 / 0;
        }
        return z;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration
    public final AttemptBlePredicate attemptBlePredicate() {
        int i = r;
        int i2 = i + 69;
        s = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        AttemptBlePredicate attemptBlePredicate = this.h;
        s = (i + 97) % 128;
        return attemptBlePredicate;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration, com.assaabloy.mobilekeys.api.ble.b.c.d.d
    public final BluetoothMode bluetoothMode() {
        int iActiveCount = Thread.activeCount();
        int iMyTid = Process.myTid();
        return (BluetoothMode) b((int) Process.getStartUptimeMillis(), new Object[]{this}, iActiveCount, iMyTid, -365724817, 365724817, new Random().nextInt(820610138));
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration
    public final boolean connectingToReaderStopsScanning() {
        int i = r;
        int i2 = i + 13;
        s = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.m;
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        s = (i + 19) % 128;
        return z;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration, com.assaabloy.mobilekeys.api.ble.b.c.d.d
    public final SparseArray<byte[]> defaultAdvertisementVendorData() {
        int i = (r + 93) % 128;
        s = i;
        SparseArray<byte[]> sparseArray = this.n;
        int i2 = i + 61;
        r = i2 % 128;
        if (i2 % 2 != 0) {
            return sparseArray;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration
    public final BleHandover getBleHandover() {
        int i = r + 55;
        int i2 = i % 128;
        s = i2;
        int i3 = i % 2;
        BleHandover bleHandover = this.o;
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
        int i5 = i2 + 39;
        r = i5 % 128;
        if (i5 % 2 == 0) {
            int i10 = 24 / 0;
        }
        return bleHandover;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration
    public final ReaderConnectionParams getReaderConnectionParams() {
        int i = s;
        int i2 = i + 47;
        r = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        ReaderConnectionParams readerConnectionParams = this.f;
        int i3 = i + 67;
        r = i3 % 128;
        if (i3 % 2 != 0) {
            return readerConnectionParams;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration
    public final ReaderScanningParams getReaderScanningParams() {
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
        return (ReaderScanningParams) b((int) SystemClock.elapsedRealtime(), new Object[]{this}, elapsedCpuTime, elapsedCpuTime2, 2028183834, -2028183833, (int) Process.getStartElapsedRealtime());
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration
    public final OpeningTriggerMediator getRootOpeningTrigger() {
        int i = s + 97;
        r = i % 128;
        if (i % 2 != 0) {
            return this.d;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration, com.assaabloy.mobilekeys.api.ble.b.c.d.d
    public final Map<Integer, UuidPair> lockServiceCodeUuids() {
        HashMap map = new HashMap(this.g);
        r = (s + 3) % 128;
        return map;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration, com.assaabloy.mobilekeys.api.ble.b.c.d.d
    public final RssiSensitivity rssiSensitivity() {
        return (RssiSensitivity) b((int) Runtime.getRuntime().maxMemory(), new Object[]{this}, (int) Runtime.getRuntime().maxMemory(), new Random().nextInt(), 1571615535, -1571615532, (int) Runtime.getRuntime().maxMemory());
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration, com.assaabloy.mobilekeys.api.ble.b.c.d.d
    public final long scanCleanupInterval() {
        int i = r + 11;
        s = i % 128;
        int i2 = i % 2;
        ReaderScanningParams readerScanningParams = this.k;
        if (i2 == 0) {
            return readerScanningParams.getScanCleanupInterval();
        }
        readerScanningParams.getScanCleanupInterval();
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration, com.assaabloy.mobilekeys.api.ble.b.c.d.d
    public final ScanFilter.Builder scanFilterBuilder() {
        s = (r + 45) % 128;
        ScanFilter.Builder scanFilterBuilder = this.k.getScanFilterBuilder();
        int i = s + 55;
        r = i % 128;
        if (i % 2 == 0) {
            int i2 = 73 / 0;
        }
        return scanFilterBuilder;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration, com.assaabloy.mobilekeys.api.ble.b.c.d.d
    public final ScanMode scanMode() {
        int i = r;
        int i2 = i + 11;
        s = i2 % 128;
        int i3 = i2 % 2;
        ScanMode scanMode = this.i;
        if (i3 != 0) {
            int i4 = 33 / 0;
        }
        int i5 = i + 77;
        s = i5 % 128;
        if (i5 % 2 == 0) {
            return scanMode;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration, com.assaabloy.mobilekeys.api.ble.b.c.d.d
    public final ScanSettings scanSettings() {
        r = (s + 93) % 128;
        ScanSettings scanSettings = this.k.getScanSettings();
        s = (r + 23) % 128;
        return scanSettings;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration, com.assaabloy.mobilekeys.api.ble.b.c.d.d
    public final long scanTimeout() {
        r = (s + 39) % 128;
        long scanTimeout = this.k.getScanTimeout();
        r = (s + 67) % 128;
        return scanTimeout;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration
    public final void setBleHandover(BleHandover bleHandover) {
        int i = r + 121;
        s = i % 128;
        if (i % 2 == 0) {
            this.o = bleHandover;
        } else {
            this.o = bleHandover;
            int i2 = 13 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0066, code lost:
    
        if ((r6 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0068, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x006a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006b, code lost:
    
        r0 = r6.l;
        r6.l = r7;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING);
        r6 = r6.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0079, code lost:
    
        if (r6 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007b, code lost:
    
        r6.a(r0, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0034, code lost:
    
        if (r6.l == r7) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x005a, code lost:
    
        if (r6.l == r7) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x005c, code lost:
    
        r6 = com.assaabloy.mobilekeys.api.ble.b.w.r + 117;
        com.assaabloy.mobilekeys.api.ble.b.w.s = r6 % 128;
     */
    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setBluetoothModeIfSupported(com.assaabloy.mobilekeys.api.ble.BluetoothMode r7) throws java.lang.Throwable {
        /*
            r6 = this;
            int r0 = com.assaabloy.mobilekeys.api.ble.b.w.s
            int r0 = r0 + 55
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.ble.b.w.r = r1
            int r0 = r0 % 2
            r1 = 0
            r2 = 1
            java.lang.String r3 = "\u0001  \u0002\u0011\u0016\u0016\u0011\u0002\u0010\u0014\u000b㘼"
            if (r0 != 0) goto L37
            int r0 = android.view.ViewConfiguration.getTouchSlop()
            int r0 = r0 / 84
            int r0 = r0 * 91
            byte r0 = (byte) r0
            int r4 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r4 = r4 >>> 39
            r5 = 48
            int r5 = r5 / r4
            java.lang.Object[] r2 = new java.lang.Object[r2]
            u(r0, r5, r3, r2)
            r0 = r2[r1]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            com.assaabloy.mobilekeys.api.util.InputValidator.validateNotNull(r7, r0)
            com.assaabloy.mobilekeys.api.ble.BluetoothMode r0 = r6.l
            if (r0 != r7) goto L6b
            goto L5c
        L37:
            int r0 = android.view.ViewConfiguration.getTouchSlop()
            int r0 = r0 >> 8
            int r0 = 61 - r0
            byte r0 = (byte) r0
            int r4 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r4 = r4 >> 24
            int r4 = r4 + 13
            java.lang.Object[] r2 = new java.lang.Object[r2]
            u(r0, r4, r3, r2)
            r0 = r2[r1]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            com.assaabloy.mobilekeys.api.util.InputValidator.validateNotNull(r7, r0)
            com.assaabloy.mobilekeys.api.ble.BluetoothMode r0 = r6.l
            if (r0 != r7) goto L6b
        L5c:
            int r6 = com.assaabloy.mobilekeys.api.ble.b.w.r
            int r6 = r6 + 117
            int r7 = r6 % 128
            com.assaabloy.mobilekeys.api.ble.b.w.s = r7
            int r6 = r6 % 2
            if (r6 != 0) goto L69
            return
        L69:
            r6 = 0
            throw r6
        L6b:
            com.assaabloy.mobilekeys.api.ble.BluetoothMode r0 = r6.l
            r6.l = r7
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            com.assaabloy.mobilekeys.api.ble.b.s$d r6 = r6.e
            if (r6 == 0) goto L7e
            r6.a(r0, r7)
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.w.setBluetoothModeIfSupported(com.assaabloy.mobilekeys.api.ble.BluetoothMode):void");
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration
    public final void setLockServiceCodes(int... iArr) throws Throwable {
        b(Process.myUid(), new Object[]{this, iArr}, Thread.activeCount(), new Random().nextInt(), 627238372, -627238370, new Random().nextInt());
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration
    public final void setRssiSensitivity(RssiSensitivity rssiSensitivity) throws Throwable {
        Object obj;
        int i = s + 17;
        r = i % 128;
        if (i % 2 == 0) {
            Object[] objArr = new Object[1];
            u((byte) (8 << View.combineMeasuredStates(0, 0)), (ViewConfiguration.getMaximumFlingVelocity() / 91) * 106, "\b\u0017\u0016\u001a\"!\u000e\u0012\"\u0016\u0019\n\"\u0016㗳", objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            u((byte) (16 - View.combineMeasuredStates(0, 0)), 15 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), "\b\u0017\u0016\u001a\"!\u000e\u0012\"\u0016\u0019\n\"\u0016㗳", objArr2);
            obj = objArr2[0];
        }
        InputValidator.validateNotNull(rssiSensitivity, ((String) obj).intern());
        this.j = rssiSensitivity;
        s = (r + 55) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ScanConfiguration
    public final void setScanMode(ScanMode scanMode) throws Throwable {
        Object[] objArr = new Object[1];
        u((byte) ((ViewConfiguration.getTouchSlop() >> 8) + 65), View.MeasureSpec.makeMeasureSpec(0, 0) + 8, "\u0015\u0016\f\r\u0011\u0014\u000e\u0002", objArr);
        InputValidator.validateNotNull(scanMode, ((String) objArr[0]).intern());
        this.i = scanMode;
        s.d dVar = this.e;
        if (dVar != null) {
            dVar.e();
            r = (s + 99) % 128;
        } else {
            int i = s + 77;
            r = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    private static UuidPair e(UUID uuid, UUID uuid2, int i) {
        UuidPair uuidPair = new UuidPair(e(uuid, i), e(uuid2, i));
        int i2 = r + 101;
        s = i2 % 128;
        if (i2 % 2 == 0) {
            return uuidPair;
        }
        throw null;
    }

    private static UUID e(UUID uuid, int i) {
        UUID uuid2 = new UUID(uuid.getMostSignificantBits(), ((long) i) | uuid.getLeastSignificantBits());
        int i2 = s + 89;
        r = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 92 / 0;
        }
        return uuid2;
    }

    static void b() {
        p = new char[]{62940, 62929, 62961, 62882, 62971, 62947, 62954, 62949, 62967, 62964, 62910, 62945, 62973, 62883, 62942, 62899, 62951, 62962, 62884, 62968, 62944, 62960, 62928, 62972, 62889, 62930, 62950, 62938, 62970, 62891, 62890, 62975, 62966, 62912, 62943, 62919};
        q = (char) 49167;
    }
}
