package com.assaabloy.seos.c.j.d;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.c.j.j;
import com.assaabloy.seos.c.j.n;
import com.assaabloy.seos.c.j.r;
import com.assaabloy.seos.c.j.s;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import com.e.b.o;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class c {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static /* synthetic */ boolean b;
    private static char[] c;
    private static int d;
    private static long e;
    private static int i;
    private static int j;

    public static final class a {
        private static int f = 0;
        private static int i = 1;
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        private boolean g;

        /* synthetic */ a(int i2, boolean z, int i3, int i4, int i5, byte b) {
            this(i2, z, i3, i4, i5);
        }

        public final byte[] b(byte[] bArr) {
            int i2 = i;
            f = (((i2 & 84) + (i2 | 84)) - 1) % 128;
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, this.b, this.e);
            int i3 = i;
            int i4 = ((i3 & 21) - (~(-(-(i3 | 21))))) - 1;
            f = i4 % 128;
            if (i4 % 2 == 0) {
                return bArrCopyOfRange;
            }
            throw null;
        }

        private a(int i2, boolean z, int i3, int i4, int i5) {
            this.d = i2;
            this.g = z;
            this.c = i3;
            this.a = i4;
            this.b = i5;
            this.e = ((i5 ^ i4) - (~((i5 & i4) << 1))) - 1;
        }
    }

    /* JADX INFO: renamed from: com.assaabloy.seos.c.j.d.c$c, reason: collision with other inner class name */
    public static final class C0115c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int b;
        private static long e;
        private static int g;
        private static int h;
        private static char j;
        public final int a;
        public final boolean c;
        public final int d;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(byte r6, byte r7, byte r8) {
            /*
                int r7 = r7 + 4
                int r6 = 121 - r6
                byte[] r0 = com.assaabloy.seos.c.j.d.c.C0115c.$$c
                int r8 = r8 * 4
                int r1 = 1 - r8
                byte[] r1 = new byte[r1]
                r2 = 0
                int r8 = 0 - r8
                if (r0 != 0) goto L16
                r6 = r8
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2d
            L16:
                r3 = r2
            L17:
                int r7 = r7 + 1
                byte r4 = (byte) r6
                r1[r3] = r4
                if (r3 != r8) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                int r3 = r3 + 1
                r4 = r0[r7]
                r5 = r0
                r0 = r7
                r7 = r4
                r4 = r3
                r3 = r5
            L2d:
                int r6 = r6 + r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.d.c.C0115c.$$e(byte, byte, byte):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            g = 0;
            h = 1;
            e = -5063132714524906105L;
            b = 739601799;
            j = (char) 48068;
        }

        public C0115c(int i, boolean z, int i2) {
            this.a = i;
            this.c = z;
            this.d = i2;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] a(android.content.Context r31, int r32, int r33, int r34) {
            /*
                Method dump skipped, instruction units count: 1491
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.d.c.C0115c.a(android.content.Context, int, int, int):java.lang.Object[]");
        }

        private static void f(int i, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            if (str3 != null) {
                $11 = ($10 + 85) % 128;
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            if (str2 != null) {
                $10 = ($11 + 45) % 128;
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
            int i2 = 0;
            System.arraycopy(cArr, 0, cArr3, 0, length);
            System.arraycopy(charArray3, 0, cArr4, 0, length2);
            cArr3[0] = (char) (cArr3[0] ^ c);
            int i3 = 2;
            cArr4[2] = (char) (cArr4[2] + ((char) i));
            int length3 = cArr2.length;
            char[] cArr5 = new char[length3];
            hVar.d = 0;
            $10 = ($11 + 63) % 128;
            while (hVar.d < length3) {
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((CdmaCellLocation.convertQuartSecToDecDegrees(i2) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i2) == 0.0d ? 0 : -1)) + 840, 17 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        int i4 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1198;
                        int iAlpha = 18 - Color.alpha(i2);
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i2, i2));
                        byte b2 = (byte) (-1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i4, iAlpha, cLastIndexOf, 1884845281, false, $$e((byte) ($$d & 12), b2, (byte) (b2 + 1)), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i5 = cArr3[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i3] = Integer.valueOf(cArr4[iIntValue]);
                    objArr4[1] = Integer.valueOf(i5);
                    objArr4[i2] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b3 = (byte) (-1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i2) + 2138, ExpandableListView.getPackedPositionType(0L) + 20, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), -668933860, false, $$e((byte) ($$d & 13), b3, (byte) (b3 + 1)), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i10 = cArr3[iIntValue2] * 32718;
                    int i11 = i3;
                    Object[] objArr5 = new Object[i11];
                    objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                    objArr5[0] = Integer.valueOf(i10);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 - 1);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(Color.blue(0) + 2040, 20 - ExpandableListView.getPackedPositionGroup(0L), (char) View.resolveSizeAndState(0, 0, 0), 1325999519, false, $$e(b4, b5, (byte) (b5 + 1)), new Class[]{cls, cls});
                    }
                    cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c2 = hVar.e;
                    cArr3[iIntValue2] = c2;
                    int i12 = hVar.d;
                    cArr5[i12] = (char) (((((long) (c2 ^ cArr2[i12])) ^ (e ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) b) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) j) ^ (-5063132714524906105L)))));
                    hVar.d = i12 + 1;
                    i3 = i11;
                    i2 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            String str4 = new String(cArr5);
            $11 = ($10 + 7) % 128;
            objArr[0] = str4;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0027  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0031). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void i(int r6, short r7, byte r8, java.lang.Object[] r9) {
            /*
                int r7 = r7 + 98
                byte[] r0 = com.assaabloy.seos.c.j.d.c.C0115c.$$a
                int r6 = r6 * 4
                int r1 = 1 - r6
                int r8 = r8 * 2
                int r8 = 3 - r8
                byte[] r1 = new byte[r1]
                r2 = 0
                int r6 = 0 - r6
                if (r0 != 0) goto L17
                r3 = r0
                r4 = r2
                r0 = r8
                goto L31
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r8 = r8 + 1
                if (r3 != r6) goto L27
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L27:
                int r3 = r3 + 1
                r4 = r0[r8]
                r5 = r8
                r8 = r7
                r7 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L31:
                int r7 = -r7
                int r7 = r7 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.d.c.C0115c.i(int, short, byte, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{78, -25, 50, -74};
            $$b = 204;
        }

        static void init$1() {
            $$c = new byte[]{123, 88, -28, 122};
            $$d = 187;
        }
    }

    public static final class e {
        public final int b;
        public final int d;

        /* synthetic */ e(int i, int i2, byte b) {
            this(i, i2);
        }

        private e(int i, int i2) {
            this.d = i;
            this.b = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r7, short r8, int r9) {
        /*
            int r7 = r7 + 110
            byte[] r0 = com.assaabloy.seos.c.j.d.c.$$a
            int r8 = r8 * 4
            int r8 = r8 + 4
            int r9 = r9 * 2
            int r9 = 1 - r9
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L15
            r7 = r8
            r3 = r9
            r5 = r2
            goto L28
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r9) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r8]
            r6 = r8
            r8 = r7
            r7 = r6
        L28:
            int r3 = -r3
            int r8 = r8 + r3
            int r7 = r7 + 1
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.d.c.$$c(int, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        j = 1;
        a = 0;
        d = 1;
        e();
        j = (i + 115) % 128;
        b = true;
    }

    private c() {
    }

    public static r<a> d(final byte[] bArr, int i2) throws Throwable {
        int i3 = a + 93;
        d = i3 % 128;
        int i4 = i3 % 2;
        r<C0115c> rVarC = c(bArr, i2);
        if (i4 != 0) {
            return rVarC.e(new n() { // from class: com.assaabloy.seos.c.j.d.b
                @Override // com.assaabloy.seos.c.j.n
                public final Object apply(Object obj) {
                    return c.e(bArr, (c.C0115c) obj);
                }
            });
        }
        r rVarE = rVarC.e(new n() { // from class: com.assaabloy.seos.c.j.d.b
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return c.e(bArr, (c.C0115c) obj);
            }
        });
        int i5 = 14 / 0;
        return rVarE;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:62:0x02da  */
    private static void f(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        float f;
        int i4;
        o oVar = new o();
        long[] jArr = new long[i2];
        int i5 = 0;
        oVar.a = 0;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i2) {
                break;
            }
            int i11 = $10 + 53;
            $11 = i11 % 128;
            int i12 = i11 % 2;
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            if (i12 == 0) {
                try {
                    Object[] objArr2 = {Integer.valueOf(c[i3 / i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    if (objE == null) {
                        f = 0.0f;
                        byte b2 = (byte) i5;
                        i4 = 1;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i5, i5) + 1218, 19 - Color.green(i5), (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), 1794125508, false, $$c(b2, b3, b3), new Class[]{cls2});
                    } else {
                        f = 0.0f;
                        i4 = 1;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j2 = i10;
                    long j3 = e;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c2);
                    objArr3[r10] = Long.valueOf(j3);
                    objArr3[i4] = Long.valueOf(j2);
                    objArr3[i5] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                    if (objE2 == null) {
                        int i13 = i5;
                        byte b4 = (byte) i4;
                        byte b5 = (byte) (b4 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i13) + 2099, 19 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (60986 - Color.red(i13)), -386512572, false, $$c(b4, b5, b5), new Class[]{cls, cls, cls, cls2});
                    }
                    jArr[i10] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {oVar, oVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getSize(0) + 2386, ((byte) KeyEvent.getModifierMetaStateMask()) + 18, (char) ((TypedValue.complexToFloat(0) > f ? 1 : (TypedValue.complexToFloat(0) == f ? 0 : -1)) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
            } else {
                Object[] objArr5 = {Integer.valueOf(c[i3 + i10])};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1217, 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) Color.blue(0), 1794125508, false, $$c(b10, b11, b11), new Class[]{cls2});
                }
                Long l2 = (Long) ((Method) objE4).invoke(null, objArr5);
                l2.longValue();
                Object[] objArr6 = {l2, Long.valueOf(i10), Long.valueOf(e), Integer.valueOf(c2)};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE5 == null) {
                    byte b12 = (byte) 1;
                    byte b13 = (byte) (b12 - 1);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(2098 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20, (char) (60986 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), -386512572, false, $$c(b12, b13, b13), new Class[]{cls, cls, cls, cls2});
                }
                jArr[i10] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {oVar, oVar};
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE6 == null) {
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 17 - Color.red(0), (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
            }
            i5 = 0;
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[i2];
        oVar.a = 0;
        while (true) {
            int i14 = oVar.a;
            if (i14 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            int i15 = $10 + 83;
            $11 = i15 % 128;
            if (i15 % 2 == 0) {
                cArr[i14] = (char) jArr[i14];
                Object[] objArr8 = {oVar, oVar};
                Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE7 == null) {
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (ViewConfiguration.getWindowTouchSlop() >> 8), 16 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 4680), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE7).invoke(null, objArr8);
                throw null;
            }
            cArr[i14] = (char) jArr[i14];
            Object[] objArr9 = {oVar, oVar};
            Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE8 == null) {
                objE8 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (ViewConfiguration.getWindowTouchSlop() >> 8) + 17, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE8).invoke(null, objArr9);
        }
    }

    static void init$0() {
        $$a = new byte[]{88, -35, 81, 42};
        $$b = 86;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(int i2, int i3, a aVar) {
        int i4 = d;
        a = (i4 + 119) % 128;
        if (aVar.d == i2) {
            int i5 = i4 + 73;
            a = i5 % 128;
            int i10 = i5 % 2;
            int i11 = aVar.e;
            if (i10 != 0) {
                int i12 = 53 / 0;
                if (i11 == i3) {
                    return true;
                }
            } else if (i11 == i3) {
                return true;
            }
        }
        return false;
    }

    public static r<List<a>> b(final byte[] bArr, final int i2, final int i3) {
        d = (a + 43) % 128;
        r rVarE = d(bArr, 0).e(new s() { // from class: com.assaabloy.seos.c.j.d.d
            @Override // com.assaabloy.seos.c.j.s
            public final boolean test(Object obj) {
                return c.a(i3, i2, (c.a) obj);
            }
        }).e(new n() { // from class: com.assaabloy.seos.c.j.d.e
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return c.c(bArr, (c.a) obj);
            }
        });
        int i4 = d + 85;
        a = i4 % 128;
        if (i4 % 2 == 0) {
            return rVarE;
        }
        throw null;
    }

    private static r<List<a>> c(byte[] bArr, int i2, int i3) throws Throwable {
        if (i2 > i3) {
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            f(7 - (KeyEvent.getMaxKeyCode() >> 16), (char) (16429 - ExpandableListView.getPackedPositionType(0L)), View.MeasureSpec.getSize(0), objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(i2);
            Object[] objArr2 = new Object[1];
            f(TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 29, (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 25526), View.MeasureSpec.getMode(0) + 7, objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(i3);
            Object[] objArr3 = new Object[1];
            f(1 - View.MeasureSpec.getMode(0), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 35 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr3);
            sb.append(((String) objArr3[0]).intern());
            throw new IllegalArgumentException(sb.toString());
        }
        if (i2 < 0 || i3 > bArr.length) {
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr4 = new Object[1];
            f(7 - (Process.myPid() >> 22), (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 16429), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1, objArr4);
            sb2.append(((String) objArr4[0]).intern());
            sb2.append(i2);
            Object[] objArr5 = new Object[1];
            f((Process.myPid() >> 22) + 11, (char) (View.MeasureSpec.getSize(0) + 7741), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 36, objArr5);
            sb2.append(((String) objArr5[0]).intern());
            sb2.append(i3);
            Object[] objArr6 = new Object[1];
            f((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 51, (char) (26401 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 48, objArr6);
            sb2.append(((String) objArr6[0]).intern());
            sb2.append(bArr.length);
            Object[] objArr7 = new Object[1];
            f(Color.green(0) + 1, (char) Drawable.resolveOpacity(0, 0), 37 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr7);
            sb2.append(((String) objArr7[0]).intern());
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        ArrayList arrayList = new ArrayList();
        if (i2 == i3) {
            r<List<a>> rVarA = r.a(arrayList);
            a = (d + 65) % 128;
            return rVarA;
        }
        while (i2 < i3) {
            a = (d + 29) % 128;
            r<a> rVarD = d(bArr, i2);
            if (!rVarD.b()) {
                break;
            }
            int i4 = a + 43;
            d = i4 % 128;
            if (i4 % 2 == 0) {
                arrayList.add(rVarD.c());
                i2 = rVarD.c().e;
                int i5 = 33 / 0;
            } else {
                arrayList.add(rVarD.c());
                i2 = rVarD.c().e;
            }
            a = (d + 125) % 128;
        }
        if (i2 != i3) {
            a = (d + 109) % 128;
            return r.e();
        }
        if (!b) {
            d = (a + 107) % 128;
            if (arrayList.isEmpty()) {
                throw new AssertionError();
            }
        }
        r<List<a>> rVarA2 = r.a(arrayList);
        d = (a + 21) % 128;
        return rVarA2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ r e(byte[] bArr, final C0115c c0115c) {
        r rVarC;
        int i2 = d + 67;
        a = i2 % 128;
        if (i2 % 2 != 0) {
            rVarC = a(bArr, c0115c.d).c(new n() { // from class: com.assaabloy.seos.c.j.d.a
                @Override // com.assaabloy.seos.c.j.n
                public final Object apply(Object obj) {
                    return c.d(c0115c, (c.e) obj);
                }
            });
            int i3 = 12 / 0;
        } else {
            rVarC = a(bArr, c0115c.d).c(new n() { // from class: com.assaabloy.seos.c.j.d.a
                @Override // com.assaabloy.seos.c.j.n
                public final Object apply(Object obj) {
                    return c.d(c0115c, (c.e) obj);
                }
            });
        }
        a = (d + 65) % 128;
        return rVarC;
    }

    public static r<e> a(byte[] bArr, int i2) throws Throwable {
        int i3;
        int i4;
        if (i2 >= bArr.length) {
            return r.e();
        }
        int i5 = bArr[i2];
        int iA = i5 & ApduCommand.APDU_DATA_MAX_LENGTH;
        if ((i5 & 128) != 0) {
            int i10 = a;
            int i11 = i10 + 83;
            d = i11 % 128;
            if (i11 % 2 != 0 ? (i4 = i5 & SignalFilter.MAX_RSSI) <= 4 : (i4 = i5 & 55) <= 4) {
                if (i4 != 0) {
                    int i12 = i2 + 1;
                    i3 = i4 + i12;
                    if (i3 <= bArr.length) {
                        d = (i10 + 99) % 128;
                        if (i3 - i12 <= 4) {
                            iA = j.a(bArr, i12, i3);
                            if (iA < 0) {
                                a = (d + 45) % 128;
                                r<e> rVarE = r.e();
                                d = (a + 81) % 128;
                                return rVarE;
                            }
                        }
                    }
                    return r.e();
                }
            }
            return r.e();
        }
        i3 = i2 + 1;
        return r.a(new e(iA, i3, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a d(C0115c c0115c, e eVar) {
        a aVar = new a(c0115c.a, c0115c.c, c0115c.d, eVar.d, eVar.b, (byte) 0);
        int i2 = a + 17;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            return aVar;
        }
        throw null;
    }

    static void e() {
        c = new char[]{46220, 49687, 22961, 55123, 28400, 58818, 29550, 38748, 57801, 31278, 62656, 19819, 50711, 20658, 43333, 9141, 48235, 13576, 36833, 6215, 37616, 60314, 25654, 65232, 30555, 49581, 23189, 54061, 11736, 42611, 16209, 35248, 551, 40137, 5409, 28237, 62698, 60119, 40002, 1959, 35140, 12522, 48082, 11571, 54484, 24186, 49570, 18638, 37834, 58719, 32447, 61528, 18867, 49793, 21540, 44499, 10019, 47353, 12690, 35619, 7315, 38520, 61186, 24755, 64075, 29654, 50549, 24151, 55207, 10567, 41710, 15303, 36129, 1712, 38990, 4601, 27287, 64572, 30091, 53096, 16389, 55775, 21295, 42207, 15990, 46927, 2223, 33350, 7159, 28030, 58971, 32694, 61761, 19197, 50058, 21822, 44675, 8292, 47531, 13019};
        e = -5091639851479367073L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ r c(byte[] bArr, a aVar) throws Throwable {
        int i2 = a + 51;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            return c(bArr, aVar.b, aVar.e);
        }
        r<List<a>> rVarC = c(bArr, aVar.b, aVar.e);
        int i3 = 41 / 0;
        return rVarC;
    }

    public static r<C0115c> c(byte[] bArr, int i2) throws Throwable {
        boolean z;
        int i3;
        int iA;
        if (i2 >= bArr.length) {
            return r.e();
        }
        byte b2 = bArr[i2];
        if ((b2 & 32) == 32) {
            z = true;
        } else {
            a = (d + 115) % 128;
            z = false;
        }
        if ((b2 & 31) == 31) {
            int i4 = i2 + 1;
            while (true) {
                if (i4 >= bArr.length) {
                    i4 = -1;
                    break;
                }
                if ((bArr[i4] & (-128)) == 0) {
                    break;
                }
                i4++;
            }
            if (i4 == -1) {
                return r.e();
            }
            i3 = i4 + 1;
            if (i3 - i2 > 4) {
                d = (a + 117) % 128;
                return r.e();
            }
            iA = j.a(bArr, i2, i3);
            a = (d + 57) % 128;
        } else {
            int i5 = i2 + 1;
            int i10 = b2 & 255;
            i3 = i5;
            iA = i10;
        }
        return r.a(new C0115c(iA, z, i3));
    }
}
