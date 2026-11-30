package hk0;

import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k5 implements Iterable, KMappedMarker {
    public final int a;
    public final LinkedList b;

    public k5(int i) {
        this.a = i;
        if (i > 0) {
            this.b = new LinkedList();
        } else {
            throw new IllegalStateException(("Invalid maximum size: " + i).toString());
        }
    }

    public final synchronized void clear() {
        this.b.clear();
    }

    public final synchronized int d() {
        return this.b.size();
    }

    public final synchronized void e(Object obj) {
        try {
            if (this.b.size() >= this.a) {
                this.b.remove();
            }
            this.b.add(obj);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "queue.iterator()");
        return it;
    }

    public final String toString() {
        String string = this.b.toString();
        Intrinsics.checkNotNullExpressionValue(string, "queue.toString()");
        return string;
    }
}
