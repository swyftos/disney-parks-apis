package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AsyncListDiffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Executor f12275h = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f12276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.recyclerview.widget.c<T> f12277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Executor f12278c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<T> f12280e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f12282g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<b<T>> f12279d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<T> f12281f = Collections.EMPTY_LIST;

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f12283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f12284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f12285c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Runnable f12286d;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AsyncListDiffer.java */
        class C0126a extends h.b {
            C0126a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            public boolean areContentsTheSame(int i5, int i6) {
                Object obj = a.this.f12283a.get(i5);
                Object obj2 = a.this.f12284b.get(i6);
                if (obj != null && obj2 != null) {
                    return d.this.f12277b.b().a(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            public boolean areItemsTheSame(int i5, int i6) {
                Object obj = a.this.f12283a.get(i5);
                Object obj2 = a.this.f12284b.get(i6);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                return d.this.f12277b.b().b(obj, obj2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            public Object getChangePayload(int i5, int i6) {
                Object obj = a.this.f12283a.get(i5);
                Object obj2 = a.this.f12284b.get(i6);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return d.this.f12277b.b().c(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.h.b
            public int getNewListSize() {
                return a.this.f12284b.size();
            }

            @Override // androidx.recyclerview.widget.h.b
            public int getOldListSize() {
                return a.this.f12283a.size();
            }
        }

        /* JADX INFO: compiled from: AsyncListDiffer.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h.e f12289a;

            b(h.e eVar) {
                this.f12289a = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                d dVar = d.this;
                if (dVar.f12282g == aVar.f12285c) {
                    dVar.c(aVar.f12284b, this.f12289a, aVar.f12286d);
                }
            }
        }

        a(List list, List list2, int i5, Runnable runnable) {
            this.f12283a = list;
            this.f12284b = list2;
            this.f12285c = i5;
            this.f12286d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f12278c.execute(new b(h.b(new C0126a())));
        }
    }

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    public interface b<T> {
        void a(List<T> list, List<T> list2);
    }

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    private static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Handler f12291a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f12291a.post(runnable);
        }
    }

    public d(r rVar, androidx.recyclerview.widget.c<T> cVar) {
        this.f12276a = rVar;
        this.f12277b = cVar;
        if (cVar.c() != null) {
            this.f12278c = cVar.c();
        } else {
            this.f12278c = f12275h;
        }
    }

    private void d(List<T> list, Runnable runnable) {
        Iterator<b<T>> it = this.f12279d.iterator();
        while (it.hasNext()) {
            it.next().a(list, this.f12281f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void a(b<T> bVar) {
        this.f12279d.add(bVar);
    }

    public List<T> b() {
        return this.f12281f;
    }

    void c(List<T> list, h.e eVar, Runnable runnable) {
        List<T> list2 = this.f12281f;
        this.f12280e = list;
        this.f12281f = Collections.unmodifiableList(list);
        eVar.b(this.f12276a);
        d(list2, runnable);
    }

    public void e(List<T> list) {
        f(list, null);
    }

    public void f(List<T> list, Runnable runnable) {
        int i5 = this.f12282g + 1;
        this.f12282g = i5;
        List<T> list2 = this.f12280e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<T> list3 = this.f12281f;
        if (list == null) {
            int size = list2.size();
            this.f12280e = null;
            this.f12281f = Collections.EMPTY_LIST;
            this.f12276a.b(0, size);
            d(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.f12277b.a().execute(new a(list2, list, i5, runnable));
            return;
        }
        this.f12280e = list;
        this.f12281f = Collections.unmodifiableList(list);
        this.f12276a.a(0, list.size());
        d(list3, runnable);
    }
}
