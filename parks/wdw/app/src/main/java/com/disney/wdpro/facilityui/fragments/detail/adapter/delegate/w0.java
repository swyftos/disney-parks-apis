package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 implements jm0.e<v0> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.facilityui.util.i> extendedScheduleUIHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private w0(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<com.disney.wdpro.facilityui.util.i> jVar3, jm0.j<com.disney.wdpro.commons.utils.l> jVar4) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.extendedScheduleUIHelperProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
    }

    public static w0 a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<com.disney.wdpro.facilityui.util.i> jVar3, jm0.j<com.disney.wdpro.commons.utils.l> jVar4) {
        return new w0(jVar, jVar2, jVar3, jVar4);
    }

    public static v0 c(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.facilityui.util.i iVar, com.disney.wdpro.commons.utils.l lVar) {
        return new v0(context, xVar, iVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (com.disney.wdpro.facilityui.util.i) this.extendedScheduleUIHelperProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
