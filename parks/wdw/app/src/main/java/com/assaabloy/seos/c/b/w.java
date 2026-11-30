package com.assaabloy.seos.c.b;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class w implements z {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int b;
    private static byte[] c;
    private static int d;
    private static int e;
    private static int h;
    private static int i;
    private static short[] j;
    private final Oid a;

    public static class b implements ac<w> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int c;
        private static char[] d;
        private static int e;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r5, int r6, int r7) {
            /*
                int r5 = r5 + 4
                int r6 = 120 - r6
                int r7 = r7 * 3
                int r0 = r7 + 1
                byte[] r1 = com.assaabloy.seos.c.b.w.b.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L13
                r6 = r5
                r3 = r7
                r4 = r2
                goto L28
            L13:
                r3 = r6
                r6 = r5
                r5 = r3
                r3 = r2
            L17:
                byte r4 = (byte) r5
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L24
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                return r5
            L24:
                int r6 = r6 + 1
                r3 = r1[r6]
            L28:
                int r3 = -r3
                int r5 = r5 + r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.w.b.$$c(int, int, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            c = 0;
            e = 1;
            d = new char[]{31678, 31579, 31566, 31539, 31566, 31563, 31562, 31587, 31607, 31596, 31590, 31602, 31587, 31564, 31536, 31566, 31590, 31586, 31554, 31562, 31562, 31584, 31587, 31559, 31559, 31560, 31560, 31703, 31676, 31670, 31682, 31670, 31617, 31620, 31619, 31674, 31671, 31646, 31617, 31674, 31665, 31635, 31666, 31673, 31643, 31640, 31638, 31642, 31646, 31647, 31645};
        }

        private static void a(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            long j;
            int i;
            char[] cArr;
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
            byte b = 1;
            int i5 = iArr[1];
            int i10 = 2;
            int i11 = iArr[2];
            int i12 = iArr[3];
            char[] cArr2 = d;
            Class cls = Integer.TYPE;
            int i13 = -1;
            if (cArr2 != null) {
                j = 0;
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                int i14 = 0;
                while (i14 < length) {
                    try {
                        byte b2 = b;
                        Object[] objArr2 = {Integer.valueOf(cArr2[i14])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            byte b3 = (byte) i13;
                            byte b4 = (byte) (b3 + 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1934, 20 - View.resolveSize(i3, i3), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), -1365535612, false, $$c(b3, b4, b4), new Class[]{cls});
                        }
                        cArr3[i14] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i14++;
                        b = b2;
                        bArr = bArr;
                        i13 = i13;
                        i3 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr2 = cArr3;
            } else {
                j = 0;
            }
            byte[] bArr2 = bArr;
            byte b5 = b;
            int i15 = i13;
            char[] cArr4 = new char[i5];
            System.arraycopy(cArr2, i4, cArr4, 0, i5);
            if (bArr2 != null) {
                $11 = ($10 + 1) % 128;
                char[] cArr5 = new char[i5];
                sVar.e = 0;
                char c2 = 0;
                while (true) {
                    int i16 = sVar.e;
                    if (i16 >= i5) {
                        break;
                    }
                    int i17 = ($11 + 61) % 128;
                    $10 = i17;
                    if (bArr2[i16] == b5) {
                        int i18 = i17 + 65;
                        $11 = i18 % 128;
                        if (i18 % 2 == 0) {
                            char c3 = cArr4[i16];
                            Object[] objArr3 = new Object[i10];
                            objArr3[1] = Integer.valueOf(c2);
                            objArr3[0] = Integer.valueOf(c3);
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                            if (objE2 == null) {
                                byte b10 = (byte) i15;
                                byte b11 = (byte) (b10 + 3);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1660 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (-16777197) - Color.rgb(0, 0, 0), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1)) - 1), 1956421081, false, $$c(b10, b11, (byte) (b11 - 2)), new Class[]{cls, cls});
                            }
                            cArr5[i16] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                            int i19 = 97 / 0;
                        } else {
                            Object[] objArr4 = {Integer.valueOf(cArr4[i16]), Integer.valueOf(c2)};
                            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                            if (objE3 == null) {
                                byte b12 = (byte) (-1);
                                byte b13 = (byte) (b12 + 3);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1659, View.MeasureSpec.getMode(0) + 19, (char) Color.alpha(0), 1956421081, false, $$c(b12, b13, (byte) (b13 - 2)), new Class[]{cls, cls});
                            }
                            cArr5[i16] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                        }
                        i2 = -1;
                    } else {
                        Object[] objArr5 = {Integer.valueOf(cArr4[i16]), Integer.valueOf(c2)};
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE4 == null) {
                            i2 = -1;
                            byte b14 = (byte) (-1);
                            byte b15 = (byte) (b14 + 4);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 1621, 18 - View.getDefaultSize(0, 0), (char) ((Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)) - 1), -1206098790, false, $$c(b14, b15, (byte) (b15 - 3)), new Class[]{cls, cls});
                        } else {
                            i2 = -1;
                        }
                        cArr5[i16] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    }
                    c2 = cArr5[sVar.e];
                    Object[] objArr6 = {sVar, sVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(421 - Color.red(0), 55 - Color.green(0), (char) ExpandableListView.getPackedPositionType(j), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                    i15 = i2;
                    i10 = 2;
                    b5 = 1;
                }
                cArr4 = cArr5;
            }
            if (i12 > 0) {
                $11 = ($10 + 3) % 128;
                char[] cArr6 = new char[i5];
                System.arraycopy(cArr4, 0, cArr6, 0, i5);
                int i20 = i5 - i12;
                System.arraycopy(cArr6, 0, cArr4, i20, i12);
                System.arraycopy(cArr6, i12, cArr4, 0, i20);
                $11 = ($10 + 117) % 128;
            }
            if (z) {
                int i21 = $11 + 91;
                $10 = i21 % 128;
                if (i21 % 2 != 0) {
                    cArr = new char[i5];
                    i = 1;
                    sVar.e = 1;
                } else {
                    i = 1;
                    cArr = new char[i5];
                    sVar.e = 0;
                }
                while (true) {
                    int i22 = sVar.e;
                    if (i22 >= i5) {
                        break;
                    }
                    cArr[i22] = cArr4[(i5 - i22) - i];
                    sVar.e = i22 + 1;
                    i = 1;
                }
                cArr4 = cArr;
            }
            if (i11 > 0) {
                int i23 = $11 + 91;
                $10 = i23 % 128;
                if (i23 % 2 != 0) {
                    sVar.e = 1;
                } else {
                    sVar.e = 0;
                }
                while (true) {
                    int i24 = sVar.e;
                    if (i24 >= i5) {
                        break;
                    }
                    cArr4[i24] = (char) (cArr4[i24] - iArr[2]);
                    sVar.e = i24 + 1;
                }
            }
            objArr[0] = new String(cArr4);
        }

        private static w d(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            if (bVar.b() != 6 || bVar.a() != 0) {
                throw com.assaabloy.seos.c.j.x.a(bVar.b(), bVar.a());
            }
            try {
                SeosInputStream seosInputStream = new SeosInputStream(bArr);
                try {
                    SeosObject object = seosInputStream.readObject();
                    if (!(object instanceof Oid)) {
                        c = (e + 65) % 128;
                        Object[] objArr = new Object[1];
                        a(false, "\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000", new int[]{0, 27, 80, 0}, objArr);
                        throw com.assaabloy.seos.c.j.x.a(((String) objArr[0]).intern());
                    }
                    Oid oid = (Oid) object;
                    if (oid.oidType() != Oid.Type.FULL) {
                        Object[] objArr2 = new Object[1];
                        a(false, "\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{27, 24, 0, 0}, objArr2);
                        throw com.assaabloy.seos.c.j.x.a(((String) objArr2[0]).intern());
                    }
                    w wVar = new w(oid);
                    seosInputStream.close();
                    int i = e + 123;
                    c = i % 128;
                    if (i % 2 == 0) {
                        return wVar;
                    }
                    throw null;
                } catch (Throwable th2) {
                    try {
                        seosInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException | IllegalStateException unused) {
                throw com.assaabloy.seos.c.j.x.a();
            }
        }

        static void init$0() {
            $$a = new byte[]{29, -127, -46, 6};
            $$b = 197;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b() {
            int i = e + 75;
            c = i % 128;
            return i % 2 == 0;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            w wVarD;
            int i = c + 109;
            e = i % 128;
            if (i % 2 == 0) {
                wVarD = d(bVar, bArr);
                int i2 = 44 / 0;
            } else {
                wVarD = d(bVar, bArr);
            }
            e = (c + 41) % 128;
            return wVarD;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            int i = e + 117;
            c = i % 128;
            if (i % 2 != 0) {
                bVar.n();
                throw null;
            }
            if (!bVar.n() || bVar.c() != -19) {
                return false;
            }
            int i2 = e + 53;
            c = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 63 / 0;
            }
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, int r7, short r8) {
        /*
            byte[] r0 = com.assaabloy.seos.c.b.w.$$a
            int r6 = r6 * 3
            int r1 = 1 - r6
            int r7 = 101 - r7
            int r8 = r8 * 2
            int r8 = 3 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L17
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2e
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            int r8 = r8 + 1
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L27:
            r3 = r0[r8]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r0
            r0 = r5
        L2e:
            int r7 = -r7
            int r7 = r7 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.w.$$c(short, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        h = 1;
        e = -943727386;
        d = 1280141333;
        b = -1794132803;
        c = new byte[]{-51, 76, 77, 111, -23, 69, 67, 15, -10, 75, -95, 93, -70, 3, -30, 75, 79, 0, -29, 64, -72, 69, 10, -110, -75, -76};
    }

    public w(Oid oid) {
        this.a = oid;
    }

    private static void c(com.assaabloy.seos.c.g gVar, final Oid oid, com.assaabloy.seos.c.c.g gVar2) throws Throwable {
        com.assaabloy.seos.c.j.r rVarE;
        com.assaabloy.seos.c.j.r rVarE2;
        com.assaabloy.seos.c.c.e eVarN = gVar.n();
        int id = (int) Thread.currentThread().getId();
        int iMyTid = Process.myTid();
        boolean zB = b(oid, (com.assaabloy.seos.c.j.r<Oid>) com.assaabloy.seos.c.c.e.c(-2122087176, new Object[]{eVarN}, (int) Process.getStartUptimeMillis(), (int) Process.getStartElapsedRealtime(), 2122087179, id, iMyTid));
        int priority = Thread.currentThread().getPriority();
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        boolean zB2 = b(oid, (com.assaabloy.seos.c.j.r<Oid>) com.assaabloy.seos.c.c.e.c(128340139, new Object[]{eVarN}, (int) Process.getStartUptimeMillis(), Process.myTid(), -128340133, priority, iElapsedRealtime));
        int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        boolean zD = com.assaabloy.seos.c.j.p.d(((Map) com.assaabloy.seos.c.c.e.c(1903277903, new Object[]{eVarN}, (int) Process.getStartUptimeMillis(), (int) Process.getElapsedCpuTime(), -1903277889, iElapsedRealtime2, elapsedCpuTime)).keySet(), new com.assaabloy.seos.c.j.s() { // from class: com.assaabloy.seos.c.b.i1
            @Override // com.assaabloy.seos.c.j.s
            public final boolean test(Object obj) {
                return w.a(oid, (String) obj);
            }
        });
        if (zB || zB2 || zD) {
            int iElapsedRealtime3 = (int) SystemClock.elapsedRealtime();
            int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
            HashMap map = new HashMap((Map) com.assaabloy.seos.c.c.e.c(1903277903, new Object[]{eVarN}, (int) Process.getStartUptimeMillis(), (int) Process.getElapsedCpuTime(), -1903277889, iElapsedRealtime3, elapsedCpuTime2));
            Iterator it = map.entrySet().iterator();
            String strDataAsHex = oid.dataAsHex();
            while (it.hasNext()) {
                if (((String) ((Map.Entry) it.next()).getKey()).startsWith(strDataAsHex)) {
                    it.remove();
                }
            }
            if (zB2) {
                rVarE = com.assaabloy.seos.c.j.r.e();
            } else {
                int priority2 = Thread.currentThread().getPriority();
                int iElapsedRealtime4 = (int) SystemClock.elapsedRealtime();
                rVarE = (com.assaabloy.seos.c.j.r) com.assaabloy.seos.c.c.e.c(128340139, new Object[]{eVarN}, (int) Process.getStartUptimeMillis(), Process.myTid(), -128340133, priority2, iElapsedRealtime4);
            }
            if (zB) {
                rVarE2 = com.assaabloy.seos.c.j.r.e();
            } else {
                int id2 = (int) Thread.currentThread().getId();
                int iMyTid2 = Process.myTid();
                rVarE2 = (com.assaabloy.seos.c.j.r) com.assaabloy.seos.c.c.e.c(-2122087176, new Object[]{eVarN}, (int) Process.getStartUptimeMillis(), (int) Process.getStartElapsedRealtime(), 2122087179, id2, iMyTid2);
            }
            int i2 = (int) Runtime.getRuntime().totalMemory();
            int iElapsedRealtime5 = (int) SystemClock.elapsedRealtime();
            gVar2.e(new com.assaabloy.seos.c.c.e(rVarE, rVarE2, ((Integer) com.assaabloy.seos.c.c.e.c(-1595065451, new Object[]{eVarN}, (int) Runtime.getRuntime().maxMemory(), (int) Runtime.getRuntime().totalMemory(), 1595065460, i2, iElapsedRealtime5)).intValue(), map));
        }
    }

    private static void f(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        int i5;
        int i10;
        long j2;
        int i11;
        int i12;
        int length;
        byte[] bArr;
        com.e.b.l lVar = new com.e.b.l();
        StringBuilder sb = new StringBuilder();
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(d)};
            int i14 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            char c2 = '0';
            if (objE == null) {
                byte b3 = (byte) 0;
                byte b4 = (byte) (b3 + 1);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1143, 19 - Color.alpha(0), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), -1683136635, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + 105) % 128;
                i5 = 1;
            } else {
                i5 = 0;
            }
            if (i5 != 0) {
                byte[] bArr2 = c;
                if (bArr2 != null) {
                    $10 = ($11 + 25) % 128;
                    int length2 = bArr2.length;
                    byte[] bArr3 = new byte[length2];
                    int i15 = 0;
                    j2 = -4629929882874451924L;
                    while (i15 < length2) {
                        Object[] objArr3 = {Integer.valueOf(bArr2[i15])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            byte b5 = (byte) i14;
                            byte b10 = b5;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c2) + 1349, 19 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (40574 - (ViewConfiguration.getTouchSlop() >> 8)), 174696306, false, $$c(b5, b10, b10), new Class[]{cls});
                        }
                        bArr3[i15] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i15++;
                        i13 = i13;
                        i14 = i14;
                        c2 = '0';
                    }
                    bArr2 = bArr3;
                } else {
                    j2 = -4629929882874451924L;
                }
                i10 = i13;
                int i16 = i14;
                if (bArr2 != null) {
                    byte[] bArr4 = c;
                    Object[] objArr4 = new Object[2];
                    objArr4[i10] = Integer.valueOf(e);
                    objArr4[i16] = Integer.valueOf(i3);
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE3 == null) {
                        byte b11 = (byte) 0;
                        byte b12 = (byte) (b11 + 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1141 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i16), 19 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), -1683136635, false, $$c(b11, b12, (byte) (b12 - 1)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr4[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) d) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) j[i3 + ((int) (((long) e) ^ j2))]) ^ j2)) + ((int) (((long) d) ^ j2)));
                }
            } else {
                i10 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i3 + iIntValue) - 2) + ((int) (((long) e) ^ j2)) + i5;
                int i17 = b;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i17);
                objArr5[i10] = Integer.valueOf(i2);
                objArr5[0] = lVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE4 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = (byte) (b13 + 3);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 2159, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 19, (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 9700), 936435359, false, $$c(b13, b14, (byte) (b14 - 3)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr5 = c;
                if (bArr5 != null) {
                    int i18 = $10 + 9;
                    $11 = i18 % 128;
                    if (i18 % 2 == 0) {
                        length = bArr5.length;
                        bArr = new byte[length];
                    } else {
                        length = bArr5.length;
                        bArr = new byte[length];
                    }
                    int i19 = 0;
                    while (i19 < length) {
                        int i20 = $11 + 33;
                        $10 = i20 % 128;
                        if (i20 % 2 != 0) {
                            bArr[i19] = (byte) (((long) bArr5[i19]) & j2);
                        } else {
                            bArr[i19] = (byte) (((long) bArr5[i19]) ^ j2);
                            i19++;
                        }
                    }
                    bArr5 = bArr;
                }
                if (bArr5 != null) {
                    i11 = i10;
                    i12 = i11;
                } else {
                    i11 = i10;
                    i12 = 0;
                }
                while (true) {
                    lVar.e = i11;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    $10 = ($11 + 99) % 128;
                    if (i12 != 0) {
                        byte[] bArr6 = c;
                        int i21 = lVar.c;
                        lVar.c = i21 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i21]) ^ j2)) + s)) ^ b2));
                    } else {
                        short[] sArr = j;
                        int i22 = lVar.c;
                        lVar.c = i22 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i22]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i11 = lVar.e + 1;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void init$0() {
        $$a = new byte[]{78, -25, 50, -74};
        $$b = 35;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean b(Oid oid, Oid oid2) {
        i = (h + 53) % 128;
        Boolean boolValueOf = Boolean.valueOf(Arrays.equals(oid2.seosData(), oid.seosData()));
        int i2 = h + 123;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            return boolValueOf;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) throws Throwable {
        int i2 = i + 65;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            com.assaabloy.seos.c.j.g.b(gVar, com.assaabloy.seos.c.j.g.c.e);
            gVar.e(this.a);
            throw null;
        }
        com.assaabloy.seos.c.j.g.b(gVar, com.assaabloy.seos.c.j.g.c.e);
        boolean z = false;
        if (!gVar.e(this.a)) {
            Object[] objArr = new Object[1];
            f((byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 97), 649929663 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 1947028277 - ((byte) KeyEvent.getModifierMetaStateMask()), (short) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), View.MeasureSpec.makeMeasureSpec(0, 0) - 58, objArr);
            throw ((com.assaabloy.seos.c.a) com.assaabloy.seos.c.j.x.e(941738960, Thread.currentThread().getPriority(), new Object[]{((String) objArr[0]).intern()}, (int) Process.getStartElapsedRealtime(), (int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().freeMemory(), -941738958));
        }
        com.assaabloy.seos.c.c.g gVarH = gVar.h();
        gVarH.a(this.a);
        c(gVar, this.a, gVarH);
        gVar.a(gVarH);
        com.assaabloy.seos.c.d.a aVarP = gVar.p();
        if (!((Boolean) com.assaabloy.seos.c.g.e(new Random().nextInt(952572419), new Object[]{gVar}, -1567719302, (int) Runtime.getRuntime().maxMemory(), (int) Runtime.getRuntime().freeMemory(), 1567719302, Thread.activeCount())).booleanValue()) {
            int i3 = i + 39;
            h = i3 % 128;
            if (i3 % 2 != 0) {
                z = true;
            }
        }
        gVar.b(aVarP, z, true);
        com.assaabloy.seos.c.g.c cVar = new com.assaabloy.seos.c.g.c();
        i = (h + 117) % 128;
        return cVar;
    }

    private static boolean b(final Oid oid, com.assaabloy.seos.c.j.r<Oid> rVar) {
        h = (i + 29) % 128;
        boolean zBooleanValue = ((Boolean) rVar.c(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.b.h1
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return w.b(oid, (Oid) obj);
            }
        }).c(Boolean.FALSE)).booleanValue();
        int i2 = i + 79;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 11 / 0;
        }
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(Oid oid, String str) {
        int i2 = h + 49;
        i = i2 % 128;
        int i3 = i2 % 2;
        boolean zStartsWith = str.startsWith(oid.dataAsHex());
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
        int i5 = h + 121;
        i = i5 % 128;
        if (i5 % 2 != 0) {
            int i10 = 79 / 0;
        }
        return zStartsWith;
    }
}
