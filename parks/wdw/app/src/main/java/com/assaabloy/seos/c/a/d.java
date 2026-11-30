package com.assaabloy.seos.c.a;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.crypto.KeyDerivationResult;
import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.domain.AuthenticationKeysetFlags;
import com.assaabloy.seos.access.internal.b.o;
import com.assaabloy.seos.access.util.SeosException;
import com.assaabloy.seos.c.j.r;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Random;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.digests.SHA256Digest;

/* JADX INFO: loaded from: classes13.dex */
public final class d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static byte[] b;
    private static int c;
    private static final byte[] d;
    private static int e;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private static short[] j;

    /* JADX INFO: renamed from: com.assaabloy.seos.c.a.d$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] a;
        private static int b = 1;
        private static int c;
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[HashAlgorithm.values().length];
            a = iArr;
            try {
                iArr[HashAlgorithm.SHA_1.ordinal()] = 1;
                b = (c + 19) % 128;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[HashAlgorithm.SHA_256.ordinal()] = 2;
                int i = b;
                int i2 = i & 11;
                int i3 = (i ^ 11) | i2;
                c = (((i2 | i3) << 1) - (i3 ^ i2)) % 128;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[AuthenticationKeysetFlags.KekMode.values().length];
            d = iArr2;
            try {
                iArr2[AuthenticationKeysetFlags.KekMode.STATIC.ordinal()] = 1;
                b = (c + 47) % 128;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[AuthenticationKeysetFlags.KekMode.DYNAMIC.ordinal()] = 2;
                int i4 = b;
                int i5 = i4 | 69;
                c = (((i5 << 1) - (~(-((~(i4 & 69)) & i5)))) - 1) % 128;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, byte r6, int r7) {
        /*
            int r7 = r7 * 4
            int r0 = r7 + 1
            byte[] r1 = com.assaabloy.seos.c.a.d.$$a
            int r5 = 101 - r5
            int r6 = r6 * 2
            int r6 = 4 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r3 = r6
            r4 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r5
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L22:
            r3 = r1[r6]
        L24:
            int r6 = r6 + 1
            int r5 = r5 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.a.d.$$c(byte, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        f = 1;
        h = 0;
        g = 1;
        c();
        d = new byte[]{0, 0, 0};
        i = (f + 21) % 128;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static KeyDerivationResult a(com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.d.d dVar, EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm, a aVar2) throws Throwable {
        int i2;
        r rVarA;
        r rVarA2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (((AuthenticationKeysetFlags) dVar.getKeyFlags()).kekMode() == AuthenticationKeysetFlags.KekMode.DYNAMIC) {
            g = (h + 59) % 128;
            i2 = 4;
        } else {
            i2 = 2;
        }
        byte b2 = 1;
        while (byteArrayOutputStream.size() < (i2 << 4)) {
            h = (g + 105) % 128;
            byte b3 = b2;
            byte[] bArr = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().freeMemory(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().freeMemory(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myUid(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myUid(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().freeMemory(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), d}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), Byte.valueOf(b2)}, -1064462206, 1064462206, Process.myUid(), new Random().nextInt(1137216557), (int) SystemClock.uptimeMillis()), (byte[]) a.a((int) Runtime.getRuntime().totalMemory(), (int) Runtime.getRuntime().maxMemory(), 491707336, Thread.currentThread().getPriority(), Thread.currentThread().getPriority(), new Object[]{aVar2}, -491707333), 8}, -202735175, 202735178, (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.uptimeMillis(), (int) Process.getStartElapsedRealtime()), (byte[]) a.a(new Random().nextInt(776228227), (int) Process.getStartElapsedRealtime(), 841960280, new Random().nextInt(), (int) Runtime.getRuntime().freeMemory(), new Object[]{aVar2}, -841960278), 8}, -202735175, 202735178, (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.uptimeMillis(), (int) Process.getStartElapsedRealtime()), Byte.valueOf(encryptionAlgorithm.algorithmId())}, -1064462206, 1064462206, Process.myUid(), new Random().nextInt(1137216557), (int) SystemClock.uptimeMillis()), Byte.valueOf(encryptionAlgorithm.algorithmId())}, -1064462206, 1064462206, Process.myUid(), new Random().nextInt(1137216557), (int) SystemClock.uptimeMillis()), (byte[]) a.a((int) Thread.currentThread().getId(), (int) SystemClock.uptimeMillis(), 510797391, Thread.currentThread().getPriority(), (int) Process.getElapsedCpuTime(), new Object[]{aVar2}, -510797391)}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), (byte[]) a.a(new Random().nextInt(), (int) Process.getStartElapsedRealtime(), -150833945, (int) SystemClock.elapsedRealtime(), Thread.currentThread().getPriority(), new Object[]{aVar2}, 150833946)}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
            Digest digestE = e(hashAlgorithm);
            digestE.update(bArr, 0, bArr.length);
            int digestSize = digestE.getDigestSize();
            byte[] bArr2 = new byte[digestSize];
            digestE.doFinal(bArr2, 0);
            byteArrayOutputStream.write(bArr2, 0, digestSize);
            b2 = (byte) (b3 + 1);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        SymmetricKey symmetricKeyE = aVar.e(encryptionAlgorithm, Arrays.copyOfRange(byteArray, 0, 16));
        SymmetricKey symmetricKeyE2 = aVar.e(encryptionAlgorithm, Arrays.copyOfRange(byteArray, 16, 32));
        int i3 = AnonymousClass4.d[((AuthenticationKeysetFlags) dVar.getKeyFlags()).kekMode().ordinal()];
        if (i3 == 1) {
            rVarA = r.a(dVar.d());
            rVarA2 = r.a(dVar.a());
        } else if (i3 != 2) {
            rVarA = r.e();
            rVarA2 = r.e();
        } else {
            r rVarA3 = r.a(aVar.e(encryptionAlgorithm, Arrays.copyOfRange(byteArray, 32, 48)));
            rVarA2 = r.a(aVar.e(encryptionAlgorithm, Arrays.copyOfRange(byteArray, 48, 64)));
            rVarA = rVarA3;
        }
        return new KeyDerivationResult(symmetricKeyE, symmetricKeyE2, (SymmetricKey) rVarA.d(), (SymmetricKey) rVarA2.d());
    }

    public static o c(com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.d.d dVar, EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm, a aVar2, boolean z) throws Throwable {
        o oVarSessionCrypto;
        int i2 = g + 35;
        h = i2 % 128;
        int i3 = i2 % 2;
        SessionEstablishmentResult sessionEstablishmentResultE = e(aVar, dVar, encryptionAlgorithm, hashAlgorithm, aVar2, z);
        if (i3 != 0) {
            oVarSessionCrypto = sessionEstablishmentResultE.sessionCrypto();
            int i4 = 94 / 0;
        } else {
            oVarSessionCrypto = sessionEstablishmentResultE.sessionCrypto();
        }
        int i5 = g + 107;
        h = i5 % 128;
        if (i5 % 2 == 0) {
            return oVarSessionCrypto;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static KeyDerivationResult d(com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.d.d dVar, EncryptionAlgorithm encryptionAlgorithm, a aVar2) {
        r rVarA;
        r rVarA2;
        g = (h + 69) % 128;
        SymmetricKey symmetricKey = (SymmetricKey) com.assaabloy.seos.c.d.d.e(2142706779, -2142706778, new Random().nextInt(1674644479), Thread.currentThread().getPriority(), (int) Process.getElapsedCpuTime(), new Object[]{dVar}, (int) SystemClock.elapsedRealtime());
        SymmetricKey symmetricKeyE = aVar.e(encryptionAlgorithm, e(symmetricKey, aVar2, (byte) 4));
        SymmetricKey symmetricKeyE2 = aVar.e(encryptionAlgorithm, e(symmetricKey, aVar2, (byte) 6));
        int i2 = AnonymousClass4.d[((AuthenticationKeysetFlags) dVar.getKeyFlags()).kekMode().ordinal()];
        if (i2 == 1) {
            rVarA = r.a(dVar.d());
            rVarA2 = r.a(dVar.a());
        } else if (i2 != 2) {
            rVarA = r.e();
            rVarA2 = r.e();
            g = (h + 53) % 128;
        } else {
            r rVarA3 = r.a(aVar.e(encryptionAlgorithm, e(symmetricKey, aVar2, (byte) 5)));
            rVarA2 = r.a(aVar.e(encryptionAlgorithm, e(symmetricKey, aVar2, (byte) 7)));
            rVarA = rVarA3;
        }
        return new KeyDerivationResult(symmetricKeyE, symmetricKeyE2, (SymmetricKey) rVarA.d(), (SymmetricKey) rVarA2.d());
    }

    private static SessionEstablishmentResult e(com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.d.d dVar, EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm, a aVar2, boolean z) throws Throwable {
        KeyDerivationResult keyDerivationResultA;
        if (z) {
            g = (h + 101) % 128;
            keyDerivationResultA = d(aVar, dVar, encryptionAlgorithm, aVar2);
            h = (g + 29) % 128;
        } else {
            keyDerivationResultA = a(aVar, dVar, encryptionAlgorithm, hashAlgorithm, aVar2);
        }
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        byte[] bArr = (byte[]) a.a(new Random().nextInt(), startElapsedRealtime, -150833945, (int) SystemClock.elapsedRealtime(), Thread.currentThread().getPriority(), new Object[]{aVar2}, 150833946);
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        return new SessionEstablishmentResult(encryptionAlgorithm, keyDerivationResultA, c(bArr, (byte[]) a.a((int) Thread.currentThread().getId(), iUptimeMillis, 510797391, Thread.currentThread().getPriority(), (int) Process.getElapsedCpuTime(), new Object[]{aVar2}, -510797391), encryptionAlgorithm.blockSize()));
    }

    static void init$0() {
        $$a = new byte[]{118, -75, 17, 63};
        $$b = 197;
    }

    private static void k(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        boolean z;
        int i5;
        int i10;
        long j2;
        long j3;
        int i11;
        int i12;
        int i13;
        int length;
        byte[] bArr;
        int i14;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i15 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(e)};
            int i16 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            int i17 = 3;
            if (objE == null) {
                int capsMode = 1142 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                int iIndexOf = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                byte b3 = (byte) ($$b & 3);
                byte b4 = (byte) (b3 - 1);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(capsMode, iIndexOf, jumpTapTimeout, -1683136635, false, $$c(b3, b4, b4), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + 103) % 128;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                byte[] bArr2 = b;
                if (bArr2 != null) {
                    int length2 = bArr2.length;
                    j2 = 0;
                    byte[] bArr3 = new byte[length2];
                    int i18 = 0;
                    while (i18 < length2) {
                        Object[] objArr3 = {Integer.valueOf(bArr2[i18])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            byte b5 = (byte) i16;
                            byte b10 = b5;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1348, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 18, (char) (40575 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 174696306, false, $$c(b5, b10, b10), new Class[]{cls});
                        }
                        bArr3[i18] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i18++;
                        i17 = i17;
                        i15 = i15;
                        i16 = i16;
                    }
                    bArr2 = bArr3;
                } else {
                    j2 = 0;
                }
                i5 = i15;
                int i19 = i16;
                i10 = i17;
                j3 = -4629929882874451924L;
                if (bArr2 != null) {
                    byte[] bArr4 = b;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(c);
                    objArr4[i19] = Integer.valueOf(i3);
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE3 == null) {
                        int iResolveSizeAndState = 1142 - View.resolveSizeAndState(i19, i19, i19);
                        int pressedStateDuration = 19 - (ViewConfiguration.getPressedStateDuration() >> 16);
                        char jumpTapTimeout2 = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                        byte b11 = (byte) ($$b & 3);
                        byte b12 = (byte) (b11 - 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSizeAndState, pressedStateDuration, jumpTapTimeout2, -1683136635, false, $$c(b11, b12, b12), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr4[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                } else {
                    iIntValue = (short) (((short) (((long) j[i3 + ((int) (((long) c) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                }
            } else {
                i5 = 1;
                i10 = 3;
                j2 = 0;
                j3 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i20 = ((i3 + iIntValue) - 2) + ((int) (((long) c) ^ j3));
                if (z) {
                    i11 = i5;
                } else {
                    $11 = ($10 + 49) % 128;
                    i11 = 0;
                }
                lVar.c = i20 + i11;
                int i21 = a;
                Object[] objArr5 = new Object[4];
                objArr5[i10] = sb;
                objArr5[2] = Integer.valueOf(i21);
                objArr5[i5] = Integer.valueOf(i2);
                objArr5[0] = lVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE4 == null) {
                    byte b13 = (byte) i10;
                    byte b14 = (byte) (b13 - 3);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(Color.red(0) + 2158, 20 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (9701 - (SystemClock.elapsedRealtimeNanos() > j2 ? 1 : (SystemClock.elapsedRealtimeNanos() == j2 ? 0 : -1))), 936435359, false, $$c(b13, b14, b14), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr5 = b;
                if (bArr5 != null) {
                    int i22 = $11 + 119;
                    $10 = i22 % 128;
                    if (i22 % 2 != 0) {
                        length = bArr5.length;
                        bArr = new byte[length];
                        i14 = i5;
                    } else {
                        length = bArr5.length;
                        bArr = new byte[length];
                        i14 = 0;
                    }
                    while (i14 < length) {
                        bArr[i14] = (byte) (((long) bArr5[i14]) ^ j3);
                        i14++;
                    }
                    bArr5 = bArr;
                }
                if (bArr5 != null) {
                    i13 = i5;
                    i12 = i13;
                } else {
                    i12 = i5;
                    i13 = 0;
                }
                lVar.e = i12;
                int i23 = $10 + 37;
                while (true) {
                    $11 = i23 % 128;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    if (i13 != 0) {
                        byte[] bArr6 = b;
                        int i24 = lVar.c;
                        lVar.c = i24 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i24]) ^ j3)) + s)) ^ b2));
                    } else {
                        short[] sArr = j;
                        int i25 = lVar.c;
                        lVar.c = i25 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i25]) ^ j3)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    lVar.e++;
                    i23 = $10 + 111;
                }
            }
            String string = sb.toString();
            $11 = ($10 + 61) % 128;
            objArr[0] = string;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private static byte[] c(byte[] bArr, byte[] bArr2, int i2) throws IOException {
        Object objA;
        int i3 = h + 31;
        g = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = i2 >> 3;
            int priority = Thread.currentThread().getPriority();
            Object[] objArr = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority, Process.myUid(), (int) Process.getStartElapsedRealtime()), bArr2, Integer.valueOf(i4)};
            int i5 = (int) Runtime.getRuntime().totalMemory();
            Object[] objArr2 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myUid(), objArr, -202735175, 202735178, i5, (int) SystemClock.uptimeMillis(), (int) Process.getStartElapsedRealtime()), bArr, Integer.valueOf(i4)};
            int i10 = (int) Runtime.getRuntime().totalMemory();
            Object[] objArr3 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myUid(), objArr2, -202735175, 202735178, i10, (int) SystemClock.uptimeMillis(), (int) Process.getStartElapsedRealtime())};
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            objA = com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), objArr3, 1453502828, -1453502824, iFreeMemory, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        } else {
            int i11 = i2 / 2;
            int priority2 = Thread.currentThread().getPriority();
            Object[] objArr4 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority2, Process.myUid(), (int) Process.getStartElapsedRealtime()), bArr2, Integer.valueOf(i11)};
            int i12 = (int) Runtime.getRuntime().totalMemory();
            Object[] objArr5 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myUid(), objArr4, -202735175, 202735178, i12, (int) SystemClock.uptimeMillis(), (int) Process.getStartElapsedRealtime()), bArr, Integer.valueOf(i11)};
            int i13 = (int) Runtime.getRuntime().totalMemory();
            Object[] objArr6 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myUid(), objArr5, -202735175, 202735178, i13, (int) SystemClock.uptimeMillis(), (int) Process.getStartElapsedRealtime())};
            int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
            objA = com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), objArr6, 1453502828, -1453502824, iFreeMemory2, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        }
        byte[] bArr3 = (byte[]) objA;
        int i14 = h + 103;
        g = i14 % 128;
        if (i14 % 2 == 0) {
            int i15 = 92 / 0;
        }
        return bArr3;
    }

    private static byte[] e(SymmetricKey symmetricKey, a aVar, byte b2) throws IOException {
        g = (h + 13) % 128;
        byte[] bArrD = d(symmetricKey, com.assaabloy.seos.c.j.j.b(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, b2}, new byte[]{0}, com.assaabloy.seos.c.j.j.d((short) 128)), 1, com.assaabloy.seos.c.j.j.b(Arrays.copyOfRange((byte[]) a.a((int) Runtime.getRuntime().totalMemory(), (int) Runtime.getRuntime().maxMemory(), 491707336, Thread.currentThread().getPriority(), Thread.currentThread().getPriority(), new Object[]{aVar}, -491707333), 0, 8), Arrays.copyOfRange((byte[]) a.a(new Random().nextInt(776228227), (int) Process.getStartElapsedRealtime(), 841960280, new Random().nextInt(), (int) Runtime.getRuntime().freeMemory(), new Object[]{aVar}, -841960278), 0, 8), (byte[]) a.a((int) Thread.currentThread().getId(), (int) SystemClock.uptimeMillis(), 510797391, Thread.currentThread().getPriority(), (int) Process.getElapsedCpuTime(), new Object[]{aVar}, -510797391), (byte[]) a.a(new Random().nextInt(), (int) Process.getStartElapsedRealtime(), -150833945, (int) SystemClock.elapsedRealtime(), Thread.currentThread().getPriority(), new Object[]{aVar}, 150833946)));
        h = (g + 89) % 128;
        return bArrD;
    }

    static void c() {
        c = 561393293;
        e = 1280141420;
        a = -509761107;
        b = new byte[]{-14, -107, -27, -98, -100, -79, -78, -98, -77, -102, -79, 98, 47, -80, -116, 77, -62, -80, SeosApduFactory.INS_AUTHENTICATE, -118, -122, -78, -117, -102, -118, 76, SeosApduFactory.INS_PUT_DATA, -128, -95, -76};
    }

    public static byte[] d(SymmetricKey symmetricKey, byte[] bArr, int i2, byte[] bArr2) throws IOException {
        int length = bArr.length;
        byte[] bArrB = com.assaabloy.seos.c.j.j.b(bArr, new byte[]{(byte) i2}, bArr2);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16);
        while (byteArrayOutputStream.size() < 16) {
            g = (h + 121) % 128;
            byte[] bArrCmac = symmetricKey.cmac(bArrB);
            byteArrayOutputStream.write(bArrCmac, 0, Math.min(16 - byteArrayOutputStream.size(), bArrCmac.length));
            bArrB[length] = (byte) (bArrB[length] + 1);
            g = (h + 65) % 128;
        }
        return byteArrayOutputStream.toByteArray();
    }

    private static Digest e(HashAlgorithm hashAlgorithm) throws Throwable {
        int i2 = g + 81;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = AnonymousClass4.a[hashAlgorithm.ordinal()];
            throw null;
        }
        int i4 = AnonymousClass4.a[hashAlgorithm.ordinal()];
        if (i4 == 1) {
            SHA1Digest sHA1Digest = new SHA1Digest();
            g = (h + 89) % 128;
            return sHA1Digest;
        }
        if (i4 == 2) {
            return new SHA256Digest();
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        k((byte) ((ViewConfiguration.getWindowTouchSlop() >> 8) - 10), 1378827975 - (ViewConfiguration.getTapTimeout() >> 16), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 1832601248, (short) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 87), View.MeasureSpec.getSize(0) - 65, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(hashAlgorithm);
        throw new SeosException(sb.toString());
    }
}
