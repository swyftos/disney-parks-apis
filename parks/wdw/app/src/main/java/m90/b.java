package m90;

import androidx.lifecycle.e0;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lm90/b;", "T", "Landroidx/lifecycle/r0;", "<init>", "()V", "Landroidx/lifecycle/e0;", "owner", "Landroidx/lifecycle/s0;", "observer", "", "observe", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/s0;)V", "value", "setValue", "(Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isConsumed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "profile-qr-toolbox_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public final class b<T> extends r0<T> {

    @NotNull
    private final AtomicBoolean isConsumed = new AtomicBoolean(true);

    @Metadata(k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    static final class a implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(b bVar, s0 s0Var, Object obj) {
        if (bVar.isConsumed.compareAndSet(false, true)) {
            s0Var.onChanged(obj);
        }
        return Unit.INSTANCE;
    }

    public void observe(@NotNull e0 owner, @NotNull final s0<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        super/*androidx.lifecycle.m0*/.observe(owner, new a(new Function1() { // from class: m90.a
            public final Object invoke(Object obj) {
                return b.b(this.a, observer, obj);
            }
        }));
    }

    public void setValue(T value) {
        this.isConsumed.set(false);
        super.setValue(value);
    }
}
