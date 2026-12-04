package p003b6;

import E5.a;
import F5.A;
import F5.c;
import F5.d;
import F5.g;
import F5.q;
import X4.AbstractC0766j;
import X4.C0769m;
import android.content.Context;
import android.util.Base64OutputStream;
import com.google.firebase.e;
import j0.l;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p008d6.b;
import p035m6.i;

/* JADX INFO: compiled from: DefaultHeartBeatController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class f implements i, j {
    private final b<k> a;
    private final Context b;
    private final b<i> c;
    private final Set<g> d;
    private final Executor e;

    private f(final Context context, final String str, Set<g> set, b<i> bVar, Executor executor) {
        this((b<k>) new b() { // from class: b6.e
            @Override // p008d6.b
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

    public static /* synthetic */ f e(A a, d dVar) {
        return new f((Context) dVar.a(Context.class), ((e) dVar.a(e.class)).n(), (Set<g>) dVar.b(g.class), (b<i>) dVar.g(i.class), (Executor) dVar.c(a));
    }

    public static /* synthetic */ Void f(f fVar) {
        synchronized (fVar) {
            fVar.a.get().k(System.currentTimeMillis(), fVar.c.get().getUserAgent());
        }
        return null;
    }

    public static c<f> g() {
        final A a = A.a(a.class, Executor.class);
        return c.f(f.class, i.class, j.class).b(q.l(Context.class)).b(q.l(e.class)).b(q.n(g.class)).b(q.m(i.class)).b(q.k(a)).f(new g() { // from class: b6.d
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return f.e(a, dVar);
            }
        }).d();
    }

    @Override // p003b6.i
    public AbstractC0766j<String> a() {
        return !l.a(this.b) ? C0769m.f("") : C0769m.c(this.e, new Callable() { // from class: b6.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f.c(this.a);
            }
        });
    }

    @Override // p003b6.j
    public synchronized j.a b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        k kVar = this.a.get();
        if (!kVar.i(jCurrentTimeMillis)) {
            return j.a.NONE;
        }
        kVar.g();
        return j.a.GLOBAL;
    }

    public AbstractC0766j<Void> h() {
        if (this.d.size() <= 0) {
            return C0769m.f(null);
        }
        return !l.a(this.b) ? C0769m.f(null) : C0769m.c(this.e, new Callable() { // from class: b6.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f.f(this.a);
            }
        });
    }

    f(b<k> bVar, Set<g> set, Executor executor, b<i> bVar2, Context context) {
        this.a = bVar;
        this.d = set;
        this.e = executor;
        this.c = bVar2;
        this.b = context;
    }
}
