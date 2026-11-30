package com.assaabloy.mobilekeys.api.analytics.c.a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.s;
import java.lang.reflect.Method;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;

    @Nullable
    private static e a;

    @NotNull
    public static final C0080e b;
    private static char[] f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private int c;
    private int d;
    private int e;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.analytics.c.a.e$e, reason: collision with other inner class name */
    public static final class C0080e {
        private C0080e() {
        }

        private static e d(Context context) {
            ApplicationInfo applicationInfo;
            String packageName = context.getPackageName();
            byte b = 0;
            try {
                if (Build.VERSION.SDK_INT >= 33) {
                    applicationInfo = context.getPackageManager().getApplicationInfo(packageName, PackageManager.ApplicationInfoFlags.of(128L));
                    Intrinsics.checkNotNullExpressionValue(applicationInfo, ResidentOffersDataFactory.EMPTY_STRING);
                } else {
                    applicationInfo = context.getPackageManager().getApplicationInfo(packageName, 128);
                    Intrinsics.checkNotNullExpressionValue(applicationInfo, ResidentOffersDataFactory.EMPTY_STRING);
                }
                Bundle bundle = ((PackageItemInfo) applicationInfo).metaData;
                if (bundle == null) {
                    bundle = new Bundle();
                }
                return new e(bundle, b);
            } catch (PackageManager.NameNotFoundException unused) {
                return new e(b);
            }
        }

        @JvmStatic
        @NotNull
        public final e b(@NotNull Context context) {
            e eVarC;
            Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
            synchronized (this) {
                try {
                    if (e.c() == null) {
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, ResidentOffersDataFactory.EMPTY_STRING);
                        e.d(d(applicationContext));
                    }
                    eVarC = e.c();
                    Intrinsics.checkNotNull(eVarC, ResidentOffersDataFactory.EMPTY_STRING);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return eVarC;
        }

        public /* synthetic */ C0080e(byte b) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r7, byte r8, short r9) {
        /*
            int r9 = r9 + 117
            int r8 = r8 * 4
            int r8 = 3 - r8
            byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.a.e.$$a
            int r7 = r7 * 4
            int r7 = r7 + 1
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r0
            r4 = r2
            r0 = r9
            r9 = r8
            goto L2d
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            int r8 = r8 + 1
            if (r4 != r7) goto L26
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L26:
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r0
            r0 = r6
        L2d:
            int r8 = r8 + r0
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.a.e.$$c(int, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        g = 1;
        h = 0;
        i = 1;
        d();
        b = new C0080e((byte) 0);
        int i2 = j + 61;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private e(Bundle bundle) throws Throwable {
        this.c = 60000;
        this.e = 80;
        this.d = 40;
        if (bundle != null) {
            Object[] objArr = new Object[1];
            k(true, "\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000", new int[]{0, 68, 0, 0}, objArr);
            this.c = bundle.getInt(((String) objArr[0]).intern(), this.c);
            Object[] objArr2 = new Object[1];
            k(false, "\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001", new int[]{68, 65, 0, 0}, objArr2);
            this.e = bundle.getInt(((String) objArr2[0]).intern(), this.e);
            Object[] objArr3 = new Object[1];
            k(true, "\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000", new int[]{133, 66, 102, 0}, objArr3);
            int i2 = bundle.getInt(((String) objArr3[0]).intern(), this.d);
            this.d = i2;
            if (this.e > 80 || i2 > 40) {
                Object[] objArr4 = new Object[1];
                k(true, null, new int[]{199, 48, 139, 22}, objArr4);
                throw new RuntimeException(((String) objArr4[0]).intern());
            }
        }
    }

    public static final /* synthetic */ e c() {
        int i2 = i;
        int i3 = i2 + 105;
        h = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        e eVar = a;
        int i4 = i2 + 19;
        h = i4 % 128;
        if (i4 % 2 == 0) {
            return eVar;
        }
        throw null;
    }

    public static final /* synthetic */ void d(e eVar) {
        int i2 = (h + 83) % 128;
        i = i2;
        a = eVar;
        int i3 = i2 + 31;
        h = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    static void init$0() {
        $$a = new byte[]{19, 98, 20, 5};
        $$b = 23;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0100 A[Catch: all -> 0x01e7, TryCatch #0 {all -> 0x01e7, blocks: (B:10:0x003a, B:12:0x004b, B:14:0x008b, B:32:0x00e7, B:34:0x0100, B:35:0x0132, B:44:0x01a2, B:46:0x01b4, B:47:0x01dd, B:38:0x0145, B:40:0x0160, B:41:0x018e), top: B:71:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0142  */
    /* JADX WARN: Code duplicated, block: B:40:0x0160 A[Catch: all -> 0x01e7, TryCatch #0 {all -> 0x01e7, blocks: (B:10:0x003a, B:12:0x004b, B:14:0x008b, B:32:0x00e7, B:34:0x0100, B:35:0x0132, B:44:0x01a2, B:46:0x01b4, B:47:0x01dd, B:38:0x0145, B:40:0x0160, B:41:0x018e), top: B:71:0x003a }] */
    private static void k(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i2;
        char c;
        Object objE;
        Object objE2;
        float f2;
        String str2 = str;
        $10 = ($11 + 77) % 128;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i10 = 2;
        int i11 = iArr[2];
        int i12 = iArr[3];
        char[] cArr = f;
        Class cls = Integer.TYPE;
        float f3 = 0.0f;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i13 = 0;
            while (i13 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i13])};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE3 == null) {
                        f2 = f3;
                        int i14 = (TypedValue.complexToFraction(i3, f3, f3) > f2 ? 1 : (TypedValue.complexToFraction(i3, f3, f3) == f2 ? 0 : -1)) + 1934;
                        int tapTimeout = 20 - (ViewConfiguration.getTapTimeout() >> 16);
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i3, i3));
                        byte b2 = (byte) i3;
                        byte b3 = b2;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i14, tapTimeout, cLastIndexOf, -1365535612, false, $$c(b2, b3, (byte) (b3 + 3)), new Class[]{cls});
                    } else {
                        f2 = f3;
                    }
                    cArr2[i13] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                    i13++;
                    f3 = f2;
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
        float f4 = f3;
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr2 != null) {
            int i15 = $10;
            $11 = (i15 + 55) % 128;
            char[] cArr4 = new char[i5];
            sVar.e = 0;
            $11 = (i15 + 5) % 128;
            char c2 = 0;
            while (true) {
                int i16 = sVar.e;
                if (i16 >= i5) {
                    break;
                }
                int i17 = $10 + 105;
                $11 = i17 % 128;
                if (i17 % 2 != 0) {
                    c = 1;
                    if (bArr2[i16] == 1) {
                        char c3 = cArr3[i16];
                        Object[] objArr3 = new Object[i10];
                        objArr3[c] = Integer.valueOf(c2);
                        objArr3[0] = Integer.valueOf(c3);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = b4;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1658, 19 - (AudioTrack.getMinVolume() > f4 ? 1 : (AudioTrack.getMinVolume() == f4 ? 0 : -1)), (char) Color.blue(0), 1956421081, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr3[i16]), Integer.valueOf(c2)};
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE == null) {
                            byte b10 = (byte) 0;
                            byte b11 = b10;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(1621 - KeyEvent.normalizeMetaState(0), (KeyEvent.getMaxKeyCode() >> 16) + 18, (char) (ViewConfiguration.getTapTimeout() >> 16), -1206098790, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE).invoke(null, objArr4)).charValue();
                    }
                } else if (bArr2[i16] == 0) {
                    c = 1;
                    char c4 = cArr3[i16];
                    Object[] objArr5 = new Object[i10];
                    objArr5[c] = Integer.valueOf(c2);
                    objArr5[0] = Integer.valueOf(c4);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1658, 19 - (AudioTrack.getMinVolume() > f4 ? 1 : (AudioTrack.getMinVolume() == f4 ? 0 : -1)), (char) Color.blue(0), 1956421081, false, $$c(b12, b13, (byte) (b13 + 1)), new Class[]{cls, cls});
                    }
                    cArr4[i16] = ((Character) ((Method) objE2).invoke(null, objArr5)).charValue();
                } else {
                    Object[] objArr6 = {Integer.valueOf(cArr3[i16]), Integer.valueOf(c2)};
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE == null) {
                        byte b14 = (byte) 0;
                        byte b15 = b14;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1621 - KeyEvent.normalizeMetaState(0), (KeyEvent.getMaxKeyCode() >> 16) + 18, (char) (ViewConfiguration.getTapTimeout() >> 16), -1206098790, false, $$c(b14, b15, b15), new Class[]{cls, cls});
                    }
                    cArr4[i16] = ((Character) ((Method) objE).invoke(null, objArr6)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr7 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - (ViewConfiguration.getFadingEdgeLength() >> 16), 55 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (ViewConfiguration.getEdgeSlop() >> 16), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr7);
                i10 = 2;
            }
            cArr3 = cArr4;
        }
        if (i12 > 0) {
            char[] cArr5 = new char[i5];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i18 = i5 - i12;
            System.arraycopy(cArr5, 0, cArr3, i18, i12);
            System.arraycopy(cArr5, i12, cArr3, 0, i18);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            sVar.e = i2;
            while (true) {
                int i19 = sVar.e;
                if (i19 >= i5) {
                    break;
                }
                cArr6[i19] = cArr3[(i5 - i19) - 1];
                sVar.e = i19 + 1;
            }
            cArr3 = cArr6;
        }
        if (i11 > 0) {
            sVar.e = 0;
            while (true) {
                int i20 = sVar.e;
                if (i20 >= i5) {
                    break;
                }
                $10 = ($11 + 123) % 128;
                cArr3[i20] = (char) (cArr3[i20] - iArr[2]);
                sVar.e = i20 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    public final int a() {
        int i2 = i + 77;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return this.e;
        }
        throw null;
    }

    public final int b() {
        int i2 = (h + 79) % 128;
        i = i2;
        int i3 = this.c;
        h = (i2 + 43) % 128;
        return i3;
    }

    public final int e() {
        int i2 = i;
        int i3 = i2 + 71;
        h = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.d;
        if (i4 != 0) {
            int i10 = 40 / 0;
        }
        int i11 = i2 + 81;
        h = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 75 / 0;
        }
        return i5;
    }

    static void d() {
        f = new char[]{31686, 31638, 31643, 31620, 31643, 31644, 31617, 31659, 31656, 31645, 31620, 31616, 31657, 31690, 31674, 31640, 31639, 31642, 31646, 31657, 31659, 31643, 31638, 31646, 31622, 31618, 31638, 31639, 31655, 31687, 31648, 31643, 31638, 31646, 31622, 31618, 31638, 31639, 31639, 31671, 31675, 31644, 31640, 31671, 31648, 31622, 31647, 31640, 31640, 31640, 31642, 31637, 31640, 31646, 31677, 31651, 31620, 31645, 31639, 31633, 31633, 31642, 31619, 31642, 31671, 31677, 31646, 31641, 31681, 31641, 31646, 31677, 31671, 31642, 31619, 31642, 31633, 31633, 31639, 31645, 31620, 31651, 31677, 31646, 31640, 31637, 31642, 31640, 31640, 31640, 31647, 31622, 31648, 31671, 31640, 31644, 31675, 31671, 31639, 31639, 31638, 31618, 31622, 31646, 31638, 31643, 31648, 31687, 31655, 31639, 31638, 31618, 31622, 31646, 31638, 31643, 31659, 31657, 31646, 31642, 31639, 31640, 31674, 31688, 31650, 31634, 31637, 31638, 31656, 31658, 31643, 31643, 31646, 31645, 31527, 31527, 31528, 31567, 31561, 31544, 31550, 31523, 31524, 31544, 31575, 31552, 31550, 31549, 31520, 31524, 31567, 31537, 31521, 31548, 31524, 31532, 31528, 31548, 31549, 31565, 31597, 31558, 31521, 31548, 31524, 31532, 31528, 31548, 31549, 31549, 31581, 31553, 31522, 31550, 31581, 31558, 31532, 31525, 31550, 31550, 31550, 31520, 31547, 31550, 31524, 31555, 31561, 31530, 31523, 31549, 31543, 31543, 31520, 31529, 31520, 31581, 31555, 31524, 31551, 31519, 31488, 31519, 31492, 31473, 31498, 31501, 31499, 31579, 31502, 31488, 31472, 31495, 31516, 31473, 31579, 31490, 31492, 31489, 31497, 31498, 31550, 31503, 31492, 31496, 31492, 31495, 31579, 31496, 31472, 31496, 31492, 31475, 31516, 31496, 31579, 31488, 31491, 31503, 31579, 31502, 31519, 31488, 31488, 31518, 31475, 31488, 31579};
    }

    private e() {
        this((Bundle) null);
    }

    public /* synthetic */ e(byte b2) {
        this();
    }

    public /* synthetic */ e(Bundle bundle, byte b2) {
        this(bundle);
    }
}
