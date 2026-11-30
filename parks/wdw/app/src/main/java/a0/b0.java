package a0;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\b*\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"La0/b0;", "T", "La0/a0;", "La0/j0;", "floatDecaySpec", "<init>", "(La0/j0;)V", "La0/s;", "V", "La0/w2;", "typeConverter", "La0/t3;", "a", "(La0/w2;)La0/t3;", "La0/j0;", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class b0<T> implements a0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0 floatDecaySpec;

    public b0(@NotNull j0 j0Var) {
        this.floatDecaySpec = j0Var;
    }

    @Override // a0.a0
    @NotNull
    public <V extends s> t3<V> a(@NotNull w2<T, V> typeConverter) {
        return new x3(this.floatDecaySpec);
    }
}
