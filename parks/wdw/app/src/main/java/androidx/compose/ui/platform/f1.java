package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f1 f5725a = new f1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static Function2<p008n1.m, Integer, Unit> f5726b = v1.v.c(-1759434350, false, a.f5727l);

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Ln1/m;I)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f5727l = new a();

        a() {
            super(2);
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1759434350, i6, -1, "androidx.compose.ui.platform.ComposableSingletons$Wrapper_androidKt.lambda$-1759434350.<anonymous> (Wrapper.android.kt:110)");
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function2<p008n1.m, Integer, Unit> a() {
        return f5726b;
    }
}
