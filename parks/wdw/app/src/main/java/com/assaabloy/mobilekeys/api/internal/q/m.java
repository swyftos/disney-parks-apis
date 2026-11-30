package com.assaabloy.mobilekeys.api.internal.q;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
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
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class m {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;

    @NotNull
    public static final m a;
    private static int[] b;
    private static final com.assaabloy.seos.c.c.a c;

    @NotNull
    private static final com.assaabloy.seos.c.c.b.InterfaceC0111b d;
    private static int e;
    private static int f;
    private static int i;
    private static int j;

    public static final class a implements com.assaabloy.seos.c.c.b.c {
        private static int a = 1;
        private static int b;

        @NotNull
        private final r.e c;
        private final com.assaabloy.mobilekeys.api.internal.q.d d;

        public a(@NotNull Context context, @NotNull String str, @NotNull r.e eVar, @NotNull com.assaabloy.mobilekeys.api.internal.statistics.h hVar) {
            Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
            this.c = eVar;
            this.d = p.d(context, str, hVar);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:12:0x003a  */
        /* JADX WARN: Code duplicated, block: B:16:0x0056 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:17:0x0057  */
        /* JADX WARN: Code duplicated, block: B:8:0x0025  */
        @Override // com.assaabloy.seos.c.c.b.c
        @NotNull
        public final byte[] a() {
            int i;
            byte[] bArr;
            int i2;
            int i3 = b;
            int i4 = ((i3 | 17) << 1) - (i3 ^ 17);
            a = i4 % 128;
            int i5 = i4 % 2;
            byte[][] bArrD = this.d.b().d();
            if (i5 != 0) {
                if (bArrD != null) {
                    int i10 = b + 13;
                    a = i10 % 128;
                    i = i10 % 2;
                    bArr = (byte[]) ArraysKt.firstOrNull(bArrD);
                    if (i != 0) {
                        throw null;
                    }
                    if (bArr == null) {
                    }
                }
                i2 = b + 123;
                a = i2 % 128;
                if (i2 % 2 != 0) {
                    return bArr;
                }
                throw null;
            }
            int i11 = 77 / 0;
            if (bArrD != null) {
                int i12 = b + 13;
                a = i12 % 128;
                i = i12 % 2;
                bArr = (byte[]) ArraysKt.firstOrNull(bArrD);
                if (i != 0) {
                    throw null;
                }
                if (bArr == null) {
                }
            }
            i2 = b + 123;
            a = i2 % 128;
            if (i2 % 2 != 0) {
                return bArr;
            }
            throw null;
            bArr = new byte[0];
            int i13 = a;
            b = (((i13 | 51) << 1) - (i13 ^ 51)) % 128;
            i2 = b + 123;
            a = i2 % 128;
            if (i2 % 2 != 0) {
                return bArr;
            }
            throw null;
        }

        @Override // com.assaabloy.seos.c.c.b.c
        public final void b() throws Throwable {
            int i = a;
            int i2 = (i & 69) + (i | 69);
            b = i2 % 128;
            if (i2 % 2 == 0) {
                this.d.a();
            } else {
                this.d.a();
                throw null;
            }
        }

        @Override // com.assaabloy.seos.c.c.b.c
        public final void d(@NotNull byte[] bArr) throws Throwable {
            int i = a;
            b = ((i ^ 39) + ((i & 39) << 1)) % 128;
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            if (!this.d.d()) {
                b = (a + 23) % 128;
                k.a aVar = k.c;
                k.a.a(this.d.e(), this.c);
                int i2 = a;
                b = (((i2 | 81) << 1) - (i2 ^ 81)) % 128;
            }
            this.d.a(new byte[][]{bArr});
            int i3 = a + 117;
            b = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        }
    }

    public /* synthetic */ class b {
        private static int b = 0;
        public static final /* synthetic */ int[] c;
        private static int d = 1;

        static {
            int[] iArr = new int[r.e.values().length];
            try {
                iArr[r.e.d.ordinal()] = 1;
                int i = b;
                d = ((i ^ 91) + ((i & 91) << 1)) % 128;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r.e.e.ordinal()] = 2;
                b = (d + 25) % 128;
            } catch (NoSuchFieldError unused2) {
            }
            c = iArr;
            int i2 = d;
            b = ((i2 & 51) + (i2 | 51)) % 128;
        }
    }

    public static final class c implements com.assaabloy.seos.c.c.i, com.assaabloy.seos.c.c.j {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char[] d;
        private static char f;
        private static int g;
        private static char h;
        private static char i;
        private static char j;
        private static int n;

        @Nullable
        private com.assaabloy.mobilekeys.api.internal.o.b a;

        @NotNull
        private final o e;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r7, int r8, short r9) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.m.c.$$a
                int r9 = r9 + 114
                int r8 = r8 * 4
                int r8 = 3 - r8
                int r7 = r7 * 4
                int r7 = r7 + 1
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r9
                r4 = r2
                r9 = r8
                goto L2a
            L15:
                r3 = r2
            L16:
                int r4 = r3 + 1
                int r8 = r8 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                if (r4 != r7) goto L25
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L25:
                r3 = r0[r8]
                r6 = r9
                r9 = r8
                r8 = r6
            L2a:
                int r3 = -r3
                int r8 = r8 + r3
                r3 = r9
                r9 = r8
                r8 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.m.c.$$c(int, int, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            g = 0;
            n = 1;
            d = new char[]{31682, 31637, 31637, 31643, 31643, 31641, 31640, 31636, 31644, 31663, 31656, 31647, 31661, 31654, 31642, 31637, 31642, 31644, 31641, 31640, 31642, 31621, 31620, 31618, 31644, 31636, 31659, 31661, 31636, 31641, 31643, 31636, 31658, 31633};
            j = (char) 57016;
            h = (char) 38794;
            i = (char) 41593;
            f = (char) 55386;
        }

        public c(@NotNull Context context) throws Throwable {
            Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
            Object[] objArr = new Object[1];
            k(false, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000", new int[]{0, 34, 0, 17}, objArr);
            String strIntern = ((String) objArr[0]).intern();
            Object[] objArr2 = new Object[1];
            l("皚䚹膒␗᱂\u245d窸嵨\uf113썗䟼䵘", 11 - (ViewConfiguration.getEdgeSlop() >> 16), objArr2);
            SharedPreferences sharedPreferencesA = com.assaabloy.mobilekeys.api.internal.b.d.a(context, strIntern, ((String) objArr2[0]).intern());
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesA, ResidentOffersDataFactory.EMPTY_STRING);
            this.e = new o(context, sharedPreferencesA);
        }

        static void init$0() {
            $$a = new byte[]{99, 85, 114, 58};
            $$b = 138;
        }

        private static void k(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            int i2;
            int i3;
            int i4;
            byte b;
            char[] cArr;
            char c;
            String str2 = str;
            int i5 = 2;
            Object bytes = str2;
            if (str2 != null) {
                int i10 = $11 + 91;
                $10 = i10 % 128;
                if (i10 % 2 != 0) {
                    str2.getBytes("ISO-8859-1");
                    throw null;
                }
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            com.e.b.s sVar = new com.e.b.s();
            int i11 = 0;
            int i12 = iArr[0];
            int i13 = iArr[1];
            int i14 = iArr[2];
            int i15 = iArr[3];
            char[] cArr2 = d;
            Class cls = Integer.TYPE;
            if (cArr2 != null) {
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                $11 = ($10 + 27) % 128;
                int i16 = 0;
                while (i16 < length) {
                    try {
                        int i17 = i5;
                        Object[] objArr2 = {Integer.valueOf(cArr2[i16])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            int scrollBarSize = 1934 - (ViewConfiguration.getScrollBarSize() >> 8);
                            int packedPositionGroup = 20 - ExpandableListView.getPackedPositionGroup(0L);
                            char threadPriority = (char) ((Process.getThreadPriority(i11) + 20) >> 6);
                            byte b2 = (byte) i11;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize, packedPositionGroup, threadPriority, -1365535612, false, $$c(b2, b3, (byte) (b3 | 6)), new Class[]{cls});
                        }
                        cArr3[i16] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i16++;
                        i5 = i17;
                        bArr = bArr;
                        i11 = 0;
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
            byte[] bArr2 = bArr;
            int i18 = i5;
            char[] cArr4 = new char[i13];
            System.arraycopy(cArr2, i12, cArr4, 0, i13);
            if (bArr2 != null) {
                int i19 = $10 + 25;
                $11 = i19 % 128;
                if (i19 % 2 == 0) {
                    b = 1;
                    sVar.e = 1;
                    cArr = new char[i13];
                    c = 1;
                } else {
                    b = 1;
                    sVar.e = 0;
                    cArr = new char[i13];
                    c = 0;
                }
                while (true) {
                    int i20 = sVar.e;
                    if (i20 >= i13) {
                        break;
                    }
                    if (bArr2[i20] == b) {
                        char c2 = cArr4[i20];
                        Object[] objArr3 = new Object[i18];
                        objArr3[b] = Integer.valueOf(c);
                        objArr3[0] = Integer.valueOf(c2);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarSize() >> 8) + 1659, 19 - (KeyEvent.getMaxKeyCode() >> 16), (char) Color.argb(0, 0, 0, 0), 1956421081, false, $$c(b4, b4, (byte) $$a.length), new Class[]{cls, cls});
                        }
                        cArr[i20] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr4[i20]), Integer.valueOf(c)};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE3 == null) {
                            byte b5 = (byte) 0;
                            byte b10 = b5;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getDoubleTapTimeout() >> 16) + 1621, KeyEvent.normalizeMetaState(0) + 18, (char) (ViewConfiguration.getPressedStateDuration() >> 16), -1206098790, false, $$c(b5, b10, (byte) (b10 + 3)), new Class[]{cls, cls});
                        }
                        cArr[i20] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                        $10 = ($11 + 49) % 128;
                    }
                    c = cArr[sVar.e];
                    Object[] objArr5 = {sVar, sVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getMode(0) + 421, 54 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (ViewConfiguration.getLongPressTimeout() >> 16), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    b = 1;
                    i18 = 2;
                }
                cArr4 = cArr;
            }
            if (i15 > 0) {
                char[] cArr5 = new char[i13];
                i2 = 0;
                System.arraycopy(cArr4, 0, cArr5, 0, i13);
                int i21 = i13 - i15;
                System.arraycopy(cArr5, 0, cArr4, i21, i15);
                System.arraycopy(cArr5, i15, cArr4, 0, i21);
            } else {
                i2 = 0;
            }
            if (z) {
                char[] cArr6 = new char[i13];
                sVar.e = i2;
                $11 = ($10 + 13) % 128;
                while (true) {
                    int i22 = sVar.e;
                    if (i22 >= i13) {
                        break;
                    }
                    int i23 = $11 + 91;
                    $10 = i23 % 128;
                    if (i23 % 2 != 0) {
                        cArr6[i22] = cArr4[i13 >>> i22];
                        i4 = i22 >>> 1;
                    } else {
                        cArr6[i22] = cArr4[(i13 - i22) - 1];
                        i4 = i22 + 1;
                    }
                    sVar.e = i4;
                }
                cArr4 = cArr6;
            }
            if (i14 > 0) {
                $11 = ($10 + 31) % 128;
                sVar.e = 0;
                while (true) {
                    int i24 = sVar.e;
                    if (i24 >= i13) {
                        break;
                    }
                    int i25 = $10 + 101;
                    $11 = i25 % 128;
                    if (i25 % 2 == 0) {
                        cArr4[i24] = (char) (cArr4[i24] + iArr[5]);
                        i3 = i24 / 0;
                    } else {
                        cArr4[i24] = (char) (cArr4[i24] - iArr[2]);
                        i3 = i24 + 1;
                    }
                    sVar.e = i3;
                }
            }
            objArr[0] = new String(cArr4);
        }

        private static void l(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray;
            if (str != null) {
                $10 = ($11 + 25) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.k kVar = new com.e.b.k();
            char[] cArr2 = new char[cArr.length];
            int i3 = 0;
            kVar.c = 0;
            int i4 = 2;
            char[] cArr3 = new char[2];
            while (true) {
                int i5 = kVar.c;
                if (i5 >= cArr.length) {
                    objArr[0] = new String(cArr2, 0, i2);
                    return;
                }
                cArr3[i3] = cArr[i5];
                char c = 1;
                cArr3[1] = cArr[i5 + 1];
                $10 = ($11 + 19) % 128;
                int i10 = 58224;
                int i11 = i3;
                while (i11 < 16) {
                    $10 = ($11 + 9) % 128;
                    char c2 = cArr3[c];
                    char c3 = cArr3[i3];
                    char c4 = c;
                    int i12 = (c3 + i10) ^ ((c3 << 4) + ((char) (((long) i) ^ (-6802317001536085062L))));
                    int i13 = c3 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(f);
                        objArr2[i4] = Integer.valueOf(i13);
                        objArr2[c4] = Integer.valueOf(i12);
                        objArr2[i3] = Integer.valueOf(c2);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b = (byte) i3;
                            byte b2 = b;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.red(i3) + 2001, 19 - View.MeasureSpec.makeMeasureSpec(i3, i3), (char) (36921 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), -1173732311, false, $$c(b, b2, b2), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr3[c4] = cCharValue;
                        char c5 = cArr3[i3];
                        int i14 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) j) ^ (-6802317001536085062L))));
                        int i15 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(h);
                        objArr3[i4] = Integer.valueOf(i15);
                        objArr3[c4] = Integer.valueOf(i14);
                        objArr3[i3] = Integer.valueOf(c5);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        if (objE2 == null) {
                            int i16 = i3;
                            byte b3 = (byte) i16;
                            byte b4 = b3;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2002 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 19 - View.resolveSizeAndState(i16, i16, i16), (char) ((KeyEvent.getMaxKeyCode() >> 16) + 36921), -1173732311, false, $$c(b3, b4, b4), new Class[]{cls, cls, cls, cls});
                        }
                        cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i10 -= 40503;
                        i11++;
                        c = c4;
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
                char c10 = c;
                int i18 = kVar.c;
                cArr2[i18] = cArr3[0];
                cArr2[i18 + 1] = cArr3[c10];
                Object[] objArr4 = new Object[i17];
                objArr4[c10] = kVar;
                objArr4[0] = kVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 872, 15 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (52121 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i4 = i17;
                i3 = 0;
            }
        }

        public final void a(@Nullable com.assaabloy.mobilekeys.api.internal.o.b bVar) {
            int i2 = n + 27;
            g = i2 % 128;
            int i3 = i2 % 2;
            this.a = bVar;
            if (i3 != 0) {
                throw null;
            }
        }

        @Override // com.assaabloy.seos.c.c.i
        @NotNull
        public final com.assaabloy.seos.c.j.r<SymmetricKey> b(@NotNull byte[] bArr) {
            n = (g + 97) % 128;
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            com.assaabloy.seos.c.j.r<SymmetricKey> rVarA = com.assaabloy.seos.c.j.r.a(m.a().c(this.e.a(bArr)));
            Intrinsics.checkNotNullExpressionValue(rVarA, ResidentOffersDataFactory.EMPTY_STRING);
            g = (n + 111) % 128;
            return rVarA;
        }

        @Override // com.assaabloy.seos.c.c.j
        @NotNull
        public final byte[] c(@NotNull byte[] bArr) throws Throwable {
            byte[] bArrB;
            int i2 = g + 21;
            n = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
                bArrB = this.e.b(bArr);
                Intrinsics.checkNotNullExpressionValue(bArrB, ResidentOffersDataFactory.EMPTY_STRING);
                int i3 = 78 / 0;
            } else {
                Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
                bArrB = this.e.b(bArr);
                Intrinsics.checkNotNullExpressionValue(bArrB, ResidentOffersDataFactory.EMPTY_STRING);
            }
            int i4 = g + 109;
            n = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 70 / 0;
            }
            return bArrB;
        }

        @Override // com.assaabloy.seos.c.c.j
        public final void d(@NotNull List<byte[]> list) throws Throwable {
            Intrinsics.checkNotNullParameter(list, ResidentOffersDataFactory.EMPTY_STRING);
            com.assaabloy.mobilekeys.api.internal.o.b bVar = this.a;
            if (bVar == null) {
                int i2 = g + 93;
                n = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
                return;
            }
            g = (n + 47) % 128;
            Iterator<byte[]> it = list.iterator();
            while (it.hasNext()) {
                int i3 = g + 109;
                n = i3 % 128;
                if (i3 % 2 == 0) {
                    String strA = com.assaabloy.mobilekeys.common.c.e.b.a(it.next());
                    Intrinsics.checkNotNullExpressionValue(strA, ResidentOffersDataFactory.EMPTY_STRING);
                    bVar.e(strA);
                    throw null;
                }
                String strA2 = com.assaabloy.mobilekeys.common.c.e.b.a(it.next());
                Intrinsics.checkNotNullExpressionValue(strA2, ResidentOffersDataFactory.EMPTY_STRING);
                bVar.e(strA2);
            }
        }

        @Override // com.assaabloy.seos.c.c.i
        @NotNull
        public final com.assaabloy.seos.c.j.r<EccPrivateKey> e(@NotNull byte[] bArr) {
            int i2 = n + 109;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNullExpressionValue(com.assaabloy.seos.c.j.r.a(m.a().e(this.e.a(bArr))), ResidentOffersDataFactory.EMPTY_STRING);
                throw null;
            }
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            com.assaabloy.seos.c.j.r<EccPrivateKey> rVarA = com.assaabloy.seos.c.j.r.a(m.a().e(this.e.a(bArr)));
            Intrinsics.checkNotNullExpressionValue(rVarA, ResidentOffersDataFactory.EMPTY_STRING);
            return rVarA;
        }

        @Override // com.assaabloy.seos.c.c.j
        @NotNull
        public final byte[] a(@NotNull EncryptionAlgorithm encryptionAlgorithm, @NotNull byte[] bArr) throws Throwable {
            n = (g + 75) % 128;
            Intrinsics.checkNotNullParameter(encryptionAlgorithm, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            byte[] bArrB = this.e.b(bArr);
            Intrinsics.checkNotNullExpressionValue(bArrB, ResidentOffersDataFactory.EMPTY_STRING);
            n = (g + 123) % 128;
            return bArrB;
        }

        @Override // com.assaabloy.seos.c.c.j
        @NotNull
        public final byte[] d(@NotNull byte[] bArr) throws Throwable {
            int i2 = g + 107;
            n = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNullExpressionValue(this.e.b(bArr), ResidentOffersDataFactory.EMPTY_STRING);
                throw null;
            }
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            byte[] bArrB = this.e.b(bArr);
            Intrinsics.checkNotNullExpressionValue(bArrB, ResidentOffersDataFactory.EMPTY_STRING);
            return bArrB;
        }

        @Override // com.assaabloy.seos.c.c.i
        @NotNull
        public final com.assaabloy.seos.c.j.r<SymmetricKey> d(@NotNull EncryptionAlgorithm encryptionAlgorithm, @NotNull byte[] bArr) {
            n = (g + 13) % 128;
            Intrinsics.checkNotNullParameter(encryptionAlgorithm, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            com.assaabloy.seos.c.j.r<SymmetricKey> rVarA = com.assaabloy.seos.c.j.r.a(m.a().e(encryptionAlgorithm, this.e.a(bArr)));
            Intrinsics.checkNotNullExpressionValue(rVarA, ResidentOffersDataFactory.EMPTY_STRING);
            n = (g + 1) % 128;
            return rVarA;
        }
    }

    static final class d implements com.assaabloy.seos.c.c.i, com.assaabloy.seos.c.c.j {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char f;
        private static char g;
        private static char[] h;
        private static char j;
        private static int l;
        private static int m;
        private static char n;
        private static char o;

        @NotNull
        private final c a;

        @NotNull
        private final com.assaabloy.mobilekeys.api.internal.o.b d;

        @NotNull
        private final Context e;

        @NotNull
        private final SecureRandom i;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r5, short r6, short r7) {
            /*
                int r6 = r6 * 3
                int r6 = r6 + 4
                int r7 = r7 * 3
                int r7 = r7 + 1
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.m.d.$$c
                int r5 = r5 + 69
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L15
                r4 = r6
                r5 = r7
                r3 = r2
                goto L25
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r5
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r7) goto L23
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L23:
                r4 = r0[r6]
            L25:
                int r6 = r6 + 1
                int r4 = -r4
                int r5 = r5 + r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.m.d.$$e(int, short, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            m = 0;
            l = 1;
            h = new char[]{62974, 62972, 62966, 62970, 62912, 62973, 62951, 62945, 62962, 62944, 62963, 62947, 62967, 62965, 62961, 62975, 62984, 62913, 62954, 62985, 62928, 62909, 62960, 62968, 62964};
            g = (char) 49164;
            j = (char) 59755;
            f = (char) 38993;
            o = (char) 60132;
            n = (char) 5024;
        }

        public d(@NotNull Context context, @NotNull c cVar) {
            Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
            this.e = context;
            this.a = cVar;
            this.d = new com.assaabloy.mobilekeys.api.internal.o.b();
            this.i = new SecureRandom();
        }

        static void init$0() {
            $$a = new byte[]{15, 18, 78, -115};
            $$b = 47;
        }

        static void init$1() {
            $$c = new byte[]{2, 1, -97, -52};
            $$d = 168;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void k(short r5, short r6, byte r7, java.lang.Object[] r8) {
            /*
                int r5 = r5 * 3
                int r5 = 4 - r5
                int r6 = r6 * 3
                int r6 = r6 + 1
                int r7 = 101 - r7
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.m.d.$$a
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L15
                r4 = r7
                r3 = r2
                r7 = r5
                goto L2a
            L15:
                r3 = r7
                r7 = r5
                r5 = r3
                r3 = r2
            L19:
                byte r4 = (byte) r5
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r6) goto L28
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                r8[r2] = r5
                return
            L28:
                r4 = r0[r7]
            L2a:
                int r5 = r5 + r4
                int r7 = r7 + 1
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.m.d.k(short, short, byte, java.lang.Object[]):void");
        }

        private static void p(byte b, int i, String str, Object[] objArr) throws Throwable {
            char[] charArray;
            int i2;
            int length;
            char[] cArr;
            if (str != null) {
                $11 = ($10 + 111) % 128;
                charArray = str.toCharArray();
                $10 = ($11 + 47) % 128;
            } else {
                charArray = str;
            }
            char[] cArr2 = charArray;
            com.e.b.f fVar = new com.e.b.f();
            char[] cArr3 = h;
            Class cls = Integer.TYPE;
            char c = 2;
            int i3 = 0;
            int i4 = 1;
            if (cArr3 != null) {
                int i5 = $11 + 81;
                $10 = i5 % 128;
                if (i5 % 2 != 0) {
                    length = cArr3.length;
                    cArr = new char[length];
                } else {
                    length = cArr3.length;
                    cArr = new char[length];
                }
                int i10 = 0;
                while (i10 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr3[i10])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
                        if (objE == null) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, i3) + 2118;
                            int iResolveOpacity = 20 - Drawable.resolveOpacity(i3, i3);
                            char c2 = (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 15337);
                            byte b2 = $$c[i4];
                            byte b3 = (byte) (b2 - 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, iResolveOpacity, c2, 1923600289, false, $$e(b2, b3, b3), new Class[]{cls});
                        }
                        cArr[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i10++;
                        c = c;
                        i3 = i3;
                        i4 = i4;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr3 = cArr;
            }
            char c3 = c;
            int i11 = i3;
            int i12 = i4;
            Object[] objArr3 = {Integer.valueOf(g)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
            if (objE2 == null) {
                int mode = View.MeasureSpec.getMode(i11) + 2118;
                int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 21;
                char packedPositionGroup = (char) (15338 - ExpandableListView.getPackedPositionGroup(0L));
                byte b4 = $$c[i12];
                byte b5 = (byte) (b4 - 1);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(mode, packedPositionChild, packedPositionGroup, 1923600289, false, $$e(b4, b5, b5), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
            char[] cArr4 = new char[i];
            if (i % 2 != 0) {
                $11 = ($10 + 63) % 128;
                i2 = i - 1;
                cArr4[i2] = (char) (cArr2[i2] - b);
            } else {
                i2 = i;
            }
            if (i2 > i12) {
                int i13 = i11;
                while (true) {
                    fVar.a = i13;
                    int i14 = fVar.a;
                    if (i14 >= i2) {
                        break;
                    }
                    char c4 = cArr2[i14];
                    fVar.c = c4;
                    char c5 = cArr2[i14 + 1];
                    fVar.d = c5;
                    if (c4 == c5) {
                        cArr4[i14] = (char) (c4 - b);
                        cArr4[i14 + 1] = (char) (c5 - b);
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
                        objArr4[c3] = Integer.valueOf(cCharValue);
                        objArr4[1] = fVar;
                        objArr4[0] = fVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                        if (objE3 == null) {
                            int iIndexOf = 2386 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                            int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 17;
                            char c10 = (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 4679);
                            Class cls2 = Integer.TYPE;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, absoluteGravity, c10, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        int i15 = fVar.j;
                        if (iIntValue == i15) {
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = fVar;
                            objArr5[9] = Integer.valueOf(cCharValue);
                            objArr5[8] = fVar;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = fVar;
                            objArr5[4] = fVar;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[c3] = Integer.valueOf(cCharValue);
                            objArr5[1] = fVar;
                            objArr5[0] = fVar;
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                            if (objE4 == null) {
                                int scrollBarSize = 1199 - (ViewConfiguration.getScrollBarSize() >> 8);
                                int windowTouchSlop = 18 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                                char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                                byte b10 = (byte) ($$c[1] - 1);
                                byte b11 = b10;
                                String str$$e = $$e(b10, b11, b11);
                                Class cls3 = Integer.TYPE;
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize, windowTouchSlop, tapTimeout, -1162113200, false, str$$e, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                            int i16 = (fVar.e * cCharValue) + fVar.j;
                            int i17 = fVar.a;
                            cArr4[i17] = cArr3[iIntValue2];
                            cArr4[i17 + 1] = cArr3[i16];
                        } else {
                            int i18 = fVar.b;
                            int i19 = fVar.e;
                            if (i18 == i19) {
                                $10 = ($11 + 23) % 128;
                                int i20 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i20;
                                int i21 = ((i15 + cCharValue) - 1) % cCharValue;
                                fVar.j = i21;
                                int i22 = (i19 * cCharValue) + i21;
                                int i23 = fVar.a;
                                cArr4[i23] = cArr3[(i18 * cCharValue) + i20];
                                cArr4[i23 + 1] = cArr3[i22];
                            } else {
                                int i24 = (i18 * cCharValue) + i15;
                                int i25 = (i19 * cCharValue) + fVar.h;
                                int i26 = fVar.a;
                                cArr4[i26] = cArr3[i24];
                                cArr4[i26 + 1] = cArr3[i25];
                            }
                            i13 = fVar.a + 2;
                        }
                    }
                    i13 = fVar.a + 2;
                }
            }
            int i27 = 0;
            while (i27 < i) {
                int i28 = $11 + 35;
                $10 = i28 % 128;
                if (i28 % 2 != 0) {
                    cArr4[i27] = (char) (cArr4[i27] ^ 18808);
                    i27 += 52;
                } else {
                    cArr4[i27] = (char) (cArr4[i27] ^ 13722);
                    i27++;
                }
            }
            String str2 = new String(cArr4);
            $11 = ($10 + 101) % 128;
            objArr[0] = str2;
        }

        private static void q(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            if (str != null) {
                $11 = ($10 + 15) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.k kVar = new com.e.b.k();
            char[] cArr2 = new char[cArr.length];
            int i2 = 0;
            kVar.c = 0;
            int i3 = 2;
            char[] cArr3 = new char[2];
            while (true) {
                int i4 = kVar.c;
                if (i4 >= cArr.length) {
                    objArr[0] = new String(cArr2, 0, i);
                    return;
                }
                cArr3[i2] = cArr[i4];
                char c = 1;
                cArr3[1] = cArr[i4 + 1];
                int i5 = 58224;
                int i10 = i2;
                while (i10 < 16) {
                    char c2 = cArr3[c];
                    char c3 = cArr3[i2];
                    char c4 = c;
                    int i11 = (c3 + i5) ^ ((c3 << 4) + ((char) (((long) o) ^ (-6802317001536085062L))));
                    int i12 = c3 >>> 5;
                    int i13 = i3;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(n);
                        objArr2[i13] = Integer.valueOf(i12);
                        objArr2[c4] = Integer.valueOf(i11);
                        objArr2[i2] = Integer.valueOf(c2);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i2, i2) + 2001;
                            int i14 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 18;
                            char cIndexOf = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i2) + 36921);
                            byte b = (byte) ($$c[c4] - 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i14, cIndexOf, -1173732311, false, $$e((byte) 45, b, b), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr3[c4] = cCharValue;
                        char c5 = cArr3[i2];
                        int i15 = (cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) j) ^ (-6802317001536085062L))));
                        int i16 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(f);
                        objArr3[i13] = Integer.valueOf(i16);
                        objArr3[c4] = Integer.valueOf(i15);
                        objArr3[i2] = Integer.valueOf(c5);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        if (objE2 == null) {
                            int i17 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2000;
                            int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 19;
                            char windowTouchSlop = (char) (36921 - (ViewConfiguration.getWindowTouchSlop() >> 8));
                            byte b2 = (byte) ($$c[c4] - 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i17, doubleTapTimeout, windowTouchSlop, -1173732311, false, $$e((byte) 45, b2, b2), new Class[]{cls, cls, cls, cls});
                        }
                        cArr3[i2] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i5 -= 40503;
                        i10++;
                        $10 = ($11 + 79) % 128;
                        c = c4;
                        i3 = i13;
                        i2 = i2;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i18 = i2;
                int i19 = i3;
                char c10 = c;
                int i20 = kVar.c;
                cArr2[i20] = cArr3[i18];
                cArr2[i20 + 1] = cArr3[c10];
                Object[] objArr4 = new Object[i19];
                objArr4[c10] = kVar;
                objArr4[i18] = kVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i18) + 874, (ViewConfiguration.getTapTimeout() >> 16) + 16, (char) (52122 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i3 = i19;
                i2 = 0;
            }
        }

        @Override // com.assaabloy.seos.c.c.j
        @NotNull
        public final byte[] a(@NotNull EncryptionAlgorithm encryptionAlgorithm, @NotNull byte[] bArr) throws Throwable {
            int i = m + 35;
            l = i % 128;
            if (i % 2 == 0) {
                Intrinsics.checkNotNullParameter(encryptionAlgorithm, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
                String strA = com.assaabloy.mobilekeys.common.c.e.b.a(bArr);
                com.assaabloy.mobilekeys.api.internal.o.b bVar = this.d;
                Intrinsics.checkNotNullExpressionValue(strA, ResidentOffersDataFactory.EMPTY_STRING);
                bVar.b(strA);
                throw null;
            }
            Intrinsics.checkNotNullParameter(encryptionAlgorithm, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            com.assaabloy.mobilekeys.api.internal.o.b bVar2 = this.d;
            String strA2 = com.assaabloy.mobilekeys.common.c.e.b.a(bArr);
            com.assaabloy.mobilekeys.api.internal.o.b bVar3 = this.d;
            Intrinsics.checkNotNullExpressionValue(strA2, ResidentOffersDataFactory.EMPTY_STRING);
            if (bVar3.b(strA2)) {
                int i2 = l + 45;
                m = i2 % 128;
                if (i2 % 2 == 0) {
                    return bArr;
                }
                throw null;
            }
            byte[] bArr2 = new byte[bArr.length];
            this.i.nextBytes(bArr2);
            String strA3 = com.assaabloy.mobilekeys.common.c.e.b.a(bArr2);
            Intrinsics.checkNotNullExpressionValue(strA3, ResidentOffersDataFactory.EMPTY_STRING);
            bVar2.e(strA3, bArr);
            return bArr2;
        }

        @Override // com.assaabloy.seos.c.c.i
        @NotNull
        public final com.assaabloy.seos.c.j.r<SymmetricKey> b(@NotNull byte[] bArr) throws Throwable {
            l = (m + 49) % 128;
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            String strA = com.assaabloy.mobilekeys.common.c.e.b.a(bArr);
            com.assaabloy.mobilekeys.api.internal.o.b bVar = this.d;
            Intrinsics.checkNotNullExpressionValue(strA, ResidentOffersDataFactory.EMPTY_STRING);
            if (!bVar.b(strA)) {
                com.assaabloy.seos.c.j.r<SymmetricKey> rVarB = this.a.b(bArr);
                l = (m + 95) % 128;
                return rVarB;
            }
            int i = m + 7;
            l = i % 128;
            if (i % 2 != 0) {
                SymmetricKey symmetricKeyA = this.d.a(strA);
                Intrinsics.checkNotNull(symmetricKeyA);
                com.assaabloy.seos.c.j.r<SymmetricKey> rVarA = com.assaabloy.seos.c.j.r.a(symmetricKeyA);
                Intrinsics.checkNotNullExpressionValue(rVarA, ResidentOffersDataFactory.EMPTY_STRING);
                return rVarA;
            }
            SymmetricKey symmetricKeyA2 = this.d.a(strA);
            Intrinsics.checkNotNull(symmetricKeyA2);
            com.assaabloy.seos.c.j.r<SymmetricKey> rVarA2 = com.assaabloy.seos.c.j.r.a(symmetricKeyA2);
            Intrinsics.checkNotNullExpressionValue(rVarA2, ResidentOffersDataFactory.EMPTY_STRING);
            int i2 = 86 / 0;
            return rVarA2;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0337  */
        /* JADX WARN: Code duplicated, block: B:36:0x03c2  */
        @Override // com.assaabloy.seos.c.c.j
        @NotNull
        public final byte[] c(@NotNull byte[] bArr) throws Throwable {
            long j2;
            char c;
            char c2;
            Class<?> cls;
            Object[] objArr;
            Object[] objArr2;
            int i;
            int i2;
            byte[] bArr2 = bArr;
            Intrinsics.checkNotNullParameter(bArr2, ResidentOffersDataFactory.EMPTY_STRING);
            com.assaabloy.mobilekeys.api.internal.o.b bVar = this.d;
            String strA = com.assaabloy.mobilekeys.common.c.e.b.a(bArr2);
            com.assaabloy.mobilekeys.api.internal.o.b bVar2 = this.d;
            Intrinsics.checkNotNullExpressionValue(strA, ResidentOffersDataFactory.EMPTY_STRING);
            if (!bVar2.b(strA)) {
                byte[] bArr3 = new byte[bArr2.length];
                this.i.nextBytes(bArr3);
                String strA2 = com.assaabloy.mobilekeys.common.c.e.b.a(bArr3);
                Intrinsics.checkNotNullExpressionValue(strA2, ResidentOffersDataFactory.EMPTY_STRING);
                bVar.d(strA2, bArr2);
                bArr2 = bArr3;
            }
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
            if (objE == null) {
                int i3 = 1218 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                int i4 = 19 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                char cRed = (char) Color.red(0);
                byte b = (byte) 0;
                Object[] objArr3 = new Object[1];
                k(b, b, (byte) $$a.length, objArr3);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(i3, i4, cRed, 1663354293, false, (String) objArr3[0], null);
            }
            long j3 = ((Field) objE).getLong(null);
            try {
                try {
                    if (j3 != -1) {
                        m = (l + 31) % 128;
                        long j4 = j3 + 1853;
                        j2 = 0;
                        Object[] objArr4 = new Object[1];
                        c = 7;
                        p((byte) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 76), View.getDefaultSize(0, 0) + 22, "\t\u0006\u0011\f\u0002\u0004\u000b\u0016\u0004\u0006\u0018\u0001\u0013\b\u0007\u0001\u0005\u0000\u0010\u0000\u0017\u0018", objArr4);
                        Class<?> cls2 = Class.forName(((String) objArr4[0]).intern());
                        Object[] objArr5 = new Object[1];
                        c2 = '\b';
                        p((byte) (31 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 15, "\u0000\u0011\u0006\r\u0007\u0004\u0011\u0016\u0003\u0007\u0010\u0005\u0004\u0001㘝", objArr5);
                        if (j4 >= ((Long) cls2.getDeclaredMethod(((String) objArr5[0]).intern(), null).invoke(null, null)).longValue()) {
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                            if (objE2 == null) {
                                int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 1217;
                                int i5 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19;
                                char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'));
                                byte b2 = (byte) 0;
                                byte b3 = b2;
                                Object[] objArr6 = new Object[1];
                                k(b2, b3, b3, objArr6);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, i5, cIndexOf, 1662870441, false, (String) objArr6[0], null);
                            }
                            Object[] objArr7 = (Object[]) ((Field) objE2).get(null);
                            objArr2 = new Object[]{str, str, str, str, new int[]{i}, str, str, str, new int[]{i}, new int[1]};
                            int i10 = ((int[]) objArr7[4])[0];
                            int i11 = ((int[]) objArr7[8])[0];
                            String str = (String) objArr7[5];
                            String str2 = (String) objArr7[3];
                            String str3 = (String) objArr7[7];
                            String str4 = (String) objArr7[1];
                            String str5 = (String) objArr7[0];
                            String str6 = (String) objArr7[6];
                            String str7 = (String) objArr7[2];
                            int iIdentityHashCode = System.identityHashCode(this);
                            int i12 = ~((-717488961) | iIdentityHashCode);
                            int i13 = ((((-1304080126) + ((270543904 | i12) * (-476))) + (i12 * 952)) + ((~((~iIdentityHashCode) | (-717488961))) * 476)) - 2009545111;
                            int i14 = (i13 << 13) ^ i13;
                            int i15 = i14 ^ (i14 >>> 17);
                            ((int[]) objArr2[9])[0] = i15 ^ (i15 << 5);
                        }
                        i = ((int[]) objArr2[c2])[0];
                        i2 = ((int[]) objArr2[4])[0];
                        if (i2 == i) {
                            l = (m + 101) % 128;
                            Object[] objArr8 = new Object[10];
                            objArr8[4] = new int[]{i};
                            objArr8[c2] = new int[]{i};
                            objArr8[9] = new int[1];
                            int i16 = ((int[]) objArr2[9])[0];
                            int i17 = ((int[]) objArr2[4])[0];
                            int i18 = ((int[]) objArr2[c2])[0];
                            String str8 = (String) objArr2[5];
                            String str9 = (String) objArr2[3];
                            String str10 = (String) objArr2[c];
                            String str11 = (String) objArr2[1];
                            String str12 = (String) objArr2[0];
                            String str13 = (String) objArr2[6];
                            String str14 = (String) objArr2[2];
                            objArr8[5] = str8;
                            objArr8[3] = str9;
                            objArr8[c] = str10;
                            objArr8[1] = str11;
                            objArr8[0] = str12;
                            objArr8[6] = str13;
                            objArr8[2] = str14;
                            int iUptimeMillis = (int) SystemClock.uptimeMillis();
                            int i19 = i16 + 764203682 + (((~((-394546895) | iUptimeMillis)) | 50593924) * 1504) + ((~(iUptimeMillis | (-343952971))) * (-1504)) + 1440314976;
                            int i20 = (i19 << 13) ^ i19;
                            int i21 = i20 ^ (i20 >>> 17);
                            ((int[]) objArr8[9])[0] = i21 ^ (i21 << 5);
                            return bArr2;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((String) objArr2[5]);
                        arrayList.add((String) objArr2[3]);
                        arrayList.add((String) objArr2[c]);
                        arrayList.add((String) objArr2[1]);
                        arrayList.add((String) objArr2[0]);
                        arrayList.add((String) objArr2[6]);
                        arrayList.add((String) objArr2[2]);
                        Toast.makeText((Context) null, i2 / (((i2 - 1) * i2) % 2), 0).show();
                        Object[] objArr9 = new Object[10];
                        objArr9[4] = new int[]{i};
                        objArr9[c2] = new int[]{i};
                        objArr9[9] = new int[1];
                        int i22 = ((int[]) objArr2[9])[0];
                        int i23 = ((int[]) objArr2[4])[0];
                        int i24 = ((int[]) objArr2[c2])[0];
                        String str15 = (String) objArr2[5];
                        String str16 = (String) objArr2[3];
                        String str17 = (String) objArr2[c];
                        String str18 = (String) objArr2[1];
                        String str19 = (String) objArr2[0];
                        String str20 = (String) objArr2[6];
                        String str21 = (String) objArr2[2];
                        objArr9[5] = str15;
                        objArr9[3] = str16;
                        objArr9[c] = str17;
                        objArr9[1] = str18;
                        objArr9[0] = str19;
                        objArr9[6] = str20;
                        objArr9[2] = str21;
                        int iIdentityHashCode2 = System.identityHashCode(this);
                        int i25 = ~iIdentityHashCode2;
                        int i26 = i22 + 1250669898 + (((~(770260978 | i25)) | 218108048) * 220) + (((~(i25 | 220272274)) | 768096752) * (-440)) + ((iIdentityHashCode2 | 770260978) * 220);
                        int i27 = (i26 << 13) ^ i26;
                        int i28 = i27 ^ (i27 >>> 17);
                        ((int[]) objArr9[9])[0] = i28 ^ (i28 << 5);
                        return bArr2;
                    }
                    j2 = 0;
                    c = 7;
                    c2 = '\b';
                    Object[] objArr10 = new Object[1];
                    p((byte) (ExpandableListView.getPackedPositionGroup(j2) + 76), (ViewConfiguration.getTapTimeout() >> 16) + 22, "\t\u0006\u0011\f\u0002\u0004\u000b\u0016\u0004\u0006\u0018\u0001\u0013\b\u0007\u0001\u0005\u0000\u0010\u0000\u0017\u0018", objArr10);
                    Class<?> cls3 = Class.forName(((String) objArr10[0]).intern());
                    Object[] objArr11 = new Object[1];
                    p((byte) (KeyEvent.normalizeMetaState(0) + 30), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 16, "\u0000\u0011\u0006\r\u0007\u0004\u0011\u0016\u0003\u0007\u0010\u0005\u0004\u0001㘝", objArr11);
                    Long lValueOf = Long.valueOf(((Long) cls3.getDeclaredMethod(((String) objArr11[0]).intern(), null).invoke(null, null)).longValue());
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE3 == null) {
                        int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1217;
                        int i29 = (SystemClock.elapsedRealtime() > j2 ? 1 : (SystemClock.elapsedRealtime() == j2 ? 0 : -1)) + 18;
                        char cRed2 = (char) Color.red(0);
                        byte b4 = (byte) 0;
                        Object[] objArr12 = new Object[1];
                        k(b4, b4, (byte) $$a.length, objArr12);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i29, cRed2, 1663354293, false, (String) objArr12[0], null);
                    }
                    ((Field) objE3).set(null, lValueOf);
                    i = ((int[]) objArr2[c2])[0];
                    i2 = ((int[]) objArr2[4])[0];
                    if (i2 == i) {
                        l = (m + 101) % 128;
                        Object[] objArr13 = new Object[10];
                        objArr13[4] = new int[]{i17};
                        objArr13[c2] = new int[]{i18};
                        objArr13[9] = new int[1];
                        int i110 = ((int[]) objArr2[9])[0];
                        int i111 = ((int[]) objArr2[4])[0];
                        int i112 = ((int[]) objArr2[c2])[0];
                        String str22 = (String) objArr2[5];
                        String str23 = (String) objArr2[3];
                        String str110 = (String) objArr2[c];
                        String str111 = (String) objArr2[1];
                        String str112 = (String) objArr2[0];
                        String str113 = (String) objArr2[6];
                        String str114 = (String) objArr2[2];
                        objArr13[5] = str22;
                        objArr13[3] = str23;
                        objArr13[c] = str110;
                        objArr13[1] = str111;
                        objArr13[0] = str112;
                        objArr13[6] = str113;
                        objArr13[2] = str114;
                        int iUptimeMillis2 = (int) SystemClock.uptimeMillis();
                        int i113 = i110 + 764203682 + (((~((-394546895) | iUptimeMillis2)) | 50593924) * 1504) + ((~(iUptimeMillis2 | (-343952971))) * (-1504)) + 1440314976;
                        int i210 = (i113 << 13) ^ i113;
                        int i211 = i210 ^ (i210 >>> 17);
                        ((int[]) objArr13[9])[0] = i211 ^ (i211 << 5);
                        return bArr2;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add((String) objArr2[5]);
                    arrayList2.add((String) objArr2[3]);
                    arrayList2.add((String) objArr2[c]);
                    arrayList2.add((String) objArr2[1]);
                    arrayList2.add((String) objArr2[0]);
                    arrayList2.add((String) objArr2[6]);
                    arrayList2.add((String) objArr2[2]);
                    Toast.makeText((Context) null, i2 / (((i2 - 1) * i2) % 2), 0).show();
                    Object[] objArr14 = new Object[10];
                    objArr14[4] = new int[]{i23};
                    objArr14[c2] = new int[]{i24};
                    objArr14[9] = new int[1];
                    int i212 = ((int[]) objArr2[9])[0];
                    int i213 = ((int[]) objArr2[4])[0];
                    int i214 = ((int[]) objArr2[c2])[0];
                    String str115 = (String) objArr2[5];
                    String str116 = (String) objArr2[3];
                    String str117 = (String) objArr2[c];
                    String str118 = (String) objArr2[1];
                    String str119 = (String) objArr2[0];
                    String str24 = (String) objArr2[6];
                    String str25 = (String) objArr2[2];
                    objArr14[5] = str115;
                    objArr14[3] = str116;
                    objArr14[c] = str117;
                    objArr14[1] = str118;
                    objArr14[0] = str119;
                    objArr14[6] = str24;
                    objArr14[2] = str25;
                    int iIdentityHashCode3 = System.identityHashCode(this);
                    int i215 = ~iIdentityHashCode3;
                    int i216 = i212 + 1250669898 + (((~(770260978 | i215)) | 218108048) * 220) + (((~(i215 | 220272274)) | 768096752) * (-440)) + ((iIdentityHashCode3 | 770260978) * 220);
                    int i217 = (i216 << 13) ^ i216;
                    int i218 = i217 ^ (i217 >>> 17);
                    ((int[]) objArr14[9])[0] = i218 ^ (i218 << 5);
                    return bArr2;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
                Object[] objArr15 = {Integer.valueOf(((Integer) cls.getMethod(((String) objArr[0]).intern(), Object.class).invoke(null, this)).intValue()), 0, -2009545111};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE4 == null) {
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1218;
                    int iBlue = 19 - Color.blue(0);
                    char cIndexOf2 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    Object[] objArr16 = new Object[1];
                    k(b5, b10, (byte) (b10 + 3), objArr16);
                    String str26 = (String) objArr16[0];
                    Class cls4 = Integer.TYPE;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, iBlue, cIndexOf2, -1463968880, false, str26, new Class[]{cls4, cls4, cls4});
                }
                objArr2 = (Object[]) ((Method) objE4).invoke(null, objArr15);
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE5 == null) {
                    int threadPriority = 1217 - ((Process.getThreadPriority(0) + 20) >> 6);
                    int pressedStateDuration = 19 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                    byte b11 = (byte) 0;
                    byte b12 = b11;
                    Object[] objArr17 = new Object[1];
                    k(b11, b12, b12, objArr17);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority, pressedStateDuration, cResolveOpacity, 1662870441, false, (String) objArr17[0], null);
                }
                ((Field) objE5).set(null, objArr2);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
            Object[] objArr18 = new Object[1];
            q("濦㑵銪䚵弉\uf091쓟碥窃㩍ᦵ\u0eeb鸆㙕\ue86d㞨", 16 - ExpandableListView.getPackedPositionGroup(j2), objArr18);
            cls = Class.forName(((String) objArr18[0]).intern());
            objArr = new Object[1];
            q("駱躚\ud8b3娫嶀䳧�ͅ㈌呭\ue29e喓ᮩ˅㍫井", 16 - Color.red(0), objArr);
        }

        @Override // com.assaabloy.seos.c.c.j
        @NotNull
        public final byte[] d(@NotNull byte[] bArr) throws Throwable {
            int i = l + 75;
            m = i % 128;
            if (i % 2 != 0) {
                Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
                this.a.d(bArr);
                throw null;
            }
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            byte[] bArrD = this.a.d(bArr);
            int i2 = l + 71;
            m = i2 % 128;
            if (i2 % 2 == 0) {
                return bArrD;
            }
            throw null;
        }

        @NotNull
        public final com.assaabloy.mobilekeys.api.internal.o.b e() {
            int i = l;
            com.assaabloy.mobilekeys.api.internal.o.b bVar = this.d;
            int i2 = i + 69;
            m = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 3 / 0;
            }
            return bVar;
        }

        @Override // com.assaabloy.seos.c.c.i
        @NotNull
        public final com.assaabloy.seos.c.j.r<EccPrivateKey> e(@NotNull byte[] bArr) {
            int i = m + 79;
            l = i % 128;
            if (i % 2 != 0) {
                Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
                return this.a.e(bArr);
            }
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            com.assaabloy.seos.c.j.r<EccPrivateKey> rVarE = this.a.e(bArr);
            int i2 = 3 / 0;
            return rVarE;
        }

        @Override // com.assaabloy.seos.c.c.i
        @NotNull
        public final com.assaabloy.seos.c.j.r<SymmetricKey> d(@NotNull EncryptionAlgorithm encryptionAlgorithm, @NotNull byte[] bArr) throws Throwable {
            l = (m + 23) % 128;
            Intrinsics.checkNotNullParameter(encryptionAlgorithm, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            String strA = com.assaabloy.mobilekeys.common.c.e.b.a(bArr);
            com.assaabloy.mobilekeys.api.internal.o.b bVar = this.d;
            Intrinsics.checkNotNullExpressionValue(strA, ResidentOffersDataFactory.EMPTY_STRING);
            if (bVar.b(strA)) {
                SymmetricKey symmetricKeyA = this.d.a(strA);
                Intrinsics.checkNotNull(symmetricKeyA);
                com.assaabloy.seos.c.j.r<SymmetricKey> rVarA = com.assaabloy.seos.c.j.r.a(symmetricKeyA);
                Intrinsics.checkNotNullExpressionValue(rVarA, ResidentOffersDataFactory.EMPTY_STRING);
                return rVarA;
            }
            com.assaabloy.seos.c.j.r<SymmetricKey> rVarD = this.a.d(encryptionAlgorithm, bArr);
            l = (m + 89) % 128;
            return rVarD;
        }

        @Override // com.assaabloy.seos.c.c.j
        public final void d(@NotNull List<byte[]> list) throws Throwable {
            m = (l + 13) % 128;
            Intrinsics.checkNotNullParameter(list, ResidentOffersDataFactory.EMPTY_STRING);
            Iterator<byte[]> it = list.iterator();
            while (it.hasNext()) {
                int i = m + 15;
                l = i % 128;
                if (i % 2 == 0) {
                    byte[] next = it.next();
                    com.assaabloy.mobilekeys.api.internal.o.b bVar = this.d;
                    String strA = com.assaabloy.mobilekeys.common.c.e.b.a(next);
                    Intrinsics.checkNotNullExpressionValue(strA, ResidentOffersDataFactory.EMPTY_STRING);
                    bVar.e(strA);
                    int i2 = 72 / 0;
                } else {
                    byte[] next2 = it.next();
                    com.assaabloy.mobilekeys.api.internal.o.b bVar2 = this.d;
                    String strA2 = com.assaabloy.mobilekeys.common.c.e.b.a(next2);
                    Intrinsics.checkNotNullExpressionValue(strA2, ResidentOffersDataFactory.EMPTY_STRING);
                    bVar2.e(strA2);
                }
            }
        }
    }

    public static final class e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int c;
        private static char[] e;
        private static int g;
        private static boolean h;
        private static int i;
        private static boolean j;

        @NotNull
        private final com.assaabloy.seos.c.c.b.InterfaceC0111b a;

        @NotNull
        private final com.assaabloy.seos.c.c.i b;

        @NotNull
        private final com.assaabloy.seos.c.c.j d;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r5, int r6, short r7) {
            /*
                int r7 = r7 * 4
                int r0 = 1 - r7
                byte[] r1 = com.assaabloy.mobilekeys.api.internal.q.m.e.$$a
                int r6 = r6 + 4
                int r5 = r5 * 4
                int r5 = 103 - r5
                byte[] r0 = new byte[r0]
                r2 = 0
                int r7 = 0 - r7
                if (r1 != 0) goto L16
                r3 = r7
                r4 = r2
                goto L28
            L16:
                r3 = r2
            L17:
                int r6 = r6 + 1
                byte r4 = (byte) r5
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L26
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                return r5
            L26:
                r3 = r1[r6]
            L28:
                int r3 = -r3
                int r5 = r5 + r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.m.e.$$c(byte, int, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            g = 0;
            i = 1;
            e = new char[]{10736, 10725, 10706, 10707, 10711, 10729, 10710, 10704, 10713, 10709, 10727, 10666, 10730, 10653, 10670, 10658, 10735, 10747, 10721, 10741, 10732, 10715};
            c = 359802946;
            h = true;
            j = true;
        }

        public e(@NotNull com.assaabloy.seos.c.c.b.InterfaceC0111b interfaceC0111b, @NotNull com.assaabloy.seos.c.c.j jVar, @NotNull com.assaabloy.seos.c.c.i iVar) {
            Intrinsics.checkNotNullParameter(interfaceC0111b, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(jVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(iVar, ResidentOffersDataFactory.EMPTY_STRING);
            this.a = interfaceC0111b;
            this.d = jVar;
            this.b = iVar;
        }

        private static void f(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
            char[] charArray;
            int length;
            char[] cArr;
            int i3;
            String str3 = str2;
            Object bytes = str3;
            if (str3 != null) {
                bytes = str3.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            if (str != null) {
                int i4 = $11 + 3;
                $10 = i4 % 128;
                if (i4 % 2 != 0) {
                    charArray = str.toCharArray();
                    int i5 = 37 / 0;
                } else {
                    charArray = str.toCharArray();
                }
            } else {
                charArray = str;
            }
            char[] cArr2 = charArray;
            com.e.b.i iVar = new com.e.b.i();
            char[] cArr3 = e;
            Class cls = Integer.TYPE;
            if (cArr3 != null) {
                int i10 = $11 + 55;
                $10 = i10 % 128;
                if (i10 % 2 != 0) {
                    length = cArr3.length;
                    cArr = new char[length];
                    i3 = 1;
                } else {
                    length = cArr3.length;
                    cArr = new char[length];
                    i3 = 0;
                }
                while (i3 < length) {
                    int i11 = $11 + 95;
                    $10 = i11 % 128;
                    if (i11 % 2 != 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(cArr3[i3])};
                            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                            if (objE == null) {
                                objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollDefaultDelay() >> 16) + 282, 46 - KeyEvent.getDeadChar(0, 0), (char) ((-1) - ImageFormat.getBitsPerPixel(0)), 392785538, false, "i", new Class[]{cls});
                            }
                            cArr[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    } else {
                        Object[] objArr3 = {Integer.valueOf(cArr3[i3])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                        if (objE2 == null) {
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(282 - Gravity.getAbsoluteGravity(0, 0), 46 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr[i3] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i3++;
                    }
                }
                cArr3 = cArr;
            }
            Object[] objArr4 = {Integer.valueOf(c)};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
            if (objE3 == null) {
                byte b = (byte) 0;
                byte b2 = (byte) (b - 1);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionType(0L) + 1678, View.resolveSize(0, 0) + 20, (char) (KeyEvent.normalizeMetaState(0) + 8384), 716742762, false, $$c(b, b2, (byte) (b2 + 1)), new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
            if (j) {
                int i12 = $10 + 1;
                $11 = i12 % 128;
                int i13 = i12 % 2;
                int length2 = bArr.length;
                iVar.d = length2;
                char[] cArr4 = new char[length2];
                iVar.a = 0;
                while (true) {
                    int i14 = iVar.a;
                    int i15 = iVar.d;
                    if (i14 >= i15) {
                        break;
                    }
                    $11 = ($10 + 123) % 128;
                    cArr4[i14] = (char) (cArr3[bArr[(i15 - 1) - i14] + i2] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(284 - AndroidCharacter.getMirror('0'), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 46, (char) ((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 41136), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    $10 = ($11 + 17) % 128;
                }
                String str4 = new String(cArr4);
                int i16 = $11 + 77;
                $10 = i16 % 128;
                if (i16 % 2 == 0) {
                    objArr[0] = str4;
                    return;
                } else {
                    int i17 = 93 / 0;
                    objArr[0] = str4;
                    return;
                }
            }
            if (h) {
                int length3 = cArr2.length;
                iVar.d = length3;
                char[] cArr5 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i18 = iVar.a;
                    int i19 = iVar.d;
                    if (i18 >= i19) {
                        objArr[0] = new String(cArr5);
                        return;
                    }
                    cArr5[i18] = (char) (cArr3[cArr2[(i19 - 1) - i18] - i2] - iIntValue);
                    Object[] objArr6 = {iVar, iVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(Color.argb(0, 0, 0, 0) + 236, (TypedValue.complexToFloat(0) > 0 ? 1 : (TypedValue.complexToFloat(0) == 0 ? 0 : -1)) + 46, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                }
            } else {
                int length4 = iArr.length;
                iVar.d = length4;
                char[] cArr6 = new char[length4];
                iVar.a = 0;
                while (true) {
                    int i20 = iVar.a;
                    int i21 = iVar.d;
                    if (i20 >= i21) {
                        objArr[0] = new String(cArr6);
                        return;
                    } else {
                        cArr6[i20] = (char) (cArr3[iArr[(i21 - 1) - i20] - i2] - iIntValue);
                        iVar.a = i20 + 1;
                    }
                }
            }
        }

        static void init$0() {
            $$a = new byte[]{102, -23, -93, -18};
            $$b = 29;
        }

        @NotNull
        public final com.assaabloy.seos.c.c.b.InterfaceC0111b a() {
            int i2 = g + 15;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                return this.a;
            }
            throw null;
        }

        @NotNull
        public final com.assaabloy.seos.c.c.i d() {
            int i2 = g + 3;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                return this.b;
            }
            throw null;
        }

        @NotNull
        public final com.assaabloy.seos.c.c.j e() {
            int i2 = g;
            com.assaabloy.seos.c.c.j jVar = this.d;
            int i3 = i2 + 33;
            i = i3 % 128;
            if (i3 % 2 != 0) {
                return jVar;
            }
            throw null;
        }

        public final boolean equals(@Nullable Object obj) {
            int i2 = (g + 123) % 128;
            i = i2;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                g = (i2 + 65) % 128;
                return false;
            }
            e eVar = (e) obj;
            if (!Intrinsics.areEqual(this.a, eVar.a) || !Intrinsics.areEqual(this.d, eVar.d)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.b, eVar.b)) {
                i = (g + 51) % 128;
                return false;
            }
            int i3 = g + 77;
            i = i3 % 128;
            if (i3 % 2 != 0) {
                return true;
            }
            throw null;
        }

        public final int hashCode() {
            int i2 = i + 73;
            g = i2 % 128;
            return i2 % 2 != 0 ? (((this.a.hashCode() + 58) + this.d.hashCode()) >>> 118) % this.b.hashCode() : (((this.a.hashCode() * 31) + this.d.hashCode()) * 31) + this.b.hashCode();
        }

        @NotNull
        public final String toString() throws Throwable {
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            f(null, KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + SignalFilter.MAX_RSSI, null, "\u008e\u0088\u0082\u008d\u0083\u0086\u008b\u008c\u0085\u0082\u008b\u0088\u008a\u0084\u0085\u0082\u0081\u0089\u0088\u0084\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(this.a);
            Object[] objArr2 = new Object[1];
            f(null, ExpandableListView.getPackedPositionChild(0L) + 128, null, "\u008e\u0088\u0082\u0083\u0083\u0093\u0088\u0092\u0089\u0082\u0091\u0090\u008f", objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(this.d);
            Object[] objArr3 = new Object[1];
            f(null, Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 128, null, "\u008e\u0088\u0082\u0083\u0083\u0093\u0088\u0096\u0095\u0094\u0089\u0082\u0091\u0090\u008f", objArr3);
            sb.append(((String) objArr3[0]).intern());
            sb.append(this.b);
            sb.append(')');
            String string = sb.toString();
            int i2 = i + 101;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 28 / 0;
            }
            return string;
        }
    }

    public static final class f implements com.assaabloy.seos.c.c.b.InterfaceC0111b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static char b;
        private static int c;
        private static long d;
        private static int e;
        private static int f;
        private static int g;
        private static short[] h;
        private static byte[] i;
        private static int j;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, byte r7, short r8) {
            /*
                int r8 = r8 * 3
                int r8 = r8 + 1
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.m.f.$$a
                int r7 = 121 - r7
                int r6 = r6 * 4
                int r6 = 3 - r6
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r8
                r4 = r2
                goto L26
            L14:
                r3 = r2
            L15:
                int r4 = r3 + 1
                byte r5 = (byte) r7
                r1[r3] = r5
                if (r4 != r8) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                int r6 = r6 + 1
                r3 = r0[r6]
            L26:
                int r3 = -r3
                int r7 = r7 + r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.m.f.$$c(short, byte, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            j = 0;
            g = 1;
            d = -5063132714524906105L;
            c = 739601799;
            b = (char) 11904;
            e = -170160112;
            a = 1280141424;
            f = 1927439240;
            i = new byte[]{-51, -41, -15, -42, SeosApduFactory.INS_AUTHENTICATE, -14, -15, -52, -35, -11, 60, SeosApduFactory.INS_GET_DATA, -3, 42, -124, -7, -38, -52, 40, 43, -77, -14, -15, -52, -35, -11, 60, SeosApduFactory.INS_GET_DATA, -2, -62, 18, 115, 101, SeosApduFactory.INS_AMR, 92, 36, 107, 106, 101, 118, 110, 85, 124, 23, 123, 79, 56, 107, 106, 101, 118, 110, 85, 124, 22, 67, 9, 102, 72, 106, -11, SeosApduFactory.INS_FS_OPS, -2, -109, -11, -52, -104, SeosApduFactory.INS_FS_OPS, -2, -18, -8, -30, -15, -124, -9, SeosApduFactory.INS_FS_OPS, 99, 79, 70, 108, 121, 113, 97, 115, 117, 68, 31, 74, 121, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, 118, -85, 106, 76, 68, 116, 70, 72, 95, 18, 93, 76, -94, -84, -96, 119, -82, 82, 90, -96, 81, -70, 112, 64, -94, 85, 89, 82, 84, 92, 81, SeosApduFactory.INS_SELECT_AID, -79, -68, 25, 81, SeosApduFactory.INS_SELECT_AID, 81, -100, 28, -84, -86, 94, 84, -95, 85, SeosApduFactory.INS_AMR, -20, 100, 74, -68, 94, -87, -117, -66, -94, -69, -67, SeosApduFactory.INS_SELECT_ADF, -70, -115, -102, 94, -87, -117, -81, -115, -89, -79, -66, 44, 44, 44, 44, 44, 44, 44, 44};
        }

        f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r23v0 */
        /* JADX WARN: Type inference failed for: r23v1 */
        /* JADX WARN: Type inference failed for: r23v12 */
        /* JADX WARN: Type inference failed for: r23v17, types: [int] */
        /* JADX WARN: Type inference failed for: r23v18 */
        /* JADX WARN: Type inference failed for: r23v19 */
        /* JADX WARN: Type inference failed for: r23v2, types: [java.lang.Object[]] */
        /* JADX WARN: Type inference failed for: r23v20 */
        /* JADX WARN: Type inference failed for: r23v21 */
        /* JADX WARN: Type inference failed for: r23v3 */
        /* JADX WARN: Type inference failed for: r23v9 */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r9v0 */
        /* JADX WARN: Type inference failed for: r9v1 */
        /* JADX WARN: Type inference failed for: r9v10, types: [int] */
        /* JADX WARN: Type inference failed for: r9v11 */
        /* JADX WARN: Type inference failed for: r9v13 */
        /* JADX WARN: Type inference failed for: r9v14 */
        /* JADX WARN: Type inference failed for: r9v2 */
        /* JADX WARN: Type inference failed for: r9v3 */
        /* JADX WARN: Type inference failed for: r9v41 */
        /* JADX WARN: Type inference failed for: r9v9 */
        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] e(android.content.Context r38, int r39, int r40) {
            /*
                Method dump skipped, instruction units count: 1635
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.m.f.e(android.content.Context, int, int):java.lang.Object[]");
        }

        static void init$0() {
            $$a = new byte[]{111, -13, -89, -32};
            $$b = 111;
        }

        private static void k(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
            if (str2 != null) {
                $11 = ($10 + 19) % 128;
                charArray = str2.toCharArray();
            } else {
                charArray = str2;
            }
            char[] cArr = charArray;
            char c3 = 2;
            int i3 = 0;
            if (str != null) {
                int i4 = $10 + 27;
                $11 = i4 % 128;
                if (i4 % 2 == 0) {
                    charArray2 = str.toCharArray();
                    int i5 = 8 / 0;
                } else {
                    charArray2 = str.toCharArray();
                }
            } else {
                charArray2 = str;
            }
            char[] cArr2 = charArray2;
            com.e.b.h hVar = new com.e.b.h();
            int length = charArray3.length;
            char[] cArr3 = new char[length];
            int length2 = cArr2.length;
            char[] cArr4 = new char[length2];
            System.arraycopy(charArray3, 0, cArr3, 0, length);
            System.arraycopy(cArr2, 0, cArr4, 0, length2);
            cArr3[0] = (char) (cArr3[0] ^ c2);
            cArr4[2] = (char) (cArr4[2] + ((char) i2));
            int length3 = cArr.length;
            char[] cArr5 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                $11 = ($10 + 21) % 128;
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - View.MeasureSpec.makeMeasureSpec(i3, i3), 17 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (59308 - (ViewConfiguration.getTouchSlop() >> 8)), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        byte b2 = (byte) i3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - View.MeasureSpec.getSize(i3), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18, (char) Gravity.getAbsoluteGravity(i3, i3), 1884845281, false, $$c(b2, (byte) (b2 | 8), b2), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i10 = cArr3[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[c3] = Integer.valueOf(cArr4[iIntValue]);
                    objArr4[1] = Integer.valueOf(i10);
                    objArr4[i3] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b3 = (byte) i3;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 21, (char) Color.red(i3), -668933860, false, $$c(b3, (byte) (b3 | 9), b3), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i11 = cArr3[iIntValue2] * 32718;
                    Object[] objArr5 = new Object[2];
                    objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                    objArr5[i3] = Integer.valueOf(i11);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b4 = (byte) i3;
                        byte b5 = b4;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - ((Process.getThreadPriority(i3) + 20) >> 6), 21 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), (char) Color.blue(i3), 1325999519, false, $$c(b4, b5, b5), new Class[]{cls, cls});
                    }
                    cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c4 = hVar.e;
                    cArr3[iIntValue2] = c4;
                    int i12 = hVar.d;
                    cArr5[i12] = (char) (((((long) (c4 ^ cArr[i12])) ^ (d ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) c) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) b) ^ (-5063132714524906105L)))));
                    hVar.d = i12 + 1;
                    c3 = 2;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            objArr[0] = new String(cArr5);
        }

        /* JADX WARN: Code duplicated, block: B:56:0x0212 A[PHI: r3
  0x0212: PHI (r3v10 int) = (r3v9 int), (r3v38 int) binds: [B:55:0x0210, B:52:0x0202] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:57:0x0215 A[PHI: r3
  0x0215: PHI (r3v35 int) = (r3v9 int), (r3v38 int) binds: [B:55:0x0210, B:52:0x0202] A[DONT_GENERATE, DONT_INLINE]] */
        private static void l(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
            boolean z;
            int i5;
            long j2;
            int i10;
            int i11;
            int i12;
            int i13;
            com.e.b.l lVar = new com.e.b.l();
            StringBuilder sb = new StringBuilder();
            int i14 = 2;
            try {
                int i15 = 1;
                Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(a)};
                int i16 = 0;
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    byte b3 = (byte) 0;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1141 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getWindowTouchSlop() >> 8) + 19, (char) View.MeasureSpec.makeMeasureSpec(0, 0), -1683136635, false, $$c(b3, (byte) (b3 | SeosApduFactory.INS_CORE_ADMINISTRATION), b3), new Class[]{cls, cls});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                if (iIntValue == -1) {
                    $11 = ($10 + 77) % 128;
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int i17 = $11 + 93;
                    $10 = i17 % 128;
                    if (i17 % 2 != 0) {
                        throw null;
                    }
                    byte[] bArr = i;
                    if (bArr != null) {
                        int length = bArr.length;
                        byte[] bArr2 = new byte[length];
                        int i18 = 0;
                        while (i18 < length) {
                            int i19 = $11 + 23;
                            $10 = i19 % 128;
                            if (i19 % i14 != 0) {
                                Object[] objArr3 = {Integer.valueOf(bArr[i18])};
                                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                                if (objE2 == null) {
                                    byte b4 = (byte) i16;
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getMode(i16) + 1348, 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (40575 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), 174696306, false, $$c(b4, (byte) (b4 | 20), b4), new Class[]{cls});
                                }
                                bArr2[i18] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                                i15 = i15;
                                i18 = 0;
                            } else {
                                int i20 = i15;
                                Object[] objArr4 = {Integer.valueOf(bArr[i18])};
                                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                                if (objE3 == null) {
                                    byte b5 = (byte) 0;
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTapTimeout() >> 16) + 1348, 18 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) (40574 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING)), 174696306, false, $$c(b5, (byte) (b5 | 20), b5), new Class[]{cls});
                                }
                                bArr2[i18] = ((Byte) ((Method) objE3).invoke(null, objArr4)).byteValue();
                                i18++;
                                i15 = i20;
                            }
                            i14 = 2;
                            i16 = 0;
                        }
                        bArr = bArr2;
                    }
                    i5 = i15;
                    j2 = -4629929882874451924L;
                    if (bArr != null) {
                        byte[] bArr3 = i;
                        Object[] objArr5 = new Object[2];
                        objArr5[i5] = Integer.valueOf(e);
                        objArr5[0] = Integer.valueOf(i3);
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                        if (objE4 == null) {
                            byte b10 = (byte) 0;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1142, 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (char) ((Process.getThreadPriority(0) + 20) >> 6), -1683136635, false, $$c(b10, (byte) (b10 | SeosApduFactory.INS_CORE_ADMINISTRATION), b10), new Class[]{cls, cls});
                        }
                        iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) a) ^ (-4629929882874451924L))));
                    } else {
                        iIntValue = (short) (((short) (((long) h[i3 + ((int) (((long) e) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) a) ^ (-4629929882874451924L))));
                    }
                } else {
                    i5 = 1;
                    j2 = -4629929882874451924L;
                }
                if (iIntValue > 0) {
                    int i21 = $11 + 7;
                    $10 = i21 % 128;
                    if (i21 % 2 != 0) {
                        i10 = ((i3 + iIntValue) << 2) << ((int) (((long) e) - j2));
                        if (z) {
                            i11 = i5;
                        } else {
                            i11 = 0;
                        }
                    } else {
                        i10 = ((i3 + iIntValue) - 2) + ((int) (((long) e) ^ j2));
                        if (z) {
                            i11 = i5;
                        } else {
                            i11 = 0;
                        }
                    }
                    lVar.c = i10 + i11;
                    int i22 = f;
                    Object[] objArr6 = new Object[4];
                    objArr6[3] = sb;
                    objArr6[2] = Integer.valueOf(i22);
                    objArr6[i5] = Integer.valueOf(i2);
                    objArr6[0] = lVar;
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                    if (objE5 == null) {
                        byte b11 = (byte) 0;
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(2159 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 20 - View.resolveSizeAndState(0, 0, 0), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 9699), 936435359, false, $$c(b11, (byte) (b11 | 23), b11), new Class[]{Object.class, cls, cls, Object.class});
                    }
                    ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                    lVar.a = lVar.b;
                    byte[] bArr4 = i;
                    if (bArr4 != null) {
                        int length2 = bArr4.length;
                        byte[] bArr5 = new byte[length2];
                        for (int i23 = 0; i23 < length2; i23++) {
                            bArr5[i23] = (byte) (((long) bArr4[i23]) ^ j2);
                        }
                        bArr4 = bArr5;
                    }
                    if (bArr4 != null) {
                        i12 = i5;
                        i13 = i12;
                    } else {
                        i12 = i5;
                        i13 = 0;
                    }
                    while (true) {
                        lVar.e = i12;
                        if (lVar.e >= iIntValue) {
                            break;
                        }
                        if (i13 != 0) {
                            byte[] bArr6 = i;
                            int i24 = lVar.c;
                            lVar.c = i24 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i24]) ^ j2)) + s)) ^ b2));
                        } else {
                            short[] sArr = h;
                            int i25 = lVar.c;
                            lVar.c = i25 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i25]) ^ j2)) + s)) ^ b2));
                        }
                        sb.append(lVar.b);
                        lVar.a = lVar.b;
                        i12 = lVar.e + 1;
                    }
                }
                String string = sb.toString();
                $10 = ($11 + 77) % 128;
                objArr[0] = string;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }

        @Override // com.assaabloy.seos.c.c.b.InterfaceC0111b
        @NotNull
        public final byte[] a(@NotNull byte[] bArr) {
            int i2 = j + 33;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
                return bArr;
            }
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            int i3 = 50 / 0;
            return bArr;
        }

        @Override // com.assaabloy.seos.c.c.b.InterfaceC0111b
        @NotNull
        public final byte[] b(@NotNull byte[] bArr) {
            int i2 = j + 101;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
                return bArr;
            }
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            int i3 = 72 / 0;
            return bArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r5, short r6, byte r7) {
        /*
            int r5 = r5 * 2
            int r5 = r5 + 4
            int r7 = r7 * 4
            int r0 = 1 - r7
            int r6 = r6 + 66
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.q.m.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L17
            r4 = r6
            r3 = r2
            r6 = r5
            goto L2a
        L17:
            r3 = r6
            r6 = r5
            r5 = r3
            r3 = r2
        L1b:
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r7) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L26:
            int r3 = r3 + 1
            r4 = r1[r6]
        L2a:
            int r4 = -r4
            int r5 = r5 + r4
            int r6 = r6 + 1
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.m.$$c(int, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        j = 1;
        e = 0;
        f = 1;
        c();
        a = new m();
        try {
            Object[] objArr = {m.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 704, 42 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (4770 - Drawable.resolveOpacity(0, 0)), -1006623861, false, "b", new Class[]{Class.class});
            }
            ((Method) objE).invoke(null, objArr);
            c = com.assaabloy.seos.c.c.a.e;
            d = new f();
            int i2 = i + 57;
            j = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 83 / 0;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private m() {
    }

    public static com.assaabloy.seos.c.c.a a() {
        int i2 = f;
        com.assaabloy.seos.c.c.a aVar = c;
        int i3 = i2 + 23;
        e = i3 % 128;
        if (i3 % 2 == 0) {
            return aVar;
        }
        throw null;
    }

    @NotNull
    public static com.assaabloy.seos.c.c.d c(@NotNull Context context, @NotNull com.assaabloy.mobilekeys.api.internal.statistics.h hVar, boolean z, boolean z2, @NotNull r.e eVar) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        e eVarC = c(context, eVar);
        com.assaabloy.seos.c.c.b.InterfaceC0111b interfaceC0111bA = eVarC.a();
        com.assaabloy.seos.c.c.j jVarE = eVarC.e();
        com.assaabloy.seos.c.c.i iVarD = eVarC.d();
        Object[] objArr = new Object[1];
        g(new int[]{1519684073, -1514980549, 1609203424, -779986858, -1299834340, 428408786}, 11 - (ViewConfiguration.getLongPressTimeout() >> 16), objArr);
        com.assaabloy.seos.c.c.b bVar = new com.assaabloy.seos.c.c.b(interfaceC0111bA, new a(context, ((String) objArr[0]).intern(), eVar, hVar), c, jVarE, iVarD, z, z2);
        int i2 = e + 57;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return bVar;
        }
        throw null;
    }

    @NotNull
    public static com.assaabloy.seos.c.c.b.InterfaceC0111b d() {
        int i2 = e;
        com.assaabloy.seos.c.c.b.InterfaceC0111b interfaceC0111b = d;
        f = (i2 + 73) % 128;
        return interfaceC0111b;
    }

    private static void g(int[] iArr, int i2, Object[] objArr) throws Throwable {
        com.e.b.n nVar = new com.e.b.n();
        char[] cArr = new char[4];
        int i3 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = b;
        int i4 = 451735595;
        Class cls = Integer.TYPE;
        int i5 = 0;
        if (iArr2 != null) {
            int i10 = $11;
            $10 = (i10 + 61) % 128;
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            $10 = (i10 + 111) % 128;
            int i11 = 0;
            while (i11 < length) {
                $11 = ($10 + 53) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE == null) {
                        int iIndexOf = 2216 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                        int iIndexOf2 = 20 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5);
                        char cCombineMeasuredStates = (char) View.combineMeasuredStates(i5, i5);
                        byte b2 = (byte) i5;
                        byte b3 = (byte) (b2 + 2);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iIndexOf2, cCombineMeasuredStates, -1131886286, false, $$c(b2, b3, (byte) (b3 - 2)), new Class[]{cls});
                    }
                    iArr3[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i11++;
                    i4 = i4;
                    i3 = i3;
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
        int i12 = i3;
        int i13 = i4;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = b;
        int i14 = 16;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i15 = 0;
            while (i15 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i15])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i13);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = (byte) (b4 + 2);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollDefaultDelay() >> i14) + 2217, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 20, (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), -1131886286, false, $$c(b4, b5, (byte) (b5 - 2)), new Class[]{cls});
                }
                iArr6[i15] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i15++;
                i14 = i14;
                cArr = cArr;
                iArr5 = iArr5;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        int i16 = i14;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i17 = nVar.d;
            if (i17 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            $10 = ($11 + 51) % 128;
            int i18 = iArr[i17];
            char c2 = (char) (i18 >> 16);
            cArr3[0] = c2;
            char c3 = (char) i18;
            char c4 = 1;
            cArr3[1] = c3;
            char c5 = (char) (iArr[i17 + 1] >> 16);
            cArr3[i12] = c5;
            char c10 = (char) iArr[i17 + 1];
            cArr3[3] = c10;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c5 << 16) + c10;
            com.e.b.n.a(iArr4);
            int i19 = 0;
            while (i19 < i16) {
                int i20 = nVar.e ^ iArr4[i19];
                nVar.e = i20;
                int iD = com.e.b.n.d(i20);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[i12] = nVar;
                objArr4[c4] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Gravity.getAbsoluteGravity(0, 0) + 1199, Drawable.resolveOpacity(0, 0) + 18, (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), -1545368315, false, $$c(b10, b11, b11), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i19++;
                c4 = c4;
                i16 = 16;
            }
            char c11 = c4;
            int i21 = nVar.e;
            int i22 = nVar.b;
            nVar.e = i22;
            nVar.b = i21;
            i16 = 16;
            int i23 = i21 ^ iArr4[16];
            nVar.b = i23;
            int i24 = i22 ^ iArr4[17];
            nVar.e = i24;
            cArr3[0] = (char) (i24 >>> 16);
            cArr3[c11] = (char) i24;
            cArr3[i12] = (char) (i23 >>> 16);
            cArr3[3] = (char) i23;
            com.e.b.n.a(iArr4);
            int i25 = nVar.d;
            cArr2[i25 * 2] = cArr3[0];
            cArr2[(i25 * 2) + 1] = cArr3[c11];
            cArr2[(i25 * 2) + 2] = cArr3[i12];
            cArr2[(i25 * 2) + 3] = cArr3[3];
            int i26 = i12;
            Object[] objArr5 = new Object[i26];
            objArr5[c11] = nVar;
            objArr5[0] = nVar;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                byte b12 = (byte) 0;
                byte b13 = (byte) (b12 + 1);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1199, 18 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) View.combineMeasuredStates(0, 0), -898472669, false, $$c(b12, b13, (byte) (b13 - 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            $10 = ($11 + 29) % 128;
            i12 = i26;
        }
    }

    static void init$0() {
        $$a = new byte[]{49, 8, 92, -15};
        $$b = 71;
    }

    @NotNull
    private static e c(@NotNull Context context, @NotNull r.e eVar) {
        Pair pair;
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        c cVar = new c(context);
        d dVar = new d(context, cVar);
        cVar.a(dVar.e());
        int i2 = b.c[eVar.ordinal()];
        if (i2 == 1) {
            pair = TuplesKt.to(cVar, dVar);
        } else if (i2 != 2) {
            pair = TuplesKt.to(com.assaabloy.seos.c.c.j.c, com.assaabloy.seos.c.c.i.b);
        } else {
            pair = TuplesKt.to(dVar, dVar);
            e = (f + 111) % 128;
        }
        com.assaabloy.seos.c.c.j jVar = (com.assaabloy.seos.c.c.j) pair.component1();
        com.assaabloy.seos.c.c.i iVar = (com.assaabloy.seos.c.c.i) pair.component2();
        com.assaabloy.seos.c.c.b.InterfaceC0111b interfaceC0111b = d;
        Intrinsics.checkNotNullExpressionValue(jVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullExpressionValue(iVar, ResidentOffersDataFactory.EMPTY_STRING);
        return new e(interfaceC0111b, jVar, iVar);
    }

    static void c() {
        b = new int[]{-1323778437, 1964953469, 1723420321, -1993938840, -376753027, -9425633, -1307831729, 1502225700, -1052089351, 1730680739, -2124884983, 1598464206, 562048783, 1609554825, 1696190507, 1010127211, 2002218959, 163865280};
    }
}
