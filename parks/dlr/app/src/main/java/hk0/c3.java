package hk0;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c3 implements Callable {
    public final Callable a;
    public final vn b;

    public c3(Callable actualCallable, vn callsite) {
        Intrinsics.checkNotNullParameter(actualCallable, "actualCallable");
        Intrinsics.checkNotNullParameter(callsite, "callsite");
        Intrinsics.checkNotNullParameter(actualCallable, "actualCallable");
        Intrinsics.checkNotNullParameter(callsite, "callsite");
        this.a = actualCallable;
        this.b = callsite;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        yh.a.d(xo.a(this.b, null));
        try {
            vn callsite = this.b;
            r4 r4Var = c6.a;
            Intrinsics.checkNotNullParameter(callsite, "callsite");
            r4 r4Var2 = c6.a;
            e5 function = new e5(callsite);
            r4Var2.getClass();
            Intrinsics.checkNotNullParameter(function, "function");
            fb fbVar = (fb) r4Var2.b.get();
            Intrinsics.checkNotNull(fbVar);
            while (!a0.d1.a(fbVar.b, fbVar.a, (Object) null)) {
            }
            Object obj = fbVar.a;
            try {
                function.invoke(obj);
                if (!Intrinsics.areEqual(obj, fbVar.a)) {
                    throw new IllegalStateException("attempt to release different instance");
                }
                a0.d1.a(fbVar.b, (Object) null, fbVar.a);
                Object objCall = this.a.call();
                c6.a();
                return objCall;
            } catch (Throwable th) {
                if (!Intrinsics.areEqual(obj, fbVar.a)) {
                    throw new IllegalStateException("attempt to release different instance");
                }
                a0.d1.a(fbVar.b, (Object) null, fbVar.a);
                throw th;
            }
        } catch (Throwable th2) {
            c6.a();
            throw th2;
        }
    }
}
