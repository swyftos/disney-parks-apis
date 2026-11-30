package bc;

import androidx.compose.runtime.Composer;
import androidx.navigation.f0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
public final class d {
    public static final d a = new d();
    public static Function3<f0, Composer, Integer, Unit> b = v.c(-1215153185, false, a.a);

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/navigation/f0;", "it", "", "a", "(Landroidx/navigation/f0;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 5, 1})
    static final class a extends Lambda implements Function3<f0, Composer, Integer, Unit> {
        public static final a a = new a();

        a() {
            super(3);
        }

        public final void a(f0 f0Var, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(f0Var, "it");
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1215153185, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.ComposableSingletons$AssuranceNavHostKt.lambda-1.<anonymous> (AssuranceNavHost.kt:65)");
            }
            kc.a.a(composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((f0) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function3<f0, Composer, Integer, Unit> a() {
        return b;
    }
}
