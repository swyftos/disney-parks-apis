package androidx.compose.runtime;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p008n1.i4;
import y1.n;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "value", "Ln1/i4;", "policy", "Ly1/n;", "a", "(Ljava/lang/Object;Ln1/i4;)Ly1/n;", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class h {
    @NotNull
    public static final <T> n<T> a(T t5, @NotNull i4<T> i4Var) {
        return new ParcelableSnapshotMutableState(t5, i4Var);
    }
}
