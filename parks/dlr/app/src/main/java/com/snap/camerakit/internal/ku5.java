package com.snap.camerakit.internal;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.looksery.sdk.io.HierarchicalResourceResolver;
import java.io.Closeable;
import java.io.InputStream;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ku5 implements vl5, bb {
    public final tn1 a;
    public final hc b;
    public final ReentrantLock c;
    public int d;
    public Closeable e;

    public ku5(tn1 tn1Var) {
        mk5 mk5Var = new mk5(tn1Var);
        this.a = tn1Var;
        this.b = mk5Var;
        this.c = new ReentrantLock();
    }

    public static final void d(ku5 ku5Var) {
        vc0.j(ku5Var, "this$0");
        ReentrantLock reentrantLock = ku5Var.c;
        reentrantLock.lock();
        try {
            ku5Var.d--;
            r90 r90Var = fu0.a;
            r90Var.a("ContentCoreResourceManager", "attach, dispose, refCount=" + ku5Var.d, new Object[0]);
            if (ku5Var.d <= 0) {
                r90Var.a("ContentCoreResourceManager", "attach, dispose, close", new Object[0]);
                Closeable closeable = ku5Var.e;
                if (closeable != null) {
                    closeable.close();
                }
                ku5Var.e = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.snap.camerakit.internal.bb
    public final gw4 a(bq5 bq5Var) {
        return this.a.a(bq5Var);
    }

    @Override // com.snap.camerakit.internal.bb
    public final wj3 b(bq5 bq5Var) {
        vc0.j(bq5Var, "uri");
        return this.a.b(bq5Var);
    }

    @Override // com.snap.camerakit.internal.bb
    public final gr c(lm4 lm4Var) {
        return this.a.a.b(new ra6(lm4Var));
    }

    public final String[] childNamesForNode(Uri uri) {
        vc0.j(uri, "p0");
        return this.a.childNamesForNode(uri);
    }

    public final HierarchicalResourceResolver.NodeType nodeType(Uri uri) {
        vc0.j(uri, "p0");
        return this.a.nodeType(uri);
    }

    public final InputStream openResource(Uri uri) {
        vc0.j(uri, "p0");
        return this.a.openResource(uri);
    }

    public final AssetFileDescriptor openResourceFd(Uri uri) {
        vc0.j(uri, "p0");
        return this.a.openResourceFd(uri);
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.d++;
            fu0.a.a("ContentCoreResourceManager", "attach, refCount=" + this.d, new Object[0]);
            if (this.e == null) {
                this.e = (Closeable) this.b.a();
            }
            return gc0.i(new jz4() { // from class: com.snap.camerakit.internal.ju5
                @Override // com.snap.camerakit.internal.jz4
                public final void run() {
                    ku5.d(this.a);
                }
            });
        } finally {
            reentrantLock.unlock();
        }
    }
}
