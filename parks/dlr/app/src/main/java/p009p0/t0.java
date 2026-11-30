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
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final t0 f20946a = new t0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static Function3<Function2<? super m, ? super Integer, Unit>, m, Integer, Unit> f20947b = v.c(559628295, false, a.f20948a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<Function2<? super m, ? super Integer, ? extends Unit>, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20948a = new a();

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
                w.Y(559628295, i6, -1, "androidx.compose.foundation.text.ComposableSingletons$CoreTextFieldKt.lambda$559628295.<anonymous> (CoreTextField.kt:209)");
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
        return f20947b;
    }
}
