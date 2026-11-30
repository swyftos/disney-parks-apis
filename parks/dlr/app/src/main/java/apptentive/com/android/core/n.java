package apptentive.com.android.core;

import androidx.lifecycle.e0;
import androidx.lifecycle.p0;
import androidx.lifecycle.s0;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0017¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0017¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lapptentive/com/android/core/n;", "T", "Landroidx/lifecycle/p0;", "<init>", "()V", "Landroidx/lifecycle/e0;", "owner", "Landroidx/lifecycle/s0;", "observer", "", "observe", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/s0;)V", "observeForever", "(Landroidx/lifecycle/s0;)V", "removeObserver", "t", "setValue", "(Ljava/lang/Object;)V", "Landroidx/collection/b;", "Lapptentive/com/android/core/n$a;", "a", "Landroidx/collection/b;", "observers", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class n<T> extends p0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.collection.b<a<? super T>> observers = new androidx.collection.b<>();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010¨\u0006\u0012"}, d2 = {"Lapptentive/com/android/core/n$a;", "T", "Landroidx/lifecycle/s0;", "observer", "<init>", "(Landroidx/lifecycle/s0;)V", "value", "", "onChanged", "(Ljava/lang/Object;)V", "b", "()V", "a", "Landroidx/lifecycle/s0;", "()Landroidx/lifecycle/s0;", "", "Z", "pending", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class a<T> implements s0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final s0<T> observer;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean pending;

        public a(@NotNull s0<T> s0Var) {
            Intrinsics.checkNotNullParameter(s0Var, "observer");
            this.observer = s0Var;
        }

        @NotNull
        public final s0<T> a() {
            return this.observer;
        }

        public final void b() {
            this.pending = true;
        }

        public void onChanged(T value) {
            if (this.pending) {
                this.pending = false;
                this.observer.onChanged(value);
            }
        }
    }

    public void observe(@NotNull e0 owner, @NotNull s0<? super T> observer) {
        a<? super T> next;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Iterator<a<? super T>> it = this.observers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.a() != observer);
        if (next != null) {
            return;
        }
        a<? super T> aVar = new a<>(observer);
        this.observers.add(aVar);
        super/*androidx.lifecycle.m0*/.observe(owner, aVar);
    }

    public void observeForever(@NotNull s0<? super T> observer) {
        a<? super T> next;
        Intrinsics.checkNotNullParameter(observer, "observer");
        Iterator<a<? super T>> it = this.observers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.a() != observer);
        if (next != null) {
            return;
        }
        a<? super T> aVar = new a<>(observer);
        this.observers.add(aVar);
        super/*androidx.lifecycle.m0*/.observeForever(aVar);
    }

    public void removeObserver(@NotNull s0<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if ((observer instanceof a) && this.observers.remove(observer)) {
            super/*androidx.lifecycle.m0*/.removeObserver(observer);
            return;
        }
        Iterator<a<? super T>> it = this.observers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "observers.iterator()");
        while (it.hasNext()) {
            a<? super T> next = it.next();
            if (Intrinsics.areEqual(next.a(), observer)) {
                it.remove();
                super/*androidx.lifecycle.m0*/.removeObserver(next);
                return;
            }
        }
    }

    public void setValue(@Nullable T t5) {
        Iterator<a<? super T>> it = this.observers.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        super/*androidx.lifecycle.r0*/.setValue(t5);
    }
}
