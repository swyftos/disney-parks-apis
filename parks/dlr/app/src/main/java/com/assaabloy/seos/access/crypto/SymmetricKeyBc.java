package com.assaabloy.seos.access.crypto;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import androidx.security.crypto.MasterKey;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.util.SeosException;
import com.e.b.q;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.crypto.modes.NISTCTSBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class SymmetricKeyBc implements SymmetricKey {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10 = 0;
    private static int $11 = 0;
    private static final int KEY_SIZE_IN_BYTES = 16;
    private static int c;
    private static int d;
    private static long e;
    private final EncryptionAlgorithm encryptionAlgorithm;
    private final byte[] key;
    private final CipherParameters keyParameter;

    /* JADX INFO: renamed from: com.assaabloy.seos.access.crypto.SymmetricKeyBc$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$assaabloy$seos$access$crypto$EncryptionAlgorithm;

        static {
            int[] iArr = new int[EncryptionAlgorithm.values().length];
            $SwitchMap$com$assaabloy$seos$access$crypto$EncryptionAlgorithm = iArr;
            try {
                iArr[EncryptionAlgorithm.AES_128.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$assaabloy$seos$access$crypto$EncryptionAlgorithm[EncryptionAlgorithm.TRIPLE_DES_2K.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r5, int r6, byte r7) {
        /*
            byte[] r0 = com.assaabloy.seos.access.crypto.SymmetricKeyBc.$$c
            int r7 = r7 + 107
            int r5 = r5 + 4
            int r6 = r6 * 4
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r7
            r4 = r2
            r7 = r6
            goto L25
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L21
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L21:
            int r5 = r5 + 1
            r3 = r0[r5]
        L25:
            int r7 = r7 + r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.crypto.SymmetricKeyBc.$$e(short, int, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        d = 0;
        c = 1;
        e = 6153881503212589299L;
    }

    public SymmetricKeyBc(EncryptionAlgorithm encryptionAlgorithm, byte[] bArr) {
        DataValidator.notNull(encryptionAlgorithm, "encryptionAlgorithm");
        this.encryptionAlgorithm = encryptionAlgorithm;
        this.keyParameter = new KeyParameter(bArr);
        DataValidator.between(bArr.length, encryptionAlgorithm.keySize(), MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, "key size");
        this.key = ArrayUtils.copy(bArr);
    }

    private static void a(String str, int i, Object[] objArr) throws Throwable {
        int i2 = $11 + 53;
        $10 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        q qVar = new q();
        char[] cArrA = q.a(e ^ (-8505602535158831873L), charArray, i);
        int i3 = 4;
        qVar.b = 4;
        while (true) {
            int i4 = qVar.b;
            if (i4 >= cArrA.length) {
                objArr[0] = new String(cArrA, i3, cArrA.length - 4);
                return;
            }
            $11 = ($10 + 107) % 128;
            int i5 = i4 - 4;
            qVar.e = i5;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(e)};
                Object objE = e.e(-783806121);
                if (objE == null) {
                    int iArgb = Color.argb(0, 0, 0, 0) + 1982;
                    int gidForName = 18 - Process.getGidForName("");
                    char c2 = (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                    byte b = (byte) (-1);
                    byte b2 = (byte) (b + 1);
                    String str$$e = $$e(b, b2, (byte) (b2 + 1));
                    Class cls = Long.TYPE;
                    objE = e.a(iArgb, gidForName, c2, 1999382606, false, str$$e, new Class[]{cls, cls, cls});
                }
                cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = e.e(-113631497);
                if (objE2 == null) {
                    byte b3 = (byte) (-1);
                    byte b4 = (byte) (b3 + 1);
                    objE2 = e.a(2079 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 20 - (ViewConfiguration.getTapTimeout() >> 16), (char) (56877 - TextUtils.lastIndexOf("", '0', 0)), 1600006126, false, $$e(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i3 = i3;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] b(int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 2082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.crypto.SymmetricKeyBc.b(int, int):java.lang.Object[]");
    }

    private byte[] doCipher(BufferedBlockCipher bufferedBlockCipher, byte[] bArr) throws InvalidCipherTextException {
        int i = c + 65;
        d = i % 128;
        if (i % 2 != 0) {
            byte[] bArr2 = new byte[bufferedBlockCipher.getOutputSize(bArr.length)];
            int iProcessBytes = bufferedBlockCipher.processBytes(bArr, 0, bArr.length, bArr2, 1);
            int i2 = -bufferedBlockCipher.doFinal(bArr2, iProcessBytes);
            return Arrays.copyOf(bArr2, (((~i2) & iProcessBytes) | ((~iProcessBytes) & i2)) + ((iProcessBytes & i2) << 1));
        }
        byte[] bArr3 = new byte[bufferedBlockCipher.getOutputSize(bArr.length)];
        int iProcessBytes2 = bufferedBlockCipher.processBytes(bArr, 0, bArr.length, bArr3, 0);
        int iDoFinal = bufferedBlockCipher.doFinal(bArr3, iProcessBytes2);
        return Arrays.copyOf(bArr3, (iProcessBytes2 ^ iDoFinal) + ((iProcessBytes2 & iDoFinal) << 1));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void f(int r5, int r6, int r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 3
            int r5 = 99 - r5
            int r7 = r7 * 3
            int r0 = 1 - r7
            byte[] r1 = com.assaabloy.seos.access.crypto.SymmetricKeyBc.$$a
            int r6 = r6 * 3
            int r6 = 4 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L18
            r3 = r7
            r4 = r2
            goto L2a
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r5
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L28
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L28:
            r3 = r1[r6]
        L2a:
            int r5 = r5 + r3
            int r6 = r6 + 1
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.crypto.SymmetricKeyBc.f(int, int, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{2, 1, -97, -52};
        $$b = 173;
    }

    static void init$1() {
        $$c = new byte[]{88, 57, -60, -3};
        $$d = 208;
    }

    private byte[] protectWithAesCs1(byte[] bArr) {
        byte[] bArrCopyOf;
        int i = c;
        int i2 = i ^ 119;
        int i3 = -(-((i & 119) << 1));
        d = ((i2 ^ i3) + ((i3 & i2) << 1)) % 128;
        int iBlockSize = this.encryptionAlgorithm.blockSize();
        if (bArr.length % iBlockSize != 0) {
            int i4 = d - (-2);
            c = ((i4 ^ (-1)) + (i4 << 1)) % 128;
            int length = (bArr.length - 1) / iBlockSize;
            int iIdentityHashCode = System.identityHashCode(this);
            int i5 = length * (-518);
            int i10 = (((((-518) ^ i5) | ((-518) & i5)) << 1) - (~(-((i5 & 517) | ((-518) & (~i5)))))) - 1;
            int i11 = ~iIdentityHashCode;
            int i12 = ~iIdentityHashCode;
            int i13 = i11 & (i12 | iIdentityHashCode);
            int i14 = ((~i13) & (-2)) | (i13 & 1);
            int i15 = i13 & (-2);
            int i16 = ~((i15 & i14) | (i14 ^ i15));
            int i17 = length & i16;
            int i18 = (i16 | length) & (~i17);
            int i19 = -(-(((i18 & i17) | (i18 ^ i17)) * 519));
            int i20 = (i10 & i19) + (i19 | i10);
            int i21 = ((~i12) & (-2)) | (i12 & 1);
            int i22 = (-2) & i12;
            int i23 = (i22 & i21) | (i21 ^ i22);
            int i24 = ~length;
            int i25 = (i23 & i24) | ((~i23) & length);
            int i26 = i23 & length;
            int i27 = (i26 & i25) | (i25 ^ i26);
            int i28 = (i24 & 1) | (length & (-2));
            int i29 = length & 1;
            int i30 = (i28 & i29) | (i28 ^ i29);
            int i31 = (i30 & iIdentityHashCode) | (i30 ^ iIdentityHashCode);
            int i32 = (i20 - (~(-(-((((i27 | (~i27)) & (~i27)) | ((i31 | (~i31)) & (~i31))) * (-519)))))) - 1;
            int i33 = (length & i12) | (i24 & iIdentityHashCode);
            int i34 = length & iIdentityHashCode;
            int i35 = ~((i34 & i33) | (i33 ^ i34));
            int i36 = i35 & 1;
            int i37 = (i35 | 1) & (~i36);
            bArrCopyOf = Arrays.copyOf(bArr, ((i32 - (~(((i37 & i36) | (i37 ^ i36)) * 519))) - 1) * iBlockSize);
            int i38 = d;
            c = ((((i38 ^ 71) | (i38 & 71)) << 1) - (((~i38) & 71) | (i38 & (-72)))) % 128;
        } else {
            bArrCopyOf = bArr;
        }
        byte[] bArrEncrypt = encrypt(bArrCopyOf, new byte[iBlockSize], false);
        int length2 = bArr.length % iBlockSize;
        if (length2 != 0) {
            int i39 = d;
            c = ((i39 ^ 95) + ((i39 & 95) << 1)) % 128;
            int length3 = bArr.length / iBlockSize;
            int i40 = -(-((length3 ^ (-1)) | length3));
            int i41 = (length3 & i40) + (length3 | i40);
            int length4 = bArrEncrypt.length;
            int i42 = -iBlockSize;
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i43 = (i42 * (-381)) - (~(-(-(length4 * 192))));
            int i44 = (i43 ^ (-1)) + (i43 << 1);
            int i45 = ~i42;
            int i46 = ~i42;
            int i47 = (i45 & (i46 | i42)) * (-191);
            int i48 = i44 ^ i47;
            int i49 = -(-((i47 & i44) << 1));
            int i50 = (i48 & i49) + (i49 | i48);
            int i51 = length4 & iIdentityHashCode2;
            int i52 = (~i51) & (length4 | iIdentityHashCode2);
            int i53 = ~((i51 & i52) | (i52 ^ i51));
            int i54 = i42 & i53;
            int i55 = (i42 | i53) & (~i54);
            int i56 = -(-(((i55 & i54) | (i55 ^ i54)) * 191));
            int i57 = i50 & i56;
            int i58 = (((i50 ^ i56) | i57) << 1) - ((i56 | i50) & (~i57));
            int i59 = i46 & length4;
            int i60 = (~i59) & (i46 | length4);
            int i61 = ~length4;
            int i62 = (i59 & i60) | (i60 ^ i59);
            int i63 = (i62 | (~i62)) & (~i62);
            int i64 = ~iIdentityHashCode2;
            int i65 = (i64 & i61) | ((~i64) & length4);
            int i66 = i64 & length4;
            int i67 = ~((i66 & i65) | (i65 ^ i66));
            int i68 = -(-(((i67 & i63) | ((~i67) & i63) | ((~i63) & i67)) * 191));
            int i69 = i58 & i68;
            int i70 = i68 | i58;
            int i71 = ((i69 | i70) << 1) - (i70 ^ i69);
            int i72 = i41 * iBlockSize;
            int i73 = i72 & length2;
            int i74 = length2 | i72;
            System.arraycopy(bArrEncrypt, i71, bArrEncrypt, (i73 ^ i74) + ((i73 & i74) << 1), iBlockSize);
            int i75 = c;
            d = ((((i75 | 32) << 1) - (i75 ^ 32)) - 1) % 128;
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArrEncrypt, bArr.length);
        c = (d + 1) % 128;
        return bArrCopyOf2;
    }

    private byte[] unprotectWithAesCs1(byte[] bArr) {
        int iBlockSize = this.encryptionAlgorithm.blockSize();
        NISTCTSBlockCipher nISTCTSBlockCipher = new NISTCTSBlockCipher(1, createBlockCipher(this.encryptionAlgorithm));
        nISTCTSBlockCipher.init(false, new ParametersWithIV(this.keyParameter, new byte[iBlockSize]));
        byte[] bArr2 = new byte[bArr.length];
        try {
            nISTCTSBlockCipher.doFinal(bArr2, nISTCTSBlockCipher.processBytes(bArr, 0, bArr.length, bArr2, 0));
            int i = d + 125;
            c = i % 128;
            if (i % 2 != 0) {
                return bArr2;
            }
            throw null;
        } catch (InvalidCipherTextException e2) {
            throw new SeosException("Data encryption failed", e2);
        }
    }

    private void verifyKeyCanDoCryptography() {
        int i = d;
        c = ((i & 43) + (i | 43)) % 128;
        byte[] bArr = this.key;
        if (bArr != null) {
            c = ((i & 81) + (i | 81)) % 128;
            if (bArr.length != this.encryptionAlgorithm.keySize()) {
                throw new IllegalStateException("Key is not of expected length");
            }
        }
        int i2 = d;
        int i3 = ((i2 ^ 93) | (i2 & 93)) << 1;
        int i4 = -(((~i2) & 93) | (i2 & (-94)));
        c = (((i3 | i4) << 1) - (i4 ^ i3)) % 128;
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public EncryptionAlgorithm algorithm() {
        int i = c;
        int i2 = i ^ 107;
        int i3 = (i & 107) << 1;
        int i4 = ((i2 & i3) + (i3 | i2)) % 128;
        d = i4;
        EncryptionAlgorithm encryptionAlgorithm = this.encryptionAlgorithm;
        c = (((i4 ^ 82) + ((i4 & 82) << 1)) - 1) % 128;
        return encryptionAlgorithm;
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public byte[] cmac(byte[] bArr) {
        int i = c;
        d = (((i | 51) << 1) - (i ^ 51)) % 128;
        verifyKeyCanDoCryptography();
        byte[] bArrCmac = cmac(createBlockCipher(this.encryptionAlgorithm), bArr);
        int i2 = d;
        int i3 = i2 & 67;
        int i4 = ((i2 ^ 67) | i3) << 1;
        int i5 = -((i2 | 67) & (~i3));
        int i10 = ((i4 | i5) << 1) - (i5 ^ i4);
        c = i10 % 128;
        if (i10 % 2 != 0) {
            return bArrCmac;
        }
        throw null;
    }

    protected BlockCipher createBlockCipher(EncryptionAlgorithm encryptionAlgorithm) {
        int i = c;
        int i2 = i & 35;
        int i3 = ((i ^ 35) | i2) << 1;
        int i4 = -((i | 35) & (~i2));
        d = ((i3 & i4) + (i4 | i3)) % 128;
        int i5 = AnonymousClass1.$SwitchMap$com$assaabloy$seos$access$crypto$EncryptionAlgorithm[encryptionAlgorithm.ordinal()];
        if (i5 == 1) {
            AESEngine aESEngine = new AESEngine();
            int i10 = d;
            int i11 = i10 & 81;
            int i12 = (i10 ^ 81) | i11;
            c = (((i11 | i12) << 1) - (i12 ^ i11)) % 128;
            return aESEngine;
        }
        if (i5 != 2) {
            throw new SeosException("Encryption algorithm not supported: ".concat(String.valueOf(encryptionAlgorithm)));
        }
        DESedeEngine dESedeEngine = new DESedeEngine();
        int i13 = c;
        int i14 = (i13 ^ 91) + ((i13 & 91) << 1);
        d = i14 % 128;
        if (i14 % 2 != 0) {
            int i15 = 26 / 0;
        }
        return dESedeEngine;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0125, code lost:
    
        r12 = new org.bouncycastle.crypto.BufferedBlockCipher(new org.bouncycastle.crypto.modes.CBCBlockCipher(createBlockCipher(r11)));
        r10 = com.assaabloy.seos.access.crypto.SymmetricKeyBc.c;
        r11 = r10 | 109;
        r0 = r11 << 1;
        r10 = -((~(r10 & 109)) & r11);
        com.assaabloy.seos.access.crypto.SymmetricKeyBc.d = (((r0 | r10) << 1) - (r10 ^ r0)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0148, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0100, code lost:
    
        if (r12 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0103, code lost:
    
        if (r12 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0105, code lost:
    
        r12 = new org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher(new org.bouncycastle.crypto.modes.CBCBlockCipher(createBlockCipher(r11)), new org.bouncycastle.crypto.paddings.ISO7816d4Padding());
        r10 = com.assaabloy.seos.access.crypto.SymmetricKeyBc.d;
        r11 = r10 & 13;
        com.assaabloy.seos.access.crypto.SymmetricKeyBc.c = (r11 + ((r10 ^ 13) | r11)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0124, code lost:
    
        return r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected BufferedBlockCipher createCipher(EncryptionAlgorithm encryptionAlgorithm, boolean z) {
        int iMyPid = Process.myPid();
        int i = ~iMyPid;
        int i2 = ~i;
        int i3 = (2102601305 & i2) | (i & (-2102601306));
        int i4 = 2102601305 & i;
        int i5 = ~((i3 & i4) | (i3 ^ i4));
        int i10 = ((~i5) & 1842901924) | (i5 & (-1842901925));
        int i11 = i5 & 1842901924;
        int i12 = -(-(((i11 & i10) | (i10 ^ i11)) * (-602)));
        int i13 = (-457104096) & i12;
        int i14 = (i12 ^ (-457104096)) | i13;
        int i15 = ((i13 | i14) << 1) - (i14 ^ i13);
        int i16 = (iMyPid & 2102601305) | (2102601305 ^ iMyPid);
        int i17 = (i16 | (~i16)) & (~i16);
        int i18 = 8933796 ^ i17;
        int i19 = i17 & 8933796;
        int i20 = (i19 & i18) | (i18 ^ i19);
        int i21 = (i2 & (-2102601306)) | (2102601305 & i) | (i & (-2102601306));
        int i22 = (i21 & (-1842901925)) | ((~i21) & 1842901924);
        int i23 = i21 & 1842901924;
        int i24 = ~((i23 & i22) | (i22 ^ i23));
        int i25 = ((i20 & i24) | (i20 ^ i24)) * (-301);
        int i26 = i15 ^ i25;
        int i27 = (((i25 & i15) | i26) << 1) - i26;
        int i28 = (~((i & 1842901924) | (i ^ 1842901924))) * 301;
        int i29 = (i27 ^ i28) + ((i27 & i28) << 1);
        int iIdentityHashCode = System.identityHashCode(this);
        int i30 = (-43129067) & iIdentityHashCode;
        int i31 = ((-43129067) | iIdentityHashCode) & (~i30);
        int i32 = ~iIdentityHashCode;
        int i33 = ~((i31 & i30) | (i31 ^ i30));
        int i34 = (~iIdentityHashCode) & (i32 | iIdentityHashCode);
        int i35 = i34 & 1117658602;
        int i36 = ((i34 | 1117658602) & (~i35)) | i35;
        int i37 = i36 & 1068759787;
        int i38 = (i36 | 1068759787) & (~i37);
        int i39 = ~((i38 & i37) | (i38 ^ i37));
        int i40 = i33 & i39;
        int i41 = (i33 | i39) & (~i40);
        int i42 = ((i41 & i40) | (i41 ^ i40)) * (-318);
        int i43 = (-478502893) & i42;
        int i44 = (((i42 | (-478502893)) & (~i43)) - (~(-(-(i43 << 1))))) - 1;
        int i45 = 1117658602 & iIdentityHashCode;
        int i46 = (1117658602 | iIdentityHashCode) & (~i45);
        int i47 = ~((i45 & i46) | (i46 ^ i45));
        int i48 = 1025630721 ^ i47;
        int i49 = i47 & 1025630721;
        int i50 = -(-(((i49 & i48) | (i48 ^ i49)) * (-318)));
        int i51 = ((~i50) & i44) | ((~i44) & i50);
        int i52 = (i44 & i50) << 1;
        int i53 = ((i51 | i52) << 1) - (i52 ^ i51);
        int i54 = ~(iIdentityHashCode | (-1117658603));
        int i55 = -(-(((i54 & (-1068759788)) | ((-1068759788) ^ i54)) * 318));
        int i56 = i53 | i55;
        if (i29 <= (i56 << 1) - ((~(i55 & i53)) & i56)) {
            int i57 = 53 / 0;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.bouncycastle.crypto.InvalidCipherTextException */
    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public byte[] decrypt(byte[] bArr, byte[] bArr2, boolean z) throws InvalidCipherTextException {
        verifyKeyCanDoCryptography();
        try {
            ParametersWithIV parametersWithIV = new ParametersWithIV(this.keyParameter, bArr2);
            BufferedBlockCipher bufferedBlockCipherCreateCipher = createCipher(this.encryptionAlgorithm, z);
            bufferedBlockCipherCreateCipher.init(false, parametersWithIV);
            byte[] bArrDoCipher = doCipher(bufferedBlockCipherCreateCipher, bArr);
            int i = c;
            d = ((i ^ 43) + ((i & 43) << 1)) % 128;
            return bArrDoCipher;
        } catch (Exception e2) {
            throw new SeosException("Data decryption failed", e2);
        }
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public SymmetricKey deriveNIST_800_108(byte[] bArr, int i, byte[] bArr2) throws IOException {
        byte[] bArr3;
        byte b;
        int i2;
        int i3;
        int iMin;
        int i4 = d;
        int i5 = i4 & 17;
        int i10 = 1;
        int i11 = ((i4 ^ 17) | i5) << 1;
        int i12 = -((i4 | 17) & (~i5));
        int i13 = (i11 & i12) + (i12 | i11);
        c = i13 % 128;
        int i14 = 16;
        if (i13 % 2 == 0) {
            verifyKeyCanDoCryptography();
            bArr3 = new byte[55];
            b = (byte) i;
            i2 = 1;
        } else {
            verifyKeyCanDoCryptography();
            bArr3 = new byte[16];
            b = (byte) i;
            i2 = 0;
        }
        int i15 = 0;
        while (i15 < i14) {
            FluentOutputStream fluentOutputStreamWrite = new FluentOutputStream().write(bArr);
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int i16 = b * 565;
            int i17 = (-563) ^ i16;
            int i18 = (i16 & (-563)) << i10;
            int i19 = ((i17 | i18) << i10) - (i18 ^ i17);
            int i20 = ~b;
            int i21 = ~startUptimeMillis;
            int i22 = i20 & i21;
            int i23 = ~(i22 | ((~i22) & (i20 | i21)));
            int i24 = ((-2) & (~i23)) | (i23 & 1);
            int i25 = (-2) & i23;
            int i26 = (i24 ^ i25) | (i25 & i24);
            int i27 = (i20 & startUptimeMillis) | (b & i21);
            int i28 = b & startUptimeMillis;
            int i29 = ~((i27 ^ i28) | (i27 & i28));
            int i30 = i26 ^ i29;
            int i31 = i29 & i26;
            int i32 = -(-(((i31 & i30) | (i30 ^ i31)) * (-564)));
            int i33 = i19 & i32;
            int i34 = (i32 | i19) & (~i33);
            int i35 = -(-(i33 << 1));
            int i36 = (i34 & i35) + (i34 | i35);
            int i37 = ((-2) ^ b) | ((-2) & b);
            int i38 = (i37 & i21) | ((~i37) & startUptimeMillis);
            int i39 = i37 & startUptimeMillis;
            int i40 = -(-((~((i39 & i38) | (i38 ^ i39))) * 1128));
            int i41 = i36 & i40;
            int i42 = (((i36 ^ i40) | i41) << i10) - ((i40 | i36) & (~i41));
            int i43 = (startUptimeMillis | i21) & (~startUptimeMillis);
            int i44 = (-2) & i43;
            int i45 = ((-2) | i43) & (~i44);
            int i46 = ~((i45 & i44) | (i45 ^ i44));
            int i47 = b & 1;
            int i48 = (~i47) & (b | 1);
            int i49 = ~((i47 & i48) | (i48 ^ i47));
            int i50 = i46 ^ i49;
            int i51 = i46 & i49;
            int i52 = ((i51 & i50) | (i50 ^ i51)) * 564;
            int i53 = i42 & i52;
            byte b2 = (byte) (i53 + ((i52 ^ i42) | i53));
            byte[] bArrCmac = cmac(createBlockCipher(EncryptionAlgorithm.AES_128), fluentOutputStreamWrite.write(b).write(bArr2).toByteArray());
            if (bArrCmac.length >= i14) {
                int i54 = c;
                int i55 = (i54 ^ 124) + ((i54 & 124) << i10);
                d = ((i55 ^ (-1)) + (i55 << i10)) % 128;
                iMin = i14;
                i3 = iMin;
            } else {
                int length = bArrCmac.length;
                int i56 = -i15;
                int iIdentityHashCode = System.identityHashCode(this);
                int i57 = i56 * (-381);
                int i58 = (i57 & 3072) + (i57 | 3072);
                int i59 = ~i56;
                i3 = i14;
                int i60 = i59 * (-191);
                int i61 = ((i58 | i60) << 1) - ((i60 & (~i58)) | ((~i60) & i58));
                int i62 = ~iIdentityHashCode;
                int i63 = (i62 & 16) | (iIdentityHashCode & (-17));
                int i64 = iIdentityHashCode & 16;
                int i65 = (i63 ^ i64) | (i63 & i64);
                int i66 = (~i65) & ((~i65) | i65);
                int i67 = ((~i66) & i56) | (i66 & i59);
                int i68 = i66 & i56;
                int i69 = ((i68 & i67) | (i67 ^ i68)) * 191;
                int i70 = ((i61 ^ i69) | (i61 & i69)) << 1;
                int i71 = -((i69 & (~i61)) | ((~i69) & i61));
                int i72 = (i70 & i71) + (i71 | i70);
                int i73 = (i59 & (-17)) | ((~i59) & 16);
                int i74 = i59 & 16;
                int i75 = (i73 & i74) | (i73 ^ i74);
                int i76 = (i75 | (~i75)) & (~i75);
                int i77 = (i62 | iIdentityHashCode) & (~iIdentityHashCode);
                int i78 = i77 & 16;
                int i79 = (i77 | 16) & (~i78);
                int i80 = (i79 & i78) | (i79 ^ i78);
                int i81 = (i80 | (~i80)) & (~i80);
                int i82 = i76 & i81;
                int i83 = (i76 | i81) & (~i82);
                int i84 = -(-(((i83 & i82) | (i83 ^ i82)) * 191));
                int i85 = i72 & i84;
                iMin = Math.min(length, (i85 - (~(-(-((i84 ^ i72) | i85))))) - 1);
                int i86 = c;
                int i87 = (i86 | 115) << 1;
                int i88 = -(((~i86) & 115) | (i86 & (-116)));
                d = ((i87 & i88) + (i88 | i87)) % 128;
            }
            System.arraycopy(bArrCmac, 0, bArr3, i2, iMin);
            int length2 = bArrCmac.length;
            i15 = ((i15 | length2) << 1) - (length2 ^ i15);
            int i89 = ((~iMin) & i2) | ((~i2) & iMin);
            int i90 = -(-((iMin & i2) << 1));
            i2 = (i89 & i90) + (i89 | i90);
            int i91 = c;
            int i92 = i91 & 27;
            int i93 = ((i91 ^ 27) | i92) << 1;
            int i94 = -((i91 | 27) & (~i92));
            d = ((i93 ^ i94) + ((i94 & i93) << 1)) % 128;
            b = b2;
            i14 = i3;
            i10 = i10;
        }
        SymmetricKeyBc symmetricKeyBc = new SymmetricKeyBc(this.encryptionAlgorithm, bArr3);
        int i95 = c;
        int i96 = ((i95 & (-4)) | ((~i95) & 3)) + ((i95 & 3) << 1);
        d = i96 % 128;
        if (i96 % 2 == 0) {
            return symmetricKeyBc;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public void destroy() {
        int i = d;
        c = ((i ^ 69) + ((i & 69) << 1)) % 128;
        byte[] bArr = this.key;
        if (bArr != null) {
            int i2 = i ^ 107;
            int i3 = ((i & 107) | i2) << 1;
            int i4 = -i2;
            int i5 = ((i3 | i4) << 1) - (i3 ^ i4);
            c = i5 % 128;
            int i10 = i5 % 2;
            Arrays.fill(bArr, (byte) 0);
        }
        int i11 = d;
        int i12 = i11 & 5;
        c = ((i12 - (~((i11 ^ 5) | i12))) - 1) % 128;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.bouncycastle.crypto.InvalidCipherTextException */
    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public byte[] encrypt(byte[] bArr, byte[] bArr2, boolean z) {
        verifyKeyCanDoCryptography();
        try {
            ParametersWithIV parametersWithIV = new ParametersWithIV(this.keyParameter, bArr2);
            BufferedBlockCipher bufferedBlockCipherCreateCipher = createCipher(this.encryptionAlgorithm, z);
            bufferedBlockCipherCreateCipher.init(true, parametersWithIV);
            byte[] bArrDoCipher = doCipher(bufferedBlockCipherCreateCipher, bArr);
            c = (d + 31) % 128;
            return bArrDoCipher;
        } catch (InvalidCipherTextException e2) {
            throw new SeosException("Data encryption failed", e2);
        }
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public byte[] getBytes() {
        int i = c;
        d = (i + 7) % 128;
        byte[] bArr = this.key;
        if (bArr == null) {
            throw new IllegalStateException("Key data not available");
        }
        int i2 = i ^ 121;
        int i3 = (i & 121) << 1;
        d = (((i2 | i3) << 1) - (i3 ^ i2)) % 128;
        byte[] bArrCopy = ArrayUtils.copy(bArr);
        int i4 = d;
        int i5 = i4 | 105;
        int i10 = i5 << 1;
        int i11 = -((~(i4 & 105)) & i5);
        int i12 = (i10 & i11) + (i11 | i10);
        c = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 25 / 0;
        }
        return bArrCopy;
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public byte[] protect(List<SymmetricKey> list) throws IOException {
        verifyKeyCanDoCryptography();
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        Iterator<SymmetricKey> it = list.iterator();
        int i = d;
        c = ((i & 45) + (i | 45)) % 128;
        while (it.hasNext()) {
            int i2 = d;
            c = (((i2 ^ 13) - (~(-(-((i2 & 13) << 1))))) - 1) % 128;
            fluentOutputStream.write(protectWithAesCs1(it.next().getBytes()));
            c = (d + 7) % 128;
        }
        byte[] byteArray = fluentOutputStream.toByteArray();
        int i3 = c;
        int i4 = ((i3 ^ 53) | (i3 & 53)) << 1;
        int i5 = -(((~i3) & 53) | (i3 & (-54)));
        int i10 = (i4 ^ i5) + ((i5 & i4) << 1);
        d = i10 % 128;
        if (i10 % 2 == 0) {
            return byteArray;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public List<SymmetricKey> unprotect(byte[] bArr, SymmetricKeyWrapProvider symmetricKeyWrapProvider) {
        int i = d;
        c = (((i & (-78)) | ((~i) & 77)) + ((i & 77) << 1)) % 128;
        verifyKeyCanDoCryptography();
        int iKeySize = this.encryptionAlgorithm.keySize();
        if (bArr.length % iKeySize != 0) {
            StringBuilder sb = new StringBuilder("data length: ");
            sb.append(bArr.length);
            sb.append(" is not a multiple of keySize ");
            sb.append(iKeySize);
            throw new IllegalStateException(sb.toString());
        }
        ArrayList arrayList = new ArrayList();
        int i2 = d;
        int i3 = i2 & 95;
        int i4 = ((i2 ^ 95) | i3) << 1;
        int i5 = -((i2 | 95) & (~i3));
        c = ((i4 ^ i5) + ((i5 & i4) << 1)) % 128;
        int i10 = 0;
        while (i10 < bArr.length) {
            int i11 = c;
            int i12 = (i11 & (-50)) | ((~i11) & 49);
            int i13 = (i11 & 49) << 1;
            d = ((i12 & i13) + (i13 | i12)) % 128;
            int iIdentityHashCode = System.identityHashCode(this);
            int i14 = iKeySize * (-1939);
            int i15 = i10 * 971;
            int i16 = (i14 & i15) + (i14 | i15);
            int i17 = ~i10;
            int i18 = ~((i17 ^ iKeySize) | (i17 & iKeySize));
            int i19 = ~iIdentityHashCode;
            int i20 = ~((i19 & i10) | (i19 ^ i10));
            int i21 = ((i18 & i20) | (i18 ^ i20)) * (-970);
            int i22 = ((~i21) & i16) | ((~i16) & i21);
            int i23 = (i21 & i16) << 1;
            int i24 = (i22 & i23) + (i23 | i22);
            int i25 = ~iKeySize;
            int i26 = (~iKeySize) | iKeySize;
            int i27 = i25 & i26;
            int i28 = i27 & i10;
            int i29 = (i27 | i10) & (~i28);
            int i30 = -(-((~((i29 & i28) | (i29 ^ i28))) * 1940));
            int i31 = (i24 | i30) << 1;
            int i32 = -((i30 & (~i24)) | ((~i30) & i24));
            int i33 = (i31 & i32) + (i32 | i31);
            int i34 = (~iKeySize) & i26;
            int i35 = ~((i17 & i34) | ((~i17) & i34) | ((~i34) & i17));
            int i36 = ~(((iIdentityHashCode | (~iIdentityHashCode)) & (~iIdentityHashCode)) | i10);
            int i37 = -(-(((i36 & i35) | (i35 ^ i36)) * 970));
            arrayList.add(symmetricKeyWrapProvider.wrap(this.encryptionAlgorithm, unprotectWithAesCs1(Arrays.copyOfRange(bArr, i10, (((~i37) & i33) | ((~i33) & i37)) + ((i37 & i33) << 1)))));
            int i38 = -(-iKeySize);
            int i39 = i10 & i38;
            i10 = ((((i10 ^ i38) | i39) << 1) - (~(-((i10 | i38) & (~i39))))) - 1;
            int i40 = c;
            int i41 = ((i40 | 104) << 1) - (i40 ^ 104);
            d = ((i41 ^ (-1)) + (i41 << 1)) % 128;
        }
        int i42 = d;
        int i43 = (i42 ^ 38) + ((i42 & 38) << 1);
        int i44 = (i43 ^ (-1)) + (i43 << 1);
        c = i44 % 128;
        if (i44 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    public byte[] unprotectRaw(byte[] bArr) {
        c = (d + 39) % 128;
        byte[] bArrUnprotectWithAesCs1 = unprotectWithAesCs1(bArr);
        int i = c;
        int i2 = i & 65;
        int i3 = ((i ^ 65) | i2) << 1;
        int i4 = -((i | 65) & (~i2));
        d = ((i3 & i4) + (i4 | i3)) % 128;
        return bArrUnprotectWithAesCs1;
    }

    private byte[] cmac(BlockCipher blockCipher, byte[] bArr) {
        CMac cMac = new CMac(blockCipher);
        cMac.init(this.keyParameter);
        byte[] bArr2 = new byte[cMac.getMacSize()];
        cMac.update(bArr, 0, bArr.length);
        cMac.doFinal(bArr2, 0);
        int i = d;
        c = (((i | 103) << 1) - (i ^ 103)) % 128;
        return bArr2;
    }

    public SymmetricKeyBc(EncryptionAlgorithm encryptionAlgorithm, CipherParameters cipherParameters) {
        this.encryptionAlgorithm = encryptionAlgorithm;
        this.keyParameter = cipherParameters;
        this.key = null;
    }
}
