package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wa5 implements mo2 {
    public final /* synthetic */ LinkedBlockingQueue a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ CopyOnWriteArrayList c;

    public wa5(LinkedBlockingQueue linkedBlockingQueue, AtomicBoolean atomicBoolean, CopyOnWriteArrayList copyOnWriteArrayList) {
        this.a = linkedBlockingQueue;
        this.b = atomicBoolean;
        this.c = copyOnWriteArrayList;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        vc0.j(obj, "value");
        y05 y05Var = new y05(obj, this.a);
        while (!this.b.get()) {
            if (this.a.offer(y05Var)) {
                CopyOnWriteArrayList copyOnWriteArrayList = this.c;
                synchronized (copyOnWriteArrayList) {
                    if (!copyOnWriteArrayList.isEmpty()) {
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            ((bs3) ((oj5) it.next())).a(y05Var);
                        }
                    }
                }
                return;
            }
        }
    }
}
