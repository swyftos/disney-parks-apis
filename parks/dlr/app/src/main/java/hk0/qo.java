package hk0;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class qo implements rl {
    public static v2 c(rk rkVar) {
        Objects.requireNonNull(rkVar, "source is null");
        return new v2(rkVar);
    }

    public static oa g(wj wjVar) {
        return new oa(new i9(wjVar));
    }

    public final x0 b(k3 k3Var) {
        return new x0(this, k3Var, ea.IMMEDIATE);
    }

    public final a5 d(p5 p5Var) {
        Objects.requireNonNull(p5Var, "onFinally is null");
        return new a5(this, p5Var);
    }

    public final l6 e(j2 j2Var) {
        Objects.requireNonNull(j2Var, "container is null");
        l6 l6Var = new l6(j2Var);
        j2Var.a(l6Var);
        k(l6Var);
        return l6Var;
    }

    public final q7 f(ee eeVar, ee eeVar2, p5 p5Var) {
        Objects.requireNonNull(p5Var, "onComplete is null");
        return new q7(this, eeVar, eeVar2, p5Var);
    }

    public final mc h() {
        return new mc(this);
    }

    public final lf i(h6 h6Var) {
        return new lf(this, h6Var);
    }

    public final qj j(s9 s9Var) {
        int i = fl.a;
        Objects.requireNonNull(s9Var, "scheduler is null");
        if (i > 0) {
            return new qj(this, s9Var, i);
        }
        throw new IllegalArgumentException("bufferSize > 0 required but it was " + i);
    }

    public final void k(rm rmVar) {
        try {
            n(rmVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            gd.a(th);
            w.f(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final q7 l(p5 p5Var) {
        q5 q5Var = ec.c;
        Objects.requireNonNull(p5Var, "onComplete is null");
        return new q7(this, q5Var, q5Var, p5Var);
    }

    public final vh m() {
        return new vh(this);
    }

    public abstract void n(rm rmVar);

    public final q8 o(p5 p5Var) {
        Objects.requireNonNull(p5Var, "onDispose is null");
        return new q8(this, p5Var);
    }
}
