package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oc1 {
    public final dn5 a;
    public final c76 b;
    public final ps0 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e = new ArrayDeque();
    public final ArrayDeque f = new ArrayDeque();
    public boolean g;

    public oc1(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, dn5 dn5Var, ps0 ps0Var) {
        this.a = dn5Var;
        this.d = copyOnWriteArraySet;
        this.c = ps0Var;
        Handler.Callback callback = new Handler.Callback() { // from class: com.snap.camerakit.internal.nc1
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.a.d(message);
            }
        };
        dn5Var.getClass();
        this.b = new c76(new Handler(looper, callback));
    }

    public static void c(CopyOnWriteArraySet copyOnWriteArraySet, int i, gi0 gi0Var) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            m21 m21Var = (m21) it.next();
            if (!m21Var.d) {
                if (i != -1) {
                    m21Var.b.a(i);
                }
                m21Var.c = true;
                gi0Var.a(m21Var.a);
            }
        }
    }

    public final void a() {
        if (this.f.isEmpty()) {
            return;
        }
        if (!this.b.a.hasMessages(0)) {
            c76 c76Var = this.b;
            c76Var.getClass();
            ix5 ix5VarA = c76.a();
            Message messageObtainMessage = c76Var.a.obtainMessage(0);
            ix5VarA.a = messageObtainMessage;
            Handler handler = c76Var.a;
            messageObtainMessage.getClass();
            handler.sendMessageAtFrontOfQueue(messageObtainMessage);
            ix5VarA.a();
        }
        boolean zIsEmpty = this.e.isEmpty();
        this.e.addAll(this.f);
        this.f.clear();
        if (zIsEmpty) {
            while (!this.e.isEmpty()) {
                ((Runnable) this.e.peekFirst()).run();
                this.e.removeFirst();
            }
        }
    }

    public final void b(final int i, final gi0 gi0Var) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.d);
        this.f.add(new Runnable() { // from class: com.snap.camerakit.internal.mc1
            @Override // java.lang.Runnable
            public final void run() {
                oc1.c(copyOnWriteArraySet, i, gi0Var);
            }
        });
    }

    public final boolean d(Message message) {
        for (m21 m21Var : this.d) {
            ps0 ps0Var = this.c;
            if (!m21Var.d && m21Var.c) {
                x91 x91VarB = m21Var.b.b();
                m21Var.b = new zz0();
                m21Var.c = false;
                ps0Var.a(m21Var.a, x91VarB);
            }
            if (this.b.a.hasMessages(0)) {
                return true;
            }
        }
        return true;
    }
}
