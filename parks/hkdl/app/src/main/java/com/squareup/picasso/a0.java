package com.squareup.picasso;

import android.net.NetworkInfo;
import androidx.activity.m0;
import com.venuenext.vnfmdata.data.Order;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
class a0 extends ThreadPoolExecutor implements AutoCloseable {

    private static final class a extends FutureTask<c> implements Comparable<a> {
        private final c a;

        a(c cVar) {
            super(cVar, null);
            this.a = cVar;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            int iOrdinal;
            int iOrdinal2;
            v.f fVarR = this.a.r();
            v.f fVarR2 = aVar.a.r();
            if (fVarR == fVarR2) {
                iOrdinal = this.a.a;
                iOrdinal2 = aVar.a.a;
            } else {
                iOrdinal = fVarR2.ordinal();
                iOrdinal2 = fVarR.ordinal();
            }
            return iOrdinal - iOrdinal2;
        }
    }

    a0() {
        super(3, 3, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new k0.c());
    }

    private void b(int i) {
        setCorePoolSize(i);
        setMaximumPoolSize(i);
    }

    void a(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isConnectedOrConnecting()) {
            b(3);
            return;
        }
        int type = networkInfo.getType();
        if (type != 0) {
            if (type == 1 || type == 6 || type == 9) {
                b(4);
                return;
            } else {
                b(3);
                return;
            }
        }
        int subtype = networkInfo.getSubtype();
        switch (subtype) {
            case 1:
            case 2:
                b(1);
                return;
            case 3:
            case 4:
            case 5:
            case 6:
                break;
            default:
                switch (subtype) {
                    case Order.State.OrderCancelled /* 12 */:
                        break;
                    case Order.State.ProblemReported /* 13 */:
                    case Order.State.DeliveredWithoutAlcohol /* 14 */:
                    case Order.State.ClosedWithoutAlcohol /* 15 */:
                        b(3);
                        break;
                    default:
                        b(3);
                        break;
                }
                return;
        }
        b(2);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        m0.a(this);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        a aVar = new a((c) runnable);
        execute(aVar);
        return aVar;
    }
}
