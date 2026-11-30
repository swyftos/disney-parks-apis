package com.assaabloy.seos.c.c;

import android.os.Process;
import android.os.SystemClock;
import com.assaabloy.seos.access.domain.DataObject;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.c.j.n;
import com.assaabloy.seos.c.j.r;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e {
    private static int c = 0;
    private static int j = 1;
    private final int a;
    private final r<Oid> b;
    private final r<Oid> d;
    private final Map<String, com.assaabloy.seos.c.j.a> e;

    public e(r<Oid> rVar, r<Oid> rVar2, int i, Map<String, com.assaabloy.seos.c.j.a> map) {
        this.b = rVar;
        this.d = rVar2;
        this.a = i;
        this.e = Collections.unmodifiableMap(new HashMap(map));
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i = c;
        j = (((i | 73) << 1) - (i ^ 73)) % 128;
        int iHashCode = eVar.b.hashCode() * 31;
        int iHashCode2 = eVar.d.hashCode();
        int i2 = iHashCode & iHashCode2;
        int i3 = -(-((iHashCode ^ iHashCode2) | i2));
        int i4 = ((i2 ^ i3) + ((i3 & i2) << 1)) * 31;
        int i5 = eVar.a;
        int i10 = i4 & i5;
        int i11 = ((i4 ^ i5) | i10) << 1;
        int i12 = -((i5 | i4) & (~i10));
        int i13 = (i11 ^ i12) + ((i12 & i11) << 1);
        int i14 = i13 * 31;
        int iHashCode3 = eVar.e.hashCode();
        int iIdentityHashCode = System.identityHashCode(eVar);
        int i15 = iHashCode3 * (-947);
        int i16 = -(-(i13 * 29419));
        int i17 = i15 & i16;
        int i18 = (i17 - (~(-(-((i16 ^ i15) | i17))))) - 1;
        int i19 = ~iHashCode3;
        int i20 = ~i14;
        int i21 = i20 ^ iIdentityHashCode;
        int i22 = ~iIdentityHashCode;
        int i23 = i20 & iIdentityHashCode;
        int i24 = (i21 & i23) | (i21 ^ i23);
        int i25 = -(-((((i24 | (~i24)) & (~i24)) | i19) * (-948)));
        int i26 = i18 & i25;
        int i27 = (i18 | i25) & (~i26);
        int i28 = -(-(i26 << 1));
        int i29 = ((i27 | i28) << 1) - (i27 ^ i28);
        int i30 = (~(((iIdentityHashCode | i22) & (~iIdentityHashCode)) | (i19 & i20) | (i19 ^ i20))) * (-948);
        int i31 = i29 & i30;
        int i32 = (i30 | i29) & (~i31);
        int i33 = i31 << 1;
        int i34 = (i32 & i33) + (i32 | i33);
        int i35 = (~i14) & (i14 | i20);
        int i36 = iHashCode3 & i35;
        int i37 = i34 + ((((i35 | iHashCode3) & (~i36)) | i36) * 948);
        int i38 = j;
        int i39 = (i38 & (-8)) | ((~i38) & 7);
        int i40 = (i38 & 7) << 1;
        int i41 = (i39 & i40) + (i40 | i39);
        c = i41 % 128;
        if (i41 % 2 == 0) {
            return Integer.valueOf(i37);
        }
        int i42 = 54 / 0;
        return Integer.valueOf(i37);
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        Object obj = objArr[0];
        int i = c;
        int i2 = i & 41;
        int i3 = (i | 41) & (~i2);
        int i4 = -(-(i2 << 1));
        int i5 = (i3 & i4) + (i3 | i4);
        j = i5 % 128;
        Oid oid = (Oid) obj;
        if (i5 % 2 != 0) {
            return oid.tlvEncode();
        }
        oid.tlvEncode();
        throw null;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        r rVar = (r) objArr[0];
        int i = j;
        int i2 = ((i & 64) + (i | 64)) - 1;
        c = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        byte[] bArr = (byte[]) rVar.c(new n() { // from class: com.assaabloy.seos.c.c.m
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return e.c((Oid) obj);
            }
        }).c(com.assaabloy.seos.c.j.f.c);
        int i3 = j;
        int i4 = i3 & 83;
        int i5 = (i3 ^ 83) | i4;
        c = ((i4 & i5) + (i5 | i4)) % 128;
        return bArr;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        e eVar = (e) objArr[0];
        Object obj = objArr[1];
        int i = j;
        int i2 = (i & (-24)) | ((~i) & 23);
        int i3 = (i & 23) << 1;
        int i4 = (i2 ^ i3) + ((i2 & i3) << 1);
        int i5 = i4 % 128;
        c = i5;
        if (i4 % 2 != 0) {
            throw null;
        }
        if (eVar == obj) {
            j = (((i5 | 101) << 1) - (i5 ^ 101)) % 128;
            return true;
        }
        if (obj != null) {
            int i10 = i & 43;
            int i11 = (i ^ 43) | i10;
            c = ((i10 ^ i11) + ((i11 & i10) << 1)) % 128;
            if (eVar.getClass() == obj.getClass()) {
                e eVar2 = (e) obj;
                if (eVar.a != eVar2.a) {
                    int i12 = c;
                    int i13 = ((i12 ^ 39) | (i12 & 39)) << 1;
                    int i14 = -((i12 & (-40)) | ((~i12) & 39));
                    int i15 = ((i13 | i14) << 1) - (i13 ^ i14);
                    j = i15 % 128;
                    boolean z = i15 % 2 == 0;
                    int i16 = i12 | 109;
                    int i17 = i16 << 1;
                    int i18 = -((~(i12 & 109)) & i16);
                    int i19 = ((i17 | i18) << 1) - (i18 ^ i17);
                    j = i19 % 128;
                    if (i19 % 2 != 0) {
                        return Boolean.valueOf(z);
                    }
                    throw null;
                }
                if (!eVar.b.equals(eVar2.b)) {
                    int i20 = c;
                    int i21 = i20 ^ 51;
                    int i22 = (((((i20 & 51) | i21) << 1) - (~(-i21))) - 1) % 128;
                    j = i22;
                    int i23 = i22 ^ 111;
                    int i24 = -(-((i22 & 111) << 1));
                    int i25 = (i23 & i24) + (i24 | i23);
                    c = i25 % 128;
                    if (i25 % 2 == 0) {
                        return Boolean.FALSE;
                    }
                    throw null;
                }
                if (!eVar.d.equals(eVar2.d)) {
                    int i26 = c;
                    int i27 = i26 & 71;
                    j = (i27 + ((i26 ^ 71) | i27)) % 128;
                    return false;
                }
                if (!eVar.e.equals(eVar2.e)) {
                    j = (c + 95) % 128;
                    return false;
                }
                boolean zEquals = eVar.d.equals(eVar2.d);
                int i28 = c;
                int i29 = (i28 | 57) << 1;
                int i30 = -(((~i28) & 57) | (i28 & (-58)));
                j = ((i29 ^ i30) + ((i30 & i29) << 1)) % 128;
                return Boolean.valueOf(zEquals);
            }
        }
        int i31 = c;
        int i32 = ((i31 | 71) << 1) - (i31 ^ 71);
        j = i32 % 128;
        if (i32 % 2 != 0) {
            return Boolean.FALSE;
        }
        int i33 = 72 / 0;
        return Boolean.FALSE;
    }

    private static /* synthetic */ Object f(Object[] objArr) {
        r rVarE;
        int i;
        int i2;
        byte[] bArr = (byte[]) objArr[0];
        r rVarE2 = r.e();
        r rVarE3 = r.e();
        Map map = Collections.EMPTY_MAP;
        try {
            DataObject.Verifier verifier = DataObject.Verifier.AllowEverything;
            SeosInputStream seosInputStream = new SeosInputStream(bArr, verifier);
            try {
                SeosObject object = seosInputStream.readObject();
                if (object.seosTag().tag() == 144) {
                    SeosInputStream seosInputStream2 = new SeosInputStream(object.seosData(), verifier);
                    c = (j + 65) % 128;
                    int iE = 0;
                    while (true) {
                        try {
                            SeosObject object2 = seosInputStream2.readObject();
                            if (object2 == null) {
                                seosInputStream2.close();
                                int i3 = j;
                                int i4 = i3 & 65;
                                int i5 = i4 + ((i3 ^ 65) | i4);
                                c = i5 % 128;
                                if (i5 % 2 != 0) {
                                    seosInputStream.close();
                                    int i10 = 92 / 0;
                                } else {
                                    seosInputStream.close();
                                }
                                c = (j + 103) % 128;
                                r rVarA = r.a(new e(rVarE2, rVarE3, iE, map));
                                int i11 = c;
                                int i12 = ((i11 | 77) << 1) - (i11 ^ 77);
                                j = i12 % 128;
                                if (i12 % 2 != 0) {
                                    return rVarA;
                                }
                                throw null;
                            }
                            int i13 = j;
                            int i14 = i13 & 39;
                            int i15 = (i13 ^ 39) | i14;
                            c = (((i14 | i15) << 1) - (i15 ^ i14)) % 128;
                            int iTag = object2.seosTag().tag();
                            if (iTag != 160) {
                                switch (iTag) {
                                    case 128:
                                        rVarE2 = (r) c(-736772133, new Object[]{object2.seosData()}, (int) Runtime.getRuntime().totalMemory(), new Random().nextInt(1656160736), 736772144, new Random().nextInt(800876903), (int) Process.getStartElapsedRealtime());
                                        int i16 = c;
                                        j = (((i16 & (-46)) | ((~i16) & 45)) + ((i16 & 45) << 1)) % 128;
                                        break;
                                    case 129:
                                        rVarE3 = (r) c(-736772133, new Object[]{object2.seosData()}, (int) Runtime.getRuntime().totalMemory(), new Random().nextInt(1656160736), 736772144, new Random().nextInt(800876903), (int) Process.getStartElapsedRealtime());
                                        c = (j + 13) % 128;
                                        break;
                                    case 130:
                                        iE = com.assaabloy.seos.c.j.j.e(object2.seosData());
                                        j = (c + 31) % 128;
                                        break;
                                    default:
                                        rVarE = r.e();
                                        seosInputStream2.close();
                                        seosInputStream.close();
                                        int i17 = c;
                                        int i18 = i17 & 5;
                                        int i19 = (i17 ^ 5) | i18;
                                        i = i18 ^ i19;
                                        i2 = (i19 & i18) << 1;
                                        break;
                                }
                            } else {
                                map = (Map) c(-518017503, new Object[]{object2.seosData()}, new Random().nextInt(1513566342), Thread.currentThread().getPriority(), 518017511, (int) SystemClock.elapsedRealtime(), (int) SystemClock.uptimeMillis());
                                int i20 = j;
                                int i21 = i20 & 109;
                                c = (((i20 | 109) & (~i21)) + (i21 << 1)) % 128;
                            }
                        } catch (Throwable th2) {
                            try {
                                seosInputStream2.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                        try {
                            seosInputStream.close();
                            throw th;
                        } catch (Throwable th4) {
                            th.addSuppressed(th4);
                            throw th;
                        }
                    }
                }
                int iNextInt = new Random().nextInt(500583189);
                int i22 = (-425133148) & iNextInt;
                int i23 = (~i22) & ((-425133148) | iNextInt);
                int i24 = ~iNextInt;
                int i25 = ~((i22 & i23) | (i23 ^ i22));
                int i26 = -(-(((i25 & 155320401) | (155320401 ^ i25)) * 336));
                int i27 = ((~i26) & (-1101934996)) | (1101934995 & i26);
                int i28 = (i26 & (-1101934996)) << 1;
                int i29 = (i27 ^ i28) + ((i28 & i27) << 1);
                int i30 = 1330314225 | iNextInt;
                int i31 = (i30 | (~i30)) & (~i30);
                int i32 = (-1600126972) & i31;
                int i33 = (i31 | (-1600126972)) & (~i32);
                int i34 = ((i33 & i32) | (i33 ^ i32)) * (-168);
                int i35 = (i29 ^ i34) + ((i34 & i29) << 1);
                int i36 = (iNextInt | i24) & (~iNextInt);
                int i37 = i36 & 1330314225;
                int i38 = (i36 | 1330314225) & (~i37);
                int i39 = (i38 & i37) | (i38 ^ i37);
                int i40 = (i39 | (~i39)) & (~i39);
                int i41 = -(-(((i40 & (-425133148)) | ((~i40) & (-425133148)) | (425133147 & i40)) * 168));
                int i42 = i35 & i41;
                int i43 = ((i41 | i35) & (~i42)) + (i42 << 1);
                int iMyTid = Process.myTid();
                int i44 = (-711540441) & iMyTid;
                int i45 = (~i44) & ((-711540441) | iMyTid);
                int i46 = ~iMyTid;
                int i47 = i44 | i45;
                int i48 = i47 & (-1525170654);
                int i49 = (((i47 | (-1525170654)) & (~i48)) | i48) * (-381);
                int i50 = (((-969771994) | i49) << 1) - (i49 ^ (-969771994));
                int i51 = ~((i46 & (-711540441)) | (i46 ^ (-711540441)));
                int i52 = 1350582533 & i51;
                int i53 = (i51 | 1350582533) & (~i52);
                int i54 = ((i53 & i52) | (i53 ^ i52) | 536952320) * 381;
                int i55 = i50 & i54;
                int i56 = (i55 + ((i54 ^ i50) | i55)) - (-2093564281);
                if (i43 <= (i56 ^ (-1)) + (i56 << 1)) {
                    r.e();
                    seosInputStream.close();
                    throw null;
                }
                rVarE = r.e();
                seosInputStream.close();
                int i57 = c;
                int i58 = i57 & 39;
                int i59 = -(-((i57 ^ 39) | i58));
                i = i58 & i59;
                i2 = i59 | i58;
                j = (i + i2) % 128;
                return rVarE;
            } catch (Throwable th5) {
                seosInputStream.close();
                throw th5;
            }
        } catch (IOException unused) {
            return r.e();
        }
    }

    private static /* synthetic */ Object g(Object[] objArr) {
        r rVarE;
        byte[] bArr = (byte[]) objArr[0];
        int i = c;
        int i2 = i & 19;
        int i3 = (((i | 19) & (~i2)) - (~(i2 << 1))) - 1;
        j = i3 % 128;
        if (i3 % 2 == 0) {
            int length = bArr.length;
            throw null;
        }
        if (bArr.length == 0) {
            r rVarE2 = r.e();
            int i4 = c;
            int i5 = i4 & 105;
            int i10 = (i4 ^ 105) | i5;
            j = (((i5 | i10) << 1) - (i10 ^ i5)) % 128;
            return rVarE2;
        }
        try {
            SeosInputStream seosInputStream = new SeosInputStream(bArr);
            try {
                SeosObject object = seosInputStream.readObject();
                if (object instanceof Oid) {
                    int i11 = j;
                    int i12 = (i11 & 24) + (i11 | 24);
                    c = ((i12 ^ (-1)) + (i12 << 1)) % 128;
                    rVarE = r.a((Oid) object);
                    int i13 = c;
                    j = ((-2) - (((i13 & 58) + (i13 | 58)) ^ (-1))) % 128;
                } else {
                    rVarE = r.e();
                    int i14 = c;
                    int i15 = i14 & 125;
                    j = (i15 + ((i14 ^ 125) | i15)) % 128;
                }
                seosInputStream.close();
                int i16 = j + 97;
                c = i16 % 128;
                if (i16 % 2 == 0) {
                    return rVarE;
                }
                throw null;
            } catch (Throwable th2) {
                try {
                    seosInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException unused) {
            return r.e();
        }
    }

    private static /* synthetic */ Object i(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i = c + 31;
        j = i % 128;
        int i2 = i % 2;
        Map<String, com.assaabloy.seos.c.j.a> map = eVar.e;
        if (i2 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0051 A[PHI: r3
  0x0051: PHI (r3v9 com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.j.d.c$a>) = 
  (r3v8 com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.j.d.c$a>)
  (r3v17 com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.j.d.c$a>)
 binds: [B:11:0x004f, B:8:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x0066  */
    /* JADX WARN: Code duplicated, block: B:17:0x0072  */
    /* JADX WARN: Code duplicated, block: B:22:0x0099  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:33:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0106  */
    /* JADX WARN: Code duplicated, block: B:46:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c7 A[SYNTHETIC] */
    private static /* synthetic */ Object j(Object[] objArr) throws Throwable {
        r<com.assaabloy.seos.c.j.d.c.a> rVarD;
        int i;
        String str;
        r<com.assaabloy.seos.c.j.d.c.a> rVarD2;
        Map map;
        int i2;
        int i3;
        byte[] bArr = (byte[]) objArr[0];
        HashMap map2 = new HashMap();
        int length = bArr.length;
        int i4 = j;
        int i5 = ((i4 ^ 73) | (i4 & 73)) << 1;
        int i10 = -(((~i4) & 73) | (i4 & (-74)));
        c = (((i5 | i10) << 1) - (i10 ^ i5)) % 128;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                Map mapUnmodifiableMap = Collections.unmodifiableMap(map2);
                int i12 = j;
                int i13 = ((i12 | 85) << 1) - (i12 ^ 85);
                c = i13 % 128;
                if (i13 % 2 == 0) {
                    return mapUnmodifiableMap;
                }
                throw null;
            }
            int i14 = c;
            int i15 = ((i14 | 29) << 1) - (i14 ^ 29);
            j = i15 % 128;
            if (i15 % 2 == 0) {
                rVarD = com.assaabloy.seos.c.j.d.c.d(bArr, i11);
                int i16 = 40 / 0;
                if (rVarD.b()) {
                    int i17 = j;
                    i = (((i17 & (-36)) | ((~i17) & 35)) - (~((i17 & 35) << 1))) - 1;
                    c = i % 128;
                    if (i % 2 != 0) {
                        if (rVarD.c().d != 1) {
                        }
                        com.assaabloy.seos.c.j.d.c.a aVarC = rVarD.c();
                        int i18 = aVarC.e;
                        str = new String(bArr, aVarC.b, aVarC.a);
                        rVarD2 = com.assaabloy.seos.c.j.d.c.d(bArr, i18);
                        if (rVarD2.b()) {
                            int i19 = j;
                            int i20 = i19 & 57;
                            int i21 = (i19 | 57) & (~i20);
                            int i22 = -(-(i20 << 1));
                            i3 = ((i21 | i22) << 1) - (i21 ^ i22);
                            c = i3 % 128;
                            if (i3 % 2 != 0) {
                                if (rVarD2.c().d != 5) {
                                    com.assaabloy.seos.c.j.d.c.a aVarC2 = rVarD2.c();
                                    map2.put(str, new com.assaabloy.seos.c.j.a(Arrays.copyOfRange(bArr, aVarC2.b, aVarC2.e)));
                                    i11 = aVarC2.e;
                                    int i23 = c;
                                    int i24 = i23 | 55;
                                    int i25 = i24 << 1;
                                    int i26 = -((~(i23 & 55)) & i24);
                                    j = (((i25 | i26) << 1) - (i26 ^ i25)) % 128;
                                }
                            } else if (rVarD2.c().d != 2) {
                                com.assaabloy.seos.c.j.d.c.a aVarC3 = rVarD2.c();
                                map2.put(str, new com.assaabloy.seos.c.j.a(Arrays.copyOfRange(bArr, aVarC3.b, aVarC3.e)));
                                i11 = aVarC3.e;
                                int i27 = c;
                                int i28 = i27 | 55;
                                int i29 = i28 << 1;
                                int i210 = -((~(i27 & 55)) & i28);
                                j = (((i29 | i210) << 1) - (i210 ^ i29)) % 128;
                            }
                        }
                        map = Collections.EMPTY_MAP;
                        int i30 = c;
                        i2 = (i30 & 63) + (i30 | 63);
                        j = i2 % 128;
                        if (i2 % 2 != 0) {
                            return map;
                        }
                        throw null;
                    }
                    if (rVarD.c().d != 1) {
                    }
                    com.assaabloy.seos.c.j.d.c.a aVarC4 = rVarD.c();
                    int i110 = aVarC4.e;
                    str = new String(bArr, aVarC4.b, aVarC4.a);
                    rVarD2 = com.assaabloy.seos.c.j.d.c.d(bArr, i110);
                    if (rVarD2.b()) {
                        int i111 = j;
                        int i211 = i111 & 57;
                        int i212 = (i111 | 57) & (~i211);
                        int i213 = -(-(i211 << 1));
                        i3 = ((i212 | i213) << 1) - (i212 ^ i213);
                        c = i3 % 128;
                        if (i3 % 2 != 0) {
                            if (rVarD2.c().d != 5) {
                                com.assaabloy.seos.c.j.d.c.a aVarC5 = rVarD2.c();
                                map2.put(str, new com.assaabloy.seos.c.j.a(Arrays.copyOfRange(bArr, aVarC5.b, aVarC5.e)));
                                i11 = aVarC5.e;
                                int i214 = c;
                                int i215 = i214 | 55;
                                int i216 = i215 << 1;
                                int i217 = -((~(i214 & 55)) & i215);
                                j = (((i216 | i217) << 1) - (i217 ^ i216)) % 128;
                            }
                        } else if (rVarD2.c().d != 2) {
                            com.assaabloy.seos.c.j.d.c.a aVarC6 = rVarD2.c();
                            map2.put(str, new com.assaabloy.seos.c.j.a(Arrays.copyOfRange(bArr, aVarC6.b, aVarC6.e)));
                            i11 = aVarC6.e;
                            int i218 = c;
                            int i219 = i218 | 55;
                            int i2110 = i219 << 1;
                            int i2111 = -((~(i218 & 55)) & i219);
                            j = (((i2110 | i2111) << 1) - (i2111 ^ i2110)) % 128;
                        }
                    }
                    map = Collections.EMPTY_MAP;
                    int i31 = c;
                    i2 = (i31 & 63) + (i31 | 63);
                    j = i2 % 128;
                    if (i2 % 2 != 0) {
                        return map;
                    }
                    throw null;
                }
            } else {
                rVarD = com.assaabloy.seos.c.j.d.c.d(bArr, i11);
                if (rVarD.b()) {
                    int i112 = j;
                    i = (((i112 & (-36)) | ((~i112) & 35)) - (~((i112 & 35) << 1))) - 1;
                    c = i % 128;
                    if (i % 2 != 0) {
                        if (rVarD.c().d != 1) {
                        }
                        com.assaabloy.seos.c.j.d.c.a aVarC7 = rVarD.c();
                        int i113 = aVarC7.e;
                        str = new String(bArr, aVarC7.b, aVarC7.a);
                        rVarD2 = com.assaabloy.seos.c.j.d.c.d(bArr, i113);
                        if (rVarD2.b()) {
                            int i114 = j;
                            int i2112 = i114 & 57;
                            int i2113 = (i114 | 57) & (~i2112);
                            int i2114 = -(-(i2112 << 1));
                            i3 = ((i2113 | i2114) << 1) - (i2113 ^ i2114);
                            c = i3 % 128;
                            if (i3 % 2 != 0) {
                                if (rVarD2.c().d != 5) {
                                    com.assaabloy.seos.c.j.d.c.a aVarC8 = rVarD2.c();
                                    map2.put(str, new com.assaabloy.seos.c.j.a(Arrays.copyOfRange(bArr, aVarC8.b, aVarC8.e)));
                                    i11 = aVarC8.e;
                                    int i2115 = c;
                                    int i2116 = i2115 | 55;
                                    int i2117 = i2116 << 1;
                                    int i2118 = -((~(i2115 & 55)) & i2116);
                                    j = (((i2117 | i2118) << 1) - (i2118 ^ i2117)) % 128;
                                }
                            } else if (rVarD2.c().d != 2) {
                                com.assaabloy.seos.c.j.d.c.a aVarC9 = rVarD2.c();
                                map2.put(str, new com.assaabloy.seos.c.j.a(Arrays.copyOfRange(bArr, aVarC9.b, aVarC9.e)));
                                i11 = aVarC9.e;
                                int i2119 = c;
                                int i21110 = i2119 | 55;
                                int i21111 = i21110 << 1;
                                int i21112 = -((~(i2119 & 55)) & i21110);
                                j = (((i21111 | i21112) << 1) - (i21112 ^ i21111)) % 128;
                            }
                        }
                        map = Collections.EMPTY_MAP;
                        int i32 = c;
                        i2 = (i32 & 63) + (i32 | 63);
                        j = i2 % 128;
                        if (i2 % 2 != 0) {
                            return map;
                        }
                        throw null;
                    }
                    if (rVarD.c().d != 1) {
                    }
                    com.assaabloy.seos.c.j.d.c.a aVarC10 = rVarD.c();
                    int i115 = aVarC10.e;
                    str = new String(bArr, aVarC10.b, aVarC10.a);
                    rVarD2 = com.assaabloy.seos.c.j.d.c.d(bArr, i115);
                    if (rVarD2.b()) {
                        int i116 = j;
                        int i21113 = i116 & 57;
                        int i21114 = (i116 | 57) & (~i21113);
                        int i21115 = -(-(i21113 << 1));
                        i3 = ((i21114 | i21115) << 1) - (i21114 ^ i21115);
                        c = i3 % 128;
                        if (i3 % 2 != 0) {
                            if (rVarD2.c().d != 5) {
                                com.assaabloy.seos.c.j.d.c.a aVarC11 = rVarD2.c();
                                map2.put(str, new com.assaabloy.seos.c.j.a(Arrays.copyOfRange(bArr, aVarC11.b, aVarC11.e)));
                                i11 = aVarC11.e;
                                int i21116 = c;
                                int i21117 = i21116 | 55;
                                int i21118 = i21117 << 1;
                                int i21119 = -((~(i21116 & 55)) & i21117);
                                j = (((i21118 | i21119) << 1) - (i21119 ^ i21118)) % 128;
                            }
                        } else if (rVarD2.c().d != 2) {
                            com.assaabloy.seos.c.j.d.c.a aVarC12 = rVarD2.c();
                            map2.put(str, new com.assaabloy.seos.c.j.a(Arrays.copyOfRange(bArr, aVarC12.b, aVarC12.e)));
                            i11 = aVarC12.e;
                            int i211110 = c;
                            int i211111 = i211110 | 55;
                            int i211112 = i211111 << 1;
                            int i211113 = -((~(i211110 & 55)) & i211111);
                            j = (((i211112 | i211113) << 1) - (i211113 ^ i211112)) % 128;
                        }
                    }
                    map = Collections.EMPTY_MAP;
                    int i33 = c;
                    i2 = (i33 & 63) + (i33 | 63);
                    j = i2 % 128;
                    if (i2 % 2 != 0) {
                        return map;
                    }
                    throw null;
                }
            }
            Map map3 = Collections.EMPTY_MAP;
            int i34 = j + 43;
            c = i34 % 128;
            if (i34 % 2 == 0) {
                return map3;
            }
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        Object[] objArr = {this, obj};
        int iMyUid = Process.myUid();
        int iNextInt = new Random().nextInt(1951087127);
        return ((Boolean) c(810164727, objArr, new Random().nextInt(973413160), (int) Thread.currentThread().getId(), -810164726, iMyUid, iNextInt)).booleanValue();
    }

    public final int hashCode() {
        Object[] objArr = {this};
        int iMyPid = Process.myPid();
        int iActiveCount = Thread.activeCount();
        return ((Integer) c(773007067, objArr, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), -773007062, iMyPid, iActiveCount)).intValue();
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i = j;
        int i2 = i & 5;
        int i3 = ((i ^ 5) | i2) << 1;
        int i4 = -((i | 5) & (~i2));
        int i5 = ((i3 ^ i4) + ((i4 & i3) << 1)) % 128;
        c = i5;
        r<Oid> rVar = eVar.d;
        int i10 = i5 & 107;
        int i11 = -(-((i5 ^ 107) | i10));
        int i12 = ((i10 | i11) << 1) - (i10 ^ i11);
        j = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 64 / 0;
        }
        return rVar;
    }

    public static /* synthetic */ Object c(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) throws IOException {
        Object objA;
        int i11 = ~((~i) | i4 | i5);
        int i12 = ~((~i4) | i);
        int i13 = ~i5;
        int i14 = i12 | (~(i13 | i));
        int i15 = ~(i13 | i4);
        int i16 = i + i4 + i10 + ((-1568348280) * i3) + (1617068012 * i2);
        int i17 = i16 * i16;
        int i18 = (i * (-973781596)) + 539565670 + (i4 * (-973779706)) + (i11 * 945) + (i14 * (-945)) + (i15 * 945) + ((-973780651) * i10) + (424585256 * i3) + (537576796 * i2) + (i17 * 1078394880);
        switch ((((-430874860) * i) - 739508224) + (1544986862 * i4) + (i11 * 987930861) + ((-987930861) * i14) + (987930861 * i15) + (557056000 * i10) + ((-1885339648) * i3) + (1743781888 * i2) + (858456064 * i17) + (i18 * i18 * 192741376)) {
            case 1:
                return e(objArr);
            case 2:
                return c(objArr);
            case 3:
                return a(objArr);
            case 4:
                Map map = (Map) objArr[0];
                j = (c + 55) % 128;
                com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime());
                Iterator it = map.entrySet().iterator();
                c = (j + 15) % 128;
                while (it.hasNext()) {
                    int i19 = c;
                    int i20 = i19 & 117;
                    int i21 = (i19 | 117) & (~i20);
                    int i22 = i20 << 1;
                    int i23 = (i21 ^ i22) + ((i21 & i22) << 1);
                    j = i23 % 128;
                    if (i23 % 2 == 0) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Object[] objArr2 = {(com.assaabloy.seos.c.j.a) entry.getValue()};
                        objA = com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{dVar, 5, (byte[]) com.assaabloy.seos.c.j.a.d(Thread.currentThread().getPriority(), 994802333, (int) Thread.currentThread().getId(), -994802332, (int) SystemClock.elapsedRealtime(), objArr2, Process.myUid())}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis());
                    } else {
                        Map.Entry entry2 = (Map.Entry) it.next();
                        Object[] objArr3 = {(com.assaabloy.seos.c.j.a) entry2.getValue()};
                        objA = com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{dVar, 2, (byte[]) com.assaabloy.seos.c.j.a.d(Thread.currentThread().getPriority(), 994802333, (int) Thread.currentThread().getId(), -994802332, (int) SystemClock.elapsedRealtime(), objArr3, Process.myUid())}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis());
                    }
                }
                byte[] bArr = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{dVar}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
                int i24 = j;
                int i25 = (i24 & (-34)) | ((~i24) & 33);
                int i26 = (33 & i24) << 1;
                c = ((i25 ^ i26) + ((i26 & i25) << 1)) % 128;
                return bArr;
            case 5:
                return b(objArr);
            case 6:
                e eVar = (e) objArr[0];
                int i27 = j;
                c = (((i27 | 81) << 1) - (i27 ^ 81)) % 128;
                r<Oid> rVar = eVar.b;
                int i28 = (i27 | 33) << 1;
                int i29 = -(33 ^ i27);
                c = ((i28 ^ i29) + ((i29 & i28) << 1)) % 128;
                return rVar;
            case 7:
                e eVar2 = (e) objArr[0];
                String str = (String) objArr[1];
                int i30 = c;
                int i31 = (i30 & (-64)) | ((~i30) & 63);
                int i32 = -(-((i30 & 63) << 1));
                j = ((i31 ^ i32) + ((i32 & i31) << 1)) % 128;
                r rVarC = r.e(eVar2.e.get(str)).c(new n() { // from class: com.assaabloy.seos.c.c.l
                    @Override // com.assaabloy.seos.c.j.n
                    public final Object apply(Object obj) {
                        return ((com.assaabloy.seos.c.j.a) obj).d();
                    }
                });
                int i33 = c;
                int i34 = i33 ^ 63;
                int i35 = -(-((i33 & 63) << 1));
                j = (((i34 | i35) << 1) - (i35 ^ i34)) % 128;
                return rVarC;
            case 8:
                return j(objArr);
            case 9:
                e eVar3 = (e) objArr[0];
                int i36 = c;
                int i37 = i36 & 123;
                int i38 = (i36 ^ 123) | i37;
                j = (((i37 | i38) << 1) - (i37 ^ i38)) % 128;
                int i39 = eVar3.a;
                int i40 = (i36 & (-22)) | ((~i36) & 21);
                int i41 = -(-((i36 & 21) << 1));
                j = (((i40 | i41) << 1) - (i41 ^ i40)) % 128;
                return Integer.valueOf(i39);
            case 10:
                e eVar4 = (e) objArr[0];
                String str2 = (String) objArr[1];
                byte[] bArr2 = (byte[]) objArr[2];
                HashMap map2 = new HashMap(eVar4.e);
                map2.put(str2, new com.assaabloy.seos.c.j.a(bArr2));
                e eVar5 = new e(eVar4.b, eVar4.d, eVar4.a, map2);
                int i42 = j;
                int i43 = ((i42 ^ 47) | (i42 & 47)) << 1;
                int i44 = -(((~i42) & 47) | (i42 & (-48)));
                c = ((i43 ^ i44) + ((i44 & i43) << 1)) % 128;
                return eVar5;
            case 11:
                return g(objArr);
            case 12:
                e eVar6 = (e) objArr[0];
                j = (c + 109) % 128;
                byte[] bArr3 = (byte[]) c(351297700, new Object[]{eVar6.b}, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), -351297700, (int) Process.getStartUptimeMillis(), (int) SystemClock.elapsedRealtime());
                byte[] bArr4 = (byte[]) c(351297700, new Object[]{eVar6.d}, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), -351297700, (int) Process.getStartUptimeMillis(), (int) SystemClock.elapsedRealtime());
                com.assaabloy.seos.c.j.a.d dVar2 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), 128, bArr3}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis()), 129, bArr4}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis()), 130, com.assaabloy.seos.c.j.j.d((short) eVar6.a)}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis());
                if (eVar6.e.size() > 0) {
                    int i45 = j;
                    c = ((i45 ^ 53) + ((i45 & 53) << 1)) % 128;
                    c = (j + 37) % 128;
                }
                byte[] bArr5 = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), 144, dVar2}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
                int i46 = j;
                int i47 = i46 & 69;
                int i48 = (i46 ^ 69) | i47;
                c = (((i47 | i48) << 1) - (i48 ^ i47)) % 128;
                return bArr5;
            case 13:
                return f(objArr);
            case 14:
                return i(objArr);
            default:
                return d(objArr);
        }
    }

    public final r<Oid> d() {
        Object[] objArr = {this};
        int priority = Thread.currentThread().getPriority();
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return (r) c(128340139, objArr, (int) Process.getStartUptimeMillis(), Process.myTid(), -128340133, priority, iElapsedRealtime);
    }

    private static byte[] a(r<Oid> rVar) {
        Object[] objArr = {rVar};
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return (byte[]) c(351297700, objArr, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), -351297700, startUptimeMillis, iElapsedRealtime);
    }

    private static r<Oid> a(byte[] bArr) {
        Object[] objArr = {bArr};
        int iNextInt = new Random().nextInt(800876903);
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        return (r) c(-736772133, objArr, (int) Runtime.getRuntime().totalMemory(), new Random().nextInt(1656160736), 736772144, iNextInt, startElapsedRealtime);
    }

    public final byte[] a() {
        Object[] objArr = {this};
        int iMyUid = Process.myUid();
        int iNextInt = new Random().nextInt(657015675);
        return (byte[]) c(-1759519827, objArr, (int) Thread.currentThread().getId(), (int) Runtime.getRuntime().freeMemory(), 1759519839, iMyUid, iNextInt);
    }

    private static Map<String, com.assaabloy.seos.c.j.a> b(byte[] bArr) {
        Object[] objArr = {bArr};
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        return (Map) c(-518017503, objArr, new Random().nextInt(1513566342), Thread.currentThread().getPriority(), 518017511, iElapsedRealtime, iUptimeMillis);
    }

    private static byte[] b(Map<String, com.assaabloy.seos.c.j.a> map) {
        Object[] objArr = {map};
        int iNextInt = new Random().nextInt();
        int iNextInt2 = new Random().nextInt(1444983630);
        return (byte[]) c(-304684415, objArr, (int) Process.getElapsedCpuTime(), (int) Process.getStartUptimeMillis(), 304684419, iNextInt, iNextInt2);
    }

    public final e b(String str, byte[] bArr) {
        Object[] objArr = {this, str, bArr};
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        return (e) c(1862283666, objArr, Process.myPid(), (int) Process.getElapsedCpuTime(), -1862283656, iFreeMemory, elapsedCpuTime);
    }

    public final Map<String, com.assaabloy.seos.c.j.a> b() {
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        return (Map) c(1903277903, new Object[]{this}, (int) Process.getStartUptimeMillis(), (int) Process.getElapsedCpuTime(), -1903277889, iElapsedRealtime, elapsedCpuTime);
    }

    public static r<e> e(byte[] bArr) {
        Object[] objArr = {bArr};
        int id = (int) Thread.currentThread().getId();
        int iActiveCount = Thread.activeCount();
        return (r) c(1221607023, objArr, (int) Runtime.getRuntime().freeMemory(), (int) Runtime.getRuntime().maxMemory(), -1221607010, id, iActiveCount);
    }

    public final r<byte[]> e(String str) {
        Object[] objArr = {this, str};
        int priority = Thread.currentThread().getPriority();
        int iMyPid = Process.myPid();
        return (r) c(-1046370390, objArr, Process.myUid(), Thread.currentThread().getPriority(), 1046370397, priority, iMyPid);
    }

    public final r<Oid> e() {
        Object[] objArr = {this};
        int id = (int) Thread.currentThread().getId();
        int iMyTid = Process.myTid();
        return (r) c(-2122087176, objArr, (int) Process.getStartUptimeMillis(), (int) Process.getStartElapsedRealtime(), 2122087179, id, iMyTid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] c(Object obj) {
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        int iMyUid = Process.myUid();
        return (byte[]) c(-412218403, new Object[]{obj}, (int) Process.getStartElapsedRealtime(), (int) SystemClock.elapsedRealtime(), 412218405, elapsedCpuTime, iMyUid);
    }

    public final int c() {
        Object[] objArr = {this};
        int i = (int) Runtime.getRuntime().totalMemory();
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return ((Integer) c(-1595065451, objArr, (int) Runtime.getRuntime().maxMemory(), (int) Runtime.getRuntime().totalMemory(), 1595065460, i, iElapsedRealtime)).intValue();
    }
}
