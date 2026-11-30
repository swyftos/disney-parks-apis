package kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import b1.y5;
import g3.z2;
import k3.d0;
import k3.l;
import k3.y;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import r3.j;
import r3.k;
import s1.v;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
public final class c {
    public static final c a = new c();
    public static Function2<Composer, Integer, Unit> b = v.c(1143673396, false, a.a);
    public static Function2<Composer, Integer, Unit> c = v.c(-1488996053, false, b.a);

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 5, 1})
    static final class a extends Lambda implements Function2<Composer, Integer, Unit> {
        public static final a a = new a();

        a() {
            super(2);
        }

        public final void a(Composer composer, int i) {
            if ((i & 11) == 2 && composer.c()) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(1143673396, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.ComposableSingletons$SymbolRowKt.lambda-1.<anonymous> (SymbolRow.kt:49)");
            }
            y5.l("", (Modifier) null, 0L, 0L, (y) null, (d0) null, (l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 6, 0, 131070);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 5, 1})
    static final class b extends Lambda implements Function2<Composer, Integer, Unit> {
        public static final b a = new b();

        b() {
            super(2);
        }

        public final void a(Composer composer, int i) {
            if ((i & 11) == 2 && composer.c()) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-1488996053, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.ComposableSingletons$SymbolRowKt.lambda-2.<anonymous> (SymbolRow.kt:58)");
            }
            y5.l("0", (Modifier) null, i0.b.j(), w.f(28), (y) null, (d0) null, l.b.d(), 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 3462, 0, 130994);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function2<Composer, Integer, Unit> a() {
        return b;
    }

    public final Function2<Composer, Integer, Unit> b() {
        return c;
    }
}
