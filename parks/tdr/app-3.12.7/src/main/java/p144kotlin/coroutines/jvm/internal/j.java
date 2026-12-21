package p144kotlin.coroutines.jvm.internal;

import Ca.e;
import Ca.i;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lkotlin/coroutines/jvm/internal/j;", "Lkotlin/coroutines/jvm/internal/a;", "LCa/e;", "", "completion", "<init>", "(LCa/e;)V", "LCa/i;", "getContext", "()LCa/i;", "context", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class j extends a {
    public j(e<Object> eVar) {
        super(eVar);
        if (eVar != null && eVar.getContext() != Ca.j.f1408a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // Ca.e
    public i getContext() {
        return Ca.j.f1408a;
    }
}
