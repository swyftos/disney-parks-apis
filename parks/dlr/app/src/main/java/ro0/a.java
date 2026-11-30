package ro0;

import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import lg0.e;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import p001qg0.n0;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class a {

    @NotNull
    public static final a a = new a();

    @NotNull
    private static Function5<n0.Success, e, androidx.compose.ui.e, m, Integer, Unit> b = v.c(-1129650913, false, C0086a.a);

    @NotNull
    private static Function5<n0.Success, e, androidx.compose.ui.e, m, Integer, Unit> c = v.c(-2063790006, false, b.a);

    @NotNull
    private static Function5<n0.Success, e, androidx.compose.ui.e, m, Integer, Unit> d = v.c(-322200773, false, c.a);

    /* JADX INFO: renamed from: kg0.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C0086a implements Function5<n0.Success, e, androidx.compose.ui.e, m, Integer, Unit> {
        public static final C0086a a = new C0086a();

        C0086a() {
        }

        public final void a(n0.Success success, e eVar, androidx.compose.ui.e eVar2, m mVar, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(success, "state");
            Intrinsics.checkNotNullParameter(eVar, "components");
            Intrinsics.checkNotNullParameter(eVar2, "modifier");
            if ((i & 6) == 0) {
                i2 = (mVar.changed(success) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= mVar.changed(eVar) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= mVar.changed(eVar2) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i2 & 1171) == 1170 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1129650913, i2, -1, "com.mikepenz.markdown.compose.ComposableSingletons$MarkdownKt.lambda$-1129650913.<anonymous> (Markdown.kt:79)");
            }
            v.i(success, eVar, eVar2, mVar, i2 & 1022, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((n0.Success) obj, (e) obj2, (androidx.compose.ui.e) obj3, (m) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function5<n0.Success, e, androidx.compose.ui.e, m, Integer, Unit> {
        public static final b a = new b();

        b() {
        }

        public final void a(n0.Success success, e eVar, androidx.compose.ui.e eVar2, m mVar, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(success, "state");
            Intrinsics.checkNotNullParameter(eVar, "components");
            Intrinsics.checkNotNullParameter(eVar2, "modifier");
            if ((i & 6) == 0) {
                i2 = (mVar.changed(success) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= mVar.changed(eVar) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= mVar.changed(eVar2) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i2 & 1171) == 1170 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-2063790006, i2, -1, "com.mikepenz.markdown.compose.ComposableSingletons$MarkdownKt.lambda$-2063790006.<anonymous> (Markdown.kt:144)");
            }
            v.i(success, eVar, eVar2, mVar, i2 & 1022, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((n0.Success) obj, (e) obj2, (androidx.compose.ui.e) obj3, (m) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function5<n0.Success, e, androidx.compose.ui.e, m, Integer, Unit> {
        public static final c a = new c();

        c() {
        }

        public final void a(n0.Success success, e eVar, androidx.compose.ui.e eVar2, m mVar, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(success, "state");
            Intrinsics.checkNotNullParameter(eVar, "components");
            Intrinsics.checkNotNullParameter(eVar2, "modifier");
            if ((i & 6) == 0) {
                i2 = (mVar.changed(success) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= mVar.changed(eVar) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= mVar.changed(eVar2) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i2 & 1171) == 1170 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-322200773, i2, -1, "com.mikepenz.markdown.compose.ComposableSingletons$MarkdownKt.lambda$-322200773.<anonymous> (Markdown.kt:204)");
            }
            v.i(success, eVar, eVar2, mVar, i2 & 1022, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((n0.Success) obj, (e) obj2, (androidx.compose.ui.e) obj3, (m) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function5<n0.Success, e, androidx.compose.ui.e, m, Integer, Unit> a() {
        return c;
    }

    @NotNull
    public final Function5<n0.Success, e, androidx.compose.ui.e, m, Integer, Unit> b() {
        return d;
    }
}
