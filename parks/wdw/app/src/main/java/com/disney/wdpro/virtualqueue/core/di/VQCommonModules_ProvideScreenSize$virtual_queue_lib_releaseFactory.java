package com.disney.wdpro.virtualqueue.core.di;

import android.content.Context;
import android.graphics.Point;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class VQCommonModules_ProvideScreenSize$virtual_queue_lib_releaseFactory implements jm0.e<Point> {
    private final j<Context> contextProvider;
    private final VQCommonModules module;

    private VQCommonModules_ProvideScreenSize$virtual_queue_lib_releaseFactory(VQCommonModules vQCommonModules, j<Context> jVar) {
        this.module = vQCommonModules;
        this.contextProvider = jVar;
    }

    public static VQCommonModules_ProvideScreenSize$virtual_queue_lib_releaseFactory create(VQCommonModules vQCommonModules, j<Context> jVar) {
        return new VQCommonModules_ProvideScreenSize$virtual_queue_lib_releaseFactory(vQCommonModules, jVar);
    }

    public static Point provideScreenSize$virtual_queue_lib_release(VQCommonModules vQCommonModules, Context context) {
        return (Point) i.e(vQCommonModules.provideScreenSize$virtual_queue_lib_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Point m3get() {
        return provideScreenSize$virtual_queue_lib_release(this.module, (Context) this.contextProvider.get());
    }
}
