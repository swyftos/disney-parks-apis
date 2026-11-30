package com.snap.camerakit.internal;

import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class w14 {
    public static final Logger a = Logger.getLogger(w14.class.getName());
    public static final boolean b;
    public static final bv0 c;

    static {
        b = !wc1.a(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE")) && Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
        c = new bv0("internal-stub-type");
    }

    public static lw2 a(nd0 nd0Var, Object obj) {
        lw2 lw2Var = new lw2(nd0Var);
        nd0Var.c(new cr3(lw2Var), new jg1());
        nd0Var.b(2);
        try {
            nd0Var.d(obj);
            nd0Var.a();
            return lw2Var;
        } catch (Error | RuntimeException e) {
            try {
                nd0Var.e(null, e);
            } catch (Error | RuntimeException e2) {
                a.log(Level.SEVERE, "RuntimeException encountered while closing call", e2);
            }
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            if (e instanceof Error) {
                throw ((Error) e);
            }
            throw new AssertionError(e);
        }
    }

    public static Object b(lw2 lw2Var) {
        try {
            return lw2Var.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw lg2.f.e("Thread interrupted").b(e).d();
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            for (Throwable cause2 = (Throwable) gt0.a(cause, "t"); cause2 != null; cause2 = cause2.getCause()) {
                if (cause2 instanceof yq2) {
                    throw new rv3(((yq2) cause2).a, null);
                }
                if (cause2 instanceof rv3) {
                    rv3 rv3Var = (rv3) cause2;
                    throw new rv3(rv3Var.a, rv3Var.b);
                }
            }
            throw lg2.g.e("unexpected exception").b(cause).d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    public static Object c(m53 m53Var, rp3 rp3Var, v41 v41Var, Object obj) throws Throwable {
        boolean z;
        Throwable e;
        ng3 ng3Var = new ng3();
        nk0 nk0VarA = v41.a(v41Var.b(c, g63.BLOCKING));
        nk0VarA.b = ng3Var;
        nd0 nd0VarE = m53Var.e(rp3Var, new v41(nk0VarA));
        boolean z2 = false;
        try {
            try {
                lw2 lw2VarA = a(nd0VarE, obj);
                while (!lw2VarA.isDone()) {
                    try {
                        ng3Var.a();
                    } catch (InterruptedException e2) {
                        z = true;
                        try {
                            nd0VarE.e("Thread interrupted", e2);
                            z2 = true;
                        } catch (Error | RuntimeException e3) {
                            e = e3;
                            try {
                                try {
                                    nd0VarE.e(null, e);
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    z = z2;
                                    if (z) {
                                        Thread.currentThread().interrupt();
                                    }
                                    throw th;
                                }
                            } catch (Error | RuntimeException e4) {
                                a.log(Level.SEVERE, "RuntimeException encountered while closing call", e4);
                            }
                            if (e instanceof RuntimeException) {
                                throw ((RuntimeException) e);
                            }
                            if (e instanceof Error) {
                                throw ((Error) e);
                            }
                            throw new AssertionError(e);
                        } catch (Throwable th2) {
                            th = th2;
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                }
                ng3Var.shutdown();
                Object objB = b(lw2VarA);
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                return objB;
            } catch (Error | RuntimeException e5) {
                z = z2;
                e = e5;
            }
        } catch (Throwable th3) {
            th = th3;
            z = z2;
            if (z) {
                Thread.currentThread().interrupt();
            }
            throw th;
        }
    }
}
