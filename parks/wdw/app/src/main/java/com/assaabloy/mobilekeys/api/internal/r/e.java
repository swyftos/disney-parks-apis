package com.assaabloy.mobilekeys.api.internal.r;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.ProgressType;
import com.assaabloy.mobilekeys.api.Region;
import com.assaabloy.mobilekeys.api.internal.statistics.q;
import com.assaabloy.mobilekeys.api.internal.statistics.s;
import com.assaabloy.mobilekeys.api.secureelement.AsynchronousUninstallParameters;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementConnection;
import com.assaabloy.mobilekeys.endpointApi.dto.CommandStatus;
import com.assaabloy.mobilekeys.endpointApi.dto.SeosAcknowledgement;
import com.assaabloy.mobilekeys.endpointApi.dto.SeosCommand;
import com.assaabloy.mobilekeys.endpointApi.dto.SeosCommandType;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public abstract class e extends d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static int g;
    private static int h;
    private static int j;
    private final com.assaabloy.mobilekeys.api.internal.b.a a;
    private String b;
    private final com.assaabloy.mobilekeys.api.internal.l.e.a c;
    private final com.assaabloy.mobilekeys.api.internal.statistics.h d;
    private String e;
    private boolean f;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.r.e$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[SeosCommandType.values().length];
            c = iArr;
            try {
                iArr[SeosCommandType.ISSUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[SeosCommandType.REVOKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[SeosCommandType.UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[SeosCommandType.UNINSTALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(byte r6, short r7, byte r8) {
        /*
            int r6 = r6 * 3
            int r0 = 1 - r6
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.r.e.$$c
            int r8 = r8 * 2
            int r8 = 104 - r8
            int r7 = r7 * 4
            int r7 = 3 - r7
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L19
            r4 = r6
            r8 = r7
            r3 = r2
            goto L2e
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            int r7 = r7 + 1
            r4 = r1[r7]
            int r3 = r3 + 1
            r5 = r8
            r8 = r7
            r7 = r5
        L2e:
            int r7 = r7 + r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.e.$$g(byte, short, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        h = 0;
        j = 1;
        g = -2108220234;
    }

    protected e(String str, String str2, com.assaabloy.mobilekeys.api.internal.b.a aVar, com.assaabloy.mobilekeys.api.internal.f.c cVar, com.assaabloy.mobilekeys.api.internal.l.e.a aVar2, MobileKeysCallback mobileKeysCallback, com.assaabloy.mobilekeys.api.internal.statistics.h hVar) {
        super(cVar, mobileKeysCallback);
        this.f = false;
        this.e = str;
        this.b = str2;
        this.a = aVar;
        this.c = aVar2;
        this.d = hVar;
    }

    public static /* synthetic */ Object b(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) {
        int i11 = ~i4;
        int i12 = ~i2;
        int i13 = (~i3) | i12;
        int i14 = i11 | (~i13);
        int i15 = i3 | i12;
        int i16 = ~(i13 | i4);
        int i17 = i2 + i4 + i5 + (1075552530 * i) + ((-1519595880) * i10);
        int i18 = i17 * i17;
        int i19 = (((-1050772794) * i2) - 1639710720) + ((-2116975300) * i4) + (i14 * (-533101253)) + (533101253 * i15) + ((-533101253) * i16) + ((-1583874048) * i5) + ((-189792256) * i) + (1111490560 * i10) + (1415839744 * i18);
        int i20 = (i2 * 251836610) + 257048825 + (i4 * 251838484) + (i14 * 937) + (i15 * (-937)) + (i16 * 937) + (i5 * 251837547) + (i * 1710852742) + (i10 * (-1855850104)) + (i18 * (-1244921856));
        return i19 + ((i20 * i20) * (-1300496384)) != 1 ? c(objArr) : a(objArr);
    }

    private String d(String str) throws Throwable {
        int i = j + 97;
        h = i % 128;
        if (i % 2 != 0) {
            o.d(this.e, this.b, str);
            throw null;
        }
        String strD = o.d(this.e, this.b, str);
        h = (j + 105) % 128;
        return strD;
    }

    static void init$0() {
        $$a = new byte[]{107, 8, -89, -111};
        $$b = 79;
    }

    static void init$1() {
        $$c = new byte[]{24, -42, 58, -116};
        $$f = 37;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x014d  */
    /* JADX WARN: Code duplicated, block: B:38:0x014e  */
    private static void k(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        $10 = ($11 + 63) % 128;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr = new char[i2];
        mVar.d = 0;
        while (true) {
            int i5 = mVar.d;
            if (i5 >= i2) {
                break;
            }
            $11 = ($10 + 75) % 128;
            char c = charArray[i5];
            mVar.e = c;
            char c2 = (char) (i3 + c);
            cArr[i5] = c2;
            try {
                Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(g)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int iMakeMeasureSpec = 1274 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    int i10 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 19;
                    char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                    i4 = 224540892;
                    byte b = (byte) 0;
                    byte b2 = b;
                    String str$$g = $$g(b, b2, (byte) (b2 + 1));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, i10, bitsPerPixel, 852698796, false, str$$g, new Class[]{cls, cls});
                } else {
                    i4 = 224540892;
                }
                cArr[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Drawable.resolveOpacity(0, 0) + 1161, 19 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 4786), -1425669691, false, $$g(b3, b4, b4), new Class[]{Object.class, Object.class});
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
        if (i > 0) {
            mVar.c = i;
            char[] cArr2 = new char[i2];
            System.arraycopy(cArr, 0, cArr2, 0, i2);
            int i11 = mVar.c;
            System.arraycopy(cArr2, 0, cArr, i2 - i11, i11);
            int i12 = mVar.c;
            System.arraycopy(cArr2, i12, cArr, 0, i2 - i12);
        }
        if (z) {
            char[] cArr3 = new char[i2];
            mVar.d = 0;
            while (true) {
                int i13 = mVar.d;
                if (i13 >= i2) {
                    break;
                }
                cArr3[i13] = cArr[(i2 - i13) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getSize(0) + 1161, 18 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (4786 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), -1425669691, false, $$g(b5, b10, b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    private static void l(short s, byte b, short s2, Object[] objArr) {
        int i = s * 3;
        int i2 = (b * 4) + 4;
        int i3 = (s2 * 3) + 99;
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[i + 1];
        int i4 = -1;
        if (bArr == null) {
            i2++;
            i3 += -i;
        }
        while (true) {
            i4++;
            bArr2[i4] = (byte) i3;
            if (i4 == i) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                byte b2 = bArr[i2];
                i2++;
                i3 += -b2;
            }
        }
    }

    protected final String a() {
        int i = j;
        String str = this.e;
        h = (i + 17) % 128;
        return str;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.r.d
    protected final void c() {
        int i = h + 71;
        j = i % 128;
        if (i % 2 != 0) {
            this.a.b(this.b, System.currentTimeMillis());
        } else {
            this.a.b(this.b, System.currentTimeMillis());
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.r.d
    protected abstract com.assaabloy.mobilekeys.api.internal.f.a d(com.assaabloy.mobilekeys.api.internal.f.c cVar) throws com.assaabloy.mobilekeys.api.internal.f.f;

    protected final String e() {
        return (String) b((int) Runtime.getRuntime().maxMemory(), new Object[]{this}, -1821442385, (int) SystemClock.uptimeMillis(), 1821442385, (int) SystemClock.uptimeMillis(), Thread.currentThread().getPriority());
    }

    protected final String h() {
        h = (j + 113) % 128;
        String strR = this.a.r();
        h = (j + 1) % 128;
        return strR;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x020f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0210  */
    /* JADX WARN: Code duplicated, block: B:27:0x0219 A[Catch: all -> 0x0604, TryCatch #3 {all -> 0x0604, blocks: (B:25:0x0213, B:27:0x0219, B:28:0x0251), top: B:87:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x030e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0364  */
    /* JADX WARN: Code duplicated, block: B:35:0x03b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:39:0x03eb A[Catch: Exception -> 0x03e8, TRY_LEAVE, TryCatch #5 {Exception -> 0x03e8, blocks: (B:36:0x03b1, B:39:0x03eb, B:42:0x042c, B:43:0x0434, B:45:0x043c, B:46:0x0442, B:40:0x03f5), top: B:91:0x03b1, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x042c A[Catch: Exception -> 0x03e8, TRY_ENTER, TryCatch #5 {Exception -> 0x03e8, blocks: (B:36:0x03b1, B:39:0x03eb, B:42:0x042c, B:43:0x0434, B:45:0x043c, B:46:0x0442, B:40:0x03f5), top: B:91:0x03b1, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0434 A[Catch: Exception -> 0x03e8, TryCatch #5 {Exception -> 0x03e8, blocks: (B:36:0x03b1, B:39:0x03eb, B:42:0x042c, B:43:0x0434, B:45:0x043c, B:46:0x0442, B:40:0x03f5), top: B:91:0x03b1, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x047f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0481 A[Catch: Exception -> 0x047f, TRY_LEAVE, TryCatch #2 {Exception -> 0x047f, blocks: (B:47:0x0443, B:50:0x0481, B:52:0x04ba, B:54:0x04c2, B:55:0x04c8, B:51:0x048b), top: B:86:0x0443, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:60:0x0501 A[Catch: Exception -> 0x04ff, TRY_LEAVE, TryCatch #0 {Exception -> 0x04ff, blocks: (B:57:0x04cb, B:60:0x0501, B:62:0x0541, B:64:0x0549, B:65:0x054f, B:61:0x050b), top: B:83:0x04cb, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0552  */
    /* JADX WARN: Code duplicated, block: B:69:0x055c  */
    /* JADX WARN: Code duplicated, block: B:83:0x04cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x03b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3, types: [long] */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    private static /* synthetic */ Object a(Object[] objArr) throws Throwable {
        ?? r16;
        float f;
        Object[] objArr2;
        Object objE;
        long j2;
        int i;
        int i2;
        Object[] objArr3;
        String str;
        boolean zEquals;
        boolean zEquals2;
        File file;
        FileReader fileReader;
        BufferedReader bufferedReader;
        File file2;
        FileReader fileReader2;
        BufferedReader bufferedReader2;
        File file3;
        FileReader fileReader3;
        BufferedReader bufferedReader3;
        String line;
        Object[] objArr4;
        int iIntValue = ((Number) objArr[0]).intValue();
        int iIntValue2 = ((Number) objArr[1]).intValue();
        h = (j + 119) % 128;
        long j3 = 0;
        j3 = 0;
        float f2 = 0.0f;
        try {
            Object[] objArr5 = new Object[1];
            k(7 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), false, "\b\uffff�\u000e\uffff\ufffe\u0003\r\uffde\uffff￼\u000f\u0001\u0001\uffff\f\uffdd\t\b", 19 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 132, objArr5);
            String strIntern = ((String) objArr5[0]).intern();
            Object[] objArr6 = new Object[1];
            k(16 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), false, "\r\u0002\u0007\u0000\uffdf\b\u000b\uffdd\ufffe\ufffb\u000e\u0000\u0000\ufffe\u000b\u0010\ufffa\u0002", 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 133, objArr6);
            String[] strArr = {strIntern, ((String) objArr6[0]).intern()};
            int i3 = 0;
            r16 = "\r\u0002\u0007\u0000\uffdf\b\u000b\uffdd\ufffe\ufffb\u000e\u0000\u0000\ufffe\u000b\u0010\ufffa\u0002";
            while (true) {
                try {
                    if (i3 < 2) {
                        String str2 = strArr[i3];
                        Object[] objArr7 = new Object[1];
                        k(15 - (KeyEvent.getMaxKeyCode() >> 16), true, "\u0015\u0002\u0005￤ￎ\u0013\u000fￎ\u0004\t\u000f\u0012\u0004\u000e\u0001\u0007", 16 - (ExpandableListView.getPackedPositionForGroup(0) > j3 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j3 ? 0 : -1)), 126 - (Process.myTid() >> 22), objArr7);
                        Class<?> cls = Class.forName(((String) objArr7[0]).intern());
                        if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                            j = (h + 117) % 128;
                            int i4 = iIntValue ^ 1;
                            objArr2 = new Object[4];
                            int[] iArr = new int[1];
                            objArr2[0] = iArr;
                            int[] iArr2 = new int[1];
                            objArr2[1] = iArr2;
                            r16 = j3;
                            objArr2[3] = new int[1];
                            iArr[0] = iIntValue;
                            iArr2[0] = i4;
                            objArr2[2] = null;
                            int iUptimeMillis = (int) SystemClock.uptimeMillis();
                            int i5 = ~((-1056324843) | iUptimeMillis);
                            int i10 = ~iUptimeMillis;
                            int i11 = (-1420376028) + ((i5 | (~((-328611398) | i10))) * (-1808)) + (((~((-744491179) | iUptimeMillis)) | (~(i10 | (-16777734)))) * 904) + (((~(iUptimeMillis | 328611397)) | 311833664 | (~(1056324842 | i10))) * 904) + 16 + iIntValue2;
                            int i12 = (i11 << 13) ^ i11;
                            int i13 = i12 ^ (i12 >>> 17);
                            ((int[]) objArr2[3])[0] = i13 ^ (i13 << 5);
                            f = 0.0f;
                            break;
                        }
                        long j4 = j3;
                        i3++;
                        h = (j + 3) % 128;
                        j3 = j4;
                        r16 = j4;
                        f = f2;
                        objArr2 = new Object[]{new int[]{iIntValue}, new int[]{iIntValue ^ 2}, null, new int[1]};
                        int i14 = ~new Random().nextInt();
                        int i15 = ((((-910971576) + (((~((-280117437) | i14)) | (-447596009)) * (-933))) + (((~(i14 | (-447596009))) | 168658240) * 933)) - 2095878913) + iIntValue2;
                        int i16 = (i15 << 13) ^ i15;
                        int i17 = i16 ^ (i16 >>> 17);
                        ((int[]) objArr2[3])[0] = i17 ^ (i17 << 5);
                        if (iIntValue != ((int[]) objArr2[1])[0]) {
                            return objArr2;
                        }
                        try {
                            objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                            if (objE == null) {
                                int iNormalizeMetaState = 1915 - KeyEvent.normalizeMetaState(0);
                                int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 19;
                                char touchSlop2 = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 51163);
                                byte b = (byte) 0;
                                byte b2 = b;
                                Object[] objArr8 = new Object[1];
                                l(b, b2, b2, objArr8);
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState, touchSlop, touchSlop2, -895790441, false, (String) objArr8[0], new Class[0]);
                            }
                            long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                            long j5 = 137632005;
                            long j10 = 85;
                            long j11 = (j10 * j5) + (j10 * jLongValue);
                            long j12 = -84;
                            long j13 = -1;
                            long j14 = j5 ^ j13;
                            long j15 = jLongValue ^ j13;
                            long jMyTid = Process.myTid();
                            long j16 = jMyTid ^ j13;
                            long j17 = j5 | jLongValue;
                            long j18 = (j16 | jLongValue) ^ j13;
                            j2 = j11 + ((((j14 | j15) ^ j13) | ((j14 | j16) ^ j13) | ((j15 | j16) ^ j13) | ((j17 | jMyTid) ^ j13)) * j12) + (j12 * (j5 | ((j15 | jMyTid) ^ j13) | j18)) + (((long) 84) * (j18 | (j17 ^ j13))) + ((long) 211566818);
                            int startUptimeMillis = (int) Process.getStartUptimeMillis();
                            int i18 = ~startUptimeMillis;
                            i = ((int) (j2 >> 32)) & ((-802173004) + (((-744139554) | i18) * (-369)) + (((~(2105211699 | i18)) | (-752529186)) * (-369)) + (((~(startUptimeMillis | (-2105211700))) | 1361072146 | (~(i18 | (-8389633)))) * 369));
                            i2 = ~((int) Process.getStartUptimeMillis());
                            if ((i | (((int) j2) & ((-1039614659) + (((-328962) | i2) * 184) + (((~(i2 | (-1779932418))) | 2121980502) * 184)))) == 1) {
                                objArr3 = new Object[]{new int[]{iIntValue}, new int[]{iIntValue ^ 10}, null, new int[1]};
                                int priority = Thread.currentThread().getPriority();
                                int i19 = ~priority;
                                int i20 = (~((-204564868) | i19)) | 1138818;
                                int i21 = ~(priority | (-319722529));
                                int i22 = 1210794902 + ((i20 | i21) * (-713)) + (i21 * 1426) + ((~((-523148578) | i19)) * 713) + 16 + iIntValue2;
                                int i23 = (i22 << 13) ^ i22;
                                int i24 = i23 ^ (i23 >>> 17);
                                ((int[]) objArr3[3])[0] = i24 ^ (i24 << 5);
                            } else {
                                objArr3 = new Object[]{new int[]{iIntValue}, new int[]{iIntValue}, null, new int[1]};
                                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                                int i25 = 2144714172 + (((~((-746588167) | (~iElapsedRealtime))) | 18874721) * (-591)) + ((iElapsedRealtime | (-746588167)) * 591) + iIntValue2;
                                int i26 = (i25 << 13) ^ i25;
                                int i27 = i26 ^ (i26 >>> 17);
                                ((int[]) objArr3[3])[0] = i27 ^ (i27 << 5);
                            }
                            if (iIntValue != ((int[]) objArr3[1])[0]) {
                                return objArr3;
                            }
                            try {
                                Object[] objArr9 = new Object[1];
                                k(27 - (ViewConfiguration.getPressedStateDuration() >> 16), true, "\u0000ￌ\u0004\u000b\u0006\u0000\ufffe\u000f\u0011ￌ\u0004\u0012\uffff\u0002\u0001ￌ\t\u0002\u000b\u000f\u0002\bￌ\u0010\u0016\u0010ￌ\u000f\u0002\u0000\ufffe\u000f\u0011￼\u0011\u000b\u0002\u000f\u000f\u0012", 40 - Drawable.resolveOpacity(0, 0), 129 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr9);
                                file3 = new File(((String) objArr9[0]).intern());
                                if (file3.canRead()) {
                                    fileReader3 = new FileReader(file3);
                                    bufferedReader3 = new BufferedReader(fileReader3);
                                    try {
                                        line = bufferedReader3.readLine();
                                        objArr4 = new Object[1];
                                        k((SystemClock.elapsedRealtimeNanos() > r16 ? 1 : (SystemClock.elapsedRealtimeNanos() == r16 ? 0 : -1)) + 2, false, "\uffff\u0000\u0001", MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 4, 140 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr4);
                                        if (line.equals(((String) objArr4[0]).intern())) {
                                            fileReader3.close();
                                            bufferedReader3.close();
                                            str = null;
                                        } else {
                                            fileReader3.close();
                                            bufferedReader3.close();
                                            str = line;
                                        }
                                    } catch (Throwable th2) {
                                        fileReader3.close();
                                        bufferedReader3.close();
                                        throw th2;
                                    }
                                } else {
                                    str = null;
                                }
                            } catch (Exception unused) {
                            }
                            try {
                                Object[] objArr10 = new Object[1];
                                k(30 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), true, "\u0003\n\u0000\uffff\f\u0003�\u0003\u0001\uffff\u0010\u0012\u0004ￍ\n\u0003\f\u0010\u0003\tￍ\u0011\u0017\u0011ￍ\u0001\r\u0010\u000eￍ\u0002", 31 - (TypedValue.complexToFloat(0) > f ? 1 : (TypedValue.complexToFloat(0) == f ? 0 : -1)), 128 - (ViewConfiguration.getEdgeSlop() >> 16), objArr10);
                                file2 = new File(((String) objArr10[0]).intern());
                                if (file2.canRead()) {
                                    fileReader2 = new FileReader(file2);
                                    bufferedReader2 = new BufferedReader(fileReader2);
                                    try {
                                        String line2 = bufferedReader2.readLine();
                                        Object[] objArr11 = new Object[1];
                                        k(1 - View.getDefaultSize(0, 0), true, "\u0000", 1 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), ExpandableListView.getPackedPositionChild(r16) + 80, objArr11);
                                        zEquals = line2.equals(((String) objArr11[0]).intern());
                                        fileReader2.close();
                                        bufferedReader2.close();
                                    } catch (Throwable th3) {
                                        fileReader2.close();
                                        bufferedReader2.close();
                                        throw th3;
                                    }
                                } else {
                                    zEquals = false;
                                }
                            } catch (Exception unused2) {
                                zEquals = false;
                            }
                            if (zEquals) {
                                try {
                                    Object[] objArr12 = new Object[1];
                                    k(View.MeasureSpec.getSize(0) + 32, false, "ￍ\t\u0003\u0010\f\u0003\nￍ\u0002\u0003\u0000\u0013\u0005ￍ\u0012\u0010\uffff\u0001\u0007\f\u0005ￍ\u0012\u0010\uffff\u0001\u0007\f\u0005�\r\fￍ\u0011\u0017\u0011", 36 - View.MeasureSpec.getSize(0), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 128, objArr12);
                                    file = new File(((String) objArr12[0]).intern());
                                    if (file.canRead()) {
                                        fileReader = new FileReader(file);
                                        bufferedReader = new BufferedReader(fileReader);
                                        try {
                                            String line3 = bufferedReader.readLine();
                                            Object[] objArr13 = new Object[1];
                                            k(1 - (ViewConfiguration.getFadingEdgeLength() >> 16), true, "\u0000", 1 - (TypedValue.complexToFloat(0) > f ? 1 : (TypedValue.complexToFloat(0) == f ? 0 : -1)), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 79, objArr13);
                                            zEquals2 = line3.equals(((String) objArr13[0]).intern());
                                            fileReader.close();
                                            bufferedReader.close();
                                        } catch (Throwable th4) {
                                            fileReader.close();
                                            bufferedReader.close();
                                            throw th4;
                                        }
                                    } else {
                                        zEquals2 = false;
                                    }
                                } catch (Exception unused3) {
                                }
                                if (zEquals2) {
                                    h = (j + 125) % 128;
                                    if (str != null) {
                                        Object[] objArr14 = {new int[]{iIntValue}, new int[]{iIntValue ^ 20}, str, new int[1]};
                                        int i28 = ~Process.myPid();
                                        int i29 = iIntValue2 + (-1049517838) + (((~((-482592558) | i28)) | (-245120888)) * (-933)) + (((~(i28 | (-245120888))) | 35403858) * 933) + 2040648336;
                                        int i30 = (i29 << 13) ^ i29;
                                        int i31 = i30 ^ (i30 >>> 17);
                                        ((int[]) objArr14[3])[0] = i31 ^ (i31 << 5);
                                        return objArr14;
                                    }
                                }
                            }
                            Object[] objArr15 = {new int[]{iIntValue}, new int[]{iIntValue}, null, new int[1]};
                            int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
                            int i32 = ~startUptimeMillis2;
                            int i33 = iIntValue2 + (-1269060860) + (((~((-147490247) | i32)) | 8421574) * 168) + ((~((-8421575) | startUptimeMillis2)) * 168) + (((~(startUptimeMillis2 | (-139068673))) | (~(i32 | (-580223199))) | 571801624) * 168);
                            int i34 = (i33 << 13) ^ i33;
                            int i35 = i34 ^ (i34 >>> 17);
                            ((int[]) objArr15[3])[0] = i35 ^ (i35 << 5);
                            return objArr15;
                        } catch (Throwable th5) {
                            Throwable cause = th5.getCause();
                            if (cause != null) {
                                throw cause;
                            }
                            throw th5;
                        }
                    }
                    r16 = j3;
                    objArr2 = new Object[]{new int[]{iIntValue}, new int[]{iIntValue}, null, new int[1]};
                    int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                    int i36 = ~startElapsedRealtime;
                    f = 0.0f;
                    f2 = 6.597351E-36f;
                    int i37 = 1752089220 + (((~((-84692838) | i36)) | (~((-643020608) | i36)) | 67110693) * (-1136)) + (((~((-643020608) | startElapsedRealtime)) | (~((-84692838) | startElapsedRealtime)) | (~(i36 | 660602751))) * (-568)) + (((~(startElapsedRealtime | (-67110694))) | (~(i36 | 84692837)) | (~(643020607 | i36))) * 568) + iIntValue2;
                    int i38 = (i37 << 13) ^ i37;
                    int i39 = i38 ^ (i38 >>> 17);
                    try {
                        ((int[]) objArr2[3])[0] = i39 ^ (i39 << 5);
                        r16 = r16;
                        break;
                    } catch (Exception unused4) {
                        objArr2 = new Object[]{new int[]{iIntValue}, new int[]{iIntValue ^ 2}, null, new int[1]};
                        int i110 = ~new Random().nextInt();
                        int i111 = ((((-910971576) + (((~((-280117437) | i110)) | (-447596009)) * (-933))) + (((~(i110 | (-447596009))) | 168658240) * 933)) - 2095878913) + iIntValue2;
                        int i112 = (i111 << 13) ^ i111;
                        int i113 = i112 ^ (i112 >>> 17);
                        ((int[]) objArr2[3])[0] = i113 ^ (i113 << 5);
                    }
                } catch (Exception unused5) {
                    f = f2;
                }
            }
        } catch (Exception unused6) {
            r16 = j3;
        }
        if (iIntValue != ((int[]) objArr2[1])[0]) {
            return objArr2;
        }
        objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
        if (objE == null) {
            int iNormalizeMetaState2 = 1915 - KeyEvent.normalizeMetaState(0);
            int touchSlop3 = (ViewConfiguration.getTouchSlop() >> 8) + 19;
            char touchSlop4 = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 51163);
            byte b3 = (byte) 0;
            byte b4 = b3;
            Object[] objArr16 = new Object[1];
            l(b3, b4, b4, objArr16);
            objE = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState2, touchSlop3, touchSlop4, -895790441, false, (String) objArr16[0], new Class[0]);
        }
        long jLongValue2 = ((Long) ((Method) objE).invoke(null, null)).longValue();
        long j19 = 137632005;
        long j110 = 85;
        long j111 = (j110 * j19) + (j110 * jLongValue2);
        long j112 = -84;
        long j113 = -1;
        long j114 = j19 ^ j113;
        long j115 = jLongValue2 ^ j113;
        long jMyTid2 = Process.myTid();
        long j116 = jMyTid2 ^ j113;
        long j117 = j19 | jLongValue2;
        long j118 = (j116 | jLongValue2) ^ j113;
        j2 = j111 + ((((j114 | j115) ^ j113) | ((j114 | j116) ^ j113) | ((j115 | j116) ^ j113) | ((j117 | jMyTid2) ^ j113)) * j112) + (j112 * (j19 | ((j115 | jMyTid2) ^ j113) | j118)) + (((long) 84) * (j118 | (j117 ^ j113))) + ((long) 211566818);
        int startUptimeMillis3 = (int) Process.getStartUptimeMillis();
        int i114 = ~startUptimeMillis3;
        i = ((int) (j2 >> 32)) & ((-802173004) + (((-744139554) | i114) * (-369)) + (((~(2105211699 | i114)) | (-752529186)) * (-369)) + (((~(startUptimeMillis3 | (-2105211700))) | 1361072146 | (~(i114 | (-8389633)))) * 369));
        i2 = ~((int) Process.getStartUptimeMillis());
        if ((i | (((int) j2) & ((-1039614659) + (((-328962) | i2) * 184) + (((~(i2 | (-1779932418))) | 2121980502) * 184)))) == 1) {
            objArr3 = new Object[]{new int[]{iIntValue}, new int[]{iIntValue ^ 10}, null, new int[1]};
            int priority2 = Thread.currentThread().getPriority();
            int i115 = ~priority2;
            int i210 = (~((-204564868) | i115)) | 1138818;
            int i211 = ~(priority2 | (-319722529));
            int i212 = 1210794902 + ((i210 | i211) * (-713)) + (i211 * 1426) + ((~((-523148578) | i115)) * 713) + 16 + iIntValue2;
            int i213 = (i212 << 13) ^ i212;
            int i214 = i213 ^ (i213 >>> 17);
            ((int[]) objArr3[3])[0] = i214 ^ (i214 << 5);
        } else {
            objArr3 = new Object[]{new int[]{iIntValue}, new int[]{iIntValue}, null, new int[1]};
            int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
            int i215 = 2144714172 + (((~((-746588167) | (~iElapsedRealtime2))) | 18874721) * (-591)) + ((iElapsedRealtime2 | (-746588167)) * 591) + iIntValue2;
            int i216 = (i215 << 13) ^ i215;
            int i217 = i216 ^ (i216 >>> 17);
            ((int[]) objArr3[3])[0] = i217 ^ (i217 << 5);
        }
        if (iIntValue != ((int[]) objArr3[1])[0]) {
            return objArr3;
        }
        Object[] objArr17 = new Object[1];
        k(27 - (ViewConfiguration.getPressedStateDuration() >> 16), true, "\u0000ￌ\u0004\u000b\u0006\u0000\ufffe\u000f\u0011ￌ\u0004\u0012\uffff\u0002\u0001ￌ\t\u0002\u000b\u000f\u0002\bￌ\u0010\u0016\u0010ￌ\u000f\u0002\u0000\ufffe\u000f\u0011￼\u0011\u000b\u0002\u000f\u000f\u0012", 40 - Drawable.resolveOpacity(0, 0), 129 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr17);
        file3 = new File(((String) objArr17[0]).intern());
        if (file3.canRead()) {
            str = null;
        } else {
            fileReader3 = new FileReader(file3);
            bufferedReader3 = new BufferedReader(fileReader3);
            line = bufferedReader3.readLine();
            objArr4 = new Object[1];
            k((SystemClock.elapsedRealtimeNanos() > r16 ? 1 : (SystemClock.elapsedRealtimeNanos() == r16 ? 0 : -1)) + 2, false, "\uffff\u0000\u0001", MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 4, 140 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr4);
            if (line.equals(((String) objArr4[0]).intern())) {
                fileReader3.close();
                bufferedReader3.close();
                str = line;
            } else {
                fileReader3.close();
                bufferedReader3.close();
                str = null;
            }
        }
        Object[] objArr18 = new Object[1];
        k(30 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), true, "\u0003\n\u0000\uffff\f\u0003�\u0003\u0001\uffff\u0010\u0012\u0004ￍ\n\u0003\f\u0010\u0003\tￍ\u0011\u0017\u0011ￍ\u0001\r\u0010\u000eￍ\u0002", 31 - (TypedValue.complexToFloat(0) > f ? 1 : (TypedValue.complexToFloat(0) == f ? 0 : -1)), 128 - (ViewConfiguration.getEdgeSlop() >> 16), objArr18);
        file2 = new File(((String) objArr18[0]).intern());
        if (file2.canRead()) {
            zEquals = false;
        } else {
            fileReader2 = new FileReader(file2);
            bufferedReader2 = new BufferedReader(fileReader2);
            String line4 = bufferedReader2.readLine();
            Object[] objArr19 = new Object[1];
            k(1 - View.getDefaultSize(0, 0), true, "\u0000", 1 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), ExpandableListView.getPackedPositionChild(r16) + 80, objArr19);
            zEquals = line4.equals(((String) objArr19[0]).intern());
            fileReader2.close();
            bufferedReader2.close();
        }
        if (zEquals) {
            Object[] objArr110 = new Object[1];
            k(View.MeasureSpec.getSize(0) + 32, false, "ￍ\t\u0003\u0010\f\u0003\nￍ\u0002\u0003\u0000\u0013\u0005ￍ\u0012\u0010\uffff\u0001\u0007\f\u0005ￍ\u0012\u0010\uffff\u0001\u0007\f\u0005�\r\fￍ\u0011\u0017\u0011", 36 - View.MeasureSpec.getSize(0), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 128, objArr110);
            file = new File(((String) objArr110[0]).intern());
            if (file.canRead()) {
                zEquals2 = false;
            } else {
                fileReader = new FileReader(file);
                bufferedReader = new BufferedReader(fileReader);
                String line5 = bufferedReader.readLine();
                Object[] objArr111 = new Object[1];
                k(1 - (ViewConfiguration.getFadingEdgeLength() >> 16), true, "\u0000", 1 - (TypedValue.complexToFloat(0) > f ? 1 : (TypedValue.complexToFloat(0) == f ? 0 : -1)), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 79, objArr111);
                zEquals2 = line5.equals(((String) objArr111[0]).intern());
                fileReader.close();
                bufferedReader.close();
            }
            if (zEquals2) {
                h = (j + 125) % 128;
                if (str != null) {
                    Object[] objArr112 = {new int[]{iIntValue}, new int[]{iIntValue ^ 20}, str, new int[1]};
                    int i218 = ~Process.myPid();
                    int i219 = iIntValue2 + (-1049517838) + (((~((-482592558) | i218)) | (-245120888)) * (-933)) + (((~(i218 | (-245120888))) | 35403858) * 933) + 2040648336;
                    int i310 = (i219 << 13) ^ i219;
                    int i311 = i310 ^ (i310 >>> 17);
                    ((int[]) objArr112[3])[0] = i311 ^ (i311 << 5);
                    return objArr112;
                }
            }
        }
        Object[] objArr113 = {new int[]{iIntValue}, new int[]{iIntValue}, null, new int[1]};
        int startUptimeMillis4 = (int) Process.getStartUptimeMillis();
        int i312 = ~startUptimeMillis4;
        int i313 = iIntValue2 + (-1269060860) + (((~((-147490247) | i312)) | 8421574) * 168) + ((~((-8421575) | startUptimeMillis4)) * 168) + (((~(startUptimeMillis4 | (-139068673))) | (~(i312 | (-580223199))) | 571801624) * 168);
        int i314 = (i313 << 13) ^ i313;
        int i315 = i314 ^ (i314 >>> 17);
        ((int[]) objArr113[3])[0] = i315 ^ (i315 << 5);
        return objArr113;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.r.d
    protected final d.b b(String str) throws Throwable {
        SeosCommand seosCommand = (SeosCommand) GsonInstrumentation.fromJson(new Gson(), str, SeosCommand.class);
        c(ProgressType.fromCommandType(seosCommand.getSeosCommandType()));
        String strD = d(seosCommand.getCommandId());
        if (seosCommand.getSeosCommandType() == SeosCommandType.POLL) {
            b(seosCommand.getPollIntervalMillis());
            return new d.b(GsonInstrumentation.toJson(new Gson(), new SeosAcknowledgement().withCommandStatus(CommandStatus.OK).withResponseApdus(Collections.EMPTY_LIST)), strD, h());
        }
        com.assaabloy.mobilekeys.api.internal.l.e eVarE = this.c.e(com.assaabloy.mobilekeys.api.internal.l.b.a(seosCommand.getSnmpApdus()));
        SeosAcknowledgement seosAcknowledgementWithCommandStatus = new SeosAcknowledgement().withCommandStatus(CommandStatus.OK);
        ArrayList arrayList = new ArrayList();
        Iterator<ApduResult> it = eVarE.a.iterator();
        while (it.hasNext()) {
            h = (j + 49) % 128;
            arrayList.add(it.next().toHexString());
            j = (h + 35) % 128;
        }
        SeosAcknowledgement seosAcknowledgementWithResponseApdus = seosAcknowledgementWithCommandStatus.withResponseApdus(arrayList);
        if (seosCommand.getSeosCommandType() == SeosCommandType.UNINSTALL) {
            this.f = true;
            SecureElementConnection.UninstallResult uninstallResultD = this.c.d(new AsynchronousUninstallParameters(strD, GsonInstrumentation.toJson(new Gson(), seosAcknowledgementWithResponseApdus)));
            if (uninstallResultD == SecureElementConnection.UninstallResult.ASYNCHRONOUS) {
                Object[] objArr = new Object[1];
                k(Gravity.getAbsoluteGravity(0, 0) + 14, false, "\u0005\u0006\f\nﾷ\f\u0005\u0000\u0005\n\u000b\ufff8\u0003\u0003\uffd8\n\u0010\u0005\ufffa\uffff\t\u0006", Color.red(0) + 22, 135 - (Process.myTid() >> 22), objArr);
                throw new d.e(((String) objArr[0]).intern());
            }
            if (uninstallResultD != SecureElementConnection.UninstallResult.OK) {
                seosAcknowledgementWithResponseApdus.setCommandStatus(CommandStatus.FAILED);
            }
        }
        b(seosCommand.getSeosCommandType());
        return new d.b(GsonInstrumentation.toJson(new Gson(), seosAcknowledgementWithResponseApdus), strD, h());
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i = j + 111;
        int i2 = i % 128;
        h = i2;
        int i3 = i % 2;
        String str = eVar.b;
        if (i3 != 0) {
            throw null;
        }
        int i4 = i2 + 13;
        j = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    private static void b(long j2) {
        int i = j + 89;
        h = i % 128;
        try {
            if (i % 2 == 0) {
                Thread.sleep(j2);
            } else {
                Thread.sleep(j2);
                throw null;
            }
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.r.d
    protected final void b() {
        int i = (j + 27) % 128;
        h = i;
        if (this.f) {
            int i2 = i + 19;
            j = i2 % 128;
            int i3 = i2 % 2;
            this.a.y();
            this.a.a((Region) null);
            this.f = false;
        }
        int i4 = j + 15;
        h = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private void b(SeosCommandType seosCommandType) {
        h = (j + 93) % 128;
        int i = AnonymousClass2.c[seosCommandType.ordinal()];
        if (i == 1) {
            this.d.c(new com.assaabloy.mobilekeys.api.internal.statistics.n());
            return;
        }
        if (i == 2) {
            this.d.c(new s());
            return;
        }
        if (i == 3) {
            this.d.c(new q());
        } else {
            if (i != 4) {
                return;
            }
            this.d.e();
            j = (h + 5) % 128;
        }
    }

    public static Object[] b(int i, int i2) {
        return (Object[]) b((int) SystemClock.uptimeMillis(), new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}, 1464477162, new Random().nextInt(), -1464477161, Thread.activeCount(), Process.myTid());
    }
}
