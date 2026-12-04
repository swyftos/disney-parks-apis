package p032kotlin.coroutines.jvm.internal;

import Ca.e;
import Ca.f;
import Ca.i;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b!\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0015\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lkotlin/coroutines/jvm/internal/d;", "Lkotlin/coroutines/jvm/internal/a;", "LCa/e;", "", "completion", "LCa/i;", "_context", "<init>", "(LCa/e;LCa/i;)V", "(LCa/e;)V", "intercepted", "()LCa/e;", "Lza/G;", "releaseIntercepted", "()V", "LCa/i;", "LCa/e;", "getContext", "()LCa/i;", "context", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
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
        C1346t.c(iVar);
        return iVar;
    }

    public final e<Object> intercepted() {
        e<Object> eVarE0 = this.intercepted;
        if (eVarE0 == null) {
            f fVar = (f) getContext().get(f.INSTANCE);
            if (fVar == null || (eVarE0 = fVar.E0(this)) == null) {
                eVarE0 = this;
            }
            this.intercepted = eVarE0;
        }
        return eVarE0;
    }

    @Override // p032kotlin.coroutines.jvm.internal.a
    protected void releaseIntercepted() {
        e<?> eVar = this.intercepted;
        if (eVar != null && eVar != this) {
            i.b bVar = getContext().get(f.INSTANCE);
            C1346t.c(bVar);
            ((f) bVar).L0(eVar);
        }
        this.intercepted = c.a;
    }

    public d(e<Object> eVar) {
        this(eVar, eVar != null ? eVar.getContext() : null);
    }
}
