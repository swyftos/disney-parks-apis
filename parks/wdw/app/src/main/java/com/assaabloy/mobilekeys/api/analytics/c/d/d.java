package com.assaabloy.mobilekeys.api.analytics.c.d;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.i;
import com.e.b.n;
import java.lang.reflect.Method;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static boolean f;
    private static char[] g;
    private static int j;
    private static boolean k;
    private static int l;
    private static int m;
    private static int[] o;

    @Nullable
    private final String a;

    @NotNull
    private final Context b;
    private final boolean c;
    private final PackageManager d;
    private final boolean e;

    @NotNull
    private final Configuration h;

    @Nullable
    private final Long i;

    private static String $$c(int i, short s, short s2) {
        int i2 = 103 - s2;
        int i3 = s * 3;
        int i4 = i + 4;
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[1 - i3];
        int i5 = 0 - i3;
        int i10 = -1;
        if (bArr == null) {
            i2 = (-i4) + i2;
            i4 = i4;
            bArr = bArr;
            i10 = -1;
        }
        while (true) {
            int i11 = i10 + 1;
            bArr2[i11] = (byte) i2;
            int i12 = i4 + 1;
            if (i11 == i5) {
                return new String(bArr2, 0);
            }
            byte[] bArr3 = bArr;
            i2 = (-bArr[i12]) + i2;
            i4 = i12;
            bArr = bArr3;
            i10 = i11;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        m = 0;
        l = 1;
        g = new char[]{10712, 10699, 10717, 10703, 10698, 10688, 10635, 10689, 10546, 10716, 10691, 10718, 10697, 10692, 10702, 10744, 10750, 10748, 10734, 10714, 10731, 10733, 10706, 10730, 10735, 10726, 10719, 10693, 10700, 10701};
        j = 359803321;
        f = true;
        k = true;
        o = new int[]{1093837125, -750431695, -800889575, 152514021, 817078824, -766721188, 642858723, 2061669641, 398885384, 1224604420, 1941127617, -51441177, -13876164, -145805857, 596073230, 2033494308, -1341732956, 1206445134};
    }

    public d(@NotNull Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        this.b = context;
        PackageManager packageManager = context.getPackageManager();
        this.d = packageManager;
        Object[] objArr = new Object[1];
        n(null, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 128, null, "\u008c\u008b\u0082\u0087\u008a\u0084\u0081\u0089\u0083\u0084\u0081\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr);
        this.c = packageManager.hasSystemFeature(((String) objArr[0]).intern());
        Object[] objArr2 = new Object[1];
        p(new int[]{-1050969001, -738250290, 2106805836, 1395571459, -1346434469, -127020548, 1277746333, -1079245644, -2038816511, -1045422138, 1004174398, 834157846, -467460755, 1156815892}, 26 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr2);
        this.e = packageManager.hasSystemFeature(((String) objArr2[0]).intern());
        Intrinsics.checkNotNullExpressionValue(packageManager, ResidentOffersDataFactory.EMPTY_STRING);
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, ResidentOffersDataFactory.EMPTY_STRING);
        PackageInfo packageInfoA = com.assaabloy.mobilekeys.api.analytics.c.n.d.a(packageManager, packageName);
        this.a = packageInfoA != null ? packageInfoA.versionName : null;
        this.i = packageInfoA != null ? Long.valueOf(com.assaabloy.mobilekeys.api.analytics.c.n.d.b(packageInfoA)) : null;
        Configuration configuration = context.getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, ResidentOffersDataFactory.EMPTY_STRING);
        this.h = configuration;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        d dVar = (d) objArr[0];
        int i = l + 79;
        int i2 = i % 128;
        m = i2;
        int i3 = i % 2;
        boolean z = dVar.e;
        if (i3 != 0) {
            throw null;
        }
        l = (i2 + 93) % 128;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Object b(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i10) {
        int i11 = ~i4;
        int i12 = (~(i11 | i10)) | i5;
        int i13 = ~i5;
        int i14 = ~(i11 | i13);
        int i15 = ~i10;
        int i16 = i14 | (~(i13 | i15));
        int i17 = (~(i10 | i13)) | (~(i11 | i15));
        int i18 = i4 + i5 + i + (417615942 * i3) + (566850886 * i2);
        int i19 = i18 * i18;
        int i20 = ((-370608051) * i4) + 147849216 + ((-2147356519) * i5) + (i12 * 1776748468) + (i16 * 1776748468) + (1776748468 * i17) + (1406140416 * i) + ((-354418688) * i3) + ((-85983232) * i2) + ((-608960512) * i19);
        int i21 = (i4 * (-1357469509)) + 140661806 + (i5 * (-1357469617)) + (i12 * 108) + (i16 * 108) + (i17 * 108) + (i * (-1357469401)) + (i3 * 1137340586) + (i2 * 304092074) + (i19 * 1282146304);
        return i20 + ((i21 * i21) * 1158414336) != 1 ? a(objArr) : c(objArr);
    }

    static void init$0() {
        $$a = new byte[]{19, 98, 20, 5};
        $$b = 189;
    }

    private static void n(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] cArr;
        int length;
        char[] cArr2;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            $10 = ($11 + 15) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr3 = charArray;
        i iVar = new i();
        char[] cArr4 = g;
        Class cls = Integer.TYPE;
        if (cArr4 != null) {
            int i2 = $11 + 117;
            $10 = i2 % 128;
            if (i2 % 2 != 0) {
                length = cArr4.length;
                cArr2 = new char[length];
            } else {
                length = cArr4.length;
                cArr2 = new char[length];
            }
            int i3 = 0;
            while (i3 < length) {
                int i4 = $10 + 51;
                $11 = i4 % 128;
                if (i4 % 2 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr4[i3])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                        if (objE == null) {
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(282 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 46, (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr2[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i3 <<= 1;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(cArr4[i3])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE2 == null) {
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(282 - View.getDefaultSize(0, 0), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 46, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr2[i3] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i3++;
                }
            }
            cArr4 = cArr2;
        }
        Object[] objArr4 = {Integer.valueOf(j)};
        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE3 == null) {
            byte b = (byte) (-1);
            byte b2 = (byte) (b + 1);
            objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1678, TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 20, (char) (8384 - KeyEvent.getDeadChar(0, 0)), 716742762, false, $$c(b, b2, b2), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
        if (k) {
            $11 = ($10 + 119) % 128;
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr5 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i5 = iVar.a;
                int i10 = iVar.d;
                if (i5 >= i10) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                int i11 = $11 + 7;
                $10 = i11 % 128;
                if (i11 % 2 != 0) {
                    cArr5[i5] = (char) (cArr4[bArr[(i10 / 0) >>> i5] * i] % iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 236, Color.alpha(0) + 46, (char) (41137 - (ViewConfiguration.getWindowTouchSlop() >> 8)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                } else {
                    cArr5[i5] = (char) (cArr4[bArr[(i10 - 1) - i5] + i] - iIntValue);
                    Object[] objArr6 = {iVar, iVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionChild(0L) + 237, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 46, (char) (ExpandableListView.getPackedPositionChild(0L) + 41138), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                }
            }
        } else if (f) {
            int i12 = $10 + 123;
            $11 = i12 % 128;
            if (i12 % 2 == 0) {
                int length3 = cArr3.length;
                iVar.d = length3;
                cArr = new char[length3];
                iVar.a = 1;
            } else {
                int length4 = cArr3.length;
                iVar.d = length4;
                cArr = new char[length4];
                iVar.a = 0;
            }
            while (true) {
                int i13 = iVar.a;
                int i14 = iVar.d;
                if (i13 >= i14) {
                    objArr[0] = new String(cArr);
                    return;
                }
                cArr[i13] = (char) (cArr4[cArr3[(i14 - 1) - i13] - i] - iIntValue);
                Object[] objArr7 = {iVar, iVar};
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE6 == null) {
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getPressedStateDuration() >> 16) + 236, 46 - Color.red(0), (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
            }
        } else {
            int length5 = iArr.length;
            iVar.d = length5;
            char[] cArr6 = new char[length5];
            iVar.a = 0;
            while (true) {
                int i15 = iVar.a;
                int i16 = iVar.d;
                if (i15 >= i16) {
                    objArr[0] = new String(cArr6);
                    return;
                }
                int i17 = $11 + 21;
                $10 = i17 % 128;
                if (i17 % 2 != 0) {
                    cArr6[i15] = (char) (cArr4[iArr[(i16 + 1) % i15] - i] << iIntValue);
                } else {
                    cArr6[i15] = (char) (cArr4[iArr[(i16 - 1) - i15] - i] - iIntValue);
                }
                iVar.a = i15 + 1;
            }
        }
    }

    private static void p(int[] iArr, int i, Object[] objArr) throws Throwable {
        char[] cArr;
        int i2;
        n nVar = new n();
        char[] cArr2 = new char[4];
        int i3 = 2;
        char[] cArr3 = new char[iArr.length * 2];
        int[] iArr2 = o;
        Class cls = Integer.TYPE;
        int i4 = -1;
        int i5 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i10 = 0;
            while (i10 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE == null) {
                        int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 2217;
                        int iRgb = (-16777196) - Color.rgb(i5, i5, i5);
                        char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5, i5);
                        byte b = (byte) i4;
                        byte b2 = (byte) (b + 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, iRgb, cIndexOf, -1131886286, false, $$c(b, b2, (byte) (b2 | 35)), new Class[]{cls});
                    }
                    iArr3[i10] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i10++;
                    i3 = i3;
                    i4 = -1;
                    i5 = 0;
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
        int i11 = i3;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = o;
        int i12 = 16;
        if (iArr5 != null) {
            $11 = ($10 + 85) % 128;
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i13 = 0;
            while (i13 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i13])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                if (objE2 == null) {
                    int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> i12) + 2217;
                    int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> i12) + 20;
                    char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> i12);
                    byte b3 = (byte) (-1);
                    byte b4 = (byte) (b3 + 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, keyRepeatDelay, pressedStateDuration, -1131886286, false, $$c(b3, b4, (byte) (b4 | 35)), new Class[]{cls});
                }
                iArr6[i13] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i13++;
                i12 = i12;
                cArr2 = cArr2;
            }
            cArr = cArr2;
            i2 = i12;
            $11 = ($10 + 55) % 128;
            iArr5 = iArr6;
        } else {
            cArr = cArr2;
            i2 = 16;
        }
        char c = 0;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i14 = nVar.d;
            if (i14 >= iArr.length) {
                String str = new String(cArr3, 0, i);
                $10 = ($11 + 11) % 128;
                objArr[0] = str;
                return;
            }
            int i15 = iArr[i14];
            char c2 = (char) (i15 >> 16);
            cArr[c] = c2;
            char c3 = (char) i15;
            cArr[1] = c3;
            char c4 = (char) (iArr[i14 + 1] >> 16);
            cArr[i11] = c4;
            char c5 = (char) iArr[i14 + 1];
            cArr[3] = c5;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c4 << 16) + c5;
            n.a(iArr4);
            $10 = ($11 + 25) % 128;
            int i16 = 0;
            while (i16 < i2) {
                int i17 = nVar.e ^ iArr4[i16];
                nVar.e = i17;
                int iD = n.d(i17);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[i11] = nVar;
                objArr4[1] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    byte b5 = (byte) (-1);
                    byte b10 = (byte) (b5 + 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1198, 18 - (Process.myTid() >> 22), (char) View.MeasureSpec.getMode(0), -1545368315, false, $$c(b5, b10, (byte) (b10 | 37)), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i16++;
                i2 = 16;
            }
            int i18 = nVar.e;
            int i19 = nVar.b;
            nVar.e = i19;
            nVar.b = i18;
            int i20 = i18 ^ iArr4[16];
            nVar.b = i20;
            int i21 = i19 ^ iArr4[17];
            nVar.e = i21;
            cArr[0] = (char) (i21 >>> 16);
            cArr[1] = (char) i21;
            cArr[i11] = (char) (i20 >>> 16);
            cArr[3] = (char) i20;
            n.a(iArr4);
            int i22 = nVar.d;
            cArr3[i22 * 2] = cArr[0];
            cArr3[(i22 * 2) + 1] = cArr[1];
            cArr3[(i22 * 2) + 2] = cArr[i11];
            cArr3[(i22 * 2) + 3] = cArr[3];
            int i23 = i11;
            Object[] objArr5 = new Object[i23];
            objArr5[1] = nVar;
            objArr5[0] = nVar;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                i2 = 16;
                byte b11 = (byte) (-1);
                byte b12 = (byte) (b11 + 1);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.getDeadChar(0, 0) + 1199, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 18, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), -898472669, false, $$c(b11, b12, (byte) (b12 | 36)), new Class[]{Object.class, Object.class});
            } else {
                i2 = 16;
            }
            ((Method) objE4).invoke(null, objArr5);
            i11 = i23;
            c = 0;
        }
    }

    @Nullable
    public final String c() {
        int i = l + 123;
        int i2 = i % 128;
        m = i2;
        if (i % 2 != 0) {
            throw null;
        }
        String str = this.a;
        int i3 = i2 + 113;
        l = i3 % 128;
        if (i3 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Nullable
    public final Long d() {
        int i = m + 75;
        int i2 = i % 128;
        l = i2;
        int i3 = i % 2;
        Long l2 = this.i;
        if (i3 == 0) {
            int i4 = 41 / 0;
        }
        int i5 = i2 + 61;
        m = i5 % 128;
        if (i5 % 2 != 0) {
            int i10 = 40 / 0;
        }
        return l2;
    }

    @NotNull
    public final Configuration e() {
        int i = (m + 111) % 128;
        l = i;
        Configuration configuration = this.h;
        int i2 = i + 125;
        m = i2 % 128;
        if (i2 % 2 == 0) {
            return configuration;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005d, code lost:
    
        if ((r0 % 2) == 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0065, code lost:
    
        return com.assaabloy.mobilekeys.api.analytics.c.n.d.c(r9.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0066, code lost:
    
        com.assaabloy.mobilekeys.api.analytics.c.n.d.c(r9.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006c, code lost:
    
        com.assaabloy.mobilekeys.api.analytics.c.d.d.m = (com.assaabloy.mobilekeys.api.analytics.c.d.d.l + 63) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0031, code lost:
    
        if (com.assaabloy.mobilekeys.api.analytics.c.n.d.a(r0, ((java.lang.String) r2[0]).intern()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0051, code lost:
    
        if (com.assaabloy.mobilekeys.api.analytics.c.n.d.a(r0, ((java.lang.String) r2[0]).intern()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0053, code lost:
    
        r0 = com.assaabloy.mobilekeys.api.analytics.c.d.d.m + 45;
        com.assaabloy.mobilekeys.api.analytics.c.d.d.l = r0 % 128;
     */
    @android.annotation.SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean f() throws java.lang.Throwable {
        /*
            r9 = this;
            int r0 = com.assaabloy.mobilekeys.api.analytics.c.d.d.l
            int r0 = r0 + 5
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.analytics.c.d.d.m = r1
            int r0 = r0 % 2
            java.lang.String r1 = "\u0092\u0096\u0090\u0096\u0093\u0094\u009a\u0099\u0098\u0097\u0096\u0092\u0095\u0094\u0093\u0093\u0092\u0091\u0091\u0090\u0087\u0082\u0085\u0086\u008f\u008f\u0086\u008e\u0084\u008a\u008d\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081"
            r2 = 1
            r3 = 0
            r4 = 0
            if (r0 == 0) goto L34
            android.content.Context r0 = r9.b
            long r5 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)
            r7 = 1
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            r6 = 104(0x68, float:1.46E-43)
            int r5 = r6 >>> r5
            java.lang.Object[] r2 = new java.lang.Object[r2]
            n(r4, r5, r4, r1, r2)
            r1 = r2[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            boolean r0 = com.assaabloy.mobilekeys.api.analytics.c.n.d.a(r0, r1)
            if (r0 == 0) goto L6c
            goto L53
        L34:
            android.content.Context r0 = r9.b
            long r5 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            int r5 = 127 - r5
            java.lang.Object[] r2 = new java.lang.Object[r2]
            n(r4, r5, r4, r1, r2)
            r1 = r2[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            boolean r0 = com.assaabloy.mobilekeys.api.analytics.c.n.d.a(r0, r1)
            if (r0 == 0) goto L6c
        L53:
            int r0 = com.assaabloy.mobilekeys.api.analytics.c.d.d.m
            int r0 = r0 + 45
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.analytics.c.d.d.l = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L66
            android.content.Context r9 = r9.b
            boolean r9 = com.assaabloy.mobilekeys.api.analytics.c.n.d.c(r9)
            return r9
        L66:
            android.content.Context r9 = r9.b
            com.assaabloy.mobilekeys.api.analytics.c.n.d.c(r9)
            throw r4
        L6c:
            int r9 = com.assaabloy.mobilekeys.api.analytics.c.d.d.l
            int r9 = r9 + 63
            int r9 = r9 % 128
            com.assaabloy.mobilekeys.api.analytics.c.d.d.m = r9
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.d.d.f():boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0057, code lost:
    
        if ((r0 % 2) != 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005f, code lost:
    
        return com.assaabloy.mobilekeys.api.analytics.c.n.d.b(r6.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0060, code lost:
    
        com.assaabloy.mobilekeys.api.analytics.c.n.d.b(r6.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0065, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x002d, code lost:
    
        if (com.assaabloy.mobilekeys.api.analytics.c.n.d.a(r0, ((java.lang.String) r1[0]).intern()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004b, code lost:
    
        if (com.assaabloy.mobilekeys.api.analytics.c.n.d.a(r0, ((java.lang.String) r1[0]).intern()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004d, code lost:
    
        r0 = com.assaabloy.mobilekeys.api.analytics.c.d.d.l + 59;
        com.assaabloy.mobilekeys.api.analytics.c.d.d.m = r0 % 128;
     */
    @android.annotation.SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g() throws java.lang.Throwable {
        /*
            r6 = this;
            int r0 = com.assaabloy.mobilekeys.api.analytics.c.d.d.m
            int r0 = r0 + 47
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.analytics.c.d.d.l = r1
            int r0 = r0 % 2
            r1 = 1
            java.lang.String r2 = "\u0092\u0096\u0090\u0096\u0093\u0094\u009a\u0099\u0098\u0097\u0096\u0092\u0095\u0094\u0093\u0093\u0092\u0091\u0091\u0090\u0087\u0082\u0085\u0086\u008f\u008f\u0086\u008e\u0084\u008a\u008d\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081"
            r3 = 0
            r4 = 0
            if (r0 != 0) goto L30
            android.content.Context r0 = r6.b
            int r5 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r5 = r5 % 65
            int r5 = 55 - r5
            java.lang.Object[] r1 = new java.lang.Object[r1]
            n(r4, r5, r4, r2, r1)
            r1 = r1[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            boolean r0 = com.assaabloy.mobilekeys.api.analytics.c.n.d.a(r0, r1)
            if (r0 == 0) goto L66
            goto L4d
        L30:
            android.content.Context r0 = r6.b
            int r5 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r5 = r5 >> 16
            int r5 = 127 - r5
            java.lang.Object[] r1 = new java.lang.Object[r1]
            n(r4, r5, r4, r2, r1)
            r1 = r1[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            boolean r0 = com.assaabloy.mobilekeys.api.analytics.c.n.d.a(r0, r1)
            if (r0 == 0) goto L66
        L4d:
            int r0 = com.assaabloy.mobilekeys.api.analytics.c.d.d.l
            int r0 = r0 + 59
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.analytics.c.d.d.m = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L60
            android.content.Context r6 = r6.b
            boolean r6 = com.assaabloy.mobilekeys.api.analytics.c.n.d.b(r6)
            return r6
        L60:
            android.content.Context r6 = r6.b
            com.assaabloy.mobilekeys.api.analytics.c.n.d.b(r6)
            throw r4
        L66:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.d.d.g():boolean");
    }

    @SuppressLint({"MissingPermission"})
    public final boolean h() {
        Object[] objArr = {this};
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        return ((Boolean) b((int) Runtime.getRuntime().totalMemory(), (int) Process.getElapsedCpuTime(), new Random().nextInt(1057379331), 1284881275, objArr, -1284881274, iUptimeMillis)).booleanValue();
    }

    @Nullable
    public final String i() throws Throwable {
        TelephonyManager telephonyManager;
        int i = m + 49;
        l = i % 128;
        if (i % 2 == 0) {
            Context context = this.b;
            Object[] objArr = new Object[1];
            n(null, 106 >> View.MeasureSpec.getSize(0), null, "\u008a\u0082\u0085\u0088\u008d", objArr);
            Object systemService = context.getSystemService(((String) objArr[0]).intern());
            Intrinsics.checkNotNull(systemService, ResidentOffersDataFactory.EMPTY_STRING);
            telephonyManager = (TelephonyManager) systemService;
        } else {
            Context context2 = this.b;
            Object[] objArr2 = new Object[1];
            n(null, 127 - View.MeasureSpec.getSize(0), null, "\u008a\u0082\u0085\u0088\u008d", objArr2);
            Object systemService2 = context2.getSystemService(((String) objArr2[0]).intern());
            Intrinsics.checkNotNull(systemService2, ResidentOffersDataFactory.EMPTY_STRING);
            telephonyManager = (TelephonyManager) systemService2;
        }
        String networkOperatorName = telephonyManager.getNetworkOperatorName();
        int i2 = m + 119;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 1 / 0;
        }
        return networkOperatorName;
    }

    @NotNull
    public final String j() throws Throwable {
        m = (l + 111) % 128;
        PackageManager packageManager = this.b.getPackageManager();
        Object[] objArr = new Object[1];
        n(null, Drawable.resolveOpacity(0, 0) + SignalFilter.MAX_RSSI, null, "\u008a\u009c\u0094\u0088\u009e\u0085\u0085\u009e\u008a\u009d\u009c\u009b\u0087\u008a\u0084\u0081\u0089\u0083\u0084\u0081\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr);
        if (packageManager.hasSystemFeature(((String) objArr[0]).intern())) {
            l = (m + 15) % 128;
            Object[] objArr2 = new Object[1];
            n(null, 127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), null, "\u008a\u009c\u009b", objArr2);
            String strIntern = ((String) objArr2[0]).intern();
            int i = l + 71;
            m = i % 128;
            if (i % 2 == 0) {
                return strIntern;
            }
            throw null;
        }
        PackageManager packageManager2 = this.b.getPackageManager();
        Object[] objArr3 = new Object[1];
        n(null, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 128, null, "\u0088\u009e\u0085\u0085\u009e\u008a\u009d\u009c\u009b\u0087\u008a\u0084\u0081\u0089\u0083\u0084\u0081\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr3);
        if (!packageManager2.hasSystemFeature(((String) objArr3[0]).intern())) {
            Object[] objArr4 = new Object[1];
            n(null, ExpandableListView.getPackedPositionGroup(0L) + SignalFilter.MAX_RSSI, null, "\u008a\u0082\u0085\u0082", objArr4);
            return ((String) objArr4[0]).intern();
        }
        m = (l + 5) % 128;
        Object[] objArr5 = new Object[1];
        n(null, KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + SignalFilter.MAX_RSSI, null, "\u008c\u0086\u008f\u008f\u0081\u009c\u008c", objArr5);
        String strIntern2 = ((String) objArr5[0]).intern();
        l = (m + 95) % 128;
        return strIntern2;
    }

    private static /* synthetic */ Object c(Object[] objArr) throws Throwable {
        d dVar = (d) objArr[0];
        int i = m + 55;
        l = i % 128;
        int i2 = i % 2;
        Context context = dVar.b;
        if (i2 == 0) {
            com.assaabloy.mobilekeys.api.analytics.c.n.d.a(context);
            throw null;
        }
        boolean zA = com.assaabloy.mobilekeys.api.analytics.c.n.d.a(context);
        l = (m + 73) % 128;
        return Boolean.valueOf(zA);
    }

    public final boolean a() {
        Object[] objArr = {this};
        int iActiveCount = Thread.activeCount();
        return ((Boolean) b(Thread.activeCount(), new Random().nextInt(), Thread.activeCount(), 990195248, objArr, -990195248, iActiveCount)).booleanValue();
    }

    public final boolean b() {
        int i = m;
        boolean z = this.c;
        l = (i + 41) % 128;
        return z;
    }
}
