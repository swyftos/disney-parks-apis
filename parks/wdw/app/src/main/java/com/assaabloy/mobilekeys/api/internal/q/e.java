package com.assaabloy.mobilekeys.api.internal.q;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Random;
import org.bouncycastle.util.encoders.Base64;

/* JADX INFO: loaded from: classes13.dex */
final class e {
    private static int a = 1;
    private static int e;
    private final String b;
    private final byte[] c;
    private final byte[] d;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.q.e$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;
        private static int b = 0;
        private static int e = 1;

        static {
            int[] iArr = new int[c.values().length];
            a = iArr;
            try {
                iArr[c.d.ordinal()] = 1;
                int i = e;
                b = ((i & 77) + (i | 77)) % 128;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.a.ordinal()] = 2;
                int i2 = b + 29;
                e = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    static final class c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        public static final c a;
        private static char[] b;
        private static int c;
        public static final c d;
        private static final /* synthetic */ c[] e;
        private static int f;
        private static int g;
        private static int h;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, byte r7, byte r8) {
            /*
                int r7 = r7 + 117
                int r8 = r8 * 2
                int r8 = r8 + 1
                int r6 = r6 * 3
                int r6 = r6 + 4
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.e.c.$$a
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r8
                r5 = r2
                goto L24
            L14:
                r3 = r2
            L15:
                byte r4 = (byte) r7
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r8) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                r3 = r0[r6]
            L24:
                int r6 = r6 + 1
                int r7 = r7 + r3
                r3 = r5
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.e.c.$$c(short, byte, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            g = 0;
            h = 1;
            c = 0;
            f = 1;
            d();
            Object[] objArr = new Object[1];
            i(false, "\u0000\u0001\u0001", new int[]{0, 3, 40, 0}, objArr);
            a = new c(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            i(false, "\u0001\u0000\u0000\u0001\u0000\u0000", new int[]{3, 6, 69, 2}, objArr2);
            d = new c(((String) objArr2[0]).intern(), 1);
            e = b();
            g = (h + 13) % 128;
        }

        private c(String str, int i) {
            super(str, i);
        }

        private static /* synthetic */ c[] b() {
            int i = (f + 119) % 128;
            c = i;
            c[] cVarArr = {a, d};
            int i2 = i + 9;
            f = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 39 / 0;
            }
            return cVarArr;
        }

        static void d() {
            b = new char[]{31688, 31646, 31622, 31693, 31626, 31600, 31606, 31615, 31585};
        }

