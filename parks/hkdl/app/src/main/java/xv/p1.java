package xv;

import com.disney.wdpro.mmdp.api.DigitalPass;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p1 implements dl0.e<DigitalPass> {
    private final dl0.j<o10.e> digitalPassNoOpProvider;
    private final o1 module;

    private p1(o1 o1Var, dl0.j<o10.e> jVar) {
        this.module = o1Var;
        this.digitalPassNoOpProvider = jVar;
    }

    public static p1 a(o1 o1Var, dl0.j<o10.e> jVar) {
        return new p1(o1Var, jVar);
    }

    public static DigitalPass c(o1 o1Var, o10.e eVar) {
        return (DigitalPass) dl0.i.e(o1Var.a(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DigitalPass get() {
        return c(this.module, (o10.e) this.digitalPassNoOpProvider.get());
    }
}
