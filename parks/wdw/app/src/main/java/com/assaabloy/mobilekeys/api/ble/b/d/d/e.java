package com.assaabloy.mobilekeys.api.ble.b.d.d;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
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
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.util.GattErrors;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.m;
import com.e.b.o;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class e extends BluetoothGattCallback {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static int b;
    private static int c;
    private static final Log4KeysLogger d;
    private static char[] e;
    private static int f;
    private static int i;
    private static int j;

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0020
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$f(byte r6, int r7, short r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.d.e.$$d
            int r6 = r6 + 102
            int r7 = r7 + 4
            int r8 = r8 * 2
            int r8 = r8 + 1
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r8
            r4 = r2
            goto L24
        L12:
            r3 = r2
        L13:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r8) goto L20
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L20:
            int r7 = r7 + 1
            r3 = r0[r7]
        L24:
            int r6 = r6 + r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.e.$$f(byte, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        j = 1;
        c = 0;
        f = 1;
        b();
        Intrinsics.checkNotNullParameter(e.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {e.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.green(0) + 704, 42 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 4770), -1006623861, false, "b", new Class[]{Class.class});
            }
            d = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            j = (i + 17) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void b() {
        e = new char[]{53709, 16574, 62213, 26011, 37892, 1782, 47467, 11231, 23110, 52425, 32697, 60970, 169, 45852, 9727, 21624, 50919, 31091, 60366, 6837, 36132, 16287, 44555, 49340, 29545, 58877, 5142, 34519, 14766, 43049, 55946, 19721, 65496, 28208, 33021, 13129, 42378, 54443, 18234, 63901, 26630, 39573, 3429, 49086, 11802, 16595, 62371, 62636, 26079, 54900, 16624, 45433, 9103, 39942, 3774, 32566, 59826, 23283, 52044, 9704, 38506, 144, 28955, 58246, 23587, 52898, 16337, 62636, 26079, 54884, 16637, 45418, 9099, 39950, 3774, 32551, 59812, 23237, 52044, 9704, 38525, 150, 28942, 58289, 23604, 52902, 16337, 43011, 6832, 35631, 58782, 22034, 49293, 12603, 41888, 7391, 36105, 65512, 26724, 56055, 19225, 42461, 5749, 32940, 61912, 25179, 56553, 19763, 49084, 10327, 39582, 2854, 26085, 54943, 18254, 45515, 8816, 40181, 3348, 32648, 59437, 23210, 52175, 9306, 38610, 1891, 29164, 57880, 23753, 52578, 16365, 43064, 6476, 35723, 58421, 22264, 50957, 12686, 41513, 7334, 36146, 65047, 26776, 55611, 19442, 41986, 28744, 57659, 21120, 50201, 13710, 42863, 6378, 35418, 64451, 27968, 56865, 20392, 41228, 4761, 33906, 62954, 26453, 55504, 19010, 47925, 8529, 45090, 921, 38144, 25751, 63094, 18931, 56131, 43738, 15449, 36664, 7857, 61461, 17280, 54635, 42227, 13897, 35294, 6995, 59964, 32179, 62067, 25344, 53436, 17967, 47015, 9541, 39618, 2155, 31228, 61290, 23559, 52616, 8982, 37043, 1601, 30678, 62636, 26079, 54883, 16624, 45432, 9114, 39965, 3764, 32547, 59829, 23256, 52055, 9676, 38523, 150, 28953, 58246, 62636, 26079, 54890, 16609, 45438, 9146, 39943, 3772, 32573, 59814, 23250, 52033, 9651, 38432, 223, 28942, 58242, 23613, 52907, 16336, 43087, 6841, 35704, 58772, 22023, 49289, 12653, 41957, 7388, 36168, 65515, 26745, 55971, 19276, 42439, 5678, 32950, 61845, 25103, 56560, 19815, 49140, 10327, 39640, 2939, 26034, 54978, 18177, 45443, 8802, 40179, 3348, 32671, 59436, 23228, 52125, 9230, 38529, 1900, 29176, 43190, 14794, 35413, 7298, 60767, 32673, 49206, 21124, 8961, 46485, 1780, 38779, 31171, 51792, 23784, 11561, 49056, 7, 37508, 25575, 62524, 18125, 55120, 47531, 2602, 40113, 27909, 65430, 16556, 53610, 41927, 13338, 34544, 5903, 63875, 18977, 56499, 44480, 15958, 33007, 4455, 58338, 29701, 50838, 22336, 14814, 35579, 7022, 60917, 32338, 49349, 20785, 9190, 46158, 1667, 38903, 30756, 51949, 23389, 62592, 26064, 54859, 16633, 45417, 9112, 39948, 3766, 32627, 59815, 23256, 52055, 9659, 61881, 24729, 54040, 17855, 46142, 9937, 39233, 3042, 31341, 60603, 24474, 52758, 8373, 37691, 1413, 29776, 59096, 22911, 52201, 15055, 44311, 8098, 36412, 57547, 21340, 50633, 13416, 42687, 6546, 34823, 64164, 27939, 57260, 20056, 41095, 4911, 39942, 3448};
        a = 7623361167704352177L;
        b = -2108220309;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        r0 = com.assaabloy.mobilekeys.api.ble.b.d.d.e.d;
        r6 = new java.lang.Object[1];
        k(android.view.View.MeasureSpec.makeMeasureSpec(0, 0) + 59, (char) (23607 - (android.view.ViewConfiguration.getScrollBarSize() >> 8)), 280 - (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16), r6);
        r0.error(((java.lang.String) r6[0]).intern(), java.lang.Integer.valueOf(r12), com.assaabloy.mobilekeys.api.ble.util.GattErrors.gattStatusToMessage(r12));
        r0 = new java.lang.StringBuilder();
        r6 = new java.lang.Object[1];
        k((android.view.ViewConfiguration.getJumpTapTimeout() >> 16) + 13, (char) android.view.Gravity.getAbsoluteGravity(0, 0), android.view.View.MeasureSpec.makeMeasureSpec(0, 0) + 339, r6);
        r0.append(((java.lang.String) r6[0]).intern());
        r0.append(r13);
        r4 = new java.lang.Object[1];
        k((android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 36, (char) (android.view.View.MeasureSpec.makeMeasureSpec(0, 0) + 1370), (android.view.KeyEvent.getMaxKeyCode() >> 16) + 352, r4);
        r0.append(((java.lang.String) r4[0]).intern());
        r0.append(r12);
        r4 = new java.lang.Object[1];
        k((android.view.ViewConfiguration.getJumpTapTimeout() >> 16) + 2, (char) (26857 - android.view.View.MeasureSpec.makeMeasureSpec(0, 0)), android.graphics.Color.blue(0) + 388, r4);
        r0.append(((java.lang.String) r4[0]).intern());
        r0.append(com.assaabloy.mobilekeys.api.ble.util.GattErrors.gattStatusToMessage(r12));
        r11 = new java.lang.Object[1];
        l(1 - android.os.Process.getGidForName(com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING), true, "ￄ\uffd0ￅ\u0012\u0013\r\u0017\u0017\t\u0017ￄ\u000b\u0012\r\u0017\u0013\u0010\u0007", 18 - (android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (android.view.KeyEvent.getMaxKeyCode() >> 16) + 287, r11);
        r0.append(((java.lang.String) r11[0]).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x010d, code lost:
    
        throw new com.assaabloy.mobilekeys.api.ble.b.a.c(r0.toString(), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (r12 == 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r12 == 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        r0 = r0 + 35;
        com.assaabloy.mobilekeys.api.ble.b.d.d.e.f = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if ((r0 % 2) == 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void e(int r12, java.lang.String r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.e.e(int, java.lang.String):void");
    }

    static void init$0() {
        $$d = new byte[]{1, 35, 42, 11};
        $$e = 150;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:44:0x01d9  */
    private static void k(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        char c3;
        o oVar = new o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i2) {
                break;
            }
            $10 = ($11 + 65) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(e[i3 + i5])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1217;
                    int iIndexOf = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                    i4 = -171558535;
                    byte b2 = (byte) (-$$d[0]);
                    c3 = 1;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, iIndexOf, cMakeMeasureSpec, 1794125508, false, $$f((byte) 8, b2, (byte) (b2 + 1)), new Class[]{cls});
                } else {
                    i4 = -171558535;
                    c3 = 1;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j2 = i5;
                long j3 = a;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c2);
                objArr3[2] = Long.valueOf(j3);
                objArr3[c3] = Long.valueOf(j2);
                objArr3[0] = l;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 2100;
                    int deadChar = 19 - KeyEvent.getDeadChar(0, 0);
                    char c4 = (char) (60987 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                    byte b3 = (byte) (-$$d[0]);
                    String str$$f = $$f((byte) 9, b3, (byte) (b3 + 1));
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, deadChar, c4, -386512572, false, str$$f, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[c3] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), View.getDefaultSize(0, 0) + 17, (char) (4679 - (ViewConfiguration.getJumpTapTimeout() >> 16)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
        $10 = ($11 + 61) % 128;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            int i11 = $11 + 123;
            $10 = i11 % 128;
            if (i11 % 2 != 0) {
                cArr[i10] = (char) jArr[i10];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTouchSlop() >> 8) + 2386, (ViewConfiguration.getWindowTouchSlop() >> 8) + 17, (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 4678), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                int i12 = 27 / 0;
            } else {
                cArr[i10] = (char) jArr[i10];
                Object[] objArr6 = {oVar, oVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getSize(0) + 2386, 17 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (4679 - View.MeasureSpec.getSize(0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x017c  */
    /* JADX WARN: Code duplicated, block: B:39:0x017d  */
    private static void l(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        int i5;
        Throwable cause;
        int i10;
        $11 = ($10 + 83) % 128;
        char[] charArray = str != null ? str.toCharArray() : str;
        m mVar = new m();
        char[] cArr = new char[i3];
        int i11 = 0;
        mVar.d = 0;
        while (true) {
            int i12 = mVar.d;
            if (i12 >= i3) {
                break;
            }
            char c2 = charArray[i12];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr[i12] = c3;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(b);
                objArr2[i11] = Integer.valueOf(c3);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int i13 = 1275 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 19;
                    char cRgb = (char) (Color.rgb(i11, i11, i11) + 16777216);
                    i10 = 224540892;
                    byte b2 = $$d[i11];
                    byte b3 = (byte) (b2 - 1);
                    byte b4 = (byte) (-b2);
                    String str$$f = $$f(b3, b4, (byte) (b4 + 1));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i13, fadingEdgeLength, cRgb, 852698796, false, str$$f, new Class[]{cls, cls});
                } else {
                    i10 = 224540892;
                }
                cArr[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i11] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                if (objE2 == null) {
                    int pressedStateDuration = 1161 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    int iKeyCodeFromString = 19 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                    char cIndexOf = (char) (4786 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING));
                    byte b5 = (byte) ($$e & 11);
                    byte b10 = (byte) (-$$d[i11]);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration, iKeyCodeFromString, cIndexOf, -1425669691, false, $$f(b5, b10, (byte) (b10 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i11 = i11;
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
        int i14 = i11;
        if (i2 > 0) {
            mVar.c = i2;
            char[] cArr2 = new char[i3];
            i5 = i14;
            System.arraycopy(cArr, i5, cArr2, i5, i3);
            int i15 = mVar.c;
            System.arraycopy(cArr2, i5, cArr, i3 - i15, i15);
            int i16 = mVar.c;
            System.arraycopy(cArr2, i16, cArr, i5, i3 - i16);
        } else {
            i5 = i14;
        }
        if (z) {
            $10 = ($11 + 11) % 128;
            char[] cArr3 = new char[i3];
            mVar.d = i5;
            while (true) {
                int i17 = mVar.d;
                if (i17 >= i3) {
                    break;
                }
                cArr3[i17] = cArr[(i3 - i17) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 1161;
                    int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                    char defaultSize = (char) (4786 - View.getDefaultSize(0, 0));
                    byte b11 = (byte) ($$e & 11);
                    byte b12 = (byte) (-$$d[0]);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop, capsMode, defaultSize, -1425669691, false, $$f(b11, b12, (byte) (b12 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr = cArr3;
        }
        String str2 = new String(cArr);
        int i18 = $11 + 25;
        $10 = i18 % 128;
        if (i18 % 2 != 0) {
            throw null;
        }
        objArr[0] = str2;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i2 = f + 65;
        c = i2 % 128;
        if (i2 % 2 != 0) {
            log4KeysLogger = d;
            Object[] objArr = new Object[1];
            l(123 - ((byte) KeyEvent.getModifierMetaStateMask()), false, "\u0007\r\u0018\u0017\r\u0016\t\u0018\u0007\u0005\u0016\u0005\f\u0007ￄ\uffd0!\u001fￄ￡ￄ\u0018\u0018\u0005\u000bￄ\uffde\f\u0018\r\u001bￄ\b\t\u0010\u0010\u0005\u0007ￄￍￌ\b\t\u000b\u0012\u0005\f\uffe7\u0007\r\u0018\u0017\r\u0016\t\u0018\u0007\u0005\u0016\u0005\f\uffe7\u0012\u0013!\u001fￄ￡ￄ", 13 >>> Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), 16960 / (ViewConfiguration.getPressedStateDuration() + 126), objArr);
            obj = objArr[0];
        } else {
            log4KeysLogger = d;
            Object[] objArr2 = new Object[1];
            l(((byte) KeyEvent.getModifierMetaStateMask()) + SeosApduFactory.INS_AMR, true, "\u0007\r\u0018\u0017\r\u0016\t\u0018\u0007\u0005\u0016\u0005\f\u0007ￄ\uffd0!\u001fￄ￡ￄ\u0018\u0018\u0005\u000bￄ\uffde\f\u0018\r\u001bￄ\b\t\u0010\u0010\u0005\u0007ￄￍￌ\b\t\u000b\u0012\u0005\f\uffe7\u0007\r\u0018\u0017\r\u0016\t\u0018\u0007\u0005\u0016\u0005\f\uffe7\u0012\u0013!\u001fￄ￡ￄ", Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 70, 287 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr2);
            obj = objArr2[0];
        }
        log4KeysLogger.trace(((String) obj).intern(), bluetoothGatt, bluetoothGattCharacteristic);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i2) throws Throwable {
        c = (f + 3) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        k(79 - (ViewConfiguration.getScrollBarSize() >> 8), (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 67 - View.resolveSizeAndState(0, 0, 0), objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothGatt, bluetoothGattCharacteristic, GattErrors.gattStatusToMessage(i2));
        Object[] objArr2 = new Object[1];
        k(20 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (34019 - ImageFormat.getBitsPerPixel(0)), 146 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr2);
        e(i2, ((String) objArr2[0]).intern());
        int i3 = c + 65;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i2) throws Throwable {
        f = (c + 85) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        l((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 43, true, "￢ￅ\u0019\u0019\u0006\fￅ\uffdf\r\u0019\u000e\u001cￅ\t\n\u0011\u0011\u0006\bￅￎￍ\n\u0019\u000e\u0017￼\b\u000e\u0019\u0018\u000e\u0017\n\u0019\b\u0006\u0017\u0006\r￨\u0013\u0014\" ￅ￢ￅ\u0018\u001a\u0019\u0006\u0019\u0018ￅ\uffd1\" ￅ￢ￅ\b\u000e\u0019\u0018\u000e\u0017\n\u0019\b\u0006\u0017\u0006\r\bￅ\uffd1\" ￅ", 80 - (ViewConfiguration.getFadingEdgeLength() >> 16), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 286, objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothGatt, HexUtils.toHex(bluetoothGattCharacteristic.getValue()), GattErrors.gattStatusToMessage(i2));
        Object[] objArr2 = new Object[1];
        k((ViewConfiguration.getWindowTouchSlop() >> 8) + 21, (char) (Color.red(0) + 54781), (ViewConfiguration.getFadingEdgeLength() >> 16) + 166, objArr2);
        e(i2, ((String) objArr2[0]).intern());
        f = (c + 27) % 128;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i2, int i3) throws Throwable {
        f = (c + 113) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        k((ViewConfiguration.getJumpTapTimeout() >> 16) + 47, (char) (9569 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothGatt, GattErrors.connectionStateToString(i3), GattErrors.gattConnectionStatusToMessage(i2));
        int i4 = c + 27;
        f = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i2) throws Throwable {
        f = (c + 95) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        l((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1, false, "!#\u0015\u0014￪\u000b\u0019\t\u0018\u000f\u0016\u001a\u0015\u0018\ufff8\u000b\u0007\nￎￏￆ\t\u0007\u0012\u0012\u000b\nￆ\u001d\u000f\u001a\u000e￠ￆ\r\u0007\u001a\u001aￆ￣ￆ!#ￒￆ\n\u000b\u0019\t\u0018\u000f\u0016\u001a\u0015\u0018ￆ￣ￆ!#ￒￆ\u0019\u001a\u0007\u001a\u001b\u0019ￆ￣ￆ", ExpandableListView.getPackedPositionChild(0L) + 72, 285 - ((Process.getThreadPriority(0) + 20) >> 6), objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothGatt, bluetoothGattDescriptor, GattErrors.gattStatusToMessage(i2));
        Object[] objArr2 = new Object[1];
        k((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 15, (char) (1760 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (ViewConfiguration.getLongPressTimeout() >> 16) + 187, objArr2);
        e(i2, ((String) objArr2[0]).intern());
        int i3 = c + 91;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 3 / 0;
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i2) throws Throwable {
        c = (f + 3) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        l(ExpandableListView.getPackedPositionChild(0L) + 22, true, "\bￅￎￍ\n\u0019\u000e\u0017￼\u0017\u0014\u0019\u0015\u000e\u0017\b\u0018\n￩\u0013\u0014\" ￅ￢ￅ\u0018\u001a\u0019\u0006\u0019\u0018ￅ\uffd1\" ￅ￢ￅ\u0017\u0014\u0019\u0015\u000e\u0017\b\u0018\n\tￅ\uffd1\" ￅ￢ￅ\u0019\u0019\u0006\fￅ\uffdf\r\u0019\u000e\u001cￅ\t\n\u0011\u0011\u0006", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 71, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 286, objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothGatt, bluetoothGattDescriptor, GattErrors.gattStatusToMessage(i2));
        Object[] objArr2 = new Object[1];
        k(16 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 203, objArr2);
        e(i2, ((String) objArr2[0]).intern());
        c = (f + 123) % 128;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(BluetoothGatt bluetoothGatt, int i2, int i3) throws Throwable {
        f = (c + 81) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        k((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 60, (char) View.resolveSizeAndState(0, 0, 0), ExpandableListView.getPackedPositionGroup(0L) + 220, objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothGatt, Integer.valueOf(i2), GattErrors.gattStatusToMessage(i3));
        Object[] objArr2 = new Object[1];
        l(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 6, true, "\u0010\u000f￨\t\n\uffff\u0000\u0002\t￼\u0003\uffde", 13 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 297, objArr2);
        e(i3, ((String) objArr2[0]).intern());
        c = (f + 95) % 128;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i2, int i3) throws Throwable {
        f = (c + 71) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        l(24 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), false, "ￔ\uffc8\u001a\u001b\u001b\u0011\uffc8￥\uffc8#%ￔ\uffc8\u001b\u001c\t\u001c\u001d\u001b\uffc8￥\uffc8#%\u0017\u0016\ufffa\r\t\f\ufffa\r\u0015\u0017\u001c\r\ufffa\u001b\u001b\u0011\uffd0\uffd1\uffc8\u000b\t\u0014\u0014\r\f\uffc8\u001f\u0011\u001c\u0010￢\uffc8\u000f\t\u001c\u001c\uffc8￥\uffc8#%", 65 - (ViewConfiguration.getLongPressTimeout() >> 16), 283 - Color.red(0), objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothGatt, Integer.valueOf(i2), GattErrors.gattStatusToMessage(i3));
        f = (c + 93) % 128;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i2) throws Throwable {
        f = (c + 49) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        l(Color.blue(0) + 32, true, "\n\u0011\u0011\u0006\bￅￎￍ\t\n\u0019\n\u0011\u0015\u0012\u0014￨\n\u0019\u000e\u0017￼\n\u0011\u0007\u0006\u000e\u0011\n\ufff7\u0013\u0014\" ￅ￢ￅ\u0018\u001a\u0019\u0006\u0019\u0018ￅ\uffd1\" ￅ￢ￅ\u0019\u0019\u0006\fￅ\uffdf\r\u0019\u000e\u001cￅ\t", AndroidCharacter.getMirror('0') + 14, 286 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothGatt, GattErrors.gattStatusToMessage(i2));
        c = (f + 77) % 128;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i2) throws Throwable {
        f = (c + 25) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        l(43 - (KeyEvent.getMaxKeyCode() >> 16), true, "ￅ￢ￅ\u0019\u0019\u0006\fￅ\uffdf\r\u0019\u000e\u001cￅ\t\n\u0011\u0011\u0006\bￅￎￍ\t\n\u0017\n\u001b\u0014\b\u0018\u000e￩\u0018\n\b\u000e\u001b\u0017\n\ufff8\u0013\u0014\" ￅ￢ￅ\u0018\u001a\u0019\u0006\u0019\u0018ￅ\uffd1\" ", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 59, 286 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern(), bluetoothGatt, GattErrors.gattStatusToMessage(i2));
        Object[] objArr2 = new Object[1];
        k((ViewConfiguration.getLongPressTimeout() >> 16) + 20, (char) Color.blue(0), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 47, objArr2);
        e(i2, ((String) objArr2[0]).intern());
        f = (c + 75) % 128;
    }
}
