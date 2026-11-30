package c3;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import y1.k;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lc3/e;", "Ly1/k;", "<init>", "()V", "", "T", "()F", "scaleFactor", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class e implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f10549a = new e();

    private e() {
    }

    @Override // y1.k
    public float T() {
        return 0.0f;
    }

    public <R> R fold(R r6, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) k.a.a(this, r6, function2);
    }

    public <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
        return (E) k.a.b(this, key);
    }

    public CoroutineContext minusKey(CoroutineContext.Key<?> key) {
        return k.a.c(this, key);
    }

    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return k.a.d(this, coroutineContext);
    }
}
