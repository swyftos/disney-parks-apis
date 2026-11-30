package com.snap.camerakit.internal;

import com.snap.camerakit.extension.Extension;
import com.snap.camerakit.lenses.LensFeatureMetadataRepository;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jt implements d03 {
    public final /* synthetic */ Extension.Registry a;
    public final /* synthetic */ b56 b;

    public jt(Extension.Registry registry, b56 b56Var) {
        this.a = registry;
        this.b = b56Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        Extension.Point pointExtend;
        Extension.Registry registry = this.a;
        if (registry != null) {
            try {
                pointExtend = registry.extend(new jr5(this.b), rn.h(rn.h(ez1.c(LensFeatureMetadataRepository.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused) {
                pointExtend = wi.a;
            }
            if (pointExtend != null) {
                return ki1.b(pointExtend);
            }
        }
        return gc0.d();
    }
}
