package p144kotlin.coroutines.jvm.internal;

import Ca.e;
import Ca.f;
import Ca.i;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b!\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0015\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lkotlin/coroutines/jvm/internal/d;", "Lkotlin/coroutines/jvm/internal/a;", "LCa/e;", "", "completion", "LCa/i;", "_context", "<init>", "(LCa/e;LCa/i;)V", "(LCa/e;)V", "intercepted", "()LCa/e;", "Lza/G;", "releaseIntercepted", "()V", "LCa/i;", "LCa/e;", "getContext", "()LCa/i;", "context", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class d extends a {
    private final i _context;
    private transient e<Object> intercepted;

    public d(e<Object> eVar, i iVar) {
        super(eVar);
        this._context = iVar;
    }

    @Override // Ca.e
    public i getContext() {
        i iVar = this._context;
        C4448t.c(iVar);
        return iVar;
    }

    public final e<Object> intercepted() {
        e<Object> eVarG0 = this.intercepted;
        if (eVarG0 == null) {
            f fVar = (f) getContext().get(f.INSTANCE);
            if (fVar == null || (eVarG0 = fVar.G0(this)) == null) {
                eVarG0 = this;
            }
            this.intercepted = eVarG0;
        }
        return eVarG0;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    protected void releaseIntercepted() {
        e<?> eVar = this.intercepted;
        if (eVar != null && eVar != this) {
            i.b bVar = getContext().get(f.INSTANCE);
            C4448t.c(bVar);
            ((f) bVar).M0(eVar);
        }
        this.intercepted = c.f47241a;
    }

    public d(e<Object> eVar) {
        this(eVar, eVar != null ? eVar.getContext() : null);
    }
}
