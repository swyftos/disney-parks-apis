package com.assaabloy.seos.c.b;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.seos.access.crypto.InvalidSignatureException;
import com.assaabloy.seos.access.domain.AkeCertificate;
import com.assaabloy.seos.access.domain.AkeKeysetObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.domain.WritableSeosObject;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayInputStream;
import java.lang.reflect.Method;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Random;
import org.bouncycastle.jce.ECNamedCurveTable;
import org.bouncycastle.jce.ECPointUtil;
import org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;
import org.bouncycastle.jce.spec.ECNamedCurveSpec;

/* JADX INFO: loaded from: classes13.dex */
public interface b {

    /* JADX INFO: renamed from: com.assaabloy.seos.c.b.b$b, reason: collision with other inner class name */
    public static class C0108b implements b {
        private static int a = 1;
        private static int b;
        private AkeCertificate c = null;
        private byte[] d;
        private final AkeKeysetObject e;

        C0108b(byte[] bArr, AkeKeysetObject akeKeysetObject) {
            this.d = (byte[]) bArr.clone();
            this.e = akeKeysetObject;
        }

        private static /* synthetic */ Object a(Object[] objArr) {
            C0108b c0108b = (C0108b) objArr[0];
            int i = a;
            int i2 = i & 17;
            int i3 = (i | 17) & (~i2);
            int i4 = i2 << 1;
            int i5 = (i3 ^ i4) + ((i3 & i4) << 1);
            b = i5 % 128;
            int i10 = i5 % 2;
            AkeCertificate akeCertificateCertificate = c0108b.e.certificate();
            if (i10 == 0) {
                return akeCertificateCertificate.encoded();
            }
            akeCertificateCertificate.encoded();
            throw null;
        }

        private static /* synthetic */ Object b(Object[] objArr) {
            C0108b c0108b = (C0108b) objArr[0];
            int i = b;
            int i2 = ((i & (-108)) | ((~i) & 107)) + ((i & 107) << 1);
            a = i2 % 128;
            if (i2 % 2 != 0) {
                return ((AkeCertificate) c((int) Process.getStartElapsedRealtime(), -1561142316, 1561142317, (int) Process.getElapsedCpuTime(), (int) Runtime.getRuntime().freeMemory(), new Object[]{c0108b}, (int) Runtime.getRuntime().freeMemory())).publicPoint();
            }
            ((AkeCertificate) c((int) Process.getStartElapsedRealtime(), -1561142316, 1561142317, (int) Process.getElapsedCpuTime(), (int) Runtime.getRuntime().freeMemory(), new Object[]{c0108b}, (int) Runtime.getRuntime().freeMemory())).publicPoint();
            throw null;
        }

        public static /* synthetic */ Object c(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i10) {
            int i11 = ~i2;
            int i12 = ~((~i3) | i11);
            int i13 = ~(i10 | i11);
            int i14 = i12 | i13;
            int i15 = i13 | i3;
            int i16 = ~(i11 | i3);
            int i17 = i2 + i3 + i + (1577873432 * i4) + (977123338 * i5);
            int i18 = i17 * i17;
            int i19 = (((-1026819430) * i2) - 865599488) + ((-647756440) * i3) + (i14 * 189531495) + ((-189531495) * i15) + (189531495 * i16) + ((-837287936) * i) + ((-767557632) * i4) + (1290797056 * i5) + ((-539361280) * i18);
            int i20 = (i2 * (-1177406726)) + 1326046462 + (i3 * (-1177405720)) + (i14 * 503) + (i15 * (-503)) + (i16 * 503) + (i * (-1177406223)) + (i4 * 1546282648) + (i5 * (-1884272278)) + (i18 * 70909952);
            switch (i19 + (i20 * i20 * 451280896)) {
                case 1:
                    return d(objArr);
                case 2:
                    return c(objArr);
                case 3:
                    return a(objArr);
                case 4:
                    return b(objArr);
                case 5:
                    C0108b c0108b = (C0108b) objArr[0];
                    byte[] bArr = (byte[]) objArr[1];
                    int i21 = a;
                    int i22 = (i21 & (-22)) | ((~i21) & 21);
                    int i23 = (i21 & 21) << 1;
                    b = ((i22 ^ i23) + ((i23 & i22) << 1)) % 128;
                    c0108b.d = (byte[]) bArr.clone();
                    int i24 = b;
                    int i25 = i24 & 87;
                    int i26 = (i24 ^ 87) | i25;
                    a = ((i25 ^ i26) + ((i26 & i25) << 1)) % 128;
                    return null;
                case 6:
                    return g(objArr);
                default:
                    return e(objArr);
            }
        }

