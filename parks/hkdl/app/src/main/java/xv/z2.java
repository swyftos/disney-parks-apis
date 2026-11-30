package xv;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class z2 implements dl0.e<com.disney.wdpro.facilityui.fragments.y0> {
    private final dl0.j<jw.c> configProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<com.disney.wdpro.facilityui.fragments.r3> diningReservationPinBubbleCtaProvider;
    private final c2 module;
    private final dl0.j<b30.q> parkLibLocalizationUtilsProvider;

    private z2(c2 c2Var, dl0.j<Context> jVar, dl0.j<com.disney.wdpro.facilityui.fragments.r3> jVar2, dl0.j<jw.c> jVar3, dl0.j<b30.q> jVar4) {
        this.module = c2Var;
        this.contextProvider = jVar;
        this.diningReservationPinBubbleCtaProvider = jVar2;
        this.configProvider = jVar3;
        this.parkLibLocalizationUtilsProvider = jVar4;
    }

    public static z2 a(c2 c2Var, dl0.j<Context> jVar, dl0.j<com.disney.wdpro.facilityui.fragments.r3> jVar2, dl0.j<jw.c> jVar3, dl0.j<b30.q> jVar4) {
        return new z2(c2Var, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.facilityui.fragments.y0 c(c2 c2Var, Context context, com.disney.wdpro.facilityui.fragments.r3 r3Var, jw.c cVar, b30.q qVar) {
        return (com.disney.wdpro.facilityui.fragments.y0) dl0.i.e(c2Var.w(context, r3Var, cVar, qVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.y0 get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.facilityui.fragments.r3) this.diningReservationPinBubbleCtaProvider.get(), (jw.c) this.configProvider.get(), (b30.q) this.parkLibLocalizationUtilsProvider.get());
    }
}
