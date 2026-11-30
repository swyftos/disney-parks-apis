package p008n1;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000e\u001a\u0004\b\b\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ln1/r3;", "", "Ln1/q3;", "wrapped", "Ln1/b;", "after", "<init>", "(Ln1/q3;Ln1/b;)V", "a", "Ln1/q3;", "b", "()Ln1/q3;", "setWrapped", "(Ln1/q3;)V", "Ln1/b;", "()Ln1/b;", "setAfter", "(Ln1/b;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private q3 wrapped;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private b after;

    public r3(@NotNull q3 q3Var, @Nullable b bVar) {
        this.wrapped = q3Var;
        this.after = bVar;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getAfter() {
        return this.after;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final q3 getWrapped() {
        return this.wrapped;
    }
}
