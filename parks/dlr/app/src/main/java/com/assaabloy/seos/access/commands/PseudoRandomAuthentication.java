package com.assaabloy.seos.access.commands;

import android.graphics.Color;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.SymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.b.a;
import com.assaabloy.seos.access.internal.b.c;
import com.assaabloy.seos.access.internal.b.e;
import com.assaabloy.seos.access.internal.b.g;
import com.assaabloy.seos.access.internal.b.n;
import com.assaabloy.seos.access.internal.b.o;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.e.b.j;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class PseudoRandomAuthentication implements Command<o> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int c;
    private static int d;
    private static long e;
    private final SymmetricKeyPair authenticationKeys;
    private final short counter;
    private byte[] keyIcc;
    private byte[] keyIfd;
    private byte[] randomIcc;
    private byte[] randomIfd;
    private final SelectionResult selectionResult;
    private final SymmetricAuthenticationKeyset symmetricAuthenticationKeyset;

    private static String $$e(byte b, byte b2, short s) {
        int i = (b2 * 57) + 65;
        int i2 = b * 4;
        byte[] bArr = $$c;
        int i3 = 4 - (s * 3);
        byte[] bArr2 = new byte[i2 + 1];
        int i4 = -1;
        if (bArr == null) {
            i += i3;
            i3++;
            bArr = bArr;
            i4 = -1;
        }
        while (true) {
            int i5 = i4 + 1;
            bArr2[i5] = (byte) i;
            if (i5 == i2) {
                return new String(bArr2, 0);
            }
            i += bArr[i3];
            i3++;
            bArr = bArr;
            i4 = i5;
        }
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        d = 0;
        c = 1;
        e = 113287379289392940L;
    }

    PseudoRandomAuthentication(SymmetricAuthenticationKeyset symmetricAuthenticationKeyset, int i, SelectionResult selectionResult, boolean z) throws IOException {
        this.symmetricAuthenticationKeyset = symmetricAuthenticationKeyset;
        short s = (short) i;
        this.counter = s;
        this.selectionResult = selectionResult;
        SymmetricKeyPair symmetricKeyPairAuthenticationKeys = symmetricAuthenticationKeyset.authenticationKeys(selectionResult);
        this.authenticationKeys = symmetricKeyPairAuthenticationKeys;
        this.keyIfd = e.d(z);
        this.randomIfd = e.b(z);
        g.e eVarA = g.a(symmetricKeyPairAuthenticationKeys, s);
        this.keyIcc = ArrayUtils.copy(eVarA.b);
        this.randomIcc = ArrayUtils.copy(eVarA.c);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x018a  */
    /* JADX WARN: Code duplicated, block: B:42:0x018b  */
    private static void a(String str, int i, Object[] objArr) throws Throwable {
        long j;
        Throwable cause;
        int i2;
        char[] charArray = str != null ? str.toCharArray() : str;
        j jVar = new j();
        jVar.c = i;
        int length = charArray.length;
        long[] jArr = new long[length];
        int i3 = 0;
        jVar.d = 0;
        while (true) {
            int i4 = jVar.d;
            j = 0;
            if (i4 >= charArray.length) {
                break;
            }
            $11 = ($10 + 39) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(charArray[i4]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    byte b = (byte) 0;
                    byte b2 = (byte) (b + 1);
                    i2 = -1500649909;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.makeMeasureSpec(0, 0) + 1236, 19 - Color.blue(0), (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), 699471353, false, $$e(b, b2, (byte) (b2 - 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i2 = -1500649909;
                }
                jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (e ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (ViewConfiguration.getFadingEdgeLength() >> 16), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 19, (char) (KeyEvent.getDeadChar(0, 0) + 8784), 15327058, false, $$e(b3, b4, b4), new Class[]{Object.class, Object.class});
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
        $10 = ($11 + 125) % 128;
        while (true) {
            int i5 = jVar.d;
            if (i5 >= charArray.length) {
                objArr[i3] = new String(cArr);
                return;
            }
            int i10 = $10 + 53;
            $11 = i10 % 128;
            if (i10 % 2 == 0) {
                cArr[i5] = (char) jArr[i5];
                Object[] objArr4 = new Object[2];
                objArr4[1] = jVar;
                objArr4[i3] = jVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE3 == null) {
                    byte b5 = (byte) i3;
                    byte b10 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(View.getDefaultSize(i3, i3) + 976, View.resolveSize(i3, i3) + 19, (char) (8784 - View.MeasureSpec.getMode(i3)), 15327058, false, $$e(b5, b10, b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                throw null;
            }
            cArr[i5] = (char) jArr[i5];
            Object[] objArr5 = new Object[2];
            objArr5[1] = jVar;
            objArr5[i3] = jVar;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE4 == null) {
                int i11 = 977 - (SystemClock.elapsedRealtimeNanos() > j ? 1 : (SystemClock.elapsedRealtimeNanos() == j ? 0 : -1));
                int mode = View.MeasureSpec.getMode(i3) + 19;
                char cAlpha = (char) (Color.alpha(i3) + 8784);
                byte b11 = (byte) i3;
                byte b12 = b11;
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i11, mode, cAlpha, 15327058, false, $$e(b11, b12, b12), new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            i3 = i3;
            j = 0;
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
    public static java.lang.Object[] b(int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 2225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.PseudoRandomAuthentication.b(int, int):java.lang.Object[]");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void f(byte r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.assaabloy.seos.access.commands.PseudoRandomAuthentication.$$a
            int r6 = r6 * 3
            int r6 = r6 + 4
            int r8 = r8 * 3
            int r8 = r8 + 1
            int r7 = r7 * 3
            int r7 = r7 + 99
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r8
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            r3 = r0[r6]
        L28:
            int r7 = r7 + r3
            int r6 = r6 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.PseudoRandomAuthentication.f(byte, byte, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{78, -25, 50, -74};
        $$b = 123;
    }

    static void init$1() {
        $$c = new byte[]{26, -22, -76, SeosApduFactory.INS_FS_OPS};
        $$d = 225;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        d = (c + 109) % 128;
        ApduCommand apduCommandMutualAuthenticationCommand = SeosApduFactory.mutualAuthenticationCommand(this.symmetricAuthenticationKeyset.keyReference(), e.d(this.authenticationKeys, this.randomIfd, this.randomIcc, this.keyIfd).d());
        c = (d + 13) % 128;
        return apduCommandMutualAuthenticationCommand;
    }

    byte[] getKeyIcc() {
        byte[] bArrCopy;
        int i = d + 89;
        c = i % 128;
        int i2 = i % 2;
        byte[] bArr = this.keyIcc;
        if (i2 == 0) {
            bArrCopy = ArrayUtils.copy(bArr);
            int i3 = 83 / 0;
        } else {
            bArrCopy = ArrayUtils.copy(bArr);
        }
        int i4 = d + 99;
        c = i4 % 128;
        if (i4 % 2 != 0) {
            return bArrCopy;
        }
        throw null;
    }

    byte[] getRandomIcc() {
        d = (c + 57) % 128;
        byte[] bArrCopy = ArrayUtils.copy(this.randomIcc);
        int i = d + 85;
        c = i % 128;
        if (i % 2 != 0) {
            return bArrCopy;
        }
        throw null;
    }

    public void initIfdRandomsFromApduCommand(ApduCommand apduCommand) {
        d = (c + 87) % 128;
        byte[] bArrD = a.c(apduCommand.getData()).d(a.b);
        byte[] bArrDecrypt = this.authenticationKeys.encryptionKey().decrypt(Arrays.copyOf(bArrD, bArrD.length - 8), new byte[this.authenticationKeys.encryptionAlgorithm().blockSize()], false);
        this.randomIfd = Arrays.copyOfRange(bArrDecrypt, 0, 8);
        this.keyIfd = Arrays.copyOfRange(bArrDecrypt, 16, 32);
        int i = c + 113;
        d = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public /* bridge */ /* synthetic */ o parseResponse(byte[] bArr) {
        int i = d + 55;
        c = i % 128;
        if (i % 2 == 0) {
            parseResponse(bArr);
            throw null;
        }
        o response = parseResponse(bArr);
        d = (c + 97) % 128;
        return response;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        int i = d + 17;
        c = i % 128;
        if (i % 2 != 0) {
            return false;
        }
        throw null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.assaabloy.seos.access.commands.Command
    public o parseResponse(byte[] bArr) {
        int i = (d + 55) % 128;
        c = i;
        if (bArr != null) {
            d = (i + 115) % 128;
            e.a(bArr, this.authenticationKeys, this.counter, this.randomIfd);
        }
        return n.c(this.selectionResult.encryptionAlgorithm(), this.selectionResult.hashAlgorithm(), new c(this.randomIfd, this.randomIcc, this.keyIfd, this.keyIcc));
    }
}
