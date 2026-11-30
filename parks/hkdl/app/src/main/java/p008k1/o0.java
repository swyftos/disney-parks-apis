package p008k1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\t\u001a\u00028\u0000H\u0010¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lk1/o0;", "T", "Lk1/g2;", "Lk1/l3;", "policy", "Lkotlin/Function0;", "defaultFactory", "<init>", "(Lk1/l3;Lkotlin/jvm/functions/Function0;)V", "value", "Lk1/h2;", "c", "(Ljava/lang/Object;)Lk1/h2;", "b", "Lk1/l3;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o0<T> extends g2<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l3<T> policy;

    public o0(l3<T> l3Var, Function0<? extends T> function0) {
        super(function0);
        this.policy = l3Var;
    }

    @Override // p008k1.g2
    public h2<T> c(T value) {
        return new h2<>(this, value, value == null, this.policy, null, null, true);
    }
}
