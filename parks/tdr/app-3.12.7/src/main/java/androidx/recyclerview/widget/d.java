package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AsyncListDiffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Executor f21627h = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f21628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.recyclerview.widget.c<T> f21629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Executor f21630c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<T> f21632e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f21634g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<b<T>> f21631d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<T> f21633f = Collections.EMPTY_LIST;

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f21635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f21636b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f21637c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Runnable f21638d;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AsyncListDiffer.java */
        class C0242a extends h.b {
            C0242a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            public boolean areContentsTheSame(int i10, int i11) {
                Object obj = a.this.f21635a.get(i10);
                Object obj2 = a.this.f21636b.get(i11);
                if (obj != null && obj2 != null) {
                    return d.this.f21629b.b().a(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            public boolean areItemsTheSame(int i10, int i11) {
                Object obj = a.this.f21635a.get(i10);
                Object obj2 = a.this.f21636b.get(i11);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                return d.this.f21629b.b().b(obj, obj2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            public Object getChangePayload(int i10, int i11) {
                Object obj = a.this.f21635a.get(i10);
                Object obj2 = a.this.f21636b.get(i11);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return d.this.f21629b.b().c(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.h.b
            public int getNewListSize() {
                return a.this.f21636b.size();
            }

            @Override // androidx.recyclerview.widget.h.b
            public int getOldListSize() {
                return a.this.f21635a.size();
            }
        }

        /* JADX INFO: compiled from: AsyncListDiffer.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h.e f21641a;

            b(h.e eVar) {
                this.f21641a = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                d dVar = d.this;
                if (dVar.f21634g == aVar.f21637c) {
                    dVar.c(aVar.f21636b, this.f21641a, aVar.f21638d);
                }
            }
        }

        a(List list, List list2, int i10, Runnable runnable) {
            this.f21635a = list;
            this.f21636b = list2;
            this.f21637c = i10;
            this.f21638d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f21630c.execute(new b(h.b(new C0242a())));
        }
    }

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    public interface b<T> {
        void a(List<T> list, List<T> list2);
    }

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    private static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Handler f21643a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f21643a.post(runnable);
        }
    }

    public d(r rVar, androidx.recyclerview.widget.c<T> cVar) {
        this.f21628a = rVar;
        this.f21629b = cVar;
        if (cVar.c() != null) {
            this.f21630c = cVar.c();
        } else {
            this.f21630c = f21627h;
        }
    }

    private void d(List<T> list, Runnable runnable) {
        Iterator<b<T>> it = this.f21631d.iterator();
        while (it.hasNext()) {
            it.next().a(list, this.f21633f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void a(b<T> bVar) {
        this.f21631d.add(bVar);
    }

    public List<T> b() {
        return this.f21633f;
    }

    void c(List<T> list, h.e eVar, Runnable runnable) {
        List<T> list2 = this.f21633f;
        this.f21632e = list;
        this.f21633f = Collections.unmodifiableList(list);
        eVar.b(this.f21628a);
        d(list2, runnable);
    }

    public void e(List<T> list) {
        f(list, null);
    }

    public void f(List<T> list, Runnable runnable) {
        int i10 = this.f21634g + 1;
        this.f21634g = i10;
        List<T> list2 = this.f21632e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<T> list3 = this.f21633f;
        if (list == null) {
            int size = list2.size();
            this.f21632e = null;
            this.f21633f = Collections.EMPTY_LIST;
            this.f21628a.b(0, size);
            d(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.f21629b.a().execute(new a(list2, list, i10, runnable));
            return;
        }
        this.f21632e = list;
        this.f21633f = Collections.unmodifiableList(list);
        this.f21628a.a(0, list.size());
        d(list3, runnable);
    }
}
