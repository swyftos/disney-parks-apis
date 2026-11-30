package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zu5 implements zq4 {
    public static final zu5 b = new zu5();
    public final int a = IntCompanionObject.MAX_VALUE;

    public static final void b(CopyOnWriteArrayList copyOnWriteArrayList) {
        vc0.j(copyOnWriteArrayList, "$emitters");
        synchronized (copyOnWriteArrayList) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((bs3) ((oj5) it.next())).a();
            }
        }
    }

    public static final void c(CopyOnWriteArrayList copyOnWriteArrayList, oj5 oj5Var, AtomicReference atomicReference) {
        y56 y56Var;
        vc0.j(copyOnWriteArrayList, "$emitters");
        vc0.j(oj5Var, "$emitter");
        vc0.j(atomicReference, "$sharedSubscriptionState");
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.remove(oj5Var);
            if (copyOnWriteArrayList.isEmpty() && (y56Var = (y56) atomicReference.getAndSet(null)) != null) {
                ((gc0) y56Var.a).c();
            }
        }
    }

    public static final void d(final CopyOnWriteArrayList copyOnWriteArrayList, zu5 zu5Var, final AtomicReference atomicReference, bd4 bd4Var, final oj5 oj5Var) {
        boolean z;
        vc0.j(copyOnWriteArrayList, "$emitters");
        vc0.j(zu5Var, "this$0");
        vc0.j(atomicReference, "$sharedSubscriptionState");
        vc0.j(bd4Var, "$upstream");
        vc0.j(oj5Var, "emitter");
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(oj5Var);
            z = copyOnWriteArrayList.size() == 1;
        }
        if (z) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(zu5Var.a);
            atomicReference.set(new y56(bd4Var.o(new jz4() { // from class: com.snap.camerakit.internal.wu5
                @Override // com.snap.camerakit.internal.jz4
                public final void run() {
                    zu5.e(atomicBoolean);
                }
            }).i(new wa5(linkedBlockingQueue, atomicBoolean, copyOnWriteArrayList), new xk5(copyOnWriteArrayList), new jz4() { // from class: com.snap.camerakit.internal.xu5
                @Override // com.snap.camerakit.internal.jz4
                public final void run() {
                    zu5.b(copyOnWriteArrayList);
                }
            }), linkedBlockingQueue));
        } else {
            y56 y56Var = (y56) atomicReference.get();
            if (y56Var != null) {
                Iterator it = ((Queue) y56Var.b).iterator();
                while (it.hasNext()) {
                    ((bs3) oj5Var).a(it.next());
                }
            }
        }
        d04.b((bs3) oj5Var, gc0.i(new jz4() { // from class: com.snap.camerakit.internal.yu5
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                zu5.c(copyOnWriteArrayList, oj5Var, atomicReference);
            }
        }));
    }

    public static final void e(AtomicBoolean atomicBoolean) {
        vc0.j(atomicBoolean, "$disposed");
        atomicBoolean.set(true);
    }

    @Override // com.snap.camerakit.internal.zq4
    public final qo2 a(final bd4 bd4Var) {
        vc0.j(bd4Var, "upstream");
        final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        final AtomicReference atomicReference = new AtomicReference();
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.vu5
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                zu5.d(copyOnWriteArrayList, this, atomicReference, bd4Var, oj5Var);
            }
        });
    }
}
