package com.assaabloy.mobilekeys.api.internal.q;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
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
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.util.Random;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public class w implements com.assaabloy.mobilekeys.api.internal.q.e.d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static long f;
    private static char[] g;
    private static boolean h;
    private static int i;
    private static boolean j;
    private static char[] l;
    private static int m;
    private static char n;
    private static int o;

    @NotNull
    private final Log4KeysLogger a;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.statistics.h b;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.b.a c;

    @NotNull
    private final Context d;

    @NotNull
    private final String e;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r6, short r7, short r8) {
        /*
            int r6 = 108 - r6
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.w.$$c
            int r8 = r8 * 4
            int r1 = 1 - r8
            int r7 = r7 + 4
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
            byte r4 = (byte) r6
            r1[r3] = r4
            int r7 = r7 + 1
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
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.w.$$e(short, short, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        o = 0;
        m = 1;
        e();
        g = new char[]{10679, 10316, 10333, 10318, 10309, 10312, 10311, 10347, 10305, 10677, 10675, 10319, 10304, 10674, 10249, 10307, 10338, 10332, 10673, 10339, 10306, 10255, 10315, 10314, 10335};
        i = 359802942;
        j = true;
        h = true;
        f = -6801262932359821627L;
    }

    public w(@NotNull Context context, @NotNull com.assaabloy.mobilekeys.api.internal.statistics.h hVar, @NotNull com.assaabloy.mobilekeys.api.internal.b.a aVar) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.d = context;
        this.b = hVar;
        this.c = aVar;
        try {
            Object[] objArr = {w.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.a = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 704, Gravity.getAbsoluteGravity(0, 0) + 42, (char) (4770 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            Object[] objArr2 = new Object[1];
            k(null, (ViewConfiguration.getPressedStateDuration() >> 16) + SignalFilter.MAX_RSSI, null, "\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0084\u0083\u0082\u0081", objArr2);
            this.e = ((String) objArr2[0]).intern();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    @NotNull
    private static SharedPreferences e(@NotNull Context context) throws Throwable {
        o = (m + 5) % 128;
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr = new Object[1];
        q("秎禫掐ǄꇋῪ旜㤶\uf15f裂⣴雅桺៉돰ĩ\ue304鼇㪔\uf800娜\ue62f趮猝픴洷ᕎ\uea63䳛\uf449鱳敍쟯䍃\ue77c\udc59㻯쪙", (Process.getThreadPriority(0) + 20) >> 6, objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        k(null, 127 - (ViewConfiguration.getTouchSlop() >> 8), null, "\u0090\u0086\u0089\u008f\u0089\u008b\u008f\u008e\u008d\u008c\u008b", objArr2);
        SharedPreferences sharedPreferencesA = com.assaabloy.mobilekeys.api.internal.b.d.a(context, strIntern, ((String) objArr2[0]).intern());
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesA, ResidentOffersDataFactory.EMPTY_STRING);
        int i2 = m + 23;
        o = i2 % 128;
        if (i2 % 2 == 0) {
            return sharedPreferencesA;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{88, 110, 96, -36};
        $$b = androidx.recyclerview.widget.l.e.DEFAULT_DRAG_ANIMATION_DURATION;
    }

    static void init$1() {
        $$c = new byte[]{27, 75, -10, 26};
        $$d = 227;
    }

    private static void k(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        long j2;
        int i3;
        int length;
        char[] cArr;
        String str3 = str2;
        $10 = ($11 + 91) % 128;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            charArray = str.toCharArray();
            $11 = ($10 + 57) % 128;
        } else {
            charArray = str;
        }
        char[] cArr2 = charArray;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr3 = g;
        Class cls = Integer.TYPE;
        char c = '0';
        if (cArr3 != null) {
            int i4 = $10 + 95;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                length = cArr3.length;
                cArr = new char[length];
            } else {
                length = cArr3.length;
                cArr = new char[length];
            }
            int i5 = 0;
            j2 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 281, 46 - (Process.myTid() >> 22), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c, 0) + 1), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i5++;
                    c = '0';
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr;
        } else {
            j2 = 0;
        }
        Object[] objArr3 = {Integer.valueOf(i)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b = (byte) (-1);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1678 - KeyEvent.normalizeMetaState(0), ExpandableListView.getPackedPositionGroup(j2) + 20, (char) (8384 - ExpandableListView.getPackedPositionGroup(j2)), 716742762, false, $$e((byte) 5, b, (byte) (b + 1)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (h) {
            $10 = ($11 + 29) % 128;
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr4 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i10 = iVar.a;
                int i11 = iVar.d;
                if (i10 >= i11) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                $10 = ($11 + 25) % 128;
                cArr4[i10] = (char) (cArr3[bArr[(i11 - 1) - i10] + i2] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(237 - (ViewConfiguration.getGlobalActionKeyTimeout() > j2 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j2 ? 0 : -1)), 47 - (SystemClock.uptimeMillis() > j2 ? 1 : (SystemClock.uptimeMillis() == j2 ? 0 : -1)), (char) (41137 - Color.alpha(0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else if (j) {
            int length3 = cArr2.length;
            iVar.d = length3;
            char[] cArr5 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i12 = iVar.a;
                int i13 = iVar.d;
                if (i12 >= i13) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                cArr5[i12] = (char) (cArr3[cArr2[(i13 - 1) - i12] - i2] - iIntValue);
                Object[] objArr5 = {iVar, iVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 237, (ViewConfiguration.getTapTimeout() >> 16) + 46, (char) (41137 - (ViewConfiguration.getEdgeSlop() >> 16)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr6 = new char[length4];
            iVar.a = 0;
            $10 = ($11 + 53) % 128;
            while (true) {
                int i14 = iVar.a;
                int i15 = iVar.d;
                if (i14 >= i15) {
                    objArr[0] = new String(cArr6);
                    return;
                }
                int i16 = $10 + 43;
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    cArr6[i14] = (char) (cArr3[iArr[i15 >> i14] / i2] / iIntValue);
                    i3 = i14 % 0;
                } else {
                    cArr6[i14] = (char) (cArr3[iArr[(i15 - 1) - i14] - i2] - iIntValue);
                    i3 = i14 + 1;
                }
                iVar.a = i3;
            }
        }
    }

    private static void p(String str, byte b, int i2, Object[] objArr) throws Throwable {
        int i3;
        char c;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr = l;
        Class cls = Integer.TYPE;
        int i4 = 38;
        int i5 = -1;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i10 = 0;
            while (i10 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
                    if (objE == null) {
                        byte b2 = (byte) i4;
                        byte b3 = (byte) i5;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2118 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 21 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 15338), 1923600289, false, $$e(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                    }
                    cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i10++;
                    i4 = 38;
                    i5 = -1;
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
        Object[] objArr3 = {Integer.valueOf(n)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
        if (objE2 == null) {
            byte b4 = (byte) (-1);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 2118, 21 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 15337), 1923600289, false, $$e((byte) 38, b4, (byte) (b4 + 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i2];
        if (i2 % 2 != 0) {
            i3 = i2 - 1;
            cArr3[i3] = (char) (charArray[i3] - b);
        } else {
            i3 = i2;
        }
        char c2 = 1;
        if (i3 > 1) {
            fVar.a = 0;
            while (true) {
                int i11 = fVar.a;
                if (i11 >= i3) {
                    break;
                }
                char c3 = charArray[i11];
                fVar.c = c3;
                char c4 = charArray[i11 + 1];
                fVar.d = c4;
                if (c3 == c4) {
                    cArr3[i11] = (char) (c3 - b);
                    cArr3[i11 + 1] = (char) (c4 - b);
                    c = c2;
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[8] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[2] = Integer.valueOf(cCharValue);
                    objArr4[c2] = fVar;
                    c = c2;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 2386;
                        int iLastIndexOf = 16 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                        char minimumFlingVelocity = (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 4679);
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iLastIndexOf, minimumFlingVelocity, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i12 = fVar.j;
                    if (iIntValue == i12) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[8] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[2] = Integer.valueOf(cCharValue);
                        objArr5[c] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 1199;
                            int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 18;
                            char size = (char) View.MeasureSpec.getSize(0);
                            byte b5 = (byte) (-1);
                            String str$$e = $$e((byte) 39, b5, (byte) (b5 + 1));
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength, scrollBarFadeDuration, size, -1162113200, false, str$$e, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i13 = (fVar.e * cCharValue) + fVar.j;
                        int i14 = fVar.a;
                        cArr3[i14] = cArr[iIntValue2];
                        cArr3[i14 + 1] = cArr[i13];
                    } else {
                        int i15 = fVar.b;
                        int i16 = fVar.e;
                        if (i15 == i16) {
                            int i17 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i17;
                            int i18 = ((i12 + cCharValue) - 1) % cCharValue;
                            fVar.j = i18;
                            int i19 = (i16 * cCharValue) + i18;
                            int i20 = fVar.a;
                            cArr3[i20] = cArr[(i15 * cCharValue) + i17];
                            cArr3[i20 + 1] = cArr[i19];
                        } else {
                            int i21 = (i15 * cCharValue) + i12;
                            int i22 = (i16 * cCharValue) + fVar.h;
                            int i23 = fVar.a;
                            cArr3[i23] = cArr[i21];
                            cArr3[i23 + 1] = cArr[i22];
                        }
                    }
                }
                fVar.a += 2;
                c2 = c;
            }
        }
        for (int i24 = 0; i24 < i2; i24++) {
            cArr3[i24] = (char) (cArr3[i24] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }

    private static void q(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        $11 = ($10 + 77) % 128;
        if (str != null) {
            charArray = str.toCharArray();
            $11 = ($10 + 105) % 128;
        } else {
            charArray = str;
        }
        com.e.b.q qVar = new com.e.b.q();
        char[] cArrA = com.e.b.q.a(f ^ (-8505602535158831873L), charArray, i2);
        qVar.b = 4;
        while (true) {
            int i3 = qVar.b;
            if (i3 >= cArrA.length) {
                String str2 = new String(cArrA, 4, cArrA.length - 4);
                $11 = ($10 + 121) % 128;
                objArr[0] = str2;
                return;
            }
            int i4 = i3 - 4;
            qVar.e = i4;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i3] ^ cArrA[i3 % 4]), Long.valueOf(i4), Long.valueOf(f)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1982;
                    int packedPositionChild = 18 - ExpandableListView.getPackedPositionChild(0L);
                    char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    byte b = (byte) 0;
                    byte b2 = (byte) (b - 1);
                    String str$$e = $$e(b, b2, (byte) (b2 + 1));
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, packedPositionChild, threadPriority, 1999382606, false, str$$e, new Class[]{cls, cls, cls});
                }
                cArrA[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    int deadChar = KeyEvent.getDeadChar(0, 0) + 2079;
                    int i5 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 20;
                    char c = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 56877);
                    byte b3 = (byte) ($$d & 5);
                    byte b4 = (byte) (-b3);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, i5, c, 1600006126, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void r(short r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 2
            int r6 = 99 - r6
            int r7 = r7 * 2
            int r7 = 4 - r7
            int r8 = r8 * 3
            int r8 = r8 + 1
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.w.$$a
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2e
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r7 = -r7
            int r6 = r6 + r7
            int r7 = r0 + 1
            r0 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.w.r(short, byte, short, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0147  */
    /* JADX WARN: Code duplicated, block: B:45:0x014a  */
    /* JADX WARN: Code duplicated, block: B:47:0x014e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0150  */
    /* JADX WARN: Code duplicated, block: B:51:0x0157  */
    /* JADX WARN: Code duplicated, block: B:52:0x0182  */
    @Override // com.assaabloy.mobilekeys.api.internal.q.e.d
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d b() throws Throwable {
        boolean z;
        try {
            Context context = this.d;
            String str = this.e;
            int i2 = (m + 31) % 128;
            o = i2;
            m = (i2 + 79) % 128;
            try {
                Object[] objArr = new Object[1];
                p("\u0018\u0005\f\u0003\u0006\t\f\b\u000f\n\u0006\u0004\u000e\u0006\u0002\u0006\u0007\u0006\u0006\u0004\u0010\u0001㘕", (byte) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 39), 23 - (ViewConfiguration.getLongPressTimeout() >> 16), objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                p("\u0007\u000f\u000e\u0006\u0012\u0006\u0001\n\u0013\u000e\u0012\u0002㙤", (byte) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 119), 13 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr2);
                Closeable closeable = (Closeable) cls.getMethod((String) objArr2[0], String.class).invoke(context, str);
                try {
                    byte[] bArr = new byte[16];
                    if (((FileInputStream) closeable).read(bArr) != 16) {
                        InternalErrorCode internalErrorCode = InternalErrorCode.INTERNAL_ERROR;
                        Object[] objArr3 = new Object[1];
                        q("用畮퐶뙭ᦘ諌\udd85갎ﶥ㽰郹Ϭ撗ꀜள鐕\ueff1⢠芉洟固再㗡\ue630\ud9c9\uda9a괞缘䀳䏹␘\uf030쬖\uf4d6弨䥯㈅紩홟솔ꔠ\ue632䥫媷ⱕ潜쁧폙钼遡", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr3);
                        throw new ApiException(internalErrorCode, ((String) objArr3[0]).intern(), MobileKeysApiAdditionalErrorCode.READ_WRAPPING_KEY_FAILED);
                    }
                    SharedPreferences.Editor editorEdit = e(this.d).edit();
                    Object[] objArr4 = new Object[1];
                    q("곱겦췼꾔⩭\ue9c7\uee58켹⑉⚗ꍊ惨뵾립㡙\uf71e㘖ㅈ넽ณ輔䡹؉蔹:", Color.argb(0, 0, 0, 0), objArr4);
                    if (!editorEdit.putString(((String) objArr4[0]).intern(), HexUtils.toHex(bArr)).commit()) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(closeable, (Throwable) null);
                        return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
                    }
                    Context context2 = this.d;
                    String str2 = this.e;
                    o = (m + 73) % 128;
                    try {
                        Object[] objArr5 = new Object[1];
                        p("\u0018\u0005\f\u0003\u0006\t\f\b\u000f\n\u0006\u0004\u000e\u0006\u0002\u0006\u0007\u0006\u0006\u0004\u0010\u0001㘕", (byte) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 40), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 23, objArr5);
                        Class<?> cls2 = Class.forName((String) objArr5[0]);
                        Object[] objArr6 = new Object[1];
                        p("\u000e\f\u0001\n\u0006\u0010\u0012\u0006\u0001\n", (byte) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 82), 10 - ((Process.getThreadPriority(0) + 20) >> 6), objArr6);
                        ((Boolean) cls2.getMethod((String) objArr6[0], String.class).invoke(context2, str2)).getClass();
                        com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d enumC0104d = com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.d;
                        CloseableKt.closeFinally(closeable, (Throwable) null);
                        return enumC0104d;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th2;
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(closeable, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                Throwable cause2 = th5.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th5;
            }
        } catch (Exception e) {
            if (e instanceof FileNotFoundException) {
                return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.c;
            }
            if (e instanceof GeneralSecurityException) {
                z = true;
            } else {
                z = e instanceof IOException;
            }
            if (z) {
                Log4KeysLogger log4KeysLogger = this.a;
                Object[] objArr7 = new Object[1];
                q("\ud94a\ud91d鞦\uf5eeዚ䐥훏拻凒糭鯽촊좺\ue3e7î嫼䏒欒覊ꏱ摒ቜ㺯⣚痢餡ꙝ놮\uec48u⽛㺑杷띐吣螮鹢㺽\udd09\u0f70आꗤ䈃鑟耿Ⲋ쬮ᴷ㣗폺烀樸뎊嫱鱗\uf312⫰쇅溇磢ꖈ䥬鞭쇄\udcbb\uf018Ღ仙", (-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr7);
                log4KeysLogger.error(((String) objArr7[0]).intern(), (Throwable) e);
                this.b.c(new com.assaabloy.mobilekeys.api.internal.statistics.e(e, com.assaabloy.mobilekeys.api.internal.statistics.e.d.a, this.c.t()));
            } else {
                Log4KeysLogger log4KeysLogger2 = this.a;
                Object[] objArr8 = new Object[1];
                q("\ud94a\ud91d鞦\uf5eeዚ䐥훏拻凒糭鯽촊좺\ue3e7î嫼䏒欒覊ꏱ摒ቜ㺯⣚痢餡ꙝ놮\uec48u⽛㺑杷띐吣螮鹢㺽\udd09\u0f70आꗤ䈃鑟耿Ⲋ쬮ᴷ㣗폺烀樸뎊嫱鱗\uf312⫰쇅溇磢ꖈ䥬鞭쇄\udcbb\uf018Ღ仙", View.MeasureSpec.getMode(0), objArr8);
                log4KeysLogger2.error(((String) objArr8[0]).intern(), (Throwable) e);
            }
            InternalErrorCode internalErrorCode2 = InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED;
            Object[] objArr9 = new Object[1];
            q("撏擊詝\ue834ካ\uddbc횏גּ\uec01愖鮿品畿︤²쌿﹃益觎㩴䝂\u0fee㻼넎졦蓫ꘚ⡫冑ᷗ⼍ꝍ\udabeꪣ否Ṑ", ImageFormat.getBitsPerPixel(0) + 1, objArr9);
            throw new ApiException(internalErrorCode2, e, ((String) objArr9[0]).intern(), MobileKeysApiAdditionalErrorCode.ESP_MIGRATION_FAILED);
        }
        if (e instanceof FileNotFoundException) {
            return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.c;
        }
        if (e instanceof GeneralSecurityException) {
            z = true;
        } else {
            z = e instanceof IOException;
        }
        if (z) {
            Log4KeysLogger log4KeysLogger3 = this.a;
            Object[] objArr10 = new Object[1];
            q("\ud94a\ud91d鞦\uf5eeዚ䐥훏拻凒糭鯽촊좺\ue3e7î嫼䏒欒覊ꏱ摒ቜ㺯⣚痢餡ꙝ놮\uec48u⽛㺑杷띐吣螮鹢㺽\udd09\u0f70आꗤ䈃鑟耿Ⲋ쬮ᴷ㣗폺烀樸뎊嫱鱗\uf312⫰쇅溇磢ꖈ䥬鞭쇄\udcbb\uf018Ღ仙", (-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr10);
            log4KeysLogger3.error(((String) objArr10[0]).intern(), (Throwable) e);
            this.b.c(new com.assaabloy.mobilekeys.api.internal.statistics.e(e, com.assaabloy.mobilekeys.api.internal.statistics.e.d.a, this.c.t()));
        } else {
            Log4KeysLogger log4KeysLogger4 = this.a;
            Object[] objArr11 = new Object[1];
            q("\ud94a\ud91d鞦\uf5eeዚ䐥훏拻凒糭鯽촊좺\ue3e7î嫼䏒欒覊ꏱ摒ቜ㺯⣚痢餡ꙝ놮\uec48u⽛㺑杷띐吣螮鹢㺽\udd09\u0f70आꗤ䈃鑟耿Ⲋ쬮ᴷ㣗폺烀樸뎊嫱鱗\uf312⫰쇅溇磢ꖈ䥬鞭쇄\udcbb\uf018Ღ仙", View.MeasureSpec.getMode(0), objArr11);
            log4KeysLogger4.error(((String) objArr11[0]).intern(), (Throwable) e);
        }
        InternalErrorCode internalErrorCode3 = InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED;
        Object[] objArr12 = new Object[1];
        q("撏擊詝\ue834ካ\uddbc횏גּ\uec01愖鮿品畿︤²쌿﹃益觎㩴䝂\u0fee㻼넎졦蓫ꘚ⡫冑ᷗ⼍ꝍ\udabeꪣ否Ṑ", ImageFormat.getBitsPerPixel(0) + 1, objArr12);
        throw new ApiException(internalErrorCode3, e, ((String) objArr12[0]).intern(), MobileKeysApiAdditionalErrorCode.ESP_MIGRATION_FAILED);
    }

    static void e() {
        l = new char[]{62975, 62951, 62945, 62950, 62963, 62972, 62928, 62909, 62970, 62973, 62960, 62966, 62974, 62967, 62938, 62984, 62933, 62947, 62985, 62965, 62962, 62955, 62987, 62961, 62964};
        n = (char) 49164;
    }

    public static Object[] e(int i2, int i3) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        String str;
        boolean zEquals;
        boolean zEquals2;
        o = (m + 111) % 128;
        try {
            Object[] objArr3 = new Object[1];
            k(null, Color.alpha(0) + SignalFilter.MAX_RSSI, null, "\u0095\u0089\u008e\u0090\u0089\u0086\u0086\u008c\u0094\u0082\u0089\u0087\u0087\u0093\u0092\u0089\u0091\u008b\u0085", objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            q("⟀➷\ue92c護稹볦븤騼꽁ɠ\uf31f㗬㙿鵔栤ꈧ봚ᖫ\ue16f嬽Ѕ沄", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr4);
            String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
            int i4 = 0;
            while (true) {
                if (i4 >= 2) {
                    objArr = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                    int i5 = ~i2;
                    int i10 = ~(737406560 | i5);
                    int i11 = i3 + (-903178428) + ((i10 | (-9693116)) * 764) + (((~(i5 | (-9693116))) | 9692704) * (-1528)) + (((-727714268) | i10) * 764);
                    int i12 = (i11 << 13) ^ i11;
                    int i13 = i12 ^ (i12 >>> 17);
                    break;
                }
                String str2 = strArr[i4];
                Object[] objArr5 = new Object[1];
                q("璂瓣\ue577蜣⢻裮\uecab긲ﰅ\u0e3cꆓƊ攽鄎㫁阈\uee5f᧧돲漳", View.resolveSize(0, 0), objArr5);
                Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                    o = (m + 47) % 128;
                    objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 1}, null, new int[1]};
                    int iMyPid = Process.myPid();
                    int i14 = ~iMyPid;
                    int i15 = i3 + 1752089220 + (((~((-916032274) | i14)) | 880806673 | (~(188318828 | i14))) * (-1136)) + (((~((-916032274) | iMyPid)) | (~(188318828 | iMyPid)) | (~((-153093229) | i14))) * (-568)) + (((~(iMyPid | (-880806674))) | (~(i14 | (-188318829))) | (~(916032273 | i14))) * 568) + 16;
                    int i16 = (i15 << 13) ^ i15;
                    int i17 = i16 ^ (i16 >>> 17);
                    ((int[]) objArr[3])[0] = i17 ^ (i17 << 5);
                    break;
                }
                i4++;
            }
        } catch (Exception unused) {
            objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 2}, null, new int[]{i ^ (i << 5)}};
            int i18 = i3 + (((~((-311145326) | i2)) | 174055514) * 398) + 1109699398 + (((~((-311145326) | (~i2))) | 174055514) * 398) + 16;
            int i19 = (i18 << 13) ^ i18;
            int i20 = i19 ^ (i19 >>> 17);
        }
        if (i2 != ((int[]) objArr[1])[0]) {
            return objArr;
        }
        try {
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
            if (objE == null) {
                int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1916;
                int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 19;
                char modifierMetaStateMask = (char) (51162 - ((byte) KeyEvent.getModifierMetaStateMask()));
                byte b = (byte) 0;
                byte b2 = b;
                Object[] objArr6 = new Object[1];
                r(b, b2, b2, objArr6);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, threadPriority, modifierMetaStateMask, -895790441, false, (String) objArr6[0], new Class[0]);
            }
            long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
            long j2 = -346500210;
            long j3 = 370;
            long j4 = (j3 * j2) + (j3 * jLongValue);
            long j5 = -369;
            long priority = Thread.currentThread().getPriority();
            char c = 0;
            long j10 = -1;
            long j11 = priority ^ j10;
            long j12 = (j2 ^ j10) | j11;
            long j13 = j4 + ((j2 | jLongValue | j11) * j5) + (j5 * (jLongValue | (j12 ^ j10))) + (((long) 369) * (((j12 | jLongValue) ^ j10) | (((jLongValue ^ j10) | j2) ^ j10) | ((priority | j2) ^ j10))) + ((long) 695699033);
            int i21 = ~((int) SystemClock.uptimeMillis());
            int i22 = ((int) (j13 >> 32)) & (1191746252 + (((~(1739102846 | i21)) | 1118638038) * (-983)) + (((~(i21 | 1118638038)) | 620793896) * 983));
            int id = (int) Thread.currentThread().getId();
            int i23 = (-1892466147) + ((~((-610304408) | id)) * 216);
            int i24 = ~id;
            if ((i22 | (((int) j13) & (i23 + (((-69206406) | i24) * (-216)) + (((~(i24 | (-610304408))) | (-826922003)) * 216)))) == 1) {
                o = (m + 1) % 128;
                objArr2 = new Object[]{new int[]{i2}, new int[]{i2 ^ 10}, null, new int[]{i ^ (i << 5)}};
                int i25 = ~((-343950018) | i2);
                int i26 = ~i2;
                int i27 = i3 + (-2110727352) + ((i2 | 378421987) * (-50)) + ((i25 | (~((-5341441) | i26))) * 50) + (((~(378421987 | i26)) | (~((-349291458) | i26)) | 5341440) * 50) + 16;
                int i28 = (i27 << 13) ^ i27;
                int i29 = i28 ^ (i28 >>> 17);
            } else {
                objArr2 = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[1]};
                int i30 = ~((int) Runtime.getRuntime().totalMemory());
                int i31 = i3 + 342501656 + (((-138543105) | i30) * 494) + (((~(i30 | 564000092)) | (-677372949)) * 494);
                int i32 = (i31 << 13) ^ i31;
                int i33 = i32 ^ (i32 >>> 17);
                ((int[]) objArr2[3])[0] = i33 ^ (i33 << 5);
            }
            if (i2 != ((int[]) objArr2[1])[0]) {
                return objArr2;
            }
            try {
                Object[] objArr7 = new Object[1];
                q("恔恻븓\udc5a늬ʊ皡\u2457\ue893啚㮘讳燪쩼ꂉᰆ愈䊄⧯\ue544䎓㯦黁湫첽낲ش\uf70f啃⦖輦砼\ude7e黳\uf408섿❠᜶絡䧋뀝谒\ue258틳", ViewConfiguration.getKeyRepeatTimeout() >> 16, objArr7);
                File file = new File(((String) objArr7[0]).intern());
                if (file.canRead()) {
                    FileReader fileReader = new FileReader(file);
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    try {
                        String line = bufferedReader.readLine();
                        Object[] objArr8 = new Object[1];
                        q("菻莕崠㽵詰乴뉴", AndroidCharacter.getMirror('0') - '0', objArr8);
                        if (line.equals(((String) objArr8[0]).intern())) {
                            fileReader.close();
                            bufferedReader.close();
                            str = null;
                        } else {
                            fileReader.close();
                            bufferedReader.close();
                            str = line;
                        }
                    } catch (Throwable th2) {
                        fileReader.close();
                        bufferedReader.close();
                        throw th2;
                    }
                } else {
                    str = null;
                }
            } catch (Exception unused2) {
            }
            try {
                Object[] objArr9 = new Object[1];
                q("ḫḄᇚ玐㠇⮣ﰁൢ隠𧻓넮ꊍྈ旿⨮㕹蓡\ued46ꍈ챨㶤鑦ᑡ䝞닂ύ貘\ude0b⬾蘞ք儞ꀟㄭ纩", (-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr9);
                File file2 = new File(((String) objArr9[0]).intern());
                if (file2.canRead()) {
                    FileReader fileReader2 = new FileReader(file2);
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                    try {
                        String line2 = bufferedReader2.readLine();
                        Object[] objArr10 = new Object[1];
                        q("穄穵ڹ㨭䇸", ViewConfiguration.getKeyRepeatDelay() >> 16, objArr10);
                        zEquals = line2.equals(((String) objArr10[0]).intern());
                        fileReader2.close();
                        bufferedReader2.close();
                    } catch (Throwable th3) {
                        fileReader2.close();
                        bufferedReader2.close();
                        throw th3;
                    }
                } else {
                    int i34 = (o + 61) % 128;
                    m = i34;
                    o = (i34 + 89) % 128;
                    zEquals = false;
                }
            } catch (Exception unused3) {
                zEquals = false;
            }
            if (zEquals) {
                try {
                    Object[] objArr11 = new Object[1];
                    k(null, 127 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), null, "\u0086\u008c\u0099\u0087\u0086\u0085\u0090\u0083\u0082\u008e\u0096\u0087\u0086\u0085\u0090\u0083\u0082\u008e\u0096\u0087\u0093\u0092\u0089\u0095\u0096\u0098\u0089\u0086\u0082\u0089\u0097\u0096\u008b\u008a\u008b\u0096", objArr11);
                    File file3 = new File(((String) objArr11[0]).intern());
                    if (file3.canRead()) {
                        FileReader fileReader3 = new FileReader(file3);
                        BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                        try {
                            String line3 = bufferedReader3.readLine();
                            Object[] objArr12 = new Object[1];
                            q("穄穵ڹ㨭䇸", (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 1, objArr12);
                            zEquals2 = line3.equals(((String) objArr12[0]).intern());
                            fileReader3.close();
                            bufferedReader3.close();
                        } catch (Throwable th4) {
                            fileReader3.close();
                            bufferedReader3.close();
                            throw th4;
                        }
                    } else {
                        zEquals2 = false;
                    }
                } catch (Exception unused4) {
                }
                if (zEquals2 && str != null) {
                    m = (o + 15) % 128;
                    Object[] objArr13 = {new int[]{i2}, new int[]{i2 ^ 20}, str, new int[1]};
                    int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                    int i35 = ~iMaxMemory;
                    int i36 = i3 + 116255391 + (((~((-558241824) | i35)) | (~(iMaxMemory | 169471621))) * 333) + (((~(iMaxMemory | (-558241824))) | (~(i35 | 169471621))) * 333) + 16;
                    int i37 = i36 ^ (i36 << 13);
                    int i38 = i37 ^ (i37 >>> 17);
                    ((int[]) objArr13[3])[0] = i38 ^ (i38 << 5);
                    return objArr13;
                }
                c = 0;
            }
            Object[] objArr14 = new Object[4];
            int[] iArr = new int[1];
            objArr14[c] = iArr;
            int[] iArr2 = new int[1];
            objArr14[1] = iArr2;
            objArr14[3] = new int[1];
            iArr[c] = i2;
            iArr2[c] = i2;
            objArr14[2] = null;
            int iNextInt = new Random().nextInt(406749531);
            int i39 = i3 + (-1809117756) + (((~((-77597026) | iNextInt)) | 805310470) * (-756)) + (((~iNextInt) | (-77597026)) * 756);
            int i40 = i39 ^ (i39 << 13);
            int i41 = i40 ^ (i40 >>> 17);
            ((int[]) objArr14[3])[0] = i41 ^ (i41 << 5);
            return objArr14;
        } catch (Throwable th5) {
            Throwable cause = th5.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th5;
        }
    }
}
