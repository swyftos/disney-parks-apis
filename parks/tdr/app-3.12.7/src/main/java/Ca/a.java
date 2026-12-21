package Ca;

import Ka.p;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LCa/a;", "LCa/i$b;", "LCa/i$c;", "key", "<init>", "(LCa/i$c;)V", "LCa/i$c;", "getKey", "()LCa/i$c;", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a implements i.b {
    private final i.c<?> key;

    public a(i.c<?> key) {
        C4448t.f(key, "key");
        this.key = key;
    }

    @Override // Ca.i
    public <R> R fold(R r10, p<? super R, ? super i.b, ? extends R> pVar) {
        return (R) i.b.a.a(this, r10, pVar);
    }

    @Override // Ca.i.b, Ca.i
    public <E extends i.b> E get(i.c<E> cVar) {
        return (E) i.b.a.b(this, cVar);
    }

    @Override // Ca.i.b
    public i.c<?> getKey() {
        return this.key;
    }

    @Override // Ca.i
    public i minusKey(i.c<?> cVar) {
        return i.b.a.c(this, cVar);
    }

    @Override // Ca.i
    public i plus(i iVar) {
        return i.b.a.d(this, iVar);
    }
}
