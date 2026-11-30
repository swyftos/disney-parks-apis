package p008n1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B \u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bR%\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ln1/u0;", "Ln1/q3;", "Lkotlin/Function1;", "Ln1/w0;", "Ln1/v0;", "Lkotlin/ExtensionFunctionType;", "effect", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "d", "()V", "f", "e", "a", "Lkotlin/jvm/functions/Function1;", "b", "Ln1/v0;", "onDispose", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class u0 implements q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<w0, v0> effect;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private v0 onDispose;

    /* JADX WARN: Multi-variable type inference failed */
    public u0(@NotNull Function1<? super w0, ? extends v0> function1) {
        this.effect = function1;
    }

    @Override // p008n1.q3
    public void d() {
        this.onDispose = (v0) this.effect.invoke(Function0.f19863a);
    }

    @Override // p008n1.q3
    public void e() {
    }

    @Override // p008n1.q3
    public void f() {
        v0 v0Var = this.onDispose;
        if (v0Var != null) {
            v0Var.dispose();
        }
        this.onDispose = null;
    }
}
