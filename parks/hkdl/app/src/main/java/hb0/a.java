package hb0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import eb0.a0;
import eb0.f0;
import eb0.j0;
import fb0.c0;
import fb0.g0;
import fb0.v0;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Instrumented
public class a implements eb0.b {
    private static final long p = TimeUnit.SECONDS.toMillis(1);
    private final Handler a;
    private final Context b;
    private final j0 c;
    private final g0 d;
    private final c0 e;
    private final v0 f;
    private final v0 g;
    private final Executor h;
    private final a0 i;
    private final File j;
    private final AtomicReference k;
    private final Set l;
    private final Set m;
    private final AtomicBoolean n;
    private final f o;

    a(Context context, File file, j0 j0Var, g0 g0Var) {
        Executor executorA = com.google.android.play.core.splitcompat.f.a();
        c0 c0Var = new c0(context);
        f fVar = new Object() { // from class: hb0.f
        };
        this.a = new Handler(Looper.getMainLooper());
        this.k = new AtomicReference();
        this.l = Collections.synchronizedSet(new HashSet());
        this.m = Collections.synchronizedSet(new HashSet());
        this.n = new AtomicBoolean(false);
        this.b = context;
        this.j = file;
        this.c = j0Var;
        this.d = g0Var;
        this.h = executorA;
        this.e = c0Var;
        this.o = fVar;
        this.g = new v0();
        this.f = new v0();
        this.i = f0.INSTANCE;
    }

    @Override // eb0.b
    public final void a(eb0.e eVar) {
        this.g.a(eVar);
    }

    @Override // eb0.b
    public final Set<String> b() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.c.b());
        hashSet.addAll(this.l);
        return hashSet;
    }

    @Override // eb0.b
    public final void c(eb0.e eVar) {
        this.g.b(eVar);
    }
}
