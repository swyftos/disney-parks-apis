package com.assaabloy.seos.c.b;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.domain.Metadata;
import com.assaabloy.seos.access.domain.Oid;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class q implements z {
    private static int b = 1;
    private static int e;
    private final d a;
    private final List<Oid> d;

    public static class c implements ac<q> {
        private static int b = 1;
        private static int d;

        public static /* synthetic */ Object a(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i10) {
            int i11 = ~((~i3) | i5);
            int i12 = ~i10;
            int i13 = i11 | (~(i12 | i5));
            int i14 = ~i5;
            int i15 = ~(i14 | i12);
            int i16 = ~(i14 | i3);
            int i17 = (~(i12 | i3)) | i15 | i16;
            int i18 = (~(i10 | i14)) | i16;
            int i19 = i3 + i5 + i + (1039959776 * i4) + ((-2046201414) * i2);
            int i20 = i19 * i19;
            int i21 = ((357140864 * i3) - 8388608) + ((-1785926397) * i5) + ((-2146011519) * i13) + (i17 * 2146011519) + (2146011519 * i18) + ((-1788870656) * i) + ((-201326592) * i4) + ((-406847488) * i2) + (529399808 * i20);
            int i22 = ((i3 * 868240256) - 1765242424) + (i5 * 868238279) + (i13 * (-659)) + (i17 * 659) + (i18 * 659) + (i * 868239597) + (i4 * 817356128) + (i2 * 406493490) + (i20 * 645267456);
            int i23 = i21 + (i22 * i22 * 681705472);
            if (i23 != 1) {
                return i23 != 2 ? b(objArr) : c(objArr);
            }
            return a(objArr);
        }

        private static /* synthetic */ Object b(Object[] objArr) {
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[1];
            byte[] bArr = (byte[]) objArr[2];
            int i = b;
            int i2 = i & 47;
            int i3 = (i ^ 47) | i2;
            d = (((i2 | i3) << 1) - (i3 ^ i2)) % 128;
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            q qVar = (q) a(new Object[]{bVar, bArr}, (int) Runtime.getRuntime().maxMemory(), (int) Process.getElapsedCpuTime(), 1145410091, (int) Process.getElapsedCpuTime(), -1145410090, startUptimeMillis);
            int i4 = b;
            int i5 = (-2) - (((i4 & 60) + (i4 | 60)) ^ (-1));
            d = i5 % 128;
            if (i5 % 2 != 0) {
                int i10 = 83 / 0;
            }
            return qVar;
        }

        private static /* synthetic */ Object c(Object[] objArr) {
            c cVar = (c) objArr[0];
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[1];
            int i = d;
            int i2 = i & 15;
            int i3 = (i ^ 15) | i2;
            int i4 = ((i2 | i3) << 1) - (i3 ^ i2);
            b = i4 % 128;
            if (i4 % 2 == 0) {
                bVar.l();
                throw null;
            }
            if (bVar.l() && bVar.c() == 21) {
                int i5 = b;
                int i10 = i5 & 55;
                int i11 = i10 + ((i5 ^ 55) | i10);
                d = i11 % 128;
                if (i11 % 2 == 0 ? bVar.b() == 1 : bVar.b() == 0) {
                    int i12 = d;
                    int i13 = i12 & 15;
                    int i14 = (i13 - (~(-(-((i12 ^ 15) | i13))))) - 1;
                    b = i14 % 128;
                    return Boolean.valueOf(i14 % 2 != 0);
                }
            }
            System.identityHashCode(cVar);
            System.identityHashCode(cVar);
            return Boolean.FALSE;
        }

        private static q d(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            Object[] objArr = {bVar, bArr};
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            return (q) a(objArr, (int) Runtime.getRuntime().maxMemory(), (int) Process.getElapsedCpuTime(), 1145410091, (int) Process.getElapsedCpuTime(), -1145410090, startUptimeMillis);
        }

        private static /* synthetic */ Object a(Object[] objArr) {
            q qVar = new q(d.d(((com.assaabloy.seos.c.d.b) objArr[0]).a()), com.assaabloy.seos.c.j.t.e((byte[]) objArr[1]));
            int i = d;
            int i2 = (i ^ 76) + ((i & 76) << 1);
            int i3 = (i2 ^ (-1)) + (i2 << 1);
            b = i3 % 128;
            if (i3 % 2 != 0) {
                return qVar;
            }
            throw null;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            Object[] objArr = {this, bVar};
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            return ((Boolean) a(objArr, (int) SystemClock.uptimeMillis(), Process.myUid(), -2068203846, (int) Runtime.getRuntime().totalMemory(), 2068203848, iFreeMemory)).booleanValue();
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            Object[] objArr = {this, bVar, bArr};
            int iNextInt = new Random().nextInt();
            return (z) a(objArr, Process.myTid(), (int) Thread.currentThread().getId(), -1355276696, (int) Runtime.getRuntime().totalMemory(), 1355276696, iNextInt);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    static final class d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static d c;
        private static d d;
        private static d e;
        private static int f;
        private static final /* synthetic */ d[] g;
        private static d h;
        private static int j;
        private static int k;
        private static int m;
        private static int n;
        final boolean a;
        final boolean b;
        private byte i;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r6, int r7, short r8) {
            /*
                byte[] r0 = com.assaabloy.seos.c.b.q.d.$$a
                int r8 = r8 * 2
                int r8 = 104 - r8
                int r6 = r6 * 2
                int r1 = r6 + 1
                int r7 = r7 + 4
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L16
                r8 = r7
                r3 = r0
                r4 = r2
                r0 = r6
                goto L2e
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r8
                r1[r3] = r4
                if (r3 != r6) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                int r7 = r7 + 1
                int r3 = r3 + 1
                r4 = r0[r7]
                r5 = r8
                r8 = r7
                r7 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L2e:
                int r7 = r7 + r0
                r0 = r8
                r8 = r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.q.d.$$c(byte, int, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            k = 0;
            n = 1;
            f = 0;
            m = 1;
            c();
            Object[] objArr = new Object[1];
            l(1 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), false, "\b\u0004\ufffe\ufff9", Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 5, 127 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr);
            e = new d(((String) objArr[0]).intern(), 0, (byte) 0, false, false);
            Object[] objArr2 = new Object[1];
            l(15 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), true, "\ufff9\ufff6\t\ufffa\u0002\u0014\ufff9\u0003\ufff6\u0014\b\ufff9\ufffe\u0004\ufff6\t\ufff6", 17 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), View.resolveSize(0, 0) + SignalFilter.MAX_RSSI, objArr2);
            d = new d(((String) objArr2[0]).intern(), 1, (byte) 1, false, true);
            Object[] objArr3 = new Object[1];
            l((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 12, true, "\ufffa\ufffb�\u0004\ufff7\ufffe\ufff9\u0015\t\ufffa\uffff\u0005", 12 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 125, objArr3);
            c = new d(((String) objArr3[0]).intern(), 2, (byte) 2, true, false);
            Object[] objArr4 = new Object[1];
            l(23 - Color.green(0), false, "\ufffa\t\u0015\ufff7\u0004\ufffa\u0015\u0003\ufffb\n\ufff7\ufffa\ufff7\n\ufff7\u0015\ufff9\ufffe\ufff7\u0004�\ufffb\ufffa\u0005\uffff", 25 - Gravity.getAbsoluteGravity(0, 0), 126 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr4);
            h = new d(((String) objArr4[0]).intern(), 3, (byte) 3, true, true);
            g = d();
            int i = k + 29;
            n = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }

        private d(String str, int i, byte b, boolean z, boolean z2) {
            super(str, i);
            this.i = b;
            this.b = z;
            this.a = z2;
        }

        private static d a(byte b) throws CloneNotSupportedException {
            d[] dVarArrValues = values();
            m = (f + 33) % 128;
            for (d dVar : dVarArrValues) {
                if (dVar.i == b) {
                    m = (f + 65) % 128;
                    return dVar;
                }
            }
            throw com.assaabloy.seos.c.j.x.b(b);
        }

        static void c() {
            j = -2108220260;
        }

        private static /* synthetic */ d[] d() {
            int i = m;
            d[] dVarArr = {e, d, c, h};
            f = (i + 1) % 128;
            return dVarArr;
        }

        static void init$0() {
            $$a = new byte[]{8, 13, 108, -62};
            $$b = 38;
        }

        /* JADX WARN: Code duplicated, block: B:45:0x01ae  */
        /* JADX WARN: Code duplicated, block: B:46:0x01af  */
        private static void l(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
            char[] charArray;
            Throwable cause;
            int i4;
            if (str != null) {
                $11 = ($10 + 9) % 128;
                charArray = str.toCharArray();
                $11 = ($10 + 13) % 128;
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.m mVar = new com.e.b.m();
            char[] cArr2 = new char[i2];
            mVar.d = 0;
            while (true) {
                int i5 = mVar.d;
                if (i5 >= i2) {
                    break;
                }
                $11 = ($10 + 55) % 128;
                char c2 = cArr[i5];
                mVar.e = c2;
                char c3 = (char) (i3 + c2);
                cArr2[i5] = c3;
                try {
                    Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(j)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int iCombineMeasuredStates = 1274 - View.combineMeasuredStates(0, 0);
                        int scrollBarFadeDuration = 19 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        byte b = (byte) 0;
                        i4 = 224540892;
                        byte b2 = (byte) (b - 1);
                        String str$$c = $$c(b, b2, (byte) (-b2));
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates, scrollBarFadeDuration, maximumFlingVelocity, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        i4 = 224540892;
                    }
                    cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {mVar, mVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1160, View.combineMeasuredStates(0, 0) + 19, (char) (Color.blue(0) + 4786), -1425669691, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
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
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i10 = mVar.c;
                System.arraycopy(cArr3, 0, cArr2, i2 - i10, i10);
                int i11 = mVar.c;
                System.arraycopy(cArr3, i11, cArr2, 0, i2 - i11);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                mVar.d = 0;
                while (true) {
                    int i12 = mVar.d;
                    if (i12 >= i2) {
                        break;
                    }
                    int i13 = $11 + 119;
                    $10 = i13 % 128;
                    if (i13 % 2 != 0) {
                        cArr4[i12] = cArr2[i2 >> i12];
                        Object[] objArr4 = {mVar, mVar};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                        if (objE3 == null) {
                            byte b5 = (byte) 0;
                            byte b10 = (byte) (b5 - 1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 19 - (KeyEvent.getMaxKeyCode() >> 16), (char) (4786 - KeyEvent.normalizeMetaState(0)), -1425669691, false, $$c(b5, b10, (byte) (b10 + 1)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE3).invoke(null, objArr4);
                    } else {
                        cArr4[i12] = cArr2[(i2 - i12) - 1];
                        Object[] objArr5 = {mVar, mVar};
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                        if (objE4 == null) {
                            byte b11 = (byte) 0;
                            byte b12 = (byte) (b11 - 1);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 1161, 19 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (4786 - Gravity.getAbsoluteGravity(0, 0)), -1425669691, false, $$c(b11, b12, (byte) (b12 + 1)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE4).invoke(null, objArr5);
                    }
                }
                cArr2 = cArr4;
            }
            objArr[0] = new String(cArr2);
        }

        public static d valueOf(String str) {
            int i = f + 47;
            m = i % 128;
            if (i % 2 == 0) {
                Enum.valueOf(d.class, str);
                throw null;
            }
            d dVar = (d) Enum.valueOf(d.class, str);
            m = (f + 121) % 128;
            return dVar;
        }

        public static d[] values() throws CloneNotSupportedException {
            int i = f + 109;
            m = i % 128;
            if (i % 2 == 0) {
                g.clone();
                throw null;
            }
            d[] dVarArr = (d[]) g.clone();
            int i2 = m + 89;
            f = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 97 / 0;
            }
            return dVarArr;
        }

        static /* synthetic */ d d(byte b) throws CloneNotSupportedException {
            m = (f + 105) % 128;
            d dVarA = a(b);
            int i = m + 67;
            f = i % 128;
            if (i % 2 == 0) {
                return dVarA;
            }
            throw null;
        }
    }

    q(d dVar, List<Oid> list) {
        this.a = dVar;
        this.d = list;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004c, code lost:
    
        if ((r2 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004e, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0050, code lost:
    
        com.assaabloy.seos.c.j.g.b(r3, com.assaabloy.seos.c.j.g.c.b);
        r3 = (java.util.List) com.assaabloy.seos.c.g.e(new java.util.Random().nextInt(534482234), new java.lang.Object[]{r3}, 1061460840, (int) java.lang.Runtime.getRuntime().freeMemory(), new java.util.Random().nextInt(395874858), -1061460839, (int) java.lang.Runtime.getRuntime().totalMemory());
        r0 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) java.lang.Runtime.getRuntime().totalMemory(), new java.lang.Object[0], -599280738, 599280745, java.lang.Thread.currentThread().getPriority(), android.os.Process.myUid(), (int) android.os.Process.getStartElapsedRealtime());
        r5 = r1.d.iterator();
        r6 = com.assaabloy.seos.c.b.q.b;
        com.assaabloy.seos.c.b.q.e = (((r6 & 10) + (r6 | 10)) - 1) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ce, code lost:
    
        if (r5.hasNext() == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00d0, code lost:
    
        r6 = com.assaabloy.seos.c.b.q.e;
        com.assaabloy.seos.c.b.q.b = (((r6 | 81) << 1) - (r6 ^ 81)) % 128;
        r6 = r5.next();
        r7 = com.assaabloy.seos.c.b.q.b;
        com.assaabloy.seos.c.b.q.e = ((-2) - ((((r7 | 90) << 1) - (r7 ^ 90)) ^ (-1))) % 128;
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00f7, code lost:
    
        if (r7 >= r3.size()) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00f9, code lost:
    
        r8 = com.assaabloy.seos.c.b.q.e;
        r9 = r8 & 109;
        r8 = -(-((r8 ^ 109) | r9));
        com.assaabloy.seos.c.b.q.b = (((r9 | r8) << 1) - (r8 ^ r9)) % 128;
        r8 = (com.assaabloy.seos.c.d.a) r3.get(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0115, code lost:
    
        if (r8.d(r6) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0117, code lost:
    
        r9 = com.assaabloy.seos.c.b.q.b;
        r10 = r9 & 125;
        r10 = (r10 + ((r9 ^ 125) | r10)) % 128;
        com.assaabloy.seos.c.b.q.e = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0127, code lost:
    
        if (r1.a.b == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0129, code lost:
    
        r9 = r10 & 77;
        r10 = (r10 ^ 77) | r9;
        r11 = (r9 & r10) + (r9 | r10);
        com.assaabloy.seos.c.b.q.b = r11 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0138, code lost:
    
        if ((r11 % 2) == 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x013e, code lost:
    
        if (r8.b() == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0141, code lost:
    
        r8.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0144, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x014d, code lost:
    
        if (r8.oid().active() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x014f, code lost:
    
        r9 = com.assaabloy.seos.c.b.q.b;
        r10 = (r9 & 115) + (r9 | 115);
        r9 = r10 % 128;
        com.assaabloy.seos.c.b.q.e = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x015c, code lost:
    
        if ((r10 % 2) == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x015e, code lost:
    
        r10 = 98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0161, code lost:
    
        r10 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0162, code lost:
    
        r11 = r9 & 49;
        com.assaabloy.seos.c.b.q.b = (((r9 | 49) & (~r11)) + (r11 << 1)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x016f, code lost:
    
        r9 = com.assaabloy.seos.c.b.q.e;
        r10 = r9 & 45;
        com.assaabloy.seos.c.b.q.b = ((r10 - (~((r9 ^ 45) | r10))) - 1) % 128;
        r10 = 214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x017f, code lost:
    
        r9 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) android.os.SystemClock.uptimeMillis(), new java.lang.Object[]{r0, java.lang.Integer.valueOf(r10), r8.oid().seosData()}, -1081651442, 1081651454, (int) java.lang.Thread.currentThread().getId(), new java.util.Random().nextInt(60876626), (int) android.os.Process.getStartUptimeMillis());
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x01c0, code lost:
    
        if (r1.a.a == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x01c2, code lost:
    
        r9 = com.assaabloy.seos.c.b.q.b;
        com.assaabloy.seos.c.b.q.e = ((r9 & 75) + (r9 | 75)) % 128;
        com.assaabloy.seos.c.j.r.c((int) android.os.SystemClock.uptimeMillis(), 1545912277, (int) android.os.Process.getElapsedCpuTime(), new java.lang.Object[]{r8.getDataForTag(com.assaabloy.seos.access.domain.Metadata.METADATA_TAG).c(new com.assaabloy.seos.c.b.b1()), new com.assaabloy.seos.c.b.c1(r0)}, -1545912276, (int) java.lang.Runtime.getRuntime().freeMemory(), (int) java.lang.Runtime.getRuntime().freeMemory());
        com.assaabloy.seos.c.b.q.e = (com.assaabloy.seos.c.b.q.b + 1) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0214, code lost:
    
        r7 = ((r7 ^ 2) + ((r7 & 2) << 1)) - 1;
        com.assaabloy.seos.c.b.q.e = (com.assaabloy.seos.c.b.q.b + 81) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0226, code lost:
    
        r6 = com.assaabloy.seos.c.b.q.b;
        r7 = r6 & 47;
        r6 = -(-((r6 ^ 47) | r7));
        com.assaabloy.seos.c.b.q.e = (((r7 | r6) << 1) - (r6 ^ r7)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x023a, code lost:
    
        r7 = (int) java.lang.Runtime.getRuntime().freeMemory();
        r1 = new com.assaabloy.seos.c.g.c((byte[]) com.assaabloy.seos.c.j.a.d.a((int) android.os.Process.getStartUptimeMillis(), new java.lang.Object[]{r0}, 1453502828, -1453502824, r7, (int) android.os.Process.getStartUptimeMillis(), java.lang.Thread.currentThread().getPriority()));
        r0 = com.assaabloy.seos.c.b.q.b;
        com.assaabloy.seos.c.b.q.e = ((((r0 & (-48)) | ((~r0) & 47)) - (~(-(-((r0 & 47) << 1))))) - 1) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x027e, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0028, code lost:
    
        if ((r3.p() instanceof com.assaabloy.seos.c.d.j) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        if ((r3.p() instanceof com.assaabloy.seos.c.d.j) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        r0 = new com.assaabloy.seos.c.g.c();
        r1 = com.assaabloy.seos.c.b.q.b;
        r5 = r1 & 83;
        r2 = (((r1 ^ 83) | r5) << 1) - ((r1 | 83) & (~r5));
        com.assaabloy.seos.c.b.q.e = r2 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object b(java.lang.Object[] r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.q.b(java.lang.Object[]):java.lang.Object");
    }

    public static /* synthetic */ Object c(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i10) {
        int i11 = ~i4;
        int i12 = ~i2;
        int i13 = ~(i11 | i12);
        int i14 = ~(i11 | i2);
        int i15 = ~i;
        int i16 = (~(i12 | i15 | i4)) | i14;
        int i17 = (~(i2 | i15)) | (~(i11 | i15));
        int i18 = i4 + i + i5 + (1941422536 * i3) + ((-555707305) * i10);
        int i19 = i18 * i18;
        int i20 = (i4 * (-2131549542)) + 177471488 + ((-2131549542) * i) + (i13 * (-207299225)) + (i16 * (-207299225)) + ((-207299225) * i17) + (1956118528 * i5) + ((-1363148800) * i3) + (2141716480 * i10) + ((-573308928) * i19);
        int i21 = ((i4 * 487360618) - 1291405921) + (i * 487360618) + (i13 * 543) + (i16 * 543) + (i17 * 543) + (i5 * 487361161) + (i3 * (-1188264952)) + (i10 * 624576655) + (i19 * (-25952256));
        return i20 + ((i21 * i21) * 74186752) != 1 ? b(objArr) : d(objArr);
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        int i = b;
        int i2 = i | 121;
        int i3 = (i2 << 1) - ((~(i & 121)) & i2);
        e = i3 % 128;
        if (i3 % 2 != 0) {
            Object[] objArr2 = {dVar, Integer.valueOf(Metadata.METADATA_TAG.tag()), bArr};
            int id = (int) Thread.currentThread().getId();
            int i4 = 89 / 0;
        } else {
            Object[] objArr3 = {dVar, Integer.valueOf(Metadata.METADATA_TAG.tag()), bArr};
            int id2 = (int) Thread.currentThread().getId();
        }
        int i5 = e;
        b = ((i5 & 75) + (i5 | 75)) % 128;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(com.assaabloy.seos.c.j.a.d dVar, byte[] bArr) {
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        c(440856181, startElapsedRealtime, Thread.activeCount(), -440856180, new Object[]{dVar, bArr}, (int) Process.getElapsedCpuTime(), Process.myTid());
    }

    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) {
        Object[] objArr = {this, gVar};
        return (com.assaabloy.seos.c.g.a) c(1098193363, new Random().nextInt(), Thread.activeCount(), -1098193363, objArr, (int) Runtime.getRuntime().totalMemory(), Process.myUid());
    }
}
