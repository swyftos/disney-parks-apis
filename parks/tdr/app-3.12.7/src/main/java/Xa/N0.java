package Xa;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"LXa/N0;", "T", "LXa/C0;", "LXa/p;", "continuation", "<init>", "(LXa/p;)V", "", "cause", "Lza/G;", "x", "(Ljava/lang/Throwable;)V", "e", "LXa/p;", "", "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class N0<T> extends C0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final C2067p<T> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public N0(C2067p<? super T> c2067p) {
        this.continuation = c2067p;
    }

    @Override // Xa.C0
    public boolean w() {
        return false;
    }

    @Override // Xa.C0
    public void x(Throwable cause) {
        Object objY = v().Y();
        if (objY instanceof C) {
            C2067p<T> c2067p = this.continuation;
            p337za.r.Companion companion = p337za.r.INSTANCE;
            c2067p.resumeWith(p337za.r.b(p337za.s.a(((C) objY).cause)));
        } else {
            C2067p<T> c2067p2 = this.continuation;
            p337za.r.Companion companion2 = p337za.r.INSTANCE;
            c2067p2.resumeWith(p337za.r.b(E0.h(objY)));
        }
    }
}
