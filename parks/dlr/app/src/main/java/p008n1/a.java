package p008n1;

import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0007H$¢\u0006\u0004\b\f\u0010\nR\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R*\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00008\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\r\u0010\u0010\"\u0004\b\u0017\u0010\u0005¨\u0006\u0019"}, d2 = {"Ln1/a;", "T", "Ln1/d;", "root", "<init>", "(Ljava/lang/Object;)V", "node", "", "j", "k", "()V", "clear", "m", "a", "Ljava/lang/Object;", "l", "()Ljava/lang/Object;", "Ln1/u4;", "b", "Ljava/util/ArrayList;", "stack", "value", "c", "n", "current", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class a<T> implements d<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f19409d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final T root;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ArrayList<T> stack = u4.c(null, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private T current;

    public a(T t5) {
        this.root = t5;
        this.current = t5;
    }

    @Override // p008n1.d
    public T a() {
        return this.current;
    }

    @Override // p008n1.d
    public final void clear() {
        u4.a(this.stack);
        n(this.root);
        m();
    }

    @Override // p008n1.d
    public void j(T node) {
        u4.j(this.stack, a());
        n(node);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p008n1.d
    public void k() {
        n(u4.i(this.stack));
    }

    public final T l() {
        return this.root;
    }

    protected abstract void m();

    protected void n(T t5) {
        this.current = t5;
    }
}
