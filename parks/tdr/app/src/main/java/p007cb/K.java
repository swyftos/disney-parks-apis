package p007cb;

import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.L;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ThreadSafeHeap.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0004j\u0002`\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082\u0010¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082\u0010¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0011\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0011\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\bH\u0001¢\u0006\u0004\b\t\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR$\u0010$\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b8F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\fR\u0011\u0010'\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u000b\u0010)\u001a\u00020(8\u0002X\u0082\u0004¨\u0006*"}, d2 = {"Lcb/K;", "Lcb/L;", "", "T", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "", "i", "Lza/G;", "m", "(I)V", "l", "", "g", "()[Lcb/L;", "j", "n", "(II)V", "f", "()Lcb/L;", "node", "", "h", "(Lcb/L;)Z", "b", "index", "(I)Lcb/L;", "a", "(Lcb/L;)V", "[Lcb/L;", "value", "c", "()I", "k", "size", "e", "()Z", "isEmpty", "Lkotlinx/atomicfu/AtomicInt;", "_size", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class K<T extends L & Comparable<? super T>> {
    private static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(K.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    private T[] a;

    private final T[] g() {
        T[] tArr = this.a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new L[4];
            this.a = tArr2;
            return tArr2;
        }
        if (c() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, c() * 2);
        C1346t.e(objArrCopyOf, "copyOf(...)");
        T[] tArr3 = (T[]) ((L[]) objArrCopyOf);
        this.a = tArr3;
        return tArr3;
    }

    private final void k(int i) {
        b.set(this, i);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    private final void l(int i) {
        while (true) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            if (i3 >= c()) {
                return;
            }
            T[] tArr = this.a;
            C1346t.c(tArr);
            int i4 = i2 + 2;
            if (i4 < c()) {
                T t = tArr[i4];
                C1346t.c(t);
                T t2 = tArr[i3];
                C1346t.c(t2);
                if (((Comparable) t).compareTo(t2) >= 0) {
                    i4 = i3;
                }
            } else {
                i4 = i3;
            }
            T t3 = tArr[i];
            C1346t.c(t3);
            T t4 = tArr[i4];
            C1346t.c(t4);
            if (((Comparable) t3).compareTo(t4) <= 0) {
                return;
            }
            n(i, i4);
            i = i4;
        }
    }

    private final void m(int i) {
        while (i > 0) {
            T[] tArr = this.a;
            C1346t.c(tArr);
            int i2 = (i - 1) / 2;
            T t = tArr[i2];
            C1346t.c(t);
            T t2 = tArr[i];
            C1346t.c(t2);
            if (((Comparable) t).compareTo(t2) <= 0) {
                return;
            }
            n(i, i2);
            i = i2;
        }
    }

    private final void n(int i, int j) {
        T[] tArr = this.a;
        C1346t.c(tArr);
        T t = tArr[j];
        C1346t.c(t);
        T t2 = tArr[i];
        C1346t.c(t2);
        tArr[i] = t;
        tArr[j] = t2;
        t.j(i);
        t2.j(j);
    }

    public final void a(T node) {
        node.i(this);
        L[] lArrG = g();
        int iC = c();
        k(iC + 1);
        lArrG[iC] = node;
        node.j(iC);
        m(iC);
    }

    public final T b() {
        T[] tArr = this.a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final int c() {
        return b.get(this);
    }

    public final boolean e() {
        return c() == 0;
    }

    public final T f() {
        T t;
        synchronized (this) {
            t = (T) b();
        }
        return t;
    }

    public final boolean h(T node) {
        boolean z;
        synchronized (this) {
            if (node.a() == null) {
                z = false;
            } else {
                i(node.getIndex());
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    public final T i(int index) {
        T[] tArr = this.a;
        C1346t.c(tArr);
        k(c() - 1);
        if (index < c()) {
            n(index, c());
            int i = (index - 1) / 2;
            if (index > 0) {
                T t = tArr[index];
                C1346t.c(t);
                T t2 = tArr[i];
                C1346t.c(t2);
                if (((Comparable) t).compareTo(t2) < 0) {
                    n(index, i);
                    m(i);
                } else {
                    l(index);
                }
            } else {
                l(index);
            }
        }
        T t3 = tArr[c()];
        C1346t.c(t3);
        t3.i(null);
        t3.j(-1);
        tArr[c()] = null;
        return t3;
    }

    public final T j() {
        T t;
        synchronized (this) {
            t = c() > 0 ? (T) i(0) : null;
        }
        return t;
    }
}
