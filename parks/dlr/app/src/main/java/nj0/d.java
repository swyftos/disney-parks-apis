package nj0;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class d {

    @NotNull
    public static final d a = new d();

    @NotNull
    private static Function2<n1.m, Integer, Unit> b = v.c(-2058916284, false, new Function2() { // from class: nj0.a
        public final Object invoke(Object obj, Object obj2) {
            return d.e((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> c = v.c(-362906671, false, new Function2() { // from class: nj0.b
        public final Object invoke(Object obj, Object obj2) {
            return d.f((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> d = v.c(-484987384, false, new Function2() { // from class: nj0.c
        public final Object invoke(Object obj, Object obj2) {
            return d.g((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-2058916284, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposableSingletons$ComposedEntryPlaceholderKt.lambda$-2058916284.<anonymous> (ComposedEntryPlaceholder.kt:45)");
            }
            m.f(mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit f(n1.m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-362906671, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposableSingletons$ComposedEntryPlaceholderKt.lambda$-362906671.<anonymous> (ComposedEntryPlaceholder.kt:95)");
            }
            m.h(true, 0.0f, 0.0f, mVar, 6, 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit g(n1.m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-484987384, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposableSingletons$ComposedEntryPlaceholderKt.lambda$-484987384.<anonymous> (ComposedEntryPlaceholder.kt:104)");
            }
            m.h(false, 0.0f, 0.0f, mVar, 6, 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> d() {
        return b;
    }
}
