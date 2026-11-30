package com.assaabloy.mobilekeys.api.analytics.c.h;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.provider.BaseColumns;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.k;
import com.e.b.o;
import com.e.b.q;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class e implements com.assaabloy.mobilekeys.api.analytics.c.h.d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;

    @Nullable
    private static c c;
    private static char[] f;
    private static long g;
    private static int h;
    private static char i;
    private static char[] j;
    private static int m;
    private static int n;
    private static int o;

    @NotNull
    private final String a;

    @NotNull
    private final Log4KeysLogger b;

    @NotNull
    private final String d;

    @NotNull
    private final b e;

    @Instrumented
    public static final class c extends com.assaabloy.mobilekeys.api.analytics.c.h.b implements AutoCloseable {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static long b;
        private static int c;
        private static int e;
        private static int i;
        private final File d;

        public static final class b {

            /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.analytics.c.h.e$c$b$e, reason: collision with other inner class name */
            public static final class C0085e implements BaseColumns {
                private static final byte[] $$a = null;
                private static final int $$b = 0;
                private static int $10;
                private static int $11;
                private static char a;
                private static char b;
                private static char c;
                private static char d;

                @NotNull
                public static final C0085e e;
                private static int g;
                private static int h;
                private static int i;
                private static int j;

                /* JADX WARN: Code duplicated, block: B:10:0x0027  */
                /* JADX WARN: Code duplicated, block: B:8:0x0021  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0029). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                private static java.lang.String $$c(byte r6, short r7, int r8) {
                    /*
                        int r6 = r6 * 2
                        int r6 = 4 - r6
                        int r8 = r8 * 3
                        int r8 = r8 + 1
                        byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.h.e.c.b.C0085e.$$a
                        int r7 = r7 * 4
                        int r7 = r7 + 114
                        byte[] r1 = new byte[r8]
                        r2 = 0
                        r3 = r7
                        if (r0 != 0) goto L17
                        r4 = r2
                        r7 = r6
                        goto L29
                    L17:
                        r7 = r6
                        r6 = r3
                        r3 = r2
                    L1a:
                        int r4 = r3 + 1
                        byte r5 = (byte) r6
                        r1[r3] = r5
                        if (r4 != r8) goto L27
                        java.lang.String r6 = new java.lang.String
                        r6.<init>(r1, r2)
                        return r6
                    L27:
                        r3 = r0[r7]
                    L29:
                        int r3 = -r3
                        int r6 = r6 + r3
                        int r7 = r7 + 1
                        r3 = r4
                        goto L1a
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.h.e.c.b.C0085e.$$c(byte, short, int):java.lang.String");
                }

                static {
                    init$0();
                    $10 = 0;
                    $11 = 1;
                    h = 0;
                    i = 1;
                    j = 0;
                    g = 1;
                    e();
                    ExpandableListView.getPackedPositionType(0L);
                    TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    ImageFormat.getBitsPerPixel(0);
                    e = new C0085e();
                    int i2 = i + 113;
                    h = i2 % 128;
                    if (i2 % 2 != 0) {
                        int i3 = 77 / 0;
                    }
                }

                private C0085e() {
                }

                @NotNull
                public static String a(@NotNull String str) throws Throwable {
                    Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
                    StringBuilder sb = new StringBuilder();
                    Object[] objArr = new Object[1];
                    f("䎍刍䱅솁䞤ﭧꛙ㵅", 6 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr);
                    sb.append(((String) objArr[0]).intern());
                    sb.append(str);
                    String string = sb.toString();
                    int i2 = g + 53;
                    j = i2 % 128;
                    if (i2 % 2 == 0) {
                        return string;
                    }
                    throw null;
                }

                static void e() {
                    c = (char) 14548;
                    a = (char) 40774;
                    d = (char) 44206;
                    b = (char) 45410;
                }

                private static void f(String str, int i2, Object[] objArr) throws Throwable {
                    char[] charArray;
                    int i3 = 2;
                    if (str != null) {
                        int i4 = $10 + 61;
                        $11 = i4 % 128;
                        if (i4 % 2 == 0) {
                            charArray = str.toCharArray();
                            int i5 = 74 / 0;
                        } else {
                            charArray = str.toCharArray();
                        }
                        $10 = ($11 + 121) % 128;
                    } else {
                        charArray = str;
                    }
                    char[] cArr = charArray;
                    k kVar = new k();
                    char[] cArr2 = new char[cArr.length];
                    kVar.c = 0;
                    char[] cArr3 = new char[2];
                    $10 = ($11 + 87) % 128;
                    while (true) {
                        int i10 = kVar.c;
                        if (i10 >= cArr.length) {
                            objArr[0] = new String(cArr2, 0, i2);
                            return;
                        }
                        cArr3[0] = cArr[i10];
                        char c2 = 1;
                        cArr3[1] = cArr[i10 + 1];
                        int i11 = 58224;
                        int i12 = 0;
                        while (i12 < 16) {
                            $10 = ($11 + 21) % 128;
                            char c3 = cArr3[c2];
                            char c4 = cArr3[0];
                            char c5 = c2;
                            int i13 = i12;
                            int i14 = (c4 + i11) ^ ((c4 << 4) + ((char) (((long) d) ^ (-6802317001536085062L))));
                            int i15 = c4 >>> 5;
                            try {
                                Object[] objArr2 = new Object[4];
                                objArr2[3] = Integer.valueOf(b);
                                objArr2[i3] = Integer.valueOf(i15);
                                objArr2[c5] = Integer.valueOf(i14);
                                objArr2[0] = Integer.valueOf(c3);
                                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                                Class cls = Integer.TYPE;
                                if (objE == null) {
                                    byte b2 = (byte) 0;
                                    byte b3 = b2;
                                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTouchSlop() >> 8) + 2001, Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) (36921 - (Process.myPid() >> 22)), -1173732311, false, $$c(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                                }
                                char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                                cArr3[c5] = cCharValue;
                                char c10 = cArr3[0];
                                int i16 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) c) ^ (-6802317001536085062L))));
                                int i17 = cCharValue >>> 5;
                                Object[] objArr3 = new Object[4];
                                objArr3[3] = Integer.valueOf(a);
                                objArr3[i3] = Integer.valueOf(i17);
                                objArr3[c5] = Integer.valueOf(i16);
                                objArr3[0] = Integer.valueOf(c10);
                                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                                if (objE2 == null) {
                                    byte b4 = (byte) 0;
                                    byte b5 = b4;
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Color.argb(0, 0, 0, 0) + 2001, Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 36921), -1173732311, false, $$c(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                                }
                                cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                                i11 -= 40503;
                                i12 = i13 + 1;
                                c2 = c5;
                                i3 = i3;
                            } catch (Throwable th2) {
                                Throwable cause = th2.getCause();
                                if (cause == null) {
                                    throw th2;
                                }
                                throw cause;
                            }
                        }
                        int i18 = i3;
                        char c11 = c2;
                        int i19 = kVar.c;
                        cArr2[i19] = cArr3[0];
                        cArr2[i19 + 1] = cArr3[c11];
                        i3 = i18;
                        Object[] objArr4 = new Object[i3];
                        objArr4[c11] = kVar;
                        objArr4[0] = kVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                        if (objE3 == null) {
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 873, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 16, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 52122), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE3).invoke(null, objArr4);
                    }
                }

                static void init$0() {
                    $$a = new byte[]{19, -18, 51, 48};
                    $$b = 34;
                }
            }

            static {
                new b();
            }

            private b() {
            }
        }

        /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.analytics.c.h.e$c$e, reason: collision with other inner class name */
        public static final class C0086e {
            private C0086e() {
            }

            public /* synthetic */ C0086e(byte b) {
                this();
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r5, int r6, byte r7) {
            /*
                int r6 = r6 * 3
                int r6 = 3 - r6
                int r5 = r5 + 107
                byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.h.e.c.$$a
                int r7 = r7 * 2
                int r1 = r7 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L15
                r5 = r6
                r4 = r7
                r3 = r2
                goto L2a
            L15:
                r3 = r6
                r6 = r5
                r5 = r3
                r3 = r2
            L19:
                byte r4 = (byte) r6
                r1[r3] = r4
                if (r3 != r7) goto L24
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L24:
                int r5 = r5 + 1
                int r3 = r3 + 1
                r4 = r0[r5]
            L2a:
                int r4 = -r4
                int r6 = r6 + r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.h.e.c.$$c(byte, int, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            e = 0;
            i = 1;
            a = 0;
            c = 1;
            e();
            ViewConfiguration.getJumpTapTimeout();
            new C0086e((byte) 0);
            i = (e + 113) % 128;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public c(@NotNull Context context) throws Throwable {
            Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
            Object[] objArr = new Object[1];
            f("呄\u192c吡梋䢒\uddbe\ue126ِ䞠섫\uf58c⫊猆", View.resolveSizeAndState(0, 0, 0), objArr);
            super(context, ((String) objArr[0]).intern());
            Object[] objArr2 = new Object[1];
            f("呄\u192c吡梋䢒\uddbe\ue126ِ䞠섫\uf58c⫊猆", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1, objArr2);
            this.d = context.getDatabasePath(((String) objArr2[0]).intern());
        }

        private static boolean c(SQLiteDatabase sQLiteDatabase, String str) throws Throwable {
            StringBuilder sb = new StringBuilder();
            boolean z = false;
            Object[] objArr = new Object[1];
            f("黊盅麹\udff5柄뉄噑⤍费껅䊍ּ릣骒潉ቁꐴ褒ᯙ\ueeb8탾斃ޑﭷｴ倐㐀ퟝ\ueb8a䳧₯ꎧᙗ㬱촾뀩Ȧៈ柳貍⺅ɜ\ue64c餋崞︤鋯疨䦍\ueab9뽨䉪瑯\ud941ꬉ廊惶떮垃⭙轇ꁤ䑽ݵ뮚鲶", KeyEvent.getDeadChar(0, 0), objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(str);
            sb.append('\'');
            String string = sb.toString();
            Cursor cursorRawQuery = sQLiteDatabase == null ? sQLiteDatabase.rawQuery(string, null) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, string, (String[]) null);
            if (cursorRawQuery == null) {
                return false;
            }
            a = (c + 101) % 128;
            try {
                if (cursorRawQuery.getCount() > 0) {
                    c = (a + 119) % 128;
                    z = true;
                }
                CloseableKt.closeFinally(cursorRawQuery, (Throwable) null);
                return z;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(cursorRawQuery, th2);
                    throw th3;
                }
            }
        }

        static void e() {
            b = -3891607816813289445L;
        }

        private static void f(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray;
            if (str != null) {
                charArray = str.toCharArray();
                $10 = ($11 + 59) % 128;
            } else {
                charArray = str;
            }
            q qVar = new q();
            char[] cArrA = q.a(b ^ (-8505602535158831873L), charArray, i2);
            qVar.b = 4;
            while (true) {
                int i3 = qVar.b;
                if (i3 >= cArrA.length) {
                    String str2 = new String(cArrA, 4, cArrA.length - 4);
                    $11 = ($10 + 17) % 128;
                    objArr[0] = str2;
                    return;
                }
                int i4 = i3 - 4;
                qVar.e = i4;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i3] ^ cArrA[i3 % 4]), Long.valueOf(i4), Long.valueOf(b)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                    if (objE == null) {
                        int i5 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1981;
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 19;
                        char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        byte b2 = (byte) ($$b & 7);
                        byte b3 = (byte) (b2 - 1);
                        String str$$c = $$c(b2, b3, b3);
                        Class cls = Long.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i5, scrollBarSize, keyRepeatDelay, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                    }
                    cArrA[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSizeAndState(0, 0, 0) + 2079, (-16777196) - Color.rgb(0, 0, 0), (char) (56878 - View.resolveSize(0, 0)), 1600006126, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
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
            $$a = new byte[]{33, 94, 36, -36};
            $$b = 89;
        }

        @Override // com.assaabloy.mobilekeys.api.analytics.c.h.b
        public final void a() {
            int i2 = a + 71;
            c = i2 % 128;
            if (i2 % 2 == 0) {
                close();
                this.d.delete();
                throw null;
            }
            close();
            this.d.delete();
            int i3 = a + 113;
            c = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 25 / 0;
            }
        }

        public final void d(@NotNull String str) {
            c = (a + 83) % 128;
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            try {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                Intrinsics.checkNotNullExpressionValue(writableDatabase, ResidentOffersDataFactory.EMPTY_STRING);
                if (!c(writableDatabase, b.C0085e.a(str))) {
                    StringBuilder sb = new StringBuilder();
                    Object[] objArr = new Object[1];
                    f("۬ꢬگ傤쪷氚\ud929葚ᔨ炝췜\ua8df\u218d䓪\ue000뼾㱼", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr);
                    sb.append(((String) objArr[0]).intern());
                    sb.append(b.C0085e.a(str));
                    Object[] objArr2 = new Object[1];
                    f("\uf8b0乥\uf890㘄鈽誩뾓\udcf8\ueb44阱ꬕ\uf04f\udfc4ꈤ蚫\ue7b4쉒뇑\uf22cᬳ뚹崌\uee4d\u0e83餹棱\uddd7∄趉琍쥅噕灠ϥ⓹䗹摤⼭ဩ祧䣅㫿ྨ泞㭠욓笃老\u2fe5툃嚈랈ሕ\ue1b2䊬ꬅڥ贉빈\udee8", View.getDefaultSize(0, 0), objArr2);
                    sb.append(((String) objArr2[0]).intern());
                    String string = sb.toString();
                    SQLiteDatabase writableDatabase2 = getWritableDatabase();
                    if (writableDatabase2 == null) {
                        writableDatabase2.execSQL(string);
                    } else {
                        SQLiteInstrumentation.execSQL(writableDatabase2, string);
                    }
                }
                Unit unit = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(this, (Throwable) null);
                a = (c + 1) % 128;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AutoCloseableKt.closeFinally(this, th2);
                    throw th3;
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(@Nullable SQLiteDatabase sQLiteDatabase) {
            int i2 = c + 99;
            a = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(@Nullable SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            int i4 = c + 69;
            a = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }
    }

    static final class d extends Lambda implements Function1<String, CharSequence> {
        public static final d b = new d();

        d() {
            super(1);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            String str = (String) obj;
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            StringBuilder sb = new StringBuilder("'");
            sb.append(str);
            sb.append('\'');
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.analytics.c.h.e$e, reason: collision with other inner class name */
    public static final class C0087e {
        private C0087e() {
        }

        public /* synthetic */ C0087e(byte b) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, byte r7, short r8) {
        /*
            int r6 = r6 * 3
            int r0 = 1 - r6
            byte[] r1 = com.assaabloy.mobilekeys.api.analytics.c.h.e.$$a
            int r7 = r7 + 4
            int r8 = 111 - r8
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L16
            r8 = r7
            r3 = r1
            r4 = r2
            r1 = r6
            goto L2e
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r7 = r7 + 1
            if (r3 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L24:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2e:
            int r7 = -r7
            int r7 = r7 + r1
            r1 = r8
            r8 = r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.h.e.$$c(short, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        n = 0;
        m = 1;
        h = 0;
        o = 1;
        e();
        new C0087e((byte) 0);
        n = (m + 125) % 128;
    }

    public e(@NotNull Context context, @NotNull String str) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = str;
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        if (a() == null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, ResidentOffersDataFactory.EMPTY_STRING);
            d(new c(applicationContext));
        }
        c cVarA = a();
        Intrinsics.checkNotNull(cVarA);
        cVarA.d(str);
        c cVarA2 = a();
        Intrinsics.checkNotNull(cVarA2);
        this.e = cVarA2;
        Object[] objArr = new Object[1];
        k((byte) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 35), 12 - Gravity.getAbsoluteGravity(0, 0), "\u001b\u0017\u0001\u001b\u0015\u0017\u001c\f\u0019 /(", objArr);
        this.d = ((String) objArr[0]).intern();
        try {
            Object[] objArr2 = {e.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.b = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSizeAndState(0, 0, 0) + 704, 43 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) (4770 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr2);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private static /* synthetic */ c a() {
        int i2 = h;
        c cVar = c;
        o = (i2 + 115) % 128;
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0059  */
    private final void c(Cursor cursor, Throwable th2) throws Throwable {
        int i2 = h + 43;
        o = i2 % 128;
        if (i2 % 2 == 0) {
            Log4KeysLogger log4KeysLogger = this.b;
            Object[] objArr = new Object[1];
            k((byte) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) * 116), (ViewConfiguration.getScrollDefaultDelay() / 49) * 119, ".&\u0017\u0003\f\u001f$(\u0013\u001e \b\u0003!$\u000f\u0012\t \f\u0019\t%\u000e\u001c\"+\u000b\u001e\u0014$ \u0002- \u0013\f\u0004\u0007$\t\u000f\t\u0007\u0001\t\u0001\u0007$\u0000\u001f\f\t\u0014\u000b\u0006\u0014)\t.", objArr);
            log4KeysLogger.error(((String) objArr[0]).intern(), th2);
            if (cursor != null) {
                cursor.close();
            } else {
                h = (o + 75) % 128;
            }
        } else {
            Log4KeysLogger log4KeysLogger2 = this.b;
            Object[] objArr2 = new Object[1];
            k((byte) (18 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 60, ".&\u0017\u0003\f\u001f$(\u0013\u001e \b\u0003!$\u000f\u0012\t \f\u0019\t%\u000e\u001c\"+\u000b\u001e\u0014$ \u0002- \u0013\f\u0004\u0007$\t\u000f\t\u0007\u0001\t\u0001\u0007$\u0000\u001f\f\t\u0014\u000b\u0006\u0014)\t.", objArr2);
            log4KeysLogger2.error(((String) objArr2[0]).intern(), th2);
            if (cursor != null) {
                cursor.close();
            } else {
                h = (o + 75) % 128;
            }
        }
        this.e.a();
    }

    static void init$0() {
        $$a = new byte[]{114, 93, -12, 44};
        $$b = 84;
    }

    private static void k(byte b, int i2, String str, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3;
        char c2;
        if (str != null) {
            $10 = ($11 + 73) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        f fVar = new f();
        char[] cArr2 = f;
        Class cls = Integer.TYPE;
        int i4 = -725354824;
        int i5 = 8;
        int i10 = 0;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i11 = 0;
            while (i11 < length) {
                $11 = ($10 + 35) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE == null) {
                        byte b2 = (byte) i10;
                        byte b3 = (byte) (b2 - 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 2119, 20 - (ViewConfiguration.getTouchSlop() >> i5), (char) (15338 - Color.alpha(i10)), 1923600289, false, $$c(b2, b3, (byte) (b3 & 41)), new Class[]{cls});
                    }
                    cArr3[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i11++;
                    $10 = ($11 + 27) % 128;
                    i4 = i4;
                    i5 = i5;
                    i10 = 0;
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
        int i12 = i4;
        int i13 = i5;
        Object[] objArr3 = {Integer.valueOf(i)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i12);
        if (objE2 == null) {
            byte b4 = (byte) 0;
            byte b5 = (byte) (b4 - 1);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - View.combineMeasuredStates(0, 0), (ViewConfiguration.getLongPressTimeout() >> 16) + 20, (char) (15338 - View.combineMeasuredStates(0, 0)), 1923600289, false, $$c(b4, b5, (byte) (b5 & 41)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i2];
        char c3 = 7;
        if (i2 % 2 != 0) {
            $10 = ($11 + 7) % 128;
            i3 = i2 - 1;
            cArr4[i3] = (char) (cArr[i3] - b);
        } else {
            i3 = i2;
        }
        char c4 = 1;
        if (i3 > 1) {
            fVar.a = 0;
            while (true) {
                int i14 = fVar.a;
                if (i14 >= i3) {
                    break;
                }
                int i15 = ($11 + 85) % 128;
                $10 = i15;
                char c5 = cArr[i14];
                fVar.c = c5;
                char c10 = cArr[i14 + 1];
                fVar.d = c10;
                if (c5 == c10) {
                    int i16 = i15 + 113;
                    c2 = c3;
                    $11 = i16 % 128;
                    if (i16 % 2 == 0) {
                        cArr4[i14] = (char) (c5 * b);
                        cArr4[i14] = (char) (c10 - b);
                    } else {
                        cArr4[i14] = (char) (c5 - b);
                        cArr4[i14 + 1] = (char) (c10 - b);
                    }
                    c4 = c4;
                } else {
                    c2 = c3;
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[i13] = Integer.valueOf(cCharValue);
                    objArr4[c2] = fVar;
                    objArr4[6] = fVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[2] = Integer.valueOf(cCharValue);
                    objArr4[c4] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int iRed = 2386 - Color.red(0);
                        int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 17;
                        char jumpTapTimeout = (char) (4679 - (ViewConfiguration.getJumpTapTimeout() >> 16));
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iRed, edgeSlop, jumpTapTimeout, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i17 = fVar.j;
                    if (iIntValue == i17) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[i13] = fVar;
                        objArr5[c2] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[2] = Integer.valueOf(cCharValue);
                        objArr5[c4] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1199;
                            int iAxisFromString = 17 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                            char cAlpha = (char) Color.alpha(0);
                            byte b10 = (byte) 0;
                            byte b11 = (byte) (b10 - 1);
                            String str$$c = $$c(b10, b11, (byte) (b11 & 42));
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, iAxisFromString, cAlpha, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i18 = (fVar.e * cCharValue) + fVar.j;
                        int i19 = fVar.a;
                        cArr4[i19] = cArr2[iIntValue2];
                        cArr4[i19 + 1] = cArr2[i18];
                    } else {
                        int i20 = fVar.b;
                        int i21 = fVar.e;
                        if (i20 == i21) {
                            $10 = ($11 + 21) % 128;
                            int i22 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i22;
                            int i23 = ((i17 + cCharValue) - 1) % cCharValue;
                            fVar.j = i23;
                            int i24 = (i21 * cCharValue) + i23;
                            int i25 = fVar.a;
                            cArr4[i25] = cArr2[(i20 * cCharValue) + i22];
                            cArr4[i25 + 1] = cArr2[i24];
                        } else {
                            int i26 = (i20 * cCharValue) + i17;
                            int i27 = (i21 * cCharValue) + fVar.h;
                            int i28 = fVar.a;
                            cArr4[i28] = cArr2[i26];
                            cArr4[i28 + 1] = cArr2[i27];
                        }
                    }
                }
                fVar.a += 2;
                $10 = ($11 + 45) % 128;
                c3 = c2;
                c4 = c4;
            }
        }
        for (int i29 = 0; i29 < i2; i29++) {
            cArr4[i29] = (char) (cArr4[i29] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x01cd  */
    private static void l(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        char c3;
        int i5;
        o oVar = new o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        $11 = ($10 + 31) % 128;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i2) {
                break;
            }
            $10 = ($11 + 5) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(j[i3 + i10])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    i4 = -171558535;
                    byte b = (byte) 0;
                    c3 = 1;
                    byte b2 = (byte) (b - 1);
                    i5 = 2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1217 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19, (char) View.resolveSizeAndState(0, 0, 0), 1794125508, false, $$c(b, b2, (byte) (-b2)), new Class[]{cls});
                } else {
                    i4 = -171558535;
                    c3 = 1;
                    i5 = 2;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j2 = i10;
                long j3 = g;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c2);
                objArr3[i5] = Long.valueOf(j3);
                objArr3[c3] = Long.valueOf(j2);
                objArr3[0] = l;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int gidForName = 2098 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char c4 = (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 60985);
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 - 1);
                    String str$$c = $$c(b3, b4, (byte) (b4 + 1));
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, iIndexOf, c4, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i10] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[i5];
                objArr4[c3] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.getDeadChar(0, 0) + 2386, (ViewConfiguration.getScrollBarSize() >> 8) + 17, (char) (4679 - View.combineMeasuredStates(0, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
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
        char[] cArr = new char[i2];
        oVar.a = 0;
        $11 = ($10 + 83) % 128;
        while (true) {
            int i11 = oVar.a;
            if (i11 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            int i12 = $11 + 9;
            $10 = i12 % 128;
            if (i12 % 2 != 0) {
                cArr[i11] = (char) jArr[i11];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(Color.argb(0, 0, 0, 0) + 2386, View.MeasureSpec.getMode(0) + 17, (char) (ExpandableListView.getPackedPositionType(0L) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                int i13 = 85 / 0;
            } else {
                cArr[i11] = (char) jArr[i11];
                Object[] objArr6 = {oVar, oVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 2386, 18 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (Color.alpha(0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.analytics.c.h.d
    public final void b() throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase writableDatabase = this.e.getWritableDatabase();
                StringBuilder sb = new StringBuilder();
                sb.append(this.d);
                c.b.C0085e c0085e = c.b.C0085e.e;
                sb.append(c.b.C0085e.a(this.a));
                StringBuffer stringBuffer = new StringBuffer(sb.toString());
                if (writableDatabase != null) {
                    String string = stringBuffer.toString();
                    cursorRawQuery = writableDatabase == null ? writableDatabase.rawQuery(string, null) : SQLiteInstrumentation.rawQuery(writableDatabase, string, (String[]) null);
                } else {
                    cursorRawQuery = null;
                }
                if (cursorRawQuery != null) {
                    int i2 = o + 115;
                    h = i2 % 128;
                    try {
                        try {
                            if (i2 % 2 != 0) {
                                cursorRawQuery.moveToFirst();
                                throw null;
                            }
                            cursorRawQuery.moveToFirst();
                        } catch (SQLException e) {
                            Cursor cursor2 = cursorRawQuery;
                            e = e;
                            cursor = cursor2;
                            c(cursor, e);
                            if (cursor != null) {
                                cursor.close();
                            }
                        }
                    } catch (Throwable th2) {
                        Cursor cursor3 = cursorRawQuery;
                        th = th2;
                        cursor = cursor3;
                        if (cursor != null) {
                            cursor.close();
                            o = (h + 5) % 128;
                        }
                        this.e.close();
                        throw th;
                    }
                }
                if (cursorRawQuery != null) {
                    h = (o + 7) % 128;
                    cursorRawQuery.close();
                }
            } catch (SQLException e2) {
                e = e2;
            }
            this.e.close();
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.analytics.c.h.d
    public final synchronized int d(@Nullable String str, @NotNull JSONObject jSONObject) {
        int i2;
        try {
            Intrinsics.checkNotNullParameter(jSONObject, ResidentOffersDataFactory.EMPTY_STRING);
            Cursor cursor = null;
            i2 = 0;
            try {
                try {
                    SQLiteDatabase writableDatabase = this.e.getWritableDatabase();
                    ContentValues contentValues = new ContentValues();
                    Object[] objArr = new Object[1];
                    l((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1, (char) (56770 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), Color.red(0), objArr);
                    String strIntern = ((String) objArr[0]).intern();
                    if (str == null) {
                        h = (o + 101) % 128;
                        str = ResidentOffersDataFactory.EMPTY_STRING;
                    }
                    contentValues.put(strIntern, str);
                    Object[] objArr2 = new Object[1];
                    k((byte) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 31), 16 - KeyEvent.normalizeMetaState(0), "\t\u0019\u0007'\u0012\u001e\u000f\")\u0012\b \u000f\t\r ", objArr2);
                    contentValues.put(((String) objArr2[0]).intern(), jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
                    Intrinsics.checkNotNull(writableDatabase);
                    c.b.C0085e c0085e = c.b.C0085e.e;
                    String strA = c.b.C0085e.a(this.a);
                    if (writableDatabase == null) {
                        writableDatabase.insert(strA, null, contentValues);
                    } else {
                        SQLiteInstrumentation.insert(writableDatabase, strA, (String) null, contentValues);
                    }
                    StringBuilder sb = new StringBuilder();
                    Object[] objArr3 = new Object[1];
                    l(Color.green(0) + 21, (char) (45169 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), 2 - View.getDefaultSize(0, 0), objArr3);
                    sb.append(((String) objArr3[0]).intern());
                    sb.append(c.b.C0085e.a(this.a));
                    String string = sb.toString();
                    Cursor cursorRawQuery = writableDatabase == null ? writableDatabase.rawQuery(string, null) : SQLiteInstrumentation.rawQuery(writableDatabase, string, (String[]) null);
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.moveToFirst();
                        } catch (SQLException e) {
                            cursor = cursorRawQuery;
                            e = e;
                            c(cursor, e);
                            if (cursor != null) {
                                cursor.close();
                            } else {
                                o = (h + 23) % 128;
                            }
                        } catch (OutOfMemoryError unused) {
                            cursor = cursorRawQuery;
                            Log4KeysLogger log4KeysLogger = this.b;
                            Object[] objArr4 = new Object[1];
                            l((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 40, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), View.getDefaultSize(0, 0) + 23, objArr4);
                            log4KeysLogger.error(((String) objArr4[0]).intern());
                            if (cursor != null) {
                                cursor.close();
                            }
                        } catch (Throwable th2) {
                            cursor = cursorRawQuery;
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            this.e.close();
                            throw th;
                        }
                    }
                    if (cursorRawQuery != null) {
                        int i3 = h + 71;
                        o = i3 % 128;
                        i2 = i3 % 2 == 0 ? cursorRawQuery.getInt(1) : cursorRawQuery.getInt(0);
                    }
                    if (cursorRawQuery != null) {
                        int i4 = o + 25;
                        h = i4 % 128;
                        if (i4 % 2 != 0) {
                            cursorRawQuery.close();
                            throw null;
                        }
                        cursorRawQuery.close();
                    } else {
                        o = (h + 79) % 128;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (SQLException e2) {
                e = e2;
            } catch (OutOfMemoryError unused2) {
            }
            this.e.close();
        } catch (Throwable th4) {
            throw th4;
        }
        return i2;
    }

    @Override // com.assaabloy.mobilekeys.api.analytics.c.h.d
    @NotNull
    public final synchronized com.assaabloy.mobilekeys.api.analytics.c.b.b e(int i2) {
        ArrayList arrayList;
        String[] strArr;
        long j2;
        int columnIndex;
        int i3;
        try {
            arrayList = new ArrayList();
            JSONObject[] jSONObjectArr = new JSONObject[0];
            strArr = new String[0];
            Cursor cursorRawQuery = null;
            try {
                try {
                    SQLiteDatabase readableDatabase = this.e.getReadableDatabase();
                    StringBuilder sb = new StringBuilder();
                    j2 = 0;
                    try {
                        Object[] objArr = new Object[1];
                        k((byte) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 8), 13 - ExpandableListView.getPackedPositionChild(0L), "\u0016\u0017\u0001\u001b0\u0018\u001e(\u001c\f\u0019 /(", objArr);
                        sb.append(((String) objArr[0]).intern());
                        c.b.C0085e c0085e = c.b.C0085e.e;
                        sb.append(c.b.C0085e.a(this.a));
                        Object[] objArr2 = new Object[1];
                        k((byte) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 123), KeyEvent.getDeadChar(0, 0) + 7, "\"\u0005/)\u0006\"㘵", objArr2);
                        sb.append(((String) objArr2[0]).intern());
                        sb.append(i2);
                        StringBuffer stringBuffer = new StringBuffer(sb.toString());
                        Intrinsics.checkNotNull(readableDatabase);
                        String string = stringBuffer.toString();
                        cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(string, null) : SQLiteInstrumentation.rawQuery(readableDatabase, string, (String[]) null);
                        while (true) {
                            Intrinsics.checkNotNull(cursorRawQuery);
                            if (!cursorRawQuery.moveToNext()) {
                                break;
                            }
                            int i4 = o + 77;
                            h = i4 % 128;
                            if (i4 % 2 != 0) {
                                Object[] objArr3 = new Object[1];
                                k((byte) (((Process.getThreadPriority(0) / 76) / 10) + 38), Color.red(0) * 3, "\u001d\u000b㘻", objArr3);
                                columnIndex = cursorRawQuery.getColumnIndex(((String) objArr3[0]).intern());
                                i3 = columnIndex >= 0 ? cursorRawQuery.getInt(columnIndex) : 1;
                            } else {
                                Object[] objArr4 = new Object[1];
                                k((byte) (((Process.getThreadPriority(0) + 20) >> 6) + 61), 3 - Color.red(0), "\u001d\u000b㘻", objArr4);
                                columnIndex = cursorRawQuery.getColumnIndex(((String) objArr4[0]).intern());
                                if (columnIndex < 0) {
                                    i3 = 0;
                                }
                            }
                            Object[] objArr5 = new Object[1];
                            l((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1, (char) ((Process.myTid() >> 22) + 56769), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1, objArr5);
                            int columnIndex2 = cursorRawQuery.getColumnIndex(((String) objArr5[0]).intern());
                            String string2 = ResidentOffersDataFactory.EMPTY_STRING;
                            if (columnIndex2 >= 0) {
                                h = (o + 21) % 128;
                                string2 = cursorRawQuery.getString(columnIndex2);
                                Intrinsics.checkNotNullExpressionValue(string2, ResidentOffersDataFactory.EMPTY_STRING);
                            }
                            Object[] objArr6 = new Object[1];
                            k((byte) (31 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), 16 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), "\t\u0019\u0007'\u0012\u001e\u000f\")\u0012\b \u000f\t\r ", objArr6);
                            int columnIndex3 = cursorRawQuery.getColumnIndex(((String) objArr6[0]).intern());
                            Object[] objArr7 = new Object[1];
                            l((ViewConfiguration.getTouchSlop() >> 8) + 2, (char) (ViewConfiguration.getEdgeSlop() >> 16), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 62, objArr7);
                            String strIntern = ((String) objArr7[0]).intern();
                            if (columnIndex3 >= 0) {
                                h = (o + 95) % 128;
                                strIntern = cursorRawQuery.getString(columnIndex3);
                                Intrinsics.checkNotNullExpressionValue(strIntern, ResidentOffersDataFactory.EMPTY_STRING);
                            }
                            if (!Intrinsics.areEqual(string2, ResidentOffersDataFactory.EMPTY_STRING)) {
                                o = (h + 27) % 128;
                                strArr = (String[]) ArraysKt.plus(strArr, string2);
                            }
                            Object[] objArr8 = new Object[1];
                            l((ViewConfiguration.getWindowTouchSlop() >> 8) + 2, (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 62 - View.resolveSizeAndState(0, 0, 0), objArr8);
                            if (!Intrinsics.areEqual(strIntern, ((String) objArr8[0]).intern())) {
                                JSONObject[] jSONObjectArr2 = (JSONObject[]) ArraysKt.plus(jSONObjectArr, new JSONObject(strIntern));
                                try {
                                    arrayList.add(new com.assaabloy.mobilekeys.api.analytics.c.b.c(new JSONObject(strIntern), i3, string2));
                                    jSONObjectArr = jSONObjectArr2;
                                } catch (SQLException e) {
                                    e = e;
                                    jSONObjectArr = jSONObjectArr2;
                                    Log4KeysLogger log4KeysLogger = this.b;
                                    Object[] objArr9 = new Object[1];
                                    l((SystemClock.uptimeMillis() > j2 ? 1 : (SystemClock.uptimeMillis() == j2 ? 0 : -1)) + 38, (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 2720), 64 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr9);
                                    log4KeysLogger.error(((String) objArr9[0]).intern(), (Throwable) e);
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    this.e.close();
                                    String string3 = JSONArrayInstrumentation.toString(new JSONArray(jSONObjectArr));
                                    Intrinsics.checkNotNullExpressionValue(string3, ResidentOffersDataFactory.EMPTY_STRING);
                                    return new com.assaabloy.mobilekeys.api.analytics.c.b.b(arrayList, string3, strArr);
                                }
                            }
                        }
                        cursorRawQuery.close();
                    } catch (SQLException e2) {
                        e = e2;
                    }
                } catch (SQLException e3) {
                    e = e3;
                    j2 = 0;
                }
                this.e.close();
                String string4 = JSONArrayInstrumentation.toString(new JSONArray(jSONObjectArr));
                Intrinsics.checkNotNullExpressionValue(string4, ResidentOffersDataFactory.EMPTY_STRING);
            } catch (Throwable th2) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                this.e.close();
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return new com.assaabloy.mobilekeys.api.analytics.c.b.b(arrayList, string4, strArr);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ed A[Catch: all -> 0x001b, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0011, B:13:0x0082, B:30:0x00b4, B:32:0x00bb, B:35:0x00c8, B:48:0x00e6, B:50:0x00ed, B:51:0x00f0, B:39:0x00d5, B:41:0x00dc), top: B:57:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:60:? A[Catch: all -> 0x001b, SYNTHETIC, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0011, B:13:0x0082, B:30:0x00b4, B:32:0x00bb, B:35:0x00c8, B:48:0x00e6, B:50:0x00ed, B:51:0x00f0, B:39:0x00d5, B:41:0x00dc), top: B:57:0x0001 }] */
    @Override // com.assaabloy.mobilekeys.api.analytics.c.h.d
    public final synchronized void a(@NotNull String[] strArr) {
        SQLException sQLException;
        Cursor cursor;
        Throwable th2;
        Cursor cursorRawQuery;
        h = (o + 105) % 128;
        Intrinsics.checkNotNullParameter(strArr, ResidentOffersDataFactory.EMPTY_STRING);
        if (strArr.length == 0) {
            o = (h + 91) % 128;
            return;
        }
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase writableDatabase = this.e.getWritableDatabase();
                StringBuilder sb = new StringBuilder();
                sb.append(this.d);
                c.b.C0085e c0085e = c.b.C0085e.e;
                sb.append(c.b.C0085e.a(this.a));
                Object[] objArr = new Object[1];
                k((byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 98), 14 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), "\u001e\f+\u001d\u000f\u0019\u001d\f\f\u001f\u00060\u001f\u0013", objArr);
                sb.append(((String) objArr[0]).intern());
                sb.append(ArraysKt.joinToString$default(strArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, d.b, 31, (Object) null));
                sb.append(')');
                StringBuffer stringBuffer = new StringBuffer(sb.toString());
                if (writableDatabase != null) {
                    int i2 = o + 91;
                    h = i2 % 128;
                    if (i2 % 2 != 0) {
                        SQLiteInstrumentation.rawQuery(writableDatabase, stringBuffer.toString(), (String[]) null);
                        throw null;
                    }
                    cursorRawQuery = SQLiteInstrumentation.rawQuery(writableDatabase, stringBuffer.toString(), (String[]) null);
                } else {
                    cursorRawQuery = null;
                }
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.moveToFirst();
                    } catch (SQLException e) {
                        cursor = cursorRawQuery;
                        sQLException = e;
                        try {
                            c(null, sQLException);
                            this.e.close();
                            if (cursor != null) {
                                cursor.close();
                                return;
                            }
                            return;
                        } catch (Throwable th3) {
                            th2 = th3;
                            cursor2 = cursor;
                            this.e.close();
                            if (cursor2 != null) {
                                throw th2;
                            }
                            cursor2.close();
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        cursor2 = cursorRawQuery;
                        th2 = th;
                        this.e.close();
                        if (cursor2 != null) {
                            throw th2;
                        }
                        cursor2.close();
                        throw th2;
                    }
                }
                this.e.close();
                if (cursorRawQuery == null) {
                    h = (o + 89) % 128;
                } else {
                    h = (o + 115) % 128;
                    cursorRawQuery.close();
                }
            } catch (SQLException e2) {
                sQLException = e2;
                cursor = null;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    private static /* synthetic */ void d(c cVar) {
        int i2 = o + 25;
        h = i2 % 128;
        int i3 = i2 % 2;
        c = cVar;
        if (i3 != 0) {
            throw null;
        }
    }

    static void e() {
        f = new char[]{62953, 62964, 62975, 62954, 62961, 62910, 62943, 62933, 62970, 62916, 62967, 62966, 62968, 62962, 62969, 62952, 62951, 62907, 62913, 62959, 62947, 62912, 62934, 62949, 62950, 62940, 62935, 62919, 62957, 62945, 62974, 62948, 62924, 62899, 62944, 62973, 62939, 62905, 62956, 62972, 62942, 62941, 62955, 62946, 62909, 62928, 62971, 62958, 62938};
        i = (char) 49166;
        j = new char[]{10603, 48862, 17633, 54095, 27534, 33759, 6673, 45694, 51906, 25337, 63805, 4511, 43468, 49166, 22586, 61632, 2187, 42842, 16244, 22488, 60941, 1623, 40690, 62604, 25358, 56263, 13259, 43596, 573, 31411, 53926, 18790, 41430, 6556, 28761, 59418, 16571, 47268, 5987, 36646, 59285, 24083, 46602, 11975, 34495, 64890, 21797, 52708, 9243, 39959, 62666, 27799, 56186, 13171, 44031, 940, 31323, 53959, 19082, 41281, 6455, 29174, 62648, 25350, 65056, 27060, 53606, 14631, 41191, 2267, 28765, 55300, 17367, 43835, 4899, 31486, 58031, 19031, 45651, 7641, 34182, 60728, 21756, 48313, 9319, 35848, 63379, 24452, 51030, 12015, 38643, 65124, 26149, 53659, 14743, 41290, 2327, 28858, 55409, 16426, 44016, 5022, 31517};
        g = 3967442810537337723L;
    }
}
