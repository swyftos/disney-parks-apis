package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class c6 {
    public static final r4 a;

    static {
        a2 a2Var = a2.l;
        y2 y2Var = y2.l;
        a = new r4(a2Var);
        new r4(y2Var);
    }

    public static final void a() {
        r4 r4Var = a;
        b4 function = b4.l;
        r4Var.getClass();
        Intrinsics.checkNotNullParameter(function, "function");
        fb fbVar = (fb) r4Var.b.get();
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
        } catch (Throwable th) {
            if (!Intrinsics.areEqual(obj, fbVar.a)) {
                throw new IllegalStateException("attempt to release different instance");
            }
            a0.d1.a(fbVar.b, (Object) null, fbVar.a);
            throw th;
        }
    }
}
