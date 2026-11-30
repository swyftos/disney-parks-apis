package com.assaabloy.mobilekeys.api.internal.q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.IOException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.util.encoders.Base64;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class h implements com.assaabloy.mobilekeys.api.internal.q.e.d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int d;
    private static char[] e;
    private static int f;
    private static boolean g;
    private static int h;
    private static boolean i;
    private static char[] j;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.statistics.h a;

    @NotNull
    private final Context b;

    @NotNull
    private final Log4KeysLogger c;

    private static String $$c(byte b, int i2, int i3) {
        byte[] bArr = $$a;
        int i4 = i3 + 103;
        int i5 = b * 4;
        int i10 = 4 - (i2 * 2);
        byte[] bArr2 = new byte[i5 + 1];
        int i11 = -1;
        if (bArr == null) {
            i4 = i10 + i4;
            i10++;
        }
        while (true) {
            i11++;
            bArr2[i11] = (byte) i4;
            if (i11 == i5) {
                return new String(bArr2, 0);
            }
            int i12 = i4;
            int i13 = i10 + 1;
            i4 = i12 + bArr[i10];
            i10 = i13;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        h = 1;
        e = new char[]{10270, 10362, 10356, 10337, 10354, 10343, 10365, 10291, 10357, 10364, 10366, 10264, 10358, 10346, 10336, 10262, 10352, 10339, 10359, 10240, 10363, 10243, 10261, 10367, 10266, 10341, 10256, 10344, 10350, 10360, 10342, 10340, 10269, 10258, 10302};
        d = 359803091;
        g = true;
        i = true;
        j = new char[]{31689, 31642, 31637, 31642, 31654, 31661, 31647, 31656, 31663, 31644, 31635, 31683, 31639, 31642, 31640, 31644, 31622, 31622, 31619, 31644, 31641, 31661, 31662, 31646, 31640, 31636, 31644, 31671, 31588, 31605, 31611, 31595, 31604, 31605, 31590, 31591, 31592, 31596, 31588, 31589, 31568, 31617, 31514, 31519, 31512, 31515, 31550, 31550};
    }

    public h(@NotNull Context context, @NotNull com.assaabloy.mobilekeys.api.internal.statistics.h hVar) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.b = context;
        this.a = hVar;
        try {
            Object[] objArr = {h.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.c = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(704 - (Process.myPid() >> 22), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 42, (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 4770), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    @NotNull
    private static b a(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, ResidentOffersDataFactory.EMPTY_STRING);
        l lVar = new l(sharedPreferences);
        f = (h + 47) % 128;
        return lVar;
    }

    private static SharedPreferences c(Context context) throws Throwable {
        f = (h + 79) % 128;
        Object[] objArr = new Object[1];
        l(false, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000", new int[]{41, 7, 126, 1}, objArr);
        SharedPreferences sharedPreferences = context.getSharedPreferences(((String) objArr[0]).intern(), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, ResidentOffersDataFactory.EMPTY_STRING);
        int i2 = f + 77;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 49 / 0;
        }
        return sharedPreferences;
    }

    static void init$0() {
        $$a = new byte[]{102, 79, -15, 122};
        $$b = 172;
    }

    private static void k(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3;
        String str3 = str2;
        int i4 = 2;
        Object bytes = str3;
        if (str3 != null) {
            int i5 = $10 + 13;
            $11 = i5 % 128;
            if (i5 % 2 == 0) {
                int i10 = 71 / 0;
                bytes = str3.getBytes("ISO-8859-1");
            } else {
                bytes = str3.getBytes("ISO-8859-1");
            }
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            int i11 = $11 + 111;
            $10 = i11 % 128;
            if (i11 % 2 != 0) {
                charArray = str.toCharArray();
                int i12 = 75 / 0;
            } else {
                charArray = str.toCharArray();
            }
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr2 = e;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            for (int i13 = 0; i13 < length; i13++) {
                $11 = ($10 + 11) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i13])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(282 - (KeyEvent.getMaxKeyCode() >> 16), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 46, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr3[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(d)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b = (byte) 0;
            byte b2 = b;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1678, (KeyEvent.getMaxKeyCode() >> 16) + 20, (char) (8384 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING)), 716742762, false, $$c(b, b2, b2), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (i) {
            $10 = ($11 + 117) % 128;
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr4 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i14 = iVar.a;
                int i15 = iVar.d;
                if (i14 >= i15) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                int i16 = $10 + 123;
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    cArr4[i14] = (char) (cArr2[bArr[i15 >> i14] << i2] >>> iIntValue);
                    Object[] objArr4 = new Object[i4];
                    objArr4[1] = iVar;
                    objArr4[0] = iVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(236 - ExpandableListView.getPackedPositionGroup(0L), 46 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (Color.green(0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr4[i14] = (char) (cArr2[bArr[(i15 - 1) - i14] + i2] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(Color.argb(0, 0, 0, 0) + 236, (ViewConfiguration.getPressedStateDuration() >> 16) + 46, (char) ((-16736079) - Color.rgb(0, 0, 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
                i4 = 2;
            }
        } else {
            if (g) {
                int length3 = cArr.length;
                iVar.d = length3;
                char[] cArr5 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i17 = iVar.a;
                    int i18 = iVar.d;
                    if (i17 >= i18) {
                        break;
                    }
                    cArr5[i17] = (char) (cArr2[cArr[(i18 - 1) - i17] - i2] - iIntValue);
                    Object[] objArr6 = {iVar, iVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(236 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), 47 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (ExpandableListView.getPackedPositionType(0L) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                }
                String str4 = new String(cArr5);
                int i19 = $11 + 59;
                $10 = i19 % 128;
                if (i19 % 2 != 0) {
                    throw null;
                }
                objArr[0] = str4;
                return;
            }
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr6 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i20 = iVar.a;
                int i21 = iVar.d;
                if (i20 >= i21) {
                    objArr[0] = new String(cArr6);
                    return;
                }
                int i22 = $11 + 81;
                $10 = i22 % 128;
                if (i22 % 2 != 0) {
                    cArr6[i20] = (char) (cArr2[iArr[i21 % i20] / i2] * iIntValue);
                    i3 = i20 >> 1;
                } else {
                    cArr6[i20] = (char) (cArr2[iArr[(i21 - 1) - i20] - i2] - iIntValue);
                    i3 = i20 + 1;
                }
                iVar.a = i3;
            }
        }
    }

    private static void l(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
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
        int i10 = iArr[2];
        int i11 = iArr[3];
        char[] cArr = j;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            $11 = ($10 + 121) % 128;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i12 = 0;
            while (i12 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        int i13 = 1935 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                        int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 21;
                        char c = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(i3) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i3) == 0.0d ? 0 : -1));
                        byte b = (byte) i3;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i13, gidForName, c, -1365535612, false, $$c(b, b2, (byte) (b2 | 17)), new Class[]{cls});
                    }
                    cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i12++;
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
                    Object[] objArr3 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c2)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1659, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19, (char) View.resolveSize(0, 0), 1956421081, false, $$c(b3, b3, (byte) (-$$a[2])), new Class[]{cls, cls});
                    }
                    cArr4[i14] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c2)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1620 - ImageFormat.getBitsPerPixel(0), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) ((Process.getThreadPriority(0) + 20) >> 6), -1206098790, false, $$c(b4, b5, (byte) (b5 | 14)), new Class[]{cls, cls});
                    }
                    cArr4[i14] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    $10 = ($11 + 7) % 128;
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 55 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            $10 = ($11 + 5) % 128;
            cArr3 = cArr4;
        }
        if (i11 > 0) {
            char[] cArr5 = new char[i5];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i15 = i5 - i11;
            System.arraycopy(cArr5, 0, cArr3, i15, i11);
            System.arraycopy(cArr5, i11, cArr3, 0, i15);
        } else {
            i2 = 0;
        }
        if (z) {
            $10 = ($11 + 91) % 128;
            char[] cArr6 = new char[i5];
            sVar.e = i2;
            while (true) {
                int i16 = sVar.e;
                if (i16 >= i5) {
                    break;
                }
                cArr6[i16] = cArr3[(i5 - i16) - 1];
                sVar.e = i16 + 1;
            }
            cArr3 = cArr6;
        }
        if (i10 > 0) {
            $10 = ($11 + 49) % 128;
            sVar.e = 0;
            while (true) {
                int i17 = sVar.e;
                if (i17 >= i5) {
                    break;
                }
                cArr3[i17] = (char) (cArr3[i17] - iArr[2]);
                sVar.e = i17 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.e.d
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d b() throws Throwable {
        h = (f + 33) % 128;
        SharedPreferences sharedPreferencesC = c(this.b);
        if (!b(sharedPreferencesC)) {
            return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.c;
        }
        try {
            SharedPreferences sharedPreferencesA = a(this.b);
            Log4KeysLogger log4KeysLogger = this.c;
            Object[] objArr = new Object[1];
            k(null, 127 - (KeyEvent.getMaxKeyCode() >> 16), null, "\u008f\u008d\u0091\u0087\u008d\u0084\u008d\u0089\u008d\u0084\u0096\u0093\u008d\u0084\u0085\u0095\u0094\u0093\u008d\u0086\u0092\u008e\u0084\u0091\u0087\u0090\u0088\u008a\u0086\u0088\u008d\u0084\u008a\u0086\u008f\u008e\u008d\u008c\u0088\u008b\u008a\u0084\u0089\u0088\u0083\u0087\u0082\u0086\u0085\u0084\u0083\u0082\u0081", objArr);
            log4KeysLogger.warn(((String) objArr[0]).intern());
            return b(a(sharedPreferencesC), sharedPreferencesC, sharedPreferencesA) ? com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.d : com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
        } catch (Exception e2) {
            if (e2 instanceof GeneralSecurityException ? true : e2 instanceof IOException) {
                Log4KeysLogger log4KeysLogger2 = this.c;
                Object[] objArr2 = new Object[1];
                k(null, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + SignalFilter.MAX_RSSI, null, "\u0093\u008d\u0098\u0082\u0085\u0097\u0088\u0084\u008a\u0086\u0085\u0084\u0083\u0082\u0081\u0088\u008d\u0091\u0087\u008d\u0084\u008d\u0089\u008d\u0084\u0096\u0088\u0093\u008d\u0084\u0085\u0095\u0094\u0088\u0093\u008d\u0086\u0092\u008e\u0084\u0091\u0087\u0090\u0088\u008a\u0086\u0088\u008b\u008d\u0086\u008f\u008e\u0094\u0088\u008d\u0098\u0082\u0097", objArr2);
                log4KeysLogger2.error(((String) objArr2[0]).intern(), (Throwable) e2);
                com.assaabloy.mobilekeys.api.internal.statistics.h hVar = this.a;
                com.assaabloy.mobilekeys.api.internal.statistics.e.d dVar = com.assaabloy.mobilekeys.api.internal.statistics.e.d.d;
                Object[] objArr3 = new Object[1];
                k(null, 127 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), null, "\u008d\u0093\u008a\u009b\u0087\u008a\u0082\u0086\u0085\u0086\u0082\u009a\u0087\u0099\u0086\u008f\u0085\u0098", objArr3);
                hVar.c(new com.assaabloy.mobilekeys.api.internal.statistics.e(e2, dVar, sharedPreferencesC.getString(((String) objArr3[0]).intern(), null)));
            } else {
                Log4KeysLogger log4KeysLogger3 = this.c;
                Object[] objArr4 = new Object[1];
                k(null, Color.green(0) + SignalFilter.MAX_RSSI, null, "\u0093\u008d\u0098\u0082\u0085\u0097\u0088\u0084\u008a\u0086\u0085\u0084\u0083\u0082\u0081\u0088\u008d\u0091\u0087\u008d\u0084\u008d\u0089\u008d\u0084\u0096\u0088\u0093\u008d\u0084\u0085\u0095\u0094\u0088\u0093\u008d\u0086\u0092\u008e\u0084\u0091\u0087\u0090\u0088\u008a\u0086\u0088\u008b\u008d\u0086\u008f\u008e\u0094\u0088\u008d\u0098\u0082\u0097", objArr4);
                log4KeysLogger3.error(((String) objArr4[0]).intern(), (Throwable) e2);
                h = (f + 49) % 128;
            }
            throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e2, (MobileKeysApiAdditionalErrorCode) null);
        }
    }

    @NotNull
    private static SharedPreferences a(@NotNull Context context) throws Throwable {
        f = (h + 55) % 128;
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr = new Object[1];
        k(null, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + SignalFilter.MAX_RSSI, null, "\u008f\u0085\u0082\u0098¢\u008e\u008d\u008c\u008f\u008d\u0091\u0087\u008d\u0084\u008d\u0089\u008d\u0084\u0096\u0093\u008d\u0084\u0085\u0095\u0094\u0093\u008d\u0086\u0092\u008e\u0084\u0091\u0087\u008d", objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        k(null, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 126, null, "\u0091\u0087\u008d£\u008d\u008f£\u0086\u0089\u008a\u008f", objArr2);
        SharedPreferences sharedPreferencesA = com.assaabloy.mobilekeys.api.internal.b.d.a(context, strIntern, ((String) objArr2[0]).intern());
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesA, ResidentOffersDataFactory.EMPTY_STRING);
        h = (f + 23) % 128;
        return sharedPreferencesA;
    }

    private static boolean b(SharedPreferences sharedPreferences) throws Throwable {
        Object[] objArr = new Object[1];
        k(null, Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 128, null, "\u008f\u008b\u008d\u0086\u008f\u008e\u008f\u008d\u0098\u0082\u0089", objArr);
        if (sharedPreferences.getString(((String) objArr[0]).intern(), null) != null) {
            h = (f + 51) % 128;
            return true;
        }
        int i2 = h + 115;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            return false;
        }
        throw null;
    }

    private final boolean b(b bVar, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) throws Exception {
        Log4KeysLogger log4KeysLogger = this.c;
        Object[] objArr = new Object[1];
        k(null, TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + SignalFilter.MAX_RSSI, null, "\u008f\u008d\u0091\u0087\u008d\u0084\u008d\u0089\u008d\u0084\u0096\u0093\u008d\u0084\u0085\u0095\u0094\u0093\u008d\u0086\u0092\u008e\u0084\u0091\u0087\u0090\u0088\u008a\u0086\u0088\u009d\u009c\u0088\u008b\u008a\u0084\u0089\u0088\u008d\u0083\u0085\u0084\u008a\u0086\u008f\u0088\u0083\u0087\u0082\u0086\u0085\u0084\u0083\u0082\u0081", objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), bVar.getClass().getSimpleName());
        try {
            Object[] objArr2 = new Object[1];
            l(true, "\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000", new int[]{0, 11, 0, 0}, objArr2);
            String string = sharedPreferences.getString(((String) objArr2[0]).intern(), null);
            Object[] objArr3 = new Object[1];
            k(null, 128 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), null, "\u008f\u008b\u008d\u0086\u008f\u008e\u008f\u008d\u0098\u0082\u0089", objArr3);
            String string2 = sharedPreferences.getString(((String) objArr3[0]).intern(), null);
            e.c cVar = e.c.d;
            char c = 16;
            Object[] objArr4 = new Object[1];
            l(false, "\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000", new int[]{11, 16, 0, 0}, objArr4);
            byte[][] bArrE = bVar.e(new e(string2, cVar, sharedPreferences.getString(((String) objArr4[0]).intern(), null), cVar, string));
            SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
            Object[] objArr5 = new Object[1];
            k(null, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 128, null, "\u0091\u0087\u0090\u008f\u008b\u008d\u0086\u008f\u008e\u008f\u008d\u0098\u0082\u0089", objArr5);
            editorEdit.putString(((String) objArr5[0]).intern(), com.assaabloy.mobilekeys.api.internal.util.b.b(bArrE));
            Object[] objArr6 = new Object[1];
            k(null, 127 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), null, "\u0091\u0087\u0090\u008b\u009f\u008f\u009e\u0091\u008d\u0095\u009b\u008b\u008d\u0086\u008f\u008e\u0094\u008d\u0098\u0082\u0089", objArr6);
            String strIntern = ((String) objArr6[0]).intern();
            Iterable<byte[]> iterableAsIterable = ArraysKt.asIterable(bArrE);
            SHA256Digest sHA256Digest = new SHA256Digest();
            for (byte[] bArr : iterableAsIterable) {
                sHA256Digest.update(bArr, 0, bArr.length);
                c = c;
            }
            byte[] bArr2 = new byte[sHA256Digest.getDigestSize()];
            sHA256Digest.doFinal(bArr2, 0);
            String base64String = Base64.toBase64String(bArr2);
            Intrinsics.checkNotNullExpressionValue(base64String, ResidentOffersDataFactory.EMPTY_STRING);
            editorEdit.putString(strIntern, base64String);
            Object[] objArr7 = new Object[1];
            k(null, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 128, null, "\u008e\u008d\u008c\u0083\u0087\u0082\u0092\u0092\u0085\u0084 ", objArr7);
            String string3 = sharedPreferences.getString(((String) objArr7[0]).intern(), null);
            if (string3 != null) {
                Object[] objArr8 = new Object[1];
                k(null, 127 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), null, "\u008d\u0091\u0087\u008a¡\u008e\u008d\u008c\u0083\u0087\u0082\u0092\u0092\u0085\u0084 ", objArr8);
                String string4 = sharedPreferences.getString(((String) objArr8[0]).intern(), null);
                e.c cVar2 = e.c.a;
                byte[] bArrC = bVar.c(new e(string3, cVar2, string4, cVar2, string));
                Object[] objArr9 = new Object[1];
                l(true, "\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001", new int[]{27, 14, 44, 0}, objArr9);
                editorEdit.putString(((String) objArr9[0]).intern(), HexUtils.toHex(bArrC));
            }
            Object[] objArr10 = new Object[1];
            k(null, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + SignalFilter.MAX_RSSI, null, "\u0087\u008a\u0082\u008f\u0084\u008d\u009a", objArr10);
            String string5 = sharedPreferences.getString(((String) objArr10[0]).intern(), null);
            if (string5 != null) {
                Object[] objArr11 = new Object[1];
                k(null, (ViewConfiguration.getKeyRepeatDelay() >> 16) + SignalFilter.MAX_RSSI, null, "\u0087\u008a\u0082\u008f\u0084\u008d\u009a", objArr11);
                editorEdit.putString(((String) objArr11[0]).intern(), string5);
                Object[] objArr12 = new Object[1];
                k(null, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 128, null, "\u008d\u0083\u0085\u0084\u008a\u0086\u0094\u008e\u008d\u009e", objArr12);
                String strIntern2 = ((String) objArr12[0]).intern();
                Object[] objArr13 = new Object[1];
                k(null, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 126, null, "\u008d\u0083\u0085\u0084\u008a\u0086\u0094\u008e\u008d\u009e", objArr13);
                editorEdit.putString(strIntern2, sharedPreferences.getString(((String) objArr13[0]).intern(), r.e.d.name()));
            }
            boolean zCommit = editorEdit.commit();
            if (zCommit) {
                h = (f + 119) % 128;
                b(bVar, sharedPreferences);
            }
            return zCommit;
        } catch (Exception e2) {
            if (e2 instanceof ApiException) {
                b(bVar, sharedPreferences);
                f = (h + 7) % 128;
            }
            throw e2;
        }
    }

    @SuppressLint({"ApplySharedPref"})
    private final void b(b bVar, SharedPreferences sharedPreferences) throws Throwable {
        Context context;
        Object obj;
        int i2 = f + 121;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            bVar.c();
            sharedPreferences.edit().clear().commit();
            context = this.b;
            Object[] objArr = new Object[1];
            l(false, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000", new int[]{41, 7, 126, 1}, objArr);
            obj = objArr[0];
        } else {
            bVar.c();
            sharedPreferences.edit().clear().commit();
            context = this.b;
            Object[] objArr2 = new Object[1];
            l(false, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000", new int[]{41, 7, 126, 1}, objArr2);
            obj = objArr2[0];
        }
        com.assaabloy.mobilekeys.api.internal.b.d.d(context, ((String) obj).intern(), this.c);
    }
}
