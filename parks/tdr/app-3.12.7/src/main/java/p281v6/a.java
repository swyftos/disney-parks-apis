package p281v6;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.maps.c;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import v6.a.b;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: MapObjectManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class a<O, C extends b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final c f57356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, C> f57357b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Map<O, C> f57358c = new HashMap();

    /* JADX INFO: renamed from: v6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MapObjectManager.java */
    class RunnableC0542a implements Runnable {
        RunnableC0542a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.k();
        }
    }

    /* JADX INFO: compiled from: MapObjectManager.java */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<O> f57360a = new LinkedHashSet();

        public b() {
        }

        protected void a(O o10) {
            this.f57360a.add(o10);
            a.this.f57358c.put(o10, this);
        }

        public void b() {
            for (O o10 : this.f57360a) {
                a.this.j(o10);
                a.this.f57358c.remove(o10);
            }
            this.f57360a.clear();
        }

        protected boolean c(O o10) {
            if (!this.f57360a.remove(o10)) {
                return false;
            }
            a.this.f57358c.remove(o10);
            a.this.j(o10);
            return true;
        }
    }

    public a(c cVar) {
        this.f57356a = cVar;
        new Handler(Looper.getMainLooper()).post(new RunnableC0542a());
    }

    public boolean i(O o10) {
        C c10 = this.f57358c.get(o10);
        return c10 != null && c10.c(o10);
    }

    protected abstract void j(O o10);

    abstract void k();
}
