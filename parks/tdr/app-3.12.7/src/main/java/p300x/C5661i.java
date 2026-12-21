package p300x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: x.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraCaptureCallbacks.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C5661i {

    /* JADX INFO: renamed from: x.i$a */
    /* JADX INFO: compiled from: CameraCaptureCallbacks.java */
    public static final class a extends AbstractC5660h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<AbstractC5660h> f59991a = new ArrayList();

        a(List<AbstractC5660h> list) {
            for (AbstractC5660h abstractC5660h : list) {
                if (!(abstractC5660h instanceof b)) {
                    this.f59991a.add(abstractC5660h);
                }
            }
        }

        @Override // p300x.AbstractC5660h
        public void a(int i10) {
            Iterator<AbstractC5660h> it = this.f59991a.iterator();
            while (it.hasNext()) {
                it.next().a(i10);
            }
        }

        @Override // p300x.AbstractC5660h
        public void b(int i10, r rVar) {
            Iterator<AbstractC5660h> it = this.f59991a.iterator();
            while (it.hasNext()) {
                it.next().b(i10, rVar);
            }
        }

        @Override // p300x.AbstractC5660h
        public void c(int i10, C5662j c5662j) {
            Iterator<AbstractC5660h> it = this.f59991a.iterator();
            while (it.hasNext()) {
                it.next().c(i10, c5662j);
            }
        }

        @Override // p300x.AbstractC5660h
        public void d(int i10, int i11) {
            Iterator<AbstractC5660h> it = this.f59991a.iterator();
            while (it.hasNext()) {
                it.next().d(i10, i11);
            }
        }

        @Override // p300x.AbstractC5660h
        public void e(int i10) {
            Iterator<AbstractC5660h> it = this.f59991a.iterator();
            while (it.hasNext()) {
                it.next().e(i10);
            }
        }

        public List<AbstractC5660h> f() {
            return this.f59991a;
        }
    }

    static AbstractC5660h a(List<AbstractC5660h> list) {
        if (list.isEmpty()) {
            return c();
        }
        return list.size() == 1 ? list.get(0) : new a(list);
    }

    public static AbstractC5660h b(AbstractC5660h... abstractC5660hArr) {
        return a(Arrays.asList(abstractC5660hArr));
    }

    public static AbstractC5660h c() {
        return new b();
    }

    /* JADX INFO: renamed from: x.i$b */
    /* JADX INFO: compiled from: CameraCaptureCallbacks.java */
    static final class b extends AbstractC5660h {
        b() {
        }

        @Override // p300x.AbstractC5660h
        public void e(int i10) {
        }

        @Override // p300x.AbstractC5660h
        public void b(int i10, r rVar) {
        }

        @Override // p300x.AbstractC5660h
        public void c(int i10, C5662j c5662j) {
        }
    }
}
