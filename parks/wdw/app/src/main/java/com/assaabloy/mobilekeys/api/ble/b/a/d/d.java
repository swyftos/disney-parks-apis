package com.assaabloy.mobilekeys.api.ble.b.a.d;

import android.graphics.Color;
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
import com.assaabloy.mobilekeys.api.ble.Device;
import com.assaabloy.mobilekeys.api.ble.b.a.d.d.a;
import com.assaabloy.mobilekeys.api.ble.b.a.d.d.b;
import com.assaabloy.mobilekeys.api.ble.b.a.g;
import com.assaabloy.mobilekeys.api.ble.b.a.j;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e.h;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import java.lang.reflect.Method;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public abstract class d implements com.assaabloy.mobilekeys.api.ble.b.a.d.c.d.b<com.assaabloy.mobilekeys.api.ble.b.a.d.c.c>, com.assaabloy.mobilekeys.api.ble.b.a.e {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final byte[] $$h = null;
    private static final int $$i = 0;
    private static int $10;
    private static int $11;
    private static int[] l;

    @NotNull
    private static final Log4KeysLogger o;
    private static char p;
    private static long q;
    private static int r;
    private static int s;
    private static int t;
    private static int v;
    private static int x;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.a.d a;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.a.b b;

    @NotNull
    private final h c;

    @NotNull
    private final b d;

    @NotNull
    private final g e;

    @Nullable
    private j f;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.a.d.c.d g;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.a.d.d.d h;

    @Nullable
    private Device i;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.a.d.d.c j;
    private com.assaabloy.mobilekeys.common.c.c.e k;
    private boolean m;
    private boolean n;

    public static final class b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int[] b;
        private static int c;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r6, short r7, short r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.b.$$c
                int r6 = r6 + 66
                int r8 = r8 * 4
                int r8 = 3 - r8
                int r7 = r7 * 4
                int r7 = r7 + 1
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2c
            L15:
                r3 = r2
            L16:
                int r8 = r8 + 1
                byte r4 = (byte) r6
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r7) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L25:
                r4 = r0[r8]
                r5 = r0
                r0 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L2c:
                int r6 = r6 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.b.$$e(int, short, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            c = 0;
            a = 1;
            b = new int[]{-1560572557, -418625136, 487296491, 419800086, -461020064, 1767686969, -2008497355, -414758949, -1334957657, 831744234, -836461910, -1562584576, 1807891205, -1295489803, 1217769898, 490685471, -412137301, -1461646284};
        }

        private b() {
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] d(android.content.Context r30, int r31, int r32, int r33) {
            /*
                Method dump skipped, instruction units count: 1890
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.b.d(android.content.Context, int, int, int):java.lang.Object[]");
        }

        private static void e(int[] iArr, int i, Object[] objArr) throws Throwable {
            char[] cArr;
            long j;
            char c2;
            n nVar = new n();
            char[] cArr2 = new char[4];
            int i2 = 2;
            char[] cArr3 = new char[iArr.length * 2];
            int[] iArr2 = b;
            Class cls = Integer.TYPE;
            int i3 = 16;
            if (iArr2 != null) {
                int length = iArr2.length;
                int[] iArr3 = new int[length];
                int i4 = 0;
                while (i4 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i4])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE == null) {
                            byte b2 = (byte) i2;
                            byte b3 = (byte) (b2 - 2);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getJumpTapTimeout() >> 16) + 2217, 20 - (Process.myPid() >> 22), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), -1131886286, false, $$e(b2, b3, b3), new Class[]{cls});
                        }
                        iArr3[i4] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i4++;
                        i3 = i3;
                        i2 = i2;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                iArr2 = iArr3;
            }
            int i5 = i2;
            int i10 = i3;
            int i11 = 0;
            int length2 = iArr2.length;
            int[] iArr4 = new int[length2];
            int[] iArr5 = b;
            long j2 = 0;
            if (iArr5 != null) {
                int length3 = iArr5.length;
                int[] iArr6 = new int[length3];
                int i12 = 0;
                while (i12 < length3) {
                    int i13 = $11 + 85;
                    $10 = i13 % 128;
                    if (i13 % 2 != 0) {
                        Object[] objArr3 = {Integer.valueOf(iArr5[i12])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE2 == null) {
                            byte b4 = (byte) i5;
                            byte b5 = (byte) (b4 - 2);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2217 - (ViewConfiguration.getJumpTapTimeout() >> 16), (ExpandableListView.getPackedPositionForGroup(i11) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(i11) == j2 ? 0 : -1)) + 20, (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), -1131886286, false, $$e(b4, b5, b5), new Class[]{cls});
                        }
                        iArr6[i12] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                        i12 %= 0;
                    } else {
                        cArr2 = cArr2;
                        iArr5 = iArr5;
                        j2 = j2;
                        Object[] objArr4 = {Integer.valueOf(iArr5[i12])};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE3 == null) {
                            byte b10 = (byte) 2;
                            byte b11 = (byte) (b10 - 2);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2217 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i11), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 19, (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1), -1131886286, false, $$e(b10, b11, b11), new Class[]{cls});
                        }
                        iArr6[i12] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        i12++;
                    }
                    j2 = j2;
                    cArr2 = cArr2;
                    iArr5 = iArr5;
                    i11 = 0;
                    i5 = 2;
                }
                cArr = cArr2;
                j = j2;
                c2 = 1;
                $11 = ($10 + 121) % 128;
                iArr5 = iArr6;
            } else {
                cArr = cArr2;
                j = 0;
                c2 = 1;
            }
            char c3 = 0;
            System.arraycopy(iArr5, 0, iArr4, 0, length2);
            nVar.d = 0;
            while (true) {
                int i14 = nVar.d;
                if (i14 >= iArr.length) {
                    break;
                }
                int i15 = iArr[i14];
                char c4 = (char) (i15 >> 16);
                cArr[c3] = c4;
                char c5 = (char) i15;
                cArr[c2] = c5;
                char c10 = (char) (iArr[i14 + 1] >> 16);
                cArr[2] = c10;
                char c11 = (char) iArr[i14 + 1];
                cArr[3] = c11;
                nVar.e = (c4 << 16) + c5;
                nVar.b = (c10 << 16) + c11;
                n.a(iArr4);
                int i16 = 0;
                while (i16 < i10) {
                    int i17 = nVar.e ^ iArr4[i16];
                    nVar.e = i17;
                    int iD = n.d(i17);
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = nVar;
                    objArr5[2] = nVar;
                    objArr5[c2] = Integer.valueOf(iD);
                    objArr5[0] = nVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1200, Color.red(0) + 18, (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1), -1545368315, false, $$e(b12, b13, b13), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i16++;
                    i10 = 16;
                }
                int i18 = nVar.e;
                int i19 = nVar.b;
                nVar.e = i19;
                nVar.b = i18;
                i10 = 16;
                int i20 = i18 ^ iArr4[16];
                nVar.b = i20;
                int i21 = i19 ^ iArr4[17];
                nVar.e = i21;
                cArr[0] = (char) (i21 >>> 16);
                cArr[c2] = (char) i21;
                cArr[2] = (char) (i20 >>> 16);
                cArr[3] = (char) i20;
                n.a(iArr4);
                int i22 = nVar.d;
                cArr3[i22 * 2] = cArr[0];
                cArr3[(i22 * 2) + 1] = cArr[c2];
                cArr3[(i22 * 2) + 2] = cArr[2];
                cArr3[(i22 * 2) + 3] = cArr[3];
                Object[] objArr6 = new Object[2];
                objArr6[c2] = nVar;
                objArr6[0] = nVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                if (objE5 == null) {
                    int packedPositionType = 1199 - ExpandableListView.getPackedPositionType(j);
                    int iIndexOf = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    char cResolveSize = (char) View.resolveSize(0, 0);
                    byte b14 = (byte) (3 & $$d);
                    byte b15 = (byte) (b14 - 1);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, iIndexOf, cResolveSize, -898472669, false, $$e(b14, b15, b15), new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
                $11 = ($10 + 79) % 128;
                c3 = 0;
            }
            String str = new String(cArr3, 0, i);
            int i23 = $11 + 41;
            $10 = i23 % 128;
            if (i23 % 2 != 0) {
                throw null;
            }
            objArr[0] = str;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void f(byte r6, byte r7, int r8, java.lang.Object[] r9) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.b.$$a
                int r6 = r6 + 98
                int r7 = r7 * 4
                int r7 = 3 - r7
                int r8 = r8 * 4
                int r1 = r8 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L16
                r3 = r0
                r4 = r2
                r0 = r7
                r7 = r8
                goto L30
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r6
                r1[r3] = r4
                int r7 = r7 + 1
                if (r3 != r8) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L26:
                int r3 = r3 + 1
                r4 = r0[r7]
                r5 = r7
                r7 = r6
                r6 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L30:
                int r6 = -r6
                int r6 = r6 + r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.b.f(byte, byte, int, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{26, 41, 81, SeosApduFactory.INS_RESPONSE};
            $$b = 58;
        }

        static void init$1() {
            $$c = new byte[]{22, 69, 123, -67};
            $$d = 157;
        }

        public /* synthetic */ b(byte b2) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$j(int r5, int r6, int r7) {
        /*
            int r7 = 121 - r7
            int r6 = r6 * 2
            int r6 = r6 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.$$h
            int r5 = r5 * 4
            int r1 = r5 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r7
            r4 = r2
            r7 = r5
            goto L25
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L23:
            r3 = r0[r6]
        L25:
            int r6 = r6 + 1
            int r7 = r7 + r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.$$j(int, int, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        v = 0;
        x = 1;
        r = 0;
        s = 1;
        k();
        new b((byte) 0);
        byte b2 = $$d[24];
        byte b3 = b2;
        Object[] objArr = new Object[1];
        A(b2, b3, b3, objArr);
        try {
            Object[] objArr2 = {Class.forName((String) objArr[0])};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(703 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), 42 - ExpandableListView.getPackedPositionGroup(0L), (char) (4769 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), -1006623861, false, "b", new Class[]{Class.class});
            }
            o = (Log4KeysLogger) ((Method) objE).invoke(null, objArr2);
            int i = x + 73;
            v = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public d(@NotNull com.assaabloy.mobilekeys.api.ble.b.a.b bVar, @NotNull b bVar2, @NotNull g gVar, @NotNull h hVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.d dVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.d.d.c cVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.d.d.d dVar2, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.d.c.d dVar3) {
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bVar2, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(gVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar2, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar3, ResidentOffersDataFactory.EMPTY_STRING);
        this.b = bVar;
        this.d = bVar2;
        this.e = gVar;
        this.c = hVar;
        this.a = dVar;
        this.j = cVar;
        this.h = dVar2;
        this.g = dVar3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void A(byte r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 2
            int r8 = 4 - r8
            int r6 = r6 * 3
            int r6 = 99 - r6
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.$$d
            int r7 = r7 * 2
            int r1 = 42 - r7
            byte[] r1 = new byte[r1]
            int r7 = 41 - r7
            r2 = 0
            if (r0 != 0) goto L1a
            r3 = r0
            r4 = r2
            r0 = r8
            r8 = r7
            goto L32
        L1a:
            r3 = r2
        L1b:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L28:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L32:
            int r6 = -r6
            int r8 = r8 + r6
            int r6 = r8 + (-6)
            int r8 = r0 + 1
            r0 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.A(byte, int, byte, java.lang.Object[]):void");
    }

    public static /* synthetic */ Object b(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i10) {
        int i11 = ~i5;
        int i12 = ~i4;
        int i13 = (~(i11 | i12 | (~i3))) | (~(i5 | i4 | i3));
        int i14 = (~(i12 | i3)) | (~(i12 | i5));
        int i15 = (~(i3 | i4)) | i5;
        int i16 = i5 + i4 + i10 + (1661237432 * i2) + (961048624 * i);
        int i17 = i16 * i16;
        int i18 = ((119520104 * i5) - 281083904) + ((-1329838950) * i4) + (i13 * 724679527) + (724679527 * i14) + ((-724679527) * i15) + ((-605159424) * i10) + ((-1559232512) * i2) + (1553989632 * i) + (2020540416 * i17);
        int i19 = (i5 * (-2040814728)) + 92927091 + (i4 * (-2040813538)) + (i13 * (-595)) + (i14 * (-595)) + (i15 * 595) + (i10 * (-2040814133)) + (i2 * (-1614655000)) + (i * 500164112) + (i17 * 184877056);
        int i20 = i18 + (i19 * i19 * 1800994816);
        if (i20 != 1) {
            return i20 != 2 ? b(objArr) : e(objArr);
        }
        return d(objArr);
    }

    private static /* synthetic */ Object d(Object[] objArr) throws Throwable {
        d dVar = (d) objArr[0];
        Log4KeysLogger log4KeysLogger = o;
        Object[] objArr2 = new Object[1];
        z(new int[]{1646504598, -508596556, -248994166, -1282615417, 419850592, -106615182, 1241439341, -1988620397}, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 14, objArr2);
        log4KeysLogger.debug(((String) objArr2[0]).intern());
        dVar.g.g();
        j jVar = dVar.f;
        if (jVar != null) {
            int i = r + 111;
            s = i % 128;
            if (i % 2 == 0) {
                jVar.close();
                int i2 = 56 / 0;
            } else {
                jVar.close();
            }
        } else {
            s = (r + 99) % 128;
        }
        dVar.j.a();
        dVar.h.a();
        dVar.i = null;
        dVar.m = false;
        dVar.g.f();
        return null;
    }

    static void init$0() {
        $$d = new byte[]{93, 52, 28, 114, -18, -4, 57, -57, -24, -6, 12, -6, -7, -16, -9, -16, 69, -69, -8, 7, -13, -9, 1, -12, 0, SeosApduFactory.INS_FS_OPS, 0, 63, -57, -21, 1, 53, -58, -16, 1, 49, -58, 46, -57, 45, -60, 48, -60, 58, -68};
        $$e = 125;
    }

    static void init$1() {
        $$h = new byte[]{31, -41, 1, -40};
        $$i = 91;
    }

    private boolean j() {
        int i = s;
        r = (i + 107) % 128;
        j jVar = this.f;
        if (jVar != null) {
            if (!jVar.a()) {
                return false;
            }
            int i2 = s + 49;
            r = i2 % 128;
            return i2 % 2 == 0;
        }
        int i3 = i + 17;
        r = i3 % 128;
        if (i3 % 2 == 0) {
            return false;
        }
        throw null;
    }

    static void k() {
        l = new int[]{337237763, 1222952032, -1818026467, 1515316202, -390472056, 1689443380, -871596897, 2028977507, -1355399075, 787666786, 1006296592, 1888241964, 2050477090, -1261550494, 1793598845, 1794866091, -132863138, -1736059606};
        q = -5063132714524906105L;
        t = -1679027057;
        p = (char) 28039;
    }

    private static void y(int i, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char c2;
        int i2;
        $11 = ($10 + 37) % 128;
        char[] charArray2 = str3 != null ? str3.toCharArray() : str3;
        char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
        if (str != null) {
            charArray = str.toCharArray();
            $11 = ($10 + 63) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.h hVar = new com.e.b.h();
        int length = charArray2.length;
        char[] cArr2 = new char[length];
        int length2 = cArr.length;
        char[] cArr3 = new char[length2];
        int i3 = 0;
        System.arraycopy(charArray2, 0, cArr2, 0, length);
        System.arraycopy(cArr, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c);
        int i4 = 2;
        cArr3[2] = (char) (cArr3[2] + ((char) i));
        int length3 = charArray3.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 840, 17 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    int maximumDrawingCacheSize = 1199 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    int i5 = 18 - (CdmaCellLocation.convertQuartSecToDecDegrees(i3) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i3) == 0.0d ? 0 : -1));
                    char c3 = (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1);
                    c2 = 1;
                    byte b2 = (byte) ($$h[i4] - 1);
                    byte b3 = b2;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, i5, c3, 1884845281, false, $$j(b2, b3, (byte) (b3 | 8)), new Class[]{Object.class});
                } else {
                    c2 = 1;
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i10 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i4] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[c2] = Integer.valueOf(i10);
                objArr4[i3] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int iMyPid = 2138 - (Process.myPid() >> 22);
                    int i11 = i3;
                    int iMakeMeasureSpec = 20 - View.MeasureSpec.makeMeasureSpec(i11, i11);
                    char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    byte b4 = (byte) ($$h[i4] - 1);
                    byte b5 = b4;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid, iMakeMeasureSpec, minimumFlingVelocity, -668933860, false, $$j(b4, b5, (byte) (b5 | 9)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i12 = cArr2[iIntValue2] * 32718;
                Object[] objArr5 = new Object[i4];
                objArr5[c2] = Integer.valueOf(cArr3[iIntValue]);
                objArr5[0] = Integer.valueOf(i12);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    int windowTouchSlop = 2040 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 20;
                    char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                    i2 = 2;
                    byte b10 = (byte) ($$h[2] - 1);
                    byte b11 = b10;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop, iIndexOf, tapTimeout, 1325999519, false, $$j(b10, b11, b11), new Class[]{cls, cls});
                } else {
                    i2 = 2;
                }
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr2[iIntValue2] = c4;
                int i13 = hVar.d;
                cArr4[i13] = (char) (((((long) (c4 ^ charArray3[i13])) ^ (q ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) t) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) p) ^ (-5063132714524906105L)))));
                hVar.d = i13 + 1;
                i4 = i2;
                charArray3 = charArray3;
                i3 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr4);
    }

    private static void z(int[] iArr, int i, Object[] objArr) throws Throwable {
        int i2;
        int length;
        int[] iArr2;
        int i3;
        n nVar = new n();
        char[] cArr = new char[4];
        int i4 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = l;
        char c = 17;
        Class cls = Integer.TYPE;
        int i5 = 0;
        if (iArr3 != null) {
            int i10 = $11 + 17;
            i2 = 451735595;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                length = iArr3.length;
                iArr2 = new int[length];
                i3 = 1;
            } else {
                length = iArr3.length;
                iArr2 = new int[length];
                i3 = 0;
            }
            while (i3 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr3[i3])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE == null) {
                        int size = View.MeasureSpec.getSize(i5) + 2217;
                        int i11 = 21 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                        char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                        byte b2 = (byte) ($$h[i4] - 1);
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(size, i11, modifierMetaStateMask, -1131886286, false, $$j(b2, b3, (byte) (b3 | 53)), new Class[]{cls});
                    }
                    iArr2[i3] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i3++;
                    $11 = ($10 + 65) % 128;
                    i4 = i4;
                    i5 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            iArr3 = iArr2;
        } else {
            c = 17;
            i2 = 451735595;
        }
        int i12 = i4;
        int length2 = iArr3.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = l;
        int i13 = 16;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i14 = 0;
            while (i14 < length3) {
                $11 = ($10 + 39) % 128;
                Object[] objArr3 = {Integer.valueOf(iArr5[i14])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    int i15 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2216;
                    int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 20;
                    char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> i13);
                    byte b4 = (byte) ($$h[i12] - 1);
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i15, windowTouchSlop, maxKeyCode, -1131886286, false, $$j(b4, b5, (byte) (b5 | 53)), new Class[]{cls});
                }
                iArr6[i14] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i14++;
                i13 = i13;
                cArr = cArr;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        int i16 = i13;
        char c2 = 0;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i17 = nVar.d;
            if (i17 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            int i18 = iArr[i17];
            char c3 = (char) (i18 >> 16);
            cArr3[c2] = c3;
            char c4 = (char) i18;
            cArr3[1] = c4;
            char c5 = (char) (iArr[i17 + 1] >> 16);
            cArr3[i12] = c5;
            char c10 = (char) iArr[i17 + 1];
            cArr3[3] = c10;
            nVar.e = (c3 << 16) + c4;
            nVar.b = (c5 << 16) + c10;
            n.a(iArr4);
            int i19 = 0;
            while (i19 < i16) {
                int i20 = nVar.e ^ iArr4[i19];
                nVar.e = i20;
                int iD = n.d(i20);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[i12] = nVar;
                objArr4[1] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 1199;
                    int i21 = 19 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
                    byte b10 = (byte) ($$h[i12] - 1);
                    byte b11 = b10;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, i21, cAxisFromString, -1545368315, false, $$j(b10, b11, (byte) (b11 | 55)), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i19++;
                i16 = 16;
            }
            int i22 = nVar.e;
            int i23 = nVar.b;
            nVar.e = i23;
            nVar.b = i22;
            i16 = 16;
            int i24 = i22 ^ iArr4[16];
            nVar.b = i24;
            int i25 = i23 ^ iArr4[c];
            nVar.e = i25;
            cArr3[0] = (char) (i25 >>> 16);
            cArr3[1] = (char) i25;
            cArr3[i12] = (char) (i24 >>> 16);
            cArr3[3] = (char) i24;
            n.a(iArr4);
            int i26 = nVar.d;
            cArr2[i26 * 2] = cArr3[0];
            cArr2[(i26 * 2) + 1] = cArr3[1];
            cArr2[(i26 * 2) + 2] = cArr3[i12];
            cArr2[(i26 * 2) + 3] = cArr3[3];
            Object[] objArr5 = new Object[i12];
            objArr5[1] = nVar;
            objArr5[0] = nVar;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                int iMyTid = (Process.myTid() >> 22) + 1199;
                int mode = 18 - View.MeasureSpec.getMode(0);
                char windowTouchSlop2 = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                i12 = 2;
                byte b12 = (byte) ($$h[2] - 1);
                byte b13 = b12;
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid, mode, windowTouchSlop2, -898472669, false, $$j(b12, b13, (byte) (b13 | 54)), new Class[]{Object.class, Object.class});
            } else {
                i12 = 2;
            }
            ((Method) objE4).invoke(null, objArr5);
            c2 = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.assaabloy.mobilekeys.api.ble.b.a.d.d] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.assaabloy.mobilekeys.api.ble.b.a.j] */
    @Override // com.assaabloy.mobilekeys.api.ble.b.a.e
    public final void a(@NotNull byte[] bArr) throws Throwable {
        ?? r1;
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        Object obj = this.f;
        if (obj instanceof Boolean) {
            int i = s + 97;
            r = i % 128;
            if (i % 2 != 0) {
                ((Boolean) obj).booleanValue();
                throw null;
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (!zBooleanValue) {
                Log4KeysLogger log4KeysLogger = o;
                Object[] objArr = new Object[1];
                y((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 802931826, "\u0000\u0000\u0000\u0000", "\udb60꺕\uef32쌱쌾쟦ᶏ몳ﭲ⒯۴\uf316㧙泧ኸ엶\ue39c⬿繣㊯\u0b9d覦砧ㅯ漘\u0005蜃勐叞ꇞ놆䥅坮쒤\uf66e艊鳋锲㗳\ua7cb㎢媠ꖑ嚌稁鐵㒩㡏䩎", (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), "躼\u243b\ufbd0댝", objArr);
                log4KeysLogger.warn(((String) objArr[0]).intern(), HexUtils.toHex(bArr));
                return;
            }
            int i2 = r + 121;
            s = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            r1 = (j) Boolean.valueOf(zBooleanValue);
        } else {
            if (obj == null) {
                Log4KeysLogger log4KeysLogger2 = o;
                Object[] objArr2 = new Object[1];
                y((ViewConfiguration.getMaximumFlingVelocity() >> 16) - 802931826, "\u0000\u0000\u0000\u0000", "\udb60꺕\uef32쌱쌾쟦ᶏ몳ﭲ⒯۴\uf316㧙泧ኸ엶\ue39c⬿繣㊯\u0b9d覦砧ㅯ漘\u0005蜃勐叞ꇞ놆䥅坮쒤\uf66e艊鳋锲㗳\ua7cb㎢媠ꖑ嚌稁鐵㒩㡏䩎", (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), "躼\u243b\ufbd0댝", objArr2);
                log4KeysLogger2.warn(((String) objArr2[0]).intern(), HexUtils.toHex(bArr));
                return;
            }
            r = (s + 5) % 128;
            r1 = obj;
        }
        if (!r1.a()) {
            int i3 = s + 1;
            r = i3 % 128;
            if (i3 % 2 != 0) {
                r1.c();
                throw null;
            }
            if (r1.c()) {
                int i4 = r + 109;
                s = i4 % 128;
                if (i4 % 2 == 0) {
                    Log4KeysLogger log4KeysLogger3 = o;
                    Object[] objArr3 = new Object[1];
                    z(new int[]{-2030923089, -241730292, 277385092, -468247206, 1372205238, 969426244, 2032307711, 22659538, -805883538, -1081054360, 2134253653, 696327662, 408897403, 124404125, -1994503577, 974196764, 1487409837, -1352276096, -1613025180, -258673395, 1896218138, 1577877639, -156663283, -48503385, -1156531816, -1885322637, 1578206953, -100563436, 1259159769, 295748641}, 103 >> KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr3);
                    log4KeysLogger3.warn(((String) objArr3[0]).intern(), HexUtils.toHex(bArr));
                    return;
                }
                Log4KeysLogger log4KeysLogger4 = o;
                Object[] objArr4 = new Object[1];
                z(new int[]{-2030923089, -241730292, 277385092, -468247206, 1372205238, 969426244, 2032307711, 22659538, -805883538, -1081054360, 2134253653, 696327662, 408897403, 124404125, -1994503577, 974196764, 1487409837, -1352276096, -1613025180, -258673395, 1896218138, 1577877639, -156663283, -48503385, -1156531816, -1885322637, 1578206953, -100563436, 1259159769, 295748641}, 60 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr4);
                log4KeysLogger4.warn(((String) objArr4[0]).intern(), HexUtils.toHex(bArr));
                return;
            }
            s = (r + 57) % 128;
            r1.e();
        }
        Log4KeysLogger log4KeysLogger5 = o;
        Object[] objArr5 = new Object[1];
        z(new int[]{-2030923089, -241730292, 277385092, -468247206, 1372205238, 969426244, 2032307711, 22659538, -805883538, -1081054360, 2134253653, 696327662, -1204800450, -1209134718, -909523036, 858110872, -785492004, 877125989, -361530887, -1313741861}, 39 - Color.red(0), objArr5);
        log4KeysLogger5.debug(((String) objArr5[0]).intern(), HexUtils.toHex(bArr));
        this.b.b(bArr);
        this.g.j();
        com.assaabloy.mobilekeys.api.ble.b.a.d.d.e eVarC = this.d.c(bArr);
        if (!eVarC.e()) {
            this.j.a(eVarC);
            Object[] objArr6 = new Object[1];
            y(1202343906 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), "\u0000\u0000\u0000\u0000", "ㄧ麝\ue895귏䤌ኹ귱肰\uf252ي鳲礇ꉙꐹ剸椬䴡\ue17c㾉臲\ud9c7袘졊", (char) ((Process.getThreadPriority(0) + 20) >> 6), "\ue3b4\uaa4fే곓", objArr6);
            log4KeysLogger5.debug(((String) objArr6[0]).intern(), Boolean.valueOf(this.j.e()));
            if (!this.j.e()) {
                this.g.c();
                return;
            } else {
                this.g.b();
                b(r1);
                return;
            }
        }
        Object[] objArr7 = new Object[1];
        y(1653469339 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), "\u0000\u0000\u0000\u0000", "⅛ꂫᅜ䞢\uf715翰Ⱙ홑껐⸢퍁ྜ輻籫풯쪆㪼⟭쀙컁\ue893ꮅ塒廊\ue209鷭䠭\ue8ea᧣뻩뛯ᑣ쫝", (char) Color.blue(0), "鮥跰坢韛", objArr7);
        log4KeysLogger5.debug(((String) objArr7[0]).intern());
        this.m = true;
        this.g.b();
        new a(eVarC.a()).b = this.a.getEotPayload();
        i();
        this.i = null;
        this.b.e(eVarC.a());
    }

    protected abstract void b(@NotNull com.assaabloy.mobilekeys.api.ble.b.a.d.d.e eVar);

    protected abstract void b(@NotNull j jVar, @NotNull byte[] bArr, @NotNull byte[] bArr2);

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d.c.d.b
    public final /* synthetic */ void c(com.assaabloy.mobilekeys.api.ble.b.a.d.c.c cVar, long j) throws Throwable {
        s = (r + 35) % 128;
        a(cVar, j);
        int i = s + 97;
        r = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.e
    public final void e(@NotNull com.assaabloy.mobilekeys.common.c.c.e eVar) {
        s = (r + 19) % 128;
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.k = eVar;
        j jVar = this.f;
        Intrinsics.checkNotNull(jVar);
        jVar.d(eVar);
        int i = r + 103;
        s = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @NotNull
    public final b f() {
        int i = r + 49;
        s = i % 128;
        int i2 = i % 2;
        b bVar = this.d;
        if (i2 == 0) {
            int i3 = 17 / 0;
        }
        return bVar;
    }

    protected abstract void g();

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.e
    public final boolean h() {
        int i = s;
        boolean z = this.m;
        int i2 = i + 49;
        r = i2 % 128;
        if (i2 % 2 == 0) {
            return z;
        }
        throw null;
    }

    protected abstract void i();

    @NotNull
    public final com.assaabloy.mobilekeys.api.ble.b.a.d.d.d l() {
        int i = s + 31;
        r = i % 128;
        if (i % 2 == 0) {
            return this.h;
        }
        throw null;
    }

    public final void m() {
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int i = (int) Runtime.getRuntime().totalMemory();
        int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
        b(new Random().nextInt(1048153547), startElapsedRealtime2, startElapsedRealtime, 622565030, -622565028, new Object[]{this}, i);
    }

    @NotNull
    public final com.assaabloy.mobilekeys.api.ble.b.a.d.c.d n() {
        int i = s + 39;
        r = i % 128;
        int i2 = i % 2;
        com.assaabloy.mobilekeys.api.ble.b.a.d.c.d dVar = this.g;
        if (i2 != 0) {
            int i3 = 46 / 0;
        }
        return dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x00ae, code lost:
    
        if (r4.d() == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x00b0, code lost:
    
        r13.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00b5, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00b6, code lost:
    
        r2 = r4.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00b9, code lost:
    
        if (r2 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00bb, code lost:
    
        r2 = r2.address();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00c0, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00c9, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, r13.address()) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00d1, code lost:
    
        if (r4.h.c() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d3, code lost:
    
        r13 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.o;
        r11 = new java.lang.Object[1];
        y(android.graphics.Color.alpha(0), "\u0000\u0000\u0000\u0000", "㜾\udc0a反䖎鞵᳨獹鱆葪膼ᦪ\uea12ᣚㇵ臅㚠㥝扣콜櫱\u19af騦㪐嬆\ueff2慟뽶ﯔᩙҁ㰞칖鰺뛡\u2d2f㎵䕯\udd0f", (char) android.text.TextUtils.indexOf(com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING, com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING, 0), "싰큣픤\ue1c0", r11);
        r13.debug(((java.lang.String) r11[0]).intern(), r4.i);
        r13 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.r + 67;
        com.assaabloy.mobilekeys.api.ble.b.a.d.d.s = r13 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0102, code lost:
    
        if ((r13 % 2) == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0106, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0107, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0108, code lost:
    
        r13 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.o;
        r1 = new java.lang.Object[1];
        z(new int[]{1750184320, -959566165, 185909053, 1921461521, 7918524, 310255846, -901351027, -925851222, -796729385, 74861627, -565344888, -471480149, 2136357111, -1136113180, 1302160693, 1344741048, 1897303044, 1325208952}, (android.graphics.PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (android.graphics.PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 34, r1);
        r13.warn(((java.lang.String) r1[0]).intern(), r4.i);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x012e, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0043, code lost:
    
        if (r4.j() == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x006e, code lost:
    
        if (r4.j() == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0070, code lost:
    
        r4.i = r13;
        r4.n = r4.a.shouldNegotiateMtu();
        r4.g.d(r4.c, r4, r4.a.getConnectionTimeout(), r4.a.getDisconnectionTimeout(), r4.a.getApduTimeout(), r4.a.getApduFragmentTimeout());
        r13 = r4.e.d();
        r4.f = r13;
        r4.g.d();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object b(java.lang.Object[] r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.b(java.lang.Object[]):java.lang.Object");
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.e
    public final boolean c() throws Throwable {
        Log4KeysLogger log4KeysLogger = o;
        Object[] objArr = new Object[1];
        z(new int[]{-2030923089, -241730292, -1373640089, -1515064936, -1456038250, -1407986757, 687573854, -598183529, 1467914779, -1890481581}, 21 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        if (this.h.d()) {
            return false;
        }
        int i = (r + 61) % 128;
        s = i;
        r = (i + 67) % 128;
        return true;
    }

    private static /* synthetic */ Object e(Object[] objArr) throws Throwable {
        d dVar = (d) objArr[0];
        j jVar = dVar.f;
        a aVar = new a((byte) 2);
        aVar.b = dVar.a.getEotPayload();
        if (aVar.a == 1) {
            s = (r + 67) % 128;
        }
        com.assaabloy.mobilekeys.api.ble.b.a.d.d.d dVar2 = dVar.h;
        Intrinsics.checkNotNullExpressionValue(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        dVar2.a(aVar, dVar.d);
        int i = r + 99;
        s = i % 128;
        if (i % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.e
    public final void d(int i) throws Throwable {
        int i2 = s;
        r = (i2 + 43) % 128;
        if (this.n) {
            int i3 = i2 + 57;
            r = i3 % 128;
            if (i3 % 2 == 0) {
                this.d.e(i);
            } else {
                this.d.e(i);
                throw null;
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.e
    public final void e() {
        int i = r + 75;
        s = i % 128;
        if (i % 2 != 0) {
            this.g.h();
            s = (r + 17) % 128;
        } else {
            this.g.h();
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.e
    public final void e(@NotNull byte[] bArr) throws Throwable {
        s = (r + 9) % 128;
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        this.h.b(bArr, this.d);
        int i = r + 17;
        s = i % 128;
        if (i % 2 == 0) {
            int i2 = 91 / 0;
        }
    }

    private final void b(j jVar) throws Throwable {
        byte[] bArrD = this.j.d();
        Log4KeysLogger log4KeysLogger = o;
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        y(ViewConfiguration.getEdgeSlop() >> 16, "\u0000\u0000\u0000\u0000", "循▊䱫\ue4cc\uaaca⠢쪞啓沿\uddb7\ue4f2\ue681칊\uf708ᾣ\u1ccd㼩Υ摿冠", (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), "瘪㮅鎃뺗", objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(HexUtils.toHex(bArrD));
        log4KeysLogger.debug(sb.toString());
        if (jVar.b()) {
            s = (r + 101) % 128;
            com.assaabloy.mobilekeys.common.c.c.e eVar = this.k;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                eVar = null;
            }
            Intrinsics.checkNotNullExpressionValue(bArrD, ResidentOffersDataFactory.EMPTY_STRING);
            eVar.c(bArrD);
            return;
        }
        Intrinsics.checkNotNullExpressionValue(bArrD, ResidentOffersDataFactory.EMPTY_STRING);
        byte[] bArrB = jVar.b(bArrD);
        if (jVar.c()) {
            s = (r + 119) % 128;
            b(jVar, bArrD, bArrB);
            s = (r + 105) % 128;
            return;
        }
        e(bArrB);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.e
    public final boolean e(@NotNull Device device) {
        Object[] objArr = {this, device};
        int id = (int) Thread.currentThread().getId();
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        return ((Boolean) b((int) Runtime.getRuntime().totalMemory(), new Random().nextInt(1292355808), id, -719038854, 719038854, objArr, startElapsedRealtime)).booleanValue();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.e
    @Nullable
    public final byte[] b() throws Throwable {
        Log4KeysLogger log4KeysLogger = o;
        Object[] objArr = new Object[1];
        y(953753808 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), "\u0000\u0000\u0000\u0000", "깺璖ᔚ괮雚ඹ膝鼭ꫜ⪮쬯瑈䓧ˌ歠鰶\ue4ab孷齟", (char) (45895 - Color.alpha(0)), "킇\ud920䜸Ꮃ", objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        if (c()) {
            boolean zC = this.h.c();
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.e eVarB = this.h.b();
            b(eVarB);
            if (zC) {
                j jVar = this.f;
                if (jVar != null) {
                    int i = r + 39;
                    s = i % 128;
                    if (i % 2 != 0) {
                        if (!jVar.b()) {
                            r = (s + 125) % 128;
                            this.g.e();
                        }
                    } else {
                        jVar.b();
                        throw null;
                    }
                } else {
                    r = (s + 19) % 128;
                }
            }
            byte[] bArrB = eVarB.b();
            this.b.d(bArrB);
            return bArrB;
        }
        Object[] objArr2 = new Object[1];
        y(MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1, "\u0000\u0000\u0000\u0000", "枠൬Ꙥ梅諒閺ꌗ兼迥禩䴕뢹Ᏸ鮡\ue809ࡓ／恆瑭돡ꏐ䘆⿷䐝\udba1䡁슓죣\ue0e7̎什헨퓡纟겳痪㘐薸慑\uf4e8\udba4耫杤璴\ud907ﴶ", (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "䟈\ued6a\udd2f뢤", objArr2);
        log4KeysLogger.warn(((String) objArr2[0]).intern());
        return null;
    }

    private void a(@NotNull com.assaabloy.mobilekeys.api.ble.b.a.d.c.c cVar, long j) throws Throwable {
        s = (r + 57) % 128;
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = o;
        Object[] objArr = new Object[1];
        y(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1691463766, "\u0000\u0000\u0000\u0000", "ྈǕ㸬退㎔ቇ\ue2b4彿슳\ufadfꔴЈ瑺㛠楺Ṱ␆釙䁫ຶ촨\ue55f돘륧\uf3c2帺\ue42f\uf1a3뺙꺦摛\uddce\uef10릹栴稅\uef72ࡧ䄄綫彂⟥뀖䎯䔐", (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 52035), "喦톰䍤࣋", objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), cVar.c, Long.valueOf(j));
        this.g.g();
        g();
        this.b.d(cVar);
        j jVar = this.f;
        if (jVar != null) {
            jVar.close();
            r = (s + 9) % 128;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.e
    public final void a() {
        int iNextInt = new Random().nextInt(1743403233);
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int iMyPid = Process.myPid();
        b((int) Process.getStartUptimeMillis(), iMyPid, iNextInt, 1566001055, -1566001054, new Object[]{this}, iUptimeMillis);
    }
}
