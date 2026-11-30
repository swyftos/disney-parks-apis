package yj;

import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b3 extends ri.a {
    public final int n;
    public final String o;
    public final ci.a[] p;
    public final boolean q;

    public static final class a extends ri.a.AbstractC0243a<b3> {
        public int k;
        public String l;
        public ci.a[] m;
        public boolean n;

        public a() {
            super(4);
        }

        @Override // ri.a.AbstractC0243a
        public final ri.a a() {
            return new b3(this);
        }
    }

    public static final class b extends Lambda implements Function1<ci.a, CharSequence> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        public final Object invoke(Object obj) {
            ci.a aVar = (ci.a) obj;
            Intrinsics.checkNotNullParameter(aVar, "it");
            return "[" + aVar.getCom.baidu.platform.comapi.map.MapBundleKey.MapObjKey.OBJ_SL_INDEX java.lang.String() + "] " + aVar.getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String() + ": " + aVar.getValue();
        }
    }

    public b3(a aVar) {
        super(aVar);
        this.n = aVar.k;
        this.o = aVar.l;
        this.p = aVar.m;
        this.q = aVar.n;
    }

    @Override // ri.a
    public final void m() {
        ci.a[] aVarArr = this.p;
        if (aVarArr == null || aVarArr.length == 0) {
            ri.a.INSTANCE.a().j("ScreenView - Screen name: " + this.o + " - Screen number: " + getScreenCount());
            return;
        }
        ri.a.INSTANCE.a().j("ScreenView - Screen name: " + this.o + " - Screen number: " + getScreenCount() + " - cVars " + ArraysKt.joinToString$default(this.p, " | ", "{ ", " }", 0, (CharSequence) null, b.a, 24, (Object) null));
    }
}