        private static void i(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            long j;
            int i;
            int length;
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
            int i5 = iArr[1];
            int i10 = 2;
            int i11 = iArr[2];
            int i12 = iArr[3];
            char[] cArr2 = b;
            Class cls = Integer.TYPE;
            if (cArr2 != null) {
                int i13 = $10 + 117;
                j = 0;
                $11 = i13 % 128;
                if (i13 % 2 == 0) {
                    length = cArr2.length;
                    cArr = new char[length];
                    i2 = 1;
                } else {
                    length = cArr2.length;
                    cArr = new char[length];
                    i2 = 0;
                }
                while (i2 < length) {
                    try {
                        int i14 = i10;
                        Object[] objArr2 = {Integer.valueOf(cArr2[i2])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            byte b2 = (byte) i3;
                            byte b3 = (byte) (b2 + 3);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionGroup(0L) + 1934, Gravity.getAbsoluteGravity(i3, i3) + 20, (char) (ViewConfiguration.getScrollBarSize() >> 8), -1365535612, false, $$c(b2, b3, (byte) (b3 - 3)), new Class[]{cls});
                        }
                        cArr[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i2++;
                        i10 = i14;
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
                cArr2 = cArr;
            } else {
                j = 0;
            }
            byte[] bArr2 = bArr;
            int i15 = i10;
            char[] cArr3 = new char[i5];
            System.arraycopy(cArr2, i4, cArr3, 0, i5);
            if (bArr2 != null) {
                char[] cArr4 = new char[i5];
                sVar.e = 0;
                char c2 = 0;
                while (true) {
                    int i16 = sVar.e;
                    if (i16 >= i5) {
                        cArr3 = cArr4;
                        break;
                    }
                    if (bArr2[i16] == 1) {
                        int i17 = $11 + 73;
                        $10 = i17 % 128;
                        if (i17 % 2 != 0) {
                            char c3 = cArr3[i16];
                            Object[] objArr3 = new Object[i15];
                            objArr3[1] = Integer.valueOf(c2);
                            objArr3[0] = Integer.valueOf(c3);
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                            if (objE2 == null) {
                                byte b4 = (byte) 0;
                                byte b5 = (byte) (b4 + 1);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1707 - AndroidCharacter.getMirror('0'), Color.green(0) + 19, (char) ExpandableListView.getPackedPositionType(j), 1956421081, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{cls, cls});
                            }
                            cArr4[i16] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                            throw null;
                        }
                        Object[] objArr4 = {Integer.valueOf(cArr3[i16]), Integer.valueOf(c2)};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE3 == null) {
                            byte b10 = (byte) 0;
                            byte b11 = (byte) (b10 + 1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1659, 19 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (1 - (SystemClock.elapsedRealtimeNanos() > j ? 1 : (SystemClock.elapsedRealtimeNanos() == j ? 0 : -1))), 1956421081, false, $$c(b10, b11, (byte) (b11 - 1)), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    } else {
                        Object[] objArr5 = {Integer.valueOf(cArr3[i16]), Integer.valueOf(c2)};
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE4 == null) {
                            byte b12 = (byte) 0;
                            byte b13 = b12;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSize(0, 0) + 1621, 18 - (ExpandableListView.getPackedPositionForGroup(0) > j ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j ? 0 : -1)), (char) (ViewConfiguration.getTapTimeout() >> 16), -1206098790, false, $$c(b12, b13, b13), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                        $11 = ($10 + 53) % 128;
                    }
                    c2 = cArr4[sVar.e];
                    Object[] objArr6 = {sVar, sVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 422, 55 - KeyEvent.getDeadChar(0, 0), (char) ExpandableListView.getPackedPositionType(j), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                    i15 = 2;
                }
            }
            if (i12 > 0) {
                int i18 = $11 + 13;
                $10 = i18 % 128;
                if (i18 % 2 != 0) {
                    char[] cArr5 = new char[i5];
                    i = 0;
                    System.arraycopy(cArr3, 1, cArr5, 0, i5);
                    System.arraycopy(cArr5, 0, cArr3, i5 >>> i12, i12);
                    System.arraycopy(cArr5, i12, cArr3, 0, i5 % i12);
                } else {
                    i = 0;
                    char[] cArr6 = new char[i5];
                    System.arraycopy(cArr3, 0, cArr6, 0, i5);
                    int i19 = i5 - i12;
                    System.arraycopy(cArr6, 0, cArr3, i19, i12);
                    System.arraycopy(cArr6, i12, cArr3, 0, i19);
                }
            } else {
                i = 0;
            }
            if (z) {
                char[] cArr7 = new char[i5];
                while (true) {
                    sVar.e = i;
                    int i20 = sVar.e;
                    if (i20 >= i5) {
                        break;
                    }
                    cArr7[i20] = cArr3[(i5 - i20) - 1];
                    i = i20 + 1;
                }
                cArr3 = cArr7;
            }
            if (i11 > 0) {
                sVar.e = 0;
                while (true) {
                    int i21 = sVar.e;
                    if (i21 >= i5) {
                        break;
                    }
                    cArr3[i21] = (char) (cArr3[i21] - iArr[2]);
                    sVar.e = i21 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        static void init$0() {
            $$a = new byte[]{118, SeosApduFactory.INS_CORE_ADMINISTRATION, -46, -115};
            $$b = 12;
        }

        public static c valueOf(String str) {
            int i = f + 39;
            c = i % 128;
            int i2 = i % 2;
            c cVar = (c) Enum.valueOf(c.class, str);
            if (i2 != 0) {
                int i3 = 47 / 0;
            }
            return cVar;
        }

        public static c[] values() throws CloneNotSupportedException {
            int i = c + 49;
            f = i % 128;
            if (i % 2 == 0) {
                e.clone();
                throw null;
            }
            c[] cVarArr = (c[]) e.clone();
            f = (c + 123) % 128;
            return cVarArr;
        }
    }

    e(byte[] bArr, byte[] bArr2, String str) {
        this.c = bArr;
        this.d = bArr2;
        this.b = str;
    }

    public static /* synthetic */ Object b(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) {
        int i11 = ~i;
        int i12 = ~i10;
        int i13 = (~(i11 | i12 | (~i4))) | (~(i | i10 | i4));
        int i14 = (~(i12 | i4)) | (~(i12 | i));
        int i15 = (~(i4 | i10)) | i;
        int i16 = i + i10 + i2 + (1661237432 * i3) + (961048624 * i5);
        int i17 = i16 * i16;
        int i18 = ((119520104 * i) - 281083904) + ((-1329838950) * i10) + (i13 * 724679527) + (724679527 * i14) + ((-724679527) * i15) + ((-605159424) * i2) + ((-1559232512) * i3) + (1553989632 * i5) + (2020540416 * i17);
        int i19 = (i * (-2040814728)) + 92927091 + (i10 * (-2040813538)) + (i13 * (-595)) + (i14 * (-595)) + (i15 * 595) + (i2 * (-2040814133)) + (i3 * (-1614655000)) + (i5 * 500164112) + (i17 * 184877056);
        int i20 = i18 + (i19 * i19 * 1800994816);
        if (i20 == 1) {
            return c(objArr);
        }
        if (i20 == 2) {
            return a(objArr);
        }
        if (i20 != 3) {
            return i20 != 4 ? d(objArr) : b(objArr);
        }
        return e(objArr);
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i = e;
        int i2 = (((i | 59) << 1) - (i ^ 59)) % 128;
        a = i2;
        byte[] bArr = eVar.c;
        if (bArr == null) {
            int i3 = ((i2 | 39) << 1) - (i2 ^ 39);
            e = i3 % 128;
            if (i3 % 2 == 0) {
                return null;
            }
            throw null;
        }
        int i4 = (i2 & 17) + (i2 | 17);
        e = i4 % 128;
        int i5 = i4 % 2;
        String hex = HexUtils.toHex(bArr);
        if (i5 != 0) {
            int i10 = 86 / 0;
        }
        return hex;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i = (e + 19) % 128;
        a = i;
        String str = eVar.b;
        int i2 = (i & 117) + (i | 117);
        e = i2 % 128;
        if (i2 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i = e;
        a = (i + 59) % 128;
        byte[] bArr = eVar.c;
        int i2 = ((i | 73) << 1) - (i ^ 73);
        a = i2 % 128;
        if (i2 % 2 != 0) {
            return bArr;
        }
        throw null;
    }

    private String f() {
        int i = e;
        int i2 = i + 69;
        a = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        byte[] bArr = this.d;
        if (bArr != null) {
            return Base64.toBase64String(bArr);
        }
        int i3 = (i & 81) + (i | 81);
        a = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private String g() {
        int i = e;
        a = (i + 87) % 128;
        byte[] bArr = this.c;
        if (bArr == null) {
            int i2 = (i & 55) + (i | 55);
            a = i2 % 128;
            if (i2 % 2 != 0) {
                return null;
            }
            throw null;
        }
        int i3 = (i ^ 111) + ((i & 111) << 1);
        a = i3 % 128;
        int i4 = i3 % 2;
        String base64String = Base64.toBase64String(bArr);
        if (i4 == 0) {
            int i5 = 50 / 0;
        }
        return base64String;
    }

    final String a(c cVar) {
        int i = a;
        int i2 = (i ^ 9) + ((i & 9) << 1);
        e = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = AnonymousClass1.a[cVar.ordinal()];
            throw null;
        }
        if (AnonymousClass1.a[cVar.ordinal()] != 1) {
            return (String) b(1860699291, new Object[]{this}, (int) Thread.currentThread().getId(), (int) Runtime.getRuntime().freeMemory(), (int) Thread.currentThread().getId(), new Random().nextInt(), -1860699287);
        }
        String strF = f();
        int i4 = a;
        int i5 = (i4 & 49) + (i4 | 49);
        e = i5 % 128;
        if (i5 % 2 == 0) {
            return strF;
        }
        throw null;
    }

    public final boolean equals(Object obj) {
        return ((Boolean) b(-292040656, new Object[]{this, obj}, Process.myPid(), (int) Process.getElapsedCpuTime(), (int) Process.getStartUptimeMillis(), new Random().nextInt(), 292040658)).booleanValue();
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i = a;
        int i2 = (i + 5) % 128;
        e = i2;
        byte[] bArr = eVar.d;
        if (bArr == null) {
            int i3 = (i2 ^ 91) + ((i2 & 91) << 1);
            a = i3 % 128;
            if (i3 % 2 != 0) {
                return null;
            }
            throw null;
        }
        int i4 = i + 19;
        e = i4 % 128;
        if (i4 % 2 == 0) {
            return HexUtils.toHex(bArr);
        }
        HexUtils.toHex(bArr);
        throw null;
    }

    final String c(c cVar) {
        a = (e + 27) % 128;
        if (AnonymousClass1.a[cVar.ordinal()] == 1) {
            return g();
        }
        String str = (String) b(1436003024, new Object[]{this}, (int) Process.getElapsedCpuTime(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority(), new Random().nextInt(), -1436003023);
        int i = e + 123;
        a = i % 128;
        if (i % 2 != 0) {
            return str;
        }
        throw null;
    }

    final String d() {
        return (String) b(1860699291, new Object[]{this}, (int) Thread.currentThread().getId(), (int) Runtime.getRuntime().freeMemory(), (int) Thread.currentThread().getId(), new Random().nextInt(), -1860699287);
    }

    final byte[] e() {
        return (byte[]) b(-2117353304, new Object[]{this}, new Random().nextInt(), Thread.activeCount(), (int) Runtime.getRuntime().maxMemory(), Thread.currentThread().getPriority(), 2117353307);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if (r3 == null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean b(java.lang.Object r2, java.lang.Object r3) {
        /*
            int r0 = com.assaabloy.mobilekeys.api.internal.q.e.a
            int r0 = r0 + 121
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.internal.q.e.e = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L44
            if (r2 == 0) goto L15
            boolean r0 = r2.equals(r3)
            if (r0 != 0) goto L21
        L15:
            if (r2 != 0) goto L30
            int r2 = com.assaabloy.mobilekeys.api.internal.q.e.a
            int r2 = r2 + 67
            int r2 = r2 % 128
            com.assaabloy.mobilekeys.api.internal.q.e.e = r2
            if (r3 != 0) goto L30
        L21:
            int r2 = com.assaabloy.mobilekeys.api.internal.q.e.a
            int r2 = r2 + 99
            int r3 = r2 % 128
            com.assaabloy.mobilekeys.api.internal.q.e.e = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L2f
            r2 = 1
            return r2
        L2f:
            throw r1
        L30:
            int r2 = com.assaabloy.mobilekeys.api.internal.q.e.a
            r3 = r2 & 45
            r2 = r2 | 45
            int r3 = r3 + r2
            int r2 = r3 % 128
            com.assaabloy.mobilekeys.api.internal.q.e.e = r2
            int r3 = r3 % 2
            r2 = 0
            if (r3 == 0) goto L43
            r3 = 90
            int r3 = r3 / r2
        L43:
            return r2
        L44:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.e.b(java.lang.Object, java.lang.Object):boolean");
    }

    final String b() {
        return (String) b(1436003024, new Object[]{this}, (int) Process.getElapsedCpuTime(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority(), new Random().nextInt(), -1436003023);
    }

    e(String str, c cVar, String str2, c cVar2, String str3) {
        int[] iArr = AnonymousClass1.a;
        if (iArr[cVar.ordinal()] != 1) {
            this.c = HexUtils.toBytes(str);
        } else {
            this.c = Base64.decode(str);
        }
        if (iArr[cVar2.ordinal()] != 1) {
            this.d = HexUtils.toBytes(str2);
        } else {
            this.d = Base64.decode(str2);
        }
        this.b = str3;
    }

    final byte[] c() {
        int i = a;
        int i2 = ((i ^ 103) + ((i & 103) << 1)) % 128;
        e = i2;
        byte[] bArr = this.d;
        int i3 = ((i2 | 81) << 1) - (i2 ^ 81);
        a = i3 % 128;
        if (i3 % 2 != 0) {
            return bArr;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        if ((r3 % 2) != 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        r13 = (com.assaabloy.mobilekeys.api.internal.q.e) r13;
        r13 = b(com.assaabloy.mobilekeys.common.tools.HexUtils.toHex(r1.c), com.assaabloy.mobilekeys.common.tools.HexUtils.toHex((byte[]) b(-2117353304, new java.lang.Object[]{r13}, new java.util.Random().nextInt(), java.lang.Thread.activeCount(), (int) java.lang.Runtime.getRuntime().maxMemory(), java.lang.Thread.currentThread().getPriority(), 2117353307))) & (b(r1.b, (java.lang.String) b(-1351764305, new java.lang.Object[]{r13}, (int) java.lang.Runtime.getRuntime().freeMemory(), new java.util.Random().nextInt(), (int) java.lang.Runtime.getRuntime().totalMemory(), android.os.Process.myUid(), 1351764305)) & b(com.assaabloy.mobilekeys.common.tools.HexUtils.toHex(r1.d), com.assaabloy.mobilekeys.common.tools.HexUtils.toHex(r13.c())));
        r0 = com.assaabloy.mobilekeys.api.internal.q.e.a;
        r1 = (r0 ^ 99) + ((r0 & 99) << 1);
        com.assaabloy.mobilekeys.api.internal.q.e.e = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00c4, code lost:
    
        if ((r1 % 2) != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00ca, code lost:
    
        return java.lang.Boolean.valueOf(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00cb, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if ((r13 instanceof com.assaabloy.mobilekeys.api.internal.q.e) == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if ((r13 instanceof com.assaabloy.mobilekeys.api.internal.q.e) == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        r3 = r3 + 81;
        com.assaabloy.mobilekeys.api.internal.q.e.e = r3 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object a(java.lang.Object[] r13) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.e.a(java.lang.Object[]):java.lang.Object");
    }

    final String a() {
        return (String) b(-1351764305, new Object[]{this}, (int) Runtime.getRuntime().freeMemory(), new Random().nextInt(), (int) Runtime.getRuntime().totalMemory(), Process.myUid(), 1351764305);
    }
}
