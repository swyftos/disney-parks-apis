package yj;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class s2 {
    public static final b a = b.a;

    public static final class a extends Lambda implements Function2<View, sg, h1.a> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        public final Object invoke(Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter((View) obj, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter((sg) obj2, "<anonymous parameter 1>");
            return h1.a.a;
        }
    }

    public static final class b extends Lambda implements Function2<View, q8, Unit> {
        public static final b a = new b();

        public b() {
            super(2);
        }

        public final Object invoke(Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter((View) obj, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter((q8) obj2, "<anonymous parameter 1>");
            return Unit.INSTANCE;
        }
    }

    static {
        a aVar = a.a;
    }
}
