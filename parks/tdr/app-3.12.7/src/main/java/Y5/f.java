package Y5;

import C5.A;
import C5.q;
import W4.AbstractC2002j;
import W4.C2005m;
import android.content.Context;
import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultHeartBeatController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class f implements i, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p007a6.b<k> f13653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f13654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p007a6.b<p125j6.i> f13655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<g> f13656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f13657e;

    private f(final Context context, final String str, Set<g> set, p007a6.b<p125j6.i> bVar, Executor executor) {
        this((p007a6.b<k>) new p007a6.b() { // from class: Y5.e
            @Override // p007a6.b
            public final Object get() {
                return f.d(context, str);
            }
        }, set, executor, bVar, context);
    }

    public static /* synthetic */ String c(f fVar) {
        String string;
        synchronized (fVar) {
            try {
                k kVar = fVar.f13653a.get();
                List<l> listC = kVar.c();
                kVar.b();
                JSONArray jSONArray = new JSONArray();
                for (int i10 = 0; i10 < listC.size(); i10++) {
                    l lVar = listC.get(i10);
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
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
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

    public static /* synthetic */ f e(A a10, C5.d dVar) {
        return new f((Context) dVar.a(Context.class), ((com.google.firebase.e) dVar.a(com.google.firebase.e.class)).n(), (Set<g>) dVar.c(g.class), (p007a6.b<p125j6.i>) dVar.h(p125j6.i.class), (Executor) dVar.g(a10));
    }

    public static /* synthetic */ Void f(f fVar) {
        synchronized (fVar) {
            fVar.f13653a.get().k(System.currentTimeMillis(), fVar.f13655c.get().getUserAgent());
        }
        return null;
    }

    public static C5.c<f> g() {
        final A a10 = A.a(B5.a.class, Executor.class);
        return C5.c.f(f.class, i.class, j.class).b(q.l(Context.class)).b(q.l(com.google.firebase.e.class)).b(q.n(g.class)).b(q.m(p125j6.i.class)).b(q.k(a10)).f(new C5.g() { // from class: Y5.d
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return f.e(a10, dVar);
            }
        }).d();
    }

    @Override // Y5.i
    public AbstractC2002j<String> a() {
        return !p106i0.l.a(this.f13654b) ? C2005m.f("") : C2005m.c(this.f13657e, new Callable() { // from class: Y5.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f.c(this.f13649a);
            }
        });
    }

    @Override // Y5.j
    public synchronized j.a b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        k kVar = this.f13653a.get();
        if (!kVar.i(jCurrentTimeMillis)) {
            return j.a.NONE;
        }
        kVar.g();
        return j.a.GLOBAL;
    }

    public AbstractC2002j<Void> h() {
        if (this.f13656d.size() <= 0) {
            return C2005m.f(null);
        }
        return !p106i0.l.a(this.f13654b) ? C2005m.f(null) : C2005m.c(this.f13657e, new Callable() { // from class: Y5.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f.f(this.f13648a);
            }
        });
    }

    f(p007a6.b<k> bVar, Set<g> set, Executor executor, p007a6.b<p125j6.i> bVar2, Context context) {
        this.f13653a = bVar;
        this.f13656d = set;
        this.f13657e = executor;
        this.f13655c = bVar2;
        this.f13654b = context;
    }
}
