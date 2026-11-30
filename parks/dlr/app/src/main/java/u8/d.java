package u8;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rc.a;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
public final class d {

    @NotNull
    public static final d a = new d();

    @NotNull
    public static Function3<u8.f0, m, Integer, Unit> b = v.c(-1215153185, false, f0.l);

    /* JADX INFO: renamed from: ic.d$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu8/f0;", "it", "", "a", "(Lu8/f0;Ln1/m;I)V"}, k = 3, mv = {1, 5, 1})
    static final class f0 extends Lambda implements Function3<u8.f0, m, Integer, Unit> {
        public static final f0 l = new f0();

        f0() {
            super(3);
        }

        public final void a(@NotNull u8.f0 f0Var, @Nullable m mVar, int i) {
            Intrinsics.checkNotNullParameter(f0Var, "it");
            if (w.P()) {
                w.Y(-1215153185, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.ComposableSingletons$AssuranceNavHostKt.lambda-1.<anonymous> (AssuranceNavHost.kt:65)");
            }
            a.a(mVar, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((u8.f0) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function3<u8.f0, m, Integer, Unit> a() {
        return b;
    }
}
