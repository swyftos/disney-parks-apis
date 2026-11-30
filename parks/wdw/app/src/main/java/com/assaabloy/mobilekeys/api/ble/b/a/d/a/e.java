package com.assaabloy.mobilekeys.api.ble.b.a.d.a;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.RssiConfiguration;
import com.assaabloy.mobilekeys.api.ble.profile.CommunicationProfileVersion;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger a;
    private static final byte[] b;
    private static long o;
    private static int p;
    private static char q;
    private static int r;
    private static int s;
    private static int t;
    private static int u;
    private final boolean c;
    private final boolean d;
    private final boolean e;
    private final String f;
    private final d g;
    private final boolean h;
    private final b i;
    private final boolean j;
    private final int k;
    private final b l;
    private RssiConfiguration m;
    private Set<OpeningType> n;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, byte r7, short r8) {
        /*
            int r7 = r7 + 112
            int r6 = r6 * 3
            int r0 = 1 - r6
            int r8 = r8 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L15
            r4 = r6
            r7 = r8
            r3 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r8 = r8 + 1
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r8
            r8 = r7
            r7 = r5
        L2a:
            int r4 = -r4
            int r8 = r8 + r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.$$c(short, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        s = 0;
        u = 1;
        p = 0;
        t = 1;
        j();
        Intrinsics.checkNotNullParameter(e.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {e.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 704, (ViewConfiguration.getLongPressTimeout() >> 16) + 42, (char) (4769 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), -1006623861, false, "b", new Class[]{Class.class});
            }
            a = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            b = new byte[]{0, 0, 0};
            int i = s + 105;
            u = i % 128;
            if (i % 2 == 0) {
                int i2 = 94 / 0;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public e(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, boolean z10, d dVar, b bVar, b bVar2, String str, Set<OpeningType> set) {
        this.k = i;
        this.c = z;
        this.e = z2;
        this.d = z3;
        this.j = z4;
        this.i = bVar;
        this.l = bVar2;
        this.h = z10;
        this.g = dVar;
        this.f = str;
        this.n = set;
        this.m = new RssiConfiguration(i2, i3, i4, i5);
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i = p + 99;
        int i2 = i % 128;
        t = i2;
        int i3 = i % 2;
        b bVar = eVar.i;
        if (i3 == 0) {
            throw null;
        }
        if (bVar != null) {
            return (String) bVar.b.getValue();
        }
        int i4 = i2 + 19;
        p = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
        return null;
    }

    public static /* synthetic */ Object b(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i10) {
        int i11 = ~i;
        int i12 = ~i4;
        int i13 = ~(i11 | i12);
        int i14 = ~i5;
        int i15 = i13 | (~(i12 | i14));
        int i16 = ~(i5 | i | i4);
        int i17 = i15 | i16;
        int i18 = i14 | i;
        int i19 = i + i4 + i3 + (112060874 * i10) + ((-1891258303) * i2);
        int i20 = i19 * i19;
        int i21 = (i * 1286644997) + 1783103488 + (1286644997 * i4) + (i17 * (-1821943044)) + ((-651081208) * i16) + ((-1821943044) * i18) + ((-535298048) * i3) + ((-1427111936) * i10) + (1712848896 * i2) + (159514624 * i20);
        int i22 = ((i * (-1669307009)) - 1771304782) + (i4 * (-1669307009)) + (i17 * 564) + (i16 * (-1128)) + (i18 * 564) + (i3 * (-1669306445)) + (i10 * (-1582645698)) + (i2 * (-198941581)) + (i20 * (-203030528));
        return i21 + ((i22 * i22) * (-2008154112)) != 1 ? c(objArr) : a(objArr);
    }

    public static UUID e(String str, int i) {
        int i2 = t + 71;
        p = i2 % 128;
        int i3 = i2 % 2;
        Integer numValueOf = Integer.valueOf(i);
        if (i3 != 0) {
            a(str, numValueOf);
            throw null;
        }
        UUID uuidA = a(str, numValueOf);
        int i4 = p + 19;
        t = i4 % 128;
        if (i4 % 2 != 0) {
            return uuidA;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{117, -116, -123, 47};
        $$b = 92;
    }

    static void j() {
        o = -5063132714524906105L;
        r = 739601799;
        q = (char) 27697;
    }

    private static void v(int i, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        int i2 = 2;
        Object obj = null;
        if (str3 != null) {
            int i3 = $11 + 37;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                str3.toCharArray();
                throw null;
            }
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        if (str2 != null) {
            int i4 = $10 + 73;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                str2.toCharArray();
                throw null;
            }
            charArray2 = str2.toCharArray();
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        h hVar = new h();
        int length = cArr.length;
        char[] cArr3 = new char[length];
        int length2 = charArray3.length;
        char[] cArr4 = new char[length2];
        int i5 = 0;
        System.arraycopy(cArr, 0, cArr3, 0, length);
        System.arraycopy(charArray3, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = cArr2.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            $10 = ($11 + 113) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.alpha(i5) + 840, Gravity.getAbsoluteGravity(i5, i5) + 16, (char) (59308 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i5;
                    byte b3 = (byte) (b2 + 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 17 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 1884845281, false, $$c(b2, b3, (byte) (-b3)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                int i10 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i2] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[r14] = Integer.valueOf(i10);
                objArr4[i5] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b4 = (byte) i5;
                    byte b5 = b4;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - (ExpandableListView.getPackedPositionForGroup(i5) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i5) == 0L ? 0 : -1)), 21 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) View.MeasureSpec.getSize(i5), -668933860, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i11 = cArr3[iIntValue2] * 32718;
                char c2 = cArr4[iIntValue];
                int i12 = i2;
                Object[] objArr5 = new Object[i12];
                objArr5[1] = Integer.valueOf(c2);
                objArr5[0] = Integer.valueOf(i11);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollDefaultDelay() >> 16) + 2040, 19 - ImageFormat.getBitsPerPixel(0), (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), 1325999519, false, $$c(b10, (byte) (b10 | 9), (byte) (-1)), new Class[]{cls, cls});
                }
                obj = null;
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c3 = hVar.e;
                cArr3[iIntValue2] = c3;
                int i13 = hVar.d;
                cArr5[i13] = (char) (((((long) (c3 ^ cArr2[i13])) ^ (o ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) r) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) q) ^ (-5063132714524906105L)))));
                hVar.d = i13 + 1;
                i2 = i12;
                i5 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr5);
    }

    public final CommunicationProfileVersion c() {
        p = (t + 29) % 128;
        int i = this.k;
        if (i == 1) {
            return CommunicationProfileVersion.V1;
        }
        if (i == 0) {
            return CommunicationProfileVersion.V0;
        }
        CommunicationProfileVersion communicationProfileVersion = CommunicationProfileVersion.V1NA;
        int i2 = t + 89;
        p = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 25 / 0;
        }
        return communicationProfileVersion;
    }

    public final boolean d(OpeningType openingType) {
        t = (p + 117) % 128;
        boolean zContains = this.n.contains(openingType);
        p = (t + 37) % 128;
        return zContains;
    }

    public final String g() {
        int i = (t + 109) % 128;
        p = i;
        String str = this.f;
        int i2 = i + 97;
        t = i2 % 128;
        if (i2 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final RssiConfiguration h() {
        int i = p;
        RssiConfiguration rssiConfiguration = this.m;
        t = (i + 89) % 128;
        return rssiConfiguration;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if (r1 == 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        return (byte[]) r4.d.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        r4 = (byte[]) r4.d.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r4.g != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (r4.g != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        r1 = r1 + 79;
        com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.t = r1 % 128;
        r1 = r1 % 2;
        r4 = r4.g;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] i() {
        /*
            r4 = this;
            int r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.t
            int r0 = r0 + 77
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.p = r1
            int r0 = r0 % 2
            r2 = 0
            if (r0 == 0) goto L16
            com.assaabloy.mobilekeys.api.ble.b.a.d.a.d r0 = r4.g
            r3 = 20
            int r3 = r3 / 0
            if (r0 == 0) goto L38
            goto L1a
        L16:
            com.assaabloy.mobilekeys.api.ble.b.a.d.a.d r0 = r4.g
            if (r0 == 0) goto L38
        L1a:
            int r1 = r1 + 79
            int r0 = r1 % 128
            com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.t = r0
            int r1 = r1 % 2
            com.assaabloy.mobilekeys.api.ble.b.a.d.a.d r4 = r4.g
            if (r1 == 0) goto L2f
            kotlin.Lazy r4 = r4.d
            java.lang.Object r4 = r4.getValue()
            byte[] r4 = (byte[]) r4
            return r4
        L2f:
            kotlin.Lazy r4 = r4.d
            java.lang.Object r4 = r4.getValue()
            byte[] r4 = (byte[]) r4
            throw r2
        L38:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.i():byte[]");
    }

    public static UUID b(String str, int i) {
        t = (p + 47) % 128;
        UUID uuidA = a(str, Integer.valueOf(i));
        int i2 = p + 45;
        t = i2 % 128;
        if (i2 % 2 != 0) {
            return uuidA;
        }
        throw null;
    }

    public final boolean d() {
        int i = (p + 79) % 128;
        t = i;
        boolean z = this.e;
        int i2 = i + 23;
        p = i2 % 128;
        if (i2 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final boolean e() {
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        return ((Boolean) b(new Object[]{this}, 2061952250, (int) Runtime.getRuntime().maxMemory(), (int) Process.getStartElapsedRealtime(), -2061952250, startElapsedRealtime, Process.myUid())).booleanValue();
    }

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.b.a.d.a.e$e, reason: collision with other inner class name */
    public static class C0089e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char[] e;
        private static int f;
        private static char h;
        private static int j;
        private c b = null;
        private f d = null;
        private d c = d.b();
        private b a = null;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(byte r6, byte r7, short r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.C0089e.$$c
                int r6 = 70 - r6
                int r8 = r8 + 4
                int r7 = r7 * 3
                int r1 = 1 - r7
                byte[] r1 = new byte[r1]
                r2 = 0
                int r7 = 0 - r7
                if (r0 != 0) goto L16
                r6 = r7
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2d
            L16:
                r3 = r2
            L17:
                int r8 = r8 + 1
                byte r4 = (byte) r6
                r1[r3] = r4
                if (r3 != r7) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                int r3 = r3 + 1
                r4 = r0[r8]
                r5 = r0
                r0 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L2d:
                int r6 = r6 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.C0089e.$$e(byte, byte, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            j = 0;
            f = 1;
            e = new char[]{49153, 62908, 62928, 62964, 62945, 49166, 49155, 49163, 62950, 62966, 49162, 62967, 62935, 62962, 62947, 62965, 49165, 62968, 49152, 62951, 49167, 62924, 62975, 62882, 62960, 62954, 62933, 62948, 62970, 62961, 49164, 62973, 62972, 49160, 62944, 62909};
            h = (char) 49167;
        }

        /* JADX WARN: Code duplicated, block: B:54:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:56:0x01af  */
        /* JADX WARN: Code duplicated, block: B:58:0x01c3  */
        /* JADX WARN: Code duplicated, block: B:59:0x01d4  */
        /* JADX WARN: Code duplicated, block: B:62:0x021c A[Catch: all -> 0x0382, TryCatch #0 {all -> 0x0382, blocks: (B:17:0x0046, B:19:0x0054, B:21:0x0096, B:24:0x00ab, B:26:0x00b9, B:27:0x00ee, B:34:0x0114, B:36:0x0122, B:37:0x0158, B:60:0x01d6, B:62:0x021c, B:64:0x026b, B:68:0x0285, B:70:0x02bd, B:71:0x0307), top: B:88:0x0046 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0267  */
        /* JADX WARN: Code duplicated, block: B:67:0x027d  */
        /* JADX WARN: Code duplicated, block: B:70:0x02bd A[Catch: all -> 0x0382, TryCatch #0 {all -> 0x0382, blocks: (B:17:0x0046, B:19:0x0054, B:21:0x0096, B:24:0x00ab, B:26:0x00b9, B:27:0x00ee, B:34:0x0114, B:36:0x0122, B:37:0x0158, B:60:0x01d6, B:62:0x021c, B:64:0x026b, B:68:0x0285, B:70:0x02bd, B:71:0x0307), top: B:88:0x0046 }] */
        /* JADX WARN: Code duplicated, block: B:73:0x0329  */
        /* JADX WARN: Code duplicated, block: B:75:0x032f  */
        /* JADX WARN: Code duplicated, block: B:76:0x0351  */
        private static void g(byte b, int i, String str, Object[] objArr) throws Throwable {
            char c;
            int i2;
            int i3;
            int i4;
            Object objE;
            int iIntValue;
            int i5;
            int i10;
            int i11;
            Object objE2;
            int length;
            char[] cArr;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.f fVar = new com.e.b.f();
            char[] cArr2 = e;
            Class cls = Integer.TYPE;
            int i12 = 2;
            int i13 = 0;
            if (cArr2 != null) {
                int i14 = $10 + 1;
                c = 6;
                $11 = i14 % 128;
                if (i14 % 2 == 0) {
                    length = cArr2.length;
                    cArr = new char[length];
                } else {
                    length = cArr2.length;
                    cArr = new char[length];
                }
                int i15 = 0;
                i2 = -725354824;
                while (i15 < length) {
                    int i16 = $11 + 69;
                    $10 = i16 % 128;
                    if (i16 % i12 != 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(cArr2[i15])};
                            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
                            if (objE3 == null) {
                                int longPressTimeout = 2118 - (ViewConfiguration.getLongPressTimeout() >> 16);
                                int i17 = (ExpandableListView.getPackedPositionForChild(i13, i13) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i13, i13) == 0L ? 0 : -1)) + 21;
                                char threadPriority = (char) (((Process.getThreadPriority(i13) + 20) >> 6) + 15338);
                                byte b2 = (byte) ($$d - 4);
                                byte b3 = b2;
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, i17, threadPriority, 1923600289, false, $$e(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
                            }
                            cArr[i15] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    } else {
                        i12 = i12;
                        Object[] objArr3 = {Integer.valueOf(cArr2[i15])};
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
                        if (objE4 == null) {
                            int iIndexOf = 2118 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                            int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 20;
                            char c2 = (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 15337);
                            byte b4 = (byte) ($$d - 4);
                            byte b5 = b4;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, fadingEdgeLength, c2, 1923600289, false, $$e(b4, b5, (byte) (b5 - 1)), new Class[]{cls});
                        }
                        cArr[i15] = ((Character) ((Method) objE4).invoke(null, objArr3)).charValue();
                        i15++;
                    }
                    i12 = i12;
                    i13 = 0;
                }
                cArr2 = cArr;
            } else {
                c = 6;
                i2 = -725354824;
            }
            int i18 = i12;
            Object[] objArr4 = {Integer.valueOf(h)};
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
            if (objE5 == null) {
                int fadingEdgeLength2 = (ViewConfiguration.getFadingEdgeLength() >> 16) + 2118;
                int i19 = 20 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                char packedPositionType = (char) (15338 - ExpandableListView.getPackedPositionType(0L));
                byte b10 = (byte) ($$d - 4);
                byte b11 = b10;
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength2, i19, packedPositionType, 1923600289, false, $$e(b10, b11, (byte) (b11 - 1)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE5).invoke(null, objArr4)).charValue();
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i3 = i - 1;
                cArr3[i3] = (char) (charArray[i3] - b);
            } else {
                i3 = i;
            }
            if (i3 > 1) {
                int i20 = 0;
                while (true) {
                    fVar.a = i20;
                    int i21 = fVar.a;
                    if (i21 >= i3) {
                        break;
                    }
                    int i22 = $11;
                    int i23 = i22 + 9;
                    $10 = i23 % 128;
                    if (i23 % 2 != 0) {
                        char c3 = charArray[i21];
                        fVar.c = c3;
                        char c4 = charArray[i21 << 1];
                        fVar.d = c4;
                        if (c3 == c4) {
                            i4 = i22 + 89;
                            $10 = i4 % 128;
                            if (i4 % 2 != 0) {
                                cArr3[i21] = (char) (fVar.c % b);
                                cArr3[i21 << 1] = (char) (fVar.d >> b);
                            } else {
                                cArr3[i21] = (char) (fVar.c - b);
                                cArr3[i21 + 1] = (char) (fVar.d - b);
                            }
                        } else {
                            Object[] objArr5 = new Object[13];
                            objArr5[12] = fVar;
                            objArr5[11] = Integer.valueOf(cCharValue);
                            objArr5[10] = fVar;
                            objArr5[9] = fVar;
                            objArr5[8] = Integer.valueOf(cCharValue);
                            objArr5[7] = fVar;
                            objArr5[c] = fVar;
                            objArr5[5] = Integer.valueOf(cCharValue);
                            objArr5[4] = fVar;
                            objArr5[3] = fVar;
                            objArr5[i18] = Integer.valueOf(cCharValue);
                            objArr5[1] = fVar;
                            objArr5[0] = fVar;
                            objE = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                            if (objE == null) {
                                int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 2386;
                                int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 17;
                                char c5 = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 4678);
                                Class cls2 = Integer.TYPE;
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout, doubleTapTimeout, c5, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                            }
                            iIntValue = ((Integer) ((Method) objE).invoke(null, objArr5)).intValue();
                            i5 = fVar.j;
                            if (iIntValue == i5) {
                                $11 = ($10 + 105) % 128;
                                Object[] objArr6 = new Object[11];
                                objArr6[10] = fVar;
                                objArr6[9] = Integer.valueOf(cCharValue);
                                objArr6[8] = fVar;
                                objArr6[7] = Integer.valueOf(cCharValue);
                                objArr6[c] = Integer.valueOf(cCharValue);
                                objArr6[5] = fVar;
                                objArr6[4] = fVar;
                                objArr6[3] = Integer.valueOf(cCharValue);
                                objArr6[i18] = Integer.valueOf(cCharValue);
                                objArr6[1] = fVar;
                                objArr6[0] = fVar;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                                if (objE2 == null) {
                                    int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 1199;
                                    int edgeSlop = 18 - (ViewConfiguration.getEdgeSlop() >> 16);
                                    char longPressTimeout2 = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                                    byte b12 = (byte) ($$d - 3);
                                    byte b13 = (byte) (b12 - 1);
                                    String str$$e = $$e(b12, b13, (byte) (b13 - 1));
                                    Class cls3 = Integer.TYPE;
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, edgeSlop, longPressTimeout2, -1162113200, false, str$$e, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                                }
                                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr6)).intValue();
                                int i24 = (fVar.e * cCharValue) + fVar.j;
                                int i25 = fVar.a;
                                cArr3[i25] = cArr2[iIntValue2];
                                cArr3[i25 + 1] = cArr2[i24];
                            } else {
                                i10 = fVar.b;
                                i11 = fVar.e;
                                if (i10 == i11) {
                                    int i26 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                    fVar.h = i26;
                                    int i27 = ((i5 + cCharValue) - 1) % cCharValue;
                                    fVar.j = i27;
                                    int i28 = (i11 * cCharValue) + i27;
                                    int i29 = fVar.a;
                                    cArr3[i29] = cArr2[(i10 * cCharValue) + i26];
                                    cArr3[i29 + 1] = cArr2[i28];
                                } else {
                                    int i30 = (i10 * cCharValue) + i5;
                                    int i31 = (i11 * cCharValue) + fVar.h;
                                    int i32 = fVar.a;
                                    cArr3[i32] = cArr2[i30];
                                    cArr3[i32 + 1] = cArr2[i31];
                                }
                            }
                        }
                    } else {
                        char c10 = charArray[i21];
                        fVar.c = c10;
                        char c11 = charArray[i21 + 1];
                        fVar.d = c11;
                        if (c10 == c11) {
                            i4 = i22 + 89;
                            $10 = i4 % 128;
                            if (i4 % 2 != 0) {
                                cArr3[i21] = (char) (fVar.c % b);
                                cArr3[i21 << 1] = (char) (fVar.d >> b);
                            } else {
                                cArr3[i21] = (char) (fVar.c - b);
                                cArr3[i21 + 1] = (char) (fVar.d - b);
                            }
                        } else {
                            Object[] objArr7 = new Object[13];
                            objArr7[12] = fVar;
                            objArr7[11] = Integer.valueOf(cCharValue);
                            objArr7[10] = fVar;
                            objArr7[9] = fVar;
                            objArr7[8] = Integer.valueOf(cCharValue);
                            objArr7[7] = fVar;
                            objArr7[c] = fVar;
                            objArr7[5] = Integer.valueOf(cCharValue);
                            objArr7[4] = fVar;
                            objArr7[3] = fVar;
                            objArr7[i18] = Integer.valueOf(cCharValue);
                            objArr7[1] = fVar;
                            objArr7[0] = fVar;
                            objE = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                            if (objE == null) {
                                int tapTimeout2 = (ViewConfiguration.getTapTimeout() >> 16) + 2386;
                                int doubleTapTimeout2 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 17;
                                char c12 = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 4678);
                                Class cls4 = Integer.TYPE;
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout2, doubleTapTimeout2, c12, -875006275, false, "H", new Class[]{Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class});
                            }
                            iIntValue = ((Integer) ((Method) objE).invoke(null, objArr7)).intValue();
                            i5 = fVar.j;
                            if (iIntValue == i5) {
                                $11 = ($10 + 105) % 128;
                                Object[] objArr8 = new Object[11];
                                objArr8[10] = fVar;
                                objArr8[9] = Integer.valueOf(cCharValue);
                                objArr8[8] = fVar;
                                objArr8[7] = Integer.valueOf(cCharValue);
                                objArr8[c] = Integer.valueOf(cCharValue);
                                objArr8[5] = fVar;
                                objArr8[4] = fVar;
                                objArr8[3] = Integer.valueOf(cCharValue);
                                objArr8[i18] = Integer.valueOf(cCharValue);
                                objArr8[1] = fVar;
                                objArr8[0] = fVar;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                                if (objE2 == null) {
                                    int absoluteGravity2 = Gravity.getAbsoluteGravity(0, 0) + 1199;
                                    int edgeSlop2 = 18 - (ViewConfiguration.getEdgeSlop() >> 16);
                                    char longPressTimeout3 = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                                    byte b14 = (byte) ($$d - 3);
                                    byte b15 = (byte) (b14 - 1);
                                    String str$$e2 = $$e(b14, b15, (byte) (b15 - 1));
                                    Class cls5 = Integer.TYPE;
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity2, edgeSlop2, longPressTimeout3, -1162113200, false, str$$e2, new Class[]{Object.class, Object.class, cls5, cls5, Object.class, Object.class, cls5, cls5, Object.class, cls5, Object.class});
                                }
                                int iIntValue3 = ((Integer) ((Method) objE2).invoke(null, objArr8)).intValue();
                                int i210 = (fVar.e * cCharValue) + fVar.j;
                                int i211 = fVar.a;
                                cArr3[i211] = cArr2[iIntValue3];
                                cArr3[i211 + 1] = cArr2[i210];
                            } else {
                                i10 = fVar.b;
                                i11 = fVar.e;
                                if (i10 == i11) {
                                    int i212 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                    fVar.h = i212;
                                    int i213 = ((i5 + cCharValue) - 1) % cCharValue;
                                    fVar.j = i213;
                                    int i214 = (i11 * cCharValue) + i213;
                                    int i215 = fVar.a;
                                    cArr3[i215] = cArr2[(i10 * cCharValue) + i212];
                                    cArr3[i215 + 1] = cArr2[i214];
                                } else {
                                    int i33 = (i10 * cCharValue) + i5;
                                    int i34 = (i11 * cCharValue) + fVar.h;
                                    int i35 = fVar.a;
                                    cArr3[i35] = cArr2[i33];
                                    cArr3[i35 + 1] = cArr2[i34];
                                }
                            }
                        }
                    }
                    i20 = fVar.a + 2;
                }
            }
            for (int i36 = 0; i36 < i; i36++) {
                cArr3[i36] = (char) (cArr3[i36] ^ 13722);
            }
            objArr[0] = new String(cArr3);
        }

        private static void i(byte b, int i, int i2, Object[] objArr) {
            int i3 = 4 - (i * 3);
            byte[] bArr = $$a;
            int i4 = i2 * 2;
            int i5 = 99 - (b * 3);
            byte[] bArr2 = new byte[1 - i4];
            int i10 = 0 - i4;
            int i11 = -1;
            if (bArr == null) {
                i5 = (-i5) + i10;
                i3++;
                bArr = bArr;
                i11 = -1;
            }
            while (true) {
                int i12 = i11 + 1;
                bArr2[i12] = (byte) i5;
                if (i12 == i10) {
                    objArr[0] = new String(bArr2, 0);
                    return;
                }
                i5 = (-bArr[i3]) + i5;
                i3++;
                bArr = bArr;
                i11 = i12;
            }
        }

        static void init$0() {
            $$a = new byte[]{24, -63, -23, 94};
            $$b = 36;
        }

        static void init$1() {
            $$c = new byte[]{114, 93, -12, 44};
            $$d = 4;
        }

        public final C0089e a(f fVar) {
            int i = j + 7;
            f = i % 128;
            if (i % 2 != 0) {
                this.d = fVar;
                return this;
            }
            this.d = fVar;
            throw null;
        }

        public final C0089e b(c cVar) {
            int i = (j + 69) % 128;
            f = i;
            this.b = cVar;
            j = (i + 47) % 128;
            return this;
        }

        public final C0089e c(d dVar) {
            int i = j;
            this.c = dVar;
            int i2 = i + 125;
            f = i2 % 128;
            if (i2 % 2 != 0) {
                return this;
            }
            throw null;
        }

        public final e a() {
            b bVar;
            Set<OpeningType> setC;
            boolean z;
            int i = j;
            f = (i + 7) % 128;
            c cVar = this.b;
            if (cVar != null) {
                f = (i + 25) % 128;
            } else {
                cVar = c.f;
            }
            RssiConfiguration rssiConfiguration = cVar.g;
            int iProximity = rssiConfiguration.proximity();
            b bVar2 = this.a;
            Set<OpeningType> setUnmodifiableSet = Collections.unmodifiableSet(cVar.h);
            f fVar = this.d;
            b bVarA = null;
            if (fVar != null) {
                int i2 = j + 15;
                f = i2 % 128;
                if (i2 % 2 != 0) {
                    iProximity = fVar.e();
                    boolean zB = this.d.b();
                    b bVarD = this.d.d();
                    bVarA = this.d.a();
                    z = zB;
                    bVar = bVarD;
                    setC = this.d.c();
                } else {
                    fVar.e();
                    this.d.b();
                    this.d.d();
                    this.d.a();
                    this.d.c();
                    throw null;
                }
            } else {
                bVar = bVar2;
                setC = setUnmodifiableSet;
                z = false;
            }
            e eVar = new e(cVar.i, iProximity, rssiConfiguration.motion(), rssiConfiguration.seamless(), rssiConfiguration.applicationSpecific(), cVar.e, cVar.a, z, cVar.b, cVar.d, this.c, bVar, bVarA, cVar.c, setC);
            int i3 = j + 53;
            f = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 27 / 0;
            }
            return eVar;
        }

        public final C0089e b(b bVar) {
            int i = j + 27;
            f = i % 128;
            if (i % 2 != 0) {
                this.a = bVar;
                return this;
            }
            this.a = bVar;
            throw null;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] a(int r33, int r34) {
            /*
                Method dump skipped, instruction units count: 1380
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.C0089e.a(int, int):java.lang.Object[]");
        }
    }

    public static byte[] b(Set<OpeningType> set, int i) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator<OpeningType> it = set.iterator();
        t = (p + 125) % 128;
        byte bSupportedBitMask = 0;
        while (it.hasNext()) {
            int i2 = p + 95;
            t = i2 % 128;
            if (i2 % 2 == 0) {
                bSupportedBitMask = (byte) (bSupportedBitMask | it.next().supportedBitMask());
                int i3 = 5 / 0;
            } else {
                bSupportedBitMask = (byte) (bSupportedBitMask | it.next().supportedBitMask());
            }
        }
        byteArrayOutputStream.write(18);
        byteArrayOutputStream.write(bSupportedBitMask);
        byteArrayOutputStream.write(i);
        return byteArrayOutputStream.toByteArray();
    }

    private static UUID a(String str, Integer num) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(HexUtils.toHex(b));
        UUID uuidFromString = UUID.fromString(sb.toString());
        UUID uuid = new UUID(uuidFromString.getMostSignificantBits(), uuidFromString.getLeastSignificantBits() | ((long) num.intValue()));
        int i = p + 115;
        t = i % 128;
        if (i % 2 != 0) {
            return uuid;
        }
        throw null;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i = (p + 5) % 128;
        t = i;
        boolean z = eVar.c;
        int i2 = i + 13;
        p = i2 % 128;
        if (i2 % 2 == 0) {
            return Boolean.valueOf(z);
        }
        int i3 = 99 / 0;
        return Boolean.valueOf(z);
    }

    public final String a() {
        Object[] objArr = {this};
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return (String) b(objArr, 303972454, (int) Thread.currentThread().getId(), Thread.currentThread().getPriority(), -303972453, iElapsedRealtime, (int) Process.getElapsedCpuTime());
    }

    public final Set<OpeningType> b() {
        t = (p + 5) % 128;
        Set<OpeningType> setUnmodifiableSet = Collections.unmodifiableSet(this.n);
        p = (t + 99) % 128;
        return setUnmodifiableSet;
    }

    public static e b(ByteBuffer byteBuffer, Short sh2, e eVar) throws Throwable {
        t = (p + 35) % 128;
        try {
            if (sh2.shortValue() == 302) {
                p = (t + 7) % 128;
                return a.d(byteBuffer, eVar);
            }
            p = (t + 29) % 128;
            return eVar;
        } catch (Exception e) {
            Log4KeysLogger log4KeysLogger = a;
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            v(ViewConfiguration.getScrollDefaultDelay() >> 16, "\u0000\u0000\u0000\u0000", "틌ञ\uecd7嶶菕輝㗮医ᄘ⠻㺿횺詥욖\ue868ᨏ揉鉼肮ﺫ痟⫠\ue2fb텄ꋫ䵗䅘\ue021ᄆ팧瓋\ue363ꠢ敿ဤ\udc02濏\uddfd챕섚岆磴", (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 56181), "߇杢瑢\u0cdb", objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(e);
            log4KeysLogger.warn(sb.toString());
            return eVar;
        }
    }
}
