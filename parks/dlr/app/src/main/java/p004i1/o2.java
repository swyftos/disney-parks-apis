package p004i1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import p008n1.m;
import p008n1.w;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final o2 f14392a = new o2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static Function3<ie, m, Integer, Unit> f14393b = v.c(-1548712596, false, a.f14394a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<ie, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14394a = new a();

        a() {
        }

        public final void a(ie ieVar, m mVar, int i6) {
            ie ieVar2;
            int i7;
            if ((i6 & 6) == 0) {
                ieVar2 = ieVar;
                i7 = i6 | (mVar.changed(ieVar2) ? 4 : 2);
            } else {
                ieVar2 = ieVar;
                i7 = i6;
            }
            if (!mVar.e((i7 & 19) != 18, i7 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1548712596, i7, -1, "androidx.compose.material3.ComposableSingletons$SnackbarHostKt.lambda$-1548712596.<anonymous> (SnackbarHost.kt:219)");
            }
            ze.j(ieVar2, null, false, null, 0L, 0L, 0L, 0L, 0L, mVar, i7 & 14, 510);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((ie) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function3<ie, m, Integer, Unit> a() {
        return f14393b;
    }
}
