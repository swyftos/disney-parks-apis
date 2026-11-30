package w00;

import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class y2 implements dl0.e<InvocationCallableFactory> {
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<InvocationCache> invocationCacheProvider;
    private final k1 module;

    private y2(k1 k1Var, dl0.j<StickyEventBus> jVar, dl0.j<InvocationCache> jVar2) {
        this.module = k1Var;
        this.busProvider = jVar;
        this.invocationCacheProvider = jVar2;
    }

    public static y2 a(k1 k1Var, dl0.j<StickyEventBus> jVar, dl0.j<InvocationCache> jVar2) {
        return new y2(k1Var, jVar, jVar2);
    }

    public static InvocationCallableFactory c(k1 k1Var, StickyEventBus stickyEventBus, InvocationCache invocationCache) {
        return (InvocationCallableFactory) dl0.i.e(k1Var.m0(stickyEventBus, invocationCache));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InvocationCallableFactory get() {
        return c(this.module, (StickyEventBus) this.busProvider.get(), (InvocationCache) this.invocationCacheProvider.get());
    }
}
