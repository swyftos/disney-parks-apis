package com.snap.camerakit.internal;

import com.snap.camerakit.extension.Extension;
import com.snap.camerakit.lenses.FilterStatistic;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zb6 implements d03 {
    public final /* synthetic */ Extension.Registry a;
    public final /* synthetic */ bd4 b;
    public final /* synthetic */ yq5 c;
    public final /* synthetic */ nj1 d;

    public zb6(Extension.Registry registry, bd4 bd4Var, yq5 yq5Var, nj1 nj1Var) {
        this.a = registry;
        this.b = bd4Var;
        this.c = yq5Var;
        this.d = nj1Var;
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
            bd4 bd4Var = this.b;
            yq5 yq5Var = this.c;
            try {
                pointExtend = registry.extend(new zd3(bd4Var, yq5Var.j("FilterStatisticMonitor"), this.d, 0L, null, 24, null), rn.h(rn.h(ez1.c(FilterStatistic.Monitor.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused) {
                pointExtend = f26.a;
            }
            if (pointExtend != null) {
                return ki1.b(pointExtend);
            }
        }
        return gc0.d();
    }
}
