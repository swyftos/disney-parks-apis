package yj;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import yj.k7;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class g2<CONTEXT extends k7> {
    public final ln0.d0<t1> a;
    public final p3 b;
    public String c;
    public Bitmap d;

    public g2(ln0.d0<t1> d0Var, p3 p3Var) {
        Intrinsics.checkNotNullParameter(d0Var, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(p3Var, "glassPane");
        this.a = d0Var;
        this.b = p3Var;
    }

    public abstract aj.c a();

    public final Object b(k7 k7Var, ContinuationImpl continuationImpl) {
        if (g(k7Var)) {
            this.a.h(t1.c.a);
        }
        if (i() == null) {
            a().h("Failed to capture screen, no screenview");
            t1.b.d dVar = t1.b.d.a;
            Intrinsics.checkNotNullParameter(dVar, "reason");
            this.a.h(new t1.a(dVar, h()));
        } else {
            if (e() != null) {
                d(k7Var);
                if (g(k7Var)) {
                    j();
                }
                Object objF = f(k7Var, continuationImpl);
                return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : Unit.INSTANCE;
            }
            a().h("Failed to capture screen, decorView is null");
            t1.b.e eVar = t1.b.e.a;
            Intrinsics.checkNotNullParameter(eVar, "reason");
            this.a.h(new t1.a(eVar, h()));
        }
        return Unit.INSTANCE;
    }

    public final void c(Throwable th2) {
        t1.b bVar;
        Intrinsics.checkNotNullParameter(th2, "exception");
        if (th2 instanceof OutOfMemoryError) {
            bVar = t1.b.f.a;
        } else {
            Intrinsics.checkNotNullParameter(th2, "<this>");
            String message = th2.getMessage();
            bVar = (message == null || !StringsKt.contains$default(message, "hardware bitmap", false, 2, (Object) null)) ? t1.b.e.a : t1.b.a.a;
        }
        a().i(th2, "Failed to capture screen: " + bVar);
        Intrinsics.checkNotNullParameter(bVar, "reason");
        this.a.h(new t1.a(bVar, h()));
    }

    public abstract void d(CONTEXT context);

    public final ViewGroup e() {
        return ((rm) this.b).h.get();
    }

    public abstract Object f(k7 k7Var, ContinuationImpl continuationImpl);

    public abstract boolean g(CONTEXT context);

    public final String h() {
        String str = ((rm) this.b).e;
        return str == null ? "" : str;
    }

    public final String i() {
        return ((rm) this.b).d;
    }

    public abstract void j();
}