        private static /* synthetic */ Object d(Object[] objArr) {
            C0108b c0108b = (C0108b) objArr[0];
            int i = b;
            int i2 = (i ^ 83) + ((i & 83) << 1);
            a = i2 % 128;
            if (i2 % 2 == 0) {
                AkeCertificate akeCertificate = c0108b.c;
                throw null;
            }
            if (c0108b.c == null) {
                c0108b.c = AkeCertificate.parse(c0108b.d, c0108b.e.ifdRootKey());
                int i3 = a;
                int i4 = i3 & 23;
                int i5 = i3 | 23;
                b = (((i4 | i5) << 1) - (i5 ^ i4)) % 128;
            }
            AkeCertificate akeCertificate2 = c0108b.c;
            int i10 = a;
            int i11 = i10 & 103;
            int i12 = (((i10 ^ 103) | i11) << 1) - ((i10 | 103) & (~i11));
            b = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 43 / 0;
            }
            return akeCertificate2;
        }

        private static /* synthetic */ Object e(Object[] objArr) {
            C0108b c0108b = (C0108b) objArr[0];
            int i = b;
            int i2 = i & 45;
            int i3 = (((i | 45) & (~i2)) - (~(-(-(i2 << 1))))) - 1;
            a = i3 % 128;
            int i4 = i3 % 2;
            AkeCertificate akeCertificateCertificate = c0108b.e.certificate();
            if (i4 != 0) {
                return akeCertificateCertificate.publicPoint();
            }
            akeCertificateCertificate.publicPoint();
            throw null;
        }

        private static /* synthetic */ Object g(Object[] objArr) {
            C0108b c0108b = (C0108b) objArr[0];
            int i = b;
            a = ((i ^ 45) + ((i & 45) << 1)) % 128;
            int i2 = b;
            int i3 = i2 & 55;
            int i4 = i2 | 55;
            int i5 = (i3 & i4) + (i4 | i3);
            a = i5 % 128;
            if (i5 % 2 != 0) {
                return null;
            }
            throw null;
        }

        private AkeCertificate i() throws InvalidSignatureException {
            return (AkeCertificate) c((int) Process.getStartElapsedRealtime(), -1561142316, 1561142317, (int) Process.getElapsedCpuTime(), (int) Runtime.getRuntime().freeMemory(), new Object[]{this}, (int) Runtime.getRuntime().freeMemory());
        }

        @Override // com.assaabloy.seos.c.b.b
        public final void a() {
            c((int) Process.getStartElapsedRealtime(), 1911396039, -1911396037, (int) Runtime.getRuntime().totalMemory(), new Random().nextInt(46317173), new Object[]{this}, (int) SystemClock.elapsedRealtime());
        }

        @Override // com.assaabloy.seos.c.b.b
        public final byte[] b() throws InvalidSignatureException {
            return (byte[]) c((int) Runtime.getRuntime().maxMemory(), 1361285455, -1361285451, Process.myTid(), Thread.activeCount(), new Object[]{this}, (int) SystemClock.uptimeMillis());
        }

        @Override // com.assaabloy.seos.c.b.b
        public final void e() throws InvalidSignatureException {
            c(Process.myPid(), 1071142332, -1071142326, new Random().nextInt(1638800855), Thread.currentThread().getPriority(), new Object[]{this}, Process.myPid());
        }

        private static /* synthetic */ Object c(Object[] objArr) {
            C0108b c0108b = (C0108b) objArr[0];
            int i = b + 121;
            a = i % 128;
            if (i % 2 != 0) {
                AkeCertificate.parse(c0108b.d);
                return null;
            }
            AkeCertificate.parse(c0108b.d);
            throw null;
        }

