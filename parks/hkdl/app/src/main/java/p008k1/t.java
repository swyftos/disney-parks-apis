package p008k1;

import androidx.collection.h1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.p;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import x1.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H ¢\u0006\u0004\b\t\u0010\nJ3\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H ¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH ¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000eH ¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0010¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0010¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b#\u0010\u0018J\u000f\u0010%\u001a\u00020$H\u0010¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0010¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0007H\u0010¢\u0006\u0004\b(\u0010\u0003J\u0017\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H ¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H ¢\u0006\u0004\b-\u0010,J+\u00102\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)2\u0006\u0010/\u001a\u00020.2\n\u00101\u001a\u0006\u0012\u0002\b\u000300H ¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u0004\u0018\u00010.2\u0006\u0010*\u001a\u00020)H\u0010¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b6\u0010\u0018R\u0018\u0010;\u001a\u000607j\u0002`88 X \u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8 X \u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020<8 X \u0004¢\u0006\u0006\u001a\u0004\b@\u0010>R\u0014\u0010C\u001a\u00020<8 X \u0004¢\u0006\u0006\u001a\u0004\bB\u0010>R\u0016\u0010G\u001a\u0004\u0018\u00010D8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8&X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0016\u0010\u0005\u001a\u0004\u0018\u00010L8 X \u0004¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006O"}, d2 = {"Lk1/t;", "", "<init>", "()V", "Lk1/j0;", "composition", "Lkotlin/Function0;", "", "content", "a", "(Lk1/j0;Lkotlin/jvm/functions/Function2;)V", "Lk1/e3;", "shouldPause", "Landroidx/collection/h1;", "Landroidx/compose/runtime/p;", "b", "(Lk1/j0;Lk1/e3;Lkotlin/jvm/functions/Function2;)Landroidx/collection/h1;", "invalidScopes", "q", "(Lk1/j0;Lk1/e3;Landroidx/collection/h1;)Landroidx/collection/h1;", "scope", "t", "(Landroidx/compose/runtime/p;)V", "n", "(Lk1/j0;)V", "", "Lx1/e;", "table", "r", "(Ljava/util/Set;)V", "Landroidx/compose/runtime/Composer;", "composer", "s", "(Landroidx/compose/runtime/Composer;)V", "w", "x", "Lk1/a2;", "j", "()Lk1/a2;", "v", "d", "Lk1/k1;", "reference", "m", "(Lk1/k1;)V", "c", "Lk1/j1;", "data", "Lk1/c;", "applier", "o", "(Lk1/k1;Lk1/j1;Lk1/c;)V", "p", "(Lk1/k1;)Lk1/j1;", "u", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "h", "()J", "compositeKeyHashCode", "", "f", "()Z", "collectingParameterInformation", "g", "collectingSourceInformation", "e", "collectingCallByInformation", "Lk1/e0;", "l", "()Lk1/e0;", "observerHolder", "Lkotlin/coroutines/CoroutineContext;", "k", "()Lkotlin/coroutines/CoroutineContext;", "effectCoroutineContext", "Lk1/s;", "i", "()Lk1/s;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class t {
    public abstract void a(j0 composition, Function2<? super Composer, ? super Integer, Unit> content);

    public abstract h1<p> b(j0 composition, e3 shouldPause, Function2<? super Composer, ? super Integer, Unit> content);

    public abstract void c(k1 reference);

    public void d() {
    }

    public abstract boolean e();

    /* JADX INFO: renamed from: f */
    public abstract boolean getCollectingParameterInformation();

    /* JADX INFO: renamed from: g */
    public abstract boolean getCollectingSourceInformation();

    /* JADX INFO: renamed from: h */
    public abstract long getCompositeKeyHashCode();

    public abstract s i();

    public a2 j() {
        return u.f19191a;
    }

    /* JADX INFO: renamed from: k */
    public abstract CoroutineContext getEffectCoroutineContext();

    /* JADX INFO: renamed from: l */
    public e0 getObserverHolder() {
        return null;
    }

    public abstract void m(k1 reference);

    public abstract void n(j0 composition);

    public abstract void o(k1 reference, j1 data, c<?> applier);

    public j1 p(k1 reference) {
        return null;
    }

    public abstract h1<p> q(j0 composition, e3 shouldPause, h1<p> invalidScopes);

    public void r(Set<e> table) {
    }

    public void s(Composer composer) {
    }

    public abstract void t(p scope);

    public abstract void u(j0 composition);

    public void v() {
    }

    public void w(Composer composer) {
    }

    public abstract void x(j0 composition);
}
