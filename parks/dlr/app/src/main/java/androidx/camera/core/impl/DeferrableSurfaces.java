package androidx.camera.core.impl;

import android.view.Surface;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class DeferrableSurfaces {
    private DeferrableSurfaces() {
    }

    public static /* synthetic */ Object a(final com.google.common.util.concurrent.p pVar, Executor executor, final boolean z5, Collection collection, final androidx.concurrent.futures.c.a aVar) {
        aVar.a(new Runnable() { // from class: androidx.camera.core.impl.m
            @Override // java.lang.Runnable
            public final void run() {
                pVar.cancel(true);
            }
        }, executor);
        Futures.addCallback(pVar, new FutureCallback<List<Surface>>() { // from class: androidx.camera.core.impl.DeferrableSurfaces.1
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onFailure(Throwable th) {
                if (th instanceof TimeoutException) {
                    aVar.f(th);
                } else {
                    aVar.c(Collections.EMPTY_LIST);
                }
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onSuccess(List<Surface> list) {
                x4.j.j(list);
                ArrayList arrayList = new ArrayList(list);
                if (z5) {
                    arrayList.removeAll(Collections.singleton(null));
                }
                aVar.c(arrayList);
            }
        }, executor);
        return "surfaceList[" + collection + "]";
    }

    public static void decrementAll(List<DeferrableSurface> list) {
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            it.next().decrementUseCount();
        }
    }

    public static void incrementAll(List<DeferrableSurface> list) throws DeferrableSurface.SurfaceClosedException {
        if (list.isEmpty()) {
            return;
        }
        int i6 = 0;
        do {
            try {
                list.get(i6).incrementUseCount();
                i6++;
            } catch (DeferrableSurface.SurfaceClosedException e6) {
                for (int i7 = i6 - 1; i7 >= 0; i7--) {
                    list.get(i7).decrementUseCount();
                }
                throw e6;
            }
        } while (i6 < list.size());
    }

    public static com.google.common.util.concurrent.p<List<Surface>> surfaceListWithTimeout(final Collection<DeferrableSurface> collection, final boolean z5, long j6, final Executor executor, ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeferrableSurface> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(Futures.nonCancellationPropagating(it.next().getSurface()));
        }
        final com.google.common.util.concurrent.p pVarMakeTimeoutFuture = Futures.makeTimeoutFuture(j6, scheduledExecutorService, Futures.successfulAsList(arrayList));
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0082c() { // from class: androidx.camera.core.impl.n
            @Override // androidx.concurrent.futures.c.InterfaceC0082c
            public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                return DeferrableSurfaces.a(pVarMakeTimeoutFuture, executor, z5, collection, aVar);
            }
        });
    }

    public static boolean tryIncrementAll(List<DeferrableSurface> list) {
        try {
            incrementAll(list);
            return true;
        } catch (DeferrableSurface.SurfaceClosedException unused) {
            return false;
        }
    }
}
