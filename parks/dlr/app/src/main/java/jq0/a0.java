package jq0;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/datacollection/core/CoreComponentFactory;", "", "<init>", "()V", "Lcom/inmobile/sse/core/MMECore;", "core", "", "Lcom/inmobile/sse/datacollection/providers/DataProvider;", "buildProviders", "(Lcom/inmobile/sse/core/MMECore;)Ljava/util/List;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a0 {

    @NotNull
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

    @NotNull
    public final List<e> a(@NotNull rrdmyaixwdidvtq.n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "core");
        rrdmyaixwdidvtq.f0 f0Var = new rrdmyaixwdidvtq.f0(n0Var.q());
        rrdmyaixwdidvtq.y yVar = new rrdmyaixwdidvtq.y(n0Var.g());
        int i = b;
        if (((d + i) * i) % c() != c) {
            b = 90;
            c = b();
        }
        if (((i + d) * b) % c() != c) {
            b = b();
            c = b();
        }
        rrdmyaixwdidvtq.s sVar = new rrdmyaixwdidvtq.s(n0Var.d());
        rrdmyaixwdidvtq.d0 d0Var = new rrdmyaixwdidvtq.d0(n0Var.i());
        rrdmyaixwdidvtq.a0 a0Var = new rrdmyaixwdidvtq.a0(n0Var.g());
        int i2 = b;
        if ((i2 * (d() + i2)) % c() != 0) {
            b = b();
            c = 1;
        }
        return CollectionsKt.listOf(new e[]{f0Var, yVar, sVar, d0Var, a0Var, new rrdmyaixwdidvtq.h0(n0Var.g(), n0Var.d()), new rrdmyaixwdidvtq.z(n0Var.g()), new rrdmyaixwdidvtq.u(n0Var.g()), new rrdmyaixwdidvtq.x(n0Var.g()), new rrdmyaixwdidvtq.w(n0Var.g(), n0Var.d()), new w(n0Var.g()), new rrdmyaixwdidvtq.e0(), new z(), new rrdmyaixwdidvtq.v(n0Var.g()), new rrdmyaixwdidvtq.g0(n0Var.g()), new rrdmyaixwdidvtq.r(n0Var.g(), n0Var.d(), n0Var.getG(), n0Var.q()), new rrdmyaixwdidvtq.t(n0Var.d()), new rrdmyaixwdidvtq.b(n0Var.g()), new rrdmyaixwdidvtq.e(n0Var.g()), new rrdmyaixwdidvtq.c0(n0Var.q()), new rrdmyaixwdidvtq.l(n0Var.getG().d()), new rrdmyaixwdidvtq.g(n0Var.g(), n0Var.d()), new rrdmyaixwdidvtq.i(n0Var.g()), new f(n0Var.g()), new rrdmyaixwdidvtq.n(n0Var.d())});
    }
}
