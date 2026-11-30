package t0;

import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f21920a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Function5<r0.g, v0.i, Function0<? extends u2.r>, Composer, Integer, Unit> f21921b = s1.v.c(129995601, false, b.f21925a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Function5<r0.g, v0.i, Function0<? extends u2.r>, Composer, Integer, Unit> f21922c = s1.v.c(636288403, false, c.f21926a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Function5<r0.g, v0.i, Function0<? extends u2.r>, Composer, Integer, Unit> f21923d = s1.v.c(-1357803046, false, a.f21924a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function5<r0.g, v0.i, Function0<? extends u2.r>, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f21924a = new a();

        a() {
        }

        public final void a(r0.g gVar, v0.i iVar, Function0<? extends u2.r> function0, Composer composer, int i6) {
            int i7;
            if ((i6 & 6) == 0) {
                i7 = ((i6 & 8) == 0 ? composer.changed(gVar) : composer.R(gVar) ? 4 : 2) | i6;
            } else {
                i7 = i6;
            }
            if ((i6 & 48) == 0) {
                i7 |= (i6 & 64) == 0 ? composer.changed(iVar) : composer.R(iVar) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                i7 |= composer.R(function0) ? 256 : 128;
            }
            if (!composer.g((i7 & 1171) != 1170, i7 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1357803046, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$-1357803046.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:99)");
            }
            c0.q(gVar, iVar, function0, composer, i7 & 1022);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((r0.g) obj, (v0.i) obj2, (Function0) obj3, (Composer) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function5<r0.g, v0.i, Function0<? extends u2.r>, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21925a = new b();

        b() {
        }

        public final void a(r0.g gVar, v0.i iVar, Function0<? extends u2.r> function0, Composer composer, int i6) {
            int i7;
            if ((i6 & 6) == 0) {
                i7 = ((i6 & 8) == 0 ? composer.changed(gVar) : composer.R(gVar) ? 4 : 2) | i6;
            } else {
                i7 = i6;
            }
            if ((i6 & 48) == 0) {
                i7 |= (i6 & 64) == 0 ? composer.changed(iVar) : composer.R(iVar) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                i7 |= composer.R(function0) ? 256 : 128;
            }
            if (!composer.g((i7 & 1171) != 1170, i7 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(129995601, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$129995601.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:75)");
            }
            c0.q(gVar, iVar, function0, composer, i7 & 1022);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((r0.g) obj, (v0.i) obj2, (Function0) obj3, (Composer) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function5<r0.g, v0.i, Function0<? extends u2.r>, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f21926a = new c();

        c() {
        }

        public final void a(r0.g gVar, v0.i iVar, Function0<? extends u2.r> function0, Composer composer, int i6) {
            int i7;
            if ((i6 & 6) == 0) {
                i7 = ((i6 & 8) == 0 ? composer.changed(gVar) : composer.R(gVar) ? 4 : 2) | i6;
            } else {
                i7 = i6;
            }
            if ((i6 & 48) == 0) {
                i7 |= (i6 & 64) == 0 ? composer.changed(iVar) : composer.R(iVar) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                i7 |= composer.R(function0) ? 256 : 128;
            }
            if (!composer.g((i7 & 1171) != 1170, i7 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(636288403, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$636288403.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:90)");
            }
            c0.q(gVar, iVar, function0, composer, i7 & 1022);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((r0.g) obj, (v0.i) obj2, (Function0) obj3, (Composer) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function5<r0.g, v0.i, Function0<? extends u2.r>, Composer, Integer, Unit> a() {
        return f21923d;
    }

    public final Function5<r0.g, v0.i, Function0<? extends u2.r>, Composer, Integer, Unit> b() {
        return f21922c;
    }
}
