package Xa;

import java.util.concurrent.CancellationException;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: NonCancellable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0097@¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0017¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0014\u001a\u00020\u00132\u0018\u0010\u0012\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\b0\u000fj\u0002`\u0011H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0018\u0010\u0012\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\b0\u000fj\u0002`\u0011H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\b2\u000e\u0010\u001a\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0017¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010'\u001a\u00020\u00058VX\u0097\u0004¢\u0006\f\u0012\u0004\b&\u0010\u0004\u001a\u0004\b%\u0010\u0007¨\u0006("}, d2 = {"LXa/J0;", "LCa/a;", "LXa/y0;", "<init>", "()V", "", "start", "()Z", "Lza/G;", "H0", "(LCa/e;)Ljava/lang/Object;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "D", "()Ljava/util/concurrent/CancellationException;", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "handler", "LXa/e0;", "K", "(LKa/l;)LXa/e0;", "onCancelling", "invokeImmediately", "t0", "(ZZLKa/l;)LXa/e0;", "cause", "c", "(Ljava/util/concurrent/CancellationException;)V", "LXa/w;", "child", "LXa/u;", "U", "(LXa/w;)LXa/u;", "", "toString", "()Ljava/lang/String;", "a", "isActive$annotations", "isActive", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class J0 extends Ca.a implements InterfaceC2085y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J0 f13368a = new J0();

    private J0() {
        super(InterfaceC2085y0.INSTANCE);
    }

    @Override // Xa.InterfaceC2085y0
    public CancellationException D() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // Xa.InterfaceC2085y0
    public Object H0(Ca.e<? super p337za.G> eVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // Xa.InterfaceC2085y0
    public InterfaceC2046e0 K(Ka.l<? super Throwable, p337za.G> handler) {
        return K0.f13370a;
    }

    @Override // Xa.InterfaceC2085y0
    public InterfaceC2076u U(InterfaceC2080w child) {
        return K0.f13370a;
    }

    @Override // Xa.InterfaceC2085y0
    public boolean a() {
        return true;
    }

    @Override // Xa.InterfaceC2085y0
    public boolean start() {
        return false;
    }

    @Override // Xa.InterfaceC2085y0
    public InterfaceC2046e0 t0(boolean onCancelling, boolean invokeImmediately, Ka.l<? super Throwable, p337za.G> handler) {
        return K0.f13370a;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // Xa.InterfaceC2085y0
    public void c(CancellationException cause) {
    }
}
