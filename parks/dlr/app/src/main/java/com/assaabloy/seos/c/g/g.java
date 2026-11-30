package com.assaabloy.seos.c.g;

import android.os.Process;
import android.os.SystemClock;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.domain.AlgorithmInfo;
import com.assaabloy.seos.access.domain.Diversifier;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.PrivacyKeysetFlags;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.c.j.f;
import com.assaabloy.seos.c.j.j;
import com.assaabloy.seos.c.j.l;
import com.assaabloy.seos.c.j.r;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class g implements a {
    private static int d = 0;
    private static int f = 1;
    private final boolean a;
    private final r<com.assaabloy.seos.c.d.g> b;
    private final AlgorithmInfo c;
    private final byte[] e;

    /* JADX WARN: Multi-variable type inference failed */
    public g(AlgorithmInfo algorithmInfo, Oid oid, Diversifier diversifier, r<com.assaabloy.seos.c.d.g> rVar, boolean z) {
        this.c = algorithmInfo;
        boolean z2 = rVar.b() && ((PrivacyKeysetFlags) rVar.c().getKeyFlags()).isPrivacyEnabled();
        this.a = z2;
        this.e = (byte[]) d(new Random().nextInt(), -1833341040, (int) Process.getStartElapsedRealtime(), 1833341040, (int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().freeMemory(), new Object[]{oid, diversifier, Boolean.valueOf(z2), Boolean.valueOf(true ^ rVar.b()), Boolean.valueOf(z)});
        this.b = rVar;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        Oid oid = (Oid) objArr[0];
        Diversifier diversifier = (Diversifier) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        boolean zBooleanValue2 = ((Boolean) objArr[3]).booleanValue();
        boolean zBooleanValue3 = ((Boolean) objArr[4]).booleanValue();
        int i = f;
        int i2 = (((i | 1) << 1) - (i ^ 1)) % 128;
        d = i2;
        if (zBooleanValue2) {
            f = ((-2) - ((i2 + 58) ^ (-1))) % 128;
            if (zBooleanValue3) {
                int i3 = (((i2 & (-94)) | ((~i2) & 93)) - (~(-(-((i2 & 93) << 1))))) - 1;
                f = i3 % 128;
                if (i3 % 2 != 0) {
                    return f.c;
                }
                SeosTag seosTag = f.b;
                throw null;
            }
        }
        int priority = Thread.currentThread().getPriority();
        Object[] objArr2 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority, Process.myUid(), (int) Process.getStartElapsedRealtime()), Oid.stateAwareOid(oid).tlvEncode()};
        int i4 = (int) Runtime.getRuntime().totalMemory();
        Object[] objArr3 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr2, 254970047, -254970034, i4, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), diversifier.tlvEncode()};
        int i5 = (int) Runtime.getRuntime().totalMemory();
        com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr3, 254970047, -254970034, i5, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory());
        if (zBooleanValue) {
            int i10 = d;
            f = ((-2) - ((((i10 | 102) << 1) - (i10 ^ 102)) ^ (-1))) % 128;
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i11 = -((Integer) com.assaabloy.seos.c.j.a.d.a(Thread.activeCount(), new Object[]{dVar}, 1817259787, -1817259781, iMaxMemory, (int) Runtime.getRuntime().freeMemory(), Process.myUid())).intValue();
            int i12 = ((~i11) & 48) | (i11 & (-49));
            int i13 = -(-((i11 & 48) << 1));
            Object[] objArr4 = {dVar, l.e((i12 ^ i13) + ((i13 & i12) << 1))};
            int i14 = (int) Runtime.getRuntime().totalMemory();
            d = (f + 5) % 128;
        }
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        byte[] bArr = (byte[]) com.assaabloy.seos.c.j.a.d.a(startUptimeMillis, new Object[]{dVar}, 1453502828, -1453502824, iFreeMemory, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        int i15 = f;
        int i16 = ((i15 ^ 42) + ((i15 & 42) << 1)) - 1;
        d = i16 % 128;
        if (i16 % 2 != 0) {
            int i17 = 11 / 0;
        }
        return bArr;
    }

    public static /* synthetic */ Object d(int i, int i2, int i3, int i4, int i5, int i10, Object[] objArr) throws Throwable {
        byte[] bArr;
        int i11;
        int i12;
        byte[] bArrCopyOf;
        int i13 = ~i5;
        int i14 = (~(i13 | i4)) | (~(i2 | i4));
        int i15 = i2 | i5;
        int i16 = (~(i5 | (~i4))) | (~(i13 | (~i2))) | (~i15);
        int i17 = i2 + i4 + i10 + (1350191703 * i) + ((-44904237) * i3);
        int i18 = i17 * i17;
        int i19 = (i2 * 1657715387) + 2046152777 + (i4 * 1657715387) + (i14 * (-918)) + (i15 * 918) + (i16 * 918) + (1657716305 * i10) + (1507858311 * i) + (1845144771 * i3) + (i18 * 155058176);
        if (((i2 * (-560584373)) - 948043776) + ((-560584373) * i4) + ((-826660534) * i14) + (i15 * 826660534) + (826660534 * i16) + (266076160 * i10) + ((-71041024) * i) + ((-766246912) * i3) + (1339949056 * i18) + (i19 * i19 * 417464320) != 1) {
            return c(objArr);
        }
        g gVar = (g) objArr[0];
        ((Boolean) objArr[2]).getClass();
        int i20 = d;
        f = (((i20 | 29) << 1) - (i20 ^ 29)) % 128;
        com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), 205, (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().freeMemory(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().freeMemory(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), Byte.valueOf(gVar.c.encryptionAlgorithm().algorithmId())}, -1064462206, 1064462206, Process.myUid(), new Random().nextInt(1137216557), (int) SystemClock.uptimeMillis()), Byte.valueOf(gVar.c.hashAlgorithm().algorithmId())}, -1064462206, 1064462206, Process.myUid(), new Random().nextInt(1137216557), (int) SystemClock.uptimeMillis())}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime());
        if (gVar.a) {
            int i21 = d;
            int i22 = i21 ^ 61;
            int i23 = (i21 & 61) << 1;
            f = (((i22 | i23) << 1) - (i23 ^ i22)) % 128;
            com.assaabloy.seos.c.d.g gVarC = gVar.b.c();
            EncryptionAlgorithm encryptionAlgorithm = EncryptionAlgorithm.AES_128;
            byte[] bArrE = l.e(encryptionAlgorithm.blockSize() / 2);
            SymmetricKey symmetricKey = (SymmetricKey) com.assaabloy.seos.c.d.g.c(new Object[]{gVarC}, (int) Process.getStartElapsedRealtime(), -1472025497, 1472025502, Process.myUid(), Thread.currentThread().getPriority(), new Random().nextInt(95868561));
            byte[] bArrB = j.b(bArrE, Arrays.copyOf(symmetricKey.cmac(bArrE), encryptionAlgorithm.blockSize() / 2));
            byte[] bArr2 = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), dVar}, -1015352927, 1015352932, (int) Process.getStartUptimeMillis(), (int) Process.getElapsedCpuTime(), new Random().nextInt()), 133, (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), bArrB}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), ((SymmetricKey) com.assaabloy.seos.c.d.g.c(new Object[]{gVarC}, (int) SystemClock.uptimeMillis(), -150879249, 150879250, (int) Process.getElapsedCpuTime(), (int) Process.getElapsedCpuTime(), Process.myTid())).encrypt(gVar.e, bArrB, false)}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory())}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
            com.assaabloy.seos.c.j.a.d dVar2 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), bArr2}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory());
            byte[] bArrCmac = symmetricKey.cmac(bArr2);
            if (bArrCmac != null) {
                int i24 = f + 14;
                int i25 = (i24 ^ (-1)) + (i24 << 1);
                d = i25 % 128;
                bArrCopyOf = i25 % 2 != 0 ? Arrays.copyOf(bArrCmac, 124) : Arrays.copyOf(bArrCmac, 8);
                int i26 = f;
                d = ((((i26 ^ 57) | (i26 & 57)) << 1) - (((~i26) & 57) | (i26 & (-58)))) % 128;
            } else {
                int i27 = d;
                int i28 = i27 & 65;
                f = (((((i27 ^ 65) | i28) << 1) - (~(-((i27 | 65) & (~i28))))) - 1) % 128;
                bArrCopyOf = null;
            }
            bArr = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{dVar2, 142, bArrCopyOf}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
            int i29 = f;
            i11 = i29 & 9;
            i12 = -(-(i29 | 9));
        } else {
            bArr = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), dVar}, -1015352927, 1015352932, (int) Process.getStartUptimeMillis(), (int) Process.getElapsedCpuTime(), new Random().nextInt()), gVar.e}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
            int i30 = f;
            i11 = i30 ^ 115;
            i12 = (i30 & 115) << 1;
        }
        d = ((i11 ^ i12) + ((i12 & i11) << 1)) % 128;
        d dVar3 = new d(StatusWord.NO_ERROR, bArr);
        int i31 = d;
        f = (((((i31 ^ 69) | (i31 & 69)) << 1) - (~(-(((~i31) & 69) | (i31 & (-70)))))) - 1) % 128;
        return dVar3;
    }

    @Override // com.assaabloy.seos.c.g.a
    public final d b(com.assaabloy.seos.c.g gVar, boolean z) {
        Object[] objArr = {this, gVar, Boolean.valueOf(z)};
        return (d) d(new Random().nextInt(), -1277524190, (int) Process.getStartElapsedRealtime(), 1277524191, (int) Runtime.getRuntime().totalMemory(), (int) Runtime.getRuntime().totalMemory(), objArr);
    }

    private static byte[] c(Oid oid, Diversifier diversifier, boolean z, boolean z2, boolean z3) {
        Object[] objArr = {oid, diversifier, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)};
        return (byte[]) d(new Random().nextInt(), -1833341040, (int) Process.getStartElapsedRealtime(), 1833341040, (int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().freeMemory(), objArr);
    }
}
