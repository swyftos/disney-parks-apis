package p062m0;

import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p123z0.e;

/* JADX INFO: compiled from: Pools.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000bR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0014"}, d2 = {"Lm0/f;", "", "T", "Lm0/e;", "", "maxPoolSize", "<init>", "(I)V", "instance", "", "c", "(Ljava/lang/Object;)Z", "b", "()Ljava/lang/Object;", "a", "", "[Ljava/lang/Object;", "pool", "I", "poolSize", "core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public class f<T> implements e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Object[] pool;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int poolSize;

    public f(int i5) {
        if (i5 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.pool = new Object[i5];
    }

    private final boolean c(T instance) {
        int i5 = this.poolSize;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.pool[i6] == instance) {
                return true;
            }
        }
        return false;
    }

    @Override // p062m0.e
    public boolean a(T instance) {
        t.f(instance, "instance");
        if (c(instance)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i5 = this.poolSize;
        Object[] objArr = this.pool;
        if (i5 >= objArr.length) {
            return false;
        }
        objArr[i5] = instance;
        this.poolSize = i5 + 1;
        return true;
    }

    @Override // p062m0.e
    public T b() {
        int i5 = this.poolSize;
        if (i5 <= 0) {
            return null;
        }
        int i6 = i5 - 1;
        T t5 = (T) this.pool[i6];
        t.d(t5, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.pool[i6] = null;
        this.poolSize--;
        return t5;
    }
}
