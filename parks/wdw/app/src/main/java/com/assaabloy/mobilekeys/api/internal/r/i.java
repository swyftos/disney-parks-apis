package com.assaabloy.mobilekeys.api.internal.r;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ApplicationProperty;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.Region;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.mobilekeys.api.tsm.Environment;
import com.assaabloy.mobilekeys.endpointApi.dto.AkeCommand;
import com.assaabloy.mobilekeys.endpointApi.dto.CommandStatus;
import com.assaabloy.mobilekeys.endpointApi.dto.EndpointApiProperty;
import com.assaabloy.mobilekeys.endpointApi.dto.PollForMoreData;
import com.assaabloy.mobilekeys.endpointApi.dto.SetupCommand;
import com.assaabloy.mobilekeys.endpointApi.dto.SetupCommandType;
import com.assaabloy.mobilekeys.endpointApi.dto.v2.RedeemInvitationRequest;
import com.assaabloy.mobilekeys.endpointApi.dto.v2.SetupAcknowledge;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.util.SeosConstants;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.q;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public class i implements com.assaabloy.mobilekeys.api.internal.d.b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger e;
    private static long k;
    private static int m;
    private static int r;
    private static int s;
    private static int t;
    private final Environment a;
    private final Queue<com.assaabloy.mobilekeys.api.internal.f.i> b;
    private final MobileKeysCallback c;
    private final com.assaabloy.mobilekeys.api.internal.f.c d;
    private final String f;
    private final c g;
    private final f h;
    private final com.assaabloy.mobilekeys.api.internal.b.a i;
    private final ApplicationProperty[] j;
    private String l = null;
    private com.assaabloy.mobilekeys.api.internal.statistics.h n;
    private ReaderSession o;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.r.i$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[SetupCommandType.values().length];
            d = iArr;
            try {
                iArr[SetupCommandType.POLL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[SetupCommandType.AKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class e extends Exception {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char[] a;
        private static long b;
        private static int d;
        private static int e;
        private final InternalErrorCode c;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(byte r6, int r7, short r8) {
            /*
                int r6 = r6 * 2
                int r6 = 3 - r6
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.r.i.e.$$c
                int r8 = 111 - r8
                int r7 = r7 * 2
                int r7 = r7 + 1
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L16
                r8 = r6
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2e
            L16:
                r3 = r2
            L17:
                int r6 = r6 + 1
                byte r4 = (byte) r8
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r7) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L26:
                r4 = r0[r6]
                r5 = r8
                r8 = r6
                r6 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L2e:
                int r6 = -r6
                int r6 = r6 + r0
                r0 = r8
                r8 = r6
                r6 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.i.e.$$e(byte, int, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            e = 1;
            a = new char[]{62626, 32155, 59083, 28435, 53364, 23204, 50147, 13463, 48400, 9802, 43185, 4581, 39470, 787, 29763, 65223, 26592, 59450, 20833, 56245, 19614, 46549, 15891, 40586, 6078, 36085, 1294, 47685, 12435, 43461, 24318, 55102, 19562, 49797, 31702, 61450, 26941, 7760, 38057, 3563, 33300, 51394, 16891, 55979, 21363, 60436, 26308, 65411, 2295, 33136, 6698, 38097, 11653, 42574, 16243, 18467, 49831, 23475, 54360, 27969, 59360, 28907, 35261, 619, 39696, 5584, 44676, 10155, 45176, 51492, 17363, 56510, 21831, 60933, 26426, 62629, 32153, 59086, 28422, 53352, 1247, 36259, 5864, 40753, 8199, 43671, 13274, 50403, 19764, 54841, 22656, 57806, 27155, 62250, 33833, 3774, 38901, 6148, 41289, 11157, 48303, 17919, 52790, 22342, 55685, 25240, 60414, 31777, 62641, 32154, 59009, 28421, 53374, 23215, 50162, 13534, 48404, 9796, 43197, 4605, 39470, 19283};
            b = -7120647141648728587L;
        }

        public e(String str, InternalErrorCode internalErrorCode) {
            super(str);
            this.c = internalErrorCode;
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
                Method dump skipped, instruction units count: 1461
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.i.e.c(android.content.Context, int, int, int):java.lang.Object[]");
        }

        static /* synthetic */ InternalErrorCode e(e eVar) {
            int i = e + 121;
            d = i % 128;
            int i2 = i % 2;
            InternalErrorCode internalErrorCode = eVar.c;
            if (i2 != 0) {
                int i3 = 0 / 0;
            }
            return internalErrorCode;
        }

        /* JADX WARN: Code duplicated, block: B:43:0x01da  */
        /* JADX WARN: Code duplicated, block: B:44:0x01db  */
        private static void f(int i, char c, int i2, Object[] objArr) throws Throwable {
            Throwable cause;
            int i3;
            int i4;
            com.e.b.o oVar = new com.e.b.o();
            long[] jArr = new long[i];
            oVar.a = 0;
            while (true) {
                int i5 = oVar.a;
                if (i5 >= i) {
                    break;
                }
                $10 = ($11 + 37) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(a[i2 + i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        i3 = -171558535;
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        i4 = 2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1216 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), View.MeasureSpec.makeMeasureSpec(0, 0) + 19, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1), 1794125508, false, $$e(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                    } else {
                        i3 = -171558535;
                        i4 = 2;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j = i5;
                    long j2 = b;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c);
                    objArr3[i4] = Long.valueOf(j2);
                    objArr3[r11] = Long.valueOf(j);
                    objArr3[0] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                    if (objE2 == null) {
                        int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 2099;
                        int jumpTapTimeout = 19 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                        char cIndexOf = (char) (60985 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        String str$$e = $$e(b4, b5, b5);
                        Class cls2 = Long.TYPE;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, jumpTapTimeout, cIndexOf, -386512572, false, str$$e, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[i4];
                    objArr4[1] = oVar;
                    objArr4[0] = oVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((Process.myTid() >> 22) + 2386, (ViewConfiguration.getFadingEdgeLength() >> 16) + 17, (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 4678), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    $11 = ($10 + 119) % 128;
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
            char[] cArr = new char[i];
            oVar.a = 0;
            while (true) {
                int i10 = oVar.a;
                if (i10 >= i) {
                    objArr[0] = new String(cArr);
                    return;
                }
                int i11 = $10 + 51;
                $11 = i11 % 128;
                if (i11 % 2 == 0) {
                    cArr[i10] = (char) jArr[i10];
                    Object[] objArr5 = {oVar, oVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2386, 17 - View.resolveSize(0, 0), (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    int i12 = 12 / 0;
                } else {
                    cArr[i10] = (char) jArr[i10];
                    Object[] objArr6 = {oVar, oVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 2386, Color.green(0) + 17, (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 4678), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x0031). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void g(int r6, short r7, short r8, java.lang.Object[] r9) {
            /*
                int r8 = r8 + 98
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.r.i.e.$$a
                int r7 = r7 * 4
                int r1 = 1 - r7
                int r6 = r6 * 2
                int r6 = 3 - r6
                byte[] r1 = new byte[r1]
                r2 = 0
                int r7 = 0 - r7
                if (r0 != 0) goto L18
                r8 = r6
                r3 = r0
                r4 = r2
                r0 = r7
                goto L31
            L18:
                r3 = r2
            L19:
                byte r4 = (byte) r8
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L28
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L28:
                int r6 = r6 + 1
                r3 = r0[r6]
                r5 = r8
                r8 = r6
                r6 = r3
                r3 = r0
                r0 = r5
            L31:
                int r6 = r6 + r0
                r0 = r8
                r8 = r6
                r6 = r0
                r0 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.i.e.g(int, short, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{29, -127, -46, 6};
            $$b = 58;
        }

        static void init$1() {
            $$c = new byte[]{24, -43, -50, 102};
            $$d = 71;
        }
    }

    private static String $$c(int i, int i2, byte b) {
        int i3 = i * 3;
        int i4 = 108 - b;
        int i5 = 3 - (i2 * 2);
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[1 - i3];
        int i10 = 0 - i3;
        int i11 = -1;
        if (bArr == null) {
            i4 = i5 + i4;
            i5 = i5;
        }
        while (true) {
            i11++;
            bArr2[i11] = (byte) i4;
            int i12 = i5 + 1;
            if (i11 == i10) {
                return new String(bArr2, 0);
            }
            i4 += bArr[i12];
            i5 = i12;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        s = 0;
        r = 1;
        m = 0;
        t = 1;
        e();
        Intrinsics.checkNotNullParameter(i.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {i.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 705, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 42, (char) (4769 - ImageFormat.getBitsPerPixel(0)), -1006623861, false, "b", new Class[]{Class.class});
            }
            e = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            s = (r + 75) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public i(Queue<com.assaabloy.mobilekeys.api.internal.f.i> queue, Environment environment, com.assaabloy.mobilekeys.api.internal.f.c cVar, String str, MobileKeysCallback mobileKeysCallback, c cVar2, com.assaabloy.mobilekeys.api.internal.statistics.h hVar, com.assaabloy.mobilekeys.api.internal.b.a aVar, ApplicationProperty... applicationPropertyArr) {
        this.b = queue;
        this.a = environment;
        this.d = cVar;
        this.c = mobileKeysCallback;
        this.f = str;
        this.g = cVar2;
        this.i = aVar;
        this.j = applicationPropertyArr;
        this.n = hVar;
        this.h = new f(hVar);
    }

    public static /* synthetic */ Object a(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i10) {
        int i11 = ~i10;
        int i12 = ~i3;
        int i13 = (~((~i2) | i12)) | i11;
        int i14 = i10 | i12;
        int i15 = (~(i2 | i11 | i12)) | (~(i3 | i10));
        int i16 = i3 + i10 + i5 + (2049387148 * i4) + ((-609071723) * i);
        int i17 = i16 * i16;
        int i18 = ((1483459036 * i3) - 1284505600) + (2005429323 * i10) + (i13 * 1605645861) + (1083675574 * i14) + (1605645861 * i15) + ((-1205862400) * i5) + ((-243269632) * i4) + ((-895483904) * i) + ((-1334837248) * i17);
        int i19 = ((i3 * 335895516) - 1139737737) + (i10 * 335898315) + (i13 * 933) + (i14 * (-1866)) + (i15 * 933) + (i5 * 335896449) + (i4 * (-616405876)) + (i * 126640917) + (i17 * 2020605952);
        int i20 = i18 + (i19 * i19 * (-544210944));
        if (i20 != 1) {
            return i20 != 2 ? a(objArr) : e(objArr);
        }
        return c(objArr);
    }

    private com.assaabloy.mobilekeys.api.internal.d.o b(InternalErrorCode internalErrorCode, Exception exc, int i, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int iNextInt = new Random().nextInt();
        int iMyTid = Process.myTid();
        a(Thread.currentThread().getPriority(), startElapsedRealtime, 1564703959, iMyTid, new Object[]{this}, iNextInt, -1564703958);
        ApiException apiException = new ApiException(internalErrorCode, exc, exc.getMessage(), mobileKeysApiAdditionalErrorCode);
        this.h.a(apiException, i, this.f);
        com.assaabloy.mobilekeys.api.internal.d.o oVar = new com.assaabloy.mobilekeys.api.internal.d.o(this.c, apiException);
        int i2 = t + 25;
        m = i2 % 128;
        if (i2 % 2 == 0) {
            return oVar;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0074  */
    private static /* synthetic */ Object c(Object[] objArr) {
        i iVar = (i) objArr[0];
        t = (m + 25) % 128;
        iVar.i.c(iVar.a.url());
        iVar.h.b(iVar.a.displayName(), iVar.i.s());
        iVar.n.e(null, null, iVar.f);
        Object[] objArr2 = {iVar, iVar.g.c};
        int i = (int) Runtime.getRuntime().totalMemory();
        int priority = Thread.currentThread().getPriority();
        EndpointInfo endpointInfo = (EndpointInfo) a((int) Process.getElapsedCpuTime(), i, -1527353749, (int) Runtime.getRuntime().totalMemory(), objArr2, priority, 1527353751);
        if (endpointInfo != null) {
            t = (m + 115) % 128;
            if (!endpointInfo.isPersonalized()) {
                iVar.i.a((Region) null);
            }
        } else {
            iVar.i.a((Region) null);
        }
        int i2 = m + 67;
        t = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object e(Object[] objArr) throws Throwable {
        i iVar = (i) objArr[0];
        try {
            EndpointInfo endpointInfoD = new com.assaabloy.mobilekeys.api.internal.m.b((com.assaabloy.mobilekeys.api.internal.l.e.a) objArr[1], iVar.i, iVar.a).d();
            t = (m + 25) % 128;
            return endpointInfoD;
        } catch (Exception e2) {
            Log4KeysLogger log4KeysLogger = e;
            Object[] objArr2 = new Object[1];
            p("久\ueebf七蜽젦ᮉ揾帻\ue9acﾴ惻蚿Ĳ噤㤥\uef5a뢀蹜퇃埖퀛\ue6c8樏롈ஐ䅎ɿ\ue0bbꍤ맺\udae1䥠", (ViewConfiguration.getWindowTouchSlop() >> 8) + 1, objArr2);
            log4KeysLogger.warn(((String) objArr2[0]).intern(), (Throwable) e2);
            return null;
        }
    }

    private String g() throws Throwable {
        int i = m + 99;
        t = i % 128;
        int i2 = i % 2;
        String strJ = j();
        if (i2 == 0) {
            o.c(strJ);
            throw null;
        }
        String strC = o.c(strJ);
        m = (t + 33) % 128;
        return strC;
    }

    private com.assaabloy.mobilekeys.api.internal.f.a i() throws Throwable {
        Map<EndpointApiProperty, String> mapB = b.b(this.g, this.j);
        RedeemInvitationRequest redeemInvitationRequest = new RedeemInvitationRequest();
        redeemInvitationRequest.setInvitationCode(this.f);
        redeemInvitationRequest.setProperties(mapB);
        com.assaabloy.mobilekeys.api.internal.f.a aVarE = this.d.e(g(), GsonInstrumentation.toJson(new Gson(), redeemInvitationRequest), com.assaabloy.mobilekeys.api.internal.f.c.e.d, this.l);
        this.h.e(aVarE.b);
        int i = aVarE.b;
        if (i != 404) {
            int i2 = t + 29;
            int i3 = i2 % 128;
            m = i3;
            if (i2 % 2 == 0 ? i != 400 : i != 19255) {
                int i4 = i3 + 119;
                t = i4 % 128;
                if (i4 % 2 != 0) {
                    return aVarE;
                }
                throw null;
            }
        }
        Object[] objArr = new Object[1];
        p("쎝傤쏔㤩ꍇ烷Ǖ㰕摥䆪\u0bd1\ue489質\ue831刉起㕖ぇ뫸㖸巄壙ŷ\uda6d虍ｒ椑", 1 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr);
        throw new e(((String) objArr[0]).intern(), InternalErrorCode.UNKNOWN_INVITATION_CODE);
    }

    static void init$0() {
        $$a = new byte[]{88, 57, -60, -3};
        $$b = 103;
    }

    private String j() {
        m = (t + 95) % 128;
        String strUrl = this.a.url();
        t = (m + 5) % 128;
        return strUrl;
    }

    private static void p(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        int i2 = $11 + 119;
        $10 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (str != null) {
            charArray = str.toCharArray();
            $11 = ($10 + 115) % 128;
        } else {
            charArray = str;
        }
        q qVar = new q();
        char[] cArrA = q.a(k ^ (-8505602535158831873L), charArray, i);
        qVar.b = 4;
        while (true) {
            int i3 = qVar.b;
            if (i3 >= cArrA.length) {
                String str2 = new String(cArrA, 4, cArrA.length - 4);
                $10 = ($11 + 9) % 128;
                objArr[0] = str2;
                return;
            }
            int i4 = i3 - 4;
            qVar.e = i4;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i3] ^ cArrA[i3 % 4]), Long.valueOf(i4), Long.valueOf(k)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int pressedStateDuration = 1982 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    int i5 = 20 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    char c = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                    byte b = (byte) 0;
                    byte b2 = b;
                    String str$$c = $$c(b, b2, b2);
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration, i5, c, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarSize() >> 8) + 2079, Color.green(0) + 20, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 56879), 1600006126, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                $10 = ($11 + 29) % 128;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005d A[Catch: all -> 0x0085, Exception -> 0x0089, e -> 0x008d, f -> 0x0091, TRY_ENTER, TryCatch #4 {f -> 0x0091, e -> 0x008d, Exception -> 0x0089, all -> 0x0085, blocks: (B:16:0x002b, B:51:0x009c, B:63:0x00bf, B:66:0x014b, B:68:0x0180, B:71:0x01e6, B:69:0x01b7, B:32:0x005d, B:34:0x0061, B:41:0x007e, B:50:0x0095), top: B:87:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0061 A[Catch: all -> 0x0085, Exception -> 0x0089, e -> 0x008d, f -> 0x0091, TRY_LEAVE, TryCatch #4 {f -> 0x0091, e -> 0x008d, Exception -> 0x0089, all -> 0x0085, blocks: (B:16:0x002b, B:51:0x009c, B:63:0x00bf, B:66:0x014b, B:68:0x0180, B:71:0x01e6, B:69:0x01b7, B:32:0x005d, B:34:0x0061, B:41:0x007e, B:50:0x0095), top: B:87:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:88:0x009c A[ADDED_TO_REGION, EDGE_INSN: B:88:0x009c->B:51:0x009c BREAK  A[LOOP:0: B:87:0x002b->B:95:0x002b], REMOVE, SYNTHETIC] */
    @Override // com.assaabloy.mobilekeys.api.internal.d.b
    public final com.assaabloy.mobilekeys.api.internal.d.e d() throws Throwable {
        String str;
        int i = 0;
        try {
            try {
                String strR = this.g.b.r();
                this.l = strR;
                if (strR == null) {
                    this.l = this.g.b.w();
                }
                com.assaabloy.mobilekeys.api.internal.f.a aVarC = c();
                int i2 = 1;
                while (true) {
                    try {
                        int i3 = aVarC.b;
                        if (i3 != 200 && i3 != 201) {
                            int i4 = m;
                            int i5 = i4 + 65;
                            t = i5 % 128;
                            if (i5 % 2 != 0 ? i3 != 202 : i3 != 20909) {
                                int i10 = i4 + 13;
                                t = i10 % 128;
                                if (i10 % 2 != 0) {
                                    if (i3 != 204) {
                                        break;
                                    }
                                    str = aVarC.a;
                                    if (str == null) {
                                        break;
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                if (i3 != 14005) {
                                    break;
                                }
                                str = aVarC.a;
                                if (str == null) {
                                    break;
                                    break;
                                }
                                break;
                                break;
                            }
                            str = aVarC.a;
                            if (str == null) {
                                break;
                            }
                            break;
                            break;
                        }
                        str = aVarC.a;
                        if (str == null || str.isEmpty()) {
                            break;
                        }
                        int i11 = t + 41;
                        int i12 = i11 % 128;
                        m = i12;
                        if (i11 % 2 != 0) {
                            break;
                        }
                        int i13 = i12 + 119;
                        t = i13 % 128;
                        if (i13 % 2 == 0) {
                            aVarC = d(aVarC, i2);
                            i2 += 121;
                        } else {
                            aVarC = d(aVarC, i2);
                            i2++;
                        }
                    } catch (com.assaabloy.mobilekeys.api.internal.f.f e2) {
                        e = e2;
                        i = i2;
                        com.assaabloy.mobilekeys.api.internal.d.o oVarB = b(InternalErrorCode.SERVER_COMMUNICATION_FAILED, e, i, null);
                        c(i);
                        return oVarB;
                    } catch (e e3) {
                        e = e3;
                        i = i2;
                        com.assaabloy.mobilekeys.api.internal.d.o oVarB2 = b(e.e(e), e, i, InternalErrorCode.toAdditionalErrorCode(e.e(e), e.getMessage()));
                        c(i);
                        return oVarB2;
                    } catch (Exception e4) {
                        e = e4;
                        i = i2;
                        com.assaabloy.mobilekeys.api.internal.d.o oVarB3 = b(InternalErrorCode.UNKNOWN_ERROR, e, i, MobileKeysApiAdditionalErrorCode.INVALID_APDU_COMMAND);
                        c(i);
                        return oVarB3;
                    } catch (Throwable th2) {
                        th = th2;
                        i = i2;
                        c(i);
                        throw th;
                    }
                }
                int i14 = aVarC.b;
                if (i14 != 200) {
                    int i15 = m;
                    t = (i15 + 99) % 128;
                    if (i14 != 201) {
                        int i16 = i15 + 125;
                        t = i16 % 128;
                        if (i16 % 2 != 0 ? i14 != 202 : i14 != 8288) {
                            if (i14 != 204) {
                                int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                                int iNextInt = new Random().nextInt();
                                a(Thread.currentThread().getPriority(), startElapsedRealtime, 1564703959, Process.myTid(), new Object[]{this}, iNextInt, -1564703958);
                                InternalErrorCode internalErrorCodeFromStatusCode = InternalErrorCode.fromStatusCode(aVarC.b);
                                StringBuilder sb = new StringBuilder();
                                Object[] objArr = new Object[1];
                                p("㊕煚㋇ᣜㆽ\ue20a氜净镼恆餬褉緫지삽\ue0b1쑔ᆹ⡀堦곌礽鎔럥睚\udeb1ﯩ\uef0d\udfa8☂⌤䚎\ua62e辉諵빁", (-16777215) - Color.rgb(0, 0, 0), objArr);
                                sb.append(((String) objArr[0]).intern());
                                sb.append(aVarC.b);
                                Object[] objArr2 = new Object[1];
                                p("햵ﱹ햙閺ﮃ⠧﨑쟗牝\ued6f协ἄ", (ViewConfiguration.getFadingEdgeLength() >> 16) + 1, objArr2);
                                sb.append(((String) objArr2[0]).intern());
                                sb.append(aVarC.a);
                                ApiException apiException = new ApiException(internalErrorCodeFromStatusCode, sb.toString(), (MobileKeysApiAdditionalErrorCode) null);
                                this.h.a(apiException, i2, this.f);
                                com.assaabloy.mobilekeys.api.internal.d.o oVar = new com.assaabloy.mobilekeys.api.internal.d.o(this.c, apiException);
                                c(i2);
                                return oVar;
                            }
                        }
                    }
                }
                Object[] objArr3 = {this, this.g.c};
                EndpointInfo endpointInfo = (EndpointInfo) a((int) Process.getElapsedCpuTime(), (int) Runtime.getRuntime().totalMemory(), -1527353749, (int) Runtime.getRuntime().totalMemory(), objArr3, Thread.currentThread().getPriority(), 1527353751);
                if (endpointInfo != null) {
                    Region region = this.g.a;
                    this.h.b(a.e(endpointInfo.getServer(), region).displayName(), region);
                    this.i.c(endpointInfo.getDirectDownloadURL());
                    this.i.b(endpointInfo.getSeosId(), System.currentTimeMillis());
                    this.n.e(endpointInfo.getSeosId(), this.l, null);
                } else {
                    int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
                    int iNextInt2 = new Random().nextInt();
                    a(Thread.currentThread().getPriority(), startElapsedRealtime2, 1564703959, Process.myTid(), new Object[]{this}, iNextInt2, -1564703958);
                    m = (t + 109) % 128;
                }
                this.h.b();
                com.assaabloy.mobilekeys.api.internal.d.o oVar2 = new com.assaabloy.mobilekeys.api.internal.d.o(this.c);
                c(i2);
                return oVar2;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (com.assaabloy.mobilekeys.api.internal.f.f e5) {
            e = e5;
        } catch (e e10) {
            e = e10;
        } catch (Exception e11) {
            e = e11;
        }
    }

    private static /* synthetic */ Object a(Object[] objArr) throws com.assaabloy.mobilekeys.api.internal.f.f {
        i iVar = (i) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        com.assaabloy.mobilekeys.api.internal.f.c.e eVar = (com.assaabloy.mobilekeys.api.internal.f.c.e) objArr[3];
        iVar.b.add(new com.assaabloy.mobilekeys.api.internal.f.i(str, str2, eVar));
        com.assaabloy.mobilekeys.api.internal.f.a aVarE = iVar.d.e(str, str2, eVar, iVar.l);
        iVar.b.clear();
        int i = t + 17;
        m = i % 128;
        if (i % 2 == 0) {
            return aVarE;
        }
        throw null;
    }

    private static void e(SetupCommand setupCommand) {
        t = (m + 97) % 128;
        try {
            Thread.sleep(((PollForMoreData) setupCommand).getPollIntervalMillis());
            m = (t + 79) % 128;
        } catch (InterruptedException unused) {
        }
    }

    private com.assaabloy.mobilekeys.api.internal.f.a b() throws com.assaabloy.mobilekeys.api.internal.f.f {
        com.assaabloy.mobilekeys.api.internal.f.a aVar;
        int i = t + 67;
        m = i % 128;
        if (i % 2 != 0) {
            com.assaabloy.mobilekeys.api.internal.f.i iVarPoll = this.b.poll();
            Object[] objArr = {this, iVarPoll.d, iVarPoll.e, iVarPoll.b};
            int iNextInt = new Random().nextInt(1051301517);
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            aVar = (com.assaabloy.mobilekeys.api.internal.f.a) a((int) SystemClock.elapsedRealtime(), iNextInt, -972149349, (int) Runtime.getRuntime().totalMemory(), objArr, startUptimeMillis, 972149349);
            int i2 = 61 / 0;
        } else {
            com.assaabloy.mobilekeys.api.internal.f.i iVarPoll2 = this.b.poll();
            Object[] objArr2 = {this, iVarPoll2.d, iVarPoll2.e, iVarPoll2.b};
            int iNextInt2 = new Random().nextInt(1051301517);
            int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
            aVar = (com.assaabloy.mobilekeys.api.internal.f.a) a((int) SystemClock.elapsedRealtime(), iNextInt2, -972149349, (int) Runtime.getRuntime().totalMemory(), objArr2, startUptimeMillis2, 972149349);
        }
        int i3 = m + 113;
        t = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 98 / 0;
        }
        return aVar;
    }

    private void a() {
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int iNextInt = new Random().nextInt();
        int iMyTid = Process.myTid();
        a(Thread.currentThread().getPriority(), startElapsedRealtime, 1564703959, iMyTid, new Object[]{this}, iNextInt, -1564703958);
    }

    static void e() {
        k = 7672594009195760924L;
    }

    private com.assaabloy.mobilekeys.api.internal.f.a c() throws e, com.assaabloy.mobilekeys.api.internal.f.f {
        int i = t + 91;
        m = i % 128;
        if (i % 2 == 0) {
            if (this.b.isEmpty()) {
                t = (m + 7) % 128;
                return i();
            }
            com.assaabloy.mobilekeys.api.internal.f.a aVarB = b();
            t = (m + 101) % 128;
            return aVarB;
        }
        this.b.isEmpty();
        throw null;
    }

    private void c(int i) throws Throwable {
        m = (t + 83) % 128;
        try {
            ReaderSession readerSession = this.o;
            if (readerSession != null && readerSession.isSessionOpen()) {
                int i2 = t + 21;
                m = i2 % 128;
                if (i2 % 2 != 0) {
                    this.o.close();
                    int i3 = 11 / 0;
                } else {
                    this.o.close();
                }
            }
            int i4 = t + 85;
            m = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 78 / 0;
            }
        } catch (Exception e2) {
            InternalErrorCode internalErrorCode = InternalErrorCode.UNKNOWN_ERROR;
            Object[] objArr = new Object[1];
            p("욱`웤癢鬓䢴취\uf023慑\u0ee5㏆⢩视Ꜵ樉䅅ぺ缛芻礪売យ㤱ᙂ荤뀟兘", 1 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), objArr);
            this.h.a(new ApiException(internalErrorCode, e2, ((String) objArr[0]).intern(), MobileKeysApiAdditionalErrorCode.CLOSE_SESSION_FAILED), i, this.f);
        }
    }

    private com.assaabloy.mobilekeys.api.internal.f.a c(String str, String str2, com.assaabloy.mobilekeys.api.internal.f.c.e eVar) throws com.assaabloy.mobilekeys.api.internal.f.f {
        Object[] objArr = {this, str, str2, eVar};
        int iNextInt = new Random().nextInt(1051301517);
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        return (com.assaabloy.mobilekeys.api.internal.f.a) a((int) SystemClock.elapsedRealtime(), iNextInt, -972149349, (int) Runtime.getRuntime().totalMemory(), objArr, startUptimeMillis, 972149349);
    }

    private EndpointInfo c(com.assaabloy.mobilekeys.api.internal.l.e.a aVar) {
        Object[] objArr = {this, aVar};
        int i = (int) Runtime.getRuntime().totalMemory();
        int priority = Thread.currentThread().getPriority();
        return (EndpointInfo) a((int) Process.getElapsedCpuTime(), i, -1527353749, (int) Runtime.getRuntime().totalMemory(), objArr, priority, 1527353751);
    }

    private SetupAcknowledge d(SetupCommand setupCommand, int i) throws Throwable {
        t = (m + 85) % 128;
        int i2 = AnonymousClass4.d[setupCommand.getCommandType().ordinal()];
        if (i2 == 1) {
            e(setupCommand);
            return new SetupAcknowledge().withCommandStatus(CommandStatus.OK);
        }
        if (i2 == 2) {
            SetupAcknowledge setupAcknowledgeD = d((AkeCommand) setupCommand, i);
            int i3 = m + 113;
            t = i3 % 128;
            if (i3 % 2 != 0) {
                return setupAcknowledgeD;
            }
            throw null;
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        p("ܢ鷎ݷ\uf443烊ꍤ㨾߶ꃀ賅𦭮䡞┕臙뚐\uf1ebﴤ楯ฝ饶闽틦\ue19e䋮㈴뫜륻", -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(setupCommand.getCommandType());
        throw new IllegalArgumentException(sb.toString());
    }

    private SetupAcknowledge d(AkeCommand akeCommand, int i) throws Throwable {
        ReaderSession readerSession = this.o;
        if (readerSession == null || !readerSession.isSessionOpen()) {
            this.o = this.g.c.a(SeosConstants.getSeosAppletAid(), false);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = akeCommand.getCommands().iterator();
        while (it.hasNext()) {
            m = (t + 23) % 128;
            ApduResult apduResultProcess = this.o.process(ApduCommand.parseHexString(it.next()));
            if (apduResultProcess.isValidStatus()) {
                arrayList.add(apduResultProcess.toHexString());
                t = (m + 115) % 128;
            } else {
                InternalErrorCode internalErrorCode = InternalErrorCode.SECURE_ELEMENT_ERROR;
                Object[] objArr = new Object[1];
                p("㳐⟖㲙乛ĭ튝\ue69c\udb54鬰㛐ꦫΉ玺齈\uf030樨쨘䜥ᣗ튦ꊈ⾬ꌇ㴠祌蠹쭭斖퇻炘Ꮰ찞ꡭ\ud90f멠㓁Ó臺싖鳸\udf5d橷敋", Color.rgb(0, 0, 0) + 16777217, objArr);
                throw new ApiException(internalErrorCode, ((String) objArr[0]).intern(), MobileKeysApiAdditionalErrorCode.INVALID_COMMAND_RESULT);
            }
        }
        if (!akeCommand.isKeepSession()) {
            c(i);
        }
        SetupAcknowledge setupAcknowledge = new SetupAcknowledge();
        setupAcknowledge.setCommandStatus(CommandStatus.OK);
        setupAcknowledge.setResponseApdus(arrayList);
        return setupAcknowledge;
    }

    private String d(String str) throws Throwable {
        t = (m + 15) % 128;
        String strD = o.d(j(), str);
        int i = t + 19;
        m = i % 128;
        if (i % 2 == 0) {
            return strD;
        }
        throw null;
    }

    private com.assaabloy.mobilekeys.api.internal.f.a d(com.assaabloy.mobilekeys.api.internal.f.a aVar, int i) throws Throwable {
        SetupCommand setupCommandE = h.e(aVar.a);
        try {
            SetupAcknowledge setupAcknowledgeD = d(setupCommandE, i);
            setupAcknowledgeD.setInvitationCode(this.f);
            Object[] objArr = {this, d(setupCommandE.getCommandId()), GsonInstrumentation.toJson(new Gson(), setupAcknowledgeD), com.assaabloy.mobilekeys.api.internal.f.c.e.c};
            int iNextInt = new Random().nextInt(1051301517);
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            com.assaabloy.mobilekeys.api.internal.f.a aVar2 = (com.assaabloy.mobilekeys.api.internal.f.a) a((int) SystemClock.elapsedRealtime(), iNextInt, -972149349, (int) Runtime.getRuntime().totalMemory(), objArr, startUptimeMillis, 972149349);
            this.h.c(setupCommandE, aVar2.b);
            int i2 = m + 21;
            t = i2 % 128;
            if (i2 % 2 != 0) {
                return aVar2;
            }
            throw null;
        } catch (ApiException e2) {
            SetupAcknowledge setupAcknowledgeWithCommandStatus = new SetupAcknowledge().withCommandStatus(CommandStatus.FAILED);
            setupAcknowledgeWithCommandStatus.setInvitationCode(this.f);
            Object[] objArr2 = {this, d(setupCommandE.getCommandId()), GsonInstrumentation.toJson(new Gson(), setupAcknowledgeWithCommandStatus), com.assaabloy.mobilekeys.api.internal.f.c.e.c};
            int iNextInt2 = new Random().nextInt(1051301517);
            int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
            this.h.d(setupCommandE, e2.getErrorCode(), ((com.assaabloy.mobilekeys.api.internal.f.a) a((int) SystemClock.elapsedRealtime(), iNextInt2, -972149349, (int) Runtime.getRuntime().totalMemory(), objArr2, startUptimeMillis2, 972149349)).b);
            throw new e(e2.getMessage(), e2.getErrorCode());
        }
    }
}
