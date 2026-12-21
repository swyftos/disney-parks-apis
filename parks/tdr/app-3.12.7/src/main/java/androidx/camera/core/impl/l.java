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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: DeferrableSurfaces.java */
    public class a implements A.c<List<Surface>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f16846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f16847b;

        a(boolean z10, androidx.concurrent.futures.c.a aVar) {
            this.f16846a = z10;
            this.f16847b = aVar;
        }

        @Override // A.c
        public void a(Throwable th) {
            if (th instanceof TimeoutException) {
                this.f16847b.f(th);
            } else {
                this.f16847b.c(Collections.EMPTY_LIST);
            }
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<Surface> list) {
            p146l0.h.g(list);
            ArrayList arrayList = new ArrayList(list);
            if (this.f16846a) {
                arrayList.removeAll(Collections.singleton(null));
            }
            this.f16847b.c(arrayList);
        }
    }

    public static /* synthetic */ Object a(final com.google.common.util.concurrent.f fVar, Executor executor, boolean z10, Collection collection, androidx.concurrent.futures.c.a aVar) {
        aVar.a(new Runnable() { // from class: x.M
            @Override // java.lang.Runnable
            public final void run() {
                fVar.cancel(true);
            }
        }, executor);
        A.n.j(fVar, new a(z10, aVar), executor);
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
        int i10 = 0;
        do {
            try {
                list.get(i10).l();
                i10++;
            } catch (DeferrableSurface.SurfaceClosedException e10) {
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    list.get(i11).e();
                }
                throw e10;
            }
        } while (i10 < list.size());
    }

    public static com.google.common.util.concurrent.f<List<Surface>> e(final Collection<DeferrableSurface> collection, final boolean z10, long j10, final Executor executor, ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeferrableSurface> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(A.n.s(it.next().j()));
        }
        final com.google.common.util.concurrent.f fVarQ = A.n.q(j10, scheduledExecutorService, A.n.w(arrayList));
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: x.L
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar) {
                return l.a(fVarQ, executor, z10, collection, aVar);
            }
        });
    }
}
