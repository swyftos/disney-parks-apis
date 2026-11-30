package ak;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class qe {

    @NotNull
    public final dj.d a;

    @NotNull
    public final fj.e b;

    @NotNull
    public final Lazy c;

    @NotNull
    public final Lazy d;

    public static final class a extends Lambda implements Function0<bf> {
        public a() {
            super(0);
        }

        public final Object invoke() {
            qe qeVar = qe.this;
            return new bf(qeVar.a, qeVar.b);
        }
    }

    public static final class b extends Lambda implements Function0<wm> {
        public b() {
            super(0);
        }

        public final Object invoke() {
            return new wm(qe.this.a);
        }
    }

    public qe(@NotNull dj.d dVar, @NotNull fj.e eVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        this.a = dVar;
        this.b = eVar;
        this.c = LazyKt.lazy(new a());
        this.d = LazyKt.lazy(new b());
    }
}
