package com.assaabloy.seos.c.b;

import android.os.Process;
import android.os.SystemClock;
import com.assaabloy.seos.access.domain.AdfChangedFlag;
import com.assaabloy.seos.access.domain.AuthenticationInfo;
import com.assaabloy.seos.access.domain.EndpointParameters;
import com.assaabloy.seos.access.domain.LastAccessedDisabledAdf;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SeosTag;
import java.io.IOException;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class o {
    private static int b = 0;
    private static int e = 1;

    public interface c {
        default byte[] a(com.assaabloy.seos.c.g gVar, l.a aVar) {
            Object[] objArr = {execute(gVar), com.assaabloy.seos.c.j.p.e(aVar.d), Integer.valueOf(aVar.c)};
            int i = (int) Runtime.getRuntime().totalMemory();
            int iMyTid = Process.myTid();
            return (byte[]) l.a(-546456763, Process.myTid(), objArr, Process.myPid(), 546456763, i, iMyTid);
        }

        byte[] execute(com.assaabloy.seos.c.g gVar);
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        final com.assaabloy.seos.c.g gVar = (com.assaabloy.seos.c.g) objArr[0];
        int i = e;
        int i2 = i & 99;
        int i3 = (i | 99) & (~i2);
        int i4 = i2 << 1;
        int i5 = (i3 & i4) + (i3 | i4);
        b = i5 % 128;
        if (i5 % 2 == 0) {
            Object[] objArr2 = {gVar.n()};
            int priority = Thread.currentThread().getPriority();
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            return (byte[]) ((com.assaabloy.seos.c.j.r) com.assaabloy.seos.c.c.e.c(128340139, objArr2, (int) Process.getStartUptimeMillis(), Process.myTid(), -128340133, priority, iElapsedRealtime)).e(new com.assaabloy.seos.c.j.s() { // from class: com.assaabloy.seos.c.b.v0
                @Override // com.assaabloy.seos.c.j.s
                public final boolean test(Object obj) {
                    return gVar.e((Oid) obj);
                }
            }).c(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.b.w0
                @Override // com.assaabloy.seos.c.j.n
                public final Object apply(Object obj) {
                    return o.c((Oid) obj);
                }
            }).c(com.assaabloy.seos.c.j.f.c);
        }
        Object[] objArr3 = {gVar.n()};
        int priority2 = Thread.currentThread().getPriority();
        int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
        int i10 = 94 / 0;
        return (byte[]) ((com.assaabloy.seos.c.j.r) com.assaabloy.seos.c.c.e.c(128340139, objArr3, (int) Process.getStartUptimeMillis(), Process.myTid(), -128340133, priority2, iElapsedRealtime2)).e(new com.assaabloy.seos.c.j.s() { // from class: com.assaabloy.seos.c.b.v0
            @Override // com.assaabloy.seos.c.j.s
            public final boolean test(Object obj) {
                return gVar.e((Oid) obj);
            }
        }).c(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.b.w0
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return o.c((Oid) obj);
            }
        }).c(com.assaabloy.seos.c.j.f.c);
    }

    private static /* synthetic */ Object d(Object[] objArr) throws Throwable {
        final com.assaabloy.seos.c.g gVar = (com.assaabloy.seos.c.g) objArr[0];
        int i = b;
        int i2 = ((i ^ 15) | (i & 15)) << 1;
        int i3 = -(((~i) & 15) | (i & (-16)));
        e = (((i2 | i3) << 1) - (i3 ^ i2)) % 128;
        com.assaabloy.seos.c.c.e eVarN = gVar.n();
        int id = (int) Thread.currentThread().getId();
        int iMyTid = Process.myTid();
        com.assaabloy.seos.c.j.r rVarE = ((com.assaabloy.seos.c.j.r) com.assaabloy.seos.c.c.e.c(-2122087176, new Object[]{eVarN}, (int) Process.getStartUptimeMillis(), (int) Process.getStartElapsedRealtime(), 2122087179, id, iMyTid)).e(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.b.x0
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return o.c(gVar, (Oid) obj);
            }
        });
        int i4 = (int) Runtime.getRuntime().totalMemory();
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        byte[] bArrD = com.assaabloy.seos.c.j.j.d((short) ((Integer) com.assaabloy.seos.c.c.e.c(-1595065451, new Object[]{eVarN}, (int) Runtime.getRuntime().maxMemory(), (int) Runtime.getRuntime().totalMemory(), 1595065460, i4, iElapsedRealtime)).intValue());
        int priority = Thread.currentThread().getPriority();
        final com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority, Process.myUid(), (int) Process.getStartElapsedRealtime());
        Object[] objArr2 = {rVarE, new com.assaabloy.seos.c.j.h() { // from class: com.assaabloy.seos.c.b.y0
            @Override // com.assaabloy.seos.c.j.h
            public final void accept(Object obj) throws IOException {
                o.a(dVar, (com.assaabloy.seos.c.d.a) obj);
            }
        }};
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        com.assaabloy.seos.c.j.r.c((int) SystemClock.uptimeMillis(), 1545912277, (int) Process.getElapsedCpuTime(), objArr2, -1545912276, (int) Runtime.getRuntime().freeMemory(), iFreeMemory);
        int id2 = (int) Thread.currentThread().getId();
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        Object[] objArr3 = {rVarE.e(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.b.z0
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return ((com.assaabloy.seos.c.d.a) obj).e();
            }
        }), new com.assaabloy.seos.c.j.h() { // from class: com.assaabloy.seos.c.b.a1
            @Override // com.assaabloy.seos.c.j.h
            public final void accept(Object obj) throws IOException {
                o.c(dVar, (byte[]) obj);
            }
        }};
        int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
        com.assaabloy.seos.c.j.r.c((int) SystemClock.uptimeMillis(), 1545912277, (int) Process.getElapsedCpuTime(), objArr3, -1545912276, (int) Runtime.getRuntime().freeMemory(), iFreeMemory2);
        Object[] objArr4 = {dVar};
        int iFreeMemory3 = (int) Runtime.getRuntime().freeMemory();
        byte[] bArr = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), objArr4, 1453502828, -1453502824, iFreeMemory3, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        int i5 = e;
        int i10 = (i5 & 113) + (i5 | 113);
        b = i10 % 128;
        if (i10 % 2 == 0) {
            return bArr;
        }
        throw null;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        com.assaabloy.seos.c.j.r rVarA;
        SeosTag seosTag = (SeosTag) objArr[0];
        int i = b;
        int i2 = i & 79;
        int i3 = ((i ^ 79) | i2) << 1;
        int i4 = -((i | 79) & (~i2));
        e = ((i3 & i4) + (i4 | i3)) % 128;
        if (seosTag.equals(LastAccessedDisabledAdf.LAST_ACCESSED_DISABLED_ADF_TAG)) {
            int i5 = e;
            int i10 = (i5 ^ 19) + ((i5 & 19) << 1);
            b = i10 % 128;
            if (i10 % 2 != 0) {
                rVarA = com.assaabloy.seos.c.j.r.a(new c() { // from class: com.assaabloy.seos.c.b.s0
                    @Override // com.assaabloy.seos.c.b.o.c
                    public final byte[] execute(com.assaabloy.seos.c.g gVar) {
                        return o.d(gVar);
                    }
                });
                int i11 = 62 / 0;
            } else {
                rVarA = com.assaabloy.seos.c.j.r.a(new c() { // from class: com.assaabloy.seos.c.b.s0
                    @Override // com.assaabloy.seos.c.b.o.c
                    public final byte[] execute(com.assaabloy.seos.c.g gVar) {
                        return o.d(gVar);
                    }
                });
            }
            int i12 = b;
            e = ((i12 & 43) + (i12 | 43)) % 128;
            return rVarA;
        }
        if (seosTag.equals(EndpointParameters.ENDPOINT_PARAM_TAG)) {
            int i13 = e;
            int i14 = i13 & 81;
            int i15 = (i13 | 81) & (~i14);
            int i16 = -(-(i14 << 1));
            b = ((i15 & i16) + (i15 | i16)) % 128;
            com.assaabloy.seos.c.j.r rVarA2 = com.assaabloy.seos.c.j.r.a(new c() { // from class: com.assaabloy.seos.c.b.t0
                @Override // com.assaabloy.seos.c.b.o.c
                public final byte[] execute(com.assaabloy.seos.c.g gVar) {
                    return o.c(gVar);
                }
            });
            int i17 = b;
            int i18 = i17 & 21;
            int i19 = -(-((i17 ^ 21) | i18));
            e = ((i18 ^ i19) + ((i19 & i18) << 1)) % 128;
            return rVarA2;
        }
        if (!seosTag.equals(AuthenticationInfo.AUTHENTICATION_INFO_TAG)) {
            com.assaabloy.seos.c.j.r rVarE = com.assaabloy.seos.c.j.r.e();
            int i20 = b;
            int i21 = ((i20 ^ 39) | (i20 & 39)) << 1;
            int i22 = -((39 & (~i20)) | (i20 & (-40)));
            e = ((i21 & i22) + (i22 | i21)) % 128;
            return rVarE;
        }
        int i23 = e;
        int i24 = ((i23 ^ 39) | (i23 & 39)) << 1;
        int i25 = -(((~i23) & 39) | (i23 & (-40)));
        int i26 = (i24 ^ i25) + ((i25 & i24) << 1);
        b = i26 % 128;
        if (i26 % 2 == 0) {
            return com.assaabloy.seos.c.j.r.a(new c() { // from class: com.assaabloy.seos.c.b.u0
                @Override // com.assaabloy.seos.c.b.o.c
                public final byte[] execute(com.assaabloy.seos.c.g gVar) {
                    return o.e(gVar);
                }
            });
        }
        com.assaabloy.seos.c.j.r.a(new c() { // from class: com.assaabloy.seos.c.b.u0
            @Override // com.assaabloy.seos.c.b.o.c
            public final byte[] execute(com.assaabloy.seos.c.g gVar) {
                return o.e(gVar);
            }
        });
        throw null;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        com.assaabloy.seos.c.g gVar = (com.assaabloy.seos.c.g) objArr[0];
        Oid oid = (Oid) objArr[1];
        int i = b;
        int i2 = i ^ 77;
        int i3 = (i & 77) << 1;
        int i4 = ((i2 | i3) << 1) - (i3 ^ i2);
        e = i4 % 128;
        int i5 = i4 % 2;
        byte[] bArrSeosData = oid.seosData();
        if (i5 != 0) {
            return gVar.e(bArrSeosData);
        }
        gVar.e(bArrSeosData);
        throw null;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        SystemClock.elapsedRealtime();
        SystemClock.uptimeMillis();
        Object[] objArr2 = {dVar, Integer.valueOf(AdfChangedFlag.ADF_CHANGED_FLAG.tag()), bArr};
        int id = (int) Thread.currentThread().getId();
        int i = e;
        int i2 = ((i ^ 91) | (i & 91)) << 1;
        int i3 = -(((~i) & 91) | (i & (-92)));
        int i4 = (i2 ^ i3) + ((i3 & i2) << 1);
        b = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public static /* synthetic */ Object a(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) throws IOException {
        Object objA;
        int i11 = ~i4;
        int i12 = ~((~i5) | i11);
        int i13 = ~(i11 | i3);
        int i14 = i12 | i13;
        int i15 = i13 | i5;
        int i16 = ~(i11 | i5);
        int i17 = i4 + i5 + i2 + (1577873432 * i10) + (977123338 * i);
        int i18 = i17 * i17;
        int i19 = (i4 * (-1177406726)) + 1326046462 + (i5 * (-1177405720)) + (i14 * 503) + (i15 * (-503)) + (i16 * 503) + ((-1177406223) * i2) + (1546282648 * i10) + ((-1884272278) * i) + (i18 * 70909952);
        switch ((((-1026819430) * i4) - 865599488) + ((-647756440) * i5) + (i14 * 189531495) + ((-189531495) * i15) + (189531495 * i16) + ((-837287936) * i2) + ((-767557632) * i10) + (1290797056 * i) + ((-539361280) * i18) + (i19 * i19 * 451280896)) {
            case 1:
                return e(objArr);
            case 2:
                com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) objArr[0];
                com.assaabloy.seos.c.d.a aVar = (com.assaabloy.seos.c.d.a) objArr[1];
                int i20 = b;
                int i21 = i20 & 111;
                int i22 = -(-((i20 ^ 111) | i21));
                int i23 = (i21 ^ i22) + ((i22 & i21) << 1);
                e = i23 % 128;
                int i24 = i23 % 2;
                byte[] bArrSeosData = aVar.oid().seosData();
                if (i24 == 0) {
                    objA = com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{dVar, 5, bArrSeosData}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis());
                } else {
                    objA = com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{dVar, 6, bArrSeosData}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis());
                }
                e = (b + 43) % 128;
                return null;
            case 3:
                return c(objArr);
            case 4:
                Oid oid = (Oid) objArr[0];
                int i25 = e;
                int i26 = i25 ^ 95;
                int i27 = (((i25 & 95) | i26) << 1) - i26;
                b = i27 % 128;
                if (i27 % 2 != 0) {
                    return (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), 19, oid.seosData()}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
                }
                return (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), 6, oid.seosData()}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
            case 5:
                int i28 = b;
                e = (((i28 | 105) << 1) - (i28 ^ 105)) % 128;
                com.assaabloy.seos.c.j.a.d dVar2 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime());
                byte[] bArr = com.assaabloy.seos.c.j.f.c;
                byte[] bArr2 = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{dVar2, 4, bArr}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis()), 4, bArr}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis()), 4, new byte[]{1}}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis()), 4, (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), new byte[]{16, 122}}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), new byte[]{16, 122}}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), new byte[]{16, 122}}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), new byte[]{2, 2}}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), new byte[]{15, -29, -45, -94}}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), new byte[2]}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), new byte[2]}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), new byte[2]}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), new byte[2]}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), new byte[2]}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory())}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
                int i29 = b;
                int i30 = ((i29 ^ 3) | (i29 & 3)) << 1;
                int i31 = -(((~i29) & 3) | (i29 & (-4)));
                e = ((i30 ^ i31) + ((i31 & i30) << 1)) % 128;
                return bArr2;
            case 6:
                return d(objArr);
            case 7:
                return a(objArr);
            default:
                return b(objArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] c(Oid oid) {
        Object[] objArr = {oid};
        int id = (int) Thread.currentThread().getId();
        return (byte[]) a((int) Process.getStartUptimeMillis(), objArr, Process.myUid(), id, -978056940, 978056944, Process.myPid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.assaabloy.seos.c.j.r c(com.assaabloy.seos.c.g gVar, Oid oid) {
        Object[] objArr = {gVar, oid};
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        return (com.assaabloy.seos.c.j.r) a((int) Runtime.getRuntime().totalMemory(), objArr, (int) Runtime.getRuntime().freeMemory(), iFreeMemory, -1468104983, 1468104990, (int) Runtime.getRuntime().freeMemory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(com.assaabloy.seos.c.j.a.d dVar, byte[] bArr) throws IOException {
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        a((int) Process.getStartUptimeMillis(), new Object[]{dVar, bArr}, Thread.activeCount(), startElapsedRealtime, 1582334811, -1582334811, (int) Process.getElapsedCpuTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] c(com.assaabloy.seos.c.g gVar) {
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int iMyTid = Process.myTid();
        int iMyTid2 = Process.myTid();
        return (byte[]) a(Process.myUid(), new Object[]{gVar}, iMyTid, iUptimeMillis, -420079746, 420079751, iMyTid2);
    }

    public static com.assaabloy.seos.c.j.r<c> c(SeosTag seosTag) {
        Object[] objArr = {seosTag};
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return (com.assaabloy.seos.c.j.r) a((int) Process.getStartUptimeMillis(), objArr, (int) Runtime.getRuntime().totalMemory(), iElapsedRealtime, 620825982, -620825981, (int) SystemClock.uptimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] d(com.assaabloy.seos.c.g gVar) {
        Object[] objArr = {gVar};
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        return (byte[]) a((int) Runtime.getRuntime().maxMemory(), objArr, (int) SystemClock.uptimeMillis(), elapsedCpuTime, -633911348, 633911351, (int) Runtime.getRuntime().maxMemory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] e(com.assaabloy.seos.c.g gVar) {
        Object[] objArr = {gVar};
        int iNextInt = new Random().nextInt();
        return (byte[]) a((int) Process.getStartUptimeMillis(), objArr, Process.myPid(), iNextInt, 528066893, -528066887, (int) Thread.currentThread().getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.assaabloy.seos.c.j.a.d dVar, com.assaabloy.seos.c.d.a aVar) throws IOException {
        int iNextInt = new Random().nextInt(206423415);
        a(Process.myUid(), new Object[]{dVar, aVar}, Thread.activeCount(), iNextInt, -66009844, 66009846, Thread.currentThread().getPriority());
    }
}
