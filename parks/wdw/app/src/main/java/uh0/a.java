package uh0;

import com.looksery.sdk.touch.Gestures;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class a {

    @NotNull
    public static final a a = new a();

    @NotNull
    private static Function5<String, String, g3, n1.m, Integer, Unit> b = v1.v.c(-449689539, false, C0202a.a);

    @NotNull
    private static Function5<String, String, g3, n1.m, Integer, Unit> c = v1.v.c(591785369, false, b.a);

    /* JADX INFO: renamed from: uh0.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C0202a implements Function5<String, String, g3, n1.m, Integer, Unit> {
        public static final C0202a a = new C0202a();

        C0202a() {
        }

        public final void a(String str, String str2, g3 g3Var, n1.m mVar, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(str, "code");
            Intrinsics.checkNotNullParameter(g3Var, "style");
            if ((i & 6) == 0) {
                i2 = (mVar.changed(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 384) == 0) {
                i2 |= mVar.changed(g3Var) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i2 & 1155) == 1154 && mVar.b()) {
                mVar.n();
                return;
            }
            if (n1.w.P()) {
                n1.w.Y(-449689539, i2, -1, "com.mikepenz.markdown.compose.elements.ComposableSingletons$MarkdownCodeKt.lambda$-449689539.<anonymous> (MarkdownCode.kt:62)");
            }
            l.f(str, g3Var, mVar, ((i2 >> 3) & 112) | (i2 & 14), 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((String) obj, (String) obj2, (g3) obj3, (n1.m) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function5<String, String, g3, n1.m, Integer, Unit> {
        public static final b a = new b();

        b() {
        }

        public final void a(String str, String str2, g3 g3Var, n1.m mVar, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(str, "code");
            Intrinsics.checkNotNullParameter(g3Var, "style");
            if ((i & 6) == 0) {
                i2 = (mVar.changed(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 384) == 0) {
                i2 |= mVar.changed(g3Var) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i2 & 1155) == 1154 && mVar.b()) {
                mVar.n();
                return;
            }
            if (n1.w.P()) {
                n1.w.Y(591785369, i2, -1, "com.mikepenz.markdown.compose.elements.ComposableSingletons$MarkdownCodeKt.lambda$591785369.<anonymous> (MarkdownCode.kt:85)");
            }
            l.f(str, g3Var, mVar, ((i2 >> 3) & 112) | (i2 & 14), 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((String) obj, (String) obj2, (g3) obj3, (n1.m) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function5<String, String, g3, n1.m, Integer, Unit> a() {
        return b;
    }

    @NotNull
    public final Function5<String, String, g3, n1.m, Integer, Unit> b() {
        return c;
    }
}
