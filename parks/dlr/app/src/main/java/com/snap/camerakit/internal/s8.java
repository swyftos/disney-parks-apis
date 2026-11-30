package com.snap.camerakit.internal;

import com.snap.camerakit.extension.Extension;
import com.snap.camerakit.lenses.LensActivator;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s8 implements d03 {
    public final /* synthetic */ Extension.Registry a;
    public final /* synthetic */ bd4 b;

    public s8(Extension.Registry registry, bd4 bd4Var) {
        this.a = registry;
        this.b = bd4Var;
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
                pointExtend = registry.extend(new um4(this.b), rn.h(rn.h(ez1.c(LensActivator.Source.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused) {
                pointExtend = b.a;
            }
            if (pointExtend != null) {
                return ki1.b(pointExtend);
            }
        }
        return gc0.d();
    }
}
