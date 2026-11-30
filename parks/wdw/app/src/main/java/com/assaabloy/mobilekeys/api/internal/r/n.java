package com.assaabloy.mobilekeys.api.internal.r;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.ApplicationProperty;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.endpointApi.dto.EndpointApiProperty;
import com.assaabloy.mobilekeys.endpointApi.dto.UpdateProperties;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.zip.Adler32;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public class n implements com.assaabloy.mobilekeys.api.internal.d.b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger e;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private final com.assaabloy.mobilekeys.api.internal.f.c a;
    private final c b;
    private final ApplicationProperty[] c;
    private final MobileKeysCallback d;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, int r7, byte r8) {
        /*
            int r7 = r7 * 4
            int r0 = 1 - r7
            int r6 = r6 * 3
            int r6 = r6 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.r.n.$$a
            int r8 = r8 * 2
            int r8 = 104 - r8
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L1a
            r8 = r6
            r3 = r1
            r4 = r2
            r1 = r7
            goto L30
        L1a:
            r3 = r2
        L1b:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L26:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L30:
            int r6 = r6 + r1
            int r8 = r8 + 1
            r1 = r8
            r8 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.n.$$c(int, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        j = 1;
        i = 0;
        g = 1;
        b();
        Intrinsics.checkNotNullParameter(n.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {n.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 704, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 42, (char) ((Process.myPid() >> 22) + 4770), -1006623861, false, "b", new Class[]{Class.class});
            }
            e = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            h = (j + 43) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public n(com.assaabloy.mobilekeys.api.internal.f.c cVar, MobileKeysCallback mobileKeysCallback, c cVar2, ApplicationProperty... applicationPropertyArr) {
        this.a = cVar;
        this.d = mobileKeysCallback;
        this.b = cVar2;
        this.c = applicationPropertyArr;
    }

    static void b() {
        f = -2108220218;
    }

    private String e() throws Throwable {
        int i2 = i + 13;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            return o.b(this.b.d.getDirectDownloadURL(), this.b.d.getSeosId());
        }
        o.b(this.b.d.getDirectDownloadURL(), this.b.d.getSeosId());
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{97, 67, 11, -59};
        $$b = 171;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0164  */
    /* JADX WARN: Code duplicated, block: B:39:0x0165  */
    private static void k(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        int i5;
        Throwable cause;
        int i10;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr = new char[i3];
        int i11 = 0;
        mVar.d = 0;
        while (true) {
            int i12 = mVar.d;
            if (i12 >= i3) {
                break;
            }
            char c = charArray[i12];
            mVar.e = c;
            char c2 = (char) (i4 + c);
            cArr[i12] = c2;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(f);
                objArr2[i11] = Integer.valueOf(c2);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int i13 = 1275 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i11) + 19;
                    char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    i10 = 224540892;
                    byte b = (byte) i11;
                    byte b2 = b;
                    String str$$c = $$c(b, b2, (byte) (b2 + 1));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i13, iIndexOf, scrollDefaultDelay, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    i10 = 224540892;
                }
                cArr[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i11] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                if (objE2 == null) {
                    int i14 = i11;
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i14, i14), 19 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) (4787 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), -1425669691, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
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
            $11 = ($10 + 3) % 128;
            mVar.c = i2;
            char[] cArr2 = new char[i3];
            i5 = 0;
            System.arraycopy(cArr, 0, cArr2, 0, i3);
            int i15 = mVar.c;
            System.arraycopy(cArr2, 0, cArr, i3 - i15, i15);
            int i16 = mVar.c;
            System.arraycopy(cArr2, i16, cArr, 0, i3 - i16);
        } else {
            i5 = 0;
        }
        if (z) {
            $10 = ($11 + 119) % 128;
            char[] cArr3 = new char[i3];
            mVar.d = i5;
            while (true) {
                int i17 = mVar.d;
                if (i17 >= i3) {
                    break;
                }
                $11 = ($10 + 77) % 128;
                cArr3[i17] = cArr[(i3 - i17) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1160 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), View.MeasureSpec.getSize(0) + 19, (char) (4786 - Color.alpha(0)), -1425669691, false, $$c(b5, b10, b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            $11 = ($10 + 95) % 128;
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.d.b
    public final com.assaabloy.mobilekeys.api.internal.d.e d() throws Throwable {
        i = (g + 97) % 128;
        c cVar = this.b;
        Map<EndpointApiProperty, String> mapA = b.a(cVar.d, cVar.b, cVar.e, this.c);
        Intrinsics.checkNotNullParameter(mapA, ResidentOffersDataFactory.EMPTY_STRING);
        String strE = com.assaabloy.mobilekeys.common.c.e.j.e(mapA, com.assaabloy.mobilekeys.common.c.e.j.c.a);
        if (!strE.equals(this.b.b.j())) {
            try {
                com.assaabloy.mobilekeys.api.internal.f.a aVarE = this.a.e(e(), GsonInstrumentation.toJson(new Gson(), new UpdateProperties().withProperties(mapA)), com.assaabloy.mobilekeys.api.internal.f.c.e.c, this.b.b.r());
                int i2 = aVarE.b;
                if (i2 != 200 && i2 != 201 && i2 != 202) {
                    int i3 = g;
                    i = (i3 + 107) % 128;
                    if (i2 != 204) {
                        i = (i3 + 13) % 128;
                        MobileKeysCallback mobileKeysCallback = this.d;
                        InternalErrorCode internalErrorCode = InternalErrorCode.INTERNAL_ERROR;
                        StringBuilder sb = new StringBuilder();
                        Object[] objArr = new Object[1];
                        k(31 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), true, "\u0006\u0005\u0010\u0004\uffc1\u0014\u0016\u0015\u0002\u0015\u0014\uffc1\t\u0015\n\u0018\uffc1\u0005\u0006\r\n\u0002\u0007\uffc1\u0015\u0014\u0006\u0016\u0012\u0006\ufff3\uffc1", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 32, 205 - View.resolveSizeAndState(0, 0, 0), objArr);
                        sb.append(((String) objArr[0]).intern());
                        sb.append(aVarE.b);
                        Object[] objArr2 = new Object[1];
                        k(4 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), true, "%\u0018ￖ￢ￖ\ufff0/\u001a", 8 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 184 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), objArr2);
                        sb.append(((String) objArr2[0]).intern());
                        sb.append(aVarE.a);
                        return new com.assaabloy.mobilekeys.api.internal.d.o(mobileKeysCallback, new ApiException(internalErrorCode, sb.toString(), MobileKeysApiAdditionalErrorCode.REQUEST_FAILURE));
                    }
                }
                this.b.b.d(strE);
                if (this.b.d.isPersonalized()) {
                    int i4 = g + 113;
                    i = i4 % 128;
                    if (i4 % 2 != 0) {
                        c cVar2 = this.b;
                        cVar2.b.b(cVar2.d.getSeosId(), System.currentTimeMillis());
                        throw null;
                    }
                    c cVar3 = this.b;
                    cVar3.b.b(cVar3.d.getSeosId(), System.currentTimeMillis());
                }
            } catch (com.assaabloy.mobilekeys.api.internal.f.f e2) {
                e.warn(e2.getMessage());
                return new com.assaabloy.mobilekeys.api.internal.d.o(this.d, new ApiException(InternalErrorCode.SERVER_COMMUNICATION_FAILED, e2, (MobileKeysApiAdditionalErrorCode) null));
            }
        }
        return new com.assaabloy.mobilekeys.api.internal.d.o(this.d);
    }

    public static long e(Map<EndpointApiProperty, String> map) throws Throwable {
        Adler32 adler32 = new Adler32();
        for (String str : map.values()) {
            if (str != null) {
                int i2 = g + 27;
                i = i2 % 128;
                if (i2 % 2 == 0) {
                    if (!str.isEmpty()) {
                        int i3 = i + 3;
                        g = i3 % 128;
                        if (i3 % 2 == 0) {
                            Object[] objArr = new Object[1];
                            k(24 / (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), true, "\ufff4￩\u0002\u0010\u0011", 3 << (ViewConfiguration.getDoubleTapTimeout() * 52), 2054 << TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), objArr);
                            adler32.update(str.getBytes(Charset.forName(((String) objArr[0]).intern())));
                        } else {
                            Object[] objArr2 = new Object[1];
                            k(6 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), true, "\ufff4￩\u0002\u0010\u0011", 5 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 178 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), objArr2);
                            adler32.update(str.getBytes(Charset.forName(((String) objArr2[0]).intern())));
                        }
                    }
                } else {
                    str.isEmpty();
                    throw null;
                }
            }
            g = (i + 95) % 128;
        }
        return adler32.getValue();
    }
}
