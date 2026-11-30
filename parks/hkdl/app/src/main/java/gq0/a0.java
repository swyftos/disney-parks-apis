package gq0;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/datacollection/core/CoreComponentFactory;", "", "<init>", "()V", "Lcom/inmobile/sse/core/MMECore;", "core", "", "Lcom/inmobile/sse/datacollection/providers/DataProvider;", "buildProviders", "(Lcom/inmobile/sse/core/MMECore;)Ljava/util/List;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a0 {
    public static final a0 a;
    public static int b = 35;
    public static int c = 0;
    public static int d = 1;
    public static int e = 2;

    static {
        a0 a0Var = new a0();
        int i = b;
        if (((d + i) * i) % e != c) {
            b = b();
            c = b();
        }
        a = a0Var;
        int i2 = b;
        if (((d + i2) * i2) % e != c) {
            b = b();
            c = b();
        }
    }

    private a0() {
    }

    public static int b() {
        return 90;
    }

    public static int c() {
        return 2;
    }

    public static int d() {
        return 1;
    }

    public final List<e> a(rrdmyaixwdidvtq.n0 core) {
        Intrinsics.checkNotNullParameter(core, "core");
        rrdmyaixwdidvtq.f0 f0Var = new rrdmyaixwdidvtq.f0(core.q());
        rrdmyaixwdidvtq.y yVar = new rrdmyaixwdidvtq.y(core.g());
        int i = b;
        if (((d + i) * i) % c() != c) {
            b = 90;
            c = b();
        }
        if (((i + d) * b) % c() != c) {
            b = b();
            c = b();
        }
        rrdmyaixwdidvtq.s sVar = new rrdmyaixwdidvtq.s(core.d());
        rrdmyaixwdidvtq.d0 d0Var = new rrdmyaixwdidvtq.d0(core.i());
        rrdmyaixwdidvtq.a0 a0Var = new rrdmyaixwdidvtq.a0(core.g());
        int i2 = b;
        if ((i2 * (d() + i2)) % c() != 0) {
            b = b();
            c = 1;
        }
        return CollectionsKt.listOf((Object[]) new e[]{f0Var, yVar, sVar, d0Var, a0Var, new rrdmyaixwdidvtq.h0(core.g(), core.d()), new rrdmyaixwdidvtq.z(core.g()), new rrdmyaixwdidvtq.u(core.g()), new rrdmyaixwdidvtq.x(core.g()), new rrdmyaixwdidvtq.w(core.g(), core.d()), new w(core.g()), new rrdmyaixwdidvtq.e0(), new z(), new rrdmyaixwdidvtq.v(core.g()), new rrdmyaixwdidvtq.g0(core.g()), new rrdmyaixwdidvtq.r(core.g(), core.d(), core.getG(), core.q()), new rrdmyaixwdidvtq.t(core.d()), new rrdmyaixwdidvtq.b(core.g()), new rrdmyaixwdidvtq.e(core.g()), new rrdmyaixwdidvtq.c0(core.q()), new rrdmyaixwdidvtq.l(core.getG().d()), new rrdmyaixwdidvtq.g(core.g(), core.d()), new rrdmyaixwdidvtq.i(core.g()), new f(core.g()), new rrdmyaixwdidvtq.n(core.d())});
    }
}
