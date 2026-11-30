package p009o0;

import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s0 f20410a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> f20411b = v.c(759698998, false, d.f20418a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> f20412c = v.c(486633673, false, c.f20417a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> f20413d = v.c(444370233, false, b.f20416a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> f20414e = v.c(-665310900, false, a.f20415a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20415a = new a();

        a() {
        }

        public final void a(Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= composer.R(function2) ? 4 : 2;
            }
            if (!composer.g((i6 & 19) != 18, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-665310900, i6, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda$-665310900.<anonymous> (BasicTextField.kt:977)");
            }
            function2.invoke(composer, Integer.valueOf(i6 & 14));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f20416a = new b();

        b() {
        }

        public final void a(Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= composer.R(function2) ? 4 : 2;
            }
            if (!composer.g((i6 & 19) != 18, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(444370233, i6, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda$444370233.<anonymous> (BasicTextField.kt:937)");
            }
            function2.invoke(composer, Integer.valueOf(i6 & 14));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f20417a = new c();

        c() {
        }

        public final void a(Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= composer.R(function2) ? 4 : 2;
            }
            if (!composer.g((i6 & 19) != 18, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(486633673, i6, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda$486633673.<anonymous> (BasicTextField.kt:893)");
            }
            function2.invoke(composer, Integer.valueOf(i6 & 14));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f20418a = new d();

        d() {
        }

        public final void a(Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= composer.R(function2) ? 4 : 2;
            }
            if (!composer.g((i6 & 19) != 18, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(759698998, i6, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda$759698998.<anonymous> (BasicTextField.kt:736)");
            }
            function2.invoke(composer, Integer.valueOf(i6 & 14));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> a() {
        return f20412c;
    }

    public final Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> b() {
        return f20411b;
    }
}
