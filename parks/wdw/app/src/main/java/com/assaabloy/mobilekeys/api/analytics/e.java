package com.assaabloy.mobilekeys.api.analytics;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.ImageFormat;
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
import com.assaabloy.mobilekeys.api.analytics.c.n.d;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import com.e.b.m;
import com.e.b.o;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes13.dex */
public final class e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static char[] a;

    @NotNull
    public static final C0088e c;

    @NotNull
    private static final Map<String, e> d;
    private static long e;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;

    @NotNull
    private final com.assaabloy.mobilekeys.api.analytics.c.d.e b;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.analytics.e$e, reason: collision with other inner class name */
    public static final class C0088e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char b;
        private static int c;
        private static char d;
        private static char e;
        private static int h;

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:8:0x0022  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(short r7, short r8, short r9) {
            /*
                int r8 = r8 * 2
                int r8 = r8 + 4
                byte[] r0 = com.assaabloy.mobilekeys.api.analytics.e.C0088e.$$c
                int r7 = r7 * 3
                int r7 = r7 + 114
                int r9 = r9 * 4
                int r9 = r9 + 1
                byte[] r1 = new byte[r9]
                r2 = 0
                if (r0 != 0) goto L17
                r7 = r8
                r3 = r9
                r4 = r2
                goto L2d
            L17:
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r2
            L1b:
                int r4 = r3 + 1
                byte r5 = (byte) r8
                r1[r3] = r5
                if (r4 != r9) goto L28
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L28:
                r3 = r0[r7]
                r6 = r8
                r8 = r7
                r7 = r6
            L2d:
                int r8 = r8 + 1
                int r3 = -r3
                int r7 = r7 + r3
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r4
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.e.C0088e.$$e(short, short, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            c = 0;
            h = 1;
            d = (char) 19953;
            b = (char) 18806;
            a = (char) 23384;
            e = (char) 59031;
        }

        private C0088e() {
        }

        @JvmStatic
        @NotNull
        public static e a(@NotNull Context context, @NotNull c cVar) {
            h = (c + 81) % 128;
            Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
            e eVar = (e) e.b().get(d.d(cVar));
            byte b2 = 0;
            if (eVar == null) {
                eVar = new e(context, cVar, b2);
                e.b().put(d.d(cVar), eVar);
            }
            int i = c + 29;
            h = i % 128;
            if (i % 2 == 0) {
                int i2 = 70 / 0;
            }
            return eVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r16v10 */
        /* JADX WARN: Type inference failed for: r16v12 */
        /* JADX WARN: Type inference failed for: r16v24 */
        /* JADX WARN: Type inference failed for: r16v25 */
        /* JADX WARN: Type inference failed for: r16v26 */
        /* JADX WARN: Type inference failed for: r16v27 */
        /* JADX WARN: Type inference failed for: r16v28 */
        /* JADX WARN: Type inference failed for: r16v29 */
        /* JADX WARN: Type inference failed for: r16v3 */
        /* JADX WARN: Type inference failed for: r16v30 */
        /* JADX WARN: Type inference failed for: r16v31 */
        /* JADX WARN: Type inference failed for: r16v32 */
        /* JADX WARN: Type inference failed for: r16v4 */
        /* JADX WARN: Type inference failed for: r16v5 */
        /* JADX WARN: Type inference failed for: r16v6 */
        /* JADX WARN: Type inference failed for: r16v7 */
        /* JADX WARN: Type inference failed for: r16v8 */
        /* JADX WARN: Type inference failed for: r16v9 */
        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] e(android.content.Context r32, int r33, int r34, int r35) {
            /*
                Method dump skipped, instruction units count: 1416
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.e.C0088e.e(android.content.Context, int, int, int):java.lang.Object[]");
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0019  */
        /* JADX WARN: Code duplicated, block: B:9:0x001e  */
        private static void f(String str, int i, Object[] objArr) throws Throwable {
            Object charArray;
            int i2 = $10 + 41;
            $11 = i2 % 128;
            int i3 = 2;
            int i4 = 0;
            if (i2 % 2 == 0) {
                int i5 = 28 / 0;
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
            k kVar = new k();
            char[] cArr2 = new char[cArr.length];
            kVar.c = 0;
            char[] cArr3 = new char[2];
            while (true) {
                int i10 = kVar.c;
                if (i10 >= cArr.length) {
                    String str2 = new String(cArr2, 0, i);
                    $10 = ($11 + 97) % 128;
                    objArr[0] = str2;
                    return;
                }
                cArr3[i4] = cArr[i10];
                char c2 = 1;
                cArr3[1] = cArr[i10 + 1];
                int i11 = 58224;
                int i12 = i4;
                while (i12 < 16) {
                    $10 = ($11 + 49) % 128;
                    char c3 = cArr3[c2];
                    char c4 = cArr3[i4];
                    char c5 = c2;
                    int i13 = (c4 + i11) ^ ((c4 << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                    int i14 = c4 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(e);
                        objArr2[i3] = Integer.valueOf(i14);
                        objArr2[c5] = Integer.valueOf(i13);
                        objArr2[i4] = Integer.valueOf(c3);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b2 = (byte) i4;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(2001 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4), 19 - ExpandableListView.getPackedPositionType(0L), (char) (36922 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), -1173732311, false, $$e(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr3[c5] = cCharValue;
                        char c10 = cArr3[i4];
                        int i15 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) d) ^ (-6802317001536085062L))));
                        int i16 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(b);
                        objArr3[i3] = Integer.valueOf(i16);
                        objArr3[c5] = Integer.valueOf(i15);
                        objArr3[i4] = Integer.valueOf(c10);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        if (objE2 == null) {
                            byte b4 = (byte) i4;
                            byte b5 = b4;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForGroup(i4) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i4) == 0L ? 0 : -1)) + 2001, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 18, (char) (36921 - Color.green(i4)), -1173732311, false, $$e(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                        }
                        cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i11 -= 40503;
                        i12++;
                        c2 = c5;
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
                int i17 = i3;
                char c11 = c2;
                int i18 = kVar.c;
                cArr2[i18] = cArr3[0];
                cArr2[i18 + 1] = cArr3[c11];
                i3 = i17;
                Object[] objArr4 = new Object[i3];
                objArr4[c11] = kVar;
                objArr4[0] = kVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Gravity.getAbsoluteGravity(0, 0) + 873, 16 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i4 = 0;
            }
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
        private static void g(byte r7, int r8, int r9, java.lang.Object[] r10) {
            /*
                int r7 = r7 * 3
                int r7 = r7 + 1
                int r9 = r9 + 98
                byte[] r0 = com.assaabloy.mobilekeys.api.analytics.e.C0088e.$$a
                int r8 = r8 + 4
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r0
                r4 = r2
                r0 = r9
                r9 = r8
                goto L2d
            L14:
                r3 = r2
            L15:
                int r8 = r8 + 1
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                if (r4 != r7) goto L26
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                r10[r2] = r7
                return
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
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.e.C0088e.g(byte, int, int, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{88, 57, -60, -3};
            $$b = 179;
        }

        static void init$1() {
            $$c = new byte[]{88, -35, 81, 42};
            $$d = 220;
        }

        public /* synthetic */ C0088e(byte b2) {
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
    private static java.lang.String $$g(int r7, byte r8, int r9) {
        /*
            int r7 = r7 * 2
            int r7 = 3 - r7
            int r9 = r9 * 4
            int r9 = 1 - r9
            byte[] r0 = com.assaabloy.mobilekeys.api.analytics.e.$$c
            int r8 = 111 - r8
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L16
            r8 = r7
            r3 = r0
            r5 = r2
            r0 = r9
            goto L2d
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            int r7 = r7 + 1
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r9) goto L26
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L26:
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L2d:
            int r7 = -r7
            int r7 = r7 + r0
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r3
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.e.$$g(int, byte, int):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        j = 0;
        h = 1;
        i = 0;
        g = 1;
        a();
        e();
        c = new C0088e((byte) 0);
        d = new LinkedHashMap();
        int i2 = j + 25;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private e(Context context, c cVar) throws Throwable {
        int i2;
        int i3;
        Object[] objArr;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4 = new Object[1];
        k(21 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 28800), (-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr4);
        String strIntern = ((String) objArr4[0]).intern();
        Object[] objArr5 = new Object[1];
        k(15 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), 22 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr5);
        String strIntern2 = ((String) objArr5[0]).intern();
        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE == null) {
            int packedPositionGroup = 1105 - ExpandableListView.getPackedPositionGroup(0L);
            int mode = View.MeasureSpec.getMode(0) + 18;
            char cMyTid = (char) ((Process.myTid() >> 22) + 3186);
            byte b = (byte) 0;
            byte b2 = b;
            Object[] objArr6 = new Object[1];
            l(b, b2, (byte) (b2 - 1), objArr6);
            objE = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup, mode, cMyTid, -335408735, false, (String) objArr6[0], null);
        }
        long j2 = ((Field) objE).getLong(null);
        if (j2 == -1 || j2 + 1898 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            i2 = 3;
            i3 = 2;
            Context applicationContext = context != null ? ((context instanceof ContextWrapper) && ((ContextWrapper) context).getBaseContext() == null) ? null : context.getApplicationContext() : context;
            try {
                byte[] bArr = $$d;
                Object[] objArr7 = new Object[1];
                m((byte) 86, (byte) (-bArr[1]), (byte) (-bArr[24]), objArr7);
                Class<?> cls = Class.forName((String) objArr7[0]);
                byte b3 = (byte) 45;
                Object[] objArr8 = new Object[1];
                m(b3, b3, bArr[78], objArr8);
                String str = (String) objArr8[0];
                Object[] objArr9 = new Object[1];
                n("\u0004\uffff\uffc9\ufffe\n\t\u000f\u0000\t\u000f\uffc9\uffde\n\t\u000f\u0000\u0013\u000f￼\t\uffff\r\n", 23 - ((Process.getThreadPriority(0) + 20) >> 6), false, (ViewConfiguration.getPressedStateDuration() >> 16) + 18, 155 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[0]);
                Class cls3 = Integer.TYPE;
                objArr = (Object[]) cls.getMethod(str, cls2, cls3, cls3, cls3).invoke(null, applicationContext, 0, 0, -621278211);
                if (applicationContext != null) {
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE2 == null) {
                        int iNormalizeMetaState = 1105 - KeyEvent.normalizeMetaState(0);
                        int iCombineMeasuredStates = 18 - View.combineMeasuredStates(0, 0);
                        char gidForName = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 3187);
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 + 3);
                        Object[] objArr10 = new Object[1];
                        l(b4, b5, (byte) (b5 - 4), objArr10);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState, iCombineMeasuredStates, gidForName, -319531486, false, (String) objArr10[0], null);
                    }
                    ((Field) objE2).set(null, objArr);
                    try {
                        Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE3 == null) {
                            int jumpTapTimeout = 1105 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                            int iKeyCodeFromString = 18 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                            char cMyPid = (char) (3186 - (Process.myPid() >> 22));
                            byte b10 = (byte) 0;
                            byte b11 = b10;
                            Object[] objArr11 = new Object[1];
                            l(b10, b11, (byte) (b11 - 1), objArr11);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout, iKeyCodeFromString, cMyPid, -335408735, false, (String) objArr11[0], null);
                        }
                        ((Field) objE3).set(null, lValueOf);
                    } catch (Exception unused) {
                        throw new RuntimeException();
                    }
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        } else {
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
            if (objE4 == null) {
                int packedPositionChild = 1104 - ExpandableListView.getPackedPositionChild(0L);
                int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18;
                char cMakeMeasureSpec = (char) (3186 - View.MeasureSpec.makeMeasureSpec(0, 0));
                byte b12 = (byte) 0;
                i2 = 3;
                byte b13 = (byte) (b12 + 3);
                i3 = 2;
                Object[] objArr12 = new Object[1];
                l(b12, b13, (byte) (b13 - 4), objArr12);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild, capsMode, cMakeMeasureSpec, -319531486, false, (String) objArr12[0], null);
            } else {
                i2 = 3;
                i3 = 2;
            }
            Object[] objArr13 = (Object[]) ((Field) objE4).get(null);
            objArr = new Object[4];
            objArr[0] = new int[]{i};
            objArr[1] = new int[]{i};
            objArr[i2] = new int[1];
            int i4 = ((int[]) objArr13[0])[0];
            int i5 = ((int[]) objArr13[1])[0];
            objArr[i3] = (String) objArr13[i3];
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int i10 = 64488512 + (((~((-754493324) | startUptimeMillis)) | 26779878) * (-318));
            int i11 = ~(26779878 | startUptimeMillis);
            int i12 = ~startUptimeMillis;
            int i13 = ((i10 + ((i11 | (~((-16777317) | i12))) * 318)) + (((~(startUptimeMillis | (-16777317))) | (~(771270639 | i12))) * 318)) - 621278211;
            int i14 = (i13 << 13) ^ i13;
            int i15 = i14 ^ (i14 >>> 17);
            ((int[]) objArr[i2])[0] = i15 ^ (i15 << 5);
        }
        if (((int[]) objArr[0])[0] != ((int[]) objArr[1])[0]) {
            throw null;
        }
        Object[] objArr14 = new Object[4];
        objArr14[0] = new int[]{i};
        objArr14[1] = new int[]{i};
        objArr14[i2] = new int[1];
        int i16 = ((int[]) objArr[i2])[0];
        int i17 = ((int[]) objArr[0])[0];
        int i18 = ((int[]) objArr[1])[0];
        objArr14[i3] = (String) objArr[i3];
        int i19 = ~Process.myPid();
        int i20 = i16 + 1970226270 + (((~((-674865022) | i19)) | (-52848424)) * (-983)) + (((~(i19 | (-52848424))) | 50749442) * 983);
        int i21 = (i20 << 13) ^ i20;
        int i22 = i21 ^ (i21 >>> 17);
        ((int[]) objArr14[i2])[0] = i22 ^ (i22 << 5);
        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE5 == null) {
            int mirror = 1153 - AndroidCharacter.getMirror('0');
            int iRed = 18 - Color.red(0);
            char c2 = (char) ((Process.getElapsedCpuTime() > r12 ? 1 : (Process.getElapsedCpuTime() == r12 ? 0 : -1)) + 3185);
            byte b14 = (byte) 0;
            byte b15 = (byte) (b14 + 2);
            Object[] objArr15 = new Object[1];
            l(b14, b15, (byte) (b15 - 3), objArr15);
            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(mirror, iRed, c2, -320442717, false, (String) objArr15[0], null);
        }
        long j3 = ((Field) objE5).getLong(null);
        float f2 = 0.0f;
        if (j3 == -1 || j3 + 1903 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr16 = new Object[i3];
            objArr16[1] = 740627842;
            objArr16[0] = 0;
            byte[] bArr2 = $$d;
            Object[] objArr17 = new Object[1];
            m((byte) 45, bArr2[78], (byte) (-bArr2[24]), objArr17);
            Class<?> cls4 = Class.forName((String) objArr17[0]);
            byte b16 = bArr2[78];
            Object[] objArr18 = new Object[1];
            m(b16, (byte) (b16 | 45), (byte) (-bArr2[r11]), objArr18);
            String str2 = (String) objArr18[0];
            Class cls5 = Integer.TYPE;
            objArr2 = (Object[]) cls4.getMethod(str2, cls5, cls5).invoke(null, objArr16);
            Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE6 == null) {
                int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                int i23 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18;
                char cResolveSizeAndState = (char) (View.resolveSizeAndState(0, 0, 0) + 3186);
                byte b17 = (byte) 0;
                Object[] objArr19 = new Object[1];
                l(b17, (byte) (b17 | 8), (byte) (-1), objArr19);
                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, i23, cResolveSizeAndState, -323822119, false, (String) objArr19[0], null);
            }
            ((Field) objE6).set(null, objArr2);
            try {
                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE7 == null) {
                    int pressedStateDuration = 1105 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    int packedPositionGroup2 = 18 - ExpandableListView.getPackedPositionGroup(r12);
                    char gidForName2 = (char) (3185 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                    byte b18 = (byte) 0;
                    byte b19 = (byte) (b18 + 2);
                    Object[] objArr20 = new Object[1];
                    l(b18, b19, (byte) (b19 - 3), objArr20);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration, packedPositionGroup2, gidForName2, -320442717, false, (String) objArr20[0], null);
                }
                ((Field) objE7).set(null, lValueOf2);
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        } else {
            Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE8 == null) {
                int tapTimeout = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 18;
                char c3 = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > r12 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r12 ? 0 : -1)) + 3185);
                byte b20 = (byte) 0;
                Object[] objArr21 = new Object[1];
                l(b20, (byte) (b20 | 8), (byte) (-1), objArr21);
                objE8 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout, touchSlop, c3, -323822119, false, (String) objArr21[0], null);
            }
            Object[] objArr22 = (Object[]) ((Field) objE8).get(null);
            objArr2 = new Object[4];
            objArr2[0] = new int[]{i};
            objArr2[1] = new int[]{i};
            objArr2[i2] = new int[1];
            int i24 = ((int[]) objArr22[0])[0];
            int i25 = ((int[]) objArr22[1])[0];
            objArr2[i3] = (String) objArr22[i3];
            int i26 = ~Process.myTid();
            int i27 = (-1677064240) + (((-310911001) | i26) * 494) + (((~(i26 | (-327688826))) | 761269095) * 494) + 740627842;
            int i28 = (i27 << 13) ^ i27;
            int i29 = i28 ^ (i28 >>> 17);
            ((int[]) objArr2[i2])[0] = i29 ^ (i29 << 5);
            f2 = 0.0f;
        }
        int i30 = ((int[]) objArr2[1])[0];
        int i31 = ((int[]) objArr2[0])[0];
        if (i31 == i30) {
            Object[] objArr23 = new Object[4];
            objArr23[0] = new int[]{i};
            objArr23[1] = new int[]{i};
            objArr23[i2] = new int[1];
            int i32 = ((int[]) objArr2[i2])[0];
            int i33 = ((int[]) objArr2[0])[0];
            int i34 = ((int[]) objArr2[1])[0];
            objArr23[2] = (String) objArr2[2];
            int i35 = ~(((int) Process.getElapsedCpuTime()) | 578336224);
            int i36 = i32 + (((715121956 | i35) * (-658)) - 826772764) + ((i35 | 143081476) * 658);
            int i37 = (i36 << 13) ^ i36;
            int i38 = i37 ^ (i37 >>> 17);
            ((int[]) objArr23[i2])[0] = i38 ^ (i38 << 5);
        } else {
            new ArrayList().add((String) objArr2[2]);
            int[] iArr = new int[i31];
            int i39 = i31 - 1;
            iArr[i39] = 1;
            Toast.makeText((Context) null, iArr[((i31 * i39) % 2) - 1], 1).show();
            Object[] objArr24 = new Object[4];
            objArr24[0] = new int[]{i};
            objArr24[1] = new int[]{i};
            objArr24[i2] = new int[1];
            int i40 = ((int[]) objArr2[i2])[0];
            int i41 = ((int[]) objArr2[0])[0];
            int i42 = ((int[]) objArr2[1])[0];
            objArr24[2] = (String) objArr2[2];
            int iMyPid = Process.myPid();
            int i43 = (~((-438241169) | iMyPid)) | 268437264;
            int i44 = ~iMyPid;
            int i45 = i40 + 836860084 + ((i43 | (~(459276180 | i44))) * 886) + (((~(i44 | 438241168)) | 289472276) * (-1772)) + ((~(i44 | 289472276)) * 886);
            int i46 = (i45 << 13) ^ i45;
            int i47 = i46 ^ (i46 >>> 17);
            ((int[]) objArr24[i2])[0] = i47 ^ (i47 << 5);
        }
        Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE9 == null) {
            int iNormalizeMetaState2 = KeyEvent.normalizeMetaState(0) + 1105;
            int i48 = 19 - (SystemClock.uptimeMillis() > r12 ? 1 : (SystemClock.uptimeMillis() == r12 ? 0 : -1));
            char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 3187);
            byte b21 = (byte) 0;
            byte b22 = (byte) (b21 + 1);
            Object[] objArr25 = new Object[1];
            l(b21, b22, (byte) (-b22), objArr25);
            objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState2, i48, bitsPerPixel, -334464736, false, (String) objArr25[0], null);
        }
        long j4 = ((Field) objE9).getLong(null);
        if (j4 == -1 || j4 + 1903 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Context applicationContext2 = context != null ? ((context instanceof ContextWrapper) && ((ContextWrapper) context).getBaseContext() == null) ? null : context.getApplicationContext() : context;
            Object[] objArr26 = new Object[i2];
            objArr26[2] = 597257903;
            objArr26[1] = 0;
            objArr26[0] = applicationContext2;
            Object[] objArr27 = new Object[1];
            k((ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1)) + 48, (char) View.MeasureSpec.getMode(0), 36 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr27);
            Class<?> cls6 = Class.forName(((String) objArr27[0]).intern());
            byte[] bArr3 = $$d;
            byte b23 = bArr3[78];
            Object[] objArr28 = new Object[1];
            m(b23, (byte) (b23 | 45), (byte) (-bArr3[22]), objArr28);
            String str3 = (String) objArr28[0];
            Object[] objArr29 = new Object[1];
            n("\u0004\uffff\uffc9\ufffe\n\t\u000f\u0000\t\u000f\uffc9\uffde\n\t\u000f\u0000\u0013\u000f￼\t\uffff\r\n", 23 - Gravity.getAbsoluteGravity(0, 0), false, 'B' - AndroidCharacter.getMirror('0'), ((Process.getThreadPriority(0) + 20) >> 6) + 155, objArr29);
            Class<?> cls7 = Class.forName((String) objArr29[0]);
            Class cls8 = Integer.TYPE;
            objArr3 = (Object[]) cls6.getMethod(str3, cls7, cls8, cls8).invoke(null, objArr26);
            if (applicationContext2 != null) {
                Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE10 == null) {
                    int tapTimeout2 = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                    int gidForName3 = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char trimmedLength = (char) (3186 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING));
                    byte length = (byte) $$a.length;
                    Object[] objArr30 = new Object[1];
                    l((byte) 0, length, (byte) (length - 5), objArr30);
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout2, gidForName3, trimmedLength, -319111259, false, (String) objArr30[0], null);
                }
                ((Field) objE10).set(null, objArr3);
                try {
                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE11 == null) {
                        int i49 = (SystemClock.uptimeMillis() > r12 ? 1 : (SystemClock.uptimeMillis() == r12 ? 0 : -1)) + 1104;
                        int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18;
                        char keyRepeatTimeout = (char) (3186 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                        byte b24 = (byte) 0;
                        byte b25 = (byte) (b24 + 1);
                        Object[] objArr31 = new Object[1];
                        l(b24, b25, (byte) (-b25), objArr31);
                        objE11 = com.assaabloy.mobilekeys.api.internal.e.a(i49, doubleTapTimeout, keyRepeatTimeout, -334464736, false, (String) objArr31[0], null);
                    }
                    ((Field) objE11).set(null, lValueOf3);
                } catch (Exception unused3) {
                    throw new RuntimeException();
                }
            }
        } else {
            Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
            if (objE12 == null) {
                int scrollBarFadeDuration = 1105 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                int defaultSize = View.getDefaultSize(0, 0) + 18;
                char cCombineMeasuredStates = (char) (3186 - View.combineMeasuredStates(0, 0));
                byte length2 = (byte) $$a.length;
                Object[] objArr32 = new Object[1];
                l((byte) 0, length2, (byte) (length2 - 5), objArr32);
                objE12 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, defaultSize, cCombineMeasuredStates, -319111259, false, (String) objArr32[0], null);
            }
            Object[] objArr33 = (Object[]) ((Field) objE12).get(null);
            objArr3 = new Object[4];
            objArr3[0] = new int[]{i};
            objArr3[1] = new int[]{i};
            objArr3[i2] = new int[1];
            int i50 = ((int[]) objArr33[0])[0];
            int i51 = ((int[]) objArr33[1])[0];
            objArr3[2] = (String) objArr33[2];
            int iNextInt = new Random().nextInt();
            int i52 = ~iNextInt;
            int i53 = 607509364 + (((~(iNextInt | (-298452904))) | (~((-740296777) | i52)) | 12583331) * (-68)) + ((~((-285869573) | i52)) * (-68)) + (((~(298452903 | i52)) | (-1026166349)) * 68) + 597257903;
            int i54 = (i53 << 13) ^ i53;
            int i55 = i54 ^ (i54 >>> 17);
            ((int[]) objArr3[i2])[0] = i55 ^ (i55 << 5);
        }
        int i56 = ((int[]) objArr3[1])[0];
        int i57 = ((int[]) objArr3[0])[0];
        if (i57 != i56) {
            throw new RuntimeException(String.valueOf(i57));
        }
        Object[] objArr34 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i58 = ((int[]) objArr3[3])[0];
        int i59 = ((int[]) objArr3[0])[0];
        int i60 = ((int[]) objArr3[1])[0];
        String str4 = (String) objArr3[2];
        int id = (int) Thread.currentThread().getId();
        int i61 = (~((-826642651) | id)) | 805310666;
        int i62 = i58 + 559098084 + (i61 * 992) + ((i61 | (~((~id) | (-77597222)))) * (-496)) + ((id | (-98929206)) * 496);
        int i63 = (i62 << 13) ^ i62;
        int i64 = i63 ^ (i63 >>> 17);
        ((int[]) objArr34[3])[0] = i64 ^ (i64 << 5);
        this.b = new com.assaabloy.mobilekeys.api.analytics.c.d.e(context, cVar);
    }

    public static final /* synthetic */ Map b() {
        int i2 = i;
        int i3 = i2 + 17;
        g = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Map<String, e> map = d;
        int i4 = i2 + 7;
        g = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 14 / 0;
        }
        return map;
    }

    static void init$0() {
        $$a = new byte[]{31, 35, 35, -21};
        $$b = 129;
    }

    static void init$1() {
        $$d = new byte[]{34, -4, 47, 77, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 57, 15, -2, -50, 57, -47, 56, -46, 59, -49, 59, -59, 67, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 56, 18, -8, 16, 18, 0, -6, -1, SeosApduFactory.INS_CORE_ADMINISTRATION, SeosApduFactory.INS_RESPONSE, 58, -48, SeosApduFactory.INS_AMR, -55, 56, -56, 69};
        $$e = 240;
    }

    static void init$2() {
        $$c = new byte[]{99, 85, 114, 58};
        $$f = 57;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0294  */
    /* JADX WARN: Code duplicated, block: B:53:0x0295  */
    private static void k(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        int i5;
        o oVar = new o();
        long[] jArr = new long[i2];
        int i10 = 0;
        oVar.a = 0;
        $11 = ($10 + 103) % 128;
        while (true) {
            int i11 = oVar.a;
            if (i11 >= i2) {
                break;
            }
            int i12 = $10 + 55;
            $11 = i12 % 128;
            int i13 = i12 % 2;
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            if (i13 == 0) {
                try {
                    Object[] objArr2 = {Integer.valueOf(a[i3 + i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    if (objE == null) {
                        i4 = 60986;
                        i5 = 1318219869;
                        byte b = (byte) i10;
                        byte b2 = (byte) (b + 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i10, i10) + 1218, (KeyEvent.getMaxKeyCode() >> 16) + 19, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), 1794125508, false, $$g(b, b2, (byte) (b2 - 1)), new Class[]{cls2});
                    } else {
                        i4 = 60986;
                        i5 = 1318219869;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j2 = i11;
                    long j3 = e;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c2);
                    objArr3[r9] = Long.valueOf(j3);
                    objArr3[1] = Long.valueOf(j2);
                    objArr3[i10] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                    if (objE2 == null) {
                        byte b3 = (byte) i10;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2098 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (ViewConfiguration.getLongPressTimeout() >> 16) + 19, (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + i4), -386512572, false, $$g(b3, b4, b4), new Class[]{cls, cls, cls, cls2});
                    }
                    jArr[i11] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {oVar, oVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2387 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 17 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (4679 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
            } else {
                Object[] objArr5 = {Integer.valueOf(a[i3 + i11])};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                if (objE4 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = (byte) (b5 + 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1265 - AndroidCharacter.getMirror('0'), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 19, (char) ((Process.getThreadPriority(0) + 20) >> 6), 1794125508, false, $$g(b5, b10, (byte) (b10 - 1)), new Class[]{cls2});
                }
                Long l2 = (Long) ((Method) objE4).invoke(null, objArr5);
                l2.longValue();
                Object[] objArr6 = {l2, Long.valueOf(i11), Long.valueOf(e), Integer.valueOf(c2)};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE5 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = b11;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 2100, View.MeasureSpec.getSize(0) + 19, (char) (60986 - Color.alpha(0)), -386512572, false, $$g(b11, b12, b12), new Class[]{cls, cls, cls, cls2});
                }
                jArr[i11] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {oVar, oVar};
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE6 == null) {
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - Color.alpha(0), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 18, (char) (4680 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
            }
            i10 = 0;
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[i2];
        oVar.a = 0;
        while (true) {
            int i14 = oVar.a;
            if (i14 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            cArr[i14] = (char) jArr[i14];
            Object[] objArr8 = {oVar, oVar};
            Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE7 == null) {
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getLongPressTimeout() >> 16) + 2386, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 16, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 4680), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE7).invoke(null, objArr8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void l(byte r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 + 4
            int r6 = r6 * 4
            int r0 = r6 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.analytics.e.$$a
            int r7 = r7 + 97
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r7 = r6
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2d
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r8 = r8 + 1
            if (r3 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L24:
            r4 = r1[r8]
            int r3 = r3 + 1
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2d:
            int r8 = -r8
            int r7 = r7 + r8
            r8 = r1
            r1 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.e.l(byte, short, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void m(byte r7, short r8, short r9, java.lang.Object[] r10) {
        /*
            int r9 = 100 - r9
            int r7 = 90 - r7
            int r8 = 46 - r8
            byte[] r0 = com.assaabloy.mobilekeys.api.analytics.e.$$d
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L12
            r9 = r7
            r3 = r0
            r4 = r2
            r0 = r8
            goto L29
        L12:
            r3 = r2
        L13:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r8) goto L22
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L22:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L29:
            int r0 = r0 + r7
            int r7 = r9 + 1
            int r9 = r0 + (-5)
            r0 = r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.e.m(byte, short, short, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0149  */
    /* JADX WARN: Code duplicated, block: B:38:0x014a  */
    private static void n(String str, int i2, boolean z, int i3, int i4, Object[] objArr) throws Throwable {
        Throwable cause;
        int i5;
        char[] charArray = str != null ? str.toCharArray() : str;
        m mVar = new m();
        char[] cArr = new char[i2];
        mVar.d = 0;
        while (true) {
            int i10 = mVar.d;
            if (i10 >= i2) {
                break;
            }
            char c2 = charArray[i10];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr[i10] = c3;
            try {
                Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(f)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int doubleTapTimeout = 1274 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    int i11 = 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    i5 = 224540892;
                    char modifierMetaStateMask = (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()));
                    byte b = (byte) 0;
                    String str$$g = $$g(b, (byte) (b | 9), b);
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(doubleTapTimeout, i11, modifierMetaStateMask, 852698796, false, str$$g, new Class[]{cls, cls});
                } else {
                    i5 = 224540892;
                }
                cArr[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                if (objE2 == null) {
                    byte b2 = (byte) 0;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1162 - (ViewConfiguration.getScrollFriction() > 0 ? 1 : (ViewConfiguration.getScrollFriction() == 0 ? 0 : -1)), 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) (Gravity.getAbsoluteGravity(0, 0) + 4786), -1425669691, false, $$g(b2, (byte) (b2 | 7), b2), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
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
        if (i3 > 0) {
            mVar.c = i3;
            char[] cArr2 = new char[i2];
            System.arraycopy(cArr, 0, cArr2, 0, i2);
            int i12 = mVar.c;
            System.arraycopy(cArr2, 0, cArr, i2 - i12, i12);
            int i13 = mVar.c;
            System.arraycopy(cArr2, i13, cArr, 0, i2 - i13);
        }
        if (z) {
            char[] cArr3 = new char[i2];
            mVar.d = 0;
            while (true) {
                int i14 = mVar.d;
                if (i14 >= i2) {
                    break;
                }
                cArr3[i14] = cArr[(i2 - i14) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b3 = (byte) 0;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - (Process.myTid() >> 22), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19, (char) (4786 - ExpandableListView.getPackedPositionGroup(0L)), -1425669691, false, $$g(b3, (byte) (b3 | 7), b3), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    public final void a(@NotNull String str) {
        i = (g + 87) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        this.b.a(str);
        int i2 = g + 99;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public final void d(@NotNull Function0<Unit> function0) {
        i = (g + 13) % 128;
        Intrinsics.checkNotNullParameter(function0, ResidentOffersDataFactory.EMPTY_STRING);
        this.b.b(function0);
        g = (i + 83) % 128;
    }

    public final void e(@NotNull Map<String, ? extends Object> map) throws JSONException {
        int i2 = i + 109;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, ResidentOffersDataFactory.EMPTY_STRING);
            this.b.c(map);
        } else {
            Intrinsics.checkNotNullParameter(map, ResidentOffersDataFactory.EMPTY_STRING);
            this.b.c(map);
            throw null;
        }
    }

    public final void b(@NotNull String str, @Nullable Map<String, ? extends Object> map) throws Throwable {
        int i2 = i + 33;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            this.b.a(str, map);
            int i3 = 2 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            this.b.a(str, map);
        }
        i = (g + 7) % 128;
    }

    static void a() {
        f = -2108220258;
    }

    public final void d() {
        i = (g + 85) % 128;
        this.b.d();
        int i2 = g + 29;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public final void e(@NotNull String str) {
        g = (i + 5) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        this.b.d(str);
        i = (g + 31) % 128;
    }

    public final void e(@NotNull Function0<Unit> function0) {
        i = (g + 115) % 128;
        Intrinsics.checkNotNullParameter(function0, ResidentOffersDataFactory.EMPTY_STRING);
        this.b.a(function0);
        g = (i + 111) % 128;
    }

    static void e() {
        a = new char[]{33826, 31696, 31709, 31686, 31704, 31707, 31689, 31622, 31684, 31701, 31631, 31695, 31718, 31721, 31713, 31733, 31742, 31693, 31717, 31723, 31716, 31721, 62630, 2898, 2904, 2884, 2884, 2903, 2889, 2938, 2894, 2887, 2893, 2920, 2934, 2935, 2928, 62624, 2897, 2900, 2842, 2902, 2881, 2910, 2889, 2890, 2884, 2893, 2931, 2918, 2868, 2918, 2933, 2940, 2941, 2855, 2917, 2916, 2913, 2840, 2827, 2824, 2904, 2837, 2819, 2818, 2827, 2828, 2830, 2893, 2843, 2849, 2848, 2866, 2876, 2857, 2861, 2863, 2827, 2852, 3016, 3038, 3038, 3028, 3012, 3026};
        e = -4611443652771574978L;
    }

    public /* synthetic */ e(Context context, c cVar, byte b) {
        this(context, cVar);
    }
}
