package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class x4 extends db {
    public final /* synthetic */ q7 f;
    public final /* synthetic */ o5 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(bg bgVar, p3 p3Var, q7 q7Var, o5 o5Var, aj.c cVar) {
        super(bgVar, cVar, p3Var);
        this.f = q7Var;
        this.g = o5Var;
    }

    @Override // yj.db
    public final void a(int i, String str, String str2, ci.a[] aVarArr, boolean z, Long l, String str3) {
        Intrinsics.checkNotNullParameter(aVarArr, "customVars");
        b3.a aVar = (b3.a) this.f.a(4, str2);
        aVar.k = i;
        aVar.l = str;
        aVar.m = aVarArr;
        aVar.n = z;
        if (l != null) {
            aVar.r(l.longValue());
        }
        o5 o5Var = this.g;
        o5Var.e = aVar;
        o5Var.c.k(bj.c.SCREEN_TIMESTAMP, aVar.getTimestamp());
        if (xi.c.a(ni.a.INSTANCE.a(), "endofscreenview_event") && aVar.getScreenCount() != 0) {
            o5 o5Var2 = this.g;
            o5Var2.a.b(this.f.a(24, str3));
        }
        this.g.a.b(aVar);
    }
}
