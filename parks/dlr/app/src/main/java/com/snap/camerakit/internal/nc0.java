package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nc0 implements Runnable {
    public final si a;
    public final /* synthetic */ cx0 b;

    public nc0(cx0 cx0Var, si siVar) {
        this.b = cx0Var;
        this.a = (si) gt0.a(siVar, "savedListener");
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        hj4 hj4Var;
        q20 q20Var;
        o8 o8Var;
        List listSingletonList;
        Logger logger = cx0.s;
        Level level = Level.FINER;
        if (logger.isLoggable(level)) {
            logger.finer("Attempting DNS resolution of " + this.b.f);
        }
        kh khVar = null;
        boolean z = false;
        try {
            try {
                cx0 cx0Var = this.b;
                wv0 wv0VarA = cx0Var.a.a(InetSocketAddress.createUnresolved(cx0Var.f, cx0Var.g));
                q12 q12Var = wv0VarA != null ? new q12(wv0VarA) : null;
                List list = Collections.EMPTY_LIST;
                am1 am1Var = am1.b;
                if (q12Var != null) {
                    if (logger.isLoggable(level)) {
                        logger.finer("Using proxy address " + q12Var);
                    }
                    listSingletonList = Collections.singletonList(q12Var);
                    o8Var = null;
                } else {
                    kh khVarG = this.b.g();
                    try {
                        lg2 lg2Var = khVarG.a;
                        if (lg2Var != null) {
                            this.a.b(lg2Var);
                            z = khVarG.a == null;
                            hj4 hj4Var2 = this.b.j;
                            hj4Var2.b.add((Runnable) gt0.a(new q20(this, z), "runnable is null"));
                            hj4Var2.a();
                            return;
                        }
                        List list2 = khVarG.b;
                        if (list2 != null) {
                            list = list2;
                        }
                        o8Var = khVarG.c;
                        if (o8Var == null) {
                            o8Var = null;
                        }
                        khVar = khVarG;
                        listSingletonList = list;
                    } catch (IOException e) {
                        khVar = khVarG;
                        e = e;
                        this.a.b(lg2.o.e("Unable to resolve host " + this.b.f).b(e));
                        if (khVar != null && khVar.a == null) {
                            z = true;
                        }
                        hj4Var = this.b.j;
                        q20Var = new q20(this, z);
                    } catch (Throwable th) {
                        th = th;
                        khVar = khVarG;
                        if (khVar != null && khVar.a == null) {
                            z = true;
                        }
                        hj4 hj4Var3 = this.b.j;
                        hj4Var3.b.add((Runnable) gt0.a(new q20(this, z), "runnable is null"));
                        hj4Var3.a();
                        throw th;
                    }
                }
                this.a.a(new et(listSingletonList, am1Var, o8Var));
                if (khVar != null && khVar.a == null) {
                    z = true;
                }
                hj4Var = this.b.j;
                q20Var = new q20(this, z);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
        hj4Var.b.add((Runnable) gt0.a(q20Var, "runnable is null"));
        hj4Var.a();
    }
}
