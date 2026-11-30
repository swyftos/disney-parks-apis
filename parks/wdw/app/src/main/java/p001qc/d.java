package p001qc;

import androidx.compose.foundation.layout.f3;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import c1.oa;
import e3.h;
import hc.b;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import n1.m;
import n1.w;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.f;
import u3.j;
import u3.k;
import u3.l;
import u3.q;
import u3.s;
import v1.v;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
public final class d {

    @NotNull
    public static final d a = new d();

    @NotNull
    public static Function3<f3, m, Integer, Unit> b = v.c(-1192096719, false, a.l);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/layout/f3;", "", "a", "(Landroidx/compose/foundation/layout/f3;Ln1/m;I)V"}, k = 3, mv = {1, 5, 1})
    static final class a extends Lambda implements Function3<f3, m, Integer, Unit> {
        public static final a l = new a();

        a() {
            super(3);
        }

        public final void a(@NotNull f3 f3Var, @Nullable m mVar, int i) {
            Intrinsics.checkNotNullParameter(f3Var, "$this$OutlinedButton");
            if ((i & 81) == 16 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1192096719, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.ComposableSingletons$ActionButtonRowKt.lambda-1.<anonymous> (ActionButtonRow.kt:75)");
            }
            String strA = h.a(b.quick_connect_screen_button_cancel, mVar, 0);
            sc.a aVar = sc.a.a;
            oa.l(strA, (e) null, 0L, 0L, (z) null, (e0) null, aVar.d().a().getFamily(), 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(i0.b.k(), x3.w.i(aVar.d().a().getSize().getMedium()), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j) null, (l) null, 0L, (s) null, (o0) null, (u3.h) null, (f) null, (u3.e) null, 4194300, (DefaultConstructorMarker) null), mVar, 1572864, 1572864, 65470);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((f3) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function3<f3, m, Integer, Unit> a() {
        return b;
    }
}
