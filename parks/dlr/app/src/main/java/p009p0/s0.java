package p009p0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import p008n1.m;
import p008n1.w;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final s0 f20906a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static Function3<Function2<? super m, ? super Integer, Unit>, m, Integer, Unit> f20907b = v.c(759698998, false, d.f20914a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static Function3<Function2<? super m, ? super Integer, Unit>, m, Integer, Unit> f20908c = v.c(486633673, false, c.f20913a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static Function3<Function2<? super m, ? super Integer, Unit>, m, Integer, Unit> f20909d = v.c(444370233, false, b.f20912a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static Function3<Function2<? super m, ? super Integer, Unit>, m, Integer, Unit> f20910e = v.c(-665310900, false, a.f20911a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<Function2<? super m, ? super Integer, ? extends Unit>, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20911a = new a();

        a() {
        }

        public final void a(Function2<? super m, ? super Integer, Unit> function2, m mVar, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= mVar.P(function2) ? 4 : 2;
            }
            if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-665310900, i6, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda$-665310900.<anonymous> (BasicTextField.kt:977)");
            }
            function2.invoke(mVar, Integer.valueOf(i6 & 14));
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Function2) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<Function2<? super m, ? super Integer, ? extends Unit>, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f20912a = new b();

        b() {
        }

        public final void a(Function2<? super m, ? super Integer, Unit> function2, m mVar, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= mVar.P(function2) ? 4 : 2;
            }
            if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(444370233, i6, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda$444370233.<anonymous> (BasicTextField.kt:937)");
            }
            function2.invoke(mVar, Integer.valueOf(i6 & 14));
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Function2) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<Function2<? super m, ? super Integer, ? extends Unit>, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f20913a = new c();

        c() {
        }

        public final void a(Function2<? super m, ? super Integer, Unit> function2, m mVar, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= mVar.P(function2) ? 4 : 2;
            }
            if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(486633673, i6, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda$486633673.<anonymous> (BasicTextField.kt:893)");
            }
            function2.invoke(mVar, Integer.valueOf(i6 & 14));
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Function2) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function3<Function2<? super m, ? super Integer, ? extends Unit>, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f20914a = new d();

        d() {
        }

        public final void a(Function2<? super m, ? super Integer, Unit> function2, m mVar, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= mVar.P(function2) ? 4 : 2;
            }
            if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(759698998, i6, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda$759698998.<anonymous> (BasicTextField.kt:736)");
            }
            function2.invoke(mVar, Integer.valueOf(i6 & 14));
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Function2) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function3<Function2<? super m, ? super Integer, Unit>, m, Integer, Unit> a() {
        return f20908c;
    }

    @NotNull
    public final Function3<Function2<? super m, ? super Integer, Unit>, m, Integer, Unit> b() {
        return f20907b;
    }
}
