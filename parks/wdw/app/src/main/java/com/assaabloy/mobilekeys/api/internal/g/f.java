package com.assaabloy.mobilekeys.api.internal.g;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.filelogger.Log4keysReport;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import com.e.b.n;
import com.e.b.s;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.PublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class f {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;

    @NotNull
    public static final f a;
    private static char b;

    @NotNull
    private static final Log4KeysLogger c;
    private static int[] d;
    private static char e;
    private static char f;
    private static int g;
    private static char h;
    private static int i;
    private static char[] j;
    private static int m;
    private static int n;

    private static String $$g(short s, int i2, short s2) {
        int i3 = 120 - s;
        byte[] bArr = $$c;
        int i4 = i2 * 2;
        int i5 = (s2 * 3) + 4;
        byte[] bArr2 = new byte[1 - i4];
        int i10 = 0 - i4;
        int i11 = -1;
        if (bArr == null) {
            i3 += -i5;
            i5++;
            bArr = bArr;
            i11 = -1;
        }
        while (true) {
            int i12 = i11 + 1;
            bArr2[i12] = (byte) i3;
            if (i12 == i10) {
                return new String(bArr2, 0);
            }
            i3 += -bArr[i5];
            i5++;
            bArr = bArr;
            i11 = i12;
        }
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        n = 0;
        m = 1;
        i = 0;
        g = 1;
        d();
        e();
        a = new f();
        try {
            Object[] objArr = {f.class};
            Object objE = e.e(1650727570);
            if (objE == null) {
                objE = e.a(AndroidCharacter.getMirror('0') + 656, ImageFormat.getBitsPerPixel(0) + 43, (char) (4770 - (ViewConfiguration.getLongPressTimeout() >> 16)), -1006623861, false, "b", new Class[]{Class.class});
            }
            c = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            int i2 = n + 97;
            m = i2 % 128;
            if (i2 % 2 == 0) {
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

    private f() {
    }

    public static void a(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, ResidentOffersDataFactory.EMPTY_STRING);
        if (file.exists()) {
            i = (g + 109) % 128;
            if (file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                Intrinsics.checkNotNullExpressionValue(fileArrListFiles, ResidentOffersDataFactory.EMPTY_STRING);
                int length = fileArrListFiles.length;
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i + 93;
                    g = i3 % 128;
                    if (i3 % 2 == 0) {
                        fileArrListFiles[i2].delete();
                        i2 += 34;
                    } else {
                        fileArrListFiles[i2].delete();
                        i2++;
                    }
                }
                return;
            }
        }
        g = (i + 15) % 128;
    }

    public static boolean b() {
        i = (g + 105) % 128;
        boolean zAreEqual = Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper());
        g = (i + 19) % 128;
        return zAreEqual;
    }

    @NotNull
    public static String c(@Nullable String str) throws Throwable {
        int i2 = g;
        i = (i2 + 107) % 128;
        if (str != null) {
            return str;
        }
        i = (i2 + 59) % 128;
        Object[] objArr = new Object[1];
        k(new int[]{-388669085, -610546989}, 4 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr);
        String strIntern = ((String) objArr[0]).intern();
        int i3 = g + 103;
        i = i3 % 128;
        if (i3 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    static void d() {
        j = new char[]{31649, 31576, 31578, 31580, 31553, 31581, 31575, 31610, 31609, 31578, 31583, 31554, 31581, 31578, 31554, 31586, 31625, 31594, 31583, 31554, 31581, 31583, 31559};
    }

    @NotNull
    public static String e(@NotNull Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i2 = ((PackageItemInfo) applicationInfo).labelRes;
        if (i2 > 0) {
            String string = context.getString(i2);
            Intrinsics.checkNotNullExpressionValue(string, ResidentOffersDataFactory.EMPTY_STRING);
            g = (i + 27) % 128;
            return string;
        }
        if (!TextUtils.isEmpty(((PackageItemInfo) applicationInfo).nonLocalizedLabel)) {
            g = (i + 103) % 128;
            return ((PackageItemInfo) applicationInfo).nonLocalizedLabel.toString();
        }
        Object[] objArr = new Object[1];
        l("䊡붇鼮岂", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 4, objArr);
        return ((String) objArr[0]).intern();
    }

    static void init$0() {
        $$a = new byte[]{101, -123, 127, -3};
        $$b = 207;
    }

    static void init$1() {
        $$d = new byte[]{53, 95, -118, -67, -16, -2, 59, -55, -22, -4, 14, -4, -5, -14, -7, -14, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -67, -6, 9, -11, -7, 3, -10, 2, -24, 2, SeosApduFactory.INS_AMR, -55, SeosApduFactory.INS_REMOVE, 3, 55, -56, -14, 3, 51, -56, 48, -55, 47, -58, 50, -58, 50, -58, 60, -67, -16, -2, 59, -55, -22, -4, 14, -4, -5, -14, -7, -14, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -67, -6, 9, -11, -7, 3, -10, 2, -24, 2, SeosApduFactory.INS_AMR, -55, SeosApduFactory.INS_REMOVE, 3, 55, -56, -14, 3, 51, -56, 48, -59, 61, -68, -16, -2, 59, -55, -22, -4, 14, -4, -5, -14, -7, -14, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -67, -6, 9, -11, -7, 3, -10, 2, -24, 2, SeosApduFactory.INS_AMR, -55, SeosApduFactory.INS_REMOVE, 3, 55, -63, -9, -10, 11, -17, 0, 9, -15, 58, -71, 63, -66, 68, -68, -16, -2, 59, -55, -22, -4, 14, -4, -5, -14, -7, -14, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -67, -6, 9, -11, -7, 3, -10, 2, -24, 2, SeosApduFactory.INS_AMR, -55, SeosApduFactory.INS_REMOVE, 3, 55, -63, -9, -10, 11, -17, 0, 9, -15, 58, -58, 50, -55};
        $$e = 96;
    }

    static void init$2() {
        $$c = new byte[]{121, SeosApduFactory.INS_SELECT_ADF, -123, -2};
        $$f = 157;
    }

    private static void k(int[] iArr, int i2, Object[] objArr) throws Throwable {
        n nVar = new n();
        char[] cArr = new char[4];
        int i3 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = d;
        int i4 = 52;
        Class cls = Integer.TYPE;
        int i5 = 16;
        int i10 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i11 = 0;
            while (i11 < length) {
                int i12 = $10 + 89;
                int i13 = i3;
                $11 = i12 % 128;
                if (i12 % 2 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i11])};
                        Object objE = e.e(451735595);
                        if (objE == null) {
                            byte b2 = (byte) i4;
                            byte b3 = (byte) i10;
                            objE = e.a((ViewConfiguration.getFadingEdgeLength() >> i5) + 2217, (KeyEvent.getMaxKeyCode() >> 16) + 20, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), -1131886286, false, $$g(b2, b3, b3), new Class[]{cls});
                        }
                        iArr3[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    i5 = i5;
                    Object[] objArr3 = {Integer.valueOf(iArr2[i11])};
                    Object objE2 = e.e(451735595);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        objE2 = e.a((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 2216, 20 - Drawable.resolveOpacity(0, 0), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), -1131886286, false, $$g((byte) 52, b4, b4), new Class[]{cls});
                    }
                    iArr3[i11] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i11++;
                }
                i3 = i13;
                i5 = i5;
                i4 = 52;
                i10 = 0;
            }
            iArr2 = iArr3;
        }
        int i14 = i3;
        int i15 = i5;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = d;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            $11 = ($10 + 19) % 128;
            int i16 = 0;
            while (i16 < length3) {
                Object[] objArr4 = {Integer.valueOf(iArr5[i16])};
                Object objE3 = e.e(451735595);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    objE3 = e.a((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 2217, 20 - Color.blue(0), (char) (ViewConfiguration.getJumpTapTimeout() >> 16), -1131886286, false, $$g((byte) 52, b5, b5), new Class[]{cls});
                }
                iArr6[i16] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                i16++;
                cArr = cArr;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        $10 = ($11 + 31) % 128;
        while (true) {
            int i17 = nVar.d;
            if (i17 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            $10 = ($11 + 19) % 128;
            int i18 = iArr[i17];
            char c2 = (char) (i18 >> 16);
            cArr3[0] = c2;
            char c3 = (char) i18;
            cArr3[1] = c3;
            char c4 = (char) (iArr[i17 + 1] >> 16);
            cArr3[i14] = c4;
            char c5 = (char) iArr[i17 + 1];
            cArr3[3] = c5;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c4 << 16) + c5;
            n.a(iArr4);
            int i19 = 0;
            while (i19 < i15) {
                int i20 = nVar.e ^ iArr4[i19];
                nVar.e = i20;
                int iD = n.d(i20);
                Object[] objArr5 = new Object[4];
                objArr5[3] = nVar;
                objArr5[i14] = nVar;
                objArr5[1] = Integer.valueOf(iD);
                objArr5[0] = nVar;
                Object objE4 = e.e(92779548);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    objE4 = e.a(1199 - View.combineMeasuredStates(0, 0), 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) Color.blue(0), -1545368315, false, $$g((byte) 54, b10, b10), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i19++;
                i15 = 16;
            }
            int i21 = nVar.e;
            int i22 = nVar.b;
            nVar.e = i22;
            nVar.b = i21;
            i15 = 16;
            int i23 = i21 ^ iArr4[16];
            nVar.b = i23;
            int i24 = i22 ^ iArr4[17];
            nVar.e = i24;
            cArr3[0] = (char) (i24 >>> 16);
            cArr3[1] = (char) i24;
            cArr3[i14] = (char) (i23 >>> 16);
            cArr3[3] = (char) i23;
            n.a(iArr4);
            int i25 = nVar.d;
            cArr2[i25 * 2] = cArr3[0];
            cArr2[(i25 * 2) + 1] = cArr3[1];
            cArr2[(i25 * 2) + 2] = cArr3[i14];
            cArr2[(i25 * 2) + 3] = cArr3[3];
            int i26 = i14;
            Object[] objArr6 = new Object[i26];
            objArr6[1] = nVar;
            objArr6[0] = nVar;
            Object objE5 = e.e(1813404730);
            if (objE5 == null) {
                byte b11 = (byte) 0;
                objE5 = e.a(1199 - (ViewConfiguration.getTouchSlop() >> 8), 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (Process.myTid() >> 22), -898472669, false, $$g((byte) 53, b11, b11), new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
            i14 = i26;
        }
    }

    private static void l(String str, int i2, Object[] objArr) throws Throwable {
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
                break;
            }
            cArr2[i3] = charArray[i5];
            char c2 = 1;
            cArr2[1] = charArray[i5 + 1];
            int i10 = 58224;
            int i11 = i3;
            while (i11 < 16) {
                $10 = ($11 + 117) % 128;
                char c3 = cArr2[c2];
                char c4 = cArr2[i3];
                char c5 = c2;
                int i12 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) f) ^ (-6802317001536085062L))));
                int i13 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(h);
                    objArr2[i4] = Integer.valueOf(i13);
                    objArr2[c5] = Integer.valueOf(i12);
                    objArr2[i3] = Integer.valueOf(c3);
                    Object objE = e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) i3;
                        objE = e.a(Gravity.getAbsoluteGravity(i3, i3) + 2001, (ViewConfiguration.getPressedStateDuration() >> 16) + 19, (char) ((-16740295) - Color.rgb(i3, i3, i3)), -1173732311, false, $$g((byte) 6, b2, b2), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr2[c5] = cCharValue;
                    char c10 = cArr2[i3];
                    int i14 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                    int i15 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(e);
                    objArr3[i4] = Integer.valueOf(i15);
                    objArr3[c5] = Integer.valueOf(i14);
                    objArr3[i3] = Integer.valueOf(c10);
                    Object objE2 = e.e(477003056);
                    if (objE2 == null) {
                        int i16 = i3;
                        byte b3 = (byte) 0;
                        objE2 = e.a(KeyEvent.getDeadChar(i16, i16) + 2001, (ViewConfiguration.getTapTimeout() >> 16) + 19, (char) (36921 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), -1173732311, false, $$g((byte) 6, b3, b3), new Class[]{cls, cls, cls, cls});
                    }
                    cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i10 -= 40503;
                    i11++;
                    c2 = c5;
                    i4 = i4;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i17 = i4;
            char c11 = c2;
            int i18 = kVar.c;
            cArr[i18] = cArr2[0];
            cArr[i18 + 1] = cArr2[c11];
            Object[] objArr4 = new Object[i17];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = e.e(-295223994);
            if (objE3 == null) {
                objE3 = e.a((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 872, ImageFormat.getBitsPerPixel(0) + 17, (char) (52121 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i3 = 0;
            i4 = 2;
        }
        String str2 = new String(cArr, 0, i2);
        int i19 = $11 + 87;
        $10 = i19 % 128;
        if (i19 % 2 != 0) {
            throw null;
        }
        objArr[0] = str2;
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
    private static void o(short r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 3
            int r7 = 1 - r7
            int r8 = r8 + 4
            int r6 = r6 + 97
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.g.f.$$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r7
            r5 = r2
            goto L26
        L12:
            r3 = r2
        L13:
            byte r4 = (byte) r6
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L22:
            int r8 = r8 + 1
            r3 = r0[r8]
        L26:
            int r6 = r6 + r3
            r3 = r5
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.g.f.o(short, byte, int, java.lang.Object[]):void");
    }

    private static void p(int i2, byte b2, int i3, Object[] objArr) {
        int i4 = 125 - i2;
        int i5 = 101 - b2;
        byte[] bArr = $$d;
        byte[] bArr2 = new byte[44 - i3];
        int i10 = 43 - i3;
        int i11 = -1;
        if (bArr == null) {
            i5 = (i10 + (-i5)) - 4;
            bArr = bArr;
            i11 = -1;
        }
        while (true) {
            int i12 = i11 + 1;
            bArr2[i12] = (byte) i5;
            if (i12 == i10) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i4++;
            i5 = (i5 + (-bArr[i4])) - 4;
            bArr = bArr;
            i11 = i12;
        }
    }

    private static void q(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
        int i2;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i10 = iArr[2];
        int i11 = 3;
        int i12 = iArr[3];
        char[] cArr = j;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i13 = 0;
            while (i13 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i13])};
                    Object objE = e.e(150973853);
                    if (objE == null) {
                        byte b2 = (byte) i3;
                        byte b3 = b2;
                        objE = e.a(View.MeasureSpec.makeMeasureSpec(i3, i3) + 1934, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 20, (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), -1365535612, false, $$g(b2, b3, b3), new Class[]{cls});
                    }
                    cArr2[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i13++;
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
            char c2 = 0;
            while (true) {
                int i14 = sVar.e;
                if (i14 >= i5) {
                    break;
                }
                long j2 = 0;
                if (bArr2[i14] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c2)};
                    Object objE2 = e.e(-755456832);
                    if (objE2 == null) {
                        int iRgb = (-16775557) - Color.rgb(0, 0, 0);
                        int i15 = 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                        char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                        byte b4 = (byte) (-$$c[i11]);
                        byte b5 = (byte) (b4 - 2);
                        objE2 = e.a(iRgb, i15, windowTouchSlop, 1956421081, false, $$g(b4, b5, b5), new Class[]{cls, cls});
                    }
                    cArr4[i14] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    j2 = 0;
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c2)};
                    Object objE3 = e.e(511204739);
                    if (objE3 == null) {
                        byte b10 = (byte) i11;
                        byte b11 = (byte) (b10 - 3);
                        objE3 = e.a(1620 - ((byte) KeyEvent.getModifierMetaStateMask()), ExpandableListView.getPackedPositionChild(0L) + 19, (char) Color.red(0), -1206098790, false, $$g(b10, b11, b11), new Class[]{cls, cls});
                    }
                    cArr4[i14] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = e.e(-258857249);
                if (objE4 == null) {
                    objE4 = e.a((Process.getElapsedCpuTime() > j2 ? 1 : (Process.getElapsedCpuTime() == j2 ? 0 : -1)) + 420, 55 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) Gravity.getAbsoluteGravity(0, 0), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                i11 = 3;
            }
            cArr3 = cArr4;
        }
        if (i12 > 0) {
            char[] cArr5 = new char[i5];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i16 = i5 - i12;
            System.arraycopy(cArr5, 0, cArr3, i16, i12);
            System.arraycopy(cArr5, i12, cArr3, 0, i16);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            while (true) {
                sVar.e = i2;
                int i17 = sVar.e;
                if (i17 >= i5) {
                    break;
                }
                cArr6[i17] = cArr3[(i5 - i17) - 1];
                i2 = i17 + 1;
            }
            cArr3 = cArr6;
        }
        if (i10 > 0) {
            sVar.e = 0;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i5) {
                    break;
                }
                cArr3[i18] = (char) (cArr3[i18] - iArr[2]);
                sVar.e = i18 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    public static boolean b(@NotNull File file) {
        g = (i + 9) % 128;
        Intrinsics.checkNotNullParameter(file, ResidentOffersDataFactory.EMPTY_STRING);
        if (file.exists()) {
            if (file.isDirectory()) {
                g = (i + 83) % 128;
                return true;
            }
            if (!file.delete()) {
                i = (g + 69) % 128;
                return false;
            }
        }
        return file.mkdir();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0985  */
    /* JADX WARN: Code duplicated, block: B:105:0x09ed  */
    /* JADX WARN: Code duplicated, block: B:111:0x0a43  */
    /* JADX WARN: Code duplicated, block: B:112:0x0ab3  */
    /* JADX WARN: Code duplicated, block: B:115:0x0b49  */
    /* JADX WARN: Code duplicated, block: B:118:0x0b93  */
    /* JADX WARN: Code duplicated, block: B:126:0x0c7a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0cf8  */
    /* JADX WARN: Code duplicated, block: B:131:0x0d39  */
    /* JADX WARN: Code duplicated, block: B:136:0x0d60  */
    /* JADX WARN: Code duplicated, block: B:140:0x0db7  */
    /* JADX WARN: Code duplicated, block: B:142:0x0e33  */
    /* JADX WARN: Code duplicated, block: B:145:0x0ee0  */
    /* JADX WARN: Code duplicated, block: B:148:0x0f27  */
    /* JADX WARN: Code duplicated, block: B:150:0x0f35  */
    /* JADX WARN: Code duplicated, block: B:153:0x0f54  */
    /* JADX WARN: Code duplicated, block: B:154:0x0f57  */
    /* JADX WARN: Code duplicated, block: B:163:0x106a  */
    /* JADX WARN: Code duplicated, block: B:165:0x106e  */
    /* JADX WARN: Code duplicated, block: B:169:0x107a  */
    /* JADX WARN: Code duplicated, block: B:173:0x110d  */
    /* JADX WARN: Code duplicated, block: B:175:0x1116  */
    /* JADX WARN: Code duplicated, block: B:180:0x117d  */
    /* JADX WARN: Code duplicated, block: B:187:0x11e1  */
    /* JADX WARN: Code duplicated, block: B:189:0x1248  */
    /* JADX WARN: Code duplicated, block: B:192:0x160a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:193:0x160b  */
    /* JADX WARN: Code duplicated, block: B:202:0x161d  */
    /* JADX WARN: Code duplicated, block: B:39:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:40:0x035f  */
    /* JADX WARN: Code duplicated, block: B:43:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:46:0x0426  */
    /* JADX WARN: Code duplicated, block: B:48:0x0443  */
    /* JADX WARN: Code duplicated, block: B:50:0x044c  */
    /* JADX WARN: Code duplicated, block: B:51:0x048f  */
    /* JADX WARN: Code duplicated, block: B:54:0x053b  */
    /* JADX WARN: Code duplicated, block: B:58:0x057a A[Catch: all -> 0x1669, TryCatch #5 {all -> 0x1669, blocks: (B:23:0x01e9, B:25:0x0203, B:26:0x0240, B:56:0x055a, B:58:0x057a, B:59:0x05b4), top: B:223:0x01e9 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:63:0x0604  */
    /* JADX WARN: Code duplicated, block: B:68:0x062b  */
    /* JADX WARN: Code duplicated, block: B:69:0x066a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0682  */
    /* JADX WARN: Code duplicated, block: B:75:0x0737  */
    /* JADX WARN: Code duplicated, block: B:78:0x077b  */
    /* JADX WARN: Code duplicated, block: B:86:0x087f  */
    /* JADX WARN: Code duplicated, block: B:88:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:90:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:94:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:98:0x097c  */
    @NotNull
    public final String c(@Nullable byte[] bArr, @NotNull PublicKey publicKey) throws Throwable {
        int i2;
        Object[] objArr;
        int i3;
        int i4;
        Object[] objArr2;
        int i5;
        Object objE;
        long j2;
        char c2;
        char c3;
        char c4;
        int i10;
        Object objE2;
        Object[] objArr3;
        Object objE3;
        Object objE4;
        Object[] objArr4;
        Object objE5;
        long j3;
        char c5;
        int i11;
        Context applicationContext;
        Object[] objArr5;
        Context context;
        Object[] objArr6;
        Object objE6;
        Object objE7;
        int i12;
        int i13;
        Object[] objArr7;
        int i14;
        Object objE8;
        long j4;
        char c10;
        Object[] objArr8;
        Object objE9;
        Object objE10;
        int i15;
        int i16;
        Object[] objArr9;
        int i17;
        Object objE11;
        long j5;
        Context applicationContext2;
        Object[] objArr10;
        Object[] objArr11;
        Object objE12;
        Object objE13;
        int i18;
        int i19;
        Object[] objArr12;
        char c11;
        String hex;
        int i20;
        int i21;
        Object objE14;
        int iIntValue;
        char c12;
        Integer num = 0;
        Object[] objArr13 = new Object[1];
        l("恝╃贳㲳깦飁⢈뗥ྃ肱\udd59\ue603顺ラ㑚稟\ue8ff\uea09\udb31湻ಈ庭", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 22, objArr13);
        String strIntern = ((String) objArr13[0]).intern();
        Object[] objArr14 = new Object[1];
        l("ᎃꚀ\uee64腗⊁䚳쳱ꀎ⣢渍\u0babݙ\ue8e3憪齿髱", 15 - KeyEvent.normalizeMetaState(0), objArr14);
        String strIntern2 = ((String) objArr14[0]).intern();
        Object[] objArr15 = new Object[1];
        l("ꩾ\ua7dd굈✽ﴹ䂔恝╃诿뉢劳\uf21f靿홾쒾\uddac", (ViewConfiguration.getPressedStateDuration() >> 16) + 16, objArr15);
        String strIntern3 = ((String) objArr15[0]).intern();
        Object[] objArr16 = new Object[1];
        l("掚ꋉᇷ쇖Ѱ覽藙䖕豨廿ᰛ뽈듍泘㰨ꩾ", (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 16, objArr16);
        String strIntern4 = ((String) objArr16[0]).intern();
        Object objE15 = e.e(-1809090998);
        if (objE15 == null) {
            int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1294;
            int bitsPerPixel = 18 - ImageFormat.getBitsPerPixel(0);
            char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            byte length = (byte) $$a.length;
            byte b2 = (byte) (length - 4);
            Object[] objArr17 = new Object[1];
            o(length, b2, (byte) (b2 - 1), objArr17);
            objE15 = e.a(iIndexOf, bitsPerPixel, minimumFlingVelocity, 844058451, false, (String) objArr17[0], null);
        }
        long j10 = ((Field) objE15).getLong(null);
        Class cls = Integer.TYPE;
        try {
            try {
                try {
                    if (j10 != -1) {
                        int i22 = g + 33;
                        i2 = 2;
                        i = i22 % 128;
                        if (i22 % 2 == 0 ? j10 + 1966 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j10 / 1966 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue()) {
                            Object objE16 = e.e(-1812785082);
                            if (objE16 == null) {
                                int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 1293;
                                int iResolveOpacity = 19 - Drawable.resolveOpacity(0, 0);
                                char tapTimeout2 = (char) (ViewConfiguration.getTapTimeout() >> 16);
                                byte b3 = (byte) 0;
                                byte b4 = b3;
                                c12 = 0;
                                Object[] objArr18 = new Object[1];
                                o(b3, b4, (byte) (b4 - 1), objArr18);
                                objE16 = e.a(tapTimeout, iResolveOpacity, tapTimeout2, 899096927, false, (String) objArr18[0], null);
                            } else {
                                c12 = 0;
                            }
                            Object[] objArr19 = (Object[]) ((Field) objE16).get(null);
                            objArr = new Object[3];
                            int[] iArr = new int[1];
                            objArr[c12] = iArr;
                            int[] iArr2 = new int[1];
                            objArr[1] = iArr2;
                            objArr[2] = new int[1];
                            int i23 = ((int[]) objArr19[c12])[c12];
                            int i24 = ((int[]) objArr19[1])[c12];
                            iArr[c12] = i23;
                            iArr2[c12] = i24;
                            int iUptimeMillis = (int) SystemClock.uptimeMillis();
                            int i25 = (((368580612 + (((~((~iUptimeMillis) | (-382065681))) | 201453660) * (-235))) + (((~((-382065681) | iUptimeMillis)) | 201453660) * (-470))) + (((~(iUptimeMillis | (-314838017))) | 134225996) * 235)) - 1713476448;
                            int i26 = (i25 << 13) ^ i25;
                            int i27 = i26 ^ (i26 >>> 17);
                            ((int[]) objArr[2])[c12] = i27 ^ (i27 << 5);
                            num = num;
                        }
                        i3 = ((int[]) objArr[1])[0];
                        i4 = ((int[]) objArr[0])[0];
                        if (i4 == i3) {
                            objArr2 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                            int i28 = ((int[]) objArr[2])[0];
                            int i29 = ((int[]) objArr[0])[0];
                            int i30 = ((int[]) objArr[1])[0];
                            int i31 = ~((~((int) SystemClock.uptimeMillis())) | (-466754704));
                            int i32 = i28 + ((((-1071381760) | i31) * (-970)) - 1647394292) + ((i31 | 604627056) * 970);
                            int i33 = (i32 << 13) ^ i32;
                            int i34 = i33 ^ (i33 >>> 17);
                            ((int[]) objArr2[2])[0] = i34 ^ (i34 << 5);
                            i5 = 0;
                        } else {
                            int[] iArr3 = new int[i4];
                            int i35 = i4 - 1;
                            iArr3[i35] = 1;
                            Toast.makeText((Context) null, iArr3[((i4 * i35) % 2) - 1], 1).show();
                            objArr2 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                            int i36 = ((int[]) objArr[2])[0];
                            int i37 = ((int[]) objArr[0])[0];
                            int i38 = ((int[]) objArr[1])[0];
                            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                            int i39 = ~iElapsedRealtime;
                            int i40 = i36 + (((~(i39 | (-402405607))) | (~((-985924948) | i39)) | 314835010) * (-397)) + 1559488004 + ((iElapsedRealtime | (-758660534)) * 397);
                            int i41 = (i40 << 13) ^ i40;
                            int i42 = i41 ^ (i41 >>> 17);
                            i5 = 0;
                            ((int[]) objArr2[2])[0] = i42 ^ (i42 << 5);
                        }
                        objE = e.e(-985596756);
                        if (objE == null) {
                            int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1218;
                            int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i5, i5) + 20;
                            char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i5) + 1);
                            byte b5 = (byte) i5;
                            byte b10 = b5;
                            int i43 = i5;
                            Object[] objArr20 = new Object[1];
                            o(b5, b10, (byte) (b10 - 1), objArr20);
                            objE = e.a(iLastIndexOf, iLastIndexOf2, cLastIndexOf, 1663354293, false, (String) objArr20[i43], null);
                        }
                        j2 = ((Field) objE).getLong(null);
                        if (j2 != -1) {
                            c2 = '\b';
                            if (j2 + 1939 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                                objE14 = e.e(-981902672);
                                if (objE14 == null) {
                                    int i44 = 1218 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                                    int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 19;
                                    char bitsPerPixel2 = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                                    byte length2 = (byte) $$a.length;
                                    c3 = 6;
                                    byte b11 = (byte) (length2 - 4);
                                    c4 = 7;
                                    i10 = 4;
                                    Object[] objArr21 = new Object[1];
                                    o(length2, b11, (byte) (b11 - 1), objArr21);
                                    objE14 = e.a(i44, iCombineMeasuredStates, bitsPerPixel2, 1662870441, false, (String) objArr21[0], null);
                                } else {
                                    c3 = 6;
                                    c4 = 7;
                                    i10 = 4;
                                }
                                Object[] objArr22 = (Object[]) ((Field) objE14).get(null);
                                Object[] objArr23 = new Object[10];
                                objArr23[i10] = new int[]{i};
                                objArr23[8] = new int[]{i};
                                objArr23[9] = new int[1];
                                int i45 = ((int[]) objArr22[i10])[0];
                                int i46 = ((int[]) objArr22[8])[0];
                                String str = (String) objArr22[5];
                                String str2 = (String) objArr22[3];
                                String str3 = (String) objArr22[c4];
                                String str4 = (String) objArr22[1];
                                String str5 = (String) objArr22[0];
                                String str6 = (String) objArr22[c3];
                                String str7 = (String) objArr22[2];
                                objArr23[5] = str;
                                objArr23[3] = str2;
                                objArr23[c4] = str3;
                                objArr23[1] = str4;
                                objArr23[0] = str5;
                                objArr23[c3] = str6;
                                objArr23[2] = str7;
                                int i47 = ~System.identityHashCode(this);
                                int i48 = (((~((-719583535) | i47)) | 86276) * (-241)) + 677159926 + (((~(i47 | (-719497259))) | 268699216) * 241) + 954572824;
                                int i49 = (i48 << 13) ^ i48;
                                int i50 = i49 ^ (i49 >>> 17);
                                ((int[]) objArr23[9])[0] = i50 ^ (i50 << 5);
                                objArr3 = objArr23;
                                objArr2 = objArr2;
                            }
                            if (((int[]) objArr3[i10])[0] == ((int[]) objArr3[c2])[0]) {
                                g = (i + 65) % 128;
                                objArr4 = new Object[10];
                                objArr4[i10] = new int[]{i};
                                objArr4[c2] = new int[]{i};
                                objArr4[9] = new int[1];
                                int i51 = ((int[]) objArr3[9])[0];
                                int i52 = ((int[]) objArr3[i10])[0];
                                int i53 = ((int[]) objArr3[c2])[0];
                                String str8 = (String) objArr3[5];
                                String str9 = (String) objArr3[3];
                                String str10 = (String) objArr3[c4];
                                String str11 = (String) objArr3[1];
                                String str12 = (String) objArr3[0];
                                String str13 = (String) objArr3[c3];
                                String str14 = (String) objArr3[2];
                                objArr4[5] = str8;
                                objArr4[3] = str9;
                                objArr4[c4] = str10;
                                objArr4[1] = str11;
                                objArr4[0] = str12;
                                objArr4[c3] = str13;
                                objArr4[2] = str14;
                                int iIdentityHashCode = System.identityHashCode(this);
                                int i54 = ~((-381611517) | iIdentityHashCode);
                                int i55 = (-467299062) + ((311725432 | i54) * (-280)) + ((i54 | (~((-606757511) | iIdentityHashCode))) * 140);
                                int i56 = ~((-69886085) | iIdentityHashCode);
                                int i57 = ~iIdentityHashCode;
                                int i58 = i51 + i55 + (((~(i57 | (-536871427))) | i56 | (~((-311725433) | i57))) * 140);
                                int i59 = (i58 << 13) ^ i58;
                                int i60 = i59 ^ (i59 >>> 17);
                                ((int[]) objArr4[9])[0] = i60 ^ (i60 << 5);
                                objE5 = e.e(1248209080);
                                if (objE5 == null) {
                                    int i61 = 1106 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                                    int i62 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 18;
                                    char cResolveSizeAndState = (char) (3186 - View.resolveSizeAndState(0, 0, 0));
                                    byte b12 = (byte) 0;
                                    byte b13 = b12;
                                    Object[] objArr24 = new Object[1];
                                    o(b12, b13, (byte) (b13 - 1), objArr24);
                                    objE5 = e.a(i61, i62, cResolveSizeAndState, -335408735, false, (String) objArr24[0], null);
                                }
                                j3 = ((Field) objE5).getLong(null);
                                if (j3 == -1 && j3 + 1913 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                                    i = (g + 81) % 128;
                                    Object objE17 = e.e(1250979643);
                                    if (objE17 == null) {
                                        int i63 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1104;
                                        int iIndexOf2 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 19;
                                        char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 3187);
                                        byte b14 = (byte) (-$$a[3]);
                                        byte b15 = (byte) (b14 - 3);
                                        c5 = 'u';
                                        i11 = 26;
                                        Object[] objArr25 = new Object[1];
                                        o(b14, b15, (byte) (b15 - 1), objArr25);
                                        objE17 = e.a(i63, iIndexOf2, cIndexOf, -319531486, false, (String) objArr25[0], null);
                                    } else {
                                        c5 = 'u';
                                        i11 = 26;
                                    }
                                    Object[] objArr26 = (Object[]) ((Field) objE17).get(null);
                                    objArr6 = new Object[i10];
                                    objArr6[0] = new int[]{i};
                                    objArr6[1] = new int[]{i};
                                    objArr6[3] = new int[1];
                                    int i64 = ((int[]) objArr26[0])[0];
                                    int i65 = ((int[]) objArr26[1])[0];
                                    objArr6[2] = (String) objArr26[2];
                                    int iNextInt = new Random().nextInt(2142666119);
                                    int i66 = ~iNextInt;
                                    int i67 = (((201184629 + (((~((-1029106324) | i66)) | (-301392879)) * (-602))) + ((((~(iNextInt | (-1029106324))) | 738199569) | (~((-10486125) | i66))) * (-301))) + ((~(i66 | (-301392879))) * 301)) - 785096215;
                                    int i68 = i67 ^ (i67 << 13);
                                    int i69 = i68 ^ (i68 >>> 17);
                                    ((int[]) objArr6[3])[0] = i69 ^ (i69 << 5);
                                    objArr5 = objArr4;
                                } else {
                                    c5 = 'u';
                                    i11 = 26;
                                    Object[] objArr27 = new Object[1];
                                    l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 27, objArr27);
                                    Class<?> cls2 = Class.forName(((String) objArr27[0]).intern());
                                    Object[] objArr28 = new Object[1];
                                    l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", (ViewConfiguration.getScrollFriction() > r3 ? 1 : (ViewConfiguration.getScrollFriction() == r3 ? 0 : -1)) + 17, objArr28);
                                    applicationContext = (Context) cls2.getMethod(((String) objArr28[0]).intern(), null).invoke(null, null);
                                    if (applicationContext != null) {
                                        if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                                            applicationContext = applicationContext.getApplicationContext();
                                        } else {
                                            applicationContext = null;
                                        }
                                    }
                                    try {
                                        Object[] objArr29 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, -785096215};
                                        Object[] objArr30 = new Object[1];
                                        k(new int[]{-1647088225, 936438702, -1810670084, -67749899, -346915624, 1559089720, 1422509599, 699305639, -2030613951, -1049600898, 2093260691, 1318499247, 1730345961, -29247242, -1767585753, 1303733291, 1315469977, -1268269182, -915898431, -1341390877, -1144505448, -567498473}, ((Process.getThreadPriority(0) + 20) >> 6) + 44, objArr30);
                                        Class<?> cls3 = Class.forName(((String) objArr30[0]).intern());
                                        byte b16 = (byte) ($$e | 26);
                                        byte b17 = $$d[117];
                                        objArr5 = objArr4;
                                        Object[] objArr31 = new Object[1];
                                        p(b16, b17, (byte) (b17 | 43), objArr31);
                                        String str15 = (String) objArr31[0];
                                        context = applicationContext;
                                        Object[] objArr32 = new Object[1];
                                        q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr32);
                                        objArr6 = (Object[]) cls3.getMethod(str15, Class.forName((String) objArr32[0]), cls, cls, cls).invoke(null, objArr29);
                                        if (context != null) {
                                            objE6 = e.e(1250979643);
                                            if (objE6 == null) {
                                                int iKeyCodeFromString = 1105 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                                int capsMode = 18 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                                char c13 = (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 3186);
                                                byte b18 = (byte) (-$$a[3]);
                                                byte b19 = (byte) (b18 - 3);
                                                Object[] objArr33 = new Object[1];
                                                o(b18, b19, (byte) (b19 - 1), objArr33);
                                                objE6 = e.a(iKeyCodeFromString, capsMode, c13, -319531486, false, (String) objArr33[0], null);
                                            }
                                            ((Field) objE6).set(null, objArr6);
                                            try {
                                                Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                                objE7 = e.e(1248209080);
                                                if (objE7 == null) {
                                                    int i70 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1104;
                                                    int bitsPerPixel3 = 17 - ImageFormat.getBitsPerPixel(0);
                                                    char cKeyCodeFromString = (char) (3186 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                                                    byte b20 = (byte) 0;
                                                    byte b21 = b20;
                                                    Object[] objArr34 = new Object[1];
                                                    o(b20, b21, (byte) (b21 - 1), objArr34);
                                                    objE7 = e.a(i70, bitsPerPixel3, cKeyCodeFromString, -335408735, false, (String) objArr34[0], null);
                                                }
                                                ((Field) objE7).set(null, lValueOf);
                                            } catch (Exception unused) {
                                                throw new RuntimeException();
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        Throwable cause = th2.getCause();
                                        if (cause != null) {
                                            throw cause;
                                        }
                                        throw th2;
                                    }
                                }
                                i12 = ((int[]) objArr6[1])[0];
                                i13 = ((int[]) objArr6[0])[0];
                                if (i13 == i12) {
                                    objArr7 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                                    int i71 = ((int[]) objArr6[3])[0];
                                    int i72 = ((int[]) objArr6[0])[0];
                                    int i73 = ((int[]) objArr6[1])[0];
                                    String str16 = (String) objArr6[2];
                                    int i74 = ~System.identityHashCode(this);
                                    int i75 = i71 + (-1025782908) + (((~(i74 | 104073569)) | (-658505060)) * (-160)) + (((~(i74 | (-623639876))) | 104073569) * 160);
                                    int i76 = (i75 << 13) ^ i75;
                                    int i77 = i76 ^ (i76 >>> 17);
                                    ((int[]) objArr7[3])[0] = i77 ^ (i77 << 5);
                                    g = (i + 93) % 128;
                                    i14 = 0;
                                } else {
                                    Toast.makeText((Context) null, i13 / (((i13 - 1) * i13) % 2), 0).show();
                                    objArr7 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                                    int i78 = ((int[]) objArr6[3])[0];
                                    int i79 = ((int[]) objArr6[0])[0];
                                    int i80 = ((int[]) objArr6[1])[0];
                                    String str17 = (String) objArr6[2];
                                    int iIdentityHashCode2 = System.identityHashCode(this);
                                    int i81 = ~iIdentityHashCode2;
                                    int i82 = i78 + 1950594781 + (((~((-807405606) | i81)) | (~((-18453579) | iIdentityHashCode2)) | (~(905551343 | iIdentityHashCode2))) * 765) + ((807405605 | (~((-825859184) | i81))) * 1530) + (((~(iIdentityHashCode2 | (-825859184))) | (~(i81 | 905551343))) * 765);
                                    int i83 = (i82 << 13) ^ i82;
                                    int i84 = i83 ^ (i83 >>> 17);
                                    i14 = 0;
                                    ((int[]) objArr7[3])[0] = i84 ^ (i84 << 5);
                                }
                                objE8 = e.e(1250056122);
                                if (objE8 == null) {
                                    int tapTimeout3 = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                                    int iArgb = Color.argb(i14, i14, i14, i14) + 18;
                                    char cArgb = (char) (Color.argb(i14, i14, i14, i14) + 3186);
                                    byte b22 = (byte) ($$b & 2);
                                    byte b23 = (byte) (b22 - 2);
                                    Object[] objArr35 = new Object[1];
                                    o(b22, b23, (byte) (b23 - 1), objArr35);
                                    objE8 = e.a(tapTimeout3, iArgb, cArgb, -320442717, false, (String) objArr35[0], null);
                                }
                                j4 = ((Field) objE8).getLong(null);
                                if (j4 == -1 && j4 + 1883 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                                    i = (g + 77) % 128;
                                    Object objE18 = e.e(1255597248);
                                    if (objE18 == null) {
                                        int mode = View.MeasureSpec.getMode(0) + 1105;
                                        int iMakeMeasureSpec = 18 - View.MeasureSpec.makeMeasureSpec(0, 0);
                                        char cResolveOpacity = (char) (Drawable.resolveOpacity(0, 0) + 3186);
                                        byte b24 = (byte) 0;
                                        c10 = 24;
                                        Object[] objArr36 = new Object[1];
                                        o((byte) ($$b & 56), b24, (byte) (b24 - 1), objArr36);
                                        objE18 = e.a(mode, iMakeMeasureSpec, cResolveOpacity, -323822119, false, (String) objArr36[0], null);
                                    } else {
                                        c10 = 24;
                                    }
                                    Object[] objArr37 = (Object[]) ((Field) objE18).get(null);
                                    objArr8 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                                    int i85 = ((int[]) objArr37[0])[0];
                                    int i86 = ((int[]) objArr37[1])[0];
                                    String str18 = (String) objArr37[2];
                                    int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                                    int i87 = ~iMaxMemory;
                                    int i88 = (~((-455643356) | i87)) | 270536905;
                                    int i89 = ~(iMaxMemory | 457176539);
                                    int i90 = ((i88 | i89) * (-252)) + 183536768 + ((i89 | (~(i87 | (-185106451)))) * 252) + 1631490284;
                                    int i91 = (i90 << 13) ^ i90;
                                    int i92 = i91 ^ (i91 >>> 17);
                                    ((int[]) objArr8[3])[0] = i92 ^ (i92 << 5);
                                    objArr7 = objArr7;
                                } else {
                                    c10 = 24;
                                    Object[] objArr38 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1631490284};
                                    byte b25 = (byte) ($$e | 26);
                                    byte[] bArr2 = $$d;
                                    Object[] objArr39 = new Object[1];
                                    p(b25, bArr2[24], bArr2[c5], objArr39);
                                    Class<?> cls4 = Class.forName((String) objArr39[0]);
                                    Object[] objArr40 = new Object[1];
                                    p((byte) 79, (byte) (-bArr2[9]), (byte) 43, objArr40);
                                    objArr8 = (Object[]) cls4.getMethod((String) objArr40[0], cls, cls).invoke(null, objArr38);
                                    objE9 = e.e(1255597248);
                                    if (objE9 == null) {
                                        int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1105;
                                        int iResolveSize = View.resolveSize(0, 0) + 18;
                                        char c14 = (char) (3186 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)));
                                        byte b26 = (byte) 0;
                                        Object[] objArr41 = new Object[1];
                                        o((byte) ($$b & 56), b26, (byte) (b26 - 1), objArr41);
                                        objE9 = e.a(iIndexOf3, iResolveSize, c14, -323822119, false, (String) objArr41[0], null);
                                    }
                                    ((Field) objE9).set(null, objArr8);
                                    try {
                                        Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                        objE10 = e.e(1250056122);
                                        if (objE10 == null) {
                                            int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 1105;
                                            int mode2 = View.MeasureSpec.getMode(0) + 18;
                                            char packedPositionGroup = (char) (ExpandableListView.getPackedPositionGroup(0L) + 3186);
                                            byte b27 = (byte) ($$b & 2);
                                            byte b28 = (byte) (b27 - 2);
                                            Object[] objArr42 = new Object[1];
                                            o(b27, b28, (byte) (b28 - 1), objArr42);
                                            objE10 = e.a(iNormalizeMetaState, mode2, packedPositionGroup, -320442717, false, (String) objArr42[0], null);
                                        }
                                        ((Field) objE10).set(null, lValueOf2);
                                    } catch (Exception unused2) {
                                        throw new RuntimeException();
                                    }
                                }
                                i15 = ((int[]) objArr8[1])[0];
                                i16 = ((int[]) objArr8[0])[0];
                                if (i16 == i15) {
                                    g = (i + 35) % 128;
                                    objArr9 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                                    int i93 = ((int[]) objArr8[3])[0];
                                    int i94 = ((int[]) objArr8[0])[0];
                                    int i95 = ((int[]) objArr8[1])[0];
                                    String str19 = (String) objArr8[2];
                                    int iIdentityHashCode3 = System.identityHashCode(this);
                                    int i96 = ~iIdentityHashCode3;
                                    int i97 = i93 + ((((~(938171389 | i96)) | (~((-79694373) | iIdentityHashCode3))) * 988) - 355523520) + (((~(iIdentityHashCode3 | 130763572)) | 807407817 | (~(i96 | (-79694373)))) * 988);
                                    int i98 = (i97 << 13) ^ i97;
                                    int i99 = i98 ^ (i98 >>> 17);
                                    ((int[]) objArr9[3])[0] = i99 ^ (i99 << 5);
                                    i17 = 0;
                                } else {
                                    new ArrayList().add((String) objArr8[2]);
                                    int[] iArr4 = new int[i16];
                                    int i100 = i16 - 1;
                                    iArr4[i100] = 1;
                                    Toast.makeText((Context) null, iArr4[((i16 * i100) % 2) - 1], 1).show();
                                    objArr9 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                                    int i101 = ((int[]) objArr8[3])[0];
                                    int i102 = ((int[]) objArr8[0])[0];
                                    int i103 = ((int[]) objArr8[1])[0];
                                    String str20 = (String) objArr8[2];
                                    int iIdentityHashCode4 = System.identityHashCode(this);
                                    int i104 = ~((-540297618) | iIdentityHashCode4);
                                    int i105 = ~iIdentityHashCode4;
                                    int i106 = i101 + 1905271700 + ((i104 | (~(187415827 | i105))) * (-1808)) + (((~((-2099474) | iIdentityHashCode4)) | (~(i105 | 725613971))) * 904) + (((~(iIdentityHashCode4 | (-187415828))) | 538198144 | (~(540297617 | i105))) * 904);
                                    int i107 = (i106 << 13) ^ i106;
                                    int i108 = i107 ^ (i107 >>> 17);
                                    i17 = 0;
                                    ((int[]) objArr9[3])[0] = i108 ^ (i108 << 5);
                                }
                                Object[] objArr43 = objArr9;
                                objE11 = e.e(1249132601);
                                if (objE11 == null) {
                                    int iIndexOf4 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i17);
                                    int minimumFlingVelocity2 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18;
                                    char mode3 = (char) (3186 - View.MeasureSpec.getMode(i17));
                                    byte b29 = (byte) ($$b & 1);
                                    byte b30 = (byte) (b29 - 1);
                                    Object[] objArr44 = new Object[1];
                                    o(b29, b30, (byte) (b30 - 1), objArr44);
                                    objE11 = e.a(iIndexOf4, minimumFlingVelocity2, mode3, -334464736, false, (String) objArr44[0], null);
                                }
                                j5 = ((Field) objE11).getLong(null);
                                if (j5 != -1) {
                                    i21 = g + 9;
                                    i = i21 % 128;
                                    if (i21 % 2 != 0 ? j5 + 2002 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j5 - 2002 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, null)).longValue()) {
                                        i = (g + 69) % 128;
                                        Object objE19 = e.e(1251903164);
                                        if (objE19 == null) {
                                            int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 1105;
                                            int iIndexOf5 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                                            char cIndexOf2 = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 3186);
                                            byte length3 = (byte) $$a.length;
                                            byte b31 = (byte) (length3 - 4);
                                            Object[] objArr45 = new Object[1];
                                            o(length3, b31, (byte) (b31 - 1), objArr45);
                                            objE19 = e.a(scrollBarSize, iIndexOf5, cIndexOf2, -319111259, false, (String) objArr45[0], null);
                                        }
                                        Object[] objArr46 = (Object[]) ((Field) objE19).get(null);
                                        objArr11 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                                        int i109 = ((int[]) objArr46[0])[0];
                                        int i110 = ((int[]) objArr46[1])[0];
                                        String str21 = (String) objArr46[2];
                                        int iIdentityHashCode5 = System.identityHashCode(this);
                                        int i111 = ~(1055887355 | iIdentityHashCode5);
                                        int i112 = (-978273036) + ((303007760 | i111) * (-476)) + (i111 * 952) + ((~((~iIdentityHashCode5) | 1055887355)) * 476) + 1828452449;
                                        int i113 = (i112 << 13) ^ i112;
                                        int i114 = i113 ^ (i113 >>> 17);
                                        ((int[]) objArr11[3])[0] = i114 ^ (i114 << 5);
                                    } else {
                                        Object[] objArr47 = new Object[1];
                                        l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", 25 - ImageFormat.getBitsPerPixel(0), objArr47);
                                        Class<?> cls5 = Class.forName(((String) objArr47[0]).intern());
                                        Object[] objArr48 = new Object[1];
                                        l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18, objArr48);
                                        applicationContext2 = (Context) cls5.getMethod(((String) objArr48[0]).intern(), null).invoke(null, null);
                                        if (applicationContext2 != null) {
                                            if ((applicationContext2 instanceof ContextWrapper) || ((ContextWrapper) applicationContext2).getBaseContext() != null) {
                                                applicationContext2 = applicationContext2.getApplicationContext();
                                            } else {
                                                applicationContext2 = null;
                                            }
                                        }
                                        Object[] objArr49 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1828452449};
                                        byte[] bArr3 = $$d;
                                        Object[] objArr50 = new Object[1];
                                        p((byte) 79, bArr3[c10], (byte) (-bArr3[18]), objArr50);
                                        Class<?> cls6 = Class.forName((String) objArr50[0]);
                                        byte b32 = (byte) ($$e | 26);
                                        byte b33 = bArr3[c5];
                                        Object[] objArr51 = new Object[1];
                                        p(b32, b33, (byte) (b33 | 43), objArr51);
                                        String str22 = (String) objArr51[0];
                                        Object[] objArr52 = new Object[1];
                                        q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr52);
                                        objArr10 = (Object[]) cls6.getMethod(str22, Class.forName((String) objArr52[0]), cls, cls).invoke(null, objArr49);
                                        if (applicationContext2 != null) {
                                            objE12 = e.e(1251903164);
                                            if (objE12 == null) {
                                                int i115 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                                                int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18;
                                                char cIndexOf3 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                                byte length4 = (byte) $$a.length;
                                                byte b34 = (byte) (length4 - 4);
                                                Object[] objArr53 = new Object[1];
                                                o(length4, b34, (byte) (b34 - 1), objArr53);
                                                objE12 = e.a(i115, doubleTapTimeout, cIndexOf3, -319111259, false, (String) objArr53[0], null);
                                            }
                                            ((Field) objE12).set(null, objArr10);
                                            try {
                                                Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                                objE13 = e.e(1249132601);
                                                if (objE13 == null) {
                                                    int maximumDrawingCacheSize = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                                    int i116 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1)) + 18;
                                                    char c15 = (char) (3186 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                                                    byte b35 = (byte) ($$b & 1);
                                                    byte b36 = (byte) (b35 - 1);
                                                    Object[] objArr54 = new Object[1];
                                                    o(b35, b36, (byte) (b36 - 1), objArr54);
                                                    objE13 = e.a(maximumDrawingCacheSize, i116, c15, -334464736, false, (String) objArr54[0], null);
                                                }
                                                ((Field) objE13).set(null, lValueOf3);
                                            } catch (Exception unused3) {
                                                throw new RuntimeException();
                                            }
                                        }
                                        objArr11 = objArr10;
                                    }
                                } else {
                                    Object[] objArr410 = new Object[1];
                                    l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", 25 - ImageFormat.getBitsPerPixel(0), objArr410);
                                    Class<?> cls7 = Class.forName(((String) objArr410[0]).intern());
                                    Object[] objArr411 = new Object[1];
                                    l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18, objArr411);
                                    applicationContext2 = (Context) cls7.getMethod(((String) objArr411[0]).intern(), null).invoke(null, null);
                                    if (applicationContext2 != null) {
                                        if (applicationContext2 instanceof ContextWrapper) {
                                            applicationContext2 = applicationContext2.getApplicationContext();
                                        } else {
                                            applicationContext2 = applicationContext2.getApplicationContext();
                                        }
                                    }
                                    Object[] objArr412 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1828452449};
                                    byte[] bArr4 = $$d;
                                    Object[] objArr55 = new Object[1];
                                    p((byte) 79, bArr4[c10], (byte) (-bArr4[18]), objArr55);
                                    Class<?> cls8 = Class.forName((String) objArr55[0]);
                                    byte b37 = (byte) ($$e | 26);
                                    byte b38 = bArr4[c5];
                                    Object[] objArr56 = new Object[1];
                                    p(b37, b38, (byte) (b38 | 43), objArr56);
                                    String str23 = (String) objArr56[0];
                                    Object[] objArr57 = new Object[1];
                                    q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr57);
                                    objArr10 = (Object[]) cls8.getMethod(str23, Class.forName((String) objArr57[0]), cls, cls).invoke(null, objArr412);
                                    if (applicationContext2 != null) {
                                        objE12 = e.e(1251903164);
                                        if (objE12 == null) {
                                            int i117 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                                            int doubleTapTimeout2 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18;
                                            char cIndexOf4 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                            byte length5 = (byte) $$a.length;
                                            byte b39 = (byte) (length5 - 4);
                                            Object[] objArr58 = new Object[1];
                                            o(length5, b39, (byte) (b39 - 1), objArr58);
                                            objE12 = e.a(i117, doubleTapTimeout2, cIndexOf4, -319111259, false, (String) objArr58[0], null);
                                        }
                                        ((Field) objE12).set(null, objArr10);
                                        Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                        objE13 = e.e(1249132601);
                                        if (objE13 == null) {
                                            int maximumDrawingCacheSize2 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                            int i118 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1)) + 18;
                                            char c16 = (char) (3186 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                                            byte b310 = (byte) ($$b & 1);
                                            byte b311 = (byte) (b310 - 1);
                                            Object[] objArr59 = new Object[1];
                                            o(b310, b311, (byte) (b311 - 1), objArr59);
                                            objE13 = e.a(maximumDrawingCacheSize2, i118, c16, -334464736, false, (String) objArr59[0], null);
                                        }
                                        ((Field) objE13).set(null, lValueOf4);
                                    }
                                    objArr11 = objArr10;
                                }
                                i18 = ((int[]) objArr11[1])[0];
                                i19 = ((int[]) objArr11[0])[0];
                                if (i19 == i18) {
                                    objArr12 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                                    int i119 = ((int[]) objArr11[3])[0];
                                    int i120 = ((int[]) objArr11[0])[0];
                                    int i121 = ((int[]) objArr11[1])[0];
                                    String str24 = (String) objArr11[2];
                                    int i122 = ~((~System.identityHashCode(this)) | 784561045);
                                    int i123 = i119 + ((37970064 | i122) * (-374)) + 1991462838 + ((i122 | 746590981) * 374);
                                    int i124 = (i123 << 13) ^ i123;
                                    int i125 = i124 ^ (i124 >>> 17);
                                    ((int[]) objArr12[3])[0] = i125 ^ (i125 << 5);
                                    c11 = 0;
                                } else {
                                    int[] iArr5 = new int[i19];
                                    int i126 = i19 - 1;
                                    iArr5[i126] = 1;
                                    Toast.makeText((Context) null, iArr5[((i19 * i126) % 2) - 1], 1).show();
                                    objArr12 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                                    int i127 = ((int[]) objArr11[3])[0];
                                    int i128 = ((int[]) objArr11[0])[0];
                                    int i129 = ((int[]) objArr11[1])[0];
                                    String str25 = (String) objArr11[2];
                                    int iIdentityHashCode6 = System.identityHashCode(this);
                                    int i130 = i127 + (-802702600) + (((~((-543505030) | iIdentityHashCode6)) | (-184208416)) * (-964)) + (((~((~iIdentityHashCode6) | (-543505030))) | 537211520) * (-964));
                                    int i131 = (i130 << 13) ^ i130;
                                    int i132 = i131 ^ (i131 >>> 17);
                                    c11 = 0;
                                    ((int[]) objArr12[3])[0] = i132 ^ (i132 << 5);
                                }
                                Object[] objArr60 = objArr12;
                                Intrinsics.checkNotNullParameter(publicKey, ResidentOffersDataFactory.EMPTY_STRING);
                                Object[] objArr61 = new Object[1];
                                l("絿币ዚ\ue312毒⬌\ue941땶쁎舂\ue941땶", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 12, objArr61);
                                String strIntern5 = ((String) objArr61[c11]).intern();
                                Object[] objArr62 = new Object[1];
                                l("ữ⡟곯휂싩㚊혳躾ꌔⰹ뫀痱ဋᲈ陶\ud8c0쀤ꠁ閾\u0bff瘧弑䭡↻恝╃쨓弄ῤﾖ旈\uf6ba㽙峟뎀ꬔ噀Ⰷ", 38 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr62);
                                String strConcat = strIntern5.concat(((String) objArr62[c11]).intern());
                                int i133 = ((int[]) objArr7[3])[c11];
                                int i134 = i133 * i133;
                                int i135 = -(341470784 * i133);
                                int i136 = ((i134 | i135) << 1) - (i134 ^ i135);
                                int i137 = -(i133 * (-397460496));
                                int i138 = (i136 & i137) + (i137 | i136);
                                int i139 = (i138 ^ 690025024) + ((690025024 & i138) << 1);
                                int i140 = (i139 - (~((((i139 >> 18) - 32767) / 16384) + 1))) - 1;
                                int i141 = i139 >> 20;
                                int i142 = (((i141 | (-8191)) << 1) - (i141 ^ (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                                int i143 = (-(i140 ^ ((i142 & 1) + (i142 | 1)))) + 5;
                                int i144 = ((i143 >> 24) - 511) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                                int i145 = (i144 ^ 1) + ((i144 & 1) << 1);
                                Cipher cipher = Cipher.getInstance(strConcat.substring(111600 / ((i143 & (-((i145 & 1) + (i145 | 1)))) * 1860)));
                                Object[] objArr63 = new Object[1];
                                l("쉝镈絿币얫න䳼\udb05", 7 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr63);
                                String strIntern6 = ((String) objArr63[0]).intern();
                                Object[] objArr64 = new Object[1];
                                l("떏\uedeb\udaef\ue921㝂ჱ慶\uf32e", View.MeasureSpec.getSize(0) + 7, objArr64);
                                String strConcat2 = strIntern6.concat(((String) objArr64[0]).intern());
                                int i146 = ((int[]) objArr5[9])[0];
                                int i147 = i146 * i146;
                                int i148 = -(393456416 * i146);
                                int i149 = ((i147 | i148) << 1) - (i147 ^ i148);
                                int i150 = -(i146 * (-1905175960));
                                int i151 = (((i149 | i150) << 1) - (i150 ^ i149)) - (-2035648016);
                                int i152 = i151 >> 26;
                                int i153 = (((i152 ^ SignalFilter.MIN_RSSI) + ((i152 & SignalFilter.MIN_RSSI) << 1)) / 64) + 1;
                                int i154 = -((((i151 | i153) << 1) - (i153 ^ i151)) ^ ((((i151 >> 19) - 16383) / 8192) + 1));
                                int i155 = (i154 ^ 7) + ((i154 & 7) << 1);
                                int i156 = i155 >> 27;
                                int i157 = ((i156 ^ (-63)) + ((i156 & (-63)) << 1)) / 32;
                                String strSubstring = strConcat2.substring(38192 / (((-(((i157 & 1) + (i157 | 1)) + 1)) & i155) * 682));
                                Object[] objArr65 = new Object[1];
                                l("䁧羽떤㬹풦ⱔﾷؐ籉\ue5d6庙ች", 12 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr65);
                                String strIntern7 = ((String) objArr65[0]).intern();
                                Object[] objArr66 = new Object[1];
                                k(new int[]{1629105725, 468800284}, (Process.myTid() >> 22) + 4, objArr66);
                                String strConcat3 = strIntern7.concat(((String) objArr66[0]).intern());
                                int i158 = ((int[]) objArr2[2])[0];
                                int i159 = i158 * i158;
                                int i160 = -(1031498014 * i158);
                                int i161 = (i159 & i160) + (i159 | i160);
                                int i162 = -(i158 * (-403931556));
                                int i163 = ((i161 | i162) << 1) - (i162 ^ i161);
                                int i164 = ((i163 | 1449023881) << 1) - (1449023881 ^ i163);
                                int i165 = i164 >> 21;
                                int i166 = ((i165 ^ (-4095)) + ((i165 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED;
                                int i167 = (i166 & 1) + (i166 | 1);
                                int i168 = -(((((i164 >> 24) - 511) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) + 1) ^ ((i164 ^ i167) + ((i167 & i164) << 1)));
                                int i169 = ((i168 | 4) << 1) - (i168 ^ 4);
                                int i170 = (((i169 >> 26) + SignalFilter.MIN_RSSI) / 64) + 1;
                                String strSubstring2 = strConcat3.substring(66624 / ((i169 & (-((i170 & 1) + (i170 | 1)))) * 1388));
                                Object[] objArr67 = new Object[1];
                                l("떏\uedeb\udaef\ue921㝂ჱ慶\uf32e", 6 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr67);
                                cipher.init(1, publicKey, new OAEPParameterSpec(strSubstring, strSubstring2, new MGF1ParameterSpec(((String) objArr67[0]).intern()), PSource.PSpecified.DEFAULT));
                                String strEncodeToString = Base64.encodeToString(bArr, 2);
                                Intrinsics.checkNotNullExpressionValue(strEncodeToString, ResidentOffersDataFactory.EMPTY_STRING);
                                byte[] bytes = strEncodeToString.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, ResidentOffersDataFactory.EMPTY_STRING);
                                hex = HexUtils.toHex(cipher.doFinal(bytes));
                                Object[] objArr68 = new Object[1];
                                l("౨黜풦ⱔ鏄ꤳ\ue500撢풦ⱔ庙ች", 12 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr68);
                                String strIntern8 = ((String) objArr68[0]).intern();
                                int[] iArr6 = new int[i11];
                                // fill-array-data instruction
                                iArr6[0] = -862544307;
                                iArr6[1] = 1373444270;
                                iArr6[2] = -445489418;
                                iArr6[3] = -1356875217;
                                iArr6[4] = 1980912410;
                                iArr6[5] = 680206097;
                                iArr6[6] = 1980912410;
                                iArr6[7] = 680206097;
                                iArr6[8] = 1228932375;
                                iArr6[9] = -1782067848;
                                iArr6[10] = -1971765870;
                                iArr6[11] = 180823384;
                                iArr6[12] = 231222909;
                                iArr6[13] = -1207243624;
                                iArr6[14] = 1980912410;
                                iArr6[15] = 680206097;
                                iArr6[16] = 1980912410;
                                iArr6[17] = 680206097;
                                iArr6[18] = -1677388011;
                                iArr6[19] = 1130286233;
                                iArr6[20] = 856867710;
                                iArr6[21] = 1745891698;
                                iArr6[22] = 1980912410;
                                iArr6[23] = 680206097;
                                iArr6[24] = -1145204464;
                                iArr6[25] = -600811247;
                                Object[] objArr69 = new Object[1];
                                k(iArr6, 50 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr69);
                                String strConcat4 = strIntern8.concat(((String) objArr69[0]).intern());
                                int i171 = ((int[]) objArr43[3])[0];
                                int i172 = i171 * i171;
                                int i173 = -(902732634 * i171);
                                int i174 = (i172 ^ i173) + ((i172 & i173) << 1);
                                int i175 = -(i171 * (-1493028972));
                                int i176 = ((i174 | i175) << 1) - (i175 ^ i174);
                                int i177 = ((i176 | (-588833455)) << 1) - (i176 ^ (-588833455));
                                int i178 = i177 >> 20;
                                int i179 = (((i178 & (-8191)) + (i178 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) + 1;
                                int i180 = (i177 & i179) + (i179 | i177);
                                int i181 = i177 >> 21;
                                int i182 = ((i181 & (-4095)) + (i181 | (-4095))) / RecyclerView.n.FLAG_MOVED;
                                int i183 = -(i180 ^ (((i182 | 1) << 1) - (i182 ^ 1)));
                                int i184 = (i183 & 6) + (i183 | 6);
                                int i185 = i184 >> 28;
                                int i186 = ((i185 & (-31)) + (i185 | (-31))) / 16;
                                int i187 = (i186 ^ 1) + ((i186 & 1) << 1);
                                int i188 = 4486104 / (((-((i187 ^ 1) + ((i187 & 1) << 1))) & i184) * 1806);
                                int i189 = ((int[]) objArr60[3])[0];
                                int i190 = i189 * i189;
                                int i191 = -(861628301 * i189);
                                int i192 = ((((i190 | i191) << 1) - (i190 ^ i191)) - (~(-(i189 * (-128643461))))) - (-1281021967);
                                int i193 = i192 >> 18;
                                int i194 = ((i193 ^ (-32767)) + ((i193 & (-32767)) << 1)) / 16384;
                                int i195 = (i194 & 1) + (i194 | 1);
                                int i196 = (i192 & i195) + (i195 | i192);
                                int i197 = ((i192 >> 17) - 65535) / 32768;
                                int i198 = -(i196 ^ ((i197 & 1) + (i197 | 1)));
                                int i199 = ((i198 | 3) << 1) - (i198 ^ 3);
                                int i200 = i199 >> 25;
                                int i201 = ((i200 & (-255)) + (i200 | (-255))) / 128;
                                Intrinsics.checkNotNullExpressionValue(hex, strConcat4.substring(i188 + ((-1251828) / (((-(((i201 & 1) + (i201 | 1)) + 1)) & i199) * 1038))));
                                i20 = g + 101;
                                i = i20 % 128;
                                if (i20 % 2 == 0) {
                                    return hex;
                                }
                                throw null;
                            }
                            ArrayList arrayList = new ArrayList();
                            arrayList.add((String) objArr3[5]);
                            arrayList.add((String) objArr3[3]);
                            arrayList.add((String) objArr3[c4]);
                            arrayList.add((String) objArr3[1]);
                            arrayList.add((String) objArr3[0]);
                            arrayList.add((String) objArr3[c3]);
                            arrayList.add((String) objArr3[2]);
                            throw null;
                        }
                        c2 = '\b';
                        c3 = 6;
                        c4 = 7;
                        i10 = 4;
                        Object[] objArr70 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, 954572824};
                        objE2 = e.e(249143945);
                        if (objE2 == null) {
                            int iAlpha = Color.alpha(0) + 1217;
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0) + 19;
                            char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                            byte b40 = (byte) ($$b & 1);
                            byte b41 = (byte) (b40 - 1);
                            Object[] objArr71 = new Object[1];
                            o(b40, b41, (byte) (b41 - 1), objArr71);
                            objE2 = e.a(iAlpha, iMakeMeasureSpec2, cCombineMeasuredStates, -1463968880, false, (String) objArr71[0], new Class[]{cls, cls, cls});
                        }
                        objArr3 = (Object[]) ((Method) objE2).invoke(null, objArr70);
                        objE3 = e.e(-981902672);
                        if (objE3 == null) {
                            int i202 = 1218 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                            int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                            char mode4 = (char) View.MeasureSpec.getMode(0);
                            byte length6 = (byte) $$a.length;
                            byte b42 = (byte) (length6 - 4);
                            Object[] objArr72 = new Object[1];
                            o(length6, b42, (byte) (b42 - 1), objArr72);
                            objE3 = e.a(i202, offsetAfter, mode4, 1662870441, false, (String) objArr72[0], null);
                        }
                        ((Field) objE3).set(null, objArr3);
                        Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE4 = e.e(-985596756);
                        if (objE4 == null) {
                            int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1217;
                            int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 19;
                            char c17 = (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                            byte b43 = (byte) 0;
                            byte b44 = b43;
                            Object[] objArr73 = new Object[1];
                            o(b43, b44, (byte) (b44 - 1), objArr73);
                            objE4 = e.a(scrollDefaultDelay, pressedStateDuration, c17, 1663354293, false, (String) objArr73[0], null);
                        }
                        ((Field) objE4).set(null, lValueOf5);
                        if (((int[]) objArr3[i10])[0] == ((int[]) objArr3[c2])[0]) {
                            g = (i + 65) % 128;
                            objArr4 = new Object[10];
                            objArr4[i10] = new int[]{i52};
                            objArr4[c2] = new int[]{i53};
                            objArr4[9] = new int[1];
                            int i510 = ((int[]) objArr3[9])[0];
                            int i511 = ((int[]) objArr3[i10])[0];
                            int i512 = ((int[]) objArr3[c2])[0];
                            String str26 = (String) objArr3[5];
                            String str27 = (String) objArr3[3];
                            String str110 = (String) objArr3[c4];
                            String str111 = (String) objArr3[1];
                            String str112 = (String) objArr3[0];
                            String str113 = (String) objArr3[c3];
                            String str114 = (String) objArr3[2];
                            objArr4[5] = str26;
                            objArr4[3] = str27;
                            objArr4[c4] = str110;
                            objArr4[1] = str111;
                            objArr4[0] = str112;
                            objArr4[c3] = str113;
                            objArr4[2] = str114;
                            int iIdentityHashCode7 = System.identityHashCode(this);
                            int i513 = ~((-381611517) | iIdentityHashCode7);
                            int i514 = (-467299062) + ((311725432 | i513) * (-280)) + ((i513 | (~((-606757511) | iIdentityHashCode7))) * 140);
                            int i515 = ~((-69886085) | iIdentityHashCode7);
                            int i516 = ~iIdentityHashCode7;
                            int i517 = i510 + i514 + (((~(i516 | (-536871427))) | i515 | (~((-311725433) | i516))) * 140);
                            int i518 = (i517 << 13) ^ i517;
                            int i610 = i518 ^ (i518 >>> 17);
                            ((int[]) objArr4[9])[0] = i610 ^ (i610 << 5);
                            objE5 = e.e(1248209080);
                            if (objE5 == null) {
                                int i611 = 1106 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                                int i612 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 18;
                                char cResolveSizeAndState2 = (char) (3186 - View.resolveSizeAndState(0, 0, 0));
                                byte b110 = (byte) 0;
                                byte b111 = b110;
                                Object[] objArr210 = new Object[1];
                                o(b110, b111, (byte) (b111 - 1), objArr210);
                                objE5 = e.a(i611, i612, cResolveSizeAndState2, -335408735, false, (String) objArr210[0], null);
                            }
                            j3 = ((Field) objE5).getLong(null);
                            if (j3 == -1) {
                                c5 = 'u';
                                i11 = 26;
                                Object[] objArr211 = new Object[1];
                                l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 27, objArr211);
                                Class<?> cls9 = Class.forName(((String) objArr211[0]).intern());
                                Object[] objArr212 = new Object[1];
                                l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", (ViewConfiguration.getScrollFriction() > r3 ? 1 : (ViewConfiguration.getScrollFriction() == r3 ? 0 : -1)) + 17, objArr212);
                                applicationContext = (Context) cls9.getMethod(((String) objArr212[0]).intern(), null).invoke(null, null);
                                if (applicationContext != null) {
                                    if (applicationContext instanceof ContextWrapper) {
                                        applicationContext = applicationContext.getApplicationContext();
                                    } else {
                                        applicationContext = applicationContext.getApplicationContext();
                                    }
                                }
                                Object[] objArr213 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, -785096215};
                                Object[] objArr310 = new Object[1];
                                k(new int[]{-1647088225, 936438702, -1810670084, -67749899, -346915624, 1559089720, 1422509599, 699305639, -2030613951, -1049600898, 2093260691, 1318499247, 1730345961, -29247242, -1767585753, 1303733291, 1315469977, -1268269182, -915898431, -1341390877, -1144505448, -567498473}, ((Process.getThreadPriority(0) + 20) >> 6) + 44, objArr310);
                                Class<?> cls10 = Class.forName(((String) objArr310[0]).intern());
                                byte b112 = (byte) ($$e | 26);
                                byte b113 = $$d[117];
                                objArr5 = objArr4;
                                Object[] objArr311 = new Object[1];
                                p(b112, b113, (byte) (b113 | 43), objArr311);
                                String str115 = (String) objArr311[0];
                                context = applicationContext;
                                Object[] objArr312 = new Object[1];
                                q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr312);
                                objArr6 = (Object[]) cls10.getMethod(str115, Class.forName((String) objArr312[0]), cls, cls, cls).invoke(null, objArr213);
                                if (context != null) {
                                    objE6 = e.e(1250979643);
                                    if (objE6 == null) {
                                        int iKeyCodeFromString2 = 1105 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                        int capsMode2 = 18 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                        char c18 = (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 3186);
                                        byte b114 = (byte) (-$$a[3]);
                                        byte b115 = (byte) (b114 - 3);
                                        Object[] objArr313 = new Object[1];
                                        o(b114, b115, (byte) (b115 - 1), objArr313);
                                        objE6 = e.a(iKeyCodeFromString2, capsMode2, c18, -319531486, false, (String) objArr313[0], null);
                                    }
                                    ((Field) objE6).set(null, objArr6);
                                    Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE7 = e.e(1248209080);
                                    if (objE7 == null) {
                                        int i710 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1104;
                                        int bitsPerPixel4 = 17 - ImageFormat.getBitsPerPixel(0);
                                        char cKeyCodeFromString2 = (char) (3186 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                                        byte b210 = (byte) 0;
                                        byte b211 = b210;
                                        Object[] objArr314 = new Object[1];
                                        o(b210, b211, (byte) (b211 - 1), objArr314);
                                        objE7 = e.a(i710, bitsPerPixel4, cKeyCodeFromString2, -335408735, false, (String) objArr314[0], null);
                                    }
                                    ((Field) objE7).set(null, lValueOf6);
                                }
                            } else {
                                c5 = 'u';
                                i11 = 26;
                                Object[] objArr214 = new Object[1];
                                l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 27, objArr214);
                                Class<?> cls11 = Class.forName(((String) objArr214[0]).intern());
                                Object[] objArr215 = new Object[1];
                                l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", (ViewConfiguration.getScrollFriction() > r3 ? 1 : (ViewConfiguration.getScrollFriction() == r3 ? 0 : -1)) + 17, objArr215);
                                applicationContext = (Context) cls11.getMethod(((String) objArr215[0]).intern(), null).invoke(null, null);
                                if (applicationContext != null) {
                                    if (applicationContext instanceof ContextWrapper) {
                                        applicationContext = applicationContext.getApplicationContext();
                                    } else {
                                        applicationContext = applicationContext.getApplicationContext();
                                    }
                                }
                                Object[] objArr216 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, -785096215};
                                Object[] objArr315 = new Object[1];
                                k(new int[]{-1647088225, 936438702, -1810670084, -67749899, -346915624, 1559089720, 1422509599, 699305639, -2030613951, -1049600898, 2093260691, 1318499247, 1730345961, -29247242, -1767585753, 1303733291, 1315469977, -1268269182, -915898431, -1341390877, -1144505448, -567498473}, ((Process.getThreadPriority(0) + 20) >> 6) + 44, objArr315);
                                Class<?> cls12 = Class.forName(((String) objArr315[0]).intern());
                                byte b116 = (byte) ($$e | 26);
                                byte b117 = $$d[117];
                                objArr5 = objArr4;
                                Object[] objArr316 = new Object[1];
                                p(b116, b117, (byte) (b117 | 43), objArr316);
                                String str116 = (String) objArr316[0];
                                context = applicationContext;
                                Object[] objArr317 = new Object[1];
                                q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr317);
                                objArr6 = (Object[]) cls12.getMethod(str116, Class.forName((String) objArr317[0]), cls, cls, cls).invoke(null, objArr216);
                                if (context != null) {
                                    objE6 = e.e(1250979643);
                                    if (objE6 == null) {
                                        int iKeyCodeFromString3 = 1105 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                        int capsMode3 = 18 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                        char c19 = (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 3186);
                                        byte b118 = (byte) (-$$a[3]);
                                        byte b119 = (byte) (b118 - 3);
                                        Object[] objArr318 = new Object[1];
                                        o(b118, b119, (byte) (b119 - 1), objArr318);
                                        objE6 = e.a(iKeyCodeFromString3, capsMode3, c19, -319531486, false, (String) objArr318[0], null);
                                    }
                                    ((Field) objE6).set(null, objArr6);
                                    Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE7 = e.e(1248209080);
                                    if (objE7 == null) {
                                        int i711 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1104;
                                        int bitsPerPixel5 = 17 - ImageFormat.getBitsPerPixel(0);
                                        char cKeyCodeFromString3 = (char) (3186 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                                        byte b212 = (byte) 0;
                                        byte b213 = b212;
                                        Object[] objArr319 = new Object[1];
                                        o(b212, b213, (byte) (b213 - 1), objArr319);
                                        objE7 = e.a(i711, bitsPerPixel5, cKeyCodeFromString3, -335408735, false, (String) objArr319[0], null);
                                    }
                                    ((Field) objE7).set(null, lValueOf7);
                                }
                            }
                            i12 = ((int[]) objArr6[1])[0];
                            i13 = ((int[]) objArr6[0])[0];
                            if (i13 == i12) {
                                objArr7 = new Object[]{new int[]{i72}, new int[]{i73}, str16, new int[1]};
                                int i712 = ((int[]) objArr6[3])[0];
                                int i713 = ((int[]) objArr6[0])[0];
                                int i714 = ((int[]) objArr6[1])[0];
                                String str117 = (String) objArr6[2];
                                int i715 = ~System.identityHashCode(this);
                                int i716 = i712 + (-1025782908) + (((~(i715 | 104073569)) | (-658505060)) * (-160)) + (((~(i715 | (-623639876))) | 104073569) * 160);
                                int i717 = (i716 << 13) ^ i716;
                                int i718 = i717 ^ (i717 >>> 17);
                                ((int[]) objArr7[3])[0] = i718 ^ (i718 << 5);
                                g = (i + 93) % 128;
                                i14 = 0;
                            } else {
                                Toast.makeText((Context) null, i13 / (((i13 - 1) * i13) % 2), 0).show();
                                objArr7 = new Object[]{new int[]{i79}, new int[]{i80}, str17, new int[1]};
                                int i719 = ((int[]) objArr6[3])[0];
                                int i720 = ((int[]) objArr6[0])[0];
                                int i810 = ((int[]) objArr6[1])[0];
                                String str118 = (String) objArr6[2];
                                int iIdentityHashCode8 = System.identityHashCode(this);
                                int i811 = ~iIdentityHashCode8;
                                int i812 = i719 + 1950594781 + (((~((-807405606) | i811)) | (~((-18453579) | iIdentityHashCode8)) | (~(905551343 | iIdentityHashCode8))) * 765) + ((807405605 | (~((-825859184) | i811))) * 1530) + (((~(iIdentityHashCode8 | (-825859184))) | (~(i811 | 905551343))) * 765);
                                int i813 = (i812 << 13) ^ i812;
                                int i814 = i813 ^ (i813 >>> 17);
                                i14 = 0;
                                ((int[]) objArr7[3])[0] = i814 ^ (i814 << 5);
                            }
                            objE8 = e.e(1250056122);
                            if (objE8 == null) {
                                int tapTimeout4 = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                                int iArgb2 = Color.argb(i14, i14, i14, i14) + 18;
                                char cArgb2 = (char) (Color.argb(i14, i14, i14, i14) + 3186);
                                byte b214 = (byte) ($$b & 2);
                                byte b215 = (byte) (b214 - 2);
                                Object[] objArr320 = new Object[1];
                                o(b214, b215, (byte) (b215 - 1), objArr320);
                                objE8 = e.a(tapTimeout4, iArgb2, cArgb2, -320442717, false, (String) objArr320[0], null);
                            }
                            j4 = ((Field) objE8).getLong(null);
                            if (j4 == -1) {
                                c10 = 24;
                                Object[] objArr321 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1631490284};
                                byte b216 = (byte) ($$e | 26);
                                byte[] bArr5 = $$d;
                                Object[] objArr322 = new Object[1];
                                p(b216, bArr5[24], bArr5[c5], objArr322);
                                Class<?> cls13 = Class.forName((String) objArr322[0]);
                                Object[] objArr413 = new Object[1];
                                p((byte) 79, (byte) (-bArr5[9]), (byte) 43, objArr413);
                                objArr8 = (Object[]) cls13.getMethod((String) objArr413[0], cls, cls).invoke(null, objArr321);
                                objE9 = e.e(1255597248);
                                if (objE9 == null) {
                                    int iIndexOf6 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1105;
                                    int iResolveSize2 = View.resolveSize(0, 0) + 18;
                                    char c110 = (char) (3186 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)));
                                    byte b217 = (byte) 0;
                                    Object[] objArr414 = new Object[1];
                                    o((byte) ($$b & 56), b217, (byte) (b217 - 1), objArr414);
                                    objE9 = e.a(iIndexOf6, iResolveSize2, c110, -323822119, false, (String) objArr414[0], null);
                                }
                                ((Field) objE9).set(null, objArr8);
                                Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE10 = e.e(1250056122);
                                if (objE10 == null) {
                                    int iNormalizeMetaState2 = KeyEvent.normalizeMetaState(0) + 1105;
                                    int mode5 = View.MeasureSpec.getMode(0) + 18;
                                    char packedPositionGroup2 = (char) (ExpandableListView.getPackedPositionGroup(0L) + 3186);
                                    byte b218 = (byte) ($$b & 2);
                                    byte b219 = (byte) (b218 - 2);
                                    Object[] objArr415 = new Object[1];
                                    o(b218, b219, (byte) (b219 - 1), objArr415);
                                    objE10 = e.a(iNormalizeMetaState2, mode5, packedPositionGroup2, -320442717, false, (String) objArr415[0], null);
                                }
                                ((Field) objE10).set(null, lValueOf8);
                            } else {
                                c10 = 24;
                                Object[] objArr323 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1631490284};
                                byte b2110 = (byte) ($$e | 26);
                                byte[] bArr6 = $$d;
                                Object[] objArr324 = new Object[1];
                                p(b2110, bArr6[24], bArr6[c5], objArr324);
                                Class<?> cls14 = Class.forName((String) objArr324[0]);
                                Object[] objArr416 = new Object[1];
                                p((byte) 79, (byte) (-bArr6[9]), (byte) 43, objArr416);
                                objArr8 = (Object[]) cls14.getMethod((String) objArr416[0], cls, cls).invoke(null, objArr323);
                                objE9 = e.e(1255597248);
                                if (objE9 == null) {
                                    int iIndexOf7 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1105;
                                    int iResolveSize3 = View.resolveSize(0, 0) + 18;
                                    char c111 = (char) (3186 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)));
                                    byte b2111 = (byte) 0;
                                    Object[] objArr417 = new Object[1];
                                    o((byte) ($$b & 56), b2111, (byte) (b2111 - 1), objArr417);
                                    objE9 = e.a(iIndexOf7, iResolveSize3, c111, -323822119, false, (String) objArr417[0], null);
                                }
                                ((Field) objE9).set(null, objArr8);
                                Long lValueOf9 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE10 = e.e(1250056122);
                                if (objE10 == null) {
                                    int iNormalizeMetaState3 = KeyEvent.normalizeMetaState(0) + 1105;
                                    int mode6 = View.MeasureSpec.getMode(0) + 18;
                                    char packedPositionGroup3 = (char) (ExpandableListView.getPackedPositionGroup(0L) + 3186);
                                    byte b2112 = (byte) ($$b & 2);
                                    byte b2113 = (byte) (b2112 - 2);
                                    Object[] objArr418 = new Object[1];
                                    o(b2112, b2113, (byte) (b2113 - 1), objArr418);
                                    objE10 = e.a(iNormalizeMetaState3, mode6, packedPositionGroup3, -320442717, false, (String) objArr418[0], null);
                                }
                                ((Field) objE10).set(null, lValueOf9);
                            }
                            i15 = ((int[]) objArr8[1])[0];
                            i16 = ((int[]) objArr8[0])[0];
                            if (i16 == i15) {
                                g = (i + 35) % 128;
                                objArr9 = new Object[]{new int[]{i94}, new int[]{i95}, str19, new int[1]};
                                int i910 = ((int[]) objArr8[3])[0];
                                int i911 = ((int[]) objArr8[0])[0];
                                int i912 = ((int[]) objArr8[1])[0];
                                String str119 = (String) objArr8[2];
                                int iIdentityHashCode9 = System.identityHashCode(this);
                                int i913 = ~iIdentityHashCode9;
                                int i914 = i910 + ((((~(938171389 | i913)) | (~((-79694373) | iIdentityHashCode9))) * 988) - 355523520) + (((~(iIdentityHashCode9 | 130763572)) | 807407817 | (~(i913 | (-79694373)))) * 988);
                                int i915 = (i914 << 13) ^ i914;
                                int i916 = i915 ^ (i915 >>> 17);
                                ((int[]) objArr9[3])[0] = i916 ^ (i916 << 5);
                                i17 = 0;
                            } else {
                                new ArrayList().add((String) objArr8[2]);
                                int[] iArr7 = new int[i16];
                                int i1010 = i16 - 1;
                                iArr7[i1010] = 1;
                                Toast.makeText((Context) null, iArr7[((i16 * i1010) % 2) - 1], 1).show();
                                objArr9 = new Object[]{new int[]{i102}, new int[]{i103}, str20, new int[1]};
                                int i1011 = ((int[]) objArr8[3])[0];
                                int i1012 = ((int[]) objArr8[0])[0];
                                int i1013 = ((int[]) objArr8[1])[0];
                                String str28 = (String) objArr8[2];
                                int iIdentityHashCode10 = System.identityHashCode(this);
                                int i1014 = ~((-540297618) | iIdentityHashCode10);
                                int i1015 = ~iIdentityHashCode10;
                                int i1016 = i1011 + 1905271700 + ((i1014 | (~(187415827 | i1015))) * (-1808)) + (((~((-2099474) | iIdentityHashCode10)) | (~(i1015 | 725613971))) * 904) + (((~(iIdentityHashCode10 | (-187415828))) | 538198144 | (~(540297617 | i1015))) * 904);
                                int i1017 = (i1016 << 13) ^ i1016;
                                int i1018 = i1017 ^ (i1017 >>> 17);
                                i17 = 0;
                                ((int[]) objArr9[3])[0] = i1018 ^ (i1018 << 5);
                            }
                            Object[] objArr419 = objArr9;
                            objE11 = e.e(1249132601);
                            if (objE11 == null) {
                                int iIndexOf8 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i17);
                                int minimumFlingVelocity3 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18;
                                char mode7 = (char) (3186 - View.MeasureSpec.getMode(i17));
                                byte b220 = (byte) ($$b & 1);
                                byte b312 = (byte) (b220 - 1);
                                Object[] objArr420 = new Object[1];
                                o(b220, b312, (byte) (b312 - 1), objArr420);
                                objE11 = e.a(iIndexOf8, minimumFlingVelocity3, mode7, -334464736, false, (String) objArr420[0], null);
                            }
                            j5 = ((Field) objE11).getLong(null);
                            if (j5 != -1) {
                                i21 = g + 9;
                                i = i21 % 128;
                                if (i21 % 2 != 0) {
                                    Object[] objArr4110 = new Object[1];
                                    l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", 25 - ImageFormat.getBitsPerPixel(0), objArr4110);
                                    Class<?> cls15 = Class.forName(((String) objArr4110[0]).intern());
                                    Object[] objArr4111 = new Object[1];
                                    l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18, objArr4111);
                                    applicationContext2 = (Context) cls15.getMethod(((String) objArr4111[0]).intern(), null).invoke(null, null);
                                    if (applicationContext2 != null) {
                                        if (applicationContext2 instanceof ContextWrapper) {
                                            applicationContext2 = applicationContext2.getApplicationContext();
                                        } else {
                                            applicationContext2 = applicationContext2.getApplicationContext();
                                        }
                                    }
                                    Object[] objArr4112 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1828452449};
                                    byte[] bArr7 = $$d;
                                    Object[] objArr510 = new Object[1];
                                    p((byte) 79, bArr7[c10], (byte) (-bArr7[18]), objArr510);
                                    Class<?> cls16 = Class.forName((String) objArr510[0]);
                                    byte b313 = (byte) ($$e | 26);
                                    byte b314 = bArr7[c5];
                                    Object[] objArr511 = new Object[1];
                                    p(b313, b314, (byte) (b314 | 43), objArr511);
                                    String str29 = (String) objArr511[0];
                                    Object[] objArr512 = new Object[1];
                                    q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr512);
                                    objArr10 = (Object[]) cls16.getMethod(str29, Class.forName((String) objArr512[0]), cls, cls).invoke(null, objArr4112);
                                    if (applicationContext2 != null) {
                                        objE12 = e.e(1251903164);
                                        if (objE12 == null) {
                                            int i1110 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                                            int doubleTapTimeout3 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18;
                                            char cIndexOf5 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                            byte length7 = (byte) $$a.length;
                                            byte b315 = (byte) (length7 - 4);
                                            Object[] objArr513 = new Object[1];
                                            o(length7, b315, (byte) (b315 - 1), objArr513);
                                            objE12 = e.a(i1110, doubleTapTimeout3, cIndexOf5, -319111259, false, (String) objArr513[0], null);
                                        }
                                        ((Field) objE12).set(null, objArr10);
                                        Long lValueOf10 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                        objE13 = e.e(1249132601);
                                        if (objE13 == null) {
                                            int maximumDrawingCacheSize3 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                            int i1111 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1)) + 18;
                                            char c112 = (char) (3186 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                                            byte b316 = (byte) ($$b & 1);
                                            byte b317 = (byte) (b316 - 1);
                                            Object[] objArr514 = new Object[1];
                                            o(b316, b317, (byte) (b317 - 1), objArr514);
                                            objE13 = e.a(maximumDrawingCacheSize3, i1111, c112, -334464736, false, (String) objArr514[0], null);
                                        }
                                        ((Field) objE13).set(null, lValueOf10);
                                    }
                                    objArr11 = objArr10;
                                } else {
                                    Object[] objArr4113 = new Object[1];
                                    l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", 25 - ImageFormat.getBitsPerPixel(0), objArr4113);
                                    Class<?> cls17 = Class.forName(((String) objArr4113[0]).intern());
                                    Object[] objArr4114 = new Object[1];
                                    l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18, objArr4114);
                                    applicationContext2 = (Context) cls17.getMethod(((String) objArr4114[0]).intern(), null).invoke(null, null);
                                    if (applicationContext2 != null) {
                                        if (applicationContext2 instanceof ContextWrapper) {
                                            applicationContext2 = applicationContext2.getApplicationContext();
                                        } else {
                                            applicationContext2 = applicationContext2.getApplicationContext();
                                        }
                                    }
                                    Object[] objArr4115 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1828452449};
                                    byte[] bArr8 = $$d;
                                    Object[] objArr515 = new Object[1];
                                    p((byte) 79, bArr8[c10], (byte) (-bArr8[18]), objArr515);
                                    Class<?> cls18 = Class.forName((String) objArr515[0]);
                                    byte b318 = (byte) ($$e | 26);
                                    byte b319 = bArr8[c5];
                                    Object[] objArr516 = new Object[1];
                                    p(b318, b319, (byte) (b319 | 43), objArr516);
                                    String str210 = (String) objArr516[0];
                                    Object[] objArr517 = new Object[1];
                                    q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr517);
                                    objArr10 = (Object[]) cls18.getMethod(str210, Class.forName((String) objArr517[0]), cls, cls).invoke(null, objArr4115);
                                    if (applicationContext2 != null) {
                                        objE12 = e.e(1251903164);
                                        if (objE12 == null) {
                                            int i1112 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                                            int doubleTapTimeout4 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18;
                                            char cIndexOf6 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                            byte length8 = (byte) $$a.length;
                                            byte b3110 = (byte) (length8 - 4);
                                            Object[] objArr518 = new Object[1];
                                            o(length8, b3110, (byte) (b3110 - 1), objArr518);
                                            objE12 = e.a(i1112, doubleTapTimeout4, cIndexOf6, -319111259, false, (String) objArr518[0], null);
                                        }
                                        ((Field) objE12).set(null, objArr10);
                                        Long lValueOf11 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                        objE13 = e.e(1249132601);
                                        if (objE13 == null) {
                                            int maximumDrawingCacheSize4 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                            int i1113 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1)) + 18;
                                            char c113 = (char) (3186 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                                            byte b3111 = (byte) ($$b & 1);
                                            byte b3112 = (byte) (b3111 - 1);
                                            Object[] objArr519 = new Object[1];
                                            o(b3111, b3112, (byte) (b3112 - 1), objArr519);
                                            objE13 = e.a(maximumDrawingCacheSize4, i1113, c113, -334464736, false, (String) objArr519[0], null);
                                        }
                                        ((Field) objE13).set(null, lValueOf11);
                                    }
                                    objArr11 = objArr10;
                                }
                            } else {
                                Object[] objArr4116 = new Object[1];
                                l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", 25 - ImageFormat.getBitsPerPixel(0), objArr4116);
                                Class<?> cls19 = Class.forName(((String) objArr4116[0]).intern());
                                Object[] objArr4117 = new Object[1];
                                l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18, objArr4117);
                                applicationContext2 = (Context) cls19.getMethod(((String) objArr4117[0]).intern(), null).invoke(null, null);
                                if (applicationContext2 != null) {
                                    if (applicationContext2 instanceof ContextWrapper) {
                                        applicationContext2 = applicationContext2.getApplicationContext();
                                    } else {
                                        applicationContext2 = applicationContext2.getApplicationContext();
                                    }
                                }
                                Object[] objArr4118 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1828452449};
                                byte[] bArr9 = $$d;
                                Object[] objArr5110 = new Object[1];
                                p((byte) 79, bArr9[c10], (byte) (-bArr9[18]), objArr5110);
                                Class<?> cls110 = Class.forName((String) objArr5110[0]);
                                byte b3113 = (byte) ($$e | 26);
                                byte b3114 = bArr9[c5];
                                Object[] objArr5111 = new Object[1];
                                p(b3113, b3114, (byte) (b3114 | 43), objArr5111);
                                String str211 = (String) objArr5111[0];
                                Object[] objArr5112 = new Object[1];
                                q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr5112);
                                objArr10 = (Object[]) cls110.getMethod(str211, Class.forName((String) objArr5112[0]), cls, cls).invoke(null, objArr4118);
                                if (applicationContext2 != null) {
                                    objE12 = e.e(1251903164);
                                    if (objE12 == null) {
                                        int i1114 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                                        int doubleTapTimeout5 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18;
                                        char cIndexOf7 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                        byte length9 = (byte) $$a.length;
                                        byte b3115 = (byte) (length9 - 4);
                                        Object[] objArr5113 = new Object[1];
                                        o(length9, b3115, (byte) (b3115 - 1), objArr5113);
                                        objE12 = e.a(i1114, doubleTapTimeout5, cIndexOf7, -319111259, false, (String) objArr5113[0], null);
                                    }
                                    ((Field) objE12).set(null, objArr10);
                                    Long lValueOf12 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE13 = e.e(1249132601);
                                    if (objE13 == null) {
                                        int maximumDrawingCacheSize5 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                        int i1115 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1)) + 18;
                                        char c114 = (char) (3186 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                                        byte b3116 = (byte) ($$b & 1);
                                        byte b3117 = (byte) (b3116 - 1);
                                        Object[] objArr5114 = new Object[1];
                                        o(b3116, b3117, (byte) (b3117 - 1), objArr5114);
                                        objE13 = e.a(maximumDrawingCacheSize5, i1115, c114, -334464736, false, (String) objArr5114[0], null);
                                    }
                                    ((Field) objE13).set(null, lValueOf12);
                                }
                                objArr11 = objArr10;
                            }
                            i18 = ((int[]) objArr11[1])[0];
                            i19 = ((int[]) objArr11[0])[0];
                            if (i19 == i18) {
                                objArr12 = new Object[]{new int[]{i120}, new int[]{i121}, str24, new int[1]};
                                int i1116 = ((int[]) objArr11[3])[0];
                                int i1210 = ((int[]) objArr11[0])[0];
                                int i1211 = ((int[]) objArr11[1])[0];
                                String str212 = (String) objArr11[2];
                                int i1212 = ~((~System.identityHashCode(this)) | 784561045);
                                int i1213 = i1116 + ((37970064 | i1212) * (-374)) + 1991462838 + ((i1212 | 746590981) * 374);
                                int i1214 = (i1213 << 13) ^ i1213;
                                int i1215 = i1214 ^ (i1214 >>> 17);
                                ((int[]) objArr12[3])[0] = i1215 ^ (i1215 << 5);
                                c11 = 0;
                            } else {
                                int[] iArr8 = new int[i19];
                                int i1216 = i19 - 1;
                                iArr8[i1216] = 1;
                                Toast.makeText((Context) null, iArr8[((i19 * i1216) % 2) - 1], 1).show();
                                objArr12 = new Object[]{new int[]{i128}, new int[]{i129}, str25, new int[1]};
                                int i1217 = ((int[]) objArr11[3])[0];
                                int i1218 = ((int[]) objArr11[0])[0];
                                int i1219 = ((int[]) objArr11[1])[0];
                                String str213 = (String) objArr11[2];
                                int iIdentityHashCode11 = System.identityHashCode(this);
                                int i1310 = i1217 + (-802702600) + (((~((-543505030) | iIdentityHashCode11)) | (-184208416)) * (-964)) + (((~((~iIdentityHashCode11) | (-543505030))) | 537211520) * (-964));
                                int i1311 = (i1310 << 13) ^ i1310;
                                int i1312 = i1311 ^ (i1311 >>> 17);
                                c11 = 0;
                                ((int[]) objArr12[3])[0] = i1312 ^ (i1312 << 5);
                            }
                            Object[] objArr610 = objArr12;
                            Intrinsics.checkNotNullParameter(publicKey, ResidentOffersDataFactory.EMPTY_STRING);
                            Object[] objArr611 = new Object[1];
                            l("絿币ዚ\ue312毒⬌\ue941땶쁎舂\ue941땶", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 12, objArr611);
                            String strIntern9 = ((String) objArr611[c11]).intern();
                            Object[] objArr612 = new Object[1];
                            l("ữ⡟곯휂싩㚊혳躾ꌔⰹ뫀痱ဋᲈ陶\ud8c0쀤ꠁ閾\u0bff瘧弑䭡↻恝╃쨓弄ῤﾖ旈\uf6ba㽙峟뎀ꬔ噀Ⰷ", 38 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr612);
                            String strConcat5 = strIntern9.concat(((String) objArr612[c11]).intern());
                            int i1313 = ((int[]) objArr7[3])[c11];
                            int i1314 = i1313 * i1313;
                            int i1315 = -(341470784 * i1313);
                            int i1316 = ((i1314 | i1315) << 1) - (i1314 ^ i1315);
                            int i1317 = -(i1313 * (-397460496));
                            int i1318 = (i1316 & i1317) + (i1317 | i1316);
                            int i1319 = (i1318 ^ 690025024) + ((690025024 & i1318) << 1);
                            int i1410 = (i1319 - (~((((i1319 >> 18) - 32767) / 16384) + 1))) - 1;
                            int i1411 = i1319 >> 20;
                            int i1412 = (((i1411 | (-8191)) << 1) - (i1411 ^ (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                            int i1413 = (-(i1410 ^ ((i1412 & 1) + (i1412 | 1)))) + 5;
                            int i1414 = ((i1413 >> 24) - 511) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                            int i1415 = (i1414 ^ 1) + ((i1414 & 1) << 1);
                            Cipher cipher2 = Cipher.getInstance(strConcat5.substring(111600 / ((i1413 & (-((i1415 & 1) + (i1415 | 1)))) * 1860)));
                            Object[] objArr613 = new Object[1];
                            l("쉝镈絿币얫න䳼\udb05", 7 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr613);
                            String strIntern10 = ((String) objArr613[0]).intern();
                            Object[] objArr614 = new Object[1];
                            l("떏\uedeb\udaef\ue921㝂ჱ慶\uf32e", View.MeasureSpec.getSize(0) + 7, objArr614);
                            String strConcat6 = strIntern10.concat(((String) objArr614[0]).intern());
                            int i1416 = ((int[]) objArr5[9])[0];
                            int i1417 = i1416 * i1416;
                            int i1418 = -(393456416 * i1416);
                            int i1419 = ((i1417 | i1418) << 1) - (i1417 ^ i1418);
                            int i1510 = -(i1416 * (-1905175960));
                            int i1511 = (((i1419 | i1510) << 1) - (i1510 ^ i1419)) - (-2035648016);
                            int i1512 = i1511 >> 26;
                            int i1513 = (((i1512 ^ SignalFilter.MIN_RSSI) + ((i1512 & SignalFilter.MIN_RSSI) << 1)) / 64) + 1;
                            int i1514 = -((((i1511 | i1513) << 1) - (i1513 ^ i1511)) ^ ((((i1511 >> 19) - 16383) / 8192) + 1));
                            int i1515 = (i1514 ^ 7) + ((i1514 & 7) << 1);
                            int i1516 = i1515 >> 27;
                            int i1517 = ((i1516 ^ (-63)) + ((i1516 & (-63)) << 1)) / 32;
                            String strSubstring3 = strConcat6.substring(38192 / (((-(((i1517 & 1) + (i1517 | 1)) + 1)) & i1515) * 682));
                            Object[] objArr615 = new Object[1];
                            l("䁧羽떤㬹풦ⱔﾷؐ籉\ue5d6庙ች", 12 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr615);
                            String strIntern11 = ((String) objArr615[0]).intern();
                            Object[] objArr616 = new Object[1];
                            k(new int[]{1629105725, 468800284}, (Process.myTid() >> 22) + 4, objArr616);
                            String strConcat7 = strIntern11.concat(((String) objArr616[0]).intern());
                            int i1518 = ((int[]) objArr2[2])[0];
                            int i1519 = i1518 * i1518;
                            int i1610 = -(1031498014 * i1518);
                            int i1611 = (i1519 & i1610) + (i1519 | i1610);
                            int i1612 = -(i1518 * (-403931556));
                            int i1613 = ((i1611 | i1612) << 1) - (i1612 ^ i1611);
                            int i1614 = ((i1613 | 1449023881) << 1) - (1449023881 ^ i1613);
                            int i1615 = i1614 >> 21;
                            int i1616 = ((i1615 ^ (-4095)) + ((i1615 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED;
                            int i1617 = (i1616 & 1) + (i1616 | 1);
                            int i1618 = -(((((i1614 >> 24) - 511) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) + 1) ^ ((i1614 ^ i1617) + ((i1617 & i1614) << 1)));
                            int i1619 = ((i1618 | 4) << 1) - (i1618 ^ 4);
                            int i1710 = (((i1619 >> 26) + SignalFilter.MIN_RSSI) / 64) + 1;
                            String strSubstring4 = strConcat7.substring(66624 / ((i1619 & (-((i1710 & 1) + (i1710 | 1)))) * 1388));
                            Object[] objArr617 = new Object[1];
                            l("떏\uedeb\udaef\ue921㝂ჱ慶\uf32e", 6 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr617);
                            cipher2.init(1, publicKey, new OAEPParameterSpec(strSubstring3, strSubstring4, new MGF1ParameterSpec(((String) objArr617[0]).intern()), PSource.PSpecified.DEFAULT));
                            String strEncodeToString2 = Base64.encodeToString(bArr, 2);
                            Intrinsics.checkNotNullExpressionValue(strEncodeToString2, ResidentOffersDataFactory.EMPTY_STRING);
                            byte[] bytes2 = strEncodeToString2.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes2, ResidentOffersDataFactory.EMPTY_STRING);
                            hex = HexUtils.toHex(cipher2.doFinal(bytes2));
                            Object[] objArr618 = new Object[1];
                            l("౨黜풦ⱔ鏄ꤳ\ue500撢풦ⱔ庙ች", 12 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr618);
                            String strIntern12 = ((String) objArr618[0]).intern();
                            int[] iArr9 = new int[i11];
                            // fill-array-data instruction
                            iArr9[0] = -862544307;
                            iArr9[1] = 1373444270;
                            iArr9[2] = -445489418;
                            iArr9[3] = -1356875217;
                            iArr9[4] = 1980912410;
                            iArr9[5] = 680206097;
                            iArr9[6] = 1980912410;
                            iArr9[7] = 680206097;
                            iArr9[8] = 1228932375;
                            iArr9[9] = -1782067848;
                            iArr9[10] = -1971765870;
                            iArr9[11] = 180823384;
                            iArr9[12] = 231222909;
                            iArr9[13] = -1207243624;
                            iArr9[14] = 1980912410;
                            iArr9[15] = 680206097;
                            iArr9[16] = 1980912410;
                            iArr9[17] = 680206097;
                            iArr9[18] = -1677388011;
                            iArr9[19] = 1130286233;
                            iArr9[20] = 856867710;
                            iArr9[21] = 1745891698;
                            iArr9[22] = 1980912410;
                            iArr9[23] = 680206097;
                            iArr9[24] = -1145204464;
                            iArr9[25] = -600811247;
                            Object[] objArr619 = new Object[1];
                            k(iArr9, 50 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr619);
                            String strConcat8 = strIntern12.concat(((String) objArr619[0]).intern());
                            int i1711 = ((int[]) objArr419[3])[0];
                            int i1712 = i1711 * i1711;
                            int i1713 = -(902732634 * i1711);
                            int i1714 = (i1712 ^ i1713) + ((i1712 & i1713) << 1);
                            int i1715 = -(i1711 * (-1493028972));
                            int i1716 = ((i1714 | i1715) << 1) - (i1715 ^ i1714);
                            int i1717 = ((i1716 | (-588833455)) << 1) - (i1716 ^ (-588833455));
                            int i1718 = i1717 >> 20;
                            int i1719 = (((i1718 & (-8191)) + (i1718 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) + 1;
                            int i1810 = (i1717 & i1719) + (i1719 | i1717);
                            int i1811 = i1717 >> 21;
                            int i1812 = ((i1811 & (-4095)) + (i1811 | (-4095))) / RecyclerView.n.FLAG_MOVED;
                            int i1813 = -(i1810 ^ (((i1812 | 1) << 1) - (i1812 ^ 1)));
                            int i1814 = (i1813 & 6) + (i1813 | 6);
                            int i1815 = i1814 >> 28;
                            int i1816 = ((i1815 & (-31)) + (i1815 | (-31))) / 16;
                            int i1817 = (i1816 ^ 1) + ((i1816 & 1) << 1);
                            int i1818 = 4486104 / (((-((i1817 ^ 1) + ((i1817 & 1) << 1))) & i1814) * 1806);
                            int i1819 = ((int[]) objArr610[3])[0];
                            int i1910 = i1819 * i1819;
                            int i1911 = -(861628301 * i1819);
                            int i1912 = ((((i1910 | i1911) << 1) - (i1910 ^ i1911)) - (~(-(i1819 * (-128643461))))) - (-1281021967);
                            int i1913 = i1912 >> 18;
                            int i1914 = ((i1913 ^ (-32767)) + ((i1913 & (-32767)) << 1)) / 16384;
                            int i1915 = (i1914 & 1) + (i1914 | 1);
                            int i1916 = (i1912 & i1915) + (i1915 | i1912);
                            int i1917 = ((i1912 >> 17) - 65535) / 32768;
                            int i1918 = -(i1916 ^ ((i1917 & 1) + (i1917 | 1)));
                            int i1919 = ((i1918 | 3) << 1) - (i1918 ^ 3);
                            int i203 = i1919 >> 25;
                            int i204 = ((i203 & (-255)) + (i203 | (-255))) / 128;
                            Intrinsics.checkNotNullExpressionValue(hex, strConcat8.substring(i1818 + ((-1251828) / (((-(((i204 & 1) + (i204 | 1)) + 1)) & i1919) * 1038))));
                            i20 = g + 101;
                            i = i20 % 128;
                            if (i20 % 2 == 0) {
                                return hex;
                            }
                            throw null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add((String) objArr3[5]);
                        arrayList2.add((String) objArr3[3]);
                        arrayList2.add((String) objArr3[c4]);
                        arrayList2.add((String) objArr3[1]);
                        arrayList2.add((String) objArr3[0]);
                        arrayList2.add((String) objArr3[c3]);
                        arrayList2.add((String) objArr3[2]);
                        throw null;
                    }
                    i2 = 2;
                    if (j2 != -1) {
                        c2 = '\b';
                        if (j2 + 1939 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                            objE14 = e.e(-981902672);
                            if (objE14 == null) {
                                int i410 = 1218 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                                int iCombineMeasuredStates2 = View.combineMeasuredStates(0, 0) + 19;
                                char bitsPerPixel6 = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                                byte length10 = (byte) $$a.length;
                                c3 = 6;
                                byte b120 = (byte) (length10 - 4);
                                c4 = 7;
                                i10 = 4;
                                Object[] objArr217 = new Object[1];
                                o(length10, b120, (byte) (b120 - 1), objArr217);
                                objE14 = e.a(i410, iCombineMeasuredStates2, bitsPerPixel6, 1662870441, false, (String) objArr217[0], null);
                            } else {
                                c3 = 6;
                                c4 = 7;
                                i10 = 4;
                            }
                            Object[] objArr218 = (Object[]) ((Field) objE14).get(null);
                            Object[] objArr219 = new Object[10];
                            objArr219[i10] = new int[]{i45};
                            objArr219[8] = new int[]{i46};
                            objArr219[9] = new int[1];
                            int i411 = ((int[]) objArr218[i10])[0];
                            int i412 = ((int[]) objArr218[8])[0];
                            String str30 = (String) objArr218[5];
                            String str31 = (String) objArr218[3];
                            String str32 = (String) objArr218[c4];
                            String str33 = (String) objArr218[1];
                            String str34 = (String) objArr218[0];
                            String str35 = (String) objArr218[c3];
                            String str36 = (String) objArr218[2];
                            objArr219[5] = str30;
                            objArr219[3] = str31;
                            objArr219[c4] = str32;
                            objArr219[1] = str33;
                            objArr219[0] = str34;
                            objArr219[c3] = str35;
                            objArr219[2] = str36;
                            int i413 = ~System.identityHashCode(this);
                            int i414 = (((~((-719583535) | i413)) | 86276) * (-241)) + 677159926 + (((~(i413 | (-719497259))) | 268699216) * 241) + 954572824;
                            int i415 = (i414 << 13) ^ i414;
                            int i519 = i415 ^ (i415 >>> 17);
                            ((int[]) objArr219[9])[0] = i519 ^ (i519 << 5);
                            objArr3 = objArr219;
                            objArr2 = objArr2;
                        }
                        if (((int[]) objArr3[i10])[0] == ((int[]) objArr3[c2])[0]) {
                            g = (i + 65) % 128;
                            objArr4 = new Object[10];
                            objArr4[i10] = new int[]{i511};
                            objArr4[c2] = new int[]{i512};
                            objArr4[9] = new int[1];
                            int i5110 = ((int[]) objArr3[9])[0];
                            int i5111 = ((int[]) objArr3[i10])[0];
                            int i5112 = ((int[]) objArr3[c2])[0];
                            String str214 = (String) objArr3[5];
                            String str215 = (String) objArr3[3];
                            String str1110 = (String) objArr3[c4];
                            String str1111 = (String) objArr3[1];
                            String str1112 = (String) objArr3[0];
                            String str1113 = (String) objArr3[c3];
                            String str1114 = (String) objArr3[2];
                            objArr4[5] = str214;
                            objArr4[3] = str215;
                            objArr4[c4] = str1110;
                            objArr4[1] = str1111;
                            objArr4[0] = str1112;
                            objArr4[c3] = str1113;
                            objArr4[2] = str1114;
                            int iIdentityHashCode12 = System.identityHashCode(this);
                            int i5113 = ~((-381611517) | iIdentityHashCode12);
                            int i5114 = (-467299062) + ((311725432 | i5113) * (-280)) + ((i5113 | (~((-606757511) | iIdentityHashCode12))) * 140);
                            int i5115 = ~((-69886085) | iIdentityHashCode12);
                            int i5116 = ~iIdentityHashCode12;
                            int i5117 = i5110 + i5114 + (((~(i5116 | (-536871427))) | i5115 | (~((-311725433) | i5116))) * 140);
                            int i5118 = (i5117 << 13) ^ i5117;
                            int i613 = i5118 ^ (i5118 >>> 17);
                            ((int[]) objArr4[9])[0] = i613 ^ (i613 << 5);
                            objE5 = e.e(1248209080);
                            if (objE5 == null) {
                                int i614 = 1106 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                                int i615 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 18;
                                char cResolveSizeAndState3 = (char) (3186 - View.resolveSizeAndState(0, 0, 0));
                                byte b1110 = (byte) 0;
                                byte b1111 = b1110;
                                Object[] objArr2110 = new Object[1];
                                o(b1110, b1111, (byte) (b1111 - 1), objArr2110);
                                objE5 = e.a(i614, i615, cResolveSizeAndState3, -335408735, false, (String) objArr2110[0], null);
                            }
                            j3 = ((Field) objE5).getLong(null);
                            if (j3 == -1) {
                                c5 = 'u';
                                i11 = 26;
                                Object[] objArr2111 = new Object[1];
                                l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 27, objArr2111);
                                Class<?> cls111 = Class.forName(((String) objArr2111[0]).intern());
                                Object[] objArr2112 = new Object[1];
                                l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", (ViewConfiguration.getScrollFriction() > r3 ? 1 : (ViewConfiguration.getScrollFriction() == r3 ? 0 : -1)) + 17, objArr2112);
                                applicationContext = (Context) cls111.getMethod(((String) objArr2112[0]).intern(), null).invoke(null, null);
                                if (applicationContext != null) {
                                    if (applicationContext instanceof ContextWrapper) {
                                        applicationContext = applicationContext.getApplicationContext();
                                    } else {
                                        applicationContext = applicationContext.getApplicationContext();
                                    }
                                }
                                Object[] objArr2113 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, -785096215};
                                Object[] objArr3110 = new Object[1];
                                k(new int[]{-1647088225, 936438702, -1810670084, -67749899, -346915624, 1559089720, 1422509599, 699305639, -2030613951, -1049600898, 2093260691, 1318499247, 1730345961, -29247242, -1767585753, 1303733291, 1315469977, -1268269182, -915898431, -1341390877, -1144505448, -567498473}, ((Process.getThreadPriority(0) + 20) >> 6) + 44, objArr3110);
                                Class<?> cls112 = Class.forName(((String) objArr3110[0]).intern());
                                byte b1112 = (byte) ($$e | 26);
                                byte b1113 = $$d[117];
                                objArr5 = objArr4;
                                Object[] objArr3111 = new Object[1];
                                p(b1112, b1113, (byte) (b1113 | 43), objArr3111);
                                String str1115 = (String) objArr3111[0];
                                context = applicationContext;
                                Object[] objArr3112 = new Object[1];
                                q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr3112);
                                objArr6 = (Object[]) cls112.getMethod(str1115, Class.forName((String) objArr3112[0]), cls, cls, cls).invoke(null, objArr2113);
                                if (context != null) {
                                    objE6 = e.e(1250979643);
                                    if (objE6 == null) {
                                        int iKeyCodeFromString4 = 1105 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                        int capsMode4 = 18 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                        char c115 = (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 3186);
                                        byte b1114 = (byte) (-$$a[3]);
                                        byte b1115 = (byte) (b1114 - 3);
                                        Object[] objArr3113 = new Object[1];
                                        o(b1114, b1115, (byte) (b1115 - 1), objArr3113);
                                        objE6 = e.a(iKeyCodeFromString4, capsMode4, c115, -319531486, false, (String) objArr3113[0], null);
                                    }
                                    ((Field) objE6).set(null, objArr6);
                                    Long lValueOf13 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE7 = e.e(1248209080);
                                    if (objE7 == null) {
                                        int i7110 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1104;
                                        int bitsPerPixel7 = 17 - ImageFormat.getBitsPerPixel(0);
                                        char cKeyCodeFromString4 = (char) (3186 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                                        byte b2114 = (byte) 0;
                                        byte b2115 = b2114;
                                        Object[] objArr3114 = new Object[1];
                                        o(b2114, b2115, (byte) (b2115 - 1), objArr3114);
                                        objE7 = e.a(i7110, bitsPerPixel7, cKeyCodeFromString4, -335408735, false, (String) objArr3114[0], null);
                                    }
                                    ((Field) objE7).set(null, lValueOf13);
                                }
                            } else {
                                c5 = 'u';
                                i11 = 26;
                                Object[] objArr2114 = new Object[1];
                                l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 27, objArr2114);
                                Class<?> cls113 = Class.forName(((String) objArr2114[0]).intern());
                                Object[] objArr2115 = new Object[1];
                                l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", (ViewConfiguration.getScrollFriction() > r3 ? 1 : (ViewConfiguration.getScrollFriction() == r3 ? 0 : -1)) + 17, objArr2115);
                                applicationContext = (Context) cls113.getMethod(((String) objArr2115[0]).intern(), null).invoke(null, null);
                                if (applicationContext != null) {
                                    if (applicationContext instanceof ContextWrapper) {
                                        applicationContext = applicationContext.getApplicationContext();
                                    } else {
                                        applicationContext = applicationContext.getApplicationContext();
                                    }
                                }
                                Object[] objArr2116 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, -785096215};
                                Object[] objArr3115 = new Object[1];
                                k(new int[]{-1647088225, 936438702, -1810670084, -67749899, -346915624, 1559089720, 1422509599, 699305639, -2030613951, -1049600898, 2093260691, 1318499247, 1730345961, -29247242, -1767585753, 1303733291, 1315469977, -1268269182, -915898431, -1341390877, -1144505448, -567498473}, ((Process.getThreadPriority(0) + 20) >> 6) + 44, objArr3115);
                                Class<?> cls114 = Class.forName(((String) objArr3115[0]).intern());
                                byte b1116 = (byte) ($$e | 26);
                                byte b1117 = $$d[117];
                                objArr5 = objArr4;
                                Object[] objArr3116 = new Object[1];
                                p(b1116, b1117, (byte) (b1117 | 43), objArr3116);
                                String str1116 = (String) objArr3116[0];
                                context = applicationContext;
                                Object[] objArr3117 = new Object[1];
                                q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr3117);
                                objArr6 = (Object[]) cls114.getMethod(str1116, Class.forName((String) objArr3117[0]), cls, cls, cls).invoke(null, objArr2116);
                                if (context != null) {
                                    objE6 = e.e(1250979643);
                                    if (objE6 == null) {
                                        int iKeyCodeFromString5 = 1105 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                        int capsMode5 = 18 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                        char c116 = (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 3186);
                                        byte b1118 = (byte) (-$$a[3]);
                                        byte b1119 = (byte) (b1118 - 3);
                                        Object[] objArr3118 = new Object[1];
                                        o(b1118, b1119, (byte) (b1119 - 1), objArr3118);
                                        objE6 = e.a(iKeyCodeFromString5, capsMode5, c116, -319531486, false, (String) objArr3118[0], null);
                                    }
                                    ((Field) objE6).set(null, objArr6);
                                    Long lValueOf14 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE7 = e.e(1248209080);
                                    if (objE7 == null) {
                                        int i7111 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1104;
                                        int bitsPerPixel8 = 17 - ImageFormat.getBitsPerPixel(0);
                                        char cKeyCodeFromString5 = (char) (3186 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                                        byte b2116 = (byte) 0;
                                        byte b2117 = b2116;
                                        Object[] objArr3119 = new Object[1];
                                        o(b2116, b2117, (byte) (b2117 - 1), objArr3119);
                                        objE7 = e.a(i7111, bitsPerPixel8, cKeyCodeFromString5, -335408735, false, (String) objArr3119[0], null);
                                    }
                                    ((Field) objE7).set(null, lValueOf14);
                                }
                            }
                            i12 = ((int[]) objArr6[1])[0];
                            i13 = ((int[]) objArr6[0])[0];
                            if (i13 == i12) {
                                objArr7 = new Object[]{new int[]{i713}, new int[]{i714}, str117, new int[1]};
                                int i7112 = ((int[]) objArr6[3])[0];
                                int i7113 = ((int[]) objArr6[0])[0];
                                int i7114 = ((int[]) objArr6[1])[0];
                                String str1117 = (String) objArr6[2];
                                int i7115 = ~System.identityHashCode(this);
                                int i7116 = i7112 + (-1025782908) + (((~(i7115 | 104073569)) | (-658505060)) * (-160)) + (((~(i7115 | (-623639876))) | 104073569) * 160);
                                int i7117 = (i7116 << 13) ^ i7116;
                                int i7118 = i7117 ^ (i7117 >>> 17);
                                ((int[]) objArr7[3])[0] = i7118 ^ (i7118 << 5);
                                g = (i + 93) % 128;
                                i14 = 0;
                            } else {
                                Toast.makeText((Context) null, i13 / (((i13 - 1) * i13) % 2), 0).show();
                                objArr7 = new Object[]{new int[]{i720}, new int[]{i810}, str118, new int[1]};
                                int i7119 = ((int[]) objArr6[3])[0];
                                int i721 = ((int[]) objArr6[0])[0];
                                int i815 = ((int[]) objArr6[1])[0];
                                String str1118 = (String) objArr6[2];
                                int iIdentityHashCode13 = System.identityHashCode(this);
                                int i816 = ~iIdentityHashCode13;
                                int i817 = i7119 + 1950594781 + (((~((-807405606) | i816)) | (~((-18453579) | iIdentityHashCode13)) | (~(905551343 | iIdentityHashCode13))) * 765) + ((807405605 | (~((-825859184) | i816))) * 1530) + (((~(iIdentityHashCode13 | (-825859184))) | (~(i816 | 905551343))) * 765);
                                int i818 = (i817 << 13) ^ i817;
                                int i819 = i818 ^ (i818 >>> 17);
                                i14 = 0;
                                ((int[]) objArr7[3])[0] = i819 ^ (i819 << 5);
                            }
                            objE8 = e.e(1250056122);
                            if (objE8 == null) {
                                int tapTimeout5 = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                                int iArgb3 = Color.argb(i14, i14, i14, i14) + 18;
                                char cArgb3 = (char) (Color.argb(i14, i14, i14, i14) + 3186);
                                byte b2118 = (byte) ($$b & 2);
                                byte b2119 = (byte) (b2118 - 2);
                                Object[] objArr325 = new Object[1];
                                o(b2118, b2119, (byte) (b2119 - 1), objArr325);
                                objE8 = e.a(tapTimeout5, iArgb3, cArgb3, -320442717, false, (String) objArr325[0], null);
                            }
                            j4 = ((Field) objE8).getLong(null);
                            if (j4 == -1) {
                                c10 = 24;
                                Object[] objArr326 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1631490284};
                                byte b21110 = (byte) ($$e | 26);
                                byte[] bArr10 = $$d;
                                Object[] objArr327 = new Object[1];
                                p(b21110, bArr10[24], bArr10[c5], objArr327);
                                Class<?> cls115 = Class.forName((String) objArr327[0]);
                                Object[] objArr4119 = new Object[1];
                                p((byte) 79, (byte) (-bArr10[9]), (byte) 43, objArr4119);
                                objArr8 = (Object[]) cls115.getMethod((String) objArr4119[0], cls, cls).invoke(null, objArr326);
                                objE9 = e.e(1255597248);
                                if (objE9 == null) {
                                    int iIndexOf9 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1105;
                                    int iResolveSize4 = View.resolveSize(0, 0) + 18;
                                    char c117 = (char) (3186 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)));
                                    byte b21111 = (byte) 0;
                                    Object[] objArr4120 = new Object[1];
                                    o((byte) ($$b & 56), b21111, (byte) (b21111 - 1), objArr4120);
                                    objE9 = e.a(iIndexOf9, iResolveSize4, c117, -323822119, false, (String) objArr4120[0], null);
                                }
                                ((Field) objE9).set(null, objArr8);
                                Long lValueOf15 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE10 = e.e(1250056122);
                                if (objE10 == null) {
                                    int iNormalizeMetaState4 = KeyEvent.normalizeMetaState(0) + 1105;
                                    int mode8 = View.MeasureSpec.getMode(0) + 18;
                                    char packedPositionGroup4 = (char) (ExpandableListView.getPackedPositionGroup(0L) + 3186);
                                    byte b21112 = (byte) ($$b & 2);
                                    byte b21113 = (byte) (b21112 - 2);
                                    Object[] objArr4121 = new Object[1];
                                    o(b21112, b21113, (byte) (b21113 - 1), objArr4121);
                                    objE10 = e.a(iNormalizeMetaState4, mode8, packedPositionGroup4, -320442717, false, (String) objArr4121[0], null);
                                }
                                ((Field) objE10).set(null, lValueOf15);
                            } else {
                                c10 = 24;
                                Object[] objArr328 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1631490284};
                                byte b21114 = (byte) ($$e | 26);
                                byte[] bArr11 = $$d;
                                Object[] objArr329 = new Object[1];
                                p(b21114, bArr11[24], bArr11[c5], objArr329);
                                Class<?> cls116 = Class.forName((String) objArr329[0]);
                                Object[] objArr41110 = new Object[1];
                                p((byte) 79, (byte) (-bArr11[9]), (byte) 43, objArr41110);
                                objArr8 = (Object[]) cls116.getMethod((String) objArr41110[0], cls, cls).invoke(null, objArr328);
                                objE9 = e.e(1255597248);
                                if (objE9 == null) {
                                    int iIndexOf10 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1105;
                                    int iResolveSize5 = View.resolveSize(0, 0) + 18;
                                    char c118 = (char) (3186 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)));
                                    byte b21115 = (byte) 0;
                                    Object[] objArr4122 = new Object[1];
                                    o((byte) ($$b & 56), b21115, (byte) (b21115 - 1), objArr4122);
                                    objE9 = e.a(iIndexOf10, iResolveSize5, c118, -323822119, false, (String) objArr4122[0], null);
                                }
                                ((Field) objE9).set(null, objArr8);
                                Long lValueOf16 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE10 = e.e(1250056122);
                                if (objE10 == null) {
                                    int iNormalizeMetaState5 = KeyEvent.normalizeMetaState(0) + 1105;
                                    int mode9 = View.MeasureSpec.getMode(0) + 18;
                                    char packedPositionGroup5 = (char) (ExpandableListView.getPackedPositionGroup(0L) + 3186);
                                    byte b21116 = (byte) ($$b & 2);
                                    byte b21117 = (byte) (b21116 - 2);
                                    Object[] objArr4123 = new Object[1];
                                    o(b21116, b21117, (byte) (b21117 - 1), objArr4123);
                                    objE10 = e.a(iNormalizeMetaState5, mode9, packedPositionGroup5, -320442717, false, (String) objArr4123[0], null);
                                }
                                ((Field) objE10).set(null, lValueOf16);
                            }
                            i15 = ((int[]) objArr8[1])[0];
                            i16 = ((int[]) objArr8[0])[0];
                            if (i16 == i15) {
                                g = (i + 35) % 128;
                                objArr9 = new Object[]{new int[]{i911}, new int[]{i912}, str119, new int[1]};
                                int i917 = ((int[]) objArr8[3])[0];
                                int i918 = ((int[]) objArr8[0])[0];
                                int i919 = ((int[]) objArr8[1])[0];
                                String str1119 = (String) objArr8[2];
                                int iIdentityHashCode14 = System.identityHashCode(this);
                                int i9110 = ~iIdentityHashCode14;
                                int i9111 = i917 + ((((~(938171389 | i9110)) | (~((-79694373) | iIdentityHashCode14))) * 988) - 355523520) + (((~(iIdentityHashCode14 | 130763572)) | 807407817 | (~(i9110 | (-79694373)))) * 988);
                                int i9112 = (i9111 << 13) ^ i9111;
                                int i9113 = i9112 ^ (i9112 >>> 17);
                                ((int[]) objArr9[3])[0] = i9113 ^ (i9113 << 5);
                                i17 = 0;
                            } else {
                                new ArrayList().add((String) objArr8[2]);
                                int[] iArr10 = new int[i16];
                                int i1019 = i16 - 1;
                                iArr10[i1019] = 1;
                                Toast.makeText((Context) null, iArr10[((i16 * i1019) % 2) - 1], 1).show();
                                objArr9 = new Object[]{new int[]{i1012}, new int[]{i1013}, str28, new int[1]};
                                int i10110 = ((int[]) objArr8[3])[0];
                                int i10111 = ((int[]) objArr8[0])[0];
                                int i10112 = ((int[]) objArr8[1])[0];
                                String str216 = (String) objArr8[2];
                                int iIdentityHashCode15 = System.identityHashCode(this);
                                int i10113 = ~((-540297618) | iIdentityHashCode15);
                                int i10114 = ~iIdentityHashCode15;
                                int i10115 = i10110 + 1905271700 + ((i10113 | (~(187415827 | i10114))) * (-1808)) + (((~((-2099474) | iIdentityHashCode15)) | (~(i10114 | 725613971))) * 904) + (((~(iIdentityHashCode15 | (-187415828))) | 538198144 | (~(540297617 | i10114))) * 904);
                                int i10116 = (i10115 << 13) ^ i10115;
                                int i10117 = i10116 ^ (i10116 >>> 17);
                                i17 = 0;
                                ((int[]) objArr9[3])[0] = i10117 ^ (i10117 << 5);
                            }
                            Object[] objArr4124 = objArr9;
                            objE11 = e.e(1249132601);
                            if (objE11 == null) {
                                int iIndexOf11 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i17);
                                int minimumFlingVelocity4 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18;
                                char mode10 = (char) (3186 - View.MeasureSpec.getMode(i17));
                                byte b221 = (byte) ($$b & 1);
                                byte b3118 = (byte) (b221 - 1);
                                Object[] objArr421 = new Object[1];
                                o(b221, b3118, (byte) (b3118 - 1), objArr421);
                                objE11 = e.a(iIndexOf11, minimumFlingVelocity4, mode10, -334464736, false, (String) objArr421[0], null);
                            }
                            j5 = ((Field) objE11).getLong(null);
                            if (j5 != -1) {
                                i21 = g + 9;
                                i = i21 % 128;
                                if (i21 % 2 != 0) {
                                    Object[] objArr41111 = new Object[1];
                                    l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", 25 - ImageFormat.getBitsPerPixel(0), objArr41111);
                                    Class<?> cls117 = Class.forName(((String) objArr41111[0]).intern());
                                    Object[] objArr41112 = new Object[1];
                                    l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18, objArr41112);
                                    applicationContext2 = (Context) cls117.getMethod(((String) objArr41112[0]).intern(), null).invoke(null, null);
                                    if (applicationContext2 != null) {
                                        if (applicationContext2 instanceof ContextWrapper) {
                                            applicationContext2 = applicationContext2.getApplicationContext();
                                        } else {
                                            applicationContext2 = applicationContext2.getApplicationContext();
                                        }
                                    }
                                    Object[] objArr41113 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1828452449};
                                    byte[] bArr12 = $$d;
                                    Object[] objArr5115 = new Object[1];
                                    p((byte) 79, bArr12[c10], (byte) (-bArr12[18]), objArr5115);
                                    Class<?> cls118 = Class.forName((String) objArr5115[0]);
                                    byte b3119 = (byte) ($$e | 26);
                                    byte b31110 = bArr12[c5];
                                    Object[] objArr5116 = new Object[1];
                                    p(b3119, b31110, (byte) (b31110 | 43), objArr5116);
                                    String str217 = (String) objArr5116[0];
                                    Object[] objArr5117 = new Object[1];
                                    q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr5117);
                                    objArr10 = (Object[]) cls118.getMethod(str217, Class.forName((String) objArr5117[0]), cls, cls).invoke(null, objArr41113);
                                    if (applicationContext2 != null) {
                                        objE12 = e.e(1251903164);
                                        if (objE12 == null) {
                                            int i1117 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                                            int doubleTapTimeout6 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18;
                                            char cIndexOf8 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                            byte length11 = (byte) $$a.length;
                                            byte b31111 = (byte) (length11 - 4);
                                            Object[] objArr5118 = new Object[1];
                                            o(length11, b31111, (byte) (b31111 - 1), objArr5118);
                                            objE12 = e.a(i1117, doubleTapTimeout6, cIndexOf8, -319111259, false, (String) objArr5118[0], null);
                                        }
                                        ((Field) objE12).set(null, objArr10);
                                        Long lValueOf17 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                        objE13 = e.e(1249132601);
                                        if (objE13 == null) {
                                            int maximumDrawingCacheSize6 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                            int i1118 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1)) + 18;
                                            char c119 = (char) (3186 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                                            byte b31112 = (byte) ($$b & 1);
                                            byte b31113 = (byte) (b31112 - 1);
                                            Object[] objArr5119 = new Object[1];
                                            o(b31112, b31113, (byte) (b31113 - 1), objArr5119);
                                            objE13 = e.a(maximumDrawingCacheSize6, i1118, c119, -334464736, false, (String) objArr5119[0], null);
                                        }
                                        ((Field) objE13).set(null, lValueOf17);
                                    }
                                    objArr11 = objArr10;
                                } else {
                                    Object[] objArr41114 = new Object[1];
                                    l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", 25 - ImageFormat.getBitsPerPixel(0), objArr41114);
                                    Class<?> cls119 = Class.forName(((String) objArr41114[0]).intern());
                                    Object[] objArr41115 = new Object[1];
                                    l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18, objArr41115);
                                    applicationContext2 = (Context) cls119.getMethod(((String) objArr41115[0]).intern(), null).invoke(null, null);
                                    if (applicationContext2 != null) {
                                        if (applicationContext2 instanceof ContextWrapper) {
                                            applicationContext2 = applicationContext2.getApplicationContext();
                                        } else {
                                            applicationContext2 = applicationContext2.getApplicationContext();
                                        }
                                    }
                                    Object[] objArr41116 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1828452449};
                                    byte[] bArr13 = $$d;
                                    Object[] objArr51110 = new Object[1];
                                    p((byte) 79, bArr13[c10], (byte) (-bArr13[18]), objArr51110);
                                    Class<?> cls1110 = Class.forName((String) objArr51110[0]);
                                    byte b31114 = (byte) ($$e | 26);
                                    byte b31115 = bArr13[c5];
                                    Object[] objArr51111 = new Object[1];
                                    p(b31114, b31115, (byte) (b31115 | 43), objArr51111);
                                    String str218 = (String) objArr51111[0];
                                    Object[] objArr51112 = new Object[1];
                                    q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr51112);
                                    objArr10 = (Object[]) cls1110.getMethod(str218, Class.forName((String) objArr51112[0]), cls, cls).invoke(null, objArr41116);
                                    if (applicationContext2 != null) {
                                        objE12 = e.e(1251903164);
                                        if (objE12 == null) {
                                            int i1119 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                                            int doubleTapTimeout7 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18;
                                            char cIndexOf9 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                            byte length12 = (byte) $$a.length;
                                            byte b31116 = (byte) (length12 - 4);
                                            Object[] objArr51113 = new Object[1];
                                            o(length12, b31116, (byte) (b31116 - 1), objArr51113);
                                            objE12 = e.a(i1119, doubleTapTimeout7, cIndexOf9, -319111259, false, (String) objArr51113[0], null);
                                        }
                                        ((Field) objE12).set(null, objArr10);
                                        Long lValueOf18 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                        objE13 = e.e(1249132601);
                                        if (objE13 == null) {
                                            int maximumDrawingCacheSize7 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                            int i11110 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1)) + 18;
                                            char c1110 = (char) (3186 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                                            byte b31117 = (byte) ($$b & 1);
                                            byte b31118 = (byte) (b31117 - 1);
                                            Object[] objArr51114 = new Object[1];
                                            o(b31117, b31118, (byte) (b31118 - 1), objArr51114);
                                            objE13 = e.a(maximumDrawingCacheSize7, i11110, c1110, -334464736, false, (String) objArr51114[0], null);
                                        }
                                        ((Field) objE13).set(null, lValueOf18);
                                    }
                                    objArr11 = objArr10;
                                }
                            } else {
                                Object[] objArr41117 = new Object[1];
                                l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", 25 - ImageFormat.getBitsPerPixel(0), objArr41117);
                                Class<?> cls1111 = Class.forName(((String) objArr41117[0]).intern());
                                Object[] objArr41118 = new Object[1];
                                l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18, objArr41118);
                                applicationContext2 = (Context) cls1111.getMethod(((String) objArr41118[0]).intern(), null).invoke(null, null);
                                if (applicationContext2 != null) {
                                    if (applicationContext2 instanceof ContextWrapper) {
                                        applicationContext2 = applicationContext2.getApplicationContext();
                                    } else {
                                        applicationContext2 = applicationContext2.getApplicationContext();
                                    }
                                }
                                Object[] objArr41119 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1828452449};
                                byte[] bArr14 = $$d;
                                Object[] objArr51115 = new Object[1];
                                p((byte) 79, bArr14[c10], (byte) (-bArr14[18]), objArr51115);
                                Class<?> cls1112 = Class.forName((String) objArr51115[0]);
                                byte b31119 = (byte) ($$e | 26);
                                byte b311110 = bArr14[c5];
                                Object[] objArr51116 = new Object[1];
                                p(b31119, b311110, (byte) (b311110 | 43), objArr51116);
                                String str219 = (String) objArr51116[0];
                                Object[] objArr51117 = new Object[1];
                                q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr51117);
                                objArr10 = (Object[]) cls1112.getMethod(str219, Class.forName((String) objArr51117[0]), cls, cls).invoke(null, objArr41119);
                                if (applicationContext2 != null) {
                                    objE12 = e.e(1251903164);
                                    if (objE12 == null) {
                                        int i11111 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                                        int doubleTapTimeout8 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18;
                                        char cIndexOf10 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                        byte length13 = (byte) $$a.length;
                                        byte b311111 = (byte) (length13 - 4);
                                        Object[] objArr51118 = new Object[1];
                                        o(length13, b311111, (byte) (b311111 - 1), objArr51118);
                                        objE12 = e.a(i11111, doubleTapTimeout8, cIndexOf10, -319111259, false, (String) objArr51118[0], null);
                                    }
                                    ((Field) objE12).set(null, objArr10);
                                    Long lValueOf19 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE13 = e.e(1249132601);
                                    if (objE13 == null) {
                                        int maximumDrawingCacheSize8 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                        int i11112 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1)) + 18;
                                        char c1111 = (char) (3186 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                                        byte b311112 = (byte) ($$b & 1);
                                        byte b311113 = (byte) (b311112 - 1);
                                        Object[] objArr51119 = new Object[1];
                                        o(b311112, b311113, (byte) (b311113 - 1), objArr51119);
                                        objE13 = e.a(maximumDrawingCacheSize8, i11112, c1111, -334464736, false, (String) objArr51119[0], null);
                                    }
                                    ((Field) objE13).set(null, lValueOf19);
                                }
                                objArr11 = objArr10;
                            }
                            i18 = ((int[]) objArr11[1])[0];
                            i19 = ((int[]) objArr11[0])[0];
                            if (i19 == i18) {
                                objArr12 = new Object[]{new int[]{i1210}, new int[]{i1211}, str212, new int[1]};
                                int i11113 = ((int[]) objArr11[3])[0];
                                int i12110 = ((int[]) objArr11[0])[0];
                                int i12111 = ((int[]) objArr11[1])[0];
                                String str2110 = (String) objArr11[2];
                                int i12112 = ~((~System.identityHashCode(this)) | 784561045);
                                int i12113 = i11113 + ((37970064 | i12112) * (-374)) + 1991462838 + ((i12112 | 746590981) * 374);
                                int i12114 = (i12113 << 13) ^ i12113;
                                int i12115 = i12114 ^ (i12114 >>> 17);
                                ((int[]) objArr12[3])[0] = i12115 ^ (i12115 << 5);
                                c11 = 0;
                            } else {
                                int[] iArr11 = new int[i19];
                                int i12116 = i19 - 1;
                                iArr11[i12116] = 1;
                                Toast.makeText((Context) null, iArr11[((i19 * i12116) % 2) - 1], 1).show();
                                objArr12 = new Object[]{new int[]{i1218}, new int[]{i1219}, str213, new int[1]};
                                int i12117 = ((int[]) objArr11[3])[0];
                                int i12118 = ((int[]) objArr11[0])[0];
                                int i12119 = ((int[]) objArr11[1])[0];
                                String str2111 = (String) objArr11[2];
                                int iIdentityHashCode16 = System.identityHashCode(this);
                                int i13110 = i12117 + (-802702600) + (((~((-543505030) | iIdentityHashCode16)) | (-184208416)) * (-964)) + (((~((~iIdentityHashCode16) | (-543505030))) | 537211520) * (-964));
                                int i13111 = (i13110 << 13) ^ i13110;
                                int i13112 = i13111 ^ (i13111 >>> 17);
                                c11 = 0;
                                ((int[]) objArr12[3])[0] = i13112 ^ (i13112 << 5);
                            }
                            Object[] objArr6110 = objArr12;
                            Intrinsics.checkNotNullParameter(publicKey, ResidentOffersDataFactory.EMPTY_STRING);
                            Object[] objArr6111 = new Object[1];
                            l("絿币ዚ\ue312毒⬌\ue941땶쁎舂\ue941땶", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 12, objArr6111);
                            String strIntern13 = ((String) objArr6111[c11]).intern();
                            Object[] objArr6112 = new Object[1];
                            l("ữ⡟곯휂싩㚊혳躾ꌔⰹ뫀痱ဋᲈ陶\ud8c0쀤ꠁ閾\u0bff瘧弑䭡↻恝╃쨓弄ῤﾖ旈\uf6ba㽙峟뎀ꬔ噀Ⰷ", 38 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr6112);
                            String strConcat9 = strIntern13.concat(((String) objArr6112[c11]).intern());
                            int i13113 = ((int[]) objArr7[3])[c11];
                            int i13114 = i13113 * i13113;
                            int i13115 = -(341470784 * i13113);
                            int i13116 = ((i13114 | i13115) << 1) - (i13114 ^ i13115);
                            int i13117 = -(i13113 * (-397460496));
                            int i13118 = (i13116 & i13117) + (i13117 | i13116);
                            int i13119 = (i13118 ^ 690025024) + ((690025024 & i13118) << 1);
                            int i14110 = (i13119 - (~((((i13119 >> 18) - 32767) / 16384) + 1))) - 1;
                            int i14111 = i13119 >> 20;
                            int i14112 = (((i14111 | (-8191)) << 1) - (i14111 ^ (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                            int i14113 = (-(i14110 ^ ((i14112 & 1) + (i14112 | 1)))) + 5;
                            int i14114 = ((i14113 >> 24) - 511) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                            int i14115 = (i14114 ^ 1) + ((i14114 & 1) << 1);
                            Cipher cipher3 = Cipher.getInstance(strConcat9.substring(111600 / ((i14113 & (-((i14115 & 1) + (i14115 | 1)))) * 1860)));
                            Object[] objArr6113 = new Object[1];
                            l("쉝镈絿币얫න䳼\udb05", 7 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr6113);
                            String strIntern14 = ((String) objArr6113[0]).intern();
                            Object[] objArr6114 = new Object[1];
                            l("떏\uedeb\udaef\ue921㝂ჱ慶\uf32e", View.MeasureSpec.getSize(0) + 7, objArr6114);
                            String strConcat10 = strIntern14.concat(((String) objArr6114[0]).intern());
                            int i14116 = ((int[]) objArr5[9])[0];
                            int i14117 = i14116 * i14116;
                            int i14118 = -(393456416 * i14116);
                            int i14119 = ((i14117 | i14118) << 1) - (i14117 ^ i14118);
                            int i15110 = -(i14116 * (-1905175960));
                            int i15111 = (((i14119 | i15110) << 1) - (i15110 ^ i14119)) - (-2035648016);
                            int i15112 = i15111 >> 26;
                            int i15113 = (((i15112 ^ SignalFilter.MIN_RSSI) + ((i15112 & SignalFilter.MIN_RSSI) << 1)) / 64) + 1;
                            int i15114 = -((((i15111 | i15113) << 1) - (i15113 ^ i15111)) ^ ((((i15111 >> 19) - 16383) / 8192) + 1));
                            int i15115 = (i15114 ^ 7) + ((i15114 & 7) << 1);
                            int i15116 = i15115 >> 27;
                            int i15117 = ((i15116 ^ (-63)) + ((i15116 & (-63)) << 1)) / 32;
                            String strSubstring5 = strConcat10.substring(38192 / (((-(((i15117 & 1) + (i15117 | 1)) + 1)) & i15115) * 682));
                            Object[] objArr6115 = new Object[1];
                            l("䁧羽떤㬹풦ⱔﾷؐ籉\ue5d6庙ች", 12 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr6115);
                            String strIntern15 = ((String) objArr6115[0]).intern();
                            Object[] objArr6116 = new Object[1];
                            k(new int[]{1629105725, 468800284}, (Process.myTid() >> 22) + 4, objArr6116);
                            String strConcat11 = strIntern15.concat(((String) objArr6116[0]).intern());
                            int i15118 = ((int[]) objArr2[2])[0];
                            int i15119 = i15118 * i15118;
                            int i16110 = -(1031498014 * i15118);
                            int i16111 = (i15119 & i16110) + (i15119 | i16110);
                            int i16112 = -(i15118 * (-403931556));
                            int i16113 = ((i16111 | i16112) << 1) - (i16112 ^ i16111);
                            int i16114 = ((i16113 | 1449023881) << 1) - (1449023881 ^ i16113);
                            int i16115 = i16114 >> 21;
                            int i16116 = ((i16115 ^ (-4095)) + ((i16115 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED;
                            int i16117 = (i16116 & 1) + (i16116 | 1);
                            int i16118 = -(((((i16114 >> 24) - 511) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) + 1) ^ ((i16114 ^ i16117) + ((i16117 & i16114) << 1)));
                            int i16119 = ((i16118 | 4) << 1) - (i16118 ^ 4);
                            int i17110 = (((i16119 >> 26) + SignalFilter.MIN_RSSI) / 64) + 1;
                            String strSubstring6 = strConcat11.substring(66624 / ((i16119 & (-((i17110 & 1) + (i17110 | 1)))) * 1388));
                            Object[] objArr6117 = new Object[1];
                            l("떏\uedeb\udaef\ue921㝂ჱ慶\uf32e", 6 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr6117);
                            cipher3.init(1, publicKey, new OAEPParameterSpec(strSubstring5, strSubstring6, new MGF1ParameterSpec(((String) objArr6117[0]).intern()), PSource.PSpecified.DEFAULT));
                            String strEncodeToString3 = Base64.encodeToString(bArr, 2);
                            Intrinsics.checkNotNullExpressionValue(strEncodeToString3, ResidentOffersDataFactory.EMPTY_STRING);
                            byte[] bytes3 = strEncodeToString3.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes3, ResidentOffersDataFactory.EMPTY_STRING);
                            hex = HexUtils.toHex(cipher3.doFinal(bytes3));
                            Object[] objArr6118 = new Object[1];
                            l("౨黜풦ⱔ鏄ꤳ\ue500撢풦ⱔ庙ች", 12 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr6118);
                            String strIntern16 = ((String) objArr6118[0]).intern();
                            int[] iArr12 = new int[i11];
                            // fill-array-data instruction
                            iArr12[0] = -862544307;
                            iArr12[1] = 1373444270;
                            iArr12[2] = -445489418;
                            iArr12[3] = -1356875217;
                            iArr12[4] = 1980912410;
                            iArr12[5] = 680206097;
                            iArr12[6] = 1980912410;
                            iArr12[7] = 680206097;
                            iArr12[8] = 1228932375;
                            iArr12[9] = -1782067848;
                            iArr12[10] = -1971765870;
                            iArr12[11] = 180823384;
                            iArr12[12] = 231222909;
                            iArr12[13] = -1207243624;
                            iArr12[14] = 1980912410;
                            iArr12[15] = 680206097;
                            iArr12[16] = 1980912410;
                            iArr12[17] = 680206097;
                            iArr12[18] = -1677388011;
                            iArr12[19] = 1130286233;
                            iArr12[20] = 856867710;
                            iArr12[21] = 1745891698;
                            iArr12[22] = 1980912410;
                            iArr12[23] = 680206097;
                            iArr12[24] = -1145204464;
                            iArr12[25] = -600811247;
                            Object[] objArr6119 = new Object[1];
                            k(iArr12, 50 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr6119);
                            String strConcat12 = strIntern16.concat(((String) objArr6119[0]).intern());
                            int i17111 = ((int[]) objArr4124[3])[0];
                            int i17112 = i17111 * i17111;
                            int i17113 = -(902732634 * i17111);
                            int i17114 = (i17112 ^ i17113) + ((i17112 & i17113) << 1);
                            int i17115 = -(i17111 * (-1493028972));
                            int i17116 = ((i17114 | i17115) << 1) - (i17115 ^ i17114);
                            int i17117 = ((i17116 | (-588833455)) << 1) - (i17116 ^ (-588833455));
                            int i17118 = i17117 >> 20;
                            int i17119 = (((i17118 & (-8191)) + (i17118 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) + 1;
                            int i18110 = (i17117 & i17119) + (i17119 | i17117);
                            int i18111 = i17117 >> 21;
                            int i18112 = ((i18111 & (-4095)) + (i18111 | (-4095))) / RecyclerView.n.FLAG_MOVED;
                            int i18113 = -(i18110 ^ (((i18112 | 1) << 1) - (i18112 ^ 1)));
                            int i18114 = (i18113 & 6) + (i18113 | 6);
                            int i18115 = i18114 >> 28;
                            int i18116 = ((i18115 & (-31)) + (i18115 | (-31))) / 16;
                            int i18117 = (i18116 ^ 1) + ((i18116 & 1) << 1);
                            int i18118 = 4486104 / (((-((i18117 ^ 1) + ((i18117 & 1) << 1))) & i18114) * 1806);
                            int i18119 = ((int[]) objArr6110[3])[0];
                            int i19110 = i18119 * i18119;
                            int i19111 = -(861628301 * i18119);
                            int i19112 = ((((i19110 | i19111) << 1) - (i19110 ^ i19111)) - (~(-(i18119 * (-128643461))))) - (-1281021967);
                            int i19113 = i19112 >> 18;
                            int i19114 = ((i19113 ^ (-32767)) + ((i19113 & (-32767)) << 1)) / 16384;
                            int i19115 = (i19114 & 1) + (i19114 | 1);
                            int i19116 = (i19112 & i19115) + (i19115 | i19112);
                            int i19117 = ((i19112 >> 17) - 65535) / 32768;
                            int i19118 = -(i19116 ^ ((i19117 & 1) + (i19117 | 1)));
                            int i19119 = ((i19118 | 3) << 1) - (i19118 ^ 3);
                            int i205 = i19119 >> 25;
                            int i206 = ((i205 & (-255)) + (i205 | (-255))) / 128;
                            Intrinsics.checkNotNullExpressionValue(hex, strConcat12.substring(i18118 + ((-1251828) / (((-(((i206 & 1) + (i206 | 1)) + 1)) & i19119) * 1038))));
                            i20 = g + 101;
                            i = i20 % 128;
                            if (i20 % 2 == 0) {
                                return hex;
                            }
                            throw null;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add((String) objArr3[5]);
                        arrayList3.add((String) objArr3[3]);
                        arrayList3.add((String) objArr3[c4]);
                        arrayList3.add((String) objArr3[1]);
                        arrayList3.add((String) objArr3[0]);
                        arrayList3.add((String) objArr3[c3]);
                        arrayList3.add((String) objArr3[2]);
                        throw null;
                    }
                    c2 = '\b';
                    Long lValueOf20 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE4 = e.e(-985596756);
                    if (objE4 == null) {
                        int scrollDefaultDelay2 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1217;
                        int pressedStateDuration2 = (ViewConfiguration.getPressedStateDuration() >> 16) + 19;
                        char c120 = (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                        byte b45 = (byte) 0;
                        byte b46 = b45;
                        Object[] objArr74 = new Object[1];
                        o(b45, b46, (byte) (b46 - 1), objArr74);
                        objE4 = e.a(scrollDefaultDelay2, pressedStateDuration2, c120, 1663354293, false, (String) objArr74[0], null);
                    }
                    ((Field) objE4).set(null, lValueOf20);
                    if (((int[]) objArr3[i10])[0] == ((int[]) objArr3[c2])[0]) {
                        g = (i + 65) % 128;
                        objArr4 = new Object[10];
                        objArr4[i10] = new int[]{i5111};
                        objArr4[c2] = new int[]{i5112};
                        objArr4[9] = new int[1];
                        int i5119 = ((int[]) objArr3[9])[0];
                        int i51110 = ((int[]) objArr3[i10])[0];
                        int i51111 = ((int[]) objArr3[c2])[0];
                        String str2112 = (String) objArr3[5];
                        String str2113 = (String) objArr3[3];
                        String str11110 = (String) objArr3[c4];
                        String str11111 = (String) objArr3[1];
                        String str11112 = (String) objArr3[0];
                        String str11113 = (String) objArr3[c3];
                        String str11114 = (String) objArr3[2];
                        objArr4[5] = str2112;
                        objArr4[3] = str2113;
                        objArr4[c4] = str11110;
                        objArr4[1] = str11111;
                        objArr4[0] = str11112;
                        objArr4[c3] = str11113;
                        objArr4[2] = str11114;
                        int iIdentityHashCode17 = System.identityHashCode(this);
                        int i51112 = ~((-381611517) | iIdentityHashCode17);
                        int i51113 = (-467299062) + ((311725432 | i51112) * (-280)) + ((i51112 | (~((-606757511) | iIdentityHashCode17))) * 140);
                        int i51114 = ~((-69886085) | iIdentityHashCode17);
                        int i51115 = ~iIdentityHashCode17;
                        int i51116 = i5119 + i51113 + (((~(i51115 | (-536871427))) | i51114 | (~((-311725433) | i51115))) * 140);
                        int i51117 = (i51116 << 13) ^ i51116;
                        int i616 = i51117 ^ (i51117 >>> 17);
                        ((int[]) objArr4[9])[0] = i616 ^ (i616 << 5);
                        objE5 = e.e(1248209080);
                        if (objE5 == null) {
                            int i617 = 1106 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                            int i618 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 18;
                            char cResolveSizeAndState4 = (char) (3186 - View.resolveSizeAndState(0, 0, 0));
                            byte b11110 = (byte) 0;
                            byte b11111 = b11110;
                            Object[] objArr2117 = new Object[1];
                            o(b11110, b11111, (byte) (b11111 - 1), objArr2117);
                            objE5 = e.a(i617, i618, cResolveSizeAndState4, -335408735, false, (String) objArr2117[0], null);
                        }
                        j3 = ((Field) objE5).getLong(null);
                        if (j3 == -1) {
                            c5 = 'u';
                            i11 = 26;
                            Object[] objArr2118 = new Object[1];
                            l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 27, objArr2118);
                            Class<?> cls1113 = Class.forName(((String) objArr2118[0]).intern());
                            Object[] objArr2119 = new Object[1];
                            l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", (ViewConfiguration.getScrollFriction() > r3 ? 1 : (ViewConfiguration.getScrollFriction() == r3 ? 0 : -1)) + 17, objArr2119);
                            applicationContext = (Context) cls1113.getMethod(((String) objArr2119[0]).intern(), null).invoke(null, null);
                            if (applicationContext != null) {
                                if (applicationContext instanceof ContextWrapper) {
                                    applicationContext = applicationContext.getApplicationContext();
                                } else {
                                    applicationContext = applicationContext.getApplicationContext();
                                }
                            }
                            Object[] objArr21110 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, -785096215};
                            Object[] objArr31110 = new Object[1];
                            k(new int[]{-1647088225, 936438702, -1810670084, -67749899, -346915624, 1559089720, 1422509599, 699305639, -2030613951, -1049600898, 2093260691, 1318499247, 1730345961, -29247242, -1767585753, 1303733291, 1315469977, -1268269182, -915898431, -1341390877, -1144505448, -567498473}, ((Process.getThreadPriority(0) + 20) >> 6) + 44, objArr31110);
                            Class<?> cls1114 = Class.forName(((String) objArr31110[0]).intern());
                            byte b11112 = (byte) ($$e | 26);
                            byte b11113 = $$d[117];
                            objArr5 = objArr4;
                            Object[] objArr31111 = new Object[1];
                            p(b11112, b11113, (byte) (b11113 | 43), objArr31111);
                            String str11115 = (String) objArr31111[0];
                            context = applicationContext;
                            Object[] objArr31112 = new Object[1];
                            q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr31112);
                            objArr6 = (Object[]) cls1114.getMethod(str11115, Class.forName((String) objArr31112[0]), cls, cls, cls).invoke(null, objArr21110);
                            if (context != null) {
                                objE6 = e.e(1250979643);
                                if (objE6 == null) {
                                    int iKeyCodeFromString6 = 1105 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                    int capsMode6 = 18 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                    char c1112 = (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 3186);
                                    byte b11114 = (byte) (-$$a[3]);
                                    byte b11115 = (byte) (b11114 - 3);
                                    Object[] objArr31113 = new Object[1];
                                    o(b11114, b11115, (byte) (b11115 - 1), objArr31113);
                                    objE6 = e.a(iKeyCodeFromString6, capsMode6, c1112, -319531486, false, (String) objArr31113[0], null);
                                }
                                ((Field) objE6).set(null, objArr6);
                                Long lValueOf110 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE7 = e.e(1248209080);
                                if (objE7 == null) {
                                    int i71110 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1104;
                                    int bitsPerPixel9 = 17 - ImageFormat.getBitsPerPixel(0);
                                    char cKeyCodeFromString6 = (char) (3186 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                                    byte b21118 = (byte) 0;
                                    byte b21119 = b21118;
                                    Object[] objArr31114 = new Object[1];
                                    o(b21118, b21119, (byte) (b21119 - 1), objArr31114);
                                    objE7 = e.a(i71110, bitsPerPixel9, cKeyCodeFromString6, -335408735, false, (String) objArr31114[0], null);
                                }
                                ((Field) objE7).set(null, lValueOf110);
                            }
                        } else {
                            c5 = 'u';
                            i11 = 26;
                            Object[] objArr21111 = new Object[1];
                            l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 27, objArr21111);
                            Class<?> cls1115 = Class.forName(((String) objArr21111[0]).intern());
                            Object[] objArr21112 = new Object[1];
                            l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", (ViewConfiguration.getScrollFriction() > r3 ? 1 : (ViewConfiguration.getScrollFriction() == r3 ? 0 : -1)) + 17, objArr21112);
                            applicationContext = (Context) cls1115.getMethod(((String) objArr21112[0]).intern(), null).invoke(null, null);
                            if (applicationContext != null) {
                                if (applicationContext instanceof ContextWrapper) {
                                    applicationContext = applicationContext.getApplicationContext();
                                } else {
                                    applicationContext = applicationContext.getApplicationContext();
                                }
                            }
                            Object[] objArr21113 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, -785096215};
                            Object[] objArr31115 = new Object[1];
                            k(new int[]{-1647088225, 936438702, -1810670084, -67749899, -346915624, 1559089720, 1422509599, 699305639, -2030613951, -1049600898, 2093260691, 1318499247, 1730345961, -29247242, -1767585753, 1303733291, 1315469977, -1268269182, -915898431, -1341390877, -1144505448, -567498473}, ((Process.getThreadPriority(0) + 20) >> 6) + 44, objArr31115);
                            Class<?> cls1116 = Class.forName(((String) objArr31115[0]).intern());
                            byte b11116 = (byte) ($$e | 26);
                            byte b11117 = $$d[117];
                            objArr5 = objArr4;
                            Object[] objArr31116 = new Object[1];
                            p(b11116, b11117, (byte) (b11117 | 43), objArr31116);
                            String str11116 = (String) objArr31116[0];
                            context = applicationContext;
                            Object[] objArr31117 = new Object[1];
                            q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr31117);
                            objArr6 = (Object[]) cls1116.getMethod(str11116, Class.forName((String) objArr31117[0]), cls, cls, cls).invoke(null, objArr21113);
                            if (context != null) {
                                objE6 = e.e(1250979643);
                                if (objE6 == null) {
                                    int iKeyCodeFromString7 = 1105 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                    int capsMode7 = 18 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                    char c1113 = (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 3186);
                                    byte b11118 = (byte) (-$$a[3]);
                                    byte b11119 = (byte) (b11118 - 3);
                                    Object[] objArr31118 = new Object[1];
                                    o(b11118, b11119, (byte) (b11119 - 1), objArr31118);
                                    objE6 = e.a(iKeyCodeFromString7, capsMode7, c1113, -319531486, false, (String) objArr31118[0], null);
                                }
                                ((Field) objE6).set(null, objArr6);
                                Long lValueOf111 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE7 = e.e(1248209080);
                                if (objE7 == null) {
                                    int i71111 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1104;
                                    int bitsPerPixel10 = 17 - ImageFormat.getBitsPerPixel(0);
                                    char cKeyCodeFromString7 = (char) (3186 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                                    byte b211110 = (byte) 0;
                                    byte b211111 = b211110;
                                    Object[] objArr31119 = new Object[1];
                                    o(b211110, b211111, (byte) (b211111 - 1), objArr31119);
                                    objE7 = e.a(i71111, bitsPerPixel10, cKeyCodeFromString7, -335408735, false, (String) objArr31119[0], null);
                                }
                                ((Field) objE7).set(null, lValueOf111);
                            }
                        }
                        i12 = ((int[]) objArr6[1])[0];
                        i13 = ((int[]) objArr6[0])[0];
                        if (i13 == i12) {
                            objArr7 = new Object[]{new int[]{i7113}, new int[]{i7114}, str1117, new int[1]};
                            int i71112 = ((int[]) objArr6[3])[0];
                            int i71113 = ((int[]) objArr6[0])[0];
                            int i71114 = ((int[]) objArr6[1])[0];
                            String str11117 = (String) objArr6[2];
                            int i71115 = ~System.identityHashCode(this);
                            int i71116 = i71112 + (-1025782908) + (((~(i71115 | 104073569)) | (-658505060)) * (-160)) + (((~(i71115 | (-623639876))) | 104073569) * 160);
                            int i71117 = (i71116 << 13) ^ i71116;
                            int i71118 = i71117 ^ (i71117 >>> 17);
                            ((int[]) objArr7[3])[0] = i71118 ^ (i71118 << 5);
                            g = (i + 93) % 128;
                            i14 = 0;
                        } else {
                            Toast.makeText((Context) null, i13 / (((i13 - 1) * i13) % 2), 0).show();
                            objArr7 = new Object[]{new int[]{i721}, new int[]{i815}, str1118, new int[1]};
                            int i71119 = ((int[]) objArr6[3])[0];
                            int i722 = ((int[]) objArr6[0])[0];
                            int i8110 = ((int[]) objArr6[1])[0];
                            String str11118 = (String) objArr6[2];
                            int iIdentityHashCode18 = System.identityHashCode(this);
                            int i8111 = ~iIdentityHashCode18;
                            int i8112 = i71119 + 1950594781 + (((~((-807405606) | i8111)) | (~((-18453579) | iIdentityHashCode18)) | (~(905551343 | iIdentityHashCode18))) * 765) + ((807405605 | (~((-825859184) | i8111))) * 1530) + (((~(iIdentityHashCode18 | (-825859184))) | (~(i8111 | 905551343))) * 765);
                            int i8113 = (i8112 << 13) ^ i8112;
                            int i8114 = i8113 ^ (i8113 >>> 17);
                            i14 = 0;
                            ((int[]) objArr7[3])[0] = i8114 ^ (i8114 << 5);
                        }
                        objE8 = e.e(1250056122);
                        if (objE8 == null) {
                            int tapTimeout6 = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                            int iArgb4 = Color.argb(i14, i14, i14, i14) + 18;
                            char cArgb4 = (char) (Color.argb(i14, i14, i14, i14) + 3186);
                            byte b21120 = (byte) ($$b & 2);
                            byte b21121 = (byte) (b21120 - 2);
                            Object[] objArr3210 = new Object[1];
                            o(b21120, b21121, (byte) (b21121 - 1), objArr3210);
                            objE8 = e.a(tapTimeout6, iArgb4, cArgb4, -320442717, false, (String) objArr3210[0], null);
                        }
                        j4 = ((Field) objE8).getLong(null);
                        if (j4 == -1) {
                            c10 = 24;
                            Object[] objArr3211 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1631490284};
                            byte b211112 = (byte) ($$e | 26);
                            byte[] bArr15 = $$d;
                            Object[] objArr3212 = new Object[1];
                            p(b211112, bArr15[24], bArr15[c5], objArr3212);
                            Class<?> cls1117 = Class.forName((String) objArr3212[0]);
                            Object[] objArr411110 = new Object[1];
                            p((byte) 79, (byte) (-bArr15[9]), (byte) 43, objArr411110);
                            objArr8 = (Object[]) cls1117.getMethod((String) objArr411110[0], cls, cls).invoke(null, objArr3211);
                            objE9 = e.e(1255597248);
                            if (objE9 == null) {
                                int iIndexOf12 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1105;
                                int iResolveSize6 = View.resolveSize(0, 0) + 18;
                                char c1114 = (char) (3186 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)));
                                byte b211113 = (byte) 0;
                                Object[] objArr4125 = new Object[1];
                                o((byte) ($$b & 56), b211113, (byte) (b211113 - 1), objArr4125);
                                objE9 = e.a(iIndexOf12, iResolveSize6, c1114, -323822119, false, (String) objArr4125[0], null);
                            }
                            ((Field) objE9).set(null, objArr8);
                            Long lValueOf112 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE10 = e.e(1250056122);
                            if (objE10 == null) {
                                int iNormalizeMetaState6 = KeyEvent.normalizeMetaState(0) + 1105;
                                int mode11 = View.MeasureSpec.getMode(0) + 18;
                                char packedPositionGroup6 = (char) (ExpandableListView.getPackedPositionGroup(0L) + 3186);
                                byte b211114 = (byte) ($$b & 2);
                                byte b211115 = (byte) (b211114 - 2);
                                Object[] objArr4126 = new Object[1];
                                o(b211114, b211115, (byte) (b211115 - 1), objArr4126);
                                objE10 = e.a(iNormalizeMetaState6, mode11, packedPositionGroup6, -320442717, false, (String) objArr4126[0], null);
                            }
                            ((Field) objE10).set(null, lValueOf112);
                        } else {
                            c10 = 24;
                            Object[] objArr3213 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1631490284};
                            byte b211116 = (byte) ($$e | 26);
                            byte[] bArr16 = $$d;
                            Object[] objArr3214 = new Object[1];
                            p(b211116, bArr16[24], bArr16[c5], objArr3214);
                            Class<?> cls1118 = Class.forName((String) objArr3214[0]);
                            Object[] objArr411111 = new Object[1];
                            p((byte) 79, (byte) (-bArr16[9]), (byte) 43, objArr411111);
                            objArr8 = (Object[]) cls1118.getMethod((String) objArr411111[0], cls, cls).invoke(null, objArr3213);
                            objE9 = e.e(1255597248);
                            if (objE9 == null) {
                                int iIndexOf13 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1105;
                                int iResolveSize7 = View.resolveSize(0, 0) + 18;
                                char c1115 = (char) (3186 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)));
                                byte b211117 = (byte) 0;
                                Object[] objArr4127 = new Object[1];
                                o((byte) ($$b & 56), b211117, (byte) (b211117 - 1), objArr4127);
                                objE9 = e.a(iIndexOf13, iResolveSize7, c1115, -323822119, false, (String) objArr4127[0], null);
                            }
                            ((Field) objE9).set(null, objArr8);
                            Long lValueOf113 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE10 = e.e(1250056122);
                            if (objE10 == null) {
                                int iNormalizeMetaState7 = KeyEvent.normalizeMetaState(0) + 1105;
                                int mode12 = View.MeasureSpec.getMode(0) + 18;
                                char packedPositionGroup7 = (char) (ExpandableListView.getPackedPositionGroup(0L) + 3186);
                                byte b211118 = (byte) ($$b & 2);
                                byte b211119 = (byte) (b211118 - 2);
                                Object[] objArr4128 = new Object[1];
                                o(b211118, b211119, (byte) (b211119 - 1), objArr4128);
                                objE10 = e.a(iNormalizeMetaState7, mode12, packedPositionGroup7, -320442717, false, (String) objArr4128[0], null);
                            }
                            ((Field) objE10).set(null, lValueOf113);
                        }
                        i15 = ((int[]) objArr8[1])[0];
                        i16 = ((int[]) objArr8[0])[0];
                        if (i16 == i15) {
                            g = (i + 35) % 128;
                            objArr9 = new Object[]{new int[]{i918}, new int[]{i919}, str1119, new int[1]};
                            int i9114 = ((int[]) objArr8[3])[0];
                            int i9115 = ((int[]) objArr8[0])[0];
                            int i9116 = ((int[]) objArr8[1])[0];
                            String str11119 = (String) objArr8[2];
                            int iIdentityHashCode19 = System.identityHashCode(this);
                            int i9117 = ~iIdentityHashCode19;
                            int i9118 = i9114 + ((((~(938171389 | i9117)) | (~((-79694373) | iIdentityHashCode19))) * 988) - 355523520) + (((~(iIdentityHashCode19 | 130763572)) | 807407817 | (~(i9117 | (-79694373)))) * 988);
                            int i9119 = (i9118 << 13) ^ i9118;
                            int i91110 = i9119 ^ (i9119 >>> 17);
                            ((int[]) objArr9[3])[0] = i91110 ^ (i91110 << 5);
                            i17 = 0;
                        } else {
                            new ArrayList().add((String) objArr8[2]);
                            int[] iArr13 = new int[i16];
                            int i10118 = i16 - 1;
                            iArr13[i10118] = 1;
                            Toast.makeText((Context) null, iArr13[((i16 * i10118) % 2) - 1], 1).show();
                            objArr9 = new Object[]{new int[]{i10111}, new int[]{i10112}, str216, new int[1]};
                            int i10119 = ((int[]) objArr8[3])[0];
                            int i101110 = ((int[]) objArr8[0])[0];
                            int i101111 = ((int[]) objArr8[1])[0];
                            String str2114 = (String) objArr8[2];
                            int iIdentityHashCode110 = System.identityHashCode(this);
                            int i101112 = ~((-540297618) | iIdentityHashCode110);
                            int i101113 = ~iIdentityHashCode110;
                            int i101114 = i10119 + 1905271700 + ((i101112 | (~(187415827 | i101113))) * (-1808)) + (((~((-2099474) | iIdentityHashCode110)) | (~(i101113 | 725613971))) * 904) + (((~(iIdentityHashCode110 | (-187415828))) | 538198144 | (~(540297617 | i101113))) * 904);
                            int i101115 = (i101114 << 13) ^ i101114;
                            int i101116 = i101115 ^ (i101115 >>> 17);
                            i17 = 0;
                            ((int[]) objArr9[3])[0] = i101116 ^ (i101116 << 5);
                        }
                        Object[] objArr4129 = objArr9;
                        objE11 = e.e(1249132601);
                        if (objE11 == null) {
                            int iIndexOf14 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i17);
                            int minimumFlingVelocity5 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18;
                            char mode13 = (char) (3186 - View.MeasureSpec.getMode(i17));
                            byte b222 = (byte) ($$b & 1);
                            byte b31120 = (byte) (b222 - 1);
                            Object[] objArr422 = new Object[1];
                            o(b222, b31120, (byte) (b31120 - 1), objArr422);
                            objE11 = e.a(iIndexOf14, minimumFlingVelocity5, mode13, -334464736, false, (String) objArr422[0], null);
                        }
                        j5 = ((Field) objE11).getLong(null);
                        if (j5 != -1) {
                            i21 = g + 9;
                            i = i21 % 128;
                            if (i21 % 2 != 0) {
                                Object[] objArr411112 = new Object[1];
                                l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", 25 - ImageFormat.getBitsPerPixel(0), objArr411112);
                                Class<?> cls1119 = Class.forName(((String) objArr411112[0]).intern());
                                Object[] objArr411113 = new Object[1];
                                l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18, objArr411113);
                                applicationContext2 = (Context) cls1119.getMethod(((String) objArr411113[0]).intern(), null).invoke(null, null);
                                if (applicationContext2 != null) {
                                    if (applicationContext2 instanceof ContextWrapper) {
                                        applicationContext2 = applicationContext2.getApplicationContext();
                                    } else {
                                        applicationContext2 = applicationContext2.getApplicationContext();
                                    }
                                }
                                Object[] objArr411114 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1828452449};
                                byte[] bArr17 = $$d;
                                Object[] objArr511110 = new Object[1];
                                p((byte) 79, bArr17[c10], (byte) (-bArr17[18]), objArr511110);
                                Class<?> cls11110 = Class.forName((String) objArr511110[0]);
                                byte b311114 = (byte) ($$e | 26);
                                byte b311115 = bArr17[c5];
                                Object[] objArr511111 = new Object[1];
                                p(b311114, b311115, (byte) (b311115 | 43), objArr511111);
                                String str2115 = (String) objArr511111[0];
                                Object[] objArr511112 = new Object[1];
                                q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr511112);
                                objArr10 = (Object[]) cls11110.getMethod(str2115, Class.forName((String) objArr511112[0]), cls, cls).invoke(null, objArr411114);
                                if (applicationContext2 != null) {
                                    objE12 = e.e(1251903164);
                                    if (objE12 == null) {
                                        int i11114 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                                        int doubleTapTimeout9 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18;
                                        char cIndexOf11 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                        byte length14 = (byte) $$a.length;
                                        byte b311116 = (byte) (length14 - 4);
                                        Object[] objArr511113 = new Object[1];
                                        o(length14, b311116, (byte) (b311116 - 1), objArr511113);
                                        objE12 = e.a(i11114, doubleTapTimeout9, cIndexOf11, -319111259, false, (String) objArr511113[0], null);
                                    }
                                    ((Field) objE12).set(null, objArr10);
                                    Long lValueOf114 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE13 = e.e(1249132601);
                                    if (objE13 == null) {
                                        int maximumDrawingCacheSize9 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                        int i11115 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1)) + 18;
                                        char c1116 = (char) (3186 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                                        byte b311117 = (byte) ($$b & 1);
                                        byte b311118 = (byte) (b311117 - 1);
                                        Object[] objArr511114 = new Object[1];
                                        o(b311117, b311118, (byte) (b311118 - 1), objArr511114);
                                        objE13 = e.a(maximumDrawingCacheSize9, i11115, c1116, -334464736, false, (String) objArr511114[0], null);
                                    }
                                    ((Field) objE13).set(null, lValueOf114);
                                }
                                objArr11 = objArr10;
                            } else {
                                Object[] objArr411115 = new Object[1];
                                l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", 25 - ImageFormat.getBitsPerPixel(0), objArr411115);
                                Class<?> cls11111 = Class.forName(((String) objArr411115[0]).intern());
                                Object[] objArr411116 = new Object[1];
                                l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18, objArr411116);
                                applicationContext2 = (Context) cls11111.getMethod(((String) objArr411116[0]).intern(), null).invoke(null, null);
                                if (applicationContext2 != null) {
                                    if (applicationContext2 instanceof ContextWrapper) {
                                        applicationContext2 = applicationContext2.getApplicationContext();
                                    } else {
                                        applicationContext2 = applicationContext2.getApplicationContext();
                                    }
                                }
                                Object[] objArr411117 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1828452449};
                                byte[] bArr18 = $$d;
                                Object[] objArr511115 = new Object[1];
                                p((byte) 79, bArr18[c10], (byte) (-bArr18[18]), objArr511115);
                                Class<?> cls11112 = Class.forName((String) objArr511115[0]);
                                byte b311119 = (byte) ($$e | 26);
                                byte b3111110 = bArr18[c5];
                                Object[] objArr511116 = new Object[1];
                                p(b311119, b3111110, (byte) (b3111110 | 43), objArr511116);
                                String str2116 = (String) objArr511116[0];
                                Object[] objArr511117 = new Object[1];
                                q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr511117);
                                objArr10 = (Object[]) cls11112.getMethod(str2116, Class.forName((String) objArr511117[0]), cls, cls).invoke(null, objArr411117);
                                if (applicationContext2 != null) {
                                    objE12 = e.e(1251903164);
                                    if (objE12 == null) {
                                        int i11116 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                                        int doubleTapTimeout10 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18;
                                        char cIndexOf12 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                        byte length15 = (byte) $$a.length;
                                        byte b3111111 = (byte) (length15 - 4);
                                        Object[] objArr511118 = new Object[1];
                                        o(length15, b3111111, (byte) (b3111111 - 1), objArr511118);
                                        objE12 = e.a(i11116, doubleTapTimeout10, cIndexOf12, -319111259, false, (String) objArr511118[0], null);
                                    }
                                    ((Field) objE12).set(null, objArr10);
                                    Long lValueOf115 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE13 = e.e(1249132601);
                                    if (objE13 == null) {
                                        int maximumDrawingCacheSize10 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                        int i11117 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1)) + 18;
                                        char c1117 = (char) (3186 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                                        byte b3111112 = (byte) ($$b & 1);
                                        byte b3111113 = (byte) (b3111112 - 1);
                                        Object[] objArr511119 = new Object[1];
                                        o(b3111112, b3111113, (byte) (b3111113 - 1), objArr511119);
                                        objE13 = e.a(maximumDrawingCacheSize10, i11117, c1117, -334464736, false, (String) objArr511119[0], null);
                                    }
                                    ((Field) objE13).set(null, lValueOf115);
                                }
                                objArr11 = objArr10;
                            }
                        } else {
                            Object[] objArr411118 = new Object[1];
                            l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", 25 - ImageFormat.getBitsPerPixel(0), objArr411118);
                            Class<?> cls11113 = Class.forName(((String) objArr411118[0]).intern());
                            Object[] objArr411119 = new Object[1];
                            l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18, objArr411119);
                            applicationContext2 = (Context) cls11113.getMethod(((String) objArr411119[0]).intern(), null).invoke(null, null);
                            if (applicationContext2 != null) {
                                if (applicationContext2 instanceof ContextWrapper) {
                                    applicationContext2 = applicationContext2.getApplicationContext();
                                } else {
                                    applicationContext2 = applicationContext2.getApplicationContext();
                                }
                            }
                            Object[] objArr4111110 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1828452449};
                            byte[] bArr19 = $$d;
                            Object[] objArr5111110 = new Object[1];
                            p((byte) 79, bArr19[c10], (byte) (-bArr19[18]), objArr5111110);
                            Class<?> cls11114 = Class.forName((String) objArr5111110[0]);
                            byte b3111114 = (byte) ($$e | 26);
                            byte b3111115 = bArr19[c5];
                            Object[] objArr5111111 = new Object[1];
                            p(b3111114, b3111115, (byte) (b3111115 | 43), objArr5111111);
                            String str2117 = (String) objArr5111111[0];
                            Object[] objArr5111112 = new Object[1];
                            q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr5111112);
                            objArr10 = (Object[]) cls11114.getMethod(str2117, Class.forName((String) objArr5111112[0]), cls, cls).invoke(null, objArr4111110);
                            if (applicationContext2 != null) {
                                objE12 = e.e(1251903164);
                                if (objE12 == null) {
                                    int i11118 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                                    int doubleTapTimeout11 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18;
                                    char cIndexOf13 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                    byte length16 = (byte) $$a.length;
                                    byte b3111116 = (byte) (length16 - 4);
                                    Object[] objArr5111113 = new Object[1];
                                    o(length16, b3111116, (byte) (b3111116 - 1), objArr5111113);
                                    objE12 = e.a(i11118, doubleTapTimeout11, cIndexOf13, -319111259, false, (String) objArr5111113[0], null);
                                }
                                ((Field) objE12).set(null, objArr10);
                                Long lValueOf116 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE13 = e.e(1249132601);
                                if (objE13 == null) {
                                    int maximumDrawingCacheSize11 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                    int i11119 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1)) + 18;
                                    char c1118 = (char) (3186 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                                    byte b3111117 = (byte) ($$b & 1);
                                    byte b3111118 = (byte) (b3111117 - 1);
                                    Object[] objArr5111114 = new Object[1];
                                    o(b3111117, b3111118, (byte) (b3111118 - 1), objArr5111114);
                                    objE13 = e.a(maximumDrawingCacheSize11, i11119, c1118, -334464736, false, (String) objArr5111114[0], null);
                                }
                                ((Field) objE13).set(null, lValueOf116);
                            }
                            objArr11 = objArr10;
                        }
                        i18 = ((int[]) objArr11[1])[0];
                        i19 = ((int[]) objArr11[0])[0];
                        if (i19 == i18) {
                            objArr12 = new Object[]{new int[]{i12110}, new int[]{i12111}, str2110, new int[1]};
                            int i111110 = ((int[]) objArr11[3])[0];
                            int i121110 = ((int[]) objArr11[0])[0];
                            int i121111 = ((int[]) objArr11[1])[0];
                            String str2118 = (String) objArr11[2];
                            int i121112 = ~((~System.identityHashCode(this)) | 784561045);
                            int i121113 = i111110 + ((37970064 | i121112) * (-374)) + 1991462838 + ((i121112 | 746590981) * 374);
                            int i121114 = (i121113 << 13) ^ i121113;
                            int i121115 = i121114 ^ (i121114 >>> 17);
                            ((int[]) objArr12[3])[0] = i121115 ^ (i121115 << 5);
                            c11 = 0;
                        } else {
                            int[] iArr14 = new int[i19];
                            int i121116 = i19 - 1;
                            iArr14[i121116] = 1;
                            Toast.makeText((Context) null, iArr14[((i19 * i121116) % 2) - 1], 1).show();
                            objArr12 = new Object[]{new int[]{i12118}, new int[]{i12119}, str2111, new int[1]};
                            int i121117 = ((int[]) objArr11[3])[0];
                            int i121118 = ((int[]) objArr11[0])[0];
                            int i121119 = ((int[]) objArr11[1])[0];
                            String str2119 = (String) objArr11[2];
                            int iIdentityHashCode111 = System.identityHashCode(this);
                            int i131110 = i121117 + (-802702600) + (((~((-543505030) | iIdentityHashCode111)) | (-184208416)) * (-964)) + (((~((~iIdentityHashCode111) | (-543505030))) | 537211520) * (-964));
                            int i131111 = (i131110 << 13) ^ i131110;
                            int i131112 = i131111 ^ (i131111 >>> 17);
                            c11 = 0;
                            ((int[]) objArr12[3])[0] = i131112 ^ (i131112 << 5);
                        }
                        Object[] objArr61110 = objArr12;
                        Intrinsics.checkNotNullParameter(publicKey, ResidentOffersDataFactory.EMPTY_STRING);
                        Object[] objArr61111 = new Object[1];
                        l("絿币ዚ\ue312毒⬌\ue941땶쁎舂\ue941땶", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 12, objArr61111);
                        String strIntern17 = ((String) objArr61111[c11]).intern();
                        Object[] objArr61112 = new Object[1];
                        l("ữ⡟곯휂싩㚊혳躾ꌔⰹ뫀痱ဋᲈ陶\ud8c0쀤ꠁ閾\u0bff瘧弑䭡↻恝╃쨓弄ῤﾖ旈\uf6ba㽙峟뎀ꬔ噀Ⰷ", 38 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr61112);
                        String strConcat13 = strIntern17.concat(((String) objArr61112[c11]).intern());
                        int i131113 = ((int[]) objArr7[3])[c11];
                        int i131114 = i131113 * i131113;
                        int i131115 = -(341470784 * i131113);
                        int i131116 = ((i131114 | i131115) << 1) - (i131114 ^ i131115);
                        int i131117 = -(i131113 * (-397460496));
                        int i131118 = (i131116 & i131117) + (i131117 | i131116);
                        int i131119 = (i131118 ^ 690025024) + ((690025024 & i131118) << 1);
                        int i141110 = (i131119 - (~((((i131119 >> 18) - 32767) / 16384) + 1))) - 1;
                        int i141111 = i131119 >> 20;
                        int i141112 = (((i141111 | (-8191)) << 1) - (i141111 ^ (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                        int i141113 = (-(i141110 ^ ((i141112 & 1) + (i141112 | 1)))) + 5;
                        int i141114 = ((i141113 >> 24) - 511) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                        int i141115 = (i141114 ^ 1) + ((i141114 & 1) << 1);
                        Cipher cipher4 = Cipher.getInstance(strConcat13.substring(111600 / ((i141113 & (-((i141115 & 1) + (i141115 | 1)))) * 1860)));
                        Object[] objArr61113 = new Object[1];
                        l("쉝镈絿币얫න䳼\udb05", 7 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr61113);
                        String strIntern18 = ((String) objArr61113[0]).intern();
                        Object[] objArr61114 = new Object[1];
                        l("떏\uedeb\udaef\ue921㝂ჱ慶\uf32e", View.MeasureSpec.getSize(0) + 7, objArr61114);
                        String strConcat14 = strIntern18.concat(((String) objArr61114[0]).intern());
                        int i141116 = ((int[]) objArr5[9])[0];
                        int i141117 = i141116 * i141116;
                        int i141118 = -(393456416 * i141116);
                        int i141119 = ((i141117 | i141118) << 1) - (i141117 ^ i141118);
                        int i151110 = -(i141116 * (-1905175960));
                        int i151111 = (((i141119 | i151110) << 1) - (i151110 ^ i141119)) - (-2035648016);
                        int i151112 = i151111 >> 26;
                        int i151113 = (((i151112 ^ SignalFilter.MIN_RSSI) + ((i151112 & SignalFilter.MIN_RSSI) << 1)) / 64) + 1;
                        int i151114 = -((((i151111 | i151113) << 1) - (i151113 ^ i151111)) ^ ((((i151111 >> 19) - 16383) / 8192) + 1));
                        int i151115 = (i151114 ^ 7) + ((i151114 & 7) << 1);
                        int i151116 = i151115 >> 27;
                        int i151117 = ((i151116 ^ (-63)) + ((i151116 & (-63)) << 1)) / 32;
                        String strSubstring7 = strConcat14.substring(38192 / (((-(((i151117 & 1) + (i151117 | 1)) + 1)) & i151115) * 682));
                        Object[] objArr61115 = new Object[1];
                        l("䁧羽떤㬹풦ⱔﾷؐ籉\ue5d6庙ች", 12 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr61115);
                        String strIntern19 = ((String) objArr61115[0]).intern();
                        Object[] objArr61116 = new Object[1];
                        k(new int[]{1629105725, 468800284}, (Process.myTid() >> 22) + 4, objArr61116);
                        String strConcat15 = strIntern19.concat(((String) objArr61116[0]).intern());
                        int i151118 = ((int[]) objArr2[2])[0];
                        int i151119 = i151118 * i151118;
                        int i161110 = -(1031498014 * i151118);
                        int i161111 = (i151119 & i161110) + (i151119 | i161110);
                        int i161112 = -(i151118 * (-403931556));
                        int i161113 = ((i161111 | i161112) << 1) - (i161112 ^ i161111);
                        int i161114 = ((i161113 | 1449023881) << 1) - (1449023881 ^ i161113);
                        int i161115 = i161114 >> 21;
                        int i161116 = ((i161115 ^ (-4095)) + ((i161115 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED;
                        int i161117 = (i161116 & 1) + (i161116 | 1);
                        int i161118 = -(((((i161114 >> 24) - 511) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) + 1) ^ ((i161114 ^ i161117) + ((i161117 & i161114) << 1)));
                        int i161119 = ((i161118 | 4) << 1) - (i161118 ^ 4);
                        int i171110 = (((i161119 >> 26) + SignalFilter.MIN_RSSI) / 64) + 1;
                        String strSubstring8 = strConcat15.substring(66624 / ((i161119 & (-((i171110 & 1) + (i171110 | 1)))) * 1388));
                        Object[] objArr61117 = new Object[1];
                        l("떏\uedeb\udaef\ue921㝂ჱ慶\uf32e", 6 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr61117);
                        cipher4.init(1, publicKey, new OAEPParameterSpec(strSubstring7, strSubstring8, new MGF1ParameterSpec(((String) objArr61117[0]).intern()), PSource.PSpecified.DEFAULT));
                        String strEncodeToString4 = Base64.encodeToString(bArr, 2);
                        Intrinsics.checkNotNullExpressionValue(strEncodeToString4, ResidentOffersDataFactory.EMPTY_STRING);
                        byte[] bytes4 = strEncodeToString4.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes4, ResidentOffersDataFactory.EMPTY_STRING);
                        hex = HexUtils.toHex(cipher4.doFinal(bytes4));
                        Object[] objArr61118 = new Object[1];
                        l("౨黜풦ⱔ鏄ꤳ\ue500撢풦ⱔ庙ች", 12 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr61118);
                        String strIntern110 = ((String) objArr61118[0]).intern();
                        int[] iArr15 = new int[i11];
                        // fill-array-data instruction
                        iArr15[0] = -862544307;
                        iArr15[1] = 1373444270;
                        iArr15[2] = -445489418;
                        iArr15[3] = -1356875217;
                        iArr15[4] = 1980912410;
                        iArr15[5] = 680206097;
                        iArr15[6] = 1980912410;
                        iArr15[7] = 680206097;
                        iArr15[8] = 1228932375;
                        iArr15[9] = -1782067848;
                        iArr15[10] = -1971765870;
                        iArr15[11] = 180823384;
                        iArr15[12] = 231222909;
                        iArr15[13] = -1207243624;
                        iArr15[14] = 1980912410;
                        iArr15[15] = 680206097;
                        iArr15[16] = 1980912410;
                        iArr15[17] = 680206097;
                        iArr15[18] = -1677388011;
                        iArr15[19] = 1130286233;
                        iArr15[20] = 856867710;
                        iArr15[21] = 1745891698;
                        iArr15[22] = 1980912410;
                        iArr15[23] = 680206097;
                        iArr15[24] = -1145204464;
                        iArr15[25] = -600811247;
                        Object[] objArr61119 = new Object[1];
                        k(iArr15, 50 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr61119);
                        String strConcat16 = strIntern110.concat(((String) objArr61119[0]).intern());
                        int i171111 = ((int[]) objArr4129[3])[0];
                        int i171112 = i171111 * i171111;
                        int i171113 = -(902732634 * i171111);
                        int i171114 = (i171112 ^ i171113) + ((i171112 & i171113) << 1);
                        int i171115 = -(i171111 * (-1493028972));
                        int i171116 = ((i171114 | i171115) << 1) - (i171115 ^ i171114);
                        int i171117 = ((i171116 | (-588833455)) << 1) - (i171116 ^ (-588833455));
                        int i171118 = i171117 >> 20;
                        int i171119 = (((i171118 & (-8191)) + (i171118 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) + 1;
                        int i181110 = (i171117 & i171119) + (i171119 | i171117);
                        int i181111 = i171117 >> 21;
                        int i181112 = ((i181111 & (-4095)) + (i181111 | (-4095))) / RecyclerView.n.FLAG_MOVED;
                        int i181113 = -(i181110 ^ (((i181112 | 1) << 1) - (i181112 ^ 1)));
                        int i181114 = (i181113 & 6) + (i181113 | 6);
                        int i181115 = i181114 >> 28;
                        int i181116 = ((i181115 & (-31)) + (i181115 | (-31))) / 16;
                        int i181117 = (i181116 ^ 1) + ((i181116 & 1) << 1);
                        int i181118 = 4486104 / (((-((i181117 ^ 1) + ((i181117 & 1) << 1))) & i181114) * 1806);
                        int i181119 = ((int[]) objArr61110[3])[0];
                        int i191110 = i181119 * i181119;
                        int i191111 = -(861628301 * i181119);
                        int i191112 = ((((i191110 | i191111) << 1) - (i191110 ^ i191111)) - (~(-(i181119 * (-128643461))))) - (-1281021967);
                        int i191113 = i191112 >> 18;
                        int i191114 = ((i191113 ^ (-32767)) + ((i191113 & (-32767)) << 1)) / 16384;
                        int i191115 = (i191114 & 1) + (i191114 | 1);
                        int i191116 = (i191112 & i191115) + (i191115 | i191112);
                        int i191117 = ((i191112 >> 17) - 65535) / 32768;
                        int i191118 = -(i191116 ^ ((i191117 & 1) + (i191117 | 1)));
                        int i191119 = ((i191118 | 3) << 1) - (i191118 ^ 3);
                        int i207 = i191119 >> 25;
                        int i208 = ((i207 & (-255)) + (i207 | (-255))) / 128;
                        Intrinsics.checkNotNullExpressionValue(hex, strConcat16.substring(i181118 + ((-1251828) / (((-(((i208 & 1) + (i208 | 1)) + 1)) & i191119) * 1038))));
                        i20 = g + 101;
                        i = i20 % 128;
                        if (i20 % 2 == 0) {
                            return hex;
                        }
                        throw null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add((String) objArr3[5]);
                    arrayList4.add((String) objArr3[3]);
                    arrayList4.add((String) objArr3[c4]);
                    arrayList4.add((String) objArr3[1]);
                    arrayList4.add((String) objArr3[0]);
                    arrayList4.add((String) objArr3[c3]);
                    arrayList4.add((String) objArr3[2]);
                    throw null;
                } catch (Exception unused4) {
                    throw new RuntimeException();
                }
                Long lValueOf21 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE20 = e.e(-1809090998);
                if (objE20 == null) {
                    int iNormalizeMetaState8 = KeyEvent.normalizeMetaState(0) + 1293;
                    int minimumFlingVelocity6 = 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    char cResolveSizeAndState5 = (char) View.resolveSizeAndState(0, 0, 0);
                    byte length17 = (byte) $$a.length;
                    byte b47 = (byte) (length17 - 4);
                    Object[] objArr75 = new Object[1];
                    o(length17, b47, (byte) (b47 - 1), objArr75);
                    objE20 = e.a(iNormalizeMetaState8, minimumFlingVelocity6, cResolveSizeAndState5, 844058451, false, (String) objArr75[0], null);
                }
                ((Field) objE20).set(null, lValueOf21);
                i3 = ((int[]) objArr[1])[0];
                i4 = ((int[]) objArr[0])[0];
                if (i4 == i3) {
                    objArr2 = new Object[]{new int[]{i29}, new int[]{i30}, new int[1]};
                    int i210 = ((int[]) objArr[2])[0];
                    int i211 = ((int[]) objArr[0])[0];
                    int i310 = ((int[]) objArr[1])[0];
                    int i311 = ~((~((int) SystemClock.uptimeMillis())) | (-466754704));
                    int i312 = i210 + ((((-1071381760) | i311) * (-970)) - 1647394292) + ((i311 | 604627056) * 970);
                    int i313 = (i312 << 13) ^ i312;
                    int i314 = i313 ^ (i313 >>> 17);
                    ((int[]) objArr2[2])[0] = i314 ^ (i314 << 5);
                    i5 = 0;
                } else {
                    int[] iArr16 = new int[i4];
                    int i315 = i4 - 1;
                    iArr16[i315] = 1;
                    Toast.makeText((Context) null, iArr16[((i4 * i315) % 2) - 1], 1).show();
                    objArr2 = new Object[]{new int[]{i37}, new int[]{i38}, new int[1]};
                    int i316 = ((int[]) objArr[2])[0];
                    int i317 = ((int[]) objArr[0])[0];
                    int i318 = ((int[]) objArr[1])[0];
                    int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
                    int i319 = ~iElapsedRealtime2;
                    int i416 = i316 + (((~(i319 | (-402405607))) | (~((-985924948) | i319)) | 314835010) * (-397)) + 1559488004 + ((iElapsedRealtime2 | (-758660534)) * 397);
                    int i417 = (i416 << 13) ^ i416;
                    int i418 = i417 ^ (i417 >>> 17);
                    i5 = 0;
                    ((int[]) objArr2[2])[0] = i418 ^ (i418 << 5);
                }
                objE = e.e(-985596756);
                if (objE == null) {
                    int iLastIndexOf3 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1218;
                    int iLastIndexOf4 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i5, i5) + 20;
                    char cLastIndexOf2 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i5) + 1);
                    byte b48 = (byte) i5;
                    byte b121 = b48;
                    int i419 = i5;
                    Object[] objArr220 = new Object[1];
                    o(b48, b121, (byte) (b121 - 1), objArr220);
                    objE = e.a(iLastIndexOf3, iLastIndexOf4, cLastIndexOf2, 1663354293, false, (String) objArr220[i419], null);
                }
                j2 = ((Field) objE).getLong(null);
                c3 = 6;
                c4 = 7;
                i10 = 4;
                Object[] objArr76 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, 954572824};
                objE2 = e.e(249143945);
                if (objE2 == null) {
                    int iAlpha2 = Color.alpha(0) + 1217;
                    int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(0, 0) + 19;
                    char cCombineMeasuredStates2 = (char) View.combineMeasuredStates(0, 0);
                    byte b49 = (byte) ($$b & 1);
                    byte b410 = (byte) (b49 - 1);
                    Object[] objArr77 = new Object[1];
                    o(b49, b410, (byte) (b410 - 1), objArr77);
                    objE2 = e.a(iAlpha2, iMakeMeasureSpec3, cCombineMeasuredStates2, -1463968880, false, (String) objArr77[0], new Class[]{cls, cls, cls});
                }
                objArr3 = (Object[]) ((Method) objE2).invoke(null, objArr76);
                objE3 = e.e(-981902672);
                if (objE3 == null) {
                    int i209 = 1218 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    int offsetAfter2 = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                    char mode14 = (char) View.MeasureSpec.getMode(0);
                    byte length18 = (byte) $$a.length;
                    byte b411 = (byte) (length18 - 4);
                    Object[] objArr78 = new Object[1];
                    o(length18, b411, (byte) (b411 - 1), objArr78);
                    objE3 = e.a(i209, offsetAfter2, mode14, 1662870441, false, (String) objArr78[0], null);
                }
                ((Field) objE3).set(null, objArr3);
            } catch (Exception unused5) {
                throw new RuntimeException();
            }
            Object[] objArr79 = new Object[i2];
            objArr79[1] = -1713476448;
            objArr79[r1] = Integer.valueOf(iIntValue);
            Object objE21 = e.e(1971195958);
            if (objE21 == null) {
                int iResolveSize8 = 1293 - View.resolveSize(0, 0);
                int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 20;
                char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                byte b50 = (byte) ($$b & 1);
                byte b51 = (byte) (b50 - 1);
                Object[] objArr80 = new Object[1];
                o(b50, b51, (byte) (b51 - 1), objArr80);
                objE21 = e.a(iResolveSize8, gidForName, fadingEdgeLength, -753260241, false, (String) objArr80[0], new Class[]{cls, cls});
            }
            objArr = (Object[]) ((Method) objE21).invoke(null, objArr79);
            Object objE22 = e.e(-1812785082);
            if (objE22 == null) {
                int doubleTapTimeout12 = 1293 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 20;
                char offsetBefore = (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                byte b52 = (byte) 0;
                byte b53 = b52;
                Object[] objArr81 = new Object[1];
                o(b52, b53, (byte) (b53 - 1), objArr81);
                objE22 = e.a(doubleTapTimeout12, packedPositionChild, offsetBefore, 899096927, false, (String) objArr81[0], null);
            }
            ((Field) objE22).set(null, objArr);
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 != null) {
                throw cause2;
            }
            throw th3;
        }
        iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
    }

    @NotNull
    public static String e(@Nullable String str, @NotNull Object... objArr) throws Throwable {
        Object obj;
        Intrinsics.checkNotNullParameter(objArr, ResidentOffersDataFactory.EMPTY_STRING);
        if (str == null) {
            int i2 = g + 41;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                Object[] objArr2 = new Object[1];
                k(new int[]{-388669085, -610546989}, 4 % (ViewConfiguration.getScrollBarSize() / 31), objArr2);
                obj = objArr2[0];
            } else {
                Object[] objArr3 = new Object[1];
                k(new int[]{-388669085, -610546989}, 4 - (ViewConfiguration.getScrollBarSize() >> 8), objArr3);
                obj = objArr3[0];
            }
            str = ((String) obj).intern();
        }
        String str2 = str;
        Intrinsics.checkNotNull(str2);
        Object[] objArr4 = new Object[1];
        l("뛋ﾖ", 2 - (KeyEvent.getMaxKeyCode() >> 16), objArr4);
        String strIntern = ((String) objArr4[0]).intern();
        Object[] objArr5 = new Object[1];
        l("仄\uec80", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2, objArr5);
        String strReplace$default = StringsKt.replace$default(str2, strIntern, ((String) objArr5[0]).intern(), false, 4, (Object) null);
        if (objArr.length == 0) {
            int i3 = (g + 5) % 128;
            i = i3;
            g = (i3 + 7) % 128;
            return strReplace$default;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.ENGLISH;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str3 = String.format(locale, strReplace$default, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str3, ResidentOffersDataFactory.EMPTY_STRING);
        return str3;
    }

    @NotNull
    public final synchronized Log4keysReport a(@Nullable String str) {
        try {
            File file = new File(str);
            try {
                if (file.isDirectory()) {
                    Log4keysReport log4keysReport = new Log4keysReport();
                    File[] fileArrListFiles = file.listFiles();
                    Intrinsics.checkNotNullExpressionValue(fileArrListFiles, ResidentOffersDataFactory.EMPTY_STRING);
                    for (File file2 : fileArrListFiles) {
                        log4keysReport.uris.add(file2.getAbsolutePath());
                        Log4KeysLogger log4KeysLogger = c;
                        StringBuilder sb = new StringBuilder();
                        Object[] objArr = new Object[1];
                        l("쀰\udafaꔊ\uf6a4\udda1\ud872", 5 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr);
                        sb.append(((String) objArr[0]).intern());
                        sb.append(file2.getAbsolutePath());
                        log4KeysLogger.debug(sb.toString());
                    }
                    int i2 = g + 55;
                    i = i2 % 128;
                    if (i2 % 2 == 0) {
                        return log4keysReport;
                    }
                    throw null;
                }
                Log4keysReport log4keysReport2 = new Log4keysReport();
                int i3 = g + 87;
                i = i3 % 128;
                if (i3 % 2 == 0) {
                    return log4keysReport2;
                }
                throw null;
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    public static void e(@NotNull File file) throws Throwable {
        Intrinsics.checkNotNullParameter(file, ResidentOffersDataFactory.EMPTY_STRING);
        if (file.exists()) {
            int i2 = g + 91;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 49 / 0;
                if (!file.isFile()) {
                    if (!file.delete()) {
                        i = (g + 11) % 128;
                        StringBuilder sb = new StringBuilder();
                        Object[] objArr = new Object[1];
                        l("豗쓇殐姈蛣磦ဵࣇํ㩧㰨ꩾດ鞧㑚稟ܾ㱷煫∗उᓟ樦រ瘀阝ဵࣇア钂쉣禯泰䞨窏\uf847齌임阒\ue171脤ᝏ\u2efeꚀ络넝殐姈ݠḲ쀰\udafaꔊ\uf6a4リ飍\udbb6樾", ((Process.getThreadPriority(0) + 20) >> 6) + 57, objArr);
                        sb.append(((String) objArr[0]).intern());
                        sb.append(file.getAbsolutePath());
                        sb.append(']');
                        throw new IllegalStateException(sb.toString().toString());
                    }
                }
            } else if (!file.isFile()) {
                if (!file.delete()) {
                    i = (g + 11) % 128;
                    StringBuilder sb2 = new StringBuilder();
                    Object[] objArr2 = new Object[1];
                    l("豗쓇殐姈蛣磦ဵࣇํ㩧㰨ꩾດ鞧㑚稟ܾ㱷煫∗उᓟ樦រ瘀阝ဵࣇア钂쉣禯泰䞨窏\uf847齌임阒\ue171脤ᝏ\u2efeꚀ络넝殐姈ݠḲ쀰\udafaꔊ\uf6a4リ飍\udbb6樾", ((Process.getThreadPriority(0) + 20) >> 6) + 57, objArr2);
                    sb2.append(((String) objArr2[0]).intern());
                    sb2.append(file.getAbsolutePath());
                    sb2.append(']');
                    throw new IllegalStateException(sb2.toString().toString());
                }
            }
        }
        i = (g + 109) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0a6f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0ad9  */
    /* JADX WARN: Code duplicated, block: B:121:0x0b5e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0c7e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0cf5  */
    /* JADX WARN: Code duplicated, block: B:139:0x0d57  */
    /* JADX WARN: Code duplicated, block: B:140:0x0d9a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0db2  */
    /* JADX WARN: Code duplicated, block: B:145:0x0e2f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0ec5  */
    /* JADX WARN: Code duplicated, block: B:157:0x0fd8  */
    /* JADX WARN: Code duplicated, block: B:159:0x101b  */
    /* JADX WARN: Code duplicated, block: B:161:0x1029  */
    /* JADX WARN: Code duplicated, block: B:163:0x102d  */
    /* JADX WARN: Code duplicated, block: B:168:0x103a  */
    /* JADX WARN: Code duplicated, block: B:169:0x103f  */
    /* JADX WARN: Code duplicated, block: B:174:0x10c9  */
    /* JADX WARN: Code duplicated, block: B:176:0x10d2  */
    /* JADX WARN: Code duplicated, block: B:181:0x112f  */
    /* JADX WARN: Code duplicated, block: B:188:0x1189  */
    /* JADX WARN: Code duplicated, block: B:190:0x1202  */
    /* JADX WARN: Code duplicated, block: B:88:0x0858  */
    @Nullable
    public final byte[] a() throws Throwable {
        int i2;
        Object[] objArr;
        double d2;
        Object[] objArr2;
        Object[] objArr3;
        int i3;
        int i4;
        Object[] objArr4;
        int i5;
        Object objE;
        long j2;
        Object[] objArr5;
        Object objE2;
        Object objE3;
        int i10;
        int i11;
        Object[] objArr6;
        int i12;
        Object objE4;
        long j3;
        Context applicationContext;
        Object[] objArr7;
        Object[] objArr8;
        Object objE5;
        Object objE6;
        int i13;
        int i14;
        int i15;
        Object[] objArr9;
        int i16;
        char c2;
        i = (g + 125) % 128;
        Object[] objArr10 = new Object[1];
        l("恝╃贳㲳깦飁⢈뗥ྃ肱\udd59\ue603顺ラ㑚稟\ue8ff\uea09\udb31湻ಈ庭", 22 - (Process.myPid() >> 22), objArr10);
        String strIntern = ((String) objArr10[0]).intern();
        Object[] objArr11 = new Object[1];
        l("ᎃꚀ\uee64腗⊁䚳쳱ꀎ⣢渍\u0babݙ\ue8e3憪齿髱", Color.blue(0) + 15, objArr11);
        String strIntern2 = ((String) objArr11[0]).intern();
        Object[] objArr12 = new Object[1];
        l("ꩾ\ua7dd굈✽ﴹ䂔恝╃诿뉢劳\uf21f靿홾쒾\uddac", 17 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr12);
        String strIntern3 = ((String) objArr12[0]).intern();
        Object[] objArr13 = new Object[1];
        l("掚ꋉᇷ쇖Ѱ覽藙䖕豨廿ᰛ뽈듍泘㰨ꩾ", ExpandableListView.getPackedPositionType(0L) + 16, objArr13);
        String strIntern4 = ((String) objArr13[0]).intern();
        Object objE7 = e.e(-985596756);
        if (objE7 == null) {
            int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 1217;
            int iResolveSize = 19 - View.resolveSize(0, 0);
            char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
            byte b2 = (byte) 0;
            byte b3 = b2;
            Object[] objArr14 = new Object[1];
            o(b2, b3, (byte) (b3 - 1), objArr14);
            objE7 = e.a(touchSlop, iResolveSize, cIndexOf, 1663354293, false, (String) objArr14[0], null);
        }
        long j4 = ((Field) objE7).getLong(null);
        Class cls = Integer.TYPE;
        if (j4 != -1 && j4 + 1850 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object objE8 = e.e(-981902672);
            if (objE8 == null) {
                int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1217;
                int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 20;
                char touchSlop2 = (char) (ViewConfiguration.getTouchSlop() >> 8);
                byte length = (byte) $$a.length;
                i2 = 2;
                byte b4 = (byte) (length - 4);
                c2 = 3;
                Object[] objArr15 = new Object[1];
                o(length, b4, (byte) (b4 - 1), objArr15);
                objE8 = e.a(jumpTapTimeout, bitsPerPixel, touchSlop2, 1662870441, false, (String) objArr15[0], null);
            } else {
                i2 = 2;
                c2 = 3;
            }
            Object[] objArr16 = (Object[]) ((Field) objE8).get(null);
            objArr = new Object[10];
            objArr[4] = new int[]{i};
            objArr[r12] = new int[]{i};
            objArr[9] = new int[1];
            int i17 = ((int[]) objArr16[4])[0];
            int i18 = ((int[]) objArr16[8])[0];
            String str = (String) objArr16[5];
            String str2 = (String) objArr16[c2];
            String str3 = (String) objArr16[7];
            String str4 = (String) objArr16[1];
            String str5 = (String) objArr16[0];
            String str6 = (String) objArr16[6];
            String str7 = (String) objArr16[i2];
            objArr[5] = str;
            objArr[c2] = str2;
            objArr[7] = str3;
            objArr[1] = str4;
            objArr[0] = str5;
            objArr[6] = str6;
            objArr[i2] = str7;
            int iIdentityHashCode = System.identityHashCode(this);
            int i19 = (~((-393864409) | iIdentityHashCode)) | 57237640;
            int i20 = (((383603874 + (i19 * 992)) + ((i19 | (~((~iIdentityHashCode) | 931131386))) * (-496))) + ((iIdentityHashCode | 594504618) * 496)) - 1734852177;
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr[9])[0] = i22 ^ (i22 << 5);
        } else {
            i2 = 2;
            try {
                Object[] objArr17 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -1734852177};
                Object objE9 = e.e(249143945);
                if (objE9 == null) {
                    int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 1217;
                    int trimmedLength = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                    byte b5 = (byte) ($$b & 1);
                    byte b10 = (byte) (b5 - 1);
                    Object[] objArr18 = new Object[1];
                    o(b5, b10, (byte) (b10 - 1), objArr18);
                    objE9 = e.a(iNormalizeMetaState, trimmedLength, cCombineMeasuredStates, -1463968880, false, (String) objArr18[0], new Class[]{cls, cls, cls});
                }
                objArr = (Object[]) ((Method) objE9).invoke(null, objArr17);
                Object objE10 = e.e(-981902672);
                if (objE10 == null) {
                    int maximumDrawingCacheSize = 1217 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 19;
                    char c3 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    byte length2 = (byte) $$a.length;
                    byte b11 = (byte) (length2 - 4);
                    Object[] objArr19 = new Object[1];
                    o(length2, b11, (byte) (b11 - 1), objArr19);
                    objE10 = e.a(maximumDrawingCacheSize, maxKeyCode, c3, 1662870441, false, (String) objArr19[0], null);
                }
                ((Field) objE10).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE11 = e.e(-985596756);
                    if (objE11 == null) {
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 1217;
                        int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19;
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        Object[] objArr20 = new Object[1];
                        o(b12, b13, (byte) (b13 - 1), objArr20);
                        objE11 = e.a(scrollBarSize, minimumFlingVelocity, cLastIndexOf, 1663354293, false, (String) objArr20[0], null);
                    }
                    ((Field) objE11).set(null, lValueOf);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        int i23 = ((int[]) objArr[r12])[0];
        int i24 = ((int[]) objArr[4])[0];
        if (i24 == i23) {
            Object[] objArr21 = new Object[10];
            objArr21[4] = new int[]{i};
            objArr21[r12] = new int[]{i};
            objArr21[9] = new int[1];
            int i25 = ((int[]) objArr[9])[0];
            int i26 = ((int[]) objArr[4])[0];
            int i27 = ((int[]) objArr[r12])[0];
            String str8 = (String) objArr[5];
            String str9 = (String) objArr[3];
            String str10 = (String) objArr[7];
            String str11 = (String) objArr[1];
            String str12 = (String) objArr[0];
            String str13 = (String) objArr[6];
            String str14 = (String) objArr[i2];
            objArr21[5] = str8;
            objArr21[3] = str9;
            objArr21[7] = str10;
            objArr21[1] = str11;
            objArr21[0] = str12;
            objArr21[6] = str13;
            objArr21[i2] = str14;
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i28 = ~iIdentityHashCode2;
            int i29 = 1386379350 + (((~((-10604488) | i28)) | 8454210) * (-1188));
            int i30 = (~(iIdentityHashCode2 | 10604487)) | 8454210;
            int i31 = ~(998973514 | i28);
            int i32 = i25 + i29 + ((i30 | i31) * 594) + (((~(10604487 | i28)) | (-1001123792) | i31) * 594);
            int i33 = (i32 << 13) ^ i32;
            int i34 = i33 ^ (i33 >>> 17);
            ((int[]) objArr21[9])[0] = i34 ^ (i34 << 5);
            Object objE12 = e.e(-1809090998);
            if (objE12 == null) {
                int mirror = AndroidCharacter.getMirror('0') + 1245;
                int packedPositionType = 19 - ExpandableListView.getPackedPositionType(0L);
                char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                byte length3 = (byte) $$a.length;
                byte b14 = (byte) (length3 - 4);
                Object[] objArr22 = new Object[1];
                o(length3, b14, (byte) (b14 - 1), objArr22);
                objE12 = e.a(mirror, packedPositionType, doubleTapTimeout, 844058451, false, (String) objArr22[0], null);
            }
            long j5 = ((Field) objE12).getLong(null);
            if (j5 != -1 && j5 + 1935 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE13 = e.e(-1812785082);
                if (objE13 == null) {
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1294;
                    int keyRepeatDelay = 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    char cIndexOf2 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                    byte b15 = (byte) 0;
                    byte b16 = b15;
                    d2 = 0.0d;
                    Object[] objArr23 = new Object[1];
                    o(b15, b16, (byte) (b16 - 1), objArr23);
                    objE13 = e.a(iLastIndexOf, keyRepeatDelay, cIndexOf2, 899096927, false, (String) objArr23[0], null);
                } else {
                    d2 = 0.0d;
                }
                Object[] objArr24 = (Object[]) ((Field) objE13).get(null);
                objArr2 = new Object[3];
                objArr2[0] = new int[]{i};
                objArr2[1] = new int[]{i};
                objArr2[i2] = new int[1];
                int i35 = ((int[]) objArr24[0])[0];
                int i36 = ((int[]) objArr24[1])[0];
                int id = (int) Thread.currentThread().getId();
                int i37 = ~id;
                int i38 = 1336518028 + (((~(147644669 | i37)) | 588254466) * 168) + ((~((-588254467) | id)) * 168) + (((~(id | 735899135)) | (~(i37 | (-731164011))) | 142909544) * 168) + 397905566;
                int i39 = (i38 << 13) ^ i38;
                int i40 = i39 ^ (i39 >>> 17);
                ((int[]) objArr2[i2])[0] = i40 ^ (i40 << 5);
                objArr21 = objArr21;
            } else {
                d2 = 0.0d;
                int iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                Object[] objArr25 = new Object[i2];
                objArr25[1] = 397905566;
                objArr25[0] = Integer.valueOf(iIntValue);
                Object objE14 = e.e(1971195958);
                if (objE14 == null) {
                    int i41 = 1293 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                    int windowTouchSlop = 19 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    char cMyPid = (char) (Process.myPid() >> 22);
                    byte b17 = (byte) ($$b & 1);
                    byte b18 = (byte) (b17 - 1);
                    Object[] objArr26 = new Object[1];
                    o(b17, b18, (byte) (b18 - 1), objArr26);
                    objE14 = e.a(i41, windowTouchSlop, cMyPid, -753260241, false, (String) objArr26[0], new Class[]{cls, cls});
                }
                objArr2 = (Object[]) ((Method) objE14).invoke(null, objArr25);
                Object objE15 = e.e(-1812785082);
                if (objE15 == null) {
                    int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 1294;
                    int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 19;
                    char cIndexOf3 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    byte b19 = (byte) 0;
                    byte b20 = b19;
                    Object[] objArr27 = new Object[1];
                    o(b19, b20, (byte) (b20 - 1), objArr27);
                    objE15 = e.a(modifierMetaStateMask, edgeSlop, cIndexOf3, 899096927, false, (String) objArr27[0], null);
                }
                ((Field) objE15).set(null, objArr2);
                try {
                    Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE16 = e.e(-1809090998);
                    if (objE16 == null) {
                        int windowTouchSlop2 = 1293 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                        int capsMode = 19 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                        char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
                        byte length4 = (byte) $$a.length;
                        byte b21 = (byte) (length4 - 4);
                        Object[] objArr28 = new Object[1];
                        o(length4, b21, (byte) (b21 - 1), objArr28);
                        objE16 = e.a(windowTouchSlop2, capsMode, cAxisFromString, 844058451, false, (String) objArr28[0], null);
                    }
                    ((Field) objE16).set(null, lValueOf2);
                    g = (i + 15) % 128;
                } catch (Exception unused2) {
                    throw new RuntimeException();
                }
            }
            Object obj = objArr2[1];
            int i42 = ((int[]) obj)[0];
            Object obj2 = objArr2[0];
            if (((int[]) obj2)[0] == i42) {
                i = (g + 97) % 128;
                Object[] objArr29 = {new int[1], new int[1], new int[1]};
                int i43 = ((int[]) objArr2[2])[0];
                int i44 = ((int[]) obj2)[0];
                int i45 = ((int[]) obj)[0];
                ((int[]) objArr29[0])[0] = i44;
                ((int[]) objArr29[1])[0] = i45;
                int iIdentityHashCode3 = System.identityHashCode(this);
                int i46 = ~((-134226178) | iIdentityHashCode3);
                int i47 = ~iIdentityHashCode3;
                int i48 = i43 + 623116721 + ((i46 | (~((-302090315) | i47))) * 497) + (((~(iIdentityHashCode3 | (-302090315))) | (~((-147202850) | i47)) | 12976672) * 497);
                int i49 = (i48 << 13) ^ i48;
                int i50 = i49 ^ (i49 >>> 17);
                ((int[]) objArr29[2])[0] = i50 ^ (i50 << 5);
                int i51 = g + 5;
                i = i51 % 128;
                if (i51 % 2 != 0) {
                    Object objE17 = e.e(1248209080);
                    if (objE17 == null) {
                        int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 1105;
                        int mode = 18 - View.MeasureSpec.getMode(0);
                        char c4 = (char) ((ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1)) + 3186);
                        byte b22 = (byte) 0;
                        byte b23 = b22;
                        Object[] objArr30 = new Object[1];
                        o(b22, b23, (byte) (b23 - 1), objArr30);
                        objE17 = e.a(threadPriority, mode, c4, -335408735, false, (String) objArr30[0], null);
                    }
                    ((Field) objE17).getLong(null);
                    throw null;
                }
                Object objE18 = e.e(1248209080);
                if (objE18 == null) {
                    int packedPositionChild = 1104 - ExpandableListView.getPackedPositionChild(r8);
                    int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 18;
                    char cAlpha = (char) (3186 - Color.alpha(0));
                    byte b24 = (byte) 0;
                    byte b25 = b24;
                    Object[] objArr31 = new Object[1];
                    o(b24, b25, (byte) (b25 - 1), objArr31);
                    objE18 = e.a(packedPositionChild, absoluteGravity, cAlpha, -335408735, false, (String) objArr31[0], null);
                }
                long j10 = ((Field) objE18).getLong(null);
                if (j10 != -1 && j10 + 1910 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object objE19 = e.e(1250979643);
                    if (objE19 == null) {
                        int i52 = 1106 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 19;
                        char mirror2 = (char) (AndroidCharacter.getMirror('0') + 3138);
                        byte b26 = (byte) (-$$a[3]);
                        byte b27 = (byte) (b26 - 3);
                        Object[] objArr32 = new Object[1];
                        o(b26, b27, (byte) (b27 - 1), objArr32);
                        objE19 = e.a(i52, iIndexOf, mirror2, -319531486, false, (String) objArr32[0], null);
                    }
                    Object[] objArr33 = (Object[]) ((Field) objE19).get(null);
                    objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i53 = ((int[]) objArr33[0])[0];
                    int i54 = ((int[]) objArr33[1])[0];
                    String str15 = (String) objArr33[2];
                    int iIdentityHashCode4 = System.identityHashCode(this);
                    int i55 = (((-1267930658) + (((~((-872423626) | iIdentityHashCode4)) | (~((-144710181) | iIdentityHashCode4))) * 69)) + (((~(iIdentityHashCode4 | (-150772263))) | ((~((-878485708) | iIdentityHashCode4)) | 6062082)) * (-69))) - 824807581;
                    int i56 = (i55 << 13) ^ i55;
                    int i57 = i56 ^ (i56 >>> 17);
                    ((int[]) objArr3[3])[0] = i57 ^ (i57 << 5);
                } else {
                    Object[] objArr34 = new Object[1];
                    l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", (CdmaCellLocation.convertQuartSecToDecDegrees(0) > d2 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == d2 ? 0 : -1)) + 26, objArr34);
                    Class<?> cls2 = Class.forName(((String) objArr34[0]).intern());
                    Object[] objArr35 = new Object[1];
                    l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", 18 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr35);
                    Context applicationContext2 = (Context) cls2.getMethod(((String) objArr35[0]).intern(), null).invoke(null, null);
                    if (applicationContext2 != null) {
                        if (applicationContext2 instanceof ContextWrapper) {
                            i = (g + 57) % 128;
                            if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                                applicationContext2 = applicationContext2.getApplicationContext();
                            } else {
                                applicationContext2 = null;
                            }
                        } else {
                            applicationContext2 = applicationContext2.getApplicationContext();
                        }
                    }
                    try {
                        Object[] objArr36 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 1056231955};
                        byte[] bArr = $$d;
                        byte b28 = bArr[24];
                        Object[] objArr37 = new Object[1];
                        p((byte) 42, b28, (byte) (b28 - 1), objArr37);
                        Class<?> cls3 = Class.forName((String) objArr37[0]);
                        byte b29 = bArr[117];
                        byte b30 = (byte) (b29 + 1);
                        Object[] objArr38 = new Object[1];
                        p(b29, b30, (byte) (b30 | 42), objArr38);
                        String str16 = (String) objArr38[0];
                        Context context = applicationContext2;
                        Object[] objArr39 = new Object[1];
                        q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr39);
                        objArr3 = (Object[]) cls3.getMethod(str16, Class.forName((String) objArr39[0]), cls, cls, cls).invoke(null, objArr36);
                        if (context != null) {
                            int i58 = i + 103;
                            g = i58 % 128;
                            try {
                                if (i58 % 2 == 0) {
                                    Object objE20 = e.e(1250979643);
                                    if (objE20 == null) {
                                        int iRgb = (-16776111) - Color.rgb(0, 0, 0);
                                        int minimumFlingVelocity2 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18;
                                        char c5 = (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 3185);
                                        byte b31 = (byte) (-$$a[3]);
                                        byte b32 = (byte) (b31 - 3);
                                        Object[] objArr40 = new Object[1];
                                        o(b31, b32, (byte) (b32 - 1), objArr40);
                                        objE20 = e.a(iRgb, minimumFlingVelocity2, c5, -319531486, false, (String) objArr40[0], null);
                                    }
                                    ((Field) objE20).set(null, objArr3);
                                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, null)).longValue());
                                    Object objE21 = e.e(1248209080);
                                    if (objE21 == null) {
                                        int iResolveOpacity = 1105 - Drawable.resolveOpacity(0, 0);
                                        int edgeSlop2 = 18 - (ViewConfiguration.getEdgeSlop() >> 16);
                                        char cGreen = (char) (3186 - Color.green(0));
                                        byte b33 = (byte) 0;
                                        byte b34 = b33;
                                        Object[] objArr41 = new Object[1];
                                        o(b33, b34, (byte) (b34 - 1), objArr41);
                                        objE21 = e.a(iResolveOpacity, edgeSlop2, cGreen, -335408735, false, (String) objArr41[0], null);
                                    }
                                    ((Field) objE21).set(null, lValueOf3);
                                } else {
                                    objArr29 = objArr29;
                                    Object objE22 = e.e(1250979643);
                                    if (objE22 == null) {
                                        int i59 = 1106 - (ViewConfiguration.getZoomControlsTimeout() > r8 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r8 ? 0 : -1));
                                        int maximumDrawingCacheSize2 = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 18;
                                        char pressedStateDuration = (char) (3186 - (ViewConfiguration.getPressedStateDuration() >> 16));
                                        byte b35 = (byte) (-$$a[3]);
                                        byte b36 = (byte) (b35 - 3);
                                        Object[] objArr42 = new Object[1];
                                        o(b35, b36, (byte) (b36 - 1), objArr42);
                                        objE22 = e.a(i59, maximumDrawingCacheSize2, pressedStateDuration, -319531486, false, (String) objArr42[0], null);
                                    }
                                    ((Field) objE22).set(null, objArr3);
                                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    Object objE23 = e.e(r7);
                                    if (objE23 == null) {
                                        int mirror3 = 1153 - AndroidCharacter.getMirror('0');
                                        int iArgb = 18 - Color.argb(0, 0, 0, 0);
                                        char cRgb = (char) (Color.rgb(0, 0, 0) + 16780402);
                                        byte b37 = (byte) 0;
                                        byte b38 = b37;
                                        Object[] objArr43 = new Object[1];
                                        o(b37, b38, (byte) (b38 - 1), objArr43);
                                        objE23 = e.a(mirror3, iArgb, cRgb, -335408735, false, (String) objArr43[0], null);
                                    }
                                    ((Field) objE23).set(null, lValueOf4);
                                }
                            } catch (Exception unused3) {
                                throw new RuntimeException();
                            }
                        }
                        i3 = ((int[]) objArr3[1])[0];
                        i4 = ((int[]) objArr3[0])[0];
                        if (i4 == i3) {
                            objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                            int i60 = ((int[]) objArr3[3])[0];
                            int i61 = ((int[]) objArr3[0])[0];
                            int i62 = ((int[]) objArr3[1])[0];
                            String str17 = (String) objArr3[2];
                            int iIdentityHashCode5 = System.identityHashCode(this);
                            int i63 = i60 + 464332316 + (((~(iIdentityHashCode5 | 269267562)) | (-458445883)) * (-668)) + ((269267562 | (~((-458445883) | iIdentityHashCode5))) * 1336) + ((iIdentityHashCode5 | (-190006289)) * 668);
                            int i64 = (i63 << 13) ^ i63;
                            int i65 = i64 ^ (i64 >>> 17);
                            i5 = 0;
                            ((int[]) objArr4[3])[0] = i65 ^ (i65 << 5);
                        } else {
                            Toast.makeText((Context) null, i4 / (((i4 - 1) * i4) % 2), 0).show();
                            objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                            int i66 = ((int[]) objArr3[3])[0];
                            int i67 = ((int[]) objArr3[0])[0];
                            int i68 = ((int[]) objArr3[1])[0];
                            String str18 = (String) objArr3[2];
                            int iIdentityHashCode6 = System.identityHashCode(this);
                            int i69 = i66 + ((((-1823402588) + (((~((-677645119) | iIdentityHashCode6)) | 6294310) * 576)) + (((~((~iIdentityHashCode6) | (-671350809))) | 43774016) * 576)) - 669444736);
                            int i70 = (i69 << 13) ^ i69;
                            int i71 = i70 ^ (i70 >>> 17);
                            i5 = 0;
                            ((int[]) objArr4[3])[0] = i71 ^ (i71 << 5);
                        }
                        objE = e.e(1250056122);
                        if (objE == null) {
                            int iIndexOf2 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5, i5);
                            int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i5) + 19;
                            char c10 = (char) (3186 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)));
                            byte b39 = (byte) ($$b & 2);
                            byte b40 = (byte) (b39 - 2);
                            Object[] objArr44 = new Object[1];
                            o(b39, b40, (byte) (b40 - 1), objArr44);
                            objE = e.a(iIndexOf2, iLastIndexOf2, c10, -320442717, false, (String) objArr44[0], null);
                        }
                        j2 = ((Field) objE).getLong(null);
                        if (j2 == -1 && j2 + 1899 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                            Object objE24 = e.e(1255597248);
                            if (objE24 == null) {
                                int i72 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > r8 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r8 ? 0 : -1));
                                int i73 = 19 - (ViewConfiguration.getGlobalActionKeyTimeout() > r8 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r8 ? 0 : -1));
                                char cNormalizeMetaState = (char) (KeyEvent.normalizeMetaState(0) + 3186);
                                byte b41 = (byte) 0;
                                Object[] objArr45 = new Object[1];
                                o((byte) ($$b & 56), b41, (byte) (b41 - 1), objArr45);
                                objE24 = e.a(i72, i73, cNormalizeMetaState, -323822119, false, (String) objArr45[0], null);
                            }
                            Object[] objArr46 = (Object[]) ((Field) objE24).get(null);
                            objArr5 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                            int i74 = ((int[]) objArr46[0])[0];
                            int i75 = ((int[]) objArr46[1])[0];
                            String str19 = (String) objArr46[2];
                            int iIdentityHashCode7 = System.identityHashCode(this);
                            int i76 = ~iIdentityHashCode7;
                            int i77 = (~(318585211 | i76)) | 738213888;
                            int i78 = ~(iIdentityHashCode7 | (-10500444));
                            int i79 = ((i77 | i78) * (-252)) + 2074019492 + ((i78 | (~(i76 | 1056799099))) * 252) + 298218466;
                            int i80 = (i79 << 13) ^ i79;
                            int i81 = i80 ^ (i80 >>> 17);
                            ((int[]) objArr5[3])[0] = i81 ^ (i81 << 5);
                            objArr4 = objArr4;
                        } else {
                            Object[] objArr47 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 298218466};
                            byte[] bArr2 = $$d;
                            Object[] objArr48 = new Object[1];
                            p(bArr2[117], bArr2[24], bArr2[22], objArr48);
                            Class<?> cls4 = Class.forName((String) objArr48[0]);
                            Object[] objArr49 = new Object[1];
                            p((byte) 79, (byte) (-bArr2[9]), (byte) 43, objArr49);
                            objArr5 = (Object[]) cls4.getMethod((String) objArr49[0], cls, cls).invoke(null, objArr47);
                            objE2 = e.e(1255597248);
                            if (objE2 == null) {
                                int scrollDefaultDelay = 1105 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                                int iArgb2 = Color.argb(0, 0, 0, 0) + 18;
                                char cLastIndexOf2 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 3187);
                                byte b42 = (byte) 0;
                                Object[] objArr50 = new Object[1];
                                o((byte) ($$b & 56), b42, (byte) (b42 - 1), objArr50);
                                objE2 = e.a(scrollDefaultDelay, iArgb2, cLastIndexOf2, -323822119, false, (String) objArr50[0], null);
                            }
                            ((Field) objE2).set(null, objArr5);
                            try {
                                Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE3 = e.e(1250056122);
                                if (objE3 == null) {
                                    int size = 1105 - View.MeasureSpec.getSize(0);
                                    int iBlue = 18 - Color.blue(0);
                                    char minimumFlingVelocity3 = (char) (3186 - (ViewConfiguration.getMinimumFlingVelocity() >> 16));
                                    byte b43 = (byte) ($$b & 2);
                                    byte b44 = (byte) (b43 - 2);
                                    Object[] objArr51 = new Object[1];
                                    o(b43, b44, (byte) (b44 - 1), objArr51);
                                    objE3 = e.a(size, iBlue, minimumFlingVelocity3, -320442717, false, (String) objArr51[0], null);
                                }
                                ((Field) objE3).set(null, lValueOf5);
                            } catch (Exception unused4) {
                                throw new RuntimeException();
                            }
                        }
                        i10 = ((int[]) objArr5[1])[0];
                        i11 = ((int[]) objArr5[0])[0];
                        if (i11 == i10) {
                            objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                            int i82 = ((int[]) objArr5[3])[0];
                            int i83 = ((int[]) objArr5[0])[0];
                            int i84 = ((int[]) objArr5[1])[0];
                            String str20 = (String) objArr5[2];
                            int iNextInt = new Random().nextInt();
                            int i85 = 1165417060 + (((~((-310476026) | iNextInt)) | 276826281 | (~((-417237420) | iNextInt))) * (-880));
                            int i86 = (~((-310476026) | (~iNextInt))) | 417237419;
                            int i87 = ~(iNextInt | 310476025);
                            int i88 = i82 + i85 + ((i86 | i87) * (-880)) + (i87 * 880);
                            int i89 = (i88 << 13) ^ i88;
                            int i90 = i89 ^ (i89 >>> 17);
                            ((int[]) objArr6[3])[0] = i90 ^ (i90 << 5);
                            i12 = 0;
                        } else {
                            new ArrayList().add((String) objArr5[2]);
                            Toast.makeText((Context) null, i11 / (((i11 - 1) * i11) % 2), 0).show();
                            objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                            int i91 = ((int[]) objArr5[3])[0];
                            int i92 = ((int[]) objArr5[0])[0];
                            int i93 = ((int[]) objArr5[1])[0];
                            String str21 = (String) objArr5[2];
                            int iNextInt2 = new Random().nextInt(1544811436);
                            int i94 = i91 + (((17750668 + (((~iNextInt2) | 358615205) * 1324)) + (((~(iNextInt2 | 359934183)) | (~(367779261 | iNextInt2))) * (-1324))) - 1650166084);
                            int i95 = (i94 << 13) ^ i94;
                            int i96 = i95 ^ (i95 >>> 17);
                            i12 = 0;
                            ((int[]) objArr6[3])[0] = i96 ^ (i96 << 5);
                        }
                        objE4 = e.e(1249132601);
                        if (objE4 == null) {
                            int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 1105;
                            int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                            char c11 = (char) (3186 - (CdmaCellLocation.convertQuartSecToDecDegrees(i12) > d2 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i12) == d2 ? 0 : -1)));
                            byte b45 = (byte) ($$b & 1);
                            byte b46 = (byte) (b45 - 1);
                            Object[] objArr52 = new Object[1];
                            o(b45, b46, (byte) (b46 - 1), objArr52);
                            objE4 = e.a(tapTimeout, gidForName, c11, -334464736, false, (String) objArr52[0], null);
                        }
                        j3 = ((Field) objE4).getLong(null);
                        if (j3 == -1 && j3 + 1941 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                            Object objE25 = e.e(1251903164);
                            if (objE25 == null) {
                                int iRgb2 = Color.rgb(0, 0, 0) + 16778321;
                                int i97 = 19 - (Process.getElapsedCpuTime() > r8 ? 1 : (Process.getElapsedCpuTime() == r8 ? 0 : -1));
                                char cIndexOf4 = (char) (3186 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
                                byte length5 = (byte) $$a.length;
                                byte b47 = (byte) (length5 - 4);
                                Object[] objArr53 = new Object[1];
                                o(length5, b47, (byte) (b47 - 1), objArr53);
                                objE25 = e.a(iRgb2, i97, cIndexOf4, -319111259, false, (String) objArr53[0], null);
                            }
                            Object[] objArr54 = (Object[]) ((Field) objE25).get(null);
                            objArr8 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                            int i98 = ((int[]) objArr54[0])[0];
                            int i99 = ((int[]) objArr54[1])[0];
                            String str22 = (String) objArr54[2];
                            int i100 = ~((~System.identityHashCode(this)) | 681300307);
                            int i101 = ((672907266 | i100) * (-970)) + 1061417294 + ((i100 | 8393041) * 970) + 1885225548;
                            int i102 = (i101 << 13) ^ i101;
                            int i103 = i102 ^ (i102 >>> 17);
                            ((int[]) objArr8[3])[0] = i103 ^ (i103 << 5);
                        } else {
                            Object[] objArr55 = new Object[1];
                            l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", 26 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr55);
                            Class<?> cls5 = Class.forName(((String) objArr55[0]).intern());
                            Object[] objArr56 = new Object[1];
                            l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", (ViewConfiguration.getWindowTouchSlop() >> 8) + 18, objArr56);
                            applicationContext = (Context) cls5.getMethod(((String) objArr56[0]).intern(), null).invoke(null, null);
                            if (applicationContext != null) {
                                i13 = g + 53;
                                i = i13 % 128;
                                if (i13 % 2 == 0) {
                                    if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                                        applicationContext = applicationContext.getApplicationContext();
                                    } else {
                                        applicationContext = null;
                                    }
                                } else {
                                    throw null;
                                }
                            }
                            Object[] objArr57 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1885225548};
                            Object[] objArr58 = new Object[1];
                            l("풽ࣤꓭ\u0991敉筝\ude9a\u0089埙쓸\udb31湻\u2e77徤⊁䚳ྃ肱䦁놱ॺ\ue071阒\ue171䠁吙䂆䓮籿䆳뺭\uf19a虚팄ॺ\ue071阒\ue171믳뻃뿷\uf663딃\uf42cᑦ\u137d", View.getDefaultSize(0, 0) + 45, objArr58);
                            Class<?> cls6 = Class.forName(((String) objArr58[0]).intern());
                            byte b48 = $$d[117];
                            byte b49 = (byte) (b48 + 1);
                            Object[] objArr59 = new Object[1];
                            p(b48, b49, (byte) (b49 | 42), objArr59);
                            String str23 = (String) objArr59[0];
                            Object[] objArr60 = new Object[1];
                            q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr60);
                            objArr7 = (Object[]) cls6.getMethod(str23, Class.forName((String) objArr60[0]), cls, cls).invoke(null, objArr57);
                            if (applicationContext != null) {
                                objE5 = e.e(1251903164);
                                if (objE5 == null) {
                                    int keyRepeatTimeout = 1105 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                                    int i104 = 19 - (ViewConfiguration.getGlobalActionKeyTimeout() > r8 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r8 ? 0 : -1));
                                    char cMyTid = (char) ((Process.myTid() >> 22) + 3186);
                                    byte length6 = (byte) $$a.length;
                                    byte b50 = (byte) (length6 - 4);
                                    Object[] objArr61 = new Object[1];
                                    o(length6, b50, (byte) (b50 - 1), objArr61);
                                    objE5 = e.a(keyRepeatTimeout, i104, cMyTid, -319111259, false, (String) objArr61[0], null);
                                }
                                ((Field) objE5).set(null, objArr7);
                                try {
                                    Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE6 = e.e(1249132601);
                                    if (objE6 == null) {
                                        int iLastIndexOf3 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1106;
                                        int size2 = 18 - View.MeasureSpec.getSize(0);
                                        char cResolveOpacity = (char) (3186 - Drawable.resolveOpacity(0, 0));
                                        byte b51 = (byte) ($$b & 1);
                                        byte b52 = (byte) (b51 - 1);
                                        Object[] objArr62 = new Object[1];
                                        o(b51, b52, (byte) (b52 - 1), objArr62);
                                        objE6 = e.a(iLastIndexOf3, size2, cResolveOpacity, -334464736, false, (String) objArr62[0], null);
                                    }
                                    ((Field) objE6).set(null, lValueOf6);
                                } catch (Exception unused5) {
                                    throw new RuntimeException();
                                }
                            }
                            objArr8 = objArr7;
                        }
                        i14 = ((int[]) objArr8[1])[0];
                        i15 = ((int[]) objArr8[0])[0];
                        if (i15 == i14) {
                            i = (g + 47) % 128;
                            objArr9 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                            int i105 = ((int[]) objArr8[3])[0];
                            int i106 = ((int[]) objArr8[0])[0];
                            int i107 = ((int[]) objArr8[1])[0];
                            String str24 = (String) objArr8[2];
                            int iIdentityHashCode8 = System.identityHashCode(this);
                            int i108 = i105 + (-1611671182) + (((~((~iIdentityHashCode8) | (-259135583))) | 468577862) * (-235)) + (((~((-259135583) | iIdentityHashCode8)) | 468577862) * (-470)) + (((~(iIdentityHashCode8 | (-68292633))) | 277734912) * 235);
                            int i109 = (i108 << 13) ^ i108;
                            int i110 = i109 ^ (i109 >>> 17);
                            i16 = 0;
                            ((int[]) objArr9[3])[0] = i110 ^ (i110 << 5);
                        } else {
                            Toast.makeText((Context) null, i15 / (((i15 - 1) * i15) % 2), 0).show();
                            objArr9 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                            int i111 = ((int[]) objArr8[3])[0];
                            int i112 = ((int[]) objArr8[0])[0];
                            int i113 = ((int[]) objArr8[1])[0];
                            String str25 = (String) objArr8[2];
                            int priority = Thread.currentThread().getPriority();
                            int i114 = i111 + (-1051949852) + (((~((-40979720) | priority)) | 6293765) * 1504) + ((~(priority | (-34685955))) * (-1504)) + 903775328;
                            int i115 = (i114 << 13) ^ i114;
                            int i116 = i115 ^ (i115 >>> 17);
                            i16 = 0;
                            ((int[]) objArr9[3])[0] = i116 ^ (i116 << 5);
                        }
                        Object[] objArr63 = new Object[1];
                        k(new int[]{-1228133729, 1683665866, 953487823, -2010525380, -1426459204, 736908585}, ';' - AndroidCharacter.getMirror('0'), objArr63);
                        String strIntern5 = ((String) objArr63[i16]).intern();
                        Object[] objArr64 = new Object[1];
                        k(new int[]{210823290, -723175757}, 3 - View.resolveSize(i16, i16), objArr64);
                        String strConcat = strIntern5.concat(((String) objArr64[i16]).intern());
                        int i117 = ((int[]) objArr29[2])[i16];
                        int i118 = i117 * i117;
                        int i119 = -(1859248315 * i117);
                        int i120 = ((i118 | i119) << 1) - (i118 ^ i119);
                        int i121 = -(i117 * 1390115531);
                        int i122 = (i120 ^ i121) + ((i121 & i120) << 1);
                        int i123 = (i122 & 938812041) + (938812041 | i122);
                        int i124 = i123 >> 23;
                        int i125 = (i123 - (~(((((i124 | (-1023)) << 1) - (i124 ^ (-1023))) / 512) + 1))) - 1;
                        int i126 = i123 >> 22;
                        int i127 = ((i126 & (-2047)) + (i126 | (-2047))) / 1024;
                        int i128 = -(i125 ^ (((i127 | 1) << 1) - (i127 ^ 1)));
                        int i129 = (i128 & 2) + (i128 | 2);
                        int i130 = ((i129 >> 16) - 131071) / 65536;
                        int i131 = ((i130 | 1) << 1) - (i130 ^ 1);
                        int i132 = 1481184 / (((-(((i131 | 1) << 1) - (i131 ^ 1))) & i129) * 834);
                        int i133 = ((int[]) objArr4[3])[0];
                        int i134 = i133 * i133;
                        int i135 = -(371166098 * i133);
                        int i136 = ((i134 | i135) << 1) - (i134 ^ i135);
                        int i137 = -(i133 * (-1247666658));
                        int i138 = (i136 ^ i137) + ((i137 & i136) << 1);
                        int i139 = (i138 & (-1695123904)) + ((-1695123904) | i138);
                        int i140 = ((i139 >> 27) - 63) / 32;
                        int i141 = (i140 & 1) + (i140 | 1);
                        int i142 = (i139 ^ i141) + ((i141 & i139) << 1);
                        int i143 = i139 >> 29;
                        int i144 = ((i143 & (-15)) + (i143 | (-15))) / 8;
                        int i145 = -(i142 ^ (((i144 | 1) << 1) - (i144 ^ 1)));
                        int i146 = (i145 & 6) + (i145 | 6);
                        int i147 = i146 >> 26;
                        int i148 = ((((i147 | SignalFilter.MIN_RSSI) << 1) - (i147 ^ SignalFilter.MIN_RSSI)) / 64) + 1;
                        KeyGenerator keyGenerator = KeyGenerator.getInstance(strConcat.substring(i132 + ((-9229548) / (((-((i148 & 1) + (i148 | 1))) & i146) * 1754))));
                        Object[] objArr65 = new Object[1];
                        l("俤鈞然섇뛷ꏯ然섇М多憢뭼藭亊", 13 - (Process.myPid() >> 22), objArr65);
                        String strIntern6 = ((String) objArr65[0]).intern();
                        Object[] objArr66 = new Object[1];
                        k(new int[]{-682831971, 144428185, 1777031710, 2147162299, 188452657, 1479024347, 1128106139, -988739580, -1334865957, -269922501}, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 19, objArr66);
                        String strConcat2 = strIntern6.concat(((String) objArr66[0]).intern());
                        int i149 = ((int[]) objArr6[3])[0];
                        int i150 = ((i149 * i149) - (~(-(619200039 * i149)))) - 1;
                        int i151 = -(i149 * (-2044456403));
                        int i152 = (i150 ^ i151) + ((i151 & i150) << 1);
                        int i153 = (i152 ^ (-163240220)) + (((-163240220) & i152) << 1);
                        int i154 = i153 >> 18;
                        int i155 = ((i154 ^ (-32767)) + ((i154 & (-32767)) << 1)) / 16384;
                        int i156 = (i153 - (~((i155 & 1) + (i155 | 1)))) - 1;
                        int i157 = ((i153 >> 16) - 131071) / 65536;
                        int i158 = -(i156 ^ ((i157 ^ 1) + ((i157 & 1) << 1)));
                        int i159 = (i158 ^ 5) + ((i158 & 5) << 1);
                        int i160 = i159 >> 20;
                        int i161 = (((i160 & (-8191)) + (i160 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) + 1;
                        int i162 = 82110 / (((-((i161 ^ 1) + ((i161 & 1) << 1))) & i159) * 23);
                        int i163 = ((int[]) objArr9[3])[0];
                        int i164 = i163 * i163;
                        int i165 = -(573911608 * i163);
                        int i166 = (i164 & i165) + (i164 | i165);
                        int i167 = -(i163 * (-269226412));
                        int i168 = (((i166 | i167) << 1) - (i167 ^ i166)) - 935406812;
                        int i169 = i168 >> 21;
                        int i170 = (((i169 ^ (-4095)) + ((i169 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED) + 1;
                        int i171 = -(((i168 & i170) + (i170 | i168)) ^ ((((i168 >> 20) - 8191) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) + 1));
                        int i172 = (i171 ^ 1) + ((i171 & 1) << 1);
                        int i173 = i172 >> 24;
                        int i174 = (((i173 | (-511)) << 1) - (i173 ^ (-511))) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                        int i175 = ((i174 | 1) << 1) - (i174 ^ 1);
                        Intrinsics.checkNotNullExpressionValue(keyGenerator, strConcat2.substring(i162 + ((-1324890) / (((-((i175 ^ 1) + ((i175 & 1) << 1))) & i172) * 1890))));
                        int i176 = ((int[]) objArr21[9])[0];
                        int i177 = i176 * i176;
                        int i178 = -(1102394518 * i176);
                        int i179 = (i177 & i178) + (i177 | i178);
                        int i180 = -(i176 * 249203404);
                        int i181 = (i179 & i180) + (i180 | i179);
                        int i182 = (i181 & 665049185) + (665049185 | i181);
                        int i183 = i182 >> 23;
                        int i184 = ((i183 & (-1023)) + (i183 | (-1023))) / 512;
                        int i185 = (i184 ^ 1) + ((i184 & 1) << 1);
                        int i186 = (i182 ^ i185) + ((i185 & i182) << 1);
                        int i187 = i182 >> 18;
                        int i188 = ((i187 & (-32767)) + (i187 | (-32767))) / 16384;
                        int i189 = -(((i188 & 1) + (i188 | 1)) ^ i186);
                        int i190 = ((i189 | 9) << 1) - (i189 ^ 9);
                        int i191 = i190 >> 27;
                        int i192 = (((i191 | (-63)) << 1) - (i191 ^ (-63))) / 32;
                        keyGenerator.init(4041216 / (((-(((i192 ^ 1) + ((i192 & 1) << 1)) + 1)) & i190) * 1754));
                        return keyGenerator.generateKey().getEncoded();
                    } catch (Throwable th3) {
                        Throwable cause2 = th3.getCause();
                        if (cause2 != null) {
                            throw cause2;
                        }
                        throw th3;
                    }
                }
                objArr29 = objArr29;
                i3 = ((int[]) objArr3[1])[0];
                i4 = ((int[]) objArr3[0])[0];
                if (i4 == i3) {
                    objArr4 = new Object[]{new int[]{i61}, new int[]{i62}, str17, new int[1]};
                    int i610 = ((int[]) objArr3[3])[0];
                    int i611 = ((int[]) objArr3[0])[0];
                    int i612 = ((int[]) objArr3[1])[0];
                    String str110 = (String) objArr3[2];
                    int iIdentityHashCode9 = System.identityHashCode(this);
                    int i613 = i610 + 464332316 + (((~(iIdentityHashCode9 | 269267562)) | (-458445883)) * (-668)) + ((269267562 | (~((-458445883) | iIdentityHashCode9))) * 1336) + ((iIdentityHashCode9 | (-190006289)) * 668);
                    int i614 = (i613 << 13) ^ i613;
                    int i615 = i614 ^ (i614 >>> 17);
                    i5 = 0;
                    ((int[]) objArr4[3])[0] = i615 ^ (i615 << 5);
                } else {
                    Toast.makeText((Context) null, i4 / (((i4 - 1) * i4) % 2), 0).show();
                    objArr4 = new Object[]{new int[]{i67}, new int[]{i68}, str18, new int[1]};
                    int i616 = ((int[]) objArr3[3])[0];
                    int i617 = ((int[]) objArr3[0])[0];
                    int i618 = ((int[]) objArr3[1])[0];
                    String str111 = (String) objArr3[2];
                    int iIdentityHashCode10 = System.identityHashCode(this);
                    int i619 = i616 + ((((-1823402588) + (((~((-677645119) | iIdentityHashCode10)) | 6294310) * 576)) + (((~((~iIdentityHashCode10) | (-671350809))) | 43774016) * 576)) - 669444736);
                    int i710 = (i619 << 13) ^ i619;
                    int i711 = i710 ^ (i710 >>> 17);
                    i5 = 0;
                    ((int[]) objArr4[3])[0] = i711 ^ (i711 << 5);
                }
                objE = e.e(1250056122);
                if (objE == null) {
                    int iIndexOf3 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5, i5);
                    int iLastIndexOf4 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i5) + 19;
                    char c12 = (char) (3186 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)));
                    byte b310 = (byte) ($$b & 2);
                    byte b410 = (byte) (b310 - 2);
                    Object[] objArr410 = new Object[1];
                    o(b310, b410, (byte) (b410 - 1), objArr410);
                    objE = e.a(iIndexOf3, iLastIndexOf4, c12, -320442717, false, (String) objArr410[0], null);
                }
                j2 = ((Field) objE).getLong(null);
                if (j2 == -1) {
                    Object[] objArr411 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 298218466};
                    byte[] bArr3 = $$d;
                    Object[] objArr412 = new Object[1];
                    p(bArr3[117], bArr3[24], bArr3[22], objArr412);
                    Class<?> cls7 = Class.forName((String) objArr412[0]);
                    Object[] objArr413 = new Object[1];
                    p((byte) 79, (byte) (-bArr3[9]), (byte) 43, objArr413);
                    objArr5 = (Object[]) cls7.getMethod((String) objArr413[0], cls, cls).invoke(null, objArr411);
                    objE2 = e.e(1255597248);
                    if (objE2 == null) {
                        int scrollDefaultDelay2 = 1105 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int iArgb3 = Color.argb(0, 0, 0, 0) + 18;
                        char cLastIndexOf3 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 3187);
                        byte b411 = (byte) 0;
                        Object[] objArr510 = new Object[1];
                        o((byte) ($$b & 56), b411, (byte) (b411 - 1), objArr510);
                        objE2 = e.a(scrollDefaultDelay2, iArgb3, cLastIndexOf3, -323822119, false, (String) objArr510[0], null);
                    }
                    ((Field) objE2).set(null, objArr5);
                    Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE3 = e.e(1250056122);
                    if (objE3 == null) {
                        int size3 = 1105 - View.MeasureSpec.getSize(0);
                        int iBlue2 = 18 - Color.blue(0);
                        char minimumFlingVelocity4 = (char) (3186 - (ViewConfiguration.getMinimumFlingVelocity() >> 16));
                        byte b412 = (byte) ($$b & 2);
                        byte b413 = (byte) (b412 - 2);
                        Object[] objArr511 = new Object[1];
                        o(b412, b413, (byte) (b413 - 1), objArr511);
                        objE3 = e.a(size3, iBlue2, minimumFlingVelocity4, -320442717, false, (String) objArr511[0], null);
                    }
                    ((Field) objE3).set(null, lValueOf7);
                } else {
                    Object[] objArr414 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 298218466};
                    byte[] bArr4 = $$d;
                    Object[] objArr415 = new Object[1];
                    p(bArr4[117], bArr4[24], bArr4[22], objArr415);
                    Class<?> cls8 = Class.forName((String) objArr415[0]);
                    Object[] objArr416 = new Object[1];
                    p((byte) 79, (byte) (-bArr4[9]), (byte) 43, objArr416);
                    objArr5 = (Object[]) cls8.getMethod((String) objArr416[0], cls, cls).invoke(null, objArr414);
                    objE2 = e.e(1255597248);
                    if (objE2 == null) {
                        int scrollDefaultDelay3 = 1105 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int iArgb4 = Color.argb(0, 0, 0, 0) + 18;
                        char cLastIndexOf4 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 3187);
                        byte b414 = (byte) 0;
                        Object[] objArr512 = new Object[1];
                        o((byte) ($$b & 56), b414, (byte) (b414 - 1), objArr512);
                        objE2 = e.a(scrollDefaultDelay3, iArgb4, cLastIndexOf4, -323822119, false, (String) objArr512[0], null);
                    }
                    ((Field) objE2).set(null, objArr5);
                    Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE3 = e.e(1250056122);
                    if (objE3 == null) {
                        int size4 = 1105 - View.MeasureSpec.getSize(0);
                        int iBlue3 = 18 - Color.blue(0);
                        char minimumFlingVelocity5 = (char) (3186 - (ViewConfiguration.getMinimumFlingVelocity() >> 16));
                        byte b415 = (byte) ($$b & 2);
                        byte b416 = (byte) (b415 - 2);
                        Object[] objArr513 = new Object[1];
                        o(b415, b416, (byte) (b416 - 1), objArr513);
                        objE3 = e.a(size4, iBlue3, minimumFlingVelocity5, -320442717, false, (String) objArr513[0], null);
                    }
                    ((Field) objE3).set(null, lValueOf8);
                }
                i10 = ((int[]) objArr5[1])[0];
                i11 = ((int[]) objArr5[0])[0];
                if (i11 == i10) {
                    objArr6 = new Object[]{new int[]{i83}, new int[]{i84}, str20, new int[1]};
                    int i810 = ((int[]) objArr5[3])[0];
                    int i811 = ((int[]) objArr5[0])[0];
                    int i812 = ((int[]) objArr5[1])[0];
                    String str26 = (String) objArr5[2];
                    int iNextInt3 = new Random().nextInt();
                    int i813 = 1165417060 + (((~((-310476026) | iNextInt3)) | 276826281 | (~((-417237420) | iNextInt3))) * (-880));
                    int i814 = (~((-310476026) | (~iNextInt3))) | 417237419;
                    int i815 = ~(iNextInt3 | 310476025);
                    int i816 = i810 + i813 + ((i814 | i815) * (-880)) + (i815 * 880);
                    int i817 = (i816 << 13) ^ i816;
                    int i910 = i817 ^ (i817 >>> 17);
                    ((int[]) objArr6[3])[0] = i910 ^ (i910 << 5);
                    i12 = 0;
                } else {
                    new ArrayList().add((String) objArr5[2]);
                    Toast.makeText((Context) null, i11 / (((i11 - 1) * i11) % 2), 0).show();
                    objArr6 = new Object[]{new int[]{i92}, new int[]{i93}, str21, new int[1]};
                    int i911 = ((int[]) objArr5[3])[0];
                    int i912 = ((int[]) objArr5[0])[0];
                    int i913 = ((int[]) objArr5[1])[0];
                    String str27 = (String) objArr5[2];
                    int iNextInt4 = new Random().nextInt(1544811436);
                    int i914 = i911 + (((17750668 + (((~iNextInt4) | 358615205) * 1324)) + (((~(iNextInt4 | 359934183)) | (~(367779261 | iNextInt4))) * (-1324))) - 1650166084);
                    int i915 = (i914 << 13) ^ i914;
                    int i916 = i915 ^ (i915 >>> 17);
                    i12 = 0;
                    ((int[]) objArr6[3])[0] = i916 ^ (i916 << 5);
                }
                objE4 = e.e(1249132601);
                if (objE4 == null) {
                    int tapTimeout2 = (ViewConfiguration.getTapTimeout() >> 16) + 1105;
                    int gidForName2 = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char c13 = (char) (3186 - (CdmaCellLocation.convertQuartSecToDecDegrees(i12) > d2 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i12) == d2 ? 0 : -1)));
                    byte b417 = (byte) ($$b & 1);
                    byte b418 = (byte) (b417 - 1);
                    Object[] objArr514 = new Object[1];
                    o(b417, b418, (byte) (b418 - 1), objArr514);
                    objE4 = e.a(tapTimeout2, gidForName2, c13, -334464736, false, (String) objArr514[0], null);
                }
                j3 = ((Field) objE4).getLong(null);
                if (j3 == -1) {
                    Object[] objArr515 = new Object[1];
                    l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", 26 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr515);
                    Class<?> cls9 = Class.forName(((String) objArr515[0]).intern());
                    Object[] objArr516 = new Object[1];
                    l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", (ViewConfiguration.getWindowTouchSlop() >> 8) + 18, objArr516);
                    applicationContext = (Context) cls9.getMethod(((String) objArr516[0]).intern(), null).invoke(null, null);
                    if (applicationContext != null) {
                        i13 = g + 53;
                        i = i13 % 128;
                        if (i13 % 2 == 0) {
                            if (applicationContext instanceof ContextWrapper) {
                                applicationContext = applicationContext.getApplicationContext();
                            } else {
                                applicationContext = applicationContext.getApplicationContext();
                            }
                        } else {
                            throw null;
                        }
                    }
                    Object[] objArr517 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1885225548};
                    Object[] objArr518 = new Object[1];
                    l("풽ࣤꓭ\u0991敉筝\ude9a\u0089埙쓸\udb31湻\u2e77徤⊁䚳ྃ肱䦁놱ॺ\ue071阒\ue171䠁吙䂆䓮籿䆳뺭\uf19a虚팄ॺ\ue071阒\ue171믳뻃뿷\uf663딃\uf42cᑦ\u137d", View.getDefaultSize(0, 0) + 45, objArr518);
                    Class<?> cls10 = Class.forName(((String) objArr518[0]).intern());
                    byte b419 = $$d[117];
                    byte b420 = (byte) (b419 + 1);
                    Object[] objArr519 = new Object[1];
                    p(b419, b420, (byte) (b420 | 42), objArr519);
                    String str28 = (String) objArr519[0];
                    Object[] objArr67 = new Object[1];
                    q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr67);
                    objArr7 = (Object[]) cls10.getMethod(str28, Class.forName((String) objArr67[0]), cls, cls).invoke(null, objArr517);
                    if (applicationContext != null) {
                        objE5 = e.e(1251903164);
                        if (objE5 == null) {
                            int keyRepeatTimeout2 = 1105 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                            int i1010 = 19 - (ViewConfiguration.getGlobalActionKeyTimeout() > r8 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r8 ? 0 : -1));
                            char cMyTid2 = (char) ((Process.myTid() >> 22) + 3186);
                            byte length7 = (byte) $$a.length;
                            byte b53 = (byte) (length7 - 4);
                            Object[] objArr68 = new Object[1];
                            o(length7, b53, (byte) (b53 - 1), objArr68);
                            objE5 = e.a(keyRepeatTimeout2, i1010, cMyTid2, -319111259, false, (String) objArr68[0], null);
                        }
                        ((Field) objE5).set(null, objArr7);
                        Long lValueOf9 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE6 = e.e(1249132601);
                        if (objE6 == null) {
                            int iLastIndexOf5 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1106;
                            int size5 = 18 - View.MeasureSpec.getSize(0);
                            char cResolveOpacity2 = (char) (3186 - Drawable.resolveOpacity(0, 0));
                            byte b54 = (byte) ($$b & 1);
                            byte b55 = (byte) (b54 - 1);
                            Object[] objArr69 = new Object[1];
                            o(b54, b55, (byte) (b55 - 1), objArr69);
                            objE6 = e.a(iLastIndexOf5, size5, cResolveOpacity2, -334464736, false, (String) objArr69[0], null);
                        }
                        ((Field) objE6).set(null, lValueOf9);
                    }
                    objArr8 = objArr7;
                } else {
                    Object[] objArr5110 = new Object[1];
                    l("恝╃贳㲳깦飁⢈뗥\uee64腗녻뭜媇탋Ѱ覽粑曧藙䖕晇픯\uf6a4엲㽙峟", 26 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr5110);
                    Class<?> cls11 = Class.forName(((String) objArr5110[0]).intern());
                    Object[] objArr5111 = new Object[1];
                    l("窏\uf847\uedcb饘ᇷ쇖\ue591⢬䋿퓜掴왧\ue8f7ꗴѰ覽ⓠ熤", (ViewConfiguration.getWindowTouchSlop() >> 8) + 18, objArr5111);
                    applicationContext = (Context) cls11.getMethod(((String) objArr5111[0]).intern(), null).invoke(null, null);
                    if (applicationContext != null) {
                        i13 = g + 53;
                        i = i13 % 128;
                        if (i13 % 2 == 0) {
                            if (applicationContext instanceof ContextWrapper) {
                                applicationContext = applicationContext.getApplicationContext();
                            } else {
                                applicationContext = applicationContext.getApplicationContext();
                            }
                        } else {
                            throw null;
                        }
                    }
                    Object[] objArr5112 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1885225548};
                    Object[] objArr5113 = new Object[1];
                    l("풽ࣤꓭ\u0991敉筝\ude9a\u0089埙쓸\udb31湻\u2e77徤⊁䚳ྃ肱䦁놱ॺ\ue071阒\ue171䠁吙䂆䓮籿䆳뺭\uf19a虚팄ॺ\ue071阒\ue171믳뻃뿷\uf663딃\uf42cᑦ\u137d", View.getDefaultSize(0, 0) + 45, objArr5113);
                    Class<?> cls12 = Class.forName(((String) objArr5113[0]).intern());
                    byte b4110 = $$d[117];
                    byte b421 = (byte) (b4110 + 1);
                    Object[] objArr5114 = new Object[1];
                    p(b4110, b421, (byte) (b421 | 42), objArr5114);
                    String str29 = (String) objArr5114[0];
                    Object[] objArr610 = new Object[1];
                    q(new int[]{0, 23, 65, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr610);
                    objArr7 = (Object[]) cls12.getMethod(str29, Class.forName((String) objArr610[0]), cls, cls).invoke(null, objArr5112);
                    if (applicationContext != null) {
                        objE5 = e.e(1251903164);
                        if (objE5 == null) {
                            int keyRepeatTimeout3 = 1105 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                            int i1011 = 19 - (ViewConfiguration.getGlobalActionKeyTimeout() > r8 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r8 ? 0 : -1));
                            char cMyTid3 = (char) ((Process.myTid() >> 22) + 3186);
                            byte length8 = (byte) $$a.length;
                            byte b56 = (byte) (length8 - 4);
                            Object[] objArr611 = new Object[1];
                            o(length8, b56, (byte) (b56 - 1), objArr611);
                            objE5 = e.a(keyRepeatTimeout3, i1011, cMyTid3, -319111259, false, (String) objArr611[0], null);
                        }
                        ((Field) objE5).set(null, objArr7);
                        Long lValueOf10 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE6 = e.e(1249132601);
                        if (objE6 == null) {
                            int iLastIndexOf6 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1106;
                            int size6 = 18 - View.MeasureSpec.getSize(0);
                            char cResolveOpacity3 = (char) (3186 - Drawable.resolveOpacity(0, 0));
                            byte b57 = (byte) ($$b & 1);
                            byte b58 = (byte) (b57 - 1);
                            Object[] objArr612 = new Object[1];
                            o(b57, b58, (byte) (b58 - 1), objArr612);
                            objE6 = e.a(iLastIndexOf6, size6, cResolveOpacity3, -334464736, false, (String) objArr612[0], null);
                        }
                        ((Field) objE6).set(null, lValueOf10);
                    }
                    objArr8 = objArr7;
                }
                i14 = ((int[]) objArr8[1])[0];
                i15 = ((int[]) objArr8[0])[0];
                if (i15 == i14) {
                    i = (g + 47) % 128;
                    objArr9 = new Object[]{new int[]{i106}, new int[]{i107}, str24, new int[1]};
                    int i1012 = ((int[]) objArr8[3])[0];
                    int i1013 = ((int[]) objArr8[0])[0];
                    int i1014 = ((int[]) objArr8[1])[0];
                    String str210 = (String) objArr8[2];
                    int iIdentityHashCode11 = System.identityHashCode(this);
                    int i1015 = i1012 + (-1611671182) + (((~((~iIdentityHashCode11) | (-259135583))) | 468577862) * (-235)) + (((~((-259135583) | iIdentityHashCode11)) | 468577862) * (-470)) + (((~(iIdentityHashCode11 | (-68292633))) | 277734912) * 235);
                    int i1016 = (i1015 << 13) ^ i1015;
                    int i1110 = i1016 ^ (i1016 >>> 17);
                    i16 = 0;
                    ((int[]) objArr9[3])[0] = i1110 ^ (i1110 << 5);
                } else {
                    Toast.makeText((Context) null, i15 / (((i15 - 1) * i15) % 2), 0).show();
                    objArr9 = new Object[]{new int[]{i112}, new int[]{i113}, str25, new int[1]};
                    int i1111 = ((int[]) objArr8[3])[0];
                    int i1112 = ((int[]) objArr8[0])[0];
                    int i1113 = ((int[]) objArr8[1])[0];
                    String str211 = (String) objArr8[2];
                    int priority2 = Thread.currentThread().getPriority();
                    int i1114 = i1111 + (-1051949852) + (((~((-40979720) | priority2)) | 6293765) * 1504) + ((~(priority2 | (-34685955))) * (-1504)) + 903775328;
                    int i1115 = (i1114 << 13) ^ i1114;
                    int i1116 = i1115 ^ (i1115 >>> 17);
                    i16 = 0;
                    ((int[]) objArr9[3])[0] = i1116 ^ (i1116 << 5);
                }
                Object[] objArr613 = new Object[1];
                k(new int[]{-1228133729, 1683665866, 953487823, -2010525380, -1426459204, 736908585}, ';' - AndroidCharacter.getMirror('0'), objArr613);
                String strIntern7 = ((String) objArr613[i16]).intern();
                Object[] objArr614 = new Object[1];
                k(new int[]{210823290, -723175757}, 3 - View.resolveSize(i16, i16), objArr614);
                String strConcat3 = strIntern7.concat(((String) objArr614[i16]).intern());
                int i1117 = ((int[]) objArr29[2])[i16];
                int i1118 = i1117 * i1117;
                int i1119 = -(1859248315 * i1117);
                int i1210 = ((i1118 | i1119) << 1) - (i1118 ^ i1119);
                int i1211 = -(i1117 * 1390115531);
                int i1212 = (i1210 ^ i1211) + ((i1211 & i1210) << 1);
                int i1213 = (i1212 & 938812041) + (938812041 | i1212);
                int i1214 = i1213 >> 23;
                int i1215 = (i1213 - (~(((((i1214 | (-1023)) << 1) - (i1214 ^ (-1023))) / 512) + 1))) - 1;
                int i1216 = i1213 >> 22;
                int i1217 = ((i1216 & (-2047)) + (i1216 | (-2047))) / 1024;
                int i1218 = -(i1215 ^ (((i1217 | 1) << 1) - (i1217 ^ 1)));
                int i1219 = (i1218 & 2) + (i1218 | 2);
                int i1310 = ((i1219 >> 16) - 131071) / 65536;
                int i1311 = ((i1310 | 1) << 1) - (i1310 ^ 1);
                int i1312 = 1481184 / (((-(((i1311 | 1) << 1) - (i1311 ^ 1))) & i1219) * 834);
                int i1313 = ((int[]) objArr4[3])[0];
                int i1314 = i1313 * i1313;
                int i1315 = -(371166098 * i1313);
                int i1316 = ((i1314 | i1315) << 1) - (i1314 ^ i1315);
                int i1317 = -(i1313 * (-1247666658));
                int i1318 = (i1316 ^ i1317) + ((i1317 & i1316) << 1);
                int i1319 = (i1318 & (-1695123904)) + ((-1695123904) | i1318);
                int i1410 = ((i1319 >> 27) - 63) / 32;
                int i1411 = (i1410 & 1) + (i1410 | 1);
                int i1412 = (i1319 ^ i1411) + ((i1411 & i1319) << 1);
                int i1413 = i1319 >> 29;
                int i1414 = ((i1413 & (-15)) + (i1413 | (-15))) / 8;
                int i1415 = -(i1412 ^ (((i1414 | 1) << 1) - (i1414 ^ 1)));
                int i1416 = (i1415 & 6) + (i1415 | 6);
                int i1417 = i1416 >> 26;
                int i1418 = ((((i1417 | SignalFilter.MIN_RSSI) << 1) - (i1417 ^ SignalFilter.MIN_RSSI)) / 64) + 1;
                KeyGenerator keyGenerator2 = KeyGenerator.getInstance(strConcat3.substring(i1312 + ((-9229548) / (((-((i1418 & 1) + (i1418 | 1))) & i1416) * 1754))));
                Object[] objArr615 = new Object[1];
                l("俤鈞然섇뛷ꏯ然섇М多憢뭼藭亊", 13 - (Process.myPid() >> 22), objArr615);
                String strIntern8 = ((String) objArr615[0]).intern();
                Object[] objArr616 = new Object[1];
                k(new int[]{-682831971, 144428185, 1777031710, 2147162299, 188452657, 1479024347, 1128106139, -988739580, -1334865957, -269922501}, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 19, objArr616);
                String strConcat4 = strIntern8.concat(((String) objArr616[0]).intern());
                int i1419 = ((int[]) objArr6[3])[0];
                int i1510 = ((i1419 * i1419) - (~(-(619200039 * i1419)))) - 1;
                int i1511 = -(i1419 * (-2044456403));
                int i1512 = (i1510 ^ i1511) + ((i1511 & i1510) << 1);
                int i1513 = (i1512 ^ (-163240220)) + (((-163240220) & i1512) << 1);
                int i1514 = i1513 >> 18;
                int i1515 = ((i1514 ^ (-32767)) + ((i1514 & (-32767)) << 1)) / 16384;
                int i1516 = (i1513 - (~((i1515 & 1) + (i1515 | 1)))) - 1;
                int i1517 = ((i1513 >> 16) - 131071) / 65536;
                int i1518 = -(i1516 ^ ((i1517 ^ 1) + ((i1517 & 1) << 1)));
                int i1519 = (i1518 ^ 5) + ((i1518 & 5) << 1);
                int i1610 = i1519 >> 20;
                int i1611 = (((i1610 & (-8191)) + (i1610 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) + 1;
                int i1612 = 82110 / (((-((i1611 ^ 1) + ((i1611 & 1) << 1))) & i1519) * 23);
                int i1613 = ((int[]) objArr9[3])[0];
                int i1614 = i1613 * i1613;
                int i1615 = -(573911608 * i1613);
                int i1616 = (i1614 & i1615) + (i1614 | i1615);
                int i1617 = -(i1613 * (-269226412));
                int i1618 = (((i1616 | i1617) << 1) - (i1617 ^ i1616)) - 935406812;
                int i1619 = i1618 >> 21;
                int i1710 = (((i1619 ^ (-4095)) + ((i1619 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED) + 1;
                int i1711 = -(((i1618 & i1710) + (i1710 | i1618)) ^ ((((i1618 >> 20) - 8191) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) + 1));
                int i1712 = (i1711 ^ 1) + ((i1711 & 1) << 1);
                int i1713 = i1712 >> 24;
                int i1714 = (((i1713 | (-511)) << 1) - (i1713 ^ (-511))) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                int i1715 = ((i1714 | 1) << 1) - (i1714 ^ 1);
                Intrinsics.checkNotNullExpressionValue(keyGenerator2, strConcat4.substring(i1612 + ((-1324890) / (((-((i1715 ^ 1) + ((i1715 & 1) << 1))) & i1712) * 1890))));
                int i1716 = ((int[]) objArr21[9])[0];
                int i1717 = i1716 * i1716;
                int i1718 = -(1102394518 * i1716);
                int i1719 = (i1717 & i1718) + (i1717 | i1718);
                int i1810 = -(i1716 * 249203404);
                int i1811 = (i1719 & i1810) + (i1810 | i1719);
                int i1812 = (i1811 & 665049185) + (665049185 | i1811);
                int i1813 = i1812 >> 23;
                int i1814 = ((i1813 & (-1023)) + (i1813 | (-1023))) / 512;
                int i1815 = (i1814 ^ 1) + ((i1814 & 1) << 1);
                int i1816 = (i1812 ^ i1815) + ((i1815 & i1812) << 1);
                int i1817 = i1812 >> 18;
                int i1818 = ((i1817 & (-32767)) + (i1817 | (-32767))) / 16384;
                int i1819 = -(((i1818 & 1) + (i1818 | 1)) ^ i1816);
                int i193 = ((i1819 | 9) << 1) - (i1819 ^ 9);
                int i194 = i193 >> 27;
                int i195 = (((i194 | (-63)) << 1) - (i194 ^ (-63))) / 32;
                keyGenerator2.init(4041216 / (((-(((i195 ^ 1) + ((i195 & 1) << 1)) + 1)) & i193) * 1754));
                return keyGenerator2.generateKey().getEncoded();
            }
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add((String) objArr[5]);
        arrayList.add((String) objArr[3]);
        arrayList.add((String) objArr[7]);
        arrayList.add((String) objArr[1]);
        arrayList.add((String) objArr[0]);
        arrayList.add((String) objArr[6]);
        arrayList.add((String) objArr[2]);
        throw new RuntimeException(String.valueOf(i24));
    }

    static void e() {
        d = new int[]{-1595284039, 1721874661, 1486397089, -1845699105, 1158297263, 1343031603, -1075322706, 1352715129, -1101264977, 1622730639, -101371134, -1254801620, 1053309321, -559577836, 1864925063, 4926413, 651306377, 1116696189};
        b = (char) 48594;
        e = (char) 52671;
        f = (char) 46124;
        h = (char) 2516;
    }
}
