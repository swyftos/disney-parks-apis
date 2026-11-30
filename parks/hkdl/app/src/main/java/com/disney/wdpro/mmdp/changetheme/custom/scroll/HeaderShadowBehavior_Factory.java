package com.disney.wdpro.mmdp.changetheme.custom.scroll;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class HeaderShadowBehavior_Factory implements e<HeaderShadowBehavior> {
    private final j<Float> elevationWhenChildUnderProvider;
    private final j<Float> elevationWhenNothingUnderProvider;

    private HeaderShadowBehavior_Factory(j<Float> jVar, j<Float> jVar2) {
        this.elevationWhenChildUnderProvider = jVar;
        this.elevationWhenNothingUnderProvider = jVar2;
    }

    public static HeaderShadowBehavior_Factory create(j<Float> jVar, j<Float> jVar2) {
        return new HeaderShadowBehavior_Factory(jVar, jVar2);
    }

    public static HeaderShadowBehavior newInstance(float f, float f2) {
        return new HeaderShadowBehavior(f, f2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderShadowBehavior m19get() {
        return newInstance(((Float) this.elevationWhenChildUnderProvider.get()).floatValue(), ((Float) this.elevationWhenNothingUnderProvider.get()).floatValue());
    }
}
