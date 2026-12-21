package Xa;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"LXa/Z0;", "LCa/i$b;", "LCa/i$c;", "<init>", "()V", "getKey", "()LCa/i$c;", "key", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class Z0 implements Ca.i.b, Ca.i.c<Z0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z0 f13393a = new Z0();

    private Z0() {
    }

    @Override // Ca.i
    public <R> R fold(R r10, Ka.p<? super R, ? super Ca.i.b, ? extends R> pVar) {
        return (R) Ca.i.b.a.a(this, r10, pVar);
    }

    @Override // Ca.i.b, Ca.i
    public <E extends Ca.i.b> E get(Ca.i.c<E> cVar) {
        return (E) Ca.i.b.a.b(this, cVar);
    }

    @Override // Ca.i
    public Ca.i minusKey(Ca.i.c<?> cVar) {
        return Ca.i.b.a.c(this, cVar);
    }

    @Override // Ca.i
    public Ca.i plus(Ca.i iVar) {
        return Ca.i.b.a.d(this, iVar);
    }

    @Override // Ca.i.b
    public Ca.i.c<?> getKey() {
        return this;
    }
}
