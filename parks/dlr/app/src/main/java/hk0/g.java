package hk0;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class g implements cp {
    public static jh g(cp... cpVarArr) {
        return new jh(cpVarArr);
    }

    public static ej h(List list) {
        Objects.requireNonNull(list, "sources is null");
        return new ej(list);
    }

    public static j6 o(p5 p5Var) {
        Objects.requireNonNull(p5Var, "action is null");
        return new j6(p5Var);
    }

    public final h0 a(s9 s9Var) {
        Objects.requireNonNull(s9Var, "scheduler is null");
        return new h0(this, s9Var);
    }

    public final i2 b(g gVar) {
        return new i2(this, gVar);
    }

    public final n4 c(p5 p5Var) {
        Objects.requireNonNull(p5Var, "onFinally is null");
        return new n4(this, p5Var);
    }

    public final n5 d(f8 f8Var, p5 p5Var, i iVar) {
        Objects.requireNonNull(p5Var, "onComplete is null");
        Objects.requireNonNull(f8Var, "container is null");
        n5 n5Var = new n5(f8Var, p5Var, iVar);
        f8Var.a(n5Var);
        l(n5Var);
        return n5Var;
    }

    public final ba e(ao aoVar) {
        k1 k1Var = new k1(this);
        Objects.requireNonNull(aoVar, "stop is null");
        return new ba(new ho(k1Var, aoVar));
    }

    public final de f(lf lfVar) {
        return new de(new cp[]{this, lfVar});
    }

    public final fm i() {
        return new fm(this, ec.e);
    }

    public final fm j(o8 o8Var) {
        return new fm(this, o8Var);
    }

    public final eo k(ee eeVar, p5 p5Var, p5 p5Var2, p5 p5Var3) {
        Objects.requireNonNull(p5Var, "onComplete is null");
        Objects.requireNonNull(p5Var3, "onDispose is null");
        return new eo(this, eeVar, p5Var, p5Var2, p5Var3);
    }

    public final void l(ck ckVar) {
        Objects.requireNonNull(ckVar, "observer is null");
        try {
            n(ckVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            gd.a(th);
            w.f(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final eo m(p5 p5Var) {
        q5 q5Var = ec.c;
        s4 s4Var = ec.b;
        Objects.requireNonNull(p5Var, "onComplete is null");
        return new eo(this, q5Var, p5Var, s4Var, s4Var);
    }

    public abstract void n(ck ckVar);
}
