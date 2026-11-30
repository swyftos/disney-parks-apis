package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.domain.ApiLevel;
import com.looksery.sdk.domain.CombinedLensDescriptor;
import com.looksery.sdk.domain.LensDescriptor;
import com.looksery.sdk.domain.LensFormat;
import com.looksery.sdk.domain.LensStudioDevFlags;
import com.looksery.sdk.domain.UserDataAccess;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sv0 implements ao2 {
    public final gb2 a;
    public final bb b;
    public final Integer c;
    public final sc3 d;
    public final a75 e;
    public final yc5 f;
    public final ReentrantLock g;
    public Set h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public final et4 n;

    public sv0(gb2 gb2Var, bb bbVar, Integer num, sc3 sc3Var) {
        vc0.j(gb2Var, "lensCore");
        vc0.j(bbVar, "coreResourceManager");
        vc0.j(sc3Var, "qualifiedSchedulers");
        this.a = gb2Var;
        this.b = bbVar;
        this.c = num;
        this.d = sc3Var;
        this.e = new a75();
        this.f = new yc5(null);
        this.g = new ReentrantLock();
        this.h = d30.a;
        gb2Var.d.a(gc0.i(new jz4() { // from class: com.snap.camerakit.internal.qv0
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                sv0.c(this.a);
            }
        }));
        gb2Var.d.a(gb2Var.b(new hx3(this)));
        zy4 zy4Var = zy4.PUBLICATION;
        this.i = w24.a(zy4Var, new h82(this));
        this.j = w24.a(zy4Var, new ou0(this));
        w24.a(zy4Var, new qe5(this));
        w24.a(zy4Var, new a55(this));
        w24.a(zy4Var, new qd3(this));
        w24.a(zy4Var, new ja0(this));
        w24.a(zy4Var, new cl0(this));
        w24.a(zy4Var, new ip5(this));
        this.k = w24.a(zy4Var, new gv4(this));
        this.l = w24.a(zy4Var, new we1(this));
        this.m = w24.a(zy4Var, new d51(this));
        w24.a(zy4Var, new et2(this));
        w24.a(zy4Var, new u23(this));
        this.n = new et4(new hk0(this));
    }

    public static final void d(sv0 sv0Var, LSCoreManagerWrapper lSCoreManagerWrapper, tb0 tb0Var) {
        sv0Var.getClass();
        if (!lSCoreManagerWrapper.hasLens()) {
            fu0.a.a("DefaultFilterApplicator", "Ignoring request to remove filter by id [" + tb0Var + "] as none is applied", new Object[0]);
            return;
        }
        String str = tb0Var.a;
        fu0.a.a("DefaultFilterApplicator", "Removing applied filter by id: " + tb0Var, new Object[0]);
        sv0Var.f(str);
        lSCoreManagerWrapper.removeAppliedLensById(str);
        if (lSCoreManagerWrapper.hasLens()) {
            return;
        }
        sv0Var.f.a(up0.a);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.ao2
    public final b03 a() {
        return (b03) this.l.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.ao2
    public final b03 b() {
        return (b03) this.m.getValue();
    }

    @Override // com.snap.camerakit.internal.ao2
    public final bd4 c() {
        return (bd4) this.n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.ao2
    public final b03 e() {
        return (b03) this.k.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.ao2
    public final b03 f() {
        return (b03) this.i.getValue();
    }

    public static final void c(sv0 sv0Var) {
        vc0.j(sv0Var, "this$0");
        sv0Var.e.a(zw4.b);
    }

    public static final void e(st1 st1Var, sv0 sv0Var, LensDescriptor.Builder builder) {
        ApiLevel apiLevel;
        UserDataAccess userDataAccess;
        vc0.j(st1Var, "$filterRequest");
        vc0.j(sv0Var, "this$0");
        vc0.j(builder, "builder");
        LensDescriptor.Builder launchMetadata = builder.setLaunchMetadata(st1Var.h);
        int i = k51.a[st1Var.d.ordinal()];
        if (i == 1) {
            apiLevel = ApiLevel.PUBLIC;
        } else if (i == 2) {
            apiLevel = ApiLevel.PRIVATE;
        } else {
            if (i != 3) {
                throw new vh3();
            }
            apiLevel = ApiLevel.DEV;
        }
        LensDescriptor.Builder lensApiLevel = launchMetadata.setLensApiLevel(apiLevel);
        int i2 = k51.b[st1Var.e.ordinal()];
        if (i2 == 1) {
            userDataAccess = UserDataAccess.UNRESTRICTED;
        } else {
            if (i2 != 2) {
                throw new vh3();
            }
            userDataAccess = UserDataAccess.RESTRICTED;
        }
        LensDescriptor.Builder publicApiUserDataAccess = lensApiLevel.setPublicApiUserDataAccess(userDataAccess);
        Integer num = sv0Var.c;
        if (num != null) {
            vc0.i(publicApiUserDataAccess, "this");
            publicApiUserDataAccess.setSeed(num.intValue());
        }
        Integer num2 = st1Var.j.b;
        if (num2 != null) {
            vc0.i(publicApiUserDataAccess, "this");
            publicApiUserDataAccess.setRenderOrder(num2.intValue());
        }
        Integer num3 = st1Var.j.c;
        if (num3 != null) {
            vc0.i(publicApiUserDataAccess, "this");
            publicApiUserDataAccess.setChainGroup(num3.intValue());
        }
        Integer num4 = st1Var.k;
        if (num4 != null) {
            vc0.i(publicApiUserDataAccess, "this");
            publicApiUserDataAccess.setPersistentStorageSize(num4.intValue());
        }
        builder.setLensStudioDevFlags(st1Var.l ? LensStudioDevFlags.PREVIEW.type | LensStudioDevFlags.CLEAR_CACHES.type | LensStudioDevFlags.CPU_TRACE_PROFILING.type : 0L);
    }

    public final void b(CombinedLensDescriptor.Builder builder, final st1 st1Var, boolean z, String str) {
        builder.withLens(st1Var.a.a, str, z ? LensFormat.ARCHIVE : LensFormat.DIRECTORY, new CombinedLensDescriptor.LensConfigurator() { // from class: com.snap.camerakit.internal.rv0
            public final void configureLens(LensDescriptor.Builder builder2) {
                sv0.e(st1Var, this, builder2);
            }
        });
    }

    public final void f(String str) {
        ReentrantLock reentrantLock = this.g;
        reentrantLock.lock();
        try {
            if (this.h.contains(str)) {
                this.h = bu5.a(this.h, str);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.ao2
    public final b03 d() {
        return (b03) this.j.getValue();
    }
}
