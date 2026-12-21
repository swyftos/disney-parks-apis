package Xa;

import p144kotlin.Metadata;

/* JADX INFO: renamed from: Xa.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompletableDeferred.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\r8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"LXa/y;", "T", "LXa/D0;", "LXa/x;", "LXa/y0;", "parent", "<init>", "(LXa/y0;)V", "k", "()Ljava/lang/Object;", "L0", "(LCa/e;)Ljava/lang/Object;", "value", "", "X", "(Ljava/lang/Object;)Z", "", "exception", "W", "(Ljava/lang/Throwable;)Z", "P", "()Z", "onCancelComplete", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class C2084y<T> extends D0 implements InterfaceC2082x<T> {
    public C2084y(InterfaceC2085y0 interfaceC2085y0) {
        super(true);
        e0(interfaceC2085y0);
    }

    @Override // Xa.T
    public Object L0(Ca.e<? super T> eVar) throws Throwable {
        Object objU = u(eVar);
        Da.b.f();
        return objU;
    }

    @Override // Xa.D0
    public boolean P() {
        return true;
    }

    @Override // Xa.InterfaceC2082x
    public boolean W(Throwable exception) {
        return l0(new C(exception, false, 2, null));
    }

    @Override // Xa.InterfaceC2082x
    public boolean X(T value) {
        return l0(value);
    }

    @Override // Xa.T
    public T k() {
        return (T) L();
    }
}
