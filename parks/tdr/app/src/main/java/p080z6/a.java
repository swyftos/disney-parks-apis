package p080z6;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.maps.c;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import z6.a.b;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: MapObjectManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class a<O, C extends b> {
    protected final c a;
    private final Map<String, C> b = new HashMap();
    protected final Map<O, C> c = new HashMap();

    /* JADX INFO: renamed from: z6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MapObjectManager.java */
    class RunnableC0137a implements Runnable {
        RunnableC0137a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.k();
        }
    }

    /* JADX INFO: compiled from: MapObjectManager.java */
    public class b {
        private final Set<O> a = new LinkedHashSet();

        public b() {
        }

        protected void a(O o) {
            this.a.add(o);
            a.this.c.put(o, this);
        }

        public void b() {
            for (O o : this.a) {
                a.this.j(o);
                a.this.c.remove(o);
            }
            this.a.clear();
        }

        protected boolean c(O o) {
            if (!this.a.remove(o)) {
                return false;
            }
            a.this.c.remove(o);
            a.this.j(o);
            return true;
        }
    }

    public a(c cVar) {
        this.a = cVar;
        new Handler(Looper.getMainLooper()).post(new RunnableC0137a());
    }

    public boolean i(O o) {
        C c = this.c.get(o);
        return c != null && c.c(o);
    }

    protected abstract void j(O o);

    abstract void k();
}
