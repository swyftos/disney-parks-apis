package com.assaabloy.mobilekeys.api;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.ContextWrapper;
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
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.assaabloy.mobilekeys.api.analytics.AnalyticsConfiguration;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.filelogger.MobileKeysLogging;
import com.assaabloy.mobilekeys.api.internal.MobileKeysFactory;
import com.assaabloy.mobilekeys.api.internal.b.d;
import com.assaabloy.mobilekeys.api.internal.b.e;
import com.assaabloy.mobilekeys.api.internal.d.n;
import com.assaabloy.mobilekeys.api.internal.f.h;
import com.assaabloy.mobilekeys.api.internal.l.e.c;
import com.assaabloy.mobilekeys.api.internal.l.e.g;
import com.assaabloy.mobilekeys.api.internal.o;
import com.assaabloy.mobilekeys.api.internal.q.i;
import com.assaabloy.mobilekeys.api.internal.q.j;
import com.assaabloy.mobilekeys.api.internal.q.k;
import com.assaabloy.mobilekeys.api.internal.q.w;
import com.assaabloy.mobilekeys.api.internal.q.x;
import com.assaabloy.mobilekeys.api.internal.statistics.t;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.internal.util.a;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementListener;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.m;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class MobileKeysApi implements MobileKeysFactory {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger LOGGER;
    private static char[] a;
    private static boolean b;
    private static int c;
    private static boolean d;
    private static int e;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private ApiConfiguration apiConfiguration;
    private Context context;
    private e dGHelper;
    private d deviceHelper;
    private boolean initialized;
    private com.assaabloy.mobilekeys.api.internal.j.b migrateTaskFactory;
    private MobileKeys mobileKeys;
    private MobileKeysLogging mobileKeysLoggingImpl;
    private com.assaabloy.mobilekeys.api.internal.c.d networkStateChecker;
    private ReaderConnectionController readerConnectionController;
    private ScanConfiguration scanConfiguration;
    private final Executor uiThreadExecutor;

    static class b {

        @SuppressLint({"StaticFieldLeak"})
        static final MobileKeysApi e = new MobileKeysApi();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(int r5, int r6, byte r7) {
        /*
            int r5 = r5 * 3
            int r0 = r5 + 1
            int r7 = r7 * 2
            int r7 = 3 - r7
            byte[] r1 = com.assaabloy.mobilekeys.api.MobileKeysApi.$$c
            int r6 = r6 + 102
            byte[] r0 = new byte[r0]
            r2 = -1
            if (r1 != 0) goto L14
            r3 = r5
            r6 = r7
            goto L29
        L14:
            r4 = r7
            r7 = r6
            r6 = r4
        L17:
            int r2 = r2 + 1
            byte r3 = (byte) r7
            r0[r2] = r3
            if (r2 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r0, r6)
            return r5
        L25:
            int r6 = r6 + 1
            r3 = r1[r6]
        L29:
            int r3 = -r3
            int r7 = r7 + r3
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.MobileKeysApi.$$g(int, int, byte):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        g = 0;
        j = 1;
        h = 0;
        i = 1;
        e();
        d();
        Intrinsics.checkNotNullParameter(MobileKeysApi.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {MobileKeysApi.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(704 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 41, (char) (4770 - Color.red(0)), -1006623861, false, "b", new Class[]{Class.class});
            }
            LOGGER = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            g = (j + 51) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private void assertInitialized() {
        i = (h + 61) % 128;
        if (!isInitialized()) {
            throw new IllegalStateException("Mobile Keys SDK not initialized");
        }
        i = (h + 23) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    private void assertNotDebugSdkOnReleaseBuild(Context context) {
        int i2 = h + 45;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            boolean zE = a.e(context);
            int i3 = 23 / 0;
            if (!zE) {
                h = (i + 111) % 128;
                a.a();
            }
        } else if (!a.e(context)) {
            h = (i + 111) % 128;
            a.a();
        }
        h = (i + 25) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if ((r2 % 2) == 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        r2 = 45 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        throw new java.lang.IllegalStateException("Mobile Keys SDK already initialized");
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (isInitialized() == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (isInitialized() == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        r2 = com.assaabloy.mobilekeys.api.MobileKeysApi.i + 119;
        com.assaabloy.mobilekeys.api.MobileKeysApi.h = r2 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void assertNotInitialized() {
        /*
            r2 = this;
            int r0 = com.assaabloy.mobilekeys.api.MobileKeysApi.i
            int r0 = r0 + 15
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.MobileKeysApi.h = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L17
            boolean r2 = r2.isInitialized()
            r0 = 61
            int r0 = r0 / 0
            if (r2 != 0) goto L2e
            goto L1d
        L17:
            boolean r2 = r2.isInitialized()
            if (r2 != 0) goto L2e
        L1d:
            int r2 = com.assaabloy.mobilekeys.api.MobileKeysApi.i
            int r2 = r2 + 119
            int r0 = r2 % 128
            com.assaabloy.mobilekeys.api.MobileKeysApi.h = r0
            int r2 = r2 % 2
            if (r2 == 0) goto L2d
            r2 = 45
            int r2 = r2 / 0
        L2d:
            return
        L2e:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Mobile Keys SDK already initialized"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.MobileKeysApi.assertNotInitialized():void");
    }

    public static DeviceEligibility checkEligibility(Context context) throws UnsupportedOperationException, DeviceEligibilityException {
        int i2 = h + 81;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            return com.assaabloy.mobilekeys.api.internal.b.b.d(context);
        }
        com.assaabloy.mobilekeys.api.internal.b.b.d(context);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0c0b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0d41  */
    /* JADX WARN: Code duplicated, block: B:129:0x0d59  */
    /* JADX WARN: Code duplicated, block: B:133:0x0ded  */
    /* JADX WARN: Code duplicated, block: B:135:0x0df6  */
    /* JADX WARN: Code duplicated, block: B:140:0x0e58  */
    /* JADX WARN: Code duplicated, block: B:141:0x0e98  */
    /* JADX WARN: Code duplicated, block: B:87:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:91:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:92:0x0aad  */
    /* JADX WARN: Code duplicated, block: B:97:0x0ad4  */
    /* JADX WARN: Code duplicated, block: B:98:0x0b10  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v292, types: [com.assaabloy.mobilekeys.api.MobileKeys, com.assaabloy.mobilekeys.api.secureelement.SecureElementListener, java.lang.Object] */
    private MobileKeys createMobileKeys() throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        char c2;
        Object[] objArr3;
        int i2;
        Object[] objArr4;
        int i3;
        Object[] objArr5;
        Object objE;
        Object objE2;
        Context applicationContext;
        Object[] objArr6;
        Object objE3;
        Object objE4;
        Object[] objArr7;
        int i4;
        Object[] objArr8;
        Object[] objArr9;
        char c3;
        char c4;
        Object[] objArr10 = new Object[1];
        f("\u0006\f\u000f\u0001\u000b\ufffe\b\u0000\f\t￠\n\u0002\u0011\u0010\u0016\ufff0ￋ\u0010\fￋ\u0001", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 23, true, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 5, 262 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr10);
        String str = (String) objArr10[0];
        Object[] objArr11 = new Object[1];
        f("\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�\ufffe\f\t\ufffa", 15 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), true, 2 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 267, objArr11);
        String str2 = (String) objArr11[0];
        Object[] objArr12 = new Object[1];
        f("\uffff\u0014\uffffￌ\n\uffff\f\u0005ￌ\ufff1\u0017\u0011\u0012\u0003\u000b\b", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 15, false, 15 - View.resolveSizeAndState(0, 0, 0), 261 - ExpandableListView.getPackedPositionGroup(0L), objArr12);
        String str3 = (String) objArr12[0];
        Object[] objArr13 = new Object[1];
        f("\r\u0002\uffdd\t\ufffe\uffff\u0003\ufffe\uffff\b\u000e\u0003\u000e\u0013￢\ufffb", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 17, false, 5 - ExpandableListView.getPackedPositionChild(0L), 266 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr13);
        String str4 = (String) objArr13[0];
        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
        if (objE5 == null) {
            int doubleTapTimeout = 1217 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
            int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 19;
            char cAxisFromString = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1);
            byte b2 = (byte) 0;
            Object[] objArr14 = new Object[1];
            k((byte) 8, b2, b2, objArr14);
            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(doubleTapTimeout, packedPositionType, cAxisFromString, 1663354293, false, (String) objArr14[0], null);
        }
        long j2 = ((Field) objE5).getLong(null);
        Class cls = Integer.TYPE;
        char c5 = '\b';
        if (j2 == -1 || j2 + 1999 < ((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue()) {
            try {
                Object[] objArr15 = {Integer.valueOf(((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue()), 0, -1403341213};
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE6 == null) {
                    int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 1217;
                    int defaultSize = 19 - View.getDefaultSize(0, 0);
                    char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    byte b3 = (byte) 0;
                    Object[] objArr16 = new Object[1];
                    k((byte) 7, b3, b3, objArr16);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, defaultSize, minimumFlingVelocity, -1463968880, false, (String) objArr16[0], new Class[]{cls, cls, cls});
                }
                objArr = (Object[]) ((Method) objE6).invoke(null, objArr15);
                Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE7 == null) {
                    int iBlue = Color.blue(0) + 1217;
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                    char doubleTapTimeout2 = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    byte length = (byte) $$a.length;
                    byte b4 = (byte) (length - 4);
                    Object[] objArr17 = new Object[1];
                    k(length, b4, b4, objArr17);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, iIndexOf, doubleTapTimeout2, 1662870441, false, (String) objArr17[0], null);
                }
                ((Field) objE7).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                    Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE8 == null) {
                        int iRed = 1217 - Color.red(0);
                        int gidForName = 18 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                        char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        byte b5 = (byte) 0;
                        Object[] objArr18 = new Object[1];
                        k((byte) 8, b5, b5, objArr18);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iRed, gidForName, keyRepeatTimeout, 1663354293, false, (String) objArr18[0], null);
                    }
                    ((Field) objE8).set(null, lValueOf);
                    c5 = '\b';
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            h = (i + 83) % 128;
            Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE9 == null) {
                int i5 = (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 1216;
                int pressedStateDuration = 19 - (ViewConfiguration.getPressedStateDuration() >> 16);
                char cRed = (char) Color.red(0);
                byte length2 = (byte) $$a.length;
                c3 = 0;
                byte b10 = (byte) (length2 - 4);
                c4 = 3;
                Object[] objArr19 = new Object[1];
                k(length2, b10, b10, objArr19);
                objE9 = com.assaabloy.mobilekeys.api.internal.e.a(i5, pressedStateDuration, cRed, 1662870441, false, (String) objArr19[0], null);
            } else {
                c3 = 0;
                c4 = 3;
            }
            Object[] objArr20 = (Object[]) ((Field) objE9).get(null);
            objArr = new Object[10];
            int[] iArr = new int[1];
            objArr[4] = iArr;
            int[] iArr2 = new int[1];
            objArr[8] = iArr2;
            objArr[9] = new int[1];
            int i10 = ((int[]) objArr20[4])[c3];
            int i11 = ((int[]) objArr20[8])[c3];
            String str5 = (String) objArr20[r12];
            String str6 = (String) objArr20[c4];
            String str7 = (String) objArr20[7];
            String str8 = (String) objArr20[1];
            String str9 = (String) objArr20[c3];
            String str10 = (String) objArr20[6];
            String str11 = (String) objArr20[r6];
            iArr[c3] = i10;
            iArr2[c3] = i11;
            objArr[r12] = str5;
            objArr[c4] = str6;
            objArr[7] = str7;
            objArr[1] = str8;
            objArr[c3] = str9;
            objArr[6] = str10;
            objArr[r6] = str11;
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i12 = 856572002 + (((~((-932707834) | elapsedCpuTime)) | 881241456 | (~(55661193 | elapsedCpuTime))) * (-754));
            int i13 = ~((-881241457) | elapsedCpuTime);
            int i14 = ~elapsedCpuTime;
            int i15 = ((i12 + ((i13 | (~(936902649 | i14))) * (-754))) + ((i14 | (-932707834)) * 754)) - 1403341213;
            int i16 = (i15 << 13) ^ i15;
            int i17 = i16 ^ (i16 >>> 17);
            ((int[]) objArr[9])[c3] = i17 ^ (i17 << 5);
        }
        int i18 = ((int[]) objArr[c5])[0];
        int i19 = ((int[]) objArr[4])[0];
        if (i19 == i18) {
            i = (h + 19) % 128;
            objArr2 = new Object[]{str, str, str, str, new int[]{i}, str, str, str, new int[]{i}, new int[1]};
            int i20 = ((int[]) objArr[9])[0];
            int i21 = ((int[]) objArr[4])[0];
            int i22 = ((int[]) objArr[8])[0];
            String str12 = (String) objArr[r12];
            String str13 = (String) objArr[3];
            String str14 = (String) objArr[7];
            String str15 = (String) objArr[1];
            String str16 = (String) objArr[0];
            String str17 = (String) objArr[6];
            String str18 = (String) objArr[r6];
            int i23 = ~System.identityHashCode(this);
            int i24 = i20 + (-482905326) + (((~(i23 | (-2140803))) | (~((-851706881) | i23))) * (-184)) + ((67260672 | (~((-918967553) | i23)) | (~((-69401475) | i23))) * 184) + 1980212592;
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr2[9])[0] = i26 ^ (i26 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr[r12]);
            arrayList.add((String) objArr[3]);
            arrayList.add((String) objArr[7]);
            arrayList.add((String) objArr[1]);
            arrayList.add((String) objArr[0]);
            arrayList.add((String) objArr[6]);
            arrayList.add((String) objArr[r6]);
            Toast.makeText((Context) null, i19 / (((i19 - 1) * i19) % 2), 0).show();
            Object[] objArr21 = {str, str, str, str, new int[]{i}, str, str, str, new int[]{i}, new int[1]};
            int i27 = ((int[]) objArr[9])[0];
            int i28 = ((int[]) objArr[4])[0];
            int i29 = ((int[]) objArr[8])[0];
            String str19 = (String) objArr[r12];
            String str20 = (String) objArr[3];
            String str21 = (String) objArr[7];
            String str22 = (String) objArr[1];
            String str23 = (String) objArr[0];
            String str24 = (String) objArr[6];
            String str25 = (String) objArr[r6];
            int iNextInt = new Random().nextInt();
            int i30 = ~iNextInt;
            int i31 = i27 + (-1791002462) + (((~((-49418373) | i30)) | (~((-352586843) | iNextInt)) | (~((-536945441) | iNextInt))) * 765) + ((49418372 | (~((-402005215) | i30))) * 1530) + (((~(iNextInt | (-402005215))) | (~(i30 | (-536945441)))) * 765);
            int i32 = (i31 << 13) ^ i31;
            int i33 = i32 ^ (i32 >>> 17);
            ((int[]) objArr21[9])[0] = i33 ^ (i33 << 5);
            objArr2 = objArr21;
        }
        Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE10 == null) {
            int doubleTapTimeout3 = 1105 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
            int i34 = 18 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            char capsMode = (char) (3186 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
            byte b11 = (byte) 0;
            Object[] objArr22 = new Object[1];
            k((byte) 8, b11, b11, objArr22);
            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(doubleTapTimeout3, i34, capsMode, -335408735, false, (String) objArr22[0], null);
        }
        long j3 = ((Field) objE10).getLong(null);
        if (j3 == -1 || j3 + 2014 < ((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue()) {
            c2 = 143;
            Object[] objArr23 = new Object[1];
            f("\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013", (ViewConfiguration.getTouchSlop() >> 8) + 26, true, KeyEvent.normalizeMetaState(0) + 16, 262 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr23);
            Class<?> cls2 = Class.forName((String) objArr23[0]);
            Object[] objArr24 = new Object[1];
            f("ￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b\ufffb\u0004\n", KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 18, false, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 12, Color.red(0) + 269, objArr24);
            Context applicationContext2 = (Context) cls2.getMethod((String) objArr24[0], null).invoke(null, null);
            if (applicationContext2 != null) {
                applicationContext2 = ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext();
            }
            try {
                Object[] objArr25 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue()), 0, -1488842738};
                byte[] bArr = $$d;
                byte b12 = bArr[143];
                byte b13 = (byte) (-bArr[64]);
                Object[] objArr26 = new Object[1];
                l(b12, b13, (short) (b13 | 132), objArr26);
                Class<?> cls3 = Class.forName((String) objArr26[0]);
                Object[] objArr27 = new Object[1];
                l(bArr[0], bArr[83], bArr[61], objArr27);
                String str26 = (String) objArr27[0];
                Object[] objArr28 = new Object[1];
                m(null, 126 - ImageFormat.getBitsPerPixel(0), null, "\u0089\u008c\u008a\u0089\u0082\u0085\u008b\u0087\u0089\u0082\u008a\u0089\u0082\u0085\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr28);
                objArr3 = (Object[]) cls3.getMethod(str26, Class.forName((String) objArr28[0]), cls, cls, cls).invoke(null, objArr25);
                if (applicationContext2 != null) {
                    i = (h + 47) % 128;
                    Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE11 == null) {
                        int i35 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                        int iIndexOf2 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                        char c10 = (char) (3187 - (ViewConfiguration.getZoomControlsTimeout() > r10 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r10 ? 0 : -1)));
                        byte b14 = (byte) 5;
                        byte b15 = (byte) (b14 - 5);
                        Object[] objArr29 = new Object[1];
                        k(b14, b15, b15, objArr29);
                        objE11 = com.assaabloy.mobilekeys.api.internal.e.a(i35, iIndexOf2, c10, -319531486, false, (String) objArr29[0], null);
                    }
                    ((Field) objE11).set(null, objArr3);
                    try {
                        Long lValueOf2 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                        Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE12 == null) {
                            int iAxisFromString = 1104 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                            int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 18;
                            char offsetAfter = (char) (3186 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0));
                            byte b16 = (byte) 0;
                            Object[] objArr30 = new Object[1];
                            k((byte) 8, b16, b16, objArr30);
                            objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iAxisFromString, jumpTapTimeout, offsetAfter, -335408735, false, (String) objArr30[0], null);
                        }
                        ((Field) objE12).set(null, lValueOf2);
                    } catch (Exception unused2) {
                        throw new RuntimeException();
                    }
                } else {
                    objArr2 = objArr2;
                }
                i2 = 1;
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th3;
            }
        } else {
            Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
            if (objE13 == null) {
                int iAlpha = 1105 - Color.alpha(0);
                int trimmedLength = 18 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                char c11 = (char) (3187 - (SystemClock.elapsedRealtime() > r10 ? 1 : (SystemClock.elapsedRealtime() == r10 ? 0 : -1)));
                byte b17 = (byte) 5;
                byte b18 = (byte) (b17 - 5);
                c2 = 143;
                Object[] objArr31 = new Object[1];
                k(b17, b18, b18, objArr31);
                objE13 = com.assaabloy.mobilekeys.api.internal.e.a(iAlpha, trimmedLength, c11, -319531486, false, (String) objArr31[0], null);
            } else {
                c2 = 143;
            }
            Object[] objArr32 = (Object[]) ((Field) objE13).get(null);
            objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i36 = ((int[]) objArr32[0])[0];
            int i37 = ((int[]) objArr32[1])[0];
            String str27 = (String) objArr32[r6];
            int i38 = ~Process.myTid();
            int i39 = (-27574076) + (((~(i38 | 939427565)) | (~((-52330561) | i38))) * (-184)) + ((807405225 | (~((-859735786) | i38)) | (~(132022340 | i38))) * 184) + 1027738742;
            int i40 = (i39 << 13) ^ i39;
            int i41 = i40 ^ (i40 >>> 17);
            ((int[]) objArr3[3])[0] = i41 ^ (i41 << 5);
            objArr2 = objArr2;
            i2 = 1;
        }
        int i42 = ((int[]) objArr3[i2])[0];
        int i43 = ((int[]) objArr3[0])[0];
        if (i43 == i42) {
            objArr4 = new Object[4];
            int[] iArr3 = new int[i2];
            objArr4[0] = iArr3;
            int[] iArr4 = new int[i2];
            objArr4[i2] = iArr4;
            objArr4[3] = new int[i2];
            int i44 = ((int[]) objArr3[3])[0];
            int i45 = ((int[]) objArr3[0])[0];
            int i46 = ((int[]) objArr3[i2])[0];
            String str28 = (String) objArr3[r6];
            iArr3[0] = i45;
            iArr4[0] = i46;
            objArr4[r6] = str28;
            int iIdentityHashCode = System.identityHashCode(this);
            int i47 = i44 + ((~((~iIdentityHashCode) | 1073291261)) * 130) + 2057828592 + (((~(iIdentityHashCode | 1073291261)) | 5836888) * 130);
            int i48 = (i47 << 13) ^ i47;
            int i49 = i48 ^ (i48 >>> 17);
            ((int[]) objArr4[3])[0] = i49 ^ (i49 << 5);
            i3 = 0;
        } else {
            int[] iArr5 = new int[i43];
            int i50 = i43 - 1;
            iArr5[i50] = 1;
            Toast.makeText((Context) null, iArr5[((i43 * i50) % 2) - 1], 1).show();
            objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i51 = ((int[]) objArr3[3])[0];
            int i52 = ((int[]) objArr3[0])[0];
            int i53 = ((int[]) objArr3[1])[0];
            String str29 = (String) objArr3[r6];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i54 = i51 + (-2096620248) + (((~((-137501209) | iIdentityHashCode2)) | 1179672) * (-140)) + ((~((-136321537) | iIdentityHashCode2)) * 70) + (((~(iIdentityHashCode2 | 865214653)) | (-1000356518)) * 70);
            int i55 = (i54 << 13) ^ i54;
            int i56 = i55 ^ (i55 >>> 17);
            i3 = 0;
            ((int[]) objArr4[3])[0] = i56 ^ (i56 << 5);
        }
        Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE14 == null) {
            int iBlue2 = 1105 - Color.blue(i3);
            int size = 18 - View.MeasureSpec.getSize(i3);
            char offsetBefore = (char) (3186 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i3));
            byte b19 = (byte) i3;
            Object[] objArr33 = new Object[1];
            k((byte) 6, b19, b19, objArr33);
            objE14 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue2, size, offsetBefore, -320442717, false, (String) objArr33[i3], null);
        }
        long j4 = ((Field) objE14).getLong(null);
        char c12 = 11;
        if (j4 != -1) {
            i = (h + 11) % 128;
            if (j4 + 2026 >= ((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue()) {
                Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE15 == null) {
                    int touchSlop = 1105 - (ViewConfiguration.getTouchSlop() >> 8);
                    int iAlpha2 = 18 - Color.alpha(0);
                    char absoluteGravity = (char) (3186 - Gravity.getAbsoluteGravity(0, 0));
                    byte b20 = (byte) 0;
                    byte b21 = b20;
                    Object[] objArr34 = new Object[1];
                    k(b20, b21, b21, objArr34);
                    objE15 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop, iAlpha2, absoluteGravity, -323822119, false, (String) objArr34[0], null);
                }
                Object[] objArr35 = (Object[]) ((Field) objE15).get(null);
                objArr5 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i57 = ((int[]) objArr35[0])[0];
                int i58 = ((int[]) objArr35[1])[0];
                String str30 = (String) objArr35[r6];
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                int i59 = (((1792722578 + ((~((-16892945) | iMaxMemory)) * 623)) + (((~iMaxMemory) | 308150786) * (-623))) + (((~(iMaxMemory | 509485643)) | ((~((-218227802) | iMaxMemory)) | 16892944)) * 623)) - 387028007;
                int i60 = (i59 << 13) ^ i59;
                int i61 = i60 ^ (i60 >>> 17);
                ((int[]) objArr5[3])[0] = i61 ^ (i61 << 5);
                objArr4 = objArr4;
                c12 = 11;
            } else {
                Object[] objArr36 = {Integer.valueOf(((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue()), -387028007};
                byte[] bArr2 = $$d;
                byte b22 = (byte) 52;
                Object[] objArr37 = new Object[1];
                l(bArr2[c2], b22, (short) (b22 | 130), objArr37);
                Class<?> cls4 = Class.forName((String) objArr37[0]);
                byte b23 = bArr2[r15];
                byte b24 = bArr2[83];
                Object[] objArr38 = new Object[1];
                l(b23, b24, (short) (b24 | 98), objArr38);
                objArr5 = (Object[]) cls4.getMethod((String) objArr38[0], cls, cls).invoke(null, objArr36);
                objE = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE == null) {
                    int capsMode2 = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                    int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 18;
                    char c13 = (char) (3186 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)));
                    byte b25 = (byte) 0;
                    byte b26 = b25;
                    Object[] objArr39 = new Object[1];
                    k(b25, b26, b26, objArr39);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(capsMode2, scrollBarFadeDuration, c13, -323822119, false, (String) objArr39[0], null);
                }
                ((Field) objE).set(null, objArr5);
                try {
                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE2 == null) {
                        int jumpTapTimeout2 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                        int edgeSlop = 18 - (ViewConfiguration.getEdgeSlop() >> 16);
                        char cAlpha = (char) (3186 - Color.alpha(0));
                        byte b27 = (byte) 0;
                        Object[] objArr40 = new Object[1];
                        k((byte) 6, b27, b27, objArr40);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout2, edgeSlop, cAlpha, -320442717, false, (String) objArr40[0], null);
                    }
                    ((Field) objE2).set(null, lValueOf3);
                } catch (Exception unused3) {
                    throw new RuntimeException();
                }
            }
        } else {
            Object[] objArr310 = {Integer.valueOf(((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue()), -387028007};
            byte[] bArr3 = $$d;
            byte b28 = (byte) 52;
            Object[] objArr311 = new Object[1];
            l(bArr3[c2], b28, (short) (b28 | 130), objArr311);
            Class<?> cls5 = Class.forName((String) objArr311[0]);
            byte b29 = bArr3[r15];
            byte b210 = bArr3[83];
            Object[] objArr312 = new Object[1];
            l(b29, b210, (short) (b210 | 98), objArr312);
            objArr5 = (Object[]) cls5.getMethod((String) objArr312[0], cls, cls).invoke(null, objArr310);
            objE = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE == null) {
                int capsMode3 = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                int scrollBarFadeDuration2 = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 18;
                char c14 = (char) (3186 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)));
                byte b211 = (byte) 0;
                byte b212 = b211;
                Object[] objArr313 = new Object[1];
                k(b211, b212, b212, objArr313);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(capsMode3, scrollBarFadeDuration2, c14, -323822119, false, (String) objArr313[0], null);
            }
            ((Field) objE).set(null, objArr5);
            Long lValueOf4 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE2 == null) {
                int jumpTapTimeout3 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                int edgeSlop2 = 18 - (ViewConfiguration.getEdgeSlop() >> 16);
                char cAlpha2 = (char) (3186 - Color.alpha(0));
                byte b213 = (byte) 0;
                Object[] objArr41 = new Object[1];
                k((byte) 6, b213, b213, objArr41);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout3, edgeSlop2, cAlpha2, -320442717, false, (String) objArr41[0], null);
            }
            ((Field) objE2).set(null, lValueOf4);
        }
        int i62 = ((int[]) objArr5[1])[0];
        int i63 = ((int[]) objArr5[0])[0];
        if (i63 != i62) {
            new ArrayList().add((String) objArr5[2]);
            throw new RuntimeException(String.valueOf(i63));
        }
        Object[] objArr42 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i64 = ((int[]) objArr5[3])[0];
        int i65 = ((int[]) objArr5[0])[0];
        int i66 = ((int[]) objArr5[1])[0];
        String str31 = (String) objArr5[2];
        int iIdentityHashCode3 = System.identityHashCode(this);
        int i67 = i64 + 1264575368 + ((~((~iIdentityHashCode3) | (-17768449))) * 433) + (((~((-374395749) | iIdentityHashCode3)) | (-353317697)) * (-433)) + (((~(iIdentityHashCode3 | (-353317697))) | (-392164197)) * 433);
        int i68 = (i67 << 13) ^ i67;
        int i69 = i68 ^ (i68 >>> 17);
        ((int[]) objArr42[3])[0] = i69 ^ (i69 << 5);
        Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE16 == null) {
            int gidForName2 = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1106;
            int iRed2 = 18 - Color.red(0);
            char scrollDefaultDelay = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
            byte b30 = (byte) 0;
            Object[] objArr43 = new Object[1];
            k((byte) 7, b30, b30, objArr43);
            objE16 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName2, iRed2, scrollDefaultDelay, -334464736, false, (String) objArr43[0], null);
        }
        long j5 = ((Field) objE16).getLong(null);
        if (j5 != -1) {
            int i70 = h + 41;
            i = i70 % 128;
            if (i70 % 2 != 0 ? j5 + 1942 < ((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue() : j5 * 1942 < ((Long) Class.forName(str).getDeclaredMethod(str2, new Class[1]).invoke(null, new Object[1])).longValue()) {
                Object[] objArr44 = new Object[1];
                f("\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013", Color.green(0) + 26, true, Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 17, (SystemClock.elapsedRealtimeNanos() > r10 ? 1 : (SystemClock.elapsedRealtimeNanos() == r10 ? 0 : -1)) + 261, objArr44);
                Class<?> cls6 = Class.forName((String) objArr44[0]);
                Object[] objArr45 = new Object[1];
                f("ￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b\ufffb\u0004\n", View.getDefaultSize(0, 0) + 18, false, Drawable.resolveOpacity(0, 0) + 11, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 270, objArr45);
                applicationContext = (Context) cls6.getMethod((String) objArr45[0], null).invoke(null, null);
                if (applicationContext != null) {
                    i = (h + 101) % 128;
                    if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                }
                Object[] objArr46 = {applicationContext, Integer.valueOf(((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue()), -1596441837};
                byte[] bArr4 = $$d;
                byte b31 = bArr4[c2];
                byte b32 = (byte) (b31 | 40);
                Object[] objArr47 = new Object[1];
                l(b31, b32, (short) (b32 | SeosApduFactory.INS_RESPONSE), objArr47);
                Class<?> cls7 = Class.forName((String) objArr47[0]);
                byte b33 = bArr4[83];
                byte b34 = b33;
                Object[] objArr48 = new Object[1];
                l(b33, b34, (short) (b34 | 276), objArr48);
                String str32 = (String) objArr48[0];
                Object[] objArr49 = new Object[1];
                m(null, 126 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), null, "\u0089\u008c\u008a\u0089\u0082\u0085\u008b\u0087\u0089\u0082\u008a\u0089\u0082\u0085\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr49);
                objArr6 = (Object[]) cls7.getMethod(str32, Class.forName((String) objArr49[0]), cls, cls).invoke(null, objArr46);
                if (applicationContext != null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE3 == null) {
                        int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                        int iIndexOf4 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                        char c15 = (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 3186);
                        byte length3 = (byte) $$a.length;
                        byte b35 = (byte) (length3 - 4);
                        Object[] objArr50 = new Object[1];
                        k(length3, b35, b35, objArr50);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf3, iIndexOf4, c15, -319111259, false, (String) objArr50[0], null);
                    }
                    ((Field) objE3).set(null, objArr6);
                    try {
                        Long lValueOf5 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                        if (objE4 == null) {
                            int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1105;
                            int scrollBarFadeDuration3 = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 18;
                            char maximumFlingVelocity = (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 3186);
                            byte b36 = (byte) 0;
                            Object[] objArr51 = new Object[1];
                            k((byte) 7, b36, b36, objArr51);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop, scrollBarFadeDuration3, maximumFlingVelocity, -334464736, false, (String) objArr51[0], null);
                        }
                        ((Field) objE4).set(null, lValueOf5);
                    } catch (Exception unused4) {
                        throw new RuntimeException();
                    }
                }
            } else {
                Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE17 == null) {
                    int iIndexOf5 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                    int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 18;
                    char cResolveSize = (char) (3186 - View.resolveSize(0, 0));
                    byte length4 = (byte) $$a.length;
                    byte b37 = (byte) (length4 - 4);
                    Object[] objArr52 = new Object[1];
                    k(length4, b37, b37, objArr52);
                    objE17 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf5, iResolveSizeAndState, cResolveSize, -319111259, false, (String) objArr52[0], null);
                }
                Object[] objArr53 = (Object[]) ((Field) objE17).get(null);
                objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i71 = ((int[]) objArr53[0])[0];
                int i72 = ((int[]) objArr53[1])[0];
                String str33 = (String) objArr53[2];
                int iMyUid = Process.myUid();
                int i73 = (((-1709935380) + (((~((~iMyUid) | (-601982117))) | 56655872) * 446)) + (((~(iMyUid | (-545326245))) | 69075456) * 446)) - 2097726701;
                int i74 = (i73 << 13) ^ i73;
                int i75 = i74 ^ (i74 >>> 17);
                ((int[]) objArr6[3])[0] = i75 ^ (i75 << 5);
            }
            objArr42 = objArr42;
        } else {
            Object[] objArr410 = new Object[1];
            f("\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013", Color.green(0) + 26, true, Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 17, (SystemClock.elapsedRealtimeNanos() > r10 ? 1 : (SystemClock.elapsedRealtimeNanos() == r10 ? 0 : -1)) + 261, objArr410);
            Class<?> cls8 = Class.forName((String) objArr410[0]);
            Object[] objArr411 = new Object[1];
            f("ￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b\ufffb\u0004\n", View.getDefaultSize(0, 0) + 18, false, Drawable.resolveOpacity(0, 0) + 11, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 270, objArr411);
            applicationContext = (Context) cls8.getMethod((String) objArr411[0], null).invoke(null, null);
            if (applicationContext != null) {
                i = (h + 101) % 128;
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            Object[] objArr412 = {applicationContext, Integer.valueOf(((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue()), -1596441837};
            byte[] bArr5 = $$d;
            byte b38 = bArr5[c2];
            byte b39 = (byte) (b38 | 40);
            Object[] objArr413 = new Object[1];
            l(b38, b39, (short) (b39 | SeosApduFactory.INS_RESPONSE), objArr413);
            Class<?> cls9 = Class.forName((String) objArr413[0]);
            byte b310 = bArr5[83];
            byte b311 = b310;
            Object[] objArr414 = new Object[1];
            l(b310, b311, (short) (b311 | 276), objArr414);
            String str34 = (String) objArr414[0];
            Object[] objArr415 = new Object[1];
            m(null, 126 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), null, "\u0089\u008c\u008a\u0089\u0082\u0085\u008b\u0087\u0089\u0082\u008a\u0089\u0082\u0085\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr415);
            objArr6 = (Object[]) cls9.getMethod(str34, Class.forName((String) objArr415[0]), cls, cls).invoke(null, objArr412);
            if (applicationContext != null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE3 == null) {
                    int iIndexOf6 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                    int iIndexOf7 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    char c16 = (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 3186);
                    byte length5 = (byte) $$a.length;
                    byte b312 = (byte) (length5 - 4);
                    Object[] objArr54 = new Object[1];
                    k(length5, b312, b312, objArr54);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf6, iIndexOf7, c16, -319111259, false, (String) objArr54[0], null);
                }
                ((Field) objE3).set(null, objArr6);
                Long lValueOf6 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                if (objE4 == null) {
                    int windowTouchSlop2 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1105;
                    int scrollBarFadeDuration4 = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 18;
                    char maximumFlingVelocity2 = (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 3186);
                    byte b313 = (byte) 0;
                    Object[] objArr55 = new Object[1];
                    k((byte) 7, b313, b313, objArr55);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop2, scrollBarFadeDuration4, maximumFlingVelocity2, -334464736, false, (String) objArr55[0], null);
                }
                ((Field) objE4).set(null, lValueOf6);
            } else {
                objArr42 = objArr42;
            }
        }
        int i76 = ((int[]) objArr6[1])[0];
        int i77 = ((int[]) objArr6[0])[0];
        if (i77 == i76) {
            h = (i + 23) % 128;
            objArr7 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i78 = ((int[]) objArr6[3])[0];
            int i79 = ((int[]) objArr6[0])[0];
            int i80 = ((int[]) objArr6[1])[0];
            String str35 = (String) objArr6[2];
            int i81 = (int) Runtime.getRuntime().totalMemory();
            int i82 = ~i81;
            int i83 = i78 + (-558532984) + (((~((-605233607) | i82)) | (~((-122479839) | i81))) * 210) + (((~(i81 | (-538116353))) | (~(i82 | (-55362585)))) * 210);
            int i84 = (i83 << 13) ^ i83;
            int i85 = i84 ^ (i84 >>> 17);
            i4 = 0;
            ((int[]) objArr7[3])[0] = i85 ^ (i85 << 5);
        } else {
            Toast.makeText((Context) null, i77 / (((i77 - 1) * i77) % 2), 0).show();
            objArr7 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i86 = ((int[]) objArr6[3])[0];
            int i87 = ((int[]) objArr6[0])[0];
            int i88 = ((int[]) objArr6[1])[0];
            String str36 = (String) objArr6[2];
            int iMyPid = Process.myPid();
            int i89 = i86 + ((((-695383012) + (((~iMyPid) | (-320861525)) * 1444)) + (((~(iMyPid | 490133676)) | ((~(237579768 | iMyPid)) | (-524287485))) * (-1444))) - 266213656);
            int i90 = (i89 << 13) ^ i89;
            int i91 = i90 ^ (i90 >>> 17);
            i4 = 0;
            ((int[]) objArr7[3])[0] = i91 ^ (i91 << 5);
        }
        Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE18 == null) {
            int iCombineMeasuredStates = View.combineMeasuredStates(i4, i4) + 1293;
            int maximumFlingVelocity3 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19;
            char cMyPid = (char) (Process.myPid() >> 22);
            byte length6 = (byte) $$a.length;
            byte b40 = (byte) (length6 - 4);
            Object[] objArr56 = new Object[1];
            k(length6, b40, b40, objArr56);
            objE18 = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates, maximumFlingVelocity3, cMyPid, 844058451, false, (String) objArr56[0], null);
        }
        long j10 = ((Field) objE18).getLong(null);
        if (j10 == -1 || j10 + 1898 < ((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue()) {
            Object[] objArr57 = {Integer.valueOf(((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue()), -336212549};
            Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
            if (objE19 == null) {
                int jumpTapTimeout4 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1293;
                int i92 = 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                byte b41 = (byte) 0;
                Object[] objArr58 = new Object[1];
                k((byte) 7, b41, b41, objArr58);
                objE19 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout4, i92, cResolveSizeAndState, -753260241, false, (String) objArr58[0], new Class[]{cls, cls});
            }
            Object[] objArr59 = (Object[]) ((Method) objE19).invoke(null, objArr57);
            Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE20 == null) {
                int iMyTid = 1293 - (Process.myTid() >> 22);
                int iIndexOf8 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 20;
                char c17 = (char) ((SystemClock.elapsedRealtime() > r10 ? 1 : (SystemClock.elapsedRealtime() == r10 ? 0 : -1)) - 1);
                byte b42 = (byte) 0;
                Object[] objArr60 = new Object[1];
                k((byte) 8, b42, b42, objArr60);
                objE20 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid, iIndexOf8, c17, 899096927, false, (String) objArr60[0], null);
            }
            ((Field) objE20).set(null, objArr59);
            try {
                Long lValueOf7 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE21 == null) {
                    int iBlue3 = 1293 - Color.blue(0);
                    int iIndexOf9 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 20;
                    char c18 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                    byte length7 = (byte) $$a.length;
                    byte b43 = (byte) (length7 - 4);
                    Object[] objArr61 = new Object[1];
                    k(length7, b43, b43, objArr61);
                    objE21 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue3, iIndexOf9, c18, 844058451, false, (String) objArr61[0], null);
                }
                ((Field) objE21).set(null, lValueOf7);
                objArr8 = objArr59;
            } catch (Exception unused5) {
                throw new RuntimeException();
            }
        } else {
            i = (h + 67) % 128;
            Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE22 == null) {
                int touchSlop2 = (ViewConfiguration.getTouchSlop() >> 8) + 1293;
                int maxKeyCode2 = (KeyEvent.getMaxKeyCode() >> 16) + 19;
                char scrollBarFadeDuration5 = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                byte b44 = (byte) 0;
                Object[] objArr62 = new Object[1];
                k((byte) 8, b44, b44, objArr62);
                objE22 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop2, maxKeyCode2, scrollBarFadeDuration5, 899096927, false, (String) objArr62[0], null);
            }
            Object[] objArr63 = (Object[]) ((Field) objE22).get(null);
            objArr8 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
            int i93 = ((int[]) objArr63[0])[0];
            int i94 = ((int[]) objArr63[1])[0];
            int iIdentityHashCode4 = System.identityHashCode(this);
            int i95 = ~iIdentityHashCode4;
            int i96 = (((1336518028 + (((~(341684050 | i95)) | 589320365) * 168)) + ((~((-589320366) | iIdentityHashCode4)) * 168)) + (((~(iIdentityHashCode4 | 931004415)) | ((~(i95 | (-925203392))) | 335883026)) * 168)) - 336212549;
            int i97 = (i96 << 13) ^ i96;
            int i98 = i97 ^ (i97 >>> 17);
            ((int[]) objArr8[2])[0] = i98 ^ (i98 << 5);
        }
        int i99 = ((int[]) objArr8[1])[0];
        int i100 = ((int[]) objArr8[0])[0];
        if (i100 == i99) {
            i = (h + 125) % 128;
            objArr9 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
            int i101 = ((int[]) objArr8[2])[0];
            int i102 = ((int[]) objArr8[0])[0];
            int i103 = ((int[]) objArr8[1])[0];
            int iIdentityHashCode5 = System.identityHashCode(this);
            int i104 = i101 + ((~(iIdentityHashCode5 | (-425221039))) * 420) + 1226622736 + (((~((~iIdentityHashCode5) | (-425221039))) | 606085137) * 420);
            int i105 = (i104 << 13) ^ i104;
            int i106 = i105 ^ (i105 >>> 17);
            ((int[]) objArr9[2])[0] = i106 ^ (i106 << 5);
        } else {
            Toast.makeText((Context) null, i100 / (((i100 - 1) * i100) % 2), 0).show();
            objArr9 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
            int i107 = ((int[]) objArr8[2])[0];
            int i108 = ((int[]) objArr8[0])[0];
            int i109 = ((int[]) objArr8[1])[0];
            int iMyPid2 = Process.myPid();
            int i110 = ~iMyPid2;
            int i111 = (~((-422280475) | i110)) | 270741512 | (~(161238866 | i110));
            int i112 = i107 + (-20754596) + (((~(iMyPid2 | (-9699905))) | i111) * 590) + (i111 * (-1180)) + (((~((-161238867) | i110)) | (~(i110 | 422280474))) * 590);
            int i113 = (i112 << 13) ^ i112;
            int i114 = i113 ^ (i113 >>> 17);
            ((int[]) objArr9[2])[0] = i114 ^ (i114 << 5);
            i = (h + 77) % 128;
        }
        this.dGHelper.d();
        assertInitialized();
        h hVar = this.apiConfiguration.environment() != null ? new h(this.apiConfiguration.environment()) : new h();
        com.assaabloy.mobilekeys.api.internal.statistics.h hVarCreateEventManager = createEventManager(hVar);
        com.assaabloy.mobilekeys.api.internal.j.b bVar = new com.assaabloy.mobilekeys.api.internal.j.b(this.context, hVarCreateEventManager, this.deviceHelper);
        this.migrateTaskFactory = bVar;
        Object[] objArr64 = objArr7;
        new com.assaabloy.mobilekeys.api.internal.q.e.e(CollectionsKt.listOf(new com.assaabloy.mobilekeys.api.internal.q.e.d[]{new i(bVar.c), new j(bVar.c), new x(bVar.c), new com.assaabloy.mobilekeys.api.internal.b.i(bVar.c, bVar.d), new com.assaabloy.mobilekeys.api.internal.q.h(bVar.c, bVar.d), new w(bVar.c, bVar.d, bVar.b), new k(bVar.c)}), bVar.d, null, bVar.b).d();
        c cVarE = com.assaabloy.mobilekeys.api.internal.o.d.e(this.context, this.apiConfiguration.isUseKeyStore(), hVarCreateEventManager);
        cVarE.c(this.apiConfiguration.getCsrAttributes());
        int i115 = ((int[]) objArr2[9])[0];
        int i116 = i115 * i115;
        int i117 = -(675040648 * i115);
        int i118 = (i116 & i117) + (i116 | i117);
        int i119 = -(i115 * 2116969324);
        int i120 = (i118 & i119) + (i119 | i118);
        int i121 = (i120 & (-585623004)) + ((-585623004) | i120);
        int i122 = ((i121 >> 25) - 255) / 128;
        int i123 = (i122 ^ 1) + ((i122 & 1) << 1);
        int i124 = (i121 ^ i123) + ((i123 & i121) << 1);
        int i125 = i121 >> 27;
        int i126 = ((i125 ^ (-63)) + ((i125 & (-63)) << 1)) / 32;
        int i127 = (-(i124 ^ (((i126 | 1) << 1) - (i126 ^ 1)))) + 6;
        int i128 = ((i127 >> 16) - 131071) / 65536;
        int i129 = (i128 ^ 1) + ((i128 & 1) << 1);
        int i130 = 1937376 / ((i127 & (-(((i129 | 1) << 1) - (i129 ^ 1)))) * 651);
        int i131 = ((int[]) objArr42[3])[0];
        int i132 = i131 * i131;
        int i133 = -(1860796522 * i131);
        int i134 = ((i132 | i133) << 1) - (i132 ^ i133);
        int i135 = -(i131 * 1483172986);
        int i136 = (i134 ^ i135) + ((i135 & i134) << 1);
        int i137 = (i136 ^ (-663926076)) + (((-663926076) & i136) << 1);
        int i138 = i137 >> 15;
        int i139 = (((-262143) & i138) + (i138 | (-262143))) / 131072;
        int i140 = ((i139 | 1) << 1) - (i139 ^ 1);
        int i141 = ((i137 | i140) << 1) - (i140 ^ i137);
        int i142 = ((i137 >> 21) - 4095) / RecyclerView.n.FLAG_MOVED;
        int i143 = -(i141 ^ (((i142 | 1) << 1) - (i142 ^ 1)));
        int i144 = (i143 ^ 9) + ((i143 & 9) << 1);
        int i145 = (((i144 >> 17) - 65535) / 32768) + 1;
        int i146 = i130 + (2174148 / (((-(((i145 | 1) << 1) - (i145 ^ 1))) & i144) * 491));
        int i147 = ((int[]) objArr9[2])[0];
        int i148 = ((i147 * i147) - (~(-(314778531 * i147)))) - 1;
        int i149 = -(i147 * 222862859);
        int i150 = (i148 & i149) + (i149 | i148);
        int i151 = (i150 ^ 1843328145) + ((1843328145 & i150) << 1);
        int i152 = i151 >> 29;
        int i153 = ((i152 ^ (-15)) + ((i152 & (-15)) << 1)) / 8;
        int i154 = (i151 - (~(((i153 | 1) << 1) - (i153 ^ 1)))) - 1;
        int i155 = i151 >> 17;
        int i156 = (((-65535) ^ i155) + ((i155 & (-65535)) << 1)) / 32768;
        int i157 = -(i154 ^ ((i156 ^ 1) + ((i156 & 1) << 1)));
        int i158 = ((i157 | 2) << 1) - (i157 ^ 2);
        int i159 = i158 >> 20;
        int i160 = (((i159 | (-8191)) << 1) - (i159 ^ (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
        int i161 = (i160 ^ 1) + ((i160 & 1) << 1);
        int i162 = i146 + (2046264 / (((-((i161 & 1) + (i161 | 1))) & i158) * 1011));
        int i163 = ((int[]) objArr4[3])[0];
        int i164 = i163 * i163;
        int i165 = -(1019093069 * i163);
        int i166 = (i164 ^ i165) + ((i164 & i165) << 1);
        int i167 = -(i163 * 150529341);
        int i168 = (i166 & i167) + (i167 | i166);
        int i169 = (i168 ^ 1406839705) + ((1406839705 & i168) << 1);
        int i170 = i169 >> 22;
        int i171 = (((i170 ^ (-2047)) + ((i170 & (-2047)) << 1)) / 1024) + 1;
        int i172 = (i169 ^ i171) + ((i171 & i169) << 1);
        int i173 = i169 >> 20;
        int i174 = (-(i172 ^ ((((i173 ^ (-8191)) + ((i173 & (-8191)) << 1)) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) + 1))) + 9;
        int i175 = 9301545 / ((i174 & (-((((i174 >> 28) - 31) / 16) + 2))) * 1265);
        int i176 = ((int[]) objArr64[3])[0];
        int i177 = ((i176 * i176) - (~(-(1840512726 * i176)))) - 1;
        int i178 = -(i176 * 1957633470);
        int i179 = ((i177 | i178) << 1) - (i178 ^ i177);
        int i180 = (i179 & 459943268) + (459943268 | i179);
        int i181 = i180 >> 23;
        int i182 = ((i181 & (-1023)) + (i181 | (-1023))) / 512;
        int i183 = (i180 - (~(((i182 | 1) << 1) - (i182 ^ 1)))) - 1;
        int i184 = ((i180 >> 28) - 31) / 16;
        int i185 = -(i183 ^ (((i184 | 1) << 1) - (i184 ^ 1)));
        int i186 = (i185 & 5) + (i185 | 5);
        int i187 = i186 >> 20;
        int i188 = (((i187 | (-8191)) << 1) - (i187 ^ (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
        int i189 = (i188 ^ 1) + ((i188 & 1) << 1);
        com.assaabloy.mobilekeys.api.internal.l.e.d dVar = new com.assaabloy.mobilekeys.api.internal.l.e.d(new g(cVarE, i162, i175 + ((-5160575) / (((-((i189 & 1) + (i189 | 1))) & i186) * 1295))), this.dGHelper);
        com.assaabloy.mobilekeys.api.internal.d.d dVarCreateAsyncTaskRunner = createAsyncTaskRunner();
        ApiConfiguration apiConfiguration = this.apiConfiguration;
        Queue<com.assaabloy.mobilekeys.api.internal.f.i> queueCreateSeosTsmCommunicationQueue = createSeosTsmCommunicationQueue();
        d dVar2 = this.deviceHelper;
        com.assaabloy.mobilekeys.api.internal.c.d dVar3 = this.networkStateChecker;
        com.assaabloy.mobilekeys.api.internal.j.b bVar2 = this.migrateTaskFactory;
        com.assaabloy.mobilekeys.api.internal.m.a aVar = new com.assaabloy.mobilekeys.api.internal.m.a(dVar);
        com.assaabloy.mobilekeys.api.internal.m.b bVar3 = new com.assaabloy.mobilekeys.api.internal.m.b(dVar, this.deviceHelper, this.apiConfiguration.environment());
        Executor executor = this.uiThreadExecutor;
        Object[] objArr65 = new Object[12];
        objArr65[c12] = hVar;
        objArr65[10] = executor;
        objArr65[9] = bVar3;
        objArr65[8] = aVar;
        objArr65[7] = bVar2;
        objArr65[6] = dVar3;
        objArr65[5] = dVar2;
        objArr65[4] = hVarCreateEventManager;
        objArr65[3] = queueCreateSeosTsmCommunicationQueue;
        objArr65[2] = apiConfiguration;
        objArr65[1] = dVarCreateAsyncTaskRunner;
        objArr65[0] = dVar;
        Object objE23 = com.assaabloy.mobilekeys.api.internal.e.e(-1958468120);
        if (objE23 == null) {
            objE23 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSizeAndState(0, 0, 0), 45 - Color.green(0), (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), 757079281, false, null, new Class[]{com.assaabloy.mobilekeys.api.internal.l.e.d.class, com.assaabloy.mobilekeys.api.internal.d.d.class, ApiConfiguration.class, Queue.class, com.assaabloy.mobilekeys.api.internal.statistics.h.class, com.assaabloy.mobilekeys.api.internal.b.a.class, com.assaabloy.mobilekeys.api.internal.c.c.class, com.assaabloy.mobilekeys.api.internal.q.e.c.class, com.assaabloy.mobilekeys.api.internal.m.a.class, com.assaabloy.mobilekeys.api.internal.m.b.class, Executor.class, h.class});
        }
        ?? NewInstance = ((Constructor) objE23).newInstance(objArr65);
        cVarE.d((SecureElementListener) NewInstance);
        d.e(new Object[]{this.deviceHelper, NewInstance}, (int) Process.getStartUptimeMillis(), Process.myPid(), (int) Process.getStartElapsedRealtime(), Process.myPid(), 2064571017, -2064571016);
        hVarCreateEventManager.d();
        try {
            try {
                Object objE24 = com.assaabloy.mobilekeys.api.internal.e.e(1467205449);
                if (objE24 == null) {
                    objE24 = com.assaabloy.mobilekeys.api.internal.e.a(45 - Color.argb(0, 0, 0, 0), 44 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ExpandableListView.getPackedPositionForGroup(0) > r10 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r10 ? 0 : -1)), -250085808, false, "isEndpointSetupComplete", new Class[0]);
                }
                if (!((Boolean) ((Method) objE24).invoke(NewInstance, null)).booleanValue()) {
                    hVarCreateEventManager.e(null, null, this.deviceHelper.t());
                    return NewInstance;
                }
                try {
                    Object objE25 = com.assaabloy.mobilekeys.api.internal.e.e(667114731);
                    if (objE25 == null) {
                        objE25 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getMode(0) + 45, 44 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (char) View.combineMeasuredStates(0, 0), -2119735822, false, "getEndpointInfo", new Class[0]);
                    }
                    hVarCreateEventManager.e(((EndpointInfo) ((Method) objE25).invoke(NewInstance, null)).getSeosId(), (String) d.e(new Object[]{this.deviceHelper}, Thread.activeCount(), Thread.activeCount(), Process.myPid(), (int) Process.getElapsedCpuTime(), -793632546, 793632553), null);
                    return NewInstance;
                } catch (Throwable th4) {
                    Throwable cause3 = th4.getCause();
                    if (cause3 != null) {
                        throw cause3;
                    }
                    throw th4;
                }
            } catch (MobileKeysException unused6) {
                return NewInstance;
            }
        } catch (Throwable th5) {
            Throwable cause4 = th5.getCause();
            if (cause4 != null) {
                throw cause4;
            }
            throw th5;
        }
    }

    static void d() {
        int i2 = i;
        a = new char[]{10433, 10444, 10438, 10288, 10291, 10441, 10380, 10439, 10294, 10437, 10471, 10298};
        c = 359803042;
        b = true;
        d = true;
        int i3 = i2 + 13;
        h = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public static DeviceEligibility defaultEligibility(Context context) {
        h = (i + 35) % 128;
        DeviceEligibility deviceEligibilityC = com.assaabloy.mobilekeys.api.internal.b.b.c(context);
        h = (i + 123) % 128;
        return deviceEligibilityC;
    }

    static void e() {
        e = -2108220405;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0165  */
    /* JADX WARN: Code duplicated, block: B:42:0x0166  */
    private static void f(String str, int i2, boolean z, int i3, int i4, Object[] objArr) throws Throwable {
        char[] cArr;
        Throwable cause;
        int i5;
        char[] charArray = str != null ? str.toCharArray() : str;
        m mVar = new m();
        char[] cArr2 = new char[i2];
        int i10 = 0;
        mVar.d = 0;
        while (true) {
            int i11 = mVar.d;
            if (i11 >= i2) {
                break;
            }
            char c2 = charArray[i11];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr2[i11] = c3;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(e);
                objArr2[i10] = Integer.valueOf(c3);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int iLastIndexOf = 1273 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                    int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19;
                    char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                    i5 = 224540892;
                    byte b2 = (byte) i10;
                    byte b3 = b2;
                    String str$$g = $$g(b2, b3, b3);
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, scrollBarFadeDuration, edgeSlop, 852698796, false, str$$g, new Class[]{cls, cls});
                } else {
                    i5 = 224540892;
                }
                cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i10] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                if (objE2 == null) {
                    int jumpTapTimeout = 1161 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                    int i12 = i10;
                    int absoluteGravity = 19 - Gravity.getAbsoluteGravity(i12, i12);
                    char offsetAfter = (char) (4786 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i12));
                    byte b4 = (byte) i12;
                    byte b5 = (byte) (b4 + 2);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout, absoluteGravity, offsetAfter, -1425669691, false, $$g(b4, b5, (byte) (b5 - 2)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i10 = 0;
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
        if (i3 > 0) {
            mVar.c = i3;
            char[] cArr3 = new char[i2];
            System.arraycopy(cArr2, 0, cArr3, 0, i2);
            int i13 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i2 - i13, i13);
            int i14 = mVar.c;
            System.arraycopy(cArr3, i14, cArr2, 0, i2 - i14);
        }
        if (z) {
            int i15 = $11 + 49;
            int i16 = i15 % 128;
            $10 = i16;
            if (i15 % 2 != 0) {
                cArr = new char[i2];
                mVar.d = 1;
            } else {
                cArr = new char[i2];
                mVar.d = 0;
            }
            $11 = (i16 + 45) % 128;
            while (true) {
                int i17 = mVar.d;
                if (i17 >= i2) {
                    break;
                }
                cArr[i17] = cArr2[(i2 - i17) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = (byte) (b10 + 2);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 19 - KeyEvent.getDeadChar(0, 0), (char) (KeyEvent.getDeadChar(0, 0) + 4786), -1425669691, false, $$g(b10, b11, (byte) (b11 - 2)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr2 = cArr;
        }
        objArr[0] = new String(cArr2);
    }

    public static MobileKeysApi getInstance() {
        h = (i + 13) % 128;
        MobileKeysApi mobileKeysApi = b.e;
        int i2 = h + 51;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            return mobileKeysApi;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{99, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -46, -111};
        $$b = 193;
    }

    static void init$1() {
        $$d = new byte[]{3, -86, -122, -41, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 72, -11, 13, 7, -66, 56, -50, 56, -50, 60, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 72, -11, 13, 7, -66, 54, 5, 3, 5, 17, 3, -66, 56, 15, 1, 3, -9, 16, -7, 18, -66, 22, 45, -3, -25, 40, -23, 20, 16, -2, -1, 8, -10, 14, -28, 37, -8, 4, -31, 37, 16, 5, -8, 0, 6, -3, 1, 22, -12, -29, 54, -18, 8, -4, 16, -4, 1, -14, 30, -41, 33, 20, -11, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 54, 16, -10, 14, 16, -2, -8, -3, 19, -66, 22, 55, 2, -9, 10, 6, -6, 20, -22, 22, -8, 9, 2, -25, 22, 17, 0, 2, 2, 8, -11, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 72, -11, 13, 7, -66, 56, -50, 55, -49, 69, -73, 67, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 62, 8, 9, -12, 16, -1, -10, 14, -59, 72, 4, -16, 22, -8, 13, 4, -8, -3, 19, -66, 54, 9, SeosApduFactory.INS_RESPONSE, SeosApduFactory.INS_AMR, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 62, 8, 9, -12, 16, -1, -10, 14, -59, 70, SeosApduFactory.INS_RESPONSE, 66, -70, 69};
        $$e = 168;
    }

    static void init$2() {
        $$c = new byte[]{13, -25, 10, -8};
        $$f = 66;
    }

    private static void k(byte b2, int i2, int i3, Object[] objArr) {
        int i4 = (i2 * 2) + 4;
        int i5 = 105 - b2;
        int i10 = i3 * 4;
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[i10 + 1];
        int i11 = -1;
        if (bArr == null) {
            i5 += -i10;
            i4++;
        }
        while (true) {
            i11++;
            bArr2[i11] = (byte) i5;
            if (i11 == i10) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i5 += -bArr[i4];
                i4++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0020
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void l(byte r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r0 = r7 + 1
            int r8 = r8 + 4
            int r6 = 101 - r6
            byte[] r1 = com.assaabloy.mobilekeys.api.MobileKeysApi.$$d
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L12
            r6 = r7
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2b
        L12:
            r3 = r2
        L13:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L20
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L20:
            int r3 = r3 + 1
            int r8 = r8 + 1
            r4 = r1[r8]
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2b:
            int r6 = r6 + r8
            int r6 = r6 + (-3)
            r8 = r1
            r1 = r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.MobileKeysApi.l(byte, short, short, java.lang.Object[]):void");
    }

    private static void m(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        String str3 = str2;
        int i3 = ($10 + 101) % 128;
        $11 = i3;
        Object bytes = str3;
        if (str3 != null) {
            $10 = (i3 + 9) % 128;
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            $11 = ($10 + 81) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr2 = a;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            $11 = ($10 + 121) % 128;
            for (int i4 = 0; i4 < length; i4++) {
                $11 = ($10 + 15) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i4])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSizeAndState(0, 0, 0) + 282, 47 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr3[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(c)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = (byte) (b2 + 1);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Gravity.getAbsoluteGravity(0, 0) + 1678, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 19, (char) (8385 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 716742762, false, $$g(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (d) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr4 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i5 = iVar.a;
                int i10 = iVar.d;
                if (i5 >= i10) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i5] = (char) (cArr2[bArr[(i10 - 1) - i5] + i2] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(237 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getLongPressTimeout() >> 16) + 46, (char) (41137 - (KeyEvent.getMaxKeyCode() >> 16)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else if (b) {
            int length3 = cArr.length;
            iVar.d = length3;
            char[] cArr5 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i11 = iVar.a;
                int i12 = iVar.d;
                if (i11 >= i12) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                cArr5[i11] = (char) (cArr2[cArr[(i12 - 1) - i11] - i2] - iIntValue);
                Object[] objArr5 = {iVar, iVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(236 - Color.argb(0, 0, 0, 0), 46 - Color.blue(0), (char) (41137 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr6 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i13 = iVar.a;
                int i14 = iVar.d;
                if (i13 >= i14) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    cArr6[i13] = (char) (cArr2[iArr[(i14 - 1) - i13] - i2] - iIntValue);
                    iVar.a = i13 + 1;
                }
            }
        }
    }

    final com.assaabloy.mobilekeys.api.internal.d.d createAsyncTaskRunner() {
        n nVar = new n(this.uiThreadExecutor);
        h = (i + 39) % 128;
        return nVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00c7 A[PHI: r6 r25 r27 r28
  0x00c7: PHI (r6v5 long) = (r6v0 long), (r6v102 long) binds: [B:15:0x00c5, B:9:0x0076] A[DONT_GENERATE, DONT_INLINE]
  0x00c7: PHI (r25v1 long) = (r25v0 long), (r25v5 long) binds: [B:15:0x00c5, B:9:0x0076] A[DONT_GENERATE, DONT_INLINE]
  0x00c7: PHI (r27v1 char) = (r27v0 char), (r27v5 char) binds: [B:15:0x00c5, B:9:0x0076] A[DONT_GENERATE, DONT_INLINE]
  0x00c7: PHI (r28v1 char) = (r28v0 char), (r11v0 char) binds: [B:15:0x00c5, B:9:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x012b  */
    /* JADX WARN: Code duplicated, block: B:20:0x013c  */
    /* JADX WARN: Code duplicated, block: B:40:0x039b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0409  */
    /* JADX WARN: Code duplicated, block: B:44:0x041b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0454  */
    /* JADX WARN: Code duplicated, block: B:49:0x0466  */
    /* JADX WARN: Code duplicated, block: B:51:0x047c  */
    /* JADX WARN: Code duplicated, block: B:54:0x04b6 A[PHI: r1 r6 r32 r33
  0x04b6: PHI (r1v67 java.lang.String) = (r1v66 java.lang.String), (r1v71 java.lang.String) binds: [B:53:0x04b4, B:47:0x0463] A[DONT_GENERATE, DONT_INLINE]
  0x04b6: PHI (r6v30 long) = (r6v26 long), (r6v85 long) binds: [B:53:0x04b4, B:47:0x0463] A[DONT_GENERATE, DONT_INLINE]
  0x04b6: PHI (r32v1 char) = (r32v0 char), (r32v5 char) binds: [B:53:0x04b4, B:47:0x0463] A[DONT_GENERATE, DONT_INLINE]
  0x04b6: PHI (r33v1 char) = (r33v0 char), (r33v5 char) binds: [B:53:0x04b4, B:47:0x0463] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x0517  */
    /* JADX WARN: Code duplicated, block: B:58:0x0520  */
    /* JADX WARN: Code duplicated, block: B:63:0x0669 A[Catch: all -> 0x0a1e, TryCatch #1 {all -> 0x0a1e, blocks: (B:23:0x0249, B:25:0x0263, B:27:0x02a0, B:61:0x0649, B:63:0x0669, B:64:0x06a1), top: B:92:0x0249 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x075a  */
    /* JADX WARN: Code duplicated, block: B:76:0x079f  */
    /* JADX WARN: Code duplicated, block: B:77:0x082e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0a17  */
    final com.assaabloy.mobilekeys.api.internal.statistics.h createEventManager(com.assaabloy.mobilekeys.api.internal.f.c cVar) throws Throwable {
        long j2;
        char c2;
        long j3;
        long j4;
        Class<?> cls;
        Object[] objArr;
        Object objE;
        Object[] objArr2;
        Object obj;
        int i2;
        Object obj2;
        int i3;
        char c3;
        char c4;
        String strApplicationId;
        Object objE2;
        long j5;
        long j10;
        Class<?> cls2;
        Object[] objArr3;
        Object objE3;
        Object[] objArr4;
        int i4;
        int i5;
        Object[] objArr5;
        Object objE4;
        Object objE5;
        Object objE6;
        Object objE7;
        Class<?> cls3;
        Object[] objArr6;
        int i10 = i + 73;
        h = i10 % 128;
        char c5 = 2;
        int i11 = 3;
        char c10 = 6;
        try {
            try {
                if (i10 % 2 == 0) {
                    c10 = 6;
                    j2 = 0;
                    c2 = '\t';
                    Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE8 == null) {
                        int iKeyCodeFromString = 1293 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        int iIndexOf = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                        char c11 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        byte length = (byte) $$a.length;
                        byte b2 = (byte) (length - 4);
                        Object[] objArr7 = new Object[1];
                        k(length, b2, b2, objArr7);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, iIndexOf, c11, 844058451, false, (String) objArr7[0], null);
                    }
                    j3 = ((Field) objE8).getLong(null);
                    if (j3 != -1) {
                        j4 = j3 + 1926;
                        Object[] objArr8 = new Object[1];
                        f("\u0006\f\u000f\u0001\u000b\ufffe\b\u0000\f\t￠\n\u0002\u0011\u0010\u0016\ufff0ￋ\u0010\fￋ\u0001", ((byte) KeyEvent.getModifierMetaStateMask()) + 23, true, Color.argb(0, 0, 0, 0) + 6, 262 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr8);
                        cls = Class.forName((String) objArr8[0]);
                        objArr = new Object[1];
                        f("\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�\ufffe\f\t\ufffa", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 16, true, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1, 266 - Color.red(0), objArr);
                        if (j4 >= ((Long) cls.getDeclaredMethod((String) objArr[0], null).invoke(null, null)).longValue()) {
                            h = (i + 9) % 128;
                            objE = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                            if (objE == null) {
                                int iCombineMeasuredStates = 1293 - View.combineMeasuredStates(0, 0);
                                int iLastIndexOf = 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                                byte b3 = (byte) 0;
                                Object[] objArr9 = new Object[1];
                                k((byte) 8, b3, b3, objArr9);
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates, iLastIndexOf, scrollBarSize, 899096927, false, (String) objArr9[0], null);
                            }
                            Object[] objArr10 = (Object[]) ((Field) objE).get(null);
                            objArr2 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                            int i12 = ((int[]) objArr10[0])[0];
                            int i13 = ((int[]) objArr10[1])[0];
                            int iIdentityHashCode = System.identityHashCode(this);
                            int i14 = 1281883580 + ((iIdentityHashCode | 728240042) * (-50));
                            int i15 = ~((-591924355) | iIdentityHashCode);
                            int i16 = ~iIdentityHashCode;
                            int i17 = ((i14 + (((~(i16 | 736645055)) | i15) * 50)) + (((~(i16 | 728240042)) | ((~(144720701 | i16)) | (-736645056))) * 50)) - 460903877;
                            int i18 = (i17 << 13) ^ i17;
                            int i19 = i18 ^ (i18 >>> 17);
                            ((int[]) objArr2[2])[0] = i19 ^ (i19 << 5);
                            c5 = 2;
                            i11 = 3;
                        }
                    }
                    obj = objArr2[1];
                    i2 = ((int[]) obj)[0];
                    obj2 = objArr2[0];
                    if (((int[]) obj2)[0] != i2) {
                        throw null;
                    }
                    Object[] objArr11 = {new int[1], new int[1], new int[1]};
                    int i20 = ((int[]) objArr2[c5])[0];
                    int i21 = ((int[]) obj2)[0];
                    int i22 = ((int[]) obj)[0];
                    ((int[]) objArr11[0])[0] = i21;
                    ((int[]) objArr11[1])[0] = i22;
                    int iIdentityHashCode2 = System.identityHashCode(this);
                    int i23 = i20 + 1117202712 + (((~((-591921154) | iIdentityHashCode2)) | (~((~iIdentityHashCode2) | (-8401813)))) * (-318)) + (((~(662340673 | iIdentityHashCode2)) | (-670742486)) * (-318)) + (((~(iIdentityHashCode2 | (-662340674))) | 78821332) * 318);
                    int i24 = (i23 << 13) ^ i23;
                    int i25 = i24 ^ (i24 >>> 17);
                    ((int[]) objArr11[c5])[0] = i25 ^ (i25 << 5);
                    i3 = h + 85;
                    i = i3 % 128;
                    if (i3 % 2 != 0) {
                        c3 = 4;
                        c4 = 5;
                        assertInitialized();
                        strApplicationId = this.apiConfiguration.applicationId();
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                        if (objE2 == null) {
                            int packedPositionType = 1217 - ExpandableListView.getPackedPositionType(j2);
                            int longPressTimeout = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
                            char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                            byte b4 = (byte) 0;
                            Object[] objArr12 = new Object[1];
                            k((byte) 8, b4, b4, objArr12);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, longPressTimeout, cIndexOf, 1663354293, false, (String) objArr12[0], null);
                        }
                        j5 = ((Field) objE2).getLong(null);
                        if (j5 != -1) {
                            j10 = j5 + 1980;
                            Object[] objArr13 = new Object[1];
                            f("\u0006\f\u000f\u0001\u000b\ufffe\b\u0000\f\t￠\n\u0002\u0011\u0010\u0016\ufff0ￋ\u0010\fￋ\u0001", ExpandableListView.getPackedPositionGroup(j2) + 22, true, 5 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 262 - Color.argb(0, 0, 0, 0), objArr13);
                            cls2 = Class.forName((String) objArr13[0]);
                            objArr3 = new Object[1];
                            f("\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�\ufffe\f\t\ufffa", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 15, true, 2 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 267 - (SystemClock.elapsedRealtimeNanos() > j2 ? 1 : (SystemClock.elapsedRealtimeNanos() == j2 ? 0 : -1)), objArr3);
                            if (j10 >= ((Long) cls2.getDeclaredMethod((String) objArr3[0], null).invoke(null, null)).longValue()) {
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                                if (objE3 == null) {
                                    int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1217;
                                    int i26 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                                    char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                                    byte length2 = (byte) $$a.length;
                                    byte b5 = (byte) (length2 - 4);
                                    Object[] objArr14 = new Object[1];
                                    k(length2, b5, b5, objArr14);
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore, i26, tapTimeout, 1662870441, false, (String) objArr14[0], null);
                                }
                                Object[] objArr15 = (Object[]) ((Field) objE3).get(null);
                                objArr4 = new Object[10];
                                objArr4[c3] = new int[]{i};
                                objArr4[8] = new int[]{i};
                                objArr4[c2] = new int[1];
                                int i27 = ((int[]) objArr15[c3])[0];
                                int i28 = ((int[]) objArr15[8])[0];
                                String str = (String) objArr15[c4];
                                String str2 = (String) objArr15[i11];
                                String str3 = (String) objArr15[7];
                                String str4 = (String) objArr15[1];
                                String str5 = (String) objArr15[0];
                                String str6 = (String) objArr15[c10];
                                String str7 = (String) objArr15[c5];
                                objArr4[c4] = str;
                                objArr4[i11] = str2;
                                objArr4[7] = str3;
                                objArr4[1] = str4;
                                objArr4[0] = str5;
                                objArr4[c10] = str6;
                                objArr4[c5] = str7;
                                int i29 = ~(System.identityHashCode(this) | 232303853);
                                int i30 = (((-790801326) + (((-756065174) | i29) * (-220))) + ((i29 | (-769175550)) * 220)) - 545073570;
                                int i31 = (i30 << 13) ^ i30;
                                int i32 = i31 ^ (i31 >>> 17);
                                ((int[]) objArr4[c2])[0] = i32 ^ (i32 << 5);
                            }
                        }
                        i4 = ((int[]) objArr4[8])[0];
                        i5 = ((int[]) objArr4[c3])[0];
                        if (i5 == i4) {
                            h = (i + 69) % 128;
                            objArr5 = new Object[10];
                            objArr5[c3] = new int[]{i};
                            objArr5[8] = new int[]{i};
                            objArr5[c2] = new int[1];
                            int i33 = ((int[]) objArr4[c2])[0];
                            int i34 = ((int[]) objArr4[c3])[0];
                            int i35 = ((int[]) objArr4[8])[0];
                            String str8 = (String) objArr4[c4];
                            String str9 = (String) objArr4[3];
                            String str10 = (String) objArr4[7];
                            String str11 = (String) objArr4[1];
                            String str12 = (String) objArr4[0];
                            String str13 = (String) objArr4[c10];
                            String str14 = (String) objArr4[c5];
                            objArr5[c4] = str8;
                            objArr5[3] = str9;
                            objArr5[7] = str10;
                            objArr5[1] = str11;
                            objArr5[0] = str12;
                            objArr5[c10] = str13;
                            objArr5[c5] = str14;
                            int iIdentityHashCode3 = System.identityHashCode(this);
                            int i36 = i33 + (-297158206) + (((~(935325689 | iIdentityHashCode3)) | 53043337) * (-756)) + (((~iIdentityHashCode3) | 935325689) * 756);
                            int i37 = (i36 << 13) ^ i36;
                            int i38 = i37 ^ (i37 >>> 17);
                            ((int[]) objArr5[c2])[0] = i38 ^ (i38 << 5);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add((String) objArr4[c4]);
                            arrayList.add((String) objArr4[3]);
                            arrayList.add((String) objArr4[7]);
                            arrayList.add((String) objArr4[1]);
                            arrayList.add((String) objArr4[0]);
                            arrayList.add((String) objArr4[c10]);
                            arrayList.add((String) objArr4[c5]);
                            Toast.makeText((Context) null, i5 / (((i5 - 1) * i5) % 2), 0).show();
                            objArr5 = new Object[10];
                            objArr5[c3] = new int[]{i};
                            objArr5[8] = new int[]{i};
                            objArr5[c2] = new int[1];
                            int i39 = ((int[]) objArr4[c2])[0];
                            int i40 = ((int[]) objArr4[c3])[0];
                            int i41 = ((int[]) objArr4[8])[0];
                            String str15 = (String) objArr4[c4];
                            String str16 = (String) objArr4[3];
                            String str17 = (String) objArr4[7];
                            String str18 = (String) objArr4[1];
                            String str19 = (String) objArr4[0];
                            String str20 = (String) objArr4[c10];
                            String str21 = (String) objArr4[c5];
                            objArr5[c4] = str15;
                            objArr5[3] = str16;
                            objArr5[7] = str17;
                            objArr5[1] = str18;
                            objArr5[0] = str19;
                            objArr5[c10] = str20;
                            objArr5[c5] = str21;
                            int iIdentityHashCode4 = System.identityHashCode(this);
                            int i42 = ~((-46748307) | iIdentityHashCode4);
                            int i43 = ~iIdentityHashCode4;
                            int i44 = i39 + (-1552578194) + ((i42 | (~(987758578 | i43))) * (-406)) + ((~((-46137859) | i43)) * (-406)) + (((~(iIdentityHashCode4 | (-941620721))) | (~(46748306 | i43))) * 406);
                            int i45 = (i44 << 13) ^ i44;
                            int i46 = i45 ^ (i45 >>> 17);
                            ((int[]) objArr5[c2])[0] = i46 ^ (i46 << 5);
                        }
                        Context context = this.context;
                        d dVar = this.deviceHelper;
                        com.assaabloy.mobilekeys.api.internal.c.d dVar2 = this.networkStateChecker;
                        ApiConfiguration apiConfiguration = this.apiConfiguration;
                        com.assaabloy.mobilekeys.api.internal.statistics.k[] kVarArr = new com.assaabloy.mobilekeys.api.internal.statistics.k[3];
                        kVarArr[0] = new t();
                        kVarArr[1] = new com.assaabloy.mobilekeys.api.internal.statistics.g(this.context, strApplicationId, this.deviceHelper, this.networkStateChecker);
                        int i47 = ((int[]) objArr11[c5])[0];
                        int i48 = i47 * i47;
                        int i49 = -(1499016279 * i47);
                        int i50 = (i48 & i49) + (i48 | i49);
                        int i51 = -(i47 * (-958314965));
                        int i52 = ((i50 ^ i51) + ((i51 & i50) << 1)) - (-629670529);
                        int i53 = i52 >> 16;
                        int i54 = (((-131071) & i53) + (i53 | (-131071))) / 65536;
                        int i55 = ((i54 | 1) << 1) - (i54 ^ 1);
                        int i56 = -(((((i52 >> 29) - 15) / 8) + 1) ^ ((i52 ^ i55) + ((i55 & i52) << 1)));
                        int i57 = ((i56 | 1) << 1) - (i56 ^ 1);
                        int i58 = i57 >> 19;
                        int i59 = ((((i58 | (-16383)) << 1) - (i58 ^ (-16383))) / 8192) + 1;
                        int i60 = ((int[]) objArr5[c2])[0];
                        int i61 = ((i60 * i60) - (~(-(1058513656 * i60)))) - 1;
                        int i62 = -(i60 * (-1078764944));
                        int i63 = (i61 ^ i62) + ((i62 & i61) << 1);
                        int i64 = ((i63 | (-792875376)) << 1) - ((-792875376) ^ i63);
                        int i65 = (((i64 >> 25) - 255) / 128) + 1;
                        int i66 = ((i64 | i65) << 1) - (i65 ^ i64);
                        int i67 = i64 >> 16;
                        int i68 = (((-131071) ^ i67) + ((i67 & (-131071)) << 1)) / 65536;
                        int i69 = -((((i68 | 1) << 1) - (i68 ^ 1)) ^ i66);
                        int i70 = ((i69 | 6) << 1) - (i69 ^ 6);
                        int i71 = i70 >> 20;
                        int i72 = ((i71 & (-8191)) + (i71 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                        int i73 = (i72 & 1) + (i72 | 1);
                        kVarArr[(1805797 / (((-(((i59 | 1) << 1) - (i59 ^ 1))) & i57) * 1883)) + ((-2687256) / (((-((i73 ^ 1) + ((i73 & 1) << 1))) & i70) * 468))] = new com.assaabloy.mobilekeys.api.internal.statistics.j();
                        return new com.assaabloy.mobilekeys.api.internal.statistics.i(context, dVar, dVar2, strApplicationId, apiConfiguration, cVar, Arrays.asList(kVarArr), this.dGHelper);
                    }
                    assertInitialized();
                    strApplicationId = this.apiConfiguration.applicationId();
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE7 == null) {
                        int i74 = 1217 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                        char c12 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1);
                        byte b10 = (byte) 0;
                        c3 = 4;
                        c4 = 5;
                        Object[] objArr16 = new Object[1];
                        k((byte) 8, b10, b10, objArr16);
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i74, iIndexOf2, c12, 1663354293, false, (String) objArr16[0], null);
                    } else {
                        c3 = 4;
                        c4 = 5;
                    }
                    j5 = ((Field) objE7).getLong(null);
                    int i75 = 95 / 0;
                    if (j5 != -1) {
                        j10 = j5 + 1980;
                        Object[] objArr17 = new Object[1];
                        f("\u0006\f\u000f\u0001\u000b\ufffe\b\u0000\f\t￠\n\u0002\u0011\u0010\u0016\ufff0ￋ\u0010\fￋ\u0001", ExpandableListView.getPackedPositionGroup(j2) + 22, true, 5 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 262 - Color.argb(0, 0, 0, 0), objArr17);
                        cls2 = Class.forName((String) objArr17[0]);
                        objArr3 = new Object[1];
                        f("\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�\ufffe\f\t\ufffa", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 15, true, 2 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 267 - (SystemClock.elapsedRealtimeNanos() > j2 ? 1 : (SystemClock.elapsedRealtimeNanos() == j2 ? 0 : -1)), objArr3);
                        if (j10 >= ((Long) cls2.getDeclaredMethod((String) objArr3[0], null).invoke(null, null)).longValue()) {
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                            if (objE3 == null) {
                                int offsetBefore2 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1217;
                                int i210 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                                char tapTimeout2 = (char) (ViewConfiguration.getTapTimeout() >> 16);
                                byte length3 = (byte) $$a.length;
                                byte b11 = (byte) (length3 - 4);
                                Object[] objArr18 = new Object[1];
                                k(length3, b11, b11, objArr18);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore2, i210, tapTimeout2, 1662870441, false, (String) objArr18[0], null);
                            }
                            Object[] objArr19 = (Object[]) ((Field) objE3).get(null);
                            objArr4 = new Object[10];
                            objArr4[c3] = new int[]{i27};
                            objArr4[8] = new int[]{i28};
                            objArr4[c2] = new int[1];
                            int i211 = ((int[]) objArr19[c3])[0];
                            int i212 = ((int[]) objArr19[8])[0];
                            String str22 = (String) objArr19[c4];
                            String str23 = (String) objArr19[i11];
                            String str24 = (String) objArr19[7];
                            String str25 = (String) objArr19[1];
                            String str26 = (String) objArr19[0];
                            String str27 = (String) objArr19[c10];
                            String str28 = (String) objArr19[c5];
                            objArr4[c4] = str22;
                            objArr4[i11] = str23;
                            objArr4[7] = str24;
                            objArr4[1] = str25;
                            objArr4[0] = str26;
                            objArr4[c10] = str27;
                            objArr4[c5] = str28;
                            int i213 = ~(System.identityHashCode(this) | 232303853);
                            int i310 = (((-790801326) + (((-756065174) | i213) * (-220))) + ((i213 | (-769175550)) * 220)) - 545073570;
                            int i311 = (i310 << 13) ^ i310;
                            int i312 = i311 ^ (i311 >>> 17);
                            ((int[]) objArr4[c2])[0] = i312 ^ (i312 << 5);
                        }
                    }
                    i4 = ((int[]) objArr4[8])[0];
                    i5 = ((int[]) objArr4[c3])[0];
                    if (i5 == i4) {
                        h = (i + 69) % 128;
                        objArr5 = new Object[10];
                        objArr5[c3] = new int[]{i34};
                        objArr5[8] = new int[]{i35};
                        objArr5[c2] = new int[1];
                        int i313 = ((int[]) objArr4[c2])[0];
                        int i314 = ((int[]) objArr4[c3])[0];
                        int i315 = ((int[]) objArr4[8])[0];
                        String str29 = (String) objArr4[c4];
                        String str30 = (String) objArr4[3];
                        String str110 = (String) objArr4[7];
                        String str111 = (String) objArr4[1];
                        String str112 = (String) objArr4[0];
                        String str113 = (String) objArr4[c10];
                        String str114 = (String) objArr4[c5];
                        objArr5[c4] = str29;
                        objArr5[3] = str30;
                        objArr5[7] = str110;
                        objArr5[1] = str111;
                        objArr5[0] = str112;
                        objArr5[c10] = str113;
                        objArr5[c5] = str114;
                        int iIdentityHashCode5 = System.identityHashCode(this);
                        int i316 = i313 + (-297158206) + (((~(935325689 | iIdentityHashCode5)) | 53043337) * (-756)) + (((~iIdentityHashCode5) | 935325689) * 756);
                        int i317 = (i316 << 13) ^ i316;
                        int i318 = i317 ^ (i317 >>> 17);
                        ((int[]) objArr5[c2])[0] = i318 ^ (i318 << 5);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add((String) objArr4[c4]);
                        arrayList2.add((String) objArr4[3]);
                        arrayList2.add((String) objArr4[7]);
                        arrayList2.add((String) objArr4[1]);
                        arrayList2.add((String) objArr4[0]);
                        arrayList2.add((String) objArr4[c10]);
                        arrayList2.add((String) objArr4[c5]);
                        Toast.makeText((Context) null, i5 / (((i5 - 1) * i5) % 2), 0).show();
                        objArr5 = new Object[10];
                        objArr5[c3] = new int[]{i40};
                        objArr5[8] = new int[]{i41};
                        objArr5[c2] = new int[1];
                        int i319 = ((int[]) objArr4[c2])[0];
                        int i410 = ((int[]) objArr4[c3])[0];
                        int i411 = ((int[]) objArr4[8])[0];
                        String str115 = (String) objArr4[c4];
                        String str116 = (String) objArr4[3];
                        String str117 = (String) objArr4[7];
                        String str118 = (String) objArr4[1];
                        String str119 = (String) objArr4[0];
                        String str210 = (String) objArr4[c10];
                        String str211 = (String) objArr4[c5];
                        objArr5[c4] = str115;
                        objArr5[3] = str116;
                        objArr5[7] = str117;
                        objArr5[1] = str118;
                        objArr5[0] = str119;
                        objArr5[c10] = str210;
                        objArr5[c5] = str211;
                        int iIdentityHashCode6 = System.identityHashCode(this);
                        int i412 = ~((-46748307) | iIdentityHashCode6);
                        int i413 = ~iIdentityHashCode6;
                        int i414 = i319 + (-1552578194) + ((i412 | (~(987758578 | i413))) * (-406)) + ((~((-46137859) | i413)) * (-406)) + (((~(iIdentityHashCode6 | (-941620721))) | (~(46748306 | i413))) * 406);
                        int i415 = (i414 << 13) ^ i414;
                        int i416 = i415 ^ (i415 >>> 17);
                        ((int[]) objArr5[c2])[0] = i416 ^ (i416 << 5);
                    }
                    Context context2 = this.context;
                    d dVar3 = this.deviceHelper;
                    com.assaabloy.mobilekeys.api.internal.c.d dVar4 = this.networkStateChecker;
                    ApiConfiguration apiConfiguration2 = this.apiConfiguration;
                    com.assaabloy.mobilekeys.api.internal.statistics.k[] kVarArr2 = new com.assaabloy.mobilekeys.api.internal.statistics.k[3];
                    kVarArr2[0] = new t();
                    kVarArr2[1] = new com.assaabloy.mobilekeys.api.internal.statistics.g(this.context, strApplicationId, this.deviceHelper, this.networkStateChecker);
                    int i417 = ((int[]) objArr11[c5])[0];
                    int i418 = i417 * i417;
                    int i419 = -(1499016279 * i417);
                    int i510 = (i418 & i419) + (i418 | i419);
                    int i511 = -(i417 * (-958314965));
                    int i512 = ((i510 ^ i511) + ((i511 & i510) << 1)) - (-629670529);
                    int i513 = i512 >> 16;
                    int i514 = (((-131071) & i513) + (i513 | (-131071))) / 65536;
                    int i515 = ((i514 | 1) << 1) - (i514 ^ 1);
                    int i516 = -(((((i512 >> 29) - 15) / 8) + 1) ^ ((i512 ^ i515) + ((i515 & i512) << 1)));
                    int i517 = ((i516 | 1) << 1) - (i516 ^ 1);
                    int i518 = i517 >> 19;
                    int i519 = ((((i518 | (-16383)) << 1) - (i518 ^ (-16383))) / 8192) + 1;
                    int i610 = ((int[]) objArr5[c2])[0];
                    int i611 = ((i610 * i610) - (~(-(1058513656 * i610)))) - 1;
                    int i612 = -(i610 * (-1078764944));
                    int i613 = (i611 ^ i612) + ((i612 & i611) << 1);
                    int i614 = ((i613 | (-792875376)) << 1) - ((-792875376) ^ i613);
                    int i615 = (((i614 >> 25) - 255) / 128) + 1;
                    int i616 = ((i614 | i615) << 1) - (i615 ^ i614);
                    int i617 = i614 >> 16;
                    int i618 = (((-131071) ^ i617) + ((i617 & (-131071)) << 1)) / 65536;
                    int i619 = -((((i618 | 1) << 1) - (i618 ^ 1)) ^ i616);
                    int i76 = ((i619 | 6) << 1) - (i619 ^ 6);
                    int i77 = i76 >> 20;
                    int i78 = ((i77 & (-8191)) + (i77 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                    int i79 = (i78 & 1) + (i78 | 1);
                    kVarArr2[(1805797 / (((-(((i519 | 1) << 1) - (i519 ^ 1))) & i517) * 1883)) + ((-2687256) / (((-((i79 ^ 1) + ((i79 & 1) << 1))) & i76) * 468))] = new com.assaabloy.mobilekeys.api.internal.statistics.j();
                    return new com.assaabloy.mobilekeys.api.internal.statistics.i(context2, dVar3, dVar4, strApplicationId, apiConfiguration2, cVar, Arrays.asList(kVarArr2), this.dGHelper);
                    Object[] objArr20 = new Object[1];
                    f("\uffff\u0014\uffffￌ\n\uffff\f\u0005ￌ\ufff1\u0017\u0011\u0012\u0003\u000b\b", 16 - View.MeasureSpec.getMode(0), false, 14 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 261 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr20);
                    Class<?> cls4 = Class.forName((String) objArr20[0]);
                    Object[] objArr21 = new Object[1];
                    f("\r\u0002\uffdd\t\ufffe\uffff\u0003\ufffe\uffff\b\u000e\u0003\u000e\u0013￢\ufffb", View.MeasureSpec.getSize(0) + 16, false, 6 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)) + 265, objArr21);
                    int iIntValue = ((Integer) cls4.getMethod((String) objArr21[0], Object.class).invoke(null, this)).intValue();
                    Object[] objArr22 = new Object[i11];
                    objArr22[c5] = -913559346;
                    objArr22[1] = 0;
                    objArr22[0] = Integer.valueOf(iIntValue);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                    if (objE4 == null) {
                        int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1217;
                        int longPressTimeout2 = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        char c13 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        byte b12 = (byte) 0;
                        Object[] objArr23 = new Object[1];
                        k((byte) 7, b12, b12, objArr23);
                        String str31 = (String) objArr23[0];
                        Class cls5 = Integer.TYPE;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop, longPressTimeout2, c13, -1463968880, false, str31, new Class[]{cls5, cls5, cls5});
                    }
                    objArr4 = (Object[]) ((Method) objE4).invoke(null, objArr22);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                    if (objE5 == null) {
                        int i80 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > j2 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j2 ? 0 : -1));
                        int i81 = (SystemClock.uptimeMillis() > j2 ? 1 : (SystemClock.uptimeMillis() == j2 ? 0 : -1)) + 18;
                        char cMyTid = (char) (Process.myTid() >> 22);
                        byte length4 = (byte) $$a.length;
                        byte b13 = (byte) (length4 - 4);
                        Object[] objArr24 = new Object[1];
                        k(length4, b13, b13, objArr24);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(i80, i81, cMyTid, 1662870441, false, (String) objArr24[0], null);
                    }
                    ((Field) objE5).set(null, objArr4);
                    Object[] objArr25 = new Object[1];
                    f("\u0006\f\u000f\u0001\u000b\ufffe\b\u0000\f\t￠\n\u0002\u0011\u0010\u0016\ufff0ￋ\u0010\fￋ\u0001", ExpandableListView.getPackedPositionGroup(j2) + 22, true, 6 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 262, objArr25);
                    Class<?> cls6 = Class.forName((String) objArr25[0]);
                    Object[] objArr26 = new Object[1];
                    f("\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�\ufffe\f\t\ufffa", 15 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), true, 2 - View.MeasureSpec.makeMeasureSpec(0, 0), (ViewConfiguration.getLongPressTimeout() >> 16) + 266, objArr26);
                    Long lValueOf = Long.valueOf(((Long) cls6.getDeclaredMethod((String) objArr26[0], null).invoke(null, null)).longValue());
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE6 == null) {
                        int iNormalizeMetaState = 1217 - KeyEvent.normalizeMetaState(0);
                        int pressedStateDuration = 19 - (ViewConfiguration.getPressedStateDuration() >> 16);
                        char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                        byte b14 = (byte) 0;
                        Object[] objArr27 = new Object[1];
                        k((byte) 8, b14, b14, objArr27);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState, pressedStateDuration, modifierMetaStateMask, 1663354293, false, (String) objArr27[0], null);
                    }
                    ((Field) objE6).set(null, lValueOf);
                    i4 = ((int[]) objArr4[8])[0];
                    i5 = ((int[]) objArr4[c3])[0];
                    if (i5 == i4) {
                        h = (i + 69) % 128;
                        objArr5 = new Object[10];
                        objArr5[c3] = new int[]{i314};
                        objArr5[8] = new int[]{i315};
                        objArr5[c2] = new int[1];
                        int i3110 = ((int[]) objArr4[c2])[0];
                        int i3111 = ((int[]) objArr4[c3])[0];
                        int i3112 = ((int[]) objArr4[8])[0];
                        String str212 = (String) objArr4[c4];
                        String str32 = (String) objArr4[3];
                        String str1110 = (String) objArr4[7];
                        String str1111 = (String) objArr4[1];
                        String str1112 = (String) objArr4[0];
                        String str1113 = (String) objArr4[c10];
                        String str1114 = (String) objArr4[c5];
                        objArr5[c4] = str212;
                        objArr5[3] = str32;
                        objArr5[7] = str1110;
                        objArr5[1] = str1111;
                        objArr5[0] = str1112;
                        objArr5[c10] = str1113;
                        objArr5[c5] = str1114;
                        int iIdentityHashCode7 = System.identityHashCode(this);
                        int i3113 = i3110 + (-297158206) + (((~(935325689 | iIdentityHashCode7)) | 53043337) * (-756)) + (((~iIdentityHashCode7) | 935325689) * 756);
                        int i3114 = (i3113 << 13) ^ i3113;
                        int i3115 = i3114 ^ (i3114 >>> 17);
                        ((int[]) objArr5[c2])[0] = i3115 ^ (i3115 << 5);
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add((String) objArr4[c4]);
                        arrayList3.add((String) objArr4[3]);
                        arrayList3.add((String) objArr4[7]);
                        arrayList3.add((String) objArr4[1]);
                        arrayList3.add((String) objArr4[0]);
                        arrayList3.add((String) objArr4[c10]);
                        arrayList3.add((String) objArr4[c5]);
                        Toast.makeText((Context) null, i5 / (((i5 - 1) * i5) % 2), 0).show();
                        objArr5 = new Object[10];
                        objArr5[c3] = new int[]{i410};
                        objArr5[8] = new int[]{i411};
                        objArr5[c2] = new int[1];
                        int i3116 = ((int[]) objArr4[c2])[0];
                        int i4110 = ((int[]) objArr4[c3])[0];
                        int i4111 = ((int[]) objArr4[8])[0];
                        String str1115 = (String) objArr4[c4];
                        String str1116 = (String) objArr4[3];
                        String str1117 = (String) objArr4[7];
                        String str1118 = (String) objArr4[1];
                        String str1119 = (String) objArr4[0];
                        String str213 = (String) objArr4[c10];
                        String str214 = (String) objArr4[c5];
                        objArr5[c4] = str1115;
                        objArr5[3] = str1116;
                        objArr5[7] = str1117;
                        objArr5[1] = str1118;
                        objArr5[0] = str1119;
                        objArr5[c10] = str213;
                        objArr5[c5] = str214;
                        int iIdentityHashCode8 = System.identityHashCode(this);
                        int i4112 = ~((-46748307) | iIdentityHashCode8);
                        int i4113 = ~iIdentityHashCode8;
                        int i4114 = i3116 + (-1552578194) + ((i4112 | (~(987758578 | i4113))) * (-406)) + ((~((-46137859) | i4113)) * (-406)) + (((~(iIdentityHashCode8 | (-941620721))) | (~(46748306 | i4113))) * 406);
                        int i4115 = (i4114 << 13) ^ i4114;
                        int i4116 = i4115 ^ (i4115 >>> 17);
                        ((int[]) objArr5[c2])[0] = i4116 ^ (i4116 << 5);
                    }
                    Context context3 = this.context;
                    d dVar5 = this.deviceHelper;
                    com.assaabloy.mobilekeys.api.internal.c.d dVar6 = this.networkStateChecker;
                    ApiConfiguration apiConfiguration3 = this.apiConfiguration;
                    com.assaabloy.mobilekeys.api.internal.statistics.k[] kVarArr3 = new com.assaabloy.mobilekeys.api.internal.statistics.k[3];
                    kVarArr3[0] = new t();
                    kVarArr3[1] = new com.assaabloy.mobilekeys.api.internal.statistics.g(this.context, strApplicationId, this.deviceHelper, this.networkStateChecker);
                    int i4117 = ((int[]) objArr11[c5])[0];
                    int i4118 = i4117 * i4117;
                    int i4119 = -(1499016279 * i4117);
                    int i5110 = (i4118 & i4119) + (i4118 | i4119);
                    int i5111 = -(i4117 * (-958314965));
                    int i5112 = ((i5110 ^ i5111) + ((i5111 & i5110) << 1)) - (-629670529);
                    int i5113 = i5112 >> 16;
                    int i5114 = (((-131071) & i5113) + (i5113 | (-131071))) / 65536;
                    int i5115 = ((i5114 | 1) << 1) - (i5114 ^ 1);
                    int i5116 = -(((((i5112 >> 29) - 15) / 8) + 1) ^ ((i5112 ^ i5115) + ((i5115 & i5112) << 1)));
                    int i5117 = ((i5116 | 1) << 1) - (i5116 ^ 1);
                    int i5118 = i5117 >> 19;
                    int i5119 = ((((i5118 | (-16383)) << 1) - (i5118 ^ (-16383))) / 8192) + 1;
                    int i6110 = ((int[]) objArr5[c2])[0];
                    int i6111 = ((i6110 * i6110) - (~(-(1058513656 * i6110)))) - 1;
                    int i6112 = -(i6110 * (-1078764944));
                    int i6113 = (i6111 ^ i6112) + ((i6112 & i6111) << 1);
                    int i6114 = ((i6113 | (-792875376)) << 1) - ((-792875376) ^ i6113);
                    int i6115 = (((i6114 >> 25) - 255) / 128) + 1;
                    int i6116 = ((i6114 | i6115) << 1) - (i6115 ^ i6114);
                    int i6117 = i6114 >> 16;
                    int i6118 = (((-131071) ^ i6117) + ((i6117 & (-131071)) << 1)) / 65536;
                    int i6119 = -((((i6118 | 1) << 1) - (i6118 ^ 1)) ^ i6116);
                    int i710 = ((i6119 | 6) << 1) - (i6119 ^ 6);
                    int i711 = i710 >> 20;
                    int i712 = ((i711 & (-8191)) + (i711 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                    int i713 = (i712 & 1) + (i712 | 1);
                    kVarArr3[(1805797 / (((-(((i5119 | 1) << 1) - (i5119 ^ 1))) & i5117) * 1883)) + ((-2687256) / (((-((i713 ^ 1) + ((i713 & 1) << 1))) & i710) * 468))] = new com.assaabloy.mobilekeys.api.internal.statistics.j();
                    return new com.assaabloy.mobilekeys.api.internal.statistics.i(context3, dVar5, dVar6, strApplicationId, apiConfiguration3, cVar, Arrays.asList(kVarArr3), this.dGHelper);
                }
                Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE9 == null) {
                    int maximumFlingVelocity = 1293 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 19;
                    j2 = 0;
                    char cResolveSize = (char) View.resolveSize(0, 0);
                    byte length5 = (byte) $$a.length;
                    c2 = '\t';
                    byte b15 = (byte) (length5 - 4);
                    Object[] objArr28 = new Object[1];
                    k(length5, b15, b15, objArr28);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(maximumFlingVelocity, threadPriority, cResolveSize, 844058451, false, (String) objArr28[0], null);
                } else {
                    j2 = 0;
                    c2 = '\t';
                }
                j3 = ((Field) objE9).getLong(null);
                int i82 = 44 / 0;
                if (j3 != -1) {
                    j4 = j3 + 1926;
                    Object[] objArr29 = new Object[1];
                    f("\u0006\f\u000f\u0001\u000b\ufffe\b\u0000\f\t￠\n\u0002\u0011\u0010\u0016\ufff0ￋ\u0010\fￋ\u0001", ((byte) KeyEvent.getModifierMetaStateMask()) + 23, true, Color.argb(0, 0, 0, 0) + 6, 262 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr29);
                    cls = Class.forName((String) objArr29[0]);
                    objArr = new Object[1];
                    f("\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�\ufffe\f\t\ufffa", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 16, true, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1, 266 - Color.red(0), objArr);
                    if (j4 >= ((Long) cls.getDeclaredMethod((String) objArr[0], null).invoke(null, null)).longValue()) {
                        h = (i + 9) % 128;
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                        if (objE == null) {
                            int iCombineMeasuredStates2 = 1293 - View.combineMeasuredStates(0, 0);
                            int iLastIndexOf2 = 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                            char scrollBarSize2 = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                            byte b16 = (byte) 0;
                            Object[] objArr30 = new Object[1];
                            k((byte) 8, b16, b16, objArr30);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates2, iLastIndexOf2, scrollBarSize2, 899096927, false, (String) objArr30[0], null);
                        }
                        Object[] objArr110 = (Object[]) ((Field) objE).get(null);
                        objArr2 = new Object[]{new int[]{i12}, new int[]{i13}, new int[1]};
                        int i110 = ((int[]) objArr110[0])[0];
                        int i111 = ((int[]) objArr110[1])[0];
                        int iIdentityHashCode9 = System.identityHashCode(this);
                        int i112 = 1281883580 + ((iIdentityHashCode9 | 728240042) * (-50));
                        int i113 = ~((-591924355) | iIdentityHashCode9);
                        int i114 = ~iIdentityHashCode9;
                        int i115 = ((i112 + (((~(i114 | 736645055)) | i113) * 50)) + (((~(i114 | 728240042)) | ((~(144720701 | i114)) | (-736645056))) * 50)) - 460903877;
                        int i116 = (i115 << 13) ^ i115;
                        int i117 = i116 ^ (i116 >>> 17);
                        ((int[]) objArr2[2])[0] = i117 ^ (i117 << 5);
                        c5 = 2;
                        i11 = 3;
                    }
                }
                obj = objArr2[1];
                i2 = ((int[]) obj)[0];
                obj2 = objArr2[0];
                if (((int[]) obj2)[0] != i2) {
                    throw null;
                }
                Object[] objArr111 = {new int[1], new int[1], new int[1]};
                int i214 = ((int[]) objArr2[c5])[0];
                int i215 = ((int[]) obj2)[0];
                int i216 = ((int[]) obj)[0];
                ((int[]) objArr111[0])[0] = i215;
                ((int[]) objArr111[1])[0] = i216;
                int iIdentityHashCode10 = System.identityHashCode(this);
                int i217 = i214 + 1117202712 + (((~((-591921154) | iIdentityHashCode10)) | (~((~iIdentityHashCode10) | (-8401813)))) * (-318)) + (((~(662340673 | iIdentityHashCode10)) | (-670742486)) * (-318)) + (((~(iIdentityHashCode10 | (-662340674))) | 78821332) * 318);
                int i218 = (i217 << 13) ^ i217;
                int i219 = i218 ^ (i218 >>> 17);
                ((int[]) objArr111[c5])[0] = i219 ^ (i219 << 5);
                i3 = h + 85;
                i = i3 % 128;
                try {
                    if (i3 % 2 != 0) {
                        c3 = 4;
                        c4 = 5;
                        assertInitialized();
                        strApplicationId = this.apiConfiguration.applicationId();
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                        if (objE2 == null) {
                            int packedPositionType2 = 1217 - ExpandableListView.getPackedPositionType(j2);
                            int longPressTimeout3 = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
                            char cIndexOf2 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                            byte b17 = (byte) 0;
                            Object[] objArr112 = new Object[1];
                            k((byte) 8, b17, b17, objArr112);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType2, longPressTimeout3, cIndexOf2, 1663354293, false, (String) objArr112[0], null);
                        }
                        j5 = ((Field) objE2).getLong(null);
                        if (j5 != -1) {
                            j10 = j5 + 1980;
                            Object[] objArr113 = new Object[1];
                            f("\u0006\f\u000f\u0001\u000b\ufffe\b\u0000\f\t￠\n\u0002\u0011\u0010\u0016\ufff0ￋ\u0010\fￋ\u0001", ExpandableListView.getPackedPositionGroup(j2) + 22, true, 5 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 262 - Color.argb(0, 0, 0, 0), objArr113);
                            cls2 = Class.forName((String) objArr113[0]);
                            objArr3 = new Object[1];
                            f("\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�\ufffe\f\t\ufffa", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 15, true, 2 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 267 - (SystemClock.elapsedRealtimeNanos() > j2 ? 1 : (SystemClock.elapsedRealtimeNanos() == j2 ? 0 : -1)), objArr3);
                            if (j10 >= ((Long) cls2.getDeclaredMethod((String) objArr3[0], null).invoke(null, null)).longValue()) {
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                                if (objE3 == null) {
                                    int offsetBefore3 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1217;
                                    int i2110 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                                    char tapTimeout3 = (char) (ViewConfiguration.getTapTimeout() >> 16);
                                    byte length6 = (byte) $$a.length;
                                    byte b18 = (byte) (length6 - 4);
                                    Object[] objArr114 = new Object[1];
                                    k(length6, b18, b18, objArr114);
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore3, i2110, tapTimeout3, 1662870441, false, (String) objArr114[0], null);
                                }
                                Object[] objArr115 = (Object[]) ((Field) objE3).get(null);
                                objArr4 = new Object[10];
                                objArr4[c3] = new int[]{i211};
                                objArr4[8] = new int[]{i212};
                                objArr4[c2] = new int[1];
                                int i2111 = ((int[]) objArr115[c3])[0];
                                int i2112 = ((int[]) objArr115[8])[0];
                                String str215 = (String) objArr115[c4];
                                String str216 = (String) objArr115[i11];
                                String str217 = (String) objArr115[7];
                                String str218 = (String) objArr115[1];
                                String str219 = (String) objArr115[0];
                                String str220 = (String) objArr115[c10];
                                String str221 = (String) objArr115[c5];
                                objArr4[c4] = str215;
                                objArr4[i11] = str216;
                                objArr4[7] = str217;
                                objArr4[1] = str218;
                                objArr4[0] = str219;
                                objArr4[c10] = str220;
                                objArr4[c5] = str221;
                                int i2113 = ~(System.identityHashCode(this) | 232303853);
                                int i3117 = (((-790801326) + (((-756065174) | i2113) * (-220))) + ((i2113 | (-769175550)) * 220)) - 545073570;
                                int i3118 = (i3117 << 13) ^ i3117;
                                int i3119 = i3118 ^ (i3118 >>> 17);
                                ((int[]) objArr4[c2])[0] = i3119 ^ (i3119 << 5);
                            }
                        }
                        i4 = ((int[]) objArr4[8])[0];
                        i5 = ((int[]) objArr4[c3])[0];
                        if (i5 == i4) {
                            h = (i + 69) % 128;
                            objArr5 = new Object[10];
                            objArr5[c3] = new int[]{i3111};
                            objArr5[8] = new int[]{i3112};
                            objArr5[c2] = new int[1];
                            int i31110 = ((int[]) objArr4[c2])[0];
                            int i31111 = ((int[]) objArr4[c3])[0];
                            int i31112 = ((int[]) objArr4[8])[0];
                            String str2110 = (String) objArr4[c4];
                            String str33 = (String) objArr4[3];
                            String str11110 = (String) objArr4[7];
                            String str11111 = (String) objArr4[1];
                            String str11112 = (String) objArr4[0];
                            String str11113 = (String) objArr4[c10];
                            String str11114 = (String) objArr4[c5];
                            objArr5[c4] = str2110;
                            objArr5[3] = str33;
                            objArr5[7] = str11110;
                            objArr5[1] = str11111;
                            objArr5[0] = str11112;
                            objArr5[c10] = str11113;
                            objArr5[c5] = str11114;
                            int iIdentityHashCode11 = System.identityHashCode(this);
                            int i31113 = i31110 + (-297158206) + (((~(935325689 | iIdentityHashCode11)) | 53043337) * (-756)) + (((~iIdentityHashCode11) | 935325689) * 756);
                            int i31114 = (i31113 << 13) ^ i31113;
                            int i31115 = i31114 ^ (i31114 >>> 17);
                            ((int[]) objArr5[c2])[0] = i31115 ^ (i31115 << 5);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add((String) objArr4[c4]);
                            arrayList4.add((String) objArr4[3]);
                            arrayList4.add((String) objArr4[7]);
                            arrayList4.add((String) objArr4[1]);
                            arrayList4.add((String) objArr4[0]);
                            arrayList4.add((String) objArr4[c10]);
                            arrayList4.add((String) objArr4[c5]);
                            Toast.makeText((Context) null, i5 / (((i5 - 1) * i5) % 2), 0).show();
                            objArr5 = new Object[10];
                            objArr5[c3] = new int[]{i4110};
                            objArr5[8] = new int[]{i4111};
                            objArr5[c2] = new int[1];
                            int i31116 = ((int[]) objArr4[c2])[0];
                            int i41110 = ((int[]) objArr4[c3])[0];
                            int i41111 = ((int[]) objArr4[8])[0];
                            String str11115 = (String) objArr4[c4];
                            String str11116 = (String) objArr4[3];
                            String str11117 = (String) objArr4[7];
                            String str11118 = (String) objArr4[1];
                            String str11119 = (String) objArr4[0];
                            String str2111 = (String) objArr4[c10];
                            String str2112 = (String) objArr4[c5];
                            objArr5[c4] = str11115;
                            objArr5[3] = str11116;
                            objArr5[7] = str11117;
                            objArr5[1] = str11118;
                            objArr5[0] = str11119;
                            objArr5[c10] = str2111;
                            objArr5[c5] = str2112;
                            int iIdentityHashCode12 = System.identityHashCode(this);
                            int i41112 = ~((-46748307) | iIdentityHashCode12);
                            int i41113 = ~iIdentityHashCode12;
                            int i41114 = i31116 + (-1552578194) + ((i41112 | (~(987758578 | i41113))) * (-406)) + ((~((-46137859) | i41113)) * (-406)) + (((~(iIdentityHashCode12 | (-941620721))) | (~(46748306 | i41113))) * 406);
                            int i41115 = (i41114 << 13) ^ i41114;
                            int i41116 = i41115 ^ (i41115 >>> 17);
                            ((int[]) objArr5[c2])[0] = i41116 ^ (i41116 << 5);
                        }
                        Context context4 = this.context;
                        d dVar7 = this.deviceHelper;
                        com.assaabloy.mobilekeys.api.internal.c.d dVar8 = this.networkStateChecker;
                        ApiConfiguration apiConfiguration4 = this.apiConfiguration;
                        com.assaabloy.mobilekeys.api.internal.statistics.k[] kVarArr4 = new com.assaabloy.mobilekeys.api.internal.statistics.k[3];
                        kVarArr4[0] = new t();
                        kVarArr4[1] = new com.assaabloy.mobilekeys.api.internal.statistics.g(this.context, strApplicationId, this.deviceHelper, this.networkStateChecker);
                        int i41117 = ((int[]) objArr111[c5])[0];
                        int i41118 = i41117 * i41117;
                        int i41119 = -(1499016279 * i41117);
                        int i51110 = (i41118 & i41119) + (i41118 | i41119);
                        int i51111 = -(i41117 * (-958314965));
                        int i51112 = ((i51110 ^ i51111) + ((i51111 & i51110) << 1)) - (-629670529);
                        int i51113 = i51112 >> 16;
                        int i51114 = (((-131071) & i51113) + (i51113 | (-131071))) / 65536;
                        int i51115 = ((i51114 | 1) << 1) - (i51114 ^ 1);
                        int i51116 = -(((((i51112 >> 29) - 15) / 8) + 1) ^ ((i51112 ^ i51115) + ((i51115 & i51112) << 1)));
                        int i51117 = ((i51116 | 1) << 1) - (i51116 ^ 1);
                        int i51118 = i51117 >> 19;
                        int i51119 = ((((i51118 | (-16383)) << 1) - (i51118 ^ (-16383))) / 8192) + 1;
                        int i61110 = ((int[]) objArr5[c2])[0];
                        int i61111 = ((i61110 * i61110) - (~(-(1058513656 * i61110)))) - 1;
                        int i61112 = -(i61110 * (-1078764944));
                        int i61113 = (i61111 ^ i61112) + ((i61112 & i61111) << 1);
                        int i61114 = ((i61113 | (-792875376)) << 1) - ((-792875376) ^ i61113);
                        int i61115 = (((i61114 >> 25) - 255) / 128) + 1;
                        int i61116 = ((i61114 | i61115) << 1) - (i61115 ^ i61114);
                        int i61117 = i61114 >> 16;
                        int i61118 = (((-131071) ^ i61117) + ((i61117 & (-131071)) << 1)) / 65536;
                        int i61119 = -((((i61118 | 1) << 1) - (i61118 ^ 1)) ^ i61116);
                        int i714 = ((i61119 | 6) << 1) - (i61119 ^ 6);
                        int i715 = i714 >> 20;
                        int i716 = ((i715 & (-8191)) + (i715 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                        int i717 = (i716 & 1) + (i716 | 1);
                        kVarArr4[(1805797 / (((-(((i51119 | 1) << 1) - (i51119 ^ 1))) & i51117) * 1883)) + ((-2687256) / (((-((i717 ^ 1) + ((i717 & 1) << 1))) & i714) * 468))] = new com.assaabloy.mobilekeys.api.internal.statistics.j();
                        return new com.assaabloy.mobilekeys.api.internal.statistics.i(context4, dVar7, dVar8, strApplicationId, apiConfiguration4, cVar, Arrays.asList(kVarArr4), this.dGHelper);
                    }
                    assertInitialized();
                    strApplicationId = this.apiConfiguration.applicationId();
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE7 == null) {
                        int i718 = 1217 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                        char c14 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1);
                        byte b19 = (byte) 0;
                        c3 = 4;
                        c4 = 5;
                        Object[] objArr116 = new Object[1];
                        k((byte) 8, b19, b19, objArr116);
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i718, iIndexOf3, c14, 1663354293, false, (String) objArr116[0], null);
                    } else {
                        c3 = 4;
                        c4 = 5;
                    }
                    j5 = ((Field) objE7).getLong(null);
                    int i719 = 95 / 0;
                    if (j5 != -1) {
                        j10 = j5 + 1980;
                        Object[] objArr117 = new Object[1];
                        f("\u0006\f\u000f\u0001\u000b\ufffe\b\u0000\f\t￠\n\u0002\u0011\u0010\u0016\ufff0ￋ\u0010\fￋ\u0001", ExpandableListView.getPackedPositionGroup(j2) + 22, true, 5 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 262 - Color.argb(0, 0, 0, 0), objArr117);
                        cls2 = Class.forName((String) objArr117[0]);
                        objArr3 = new Object[1];
                        f("\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�\ufffe\f\t\ufffa", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 15, true, 2 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 267 - (SystemClock.elapsedRealtimeNanos() > j2 ? 1 : (SystemClock.elapsedRealtimeNanos() == j2 ? 0 : -1)), objArr3);
                        if (j10 >= ((Long) cls2.getDeclaredMethod((String) objArr3[0], null).invoke(null, null)).longValue()) {
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                            if (objE3 == null) {
                                int offsetBefore4 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1217;
                                int i2114 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                                char tapTimeout4 = (char) (ViewConfiguration.getTapTimeout() >> 16);
                                byte length7 = (byte) $$a.length;
                                byte b110 = (byte) (length7 - 4);
                                Object[] objArr118 = new Object[1];
                                k(length7, b110, b110, objArr118);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore4, i2114, tapTimeout4, 1662870441, false, (String) objArr118[0], null);
                            }
                            Object[] objArr119 = (Object[]) ((Field) objE3).get(null);
                            objArr4 = new Object[10];
                            objArr4[c3] = new int[]{i2111};
                            objArr4[8] = new int[]{i2112};
                            objArr4[c2] = new int[1];
                            int i2115 = ((int[]) objArr119[c3])[0];
                            int i2116 = ((int[]) objArr119[8])[0];
                            String str2113 = (String) objArr119[c4];
                            String str2114 = (String) objArr119[i11];
                            String str2115 = (String) objArr119[7];
                            String str2116 = (String) objArr119[1];
                            String str2117 = (String) objArr119[0];
                            String str222 = (String) objArr119[c10];
                            String str223 = (String) objArr119[c5];
                            objArr4[c4] = str2113;
                            objArr4[i11] = str2114;
                            objArr4[7] = str2115;
                            objArr4[1] = str2116;
                            objArr4[0] = str2117;
                            objArr4[c10] = str222;
                            objArr4[c5] = str223;
                            int i2117 = ~(System.identityHashCode(this) | 232303853);
                            int i31117 = (((-790801326) + (((-756065174) | i2117) * (-220))) + ((i2117 | (-769175550)) * 220)) - 545073570;
                            int i31118 = (i31117 << 13) ^ i31117;
                            int i31119 = i31118 ^ (i31118 >>> 17);
                            ((int[]) objArr4[c2])[0] = i31119 ^ (i31119 << 5);
                        }
                    }
                    i4 = ((int[]) objArr4[8])[0];
                    i5 = ((int[]) objArr4[c3])[0];
                    if (i5 == i4) {
                        h = (i + 69) % 128;
                        objArr5 = new Object[10];
                        objArr5[c3] = new int[]{i31111};
                        objArr5[8] = new int[]{i31112};
                        objArr5[c2] = new int[1];
                        int i311110 = ((int[]) objArr4[c2])[0];
                        int i311111 = ((int[]) objArr4[c3])[0];
                        int i311112 = ((int[]) objArr4[8])[0];
                        String str2118 = (String) objArr4[c4];
                        String str34 = (String) objArr4[3];
                        String str111110 = (String) objArr4[7];
                        String str111111 = (String) objArr4[1];
                        String str111112 = (String) objArr4[0];
                        String str111113 = (String) objArr4[c10];
                        String str111114 = (String) objArr4[c5];
                        objArr5[c4] = str2118;
                        objArr5[3] = str34;
                        objArr5[7] = str111110;
                        objArr5[1] = str111111;
                        objArr5[0] = str111112;
                        objArr5[c10] = str111113;
                        objArr5[c5] = str111114;
                        int iIdentityHashCode13 = System.identityHashCode(this);
                        int i311113 = i311110 + (-297158206) + (((~(935325689 | iIdentityHashCode13)) | 53043337) * (-756)) + (((~iIdentityHashCode13) | 935325689) * 756);
                        int i311114 = (i311113 << 13) ^ i311113;
                        int i311115 = i311114 ^ (i311114 >>> 17);
                        ((int[]) objArr5[c2])[0] = i311115 ^ (i311115 << 5);
                    } else {
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add((String) objArr4[c4]);
                        arrayList5.add((String) objArr4[3]);
                        arrayList5.add((String) objArr4[7]);
                        arrayList5.add((String) objArr4[1]);
                        arrayList5.add((String) objArr4[0]);
                        arrayList5.add((String) objArr4[c10]);
                        arrayList5.add((String) objArr4[c5]);
                        Toast.makeText((Context) null, i5 / (((i5 - 1) * i5) % 2), 0).show();
                        objArr5 = new Object[10];
                        objArr5[c3] = new int[]{i41110};
                        objArr5[8] = new int[]{i41111};
                        objArr5[c2] = new int[1];
                        int i311116 = ((int[]) objArr4[c2])[0];
                        int i411110 = ((int[]) objArr4[c3])[0];
                        int i411111 = ((int[]) objArr4[8])[0];
                        String str111115 = (String) objArr4[c4];
                        String str111116 = (String) objArr4[3];
                        String str111117 = (String) objArr4[7];
                        String str111118 = (String) objArr4[1];
                        String str111119 = (String) objArr4[0];
                        String str2119 = (String) objArr4[c10];
                        String str21110 = (String) objArr4[c5];
                        objArr5[c4] = str111115;
                        objArr5[3] = str111116;
                        objArr5[7] = str111117;
                        objArr5[1] = str111118;
                        objArr5[0] = str111119;
                        objArr5[c10] = str2119;
                        objArr5[c5] = str21110;
                        int iIdentityHashCode14 = System.identityHashCode(this);
                        int i411112 = ~((-46748307) | iIdentityHashCode14);
                        int i411113 = ~iIdentityHashCode14;
                        int i411114 = i311116 + (-1552578194) + ((i411112 | (~(987758578 | i411113))) * (-406)) + ((~((-46137859) | i411113)) * (-406)) + (((~(iIdentityHashCode14 | (-941620721))) | (~(46748306 | i411113))) * 406);
                        int i411115 = (i411114 << 13) ^ i411114;
                        int i411116 = i411115 ^ (i411115 >>> 17);
                        ((int[]) objArr5[c2])[0] = i411116 ^ (i411116 << 5);
                    }
                    Context context5 = this.context;
                    d dVar9 = this.deviceHelper;
                    com.assaabloy.mobilekeys.api.internal.c.d dVar10 = this.networkStateChecker;
                    ApiConfiguration apiConfiguration5 = this.apiConfiguration;
                    com.assaabloy.mobilekeys.api.internal.statistics.k[] kVarArr5 = new com.assaabloy.mobilekeys.api.internal.statistics.k[3];
                    kVarArr5[0] = new t();
                    kVarArr5[1] = new com.assaabloy.mobilekeys.api.internal.statistics.g(this.context, strApplicationId, this.deviceHelper, this.networkStateChecker);
                    int i411117 = ((int[]) objArr111[c5])[0];
                    int i411118 = i411117 * i411117;
                    int i411119 = -(1499016279 * i411117);
                    int i511110 = (i411118 & i411119) + (i411118 | i411119);
                    int i511111 = -(i411117 * (-958314965));
                    int i511112 = ((i511110 ^ i511111) + ((i511111 & i511110) << 1)) - (-629670529);
                    int i511113 = i511112 >> 16;
                    int i511114 = (((-131071) & i511113) + (i511113 | (-131071))) / 65536;
                    int i511115 = ((i511114 | 1) << 1) - (i511114 ^ 1);
                    int i511116 = -(((((i511112 >> 29) - 15) / 8) + 1) ^ ((i511112 ^ i511115) + ((i511115 & i511112) << 1)));
                    int i511117 = ((i511116 | 1) << 1) - (i511116 ^ 1);
                    int i511118 = i511117 >> 19;
                    int i511119 = ((((i511118 | (-16383)) << 1) - (i511118 ^ (-16383))) / 8192) + 1;
                    int i611110 = ((int[]) objArr5[c2])[0];
                    int i611111 = ((i611110 * i611110) - (~(-(1058513656 * i611110)))) - 1;
                    int i611112 = -(i611110 * (-1078764944));
                    int i611113 = (i611111 ^ i611112) + ((i611112 & i611111) << 1);
                    int i611114 = ((i611113 | (-792875376)) << 1) - ((-792875376) ^ i611113);
                    int i611115 = (((i611114 >> 25) - 255) / 128) + 1;
                    int i611116 = ((i611114 | i611115) << 1) - (i611115 ^ i611114);
                    int i611117 = i611114 >> 16;
                    int i611118 = (((-131071) ^ i611117) + ((i611117 & (-131071)) << 1)) / 65536;
                    int i611119 = -((((i611118 | 1) << 1) - (i611118 ^ 1)) ^ i611116);
                    int i7110 = ((i611119 | 6) << 1) - (i611119 ^ 6);
                    int i7111 = i7110 >> 20;
                    int i7112 = ((i7111 & (-8191)) + (i7111 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                    int i7113 = (i7112 & 1) + (i7112 | 1);
                    kVarArr5[(1805797 / (((-(((i511119 | 1) << 1) - (i511119 ^ 1))) & i511117) * 1883)) + ((-2687256) / (((-((i7113 ^ 1) + ((i7113 & 1) << 1))) & i7110) * 468))] = new com.assaabloy.mobilekeys.api.internal.statistics.j();
                    return new com.assaabloy.mobilekeys.api.internal.statistics.i(context5, dVar9, dVar10, strApplicationId, apiConfiguration5, cVar, Arrays.asList(kVarArr5), this.dGHelper);
                    Object[] objArr210 = new Object[1];
                    f("\u0006\f\u000f\u0001\u000b\ufffe\b\u0000\f\t￠\n\u0002\u0011\u0010\u0016\ufff0ￋ\u0010\fￋ\u0001", ExpandableListView.getPackedPositionGroup(j2) + 22, true, 6 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 262, objArr210);
                    Class<?> cls7 = Class.forName((String) objArr210[0]);
                    Object[] objArr211 = new Object[1];
                    f("\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�\ufffe\f\t\ufffa", 15 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), true, 2 - View.MeasureSpec.makeMeasureSpec(0, 0), (ViewConfiguration.getLongPressTimeout() >> 16) + 266, objArr211);
                    Long lValueOf2 = Long.valueOf(((Long) cls7.getDeclaredMethod((String) objArr211[0], null).invoke(null, null)).longValue());
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE6 == null) {
                        int iNormalizeMetaState2 = 1217 - KeyEvent.normalizeMetaState(0);
                        int pressedStateDuration2 = 19 - (ViewConfiguration.getPressedStateDuration() >> 16);
                        char modifierMetaStateMask2 = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                        byte b111 = (byte) 0;
                        Object[] objArr212 = new Object[1];
                        k((byte) 8, b111, b111, objArr212);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState2, pressedStateDuration2, modifierMetaStateMask2, 1663354293, false, (String) objArr212[0], null);
                    }
                    ((Field) objE6).set(null, lValueOf2);
                    i4 = ((int[]) objArr4[8])[0];
                    i5 = ((int[]) objArr4[c3])[0];
                    if (i5 == i4) {
                        h = (i + 69) % 128;
                        objArr5 = new Object[10];
                        objArr5[c3] = new int[]{i311111};
                        objArr5[8] = new int[]{i311112};
                        objArr5[c2] = new int[1];
                        int i311117 = ((int[]) objArr4[c2])[0];
                        int i311118 = ((int[]) objArr4[c3])[0];
                        int i311119 = ((int[]) objArr4[8])[0];
                        String str21111 = (String) objArr4[c4];
                        String str35 = (String) objArr4[3];
                        String str1111110 = (String) objArr4[7];
                        String str1111111 = (String) objArr4[1];
                        String str1111112 = (String) objArr4[0];
                        String str1111113 = (String) objArr4[c10];
                        String str1111114 = (String) objArr4[c5];
                        objArr5[c4] = str21111;
                        objArr5[3] = str35;
                        objArr5[7] = str1111110;
                        objArr5[1] = str1111111;
                        objArr5[0] = str1111112;
                        objArr5[c10] = str1111113;
                        objArr5[c5] = str1111114;
                        int iIdentityHashCode15 = System.identityHashCode(this);
                        int i3111110 = i311117 + (-297158206) + (((~(935325689 | iIdentityHashCode15)) | 53043337) * (-756)) + (((~iIdentityHashCode15) | 935325689) * 756);
                        int i3111111 = (i3111110 << 13) ^ i3111110;
                        int i3111112 = i3111111 ^ (i3111111 >>> 17);
                        ((int[]) objArr5[c2])[0] = i3111112 ^ (i3111112 << 5);
                    } else {
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add((String) objArr4[c4]);
                        arrayList6.add((String) objArr4[3]);
                        arrayList6.add((String) objArr4[7]);
                        arrayList6.add((String) objArr4[1]);
                        arrayList6.add((String) objArr4[0]);
                        arrayList6.add((String) objArr4[c10]);
                        arrayList6.add((String) objArr4[c5]);
                        Toast.makeText((Context) null, i5 / (((i5 - 1) * i5) % 2), 0).show();
                        objArr5 = new Object[10];
                        objArr5[c3] = new int[]{i411110};
                        objArr5[8] = new int[]{i411111};
                        objArr5[c2] = new int[1];
                        int i3111113 = ((int[]) objArr4[c2])[0];
                        int i4111110 = ((int[]) objArr4[c3])[0];
                        int i4111111 = ((int[]) objArr4[8])[0];
                        String str1111115 = (String) objArr4[c4];
                        String str1111116 = (String) objArr4[3];
                        String str1111117 = (String) objArr4[7];
                        String str1111118 = (String) objArr4[1];
                        String str1111119 = (String) objArr4[0];
                        String str21112 = (String) objArr4[c10];
                        String str21113 = (String) objArr4[c5];
                        objArr5[c4] = str1111115;
                        objArr5[3] = str1111116;
                        objArr5[7] = str1111117;
                        objArr5[1] = str1111118;
                        objArr5[0] = str1111119;
                        objArr5[c10] = str21112;
                        objArr5[c5] = str21113;
                        int iIdentityHashCode16 = System.identityHashCode(this);
                        int i4111112 = ~((-46748307) | iIdentityHashCode16);
                        int i4111113 = ~iIdentityHashCode16;
                        int i4111114 = i3111113 + (-1552578194) + ((i4111112 | (~(987758578 | i4111113))) * (-406)) + ((~((-46137859) | i4111113)) * (-406)) + (((~(iIdentityHashCode16 | (-941620721))) | (~(46748306 | i4111113))) * 406);
                        int i4111115 = (i4111114 << 13) ^ i4111114;
                        int i4111116 = i4111115 ^ (i4111115 >>> 17);
                        ((int[]) objArr5[c2])[0] = i4111116 ^ (i4111116 << 5);
                    }
                    Context context6 = this.context;
                    d dVar11 = this.deviceHelper;
                    com.assaabloy.mobilekeys.api.internal.c.d dVar12 = this.networkStateChecker;
                    ApiConfiguration apiConfiguration6 = this.apiConfiguration;
                    com.assaabloy.mobilekeys.api.internal.statistics.k[] kVarArr6 = new com.assaabloy.mobilekeys.api.internal.statistics.k[3];
                    kVarArr6[0] = new t();
                    kVarArr6[1] = new com.assaabloy.mobilekeys.api.internal.statistics.g(this.context, strApplicationId, this.deviceHelper, this.networkStateChecker);
                    int i4111117 = ((int[]) objArr111[c5])[0];
                    int i4111118 = i4111117 * i4111117;
                    int i4111119 = -(1499016279 * i4111117);
                    int i5111110 = (i4111118 & i4111119) + (i4111118 | i4111119);
                    int i5111111 = -(i4111117 * (-958314965));
                    int i5111112 = ((i5111110 ^ i5111111) + ((i5111111 & i5111110) << 1)) - (-629670529);
                    int i5111113 = i5111112 >> 16;
                    int i5111114 = (((-131071) & i5111113) + (i5111113 | (-131071))) / 65536;
                    int i5111115 = ((i5111114 | 1) << 1) - (i5111114 ^ 1);
                    int i5111116 = -(((((i5111112 >> 29) - 15) / 8) + 1) ^ ((i5111112 ^ i5111115) + ((i5111115 & i5111112) << 1)));
                    int i5111117 = ((i5111116 | 1) << 1) - (i5111116 ^ 1);
                    int i5111118 = i5111117 >> 19;
                    int i5111119 = ((((i5111118 | (-16383)) << 1) - (i5111118 ^ (-16383))) / 8192) + 1;
                    int i6111110 = ((int[]) objArr5[c2])[0];
                    int i6111111 = ((i6111110 * i6111110) - (~(-(1058513656 * i6111110)))) - 1;
                    int i6111112 = -(i6111110 * (-1078764944));
                    int i6111113 = (i6111111 ^ i6111112) + ((i6111112 & i6111111) << 1);
                    int i6111114 = ((i6111113 | (-792875376)) << 1) - ((-792875376) ^ i6111113);
                    int i6111115 = (((i6111114 >> 25) - 255) / 128) + 1;
                    int i6111116 = ((i6111114 | i6111115) << 1) - (i6111115 ^ i6111114);
                    int i6111117 = i6111114 >> 16;
                    int i6111118 = (((-131071) ^ i6111117) + ((i6111117 & (-131071)) << 1)) / 65536;
                    int i6111119 = -((((i6111118 | 1) << 1) - (i6111118 ^ 1)) ^ i6111116);
                    int i7114 = ((i6111119 | 6) << 1) - (i6111119 ^ 6);
                    int i7115 = i7114 >> 20;
                    int i7116 = ((i7115 & (-8191)) + (i7115 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                    int i7117 = (i7116 & 1) + (i7116 | 1);
                    kVarArr6[(1805797 / (((-(((i5111119 | 1) << 1) - (i5111119 ^ 1))) & i5111117) * 1883)) + ((-2687256) / (((-((i7117 ^ 1) + ((i7117 & 1) << 1))) & i7114) * 468))] = new com.assaabloy.mobilekeys.api.internal.statistics.j();
                    return new com.assaabloy.mobilekeys.api.internal.statistics.i(context6, dVar11, dVar12, strApplicationId, apiConfiguration6, cVar, Arrays.asList(kVarArr6), this.dGHelper);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
                Object[] objArr213 = new Object[1];
                f("\uffff\u0014\uffffￌ\n\uffff\f\u0005ￌ\ufff1\u0017\u0011\u0012\u0003\u000b\b", 16 - View.MeasureSpec.getMode(0), false, 14 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 261 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr213);
                Class<?> cls8 = Class.forName((String) objArr213[0]);
                Object[] objArr214 = new Object[1];
                f("\r\u0002\uffdd\t\ufffe\uffff\u0003\ufffe\uffff\b\u000e\u0003\u000e\u0013￢\ufffb", View.MeasureSpec.getSize(0) + 16, false, 6 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)) + 265, objArr214);
                int iIntValue2 = ((Integer) cls8.getMethod((String) objArr214[0], Object.class).invoke(null, this)).intValue();
                Object[] objArr215 = new Object[i11];
                objArr215[c5] = -913559346;
                objArr215[1] = 0;
                objArr215[0] = Integer.valueOf(iIntValue2);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE4 == null) {
                    int windowTouchSlop2 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1217;
                    int longPressTimeout4 = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    char c15 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte b112 = (byte) 0;
                    Object[] objArr216 = new Object[1];
                    k((byte) 7, b112, b112, objArr216);
                    String str36 = (String) objArr216[0];
                    Class cls9 = Integer.TYPE;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop2, longPressTimeout4, c15, -1463968880, false, str36, new Class[]{cls9, cls9, cls9});
                }
                objArr4 = (Object[]) ((Method) objE4).invoke(null, objArr215);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE5 == null) {
                    int i83 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > j2 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j2 ? 0 : -1));
                    int i84 = (SystemClock.uptimeMillis() > j2 ? 1 : (SystemClock.uptimeMillis() == j2 ? 0 : -1)) + 18;
                    char cMyTid2 = (char) (Process.myTid() >> 22);
                    byte length8 = (byte) $$a.length;
                    byte b113 = (byte) (length8 - 4);
                    Object[] objArr217 = new Object[1];
                    k(length8, b113, b113, objArr217);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(i83, i84, cMyTid2, 1662870441, false, (String) objArr217[0], null);
                }
                ((Field) objE5).set(null, objArr4);
                Object[] objArr31 = new Object[1];
                f("\u0006\f\u000f\u0001\u000b\ufffe\b\u0000\f\t￠\n\u0002\u0011\u0010\u0016\ufff0ￋ\u0010\fￋ\u0001", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 23, true, 6 - KeyEvent.getDeadChar(0, 0), (SystemClock.elapsedRealtimeNanos() > j2 ? 1 : (SystemClock.elapsedRealtimeNanos() == j2 ? 0 : -1)) + 261, objArr31);
                Class<?> cls10 = Class.forName((String) objArr31[0]);
                Object[] objArr32 = new Object[1];
                f("\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�\ufffe\f\t\ufffa", 15 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), true, 1 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 267, objArr32);
                Long lValueOf3 = Long.valueOf(((Long) cls10.getDeclaredMethod((String) objArr32[0], null).invoke(null, null)).longValue());
                Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE10 == null) {
                    int size = 1293 - View.MeasureSpec.getSize(0);
                    int iIndexOf4 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                    char cBlue = (char) Color.blue(0);
                    byte length9 = (byte) $$a.length;
                    byte b20 = (byte) (length9 - 4);
                    Object[] objArr33 = new Object[1];
                    k(length9, b20, b20, objArr33);
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(size, iIndexOf4, cBlue, 844058451, false, (String) objArr33[0], null);
                }
                ((Field) objE10).set(null, lValueOf3);
                obj = objArr2[1];
                i2 = ((int[]) obj)[0];
                obj2 = objArr2[0];
                if (((int[]) obj2)[0] != i2) {
                    throw null;
                }
                Object[] objArr1110 = {new int[1], new int[1], new int[1]};
                int i2118 = ((int[]) objArr2[c5])[0];
                int i2119 = ((int[]) obj2)[0];
                int i2120 = ((int[]) obj)[0];
                ((int[]) objArr1110[0])[0] = i2119;
                ((int[]) objArr1110[1])[0] = i2120;
                int iIdentityHashCode17 = System.identityHashCode(this);
                int i2121 = i2118 + 1117202712 + (((~((-591921154) | iIdentityHashCode17)) | (~((~iIdentityHashCode17) | (-8401813)))) * (-318)) + (((~(662340673 | iIdentityHashCode17)) | (-670742486)) * (-318)) + (((~(iIdentityHashCode17 | (-662340674))) | 78821332) * 318);
                int i2122 = (i2121 << 13) ^ i2121;
                int i2123 = i2122 ^ (i2122 >>> 17);
                ((int[]) objArr1110[c5])[0] = i2123 ^ (i2123 << 5);
                i3 = h + 85;
                i = i3 % 128;
                if (i3 % 2 != 0) {
                    c3 = 4;
                    c4 = 5;
                    assertInitialized();
                    strApplicationId = this.apiConfiguration.applicationId();
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE2 == null) {
                        int packedPositionType3 = 1217 - ExpandableListView.getPackedPositionType(j2);
                        int longPressTimeout5 = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        char cIndexOf3 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                        byte b114 = (byte) 0;
                        Object[] objArr1111 = new Object[1];
                        k((byte) 8, b114, b114, objArr1111);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType3, longPressTimeout5, cIndexOf3, 1663354293, false, (String) objArr1111[0], null);
                    }
                    j5 = ((Field) objE2).getLong(null);
                    if (j5 != -1) {
                        j10 = j5 + 1980;
                        Object[] objArr1112 = new Object[1];
                        f("\u0006\f\u000f\u0001\u000b\ufffe\b\u0000\f\t￠\n\u0002\u0011\u0010\u0016\ufff0ￋ\u0010\fￋ\u0001", ExpandableListView.getPackedPositionGroup(j2) + 22, true, 5 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 262 - Color.argb(0, 0, 0, 0), objArr1112);
                        cls2 = Class.forName((String) objArr1112[0]);
                        objArr3 = new Object[1];
                        f("\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�\ufffe\f\t\ufffa", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 15, true, 2 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 267 - (SystemClock.elapsedRealtimeNanos() > j2 ? 1 : (SystemClock.elapsedRealtimeNanos() == j2 ? 0 : -1)), objArr3);
                        if (j10 >= ((Long) cls2.getDeclaredMethod((String) objArr3[0], null).invoke(null, null)).longValue()) {
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                            if (objE3 == null) {
                                int offsetBefore5 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1217;
                                int i21110 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                                char tapTimeout5 = (char) (ViewConfiguration.getTapTimeout() >> 16);
                                byte length10 = (byte) $$a.length;
                                byte b115 = (byte) (length10 - 4);
                                Object[] objArr1113 = new Object[1];
                                k(length10, b115, b115, objArr1113);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore5, i21110, tapTimeout5, 1662870441, false, (String) objArr1113[0], null);
                            }
                            Object[] objArr1114 = (Object[]) ((Field) objE3).get(null);
                            objArr4 = new Object[10];
                            objArr4[c3] = new int[]{i2115};
                            objArr4[8] = new int[]{i2116};
                            objArr4[c2] = new int[1];
                            int i21111 = ((int[]) objArr1114[c3])[0];
                            int i21112 = ((int[]) objArr1114[8])[0];
                            String str21114 = (String) objArr1114[c4];
                            String str21115 = (String) objArr1114[i11];
                            String str21116 = (String) objArr1114[7];
                            String str21117 = (String) objArr1114[1];
                            String str21118 = (String) objArr1114[0];
                            String str224 = (String) objArr1114[c10];
                            String str225 = (String) objArr1114[c5];
                            objArr4[c4] = str21114;
                            objArr4[i11] = str21115;
                            objArr4[7] = str21116;
                            objArr4[1] = str21117;
                            objArr4[0] = str21118;
                            objArr4[c10] = str224;
                            objArr4[c5] = str225;
                            int i21113 = ~(System.identityHashCode(this) | 232303853);
                            int i311120 = (((-790801326) + (((-756065174) | i21113) * (-220))) + ((i21113 | (-769175550)) * 220)) - 545073570;
                            int i311121 = (i311120 << 13) ^ i311120;
                            int i311122 = i311121 ^ (i311121 >>> 17);
                            ((int[]) objArr4[c2])[0] = i311122 ^ (i311122 << 5);
                        }
                    }
                    i4 = ((int[]) objArr4[8])[0];
                    i5 = ((int[]) objArr4[c3])[0];
                    if (i5 == i4) {
                        h = (i + 69) % 128;
                        objArr5 = new Object[10];
                        objArr5[c3] = new int[]{i311118};
                        objArr5[8] = new int[]{i311119};
                        objArr5[c2] = new int[1];
                        int i3111114 = ((int[]) objArr4[c2])[0];
                        int i3111115 = ((int[]) objArr4[c3])[0];
                        int i3111116 = ((int[]) objArr4[8])[0];
                        String str21119 = (String) objArr4[c4];
                        String str37 = (String) objArr4[3];
                        String str11111110 = (String) objArr4[7];
                        String str11111111 = (String) objArr4[1];
                        String str11111112 = (String) objArr4[0];
                        String str11111113 = (String) objArr4[c10];
                        String str11111114 = (String) objArr4[c5];
                        objArr5[c4] = str21119;
                        objArr5[3] = str37;
                        objArr5[7] = str11111110;
                        objArr5[1] = str11111111;
                        objArr5[0] = str11111112;
                        objArr5[c10] = str11111113;
                        objArr5[c5] = str11111114;
                        int iIdentityHashCode18 = System.identityHashCode(this);
                        int i3111117 = i3111114 + (-297158206) + (((~(935325689 | iIdentityHashCode18)) | 53043337) * (-756)) + (((~iIdentityHashCode18) | 935325689) * 756);
                        int i3111118 = (i3111117 << 13) ^ i3111117;
                        int i3111119 = i3111118 ^ (i3111118 >>> 17);
                        ((int[]) objArr5[c2])[0] = i3111119 ^ (i3111119 << 5);
                    } else {
                        ArrayList arrayList7 = new ArrayList();
                        arrayList7.add((String) objArr4[c4]);
                        arrayList7.add((String) objArr4[3]);
                        arrayList7.add((String) objArr4[7]);
                        arrayList7.add((String) objArr4[1]);
                        arrayList7.add((String) objArr4[0]);
                        arrayList7.add((String) objArr4[c10]);
                        arrayList7.add((String) objArr4[c5]);
                        Toast.makeText((Context) null, i5 / (((i5 - 1) * i5) % 2), 0).show();
                        objArr5 = new Object[10];
                        objArr5[c3] = new int[]{i4111110};
                        objArr5[8] = new int[]{i4111111};
                        objArr5[c2] = new int[1];
                        int i31111110 = ((int[]) objArr4[c2])[0];
                        int i41111110 = ((int[]) objArr4[c3])[0];
                        int i41111111 = ((int[]) objArr4[8])[0];
                        String str11111115 = (String) objArr4[c4];
                        String str11111116 = (String) objArr4[3];
                        String str11111117 = (String) objArr4[7];
                        String str11111118 = (String) objArr4[1];
                        String str11111119 = (String) objArr4[0];
                        String str211110 = (String) objArr4[c10];
                        String str211111 = (String) objArr4[c5];
                        objArr5[c4] = str11111115;
                        objArr5[3] = str11111116;
                        objArr5[7] = str11111117;
                        objArr5[1] = str11111118;
                        objArr5[0] = str11111119;
                        objArr5[c10] = str211110;
                        objArr5[c5] = str211111;
                        int iIdentityHashCode19 = System.identityHashCode(this);
                        int i41111112 = ~((-46748307) | iIdentityHashCode19);
                        int i41111113 = ~iIdentityHashCode19;
                        int i41111114 = i31111110 + (-1552578194) + ((i41111112 | (~(987758578 | i41111113))) * (-406)) + ((~((-46137859) | i41111113)) * (-406)) + (((~(iIdentityHashCode19 | (-941620721))) | (~(46748306 | i41111113))) * 406);
                        int i41111115 = (i41111114 << 13) ^ i41111114;
                        int i41111116 = i41111115 ^ (i41111115 >>> 17);
                        ((int[]) objArr5[c2])[0] = i41111116 ^ (i41111116 << 5);
                    }
                    Context context7 = this.context;
                    d dVar13 = this.deviceHelper;
                    com.assaabloy.mobilekeys.api.internal.c.d dVar14 = this.networkStateChecker;
                    ApiConfiguration apiConfiguration7 = this.apiConfiguration;
                    com.assaabloy.mobilekeys.api.internal.statistics.k[] kVarArr7 = new com.assaabloy.mobilekeys.api.internal.statistics.k[3];
                    kVarArr7[0] = new t();
                    kVarArr7[1] = new com.assaabloy.mobilekeys.api.internal.statistics.g(this.context, strApplicationId, this.deviceHelper, this.networkStateChecker);
                    int i41111117 = ((int[]) objArr1110[c5])[0];
                    int i41111118 = i41111117 * i41111117;
                    int i41111119 = -(1499016279 * i41111117);
                    int i51111110 = (i41111118 & i41111119) + (i41111118 | i41111119);
                    int i51111111 = -(i41111117 * (-958314965));
                    int i51111112 = ((i51111110 ^ i51111111) + ((i51111111 & i51111110) << 1)) - (-629670529);
                    int i51111113 = i51111112 >> 16;
                    int i51111114 = (((-131071) & i51111113) + (i51111113 | (-131071))) / 65536;
                    int i51111115 = ((i51111114 | 1) << 1) - (i51111114 ^ 1);
                    int i51111116 = -(((((i51111112 >> 29) - 15) / 8) + 1) ^ ((i51111112 ^ i51111115) + ((i51111115 & i51111112) << 1)));
                    int i51111117 = ((i51111116 | 1) << 1) - (i51111116 ^ 1);
                    int i51111118 = i51111117 >> 19;
                    int i51111119 = ((((i51111118 | (-16383)) << 1) - (i51111118 ^ (-16383))) / 8192) + 1;
                    int i61111110 = ((int[]) objArr5[c2])[0];
                    int i61111111 = ((i61111110 * i61111110) - (~(-(1058513656 * i61111110)))) - 1;
                    int i61111112 = -(i61111110 * (-1078764944));
                    int i61111113 = (i61111111 ^ i61111112) + ((i61111112 & i61111111) << 1);
                    int i61111114 = ((i61111113 | (-792875376)) << 1) - ((-792875376) ^ i61111113);
                    int i61111115 = (((i61111114 >> 25) - 255) / 128) + 1;
                    int i61111116 = ((i61111114 | i61111115) << 1) - (i61111115 ^ i61111114);
                    int i61111117 = i61111114 >> 16;
                    int i61111118 = (((-131071) ^ i61111117) + ((i61111117 & (-131071)) << 1)) / 65536;
                    int i61111119 = -((((i61111118 | 1) << 1) - (i61111118 ^ 1)) ^ i61111116);
                    int i7118 = ((i61111119 | 6) << 1) - (i61111119 ^ 6);
                    int i7119 = i7118 >> 20;
                    int i71110 = ((i7119 & (-8191)) + (i7119 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                    int i71111 = (i71110 & 1) + (i71110 | 1);
                    kVarArr7[(1805797 / (((-(((i51111119 | 1) << 1) - (i51111119 ^ 1))) & i51111117) * 1883)) + ((-2687256) / (((-((i71111 ^ 1) + ((i71111 & 1) << 1))) & i7118) * 468))] = new com.assaabloy.mobilekeys.api.internal.statistics.j();
                    return new com.assaabloy.mobilekeys.api.internal.statistics.i(context7, dVar13, dVar14, strApplicationId, apiConfiguration7, cVar, Arrays.asList(kVarArr7), this.dGHelper);
                }
                assertInitialized();
                strApplicationId = this.apiConfiguration.applicationId();
                objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE7 == null) {
                    int i7120 = 1217 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int iIndexOf5 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                    char c16 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1);
                    byte b116 = (byte) 0;
                    c3 = 4;
                    c4 = 5;
                    Object[] objArr1115 = new Object[1];
                    k((byte) 8, b116, b116, objArr1115);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i7120, iIndexOf5, c16, 1663354293, false, (String) objArr1115[0], null);
                } else {
                    c3 = 4;
                    c4 = 5;
                }
                j5 = ((Field) objE7).getLong(null);
                int i7121 = 95 / 0;
                if (j5 != -1) {
                    j10 = j5 + 1980;
                    Object[] objArr1116 = new Object[1];
                    f("\u0006\f\u000f\u0001\u000b\ufffe\b\u0000\f\t￠\n\u0002\u0011\u0010\u0016\ufff0ￋ\u0010\fￋ\u0001", ExpandableListView.getPackedPositionGroup(j2) + 22, true, 5 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 262 - Color.argb(0, 0, 0, 0), objArr1116);
                    cls2 = Class.forName((String) objArr1116[0]);
                    objArr3 = new Object[1];
                    f("\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�\ufffe\f\t\ufffa", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 15, true, 2 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 267 - (SystemClock.elapsedRealtimeNanos() > j2 ? 1 : (SystemClock.elapsedRealtimeNanos() == j2 ? 0 : -1)), objArr3);
                    if (j10 >= ((Long) cls2.getDeclaredMethod((String) objArr3[0], null).invoke(null, null)).longValue()) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                        if (objE3 == null) {
                            int offsetBefore6 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1217;
                            int i21114 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                            char tapTimeout6 = (char) (ViewConfiguration.getTapTimeout() >> 16);
                            byte length11 = (byte) $$a.length;
                            byte b117 = (byte) (length11 - 4);
                            Object[] objArr1117 = new Object[1];
                            k(length11, b117, b117, objArr1117);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore6, i21114, tapTimeout6, 1662870441, false, (String) objArr1117[0], null);
                        }
                        Object[] objArr1118 = (Object[]) ((Field) objE3).get(null);
                        objArr4 = new Object[10];
                        objArr4[c3] = new int[]{i21111};
                        objArr4[8] = new int[]{i21112};
                        objArr4[c2] = new int[1];
                        int i21115 = ((int[]) objArr1118[c3])[0];
                        int i21116 = ((int[]) objArr1118[8])[0];
                        String str211112 = (String) objArr1118[c4];
                        String str211113 = (String) objArr1118[i11];
                        String str211114 = (String) objArr1118[7];
                        String str211115 = (String) objArr1118[1];
                        String str211116 = (String) objArr1118[0];
                        String str226 = (String) objArr1118[c10];
                        String str227 = (String) objArr1118[c5];
                        objArr4[c4] = str211112;
                        objArr4[i11] = str211113;
                        objArr4[7] = str211114;
                        objArr4[1] = str211115;
                        objArr4[0] = str211116;
                        objArr4[c10] = str226;
                        objArr4[c5] = str227;
                        int i21117 = ~(System.identityHashCode(this) | 232303853);
                        int i311123 = (((-790801326) + (((-756065174) | i21117) * (-220))) + ((i21117 | (-769175550)) * 220)) - 545073570;
                        int i311124 = (i311123 << 13) ^ i311123;
                        int i311125 = i311124 ^ (i311124 >>> 17);
                        ((int[]) objArr4[c2])[0] = i311125 ^ (i311125 << 5);
                    }
                }
                i4 = ((int[]) objArr4[8])[0];
                i5 = ((int[]) objArr4[c3])[0];
                if (i5 == i4) {
                    h = (i + 69) % 128;
                    objArr5 = new Object[10];
                    objArr5[c3] = new int[]{i3111115};
                    objArr5[8] = new int[]{i3111116};
                    objArr5[c2] = new int[1];
                    int i31111111 = ((int[]) objArr4[c2])[0];
                    int i31111112 = ((int[]) objArr4[c3])[0];
                    int i31111113 = ((int[]) objArr4[8])[0];
                    String str211117 = (String) objArr4[c4];
                    String str38 = (String) objArr4[3];
                    String str111111110 = (String) objArr4[7];
                    String str111111111 = (String) objArr4[1];
                    String str111111112 = (String) objArr4[0];
                    String str111111113 = (String) objArr4[c10];
                    String str111111114 = (String) objArr4[c5];
                    objArr5[c4] = str211117;
                    objArr5[3] = str38;
                    objArr5[7] = str111111110;
                    objArr5[1] = str111111111;
                    objArr5[0] = str111111112;
                    objArr5[c10] = str111111113;
                    objArr5[c5] = str111111114;
                    int iIdentityHashCode110 = System.identityHashCode(this);
                    int i31111114 = i31111111 + (-297158206) + (((~(935325689 | iIdentityHashCode110)) | 53043337) * (-756)) + (((~iIdentityHashCode110) | 935325689) * 756);
                    int i31111115 = (i31111114 << 13) ^ i31111114;
                    int i31111116 = i31111115 ^ (i31111115 >>> 17);
                    ((int[]) objArr5[c2])[0] = i31111116 ^ (i31111116 << 5);
                } else {
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add((String) objArr4[c4]);
                    arrayList8.add((String) objArr4[3]);
                    arrayList8.add((String) objArr4[7]);
                    arrayList8.add((String) objArr4[1]);
                    arrayList8.add((String) objArr4[0]);
                    arrayList8.add((String) objArr4[c10]);
                    arrayList8.add((String) objArr4[c5]);
                    Toast.makeText((Context) null, i5 / (((i5 - 1) * i5) % 2), 0).show();
                    objArr5 = new Object[10];
                    objArr5[c3] = new int[]{i41111110};
                    objArr5[8] = new int[]{i41111111};
                    objArr5[c2] = new int[1];
                    int i31111117 = ((int[]) objArr4[c2])[0];
                    int i411111110 = ((int[]) objArr4[c3])[0];
                    int i411111111 = ((int[]) objArr4[8])[0];
                    String str111111115 = (String) objArr4[c4];
                    String str111111116 = (String) objArr4[3];
                    String str111111117 = (String) objArr4[7];
                    String str111111118 = (String) objArr4[1];
                    String str111111119 = (String) objArr4[0];
                    String str211118 = (String) objArr4[c10];
                    String str211119 = (String) objArr4[c5];
                    objArr5[c4] = str111111115;
                    objArr5[3] = str111111116;
                    objArr5[7] = str111111117;
                    objArr5[1] = str111111118;
                    objArr5[0] = str111111119;
                    objArr5[c10] = str211118;
                    objArr5[c5] = str211119;
                    int iIdentityHashCode111 = System.identityHashCode(this);
                    int i411111112 = ~((-46748307) | iIdentityHashCode111);
                    int i411111113 = ~iIdentityHashCode111;
                    int i411111114 = i31111117 + (-1552578194) + ((i411111112 | (~(987758578 | i411111113))) * (-406)) + ((~((-46137859) | i411111113)) * (-406)) + (((~(iIdentityHashCode111 | (-941620721))) | (~(46748306 | i411111113))) * 406);
                    int i411111115 = (i411111114 << 13) ^ i411111114;
                    int i411111116 = i411111115 ^ (i411111115 >>> 17);
                    ((int[]) objArr5[c2])[0] = i411111116 ^ (i411111116 << 5);
                }
                Context context8 = this.context;
                d dVar15 = this.deviceHelper;
                com.assaabloy.mobilekeys.api.internal.c.d dVar16 = this.networkStateChecker;
                ApiConfiguration apiConfiguration8 = this.apiConfiguration;
                com.assaabloy.mobilekeys.api.internal.statistics.k[] kVarArr8 = new com.assaabloy.mobilekeys.api.internal.statistics.k[3];
                kVarArr8[0] = new t();
                kVarArr8[1] = new com.assaabloy.mobilekeys.api.internal.statistics.g(this.context, strApplicationId, this.deviceHelper, this.networkStateChecker);
                int i411111117 = ((int[]) objArr1110[c5])[0];
                int i411111118 = i411111117 * i411111117;
                int i411111119 = -(1499016279 * i411111117);
                int i511111110 = (i411111118 & i411111119) + (i411111118 | i411111119);
                int i511111111 = -(i411111117 * (-958314965));
                int i511111112 = ((i511111110 ^ i511111111) + ((i511111111 & i511111110) << 1)) - (-629670529);
                int i511111113 = i511111112 >> 16;
                int i511111114 = (((-131071) & i511111113) + (i511111113 | (-131071))) / 65536;
                int i511111115 = ((i511111114 | 1) << 1) - (i511111114 ^ 1);
                int i511111116 = -(((((i511111112 >> 29) - 15) / 8) + 1) ^ ((i511111112 ^ i511111115) + ((i511111115 & i511111112) << 1)));
                int i511111117 = ((i511111116 | 1) << 1) - (i511111116 ^ 1);
                int i511111118 = i511111117 >> 19;
                int i511111119 = ((((i511111118 | (-16383)) << 1) - (i511111118 ^ (-16383))) / 8192) + 1;
                int i611111110 = ((int[]) objArr5[c2])[0];
                int i611111111 = ((i611111110 * i611111110) - (~(-(1058513656 * i611111110)))) - 1;
                int i611111112 = -(i611111110 * (-1078764944));
                int i611111113 = (i611111111 ^ i611111112) + ((i611111112 & i611111111) << 1);
                int i611111114 = ((i611111113 | (-792875376)) << 1) - ((-792875376) ^ i611111113);
                int i611111115 = (((i611111114 >> 25) - 255) / 128) + 1;
                int i611111116 = ((i611111114 | i611111115) << 1) - (i611111115 ^ i611111114);
                int i611111117 = i611111114 >> 16;
                int i611111118 = (((-131071) ^ i611111117) + ((i611111117 & (-131071)) << 1)) / 65536;
                int i611111119 = -((((i611111118 | 1) << 1) - (i611111118 ^ 1)) ^ i611111116);
                int i71112 = ((i611111119 | 6) << 1) - (i611111119 ^ 6);
                int i71113 = i71112 >> 20;
                int i71114 = ((i71113 & (-8191)) + (i71113 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                int i71115 = (i71114 & 1) + (i71114 | 1);
                kVarArr8[(1805797 / (((-(((i511111119 | 1) << 1) - (i511111119 ^ 1))) & i511111117) * 1883)) + ((-2687256) / (((-((i71115 ^ 1) + ((i71115 & 1) << 1))) & i71112) * 468))] = new com.assaabloy.mobilekeys.api.internal.statistics.j();
                return new com.assaabloy.mobilekeys.api.internal.statistics.i(context8, dVar15, dVar16, strApplicationId, apiConfiguration8, cVar, Arrays.asList(kVarArr8), this.dGHelper);
                Object[] objArr218 = new Object[1];
                f("\uffff\u0014\uffffￌ\n\uffff\f\u0005ￌ\ufff1\u0017\u0011\u0012\u0003\u000b\b", 16 - View.MeasureSpec.getMode(0), false, 14 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 261 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr218);
                Class<?> cls11 = Class.forName((String) objArr218[0]);
                Object[] objArr219 = new Object[1];
                f("\r\u0002\uffdd\t\ufffe\uffff\u0003\ufffe\uffff\b\u000e\u0003\u000e\u0013￢\ufffb", View.MeasureSpec.getSize(0) + 16, false, 6 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)) + 265, objArr219);
                int iIntValue3 = ((Integer) cls11.getMethod((String) objArr219[0], Object.class).invoke(null, this)).intValue();
                Object[] objArr2110 = new Object[i11];
                objArr2110[c5] = -913559346;
                objArr2110[1] = 0;
                objArr2110[0] = Integer.valueOf(iIntValue3);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE4 == null) {
                    int windowTouchSlop3 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1217;
                    int longPressTimeout6 = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    char c17 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte b118 = (byte) 0;
                    Object[] objArr2111 = new Object[1];
                    k((byte) 7, b118, b118, objArr2111);
                    String str39 = (String) objArr2111[0];
                    Class cls12 = Integer.TYPE;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop3, longPressTimeout6, c17, -1463968880, false, str39, new Class[]{cls12, cls12, cls12});
                }
                objArr4 = (Object[]) ((Method) objE4).invoke(null, objArr2110);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE5 == null) {
                    int i85 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > j2 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j2 ? 0 : -1));
                    int i86 = (SystemClock.uptimeMillis() > j2 ? 1 : (SystemClock.uptimeMillis() == j2 ? 0 : -1)) + 18;
                    char cMyTid3 = (char) (Process.myTid() >> 22);
                    byte length12 = (byte) $$a.length;
                    byte b119 = (byte) (length12 - 4);
                    Object[] objArr2112 = new Object[1];
                    k(length12, b119, b119, objArr2112);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(i85, i86, cMyTid3, 1662870441, false, (String) objArr2112[0], null);
                }
                ((Field) objE5).set(null, objArr4);
                Object[] objArr2113 = new Object[1];
                f("\u0006\f\u000f\u0001\u000b\ufffe\b\u0000\f\t￠\n\u0002\u0011\u0010\u0016\ufff0ￋ\u0010\fￋ\u0001", ExpandableListView.getPackedPositionGroup(j2) + 22, true, 6 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 262, objArr2113);
                Class<?> cls13 = Class.forName((String) objArr2113[0]);
                Object[] objArr2114 = new Object[1];
                f("\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�\ufffe\f\t\ufffa", 15 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), true, 2 - View.MeasureSpec.makeMeasureSpec(0, 0), (ViewConfiguration.getLongPressTimeout() >> 16) + 266, objArr2114);
                Long lValueOf4 = Long.valueOf(((Long) cls13.getDeclaredMethod((String) objArr2114[0], null).invoke(null, null)).longValue());
                objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE6 == null) {
                    int iNormalizeMetaState3 = 1217 - KeyEvent.normalizeMetaState(0);
                    int pressedStateDuration3 = 19 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    char modifierMetaStateMask3 = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                    byte b1110 = (byte) 0;
                    Object[] objArr2115 = new Object[1];
                    k((byte) 8, b1110, b1110, objArr2115);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState3, pressedStateDuration3, modifierMetaStateMask3, 1663354293, false, (String) objArr2115[0], null);
                }
                ((Field) objE6).set(null, lValueOf4);
                i4 = ((int[]) objArr4[8])[0];
                i5 = ((int[]) objArr4[c3])[0];
                if (i5 == i4) {
                    h = (i + 69) % 128;
                    objArr5 = new Object[10];
                    objArr5[c3] = new int[]{i31111112};
                    objArr5[8] = new int[]{i31111113};
                    objArr5[c2] = new int[1];
                    int i31111118 = ((int[]) objArr4[c2])[0];
                    int i31111119 = ((int[]) objArr4[c3])[0];
                    int i311111110 = ((int[]) objArr4[8])[0];
                    String str2111110 = (String) objArr4[c4];
                    String str310 = (String) objArr4[3];
                    String str1111111110 = (String) objArr4[7];
                    String str1111111111 = (String) objArr4[1];
                    String str1111111112 = (String) objArr4[0];
                    String str1111111113 = (String) objArr4[c10];
                    String str1111111114 = (String) objArr4[c5];
                    objArr5[c4] = str2111110;
                    objArr5[3] = str310;
                    objArr5[7] = str1111111110;
                    objArr5[1] = str1111111111;
                    objArr5[0] = str1111111112;
                    objArr5[c10] = str1111111113;
                    objArr5[c5] = str1111111114;
                    int iIdentityHashCode112 = System.identityHashCode(this);
                    int i311111111 = i31111118 + (-297158206) + (((~(935325689 | iIdentityHashCode112)) | 53043337) * (-756)) + (((~iIdentityHashCode112) | 935325689) * 756);
                    int i311111112 = (i311111111 << 13) ^ i311111111;
                    int i311111113 = i311111112 ^ (i311111112 >>> 17);
                    ((int[]) objArr5[c2])[0] = i311111113 ^ (i311111113 << 5);
                } else {
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add((String) objArr4[c4]);
                    arrayList9.add((String) objArr4[3]);
                    arrayList9.add((String) objArr4[7]);
                    arrayList9.add((String) objArr4[1]);
                    arrayList9.add((String) objArr4[0]);
                    arrayList9.add((String) objArr4[c10]);
                    arrayList9.add((String) objArr4[c5]);
                    Toast.makeText((Context) null, i5 / (((i5 - 1) * i5) % 2), 0).show();
                    objArr5 = new Object[10];
                    objArr5[c3] = new int[]{i411111110};
                    objArr5[8] = new int[]{i411111111};
                    objArr5[c2] = new int[1];
                    int i311111114 = ((int[]) objArr4[c2])[0];
                    int i4111111110 = ((int[]) objArr4[c3])[0];
                    int i4111111111 = ((int[]) objArr4[8])[0];
                    String str1111111115 = (String) objArr4[c4];
                    String str1111111116 = (String) objArr4[3];
                    String str1111111117 = (String) objArr4[7];
                    String str1111111118 = (String) objArr4[1];
                    String str1111111119 = (String) objArr4[0];
                    String str2111111 = (String) objArr4[c10];
                    String str2111112 = (String) objArr4[c5];
                    objArr5[c4] = str1111111115;
                    objArr5[3] = str1111111116;
                    objArr5[7] = str1111111117;
                    objArr5[1] = str1111111118;
                    objArr5[0] = str1111111119;
                    objArr5[c10] = str2111111;
                    objArr5[c5] = str2111112;
                    int iIdentityHashCode113 = System.identityHashCode(this);
                    int i4111111112 = ~((-46748307) | iIdentityHashCode113);
                    int i4111111113 = ~iIdentityHashCode113;
                    int i4111111114 = i311111114 + (-1552578194) + ((i4111111112 | (~(987758578 | i4111111113))) * (-406)) + ((~((-46137859) | i4111111113)) * (-406)) + (((~(iIdentityHashCode113 | (-941620721))) | (~(46748306 | i4111111113))) * 406);
                    int i4111111115 = (i4111111114 << 13) ^ i4111111114;
                    int i4111111116 = i4111111115 ^ (i4111111115 >>> 17);
                    ((int[]) objArr5[c2])[0] = i4111111116 ^ (i4111111116 << 5);
                }
                Context context9 = this.context;
                d dVar17 = this.deviceHelper;
                com.assaabloy.mobilekeys.api.internal.c.d dVar18 = this.networkStateChecker;
                ApiConfiguration apiConfiguration9 = this.apiConfiguration;
                com.assaabloy.mobilekeys.api.internal.statistics.k[] kVarArr9 = new com.assaabloy.mobilekeys.api.internal.statistics.k[3];
                kVarArr9[0] = new t();
                kVarArr9[1] = new com.assaabloy.mobilekeys.api.internal.statistics.g(this.context, strApplicationId, this.deviceHelper, this.networkStateChecker);
                int i4111111117 = ((int[]) objArr1110[c5])[0];
                int i4111111118 = i4111111117 * i4111111117;
                int i4111111119 = -(1499016279 * i4111111117);
                int i5111111110 = (i4111111118 & i4111111119) + (i4111111118 | i4111111119);
                int i5111111111 = -(i4111111117 * (-958314965));
                int i5111111112 = ((i5111111110 ^ i5111111111) + ((i5111111111 & i5111111110) << 1)) - (-629670529);
                int i5111111113 = i5111111112 >> 16;
                int i5111111114 = (((-131071) & i5111111113) + (i5111111113 | (-131071))) / 65536;
                int i5111111115 = ((i5111111114 | 1) << 1) - (i5111111114 ^ 1);
                int i5111111116 = -(((((i5111111112 >> 29) - 15) / 8) + 1) ^ ((i5111111112 ^ i5111111115) + ((i5111111115 & i5111111112) << 1)));
                int i5111111117 = ((i5111111116 | 1) << 1) - (i5111111116 ^ 1);
                int i5111111118 = i5111111117 >> 19;
                int i5111111119 = ((((i5111111118 | (-16383)) << 1) - (i5111111118 ^ (-16383))) / 8192) + 1;
                int i6111111110 = ((int[]) objArr5[c2])[0];
                int i6111111111 = ((i6111111110 * i6111111110) - (~(-(1058513656 * i6111111110)))) - 1;
                int i6111111112 = -(i6111111110 * (-1078764944));
                int i6111111113 = (i6111111111 ^ i6111111112) + ((i6111111112 & i6111111111) << 1);
                int i6111111114 = ((i6111111113 | (-792875376)) << 1) - ((-792875376) ^ i6111111113);
                int i6111111115 = (((i6111111114 >> 25) - 255) / 128) + 1;
                int i6111111116 = ((i6111111114 | i6111111115) << 1) - (i6111111115 ^ i6111111114);
                int i6111111117 = i6111111114 >> 16;
                int i6111111118 = (((-131071) ^ i6111111117) + ((i6111111117 & (-131071)) << 1)) / 65536;
                int i6111111119 = -((((i6111111118 | 1) << 1) - (i6111111118 ^ 1)) ^ i6111111116);
                int i71116 = ((i6111111119 | 6) << 1) - (i6111111119 ^ 6);
                int i71117 = i71116 >> 20;
                int i71118 = ((i71117 & (-8191)) + (i71117 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                int i71119 = (i71118 & 1) + (i71118 | 1);
                kVarArr9[(1805797 / (((-(((i5111111119 | 1) << 1) - (i5111111119 ^ 1))) & i5111111117) * 1883)) + ((-2687256) / (((-((i71119 ^ 1) + ((i71119 & 1) << 1))) & i71116) * 468))] = new com.assaabloy.mobilekeys.api.internal.statistics.j();
                return new com.assaabloy.mobilekeys.api.internal.statistics.i(context9, dVar17, dVar18, strApplicationId, apiConfiguration9, cVar, Arrays.asList(kVarArr9), this.dGHelper);
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
            Object[] objArr34 = {Integer.valueOf(((Integer) cls3.getMethod((String) objArr6[0], Object.class).invoke(null, this)).intValue()), -460903877};
            Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
            if (objE11 == null) {
                int iLastIndexOf3 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1294;
                int modifierMetaStateMask4 = ((byte) KeyEvent.getModifierMetaStateMask()) + 20;
                char c18 = (char) ((ViewConfiguration.getZoomControlsTimeout() > j2 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j2 ? 0 : -1)) - 1);
                byte b21 = (byte) 0;
                Object[] objArr35 = new Object[1];
                k((byte) 7, b21, b21, objArr35);
                String str40 = (String) objArr35[0];
                Class cls14 = Integer.TYPE;
                objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf3, modifierMetaStateMask4, c18, -753260241, false, str40, new Class[]{cls14, cls14});
            }
            objArr2 = (Object[]) ((Method) objE11).invoke(null, objArr34);
            Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE12 == null) {
                int mode = View.MeasureSpec.getMode(0) + 1293;
                int i87 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 18;
                char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                byte b22 = (byte) 0;
                Object[] objArr36 = new Object[1];
                k((byte) 8, b22, b22, objArr36);
                objE12 = com.assaabloy.mobilekeys.api.internal.e.a(mode, i87, cNormalizeMetaState, 899096927, false, (String) objArr36[0], null);
            }
            ((Field) objE12).set(null, objArr2);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
        Object[] objArr37 = new Object[1];
        f("\uffff\u0014\uffffￌ\n\uffff\f\u0005ￌ\ufff1\u0017\u0011\u0012\u0003\u000b\b", 16 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), false, 15 - View.resolveSizeAndState(0, 0, 0), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 261, objArr37);
        cls3 = Class.forName((String) objArr37[0]);
        objArr6 = new Object[1];
        f("\r\u0002\uffdd\t\ufffe\uffff\u0003\ufffe\uffff\b\u000e\u0003\u000e\u0013￢\ufffb", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 15, false, 6 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 264 - ((byte) KeyEvent.getModifierMetaStateMask()), objArr6);
    }

    final ReaderConnectionController createReaderConnectionController() {
        assertInitialized();
        o oVar = new o(this.context, this.scanConfiguration, this.apiConfiguration.nfcParameters(), new com.assaabloy.mobilekeys.api.internal.i.b(this.apiConfiguration.networkParameters(), com.assaabloy.mobilekeys.api.internal.a.e.e(this.context)));
        int i2 = h + 83;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 47 / 0;
        }
        return oVar;
    }

    final Queue<com.assaabloy.mobilekeys.api.internal.f.i> createSeosTsmCommunicationQueue() {
        assertInitialized();
        com.assaabloy.mobilekeys.api.internal.f.b bVar = new com.assaabloy.mobilekeys.api.internal.f.b(this.context);
        h = (i + 103) % 128;
        return bVar;
    }

    public final synchronized AnalyticsConfiguration getAnalyticsConfiguration() {
        AnalyticsConfiguration analyticsConfiguration;
        h = (i + 29) % 128;
        assertInitialized();
        analyticsConfiguration = this.apiConfiguration.analyticsConfiguration();
        h = (i + 83) % 128;
        return analyticsConfiguration;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0965 A[Catch: all -> 0x00ea, ApiException -> 0x044b, TRY_LEAVE, TryCatch #7 {ApiException -> 0x044b, blocks: (B:47:0x0430, B:50:0x043c, B:56:0x0451, B:58:0x0457, B:59:0x048c, B:61:0x0499, B:63:0x04b2, B:65:0x04bb, B:66:0x04fa, B:92:0x0736, B:96:0x0751, B:98:0x0845, B:100:0x084e, B:101:0x0885, B:106:0x089d, B:108:0x08b4, B:110:0x08bd, B:111:0x08f6, B:125:0x0a87, B:127:0x0a97, B:129:0x0b07, B:130:0x0b43, B:136:0x0b61, B:141:0x0b95, B:143:0x0b9e, B:144:0x0bd2, B:163:0x0d6a, B:165:0x0d7c, B:167:0x0deb, B:168:0x0e23, B:170:0x0e32, B:172:0x0e4b, B:174:0x0e54, B:175:0x0e8c, B:195:0x106c, B:197:0x107e, B:199:0x123e, B:198:0x1131, B:177:0x0f3f, B:186:0x0fc4, B:188:0x0fca, B:189:0x1007, B:191:0x101f, B:193:0x102c, B:194:0x1064, B:202:0x1242, B:203:0x1247, B:204:0x1248, B:206:0x124e, B:207:0x124f, B:208:0x1250, B:209:0x1259, B:139:0x0b7b, B:145:0x0c45, B:154:0x0cc7, B:156:0x0ccd, B:157:0x0d05, B:159:0x0d1d, B:161:0x0d2a, B:162:0x0d64, B:210:0x125a, B:211:0x125f, B:212:0x1260, B:214:0x1266, B:215:0x1267, B:216:0x1268, B:217:0x127f, B:112:0x0965, B:116:0x09e3, B:118:0x09e9, B:119:0x0a22, B:121:0x0a3a, B:123:0x0a47, B:124:0x0a81, B:218:0x1280, B:219:0x1285, B:221:0x1287, B:223:0x128d, B:224:0x128e, B:97:0x07c0, B:67:0x0574, B:69:0x05da, B:71:0x05de, B:75:0x05ea, B:76:0x05ee, B:81:0x068c, B:83:0x0692, B:84:0x06ce, B:86:0x06e5, B:88:0x06f2, B:89:0x0729, B:90:0x0730, B:91:0x0735, B:226:0x1290, B:228:0x1296, B:229:0x1297), top: B:255:0x0430, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x09e9 A[Catch: all -> 0x00ea, ApiException -> 0x044b, TryCatch #7 {ApiException -> 0x044b, blocks: (B:47:0x0430, B:50:0x043c, B:56:0x0451, B:58:0x0457, B:59:0x048c, B:61:0x0499, B:63:0x04b2, B:65:0x04bb, B:66:0x04fa, B:92:0x0736, B:96:0x0751, B:98:0x0845, B:100:0x084e, B:101:0x0885, B:106:0x089d, B:108:0x08b4, B:110:0x08bd, B:111:0x08f6, B:125:0x0a87, B:127:0x0a97, B:129:0x0b07, B:130:0x0b43, B:136:0x0b61, B:141:0x0b95, B:143:0x0b9e, B:144:0x0bd2, B:163:0x0d6a, B:165:0x0d7c, B:167:0x0deb, B:168:0x0e23, B:170:0x0e32, B:172:0x0e4b, B:174:0x0e54, B:175:0x0e8c, B:195:0x106c, B:197:0x107e, B:199:0x123e, B:198:0x1131, B:177:0x0f3f, B:186:0x0fc4, B:188:0x0fca, B:189:0x1007, B:191:0x101f, B:193:0x102c, B:194:0x1064, B:202:0x1242, B:203:0x1247, B:204:0x1248, B:206:0x124e, B:207:0x124f, B:208:0x1250, B:209:0x1259, B:139:0x0b7b, B:145:0x0c45, B:154:0x0cc7, B:156:0x0ccd, B:157:0x0d05, B:159:0x0d1d, B:161:0x0d2a, B:162:0x0d64, B:210:0x125a, B:211:0x125f, B:212:0x1260, B:214:0x1266, B:215:0x1267, B:216:0x1268, B:217:0x127f, B:112:0x0965, B:116:0x09e3, B:118:0x09e9, B:119:0x0a22, B:121:0x0a3a, B:123:0x0a47, B:124:0x0a81, B:218:0x1280, B:219:0x1285, B:221:0x1287, B:223:0x128d, B:224:0x128e, B:97:0x07c0, B:67:0x0574, B:69:0x05da, B:71:0x05de, B:75:0x05ea, B:76:0x05ee, B:81:0x068c, B:83:0x0692, B:84:0x06ce, B:86:0x06e5, B:88:0x06f2, B:89:0x0729, B:90:0x0730, B:91:0x0735, B:226:0x1290, B:228:0x1296, B:229:0x1297), top: B:255:0x0430, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0a47 A[Catch: all -> 0x00ea, ApiException -> 0x044b, TryCatch #7 {ApiException -> 0x044b, blocks: (B:47:0x0430, B:50:0x043c, B:56:0x0451, B:58:0x0457, B:59:0x048c, B:61:0x0499, B:63:0x04b2, B:65:0x04bb, B:66:0x04fa, B:92:0x0736, B:96:0x0751, B:98:0x0845, B:100:0x084e, B:101:0x0885, B:106:0x089d, B:108:0x08b4, B:110:0x08bd, B:111:0x08f6, B:125:0x0a87, B:127:0x0a97, B:129:0x0b07, B:130:0x0b43, B:136:0x0b61, B:141:0x0b95, B:143:0x0b9e, B:144:0x0bd2, B:163:0x0d6a, B:165:0x0d7c, B:167:0x0deb, B:168:0x0e23, B:170:0x0e32, B:172:0x0e4b, B:174:0x0e54, B:175:0x0e8c, B:195:0x106c, B:197:0x107e, B:199:0x123e, B:198:0x1131, B:177:0x0f3f, B:186:0x0fc4, B:188:0x0fca, B:189:0x1007, B:191:0x101f, B:193:0x102c, B:194:0x1064, B:202:0x1242, B:203:0x1247, B:204:0x1248, B:206:0x124e, B:207:0x124f, B:208:0x1250, B:209:0x1259, B:139:0x0b7b, B:145:0x0c45, B:154:0x0cc7, B:156:0x0ccd, B:157:0x0d05, B:159:0x0d1d, B:161:0x0d2a, B:162:0x0d64, B:210:0x125a, B:211:0x125f, B:212:0x1260, B:214:0x1266, B:215:0x1267, B:216:0x1268, B:217:0x127f, B:112:0x0965, B:116:0x09e3, B:118:0x09e9, B:119:0x0a22, B:121:0x0a3a, B:123:0x0a47, B:124:0x0a81, B:218:0x1280, B:219:0x1285, B:221:0x1287, B:223:0x128d, B:224:0x128e, B:97:0x07c0, B:67:0x0574, B:69:0x05da, B:71:0x05de, B:75:0x05ea, B:76:0x05ee, B:81:0x068c, B:83:0x0692, B:84:0x06ce, B:86:0x06e5, B:88:0x06f2, B:89:0x0729, B:90:0x0730, B:91:0x0735, B:226:0x1290, B:228:0x1296, B:229:0x1297), top: B:255:0x0430, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0b9e A[Catch: all -> 0x00ea, ApiException -> 0x044b, TryCatch #7 {ApiException -> 0x044b, blocks: (B:47:0x0430, B:50:0x043c, B:56:0x0451, B:58:0x0457, B:59:0x048c, B:61:0x0499, B:63:0x04b2, B:65:0x04bb, B:66:0x04fa, B:92:0x0736, B:96:0x0751, B:98:0x0845, B:100:0x084e, B:101:0x0885, B:106:0x089d, B:108:0x08b4, B:110:0x08bd, B:111:0x08f6, B:125:0x0a87, B:127:0x0a97, B:129:0x0b07, B:130:0x0b43, B:136:0x0b61, B:141:0x0b95, B:143:0x0b9e, B:144:0x0bd2, B:163:0x0d6a, B:165:0x0d7c, B:167:0x0deb, B:168:0x0e23, B:170:0x0e32, B:172:0x0e4b, B:174:0x0e54, B:175:0x0e8c, B:195:0x106c, B:197:0x107e, B:199:0x123e, B:198:0x1131, B:177:0x0f3f, B:186:0x0fc4, B:188:0x0fca, B:189:0x1007, B:191:0x101f, B:193:0x102c, B:194:0x1064, B:202:0x1242, B:203:0x1247, B:204:0x1248, B:206:0x124e, B:207:0x124f, B:208:0x1250, B:209:0x1259, B:139:0x0b7b, B:145:0x0c45, B:154:0x0cc7, B:156:0x0ccd, B:157:0x0d05, B:159:0x0d1d, B:161:0x0d2a, B:162:0x0d64, B:210:0x125a, B:211:0x125f, B:212:0x1260, B:214:0x1266, B:215:0x1267, B:216:0x1268, B:217:0x127f, B:112:0x0965, B:116:0x09e3, B:118:0x09e9, B:119:0x0a22, B:121:0x0a3a, B:123:0x0a47, B:124:0x0a81, B:218:0x1280, B:219:0x1285, B:221:0x1287, B:223:0x128d, B:224:0x128e, B:97:0x07c0, B:67:0x0574, B:69:0x05da, B:71:0x05de, B:75:0x05ea, B:76:0x05ee, B:81:0x068c, B:83:0x0692, B:84:0x06ce, B:86:0x06e5, B:88:0x06f2, B:89:0x0729, B:90:0x0730, B:91:0x0735, B:226:0x1290, B:228:0x1296, B:229:0x1297), top: B:255:0x0430, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0c45 A[Catch: all -> 0x00ea, ApiException -> 0x044b, TRY_LEAVE, TryCatch #7 {ApiException -> 0x044b, blocks: (B:47:0x0430, B:50:0x043c, B:56:0x0451, B:58:0x0457, B:59:0x048c, B:61:0x0499, B:63:0x04b2, B:65:0x04bb, B:66:0x04fa, B:92:0x0736, B:96:0x0751, B:98:0x0845, B:100:0x084e, B:101:0x0885, B:106:0x089d, B:108:0x08b4, B:110:0x08bd, B:111:0x08f6, B:125:0x0a87, B:127:0x0a97, B:129:0x0b07, B:130:0x0b43, B:136:0x0b61, B:141:0x0b95, B:143:0x0b9e, B:144:0x0bd2, B:163:0x0d6a, B:165:0x0d7c, B:167:0x0deb, B:168:0x0e23, B:170:0x0e32, B:172:0x0e4b, B:174:0x0e54, B:175:0x0e8c, B:195:0x106c, B:197:0x107e, B:199:0x123e, B:198:0x1131, B:177:0x0f3f, B:186:0x0fc4, B:188:0x0fca, B:189:0x1007, B:191:0x101f, B:193:0x102c, B:194:0x1064, B:202:0x1242, B:203:0x1247, B:204:0x1248, B:206:0x124e, B:207:0x124f, B:208:0x1250, B:209:0x1259, B:139:0x0b7b, B:145:0x0c45, B:154:0x0cc7, B:156:0x0ccd, B:157:0x0d05, B:159:0x0d1d, B:161:0x0d2a, B:162:0x0d64, B:210:0x125a, B:211:0x125f, B:212:0x1260, B:214:0x1266, B:215:0x1267, B:216:0x1268, B:217:0x127f, B:112:0x0965, B:116:0x09e3, B:118:0x09e9, B:119:0x0a22, B:121:0x0a3a, B:123:0x0a47, B:124:0x0a81, B:218:0x1280, B:219:0x1285, B:221:0x1287, B:223:0x128d, B:224:0x128e, B:97:0x07c0, B:67:0x0574, B:69:0x05da, B:71:0x05de, B:75:0x05ea, B:76:0x05ee, B:81:0x068c, B:83:0x0692, B:84:0x06ce, B:86:0x06e5, B:88:0x06f2, B:89:0x0729, B:90:0x0730, B:91:0x0735, B:226:0x1290, B:228:0x1296, B:229:0x1297), top: B:255:0x0430, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0c7e A[Catch: all -> 0x0cb7, TryCatch #6 {all -> 0x0cb7, blocks: (B:147:0x0c63, B:149:0x0c7e, B:152:0x0cba), top: B:253:0x0c63 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0ccd A[Catch: all -> 0x00ea, ApiException -> 0x044b, TryCatch #7 {ApiException -> 0x044b, blocks: (B:47:0x0430, B:50:0x043c, B:56:0x0451, B:58:0x0457, B:59:0x048c, B:61:0x0499, B:63:0x04b2, B:65:0x04bb, B:66:0x04fa, B:92:0x0736, B:96:0x0751, B:98:0x0845, B:100:0x084e, B:101:0x0885, B:106:0x089d, B:108:0x08b4, B:110:0x08bd, B:111:0x08f6, B:125:0x0a87, B:127:0x0a97, B:129:0x0b07, B:130:0x0b43, B:136:0x0b61, B:141:0x0b95, B:143:0x0b9e, B:144:0x0bd2, B:163:0x0d6a, B:165:0x0d7c, B:167:0x0deb, B:168:0x0e23, B:170:0x0e32, B:172:0x0e4b, B:174:0x0e54, B:175:0x0e8c, B:195:0x106c, B:197:0x107e, B:199:0x123e, B:198:0x1131, B:177:0x0f3f, B:186:0x0fc4, B:188:0x0fca, B:189:0x1007, B:191:0x101f, B:193:0x102c, B:194:0x1064, B:202:0x1242, B:203:0x1247, B:204:0x1248, B:206:0x124e, B:207:0x124f, B:208:0x1250, B:209:0x1259, B:139:0x0b7b, B:145:0x0c45, B:154:0x0cc7, B:156:0x0ccd, B:157:0x0d05, B:159:0x0d1d, B:161:0x0d2a, B:162:0x0d64, B:210:0x125a, B:211:0x125f, B:212:0x1260, B:214:0x1266, B:215:0x1267, B:216:0x1268, B:217:0x127f, B:112:0x0965, B:116:0x09e3, B:118:0x09e9, B:119:0x0a22, B:121:0x0a3a, B:123:0x0a47, B:124:0x0a81, B:218:0x1280, B:219:0x1285, B:221:0x1287, B:223:0x128d, B:224:0x128e, B:97:0x07c0, B:67:0x0574, B:69:0x05da, B:71:0x05de, B:75:0x05ea, B:76:0x05ee, B:81:0x068c, B:83:0x0692, B:84:0x06ce, B:86:0x06e5, B:88:0x06f2, B:89:0x0729, B:90:0x0730, B:91:0x0735, B:226:0x1290, B:228:0x1296, B:229:0x1297), top: B:255:0x0430, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0d2a A[Catch: all -> 0x00ea, ApiException -> 0x044b, TryCatch #7 {ApiException -> 0x044b, blocks: (B:47:0x0430, B:50:0x043c, B:56:0x0451, B:58:0x0457, B:59:0x048c, B:61:0x0499, B:63:0x04b2, B:65:0x04bb, B:66:0x04fa, B:92:0x0736, B:96:0x0751, B:98:0x0845, B:100:0x084e, B:101:0x0885, B:106:0x089d, B:108:0x08b4, B:110:0x08bd, B:111:0x08f6, B:125:0x0a87, B:127:0x0a97, B:129:0x0b07, B:130:0x0b43, B:136:0x0b61, B:141:0x0b95, B:143:0x0b9e, B:144:0x0bd2, B:163:0x0d6a, B:165:0x0d7c, B:167:0x0deb, B:168:0x0e23, B:170:0x0e32, B:172:0x0e4b, B:174:0x0e54, B:175:0x0e8c, B:195:0x106c, B:197:0x107e, B:199:0x123e, B:198:0x1131, B:177:0x0f3f, B:186:0x0fc4, B:188:0x0fca, B:189:0x1007, B:191:0x101f, B:193:0x102c, B:194:0x1064, B:202:0x1242, B:203:0x1247, B:204:0x1248, B:206:0x124e, B:207:0x124f, B:208:0x1250, B:209:0x1259, B:139:0x0b7b, B:145:0x0c45, B:154:0x0cc7, B:156:0x0ccd, B:157:0x0d05, B:159:0x0d1d, B:161:0x0d2a, B:162:0x0d64, B:210:0x125a, B:211:0x125f, B:212:0x1260, B:214:0x1266, B:215:0x1267, B:216:0x1268, B:217:0x127f, B:112:0x0965, B:116:0x09e3, B:118:0x09e9, B:119:0x0a22, B:121:0x0a3a, B:123:0x0a47, B:124:0x0a81, B:218:0x1280, B:219:0x1285, B:221:0x1287, B:223:0x128d, B:224:0x128e, B:97:0x07c0, B:67:0x0574, B:69:0x05da, B:71:0x05de, B:75:0x05ea, B:76:0x05ee, B:81:0x068c, B:83:0x0692, B:84:0x06ce, B:86:0x06e5, B:88:0x06f2, B:89:0x0729, B:90:0x0730, B:91:0x0735, B:226:0x1290, B:228:0x1296, B:229:0x1297), top: B:255:0x0430, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x01db A[Catch: all -> 0x00ea, TryCatch #8 {all -> 0x00ea, blocks: (B:4:0x0008, B:6:0x00b1, B:10:0x00f3, B:12:0x0105, B:14:0x0127, B:16:0x0130, B:18:0x0174, B:44:0x03a8, B:46:0x03b8, B:47:0x0430, B:49:0x0434, B:50:0x043c, B:51:0x0442, B:56:0x0451, B:58:0x0457, B:59:0x048c, B:61:0x0499, B:63:0x04b2, B:65:0x04bb, B:66:0x04fa, B:92:0x0736, B:94:0x0746, B:96:0x0751, B:98:0x0845, B:100:0x084e, B:101:0x0885, B:104:0x0892, B:106:0x089d, B:108:0x08b4, B:110:0x08bd, B:111:0x08f6, B:125:0x0a87, B:127:0x0a97, B:129:0x0b07, B:130:0x0b43, B:133:0x0b50, B:136:0x0b61, B:141:0x0b95, B:143:0x0b9e, B:144:0x0bd2, B:163:0x0d6a, B:165:0x0d7c, B:167:0x0deb, B:168:0x0e23, B:170:0x0e32, B:172:0x0e4b, B:174:0x0e54, B:175:0x0e8c, B:195:0x106c, B:197:0x107e, B:199:0x123e, B:198:0x1131, B:177:0x0f3f, B:186:0x0fc4, B:188:0x0fca, B:189:0x1007, B:190:0x100d, B:191:0x101f, B:193:0x102c, B:194:0x1064, B:202:0x1242, B:203:0x1247, B:204:0x1248, B:206:0x124e, B:207:0x124f, B:208:0x1250, B:209:0x1259, B:139:0x0b7b, B:145:0x0c45, B:154:0x0cc7, B:156:0x0ccd, B:157:0x0d05, B:158:0x0d0b, B:159:0x0d1d, B:161:0x0d2a, B:162:0x0d64, B:210:0x125a, B:211:0x125f, B:212:0x1260, B:214:0x1266, B:215:0x1267, B:216:0x1268, B:217:0x127f, B:112:0x0965, B:116:0x09e3, B:118:0x09e9, B:119:0x0a22, B:120:0x0a28, B:121:0x0a3a, B:123:0x0a47, B:124:0x0a81, B:218:0x1280, B:219:0x1285, B:221:0x1287, B:223:0x128d, B:224:0x128e, B:97:0x07c0, B:67:0x0574, B:69:0x05da, B:71:0x05de, B:75:0x05ea, B:76:0x05ee, B:81:0x068c, B:83:0x0692, B:84:0x06ce, B:85:0x06d3, B:86:0x06e5, B:88:0x06f2, B:89:0x0729, B:90:0x0730, B:91:0x0735, B:226:0x1290, B:228:0x1296, B:229:0x1297, B:230:0x1298, B:231:0x1307, B:232:0x1308, B:233:0x1311, B:19:0x01db, B:21:0x023f, B:23:0x0243, B:27:0x024f, B:28:0x0253, B:33:0x02f6, B:35:0x02fc, B:36:0x033e, B:37:0x0343, B:38:0x0355, B:40:0x0362, B:41:0x039c, B:42:0x03a2, B:43:0x03a7, B:235:0x1313, B:237:0x1319, B:238:0x131a, B:30:0x0279), top: B:256:0x0008, inners: #2, #7, #9 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x023f A[Catch: all -> 0x00ea, TryCatch #8 {all -> 0x00ea, blocks: (B:4:0x0008, B:6:0x00b1, B:10:0x00f3, B:12:0x0105, B:14:0x0127, B:16:0x0130, B:18:0x0174, B:44:0x03a8, B:46:0x03b8, B:47:0x0430, B:49:0x0434, B:50:0x043c, B:51:0x0442, B:56:0x0451, B:58:0x0457, B:59:0x048c, B:61:0x0499, B:63:0x04b2, B:65:0x04bb, B:66:0x04fa, B:92:0x0736, B:94:0x0746, B:96:0x0751, B:98:0x0845, B:100:0x084e, B:101:0x0885, B:104:0x0892, B:106:0x089d, B:108:0x08b4, B:110:0x08bd, B:111:0x08f6, B:125:0x0a87, B:127:0x0a97, B:129:0x0b07, B:130:0x0b43, B:133:0x0b50, B:136:0x0b61, B:141:0x0b95, B:143:0x0b9e, B:144:0x0bd2, B:163:0x0d6a, B:165:0x0d7c, B:167:0x0deb, B:168:0x0e23, B:170:0x0e32, B:172:0x0e4b, B:174:0x0e54, B:175:0x0e8c, B:195:0x106c, B:197:0x107e, B:199:0x123e, B:198:0x1131, B:177:0x0f3f, B:186:0x0fc4, B:188:0x0fca, B:189:0x1007, B:190:0x100d, B:191:0x101f, B:193:0x102c, B:194:0x1064, B:202:0x1242, B:203:0x1247, B:204:0x1248, B:206:0x124e, B:207:0x124f, B:208:0x1250, B:209:0x1259, B:139:0x0b7b, B:145:0x0c45, B:154:0x0cc7, B:156:0x0ccd, B:157:0x0d05, B:158:0x0d0b, B:159:0x0d1d, B:161:0x0d2a, B:162:0x0d64, B:210:0x125a, B:211:0x125f, B:212:0x1260, B:214:0x1266, B:215:0x1267, B:216:0x1268, B:217:0x127f, B:112:0x0965, B:116:0x09e3, B:118:0x09e9, B:119:0x0a22, B:120:0x0a28, B:121:0x0a3a, B:123:0x0a47, B:124:0x0a81, B:218:0x1280, B:219:0x1285, B:221:0x1287, B:223:0x128d, B:224:0x128e, B:97:0x07c0, B:67:0x0574, B:69:0x05da, B:71:0x05de, B:75:0x05ea, B:76:0x05ee, B:81:0x068c, B:83:0x0692, B:84:0x06ce, B:85:0x06d3, B:86:0x06e5, B:88:0x06f2, B:89:0x0729, B:90:0x0730, B:91:0x0735, B:226:0x1290, B:228:0x1296, B:229:0x1297, B:230:0x1298, B:231:0x1307, B:232:0x1308, B:233:0x1311, B:19:0x01db, B:21:0x023f, B:23:0x0243, B:27:0x024f, B:28:0x0253, B:33:0x02f6, B:35:0x02fc, B:36:0x033e, B:37:0x0343, B:38:0x0355, B:40:0x0362, B:41:0x039c, B:42:0x03a2, B:43:0x03a7, B:235:0x1313, B:237:0x1319, B:238:0x131a, B:30:0x0279), top: B:256:0x0008, inners: #2, #7, #9 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x024f A[Catch: all -> 0x00ea, TryCatch #8 {all -> 0x00ea, blocks: (B:4:0x0008, B:6:0x00b1, B:10:0x00f3, B:12:0x0105, B:14:0x0127, B:16:0x0130, B:18:0x0174, B:44:0x03a8, B:46:0x03b8, B:47:0x0430, B:49:0x0434, B:50:0x043c, B:51:0x0442, B:56:0x0451, B:58:0x0457, B:59:0x048c, B:61:0x0499, B:63:0x04b2, B:65:0x04bb, B:66:0x04fa, B:92:0x0736, B:94:0x0746, B:96:0x0751, B:98:0x0845, B:100:0x084e, B:101:0x0885, B:104:0x0892, B:106:0x089d, B:108:0x08b4, B:110:0x08bd, B:111:0x08f6, B:125:0x0a87, B:127:0x0a97, B:129:0x0b07, B:130:0x0b43, B:133:0x0b50, B:136:0x0b61, B:141:0x0b95, B:143:0x0b9e, B:144:0x0bd2, B:163:0x0d6a, B:165:0x0d7c, B:167:0x0deb, B:168:0x0e23, B:170:0x0e32, B:172:0x0e4b, B:174:0x0e54, B:175:0x0e8c, B:195:0x106c, B:197:0x107e, B:199:0x123e, B:198:0x1131, B:177:0x0f3f, B:186:0x0fc4, B:188:0x0fca, B:189:0x1007, B:190:0x100d, B:191:0x101f, B:193:0x102c, B:194:0x1064, B:202:0x1242, B:203:0x1247, B:204:0x1248, B:206:0x124e, B:207:0x124f, B:208:0x1250, B:209:0x1259, B:139:0x0b7b, B:145:0x0c45, B:154:0x0cc7, B:156:0x0ccd, B:157:0x0d05, B:158:0x0d0b, B:159:0x0d1d, B:161:0x0d2a, B:162:0x0d64, B:210:0x125a, B:211:0x125f, B:212:0x1260, B:214:0x1266, B:215:0x1267, B:216:0x1268, B:217:0x127f, B:112:0x0965, B:116:0x09e3, B:118:0x09e9, B:119:0x0a22, B:120:0x0a28, B:121:0x0a3a, B:123:0x0a47, B:124:0x0a81, B:218:0x1280, B:219:0x1285, B:221:0x1287, B:223:0x128d, B:224:0x128e, B:97:0x07c0, B:67:0x0574, B:69:0x05da, B:71:0x05de, B:75:0x05ea, B:76:0x05ee, B:81:0x068c, B:83:0x0692, B:84:0x06ce, B:85:0x06d3, B:86:0x06e5, B:88:0x06f2, B:89:0x0729, B:90:0x0730, B:91:0x0735, B:226:0x1290, B:228:0x1296, B:229:0x1297, B:230:0x1298, B:231:0x1307, B:232:0x1308, B:233:0x1311, B:19:0x01db, B:21:0x023f, B:23:0x0243, B:27:0x024f, B:28:0x0253, B:33:0x02f6, B:35:0x02fc, B:36:0x033e, B:37:0x0343, B:38:0x0355, B:40:0x0362, B:41:0x039c, B:42:0x03a2, B:43:0x03a7, B:235:0x1313, B:237:0x1319, B:238:0x131a, B:30:0x0279), top: B:256:0x0008, inners: #2, #7, #9 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:35:0x02fc A[Catch: all -> 0x00ea, TryCatch #8 {all -> 0x00ea, blocks: (B:4:0x0008, B:6:0x00b1, B:10:0x00f3, B:12:0x0105, B:14:0x0127, B:16:0x0130, B:18:0x0174, B:44:0x03a8, B:46:0x03b8, B:47:0x0430, B:49:0x0434, B:50:0x043c, B:51:0x0442, B:56:0x0451, B:58:0x0457, B:59:0x048c, B:61:0x0499, B:63:0x04b2, B:65:0x04bb, B:66:0x04fa, B:92:0x0736, B:94:0x0746, B:96:0x0751, B:98:0x0845, B:100:0x084e, B:101:0x0885, B:104:0x0892, B:106:0x089d, B:108:0x08b4, B:110:0x08bd, B:111:0x08f6, B:125:0x0a87, B:127:0x0a97, B:129:0x0b07, B:130:0x0b43, B:133:0x0b50, B:136:0x0b61, B:141:0x0b95, B:143:0x0b9e, B:144:0x0bd2, B:163:0x0d6a, B:165:0x0d7c, B:167:0x0deb, B:168:0x0e23, B:170:0x0e32, B:172:0x0e4b, B:174:0x0e54, B:175:0x0e8c, B:195:0x106c, B:197:0x107e, B:199:0x123e, B:198:0x1131, B:177:0x0f3f, B:186:0x0fc4, B:188:0x0fca, B:189:0x1007, B:190:0x100d, B:191:0x101f, B:193:0x102c, B:194:0x1064, B:202:0x1242, B:203:0x1247, B:204:0x1248, B:206:0x124e, B:207:0x124f, B:208:0x1250, B:209:0x1259, B:139:0x0b7b, B:145:0x0c45, B:154:0x0cc7, B:156:0x0ccd, B:157:0x0d05, B:158:0x0d0b, B:159:0x0d1d, B:161:0x0d2a, B:162:0x0d64, B:210:0x125a, B:211:0x125f, B:212:0x1260, B:214:0x1266, B:215:0x1267, B:216:0x1268, B:217:0x127f, B:112:0x0965, B:116:0x09e3, B:118:0x09e9, B:119:0x0a22, B:120:0x0a28, B:121:0x0a3a, B:123:0x0a47, B:124:0x0a81, B:218:0x1280, B:219:0x1285, B:221:0x1287, B:223:0x128d, B:224:0x128e, B:97:0x07c0, B:67:0x0574, B:69:0x05da, B:71:0x05de, B:75:0x05ea, B:76:0x05ee, B:81:0x068c, B:83:0x0692, B:84:0x06ce, B:85:0x06d3, B:86:0x06e5, B:88:0x06f2, B:89:0x0729, B:90:0x0730, B:91:0x0735, B:226:0x1290, B:228:0x1296, B:229:0x1297, B:230:0x1298, B:231:0x1307, B:232:0x1308, B:233:0x1311, B:19:0x01db, B:21:0x023f, B:23:0x0243, B:27:0x024f, B:28:0x0253, B:33:0x02f6, B:35:0x02fc, B:36:0x033e, B:37:0x0343, B:38:0x0355, B:40:0x0362, B:41:0x039c, B:42:0x03a2, B:43:0x03a7, B:235:0x1313, B:237:0x1319, B:238:0x131a, B:30:0x0279), top: B:256:0x0008, inners: #2, #7, #9 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0362 A[Catch: all -> 0x00ea, TryCatch #8 {all -> 0x00ea, blocks: (B:4:0x0008, B:6:0x00b1, B:10:0x00f3, B:12:0x0105, B:14:0x0127, B:16:0x0130, B:18:0x0174, B:44:0x03a8, B:46:0x03b8, B:47:0x0430, B:49:0x0434, B:50:0x043c, B:51:0x0442, B:56:0x0451, B:58:0x0457, B:59:0x048c, B:61:0x0499, B:63:0x04b2, B:65:0x04bb, B:66:0x04fa, B:92:0x0736, B:94:0x0746, B:96:0x0751, B:98:0x0845, B:100:0x084e, B:101:0x0885, B:104:0x0892, B:106:0x089d, B:108:0x08b4, B:110:0x08bd, B:111:0x08f6, B:125:0x0a87, B:127:0x0a97, B:129:0x0b07, B:130:0x0b43, B:133:0x0b50, B:136:0x0b61, B:141:0x0b95, B:143:0x0b9e, B:144:0x0bd2, B:163:0x0d6a, B:165:0x0d7c, B:167:0x0deb, B:168:0x0e23, B:170:0x0e32, B:172:0x0e4b, B:174:0x0e54, B:175:0x0e8c, B:195:0x106c, B:197:0x107e, B:199:0x123e, B:198:0x1131, B:177:0x0f3f, B:186:0x0fc4, B:188:0x0fca, B:189:0x1007, B:190:0x100d, B:191:0x101f, B:193:0x102c, B:194:0x1064, B:202:0x1242, B:203:0x1247, B:204:0x1248, B:206:0x124e, B:207:0x124f, B:208:0x1250, B:209:0x1259, B:139:0x0b7b, B:145:0x0c45, B:154:0x0cc7, B:156:0x0ccd, B:157:0x0d05, B:158:0x0d0b, B:159:0x0d1d, B:161:0x0d2a, B:162:0x0d64, B:210:0x125a, B:211:0x125f, B:212:0x1260, B:214:0x1266, B:215:0x1267, B:216:0x1268, B:217:0x127f, B:112:0x0965, B:116:0x09e3, B:118:0x09e9, B:119:0x0a22, B:120:0x0a28, B:121:0x0a3a, B:123:0x0a47, B:124:0x0a81, B:218:0x1280, B:219:0x1285, B:221:0x1287, B:223:0x128d, B:224:0x128e, B:97:0x07c0, B:67:0x0574, B:69:0x05da, B:71:0x05de, B:75:0x05ea, B:76:0x05ee, B:81:0x068c, B:83:0x0692, B:84:0x06ce, B:85:0x06d3, B:86:0x06e5, B:88:0x06f2, B:89:0x0729, B:90:0x0730, B:91:0x0735, B:226:0x1290, B:228:0x1296, B:229:0x1297, B:230:0x1298, B:231:0x1307, B:232:0x1308, B:233:0x1311, B:19:0x01db, B:21:0x023f, B:23:0x0243, B:27:0x024f, B:28:0x0253, B:33:0x02f6, B:35:0x02fc, B:36:0x033e, B:37:0x0343, B:38:0x0355, B:40:0x0362, B:41:0x039c, B:42:0x03a2, B:43:0x03a7, B:235:0x1313, B:237:0x1319, B:238:0x131a, B:30:0x0279), top: B:256:0x0008, inners: #2, #7, #9 }] */
    @Override // com.assaabloy.mobilekeys.api.internal.MobileKeysFactory
    public final synchronized MobileKeys getMobileKeys() {
        Context applicationContext;
        char c2;
        Object[] objArr;
        Object objE;
        Object objE2;
        Object[] objArr2;
        int i2;
        Object[] objArr3;
        Object objE3;
        Object objE4;
        Object objE5;
        Object[] objArr4;
        Object objE6;
        Object objE7;
        Object[] objArr5;
        Object objE8;
        char c3;
        char c4;
        try {
            Object[] objArr6 = new Object[1];
            f("\u0006\f\u000f\u0001\u000b\ufffe\b\u0000\f\t￠\n\u0002\u0011\u0010\u0016\ufff0ￋ\u0010\fￋ\u0001", ExpandableListView.getPackedPositionType(0L) + 22, true, 6 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 262, objArr6);
            String str = (String) objArr6[0];
            Object[] objArr7 = new Object[1];
            f("\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�\ufffe\f\t\ufffa", 15 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), true, 2 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), ((byte) KeyEvent.getModifierMetaStateMask()) + 267, objArr7);
            String str2 = (String) objArr7[0];
            Object[] objArr8 = new Object[1];
            f("\uffff\u0014\uffffￌ\n\uffff\f\u0005ￌ\ufff1\u0017\u0011\u0012\u0003\u000b\b", 16 - (Process.myTid() >> 22), false, 15 - KeyEvent.normalizeMetaState(0), 261 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr8);
            String str3 = (String) objArr8[0];
            Object[] objArr9 = new Object[1];
            f("\r\u0002\uffdd\t\ufffe\uffff\u0003\ufffe\uffff\b\u000e\u0003\u000e\u0013￢\ufffb", ExpandableListView.getPackedPositionGroup(0L) + 16, false, KeyEvent.normalizeMetaState(0) + 6, (ViewConfiguration.getFadingEdgeLength() >> 16) + 265, objArr9);
            String str4 = (String) objArr9[0];
            Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
            if (objE9 == null) {
                int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 1105;
                int mode = 18 - View.MeasureSpec.getMode(0);
                char c5 = (char) (3187 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                byte b2 = (byte) 0;
                Object[] objArr10 = new Object[1];
                k((byte) 7, b2, b2, objArr10);
                objE9 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, mode, c5, -334464736, false, (String) objArr10[0], null);
            }
            long j2 = ((Field) objE9).getLong(null);
            if (j2 != -1) {
                i = (h + 105) % 128;
                if (j2 + 1912 >= ((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue()) {
                    Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE10 == null) {
                        int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1105;
                        int iMyTid = 18 - (Process.myTid() >> 22);
                        char offsetAfter = (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 3186);
                        byte length = (byte) $$a.length;
                        byte b3 = (byte) (length - 4);
                        c4 = 3;
                        c3 = 0;
                        Object[] objArr11 = new Object[1];
                        k(length, b3, b3, objArr11);
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatTimeout, iMyTid, offsetAfter, -319111259, false, (String) objArr11[0], null);
                    } else {
                        c3 = 0;
                        c4 = 3;
                    }
                    Object[] objArr12 = (Object[]) ((Field) objE10).get(null);
                    objArr = new Object[4];
                    int[] iArr = new int[1];
                    objArr[c3] = iArr;
                    int[] iArr2 = new int[1];
                    objArr[1] = iArr2;
                    objArr[c4] = new int[1];
                    int i3 = ((int[]) objArr12[c3])[c3];
                    int i4 = ((int[]) objArr12[1])[c3];
                    String str5 = (String) objArr12[r5];
                    iArr[c3] = i3;
                    iArr2[c3] = i4;
                    objArr[r5] = str5;
                    int iIdentityHashCode = System.identityHashCode(this);
                    int i5 = (((-1823402588) + (((~(321962675 | iIdentityHashCode)) | 746588488) * 576)) + (((~((~iIdentityHashCode) | 1068551163)) | 303087632) * 576)) - 1006540;
                    int i10 = (i5 << 13) ^ i5;
                    int i11 = i10 ^ (i10 >>> 17);
                    ((int[]) objArr[c4])[c3] = i11 ^ (i11 << 5);
                    c2 = '0';
                } else {
                    Object[] objArr13 = new Object[1];
                    f("\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013", 'J' - AndroidCharacter.getMirror('0'), true, 15 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 262 - Color.alpha(0), objArr13);
                    Class<?> cls = Class.forName((String) objArr13[0]);
                    Object[] objArr14 = new Object[1];
                    f("ￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b\ufffb\u0004\n", 17 - ExpandableListView.getPackedPositionChild(r9), false, (ViewConfiguration.getTouchSlop() >> 8) + 11, 268 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr14);
                    applicationContext = (Context) cls.getMethod((String) objArr14[0], null).invoke(null, null);
                    if (applicationContext != null) {
                        if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = applicationContext.getApplicationContext();
                        } else {
                            applicationContext = null;
                        }
                    }
                    int iIntValue = ((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue();
                    h = (i + 79) % 128;
                    try {
                        Object[] objArr15 = {applicationContext, Integer.valueOf(iIntValue), -539246028};
                        byte[] bArr = $$d;
                        c2 = '0';
                        Object[] objArr16 = new Object[1];
                        l(bArr[143], bArr[124], bArr[70], objArr16);
                        Class<?> cls2 = Class.forName((String) objArr16[0]);
                        Object[] objArr17 = new Object[1];
                        l(bArr[0], bArr[83], bArr[61], objArr17);
                        String str6 = (String) objArr17[0];
                        Object[] objArr18 = new Object[1];
                        m(null, Color.rgb(0, 0, 0) + 16777343, null, "\u0089\u008c\u008a\u0089\u0082\u0085\u008b\u0087\u0089\u0082\u008a\u0089\u0082\u0085\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr18);
                        Class<?> cls3 = Class.forName((String) objArr18[0]);
                        Class cls4 = Integer.TYPE;
                        objArr = (Object[]) cls2.getMethod(str6, cls3, cls4, cls4).invoke(null, objArr15);
                        if (applicationContext != null) {
                            objE = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                            if (objE == null) {
                                int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 1105;
                                int i12 = 18 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                                char c10 = (char) (3187 - (ViewConfiguration.getGlobalActionKeyTimeout() > r9 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r9 ? 0 : -1)));
                                byte length2 = (byte) $$a.length;
                                byte b4 = (byte) (length2 - 4);
                                Object[] objArr19 = new Object[1];
                                k(length2, b4, b4, objArr19);
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority, i12, c10, -319111259, false, (String) objArr19[0], null);
                            }
                            ((Field) objE).set(null, objArr);
                            try {
                                Long lValueOf = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                if (objE2 == null) {
                                    int iBlue = Color.blue(0) + 1105;
                                    int scrollBarSize = 18 - (ViewConfiguration.getScrollBarSize() >> 8);
                                    char maxKeyCode2 = (char) (3186 - (KeyEvent.getMaxKeyCode() >> 16));
                                    byte b5 = (byte) 0;
                                    Object[] objArr20 = new Object[1];
                                    k((byte) 7, b5, b5, objArr20);
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, scrollBarSize, maxKeyCode2, -334464736, false, (String) objArr20[0], null);
                                }
                                ((Field) objE2).set(null, lValueOf);
                            } catch (Exception unused) {
                                throw new RuntimeException();
                            }
                        }
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th2;
                    }
                }
            } else {
                Object[] objArr110 = new Object[1];
                f("\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013", 'J' - AndroidCharacter.getMirror('0'), true, 15 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 262 - Color.alpha(0), objArr110);
                Class<?> cls5 = Class.forName((String) objArr110[0]);
                Object[] objArr111 = new Object[1];
                f("ￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b\ufffb\u0004\n", 17 - ExpandableListView.getPackedPositionChild(r9), false, (ViewConfiguration.getTouchSlop() >> 8) + 11, 268 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr111);
                applicationContext = (Context) cls5.getMethod((String) objArr111[0], null).invoke(null, null);
                if (applicationContext != null) {
                    if (applicationContext instanceof ContextWrapper) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = applicationContext.getApplicationContext();
                    }
                }
                int iIntValue2 = ((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue();
                h = (i + 79) % 128;
                Object[] objArr112 = {applicationContext, Integer.valueOf(iIntValue2), -539246028};
                byte[] bArr2 = $$d;
                c2 = '0';
                Object[] objArr113 = new Object[1];
                l(bArr2[143], bArr2[124], bArr2[70], objArr113);
                Class<?> cls6 = Class.forName((String) objArr113[0]);
                Object[] objArr114 = new Object[1];
                l(bArr2[0], bArr2[83], bArr2[61], objArr114);
                String str7 = (String) objArr114[0];
                Object[] objArr115 = new Object[1];
                m(null, Color.rgb(0, 0, 0) + 16777343, null, "\u0089\u008c\u008a\u0089\u0082\u0085\u008b\u0087\u0089\u0082\u008a\u0089\u0082\u0085\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr115);
                Class<?> cls7 = Class.forName((String) objArr115[0]);
                Class cls8 = Integer.TYPE;
                objArr = (Object[]) cls6.getMethod(str7, cls7, cls8, cls8).invoke(null, objArr112);
                if (applicationContext != null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE == null) {
                        int threadPriority2 = ((Process.getThreadPriority(0) + 20) >> 6) + 1105;
                        int i13 = 18 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        char c11 = (char) (3187 - (ViewConfiguration.getGlobalActionKeyTimeout() > r9 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r9 ? 0 : -1)));
                        byte length3 = (byte) $$a.length;
                        byte b10 = (byte) (length3 - 4);
                        Object[] objArr116 = new Object[1];
                        k(length3, b10, b10, objArr116);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority2, i13, c11, -319111259, false, (String) objArr116[0], null);
                    }
                    ((Field) objE).set(null, objArr);
                    Long lValueOf2 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE2 == null) {
                        int iBlue2 = Color.blue(0) + 1105;
                        int scrollBarSize2 = 18 - (ViewConfiguration.getScrollBarSize() >> 8);
                        char maxKeyCode3 = (char) (3186 - (KeyEvent.getMaxKeyCode() >> 16));
                        byte b11 = (byte) 0;
                        Object[] objArr21 = new Object[1];
                        k((byte) 7, b11, b11, objArr21);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue2, scrollBarSize2, maxKeyCode3, -334464736, false, (String) objArr21[0], null);
                    }
                    ((Field) objE2).set(null, lValueOf2);
                }
            }
            int i14 = ((int[]) objArr[1])[0];
            int i15 = ((int[]) objArr[0])[0];
            if (i15 != i14) {
                throw new RuntimeException(String.valueOf(i15));
            }
            i = (h + 29) % 128;
            Object[] objArr22 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i16 = ((int[]) objArr[3])[0];
            int i17 = ((int[]) objArr[0])[0];
            int i18 = ((int[]) objArr[1])[0];
            String str8 = (String) objArr[r5];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i19 = (~((-230437887) | iUptimeMillis)) | 228594342;
            int i20 = ~((~iUptimeMillis) | 499119102);
            int i21 = i16 + 792871784 + ((i19 | i20) * (-470)) + (((~(iUptimeMillis | (-1843545))) | i20) * 470);
            int i22 = (i21 << 13) ^ i21;
            int i23 = i22 ^ (i22 >>> 17);
            ((int[]) objArr22[3])[0] = i23 ^ (i23 << 5);
            assertInitialized();
            try {
                if (this.mobileKeys == null) {
                    h = (i + 123) % 128;
                    this.mobileKeys = createMobileKeys();
                    i = (h + 119) % 128;
                }
                Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                if (objE11 == null) {
                    int mode2 = View.MeasureSpec.getMode(0) + 1105;
                    int i24 = 17 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1));
                    char mirror = (char) (3234 - AndroidCharacter.getMirror(c2));
                    byte b12 = (byte) 0;
                    Object[] objArr23 = new Object[1];
                    k((byte) 8, b12, b12, objArr23);
                    objE11 = com.assaabloy.mobilekeys.api.internal.e.a(mode2, i24, mirror, -335408735, false, (String) objArr23[0], null);
                }
                long j3 = ((Field) objE11).getLong(null);
                if (j3 == -1 || j3 + 2017 < ((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue()) {
                    Object[] objArr24 = new Object[1];
                    f("\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013", 26 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), true, 16 - View.combineMeasuredStates(0, 0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 262, objArr24);
                    Class<?> cls9 = Class.forName((String) objArr24[0]);
                    Object[] objArr25 = new Object[1];
                    f("ￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b\ufffb\u0004\n", 18 - (ViewConfiguration.getKeyRepeatDelay() >> 16), false, View.getDefaultSize(0, 0) + 11, 269 - (ViewConfiguration.getScrollDefaultDelay() >> 16), objArr25);
                    Context applicationContext2 = (Context) cls9.getMethod((String) objArr25[0], null).invoke(null, null);
                    if (applicationContext2 != null) {
                        applicationContext2 = ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext();
                    }
                    try {
                        Object[] objArr26 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue()), 0, -1101029971};
                        byte[] bArr3 = $$d;
                        Object[] objArr27 = new Object[1];
                        l(bArr3[143], (byte) 76, bArr3[61], objArr27);
                        Class<?> cls10 = Class.forName((String) objArr27[0]);
                        byte b13 = bArr3[12];
                        byte b14 = bArr3[83];
                        Object[] objArr28 = new Object[1];
                        l(b13, b14, (short) (b14 | 98), objArr28);
                        String str9 = (String) objArr28[0];
                        Object[] objArr29 = new Object[1];
                        m(null, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 126, null, "\u0089\u008c\u008a\u0089\u0082\u0085\u008b\u0087\u0089\u0082\u008a\u0089\u0082\u0085\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr29);
                        Class<?> cls11 = Class.forName((String) objArr29[0]);
                        Class cls12 = Integer.TYPE;
                        objArr2 = (Object[]) cls10.getMethod(str9, cls11, cls12, cls12, cls12).invoke(null, objArr26);
                        if (applicationContext2 != null) {
                            Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                            if (objE12 == null) {
                                int iBlue3 = Color.blue(0) + 1105;
                                int iAxisFromString = 17 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                char cLastIndexOf = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c2, 0, 0));
                                byte b15 = (byte) 5;
                                byte b16 = (byte) (b15 - 5);
                                Object[] objArr30 = new Object[1];
                                k(b15, b16, b16, objArr30);
                                objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue3, iAxisFromString, cLastIndexOf, -319531486, false, (String) objArr30[0], null);
                            }
                            ((Field) objE12).set(null, objArr2);
                            try {
                                Long lValueOf3 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                                Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                if (objE13 == null) {
                                    int minimumFlingVelocity = 1105 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                                    int deadChar = KeyEvent.getDeadChar(0, 0) + 18;
                                    char absoluteGravity = (char) (Gravity.getAbsoluteGravity(0, 0) + 3186);
                                    byte b17 = (byte) 0;
                                    Object[] objArr31 = new Object[1];
                                    k((byte) 8, b17, b17, objArr31);
                                    objE13 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity, deadChar, absoluteGravity, -335408735, false, (String) objArr31[0], null);
                                }
                                ((Field) objE13).set(null, lValueOf3);
                            } catch (Exception unused2) {
                                throw new RuntimeException();
                            }
                        }
                    } catch (Throwable th3) {
                        Throwable cause2 = th3.getCause();
                        if (cause2 != null) {
                            throw cause2;
                        }
                        throw th3;
                    }
                } else {
                    Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE14 == null) {
                        int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                        int threadPriority3 = ((Process.getThreadPriority(0) + 20) >> 6) + 18;
                        char keyRepeatTimeout2 = (char) (3186 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                        byte b18 = (byte) 5;
                        byte b19 = (byte) (b18 - 5);
                        Object[] objArr32 = new Object[1];
                        k(b18, b19, b19, objArr32);
                        objE14 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, threadPriority3, keyRepeatTimeout2, -319531486, false, (String) objArr32[0], null);
                    }
                    Object[] objArr33 = (Object[]) ((Field) objE14).get(null);
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i25 = ((int[]) objArr33[0])[0];
                    int i26 = ((int[]) objArr33[1])[0];
                    String str10 = (String) objArr33[r5];
                    int iNextInt = new Random().nextInt();
                    int i27 = ~iNextInt;
                    int i28 = (-601251924) + (((~((-877606435) | iNextInt)) | (~(149892989 | i27))) * (-370)) + (((~(149892989 | iNextInt)) | (~(i27 | (-877606435))) | 144705885) * (-370)) + 900539927;
                    int i29 = (i28 << 13) ^ i28;
                    int i30 = i29 ^ (i29 >>> 17);
                    ((int[]) objArr2[3])[0] = i30 ^ (i30 << 5);
                }
                int i31 = ((int[]) objArr2[1])[0];
                int i32 = ((int[]) objArr2[0])[0];
                if (i32 == i31) {
                    i = (h + 3) % 128;
                    Object[] objArr34 = {new int[]{i}, new int[]{i}, str, new int[1]};
                    int i33 = ((int[]) objArr2[3])[0];
                    int i34 = ((int[]) objArr2[0])[0];
                    int i35 = ((int[]) objArr2[1])[0];
                    String str11 = (String) objArr2[r5];
                    int iIdentityHashCode2 = System.identityHashCode(this);
                    int i36 = ~((-876319015) | (~iIdentityHashCode2));
                    int i37 = i33 + (((((-1023122344) | i36) | (~(876319014 | iIdentityHashCode2))) * (-338)) - 1490255148) + (((~(iIdentityHashCode2 | (-146803330))) | i36) * 338);
                    int i38 = (i37 << 13) ^ i37;
                    int i39 = i38 ^ (i38 >>> 17);
                    ((int[]) objArr34[3])[0] = i39 ^ (i39 << 5);
                    i2 = 0;
                } else {
                    Toast.makeText((Context) null, i32 / (((i32 - 1) * i32) % 2), 0).show();
                    Object[] objArr35 = {new int[]{i}, new int[]{i}, str, new int[1]};
                    int i40 = ((int[]) objArr2[3])[0];
                    int i41 = ((int[]) objArr2[0])[0];
                    int i42 = ((int[]) objArr2[1])[0];
                    String str12 = (String) objArr2[r5];
                    int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                    int i43 = ~elapsedCpuTime;
                    int i44 = i40 + 1607773612 + (((~(elapsedCpuTime | 452127617)) | (~((-274729730) | i43)) | (-452983716)) * (-68)) + ((~((-856099) | i43)) * (-68)) + (((~((-452127618) | i43)) | (-275585828)) * 68);
                    int i45 = (i44 << 13) ^ i44;
                    int i46 = i45 ^ (i45 >>> 17);
                    i2 = 0;
                    ((int[]) objArr35[3])[0] = i46 ^ (i46 << 5);
                }
                Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE15 == null) {
                    int iAlpha = Color.alpha(i2) + 1105;
                    int keyRepeatTimeout3 = 18 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    char maxKeyCode4 = (char) ((KeyEvent.getMaxKeyCode() >> 16) + 3186);
                    byte b20 = (byte) 0;
                    Object[] objArr36 = new Object[1];
                    k((byte) 6, b20, b20, objArr36);
                    objE15 = com.assaabloy.mobilekeys.api.internal.e.a(iAlpha, keyRepeatTimeout3, maxKeyCode4, -320442717, false, (String) objArr36[0], null);
                }
                long j4 = ((Field) objE15).getLong(null);
                if (j4 != -1) {
                    i = (h + 53) % 128;
                    if (j4 + 1990 >= ((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue()) {
                        Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                        if (objE16 == null) {
                            int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1106;
                            int i47 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 18;
                            char packedPositionChild = (char) (3185 - ExpandableListView.getPackedPositionChild(r9));
                            byte b21 = (byte) 0;
                            byte b22 = b21;
                            Object[] objArr37 = new Object[1];
                            k(b21, b22, b22, objArr37);
                            objE16 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, i47, packedPositionChild, -323822119, false, (String) objArr37[0], null);
                        }
                        Object[] objArr38 = (Object[]) ((Field) objE16).get(null);
                        objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                        int i48 = ((int[]) objArr38[0])[0];
                        int i49 = ((int[]) objArr38[1])[0];
                        String str13 = (String) objArr38[r5];
                        int iIdentityHashCode3 = System.identityHashCode(this);
                        int i50 = (-1709935380) + (((~((~iIdentityHashCode3) | 219900700)) | 811602113) * 446) + (((~(iIdentityHashCode3 | 1031502813)) | 136012032) * 446) + 212783216;
                        int i51 = (i50 << 13) ^ i50;
                        int i52 = i51 ^ (i51 >>> 17);
                        ((int[]) objArr3[3])[0] = i52 ^ (i52 << 5);
                    } else {
                        try {
                            Object[] objArr39 = {Integer.valueOf(((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue()), -984506318};
                            byte[] bArr4 = $$d;
                            Object[] objArr40 = new Object[1];
                            l(bArr4[143], (byte) (-bArr4[223]), (short) 98, objArr40);
                            Class<?> cls13 = Class.forName((String) objArr40[0]);
                            byte b23 = bArr4[5];
                            byte b24 = bArr4[83];
                            Object[] objArr41 = new Object[1];
                            l(b23, b24, (short) (b24 | 157), objArr41);
                            String str14 = (String) objArr41[0];
                            Class cls14 = Integer.TYPE;
                            objArr3 = (Object[]) cls13.getMethod(str14, cls14, cls14).invoke(null, objArr39);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                            if (objE3 == null) {
                                int i53 = (ViewConfiguration.getGlobalActionKeyTimeout() > r9 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r9 ? 0 : -1)) + 1104;
                                int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 19;
                                char cKeyCodeFromString = (char) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 3186);
                                byte b25 = (byte) 0;
                                byte b26 = b25;
                                Object[] objArr42 = new Object[1];
                                k(b25, b26, b26, objArr42);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i53, iLastIndexOf2, cKeyCodeFromString, -323822119, false, (String) objArr42[0], null);
                            }
                            ((Field) objE3).set(null, objArr3);
                            try {
                                Long lValueOf4 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                                if (objE4 == null) {
                                    int i54 = 1106 - (SystemClock.uptimeMillis() > r9 ? 1 : (SystemClock.uptimeMillis() == r9 ? 0 : -1));
                                    int minimumFlingVelocity2 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18;
                                    char edgeSlop = (char) (3186 - (ViewConfiguration.getEdgeSlop() >> 16));
                                    byte b27 = (byte) 0;
                                    Object[] objArr43 = new Object[1];
                                    k((byte) 6, b27, b27, objArr43);
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i54, minimumFlingVelocity2, edgeSlop, -320442717, false, (String) objArr43[0], null);
                                }
                                ((Field) objE4).set(null, lValueOf4);
                            } catch (Exception unused3) {
                                throw new RuntimeException();
                            }
                        } catch (Throwable th4) {
                            Throwable cause3 = th4.getCause();
                            if (cause3 != null) {
                                throw cause3;
                            }
                            throw th4;
                        }
                    }
                } else {
                    Object[] objArr310 = {Integer.valueOf(((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue()), -984506318};
                    byte[] bArr5 = $$d;
                    Object[] objArr44 = new Object[1];
                    l(bArr5[143], (byte) (-bArr5[223]), (short) 98, objArr44);
                    Class<?> cls15 = Class.forName((String) objArr44[0]);
                    byte b28 = bArr5[5];
                    byte b29 = bArr5[83];
                    Object[] objArr45 = new Object[1];
                    l(b28, b29, (short) (b29 | 157), objArr45);
                    String str15 = (String) objArr45[0];
                    Class cls16 = Integer.TYPE;
                    objArr3 = (Object[]) cls15.getMethod(str15, cls16, cls16).invoke(null, objArr310);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE3 == null) {
                        int i55 = (ViewConfiguration.getGlobalActionKeyTimeout() > r9 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r9 ? 0 : -1)) + 1104;
                        int iLastIndexOf3 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 19;
                        char cKeyCodeFromString2 = (char) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 3186);
                        byte b210 = (byte) 0;
                        byte b211 = b210;
                        Object[] objArr46 = new Object[1];
                        k(b210, b211, b211, objArr46);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i55, iLastIndexOf3, cKeyCodeFromString2, -323822119, false, (String) objArr46[0], null);
                    }
                    ((Field) objE3).set(null, objArr3);
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE4 == null) {
                        int i56 = 1106 - (SystemClock.uptimeMillis() > r9 ? 1 : (SystemClock.uptimeMillis() == r9 ? 0 : -1));
                        int minimumFlingVelocity3 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18;
                        char edgeSlop2 = (char) (3186 - (ViewConfiguration.getEdgeSlop() >> 16));
                        byte b212 = (byte) 0;
                        Object[] objArr47 = new Object[1];
                        k((byte) 6, b212, b212, objArr47);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i56, minimumFlingVelocity3, edgeSlop2, -320442717, false, (String) objArr47[0], null);
                    }
                    ((Field) objE4).set(null, lValueOf5);
                }
                int i57 = ((int[]) objArr3[1])[0];
                int i58 = ((int[]) objArr3[0])[0];
                if (i58 != i57) {
                    new ArrayList().add((String) objArr3[2]);
                    throw new RuntimeException(String.valueOf(i58));
                }
                Object[] objArr48 = {new int[]{i}, new int[]{i}, str, new int[1]};
                int i59 = ((int[]) objArr3[3])[0];
                int i60 = ((int[]) objArr3[0])[0];
                int i61 = ((int[]) objArr3[1])[0];
                String str16 = (String) objArr3[2];
                int iIdentityHashCode4 = System.identityHashCode(this);
                int i62 = i59 + ((~((~iIdentityHashCode4) | (-167863361))) * 130) + 1689063940 + (((~(iIdentityHashCode4 | (-167863361))) | 22970896) * 130);
                int i63 = (i62 << 13) ^ i62;
                int i64 = i63 ^ (i63 >>> 17);
                ((int[]) objArr48[3])[0] = i64 ^ (i64 << 5);
                Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE17 == null) {
                    int gidForName = 1292 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                    int iMakeMeasureSpec = 19 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
                    byte length4 = (byte) $$a.length;
                    byte b30 = (byte) (length4 - 4);
                    Object[] objArr49 = new Object[1];
                    k(length4, b30, b30, objArr49);
                    objE17 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, iMakeMeasureSpec, cAxisFromString, 844058451, false, (String) objArr49[0], null);
                }
                long j5 = ((Field) objE17).getLong(null);
                if (j5 != -1) {
                    int i65 = i + 25;
                    h = i65 % 128;
                    if (i65 % 2 != 0) {
                        if ((j5 | 1978) >= ((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, new Object[1])).longValue()) {
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                            if (objE8 == null) {
                                int scrollBarFadeDuration = 1293 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                                int scrollBarSize3 = 19 - (ViewConfiguration.getScrollBarSize() >> 8);
                                char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(r9);
                                byte b31 = (byte) 0;
                                Object[] objArr50 = new Object[1];
                                k((byte) 8, b31, b31, objArr50);
                                objE8 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, scrollBarSize3, packedPositionGroup, 899096927, false, (String) objArr50[0], null);
                            }
                            Object[] objArr51 = (Object[]) ((Field) objE8).get(null);
                            objArr4 = new Object[]{new int[1], new int[1], new int[1]};
                            int i66 = ((int[]) objArr51[0])[0];
                            int i67 = ((int[]) objArr51[1])[0];
                            ((int[]) objArr4[0])[0] = i66;
                            ((int[]) objArr4[1])[0] = i67;
                            int iIdentityHashCode5 = System.identityHashCode(this);
                            int i68 = 435772964 + (((~((-904007829) | iIdentityHashCode5)) | 285343748 | (~((-320488488) | iIdentityHashCode5))) * (-754));
                            int i69 = ~((-285343749) | iIdentityHashCode5);
                            int i70 = ~iIdentityHashCode5;
                            int i71 = i68 + ((i69 | (~((-35144740) | i70))) * (-754)) + ((i70 | (-904007829)) * 754) + 1032378733;
                            int i72 = (i71 << 13) ^ i71;
                            int i73 = i72 ^ (i72 >>> 17);
                            ((int[]) objArr4[2])[0] = i73 ^ (i73 << 5);
                        } else {
                            try {
                                Object[] objArr52 = {Integer.valueOf(((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue()), 1032378733};
                                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                                if (objE5 == null) {
                                    int defaultSize = View.getDefaultSize(0, 0) + 1293;
                                    int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                                    char c12 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > r9 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r9 ? 0 : -1)) + 1);
                                    byte b32 = (byte) 0;
                                    Object[] objArr53 = new Object[1];
                                    k((byte) 7, b32, b32, objArr53);
                                    String str17 = (String) objArr53[0];
                                    Class cls17 = Integer.TYPE;
                                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize, offsetBefore, c12, -753260241, false, str17, new Class[]{cls17, cls17});
                                }
                                objArr4 = (Object[]) ((Method) objE5).invoke(null, objArr52);
                                objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                                if (objE6 == null) {
                                    int iMyPid = 1293 - (Process.myPid() >> 22);
                                    int i74 = (SystemClock.elapsedRealtime() > r9 ? 1 : (SystemClock.elapsedRealtime() == r9 ? 0 : -1)) + 18;
                                    char gidForName2 = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                                    byte b33 = (byte) 0;
                                    Object[] objArr54 = new Object[1];
                                    k((byte) 8, b33, b33, objArr54);
                                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid, i74, gidForName2, 899096927, false, (String) objArr54[0], null);
                                }
                                ((Field) objE6).set(null, objArr4);
                                try {
                                    Long lValueOf6 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                                    objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                                    if (objE7 == null) {
                                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0) + 1293;
                                        int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 20;
                                        char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                                        byte length5 = (byte) $$a.length;
                                        byte b34 = (byte) (length5 - 4);
                                        Object[] objArr55 = new Object[1];
                                        k(length5, b34, b34, objArr55);
                                        objE7 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec2, bitsPerPixel, touchSlop, 844058451, false, (String) objArr55[0], null);
                                    }
                                    ((Field) objE7).set(null, lValueOf6);
                                } catch (Exception unused4) {
                                    throw new RuntimeException();
                                }
                            } catch (Throwable th5) {
                                Throwable cause4 = th5.getCause();
                                if (cause4 != null) {
                                    throw cause4;
                                }
                                throw th5;
                            }
                        }
                    } else if (j5 + 1978 >= ((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue()) {
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                        if (objE8 == null) {
                            int scrollBarFadeDuration2 = 1293 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                            int scrollBarSize4 = 19 - (ViewConfiguration.getScrollBarSize() >> 8);
                            char packedPositionGroup2 = (char) ExpandableListView.getPackedPositionGroup(r9);
                            byte b35 = (byte) 0;
                            Object[] objArr56 = new Object[1];
                            k((byte) 8, b35, b35, objArr56);
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration2, scrollBarSize4, packedPositionGroup2, 899096927, false, (String) objArr56[0], null);
                        }
                        Object[] objArr57 = (Object[]) ((Field) objE8).get(null);
                        objArr4 = new Object[]{new int[1], new int[1], new int[1]};
                        int i610 = ((int[]) objArr57[0])[0];
                        int i611 = ((int[]) objArr57[1])[0];
                        ((int[]) objArr4[0])[0] = i610;
                        ((int[]) objArr4[1])[0] = i611;
                        int iIdentityHashCode6 = System.identityHashCode(this);
                        int i612 = 435772964 + (((~((-904007829) | iIdentityHashCode6)) | 285343748 | (~((-320488488) | iIdentityHashCode6))) * (-754));
                        int i613 = ~((-285343749) | iIdentityHashCode6);
                        int i75 = ~iIdentityHashCode6;
                        int i76 = i612 + ((i613 | (~((-35144740) | i75))) * (-754)) + ((i75 | (-904007829)) * 754) + 1032378733;
                        int i77 = (i76 << 13) ^ i76;
                        int i78 = i77 ^ (i77 >>> 17);
                        ((int[]) objArr4[2])[0] = i78 ^ (i78 << 5);
                    } else {
                        Object[] objArr58 = {Integer.valueOf(((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue()), 1032378733};
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                        if (objE5 == null) {
                            int defaultSize2 = View.getDefaultSize(0, 0) + 1293;
                            int offsetBefore2 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                            char c13 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > r9 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r9 ? 0 : -1)) + 1);
                            byte b36 = (byte) 0;
                            Object[] objArr59 = new Object[1];
                            k((byte) 7, b36, b36, objArr59);
                            String str18 = (String) objArr59[0];
                            Class cls18 = Integer.TYPE;
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize2, offsetBefore2, c13, -753260241, false, str18, new Class[]{cls18, cls18});
                        }
                        objArr4 = (Object[]) ((Method) objE5).invoke(null, objArr58);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                        if (objE6 == null) {
                            int iMyPid2 = 1293 - (Process.myPid() >> 22);
                            int i79 = (SystemClock.elapsedRealtime() > r9 ? 1 : (SystemClock.elapsedRealtime() == r9 ? 0 : -1)) + 18;
                            char gidForName3 = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                            byte b37 = (byte) 0;
                            Object[] objArr510 = new Object[1];
                            k((byte) 8, b37, b37, objArr510);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid2, i79, gidForName3, 899096927, false, (String) objArr510[0], null);
                        }
                        ((Field) objE6).set(null, objArr4);
                        Long lValueOf7 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                        if (objE7 == null) {
                            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(0, 0) + 1293;
                            int bitsPerPixel2 = ImageFormat.getBitsPerPixel(0) + 20;
                            char touchSlop2 = (char) (ViewConfiguration.getTouchSlop() >> 8);
                            byte length6 = (byte) $$a.length;
                            byte b38 = (byte) (length6 - 4);
                            Object[] objArr511 = new Object[1];
                            k(length6, b38, b38, objArr511);
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec3, bitsPerPixel2, touchSlop2, 844058451, false, (String) objArr511[0], null);
                        }
                        ((Field) objE7).set(null, lValueOf7);
                    }
                } else {
                    Object[] objArr512 = {Integer.valueOf(((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue()), 1032378733};
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                    if (objE5 == null) {
                        int defaultSize3 = View.getDefaultSize(0, 0) + 1293;
                        int offsetBefore3 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                        char c14 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > r9 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r9 ? 0 : -1)) + 1);
                        byte b39 = (byte) 0;
                        Object[] objArr513 = new Object[1];
                        k((byte) 7, b39, b39, objArr513);
                        String str19 = (String) objArr513[0];
                        Class cls19 = Integer.TYPE;
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize3, offsetBefore3, c14, -753260241, false, str19, new Class[]{cls19, cls19});
                    }
                    objArr4 = (Object[]) ((Method) objE5).invoke(null, objArr512);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                    if (objE6 == null) {
                        int iMyPid3 = 1293 - (Process.myPid() >> 22);
                        int i710 = (SystemClock.elapsedRealtime() > r9 ? 1 : (SystemClock.elapsedRealtime() == r9 ? 0 : -1)) + 18;
                        char gidForName4 = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                        byte b310 = (byte) 0;
                        Object[] objArr514 = new Object[1];
                        k((byte) 8, b310, b310, objArr514);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid3, i710, gidForName4, 899096927, false, (String) objArr514[0], null);
                    }
                    ((Field) objE6).set(null, objArr4);
                    Long lValueOf8 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE7 == null) {
                        int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(0, 0) + 1293;
                        int bitsPerPixel3 = ImageFormat.getBitsPerPixel(0) + 20;
                        char touchSlop3 = (char) (ViewConfiguration.getTouchSlop() >> 8);
                        byte length7 = (byte) $$a.length;
                        byte b311 = (byte) (length7 - 4);
                        Object[] objArr515 = new Object[1];
                        k(length7, b311, b311, objArr515);
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec4, bitsPerPixel3, touchSlop3, 844058451, false, (String) objArr515[0], null);
                    }
                    ((Field) objE7).set(null, lValueOf8);
                }
                Object obj = objArr4[1];
                int i80 = ((int[]) obj)[0];
                Object obj2 = objArr4[0];
                int i81 = ((int[]) obj2)[0];
                if (i81 != i80) {
                    throw new RuntimeException(String.valueOf(i81));
                }
                Object[] objArr60 = {new int[1], new int[1], new int[1]};
                int i82 = ((int[]) objArr4[2])[0];
                int i83 = ((int[]) obj2)[0];
                int i84 = ((int[]) obj)[0];
                ((int[]) objArr60[0])[0] = i83;
                ((int[]) objArr60[1])[0] = i84;
                int iNextInt2 = new Random().nextInt();
                int i85 = i82 + 432924288 + (((~(46340938 | iNextInt2)) | 37820488) * (-502)) + ((~((~iNextInt2) | 667680767)) * (-502)) + (((~(iNextInt2 | (-629860280))) | 46340938) * 502);
                int i86 = (i85 << 13) ^ i85;
                int i87 = i86 ^ (i86 >>> 17);
                ((int[]) objArr60[2])[0] = i87 ^ (i87 << 5);
                Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE18 == null) {
                    int doubleTapTimeout = 1217 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    int i88 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 19;
                    char keyRepeatTimeout4 = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    byte b40 = (byte) 0;
                    Object[] objArr61 = new Object[1];
                    k((byte) 8, b40, b40, objArr61);
                    objE18 = com.assaabloy.mobilekeys.api.internal.e.a(doubleTapTimeout, i88, keyRepeatTimeout4, 1663354293, false, (String) objArr61[0], null);
                }
                long j10 = ((Field) objE18).getLong(null);
                if (j10 == -1 || j10 + 1889 < ((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue()) {
                    try {
                        Object[] objArr62 = {Integer.valueOf(((Integer) Class.forName(str3).getMethod(str4, Object.class).invoke(null, this)).intValue()), 0, 1249710632};
                        Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                        if (objE19 == null) {
                            int keyRepeatTimeout5 = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1217;
                            int iResolveSizeAndState = 19 - View.resolveSizeAndState(0, 0, 0);
                            char minimumFlingVelocity4 = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                            byte b41 = (byte) 0;
                            Object[] objArr63 = new Object[1];
                            k((byte) 7, b41, b41, objArr63);
                            String str20 = (String) objArr63[0];
                            Class cls20 = Integer.TYPE;
                            objE19 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatTimeout5, iResolveSizeAndState, minimumFlingVelocity4, -1463968880, false, str20, new Class[]{cls20, cls20, cls20});
                        }
                        objArr5 = (Object[]) ((Method) objE19).invoke(null, objArr62);
                        Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                        if (objE20 == null) {
                            int maximumDrawingCacheSize = 1217 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                            int gidForName5 = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 20;
                            char c15 = (char) (ExpandableListView.getPackedPositionForGroup(0) > r9 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r9 ? 0 : -1));
                            byte length8 = (byte) $$a.length;
                            byte b42 = (byte) (length8 - 4);
                            Object[] objArr64 = new Object[1];
                            k(length8, b42, b42, objArr64);
                            objE20 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, gidForName5, c15, 1662870441, false, (String) objArr64[0], null);
                        }
                        ((Field) objE20).set(null, objArr5);
                        try {
                            Long lValueOf9 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null)).longValue());
                            Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                            if (objE21 == null) {
                                int iResolveOpacity = 1217 - Drawable.resolveOpacity(0, 0);
                                int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 19;
                                char c16 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                                byte b43 = (byte) 0;
                                Object[] objArr65 = new Object[1];
                                k((byte) 8, b43, b43, objArr65);
                                objE21 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity, longPressTimeout, c16, 1663354293, false, (String) objArr65[0], null);
                            }
                            ((Field) objE21).set(null, lValueOf9);
                        } catch (Exception unused5) {
                            throw new RuntimeException();
                        }
                    } catch (Throwable th6) {
                        Throwable cause5 = th6.getCause();
                        if (cause5 != null) {
                            throw cause5;
                        }
                        throw th6;
                    }
                } else {
                    Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                    if (objE22 == null) {
                        int deadChar2 = 1217 - KeyEvent.getDeadChar(0, 0);
                        int iResolveSize = 19 - View.resolveSize(0, 0);
                        char maxKeyCode5 = (char) (KeyEvent.getMaxKeyCode() >> 16);
                        byte length9 = (byte) $$a.length;
                        byte b44 = (byte) (length9 - 4);
                        Object[] objArr66 = new Object[1];
                        k(length9, b44, b44, objArr66);
                        objE22 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar2, iResolveSize, maxKeyCode5, 1662870441, false, (String) objArr66[0], null);
                    }
                    Object[] objArr67 = (Object[]) ((Field) objE22).get(null);
                    objArr5 = new Object[]{str, str, str, str, new int[]{i}, str, str, str, new int[]{i}, new int[1]};
                    int i89 = ((int[]) objArr67[4])[0];
                    int i90 = ((int[]) objArr67[8])[0];
                    String str21 = (String) objArr67[5];
                    String str22 = (String) objArr67[3];
                    String str23 = (String) objArr67[7];
                    String str24 = (String) objArr67[1];
                    String str25 = (String) objArr67[0];
                    String str26 = (String) objArr67[6];
                    String str27 = (String) objArr67[2];
                    int i91 = ~((int) Runtime.getRuntime().maxMemory());
                    int i92 = 1595000738 + (((~(i91 | 217713243)) | (-771706496)) * (-160)) + (((~(i91 | (-770655784))) | 217713243) * 160) + 1249710632;
                    int i93 = (i92 << 13) ^ i92;
                    int i94 = i93 ^ (i93 >>> 17);
                    ((int[]) objArr5[9])[0] = i94 ^ (i94 << 5);
                }
                int i95 = ((int[]) objArr5[8])[0];
                int i96 = ((int[]) objArr5[4])[0];
                if (i96 == i95) {
                    Object[] objArr68 = {str, str, str, str, new int[]{i}, str, str, str, new int[]{i}, new int[1]};
                    int i97 = ((int[]) objArr5[9])[0];
                    int i98 = ((int[]) objArr5[4])[0];
                    int i99 = ((int[]) objArr5[8])[0];
                    String str28 = (String) objArr5[5];
                    String str29 = (String) objArr5[3];
                    String str30 = (String) objArr5[7];
                    String str31 = (String) objArr5[1];
                    String str32 = (String) objArr5[0];
                    String str33 = (String) objArr5[6];
                    String str34 = (String) objArr5[2];
                    int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                    int i100 = (~((-239768771) | iFreeMemory)) | 202019008;
                    int i101 = i97 + 383603874 + (i100 * 992) + ((i100 | (~((~iFreeMemory) | 786350018))) * (-496)) + ((iFreeMemory | 748600256) * 496);
                    int i102 = (i101 << 13) ^ i101;
                    int i103 = i102 ^ (i102 >>> 17);
                    ((int[]) objArr68[9])[0] = i103 ^ (i103 << 5);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((String) objArr5[5]);
                    arrayList.add((String) objArr5[3]);
                    arrayList.add((String) objArr5[7]);
                    arrayList.add((String) objArr5[1]);
                    arrayList.add((String) objArr5[0]);
                    arrayList.add((String) objArr5[6]);
                    arrayList.add((String) objArr5[2]);
                    int[] iArr3 = new int[i96];
                    int i104 = i96 - 1;
                    iArr3[i104] = 1;
                    Toast.makeText((Context) null, iArr3[((i96 * i104) % 2) - 1], 1).show();
                    Object[] objArr69 = {str, str, str, str, new int[]{i}, str, str, str, new int[]{i}, new int[1]};
                    int i105 = ((int[]) objArr5[9])[0];
                    int i106 = ((int[]) objArr5[4])[0];
                    int i107 = ((int[]) objArr5[8])[0];
                    String str35 = (String) objArr5[5];
                    String str36 = (String) objArr5[3];
                    String str37 = (String) objArr5[7];
                    String str38 = (String) objArr5[1];
                    String str39 = (String) objArr5[0];
                    String str40 = (String) objArr5[6];
                    String str41 = (String) objArr5[2];
                    int i108 = (int) Runtime.getRuntime().totalMemory();
                    int i109 = ~((-485251081) | i108);
                    int i110 = ~i108;
                    int i111 = i105 + 46853032 + ((i109 | (~((-32867) | i110))) * 497) + (((~(i108 | (-32867))) | (~((-503085081) | i110)) | 17834000) * 497);
                    int i112 = (i111 << 13) ^ i111;
                    int i113 = i112 ^ (i112 >>> 17);
                    ((int[]) objArr69[9])[0] = i113 ^ (i113 << 5);
                }
            } catch (ApiException e2) {
                int i114 = ((int[]) objArr22[3])[0];
                int i115 = i114 * i114;
                int i116 = -(575651215 * i114);
                int i117 = (((i115 ^ i116) + ((i115 & i116) << 1)) - (~(-(i114 * 1238578779)))) - 928807816;
                int i118 = i117 >> 25;
                int i119 = (((i118 | (-255)) << 1) - (i118 ^ (-255))) / 128;
                int i120 = (i117 - (~((i119 ^ 1) + ((i119 & 1) << 1)))) - 1;
                int i121 = i117 >> 19;
                int i122 = (((i121 | (-16383)) << 1) - (i121 ^ (-16383))) / 8192;
                int i123 = -(i120 ^ ((i122 ^ 1) + ((i122 & 1) << 1)));
                int i124 = (i123 & 4) + (i123 | 4);
                int i125 = ((i124 >> 18) - 32767) / 16384;
                int i126 = ((i125 | 1) << 1) - (i125 ^ 1);
                throw new IllegalStateException("27,31,11,16,6,Not initialized".substring(107408 / (((-(((i126 | 1) << 1) - (i126 ^ 1))) & i124) * 1918)), e2);
            }
        } catch (Throwable th7) {
            throw th7;
        }
        return this.mobileKeys;
    }

    public final synchronized ReaderConnectionController getReaderConnectionController() {
        try {
            i = (h + 123) % 128;
            assertInitialized();
            if (this.readerConnectionController == null) {
                int i2 = h + 123;
                i = i2 % 128;
                if (i2 % 2 == 0) {
                    this.readerConnectionController = createReaderConnectionController();
                    int i3 = 94 / 0;
                } else {
                    this.readerConnectionController = createReaderConnectionController();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.readerConnectionController;
    }

    public final void initialize(Context context, ApiConfiguration apiConfiguration, ScanConfiguration scanConfiguration) throws Throwable {
        try {
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1479129551);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(Gravity.getAbsoluteGravity(0, 0) + 89, 47 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 28475176, false, null, new Class[0]);
            }
            this.dGHelper = (e) ((Constructor) objE).newInstance(null);
            assertNotDebugSdkOnReleaseBuild(context);
            assertNotInitialized();
            LOGGER.info("Initializing SDK 9.0.2.70");
            this.deviceHelper = new d(context);
            this.context = context.getApplicationContext();
            this.scanConfiguration = scanConfiguration;
            this.apiConfiguration = apiConfiguration;
            this.networkStateChecker = new com.assaabloy.mobilekeys.api.internal.c.d(context);
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(944358865);
            if (objE2 == null) {
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(236 - (Process.myTid() >> 22), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 47, (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 41137), -1641153336, false, null, new Class[0]);
            }
            Object[] objArr = {((Constructor) objE2).newInstance(null)};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-7230906);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Color.alpha(0) + 704, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 42, (char) (4770 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0)), 1509266271, false, "b", new Class[]{com.assaabloy.mobilekeys.common.c.a.e.class});
            }
            ((Method) objE3).invoke(null, objArr);
            this.initialized = true;
            int i2 = h + 21;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 5 / 0;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public final synchronized boolean isInitialized() {
        boolean z;
        int i2 = i;
        z = this.initialized;
        h = (i2 + 99) % 128;
        return z;
    }

    public final MobileKeysLogging logger() {
        i = (h + 61) % 128;
        this.dGHelper.d();
        assertInitialized();
        if (this.mobileKeysLoggingImpl == null) {
            this.mobileKeysLoggingImpl = new com.assaabloy.mobilekeys.api.internal.g.i(this.context, this.apiConfiguration.applicationId());
            i = (h + 93) % 128;
        }
        return this.mobileKeysLoggingImpl;
    }

    private MobileKeysApi() {
        this.uiThreadExecutor = new com.assaabloy.mobilekeys.api.internal.e.e();
    }
}
