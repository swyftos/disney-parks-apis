package com.assaabloy.mobilekeys.api.ble.b.d.b;

import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.ble.SessionState;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e.h;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.j;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger d;
    private static int f;
    private static long h;
    private static int i;
    private static int k;
    private static int o;
    private final a c;
    private final h e;
    private final Context g;
    private final com.assaabloy.mobilekeys.api.ble.b.c.e.d j;
    private final Runnable b = new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.d.b.f
        @Override // java.lang.Runnable
        public final void run() {
            this.a.e();
        }
    };
    private final Runnable a = new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.d.b.g
        @Override // java.lang.Runnable
        public final void run() {
            this.a.b();
        }
    };

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, int r7, byte r8) {
        /*
            int r8 = r8 * 3
            int r8 = 4 - r8
            int r6 = r6 * 4
            int r0 = 1 - r6
            int r7 = r7 * 57
            int r7 = r7 + 65
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.d.b.d.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L19
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2e
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r8 = -r8
            int r7 = r7 + r8
            int r8 = r1 + 1
            r1 = r3
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.d.$$c(int, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        k = 0;
        o = 1;
        f = 0;
        i = 1;
        l();
        Intrinsics.checkNotNullParameter(d.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {d.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(Drawable.resolveOpacity(0, 0) + 704, 41 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (KeyEvent.getDeadChar(0, 0) + 4770), -1006623861, false, "b", new Class[]{Class.class});
            }
            d = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            int i2 = k + 21;
            o = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 75 / 0;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public d(h hVar, Context context, a aVar, com.assaabloy.mobilekeys.api.ble.b.c.e.d dVar) {
        this.e = hVar;
        this.g = context;
        this.c = aVar;
        this.j = dVar;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        d dVar = (d) objArr[0];
        int i2 = i;
        int i3 = i2 + 3;
        f = i3 % 128;
        int i4 = i3 % 2;
        a aVar = dVar.c;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 91;
        f = i5 % 128;
        if (i5 % 2 == 0) {
            return aVar;
        }
        throw null;
    }

    public static /* synthetic */ Object e(int i2, int i3, int i4, int i5, Object[] objArr, int i10, int i11) {
        int i12 = ~i2;
        int i13 = ~(i12 | i3);
        int i14 = (~(i12 | i10)) | i13 | (~(i3 | i10));
        int i15 = (~(i12 | (~i10))) | i13;
        int i16 = (~(i10 | i2)) | (~((~i3) | i2));
        int i17 = i2 + i3 + i4 + (929125522 * i5) + (1849324972 * i11);
        int i18 = i17 * i17;
        int i19 = (1419820811 * i2) + 1146290176 + ((-1462591364) * i3) + (i14 * 470851707) + (470851707 * i15) + ((-470851707) * i16) + ((-1933443072) * i4) + ((-291241984) * i5) + (1012400128 * i11) + ((-1810169856) * i18);
        int i20 = ((i2 * (-2058557531)) - 518432259) + (i3 * (-2058559676)) + (i14 * (-715)) + (i15 * (-715)) + (i16 * 715) + (i4 * (-2058558961)) + (i5 * 548722830) + (i11 * 1549712660) + (i18 * (-2087387136));
        return i19 + ((i20 * i20) * (-343605248)) != 1 ? d(objArr) : b(objArr);
    }

    static void init$0() {
        $$a = new byte[]{102, -78, -63, -96};
        $$b = 60;
    }

    static void l() {
        h = -6492696863599583888L;
    }

    private void m() {
        i = (f + 91) % 128;
        this.e.d(this.b);
        this.e.a(this.a);
        f = (i + 21) % 128;
    }

    private void n() {
        int i2 = f + 25;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            BleSupportHelper.isBleEnabled(this.g);
            throw null;
        }
        if (BleSupportHelper.isBleEnabled(this.g)) {
            this.e.c(this.b, 0L);
        } else {
            i = (f + 47) % 128;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0140  */
    /* JADX WARN: Code duplicated, block: B:39:0x0141  */
    private static void p(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        int i3;
        if (str != null) {
            int i4 = $11 + 99;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        j jVar = new j();
        jVar.c = i2;
        int length = cArr.length;
        long[] jArr = new long[length];
        int i5 = 0;
        jVar.d = 0;
        while (true) {
            int i10 = jVar.d;
            if (i10 >= cArr.length) {
                break;
            }
            char c = cArr[i10];
            try {
                Object[] objArr2 = new Object[3];
                objArr2[2] = jVar;
                objArr2[1] = jVar;
                objArr2[i5] = Integer.valueOf(c);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    i3 = -1500649909;
                    byte b = (byte) i5;
                    byte b2 = (byte) (b + 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1236 - Color.blue(i5), 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i5, i5), 699471353, false, $$c(b, b2, (byte) (b2 - 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i3 = -1500649909;
                }
                jArr[i10] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (h ^ (-7096014240360990763L));
                Object[] objArr3 = new Object[2];
                objArr3[1] = jVar;
                objArr3[i5] = jVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE2 == null) {
                    int i11 = i5;
                    byte b3 = (byte) i11;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - KeyEvent.getDeadChar(i11, i11), 19 - View.MeasureSpec.makeMeasureSpec(i11, i11), (char) (8783 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), 15327058, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i5 = 0;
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
        char[] cArr2 = new char[length];
        jVar.d = 0;
        while (true) {
            int i12 = jVar.d;
            if (i12 >= cArr.length) {
                String str2 = new String(cArr2);
                $11 = ($10 + 47) % 128;
                objArr[0] = str2;
                return;
            }
            cArr2[i12] = (char) jArr[i12];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                byte b5 = (byte) 0;
                byte b10 = b5;
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getJumpTapTimeout() >> 16) + 976, ExpandableListView.getPackedPositionType(0L) + 19, (char) (Color.red(0) + 8784), 15327058, false, $$c(b5, b10, b10), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
    }

    public final void a() {
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        e(-836650758, 836650758, (int) Process.getStartElapsedRealtime(), (int) SystemClock.elapsedRealtime(), new Object[]{this}, startElapsedRealtime, (int) Runtime.getRuntime().freeMemory());
    }

    protected abstract boolean b();

    public final void c() throws Throwable {
        f = (i + 21) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        p("\ueaf7냍廜\ue4f0苴⢅\uf69f鲛", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 23052, objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        m();
        n();
        i = (f + 19) % 128;
    }

    public final void d() throws Throwable {
        i = (f + 53) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        p("\ueae6蚈㉾꿙宭\uf71b", 27744 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        n();
        i = (f + 19) % 128;
    }

    public abstract void e(SessionState sessionState);

    protected abstract boolean e();

    public final Context f() {
        int i2 = i + 91;
        int i3 = i2 % 128;
        f = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Context context = this.g;
        int i4 = i3 + 115;
        i = i4 % 128;
        if (i4 % 2 != 0) {
            return context;
        }
        throw null;
    }

    protected final BluetoothManager g() throws Throwable {
        i = (f + 119) % 128;
        Context context = this.g;
        Object[] objArr = new Object[1];
        p("\ueac7楸\uedb2懓\ue415碿ﳬ猆\uf745", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 33714, objArr);
        BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService(((String) objArr[0]).intern());
        int i2 = i + 97;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 41 / 0;
        }
        return bluetoothManager;
    }

    public final com.assaabloy.mobilekeys.api.ble.b.c.e.d h() {
        int i2 = f;
        int i3 = i2 + 9;
        i = i3 % 128;
        int i4 = i3 % 2;
        com.assaabloy.mobilekeys.api.ble.b.c.e.d dVar = this.j;
        if (i4 == 0) {
            int i5 = 38 / 0;
        }
        i = (i2 + 115) % 128;
        return dVar;
    }

    protected final a i() {
        return (a) e(-1486920165, 1486920166, Thread.currentThread().getPriority(), Process.myUid(), new Object[]{this}, (int) SystemClock.uptimeMillis(), Thread.activeCount());
    }

    public final h j() {
        int i2 = (f + 97) % 128;
        i = i2;
        h hVar = this.e;
        int i3 = i2 + 53;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 13 / 0;
        }
        return hVar;
    }

    private static /* synthetic */ Object d(Object[] objArr) throws Throwable {
        d dVar = (d) objArr[0];
        f = (i + 119) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr2 = new Object[1];
        p("\ueae1ᘫጀᰐ\u197bᩝݞ", 64747 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr2);
        log4KeysLogger.debug(((String) objArr2[0]).intern());
        dVar.m();
        int i2 = i + 23;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }
}
