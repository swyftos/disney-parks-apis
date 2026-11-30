package com.disney.wdpro.mmdp.changetheme.custom.selection;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class CenterSmoothScroller_Factory implements e<CenterSmoothScroller> {
    private final j<Context> contextProvider;
    private final j<Integer> scrollDurationProvider;

    private CenterSmoothScroller_Factory(j<Context> jVar, j<Integer> jVar2) {
        this.contextProvider = jVar;
        this.scrollDurationProvider = jVar2;
    }

    public static CenterSmoothScroller_Factory create(j<Context> jVar, j<Integer> jVar2) {
        return new CenterSmoothScroller_Factory(jVar, jVar2);
    }

    public static CenterSmoothScroller newInstance(Context context, int i) {
        return new CenterSmoothScroller(context, i);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CenterSmoothScroller m20get() {
        return newInstance((Context) this.contextProvider.get(), ((Integer) this.scrollDurationProvider.get()).intValue());
    }
}
