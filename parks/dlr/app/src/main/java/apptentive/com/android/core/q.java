package apptentive.com.android.core;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0006\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\b\u0010\u0005J+\u0010\u000b\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0006\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0003\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R&\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\t0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00008V@TX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0005¨\u0006\u0019"}, d2 = {"Lapptentive/com/android/core/q;", "T", "", "_value", "<init>", "(Ljava/lang/Object;)V", "value", "", "notifyObservers", "Lkotlin/Function1;", "observer", "notifyObserver", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V", "Lapptentive/com/android/core/u;", "observe", "(Lkotlin/jvm/functions/Function1;)Lapptentive/com/android/core/u;", "removeObserver", "(Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/Object;", "", "observers", "Ljava/util/Set;", "getValue", "()Ljava/lang/Object;", "setValue", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class q<T> {
    private T _value;

    @NotNull
    private final Set<Function1<T, Unit>> observers = new LinkedHashSet();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"apptentive/com/android/core/q$a", "Lapptentive/com/android/core/u;", "", "a", "()V", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q<T> f7993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f7994b;

        /* JADX WARN: Multi-variable type inference failed */
        a(q<T> qVar, Function1<? super T, Unit> function1) {
            this.f7993a = qVar;
            this.f7994b = function1;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // apptentive.com.android.core.u
        public void a() {
            this.f7993a.removeObserver((Function1<? super T, Unit>) this.f7994b);
        }
    }

    public q(T t5) {
        this._value = t5;
    }

    private final void notifyObserver(Function1<? super T, Unit> observer, T value) {
        observer.invoke(value);
    }

    private final void notifyObservers(T value) {
        Iterator it = CollectionsKt.toList(this.observers).iterator();
        while (it.hasNext()) {
            notifyObserver((Function1) it.next(), value);
        }
    }

    public T getValue() {
        return this._value;
    }

    @NotNull
    public final u observe(@NotNull Function1<? super T, Unit> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.observers.add(observer);
        notifyObserver(observer, getValue());
        return new a(this, observer);
    }

    public final void removeObserver(@NotNull Function1<? super T, Unit> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.observers.remove(observer);
    }

    protected void setValue(T t5) {
        this._value = t5;
        notifyObservers(t5);
    }
}
