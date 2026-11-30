package com.assaabloy.mobilekeys.api.analytics.c.c;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.i;
import com.e.b.l;
import com.e.b.q;
import com.e.b.s;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public class b implements com.assaabloy.mobilekeys.api.analytics.c.c.d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int f;
    private static int g;
    private static byte[] i;
    private static int j;
    private static int l;
    private static int m;
    private static short[] o;

    @NotNull
    private final m0 a;

    @NotNull
    private final p0 b;

    @NotNull
    private final p0 c;

    @Nullable
    private f2 d;

    @NotNull
    private final p0 e;

    @Nullable
    private f2 h;

    public static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int b;
        private static char[] e;
        private int c;
        private /* synthetic */ Function0<Unit> d;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r6, short r7, int r8) {
            /*
                int r7 = r7 + 4
                int r6 = r6 + 117
                int r8 = r8 * 2
                int r0 = 1 - r8
                byte[] r1 = com.assaabloy.mobilekeys.api.analytics.c.c.b.a.$$c
                byte[] r0 = new byte[r0]
                r2 = 0
                int r8 = 0 - r8
                if (r1 != 0) goto L16
                r6 = r8
                r3 = r1
                r4 = r2
                r1 = r7
                goto L2c
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r6
                r0[r3] = r4
                int r7 = r7 + 1
                int r4 = r3 + 1
                if (r3 != r8) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L26:
                r3 = r1[r7]
                r5 = r1
                r1 = r7
                r7 = r3
                r3 = r5
            L2c:
                int r6 = r6 + r7
                r7 = r1
                r1 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.c.b.a.$$e(int, short, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            a = 0;
            b = 1;
            e = new char[]{31689, 31616, 31641, 31665, 31668, 31646, 31646, 31616, 31675, 31699, 31670, 31640, 31645, 31618, 31618, 31643, 31672, 31699, 31666, 31643, 31616, 31642, 31637, 31635, 31665, 31699, 31670, 31641, 31617, 31620, 31644, 31643, 31676, 31699, 31671, 31617, 31674, 31670, 31644, 31638, 31634, 31636, 31641, 31643, 31646, 31620, 31618, 31630, 31503, 31495, 31493, 31498, 31495, 31506, 31537, 31530, 31498, 31490, 31493, 31498, 31495, 31490, 31521, 31522, 31519, 31493, 31497, 31492, 31490, 31488, 31683, 31638, 31644, 31658, 31656, 31616, 31646, 31642, 31638, 31634, 31642, 31646, 31644, 31646, 31659, 31659, 31642, 31642, 31652, 31536, 31528, 31526, 31522, 31550, 31546, 31522, 31526, 31524, 31526, 31539, 31539, 31522, 31522, 31520, 31551, 31521, 31523, 31528, 31524, 31550, 31553, 31552, 31521, 31526, 31529, 31524, 31521, 31529, 31561, 31559, 31526, 31557, 31683, 31641, 31638, 31636, 31645, 31681, 31642, 31648, 31673, 31640, 31639, 31633, 31636, 31639, 31646, 31643, 31635, 31636, 31672, 31672, 31639, 31643, 31644, 31677, 31649, 31646, 31643, 31643, 31676, 31673, 31643, 31644, 31674, 31626, 31491, 31521, 31548, 31511, 31510, 31518, 31489, 31514, 31511, 31508, 31514, 31515, 31720};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.d = function0;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] a(android.content.Context r29, int r30, int r31, int r32) {
            /*
                Method dump skipped, instruction units count: 1363
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.c.b.a.a(android.content.Context, int, int, int):java.lang.Object[]");
        }

        @Nullable
        private Object b(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            a = (b + 85) % 128;
            Object objInvokeSuspend = create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            b = (a + 109) % 128;
            return objInvokeSuspend;
        }

        private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            int length;
            char[] cArr;
            String str2 = str;
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            s sVar = new s();
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = 2;
            int i4 = iArr[2];
            int i5 = iArr[3];
            char[] cArr2 = e;
            Class cls = Integer.TYPE;
            if (cArr2 != null) {
                int i10 = $11 + 103;
                $10 = i10 % 128;
                if (i10 % 2 != 0) {
                    length = cArr2.length;
                    cArr = new char[length];
                } else {
                    length = cArr2.length;
                    cArr = new char[length];
                }
                int i11 = 0;
                while (i11 < length) {
                    $10 = ($11 + 27) % 128;
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i11])};
                        Object objE = e.e(150973853);
                        if (objE == null) {
                            byte b2 = (byte) 3;
                            byte b3 = (byte) (b2 - 4);
                            objE = e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1935, 19 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (ViewConfiguration.getLongPressTimeout() >> 16), -1365535612, false, $$e(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                        }
                        cArr[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i11++;
                        bArr = bArr;
                        length = length;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr2 = cArr;
            }
            byte[] bArr2 = bArr;
            char[] cArr3 = new char[i2];
            System.arraycopy(cArr2, i, cArr3, 0, i2);
            if (bArr2 != null) {
                char[] cArr4 = new char[i2];
                sVar.e = 0;
                $11 = ($10 + 85) % 128;
                char c = 0;
                while (true) {
                    int i12 = sVar.e;
                    if (i12 >= i2) {
                        break;
                    }
                    int i13 = $11 + 125;
                    int i14 = i13 % 128;
                    $10 = i14;
                    if (i13 % 2 == 0 ? bArr2[i12] != 1 : bArr2[i12] != 1) {
                        Object[] objArr3 = {Integer.valueOf(cArr3[i12]), Integer.valueOf(c)};
                        Object objE2 = e.e(511204739);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = (byte) (b4 - 1);
                            objE2 = e.a((ViewConfiguration.getDoubleTapTimeout() >> 16) + 1621, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 17, (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), -1206098790, false, $$e(b4, b5, (byte) (b5 + 1)), new Class[]{cls, cls});
                        }
                        cArr4[i12] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        $11 = (i14 + 59) % 128;
                        char c2 = cArr3[i12];
                        Object[] objArr4 = new Object[i3];
                        objArr4[1] = Integer.valueOf(c);
                        objArr4[0] = Integer.valueOf(c2);
                        Object objE3 = e.e(-755456832);
                        if (objE3 == null) {
                            byte b10 = (byte) 1;
                            byte b11 = (byte) (-b10);
                            objE3 = e.a(1659 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), View.resolveSize(0, 0) + 19, (char) View.MeasureSpec.getMode(0), 1956421081, false, $$e(b10, b11, (byte) (b11 + 1)), new Class[]{cls, cls});
                        }
                        cArr4[i12] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    }
                    c = cArr4[sVar.e];
                    Object[] objArr5 = {sVar, sVar};
                    Object objE4 = e.e(-258857249);
                    if (objE4 == null) {
                        objE4 = e.a(View.resolveSize(0, 0) + 421, View.MeasureSpec.getSize(0) + 55, (char) ((Process.getThreadPriority(0) + 20) >> 6), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    i3 = 2;
                }
                cArr3 = cArr4;
            }
            if (i5 > 0) {
                char[] cArr5 = new char[i2];
                System.arraycopy(cArr3, 0, cArr5, 0, i2);
                int i15 = i2 - i5;
                System.arraycopy(cArr5, 0, cArr3, i15, i5);
                System.arraycopy(cArr5, i5, cArr3, 0, i15);
                $10 = ($11 + 71) % 128;
            }
            if (z) {
                $11 = ($10 + 61) % 128;
                char[] cArr6 = new char[i2];
                sVar.e = 0;
                while (true) {
                    int i16 = sVar.e;
                    if (i16 >= i2) {
                        break;
                    }
                    cArr6[i16] = cArr3[(i2 - i16) - 1];
                    sVar.e = i16 + 1;
                }
                cArr3 = cArr6;
            }
            if (i4 > 0) {
                sVar.e = 0;
                while (true) {
                    int i17 = sVar.e;
                    if (i17 >= i2) {
                        break;
                    }
                    cArr3[i17] = (char) (cArr3[i17] - iArr[2]);
                    sVar.e = i17 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0027  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void g(int r6, short r7, short r8, java.lang.Object[] r9) {
            /*
                int r8 = 100 - r8
                int r7 = r7 * 2
                int r0 = 1 - r7
                byte[] r1 = com.assaabloy.mobilekeys.api.analytics.c.c.b.a.$$a
                int r6 = r6 * 4
                int r6 = r6 + 4
                byte[] r0 = new byte[r0]
                r2 = 0
                int r7 = 0 - r7
                if (r1 != 0) goto L17
                r3 = r8
                r4 = r2
                r8 = r6
                goto L2c
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r8
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L27
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L27:
                r3 = r1[r6]
                r5 = r8
                r8 = r6
                r6 = r5
            L2c:
                int r3 = -r3
                int r6 = r6 + r3
                int r8 = r8 + 1
                r3 = r8
                r8 = r6
                r6 = r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.c.b.a.g(int, short, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{11, -103, 88, 68};
            $$b = 12;
        }

        static void init$1() {
            $$c = new byte[]{10, -106, 126, 55};
            $$d = 98;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.d, continuation);
            a = (b + 123) % 128;
            return aVar;
        }

        public final /* synthetic */ Object invoke(Object obj, Object obj2) {
            int i = b + 15;
            a = i % 128;
            int i2 = i % 2;
            Object objB = b((p0) obj, (Continuation) obj2);
            if (i2 != 0) {
                int i3 = 80 / 0;
            }
            return objB;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int i = b + 59;
            a = i % 128;
            if (i % 2 != 0) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure(obj);
                this.d.invoke();
                Unit unit = Unit.INSTANCE;
                throw null;
            }
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            this.d.invoke();
            Unit unit2 = Unit.INSTANCE;
            b = (a + 41) % 128;
            return unit2;
        }
    }

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.analytics.c.c.b$b, reason: collision with other inner class name */
    public static final class C0081b extends AbstractCoroutineContextElement implements m0 {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final byte[] $$d = null;
        private static final int $$e = 0;
        private static final int $$f = 0;
        private static int $10;
        private static int $11;
        private static char b;
        private static int c;
        private static char[] d;
        private static int e;
        private /* synthetic */ b a;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$g(int r6, short r7, byte r8) {
            /*
                int r8 = r8 * 3
                int r0 = 1 - r8
                byte[] r1 = com.assaabloy.mobilekeys.api.analytics.c.c.b.C0081b.$$c
                int r7 = r7 + 4
                int r6 = 70 - r6
                byte[] r0 = new byte[r0]
                r2 = 0
                int r8 = 0 - r8
                if (r1 != 0) goto L15
                r3 = r1
                r4 = r2
                r1 = r7
                goto L2d
            L15:
                r3 = r2
            L16:
                int r7 = r7 + 1
                byte r4 = (byte) r6
                r0[r3] = r4
                if (r3 != r8) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L23:
                r4 = r1[r7]
                int r3 = r3 + 1
                r5 = r7
                r7 = r6
                r6 = r4
                r4 = r3
                r3 = r1
                r1 = r5
            L2d:
                int r6 = r6 + r7
                r7 = r1
                r1 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.c.b.C0081b.$$g(int, short, byte):java.lang.String");
        }

        static {
            init$2();
            $10 = 0;
            $11 = 1;
            init$1();
            init$0();
            e = 0;
            c = 1;
            d = new char[]{62970, 62967, 62987, 62968, 62933, 62924, 62935, 62964, 62966, 62947, 62971, 62899, 62963, 62989, 62965, 62948, 62984, 62985, 62954, 62973, 62909, 62960, 62961, 62882, 62945, 62986, 62972, 62962, 62974, 62908, 62975, 62928, 62944, 62955, 62950, 62951};
            b = (char) 49167;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0081b(m0.b bVar, b bVar2) {
            super(bVar);
            this.a = bVar2;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] a(int r29, int r30) {
            /*
                Method dump skipped, instruction units count: 1367
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.c.b.C0081b.a(int, int):java.lang.Object[]");
        }

        /* JADX WARN: Code duplicated, block: B:10:0x002c  */
        /* JADX WARN: Code duplicated, block: B:8:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002c -> B:11:0x0033). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002c
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void f(short r6, int r7, byte r8, java.lang.Object[] r9) {
            /*
                int r8 = r8 * 3
                int r8 = r8 + 99
                int r7 = r7 * 4
                int r0 = 44 - r7
                int r6 = r6 * 2
                int r6 = 3 - r6
                byte[] r1 = com.assaabloy.mobilekeys.api.analytics.c.c.b.C0081b.$$d
                byte[] r0 = new byte[r0]
                int r7 = 43 - r7
                r2 = 0
                if (r1 != 0) goto L1a
                r3 = r1
                r4 = r2
                r1 = r8
                r8 = r6
                goto L33
            L1a:
                r3 = r2
            L1b:
                byte r4 = (byte) r8
                r0[r3] = r4
                int r6 = r6 + 1
                int r4 = r3 + 1
                if (r3 != r7) goto L2c
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L2c:
                r3 = r1[r6]
                r5 = r8
                r8 = r6
                r6 = r3
                r3 = r1
                r1 = r5
            L33:
                int r6 = -r6
                int r1 = r1 + r6
                int r6 = r1 + (-6)
                r1 = r8
                r8 = r6
                r6 = r1
                r1 = r3
                r3 = r4
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.c.b.C0081b.f(short, int, byte, java.lang.Object[]):void");
        }

        private static void g(byte b2, int i, String str, Object[] objArr) throws Throwable {
            int i2;
            char c2;
            $11 = ($10 + 81) % 128;
            char[] charArray = str != null ? str.toCharArray() : str;
            f fVar = new f();
            char[] cArr = d;
            Class cls = Integer.TYPE;
            int i3 = -725354824;
            int i4 = 0;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i5 = 0;
                while (i5 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                        Object objE = e.e(i3);
                        if (objE == null) {
                            byte b3 = (byte) i4;
                            byte b4 = (byte) (b3 - 1);
                            objE = e.a(2118 - Drawable.resolveOpacity(i4, i4), 20 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (15338 - (TypedValue.complexToFloat(i4) > 0.0f ? 1 : (TypedValue.complexToFloat(i4) == 0.0f ? 0 : -1))), 1923600289, false, $$g(b3, b4, (byte) (b4 + 1)), new Class[]{cls});
                        }
                        cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i5++;
                        i3 = i3;
                        i4 = 0;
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
            int i10 = i3;
            Object[] objArr3 = {Integer.valueOf(b)};
            Object objE2 = e.e(i10);
            if (objE2 == null) {
                byte b5 = (byte) 0;
                byte b10 = (byte) (b5 - 1);
                objE2 = e.a(2118 - View.getDefaultSize(0, 0), (Process.myTid() >> 22) + 20, (char) (15338 - View.MeasureSpec.makeMeasureSpec(0, 0)), 1923600289, false, $$g(b5, b10, (byte) (b10 + 1)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i2 = i - 1;
                cArr3[i2] = (char) (charArray[i2] - b2);
            } else {
                i2 = i;
            }
            char c3 = 1;
            if (i2 > 1) {
                $10 = ($11 + 29) % 128;
                fVar.a = 0;
                while (true) {
                    int i11 = fVar.a;
                    if (i11 >= i2) {
                        break;
                    }
                    char c4 = charArray[i11];
                    fVar.c = c4;
                    char c5 = charArray[i11 + 1];
                    fVar.d = c5;
                    if (c4 == c5) {
                        cArr3[i11] = (char) (c4 - b2);
                        cArr3[i11 + 1] = (char) (c5 - b2);
                        c2 = c3;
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
                        objArr4[c3] = fVar;
                        c2 = c3;
                        objArr4[0] = fVar;
                        Object objE3 = e.e(1841057700);
                        if (objE3 == null) {
                            int iMakeMeasureSpec = 2386 - View.MeasureSpec.makeMeasureSpec(0, 0);
                            int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 17;
                            char cResolveOpacity = (char) (4679 - Drawable.resolveOpacity(0, 0));
                            Class cls2 = Integer.TYPE;
                            objE3 = e.a(iMakeMeasureSpec, maximumDrawingCacheSize, cResolveOpacity, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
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
                            objArr5[c2] = fVar;
                            objArr5[0] = fVar;
                            Object objE4 = e.e(484423241);
                            if (objE4 == null) {
                                int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 1199;
                                int iArgb = 18 - Color.argb(0, 0, 0, 0);
                                char cResolveSize = (char) View.resolveSize(0, 0);
                                byte b11 = (byte) ($$f & 3);
                                byte b12 = (byte) (-b11);
                                String str$$g = $$g(b11, b12, (byte) (b12 + 1));
                                Class cls3 = Integer.TYPE;
                                objE4 = e.a(longPressTimeout, iArgb, cResolveSize, -1162113200, false, str$$g, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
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
                    c3 = c2;
                }
            }
            for (int i24 = 0; i24 < i; i24++) {
                $11 = ($10 + 31) % 128;
                cArr3[i24] = (char) (cArr3[i24] ^ 13722);
            }
            objArr[0] = new String(cArr3);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void h(byte r5, int r6, int r7, java.lang.Object[] r8) {
            /*
                int r6 = r6 * 3
                int r0 = r6 + 1
                int r5 = r5 * 3
                int r5 = 99 - r5
                byte[] r1 = com.assaabloy.mobilekeys.api.analytics.c.c.b.C0081b.$$a
                int r7 = r7 * 4
                int r7 = 4 - r7
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L16
                r4 = r6
                r3 = r2
                goto L28
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r5
                r0[r3] = r4
                if (r3 != r6) goto L24
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                r8[r2] = r5
                return
            L24:
                int r3 = r3 + 1
                r4 = r1[r7]
            L28:
                int r5 = r5 + r4
                int r7 = r7 + 1
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.c.b.C0081b.h(byte, int, int, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{87, -73, -5, -25};
            $$b = 192;
        }

        static void init$1() {
            $$d = new byte[]{60, -2, 33, -93, -18, -4, 57, -57, -24, -6, 12, -6, -7, -16, -9, -16, 69, -69, -8, 7, -13, -9, 1, -12, 0, SeosApduFactory.INS_FS_OPS, 0, 63, -57, -21, 1, 53, -57, SeosApduFactory.INS_REMOVE, 7, -17, SeosApduFactory.INS_REMOVE, -1, 5, 0, -22, 63, -59, 47, -59, 47, -58};
            $$e = 169;
        }

        static void init$2() {
            $$c = new byte[]{82, -4, 11, 56};
            $$f = 93;
        }

        public final void handleException(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th2) throws Throwable {
            e = (c + 91) % 128;
            byte b2 = $$d[24];
            byte b3 = b2;
            Object[] objArr = new Object[1];
            f(b2, b3, b3, objArr);
            try {
                Object[] objArr2 = {Class.forName((String) objArr[0])};
                Object objE = e.e(1650727570);
                if (objE == null) {
                    objE = e.a(KeyEvent.normalizeMetaState(0) + 704, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 42, (char) (4770 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), -1006623861, false, "b", new Class[]{Class.class});
                }
                Log4KeysLogger log4KeysLogger = (Log4KeysLogger) ((Method) objE).invoke(null, objArr2);
                Object[] objArr3 = new Object[1];
                g((byte) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 126), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 26, "\u0014\u001b\u0019\u001b#\u001e\u0001\u0012\t\u0006\t\u001c\u0019\u0007 \u0006\u001d\u0006\t \u0014\t\u000b!\u0002\u0018㙲", objArr3);
                log4KeysLogger.error(((String) objArr3[0]).intern(), th2);
                int i = c + 71;
                e = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            } catch (Throwable th3) {
                Throwable cause = th3.getCause();
                if (cause == null) {
                    throw th3;
                }
                throw cause;
            }
        }
    }

    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static char[] c;
        private static boolean g;
        private static boolean h;
        private static int i;
        private static int j;
        private int b;
        private /* synthetic */ Function1<Continuation<? super Unit>, Object> d;
        private /* synthetic */ int e;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r5, int r6, byte r7) {
            /*
                int r7 = r7 * 4
                int r7 = 3 - r7
                int r6 = r6 * 2
                int r0 = r6 + 1
                int r5 = r5 * 3
                int r5 = r5 + 103
                byte[] r1 = com.assaabloy.mobilekeys.api.analytics.c.c.b.c.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L16
                r3 = r6
                r4 = r2
                goto L28
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r5
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r6) goto L24
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                return r5
            L24:
                int r7 = r7 + 1
                r3 = r1[r7]
            L28:
                int r3 = -r3
                int r5 = r5 + r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.c.b.c.$$c(byte, int, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            i = 0;
            j = 1;
            c = new char[]{10264, 10266, 10247, 10459, 10255, 10244, 10460, 10249, 10270, 10248, 10254, 10246, 10265, 10269, 10242, 10245, 10253, 10240, 10252, 10243};
            a = 359803131;
            h = true;
            g = true;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i2, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.e = i2;
            this.d = function1;
        }

        @Nullable
        private Object a(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) throws Throwable {
            j = (i + 93) % 128;
            Object objInvokeSuspend = create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            int i2 = i + 27;
            j = i2 % 128;
            if (i2 % 2 != 0) {
                return objInvokeSuspend;
            }
            throw null;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0019  */
        private static void f(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
            long j2;
            int i3;
            char[] cArr;
            String str3 = str2;
            int i4 = $10 + 13;
            $11 = i4 % 128;
            int i5 = 2;
            Object bytes = str3;
            if (i4 % 2 == 0) {
                int i10 = 84 / 0;
                if (str3 != null) {
                    bytes = str3;
                    bytes = str3.getBytes("ISO-8859-1");
                }
            } else if (str3 != null) {
                bytes = str3;
                bytes = str3.getBytes("ISO-8859-1");
            }
            bytes = str3;
            byte[] bArr = (byte[]) bytes;
            char[] charArray = str != null ? str.toCharArray() : str;
            i iVar = new i();
            char[] cArr2 = c;
            Class cls = Integer.TYPE;
            char c2 = '0';
            if (cArr2 != null) {
                $10 = ($11 + 25) % 128;
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                int i11 = 0;
                j2 = 0;
                while (i11 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i11])};
                        Object objE = e.e(-1324525669);
                        if (objE == null) {
                            objE = e.a((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 281, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c2) + 47, (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c2, 0, 0) + 1), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr3[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i11++;
                        i5 = i5;
                        c2 = '0';
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr2 = cArr3;
            } else {
                j2 = 0;
            }
            int i12 = i5;
            Object[] objArr3 = {Integer.valueOf(a)};
            Object objE2 = e.e(-1931699853);
            if (objE2 == null) {
                byte b = (byte) 0;
                byte b2 = b;
                objE2 = e.a(MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1679, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 20, (char) ((Process.getElapsedCpuTime() > j2 ? 1 : (Process.getElapsedCpuTime() == j2 ? 0 : -1)) + 8383), 716742762, false, $$c(b, b2, b2), new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
            if (g) {
                int i13 = $11 + 65;
                $10 = i13 % 128;
                if (i13 % 2 != 0) {
                    int length2 = bArr.length;
                    iVar.d = length2;
                    cArr = new char[length2];
                    iVar.a = 1;
                } else {
                    int length3 = bArr.length;
                    iVar.d = length3;
                    cArr = new char[length3];
                    iVar.a = 0;
                }
                while (true) {
                    int i14 = iVar.a;
                    int i15 = iVar.d;
                    if (i14 >= i15) {
                        objArr[0] = new String(cArr);
                        return;
                    }
                    int i16 = $10 + 7;
                    $11 = i16 % 128;
                    if (i16 % 2 == 0) {
                        cArr[i14] = (char) (cArr2[bArr[(i15 % 1) / i14] >>> i2] << iIntValue);
                        Object[] objArr4 = new Object[i12];
                        objArr4[1] = iVar;
                        objArr4[0] = iVar;
                        Object objE3 = e.e(451187971);
                        if (objE3 == null) {
                            objE3 = e.a((ViewConfiguration.getDoubleTapTimeout() >> 16) + 236, 46 - View.resolveSize(0, 0), (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE3).invoke(null, objArr4);
                    } else {
                        cArr[i14] = (char) (cArr2[bArr[(i15 - 1) - i14] + i2] - iIntValue);
                        Object[] objArr5 = {iVar, iVar};
                        Object objE4 = e.e(451187971);
                        if (objE4 == null) {
                            objE4 = e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 235, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 47, (char) (Color.green(0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE4).invoke(null, objArr5);
                    }
                    i12 = 2;
                }
            } else if (h) {
                $11 = ($10 + 123) % 128;
                int length4 = charArray.length;
                iVar.d = length4;
                char[] cArr4 = new char[length4];
                iVar.a = 0;
                while (true) {
                    int i17 = iVar.a;
                    int i18 = iVar.d;
                    if (i17 >= i18) {
                        objArr[0] = new String(cArr4);
                        return;
                    }
                    cArr4[i17] = (char) (cArr2[charArray[(i18 - 1) - i17] - i2] - iIntValue);
                    Object[] objArr6 = {iVar, iVar};
                    Object objE5 = e.e(451187971);
                    if (objE5 == null) {
                        objE5 = e.a(236 - Color.green(0), 46 - Color.alpha(0), (char) (41136 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                }
            } else {
                int length5 = iArr.length;
                iVar.d = length5;
                char[] cArr5 = new char[length5];
                iVar.a = 0;
                while (true) {
                    int i19 = iVar.a;
                    int i20 = iVar.d;
                    if (i19 >= i20) {
                        String str4 = new String(cArr5);
                        $11 = ($10 + 117) % 128;
                        objArr[0] = str4;
                        return;
                    }
                    int i21 = $10 + 61;
                    $11 = i21 % 128;
                    if (i21 % 2 == 0) {
                        cArr5[i19] = (char) (cArr2[iArr[(i20 % 1) << i19] * i2] * iIntValue);
                        i3 = i19 % 0;
                    } else {
                        cArr5[i19] = (char) (cArr2[iArr[(i20 - 1) - i19] - i2] - iIntValue);
                        i3 = i19 + 1;
                    }
                    iVar.a = i3;
                }
            }
        }

        static void init$0() {
            $$a = new byte[]{93, 52, 28, 114};
            $$b = 17;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.e, this.d, continuation);
            j = (i + 53) % 128;
            return cVar;
        }

        public final /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
            j = (i + 103) % 128;
            Object objA = a((p0) obj, (Continuation) obj2);
            i = (j + 87) % 128;
            return objA;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0059 A[PHI: r0
  0x0059: PHI (r0v4 java.lang.Object) = (r0v3 java.lang.Object), (r0v8 java.lang.Object) binds: [B:10:0x0024, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:19:0x0067 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:22:0x0072  */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
        
            if (r4 == 2) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        
            kotlin.ResultKt.throwOnFailure(r7);
            com.assaabloy.mobilekeys.api.analytics.c.c.b.c.j = (com.assaabloy.mobilekeys.api.analytics.c.c.b.c.i + 83) % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
        
            r0 = new java.lang.Object[1];
            f(null, 127 - (android.view.ViewConfiguration.getDoubleTapTimeout() >> 16), null, "\u0089\u0090\u008f\u0085\u008b\u0086\u0088\u0086\u0081\u0084\u0094\u0085\u008f\u0093\u0084\u0087\u0089\u0092\u0086\u0091\u0090\u008f\u0087\u0084\u0089\u0088\u0086\u008e\u0089\u008d\u0084\u0087\u0089\u008c\u008b\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0083\u0083\u0082\u0081", r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
        
            throw new java.lang.IllegalStateException(((java.lang.String) r0[0]).intern());
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
        
            if (r4 == 2) goto L13;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                int r0 = com.assaabloy.mobilekeys.api.analytics.c.c.b.c.j
                int r0 = r0 + 93
                int r1 = r0 % 128
                com.assaabloy.mobilekeys.api.analytics.c.c.b.c.i = r1
                r1 = 2
                int r0 = r0 % r1
                r2 = 0
                r3 = 1
                if (r0 == 0) goto L1e
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r6.b
                r5 = 34
                int r5 = r5 / r2
                if (r4 == 0) goto L59
                if (r4 == r3) goto L55
                if (r4 != r1) goto L36
                goto L2a
            L1e:
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r6.b
                if (r4 == 0) goto L59
                if (r4 == r3) goto L55
                if (r4 != r1) goto L36
            L2a:
                kotlin.ResultKt.throwOnFailure(r7)
                int r6 = com.assaabloy.mobilekeys.api.analytics.c.c.b.c.i
                int r6 = r6 + 83
                int r6 = r6 % 128
                com.assaabloy.mobilekeys.api.analytics.c.c.b.c.j = r6
                goto L7b
            L36:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                int r7 = android.view.ViewConfiguration.getDoubleTapTimeout()
                int r7 = r7 >> 16
                int r7 = 127 - r7
                java.lang.Object[] r0 = new java.lang.Object[r3]
                r1 = 0
                java.lang.String r3 = "\u0089\u0090\u008f\u0085\u008b\u0086\u0088\u0086\u0081\u0084\u0094\u0085\u008f\u0093\u0084\u0087\u0089\u0092\u0086\u0091\u0090\u008f\u0087\u0084\u0089\u0088\u0086\u008e\u0089\u008d\u0084\u0087\u0089\u008c\u008b\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0083\u0083\u0082\u0081"
                f(r1, r7, r1, r3, r0)
                r7 = r0[r2]
                java.lang.String r7 = (java.lang.String) r7
                java.lang.String r7 = r7.intern()
                r6.<init>(r7)
                throw r6
            L55:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L68
            L59:
                kotlin.ResultKt.throwOnFailure(r7)
                int r7 = r6.e
                long r4 = (long) r7
                r6.b = r3
                java.lang.Object r7 = kotlinx.coroutines.z0.b(r4, r6)
                if (r7 != r0) goto L68
                return r0
            L68:
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r7 = r6.d
                r6.b = r1
                java.lang.Object r6 = r7.invoke(r6)
                if (r6 != r0) goto L7b
                int r6 = com.assaabloy.mobilekeys.api.analytics.c.c.b.c.i
                int r6 = r6 + 5
                int r6 = r6 % 128
                com.assaabloy.mobilekeys.api.analytics.c.c.b.c.j = r6
                return r0
            L7b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.c.b.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static long b;
        private static int c;
        private static int d;
        private /* synthetic */ Function1<Continuation<? super Unit>, Object> a;
        private int e;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, short r7, short r8) {
            /*
                int r8 = r8 + 107
                byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.c.b.d.$$a
                int r6 = r6 * 2
                int r6 = r6 + 4
                int r7 = r7 * 4
                int r7 = r7 + 1
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L16
                r8 = r6
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2c
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r8
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r7) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                r4 = r0[r6]
                r5 = r8
                r8 = r6
                r6 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L2c:
                int r6 = -r6
                int r6 = r6 + r0
                int r8 = r8 + 1
                r0 = r8
                r8 = r6
                r6 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.c.b.d.$$c(short, short, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            c = 0;
            d = 1;
            b = 6719233501122139601L;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.a = function1;
        }

        @Nullable
        private Object b(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) throws Throwable {
            int i = d + 111;
            c = i % 128;
            int i2 = i % 2;
            Object objInvokeSuspend = create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            if (i2 != 0) {
                int i3 = 94 / 0;
            }
            return objInvokeSuspend;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0016  */
        /* JADX WARN: Code duplicated, block: B:9:0x0023  */
        private static void f(String str, int i, Object[] objArr) throws Throwable {
            Object charArray;
            int i2 = $11 + 41;
            $10 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 / 0;
                if (str != null) {
                    charArray = str.toCharArray();
                    $11 = ($10 + 9) % 128;
                } else {
                    charArray = str;
                }
            } else if (str != null) {
                charArray = str.toCharArray();
                $11 = ($10 + 9) % 128;
            } else {
                charArray = str;
            }
            q qVar = new q();
            char[] cArrA = q.a(b ^ (-8505602535158831873L), (char[]) charArray, i);
            qVar.b = 4;
            while (true) {
                int i4 = qVar.b;
                if (i4 >= cArrA.length) {
                    objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                    return;
                }
                int i5 = i4 - 4;
                qVar.e = i5;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(b)};
                    Object objE = e.e(-783806121);
                    if (objE == null) {
                        int iResolveSize = View.resolveSize(0, 0) + 1982;
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 19;
                        char cGreen = (char) Color.green(0);
                        byte b2 = $$a[3];
                        byte b3 = (byte) (b2 - 1);
                        String str$$c = $$c(b3, b3, b2);
                        Class cls = Long.TYPE;
                        objE = e.a(iResolveSize, iNormalizeMetaState, cGreen, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                    }
                    cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = e.e(-113631497);
                    if (objE2 == null) {
                        int fadingEdgeLength = 2079 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                        int i10 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 19;
                        char c2 = (char) (56879 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                        byte b4 = (byte) ($$a[3] - 1);
                        byte b5 = b4;
                        objE2 = e.a(fadingEdgeLength, i10, c2, 1600006126, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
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

        static void init$0() {
            $$a = new byte[]{52, 17, -59, 1};
            $$b = 189;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.a, continuation);
            int i = c + 65;
            d = i % 128;
            if (i % 2 == 0) {
                int i2 = 20 / 0;
            }
            return dVar;
        }

        public final /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
            int i = d + 75;
            c = i % 128;
            p0 p0Var = (p0) obj;
            Continuation<? super Unit> continuation = (Continuation) obj2;
            if (i % 2 == 0) {
                return b(p0Var, continuation);
            }
            b(p0Var, continuation);
            throw null;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            int i = c + 31;
            d = i % 128;
            if (i % 2 == 0) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                throw null;
            }
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.e;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.a;
                this.e = 1;
                if (function1.invoke(this) == coroutine_suspended) {
                    int i3 = c + 1;
                    d = i3 % 128;
                    if (i3 % 2 != 0) {
                        return coroutine_suspended;
                    }
                    throw null;
                }
            } else {
                if (i2 != 1) {
                    Object[] objArr = new Object[1];
                    f("맠릃ᆨ檣⃧ꣁ\u0893㬧絸핵\u2fe8捅シ騋\ue33a➮\uf7bd応롲\udab2ꬠ撋緊鴫渗⡓\u3102倥▗\uedf0\uf651ᒋ\ud887늺쮒쾒鰀百胦舙台㭡䐤䕊ᚢ샖ᥪ秩쩡薟\udeb2", Color.green(0), objArr);
                    throw new IllegalStateException(((String) objArr[0]).intern());
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r5, int r6, short r7) {
        /*
            int r7 = r7 + 4
            int r6 = 101 - r6
            byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.c.b.$$c
            int r5 = r5 * 3
            int r1 = r5 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r5
            r6 = r7
            r4 = r2
            goto L28
        L13:
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r6 = r6 + 1
            int r4 = r3 + 1
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L26:
            r3 = r0[r6]
        L28:
            int r3 = -r3
            int r7 = r7 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.c.b.$$e(short, int, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        l = 0;
        m = 1;
        j = 624435355;
        g = 1280141314;
        f = -580369339;
        i = new byte[]{-59, -77, 92, -66, 73, -80, 99, 90, -11, 73, 70, -66, 73, -80, 67, 122, -123, -76, -75, -78, SeosApduFactory.INS_AMR, -71, 66, -56, 88, -87, 116, -118, -82, 87, SeosApduFactory.INS_SELECT_AID, 66, -81, -85, -84, -83, 81, 126, -100, 94, -81, -40, -24, 25, -60, 58, 30, -25, 20, -14, 31, 27, 28, 29, -31, -50, -14, 32, 28, -93, 91, -25, -24, 16, -25, 30, SeosApduFactory.INS_REMOVE, -44, 43, 26, 27, 28, -17, 23, -20, -5, 23, 29, -18, 29, -62, 109, -40, 85, 101, -106, -99, 102, -100, 110, -113, 97, -99, -85, 85, 101, 99, -100, -95, 39, -105, 103, -103, -90, 80, 115, -109, -86, -13, 112, -125, -120, 115, -119, 123, -102, 116, -120, -65, 54, 116, -1};
    }

    public /* synthetic */ b(byte b) {
        this(g1.b());
    }

    @NotNull
    private p0 b() {
        int i2 = l + 51;
        m = i2 % 128;
        if (i2 % 2 != 0) {
            return this.b;
        }
        throw null;
    }

    @NotNull
    private p0 c() {
        int i2 = m + 73;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            return this.e;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0332  */
    /* JADX WARN: Code duplicated, block: B:35:0x0338  */
    /* JADX WARN: Code duplicated, block: B:54:0x04b7  */
    public static Object[] d(Context context, int i2, int i3, int i4) throws Throwable {
        Object[] objArr;
        boolean zEquals;
        int i5 = m + 7;
        l = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
        int i10 = 4;
        if (context == null) {
            Object[] objArr2 = {new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
            int i11 = ~((-710961364) | i2);
            int i12 = ~i2;
            int i13 = i4 + (-891159600) + ((i11 | (~(721419731 | i12))) * (-406)) + ((~((-704667651) | i12)) * (-406)) + (((~(i2 | (-16752082))) | (~(710961363 | i12))) * 406);
            int i14 = i13 ^ (i13 << 13);
            int i15 = i14 ^ (i14 >>> 17);
            return objArr2;
        }
        try {
            Object[] objArr3 = new Object[1];
            k((byte) (99 - (ViewConfiguration.getTouchSlop() >> 8)), 1859834872 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (-1769294006) - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (short) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), (-46) - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr3);
            Class<?> cls = Class.forName(((String) objArr3[0]).intern());
            Object[] objArr4 = new Object[1];
            k((byte) (125 - View.resolveSize(0, 0)), 1859834878 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (-1769293983) - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (short) View.MeasureSpec.getSize(0), (-16777263) - Color.rgb(0, 0, 0), objArr4);
            Object objInvoke = cls.getMethod(((String) objArr4[0]).intern(), null).invoke(context, null);
            Object[] objArr5 = new Object[1];
            k((byte) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 51), 1859834872 - (ViewConfiguration.getPressedStateDuration() >> 16), (-1769293966) - (ViewConfiguration.getTapTimeout() >> 16), (short) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), (-47) - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr5);
            Class<?> cls2 = Class.forName(((String) objArr5[0]).intern());
            Object[] objArr6 = new Object[1];
            k((byte) (55 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1859834877, (ViewConfiguration.getEdgeSlop() >> 16) - 1769293932, (short) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), (-47) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr6);
            if ((cls2.getField(((String) objArr6[0]).intern()).getInt(objInvoke) & 2) != 0) {
                int i16 = (m + 53) % 128;
                l = i16;
                m = (i16 + 55) % 128;
                objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 1}, null, new int[]{i ^ (i << 5)}};
                int i17 = 401126340 + (((~(24805231 | i2)) | 702908213) * 672);
                int i18 = ~i2;
                int i19 = i4 + i17 + (((~(702908213 | i2)) | (~((-24805232) | i18))) * (-672)) + (((~(i18 | (-702908214))) | 679837712) * 672) + 16;
                int i20 = (i19 << 13) ^ i19;
                int i21 = i20 ^ (i20 >>> 17);
            } else {
                objArr = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                int i22 = ~i2;
                int i23 = (~((-365232434) | i22)) | 4456448 | (~(362481011 | i22));
                int i24 = i4 + (-1943914872) + (((~((-1705027) | i2)) | i23) * 590) + (i23 * (-1180)) + (((~(i22 | 365232433)) | (~((-362481012) | i22))) * 590);
                int i25 = (i24 << 13) ^ i24;
                int i26 = i25 ^ (i25 >>> 17);
            }
            if (((int[]) objArr[1])[0] != i2) {
                l = (m + 35) % 128;
                return objArr;
            }
            try {
                Object objE = e.e(1423865670);
                if (objE == null) {
                    int iIndexOf = 1795 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                    int packedPositionGroup = 20 - ExpandableListView.getPackedPositionGroup(0L);
                    char gidForName = (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                    byte b = (byte) ($$b & 5);
                    byte b2 = (byte) (b - 1);
                    Object[] objArr7 = new Object[1];
                    n(b, b2, b2, objArr7);
                    objE = e.a(iIndexOf, packedPositionGroup, gidForName, -222671265, false, (String) objArr7[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE).invoke(null, null);
                Object objE2 = e.e(-1759989526);
                if (objE2 == null) {
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1796;
                    int i27 = 21 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                    byte b3 = (byte) ($$b & 6);
                    byte b4 = (byte) (b3 - 2);
                    Object[] objArr8 = new Object[1];
                    n(b3, b4, b4, objArr8);
                    objE2 = e.a(iKeyCodeFromString, i27, bitsPerPixel, 830245363, false, (String) objArr8[0], null);
                }
                if (!set.contains(((Field) objE2).get(null))) {
                    l = (m + 7) % 128;
                    Object objE3 = e.e(-1758142484);
                    if (objE3 == null) {
                        int mode = View.MeasureSpec.getMode(0) + 1796;
                        int i28 = 20 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                        char c2 = (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1);
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        Object[] objArr9 = new Object[1];
                        n(b5, b10, b10, objArr9);
                        objE3 = e.a(mode, i28, c2, 827385589, false, (String) objArr9[0], null);
                    }
                    if (set.contains(((Field) objE3).get(null))) {
                        if (Build.VERSION.SDK_INT == 30) {
                            Object[] objArr10 = {new int[]{i2}, new int[]{i2}, null, new int[1]};
                            int iMyUid = Process.myUid();
                            int i29 = i4 + ((((~((-565883032) | iMyUid)) | 673179290) * 398) - 514451450) + (((~((~iMyUid) | (-565883032))) | 673179290) * 398);
                            int i30 = i29 ^ (i29 << 13);
                            int i31 = i30 ^ (i30 >>> 17);
                            ((int[]) objArr10[3])[0] = i31 ^ (i31 << 5);
                            return objArr10;
                        }
                    }
                } else if (Build.VERSION.SDK_INT == 30) {
                    Object[] objArr11 = {new int[]{i2}, new int[]{i2}, null, new int[1]};
                    int iMyUid2 = Process.myUid();
                    int i210 = i4 + ((((~((-565883032) | iMyUid2)) | 673179290) * 398) - 514451450) + (((~((~iMyUid2) | (-565883032))) | 673179290) * 398);
                    int i32 = i210 ^ (i210 << 13);
                    int i33 = i32 ^ (i32 >>> 17);
                    ((int[]) objArr11[3])[0] = i33 ^ (i33 << 5);
                    return objArr11;
                }
                if ((i3 & 32) == 0) {
                    try {
                        if (Build.VERSION.SDK_INT > 33) {
                            Object[] objArr12 = new Object[1];
                            k((byte) ((-80) - Color.blue(0)), TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 1859834822, (-1769293927) - (ViewConfiguration.getFadingEdgeLength() >> 16), (short) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 48, objArr12);
                            try {
                                Object[] objArr13 = {((String) objArr12[0]).intern()};
                                Object objE4 = e.e(773850162);
                                if (objE4 == null) {
                                    int offsetAfter = 2099 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                    int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                                    char c3 = (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 60986);
                                    byte b11 = (byte) ($$b & 5);
                                    byte b12 = (byte) (b11 - 1);
                                    Object[] objArr14 = new Object[1];
                                    n(b11, b12, b12, objArr14);
                                    objE4 = e.a(offsetAfter, iIndexOf2, c3, -2008793813, false, (String) objArr14[0], new Class[]{String.class});
                                }
                                long jLongValue = ((Long) ((Method) objE4).invoke(null, objArr13)).longValue();
                                long j2 = -1080780861;
                                long j3 = -445;
                                long j4 = (j3 * j2) + (j3 * jLongValue);
                                long j5 = 446;
                                long j10 = -1;
                                long j11 = j2 ^ j10;
                                long j12 = jLongValue ^ j10;
                                long j13 = (j11 | j12) ^ j10;
                                long jNextInt = new Random().nextInt();
                                long j14 = j4 + ((j13 | ((j12 | (jNextInt ^ j10)) ^ j10)) * j5) + ((((jNextInt | (j12 | j2)) ^ j10) | ((j11 | jLongValue) ^ j10)) * j5) + (j5 * j13) + ((long) 1989315309);
                                int i34 = (-2005432166) + (((~(1775445001 | i2)) | (-1775478348)) * 104);
                                int i35 = ~i2;
                                int i36 = ((int) (j14 >> 32)) & (i34 + ((~((-1082262538) | i35)) * (-104)) + (((-1082295884) | i2) * 104));
                                int i37 = ~((-1778748012) | i35);
                                if ((i36 | (((int) j14) & (((5248384 | i37 | (~(1778748011 | i2))) * (-338)) + 336727381 + ((i37 | (~(1783996395 | i2))) * 338)))) == 1) {
                                    int i38 = m + 51;
                                    l = i38 % 128;
                                    if (i38 % 2 != 0) {
                                        zEquals = false;
                                    } else {
                                        zEquals = true;
                                    }
                                } else {
                                    zEquals = false;
                                }
                            } catch (Throwable th2) {
                                Throwable cause = th2.getCause();
                                if (cause != null) {
                                    throw cause;
                                }
                                throw th2;
                            }
                        } else {
                            Object[] objArr15 = new Object[1];
                            k((byte) ((-91) - (ViewConfiguration.getTouchSlop() >> 8)), (KeyEvent.getMaxKeyCode() >> 16) + 1859834889, ExpandableListView.getPackedPositionGroup(0L) - 1769293899, (short) View.MeasureSpec.makeMeasureSpec(0, 0), (-46) - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), objArr15);
                            try {
                                Object[] objArr16 = {((String) objArr15[0]).intern()};
                                Object objE5 = e.e(-1308941490);
                                if (objE5 == null) {
                                    int i39 = 977 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                                    int i40 = 19 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                                    char cGreen = (char) (Color.green(0) + 8784);
                                    byte b13 = (byte) ($$b & 6);
                                    byte b14 = (byte) (b13 - 2);
                                    Object[] objArr17 = new Object[1];
                                    n(b13, b14, b14, objArr17);
                                    objE5 = e.a(i39, i40, cGreen, 396302935, false, (String) objArr17[0], new Class[]{String.class});
                                }
                                Object objInvoke2 = ((Method) objE5).invoke(null, objArr16);
                                Object[] objArr18 = new Object[1];
                                k((byte) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 111), 1859834824 - KeyEvent.getDeadChar(0, 0), (ViewConfiguration.getEdgeSlop() >> 16) - 1769293886, (short) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (-47) - (ViewConfiguration.getScrollDefaultDelay() >> 16), objArr18);
                                zEquals = objInvoke2.equals(((String) objArr18[0]).intern());
                            } catch (Throwable th3) {
                                Throwable cause2 = th3.getCause();
                                if (cause2 != null) {
                                    throw cause2;
                                }
                                throw th3;
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (zEquals) {
                        Object[] objArr19 = {new int[]{i2}, new int[]{i2 ^ 10}, null, new int[1]};
                        int iUptimeMillis = (int) SystemClock.uptimeMillis();
                        int i41 = i4 + (-1225321568) + (((~((-141626759) | iUptimeMillis)) | 6293766) * 345) + (((~((-141626759) | (~iUptimeMillis))) | 579792920) * 345) + ((~(iUptimeMillis | (-6293767))) * 345) + 16;
                        int i42 = i41 ^ (i41 << 13);
                        int i43 = i42 ^ (i42 >>> 17);
                        ((int[]) objArr19[3])[0] = i43 ^ (i43 << 5);
                        l = (m + 5) % 128;
                        return objArr19;
                    }
                    i10 = 4;
                }
                Object[] objArr20 = new Object[i10];
                objArr20[0] = new int[]{i2};
                objArr20[1] = new int[]{i2};
                objArr20[3] = new int[1];
                objArr20[2] = null;
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i44 = ~iElapsedRealtime;
                int i45 = i4 + 1001558056 + (((~((-716084747) | i44)) | 11628698) * 519) + (((~(i44 | (-705594881))) | (~(717223578 | iElapsedRealtime))) * (-519)) + (((~(iElapsedRealtime | 11628698)) | 716084746) * 519);
                int i46 = i45 ^ (i45 << 13);
                int i47 = i46 ^ (i46 >>> 17);
                ((int[]) objArr20[3])[0] = i47 ^ (i47 << 5);
                return objArr20;
            } catch (Throwable th4) {
                Throwable cause3 = th4.getCause();
                if (cause3 != null) {
                    throw cause3;
                }
                throw th4;
            }
        } catch (Throwable th5) {
            Throwable cause4 = th5.getCause();
            if (cause4 != null) {
                throw cause4;
            }
            throw th5;
        }
    }

    static void init$0() {
        $$a = new byte[]{29, -127, -46, 6};
        $$b = 235;
    }

    static void init$1() {
        $$c = new byte[]{33, 94, 36, -36};
        $$d = 40;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x01c7 A[PHI: r3
  0x01c7: PHI (r3v11 int) = (r3v10 int), (r3v39 int) binds: [B:44:0x01c5, B:41:0x01b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x01ca A[PHI: r3
  0x01ca: PHI (r3v36 int) = (r3v10 int), (r3v39 int) binds: [B:44:0x01c5, B:41:0x01b5] A[DONT_GENERATE, DONT_INLINE]] */
    private static void k(byte b, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        boolean z;
        int i5;
        long j2;
        int i10;
        int i11;
        int i12;
        int i13;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i14 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(g)};
            int i15 = 0;
            Object objE = e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b2 = (byte) 0;
                byte b3 = (byte) (b2 + 1);
                objE = e.a(1141 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), ExpandableListView.getPackedPositionChild(0L) + 20, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), -1683136635, false, $$e(b2, b3, (byte) (-b3)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $11 = ($10 + 75) % 128;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                byte[] bArr = i;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    j2 = -4629929882874451924L;
                    $11 = ($10 + 37) % 128;
                    int i16 = 0;
                    while (i16 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i16])};
                        Object objE2 = e.e(-1408393621);
                        if (objE2 == null) {
                            int doubleTapTimeout = 1348 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                            int i17 = (CdmaCellLocation.convertQuartSecToDecDegrees(i15) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i15) == 0.0d ? 0 : -1)) + 19;
                            char capsMode = (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i15, i15) + 40574);
                            byte b4 = (byte) i15;
                            byte b5 = b4;
                            objE2 = e.a(doubleTapTimeout, i17, capsMode, 174696306, false, $$e(b4, b5, (byte) (b5 - 1)), new Class[]{cls});
                        }
                        bArr2[i16] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i16++;
                        i14 = i14;
                        i15 = i15;
                    }
                    bArr = bArr2;
                } else {
                    j2 = -4629929882874451924L;
                }
                i5 = i14;
                int i18 = i15;
                if (bArr != null) {
                    byte[] bArr3 = i;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(j);
                    objArr4[i18] = Integer.valueOf(i3);
                    Object objE3 = e.e(1036609180);
                    if (objE3 == null) {
                        byte b10 = (byte) i18;
                        byte b11 = (byte) (b10 + 1);
                        objE3 = e.a((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1142, ((byte) KeyEvent.getModifierMetaStateMask()) + 20, (char) (TypedValue.complexToFraction(i18, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i18, 0.0f, 0.0f) == 0.0f ? 0 : -1)), -1683136635, false, $$e(b10, b11, (byte) (-b11)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) g) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) o[i3 + ((int) (((long) j) ^ j2))]) ^ j2)) + ((int) (((long) g) ^ j2)));
                }
            } else {
                i5 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i19 = $10 + 71;
                $11 = i19 % 128;
                if (i19 % 2 == 0) {
                    i10 = ((i3 + iIntValue) << 5) - ((int) (((long) j) - j2));
                    if (z) {
                        i11 = i5;
                    } else {
                        i11 = 0;
                    }
                } else {
                    i10 = ((i3 + iIntValue) - 2) + ((int) (((long) j) ^ j2));
                    if (z) {
                        i11 = i5;
                    } else {
                        i11 = 0;
                    }
                }
                lVar.c = i10 + i11;
                int i20 = f;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i20);
                objArr5[i5] = Integer.valueOf(i2);
                objArr5[0] = lVar;
                Object objE4 = e.e(-1850415226);
                if (objE4 == null) {
                    byte b12 = (byte) 0;
                    byte b13 = (byte) (b12 + 3);
                    objE4 = e.a(2158 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), 19 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 9701), 936435359, false, $$e(b12, b13, (byte) (b13 - 4)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = i;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i21 = 0; i21 < length2; i21++) {
                        bArr5[i21] = (byte) (((long) bArr4[i21]) ^ j2);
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
                        int i22 = lVar.c;
                        lVar.c = i22 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i22]) ^ j2)) + s)) ^ b));
                    } else {
                        short[] sArr = o;
                        int i23 = lVar.c;
                        lVar.c = i23 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i23]) ^ j2)) + s)) ^ b));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i12 = lVar.e + 1;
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

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void n(byte r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = 100 - r6
            byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.c.b.$$a
            int r8 = r8 * 4
            int r1 = r8 + 1
            int r7 = r7 * 4
            int r7 = 3 - r7
            byte[] r1 = new byte[r1]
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
            int r4 = r3 + 1
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            r3 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r3
            r3 = r5
        L2d:
            int r7 = -r7
            int r6 = r6 + r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.c.b.n(byte, short, int, java.lang.Object[]):void");
    }

    @Override // com.assaabloy.mobilekeys.api.analytics.c.c.d
    public final void a(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, ResidentOffersDataFactory.EMPTY_STRING);
        kotlinx.coroutines.i.d(b(), (CoroutineContext) null, (r0) null, new a(function0, null), 3, (Object) null);
        int i2 = l + 115;
        m = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.analytics.c.c.d
    public final void e(@NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(function1, ResidentOffersDataFactory.EMPTY_STRING);
        f2 f2Var = this.h;
        if (f2Var != null) {
            int i2 = l + 101;
            m = i2 % 128;
            if (i2 % 2 == 0) {
                if (!f2Var.isActive()) {
                    return;
                }
            } else if (f2Var.isActive()) {
                return;
            }
        }
        this.h = kotlinx.coroutines.i.d(e(), (CoroutineContext) null, (r0) null, new d(function1, null), 3, (Object) null);
        int i3 = m + 95;
        l = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 59 / 0;
        }
    }

    private b(@NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, ResidentOffersDataFactory.EMPTY_STRING);
        C0081b c0081b = new C0081b(m0.e0, this);
        this.a = c0081b;
        this.b = q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)).plus(c0081b));
        this.e = q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)).plus(c0081b));
        this.c = q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)).plus(c0081b));
    }

    @Override // com.assaabloy.mobilekeys.api.analytics.c.c.d
    public final void b(int i2, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        m = (l + 59) % 128;
        Intrinsics.checkNotNullParameter(function1, ResidentOffersDataFactory.EMPTY_STRING);
        f2 f2Var = this.d;
        if (f2Var != null) {
            m = (l + 125) % 128;
            if (f2Var.isActive()) {
                int i3 = m + 7;
                l = i3 % 128;
                if (i3 % 2 == 0) {
                    return;
                }
            }
        }
        this.d = kotlinx.coroutines.i.d(c(), (CoroutineContext) null, (r0) null, new c(i2, function1, null), 3, (Object) null);
    }

    @NotNull
    private p0 e() {
        int i2 = (m + 71) % 128;
        l = i2;
        p0 p0Var = this.c;
        int i3 = i2 + 51;
        m = i3 % 128;
        if (i3 % 2 != 0) {
            return p0Var;
        }
        throw null;
    }

    public b() {
        this((byte) 0);
    }
}
