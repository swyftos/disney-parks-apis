package ak;

import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class b3 extends ti.a {
    public final int n;

    @Nullable
    public final String o;

    @Nullable
    public final ei.a[] p;
    public final boolean q;

    public static final class a extends ti.a.AbstractC0313a<b3> {
        public int k;

        @Nullable
        public String l;

        @Nullable
        public ei.a[] m;
        public boolean n;

        public a() {
            super(4);
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new b3(this);
        }
    }

    public static final class b extends Lambda implements Function1<ei.a, CharSequence> {
        public static final b l = new b();

        public b() {
            super(1);
        }

        public final Object invoke(Object obj) {
            ei.a aVar = (ei.a) obj;
            Intrinsics.checkNotNullParameter(aVar, "it");
            return "[" + aVar.getIndex() + "] " + aVar.getName() + ": " + aVar.getValue();
        }
    }

    public b3(a aVar) {
        super(aVar);
        this.n = aVar.k;
        this.o = aVar.l;
        this.p = aVar.m;
        this.q = aVar.n;
    }

    @Override // ti.a
    public final void m() {
        ei.a[] aVarArr = this.p;
        if (aVarArr == null || aVarArr.length == 0) {
            ti.a.INSTANCE.a().j("ScreenView - Screen name: " + this.o + " - Screen number: " + getScreenCount());
            return;
        }
        ti.a.INSTANCE.a().j("ScreenView - Screen name: " + this.o + " - Screen number: " + getScreenCount() + " - cVars " + ArraysKt.joinToString$default(this.p, " | ", "{ ", " }", 0, (CharSequence) null, b.l, 24, (Object) null));
    }
}
