package androidx.p000work;

import android.net.Network;
import android.net.Uri;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import pa.b;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class WorkerParameters {
    private UUID a;
    private f b;
    private Set<String> c;
    private a d;
    private int e;
    private Executor f;
    private CoroutineContext g;
    private b h;
    private w0 i;
    private l0 j;
    private o k;
    private int l;

    public static class a {
        public List<String> a;
        public List<Uri> b;
        public Network c;

        public a() {
            List list = Collections.EMPTY_LIST;
            this.a = list;
            this.b = list;
        }
    }

    public WorkerParameters(UUID uuid, f fVar, Collection<String> collection, a aVar, int i, int i2, Executor executor, CoroutineContext coroutineContext, b bVar, w0 w0Var, l0 l0Var, o oVar) {
        this.a = uuid;
        this.b = fVar;
        this.c = new HashSet(collection);
        this.d = aVar;
        this.e = i;
        this.l = i2;
        this.f = executor;
        this.g = coroutineContext;
        this.h = bVar;
        this.i = w0Var;
        this.j = l0Var;
        this.k = oVar;
    }

    public Executor a() {
        return this.f;
    }

    public o b() {
        return this.k;
    }

    public UUID c() {
        return this.a;
    }

    public f d() {
        return this.b;
    }

    public Network e() {
        return this.d.c;
    }

    public l0 f() {
        return this.j;
    }

    public int g() {
        return this.e;
    }

    public Set<String> h() {
        return this.c;
    }

    public b i() {
        return this.h;
    }

    public List<String> j() {
        return this.d.a;
    }

    public List<Uri> k() {
        return this.d.b;
    }

    public CoroutineContext l() {
        return this.g;
    }

    public w0 m() {
        return this.i;
    }
}
