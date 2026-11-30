package com.assaabloy.mobilekeys.api.internal.q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.recyclerview.widget.RecyclerView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.util.encoders.Base64;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class d implements g {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static long e;
    private static char[] f;
    private static boolean g;
    private static char[] h;
    private static boolean i;
    private static int j;
    private static int n;
    private static int o;

    @NotNull
    private String a;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.statistics.h b;

    @NotNull
    private final SharedPreferences c;

    @NotNull
    private final Log4KeysLogger d;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(byte r6, byte r7, byte r8) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 1
            int r7 = 122 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.d.$$c
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r1 = new byte[r6]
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
            if (r5 != r6) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            r3 = r0[r8]
        L24:
            int r8 = r8 + 1
            int r7 = r7 + r3
            r3 = r5
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.d.$$g(byte, byte, byte):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        n = 0;
        o = 1;
        c();
        e = 1636206974780100580L;
        f = new char[]{10724, 10733, 10720, 10705, 10710, 10725, 10743, 10709, 10728, 10732, 10726, 10708, 10711, 10707, 10624, 10706, 10643, 10727, 10712, 10635, 10738, 10742, 10637, 10730, 10657, 10731, 10729, 10630, 10734, 10628, 10714, 10638};
        j = 359802945;
        g = true;
        i = true;
    }

    public d(@NotNull SharedPreferences sharedPreferences, @NotNull com.assaabloy.mobilekeys.api.internal.statistics.h hVar) throws Throwable {
        Intrinsics.checkNotNullParameter(sharedPreferences, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.c = sharedPreferences;
        this.b = hVar;
        try {
            Object[] objArr = {d.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.d = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getFadingEdgeLength() >> 16) + 704, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 41, (char) (4770 - ExpandableListView.getPackedPositionGroup(0L)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            this.a = ResidentOffersDataFactory.EMPTY_STRING;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private final boolean c(byte[][] bArr, String str, SharedPreferences sharedPreferences, com.assaabloy.mobilekeys.api.internal.statistics.h hVar) throws Throwable {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Object[] objArr = new Object[1];
        k("롗\uefbdភ뿻\ue7d6༱뜜\udf06ݼ꽑횰纣ꛣ컳", 22502 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr);
        editorEdit.putString(((String) objArr[0]).intern(), com.assaabloy.mobilekeys.api.internal.util.b.b(bArr));
        Object[] objArr2 = new Object[1];
        l(null, 127 - ExpandableListView.getPackedPositionType(0L), null, "\u008b\u008e\u009e\u008a\u008c\u0085\u009d\u008b\u0081\u009b\u009c\u008a\u0081\u0088\u0085\u0093\u0096\u0081\u0082\u0089\u009a", objArr2);
        editorEdit.putString(((String) objArr2[0]).intern(), str);
        boolean zCommit = editorEdit.commit();
        int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
        Log4KeysLogger log4KeysLogger = this.d;
        Object[] objArr3 = new Object[1];
        k("롡틙浙蟥ቬ것윋冏\uec3dۤ釶ⱐ䛎텪毾蘂႕ꬉ얿偦\ueb53\u05c9遃⫿䕺\udf8d樐蒚Ἰꦥ쒍异\ue9eaѡ黦⤅", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 27277, objArr3);
        log4KeysLogger.debug(((String) objArr3[0]).intern(), Integer.valueOf(iElapsedRealtime));
        hVar.c(new com.assaabloy.mobilekeys.api.internal.statistics.u(iElapsedRealtime, iElapsedRealtime));
        int i2 = n + 55;
        o = i2 % 128;
        if (i2 % 2 != 0) {
            return zCommit;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{2, 1, -97, -52};
        $$b = 27;
    }

    static void init$1() {
        $$d = new byte[]{26, 41, 81, SeosApduFactory.INS_RESPONSE, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 62, 8, 9, -12, 16, -1, -10, 14, -59, 72, 4, -16, 22, -8, 13, 4, -8, -3, 19, -66, 54, 10, -65, 66};
        $$e = 16;
    }

    static void init$2() {
        $$c = new byte[]{78, -25, 50, -74};
        $$f = 82;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0127  */
    /* JADX WARN: Code duplicated, block: B:34:0x0128  */
    private static void k(String str, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        $10 = ($11 + 41) % 128;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i2;
        int length = charArray.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        while (true) {
            int i4 = jVar.d;
            if (i4 >= charArray.length) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(charArray[i4]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    byte b = (byte) 0;
                    i3 = -1500649909;
                    byte b2 = b;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1236, 19 - (ViewConfiguration.getEdgeSlop() >> 16), (char) View.MeasureSpec.getMode(0), 699471353, false, $$g(b, b2, b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i3 = -1500649909;
                }
                jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (e ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19, (char) (View.MeasureSpec.getMode(0) + 8784), 15327058, false, $$g(b3, (byte) (b3 | 57), b3), new Class[]{Object.class, Object.class});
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
        char[] cArr = new char[length];
        jVar.d = 0;
        while (true) {
            int i5 = jVar.d;
            if (i5 >= charArray.length) {
                String str2 = new String(cArr);
                $10 = ($11 + 37) % 128;
                objArr[0] = str2;
                return;
            } else {
                cArr[i5] = (char) jArr[i5];
                Object[] objArr4 = {jVar, jVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE3 == null) {
                    byte b4 = (byte) 0;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(976 - Color.blue(0), 19 - Color.red(0), (char) (AndroidCharacter.getMirror('0') + 8736), 15327058, false, $$g(b4, (byte) (b4 | 57), b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        }
    }

    private static void l(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        char[] cArr;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            $10 = ($11 + 29) % 128;
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr2 = f;
        Class cls = Integer.TYPE;
        long j2 = 0;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i3 = 0;
            while (i3 < length) {
                $11 = ($10 + 15) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i3])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionGroup(j2) + 282, 46 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr3[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i3++;
                    j2 = j2;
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
        long j3 = j2;
        Object[] objArr3 = {Integer.valueOf(j)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b = (byte) 0;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1679, (SystemClock.uptimeMillis() > j3 ? 1 : (SystemClock.uptimeMillis() == j3 ? 0 : -1)) + 19, (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 8384), 716742762, false, $$g(b, (byte) (b | 19), b), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (i) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr4 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i4 = iVar.a;
                int i5 = iVar.d;
                if (i4 >= i5) {
                    String str4 = new String(cArr4);
                    $11 = ($10 + 91) % 128;
                    objArr[0] = str4;
                    return;
                } else {
                    cArr4[i4] = (char) (cArr2[bArr[(i5 - 1) - i4] + i2] - iIntValue);
                    Object[] objArr4 = {iVar, iVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(View.getDefaultSize(0, 0) + 236, (ViewConfiguration.getJumpTapTimeout() >> 16) + 46, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
            }
        } else if (g) {
            int i10 = $11 + 109;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                int length3 = charArray.length;
                iVar.d = length3;
                cArr = new char[length3];
                iVar.a = 1;
            } else {
                int length4 = charArray.length;
                iVar.d = length4;
                cArr = new char[length4];
                iVar.a = 0;
            }
            while (true) {
                int i11 = iVar.a;
                int i12 = iVar.d;
                if (i11 >= i12) {
                    objArr[0] = new String(cArr);
                    return;
                }
                $10 = ($11 + 69) % 128;
                cArr[i11] = (char) (cArr2[charArray[(i12 - 1) - i11] - i2] - iIntValue);
                Object[] objArr5 = {iVar, iVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.normalizeMetaState(0) + 236, 46 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (41138 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        } else {
            int length5 = iArr.length;
            iVar.d = length5;
            char[] cArr5 = new char[length5];
            iVar.a = 0;
            while (true) {
                int i13 = iVar.a;
                int i14 = iVar.d;
                if (i13 >= i14) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i13] = (char) (cArr2[iArr[(i14 - 1) - i13] - i2] - iIntValue);
                    iVar.a = i13 + 1;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void m(byte r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 4
            int r8 = 1 - r8
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.d.$$a
            int r7 = r7 + 4
            int r6 = 105 - r6
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r8
            r4 = r2
            goto L26
        L12:
            r3 = r2
        L13:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L22:
            int r7 = r7 + 1
            r3 = r0[r7]
        L26:
            int r6 = r6 + r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.d.m(byte, short, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void p(int r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 52
            int r0 = 53 - r8
            int r6 = 100 - r6
            int r7 = r7 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.q.d.$$d
            byte[] r0 = new byte[r0]
            int r8 = 52 - r8
            r2 = 0
            if (r1 != 0) goto L16
            r6 = r8
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2f
        L16:
            r3 = r2
        L17:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L26:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r1
            r1 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2f:
            int r6 = r6 + r7
            int r6 = r6 + (-3)
            r7 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.d.p(int, byte, short, java.lang.Object[]):void");
    }

    private static void q(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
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
        int i10 = iArr[2];
        int i11 = iArr[3];
        char[] cArr = h;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i12 = 0;
            while (i12 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b = (byte) 0;
                        byte b2 = (byte) (b + 2);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i3, i3) + 1934, 20 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i3, i3), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), -1365535612, false, $$g(b, b2, (byte) (b2 - 2)), new Class[]{cls});
                    }
                    cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i12++;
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
            cArr = cArr2;
        }
        byte[] bArr2 = bArr;
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr2 != null) {
            char[] cArr4 = new char[i5];
            sVar.e = 0;
            char c = 0;
            while (true) {
                int i13 = sVar.e;
                if (i13 >= i5) {
                    break;
                }
                if (bArr2[i13] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        int longPressTimeout = 1659 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        int trimmedLength = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                        char mode = (char) View.MeasureSpec.getMode(0);
                        byte length2 = (byte) $$c.length;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, trimmedLength, mode, 1956421081, false, $$g((byte) 0, length2, (byte) (length2 - 4)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 + 5);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1621 - Color.red(0), 18 - View.getDefaultSize(0, 0), (char) (ViewConfiguration.getJumpTapTimeout() >> 16), -1206098790, false, $$g(b3, b4, (byte) (b4 - 5)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 421, 56 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (KeyEvent.getMaxKeyCode() >> 16), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i11 > 0) {
            char[] cArr5 = new char[i5];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i14 = i5 - i11;
            System.arraycopy(cArr5, 0, cArr3, i14, i11);
            System.arraycopy(cArr5, i11, cArr3, 0, i14);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            sVar.e = i2;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i5) {
                    break;
                }
                cArr6[i15] = cArr3[(i5 - i15) - 1];
                sVar.e = i15 + 1;
            }
            cArr3 = cArr6;
        }
        if (i10 > 0) {
            sVar.e = 0;
            while (true) {
                int i16 = sVar.e;
                if (i16 >= i5) {
                    break;
                }
                cArr3[i16] = (char) (cArr3[i16] - iArr[2]);
                sVar.e = i16 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    public final boolean a(@NotNull byte[][] bArr) throws Throwable {
        boolean z;
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        Iterable iterableAsIterable = ArraysKt.asIterable(bArr);
        SHA256Digest sHA256Digest = new SHA256Digest();
        Iterator it = iterableAsIterable.iterator();
        o = (n + 43) % 128;
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            byte[] bArr2 = (byte[]) it.next();
            sHA256Digest.update(bArr2, 0, bArr2.length);
        }
        byte[] bArr3 = new byte[sHA256Digest.getDigestSize()];
        sHA256Digest.doFinal(bArr3, 0);
        String base64String = Base64.toBase64String(bArr3);
        Intrinsics.checkNotNullExpressionValue(base64String, ResidentOffersDataFactory.EMPTY_STRING);
        if (!Intrinsics.areEqual(this.a, base64String)) {
            int i2 = n + 71;
            o = i2 % 128;
            if (i2 % 2 == 0) {
                c(bArr, base64String, this.c, this.b);
                Log4KeysLogger log4KeysLogger = this.d;
                Object[] objArr = new Object[1];
                l(null, 85 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), null, "\u0086\u0081\u0088\u0083\u0086\u0084\u008c\u0099\u008a\u0081\u0088\u0085\u0093\u0085\u0099\u0081\u0082\u0089\u0094", objArr);
                log4KeysLogger.debug(((String) objArr[0]).intern());
                this.a = base64String;
            } else {
                c(bArr, base64String, this.c, this.b);
                Log4KeysLogger log4KeysLogger2 = this.d;
                Object[] objArr2 = new Object[1];
                l(null, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 126, null, "\u0086\u0081\u0088\u0083\u0086\u0084\u008c\u0099\u008a\u0081\u0088\u0085\u0093\u0085\u0099\u0081\u0082\u0089\u0094", objArr2);
                log4KeysLogger2.debug(((String) objArr2[0]).intern());
                this.a = base64String;
                z = true;
            }
            o = (n + 55) % 128;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0916  */
    /* JADX WARN: Code duplicated, block: B:103:0x0927  */
    /* JADX WARN: Code duplicated, block: B:108:0x098a  */
    /* JADX WARN: Code duplicated, block: B:115:0x09e9  */
    /* JADX WARN: Code duplicated, block: B:117:0x0a62  */
    /* JADX WARN: Code duplicated, block: B:119:0x0a6a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0b26  */
    /* JADX WARN: Code duplicated, block: B:124:0x0be1  */
    /* JADX WARN: Code duplicated, block: B:127:0x0beb  */
    /* JADX WARN: Code duplicated, block: B:129:0x0c92  */
    /* JADX WARN: Code duplicated, block: B:131:0x0c98  */
    /* JADX WARN: Code duplicated, block: B:133:0x0ca2  */
    /* JADX WARN: Code duplicated, block: B:137:0x0cc0  */
    /* JADX WARN: Code duplicated, block: B:44:0x0347  */
    /* JADX WARN: Code duplicated, block: B:46:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:49:0x040d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0501  */
    /* JADX WARN: Code duplicated, block: B:64:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:69:0x0606  */
    /* JADX WARN: Code duplicated, block: B:70:0x064a  */
    /* JADX WARN: Code duplicated, block: B:74:0x065f  */
    /* JADX WARN: Code duplicated, block: B:76:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:85:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x0831  */
    /* JADX WARN: Code duplicated, block: B:89:0x0835  */
    /* JADX WARN: Code duplicated, block: B:91:0x0843  */
    /* JADX WARN: Code duplicated, block: B:94:0x084d  */
    /* JADX WARN: Code duplicated, block: B:95:0x084f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0855  */
    @Override // com.assaabloy.mobilekeys.api.internal.q.g
    @NotNull
    public final f b() throws Throwable {
        int i2;
        int i3;
        Object[] objArr;
        Object[] objArr2;
        Object objE;
        long j2;
        Object[] objArr3;
        Object objE2;
        Object objE3;
        int i4;
        int i5;
        int i10;
        Object[] objArr4;
        Object objE4;
        long j3;
        Context applicationContext;
        Object[] objArr5;
        Object[] objArr6;
        Object objE5;
        Object objE6;
        int i11;
        int i12;
        int i13;
        Object[] objArr7;
        int i14;
        String strE;
        String string;
        int i15;
        Object[] objArr8 = new Object[1];
        k("롐汚ၟ쑌\ue84a鱁䁋琼ᡶ챯\uf02dꑕ䡴簃\u2003퐟\uf80c갧倇Ё⠶\udc33", Color.rgb(0, 0, 0) + 16831493, objArr8);
        String strIntern = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        l(null, 127 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), null, "\u0081\u008a\u0089\u0088\u0082\u0083\u0081\u0087\u0086\u0081\u0085\u0084\u0083\u0082\u0081", objArr9);
        String strIntern2 = ((String) objArr9[0]).intern();
        Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE7 == null) {
            int defaultSize = 1105 - View.getDefaultSize(0, 0);
            int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 18;
            char packedPositionChild = (char) (3185 - ExpandableListView.getPackedPositionChild(0L));
            byte b = (byte) ($$b & 44);
            byte b2 = (byte) (-$$a[1]);
            Object[] objArr10 = new Object[1];
            m(b, b2, (byte) (b2 + 1), objArr10);
            objE7 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize, touchSlop, packedPositionChild, -335408735, false, (String) objArr10[0], null);
        }
        long j4 = ((Field) objE7).getLong(null);
        char c = 5;
        if (j4 == -1 || j4 + 2010 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            i2 = 3;
            i3 = 2;
            Object[] objArr11 = new Object[1];
            k("롐鷴\uf303쥂⻲Џ婗뾲锈\ueb42샯♆籴函뜟赝\ue2f7㠃ṃ珹䤹꽞蓱\uda09じᗦ", 9691 - AndroidCharacter.getMirror('0'), objArr11);
            Class<?> cls = Class.forName(((String) objArr11[0]).intern());
            Object[] objArr12 = new Object[1];
            l(null, 127 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr12);
            Context applicationContext2 = (Context) cls.getMethod(((String) objArr12[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                int i16 = n + 23;
                o = i16 % 128;
                if (i16 % 2 == 0) {
                    throw null;
                }
                applicationContext2 = ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext();
            }
            Object[] objArr13 = new Object[1];
            k("롛롍롽렇롫료룾뢔뢾뤚륀륷뤞뤼맂맯", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 28, objArr13);
            Class<?> cls2 = Class.forName(((String) objArr13[0]).intern());
            Object[] objArr14 = new Object[1];
            k("롘荸츎\u09d8哱龹\udb4b♳愑곅\uf780㊶繮뤗萣쿷", 15149 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr14);
            int iIntValue = ((Integer) cls2.getMethod(((String) objArr14[0]).intern(), Object.class).invoke(null, this)).intValue();
            o = (n + 27) % 128;
            try {
                Object[] objArr15 = {applicationContext2, Integer.valueOf(iIntValue), 0, 894257259};
                Object[] objArr16 = new Object[1];
                k("롒繍㑺\uea26ꀜ昝ᰰ틕裈仸ӣ㪏\uf0ac뛨浈⍉\ud96e鼁啉ହ섮蟝뷶珷⦊\uefc4ꖌ展ቊ졥蹄䐚稷〮\uf6de곆拸ᣝ\ude80钦䪠Ŋ읛﵅댍椃⼸\ue539鯕函៵", 50707 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr16);
                Class<?> cls3 = Class.forName(((String) objArr16[0]).intern());
                byte[] bArr = $$d;
                byte b3 = bArr[5];
                Object[] objArr17 = new Object[1];
                p((byte) (b3 - 1), bArr[37], b3, objArr17);
                String str = (String) objArr17[0];
                Object[] objArr18 = new Object[1];
                q(new int[]{0, 23, 160, 12}, false, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", objArr18);
                Class<?> cls4 = Class.forName((String) objArr18[0]);
                Class cls5 = Integer.TYPE;
                objArr = (Object[]) cls3.getMethod(str, cls4, cls5, cls5, cls5).invoke(null, objArr15);
                if (applicationContext2 != null) {
                    Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE8 == null) {
                        int maxKeyCode = 1105 - (KeyEvent.getMaxKeyCode() >> 16);
                        int deadChar = 18 - KeyEvent.getDeadChar(0, 0);
                        char cRed = (char) (3186 - Color.red(0));
                        byte b4 = (byte) (-$$a[1]);
                        Object[] objArr19 = new Object[1];
                        m((byte) 5, b4, (byte) (b4 + 1), objArr19);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, deadChar, cRed, -319531486, false, (String) objArr19[0], null);
                    }
                    ((Field) objE8).set(null, objArr);
                    try {
                        Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE9 == null) {
                            int touchSlop2 = 1105 - (ViewConfiguration.getTouchSlop() >> 8);
                            int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                            char minimumFlingVelocity = (char) (3186 - (ViewConfiguration.getMinimumFlingVelocity() >> 16));
                            byte b5 = (byte) ($$b & 44);
                            byte b10 = (byte) (-$$a[1]);
                            Object[] objArr20 = new Object[1];
                            m(b5, b10, (byte) (b10 + 1), objArr20);
                            objE9 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop2, iIndexOf, minimumFlingVelocity, -335408735, false, (String) objArr20[0], null);
                        }
                        ((Field) objE9).set(null, lValueOf);
                    } catch (Exception unused) {
                        throw new RuntimeException();
                    }
                }
                if (((int[]) objArr[0])[0] == ((int[]) objArr[1])[0]) {
                    throw null;
                }
                objArr2 = new Object[4];
                objArr2[0] = new int[]{i};
                objArr2[1] = new int[]{i};
                objArr2[i2] = new int[1];
                int i17 = ((int[]) objArr[i2])[0];
                int i18 = ((int[]) objArr[0])[0];
                int i19 = ((int[]) objArr[1])[0];
                objArr2[i3] = (String) objArr[i3];
                int iIdentityHashCode = System.identityHashCode(this);
                int i20 = ~iIdentityHashCode;
                int i21 = i17 + (-570498273) + (((~((-207622150) | i20)) | (~((-9569921) | iIdentityHashCode)) | (~((-302899227) | iIdentityHashCode))) * 765) + (((~((-217192070) | i20)) | 207622149) * 1530) + (((~(iIdentityHashCode | (-217192070))) | (~(i20 | (-302899227)))) * 765);
                int i22 = (i21 << 13) ^ i21;
                int i23 = i22 ^ (i22 >>> 17);
                ((int[]) objArr2[i2])[0] = i23 ^ (i23 << 5);
                objE = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE == null) {
                    int modifierMetaStateMask = 1104 - ((byte) KeyEvent.getModifierMetaStateMask());
                    int doubleTapTimeout = 18 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    char maximumDrawingCacheSize = (char) (3186 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24));
                    byte b11 = (byte) ($$b >>> 2);
                    byte b12 = (byte) (-$$a[1]);
                    Object[] objArr21 = new Object[1];
                    m(b11, b12, (byte) (b12 + 1), objArr21);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, doubleTapTimeout, maximumDrawingCacheSize, -320442717, false, (String) objArr21[0], null);
                }
                j2 = ((Field) objE).getLong(null);
                if (j2 != -1) {
                    i15 = o + 95;
                    n = i15 % 128;
                    if (i15 % 2 != 0 ? j2 + 1917 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j2 / 1917 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, new Object[1])).longValue()) {
                        Object[] objArr22 = new Object[1];
                        k("롛롍롽렇롫료룾뢔뢾뤚륀륷뤞뤼맂맯", View.resolveSizeAndState(0, 0, 0) + 29, objArr22);
                        Class<?> cls6 = Class.forName(((String) objArr22[0]).intern());
                        Object[] objArr23 = new Object[1];
                        k("롘荸츎\u09d8哱龹\udb4b♳愑곅\uf780㊶繮뤗萣쿷", 15148 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr23);
                        int iIntValue2 = ((Integer) cls6.getMethod(((String) objArr23[0]).intern(), Object.class).invoke(null, this)).intValue();
                        Object[] objArr24 = new Object[i3];
                        objArr24[1] = 644513886;
                        objArr24[0] = Integer.valueOf(iIntValue2);
                        byte[] bArr2 = $$d;
                        byte b13 = bArr2[c];
                        byte b14 = bArr2[37];
                        Object[] objArr25 = new Object[1];
                        p(b13, b14, (byte) (b14 + 1), objArr25);
                        Class<?> cls7 = Class.forName((String) objArr25[0]);
                        byte b15 = bArr2[c];
                        Object[] objArr26 = new Object[1];
                        p((byte) (b15 - 1), bArr2[37], b15, objArr26);
                        String str2 = (String) objArr26[0];
                        Class cls8 = Integer.TYPE;
                        objArr3 = (Object[]) cls7.getMethod(str2, cls8, cls8).invoke(null, objArr24);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                        if (objE2 == null) {
                            int i24 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                            int iArgb = Color.argb(0, 0, 0, 0) + 18;
                            char c2 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 3187);
                            byte b16 = $$a[1];
                            byte b17 = (byte) (b16 - 1);
                            byte b18 = (byte) (-b16);
                            Object[] objArr27 = new Object[1];
                            m(b17, b18, (byte) (b18 + 1), objArr27);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i24, iArgb, c2, -323822119, false, (String) objArr27[0], null);
                        }
                        ((Field) objE2).set(null, objArr3);
                        try {
                            Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                            if (objE3 == null) {
                                int minimumFlingVelocity2 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1105;
                                int iNormalizeMetaState = 18 - KeyEvent.normalizeMetaState(0);
                                char doubleTapTimeout2 = (char) (3186 - (ViewConfiguration.getDoubleTapTimeout() >> 16));
                                byte b19 = (byte) ($$b >>> 2);
                                byte b20 = (byte) (-$$a[1]);
                                i4 = 0;
                                Object[] objArr28 = new Object[1];
                                m(b19, b20, (byte) (b20 + 1), objArr28);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity2, iNormalizeMetaState, doubleTapTimeout2, -320442717, false, (String) objArr28[0], null);
                            } else {
                                i4 = 0;
                            }
                            ((Field) objE3).set(null, lValueOf2);
                        } catch (Exception unused2) {
                            throw new RuntimeException();
                        }
                    } else {
                        Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                        if (objE10 == null) {
                            int i25 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1104;
                            int i26 = 19 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                            char c3 = (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 3185);
                            byte b21 = $$a[1];
                            byte b22 = (byte) (b21 - 1);
                            byte b23 = (byte) (-b21);
                            Object[] objArr29 = new Object[1];
                            m(b22, b23, (byte) (b23 + 1), objArr29);
                            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i25, i26, c3, -323822119, false, (String) objArr29[0], null);
                        }
                        Object[] objArr30 = (Object[]) ((Field) objE10).get(null);
                        objArr3 = new Object[4];
                        objArr3[0] = new int[]{i};
                        objArr3[1] = new int[]{i};
                        objArr3[i2] = new int[1];
                        int i27 = ((int[]) objArr30[0])[0];
                        int i28 = ((int[]) objArr30[1])[0];
                        objArr3[i3] = (String) objArr30[i3];
                        int iIdentityHashCode2 = System.identityHashCode(this);
                        int i29 = (((~(iIdentityHashCode2 | 642818067)) | 84895377) * 56) + 1264124708 + (((~((~iIdentityHashCode2) | 84895377)) | 642818067) * 56) + 644513886;
                        int i30 = (i29 << 13) ^ i29;
                        int i31 = i30 ^ (i30 >>> 17);
                        ((int[]) objArr3[i2])[0] = i31 ^ (i31 << 5);
                        n = (o + 39) % 128;
                        i4 = 0;
                    }
                } else {
                    Object[] objArr210 = new Object[1];
                    k("롛롍롽렇롫료룾뢔뢾뤚륀륷뤞뤼맂맯", View.resolveSizeAndState(0, 0, 0) + 29, objArr210);
                    Class<?> cls9 = Class.forName(((String) objArr210[0]).intern());
                    Object[] objArr211 = new Object[1];
                    k("롘荸츎\u09d8哱龹\udb4b♳愑곅\uf780㊶繮뤗萣쿷", 15148 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr211);
                    int iIntValue3 = ((Integer) cls9.getMethod(((String) objArr211[0]).intern(), Object.class).invoke(null, this)).intValue();
                    Object[] objArr212 = new Object[i3];
                    objArr212[1] = 644513886;
                    objArr212[0] = Integer.valueOf(iIntValue3);
                    byte[] bArr3 = $$d;
                    byte b110 = bArr3[c];
                    byte b111 = bArr3[37];
                    Object[] objArr213 = new Object[1];
                    p(b110, b111, (byte) (b111 + 1), objArr213);
                    Class<?> cls10 = Class.forName((String) objArr213[0]);
                    byte b112 = bArr3[c];
                    Object[] objArr214 = new Object[1];
                    p((byte) (b112 - 1), bArr3[37], b112, objArr214);
                    String str3 = (String) objArr214[0];
                    Class cls11 = Integer.TYPE;
                    objArr3 = (Object[]) cls10.getMethod(str3, cls11, cls11).invoke(null, objArr212);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE2 == null) {
                        int i210 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                        int iArgb2 = Color.argb(0, 0, 0, 0) + 18;
                        char c4 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 3187);
                        byte b113 = $$a[1];
                        byte b114 = (byte) (b113 - 1);
                        byte b115 = (byte) (-b113);
                        Object[] objArr215 = new Object[1];
                        m(b114, b115, (byte) (b115 + 1), objArr215);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i210, iArgb2, c4, -323822119, false, (String) objArr215[0], null);
                    }
                    ((Field) objE2).set(null, objArr3);
                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE3 == null) {
                        int minimumFlingVelocity3 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1105;
                        int iNormalizeMetaState2 = 18 - KeyEvent.normalizeMetaState(0);
                        char doubleTapTimeout3 = (char) (3186 - (ViewConfiguration.getDoubleTapTimeout() >> 16));
                        byte b116 = (byte) ($$b >>> 2);
                        byte b24 = (byte) (-$$a[1]);
                        i4 = 0;
                        Object[] objArr216 = new Object[1];
                        m(b116, b24, (byte) (b24 + 1), objArr216);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity3, iNormalizeMetaState2, doubleTapTimeout3, -320442717, false, (String) objArr216[0], null);
                    } else {
                        i4 = 0;
                    }
                    ((Field) objE3).set(null, lValueOf3);
                }
                i5 = ((int[]) objArr3[1])[i4];
                i10 = ((int[]) objArr3[i4])[i4];
                if (i10 == i5) {
                    new ArrayList().add((String) objArr3[2]);
                    throw new RuntimeException(String.valueOf(i10));
                }
                n = (o + 61) % 128;
                objArr4 = new Object[4];
                int[] iArr = new int[1];
                objArr4[i4] = iArr;
                int[] iArr2 = new int[1];
                objArr4[1] = iArr2;
                objArr4[i2] = new int[1];
                int i32 = ((int[]) objArr3[i2])[i4];
                int i33 = ((int[]) objArr3[i4])[i4];
                int i34 = ((int[]) objArr3[1])[i4];
                String str4 = (String) objArr3[2];
                iArr[i4] = i33;
                iArr2[i4] = i34;
                objArr4[2] = str4;
                int iIdentityHashCode3 = System.identityHashCode(this);
                int i35 = ~iIdentityHashCode3;
                int i36 = i32 + (-335160338) + ((iIdentityHashCode3 | 1038232913) * (-859)) + (((~(iIdentityHashCode3 | (-761268562))) | (~(1038232913 | i35))) * 859) + (((~(310519468 | i35)) | (-1071788030)) * 859);
                int i37 = (i36 << 13) ^ i36;
                int i38 = i37 ^ (i37 >>> 17);
                ((int[]) objArr4[i2])[i4] = i38 ^ (i38 << 5);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                if (objE4 == null) {
                    int touchSlop3 = (ViewConfiguration.getTouchSlop() >> 8) + 1105;
                    int i39 = 19 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                    char c5 = (char) (3186 - (ExpandableListView.getPackedPositionForGroup(i4) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i4) == 0L ? 0 : -1)));
                    byte b25 = (byte) (-$$a[1]);
                    Object[] objArr31 = new Object[1];
                    m((byte) 7, b25, (byte) (b25 + 1), objArr31);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop3, i39, c5, -334464736, false, (String) objArr31[i4], null);
                }
                j3 = ((Field) objE4).getLong(null);
                if (j3 != -1 || j3 + 1854 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    int i40 = i4;
                    Object[] objArr32 = new Object[1];
                    k("롐鷴\uf303쥂⻲Џ婗뾲锈\ueb42샯♆籴函뜟赝\ue2f7㠃ṃ珹䤹꽞蓱\uda09じᗦ", 9643 - Color.argb(i40, i40, i40, i40), objArr32);
                    Class<?> cls12 = Class.forName(((String) objArr32[i40]).intern());
                    Object[] objArr33 = new Object[1];
                    l(null, (TypedValue.complexToFraction(i40, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i40, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + SignalFilter.MAX_RSSI, null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr33);
                    applicationContext = (Context) cls12.getMethod(((String) objArr33[i40]).intern(), null).invoke(null, null);
                    if (applicationContext != null) {
                        if (applicationContext instanceof ContextWrapper) {
                            i11 = n + 85;
                            o = i11 % 128;
                            if (i11 % 2 == 0) {
                                ((ContextWrapper) applicationContext).getBaseContext();
                                throw null;
                            }
                            if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                                applicationContext = applicationContext.getApplicationContext();
                            } else {
                                applicationContext = null;
                            }
                        } else {
                            applicationContext = applicationContext.getApplicationContext();
                        }
                    }
                    Object[] objArr34 = new Object[1];
                    k("롛롍롽렇롫료룾뢔뢾뤚륀륷뤞뤼맂맯", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 30, objArr34);
                    Class<?> cls13 = Class.forName(((String) objArr34[0]).intern());
                    Object[] objArr35 = new Object[1];
                    k("롘荸츎\u09d8哱龹\udb4b♳愑곅\uf780㊶繮뤗萣쿷", 15197 - AndroidCharacter.getMirror('0'), objArr35);
                    int iIntValue4 = ((Integer) cls13.getMethod(((String) objArr35[0]).intern(), Object.class).invoke(null, this)).intValue();
                    Object[] objArr36 = new Object[i2];
                    objArr36[2] = -2115169939;
                    objArr36[1] = Integer.valueOf(iIntValue4);
                    objArr36[0] = applicationContext;
                    Object[] objArr37 = new Object[1];
                    l(null, 127 - View.resolveSize(0, 0), null, "\u008a\u0083\u0081\u008d\u0088\u0096\u0088\u008c\u0084\u0088\u008c\u0095\u0088\u008e\u0081\u008c\u0082\u0094\u0091\u0082\u0089\u0088\u008c\u0091\u0082\u0083\u008e\u008d\u0081\u0088\u008e\u0089\u0091\u0085\u0085\u0081\u008b\u008b\u0083\u0091\u0085\u0090\u0081\u0085\u0091\u0093\u0090\u0082\u0092\u0083\u0083\u0085\u0085\u0083\u0091\u008a\u0090\u008b", objArr37);
                    Class<?> cls14 = Class.forName(((String) objArr37[0]).intern());
                    byte[] bArr4 = $$d;
                    byte b26 = bArr4[9];
                    Object[] objArr38 = new Object[1];
                    p(b26, (byte) (b26 | 48), bArr4[c], objArr38);
                    String str5 = (String) objArr38[0];
                    Object[] objArr39 = new Object[1];
                    q(new int[]{0, 23, 160, 12}, false, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", objArr39);
                    Class<?> cls15 = Class.forName((String) objArr39[0]);
                    Class cls16 = Integer.TYPE;
                    objArr5 = (Object[]) cls14.getMethod(str5, cls15, cls16, cls16).invoke(null, objArr36);
                    if (applicationContext != null) {
                        n = (o + 43) % 128;
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                        if (objE5 == null) {
                            int tapTimeout = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                            int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19;
                            char size = (char) (View.MeasureSpec.getSize(0) + 3186);
                            byte[] bArr5 = $$a;
                            byte length = (byte) bArr5.length;
                            byte b27 = (byte) (-bArr5[1]);
                            Object[] objArr40 = new Object[1];
                            m(length, b27, (byte) (b27 + 1), objArr40);
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout, iLastIndexOf, size, -319111259, false, (String) objArr40[0], null);
                        }
                        ((Field) objE5).set(null, objArr5);
                        try {
                            Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                            if (objE6 == null) {
                                int iRgb = Color.rgb(0, 0, 0) + 16778321;
                                int i41 = 19 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                                char c10 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 3185);
                                byte b28 = (byte) (-$$a[1]);
                                Object[] objArr41 = new Object[1];
                                m((byte) 7, b28, (byte) (b28 + 1), objArr41);
                                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb, i41, c10, -334464736, false, (String) objArr41[0], null);
                            }
                            ((Field) objE6).set(null, lValueOf4);
                        } catch (Exception unused3) {
                            throw new RuntimeException();
                        }
                    }
                    objArr6 = objArr5;
                } else {
                    Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE11 == null) {
                        int i42 = i4;
                        int iIndexOf2 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i42, i42) + 1106;
                        int keyRepeatDelay = 18 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        char windowTouchSlop = (char) (3186 - (ViewConfiguration.getWindowTouchSlop() >> 8));
                        byte[] bArr6 = $$a;
                        byte length2 = (byte) bArr6.length;
                        byte b29 = (byte) (-bArr6[1]);
                        Object[] objArr42 = new Object[1];
                        m(length2, b29, (byte) (b29 + 1), objArr42);
                        objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, keyRepeatDelay, windowTouchSlop, -319111259, false, (String) objArr42[0], null);
                    }
                    Object[] objArr43 = (Object[]) ((Field) objE11).get(null);
                    objArr6 = new Object[4];
                    objArr6[0] = new int[]{i};
                    objArr6[1] = new int[]{i};
                    objArr6[i2] = new int[1];
                    int i43 = ((int[]) objArr43[0])[0];
                    int i44 = ((int[]) objArr43[1])[0];
                    objArr6[2] = (String) objArr43[2];
                    int iIdentityHashCode4 = System.identityHashCode(this);
                    int i45 = (~((-337557305) | iIdentityHashCode4)) | 335546152;
                    int i46 = ~((~iIdentityHashCode4) | 392167292);
                    int i47 = (((-479385068) + ((i45 | i46) * (-470))) + (((~(iIdentityHashCode4 | (-2011153))) | i46) * 470)) - 2115169939;
                    int i48 = (i47 << 13) ^ i47;
                    int i49 = i48 ^ (i48 >>> 17);
                    ((int[]) objArr6[i2])[0] = i49 ^ (i49 << 5);
                }
                i12 = ((int[]) objArr6[1])[0];
                i13 = ((int[]) objArr6[0])[0];
                if (i13 == i12) {
                    throw new RuntimeException(String.valueOf(i13));
                }
                objArr7 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i50 = ((int[]) objArr6[3])[0];
                int i51 = ((int[]) objArr6[0])[0];
                int i52 = ((int[]) objArr6[1])[0];
                String str6 = (String) objArr6[2];
                int iIdentityHashCode5 = System.identityHashCode(this);
                int i53 = ~iIdentityHashCode5;
                int i54 = i50 + (-1413498684) + ((~(105002647 | i53)) * (-560)) + ((~(iIdentityHashCode5 | (-555597833))) * (-560)) + (((~(622710797 | i53)) | 37889682) * 560);
                int i55 = (i54 << 13) ^ i54;
                int i56 = i55 ^ (i55 >>> 17);
                ((int[]) objArr7[3])[0] = i56 ^ (i56 << 5);
                i14 = n + 91;
                o = i14 % 128;
                if (i14 % 2 != 0) {
                    e(this.c);
                    throw null;
                }
                strE = e(this.c);
                if (strE != null) {
                    Log4KeysLogger log4KeysLogger = this.d;
                    Object[] objArr44 = new Object[1];
                    k("렀餖恵\udb3a㱍ᴒ繱徆냕", 8467 - KeyEvent.getDeadChar(0, 0), objArr44);
                    String strIntern3 = ((String) objArr44[0]).intern();
                    Object[] objArr45 = new Object[1];
                    k("롣℩調琳\uddb7䜮₶訴玾\udd74䚶\u2003覝猜\udc9e䙂⾒褓犝\udc02䗕⼃裻牥\udbfb䕥⻤衻", 39293 - (ViewConfiguration.getTouchSlop() >> 8), objArr45);
                    String strConcat = strIntern3.concat(((String) objArr45[0]).intern());
                    int i57 = ((int[]) objArr4[3])[0];
                    int i58 = ((((i57 * i57) - (~(-(443203854 * i57)))) - 1) - (~(-(i57 * (-360055912))))) - 1;
                    int i59 = ((i58 | 1440550633) << 1) - (1440550633 ^ i58);
                    int i60 = ((i59 >> 15) - 262143) / 131072;
                    int i61 = (i60 ^ 1) + ((i60 & 1) << 1);
                    int i62 = (i59 & i61) + (i61 | i59);
                    int i63 = i59 >> 25;
                    int i64 = -(i62 ^ (((((i63 | (-255)) << 1) - (i63 ^ (-255))) / 128) + 1));
                    int i65 = (i64 & 2) + (i64 | 2);
                    int i66 = i65 >> 21;
                    int i67 = ((i66 ^ (-4095)) + ((i66 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED;
                    int i68 = (i67 ^ 1) + ((i67 & 1) << 1);
                    log4KeysLogger.debug(strConcat.substring(27540 / (((-((i68 & 1) + (i68 | 1))) & i65) * 1530)));
                    return new f(null, null);
                }
                Log4KeysLogger log4KeysLogger2 = this.d;
                Object[] objArr46 = new Object[1];
                l(null, View.resolveSizeAndState(0, 0, 0) + SignalFilter.MAX_RSSI, null, "\u0085\u0081\u008b\u008e\u0081\u008d\u0081\u009a\u0081\u008d\u0084\u0099\u0086\u0081\u008d\u0083\u009b\u0085\u0099\u0086\u0081\u0088\u0084\u0093\u008d\u008b\u008e\u0081\u0099\u008a\u0090\u008d\u009a\u0099\u0081\u0098\u0083\u008d\u0090\u0088\u0085\u0099\u0088\u009a\u0090\u0085\u0099\u0098\u008e\u0089\u0086\u0083\u0090\u0097", objArr46);
                log4KeysLogger2.debug(((String) objArr46[0]).intern());
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                SharedPreferences sharedPreferences = this.c;
                Object[] objArr47 = new Object[1];
                k("렀\u2006蠔瀎\ud80a䀙⠙逽", 38917 - Gravity.getAbsoluteGravity(0, 0), objArr47);
                String strIntern4 = ((String) objArr47[0]).intern();
                Object[] objArr48 = new Object[1];
                l(null, 127 - View.combineMeasuredStates(0, 0), null, "\u008b\u008e\u009e\u008a\u008c\u0085\u009d\u008b\u0081\u009b\u009c\u008a\u0081\u0088\u0085\u0093\u0096\u0081\u0082\u0089\u009a", objArr48);
                String strConcat2 = strIntern4.concat(((String) objArr48[0]).intern());
                int i69 = ((int[]) objArr2[3])[0];
                int i70 = ((i69 * i69) - (~(-(1701484367 * i69)))) - 1;
                int i71 = -(i69 * (-406515653));
                int i72 = (i70 & i71) + (i70 | i71);
                int i73 = ((i72 | (-40610407)) << 1) - ((-40610407) ^ i72);
                int i74 = i73 >> 16;
                int i75 = (((-131071) & i74) + (i74 | (-131071))) / 65536;
                int i76 = ((i75 | 1) << 1) - (i75 ^ 1);
                int i77 = (-(((((i73 >> 25) - 255) / 128) + 1) ^ ((i73 & i76) + (i76 | i73)))) + 6;
                int i78 = i77 >> 21;
                int i79 = (((i78 | (-4095)) << 1) - (i78 ^ (-4095))) / RecyclerView.n.FLAG_MOVED;
                string = sharedPreferences.getString(strConcat2.substring(83760 / ((i77 & (-(((i79 & 1) + (i79 | 1)) + 1))) * 1745)), ResidentOffersDataFactory.EMPTY_STRING);
                if (string == null) {
                    Object[] objArr49 = new Object[1];
                    k("레☹葦抐샆껿ഺ\ueb6f䦚㟁", (KeyEvent.getMaxKeyCode() >> 16) + 40499, objArr49);
                    String strConcat3 = ((String) objArr49[0]).intern().concat(ResidentOffersDataFactory.EMPTY_STRING);
                    int i80 = ((int[]) objArr7[3])[0];
                    int i81 = i80 * i80;
                    int i82 = -(1248026633 * i80);
                    int i83 = ((i81 | i82) << 1) - (i81 ^ i82);
                    int i84 = -(i80 * (-832631835));
                    int i85 = (((i83 | i84) << 1) - (i84 ^ i83)) - (-411972689);
                    int i86 = i85 >> 19;
                    int i87 = (((i86 | (-16383)) << 1) - (i86 ^ (-16383))) / 8192;
                    int i88 = (i87 ^ 1) + ((i87 & 1) << 1);
                    int i89 = (i85 & i88) + (i88 | i85);
                    int i90 = i85 >> 25;
                    int i91 = -(i89 ^ (((((i90 | (-255)) << 1) - (i90 ^ (-255))) / 128) + 1));
                    int i92 = (i91 & 5) + (i91 | 5);
                    int i93 = i92 >> 18;
                    int i94 = (((i93 | (-32767)) << 1) - (i93 ^ (-32767))) / 16384;
                    string = strConcat3.substring(69850 / (((-(((i94 & 1) + (i94 | 1)) + 1)) & i92) * 1397));
                }
                this.a = string;
                byte[][] bArrE = com.assaabloy.mobilekeys.api.internal.util.b.e(strE);
                this.b.c(new com.assaabloy.mobilekeys.api.internal.statistics.x((int) (SystemClock.elapsedRealtime() - jElapsedRealtime)));
                SharedPreferences sharedPreferences2 = this.c;
                Object[] objArr50 = new Object[1];
                l(null, 126 - ExpandableListView.getPackedPositionChild(0L), null, "\u008b\u008e\u009e\u0093\u0081 \u0098\u008e\u0089\u0084\u0084\u0083\u008d\u009f", objArr50);
                String string2 = sharedPreferences2.getString(((String) objArr50[0]).intern(), null);
                return new f(bArrE, string2 != null ? HexUtils.toBytes(string2) : null);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
        if (objE12 == null) {
            int i95 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1104;
            int iBlue = 18 - Color.blue(0);
            char cIndexOf = (char) (3186 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
            i2 = 3;
            byte b30 = (byte) (-$$a[1]);
            i3 = 2;
            Object[] objArr51 = new Object[1];
            m((byte) 5, b30, (byte) (b30 + 1), objArr51);
            objE12 = com.assaabloy.mobilekeys.api.internal.e.a(i95, iBlue, cIndexOf, -319531486, false, (String) objArr51[0], null);
        } else {
            i2 = 3;
            i3 = 2;
        }
        Object[] objArr52 = (Object[]) ((Field) objE12).get(null);
        objArr = new Object[4];
        objArr[0] = new int[]{i};
        objArr[1] = new int[]{i};
        objArr[i2] = new int[1];
        int i96 = ((int[]) objArr52[0])[0];
        int i97 = ((int[]) objArr52[1])[0];
        objArr[i3] = (String) objArr52[i3];
        int i98 = ~System.identityHashCode(this);
        int i99 = 1672852042 + (((~(237632632 | i98)) | (-965346078)) * (-983)) + (((~(i98 | (-965346078))) | 134742040) * 983) + 894257259;
        int i100 = (i99 << 13) ^ i99;
        int i101 = i100 ^ (i100 >>> 17);
        ((int[]) objArr[i2])[0] = i101 ^ (i101 << 5);
        c = 5;
        if (((int[]) objArr[0])[0] == ((int[]) objArr[1])[0]) {
            throw null;
        }
        objArr2 = new Object[4];
        objArr2[0] = new int[]{i18};
        objArr2[1] = new int[]{i19};
        objArr2[i2] = new int[1];
        int i110 = ((int[]) objArr[i2])[0];
        int i111 = ((int[]) objArr[0])[0];
        int i112 = ((int[]) objArr[1])[0];
        objArr2[i3] = (String) objArr[i3];
        int iIdentityHashCode6 = System.identityHashCode(this);
        int i211 = ~iIdentityHashCode6;
        int i212 = i110 + (-570498273) + (((~((-207622150) | i211)) | (~((-9569921) | iIdentityHashCode6)) | (~((-302899227) | iIdentityHashCode6))) * 765) + (((~((-217192070) | i211)) | 207622149) * 1530) + (((~(iIdentityHashCode6 | (-217192070))) | (~(i211 | (-302899227)))) * 765);
        int i213 = (i212 << 13) ^ i212;
        int i214 = i213 ^ (i213 >>> 17);
        ((int[]) objArr2[i2])[0] = i214 ^ (i214 << 5);
        objE = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE == null) {
            int modifierMetaStateMask2 = 1104 - ((byte) KeyEvent.getModifierMetaStateMask());
            int doubleTapTimeout4 = 18 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
            char maximumDrawingCacheSize2 = (char) (3186 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24));
            byte b117 = (byte) ($$b >>> 2);
            byte b118 = (byte) (-$$a[1]);
            Object[] objArr217 = new Object[1];
            m(b117, b118, (byte) (b118 + 1), objArr217);
            objE = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask2, doubleTapTimeout4, maximumDrawingCacheSize2, -320442717, false, (String) objArr217[0], null);
        }
        j2 = ((Field) objE).getLong(null);
        if (j2 != -1) {
            i15 = o + 95;
            n = i15 % 128;
            if (i15 % 2 != 0) {
                Object[] objArr218 = new Object[1];
                k("롛롍롽렇롫료룾뢔뢾뤚륀륷뤞뤼맂맯", View.resolveSizeAndState(0, 0, 0) + 29, objArr218);
                Class<?> cls17 = Class.forName(((String) objArr218[0]).intern());
                Object[] objArr219 = new Object[1];
                k("롘荸츎\u09d8哱龹\udb4b♳愑곅\uf780㊶繮뤗萣쿷", 15148 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr219);
                int iIntValue5 = ((Integer) cls17.getMethod(((String) objArr219[0]).intern(), Object.class).invoke(null, this)).intValue();
                Object[] objArr2110 = new Object[i3];
                objArr2110[1] = 644513886;
                objArr2110[0] = Integer.valueOf(iIntValue5);
                byte[] bArr7 = $$d;
                byte b119 = bArr7[c];
                byte b1110 = bArr7[37];
                Object[] objArr2111 = new Object[1];
                p(b119, b1110, (byte) (b1110 + 1), objArr2111);
                Class<?> cls18 = Class.forName((String) objArr2111[0]);
                byte b1111 = bArr7[c];
                Object[] objArr2112 = new Object[1];
                p((byte) (b1111 - 1), bArr7[37], b1111, objArr2112);
                String str7 = (String) objArr2112[0];
                Class cls19 = Integer.TYPE;
                objArr3 = (Object[]) cls18.getMethod(str7, cls19, cls19).invoke(null, objArr2110);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE2 == null) {
                    int i215 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                    int iArgb3 = Color.argb(0, 0, 0, 0) + 18;
                    char c11 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 3187);
                    byte b1112 = $$a[1];
                    byte b1113 = (byte) (b1112 - 1);
                    byte b1114 = (byte) (-b1112);
                    Object[] objArr2113 = new Object[1];
                    m(b1113, b1114, (byte) (b1114 + 1), objArr2113);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i215, iArgb3, c11, -323822119, false, (String) objArr2113[0], null);
                }
                ((Field) objE2).set(null, objArr3);
                Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE3 == null) {
                    int minimumFlingVelocity4 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1105;
                    int iNormalizeMetaState3 = 18 - KeyEvent.normalizeMetaState(0);
                    char doubleTapTimeout5 = (char) (3186 - (ViewConfiguration.getDoubleTapTimeout() >> 16));
                    byte b1115 = (byte) ($$b >>> 2);
                    byte b210 = (byte) (-$$a[1]);
                    i4 = 0;
                    Object[] objArr2114 = new Object[1];
                    m(b1115, b210, (byte) (b210 + 1), objArr2114);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity4, iNormalizeMetaState3, doubleTapTimeout5, -320442717, false, (String) objArr2114[0], null);
                } else {
                    i4 = 0;
                }
                ((Field) objE3).set(null, lValueOf5);
            } else {
                Object[] objArr2115 = new Object[1];
                k("롛롍롽렇롫료룾뢔뢾뤚륀륷뤞뤼맂맯", View.resolveSizeAndState(0, 0, 0) + 29, objArr2115);
                Class<?> cls110 = Class.forName(((String) objArr2115[0]).intern());
                Object[] objArr2116 = new Object[1];
                k("롘荸츎\u09d8哱龹\udb4b♳愑곅\uf780㊶繮뤗萣쿷", 15148 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr2116);
                int iIntValue6 = ((Integer) cls110.getMethod(((String) objArr2116[0]).intern(), Object.class).invoke(null, this)).intValue();
                Object[] objArr2117 = new Object[i3];
                objArr2117[1] = 644513886;
                objArr2117[0] = Integer.valueOf(iIntValue6);
                byte[] bArr8 = $$d;
                byte b1116 = bArr8[c];
                byte b1117 = bArr8[37];
                Object[] objArr2118 = new Object[1];
                p(b1116, b1117, (byte) (b1117 + 1), objArr2118);
                Class<?> cls111 = Class.forName((String) objArr2118[0]);
                byte b1118 = bArr8[c];
                Object[] objArr2119 = new Object[1];
                p((byte) (b1118 - 1), bArr8[37], b1118, objArr2119);
                String str8 = (String) objArr2119[0];
                Class cls112 = Integer.TYPE;
                objArr3 = (Object[]) cls111.getMethod(str8, cls112, cls112).invoke(null, objArr2117);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE2 == null) {
                    int i216 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                    int iArgb4 = Color.argb(0, 0, 0, 0) + 18;
                    char c12 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 3187);
                    byte b1119 = $$a[1];
                    byte b11110 = (byte) (b1119 - 1);
                    byte b11111 = (byte) (-b1119);
                    Object[] objArr21110 = new Object[1];
                    m(b11110, b11111, (byte) (b11111 + 1), objArr21110);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i216, iArgb4, c12, -323822119, false, (String) objArr21110[0], null);
                }
                ((Field) objE2).set(null, objArr3);
                Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE3 == null) {
                    int minimumFlingVelocity5 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1105;
                    int iNormalizeMetaState4 = 18 - KeyEvent.normalizeMetaState(0);
                    char doubleTapTimeout6 = (char) (3186 - (ViewConfiguration.getDoubleTapTimeout() >> 16));
                    byte b11112 = (byte) ($$b >>> 2);
                    byte b211 = (byte) (-$$a[1]);
                    i4 = 0;
                    Object[] objArr21111 = new Object[1];
                    m(b11112, b211, (byte) (b211 + 1), objArr21111);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity5, iNormalizeMetaState4, doubleTapTimeout6, -320442717, false, (String) objArr21111[0], null);
                } else {
                    i4 = 0;
                }
                ((Field) objE3).set(null, lValueOf6);
            }
        } else {
            Object[] objArr21112 = new Object[1];
            k("롛롍롽렇롫료룾뢔뢾뤚륀륷뤞뤼맂맯", View.resolveSizeAndState(0, 0, 0) + 29, objArr21112);
            Class<?> cls113 = Class.forName(((String) objArr21112[0]).intern());
            Object[] objArr21113 = new Object[1];
            k("롘荸츎\u09d8哱龹\udb4b♳愑곅\uf780㊶繮뤗萣쿷", 15148 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr21113);
            int iIntValue7 = ((Integer) cls113.getMethod(((String) objArr21113[0]).intern(), Object.class).invoke(null, this)).intValue();
            Object[] objArr21114 = new Object[i3];
            objArr21114[1] = 644513886;
            objArr21114[0] = Integer.valueOf(iIntValue7);
            byte[] bArr9 = $$d;
            byte b11113 = bArr9[c];
            byte b11114 = bArr9[37];
            Object[] objArr21115 = new Object[1];
            p(b11113, b11114, (byte) (b11114 + 1), objArr21115);
            Class<?> cls114 = Class.forName((String) objArr21115[0]);
            byte b11115 = bArr9[c];
            Object[] objArr21116 = new Object[1];
            p((byte) (b11115 - 1), bArr9[37], b11115, objArr21116);
            String str9 = (String) objArr21116[0];
            Class cls115 = Integer.TYPE;
            objArr3 = (Object[]) cls114.getMethod(str9, cls115, cls115).invoke(null, objArr21114);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE2 == null) {
                int i217 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                int iArgb5 = Color.argb(0, 0, 0, 0) + 18;
                char c13 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 3187);
                byte b11116 = $$a[1];
                byte b11117 = (byte) (b11116 - 1);
                byte b11118 = (byte) (-b11116);
                Object[] objArr21117 = new Object[1];
                m(b11117, b11118, (byte) (b11118 + 1), objArr21117);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i217, iArgb5, c13, -323822119, false, (String) objArr21117[0], null);
            }
            ((Field) objE2).set(null, objArr3);
            Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE3 == null) {
                int minimumFlingVelocity6 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1105;
                int iNormalizeMetaState5 = 18 - KeyEvent.normalizeMetaState(0);
                char doubleTapTimeout7 = (char) (3186 - (ViewConfiguration.getDoubleTapTimeout() >> 16));
                byte b11119 = (byte) ($$b >>> 2);
                byte b212 = (byte) (-$$a[1]);
                i4 = 0;
                Object[] objArr21118 = new Object[1];
                m(b11119, b212, (byte) (b212 + 1), objArr21118);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity6, iNormalizeMetaState5, doubleTapTimeout7, -320442717, false, (String) objArr21118[0], null);
            } else {
                i4 = 0;
            }
            ((Field) objE3).set(null, lValueOf7);
        }
        i5 = ((int[]) objArr3[1])[i4];
        i10 = ((int[]) objArr3[i4])[i4];
        if (i10 == i5) {
            new ArrayList().add((String) objArr3[2]);
            throw new RuntimeException(String.valueOf(i10));
        }
        n = (o + 61) % 128;
        objArr4 = new Object[4];
        int[] iArr3 = new int[1];
        objArr4[i4] = iArr3;
        int[] iArr4 = new int[1];
        objArr4[1] = iArr4;
        objArr4[i2] = new int[1];
        int i310 = ((int[]) objArr3[i2])[i4];
        int i311 = ((int[]) objArr3[i4])[i4];
        int i312 = ((int[]) objArr3[1])[i4];
        String str10 = (String) objArr3[2];
        iArr3[i4] = i311;
        iArr4[i4] = i312;
        objArr4[2] = str10;
        int iIdentityHashCode7 = System.identityHashCode(this);
        int i313 = ~iIdentityHashCode7;
        int i314 = i310 + (-335160338) + ((iIdentityHashCode7 | 1038232913) * (-859)) + (((~(iIdentityHashCode7 | (-761268562))) | (~(1038232913 | i313))) * 859) + (((~(310519468 | i313)) | (-1071788030)) * 859);
        int i315 = (i314 << 13) ^ i314;
        int i316 = i315 ^ (i315 >>> 17);
        ((int[]) objArr4[i2])[i4] = i316 ^ (i316 << 5);
        objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE4 == null) {
            int touchSlop4 = (ViewConfiguration.getTouchSlop() >> 8) + 1105;
            int i317 = 19 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
            char c14 = (char) (3186 - (ExpandableListView.getPackedPositionForGroup(i4) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i4) == 0L ? 0 : -1)));
            byte b213 = (byte) (-$$a[1]);
            Object[] objArr310 = new Object[1];
            m((byte) 7, b213, (byte) (b213 + 1), objArr310);
            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop4, i317, c14, -334464736, false, (String) objArr310[i4], null);
        }
        j3 = ((Field) objE4).getLong(null);
        if (j3 != -1) {
            int i410 = i4;
            Object[] objArr311 = new Object[1];
            k("롐鷴\uf303쥂⻲Џ婗뾲锈\ueb42샯♆籴函뜟赝\ue2f7㠃ṃ珹䤹꽞蓱\uda09じᗦ", 9643 - Color.argb(i410, i410, i410, i410), objArr311);
            Class<?> cls116 = Class.forName(((String) objArr311[i410]).intern());
            Object[] objArr312 = new Object[1];
            l(null, (TypedValue.complexToFraction(i410, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i410, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + SignalFilter.MAX_RSSI, null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr312);
            applicationContext = (Context) cls116.getMethod(((String) objArr312[i410]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    i11 = n + 85;
                    o = i11 % 128;
                    if (i11 % 2 == 0) {
                        ((ContextWrapper) applicationContext).getBaseContext();
                        throw null;
                    }
                    if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            Object[] objArr313 = new Object[1];
            k("롛롍롽렇롫료룾뢔뢾뤚륀륷뤞뤼맂맯", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 30, objArr313);
            Class<?> cls117 = Class.forName(((String) objArr313[0]).intern());
            Object[] objArr314 = new Object[1];
            k("롘荸츎\u09d8哱龹\udb4b♳愑곅\uf780㊶繮뤗萣쿷", 15197 - AndroidCharacter.getMirror('0'), objArr314);
            int iIntValue8 = ((Integer) cls117.getMethod(((String) objArr314[0]).intern(), Object.class).invoke(null, this)).intValue();
            Object[] objArr315 = new Object[i2];
            objArr315[2] = -2115169939;
            objArr315[1] = Integer.valueOf(iIntValue8);
            objArr315[0] = applicationContext;
            Object[] objArr316 = new Object[1];
            l(null, 127 - View.resolveSize(0, 0), null, "\u008a\u0083\u0081\u008d\u0088\u0096\u0088\u008c\u0084\u0088\u008c\u0095\u0088\u008e\u0081\u008c\u0082\u0094\u0091\u0082\u0089\u0088\u008c\u0091\u0082\u0083\u008e\u008d\u0081\u0088\u008e\u0089\u0091\u0085\u0085\u0081\u008b\u008b\u0083\u0091\u0085\u0090\u0081\u0085\u0091\u0093\u0090\u0082\u0092\u0083\u0083\u0085\u0085\u0083\u0091\u008a\u0090\u008b", objArr316);
            Class<?> cls118 = Class.forName(((String) objArr316[0]).intern());
            byte[] bArr10 = $$d;
            byte b214 = bArr10[9];
            Object[] objArr317 = new Object[1];
            p(b214, (byte) (b214 | 48), bArr10[c], objArr317);
            String str11 = (String) objArr317[0];
            Object[] objArr318 = new Object[1];
            q(new int[]{0, 23, 160, 12}, false, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", objArr318);
            Class<?> cls119 = Class.forName((String) objArr318[0]);
            Class cls120 = Integer.TYPE;
            objArr5 = (Object[]) cls118.getMethod(str11, cls119, cls120, cls120).invoke(null, objArr315);
            if (applicationContext != null) {
                n = (o + 43) % 128;
                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE5 == null) {
                    int tapTimeout2 = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                    int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19;
                    char size2 = (char) (View.MeasureSpec.getSize(0) + 3186);
                    byte[] bArr11 = $$a;
                    byte length3 = (byte) bArr11.length;
                    byte b215 = (byte) (-bArr11[1]);
                    Object[] objArr410 = new Object[1];
                    m(length3, b215, (byte) (b215 + 1), objArr410);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout2, iLastIndexOf2, size2, -319111259, false, (String) objArr410[0], null);
                }
                ((Field) objE5).set(null, objArr5);
                Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                if (objE6 == null) {
                    int iRgb2 = Color.rgb(0, 0, 0) + 16778321;
                    int i411 = 19 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                    char c15 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 3185);
                    byte b216 = (byte) (-$$a[1]);
                    Object[] objArr411 = new Object[1];
                    m((byte) 7, b216, (byte) (b216 + 1), objArr411);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb2, i411, c15, -334464736, false, (String) objArr411[0], null);
                }
                ((Field) objE6).set(null, lValueOf8);
            }
            objArr6 = objArr5;
        } else {
            int i412 = i4;
            Object[] objArr319 = new Object[1];
            k("롐鷴\uf303쥂⻲Џ婗뾲锈\ueb42샯♆籴函뜟赝\ue2f7㠃ṃ珹䤹꽞蓱\uda09じᗦ", 9643 - Color.argb(i412, i412, i412, i412), objArr319);
            Class<?> cls1110 = Class.forName(((String) objArr319[i412]).intern());
            Object[] objArr3110 = new Object[1];
            l(null, (TypedValue.complexToFraction(i412, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i412, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + SignalFilter.MAX_RSSI, null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr3110);
            applicationContext = (Context) cls1110.getMethod(((String) objArr3110[i412]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    i11 = n + 85;
                    o = i11 % 128;
                    if (i11 % 2 == 0) {
                        ((ContextWrapper) applicationContext).getBaseContext();
                        throw null;
                    }
                    if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            Object[] objArr3111 = new Object[1];
            k("롛롍롽렇롫료룾뢔뢾뤚륀륷뤞뤼맂맯", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 30, objArr3111);
            Class<?> cls1111 = Class.forName(((String) objArr3111[0]).intern());
            Object[] objArr3112 = new Object[1];
            k("롘荸츎\u09d8哱龹\udb4b♳愑곅\uf780㊶繮뤗萣쿷", 15197 - AndroidCharacter.getMirror('0'), objArr3112);
            int iIntValue9 = ((Integer) cls1111.getMethod(((String) objArr3112[0]).intern(), Object.class).invoke(null, this)).intValue();
            Object[] objArr3113 = new Object[i2];
            objArr3113[2] = -2115169939;
            objArr3113[1] = Integer.valueOf(iIntValue9);
            objArr3113[0] = applicationContext;
            Object[] objArr3114 = new Object[1];
            l(null, 127 - View.resolveSize(0, 0), null, "\u008a\u0083\u0081\u008d\u0088\u0096\u0088\u008c\u0084\u0088\u008c\u0095\u0088\u008e\u0081\u008c\u0082\u0094\u0091\u0082\u0089\u0088\u008c\u0091\u0082\u0083\u008e\u008d\u0081\u0088\u008e\u0089\u0091\u0085\u0085\u0081\u008b\u008b\u0083\u0091\u0085\u0090\u0081\u0085\u0091\u0093\u0090\u0082\u0092\u0083\u0083\u0085\u0085\u0083\u0091\u008a\u0090\u008b", objArr3114);
            Class<?> cls1112 = Class.forName(((String) objArr3114[0]).intern());
            byte[] bArr12 = $$d;
            byte b217 = bArr12[9];
            Object[] objArr3115 = new Object[1];
            p(b217, (byte) (b217 | 48), bArr12[c], objArr3115);
            String str12 = (String) objArr3115[0];
            Object[] objArr3116 = new Object[1];
            q(new int[]{0, 23, 160, 12}, false, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", objArr3116);
            Class<?> cls1113 = Class.forName((String) objArr3116[0]);
            Class cls121 = Integer.TYPE;
            objArr5 = (Object[]) cls1112.getMethod(str12, cls1113, cls121, cls121).invoke(null, objArr3113);
            if (applicationContext != null) {
                n = (o + 43) % 128;
                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE5 == null) {
                    int tapTimeout3 = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                    int iLastIndexOf3 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19;
                    char size3 = (char) (View.MeasureSpec.getSize(0) + 3186);
                    byte[] bArr13 = $$a;
                    byte length4 = (byte) bArr13.length;
                    byte b218 = (byte) (-bArr13[1]);
                    Object[] objArr412 = new Object[1];
                    m(length4, b218, (byte) (b218 + 1), objArr412);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout3, iLastIndexOf3, size3, -319111259, false, (String) objArr412[0], null);
                }
                ((Field) objE5).set(null, objArr5);
                Long lValueOf9 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                if (objE6 == null) {
                    int iRgb3 = Color.rgb(0, 0, 0) + 16778321;
                    int i413 = 19 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                    char c16 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 3185);
                    byte b219 = (byte) (-$$a[1]);
                    Object[] objArr413 = new Object[1];
                    m((byte) 7, b219, (byte) (b219 + 1), objArr413);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb3, i413, c16, -334464736, false, (String) objArr413[0], null);
                }
                ((Field) objE6).set(null, lValueOf9);
            }
            objArr6 = objArr5;
        }
        i12 = ((int[]) objArr6[1])[0];
        i13 = ((int[]) objArr6[0])[0];
        if (i13 == i12) {
            throw new RuntimeException(String.valueOf(i13));
        }
        objArr7 = new Object[]{new int[]{i51}, new int[]{i52}, str6, new int[1]};
        int i510 = ((int[]) objArr6[3])[0];
        int i511 = ((int[]) objArr6[0])[0];
        int i512 = ((int[]) objArr6[1])[0];
        String str13 = (String) objArr6[2];
        int iIdentityHashCode8 = System.identityHashCode(this);
        int i513 = ~iIdentityHashCode8;
        int i514 = i510 + (-1413498684) + ((~(105002647 | i513)) * (-560)) + ((~(iIdentityHashCode8 | (-555597833))) * (-560)) + (((~(622710797 | i513)) | 37889682) * 560);
        int i515 = (i514 << 13) ^ i514;
        int i516 = i515 ^ (i515 >>> 17);
        ((int[]) objArr7[3])[0] = i516 ^ (i516 << 5);
        i14 = n + 91;
        o = i14 % 128;
        if (i14 % 2 != 0) {
            e(this.c);
            throw null;
        }
        strE = e(this.c);
        if (strE != null) {
            Log4KeysLogger log4KeysLogger3 = this.d;
            Object[] objArr414 = new Object[1];
            k("렀餖恵\udb3a㱍ᴒ繱徆냕", 8467 - KeyEvent.getDeadChar(0, 0), objArr414);
            String strIntern5 = ((String) objArr414[0]).intern();
            Object[] objArr415 = new Object[1];
            k("롣℩調琳\uddb7䜮₶訴玾\udd74䚶\u2003覝猜\udc9e䙂⾒褓犝\udc02䗕⼃裻牥\udbfb䕥⻤衻", 39293 - (ViewConfiguration.getTouchSlop() >> 8), objArr415);
            String strConcat4 = strIntern5.concat(((String) objArr415[0]).intern());
            int i517 = ((int[]) objArr4[3])[0];
            int i518 = ((((i517 * i517) - (~(-(443203854 * i517)))) - 1) - (~(-(i517 * (-360055912))))) - 1;
            int i519 = ((i518 | 1440550633) << 1) - (1440550633 ^ i518);
            int i610 = ((i519 >> 15) - 262143) / 131072;
            int i611 = (i610 ^ 1) + ((i610 & 1) << 1);
            int i612 = (i519 & i611) + (i611 | i519);
            int i613 = i519 >> 25;
            int i614 = -(i612 ^ (((((i613 | (-255)) << 1) - (i613 ^ (-255))) / 128) + 1));
            int i615 = (i614 & 2) + (i614 | 2);
            int i616 = i615 >> 21;
            int i617 = ((i616 ^ (-4095)) + ((i616 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED;
            int i618 = (i617 ^ 1) + ((i617 & 1) << 1);
            log4KeysLogger3.debug(strConcat4.substring(27540 / (((-((i618 & 1) + (i618 | 1))) & i615) * 1530)));
            return new f(null, null);
        }
        Log4KeysLogger log4KeysLogger4 = this.d;
        Object[] objArr416 = new Object[1];
        l(null, View.resolveSizeAndState(0, 0, 0) + SignalFilter.MAX_RSSI, null, "\u0085\u0081\u008b\u008e\u0081\u008d\u0081\u009a\u0081\u008d\u0084\u0099\u0086\u0081\u008d\u0083\u009b\u0085\u0099\u0086\u0081\u0088\u0084\u0093\u008d\u008b\u008e\u0081\u0099\u008a\u0090\u008d\u009a\u0099\u0081\u0098\u0083\u008d\u0090\u0088\u0085\u0099\u0088\u009a\u0090\u0085\u0099\u0098\u008e\u0089\u0086\u0083\u0090\u0097", objArr416);
        log4KeysLogger4.debug(((String) objArr416[0]).intern());
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        SharedPreferences sharedPreferences3 = this.c;
        Object[] objArr417 = new Object[1];
        k("렀\u2006蠔瀎\ud80a䀙⠙逽", 38917 - Gravity.getAbsoluteGravity(0, 0), objArr417);
        String strIntern6 = ((String) objArr417[0]).intern();
        Object[] objArr418 = new Object[1];
        l(null, 127 - View.combineMeasuredStates(0, 0), null, "\u008b\u008e\u009e\u008a\u008c\u0085\u009d\u008b\u0081\u009b\u009c\u008a\u0081\u0088\u0085\u0093\u0096\u0081\u0082\u0089\u009a", objArr418);
        String strConcat5 = strIntern6.concat(((String) objArr418[0]).intern());
        int i619 = ((int[]) objArr2[3])[0];
        int i710 = ((i619 * i619) - (~(-(1701484367 * i619)))) - 1;
        int i711 = -(i619 * (-406515653));
        int i712 = (i710 & i711) + (i710 | i711);
        int i713 = ((i712 | (-40610407)) << 1) - ((-40610407) ^ i712);
        int i714 = i713 >> 16;
        int i715 = (((-131071) & i714) + (i714 | (-131071))) / 65536;
        int i716 = ((i715 | 1) << 1) - (i715 ^ 1);
        int i717 = (-(((((i713 >> 25) - 255) / 128) + 1) ^ ((i713 & i716) + (i716 | i713)))) + 6;
        int i718 = i717 >> 21;
        int i719 = (((i718 | (-4095)) << 1) - (i718 ^ (-4095))) / RecyclerView.n.FLAG_MOVED;
        string = sharedPreferences3.getString(strConcat5.substring(83760 / ((i717 & (-(((i719 & 1) + (i719 | 1)) + 1))) * 1745)), ResidentOffersDataFactory.EMPTY_STRING);
        if (string == null) {
            Object[] objArr419 = new Object[1];
            k("레☹葦抐샆껿ഺ\ueb6f䦚㟁", (KeyEvent.getMaxKeyCode() >> 16) + 40499, objArr419);
            String strConcat6 = ((String) objArr419[0]).intern().concat(ResidentOffersDataFactory.EMPTY_STRING);
            int i810 = ((int[]) objArr7[3])[0];
            int i811 = i810 * i810;
            int i812 = -(1248026633 * i810);
            int i813 = ((i811 | i812) << 1) - (i811 ^ i812);
            int i814 = -(i810 * (-832631835));
            int i815 = (((i813 | i814) << 1) - (i814 ^ i813)) - (-411972689);
            int i816 = i815 >> 19;
            int i817 = (((i816 | (-16383)) << 1) - (i816 ^ (-16383))) / 8192;
            int i818 = (i817 ^ 1) + ((i817 & 1) << 1);
            int i819 = (i815 & i818) + (i818 | i815);
            int i910 = i815 >> 25;
            int i911 = -(i819 ^ (((((i910 | (-255)) << 1) - (i910 ^ (-255))) / 128) + 1));
            int i912 = (i911 & 5) + (i911 | 5);
            int i913 = i912 >> 18;
            int i914 = (((i913 | (-32767)) << 1) - (i913 ^ (-32767))) / 16384;
            string = strConcat6.substring(69850 / (((-(((i914 & 1) + (i914 | 1)) + 1)) & i912) * 1397));
        }
        this.a = string;
        byte[][] bArrE2 = com.assaabloy.mobilekeys.api.internal.util.b.e(strE);
        this.b.c(new com.assaabloy.mobilekeys.api.internal.statistics.x((int) (SystemClock.elapsedRealtime() - jElapsedRealtime2)));
        SharedPreferences sharedPreferences4 = this.c;
        Object[] objArr53 = new Object[1];
        l(null, 126 - ExpandableListView.getPackedPositionChild(0L), null, "\u008b\u008e\u009e\u0093\u0081 \u0098\u008e\u0089\u0084\u0084\u0083\u008d\u009f", objArr53);
        String string3 = sharedPreferences4.getString(((String) objArr53[0]).intern(), null);
        return new f(bArrE2, string3 != null ? HexUtils.toBytes(string3) : null);
    }

    public final boolean d() {
        if (e(this.c) == null) {
            return false;
        }
        n = (o + 65) % 128;
        return true;
    }

    @NotNull
    public final SharedPreferences e() {
        int i2 = o + 17;
        n = i2 % 128;
        if (i2 % 2 == 0) {
            return this.c;
        }
        throw null;
    }

    private static String e(SharedPreferences sharedPreferences) throws Throwable {
        o = (n + 87) % 128;
        Object[] objArr = new Object[1];
        k("롗\uefbdភ뿻\ue7d6༱뜜\udf06ݼ꽑횰纣ꛣ컳", 22501 - (ViewConfiguration.getScrollDefaultDelay() >> 16), objArr);
        String string = sharedPreferences.getString(((String) objArr[0]).intern(), null);
        n = (o + 9) % 128;
        return string;
    }

    static void c() {
        h = new char[]{31610, 31484, 31481, 31457, 31489, 31528, 31497, 31486, 31457, 31484, 31486, 31462, 31482, 31479, 31481, 31483, 31456, 31484, 31478, 31513, 31512, 31481, 31486};
    }

    @SuppressLint({"ApplySharedPref"})
    public final void a() throws Throwable {
        o = (n + 73) % 128;
        Log4KeysLogger log4KeysLogger = this.d;
        Object[] objArr = new Object[1];
        k("롷幱琏ਯ₵욏\udcbe\uf35d褍꼥䗆寒熾ࡈ\u2e6a쐷\udad3\uf0ed隷", 58921 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        this.c.edit().clear().commit();
        o = (n + 51) % 128;
    }
}
