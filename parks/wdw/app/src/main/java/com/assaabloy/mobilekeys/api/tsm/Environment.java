package com.assaabloy.mobilekeys.api.tsm;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.Region;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.mobilekeys.common.tools.StringUtils;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import java.lang.reflect.Method;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes13.dex */
public class Environment {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int $10 = 0;
    private static int $11 = 0;
    public static final int CUSTOM_ENVIRONMENT_CODE = 4;
    public static final Environment INTEGRATION;
    public static final Environment NONE;
    public static final Environment PROD;
    public static final Environment PROD_CN;
    private static int a;
    private static int b;
    private static short[] c;
    private static byte[] d;
    private static int e;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private final int code;
    private final String displayName;
    private final String publicKey;
    private final Region region;
    private final HttpUrl url;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$f(short r7, int r8, short r9) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.tsm.Environment.$$d
            int r7 = r7 + 98
            int r9 = r9 * 3
            int r9 = r9 + 1
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r8
            goto L29
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r9) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r8]
            r6 = r0
            r0 = r8
            r8 = r3
            r3 = r6
        L29:
            int r7 = r7 + r8
            int r8 = r0 + 1
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.tsm.Environment.$$f(short, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        f = 1;
        g = 0;
        i = 1;
        d();
        Object[] objArr = new Object[1];
        q((byte) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), 290426727 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (-44586091) + TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (short) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), 21 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        q((byte) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), View.resolveSize(0, 0) + 290426739, (-44586032) - (ViewConfiguration.getLongPressTimeout() >> 16), (short) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 12 - (ViewConfiguration.getLongPressTimeout() >> 16), objArr2);
        PROD = new Environment(strIntern, "Prod", 0, ((String) objArr2[0]).intern());
        Object[] objArr3 = new Object[1];
        q((byte) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 290426728 - (ViewConfiguration.getLongPressTimeout() >> 16), (-44585983) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (short) (ExpandableListView.getPackedPositionChild(0L) + 1), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 29, objArr3);
        String strIntern2 = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        q((byte) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 290426739 - Color.argb(0, 0, 0, 0), (-44586032) - (ViewConfiguration.getTapTimeout() >> 16), (short) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), Color.argb(0, 0, 0, 0) + 12, objArr4);
        INTEGRATION = new Environment(strIntern2, "Staging", 5, ((String) objArr4[0]).intern());
        Object[] objArr5 = new Object[1];
        q((byte) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 290426728, (-44585916) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (short) (ViewConfiguration.getFadingEdgeLength() >> 16), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19, objArr5);
        String strIntern3 = ((String) objArr5[0]).intern();
        Object[] objArr6 = new Object[1];
        q((byte) Color.alpha(0), (Process.myPid() >> 22) + 290426739, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) - 44585859, (short) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 12, objArr6);
        PROD_CN = new Environment(strIntern3, "Prod", 0, ((String) objArr6[0]).intern(), Region.CN);
        NONE = new Environment("N/A", "N/A", -1, "N/A");
        f = (h + 39) % 128;
    }

    public Environment(String str, String str2, String str3) {
        this(str, str2, str3, Region.US);
    }

    static void d() {
        b = 1323646023;
        e = 1280141323;
        a = -1560471252;
        d = new byte[]{SeosApduFactory.INS_FS_OPS, 46, -42, -33, 40, 33, 62, -13, 46, 47, -45, -47, 41, 33, -61, 50, 9, -105, 35, SeosApduFactory.INS_PUT_DATA, 108, -103, 38, 47, 38, 45, 44, -62, 44, 62, 31, -105, -42, 56, -42, 42, -43, 47, 43, -33, 46, 19, -106, 46, 47, -45, -47, 41, 33, -61, -46, 105, 44, -39, -21, 47, -48, 44, 32, SeosApduFactory.INS_RESPONSE, -45, -13, 61, 33, -36, 53, -48, -51, 10, -16, 10, -10, 7, -5, 12, 38, -33, -63, SeosApduFactory.INS_PUT_DATA, 22, 45, -6, -54, 108, -23, 53, 46, 47, -10, 7, -3, SeosApduFactory.INS_CORE_ADMINISTRATION, 62, -101, 19, -20, 98, SeosApduFactory.INS_GET_DATA, -39, 44, -48, -11, 103, -43, 45, 47, -3, -43, -39, SeosApduFactory.INS_FS_OPS, 46, -42, -33, 40, 33, 62, -13, 46, 47, -45, -47, 41, 33, -61, 50, 9, -105, 35, SeosApduFactory.INS_PUT_DATA, 108, -103, 38, 47, 38, 45, 44, -62, 44, 62, 31, -105, -42, 56, -42, 42, -43, 47, 43, -33, 46, 19, -106, 46, 47, -45, -47, 41, 33, -61, -46, 107, -22, -43, 41, 46, 42, -63, 45, 104, 44, -39, -21, 47, -48, 44, 32, SeosApduFactory.INS_FS_OPS, 46, -42, -33, 40, 33, 62, -13, 46, 47, -45, -47, 41, 33, -61, 50, 9, SeosApduFactory.INS_REMOVE, 39, 25, -18, 39, -45, -33, 47, 41, 47, -41, 45, 22, -105, 61, -45, -45, 26, SeosApduFactory.INS_REMOVE, -42, -45, 106, -106, 46, 47, -45, -47, 41, 33, -61, -46, 105, 44, -39, -21, 47, -48, 44, 32, SeosApduFactory.INS_RESPONSE, 35, -35, 12, -24, -44, 32, 43, 34, 39, -45, -8, 33, -43, 50, 33, -38, -63, -58, 51, -55, 9, 36, 34, -28, 43, -48, -39, 3, -9, 10, -3, 41, 13, -42, 34, -39, -54, 39, -62, 50, -59, 52, 4, -43, 45, 47, -3, -43, -39, 44, 44, 44, 44, 44};
    }

    static void init$0() {
        $$d = new byte[]{16, -75, -60, -113};
        $$e = 11;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0203  */
    private static void q(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        int i5;
        long j;
        int i10;
        int i11;
        int i12;
        char c2;
        int length;
        byte[] bArr;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        int i13 = 2;
        try {
            int i14 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(e)};
            int i15 = 0;
            Object objE = e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                int iResolveSizeAndState = 1142 - View.resolveSizeAndState(0, 0, 0);
                int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 19;
                char offsetAfter = (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                byte b3 = (byte) ($$e >>> 2);
                byte b4 = (byte) (b3 - 2);
                objE = e.a(iResolveSizeAndState, longPressTimeout, offsetAfter, -1683136635, false, $$f(b3, b4, b4), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            boolean z = iIntValue == -1;
            if (z) {
                byte[] bArr2 = d;
                if (bArr2 != null) {
                    int length2 = bArr2.length;
                    byte[] bArr3 = new byte[length2];
                    int i16 = 0;
                    while (i16 < length2) {
                        int i17 = $11 + 85;
                        $10 = i17 % 128;
                        if (i17 % i13 != 0) {
                            Object[] objArr3 = {Integer.valueOf(bArr2[i16])};
                            Object objE2 = e.e(-1408393621);
                            if (objE2 == null) {
                                int mode = 1348 - View.MeasureSpec.getMode(i15);
                                int i18 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 18;
                                char cBlue = (char) (Color.blue(i15) + 40574);
                                byte b5 = (byte) ($$e & 7);
                                byte b10 = (byte) (b5 - 3);
                                objE2 = e.a(mode, i18, cBlue, 174696306, false, $$f(b5, b10, b10), new Class[]{cls});
                            }
                            bArr3[i16] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        } else {
                            i14 = i14;
                            Object[] objArr4 = {Integer.valueOf(bArr2[i16])};
                            Object objE3 = e.e(-1408393621);
                            if (objE3 == null) {
                                int maximumFlingVelocity = 1348 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                                int iIndexOf = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                                char mode2 = (char) (View.MeasureSpec.getMode(0) + 40574);
                                byte b11 = (byte) ($$e & 7);
                                byte b12 = (byte) (b11 - 3);
                                objE3 = e.a(maximumFlingVelocity, iIndexOf, mode2, 174696306, false, $$f(b11, b12, b12), new Class[]{cls});
                            }
                            bArr3[i16] = ((Byte) ((Method) objE3).invoke(null, objArr4)).byteValue();
                            i16++;
                        }
                        i14 = i14;
                        i13 = 2;
                        i15 = 0;
                    }
                    bArr2 = bArr3;
                }
                i5 = i14;
                j = -4629929882874451924L;
                if (bArr2 != null) {
                    byte[] bArr4 = d;
                    Object[] objArr5 = new Object[2];
                    objArr5[i5] = Integer.valueOf(b);
                    objArr5[0] = Integer.valueOf(i3);
                    Object objE4 = e.e(1036609180);
                    if (objE4 == null) {
                        int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 1142;
                        int i19 = 20 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                        byte b13 = (byte) ($$e >>> 2);
                        byte b14 = (byte) (b13 - 2);
                        objE4 = e.a(iResolveOpacity, i19, cResolveSizeAndState, -1683136635, false, $$f(b13, b14, b14), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr4[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                } else {
                    iIntValue = (short) (((short) (((long) c[i3 + ((int) (((long) b) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                }
            } else {
                i5 = 1;
                j = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i20 = ((i3 + iIntValue) - 2) + ((int) (((long) b) ^ j));
                if (z) {
                    int i21 = $10 + 75;
                    $11 = i21 % 128;
                    if (i21 % 2 == 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                } else {
                    i10 = 0;
                }
                lVar.c = i20 + i10;
                int i22 = a;
                Object[] objArr6 = new Object[4];
                objArr6[3] = sb;
                objArr6[2] = Integer.valueOf(i22);
                objArr6[i5] = Integer.valueOf(i2);
                objArr6[0] = lVar;
                Object objE5 = e.e(-1850415226);
                if (objE5 == null) {
                    byte b15 = (byte) 0;
                    byte b16 = b15;
                    objE5 = e.a(AndroidCharacter.getMirror('0') + 2110, KeyEvent.normalizeMetaState(0) + 20, (char) (9700 - View.combineMeasuredStates(0, 0)), 936435359, false, $$f(b15, b16, b16), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr5 = d;
                if (bArr5 != null) {
                    int i23 = $10 + 67;
                    $11 = i23 % 128;
                    if (i23 % 2 == 0) {
                        length = bArr5.length;
                        bArr = new byte[length];
                    } else {
                        length = bArr5.length;
                        bArr = new byte[length];
                    }
                    for (int i24 = 0; i24 < length; i24++) {
                        bArr[i24] = (byte) (((long) bArr5[i24]) ^ j);
                    }
                    bArr5 = bArr;
                }
                if (bArr5 != null) {
                    $10 = ($11 + 103) % 128;
                    i11 = i5;
                    i12 = i11;
                } else {
                    i11 = i5;
                    i12 = 0;
                }
                lVar.e = i11;
                $10 = ($11 + 39) % 128;
                while (lVar.e < iIntValue) {
                    if (i12 != 0) {
                        int i25 = $10 + 25;
                        $11 = i25 % 128;
                        if (i25 % 2 == 0) {
                            byte[] bArr6 = d;
                            int i26 = lVar.c;
                            lVar.c = i26;
                            c2 = (char) (lVar.a >>> (((byte) (((byte) (((long) bArr6[i26]) - j)) + s)) ^ b2));
                        } else {
                            byte[] bArr7 = d;
                            int i27 = lVar.c;
                            lVar.c = i27 - 1;
                            c2 = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i27]) ^ j)) + s)) ^ b2));
                        }
                        lVar.b = c2;
                    } else {
                        short[] sArr = c;
                        int i28 = lVar.c;
                        lVar.c = i28 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i28]) ^ j)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    lVar.e++;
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

    public int code() {
        int i2 = (g + 103) % 128;
        i = i2;
        int i3 = this.code;
        int i4 = i2 + 79;
        g = i4 % 128;
        if (i4 % 2 == 0) {
            return i3;
        }
        throw null;
    }

    public String displayName() {
        int i2 = i + 27;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            return this.displayName;
        }
        throw null;
    }

    public String host() {
        g = (i + 111) % 128;
        String strHost = this.url.host();
        i = (g + 1) % 128;
        return strHost;
    }

    public String publicKey() {
        int i2 = (g + 77) % 128;
        i = i2;
        String str = this.publicKey;
        int i3 = i2 + 87;
        g = i3 % 128;
        if (i3 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public Region region() {
        int i2 = g + 23;
        i = i2 % 128;
        int i3 = i2 % 2;
        Region region = this.region;
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        return region;
    }

    public String url() {
        int i2 = g + 73;
        i = i2 % 128;
        int i3 = i2 % 2;
        HttpUrl httpUrl = this.url;
        if (i3 == 0) {
            httpUrl.toString();
            throw null;
        }
        String string = httpUrl.toString();
        int i4 = g + 99;
        i = i4 % 128;
        if (i4 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public Environment(String str, String str2, String str3, Region region) {
        this(str, str2, 4, str3, region);
        if (StringUtils.isEmpty(str)) {
            throw new IllegalArgumentException("URL is malformed");
        }
        if (StringUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Public key cannot be null or empty");
        }
        if (!str3.startsWith("sha256/") && !str3.startsWith("sha1/")) {
            throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/' (see OKHttp's CertificatePinner): ".concat(str3));
        }
    }

    public Environment(String str, String str2, int i2, String str3) {
        this(str, str2, i2, str3, Region.US);
    }

    public Environment(String str, String str2, int i2, String str3, Region region) {
        this.url = HttpUrl.parse(str);
        this.displayName = str2;
        this.code = i2;
        this.publicKey = str3;
        this.region = region;
    }
}
