package u0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final s f22058a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static Function5<s0.g, w0.i, Function0<? extends x2.r>, p008n1.m, Integer, Unit> f22059b = v1.v.c(129995601, false, b.f22063a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static Function5<s0.g, w0.i, Function0<? extends x2.r>, p008n1.m, Integer, Unit> f22060c = v1.v.c(636288403, false, c.f22064a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static Function5<s0.g, w0.i, Function0<? extends x2.r>, p008n1.m, Integer, Unit> f22061d = v1.v.c(-1357803046, false, a.f22062a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function5<s0.g, w0.i, Function0<? extends x2.r>, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f22062a = new a();

        a() {
        }

        public final void a(s0.g gVar, w0.i iVar, Function0<? extends x2.r> function0, p008n1.m mVar, int i6) {
            int i7;
            if ((i6 & 6) == 0) {
                i7 = ((i6 & 8) == 0 ? mVar.changed(gVar) : mVar.P(gVar) ? 4 : 2) | i6;
            } else {
                i7 = i6;
            }
            if ((i6 & 48) == 0) {
                i7 |= (i6 & 64) == 0 ? mVar.changed(iVar) : mVar.P(iVar) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                i7 |= mVar.P(function0) ? 256 : 128;
            }
            if (!mVar.e((i7 & 1171) != 1170, i7 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1357803046, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$-1357803046.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:99)");
            }
            c0.q(gVar, iVar, function0, mVar, i7 & 1022);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((s0.g) obj, (w0.i) obj2, (Function0) obj3, (p008n1.m) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function5<s0.g, w0.i, Function0<? extends x2.r>, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f22063a = new b();

        b() {
        }

        public final void a(s0.g gVar, w0.i iVar, Function0<? extends x2.r> function0, p008n1.m mVar, int i6) {
            int i7;
            if ((i6 & 6) == 0) {
                i7 = ((i6 & 8) == 0 ? mVar.changed(gVar) : mVar.P(gVar) ? 4 : 2) | i6;
            } else {
                i7 = i6;
            }
            if ((i6 & 48) == 0) {
                i7 |= (i6 & 64) == 0 ? mVar.changed(iVar) : mVar.P(iVar) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                i7 |= mVar.P(function0) ? 256 : 128;
            }
            if (!mVar.e((i7 & 1171) != 1170, i7 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(129995601, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$129995601.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:75)");
            }
            c0.q(gVar, iVar, function0, mVar, i7 & 1022);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((s0.g) obj, (w0.i) obj2, (Function0) obj3, (p008n1.m) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function5<s0.g, w0.i, Function0<? extends x2.r>, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f22064a = new c();

        c() {
        }

        public final void a(s0.g gVar, w0.i iVar, Function0<? extends x2.r> function0, p008n1.m mVar, int i6) {
            int i7;
            if ((i6 & 6) == 0) {
                i7 = ((i6 & 8) == 0 ? mVar.changed(gVar) : mVar.P(gVar) ? 4 : 2) | i6;
            } else {
                i7 = i6;
            }
            if ((i6 & 48) == 0) {
                i7 |= (i6 & 64) == 0 ? mVar.changed(iVar) : mVar.P(iVar) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                i7 |= mVar.P(function0) ? 256 : 128;
            }
            if (!mVar.e((i7 & 1171) != 1170, i7 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(636288403, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$636288403.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:90)");
            }
            c0.q(gVar, iVar, function0, mVar, i7 & 1022);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((s0.g) obj, (w0.i) obj2, (Function0) obj3, (p008n1.m) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function5<s0.g, w0.i, Function0<? extends x2.r>, p008n1.m, Integer, Unit> a() {
        return f22061d;
    }

    @NotNull
    public final Function5<s0.g, w0.i, Function0<? extends x2.r>, p008n1.m, Integer, Unit> b() {
        return f22060c;
    }
}
