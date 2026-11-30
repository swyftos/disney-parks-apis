package hc;

import androidx.compose.foundation.layout.e3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import b1.y5;
import b3.h;
import g3.z2;
import k3.d0;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import r3.f;
import r3.j;
import r3.k;
import r3.q;
import r3.s;
import s1.v;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
public final class b {
    public static final b a = new b();
    public static Function3<e3, Composer, Integer, Unit> b = v.c(1184056179, false, a.a);
    public static Function3<e3, Composer, Integer, Unit> c = v.c(-1851340786, false, C0050b.a);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/layout/e3;", "", "a", "(Landroidx/compose/foundation/layout/e3;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 5, 1})
    static final class a extends Lambda implements Function3<e3, Composer, Integer, Unit> {
        public static final a a = new a();

        a() {
            super(3);
        }

        public final void a(e3 e3Var, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(e3Var, "$this$TextButton");
            if ((i & 81) == 16 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1184056179, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.error.ComposableSingletons$ActionButtonRowKt.lambda-1.<anonymous> (ActionButtonRow.kt:54)");
            }
            y5.l(h.a(ac.b.y, composer, 0), (Modifier) null, 0L, 0L, (y) null, (d0) null, l.b.d(), 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, new z2(i0.b.j(), w.f(24), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, (j) null, (r3.l) null, 0L, (s) null, (g3.i0) null, (r3.h) null, (f) null, (r3.e) null, 4194300, (DefaultConstructorMarker) null), composer, 0, 1572864, 65470);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((e3) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: hc.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/layout/e3;", "", "a", "(Landroidx/compose/foundation/layout/e3;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 5, 1})
    static final class C0050b extends Lambda implements Function3<e3, Composer, Integer, Unit> {
        public static final C0050b a = new C0050b();

        C0050b() {
            super(3);
        }

        public final void a(e3 e3Var, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(e3Var, "$this$TextButton");
            if ((i & 81) == 16 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1851340786, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.error.ComposableSingletons$ActionButtonRowKt.lambda-2.<anonymous> (ActionButtonRow.kt:66)");
            }
            y5.l(h.a(ac.b.A, composer, 0), (Modifier) null, 0L, 0L, (y) null, (d0) null, l.b.d(), 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, new z2(i0.b.j(), w.f(24), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, (j) null, (r3.l) null, 0L, (s) null, (g3.i0) null, (r3.h) null, (f) null, (r3.e) null, 4194300, (DefaultConstructorMarker) null), composer, 0, 1572864, 65470);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((e3) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function3<e3, Composer, Integer, Unit> a() {
        return b;
    }

    public final Function3<e3, Composer, Integer, Unit> b() {
        return c;
    }
}
