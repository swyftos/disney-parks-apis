package com.assaabloy.seos.c;

import android.os.Process;
import android.os.SystemClock;
import com.assaabloy.seos.access.crypto.EccKeyPair;
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.domain.AccessListObject;
import com.assaabloy.seos.access.domain.AkeCertificate;
import com.assaabloy.seos.access.domain.AkeKeysetObject;
import com.assaabloy.seos.access.domain.AuthenticationKeysetFlags;
import com.assaabloy.seos.access.domain.Diversifier;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.PrivacyKeysetFlags;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.domain.WritableSeosObject;
import java.io.IOException;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class l implements com.assaabloy.seos.c.d.a {
    private static int f = 1;
    private static int j;
    private final com.assaabloy.seos.c.c.i c;
    private final com.assaabloy.seos.c.c.a d;
    private final Map<KeyNumber, com.assaabloy.seos.c.d.g> e = new EnumMap(KeyNumber.class);
    private final Diversifier a = new Diversifier(com.assaabloy.seos.c.j.l.e(8));
    private final Oid b = new Oid(com.assaabloy.seos.c.j.l.e(8));

    public l(com.assaabloy.seos.c.c.a aVar, SymmetricKey symmetricKey) {
        this.d = aVar;
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int id = (int) Thread.currentThread().getId();
        this.c = (com.assaabloy.seos.c.c.i) a(id, 1622754768, iUptimeMillis, -1622754764, Thread.currentThread().getPriority(), new Object[]{aVar, symmetricKey}, Process.myUid());
    }

    public static /* synthetic */ Object a(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i10) throws IOException {
        int i11 = ~i4;
        int i12 = ~(i11 | i3);
        int i13 = ~i2;
        int i14 = ~i3;
        int i15 = i12 | (~(i13 | i14 | i4));
        int i16 = (~(i3 | i13 | i4)) | (~(i14 | i11));
        int i17 = ~(i11 | i13);
        int i18 = i2 + i4 + i + (563899752 * i10) + (667302295 * i5);
        int i19 = i18 * i18;
        int i20 = (i2 * (-901935710)) + 144807674 + (i4 * (-901935710)) + (i15 * 171) + (i16 * 171) + (i17 * 171) + (i * (-901935539)) + (42244168 * i10) + ((-913566613) * i5) + (i19 * (-1006501888));
        switch (((i2 * 1426164010) - 416808960) + (1426164010 * i4) + (i15 * 480671447) + (i16 * 480671447) + (480671447 * i17) + (1906835456 * i) + ((-1270874112) * i10) + (1914175488 * i5) + ((-1995833344) * i19) + (i20 * i20 * (-1006239744))) {
            case 1:
                return c(objArr);
            case 2:
                return e(objArr);
            case 3:
                return b(objArr);
            case 4:
                return d(objArr);
            case 5:
                return g(objArr);
            case 6:
                l lVar = (l) objArr[0];
                int i21 = (j + 87) % 128;
                f = i21;
                Oid oid = lVar.b;
                j = (((i21 & 70) + (i21 | 70)) - 1) % 128;
                return oid;
            case 7:
                com.assaabloy.seos.c.c.a aVar = (com.assaabloy.seos.c.c.a) objArr[0];
                KeyNumber keyNumber = (KeyNumber) objArr[1];
                AuthenticationKeysetFlags authenticationKeysetFlagsBuild = new AuthenticationKeysetFlags.AkeBuilder().withContact(true).withContactless(true).build();
                EccKeyPair eccKeyPairE = aVar.e();
                AkeKeysetObject akeKeysetObject = new AkeKeysetObject(keyNumber, authenticationKeysetFlagsBuild, eccKeyPairE.getPrivateKey(), AkeCertificate.create(eccKeyPairE.getPublicKey(), eccKeyPairE.getPrivateKey()), eccKeyPairE.getPublicKey());
                int i22 = f;
                j = (((i22 ^ 82) + ((i22 & 82) << 1)) - 1) % 128;
                return akeKeysetObject;
            case 8:
                l lVar2 = (l) objArr[0];
                KeyNumber keyNumber2 = (KeyNumber) objArr[1];
                f = (j + 43) % 128;
                Object[] objArr2 = {lVar2.d, keyNumber2};
                com.assaabloy.seos.c.j.r rVarA = com.assaabloy.seos.c.j.r.a((AkeKeysetObject) a((int) Runtime.getRuntime().maxMemory(), 291002192, Thread.activeCount(), -291002185, (int) Process.getStartElapsedRealtime(), objArr2, (int) Process.getStartElapsedRealtime()));
                int i23 = j;
                int i24 = i23 ^ 77;
                int i25 = (i23 & 77) << 1;
                f = ((i24 ^ i25) + ((i25 & i24) << 1)) % 128;
                return rVarA;
            case 9:
                return i(objArr);
            case 10:
                return j(objArr);
            case 11:
                l lVar3 = (l) objArr[0];
                KeyNumber keyNumber3 = (KeyNumber) objArr[1];
                AuthenticationKeysetFlags authenticationKeysetFlagsBuild2 = new AuthenticationKeysetFlags.Builder().withContact(false).withContactless(false).withOptional(false).build();
                EncryptionAlgorithm encryptionAlgorithm = EncryptionAlgorithm.AES_128;
                byte[] bArr = new byte[encryptionAlgorithm.keySize()];
                com.assaabloy.seos.c.d.d dVar = new com.assaabloy.seos.c.d.d(keyNumber3, authenticationKeysetFlagsBuild2, encryptionAlgorithm, bArr, bArr, com.assaabloy.seos.c.j.r.e(), com.assaabloy.seos.c.j.r.e(), bArr, lVar3.d, lVar3.c);
                int i26 = j;
                int i27 = i26 & 73;
                f = (((((i26 ^ 73) | i27) << 1) - (~(-((i26 | 73) & (~i27))))) - 1) % 128;
                return dVar;
            case 12:
                return f(objArr);
            default:
                return a(objArr);
        }
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        AccessListObject accessListObject = new AccessListObject(AccessListObject.AccessType.GET);
        int i = j;
        int i2 = i & 33;
        int i3 = i2 + ((i ^ 33) | i2);
        f = i3 % 128;
        if (i3 % 2 != 0) {
            return accessListObject;
        }
        throw null;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        l lVar = (l) objArr[0];
        System.identityHashCode(lVar);
        Process.myPid();
        Diversifier diversifier = lVar.a;
        int i = j;
        int i2 = i & 13;
        int i3 = (i ^ 13) | i2;
        int i4 = ((i2 | i3) << 1) - (i3 ^ i2);
        f = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return diversifier;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        final com.assaabloy.seos.c.c.a aVar = (com.assaabloy.seos.c.c.a) objArr[0];
        final SymmetricKey symmetricKey = (SymmetricKey) objArr[1];
        final byte[] bArrE = com.assaabloy.seos.c.j.l.e(16);
        com.assaabloy.seos.c.c.i iVar = new com.assaabloy.seos.c.c.i() { // from class: com.assaabloy.seos.c.l.3
            private static int e = 0;
            private static int h = 1;

            private static /* synthetic */ Object a(Object[] objArr2) {
                AnonymousClass3 anonymousClass3 = (AnonymousClass3) objArr2[0];
                int i = h + 121;
                e = i % 128;
                if (i % 2 != 0) {
                    com.assaabloy.seos.c.j.r.a(symmetricKey);
                    throw null;
                }
                com.assaabloy.seos.c.j.r rVarA = com.assaabloy.seos.c.j.r.a(symmetricKey);
                int i2 = h;
                int i3 = (((i2 | 100) << 1) - (i2 ^ 100)) - 1;
                e = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 97 / 0;
                }
                return rVarA;
            }

            private static /* synthetic */ Object c(Object[] objArr2) {
                int i = h + 79;
                e = i % 128;
                if (i % 2 == 0) {
                    return com.assaabloy.seos.c.j.r.e();
                }
                com.assaabloy.seos.c.j.r.e();
                throw null;
            }

            public static /* synthetic */ Object d(int i, int i2, int i3, int i4, Object[] objArr2, int i5, int i10) {
                int i11 = ~i2;
                int i12 = i | i11;
                int i13 = ~i10;
                int i14 = ~((~i) | i11);
                int i15 = i2 + i10 + i3 + (1977613057 * i4) + (454551927 * i5);
                int i16 = i15 * i15;
                int i17 = (1378041352 * i2) + 473956352 + (953991674 * i10) + (212024839 * i12) + (i13 * (-212024839)) + ((-212024839) * i14) + (1166016512 * i3) + ((-981467136) * i4) + ((-830472192) * i5) + ((-499122176) * i16);
                int i18 = (i2 * (-1131120504)) + 246467939 + (i10 * (-1131119078)) + (i12 * (-713)) + (i13 * 713) + (i14 * 713) + (i3 * (-1131119791)) + (i4 * (-1039407535)) + (i5 * 1820920743) + (i16 * 1447034880);
                int i19 = i17 + (i18 * i18 * 1170210816);
                if (i19 != 1) {
                    return i19 != 2 ? c(objArr2) : a(objArr2);
                }
                return d(objArr2);
            }

            @Override // com.assaabloy.seos.c.c.i
            public final com.assaabloy.seos.c.j.r<SymmetricKey> b(byte[] bArr) {
                return (com.assaabloy.seos.c.j.r) d((int) Process.getElapsedCpuTime(), -1249306154, (int) SystemClock.uptimeMillis(), (int) Process.getElapsedCpuTime(), new Object[]{this, bArr}, (int) Runtime.getRuntime().freeMemory(), 1249306155);
            }

            @Override // com.assaabloy.seos.c.c.i
            public final com.assaabloy.seos.c.j.r<EccPrivateKey> e(byte[] bArr) {
                return (com.assaabloy.seos.c.j.r) d(Process.myPid(), 1959863721, new Random().nextInt(302268773), (int) Process.getStartElapsedRealtime(), new Object[]{this, bArr}, (int) Runtime.getRuntime().totalMemory(), -1959863721);
            }

            private static /* synthetic */ Object d(Object[] objArr2) {
                AnonymousClass3 anonymousClass3 = (AnonymousClass3) objArr2[0];
                int i = h;
                int i2 = (i & 69) + (i | 69);
                e = i2 % 128;
                int i3 = i2 % 2;
                com.assaabloy.seos.c.c.a aVar2 = aVar;
                byte[] bArr = bArrE;
                if (i3 != 0) {
                    com.assaabloy.seos.c.j.r.a(aVar2.c(bArr));
                    throw null;
                }
                com.assaabloy.seos.c.j.r rVarA = com.assaabloy.seos.c.j.r.a(aVar2.c(bArr));
                int i4 = h;
                int i5 = i4 ^ 91;
                e = (((((i4 & 91) | i5) << 1) - (~(-i5))) - 1) % 128;
                return rVarA;
            }

            @Override // com.assaabloy.seos.c.c.i
            public final com.assaabloy.seos.c.j.r<SymmetricKey> d(EncryptionAlgorithm encryptionAlgorithm, byte[] bArr) {
                return (com.assaabloy.seos.c.j.r) d((int) Process.getElapsedCpuTime(), 63624426, Thread.currentThread().getPriority(), (int) Thread.currentThread().getId(), new Object[]{this, encryptionAlgorithm, bArr}, (int) Thread.currentThread().getId(), -63624424);
            }
        };
        int i = f;
        int i2 = (-2) - (((i ^ 10) + ((i & 10) << 1)) ^ (-1));
        j = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 51 / 0;
        }
        return iVar;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        com.assaabloy.seos.c.d.g gVar;
        l lVar = (l) objArr[0];
        KeyNumber keyNumber = (KeyNumber) objArr[1];
        int i = j;
        int i2 = i ^ 29;
        int i3 = ((i & 29) | i2) << 1;
        int i4 = -i2;
        f = (((i3 | i4) << 1) - (i3 ^ i4)) % 128;
        if (lVar.e.containsKey(keyNumber)) {
            int i5 = j;
            f = ((i5 & 19) + (i5 | 19)) % 128;
            gVar = lVar.e.get(keyNumber);
            j = (f + 17) % 128;
        } else {
            PrivacyKeysetFlags privacyKeysetFlagsBuild = new PrivacyKeysetFlags.Builder().withContact(true).withContactless(true).build();
            EncryptionAlgorithm encryptionAlgorithm = EncryptionAlgorithm.AES_128;
            byte[] bArr = new byte[encryptionAlgorithm.keySize()];
            com.assaabloy.seos.c.d.g gVar2 = new com.assaabloy.seos.c.d.g(keyNumber, privacyKeysetFlagsBuild, encryptionAlgorithm, bArr, bArr, bArr, lVar.d, lVar.c);
            lVar.e.put(keyNumber, gVar2);
            f = (j + 39) % 128;
            gVar = gVar2;
        }
        com.assaabloy.seos.c.j.r rVarA = com.assaabloy.seos.c.j.r.a(gVar);
        int i10 = j;
        int i11 = (i10 & (-46)) | ((~i10) & 45);
        int i12 = -(-((i10 & 45) << 1));
        int i13 = (i11 ^ i12) + ((i12 & i11) << 1);
        f = i13 % 128;
        if (i13 % 2 != 0) {
            return rVarA;
        }
        throw null;
    }

    private static /* synthetic */ Object f(Object[] objArr) {
        l lVar = (l) objArr[0];
        int i = f;
        int i2 = i & 39;
        int i3 = (i ^ 39) | i2;
        int i4 = ((i2 | i3) << 1) - (i3 ^ i2);
        j = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
        return lVar;
    }

    private static /* synthetic */ Object g(Object[] objArr) {
        int i = j;
        int i2 = i & 115;
        int i3 = i2 + ((i ^ 115) | i2);
        f = i3 % 128;
        int i4 = i3 % 2;
        com.assaabloy.seos.c.j.r rVarE = com.assaabloy.seos.c.j.r.e();
        if (i4 == 0) {
            int i5 = 50 / 0;
        }
        return rVarE;
    }

    private static /* synthetic */ Object i(Object[] objArr) {
        int i = f;
        int i2 = i & 111;
        int i3 = (i | 111) & (~i2);
        int i4 = -(-(i2 << 1));
        j = ((i3 ^ i4) + ((i3 & i4) << 1)) % 128;
        Map map = Collections.EMPTY_MAP;
        int i5 = f;
        int i10 = i5 & 93;
        int i11 = (((i5 ^ 93) | i10) << 1) - ((i5 | 93) & (~i10));
        j = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 37 / 0;
        }
        return map;
    }

    private static /* synthetic */ Object j(Object[] objArr) {
        AccessListObject accessListObject = new AccessListObject(AccessListObject.AccessType.PUT);
        int i = j;
        int i2 = ((i | 111) << 1) - (i ^ 111);
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return accessListObject;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.c.d.a
    public final com.assaabloy.seos.c.j.r<AkeKeysetObject> akeKey(KeyNumber keyNumber) {
        Object[] objArr = {this, keyNumber};
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return (com.assaabloy.seos.c.j.r) a((int) SystemClock.uptimeMillis(), -1082271768, iElapsedRealtime, 1082271776, (int) SystemClock.uptimeMillis(), objArr, Process.myTid());
    }

    @Override // com.assaabloy.seos.c.d.a
    public final com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.d> authenticationKey(KeyNumber keyNumber) {
        Object[] objArr = {this, keyNumber};
        int iMyUid = Process.myUid();
        return (com.assaabloy.seos.c.j.r) a((int) Runtime.getRuntime().maxMemory(), 1689379617, iMyUid, -1689379612, (int) Process.getStartUptimeMillis(), objArr, (int) Process.getElapsedCpuTime());
    }

    @Override // com.assaabloy.seos.c.d.a
    public final Diversifier diversifier() {
        Object[] objArr = {this};
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        return (Diversifier) a(Process.myUid(), 1243336981, startElapsedRealtime, -1243336980, new Random().nextInt(), objArr, Process.myPid());
    }

    @Override // com.assaabloy.seos.c.d.a
    public final com.assaabloy.seos.c.j.r<WritableSeosObject> getDataForTag(SeosTag seosTag) {
        Object[] objArr = {this, seosTag};
        int i = (int) Runtime.getRuntime().totalMemory();
        return (com.assaabloy.seos.c.j.r) a(Thread.currentThread().getPriority(), -690639615, i, 690639615, (int) SystemClock.uptimeMillis(), objArr, new Random().nextInt());
    }

    @Override // com.assaabloy.seos.c.d.a
    public final AccessListObject getPermissions() {
        Object[] objArr = {this};
        int id = (int) Thread.currentThread().getId();
        return (AccessListObject) a((int) Runtime.getRuntime().maxMemory(), 1859451339, id, -1859451336, Process.myUid(), objArr, new Random().nextInt());
    }

    @Override // com.assaabloy.seos.c.d.a
    public final Map<SeosTag, WritableSeosObject> getSeosObjects() {
        Object[] objArr = {this};
        int iMyPid = Process.myPid();
        return (Map) a(Thread.currentThread().getPriority(), 1948840281, iMyPid, -1948840272, (int) Process.getStartElapsedRealtime(), objArr, Thread.activeCount());
    }

    @Override // com.assaabloy.seos.c.d.a
    public final Oid oid() {
        Object[] objArr = {this};
        int iMyUid = Process.myUid();
        return (Oid) a((int) Runtime.getRuntime().maxMemory(), -2011658692, iMyUid, 2011658698, (int) Runtime.getRuntime().maxMemory(), objArr, Process.myUid());
    }

    @Override // com.assaabloy.seos.c.d.a
    public final com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.g> privacyKey(KeyNumber keyNumber) {
        Object[] objArr = {this, keyNumber};
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        return (com.assaabloy.seos.c.j.r) a(Process.myTid(), 1311989369, iMaxMemory, -1311989367, Process.myUid(), objArr, Process.myTid());
    }

    @Override // com.assaabloy.seos.c.d.a
    public final AccessListObject putPermissions() {
        Object[] objArr = {this};
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        return (AccessListObject) a(Process.myPid(), 1397885720, iMaxMemory, -1397885710, (int) Thread.currentThread().getId(), objArr, (int) SystemClock.elapsedRealtime());
    }

    @Override // com.assaabloy.seos.c.d.a
    public final com.assaabloy.seos.c.d.a updateState(Oid.State state) {
        Object[] objArr = {this, state};
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        return (com.assaabloy.seos.c.d.a) a((int) SystemClock.uptimeMillis(), 371135768, elapsedCpuTime, -371135756, (int) Runtime.getRuntime().maxMemory(), objArr, Thread.currentThread().getPriority());
    }

    public final com.assaabloy.seos.c.d.d b(KeyNumber keyNumber) {
        Object[] objArr = {this, keyNumber};
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return (com.assaabloy.seos.c.d.d) a((int) Runtime.getRuntime().freeMemory(), -1706327435, iElapsedRealtime, 1706327446, (int) Runtime.getRuntime().totalMemory(), objArr, (int) Process.getElapsedCpuTime());
    }

    public static AkeKeysetObject d(com.assaabloy.seos.c.c.a aVar, KeyNumber keyNumber) {
        Object[] objArr = {aVar, keyNumber};
        int iActiveCount = Thread.activeCount();
        return (AkeKeysetObject) a((int) Runtime.getRuntime().maxMemory(), 291002192, iActiveCount, -291002185, (int) Process.getStartElapsedRealtime(), objArr, (int) Process.getStartElapsedRealtime());
    }

    private static com.assaabloy.seos.c.c.i d(com.assaabloy.seos.c.c.a aVar, SymmetricKey symmetricKey) {
        Object[] objArr = {aVar, symmetricKey};
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        return (com.assaabloy.seos.c.c.i) a((int) Thread.currentThread().getId(), 1622754768, iUptimeMillis, -1622754764, Thread.currentThread().getPriority(), objArr, Process.myUid());
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        int i = j;
        int i2 = i & 85;
        int i3 = (i2 - (~(-(-((i ^ 85) | i2))))) - 1;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            return com.assaabloy.seos.c.j.r.e();
        }
        com.assaabloy.seos.c.j.r.e();
        throw null;
    }
}
