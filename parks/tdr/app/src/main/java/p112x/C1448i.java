package p112x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: x.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraCaptureCallbacks.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1448i {

    /* JADX INFO: renamed from: x.i$a */
    /* JADX INFO: compiled from: CameraCaptureCallbacks.java */
    public static final class a extends AbstractC1447h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<AbstractC1447h> f21196a = new ArrayList();

        a(List<AbstractC1447h> list) {
            for (AbstractC1447h abstractC1447h : list) {
                if (!(abstractC1447h instanceof b)) {
                    this.f21196a.add(abstractC1447h);
                }
            }
        }

        @Override // p112x.AbstractC1447h
        public void a(int i5) {
            Iterator<AbstractC1447h> it = this.f21196a.iterator();
            while (it.hasNext()) {
                it.next().a(i5);
            }
        }

        @Override // p112x.AbstractC1447h
        public void b(int i5, r rVar) {
            Iterator<AbstractC1447h> it = this.f21196a.iterator();
            while (it.hasNext()) {
                it.next().b(i5, rVar);
            }
        }

        @Override // p112x.AbstractC1447h
        public void c(int i5, C1449j c1449j) {
            Iterator<AbstractC1447h> it = this.f21196a.iterator();
            while (it.hasNext()) {
                it.next().c(i5, c1449j);
            }
        }

        @Override // p112x.AbstractC1447h
        public void d(int i5, int i6) {
            Iterator<AbstractC1447h> it = this.f21196a.iterator();
            while (it.hasNext()) {
                it.next().d(i5, i6);
            }
        }

        @Override // p112x.AbstractC1447h
        public void e(int i5) {
            Iterator<AbstractC1447h> it = this.f21196a.iterator();
            while (it.hasNext()) {
                it.next().e(i5);
            }
        }

        public List<AbstractC1447h> f() {
            return this.f21196a;
        }
    }

    static AbstractC1447h a(List<AbstractC1447h> list) {
        if (list.isEmpty()) {
            return c();
        }
        return list.size() == 1 ? list.get(0) : new a(list);
    }

    public static AbstractC1447h b(AbstractC1447h... abstractC1447hArr) {
        return a(Arrays.asList(abstractC1447hArr));
    }

    public static AbstractC1447h c() {
        return new b();
    }

    /* JADX INFO: renamed from: x.i$b */
    /* JADX INFO: compiled from: CameraCaptureCallbacks.java */
    static final class b extends AbstractC1447h {
        b() {
        }

        @Override // p112x.AbstractC1447h
        public void e(int i5) {
        }

        @Override // p112x.AbstractC1447h
        public void b(int i5, r rVar) {
        }

        @Override // p112x.AbstractC1447h
        public void c(int i5, C1449j c1449j) {
        }
    }
}
