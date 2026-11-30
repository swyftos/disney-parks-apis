package hk0;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k4 implements Runnable {
    public final Runnable a;
    public final vn b;
    public final so c;

    public k4(Runnable actualRunnable, vn callsite, so priority) {
        Intrinsics.checkNotNullParameter(actualRunnable, "actualRunnable");
        Intrinsics.checkNotNullParameter(callsite, "callsite");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(actualRunnable, "actualRunnable");
        Intrinsics.checkNotNullParameter(callsite, "callsite");
        Intrinsics.checkNotNullParameter(priority, "priority");
        this.a = actualRunnable;
        this.b = callsite;
        this.c = priority;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yh.a.d(xo.a(this.b, this.c));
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
                this.a.run();
                Unit unit = Unit.INSTANCE;
                c6.a();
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
