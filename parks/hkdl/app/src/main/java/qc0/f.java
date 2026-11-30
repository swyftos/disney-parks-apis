package qc0;

import android.content.Context;
import android.util.Base64OutputStream;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import hc0.d0;
import hc0.q;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p4.o;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
public class f implements i, j {
    private final sc0.b<k> a;
    private final Context b;
    private final sc0.b<bd0.i> c;
    private final Set<g> d;
    private final Executor e;

    private f(final Context context, final String str, Set<g> set, sc0.b<bd0.i> bVar, Executor executor) {
        this((sc0.b<k>) new sc0.b() { // from class: qc0.e
            @Override // sc0.b
            public final Object get() {
                return f.d(context, str);
            }
        }, set, executor, bVar, context);
    }

    public static /* synthetic */ String c(f fVar) {
        String string;
        synchronized (fVar) {
            try {
                k kVar = fVar.a.get();
                List<l> listC = kVar.c();
                kVar.b();
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < listC.size(); i++) {
                    l lVar = listC.get(i);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", lVar.c());
                    jSONObject.put("dates", new JSONArray((Collection) lVar.b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(JSONObjectInstrumentation.toString(jSONObject2).getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        base64OutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return string;
    }

    public static /* synthetic */ k d(Context context, String str) {
        return new k(context, str);
    }

    public static /* synthetic */ f e(d0 d0Var, hc0.d dVar) {
        return new f((Context) dVar.get(Context.class), ((ec0.e) dVar.get(ec0.e.class)).n(), (Set<g>) dVar.a(g.class), (sc0.b<bd0.i>) dVar.b(bd0.i.class), (Executor) dVar.c(d0Var));
    }

    public static /* synthetic */ Void f(f fVar) {
        synchronized (fVar) {
            fVar.a.get().k(System.currentTimeMillis(), fVar.c.get().getUserAgent());
        }
        return null;
    }

    public static hc0.c<f> g() {
        final d0 d0VarA = d0.a(gc0.a.class, Executor.class);
        return hc0.c.f(f.class, i.class, j.class).b(q.k(Context.class)).b(q.k(ec0.e.class)).b(q.m(g.class)).b(q.l(bd0.i.class)).b(q.j(d0VarA)).e(new hc0.g() { // from class: qc0.d
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return f.e(d0VarA, dVar);
            }
        }).d();
    }

    @Override // qc0.j
    public synchronized j.a a(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        k kVar = this.a.get();
        if (!kVar.i(jCurrentTimeMillis)) {
            return j.a.NONE;
        }
        kVar.g();
        return j.a.GLOBAL;
    }

    @Override // qc0.i
    public Task<String> b() {
        return !o.a(this.b) ? Tasks.forResult("") : Tasks.call(this.e, new Callable() { // from class: qc0.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f.c(this.a);
            }
        });
    }

    public Task<Void> h() {
        if (this.d.size() > 0 && o.a(this.b)) {
            return Tasks.call(this.e, new Callable() { // from class: qc0.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return f.f(this.a);
                }
            });
        }
        return Tasks.forResult((Object) null);
    }

    f(sc0.b<k> bVar, Set<g> set, Executor executor, sc0.b<bd0.i> bVar2, Context context) {
        this.a = bVar;
        this.d = set;
        this.e = executor;
        this.c = bVar2;
        this.b = context;
    }
}
