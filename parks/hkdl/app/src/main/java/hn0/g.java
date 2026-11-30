package hn0;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u00042\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005B;\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u001e\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u0017J\u001d\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u0001¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lhn0/g;", "K", "V", "T", "", "Lhn0/e;", "Lhn0/f;", "builder", "", "Lhn0/u;", Constants.resourcePathKey, "<init>", "(Lhn0/f;[Lhn0/u;)V", "", "keyHash", "Lhn0/t;", "node", ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, "pathIndex", "", "k", "(ILhn0/t;Ljava/lang/Object;I)V", "j", "()V", "i", "next", "()Ljava/lang/Object;", "remove", "newValue", "l", "(Ljava/lang/Object;Ljava/lang/Object;)V", "d", "Lhn0/f;", "e", "Ljava/lang/Object;", "lastIteratedKey", "", "f", "Z", "nextWasInvoked", "g", "I", "expectedModCount", "kotlinx-collections-immutable"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class g<K, V, T> extends e<K, V, T> implements Iterator<T>, KMutableIterator {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final f<K, V> builder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private K lastIteratedKey;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean nextWasInvoked;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int expectedModCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f<K, V> builder, u<K, V, T>[] path) {
        super(builder.f(), path);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(path, "path");
        this.builder = builder;
        this.expectedModCount = builder.getModCount();
    }

    private final void i() {
        if (this.builder.getModCount() != this.expectedModCount) {
            throw new ConcurrentModificationException();
        }
    }

    private final void j() {
        if (!this.nextWasInvoked) {
            throw new IllegalStateException();
        }
    }

    private final void k(int keyHash, t<?, ?> node, K key, int pathIndex) {
        int i = pathIndex * 5;
        if (i > 30) {
            f()[pathIndex].l(node.getBuffer(), node.getBuffer().length, 0);
            while (!Intrinsics.areEqual(f()[pathIndex].b(), key)) {
                f()[pathIndex].i();
            }
            h(pathIndex);
            return;
        }
        int iE = 1 << x.e(keyHash, i);
        if (node.n(iE)) {
            f()[pathIndex].l(node.getBuffer(), node.i() * 2, node.j(iE));
            h(pathIndex);
        } else {
            int iJ = node.J(iE);
            t<?, ?> tVarI = node.I(iJ);
            f()[pathIndex].l(node.getBuffer(), node.i() * 2, iJ);
            k(keyHash, tVarI, key, pathIndex + 1);
        }
    }

    public final void l(K key, V newValue) {
        if (this.builder.containsKey(key)) {
            if (getHasNext()) {
                K kC = c();
                this.builder.put(key, newValue);
                k(kC != null ? kC.hashCode() : 0, this.builder.f(), kC, 0);
            } else {
                this.builder.put(key, newValue);
            }
            this.expectedModCount = this.builder.getModCount();
        }
    }

    @Override // hn0.e, java.util.Iterator
    public T next() {
        i();
        this.lastIteratedKey = c();
        this.nextWasInvoked = true;
        return (T) super.next();
    }

    @Override // hn0.e, java.util.Iterator
    public void remove() {
        j();
        if (getHasNext()) {
            K kC = c();
            TypeIntrinsics.asMutableMap(this.builder).remove(this.lastIteratedKey);
            k(kC != null ? kC.hashCode() : 0, this.builder.f(), kC, 0);
        } else {
            TypeIntrinsics.asMutableMap(this.builder).remove(this.lastIteratedKey);
        }
        this.lastIteratedKey = null;
        this.nextWasInvoked = false;
        this.expectedModCount = this.builder.getModCount();
    }
}
