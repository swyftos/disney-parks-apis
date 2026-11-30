package yj;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class r4<V extends View> extends qi.a {
    public final WeakReference<V> i;

    public static final class a extends Lambda implements Function1<V, Unit> {
        public final /* synthetic */ r4<V> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(r4<V> r4Var) {
            super(1);
            this.a = r4Var;
        }

        public final Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((View) obj, "$this$forView");
            r4.super.i();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(V v, ej.f fVar) {
        super(fVar);
        Intrinsics.checkNotNullParameter(v, "view");
        Intrinsics.checkNotNullParameter(fVar, "debouncer");
        this.i = new WeakReference<>(v);
    }

    @Override // qi.a
    public final void i() {
        l(new a(this));
    }

    public final <T> T l(Function1<? super V, ? extends T> function1) {
        Intrinsics.checkNotNullParameter(function1, "body");
        V v = this.i.get();
        if (v != null) {
            return (T) function1.invoke(v);
        }
        return null;
    }
}
