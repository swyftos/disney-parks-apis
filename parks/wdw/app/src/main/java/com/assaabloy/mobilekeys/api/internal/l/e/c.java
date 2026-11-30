package com.assaabloy.mobilekeys.api.internal.l.e;

import android.content.Context;
import android.content.ContextWrapper;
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
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.secureelement.AsynchronousUninstallParameters;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementConnection;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementListener;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.seos.access.SeosConnection;
import com.assaabloy.seos.access.SeosOfflineScriptExecutor;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.SessionParameters;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.commands.SelectionCommands;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.util.SeosConstants;
import com.assaabloy.seos.c.h;
import com.assaabloy.seos.c.i;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import com.e.b.q;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class c implements a, SecureElementListener {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static int[] f;
    private static int g;
    private static long h;
    private static int i;
    private static long j;

    @NotNull
    private final com.assaabloy.seos.c.c.d a;

    @NotNull
    private List<? extends SecureElementListener> b;

    @NotNull
    private final Function1<com.assaabloy.mobilekeys.api.securesession.c, Unit> c;

    @NotNull
    private final b d;

    @NotNull
    private final h e;

    public static final class b implements i {
        b() {
        }

        @Override // com.assaabloy.seos.c.i
        public final void a(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(str2, ResidentOffersDataFactory.EMPTY_STRING);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(byte r5, int r6, int r7) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.l.e.c.$$c
            int r6 = 122 - r6
            int r7 = r7 * 4
            int r7 = 4 - r7
            int r5 = r5 * 2
            int r1 = 1 - r5
            byte[] r1 = new byte[r1]
            r2 = 0
            int r5 = 0 - r5
            if (r0 != 0) goto L17
            r4 = r5
            r6 = r7
            r3 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r5) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L23:
            int r3 = r3 + 1
            r4 = r0[r7]
        L27:
            int r7 = r7 + 1
            int r6 = r6 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.e.c.$$g(byte, int, int):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        g = 0;
        i = 1;
        d();
        j = -5399404118773821775L;
        h = -2333434961827439266L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull com.assaabloy.seos.c.c.d dVar, @NotNull SymmetricKey symmetricKey, boolean z, @NotNull Function1<? super com.assaabloy.mobilekeys.api.securesession.c, Unit> function1) {
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(symmetricKey, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(function1, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = dVar;
        this.c = function1;
        this.b = CollectionsKt.emptyList();
        b bVar = new b();
        this.d = bVar;
        this.e = new h(SeosConstants.getSeosAppletAid(), dVar, symmetricKey, bVar, z);
    }

    public static /* synthetic */ Object b(int i2, int i3, int i4, int i5, int i10, Object[] objArr, int i11) {
        int i12 = ~i11;
        int i13 = ~(i12 | i10);
        int i14 = (~(i12 | i2)) | i13;
        int i15 = ~i10;
        int i16 = ~i2;
        int i17 = i14 | (~(i15 | i16 | i11));
        int i18 = ~(i12 | i15 | i16);
        int i19 = i15 | i11;
        int i20 = (~(i2 | i19)) | i18;
        int i21 = (~i19) | i13;
        int i22 = i11 + i10 + i3 + ((-327997910) * i4) + ((-604038433) * i5);
        int i23 = i22 * i22;
        int i24 = ((i11 * 234895570) - 128974848) + (234895570 * i10) + (i17 * 695176798) + (695176798 * i20) + ((-347588399) * i21) + (582483968 * i3) + (36700160 * i4) + ((-297271296) * i5) + (1302134784 * i23);
        int i25 = (i11 * (-238133666)) + 182491156 + (i10 * (-238133666)) + (i17 * (-1294)) + (i20 * (-1294)) + (i21 * 647) + (i3 * (-238134313)) + (i4 * (-1022231738)) + (i5 * 4118089) + (i23 * (-35979264));
        if (i24 + (i25 * i25 * 1404239872) == 1) {
            return d(objArr);
        }
        c cVar = (c) objArr[0];
        i = (g + 35) % 128;
        Iterator<T> it = cVar.b.iterator();
        i = (g + 79) % 128;
        while (it.hasNext()) {
            ((SecureElementListener) it.next()).onSecureElementChange();
        }
        return null;
    }

    static void init$0() {
        $$a = new byte[]{36, -108, -76, SeosApduFactory.INS_AUTHENTICATE};
        $$b = 22;
    }

    static void init$1() {
        $$d = new byte[]{123, 37, 23, 109, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 72, -11, 13, 7, -66, 56, -50, 55, -49, 72, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 62, 8, 9, -12, 16, -1, -10, 14, -59, 72, 4, -16, 22, -8, 13, 4, -8, -3, 19, -66, 63, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 54, 16, -10, 14, 16, -2, -8, -3, 19, -66, 56, -50, 56, -50, 55, -59, 64, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 62, 8, 9, -12, 16, -1, -10, 14, -59, SeosApduFactory.INS_AMR, -59, 55};
        $$e = 60;
    }

    static void init$2() {
        $$c = new byte[]{121, SeosApduFactory.INS_SELECT_ADF, -123, -2};
        $$f = 95;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x013a  */
    /* JADX WARN: Code duplicated, block: B:35:0x013b  */
    private static void k(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        int i3;
        int i4 = $10 + 7;
        int i5 = i4 % 128;
        $11 = i5;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (str != null) {
            $10 = (i5 + 43) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i2;
        int length = cArr.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        while (true) {
            int i10 = jVar.d;
            if (i10 >= cArr.length) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[i10]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    byte b2 = (byte) 0;
                    i3 = -1500649909;
                    byte b3 = b2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 1236, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19, (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 699471353, false, $$g(b2, b3, b3), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i3 = -1500649909;
                }
                jArr[i10] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (j ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSize(0, 0) + 976, 19 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (8784 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 15327058, false, $$g(b4, (byte) (b4 | 57), b4), new Class[]{Object.class, Object.class});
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
        char[] cArr2 = new char[length];
        jVar.d = 0;
        while (true) {
            int i11 = jVar.d;
            if (i11 >= cArr.length) {
                objArr[0] = new String(cArr2);
                return;
            }
            cArr2[i11] = (char) jArr[i11];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                byte b5 = (byte) 0;
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(975 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 19 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (8783 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 15327058, false, $$g(b5, (byte) (b5 | 57), b5), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
    }

    private static void l(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        q qVar = new q();
        char[] cArrA = q.a(h ^ (-8505602535158831873L), charArray, i2);
        qVar.b = 4;
        $10 = ($11 + 47) % 128;
        while (true) {
            int i3 = qVar.b;
            if (i3 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $10 = ($11 + 53) % 128;
            int i4 = i3 - 4;
            qVar.e = i4;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i3] ^ cArrA[i3 % 4]), Long.valueOf(i4), Long.valueOf(h)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1982;
                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 20;
                    char c = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte b2 = (byte) 0;
                    String str$$g = $$g(b2, (byte) (b2 | 14), b2);
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout, iIndexOf, c, 1999382606, false, str$$g, new Class[]{cls, cls, cls});
                }
                cArrA[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2079 - (ViewConfiguration.getPressedStateDuration() >> 16), View.resolveSizeAndState(0, 0, 0) + 20, (char) (View.getDefaultSize(0, 0) + 56878), 1600006126, false, $$g(b3, (byte) (b3 | 15), b3), new Class[]{Object.class, Object.class});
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

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void m(int r7, short r8, short r9, java.lang.Object[] r10) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 1
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.l.e.c.$$a
            int r9 = 105 - r9
            int r8 = r8 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r0
            r5 = r2
            r0 = r9
            r9 = r8
            goto L2d
        L14:
            r3 = r2
        L15:
            int r8 = r8 + 1
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L26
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
            r3 = r5
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.e.c.m(int, short, short, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x001f -> B:11:0x0023). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x001f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void n(short r5, short r6, int r7, java.lang.Object[] r8) {
        /*
            int r5 = 101 - r5
            int r6 = r6 + 4
            int r0 = r7 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.l.e.c.$$d
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L11
            r4 = r5
            r5 = r7
            r3 = r2
            goto L23
        L11:
            r3 = r2
        L12:
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r7) goto L1f
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L1f:
            int r3 = r3 + 1
            r4 = r1[r6]
        L23:
            int r5 = r5 + r4
            int r6 = r6 + 1
            int r5 = r5 + (-3)
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.e.c.n(short, short, int, java.lang.Object[]):void");
    }

    private static void o(int[] iArr, int i2, Object[] objArr) throws Throwable {
        int i3;
        n nVar = new n();
        char[] cArr = new char[4];
        int i4 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = f;
        Class cls = Integer.TYPE;
        int i5 = 16;
        int i10 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i11 = 0;
            i3 = 451735595;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE == null) {
                        byte b2 = (byte) 0;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 2217, 19 - ExpandableListView.getPackedPositionChild(0L), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), -1131886286, false, $$g(b2, (byte) (b2 | 54), b2), new Class[]{cls});
                    }
                    iArr3[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i11++;
                    i4 = i4;
                    i5 = i5;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            iArr2 = iArr3;
        } else {
            i3 = 451735595;
        }
        int i12 = i4;
        int i13 = i5;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = f;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i14 = 0;
            while (i14 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i14])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE2 == null) {
                    byte b3 = (byte) i10;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2216 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), 20 - (KeyEvent.getMaxKeyCode() >> 16), (char) (ImageFormat.getBitsPerPixel(i10) + 1), -1131886286, false, $$g(b3, (byte) (b3 | 54), b3), new Class[]{cls});
                }
                iArr6[i14] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i14++;
                i10 = 0;
            }
            iArr5 = iArr6;
        }
        int i15 = i10;
        System.arraycopy(iArr5, i15, iArr4, i15, length2);
        nVar.d = i15;
        while (true) {
            int i16 = nVar.d;
            if (i16 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            int i17 = iArr[i16];
            char c = (char) (i17 >> 16);
            cArr[i15] = c;
            char c2 = (char) i17;
            cArr[1] = c2;
            char c3 = (char) (iArr[i16 + 1] >> 16);
            cArr[i12] = c3;
            char c4 = (char) iArr[i16 + 1];
            cArr[3] = c4;
            nVar.e = (c << 16) + c2;
            nVar.b = (c3 << 16) + c4;
            n.a(iArr4);
            int i18 = 0;
            while (i18 < i13) {
                int i19 = nVar.e ^ iArr4[i18];
                nVar.e = i19;
                int iD = n.d(i19);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[i12] = nVar;
                objArr4[1] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    byte b4 = (byte) 0;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (Process.myTid() >> 22), 17 - ExpandableListView.getPackedPositionChild(0L), (char) (KeyEvent.getMaxKeyCode() >> 16), -1545368315, false, $$g(b4, (byte) (b4 | 56), b4), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i18++;
                i13 = 16;
            }
            int i20 = nVar.e;
            int i21 = nVar.b;
            nVar.e = i21;
            nVar.b = i20;
            int i22 = i20 ^ iArr4[16];
            nVar.b = i22;
            int i23 = iArr4[17] ^ i21;
            nVar.e = i23;
            cArr[0] = (char) (i23 >>> 16);
            cArr[1] = (char) i23;
            cArr[i12] = (char) (i22 >>> 16);
            cArr[3] = (char) i22;
            n.a(iArr4);
            int i24 = nVar.d;
            cArr2[i24 * 2] = cArr[0];
            cArr2[(i24 * 2) + 1] = cArr[1];
            cArr2[(i24 * 2) + 2] = cArr[i12];
            cArr2[(i24 * 2) + 3] = cArr[3];
            int i25 = i12;
            Object[] objArr5 = new Object[i25];
            objArr5[1] = nVar;
            objArr5[0] = nVar;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                i13 = 16;
                byte b5 = (byte) 0;
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1198, Color.blue(0) + 18, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), -898472669, false, $$g(b5, (byte) (b5 | 55), b5), new Class[]{Object.class, Object.class});
            } else {
                i13 = 16;
            }
            ((Method) objE4).invoke(null, objArr5);
            i12 = i25;
            i15 = 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final ReaderSession a(@NotNull byte[] bArr, boolean z) {
        com.assaabloy.seos.c.n nVar;
        i = (g + 33) % 128;
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        if (z) {
            i = (g + 99) % 128;
            nVar = com.assaabloy.seos.c.n.d;
        } else {
            nVar = com.assaabloy.seos.c.n.b;
            i = (g + 39) % 128;
        }
        com.assaabloy.mobilekeys.api.internal.l.e.b bVar = new com.assaabloy.mobilekeys.api.internal.l.e.b(this.e, this.a, this, this.c, nVar);
        bVar.d(bArr);
        return bVar;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final byte[] c() {
        i = (g + 49) % 128;
        byte[] seosAppletAid = SeosConstants.getSeosAppletAid();
        Intrinsics.checkNotNullExpressionValue(seosAppletAid, ResidentOffersDataFactory.EMPTY_STRING);
        int i2 = g + 41;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            return seosAppletAid;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0829  */
    /* JADX WARN: Code duplicated, block: B:102:0x082f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0836  */
    /* JADX WARN: Code duplicated, block: B:107:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:109:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:114:0x0924  */
    /* JADX WARN: Code duplicated, block: B:115:0x095e  */
    /* JADX WARN: Code duplicated, block: B:121:0x097d  */
    /* JADX WARN: Code duplicated, block: B:123:0x09ed  */
    /* JADX WARN: Code duplicated, block: B:126:0x0a31  */
    /* JADX WARN: Code duplicated, block: B:128:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:130:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0b2e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x0b30  */
    /* JADX WARN: Code duplicated, block: B:135:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0b49  */
    /* JADX WARN: Code duplicated, block: B:139:0x0b57  */
    /* JADX WARN: Code duplicated, block: B:142:0x0b78 A[Catch: all -> 0x0d4f, TryCatch #5 {all -> 0x0d4f, blocks: (B:140:0x0b59, B:142:0x0b78, B:143:0x0bb5), top: B:187:0x0b59 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0bc8  */
    /* JADX WARN: Code duplicated, block: B:151:0x0c21  */
    /* JADX WARN: Code duplicated, block: B:155:0x0c6b  */
    /* JADX WARN: Code duplicated, block: B:157:0x0d0a  */
    /* JADX WARN: Code duplicated, block: B:166:0x0d58  */
    /* JADX WARN: Code duplicated, block: B:170:0x0d61  */
    /* JADX WARN: Code duplicated, block: B:48:0x031e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0390  */
    /* JADX WARN: Code duplicated, block: B:60:0x049d  */
    /* JADX WARN: Code duplicated, block: B:62:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x0514  */
    /* JADX WARN: Code duplicated, block: B:69:0x0550  */
    /* JADX WARN: Code duplicated, block: B:74:0x0577  */
    /* JADX WARN: Code duplicated, block: B:78:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:79:0x0638  */
    /* JADX WARN: Code duplicated, block: B:82:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:91:0x07d7 A[PHI: r9
  0x07d7: PHI (r9v45 java.lang.Object[]) = (r9v17 java.lang.Object[]), (r9v46 java.lang.Object[]) binds: [B:106:0x08b1, B:90:0x0769] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x07db  */
    /* JADX WARN: Code duplicated, block: B:94:0x0819  */
    /* JADX WARN: Code duplicated, block: B:96:0x081d  */
    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    public final void d(@NotNull String str) throws Throwable {
        int i2;
        Object[] objArr;
        Object objE;
        char c;
        long j2;
        int length;
        Object[] objArr2;
        Object objE2;
        char c2;
        Object objE3;
        int i3;
        int i4;
        int i5;
        Object objE4;
        long j3;
        char c3;
        Context applicationContext;
        int length2;
        Object[] objArr3;
        Object objE5;
        Object objE6;
        Object objE7;
        long j4;
        int length3;
        Object objE8;
        Object[] objArr4;
        Object objE9;
        Object objE10;
        int i10;
        Object objE11;
        char c4;
        Object[] objArr5 = new Object[1];
        k("串\ue22f콊\ua879閟纴寞䝉‣൚\uf638펠벡駶蔖渪䭙㑒ᆒ華\ue7e3쌆", 6948 - ((byte) KeyEvent.getModifierMetaStateMask()), objArr5);
        String strIntern = ((String) objArr5[0]).intern();
        Object[] objArr6 = new Object[1];
        l("\u0dfbඞ邭ꖙᙓ\ue960\ueb0c嚺竀褠輘⧵삖꾨障䍟븞쐠\uf011", (Process.myTid() >> 22) + 1, objArr6);
        String strIntern2 = ((String) objArr6[0]).intern();
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE12 == null) {
            int i11 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1105;
            int iMyPid = (Process.myPid() >> 22) + 18;
            char scrollBarFadeDuration = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 3186);
            byte b2 = (byte) 0;
            byte b3 = (byte) (b2 - 1);
            Object[] objArr7 = new Object[1];
            m(b2, b3, (byte) (b3 & 8), objArr7);
            objE12 = com.assaabloy.mobilekeys.api.internal.e.a(i11, iMyPid, scrollBarFadeDuration, -335408735, false, (String) objArr7[0], null);
        }
        long j5 = ((Field) objE12).getLong(null);
        Class cls = Integer.TYPE;
        if (j5 == -1 || j5 + 2002 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            i2 = 2;
            Object[] objArr8 = new Object[1];
            k("串\ud8e3뫒鲭纯傀㉶ᐕ\uf64d젥ꨎ豉濉䇒⎮֪\ue782르魲絖弄ㄑጐ\uf2ee퓝뛁", 8680 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr8);
            Class<?> cls2 = Class.forName(((String) objArr8[0]).intern());
            Object[] objArr9 = new Object[1];
            k("龜嚺Ꙁ\uf617䞭靝\ue712㒈葌퐗▦畔씃ኪ扊눈λ卑", 44970 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr9);
            Context applicationContext2 = (Context) cls2.getMethod(((String) objArr9[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                int i12 = i + 43;
                g = i12 % 128;
                if (i12 % 2 != 0) {
                    throw null;
                }
                if ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) {
                    applicationContext2 = null;
                } else {
                    applicationContext2 = applicationContext2.getApplicationContext();
                    g = (i + 15) % 128;
                }
            }
            int length4 = str != null ? str.length() : 0;
            g = (i + 51) % 128;
            try {
                Object[] objArr10 = {applicationContext2, Integer.valueOf(length4), 0, -2146783070};
                Object[] objArr11 = new Object[1];
                k("龜汀펟䚫갩፠蛕\uec08卝욥ⷦ録ڙ涅팍䙤궻წ蘌\ued94僛옠\u2d73邪؟洙킞䟢괽ၺ蟇\ued1f倪잀⫦違ߌ櫼퀲䝹ꪌဆ蝘\uea8e凥윹", 38219 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr11);
                Class<?> cls3 = Class.forName(((String) objArr11[0]).intern());
                byte b4 = $$d[5];
                byte b5 = (byte) (b4 - 1);
                Object[] objArr12 = new Object[1];
                n(b4, b5, b5, objArr12);
                String str2 = (String) objArr12[0];
                Object[] objArr13 = new Object[1];
                o(new int[]{150557132, 615216966, -873048581, 1269391052, 1177584938, 201848311, -304967859, -2043681156, 1976924047, 1505896063, 1396674048, -1058004651}, View.resolveSizeAndState(0, 0, 0) + 23, objArr13);
                objArr = (Object[]) cls3.getMethod(str2, Class.forName((String) objArr13[0]), cls, cls, cls).invoke(null, objArr10);
                if (applicationContext2 != null) {
                    Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE13 == null) {
                        int tapTimeout = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                        int deadChar = KeyEvent.getDeadChar(0, 0) + 18;
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 3187);
                        byte b10 = (byte) 0;
                        byte b11 = (byte) (b10 - 1);
                        Object[] objArr14 = new Object[1];
                        m(b10, b11, (byte) (b11 & 5), objArr14);
                        objE13 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout, deadChar, cLastIndexOf, -319531486, false, (String) objArr14[0], null);
                    }
                    ((Field) objE13).set(null, objArr);
                    try {
                        Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE14 == null) {
                            int iIndexOf = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 18;
                            char c5 = (char) (3187 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                            byte b12 = (byte) 0;
                            byte b13 = (byte) (b12 - 1);
                            Object[] objArr15 = new Object[1];
                            m(b12, b13, (byte) (b13 & 8), objArr15);
                            objE14 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, longPressTimeout, c5, -335408735, false, (String) objArr15[0], null);
                        }
                        ((Field) objE14).set(null, lValueOf);
                    } catch (Exception unused) {
                        throw new RuntimeException();
                    }
                }
                if (((int[]) objArr[0])[0] == ((int[]) objArr[1])[0]) {
                    throw null;
                }
                Object[] objArr16 = new Object[4];
                objArr16[0] = new int[]{i};
                objArr16[1] = new int[]{i};
                objArr16[3] = new int[1];
                int i13 = ((int[]) objArr[3])[0];
                int i14 = ((int[]) objArr[0])[0];
                int i15 = ((int[]) objArr[1])[0];
                objArr16[i2] = (String) objArr[i2];
                int iIdentityHashCode = System.identityHashCode(this);
                int i16 = i13 + (-1225321568) + (((~((-1068140661) | iIdentityHashCode)) | 731908144) * 345) + (((~((-1068140661) | (~iIdentityHashCode))) | (-1072335360)) * 345) + ((~(iIdentityHashCode | (-731908145))) * 345);
                int i17 = (i16 << 13) ^ i16;
                int i18 = i17 ^ (i17 >>> 17);
                ((int[]) objArr16[3])[0] = i18 ^ (i18 << 5);
                objE = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                c = 17;
                if (objE == null) {
                    int i19 = 1106 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                    int gidForName = 17 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                    char c10 = (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 3185);
                    byte b14 = (byte) 0;
                    byte b15 = (byte) (b14 - 1);
                    Object[] objArr17 = new Object[1];
                    m(b14, b15, (byte) (b15 & 6), objArr17);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i19, gidForName, c10, -320442717, false, (String) objArr17[0], null);
                }
                j2 = ((Field) objE).getLong(null);
                if (j2 != -1 || j2 + 1964 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    c = 17;
                    if (str != null) {
                        g = (i + 119) % 128;
                        length = str.length();
                    } else {
                        length = 0;
                    }
                    Object[] objArr18 = new Object[i2];
                    objArr18[1] = 1192958522;
                    objArr18[0] = Integer.valueOf(length);
                    byte[] bArr = $$d;
                    byte b16 = (byte) (-bArr[109]);
                    Object[] objArr19 = new Object[1];
                    n(b16, (byte) (b16 - 2), bArr[2], objArr19);
                    Class<?> cls4 = Class.forName((String) objArr19[0]);
                    byte b17 = bArr[5];
                    Object[] objArr20 = new Object[1];
                    n((byte) (b17 - 1), bArr[2], (byte) (b17 - 1), objArr20);
                    objArr2 = (Object[]) cls4.getMethod((String) objArr20[0], cls, cls).invoke(null, objArr18);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE2 == null) {
                        int iIndexOf2 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                        int i20 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 17;
                        char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 3187);
                        byte b18 = (byte) 0;
                        byte b19 = (byte) (b18 - 1);
                        c2 = 6;
                        Object[] objArr21 = new Object[1];
                        m(b18, b19, (byte) (b19 + 1), objArr21);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, i20, cIndexOf, -323822119, false, (String) objArr21[0], null);
                    } else {
                        c2 = 6;
                    }
                    ((Field) objE2).set(null, objArr2);
                    try {
                        Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                        if (objE3 == null) {
                            int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1105;
                            int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                            char threadPriority = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 3186);
                            byte b20 = (byte) 0;
                            byte b21 = (byte) (b20 - 1);
                            Object[] objArr22 = new Object[1];
                            m(b20, b21, (byte) (b21 & 6), objArr22);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity, iLastIndexOf, threadPriority, -320442717, false, (String) objArr22[0], null);
                        }
                        ((Field) objE3).set(null, lValueOf2);
                    } catch (Exception unused2) {
                        throw new RuntimeException();
                    }
                } else {
                    Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE15 == null) {
                        int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1106;
                        int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 18;
                        char cAxisFromString = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 3187);
                        byte b22 = (byte) 0;
                        byte b23 = (byte) (b22 - 1);
                        Object[] objArr23 = new Object[1];
                        m(b22, b23, (byte) (b23 + 1), objArr23);
                        objE15 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf2, iIndexOf3, cAxisFromString, -323822119, false, (String) objArr23[0], null);
                    }
                    Object[] objArr24 = (Object[]) ((Field) objE15).get(null);
                    objArr2 = new Object[4];
                    objArr2[0] = new int[]{i};
                    objArr2[1] = new int[]{i};
                    objArr2[3] = new int[1];
                    int i21 = ((int[]) objArr24[0])[0];
                    int i22 = ((int[]) objArr24[1])[0];
                    objArr2[i2] = (String) objArr24[i2];
                    int i23 = ~Process.myPid();
                    int i24 = (-1134651068) + (((~(i23 | 847147535)) | 83888480) * (-160)) + (((~(i23 | 119434090)) | 847147535) * 160) + 1192958522;
                    int i25 = (i24 << 13) ^ i24;
                    int i26 = i25 ^ (i25 >>> 17);
                    ((int[]) objArr2[3])[0] = i26 ^ (i26 << 5);
                    c2 = 6;
                }
                i3 = ((int[]) objArr2[1])[0];
                i4 = ((int[]) objArr2[0])[0];
                if (i4 == i3) {
                    g = (i + 67) % 128;
                    Object[] objArr25 = {new int[]{i}, new int[]{i}, str, new int[1]};
                    int i27 = ((int[]) objArr2[3])[0];
                    int i28 = ((int[]) objArr2[0])[0];
                    int i29 = ((int[]) objArr2[1])[0];
                    String str3 = (String) objArr2[2];
                    int i30 = ~(System.identityHashCode(this) | 135837364);
                    int i31 = i27 + (((2103062236 + (((-591876081) | i30) * (-220))) + ((i30 | (-727711733)) * 220)) - 1556276424);
                    int i32 = (i31 << 13) ^ i31;
                    int i33 = i32 ^ (i32 >>> 17);
                    ((int[]) objArr25[3])[0] = i33 ^ (i33 << 5);
                    i5 = 0;
                } else {
                    new ArrayList().add((String) objArr2[2]);
                    int[] iArr = new int[i4];
                    int i34 = i4 - 1;
                    iArr[i34] = 1;
                    Toast.makeText((Context) null, iArr[((i4 * i34) % 2) - 1], 1).show();
                    Object[] objArr26 = {new int[]{i}, new int[]{i}, str, new int[1]};
                    int i35 = ((int[]) objArr2[3])[0];
                    int i36 = ((int[]) objArr2[0])[0];
                    int i37 = ((int[]) objArr2[1])[0];
                    String str4 = (String) objArr2[2];
                    int iActiveCount = Thread.activeCount();
                    int i38 = i35 + (((~(803733229 | iActiveCount)) | 4588616) * 449) + 1001070978 + (((~((~iActiveCount) | 803733229)) | 4588616) * 449);
                    int i39 = (i38 << 13) ^ i38;
                    int i40 = i39 ^ (i39 >>> 17);
                    i5 = 0;
                    ((int[]) objArr26[3])[0] = i40 ^ (i40 << 5);
                }
                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                if (objE4 == null) {
                    int iCombineMeasuredStates = 1105 - View.combineMeasuredStates(i5, i5);
                    int absoluteGravity = Gravity.getAbsoluteGravity(i5, i5) + 18;
                    char bitsPerPixel = (char) (3185 - ImageFormat.getBitsPerPixel(i5));
                    byte b24 = (byte) i5;
                    byte b25 = (byte) (b24 - 1);
                    Object[] objArr27 = new Object[1];
                    m(b24, b25, (byte) (b25 & 7), objArr27);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates, absoluteGravity, bitsPerPixel, -334464736, false, (String) objArr27[i5], null);
                }
                j3 = ((Field) objE4).getLong(null);
                c3 = '\t';
                if (j3 != -1 || j3 + 2021 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object[] objArr28 = new Object[1];
                    k("串\ud8e3뫒鲭纯傀㉶ᐕ\uf64d젥ꨎ豉濉䇒⎮֪\ue782르魲絖弄ㄑጐ\uf2ee퓝뛁", (ViewConfiguration.getTouchSlop() >> 8) + 8681, objArr28);
                    Class<?> cls5 = Class.forName(((String) objArr28[0]).intern());
                    Object[] objArr29 = new Object[1];
                    k("龜嚺Ꙁ\uf617䞭靝\ue712㒈葌퐗▦畔씃ኪ扊눈λ卑", 44971 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr29);
                    applicationContext = (Context) cls5.getMethod(((String) objArr29[0]).intern(), null).invoke(null, null);
                    if (applicationContext != null) {
                        if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = applicationContext.getApplicationContext();
                        } else {
                            applicationContext = null;
                        }
                    }
                    if (str != null) {
                        length2 = str.length();
                    } else {
                        length2 = 0;
                    }
                    Object[] objArr30 = {applicationContext, Integer.valueOf(length2), 1656540070};
                    byte[] bArr2 = $$d;
                    Object[] objArr31 = new Object[1];
                    n((byte) (-bArr2[109]), bArr2[2], (byte) (-bArr2[25]), objArr31);
                    Class<?> cls6 = Class.forName((String) objArr31[0]);
                    Object[] objArr32 = new Object[1];
                    n(bArr2[9], bArr2[c], (byte) (bArr2[5] - 1), objArr32);
                    String str5 = (String) objArr32[0];
                    Object[] objArr33 = new Object[1];
                    o(new int[]{150557132, 615216966, -873048581, 1269391052, 1177584938, 201848311, -304967859, -2043681156, 1976924047, 1505896063, 1396674048, -1058004651}, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 24, objArr33);
                    objArr3 = (Object[]) cls6.getMethod(str5, Class.forName((String) objArr33[0]), cls, cls).invoke(null, objArr30);
                    if (applicationContext != null) {
                        i = (g + 27) % 128;
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                        if (objE5 == null) {
                            int scrollBarFadeDuration2 = 1105 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                            int windowTouchSlop = 18 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                            char keyRepeatTimeout = (char) (3186 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                            byte b26 = (byte) 0;
                            Object[] objArr34 = new Object[1];
                            m(b26, (byte) (b26 - 1), (byte) $$a.length, objArr34);
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration2, windowTouchSlop, keyRepeatTimeout, -319111259, false, (String) objArr34[0], null);
                        }
                        ((Field) objE5).set(null, objArr3);
                        try {
                            Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                            if (objE6 == null) {
                                int iIndexOf4 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                                int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 18;
                                char c11 = (char) (3186 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)));
                                byte b27 = (byte) 0;
                                byte b28 = (byte) (b27 - 1);
                                Object[] objArr35 = new Object[1];
                                m(b27, b28, (byte) (b28 & 7), objArr35);
                                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf4, iNormalizeMetaState, c11, -334464736, false, (String) objArr35[0], null);
                            }
                            ((Field) objE6).set(null, lValueOf3);
                        } catch (Exception unused3) {
                            throw new RuntimeException();
                        }
                    }
                    if (((int[]) objArr3[0])[0] != ((int[]) objArr3[1])[0]) {
                        throw null;
                    }
                    Object[] objArr36 = {new int[]{i}, new int[]{i}, str, new int[1]};
                    int i41 = ((int[]) objArr3[3])[0];
                    int i42 = ((int[]) objArr3[0])[0];
                    int i43 = ((int[]) objArr3[1])[0];
                    String str6 = (String) objArr3[2];
                    int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                    int i44 = i41 + (((~((-134332681) | iMaxMemory)) * 521) - 449428870) + (((~((~iMaxMemory) | (-134332681))) | 593372242) * 521);
                    int i45 = (i44 << 13) ^ i44;
                    int i46 = i45 ^ (i45 >>> 17);
                    ((int[]) objArr36[3])[0] = i46 ^ (i46 << 5);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE7 == null) {
                        int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 1217;
                        int threadPriority2 = 19 - ((Process.getThreadPriority(0) + 20) >> 6);
                        char defaultSize = (char) View.getDefaultSize(0, 0);
                        byte b29 = (byte) 0;
                        byte b30 = (byte) (b29 - 1);
                        Object[] objArr37 = new Object[1];
                        m(b29, b30, (byte) (b30 & 8), objArr37);
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, threadPriority2, defaultSize, 1663354293, false, (String) objArr37[0], null);
                    }
                    j4 = ((Field) objE7).getLong(null);
                    if (j4 != -1) {
                        i = (g + 65) % 128;
                        if (j4 + 1946 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                            objE11 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                            if (objE11 == null) {
                                int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 1217;
                                int i47 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 18;
                                char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                                byte b31 = (byte) 0;
                                Object[] objArr38 = new Object[1];
                                m(b31, (byte) (b31 - 1), (byte) $$a.length, objArr38);
                                objE11 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize, i47, cResolveOpacity, 1662870441, false, (String) objArr38[0], null);
                            }
                            Object[] objArr39 = (Object[]) ((Field) objE11).get(null);
                            objArr4 = new Object[10];
                            objArr4[4] = new int[]{i};
                            objArr4[8] = new int[]{i};
                            objArr4[c3] = new int[1];
                            int i48 = ((int[]) objArr39[4])[0];
                            int i49 = ((int[]) objArr39[8])[0];
                            String str7 = (String) objArr39[5];
                            String str8 = (String) objArr39[3];
                            String str9 = (String) objArr39[7];
                            String str10 = (String) objArr39[1];
                            String str11 = (String) objArr39[0];
                            String str12 = (String) objArr39[c2];
                            String str13 = (String) objArr39[2];
                            objArr4[5] = str7;
                            objArr4[3] = str8;
                            objArr4[7] = str9;
                            objArr4[1] = str10;
                            objArr4[0] = str11;
                            objArr4[c2] = str12;
                            objArr4[2] = str13;
                            int iIdentityHashCode2 = System.identityHashCode(this);
                            int i50 = (((81221298 + ((((~(851947853 | iIdentityHashCode2)) | (-988266366)) | (~(136421173 | iIdentityHashCode2))) * (-744))) + (((~iIdentityHashCode2) | 102661) * 744)) + ((iIdentityHashCode2 | 988266365) * 744)) - 751167384;
                            int i51 = (i50 << 13) ^ i50;
                            int i52 = i51 ^ (i51 >>> 17);
                            ((int[]) objArr4[c3])[0] = i52 ^ (i52 << 5);
                        } else {
                            if (str != null) {
                                i10 = i + 123;
                                g = i10 % 128;
                                if (i10 % 2 != 0) {
                                    length3 = str.length();
                                    int i53 = 50 / 0;
                                } else {
                                    length3 = str.length();
                                }
                                i = (g + 113) % 128;
                            } else {
                                length3 = 0;
                            }
                            try {
                                Object[] objArr40 = {Integer.valueOf(length3), 0, -751167384};
                                objE8 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                                if (objE8 == null) {
                                    int i54 = 1217 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                                    int i55 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                                    char cIndexOf2 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                                    byte b32 = (byte) 0;
                                    byte b33 = (byte) (b32 - 1);
                                    Object[] objArr41 = new Object[1];
                                    m(b32, b33, (byte) (b33 & 7), objArr41);
                                    objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i54, i55, cIndexOf2, -1463968880, false, (String) objArr41[0], new Class[]{cls, cls, cls});
                                }
                                objArr4 = (Object[]) ((Method) objE8).invoke(null, objArr40);
                                objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                                if (objE9 == null) {
                                    int scrollBarFadeDuration3 = 1217 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                                    int i56 = 19 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                                    char c12 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                                    byte b34 = (byte) 0;
                                    Object[] objArr42 = new Object[1];
                                    m(b34, (byte) (b34 - 1), (byte) $$a.length, objArr42);
                                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration3, i56, c12, 1662870441, false, (String) objArr42[0], null);
                                }
                                ((Field) objE9).set(null, objArr4);
                                try {
                                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                                    if (objE10 == null) {
                                        int i57 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                                        int iIndexOf5 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                                        char cIndexOf3 = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                                        byte b35 = (byte) 0;
                                        byte b36 = (byte) (b35 - 1);
                                        Object[] objArr43 = new Object[1];
                                        m(b35, b36, (byte) (b36 & 8), objArr43);
                                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i57, iIndexOf5, cIndexOf3, 1663354293, false, (String) objArr43[0], null);
                                    }
                                    ((Field) objE10).set(null, lValueOf4);
                                } catch (Exception unused4) {
                                    throw new RuntimeException();
                                }
                            } catch (Throwable th2) {
                                Throwable cause = th2.getCause();
                                if (cause == null) {
                                    throw th2;
                                }
                                throw cause;
                            }
                        }
                    } else {
                        if (str != null) {
                            i10 = i + 123;
                            g = i10 % 128;
                            if (i10 % 2 != 0) {
                                length3 = str.length();
                                int i58 = 50 / 0;
                            } else {
                                length3 = str.length();
                            }
                            i = (g + 113) % 128;
                        } else {
                            length3 = 0;
                        }
                        Object[] objArr44 = {Integer.valueOf(length3), 0, -751167384};
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                        if (objE8 == null) {
                            int i59 = 1217 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                            int i510 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                            char cIndexOf4 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                            byte b37 = (byte) 0;
                            byte b38 = (byte) (b37 - 1);
                            Object[] objArr45 = new Object[1];
                            m(b37, b38, (byte) (b38 & 7), objArr45);
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i59, i510, cIndexOf4, -1463968880, false, (String) objArr45[0], new Class[]{cls, cls, cls});
                        }
                        objArr4 = (Object[]) ((Method) objE8).invoke(null, objArr44);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                        if (objE9 == null) {
                            int scrollBarFadeDuration4 = 1217 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                            int i511 = 19 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                            char c13 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                            byte b39 = (byte) 0;
                            Object[] objArr46 = new Object[1];
                            m(b39, (byte) (b39 - 1), (byte) $$a.length, objArr46);
                            objE9 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration4, i511, c13, 1662870441, false, (String) objArr46[0], null);
                        }
                        ((Field) objE9).set(null, objArr4);
                        Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                        if (objE10 == null) {
                            int i512 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                            int iIndexOf6 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                            char cIndexOf5 = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                            byte b310 = (byte) 0;
                            byte b311 = (byte) (b310 - 1);
                            Object[] objArr47 = new Object[1];
                            m(b310, b311, (byte) (b311 & 8), objArr47);
                            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i512, iIndexOf6, cIndexOf5, 1663354293, false, (String) objArr47[0], null);
                        }
                        ((Field) objE10).set(null, lValueOf5);
                    }
                    if (((int[]) objArr4[4])[0] != ((int[]) objArr4[8])[0]) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((String) objArr4[5]);
                        arrayList.add((String) objArr4[3]);
                        arrayList.add((String) objArr4[7]);
                        arrayList.add((String) objArr4[1]);
                        arrayList.add((String) objArr4[0]);
                        arrayList.add((String) objArr4[c2]);
                        arrayList.add((String) objArr4[2]);
                        throw null;
                    }
                    Object[] objArr48 = new Object[10];
                    objArr48[4] = new int[]{i};
                    objArr48[8] = new int[]{i};
                    objArr48[c3] = new int[1];
                    int i60 = ((int[]) objArr4[c3])[0];
                    int i61 = ((int[]) objArr4[4])[0];
                    int i62 = ((int[]) objArr4[8])[0];
                    String str14 = (String) objArr4[5];
                    String str15 = (String) objArr4[3];
                    String str16 = (String) objArr4[7];
                    String str17 = (String) objArr4[1];
                    String str18 = (String) objArr4[0];
                    String str19 = (String) objArr4[c2];
                    String str20 = (String) objArr4[2];
                    objArr48[5] = str14;
                    objArr48[3] = str15;
                    objArr48[7] = str16;
                    objArr48[1] = str17;
                    objArr48[0] = str18;
                    objArr48[c2] = str19;
                    objArr48[2] = str20;
                    int iIdentityHashCode3 = System.identityHashCode(this);
                    int i63 = ~iIdentityHashCode3;
                    int i64 = i60 + 328304002 + (((~(i63 | 349999113)) | (~((-638369914) | i63)) | 570441840) * 464) + (((-67928074) | iIdentityHashCode3) * (-464)) + (((~(iIdentityHashCode3 | 349999113)) | 570441840) * 464);
                    int i65 = (i64 << 13) ^ i64;
                    int i66 = i65 ^ (i65 >>> 17);
                    ((int[]) objArr48[c3])[0] = i66 ^ (i66 << 5);
                    this.e.c(str);
                }
                i = (g + 53) % 128;
                Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE16 == null) {
                    int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                    int bitsPerPixel2 = ImageFormat.getBitsPerPixel(0) + 19;
                    char c14 = (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 3185);
                    byte b40 = (byte) 0;
                    Object[] objArr49 = new Object[1];
                    m(b40, (byte) (b40 - 1), (byte) $$a.length, objArr49);
                    objE16 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, bitsPerPixel2, c14, -319111259, false, (String) objArr49[0], null);
                }
                Object[] objArr50 = (Object[]) ((Field) objE16).get(null);
                objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i67 = ((int[]) objArr50[0])[0];
                int i68 = ((int[]) objArr50[1])[0];
                String str21 = (String) objArr50[2];
                int iIdentityHashCode4 = System.identityHashCode(this);
                int i69 = ~iIdentityHashCode4;
                int i70 = (~((-1021045955) | i69)) | 746588354;
                int i71 = ~(iIdentityHashCode4 | (-18874910));
                int i72 = 1852912400 + ((i70 | i71) * (-502)) + ((i71 | (~(i69 | (-274457601)))) * 502) + 1656540070;
                int i73 = (i72 << 13) ^ i72;
                int i74 = i73 ^ (i73 >>> 17);
                ((int[]) objArr3[3])[0] = i74 ^ (i74 << 5);
                c3 = '\t';
                if (((int[]) objArr3[0])[0] != ((int[]) objArr3[1])[0]) {
                    throw null;
                }
                Object[] objArr310 = {new int[]{i42}, new int[]{i43}, str6, new int[1]};
                int i410 = ((int[]) objArr3[3])[0];
                int i411 = ((int[]) objArr3[0])[0];
                int i412 = ((int[]) objArr3[1])[0];
                String str22 = (String) objArr3[2];
                int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
                int i413 = i410 + (((~((-134332681) | iMaxMemory2)) * 521) - 449428870) + (((~((~iMaxMemory2) | (-134332681))) | 593372242) * 521);
                int i414 = (i413 << 13) ^ i413;
                int i415 = i414 ^ (i414 >>> 17);
                ((int[]) objArr310[3])[0] = i415 ^ (i415 << 5);
                objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE7 == null) {
                    int maxKeyCode2 = (KeyEvent.getMaxKeyCode() >> 16) + 1217;
                    int threadPriority3 = 19 - ((Process.getThreadPriority(0) + 20) >> 6);
                    char defaultSize2 = (char) View.getDefaultSize(0, 0);
                    byte b210 = (byte) 0;
                    byte b312 = (byte) (b210 - 1);
                    Object[] objArr311 = new Object[1];
                    m(b210, b312, (byte) (b312 & 8), objArr311);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode2, threadPriority3, defaultSize2, 1663354293, false, (String) objArr311[0], null);
                }
                j4 = ((Field) objE7).getLong(null);
                if (j4 != -1) {
                    i = (g + 65) % 128;
                    if (j4 + 1946 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                        objE11 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                        if (objE11 == null) {
                            int scrollBarSize2 = (ViewConfiguration.getScrollBarSize() >> 8) + 1217;
                            int i416 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 18;
                            char cResolveOpacity2 = (char) Drawable.resolveOpacity(0, 0);
                            byte b313 = (byte) 0;
                            Object[] objArr312 = new Object[1];
                            m(b313, (byte) (b313 - 1), (byte) $$a.length, objArr312);
                            objE11 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize2, i416, cResolveOpacity2, 1662870441, false, (String) objArr312[0], null);
                        }
                        Object[] objArr313 = (Object[]) ((Field) objE11).get(null);
                        objArr4 = new Object[10];
                        objArr4[4] = new int[]{i48};
                        objArr4[8] = new int[]{i49};
                        objArr4[c3] = new int[1];
                        int i417 = ((int[]) objArr313[4])[0];
                        int i418 = ((int[]) objArr313[8])[0];
                        String str23 = (String) objArr313[5];
                        String str24 = (String) objArr313[3];
                        String str25 = (String) objArr313[7];
                        String str110 = (String) objArr313[1];
                        String str111 = (String) objArr313[0];
                        String str112 = (String) objArr313[c2];
                        String str113 = (String) objArr313[2];
                        objArr4[5] = str23;
                        objArr4[3] = str24;
                        objArr4[7] = str25;
                        objArr4[1] = str110;
                        objArr4[0] = str111;
                        objArr4[c2] = str112;
                        objArr4[2] = str113;
                        int iIdentityHashCode5 = System.identityHashCode(this);
                        int i513 = (((81221298 + ((((~(851947853 | iIdentityHashCode5)) | (-988266366)) | (~(136421173 | iIdentityHashCode5))) * (-744))) + (((~iIdentityHashCode5) | 102661) * 744)) + ((iIdentityHashCode5 | 988266365) * 744)) - 751167384;
                        int i514 = (i513 << 13) ^ i513;
                        int i515 = i514 ^ (i514 >>> 17);
                        ((int[]) objArr4[c3])[0] = i515 ^ (i515 << 5);
                    } else {
                        if (str != null) {
                            i10 = i + 123;
                            g = i10 % 128;
                            if (i10 % 2 != 0) {
                                length3 = str.length();
                                int i516 = 50 / 0;
                            } else {
                                length3 = str.length();
                            }
                            i = (g + 113) % 128;
                        } else {
                            length3 = 0;
                        }
                        Object[] objArr410 = {Integer.valueOf(length3), 0, -751167384};
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                        if (objE8 == null) {
                            int i517 = 1217 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                            int i518 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                            char cIndexOf6 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                            byte b314 = (byte) 0;
                            byte b315 = (byte) (b314 - 1);
                            Object[] objArr411 = new Object[1];
                            m(b314, b315, (byte) (b315 & 7), objArr411);
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i517, i518, cIndexOf6, -1463968880, false, (String) objArr411[0], new Class[]{cls, cls, cls});
                        }
                        objArr4 = (Object[]) ((Method) objE8).invoke(null, objArr410);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                        if (objE9 == null) {
                            int scrollBarFadeDuration5 = 1217 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                            int i519 = 19 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                            char c15 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                            byte b316 = (byte) 0;
                            Object[] objArr412 = new Object[1];
                            m(b316, (byte) (b316 - 1), (byte) $$a.length, objArr412);
                            objE9 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration5, i519, c15, 1662870441, false, (String) objArr412[0], null);
                        }
                        ((Field) objE9).set(null, objArr4);
                        Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                        if (objE10 == null) {
                            int i5110 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                            int iIndexOf7 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                            char cIndexOf7 = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                            byte b317 = (byte) 0;
                            byte b318 = (byte) (b317 - 1);
                            Object[] objArr413 = new Object[1];
                            m(b317, b318, (byte) (b318 & 8), objArr413);
                            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i5110, iIndexOf7, cIndexOf7, 1663354293, false, (String) objArr413[0], null);
                        }
                        ((Field) objE10).set(null, lValueOf6);
                    }
                } else {
                    if (str != null) {
                        i10 = i + 123;
                        g = i10 % 128;
                        if (i10 % 2 != 0) {
                            length3 = str.length();
                            int i5111 = 50 / 0;
                        } else {
                            length3 = str.length();
                        }
                        i = (g + 113) % 128;
                    } else {
                        length3 = 0;
                    }
                    Object[] objArr414 = {Integer.valueOf(length3), 0, -751167384};
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                    if (objE8 == null) {
                        int i5112 = 1217 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                        int i5113 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                        char cIndexOf8 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                        byte b319 = (byte) 0;
                        byte b3110 = (byte) (b319 - 1);
                        Object[] objArr415 = new Object[1];
                        m(b319, b3110, (byte) (b3110 & 7), objArr415);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i5112, i5113, cIndexOf8, -1463968880, false, (String) objArr415[0], new Class[]{cls, cls, cls});
                    }
                    objArr4 = (Object[]) ((Method) objE8).invoke(null, objArr414);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                    if (objE9 == null) {
                        int scrollBarFadeDuration6 = 1217 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int i5114 = 19 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        char c16 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        byte b3111 = (byte) 0;
                        Object[] objArr416 = new Object[1];
                        m(b3111, (byte) (b3111 - 1), (byte) $$a.length, objArr416);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration6, i5114, c16, 1662870441, false, (String) objArr416[0], null);
                    }
                    ((Field) objE9).set(null, objArr4);
                    Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE10 == null) {
                        int i5115 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                        int iIndexOf8 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                        char cIndexOf9 = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                        byte b3112 = (byte) 0;
                        byte b3113 = (byte) (b3112 - 1);
                        Object[] objArr417 = new Object[1];
                        m(b3112, b3113, (byte) (b3113 & 8), objArr417);
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i5115, iIndexOf8, cIndexOf9, 1663354293, false, (String) objArr417[0], null);
                    }
                    ((Field) objE10).set(null, lValueOf7);
                }
                if (((int[]) objArr4[4])[0] != ((int[]) objArr4[8])[0]) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add((String) objArr4[5]);
                    arrayList2.add((String) objArr4[3]);
                    arrayList2.add((String) objArr4[7]);
                    arrayList2.add((String) objArr4[1]);
                    arrayList2.add((String) objArr4[0]);
                    arrayList2.add((String) objArr4[c2]);
                    arrayList2.add((String) objArr4[2]);
                    throw null;
                }
                Object[] objArr418 = new Object[10];
                objArr418[4] = new int[]{i61};
                objArr418[8] = new int[]{i62};
                objArr418[c3] = new int[1];
                int i610 = ((int[]) objArr4[c3])[0];
                int i611 = ((int[]) objArr4[4])[0];
                int i612 = ((int[]) objArr4[8])[0];
                String str114 = (String) objArr4[5];
                String str115 = (String) objArr4[3];
                String str116 = (String) objArr4[7];
                String str117 = (String) objArr4[1];
                String str118 = (String) objArr4[0];
                String str119 = (String) objArr4[c2];
                String str26 = (String) objArr4[2];
                objArr418[5] = str114;
                objArr418[3] = str115;
                objArr418[7] = str116;
                objArr418[1] = str117;
                objArr418[0] = str118;
                objArr418[c2] = str119;
                objArr418[2] = str26;
                int iIdentityHashCode6 = System.identityHashCode(this);
                int i613 = ~iIdentityHashCode6;
                int i614 = i610 + 328304002 + (((~(i613 | 349999113)) | (~((-638369914) | i613)) | 570441840) * 464) + (((-67928074) | iIdentityHashCode6) * (-464)) + (((~(iIdentityHashCode6 | 349999113)) | 570441840) * 464);
                int i615 = (i614 << 13) ^ i614;
                int i616 = i615 ^ (i615 >>> 17);
                ((int[]) objArr418[c3])[0] = i616 ^ (i616 << 5);
                this.e.c(str);
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 == null) {
                    throw th3;
                }
                throw cause2;
            }
        }
        Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
        if (objE17 == null) {
            int tapTimeout2 = (ViewConfiguration.getTapTimeout() >> 16) + 1105;
            int doubleTapTimeout = 18 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
            char c17 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 3185);
            byte b41 = (byte) 0;
            i2 = 2;
            byte b42 = (byte) (b41 - 1);
            c4 = 0;
            Object[] objArr51 = new Object[1];
            m(b41, b42, (byte) (b42 & 5), objArr51);
            objE17 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout2, doubleTapTimeout, c17, -319531486, false, (String) objArr51[0], null);
        } else {
            c4 = 0;
            i2 = 2;
        }
        Object[] objArr52 = (Object[]) ((Field) objE17).get(null);
        objArr = new Object[4];
        int[] iArr2 = new int[1];
        objArr[c4] = iArr2;
        int[] iArr3 = new int[1];
        objArr[1] = iArr3;
        objArr[3] = new int[1];
        int i75 = ((int[]) objArr52[c4])[c4];
        int i76 = ((int[]) objArr52[1])[c4];
        String str27 = (String) objArr52[i2];
        iArr2[c4] = i75;
        iArr3[c4] = i76;
        objArr[i2] = str27;
        int iIdentityHashCode7 = System.identityHashCode(this);
        int i77 = ~((-662255119) | (~iIdentityHashCode7));
        int i78 = (((((8831120 | i77) | (~(662255118 | iIdentityHashCode7))) * (-338)) - 582335292) + (((~(iIdentityHashCode7 | 671086238)) | i77) * 338)) - 2146783070;
        int i79 = (i78 << 13) ^ i78;
        int i80 = i79 ^ (i79 >>> 17);
        ((int[]) objArr[3])[c4] = i80 ^ (i80 << 5);
        strIntern = strIntern;
        if (((int[]) objArr[0])[0] == ((int[]) objArr[1])[0]) {
            throw null;
        }
        Object[] objArr110 = new Object[4];
        objArr110[0] = new int[]{i14};
        objArr110[1] = new int[]{i15};
        objArr110[3] = new int[1];
        int i110 = ((int[]) objArr[3])[0];
        int i111 = ((int[]) objArr[0])[0];
        int i112 = ((int[]) objArr[1])[0];
        objArr110[i2] = (String) objArr[i2];
        int iIdentityHashCode8 = System.identityHashCode(this);
        int i113 = i110 + (-1225321568) + (((~((-1068140661) | iIdentityHashCode8)) | 731908144) * 345) + (((~((-1068140661) | (~iIdentityHashCode8))) | (-1072335360)) * 345) + ((~(iIdentityHashCode8 | (-731908145))) * 345);
        int i114 = (i113 << 13) ^ i113;
        int i115 = i114 ^ (i114 >>> 17);
        ((int[]) objArr110[3])[0] = i115 ^ (i115 << 5);
        objE = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        c = 17;
        if (objE == null) {
            int i116 = 1106 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
            int gidForName2 = 17 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
            char c18 = (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 3185);
            byte b110 = (byte) 0;
            byte b111 = (byte) (b110 - 1);
            Object[] objArr111 = new Object[1];
            m(b110, b111, (byte) (b111 & 6), objArr111);
            objE = com.assaabloy.mobilekeys.api.internal.e.a(i116, gidForName2, c18, -320442717, false, (String) objArr111[0], null);
        }
        j2 = ((Field) objE).getLong(null);
        if (j2 != -1) {
            c = 17;
            if (str != null) {
                g = (i + 119) % 128;
                length = str.length();
            } else {
                length = 0;
            }
            Object[] objArr112 = new Object[i2];
            objArr112[1] = 1192958522;
            objArr112[0] = Integer.valueOf(length);
            byte[] bArr3 = $$d;
            byte b112 = (byte) (-bArr3[109]);
            Object[] objArr113 = new Object[1];
            n(b112, (byte) (b112 - 2), bArr3[2], objArr113);
            Class<?> cls7 = Class.forName((String) objArr113[0]);
            byte b113 = bArr3[5];
            Object[] objArr210 = new Object[1];
            n((byte) (b113 - 1), bArr3[2], (byte) (b113 - 1), objArr210);
            objArr2 = (Object[]) cls7.getMethod((String) objArr210[0], cls, cls).invoke(null, objArr112);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE2 == null) {
                int iIndexOf9 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                int i210 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 17;
                char cIndexOf10 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 3187);
                byte b114 = (byte) 0;
                byte b115 = (byte) (b114 - 1);
                c2 = 6;
                Object[] objArr211 = new Object[1];
                m(b114, b115, (byte) (b115 + 1), objArr211);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf9, i210, cIndexOf10, -323822119, false, (String) objArr211[0], null);
            } else {
                c2 = 6;
            }
            ((Field) objE2).set(null, objArr2);
            Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE3 == null) {
                int minimumFlingVelocity2 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1105;
                int iLastIndexOf3 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                char threadPriority4 = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 3186);
                byte b211 = (byte) 0;
                byte b212 = (byte) (b211 - 1);
                Object[] objArr212 = new Object[1];
                m(b211, b212, (byte) (b212 & 6), objArr212);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity2, iLastIndexOf3, threadPriority4, -320442717, false, (String) objArr212[0], null);
            }
            ((Field) objE3).set(null, lValueOf8);
        } else {
            c = 17;
            if (str != null) {
                g = (i + 119) % 128;
                length = str.length();
            } else {
                length = 0;
            }
            Object[] objArr114 = new Object[i2];
            objArr114[1] = 1192958522;
            objArr114[0] = Integer.valueOf(length);
            byte[] bArr4 = $$d;
            byte b116 = (byte) (-bArr4[109]);
            Object[] objArr115 = new Object[1];
            n(b116, (byte) (b116 - 2), bArr4[2], objArr115);
            Class<?> cls8 = Class.forName((String) objArr115[0]);
            byte b117 = bArr4[5];
            Object[] objArr213 = new Object[1];
            n((byte) (b117 - 1), bArr4[2], (byte) (b117 - 1), objArr213);
            objArr2 = (Object[]) cls8.getMethod((String) objArr213[0], cls, cls).invoke(null, objArr114);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE2 == null) {
                int iIndexOf10 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                int i211 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 17;
                char cIndexOf11 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 3187);
                byte b118 = (byte) 0;
                byte b119 = (byte) (b118 - 1);
                c2 = 6;
                Object[] objArr214 = new Object[1];
                m(b118, b119, (byte) (b119 + 1), objArr214);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf10, i211, cIndexOf11, -323822119, false, (String) objArr214[0], null);
            } else {
                c2 = 6;
            }
            ((Field) objE2).set(null, objArr2);
            Long lValueOf9 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE3 == null) {
                int minimumFlingVelocity3 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1105;
                int iLastIndexOf4 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                char threadPriority5 = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 3186);
                byte b213 = (byte) 0;
                byte b214 = (byte) (b213 - 1);
                Object[] objArr215 = new Object[1];
                m(b213, b214, (byte) (b214 & 6), objArr215);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity3, iLastIndexOf4, threadPriority5, -320442717, false, (String) objArr215[0], null);
            }
            ((Field) objE3).set(null, lValueOf9);
        }
        i3 = ((int[]) objArr2[1])[0];
        i4 = ((int[]) objArr2[0])[0];
        if (i4 == i3) {
            g = (i + 67) % 128;
            Object[] objArr216 = {new int[]{i28}, new int[]{i29}, str3, new int[1]};
            int i212 = ((int[]) objArr2[3])[0];
            int i213 = ((int[]) objArr2[0])[0];
            int i214 = ((int[]) objArr2[1])[0];
            String str28 = (String) objArr2[2];
            int i310 = ~(System.identityHashCode(this) | 135837364);
            int i311 = i212 + (((2103062236 + (((-591876081) | i310) * (-220))) + ((i310 | (-727711733)) * 220)) - 1556276424);
            int i312 = (i311 << 13) ^ i311;
            int i313 = i312 ^ (i312 >>> 17);
            ((int[]) objArr216[3])[0] = i313 ^ (i313 << 5);
            i5 = 0;
        } else {
            new ArrayList().add((String) objArr2[2]);
            int[] iArr4 = new int[i4];
            int i314 = i4 - 1;
            iArr4[i314] = 1;
            Toast.makeText((Context) null, iArr4[((i4 * i314) % 2) - 1], 1).show();
            Object[] objArr217 = {new int[]{i36}, new int[]{i37}, str4, new int[1]};
            int i315 = ((int[]) objArr2[3])[0];
            int i316 = ((int[]) objArr2[0])[0];
            int i317 = ((int[]) objArr2[1])[0];
            String str29 = (String) objArr2[2];
            int iActiveCount2 = Thread.activeCount();
            int i318 = i315 + (((~(803733229 | iActiveCount2)) | 4588616) * 449) + 1001070978 + (((~((~iActiveCount2) | 803733229)) | 4588616) * 449);
            int i319 = (i318 << 13) ^ i318;
            int i419 = i319 ^ (i319 >>> 17);
            i5 = 0;
            ((int[]) objArr217[3])[0] = i419 ^ (i419 << 5);
        }
        objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE4 == null) {
            int iCombineMeasuredStates2 = 1105 - View.combineMeasuredStates(i5, i5);
            int absoluteGravity2 = Gravity.getAbsoluteGravity(i5, i5) + 18;
            char bitsPerPixel3 = (char) (3185 - ImageFormat.getBitsPerPixel(i5));
            byte b215 = (byte) i5;
            byte b216 = (byte) (b215 - 1);
            Object[] objArr218 = new Object[1];
            m(b215, b216, (byte) (b216 & 7), objArr218);
            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates2, absoluteGravity2, bitsPerPixel3, -334464736, false, (String) objArr218[i5], null);
        }
        j3 = ((Field) objE4).getLong(null);
        c3 = '\t';
        if (j3 != -1) {
            Object[] objArr219 = new Object[1];
            k("串\ud8e3뫒鲭纯傀㉶ᐕ\uf64d젥ꨎ豉濉䇒⎮֪\ue782르魲絖弄ㄑጐ\uf2ee퓝뛁", (ViewConfiguration.getTouchSlop() >> 8) + 8681, objArr219);
            Class<?> cls9 = Class.forName(((String) objArr219[0]).intern());
            Object[] objArr220 = new Object[1];
            k("龜嚺Ꙁ\uf617䞭靝\ue712㒈葌퐗▦畔씃ኪ扊눈λ卑", 44971 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr220);
            applicationContext = (Context) cls9.getMethod(((String) objArr220[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            if (str != null) {
                length2 = str.length();
            } else {
                length2 = 0;
            }
            Object[] objArr314 = {applicationContext, Integer.valueOf(length2), 1656540070};
            byte[] bArr5 = $$d;
            Object[] objArr315 = new Object[1];
            n((byte) (-bArr5[109]), bArr5[2], (byte) (-bArr5[25]), objArr315);
            Class<?> cls10 = Class.forName((String) objArr315[0]);
            Object[] objArr316 = new Object[1];
            n(bArr5[9], bArr5[c], (byte) (bArr5[5] - 1), objArr316);
            String str30 = (String) objArr316[0];
            Object[] objArr317 = new Object[1];
            o(new int[]{150557132, 615216966, -873048581, 1269391052, 1177584938, 201848311, -304967859, -2043681156, 1976924047, 1505896063, 1396674048, -1058004651}, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 24, objArr317);
            objArr3 = (Object[]) cls10.getMethod(str30, Class.forName((String) objArr317[0]), cls, cls).invoke(null, objArr314);
            if (applicationContext != null) {
                i = (g + 27) % 128;
                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE5 == null) {
                    int scrollBarFadeDuration7 = 1105 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int windowTouchSlop2 = 18 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    char keyRepeatTimeout2 = (char) (3186 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                    byte b217 = (byte) 0;
                    Object[] objArr318 = new Object[1];
                    m(b217, (byte) (b217 - 1), (byte) $$a.length, objArr318);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration7, windowTouchSlop2, keyRepeatTimeout2, -319111259, false, (String) objArr318[0], null);
                }
                ((Field) objE5).set(null, objArr3);
                Long lValueOf10 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                if (objE6 == null) {
                    int iIndexOf11 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                    int iNormalizeMetaState2 = KeyEvent.normalizeMetaState(0) + 18;
                    char c19 = (char) (3186 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)));
                    byte b218 = (byte) 0;
                    byte b219 = (byte) (b218 - 1);
                    Object[] objArr319 = new Object[1];
                    m(b218, b219, (byte) (b219 & 7), objArr319);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf11, iNormalizeMetaState2, c19, -334464736, false, (String) objArr319[0], null);
                }
                ((Field) objE6).set(null, lValueOf10);
            } else {
                c3 = '\t';
            }
        } else {
            Object[] objArr2110 = new Object[1];
            k("串\ud8e3뫒鲭纯傀㉶ᐕ\uf64d젥ꨎ豉濉䇒⎮֪\ue782르魲絖弄ㄑጐ\uf2ee퓝뛁", (ViewConfiguration.getTouchSlop() >> 8) + 8681, objArr2110);
            Class<?> cls11 = Class.forName(((String) objArr2110[0]).intern());
            Object[] objArr221 = new Object[1];
            k("龜嚺Ꙁ\uf617䞭靝\ue712㒈葌퐗▦畔씃ኪ扊눈λ卑", 44971 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr221);
            applicationContext = (Context) cls11.getMethod(((String) objArr221[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            if (str != null) {
                length2 = str.length();
            } else {
                length2 = 0;
            }
            Object[] objArr3110 = {applicationContext, Integer.valueOf(length2), 1656540070};
            byte[] bArr6 = $$d;
            Object[] objArr3111 = new Object[1];
            n((byte) (-bArr6[109]), bArr6[2], (byte) (-bArr6[25]), objArr3111);
            Class<?> cls12 = Class.forName((String) objArr3111[0]);
            Object[] objArr3112 = new Object[1];
            n(bArr6[9], bArr6[c], (byte) (bArr6[5] - 1), objArr3112);
            String str31 = (String) objArr3112[0];
            Object[] objArr3113 = new Object[1];
            o(new int[]{150557132, 615216966, -873048581, 1269391052, 1177584938, 201848311, -304967859, -2043681156, 1976924047, 1505896063, 1396674048, -1058004651}, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 24, objArr3113);
            objArr3 = (Object[]) cls12.getMethod(str31, Class.forName((String) objArr3113[0]), cls, cls).invoke(null, objArr3110);
            if (applicationContext != null) {
                i = (g + 27) % 128;
                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE5 == null) {
                    int scrollBarFadeDuration8 = 1105 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int windowTouchSlop3 = 18 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    char keyRepeatTimeout3 = (char) (3186 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                    byte b2110 = (byte) 0;
                    Object[] objArr3114 = new Object[1];
                    m(b2110, (byte) (b2110 - 1), (byte) $$a.length, objArr3114);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration8, windowTouchSlop3, keyRepeatTimeout3, -319111259, false, (String) objArr3114[0], null);
                }
                ((Field) objE5).set(null, objArr3);
                Long lValueOf11 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                if (objE6 == null) {
                    int iIndexOf12 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                    int iNormalizeMetaState3 = KeyEvent.normalizeMetaState(0) + 18;
                    char c110 = (char) (3186 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)));
                    byte b2111 = (byte) 0;
                    byte b2112 = (byte) (b2111 - 1);
                    Object[] objArr3115 = new Object[1];
                    m(b2111, b2112, (byte) (b2112 & 7), objArr3115);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf12, iNormalizeMetaState3, c110, -334464736, false, (String) objArr3115[0], null);
                }
                ((Field) objE6).set(null, lValueOf11);
            } else {
                c3 = '\t';
            }
        }
        if (((int[]) objArr3[0])[0] != ((int[]) objArr3[1])[0]) {
            throw null;
        }
        Object[] objArr3116 = {new int[]{i411}, new int[]{i412}, str22, new int[1]};
        int i4110 = ((int[]) objArr3[3])[0];
        int i4111 = ((int[]) objArr3[0])[0];
        int i4112 = ((int[]) objArr3[1])[0];
        String str210 = (String) objArr3[2];
        int iMaxMemory3 = (int) Runtime.getRuntime().maxMemory();
        int i4113 = i4110 + (((~((-134332681) | iMaxMemory3)) * 521) - 449428870) + (((~((~iMaxMemory3) | (-134332681))) | 593372242) * 521);
        int i4114 = (i4113 << 13) ^ i4113;
        int i4115 = i4114 ^ (i4114 >>> 17);
        ((int[]) objArr3116[3])[0] = i4115 ^ (i4115 << 5);
        objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
        if (objE7 == null) {
            int maxKeyCode3 = (KeyEvent.getMaxKeyCode() >> 16) + 1217;
            int threadPriority6 = 19 - ((Process.getThreadPriority(0) + 20) >> 6);
            char defaultSize3 = (char) View.getDefaultSize(0, 0);
            byte b2113 = (byte) 0;
            byte b3114 = (byte) (b2113 - 1);
            Object[] objArr3117 = new Object[1];
            m(b2113, b3114, (byte) (b3114 & 8), objArr3117);
            objE7 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode3, threadPriority6, defaultSize3, 1663354293, false, (String) objArr3117[0], null);
        }
        j4 = ((Field) objE7).getLong(null);
        if (j4 != -1) {
            i = (g + 65) % 128;
            if (j4 + 1946 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                objE11 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE11 == null) {
                    int scrollBarSize3 = (ViewConfiguration.getScrollBarSize() >> 8) + 1217;
                    int i4116 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 18;
                    char cResolveOpacity3 = (char) Drawable.resolveOpacity(0, 0);
                    byte b3115 = (byte) 0;
                    Object[] objArr3118 = new Object[1];
                    m(b3115, (byte) (b3115 - 1), (byte) $$a.length, objArr3118);
                    objE11 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize3, i4116, cResolveOpacity3, 1662870441, false, (String) objArr3118[0], null);
                }
                Object[] objArr3119 = (Object[]) ((Field) objE11).get(null);
                objArr4 = new Object[10];
                objArr4[4] = new int[]{i417};
                objArr4[8] = new int[]{i418};
                objArr4[c3] = new int[1];
                int i4117 = ((int[]) objArr3119[4])[0];
                int i4118 = ((int[]) objArr3119[8])[0];
                String str211 = (String) objArr3119[5];
                String str212 = (String) objArr3119[3];
                String str213 = (String) objArr3119[7];
                String str1110 = (String) objArr3119[1];
                String str1111 = (String) objArr3119[0];
                String str1112 = (String) objArr3119[c2];
                String str1113 = (String) objArr3119[2];
                objArr4[5] = str211;
                objArr4[3] = str212;
                objArr4[7] = str213;
                objArr4[1] = str1110;
                objArr4[0] = str1111;
                objArr4[c2] = str1112;
                objArr4[2] = str1113;
                int iIdentityHashCode9 = System.identityHashCode(this);
                int i5116 = (((81221298 + ((((~(851947853 | iIdentityHashCode9)) | (-988266366)) | (~(136421173 | iIdentityHashCode9))) * (-744))) + (((~iIdentityHashCode9) | 102661) * 744)) + ((iIdentityHashCode9 | 988266365) * 744)) - 751167384;
                int i5117 = (i5116 << 13) ^ i5116;
                int i5118 = i5117 ^ (i5117 >>> 17);
                ((int[]) objArr4[c3])[0] = i5118 ^ (i5118 << 5);
            } else {
                if (str != null) {
                    i10 = i + 123;
                    g = i10 % 128;
                    if (i10 % 2 != 0) {
                        length3 = str.length();
                        int i5119 = 50 / 0;
                    } else {
                        length3 = str.length();
                    }
                    i = (g + 113) % 128;
                } else {
                    length3 = 0;
                }
                Object[] objArr419 = {Integer.valueOf(length3), 0, -751167384};
                objE8 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE8 == null) {
                    int i51110 = 1217 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int i51111 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                    char cIndexOf12 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                    byte b3116 = (byte) 0;
                    byte b3117 = (byte) (b3116 - 1);
                    Object[] objArr4110 = new Object[1];
                    m(b3116, b3117, (byte) (b3117 & 7), objArr4110);
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i51110, i51111, cIndexOf12, -1463968880, false, (String) objArr4110[0], new Class[]{cls, cls, cls});
                }
                objArr4 = (Object[]) ((Method) objE8).invoke(null, objArr419);
                objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE9 == null) {
                    int scrollBarFadeDuration9 = 1217 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int i51112 = 19 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    char c111 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte b3118 = (byte) 0;
                    Object[] objArr4111 = new Object[1];
                    m(b3118, (byte) (b3118 - 1), (byte) $$a.length, objArr4111);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration9, i51112, c111, 1662870441, false, (String) objArr4111[0], null);
                }
                ((Field) objE9).set(null, objArr4);
                Long lValueOf12 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE10 == null) {
                    int i51113 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                    int iIndexOf13 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char cIndexOf13 = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                    byte b3119 = (byte) 0;
                    byte b31110 = (byte) (b3119 - 1);
                    Object[] objArr4112 = new Object[1];
                    m(b3119, b31110, (byte) (b31110 & 8), objArr4112);
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i51113, iIndexOf13, cIndexOf13, 1663354293, false, (String) objArr4112[0], null);
                }
                ((Field) objE10).set(null, lValueOf12);
            }
        } else {
            if (str != null) {
                i10 = i + 123;
                g = i10 % 128;
                if (i10 % 2 != 0) {
                    length3 = str.length();
                    int i51114 = 50 / 0;
                } else {
                    length3 = str.length();
                }
                i = (g + 113) % 128;
            } else {
                length3 = 0;
            }
            Object[] objArr4113 = {Integer.valueOf(length3), 0, -751167384};
            objE8 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
            if (objE8 == null) {
                int i51115 = 1217 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                int i51116 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                char cIndexOf14 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                byte b31111 = (byte) 0;
                byte b31112 = (byte) (b31111 - 1);
                Object[] objArr4114 = new Object[1];
                m(b31111, b31112, (byte) (b31112 & 7), objArr4114);
                objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i51115, i51116, cIndexOf14, -1463968880, false, (String) objArr4114[0], new Class[]{cls, cls, cls});
            }
            objArr4 = (Object[]) ((Method) objE8).invoke(null, objArr4113);
            objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE9 == null) {
                int scrollBarFadeDuration10 = 1217 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                int i51117 = 19 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                char c112 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                byte b31113 = (byte) 0;
                Object[] objArr4115 = new Object[1];
                m(b31113, (byte) (b31113 - 1), (byte) $$a.length, objArr4115);
                objE9 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration10, i51117, c112, 1662870441, false, (String) objArr4115[0], null);
            }
            ((Field) objE9).set(null, objArr4);
            Long lValueOf13 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
            if (objE10 == null) {
                int i51118 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                int iIndexOf14 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                char cIndexOf15 = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                byte b31114 = (byte) 0;
                byte b31115 = (byte) (b31114 - 1);
                Object[] objArr4116 = new Object[1];
                m(b31114, b31115, (byte) (b31115 & 8), objArr4116);
                objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i51118, iIndexOf14, cIndexOf15, 1663354293, false, (String) objArr4116[0], null);
            }
            ((Field) objE10).set(null, lValueOf13);
        }
        if (((int[]) objArr4[4])[0] != ((int[]) objArr4[8])[0]) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add((String) objArr4[5]);
            arrayList3.add((String) objArr4[3]);
            arrayList3.add((String) objArr4[7]);
            arrayList3.add((String) objArr4[1]);
            arrayList3.add((String) objArr4[0]);
            arrayList3.add((String) objArr4[c2]);
            arrayList3.add((String) objArr4[2]);
            throw null;
        }
        Object[] objArr4117 = new Object[10];
        objArr4117[4] = new int[]{i611};
        objArr4117[8] = new int[]{i612};
        objArr4117[c3] = new int[1];
        int i617 = ((int[]) objArr4[c3])[0];
        int i618 = ((int[]) objArr4[4])[0];
        int i619 = ((int[]) objArr4[8])[0];
        String str1114 = (String) objArr4[5];
        String str1115 = (String) objArr4[3];
        String str1116 = (String) objArr4[7];
        String str1117 = (String) objArr4[1];
        String str1118 = (String) objArr4[0];
        String str1119 = (String) objArr4[c2];
        String str214 = (String) objArr4[2];
        objArr4117[5] = str1114;
        objArr4117[3] = str1115;
        objArr4117[7] = str1116;
        objArr4117[1] = str1117;
        objArr4117[0] = str1118;
        objArr4117[c2] = str1119;
        objArr4117[2] = str214;
        int iIdentityHashCode10 = System.identityHashCode(this);
        int i6110 = ~iIdentityHashCode10;
        int i6111 = i617 + 328304002 + (((~(i6110 | 349999113)) | (~((-638369914) | i6110)) | 570441840) * 464) + (((-67928074) | iIdentityHashCode10) * (-464)) + (((~(iIdentityHashCode10 | 349999113)) | 570441840) * 464);
        int i6112 = (i6111 << 13) ^ i6111;
        int i6113 = i6112 ^ (i6112 >>> 17);
        ((int[]) objArr4117[c3])[0] = i6113 ^ (i6113 << 5);
        this.e.c(str);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final List<KeyNumber> e(@NotNull Oid oid) {
        int i2 = i + 67;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            return a.e.d(oid);
        }
        a.e.d(oid);
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.secureelement.SecureElementListener
    public final void onSecureElementChange() {
        b((int) SystemClock.elapsedRealtime(), Process.myPid(), new Random().nextInt(915759562), Thread.activeCount(), -356375339, new Object[]{this}, 356375339);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x09f0  */
    /* JADX WARN: Code duplicated, block: B:105:0x0a2a A[Catch: all -> 0x11c8, TryCatch #3 {all -> 0x11c8, blocks: (B:103:0x0a0d, B:105:0x0a2a, B:106:0x0a61, B:72:0x063b, B:74:0x065b, B:75:0x0699), top: B:213:0x063b }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0a74  */
    /* JADX WARN: Code duplicated, block: B:114:0x0ad3  */
    /* JADX WARN: Code duplicated, block: B:118:0x0b26  */
    /* JADX WARN: Code duplicated, block: B:120:0x0b95  */
    /* JADX WARN: Code duplicated, block: B:130:0x0ca9  */
    /* JADX WARN: Code duplicated, block: B:132:0x0ce5  */
    /* JADX WARN: Code duplicated, block: B:134:0x0ce9  */
    /* JADX WARN: Code duplicated, block: B:138:0x0cf5  */
    /* JADX WARN: Code duplicated, block: B:142:0x0d95  */
    /* JADX WARN: Code duplicated, block: B:144:0x0d9e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0e01  */
    /* JADX WARN: Code duplicated, block: B:155:0x0e57  */
    /* JADX WARN: Code duplicated, block: B:157:0x0ee1  */
    /* JADX WARN: Code duplicated, block: B:167:0x0ffa  */
    /* JADX WARN: Code duplicated, block: B:171:0x107b  */
    /* JADX WARN: Code duplicated, block: B:176:0x10d5  */
    /* JADX WARN: Code duplicated, block: B:180:0x1126  */
    /* JADX WARN: Code duplicated, block: B:182:0x1191  */
    /* JADX WARN: Code duplicated, block: B:186:0x11a8  */
    /* JADX WARN: Code duplicated, block: B:188:0x11b2  */
    /* JADX WARN: Code duplicated, block: B:199:0x11d1  */
    /* JADX WARN: Code duplicated, block: B:26:0x0223  */
    /* JADX WARN: Code duplicated, block: B:29:0x022d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0440  */
    /* JADX WARN: Code duplicated, block: B:61:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x061b  */
    /* JADX WARN: Code duplicated, block: B:74:0x065b A[Catch: all -> 0x11c8, TryCatch #3 {all -> 0x11c8, blocks: (B:103:0x0a0d, B:105:0x0a2a, B:106:0x0a61, B:72:0x063b, B:74:0x065b, B:75:0x0699), top: B:213:0x063b }] */
    /* JADX WARN: Code duplicated, block: B:78:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:83:0x070c  */
    /* JADX WARN: Code duplicated, block: B:84:0x074f  */
    /* JADX WARN: Code duplicated, block: B:88:0x076b  */
    /* JADX WARN: Code duplicated, block: B:89:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:92:0x08e1  */
    /* JADX WARN: Code duplicated, block: B:95:0x0925  */
    /* JADX WARN: Code duplicated, block: B:97:0x0947  */
    /* JADX WARN: Code duplicated, block: B:99:0x0950  */
    public final void c(@NotNull byte[] bArr) {
        int i2;
        Object[] objArr;
        String str;
        Long lValueOf;
        Object objE;
        int iIndexOf;
        int i3;
        String str2;
        Class[] clsArr;
        int i4;
        boolean z;
        char c;
        Object objE2;
        long j2;
        char c2;
        char c3;
        Object objE3;
        Object objE4;
        Object objE5;
        Object[] objArr2;
        int i5;
        int i10;
        Object objE6;
        long j3;
        Object objE7;
        Object[] objArr3;
        Object objE8;
        Object objE9;
        Object obj;
        int i11;
        Object obj2;
        int i12;
        Object objE10;
        long j4;
        Context applicationContext;
        Object[] objArr4;
        Object objE11;
        Object objE12;
        int i13;
        int i14;
        Object objE13;
        long j5;
        Object objE14;
        Object objE15;
        Object[] objArr5;
        Object objE16;
        char c4;
        Integer num = 0;
        Object[] objArr6 = new Object[1];
        k("串\ue22f콊\ua879閟纴寞䝉‣൚\uf638펠벡駶蔖渪䭙㑒ᆒ華\ue7e3쌆", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 6949, objArr6);
        String strIntern = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        l("\u0dfbඞ邭ꖙᙓ\ue960\ueb0c嚺竀褠輘⧵삖꾨障䍟븞쐠\uf011", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        l("ച൰⛘⡪\u0ad6弘\uebb0\udb5e晔㽑˹㕝쁵ᦟᭇ忆뻥牁緵䙖", 1 - ExpandableListView.getPackedPositionGroup(0L), objArr8);
        String strIntern3 = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        l("俥侌䃨鞏欄㤭ꤕ撨閐奡봚욎芥翥꒑갓ﰪᑯ숂떚", -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr9);
        String strIntern4 = ((String) objArr9[0]).intern();
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE17 == null) {
            int mode = 1105 - View.MeasureSpec.getMode(0);
            int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 18;
            char cNormalizeMetaState = (char) (3186 - KeyEvent.normalizeMetaState(0));
            byte b2 = (byte) 0;
            byte b3 = (byte) (b2 - 1);
            Object[] objArr10 = new Object[1];
            m(b2, b3, (byte) (b3 & 7), objArr10);
            objE17 = com.assaabloy.mobilekeys.api.internal.e.a(mode, maximumDrawingCacheSize, cNormalizeMetaState, -334464736, false, (String) objArr10[0], null);
        }
        long j10 = ((Field) objE17).getLong(null);
        Class cls = Integer.TYPE;
        if (j10 == -1 || j10 + 1921 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            num = num;
            i2 = 2;
            Object[] objArr11 = new Object[1];
            k("串\ud8e3뫒鲭纯傀㉶ᐕ\uf64d젥ꨎ豉濉䇒⎮֪\ue782르魲絖弄ㄑጐ\uf2ee퓝뛁", 8681 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr11);
            Class<?> cls2 = Class.forName(((String) objArr11[0]).intern());
            Object[] objArr12 = new Object[1];
            k("龜嚺Ꙁ\uf617䞭靝\ue712㒈葌퐗▦畔씃ኪ扊눈λ卑", 44971 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr12);
            Context applicationContext2 = (Context) cls2.getMethod(((String) objArr12[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                int i15 = i + 29;
                g = i15 % 128;
                if (i15 % 2 != 0) {
                    int i16 = 63 / 0;
                    if (applicationContext2 instanceof ContextWrapper) {
                        if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                            applicationContext2 = null;
                        }
                    }
                } else if (applicationContext2 instanceof ContextWrapper) {
                    if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                        applicationContext2 = null;
                    }
                }
                applicationContext2 = applicationContext2.getApplicationContext();
            }
            try {
                Object[] objArr13 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 270163589};
                Object[] objArr14 = new Object[1];
                k("龜䆘蠯탳ᭉ揈ꩥ\uf500㶝萭첶\u175a忹\ua63d\ue11d⦜瀻룔̜䯬鉻\udd08▣氢듟１䟩躊줝ᆮ堿ꃇ\ueb60㏤竌씩ඩ吼鳲\ue764\u2fef皌너寮䁐裇퍡ᯫ", 47250 - (ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1)), objArr14);
                Class<?> cls3 = Class.forName(((String) objArr14[0]).intern());
                byte b4 = $$d[5];
                byte b5 = (byte) (b4 - 1);
                Context context = applicationContext2;
                Object[] objArr15 = new Object[1];
                n(b4, b5, b5, objArr15);
                String str3 = (String) objArr15[0];
                Object[] objArr16 = new Object[1];
                o(new int[]{150557132, 615216966, -873048581, 1269391052, 1177584938, 201848311, -304967859, -2043681156, 1976924047, 1505896063, 1396674048, -1058004651}, View.resolveSizeAndState(0, 0, 0) + 23, objArr16);
                objArr = (Object[]) cls3.getMethod(str3, Class.forName((String) objArr16[0]), cls, cls).invoke(null, objArr13);
                if (context != null) {
                    int i17 = g + 49;
                    i = i17 % 128;
                    try {
                        if (i17 % 2 == 0) {
                            Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                            if (objE18 == null) {
                                int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 1105;
                                int windowTouchSlop = 18 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                                char cCombineMeasuredStates = (char) (3186 - View.combineMeasuredStates(0, 0));
                                byte b10 = (byte) 0;
                                Object[] objArr17 = new Object[1];
                                m(b10, (byte) (b10 - 1), (byte) $$a.length, objArr17);
                                objE18 = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState, windowTouchSlop, cCombineMeasuredStates, -319111259, false, (String) objArr17[0], null);
                            }
                            ((Field) objE18).set(null, objArr);
                            lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue());
                            objE = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                            if (objE == null) {
                                int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 1105;
                                iIndexOf = 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                                char cMyPid = (char) ((Process.myPid() >> 22) + 3186);
                                byte b11 = (byte) 0;
                                byte b12 = (byte) (b11 - 1);
                                i3 = threadPriority;
                                str = strIntern;
                                Object[] objArr18 = new Object[1];
                                m(b11, b12, (byte) (b12 & 7), objArr18);
                                str2 = (String) objArr18[0];
                                clsArr = null;
                                i4 = -334464736;
                                z = false;
                                c = cMyPid;
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(i3, iIndexOf, c, i4, z, str2, clsArr);
                            } else {
                                str = strIntern;
                            }
                        } else {
                            str = strIntern;
                            Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                            if (objE19 == null) {
                                int i18 = 1104 - (ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1));
                                int iArgb = 18 - Color.argb(0, 0, 0, 0);
                                char deadChar = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                                byte b13 = (byte) 0;
                                Object[] objArr19 = new Object[1];
                                m(b13, (byte) (b13 - 1), (byte) $$a.length, objArr19);
                                objE19 = com.assaabloy.mobilekeys.api.internal.e.a(i18, iArgb, deadChar, -319111259, false, (String) objArr19[0], null);
                            }
                            ((Field) objE19).set(null, objArr);
                            lValueOf = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE = com.assaabloy.mobilekeys.api.internal.e.e(r12);
                            if (objE == null) {
                                int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1106;
                                iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 19;
                                char threadPriority2 = (char) (3186 - ((Process.getThreadPriority(0) + 20) >> 6));
                                byte b14 = (byte) 0;
                                byte b15 = (byte) (b14 - 1);
                                i3 = iLastIndexOf;
                                Object[] objArr20 = new Object[1];
                                m(b14, b15, (byte) (b15 & 7), objArr20);
                                str2 = (String) objArr20[0];
                                clsArr = null;
                                i4 = -334464736;
                                z = false;
                                c = threadPriority2;
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(i3, iIndexOf, c, i4, z, str2, clsArr);
                            }
                        }
                        ((Field) objE).set(null, lValueOf);
                    } catch (Exception unused) {
                        throw new RuntimeException();
                    }
                }
                if (((int[]) objArr[0])[0] == ((int[]) objArr[1])[0]) {
                    throw null;
                }
                i = (g + 71) % 128;
                Object[] objArr21 = new Object[4];
                objArr21[0] = new int[]{i};
                objArr21[1] = new int[]{i};
                objArr21[3] = new int[1];
                int i19 = ((int[]) objArr[3])[0];
                int i20 = ((int[]) objArr[0])[0];
                int i21 = ((int[]) objArr[1])[0];
                objArr21[i2] = (String) objArr[i2];
                int iActiveCount = Thread.activeCount();
                int i22 = ~iActiveCount;
                int i23 = i19 + (-2122925757) + (((~((-437268040) | i22)) | 168830466) * 98) + (((~(i22 | (-290445406))) | (-437268040) | (~(290445405 | iActiveCount))) * (-49)) + (((~(iActiveCount | (-437268040))) | (-459275872)) * 49);
                int i24 = (i23 << 13) ^ i23;
                int i25 = i24 ^ (i24 >>> 17);
                ((int[]) objArr21[3])[0] = i25 ^ (i25 << 5);
                i = (g + 61) % 128;
                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE2 == null) {
                    int mirror = AndroidCharacter.getMirror('0') + 1169;
                    int iAlpha = Color.alpha(0) + 19;
                    char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                    byte b16 = (byte) 0;
                    byte b17 = (byte) (b16 - 1);
                    Object[] objArr22 = new Object[1];
                    m(b16, b17, (byte) (b17 & 8), objArr22);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(mirror, iAlpha, cIndexOf, 1663354293, false, (String) objArr22[0], null);
                }
                j2 = ((Field) objE2).getLong(null);
                if (j2 != -1 || j2 + 1923 < ((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    c2 = '\t';
                    c3 = 7;
                    int iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                    try {
                        Object[] objArr23 = new Object[3];
                        objArr23[i2] = 2051363451;
                        objArr23[1] = num;
                        objArr23[0] = Integer.valueOf(iIntValue);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                        if (objE3 == null) {
                            int i26 = (SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1)) + 1216;
                            int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19;
                            char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                            byte b18 = (byte) 0;
                            byte b19 = (byte) (b18 - 1);
                            Object[] objArr24 = new Object[1];
                            m(b18, b19, (byte) (b19 & 7), objArr24);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i26, keyRepeatTimeout, scrollBarFadeDuration, -1463968880, false, (String) objArr24[0], new Class[]{cls, cls, cls});
                        }
                        Object[] objArr25 = (Object[]) ((Method) objE3).invoke(null, objArr23);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                        if (objE4 == null) {
                            int iBlue = 1217 - Color.blue(0);
                            int i27 = 19 - (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1));
                            char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                            byte b20 = (byte) 0;
                            Object[] objArr26 = new Object[1];
                            m(b20, (byte) (b20 - 1), (byte) $$a.length, objArr26);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, i27, maximumFlingVelocity, 1662870441, false, (String) objArr26[0], null);
                        }
                        ((Field) objE4).set(null, objArr25);
                        try {
                            Long lValueOf2 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                            if (objE5 == null) {
                                int threadPriority3 = 1217 - ((Process.getThreadPriority(0) + 20) >> 6);
                                int threadPriority4 = 19 - ((Process.getThreadPriority(0) + 20) >> 6);
                                char c5 = (char) (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1));
                                byte b21 = (byte) 0;
                                byte b22 = (byte) (b21 - 1);
                                Object[] objArr27 = new Object[1];
                                m(b21, b22, (byte) (b22 & 8), objArr27);
                                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority3, threadPriority4, c5, 1663354293, false, (String) objArr27[0], null);
                            }
                            ((Field) objE5).set(null, lValueOf2);
                            objArr2 = objArr25;
                        } catch (Exception unused2) {
                            throw new RuntimeException();
                        }
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                    if (objE20 == null) {
                        int modifierMetaStateMask = 1216 - ((byte) KeyEvent.getModifierMetaStateMask());
                        int i28 = 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                        char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        byte b23 = (byte) 0;
                        c2 = '\t';
                        c3 = 7;
                        Object[] objArr28 = new Object[1];
                        m(b23, (byte) (b23 - 1), (byte) $$a.length, objArr28);
                        objE20 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, i28, cKeyCodeFromString, 1662870441, false, (String) objArr28[0], null);
                    } else {
                        c2 = '\t';
                        c3 = 7;
                    }
                    Object[] objArr29 = (Object[]) ((Field) objE20).get(null);
                    objArr2 = new Object[10];
                    objArr2[4] = new int[]{i};
                    objArr2[8] = new int[]{i};
                    objArr2[c2] = new int[1];
                    int i29 = ((int[]) objArr29[4])[0];
                    int i30 = ((int[]) objArr29[8])[0];
                    String str4 = (String) objArr29[5];
                    String str5 = (String) objArr29[3];
                    String str6 = (String) objArr29[c3];
                    String str7 = (String) objArr29[1];
                    String str8 = (String) objArr29[0];
                    String str9 = (String) objArr29[6];
                    String str10 = (String) objArr29[i2];
                    objArr2[5] = str4;
                    objArr2[3] = str5;
                    objArr2[c3] = str6;
                    objArr2[1] = str7;
                    objArr2[0] = str8;
                    objArr2[6] = str9;
                    objArr2[i2] = str10;
                    int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                    int i31 = ~iElapsedRealtime;
                    int i32 = (-1864017038) + (((~((-19514008) | i31)) | (-968855020) | (~(19514007 | iElapsedRealtime))) * (-564)) + ((~(iElapsedRealtime | (-949357929))) * 1128) + (((~((-968855020) | i31)) | (-968871936)) * 564) + 2051363451;
                    int i33 = (i32 << 13) ^ i32;
                    int i34 = i33 ^ (i33 >>> 17);
                    ((int[]) objArr2[c2])[0] = i34 ^ (i34 << 5);
                }
                i5 = ((int[]) objArr2[8])[0];
                i10 = ((int[]) objArr2[4])[0];
                if (i10 == i5) {
                    Object[] objArr30 = new Object[10];
                    objArr30[4] = new int[]{i};
                    objArr30[8] = new int[]{i};
                    objArr30[c2] = new int[1];
                    int i35 = ((int[]) objArr2[c2])[0];
                    int i36 = ((int[]) objArr2[4])[0];
                    int i37 = ((int[]) objArr2[8])[0];
                    String str11 = (String) objArr2[5];
                    String str12 = (String) objArr2[3];
                    String str13 = (String) objArr2[c3];
                    String str14 = (String) objArr2[1];
                    String str15 = (String) objArr2[0];
                    String str16 = (String) objArr2[6];
                    String str17 = (String) objArr2[i2];
                    objArr30[5] = str11;
                    objArr30[3] = str12;
                    objArr30[c3] = str13;
                    objArr30[1] = str14;
                    objArr30[0] = str15;
                    objArr30[6] = str16;
                    objArr30[i2] = str17;
                    int i38 = ~System.identityHashCode(this);
                    int i39 = i35 + (-1258247406) + (((-847257617) | i38) * 184) + (((~(i38 | 72652911)) | (-851452029)) * 184);
                    int i40 = (i39 << 13) ^ i39;
                    int i41 = i40 ^ (i40 >>> 17);
                    ((int[]) objArr30[c2])[0] = i41 ^ (i41 << 5);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((String) objArr2[5]);
                    arrayList.add((String) objArr2[3]);
                    arrayList.add((String) objArr2[c3]);
                    arrayList.add((String) objArr2[1]);
                    arrayList.add((String) objArr2[0]);
                    arrayList.add((String) objArr2[6]);
                    arrayList.add((String) objArr2[i2]);
                    Toast.makeText((Context) null, i10 / (((i10 - 1) * i10) % 2), 0).show();
                    Object[] objArr31 = new Object[10];
                    objArr31[4] = new int[]{i};
                    objArr31[8] = new int[]{i};
                    objArr31[c2] = new int[1];
                    int i42 = ((int[]) objArr2[c2])[0];
                    int i43 = ((int[]) objArr2[4])[0];
                    int i44 = ((int[]) objArr2[8])[0];
                    String str18 = (String) objArr2[5];
                    String str19 = (String) objArr2[3];
                    String str20 = (String) objArr2[c3];
                    String str21 = (String) objArr2[1];
                    String str22 = (String) objArr2[0];
                    String str23 = (String) objArr2[6];
                    String str24 = (String) objArr2[i2];
                    objArr31[5] = str18;
                    objArr31[3] = str19;
                    objArr31[c3] = str20;
                    objArr31[1] = str21;
                    objArr31[0] = str22;
                    objArr31[6] = str23;
                    objArr31[i2] = str24;
                    int iIdentityHashCode = System.identityHashCode(this);
                    int i45 = ~iIdentityHashCode;
                    int i46 = (~((-877607623) | i45)) | 67768452;
                    int i47 = ~(iIdentityHashCode | 920600574);
                    int i48 = i42 + ((i46 | i47) * (-252)) + 886149746 + ((i47 | (~(i45 | (-809839171)))) * 252);
                    int i49 = (i48 << 13) ^ i48;
                    int i50 = i49 ^ (i49 >>> 17);
                    ((int[]) objArr31[c2])[0] = i50 ^ (i50 << 5);
                }
                objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE6 == null) {
                    int i51 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 1292;
                    int windowTouchSlop2 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 19;
                    char deadChar2 = (char) KeyEvent.getDeadChar(0, 0);
                    byte b24 = (byte) 0;
                    Object[] objArr32 = new Object[1];
                    m(b24, (byte) (b24 - 1), (byte) $$a.length, objArr32);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(i51, windowTouchSlop2, deadChar2, 844058451, false, (String) objArr32[0], null);
                }
                j3 = ((Field) objE6).getLong(null);
                if (j3 != -1) {
                    i = (g + 67) % 128;
                    if (j3 + 1887 >= ((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                        objE16 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                        if (objE16 == null) {
                            int mode2 = 1293 - View.MeasureSpec.getMode(0);
                            int deadChar3 = KeyEvent.getDeadChar(0, 0) + 19;
                            char cRed = (char) Color.red(0);
                            byte b25 = (byte) 0;
                            byte b26 = (byte) (b25 - 1);
                            Object[] objArr33 = new Object[1];
                            m(b25, b26, (byte) (b26 & 8), objArr33);
                            objE16 = com.assaabloy.mobilekeys.api.internal.e.a(mode2, deadChar3, cRed, 899096927, false, (String) objArr33[0], null);
                        }
                        Object[] objArr34 = (Object[]) ((Field) objE16).get(null);
                        objArr3 = new Object[3];
                        objArr3[0] = new int[]{i};
                        objArr3[1] = new int[]{i};
                        objArr3[i2] = new int[1];
                        int i52 = ((int[]) objArr34[0])[0];
                        int i53 = ((int[]) objArr34[1])[0];
                        int iIdentityHashCode2 = System.identityHashCode(this);
                        int i54 = ~iIdentityHashCode2;
                        int i55 = ((((-304423714) + (((~((-599093776) | i54)) | 15574434) * (-865))) + ((~(iIdentityHashCode2 | 599093775)) * 865)) + (((~(15574434 | i54)) | (~(i54 | 599093775))) * 865)) - 459316548;
                        int i56 = (i55 << 13) ^ i55;
                        int i57 = i56 ^ (i56 >>> 17);
                        ((int[]) objArr3[i2])[0] = i57 ^ (i57 << 5);
                    } else {
                        int iIntValue2 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                        Object[] objArr35 = new Object[i2];
                        objArr35[1] = -459316548;
                        objArr35[0] = Integer.valueOf(iIntValue2);
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                        if (objE7 == null) {
                            int trimmedLength = 1293 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                            int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                            char cIndexOf2 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                            byte b27 = (byte) 0;
                            byte b28 = (byte) (b27 - 1);
                            Object[] objArr36 = new Object[1];
                            m(b27, b28, (byte) (b28 & 7), objArr36);
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength, offsetBefore, cIndexOf2, -753260241, false, (String) objArr36[0], new Class[]{cls, cls});
                        }
                        objArr3 = (Object[]) ((Method) objE7).invoke(null, objArr35);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                        if (objE8 == null) {
                            int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1293;
                            int iResolveSizeAndState = 19 - View.resolveSizeAndState(0, 0, 0);
                            char c10 = (char) ((SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1)) - 1);
                            byte b29 = (byte) 0;
                            byte b30 = (byte) (b29 - 1);
                            Object[] objArr37 = new Object[1];
                            m(b29, b30, (byte) (b30 & 8), objArr37);
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, iResolveSizeAndState, c10, 899096927, false, (String) objArr37[0], null);
                        }
                        ((Field) objE8).set(null, objArr3);
                        try {
                            Long lValueOf3 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                            if (objE9 == null) {
                                int gidForName = 1292 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                                int offsetBefore2 = 19 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                char c11 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                                byte b31 = (byte) 0;
                                Object[] objArr38 = new Object[1];
                                m(b31, (byte) (b31 - 1), (byte) $$a.length, objArr38);
                                objE9 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, offsetBefore2, c11, 844058451, false, (String) objArr38[0], null);
                            }
                            ((Field) objE9).set(null, lValueOf3);
                        } catch (Exception unused3) {
                            throw new RuntimeException();
                        }
                    }
                } else {
                    int iIntValue3 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                    Object[] objArr39 = new Object[i2];
                    objArr39[1] = -459316548;
                    objArr39[0] = Integer.valueOf(iIntValue3);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                    if (objE7 == null) {
                        int trimmedLength2 = 1293 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                        int offsetBefore3 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                        char cIndexOf3 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                        byte b210 = (byte) 0;
                        byte b211 = (byte) (b210 - 1);
                        Object[] objArr310 = new Object[1];
                        m(b210, b211, (byte) (b211 & 7), objArr310);
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength2, offsetBefore3, cIndexOf3, -753260241, false, (String) objArr310[0], new Class[]{cls, cls});
                    }
                    objArr3 = (Object[]) ((Method) objE7).invoke(null, objArr39);
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                    if (objE8 == null) {
                        int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1293;
                        int iResolveSizeAndState2 = 19 - View.resolveSizeAndState(0, 0, 0);
                        char c12 = (char) ((SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1)) - 1);
                        byte b212 = (byte) 0;
                        byte b32 = (byte) (b212 - 1);
                        Object[] objArr311 = new Object[1];
                        m(b212, b32, (byte) (b32 & 8), objArr311);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf3, iResolveSizeAndState2, c12, 899096927, false, (String) objArr311[0], null);
                    }
                    ((Field) objE8).set(null, objArr3);
                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE9 == null) {
                        int gidForName2 = 1292 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                        int offsetBefore4 = 19 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        char c13 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        byte b33 = (byte) 0;
                        Object[] objArr312 = new Object[1];
                        m(b33, (byte) (b33 - 1), (byte) $$a.length, objArr312);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName2, offsetBefore4, c13, 844058451, false, (String) objArr312[0], null);
                    }
                    ((Field) objE9).set(null, lValueOf4);
                }
                obj = objArr3[1];
                i11 = ((int[]) obj)[0];
                obj2 = objArr3[0];
                i12 = ((int[]) obj2)[0];
                if (i12 == i11) {
                    throw new RuntimeException(String.valueOf(i12));
                }
                Object[] objArr40 = {new int[1], new int[1], new int[1]};
                int i58 = ((int[]) objArr3[2])[0];
                int i59 = ((int[]) obj2)[0];
                int i60 = ((int[]) obj)[0];
                ((int[]) objArr40[0])[0] = i59;
                ((int[]) objArr40[1])[0] = i60;
                int iIdentityHashCode3 = System.identityHashCode(this);
                int i61 = ~iIdentityHashCode3;
                int i62 = i58 + 1801940180 + (((~(6138647 | i61)) | (~((-589657989) | iIdentityHashCode3))) * 210) + (((~(iIdentityHashCode3 | 595459991)) | (~(i61 | (-336645)))) * 210);
                int i63 = (i62 << 13) ^ i62;
                int i64 = i63 ^ (i63 >>> 17);
                ((int[]) objArr40[2])[0] = i64 ^ (i64 << 5);
                this.e.d(bArr);
                objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                if (objE10 == null) {
                    int iIndexOf4 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1106;
                    int windowTouchSlop3 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 18;
                    char c14 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 3185);
                    byte b34 = (byte) 0;
                    byte b35 = (byte) (b34 - 1);
                    Object[] objArr41 = new Object[1];
                    m(b34, b35, (byte) (b35 & 8), objArr41);
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf4, windowTouchSlop3, c14, -335408735, false, (String) objArr41[0], null);
                }
                j4 = ((Field) objE10).getLong(null);
                if (j4 != -1 || j4 + 1866 < ((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object[] objArr42 = new Object[1];
                    k("串\ud8e3뫒鲭纯傀㉶ᐕ\uf64d젥ꨎ豉濉䇒⎮֪\ue782르魲絖弄ㄑጐ\uf2ee퓝뛁", 8682 - (SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1)), objArr42);
                    Class<?> cls4 = Class.forName(((String) objArr42[0]).intern());
                    Object[] objArr43 = new Object[1];
                    k("龜嚺Ꙁ\uf617䞭靝\ue712㒈葌퐗▦畔씃ኪ扊눈λ卑", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 44971, objArr43);
                    applicationContext = (Context) cls4.getMethod(((String) objArr43[0]).intern(), null).invoke(null, null);
                    if (applicationContext != null) {
                        if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = applicationContext.getApplicationContext();
                        } else {
                            applicationContext = null;
                        }
                    }
                    Object[] objArr44 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, 259002442};
                    byte[] bArr2 = $$d;
                    Object[] objArr45 = new Object[1];
                    n((byte) (-bArr2[109]), bArr2[17], (byte) 45, objArr45);
                    Class<?> cls5 = Class.forName((String) objArr45[0]);
                    byte b36 = bArr2[12];
                    Object[] objArr46 = new Object[1];
                    n(b36, (byte) (b36 | 113), (byte) (bArr2[5] - 1), objArr46);
                    String str25 = (String) objArr46[0];
                    Object[] objArr47 = new Object[1];
                    o(new int[]{150557132, 615216966, -873048581, 1269391052, 1177584938, 201848311, -304967859, -2043681156, 1976924047, 1505896063, 1396674048, -1058004651}, (ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1)) + 24, objArr47);
                    objArr4 = (Object[]) cls5.getMethod(str25, Class.forName((String) objArr47[0]), cls, cls, cls).invoke(null, objArr44);
                    if (applicationContext != null) {
                        objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                        if (objE11 == null) {
                            int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1106;
                            int threadPriority5 = 18 - ((Process.getThreadPriority(0) + 20) >> 6);
                            char c15 = (char) (3187 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                            byte b37 = (byte) 0;
                            byte b38 = (byte) (b37 - 1);
                            Object[] objArr48 = new Object[1];
                            m(b37, b38, (byte) (b38 & 5), objArr48);
                            objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf2, threadPriority5, c15, -319531486, false, (String) objArr48[0], null);
                        }
                        ((Field) objE11).set(null, objArr4);
                        try {
                            Long lValueOf5 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                            if (objE12 == null) {
                                int iResolveOpacity = 1105 - Drawable.resolveOpacity(0, 0);
                                int iIndexOf5 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                char size = (char) (3186 - View.MeasureSpec.getSize(0));
                                byte b39 = (byte) 0;
                                byte b40 = (byte) (b39 - 1);
                                Object[] objArr49 = new Object[1];
                                m(b39, b40, (byte) (b40 & 8), objArr49);
                                objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity, iIndexOf5, size, -335408735, false, (String) objArr49[0], null);
                            }
                            ((Field) objE12).set(null, lValueOf5);
                        } catch (Exception unused4) {
                            throw new RuntimeException();
                        }
                    }
                } else {
                    Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE21 == null) {
                        int i65 = 1106 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        int iAxisFromString = 17 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        char maximumFlingVelocity2 = (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 3186);
                        byte b41 = (byte) 0;
                        byte b42 = (byte) (b41 - 1);
                        Object[] objArr50 = new Object[1];
                        m(b41, b42, (byte) (b42 & 5), objArr50);
                        objE21 = com.assaabloy.mobilekeys.api.internal.e.a(i65, iAxisFromString, maximumFlingVelocity2, -319531486, false, (String) objArr50[0], null);
                    }
                    Object[] objArr51 = (Object[]) ((Field) objE21).get(null);
                    objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i66 = ((int[]) objArr51[0])[0];
                    int i67 = ((int[]) objArr51[1])[0];
                    String str26 = (String) objArr51[2];
                    int iIdentityHashCode4 = System.identityHashCode(this);
                    int i68 = ((1649453108 + (((~(81916915 | iIdentityHashCode4)) | (-809630361)) * (-948))) + ((~((~iIdentityHashCode4) | (-805308425))) * (-948))) - 464966202;
                    int i69 = (i68 << 13) ^ i68;
                    int i70 = i69 ^ (i69 >>> 17);
                    ((int[]) objArr4[3])[0] = i70 ^ (i70 << 5);
                }
                i13 = ((int[]) objArr4[1])[0];
                i14 = ((int[]) objArr4[0])[0];
                if (i14 == i13) {
                    throw new RuntimeException(String.valueOf(i14));
                }
                g = (i + 115) % 128;
                Object[] objArr52 = {new int[]{i}, new int[]{i}, str, new int[1]};
                int i71 = ((int[]) objArr4[3])[0];
                int i72 = ((int[]) objArr4[0])[0];
                int i73 = ((int[]) objArr4[1])[0];
                String str27 = (String) objArr4[2];
                int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
                int i74 = ~iElapsedRealtime2;
                int i75 = (~((-402765060) | i74)) | 134325250 | (~(324948385 | i74));
                int i76 = i71 + (-605089152) + (((~(iElapsedRealtime2 | (-56508577))) | i75) * 590) + (i75 * (-1180)) + (((~((-324948386) | i74)) | (~(i74 | 402765059))) * 590);
                int i77 = (i76 << 13) ^ i76;
                int i78 = i77 ^ (i77 >>> 17);
                ((int[]) objArr52[3])[0] = i78 ^ (i78 << 5);
                objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE13 == null) {
                    int absoluteGravity = 1105 - Gravity.getAbsoluteGravity(0, 0);
                    int iResolveOpacity2 = 18 - Drawable.resolveOpacity(0, 0);
                    char c16 = (char) (3185 - (ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1)));
                    byte b43 = (byte) 0;
                    byte b44 = (byte) (b43 - 1);
                    Object[] objArr53 = new Object[1];
                    m(b43, b44, (byte) (b44 & 6), objArr53);
                    objE13 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, iResolveOpacity2, c16, -320442717, false, (String) objArr53[0], null);
                }
                j5 = ((Field) objE13).getLong(null);
                if (j5 != -1 || j5 + 2008 < ((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object[] objArr54 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 39232338};
                    byte[] bArr3 = $$d;
                    Object[] objArr55 = new Object[1];
                    n((byte) (-bArr3[109]), (byte) 117, (byte) ($$e & 234), objArr55);
                    Class<?> cls6 = Class.forName((String) objArr55[0]);
                    byte b45 = bArr3[12];
                    Object[] objArr56 = new Object[1];
                    n(b45, (byte) (b45 | 113), (byte) (bArr3[5] - 1), objArr56);
                    Object[] objArr57 = (Object[]) cls6.getMethod((String) objArr56[0], cls, cls).invoke(null, objArr54);
                    objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE14 == null) {
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 1105;
                        int i79 = 19 - (ViewConfiguration.getZoomControlsTimeout() > r8 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r8 ? 0 : -1));
                        char maximumFlingVelocity3 = (char) (3186 - (ViewConfiguration.getMaximumFlingVelocity() >> 16));
                        byte b46 = (byte) 0;
                        byte b47 = (byte) (b46 - 1);
                        Object[] objArr58 = new Object[1];
                        m(b46, b47, (byte) (b47 + 1), objArr58);
                        objE14 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize, i79, maximumFlingVelocity3, -323822119, false, (String) objArr58[0], null);
                    }
                    ((Field) objE14).set(null, objArr57);
                    try {
                        Long lValueOf6 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                        if (objE15 == null) {
                            int i80 = 1104 - (ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1));
                            int threadPriority6 = ((Process.getThreadPriority(0) + 20) >> 6) + 18;
                            char cIndexOf4 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 3187);
                            byte b48 = (byte) 0;
                            byte b49 = (byte) (b48 - 1);
                            Object[] objArr59 = new Object[1];
                            m(b48, b49, (byte) (b49 & 6), objArr59);
                            objE15 = com.assaabloy.mobilekeys.api.internal.e.a(i80, threadPriority6, cIndexOf4, -320442717, false, (String) objArr59[0], null);
                        }
                        ((Field) objE15).set(null, lValueOf6);
                        objArr5 = objArr57;
                    } catch (Exception unused5) {
                        throw new RuntimeException();
                    }
                } else {
                    Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE22 == null) {
                        int trimmedLength3 = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 1105;
                        int i81 = 19 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                        char packedPositionGroup = (char) (ExpandableListView.getPackedPositionGroup(r8) + 3186);
                        byte b50 = (byte) 0;
                        byte b51 = (byte) (b50 - 1);
                        Object[] objArr60 = new Object[1];
                        m(b50, b51, (byte) (b51 + 1), objArr60);
                        objE22 = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength3, i81, packedPositionGroup, -323822119, false, (String) objArr60[0], null);
                    }
                    Object[] objArr61 = (Object[]) ((Field) objE22).get(null);
                    objArr5 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i82 = ((int[]) objArr61[0])[0];
                    int i83 = ((int[]) objArr61[1])[0];
                    String str28 = (String) objArr61[2];
                    int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                    int i84 = ~((-542165523) | elapsedCpuTime);
                    int i85 = (-885430108) + ((542163456 | i84) * (-280)) + ((i84 | (~((-185547923) | elapsedCpuTime))) * 140);
                    int i86 = ~((-2067) | elapsedCpuTime);
                    int i87 = ~elapsedCpuTime;
                    int i88 = i85 + (((~(i87 | (-185545857))) | i86 | (~((-542163457) | i87))) * 140) + 39232338;
                    int i89 = (i88 << 13) ^ i88;
                    int i90 = i89 ^ (i89 >>> 17);
                    ((int[]) objArr5[3])[0] = i90 ^ (i90 << 5);
                }
                if (((int[]) objArr5[0])[0] == ((int[]) objArr5[1])[0]) {
                    new ArrayList().add((String) objArr5[2]);
                    throw null;
                }
                Object[] objArr62 = {new int[]{i}, new int[]{i}, str, new int[1]};
                int i91 = ((int[]) objArr5[3])[0];
                int i92 = ((int[]) objArr5[0])[0];
                int i93 = ((int[]) objArr5[1])[0];
                String str29 = (String) objArr5[2];
                int iIdentityHashCode5 = System.identityHashCode(this);
                int i94 = ~iIdentityHashCode5;
                int i95 = i91 + 1591501300 + (((~(237821797 | i94)) | 286466074) * 184) + ((iIdentityHashCode5 | 34396224) * (-184)) + ((~((-489891648) | i94)) * 184);
                int i96 = (i95 << 13) ^ i95;
                int i97 = i96 ^ (i96 >>> 17);
                ((int[]) objArr62[3])[0] = i97 ^ (i97 << 5);
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 == null) {
                    throw th3;
                }
                throw cause2;
            }
        }
        Object objE23 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
        if (objE23 == null) {
            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 1105;
            int iGreen = Color.green(0) + 18;
            char capsMode = (char) (3186 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
            byte b52 = (byte) 0;
            i2 = 2;
            c4 = 0;
            Object[] objArr63 = new Object[1];
            m(b52, (byte) (b52 - 1), (byte) $$a.length, objArr63);
            objE23 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, iGreen, capsMode, -319111259, false, (String) objArr63[0], null);
        } else {
            c4 = 0;
            i2 = 2;
        }
        Object[] objArr64 = (Object[]) ((Field) objE23).get(null);
        objArr = new Object[4];
        int[] iArr = new int[1];
        objArr[c4] = iArr;
        int[] iArr2 = new int[1];
        objArr[1] = iArr2;
        objArr[3] = new int[1];
        int i98 = ((int[]) objArr64[c4])[c4];
        int i99 = ((int[]) objArr64[1])[c4];
        String str30 = (String) objArr64[i2];
        iArr[c4] = i98;
        iArr2[c4] = i99;
        objArr[i2] = str30;
        int iActiveCount2 = Thread.activeCount();
        int i100 = ~iActiveCount2;
        int i101 = 1752089220 + (((~((-776768531) | i100)) | 738199570 | (~(49055085 | i100))) * (-1136)) + (((~((-776768531) | iActiveCount2)) | (~(49055085 | iActiveCount2)) | (~((-10486126) | i100))) * (-568)) + (((~(iActiveCount2 | (-738199571))) | (~(i100 | (-49055086))) | (~(776768530 | i100))) * 568) + 270163589;
        int i102 = (i101 << 13) ^ i101;
        int i103 = i102 ^ (i102 >>> 17);
        ((int[]) objArr[3])[c4] = i103 ^ (i103 << 5);
        str = strIntern;
        if (((int[]) objArr[0])[0] == ((int[]) objArr[1])[0]) {
            throw null;
        }
        i = (g + 71) % 128;
        Object[] objArr210 = new Object[4];
        objArr210[0] = new int[]{i20};
        objArr210[1] = new int[]{i21};
        objArr210[3] = new int[1];
        int i110 = ((int[]) objArr[3])[0];
        int i210 = ((int[]) objArr[0])[0];
        int i211 = ((int[]) objArr[1])[0];
        objArr210[i2] = (String) objArr[i2];
        int iActiveCount3 = Thread.activeCount();
        int i212 = ~iActiveCount3;
        int i213 = i110 + (-2122925757) + (((~((-437268040) | i212)) | 168830466) * 98) + (((~(i212 | (-290445406))) | (-437268040) | (~(290445405 | iActiveCount3))) * (-49)) + (((~(iActiveCount3 | (-437268040))) | (-459275872)) * 49);
        int i214 = (i213 << 13) ^ i213;
        int i215 = i214 ^ (i214 >>> 17);
        ((int[]) objArr210[3])[0] = i215 ^ (i215 << 5);
        i = (g + 61) % 128;
        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
        if (objE2 == null) {
            int mirror2 = AndroidCharacter.getMirror('0') + 1169;
            int iAlpha2 = Color.alpha(0) + 19;
            char cIndexOf5 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
            byte b110 = (byte) 0;
            byte b111 = (byte) (b110 - 1);
            Object[] objArr211 = new Object[1];
            m(b110, b111, (byte) (b111 & 8), objArr211);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(mirror2, iAlpha2, cIndexOf5, 1663354293, false, (String) objArr211[0], null);
        }
        j2 = ((Field) objE2).getLong(null);
        if (j2 != -1) {
            c2 = '\t';
            c3 = 7;
            int iIntValue4 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
            Object[] objArr212 = new Object[3];
            objArr212[i2] = 2051363451;
            objArr212[1] = num;
            objArr212[0] = Integer.valueOf(iIntValue4);
            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
            if (objE3 == null) {
                int i216 = (SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1)) + 1216;
                int keyRepeatTimeout2 = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19;
                char scrollBarFadeDuration2 = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                byte b112 = (byte) 0;
                byte b113 = (byte) (b112 - 1);
                Object[] objArr213 = new Object[1];
                m(b112, b113, (byte) (b113 & 7), objArr213);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i216, keyRepeatTimeout2, scrollBarFadeDuration2, -1463968880, false, (String) objArr213[0], new Class[]{cls, cls, cls});
            }
            Object[] objArr214 = (Object[]) ((Method) objE3).invoke(null, objArr212);
            objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE4 == null) {
                int iBlue2 = 1217 - Color.blue(0);
                int i217 = 19 - (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1));
                char maximumFlingVelocity4 = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                byte b213 = (byte) 0;
                Object[] objArr215 = new Object[1];
                m(b213, (byte) (b213 - 1), (byte) $$a.length, objArr215);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue2, i217, maximumFlingVelocity4, 1662870441, false, (String) objArr215[0], null);
            }
            ((Field) objE4).set(null, objArr214);
            Long lValueOf7 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
            if (objE5 == null) {
                int threadPriority7 = 1217 - ((Process.getThreadPriority(0) + 20) >> 6);
                int threadPriority8 = 19 - ((Process.getThreadPriority(0) + 20) >> 6);
                char c17 = (char) (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1));
                byte b214 = (byte) 0;
                byte b215 = (byte) (b214 - 1);
                Object[] objArr216 = new Object[1];
                m(b214, b215, (byte) (b215 & 8), objArr216);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority7, threadPriority8, c17, 1663354293, false, (String) objArr216[0], null);
            }
            ((Field) objE5).set(null, lValueOf7);
            objArr2 = objArr214;
        } else {
            c2 = '\t';
            c3 = 7;
            int iIntValue5 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
            Object[] objArr217 = new Object[3];
            objArr217[i2] = 2051363451;
            objArr217[1] = num;
            objArr217[0] = Integer.valueOf(iIntValue5);
            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
            if (objE3 == null) {
                int i218 = (SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1)) + 1216;
                int keyRepeatTimeout3 = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19;
                char scrollBarFadeDuration3 = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                byte b114 = (byte) 0;
                byte b115 = (byte) (b114 - 1);
                Object[] objArr218 = new Object[1];
                m(b114, b115, (byte) (b115 & 7), objArr218);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i218, keyRepeatTimeout3, scrollBarFadeDuration3, -1463968880, false, (String) objArr218[0], new Class[]{cls, cls, cls});
            }
            Object[] objArr219 = (Object[]) ((Method) objE3).invoke(null, objArr217);
            objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE4 == null) {
                int iBlue3 = 1217 - Color.blue(0);
                int i219 = 19 - (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1));
                char maximumFlingVelocity5 = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                byte b216 = (byte) 0;
                Object[] objArr2110 = new Object[1];
                m(b216, (byte) (b216 - 1), (byte) $$a.length, objArr2110);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue3, i219, maximumFlingVelocity5, 1662870441, false, (String) objArr2110[0], null);
            }
            ((Field) objE4).set(null, objArr219);
            Long lValueOf8 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
            if (objE5 == null) {
                int threadPriority9 = 1217 - ((Process.getThreadPriority(0) + 20) >> 6);
                int threadPriority10 = 19 - ((Process.getThreadPriority(0) + 20) >> 6);
                char c18 = (char) (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1));
                byte b217 = (byte) 0;
                byte b218 = (byte) (b217 - 1);
                Object[] objArr2111 = new Object[1];
                m(b217, b218, (byte) (b218 & 8), objArr2111);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority9, threadPriority10, c18, 1663354293, false, (String) objArr2111[0], null);
            }
            ((Field) objE5).set(null, lValueOf8);
            objArr2 = objArr219;
        }
        i5 = ((int[]) objArr2[8])[0];
        i10 = ((int[]) objArr2[4])[0];
        if (i10 == i5) {
            Object[] objArr313 = new Object[10];
            objArr313[4] = new int[]{i36};
            objArr313[8] = new int[]{i37};
            objArr313[c2] = new int[1];
            int i310 = ((int[]) objArr2[c2])[0];
            int i311 = ((int[]) objArr2[4])[0];
            int i312 = ((int[]) objArr2[8])[0];
            String str110 = (String) objArr2[5];
            String str111 = (String) objArr2[3];
            String str112 = (String) objArr2[c3];
            String str113 = (String) objArr2[1];
            String str114 = (String) objArr2[0];
            String str115 = (String) objArr2[6];
            String str116 = (String) objArr2[i2];
            objArr313[5] = str110;
            objArr313[3] = str111;
            objArr313[c3] = str112;
            objArr313[1] = str113;
            objArr313[0] = str114;
            objArr313[6] = str115;
            objArr313[i2] = str116;
            int i313 = ~System.identityHashCode(this);
            int i314 = i310 + (-1258247406) + (((-847257617) | i313) * 184) + (((~(i313 | 72652911)) | (-851452029)) * 184);
            int i410 = (i314 << 13) ^ i314;
            int i411 = i410 ^ (i410 >>> 17);
            ((int[]) objArr313[c2])[0] = i411 ^ (i411 << 5);
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add((String) objArr2[5]);
            arrayList2.add((String) objArr2[3]);
            arrayList2.add((String) objArr2[c3]);
            arrayList2.add((String) objArr2[1]);
            arrayList2.add((String) objArr2[0]);
            arrayList2.add((String) objArr2[6]);
            arrayList2.add((String) objArr2[i2]);
            Toast.makeText((Context) null, i10 / (((i10 - 1) * i10) % 2), 0).show();
            Object[] objArr314 = new Object[10];
            objArr314[4] = new int[]{i43};
            objArr314[8] = new int[]{i44};
            objArr314[c2] = new int[1];
            int i412 = ((int[]) objArr2[c2])[0];
            int i413 = ((int[]) objArr2[4])[0];
            int i414 = ((int[]) objArr2[8])[0];
            String str117 = (String) objArr2[5];
            String str118 = (String) objArr2[3];
            String str210 = (String) objArr2[c3];
            String str211 = (String) objArr2[1];
            String str212 = (String) objArr2[0];
            String str213 = (String) objArr2[6];
            String str214 = (String) objArr2[i2];
            objArr314[5] = str117;
            objArr314[3] = str118;
            objArr314[c3] = str210;
            objArr314[1] = str211;
            objArr314[0] = str212;
            objArr314[6] = str213;
            objArr314[i2] = str214;
            int iIdentityHashCode6 = System.identityHashCode(this);
            int i415 = ~iIdentityHashCode6;
            int i416 = (~((-877607623) | i415)) | 67768452;
            int i417 = ~(iIdentityHashCode6 | 920600574);
            int i418 = i412 + ((i416 | i417) * (-252)) + 886149746 + ((i417 | (~(i415 | (-809839171)))) * 252);
            int i419 = (i418 << 13) ^ i418;
            int i510 = i419 ^ (i419 >>> 17);
            ((int[]) objArr314[c2])[0] = i510 ^ (i510 << 5);
        }
        objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE6 == null) {
            int i511 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 1292;
            int windowTouchSlop4 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 19;
            char deadChar4 = (char) KeyEvent.getDeadChar(0, 0);
            byte b219 = (byte) 0;
            Object[] objArr315 = new Object[1];
            m(b219, (byte) (b219 - 1), (byte) $$a.length, objArr315);
            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(i511, windowTouchSlop4, deadChar4, 844058451, false, (String) objArr315[0], null);
        }
        j3 = ((Field) objE6).getLong(null);
        if (j3 != -1) {
            i = (g + 67) % 128;
            if (j3 + 1887 >= ((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                objE16 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                if (objE16 == null) {
                    int mode3 = 1293 - View.MeasureSpec.getMode(0);
                    int deadChar5 = KeyEvent.getDeadChar(0, 0) + 19;
                    char cRed2 = (char) Color.red(0);
                    byte b220 = (byte) 0;
                    byte b221 = (byte) (b220 - 1);
                    Object[] objArr316 = new Object[1];
                    m(b220, b221, (byte) (b221 & 8), objArr316);
                    objE16 = com.assaabloy.mobilekeys.api.internal.e.a(mode3, deadChar5, cRed2, 899096927, false, (String) objArr316[0], null);
                }
                Object[] objArr317 = (Object[]) ((Field) objE16).get(null);
                objArr3 = new Object[3];
                objArr3[0] = new int[]{i52};
                objArr3[1] = new int[]{i53};
                objArr3[i2] = new int[1];
                int i512 = ((int[]) objArr317[0])[0];
                int i513 = ((int[]) objArr317[1])[0];
                int iIdentityHashCode7 = System.identityHashCode(this);
                int i514 = ~iIdentityHashCode7;
                int i515 = ((((-304423714) + (((~((-599093776) | i514)) | 15574434) * (-865))) + ((~(iIdentityHashCode7 | 599093775)) * 865)) + (((~(15574434 | i514)) | (~(i514 | 599093775))) * 865)) - 459316548;
                int i516 = (i515 << 13) ^ i515;
                int i517 = i516 ^ (i516 >>> 17);
                ((int[]) objArr3[i2])[0] = i517 ^ (i517 << 5);
            } else {
                int iIntValue6 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                Object[] objArr318 = new Object[i2];
                objArr318[1] = -459316548;
                objArr318[0] = Integer.valueOf(iIntValue6);
                objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                if (objE7 == null) {
                    int trimmedLength4 = 1293 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    int offsetBefore5 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                    char cIndexOf6 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                    byte b2110 = (byte) 0;
                    byte b2111 = (byte) (b2110 - 1);
                    Object[] objArr319 = new Object[1];
                    m(b2110, b2111, (byte) (b2111 & 7), objArr319);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength4, offsetBefore5, cIndexOf6, -753260241, false, (String) objArr319[0], new Class[]{cls, cls});
                }
                objArr3 = (Object[]) ((Method) objE7).invoke(null, objArr318);
                objE8 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                if (objE8 == null) {
                    int iIndexOf6 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1293;
                    int iResolveSizeAndState3 = 19 - View.resolveSizeAndState(0, 0, 0);
                    char c19 = (char) ((SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1)) - 1);
                    byte b2112 = (byte) 0;
                    byte b310 = (byte) (b2112 - 1);
                    Object[] objArr3110 = new Object[1];
                    m(b2112, b310, (byte) (b310 & 8), objArr3110);
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf6, iResolveSizeAndState3, c19, 899096927, false, (String) objArr3110[0], null);
                }
                ((Field) objE8).set(null, objArr3);
                Long lValueOf9 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE9 == null) {
                    int gidForName3 = 1292 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                    int offsetBefore6 = 19 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    char c110 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    byte b311 = (byte) 0;
                    Object[] objArr3111 = new Object[1];
                    m(b311, (byte) (b311 - 1), (byte) $$a.length, objArr3111);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName3, offsetBefore6, c110, 844058451, false, (String) objArr3111[0], null);
                }
                ((Field) objE9).set(null, lValueOf9);
            }
        } else {
            int iIntValue7 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
            Object[] objArr3112 = new Object[i2];
            objArr3112[1] = -459316548;
            objArr3112[0] = Integer.valueOf(iIntValue7);
            objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
            if (objE7 == null) {
                int trimmedLength5 = 1293 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                int offsetBefore7 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                char cIndexOf7 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                byte b2113 = (byte) 0;
                byte b2114 = (byte) (b2113 - 1);
                Object[] objArr3113 = new Object[1];
                m(b2113, b2114, (byte) (b2114 & 7), objArr3113);
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength5, offsetBefore7, cIndexOf7, -753260241, false, (String) objArr3113[0], new Class[]{cls, cls});
            }
            objArr3 = (Object[]) ((Method) objE7).invoke(null, objArr3112);
            objE8 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE8 == null) {
                int iIndexOf7 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1293;
                int iResolveSizeAndState4 = 19 - View.resolveSizeAndState(0, 0, 0);
                char c111 = (char) ((SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1)) - 1);
                byte b2115 = (byte) 0;
                byte b312 = (byte) (b2115 - 1);
                Object[] objArr3114 = new Object[1];
                m(b2115, b312, (byte) (b312 & 8), objArr3114);
                objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf7, iResolveSizeAndState4, c111, 899096927, false, (String) objArr3114[0], null);
            }
            ((Field) objE8).set(null, objArr3);
            Long lValueOf10 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
            if (objE9 == null) {
                int gidForName4 = 1292 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                int offsetBefore8 = 19 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                char c112 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                byte b313 = (byte) 0;
                Object[] objArr3115 = new Object[1];
                m(b313, (byte) (b313 - 1), (byte) $$a.length, objArr3115);
                objE9 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName4, offsetBefore8, c112, 844058451, false, (String) objArr3115[0], null);
            }
            ((Field) objE9).set(null, lValueOf10);
        }
        obj = objArr3[1];
        i11 = ((int[]) obj)[0];
        obj2 = objArr3[0];
        i12 = ((int[]) obj2)[0];
        if (i12 == i11) {
            throw new RuntimeException(String.valueOf(i12));
        }
        Object[] objArr410 = {new int[1], new int[1], new int[1]};
        int i518 = ((int[]) objArr3[2])[0];
        int i519 = ((int[]) obj2)[0];
        int i610 = ((int[]) obj)[0];
        ((int[]) objArr410[0])[0] = i519;
        ((int[]) objArr410[1])[0] = i610;
        int iIdentityHashCode8 = System.identityHashCode(this);
        int i611 = ~iIdentityHashCode8;
        int i612 = i518 + 1801940180 + (((~(6138647 | i611)) | (~((-589657989) | iIdentityHashCode8))) * 210) + (((~(iIdentityHashCode8 | 595459991)) | (~(i611 | (-336645)))) * 210);
        int i613 = (i612 << 13) ^ i612;
        int i614 = i613 ^ (i613 >>> 17);
        ((int[]) objArr410[2])[0] = i614 ^ (i614 << 5);
        this.e.d(bArr);
        objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE10 == null) {
            int iIndexOf8 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1106;
            int windowTouchSlop5 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 18;
            char c113 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 3185);
            byte b314 = (byte) 0;
            byte b315 = (byte) (b314 - 1);
            Object[] objArr411 = new Object[1];
            m(b314, b315, (byte) (b315 & 8), objArr411);
            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf8, windowTouchSlop5, c113, -335408735, false, (String) objArr411[0], null);
        }
        j4 = ((Field) objE10).getLong(null);
        if (j4 != -1) {
            Object[] objArr412 = new Object[1];
            k("串\ud8e3뫒鲭纯傀㉶ᐕ\uf64d젥ꨎ豉濉䇒⎮֪\ue782르魲絖弄ㄑጐ\uf2ee퓝뛁", 8682 - (SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1)), objArr412);
            Class<?> cls7 = Class.forName(((String) objArr412[0]).intern());
            Object[] objArr413 = new Object[1];
            k("龜嚺Ꙁ\uf617䞭靝\ue712㒈葌퐗▦畔씃ኪ扊눈λ卑", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 44971, objArr413);
            applicationContext = (Context) cls7.getMethod(((String) objArr413[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            Object[] objArr414 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, 259002442};
            byte[] bArr4 = $$d;
            Object[] objArr415 = new Object[1];
            n((byte) (-bArr4[109]), bArr4[17], (byte) 45, objArr415);
            Class<?> cls8 = Class.forName((String) objArr415[0]);
            byte b316 = bArr4[12];
            Object[] objArr416 = new Object[1];
            n(b316, (byte) (b316 | 113), (byte) (bArr4[5] - 1), objArr416);
            String str215 = (String) objArr416[0];
            Object[] objArr417 = new Object[1];
            o(new int[]{150557132, 615216966, -873048581, 1269391052, 1177584938, 201848311, -304967859, -2043681156, 1976924047, 1505896063, 1396674048, -1058004651}, (ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1)) + 24, objArr417);
            objArr4 = (Object[]) cls8.getMethod(str215, Class.forName((String) objArr417[0]), cls, cls, cls).invoke(null, objArr414);
            if (applicationContext != null) {
                objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE11 == null) {
                    int iLastIndexOf3 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1106;
                    int threadPriority11 = 18 - ((Process.getThreadPriority(0) + 20) >> 6);
                    char c114 = (char) (3187 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                    byte b317 = (byte) 0;
                    byte b318 = (byte) (b317 - 1);
                    Object[] objArr418 = new Object[1];
                    m(b317, b318, (byte) (b318 & 5), objArr418);
                    objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf3, threadPriority11, c114, -319531486, false, (String) objArr418[0], null);
                }
                ((Field) objE11).set(null, objArr4);
                Long lValueOf11 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                if (objE12 == null) {
                    int iResolveOpacity3 = 1105 - Drawable.resolveOpacity(0, 0);
                    int iIndexOf9 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                    char size2 = (char) (3186 - View.MeasureSpec.getSize(0));
                    byte b319 = (byte) 0;
                    byte b410 = (byte) (b319 - 1);
                    Object[] objArr419 = new Object[1];
                    m(b319, b410, (byte) (b410 & 8), objArr419);
                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity3, iIndexOf9, size2, -335408735, false, (String) objArr419[0], null);
                }
                ((Field) objE12).set(null, lValueOf11);
            }
        } else {
            Object[] objArr4110 = new Object[1];
            k("串\ud8e3뫒鲭纯傀㉶ᐕ\uf64d젥ꨎ豉濉䇒⎮֪\ue782르魲絖弄ㄑጐ\uf2ee퓝뛁", 8682 - (SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1)), objArr4110);
            Class<?> cls9 = Class.forName(((String) objArr4110[0]).intern());
            Object[] objArr4111 = new Object[1];
            k("龜嚺Ꙁ\uf617䞭靝\ue712㒈葌퐗▦畔씃ኪ扊눈λ卑", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 44971, objArr4111);
            applicationContext = (Context) cls9.getMethod(((String) objArr4111[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            Object[] objArr4112 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, 259002442};
            byte[] bArr5 = $$d;
            Object[] objArr4113 = new Object[1];
            n((byte) (-bArr5[109]), bArr5[17], (byte) 45, objArr4113);
            Class<?> cls10 = Class.forName((String) objArr4113[0]);
            byte b3110 = bArr5[12];
            Object[] objArr4114 = new Object[1];
            n(b3110, (byte) (b3110 | 113), (byte) (bArr5[5] - 1), objArr4114);
            String str216 = (String) objArr4114[0];
            Object[] objArr4115 = new Object[1];
            o(new int[]{150557132, 615216966, -873048581, 1269391052, 1177584938, 201848311, -304967859, -2043681156, 1976924047, 1505896063, 1396674048, -1058004651}, (ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1)) + 24, objArr4115);
            objArr4 = (Object[]) cls10.getMethod(str216, Class.forName((String) objArr4115[0]), cls, cls, cls).invoke(null, objArr4112);
            if (applicationContext != null) {
                objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE11 == null) {
                    int iLastIndexOf4 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1106;
                    int threadPriority12 = 18 - ((Process.getThreadPriority(0) + 20) >> 6);
                    char c115 = (char) (3187 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                    byte b3111 = (byte) 0;
                    byte b3112 = (byte) (b3111 - 1);
                    Object[] objArr4116 = new Object[1];
                    m(b3111, b3112, (byte) (b3112 & 5), objArr4116);
                    objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf4, threadPriority12, c115, -319531486, false, (String) objArr4116[0], null);
                }
                ((Field) objE11).set(null, objArr4);
                Long lValueOf12 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                if (objE12 == null) {
                    int iResolveOpacity4 = 1105 - Drawable.resolveOpacity(0, 0);
                    int iIndexOf10 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                    char size3 = (char) (3186 - View.MeasureSpec.getSize(0));
                    byte b3113 = (byte) 0;
                    byte b411 = (byte) (b3113 - 1);
                    Object[] objArr4117 = new Object[1];
                    m(b3113, b411, (byte) (b411 & 8), objArr4117);
                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity4, iIndexOf10, size3, -335408735, false, (String) objArr4117[0], null);
                }
                ((Field) objE12).set(null, lValueOf12);
            }
        }
        i13 = ((int[]) objArr4[1])[0];
        i14 = ((int[]) objArr4[0])[0];
        if (i14 == i13) {
            throw new RuntimeException(String.valueOf(i14));
        }
        g = (i + 115) % 128;
        Object[] objArr510 = {new int[]{i72}, new int[]{i73}, str27, new int[1]};
        int i710 = ((int[]) objArr4[3])[0];
        int i711 = ((int[]) objArr4[0])[0];
        int i712 = ((int[]) objArr4[1])[0];
        String str217 = (String) objArr4[2];
        int iElapsedRealtime3 = (int) SystemClock.elapsedRealtime();
        int i713 = ~iElapsedRealtime3;
        int i714 = (~((-402765060) | i713)) | 134325250 | (~(324948385 | i713));
        int i715 = i710 + (-605089152) + (((~(iElapsedRealtime3 | (-56508577))) | i714) * 590) + (i714 * (-1180)) + (((~((-324948386) | i713)) | (~(i713 | 402765059))) * 590);
        int i716 = (i715 << 13) ^ i715;
        int i717 = i716 ^ (i716 >>> 17);
        ((int[]) objArr510[3])[0] = i717 ^ (i717 << 5);
        objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE13 == null) {
            int absoluteGravity2 = 1105 - Gravity.getAbsoluteGravity(0, 0);
            int iResolveOpacity5 = 18 - Drawable.resolveOpacity(0, 0);
            char c116 = (char) (3185 - (ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1)));
            byte b412 = (byte) 0;
            byte b413 = (byte) (b412 - 1);
            Object[] objArr511 = new Object[1];
            m(b412, b413, (byte) (b413 & 6), objArr511);
            objE13 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity2, iResolveOpacity5, c116, -320442717, false, (String) objArr511[0], null);
        }
        j5 = ((Field) objE13).getLong(null);
        if (j5 != -1) {
            Object[] objArr512 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 39232338};
            byte[] bArr6 = $$d;
            Object[] objArr513 = new Object[1];
            n((byte) (-bArr6[109]), (byte) 117, (byte) ($$e & 234), objArr513);
            Class<?> cls11 = Class.forName((String) objArr513[0]);
            byte b414 = bArr6[12];
            Object[] objArr514 = new Object[1];
            n(b414, (byte) (b414 | 113), (byte) (bArr6[5] - 1), objArr514);
            Object[] objArr515 = (Object[]) cls11.getMethod((String) objArr514[0], cls, cls).invoke(null, objArr512);
            objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE14 == null) {
                int scrollBarSize2 = (ViewConfiguration.getScrollBarSize() >> 8) + 1105;
                int i718 = 19 - (ViewConfiguration.getZoomControlsTimeout() > r8 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r8 ? 0 : -1));
                char maximumFlingVelocity6 = (char) (3186 - (ViewConfiguration.getMaximumFlingVelocity() >> 16));
                byte b415 = (byte) 0;
                byte b416 = (byte) (b415 - 1);
                Object[] objArr516 = new Object[1];
                m(b415, b416, (byte) (b416 + 1), objArr516);
                objE14 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize2, i718, maximumFlingVelocity6, -323822119, false, (String) objArr516[0], null);
            }
            ((Field) objE14).set(null, objArr515);
            Long lValueOf13 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE15 == null) {
                int i810 = 1104 - (ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1));
                int threadPriority13 = ((Process.getThreadPriority(0) + 20) >> 6) + 18;
                char cIndexOf8 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 3187);
                byte b417 = (byte) 0;
                byte b418 = (byte) (b417 - 1);
                Object[] objArr517 = new Object[1];
                m(b417, b418, (byte) (b418 & 6), objArr517);
                objE15 = com.assaabloy.mobilekeys.api.internal.e.a(i810, threadPriority13, cIndexOf8, -320442717, false, (String) objArr517[0], null);
            }
            ((Field) objE15).set(null, lValueOf13);
            objArr5 = objArr515;
        } else {
            Object[] objArr518 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 39232338};
            byte[] bArr7 = $$d;
            Object[] objArr519 = new Object[1];
            n((byte) (-bArr7[109]), (byte) 117, (byte) ($$e & 234), objArr519);
            Class<?> cls12 = Class.forName((String) objArr519[0]);
            byte b419 = bArr7[12];
            Object[] objArr5110 = new Object[1];
            n(b419, (byte) (b419 | 113), (byte) (bArr7[5] - 1), objArr5110);
            Object[] objArr5111 = (Object[]) cls12.getMethod((String) objArr5110[0], cls, cls).invoke(null, objArr518);
            objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE14 == null) {
                int scrollBarSize3 = (ViewConfiguration.getScrollBarSize() >> 8) + 1105;
                int i719 = 19 - (ViewConfiguration.getZoomControlsTimeout() > r8 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r8 ? 0 : -1));
                char maximumFlingVelocity7 = (char) (3186 - (ViewConfiguration.getMaximumFlingVelocity() >> 16));
                byte b4110 = (byte) 0;
                byte b4111 = (byte) (b4110 - 1);
                Object[] objArr5112 = new Object[1];
                m(b4110, b4111, (byte) (b4111 + 1), objArr5112);
                objE14 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize3, i719, maximumFlingVelocity7, -323822119, false, (String) objArr5112[0], null);
            }
            ((Field) objE14).set(null, objArr5111);
            Long lValueOf14 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE15 == null) {
                int i811 = 1104 - (ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1));
                int threadPriority14 = ((Process.getThreadPriority(0) + 20) >> 6) + 18;
                char cIndexOf9 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 3187);
                byte b4112 = (byte) 0;
                byte b4113 = (byte) (b4112 - 1);
                Object[] objArr5113 = new Object[1];
                m(b4112, b4113, (byte) (b4113 & 6), objArr5113);
                objE15 = com.assaabloy.mobilekeys.api.internal.e.a(i811, threadPriority14, cIndexOf9, -320442717, false, (String) objArr5113[0], null);
            }
            ((Field) objE15).set(null, lValueOf14);
            objArr5 = objArr5111;
        }
        if (((int[]) objArr5[0])[0] == ((int[]) objArr5[1])[0]) {
            new ArrayList().add((String) objArr5[2]);
            throw null;
        }
        Object[] objArr65 = {new int[]{i92}, new int[]{i93}, str29, new int[1]};
        int i910 = ((int[]) objArr5[3])[0];
        int i911 = ((int[]) objArr5[0])[0];
        int i912 = ((int[]) objArr5[1])[0];
        String str218 = (String) objArr5[2];
        int iIdentityHashCode9 = System.identityHashCode(this);
        int i913 = ~iIdentityHashCode9;
        int i914 = i910 + 1591501300 + (((~(237821797 | i913)) | 286466074) * 184) + ((iIdentityHashCode9 | 34396224) * (-184)) + ((~((-489891648) | i913)) * 184);
        int i915 = (i914 << 13) ^ i914;
        int i916 = i915 ^ (i915 >>> 17);
        ((int[]) objArr65[3])[0] = i916 ^ (i916 << 5);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.l.e e(@NotNull com.assaabloy.mobilekeys.api.internal.l.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.internal.l.e.b bVar2 = new com.assaabloy.mobilekeys.api.internal.l.e.b(this.e, this.a, this, this.c, com.assaabloy.seos.c.n.b);
        try {
            try {
                byte[] seosAppletAid = SeosConstants.getSeosAppletAid();
                Intrinsics.checkNotNullExpressionValue(seosAppletAid, ResidentOffersDataFactory.EMPTY_STRING);
                bVar2.d(seosAppletAid);
                com.assaabloy.mobilekeys.api.internal.l.e eVar = new com.assaabloy.mobilekeys.api.internal.l.e(new SeosOfflineScriptExecutor(bVar2).execute(bVar.a()));
                CloseableKt.closeFinally(bVar2, (Throwable) null);
                int i2 = i + 1;
                g = i2 % 128;
                if (i2 % 2 == 0) {
                    return eVar;
                }
                throw null;
            } catch (IOException e) {
                InternalErrorCode internalErrorCode = InternalErrorCode.SECURE_ELEMENT_ERROR;
                Object[] objArr = new Object[1];
                k("濫쥐馧槷㡕ࢩ\ud8baꭃ箣䮹ᩓ\ueabb뫽赖嶷ⷫﱑ쳡鳽潄㾭\u0ff0\ude4b꺩绸", 12373 - KeyEvent.normalizeMetaState(0), objArr);
                throw new ApiException(internalErrorCode, e, ((String) objArr[0]).intern(), MobileKeysApiAdditionalErrorCode.COMMAND_EXECUTE_FAILED);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(bVar2, th2);
                throw th3;
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    public final boolean a() {
        g = (i + 47) % 128;
        this.a.b();
        b((int) SystemClock.elapsedRealtime(), Process.myPid(), new Random().nextInt(915759562), Thread.activeCount(), -356375339, new Object[]{this}, 356375339);
        g = (i + 73) % 128;
        return true;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final Session b(@NotNull SessionParameters sessionParameters) throws SessionException {
        Intrinsics.checkNotNullParameter(sessionParameters, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.internal.l.e.b bVar = new com.assaabloy.mobilekeys.api.internal.l.e.b(this.e, this.a, this, this.c, com.assaabloy.seos.c.n.b);
        ApduCommand apduCommandCreateCommand = SelectionCommands.selectSeosByAID().createCommand(null);
        Intrinsics.checkNotNullExpressionValue(apduCommandCreateCommand, ResidentOffersDataFactory.EMPTY_STRING);
        bVar.process(apduCommandCreateCommand);
        Session sessionEstablishSession = new SeosConnection(bVar).establishSession(sessionParameters);
        Intrinsics.checkNotNullExpressionValue(sessionEstablishSession, ResidentOffersDataFactory.EMPTY_STRING);
        e eVar = new e(sessionEstablishSession, bVar);
        int i2 = g + 31;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            return eVar;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    public final void a(@Nullable byte[] bArr) {
        b(Process.myUid(), Thread.currentThread().getPriority(), (int) Thread.currentThread().getId(), (int) Thread.currentThread().getId(), 243054061, new Object[]{this, bArr}, -243054060);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.l.e.a
    @NotNull
    public final SecureElementConnection.UninstallResult d(@Nullable AsynchronousUninstallParameters asynchronousUninstallParameters) {
        int i2 = g + 61;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            a();
            return SecureElementConnection.UninstallResult.OK;
        }
        a();
        SecureElementConnection.UninstallResult uninstallResult = SecureElementConnection.UninstallResult.OK;
        throw null;
    }

    public final synchronized void d(@NotNull SecureElementListener secureElementListener) {
        int i2 = i + 107;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(secureElementListener, ResidentOffersDataFactory.EMPTY_STRING);
            this.b = CollectionsKt.plus(this.b, secureElementListener);
        } else {
            Intrinsics.checkNotNullParameter(secureElementListener, ResidentOffersDataFactory.EMPTY_STRING);
            this.b = CollectionsKt.plus(this.b, secureElementListener);
            throw null;
        }
    }

    private static /* synthetic */ Object d(Object[] objArr) throws Throwable {
        c cVar = (c) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        i = (g + 57) % 128;
        cVar.e.c(bArr);
        int i2 = g + 117;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    static void d() {
        f = new int[]{1264690515, 1415785730, -1382617915, -1507320780, 1376171741, -1104822408, -725628349, 107011388, 64373910, 167999546, 1345278455, 1653905063, 1507437528, 1780340489, -1506768067, 1881446960, -597390790, -21886939};
    }
}
