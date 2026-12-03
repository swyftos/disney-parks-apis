package androidx.camera.core.impl;

import android.view.Surface;
import androidx.camera.core.impl.l;
import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: DeferrableSurfaces.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: DeferrableSurfaces.java */
    public class a implements A.c<List<Surface>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f7494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f7495b;

        a(boolean z4, androidx.concurrent.futures.c.a aVar) {
            this.f7494a = z4;
            this.f7495b = aVar;
        }

        @Override // A.c
        public void a(Throwable th) {
            if (th instanceof TimeoutException) {
                this.f7495b.f(th);
            } else {
                this.f7495b.c(Collections.EMPTY_LIST);
            }
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<Surface> list) {
            p062m0.h.g(list);
            ArrayList arrayList = new ArrayList(list);
            if (this.f7494a) {
                arrayList.removeAll(Collections.singleton(null));
            }
            this.f7495b.c(arrayList);
        }
    }

    public static /* synthetic */ Object a(final com.google.common.util.concurrent.f fVar, Executor executor, boolean z4, Collection collection, androidx.concurrent.futures.c.a aVar) {
        aVar.a(new Runnable() { // from class: x.M
            @Override // java.lang.Runnable
            public final void run() {
                fVar.cancel(true);
            }
        }, executor);
        A.n.j(fVar, new a(z4, aVar), executor);
        return "surfaceList[" + collection + "]";
    }

    public static void c(List<DeferrableSurface> list) {
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    public static void d(List<DeferrableSurface> list) throws DeferrableSurface.SurfaceClosedException {
        if (list.isEmpty()) {
            return;
        }
        int i5 = 0;
        do {
            try {
                list.get(i5).l();
                i5++;
            } catch (DeferrableSurface.SurfaceClosedException e5) {
                for (int i6 = i5 - 1; i6 >= 0; i6--) {
                    list.get(i6).e();
                }
                throw e5;
            }
        } while (i5 < list.size());
    }

    public static com.google.common.util.concurrent.f<List<Surface>> e(final Collection<DeferrableSurface> collection, final boolean z4, long j5, final Executor executor, ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeferrableSurface> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(A.n.s(it.next().j()));
        }
        final com.google.common.util.concurrent.f fVarQ = A.n.q(j5, scheduledExecutorService, A.n.w(arrayList));
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: x.L
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar) {
                return l.a(fVarQ, executor, z4, collection, aVar);
            }
        });
    }
}
