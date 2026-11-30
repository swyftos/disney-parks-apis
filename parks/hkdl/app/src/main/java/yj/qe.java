package yj;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class qe {
    public final bj.d a;
    public final dj.e b;
    public final Lazy c;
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

    public qe(bj.d dVar, dj.e eVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        this.a = dVar;
        this.b = eVar;
        this.c = LazyKt.lazy(new a());
        this.d = LazyKt.lazy(new b());
    }
}
