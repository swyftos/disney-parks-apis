package com.android.volley;

import android.annotation.TargetApi;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class i extends Thread {
    private final BlockingQueue<n<?>> a;
    private final h b;
    private final b c;
    private final q d;
    private volatile boolean e = false;

    public i(BlockingQueue<n<?>> blockingQueue, h hVar, b bVar, q qVar) {
        this.a = blockingQueue;
        this.b = hVar;
        this.c = bVar;
        this.d = qVar;
    }

    @TargetApi(14)
    private void a(n<?> nVar) {
        TrafficStats.setThreadStatsTag(nVar.getTrafficStatsTag());
    }

    private void b(n<?> nVar, u uVar) {
        this.d.c(nVar, nVar.parseNetworkError(uVar));
    }

    private void c() throws InterruptedException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        n<?> nVarTake = this.a.take();
        try {
            nVarTake.addMarker("network-queue-take");
            if (nVarTake.isCanceled()) {
                nVarTake.finish("network-discard-cancelled");
                nVarTake.notifyListenerResponseNotUsable();
                return;
            }
            a(nVarTake);
            k kVarA = this.b.a(nVarTake);
            nVarTake.addMarker("network-http-complete");
            if (kVarA.e && nVarTake.hasHadResponseDelivered()) {
                nVarTake.finish("not-modified");
                nVarTake.notifyListenerResponseNotUsable();
                return;
            }
            p<?> networkResponse = nVarTake.parseNetworkResponse(kVarA);
            nVarTake.addMarker("network-parse-complete");
            if (nVarTake.shouldCache() && networkResponse.b != null) {
                this.c.a(nVarTake.getCacheKey(), networkResponse.b);
                nVarTake.addMarker("network-cache-written");
            }
            nVarTake.markDelivered();
            this.d.a(nVarTake, networkResponse);
            nVarTake.notifyListenerResponseReceived(networkResponse);
        } catch (u e) {
            e.a(SystemClock.elapsedRealtime() - jElapsedRealtime);
            b(nVarTake, e);
            nVarTake.notifyListenerResponseNotUsable();
        } catch (Exception e2) {
            v.d(e2, "Unhandled exception %s", e2.toString());
            u uVar = new u(e2);
            uVar.a(SystemClock.elapsedRealtime() - jElapsedRealtime);
            this.d.c(nVarTake, uVar);
            nVarTake.notifyListenerResponseNotUsable();
        }
    }

    public void d() {
        this.e = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                c();
            } catch (InterruptedException unused) {
                if (this.e) {
                    return;
                }
            }
        }
    }
}
