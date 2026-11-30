package p008k1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B \u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bR%\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lk1/l0;", "Lk1/x2;", "Lkotlin/Function1;", "Lk1/n0;", "Lk1/m0;", "Lkotlin/ExtensionFunctionType;", "effect", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "c", "()V", "e", "d", "a", "Lkotlin/jvm/functions/Function1;", "b", "Lk1/m0;", "onDispose", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class l0 implements x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Function1<n0, m0> effect;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private m0 onDispose;

    /* JADX WARN: Multi-variable type inference failed */
    public l0(Function1<? super n0, ? extends m0> function1) {
        this.effect = function1;
    }

    @Override // p008k1.x2
    public void c() {
        this.onDispose = (m0) this.effect.invoke(Function0.f19117a);
    }

    @Override // p008k1.x2
    public void d() {
    }

    @Override // p008k1.x2
    public void e() {
        m0 m0Var = this.onDispose;
        if (m0Var != null) {
            m0Var.dispose();
        }
        this.onDispose = null;
    }
}
