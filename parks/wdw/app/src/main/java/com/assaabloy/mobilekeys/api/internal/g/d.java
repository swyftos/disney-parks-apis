package com.assaabloy.mobilekeys.api.internal.g;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import com.e.b.m;
import com.e.b.q;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class d {

    @NotNull
    public final a e;

    public static final class a {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static boolean k;
        private static boolean l;
        private static char[] m;
        private static int n;
        private static int o;
        private static int t;

        @Nullable
        private c a;
        private int b;
        private boolean c;

        @NotNull
        private Context d;

        @NotNull
        private String e;

        @NotNull
        private String f;
        private long g;
        private int h;
        private long i;
        private int j;

        /* JADX WARN: Code duplicated, block: B:10:0x002a  */
        /* JADX WARN: Code duplicated, block: B:8:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r5, int r6, short r7) {
            /*
                int r7 = r7 * 3
                int r7 = 4 - r7
                int r5 = r5 * 4
                int r0 = 1 - r5
                byte[] r1 = com.assaabloy.mobilekeys.api.internal.g.d.a.$$a
                int r6 = r6 * 2
                int r6 = r6 + 103
                byte[] r0 = new byte[r0]
                r2 = 0
                int r5 = 0 - r5
                if (r1 != 0) goto L19
                r3 = r5
                r6 = r7
                r4 = r2
                goto L2c
            L19:
                r3 = r7
                r7 = r6
                r6 = r3
                r3 = r2
            L1d:
                byte r4 = (byte) r7
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r5) goto L2a
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                return r5
            L2a:
                r3 = r1[r6]
            L2c:
                int r7 = r7 + r3
                int r6 = r6 + 1
                r3 = r4
                goto L1d
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.g.d.a.$$c(byte, int, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            o = 0;
            t = 1;
            m = new char[]{10249, 10315, 10313, 10334, 10311, 10308, 10307, 10309, 10679, 10317, 10329, 10332, 10318, 10312, 10316, 10314, 10674, 10335, 10264, 10333, 10358, 10672, 10306, 10675, 10362, 10248, 10678};
            n = 359802936;
            k = true;
            l = true;
        }

        public a(@NotNull Context context) throws Throwable {
            Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
            this.e = f.e(context);
            this.h = 1;
            this.j = 3;
            this.g = 5242880L;
            this.i = 15728640L;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, ResidentOffersDataFactory.EMPTY_STRING);
            this.d = applicationContext;
            StringBuilder sb = new StringBuilder();
            sb.append(context.getFilesDir().toString());
            Object[] objArr = new Object[1];
            p(null, 127 - ExpandableListView.getPackedPositionType(0L), null, "\u008f\u008d\u0083\u008e\u0087\u008d\u008b\u0088\u008c\u008a\u008b\u008a\u0089\u0087\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr);
            sb.append(((String) objArr[0]).intern());
            this.f = sb.toString();
        }

        public static /* synthetic */ Object e(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i10) {
            int i11 = ~i5;
            int i12 = ~i3;
            int i13 = ~(i11 | i12);
            int i14 = ~(i11 | i2);
            int i15 = i13 | i14 | (~(i12 | i2));
            int i16 = i14 | i3;
            int i17 = ~i2;
            int i18 = (~(i3 | i17 | i5)) | (~(i11 | i17 | i12)) | (~(i12 | i5 | i2));
            int i19 = i5 + i2 + i + ((-1329026341) * i4) + ((-1277752516) * i10);
            int i20 = i19 * i19;
            int i21 = ((1212708917 * i5) - 1912602624) + ((-659060787) * i2) + ((-1871769704) * i15) + (i16 * 935884852) + (935884852 * i18) + (276824064 * i) + (494927872 * i4) + (1577058304 * i10) + ((-1783103488) * i20);
            int i22 = (i5 * 595972471) + 129777640 + (i2 * 595971967) + (i15 * (-504)) + (i16 * 252) + (i18 * 252) + (i * 595972219) + (i4 * (-1341978823)) + (i10 * 731850196) + (i20 * 1869086720);
            return i21 + ((i22 * i22) * (-846725120)) != 1 ? c(objArr) : d(objArr);
        }

        static void init$0() {
            $$a = new byte[]{118, -75, 17, 63};
            $$b = 187;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:11:0x002a  */
        /* JADX WARN: Code duplicated, block: B:8:0x001a  */
        private static void p(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
            int i2;
            char[] charArray;
            String str3 = str2;
            int i3 = $11;
            int i4 = i3 + 99;
            $10 = i4 % 128;
            Object bytes = str3;
            if (i4 % 2 != 0) {
                int i5 = 86 / 0;
                if (str3 != null) {
                    bytes = str3;
                    i2 = i3 + 103;
                    $10 = i2 % 128;
                    if (i2 % 2 == 0) {
                        str3.getBytes("ISO-8859-1");
                        throw null;
                    }
                    bytes = str3.getBytes("ISO-8859-1");
                }
            } else if (str3 != null) {
                bytes = str3;
                i2 = i3 + 103;
                $10 = i2 % 128;
                if (i2 % 2 == 0) {
                    str3.getBytes("ISO-8859-1");
                    throw null;
                }
                bytes = str3.getBytes("ISO-8859-1");
            }
            bytes = str3;
            byte[] bArr = (byte[]) bytes;
            if (str != null) {
                int i10 = $11 + 19;
                $10 = i10 % 128;
                if (i10 % 2 != 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.i iVar = new com.e.b.i();
            char[] cArr2 = m;
            Class cls = Integer.TYPE;
            if (cArr2 != null) {
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                int i11 = 0;
                while (i11 < length) {
                    int i12 = $11 + 105;
                    $10 = i12 % 128;
                    if (i12 % 2 != 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(cArr2[i11])};
                            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                            if (objE == null) {
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(282 - Color.argb(0, 0, 0, 0), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 45, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), 392785538, false, "i", new Class[]{cls});
                            }
                            cArr3[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                            i11 %= 1;
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    } else {
                        Object[] objArr3 = {Integer.valueOf(cArr2[i11])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                        if (objE2 == null) {
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionGroup(0L) + 282, 47 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) KeyEvent.normalizeMetaState(0), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr3[i11] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i11++;
                    }
                }
                cArr2 = cArr3;
            }
            Object[] objArr4 = {Integer.valueOf(n)};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
            if (objE3 == null) {
                byte b = (byte) 0;
                byte b2 = b;
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1677 - ExpandableListView.getPackedPositionChild(0L), 19 - ExpandableListView.getPackedPositionChild(0L), (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 8384), 716742762, false, $$c(b, b2, b2), new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
            if (l) {
                int length2 = bArr.length;
                iVar.d = length2;
                char[] cArr4 = new char[length2];
                iVar.a = 0;
                while (true) {
                    int i13 = iVar.a;
                    int i14 = iVar.d;
                    if (i13 >= i14) {
                        objArr[0] = new String(cArr4);
                        return;
                    }
                    cArr4[i13] = (char) (cArr2[bArr[(i14 - 1) - i13] + i] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getLongPressTimeout() >> 16) + 236, View.MeasureSpec.getSize(0) + 46, (char) (41137 - (ViewConfiguration.getTapTimeout() >> 16)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            } else if (k) {
                int length3 = cArr.length;
                iVar.d = length3;
                char[] cArr5 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i15 = iVar.a;
                    int i16 = iVar.d;
                    if (i15 >= i16) {
                        objArr[0] = new String(cArr5);
                        return;
                    }
                    cArr5[i15] = (char) (cArr2[cArr[(i16 - 1) - i15] - i] - iIntValue);
                    Object[] objArr6 = {iVar, iVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 236, 46 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (41137 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                }
            } else {
                int length4 = iArr.length;
                iVar.d = length4;
                char[] cArr6 = new char[length4];
                iVar.a = 0;
                $10 = ($11 + 57) % 128;
                while (true) {
                    int i17 = iVar.a;
                    int i18 = iVar.d;
                    if (i17 >= i18) {
                        objArr[0] = new String(cArr6);
                        return;
                    } else {
                        cArr6[i17] = (char) (cArr2[iArr[(i18 - 1) - i17] - i] - iIntValue);
                        iVar.a = i17 + 1;
                    }
                }
            }
        }

        @NotNull
        public final String a() {
            int i = (o + 17) % 128;
            t = i;
            String str = this.e;
            o = (i + 5) % 128;
            return str;
        }

        @NotNull
        public final Context b() {
            int i = t + 105;
            o = i % 128;
            if (i % 2 == 0) {
                return this.d;
            }
            throw null;
        }

        public final int c() {
            int i = t;
            int i2 = this.b;
            o = (i + 23) % 128;
            return i2;
        }

        @Nullable
        public final c d() {
            int i = o;
            c cVar = this.a;
            t = (i + 61) % 128;
            return cVar;
        }

        public final int f() {
            int i = t + 83;
            int i2 = i % 128;
            o = i2;
            int i3 = i % 2;
            int i4 = this.h;
            if (i3 != 0) {
                int i5 = 14 / 0;
            }
            t = (i2 + 111) % 128;
            return i4;
        }

        public final long g() {
            int i = (t + 67) % 128;
            o = i;
            long j = this.i;
            t = (i + 89) % 128;
            return j;
        }

        @NotNull
        public final a h() {
            int i = (t + 21) % 128;
            o = i;
            this.c = true;
            int i2 = i + 83;
            t = i2 % 128;
            if (i2 % 2 != 0) {
                return this;
            }
            throw null;
        }

        @NotNull
        public final String i() {
            return (String) e((int) Process.getElapsedCpuTime(), 25748439, new Object[]{this}, new Random().nextInt(618532789), Process.myTid(), -25748439, Process.myTid());
        }

        public final int j() {
            return ((Integer) e((int) Thread.currentThread().getId(), -187478974, new Object[]{this}, new Random().nextInt(619792920), (int) Runtime.getRuntime().freeMemory(), 187478975, Thread.currentThread().getPriority())).intValue();
        }

        @NotNull
        public final d l() throws Throwable {
            if (TextUtils.isEmpty(this.e)) {
                f fVar = f.a;
                this.e = f.e(this.d);
            }
            byte b = 0;
            if (this.c) {
                o = (t + 41) % 128;
                if (this.a == null) {
                    this.a = new e();
                }
                int i = this.h;
                if (i < 0) {
                    StringBuilder sb = new StringBuilder();
                    Object[] objArr = new Object[1];
                    p(null, 127 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), null, "\u0093\u0095\u0089\u0094\u0085\u0086\u0083\u008e\u0093\u0090\u0083\u0085\u008f\u0090\u0087\u008f\u0087\u008d\u0093\u008c\u0085\u0086\u0092\u0091\u0090\u0085", objArr);
                    sb.append(((String) objArr[0]).intern());
                    sb.append(this.h);
                    throw new IllegalArgumentException(sb.toString().toString());
                }
                int i2 = (t + 27) % 128;
                o = i2;
                if (i != 1) {
                    if (i == 2 && this.i <= 0) {
                        t = (i2 + 43) % 128;
                        Object[] objArr2 = new Object[1];
                        p(null, 127 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), null, "\u009a\u0093\u0099\u0093\u0087\u0084\u0093\u008f\u008a\u0098\u0082\u0093\u0087\u009b\u0085\u008a\u0093\u0086\u0092\u008f\u0083\u008f\u0093\u0096\u0092\u0082", objArr2);
                        throw new IllegalArgumentException(((String) objArr2[0]).intern().toString());
                    }
                } else {
                    if (this.j <= 0) {
                        Object[] objArr3 = new Object[1];
                        p(null, View.MeasureSpec.makeMeasureSpec(0, 0) + SignalFilter.MAX_RSSI, null, "\u009a\u0093\u0099\u0093\u0087\u0084\u0093\u008f\u008a\u0098\u0082\u0093\u008f\u0090\u0098\u0083\u0094\u0093\u0087\u0086\u0085\u0097\u0093\u0096\u0092\u0082", objArr3);
                        throw new IllegalArgumentException(((String) objArr3[0]).intern().toString());
                    }
                    t = (i2 + 109) % 128;
                }
            }
            d dVar = new d(this, b);
            o = (t + 41) % 128;
            return dVar;
        }

        private static /* synthetic */ Object c(Object[] objArr) {
            a aVar = (a) objArr[0];
            int i = o + 101;
            t = i % 128;
            int i2 = i % 2;
            String str = aVar.f;
            if (i2 != 0) {
                return str;
            }
            throw null;
        }

        private static /* synthetic */ Object d(Object[] objArr) {
            a aVar = (a) objArr[0];
            int i = o;
            t = (i + 87) % 128;
            int i2 = aVar.j;
            int i3 = i + 11;
            t = i3 % 128;
            if (i3 % 2 != 0) {
                return Integer.valueOf(i2);
            }
            throw null;
        }

        public final boolean e() {
            int i = t + 89;
            o = i % 128;
            if (i % 2 == 0) {
                return this.c;
            }
            throw null;
        }
    }

    public static final class e implements c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int b;
        private static int f;
        private static int i;

        @NotNull
        private final String d;

        @NotNull
        private final ThreadLocal<SimpleDateFormat> c = new C0097d();

        @NotNull
        private final ThreadLocal<SimpleDateFormat> e = new C0098e();

        @NotNull
        private final ThreadLocal<Date> a = new a();

        public static final class a extends ThreadLocal<Date> {
            a() {
            }

            @Override // java.lang.ThreadLocal
            public final /* synthetic */ Date initialValue() {
                return new Date();
            }
        }

        /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.g.d$e$d, reason: collision with other inner class name */
        public static final class C0097d extends ThreadLocal<SimpleDateFormat> {
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static int $10;
            private static int $11;
            private static int a;
            private static int c;
            private static long e;

            /* JADX WARN: Code duplicated, block: B:10:0x0023  */
            /* JADX WARN: Code duplicated, block: B:8:0x001d  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            private static java.lang.String $$c(byte r6, short r7, byte r8) {
                /*
                    int r8 = 108 - r8
                    int r7 = r7 + 4
                    int r6 = r6 * 3
                    int r0 = r6 + 1
                    byte[] r1 = com.assaabloy.mobilekeys.api.internal.g.d.e.C0097d.$$a
                    byte[] r0 = new byte[r0]
                    r2 = 0
                    if (r1 != 0) goto L13
                    r3 = r6
                    r8 = r7
                    r4 = r2
                    goto L28
                L13:
                    r3 = r2
                L14:
                    byte r4 = (byte) r8
                    r0[r3] = r4
                    int r7 = r7 + 1
                    int r4 = r3 + 1
                    if (r3 != r6) goto L23
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r0, r2)
                    return r6
                L23:
                    r3 = r1[r7]
                    r5 = r8
                    r8 = r7
                    r7 = r5
                L28:
                    int r7 = r7 + r3
                    r3 = r8
                    r8 = r7
                    r7 = r3
                    r3 = r4
                    goto L14
                */
                throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.g.d.e.C0097d.$$c(byte, short, byte):java.lang.String");
            }

            static {
                init$0();
                $10 = 0;
                $11 = 1;
                c = 0;
                a = 1;
                e = -1718372295832635055L;
            }

            C0097d() {
            }

            private static void b(String str, int i, Object[] objArr) throws Throwable {
                char[] charArray;
                $10 = ($11 + 113) % 128;
                if (str != null) {
                    charArray = str.toCharArray();
                    $10 = ($11 + 111) % 128;
                } else {
                    charArray = str;
                }
                q qVar = new q();
                char[] cArrA = q.a(e ^ (-8505602535158831873L), charArray, i);
                qVar.b = 4;
                while (true) {
                    int i2 = qVar.b;
                    if (i2 >= cArrA.length) {
                        objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                        return;
                    }
                    $10 = ($11 + 121) % 128;
                    int i3 = i2 - 4;
                    qVar.e = i3;
                    try {
                        Object[] objArr2 = {Long.valueOf(cArrA[i2] ^ cArrA[i2 % 4]), Long.valueOf(i3), Long.valueOf(e)};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                        if (objE == null) {
                            int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1982;
                            int maxKeyCode = 19 - (KeyEvent.getMaxKeyCode() >> 16);
                            char c2 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                            byte b = (byte) 0;
                            byte b2 = (byte) (b - 1);
                            String str$$c = $$c(b, b2, (byte) (b2 + 1));
                            Class cls = Long.TYPE;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay, maxKeyCode, c2, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                        }
                        cArrA[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        Object[] objArr3 = {qVar, qVar};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                        if (objE2 == null) {
                            byte b3 = (byte) 0;
                            byte b4 = (byte) (b3 - 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 2079, 20 - Gravity.getAbsoluteGravity(0, 0), (char) (View.combineMeasuredStates(0, 0) + 56878), 1600006126, false, $$c(b3, b4, (byte) (-b4)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE2).invoke(null, objArr3);
                        $11 = ($10 + 81) % 128;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
            }

            @NotNull
            private static SimpleDateFormat d() throws Throwable {
                Object[] objArr = new Object[1];
                b("分剋闫ᆌ䠈鈔\uaafdⓚᱎ\u0b7a颡Ӱ뽌荻ɜ贺㙝ভ땗\uf61b袵\uf0d5", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1, objArr);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(((String) objArr[0]).intern(), Locale.ENGLISH);
                int i = c + 53;
                a = i % 128;
                if (i % 2 != 0) {
                    return simpleDateFormat;
                }
                throw null;
            }

            static void init$0() {
                $$a = new byte[]{91, -36, -2, 23};
                $$b = 253;
            }

            @Override // java.lang.ThreadLocal
            public final /* synthetic */ SimpleDateFormat initialValue() throws Throwable {
                int i = a + 55;
                c = i % 128;
                if (i % 2 == 0) {
                    return d();
                }
                d();
                throw null;
            }
        }

        /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.g.d$e$e, reason: collision with other inner class name */
        public static final class C0098e extends ThreadLocal<SimpleDateFormat> {
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static int $10;
            private static int $11;
            private static byte[] a;
            private static int b;
            private static int c;
            private static short[] d;
            private static int e;
            private static int f;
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
            private static java.lang.String $$c(int r5, byte r6, int r7) {
                /*
                    int r6 = r6 + 98
                    int r5 = r5 * 2
                    int r0 = r5 + 1
                    int r7 = r7 * 2
                    int r7 = 3 - r7
                    byte[] r1 = com.assaabloy.mobilekeys.api.internal.g.d.e.C0098e.$$a
                    byte[] r0 = new byte[r0]
                    r2 = 0
                    if (r1 != 0) goto L14
                    r4 = r5
                    r3 = r2
                    goto L26
                L14:
                    r3 = r2
                L15:
                    int r7 = r7 + 1
                    byte r4 = (byte) r6
                    r0[r3] = r4
                    if (r3 != r5) goto L22
                    java.lang.String r5 = new java.lang.String
                    r5.<init>(r0, r2)
                    return r5
                L22:
                    int r3 = r3 + 1
                    r4 = r1[r7]
                L26:
                    int r6 = r6 + r4
                    goto L15
                */
                throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.g.d.e.C0098e.$$c(int, byte, int):java.lang.String");
            }

            static {
                init$0();
                $10 = 0;
                $11 = 1;
                f = 0;
                j = 1;
                e = -349474973;
                c = 1280141412;
                b = -84455963;
                a = new byte[]{20, 20, 113, -33, 20, 93, 41, 20, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, 6, 20, 13, 31, 20, 67, 52, 20, 116, SeosApduFactory.INS_RESPONSE, 20, 20, 20, 44};
            }

            C0098e() {
            }

            @NotNull
            private static SimpleDateFormat d() throws Throwable {
                Object[] objArr = new Object[1];
                g((byte) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 1229314735 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1486485681, (short) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 56), KeyEvent.normalizeMetaState(0) - 49, objArr);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(((String) objArr[0]).intern(), Locale.ENGLISH);
                f = (j + 5) % 128;
                return simpleDateFormat;
            }

            /* JADX WARN: Code duplicated, block: B:58:0x0269 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:59:0x026b  */
            /* JADX WARN: Code duplicated, block: B:60:0x0286  */
            /* JADX WARN: Code duplicated, block: B:78:0x02b0 A[EDGE_INSN: B:78:0x02b0->B:62:0x02b0 BREAK  A[LOOP:2: B:56:0x0263->B:61:0x02a0], SYNTHETIC] */
            private static void g(byte b2, int i, int i2, short s, int i3, Object[] objArr) throws Throwable {
                int i4;
                long j2;
                int i5;
                int i10;
                l lVar = new l();
                StringBuilder sb = new StringBuilder();
                try {
                    int i11 = 1;
                    Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(c)};
                    int i12 = 0;
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    byte b3 = -1;
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 + 2);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1142 - (ViewConfiguration.getPressedStateDuration() >> 16), View.combineMeasuredStates(0, 0) + 19, (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), -1683136635, false, $$c(b4, b5, (byte) (b5 - 2)), new Class[]{cls, cls});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    int i13 = iIntValue == -1 ? 1 : 0;
                    if (i13 != 0) {
                        byte[] bArr = a;
                        if (bArr != null) {
                            int length = bArr.length;
                            byte[] bArr2 = new byte[length];
                            $11 = ($10 + 93) % 128;
                            int i14 = 0;
                            while (i14 < length) {
                                Object[] objArr3 = {Integer.valueOf(bArr[i14])};
                                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                                if (objE2 == null) {
                                    int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i12, i12) + 1348;
                                    int i15 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19;
                                    char deadChar = (char) (40574 - KeyEvent.getDeadChar(i12, i12));
                                    byte b10 = (byte) i12;
                                    byte b11 = (byte) (b10 + 3);
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode, i15, deadChar, 174696306, false, $$c(b10, b11, (byte) (b11 - 3)), new Class[]{cls});
                                }
                                bArr2[i14] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                                i14++;
                                $11 = ($10 + 73) % 128;
                                i11 = i11;
                                i12 = i12;
                                b3 = b3;
                            }
                            bArr = bArr2;
                        }
                        i4 = i11;
                        int i16 = i12;
                        j2 = -4629929882874451924L;
                        if (bArr != null) {
                            byte[] bArr3 = a;
                            Object[] objArr4 = new Object[2];
                            objArr4[i4] = Integer.valueOf(e);
                            objArr4[i16] = Integer.valueOf(i2);
                            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                            if (objE3 == null) {
                                byte b12 = (byte) i16;
                                byte b13 = (byte) (b12 + 2);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 18 - ExpandableListView.getPackedPositionChild(0L), (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), -1683136635, false, $$c(b12, b13, (byte) (b13 - 2)), new Class[]{cls, cls});
                            }
                            iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) c) ^ (-4629929882874451924L))));
                        } else {
                            iIntValue = (short) (((short) (((long) d[i2 + ((int) (((long) e) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) c) ^ (-4629929882874451924L))));
                        }
                    } else {
                        i4 = 1;
                        j2 = -4629929882874451924L;
                    }
                    if (iIntValue > 0) {
                        lVar.c = ((i2 + iIntValue) - 2) + ((int) (((long) e) ^ j2)) + i13;
                        int i17 = b;
                        Object[] objArr5 = new Object[4];
                        objArr5[3] = sb;
                        objArr5[2] = Integer.valueOf(i17);
                        objArr5[i4] = Integer.valueOf(i);
                        objArr5[0] = lVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                        if (objE4 == null) {
                            byte b14 = (byte) 0;
                            byte b15 = b14;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2158 - View.getDefaultSize(0, 0), ExpandableListView.getPackedPositionChild(r9) + 21, (char) (9700 - (ViewConfiguration.getPressedStateDuration() >> 16)), 936435359, false, $$c(b14, b15, b15), new Class[]{Object.class, cls, cls, Object.class});
                        }
                        ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                        lVar.a = lVar.b;
                        byte[] bArr4 = a;
                        if (bArr4 != null) {
                            int length2 = bArr4.length;
                            byte[] bArr5 = new byte[length2];
                            int i18 = 0;
                            while (i18 < length2) {
                                int i19 = $11 + 11;
                                $10 = i19 % 128;
                                if (i19 % 2 != 0) {
                                    bArr5[i18] = (byte) (((long) bArr4[i18]) / j2);
                                } else {
                                    bArr5[i18] = (byte) (((long) bArr4[i18]) ^ j2);
                                    i18++;
                                }
                            }
                            bArr4 = bArr5;
                        }
                        if (bArr4 != null) {
                            int i20 = $11 + 55;
                            $10 = i20 % 128;
                            if (i20 % 2 == 0) {
                                i10 = i4;
                                i5 = i10;
                            }
                            while (true) {
                                lVar.e = i10;
                                if (lVar.e < iIntValue) {
                                    break;
                                }
                                if (i5 != 0) {
                                    byte[] bArr6 = a;
                                    int i21 = lVar.c;
                                    lVar.c = i21 - 1;
                                    lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i21]) ^ j2)) + s)) ^ b2));
                                } else {
                                    short[] sArr = d;
                                    int i22 = lVar.c;
                                    lVar.c = i22 - 1;
                                    lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i22]) ^ j2)) + s)) ^ b2));
                                }
                                sb.append(lVar.b);
                                lVar.a = lVar.b;
                                i10 = lVar.e + 1;
                            }
                        } else {
                            $11 = ($10 + 115) % 128;
                        }
                        i10 = i4;
                        i5 = 0;
                        while (true) {
                            lVar.e = i10;
                            if (lVar.e < iIntValue) {
                                break;
                                break;
                            }
                            if (i5 != 0) {
                                byte[] bArr7 = a;
                                int i23 = lVar.c;
                                lVar.c = i23 - 1;
                                lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i23]) ^ j2)) + s)) ^ b2));
                            } else {
                                short[] sArr2 = d;
                                int i24 = lVar.c;
                                lVar.c = i24 - 1;
                                lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr2[i24]) ^ j2)) + s)) ^ b2));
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

            static void init$0() {
                $$a = new byte[]{22, 69, 123, -67};
                $$b = 194;
            }

            @Override // java.lang.ThreadLocal
            public final /* synthetic */ SimpleDateFormat initialValue() throws Throwable {
                j = (f + 61) % 128;
                SimpleDateFormat simpleDateFormatD = d();
                f = (j + 31) % 128;
                return simpleDateFormatD;
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r5, byte r6, byte r7) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.g.d.e.$$a
                int r5 = r5 * 3
                int r5 = r5 + 4
                int r7 = r7 * 2
                int r7 = r7 + 102
                int r6 = r6 * 2
                int r1 = 1 - r6
                byte[] r1 = new byte[r1]
                r2 = 0
                int r6 = 0 - r6
                if (r0 != 0) goto L19
                r4 = r7
                r3 = r2
                r7 = r6
                goto L29
            L19:
                r3 = r2
            L1a:
                byte r4 = (byte) r7
                r1[r3] = r4
                if (r3 != r6) goto L25
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L25:
                int r3 = r3 + 1
                r4 = r0[r5]
            L29:
                int r7 = r7 + r4
                int r5 = r5 + 1
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.g.d.e.$$c(short, byte, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            i = 0;
            f = 1;
            b = -2108220239;
        }

        public e() throws Throwable {
            Object[] objArr = new Object[1];
            g(5 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), true, "&\uffe7￢5\uffe75\uffe7￢￼5\uffe7\ufff15\uffe7￢&\uffe7\uffef", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 17, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 87, objArr);
            this.d = ((String) objArr[0]).intern();
        }

        /* JADX WARN: Code duplicated, block: B:38:0x0169  */
        /* JADX WARN: Code duplicated, block: B:39:0x016a  */
        private static void g(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
            char[] charArray;
            int i5;
            Throwable cause;
            int i10;
            if (str != null) {
                $10 = ($11 + 3) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            m mVar = new m();
            char[] cArr2 = new char[i3];
            int i11 = 0;
            mVar.d = 0;
            while (true) {
                int i12 = mVar.d;
                if (i12 >= i3) {
                    break;
                }
                char c = cArr[i12];
                mVar.e = c;
                char c2 = (char) (i4 + c);
                cArr2[i12] = c2;
                try {
                    Object[] objArr2 = new Object[2];
                    objArr2[1] = Integer.valueOf(b);
                    objArr2[i11] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int i13 = 1275 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        int touchSlop = 19 - (ViewConfiguration.getTouchSlop() >> 8);
                        char c3 = (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1);
                        i10 = 224540892;
                        byte b2 = (byte) i11;
                        byte b3 = b2;
                        String str$$c = $$c(b2, b3, b3);
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i13, touchSlop, c3, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        i10 = 224540892;
                    }
                    cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = mVar;
                    objArr3[i11] = mVar;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                    if (objE2 == null) {
                        byte b4 = (byte) i11;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1160 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getPressedStateDuration() >> 16) + 19, (char) (View.MeasureSpec.getMode(i11) + 4786), -1425669691, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    $11 = ($10 + 45) % 128;
                    i11 = 0;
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
            if (i2 > 0) {
                mVar.c = i2;
                char[] cArr3 = new char[i3];
                i5 = 0;
                System.arraycopy(cArr2, 0, cArr3, 0, i3);
                int i14 = mVar.c;
                System.arraycopy(cArr3, 0, cArr2, i3 - i14, i14);
                int i15 = mVar.c;
                System.arraycopy(cArr3, i15, cArr2, 0, i3 - i15);
            } else {
                i5 = 0;
            }
            if (z) {
                $11 = ($10 + 97) % 128;
                char[] cArr4 = new char[i3];
                mVar.d = i5;
                while (true) {
                    int i16 = mVar.d;
                    if (i16 >= i3) {
                        break;
                    }
                    cArr4[i16] = cArr2[(i3 - i16) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - View.MeasureSpec.getSize(0), 18 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 4787), -1425669691, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                cArr2 = cArr4;
            }
            String str2 = new String(cArr2);
            $11 = ($10 + 107) % 128;
            objArr[0] = str2;
        }

        static void init$0() {
            $$a = new byte[]{85, 29, 8, -33};
            $$b = 146;
        }

        @Override // com.assaabloy.mobilekeys.api.internal.g.c
        @NotNull
        public final String c(long j) throws Throwable {
            this.a.get().setTime(j);
            StringBuilder sb = new StringBuilder();
            sb.append(this.e.get().format(this.a.get()));
            Object[] objArr = new Object[1];
            g(5 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), false, "ￒ\u0010\u0013\u000b", Color.alpha(0) + 4, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 117, objArr);
            sb.append(((String) objArr[0]).intern());
            String string = sb.toString();
            int i2 = f + 73;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        @Override // com.assaabloy.mobilekeys.api.internal.g.c
        @NotNull
        public final String d(long j, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            f = (i + 109) % 128;
            this.a.get().setTime(j);
            String str4 = this.c.get().format(this.a.get());
            int iMyPid = Process.myPid();
            int iMyTid = Process.myTid();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str5 = String.format(Locale.ENGLISH, this.d, Arrays.copyOf(new Object[]{str4, Integer.valueOf(iMyPid), Integer.valueOf(iMyTid), str, str2, str3}, 6));
            Intrinsics.checkNotNullExpressionValue(str5, ResidentOffersDataFactory.EMPTY_STRING);
            f = (i + 85) % 128;
            return str5;
        }
    }

    private d(a aVar) {
        this.e = aVar;
    }

    public /* synthetic */ d(a aVar, byte b) {
        this(aVar);
    }
}
