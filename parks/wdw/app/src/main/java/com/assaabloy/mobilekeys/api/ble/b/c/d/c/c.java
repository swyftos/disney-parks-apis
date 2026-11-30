package com.assaabloy.mobilekeys.api.ble.b.c.d.c;

import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.b.c.d.g;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.mobilekeys.api.internal.e.b;
import com.assaabloy.mobilekeys.api.internal.e.d;
import com.assaabloy.mobilekeys.api.internal.e.h;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.o;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class c extends com.assaabloy.mobilekeys.api.ble.b.c.d.e.c implements b<Object> {
    private static final byte[] $$g = null;
    private static final int $$h = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger d;
    private static char[] f;
    private static int g;
    private static int h;
    private static long j;
    private static int k;
    private static int o;
    private final d<Object> i;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$i(short r6, int r7, short r8) {
        /*
            int r8 = r8 * 2
            int r8 = 3 - r8
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.c.d.c.c.$$g
            int r7 = 111 - r7
            int r6 = r6 * 2
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r8
            goto L30
        L15:
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r2
        L19:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r7 = r7 + 1
            if (r3 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L30:
            int r7 = -r7
            int r7 = r7 + r0
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.c.c.$$i(short, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        o = 0;
        k = 1;
        h = 0;
        g = 1;
        B();
        Intrinsics.checkNotNullParameter(c.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {c.class};
            Object objE = e.e(1650727570);
            if (objE == null) {
                objE = e.a(704 - (ViewConfiguration.getTouchSlop() >> 8), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 42, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 4771), -1006623861, false, "b", new Class[]{Class.class});
            }
            d = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            k = (o + 5) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public c(Context context, h hVar, g gVar, com.assaabloy.mobilekeys.api.ble.b.c.d.d dVar) {
        super(context, hVar, gVar, dVar);
        this.i = new d<>(hVar, this, 60000L);
    }

    static void B() {
        f = new char[]{33205, 36502, 40910, 44233, 48446, 51715, 56183, 59456, 63651, 2439, 5856, 10116, 13419, 59474, 59239, 62999, 50482, 54473, 41976, 45720, 33262, 37187, 24689, 32533, 20024, 24022, 11507, 15250, 2745};
        j = 1284057995615796193L;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0178  */
    /* JADX WARN: Code duplicated, block: B:36:0x0179  */
    private static void F(int i, char c, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        long j2;
        int i3;
        char c2;
        o oVar = new o();
        long[] jArr = new long[i];
        oVar.a = 0;
        $11 = ($10 + 85) % 128;
        while (true) {
            int i4 = oVar.a;
            if (i4 >= i) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(f[i2 + i4])};
                Object objE = e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    j2 = 0;
                    byte b = (byte) 0;
                    i3 = -171558535;
                    byte b2 = (byte) (b + 1);
                    c2 = 1;
                    objE = e.a(1217 - Color.alpha(0), Color.argb(0, 0, 0, 0) + 19, (char) (KeyEvent.getMaxKeyCode() >> 16), 1794125508, false, $$i(b, b2, (byte) (b2 - 1)), new Class[]{cls});
                } else {
                    j2 = 0;
                    i3 = -171558535;
                    c2 = 1;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j3 = i4;
                long j4 = j;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c);
                objArr3[2] = Long.valueOf(j4);
                objArr3[c2] = Long.valueOf(j3);
                objArr3[0] = l;
                Object objE2 = e.e(1318219869);
                if (objE2 == null) {
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 2099;
                    int i5 = 19 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    char cGreen = (char) (60986 - Color.green(0));
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    String str$$i = $$i(b3, b4, b4);
                    Class cls2 = Long.TYPE;
                    objE2 = e.a(iKeyCodeFromString, i5, cGreen, -386512572, false, str$$i, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[c2] = oVar;
                objArr4[0] = oVar;
                Object objE3 = e.e(i3);
                if (objE3 == null) {
                    objE3 = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 2387, 17 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) ((SystemClock.elapsedRealtime() > j2 ? 1 : (SystemClock.elapsedRealtime() == j2 ? 0 : -1)) + 4678), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i) {
                objArr[0] = new String(cArr);
                return;
            }
            $10 = ($11 + 83) % 128;
            cArr[i10] = (char) jArr[i10];
            Object[] objArr5 = {oVar, oVar};
            Object objE4 = e.e(-171558535);
            if (objE4 == null) {
                objE4 = e.a(ExpandableListView.getPackedPositionChild(0L) + 2387, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 17, (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
        }
    }

    static void init$0() {
        $$g = new byte[]{17, -32, 61, -42};
        $$h = 136;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.e.c
    public final ScanSettings.Builder b(int i) {
        int i2 = h + 101;
        g = i2 % 128;
        int i3 = i2 % 2;
        ScanSettings.Builder builderB = super.b(i);
        ScanSettings.Builder callbackType = (i3 == 0 ? builderB.setMatchMode(0) : builderB.setMatchMode(1)).setCallbackType(1);
        int i4 = h + 125;
        g = i4 % 128;
        if (i4 % 2 != 0) {
            return callbackType;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x006e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0068  */
    @Override // com.assaabloy.mobilekeys.api.internal.e.b
    public final void c(Object obj) throws Throwable {
        int i = h + 67;
        g = i % 128;
        if (i % 2 == 0) {
            Log4KeysLogger log4KeysLogger = d;
            Object[] objArr = new Object[1];
            F(12 % TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (30370 - (ViewConfiguration.getMinimumFlingVelocity() / 84)), View.combineMeasuredStates(0, 0), objArr);
            log4KeysLogger.debug(((String) objArr[0]).intern());
            if (!v()) {
                if (d()) {
                    g = (h + 55) % 128;
                    Log4KeysLogger log4KeysLogger2 = d;
                    Object[] objArr2 = new Object[1];
                    F(16 - Color.argb(0, 0, 0, 0), (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 7395), Color.rgb(0, 0, 0) + 16777229, objArr2);
                    log4KeysLogger2.debug(((String) objArr2[0]).intern());
                    a();
                }
            }
        } else {
            Log4KeysLogger log4KeysLogger3 = d;
            Object[] objArr3 = new Object[1];
            F(13 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 29977), View.combineMeasuredStates(0, 0), objArr3);
            log4KeysLogger3.debug(((String) objArr3[0]).intern());
            if (!v()) {
                if (d()) {
                    g = (h + 55) % 128;
                    Log4KeysLogger log4KeysLogger4 = d;
                    Object[] objArr4 = new Object[1];
                    F(16 - Color.argb(0, 0, 0, 0), (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 7395), Color.rgb(0, 0, 0) + 16777229, objArr4);
                    log4KeysLogger4.debug(((String) objArr4[0]).intern());
                    a();
                }
            }
        }
        h = (g + 41) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.e.c, com.assaabloy.mobilekeys.api.ble.b.c.d.e
    public final boolean o() throws Throwable {
        d<Object> dVar;
        boolean z;
        int i = g + 125;
        h = i % 128;
        if (i % 2 != 0) {
            dVar = this.i;
            z = true;
        } else {
            dVar = this.i;
            z = false;
        }
        dVar.d = z;
        dVar.c.d(dVar);
        boolean zO = super.o();
        h = (g + 37) % 128;
        return zO;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.e.c, com.assaabloy.mobilekeys.api.ble.b.c.d.e
    public final void p() throws Throwable {
        g = (h + 103) % 128;
        d<Object> dVar = this.i;
        dVar.d = false;
        dVar.c.d(dVar);
        super.p();
        int i = h + 71;
        g = i % 128;
        if (i % 2 == 0) {
            int i2 = 33 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.e.c, com.assaabloy.mobilekeys.api.ble.b.c.d.e
    public final boolean t() throws Throwable {
        g = (h + 95) % 128;
        d<Object> dVar = this.i;
        long j2 = dVar.a;
        dVar.b = null;
        dVar.d = true;
        dVar.c.c(dVar, j2);
        boolean zT = super.t();
        int i = h + 93;
        g = i % 128;
        if (i % 2 == 0) {
            int i2 = 38 / 0;
        }
        return zT;
    }
}
