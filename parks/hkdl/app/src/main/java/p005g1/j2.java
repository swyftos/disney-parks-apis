package p005g1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j2 f13664a = new j2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Function3<rc, Composer, Integer, Unit> f13665b = v.c(-1548712596, false, a.f13666a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<rc, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f13666a = new a();

        a() {
        }

        public final void a(rc rcVar, Composer composer, int i6) {
            rc rcVar2;
            int i7;
            if ((i6 & 6) == 0) {
                rcVar2 = rcVar;
                i7 = i6 | (composer.changed(rcVar2) ? 4 : 2);
            } else {
                rcVar2 = rcVar;
                i7 = i6;
            }
            if (!composer.g((i7 & 19) != 18, i7 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-1548712596, i7, -1, "androidx.compose.material3.ComposableSingletons$SnackbarHostKt.lambda$-1548712596.<anonymous> (SnackbarHost.kt:219)");
            }
            id.j(rcVar2, null, false, null, 0L, 0L, 0L, 0L, 0L, composer, i7 & 14, 510);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((rc) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function3<rc, Composer, Integer, Unit> a() {
        return f13665b;
    }
}
