package nd0;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.maps.GoogleMap;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import nd0.a.b;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes36.dex */
public abstract class a<O, C extends b> {
    protected final GoogleMap a;
    private final Map<String, C> b = new HashMap();
    protected final Map<O, C> c = new HashMap();

    /* JADX INFO: renamed from: nd0.a$a, reason: collision with other inner class name */
    class RunnableC0019a implements Runnable {
        RunnableC0019a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.c();
        }
    }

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
                a.this.b(o);
                a.this.c.remove(o);
            }
            this.a.clear();
        }

        protected boolean c(O o) {
            if (!this.a.remove(o)) {
                return false;
            }
            a.this.c.remove(o);
            a.this.b(o);
            return true;
        }
    }

    public a(GoogleMap googleMap) {
        this.a = googleMap;
        new Handler(Looper.getMainLooper()).post(new RunnableC0019a());
    }

    public boolean a(O o) {
        C c = this.c.get(o);
        return c != null && c.c(o);
    }

    protected abstract void b(O o);

    abstract void c();
}