        @Override // com.assaabloy.seos.c.b.b
        public final void d(byte[] bArr) {
            c((int) Thread.currentThread().getId(), -1517412691, 1517412696, new Random().nextInt(), Process.myPid(), new Object[]{this, bArr}, (int) Process.getStartElapsedRealtime());
        }

        @Override // com.assaabloy.seos.c.b.b
        public final byte[] d() {
            return (byte[]) c((int) Runtime.getRuntime().maxMemory(), -910970054, 910970054, (int) Thread.currentThread().getId(), (int) Runtime.getRuntime().maxMemory(), new Object[]{this}, (int) Process.getStartElapsedRealtime());
        }

        @Override // com.assaabloy.seos.c.b.b
        public final byte[] c() {
            return (byte[]) c(new Random().nextInt(), 841855661, -841855658, (int) SystemClock.elapsedRealtime(), (int) Thread.currentThread().getId(), new Object[]{this}, (int) SystemClock.elapsedRealtime());
        }
    }

    public static class d implements b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static final ECNamedCurveParameterSpec b;
        private static final ECNamedCurveSpec c;
        private static long g;
        private static final KeyFactory h;
        private static final CertificateFactory i;
        private static long j;
        private static int l;
        private static int m;
        private static int n;
        private static int o;
        private byte[] a;
        private final AkeKeysetObject d;
        private final com.assaabloy.seos.c.d.a e;
        private X509Certificate f = null;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r5, int r6, int r7) {
            /*
                int r5 = r5 * 2
                int r5 = r5 + 4
                int r6 = r6 + 65
                int r7 = r7 * 4
                int r0 = r7 + 1
                byte[] r1 = com.assaabloy.seos.c.b.b.d.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L15
                r4 = r6
                r3 = r2
                r6 = r5
                goto L28
            L15:
                r3 = r6
                r6 = r5
                r5 = r3
                r3 = r2
            L19:
                byte r4 = (byte) r5
                r0[r3] = r4
                if (r3 != r7) goto L24
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                return r5
            L24:
                int r3 = r3 + 1
                r4 = r1[r6]
            L28:
                int r4 = -r4
                int r5 = r5 + r4
                int r6 = r6 + 1
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.b.d.$$c(int, int, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            l = 0;
            o = 1;
            n = 0;
            m = 1;
            h();
            Object[] objArr = new Object[1];
            k("ࣀ༢ࢳ⼒鞆匣鞹苚祢싣ռᅈ\uebd1", View.MeasureSpec.getMode(0), objArr);
            ECNamedCurveParameterSpec parameterSpec = ECNamedCurveTable.getParameterSpec(((String) objArr[0]).intern());
            b = parameterSpec;
            c = new ECNamedCurveSpec(parameterSpec.getName(), parameterSpec.getCurve(), parameterSpec.getG(), parameterSpec.getN());
            try {
                Object[] objArr2 = new Object[1];
                p("稳\uf57a搠ퟦ䚮", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 36672, objArr2);
                i = CertificateFactory.getInstance(((String) objArr2[0]).intern());
                int i2 = (l + 73) % 128;
                o = i2;
                l = (i2 + 49) % 128;
                try {
                    Object[] objArr3 = new Object[1];
                    k("웋漙욎관\u0aa9㌾", ViewConfiguration.getJumpTapTimeout() >> 16, objArr3);
                    h = KeyFactory.getInstance(((String) objArr3[0]).intern());
                } catch (NoSuchAlgorithmException unused) {
                    Object[] objArr4 = new Object[1];
                    p("稨\ue7ed䇋ꎰ\u0d98澜줡⭓锽\uf71d儙닯᳞纼\ud8a0㪘ꑾ\u061c怾숫Ⱎ覸\uebd7嗋랠ᆐ獲\udd44㽖", 40423 - KeyEvent.getDeadChar(0, 0), objArr4);
                    throw com.assaabloy.seos.c.j.x.b(((String) objArr4[0]).intern());
                }
            } catch (CertificateException unused2) {
                Object[] objArr5 = new Object[1];
                p("稨\ue8ed忋슰㆘꒜ଡ繓\ued3d倝윙㗯飞ྼ犠\ue198呾묜⸶鴫\u0015盬\ue5d8䣌뾪⊇酼т歊\ude60䴟돳⛨闘\uf8aa澌퉮", 37607 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr5);
                throw com.assaabloy.seos.c.j.x.b(((String) objArr5[0]).intern());
            }
        }

        d(byte[] bArr, com.assaabloy.seos.c.d.a aVar, AkeKeysetObject akeKeysetObject) {
            this.a = (byte[]) bArr.clone();
            this.e = aVar;
            this.d = akeKeysetObject;
        }

        private static byte[] b(com.assaabloy.seos.c.d.a aVar, SeosTag seosTag, final String str) {
            int i2 = n + 21;
            m = i2 % 128;
            int i3 = i2 % 2;
            com.assaabloy.seos.c.j.r<WritableSeosObject> dataForTag = aVar.getDataForTag(seosTag);
            if (i3 == 0) {
                dataForTag.c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.b.b0
                    @Override // com.assaabloy.seos.c.j.q
                    public final Object get() {
                        return b.d.c(str);
                    }
                }).seosData();
                throw null;
            }
            byte[] bArrSeosData = dataForTag.c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.b.b0
                @Override // com.assaabloy.seos.c.j.q
                public final Object get() {
                    return b.d.c(str);
                }
            }).seosData();
            m = (n + 83) % 128;
            return bArrSeosData;
        }

        private X509Certificate f() throws CertificateException {
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int iActiveCount = Thread.activeCount();
            return (X509Certificate) a(iElapsedRealtime, Process.myPid(), 449882714, -449882713, iActiveCount, (int) Process.getStartUptimeMillis(), new Object[]{this});
        }

        static void h() {
            j = -2065441687926507365L;
            g = -7649009810521780802L;
        }

        static void init$0() {
            $$a = new byte[]{108, -28, 44, 28};
            $$b = 102;
        }

        private byte[] j() throws Throwable {
            n = (m + 103) % 128;
            com.assaabloy.seos.c.d.a aVar = this.e;
            SeosTag seosTagX509CertificateTag = this.d.x509CertificateTag();
            Object[] objArr = new Object[1];
            p("稹锩ꑃ띻욅퇍\ue0ef\uf019̶ቐⷍ㲥俚廢渽祋衽鮕ꪶ엯픓\ue43d\uf711ڞᆢ\u20c3㎽䌘剀浴糙辴黤긙뤫졚", TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 61223, objArr);
            byte[] bArrB = b(aVar, seosTagX509CertificateTag, ((String) objArr[0]).intern());
            int i2 = m + 91;
            n = i2 % 128;
            if (i2 % 2 == 0) {
                return bArrB;
            }
            throw null;
        }

        private static void k(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray;
            if (str != null) {
                int i3 = $11 + 41;
                $10 = i3 % 128;
                if (i3 % 2 != 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            com.e.b.q qVar = new com.e.b.q();
            char[] cArrA = com.e.b.q.a(j ^ (-8505602535158831873L), charArray, i2);
            qVar.b = 4;
            while (true) {
                int i4 = qVar.b;
                if (i4 >= cArrA.length) {
                    String str2 = new String(cArrA, 4, cArrA.length - 4);
                    $10 = ($11 + 23) % 128;
                    objArr[0] = str2;
                    return;
                }
                int i5 = i4 - 4;
                qVar.e = i5;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(j)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                    if (objE == null) {
                        int i10 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1981;
                        int i11 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19;
                        char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                        byte b2 = (byte) 0;
                        String str$$c = $$c(b2, (byte) (b2 | 43), b2);
                        Class cls = Long.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i10, i11, edgeSlop, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                    }
                    cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2079 - Color.blue(0), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 21, (char) ((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 56877), 1600006126, false, $$c(b3, (byte) (b3 | 42), b3), new Class[]{Object.class, Object.class});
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

        /* JADX WARN: Code duplicated, block: B:32:0x0124  */
        /* JADX WARN: Code duplicated, block: B:33:0x0125  */
        private static void p(String str, int i2, Object[] objArr) throws Throwable {
            Throwable cause;
            int i3;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.j jVar = new com.e.b.j();
            jVar.c = i2;
            int length = charArray.length;
            long[] jArr = new long[length];
            jVar.d = 0;
            $10 = ($11 + 91) % 128;
            while (true) {
                int i4 = jVar.d;
                if (i4 >= charArray.length) {
                    break;
                }
                try {
                    Object[] objArr2 = {Integer.valueOf(charArray[i4]), jVar, jVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                    if (objE == null) {
                        byte b2 = (byte) 0;
                        i3 = -1500649909;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getPressedStateDuration() >> 16) + 1236, (ViewConfiguration.getPressedStateDuration() >> 16) + 19, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1), 699471353, false, $$c(b2, (byte) (b2 | 57), b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                    } else {
                        i3 = -1500649909;
                    }
                    jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (g ^ (-7096014240360990763L));
                    Object[] objArr3 = {jVar, jVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0) + 19, (char) (8784 - View.MeasureSpec.getSize(0)), 15327058, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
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
            char[] cArr = new char[length];
            jVar.d = 0;
            while (true) {
                int i5 = jVar.d;
                if (i5 >= charArray.length) {
                    break;
                }
                cArr[i5] = (char) jArr[i5];
                Object[] objArr4 = {jVar, jVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 975, 19 - View.combineMeasuredStates(0, 0), (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 8784), 15327058, false, $$c(b5, b10, b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            String str2 = new String(cArr);
            int i10 = $11 + 41;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
            objArr[0] = str2;
        }

        @Override // com.assaabloy.seos.c.b.b
        public final byte[] c() throws Throwable {
            int i2 = n + 113;
            m = i2 % 128;
            int i3 = i2 % 2;
            byte[] bArrJ = j();
            if (i3 == 0) {
                int i4 = 29 / 0;
            }
            n = (m + 117) % 128;
            return bArrJ;
        }

        @Override // com.assaabloy.seos.c.b.b
        public final byte[] d() throws Throwable {
            n = (m + 21) % 128;
            byte[] bArrA = a(j());
            m = (n + 35) % 128;
            return bArrA;
        }

        @Override // com.assaabloy.seos.c.b.b
        public final void e() throws Throwable {
            com.assaabloy.seos.c.d.a aVar = this.e;
            SeosTag seosTagRootPublicKeyTag = this.d.rootPublicKeyTag();
            Object[] objArr = new Object[1];
            k("繨媭縺ᡪ鑄ڬꃄ脍ྊ霼㉜ኛ鴭敍莢汸⪭\uebdbᕾﷱ롋砩朐佇䧗컭\ue8d2\ud8cc흩弎穢⪦擷ⶍ쯲ꐾ\uf287눼嵌㖌", 1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr);
            byte[] bArrB = b(aVar, seosTagRootPublicKeyTag, ((String) objArr[0]).intern());
            ECNamedCurveSpec eCNamedCurveSpec = c;
            try {
                PublicKey publicKeyGeneratePublic = h.generatePublic(new ECPublicKeySpec(ECPointUtil.decodePoint(eCNamedCurveSpec.getCurve(), bArrB), eCNamedCurveSpec));
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int iActiveCount = Thread.activeCount();
                ((X509Certificate) a(iElapsedRealtime, Process.myPid(), 449882714, -449882713, iActiveCount, (int) Process.getStartUptimeMillis(), new Object[]{this})).verify(publicKeyGeneratePublic);
                n = (m + 87) % 128;
            } catch (NoSuchAlgorithmException | InvalidKeySpecException unused) {
                Object[] objArr2 = new Object[1];
                k("骎c髍銩ࢶ屦⨏ᷴ\ueb71췣룑蹣秀㾎व\uf093칟넛龸愐岫⋧\uede4펶괲鐾扁䐾㎇ׄ\uf0a1뙙耋睅䅧㣏ᘮ\ue8f2힕ꥳ擲婾␅ᯣ\uf54b찔", View.MeasureSpec.getSize(0), objArr2);
                throw com.assaabloy.seos.c.j.x.b(((String) objArr2[0]).intern());
            }
        }

        public static /* synthetic */ Object a(int i2, int i3, int i4, int i5, int i10, int i11, Object[] objArr) throws Throwable {
            int i12 = ~((~i2) | i4);
            int i13 = (~((~i4) | (~i5))) | i12;
            int i14 = i4 | i5;
            int i15 = i4 + i5 + i10 + ((-39394691) * i3) + ((-2104995841) * i11);
            int i16 = i15 * i15;
            int i17 = (i4 * (-1880913482)) + 198443008 + ((-1880913482) * i5) + ((-1126725195) * i12) + (i13 * 1126725195) + (1126725195 * i14) + ((-754188288) * i10) + ((-1529085952) * i3) + ((-319553536) * i11) + ((-289079296) * i16);
            int i18 = ((i4 * 1773844906) - 1404835566) + (i5 * 1773844906) + (i12 * (-613)) + (i13 * 613) + (i14 * 613) + (i10 * 1773845519) + (i3 * 1055723859) + (i11 * 1996616689) + (i16 * (-1450508288));
            int i19 = i17 + (i18 * i18 * (-778371072));
            if (i19 == 1) {
                return d(objArr);
            }
            if (i19 == 2) {
                Certificate certificate = (Certificate) objArr[0];
                if (certificate.getPublicKey() instanceof ECPublicKey) {
                    byte[] bArrD = d((ECPublicKey) certificate.getPublicKey());
                    n = (m + 81) % 128;
                    return bArrD;
                }
                m = (n + 113) % 128;
                Object[] objArr2 = new Object[1];
                p("稻톧\u2d7b礬퓦ₕ簝젏⟆玓콱\u1af1皩숮ḭ疒쇎ᴒ楐쓰ၼ氣믿ក捚뼜ૈ暋눶৪斠넬ഥ壝뒍\u0000導ꮸܽ匁껀漢噄ꈚ溜喇ꄶﳗ䢾ꑻ", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 43961, objArr2);
                throw com.assaabloy.seos.c.j.x.a(((String) objArr2[0]).intern());
            }
            d dVar = (d) objArr[0];
            n = (m + 5) % 128;
            byte[] bArr = (byte[]) a((int) Runtime.getRuntime().totalMemory(), Thread.activeCount(), -139725479, 139725481, new Random().nextInt(1890792963), new Random().nextInt(2035419059), new Object[]{(X509Certificate) a((int) SystemClock.elapsedRealtime(), Process.myPid(), 449882714, -449882713, Thread.activeCount(), (int) Process.getStartUptimeMillis(), new Object[]{dVar})});
            n = (m + 77) % 128;
            return bArr;
        }

        private static int c(byte[] bArr) {
            m = (n + 69) % 128;
            for (int i2 = 0; i2 < bArr.length; i2++) {
                m = (n + 73) % 128;
                if (bArr[i2] != 0) {
                    return i2;
                }
            }
            return bArr.length;
        }

        @Override // com.assaabloy.seos.c.b.b
        public final byte[] b() throws CertificateException {
            Object[] objArr = {this};
            return (byte[]) a((int) Process.getStartUptimeMillis(), new Random().nextInt(1623199196), -971508989, 971508989, Thread.currentThread().getPriority(), (int) Process.getStartElapsedRealtime(), objArr);
        }

        @Override // com.assaabloy.seos.c.b.b
        public final void d(byte[] bArr) {
            m = (n + 55) % 128;
            this.a = (byte[]) bArr.clone();
            n = (m + 47) % 128;
        }

        private static /* synthetic */ Object d(Object[] objArr) {
            d dVar = (d) objArr[0];
            int i2 = n + 19;
            int i3 = i2 % 128;
            m = i3;
            if (i2 % 2 != 0) {
                if (dVar.f == null) {
                    n = (i3 + 111) % 128;
                    dVar.f = e(dVar.a);
                }
                return dVar.f;
            }
            X509Certificate x509Certificate = dVar.f;
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.assaabloy.seos.c.a c(String str) {
            m = (n + 23) % 128;
            com.assaabloy.seos.c.a aVarA = com.assaabloy.seos.c.j.x.a(str);
            n = (m + 29) % 128;
            return aVarA;
        }

        private static X509Certificate e(byte[] bArr) throws Throwable {
            int i2 = n;
            m = (i2 + 123) % 128;
            if (bArr.length == 0) {
                int i3 = i2 + 93;
                m = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = new Object[1];
                    p("稳ᓡꜥ㙯삷厳\ue274素\u0fe7麵⥻렷䫼\ue5b9瑭ܿ醻₧덪䈨\udcf3澡﹨褬ᯰꫬ䕣퐡暯\uf1ac聨ጾ귪", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) * 19973, objArr);
                    throw com.assaabloy.seos.c.j.x.a(((String) objArr[0]).intern());
                }
                Object[] objArr2 = new Object[1];
                p("稳ᓡꜥ㙯삷厳\ue274素\u0fe7麵⥻렷䫼\ue5b9瑭ܿ醻₧덪䈨\udcf3澡﹨褬ᯰꫬ䕣퐡暯\uf1ac聨ጾ귪", 28351 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), objArr2);
                throw com.assaabloy.seos.c.j.x.a(((String) objArr2[0]).intern());
            }
            X509Certificate x509Certificate = (X509Certificate) i.generateCertificate(new ByteArrayInputStream(bArr));
            m = (n + 29) % 128;
            return x509Certificate;
        }

        private static byte[] c(Certificate certificate) {
            Object[] objArr = {certificate};
            return (byte[]) a((int) Runtime.getRuntime().totalMemory(), Thread.activeCount(), -139725479, 139725481, new Random().nextInt(1890792963), new Random().nextInt(2035419059), objArr);
        }

        @Override // com.assaabloy.seos.c.b.b
        public final void a() throws CertificateException {
            int i2 = m + 17;
            n = i2 % 128;
            if (i2 % 2 == 0) {
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int iActiveCount = Thread.activeCount();
                return;
            }
            int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
            int iActiveCount2 = Thread.activeCount();
            throw null;
        }

        private static byte[] d(ECPublicKey eCPublicKey) {
            m = (n + 85) % 128;
            int fieldSize = (c.getCurve().getField().getFieldSize() + 7) >> 3;
            byte[] byteArray = eCPublicKey.getW().getAffineX().toByteArray();
            int iC = c(byteArray);
            int length = byteArray.length - iC;
            byte[] byteArray2 = eCPublicKey.getW().getAffineY().toByteArray();
            int iC2 = c(byteArray2);
            int length2 = byteArray2.length - iC2;
            int i2 = (fieldSize << 1) + 1;
            byte[] bArr = new byte[i2];
            bArr[0] = 4;
            System.arraycopy(byteArray, iC, bArr, (fieldSize - length) + 1, length);
            System.arraycopy(byteArray2, iC2, bArr, i2 - length2, length2);
            m = (n + 7) % 128;
            return bArr;
        }

        public static byte[] a(byte[] bArr) throws Throwable {
            int i2 = n + 5;
            m = i2 % 128;
            try {
                if (i2 % 2 != 0) {
                    Object[] objArr = {e(bArr)};
                    return (byte[]) a((int) Runtime.getRuntime().totalMemory(), Thread.activeCount(), -139725479, 139725481, new Random().nextInt(1890792963), new Random().nextInt(2035419059), objArr);
                }
                Object[] objArr2 = {e(bArr)};
                throw null;
            } catch (CertificateException unused) {
                Object[] objArr3 = new Object[1];
                p("種ꌂ젯\uf155ṵ䟌油閷닁\udbebČ⸬坈簔ꕘ슽\ueb98ႀ㧮朏谅딨퉐ﭠ₊䦫皴鿆쓺", 55579 - Color.red(0), objArr3);
                throw com.assaabloy.seos.c.j.x.b(((String) objArr3[0]).intern());
            }
        }
    }

    static b c(boolean z, com.assaabloy.seos.c.d.a aVar, AkeKeysetObject akeKeysetObject, byte[] bArr) {
        return z ? new d(bArr, aVar, akeKeysetObject) : new C0108b(bArr, akeKeysetObject);
    }

    void a() throws CertificateException;

    byte[] b() throws CertificateException, InvalidSignatureException;

    byte[] c();

    void d(byte[] bArr);

    byte[] d();

    void e() throws SignatureException, InvalidKeyException, CertificateException, InvalidSignatureException, NoSuchProviderException;
}
