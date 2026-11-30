package c0;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f8327a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static Function3<ContextMenuColors, p008n1.m, Integer, Unit> f8328b = v1.v.c(-355168742, false, C0111a.f8329a);

    /* JADX INFO: renamed from: c0.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C0111a implements Function3<ContextMenuColors, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0111a f8329a = new C0111a();

        C0111a() {
        }

        public final void a(ContextMenuColors contextMenuColors, p008n1.m mVar, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= mVar.changed(contextMenuColors) ? 4 : 2;
            }
            if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-355168742, i6, -1, "androidx.compose.foundation.contextmenu.ComposableSingletons$ContextMenuUi_androidKt.lambda$-355168742.<anonymous> (ContextMenuUi.android.kt:305)");
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            p pVar = p.f8372a;
            androidx.compose.foundation.layout.q.b(androidx.compose.foundation.h.d(i3.i(i3.h(p2.p(companion, 0.0f, pVar.e(), 1, null), 0.0f, 1, null), pVar.d()), contextMenuColors.getIconColor(), null, 2, null), mVar, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((ContextMenuColors) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function3<ContextMenuColors, p008n1.m, Integer, Unit> a() {
        return f8328b;
    }
}
