package w00;

import android.content.Context;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class d2 implements dl0.e<com.disney.wdpro.commons.deeplink.f> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<com.disney.wdpro.commons.deeplink.x> defaultProvider;
    private final k1 module;
    private final dl0.j<Set<com.disney.wdpro.commons.deeplink.x>> providersProvider;

    private d2(k1 k1Var, dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.deeplink.x> jVar2, dl0.j<Set<com.disney.wdpro.commons.deeplink.x>> jVar3) {
        this.module = k1Var;
        this.contextProvider = jVar;
        this.defaultProvider = jVar2;
        this.providersProvider = jVar3;
    }

    public static d2 a(k1 k1Var, dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.deeplink.x> jVar2, dl0.j<Set<com.disney.wdpro.commons.deeplink.x>> jVar3) {
        return new d2(k1Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.deeplink.f c(k1 k1Var, Context context, com.disney.wdpro.commons.deeplink.x xVar, Set<com.disney.wdpro.commons.deeplink.x> set) {
        return (com.disney.wdpro.commons.deeplink.f) dl0.i.e(k1Var.R(context, xVar, set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.f get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.deeplink.x) this.defaultProvider.get(), (Set) this.providersProvider.get());
    }
}
