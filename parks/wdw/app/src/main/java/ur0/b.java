package ur0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes10.dex */
abstract class b extends d {
    final ArrayList<d> a;
    int b;

    static final class a extends b {
        a(Collection<d> collection) {
            super(collection);
        }

        @Override // ur0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            for (int i = 0; i < this.b; i++) {
                if (!this.a.get(i).a(hVar, hVar2)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return tr0.b.j(this.a, EADetailsManagerImpl.NAME_SPACER);
        }

        a(d... dVarArr) {
            this(Arrays.asList(dVarArr));
        }
    }

    b() {
        this.b = 0;
        this.a = new ArrayList<>();
    }

    void b(d dVar) {
        this.a.set(this.b - 1, dVar);
    }

    d c() {
        int i = this.b;
        if (i > 0) {
            return this.a.get(i - 1);
        }
        return null;
    }

    void d() {
        this.b = this.a.size();
    }

    b(Collection<d> collection) {
        this();
        this.a.addAll(collection);
        d();
    }

    /* JADX INFO: renamed from: ur0.b$b, reason: collision with other inner class name */
    static final class C0108b extends b {
        C0108b(Collection<d> collection) {
            if (this.b > 1) {
                this.a.add(new a(collection));
            } else {
                this.a.addAll(collection);
            }
            d();
        }

        @Override // ur0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            for (int i = 0; i < this.b; i++) {
                if (this.a.get(i).a(hVar, hVar2)) {
                    return true;
                }
            }
            return false;
        }

        public void e(d dVar) {
            this.a.add(dVar);
            d();
        }

        public String toString() {
            return tr0.b.j(this.a, ", ");
        }

        C0108b(d... dVarArr) {
            this(Arrays.asList(dVarArr));
        }

        C0108b() {
        }
    }
}
