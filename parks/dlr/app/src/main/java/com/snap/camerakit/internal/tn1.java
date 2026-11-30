package com.snap.camerakit.internal;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.looksery.sdk.io.HierarchicalResourceResolver;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tn1 implements bb {
    public final z04 a;
    public final sc3 b;
    public final ConcurrentHashMap c = new ConcurrentHashMap();

    public tn1(z04 z04Var, sc3 sc3Var) {
        this.a = z04Var;
        this.b = sc3Var;
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    public static final void e(tn1 tn1Var, bq5 bq5Var, ts2 ts2Var) {
        jh5 jh5Var;
        gc0 gc0Var;
        gc0 gc0Var2;
        gc0 gc0Var3;
        vc0.j(tn1Var, "this$0");
        vc0.j(bq5Var, "$uri");
        vc0.j(ts2Var, "emitter");
        synchronized (tn1Var.c) {
            fu0.a.a("DefaultCoreResourceManager", "trying to restore content for " + bq5Var, new Object[0]);
            jh5Var = (jh5) tn1Var.c.get(bq5Var);
        }
        if (jh5Var == null) {
            d41 d41Var = (d41) ts2Var;
            if (d04.a((gc0) d41Var.get())) {
                return;
            }
            Object obj = d41Var.get();
            d04 d04Var = d04.DISPOSED;
            if (obj == d04Var || (gc0Var = (gc0) d41Var.getAndSet(d04Var)) == d04Var) {
                return;
            }
            try {
                d41Var.a.a();
                if (gc0Var != null) {
                    return;
                } else {
                    return;
                }
            } finally {
                if (gc0Var != null) {
                    gc0Var.c();
                }
            }
        }
        jh5Var.d.a();
        gh ghVar = jh5Var.a;
        vc0.g(ghVar, "null cannot be cast to non-null type com.snap.camerakit.lenses.core.DefaultCoreResourceManager.RestorableResourceOpener");
        ((fj0) ghVar).b();
        d41 d41Var2 = (d41) ts2Var;
        if (d04.a((gc0) d41Var2.get())) {
            return;
        }
        if (jh5Var.a.o()) {
            Object obj2 = d41Var2.get();
            d04 d04Var2 = d04.DISPOSED;
            if (obj2 == d04Var2 || (gc0Var3 = (gc0) d41Var2.getAndSet(d04Var2)) == d04Var2) {
                return;
            }
            try {
                d41Var2.a.a();
                if (gc0Var3 != null) {
                    return;
                } else {
                    return;
                }
            } finally {
                if (gc0Var3 != null) {
                    gc0Var3.c();
                }
            }
        }
        Object obj3 = d41Var2.get();
        d04 d04Var3 = d04.DISPOSED;
        if (obj3 == d04Var3 || (gc0Var2 = (gc0) d41Var2.getAndSet(d04Var3)) == d04Var3) {
            return;
        }
        try {
            d41Var2.a.b(jh5Var);
        } finally {
            if (gc0Var2 != null) {
                gc0Var2.c();
            }
        }
    }

    @Override // com.snap.camerakit.internal.bb
    public final gw4 a(bq5 bq5Var) {
        String strF = d(bq5Var.a()).f(bq5Var.a());
        vc0.j(strF, "uri");
        if (rn.r(strF, "file".concat(":"), true)) {
            return new gw4(strF);
        }
        throw new IllegalArgumentException(t74.a("Cannot create Uri.Local.File from [", strF, "] without a file protocol"));
    }

    @Override // com.snap.camerakit.internal.bb
    public final wj3 b(bq5 bq5Var) {
        vc0.j(bq5Var, "uri");
        fu0.a.a("DefaultCoreResourceManager", "opening resources for " + bq5Var, new Object[0]);
        ee1 ee1VarG = g(bq5Var);
        vn3 vn3VarE = this.a.c(new fl2(new cx4(bq5Var), y61.c, true)).e(((a5) this.b).f);
        vn3VarE.getClass();
        zk4 zk4VarF = ee1VarG.f(new ru0(new sx3(vn3VarE, new lm1(jh5.class)), new ec1(jh5.class)).m(new l31(this, bq5Var)));
        ka6 ka6Var = ka6.b;
        ea4 ea4Var = ea4.a;
        hn4 hn4Var = hn4.a;
        vc0.j(ka6Var, "resourceOpener");
        return zk4VarF.h(new jh5(ka6Var, ea4Var, hn4Var, k75.b)).C(md1.a);
    }

    @Override // com.snap.camerakit.internal.bb
    public final gr c(lm4 lm4Var) {
        return this.a.b(new ra6(lm4Var));
    }

    public final String[] childNamesForNode(Uri uri) {
        vc0.j(uri, "uri");
        String string = uri.toString();
        vc0.i(string, "uri.toString()");
        List listA = d(string).a(string);
        if (listA.isEmpty()) {
            return null;
        }
        return (String[]) listA.toArray(new String[0]);
    }

    public final gh d(String str) throws IOException {
        gh ghVarF = f(str);
        if (ghVarF != null) {
            return ghVarF;
        }
        throw new IOException(t74.a("No reference found for ", str, ". Did you forget to call prepareResource?"));
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    public final gh f(String str) {
        Object next;
        jh5 jh5Var;
        Collection collectionValues = this.c.values();
        vc0.i(collectionValues, "openedResources.values");
        Iterator it = collectionValues.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            jh5Var = (jh5) next;
            jh5Var.d.a();
        } while (!jh5Var.a.h(str));
        jh5 jh5Var2 = (jh5) next;
        if (jh5Var2 == null) {
            return null;
        }
        jh5Var2.d.a();
        return jh5Var2.a;
    }

    public final ee1 g(final bq5 bq5Var) {
        return wj0.a(new py1() { // from class: com.snap.camerakit.internal.sn1
            @Override // com.snap.camerakit.internal.py1
            public final void a(ts2 ts2Var) {
                tn1.e(this.a, bq5Var, ts2Var);
            }
        });
    }

    public final HierarchicalResourceResolver.NodeType nodeType(Uri uri) {
        vc0.j(uri, "uri");
        String string = uri.toString();
        vc0.i(string, "uri.toString()");
        gh ghVarF = f(string);
        HierarchicalResourceResolver.NodeType nodeType = null;
        u06 u06VarE = ghVarF != null ? ghVarF.e(string) : null;
        int i = u06VarE == null ? -1 : rt0.a[u06VarE.ordinal()];
        if (i != -1) {
            if (i == 1) {
                nodeType = HierarchicalResourceResolver.NodeType.RegularFile;
            } else if (i == 2) {
                nodeType = HierarchicalResourceResolver.NodeType.Directory;
            } else if (i != 3) {
                throw new vh3();
            }
        }
        fu0.a.a("DefaultCoreResourceManager", "nodeType for " + uri + ": " + nodeType, new Object[0]);
        return nodeType;
    }

    public final InputStream openResource(Uri uri) {
        vc0.j(uri, "uri");
        fu0.a.a("DefaultCoreResourceManager", "openResource for " + uri, new Object[0]);
        String string = uri.toString();
        vc0.i(string, "uri.toString()");
        return d(string).b(string);
    }

    public final AssetFileDescriptor openResourceFd(Uri uri) {
        vc0.j(uri, "uri");
        fu0.a.a("DefaultCoreResourceManager", "openResourceFd for " + uri, new Object[0]);
        String string = uri.toString();
        vc0.i(string, "uri.toString()");
        return d(string).g(string);
    }
}
