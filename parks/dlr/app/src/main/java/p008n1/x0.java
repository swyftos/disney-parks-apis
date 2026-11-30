package p008n1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\t\u001a\u00028\u0000H\u0010¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ln1/x0;", "T", "Ln1/w2;", "Ln1/i4;", "policy", "Lkotlin/Function0;", "defaultFactory", "<init>", "(Ln1/i4;Lkotlin/jvm/functions/Function0;)V", "value", "Ln1/x2;", "c", "(Ljava/lang/Object;)Ln1/x2;", "b", "Ln1/i4;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class x0<T> extends w2<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i4<T> policy;

    public x0(@NotNull i4<T> i4Var, @NotNull Function0<? extends T> function0) {
        super(function0);
        this.policy = i4Var;
    }

    @Override // p008n1.w2
    @NotNull
    public x2<T> c(T value) {
        return new x2<>(this, value, value == null, this.policy, null, null, true);
    }
}
