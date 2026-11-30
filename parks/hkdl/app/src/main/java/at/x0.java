package at;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class x0 implements dl0.e<w0> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<gu.i> extendedScheduleUIHelperProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private x0(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<gu.i> jVar3, dl0.j<bp.l> jVar4) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.extendedScheduleUIHelperProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
    }

    public static x0 a(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<gu.i> jVar3, dl0.j<bp.l> jVar4) {
        return new x0(jVar, jVar2, jVar3, jVar4);
    }

    public static w0 c(Context context, com.disney.wdpro.commons.x xVar, gu.i iVar, bp.l lVar) {
        return new w0(context, xVar, iVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (gu.i) this.extendedScheduleUIHelperProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
