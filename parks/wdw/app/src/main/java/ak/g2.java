package ak;

import ak.k7;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public abstract class g2<CONTEXT extends k7> {

    @NotNull
    public final po0.d0<t1> a;

    @NotNull
    public final p3 b;

    @Nullable
    public String c;

    @Nullable
    public Bitmap d;

    public g2(@NotNull po0.d0<t1> d0Var, @NotNull p3 p3Var) {
        Intrinsics.checkNotNullParameter(d0Var, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(p3Var, "glassPane");
        this.a = d0Var;
        this.b = p3Var;
    }

    @NotNull
    public abstract cj.c a();

    @Nullable
    public final Object b(@NotNull k7 k7Var, @NotNull ContinuationImpl continuationImpl) {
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
                c(k7Var);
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

    public abstract void c(@NotNull CONTEXT context);

    public final void d(@NotNull Throwable th2) {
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

    @Nullable
    public final ViewGroup e() {
        return ((rm) this.b).h.get();
    }

    @Nullable
    public abstract Object f(@NotNull k7 k7Var, @NotNull ContinuationImpl continuationImpl);

    public abstract boolean g(@NotNull CONTEXT context);

    @NotNull
    public final String h() {
        String str = ((rm) this.b).e;
        return str == null ? ResidentOffersDataFactory.EMPTY_STRING : str;
    }

    @Nullable
    public final String i() {
        return ((rm) this.b).d;
    }

    public abstract void j();
}
