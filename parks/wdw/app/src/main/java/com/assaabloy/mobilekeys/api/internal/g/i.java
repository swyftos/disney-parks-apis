package com.assaabloy.mobilekeys.api.internal.g;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.assaabloy.mobilekeys.api.filelogger.Log4keysReport;
import com.assaabloy.mobilekeys.api.filelogger.MobileKeysLogging;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import com.e.b.l;
import com.e.b.s;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class i implements MobileKeysLogging {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static int b;
    private static int c;
    private static byte[] d;
    private static int e;
    private static char f;
    private static char g;
    private static char[] h;
    private static short[] i;
    private static char j;
    private static int l;
    private static int n;
    private static char o;

    @NotNull
    private final Context a;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(short r5, int r6, byte r7) {
        /*
            int r6 = r6 * 3
            int r0 = 1 - r6
            int r7 = 120 - r7
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.g.i.$$c
            int r5 = r5 * 4
            int r5 = r5 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L16
            r3 = r6
            r4 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L24:
            r3 = r1[r5]
        L26:
            int r5 = r5 + 1
            int r7 = r7 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.g.i.$$g(short, int, byte):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        l = 0;
        n = 1;
        d();
        b = -1181408097;
        e = 1280141412;
        c = -925532361;
        d = new byte[]{-30, 36, -40, 47, 5, -6, 36, -35, 45, -42, 10, 9, -105, 40, 109, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, -21, -44, 40, -39, 36, 39, -48, 63, -62, -45, -34, 47, 35, -39, 43, -28, 45, -39, 0, -9, -39, 62, 53, -29, 41, 39, -39, 42, 37, 45, -41, -2, 47, -48, -33, 38, 56, -9, 41, 39, -33, 33, -39, 61, 14, 63, -110, 44, 35, 31, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, SeosApduFactory.INS_FS_OPS, -45, 42, -39, 63, -46, -42, -47, -48, 44, 3, -31, 42, 37, -33, 44, -47, 62, -34, 33, -34, 45, 61, 61, 0, -103, 37, -44, 9, -9, -45, 42, -39, 63, -46, -42, -39, 42, 37, -47, -40, -45, 24, 63, -20, 41, 36, -40, -46, 39, 26, -105, 44, 34, 46, 44, 46, 31, -105, 40, 38, -34, 105, -103, 38, 47, 38, 45, 44, -62, 44, 62, 31, SeosApduFactory.INS_REMOVE, -46, 32, -14, 39, -35, 43, 42, -39, 41, SeosApduFactory.INS_PUT_DATA, 14, 12, 44, -41, -15, 6, -46, 44, -41, -111, 102, -22, -40, -45, 56, 31, -103, 41, 39, SeosApduFactory.INS_PUT_DATA, -47, 62, -46, -34, 105, -102, 59, -57, 57, SeosApduFactory.INS_PUT_DATA, -5, -34, 63, -47, 13, 8, -112, -41, -42, -47, 34, -38, 1, 40, -61, 39, 59, -28, -41, -42, -47, 34, -38, 1, 40, -62, 15, -11, -46, 52, -42, -27, 33, -46, 42, -33, 33, 56, -60, -46, 42, -38, 36, 46, 61, -16, 35, -46, -22, -44, 32, 63, -59, -46, 42, -38, 36, 46, 61, -16, 35, -46, -11, 33, -46, 42, -33, 33, 56, -60, -46, 42, -38, 36, 46, 61, 14, SeosApduFactory.INS_REMOVE, -47, 110, -106, 42, 37, -35, 42, -45, 32, 25, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, -6, 37, -44, 9, -56, -46, 42, -38, 36, 46, 61, 14, SeosApduFactory.INS_REMOVE, -47, 110, -106, 42, 37, -35, 42, -45, 32, 25, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, -18, 34, -33, -47, 45, 63, -33, 43, -46, -38, -17, 46, -39, 33, -63, 45, 41, 9, -7, 35, -46, -8, -33, -47, 45, 63, -33, 43, -46, 58, 9, SeosApduFactory.INS_REMOVE, -47, 110, -106, 42, 37, -35, 42, -45, 32, 25, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, -25, -35, 63, -46, -42, 47, -47, -39, 46, 33, 14, -14, -35, 63, -61, 33, SeosApduFactory.INS_PUT_DATA, 37, -46};
        h = new char[]{31689, 31645, 31619, 31619, 31679, 31653, 31646, 31647, 31618, 31650, 31672, 31646, 31630, 31627, 31620, 31617, 31705, 31652, 31673, 31664, 31687, 31672, 31638, 31644, 31616, 31643, 31641, 31655, 31695, 31670, 31693, 31673, 31646, 31643, 31635, 31652, 31682, 31666, 31638, 31644, 31616, 31643, 31641, 31655, 31695, 31669, 31672, 31595, 31432, 31424, 31454, 31427, 31424, 31467, 31498, 31459, 31427, 31451, 31454, 31427, 31424, 31451, 31482, 31483, 31448, 31454, 31426, 31453, 31451, 31449, 31692, 31620, 31647, 31621, 31643, 31633, 31643, 31616, 31647, 31645, 31647, 31632, 31636, 31619, 31708, 31667, 31681, 31682, 31684, 31692, 31621, 31616, 31617, 31643, 31634, 31651, 31653, 31644, 31642, 31634, 31638, 31639, 31639, 31646, 31619, 31643, 31652, 31688, 31649, 31619, 31643, 31636, 31672, 31651, 31622, 31646, 31645, 31619, 31644, 31636, 31644, 31648, 31671, 31643, 31643, 31637, 31690, 31617, 31656, 31661, 31622, 31644, 31651, 31657, 31618, 31641, 31645, 31724, 31694, 31652, 31643, 31619, 31646, 31639, 31639, 31638, 31634, 31642, 31644, 31639, 31637, 31643, 31643, 31671, 31648, 31644, 31636, 31644, 31619, 31645, 31646, 31622, 31651, 31672, 31636, 31643, 31619, 31649, 31667, 31670, 31682, 31683, 31638, 31644, 31635, 31636, 31643, 31638, 31639, 31636, 31643, 31638, 31670, 31682, 31680, 31664, 31633, 31645, 31643, 31640, 31638, 31644, 31640, 31638};
    }

    public i(@NotNull Context context, @NotNull String str) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = context;
        try {
            Object[] objArr = {new d.a(context).h().l(), str};
            Object objE = e.e(-267371933);
            ((Method) (objE == null ? e.a(327 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 47, (char) Color.blue(0), 1450443642, false, "b", new Class[]{d.class, String.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void d() {
        f = (char) 2170;
        j = (char) 3143;
        g = (char) 2267;
        o = (char) 47276;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] e(android.content.Context r33, int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 1493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.g.i.e(android.content.Context, int, int):java.lang.Object[]");
    }

    static void init$0() {
        $$a = new byte[]{26, -22, -76, SeosApduFactory.INS_FS_OPS};
        $$b = 84;
    }

    static void init$1() {
        $$d = new byte[]{15, 7, -128, -1, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 62, 8, 9, -12, 16, -1, -10, 14, -59, 72, 4, -16, 22, -8, 13, 4, -8, -3, 19, -66, 68, -72, SeosApduFactory.INS_AMR, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 55, 13, -4, -52, 55, -49, 57, -51, 55, -49, 56};
        $$e = 66;
    }

    static void init$2() {
        $$c = new byte[]{106, 80, 18, 39};
        $$f = 26;
    }

    private static void k(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        int i5;
        long j2;
        int i10;
        int i11;
        int length;
        byte[] bArr;
        int i12;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(e)};
            int i14 = 0;
            Object objE = e.e(1036609180);
            Class cls = Integer.TYPE;
            float f2 = 0.0f;
            if (objE == null) {
                byte b3 = (byte) 0;
                byte b4 = b3;
                objE = e.a((ViewConfiguration.getLongPressTimeout() >> 16) + 1142, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), -1683136635, false, $$g(b3, b4, (byte) (b4 | 20)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            int i15 = iIntValue == -1 ? 1 : 0;
            if (i15 != 0) {
                int i16 = $11 + 33;
                $10 = i16 % 128;
                if (i16 % 2 != 0) {
                    throw null;
                }
                byte[] bArr2 = d;
                if (bArr2 != null) {
                    int length2 = bArr2.length;
                    j2 = -4629929882874451924L;
                    byte[] bArr3 = new byte[length2];
                    int i17 = 0;
                    while (i17 < length2) {
                        int i18 = i13;
                        Object[] objArr3 = {Integer.valueOf(bArr2[i17])};
                        Object objE2 = e.e(-1408393621);
                        if (objE2 == null) {
                            int tapTimeout = 1348 - (ViewConfiguration.getTapTimeout() >> 16);
                            int i19 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 18;
                            char c2 = (char) ((TypedValue.complexToFraction(i14, f2, f2) > f2 ? 1 : (TypedValue.complexToFraction(i14, f2, f2) == f2 ? 0 : -1)) + 40574);
                            byte b5 = (byte) i14;
                            byte b10 = b5;
                            objE2 = e.a(tapTimeout, i19, c2, 174696306, false, $$g(b5, b10, (byte) (b10 | 19)), new Class[]{cls});
                        }
                        bArr3[i17] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i17++;
                        i13 = i18;
                        f2 = f2;
                        i14 = i14;
                    }
                    bArr2 = bArr3;
                } else {
                    j2 = -4629929882874451924L;
                }
                i5 = i13;
                int i20 = i14;
                float f3 = f2;
                if (bArr2 != null) {
                    $10 = ($11 + 35) % 128;
                    byte[] bArr4 = d;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(b);
                    objArr4[i20] = Integer.valueOf(i3);
                    Object objE3 = e.e(1036609180);
                    if (objE3 == null) {
                        byte b11 = (byte) i20;
                        byte b12 = b11;
                        objE3 = e.a((AudioTrack.getMaxVolume() > f3 ? 1 : (AudioTrack.getMaxVolume() == f3 ? 0 : -1)) + 1141, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 20, (char) ExpandableListView.getPackedPositionType(0L), -1683136635, false, $$g(b11, b12, (byte) (b12 | 20)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr4[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) e) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) i[i3 + ((int) (((long) b) ^ j2))]) ^ j2)) + ((int) (((long) e) ^ j2)));
                }
            } else {
                i5 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i3 + iIntValue) - 2) + ((int) (((long) b) ^ j2)) + i15;
                int i21 = c;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i21);
                objArr5[i5] = Integer.valueOf(i2);
                objArr5[0] = lVar;
                Object objE4 = e.e(-1850415226);
                if (objE4 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = b13;
                    objE4 = e.a(2157 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), KeyEvent.normalizeMetaState(0) + 20, (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 9700), 936435359, false, $$g(b13, b14, (byte) (b14 | 22)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr5 = d;
                if (bArr5 != null) {
                    int i22 = $11 + 29;
                    $10 = i22 % 128;
                    if (i22 % 2 != 0) {
                        length = bArr5.length;
                        bArr = new byte[length];
                        i12 = i5;
                    } else {
                        length = bArr5.length;
                        bArr = new byte[length];
                        i12 = 0;
                    }
                    while (i12 < length) {
                        int i23 = $11 + 123;
                        $10 = i23 % 128;
                        if (i23 % 2 != 0) {
                            bArr[i12] = (byte) (((long) bArr5[i12]) ^ j2);
                            i12 >>>= 1;
                        } else {
                            bArr[i12] = (byte) (((long) bArr5[i12]) ^ j2);
                            i12++;
                        }
                    }
                    bArr5 = bArr;
                }
                if (bArr5 != null) {
                    i10 = i5;
                    i11 = i10;
                } else {
                    i10 = i5;
                    i11 = 0;
                }
                while (true) {
                    lVar.e = i10;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    $10 = ($11 + 79) % 128;
                    if (i11 != 0) {
                        byte[] bArr6 = d;
                        int i24 = lVar.c;
                        lVar.c = i24 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i24]) ^ j2)) + s)) ^ b2));
                    } else {
                        short[] sArr = i;
                        int i25 = lVar.c;
                        lVar.c = i25 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i25]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i10 = lVar.e + 1;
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

    /* JADX WARN: Code duplicated, block: B:30:0x00db  */
    /* JADX WARN: Code duplicated, block: B:36:0x0103 A[Catch: all -> 0x01f4, TryCatch #0 {all -> 0x01f4, blocks: (B:11:0x003e, B:13:0x0051, B:15:0x0089, B:34:0x00ea, B:36:0x0103, B:38:0x0134, B:47:0x01a5, B:49:0x01b7, B:50:0x01e8, B:41:0x0147, B:43:0x0160, B:44:0x0191), top: B:79:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0132  */
    /* JADX WARN: Code duplicated, block: B:43:0x0160 A[Catch: all -> 0x01f4, TryCatch #0 {all -> 0x01f4, blocks: (B:11:0x003e, B:13:0x0051, B:15:0x0089, B:34:0x00ea, B:36:0x0103, B:38:0x0134, B:47:0x01a5, B:49:0x01b7, B:50:0x01e8, B:41:0x0147, B:43:0x0160, B:44:0x0191), top: B:79:0x003e }] */
    private static void m(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        long j2;
        int i2;
        byte b2;
        float f2;
        Object objE;
        Object objE2;
        String str2 = str;
        int i3 = $10 + 13;
        $11 = i3 % 128;
        int i4 = 2;
        Object bytes = str2;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i5 = 0;
        int i10 = iArr[0];
        byte b3 = 1;
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        char[] cArr = h;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            j2 = 0;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i14 = 0;
            while (i14 < length) {
                try {
                    byte b4 = b3;
                    Object[] objArr2 = {Integer.valueOf(cArr[i14])};
                    Object objE3 = e.e(150973853);
                    if (objE3 == null) {
                        byte b5 = (byte) i5;
                        byte b10 = b5;
                        objE3 = e.a((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1933, 20 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5, i5), (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), -1365535612, false, $$g(b5, b10, b10), new Class[]{cls});
                    }
                    cArr2[i14] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                    i14++;
                    b3 = b4;
                    bArr = bArr;
                    i5 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        } else {
            j2 = 0;
        }
        byte[] bArr2 = bArr;
        byte b11 = b3;
        char[] cArr3 = new char[i11];
        System.arraycopy(cArr, i10, cArr3, 0, i11);
        if (bArr2 != null) {
            $11 = ($10 + 109) % 128;
            char[] cArr4 = new char[i11];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i11) {
                    break;
                }
                int i16 = $10 + 25;
                $11 = i16 % 128;
                if (i16 % 2 != 0) {
                    b2 = b11;
                    if (bArr2[i15] == b2) {
                        char c3 = cArr3[i15];
                        byte b12 = b2;
                        Object[] objArr3 = new Object[i4];
                        objArr3[b12] = Integer.valueOf(c2);
                        objArr3[0] = Integer.valueOf(c3);
                        objE2 = e.e(-755456832);
                        if (objE2 == null) {
                            byte b13 = (byte) 0;
                            byte b14 = b13;
                            f2 = 0.0f;
                            objE2 = e.a(1659 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), AndroidCharacter.getMirror('0') - 29, (char) ExpandableListView.getPackedPositionGroup(j2), 1956421081, false, $$g(b13, b14, (byte) (b14 + 2)), new Class[]{cls, cls});
                        } else {
                            f2 = 0.0f;
                        }
                        cArr4[i15] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        f2 = 0.0f;
                        Object[] objArr4 = {Integer.valueOf(cArr3[i15]), Integer.valueOf(c2)};
                        objE = e.e(511204739);
                        if (objE == null) {
                            byte b15 = (byte) 0;
                            byte b16 = b15;
                            objE = e.a((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1621, (ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)) + 18, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), -1206098790, false, $$g(b15, b16, (byte) (b16 + 3)), new Class[]{cls, cls});
                        }
                        cArr4[i15] = ((Character) ((Method) objE).invoke(null, objArr4)).charValue();
                    }
                } else if (bArr2[i15] == 0) {
                    b2 = b11;
                    char c4 = cArr3[i15];
                    byte b17 = b2;
                    Object[] objArr5 = new Object[i4];
                    objArr5[b17] = Integer.valueOf(c2);
                    objArr5[0] = Integer.valueOf(c4);
                    objE2 = e.e(-755456832);
                    if (objE2 == null) {
                        byte b18 = (byte) 0;
                        byte b19 = b18;
                        f2 = 0.0f;
                        objE2 = e.a(1659 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), AndroidCharacter.getMirror('0') - 29, (char) ExpandableListView.getPackedPositionGroup(j2), 1956421081, false, $$g(b18, b19, (byte) (b19 + 2)), new Class[]{cls, cls});
                    } else {
                        f2 = 0.0f;
                    }
                    cArr4[i15] = ((Character) ((Method) objE2).invoke(null, objArr5)).charValue();
                } else {
                    f2 = 0.0f;
                    Object[] objArr6 = {Integer.valueOf(cArr3[i15]), Integer.valueOf(c2)};
                    objE = e.e(511204739);
                    if (objE == null) {
                        byte b110 = (byte) 0;
                        byte b111 = b110;
                        objE = e.a((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1621, (ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)) + 18, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), -1206098790, false, $$g(b110, b111, (byte) (b111 + 3)), new Class[]{cls, cls});
                    }
                    cArr4[i15] = ((Character) ((Method) objE).invoke(null, objArr6)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr7 = {sVar, sVar};
                Object objE4 = e.e(-258857249);
                if (objE4 == null) {
                    float f3 = f2;
                    objE4 = e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 421, (TypedValue.complexToFraction(0, f3, f3) > f3 ? 1 : (TypedValue.complexToFraction(0, f3, f3) == f3 ? 0 : -1)) + 55, (char) (1 - (SystemClock.elapsedRealtime() > j2 ? 1 : (SystemClock.elapsedRealtime() == j2 ? 0 : -1))), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr7);
                b11 = 1;
                i4 = 2;
            }
            cArr3 = cArr4;
        }
        if (i13 > 0) {
            char[] cArr5 = new char[i11];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i11);
            int i17 = i11 - i13;
            System.arraycopy(cArr5, 0, cArr3, i17, i13);
            System.arraycopy(cArr5, i13, cArr3, 0, i17);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i11];
            while (true) {
                sVar.e = i2;
                int i18 = sVar.e;
                if (i18 >= i11) {
                    break;
                }
                int i19 = $11 + 117;
                $10 = i19 % 128;
                if (i19 % 2 != 0) {
                    cArr6[i18] = cArr3[i11 >>> i18];
                    i2 = 0;
                } else {
                    cArr6[i18] = cArr3[(i11 - i18) - 1];
                    i2 = i18 + 1;
                }
            }
            cArr3 = cArr6;
        }
        if (i12 > 0) {
            sVar.e = 0;
            while (true) {
                int i20 = sVar.e;
                if (i20 >= i11) {
                    break;
                }
                cArr3[i20] = (char) (cArr3[i20] - iArr[2]);
                sVar.e = i20 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void p(short r7, int r8, byte r9, java.lang.Object[] r10) {
        /*
            int r7 = r7 + 4
            int r9 = r9 + 97
            int r8 = r8 * 4
            int r8 = 1 - r8
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.g.i.$$a
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r0
            r4 = r2
            r0 = r9
            r9 = r7
            goto L2d
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            int r7 = r7 + 1
            if (r4 != r8) goto L26
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L26:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L2d:
            int r7 = -r7
            int r7 = r7 + r0
            r0 = r9
            r9 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.g.i.p(short, int, byte, java.lang.Object[]):void");
    }

    private static void q(int i2, short s, byte b2, Object[] objArr) {
        byte[] bArr = $$d;
        int i3 = 100 - i2;
        int i4 = s * 3;
        int i5 = b2 + 4;
        byte[] bArr2 = new byte[52 - i4];
        int i10 = 51 - i4;
        int i11 = -1;
        if (bArr == null) {
            i3 = (i10 + i3) - 3;
        }
        while (true) {
            i5++;
            i11++;
            bArr2[i11] = (byte) i3;
            if (i11 == i10) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i3 = (i3 + bArr[i5]) - 3;
        }
    }

    private static void r(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        k kVar = new k();
        char[] cArr = new char[charArray.length];
        int i3 = 0;
        kVar.c = 0;
        int i4 = 2;
        char[] cArr2 = new char[2];
        while (true) {
            int i5 = kVar.c;
            if (i5 >= charArray.length) {
                objArr[0] = new String(cArr, 0, i2);
                return;
            }
            cArr2[i3] = charArray[i5];
            char c2 = 1;
            cArr2[1] = charArray[i5 + 1];
            int i10 = 58224;
            int i11 = i3;
            while (i11 < 16) {
                char c3 = cArr2[c2];
                char c4 = cArr2[i3];
                char c5 = c2;
                int i12 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) g) ^ (-6802317001536085062L))));
                int i13 = c4 >>> 5;
                int i14 = i4;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(o);
                    objArr2[i14] = Integer.valueOf(i13);
                    objArr2[c5] = Integer.valueOf(i12);
                    objArr2[i3] = Integer.valueOf(c3);
                    Object objE = e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) i3;
                        byte b3 = b2;
                        objE = e.a(2001 - ((Process.getThreadPriority(i3) + 20) >> 6), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i3, i3) + 20, (char) (ExpandableListView.getPackedPositionType(0L) + 36921), -1173732311, false, $$g(b2, b3, (byte) (b3 | 6)), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr2[c5] = cCharValue;
                    char c10 = cArr2[i3];
                    int i15 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) f) ^ (-6802317001536085062L))));
                    int i16 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(j);
                    objArr3[i14] = Integer.valueOf(i16);
                    objArr3[c5] = Integer.valueOf(i15);
                    objArr3[i3] = Integer.valueOf(c10);
                    Object objE2 = e.e(477003056);
                    if (objE2 == null) {
                        int i17 = 2001 - (ExpandableListView.getPackedPositionForGroup(i3) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i3) == 0L ? 0 : -1));
                        int bitsPerPixel = 18 - ImageFormat.getBitsPerPixel(i3);
                        int i18 = i3;
                        char cIndexOf = (char) (36920 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i18, i18));
                        byte b4 = (byte) i18;
                        byte b5 = b4;
                        objE2 = e.a(i17, bitsPerPixel, cIndexOf, -1173732311, false, $$g(b4, b5, (byte) (b5 | 6)), new Class[]{cls, cls, cls, cls});
                    }
                    cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i10 -= 40503;
                    i11++;
                    c2 = c5;
                    i4 = i14;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i19 = i4;
            char c11 = c2;
            int i20 = kVar.c;
            cArr[i20] = cArr2[0];
            cArr[i20 + 1] = cArr2[c11];
            Object[] objArr4 = new Object[i19];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = e.e(-295223994);
            if (objE3 == null) {
                objE3 = e.a((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 874, 16 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (52121 - (Process.myPid() >> 22)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i4 = i19;
            i3 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0eea  */
    /* JADX WARN: Code duplicated, block: B:135:0x0f73  */
    /* JADX WARN: Code duplicated, block: B:141:0x0f83  */
    /* JADX WARN: Code duplicated, block: B:145:0x1019  */
    /* JADX WARN: Code duplicated, block: B:147:0x102a  */
    /* JADX WARN: Code duplicated, block: B:152:0x1089  */
    @Override // com.assaabloy.mobilekeys.api.filelogger.MobileKeysLogging
    public final void startLogging() throws Throwable {
        int i2;
        Object[] objArr;
        int i3;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4;
        Context applicationContext;
        Object[] objArr5;
        Object objE;
        Object objE2;
        l = (n + 77) % 128;
        Object[] objArr6 = new Object[1];
        k((byte) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), 2070407494 - Color.alpha(0), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 170373966, (short) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), (-73) - View.resolveSize(0, 0), objArr6);
        String strIntern = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        k((byte) View.MeasureSpec.getSize(0), 2070407497 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 170373987, (short) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (-72) - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        m(false, "\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000", new int[]{0, 16, 8, 0}, objArr8);
        String strIntern3 = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        k((byte) KeyEvent.getDeadChar(0, 0), 2070407502 - (ViewConfiguration.getEdgeSlop() >> 16), Color.rgb(0, 0, 0) + 187151218, (short) (ViewConfiguration.getScrollBarSize() >> 8), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 74, objArr9);
        String strIntern4 = ((String) objArr9[0]).intern();
        Object objE3 = e.e(-985596756);
        if (objE3 == null) {
            int i4 = 1218 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
            int iResolveOpacity = 19 - Drawable.resolveOpacity(0, 0);
            char cMyPid = (char) (Process.myPid() >> 22);
            byte b2 = (byte) (-1);
            byte b3 = (byte) (b2 + 1);
            Object[] objArr10 = new Object[1];
            p(b2, b3, b3, objArr10);
            objE3 = e.a(i4, iResolveOpacity, cMyPid, 1663354293, false, (String) objArr10[0], null);
        }
        long j2 = ((Field) objE3).getLong(null);
        int i5 = 3;
        if (j2 == -1 || j2 + 1875 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            i2 = 2;
            try {
                Object[] objArr11 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -1540998867};
                Object objE4 = e.e(249143945);
                if (objE4 == null) {
                    int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1217;
                    int packedPositionType = 19 - ExpandableListView.getPackedPositionType(r10);
                    char cMyTid = (char) (Process.myTid() >> 22);
                    byte b4 = (byte) (-1);
                    byte b5 = (byte) (b4 + 1);
                    Object[] objArr12 = new Object[1];
                    p(b4, b5, (byte) (b5 + 1), objArr12);
                    String str = (String) objArr12[0];
                    Class cls = Integer.TYPE;
                    objE4 = e.a(offsetBefore, packedPositionType, cMyTid, -1463968880, false, str, new Class[]{cls, cls, cls});
                }
                objArr = (Object[]) ((Method) objE4).invoke(null, objArr11);
                Object objE5 = e.e(-981902672);
                if (objE5 == null) {
                    int trimmedLength = 1217 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19;
                    char c2 = (char) (1 - (SystemClock.elapsedRealtime() > r10 ? 1 : (SystemClock.elapsedRealtime() == r10 ? 0 : -1)));
                    byte b10 = (byte) (-1);
                    Object[] objArr13 = new Object[1];
                    p(b10, (byte) (b10 + 1), (byte) $$a.length, objArr13);
                    objE5 = e.a(trimmedLength, scrollDefaultDelay, c2, 1662870441, false, (String) objArr13[0], null);
                }
                ((Field) objE5).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE6 = e.e(-985596756);
                    if (objE6 == null) {
                        int iIndexOf = 1216 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                        int pressedStateDuration = 19 - (ViewConfiguration.getPressedStateDuration() >> 16);
                        char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                        byte b11 = (byte) (-1);
                        byte b12 = (byte) (b11 + 1);
                        i3 = 0;
                        Object[] objArr14 = new Object[1];
                        p(b11, b12, b12, objArr14);
                        objE6 = e.a(iIndexOf, pressedStateDuration, maxKeyCode, 1663354293, false, (String) objArr14[0], null);
                    } else {
                        i3 = 0;
                    }
                    ((Field) objE6).set(null, lValueOf);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        } else {
            Object objE7 = e.e(-981902672);
            if (objE7 == null) {
                int jumpTapTimeout = 1217 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                int i10 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 18;
                char cBlue = (char) Color.blue(0);
                byte b13 = (byte) (-1);
                i2 = 2;
                Object[] objArr15 = new Object[1];
                p(b13, (byte) (b13 + 1), (byte) $$a.length, objArr15);
                objE7 = e.a(jumpTapTimeout, i10, cBlue, 1662870441, false, (String) objArr15[0], null);
            } else {
                i2 = 2;
            }
            Object[] objArr16 = (Object[]) ((Field) objE7).get(null);
            objArr = new Object[10];
            objArr[4] = new int[]{i};
            objArr[8] = new int[]{i};
            objArr[9] = new int[1];
            int i11 = ((int[]) objArr16[4])[0];
            int i12 = ((int[]) objArr16[8])[0];
            String str2 = (String) objArr16[5];
            String str3 = (String) objArr16[3];
            String str4 = (String) objArr16[7];
            String str5 = (String) objArr16[1];
            String str6 = (String) objArr16[0];
            String str7 = (String) objArr16[6];
            String str8 = (String) objArr16[i2];
            objArr[5] = str2;
            objArr[3] = str3;
            objArr[7] = str4;
            objArr[1] = str5;
            objArr[0] = str6;
            objArr[6] = str7;
            objArr[i2] = str8;
            int iIdentityHashCode = System.identityHashCode(this);
            int i13 = ~((-402656353) | iIdentityHashCode);
            int i14 = (((10163730 + ((553992988 | i13) * (-476))) + (i13 * 952)) + ((~((~iIdentityHashCode) | (-402656353))) * 476)) - 1540998867;
            int i15 = (i14 << 13) ^ i14;
            int i16 = i15 ^ (i15 >>> 17);
            ((int[]) objArr[9])[0] = i16 ^ (i16 << 5);
            i3 = 0;
            i5 = 3;
        }
        if (((int[]) objArr[4])[i3] != ((int[]) objArr[8])[i3]) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr[5]);
            arrayList.add((String) objArr[3]);
            arrayList.add((String) objArr[7]);
            arrayList.add((String) objArr[1]);
            arrayList.add((String) objArr[0]);
            arrayList.add((String) objArr[6]);
            arrayList.add((String) objArr[2]);
            throw null;
        }
        Object[] objArr17 = new Object[10];
        int[] iArr = new int[1];
        objArr17[4] = iArr;
        int[] iArr2 = new int[1];
        objArr17[8] = iArr2;
        objArr17[9] = new int[1];
        int i17 = ((int[]) objArr[9])[i3];
        int i18 = ((int[]) objArr[4])[i3];
        int i19 = ((int[]) objArr[8])[i3];
        String str9 = (String) objArr[5];
        String str10 = (String) objArr[i5];
        String str11 = (String) objArr[7];
        String str12 = (String) objArr[1];
        String str13 = (String) objArr[i3];
        String str14 = (String) objArr[6];
        String str15 = (String) objArr[i2];
        iArr[i3] = i18;
        iArr2[i3] = i19;
        objArr17[5] = str9;
        objArr17[i5] = str10;
        objArr17[7] = str11;
        objArr17[1] = str12;
        objArr17[i3] = str13;
        objArr17[6] = str14;
        objArr17[i2] = str15;
        int priority = Thread.currentThread().getPriority();
        int i20 = i17 + 1793211846 + (((~(priority | 464770843)) | (-532152192)) * 305) + (((~((~priority) | 464770843)) | (-523598184)) * 305);
        int i21 = (i20 << 13) ^ i20;
        int i22 = i21 ^ (i21 >>> 17);
        ((int[]) objArr17[9])[i3] = i22 ^ (i22 << 5);
        Object objE8 = e.e(-1809090998);
        if (objE8 == null) {
            int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1293;
            int iLastIndexOf = 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
            char gidForName = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1);
            byte b14 = (byte) (-1);
            Object[] objArr18 = new Object[1];
            p(b14, (byte) (b14 + 1), (byte) $$a.length, objArr18);
            objE8 = e.a(minimumFlingVelocity, iLastIndexOf, gidForName, 844058451, false, (String) objArr18[i3], null);
        }
        long j3 = ((Field) objE8).getLong(null);
        if (j3 == -1 || j3 + 1888 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            int iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
            Object[] objArr19 = new Object[i2];
            objArr19[1] = 835673403;
            objArr19[0] = Integer.valueOf(iIntValue);
            Object objE9 = e.e(1971195958);
            if (objE9 == null) {
                int iIndexOf2 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1294;
                int iMakeMeasureSpec = 19 - View.MeasureSpec.makeMeasureSpec(0, 0);
                char c3 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                byte b15 = (byte) (-1);
                byte b16 = (byte) (b15 + 1);
                Object[] objArr20 = new Object[1];
                p(b15, b16, (byte) (b16 + 1), objArr20);
                String str16 = (String) objArr20[0];
                Class cls2 = Integer.TYPE;
                objE9 = e.a(iIndexOf2, iMakeMeasureSpec, c3, -753260241, false, str16, new Class[]{cls2, cls2});
            }
            objArr2 = (Object[]) ((Method) objE9).invoke(null, objArr19);
            Object objE10 = e.e(-1812785082);
            if (objE10 == null) {
                int iIndexOf3 = 1292 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                int iCombineMeasuredStates = 19 - View.combineMeasuredStates(0, 0);
                char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                byte b17 = (byte) (-1);
                byte b18 = (byte) (b17 + 1);
                Object[] objArr21 = new Object[1];
                p(b17, b18, b18, objArr21);
                objE10 = e.a(iIndexOf3, iCombineMeasuredStates, cLastIndexOf, 899096927, false, (String) objArr21[0], null);
            }
            ((Field) objE10).set(null, objArr2);
            try {
                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE11 = e.e(-1809090998);
                if (objE11 == null) {
                    int scrollDefaultDelay2 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1293;
                    int iLastIndexOf2 = 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                    char c4 = (char) (1 - (SystemClock.elapsedRealtimeNanos() > r10 ? 1 : (SystemClock.elapsedRealtimeNanos() == r10 ? 0 : -1)));
                    byte b19 = (byte) (-1);
                    Object[] objArr22 = new Object[1];
                    p(b19, (byte) (b19 + 1), (byte) $$a.length, objArr22);
                    objE11 = e.a(scrollDefaultDelay2, iLastIndexOf2, c4, 844058451, false, (String) objArr22[0], null);
                }
                ((Field) objE11).set(null, lValueOf2);
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        } else {
            l = (n + 115) % 128;
            Object objE12 = e.e(-1812785082);
            if (objE12 == null) {
                int i23 = i3;
                int iIndexOf4 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i23, i23) + 1293;
                int i24 = (ViewConfiguration.getScrollFriction() > r7 ? 1 : (ViewConfiguration.getScrollFriction() == r7 ? 0 : -1)) + 18;
                char cAxisFromString = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                byte b20 = (byte) (-1);
                byte b21 = (byte) (b20 + 1);
                Object[] objArr23 = new Object[1];
                p(b20, b21, b21, objArr23);
                objE12 = e.a(iIndexOf4, i24, cAxisFromString, 899096927, false, (String) objArr23[0], null);
            }
            Object[] objArr24 = (Object[]) ((Field) objE12).get(null);
            objArr2 = new Object[i5];
            objArr2[0] = new int[]{i};
            objArr2[1] = new int[]{i};
            objArr2[i2] = new int[1];
            int i25 = ((int[]) objArr24[0])[0];
            int i26 = ((int[]) objArr24[1])[0];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i27 = (-923758324) + (((~(265862865 | iIdentityHashCode2)) | 223884481) * (-502)) + ((~((~iIdentityHashCode2) | 1073266687)) * (-502)) + (((~(iIdentityHashCode2 | (-849382207))) | 265862865) * 502) + 835673403;
            int i28 = (i27 << 13) ^ i27;
            int i29 = i28 ^ (i28 >>> 17);
            ((int[]) objArr2[i2])[0] = i29 ^ (i29 << 5);
        }
        Object obj = objArr2[1];
        int i30 = ((int[]) obj)[0];
        Object obj2 = objArr2[0];
        int i31 = ((int[]) obj2)[0];
        if (i31 == i30) {
            Object[] objArr25 = {new int[1], new int[1], new int[1]};
            int i32 = ((int[]) objArr2[2])[0];
            int i33 = ((int[]) obj2)[0];
            int i34 = ((int[]) obj)[0];
            ((int[]) objArr25[0])[0] = i33;
            ((int[]) objArr25[1])[0] = i34;
            int i35 = ~(System.identityHashCode(this) | (-159669527));
            int i36 = i32 + (((53343808 + (((-743188868) | i35) * (-220))) + ((i35 | 25187348) * 220)) - 1008867444);
            int i37 = (i36 << 13) ^ i36;
            int i38 = i37 ^ (i37 >>> 17);
            ((int[]) objArr25[2])[0] = i38 ^ (i38 << 5);
        } else {
            Toast.makeText((Context) null, i31 / (((i31 - 1) * i31) % 2), 0).show();
            Object[] objArr26 = {new int[1], new int[1], new int[1]};
            int i39 = ((int[]) objArr2[2])[0];
            int i40 = ((int[]) objArr2[0])[0];
            int i41 = ((int[]) objArr2[1])[0];
            ((int[]) objArr26[0])[0] = i40;
            ((int[]) objArr26[1])[0] = i41;
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i42 = i39 + (((~(735721439 | iFreeMemory)) | 152175170) * 449) + 995614920 + (((~((~iFreeMemory) | 735721439)) | 152175170) * 449);
            int i43 = i42 ^ (i42 << 13);
            int i44 = i43 ^ (i43 >>> 17);
            ((int[]) objArr26[2])[0] = i44 ^ (i44 << 5);
        }
        Object objE13 = e.e(1248209080);
        if (objE13 == null) {
            int i45 = 1106 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
            int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 18;
            char pressedStateDuration2 = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 3186);
            byte b22 = (byte) (-1);
            byte b23 = (byte) (b22 + 1);
            Object[] objArr27 = new Object[1];
            p(b22, b23, b23, objArr27);
            objE13 = e.a(i45, iKeyCodeFromString, pressedStateDuration2, -335408735, false, (String) objArr27[0], null);
        }
        long j4 = ((Field) objE13).getLong(null);
        if (j4 == -1 || j4 + 1853 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr28 = new Object[1];
            k((byte) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 2070407493 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 170374019 - (SystemClock.elapsedRealtime() > r10 ? 1 : (SystemClock.elapsedRealtime() == r10 ? 0 : -1)), (short) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) - 73, objArr28);
            Class<?> cls3 = Class.forName(((String) objArr28[0]).intern());
            Object[] objArr29 = new Object[1];
            k((byte) ExpandableListView.getPackedPositionGroup(r10), (ExpandableListView.getPackedPositionForGroup(0) > r10 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r10 ? 0 : -1)) + 2070407496, 170374044 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (short) Drawable.resolveOpacity(0, 0), (-72) - (Process.getElapsedCpuTime() > r10 ? 1 : (Process.getElapsedCpuTime() == r10 ? 0 : -1)), objArr29);
            Context applicationContext2 = (Context) cls3.getMethod(((String) objArr29[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                applicationContext2 = ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext();
            }
            int iIntValue2 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
            l = (n + 43) % 128;
            try {
                Object[] objArr30 = {applicationContext2, Integer.valueOf(iIntValue2), 0, 2062691602};
                byte[] bArr = $$d;
                byte b24 = bArr[5];
                Object[] objArr31 = new Object[1];
                q(b24, (byte) (b24 - 1), bArr[3], objArr31);
                Class<?> cls4 = Class.forName((String) objArr31[0]);
                Object[] objArr32 = new Object[1];
                q((byte) ($$e & 15), (byte) (bArr[29] - 1), (byte) 50, objArr32);
                String str17 = (String) objArr32[0];
                Object[] objArr33 = new Object[1];
                r("ヮࠋ肙\ueb1a4鿼窢\uf48fᖘ諍憣︬琦\uf839㯓\udbf8ꉝ璟憣︬ຕ\uea46⳥Ɇ", (ViewConfiguration.getJumpTapTimeout() >> 16) + 23, objArr33);
                Class<?> cls5 = Class.forName((String) objArr33[0]);
                Class cls6 = Integer.TYPE;
                objArr3 = (Object[]) cls4.getMethod(str17, cls5, cls6, cls6, cls6).invoke(null, objArr30);
                if (applicationContext2 != null) {
                    Object objE14 = e.e(1250979643);
                    if (objE14 == null) {
                        int i46 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1105;
                        int iRgb = (-16777198) - Color.rgb(0, 0, 0);
                        char jumpTapTimeout2 = (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 3186);
                        byte b25 = (byte) (-1);
                        byte b26 = (byte) (b25 + 1);
                        Object[] objArr34 = new Object[1];
                        p(b25, b26, (byte) (b26 + 3), objArr34);
                        objE14 = e.a(i46, iRgb, jumpTapTimeout2, -319531486, false, (String) objArr34[0], null);
                    }
                    ((Field) objE14).set(null, objArr3);
                    try {
                        Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE15 = e.e(1248209080);
                        if (objE15 == null) {
                            int pressedStateDuration3 = (ViewConfiguration.getPressedStateDuration() >> 16) + 1105;
                            int iIndexOf5 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                            char offsetAfter = (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 3186);
                            byte b27 = (byte) (-1);
                            byte b28 = (byte) (b27 + 1);
                            Object[] objArr35 = new Object[1];
                            p(b27, b28, b28, objArr35);
                            objE15 = e.a(pressedStateDuration3, iIndexOf5, offsetAfter, -335408735, false, (String) objArr35[0], null);
                        }
                        ((Field) objE15).set(null, lValueOf3);
                    } catch (Exception unused3) {
                        throw new RuntimeException();
                    }
                }
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 == null) {
                    throw th3;
                }
                throw cause2;
            }
        } else {
            n = (l + 11) % 128;
            Object objE16 = e.e(1250979643);
            if (objE16 == null) {
                int i47 = 1106 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                int gidForName2 = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                char cResolveOpacity = (char) (Drawable.resolveOpacity(0, 0) + 3186);
                byte b29 = (byte) (-1);
                byte b30 = (byte) (b29 + 1);
                Object[] objArr36 = new Object[1];
                p(b29, b30, (byte) (b30 + 3), objArr36);
                objE16 = e.a(i47, gidForName2, cResolveOpacity, -319531486, false, (String) objArr36[0], null);
            }
            Object[] objArr37 = (Object[]) ((Field) objE16).get(null);
            objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i48 = ((int[]) objArr37[0])[0];
            int i49 = ((int[]) objArr37[1])[0];
            String str18 = (String) objArr37[2];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i50 = ~((-777835051) | iUptimeMillis);
            int i51 = 677528292 + ((39633408 | i50) * (-280)) + ((i50 | (~(50121605 | iUptimeMillis))) * 140);
            int i52 = ~((-738201643) | iUptimeMillis);
            int i53 = ~iUptimeMillis;
            int i54 = i51 + (((~(i53 | 788323247)) | i52 | (~((-39633409) | i53))) * 140) + 2062691602;
            int i55 = (i54 << 13) ^ i54;
            int i56 = i55 ^ (i55 >>> 17);
            ((int[]) objArr3[3])[0] = i56 ^ (i56 << 5);
        }
        int i57 = ((int[]) objArr3[1])[0];
        int i58 = ((int[]) objArr3[0])[0];
        if (i58 != i57) {
            throw new RuntimeException(String.valueOf(i58));
        }
        Object[] objArr38 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i59 = ((int[]) objArr3[3])[0];
        int i60 = ((int[]) objArr3[0])[0];
        int i61 = ((int[]) objArr3[1])[0];
        String str19 = (String) objArr3[2];
        int iIdentityHashCode3 = System.identityHashCode(this);
        int i62 = i59 + 2088852408 + (((~((~iIdentityHashCode3) | (-78097))) | (~(717224927 | iIdentityHashCode3))) * (-302)) + ((~((-78097) | iIdentityHashCode3)) * (-604)) + (((~(iIdentityHashCode3 | 717146831)) | 706658314) * 302);
        int i63 = (i62 << 13) ^ i62;
        int i64 = i63 ^ (i63 >>> 17);
        ((int[]) objArr38[3])[0] = i64 ^ (i64 << 5);
        Object objE17 = e.e(1250056122);
        if (objE17 == null) {
            int absoluteGravity = 1105 - Gravity.getAbsoluteGravity(0, 0);
            int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 19;
            char c5 = (char) (3187 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
            byte b31 = (byte) (-1);
            byte b32 = (byte) (b31 + 1);
            Object[] objArr39 = new Object[1];
            p(b31, b32, (byte) (b32 + 2), objArr39);
            objE17 = e.a(absoluteGravity, modifierMetaStateMask, c5, -320442717, false, (String) objArr39[0], null);
        }
        long j5 = ((Field) objE17).getLong(null);
        if (j5 == -1 || j5 + 1993 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr40 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 230361662};
            Object[] objArr41 = new Object[1];
            k((byte) KeyEvent.getDeadChar(0, 0), Color.alpha(0) + 2070407496, 170374062 - ((Process.getThreadPriority(0) + 20) >> 6), (short) (Process.myPid() >> 22), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) - 73, objArr41);
            Class<?> cls7 = Class.forName(((String) objArr41[0]).intern());
            byte b33 = (byte) ($$d[5] - 1);
            Object[] objArr42 = new Object[1];
            q(b33, (byte) (b33 | 17), (byte) 50, objArr42);
            String str20 = (String) objArr42[0];
            Class cls8 = Integer.TYPE;
            objArr4 = (Object[]) cls7.getMethod(str20, cls8, cls8).invoke(null, objArr40);
            Object objE18 = e.e(1255597248);
            if (objE18 == null) {
                int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 1105;
                int i65 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 18;
                char c10 = (char) (3187 - (SystemClock.elapsedRealtime() > r10 ? 1 : (SystemClock.elapsedRealtime() == r10 ? 0 : -1)));
                byte b34 = (byte) (-1);
                byte b35 = (byte) (b34 + 1);
                Object[] objArr43 = new Object[1];
                p(b34, b35, (byte) (b35 | 8), objArr43);
                objE18 = e.a(edgeSlop, i65, c10, -323822119, false, (String) objArr43[0], null);
            }
            ((Field) objE18).set(null, objArr4);
            try {
                Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE19 = e.e(1250056122);
                if (objE19 == null) {
                    int mode = 1105 - View.MeasureSpec.getMode(0);
                    int iIndexOf6 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 3187);
                    byte b36 = (byte) (-1);
                    byte b37 = (byte) (b36 + 1);
                    Object[] objArr44 = new Object[1];
                    p(b36, b37, (byte) (b37 + 2), objArr44);
                    objE19 = e.a(mode, iIndexOf6, cIndexOf, -320442717, false, (String) objArr44[0], null);
                }
                ((Field) objE19).set(null, lValueOf4);
            } catch (Exception unused4) {
                throw new RuntimeException();
            }
        } else {
            l = (n + 55) % 128;
            Object objE20 = e.e(1255597248);
            if (objE20 == null) {
                int iMakeMeasureSpec2 = 1105 - View.MeasureSpec.makeMeasureSpec(0, 0);
                int mode2 = View.MeasureSpec.getMode(0) + 18;
                char packedPositionGroup = (char) (ExpandableListView.getPackedPositionGroup(r10) + 3186);
                byte b38 = (byte) (-1);
                byte b39 = (byte) (b38 + 1);
                Object[] objArr45 = new Object[1];
                p(b38, b39, (byte) (b39 | 8), objArr45);
                objE20 = e.a(iMakeMeasureSpec2, mode2, packedPositionGroup, -323822119, false, (String) objArr45[0], null);
            }
            Object[] objArr46 = (Object[]) ((Field) objE20).get(null);
            objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i66 = ((int[]) objArr46[0])[0];
            int i67 = ((int[]) objArr46[1])[0];
            String str21 = (String) objArr46[2];
            int i68 = ~((int) Process.getStartElapsedRealtime());
            int i69 = 1631802044 + ((~((-35651677) | i68)) * 52) + (((~(768141187 | i68)) | (~(40427742 | i68)) | (-803792864)) * (-52)) + (((~(i68 | (-768141188))) | 4776066) * 52) + 230361662;
            int i70 = (i69 << 13) ^ i69;
            int i71 = i70 ^ (i70 >>> 17);
            ((int[]) objArr4[3])[0] = i71 ^ (i71 << 5);
        }
        if (((int[]) objArr4[0])[0] != ((int[]) objArr4[1])[0]) {
            new ArrayList().add((String) objArr4[2]);
            throw null;
        }
        Object[] objArr47 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i72 = ((int[]) objArr4[3])[0];
        int i73 = ((int[]) objArr4[0])[0];
        int i74 = ((int[]) objArr4[1])[0];
        String str22 = (String) objArr4[2];
        int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
        int i75 = ~iFreeMemory2;
        int i76 = i72 + 295076880 + (((~((-1018873629) | i75)) | (~(291160183 | i75))) * (-867)) + (((~((-1018873629) | iFreeMemory2)) | 748685064 | (~(291160183 | iFreeMemory2))) * (-1734)) + (((~(iFreeMemory2 | 1039845247)) | (~(i75 | (-748685065))) | (~((-270188565) | iFreeMemory2))) * 867);
        int i77 = (i76 << 13) ^ i76;
        int i78 = i77 ^ (i77 >>> 17);
        ((int[]) objArr47[3])[0] = i78 ^ (i78 << 5);
        l = (n + 83) % 128;
        Object objE21 = e.e(1249132601);
        if (objE21 == null) {
            int packedPositionType2 = 1105 - ExpandableListView.getPackedPositionType(r10);
            int scrollDefaultDelay3 = 18 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
            char c11 = (char) (3187 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
            byte b40 = (byte) (-1);
            byte b41 = (byte) (b40 + 1);
            Object[] objArr48 = new Object[1];
            p(b40, b41, (byte) (b41 + 1), objArr48);
            objE21 = e.a(packedPositionType2, scrollDefaultDelay3, c11, -334464736, false, (String) objArr48[0], null);
        }
        long j10 = ((Field) objE21).getLong(null);
        if (j10 != -1) {
            n = (l + 105) % 128;
            if (j10 + 1962 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                n = (l + 57) % 128;
                Object objE22 = e.e(1251903164);
                if (objE22 == null) {
                    int iIndexOf7 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                    int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 18;
                    char maximumFlingVelocity = (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 3186);
                    byte b42 = (byte) (-1);
                    Object[] objArr49 = new Object[1];
                    p(b42, (byte) (b42 + 1), (byte) $$a.length, objArr49);
                    objE22 = e.a(iIndexOf7, touchSlop, maximumFlingVelocity, -319111259, false, (String) objArr49[0], null);
                }
                Object[] objArr50 = (Object[]) ((Field) objE22).get(null);
                objArr5 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i79 = ((int[]) objArr50[0])[0];
                int i80 = ((int[]) objArr50[1])[0];
                String str23 = (String) objArr50[2];
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                int i81 = ~iMaxMemory;
                int i82 = 1803797092 + (((~(331767542 | i81)) | 68788488) * 184) + ((iMaxMemory | 4610128) * (-184)) + ((~((-395945903) | i81)) * 184) + 1365521297;
                int i83 = (i82 << 13) ^ i82;
                int i84 = i83 ^ (i83 >>> 17);
                ((int[]) objArr5[3])[0] = i84 ^ (i84 << 5);
            } else {
                Object[] objArr51 = new Object[1];
                k((byte) (ViewConfiguration.getJumpTapTimeout() >> 16), 2070407494 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getWindowTouchSlop() >> 8) + 170374018, (short) Color.alpha(0), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) - 73, objArr51);
                Class<?> cls9 = Class.forName(((String) objArr51[0]).intern());
                Object[] objArr52 = new Object[1];
                k((byte) ((Process.getElapsedCpuTime() > r10 ? 1 : (Process.getElapsedCpuTime() == r10 ? 0 : -1)) - 1), 2070407496 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 170374044 - View.MeasureSpec.getSize(0), (short) Color.argb(0, 0, 0, 0), (-74) - ((byte) KeyEvent.getModifierMetaStateMask()), objArr52);
                applicationContext = (Context) cls9.getMethod(((String) objArr52[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                }
                Object[] objArr53 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1365521297};
                byte[] bArr2 = $$d;
                byte b43 = (byte) 50;
                Object[] objArr54 = new Object[1];
                q(bArr2[5], bArr2[12], b43, objArr54);
                Class<?> cls10 = Class.forName((String) objArr54[0]);
                Object[] objArr55 = new Object[1];
                q((byte) ($$e & 15), (byte) (bArr2[29] - 1), b43, objArr55);
                String str24 = (String) objArr55[0];
                Object[] objArr56 = new Object[1];
                r("ヮࠋ肙\ueb1a4鿼窢\uf48fᖘ諍憣︬琦\uf839㯓\udbf8ꉝ璟憣︬ຕ\uea46⳥Ɇ", 24 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr56);
                Class<?> cls11 = Class.forName((String) objArr56[0]);
                Class cls12 = Integer.TYPE;
                objArr5 = (Object[]) cls10.getMethod(str24, cls11, cls12, cls12).invoke(null, objArr53);
                if (applicationContext != null) {
                    l = (n + 25) % 128;
                    objE = e.e(1251903164);
                    if (objE == null) {
                        int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                        int offsetBefore2 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        char cIndexOf2 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                        byte b44 = (byte) (-1);
                        Object[] objArr57 = new Object[1];
                        p(b44, (byte) (b44 + 1), (byte) $$a.length, objArr57);
                        objE = e.a(capsMode, offsetBefore2, cIndexOf2, -319111259, false, (String) objArr57[0], null);
                    }
                    ((Field) objE).set(null, objArr5);
                    try {
                        Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE2 = e.e(1249132601);
                        if (objE2 == null) {
                            int scrollBarSize = 1105 - (ViewConfiguration.getScrollBarSize() >> 8);
                            int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 18;
                            char cMakeMeasureSpec = (char) (3186 - View.MeasureSpec.makeMeasureSpec(0, 0));
                            byte b45 = (byte) (-1);
                            byte b46 = (byte) (b45 + 1);
                            Object[] objArr58 = new Object[1];
                            p(b45, b46, (byte) (b46 + 1), objArr58);
                            objE2 = e.a(scrollBarSize, threadPriority, cMakeMeasureSpec, -334464736, false, (String) objArr58[0], null);
                        }
                        ((Field) objE2).set(null, lValueOf5);
                    } catch (Exception unused5) {
                        throw new RuntimeException();
                    }
                }
            }
        } else {
            Object[] objArr59 = new Object[1];
            k((byte) (ViewConfiguration.getJumpTapTimeout() >> 16), 2070407494 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getWindowTouchSlop() >> 8) + 170374018, (short) Color.alpha(0), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) - 73, objArr59);
            Class<?> cls13 = Class.forName(((String) objArr59[0]).intern());
            Object[] objArr510 = new Object[1];
            k((byte) ((Process.getElapsedCpuTime() > r10 ? 1 : (Process.getElapsedCpuTime() == r10 ? 0 : -1)) - 1), 2070407496 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 170374044 - View.MeasureSpec.getSize(0), (short) Color.argb(0, 0, 0, 0), (-74) - ((byte) KeyEvent.getModifierMetaStateMask()), objArr510);
            applicationContext = (Context) cls13.getMethod(((String) objArr510[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            Object[] objArr511 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1365521297};
            byte[] bArr3 = $$d;
            byte b47 = (byte) 50;
            Object[] objArr512 = new Object[1];
            q(bArr3[5], bArr3[12], b47, objArr512);
            Class<?> cls14 = Class.forName((String) objArr512[0]);
            Object[] objArr513 = new Object[1];
            q((byte) ($$e & 15), (byte) (bArr3[29] - 1), b47, objArr513);
            String str25 = (String) objArr513[0];
            Object[] objArr514 = new Object[1];
            r("ヮࠋ肙\ueb1a4鿼窢\uf48fᖘ諍憣︬琦\uf839㯓\udbf8ꉝ璟憣︬ຕ\uea46⳥Ɇ", 24 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr514);
            Class<?> cls15 = Class.forName((String) objArr514[0]);
            Class cls16 = Integer.TYPE;
            objArr5 = (Object[]) cls14.getMethod(str25, cls15, cls16, cls16).invoke(null, objArr511);
            if (applicationContext != null) {
                l = (n + 25) % 128;
                objE = e.e(1251903164);
                if (objE == null) {
                    int capsMode2 = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                    int offsetBefore3 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    char cIndexOf3 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                    byte b48 = (byte) (-1);
                    Object[] objArr515 = new Object[1];
                    p(b48, (byte) (b48 + 1), (byte) $$a.length, objArr515);
                    objE = e.a(capsMode2, offsetBefore3, cIndexOf3, -319111259, false, (String) objArr515[0], null);
                }
                ((Field) objE).set(null, objArr5);
                Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE2 = e.e(1249132601);
                if (objE2 == null) {
                    int scrollBarSize2 = 1105 - (ViewConfiguration.getScrollBarSize() >> 8);
                    int threadPriority2 = ((Process.getThreadPriority(0) + 20) >> 6) + 18;
                    char cMakeMeasureSpec2 = (char) (3186 - View.MeasureSpec.makeMeasureSpec(0, 0));
                    byte b49 = (byte) (-1);
                    byte b410 = (byte) (b49 + 1);
                    Object[] objArr516 = new Object[1];
                    p(b49, b410, (byte) (b410 + 1), objArr516);
                    objE2 = e.a(scrollBarSize2, threadPriority2, cMakeMeasureSpec2, -334464736, false, (String) objArr516[0], null);
                }
                ((Field) objE2).set(null, lValueOf6);
            }
        }
        if (((int[]) objArr5[0])[0] != ((int[]) objArr5[1])[0]) {
            throw null;
        }
        Object[] objArr60 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i85 = ((int[]) objArr5[3])[0];
        int i86 = ((int[]) objArr5[0])[0];
        int i87 = ((int[]) objArr5[1])[0];
        String str26 = (String) objArr5[2];
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int i88 = (~((-314151880) | startElapsedRealtime)) | 278926021;
        int i89 = ~((~startElapsedRealtime) | 448787423);
        int i90 = i85 + (-1321042862) + ((i88 | i89) * (-470)) + (((~(startElapsedRealtime | (-35225859))) | i89) * 470);
        int i91 = (i90 << 13) ^ i90;
        int i92 = i91 ^ (i91 >>> 17);
        ((int[]) objArr60[3])[0] = i92 ^ (i92 << 5);
        l = (n + 33) % 128;
        Object objE23 = e.e(-431264093);
        if (objE23 == null) {
            objE23 = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 329, 46 - ExpandableListView.getPackedPositionGroup(r10), (char) ((-1) - ExpandableListView.getPackedPositionChild(r10)), 1076844474, false, "c", new Class[0]);
        }
        ((Method) objE23).invoke(null, null);
    }

    @Override // com.assaabloy.mobilekeys.api.filelogger.MobileKeysLogging
    @NotNull
    public final Log4keysReport stopLogging() throws Throwable {
        int i2 = n + 99;
        l = i2 % 128;
        int i3 = i2 % 2;
        Context context = this.a;
        try {
            if (i3 == 0) {
                Object[] objArr = {context};
                Object objE = e.e(-930381656);
                if (objE == null) {
                    objE = e.a(328 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 45 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), 1861204401, false, "d", new Class[]{Context.class});
                }
                return (Log4keysReport) ((Method) objE).invoke(null, objArr);
            }
            Object[] objArr2 = {context};
            Object objE2 = e.e(-930381656);
            if (objE2 == null) {
                objE2 = e.a(328 - View.MeasureSpec.getSize(0), 47 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (Process.myPid() >> 22), 1861204401, false, "d", new Class[]{Context.class});
            }
            Log4keysReport log4keysReport = (Log4keysReport) ((Method) objE2).invoke(null, objArr2);
            int i4 = 85 / 0;
            return log4keysReport;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
