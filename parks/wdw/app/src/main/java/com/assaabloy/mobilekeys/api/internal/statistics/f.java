package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.Region;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class f implements h {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int b;
    private static int c;
    private static byte[] d;
    private static int e;
    private static long f;
    private static int g;
    private static short[] h;
    private static int i;

    @NotNull
    private final Log4KeysLogger a;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r6, int r7, int r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.f.$$c
            int r6 = 122 - r6
            int r7 = r7 * 3
            int r7 = 3 - r7
            int r8 = r8 * 3
            int r8 = r8 + 1
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2d
        L15:
            r3 = r2
        L16:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2d:
            int r6 = r6 + r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.f.$$e(short, int, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        g = 0;
        i = 1;
        e = 1934696725;
        b = 1280141396;
        c = -1497505516;
        d = new byte[]{-97, 46, 119, -128, 42, -43, 42, 0, SeosApduFactory.INS_FS_OPS, 56, -42, 103, -40, -29, -50, 119, -54, -22, 42, 37, -44, -45, -45, -47, 37, -33, 36, 37, 105, -40, -108, 42, 37, -61, 61, 105, -100, -41, 45, 46, 61, -63, 13, -71, 46, 119, -128, 42, 37, -61, 61, 105, -112, -38, 37, 62, -95, 32, 42, -39, 42, -120, -35, 104, -27, -43, 38, 45, -42, 44, -34, 63, -47, 45, 27, -27, -43, -45, 44, 17, -105, 39, -41, 41, 22, -32, -61, 35, 26};
        f = -5254354894529977845L;
    }

    public f() throws Throwable {
        try {
            Object[] objArr = {f.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.a = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTapTimeout() >> 16) + 704, ((Process.getThreadPriority(0) + 20) >> 6) + 42, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 4771), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void init$0() {
        $$a = new byte[]{54, -75, 23, 102};
        $$b = 192;
    }

    static void init$1() {
        $$c = new byte[]{44, -21, -35, 109};
        $$d = 16;
    }

    private static void j(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        int i5;
        int i10;
        long j;
        int i11;
        int i12;
        int i13;
        com.e.b.l lVar = new com.e.b.l();
        StringBuilder sb = new StringBuilder();
        try {
            int i14 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(b)};
            int i15 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            char c2 = '0';
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 0;
                objE = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionType(0L) + 1142, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19, (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), -1683136635, false, $$e((byte) ($$d | 6), b3, b3), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + 117) % 128;
                i5 = 1;
            } else {
                i5 = 0;
            }
            if (i5 != 0) {
                byte[] bArr = d;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i16 = 0;
                    j = -4629929882874451924L;
                    while (i16 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i16])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            i13 = i14;
                            byte b4 = (byte) i15;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c2) + 1349, 19 - Color.blue(i15), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c2) + 40575), 174696306, false, $$e((byte) (-$$c[i13]), b4, b4), new Class[]{cls});
                        } else {
                            i13 = i14;
                        }
                        bArr2[i16] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i16++;
                        i14 = i13;
                        i15 = i15;
                        c2 = '0';
                    }
                    bArr = bArr2;
                } else {
                    j = -4629929882874451924L;
                }
                i10 = i14;
                int i17 = i15;
                if (bArr != null) {
                    $11 = ($10 + 61) % 128;
                    byte[] bArr3 = d;
                    Object[] objArr4 = new Object[2];
                    objArr4[i10] = Integer.valueOf(e);
                    objArr4[i17] = Integer.valueOf(i3);
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE3 == null) {
                        byte b5 = (byte) i17;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - ((Process.getThreadPriority(i17) + 20) >> 6), 19 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) Drawable.resolveOpacity(i17, i17), -1683136635, false, $$e((byte) ($$d | 6), b5, b5), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j)) + ((int) (((long) b) ^ j)));
                } else {
                    iIntValue = (short) (((short) (((long) h[i3 + ((int) (((long) e) ^ j))]) ^ j)) + ((int) (((long) b) ^ j)));
                }
            } else {
                i10 = 1;
                j = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i3 + iIntValue) - 2) + ((int) (((long) e) ^ j)) + i5;
                int i18 = c;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i18);
                objArr5[i10] = Integer.valueOf(i2);
                objArr5[0] = lVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 2158, (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 19, (char) (9700 - Color.red(0)), 936435359, false, $$e((byte) ($$d | 8), b10, b10), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = d;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i19 = 0; i19 < length2; i19++) {
                        bArr5[i19] = (byte) (((long) bArr4[i19]) ^ j);
                    }
                    $11 = ($10 + 25) % 128;
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    $10 = ($11 + 27) % 128;
                    i12 = i10;
                    i11 = i12;
                } else {
                    i11 = i10;
                    i12 = 0;
                }
                while (true) {
                    lVar.e = i11;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    $11 = ($10 + 57) % 128;
                    if (i12 != 0) {
                        byte[] bArr6 = d;
                        int i20 = lVar.c;
                        lVar.c = i20 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i20]) ^ j)) + s)) ^ b2));
                    } else {
                        short[] sArr = h;
                        int i21 = lVar.c;
                        lVar.c = i21 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i21]) ^ j)) + s)) ^ b2));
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

    /* JADX WARN: Code duplicated, block: B:37:0x014b  */
    /* JADX WARN: Code duplicated, block: B:38:0x014c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    private static void k(String str, int i2, Object[] objArr) throws Throwable {
        Object charArray;
        Throwable cause;
        int i3;
        int i4 = $10 + 45;
        $11 = i4 % 128;
        int i5 = 0;
        if (i4 % 2 == 0) {
            int i10 = 19 / 0;
            if (str != null) {
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
        } else if (str != null) {
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = (char[]) charArray;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i2;
        int length = cArr.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        while (true) {
            int i11 = jVar.d;
            if (i11 >= cArr.length) {
                break;
            }
            char c2 = cArr[i11];
            try {
                Object[] objArr2 = new Object[3];
                objArr2[2] = jVar;
                objArr2[1] = jVar;
                objArr2[i5] = Integer.valueOf(c2);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    i3 = -1500649909;
                    byte b2 = (byte) i5;
                    byte b3 = b2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1236 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 19 - ((Process.getThreadPriority(i5) + 20) >> 6), (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 699471353, false, $$e(b2, b3, b3), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i3 = -1500649909;
                }
                jArr[i11] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (f ^ (-7096014240360990763L));
                Object[] objArr3 = new Object[2];
                objArr3[1] = jVar;
                objArr3[i5] = jVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE2 == null) {
                    int i12 = i5;
                    byte b4 = (byte) i12;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (ViewConfiguration.getKeyRepeatDelay() >> 16), View.combineMeasuredStates(i12, i12) + 19, (char) (View.getDefaultSize(i12, i12) + 8784), 15327058, false, $$e((byte) ($$d | 41), b4, b4), new Class[]{Object.class, Object.class});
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
            int i13 = jVar.d;
            if (i13 >= cArr.length) {
                break;
            }
            cArr2[i13] = (char) jArr[i13];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                byte b5 = (byte) 0;
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(976 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19, (char) (8784 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), 15327058, false, $$e((byte) ($$d | 41), b5, b5), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
        String str2 = new String(cArr2);
        int i14 = $10 + 19;
        $11 = i14 % 128;
        if (i14 % 2 == 0) {
            throw null;
        }
        objArr[0] = str2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void l(byte r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            int r6 = r6 * 3
            int r6 = 4 - r6
            int r5 = r5 * 3
            int r0 = r5 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.statistics.f.$$a
            int r7 = r7 + 98
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r7 = r5
            r4 = r6
            r3 = r2
            goto L27
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r5) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L23:
            int r3 = r3 + 1
            r4 = r1[r6]
        L27:
            int r6 = r6 + 1
            int r7 = r7 + r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.f.l(byte, byte, short, java.lang.Object[]):void");
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void a(@NotNull String str, int i2) throws Throwable {
        i = (g + 53) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.a;
        Object[] objArr = new Object[1];
        j((byte) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), 353335067 - Color.blue(0), (-1058818360) + TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (short) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), View.resolveSize(0, 0) - 121, objArr);
        log4KeysLogger.info(((String) objArr[0]).intern(), str, Integer.valueOf(i2));
        int i3 = g + 39;
        i = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void b() {
        int i2 = i + 17;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void c(@NotNull z zVar) throws Throwable {
        g = (i + 119) % 128;
        Intrinsics.checkNotNullParameter(zVar, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.a;
        Object[] objArr = new Object[1];
        j((byte) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 353335067 - (ViewConfiguration.getLongPressTimeout() >> 16), (-1058818318) + (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (short) View.getDefaultSize(0, 0), (-121) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr);
        log4KeysLogger.info(((String) objArr[0]).intern(), zVar.i().a());
        g = (i + 15) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void d(@NotNull z.b bVar) throws Throwable {
        g = (i + 69) % 128;
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.a;
        Object[] objArr = new Object[1];
        k("햍\ue12b벽䠯ޮ팲\ueeb6먾燶ല\ud8a2鐰ꎼ缧૰옥鶧ꤢ撩〿쿪鬭嚧戻㧦\uf522育尠殬✷\uf2e0踵䖇ᄏⲙ\uf85d랁䌆", 13441 - (ViewConfiguration.getLongPressTimeout() >> 16), objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), bVar);
        int i2 = g + 43;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void e(@Nullable String str, @Nullable String str2, @Nullable String str3) throws Throwable {
        i = (g + 99) % 128;
        Log4KeysLogger log4KeysLogger = this.a;
        Object[] objArr = new Object[1];
        k("햓趤斗\udd8a떪淖엕봹ᔞ촆ꕢᵍ\uf54b견ҙﲑ哧\u0cd4\ue4ca", View.resolveSize(0, 0) + 22549, objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        i = (g + 3) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void b(@NotNull String str, @Nullable Region region) throws Throwable {
        i = (g + 81) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.a;
        Object[] objArr = new Object[1];
        k("햍㶼֤淫疧嶓ꖂ趆閔ﶎ엶ⷾ㗯ᷫ旈䶍喎뷒藝\ued7b\uf500\udd28┣ഖᔙ紟䕒굃땡鵨", (ViewConfiguration.getFadingEdgeLength() >> 16) + 59399, objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), str, region);
        int i2 = i + 91;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void e() {
        int i2 = g + 39;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.h
    public final void d() {
        i = (g + 65) % 128;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] b(android.content.Context r29, int r30, int r31, int r32) {
        /*
            Method dump skipped, instruction units count: 1476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.f.b(android.content.Context, int, int, int):java.lang.Object[]");
    }
}
