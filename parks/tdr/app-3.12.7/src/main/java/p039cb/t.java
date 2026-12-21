package p039cb;

import Ca.i;
import Xa.InterfaceC2046e0;
import Xa.InterfaceC2063n;
import Xa.K;
import Xa.S;
import Xa.V;
import p144kotlin.Metadata;
import p337za.G;

/* JADX INFO: compiled from: NamedDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J&\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u0017H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ,\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcb/t;", "LXa/K;", "LXa/V;", "dispatcher", "", "name", "<init>", "(LXa/K;Ljava/lang/String;)V", "LCa/i;", "context", "", "W0", "(LCa/i;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lza/G;", "V0", "(LCa/i;Ljava/lang/Runnable;)V", "toString", "()Ljava/lang/String;", "", "timeMillis", "LXa/n;", "continuation", "y0", "(JLXa/n;)V", "LXa/e0;", "m0", "(JLjava/lang/Runnable;LCa/i;)LXa/e0;", "c", "LXa/K;", "d", "Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t extends K implements V {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ V f23309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final K dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public t(K k10, String str) {
        V v10 = k10 instanceof V ? (V) k10 : null;
        this.f23309b = v10 == null ? S.a() : v10;
        this.dispatcher = k10;
        this.name = str;
    }

    @Override // Xa.K
    public void V0(i context, Runnable block) {
        this.dispatcher.V0(context, block);
    }

    @Override // Xa.K
    public boolean W0(i context) {
        return this.dispatcher.W0(context);
    }

    @Override // Xa.V
    public InterfaceC2046e0 m0(long timeMillis, Runnable block, i context) {
        return this.f23309b.m0(timeMillis, block, context);
    }

    @Override // Xa.K
    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getName() {
        return this.name;
    }

    @Override // Xa.V
    public void y0(long timeMillis, InterfaceC2063n<? super G> continuation) {
        this.f23309b.y0(timeMillis, continuation);
    }
}
