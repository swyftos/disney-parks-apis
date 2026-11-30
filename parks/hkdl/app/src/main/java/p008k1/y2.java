package p008k1;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000e\u001a\u0004\b\b\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lk1/y2;", "", "Lk1/x2;", "wrapped", "Lk1/b;", "after", "<init>", "(Lk1/x2;Lk1/b;)V", "a", "Lk1/x2;", "b", "()Lk1/x2;", "setWrapped", "(Lk1/x2;)V", "Lk1/b;", "()Lk1/b;", "setAfter", "(Lk1/b;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private x2 wrapped;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private b after;

    public y2(x2 x2Var, b bVar) {
        this.wrapped = x2Var;
        this.after = bVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getAfter() {
        return this.after;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final x2 getWrapped() {
        return this.wrapped;
    }
}
