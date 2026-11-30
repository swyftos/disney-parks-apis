package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.RssiSensitivity;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public class ThunderhoofStatistics {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static short[] a;
    private static int b;
    private static byte[] c;
    private static int d;
    private static int e;
    private static int f;
    private static int g;
    private final Map<String, String> performance;
    private final String rssiCompensation;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.statistics.ThunderhoofStatistics$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] e;

        static {
            int[] iArr = new int[OpeningType.values().length];
            e = iArr;
            try {
                iArr[OpeningType.PROXIMITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                e[OpeningType.MOTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                e[OpeningType.SEAMLESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                e[OpeningType.APPLICATION_SPECIFIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                e[OpeningType.PROXIMITY_ENHANCED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private static String $$c(byte b2, int i, int i2) {
        int i3 = i2 * 3;
        int i4 = 4 - (i * 4);
        byte[] bArr = $$a;
        int i5 = 101 - b2;
        byte[] bArr2 = new byte[1 - i3];
        int i10 = 0 - i3;
        int i11 = -1;
        if (bArr == null) {
            i4++;
            i5 = i10 + i5;
        }
        while (true) {
            i11++;
            bArr2[i11] = (byte) i5;
            if (i11 == i10) {
                return new String(bArr2, 0);
            }
            byte b3 = bArr[i4];
            i4++;
            i5 += b3;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        g = 1;
        b = -1200030737;
        e = 1280141314;
        d = 905908829;
        c = new byte[]{-7, -76, -79, -15, -34, -48, 32, 43, -36, 32, 41, 35, -44, 43, -11, 61, -33, -57, 40, SeosApduFactory.INS_GET_DATA, 56, -12, -27, -29, 12, -17, 28, -14, 78, 64, -73, -79, 66, -78, -68, -70, 84, -73, 68, -11, -115, -126, 111, -105, 116, SeosApduFactory.INS_AUTHENTICATE, -50, 31, -30, SeosApduFactory.INS_CORE_ADMINISTRATION, SeosApduFactory.INS_REMOVE, 25, 26, -23, 6, -17, -17, 13, SeosApduFactory.INS_CORE_ADMINISTRATION, -6, 25, -22, -60, 127, 76, 108, 110, -100, -51, 32, 96, -100, 98, -112, 108, -104, -42, 43, 110, -111, -104, -102, 100, -128};
    }

    public ThunderhoofStatistics(Map<String, String> map, String str) {
        this.performance = map;
        this.rssiCompensation = str;
    }

    public static ThunderhoofStatistics fromJson(String str) {
        ThunderhoofStatistics thunderhoofStatistics = (ThunderhoofStatistics) GsonInstrumentation.fromJson(new Gson(), str, ThunderhoofStatistics.class);
        int i = g + 19;
        f = i % 128;
        if (i % 2 != 0) {
            int i2 = 85 / 0;
        }
        return thunderhoofStatistics;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0249 A[PHI: r6
  0x0249: PHI (r6v6 int) = (r6v5 int), (r6v16 int) binds: [B:51:0x0247, B:48:0x0237] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x0251 A[PHI: r6
  0x0251: PHI (r6v13 int) = (r6v5 int), (r6v16 int) binds: [B:51:0x0247, B:48:0x0237] A[DONT_GENERATE, DONT_INLINE]] */
    private static void h(byte b2, int i, int i2, short s, int i3, Object[] objArr) throws Throwable {
        boolean z;
        int i4;
        long j;
        int i5;
        int i10;
        int i11;
        com.e.b.l lVar = new com.e.b.l();
        StringBuilder sb = new StringBuilder();
        int i12 = 2;
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(e)};
            int i14 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            float f2 = 0.0f;
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 1;
                byte b4 = (byte) (b3 - 1);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(1142 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 19 - (ViewConfiguration.getEdgeSlop() >> 16), (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), -1683136635, false, $$c(b3, b4, b4), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + 9) % 128;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                $10 = ($11 + 99) % 128;
                byte[] bArr = c;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i15 = 0;
                    while (i15 < length) {
                        float f3 = f2;
                        Object[] objArr3 = {Integer.valueOf(bArr[i15])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            byte b5 = (byte) i14;
                            byte b10 = b5;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1349 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 20 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (40574 - (ViewConfiguration.getTapTimeout() >> 16)), 174696306, false, $$c(b5, b10, b10), new Class[]{cls});
                        }
                        bArr2[i15] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i15++;
                        f2 = f3;
                        i13 = i13;
                        i14 = i14;
                        i12 = i12;
                    }
                    bArr = bArr2;
                }
                int i16 = i12;
                int i17 = i13;
                i4 = i14;
                float f4 = f2;
                j = -4629929882874451924L;
                if (bArr != null) {
                    int i18 = $10 + 57;
                    $11 = i18 % 128;
                    if (i18 % 2 == 0) {
                        byte[] bArr3 = c;
                        Object[] objArr4 = new Object[i16];
                        objArr4[i17] = Integer.valueOf(b);
                        objArr4[i4] = Integer.valueOf(i2);
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                        if (objE3 == null) {
                            byte b11 = (byte) i17;
                            byte b12 = (byte) (b11 - 1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - Color.green(i4), 18 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), -1683136635, false, $$c(b11, b12, b12), new Class[]{cls, cls});
                        }
                        i11 = ((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) % (-4629929882874451924L))) >>> ((int) (((long) e) | (-4629929882874451924L)));
                    } else {
                        byte[] bArr4 = c;
                        Object[] objArr5 = new Object[2];
                        objArr5[1] = Integer.valueOf(b);
                        objArr5[i4] = Integer.valueOf(i2);
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(r3);
                        if (objE4 == null) {
                            byte b13 = (byte) 1;
                            byte b14 = (byte) (b13 - 1);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 19 - (AudioTrack.getMinVolume() > f4 ? 1 : (AudioTrack.getMinVolume() == f4 ? 0 : -1)), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), -1683136635, false, $$c(b13, b14, b14), new Class[]{cls, cls});
                        }
                        i11 = ((byte) (((long) bArr4[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L)));
                    }
                    iIntValue = (byte) i11;
                } else {
                    iIntValue = (short) (((short) (((long) a[i2 + ((int) (((long) b) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                }
            } else {
                i4 = 0;
                j = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i19 = $11;
                int i20 = i19 + 35;
                $10 = i20 % 128;
                if (i20 % 2 != 0) {
                    i5 = ((i2 - iIntValue) + 4) >> ((int) (((long) b) & j));
                    if (z) {
                        $10 = (i19 + 115) % 128;
                        i10 = 1;
                    } else {
                        i10 = i4;
                    }
                } else {
                    i5 = ((i2 + iIntValue) - 2) + ((int) (((long) b) ^ j));
                    if (z) {
                        $10 = (i19 + 115) % 128;
                        i10 = 1;
                    } else {
                        i10 = i4;
                    }
                }
                lVar.c = i5 + i10;
                int i21 = d;
                Object[] objArr6 = new Object[4];
                objArr6[3] = sb;
                objArr6[2] = Integer.valueOf(i21);
                objArr6[1] = Integer.valueOf(i);
                objArr6[i4] = lVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE5 == null) {
                    byte b15 = (byte) 3;
                    byte b16 = (byte) (b15 - 3);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(Color.green(i4) + 2158, View.MeasureSpec.getSize(i4) + 20, (char) (9700 - (ViewConfiguration.getScrollBarSize() >> 8)), 936435359, false, $$c(b15, b16, b16), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr5 = c;
                if (bArr5 != null) {
                    $11 = ($10 + 39) % 128;
                    int length2 = bArr5.length;
                    byte[] bArr6 = new byte[length2];
                    for (int i22 = i4; i22 < length2; i22++) {
                        bArr6[i22] = (byte) (((long) bArr5[i22]) ^ j);
                    }
                    bArr5 = bArr6;
                }
                int i23 = bArr5 != null ? 1 : i4;
                int i24 = 1;
                while (true) {
                    lVar.e = i24;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    if (i23 != 0) {
                        byte[] bArr7 = c;
                        int i25 = lVar.c;
                        lVar.c = i25 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i25]) ^ j)) + s)) ^ b2));
                    } else {
                        short[] sArr = a;
                        int i26 = lVar.c;
                        lVar.c = i26 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i26]) ^ j)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i24 = lVar.e + 1;
                }
            }
            objArr[i4] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void init$0() {
        $$a = new byte[]{123, 37, 23, 109};
        $$b = 234;
    }

    private boolean isSupportedValue(String str) throws Throwable {
        int i = f + 121;
        g = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        if (str != null) {
            Object[] objArr = new Object[1];
            h((byte) (13 - (Process.myTid() >> 22)), (-2041739824) - ImageFormat.getBitsPerPixel(0), Color.green(0) + 197815360, (short) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 48, objArr);
            if (str.equals(((String) objArr[0]).intern())) {
                return false;
            }
        }
        int i2 = g + 29;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            return true;
        }
        throw null;
    }

    private String openingTypeToServerType(OpeningType openingType) throws Throwable {
        g = (f + 57) % 128;
        int i = AnonymousClass5.e[openingType.ordinal()];
        if (i == 1) {
            Object[] objArr = new Object[1];
            h((byte) (30 - (Process.myTid() >> 22)), (-2041739823) - View.MeasureSpec.getMode(0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 197815371, (short) View.resolveSizeAndState(0, 0, 0), (-47) - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr);
            return ((String) objArr[0]).intern();
        }
        if (i == 2) {
            Object[] objArr2 = new Object[1];
            h((byte) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 58), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 2041739823, 197815377 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (short) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (-47) - Color.red(0), objArr2);
            return ((String) objArr2[0]).intern();
        }
        if (i == 3) {
            Object[] objArr3 = new Object[1];
            h((byte) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 98), (-2041739823) - (ViewConfiguration.getJumpTapTimeout() >> 16), 197815384 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (short) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), (-47) - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr3);
            return ((String) objArr3[0]).intern();
        }
        if (i == 4) {
            Object[] objArr4 = new Object[1];
            h((byte) ((-95) - (ViewConfiguration.getScrollDefaultDelay() >> 16)), (-2041739823) - (ViewConfiguration.getLongPressTimeout() >> 16), (ViewConfiguration.getEdgeSlop() >> 16) + 197815396, (short) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (-47) - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr4);
            return ((String) objArr4[0]).intern();
        }
        if (i == 5) {
            Object[] objArr5 = new Object[1];
            h((byte) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) - 52), 34305 - AndroidCharacter.getMirror('0'), 197815403 - (Process.myPid() >> 22), (short) (ViewConfiguration.getTouchSlop() >> 8), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 47, objArr5);
            String strIntern = ((String) objArr5[0]).intern();
            g = (f + 83) % 128;
            return strIntern;
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr6 = new Object[1];
        h((byte) ((-76) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) - 2041739803, (ViewConfiguration.getEdgeSlop() >> 16) + 197815419, (short) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getDoubleTapTimeout() >> 16) - 47, objArr6);
        sb.append(((String) objArr6[0]).intern());
        sb.append(openingType);
        throw new IllegalArgumentException(sb.toString());
    }

    public RssiSensitivity rssiCompensation() {
        int i = g + 75;
        f = i % 128;
        try {
            if (i % 2 == 0) {
                return RssiSensitivity.valueOf(this.rssiCompensation);
            }
            RssiSensitivity.valueOf(this.rssiCompensation);
            throw null;
        } catch (Exception unused) {
            return RssiSensitivity.NORMAL;
        }
    }

    public boolean supportsNfc() throws Throwable {
        f = (g + 17) % 128;
        Map<String, String> map = this.performance;
        Object[] objArr = new Object[1];
        h((byte) (101 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), (-2041739810) - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 197815356 + (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (short) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), (-47) - Color.red(0), objArr);
        boolean zIsSupportedValue = isSupportedValue(map.get(((String) objArr[0]).intern()));
        int i = g + 77;
        f = i % 128;
        if (i % 2 == 0) {
            return zIsSupportedValue;
        }
        throw null;
    }

    public boolean supportsOpeningType(OpeningType openingType) throws Throwable {
        int i = g + 3;
        f = i % 128;
        if (i % 2 == 0) {
            return isSupportedValue(this.performance.get(openingTypeToServerType(openingType)));
        }
        isSupportedValue(this.performance.get(openingTypeToServerType(openingType)));
        throw null;
    }
}
