package com.assaabloy.mobilekeys.api.internal;

import android.app.Notification;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.BleScanService;
import com.assaabloy.mobilekeys.api.ble.OpeningResult;
import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.ble.ServiceNotInForegroundException;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.hce.HceService;
import com.assaabloy.mobilekeys.api.hce.NfcParameters;
import com.assaabloy.mobilekeys.api.network.NetworkParameters;
import com.assaabloy.mobilekeys.api.network.NetworkReaderController;
import com.assaabloy.mobilekeys.api.network.NfcTagNetworkReaderActivity;
import com.assaabloy.mobilekeys.api.util.AndroidComponentUtil;
import com.assaabloy.mobilekeys.api.util.ContextUtilKtKt;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class o implements ReaderConnectionController, ReaderConnectionListener {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int g;
    private static int j;
    private static int n;

    @NotNull
    private final NetworkReaderController a;

    @NotNull
    private final NfcParameters b;

    @NotNull
    private final Context c;

    @NotNull
    private final Lazy d;

    @NotNull
    private final ScanConfiguration e;
    private boolean f;

    @Nullable
    private Function0<Unit> h;

    @NotNull
    private final Log4KeysLogger i;

    /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Handler> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        public static final a a;
        private static int b;
        private static int c;
        private static int d;
        private static int e;
        private static int j;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r5, byte r6, byte r7) {
            /*
                int r6 = r6 * 2
                int r6 = r6 + 102
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.o.a.$$a
                int r7 = r7 * 4
                int r7 = 4 - r7
                int r5 = r5 * 2
                int r1 = r5 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L17
                r3 = r6
                r4 = r2
                r6 = r5
                goto L27
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r6
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r5) goto L25
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L25:
                r3 = r0[r7]
            L27:
                int r6 = r6 + r3
                int r7 = r7 + 1
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.o.a.$$c(int, byte, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            c = 0;
            j = 1;
            b = 0;
            d = 1;
            b();
            a = new a();
            int i = j + 45;
            c = i % 128;
            if (i % 2 != 0) {
                int i2 = 84 / 0;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        a() throws Throwable {
            Object[] objArr = new Object[1];
            f(2 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), true, "\u0011\f\uffdf￡\u0017\f", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 6, (Process.myPid() >> 22) + 259, objArr);
            String strIntern = ((String) objArr[0]).intern();
            Object[] objArr2 = new Object[1];
            f(4 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), false, "￮\uffd8\uffd9\u0006￬\u0019\u001e\u0019$", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 8, Gravity.getAbsoluteGravity(0, 0) + 246, objArr2);
            super(0, Handler.class, strIntern, ((String) objArr2[0]).intern(), 0);
        }

        static void b() {
            e = -2108220402;
        }

        @NotNull
        private static Handler c() {
            Handler handler = new Handler();
            int i = b + 111;
            d = i % 128;
            if (i % 2 != 0) {
                return handler;
            }
            throw null;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x018b  */
        /* JADX WARN: Code duplicated, block: B:43:0x018c  */
        private static void f(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
            char[] charArray;
            int i4;
            char[] cArr;
            Throwable cause;
            int i5 = ($10 + 107) % 128;
            $11 = i5;
            if (str != null) {
                $10 = (i5 + 47) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr2 = charArray;
            com.e.b.m mVar = new com.e.b.m();
            char[] cArr3 = new char[i2];
            int i10 = 0;
            mVar.d = 0;
            while (true) {
                int i11 = mVar.d;
                if (i11 >= i2) {
                    break;
                }
                $11 = ($10 + 77) % 128;
                char c2 = cArr2[i11];
                mVar.e = c2;
                char c3 = (char) (i3 + c2);
                cArr3[i11] = c3;
                try {
                    Object[] objArr2 = new Object[2];
                    objArr2[1] = Integer.valueOf(e);
                    objArr2[i10] = Integer.valueOf(c3);
                    Object objE = e.e(-1799938123);
                    if (objE == null) {
                        int packedPositionChild = 1273 - ExpandableListView.getPackedPositionChild(0L);
                        int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i10) + 19;
                        char c4 = (char) ((ExpandableListView.getPackedPositionForChild(i10, i10) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i10, i10) == 0L ? 0 : -1)) + 1);
                        byte b2 = (byte) i10;
                        byte b3 = b2;
                        String str$$c = $$c(b2, b3, b3);
                        Class cls = Integer.TYPE;
                        objE = e.a(packedPositionChild, offsetBefore, c4, 852698796, false, str$$c, new Class[]{cls, cls});
                    }
                    cArr3[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = mVar;
                    objArr3[i10] = mVar;
                    Object objE2 = e.e(224540892);
                    if (objE2 == null) {
                        int keyRepeatTimeout = 1161 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        int i12 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 18;
                        int i13 = i10;
                        char offsetBefore2 = (char) (4786 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i13));
                        byte b4 = (byte) i13;
                        byte b5 = (byte) (b4 + 1);
                        objE2 = e.a(keyRepeatTimeout, i12, offsetBefore2, -1425669691, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{Object.class, Object.class});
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
            if (i > 0) {
                $10 = ($11 + 93) % 128;
                mVar.c = i;
                char[] cArr4 = new char[i2];
                System.arraycopy(cArr3, 0, cArr4, 0, i2);
                int i14 = mVar.c;
                System.arraycopy(cArr4, 0, cArr3, i2 - i14, i14);
                int i15 = mVar.c;
                System.arraycopy(cArr4, i15, cArr3, 0, i2 - i15);
            }
            if (z) {
                int i16 = $11 + 25;
                $10 = i16 % 128;
                if (i16 % 2 != 0) {
                    cArr = new char[i2];
                    i4 = 0;
                } else {
                    i4 = 0;
                    cArr = new char[i2];
                }
                mVar.d = i4;
                while (true) {
                    int i17 = mVar.d;
                    if (i17 >= i2) {
                        break;
                    }
                    cArr[i17] = cArr3[(i2 - i17) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = e.e(224540892);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = (byte) (b10 + 1);
                        objE3 = e.a((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1160, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 19, (char) (4786 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), -1425669691, false, $$c(b10, b11, (byte) (b11 - 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                cArr3 = cArr;
            }
            objArr[0] = new String(cArr3);
        }

        static void init$0() {
            $$a = new byte[]{72, -13, -17, -104};
            $$b = 91;
        }

        public final /* synthetic */ Object invoke() {
            int i = d + 85;
            b = i % 128;
            if (i % 2 != 0) {
                c();
                throw null;
            }
            Handler handlerC = c();
            int i2 = b + 19;
            d = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 63 / 0;
            }
            return handlerC;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r7, byte r8, int r9) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 1
            int r8 = r8 * 2
            int r8 = r8 + 102
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.o.$$a
            int r9 = r9 * 3
            int r9 = 4 - r9
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r0
            r4 = r2
            r0 = r9
            goto L2b
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L2b:
            int r9 = -r9
            int r0 = r0 + 1
            int r8 = r8 + r9
            r9 = r0
            r0 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.o.$$c(byte, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        n = 1;
        g = -2108220219;
    }

    public o(@NotNull Context context, @NotNull ScanConfiguration scanConfiguration, @NotNull NfcParameters nfcParameters, @NotNull NetworkReaderController networkReaderController) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(scanConfiguration, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(nfcParameters, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(networkReaderController, ResidentOffersDataFactory.EMPTY_STRING);
        this.e = scanConfiguration;
        this.b = nfcParameters;
        this.a = networkReaderController;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, ResidentOffersDataFactory.EMPTY_STRING);
        this.c = applicationContext;
        this.d = LazyKt.lazy(a.a);
        try {
            Object[] objArr = {o.class};
            Object objE = e.e(1650727570);
            this.i = (Log4KeysLogger) ((Method) (objE == null ? e.a((ViewConfiguration.getTapTimeout() >> 16) + 704, Color.red(0) + 42, (char) (4770 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private final Handler b() {
        j = (n + 87) % 128;
        Handler handler = (Handler) this.d.getValue();
        n = (j + 109) % 128;
        return handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(o oVar, int i) {
        int i2 = n + 109;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(oVar, ResidentOffersDataFactory.EMPTY_STRING);
            a((int) SystemClock.uptimeMillis(), -144155908, 144155908, (int) Runtime.getRuntime().maxMemory(), (int) Runtime.getRuntime().totalMemory(), new Object[]{oVar, Integer.valueOf(i)}, Thread.currentThread().getPriority());
        } else {
            Intrinsics.checkNotNullParameter(oVar, ResidentOffersDataFactory.EMPTY_STRING);
            a((int) SystemClock.uptimeMillis(), -144155908, 144155908, (int) Runtime.getRuntime().maxMemory(), (int) Runtime.getRuntime().totalMemory(), new Object[]{oVar, Integer.valueOf(i - 1)}, Thread.currentThread().getPriority());
        }
        j = (n + 109) % 128;
    }

    private static /* synthetic */ Object e(Object[] objArr) throws Throwable {
        final o oVar = (o) objArr[0];
        final int iIntValue = ((Number) objArr[1]).intValue();
        if (ContextUtilKtKt.isInForeground(oVar.c)) {
            BleScanService.startScanning(oVar.c);
            return null;
        }
        if (iIntValue > 0) {
            j = (n + 39) % 128;
            oVar.b().postDelayed(new Runnable() { // from class: com.assaabloy.mobilekeys.api.internal.a
                @Override // java.lang.Runnable
                public final void run() {
                    o.d(this.a, iIntValue);
                }
            }, 200L);
            return null;
        }
        Log4KeysLogger log4KeysLogger = oVar.i;
        Object[] objArr2 = new Object[1];
        k(46 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), true, "\r\u0004ﾾ\u0002\u0003\u0006\u0001\uffff\u0003\u0010ﾾ\u0010\u0003\u0014\u0003\fﾾ\f\r\u0007\u0012\uffff\u0001\u0007\n\u000e\u000e\uffffﾾ\uffd9\u0005\f\u0007\f\f\uffff\u0001\u0011ﾾ\u0005\f\u0007\u0012\u0010\r\u0000\uffdf\u0002\f\u0013\r\u0010\u0005\u0003\u0010", Color.red(0) + 55, (ViewConfiguration.getScrollBarSize() >> 8) + 207, objArr2);
        log4KeysLogger.warn(((String) objArr2[0]).intern());
        int i = j + 97;
        n = i % 128;
        if (i % 2 == 0) {
            int i2 = 36 / 0;
        }
        return null;
    }

    static void init$0() {
        $$a = new byte[]{118, SeosApduFactory.INS_CORE_ADMINISTRATION, -46, -115};
        $$b = 86;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0166  */
    /* JADX WARN: Code duplicated, block: B:39:0x0167  */
    private static void k(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        int i4;
        Throwable cause;
        int i5;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr = new char[i2];
        int i10 = 0;
        mVar.d = 0;
        $10 = ($11 + 91) % 128;
        while (true) {
            int i11 = mVar.d;
            if (i11 >= i2) {
                break;
            }
            $11 = ($10 + 81) % 128;
            char c = charArray[i11];
            mVar.e = c;
            char c2 = (char) (i3 + c);
            cArr[i11] = c2;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(g);
                objArr2[i10] = Integer.valueOf(c2);
                Object objE = e.e(-1799938123);
                if (objE == null) {
                    int iCombineMeasuredStates = 1274 - View.combineMeasuredStates(i10, i10);
                    int threadPriority = ((Process.getThreadPriority(i10) + 20) >> 6) + 19;
                    char c3 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    i5 = 224540892;
                    byte b = (byte) i10;
                    byte b2 = b;
                    String str$$c = $$c(b, b2, b2);
                    Class cls = Integer.TYPE;
                    objE = e.a(iCombineMeasuredStates, threadPriority, c3, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    i5 = 224540892;
                }
                cArr[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i10] = mVar;
                Object objE2 = e.e(i5);
                if (objE2 == null) {
                    int i12 = i10;
                    int iRgb = Color.rgb(i12, i12, i12) + 16778377;
                    int absoluteGravity = 19 - Gravity.getAbsoluteGravity(i12, i12);
                    char offsetBefore = (char) (4786 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i12));
                    byte b3 = (byte) i12;
                    byte b4 = (byte) (b3 + 1);
                    objE2 = e.a(iRgb, absoluteGravity, offsetBefore, -1425669691, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class, Object.class});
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
        if (i > 0) {
            mVar.c = i;
            char[] cArr2 = new char[i2];
            i4 = 0;
            System.arraycopy(cArr, 0, cArr2, 0, i2);
            int i13 = mVar.c;
            System.arraycopy(cArr2, 0, cArr, i2 - i13, i13);
            int i14 = mVar.c;
            System.arraycopy(cArr2, i14, cArr, 0, i2 - i14);
        } else {
            i4 = 0;
        }
        if (z) {
            char[] cArr3 = new char[i2];
            mVar.d = i4;
            while (true) {
                int i15 = mVar.d;
                if (i15 >= i2) {
                    break;
                }
                cArr3[i15] = cArr[(i2 - i15) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = e.e(224540892);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = (byte) (b5 + 1);
                    objE3 = e.a(1160 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), 19 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 4786), -1425669691, false, $$c(b5, b10, (byte) (b10 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    @NotNull
    public final NetworkReaderController c() {
        Object[] objArr = {this};
        return (NetworkReaderController) a((int) Process.getStartElapsedRealtime(), -400159443, 400159444, new Random().nextInt(), new Random().nextInt(1613000465), objArr, new Random().nextInt(1126941835));
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    public final int countReaders() {
        int i = n + 115;
        j = i % 128;
        int i2 = i % 2;
        List<Reader> listListReaders = this.e.getRootOpeningTrigger().listReaders();
        if (i2 == 0) {
            return listListReaders.size();
        }
        listListReaders.size();
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    public final void disableHce() {
        n = (j + 5) % 128;
        AndroidComponentUtil.toggleComponent(this.c, HceService.class, false);
        j = (n + 59) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    public final void disableNetworkOpeningsViaNfc() {
        NfcTagNetworkReaderActivity.Companion companion;
        boolean z;
        int i = j + 113;
        n = i % 128;
        if (i % 2 == 0) {
            companion = NfcTagNetworkReaderActivity.Companion;
            z = true;
        } else {
            companion = NfcTagNetworkReaderActivity.Companion;
            z = false;
        }
        companion.setEnabled(z);
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    public final void enableHce() {
        n = (j + 25) % 128;
        AndroidComponentUtil.toggleComponent(this.c, HceService.class, true);
        int i = n + 57;
        j = i % 128;
        if (i % 2 != 0) {
            int i2 = 91 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    public final void enableNetworkOpeningsViaNfc() {
        n = (j + 61) % 128;
        NfcTagNetworkReaderActivity.Companion.setEnabled(true);
        int i = n + 107;
        j = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    public final NetworkParameters getNetworkParameters() {
        n = (j + 119) % 128;
        NetworkParameters networkParametersNetworkConfiguration = this.a.networkConfiguration();
        int i = n + 103;
        j = i % 128;
        if (i % 2 == 0) {
            return networkParametersNetworkConfiguration;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    @NotNull
    public final NfcParameters getNfcParameters() {
        Object[] objArr = {this};
        return (NfcParameters) a((int) SystemClock.elapsedRealtime(), -1637275113, 1637275115, (int) SystemClock.uptimeMillis(), Process.myTid(), objArr, (int) Runtime.getRuntime().totalMemory());
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    @NotNull
    public final ScanConfiguration getScanConfiguration() {
        int i = j + 79;
        n = i % 128;
        int i2 = i % 2;
        ScanConfiguration scanConfiguration = this.e;
        if (i2 == 0) {
            int i3 = 97 / 0;
        }
        return scanConfiguration;
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    public final boolean isConnected() {
        int i = n;
        int i2 = i + 83;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.f;
        int i3 = i + 49;
        j = i3 % 128;
        if (i3 % 2 == 0) {
            return z;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    public final boolean isScanning() {
        boolean zIsServiceRunning;
        int i = n + 19;
        j = i % 128;
        int i2 = i % 2;
        Context context = this.c;
        if (i2 != 0) {
            zIsServiceRunning = AndroidComponentUtil.isServiceRunning(context, BleScanService.class);
            int i3 = 45 / 0;
        } else {
            zIsServiceRunning = AndroidComponentUtil.isServiceRunning(context, BleScanService.class);
        }
        int i4 = n + 111;
        j = i4 % 128;
        if (i4 % 2 == 0) {
            return zIsServiceRunning;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    public final List<Reader> listReaders() {
        j = (n + 27) % 128;
        List<Reader> listListReaders = this.e.getRootOpeningTrigger().listReaders();
        int i = j + 121;
        n = i % 128;
        if (i % 2 != 0) {
            return listListReaders;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public final void onReaderConnectionClosed(@Nullable Reader reader, @Nullable OpeningResult openingResult) {
        int i = n + 77;
        j = i % 128;
        if (i % 2 == 0) {
            d();
        } else {
            d();
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public final void onReaderConnectionFailed(@Nullable Reader reader, @Nullable OpeningType openingType, @Nullable OpeningStatus openingStatus) {
        int priority = Thread.currentThread().getPriority();
        int i = (int) Runtime.getRuntime().totalMemory();
        a(priority, -972635758, 972635761, i, new Random().nextInt(208119019), new Object[]{this, reader, openingType, openingStatus}, (int) SystemClock.elapsedRealtime());
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public final void onReaderConnectionOpened(@Nullable Reader reader, @Nullable OpeningType openingType) {
        int priority = Thread.currentThread().getPriority();
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        a(priority, -1827704031, 1827704035, startUptimeMillis, Process.myTid(), new Object[]{this, reader, openingType}, (int) Process.getElapsedCpuTime());
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    public final void openNetworkReader(@NotNull String str) {
        n = (j + 33) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        this.a.openNetworkReader(Uri.parse(str));
        int i = j + 27;
        n = i % 128;
        if (i % 2 == 0) {
            int i2 = 35 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    public final void openReader(@NotNull Reader reader, @NotNull OpeningType openingType) {
        n = (j + 109) % 128;
        Intrinsics.checkNotNullParameter(reader, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(openingType, ResidentOffersDataFactory.EMPTY_STRING);
        this.e.getRootOpeningTrigger().openReader(reader, openingType);
        j = (n + 61) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    public final void startForegroundScanning(@Nullable Notification notification) throws Throwable {
        int i = j + 27;
        n = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        if (notification == null) {
            Object[] objArr = new Object[1];
            k((ViewConfiguration.getFadingEdgeLength() >> 16) + 4, true, "\u0007\u0012\r\f\n\n\u0013\fﾾ\u0003\u0000ﾾ\u0012\r\fﾾ\u0012\u0011\u0013\u000bﾾ\f\r\u0007\u0012\uffff\u0001\u0007\u0004", 29 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), View.resolveSizeAndState(0, 0, 0) + 207, objArr);
            throw new IllegalArgumentException(((String) objArr[0]).intern().toString());
        }
        Log4KeysLogger log4KeysLogger = this.i;
        Object[] objArr2 = new Object[1];
        k(TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 20, true, "ￄ\u0012\u0005\u0007\u0017ￄ￩\ufff0￦ￄ\u000b\u0012\r\u0018\u0005\r\u0018\r\u0012￭ￍ\b\u0012\u0019\u0013\u0016\u000b\t\u0016\u0013\nￌￄ\t\u0007\r\u001a\u0016\t\u0017", Color.blue(0) + 40, Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 202, objArr2);
        log4KeysLogger.debug(((String) objArr2[0]).intern());
        BleScanService.startForegroundScanning(this.c, notification);
        j = (n + 57) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    public final void startScanning() throws Throwable {
        n = (j + 59) % 128;
        if (!this.e.allowBackgroundScanning()) {
            Object[] objArr = new Object[1];
            k(90 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), false, "\r\r\u0010\u0018\u0006\u0005\uffc1\u0003\u001a\uffc1\u0005\u0006\u0007\u0002\u0016\r\u0015ￏ\uffc1\ufff5\u0010\uffc1\u0004\t\u0002\u000f\b\u0006\uffc1\u0015\t\n\u0014\uffc1\u0003\u0006\t\u0002\u0017\n\u0010\u0013ￍ\uffc1\u0014\u0006\u0006\uffc1\ufff4\u0004\u0002\u000f￤\u0010\u000f\u0007\n\b\u0016\u0013\u0002\u0015\n\u0010\u000fￛￛ\u0002\r\r\u0010\u0018￣\u0002\u0004\f\b\u0013\u0010\u0016\u000f\u0005\ufff4\u0004\u0002\u000f\u000f\n\u000f\b￣\u0002\u0004\f\b\u0013\u0010\u0016\u000f\u0005\uffc1\u0014\u0004\u0002\u000f\u000f\n\u000f\b\uffc1\n\u0014\uffc1\u000f\u0010\u0015\uffc1\u0002", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 117, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 203, objArr);
            throw new ServiceNotInForegroundException(((String) objArr[0]).intern());
        }
        Log4KeysLogger log4KeysLogger = this.i;
        Object[] objArr2 = new Object[1];
        k((ViewConfiguration.getTapTimeout() >> 16) + 9, false, "\u0007\u000f\u000b\u0016\u0013\u0019\u0012\bￍ￭\u0012\r\u0018\r\u0005\u0018\r\u0012\u000bￄ￦\ufff0￩ￄ\u0017\u0007\u0005\u0012ￄ\u0017\t\u0016\u001a\r\u0007\tￄￌ\u0006\u0005", Drawable.resolveOpacity(0, 0) + 40, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + androidx.recyclerview.widget.l.e.DEFAULT_DRAG_ANIMATION_DURATION, objArr2);
        log4KeysLogger.debug(((String) objArr2[0]).intern());
        b().removeCallbacksAndMessages(null);
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        a(iUptimeMillis, -144155908, 144155908, iMaxMemory, (int) Runtime.getRuntime().totalMemory(), new Object[]{this, 3}, Thread.currentThread().getPriority());
        int i = j + 123;
        n = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ReaderConnectionController
    public final void stopScanning() {
        int i = j + 119;
        n = i % 128;
        if (i % 2 != 0) {
            b().removeCallbacksAndMessages(null);
            BleScanService.stopScanning(this.c);
        } else {
            b().removeCallbacksAndMessages(null);
            BleScanService.stopScanning(this.c);
            int i2 = 48 / 0;
        }
    }

    public static /* synthetic */ Object a(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i10) {
        int i11 = ~(i2 | i);
        int i12 = ~i2;
        int i13 = ~i;
        int i14 = i12 | i13;
        int i15 = i11 | (~(i14 | i3));
        int i16 = i13 | i2;
        int i17 = (~i14) | i3;
        int i18 = i3 + i2 + i4 + ((-1587644119) * i10) + (1302866265 * i5);
        int i19 = i18 * i18;
        int i20 = (i3 * (-1579585154)) + 1163788288 + ((-1579585154) * i2) + ((-914001539) * i15) + (i16 * 914001539) + (914001539 * i17) + ((-665583616) * i4) + (1500774400 * i10) + ((-1456209920) * i5) + ((-2144468992) * i19);
        int i21 = ((i3 * (-855313886)) - 1253577507) + (i2 * (-855313886)) + (i15 * (-13)) + (i16 * 13) + (i17 * 13) + (i4 * (-855313873)) + (i10 * (-1467678585)) + (i5 * 593082711) + (i19 * 74579968);
        int i22 = i20 + (i21 * i21 * (-1668153344));
        if (i22 == 1) {
            return b(objArr);
        }
        if (i22 != 2) {
            if (i22 != 3) {
                return i22 != 4 ? e(objArr) : a(objArr);
            }
            return d(objArr);
        }
        o oVar = (o) objArr[0];
        int i23 = (j + 9) % 128;
        n = i23;
        NfcParameters nfcParameters = oVar.b;
        j = (i23 + 21) % 128;
        return nfcParameters;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        o oVar = (o) objArr[0];
        int i = j + 41;
        n = i % 128;
        int i2 = i % 2;
        NetworkReaderController networkReaderController = oVar.a;
        if (i2 != 0) {
            return networkReaderController;
        }
        throw null;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        o oVar = (o) objArr[0];
        int i = j + 105;
        n = i % 128;
        if (i % 2 != 0) {
            oVar.d();
            n = (j + 119) % 128;
            return null;
        }
        oVar.d();
        throw null;
    }

    public final void a(@Nullable Function0<Unit> function0) {
        int i = n;
        int i2 = i + 33;
        j = i2 % 128;
        int i3 = i2 % 2;
        this.h = function0;
        if (i3 != 0) {
            int i4 = 78 / 0;
        }
        j = (i + 103) % 128;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        o oVar = (o) objArr[0];
        int i = j;
        n = (i + 9) % 128;
        oVar.f = true;
        int i2 = i + 101;
        n = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private final void a(int i) {
        Object[] objArr = {this, Integer.valueOf(i)};
        a((int) SystemClock.uptimeMillis(), -144155908, 144155908, (int) Runtime.getRuntime().maxMemory(), (int) Runtime.getRuntime().totalMemory(), objArr, Thread.currentThread().getPriority());
    }

    private final void d() {
        this.f = false;
        Function0<Unit> function0 = this.h;
        if (function0 != null) {
            n = (j + 31) % 128;
            function0.invoke();
        }
        this.h = null;
        int i = j + 41;
        n = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
