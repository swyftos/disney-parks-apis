package Xa;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p144kotlin.Metadata;

/* JADX INFO: renamed from: Xa.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bR&\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u000b\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¨\u0006\u0014"}, d2 = {"LXa/w0;", "LXa/C0;", "Lkotlin/Function1;", "", "Lza/G;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "<init>", "(LKa/l;)V", "cause", "x", "(Ljava/lang/Throwable;)V", "e", "LKa/l;", "", "w", "()Z", "onCancelling", "Lkotlinx/atomicfu/AtomicBoolean;", "_invoked", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class C2081w0 extends C0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f13448f = AtomicIntegerFieldUpdater.newUpdater(C2081w0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Ka.l<Throwable, p337za.G> handler;

    /* JADX WARN: Multi-variable type inference failed */
    public C2081w0(Ka.l<? super Throwable, p337za.G> lVar) {
        this.handler = lVar;
    }

    @Override // Xa.C0
    public boolean w() {
        return true;
    }

    @Override // Xa.C0
    public void x(Throwable cause) {
        if (f13448f.compareAndSet(this, 0, 1)) {
            this.handler.invoke(cause);
        }
    }
}
