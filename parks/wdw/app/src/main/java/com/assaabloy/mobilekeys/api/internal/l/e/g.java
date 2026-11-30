package com.assaabloy.mobilekeys.api.internal.l.e;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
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
import com.assaabloy.mobilekeys.api.secureelement.AsynchronousUninstallParameters;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementConnection;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionParameters;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.Oid;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class g implements com.assaabloy.mobilekeys.api.internal.l.e.a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;

    @NotNull
    private static final Log4KeysLogger f;
    private static boolean g;
    private static boolean h;
    private static char[] i;
    private static int j;
    private static int l;
    private static int m;
    private static int n;
    private static int o;

    @NotNull
    private Function0<Boolean> a;

    @NotNull
    private final Object b;
    private final int c;
    private final int d;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.l.e.a e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    static final class b extends Lambda implements Function0<Session> {
        private /* synthetic */ SessionParameters a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(SessionParameters sessionParameters) {
            super(0);
            this.a = sessionParameters;
        }

        public final /* synthetic */ Object invoke() {
            return g.d(g.this).b(this.a);
        }
    }

    static final class c extends Lambda implements Function1<ReaderSession, Boolean> {
        public static final c e = new c();

        c() {
            super(1);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            ReaderSession readerSession = (ReaderSession) obj;
            Intrinsics.checkNotNullParameter(readerSession, ResidentOffersDataFactory.EMPTY_STRING);
            return Boolean.valueOf(readerSession.isSessionOpen());
        }
    }

    static final class d extends Lambda implements Function1<Session, Boolean> {
        public static final d b = new d();

        d() {
            super(1);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            Session session = (Session) obj;
            Intrinsics.checkNotNullParameter(session, ResidentOffersDataFactory.EMPTY_STRING);
            return Boolean.valueOf(session.isOpen());
        }
    }

    public static final class e extends Lambda implements Function0<ReaderSession> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static long b;
        private static int e;
        private static int g;
        private static int h;
        private static char i;
        private /* synthetic */ boolean a;
        private /* synthetic */ byte[] c;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(short r6, short r7, short r8) {
            /*
                int r7 = r7 * 3
                int r7 = 1 - r7
                int r6 = r6 + 112
                int r8 = r8 * 3
                int r8 = 4 - r8
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.l.e.g.e.$$c
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r7
                r4 = r2
                goto L24
            L14:
                r3 = r2
            L15:
                int r4 = r3 + 1
                byte r5 = (byte) r6
                r1[r3] = r5
                if (r4 != r7) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                r3 = r0[r8]
            L24:
                int r3 = -r3
                int r6 = r6 + r3
                int r8 = r8 + 1
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.e.g.e.$$e(short, short, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            h = 0;
            g = 1;
            b = -8900013440866552537L;
            e = 739601799;
            i = (char) 28039;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(byte[] bArr, boolean z) {
            super(0);
            this.c = bArr;
            this.a = z;
        }

        @NotNull
        private ReaderSession b() {
            g = (h + 19) % 128;
            ReaderSession readerSessionA = g.d(g.this).a(this.c, this.a);
            int i2 = g + 117;
            h = i2 % 128;
            if (i2 % 2 == 0) {
                return readerSessionA;
            }
            throw null;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] c(android.content.Context r27, int r28, int r29, int r30) {
            /*
                Method dump skipped, instruction units count: 1533
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.e.g.e.c(android.content.Context, int, int, int):java.lang.Object[]");
        }

        private static void f(int i2, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            if (str3 != null) {
                $10 = ($11 + 21) % 128;
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
            int i3 = 2;
            Object obj = null;
            if (str != null) {
                int i4 = $10 + 67;
                $11 = i4 % 128;
                if (i4 % 2 == 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray2 = str.toCharArray();
            } else {
                charArray2 = str;
            }
            char[] cArr2 = charArray2;
            com.e.b.h hVar = new com.e.b.h();
            int length = cArr.length;
            char[] cArr3 = new char[length];
            int length2 = cArr2.length;
            char[] cArr4 = new char[length2];
            int i5 = 0;
            System.arraycopy(cArr, 0, cArr3, 0, length);
            System.arraycopy(cArr2, 0, cArr4, 0, length2);
            cArr3[0] = (char) (cArr3[0] ^ c);
            cArr4[2] = (char) (cArr4[2] + ((char) i2));
            int length3 = charArray3.length;
            char[] cArr5 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                $10 = ($11 + 119) % 128;
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(841 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (ExpandableListView.getPackedPositionForChild(i5, i5) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i5, i5) == 0L ? 0 : -1)) + 17, (char) (59308 - View.resolveSizeAndState(i5, i5, i5)), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i5, i5) + 1200;
                        int iRed = 18 - Color.red(i5);
                        char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                        byte b2 = (byte) ($$d & 1);
                        byte b3 = (byte) (b2 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iRed, scrollBarSize, 1884845281, false, $$e(b2, b3, b3), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                    int i10 = cArr3[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i3] = Integer.valueOf(cArr4[iIntValue]);
                    objArr4[1] = Integer.valueOf(i10);
                    objArr4[i5] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b4 = (byte) i5;
                        byte b5 = b4;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2139 - (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)), 19 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), -668933860, false, $$e(b4, b5, b5), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i11 = cArr3[iIntValue2] * 32718;
                    int i12 = i3;
                    Object[] objArr5 = new Object[i12];
                    objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                    objArr5[0] = Integer.valueOf(i11);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b10 = (byte) 0;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2041 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 20, (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), 1325999519, false, $$e((byte) 9, b10, b10), new Class[]{cls, cls});
                    }
                    cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c2 = hVar.e;
                    cArr3[iIntValue2] = c2;
                    int i13 = hVar.d;
                    cArr5[i13] = (char) (((((long) (c2 ^ charArray3[i13])) ^ (b ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) e) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) i) ^ (-5063132714524906105L)))));
                    hVar.d = i13 + 1;
                    obj = null;
                    i3 = i12;
                    i5 = 0;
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

        static void init$0() {
            $$a = new byte[]{107, 8, -89, -111};
            $$b = 215;
        }

        static void init$1() {
            $$c = new byte[]{127, 82, -5, 64};
            $$d = 87;
        }

        private static void j(short s, short s2, short s3, Object[] objArr) {
            byte[] bArr = $$a;
            int i2 = s * 2;
            int i3 = s3 + 4;
            int i4 = 100 - s2;
            byte[] bArr2 = new byte[1 - i2];
            int i5 = 0 - i2;
            int i10 = -1;
            if (bArr == null) {
                i4 += -i3;
                i3 = i3;
                bArr = bArr;
                i10 = -1;
            }
            while (true) {
                int i11 = i3 + 1;
                int i12 = i10 + 1;
                bArr2[i12] = (byte) i4;
                if (i12 == i5) {
                    objArr[0] = new String(bArr2, 0);
                    return;
                }
                byte[] bArr3 = bArr;
                i4 += -bArr[i11];
                i3 = i11;
                bArr = bArr3;
                i10 = i12;
            }
        }

        public final /* synthetic */ Object invoke() {
            g = (h + 43) % 128;
            ReaderSession readerSessionB = b();
            h = (g + 65) % 128;
            return readerSessionB;
        }
    }

    static final class f extends Lambda implements Function0<Boolean> {
        public static final f e = new f();

        f() {
            super(0);
        }

        public final /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.l.e.g$g, reason: collision with other inner class name */
    static final class C0101g extends Lambda implements Function1<com.assaabloy.mobilekeys.api.internal.l.e, Boolean> {
        public static final C0101g a = new C0101g();

        C0101g() {
            super(1);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((com.assaabloy.mobilekeys.api.internal.l.e) obj, ResidentOffersDataFactory.EMPTY_STRING);
            return Boolean.FALSE;
        }
    }

    static final class h extends Lambda implements Function0<com.assaabloy.mobilekeys.api.internal.l.e> {
        private /* synthetic */ com.assaabloy.mobilekeys.api.internal.l.b c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(com.assaabloy.mobilekeys.api.internal.l.b bVar) {
            super(0);
            this.c = bVar;
        }

        public final /* synthetic */ Object invoke() {
            return g.d(g.this).e(this.c);
        }
    }

    static final class i extends Lambda implements Function0<Boolean> {
        private /* synthetic */ Function1<T, Boolean> b;
        private /* synthetic */ T e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(Function1<? super T, Boolean> function1, T t) {
            super(0);
            this.b = function1;
            this.e = t;
        }

        public final /* bridge */ /* synthetic */ Object invoke() {
            return (Boolean) this.b.invoke(this.e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, int r6, int r7) {
        /*
            int r6 = r6 * 2
            int r6 = r6 + 1
            int r5 = r5 * 2
            int r5 = 4 - r5
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.l.e.g.$$a
            int r7 = r7 * 2
            int r7 = r7 + 103
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r5
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L24:
            r4 = r0[r5]
        L26:
            int r5 = r5 + 1
            int r7 = r7 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.e.g.$$c(byte, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        l = 0;
        n = 1;
        o = 0;
        m = 1;
        b();
        new a((byte) 0);
        try {
            Object[] objArr = {a.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 704, 42 - Color.blue(0), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 4770), -1006623861, false, "b", new Class[]{Class.class});
            }
            f = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            l = (n + 25) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    @JvmOverloads
    private g(@NotNull com.assaabloy.mobilekeys.api.internal.l.e.a aVar, int i2, int i3, @NotNull Object obj) {
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(obj, ResidentOffersDataFactory.EMPTY_STRING);
        this.e = aVar;
        this.c = i2;
        this.d = i3;
        this.b = obj;
        this.a = f.e;
    }

    public static /* synthetic */ Object a(int i2, int i3, int i4, Object[] objArr, int i5, int i10, int i11) {
        int i12 = ~i10;
        int i13 = ~(i12 | i4);
        int i14 = ~(i5 | i4);
        int i15 = ~i5;
        int i16 = ~i4;
        int i17 = i13 | i14 | (~(i15 | i16 | i10));
        int i18 = i13 | (~(i12 | i5)) | i14;
        int i19 = (~(i4 | i10)) | (~(i15 | i4)) | (~(i12 | i16 | i5));
        int i20 = i10 + i5 + i11 + (1880080305 * i2) + (458392769 * i3);
        int i21 = i20 * i20;
        int i22 = ((766573918 * i10) - Integer.MIN_VALUE) + (1582236324 * i5) + (i17 * (-407831203)) + (815662406 * i18) + ((-407831203) * i19) + (1174405120 * i11) + (1711276032 * i2) + ((-973078528) * i3) + (68288512 * i21);
        int i23 = ((i10 * 319678698) - 2002258816) + (i5 * 319678284) + (i17 * 207) + (i18 * (-414)) + (i19 * 207) + (i11 * 319678491) + (i2 * (-161570901)) + (i3 * (-1160779685)) + (i21 * (-1109000192));
        return i22 + ((i23 * i23) * (-1432485888)) != 1 ? d(objArr) : b(objArr);
    }

    public static final /* synthetic */ com.assaabloy.mobilekeys.api.internal.l.e.a d(g gVar) {
        int i2 = (m + 85) % 128;
        o = i2;
        com.assaabloy.mobilekeys.api.internal.l.e.a aVar = gVar.e;
        int i3 = i2 + 39;
        m = i3 % 128;
        if (i3 % 2 != 0) {
            return aVar;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{99, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -46, -111};
        $$b = 159;
    }

    private static void k(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            $11 = ($10 + 111) % 128;
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr = i;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            for (int i3 = 0; i3 < length; i3++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i3])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(((Process.getThreadPriority(0) + 20) >> 6) + 282, (ViewConfiguration.getScrollBarSize() >> 8) + 46, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr2[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(j)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1678, 20 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (Drawable.resolveOpacity(0, 0) + 8384), 716742762, false, $$c(b2, b3, b3), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (h) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr3 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i4 = iVar.a;
                int i5 = iVar.d;
                if (i4 >= i5) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                int i10 = $11 + 5;
                $10 = i10 % 128;
                if (i10 % 2 != 0) {
                    cArr3[i4] = (char) (cArr[bArr[i5 >>> i4] << i2] * iIntValue);
                    Object[] objArr4 = {iVar, iVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Drawable.resolveOpacity(0, 0) + 236, 45 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) ((-16736079) - Color.rgb(0, 0, 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr3[i4] = (char) (cArr[bArr[(i5 - 1) - i4] + i2] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 237, 46 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
        } else {
            if (g) {
                int length3 = charArray.length;
                iVar.d = length3;
                char[] cArr4 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i11 = iVar.a;
                    int i12 = iVar.d;
                    if (i11 >= i12) {
                        break;
                    }
                    int i13 = $11 + 109;
                    $10 = i13 % 128;
                    if (i13 % 2 != 0) {
                        cArr4[i11] = (char) (cArr[charArray[(i12 >> 1) >> i11] * i2] * iIntValue);
                        Object[] objArr6 = {iVar, iVar};
                        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                        if (objE5 == null) {
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 236, 46 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (41137 - Color.green(0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE5).invoke(null, objArr6);
                    } else {
                        cArr4[i11] = (char) (cArr[charArray[(i12 - 1) - i11] - i2] - iIntValue);
                        Object[] objArr7 = {iVar, iVar};
                        Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                        if (objE6 == null) {
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(235 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 46 - Gravity.getAbsoluteGravity(0, 0), (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE6).invoke(null, objArr7);
                    }
                }
                String str4 = new String(cArr4);
                int i14 = $11 + 105;
                $10 = i14 % 128;
                if (i14 % 2 != 0) {
                    throw null;
                }
                objArr[0] = str4;
                return;
            }
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr5 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i15 = iVar.a;
                int i16 = iVar.d;
                if (i15 >= i16) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i15] = (char) (cArr[iArr[(i16 - 1) - i15] - i2] - iIntValue);
                    iVar.a = i15 + 1;
                }
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final Session b(@NotNull SessionParameters sessionParameters) {
        Intrinsics.checkNotNullParameter(sessionParameters, ResidentOffersDataFactory.EMPTY_STRING);
        Session session = (Session) d(new b(sessionParameters), d.b);
        int i2 = o + 73;
        m = i2 % 128;
        if (i2 % 2 != 0) {
            return session;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final byte[] c() {
        o = (m + 55) % 128;
        byte[] bArrC = this.e.c();
        m = (o + 119) % 128;
        return bArrC;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final List<KeyNumber> e(@NotNull Oid oid) {
        o = (m + 67) % 128;
        List<KeyNumber> listD = com.assaabloy.mobilekeys.api.internal.l.e.a.e.d(oid);
        m = (o + 121) % 128;
        return listD;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        g gVar = (g) objArr[0];
        com.assaabloy.mobilekeys.api.internal.l.b bVar = (com.assaabloy.mobilekeys.api.internal.l.b) objArr[1];
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.internal.l.e eVar = (com.assaabloy.mobilekeys.api.internal.l.e) gVar.d(gVar.new h(bVar), C0101g.a);
        int i2 = m + 111;
        o = i2 % 128;
        if (i2 % 2 == 0) {
            return eVar;
        }
        throw null;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        g gVar = (g) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        ReaderSession readerSession = (ReaderSession) gVar.d(gVar.new e(bArr, zBooleanValue), c.e);
        int i2 = m + 65;
        o = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 18 / 0;
        }
        return readerSession;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    public final boolean a() {
        int i2 = m + 95;
        o = i2 % 128;
        int i3 = i2 % 2;
        boolean zA = this.e.a();
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        return zA;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.l.e e(@NotNull com.assaabloy.mobilekeys.api.internal.l.b bVar) {
        Object[] objArr = {this, bVar};
        return (com.assaabloy.mobilekeys.api.internal.l.e) a((int) Process.getStartElapsedRealtime(), Process.myPid(), Thread.currentThread().getPriority(), objArr, 646535353, -646535352, Thread.currentThread().getPriority());
    }

    static void b() {
        i = new char[]{10724, 10714, 10688, 10692, 10647, 10710, 10695, 10691, 10699, 10709, 10698, 10702, 10627, 10718, 10689, 10712, 10625, 10730, 61938, 63389, 10745, 10715, 10708};
        j = 359803319;
        g = true;
        h = true;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    public final void a(@Nullable byte[] bArr) {
        int i2 = o + 91;
        m = i2 % 128;
        if (i2 % 2 == 0) {
            this.e.a(bArr);
            int i3 = 89 / 0;
        } else {
            this.e.a(bArr);
        }
        int i4 = m + 25;
        o = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final SecureElementConnection.UninstallResult d(@Nullable AsynchronousUninstallParameters asynchronousUninstallParameters) {
        m = (o + 77) % 128;
        SecureElementConnection.UninstallResult uninstallResultD = this.e.d(asynchronousUninstallParameters);
        m = (o + 97) % 128;
        return uninstallResultD;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    public final void d(@NotNull String str) {
        int i2 = m + 63;
        o = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            this.e.d(str);
            int i3 = 54 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            this.e.d(str);
        }
        int i4 = m + 13;
        o = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private /* synthetic */ g(com.assaabloy.mobilekeys.api.internal.l.e.a aVar, int i2, int i3, byte b2) {
        this(aVar, i2, i3, new Object());
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final ReaderSession a(@NotNull byte[] bArr, boolean z) {
        Object[] objArr = {this, bArr, Boolean.valueOf(z)};
        return (ReaderSession) a(Process.myTid(), (int) Runtime.getRuntime().totalMemory(), (int) Process.getElapsedCpuTime(), objArr, -765156635, 765156635, Thread.activeCount());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public g(@NotNull com.assaabloy.mobilekeys.api.internal.l.e.a aVar, int i2, int i3) {
        this(aVar, i2, i3, (byte) 0);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
    }

    private final <T> T d(Function0<? extends T> function0, Function1<? super T, Boolean> function1) throws Throwable {
        int i2 = this.c;
        do {
            synchronized (this.b) {
                if (!((Boolean) this.a.invoke()).booleanValue()) {
                    T t = (T) function0.invoke();
                    this.a = new i(function1, t);
                    return t;
                }
                Unit unit = Unit.INSTANCE;
                try {
                    Log4KeysLogger log4KeysLogger = f;
                    Object[] objArr = new Object[1];
                    k(null, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 126, null, "\u0091\u0091\u0091\u0090\u008f\u008e\u0087\u0082\u0082\u0088\u0084\u0085\u008d\u008c\u0084\u008b\u008a\u0085\u0089\u0082\u0088\u0087\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr);
                    log4KeysLogger.debug(((String) objArr[0]).intern());
                    Thread.sleep(this.d);
                } catch (InterruptedException e2) {
                    Log4KeysLogger log4KeysLogger2 = f;
                    Object[] objArr2 = new Object[1];
                    k(null, ExpandableListView.getPackedPositionGroup(0L) + SignalFilter.MAX_RSSI, null, "\u0094\u0093\u0085\u0087\u0082\u0082\u0088\u0084\u0085\u0083\u0089\u0085\u0082\u0088\u008a\u0086\u008f\u0092", objArr2);
                    log4KeysLogger2.warn(((String) objArr2[0]).intern(), (Throwable) e2);
                }
                i2 -= this.d;
            }
        } while (i2 > 0);
        InternalErrorCode internalErrorCode = InternalErrorCode.SDK_BUSY;
        Object[] objArr3 = new Object[1];
        k(null, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + SignalFilter.MAX_RSSI, null, "\u0089\u0082\u0088\u0087\u0087\u0086\u0085\u0084\u0083\u0082\u0081\u0085\u0083\u0089\u0085\u008f\u0083\u008e\u0089\u0097\u0082\u008f\u008f\u0083\u0097\u0085\u008f\u0082\u0087\u0083\u0085\u0083\u0089\u0085\u0096\u0082\u0088\u008e\u0086\u0095", objArr3);
        throw new ApiException(internalErrorCode, ((String) objArr3[0]).intern(), (MobileKeysApiAdditionalErrorCode) null);
    }
}
