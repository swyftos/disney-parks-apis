package b0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8865a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Function3<ContextMenuColors, Composer, Integer, Unit> f8866b = s1.v.c(-355168742, false, C0125a.f8867a);

    /* JADX INFO: renamed from: b0.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C0125a implements Function3<ContextMenuColors, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0125a f8867a = new C0125a();

        C0125a() {
        }

        public final void a(ContextMenuColors contextMenuColors, Composer composer, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= composer.changed(contextMenuColors) ? 4 : 2;
            }
            if (!composer.g((i6 & 19) != 18, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-355168742, i6, -1, "androidx.compose.foundation.contextmenu.ComposableSingletons$ContextMenuUi_androidKt.lambda$-355168742.<anonymous> (ContextMenuUi.android.kt:305)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            p pVar = p.f8910a;
            androidx.compose.foundation.layout.p.b(androidx.compose.foundation.h.d(g3.i(g3.h(o2.p(companion, 0.0f, pVar.e(), 1, null), 0.0f, 1, null), pVar.d()), contextMenuColors.getIconColor(), null, 2, null), composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((ContextMenuColors) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function3<ContextMenuColors, Composer, Integer, Unit> a() {
        return f8866b;
    }
}
