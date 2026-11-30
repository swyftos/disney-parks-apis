package com.assaabloy.seos.c.a.e;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EcdsaSignature;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.c.j.x;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.j;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.crypto.KeyAgreement;

/* JADX INFO: loaded from: classes13.dex */
public final class d implements EccPrivateKey {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final byte[] a;
    private static final byte[] b;
    private static long d;
    private static final byte[] e;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private final PrivateKey c;

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, byte r7, short r8) {
        /*
            byte[] r0 = com.assaabloy.seos.c.a.e.d.$$a
            int r8 = r8 * 57
            int r8 = 122 - r8
            int r7 = r7 * 2
            int r7 = 3 - r7
            int r6 = r6 * 3
            int r1 = 1 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L1a
            r3 = r0
            r4 = r2
            r0 = r8
            r8 = r7
            goto L31
        L1a:
            r3 = r2
        L1b:
            byte r4 = (byte) r8
            int r7 = r7 + 1
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L2a
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L2a:
            r3 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r0
            r0 = r5
        L31:
            int r7 = -r7
            int r7 = r7 + r0
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.a.e.d.$$c(int, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        h = 1;
        g = 0;
        j = 1;
        c();
        ViewConfiguration.getKeyRepeatDelay();
        Object[] objArr = new Object[1];
        f("\ue36a蹧㥰ꑍ坞숫洤ᠰ", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 27917, objArr);
        b = HexUtils.toBytes(((String) objArr[0]).intern());
        e = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        a = new byte[]{0, -128};
        h = (i + 109) % 128;
    }

    public d(PrivateKey privateKey) {
        this.c = privateKey;
    }

    private byte[] b(byte[] bArr) throws Throwable {
        ECPublicKey eCPublicKeyD;
        KeyAgreement keyAgreement;
        int i2 = g + 99;
        j = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                eCPublicKeyD = a.d(bArr);
                Object[] objArr = new Object[1];
                f("\ue31f鮌ሴ読", 5758 >> (ViewConfiguration.getLongPressTimeout() + 119), objArr);
                keyAgreement = KeyAgreement.getInstance(((String) objArr[0]).intern());
                keyAgreement.init(this.c);
            } else {
                eCPublicKeyD = a.d(bArr);
                Object[] objArr2 = new Object[1];
                f("\ue31f鮌ሴ読", (ViewConfiguration.getLongPressTimeout() >> 16) + 30869, objArr2);
                keyAgreement = KeyAgreement.getInstance(((String) objArr2[0]).intern());
                keyAgreement.init(this.c);
            }
            keyAgreement.doPhase(eCPublicKeyD, true);
            return keyAgreement.generateSecret();
        } catch (InvalidKeyException unused) {
            Object[] objArr3 = new Object[1];
            f("\ue313덅䏎ቨꋲ焆Ƙ큭悗ム읳鞡♽\uf682蔍", 20593 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr3);
            throw x.d(((String) objArr3[0]).intern());
        } catch (NoSuchAlgorithmException e2) {
            StringBuilder sb = new StringBuilder();
            Object[] objArr4 = new Object[1];
            f("\ue31b峫鲇\udca2ᱜ屢鰀\udc39ᷟ嶿鶖\udd4aᵲ嵃鴿\udedcỺ庇麿\ude4fṪ帞鿀\udfbbῂ", 49117 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr4);
            sb.append(((String) objArr4[0]).intern());
            sb.append(e2.getMessage());
            throw new UnsupportedOperationException(sb.toString());
        }
    }

    static void c() {
        d = -6867910656949316465L;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x013f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0140  */
    private static void f(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        int i3;
        int i4 = $10 + 13;
        int i5 = i4 % 128;
        $11 = i5;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (str != null) {
            $10 = (i5 + 77) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        j jVar = new j();
        jVar.c = i2;
        int length = cArr.length;
        long[] jArr = new long[length];
        int i10 = 0;
        jVar.d = 0;
        while (true) {
            int i11 = jVar.d;
            if (i11 >= cArr.length) {
                break;
            }
            char c = cArr[i11];
            try {
                Object[] objArr2 = new Object[3];
                objArr2[2] = jVar;
                objArr2[1] = jVar;
                objArr2[i10] = Integer.valueOf(c);
                Object objE = e.e(-1881854752);
                if (objE == null) {
                    i3 = -1500649909;
                    byte b2 = (byte) i10;
                    byte b3 = b2;
                    objE = e.a((ViewConfiguration.getKeyRepeatDelay() >> 16) + 1236, View.getDefaultSize(i10, i10) + 19, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 699471353, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i3 = -1500649909;
                }
                jArr[i11] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (d ^ (-7096014240360990763L));
                Object[] objArr3 = new Object[2];
                objArr3[1] = jVar;
                objArr3[i10] = jVar;
                Object objE2 = e.e(i3);
                if (objE2 == null) {
                    int i12 = i10;
                    int iCombineMeasuredStates = 976 - View.combineMeasuredStates(i12, i12);
                    int iBlue = Color.blue(i12) + 19;
                    char cNormalizeMetaState = (char) (KeyEvent.normalizeMetaState(i12) + 8784);
                    byte b4 = (byte) i12;
                    byte b5 = b4;
                    objE2 = e.a(iCombineMeasuredStates, iBlue, cNormalizeMetaState, 15327058, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i10 = 0;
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
            int i13 = jVar.d;
            if (i13 >= cArr.length) {
                objArr[0] = new String(cArr2);
                return;
            }
            cArr2[i13] = (char) jArr[i13];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = e.e(-1500649909);
            if (objE3 == null) {
                byte b10 = (byte) 0;
                byte b11 = b10;
                objE3 = e.a(976 - (ViewConfiguration.getScrollBarSize() >> 8), ExpandableListView.getPackedPositionChild(0L) + 20, (char) (8784 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), 15327058, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
    }

    static void init$0() {
        $$a = new byte[]{87, 87, 8, -84};
        $$b = 151;
    }

    @Override // com.assaabloy.seos.access.crypto.EccPrivateKey
    public final Map<Byte, SymmetricKey> deriveKeys(byte[] bArr, byte[] bArr2, byte... bArr3) throws Throwable {
        try {
            byte[] bArrB = b(bArr);
            Object[] objArr = new Object[1];
            f("\ue309脏✡씠欜৾꿂", 25117 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr);
            MessageDigest messageDigest = MessageDigest.getInstance(((String) objArr[0]).intern());
            messageDigest.update(bArrB);
            messageDigest.update(b);
            byte[] bArrDigest = messageDigest.digest();
            EncryptionAlgorithm encryptionAlgorithm = EncryptionAlgorithm.AES_128;
            c cVar = new c(encryptionAlgorithm, Arrays.copyOf(bArrDigest, encryptionAlgorithm.keySize()));
            HashMap map = new HashMap();
            g = (j + 99) % 128;
            for (byte b2 : bArr3) {
                j = (g + 7) % 128;
                map.put(Byte.valueOf(b2), cVar.deriveNIST_800_108((byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().freeMemory(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().freeMemory(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), e}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), Byte.valueOf(b2)}, -1064462206, 1064462206, Process.myUid(), new Random().nextInt(1137216557), (int) SystemClock.uptimeMillis()), (byte) 0}, -1064462206, 1064462206, Process.myUid(), new Random().nextInt(1137216557), (int) SystemClock.uptimeMillis()), a}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority()), 1, bArr2));
            }
            return map;
        } catch (NoSuchAlgorithmException e2) {
            StringBuilder sb = new StringBuilder();
            Object[] objArr2 = new Object[1];
            f("\ue31b峫鲇\udca2ᱜ屢鰀\udc39ᷟ嶿鶖\udd4aᵲ嵃鴿\udedcỺ庇麿\ude4fṪ帞鿀\udfbbῂ", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 49117, objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(e2.getMessage());
            throw new UnsupportedOperationException(sb.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        if ((r0 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        r2 = new java.lang.Object[1];
        f("\ue318\uda32酧䣗ގﴪ둀玅⫗\ue012\udf48隱䷯ଭ쉫맩烾⸸\ue530\udcaf鯻儯ࠖ읈뺇痙㌍\uea15ꆝ飖嘅ങ쒞菦礴ぬ\uefeeꛭ鰻季ዲ짬蜽縆㕔\uec86ꯘ慉塚ច컙萋䍟㪏\uf1e1꽡晩嶪ᓱ", android.graphics.Color.green(0) + 14653, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        throw new java.lang.IllegalStateException(((java.lang.String) r2[0]).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if ((r4.c instanceof java.security.interfaces.ECPrivateKey) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if ((r4.c instanceof java.security.interfaces.ECPrivateKey) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        r4 = org.bouncycastle.util.BigIntegers.asUnsignedByteArray(32, ((java.security.interfaces.ECPrivateKey) r4.c).getS());
        r0 = com.assaabloy.seos.c.a.e.d.g + 71;
        com.assaabloy.seos.c.a.e.d.j = r0 % 128;
     */
    @Override // com.assaabloy.seos.access.crypto.EccPrivateKey
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] getBytes() throws java.lang.Throwable {
        /*
            r4 = this;
            int r0 = com.assaabloy.seos.c.a.e.d.j
            int r0 = r0 + 39
            int r1 = r0 % 128
            com.assaabloy.seos.c.a.e.d.g = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L17
            java.security.PrivateKey r0 = r4.c
            boolean r0 = r0 instanceof java.security.interfaces.ECPrivateKey
            r2 = 22
            int r2 = r2 / r1
            if (r0 == 0) goto L3a
            goto L1d
        L17:
            java.security.PrivateKey r0 = r4.c
            boolean r0 = r0 instanceof java.security.interfaces.ECPrivateKey
            if (r0 == 0) goto L3a
        L1d:
            java.security.PrivateKey r4 = r4.c
            java.security.interfaces.ECPrivateKey r4 = (java.security.interfaces.ECPrivateKey) r4
            java.math.BigInteger r4 = r4.getS()
            r0 = 32
            byte[] r4 = org.bouncycastle.util.BigIntegers.asUnsignedByteArray(r0, r4)
            int r0 = com.assaabloy.seos.c.a.e.d.g
            int r0 = r0 + 71
            int r1 = r0 % 128
            com.assaabloy.seos.c.a.e.d.j = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L38
            return r4
        L38:
            r4 = 0
            throw r4
        L3a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            int r0 = android.graphics.Color.green(r1)
            int r0 = r0 + 14653
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "\ue318\uda32酧䣗ގﴪ둀玅⫗\ue012\udf48隱䷯ଭ쉫맩烾⸸\ue530\udcaf鯻儯ࠖ읈뺇痙㌍\uea15ꆝ飖嘅ങ쒞菦礴ぬ\uefeeꛭ鰻季ዲ짬蜽縆㕔\uec86ꯘ慉塚ច컙萋䍟㪏\uf1e1꽡晩嶪ᓱ"
            f(r3, r0, r2)
            r0 = r2[r1]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.a.e.d.getBytes():byte[]");
    }

    @Override // com.assaabloy.seos.access.crypto.EccPrivateKey
    public final EcdsaSignature sign(byte[] bArr) throws Throwable {
        EcdsaSignature ecdsaSignatureDecodeAsn1;
        int i2 = g + 89;
        j = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Object[] objArr = new Object[1];
                f("\ue309鷹ọ龩ᣃ駻\u1aaf魞ᑶ镱ᘱ需ယ鋦Ꮑ", 19968 >> TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr);
                Signature signature = Signature.getInstance(((String) objArr[0]).intern());
                signature.initSign(this.c);
                signature.update(bArr);
                ecdsaSignatureDecodeAsn1 = EcdsaSignature.decodeAsn1(signature.sign());
            } else {
                Object[] objArr2 = new Object[1];
                f("\ue309鷹ọ龩ᣃ駻\u1aaf魞ᑶ镱ᘱ需ယ鋦Ꮑ", 32491 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr2);
                Signature signature2 = Signature.getInstance(((String) objArr2[0]).intern());
                signature2.initSign(this.c);
                signature2.update(bArr);
                ecdsaSignatureDecodeAsn1 = EcdsaSignature.decodeAsn1(signature2.sign());
            }
            g = (j + 113) % 128;
            return ecdsaSignatureDecodeAsn1;
        } catch (InvalidKeyException unused) {
            Object[] objArr3 = new Object[1];
            f("\ue313덅䏎ቨꋲ焆Ƙ큭悗ム읳鞡♽\uf682蔍", View.combineMeasuredStates(0, 0) + 20593, objArr3);
            throw x.d(((String) objArr3[0]).intern());
        } catch (NoSuchAlgorithmException unused2) {
            Object[] objArr4 = new Object[1];
            f("\ue31b퍣莗珊≼ኚ싐녡憟冇f\uf092ꃒ霫䞏㟔\ue67a횏蛏畧▊ᗆ쑰듃撂孄ரﯬꨤ髎䪚㥦\ue993\ud9db衸碀⣭ὗ쾗뿨", 12373 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr4);
            throw new UnsupportedOperationException(((String) objArr4[0]).intern());
        } catch (SignatureException unused3) {
            Object[] objArr5 = new Object[1];
            f("\ue31f关螞\uf424⩄颽촋͎燥ꘇᒽ䫝뽹\uede5⏍遪욙㬢楝\udffcణ", 45659 - View.combineMeasuredStates(0, 0), objArr5);
            throw x.d(((String) objArr5[0]).intern());
        }
    }

    public d(byte[] bArr) throws Throwable {
        try {
            this.c = b.d.generatePrivate(new ECPrivateKeySpec(new BigInteger(1, bArr), b.a));
        } catch (InvalidKeySpecException unused) {
            Object[] objArr = new Object[1];
            f("\ue313덅䏎ቨꋲ焆Ƙ큭悗ム읳鞡♽\uf682蔍", TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 20593, objArr);
            throw x.d(((String) objArr[0]).intern());
        }
    }
}
