package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.domain.ApiLevel;
import com.looksery.sdk.domain.LensDescriptor;
import com.looksery.sdk.domain.LensFormat;
import com.looksery.sdk.domain.LensStudioDevFlags;
import com.looksery.sdk.domain.UserDataAccess;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h82 extends ec2 implements hc {
    public final /* synthetic */ sv0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h82(sv0 sv0Var) {
        super(0);
        this.b = sv0Var;
    }

    public static final void c(st1 st1Var, sv0 sv0Var, k1 k1Var, LSCoreManagerWrapper lSCoreManagerWrapper, String str) {
        ApiLevel apiLevel;
        UserDataAccess userDataAccess;
        tb0 tb0Var = st1Var.a;
        String str2 = tb0Var.a;
        sz0 sz0Var = (sz0) sv0Var.f.B0();
        if (!((sz0Var == null || !(sz0Var instanceof hf0)) ? false : vc0.f(((hf0) sz0Var).a, tb0Var))) {
            fu0.a.a("DefaultFilterApplicator", "Filter initiated " + st1Var.a, new Object[0]);
            yc5 yc5Var = sv0Var.f;
            long jA = a.a.a(TimeUnit.MILLISECONDS);
            long jA2 = ec6.a.a(TimeUnit.NANOSECONDS);
            List listSingletonList = Collections.singletonList(st1Var);
            vc0.i(listSingletonList, "singletonList(element)");
            yc5Var.a(new ca(listSingletonList, jA2, jA));
        }
        Set setSingleton = Collections.singleton(str2);
        vc0.i(setSingleton, "singleton(element)");
        ReentrantLock reentrantLock = sv0Var.g;
        reentrantLock.lock();
        try {
            sv0Var.h = setSingleton;
            reentrantLock.unlock();
            r90 r90Var = fu0.a;
            r90Var.a("DefaultFilterApplicator", "Disabling initialization visualization", new Object[0]);
            LensDescriptor.Builder builderNewBuilder = LensDescriptor.newBuilder(str2, str, k1Var.b ? LensFormat.ARCHIVE : LensFormat.DIRECTORY);
            byte[] bArr = st1Var.h;
            if (bArr != null) {
                vc0.i(builderNewBuilder, "builder");
                builderNewBuilder.setLaunchMetadata(bArr);
            }
            Integer num = st1Var.k;
            if (num != null) {
                vc0.i(builderNewBuilder, "builder");
                builderNewBuilder.setPersistentStorageSize(num.intValue());
            }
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
            r90Var.a("DefaultFilterApplicator", "applyFilter, apiLevel=" + apiLevel, new Object[0]);
            vc0.i(builderNewBuilder, "builder");
            builderNewBuilder.setLensApiLevel(apiLevel);
            int i2 = k51.b[st1Var.e.ordinal()];
            if (i2 == 1) {
                userDataAccess = UserDataAccess.UNRESTRICTED;
            } else {
                if (i2 != 2) {
                    throw new vh3();
                }
                userDataAccess = UserDataAccess.RESTRICTED;
            }
            r90Var.a("DefaultFilterApplicator", "applyFilter, publicApiUserDataAccess=" + userDataAccess, new Object[0]);
            builderNewBuilder.setPublicApiUserDataAccess(userDataAccess);
            Integer num2 = sv0Var.c;
            if (num2 != null) {
                builderNewBuilder.setSeed(num2.intValue());
            }
            builderNewBuilder.setLensStudioDevFlags(st1Var.l ? LensStudioDevFlags.PREVIEW.type | LensStudioDevFlags.CLEAR_CACHES.type | LensStudioDevFlags.CPU_TRACE_PROFILING.type : 0L);
            LensDescriptor lensDescriptorBuild = builderNewBuilder.build();
            r90Var.a("DefaultFilterApplicator", "Applying filter with native descriptor [" + lensDescriptorBuild + "] for request [" + st1Var + ']', new Object[0]);
            t95 t95Var = st1Var.g;
            if (t95Var == t95.WAIT_UNTIL_LOADED) {
                lSCoreManagerWrapper.applyLensWhenLoaded(lensDescriptorBuild);
            } else if (t95Var == t95.ASYNC) {
                lSCoreManagerWrapper.applyLensAsync(lensDescriptorBuild);
            } else {
                lSCoreManagerWrapper.applyLens(lensDescriptorBuild);
            }
            a75 a75Var = sv0Var.e;
            a75Var.getClass();
            vc0.j(str2, "key");
            Set setSingleton2 = Collections.singleton(k1Var);
            vc0.i(setSingleton2, "singleton(element)");
            a75Var.c(str2, setSingleton2);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        sv0 sv0Var = this.b;
        gb2 gb2Var = sv0Var.a;
        hu0 hu0Var = new hu0(gb2Var, sv0Var);
        fu0.a.a("DefaultLensCore", "Created: " + hu0Var, new Object[0]);
        return new fy1(hu0Var, gb2Var, sv0Var);
    }
}
