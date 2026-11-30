package vm0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B;\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u001e\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u0015R2\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b0\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010#\u001a\u00020\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0014\u0010$\u0012\u0004\b%\u0010\u0012¨\u0006&"}, d2 = {"Lvm0/e;", "K", "V", "T", "", "Lvm0/t;", "node", "", "Lvm0/u;", "path", "<init>", "(Lvm0/t;[Lvm0/u;)V", "", "pathIndex", "g", "(I)I", "", "d", "()V", "b", "c", "()Ljava/lang/Object;", "", "hasNext", "()Z", "next", "a", "[Lvm0/u;", "e", "()[Lvm0/u;", "I", "getPathLastIndex", "()I", "h", "(I)V", "pathLastIndex", "Z", "getHasNext$annotations", "kotlinx-collections-immutable"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class e<K, V, T> implements Iterator<T>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final u<K, V, T>[] path;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int pathLastIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean hasNext;

    public e(@NotNull t<K, V> tVar, @NotNull u<K, V, T>[] uVarArr) {
        Intrinsics.checkNotNullParameter(tVar, "node");
        Intrinsics.checkNotNullParameter(uVarArr, "path");
        this.path = uVarArr;
        this.hasNext = true;
        uVarArr[0].k(tVar.getBuffer(), tVar.i() * 2);
        this.pathLastIndex = 0;
        d();
    }

    private final void b() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    private final void d() {
        if (this.path[this.pathLastIndex].g()) {
            return;
        }
        for (int i = this.pathLastIndex; -1 < i; i--) {
            int iG = g(i);
            if (iG == -1 && this.path[i].h()) {
                this.path[i].j();
                iG = g(i);
            }
            if (iG != -1) {
                this.pathLastIndex = iG;
                return;
            }
            if (i > 0) {
                this.path[i - 1].j();
            }
            this.path[i].k(t.INSTANCE.a().getBuffer(), 0);
        }
        this.hasNext = false;
    }

    private final int g(int pathIndex) {
        if (this.path[pathIndex].g()) {
            return pathIndex;
        }
        if (!this.path[pathIndex].h()) {
            return -1;
        }
        t<? extends K, ? extends V> tVarC = this.path[pathIndex].c();
        if (pathIndex == 6) {
            this.path[pathIndex + 1].k(tVarC.getBuffer(), tVarC.getBuffer().length);
        } else {
            this.path[pathIndex + 1].k(tVarC.getBuffer(), tVarC.i() * 2);
        }
        return g(pathIndex + 1);
    }

    protected final K c() {
        b();
        return this.path[this.pathLastIndex].b();
    }

    @NotNull
    protected final u<K, V, T>[] e() {
        return this.path;
    }

    protected final void h(int i) {
        this.pathLastIndex = i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.hasNext;
    }

    @Override // java.util.Iterator
    public T next() {
        b();
        T next = this.path[this.pathLastIndex].next();
        d();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
